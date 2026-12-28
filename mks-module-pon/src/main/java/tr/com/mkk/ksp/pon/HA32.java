package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PromotionDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Promosyon talep giriş / silme işlemlerinin gerçekleştirildiği sınıftır.
 */
@Component(name = MksComponent.Pon)
public class HA32 {
	/**
	 * <b>Servis adi: </b>PON_HA32_PROMOTION_OPERATION_ENTERIES <br>
	 * <b>Amac: </b>Promosyon talep giriş işlemini gerçekleştiren servis.
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_HA32_PROMOTION_OPERATION_ENTERIES)
	public SP promotionOperationEnteries(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		String purpose = "";
		String proRef = "";
		PromotionDef proDef = null;

		try {

			session = HibernateUtil.getSession();
			proRef = spIn.getAsString("PROMOTION_REFERENCE");

			SP privilage = new SP();
			purpose = spIn.getAsString("PURPOSE");
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", purpose);
			privilage.put("MBR_ID", spIn.getAsString("ISSUER_MBR_ID"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (purpose.equals(PonConstants.PURPOSE_ADD_PROMOTION_DEF)) {

				proDef = addPromotion(spIn);

			}
			else if (purpose.equals(PonConstants.PURPOSE_UPDATE_PROMOTION_DEF)) {

				proDef = updatePromotion(spIn, proRef);

			}
			else if (purpose.equals(PonConstants.PURPOSE_DELETE_PROMOTION_DEF)) {

				proDef = deletePromotion(spIn, proRef);

			}

			session.flush();

			if (proDef != null) {
				spOut.put("PROMOTION_REFERENCE", proDef.getPromotionReference());
				spOut.put("OBJID", proDef.getObjid());
			}
			else {
				MkkLogger.log(MkkLevel.WARN, "PromotionDef Bulunamadı..");
			}

			PonUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;

	}

	private static PromotionDef addPromotion(SP spIn) throws KSPException {
		PromotionDef proDef = new PromotionDef();

		try {
			Session session = HibernateUtil.getSession();
			String isinMicOid = PonUtil.getIsinMicSPByIsin(spIn.getAsString("ISIN")).getAsString("ISIN_MIC", 0, "ISIN_MIC_OID");

			Query prQuery = session.createQuery(
					"select prmd from PromotionDef prmd where prmd.promotionType=:promotionType and prmd.isinMicOid =:isinMicOid and prmd.opStat=:opStat ");
			prQuery.setParameter("promotionType", spIn.getAsString("PROMOTION_TYPE"));
			prQuery.setParameter("isinMicOid", isinMicOid);
			prQuery.setParameter("opStat", "IG");

			if (prQuery.list().size() > 0)
				throw new KSPException(ErrorConstants.HA27_errorCode,
						"Promosyon Tanımları listesinde aynı kıymete ve Promosyon Tipi'ne ait Giriş durumunda kayıt olmamalıdır.");

			proDef.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			proDef.setOpStat(KSPConstants.OP_STAT_ILK_GIRIS);
			proDef.setPromotionReference(spIn.existsAndNotEmpty("PROMOTION_REFERENCE_BONUS") ? spIn.getAsString("PROMOTION_REFERENCE_BONUS")
					: PonUtil.createNewReferenceNumber(PonConstants.SEQ_PROMOTION_REFERENCE));
			proDef.setIssuerMbrIdOid(PonUtil.getMemberSP(spIn.getAsString("ISSUER_MBR_ID"), "").getAsString("MBR_OID"));
			proDef.setIsinMicOid(isinMicOid);
			proDef.setPuboffType(spIn.getAsString("PUBOFF_TYPE"));
			proDef.setPromotionType(spIn.getAsString("PROMOTION_TYPE"));
			proDef.setHoldStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("HOLD_START_DATE")));
			proDef.setHoldEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("HOLD_END_DATE")));

			if (spIn.getAsString("PROMOTION_TYPE").equals("I")) {
				proDef.setRequestStartDate(
						spIn.existsAndNotEmpty("REQUEST_START_DATE") ? new MKKDateTime(spIn.getAsString("REQUEST_START_DATE")).toString() : null);
				proDef.setRequestEndDate(
						spIn.existsAndNotEmpty("REQUEST_END_DATE") ? new MKKDateTime(spIn.getAsString("REQUEST_END_DATE")).toString() : null);
			}

			if (spIn.getAsString("PROMOTION_TYPE").equals("B")) {
				proDef.setBonusSdrMbrIdOid(spIn.existsAndNotEmpty("BONUS_SDR_MBR_ID")
						? PonUtil.getMemberSP(spIn.getAsString("BONUS_SDR_MBR_ID"), "").getAsString("MBR_OID") : "");
				proDef.setBonusSdrCsdAccIdOid(spIn.existsAndNotEmpty("BONUS_SDR_ACC_NO") && spIn.existsAndNotEmpty("BONUS_SDR_MBR_ID")
						? PonUtil.getAccount(spIn.getAsString("BONUS_SDR_MBR_ID"), spIn.getAsString("BONUS_SDR_ACC_NO")).getAsString("ACC_OID") : "");
				proDef.setBonusDate(spIn.existsAndNotEmpty("BONUS_DATE") ? new MKKDateTime(spIn.getAsString("BONUS_DATE")).toString() : null);
				proDef.setBonusRatio(new BigDecimal(spIn.getAsString("BONUS_RATIO")));
			}
			proDef.setPromotionInvTypes(spIn.getAsString("PROMOTION_INV_TYPES"));
			proDef.setProDesc(spIn.getAsString("PROMOTION_DESC"));

			session.save(proDef);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return proDef;

	}

	private static PromotionDef updatePromotion(SP spIn, String proRef) throws KSPException {
		PromotionDef proDefUpdate = new PromotionDef();
		try {
			PromotionDef proDef;

			Session session = HibernateUtil.getSession();

			proDef = PonUtil.getPromotionDef(proRef, "IO");

			if (proDef == null) {
				throw new KSPException(ErrorConstants.HA51_errorCode, "Güncellenecek kayıt İlk Onay durumunda olmalıdır.");
			}

			if (PonUtil.getPromotionDef(proRef, "GG") != null || PonUtil.getPromotionDef(proRef, "SG") != null) {
				throw new KSPException(ErrorConstants.HA52_errorCode,
						"Aynı referans numarasına ve Promosyon Tipine sahip güncelleme durumunda kayıt olmamalıdır.");
			}

			proDefUpdate.setOpStat("GG");
			proDefUpdate.setRefuseReason("");
			proDefUpdate.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			proDefUpdate.setPromotionReference(proDef.getPromotionReference());
			proDefUpdate.setIssuerMbrIdOid(PonUtil.getMemberSP(spIn.getAsString("ISSUER_MBR_ID"), "").getAsString("MBR_OID"));
			proDefUpdate.setIsinMicOid(PonUtil.getIsinMicSPByIsin(spIn.getAsString("ISIN")).getAsString("ISIN_MIC", 0, "ISIN_MIC_OID"));
			proDefUpdate.setPuboffType(spIn.getAsString("PUBOFF_TYPE"));
			proDefUpdate.setPromotionType(spIn.getAsString("PROMOTION_TYPE"));
			proDefUpdate.setHoldStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("HOLD_START_DATE")));
			proDefUpdate.setHoldEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("HOLD_END_DATE")));
			proDefUpdate.setRequestStartDate(
					spIn.existsAndNotEmpty("REQUEST_START_DATE") ? new MKKDateTime(spIn.getAsString("REQUEST_START_DATE")).toString() : null);
			proDefUpdate.setRequestEndDate(
					spIn.existsAndNotEmpty("REQUEST_END_DATE") ? new MKKDateTime(spIn.getAsString("REQUEST_END_DATE")).toString() : null);
			proDefUpdate.setBonusSdrMbrIdOid(spIn.existsAndNotEmpty("BONUS_SDR_MBR_ID")
					? PonUtil.getMemberSP(spIn.getAsString("BONUS_SDR_MBR_ID"), "").getAsString("MBR_OID") : "");
			proDefUpdate.setBonusSdrCsdAccIdOid(spIn.existsAndNotEmpty("BONUS_SDR_ACC_NO") && spIn.existsAndNotEmpty("BONUS_SDR_MBR_ID")
					? PonUtil.getAccount(spIn.getAsString("BONUS_SDR_MBR_ID"), spIn.getAsString("BONUS_SDR_ACC_NO")).getAsString("ACC_OID") : "");
			proDefUpdate.setBonusDate(spIn.existsAndNotEmpty("BONUS_DATE") ? new MKKDateTime(spIn.getAsString("BONUS_DATE")).toString() : null);
			proDefUpdate.setBonusRatio(new BigDecimal(spIn.getAsString("BONUS_RATIO")));
			proDefUpdate.setPromotionInvTypes(spIn.getAsString("PROMOTION_INV_TYPES"));
			proDefUpdate.setProDesc(spIn.getAsString("PROMOTION_DESC"));

			session.save(proDefUpdate);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return proDefUpdate;

	}

	private static PromotionDef deletePromotion(SP spIn, String proRef) throws KSPException {
		PromotionDef proDef = null;
		try {

			Session session = HibernateUtil.getSession();

			proDef = PonUtil.getPromotionDef(proRef, "IO");

			if (proDef == null) {
				throw new KSPException(ErrorConstants.HA53_errorCode, "Silinecek kayıt İlk Onay durumunda olmalıdır.");
			}

			if (PonUtil.getPromotionDef(proRef, "SG") != null || PonUtil.getPromotionDef(proRef, "GG") != null) {
				throw new KSPException(ErrorConstants.HA54_errorCode,
						"Promosyon Tanımları listesinde aynı kayda ait Giriş durumunda kayıt olmamalıdır.");
			}

			PromotionDef proDefDelete = (PromotionDef) proDef.clone();
			proDefDelete.setOpStat("SG");
			proDefDelete.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			session.save(proDefDelete);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return proDef;
	}
}