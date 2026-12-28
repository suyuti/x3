/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.notification.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPConstants.AU_PROCESS_TYPE_CREATE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.AU_PROCESS_TYPE_DELETE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.AU_PROCESS_TYPE_LOAD;
import static tr.com.mkk.ksp.common.intface.KSPConstants.AU_PROCESS_TYPE_UPDATE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAIL_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MAIL_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_TYPE_OID;

import java.util.List;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.orm.NotifMbrMailAddress;

/**
 *
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class BS11AU extends AuroraScreenUI {
	private static final String BS11_CREATE_PURPOSE = "NOTIF_BS11_MBR_MAIL_CREATE";
	private static final String BS11_UPDATE_PURPOSE = "NOTIF_BS11_MBR_MAIL_UPDATE";
	private static final String BS11_DELETE_PURPOSE = "NOTIF_BS11_MBR_MAIL_DELETE";

	/**
	 * 
	 * AURORA Servis: MKK_BS11_GETMESSAGEPURPOSES_000 Mesaj islevleri combo'sunu doldurmak icin kullanilan yardimci servistir. Mesaj tipi degistiginde bu combo mesaj tipine gore doldurulur.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS11_GETMESSAGEPURPOSES_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BS11_GETMESSAGEPURPOSES_000)
	public static CSBag getMessagePurposes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String msgTypeCode = inBag.get(PARAM_KEY_MESSAGE_TYPE).toString();
			String msgTypeOid = BSUtil.getDefinedMsgTypeOid(msgTypeCode);

			Session session = HibernateUtil.getSession();

			String qString = "select mf from MsgFunction mf where mf.objid in (select nr.msgFunctionOid from NotificationRule nr where nr.notifChannel='EM' ) and mf.msgType.objid=:msgTypeOid";
			Query<MsgFunction> query = session.createQuery(qString);
			query.setParameter(QUERY_PARAM_MSG_TYPE_OID, msgTypeOid);
			
			List<MsgFunction> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MsgFunction function = list.get(i);
				if (StringUtils.isNotEmpty(function.getMsgFunction()) && StringUtils.isNotEmpty(function.getFunctionDesc())) {
					outBag.put(PARAM_KEY_MESSAGE_PURPOSE, i, 0, function.getMsgFunction());
					outBag.put(PARAM_KEY_MESSAGE_PURPOSE, i, 1, function.getFunctionDesc());
				}
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	public static void validateEmail(String email) throws CSException {
		final int emailLength = 400;
		if (StringUtils.isBlank(email))
			ExceptionHandler.throwCSException("Mail Adresi alanı boş bırakılamaz.");
		if (email.length() > emailLength)
			ExceptionHandler.throwCSException("Email sahası uzunluğu max. 400 karakter olabilir.");
		if (StringUtils.contains(email, ";")) {
			StringTokenizer strT = new StringTokenizer(email, ";");
			while (strT.hasMoreElements()) {
				String mail = strT.nextToken();
				try {
					validateEmailPattern(mail);
				}
				catch (Exception e) {
					ExceptionHandler.throwCSException(e);
				}
			}
		}
		else {
			validateEmailPattern(email);
		}
	}

	public static void validateEmailPattern(String email) throws CSException {
		Pattern p = Pattern.compile(KSPConstants.EMAIL_REG_EX);
		Matcher m = p.matcher(email);
		if (!m.matches())
			ExceptionHandler.throwCSException("E-mail adresi normlara uygun olmalıdır");
	}

	// MKK_BS11_PROCESS
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS11_PROCESS)
	public static CSBag processBS11(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String type = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();
			
			if (type.equals(AU_PROCESS_TYPE_LOAD)) {
				StringBuilder queryBuilder = new StringBuilder();
				
				queryBuilder.append("select nma from NotifMbrMailAddress nma ");
				queryBuilder.append(" where nma.recordStatus = 'A' ");

				if (inBag.existsBagKey(PARAM_KEY_UYE) && !inBag.get(PARAM_KEY_UYE).toString().equals("")) 
					queryBuilder.append(" and nma.mbrIdOid = :mbrIdOid ");
				
				if (inBag.existsBagKey(PARAM_KEY_MSG_TYPE) && !inBag.get(PARAM_KEY_MSG_TYPE).toString().equals("")) 
					queryBuilder.append(" and nma.msgTypeOid = :msgTypeOid ");
				
				if (inBag.existsBagKey(PARAM_KEY_MSG_FUNCTION) && !inBag.get(PARAM_KEY_MSG_FUNCTION).toString().equals("")) 
					queryBuilder.append(" and nma.msgFunctionOid = :msgFunctionOid ");
				
				if (inBag.existsBagKey(PARAM_KEY_EMAIL) && !inBag.get(PARAM_KEY_EMAIL).toString().equals("")) 
					queryBuilder.append(" and nma.mailAddress like :mailAdress ");
				
				Session session = HibernateUtil.getSession();
				
				Query<NotifMbrMailAddress> query = session.createQuery(queryBuilder.toString());
				if (inBag.existsBagKey(PARAM_KEY_UYE) && !inBag.get(PARAM_KEY_UYE).toString().equals("")) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					temp.put(PARAM_KEY_MEMBER_ID, inBag.get(PARAM_KEY_UYE).toString());
					temp = ServiceExecuter.execute(temp);
					query.setParameter(QUERY_PARAM_MBR_ID_OID, temp.getAsString(PARAM_KEY_MBR_OID));
				}
				
				if (inBag.existsBagKey(PARAM_KEY_MSG_TYPE) && !inBag.get(PARAM_KEY_MSG_TYPE).toString().equals("")) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE);
					temp.put(PARAM_KEY_MSG_TYPE, inBag.get(PARAM_KEY_MSG_TYPE).toString());
					temp = ServiceExecuter.execute(temp);
					query.setParameter(QUERY_PARAM_MSG_TYPE_OID, temp.getAsString(PARAM_KEY_MSG_TYPE_OID));
				}
				
				if (inBag.existsBagKey(PARAM_KEY_MSG_FUNCTION) && !inBag.get(PARAM_KEY_MSG_FUNCTION).toString().equals("")) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
					temp.put(PARAM_KEY_MSG_FUNC_CODE, inBag.get(PARAM_KEY_MSG_FUNCTION).toString());
					temp = ServiceExecuter.execute(temp);
					query.setParameter(QUERY_PARAM_MSG_FUNCTION_OID, temp.getAsString(PARAM_KEY_MSG_FUNC_OID));
				}
				
				if (inBag.existsBagKey(PARAM_KEY_EMAIL) && !inBag.get(PARAM_KEY_EMAIL).toString().equals(""))
					query.setParameter(QUERY_PARAM_MAIL_ADDRESS, "%" + inBag.get(PARAM_KEY_EMAIL).toString() + "%");
				
				List<NotifMbrMailAddress> addressList =  query.list();
				
				if(addressList.isEmpty())
					ExceptionHandler.throwCSException("Sorgulama Sonucu kayıt bulunamamıştır.");
				
				int index = 0;
				SP temp = new SP();
				
				for (NotifMbrMailAddress notifMbrMailAddress : addressList) {
					outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_OBJID, notifMbrMailAddress.getObjid());
					outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_MAIL_ADDRESS, notifMbrMailAddress.getMailAddress());
					
					if (notifMbrMailAddress.getMbrIdOid() != null) {
						temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						temp.put(PARAM_KEY_OID, notifMbrMailAddress.getMbrIdOid());
						temp = ServiceExecuter.execute(temp);
						
						outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_UYE, temp.getAsString(PARAM_KEY_MBR_ID));
						outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_UYE_DESC, temp.getAsString(PARAM_KEY_MBR_TITLE));
					}
					if (notifMbrMailAddress.getMsgTypeOid() != null) {
						temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE);
						temp.put(PARAM_KEY_MSG_TYPE_OID, notifMbrMailAddress.getMsgTypeOid());
						temp = ServiceExecuter.execute(temp);
						
						outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_MSG_TYPE, temp.getAsString(PARAM_KEY_MSG_TYPE));
						outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_MSG_TYPE_DESC, temp.getAsString(PARAM_KEY_MSG_TYPE_DESC));
					}
					if (notifMbrMailAddress.getMsgFunctionOid() != null) {
						temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
						temp.put(PARAM_KEY_MSG_FUNC_OID, notifMbrMailAddress.getMsgFunctionOid());
						temp = ServiceExecuter.execute(temp);
						
						outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_MSG_FUNCTION, temp.getAsString(PARAM_KEY_MSG_FUNC_CODE));
						outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_MSG_FUNC_DESC, temp.getAsString(PARAM_KEY_MSG_DESC));
					}
					
					index++;
				}
				
			}
			else {
				String purpose = "";
				if (type.equals(AU_PROCESS_TYPE_CREATE))
					purpose = BS11_CREATE_PURPOSE;
				else if (type.equals(AU_PROCESS_TYPE_UPDATE))
					purpose = BS11_UPDATE_PURPOSE;
				else if (type.equals(AU_PROCESS_TYPE_DELETE))
					purpose = BS11_DELETE_PURPOSE;

				SP spIn = new SP();
				spIn.impose(inBag.expose());

				// Oncelikle mesaj alinma islemi yapilir
				SP spMessOut = createMessage(inBag, KSPConstants.BILDIRIM, purpose, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
				spMessOut.put(PARAM_KEY_ORDER_INDEX, 0);

				SP temp = new SP();
				temp.putAll(spMessOut);
				temp.put(PARAM_KEY_PROCESS_TYPE, type);

				if (!type.equals(AU_PROCESS_TYPE_CREATE)) {
					int typeCount = inBag.getSize(PARAM_KEY_TABLE);
					boolean selected = false;
					for (int i = 0; i < typeCount; i++) {
						if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean()) {
							selected = true;
							break;
						}
					}
					
					if (!selected)
						ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

					for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); i++) {
						if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean()) {
							if (type.equals(AU_PROCESS_TYPE_UPDATE)) {
								temp.setServiceName(MksServiceEnum.NOTIFICATION_MAIL_UPDATE_BS11);
								validateEmail(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_MAIL_ADDRESS).toString());
								temp.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID).toString());
								temp.put(PARAM_KEY_MSG_TYPE, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_MSG_TYPE).toString());
								temp.put(PARAM_KEY_MSG_FUNCTION, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_MSG_FUNCTION).toString());
								temp.put(PARAM_KEY_MAIL_ADDRESS, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_MAIL_ADDRESS).toString());
							}
							else if (type.equals(AU_PROCESS_TYPE_DELETE)) {
								temp.setServiceName(MksServiceEnum.NOTIFICATION_MAIL_DELETE_BS11);
								temp.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID).toString());
							}
							
							ServiceExecuter.execute(temp);
						}
					}
				}
				if (type.equals(AU_PROCESS_TYPE_CREATE)) {
					if (inBag.get(PARAM_KEY_UYE).toString().equals(""))
						ExceptionHandler.throwCSException("Üye alanı boş bırakılamaz.");
					
					if (inBag.get(PARAM_KEY_MSG_TYPE).toString().equals(""))
						ExceptionHandler.throwCSException("Mesaj Tipi alanı boş bırakılamaz.");
					
					validateEmail(inBag.get(PARAM_KEY_MAIL_ADDRESS).toString());

					temp.setServiceName(MksServiceEnum.NOTIFICATION_MAIL_CREATE_BS11);
					temp.put(PARAM_KEY_UYE, inBag.get(PARAM_KEY_UYE).toString());
					temp.put(PARAM_KEY_MSG_TYPE, inBag.get(PARAM_KEY_MSG_TYPE).toString());
					temp.put(PARAM_KEY_MSG_FUNCTION, inBag.get(PARAM_KEY_MSG_FUNCTION).toString());
					temp.put(PARAM_KEY_MAIL_ADDRESS, inBag.get(PARAM_KEY_MAIL_ADDRESS).toString());
					ServiceExecuter.execute(temp);
				}

				createSuccessScreenMessage(outBag, spMessOut.getAsString(MESSAGE_PARAM_MESSAGE_ID));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
