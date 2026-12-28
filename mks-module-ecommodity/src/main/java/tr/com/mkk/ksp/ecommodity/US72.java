/**
 * 
 */
package tr.com.mkk.ksp.ecommodity;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;

@Component(name = MksComponent.Ecommodity)
public class US72 implements KSPConstants, USConstants {

	@MksService(serviceName = MksServiceEnum.US72_INSERT_ELUS_ISIN_BALANCE_NET_BATCH)
	public static SP process(SP spIn) throws KSPException {
		Connection connection = null;
		PreparedStatement deleteStatement = null;
		PreparedStatement insertStatement = null;
		try {
			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);

			Date tranformDate = new Date(MKKDateTimeUtil.addDays(-1).getTimeInMillies());
			
			// If exists delete old records for today
			deleteStatement = connection.prepareStatement("UPDATE ELUS_ISIN_BALANCE_NET SET RECORD_STATUS = 'D' WHERE TRANSFORM_DATE = ?");
			deleteStatement.setDate(1, tranformDate);
			deleteStatement.executeUpdate();

			// Insert records
			StringBuilder insertStatementBuilder = new StringBuilder();
			insertStatementBuilder.append("INSERT INTO ELUS_ISIN_BALANCE_NET (OBJID, CSD_ACC_ID_OID, ISIN_MIC_OID, SUB_ACC_OID, ADD_DEF_CODE_OID, AMOUNT, DEPO_DATE, TRANSFORM_DATE) ");
			insertStatementBuilder.append("SELECT SYS_GUID(), CSD_ACC_ID_OID, ISIN_MIC_OID, SUB_ACC_OID, ADD_DEF_CODE_OID, AMOUNT, DEPO_DATE, TRUNC (?) ");
			insertStatementBuilder.append("  FROM ELUS_ISIN_BALANCES ");
			insertStatementBuilder.append(" WHERE RECORD_STATUS = 'A' ");
			insertStatementBuilder.append("   AND AMOUNT > 0");

			insertStatement = connection.prepareStatement(insertStatementBuilder.toString());
			insertStatement.setDate(1, tranformDate);
			insertStatement.executeUpdate();

			spIn.put(KSPConstants.JOB_QUERY_SIZE, 2); // toplam 2 bulk işlem var

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(deleteStatement);
			JdbcUtil.close(insertStatement);
			JdbcUtil.close(connection);
		}

		return spIn;
	}
}