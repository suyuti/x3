package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_USERNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTIONS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgMbrMatrixEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgTypeEntries;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Mesaj Tanımlama-silme-güncelleme onay işlemleri için kullanılacaktır
 * 
 * @author ebitik
 */
public class YT23AU extends AuroraScreenUI {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT23_GET_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT23_GET_ENTRY_LIST)
	public static CSBag getEntryList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		String selection = inBag.get(PARAM_KEY_SELECTION).toString();
		/** yeni tanımlanan bir msgType değeri için */

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select mt.msgType,              ");
			queryBuilder.append("          mf.msgFunction,          ");
			queryBuilder.append("          mf.functionDesc,         ");
			queryBuilder.append("          mf.priority,             ");
			queryBuilder.append("          mf.mernisQueryAllowed,   ");
		    queryBuilder.append("          mf.maliyeQueryAllowed    ");
			queryBuilder.append("     from MsgTypeEntries as mt,    ");
			queryBuilder.append("          MsgFunctionEntries as mf ");
			queryBuilder.append("    where mt.objid=mf.msgType      ");
			queryBuilder.append("      and mf.opStat=:opStat        ");
			queryBuilder.append("      and mf.opType=:opType        ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			/** ilgili selection değerine göre sorgu düzenleniyor. */
			if (selection.equals("ENTER"))
				query.setParameter(QUERY_PARAM_OP_TYPE, AccessControlConstants.OP_ENTER);
			if (selection.equals("UPDATE"))
				query.setParameter(QUERY_PARAM_OP_TYPE, AccessControlConstants.OP_UPDATE);
			if (selection.equals("CANCEL"))
				query.setParameter(QUERY_PARAM_OP_TYPE, AccessControlConstants.OP_CANCEL);
			query.setParameter("opStat", AccessControlConstants.STATUS_ENTER);

			List<Object[]> listQuery = query.list();

			for (int i = 0; i < listQuery.size(); i++) {
				Object[] rows = listQuery.get(i);
				outBag.put(PARAM_KEY_MSG_FUNCTIONS, i, PARAM_KEY_MSG_CODE, rows[0].toString());
				outBag.put(PARAM_KEY_MSG_FUNCTIONS, i, PARAM_KEY_MSG_FUNCTION, rows[1].toString());
				outBag.put(PARAM_KEY_MSG_FUNCTIONS, i, "MSG_FUNCTION_DESC", rows[2].toString());
				outBag.put(PARAM_KEY_MSG_FUNCTIONS, i, PARAM_KEY_PRIORITY, null != rows[3] ? rows[3].toString() : "");
				outBag.put(PARAM_KEY_MSG_FUNCTIONS, i, "MERNIS", rows[4] != null && rows[4].equals(AccessControlConstants.YES_FLAG) ? "1" : "0");
				outBag.put(PARAM_KEY_MSG_FUNCTIONS, i, "MALIYE", rows[5] != null && rows[5].equals(AccessControlConstants.YES_FLAG) ? "1" : "0");

				MsgTypeEntries msgTypeEntries = AccessControlUtil.getDefinedMsgTypeEntries(rows[0].toString(), "");
				/**
				 * Sadece giriş durumundaki kayıtları getir. ve opStatı enter olanları.
				 */
				List<MsgMbrMatrixEntries> list = AccessControlUtil.getMsgMbrMatrixEntries(msgTypeEntries.getObjid(), rows[1].toString());

				AccessControlUtil.prepareUserTypeAuthList(outBag, i, list);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT23_APPROVE)
	public static CSBag approve(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		int orderIndex = 1;
		try {
			// mesajın ms10 a gönderilmesi
			SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_APPROVE_MESSAGE);
			SP spin = new SP();
			spin.putAll(spout);
			spin.put("RECEIVER", "MKK");
			spin.put(PARAM_KEY_SENDER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());
			spin.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			String selection = inBag.get(PARAM_KEY_SELECTION).toString();
			StringBuilder errMsg = new StringBuilder();
			boolean islemVarmi = false;
			String coreUserName = CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString();
			
			for (int i = 0; i < inBag.getSize(PARAM_KEY_ITABLE); ++i) {
				if (inBag.get(PARAM_KEY_ITABLE, i, "SELECT").toBoolean() && !inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MSG_CODE).toString().equals("")) {
					islemVarmi = true;
					spin.put(PARAM_KEY_SELECTION, selection);
					spin.put("MSG_TYPE_CODE", inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MSG_CODE).toString());
					spin.put(PARAM_KEY_MSG_FUNCTION_CODE, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MSG_FUNCTION).toString());
					spin.put(PARAM_KEY_PRIORITY, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_PRIORITY).toString());
					spin.put(PARAM_KEY_SENDER, coreUserName);
					spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);

					spin.put("MODIFICATION_TYPE", "APPROVE");
					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_MSG_PURPOSE_MODIFICATION_DISPATCHER_2);
					orderIndex++;

					errMsg.append(accessControlMsgPurposeModificationWithErrorMessage(spin));
					
				}
			}
			if (!islemVarmi) {
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
			}

			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}

			createScreenMessage(outBag, "işleminiz başarılı bir şekilde gerçekleştirilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT23_REFUSE)
	public static CSBag refuse(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		int orderIndex = 1;
		try {
			// mesajın ms10 a gönderilmesi
			SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_REFUSE_MESSAGE);
			SP spin = new SP();
			spin.putAll(spout);

			spin.put("RECEIVER", "MKK");
			spin.put(PARAM_KEY_SENDER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());
			spin.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			String selection = inBag.get(PARAM_KEY_SELECTION).toString();

			StringBuilder errMsg = new StringBuilder();
			boolean islemVarmi = false;
			String coreUserName = CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString();

			for (int i = 0; i < inBag.getSize(PARAM_KEY_ITABLE); ++i) {

				if (inBag.get(PARAM_KEY_ITABLE, i, "SELECT").toBoolean() && !inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MSG_CODE).toString().equals("")) {
					islemVarmi = true;
					spin.put(PARAM_KEY_SELECTION, selection);
					spin.put("MSG_TYPE_CODE", inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MSG_CODE).toString());
					spin.put(PARAM_KEY_MSG_FUNCTION_CODE, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MSG_FUNCTION).toString());
					spin.put(PARAM_KEY_SENDER, coreUserName);
					spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);

					spin.put("MODIFICATION_TYPE", "REFUSE");
					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_MSG_PURPOSE_MODIFICATION_DISPATCHER_2);
					orderIndex++;

					errMsg.append(accessControlMsgPurposeModificationWithErrorMessage(spin));
				}
			}
			if (!islemVarmi) {
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}

			createScreenMessage(outBag, "işleminiz başarılı bir şekilde gerçekleştirilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	/**
	 * 
	 * @param 	spin
	 * @return
	 * @throws 	KSPException
	 */
	private static String accessControlMsgPurposeModificationWithErrorMessage(SP spin) throws KSPException {
		String errorMessage = "";
		try {
			ServiceExecuter.executeInNewTx(spin);
		}
		catch (KSPException e) {
			errorMessage = (e.getLocalizedMessage() + " - " + spin.getAsString(PARAM_KEY_MSG_FUNCTION_CODE) + "\n");
		}
		return errorMessage;
	}
}