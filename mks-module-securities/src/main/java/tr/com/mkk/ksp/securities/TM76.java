package tr.com.mkk.ksp.securities;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.presentation.aurora.RP055;

@Component(name = MksComponent.Securities)
public class TM76 {
	/*
	 * TM76_RP055_BATCH_PROCESS
	 * 
	 * @param spIn
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TM76_RP055_BATCH_PROCESS)
	public SP putRP055toTakasbankFtp(SP spIn) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		int orderSum = 0;
		StringBuilder buffer = new StringBuilder();

		try {
			RP055 report = new RP055();
			SP reportSqlSp = report.generateSQLString(new CSBag().put("IS_TM76", "T"));
			String query = reportSqlSp.getAsString("SQL_STR");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(query);
			result = pstmt.executeQuery();

			while (result.next()) {
				orderSum++;
				for (int i = 1, COLUMN_COUNT = 15; i <= COLUMN_COUNT; i++) {
					buffer.append(StringUtils.defaultString(result.getString(i)))
							.append(i == COLUMN_COUNT ? KSPConstants.CSV_LINE_SEPARATOR : KSPConstants.CSV_DELIMITER_SEMICOLON);
				}
			}

			String fileName = new MKKDateTime(true).toDateString() + "2000.csv";
			FileUtil.writeTextToFile(fileName, buffer.toString(), null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_TAKASBANK_SITE_RP055_TM76_PTH, fileName);

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		
		return spIn;
	}
}