package tr.com.mkk.ksp.edistress;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_E_DISTRESS_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SP_PARAM_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.HC60_PURPOSE_EHACIZ_IPTAL;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_CANCEL_OID;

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
import tr.com.mkk.ksp.edistress.internal.EDistressCancellationEngine;
import tr.com.mkk.ksp.edistress.internal.EDistressUtil;
import tr.com.mkk.ksp.edistress.internal.enums.PackageType;
import tr.com.mkk.ksp.edistress.orm.EDistressCancel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EDistress)
public class HC60 extends EDistressCancellationEngine {

	// Important Flag !!
	private static final boolean IS_FOR_SGK = false;
	
	/**
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=8128634
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DISTRESS_HC60_BATCH_PROCESS)
	public SP processCallDistressRemoval(SP spIn) throws KSPException {
		int orderCount = 0;
		try {
			int maxQueryCount = Integer.parseInt(spIn.getAsString(SP_PARAM_MAX_QUERY_COUNT));
			SP messageSP = EDistressUtil.processMessage(MKK_E_DISTRESS_USER, MKK_CODE, HC60_PURPOSE_EHACIZ_IPTAL);
			String messageOid = messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID);

			// Get PackageInfo (BANKA_IN) >>   packageType : 4, opStat = GR
			List<EDistressPackageInf> cancelPackageList = EDistressUtil.getEDistressPackage(PackageType.HACIZ_IPTAL, IS_FOR_SGK);

			// Process each package
			orderCount = processCancelPackageList(cancelPackageList, messageOid, maxQueryCount, IS_FOR_SGK);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.FATAL, "Error occured while processing HC60 Engine !!", e);
		}
		finally {
			spIn.put(JOB_QUERY_SIZE, orderCount);
		}

		return  new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC60_PROCESS_EDISTRESS_CANCEL_RECORD)
	public SP processCancelRecord(SP spIn) throws KSPException {
		return processCancelRecordInNewTx(spIn, MksServiceEnum.MKK_HC60_PROCESS_EDISTRESS_CANCEL, IS_FOR_SGK);
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC60_PROCESS_EDISTRESS_CANCEL)
	public SP processDistressRemoval(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			EDistressCancel distressCancel = session.get(EDistressCancel.class, spin.getAsString(SP_PARAM_DIST_CANCEL_OID));
			
			// Process cancel record
			processDistressCancelRecord(spin, distressCancel, IS_FOR_SGK);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

}