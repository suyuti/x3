package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AGENT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPSTAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPSTAT_SUBTYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_TYPE_CODE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.AgentType;
import tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuth;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuthEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateLogs;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.MsgFunctionUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * YT10 Yeni Kullanıcı Tanımlama ve Güncelleme İşlemlerinin yapıldığı sınıf
 * 
 * @author cparlak
 */
@Component(name = MksComponent.AccessControl)
public class YT13 {
	public static final String YERLI = "D";
	public static final String YABANCI = "R";

	public static final String ISLEM_DURUMU_AKTIF = "Y";
	public static final String ISLEM_DURUMU_PASIF = "N";

	public static void newUserValidator(SP spin) throws KSPException {
		String certOid = spin.getAsString(PARAM_KEY_CERT_OID);
		if (certOid == null || certOid.length() == 0) {
			throw new KSPException("Sertifika bilgisi boş olamaz");
		}
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_APPROVE_USER_ENTRIES)
	public SP process_APPROVE(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();
			MbrUserUpdateEntries usUpEntry = null;
			String opType = spin.getAsString(PARAM_KEY_OP_TYPE);
			Query<MbrUserUpdateEntries> usQuery = session.createQuery("select usr from MbrUserUpdateEntries usr " +
					"where usr.objid =:objid and usr.opStat=:opStat ");
			usQuery.setParameter("objid", spin.getAsString(PARAM_KEY_OBJID));
			usQuery.setParameter("opStat", AccessControlConstants.STATUS_ENTER);

			List<MbrUserUpdateEntries> uslist = usQuery.list();
			if (!uslist.isEmpty())
				usUpEntry = uslist.get(0);
			else
				throw new KSPException(ErrorConstants.M080_errorCode, "Kaydın durumu başka bir kullanıcı tarafından güncellendi.");
			
			SP spMember = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER).put(PARAM_KEY_OID, usUpEntry.getMbrIdOid()));
			String mbrOid = usUpEntry.getMbrIdOid();
			String memberId = spMember.getAsString(PARAM_KEY_MBR_ID);
			// Yeni kullanıcı onaylama işlemi
			if (opType.equals(PARAM_KEY_ENTER)) {
				if (null != usUpEntry.getMernis() && null != usUpEntry.getMbrUserType())
					AccessControlUtil.checkUserBannedControl(usUpEntry.getMbrUserType().getUserMbrType(), String.valueOf(usUpEntry.getMernis()), false);
				String userType = usUpEntry.getMbrUserType().getUserMbrType();

				// Üye geçerlilik kontrolü yapılır
				SP spMbr = new SP();
				spMbr.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				spMbr.put(PARAM_KEY_MBR_OID, mbrOid);
				spMbr.put(PARAM_KEY_USER_TYPE, spin.get(PARAM_KEY_SENDER_TYPE));
				spMbr.put(PARAM_KEY_MSG_TYPE, KSPConstants.YETKI);
				spMbr.put(PARAM_KEY_MSG_FUNCTION, AccessControlConstants.PURPOSE_NEW_USER);
				spMbr.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.SENDER);
				ServiceExecuter.execute(spMbr);

				// yeni kullanıcı kodu türetiliyor
				String userCode = null;
				if (usUpEntry.getAgentTypeOid() != null && usUpEntry.getAgentTypeOid().equals(KSPConstants.SUNUCU_SERTIFIKASI)) {
					String tmpUserCode = null;
					for (int i = 991; i < 999; ++i) {
						tmpUserCode = memberId + i;
						MbrUser tmpUser = null;
						SP userSP = new SP();
						userSP.put(PARAM_KEY_USER_CODE, tmpUserCode);
						userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
						userSP = ServiceExecuter.execute(userSP);
						if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
							tmpUser = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));

						if (tmpUser == null) {
							userCode = tmpUserCode;
							break;
						}
						HibernateUtil.evict(tmpUser);
					}
				}
				else if (usUpEntry.getAgentTypeOid() != null && KSPConstants.SIRKET_YETKILISI.equals(usUpEntry.getAgentTypeOid()) &&
						(userType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI) || userType.equals(KSPConstants.IHRACCI_ANA_YETKILISI)
								|| userType.equals(KSPConstants.TAKASBANK)
								|| userType.equals(KSPConstants.EKK_LD_ANA_KULLANICISI) || userType.equals(KSPConstants.EKK_YS_ANA_KULLANICISI)
								|| userType.equals(KSPConstants.EKK_DIGER_ANA_KULLANICISI) || userType.equals(KSPConstants.EKK_UP_ANA_KULLANICISI)
								|| userType.equals(KSPConstants.EKKLD_KULLANICISI) || userType.equals(KSPConstants.EKKYS_KULLANICISI) || userType.equals(KSPConstants.EKK_KULLANICISI_DIGER) || userType.equals(KSPConstants.EKKUP_KULLANICISI))) {
					String tmpUserCode = null;
					for (int i = 901; i < 990; ++i) {
						tmpUserCode = memberId + i;
						MbrUser tmpUser = null;
						SP userSP = new SP();
						userSP.put(PARAM_KEY_USER_CODE, tmpUserCode);
						userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
						userSP = ServiceExecuter.execute(userSP);
						if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
							tmpUser = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));

						if (tmpUser == null) {
							userCode = tmpUserCode;
							break;
						}
						HibernateUtil.evict(tmpUser);
					}
				}
				else {
					StringBuilder tmpUserCode = new StringBuilder();

					for (int i = 1; i < 899; ++i) {
						tmpUserCode.setLength(0);
						tmpUserCode.append(memberId);
						 
						if (i < 10) {
							tmpUserCode.append("0");
						}
						if (i < 100) {
							tmpUserCode.append("0");
						}
						tmpUserCode.append(i);

						MbrUser tmpUser = null;
						SP userSP = new SP();
						userSP.put(PARAM_KEY_USER_CODE, tmpUserCode.toString());
						userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
						userSP = ServiceExecuter.execute(userSP);
						if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
							tmpUser = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));
						if (tmpUser == null) {
							userCode = tmpUserCode.toString();
							break;
						}
					}
				}

				// kullanıcı ile ilgili bilgiler set ediliyor.
				MbrUser user = new MbrUser();
				user.setMbrUsercode(userCode);
				user.setOpStat(ISLEM_DURUMU_AKTIF);
				user.setMbrIdOid(mbrOid);
				user.setMbrUserType(usUpEntry.getMbrUserType());
				user.setFirstName(usUpEntry.getFirstName());
				user.setLastName(usUpEntry.getLastName());
				user.setTitle(usUpEntry.getTitle());
				user.setAgentTypeOid(usUpEntry.getAgentTypeOid());
				user.setMernis(usUpEntry.getMernis());
				user.setTel(usUpEntry.getTel());
				user.setEmail(usUpEntry.getEmail());
				user.setCountryCodeOid(usUpEntry.getCountryCodeOid());
				user.setPswdStat(AccessControlConstants.PASIF);
				user.setLastPaswChange(new MKKDateTime().getDateTime());
				user.setFailedLoginCount(0);
				user.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				user.setDepartmentInfo(usUpEntry.getDepartmentInfo());
				user.setPortalUser(usUpEntry.getPortalUser());
				user.setVerify(usUpEntry.getVerify());
				user.setOcspCheck(KSPConstants.EVET);
				user.setPassFlag("0");
				session.save(user);
				session.flush();
				
				// Generate the password
				String password = YT26.generatePassword();

				MbrUser batchUser = new MbrUserModel().findMbrUserByMbrUsercode(KSPConstants.MKK_BATCH_USER);

				// Kullanıcı tanımlama aşamasında otomatik şifre değiştirme
				// yetkisi vermek için ekledim...
				MsgFunction msgFunc = AccessControlUtil.getDefinedMsgFuncType(KSPConstants.YETKI, AccessControlConstants.PURPOSE_CHANGE_PASSWORD);
				MbrUserAuth userAuth = new MbrUserAuth();
				userAuth.setMbrUser(user);
				userAuth.setMemberIdOid(mbrOid);
				userAuth.setMsgFunction(msgFunc);
				userAuth.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuth.setAuthDate(new MKKDateTime(true).toDateString());
				session.save(userAuth);
				session.flush();

				MbrUserAuthEntries userAuthEnt = new MbrUserAuthEntries();
				userAuthEnt.setMbrUserCodeOid(user.getObjid());
				userAuthEnt.setAuthMbrIdOid(mbrOid);
				userAuthEnt.setMsgFunctionOid(msgFunc);
				userAuthEnt.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuthEnt.setApprovalDate(new MKKDateTime(true).toDateString());
				userAuthEnt.setApprovalTime(new MKKDateTime(false).toTimeString());
				userAuthEnt.setEntranceDate(new MKKDateTime(true).toDateString());
				userAuthEnt.setEntMbrUserCode(batchUser);
				userAuthEnt.setGrantEntryOid(userAuth.getObjid());
				userAuthEnt.setOpType(AccessControlConstants.OP_ENTER);
				userAuthEnt.setOpStat(AccessControlConstants.STATUS_APPROVE);
				session.save(userAuthEnt);
				session.flush();
				
							 
				msgFunc = getDefinedMsgFuncTypeByPageName(KSPConstants.PAGE, KSPConstants.PURPOSE_PAGE_YT24);
				userAuth = new MbrUserAuth();
				userAuth.setMbrUser(user);
				userAuth.setMemberIdOid(mbrOid);
				userAuth.setMsgFunction(msgFunc);
				userAuth.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuth.setAuthDate(new MKKDateTime(true).toDateString());
				session.save(userAuth);
				session.flush();
			 
				userAuthEnt = new MbrUserAuthEntries();
				userAuthEnt.setMbrUserCodeOid(user.getObjid());
				userAuthEnt.setAuthMbrIdOid(mbrOid);
				userAuthEnt.setMsgFunctionOid(msgFunc);
				userAuthEnt.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuthEnt.setApprovalDate(new MKKDateTime(true).toDateString());
				userAuthEnt.setApprovalTime(new MKKDateTime(false).toTimeString());
				userAuthEnt.setEntranceDate(new MKKDateTime(true).toDateString());
				userAuthEnt.setEntMbrUserCode(batchUser);
				userAuthEnt.setGrantEntryOid(userAuth.getObjid());
				userAuthEnt.setOpType(AccessControlConstants.OP_ENTER);
				userAuthEnt.setOpStat(AccessControlConstants.STATUS_APPROVE);
				session.save(userAuthEnt);
				session.flush();
				 
				 
				/**
				 * PRT-18339 kapsamında YT13 Onay sonrasında otomatikman YT14 Kullanıcı Yetki Tanımlama yetkisi verilmektedir.
				 */
				MsgFunction msgFuncYT14Grant = AccessControlUtil.getDefinedMsgFuncType(KSPConstants.YETKI,
						AccessControlConstants.PURPOSE_GRANT_PRIVILAGE);
				MbrUserAuth userAuthYT14Grant = new MbrUserAuth();
				userAuthYT14Grant.setMbrUser(user);
				userAuthYT14Grant.setMemberIdOid(mbrOid);
				userAuthYT14Grant.setMsgFunction(msgFuncYT14Grant);
				userAuthYT14Grant.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuthYT14Grant.setAuthDate(new MKKDateTime(true).toDateString());
				session.save(userAuthYT14Grant);
				session.flush();

				userAuthYT14Grant = new MbrUserAuth();
				userAuthYT14Grant.setMbrUser(user);
				userAuthYT14Grant.setMemberIdOid(mbrOid);
				userAuthYT14Grant.setMsgFunction(getDefinedMsgFuncTypeByPageName(KSPConstants.PAGE, KSPConstants.PURPOSE_PAGE_YT14));
				userAuthYT14Grant.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuthYT14Grant.setAuthDate(new MKKDateTime(true).toDateString());
				session.save(userAuthYT14Grant);
				session.flush();

				MbrUserAuthEntries userAuthEntYT14Grant = new MbrUserAuthEntries();
				userAuthEntYT14Grant.setMbrUserCodeOid(user.getObjid());
				userAuthEntYT14Grant.setAuthMbrIdOid(mbrOid);
				userAuthEntYT14Grant.setMsgFunctionOid(msgFuncYT14Grant);
				userAuthEntYT14Grant.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuthEntYT14Grant.setApprovalDate(new MKKDateTime(true).toDateString());
				userAuthEntYT14Grant.setApprovalTime(new MKKDateTime(false).toTimeString());
				userAuthEntYT14Grant.setEntranceDate(new MKKDateTime(true).toDateString());
				userAuthEntYT14Grant.setEntMbrUserCode(batchUser);
				userAuthEntYT14Grant.setGrantEntryOid(userAuthYT14Grant.getObjid());
				userAuthEntYT14Grant.setOpType(AccessControlConstants.OP_ENTER);
				userAuthEntYT14Grant.setOpStat(AccessControlConstants.STATUS_APPROVE);
				session.save(userAuthEntYT14Grant);
				session.flush();
				

				/**
				 * PRT-18339 kapsamında YT13 Onay sonrasında otomatikman YT14 Kullanıcı Yetki Kaldırma yetkisi verilmektedir.
				 */
				MsgFunction msgFuncYT14Revoke = AccessControlUtil.getDefinedMsgFuncType(KSPConstants.YETKI,
						AccessControlConstants.PURPOSE_REVOKE_PRIVILAGE);
				MbrUserAuth userAuthYT14Revoke = new MbrUserAuth();
				userAuthYT14Revoke.setMbrUser(user);
				userAuthYT14Revoke.setMemberIdOid(mbrOid);
				userAuthYT14Revoke.setMsgFunction(msgFuncYT14Revoke);
				userAuthYT14Revoke.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuthYT14Revoke.setAuthDate(new MKKDateTime(true).toDateString());
				session.save(userAuthYT14Revoke);
				session.flush();

				MbrUserAuthEntries userAuthEntYT14Revoke = new MbrUserAuthEntries();
				userAuthEntYT14Revoke.setMbrUserCodeOid(user.getObjid());
				userAuthEntYT14Revoke.setAuthMbrIdOid(mbrOid);
				userAuthEntYT14Revoke.setMsgFunctionOid(msgFuncYT14Revoke);
				userAuthEntYT14Revoke.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuthEntYT14Revoke.setApprovalDate(new MKKDateTime(true).toDateString());
				userAuthEntYT14Revoke.setApprovalTime(new MKKDateTime(false).toTimeString());
				userAuthEntYT14Revoke.setEntranceDate(new MKKDateTime(true).toDateString());
				userAuthEntYT14Revoke.setEntMbrUserCode(batchUser);
				userAuthEntYT14Revoke.setGrantEntryOid(userAuthYT14Revoke.getObjid());
				userAuthEntYT14Revoke.setOpType(AccessControlConstants.OP_ENTER);
				userAuthEntYT14Revoke.setOpStat(AccessControlConstants.STATUS_APPROVE);
				session.save(userAuthEntYT14Revoke);
				session.flush();
				

				MsgFunction msgFuncReport = AccessControlUtil.getDefinedMsgFuncType(KSPConstants.REPORTS, KSPConstants.PURPOSE_REPORT_GENERATE);
				MbrUserAuth userAuthReportGenerate = new MbrUserAuth();
				userAuthReportGenerate.setMbrUser(user);
				userAuthReportGenerate.setMemberIdOid(mbrOid);
				userAuthReportGenerate.setMsgFunction(msgFuncReport);
				userAuthReportGenerate.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuthReportGenerate.setAuthDate(new MKKDateTime(true).toDateString());
				session.save(userAuthReportGenerate);
				session.flush();

				MbrUserAuthEntries userAuthEntReportGenerate = new MbrUserAuthEntries();
				userAuthEntReportGenerate.setMbrUserCodeOid(user.getObjid());
				userAuthEntReportGenerate.setAuthMbrIdOid(mbrOid);
				userAuthEntReportGenerate.setMsgFunctionOid(msgFuncReport);
				userAuthEntReportGenerate.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuthEntReportGenerate.setApprovalDate(new MKKDateTime(true).toDateString());
				userAuthEntReportGenerate.setApprovalTime(new MKKDateTime(false).toTimeString());
				userAuthEntReportGenerate.setEntranceDate(new MKKDateTime(true).toDateString());
				userAuthEntReportGenerate.setEntMbrUserCode(batchUser);
				userAuthEntReportGenerate.setGrantEntryOid(userAuthReportGenerate.getObjid());
				userAuthEntReportGenerate.setOpType(AccessControlConstants.OP_ENTER);
				userAuthEntReportGenerate.setOpStat(AccessControlConstants.STATUS_APPROVE);
				session.save(userAuthEntReportGenerate);
				session.flush();
				 
				MsgFunction msgFuncReportRP255 = AccessControlUtil.getDefinedMsgFuncType(KSPConstants.REPORTS, KSPConstants.PURPOSE_RP255);
				MbrUserAuth userAuthReportGenerateRP255 = new MbrUserAuth();
				userAuthReportGenerateRP255.setMbrUser(user);
				userAuthReportGenerateRP255.setMemberIdOid(mbrOid);
				userAuthReportGenerateRP255.setMsgFunction(msgFuncReportRP255);
				userAuthReportGenerateRP255.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuthReportGenerateRP255.setAuthDate(new MKKDateTime(true).toDateString());
				session.save(userAuthReportGenerateRP255);
				session.flush();

				userAuthReportGenerateRP255 = new MbrUserAuth();
				userAuthReportGenerateRP255.setMbrUser(user);
				userAuthReportGenerateRP255.setMemberIdOid(mbrOid);
				userAuthReportGenerateRP255.setMsgFunction(getDefinedMsgFuncTypeByPageName(KSPConstants.PAGE, KSPConstants.PURPOSE_RP255));
				userAuthReportGenerateRP255.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuthReportGenerateRP255.setAuthDate(new MKKDateTime(true).toDateString());
				session.save(userAuthReportGenerateRP255);
				session.flush();
				
				 
				MbrUserAuthEntries userAuthEntReportGenerateRP255 = new MbrUserAuthEntries();
				userAuthEntReportGenerateRP255.setMbrUserCodeOid(user.getObjid());
				userAuthEntReportGenerateRP255.setAuthMbrIdOid(mbrOid);
				userAuthEntReportGenerateRP255.setMsgFunctionOid(msgFuncReportRP255);
				userAuthEntReportGenerateRP255.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userAuthEntReportGenerateRP255.setApprovalDate(new MKKDateTime(true).toDateString());
				userAuthEntReportGenerateRP255.setApprovalTime(new MKKDateTime(false).toTimeString());
				userAuthEntReportGenerateRP255.setEntranceDate(new MKKDateTime(true).toDateString());
				userAuthEntReportGenerateRP255.setEntMbrUserCode(batchUser);
				userAuthEntReportGenerateRP255.setGrantEntryOid(userAuthReportGenerateRP255.getObjid());
				userAuthEntReportGenerateRP255.setOpType(AccessControlConstants.OP_ENTER);
				userAuthEntReportGenerateRP255.setOpStat(AccessControlConstants.STATUS_APPROVE);
				session.save(userAuthEntReportGenerateRP255);
				session.flush();
				
				 
				// MBR_USER_UPDATE_ENTRIES tablosundaki kaydın durumu ON olarak
				// güncellenir.
				usUpEntry.setOpStat(AccessControlConstants.STATUS_APPROVE);
				SP userSP = new SP();
				userSP.put(PARAM_KEY_USER_CODE, spin.getAsString(PARAM_KEY_SENDER));
				userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				userSP = ServiceExecuter.execute(userSP);
				usUpEntry.setAppMbrUserCodeOid(userSP.getAsString(PARAM_KEY_USER_OID));
				usUpEntry.setMbrUserCodeOid(user.getObjid());
				usUpEntry.setApprovalDate(new MKKDateTime(true).toDateString());
				usUpEntry.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
				session.saveOrUpdate(usUpEntry);
				session.flush();
				spout.put("KULLANICI_KODU", user.getMbrUsercode());
				spout.put("NAMESURNAME", user.getFirstName() + " " + user.getLastName());
				spout.put("PASSWORD", password);
				SP notifSp = new SP();
				notifSp.put(PARAM_KEY_SENDER, KSPConstants.MKK);
				notifSp.put(PARAM_KEY_MSG_TYPE, KSPConstants.YETKI);
				notifSp.put(PARAM_KEY_PURPOSE, AccessControlConstants.PURPOSE_APPROVE_NEW_USER_MAIL);
				notifSp.put(PARAM_KEY_MBR_ID, memberId);
				notifSp.put(PARAM_KEY_MBR_USERCODE, user.getMbrUsercode());
				notifSp.put("FIRST_NAME", user.getFirstName() == null ? "" : user.getFirstName());
				notifSp.put("LAST_NAME", user.getLastName() == null ? "" : user.getLastName());
				if (user.getAgentTypeOid() != null) {
					AgentType agentType = session.get(AgentType.class, user.getAgentTypeOid());
					notifSp.put(PARAM_KEY_AGENT_TYPE, agentType.getAgentType() == null ? "" : agentType.getAgentType());
				}
				else {
					notifSp.put(PARAM_KEY_AGENT_TYPE, "");
				}
				AccessControlUtil.call_NOTIFICATION(notifSp, ErrorConstants._0000_errorCode,
				        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
			else if (opType.equals("UPDATE")) {
				// Kullanıcı bilgileri güncellenir
				MbrUser user = session.get(MbrUser.class, usUpEntry.getMbrUserCodeOid());

				if ((StringUtils.equals(user.getOpStat(), AccessControlConstants.KULLANICI_PASIF) || StringUtils.equals(user.getOpStat(), AccessControlConstants.ISLEM_YAPAMAZ))
						&& StringUtils.equals(usUpEntry.getMbrUserOpStat(), AccessControlConstants.ISLEM_YAPABILIR)
						&& (null != usUpEntry.getMernis() && null != usUpEntry.getMbrUserType())) {
						AccessControlUtil.checkUserBannedControl(usUpEntry.getMbrUserType().getUserMbrType(), String.valueOf(usUpEntry.getMernis()), false);
				}
				String oldName = user.getFirstName();
				String oldLastName = user.getLastName();
				String userCode = user.getMbrUsercode();
				SP notifSp = new SP();
				if (spin.getAsString("SENDER_MEMBER").equals(KSPConstants.MKK_CODE)) {

					if (!StringUtils.isBlank(oldName)) {
						if (!oldName.equals(usUpEntry.getFirstName()))
							notifSp.put("NAME", usUpEntry.getFirstName());
					}
					else
						notifSp.put("NAME", usUpEntry.getFirstName());

					if (!StringUtils.isBlank(oldLastName)) {
						if (!oldLastName.equals(usUpEntry.getLastName()))
							notifSp.put("SURNAME", usUpEntry.getLastName());
					}
					else
						notifSp.put("SURNAME", usUpEntry.getLastName());

					if (!user.getOpStat().equals(usUpEntry.getMbrUserOpStat())) {
						if (usUpEntry.getMbrUserOpStat().equals(AccessControlConstants.ISLEM_YAPABILIR))
							notifSp.put(PARAM_KEY_OP_STAT, "Aktif");
						if (usUpEntry.getMbrUserOpStat().equals(AccessControlConstants.KULLANICI_PASIF))
							notifSp.put(PARAM_KEY_OP_STAT, "Pasif");
						if (usUpEntry.getMbrUserOpStat().equals(AccessControlConstants.ISLEM_YAPAMAZ))
							notifSp.put(PARAM_KEY_OP_STAT, "İşlem Yapamaz");
					}

					if ((user.getAgentTypeOid() != null && usUpEntry.getAgentTypeOid() != null)
							&&(!user.getAgentTypeOid().equals(usUpEntry.getAgentTypeOid()))) {
							List<?> list = CacheHelper.getCacheAllListByCacheName(AgentType.class);
							for (int i = 0; i < list.size(); i++) {
								AgentType agentType = (AgentType) list.get(i);
								if (agentType.getObjid().equals(usUpEntry.getAgentTypeOid()))
									notifSp.put(PARAM_KEY_AGENT_TYPE, agentType.getAgentType());
						}
					}
				}

				// Üye geçerlilik kontrolü yapılır
				SP spMbr = new SP();
				spMbr.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				spMbr.put(PARAM_KEY_MBR_OID, mbrOid);
				spMbr.put(PARAM_KEY_USER_TYPE, spin.get(PARAM_KEY_SENDER_TYPE));
				spMbr.put(PARAM_KEY_MSG_TYPE, KSPConstants.YETKI);
				spMbr.put(PARAM_KEY_MSG_FUNCTION, AccessControlConstants.PURPOSE_NEW_USER);
				spMbr.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.SENDER);
				ServiceExecuter.execute(spMbr);

				boolean isPortalUpdated = false;
				if ((StringUtils.equals(user.getOpStat(), KSPConstants.USER_ACTIVE)
						&& StringUtils.equals(usUpEntry.getMbrUserOpStat(), AccessControlConstants.ISLEM_YAPAMAZ)
						&& (StringUtils.equals(usUpEntry.getMbrUserOpStatSubType(), KSPConstants.ISLEM_YAPAMAZ_IA)
								|| StringUtils.equals(usUpEntry.getMbrUserOpStatSubType(), KSPConstants.ISLEM_YAPAMAZ_SB))) 
						&& (StringUtils.equals(user.getPortalUser(), AccessControlConstants.YES_FLAG)) ){
						user.setPortalUser(AccessControlConstants.NO_FLAG);
						insertMbrUserUpdateLog(usUpEntry.getObjid(), "15", AccessControlConstants.YES_FLAG,
								AccessControlConstants.NO_FLAG);
						isPortalUpdated = true;
				}

				if ((StringUtils.equals(user.getOpStat(), KSPConstants.USER_PASSIVE)
						&& StringUtils.equals(usUpEntry.getMbrUserOpStat(), AccessControlConstants.ISLEM_YAPAMAZ)
						&& (StringUtils.equals(usUpEntry.getMbrUserOpStatSubType(), KSPConstants.ISLEM_YAPAMAZ_IA)
								|| StringUtils.equals(usUpEntry.getMbrUserOpStatSubType(), KSPConstants.ISLEM_YAPAMAZ_SB)))
						&& (StringUtils.equals(user.getPortalUser(), AccessControlConstants.YES_FLAG))) {
						user.setPortalUser(AccessControlConstants.NO_FLAG);
						insertMbrUserUpdateLog(usUpEntry.getObjid(), "15", AccessControlConstants.YES_FLAG,
								AccessControlConstants.NO_FLAG);
						isPortalUpdated = true;
				}

				if ((StringUtils.equals(user.getOpStat(), AccessControlConstants.ISLEM_YAPAMAZ)
						&& (StringUtils.equals(user.getOpStatSubType(), KSPConstants.ISLEM_YAPAMAZ_SS) &&
								(StringUtils.equals(usUpEntry.getMbrUserOpStatSubType(), KSPConstants.ISLEM_YAPAMAZ_IA)
										|| StringUtils.equals(usUpEntry.getMbrUserOpStatSubType(), KSPConstants.ISLEM_YAPAMAZ_SB)))) 
						&& (StringUtils.equals(user.getPortalUser(), AccessControlConstants.YES_FLAG))) {
						user.setPortalUser(AccessControlConstants.NO_FLAG);
						insertMbrUserUpdateLog(usUpEntry.getObjid(), "15", AccessControlConstants.YES_FLAG,
								AccessControlConstants.NO_FLAG);
						isPortalUpdated = true;
				}

				user.setOpStat(usUpEntry.getMbrUserOpStat());
				user.setOpStatSubType(usUpEntry.getMbrUserOpStatSubType());
				user.setFirstName(usUpEntry.getFirstName());
				user.setLastName(usUpEntry.getLastName());
				user.setTitle(usUpEntry.getTitle());
				user.setAgentTypeOid(usUpEntry.getAgentTypeOid());
				user.setMernis(usUpEntry.getMernis());
				user.setTel(usUpEntry.getTel());
				user.setEmail(usUpEntry.getEmail());
				user.setCountryCodeOid(usUpEntry.getCountryCodeOid());
				user.setDepartmentInfo(usUpEntry.getDepartmentInfo());
				user.setCertEndDate(usUpEntry.getCertEndDate());

				if (!isPortalUpdated)
					user.setPortalUser(usUpEntry.getPortalUser());

				user.setMbrUserType(usUpEntry.getMbrUserType());
				session.saveOrUpdate(user);
				session.flush();
				
				 
				// MBR_USER_UPDATE_ENTRIES tablosundaki kaydın durumu ON olarak
				// güncellenir.
				usUpEntry.setOpStat(AccessControlConstants.STATUS_APPROVE);

				MbrUser appMbrUser = null;
				SP userSP = new SP();
				userSP.put(PARAM_KEY_USER_CODE, spin.getAsString(PARAM_KEY_SENDER));
				userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				userSP = ServiceExecuter.execute(userSP);
				if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
					appMbrUser = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));

				usUpEntry.setAppMbrUserCodeOid(appMbrUser != null ? appMbrUser.getObjid() : "");
				usUpEntry.setApprovalDate(new MKKDateTime(true).toDateString());
				usUpEntry.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
				session.saveOrUpdate(usUpEntry);
				session.flush();

				SP portalSp = new SP().setServiceName(MksServiceEnum.ACCESSCONTROL_MAKE_MBR_USER_NOTIF)
						.put(PARAM_KEY_MBR_USERCODE, user.getMbrUsercode()).put(PARAM_KEY_OPSTAT, user.getOpStat()).put(PARAM_KEY_OPSTAT_SUBTYPE, user.getOpStatSubType());
				ServiceExecuter.execute(portalSp);

				if (!notifSp.isEmpty()) { // bir MKK kullanıcısı diğer
					// kullanıcılıarın bilgilerini
					// güncellerse kullanıcılara
					// bildirim atılacak.

					notifSp.put("OLD_NAME", oldName);
					notifSp.put("OLD_LASTNAME", oldLastName);
					notifSp.put(PARAM_KEY_USER_CODE, userCode);
					notifSp.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
					notifSp.put(PARAM_KEY_SENDER, KSPConstants.MKK_CODE);
					notifSp.put("EMAIL", usUpEntry.getEmail());
					notifSp.put("MBR_CODE", memberId);
					notifSp.put(PARAM_KEY_PURPOSE, AccessControlConstants.PURPOSE_APPROVE_UPDATE_USER_NOTIF);

					AccessControlUtil.call_NOTIFICATION(notifSp, ErrorConstants._0000_errorCode,
					        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				}
			}
			else if (opType.equals("CANCEL")) {
				MbrUser user = session.get(MbrUser.class, usUpEntry.getMbrUserCodeOid());

				// MBR_USER_UPDATE_ENTRIES tablosundaki kaydın durumu "ON"
				// yapılır
				usUpEntry.setOpStat(AccessControlConstants.STATUS_APPROVE);
				usUpEntry.setApprovalDate(new MKKDateTime(true).toDateString());
				usUpEntry.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
				SP userSP = new SP();
				userSP.put(PARAM_KEY_USER_CODE, spin.getAsString(PARAM_KEY_SENDER));
				userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				userSP = ServiceExecuter.execute(userSP);
				usUpEntry.setAppMbrUserCodeOid(userSP.getAsString(PARAM_KEY_USER_OID));
				session.saveOrUpdate(usUpEntry);

				// Before cancelling the user, we have to break all
				// the associations.
				// Cancel the user
				user.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.saveOrUpdate(user);
				
				int updateResult = 0;
				Query<MbrUserAuth> queryUpdateAuthOfRecordStatus = session.createQuery( "update MbrUserAuth auth set auth.recordStatus = 'D' where auth.mbrUser.objid=:mbrUserCodeOid");
				queryUpdateAuthOfRecordStatus.setParameter("mbrUserCodeOid", user.getObjid());
				updateResult = queryUpdateAuthOfRecordStatus.executeUpdate();
				MkkLogger.log(MkkLevel.INFO, "Cancel "  + updateResult +  "all the authorizations of the user >> ");
				// Flush all the changes
				session.flush();
 
					SP portalSp = new SP().setServiceName(MksServiceEnum.ACCESSCONTROL_MAKE_MBR_USER_NOTIF)
							.put(PARAM_KEY_MBR_USERCODE, user.getMbrUsercode()).put(PARAM_KEY_OPSTAT, KSPConstants.ISLEM_YAPAMAZ).put(PARAM_KEY_OPSTAT_SUBTYPE, "");
					ServiceExecuter.execute(portalSp);
			}

			try {
				CacheUtil.refreshCache(MbrUser.class);
			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, "MbrUser cache refresh has error!", ex);
			}
			// make the notification
			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}


	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_REFUSE_USER_ENTRIES)
	public SP process_REFUSE(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();
			MbrUserUpdateEntries usUpEntry = null;
			String opType = spin.getAsString(PARAM_KEY_OP_TYPE);
			Query<?> query = session.createQuery("select usr from MbrUserUpdateEntries usr " +
					"where usr.objid =:objid and usr.opStat=:opStat ");
			query.setParameter("objid", spin.getAsString(PARAM_KEY_OBJID));
			query.setParameter("opStat", AccessControlConstants.STATUS_ENTER);
			List<?> list = query.list();
			if (!list.isEmpty()) {
				usUpEntry = (MbrUserUpdateEntries) list.get(0);
			}
			else {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}
			
			if (opType.equals(PARAM_KEY_ENTER) || opType.equals(PARAM_KEY_UPDATE) || opType.equals(PARAM_KEY_CANCEL)) {
				// Güncelleme işlemi ise certIdOid alanı null olabilir
				
				if ((usUpEntry.getCertIdOid() != null) && opType.equals(PARAM_KEY_ENTER)) {
					MKKCertificate cert = session.get(
							MKKCertificate.class, usUpEntry.getCertIdOid());
					// Sertifika eşleşme durumu "N" olarak güncellenir.
					cert.setAssigned("N");
					session.saveOrUpdate(cert);
					session.flush();
				}

				// MBR_USER_UPDATE_ENTRIES tablosundaki kaydın durumu IP olarak güncellenir.
				usUpEntry.setOpStat(AccessControlConstants.STATUS_CANCEL);
				SP userSP = new SP();
				userSP.put(PARAM_KEY_USER_CODE, spin.getAsString(PARAM_KEY_SENDER));
				userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				userSP = ServiceExecuter.execute(userSP);
				usUpEntry.setAppMbrUserCodeOid(userSP.getAsString(PARAM_KEY_USER_OID));
				usUpEntry.setApprovalDate(new MKKDateTime(true).toDateString());
				usUpEntry.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
				session.saveOrUpdate(usUpEntry);
				session.flush();
			}

			// make the notification
			AccessControlUtil.call_NOTIFICATION(spin,
			        ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}

	/**
	 * ACCESSCONTROL_MAKE_MBR_USER_NOTIF {MBR_USERCODE, OPSTAT, OPSTAT_SUBTYPE} alanlari ve {YT, MBRUSER_OPSTAT_UPDATE} mesaji ile bildirim yapilir.
	 * 
	 * @param spin{MBR_USERCODE, OPSTAT, SUB_OPSTAT}
	 * @return {}
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESSCONTROL_MAKE_MBR_USER_NOTIF)
	public SP makeUpdateMbrUserNotif(SP spin) throws KSPException {

		SP sp = new SP()
				.put(PARAM_KEY_PURPOSE, "MBRUSER_OPSTAT_UPDATE")
				.put(PARAM_KEY_SENDER, KSPConstants.MKK)
				.put("SENDER_REFERENCE", KSPConstants.MKK);

		SPUtil.copyValuesIntoSP(spin, sp, new String[] { PARAM_KEY_MBR_USERCODE, PARAM_KEY_OPSTAT, PARAM_KEY_OPSTAT_SUBTYPE });
		AccessControlUtil.call_NOTIFICATION(sp, ErrorConstants._0000_errorCode,
		        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		return new SP();
	}
	
	/**
	 * @param 	userOid
	 * @param 	fieldOid
	 * @param 	oldValue
	 * @param 	newValue
	 * @throws 	KSPException
	 */
	private static void insertMbrUserUpdateLog(String userOid, String fieldOid, String oldValue, String newValue) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			MbrUserUpdateLogs mbrUserUpdateLog = new MbrUserUpdateLogs();
			mbrUserUpdateLog.setMbrUserFieldsOid(fieldOid);
			mbrUserUpdateLog.setMbrUserUpdateEntriesOid(userOid);
			mbrUserUpdateLog.setNewValue(newValue);
			mbrUserUpdateLog.setOldValue(oldValue);
			session.save(mbrUserUpdateLog);
			session.flush();			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * @param 	msgTypeCode
	 * @param 	pageName
	 * @return
	 * @throws 	KSPException
	 */
	private static MsgFunction getDefinedMsgFuncTypeByPageName(String msgTypeCode, String pageName) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select MSG_FUNCTION                   ");
			queryBuilder.append("     from MSG_FUNCTIONS m, MSG_TYPES t   ");
			queryBuilder.append("    where M.MSG_TYPE_OID = t.OBJID       ");
			queryBuilder.append("    and M.MSG_FUNCTION LIKE :msgFunction ");
			queryBuilder.append("    and t.MSG_TYPE = :msgTypeCode        ");
			queryBuilder.append("    and T.RECORD_STATUS = 'A'            ");
			queryBuilder.append("    and M.RECORD_STATUS = 'A'            ");

			Query<?> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_FUNCTION, "PG_" + pageName + "%");
			query.setParameter(QUERY_PARAM_MSG_TYPE_CODE, msgTypeCode);
			
			return MsgFunctionUtil.getMsgFunctionByMsgTypeFuncCode(msgTypeCode, query.list().get(0).toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static void updateUserCertificateValidator(SP spin) throws KSPException {

	}

	public static void updateUserValidator(SP spin) throws KSPException {
	}
}