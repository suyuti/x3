package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Management)
public class CsvOperations implements ManagementConstants {
	
	@MksService(serviceName = MksServiceEnum.MANAGEMENT_ACTIVATE_ALL_CSV_FUNCTIONS)
	public SP activateAllCsvFunctions(SP spIn) throws KSPException {
		return updateCsvFunctionsStatus(KSPConstants.ACTIVE);
	}

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_PASSIVATE_ALL_CSV_FUNCTIONS)
	public SP passivateAllCsvFunctions(SP spIn) throws KSPException {
		return updateCsvFunctionsStatus(KSPConstants.PASSIVE);
	}

	public SP updateCsvFunctionsStatus(String status) throws KSPException {
		try {
			String msgFunctions      = CacheUtil.getGeneralParamValue(GENERAL_PARAM_CSV_STATUS_UPDATE_MSG_FUNCTIONS, "");
			String[] msgFunctionList = msgFunctions.split(KSPConstants.GENERAL_PARAM_DELIMITER);

			Session session = HibernateUtil.getSession();

			StringBuilder updateStmtBuilder = new StringBuilder();
			updateStmtBuilder.append("update CsvMsgFunction cmf    ");
			updateStmtBuilder.append("   set status = :status      ");
			updateStmtBuilder.append(" where cmf.recordStatus = 'A'");
			
			if (!msgFunctions.isEmpty()) {
				updateStmtBuilder.append(" and cmf.objid in (select cmf2.objid from CsvMsgFunction cmf2, MsgFunction mf ");
				updateStmtBuilder.append("                    where cmf2.msgFunctionOid  = mf.objid ");
				updateStmtBuilder.append("                      and mf.msgFunction not in (:msgFunctionList) )");
			}

			Query<?> updateStmt = session.createQuery(updateStmtBuilder.toString());
			updateStmt.setParameter(QUERY_PARAM_STATUS, status);
			if (!msgFunctions.isEmpty())
				updateStmt.setParameterList(QUERY_PARAM_MSG_FUNCTION_LIST, msgFunctionList);

			int updatedRecordCount = updateStmt.executeUpdate();

			MkkLogger.log(MkkLevel.INFO, String.format("updateCsvFunctionsStatus >> %d records updated to %s", updatedRecordCount, (status.equals(KSPConstants.ACTIVE) ? "Active" : "Passive")));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}