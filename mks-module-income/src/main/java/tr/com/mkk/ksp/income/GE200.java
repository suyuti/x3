package tr.com.mkk.ksp.income;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.COMM_TYPE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.FUNCTION_CODE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.OP_STAT_IP;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.OP_STAT_ON;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.STORAGE_PERIOD;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.VALOR_TAR;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.SELECTION;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.COMM_TYPE_ACCOUNT;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.COMM_TYPE_MEMBER;

import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.orm.IncomeCommReportEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Income)
public class GE200 implements KSPConstants{
	
	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_SAVE_COMM_REPORT_ENTRY)
	public SP saveCommEntry(SP spIn) throws KSPException{
		SP spOut = new SP();
		
		try {
			String messageOid 	 = spIn.get(MESSAGE_PARAM_MESSAGE_OID).toString();
			String storagePeriod = spIn.get(STORAGE_PERIOD).toString();
			String funcCode 	 = spIn.get(FUNCTION_CODE).toString();
			String commType 	 = spIn.get(COMM_TYPE).toString();
			
			
			IncomeCommReportEntry icre = new IncomeCommReportEntry();
			icre.setFuncCode(funcCode);
			icre.setCommType(commType);
			icre.setEntryMsgIdOid(messageOid);
			icre.setOpStat(OP_STAT_GIRIS);
			icre.setRecordStatus(STATUS_ACTIVE);
			
			if (commType.equals(COMM_TYPE_MEMBER))
				icre.setValorTar(storagePeriod);
			else if (commType.equals(COMM_TYPE_ACCOUNT))
				icre.setStoragePeriod(storagePeriod);
			
			EntityUtil.saveOrUpdateEntity(icre);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	
	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_UPDATE_FUNC_TYPE_APPROVE)
	public SP approveFuncType(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			
			Session session 	 = HibernateUtil.getSession();
			String messageOid 	 = spIn.get(MESSAGE_PARAM_MESSAGE_OID).toString();
			String commType 	 = spIn.get(COMM_TYPE).toString();
			String storagePeriod = "";
			String funcCode 	 = "";
			String objid 	 	 = "";
			

			for (int i = 0; i < spIn.getSize(PARAM_KEY_TABLE); i++) {
				if (spIn.get(PARAM_KEY_TABLE, i, SELECTION).toString().equals("1")) {
					storagePeriod = spIn.get(PARAM_KEY_TABLE, i, STORAGE_PERIOD).toString();
					funcCode      = spIn.get(PARAM_KEY_TABLE, i, FUNCTION_CODE).toString();
					objid         = spIn.get(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID).toString();
					
					updateOpstatAndRecordStatus(storagePeriod, funcCode ,commType);
					
					IncomeCommReportEntry incomeComm = session.get(IncomeCommReportEntry.class, objid);
					incomeComm.setOpStat(OP_STAT_ON);
					incomeComm.setAppMsgIdOid(messageOid);
					
					EntityUtil.saveOrUpdateEntity(incomeComm);
					
					MkkLogger.log(MkkLevel.INFO, String.format("updateIncomeCommReportEntry >> objid [ %s ] commReportEntry updated", objid));
				}
			}	
		}
		catch (Exception e){
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_UPDATE_FUNC_TYPE_CANCEL)
	public SP cancelFuncType(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			Session session 	= HibernateUtil.getSession();
			String messageOid 	= spIn.get(MESSAGE_PARAM_MESSAGE_OID).toString();
			String objid = "";
			
			for (int i = 0; i < spIn.getSize(PARAM_KEY_TABLE); i++) {
				if (spIn.get(PARAM_KEY_TABLE, i, SELECTION).toString().equals("1")) {
					objid = spIn.get(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID).toString();
					
					IncomeCommReportEntry incomeComm = session.get(IncomeCommReportEntry.class, objid);
					incomeComm.setOpStat(OP_STAT_IP);
					incomeComm.setAppMsgIdOid(messageOid);
					
					EntityUtil.saveOrUpdateEntity(incomeComm);
					
					MkkLogger.log(MkkLevel.INFO, String.format("cancelIncomeCommReportEntry >> objid [ %s ] commReportEntry canceled", objid));
				}
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
		
	}
	
	private static void updateOpstatAndRecordStatus(String storagePeriod, String funcCode, String commType) throws KSPException{
		try {
			String date = "";
			String table = "";
			
			if (commType.equals(COMM_TYPE_ACCOUNT)) {
				date = STORAGE_PERIOD;
				table = "ACCOUNTS_INCOME";
			}
			
			else if (commType.equals(COMM_TYPE_MEMBER)) {
				date = VALOR_TAR;
				table = "MKK_KURUM_DEVIR";
			}
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" UPDATE								");
			queryBuilder.append(			table 						 );
			queryBuilder.append(" SET RECORD_STATUS = 'D'				");
			queryBuilder.append(" WHERE									");
			queryBuilder.append(" 	RECORD_STATUS = 'A'					");
			queryBuilder.append("	AND " + date + " = :storagePeriod	");
			queryBuilder.append("	AND FUNC_CODE = :funcCode			");
			
			NativeQuery<?> updateRecordStatus = HibernateUtil.getSession().createNativeQuery(queryBuilder.toString());
			
			updateRecordStatus.setParameter(KSPQueryParameterConstants.QUERY_PARAM_STORAGE_PERIOD, storagePeriod);
			updateRecordStatus.setParameter(KSPQueryParameterConstants.QUERY_PARAM_FUNC_CODE, funcCode);
			updateRecordStatus.executeUpdate();
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}
