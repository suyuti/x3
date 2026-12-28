package tr.com.mkk.ksp.security;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.security.internal.SecurityUtil;


/**
 * @author abesler
 *
 */
@Component(name = MksComponent.Security)
public class GU86 implements KSPConstants {

	private static final String GENERAL_PARAM_GU86_NOT_INCL_INST_CODE = "GU86_NOT_INCL_INST_CODE";

	/**
	 * GU86 transactions ile eşleşen balance log kayıtları kontrol batch'i
	 * 
	 * @param spIn
	 * @return spOut Service Name = "XB_GU86_BALANCE_CONTROL_BATCH"
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.XB_GU86_BALANCE_CONTROL_BATCH)
	public SP process_GU86_BALANCE_CONTROL_BATCH(SP spin) throws KSPException {

		MKKDateTime startDate = new MKKDateTime(true);
		MKKDateTime startTime = new MKKDateTime(false);
		MKKDateTime endTime = null;
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet rs = null;

		SP spOut = new SP();
		try {

			StringBuilder sb = new StringBuilder();
			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);

			// Generate excluded InstCodeOids
			String excludeInstCodeStr = CacheUtil.getGeneralParamValue(GENERAL_PARAM_GU86_NOT_INCL_INST_CODE, KSPConstants.ELUS_KIYMET_BAKIYESININ_CIKIS_TALIMATI);
			String[] excludeInstCodes = excludeInstCodeStr.split(",");

			StringBuilder excludeInstCodeBuilder = new StringBuilder(" AND INST.INST_CODE_OID NOT IN (");
			InstructionCode instCode;
			for (String excludeInstCode : excludeInstCodes) {
				instCode = new InstructionCodeModel().findByInstCode(excludeInstCode);
				if (instCode != null) {
					excludeInstCodeBuilder.append("'");
					excludeInstCodeBuilder.append(instCode.getObjid());
					excludeInstCodeBuilder.append("',");
				}
			}

			String excludeInstCodeSqlPart = StringUtils.removeEnd(excludeInstCodeBuilder.toString(), ",").concat(")");

			if (!spin.existsKey("SAAT_ONCE_CALISTIR")) {
				sb.append("  SELECT INST.OBJID AS INST_OID, ");
				sb.append("    INST.FROM_MBR_ID_OID AS MBR_ID_OID, ");
				sb.append("    INST.FROM_CSD_ACC_ID_OID AS CSD_ACC_ID_OID, ");
				sb.append("    INST.TO_CSD_ACC_ID_OID AS INV_ACC_ID_OID, ");
				sb.append("    INST.ISIN_MIC_OID AS ISIN_MIC_OID, ");
				sb.append("    INST.ADD_DEF_CODE_OID AS ADD_DEF_CODE_OID, ");
				sb.append("    INST.MSG_ID_OID AS MSG_ID_OID, ");
				sb.append("    (SELECT INST_CODE FROM INST_CODES I WHERE INST.INST_CODE_OID = I.OBJID AND I.RECORD_STATUS = 'A') AS INST_CODE, ");
				sb.append("    INST.AMOUNT AS AMOUNT, ");
				sb.append("    'INCREASE' AS I_D ");
				sb.append("    FROM INSTRUCTIONS INST, EC_ISIN_DETAIL EC  ");
				sb.append("   WHERE INST.RECORD_STATUS = 'A' ");
				sb.append("     AND INST.VL_END_DATE = TO_DATE(?,'YYYYMMDD')");
				sb.append("     AND EC.ISIN_MIC_OID = INST.ISIN_MIC_OID ");
				sb.append("     AND EC.RECORD_STATUS = 'A' ");
				sb.append("     AND INST.TO_CSD_ACC_ID_OID IS NOT NULL");
				sb.append("     AND INST.INST_STAT NOT IN ('IT','IK','AN','BB') ");
				sb.append("     AND NOT EXISTS ");
				sb.append("               (SELECT 1  ");
				sb.append("                  FROM ELUS_ISIN_BALANCE_ENTRIES BALLOG  ");
				sb.append("                 WHERE BALLOG.INST_OID = INST.OBJID  ");
				sb.append("                   AND BALLOG.RECORD_STATUS = 'A' ");
				sb.append("                   AND OP_TYPE = 'I') ");
				sb.append(excludeInstCodeSqlPart);
				sb.append("  UNION      ");
				sb.append("  SELECT INST.OBJID AS INST_OID, ");
				sb.append("    INST.FROM_MBR_ID_OID AS MBR_ID_OID, ");
				sb.append("    INST.FROM_CSD_ACC_ID_OID AS CSD_ACC_ID_OID, ");
				sb.append("    INST.TO_CSD_ACC_ID_OID AS INV_ACC_ID_OID, ");
				sb.append("    INST.ISIN_MIC_OID AS ISIN_MIC_OID, ");
				sb.append("    INST.ADD_DEF_CODE_OID AS ADD_DEF_CODE_OID, ");
				sb.append("    INST.MSG_ID_OID AS MSG_ID_OID, ");
				sb.append("    (SELECT INST_CODE FROM INST_CODES I WHERE INST.INST_CODE_OID = I.OBJID AND I.RECORD_STATUS = 'A') AS INST_CODE, ");
				sb.append("    INST.AMOUNT AS AMOUNT, ");
				sb.append("    'DECREASE' AS I_D ");
				sb.append("    FROM INSTRUCTIONS INST,  EC_ISIN_DETAIL EC ");
				sb.append("   WHERE INST.RECORD_STATUS = 'A' ");
				sb.append("     AND INST.VL_END_DATE = TO_DATE(?,'YYYYMMDD') ");
				sb.append("     AND EC.ISIN_MIC_OID = INST.ISIN_MIC_OID ");
				sb.append("     AND EC.RECORD_STATUS = 'A' ");
				sb.append("     AND INST.FROM_CSD_ACC_ID_OID IS NOT NULL");
				sb.append("     AND INST.INST_STAT NOT IN ('IT','IK','AN','BB') ");
				sb.append("     AND NOT EXISTS ");
				sb.append("               (SELECT 1 ");
				sb.append("                  FROM ELUS_ISIN_BALANCE_ENTRIES BALLOG  ");
				sb.append("                 WHERE BALLOG.INST_OID = INST.OBJID ");
				sb.append("                   AND BALLOG.RECORD_STATUS = 'A' ");
				sb.append("                   AND OP_TYPE = 'D') ");
				sb.append(excludeInstCodeSqlPart);

				pStatement = connection.prepareStatement(sb.toString());

				if (spin.existsKey("ANLIK_CALISTIR") && spin.getAsString("ANLIK_CALISTIR") == "E") {
					Date date = new MKKDateTime().getDateTime();
					java.sql.Date sqlDate = convertUtilToSql(date);
					pStatement.setDate(1, sqlDate);
				}
				else {
					pStatement.setString(1, startDate.toDateString());
					pStatement.setString(2, startDate.toDateString());
				}
			}
			else {
				sb.append("  SELECT INST.OBJID AS INST_OID, ");
				sb.append("    INST.FROM_MBR_ID_OID AS MBR_ID_OID, ");
				sb.append("    INST.FROM_CSD_ACC_ID_OID AS CSD_ACC_ID_OID, ");
				sb.append("    INST.TO_CSD_ACC_ID_OID AS INV_ACC_ID_OID, ");
				sb.append("    INST.ISIN_MIC_OID AS ISIN_MIC_OID, ");
				sb.append("    INST.ADD_DEF_CODE_OID AS ADD_DEF_CODE_OID, ");
				sb.append("    INST.MSG_ID_OID AS MSG_ID_OID, ");
				sb.append("    (SELECT INST_CODE FROM INST_CODES I WHERE INST.INST_CODE_OID = I.OBJID AND I.RECORD_STATUS = 'A') AS INST_CODE, ");
				sb.append("    INST.AMOUNT AS AMOUNT, ");
				sb.append("    'INCREASE' AS I_D ");
				sb.append("    FROM INSTRUCTIONS INST, TRANSACTIONS TRAN, EC_ISIN_DETAIL EC ");
				sb.append("   WHERE INST.RECORD_STATUS = 'A' ");
				sb.append("     AND to_date(to_char(TRAN.transaction_date,'yyyymmdd')||TRAN.transaction_time, 'yyyymmddhh24miss') >= TO_DATE( ?, 'yyyymmddhh24miss') - ?/24 ");
				sb.append("     AND TRAN.INST_OID = INST.OBJID ");
				sb.append("     AND EC.ISIN_MIC_OID = INST.ISIN_MIC_OID ");
				sb.append("     AND EC.RECORD_STATUS = 'A' ");
				sb.append("     AND INST.TO_CSD_ACC_ID_OID IS NOT NULL");
				sb.append("     AND INST.INST_STAT NOT IN ('IT','IK','AN','BB') ");
				sb.append("     AND NOT EXISTS ");
				sb.append("               (SELECT 1 ");
				sb.append("                  FROM ELUS_ISIN_BALANCE_ENTRIES BALLOG ");
				sb.append("                 WHERE BALLOG.INST_OID = INST.OBJID ");
				sb.append("                   AND BALLOG.RECORD_STATUS = 'A' ");
				sb.append("                   AND OP_TYPE = 'I') ");
				sb.append(excludeInstCodeSqlPart);
				sb.append("  UNION      ");
				sb.append("  SELECT INST.OBJID AS INST_OID, ");
				sb.append("    INST.FROM_MBR_ID_OID AS MBR_ID_OID, ");
				sb.append("    INST.FROM_CSD_ACC_ID_OID AS CSD_ACC_ID_OID, ");
				sb.append("    INST.TO_CSD_ACC_ID_OID AS INV_ACC_ID_OID, ");
				sb.append("    INST.ISIN_MIC_OID AS ISIN_MIC_OID, ");
				sb.append("    INST.ADD_DEF_CODE_OID AS ADD_DEF_CODE_OID, ");
				sb.append("    INST.MSG_ID_OID AS MSG_ID_OID, ");
				sb.append("    (SELECT INST_CODE FROM INST_CODES I WHERE INST.INST_CODE_OID = I.OBJID AND I.RECORD_STATUS = 'A') AS INST_CODE, ");
				sb.append("    INST.AMOUNT AS AMOUNT, ");
				sb.append("    'DECREASE' AS I_D ");
				sb.append("    FROM INSTRUCTIONS INST, TRANSACTIONS TRAN, EC_ISIN_DETAIL EC ");
				sb.append("   WHERE INST.RECORD_STATUS = 'A' ");
				sb.append("     AND TRAN.RECORD_STATUS = 'A' ");
				sb.append("     AND to_date(to_char(TRAN.transaction_date,'yyyymmdd')||TRAN.transaction_time, 'yyyymmddhh24miss') >= TO_DATE( ?, 'yyyymmddhh24miss') - ?/24 ");
				sb.append("     AND TRAN.INST_OID = INST.OBJID ");
				sb.append("     AND EC.ISIN_MIC_OID = INST.ISIN_MIC_OID ");
				sb.append("     AND EC.RECORD_STATUS = 'A' ");
				sb.append("     AND INST.FROM_CSD_ACC_ID_OID IS NOT NULL");
				sb.append("     AND INST.INST_STAT NOT IN ('IT','IK','AN','BB') ");
				sb.append("     AND NOT EXISTS ");
				sb.append("               (SELECT 1 ");
				sb.append("                  FROM ELUS_ISIN_BALANCE_ENTRIES BALLOG  ");
				sb.append("                 WHERE BALLOG.INST_OID = INST.OBJID ");
				sb.append("                   AND BALLOG.RECORD_STATUS = 'A' ");
				sb.append("                   AND OP_TYPE = 'D') ");
				sb.append(excludeInstCodeSqlPart);

				pStatement = connection.prepareStatement(sb.toString());
				int hour = Integer.parseInt(spin.getAsString("SAAT_ONCE_CALISTIR"));
				Date ddate = new MKKDateTime().getDateTime();
				String ddate2 = MKKDateTimeUtil.formatAsMKKDateTime(ddate);
				pStatement.setString(1, ddate2);
				pStatement.setInt(2, hour);
				pStatement.setString(3, ddate2);
				pStatement.setInt(4, hour);
			}

			rs = pStatement.executeQuery();

			endTime = new MKKDateTime(false);

			SP spTemp = new SP();
			int index = 0;

			// Hatalı kayıt olup olmamasına göre INST_COMPARISION tablosuna
			// kayıt atılır
			while (rs.next()) {
				spTemp.put("BATCH_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				spTemp.put("OP_DATE", startDate.toString() + startTime.toString());
				spTemp.put("MODULE_NAME", "GU86");

				spTemp.put("MSG_ID_OID", rs.getString("MSG_ID_OID"));
				spTemp.put("SDR_MBR_ID_OID", rs.getString("MBR_ID_OID"));
				spTemp.put("SDR_ACC_ID_OID", rs.getString("CSD_ACC_ID_OID"));
				spTemp.put("SDR_SUBACC_CODE_OID", "");
				spTemp.put("RCV_MBR_ID_OID", "");
				spTemp.put("RCV_ACC_ID_OID", rs.getString("INV_ACC_ID_OID"));
				spTemp.put("RCV_SUBACC_CODE_OID", "");
				spTemp.put("ISIN_MIC_OID", rs.getString("ISIN_MIC_OID"));
				spTemp.put("ADD_DEF_CODE_OID", rs.getString("ADD_DEF_CODE_OID"));
				spTemp.put("AMOUNT", rs.getString("AMOUNT"));
				spTemp.put("EXPLANATION", rs.getString("INST_CODE") + " instCode için Entry kaydi bulunmamaktadır");
				spTemp.put("OP_DETAIL", rs.getString("INST_OID") + " objid li talimat için Entry tablosunda " + rs.getString("I_D") + " kaydı bulunmamaktadır");

				spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				spOut = ServiceExecuter.executeInNewTx(spTemp);
				index++;

				spTemp.clear();
			}
			if (index == 0) {
				spTemp.put("BATCH_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				spTemp.put("OP_DATE", startDate.toString() + startTime.toString());
				spTemp.put("MODULE_NAME", "GU86");
				spTemp.put("EXPLANATION", "Fark Yoktur. Prosedur baslangic zamani:" + startTime.toTimeString(":") + " - Prosedur bitis zamani:" + endTime.toTimeString(":"));
				spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				spOut = ServiceExecuter.executeInNewTx(spTemp);
			}

			spin.put(KSPConstants.JOB_QUERY_SIZE, index);

			SecurityUtil.call_NOTIFICATION(spin, 0, ErrorConstants._0000_errorCode, "", false);
			return spOut;
		}
		catch (Exception e) {
			SecurityUtil.call_NOTIFICATION(spin, 0, new KSPException(e).getCode(), e.toString(), true);
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(pStatement);
			JdbcUtil.close(connection);
		}

		return null;
	}

	private static java.sql.Date convertUtilToSql(java.util.Date uDate) {
		java.sql.Date sDate = new java.sql.Date(uDate.getTime());
		return sDate;
	}

}