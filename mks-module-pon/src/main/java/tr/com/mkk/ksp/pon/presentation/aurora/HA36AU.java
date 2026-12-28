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
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PromotionDef;

/**
 * Promosyon talep giriş
 */
public class HA36AU extends AuroraScreenUI {
	/**
	 * Service: MKK_PON_HA36AU_GET_PROMOTION_ACCEPT_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PON_HA36AU_GET_PROMOTION_ACCEPT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PON_HA36AU_GET_PROMOTION_ACCEPT_LIST)
 public static CSBag getPromotionAcceptList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			StringBuffer queryBuffer = new StringBuffer();
			queryBuffer.append("select proDef from PromotionDef proDef, Member mbr ");
			queryBuffer.append(" where proDef.issuerMbrIdOid = mbr.objid");
			queryBuffer.append("   and mbr.mbrId =:mbrId ");

			if (!inBag.get("OP_STAT_FOR_LIST").toString().equals("")) {
				queryBuffer.append(" and proDef.opStat =:opStat ");
			}
			if (!inBag.get("PROMOTION_REFERENCE").toString().equals("")) {
				queryBuffer.append(" and proDef.promotionReference =:promotionReference ");
			}
			if (!inBag.get("ISIN").toString().equals("")) {
				queryBuffer.append(" and proDef.isinMicOid =:isinMicOid ");
			}

			Query<PromotionDef> query = session.createQuery(queryBuffer.toString());
			query.setParameter("mbrId", inBag.get("ISSUER_MBR_ID").toString());

			if (!inBag.get("OP_STAT_FOR_LIST").toString().equals("")) {
				query.setParameter("opStat", inBag.get("OP_STAT_FOR_LIST").toString());
			}
			if (!inBag.get("PROMOTION_REFERENCE").toString().equals("")) {
				query.setParameter("promotionReference", inBag.get("PROMOTION_REFERENCE").toString());
			}
			if (!inBag.get("ISIN").toString().equals("")) {
				SP isinMicSp = PonUtil.getIsinMicSPByIsin(inBag.get("ISIN").toString());
				query.setParameter("isinMicOid", isinMicSp.existsAndNotEmpty("ISIN_MIC", 0, "ISIN_MIC_OID") ? isinMicSp.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID") : "");
			}

			List<PromotionDef> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				PromotionDef proDef = list.get(i);

				outBag.put("TABLE", i, "PROMOTION_REFERENCE", proDef.getPromotionReference());
				outBag.put("TABLE", i, "ISSUER_MBR_ID", (proDef.getIssuerMbrIdOid() != null) ? PonUtil.getMemberSP(null, proDef.getIssuerMbrIdOid()).getAsString("MBR_ID") : "");
				outBag.put("TABLE", i, "ISIN", PonUtil.getIsinMicSP(proDef.getIsinMicOid()).getAsString("ISIN"));
				outBag.put("TABLE", i, "PUBOFF_TYPE", proDef.getPuboffType());
				outBag.put("TABLE", i, "PROMOTION_TYPE", proDef.getPromotionType());
				outBag.put("TABLE", i, "PROMOTION_DESC", proDef.getProDesc());
				outBag.put("TABLE", i, "HOLD_START_DATE", (proDef.getHoldStartDate() != null) ? new MKKDateTime(proDef.getHoldStartDate()).toString() : "");
				outBag.put("TABLE", i, "HOLD_END_DATE", (proDef.getHoldEndDate() != null) ? new MKKDateTime(proDef.getHoldEndDate()).toString() : "");
				outBag.put("TABLE", i, "REQUEST_START_DATE", (proDef.getRequestStartDate() != null) ? proDef.getRequestStartDate() : "");
				outBag.put("TABLE", i, "REQUEST_END_DATE", (proDef.getRequestEndDate() != null) ? proDef.getRequestEndDate() : "");
				outBag.put("TABLE", i, "BONUS_SDR_MBR_ID", (proDef.getBonusSdrMbrIdOid() != null) ? PonUtil.getMemberSP(null, proDef.getBonusSdrMbrIdOid()).getAsString("MBR_ID") : "");
				outBag.put("TABLE", i, "BONUS_SDR_ACC_NO", (proDef.getBonusSdrCsdAccIdOid() != null) ? PonUtil.getAccountSP(proDef.getBonusSdrCsdAccIdOid()).getAsString("ACC_NO") : "");
				outBag.put("TABLE", i, "BONUS_RATIO", (proDef.getBonusRatio() != null) ? proDef.getBonusRatio().toString() : "");
				outBag.put("TABLE", i, "BONUS_DATE", proDef.getBonusDate());
				outBag.put("TABLE", i, "COMM_TYPE", proDef.getComissionType());
				outBag.put("TABLE", i, "PROMOTION_INV_TYPES", PonUtil.definePromotionInvTypePieced(proDef.getPromotionInvTypes()).getAsString("PROMOTION_INV_TYPES_TEXT"));
				outBag.put("TABLE", i, "REFUSE_REASON", proDef.getRefuseReason());
				outBag.put("TABLE", i, "OP_STAT_FOR_LIST", proDef.getOpStat());
				outBag.put("TABLE", i, "OID", proDef.getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	/**
	 * AURORA Servis : MKK_PON_HA36AU_PROMOTION_ACCEPT_OPERATION
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PON_HA36AU_PROMOTION_ACCEPT_OPERATION)
 public static CSBag promotionAcceptOperation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String purpose = "";
		StringBuilder errMsg = new StringBuilder();
		String commType = "";

		try {
			SP spMessage;
			String processType = inBag.get("PROCESS_TYPE").toString();
			String opStat = inBag.get("OP_STAT").toString();

			if (StringUtils.equals(processType, PonConstants.PROMO_AURORA_BUTTON_CONFIRM_NEW) && (opStat.equals("IO") || opStat.equals("KG"))
					&& !inBag.get("COMM_TYPE1").toBoolean() && !inBag.get("COMM_TYPE2").toBoolean() && !inBag.get("COMM_TYPE3").toBoolean()
					&& !inBag.get("COMM_TYPE4").toBoolean()) {

				ExceptionHandler.throwCSException("Komisyon Tipi alanı boş geçilemez.");
			}

			if (inBag.get("COMM_TYPE1").toBoolean()) {
				commType = "1";
			}
			else if (inBag.get("COMM_TYPE2").toBoolean()) {
				commType = "2";
			}
			else if (inBag.get("COMM_TYPE3").toBoolean()) {
				commType = "3";
			}
			else if (inBag.get("COMM_TYPE4").toBoolean()) {
				commType = "4";
			}

			if (StringUtils.equals(processType, PonConstants.PROMO_AURORA_BUTTON_CONFIRM_NEW)) {

				if (opStat.equals("IO")) {
					purpose = PonConstants.PURPOSE_FIRST_ACCEPT_PD;
				}
				else if (opStat.equals("KG")) {
					purpose = PonConstants.PURPOSE_ACCEPT_PD;
				}
				else if (opStat.equals("KR")) {
					purpose = PonConstants.PURPOSE_CONFIRM_REFUSED_PD;
				}
			}
			else if (StringUtils.equals(processType, PonConstants.PROMO_AURORA_BUTTON_CANCEL_NEW)) {

				if (opStat.equals("IO")) {
					purpose = PonConstants.PURPOSE_FIRST_REFUSE_PD;
				}
				else if (opStat.equals("KG")) {
					purpose = PonConstants.PURPOSE_REFUSE_FIRST_ACCEPT_PD;
				}
				else if (opStat.equals("KR")) {
					purpose = PonConstants.PURPOSE_REFUSE_REFUSED_PD;
				}
			}
			else if (StringUtils.equals(processType, PonConstants.PROMO_AURORA_BUTTON_UPDATE)) {
				purpose = PonConstants.PURPOSE_MKK_UPDATE;
			}

			spMessage = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose);

			SP spin = new SP();
			spin.putAll(spMessage);
			int sizeApplist = inBag.getSize("TABLE");

			int selectedRecordCount = 0;
			for (int i = 0; i < sizeApplist; ++i) {

				if (inBag.get("TABLE", i, "SELECT").toInteger() == 1) {
					selectedRecordCount++;
				}
				if (selectedRecordCount > 1) {
					ExceptionHandler.throwCSException("Bir işlemde tek kayıt onaylanabilir.");
				}
			}

			if (selectedRecordCount == 0) {
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");
			}

			for (int i = 0; i < sizeApplist; ++i) {

				if (inBag.get("TABLE", i, "SELECT").toInteger() == 1) {

					String refuseReason = inBag.get("TABLE", i, "REFUSE_REASON").toString();
					if (StringUtils.equals(processType, PonConstants.PROMO_AURORA_BUTTON_CONFIRM_NEW) && !refuseReason.equals("")
							&& opStat.equals("IO")) {
						ExceptionHandler.throwCSException("Red nedeni boş olmalıdır.");
					}

					if (StringUtils.equals(processType, PonConstants.PROMO_AURORA_BUTTON_CANCEL_NEW) && refuseReason.equals("")
							&& opStat.equals("IO")) {
						ExceptionHandler.throwCSException("Red nedeni girilmelidir.");
					}

					if (StringUtils.equals(processType, PonConstants.PROMO_AURORA_BUTTON_UPDATE))
						spin.setServiceName(MksServiceEnum.PON_HA36_PROMOTION_UPDATE_OPERATION);
					else
						spin.setServiceName(MksServiceEnum.PON_HA36_PROMOTION_ACCEPT_OPERATION);

					spin.put("OBJID", inBag.get("TABLE", i, "OID").toString());
					spin.put("PROMOTION_REFERENCE", inBag.get("TABLE", i, "PROMOTION_REFERENCE").toString());
					spin.put("PROCESS_TYPE", processType);
					spin.put("REFUSE_REASON", refuseReason);
					spin.put("COMM_TYPE", commType);
					spin.put("REQUEST_START_DATE", inBag.get("TABLE", i, "REQUEST_START_DATE").toString());
					spin.put("REQUEST_END_DATE", inBag.get("TABLE", i, "REQUEST_END_DATE").toString());
					spin.put("BONUS_SDR_MBR_ID", inBag.get("TABLE", i, "BONUS_SDR_MBR_ID").toString());
					spin.put("BONUS_SDR_ACC_NO", inBag.get("TABLE", i, "BONUS_SDR_ACC_NO").toString());
					spin.put("BONUS_DATE", inBag.get("TABLE", i, "BONUS_DATE").toString());
					spin.put("BONUS_RATIO", inBag.get("TABLE", i, "BONUS_RATIO").toString());

					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append(i + 1);
						errMsg.append(". kayıt hata aldı. Hata: ");
						errMsg.append(e.getLocalizedMessage());
						errMsg.append("\n");
					}
				}
			}

			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}

			createScreenMessage(outBag, PonUtil.getResultMessage(spMessage, spMessage.getAsString("MESSAGE_ID")));

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}