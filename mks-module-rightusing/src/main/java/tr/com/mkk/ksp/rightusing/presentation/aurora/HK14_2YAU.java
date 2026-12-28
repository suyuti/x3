package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;

/**
 * Hak Kullanım Onay EKRANI ile ilgili işlemler yapılır
 * 
 * @author hpekgoz
 */
public class HK14_2YAU extends AuroraScreenUI {

	/**
	 * Onay ve İptal butonları tıklandığında yapılması gereken işlemleri yapar.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK14Y_APPROVEORCANCELSELECTED)
 public static CSBag approveOrCancelSelected(CSBag inBag) throws CSException {

		boolean veriGeldi = false;
		for (int i = 0; i < inBag.getSize("TABLE"); i++)
			if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {
				veriGeldi = true;
				break;
			}

		CSBag outBag = new CSBag();

		if (!veriGeldi) // eger gelen veriler icerisinde islenecek veri yoksa
						// islem yapma
			return outBag;

		SP spIn = new SP();
		int index = 0;

		try {
			String processType = inBag.get("PROCESS_TYPE").toString();
			String purpose = "";
			if (processType.equals("1")) // Onay
				purpose = RightUsingConstants.PURPOSE_APPROVE_RU_INFO_ENTRY;
			else if (processType.equals("2")) // Iptal
				purpose = RightUsingConstants.PURPOSE_CANCEL_RU_INFO_ENTRY;

			spIn.put("PURPOSE", purpose);
			spIn.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			spIn.put("USERCODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spIn.put("SENDER_MBR_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			SP spOut = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spOut);
			spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			spIn.putAll(spOut);

			String message = "";
			int count = inBag.getSize("TABLE");
			for (int i = 0; i < count; i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {
					index++;
					spIn.put("ORDER_INDEX", index);
					spIn.put("REF_NO", inBag.get("TABLE", i, "REF_NO").toString());
					spIn.put("RU_DATE", inBag.get("TABLE", i, "RU_DATE").toString());
					spIn.put("TRANSACTION_DATE", inBag.get("TABLE", i, "TRANSACTION_DATE").toString());
					spIn.put("IS_BEDELLI", inBag.get("TABLE", i, "BEDELLI").toBoolean());
					spIn.put("IS_BEDELSIZ", inBag.get("TABLE", i, "BEDELSIZ").toBoolean());
					spIn.put("IS_TEMETTU", inBag.get("TABLE", i, "DIVIDENT").toBoolean());
					spIn.put("IS_SERMAYE_AZALTIM", inBag.get("TABLE", i, "CAP_DEC").toBoolean());
					spIn.put("IS_ORTAKLIKTAN_CIKARMA", inBag.get("TABLE", i, "SQUEEZE_OUT").toBoolean());
					spIn.put("MAHSUP_YES", inBag.get("TABLE", i, "MAHSUP").toBoolean());
					spOut = null;
					if (processType.equals("1")) // Onay
					{
						spIn.setServiceName(MksServiceEnum.MKK_HK_14Y_PROCESS_ORDER_APPROVE);
						spOut = ServiceExecuter.executeInNewTx(spIn);
						message = spOut.get("EXIST").toBoolean()
								? "\n" + String.valueOf(i + 1) + " sıradaki işlemde Hak Kullanım yapılan kıymetin imtiyazlı kıymeti mevcuttur!" : "";
					}
					else if (processType.equals("2")) // Iptal
					{
						spIn.setServiceName(MksServiceEnum.MKK_HK_14Y_PROCESS_ORDER_CANCEL);
						;
						spOut = ServiceExecuter.executeInNewTx(spIn);
					}
				}
			}

			createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"), "İşleminiz " + spIn.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir" + message);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Ekranda gösterilen tabloyu dolduracak verileri döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	// listelenecek miktar cok ise Listelemek oldukca uzun zaman aliyor.
	// listele butonuna basildiginda eger kriter girilmedi ise uyari mesaji
	// cikiyor.
	// eger hepsinin listelenmesi istenirse isleme devam ediliyor.
	// burasi sadece girilen refNo ile ilgili bilgileri gosterecek sekle
	// getirilebilir.
	// eger refNo bilinmiyor ise raporlar kullanilabilir.
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK14Y_GETRULIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK14Y_GETRULIST)
 public static CSBag getRUList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		String refNo = inBag.get("REF_NO").toString();
		String mbrId = inBag.existsBagKey("MBR_ID") ? inBag.get("MBR_ID").toString() : "";
		String isin = inBag.existsBagKey("ISIN") ? inBag.get("ISIN").toString() : "";
		String mic = inBag.existsBagKey("MIC") ? inBag.get("MIC").toString() : "";
		String kayitTarihi = inBag.existsBagKey("CREATION_DATE") ? inBag.get("CREATION_DATE").toString() : "";
		String islemTarihi = inBag.existsBagKey("TRANSACTION_DATE") ? inBag.get("TRANSACTION_DATE").toString() : "";
		String kayitTarihiBitis = inBag.existsBagKey("LAST_CREATION_DATE") ? inBag.get("LAST_CREATION_DATE").toString() : "";
		String islemTarihiBitis = inBag.existsBagKey("LAST_TRANSACTION_DATE") ? inBag.get("LAST_TRANSACTION_DATE").toString() : "";

		String durumKodu = "";
		if (!inBag.get("OP_STAT").toString().equals("ALL"))
			durumKodu = inBag.get("OP_STAT").toString();

		if ("".equals(inBag.get("OP_STAT").toString()))
			ExceptionHandler.throwCSException("Durum Kodu girilmiş olmalıdır.");
		// Üye Kodu, ISIN, Kayıt Tarihi, İşlem Tarihi ve refNo alanlarından en
		// az birinin dolu olması gerekiyor.
		// Aksi taktirde listeleme işlemi çok yavaş olacak ve performans sorunu
		// yaşanacak.
		if (refNo.equals("") && mbrId.equals("") && isin.equals("") && (kayitTarihi.equals("")
				|| kayitTarihiBitis.equals("")) && (islemTarihi.equals("") || islemTarihiBitis.equals("")))
			ExceptionHandler.throwCSException("Üye Kodu, ISIN, Hak Kullandırım RefNo, Kayıt Tarihi veya İşlem Tarihi alanlarından en az birinin girilmesi zorunludur!");

		try {
			String whereClause = "";
			String isinMicOid = "";
			String mbrIdOid = "";

			if (!isin.equals("") && mic.equals(""))
				ExceptionHandler.throwCSException("Lütfen ISIN'ı listeden seçerek gönderiniz");

			if (!isin.equals("") && !mic.equals("")) // Isin gonderilmisse
														// Oid'sini bul
				isinMicOid = RightUsingUtil.getIsinMicOid(isin, mic);
			else
				isinMicOid = "%";

			if (!mbrId.equals("")) {// uye kodu gonderilmisse Oid'sini bul
				mbrIdOid = null;
				SP mbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
				if (mbrIdOidSP.existsKey("MBR_OID"))
					mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");
			}
			else
				mbrIdOid = "%";

			if (!kayitTarihi.equals(""))
				whereClause = whereClause.concat(" and ruinfo.capIncDate >= to_date(:kayitTarihi, 'yyyymmdd')");

			if (!kayitTarihiBitis.equals(""))
				whereClause = whereClause.concat(" and ruinfo.capIncDate <= to_date(:kayitTarihiBitis, 'yyyymmdd')");

			if (!islemTarihi.equals(""))
				whereClause = whereClause.concat(" and ruinfo.transDate >= to_date(:islemTarihi, 'yyyymmdd')");

			if (!islemTarihiBitis.equals(""))
				whereClause = whereClause.concat(" and ruinfo.transDate <= to_date(:islemTarihiBitis, 'yyyymmdd')");

			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ruinfo from RightUsingInfo ruinfo where ruinfo.opStat like :durumKodu " +
					whereClause + " and ruinfo.mbrIdOid like :mbrIdOid " +
					"and ruinfo.isinMicOid like :isinMicOid " +
					"and (ruinfo.refNo = :refNo or :refNo is null) and ruinfo.opStat!=:opStat2 " +
					"order by to_number(ruinfo.refNo) desc");

			query.setParameter("durumKodu", durumKodu.concat("%"));
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("refNo", refNo);
			query.setParameter("opStat2", "IP");

			if (!kayitTarihi.equals(""))
				query.setParameter("kayitTarihi", kayitTarihi);

			if (!kayitTarihiBitis.equals(""))
				query.setParameter("kayitTarihiBitis", kayitTarihiBitis);

			if (!islemTarihi.equals(""))
				query.setParameter("islemTarihi", islemTarihi);

			if (!islemTarihiBitis.equals(""))
				query.setParameter("islemTarihiBitis", islemTarihiBitis);

			List it = query.list();

			for (int index = 0; index < it.size(); ++index) {
				RightUsingInfo ruInfo = (RightUsingInfo) it.get(index);
				outBag.put("TABLE", index, "REF_NO", ruInfo.getRefNo());

				String ruMbrId = null;
				SP ruMbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");
				if (ruMbrIdSP.existsKey("MBR_ID"))
					ruMbrId = ruMbrIdSP.getAsString("MBR_ID");

				outBag.put("TABLE", index, "RU_MBR_ID", ruMbrId);

				SP spIsinMic = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
				outBag.put("TABLE", index, "RU_ISIN", spIsinMic.getAsString("ISIN"));
				outBag.put("TABLE", index, "RU_MIC", spIsinMic.getAsString("MIC"));
				outBag.put("TABLE", index, "RU_ADD_DEF", RightUsingUtil.getAddDefCode(ruInfo.getAddDefOid()));
				outBag.put("TABLE", index, "RU_DATE", ruInfo.getCapIncDate().toString());
				outBag.put("TABLE", index, "TRANSACTION_DATE", ruInfo.getTransDate().toString());
				outBag.put("TABLE", index, "OP_STAT", ruInfo.getOpStat());
				if (StringUtils.equals(ruInfo.getMahsup(), KSPConstants.EVET))
					outBag.put("TABLE", index, "MAHSUP", true);
				else {
					outBag.put("TABLE", index, "MAHSUP", false);
				}

				// PRT - 12939
				query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.isinMicOid=:isinMicOid " +
						"and ruInfo.opStat=:opStat and ruInfo.capIncDate=to_date( :capIncDate , 'YYYYMMDD')");
				query.setParameter("isinMicOid", ruInfo.getIsinMicOid());
				query.setParameter("opStat", RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI);
				query.setParameter("capIncDate", ruInfo.getCapIncDate());
				Iterator iter = query.iterate();

				if (iter.hasNext())
					outBag.put("TABLE", index, "OP_STAT_OL", 1);
				else
					outBag.put("TABLE", index, "OP_STAT_OL", 0);

				if (ruInfo.hasInfoWp())
					outBag.put("TABLE", index, "BEDELLI", true);

				if (ruInfo.hasInfoWop() || ruInfo.hasInfoWopII())
					outBag.put("TABLE", index, "BEDELSIZ", true);

				if (ruInfo.hasCapDecrease())
					outBag.put("TABLE", index, "CAP_DEC", true);
				else
					outBag.put("IS_SERMAYE_AZALTIM", 0);

				if (ruInfo.hasInfoDivident())
					outBag.put("TABLE", index, "DIVIDENT", true);

				if (ruInfo.hasSqueezeOut())
					outBag.put("TABLE", index, "SQUEEZE_OUT", true);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}