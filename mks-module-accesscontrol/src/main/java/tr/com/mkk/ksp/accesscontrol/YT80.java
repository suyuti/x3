package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MALIYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DETAIL;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author havar
 *
 **/

@Component(name = MksComponent.AccessControl)
public class YT80 implements KSPConstants {

	/**
	 * <b>Periyodik işlem : </b> <br>
	 * <b>Servis adi: </b>YT80_AUTO_CANCEL_MBR_USER_AUTH_MERNIS_MALIYE <br>
	 * <b>Amac: </b> Kullanıcı Mernis ve Maliye sorgusu yapabilecek mesaj fonksiyonları yetkisine sahip değilse Mernis ve maliye sorgu yetkilerini iptal eder. Kullanıcı Mernis ve maliye sorgusu
	 * yetkisine sahip değil fakat Mernis ve maliye sorgusu gerektiren mesaj foksiyonlarına yetkisi varsa kullanıcıya Mernis ve Maliye sorgu yetkisi verir.
	 * 
	 * 
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 **/
	@MksService(serviceName = MksServiceEnum.YT80_AUTO_CANCEL_MBR_USER_AUTH_MERNIS_MALIYE)
	public SP process(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			// 1. Maliye Yetki Silme
			SP deleteAuthSP = new SP(spIn);
			deleteAuthSP.setServiceName(MksServiceEnum.YT80_CANCEL_MBR_USER_AUTH_MERNIS_MALIYE);
			deleteAuthSP.put(PARAM_KEY_RUN_DETAIL, "Maliye yetki silme işlemi");
			ServiceExecuter.executeInQueue(deleteAuthSP, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);
			
			// 2. Mernis Yetki Silme
			deleteAuthSP.put(PARAM_KEY_IS_MERNIS, true);
			deleteAuthSP.put(PARAM_KEY_RUN_DETAIL, "Mernis yetki silme işlemi");
			ServiceExecuter.executeInQueue(deleteAuthSP, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);
			
			// 3. Maliye Yetki Ekleme
			SP insertAuthSP = new SP(spIn);
			insertAuthSP.setServiceName(MksServiceEnum.YT80_INSERT_MBR_USER_AUTH_MERNIS_MALIYE);
			insertAuthSP.put(PARAM_KEY_RUN_DETAIL, "Maliye yetki ekleme işlemi");
			ServiceExecuter.executeInQueue(insertAuthSP, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);

			// 4. Mernis Yetki Ekleme
			insertAuthSP.put(PARAM_KEY_IS_MERNIS, true);
			insertAuthSP.put(PARAM_KEY_RUN_DETAIL, "Mernis yetki ekleme işlemi");
			ServiceExecuter.executeInQueue(insertAuthSP, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);

			spIn.put(KSPConstants.JOB_QUERY_SIZE, 4); // Kuyruk işlemleri olduğu için işlem adedi yazılmıştır

			spOut.put("RUN_DESC", "Görev başlatılmıştır, süreci Detay kısmından takip edebilirsiniz.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YT80_CANCEL_MBR_USER_AUTH_MERNIS_MALIYE)
	public SP processCancelAuth(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			MbrUser batchUser = new MbrUserModel().findMbrUserByMbrUsercode(KSPConstants.MKK_BATCH_USER);

			String operationDesc;
			String msgFunction;
			boolean isMernisProcess;
			if (spIn.existsAndNotBlank(PARAM_KEY_IS_MERNIS)) {
				operationDesc = PARAM_KEY_MERNIS;
				isMernisProcess = true;
				msgFunction = KSPConstants.PURPOSE_MERNIS_USER_AUTH;
			}
			else {
				operationDesc = PARAM_KEY_MALIYE;
				isMernisProcess = false;
				msgFunction = KSPConstants.PURPOSE_MALIYE_USER_AUTH;
			}
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select auth from MbrUserAuth as auth ");
			queryBuilder.append(" where auth.msgFunction.msgFunction=:msgFunction");
			queryBuilder.append("   and not exists (select auth2 from MbrUserAuth auth2");
			queryBuilder.append("                    where auth2.memberIdOid = auth.memberIdOid");
			queryBuilder.append("                      and auth2.mbrUser = auth.mbrUser");
			if(isMernisProcess)
				queryBuilder.append("                  and auth2.msgFunction.mernisQueryAllowed= 'Y') ");
			else
				queryBuilder.append("                  and auth2.msgFunction.maliyeQueryAllowed= 'Y') ");
			
			Query<MbrUserAuth> query = session.createQuery(queryBuilder.toString());
			query.setParameter("msgFunction", msgFunction);
			List<MbrUserAuth> deleteList = query.list();
			int count = deleteList.size();

			MkkLogger.log(MkkLevel.INFO, "YT80 >> " + operationDesc + " sorgusu için silinecek yetki sayısı : " + count);

			for (MbrUserAuth mbrUserAuth : deleteList) {
				mbrUserAuth.setRecordStatus(KSPConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(mbrUserAuth);
				logEntry(mbrUserAuth, session, AccessControlConstants.OP_CANCEL, batchUser);
			}
			
			session.flush();
			spOut.put(PARAM_KEY_RUN_DETAIL, operationDesc + " silinen yetkisi sayısı : " + count);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YT80_INSERT_MBR_USER_AUTH_MERNIS_MALIYE)
	public SP processInsertAuth(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			MbrUser batchUser = new MbrUserModel().findMbrUserByMbrUsercode(KSPConstants.MKK_BATCH_USER);

			String operationDesc;
			MsgFunction msgFunction;
			boolean isMernisProcess;
			if (spIn.existsAndNotBlank(PARAM_KEY_IS_MERNIS)) {
				operationDesc = PARAM_KEY_MERNIS;
				isMernisProcess = true;
				msgFunction = AccessControlUtil.getDefinedMsgFuncType(KSPConstants.HESAP, KSPConstants.PURPOSE_MERNIS_USER_AUTH);
			}
			else {
				operationDesc = PARAM_KEY_MALIYE;
				isMernisProcess = false;
				msgFunction = AccessControlUtil.getDefinedMsgFuncType(KSPConstants.HESAP, KSPConstants.PURPOSE_MALIYE_USER_AUTH);
			}

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct auth.memberIdOid, auth.mbrUser from MbrUserAuth as auth ");
			if (isMernisProcess)
				queryBuilder.append(" where auth.msgFunction.mernisQueryAllowed= 'Y' ");
			else
				queryBuilder.append(" where auth.msgFunction.maliyeQueryAllowed= 'Y' ");

			queryBuilder.append("   and not exists (select auth2 from MbrUserAuth auth2");
			queryBuilder.append("                    where auth2.memberIdOid = auth.memberIdOid");
			queryBuilder.append("                      and auth2.mbrUser = auth.mbrUser");
			queryBuilder.append("                      and auth2.msgFunction.msgFunction.objid = :msgFunctionOid)");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("msgFunctionOid", msgFunction.getObjid());
			List<Object[]> deleteList = query.list();
			int count = deleteList.size();

			MkkLogger.log(MkkLevel.INFO, "YT80 >> " + operationDesc + " sorgusu için tanımlanacak yetki sayısı : " + count);

			for (Object[] data : deleteList) {
				String memberIdOid = (String) data[0];
				MbrUser user = (MbrUser) data[1];

				MbrUserAuth userAuth = new MbrUserAuth();
				userAuth.setAuthDate(new MKKDateTime(true).toDateString());
				userAuth.setMbrUser(user);
				userAuth.setMemberIdOid(memberIdOid);
				userAuth.setMsgFunction(msgFunction);
				EntityUtil.saveOrUpdateEntity(userAuth);
				logEntry(userAuth, session, KSPConstants.OP_TYPE_GIRIS, batchUser);
			}
			
			session.flush();
			spOut.put(PARAM_KEY_RUN_DETAIL, operationDesc + " tanımlanan yetkisi sayısı : " + count);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private void logEntry(MbrUserAuth muAuth, Session session, String opType, MbrUser batchUser) throws KSPException {
		MbrUserAuthEntries muAuthEntries = new MbrUserAuthEntries();
		muAuthEntries.setMbrUserCodeOid(muAuth.getMbrUser().getObjid());
		muAuthEntries.setAuthMbrIdOid(muAuth.getMemberIdOid());
		muAuthEntries.setOpType(opType);
		muAuthEntries.setEntMbrUserCode(batchUser);
		muAuthEntries.setAppMbrUserCodeOid(batchUser.getObjid());
		muAuthEntries.setApprovalDate(new MKKDateTime(true).toDateString());
		muAuthEntries.setApprovalTime(new MKKDateTime(false).toTimeString());
		muAuthEntries.setEntranceDate(new MKKDateTime(true).toDateString());
		muAuthEntries.setGrantEntryOid(muAuth.getObjid());
		muAuthEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
		muAuthEntries.setOpStat(KSPConstants.ONAY);
		muAuthEntries.setMsgFunctionOid(muAuth.getMsgFunction());
		EntityUtil.saveOrUpdateEntity(muAuthEntries);
	}
}