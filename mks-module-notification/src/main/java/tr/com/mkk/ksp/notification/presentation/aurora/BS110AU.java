package tr.com.mkk.ksp.notification.presentation.aurora;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.orm.InvNotifRule;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationTemplate;
import tr.com.mkk.ksp.securities.orm.SecClasses;

public class BS110AU extends AuroraScreenUI {

	/**
	 * Aurora Service Name : MKK_BS110_GET_INV_NOTIF_RULE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS110_GET_INV_NOTIF_RULE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BS110_GET_INV_NOTIF_RULE)
 public static CSBag getInvNotifRule(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Iterator<InvNotifRule> inrIter = null;
		try {
			String instCode = inBag.get("INST_CODE").toString();
			List<SecClasses> selectedSecClasses = null;

			if (StringUtils.isNotBlank(instCode)) {
				InstructionCode instCodeObj = new InstructionCodeModel().findByInstCode(instCode);

				Session session = HibernateUtil.getSession();
				Query<InvNotifRule> query = session.createQuery("select inr from InvNotifRule inr where inr.instCodeOid = :instCodeOid");
				query.setParameter("instCodeOid", instCodeObj.getObjid());
				inrIter = query.iterate();
				if (inrIter.hasNext()) {
					InvNotifRule invNotifRule = inrIter.next();
					outBag.put("OBJID", invNotifRule.getObjid());
					outBag.put("NOTIF_TEMPLATE_CODE", CacheHelper.getCacheByOid(invNotifRule.getNotifTemplateOid(), NotificationTemplate.class, NotificationSimpleTemplate.class).getTemplateCode());
					outBag.put("INSTANT_FLAG", invNotifRule.getInstantFlag().equals(KSPConstants.EVET));
					outBag.put("BUSINESS_SERVICE_NAME", invNotifRule.getBusinessServiceName());
					outBag.put("INFO_COLL_SERVICE_NAME", invNotifRule.getInfoCollectServiceName());
					outBag.put("ECAS_TYPE", invNotifRule.getEcasType());
					outBag.put("ECAS2_FLAG", invNotifRule.getEcas2RcvFlag() != null && invNotifRule.getEcas2RcvFlag().equals(KSPConstants.EVET));
					outBag.put("DIFF_SEND_RCV_ACC", invNotifRule.getDifferentAccounts().equals(KSPConstants.EVET));
					outBag.put("NOTIF_TIME", StringUtils.isEmpty(invNotifRule.getInstantFlag()) ? KSPConstants.EVET : invNotifRule.getInstantFlag());
					outBag.put("POSTPONE_TIME", (invNotifRule.getPostponeTime() == null || invNotifRule.getPostponeTime() == 0) ? "" : String.valueOf(invNotifRule.getPostponeTime()));

					selectedSecClasses = BSUtil.getSecClassList(invNotifRule.getInstCodeOid());
					for (int i = 0; i < selectedSecClasses.size(); i++) {
						outBag.put("SEC_CLASS_LIST", i, "0", selectedSecClasses.get(i).getObjid());
						outBag.put("SEC_CLASS_LIST", i, "1", selectedSecClasses.get(i).getSecClassDesc());
					}
				}
			}

			List<SecClasses> allSecClasses = CacheHelper.getCacheAllListByCacheName(SecClasses.class);
			if (selectedSecClasses != null)
				allSecClasses.removeAll(selectedSecClasses);

			for (int i = 0; i < allSecClasses.size(); i++) {
				outBag.put("ALL_SEC_CLASS_LIST", i, "0", allSecClasses.get(i).getObjid());
				outBag.put("ALL_SEC_CLASS_LIST", i, "1", allSecClasses.get(i).getSecClassDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(inrIter);
		}

		return outBag;
	}

	/**
	 * Aurora Service Name : MKK_BS110_GET_SEC_CLASS_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS110_GET_SEC_CLASS_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BS110_GET_SEC_CLASS_LIST)
 public static CSBag getSecClassList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			List<SecClasses> allSecClasses = CacheHelper.getCacheAllListByCacheName(SecClasses.class);
			for (int i = 0; i < allSecClasses.size(); i++) {
				outBag.put("ALL_SEC_CLASS_LIST", i, "0", allSecClasses.get(i).getObjid());
				outBag.put("ALL_SEC_CLASS_LIST", i, "1", allSecClasses.get(i).getSecClassDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Aurora Service Name : MKK_BS110_PROCESS_INV_NOTIF_RULE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS110_PROCESS_INV_NOTIF_RULE)
 public static CSBag processInvNotifRule(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String purpose = "";
			SP serviceSP = new SP();

			String opType = inBag.get("OP_TYPE").toString();
			
			if (opType.equals(KSPConstants.OP_TYPE_NEW)) {
				purpose = BSConstants.BS110_ADD_NEW_INV_NOTIF_RULE;
				serviceSP.setServiceName(MksServiceEnum.NOTIFICATION_CREATE_NOTIF_RULE);
			}
			else if (opType.equals(KSPConstants.OP_TYPE_UPDATE)) {
				purpose = BSConstants.BS110_UPDATE_INV_NOTIF_RULE;
				serviceSP.setServiceName(MksServiceEnum.NOTIFICATION_UPDATE_NOTIF_RULE);
			}
			else if (opType.equals(KSPConstants.OP_TYPE_DELETE)) {
				purpose = BSConstants.BS110_DELETE_INV_NOTIF_RULE;
				serviceSP.setServiceName(MksServiceEnum.NOTIFICATION_DELETE_NOTIF_RULE);
			}

			SP messageSP = createMessage(inBag, KSPConstants.BILDIRIM, purpose);
			serviceSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));

			// Screen parameters
			SPUtil.copyCSBagIntoSP(inBag, serviceSP);

			ServiceExecuter.executeInNewTx(serviceSP);

			if (opType.equals(KSPConstants.OP_TYPE_DELETE))
				CacheUtil.refreshCacheWithClear(InvNotifRule.class, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			else
				CacheUtil.refreshCache(InvNotifRule.class, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}