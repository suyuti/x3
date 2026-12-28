package tr.com.mkk.ksp.edistress;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_E_DISTRESS_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SP_PARAM_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.HC148_PURPOSE_EHACIZ_ISTEK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_REQUEST_OID;

import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.interfaces.EDistressPackageInf;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.edistress.internal.EDistressRequestProcessorEngine;
import tr.com.mkk.ksp.edistress.internal.EDistressUtil;
import tr.com.mkk.ksp.edistress.internal.enums.PackageType;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressRequest;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EDistress)
public class HC148 extends EDistressRequestProcessorEngine {
	
	// Important Flag !!
	private static final boolean IS_FOR_SGK = true;
	
	/**
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=40535038
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC148_PROCESS_ESGKDISTRESS_REQUESTS)
	public SP processRequestPackages(SP spIn) throws KSPException {
		int orderCount = 0;
		try {
			int maxQueryCount = Integer.parseInt(spIn.getAsString(SP_PARAM_MAX_QUERY_COUNT));
			SP messageSP = EDistressUtil.processMessage(MKK_E_DISTRESS_USER, MKK_CODE, HC148_PURPOSE_EHACIZ_ISTEK);
			String messageOid = messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID);

			// Get PackageInfo (BANKA_IN) >>   packageType : 1, opStat = GR
			List<EDistressPackageInf> requestPackageList = EDistressUtil.getEDistressPackage(PackageType.HACIZ_ISTEK, IS_FOR_SGK);

			// Process each package
			orderCount = processRequestPackageList(requestPackageList, messageOid, maxQueryCount, IS_FOR_SGK);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.FATAL, "Error occured while processing HC148 Engine !!", e);
		}
		finally {
			spIn.put(JOB_QUERY_SIZE, orderCount);
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC148_PROCESS_ESGKDISTRESS_REQUEST_RECORD)
	public SP processRequestRecord(SP spIn) throws KSPException {
		return processDistressRequestRecordInNewTx(spIn, MksServiceEnum.MKK_HC148_PROCESS_REQUEST, IS_FOR_SGK);
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC148_PROCESS_REQUEST)
	public SP processEDistressRequest(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);

			// Get request object
			ESGKDistressRequest distressRequest = session.get(ESGKDistressRequest.class, spIn.getAsString(SP_PARAM_DIST_REQUEST_OID));

			// Process E-Distress request record
			SP resultSP = processDistressRequestRecord(spIn, distressRequest, IS_FOR_SGK);
			
			// Update flags
			updateDistressRequestFlags(distressRequest, resultSP);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return new SP();
	}
}