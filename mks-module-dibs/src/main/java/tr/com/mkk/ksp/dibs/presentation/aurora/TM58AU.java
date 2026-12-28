package tr.com.mkk.ksp.dibs.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.TM58;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSCouponGuncelleme;
import tr.com.mkk.ksp.dibs.orm.DIBSGuncelleme;

public class TM58AU extends AuroraScreenUI {
	/**
	 * DIBS_AURORA_MENKULKIYMET_TM58_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_EMKT_AURORA_MENKULKIYMET_TM58_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_EMKT_AURORA_MENKULKIYMET_TM58_PROCESS)
 public static CSBag dibsTM58Process(CSBag inbag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();

			String type = inbag.get("PROCESS_TYPE").toString();

			if (type.equals("LOAD")) {

				String selection = inbag.get("SELECTION").toString();

				Query<DIBSGuncelleme> query = session.createQuery("select dg from DIBSGuncelleme dg where dg.durumKodu = :durumKodu ");
				if (selection.equals("UPDATE"))
					query.setParameter("durumKodu", DIBSConstants.DIBS_DURUM_KODU_GIRIS);
				else
					query.setParameter("durumKodu", DIBSConstants.DIBS_DURUM_KODU_TANIMLAMA_GIRIS);

				DIBSGuncelleme dibsGunc;
				List<DIBSGuncelleme> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					dibsGunc = list.get(i);

					SP isinSp = DIBSUtil.getIsinByIsinOid(dibsGunc.getIsinOid());
					bagout.put("GUNC_LIST", i, "ISIN", isinSp.getAsString("ISIN"));
					bagout.put("GUNC_LIST", i, "ISIN_OID", isinSp.getAsString("ISIN_OID"));
					bagout.put("GUNC_LIST", i, "KIYMET_NEVI", dibsGunc.getKiymetNevi());
					bagout.put("GUNC_LIST", i, "IHRAC_TARIHI", MKKDateTimeUtil.formatAsMKKDate(dibsGunc.getIhracTarihi()));
					bagout.put("GUNC_LIST", i, "FAIZ_ORANI_TURU", dibsGunc.getFaizOraniTuru());
					bagout.put("GUNC_LIST", i, "FAIZ_ORANI_DEGISMEZI", dibsGunc.getFaizOraniDegismezi());
					bagout.put("GUNC_LIST", i, "FIYATLANDIRMA_TABANI", dibsGunc.getFiyatlandirmaTabani().toString());
					bagout.put("GUNC_LIST", i, "ACIKLAMA", dibsGunc.getAciklama());
					bagout.put("GUNC_LIST", i, "GECERSIZLIK_GOST", dibsGunc.getGecersizlikGost());
					bagout.put("GUNC_LIST", i, "DISP_SAY_GOST", dibsGunc.getDispSayGost());
					bagout.put("GUNC_LIST", i, "SATILMAZLIK_GOST", dibsGunc.getSatilmazlikGost());
					bagout.put("GUNC_LIST", i, "VERGI_ORANI", dibsGunc.getVergiOrani().toString());
					bagout.put("GUNC_LIST", i, "KUPON_SAYISI", dibsGunc.getKuponSayisi().toString());
					bagout.put("GUNC_LIST", i, "KUPON_SIKLIGI", dibsGunc.getKuponSikligi());
					bagout.put("GUNC_LIST", i, "KIYMET_ADI", dibsGunc.getKiymetAdi());
					bagout.put("GUNC_LIST", i, "OBJID", dibsGunc.getObjid());
					bagout.put("GUNC_LIST", i, "DURUM_KODU", dibsGunc.getDurumKodu());

					if (dibsGunc.getStripIsinOid() != null) {
						SP stripSp = DIBSUtil.getIsinByIsinOid(dibsGunc.getStripIsinOid());
						bagout.put("GUNC_LIST", i, "STRIP_ISIN", stripSp.getAsString("ISIN"));
					}

					if (dibsGunc.getDibsTuru() != null)
						bagout.put("GUNC_LIST", i, "DIBS_TURU", DIBSUtil.getDibsTuruByOid(dibsGunc.getDibsTuru()).getDibsTuruDesc());

					if (dibsGunc.getItfaKuru() != null)
						bagout.put("GUNC_LIST", i, "ITFA_KURU", dibsGunc.getItfaKuru().toString());

					if (dibsGunc.getFaizOrani() != null)
						bagout.put("GUNC_LIST", i, "FAIZ_ORANI", dibsGunc.getFaizOrani().toString());
				}
			}
			else if (type.equals("LOAD_CP")) {

				String selection = inbag.get("SELECTION").toString();

				Query<DIBSCouponGuncelleme> query = session.createQuery("select dcg from DIBSCouponGuncelleme dcg where dcg.isinOid = :isinOid and dcg.durumKodu = :durumKodu ");
				query.setParameter("isinOid", inbag.get("ISIN_OID").toString());
				if (selection.equals("UPDATE"))
					query.setParameter("durumKodu", DIBSConstants.DIBS_DURUM_KODU_GIRIS);
				else
					query.setParameter("durumKodu", DIBSConstants.DIBS_DURUM_KODU_TANIMLAMA_GIRIS);

				DIBSCouponGuncelleme dibsCpGunc;
				List<DIBSCouponGuncelleme> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					dibsCpGunc = list.get(i);

					bagout.put("COUPON_LIST", i, "BILD_GOST", dibsCpGunc.getBildGost());
					bagout.put("COUPON_LIST", i, "SIL_GOST", dibsCpGunc.getSilGost());
					bagout.put("COUPON_LIST", i, "FAIZ_ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate(dibsCpGunc.getFaizOdemeTarihi()));
					bagout.put("COUPON_LIST", i, "CP_OBJID", dibsCpGunc.getObjid());
					bagout.put("COUPON_LIST", i, "DURUM_KODU", dibsCpGunc.getDurumKodu());

					if (dibsCpGunc.getFaizOrani() != null)
						bagout.put("COUPON_LIST", i, "FAIZ_ORANI", dibsCpGunc.getFaizOrani().toString());

					if (dibsCpGunc.getItfaKuru() != null)
						bagout.put("COUPON_LIST", i, "ITFA_KURU", dibsCpGunc.getItfaKuru().toString());
				}
			}
			else {
				String purpose = "";
				if (type.equals("APPROVE")) {
					if (inbag.get("SELECTION").toString().equals("UPDATE"))
						purpose = DIBSConstants.TM58_APPROVE_PURPOSE;
					else if (inbag.get("SELECTION").toString().equals("ENTER"))
						purpose = DIBSConstants.TM58_APPROVE_DEFINION_PURPOSE;
				}
				else if (type.equals("CANCEL")) {
					if (inbag.get("SELECTION").toString().equals("UPDATE"))
						purpose = DIBSConstants.TM58_CANCEL_PURPOSE;
					else if (inbag.get("SELECTION").toString().equals("ENTER"))
						purpose = DIBSConstants.TM58_CANCEL_DEFINION_PURPOSE;
				}
				else if (type.equals("CORRECT"))
					purpose = DIBSConstants.TM58_CORRECT_PURPOSE;
				else
					ExceptionHandler.throwCSException("Giriş veya Güncelleme dışında işlem yapılamaz.");

				spout = createMessage(inbag, KSPConstants.KIYMET_TANIMLAMA, purpose);

				boolean selected = false;
				for (int i = 0; i < inbag.getSize("GUNC_LIST"); i++) {
					if (inbag.get("GUNC_LIST", i, "SELECTION").toString().equals("1")) {
						selected = true;
						spout.put("DIBS_GUNC_OBJID", inbag.get("GUNC_LIST", i, "OBJID").toString());
						spout.put("ISIN", inbag.get("GUNC_LIST", i, "ISIN").toString());
						spout.put("SELECTION", inbag.get("SELECTION").toString());

						if (type.equals("APPROVE")) {
							spout.setServiceName(MksServiceEnum.DIBS_MENKUL_KIYMET_TM58_EMKT_APPROVE);
							ServiceExecuter.executeInNewTx(spout);
						}
						else if (type.equals("CANCEL"))
							TM58.processTM58_CANCEL(spout);
						else if (type.equals("CORRECT"))
							TM58.processTM58_CORRECT(spout);
					}
				}

				String screenMessage = "";
				if (selected)
					screenMessage = "Mesajınız " + spout.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.";
				else
					screenMessage = "İşlem yapılması için en az bir kayıt seçilmelidir. \nMesaj Id : " + spout.getAsString("MESSAGE_ID");

				createScreenMessage(bagout, screenMessage);
			}
		}
		catch (KSPException e) {
			if (e.getCode().equals(ErrorConstants.TM532_errorCode)) {
				try {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.DIBS_MENKUL_KIYMET_UPDATE_DIBSGUNC_DURUM_KODU_BY_OBJID);
					temp.put("DG_OBJID", spout.getAsString("DIBS_GUNC_OBJID"));
					temp.put("DURUM_KODU", DIBSConstants.DIBS_DURUM_KODU_IPTAL);
					ServiceExecuter.executeInNewTx(temp);
				}
				catch (KSPException e1) {
					handleException(e);
				}
			}

			handleException(e);
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}
}