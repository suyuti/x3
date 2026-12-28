package tr.com.mkk.ksp.pon.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PromotionDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Promosyon talep giriş
 */
public class HA32AU extends AuroraScreenUI {
	/**
	 * Ekran tarafından promosyon giriş ve silme işlevlerini karşılayan servis
	 * 
	 * AURORA Servis : MKK_PON_HA32AU_PROMOTION_OPERATION_ENTRIES
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws Exception
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PON_HA32AU_PROMOTION_OPERATION_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PON_HA32AU_PROMOTION_OPERATION_ENTRIES)
 public static CSBag promotionOperationEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		int orderIndex = 1;
		String purpose = "";
		SP promoSP = new SP();
		SP outSP = new SP();
		String promotionInvTypes = "";

		try {
			SP spout;
			SP spApprove = new SP();

			String process = inBag.get("PROCESS").toString();
			if (StringUtils.equals(process, PonConstants.PROMO_AURORA_BUTTON_NEW)) {
				purpose = PonConstants.PURPOSE_ADD_PROMOTION_DEF;
			}
			else if (StringUtils.equals(process, PonConstants.PON_AURORA_BUTTON_STATE_UPDATE)) {
				purpose = PonConstants.PURPOSE_UPDATE_PROMOTION_DEF;
			}
			else if (StringUtils.equals(process, PonConstants.PROMO_AURORA_BUTTON_DELETE)) {
				purpose = PonConstants.PURPOSE_DELETE_PROMOTION_DEF;
			}

			spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose, inBag.get("ISSUER_MBR_ID").toString());

			SPUtil.copyCSBagIntoSP(inBag, promoSP);
			promoSP.putAll(spout);

			if (!promoSP.get("PROMOTION_TYPE_BONUS_ODEME").toBoolean() && !promoSP.get("PROMOTION_TYPE_GERI_IADE").toBoolean()) {
				ExceptionHandler.throwCSException("Promosyon Tipi seçilmelidir.");
			}

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(inBag.get("HOLD_START_DATE").toString()), new MKKDateTime(inBag.get("HOLD_END_DATE").toString()))) {
				ExceptionHandler.throwCSException("Elde Tutma Başlangıç Tarihi, Elde Tutma Bitiş Tarihinden büyük olamaz.");
			}

			if (promoSP.get("PROMOTION_TYPE_GERI_IADE").toBoolean() && !inBag.get("REQUEST_START_DATE").toString().equals("")
					&& !inBag.get("REQUEST_END_DATE").toString().equals("")
					&& MKKDateTimeUtil.isAfterDate(new MKKDateTime(inBag.get("REQUEST_START_DATE").toString()), new MKKDateTime(inBag.get("REQUEST_END_DATE").toString()))) {
				ExceptionHandler.throwCSException("Başvuru Başlangıç Tarihi, Başvuru Bitiş Tarihinden büyük olamaz.");
			}

			promotionInvTypes = definePromotionInvType(promoSP);
			if (promotionInvTypes.equals("")) {
				ExceptionHandler.throwCSException("En az bir tane Yatırımcı Tipi seçilmelidir.");
			}

			promoSP.put("PROMOTION_INV_TYPES", promotionInvTypes);
			promoSP.put("ORDER_INDEX", orderIndex);
			promoSP.setServiceName(MksServiceEnum.PON_HA32_PROMOTION_OPERATION_ENTERIES);

			if (promoSP.get("PROMOTION_TYPE_BONUS_ODEME").toBoolean()) {
				promoSP.put("PROMOTION_TYPE", "B");
				outSP = ServiceExecuter.execute(promoSP);

				// otomatik onaya gönderiliyor MY04 veya başka bir hata aldığında giriş işlemi devam ediyor.
				spApprove.putAll(promoSP);
				spApprove.put("PURPOSE", PonConstants.PURPOSE_CONFIRM_PROMOTION_DEF);
				spApprove.setServiceName(MksServiceEnum.PON_HA34_PROMOTION_CONFIRM_OPERATION);
				spApprove.put("OBJID", outSP.get("OBJID").toString());
				spApprove.put("PROMOTION_REFERENCE", outSP.get("PROMOTION_REFERENCE").toString());
				spApprove.put("ISSUER_MBR_ID", inBag.get("ISSUER_MBR_ID").toString());

				try {
					ServiceExecuter.execute(spApprove);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "CONFIRM_NEW_PROMO_REQUEST: Otomatik onay isleminde hata olustu.");
				}
			}

			if (promoSP.get("PROMOTION_TYPE_GERI_IADE").toBoolean()) {
				promoSP.put("PROMOTION_TYPE", "I");
				promoSP.put("PROMOTION_REFERENCE_BONUS", outSP.existsAndNotEmpty("PROMOTION_REFERENCE") ? outSP.getAsString("PROMOTION_REFERENCE") : "");
				outSP = ServiceExecuter.execute(promoSP);

				// otomatik onaya gönderiliyor MY04 veya başka bir hata aldığında giriş işlemi devam ediyor.
				spApprove.putAll(promoSP);
				spApprove.put("PURPOSE", PonConstants.PURPOSE_CONFIRM_PROMOTION_DEF);
				spApprove.setServiceName(MksServiceEnum.PON_HA34_PROMOTION_CONFIRM_OPERATION);
				spApprove.put("OBJID", outSP.get("OBJID").toString());
				spApprove.put("PROMOTION_REFERENCE", outSP.get("PROMOTION_REFERENCE").toString());
				spApprove.put("ISSUER_MBR_ID", inBag.get("ISSUER_MBR_ID").toString());

				try {
					ServiceExecuter.execute(spApprove);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "CONFIRM_NEW_PROMO_REQUEST: Otomatik onay isleminde hata olustu.");
				}
			}

			StringBuilder message = new StringBuilder();
			message.append(" Mesajınız ");
			message.append(outSP.getAsString("PROMOTION_REFERENCE"));
			message.append(" mesaj referans ile sistemimize kaydedilmiştir.");
			message.append("\n");

			createScreenMessage(outBag, message.toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	private static String definePromotionInvType(SP promoSP) throws KSPException {

		String value = "";

		if (promoSP.get("PROMOTION_INV_TYPE_DR").toBoolean())
			value = "DR,";
		if (promoSP.get("PROMOTION_INV_TYPE_DL").toBoolean())
			value = value + "DL,";
		if (promoSP.get("PROMOTION_INV_TYPE_DF").toBoolean())
			value = value + "DF,";
		if (promoSP.get("PROMOTION_INV_TYPE_DT").toBoolean())
			value = value + "DT,";
		if (promoSP.get("PROMOTION_INV_TYPE_DO").toBoolean())
			value = value + "DO,";
		if (promoSP.get("PROMOTION_INV_TYPE_RR").toBoolean())
			value = value + "RR,";
		if (promoSP.get("PROMOTION_INV_TYPE_RL").toBoolean())
			value = value + "RL,";
		if (promoSP.get("PROMOTION_INV_TYPE_RF").toBoolean())
			value = value + "RF,";
		if (promoSP.get("PROMOTION_INV_TYPE_RO").toBoolean())
			value = value + "RO,";

		return value.length() > 0 ? value.substring(0, value.length() - 1) : "";
	}

	/**
	 * promosyon detay getirir Service: MKK_PON_HA34AU_GET_PROMOTION_DETAIL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PON_HA34AU_GET_PROMOTION_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PON_HA34AU_GET_PROMOTION_DETAIL)
 public static CSBag getPromotionDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			Query<PromotionDef> query = session.createQuery("select proDef from PromotionDef proDef where proDef.promotionReference =:promotionReference and proDef.promotionType=:promotionType ");
			query.setParameter("promotionReference", inBag.get("PROMOTION_REFERENCE").toString());
			query.setParameter("promotionType", inBag.get("PROMOTION_TYPE").toString());

			List<PromotionDef> list = query.list();

			if (list.size() > 0) {
				PromotionDef proDef = list.get(0);

				outBag = SPUtil.copySPIntoCSBag(PonUtil.definePromotionInvTypePieced(proDef.getPromotionInvTypes()));
				outBag.put("PROMOTION_REFERENCE", proDef.getPromotionReference());
				outBag.put("ISSUER_MBR_ID", (proDef.getIssuerMbrIdOid() != null) ? PonUtil.getMemberSP(null, proDef.getIssuerMbrIdOid()).getAsString("MBR_ID") : "");
				outBag.put("ISIN", PonUtil.getIsinMicSP(proDef.getIsinMicOid()).getAsString("ISIN"));
				outBag.put("PUBOFF_TYPE", proDef.getPuboffType());
				outBag.put("PROMOTION_DESC", proDef.getProDesc());
				outBag.put("HOLD_START_DATE", (proDef.getHoldStartDate() != null) ? new MKKDateTime(proDef.getHoldStartDate()).toString() : "");
				outBag.put("HOLD_END_DATE", (proDef.getHoldEndDate() != null) ? new MKKDateTime(proDef.getHoldEndDate()).toString() : "");
				outBag.put("REQUEST_START_DATE", (proDef.getRequestStartDate() != null) ? proDef.getRequestStartDate() : "");
				outBag.put("REQUEST_END_DATE", (proDef.getRequestEndDate() != null) ? proDef.getRequestEndDate() : "");
				outBag.put("BONUS_SDR_MBR_ID", (proDef.getBonusSdrMbrIdOid() != null) ? PonUtil.getMemberSP(null, proDef.getBonusSdrMbrIdOid()).getAsString("MBR_ID") : "");
				outBag.put("BONUS_SDR_ACC_NO", (proDef.getBonusSdrCsdAccIdOid() != null) ? PonUtil.getAccountSP(proDef.getBonusSdrCsdAccIdOid()).getAsString("ACC_NO") : "");
				outBag.put("BONUS_RATIO", (proDef.getBonusRatio() != null) ? proDef.getBonusRatio().toString() : "");
				outBag.put("BONUS_DATE", proDef.getBonusDate());
				outBag.put("PROMOTION_TYPE_BONUS_ODEME", proDef.getPromotionType().equals("B"));
				outBag.put("PROMOTION_TYPE_GERI_IADE", proDef.getPromotionType().equals("I"));
				outBag.put("RED_NEDEN", proDef.getRefuseReason());
				outBag.put("OID", proDef.getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}
}