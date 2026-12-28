/*
 * Created on 18.Haz.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.security;

import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.KAYIT_BULUNAMADI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.PUBLIC_OFFERING_AUTH;
import static tr.com.mkk.ksp.common.intface.KSPConstants.STATUS_ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTHORIZATION_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXPLANATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;

import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.security.orm.UnauthorizedMemberLogs;

/**
 * @author otortop
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.Security)
public class GU61 {

	@MksService(serviceName = MksServiceEnum.MKK_GU_PROCESS_GU61)
	public SP process(SP spIn) throws KSPException {

		boolean hasNoRecord = false;
		int orderSum = 0;
		
		try {
			UnauthorizedMemberLogs unauthorizedLog;
			
			spIn.setServiceName(MksServiceEnum.INSTRUCTION_FIND_PUBLIC_OFFERING_AUTH_FOR_INST);
			SP spOut = ServiceExecuter.execute(spIn);
			for (int i = 0; i < spOut.getSize(PARAM_KEY_TABLE); i++) {
				orderSum++;
				if (!hasNoRecord) 
					hasNoRecord = true;
				
				unauthorizedLog = new UnauthorizedMemberLogs();
				unauthorizedLog.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_OP_DATE)));
				unauthorizedLog.setMbrIdOid(spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID_OID));
				unauthorizedLog.setAuthorizationType(spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_AUTHORIZATION_TYPE));
				unauthorizedLog.setExplanation(spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_EXPLANATION));
				unauthorizedLog.setRecordStatus(STATUS_ACTIVE);
				EntityUtil.saveOrUpdateEntity(unauthorizedLog);
			}

			spIn.setServiceName(MksServiceEnum.TRANSFER_FIND_PUBLIC_OFFERING_AUTH_FOR_TRANSFER);
			spOut = ServiceExecuter.execute(spIn);

			for (int i = 0; i < spOut.getSize(PARAM_KEY_TABLE); i++) {
				orderSum++;
				
				if (!hasNoRecord) 
					hasNoRecord = true;
				
				unauthorizedLog = new UnauthorizedMemberLogs();
				unauthorizedLog.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_OP_DATE)));
				unauthorizedLog.setMbrIdOid(spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID_OID));
				unauthorizedLog.setAuthorizationType(spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_AUTHORIZATION_TYPE));
				unauthorizedLog.setExplanation(spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_EXPLANATION));
				unauthorizedLog.setRecordStatus(STATUS_ACTIVE);
				EntityUtil.saveOrUpdateEntity(unauthorizedLog);
			}

			if (!hasNoRecord) {
				unauthorizedLog = new UnauthorizedMemberLogs();
				unauthorizedLog.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(MKKDateTimeUtil.addDays(-1).toString()));
				unauthorizedLog.setMbrIdOid(null);
				unauthorizedLog.setAuthorizationType(PUBLIC_OFFERING_AUTH);
				unauthorizedLog.setExplanation(KAYIT_BULUNAMADI);
				unauthorizedLog.setRecordStatus(STATUS_ACTIVE);
				EntityUtil.saveOrUpdateEntity(unauthorizedLog);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(JOB_QUERY_SIZE, orderSum);
		}
		return spIn;
	}
}