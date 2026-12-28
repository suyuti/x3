package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAGLI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BILDIRIM_GIDECEK_MI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTERUSERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEVKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KULLANICIADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OST_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYEKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YETKIBITISTARIHI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FOR_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_USER_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuth;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuthEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.menu.orm.MkkMenuPage;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author msurav
 * 
 */
@Component(name = MksComponent.AccessControl)
public class YT15 {

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_APPROVE_GRANT_OR_REVOKE_PRIVILAGE <br>
	 * <b>Amac: </b>Kullanıcılara mesaj işlevi ve üye bazında yetki verilmesini sağlar.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_APPROVE_GRANT_OR_REVOKE_PRIVILAGE)
	public SP approve(SP spin) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			
			String userCode          = spin.getAsString(PARAM_KEY_KULLANICIADI);
			String mbrId             = spin.getAsString(PARAM_KEY_UYEKODU);
			String msgCode           = spin.getAsString(PARAM_KEY_MESAJKODU);
			String msgPurpose        = spin.getAsString(PARAM_KEY_ISLEVKODU);
			String opType            = spin.getAsString(PARAM_KEY_OP_TYPE);
			String endDateAuth       = spin.getAsString(PARAM_KEY_YETKIBITISTARIHI);
			String bildirimGidecekMi = spin.getAsString(PARAM_KEY_BILDIRIM_GIDECEK_MI);

			MbrUser user = AccessControlUtil.getMemberUser(userCode);
			if (user == null)
				throw new KSPException(ErrorConstants.MY12_errorCode, "Kullanıcı kodu sistemde tanımlı olmalıdır");

			MbrUser senderUser = AccessControlUtil.getMemberUser(spin.getAsString(PARAM_KEY_SENDER));
			if (senderUser == null)
				throw new KSPException(ErrorConstants.U120_errorCode, "Gönderen kullanıcı sistemde tanımlı olmalıdır.");

			if ((CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_AYNI_KULLANICI_YETKI_FLAG, KSPConstants.HAYIR).equals(KSPConstants.EVET))
			        && (senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)
			                && StringUtils.equals(spin.getAsString(PARAM_KEY_SENDER), spin.getAsString(PARAM_KEY_ENTERUSERCODE)))) {
				throw new KSPException(ErrorConstants.YT106_errorCode, "Onay yapan kullanıcı MKK kullanıcısı ise, yetki girişi yapan kullanıcı ile yetki onayı yapan kullanıcı aynı olmamalıdır.");
			}
			
			SP memberSp = new SP();
			memberSp.put(PARAM_KEY_MEMBER_ID, mbrId);
			memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSp = ServiceExecuter.execute(memberSp);
			
			String sdrUserCodeOid = senderUser.getObjid();
			MsgFunction msgFunc   = AccessControlUtil.getDefinedMsgFuncType(msgCode, msgPurpose);
			String msgFuncOid     = msgFunc.getObjid();
			String forMbrIdOid    = memberSp.getAsString(PARAM_KEY_MBR_OID);

			if ((msgCode.equals(KSPConstants.ELUS) && memberSp.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.MBR_CLASS_EKK)
					&& !memberSp.getAsString(PARAM_KEY_MBR_STATUS_CODE).equals(KSPConstants.MEMBER_STATUS_ACTIVE))
					&& (msgPurpose.equals("ELUS_US16_NEW") || msgPurpose.equals("ELUS_US18_CANCEL") || msgPurpose.equals("ELUS_US18_CONFIRM")
							|| msgPurpose.equals("ELUS_NEW_EXPORT")
							|| msgPurpose.equals("ELUS_CANCEL_NEW_EXPORT") || msgPurpose.equals("ELUS_CONFIRM_NEW_EXPORT")))
				throw new KSPException(ErrorConstants.YT85_errorCode, "Yetki alınmak istenen üyenin statüsü 'Aktif' olmalıdır.");

			if (senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)
					&& memberSp.getAsString(PARAM_KEY_MBR_ID).equals(KSPConstants.MKK_CODE)
					&& !user.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI))
				throw new KSPException(ErrorConstants.YT48_errorCode);

			Query<MbrUserAuthEntries> query = session.createQuery("select auth from MbrUserAuthEntries as auth where auth.objid =:objid and auth.opStat =:opStat");
			query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OBJID));
			query.setParameter(QUERY_PARAM_OP_STAT, AccessControlConstants.STATUS_ENTER);

			List<MbrUserAuthEntries> list = query.list();
			MbrUserAuthEntries userAuthEntry;
			if (!list.isEmpty()) {
				userAuthEntry =  list.get(0);
				
				SP mbr = new SP();
				mbr.put(PARAM_KEY_OID, user.getMbrIdOid());
				mbr.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				mbr = ServiceExecuter.execute(mbr);
				
				if (!user.getMbrIdOid().equals(mbr.getAsString(PARAM_KEY_OP_MBR_ID_OID))
						&& KSPConstants.OST_VERSION_1.equals(mbr.getAsString(PARAM_KEY_MBR_OST_VERSION)) && !opType.equals(AccessControlConstants.OP_CANCEL)
						&& !AccessControlUtil.controlMsgFunction(msgPurpose)
						&& !senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI) && !msgCode.equals(KSPConstants.EGK)) {
					throw new KSPException(ErrorConstants.YT65_errorCode);
				}
				
				if (!user.getMbrIdOid().equals(mbr.getAsString(PARAM_KEY_OP_MBR_ID_OID))
						&& KSPConstants.OST_VERSION_2.equals(mbr.getAsString(PARAM_KEY_MBR_OST_VERSION)) && !opType.equals(AccessControlConstants.OP_CANCEL)
						&& !AccessControlUtil.controlMsgFunction(msgPurpose)
						&& !senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)
						&& (!msgCode.equals(KSPConstants.EGK) && !msgCode.equals(KSPConstants.REPORTS) && !msgCode.equals(KSPConstants.MEVITAS))) {
					throw new KSPException(ErrorConstants.YT64_errorCode);
				}
				
				// Yetki kaydı kilitlenir
				EntityUtil.lockObjectWithNoWaitByServiceCall(userAuthEntry);
				
				userAuthEntry.setOpStat(AccessControlConstants.STATUS_APPROVE);
				userAuthEntry.setApprovalDate(new MKKDateTime(true).toDateString());
				userAuthEntry.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
				userAuthEntry.setAppMbrUserCodeOid(sdrUserCodeOid);
				
				session.saveOrUpdate(userAuthEntry);
				session.flush();
			}
			else
				throw new KSPException(ErrorConstants.M080_errorCode, AccessControlConstants.EMRIN_DURUMU_BASKA_BIR_KULLANICI_TARAFINDAN_DEGISTIRILDI);

			if (!StringUtils.isEmpty(endDateAuth) && (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(endDateAuth), new MKKDateTime(true))))
				throw new KSPException(ErrorConstants.YT019_errorCode, "Yetki Bitiş Tarihi güncel tarihten küçük olmamalıdır.");

			// Bu bir yetki giriş onay işlemi ise MBR_USER_AUTH tablosuna yeni bir kayıt atılır
			if (opType.equals(AccessControlConstants.OP_ENTER)) {
				AccessControlUtil.checkYT99(msgPurpose, memberSp.getAsString(PARAM_KEY_MBR_ID), memberSp.getAsString(PARAM_KEY_MBR_OID), user);

				MbrUserAuth userAuth = new MbrUserAuth();
				userAuth.setMbrUser(user);
				userAuth.setMemberIdOid(forMbrIdOid);
				userAuth.setMsgFunction(msgFunc);
				if (!StringUtils.isEmpty(endDateAuth))
					userAuth.setEndUserAuthDate(endDateAuth);
			
				userAuth.setAuthDate(new MKKDateTime(true).toDateString());
				userAuth.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(userAuth);
				session.flush();

				userAuthEntry.setGrantEntryOid(userAuth.getObjid());

				session.update(userAuthEntry);
				session.flush();

				grantMenuPagePrivilege(userAuth, userAuthEntry);

				// mernis sorgu yetkisi verilmis ise
				if (null != msgFunc.getMernisQueryAllowed() && msgFunc.getMernisQueryAllowed().equals(AccessControlConstants.YES_FLAG)
						&& !msgPurpose.equals(KSPConstants.PURPOSE_MALIYE_USER_AUTH) && !msgPurpose.equals(KSPConstants.PURPOSE_MERNIS_USER_AUTH)) {
					grantMernisMaliyePrivilege( user, forMbrIdOid, KSPConstants.PURPOSE_MERNIS_USER_AUTH);
				}

				// maliye sorgu yetkisi verilmis ise
				if (null != msgFunc.getMaliyeQueryAllowed() && msgFunc.getMaliyeQueryAllowed().equals(AccessControlConstants.YES_FLAG)
						&& !msgPurpose.equals(KSPConstants.PURPOSE_MALIYE_USER_AUTH) && !msgPurpose.equals(KSPConstants.PURPOSE_MERNIS_USER_AUTH)) {
					grantMernisMaliyePrivilege(user, forMbrIdOid, KSPConstants.PURPOSE_MALIYE_USER_AUTH);
				}
			}
			
			// Bu bir yetki iptal onay işlemi ise MBR_USER_AUTH tablosundakikayıt bulunarak silinir
			if (opType.equals(AccessControlConstants.OP_CANCEL)) {
				MbrUserAuth auth;
				Query<MbrUserAuth> authQuery = session.createQuery("select auth from MbrUserAuth as auth where auth.mbrUser.mbrUsercode =:mbrUsercode and auth.memberIdOid =:memberIdOid and auth.msgFunction.objid =:msgFuncOid");
				authQuery.setParameter("mbrUsercode", userCode);
				authQuery.setParameter("memberIdOid", forMbrIdOid);
				authQuery.setParameter("msgFuncOid", msgFuncOid);

				List<MbrUserAuth> authList = authQuery.list();
				if (!authList.isEmpty()) {
					auth = authList.get(0);
					
					// Yetki kaydı kilitlenir
					EntityUtil.lockObjectWithNoWaitByServiceCall(auth);
					
					auth.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(auth);
					session.flush();

					if (null != msgFunc.getMernisQueryAllowed() && msgFunc.getMernisQueryAllowed().equals(AccessControlConstants.YES_FLAG)
					        && !msgPurpose.equals(KSPConstants.PURPOSE_MALIYE_USER_AUTH) && !msgPurpose.equals(KSPConstants.PURPOSE_MERNIS_USER_AUTH)) {
						revokeMernisMaliyePrivilege(spin, user, forMbrIdOid, mbrId, KSPConstants.PURPOSE_MERNIS_USER_AUTH);
					}
					
					// maliye sorgu yetkisi verilmis ise
					if (null != msgFunc.getMaliyeQueryAllowed() && msgFunc.getMaliyeQueryAllowed().equals(AccessControlConstants.YES_FLAG)
					        && !msgPurpose.equals(KSPConstants.PURPOSE_MALIYE_USER_AUTH) && !msgPurpose.equals(KSPConstants.PURPOSE_MERNIS_USER_AUTH)) {
						revokeMernisMaliyePrivilege(spin, user, forMbrIdOid, mbrId, KSPConstants.PURPOSE_MALIYE_USER_AUTH);
					}
				}
			}
			if (bildirimGidecekMi.equals("1") && !opType.equals(AccessControlConstants.OP_CANCEL) && KSPConstants.MKK_CODE.equals(spin.getAsString(PARAM_KEY_BAGLI_UYE))
					&& !(new MemberModel().findByMbrId(KSPConstants.MKK_CODE).getObjid().equals(user.getMbrIdOid()))
					&& !KSPConstants.MKK_CODE.equals(spin.getAsString(PARAM_KEY_UYEKODU))) {
				spin.put("APPROVAL_DATE", new MKKDateTime(true).toDateString());
				spin.put("AUTH_MBR_ID", mbrId);
				spin.put("AUTH_MBR_TITLE", new MemberModel().findByMbrId(mbrId).getTitle());
				spin.put("AUTH_MBR_USER", userCode);

				MsgFunction msgFunction = new MsgFunctionModel().findByMsgFunction("APPROVE_GRANT_PRIVILEGE_MAIL");
				spin.put("MSG_FUNCTION_OID", msgFunction.getObjid());
				spin.put("SENDER_MSG_FUNCTION", "APPROVE_GRANT_PRIVILEGE_MAIL");

				AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
		}
		catch (Exception e) {
			AccessControlUtil.call_NOTIFICATION(spin, new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	private void grantMernisMaliyePrivilege(MbrUser user, String forMbrIdOid, String msgFunctionStr) throws KSPException,DaoException {
		// yetki tanimli mi
		if (!AccessControlUtil.isUserHasEnoughPriForAuth(user.getMbrUsercode(), forMbrIdOid, KSPConstants.HESAP, msgFunctionStr)) {
			// onayda kayit var mi
			MsgFunction msgFnc = AccessControlUtil.getDefinedMsgFuncType(KSPConstants.HESAP, msgFunctionStr);
			String mrnFuncOid = msgFnc.getObjid();
			
			if (!AccessControlUtil.isEnterAuthExists(user.getObjid(), forMbrIdOid, mrnFuncOid, AccessControlConstants.OP_ENTER)) {
				MbrUserAuth userAuth = new MbrUserAuth();
				userAuth.setAuthDate(new MKKDateTime(true).toDateString());
				userAuth.setMbrUser(user);
				userAuth.setMemberIdOid(forMbrIdOid);
				userAuth.setMsgFunction(msgFnc);
			
				Session session = HibernateUtil.getSession();
				session.save(userAuth);
				session.flush();

				// Log kaydinin giris ve onay islemlerini BATCHUSER yapacak (Bknz:MKS2-5191)
				MbrUser batchUser = new MbrUserModel().findMbrUserByMbrUsercode(KSPConstants.MKK_BATCH_USER);
				logEntry(userAuth, session, KSPConstants.OP_TYPE_GIRIS, batchUser);
			}
		}
	}

	@SuppressWarnings("unchecked")
	private void grantMenuPagePrivilege(MbrUserAuth mbrUserAuth, MbrUserAuthEntries mbrUserAuthEntry) throws CSException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			MsgFunction msgFunction = mbrUserAuth.getMsgFunction();

			if (!StringUtils.equals(msgFunction.getMsgType().getMsgType(), KSPConstants.PAGE)) {
				Query<MkkMenuPage> query = session.createQuery("select mpf.mkkMenuPage from MkkMenuPageFunc mpf where mpf.msgType = :msgType and mpf.msgPurpose = :msgPurpose ");
				query.setParameter("msgType", msgFunction.getMsgType().getMsgType());
				query.setParameter("msgPurpose", msgFunction.getMsgFunction());

				List<MkkMenuPage> list = query.list();

				boolean mbrUserAuthListIsEmpty= false;
				
				for (MkkMenuPage mkkMenuPage : list) {

					if (mkkMenuPage.getRecordStatus().equals(KSPConstants.STATUS_ACTIVE)) {

						mbrUserAuthListIsEmpty = isMbrUserAuthListEmpty(mkkMenuPage.getMsgPurpose(), mkkMenuPage.getMsgType(), mbrUserAuth.getMbrUser().getObjid(), mbrUserAuth.getMemberIdOid());

						if (mbrUserAuthListIsEmpty) {

							MbrUserAuth newMbrUserAuth = new MbrUserAuth();
							newMbrUserAuth.setAuthDate(mbrUserAuth.getAuthDate());
							newMbrUserAuth.setEndUserAuthDate(mbrUserAuth.getEndUserAuthDate());
							newMbrUserAuth.setMbrUser(mbrUserAuth.getMbrUser());
							newMbrUserAuth.setMemberIdOid(mbrUserAuth.getMemberIdOid());
							newMbrUserAuth.setMsgFunction(new MsgFunctionModel().findByTypeAndMsgFunction(mkkMenuPage.getMsgType(), mkkMenuPage.getMsgPurpose()));
							newMbrUserAuth.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							EntityUtil.saveOrUpdateEntity(newMbrUserAuth);
							
							MbrUserAuthEntries newMbrUserAuthEntry = new MbrUserAuthEntries();
							newMbrUserAuthEntry.setAppMbrUserCodeOid(mbrUserAuthEntry.getAppMbrUserCodeOid());
							newMbrUserAuthEntry.setApprovalDate(mbrUserAuthEntry.getApprovalDate());
							newMbrUserAuthEntry.setApprovalTime(mbrUserAuthEntry.getApprovalTime());
							newMbrUserAuthEntry.setAuthMbrIdOid(mbrUserAuthEntry.getAuthMbrIdOid());
							newMbrUserAuthEntry.setEndUserAuthDate(mbrUserAuthEntry.getEndUserAuthDate());
							newMbrUserAuthEntry.setEntMbrUserCode(mbrUserAuthEntry.getEntMbrUserCode());
							newMbrUserAuthEntry.setEntranceDate(mbrUserAuthEntry.getEntranceDate());
							newMbrUserAuthEntry.setGrantEntryOid(mbrUserAuthEntry.getGrantEntryOid());
							newMbrUserAuthEntry.setMbrUserCodeOid(mbrUserAuthEntry.getMbrUserCodeOid());
							newMbrUserAuthEntry.setMsgFunctionOid(new MsgFunctionModel().findByTypeAndMsgFunction(mkkMenuPage.getMsgType(), mkkMenuPage.getMsgPurpose()));
							newMbrUserAuthEntry.setOpStat(mbrUserAuthEntry.getOpStat());
							newMbrUserAuthEntry.setOpType(mbrUserAuthEntry.getOpType());
							newMbrUserAuthEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							
							EntityUtil.saveOrUpdateEntity(newMbrUserAuthEntry);
						}
					}
				}
				
				session.flush();
			}
			else
				MkkLogger.log(MkkLevel.WARN, String.format("YT15 >> grantMenuPagePrivilege >> [msgFunction: %s  msgType: %s ] is page view message function!", msgFunction.getMsgFunction(), msgFunction.getMsgType()));

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}

	@SuppressWarnings("unchecked")
	private boolean isMbrUserAuthListEmpty(String msgPurpose, String msgType, String objid, String memberIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append(" select 1 ");
			queryBuilder.append("   from MbrUserAuth mua ");
			queryBuilder.append("  where mua.msgFunction.msgFunction = :msgPurpose ");
			queryBuilder.append("    and mua.msgFunction.msgType.msgType = :msgType ");
			queryBuilder.append("    and mua.mbrUser.objid = :mbrUserOid ");
			queryBuilder.append("    and mua.memberIdOid = :mbrOid ");

			Query<MbrUserAuth> query = session.createQuery(queryBuilder.toString());
			query.setParameter("msgPurpose", msgPurpose);
			query.setParameter("msgType", msgType);
			query.setParameter("mbrUserOid", objid);
			query.setParameter("mbrOid", memberIdOid);
			
			return query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	@SuppressWarnings("unchecked")
	private void revokeMernisMaliyePrivilege(SP spin, MbrUser user, String forMbrIdOid, String mbrId, String purpose) throws KSPException, DaoException {
		boolean mernis = purpose.equals(KSPConstants.PURPOSE_MERNIS_USER_AUTH);
		String userCode = spin.getAsString(PARAM_KEY_KULLANICIADI);

		// tum yetkiler iptal ediliyor mu
		if (AccessControlUtil.isUserHasEnoughPriForAuth(userCode, forMbrIdOid, KSPConstants.HESAP, purpose)
		        && chckMbrUserMernisMaliyeAuth(userCode, mbrId, mernis, !mernis)) {

			// Entry kontrol
			boolean hasAuth = AccessControlUtil.isEnterAuthExists(user.getObjid(), forMbrIdOid, purpose, AccessControlConstants.OP_CANCEL);
			
			if (!hasAuth) {
				Session session = HibernateUtil.getSession();

				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select auth from MbrUserAuth as auth");
				queryBuilder.append(" where auth.mbrUser.objid=:mbrUserCodeOid");
				queryBuilder.append("   and auth.memberIdOid=:forMbrIdOid");
				queryBuilder.append("   and auth.msgFunction.msgFunction=:msgFunction");
				
				Query<MbrUserAuth> msgFunctionQuery = session.createQuery(queryBuilder.toString());
				msgFunctionQuery.setParameter(QUERY_PARAM_MBR_USER_CODE_OID, user.getObjid());
				msgFunctionQuery.setParameter(QUERY_PARAM_FOR_MBR_ID_OID, forMbrIdOid);
				msgFunctionQuery.setParameter(QUERY_PARAM_MSG_FUNCTION, purpose);
				
				List<MbrUserAuth> list = msgFunctionQuery.list();

				MbrUserAuth userAuth = list.get(0);
				userAuth.setRecordStatus(KSPConstants.STATUS_DELETED);

				session.update(userAuth);
				session.flush();

				// Log kaydinin giris ve onay islemlerini BATCHUSER yapacak (Bknz:MKS2-5191)
				MbrUser batchUser = new MbrUserModel().findMbrUserByMbrUsercode(KSPConstants.MKK_BATCH_USER);
				logEntry(userAuth, session, AccessControlConstants.OP_CANCEL, batchUser);
			}
		}
	}

	// mernis ve maliye tanimli yetkiye sahip mi?
	@SuppressWarnings("unchecked")
	public static boolean chckMbrUserMernisMaliyeAuth(String userCode, String mbrCode, boolean mernisQuery, boolean maliyeQuery) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select auth.msgFunction.objid ");
			queryBuilder.append("  from MbrUserAuth as auth, ");
			queryBuilder.append("       Member as mbr ");
			queryBuilder.append(" where auth.mbrUser.mbrUsercode =:mbrUsercode ");
			queryBuilder.append("   and mbr.objid = auth.memberIdOid ");
			queryBuilder.append("   and mbr.mbrId=:mbrCode ");
			 
			if (mernisQuery)
				queryBuilder.append(" and auth.msgFunction.mernisQueryAllowed=:mernisQueryAllowed ");
			
			if (maliyeQuery)
				queryBuilder.append(" and auth.msgFunction.maliyeQueryAllowed=:maliyeQueryAllowed ");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter("mbrUsercode", userCode);
			query.setParameter("mbrCode", mbrCode);
			if (mernisQuery)
				query.setParameter("mernisQueryAllowed", AccessControlConstants.YES_FLAG);
			
			if (maliyeQuery)
				query.setParameter("maliyeQueryAllowed", AccessControlConstants.YES_FLAG);

			List<String> msgFunctionsAuth = query.list();

			return msgFunctionsAuth.isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	private void logEntry(MbrUserAuth muAuth, Session session, String opType, MbrUser user) {
		MbrUserAuthEntries muAuthEntries = new MbrUserAuthEntries();

		muAuthEntries.setMbrUserCodeOid(muAuth.getMbrUser().getObjid());
		muAuthEntries.setAuthMbrIdOid(muAuth.getMemberIdOid());
		muAuthEntries.setOpType(opType);
		muAuthEntries.setEntMbrUserCode(user);
		muAuthEntries.setAppMbrUserCodeOid(user.getObjid());
		muAuthEntries.setApprovalDate(new MKKDateTime(true).toDateString());
		muAuthEntries.setApprovalTime(new MKKDateTime(false).toTimeString());
		muAuthEntries.setEntranceDate(new MKKDateTime(true).toDateString());
		muAuthEntries.setGrantEntryOid(muAuth.getObjid());
		muAuthEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
		muAuthEntries.setOpStat(KSPConstants.ONAY);
		muAuthEntries.setMsgFunctionOid(muAuth.getMsgFunction());
		
		session.save(muAuthEntries);
		session.flush();
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_REFUSE_GRANT_OR_REVOKE_PRIVILAGE <br>
	 * <b>Amac: </b>Kullanıcılardan mesaj işlevi ve üye bazında yetkinin geri alınmasını sağlar.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_REFUSE_GRANT_OR_REVOKE_PRIVILAGE)
	public SP refuse(SP spin) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			
			String userCode   = spin.getAsString(PARAM_KEY_KULLANICIADI);
			String msgCode    = spin.getAsString(PARAM_KEY_MESAJKODU);
			String msgPurpose = spin.getAsString(PARAM_KEY_ISLEVKODU);
			String sender     = spin.getAsString(PARAM_KEY_SENDER);

			MbrUser user = AccessControlUtil.getMemberUser(userCode);
			if (user == null)
				throw new KSPException(ErrorConstants.MY12_errorCode, "Kullanıcı kodu sistemde tanımlı olmalıdır");

			MbrUser senderUser = AccessControlUtil.getMemberUser(sender);
			if (senderUser == null)
				throw new KSPException(ErrorConstants.U120_errorCode, "Gönderen kullanıcı sistemde tanımlı olmalıdır.");
			
			Query<MbrUserAuthEntries> query = session.createQuery("select auth from MbrUserAuthEntries as auth where auth.objid =:objid and auth.opStat=:opStat ");
			query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OBJID));
			query.setParameter(QUERY_PARAM_OP_STAT, AccessControlConstants.STATUS_ENTER);
			List<MbrUserAuthEntries> list = query.list();

			if (senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)) {
				if (!list.isEmpty()) {
					MbrUserAuthEntries userAuthEntry = list.get(0);
					// Yetki kaydı kilitlenir
					EntityUtil.lockObjectWithNoWaitByServiceCall(userAuthEntry);
					
					userAuthEntry.setAppMbrUserCodeOid(senderUser.getObjid());
					userAuthEntry.setOpStat(AccessControlConstants.STATUS_CANCEL);
					userAuthEntry.setApprovalDate(new MKKDateTime(true).toDateString());
					userAuthEntry.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
					
					session.saveOrUpdate(userAuthEntry);
					session.flush();
				}
				else
					throw new KSPException(ErrorConstants.M080_errorCode, AccessControlConstants.EMRIN_DURUMU_BASKA_BIR_KULLANICI_TARAFINDAN_DEGISTIRILDI);
				
				AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
			else {
				if (!(((user.getMbrUserType().getUserMbrType().equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI)
						|| user.getMbrUserType().getUserMbrType().equals(KSPConstants.IHRACCI_ANA_YETKILISI)) && msgCode.equals(KSPConstants.YETKI))
						|| ((user.getMbrUserType().getUserMbrType().equals(KSPConstants.ARACI_KURULUS_KULLANICISI)
								|| user.getMbrUserType().getUserMbrType().equals(KSPConstants.IHRACCI_KULLANICISI))
								&& msgPurpose.equals(AccessControlConstants.PURPOSE_CHANGE_PASSWORD)))) {
					
					if (!list.isEmpty()) {
						MbrUserAuthEntries userAuthEntry = list.get(0);
						
						// Yetki kaydı kilitlenir
						EntityUtil.lockObjectWithNoWaitByServiceCall(userAuthEntry);
						
						userAuthEntry.setAppMbrUserCodeOid(senderUser.getObjid());
						session.saveOrUpdate(userAuthEntry);
						
						userAuthEntry.setApprovalDate(new MKKDateTime(true).toDateString());
						userAuthEntry.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
						userAuthEntry.setOpStat(AccessControlConstants.STATUS_CANCEL);
						
						session.saveOrUpdate(userAuthEntry);
						session.flush();
					}
					else
						throw new KSPException(ErrorConstants.M080_errorCode, AccessControlConstants.EMRIN_DURUMU_BASKA_BIR_KULLANICI_TARAFINDAN_DEGISTIRILDI);
					
					AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}