package tr.com.mkk.ksp.edistress.internal;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;

import org.hibernate.Session;

import tr.com.mkk.dao.interfaces.EDistressCancelInf;
import tr.com.mkk.dao.interfaces.EDistressExceptionInf;
import tr.com.mkk.dao.interfaces.EDistressProcessInf;
import tr.com.mkk.dao.interfaces.EDistressRequestInf;
import tr.com.mkk.dao.interfaces.EDistressResponseInf;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.edistress.orm.EDistressCancel;
import tr.com.mkk.ksp.edistress.orm.EDistressException;
import tr.com.mkk.ksp.edistress.orm.EDistressProcess;
import tr.com.mkk.ksp.edistress.orm.EDistressRequest;
import tr.com.mkk.ksp.edistress.orm.EDistressResponse;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressCancel;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressException;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressProcess;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressRequest;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressResponse;

public class EDistressObjectFactory {

	public static EDistressRequestInf getEDistressRequest(String requestOid, boolean isSGK) throws KSPException {
		EDistressRequestInf requestInf = null;
		try {
			Session session = HibernateUtil.getSession(EDistressDS);

			if (isSGK)
				requestInf = session.get(ESGKDistressRequest.class, requestOid);
			else
				requestInf = session.get(EDistressRequest.class, requestOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return requestInf;
	}
	
	public static EDistressCancelInf getEDistressCancel(String cancelOid, boolean isSGK) throws KSPException {
		EDistressCancelInf cancelInf = null;
		try {
			Session session = HibernateUtil.getSession(EDistressDS);

			if(isSGK)
				cancelInf = session.get(ESGKDistressCancel.class, cancelOid);
			else
				cancelInf = session.get(EDistressCancel.class, cancelOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return cancelInf;
	}
	
	public static EDistressProcessInf getEDistressProcess(String processOid, boolean isSGK) throws KSPException {
		EDistressProcessInf processInf = null;
		try {
			Session session = HibernateUtil.getSession(EDistressDS);

			if(isSGK)
				processInf = session.get(ESGKDistressProcess.class, processOid);
			else
				processInf = session.get(EDistressProcess.class, processOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return processInf;
	}
	
	public static EDistressResponseInf getEDistressResponse(String responseOid, boolean isSGK) throws KSPException {
		EDistressResponseInf responseInf = null;
		try {
			Session session = HibernateUtil.getSession(EDistressDS);

			if(isSGK)
				responseInf = session.get(ESGKDistressResponse.class, responseOid);
			else
				responseInf = session.get(EDistressResponse.class, responseOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return responseInf;
	}
	
	public static EDistressExceptionInf getEDistressException(String exceptionOid, boolean isSGK) throws KSPException {
		EDistressExceptionInf exceptionInf = null;
		try {
			Session session = HibernateUtil.getSession(EDistressDS);

			if(isSGK)
				exceptionInf = session.get(ESGKDistressException.class, exceptionOid);
			else
				exceptionInf = session.get(EDistressException.class, exceptionOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return exceptionInf;
	}
}
