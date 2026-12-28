/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class CSV_DEF {

	public static SP updateCsvMsgFunc(SP inSP) throws KSPException {
		Session session = null;

		Iterator it = null;
		Iterator it_U = null;
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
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

			CsvMsgFunction updateCmf;
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cmf from CsvMsgFunction cmf " +
					"where cmf.objid = :objid " +
					"and cmf.msgFunctionOid = :msgFunctionOid ");

			query.setParameter("objid", inSP.getAsString("OBJID"));
			query.setParameter("msgFunctionOid", inSP.getAsString("MSG_FUNCTION_OID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException("Güncellenmek istenen kayıt tanımlı olmalıdır.");
			}
			else {
				updateCmf = (CsvMsgFunction) it.next();
				updateCmf.setMsgFunctionOid(inSP.getAsString("MSG_FUNCTION_OID"));
				updateCmf.setTitle(inSP.getAsString("TITLE"));
				updateCmf.setZipFlag(inSP.getAsString("ZIP_FLAG"));
				updateCmf.setStatus(((inSP.getAsString("ACTIVE_PASSIVE").equals("1")) ? KSPConstants.ACTIVE : KSPConstants.PASSIVE));
				updateCmf.setValidatorClassName(inSP.getAsString("VALIDATOR_CLASS_NAME"));
				updateCmf.setMksService(inSP.getAsString("SERVICE_NAME"));				
				updateCmf.setOnline((inSP.getAsString("ONLINE").equals("1")) ? KSPConstants.EVET : null);
				updateCmf.setXslStyle(HibernateUtil.stringToClob(inSP.getAsString("XSL")));

				String queueName = inSP.getAsString("QUEUE_NAME");
				if (!"".equals(queueName)) {
					updateCmf.setQueueName(queueName);
				}
				session.update(updateCmf);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(it_U);

		}
		return new SP();
	}

	/**
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	public static SP addCsvMsgFunc(SP inSP) throws KSPException {
		Session session = null;

		Iterator it = null;
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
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

			CsvMsgFunction newCmf = new CsvMsgFunction();
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cmf from CsvMsgFunction cmf " +
					"where cmf.msgFunctionOid = :msgFunctionOid ");
			query.setParameter("msgFunctionOid", inSP.getAsString("MSG_FUNCTION_OID"));
			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException("Güncellenmek istenen kayıt daha önce tanımlanmamış olmalıdır.");
			}
			else {
				newCmf.setMsgFunctionOid(inSP.getAsString("MSG_FUNCTION_OID"));
				newCmf.setMksService(inSP.getAsString("SERVICE_NAME"));
				newCmf.setTitle(inSP.getAsString("TITLE"));
				newCmf.setZipFlag(inSP.getAsString("ZIP_FLAG"));
				newCmf.setValidatorClassName(inSP.getAsString("VALIDATOR_CLASS_NAME"));
				newCmf.setStatus(((inSP.getAsString("ACTIVE_PASSIVE").equals("1")) ? KSPConstants.ACTIVE : KSPConstants.PASSIVE));
				newCmf.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				newCmf.setOnline((inSP.getAsString("ONLINE").equals("1")) ? KSPConstants.EVET : null);
				newCmf.setXslStyle(HibernateUtil.stringToClob(inSP.getAsString("XSL")));
				String queueName = inSP.getAsString("QUEUE_NAME");
				if (!"".equals(queueName)) {
					newCmf.setQueueName(queueName);
				}
				session.save(newCmf);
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

	/**
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	public static SP deleteCsvMsgFunc(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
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

			CsvMsgFunction deleteCmf;
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cmf from CsvMsgFunction cmf " +
					"where cmf.objid = :objid");

			query.setParameter("objid", inSP.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException("Güncellenmek istenen kayıt tanımlı olmalıdır.");
			}
			else {
				deleteCmf = (CsvMsgFunction) it.next();
				deleteCmf.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(deleteCmf);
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
