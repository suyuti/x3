/*
 * Created on 18.Haz.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.security;

import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.KAYIT_BULUNAMADI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.STATUS_ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRADE_AUTH;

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
 * @author osari
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.Security)
public class GU60 {

	@MksService(serviceName = MksServiceEnum.MKK_GU_PROCESS_GU60)
	public SP process(SP spIn) throws KSPException {
		boolean hasNoRecord = false;

		try {
			UnauthorizedMemberLogs unauthorizedLog;

			spIn.setServiceName(MksServiceEnum.AS_GET_UNAUTHORIZED_MBR_TRADE_AUTH);
			SP spOut = ServiceExecuter.execute(spIn);
			spIn.put(JOB_QUERY_SIZE, spOut.getSize(PARAM_KEY_MBR_ID_OID_LIST));

			for (int i = 0; i < spOut.getSize(PARAM_KEY_MBR_ID_OID_LIST); i++) {
				if (!hasNoRecord) 
					hasNoRecord = true;
				
				unauthorizedLog = new UnauthorizedMemberLogs();
				unauthorizedLog.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(spOut.getAsString(PARAM_KEY_MBR_ID_OID_LIST, i, PARAM_KEY_OP_DATE)));
				unauthorizedLog.setMbrIdOid(spOut.getAsString(PARAM_KEY_MBR_ID_OID_LIST, i, PARAM_KEY_MBR_ID_OID));
				unauthorizedLog.setAuthorizationType(PARAM_KEY_TRADE_AUTH);
				unauthorizedLog.setExplanation(spOut.getAsString(PARAM_KEY_MBR_ID_OID_LIST, i, PARAM_KEY_ISIN));
				unauthorizedLog.setRecordStatus(STATUS_ACTIVE);
				EntityUtil.saveOrUpdateEntity(unauthorizedLog);
			}

			if (!hasNoRecord) {
				unauthorizedLog = new UnauthorizedMemberLogs();
				unauthorizedLog.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(MKKDateTimeUtil.addDays(-1).toString()));
				unauthorizedLog.setMbrIdOid(null);
				unauthorizedLog.setAuthorizationType(PARAM_KEY_TRADE_AUTH);
				unauthorizedLog.setExplanation(KAYIT_BULUNAMADI);
				unauthorizedLog.setRecordStatus(STATUS_ACTIVE);
				
				EntityUtil.saveOrUpdateEntity(unauthorizedLog);
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}
}