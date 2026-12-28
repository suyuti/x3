package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACTIVE_PASSIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_MSG_FUNC_STATUS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_TEMPLATES_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ROWS_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_STATU;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.orm.CSVTemplate;
import tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction;
import tr.com.mkk.ksp.common.csv.orm.CsvMsgFunctionStatus;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Management)
public class CsvStatusApprove implements ErrorConstants, KSPConstants {

	/**
	 * SERVICE_NAME: ELUS_US44_CREATE_EC_EXCH_CONTRACTS_DEPOSITORY
	 * 
	 * @param spin
	 * @return spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MANAGEMENT_UPDATE_CSV_MSG_FUNC_STATUS)
	public SP updateCsvMsgFuncStatus(SP spIn) throws KSPException {
		SP spOut = new SP();
		String csvMsgFuncStatusOid = spIn.getAsString(PARAM_KEY_CSV_MSG_FUNC_STATUS_OID);
		String csvMsgFunctionOid = spIn.getAsString(PARAM_KEY_CSV_MSG_FUNCTION_OID);
		String csvTemplatesOid = spIn.getAsString(PARAM_KEY_CSV_TEMPLATES_OID);
		String maxRowsParamStr = spIn.getAsString(PARAM_KEY_MAX_ROWS_PARAM);
		String activePasive = spIn.getAsString(PARAM_KEY_ACTIVE_PASSIVE);
		String msgOid = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
		String processStatu = spIn.getAsString(PARAM_KEY_PROCESS_STATU);

		activePasive = activePasive.equals(PURPOSE_AKTIF) ? ACTIVE : PASSIVE;
		BigDecimal maxRowsParam = !StringUtils.isEmpty(maxRowsParamStr) ? new BigDecimal(maxRowsParamStr) : null;

		try {

			Session session = HibernateUtil.getSession();
			CsvMsgFunctionStatus csvMsgFuncStatusOld = session.get(CsvMsgFunctionStatus.class, csvMsgFuncStatusOid);
			
			if(StringUtils.equals(csvMsgFuncStatusOld.getOpStat(), DEGISIKLIK_GIRIS) && !StringUtils.equals(csvMsgFuncStatusOld.getOpType(), NORMAL))
				throw new KSPException(ErrorConstants.YT115_errorCode, "Onay yapılacak kaydın durumu 'GR' ve durumu Aktif olmalıdır.");
			
			CsvMsgFunctionStatus csvMsgFuncStatusNew = new CsvMsgFunctionStatus();

			if (StringUtils.equals(processStatu, PARAM_KEY_ADD)) {

				csvMsgFuncStatusNew.setOpStat(DEGISIKLIK_ONAY);

				CsvMsgFunction csvMsgFunction = session.get(CsvMsgFunction.class, csvMsgFunctionOid);
				csvMsgFunction.setStatus(activePasive);
				session.saveOrUpdate(csvMsgFunction);

				CSVTemplate csvTemplate = session.get(CSVTemplate.class, csvTemplatesOid);
				csvTemplate.setMaxRowNumberParam(maxRowsParam);
				session.saveOrUpdate(csvTemplate);
			}
			else if (StringUtils.equals(processStatu, PARAM_KEY_CANCEL)) {
				csvMsgFuncStatusNew.setOpStat(DEGISIKLIK_IPTAL);
			}
			csvMsgFuncStatusNew.setCsvMsgFunctionOid(csvMsgFunctionOid);
			csvMsgFuncStatusNew.setMsgIdOid(msgOid);
			csvMsgFuncStatusNew.setNewMaxRowNumberParam(maxRowsParam);
			csvMsgFuncStatusNew.setOldMaxRowNumberParam(csvMsgFuncStatusOld.getNewMaxRowNumberParam());
			csvMsgFuncStatusNew.setNewStatus(activePasive);
			csvMsgFuncStatusNew.setOldStatus(csvMsgFuncStatusOld.getNewStatus());
			csvMsgFuncStatusNew.setOpType(NORMAL);
			session.saveOrUpdate(csvMsgFuncStatusNew);

			csvMsgFuncStatusOld.setOpType(KAPALI);
			session.saveOrUpdate(csvMsgFuncStatusOld);
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}
