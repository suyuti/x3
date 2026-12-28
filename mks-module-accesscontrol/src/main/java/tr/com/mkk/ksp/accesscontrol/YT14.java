package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAGLANAN_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEVKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KULLANICIADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OST_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ROL_VERILEN_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYEKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YETKIBITISTARIHI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION_PAGE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_TYPE_PG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_TYPE;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.DepartmentsMsgFuncDesc;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuthEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.accesscontrol.orm.MsgMbrMatrix;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgTypeModel;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author msurav
 * 
 */
@Component(name = MksComponent.AccessControl)
public class YT14 {

	private static final String ERROR_DESC_MY12  = "Kullanıcı kodu sistemde tanımlı olmalıdır";
	private static final String ERROR_DESC_U120  = "Gönderen kullanıcı sistemde tanımlı olmalıdır.";
	private static final String ERROR_DESC_U001  = "Gönderen Üye kodu tanımlı olmalıdır.";
	private static final String ERROR_DESC_MY24  = "Kullanıcının bu yetkisi mevcut";
	private static final String ERROR_DESC_MY40  = "Bu kullanici için sistemde ayni kriterlere sahip daha önceden girilmis kayit bulunmaktadir.";
	
	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_GRANT_PRIVILAGE <br>
	 * <b>Amac: </b>Kullanıcılara mesaj işlevi ve üye bazında yetki verilmesini sağlar.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GRANT_PRIVILAGE)
	public SP grantPrivilage(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String userCode       = spin.getAsString(PARAM_KEY_KULLANICIADI);
			String senderUserCode = spin.getAsString(PARAM_KEY_SENDER);
			String mbrId          = spin.getAsString(PARAM_KEY_UYEKODU);
			String msgCode        = spin.getAsString(PARAM_KEY_MESAJKODU);
			String msgPurpose     = spin.getAsString(PARAM_KEY_ISLEVKODU);
			String endDateAuth    = spin.getAsString(PARAM_KEY_YETKIBITISTARIHI);
			
			MbrUser user = AccessControlUtil.getMemberUser(userCode);
			if (user == null)
				throw new KSPException(ErrorConstants.MY12_errorCode, ERROR_DESC_MY12);
			
			MbrUser senderUser = AccessControlUtil.getMemberUser(senderUserCode);
			if (senderUser == null)
				throw new KSPException(ErrorConstants.U120_errorCode, ERROR_DESC_U120);

			SP memberSp = new SP();
			memberSp.put(PARAM_KEY_MEMBER_ID, mbrId);
			memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSp = ServiceExecuter.execute(memberSp);

			if (!memberSp.existsKey(PARAM_KEY_MBR_OID))
				throw new KSPException(ErrorConstants.U001_errorCode, ERROR_DESC_U001, new String[] { mbrId });

			if (!StringUtils.isEmpty(endDateAuth) && MKKDateTimeUtil.isBeforeDate(new MKKDateTime(endDateAuth), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.YT019_errorCode, "Yetki Bitiş Tarihi güncel tarihten küçük olmamalıdır.");

			if ((msgCode.equals(KSPConstants.ELUS) && memberSp.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.MBR_CLASS_EKK)
					&& !memberSp.getAsString(PARAM_KEY_MBR_STATUS_CODE).equals(KSPConstants.MEMBER_STATUS_ACTIVE))
					&& (msgPurpose.equals("ELUS_US16_NEW") || msgPurpose.equals("ELUS_US18_CANCEL") || msgPurpose.equals("ELUS_US18_CONFIRM")
							|| msgPurpose.equals("ELUS_NEW_EXPORT")
							|| msgPurpose.equals("ELUS_CANCEL_NEW_EXPORT") || msgPurpose.equals("ELUS_CONFIRM_NEW_EXPORT")
							|| msgPurpose.equals("ELUS_NEW_CANCEL_LD") || msgPurpose.equals("ELUS_US32_APPROVE")
							|| msgPurpose.equals("ELUS_US32_CANCEL") || msgPurpose.equals("ELUS_US38_FIRST_ACCEPT_LD")
							|| msgPurpose.equals("ELUS_US38_FIRST_REFUSE_LD") || msgPurpose.equals("ELUS_US40_CANCEL_LD")
							|| msgPurpose.equals("ELUS_US40_ACCEPT_LD") || msgPurpose.equals("ELUS_US40_REFUSE_LD")))
				throw new KSPException(ErrorConstants.YT85_errorCode, "Yetki alınmak istenen üyenin statüsü 'Aktif' olmalıdır.");

			// validate member
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			spIn.put(PARAM_KEY_MEMBER_ID      , mbrId);
			spIn.put(PARAM_KEY_USER_TYPE      , spin.get(PARAM_KEY_SENDER_TYPE));
			spIn.put(PARAM_KEY_MSG_TYPE       , KSPConstants.YETKI);
			spIn.put(PARAM_KEY_MSG_FUNCTION   , AccessControlConstants.PURPOSE_NEW_USER);
			spIn.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.SENDER);
			ServiceExecuter.execute(spIn);
			
			if (new MsgTypeModel().findByMsgType(msgCode) == null)
				throw new KSPException(ErrorConstants.MF09_errorCode, "yetki verilecek mesaj kodu tanımlı olmalıdır", new String[] { msgCode });

			MsgFunction msgFunc = AccessControlUtil.getDefinedMsgFuncType(msgCode, msgPurpose);
			if (msgFunc == null)
				throw new KSPException(ErrorConstants.MF10_errorCode, "yetki verilecek mesaj işlevi tanımlı olmalıdır");

			if (AccessControlUtil.isUserHasEnoughPriForAuth(userCode, memberSp.getAsString(PARAM_KEY_MBR_OID), msgCode, msgPurpose))
				throw new KSPException(ErrorConstants.MY24_errorCode, ERROR_DESC_MY24);

			String byPass = CacheUtil.getGeneralParamByKeyCode(AccessControlConstants.BYPASS_YT94, "T").getKeyValue();
			if (user.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI) && mbrId.equals(KSPConstants.MKK_CODE)
			        && !isPrivSuitableForDepartment(userCode, msgCode, msgPurpose)
			        && !byPass.equals("T"))
				throw new KSPException(ErrorConstants.YT94_errorCode);

			if (user.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)) {
				boolean dataIsExists = checkDeptAuthorityExists(spin.getAsString(PARAM_KEY_ISLEVKODU));
				if (dataIsExists && checkDeptAuthorityNotExists(msgPurpose, user.getMbrUsercode()))
					throw new KSPException(ErrorConstants.YT107_errorCode, "Kullanıcının departmınanın ilgili mesaj fonksiyonu için yetki tanımı bulunmamaktadır.");
			}
			
			AccessControlUtil.checkYT99(msgPurpose, memberSp.getAsString(PARAM_KEY_MBR_ID), memberSp.getAsString(PARAM_KEY_MBR_OID), user);
			
			if (senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)
					&& memberSp.getAsString(PARAM_KEY_MBR_ID).equals(KSPConstants.MKK_CODE)
					&& !user.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI))
				throw new KSPException(ErrorConstants.YT48_errorCode);

			SP mbr = new SP();
			mbr.put(PARAM_KEY_OID, user.getMbrIdOid());
			mbr.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbr = ServiceExecuter.execute(mbr);
			if (!user.getMbrIdOid().equals(mbr.getAsString(PARAM_KEY_OP_MBR_ID_OID)) && KSPConstants.OST_VERSION_1.equals(mbr.getAsString(PARAM_KEY_MBR_OST_VERSION))
					&& !AccessControlUtil.controlMsgFunction(msgPurpose)
					&& !senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI) && !msgCode.equals(KSPConstants.EGK)) {
				throw new KSPException(ErrorConstants.YT65_errorCode);
			}
			
			if (!user.getMbrIdOid().equals(mbr.getAsString(PARAM_KEY_OP_MBR_ID_OID)) && KSPConstants.OST_VERSION_2.equals(mbr.getAsString(PARAM_KEY_MBR_OST_VERSION))
					&& !AccessControlUtil.controlMsgFunction(msgPurpose)
					&& !senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)
					&& (!msgCode.equals(KSPConstants.EGK) && !msgCode.equals(KSPConstants.REPORTS) && !msgCode.equals(KSPConstants.MEVITAS))) {
				throw new KSPException(ErrorConstants.YT64_errorCode);
			}
			
			String userCodeOid  = user.getObjid();
			String forMbrIdOid  = memberSp.getAsString(PARAM_KEY_MBR_OID);
			String msgFuncOid   = msgFunc.getObjid();

			// Kullanıcının yetkisi MBR_USER_AUTH listesinde 'GR' statüsünde olmamalıdır.
			if (AccessControlUtil.isEnterAuthExists(userCodeOid, forMbrIdOid, msgFuncOid, AccessControlConstants.OP_ENTER))
				throw new KSPException(ErrorConstants.MY40_errorCode, ERROR_DESC_MY40);

			if (!spin.getAsString(PARAM_KEY_SENDER_TYPE).equals(KSPConstants.MKK_KULLANICISI) && !user.getMbrIdOid().equals(senderUser.getMbrIdOid()))
				throw new KSPException(ErrorConstants.MY39_errorCode, "");

			if (!KSPConstants.MKK_KULLANICISI.equals(user.getMbrUserType().getUserMbrType())) {
				if (memberSp.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals("AK")) {
					Query<?> ihQuery = session.createQuery("select m from MsgMbrMatrix m where m.msgFunction.objid=:msgFunctionOid and m.userType in ('5','6') ");
					ihQuery.setParameter(QUERY_PARAM_MSG_FUNCTION_OID, msgFuncOid);
					if (ihQuery.list().isEmpty())
						throw new KSPException(ErrorConstants.YT43_errorCode, "Yetki verilecek kullanıcının tipi ile yetki alınacak üyeninin türü uyumlu olmalıdır.");
				}

				if (memberSp.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals("IH")) {
					Query<?> ihQuery = session.createQuery("select m from MsgMbrMatrix m where m.msgFunction.objid=:msgFunctionOid and m.userType in ('7','8') ");
					ihQuery.setParameter(QUERY_PARAM_MSG_FUNCTION_OID, msgFuncOid);
					if (ihQuery.list().isEmpty())
						throw new KSPException(ErrorConstants.YT43_errorCode, "Yetki verilecek kullanıcının tipi ile yetki alınacak üyeninin türü uyumlu olmalıdır.");
				}
			}

			MbrUserAuthEntries userAuthEntry = new MbrUserAuthEntries();
			userAuthEntry.setMbrUserCodeOid(userCodeOid);
			userAuthEntry.setAuthMbrIdOid(forMbrIdOid);
			userAuthEntry.setMsgFunctionOid(msgFunc);
			userAuthEntry.setEntMbrUserCode(senderUser);
			userAuthEntry.setEntranceDate(new MKKDateTime(true).toDateString());
			if (!StringUtils.isEmpty(endDateAuth))
				userAuthEntry.setEndUserAuthDate(endDateAuth);
			
			userAuthEntry.setOpStat(AccessControlConstants.STATUS_ENTER);
			userAuthEntry.setOpType(AccessControlConstants.OP_ENTER);
			userAuthEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(userAuthEntry);
			session.flush();

			if (msgCode.equals(KSPConstants.REPORTS)) {

				MsgFunction msgFuncReport = AccessControlUtil.getDefinedMsgFuncType(KSPConstants.REPORTS, KSPConstants.PURPOSE_REPORT_GENERATE);

				// Kullanıcının MBR_USER_AUTH listesinde
				// MKK_COMMON_REPORT_GENERATE_PURPOSE mesaj fonksiyonu için
				// yetkisinin olup olmadığı kontrol edilir.
				SP pv = new SP();
				pv.put(PARAM_KEY_USER_CODE, user.getMbrUsercode());
				pv.put(PARAM_KEY_MBR_ID, mbrId);
				pv.put(PARAM_KEY_MSG_TYPE, KSPConstants.REPORTS);
				pv.put(PARAM_KEY_MSG_FUNCTION, KSPConstants.PURPOSE_REPORT_GENERATE);
				pv.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_PRIVALAGE_AT_MEMBER);
				pv = ServiceExecuter.execute(pv);

				// Kullanıcının yetkisi MBR_USER_AUTH listesinde MKK_COMMON_REPORT_GENERATE_PURPOSE mesaj fonksiyonu için 'GR' statüsünde kaydı olmamalıdır.
				boolean hasAuth = AccessControlUtil.isEnterAuthExists(userCodeOid, forMbrIdOid, msgFuncReport.getObjid(), AccessControlConstants.OP_ENTER);
				if (!pv.get("HAS_AUTH").toBoolean() && !hasAuth) {
					MbrUserAuthEntries userAuthEntryReport = new MbrUserAuthEntries();
					userAuthEntryReport.setMbrUserCodeOid(userCodeOid);
					userAuthEntryReport.setAuthMbrIdOid(forMbrIdOid);
					userAuthEntryReport.setMsgFunctionOid(msgFuncReport);
					userAuthEntryReport.setEntMbrUserCode(senderUser);
					userAuthEntryReport.setEntranceDate(new MKKDateTime(true).toDateString());
					userAuthEntryReport.setOpStat(AccessControlConstants.STATUS_ENTER);
					userAuthEntryReport.setOpType(AccessControlConstants.OP_ENTER);
					userAuthEntryReport.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(userAuthEntryReport);
					session.flush();
				}
				
				MsgFunction msgFuncReportRP255 = AccessControlUtil.getDefinedMsgFuncType(KSPConstants.REPORTS, KSPConstants.PURPOSE_RP255);

				// Kullanıcının MBR_USER_AUTH listesinde PURPOSE_RP255 mesaj fonksiyonu için yetkisinin olup olmadığı kontrol edilir.
				SP pvRP255 = new SP();
				pvRP255.put(PARAM_KEY_USER_CODE, user.getMbrUsercode());
				pvRP255.put(PARAM_KEY_MBR_ID, mbrId);
				pvRP255.put(PARAM_KEY_MSG_TYPE, KSPConstants.REPORTS);
				pvRP255.put(PARAM_KEY_MSG_FUNCTION, KSPConstants.PURPOSE_RP255);
				pvRP255.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_PRIVALAGE_AT_MEMBER);
				pvRP255 = ServiceExecuter.execute(pvRP255);

				// Kullanıcının yetkisi MBR_USER_AUTH listesinde PURPOSE_RP255 mesaj fonksiyonu için 'GR' statüsünde kaydı olmamalıdır.
				hasAuth = AccessControlUtil.isEnterAuthExists(userCodeOid, forMbrIdOid, msgFuncReportRP255.getObjid(), AccessControlConstants.OP_ENTER);
				
				if (!pvRP255.get("HAS_AUTH").toBoolean() && !hasAuth) {
					MbrUserAuthEntries userAuthEntryReport = new MbrUserAuthEntries();
					userAuthEntryReport.setMbrUserCodeOid(userCodeOid);
					userAuthEntryReport.setAuthMbrIdOid(forMbrIdOid);
					userAuthEntryReport.setMsgFunctionOid(msgFuncReportRP255);
					userAuthEntryReport.setEntMbrUserCode(senderUser);
					userAuthEntryReport.setEntranceDate(new MKKDateTime(true).toDateString());
					userAuthEntryReport.setOpStat(AccessControlConstants.STATUS_ENTER);
					userAuthEntryReport.setOpType(AccessControlConstants.OP_ENTER);
					userAuthEntryReport.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(userAuthEntryReport);
					session.flush();
				}
			}

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception ex) {
			KSPException e = new KSPException(ex);
			AccessControlUtil.call_NOTIFICATION(spin, e.getCode(), e.getMessage());
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	private boolean checkDeptAuthorityExists(String msgFunction) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryDeptAuthority = new StringBuilder();
		    queryDeptAuthority.append("SELECT MF.MSG_FUNCTION");
			queryDeptAuthority.append("  FROM MKK_MENU_PAGES MP, MKK_MENU_PAGE_FUNCS MPF, MSG_FUNCTIONS MFP, MSG_FUNCTIONS MF, MSG_TYPES MT");
			queryDeptAuthority.append(" WHERE MP.MSG_PURPOSE = MFP.MSG_FUNCTION");
			queryDeptAuthority.append("   AND MP.OBJID = MPF.MKK_MENU_PAGE_OID");
			queryDeptAuthority.append("   AND MPF.MSG_PURPOSE = MF.MSG_FUNCTION");
			queryDeptAuthority.append("   AND MF.MSG_TYPE_OID = MT.OBJID");
			queryDeptAuthority.append("   AND MT.MSG_TYPE = MPF.MSG_TYPE");
			queryDeptAuthority.append("   AND MP.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("   AND MPF.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("   AND MFP.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("   AND MF.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("   AND MT.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("   AND MF.MSG_FUNCTION = :msgFunction");
			
			queryDeptAuthority.append(" UNION ALL ");
			
			queryDeptAuthority.append("SELECT MF.MSG_FUNCTION");
			queryDeptAuthority.append("  FROM MSG_FUNCTIONS MF, MSG_TYPES MT ");
			queryDeptAuthority.append(" WHERE MT.OBJID = MF.MSG_TYPE_OID");
			queryDeptAuthority.append("   AND MT.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("   AND MF.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("   AND MT.msg_type ='XB'");
			queryDeptAuthority.append("   AND MF.MSG_FUNCTION = :msgFunction");
			
			queryDeptAuthority.append(" UNION ALL");
			
			queryDeptAuthority.append(" SELECT MF.MSG_FUNCTION");
			queryDeptAuthority.append("   FROM CSV_MSG_FUNCTIONS CMF, MSG_FUNCTIONS MF, MSG_TYPES MT");
			queryDeptAuthority.append("  WHERE CMF.MSG_FUNCTION_OID = MF.OBJID");
			queryDeptAuthority.append("    AND MT.OBJID = MF.MSG_TYPE_OID");
			queryDeptAuthority.append("    AND CMF.RECORD_STATUS = 'A' ");
			queryDeptAuthority.append("    AND MF.RECORD_STATUS = 'A' ");
			queryDeptAuthority.append("    AND MT.RECORD_STATUS = 'A' ");
			queryDeptAuthority.append("    AND MF.MSG_FUNCTION = :msgFunction ");

			Query<Object[]> queryList = session.createSQLQuery(queryDeptAuthority.toString());
			queryList.setParameter("msgFunction", msgFunction);

			return !queryList.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	@SuppressWarnings("unchecked")
	private boolean checkDeptAuthorityNotExists(String msgPurpose, String mbrUsercode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryDeptAuthority = new StringBuilder();
            queryDeptAuthority.append(" SELECT MF.MSG_FUNCTION ");
			queryDeptAuthority.append("   FROM MKK_MENU_PAGES MP, MKK_MENU_PAGE_FUNCS MPF,  MSG_FUNCTIONS MFP, MSG_FUNCTIONS MF, MSG_TYPES MT, MBR_USERS MU, DEPT_MSG_AUTH DMA");
			queryDeptAuthority.append("  WHERE MP.MSG_PURPOSE = MFP.MSG_FUNCTION");
			queryDeptAuthority.append("    AND MP.OBJID = MPF.MKK_MENU_PAGE_OID");
			queryDeptAuthority.append("    AND MPF.MSG_PURPOSE = MF.MSG_FUNCTION");
			queryDeptAuthority.append("    AND MF.MSG_TYPE_OID = MT.OBJID");
			queryDeptAuthority.append("    AND MT.MSG_TYPE = MPF.MSG_TYPE");
			queryDeptAuthority.append("    AND DMA.DEPARTMENT_OID = MU.DEPARTMENT_OID");
			queryDeptAuthority.append("    AND DMA.MSG_FUNCTION_OID = MFP.OBJID");
			queryDeptAuthority.append("    AND MP.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("    AND MPF.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("    AND MFP.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("    AND MF.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("    AND MT.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("    AND MU.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("    AND DMA.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("    AND MF.MSG_FUNCTION = :msgFunction");
			queryDeptAuthority.append("    AND MU.MBR_USERCODE = :mbrUsercode");
			
			queryDeptAuthority.append(" UNION ALL  ");
			
			queryDeptAuthority.append(" SELECT MF.MSG_FUNCTION");
			queryDeptAuthority.append("   FROM DEPT_MSG_AUTH DMA , MSG_FUNCTIONS MF, MBR_USERS MU");
			queryDeptAuthority.append("  WHERE DMA.MSG_FUNCTION_OID = MF.OBJID");
			queryDeptAuthority.append("    AND MU.DEPARTMENT_OID = dma.DEPARTMENT_OID");
			queryDeptAuthority.append("    AND MU.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("    AND MF.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("    AND DMA.RECORD_STATUS = 'A'");
			queryDeptAuthority.append("    AND MU.MBR_USERCODE = :mbrUsercode");
			queryDeptAuthority.append("    AND MF.MSG_FUNCTION = :msgFunction");

			Query<Object[]> querylistDeptAuthority = session.createSQLQuery(queryDeptAuthority.toString());
			querylistDeptAuthority.setParameter("msgFunction", msgPurpose);
			querylistDeptAuthority.setParameter("mbrUsercode",mbrUsercode);

			return querylistDeptAuthority.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_REVOKE_PRIVILAGE <br>
	 * <b>Amac: </b>Kullanıcılardan mesaj işlevi ve üye bazında yetkinin geri alınmasını sağlar.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_REVOKE_PRIVILAGE)
	public SP revokePrivilage(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String userCode         = spin.getAsString(PARAM_KEY_KULLANICIADI);
			String mbrId            = spin.getAsString(PARAM_KEY_UYEKODU);
			String msgCode          = spin.getAsString(PARAM_KEY_MESAJKODU);
			String msgPurpose       = spin.getAsString(PARAM_KEY_ISLEVKODU);
			String sender           = spin.getAsString(PARAM_KEY_SENDER);
			String mbrUserAuthObjid = spin.getAsString(PARAM_KEY_OBJID);
			String endDateAuth      = spin.getAsString(PARAM_KEY_YETKIBITISTARIHI);

			String forMbrIdOid = AccessControlUtil.getMemberOid(mbrId);

			MbrUser user = AccessControlUtil.getMemberUser(userCode);
			if (user == null)
				throw new KSPException(ErrorConstants.MY12_errorCode, ERROR_DESC_MY12);
			
			MbrUser senderUser = AccessControlUtil.getMemberUser(sender);
			if (senderUser == null)
				throw new KSPException(ErrorConstants.U120_errorCode, ERROR_DESC_U120);
			
			MsgFunction msgFunc = AccessControlUtil.getDefinedMsgFuncType(msgCode, msgPurpose);
			String msgFuncOid = msgFunc.getObjid();

			if (!AccessControlUtil.isUserHasEnoughPriForAuth(userCode, forMbrIdOid, msgCode, msgPurpose))
				throw new KSPException(ErrorConstants.MY29_errorCode, "kullanıcı kodu,üye kodu,mesaj kodu,mesa işlevi bazında kayıt olmalıdır");

			// Kullanıcının yetkisi MBR_USER_AUTH listesinde 'GR' statüsünde olmamalıdır.
			if (AccessControlUtil.isEnterAuthExists(user.getObjid(), forMbrIdOid, msgFuncOid, AccessControlConstants.OP_CANCEL))
				throw new KSPException(ErrorConstants.MY40_errorCode, ERROR_DESC_MY40);
			
			if (senderUser.getMbrUserType() != null && senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)) {
				MbrUserAuthEntries userAuthEntry = new MbrUserAuthEntries();
				userAuthEntry.setMbrUserCodeOid(user.getObjid());
				userAuthEntry.setAuthMbrIdOid(forMbrIdOid);
				userAuthEntry.setMsgFunctionOid(msgFunc);
				userAuthEntry.setEntMbrUserCode(senderUser);
				userAuthEntry.setEntranceDate(new MKKDateTime(true).toDateString());
				if (!StringUtils.isEmpty(endDateAuth))
					userAuthEntry.setEndUserAuthDate(endDateAuth);
				
				userAuthEntry.setGrantEntryOid(mbrUserAuthObjid);
				userAuthEntry.setOpStat(AccessControlConstants.STATUS_ENTER);
				userAuthEntry.setOpType(AccessControlConstants.OP_CANCEL);
				userAuthEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(userAuthEntry);
				session.flush();

				AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
			else {
				String defaultMsgFuncs = AccessControlConstants.PURPOSE_CHANGE_PASSWORD + "," + AccessControlConstants.PURPOSE_MKK_COMMON_REPORT_GENERATE_PURPOSE + "," +
						AccessControlConstants.PURPOSE_RP255 + "," + AccessControlConstants.PURPOSE_REVOKE_PRIVILAGE + "," + AccessControlConstants.PURPOSE_GRANT_PRIVILAGE;

				if (!Arrays.asList(CacheUtil.getGeneralParamByKeyCode("YT14_SPECIAL_MSG_FUNCTIONS", defaultMsgFuncs).getKeyValue().split(",")).contains(msgPurpose)) {
					MbrUserAuthEntries userAuthEntry = new MbrUserAuthEntries();
					userAuthEntry.setMbrUserCodeOid(user.getObjid());
					userAuthEntry.setAuthMbrIdOid(forMbrIdOid);
					userAuthEntry.setMsgFunctionOid(msgFunc);
					userAuthEntry.setEntMbrUserCode(senderUser);
					userAuthEntry.setEntranceDate(new MKKDateTime(true).toDateString());
					if (!StringUtils.isEmpty(endDateAuth))
						userAuthEntry.setEndUserAuthDate(endDateAuth);
					
					userAuthEntry.setGrantEntryOid(mbrUserAuthObjid);
					userAuthEntry.setOpStat(AccessControlConstants.STATUS_ENTER);
					userAuthEntry.setOpType(AccessControlConstants.OP_CANCEL);
					userAuthEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(userAuthEntry);
					session.flush();

					AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				}
				else
					throw new KSPException(ErrorConstants.MY41_errorCode);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_ASSIGN_ROLE <br>
	 * <b>Amac: </b>Kullanıcılara daha önceden belirlenen rolleri (rolün sahip olduğu mesaj yetkilerini) atar.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_ASSIGN_ROLE)
	public SP assignRole(SP spin) throws KSPException {
		boolean isDefinedBefore = false;
		try {
			String userCode        = spin.getAsString(PARAM_KEY_KULLANICIADI);
			String sdrUserCode     = spin.getAsString(PARAM_KEY_SENDER);
			String baglananMbrId   = spin.getAsString(PARAM_KEY_BAGLANAN_UYE_KODU);
			String rolVerilenMbrId = spin.getAsString(PARAM_KEY_ROL_VERILEN_UYE_KODU);
			String endDateAuth     = spin.getAsString(PARAM_KEY_YETKIBITISTARIHI);

			Session session = HibernateUtil.getSession();

			SP baglananMemberSp = new SP();
			baglananMemberSp.put(PARAM_KEY_MEMBER_ID, baglananMbrId);
			baglananMemberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			baglananMemberSp = ServiceExecuter.execute(baglananMemberSp);

			MbrUser user = AccessControlUtil.getMemberUser(userCode);
			if (null == user)
				throw new KSPException(ErrorConstants.MY12_errorCode, ERROR_DESC_MY12);

			MbrUser sdrUser = AccessControlUtil.getMemberUser(sdrUserCode);
			if (sdrUser == null)
				throw new KSPException(ErrorConstants.U120_errorCode, ERROR_DESC_U120);
			
			if (!baglananMemberSp.existsKey(PARAM_KEY_MBR_OID))
				throw new KSPException(ErrorConstants.U001_errorCode, ERROR_DESC_U001, new String[] { baglananMbrId });

			if (!StringUtils.isEmpty(endDateAuth) && MKKDateTimeUtil.isBeforeDate(new MKKDateTime(endDateAuth), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.YT019_errorCode, "Yetki Bitiş Tarihi güncel tarihten küçük olmamalıdır.");

			SP rolVerilenMemberSp = new SP();
			rolVerilenMemberSp.put(PARAM_KEY_MEMBER_ID, rolVerilenMbrId);
			rolVerilenMemberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			rolVerilenMemberSp = ServiceExecuter.execute(rolVerilenMemberSp);

			if (!rolVerilenMemberSp.existsKey(PARAM_KEY_MBR_OID))
				throw new KSPException(ErrorConstants.U001_errorCode, ERROR_DESC_U001, new String[] { rolVerilenMbrId });

			String msgFunction = spin.getAsString(PARAM_KEY_MSG_FUNCTION);
			String msgType = spin.getAsString(PARAM_KEY_MSG_TYPE);
			String userType = spin.getAsString(PARAM_KEY_USER_TYPE);

			Member rolVerilenMember = session.get(Member.class, rolVerilenMemberSp.getAsString(PARAM_KEY_MBR_OID));

			MsgMbrMatrix msgMbrMatrix = getUserTypeMsgFunction(msgFunction, userType, msgType);
			if (msgMbrMatrix == null)
				throw new KSPException(ErrorConstants.TM113_errorCode, "");

			isDefinedBefore = AccessControlUtil.isUserHasEnoughPriForAuth(
					userCode,
					rolVerilenMemberSp.getAsString(PARAM_KEY_MBR_OID),
					msgType,
					msgFunction);
			
			if (isDefinedBefore)
				throw new KSPException(ErrorConstants.MY24_errorCode, ERROR_DESC_MY24);

			MsgFunction msgFunc = AccessControlUtil.getDefinedMsgFuncType(msgType, msgFunction);

			if (sdrUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)
					&& rolVerilenMember.getMbrId().equals(KSPConstants.MKK_CODE)
					&& !user.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI))
				throw new KSPException(ErrorConstants.YT48_errorCode);

			// Kullanıcının yetkisi MBR_USER_AUTH listesinde 'GR' statüsünde olmamalıdır.
			if (AccessControlUtil.isEnterAuthExists(user.getObjid(), rolVerilenMemberSp.getAsString(PARAM_KEY_MBR_OID), msgFunc.getObjid(), AccessControlConstants.OP_ENTER))
				throw new KSPException(ErrorConstants.MY40_errorCode, ERROR_DESC_MY40);

			MbrUserAuthEntries userAuthEntry = new MbrUserAuthEntries();
			userAuthEntry.setMbrUserCodeOid(user.getObjid());
			userAuthEntry.setAuthMbrIdOid(rolVerilenMemberSp.getAsString(PARAM_KEY_MBR_OID));
			userAuthEntry.setMsgFunctionOid(msgFunc);
			userAuthEntry.setEntMbrUserCode(sdrUser);
			userAuthEntry.setEntranceDate(new MKKDateTime(true).toDateString());
			if (!StringUtils.isEmpty(endDateAuth))
				userAuthEntry.setEndUserAuthDate(endDateAuth);
			
			userAuthEntry.setOpStat(AccessControlConstants.STATUS_ENTER);
			userAuthEntry.setOpType(AccessControlConstants.OP_ENTER);
			userAuthEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(userAuthEntry);
			session.flush();
			
			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception ex) {
			KSPException e = new KSPException(ex);
			AccessControlUtil.call_NOTIFICATION(spin, e.getCode(), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	/**
	 * 
	 * @param 	userCode
	 * @param 	msgType
	 * @param 	msgFnc
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static boolean isPrivSuitableForDepartment(String userCode, String msgType, String msgFnc) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select dmfd                                                                 ");
			queryBuilder.append("     from MbrUser  mu, DepartmentsMsgFuncDesc dmfd                             ");
			queryBuilder.append("    where dmfd.msgFunction.msgType.msgType =:msgType                           ");
			queryBuilder.append("      and dmfd.msgFunction.msgFunction =:msgFunction                           ");
			queryBuilder.append("      and dmfd.msgFunction.recordStatus = 'A'                                  ");
			queryBuilder.append("      and dmfd.department.objid = mu.departmentInfo.objid                      ");
			queryBuilder.append("      and dmfd.msgFunction not in (select mf                                   ");
			queryBuilder.append("                                     from MsgFunction mf                       ");
			queryBuilder.append("                                    where mf.msgFunction like :msgFunctionPage ");
			queryBuilder.append("                                      and mf.msgType.msgType = :msgTypePG      ");
			queryBuilder.append("                                  )                                            ");
			queryBuilder.append("     and mu.mbrUsercode = :mbrUsercode                                         ");
			
			Query<DepartmentsMsgFuncDesc> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_USERCODE, userCode);
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgType);
			query.setParameter(QUERY_PARAM_MSG_FUNCTION, msgFnc);
			query.setParameter(QUERY_PARAM_MSG_FUNCTION_PAGE, AccessControlConstants.PG_PREFIX + "%");
			query.setParameter(QUERY_PARAM_MSG_TYPE_PG, KSPConstants.PAGE);

			if (!query.list().isEmpty()) {
				return true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
	
	/**
	 * Verilen mesaj tipine,mesaj işlevi ve kullanıcı tipine göre MSG_USERTYPE_AUTH tablosundan ilgili kayıtları getirir.
	 * 
	 * @param 	msgFunction
	 * @param 	userType
	 * @param 	msgType
	 * @return 	MsgMbrMatrix
	 */
	@SuppressWarnings("unchecked")
	private static MsgMbrMatrix getUserTypeMsgFunction(String msgFunction, String userType, String msgType) throws KSPException {
		MsgMbrMatrix msgMbrMatrix = null;

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select matrix                                       ");
			queryBuilder.append("  from MsgMbrMatrix as matrix                        ");
			queryBuilder.append(" where matrix.msgFunction.msgFunction =:msgFunction  ");
			queryBuilder.append("   and matrix.userType =:userType                    ");
			queryBuilder.append("   and matrix.msgFunction.msgType.msgType = :msgType ");
			
			Query<MsgMbrMatrix> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_FUNCTION, msgFunction);
			query.setParameter(QUERY_PARAM_USER_TYPE, userType);
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgType);
			
			List<MsgMbrMatrix> msgMbrMatrixList = query.list();
			if (!msgMbrMatrixList.isEmpty())
				msgMbrMatrix = msgMbrMatrixList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return msgMbrMatrix;
	}
}