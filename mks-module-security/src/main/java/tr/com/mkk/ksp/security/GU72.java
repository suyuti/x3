package tr.com.mkk.ksp.security;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.security.internal.SecurityUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 *
 */
@Component(name = MksComponent.Security)
public class GU72 implements KSPConstants {

	/**
	 * GU72 DIBS Alım Satım Listesi - Talimat tutarılık kontrol batchi
	 * 
	 * @param spIn
	 * @return spOut Service Name = "XB_GU72_AS_CONTROL_BATCH"
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.XB_GU72_AS_CONTROL_BATCH)
	public SP process_GU72_AS_CONTROL_BATCH(SP spin) throws KSPException {
		MKKDateTime startDate = new MKKDateTime(true);
		MKKDateTime startTime = new MKKDateTime(false);
		MKKDateTime endTime = null;
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet rs = null;

		SP spOut = new SP();
		int orderSum=0;
		try {

			StringBuilder sb = new StringBuilder();

			sb.append("SELECT INST.FROM_MBR_ID_OID AS MBR_ID_OID, ");
			sb.append("INST.FROM_CSD_ACC_ID_OID AS CSD_ACC_ID_OID, ");
			sb.append("INST.TO_CSD_ACC_ID_OID AS INV_ACC_ID_OID, ");
			sb.append("INST.ISIN_MIC_OID AS ISIN_MIC_OID, ");
			sb.append("INST.ADD_DEF_CODE_OID AS ADD_DEF_CODE_OID, ");
			sb.append("INST.MSG_ID_OID AS MSG_ID_OID, ");
			sb.append("SUM (INST.AMOUNT) AS AMOUNT ");
			sb.append("FROM INSTRUCTIONS inst ");
			sb.append("WHERE     INST.RECORD_STATUS = 'A' ");
			sb.append("AND INST.VL_END_DATE = ? ");
			sb.append("AND INST.INST_CODE_OID IN ");
			sb.append("(SELECT objid ");
			sb.append("FROM INST_CODES ic ");
			sb.append("WHERE     IC.RECORD_STATUS = 'A' ");
			sb.append("AND IC.INST_CODE IN ");
			sb.append("('IHSAT', ");
			sb.append("'PRSAT', ");
			sb.append("'BRSAT', ");
			sb.append("'IHALS', ");
			sb.append("'PRALS', ");
			sb.append("'BRALS')) ");
			sb.append("GROUP BY INST.FROM_MBR_ID_OID, ");
			sb.append("INST.FROM_CSD_ACC_ID_OID, ");
			sb.append("INST.TO_CSD_ACC_ID_OID, ");
			sb.append("INST.ISIN_MIC_OID, ");
			sb.append("INST.ADD_DEF_CODE_OID, ");
			sb.append("INST.MSG_ID_OID ");
			sb.append("MINUS ");
			sb.append("SELECT a.MBR_ID_OID, ");
			sb.append("a.CSD_ACC_ID_OID, ");
			sb.append("a.INV_ACC_ID_OID, ");
			sb.append("a.ISIN_MIC_OID, ");
			sb.append("a.ADD_DEF_CODE_OID, ");
			sb.append("a.MSG_ID_OID, ");
			sb.append("a.AMOUNT ");
			sb.append("FROM (  SELECT DTO.MBR_ID_OID AS MBR_ID_OID, ");
			sb.append("DTO.INV_ACC_ID_OID AS CSD_ACC_ID_OID, ");
			sb.append("DTO.CSD_ACC_ID_OID AS INV_ACC_ID_OID, ");
			sb.append("DTO.ISIN_MIC_OID AS ISIN_MIC_OID, ");
			sb.append("DTO.ADD_DEF_CODE_OID AS ADD_DEF_CODE_OID, ");
			sb.append("DTO.MSG_ID_OID AS MSG_ID_OID, ");
			sb.append("SUM (DTO.AS_AMOUNT) AS AMOUNT ");
			sb.append("FROM DIBS_TRADE_ORDERS dto ");
			sb.append("WHERE DTO.RECORD_STATUS = 'A' ");
			sb.append("AND DTO.MSG_DATE = ? ");
			sb.append("AND DTO.OP_STAT = 'ON' ");
			sb.append("AND DTO.ERROR_CODE_OID = '0000' ");
			sb.append("AND DTO.AS_FLAG = 'S' ");
			sb.append("AND DTO.OP_TYPE IN ('I', 'P', 'B') ");
			sb.append("GROUP BY DTO.MBR_ID_OID, ");
			sb.append("DTO.CSD_ACC_ID_OID, ");
			sb.append("DTO.INV_ACC_ID_OID, ");
			sb.append("DTO.ISIN_MIC_OID, ");
			sb.append("DTO.ADD_DEF_CODE_OID, ");
			sb.append("DTO.MSG_ID_OID ");
			sb.append("UNION ALL ");
			sb.append("SELECT DTO.MBR_ID_OID AS MBR_ID_OID, ");
			sb.append("DTO.CSD_ACC_ID_OID AS CSD_ACC_ID_OID, ");
			sb.append("DTO.INV_ACC_ID_OID AS INV_ACC_ID_OID, ");
			sb.append("DTO.ISIN_MIC_OID AS ISIN_MIC_OID, ");
			sb.append("DTO.ADD_DEF_CODE_OID AS ADD_DEF_CODE_OID, ");
			sb.append("DTO.MSG_ID_OID AS MSG_ID_OID, ");
			sb.append("SUM (DTO.AS_AMOUNT) AS AMOUNT ");
			sb.append("FROM DIBS_TRADE_ORDERS dto ");
			sb.append("WHERE DTO.RECORD_STATUS = 'A' ");
			sb.append("AND DTO.MSG_DATE = ? ");
			sb.append("AND DTO.OP_STAT = 'ON' ");
			sb.append("AND DTO.ERROR_CODE_OID = '0000' ");
			sb.append("AND DTO.AS_FLAG = 'B' ");
			sb.append("AND DTO.OP_TYPE IN ('I', 'P', 'B') ");
			sb.append("GROUP BY DTO.MBR_ID_OID, ");
			sb.append("DTO.CSD_ACC_ID_OID, ");
			sb.append("DTO.INV_ACC_ID_OID, ");
			sb.append("DTO.ISIN_MIC_OID, ");
			sb.append("DTO.ADD_DEF_CODE_OID, ");
			sb.append("DTO.MSG_ID_OID) a ");

			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pStatement = connection.prepareStatement(sb.toString());

			java.sql.Date yesterday = new java.sql.Date(MKKDateTimeUtil.addDays(-1).getTime().getTime());
			for (int i = 1; i < 4; i++)
				pStatement.setDate(i, yesterday);

			rs = pStatement.executeQuery();

			endTime = new MKKDateTime(false);

			SP spTemp = new SP();
			int index = 0;

			// Hatalı kayıt olup olmamasına göre INST_COMPARISION tablosuna
			// kayıt atılır
			while (rs.next()) {
				orderSum++;
				spTemp.put("BATCH_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				spTemp.put("OP_DATE", startDate.toString() + startTime.toString());
				spTemp.put("MODULE_NAME", KSPConstants.DIBS);
				spTemp.put("OP_DETAIL", "DB Alım Satım Talimat Bilgileri");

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
				spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				spOut = ServiceExecuter.executeInNewTx(spTemp);
				index++;

				spTemp.clear();

			}
			if (index == 0) {

				spTemp.put("BATCH_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				spTemp.put("OP_DATE", startDate.toString() + startTime.toString());
				spTemp.put("MODULE_NAME", KSPConstants.DIBS);
				spTemp.put("EXPLANATION", "Fark Yoktur. Prosedur baslangic zamani:" + startTime.toTimeString(":") +
						" - Prosedur bitis zamani:" + endTime.toTimeString(":"));
				spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				spOut = ServiceExecuter.executeInNewTx(spTemp);

			}
			else
				MkkLogger.log(MkkLevel.INFO, "Karşılaştırma sonucu hatalı kayıt vardır. Toplam hatalı kayıt: " + index);

			SecurityUtil.call_NOTIFICATION(spin, 0, ErrorConstants._0000_errorCode, "", false);
			return spOut;
		}
		catch (Exception e) {
			SecurityUtil.call_NOTIFICATION(spin, 0, new KSPException(e).getCode(), new KSPException(e).getMessage(), true);
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(pStatement);
			JdbcUtil.close(connection);
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return null;
	}
}