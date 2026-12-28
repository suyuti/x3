package tr.com.mkk.ksp.ecommodity;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Ecommodity)
public class US50 {

	private static final String CSV_SEPARATOR = ";";

	@MksService(serviceName = MksServiceEnum.ELUS_US50_GENERATE_TUBAS_BALANCE_FILE)
	public SP generateBalanceFile(SP spin) throws KSPException {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		int orderSum = 0;
		try {
			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT TO_CHAR(EBL.DEPO_DATE,'dd.MM.yyyy'), M.MBR_ID, AIM.MBR_ACC_NO, ");
			queryBuilder.append("       DECODE(INV.MERNIS, NULL ,INV.TAX_NO, INV.MERNIS) AS TCKN_VKN, INV.REGISTRY_NO, S.SUB_ACC_CODE, I.ISIN, SAD.ADD_DEF_CODE , EBL.AMOUNT, (?-EBL.DEPO_DATE) ");
			queryBuilder.append("  FROM ELUS_ISIN_BALANCES EBL, ");
			queryBuilder.append("       ACCS_IN_MBRS AIM, ");
			queryBuilder.append("       ACCOUNT_IDENTITIES AI, ");
			queryBuilder.append("       INVESTORS INV, ");
			queryBuilder.append("       SUB_ACCOUNTS S, ");
			queryBuilder.append("       MEMBERS M, ");
			queryBuilder.append("       ISINS_MICS IM, ");
			queryBuilder.append("       ISINS I, ");
			queryBuilder.append("       SEC_ADDITIONAL_DEFS SAD ");
			queryBuilder.append(" WHERE AIM.CSD_ACC_ID_OID 	= EBL.CSD_ACC_ID_OID ");
			queryBuilder.append("   AND M.OBJID 			= AIM.MBR_ID_OID ");
			queryBuilder.append("   AND I.OBJID 			= IM.ISIN_OID ");
			queryBuilder.append("   AND IM.OBJID 			= EBL.ISIN_MIC_OID ");
			queryBuilder.append("   AND S.OBJID 			= EBL.SUB_ACC_OID ");
			queryBuilder.append("   AND SAD.OBJID 			= EBL.ADD_DEF_CODE_OID ");
			queryBuilder.append("   AND AI.CSD_ACC_ID_OID 	= EBL.CSD_ACC_ID_OID ");
			queryBuilder.append("   AND AI.REGISTRY_NO_OID 	= INV.OBJID ");
			queryBuilder.append("   AND EBL.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND AIM.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND AI.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND INV.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND S.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND M.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND IM.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND I.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND SAD.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND SAD.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND S.SUB_ACC_CODE 		= ?");
			queryBuilder.append("   AND EBL.AMOUNT > 0  ");

			preparedStatement = connection.prepareStatement(queryBuilder.toString());
			preparedStatement.setDate(1, new Date(new MKKDateTime(true).getTimeInMillies()));
			preparedStatement.setString(2, KSPConstants.SERBEST);
			resultSet = preparedStatement.executeQuery();

			StringBuilder reportBuilder = new StringBuilder();
			String reportDate = MKKDateTimeUtil.formatAsDateDot();
			while (resultSet.next()) {
				orderSum++;
				reportBuilder.append(reportDate).append(CSV_SEPARATOR); // Rapor Tarihi
				reportBuilder.append(resultSet.getString(1)).append(CSV_SEPARATOR); // İhraç Tarihi
				reportBuilder.append(resultSet.getString(2)).append(CSV_SEPARATOR); // Üye
				reportBuilder.append(resultSet.getString(3)).append(CSV_SEPARATOR); // Hesap
				reportBuilder.append(resultSet.getString(4)).append(CSV_SEPARATOR); // TCKN/VKN
				reportBuilder.append(resultSet.getString(5)).append(CSV_SEPARATOR); // Sicil
				reportBuilder.append(resultSet.getString(6)).append(CSV_SEPARATOR); // Althesap
				reportBuilder.append(resultSet.getString(7)).append(CSV_SEPARATOR); // ISIN
				reportBuilder.append(resultSet.getString(8)).append(CSV_SEPARATOR); // Ek Tanım
				reportBuilder.append(resultSet.getString(9)).append(CSV_SEPARATOR); // Miktar
				reportBuilder.append(((BigDecimal)resultSet.getObject(10)).intValue()); // Depo Gün Sayısı
				reportBuilder.append("\r\n");
			}

			String fileName = MKKDateTimeUtil.formatDateTime(MKKDateTimeFormat.MKKDateWithHourMinUnderscore).concat("_RP373.csv");

			FileUtil.writeTextToFile(fileName, reportBuilder.toString(), null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_ELUS_UIB_BALANCE, fileName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(connection, preparedStatement, resultSet);
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return new SP();
	}
}
