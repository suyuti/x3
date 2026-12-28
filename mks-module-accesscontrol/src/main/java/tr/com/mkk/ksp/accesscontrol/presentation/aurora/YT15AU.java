/*
 * Created on 03.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSG_PURPOSE_YT15_AUTH_APPROVE_NOTIFY;
import static tr.com.mkk.ksp.common.intface.KSPConstants.YETKI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_USERNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSBAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTERUSERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXECUTE_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_NEW_TRANSACTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KULLANICIADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ENTERUSERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJISLEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJMATRIX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJTANIMI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYEKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YETKIBITISTARIHI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_USER_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuthEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * YT14 Kullanıcılara Yetkilendirme/Yetki Geri Alma Ekranı
 * 
 * @author bsavurur
 *
 */
public class YT15AU extends AuroraScreenUI {
	
	/**
	 * YT14 ekranından girilmiş yetki verme ve alma taleplerini listeler.
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT15_GET_PRIVILEGES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT15_GET_PRIVILEGES)
	public static CSBag getPrivileges(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String userCodeOid = "";
			String userCode = inBag.get(PARAM_KEY_KULLANICIADI).toString();
			if (StringUtils.isNotEmpty(userCode)) {
				SP userSP = new SP();
				userSP.put("USER_CODE", userCode);
				userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				userSP = ServiceExecuter.execute(userSP);
				userCodeOid = userSP.getAsString(PARAM_KEY_USER_OID);
			}

			MbrUser senderUser = null;
			SP usrSP = new SP();
			usrSP.put("USER_CODE", CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());
			usrSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			usrSP = ServiceExecuter.execute(usrSP);
			if (usrSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
				senderUser = session.get(MbrUser.class, usrSP.getAsString(PARAM_KEY_USER_OID));

			String uyeKodu = inBag.get(PARAM_KEY_UYEKODU) != null ? inBag.get(PARAM_KEY_UYEKODU).toString() : "";
			String selection = inBag.get(PARAM_KEY_SELECTION).toString();
			String mesajKodu = inBag.get(PARAM_KEY_MESAJKODU).toString();
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			
			List<MbrUserAuthEntries> auths = getMbrUserAuthEntries(userCodeOid, uyeKodu, selection, mesajKodu, senderMember);

			int i = 0;
			int index = 0;
			
			if(!auths.isEmpty()) {
				while (i < auths.size()) {
					MbrUserAuthEntries auth = auths.get(i);
					MbrUser user = session.get(MbrUser.class, auth.getMbrUserCodeOid());

					if (senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI) || senderMember.equals(KSPConstants.MKK_CODE)
							|| user.getMbrIdOid().equals(senderUser.getMbrIdOid())) {
						SP memberBag = new SP();
						memberBag.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						memberBag.put("OID", auth.getAuthMbrIdOid());
						memberBag = ServiceExecuter.execute(memberBag);
						outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_UYEKODU, memberBag.getAsString("MBR_ID"));
						outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_USERCODE, user.getMbrUsercode());
						if (!(user.getFirstName() == null || user.getLastName() == null)) {
							outBag.put(PARAM_KEY_MESAJMATRIX, index, "NAME", user.getFirstName() + " " + user.getLastName());
						}
						else if (user.getTitle() != null) {
							outBag.put(PARAM_KEY_MESAJMATRIX, index, "NAME", user.getTitle());
						}
						else {
							outBag.put(PARAM_KEY_MESAJMATRIX, index, "NAME", "");
						}
						outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJKODU, auth.getMsgFunctionOid().getMsgType().getMsgType());
						outBag.put(PARAM_KEY_MESAJMATRIX, index, "MESAJADI", auth.getMsgFunctionOid().getMsgType().getMsgTypeDesc());
						outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJISLEVI, auth.getMsgFunctionOid().getMsgFunction());
						outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJTANIMI, auth.getMsgFunctionOid().getFunctionDesc());
						outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_ENTERUSERCODE, auth.getEntMbrUserCode().getMbrUsercode());
						outBag.put(PARAM_KEY_MESAJMATRIX, index, "ENTRANCEDATE", auth.getEntranceDate());
						outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_YETKIBITISTARIHI, auth.getEndUserAuthDate());
						
						if (user.getAgentTypeOid() != null && user.getAgentTypeOid().equals(AccessControlConstants.YETKILI)) {
								outBag.put(PARAM_KEY_MESAJMATRIX, index, "MEMBER_AGENT_TYPE", true);
						}
						
						outBag.put(PARAM_KEY_MESAJMATRIX, index++, PARAM_KEY_OBJID, auth.getObjid());
					}
					i++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * YT15 Ekranından gelen onaylama bilgileri Yetki Verme Onaylama yada Yetki Alma Onaylama servislerine gönderir.
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT15_APRROVE)
	public static CSBag approve(CSBag inBag) throws CSException {
		int orderIndex = 1;
		CSBag outBag = new CSBag();

		try {
			SP spin = new SP();

			String msgPurpose = "";
			String opType     = inBag.get(PARAM_KEY_SELECTION).toString();
			if (StringUtils.equals(opType, AccessControlConstants.OP_ENTER))
				msgPurpose = AccessControlConstants.PURPOSE_APPROVE_GRANT_PRIVILEGE;
			if (StringUtils.equals(opType, AccessControlConstants.OP_CANCEL))
				msgPurpose = AccessControlConstants.PURPOSE_APPROVE_REVOKE_PRIVILEGE;
			ArrayList<String> notifByMemberBan = new ArrayList<>();

			// Mesajın işlenmesi
			SP spout = createMessage(inBag, KSPConstants.YETKI, msgPurpose);
			spin.putAll(spout);
			boolean isCancel = false;
			if (inBag.get(PARAM_KEY_SELECTION).toString().equals(AccessControlConstants.OP_ENTER))
				spin.put("MSG_FUNCTION_OID2", spin.get(PARAM_KEY_MSG_FUNCTION_OID));// APPROVE_GRANT_PRIVILEGE_MAIL ile APPROVE_GRANT_PRIVILEGE in birbirini ezmemesi için temp alıyoruz
			else
				isCancel=true;
			
			StringBuilder errMsg = new StringBuilder();
			boolean islemVarmi = false;
			boolean bildirimGidecekMi = false;
			Set<String> userMemberCodeSet = new HashSet<>();
			
			ArrayList<String> userCodeList = new ArrayList<>();
			
			String mbrId;
			SP tempSP = new SP();
			String coreUserName = CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString();
			
			for (int i = 0; i < inBag.getSize(PARAM_KEY_PURPOSE_LIST); ++i) {
				// skip not-selected ones --> put UYEKODU_USERCODE
				if (inBag.get(PARAM_KEY_PURPOSE_LIST, i, "SELECT").toBoolean() && !inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_USERCODE).toString().equals("")) {
					islemVarmi = true;
					mbrId = inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_UYEKODU).toString();
					
					if (isCancel && StringUtils.equals(inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_MESAJISLEVI).toString(), AccessControlConstants.PURPOSE_APPROVE_GRANT_PRIVILEGE)
					        && isUniqueApproveGrantPrivilegeExist(mbrId)) {

						SP userMailSp = new SP();
						userMailSp.put("APPROVAL_DATE", new MKKDateTime(true).toDateString());
						userMailSp.put("AUTH_MBR_ID", mbrId);
						userMailSp.put("AUTH_MBR_TITLE", new MemberModel().findByMbrId(mbrId).getTitle());
						userMailSp.put("AUTH_MBR_USER", inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_USERCODE).toString());

						MsgFunction msgFunction = new MsgFunctionModel().findByMsgFunction("YT15_LAST_ONE_USER_LEFT");
						userMailSp.put(PARAM_KEY_MSG_FUNCTION_OID, msgFunction.getObjid());
						userMailSp.put("SENDER_MSG_FUNCTION", "YT15_LAST_ONE_USER_LEFT");

						AccessControlUtil.call_NOTIFICATION(userMailSp, ErrorConstants._0000_errorCode,
						        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
						
						errMsg.append(
						        inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_MESAJTANIMI).toString() + ": " + "YT15 onay yetkisine sahip aktif durumda son kullanıcı olduğundan dolayı silme işlemi yapılamaz\n");

						continue;
					}
					
					String userMember    = inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_USERCODE).toString() + "_" + inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_UYEKODU).toString();
					String userCode      = inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_USERCODE).toString();
					String enterUserCode = inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_ENTERUSERCODE).toString();
					
					if (!notifByMemberBan.contains(userMember)) {
						notifByMemberBan.add(userMember);
						bildirimGidecekMi = true;
					}
					else {
						bildirimGidecekMi = false;
					}
					
					// Mesajı işlemek için gerekli bilgilir SP'ye konur
					String purpose = inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_MESAJISLEVI).toString();
					String purposeDesc = inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_MESAJTANIMI).toString();
					String msgCode = inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_MESAJKODU).toString();
					spin.put("BILDIRIM_GIDECEK_MI", bildirimGidecekMi);
					spin.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_OBJID).toString());
					spin.put(PARAM_KEY_UYEKODU, inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_UYEKODU).toString());
					spin.put(PARAM_KEY_YETKIBITISTARIHI, inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_YETKIBITISTARIHI).toString());
					spin.put(PARAM_KEY_ENTERUSERCODE, enterUserCode);
					if (inBag.get(PARAM_KEY_SELECTION).toString().equals(AccessControlConstants.OP_ENTER))
						spin.put(PARAM_KEY_MSG_FUNCTION_OID, spin.get("MSG_FUNCTION_OID2"));
					spin.put(PARAM_KEY_MESAJKODU, msgCode);
					spin.put("ISLEVKODU", purpose);
					spin.put(PARAM_KEY_KULLANICIADI, userCode); 
					spin.put("OP_TYPE",opType ); 
					spin.put("BAGLI_UYE", inBag.get("BAGLI_UYE").toString());
					spin.put("SENDER", coreUserName);
					spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_APPROVE_GRANT_OR_REVOKE_PRIVILAGE);
					orderIndex++;
					
					try {
						ServiceExecuter.executeInNewTx(spin);
						userMemberCodeSet.add(inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_USERCODE).toString() + "$" + inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_UYEKODU).toString());
						
						if (!userCodeList.contains(userCode) && StringUtils.equals(opType, AccessControlConstants.OP_ENTER)) {
							userCodeList.add(userCode);
							notifMkkUserCode(tempSP, userCode, enterUserCode);
						}
					}
					catch (KSPException e) {
						errMsg.append(purposeDesc + ": " + e.getLocalizedMessage() + "\n");
					}
				}
			}
			
			if (!islemVarmi)
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
			else {
				// Sadece yetki verilen kullanicilar icin CACHE güncellenir
				SP serviceSP = new SP();
				for (String userMember : userMemberCodeSet) {
					MkkLogger.log(MkkLevel.INFO, "Yetki ekleme/cikarma isleminden dolayi " + userMember + " kodlu kullanicinin menusu siliniyor...");
					serviceSP.clear();
					CSBag tmpBag = new CSBag();
					tmpBag.put("CORE_CACHE", "MENU");
					tmpBag.put("CORE_KEY", "MKK");
					tmpBag.put("CORE_NAME", userMember);
					
					serviceSP.setServiceName(MksServiceEnum.COMMON_CALL_CSBAG_SERVICE);
					serviceSP.put(PARAM_KEY_EXECUTE_SERVICE_NAME, "AURORA_CACHE_REFRESH_SERVICE");
					serviceSP.put(PARAM_KEY_CSBAG, SPUtil.copyCSBagToSP(tmpBag));
					serviceSP.put(PARAM_KEY_IS_NEW_TRANSACTION, false);
					ServiceExecuter.execute(serviceSP);
				}

				if (errMsg.length() > 0)
					ExceptionHandler.throwCSException(errMsg.toString());
				else
					createScreenMessage(outBag, "İşleminiz Tamamlandı.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param 	tempSP
	 * @param 	userCode
	 * @param 	enterUserCode
	 * @throws 	KSPException
	 */
	private static void notifMkkUserCode(SP tempSP, String userCode, String enterUserCode) throws KSPException {
		try {
			// Used tempSP to avoid CAST violation (Avoid instantiations inside loops)
			tempSP.clear();
			tempSP.put(PARAM_KEY_USER_CODE, userCode);
			tempSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			tempSP = ServiceExecuter.execute(tempSP);
			
			if (tempSP.existsAndNotEmpty(PARAM_KEY_USER_TYPE)) {
				String userType = tempSP.getAsString(PARAM_KEY_USER_TYPE);
				
				// Is MKK User?
				if (userType.equals(KSPConstants.MKK_KULLANICISI)) {
					tempSP.clear();
					tempSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					tempSP.put(MESSAGE_PARAM_TYPE          , YETKI);
					tempSP.put(MESSAGE_PARAM_PURPOSE       , MSG_PURPOSE_YT15_AUTH_APPROVE_NOTIFY);
					tempSP.put(PARAM_KEY_MBR_ENTERUSERCODE , enterUserCode);
					tempSP.put(PARAM_KEY_MBR_USERCODE      , userCode);

					makeNotification(tempSP, "1", true);
				}	
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param 	mbrId
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings({ "unchecked" })
	private static boolean isUniqueApproveGrantPrivilegeExist(String mbrId) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select count(*)                                    ");
			queryBuilder.append("     from MbrUserAuth mbruseraut,                     ");
			queryBuilder.append("          Member mbr,                                 ");
			queryBuilder.append("          MbrUser mbruser,                            ");
			queryBuilder.append("          MsgFunction msgfuc                          ");
			queryBuilder.append("    where mbruseraut.memberIdOid     = mbr.objid      ");
			queryBuilder.append("          and mbruseraut.msgFunction = msgfuc.objid   ");
			queryBuilder.append("          and mbruseraut.mbrUser     = mbruser.objid  ");
			queryBuilder.append("          and mbruser.mbrIdOid       = mbr.objid      ");
			queryBuilder.append("          and mbruser.opStat         != 'X'           ");
			queryBuilder.append("          and msgfuc.msgFunction     =:msgFunction    ");
			queryBuilder.append("          and mbr.mbrId              =:mbrId          ");
			queryBuilder.append(" group by mbr.mbrId                                   ");
			queryBuilder.append("   having count(*)=1                                  ");

			Query<Long> queryCheck = session.createQuery(queryBuilder.toString());
			queryCheck.setParameter("msgFunction", AccessControlConstants.PURPOSE_APPROVE_GRANT_PRIVILEGE);
			queryCheck.setParameter("mbrId", mbrId);

			List<Long> listCheck = queryCheck.list();
			return listCheck.size() == 1;
				 
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	/**
	 * YT15 Ekranından gelen red bilgilerini Yetki Verme Red yada Yetki Alma Red servislerine gönderir.
	 * 
	 * @param 	inBag
	 * @return
	 * @throws	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT15_REFUSE)
	public static CSBag refuse(CSBag inBag) throws CSException {
		int orderIndex = 1;
		CSBag outBag = new CSBag();
		try {
			SP spin = new SP();
			String msgPurpose = "";

			if (inBag.get(PARAM_KEY_SELECTION).toString().equals(AccessControlConstants.OP_ENTER))
				msgPurpose = AccessControlConstants.PURPOSE_REFUSE_GRANT_PRIVILEGE;
			if (inBag.get(PARAM_KEY_SELECTION).toString().equals(AccessControlConstants.OP_CANCEL))
				msgPurpose = AccessControlConstants.PURPOSE_REFUSE_REVOKE_PRIVILEGE;

			SP spout = createMessage(inBag, KSPConstants.YETKI, msgPurpose);
			spin.putAll(spout);

			StringBuilder errMsg = new StringBuilder();
			boolean islemVarmi 	 = false;
			String coreUserName  = CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString();

			for (int i = 0; i < inBag.getSize(PARAM_KEY_PURPOSE_LIST); ++i) {
				// skip not-selected ones
				if (inBag.get(PARAM_KEY_PURPOSE_LIST, i, "SELECT").toBoolean() && !inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_USERCODE).toString().equals("")) {
					islemVarmi = true;
					// Mesajı işlemek için gerekli bilgilir SP'ye konur
					String purpose = inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_MESAJISLEVI).toString();
					String purposeDesc = inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_MESAJTANIMI).toString();
					String msgCode = inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_MESAJKODU).toString();
					spin.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_OBJID).toString());
					spin.put(PARAM_KEY_YETKIBITISTARIHI, inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_YETKIBITISTARIHI).toString());
					spin.put(PARAM_KEY_UYEKODU, inBag.get(PARAM_KEY_UYEKODU).toString());
					spin.put(PARAM_KEY_MESAJKODU, msgCode);
					spin.put("ISLEVKODU", purpose);
					spin.put(PARAM_KEY_KULLANICIADI, inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_USERCODE).toString());
					spin.put("OP_TYPE", inBag.get(PARAM_KEY_SELECTION).toString());
					spin.put("SENDER", coreUserName);
					spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_REFUSE_GRANT_OR_REVOKE_PRIVILAGE);
					orderIndex++;
			
					errMsg.append(accessControlRefuseGrantOrRevokeWithErrorMessage(spin, purposeDesc));
				}
			}
			if (!islemVarmi)
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
				
			if (errMsg.length() > 0)
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			
			if (islemVarmi) 
				createScreenMessage(outBag, "İşleminiz Tamamlandı.");		
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	/**
	 * 
	 * @param 	spin
	 * @param 	purposeDesc
	 * @return
	 * @throws 	KSPException
	 */
	private static String accessControlRefuseGrantOrRevokeWithErrorMessage(SP spin, String purposeDesc) throws KSPException {
		String errorMessage = "";
		try {
			ServiceExecuter.executeInNewTx(spin);
		}
		catch (KSPException e) {
			errorMessage = (purposeDesc + ": " + e.getLocalizedMessage() + "\n");
		}
		return errorMessage;
	}
	
	/**
	 * Verilen Kullanıcı Koduna göre MBR_USER_AUTH_ENTRIES tablosundan ilgili kayıtları getirir.
	 * 
	 * @param userCode
	 * @return List
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public static List<MbrUserAuthEntries> getMbrUserAuthEntries(String userCodeOid, String mbrCode, String opType, String msgType, String senderMember)throws KSPException {
		List<MbrUserAuthEntries> mbrUserAuthEntriesList = null;
		try {
			Session session = HibernateUtil.getSession();

			SP memberSp = new SP();
			if (StringUtils.isNotEmpty(mbrCode)) {
				memberSp.put(PARAM_KEY_MEMBER_ID, mbrCode);
				memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				memberSp = ServiceExecuter.execute(memberSp);
				if (!memberSp.existsKey(PARAM_KEY_MBR_OID))
					throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır." , new String[] { mbrCode });
			}
			
			SP userSP = new SP();
			userSP.put(PARAM_KEY_USER_CODE, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			
			MbrUser senderUser = null;
			if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
				senderUser = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));
			
			if(senderUser!=null) {
				
				StringBuilder sqlStrBuf = new StringBuilder();
				sqlStrBuf.append("   select auth                                                                                                 ");
				sqlStrBuf.append("     from MbrUserAuthEntries as auth, Member as mbr, MbrUser mb                                                ");
				sqlStrBuf.append("    where mbr.objid = auth.authMbrIdOid                                                                        ");
				
				if (StringUtils.isNotEmpty(mbrCode))
					sqlStrBuf.append("  and mbr.mbrId=:mbrCode                                                                                   ");
				else
					sqlStrBuf.append("  and mbr.mbrId is not null                                                                                ");
				
				sqlStrBuf.append("      and auth.opType=:opType                                                                                  ");
				sqlStrBuf.append("      and auth.opStat=:opStat                                                                                  ");
				sqlStrBuf.append("      and auth.mbrUserCodeOid = mb.objid                                                                       ");
				sqlStrBuf.append("      and mb.mbrUserType.userMbrType is not null                                                               ");

				if (StringUtils.isNotEmpty(msgType))
					sqlStrBuf.append("  and auth.msgFunctionOid.msgType.msgType=:msgType                                                         ");
				if (StringUtils.isNotEmpty(userCodeOid))
					sqlStrBuf.append("  and auth.mbrUserCodeOid =:mbrUserCodeOid                                                                 ");
				
				boolean isUserHasEnoughPriForAuth = false;
				if (StringUtils.isNotEmpty(mbrCode)) {
					isUserHasEnoughPriForAuth = AccessControlUtil.isUserHasEnoughPriForAuth(senderUser.getMbrUsercode(), memberSp.getAsString(PARAM_KEY_MBR_OID), "YT", AccessControlConstants.PURPOSE_APPROVE_GRANT_PRIVILEGE);
					
					if (!(senderMember.equals(KSPConstants.MKK_CODE) || senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI) || isUserHasEnoughPriForAuth))
						sqlStrBuf.append(getCommonCriteriaForMbrUserAuthEntries(true));
					else if (isUserHasEnoughPriForAuth && !senderMember.equals(KSPConstants.MKK_CODE) && !senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)) {
						sqlStrBuf.append(getCommonCriteriaForMbrUserAuthEntries(false));
						sqlStrBuf.append(getCommonCriteriaForMbrUserMbrUserCode());
					}
				}
				else {
					if (!(senderMember.equals(KSPConstants.MKK_CODE) || senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI))) 
						sqlStrBuf.append(getCommonCriteriaForMbrUserAuthEntries(true));	
					else if (!senderMember.equals(KSPConstants.MKK_CODE) && !senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)) {
						sqlStrBuf.append(getCommonCriteriaForMbrUserAuthEntries(false));
						sqlStrBuf.append(getCommonCriteriaForMbrUserMbrUserCode());
					}
				}

				sqlStrBuf.append(" order by mbr.mbrId, auth.mbrUserCodeOid, auth.msgFunctionOid.msgType.msgType, auth.msgFunctionOid.msgFunction ");
				Query<MbrUserAuthEntries> query = session.createQuery(sqlStrBuf.toString());
				if (StringUtils.isNotEmpty(mbrCode))
					query.setParameter(QUERY_PARAM_MBR_CODE, mbrCode);

				query.setParameter(QUERY_PARAM_OP_TYPE, opType);
				query.setParameter(QUERY_PARAM_OP_STAT, AccessControlConstants.STATUS_ENTER);

				if (StringUtils.isNotEmpty(msgType))
					query.setParameter(QUERY_PARAM_MSG_TYPE, msgType);

				if (StringUtils.isNotEmpty(userCodeOid))
					query.setParameter(QUERY_PARAM_MBR_USER_CODE_OID, userCodeOid);

				if (StringUtils.isNotEmpty(mbrCode) && isUserHasEnoughPriForAuth && !senderMember.equals(KSPConstants.MKK_CODE) && !senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI))
					query.setParameter(QUERY_PARAM_MBR_OID, memberSp.getAsString(PARAM_KEY_MBR_OID));				

				MkkLogger.log(MkkLevel.INFO, "Sender User[" + senderUser + "] sql[" + sqlStrBuf.toString() + "]");
				mbrUserAuthEntriesList = query.list();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return mbrUserAuthEntriesList;
	}
	
	/**
	 * 
	 * @return
	 */
	private static String getCommonCriteriaForMbrUserMbrUserCode() {
		String[] restrictedMembers;
		StringBuilder queryBuilder = new StringBuilder();
		String resParam = CacheUtil.getGeneralParamValue("ACCESS_MEMBER_ACCESS_CONTROL", KSPConstants.MKK_CODE);
		if (StringUtils.isNotEmpty(resParam)) {
			String pattern = ",";
			restrictedMembers = resParam.split(pattern);
			for (int i = 0; i < restrictedMembers.length; i++) {
				queryBuilder.append(" and mb.mbrUsercode not like '");
				queryBuilder.append((restrictedMembers[i] + "%' "));
			}
		}
		return queryBuilder.toString();
	}
	
	/**
	 * 
	 * @param result
	 * @return
	 */
	private static String getCommonCriteriaForMbrUserAuthEntries(boolean isAuthMbrIdOidJoinMbrObjid) {
		StringBuilder queryBuilder = new StringBuilder();
		if(isAuthMbrIdOidJoinMbrObjid) 
			queryBuilder.append(" and auth.authMbrIdOid = mbr.objid                                                                                                                           ");			
		else 
			queryBuilder.append(" and auth.authMbrIdOid =:mbrOid                                                                                                                              ");
		
		queryBuilder.append("     and (    ((mb.mbrUserType.userMbrType!='5' and mb.mbrUserType.userMbrType!='7') or auth.msgFunctionOid.msgType.msgType !='YT' or auth.opType!='C')          ");
		queryBuilder.append("          and ((mb.mbrUserType.userMbrType!='6' and mb.mbrUserType.userMbrType!='8') or auth.msgFunctionOid.msgFunction !='CHANGE_PASSWORD' or auth.opType!='C') ");
		queryBuilder.append("           or (auth.opType='E')                                                                                                                                  ");
		queryBuilder.append("         )                                                                                                                                                       ");
		return queryBuilder.toString();
	}
}