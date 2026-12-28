package tr.com.mkk.ksp.edistress;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_E_DISTRESS_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SP_PARAM_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.HC158_PURPOSE_PREPARE_SGK_DIST_REMOVAL_FOR_BLOKAGE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_PROCESS_OID;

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
import tr.com.mkk.ksp.edistress.internal.EDistressProcessEngine;
import tr.com.mkk.ksp.edistress.internal.EDistressUtil;
import tr.com.mkk.ksp.edistress.internal.enums.PackageType;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressProcess;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EDistress)
public class HC158 extends EDistressProcessEngine {

	// Important Flag !!
	private static final boolean IS_FOR_SGK = true;
	
	/**
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=40535025
	 * 
	 * Haciz işlem kayıtlarını baz alarak blokede kalacak veya kaldırılacak haciz tutarını hesaplar
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.XB_HC158_SGK_PREPARE_DIST_REMOVAL_FOR_BLOKAGE)
	public SP processDistRemovalForBlokage(SP spIn) throws KSPException {
		int orderCount = 0;
		try {
			String messageOid = EDistressUtil.processMessage(MKK_E_DISTRESS_USER, MKK_CODE, HC158_PURPOSE_PREPARE_SGK_DIST_REMOVAL_FOR_BLOKAGE).getAsString(MESSAGE_PARAM_MESSAGE_OID);
			int maxQueryCount = Integer.parseInt(spIn.getAsString(SP_PARAM_MAX_QUERY_COUNT));
			
			// Get PackageInfo (BANKA_IN) >>   packageType : 2, opStat = GR
			List<EDistressPackageInf> processPackageList = EDistressUtil.getEDistressPackage(PackageType.HACIZ_ISLEM, IS_FOR_SGK);
			
			orderCount = processPackageList(processPackageList, messageOid, maxQueryCount, IS_FOR_SGK);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.FATAL, "Error occured while processing HC158 Engine...", ex);
		}
		finally {
			spIn.put(JOB_QUERY_SIZE, orderCount);
		}
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC158_PROCESS_EDISTRESS_DIST_REMOVAL_RECORD)
	public SP processEDistressDistRemovalRecord(SP spIn) throws KSPException {
		return processEDistressDistRemovalRecordInNewTx(spIn, MksServiceEnum.MKK_HC158_PROCESS_DIST_REMOVAL_FOR_BLOKAGE, IS_FOR_SGK);
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC158_PROCESS_DIST_REMOVAL_FOR_BLOKAGE)
	public SP processEDistressDistRemoval(SP inSP) throws KSPException {
		try {
			String processOid = inSP.getAsString(SP_PARAM_DIST_PROCESS_OID);
			String messageOid = inSP.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			Session session = HibernateUtil.getSession(EDistressDS);
			
			ESGKDistressProcess distProcess = session.get(ESGKDistressProcess.class, processOid);
			
			return processDistressRemovalForBlokage(distProcess, messageOid, IS_FOR_SGK);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
}