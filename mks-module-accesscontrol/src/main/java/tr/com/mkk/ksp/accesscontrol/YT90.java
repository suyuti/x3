package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_USER_OID;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.Department;
import tr.com.mkk.ksp.accesscontrol.orm.DeptMsgAut;
import tr.com.mkk.ksp.accesscontrol.orm.DeptMsgAuthEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author skilic
 */
@Component(name = MksComponent.AccessControl)
public class YT90 {

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_YT90_APPROVE_GRANT_OR_REVOKE_PRIVILAGE <br>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_YT90_APPROVE_GRANT_OR_REVOKE_PRIVILAGE)
	public SP approve(SP spin) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String departmentObjId = spin.getAsString("DEPARTMENT_OBJID");
			String msgObjId = spin.getAsString("MESAJ_OBJID");
			String opStat = spin.getAsString("OP_STAT");

			Query<?> query = session.createQuery("select deptMsgAuthEnt from DeptMsgAuthEntries as deptMsgAuthEnt " +
			        "where deptMsgAuthEnt.objid =:objid and deptMsgAuthEnt.opStat =:opStat");
			query.setParameter("objid", spin.getAsString("OBJID"));
			query.setParameter("opStat", opStat);
			List list = query.list();
			DeptMsgAuthEntries deptMsgAuthEntry;
			if (!list.isEmpty()) {
				deptMsgAuthEntry = (DeptMsgAuthEntries) list.get(0);
			
			Message entryMsg = session.get(Message.class, deptMsgAuthEntry.getEntryMsgIdOid());			
			if (KSPConstants.MKK_CODE.equals(spin.getAsString(PARAM_KEY_SENDER_MEMBER)) && entryMsg.getSdrUsercodeOid().equals(spin.getAsString(PARAM_KEY_SENDER_USER_OID)))
				throw new KSPException(ErrorConstants.U091_errorCode, "İşlem girişi yapan kullanıcı ile ilgili işlemin onayını yapan kullanıcı aynı olmamalıdır.");

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(deptMsgAuthEntry);
					session.refresh(deptMsgAuthEntry);

				}
				catch (HibernateException e) {
					MkkLogger.log(MkkLevel.WARN, e);
					if (StringUtils.equals(opStat, AccessControlConstants.STATUS_ENTER))
						throw new KSPException(ErrorConstants.YT112_errorCode, "Onaylanacak kaydın durumu GR olmalıdır.");
					else
						throw new KSPException(ErrorConstants.YT113_errorCode, "Onaylanacak kaydın durumu SG olmalıdır.");
				}
				deptMsgAuthEntry.setOpStat(AccessControlConstants.STATUS_APPROVE);

				deptMsgAuthEntry.setApproveMsgIdOid(msgObjId);
				session.saveOrUpdate(deptMsgAuthEntry);
				session.flush();

			}
			else if (StringUtils.equals(opStat, AccessControlConstants.STATUS_ENTER))
				throw new KSPException(ErrorConstants.YT112_errorCode, "Onaylanacak kaydın durumu GR olmalıdır.");
			else
				throw new KSPException(ErrorConstants.YT113_errorCode, "Onaylanacak kaydın durumu SG olmalıdır.");

			if (StringUtils.equals(opStat, AccessControlConstants.STATUS_ENTER)) {
				DeptMsgAut deptMsgAuth = new DeptMsgAut();
				deptMsgAuth.setDepartment(session.get(Department.class, departmentObjId));
				deptMsgAuth.setMsgFunction(CacheHelper.getCacheByOid(msgObjId, MsgFunction.class));
				deptMsgAuth.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(deptMsgAuth);
				session.flush();
			}
			else {
				DeptMsgAut depMsgauth;
				query = session.createQuery("select depMsgauth from DeptMsgAut as depMsgauth where "
				        + " depMsgauth.msgFunction.objid =:msgFunction  and"
				        + " depMsgauth.department.objid =:departmentObjId ");
				query.setParameter("msgFunction", msgObjId);
				query.setParameter("departmentObjId", departmentObjId);

				list = query.list();
				if (!list.isEmpty()) {
					depMsgauth = (DeptMsgAut) list.get(0);

					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(depMsgauth);
						session.refresh(depMsgauth);
					}
					catch (HibernateException e) {
						MkkLogger.log(MkkLevel.WARN, e);
						throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
					}
					depMsgauth.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(depMsgauth);
					session.flush();
				}
			}
		}
		catch (Exception ex) {
			KSPException e = new KSPException(ex);
			AccessControlUtil.call_NOTIFICATION(spin, e.getCode(), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_YT90_REFUSE_GRANT_OR_REVOKE_PRIVILAGE <br>
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_YT90_REFUSE_GRANT_OR_REVOKE_PRIVILAGE)
	public SP refuse(SP spin) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String msgObjId = spin.getAsString("MESAJ_OBJID");
			String opStat = spin.getAsString("OP_STAT");

			Query<?> query = session.createQuery("select deptMsgAuthEnt from DeptMsgAuthEntries as deptMsgAuthEnt " +
			        "where deptMsgAuthEnt.objid =:objid and deptMsgAuthEnt.opStat =:opStat");
			query.setParameter("objid", spin.getAsString("OBJID"));
			query.setParameter("opStat", opStat);
			List list = query.list();
			DeptMsgAuthEntries deptMsgAuthEntry;
			if (!list.isEmpty()) {
				deptMsgAuthEntry = (DeptMsgAuthEntries) list.get(0);
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(deptMsgAuthEntry);
					session.refresh(deptMsgAuthEntry);

				}
				catch (HibernateException e) {
					MkkLogger.log(MkkLevel.WARN, e);
					throw new KSPException(ErrorConstants.YT110_errorCode, "İptal edilecek mesaj işlevi ve departman bilgisi için daha önceden girilmiş kayıt olmalıdır.");
				}
				
				Message entryMsg = session.get(Message.class, deptMsgAuthEntry.getEntryMsgIdOid());			
				if (KSPConstants.MKK_CODE.equals(spin.getAsString(PARAM_KEY_SENDER_MEMBER)) && entryMsg.getSdrUsercodeOid().equals(spin.getAsString(PARAM_KEY_SENDER_USER_OID)))
					throw new KSPException(ErrorConstants.U091_errorCode, "İşlem girişi yapan kullanıcı ile ilgili işlemin onayını yapan kullanıcı aynı olmamalıdır.");
				
				deptMsgAuthEntry.setOpStat(AccessControlConstants.STATUS_SO);
				deptMsgAuthEntry.setApproveMsgIdOid(msgObjId);
				session.saveOrUpdate(deptMsgAuthEntry);
				session.flush();
			}
			else
				throw new KSPException(ErrorConstants.YT110_errorCode, "İptal edilecek mesaj işlevi ve departman bilgisi için daha önceden girilmiş kayıt olmalıdır.");

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception ex) {
			KSPException e = new KSPException(ex);
			AccessControlUtil.call_NOTIFICATION(spin, e.getCode(), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}