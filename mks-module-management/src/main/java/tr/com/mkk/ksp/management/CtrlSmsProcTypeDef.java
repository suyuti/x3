package tr.com.mkk.ksp.management;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.orm.ControlSmsProcessType;

public class CtrlSmsProcTypeDef {

	public static SP addProcType(SP inSP) throws KSPException {
		Session session = null;

		Iterator it_N = null;
		Iterator it = null;
		try {

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			ControlSmsProcessType newCspt = new ControlSmsProcessType();
			session = HibernateUtil.getSession();
			String sqlStr = "select cspt from ControlSmsProcessType cspt " +
					"where cspt.procTypeCode = :procTypeCode ";

			Query<?> query_N = session.createQuery(sqlStr);
			query_N.setParameter("procTypeCode", inSP.getAsString("PROC_TYPE_CODE"));
			it_N = query_N.iterate();
			if (it_N.hasNext()) {
				throw new KSPException("Aynı işlem tipi kodu bilgisine sahip birden fazla kayıt olamaz.");
			}
			else {
				sqlStr = "select cspt from ControlSmsProcessType cspt " +
						"where cspt.procTypeDesc = :procTypeDesc ";

				Query<?> query = session.createQuery(sqlStr);
				query.setParameter("procTypeDesc", inSP.getAsString("PROC_TYPE_DESC"));
				it = query.iterate();
				if (it.hasNext()) {
					throw new KSPException("Aynı işlem tipi açıklaması bilgisine sahip birden fazla kayıt olamaz.");
				}

				newCspt.setProcTypeCode(inSP.getAsString("PROC_TYPE_CODE"));
				newCspt.setProcTypeDesc(inSP.getAsString("PROC_TYPE_DESC"));
				newCspt.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(newCspt);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it_N);
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	public static SP updateProcType(SP inSP) throws KSPException {
		Session session = null;

		Iterator it = null;
		Iterator it_N = null;
		try {

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			ControlSmsProcessType updateCspt;
			session = HibernateUtil.getSession();
			String sqlStr = "select cspt from ControlSmsProcessType cspt " +
					"where cspt.objid = :objid ";

			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("objid", inSP.getAsString("CSPT_OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException("ProcessType kaydı daha önceden tanımlanmış olmalıdır.");
			}
			else {
				updateCspt = (ControlSmsProcessType) it.next();
				if (!updateCspt.getProcTypeDesc().equals(inSP.getAsString("PROC_TYPE_DESC"))) {
					sqlStr = "select cspt from ControlSmsProcessType cspt " +
							"where cspt.procTypeDesc = :procTypeDesc ";

					Query<?> query_N = session.createQuery(sqlStr);
					query_N.setParameter("procTypeDesc", inSP.getAsString("PROC_TYPE_DESC"));
					it_N = query_N.iterate();
					if (it_N.hasNext()) {
						throw new KSPException("Aynı işlem tipi açıklaması bilgisine sahip birden fazla kayıt olamaz.");
					}
				}

				updateCspt.setProcTypeDesc(inSP.getAsString("PROC_TYPE_DESC"));
				updateCspt.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.update(updateCspt);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(it_N);

		}
		return new SP();
	}

	public static SP deleteProcType(SP inSP) throws KSPException {
		Session session = null;

		Iterator it = null;
		try {

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			ControlSmsProcessType deleteCspt;
			session = HibernateUtil.getSession();
			String sqlStr = "select cspt from ControlSmsProcessType cspt " +
					"where cspt.objid = :objid ";

			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("objid", inSP.getAsString("CSPT_OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException("ProcessType kaydı daha önceden tanımlanmış olmalıdır.");
			}
			else {
				deleteCspt = (ControlSmsProcessType) it.next();
				deleteCspt.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(deleteCspt);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}
}
