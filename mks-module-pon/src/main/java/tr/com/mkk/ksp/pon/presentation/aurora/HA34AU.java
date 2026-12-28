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
public class HA34AU extends AuroraScreenUI {

	/**
	 * onaylanacak listeyi getirir
	 * 
	 * AURORA Service: MKK_PON_HA34AU_GET_PROMOTION_ENTRY_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PON_HA34AU_GET_PROMOTION_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PON_HA34AU_GET_PROMOTION_ENTRY_LIST)
 public static CSBag getPromotionEnteryList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			Query<PromotionDef> query = session
			        .createQuery("select proDef from PromotionDef proDef, Member mbr where proDef.issuerMbrIdOid = mbr.objid and proDef.opStat =:opStat and mbr.mbrId =:mbrId ");
			query.setParameter("opStat", inBag.get("OP_TYPE").toString());
			query.setParameter("mbrId", inBag.get("ISSUER_MBR_ID").toString());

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
				outBag.put("TABLE", i, "PROMOTION_INV_TYPES", PonUtil.definePromotionInvTypePieced(proDef.getPromotionInvTypes()).getAsString("PROMOTION_INV_TYPES_TEXT"));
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
	 * Ekran tarafından promosyon giriş ve silme işlevlerini karşılayan servis
	 * 
	 * AURORA Servis : MKK_PON_HA34AU_PROMOTION_CONFIRM_OPERATION
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PON_HA34AU_PROMOTION_CONFIRM_OPERATION)
 public static CSBag promotionConfirmOperation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String purpose = "";
		StringBuilder errMsg = new StringBuilder();
		boolean recordSelected = false;

		try {
			SP spMessage;
			String processType = inBag.get("PROCESS_TYPE").toString();

			if (StringUtils.equals(processType, PonConstants.PROMO_AURORA_BUTTON_CONFIRM_NEW)) {
				purpose = PonConstants.PURPOSE_CONFIRM_PROMOTION_DEF;
			}
			else if (StringUtils.equals(processType, PonConstants.PROMO_AURORA_BUTTON_CANCEL_NEW)) {
				purpose = PonConstants.PURPOSE_CANCEL_PROMOTION_DEF;
			}

			spMessage = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose, inBag.get("ISSUER_MBR_ID").toString());

			SP spin = new SP();
			spin.putAll(spMessage);
			int sizeApplist = inBag.getSize("TABLE");

			for (int i = 0; i < sizeApplist; ++i) {

				if (inBag.get("TABLE", i, "SELECT").toInteger() == 1) {
					recordSelected = true;
					spin.setServiceName(MksServiceEnum.PON_HA34_PROMOTION_CONFIRM_OPERATION);
					spin.put("OBJID", inBag.get("TABLE", i, "OID").toString());
					spin.put("PROMOTION_REFERENCE", inBag.get("TABLE", i, "PROMOTION_REFERENCE").toString());
					spin.put("ISSUER_MBR_ID", inBag.get("ISSUER_MBR_ID").toString());
					spin.put("PROCESS_TYPE", processType);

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

			if (recordSelected == false) {
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");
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