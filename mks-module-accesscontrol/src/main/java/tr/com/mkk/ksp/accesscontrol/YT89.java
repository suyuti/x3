package tr.com.mkk.ksp.accesscontrol;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.Department;
import tr.com.mkk.ksp.accesscontrol.orm.DeptMsgAuthEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author skilic
 */
@Component(name = MksComponent.AccessControl)
public class YT89 {
	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_DEPARTMENT_AUTHORITY <br>
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_DEPARTMENT_AUTHORITY)
	public SP grantPrivilage(SP spin) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String departmentOid = spin.getAsString("DEPARTMENT_OID");
			String msgFuncObjId = spin.getAsString("MSG_FUNC_OBJID");

			MsgFunction msgFunc = session.get(MsgFunction.class, msgFuncObjId);

			if (msgFunc == null)
				throw new KSPException(ErrorConstants.MF10_errorCode, "yetki verilecek mesaj işlevi tanımlı olmalıdır");
			
			Query<?> queryDeptMsgAuthEnt = session.createQuery("select depAuthMsgAuthEnt from DeptMsgAuthEntries as depAuthMsgAuthEnt  " +
			        "where depAuthMsgAuthEnt.department.objid =:departmentOid " +
			        "and depAuthMsgAuthEnt.msgFunction.objid=:msgFuncOid " +
			        "and depAuthMsgAuthEnt.opStat=:opStat");
			queryDeptMsgAuthEnt.setParameter("departmentOid", departmentOid);
			queryDeptMsgAuthEnt.setParameter("msgFuncOid", msgFuncObjId);
			queryDeptMsgAuthEnt.setParameter("opStat", AccessControlConstants.STATUS_ENTER);

			List listDepAuthMsgAuthEnt = queryDeptMsgAuthEnt.list();
			if (!listDepAuthMsgAuthEnt.isEmpty())
				throw new KSPException(ErrorConstants.YT109_errorCode, "Daha önceden giriş yapılmış 'GR' durumunda kayıt olmamalıdır.");

			Query<?> queryDepAuthMsgAuth = session.createQuery("select depAuthMsgAuth from DeptMsgAut as depAuthMsgAuth  " +
			        "where depAuthMsgAuth.department.objid =:departmentOid " +
			        "and depAuthMsgAuth.msgFunction.objid=:msgFuncOid ");
			queryDepAuthMsgAuth.setParameter("departmentOid", departmentOid);
			queryDepAuthMsgAuth.setParameter("msgFuncOid", msgFuncObjId);
			List listDepAuthMsgAuth = queryDepAuthMsgAuth.list();
			if (!listDepAuthMsgAuth.isEmpty())
				throw new KSPException(ErrorConstants.YT108_errorCode, "Aynı mesaj işlevi ve departman bilgisi için daha önceden girilmiş kayıt olmamalıdır.");

			DeptMsgAuthEntries deptMsgAuthEntry = new DeptMsgAuthEntries();
			deptMsgAuthEntry.setDepartment(session.get(Department.class, departmentOid));
			deptMsgAuthEntry.setMsgFunction(msgFunc);
			deptMsgAuthEntry.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
			deptMsgAuthEntry.setOpStat(AccessControlConstants.STATUS_ENTER);
			deptMsgAuthEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(deptMsgAuthEntry);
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
	 * <b>Servis adi: </b>ACCESS_CONTROL_DEL_DEPT_PRIVILAGE <br>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_DEL_DEPT_PRIVILAGE)
	public SP delDeptPrivilage(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String departmentOid = spin.getAsString("DEPARTMENT_OID");
			String msgFuncOid = spin.getAsString("MESAJ_OBJID");

			Query<?> queryDeptMsgAuthEnt = session.createQuery("select depAuthMsgAuthEnt from DeptMsgAuthEntries as depAuthMsgAuthEnt  " +
			        "where depAuthMsgAuthEnt.department.objid =:departmentOid " +
			        "and depAuthMsgAuthEnt.msgFunction.objid=:msgFuncOid " +
			        "and depAuthMsgAuthEnt.opStat=:opStat");
			queryDeptMsgAuthEnt.setParameter("departmentOid", departmentOid);
			queryDeptMsgAuthEnt.setParameter("msgFuncOid", msgFuncOid);
			queryDeptMsgAuthEnt.setParameter("opStat", AccessControlConstants.STATUS_SG);

			List listDepAuthMsgAuthEnt = queryDeptMsgAuthEnt.list();
			if (!listDepAuthMsgAuthEnt.isEmpty())
				throw new KSPException(ErrorConstants.YT111_errorCode, "Daha önceden silme  giriş yapılmış 'SG' durumunda kayıt olmamalıdır.");

			DeptMsgAuthEntries deptMsgAuthEntry = new DeptMsgAuthEntries();
			deptMsgAuthEntry.setDepartment(session.get(Department.class, departmentOid));
			deptMsgAuthEntry.setMsgFunction(CacheHelper.getCacheByOid(msgFuncOid, MsgFunction.class));
			deptMsgAuthEntry.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
			deptMsgAuthEntry.setOpStat(AccessControlConstants.STATUS_SG);
			deptMsgAuthEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(deptMsgAuthEntry);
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
}