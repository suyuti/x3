/*
 * Created on 18.Haz.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.security;

import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.KAYIT_BULUNAMADI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MARGIN_TRADING_PERM;
import static tr.com.mkk.ksp.common.intface.KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_AKTARIM_TALIMATI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_TRANSFER_TALIMATI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.STATUS_ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTHORIZATION_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIRECTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXPLANATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INSTRUCTION_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_MIC_DEF_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSACTION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;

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
public class GU63 {

	@MksService(serviceName = MksServiceEnum.MKK_GU_PROCESS_GU63)
	public SP process(SP spIn) throws KSPException {
		SP spOut = null;
		SP mbrSp = new SP();
		boolean hasNoRecord = false;
		int orderSum = 0;
		try {
			UnauthorizedMemberLogs unauthorizedLog;
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_IN_MBR_MIC_DEFS_BY_AUTH_TYPE);
			mbrSp.put(PARAM_KEY_AUTH_TYPE, MARGIN_TRADING_PERM);
			mbrSp = ServiceExecuter.execute(mbrSp);

			for (int i = 0; i < mbrSp.getSize(PARAM_KEY_MBR_MIC_DEF_LIST); i++) {
				orderSum++;
				String mbrIdOid = mbrSp.getAsString(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_MBR_ID_OID);
				spIn.setServiceName(MksServiceEnum.MKK_RT_PL_ENTRY_EXPLANATION_BY_MBROID);
				spIn.put(PARAM_KEY_TYPE, PARAM_KEY_SENDER);
				spIn.put(PARAM_KEY_MBR_ID_OID, mbrIdOid);
				spOut = ServiceExecuter.execute(spIn);
				boolean hasRecord = false;
				if (!spOut.isEmpty()) {
					if (!hasNoRecord) 
						hasNoRecord = true;
					
					unauthorizedLog = new UnauthorizedMemberLogs();
					unauthorizedLog.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(spOut.getAsString(PARAM_KEY_OP_DATE)));
					unauthorizedLog.setMbrIdOid(mbrIdOid);
					unauthorizedLog.setAuthorizationType(spOut.getAsString(PARAM_KEY_AUTHORIZATION_TYPE));
					unauthorizedLog.setExplanation(spOut.getAsString(PARAM_KEY_EXPLANATION));
					unauthorizedLog.setRecordStatus(STATUS_ACTIVE);
					EntityUtil.saveOrUpdateEntity(unauthorizedLog);
					hasRecord = true;
				}
				spIn.setServiceName(MksServiceEnum.MKK_RT_PL_ENTRY_EXPLANATION_BY_MBROID);
				spIn.put(PARAM_KEY_TYPE, PARAM_KEY_RECEIVER);
				spIn.put(PARAM_KEY_MBR_ID_OID, mbrIdOid);
				spOut = ServiceExecuter.execute(spIn);
				if (!spOut.isEmpty() && !hasRecord) {
					if (!hasNoRecord) 
						hasNoRecord = true;
					
					unauthorizedLog = new UnauthorizedMemberLogs();
					unauthorizedLog.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(spOut.getAsString(PARAM_KEY_OP_DATE)));
					unauthorizedLog.setMbrIdOid(mbrIdOid);
					unauthorizedLog.setAuthorizationType(spOut.getAsString(PARAM_KEY_AUTHORIZATION_TYPE));
					unauthorizedLog.setExplanation(spOut.getAsString(PARAM_KEY_EXPLANATION));
					unauthorizedLog.setRecordStatus(STATUS_ACTIVE);
					EntityUtil.saveOrUpdateEntity(unauthorizedLog);
				}
			}

			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_IN_MBR_MIC_DEFS_BY_AUTH_TYPE);
			mbrSp.put(PARAM_KEY_AUTH_TYPE, MARGIN_TRADING_PERM);
			mbrSp = ServiceExecuter.execute(mbrSp);

			for (int i = 0; i < mbrSp.getSize(PARAM_KEY_MBR_MIC_DEF_LIST); i++) {
				orderSum++;
				String mbrIdOid = mbrSp.getAsString(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_MBR_ID_OID);
				spIn.setServiceName(MksServiceEnum.INSTRUCTION_MEMBER_HAS_ANY_TRANSACTION);
				spIn.put(PARAM_KEY_DIRECTION, PARAM_KEY_SENDER);
				spIn.put(PARAM_KEY_MBR_ID_OID, mbrIdOid);
				spIn.put(PARAM_KEY_INSTRUCTION_CODE, ODUNC_HISSE_SENEDI_PIYASASI_TRANSFER_TALIMATI);
				spIn.put(PARAM_KEY_TRANSACTION_DATE, MKKDateTimeUtil.addDays(-1).toString());
				spOut = ServiceExecuter.execute(spIn);
				boolean hasRecord = false;
				if (!spOut.isEmpty()) {
					if (!hasNoRecord)
						hasNoRecord = true;
					unauthorizedLog = new UnauthorizedMemberLogs();
					unauthorizedLog.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(MKKDateTimeUtil.addDays(-1).toString()));
					unauthorizedLog.setMbrIdOid(mbrIdOid);
					unauthorizedLog.setAuthorizationType(MARGIN_TRADING_PERM);
					unauthorizedLog.setExplanation(ODUNC_HISSE_SENEDI_PIYASASI_TRANSFER_TALIMATI + "/" + spOut.getAsString(PARAM_KEY_ISIN));
					unauthorizedLog.setRecordStatus(STATUS_ACTIVE);
					EntityUtil.saveOrUpdateEntity(unauthorizedLog);
					hasRecord = true;
				}
				spIn.setServiceName(MksServiceEnum.INSTRUCTION_MEMBER_HAS_ANY_TRANSACTION);
				spIn.put(PARAM_KEY_DIRECTION, PARAM_KEY_RECEIVER);
				spIn.put(PARAM_KEY_INSTRUCTION_CODE, ODUNC_HISSE_SENEDI_PIYASASI_AKTARIM_TALIMATI);
				spOut = ServiceExecuter.execute(spIn);
				if (!spOut.isEmpty() && !hasRecord) {
					if (!hasNoRecord)
						hasNoRecord = true;
					unauthorizedLog = new UnauthorizedMemberLogs();
					unauthorizedLog.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(MKKDateTimeUtil.addDays(-1).toString()));
					unauthorizedLog.setMbrIdOid(mbrIdOid);
					unauthorizedLog.setAuthorizationType(MARGIN_TRADING_PERM);
					unauthorizedLog.setExplanation(ODUNC_HISSE_SENEDI_PIYASASI_AKTARIM_TALIMATI + "/" + spOut.getAsString(PARAM_KEY_ISIN));
					unauthorizedLog.setRecordStatus(STATUS_ACTIVE);
					EntityUtil.saveOrUpdateEntity(unauthorizedLog);
				}
			}
			if (!hasNoRecord) {
				unauthorizedLog = new UnauthorizedMemberLogs();
				unauthorizedLog.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(MKKDateTimeUtil.addDays(-1).toString()));
				unauthorizedLog.setMbrIdOid(null);
				unauthorizedLog.setAuthorizationType(MARGIN_TRADING_PERM);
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