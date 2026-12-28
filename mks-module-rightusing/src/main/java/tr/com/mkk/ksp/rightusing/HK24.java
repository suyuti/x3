package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.RuWpInvestor;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class HK24 {

	/**
	 * <b>Servis adi: </b>MKK_HK_24_PROCESS_NEW <br>
	 * <b>Amac: </b>Hak Kullanım giriş işlemlerini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK24 Giriş <br>
	 * <b>Input: </b>HAK_KULLANDIRIM_REF_NO, MBR_ID, ACC_NO, SUB_ACC_ID, BALANCE, ADD_DEF, RU_MIC, COMMENT, PL_REASON, PL_CONTRACT_NO, PL_LEHDAR_ACC, PL_ALACAKLI_ACC, PL_SDR_ACC, PL_SDR_MEMBER <br>
	 * <b>Output:</b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_24_PROCESS_NEW, queueName = "RIGHT_USING_QUEUE")
	public SP processOrder_NEW(SP spIn) throws KSPException {

		SP spOut = null;

		String wpInvRefNo = "";
		String accOid = "";
		Session session = null;
		Iterator it = null;
		String channel = spIn.existsKey("MSG_CHANNEL") ? spIn.getAsString("MSG_CHANNEL") : "";
		RightUsingInfo ruInfo = null;
		String mbrIdOid = "";
		String addDefOid = "";
		String plListOid = "";
		String hcListOid = "";

		try {
			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime now = new MKKDateTime(false);

			if (spIn.existsKey("TODAY"))
				today = new MKKDateTime(spIn.getAsString("TODAY"));

			if (spIn.existsKey("NOW"))
				now = new MKKDateTime(spIn.getAsString("NOW"));

			session = HibernateUtil.getSession();

			if (!spIn.existsKey("HAK_KULLANDIRIM_REF_NO") || spIn.getAsString("HAK_KULLANDIRIM_REF_NO").equals(""))
				throw new KSPException(ErrorConstants.TM138_errorCode, "Hak Kullandırım Ref No girilmelidir");

			if (!spIn.existsKey("MBR_ID") || spIn.getAsString("MBR_ID").equals(""))
				throw new KSPException(ErrorConstants.TM410_errorCode, "Üye Kodu girilmelidir");

			if (!spIn.existsKey("ACC_NO") || spIn.getAsString("ACC_NO").equals(""))
				throw new KSPException(ErrorConstants.F044_errorCode, "Hesap No girilmelidir");

			if (!spIn.existsKey("SUB_ACC_ID") || spIn.getAsString("SUB_ACC_ID").equals(""))
				throw new KSPException(ErrorConstants.Y009_errorCode, "Alt Hesap girilmelidir");

			if (!spIn.existsKey("BALANCE") ||
					spIn.getAsString("BALANCE").equals("") || spIn.get("BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) < 1)
				throw new KSPException(ErrorConstants.TM369_errorCode, "Bakiye girilmelidir");

			if (!spIn.existsKey("ADD_DEF") || spIn.getAsString("ADD_DEF").equals(""))
				throw new KSPException(ErrorConstants.H074_errorCode, "Ek Tanım girilmelidir");

			String hakKullandirimRefNo = spIn.getAsString("HAK_KULLANDIRIM_REF_NO");

			ruInfo = RightUsingUtil.getRUInfoByRefNo(hakKullandirimRefNo);
			if (ruInfo == null)
				throw new KSPException(ErrorConstants.HK19_errorCode, "İletilen referans numarasına ait hak kullanım tanımı bulunmamaktadır");

			if (!spIn.existsKey("RU_MIC"))
				spIn.put("RU_MIC", RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("MIC"));

			String mbrId = spIn.getAsString("MBR_ID");
			String mbrClassCode;

			if (spIn.existsKey("MBR_OID")) {
				mbrIdOid = spIn.getAsString("MBR_OID");
				mbrClassCode = spIn.getAsString("MBR_CLASS_CODE");
			}
			else {
				SP memberSp = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
				if (memberSp.isEmpty())
					throw new KSPException(ErrorConstants.U001_errorCode, "Üye Kodu tanımlı olmalıdır");

				mbrIdOid = memberSp.getAsString("MBR_OID");
				mbrClassCode = memberSp.getAsString("MBR_CLASS_CODE");
			}

			String accNo = spIn.getAsString("ACC_NO");
			accOid = RightUsingUtil.getAccountOid(mbrId, accNo);

			SP senderAccountValidSP = new SP();
			senderAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);// "ACCOUNT_VALIDATE_ACCOUNT");
			senderAccountValidSP.put("MEMBER_ID", mbrId);
			senderAccountValidSP.put("ACC_NO", accNo);
			senderAccountValidSP.put("MIC_CODE", spIn.getAsString("RU_MIC"));
			senderAccountValidSP.put("USER_TYPE", RightUsingUtil.getDefinedUser(spIn.getAsString("SENDER")).getAsString("USER_TYPE"));
			senderAccountValidSP.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			senderAccountValidSP.put("MSG_FUNCTION", spIn.getAsString("PURPOSE"));
			senderAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			ServiceExecuter.execute(senderAccountValidSP);

			String subAccId = spIn.getAsString("SUB_ACC_ID");
			String subAccOid = spIn.existsKey("SUB_ACC_OID") ? spIn.getAsString("SUB_ACC_OID") : RightUsingUtil.getSubAccountFromCode(subAccId);
			if (subAccOid == null || subAccOid.equals(""))
				throw new KSPException(ErrorConstants.Y009_errorCode, "Alt Hesap tanımlı olmalıdır");

			BigDecimal balance = spIn.get("BALANCE").toBigDecimal();
			String comment = spIn.existsKey("COMMENT") ? spIn.getAsString("COMMENT") : "";

			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK24_NEW);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			RightUsingUtil.askForPrivilage(privilage);

			if (balance.compareTo(new BigDecimal("0")) < 1)
				throw new KSPException(ErrorConstants.TM369_errorCode, "Kullanılacak bakiye 0'dan büyük olmalıdır");

			Query<?> query = session.createQuery("select ruWP from RuInfoWithPrice ruWP where ruWP.ruRefOid =:ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.HK02_errorCode, "Hak Kullanim referans numarasi Bedelli olmalidir");

			RuInfoWithPrice ruWP = (RuInfoWithPrice) it.next();

			String addDefCode = spIn.getAsString("ADD_DEF");
			if (addDefCode.equals(""))
				throw new KSPException(ErrorConstants.H074_errorCode, "Ek Tanım girilmelidir.");

			addDefOid = spIn.existsKey("ADD_DEF_OID") ? spIn.getAsString("ADD_DEF_OID") : RightUsingUtil.getAddDefOid(addDefCode);
			if (addDefOid == null || addDefOid.equals(""))
				throw new KSPException(ErrorConstants.H074_errorCode, "Ek Tanım girilmelidir.");

			if (subAccId.equals(KSPConstants.REHIN_ALINAN_KIYMETLER) || subAccId.equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {
				if (!spIn.existsKey("PL_LIST_OID")) {
					if (!spIn.existsKey("PL_SDR_MEMBER") || !spIn.existsKey("PL_SDR_ACC") || !spIn.existsKey("PL_ALACAKLI_ACC")
							|| !spIn.existsKey("PL_CONTRACT_NO") || !spIn.existsKey("PL_REASON"))
						throw new KSPException(ErrorConstants.RT08_errorCode, "Rehin Teminat bilgilerinin eksiksiz olarak girilmesi gerekmektedir");

					if (spIn.getAsString("PL_SDR_MEMBER").equals("") || spIn.getAsString("PL_SDR_ACC").equals("")
							|| spIn.getAsString("PL_ALACAKLI_ACC").equals("") || spIn.getAsString("PL_REASON").equals(""))
						throw new KSPException(ErrorConstants.RT08_errorCode, "Rehin Teminat bilgilerinin eksiksiz olarak girilmesi gerekmektedir");

					String plMbrIdOid = null;
					SP plMbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("PL_SDR_MEMBER"), "", "");
					if (plMbrIdOidSP.existsKey("MBR_OID"))
						plMbrIdOid = plMbrIdOidSP.getAsString("MBR_OID");

					plListOid = RightUsingUtil.findPlListOidByDetails(accOid,
							subAccOid,
					        plMbrIdOid,
							RightUsingUtil.getAccountOid(spIn.getAsString("PL_SDR_MEMBER"), spIn.getAsString("PL_SDR_ACC")),
							spIn.getAsString("PL_CONTRACT_NO"),
							spIn.getAsString("PL_REASON"),
							RightUsingUtil.getAccountOid(mbrId, spIn.getAsString("PL_ALACAKLI_ACC")));
				}
				else
					plListOid = spIn.getAsString("PL_LIST_OID");

				if (StringUtils.isEmpty(plListOid))
					throw new KSPException(ErrorConstants.TM190_errorCode,
							"Rehin/Teminat listesinde gönderilen bilgilere uyan kayıt bulunmamaktadır");

				SP spPl = RightUsingUtil.getUniquePlBalance(plListOid, ruWP.getRuRuchanIsinMicOid(), addDefOid);
				if (spPl.existsKey("PL_BALANCE")) {
					BigDecimal plBalance = spPl.get("PL_BALANCE").toBigDecimal();
					if (plBalance.compareTo(spIn.get("BALANCE").toBigDecimal()) < 0)
						throw new KSPException(ErrorConstants.B079_errorCode,
								"Rüçhan kıymeti için; bedelli kullanılan ektanım için Rehin Teminat listesindeki detaya sahip bakiyesi kullanılan bakiyeden büyük olmalıdır.");
				}
				else
					throw new KSPException(ErrorConstants.B078_errorCode, "Rehin bakiye tablosunda iletilen rehin detayına sahip kayıt bulunamadı.");

			}

			if (subAccId.equals(KSPConstants.HACZ)) {
				if (!spIn.existsKey("HC_LIST_OID"))
					throw new KSPException(ErrorConstants.HK22_errorCode, "HACZ alt hesabi islemleri sadece ekrandan yapilabilmektedir.");
				hcListOid = spIn.getAsString("HC_LIST_OID");
				if (StringUtils.isEmpty(hcListOid))
					throw new KSPException(ErrorConstants.HK22_errorCode, "Haciz listesinde gönderilen bilgilere uyan kayıt bulunmamaktadır");
			}

			BigDecimal accBalance;

			spOut = RightUsingUtil.getAccountBalance(accOid, subAccOid, addDefOid, ruWP.getRuRuchanIsinMicOid());

			if (spOut.existsKey("BALANCE"))
				accBalance = spOut.get("BALANCE").toBigDecimal();
			else
				throw new KSPException(ErrorConstants.B014_errorCode, "Yatırımcının Rüçhan kıymet bakiyesi olmalıdır");

			if (accBalance.compareTo(balance) < 0)
				throw new KSPException(ErrorConstants.B014_errorCode, "Yatırımcının yeterli miktarda Rüçhan Kıymet bakiyesi olmalıdır");

			String memberId = null;
			SP memberIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");
			if (memberIdSP.existsKey("MBR_ID"))
				memberId = memberIdSP.getAsString("MBR_ID");

			SP spOutIhracci = RightUsingUtil.getAccountBalance(
			        RightUsingUtil.getAccountOidByClass(memberId, KSPConstants.IHRACCI_HAVUZ_HESABI),
					RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST), RightUsingUtil.getAddDefOid(RightUsingConstants.RIGHT_USING_ADD_DEF),
					ruWP.getRuIsinMicOid());

			BigDecimal[] invAmounts = RightUsingUtil.calculateAmounts(balance, ruWP.getRuRatio(), ruWP.getRuPrice());

			if (spOutIhracci.existsKey("BALANCE") && spOutIhracci.get("BALANCE").toBigDecimal().compareTo(invAmounts[1]) < 0)
				throw new KSPException(ErrorConstants.B001_errorCode, "Bakiye yetersiz.");

			BigDecimal[] balances = RightUsingUtil.calculateAmounts(balance, ruWP.getRuRatio(), ruWP.getRuPrice());
			BigDecimal yatirilmasiGerekenTl = balances[2];

			if (mbrClassCode.equals(KSPConstants.ARACI_KURULUS)) {
				if (RightUsingUtil.getBankAccBalance(mbrIdOid, RightUsingUtil.getCurrencyOid(RightUsingConstants.defaultCurrency4HK24))
						.compareTo(yatirilmasiGerekenTl) < 0)
					throw new KSPException(ErrorConstants.B030_errorCode, "Nakit hareketleri listesinde üye koduna ait yeterli bakiye olmalıdır");
			}

			checkRightUsingDate(mbrClassCode, new MKKDateTime(ruWP.getRuLastDate()), new MKKDateTime(ruWP.getRuLastTime()), today, now);

			BigDecimal kiymetAdedi = balance.multiply(ruWP.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
			kiymetAdedi = kiymetAdedi.setScale(3, BigDecimal.ROUND_DOWN);
			if (kiymetAdedi.signum() < 1)
				throw new KSPException(ErrorConstants.E905_errorCode, "");

			RightUsingUtil.getRuWpInvestorTotalAmount(RightUsingConstants.GIRIS, accOid, subAccOid, addDefOid, mbrIdOid, ruInfo.getObjid(), ruWP.getRuRuchanIsinMicOid(), balance);

			RuWpInvestor rwInv = new RuWpInvestor();
			rwInv.setComissionDate(new MKKDateTime(true).toDateString());
			rwInv.setExplanation(comment);

			wpInvRefNo = RightUsingUtil.generateHK24ReferenceNo();
			rwInv.setRefNo(wpInvRefNo);
			rwInv.setAccIdOid(accOid);
			rwInv.setBalance(balance.setScale(3, BigDecimal.ROUND_DOWN));
			rwInv.setOpStat(RightUsingConstants.GIRIS);
			rwInv.setRuRefOid(ruInfo.getObjid());
			rwInv.setSubAccOid(subAccOid);
			rwInv.setAddDefCodeOid(addDefOid);
			rwInv.setMbrIdOid(mbrIdOid);
			rwInv.setHcListOid(hcListOid);
			rwInv.setPlListOid(plListOid);
			rwInv.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			if (spIn.existsKey("ORDER_INDEX"))
				rwInv.setMsgSeqNo(spIn.get("ORDER_INDEX").toBigDecimal());
			else
				rwInv.setMsgSeqNo(new BigDecimal(1));
			rwInv.setProcessType(RightUsingConstants.processTypeHK24);
			rwInv.setProcessDate(new MKKDateTime(true).toDateString());
			rwInv.setProcessTime(new MKKDateTime(false).toTimeString());

			session.save(rwInv);

			session.flush();

			spOut.clear();

			spOut.put("REF_NO", wpInvRefNo);
			spOut.put("ORDER_INDEX", spIn.getAsString("ORDER_INDEX"));

			SP spNotif = new SP();
			spNotif.put("MBR_ID", mbrId);
			spNotif.put("ACC_NO", accNo);
			spNotif.put("SUB_ACC_CODE", subAccId);
			spNotif.put("RUCHAN_ISIN", RightUsingUtil.getIsinMicFromOid(ruWP.getRuRuchanIsinMicOid()).getAsString("ISIN"));
			spNotif.put("ADD_DEF_CODE", addDefCode);
			spNotif.put("BALANCE", balance);
			spNotif.put("EXPLANATION", "");
			spNotif.put("WP_INV_REF_NO", wpInvRefNo);
			spNotif.put("RU_REF_NO", hakKullandirimRefNo);
			spNotif.put("MSG_CHANNEL", channel);
			spNotif.put("TYPE", KSPConstants.HAK_KULLANIM);
			spNotif.put("SENDER_REFERENCE", spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "0");
			spNotif.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));

			if (rwInv.getPlListOid() != null && !rwInv.getPlListOid().equals("")) {
				SP plSp = RightUsingUtil.findPlListInformationByOid(rwInv.getPlListOid());

				String sdrMbrId = null;
				SP sdrMbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", plSp.getAsString("SENDER_MEMBER"), "");
				if (sdrMbrIdSP.existsKey("MBR_ID"))
					sdrMbrId = sdrMbrIdSP.getAsString("MBR_ID");
				spNotif.put("SENDER_MEMBER", sdrMbrId);

				spNotif.put("SENDER_ACCOUNT", RightUsingUtil.getAccountNoFromOid(plSp.getAsString("SENDER_ACCOUNT")));
				spNotif.put("CONTRACT_NO", plSp.getAsString("CONTRACT_NO"));
				spNotif.put("REASON", plSp.getAsString("REASON"));
				spNotif.put("PL_RCV_ACCOUNT", RightUsingUtil.getAccountNoFromOid(plSp.getAsString("PL_RCV_ACCOUNT")));
			}

			RightUsingUtil.makeNotification(spNotif, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK24NewLogNote",
					spIn.existsKey("NEW_TX"));
		}
		catch (Exception ex) {

			MkkLogger.log(MkkLevel.WARN, ex);

			SP spNotif = new SP();
			spNotif.put("MSG_CHANNEL", channel);
			spNotif.put("WP_INV_REF_NO", wpInvRefNo);
			spNotif.put("TYPE", KSPConstants.HAK_KULLANIM);
			spNotif.put("SENDER_REFERENCE", spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "0");
			spNotif.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			RightUsingUtil.makeNotification(spNotif, new KSPException(ex).getCode(), spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "", true);

			ExceptionHandler.throwException(ex);
		}
		finally {

		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_24_PROCESS_UPDATE <br>
	 * <b>Amac: </b>Bedelli Karşılığını yatıran Üye/Yatırımcı Değişiklik işlemlerini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK24 Güncelleme <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_24_PROCESS_UPDATE)
	public SP processOrder_UPDATE(SP spIn) throws KSPException {
		Session session = null;
		Iterator it = null;
		String refNo = "";
		String plListOid = "";
		String hcListOid = "";
		SP spOut = new SP();
		String channel = spIn.existsKey("MSG_CHANNEL") ? spIn.getAsString("MSG_CHANNEL") : "";

		try {
			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime now = new MKKDateTime(false);

			if (spIn.existsKey("TODAY"))
				today = new MKKDateTime(spIn.getAsString("TODAY"));

			if (spIn.existsKey("NOW"))
				now = new MKKDateTime(spIn.getAsString("NOW"));

			session = HibernateUtil.getSession();

			String mbrId = spIn.getAsString("MBR_ID");
			SP memberSp = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (memberSp.isEmpty())
				throw new KSPException(ErrorConstants.U001_errorCode, "Üye Kodu tanımlı olmalıdır");

			String mbrIdOid = memberSp.getAsString("MBR_OID");
			String accNo = spIn.getAsString("ACC_NO");
			String subAccId = spIn.getAsString("SUB_ACC_ID");
			String comment = spIn.existsKey("COMMENT") ? spIn.getAsString("COMMENT") : "";

			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK24_UPDATE);
			privilage.put("MBR_ID", mbrId);

			RightUsingUtil.askForPrivilage(privilage);

			String addDefCode = spIn.getAsString("ADD_DEF");
			if (addDefCode.equals(""))
				throw new KSPException(ErrorConstants.H074_errorCode, "Ek Tanım girilmelidir.");

			String addDefOid = spIn.existsKey("ADD_DEF_OID") ? spIn.getAsString("ADD_DEF_OID") : RightUsingUtil.getAddDefOid(addDefCode);

			BigDecimal balance = spIn.get("BALANCE").toBigDecimal();

			if (balance.compareTo(new BigDecimal(0)) < 1)
				throw new KSPException(ErrorConstants.TM369_errorCode, "Kullanılacak bakiye 0'dan büyük olmalıdır");

			refNo = spIn.getAsString("REF_NO");

			Query<?> query = session.createQuery("select ruiwpinv.refNo from RuWpInvestor ruiwpinv where ruiwpinv.refNo=:refNo");
			query.setParameter("refNo", refNo);
			List list = query.list();
			if (list.size() == 0)
				throw new KSPException(ErrorConstants.TM144_errorCode,
						"Bedelli karşılıklarını yatıran yatırımcı referans numarası tanımlı olmalıdır");

			query = session.createQuery(
					"select ruInfo.refNo from RightUsingInfo ruInfo, RuWpInvestor ruiwpinv where ruInfo.objid = ruiwpinv.ruRefOid and ruiwpinv.refNo=:refNo");
			query.setParameter("refNo", refNo);
			list = query.list();
			String hakKullandirimRefNo = list.get(0).toString();
			RightUsingInfo ruInfo = RightUsingUtil.getRUInfoByRefNo(hakKullandirimRefNo);
			if (ruInfo == null)
				throw new KSPException(ErrorConstants.TM144_errorCode, "Hak kullandırım referans numarası tanımlı olmalıdır");

			query = session.createQuery("select ruWP from RuInfoWithPrice ruWP where ruWP.ruRefOid=:ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.HK02_errorCode, "Referansı verilen Hak Kullandırım 'Bedelli' olmalıdır");
			RuInfoWithPrice ruWP = (RuInfoWithPrice) it.next();

			String accOid = RightUsingUtil.getAccountOid(mbrId, accNo);
			if (accOid == null)
				throw new KSPException(ErrorConstants.TM144_errorCode, "Hesap numarasi uyede tanimli degil");

			SP ruchanSp = RightUsingUtil.getIsinMicFromOid(ruWP.getRuRuchanIsinMicOid());
			String ruchanIsinOid = ruchanSp.getAsString("ISIN_OID");

			String subAccOid = spIn.existsKey("SUB_ACC_OID") ? spIn.getAsString("SUB_ACC_OID") : RightUsingUtil.getSubAccountFromCode(subAccId);

			if (subAccId.equals(KSPConstants.REHIN_ALINAN_KIYMETLER) || subAccId.equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {
				if (!spIn.existsKey("PL_LIST_OID")) // ekrandan giris yapildigi
													// zaman PL_LIST_OID olacak.
													// eger CSV ile ya da
													// mesajla giris yapilirsa
													// detaylardan yola cikarak
													// PL_LIST_OID bulunmasi
													// gerekecek.
				{
					if (!spIn.existsKey("PL_SDR_MEMBER") || !spIn.existsKey("PL_SDR_ACC") || !spIn.existsKey("PL_CONTRACT_NO")
							|| !spIn.existsKey("PL_REASON"))
						throw new KSPException(ErrorConstants.RT08_errorCode, "Rehin Teminat bilgilerinin eksiksiz olarak girilmesi gerekmektedir");

					String plMbrIdOid = null;
					SP plMbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("PL_SDR_MEMBER"), "", "");
					if (plMbrIdOidSP.existsKey("MBR_OID"))
						plMbrIdOid = plMbrIdOidSP.getAsString("MBR_OID");

					plListOid = RightUsingUtil.findPlListOidByDetails(accOid,
							subAccOid,
					        plMbrIdOid,
							RightUsingUtil.getAccountOid(spIn.getAsString("PL_SDR_MEMBER"), spIn.getAsString("PL_SDR_ACC")),
							spIn.getAsString("PL_CONTRACT_NO"),
							spIn.getAsString("PL_REASON"),
							RightUsingUtil.getAccountOid(mbrId, spIn.getAsString("PL_ALACAKLI_ACC")));
				}
				else
					plListOid = spIn.getAsString("PL_LIST_OID");

				if (plListOid == null || plListOid.equals(""))
					throw new KSPException(ErrorConstants.TM190_errorCode,
							"Rehin/Teminat listesinde gönderilen bilgilere uyan kayıt bulunmamaktadır");

				SP spPl = RightUsingUtil.getUniquePlBalance(plListOid, ruWP.getRuRuchanIsinMicOid(), addDefOid);
				if (spPl.existsKey("PL_BALANCE")) {
					BigDecimal plBalance = spPl.get("PL_BALANCE").toBigDecimal();
					if (plBalance.compareTo(spIn.get("BALANCE").toBigDecimal()) < 0)
						throw new KSPException(ErrorConstants.B079_errorCode,
								"Rüçhan kıymeti için; bedelli kullanılan ektanım için Rehin Teminat listesindeki detaya sahip bakiyesi kullanılan bakiyeden büyük olmalıdır.");
				}
				else
					throw new KSPException(ErrorConstants.B078_errorCode, "Rehin bakiye tablosunda iletilen rehin detayına sahip kayıt bulunamadı.");

			}

			if (KSPConstants.HACZ.equals(subAccId)) {
				if (spIn.existsKey("HC_LIST_OID"))
					hcListOid = spIn.getAsString("HC_LIST_OID");
				if (StringUtils.isEmpty(hcListOid))
					throw new KSPException(ErrorConstants.HK22_errorCode, "Haciz listesinde gönderilen bilgilere uyan kayıt bulunmamaktadır");
			}

			if (!spIn.existsKey("RU_MIC"))
				spIn.put("RU_MIC", RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("MIC"));

			SP senderAccountValidSP = new SP();
			senderAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);// "ACCOUNT_VALIDATE_ACCOUNT");
			senderAccountValidSP.put("MEMBER_ID", mbrId);
			senderAccountValidSP.put("ACC_NO", accNo);
			senderAccountValidSP.put("MIC_CODE", spIn.getAsString("RU_MIC"));
			senderAccountValidSP.put("USER_TYPE", RightUsingUtil.getDefinedUser(spIn.getAsString("SENDER")).getAsString("USER_TYPE"));
			senderAccountValidSP.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			senderAccountValidSP.put("MSG_FUNCTION", spIn.getAsString("PURPOSE"));
			senderAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			ServiceExecuter.execute(senderAccountValidSP);

			SP spOut1 = RightUsingUtil.getAccountBalance(accOid, subAccOid, addDefOid, ruWP.getRuRuchanIsinMicOid());

			BigDecimal accBalance;

			if (spOut1.existsKey("BALANCE"))
				accBalance = spOut1.get("BALANCE").toBigDecimal();
			else
				throw new KSPException(ErrorConstants.B014_errorCode, "Yatırımcının Rüçhan kıymet bakiyesi olmalıdır");

			if (accBalance.compareTo(balance) < 0)
				throw new KSPException(ErrorConstants.B056_errorCode, "Yatırımcının yeterli miktarda Rüçhan Kıymet bakiyesi olmalıdır");

			BigDecimal yatirilmasiGerekenTl = RightUsingUtil.calculateAmounts(balance, ruWP.getRuRatio(), ruWP.getRuPrice())[2];
			yatirilmasiGerekenTl = yatirilmasiGerekenTl.setScale(2, BigDecimal.ROUND_UP);

			String mbrClassCode = memberSp.getAsString("MBR_CLASS_CODE");

			if (mbrClassCode.equals(KSPConstants.ARACI_KURULUS))
				if (RightUsingUtil.getBankAccBalance(mbrIdOid, RightUsingUtil.getCurrencyOid(RightUsingConstants.defaultCurrency4HK24))
						.compareTo(yatirilmasiGerekenTl) < 0)
					throw new KSPException(ErrorConstants.B030_errorCode, "Nakit hareketleri listesinde üye koduna ait yeterli bakiye olmalıdır");

			checkRightUsingDate(mbrClassCode, new MKKDateTime(ruWP.getRuLastDate()), new MKKDateTime(ruWP.getRuLastTime()), today, now);

			query = session.createQuery("select rwinv from RuWpInvestor rwinv where rwinv.refNo=:refNo and rwinv.opStat=:opStat");
			query.setParameter("refNo", refNo);
			query.setParameter("opStat", RightUsingConstants.GIRIS);
			it = query.iterate();

			if (it.hasNext()) {

				RuWpInvestor rwInv = (RuWpInvestor) it.next();
				balance = balance.setScale(3, BigDecimal.ROUND_DOWN);
				if (!rwInv.getOpStat().equals(RightUsingConstants.GIRIS))
					throw new KSPException(ErrorConstants.TM145_errorCode,
							"Bedelli karşılıklarını yatıran yatırımcı referans numarasına ait kaydın durumu 'Giriş' olmalıdır");
				rwInv.setExplanation(comment);
				rwInv.setAccIdOid(accOid);
				rwInv.setBalance(balance);
				rwInv.setOpStat(RightUsingConstants.GIRIS);
				rwInv.setRuRefOid(ruInfo.getObjid());
				rwInv.setSubAccOid(subAccOid);
				rwInv.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				if (spIn.existsKey("ORDER_INDEX"))
					rwInv.setMsgSeqNo(spIn.get("ORDER_INDEX").toBigDecimal());
				else
					rwInv.setMsgSeqNo(new BigDecimal(1));
				rwInv.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				if (StringUtils.isNotEmpty(plListOid))
					rwInv.setPlListOid(plListOid);

				if (StringUtils.isNotEmpty(hcListOid))
					rwInv.setHcListOid(hcListOid);

				rwInv.setProcessDate(new MKKDateTime(true).toDateString());
				rwInv.setProcessTime(new MKKDateTime(false).toTimeString());
				session.update(rwInv);
				session.flush();

				spOut.put("REF_NO", refNo);

				SP spNotif = new SP();
				spNotif.put("MBR_ID", mbrId);
				spNotif.put("ACC_NO", accNo);
				spNotif.put("SUB_ACC_CODE", subAccId);
				spNotif.put("RUCHAN_ISIN", ruchanIsinOid);
				spNotif.put("ADD_DEF_CODE", addDefCode);
				spNotif.put("BALANCE", balance);
				spNotif.put("EXPLANATION", comment);
				spNotif.put("WP_INV_REF_NO", refNo);
				spNotif.put("RU_REF_NO", hakKullandirimRefNo);
				spNotif.put("MSG_CHANNEL", channel);
				spNotif.put("TYPE", KSPConstants.HAK_KULLANIM);
				spNotif.put("SENDER_REFERENCE", spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "0");
				spNotif.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));

				if (rwInv.getPlListOid() != null && !rwInv.getPlListOid().equals("")) {
					SP plSp = RightUsingUtil.findPlListInformationByOid(rwInv.getPlListOid());

					String sdrMbrId = null;
					SP sdrMbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", plSp.getAsString("SENDER_MEMBER"), "");
					if (sdrMbrIdSP.existsKey("MBR_ID"))
						sdrMbrId = sdrMbrIdSP.getAsString("MBR_ID");
					spNotif.put("SENDER_MEMBER", sdrMbrId);

					spNotif.put("SENDER_ACCOUNT", RightUsingUtil.getAccountNoFromOid(plSp.getAsString("SENDER_ACCOUNT")));
					spNotif.put("CONTRACT_NO", plSp.getAsString("CONTRACT_NO"));
					spNotif.put("REASON", plSp.getAsString("REASON"));
					spNotif.put("PL_RCV_ACCOUNT", RightUsingUtil.getAccountNoFromOid(plSp.getAsString("PL_RCV_ACCOUNT")));
				}

				RightUsingUtil.makeNotification(spNotif, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK24UpdateLogNote", false);
			}
			else
				throw new KSPException(ErrorConstants.TM144_errorCode,
						"Bedelli karşılıklarını yatıran yatırımcı referans numarası tanımlı olmalıdır");

		}
		catch (Exception e) {

			MkkLogger.log(MkkLevel.WARN, null, e);

			SP spNotif = new SP();
			spNotif.put("WP_INV_REF_NO", refNo);
			spNotif.put("MSG_CHANNEL", channel);
			spNotif.put("TYPE", KSPConstants.HAK_KULLANIM);
			spNotif.put("SENDER_REFERENCE", spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "0");
			spNotif.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			RightUsingUtil.makeNotification(spNotif, new KSPException(e).getCode(), spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "", true);

			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_24_PROCESS_APPROVE_FOR_BATCH)
	public SP processOrder_APPROVE_FOR_BATCH(SP spIn) throws KSPException {
		try {

			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK24_APPROVE);

			String mbrIdOid = null;
			SP mbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("SENDER_MEMBER"), "", "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			privilage.put("MBR_ID_OID", mbrIdOid);
			RightUsingUtil.askForPrivilage(privilage);

			Session session = HibernateUtil.getSession();

			Query<RuWpInvestor> query = session.createQuery("select r from RuWpInvestor r where r.refNo=:refNo");
			query.setParameter("refNo", spIn.getAsString("REF_NO"));

			Iterator<RuWpInvestor> it = query.iterate();
			if (it.hasNext()) {
				RuWpInvestor ruWpInv = it.next();

				ruWpInv.setOpStat(RightUsingConstants.ONAY);
				ruWpInv.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				session.saveOrUpdate(ruWpInv);
				session.flush();
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return spIn;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_24_PROCESS_APPROVE_INNER <br>
	 * <b>Amac: </b>Bedelli Karşılığını yatıran Yatırımcı Onay işlemini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK24 Onay <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_24_PROCESS_APPROVE_INNER)
	public SP processOrder_APPROVE(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;
		String refNo = spIn.getAsString("REF_NO");
		String mbrId;
		BigDecimal balance;
		BigDecimal accBalance;
		MKKDateTime today = new MKKDateTime(true);
		MKKDateTime now = new MKKDateTime(false);
		String channel = spIn.existsKey("MSG_CHANNEL") ? spIn.getAsString("MSG_CHANNEL") : "";
		RightUsingInfo ruInfo;
		RuInfoWithPrice ruWP;

		try {

			if (spIn.existsKey("TODAY"))
				today = new MKKDateTime(spIn.getAsString("TODAY"));

			if (spIn.existsKey("NOW"))
				now = new MKKDateTime(spIn.getAsString("NOW"));

			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select ruWPinv from RuWpInvestor ruWPinv where ruWPinv.refNo=:refNo");
			query.setParameter("refNo", refNo);
			List list = query.list();

			if (list.size() <= 0)
				throw new KSPException(ErrorConstants.TM144_errorCode,
						"Bedelli karşılıklarını yatıran yatırımcı referans numarası tanımlı olmalıdır");

			RuWpInvestor ruWpInv = (RuWpInvestor) list.get(0);
			query = session.createQuery("select ruWP from RuInfoWithPrice ruWP where ruWP.ruRefOid = :ruRefOid");
			query.setParameter("ruRefOid", ruWpInv.getRuRefOid());
			list = query.list();

			if (list.size() <= 0)
				throw new KSPException(ErrorConstants.TM144_errorCode,
						"Bedelli karşılıklarını yatıran yatırımcı referans numarası tanımlı olmalıdır");

			ruWP = (RuInfoWithPrice) list.get(0);

			ruInfo = session.get(RightUsingInfo.class, ruWP.getRuRefOid());

			session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(ruWpInv);
			session.refresh(ruWpInv);

			if (!(ruWpInv.getOpStat().equals(RightUsingConstants.GIRIS) || ruWpInv.getOpStat().equals(RightUsingConstants.INQUEUE)
					|| (CacheUtil.getGeneralParamByKeyCode("HK2428_ONAY_TIP", "1").getKeyValue().equals("2") && ruWpInv.getOpStat().equals(RightUsingConstants.ONAY))))
				throw new KSPException(ErrorConstants.TM145_errorCode,
						"Bedelli karşılıklarını yatıran yatırımcı referans numarasına ait kaydın durum kodu 'GİRİŞ(G)' olmalıdır");

			SP spAcc = RightUsingUtil.getAccountFromOid(ruWpInv.getAccIdOid());
			mbrId = spAcc.getAsString("MEMBER_ID");
			balance = ruWpInv.getBalance();

			String accOid = ruWpInv.getAccIdOid();
			String subAccOid = ruWpInv.getSubAccOid();

			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK24_APPROVE);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			RightUsingUtil.askForPrivilage(privilage);

			if (!spIn.existsKey("RU_MIC"))
				spIn.put("RU_MIC", RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("MIC"));

			SP spOut1 = RightUsingUtil.getAccountBalance(accOid, subAccOid, ruWpInv.getAddDefCodeOid(), ruWP.getRuRuchanIsinMicOid());

			if (spOut1.existsKey("BALANCE"))
				accBalance = spOut1.get("BALANCE").toBigDecimal();
			else
				throw new KSPException(ErrorConstants.B014_errorCode, "Yatırımcının Rüçhan kıymet bakiyesi olmalıdır");

			if (accBalance.compareTo(balance) < 0)
				throw new KSPException(ErrorConstants.B014_errorCode, "Yatırımcının Rüçhan kıymet bakiyesi olmalıdır");

			BigDecimal kiymetAdedi = ruWpInv.getBalance().multiply(ruWP.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
			kiymetAdedi = kiymetAdedi.setScale(3, BigDecimal.ROUND_DOWN);

			String mbrClassCode;
			if (spIn.existsKey("MBR_CLASS_CODE"))
				mbrClassCode = spIn.getAsString("MBR_CLASS_CODE");
			else {
				SP memberSp = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
				if (memberSp.isEmpty())
					throw new KSPException(ErrorConstants.U001_errorCode, "Üye Kodu tanımlı olmalıdır");
				mbrClassCode = memberSp.getAsString("MBR_CLASS_CODE");
			}

			checkRightUsingDate(mbrClassCode, new MKKDateTime(ruWP.getRuLastDate()), new MKKDateTime(ruWP.getRuLastTime()), today, now);

			if (CacheUtil.getGeneralParamByKeyCode("HK2428_ONAY_TIP", "1").getKeyValue().equals("1"))
				ruWpInv.setOpStat(RightUsingConstants.ONAY);
			else
				ruWpInv.setOpStat(RightUsingConstants.KABUL_ONAY);

			// Hak Kullanim Bedelli Karsiligini Yatiran Yatirimci Kayit Talimati
			// olusturulur
			// Yatirimcinin Ruchan Bakiyesi azaltilir.
			// Hesabın Rüçhan bakiyesi azaltılır.

			SP exitHCSp = RightUsingUtil.createInstruction(today.toString(),
					ruWpInv.getMbrIdOid(),
					"",
					ruWpInv.getAccIdOid(),
					"",
					ruWpInv.getSubAccOid(),
					RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
					ruWP.getRuRuchanIsinMicOid(),
					ruWpInv.getAddDefCodeOid(),
					ruWpInv.getBalance(),
					KSPConstants.HAK_KULLANIM_BEDELLI_KARSILIGINI_YATIRAN_YATIRIMCI_KAYIT_TALIMATI,
					spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("ORDER_INDEX"),
					RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);

			// Ihracci uyenin Bedelli Hak Kullanim sonucunda verilecek kiymet
			// havuz bakiyesine ait Ek Tanim Kodu "X" olan kayit azaltilir.
			// eger Hak kullandirim ek tanimi X degil ise normal talimat. X ise
			// iz kaydi olusturulur.

			String memberId = null;
			SP memberIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");
			if (memberIdSP.existsKey("MBR_ID"))
				memberId = memberIdSP.getAsString("MBR_ID");

			
			// Bedelli Hak Kullanim Aktarim Talimati Olusturulur.
			// İhraçcı havuz hesabından yatırımcı hesabına Bedelli Hak Kullanım
			// Aktarım Talimatı oluşturulur.

			SP instSp = RightUsingUtil.createInstruction(today.toString(),
					"",
					ruWpInv.getMbrIdOid(),
					"", 
					ruWpInv.getAccIdOid(),
					RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
					ruWpInv.getSubAccOid(),
					ruWP.getRuIsinMicOid(),
					ruWpInv.getAddDefCodeOid(),
					kiymetAdedi,
					KSPConstants.BEDELLI_HAK_KULLANIM_AKTARIM_TALIMATI,
					spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("ORDER_INDEX"),
					KSPConstants.ANLIK,
					RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);

			ruWpInv.setInstOid(instSp.getAsString("MKK_INST_OID"));
			ruWpInv.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			ruWpInv.setMsgSeqNo(spIn.get("ORDER_INDEX").toBigDecimal());

			if (StringUtils.isNotEmpty(ruWpInv.getPlListOid())) {
				SP plExitSp = RightUsingUtil.insertPlExitEntryWithPlOid(ruWpInv.getPlListOid(),
						RightUsingConstants.exitPlReason,
						spIn.getAsString("MESSAGE_OID"),
						ruWpInv.getMsgSeqNo(),
						spIn.getAsString("SENDER"),
						ruWP.getRuRuchanIsinMicOid(),
						ruWpInv.getAddDefCodeOid(),
						ruWpInv.getBalance());

				if (plExitSp.existsKey("HAS_BALANCE_ENTRY")) {
					if (!plExitSp.get("HAS_BALANCE_ENTRY").toBoolean()) {
						throw new KSPException(ErrorConstants.B078_errorCode,
								"Rehin bakiye tablosunda iletilen rehin detayına sahip kayıt bulunamadı.");
					}
				}

				RightUsingUtil.insertNewPlEntry(ruWpInv.getPlListOid(),
						"HK",
						spIn.getAsString("MESSAGE_OID"),
						ruWpInv.getMsgSeqNo(),
						spIn.getAsString("SENDER"),
						ruWP.getRuIsinMicOid(),
						ruWpInv.getAddDefCodeOid(),
						kiymetAdedi);

			}
			else if (StringUtils.isNotEmpty(ruWpInv.getHcListOid())) {
				RightUsingUtil.exitHcTransaction(ruWpInv.getHcListOid(), ruWP.getRuRuchanIsinMicOid(), ruWpInv.getAddDefCodeOid(),
						ruWpInv.getBalance(), RightUsingConstants.exitHcReason, exitHCSp.getAsString("MKK_INST_OID"));
				RightUsingUtil.insertNewHcTransaction(ruWpInv.getHcListOid(), ruWP.getRuIsinMicOid(), ruWpInv.getAddDefCodeOid(),
						"BEDELLI ISIN GIRIS", kiymetAdedi, ruWP.getRuRuchanIsinMicOid(), instSp.getAsString("MKK_INST_OID"));
			}

			ruWpInv.setProcessDate(new MKKDateTime(true).toDateString());
			ruWpInv.setProcessTime(new MKKDateTime(false).toTimeString());
			session.update(ruWpInv);
			session.flush();

			SP spNotif = new SP();
			spNotif.put("MSG_CHANNEL", channel);
			spNotif.put("WP_INV_REF_NO", refNo);
			spNotif.put("TYPE", KSPConstants.HAK_KULLANIM);
			spNotif.put("SENDER_REFERENCE", spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "0");
			spNotif.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			RightUsingUtil.makeNotification(spNotif, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_HK24_APPROVE, KSPConstants.HAK_KULLANIM, "HK24ApprovelogNote",
					false);

			spIn.put("ISIN", RightUsingUtil.getIsinFromIsinMicOid(ruWP.getRuRuchanIsinMicOid()));
			spIn.put("INVS_REF", ruWpInv.getRefNo());
			spIn.put("AMOUNT", ruWpInv.getBalance());
			spIn.put("ACC_NO", RightUsingUtil.getAccountNoFromOid(ruWpInv.getAccIdOid()));
			spIn.put("SWIFT_PROCESS_REF", ruWP.getSwiftProcessRef());

			String mbrIdOid = null;
			SP mbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("MBR_ID"), "", "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			spIn.put("MBR_BIC", RightUsingUtil.getMbrBicCode(mbrIdOid, KSPConstants.BIC_CODE_BRANCH));

			RightUsingUtil.makeSwiftNotifForMembers(spIn, RightUsingConstants.PURPOSE_MT567EPRC, KSPConstants.SWIFT_NOTIF_PARAM_MT567);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);

			SP spNotif = new SP();
			spNotif.put("WP_INV_REF_NO", refNo);
			spNotif.put("MSG_CHANNEL", channel);
			spNotif.put("TYPE", KSPConstants.HAK_KULLANIM);
			spNotif.put("SENDER_REFERENCE", spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "0");
			spNotif.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			RightUsingUtil.makeNotification(spNotif, new KSPException(e).getCode(), spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_HK24_APPROVE, KSPConstants.HAK_KULLANIM, "", true);

			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_24_PROCESS_CANCEL <br>
	 * <b>Amac: </b>Bedelli Karşılığını yatıran Yatırımcı İptal işlemini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK24 İptal <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_24_PROCESS_CANCEL)
	public SP processOrder_CANCEL(SP spIn) throws KSPException {
		SP spOut = new SP();

		String refNo = spIn.getAsString("REF_NO");
		Session session = null;
		Iterator it = null;
		String channel = spIn.existsKey("MSG_CHANNEL") ? spIn.getAsString("MSG_CHANNEL") : "";

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select ruWpinvestor from RuWpInvestor ruWpinvestor where ruWpinvestor.refNo=:rurefNo");
			query.setParameter("rurefNo", refNo);
			it = query.iterate();

			if (it.hasNext()) {

				RuWpInvestor ruWpInvestor = (RuWpInvestor) it.next();

				SP privilage = new SP();
				privilage.put("USER_CODE", spIn.getAsString("SENDER"));
				privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
				privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK24_CANCEL);

				String memberId = null;
				SP memberIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruWpInvestor.getMbrIdOid(), "");
				if (memberIdSP.existsKey("MBR_ID"))
					memberId = memberIdSP.getAsString("MBR_ID");
				privilage.put("MBR_ID", memberId);

				RightUsingUtil.askForPrivilage(privilage);

				if (!(ruWpInvestor.getOpStat().equals(RightUsingConstants.GIRIS) || ruWpInvestor.getOpStat().equals(RightUsingConstants.INQUEUE)
						|| (CacheUtil.getGeneralParamByKeyCode("HK2428_ONAY_TIP", "1").getKeyValue().equals("2") && ruWpInvestor.getOpStat().equals(RightUsingConstants.ONAY))))
					throw new KSPException(ErrorConstants.TM145_errorCode,
							"Bedelli karşılıklarını yatıran yatırımcı referans numarasına ait kaydın durum kodu 'GİRİŞ' olmalıdır");

				ruWpInvestor.setOpStat(RightUsingConstants.IPTAL);
				ruWpInvestor.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));

				if (spIn.existsKey("ORDER_INDEX"))
					ruWpInvestor.setMsgSeqNo(spIn.get("ORDER_INDEX").toBigDecimal());
				else
					ruWpInvestor.setMsgSeqNo(new BigDecimal(1));

				ruWpInvestor.setProcessDate(new MKKDateTime(true).toDateString());
				ruWpInvestor.setProcessTime(new MKKDateTime(false).toTimeString());

				session.update(ruWpInvestor);
				session.flush();

				SP spNotif = new SP();
				spNotif.put("WP_INV_REF_NO", refNo);
				spNotif.put("MSG_CHANNEL", channel);
				spNotif.put("TYPE", KSPConstants.HAK_KULLANIM);
				spNotif.put("SENDER_REFERENCE", spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "0");
				spNotif.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
				RightUsingUtil.makeNotification(spNotif, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK24CancelLogNote",
						spIn.existsKey("NEW_TX"));
			}
			else
				throw new KSPException(ErrorConstants.TM144_errorCode,
						"Bedelli karşılıklarını yatıran yatırımcı referans numarası tanımlı olmalıdır");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);

			SP spNotif = new SP();
			spNotif.put("WP_INV_REF_NO", refNo);
			spNotif.put("MSG_CHANNEL", channel);
			spNotif.put("TYPE", KSPConstants.HAK_KULLANIM);
			spNotif.put("SENDER_REFERENCE", spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "0");
			spNotif.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			RightUsingUtil.makeNotification(spNotif, new KSPException(e).getCode(), spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "", true);

			String orderIndex = spIn.existsKey("ORDER_INDEX") ? spIn.getAsString("ORDER_INDEX") : "1";
			updateWPInvsStatus(refNo, orderIndex, RightUsingConstants.HATALI, spIn.getAsString("MESSAGE_OID"), new KSPException(e).getCode());

			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * MKK_HK_HK24_PROCESS_ALL
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_HK24_PROCESS_ALL)
	public SP processAll(SP spIn) throws KSPException {

		spIn.put(RightUsingConstants.KANAL, RightUsingConstants.KANAL_TUM_HESAPLARI_KULLAN);

		Session session = null;
		Iterator balIter = null;
		SP spOut;
		String mbrClassCode = spIn.getAsString("MBR_CLASS_CODE");
		String mbrOid = spIn.getAsString("MBR_OID");
		int orderIndex = 1;
		SP refNoSp = new SP(spIn);

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select ruwp.ruRuchanIsinMicOid from RightUsingInfo ruinfo, RuInfoWithPrice ruwp " +
					"where ruinfo.objid=ruwp.ruRefOid and ruinfo.refNo=:refNo");
			query.setParameter("refNo", spIn.getAsString("HAK_KULLANDIRIM_REF_NO"));
			List list = query.list();

			if (list.size() <= 0)
				throw new KSPException(ErrorConstants.TM138_errorCode, "Hak Kullandırım Referans numarası sistemde tanımlı olmalıdır");

			String isinMicOid = list.get(0).toString();

			Query balQuery = session
					.createQuery("select bal.balance, aim.mbrAccNo, sacc.subAccCode, sad.addDefCode, aim.account.objid "
							+ "from AccsInMbr aim, Balance bal, "
							+ "SubAccount sacc, SecAdditionalDef sad "
							+ "where bal.isLast = 'E' "
							+ "and bal.balance > 0 "
							+ "and aim.account.objid=bal.accountOid "
							+ "and aim.memberByMbrIdOid.objid=:mbrIdOid "
							+ "and bal.isinMicOid = :isinMicOid "
							+ "and sacc.objid = bal.subAccountOid "
							+ "and sad.objid = bal.addDefCodeOid");
			balQuery.setParameter("mbrIdOid", mbrOid);
			balQuery.setParameter("isinMicOid", isinMicOid);
			balIter = balQuery.iterate();

			String kaydbohOid = "";
			if (mbrClassCode.equals(KSPConstants.IHRACCI)) {
				spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
				spIn.put("MEMBER_OID", mbrOid);
				spIn.put("ACC_CLASS", KSPConstants.KAYDI_BILINMEYEN_ORTAK_HESABI);
				SP accClassSp = ServiceExecuter.execute(spIn);

				if (accClassSp.existsKey("ACC_OID"))
					kaydbohOid = accClassSp.getAsString("ACC_OID");
			}

			for (balIter = balQuery.iterate(); balIter.hasNext();) {
				Object[] row = (Object[]) balIter.next();
				BigDecimal balance = new BigDecimal(row[0].toString());
				String accNo = row[1].toString();
				String subAccCode = row[2].toString();
				String addDefCode = row[3].toString();
				String accIdOid = row[4].toString();
				if (!subAccCode.equals(KSPConstants.HACZ) &&
						!subAccCode.equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
						!subAccCode.equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {
					if (balance.compareTo(new BigDecimal("0")) <= 0)
						continue;

					if (accIdOid.equals(kaydbohOid))
						continue;

					spIn.put("ACC_NO", accNo);
					spIn.put("SUB_ACC_ID", subAccCode);
					spIn.put("COMMENT", "HEPSİNİ KULLAN");
					spIn.put("ADD_DEF", addDefCode);
					spIn.put("BALANCE", balance);
					spIn.put("ORDER_INDEX", orderIndex);
					spIn.put("MBR_OID", mbrOid);
					spIn.put("MBR_CLASS_CODE", mbrClassCode);
					orderIndex++;
					spIn.setServiceName(MksServiceEnum.MKK_HK_24_PROCESS_NEW);
					try {
						spOut = ServiceExecuter.executeInNewTx(spIn);
						int index = refNoSp.getSize("REFERENCES");
						refNoSp.put("REFERENCES", index, "REF_NO", spOut.getAsString("REF_NO"));
						refNoSp.put("REFERENCES", index, "ORDER_INDEX", orderIndex);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, null, e);
					}
				}
			}

			SP distSp = new SP();
			distSp.setServiceName(MksServiceEnum.MKK_FIND_DISTLIST_BY_MBR_ISIN);
			distSp.put("MKK_HC_MBR_OID", mbrOid);
			distSp.put("MKK_HC_ISIN_MIC_OID", isinMicOid);
			distSp = ServiceExecuter.execute(distSp);

			for (int i = 0; i < distSp.getSize("LIST"); i++) {
				if (distSp.get("LIST", i, "BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) <= 0)
					continue;

				spIn.put("ACC_NO", RightUsingUtil.getAccountNoFromOid(distSp.getAsString("LIST", i, "ACC_OID")));
				spIn.put("SUB_ACC_ID", KSPConstants.HACZ);
				spIn.put("COMMENT", "HEPSİNİ KULLAN");
				spIn.put("ADD_DEF", RightUsingUtil.getAddDefCode(distSp.getAsString("LIST", i, "ADD_DEF_CODE_OID")));
				spIn.put("BALANCE", distSp.getAsString("LIST", i, "BALANCE"));
				spIn.put("MBR_OID", mbrOid);
				spIn.put("MBR_CLASS_CODE", mbrClassCode);
				spIn.put("HC_LIST_OID", distSp.getAsString("LIST", i, "HC_LIST_OID"));
				spIn.put("ORDER_INDEX", orderIndex);
				orderIndex++;
				spIn.setServiceName(MksServiceEnum.MKK_HK_24_PROCESS_NEW);
				try {
					spOut = ServiceExecuter.executeInNewTx(spIn);// HK24.processOrder_NEW(spIn);
					int index = refNoSp.getSize("REFERENCES");
					refNoSp.put("REFERENCES", index, "REF_NO", spOut.getAsString("REF_NO"));
					refNoSp.put("REFERENCES", index, "ORDER_INDEX", orderIndex);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}
			}

			SP plSp = new SP();
			plSp.setServiceName(MksServiceEnum.MKK_GET_PLBALANCE_BY_ISIN_MBR);
			plSp.put("RCV_MBR_OID", mbrOid);
			plSp.put("ISIN_MIC_OID", isinMicOid);
			plSp = ServiceExecuter.execute(plSp);

			for (int i = 0; i < plSp.getSize("BALANCE"); i++) {
				if (plSp.get("BALANCE", i, "BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) <= 0)
					continue;

				spIn.put("ACC_NO", RightUsingUtil.getAccountNoFromOid(plSp.getAsString("BALANCE", i, "RCV_ACC_OID")));
				spIn.put("SUB_ACC_ID", RightUsingUtil.getSubAccountFromOid(plSp.getAsString("BALANCE", i, "RCV_SUB_ACC_OID")));
				spIn.put("COMMENT", "HEPSİNİ KULLAN");
				spIn.put("ADD_DEF", RightUsingUtil.getAddDefCode(plSp.getAsString("BALANCE", i, "ADD_DEF_CODE_OID")));
				spIn.put("BALANCE", plSp.getAsString("BALANCE", i, "BALANCE"));
				spIn.put("MBR_OID", mbrOid);
				spIn.put("MBR_CLASS_CODE", mbrClassCode);
				spIn.put("PL_LIST_OID", plSp.getAsString("BALANCE", i, "PL_OID"));
				spIn.put("ORDER_INDEX", orderIndex);
				orderIndex++;
				spIn.setServiceName(MksServiceEnum.MKK_HK_24_PROCESS_NEW);
				try {
					spOut = ServiceExecuter.executeInNewTx(spIn);
					int index = refNoSp.getSize("REFERENCES");
					refNoSp.put("REFERENCES", index, "REF_NO", spOut.getAsString("REF_NO"));
					refNoSp.put("REFERENCES", index, "ORDER_INDEX", orderIndex);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}
			}
			plSp = null;

			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK24_APPROVE);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			RightUsingUtil.askForPrivilage(privilage);

			refNoSp.put("AUTO_APPROVE", true);

			SP approveSP = new SP();
			approveSP.putAll(refNoSp);
			approveSP.removeAll("REFERENCES");

			for (int j = 0; j < refNoSp.getSize("REFERENCES"); j++) {
				approveSP.put("REF_NO", refNoSp.getAsString("REFERENCES", j, "REF_NO"));
				approveSP.put("ORDER_INDEX", refNoSp.getAsString("REFERENCES", j, "ORDER_INDEX"));
				approveSP.setServiceName(CacheUtil.getGeneralParamByKeyCode("HK2428_ONAY_TIP", "1").getKeyValue().equals("1") ? MksServiceEnum.MKK_HK_HK24_PROCESS_APPROVE_ALL
						: MksServiceEnum.SERVICE_HK_24_PROCESS_APPROVE_FOR_BATCH);
				ServiceExecuter.execute(approveSP);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(balIter);

		}
		return spIn;
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_24_PROCESS_APPROVE_RECORDS <br>
	 * Hak Kullanım giriş işlemlerini yapar.</br>
	 * 
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_24_PROCESS_APPROVE_RECORDS)
	public SP processApproveRecords(SP spIn) throws KSPException {

		SP spOut = new SP();
		SP processSp = new SP();
		processSp.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));
		processSp.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
		processSp.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
		processSp.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
		processSp.put("SENDER", spIn.getAsString("SENDER"));
		processSp.put("TYPE", spIn.getAsString("TYPE"));
		processSp.put("PURPOSE", spIn.getAsString("PURPOSE"));
		processSp.put("MSG_CHANNEL", spIn.getAsString("MSG_CHANNEL"));

		for (int i = 0; i < spIn.getSize("REFERENCE_ALL"); i++) {
			try {
				processSp.put("REF_NO", spIn.get("REFERENCE_ALL", i, "REF_NO").toString());
				processSp.put("ORDER_INDEX", spIn.getAsString("REFERENCE_ALL", i, "ORDER_INDEX"));
				if (spIn.getAsString("PURPOSE").equals("APPROVE_ALLOTMENT_RESPONSE")) {
					processSp.put("AUTO_APPROVE", true);
					processSp.put("KANAL", spIn.getAsString("KANAL"));
					processSp.setServiceName(CacheUtil.getGeneralParamByKeyCode("HK2428_ONAY_TIP", "1").getKeyValue().equals("1") ? MksServiceEnum.MKK_HK_HK24_PROCESS_APPROVE_ALL
							: MksServiceEnum.SERVICE_HK_24_PROCESS_APPROVE_FOR_BATCH);
					spOut = ServiceExecuter.executeInNewTx(processSp);
				}
				else {
					processSp.setServiceName(MksServiceEnum.MKK_HK_24_PROCESS_CANCEL);
					ServiceExecuter.executeInNewTx(processSp);
				}
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.MKK_HK_HK24_PROCESS_APPROVE_ALL)
	public static SP processOrderApproveAll(SP spIn) throws KSPException {
		String refNo = null;
		try {
			refNo = spIn.getAsString("REF_NO");
			spIn.setServiceName(MksServiceEnum.MKK_HK_HK24_PROCESS_APPROVE_ALL_INNER);
			return ServiceExecuter.executeInNewTx(spIn);
		}
		catch (Exception e) {
			RightUsingInfo ruInfo = null;
			if (StringUtils.isNotEmpty(refNo))
				ruInfo = RightUsingUtil.getRUInfoByRefNo(refNo);

			if (ruInfo != null && (ruInfo.getOpStat().equals(RightUsingConstants.ONAY) || ruInfo.getOpStat().equals(RightUsingConstants.KABUL_ONAY))) {
				MkkLogger.log(MkkLevel.INFO, "MKK_HK_HK24_PROCESS_APPROVE_ALL_INNER >> RefNo [ " + refNo + " ] Basarili tamamlanan islem tekrar hata aldi. Hata dikkate alinmadi ! Alinan Hata :", e);
			}
			else {
				MkkLogger.log(MkkLevel.INFO, "Error occured while calling MKK_HK_HK24_PROCESS_APPROVE_ALL_INNER service. RefNo: " + (refNo != null ? refNo : " is null"), e);

				refNo = (refNo != null) ? refNo : "";
				String errorCode = new KSPException(e).getCode();
				String orderIndex = spIn.getAsString("ORDER_INDEX");
				String messageOid = spIn.getAsString("MESSAGE_OID");

				updateWPInvsStatus(refNo, orderIndex, RightUsingConstants.HATALI, messageOid, errorCode);

				RightUsingUtil.makeNotification(spIn, errorCode, orderIndex, messageOid, spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_HK24_APPROVE, KSPConstants.HAK_KULLANIM, "",
				        true);
			}

			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	@MksService(serviceName = MksServiceEnum.MKK_HK_HK24_PROCESS_APPROVE_ALL_INNER)
	public static SP processOrderApproveAllInner(SP spIn) throws KSPException {
		Session session = null;
		RuWpInvestor ruWpInv = null;
		try {
			session = HibernateUtil.getSession();
			SP detailSp = new SP();
			SP cashSp = new SP();
			Set ruOidSet = new HashSet();
			SP referenceSp = new SP();

			Query<?> query = session.createQuery(
					"select ruinfo, ruWP, ruWPinv from RightUsingInfo ruinfo, RuInfoWithPrice ruWP, RuWpInvestor ruWPinv where ruWP.ruRefOid = ruinfo.objid and ruWPinv.ruRefOid = ruinfo.objid and ruWPinv.refNo=:refNo");
			query.setParameter("refNo", spIn.getAsString("REF_NO"));
			List list = query.list();
			if (list.size() <= 0)
				throw new KSPException(ErrorConstants.TM144_errorCode,
						"Bedelli karşılıklarını yatıran yatırımcı referans numarası tanımlı olmalıdır");

			Object[] row = (Object[]) query.iterate().next();
			RightUsingInfo ruInfo = (RightUsingInfo) row[0];
			RuInfoWithPrice ruWP = (RuInfoWithPrice) row[1];
			ruWpInv = (RuWpInvestor) row[2];
			spIn.put("RU_INFO_OID", ruInfo.getObjid());
			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK24_APPROVE);
			
			String memberIdOid = null;
			SP memberIdOidIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("SENDER_MEMBER"), "", "");
			if (memberIdOidIdOidSP.existsKey("MBR_OID"))
				memberIdOid = memberIdOidIdOidSP.getAsString("MBR_OID");
			
			privilage.put("MBR_ID_OID",
					((spIn.existsKey("MSG_CHANNEL") && spIn.get("MSG_CHANNEL").toInteger() == BaseConstants.CHANNEL_SWIFT)
							|| (spIn.existsKey("MSG_CHANNEL") && spIn.get("MSG_CHANNEL").toInteger() == BaseConstants.CHANNEL_INTERNAL))
			                        ? memberIdOid
			                        : ruWpInv.getMbrIdOid());
			RightUsingUtil.askForPrivilage(privilage);

			if (!(ruWpInv.getOpStat().equals(RightUsingConstants.GIRIS) || ruWpInv.getOpStat().equals(RightUsingConstants.INQUEUE) || ruWpInv.getOpStat().equals(RightUsingConstants.ONAY))) {
				MkkLogger.log(MkkLevel.INFO, "HK24 MKK_HK_HK24_PROCESS_APPROVE_ALL LOG2_  ruWpInv: " + ruWpInv.getObjid() + " ruInfo: " + ruInfo.getObjid());
				SP spNotif = new SP();
				String channel = spIn.existsKey("MSG_CHANNEL") ? spIn.getAsString("MSG_CHANNEL") : "";
				spNotif.put("MSG_CHANNEL", channel);
				spNotif.put("WP_INV_REF_NO", spIn.getAsString("REF_NO"));
				spNotif.put("TYPE", KSPConstants.HAK_KULLANIM);
				spNotif.put("SENDER_REFERENCE", spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "0");
				spNotif.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
				RightUsingUtil.makeNotification(spNotif, ErrorConstants.TM145_errorCode, spIn.getAsString("ORDER_INDEX"),
						spIn.getAsString("MESSAGE_OID"), spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_HK24_APPROVE,
						KSPConstants.HAK_KULLANIM, "", spIn.existsKey("NEW_TX"));

				throw new KSPException(ErrorConstants.TM145_errorCode,
						"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarasına ait kaydın durum kodu='GR' olmalıdır.");

			}

			if (ruWpInv.getSubAccOid().equals(KSPConstants.REHIN_ALINAN_KIYMETLER)
					|| ruWpInv.getSubAccOid().equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {
				MkkLogger.log(MkkLevel.INFO, "HK24 MKK_HK_HK24_PROCESS_APPROVE_ALL LOG3_  ruWpInv: " + ruWpInv.getObjid() + " ruInfo: " + ruInfo.getObjid());
				SP spPl = RightUsingUtil.getUniquePlBalance(ruWpInv.getPlListOid(), ruWP.getRuRuchanIsinMicOid(), ruWpInv.getAddDefCodeOid());
				if (spPl.existsKey("PL_BALANCE")) {
					BigDecimal plBalance = spPl.get("PL_BALANCE").toBigDecimal();
					if (plBalance.compareTo(ruWpInv.getBalance()) < 0)
						throw new KSPException(ErrorConstants.B079_errorCode,
								"Rüçhan kıymeti için; bedelli kullanılan ektanım için Rehin Teminat listesindeki detaya sahip bakiyesi kullanılan bakiyeden büyük olmalıdır.");
				}
				else {
					throw new KSPException(ErrorConstants.B078_errorCode, "Rehin bakiye tablosunda iletilen rehin detayına sahip kayıt bulunamadı.");
				}
			}

			BigDecimal[] invAmounts = RightUsingUtil.calculateAmounts(ruWpInv.getBalance(), ruWP.getRuRatio(), ruWP.getRuPrice());

			referenceSp.put("REF_NO", spIn.getAsString("REF_NO"));
			referenceSp.put("ORDER_INDEX", spIn.getAsString("ORDER_INDEX"));

			if (detailSp.getSize(ruInfo.getObjid()) == 0) {
				MkkLogger.log(MkkLevel.INFO, "HK24 MKK_HK_HK24_PROCESS_APPROVE_ALL LOG4_  ruWpInv: " + ruWpInv.getObjid() + " ISIN_AMOUNT " + invAmounts[1] + "CASH_AMOUNT" + invAmounts[2]);
				detailSp.put(ruInfo.getObjid(), 0, "ISIN_AMOUNT", invAmounts[1]);
				detailSp.put(ruInfo.getObjid(), 0, "ADD_DEF_CODE_OID", ruWpInv.getAddDefCodeOid());
				cashSp.put(ruInfo.getObjid(), 0, "MBR_ID_OID", ruWpInv.getMbrIdOid());
				cashSp.put(ruInfo.getObjid(), 0, "CASH_AMOUNT", invAmounts[2]);
				ruOidSet.add(ruInfo.getObjid());
			}
			else {
				MkkLogger.log(MkkLevel.INFO, "HK24 MKK_HK_HK24_PROCESS_APPROVE_ALL LOG5_  ruWpInv: " + ruWpInv.getObjid());
				boolean found = false;
				boolean processedCash = false;
				boolean processedIsin = false;

				for (int l = 0; l < detailSp.getSize(ruInfo.getObjid()); l++) {
					if (cashSp.getAsString(ruInfo.getObjid(), l, "MBR_ID_OID").equals(ruWpInv.getMbrIdOid()) && !processedCash) {
						cashSp.put(ruInfo.getObjid(), l, "CASH_AMOUNT",
								cashSp.get(ruInfo.getObjid(), l, "CASH_AMOUNT").toBigDecimal().add(invAmounts[2]));
						MkkLogger.log(MkkLevel.INFO, "HK24 MKK_HK_HK24_PROCESS_APPROVE_ALL LOG5_  ruWpInv: " + ruWpInv.getObjid() + " CACHE_AMOUNT found" + invAmounts[2].toString());
						found = true;
						break;
					}
				}

				if (!found) {
					int detailedIndex = detailSp.getSize(ruInfo.getObjid());
					cashSp.put(ruInfo.getObjid(), detailedIndex, "MBR_ID_OID", ruWpInv.getMbrIdOid());
					cashSp.put(ruInfo.getObjid(), detailedIndex, "CASH_AMOUNT", invAmounts[2]);
					MkkLogger.log(MkkLevel.INFO, "HK24 MKK_HK_HK24_PROCESS_APPROVE_ALL LOG5_  ruWpInv: " + ruWpInv.getObjid() + " CACHE_AMOUNT " + invAmounts[2].toString());
				}

				found = false;

				for (int l = 0; l < detailSp.getSize(ruInfo.getObjid()); l++) {
					if (detailSp.getAsString(ruInfo.getObjid(), l, "ADD_DEF_CODE_OID").equals(ruWpInv.getAddDefCodeOid()) && !processedIsin) {
						detailSp.put(ruInfo.getObjid(), l, "ISIN_AMOUNT",
								detailSp.get(ruInfo.getObjid(), l, "ISIN_AMOUNT").toBigDecimal().add(invAmounts[1]));
						MkkLogger.log(MkkLevel.INFO, "HK24 MKK_HK_HK24_PROCESS_APPROVE_ALL LOG5_  ruWpInv: " + ruWpInv.getObjid() + " ISIN_AMOUNT found " + invAmounts[1].toString());
						found = true;
						break;
					}
				}

				if (!found) {
					int detailedIndex = detailSp.getSize(ruInfo.getObjid());
					MkkLogger.log(MkkLevel.INFO, "HK24 MKK_HK_HK24_PROCESS_APPROVE_ALL LOG5_  ruWpInv: " + ruWpInv.getObjid() + " ISIN_AMOUNT " + invAmounts[1].toString());
					detailSp.put(ruInfo.getObjid(), detailedIndex, "ISIN_AMOUNT", invAmounts[1]);
					detailSp.put(ruInfo.getObjid(), detailedIndex, "ADD_DEF_CODE_OID", ruWpInv.getAddDefCodeOid());
				}
			}

			String channel = spIn.existsKey("MSG_CHANNEL") ? spIn.getAsString("MSG_CHANNEL") : "";

			Iterator iter = ruOidSet.iterator();

			while (iter.hasNext()) {

				String key = (String) iter.next();

				for (int i = 0; i < cashSp.getSize(key); i++) {

					String mbrIdOid = cashSp.getAsString(key, i, "MBR_ID_OID");
					SP member = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", mbrIdOid, "");

					if (!member.getAsString("MBR_CLASS_CODE").equals(KSPConstants.IHRACCI)) {
						SP spSendParams = new SP();
						spSendParams.setServiceName(MksServiceEnum.MB_ALLOTMENT_RIGHT_MBR_COMPLETED);
						spSendParams.put("MSG_CHANNEL", channel);
						spSendParams.put("MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
						spSendParams.put("ORDER_INDEX", i + 1);
						spSendParams.put("BANK_BRANCH_CODE_OID", RightUsingUtil.getCorrBankBranchOid(""));
						spSendParams.put("CORRBANK_ACCOUNT_NO", RightUsingUtil.getCorrBankWPAccNo(RightUsingUtil.getCorrBankBranchOid("")));
						spSendParams.put("MBR_ID_OID", mbrIdOid);
						spSendParams.put("AMOUNT", cashSp.get(key, i, "CASH_AMOUNT"));// ruWpInv.getBalance().multiply(ruWP.getRuRatio().divide(new
																						// BigDecimal(100),2,BigDecimal.ROUND_HALF_UP)).multiply(ruWP.getRuPrice()));
						// RightUsers tablosunda Balance olarak Kisinin o andaki
						// mevcut bakiyesi kadar Ruchan Bakiye Tutuluyor
						// RuWpInv tablosunda Balance olarak Ruchan Bakiye'den
						// dusen bakiye miktari tutuluyor. (Bedelli orani ve
						// Bedelli tutari ile carpilmamis hali)
						// gerekli olmasi durumunda kisinin o ana kadar
						// kullandigi Ruchan Bakiyesini hesaplayabilmek icin
						// uygun.
						spSendParams.put("VALOR_DATE", new MKKDateTime(true).toDateString());
						spSendParams.put("RU_OID", ruInfo.getObjid());
						spSendParams.put("CURR_CODE_OID", RightUsingUtil.getCurrencyOid(RightUsingConstants.defaultCurrency4HK24));
						spSendParams.put("ISSUER_MBR_ID_OID", ruInfo.getMbrIdOid());
						SP isinSp = RightUsingUtil.getIsinMicFromOid(ruWP.getRuRuchanIsinMicOid());
						spSendParams.put("ISIN_OID", isinSp.getAsString("ISIN_OID"));
						spSendParams.put("ISIN", isinSp.getAsString("ISIN"));
						ServiceExecuter.execute(spSendParams);
						MkkLogger.log(MkkLevel.INFO, "HK24 MKK_HK_HK24_PROCESS_APPROVE_ALL cache amount LOG9_ ruWpInv:" + ruWpInv.getObjid() + "CASH_AMOUNT " + cashSp.get(key, i, "CASH_AMOUNT")
								+ "ISIN_OID: " + isinSp.getAsString("ISIN_OID") + "MBR_ID_OID:" + mbrIdOid);
					}
				}
			}

			SP onaySP = new SP();

			if (spIn.existsKey("MSG_CHANNEL"))
				onaySP.put("MSG_CHANNEL", spIn.getAsString("MSG_CHANNEL"));

			if (spIn.existsKey("RU_MIC"))
				onaySP.put("RU_MIC", spIn.getAsString("RU_MIC"));

			if (spIn.existsKey("NEW_TX"))
				onaySP.put("NEW_TX", spIn.getAsString("NEW_TX"));

			if (spIn.existsKey("AUTO_APPROVE"))
				onaySP.put("AUTO_APPROVE", spIn.getAsString("AUTO_APPROVE"));

			if (spIn.existsKey(RightUsingConstants.KANAL))
				onaySP.put(RightUsingConstants.KANAL, spIn.getAsString(RightUsingConstants.KANAL));

			onaySP.put("MBR_ID", spIn.existsKey("MBR_ID") ? spIn.getAsString("MBR_ID") : spIn.getAsString("SENDER_MEMBER"));
			onaySP.put("TODAY", (new MKKDateTime(true)).toString());
			onaySP.put("NOW", (new MKKDateTime(false)).toTimeString());
			onaySP.put("SENDER", spIn.getAsString("SENDER"));
			onaySP.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
			onaySP.put("TYPE", spIn.getAsString("TYPE"));
			onaySP.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
			onaySP.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			onaySP.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));
			onaySP.put("REF_NO", referenceSp.getAsString("REF_NO"));
			onaySP.put("ORDER_INDEX", referenceSp.getAsString("ORDER_INDEX"));
			onaySP.put("RELATED_REF", spIn.existsAndNotEmpty("RELATED_REF") ? spIn.getAsString("RELATED_REF") : "");
			onaySP.setServiceName(MksServiceEnum.SERVICE_HK_24_PROCESS_APPROVE_INNER);
			MkkLogger.log(MkkLevel.INFO, "HK24 MKK_HK_HK24_PROCESS_APPROVE_ALL LOG10_  ruWpInv: " + ruWpInv.getObjid() + " ruInfo: " + ruInfo.getObjid());
			ServiceExecuter.execute(onaySP);
			MkkLogger.log(MkkLevel.INFO, "HK24 MKK_HK_HK24_PROCESS_APPROVE_ALL service finished  ruWpInv: " + ruWpInv.getObjid() + " ruInfo: " + ruInfo.getObjid());
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return spIn;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_HK_24_MULTI_UPDATE_WP_INVS_STATUS)
	public SP updateMultiWpInvsStatus(SP spIn) throws KSPException {
		int sizeReferance = spIn.getSize("REFERENCE_ALL");

		SP serviceSP = new SP();
		serviceSP.put("MESSAGE_OID", spIn.get("MESSAGE_OID"));
		serviceSP.put("WP_INVS_STATUS", spIn.get("WP_INVS_STATUS"));
		serviceSP.setServiceName(MksServiceEnum.SERVICE_HK_24_UPDATE_WP_INVS_STATUS);
		for (int i = 0; i < sizeReferance; i++) {
			serviceSP.put("REF_NO", spIn.get("REFERENCE_ALL", i, "REF_NO"));
			serviceSP.put("ORDER_INDEX_UPDATE", spIn.get("REFERENCE_ALL", 0, "ORDER_INDEX"));

			ServiceExecuter.execute(serviceSP);
		}

		return spIn;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_24_UPDATE_WP_INVS_STATUS)
	public SP updateWpInvsStatus(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<RuWpInvestor> query = session.createQuery("select r from RuWpInvestor r where r.refNo=:refNo");
			query.setParameter("refNo", spIn.getAsString("REF_NO"));

			Iterator<RuWpInvestor> it = query.iterate();
			if (it.hasNext()) {
				RuWpInvestor ruWpInv = it.next();
				MkkLogger.log(MkkLevel.INFO, "updateWpInvsStatus ruWpInv: " + ruWpInv.getObjid());

				ruWpInv.setOpStat(spIn.getAsString("WP_INVS_STATUS"));
				ruWpInv.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				if (spIn.existsKey("ERROR_CODE")) {
					ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(spIn.getAsString("ERROR_CODE"));
					ruWpInv.setErrCodeOid(null != errorCode ? errorCode.getObjid() : new ErrorCodeModel().findByErrorCode(spIn.getAsString(ErrorConstants.SYS0_errorCode)).getObjid());
				}

				if (spIn.existsAndNotEmpty("ORDER_INDEX_UPDATE"))
					ruWpInv.setMsgSeqNo(spIn.get("ORDER_INDEX_UPDATE").toBigDecimal());

				session.saveOrUpdate(ruWpInv);
				session.flush();
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return spIn;
	}

	private static void checkRightUsingDate(String mbrClassCode, MKKDateTime ruLastDate, MKKDateTime ruLastTime, MKKDateTime today, MKKDateTime now)
			throws KSPException {

		if (mbrClassCode.equals(KSPConstants.IHRACCI)) {
			if (MKKDateTimeUtil.isBeforeDate(ruLastDate, today))
				throw new KSPException(ErrorConstants.HK30_errorCode, "Bedelli son kullanım tarihi güncel tarihten küçük olmamalıdır");
		}
		else {
			if (MKKDateTimeUtil.isBeforeDate(ruLastDate, today))
				throw new KSPException(ErrorConstants.HK27_errorCode,
						"Bedelli son kullanım tarih ve saati güncel tarih ve saatten küçük olmamalıdır");
			else if (MKKDateTimeUtil.isEqualsDate(ruLastDate, today) && MKKDateTimeUtil.isBeforeTime(ruLastTime, now))
				throw new KSPException(ErrorConstants.HK27_errorCode,
						"Bedelli son kullanım tarih ve saati güncel tarih ve saatten küçük olmamalıdır");
		}
	}

	private static void updateWPInvsStatus(String refNo, String orderIndex, String opStat, String msgOid, String errorCode) throws KSPException {
		try {
			SP rollBackSP = new SP();
			rollBackSP.put("REF_NO", refNo);
			rollBackSP.put("ORDER_INDEX_UPDATE", orderIndex);
			rollBackSP.put("WP_INVS_STATUS", opStat);
			rollBackSP.put("MESSAGE_OID", msgOid);
			rollBackSP.put("ERROR_CODE", errorCode);
			rollBackSP.setServiceName(MksServiceEnum.SERVICE_HK_24_UPDATE_WP_INVS_STATUS);

			ServiceExecuter.executeInNewTx(rollBackSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}