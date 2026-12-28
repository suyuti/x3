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
 * @author abesler
 *
 */
@Component(name = MksComponent.Security)
public class GU88 implements KSPConstants {

	/**
	 * GU88 OPSPA talimatları tutarlilik kontrol batchi
	 * 
	 * @param spIn
	 * @return spOut Service Name = "XB_GU88_INSTRUCTIONS_CONTROL_BATCH"
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.XB_GU88_INSTRUCTIONS_CONTROL_BATCH)
	public SP process_GU88_DIBS_CONTROL_BATCH(SP spin) throws KSPException {
		MKKDateTime startDate = new MKKDateTime(true);
		MKKDateTime startTime = new MKKDateTime(false);
		MKKDateTime endTime = null;
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet rs = null;

		SP spOut = new SP();

		try {

			StringBuilder sb = new StringBuilder();

			sb.append(" (  SELECT INS.TO_MBR_ID_OID MBR_ID_OID, ");
			sb.append("           INS.TO_CSD_ACC_ID_OID ACC_ID_OID, ");
			sb.append("           INS.ISIN_MIC_OID ISIN_MIC_OID, ");
			sb.append("           INS.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, ");
			sb.append("           SUM (INS.AMOUNT) ADET ");
			sb.append("      FROM INSTRUCTIONS ins ");
			sb.append("     WHERE     INS.VL_END_DATE = ? ");
			sb.append("           AND INS.TO_MBR_ID_OID <> ");
			sb.append("                  (SELECT objid ");
			sb.append("                     FROM members ");
			sb.append("                    WHERE record_status = 'A' AND mbr_id = 'TVS') ");
			sb.append("           AND INS.TO_CSD_ACC_ID_OID <> ");
			sb.append("                  (SELECT CSD_ACC_ID_OID ");
			sb.append("                     FROM accs_in_mbrs ");
			sb.append("                    WHERE     mbr_acc_no = 'TBOPH' ");
			sb.append("                          AND mbr_id_oid = ");
			sb.append("                                 (SELECT objid ");
			sb.append("                                    FROM members ");
			sb.append("                                   WHERE record_status = 'A' AND mbr_id = 'TVS') ");
			sb.append("                          AND record_status = 'A') ");
			sb.append("           AND INS.INST_CODE_OID = ");
			sb.append("                  (SELECT objid ");
			sb.append("                     FROM inst_codes ");
			sb.append("                    WHERE record_status = 'A' AND inst_code = 'OPSPA') ");
			sb.append("  GROUP BY INS.TO_MBR_ID_OID, ");
			sb.append("           INS.TO_CSD_ACC_ID_OID, ");
			sb.append("           INS.ISIN_MIC_OID, ");
			sb.append("           INS.ADD_DEF_CODE_OID) ");
			sb.append(" MINUS ");
			sb.append(" (  SELECT OC.BORROW_MBR_ID_OID MBR_ID_OID, ");
			sb.append("           OC.BORROW_ACC_ID_OID ACC_ID_OID, ");
			sb.append("           OT.ISIN_MIC_OID ISIN_MIC_OID, ");
			sb.append("           OT.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, ");
			sb.append("           SUM (OT.AMOUNT) ADET ");
			sb.append("      FROM OHSP_CONTRACTS oc, OHSP_TRANSACTIONS ot ");
			sb.append("     WHERE     OC.RECORD_STATUS = 'A' ");
			sb.append("           AND OT.RECORD_STATUS = 'A' ");
			sb.append("           AND OC.OBJID = OT.CONTRACTNO_OID ");
			sb.append("           AND OT.TRANX_DATE = ? ");
			sb.append("           AND OT.TRANX_TYPE = 'A' ");
			sb.append("           AND OC.RENEWED_CONTRACTNO_OID is null ");
			sb.append("  GROUP BY OC.BORROW_MBR_ID_OID, ");
			sb.append("           OC.BORROW_ACC_ID_OID, ");
			sb.append("           OT.ISIN_MIC_OID, ");
			sb.append("           OT.ADD_DEF_CODE_OID) ");

			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pStatement = connection.prepareStatement(sb.toString());

			java.sql.Date yesterday = new java.sql.Date(MKKDateTimeUtil.addDays(-1).getTime().getTime());
			for (int i = 1; i < 3; i++)
				pStatement.setDate(i, yesterday);

			rs = pStatement.executeQuery();

			endTime = new MKKDateTime(false);

			SP spTemp = new SP();
			int index = 0;

			// Hatalı kayıt olup olmamasına göre INST_COMPARISION tablosuna
			// kayıt atılır
			while (rs.next()) {
				spTemp.put("BATCH_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				spTemp.put("OP_DATE", startDate.toString() + startTime.toString());
				spTemp.put("MODULE_NAME", "OD");
				spTemp.put("OP_DETAIL", "Ödünç Talimat Bilgileri");

				spTemp.put("RCV_MBR_ID_OID", rs.getString("MBR_ID_OID"));
				spTemp.put("RCV_ACC_ID_OID", rs.getString("ACC_ID_OID"));
				spTemp.put("ISIN_MIC_OID", rs.getString("ISIN_MIC_OID"));
				spTemp.put("ADD_DEF_CODE_OID", rs.getString("ADD_DEF_CODE_OID"));
				spTemp.put("AMOUNT", rs.getString("ADET"));

				spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				spOut = ServiceExecuter.executeInNewTx(spTemp);
				index++;

				spTemp.clear();

			}
			if (index == 0) {

				spTemp.put("BATCH_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				spTemp.put("OP_DATE", startDate.toString() + startTime.toString());
				spTemp.put("MODULE_NAME", "OD");
				spTemp.put("EXPLANATION", "Fark Yoktur. Prosedur baslangic zamani:" + startTime.toTimeString(":") +
						" - Prosedur bitis zamani:" + endTime.toTimeString(":"));
				spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				spOut = ServiceExecuter.executeInNewTx(spTemp);

			}
			else
				MkkLogger.log(MkkLevel.INFO, "GU88 Karşılaştırma sonucu hatalı kayıt vardır. Toplam hatalı kayıt: " + index);

			spin.put(KSPConstants.JOB_QUERY_SIZE, index);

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
		}
		return null;
	}
}