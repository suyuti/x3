/**
 * 
 */
package tr.com.mkk.ksp.ecommodity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;

/**
 * @author aaytar
 *
 */
@Component(name = MksComponent.Ecommodity)
public class US62 implements KSPConstants, USConstants {

	private US62() {}

	@MksService(serviceName = MksServiceEnum.US62_ELUS_PROCESS)
	public static SP process(SP spIn) throws KSPException {

		Connection conn = null;
		PreparedStatement pst = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		ResultSet resultNotIn = null;
		int orderSum = 0;
		StringBuilder queryBuilder;
		try {
			conn = JdbcUtil.getConnection(MKKDS);

			queryBuilder = new StringBuilder();
			queryBuilder.append(" SELECT isinMicOid");
			queryBuilder.append("   FROM ( SELECT SUM (b.balance) total, isin_mic_oid isinMicOid ");
			queryBuilder.append("            FROM balances b ");
			queryBuilder.append("           WHERE     b.is_last = 'E' ");
			queryBuilder.append("             AND b.isin_mic_oid IN ( SELECT ec.isin_mic_oid ");
			queryBuilder.append("                                       FROM ec_isin_detail ec ");
			queryBuilder.append("                                      WHERE ec.record_status = 'A' ");
			queryBuilder.append("                                        AND ec.last_deposit_date <= to_date(?,'yyyyMMdd')) ");
			queryBuilder.append("           GROUP BY  b.isin_mic_oid) ");
			queryBuilder.append("  WHERE total = 0 ");

			pstmt = conn.prepareStatement(queryBuilder.toString());
			pstmt.setString(1, new MKKDateTime(true).toDateString());
			result = pstmt.executeQuery();
			SP serviceSP = new SP();
			while (result.next()) {
				orderSum++;
				serviceSP.put(ISIN_MIC_OID, result.getString(1));
				serviceSP.put(MESSAGE_PARAM_MESSAGE_OID, spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID));
				serviceSP.setServiceName(MksServiceEnum.SERVICE_CREATE_UPDATE_ISIN_MIC_LOG);
				ServiceExecuter.execute(serviceSP);
			}

			queryBuilder = new StringBuilder();
			queryBuilder.append(" SELECT ec.isin_mic_oid ");
			queryBuilder.append("   FROM ec_isin_detail ec, isins_mics im ");
			queryBuilder.append("  WHERE     ec.record_status = 'A' ");
			queryBuilder.append("    AND ec.last_deposit_date <= TO_DATE (?, 'yyyyMMdd') ");
			queryBuilder.append("    AND im.objid = ec.isin_mic_oid ");
			queryBuilder.append("    AND im.sec_stat = 'Y' ");
			queryBuilder.append("    AND ec.isin_mic_oid NOT IN (SELECT isin_mic_oid FROM balances) ");

			pst = conn.prepareStatement(queryBuilder.toString());
			pst.setString(1, new MKKDateTime(true).toDateString());
			resultNotIn = pst.executeQuery();
			while (resultNotIn.next()) {
				orderSum++;

				serviceSP.put(ISIN_MIC_OID, resultNotIn.getString(1));
				serviceSP.put(MESSAGE_PARAM_MESSAGE_OID, spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID));
				serviceSP.setServiceName(MksServiceEnum.SERVICE_CREATE_UPDATE_ISIN_MIC_LOG);
				ServiceExecuter.execute(serviceSP);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(pst);
			JdbcUtil.close(resultNotIn);
			JdbcUtil.closeAll(conn, pstmt, result);
			spIn.put(JOB_QUERY_SIZE, orderSum);
		}

		return spIn;
	}

}
