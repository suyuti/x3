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
public class GU74 implements KSPConstants {

	/**
	 * GU74 Dibs depo devir listesi talimat tutarlılık kontrol batchi
	 * 
	 * @param spIn
	 * @return spOut Service Name = "XB_GU74_DIBS_CONTROL_BATCH"
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.XB_GU74_DIBS_CONTROL_BATCH)
	public SP process_GU74_DIBS_CONTROL_BATCH(SP spin) throws KSPException {
		MKKDateTime startDate = new MKKDateTime(true);
		MKKDateTime startTime = new MKKDateTime(false);
		MKKDateTime endTime = null;
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet rs = null;
		SP spOut = new SP();

		try {

			StringBuilder sb = new StringBuilder();

			sb.append("			SELECT d.msg_id_oid MSG_ID_OID, ");
			sb.append("		       d.mbr_id_oid MBR_ID_OID, ");
			sb.append("		       d.acc_id_oid ACC_ID_OID, ");
			sb.append("		       d.isin_mic_oid ISIN_MIC_OID, ");
			sb.append("		       d.add_def_code_oid ADD_DEF_CODE_OID, ");
			sb.append("		       d.adet ADET ");
			sb.append("		  FROM (  SELECT INS.MSG_ID_OID MSG_ID_OID, ");
			sb.append("		                 INS.TO_MBR_ID_OID MBR_ID_OID, ");
			sb.append("		                 INS.TO_CSD_ACC_ID_OID ACC_ID_OID, ");
			sb.append("		                 INS.ISIN_MIC_OID ISIN_MIC_OID, ");
			sb.append("		                 INS.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, ");
			sb.append("		                 SUM (INS.AMOUNT) adet ");
			sb.append("		            FROM INSTRUCTIONS ins ");
			sb.append("		           WHERE     INS.VL_END_DATE = ? ");
			sb.append("		                 AND INS.FROM_MBR_ID_OID IS NULL ");
			sb.append("		                 AND INS.FROM_CSD_ACC_ID_OID IS NULL ");
			sb.append("		                 AND INS.INST_CODE_OID = ");
			sb.append("		                        (SELECT objid ");
			sb.append("		                           FROM inst_codes ");
			sb.append("		                          WHERE record_status = 'A' AND inst_code = 'DBTRG') ");
			sb.append("		        GROUP BY INS.MSG_ID_OID, ");
			sb.append("		                 INS.TO_MBR_ID_OID, ");
			sb.append("		                 INS.TO_CSD_ACC_ID_OID, ");
			sb.append("		                 INS.ISIN_MIC_OID, ");
			sb.append("		                 INS.ADD_DEF_CODE_OID ");
			sb.append("		        UNION ALL ");
			sb.append("		          SELECT INS.MSG_ID_OID MSG_ID_OID, ");
			sb.append("		                 INS.FROM_MBR_ID_OID MBR_ID_OID, ");
			sb.append("		                 INS.FROM_CSD_ACC_ID_OID ACC_ID_OID, ");
			sb.append("		                 INS.ISIN_MIC_OID ISIN_MIC_OID, ");
			sb.append("		                 INS.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, ");
			sb.append("		                 SUM (INS.AMOUNT) adet ");
			sb.append("		            FROM INSTRUCTIONS ins ");
			sb.append("		           WHERE     INS.VL_END_DATE = ? ");
			sb.append("		                 AND INS.INST_CODE_OID = ");
			sb.append("		                        (SELECT objid ");
			sb.append("		                           FROM inst_codes ");
			sb.append("		                          WHERE record_status = 'A' AND inst_code = 'DBTRC') ");
			sb.append("		        GROUP BY INS.MSG_ID_OID, ");
			sb.append("		                 INS.FROM_MBR_ID_OID, ");
			sb.append("		                 INS.FROM_CSD_ACC_ID_OID, ");
			sb.append("		                 INS.ISIN_MIC_OID, ");
			sb.append("		                 INS.ADD_DEF_CODE_OID ");
			sb.append("		        UNION ALL ");
			sb.append("		          SELECT INS.MSG_ID_OID MSG_ID_OID, ");
			sb.append("		                 INS.FROM_MBR_ID_OID MBR_ID_OID, ");
			sb.append("		                 INS.FROM_CSD_ACC_ID_OID ACC_ID_OID, ");
			sb.append("		                 INS.ISIN_MIC_OID ISIN_MIC_OID, ");
			sb.append("		                 INS.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, ");
			sb.append("		                 SUM (INS.AMOUNT) adet ");
			sb.append("		            FROM INSTRUCTIONS ins ");
			sb.append("		           WHERE     INS.VL_END_DATE = ? ");
			sb.append("		                 AND INS.INST_CODE_OID = ");
			sb.append("		                        (SELECT objid ");
			sb.append("		                           FROM inst_codes ");
			sb.append("		                          WHERE record_status = 'A' AND inst_code = 'DBTGI') ");
			sb.append("		        GROUP BY INS.MSG_ID_OID, ");
			sb.append("		                 INS.FROM_MBR_ID_OID, ");
			sb.append("		                 INS.FROM_CSD_ACC_ID_OID, ");
			sb.append("		                 INS.ISIN_MIC_OID, ");
			sb.append("		                 INS.ADD_DEF_CODE_OID ");
			sb.append("		        UNION ALL ");
			sb.append("		          SELECT INS.MSG_ID_OID MSG_ID_OID, ");
			sb.append("		                 INS.TO_MBR_ID_OID MBR_ID_OID, ");
			sb.append("		                 INS.TO_CSD_ACC_ID_OID ACC_ID_OID, ");
			sb.append("		                 INS.ISIN_MIC_OID ISIN_MIC_OID, ");
			sb.append("		                 INS.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, ");
			sb.append("		                 SUM (INS.AMOUNT) adet ");
			sb.append("		            FROM INSTRUCTIONS ins ");
			sb.append("		           WHERE     INS.VL_END_DATE = ? ");
			sb.append("		                 AND INS.INST_CODE_OID = ");
			sb.append("		                        (SELECT objid ");
			sb.append("		                           FROM inst_codes ");
			sb.append("		                          WHERE record_status = 'A' AND inst_code = 'DBTRI') ");
			sb.append("		        GROUP BY INS.MSG_ID_OID, ");
			sb.append("		                 INS.TO_MBR_ID_OID, ");
			sb.append("		                 INS.TO_CSD_ACC_ID_OID, ");
			sb.append("		                 INS.ISIN_MIC_OID, ");
			sb.append("		                 INS.ADD_DEF_CODE_OID) d ");
			sb.append("		MINUS ");
			sb.append("		SELECT d.msg_id_oid MSG_ID_OID, ");
			sb.append("		       d.mbr_id_oid MBR_ID_OID, ");
			sb.append("		       d.acc_id_oid ACC_ID_OID, ");
			sb.append("		       d.isin_mic_oid ISIN_MIC_OID, ");
			sb.append("		       d.add_def_code ADD_DEF_CODE_OID, ");
			sb.append("		       d.adet ADET ");
			sb.append("		  FROM (  SELECT c.msg_id_oid msg_id_oid, ");
			sb.append("		                 c.mbr_id_oid mbr_id_oid, ");
			sb.append("		                 c.acc_id_oid acc_id_oid, ");
			sb.append("		                 c.isin_mic_oid isin_mic_oid, ");
			sb.append("		                 c.add_def_code add_def_code, ");
			sb.append("		                 SUM (c.amount) adet ");
			sb.append("		            FROM (SELECT dl.msg_id_oid msg_id_oid, ");
			sb.append("		                         dl.RCV_MBR_ID_OID MBR_ID_OID, ");
			sb.append("		                         dl.rcv_acc_id_oid ACC_ID_OID, ");
			sb.append("		                         dl.isin_mic_oid isin_mic_oid, ");
			sb.append("		                         dl.add_def_code add_def_code, ");
			sb.append("		                         dl.amount amount ");
			sb.append("		                    FROM DIBS_DEPO_DEVIR_LISTESI dl ");
			sb.append("		                   WHERE     dl.mesaj_tarihi = ? ");
			sb.append("		                         AND dl.op_stat IN ('GR', 'GI') ");
			sb.append("		                         AND dl.entry_exit_code = 'G' ");
			sb.append("		                  UNION ALL ");
			sb.append("		                  SELECT dl.msg_id_oid msg_id_oid, ");
			sb.append("		                         dl.RCV_MBR_ID_OID MBR_ID_OID, ");
			sb.append("		                         DECODE ( ");
			sb.append("		                            dl.confirm_msg_id_oid, ");
			sb.append("		                            NULL, (SELECT AIM.CSD_ACC_ID_OID ");
			sb.append("		                                     FROM ACCS_IN_MBRS aim ");
			sb.append("		                                    WHERE     AIM.RECORD_STATUS = 'A' ");
			sb.append("		                                          AND AIM.MBR_ACC_NO = DL.RCV_ACC_NO ");
			sb.append("		                                          AND aim.mbr_id_oid = ");
			sb.append("		                                                 dl.RCV_MBR_ID_OID), ");
			sb.append("		                            dl.rcv_acc_id_oid) ");
			sb.append("		                            ACC_ID_OID, ");
			sb.append("		                         dl.isin_mic_oid isin_mic_oid, ");
			sb.append("		                         dl.add_def_code add_def_code, ");
			sb.append("		                         dl.amount amount ");
			sb.append("		                    FROM DIBS_DEPO_DEVIR_LISTESI dl ");
			sb.append("		                   WHERE     dl.mesaj_tarihi = ? ");
			sb.append("		                         AND dl.op_stat = 'ON' ");
			sb.append("		                         AND dl.entry_exit_code = 'G') c ");
			sb.append("		        GROUP BY c.msg_id_oid, ");
			sb.append("		                 c.mbr_id_oid, ");
			sb.append("		                 c.acc_id_oid, ");
			sb.append("		                 c.isin_mic_oid, ");
			sb.append("		                 c.add_def_code ");
			sb.append("		        UNION ALL ");
			sb.append("		          SELECT dl.confirm_msg_id_oid msg_id_oid, ");
			sb.append("		                 dl.SDR_MBR_ID_OID MBR_ID_OID, ");
			sb.append("		                 dl.sdr_acc_id_oid ACC_ID_OID, ");
			sb.append("		                 dl.isin_mic_oid isin_mic_oid, ");
			sb.append("		                 dl.add_def_code add_def_code, ");
			sb.append("		                 SUM (dl.amount) adet ");
			sb.append("		            FROM DIBS_DEPO_DEVIR_LISTESI dl ");
			sb.append("		           WHERE     dl.mesaj_tarihi = ? ");
			sb.append("		                 AND dl.op_stat ın ( 'ON','OI') ");
			sb.append("		                 AND dl.entry_exit_code = 'C' ");
			sb.append("		                 AND (   dl.depo_transfer_comment <> 'GELEN IADE' ");
			sb.append("		                      OR dl.depo_transfer_comment IS NULL) ");
			sb.append("		                 AND dl.record_status = 'A' ");
			sb.append("		        GROUP BY dl.confirm_msg_id_oid, ");
			sb.append("		                 dl.sdr_MBR_ID_OID, ");
			sb.append("		                 dl.sdr_acc_id_oid, ");
			sb.append("		                 dl.isin_mic_oid, ");
			sb.append("		                 dl.add_def_code ");
			sb.append("		        UNION ALL ");
			sb.append("		          SELECT dl.confirm_msg_id_oid msg_id_oid, ");
			sb.append("		                 dl.SDR_MBR_ID_OID MBR_ID_OID, ");
			sb.append("		                 dl.sdr_acc_id_oid ACC_ID_OID, ");
			sb.append("		                 dl.isin_mic_oid isin_mic_oid, ");
			sb.append("		                 dl.add_def_code add_def_code, ");
			sb.append("		                 SUM (dl.amount) adet ");
			sb.append("		            FROM DIBS_DEPO_DEVIR_LISTESI dl ");
			sb.append("		           WHERE     dl.mesaj_tarihi = ? ");
			sb.append("		                 AND dl.op_stat = 'ON' ");
			sb.append("		                 AND dl.entry_exit_code = 'C' ");
			sb.append("		                 AND dl.depo_transfer_comment = 'GELEN IADE' ");
			sb.append("		                 AND dl.record_status = 'A' ");
			sb.append("		        GROUP BY dl.confirm_msg_id_oid, ");
			sb.append("		                 dl.sdr_MBR_ID_OID, ");
			sb.append("		                 dl.sdr_acc_id_oid, ");
			sb.append("		                 dl.isin_mic_oid, ");
			sb.append("		                 dl.add_def_code ");
			sb.append("		        UNION ALL ");
			sb.append("		          SELECT dl.cancel_msg_id_oid msg_id_oid, ");
			sb.append("		                 dl.SDR_MBR_ID_OID MBR_ID_OID, ");
			sb.append("		                 dl.sdr_acc_id_oid ACC_ID_OID, ");
			sb.append("		                 dl.isin_mic_oid isin_mic_oid, ");
			sb.append("		                 dl.add_def_code add_def_code, ");
			sb.append("		                 SUM (dl.amount) adet ");
			sb.append("		            FROM DIBS_DEPO_DEVIR_LISTESI dl ");
			sb.append("		           WHERE     dl.mesaj_tarihi = ? ");
			sb.append("		                 AND dl.op_stat = 'OI' ");
			sb.append("		                 AND dl.entry_exit_code = 'C' ");
			sb.append("		                 AND dl.record_status = 'A' ");
			sb.append("		        GROUP BY dl.cancel_msg_id_oid, ");
			sb.append("		                 dl.sdr_MBR_ID_OID, ");
			sb.append("		                 dl.sdr_acc_id_oid, ");
			sb.append("		                 dl.isin_mic_oid, ");
			sb.append("		                 dl.add_def_code) d ");

			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pStatement = connection.prepareStatement(sb.toString());

			java.sql.Date yesterday = new java.sql.Date(MKKDateTimeUtil.addDays(-1).getTime().getTime());
			for (int i = 1; i < 10; i++)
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
				spTemp.put("MODULE_NAME", KSPConstants.DIBS);
				spTemp.put("OP_DETAIL", "DB Depo Devir Talimat Bilgileri");

				spTemp.put("EXPLANATION", "Hata alan üye/hesap bilgisi: " + rs.getString("MBR_ID_OID") + " / " + rs.getString("ACC_ID_OID"));

				spTemp.put("MSG_ID_OID", rs.getString("MSG_ID_OID"));
				spTemp.put("ISIN_MIC_OID", rs.getString("ISIN_MIC_OID"));
				spTemp.put("ADD_DEF_CODE_OID", rs.getString("ADD_DEF_CODE_OID"));
				spTemp.put("AMOUNT", rs.getString("ADET"));
				spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				spOut = ServiceExecuter.executeInNewTx(spTemp);
				index++;

				MkkLogger.log(MkkLevel.INFO, "Kayıt sırası:" + index + " - BATCH_MSG_ID_OID:" + spTemp.getAsString("BATCH_MSG_ID_OID") + " - OP_DATE:"
						+ spTemp.getAsString("OP_DATE")
						+ " - MODULE_NAME:" + spTemp.getAsString("MODULE_NAME") + " - OP_DETAIL:" + spTemp.getAsString("OP_DETAIL") + " - MSG_ID_OID:"
						+ spTemp.getAsString("MSG_ID_OID")
						+ " - ISIN_MIC_OID:" + spTemp.getAsString("ISIN_MIC_OID") + " - ADD_DEF_CODE_OID:" + spTemp.getAsString("ADD_DEF_CODE_OID")
						+ " - AMOUNT:" + spTemp.getAsString("AMOUNT"));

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

				MkkLogger.log(MkkLevel.INFO, "BATCH_MSG_ID_OID:" + spin.getAsString("MESSAGE_OID") + " - OP_DATE:" + spTemp.getAsString("OP_DATE")
						+ " - MODULE_NAME:" + KSPConstants.DIBS + " - EXPLANATION:" + " Fark Yoktur. Prosedur baslangic zamani:"
						+ startTime.toTimeString(":") +
						" - Prosedur bitis zamani:" + endTime.toTimeString(":"));
			}
			else
				MkkLogger.log(MkkLevel.INFO, "Karşılaştırma sonucu hatalı kayıt vardır. Toplam hatalı kayıt: " + index);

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