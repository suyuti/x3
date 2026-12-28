package tr.com.mkk.ksp.edistress;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_E_DISTRESS_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SP_PARAM_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.HC150_PURPOSE_EHACIZ_TESIS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_REQUEST_OID;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.edistress.internal.EDistressExecutionEngine;
import tr.com.mkk.ksp.edistress.internal.EDistressUtil;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressRequest;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EDistress)
public class HC150 extends EDistressExecutionEngine {

	// Important Flag !!
	private static final boolean IS_FOR_SGK = true;
		
	/**
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=40535046
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC150_PROCESS_EDISTRESS_REQUEST)
	public SP process(SP spIn) throws KSPException {
		int orderCount = 0;
		try {
			int maxQueryCount = Integer.parseInt(spIn.getAsString(SP_PARAM_MAX_QUERY_COUNT));
			SP messageSP      = EDistressUtil.processMessage(MKK_E_DISTRESS_USER, MKK_CODE, HC150_PURPOSE_EHACIZ_TESIS);
			String messageId  = messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID);
			String messageOid = messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			// Process requests with MKK_HC150_PROCESS_EDISTRESS_REQUEST_RECORD
			processRequestRecords(messageId, messageOid, maxQueryCount, MksServiceEnum.MKK_HC150_PROCESS_EDISTRESS_REQUEST_RECORD, IS_FOR_SGK);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.FATAL, "Error occured while processing HC150 Engine", ex);
		}
		finally {
			spIn.put(JOB_QUERY_SIZE, orderCount);
		}

		return  new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC150_PROCESS_EDISTRESS_REQUEST_RECORD)
	public SP processRequestRecord(SP spIn) throws KSPException {
		return processRequestRecordInNewTx(spIn, MksServiceEnum.MKK_HC150_PROCESS_EDISTRESS_REQUEST_DETAIL, IS_FOR_SGK);
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC150_PROCESS_EDISTRESS_REQUEST_DETAIL)
	public SP processAutoDistress(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);

			// Get request object
			ESGKDistressRequest request = session.get(ESGKDistressRequest.class, spIn.getAsString(SP_PARAM_DIST_REQUEST_OID));

			// Try to execute auto distress
			executeAutoDistress(spIn, request, IS_FOR_SGK);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return new SP();
	}
}