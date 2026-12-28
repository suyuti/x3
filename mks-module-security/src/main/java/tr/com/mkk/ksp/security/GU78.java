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
public class GU78 implements KSPConstants {

	/**
	 * GU78 alan hesapla eşleşen talimat kayıtları kontrol batchi
	 * 
	 * @param spIn
	 * @return spOut Service Name = "XB_GU78_INSTRUCTIONS_CONTROL_BATCH"
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.XB_GU78_INSTRUCTIONS_CONTROL_BATCH)
	public SP process_GU78_DIBS_CONTROL_BATCH(SP spin) throws KSPException {
		MKKDateTime startDate = new MKKDateTime(true);
		MKKDateTime startTime = new MKKDateTime(false);
		MKKDateTime endTime = null;
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet rs = null;

		SP spOut = new SP();

		try {

			StringBuilder sb = new StringBuilder();

			sb.append("	SELECT INS.MSG_ID_OID MSG_ID_OID,	 ");
			sb.append("	       INS.MSG_SEQ_NO MSG_SEQ_NO,	 ");
			sb.append("	       INS.FROM_MBR_ID_OID FROM_MBR_ID_OID,	 ");
			sb.append("	       INS.FROM_CSD_ACC_ID_OID FROM_CSD_ACC_ID_OID,	 ");
			sb.append("	       INS.FROM_SUB_ACC_CODE_OID FROM_SUB_ACC_CODE_OID,	 ");
			sb.append("	       INS.TO_SUB_ACC_CODE_OID TO_SUB_ACC_CODE_OID,	 ");
			sb.append("	       INS.TO_MBR_ID_OID TO_MBR_ID_OID,	 ");
			sb.append("	       INS.TO_CSD_ACC_ID_OID TO_CSD_ACC_ID_OID,	 ");
			sb.append("	       INS.ISIN_MIC_OID ISIN_MIC_OID,	 ");
			sb.append("	       INS.ADD_DEF_CODE_OID ADD_DEF_CODE_OID,	 ");
			sb.append("	       (SELECT IC.INST_CODE	 ");
			sb.append("	          FROM INST_CODES IC	 ");
			sb.append("	         WHERE IC.RECORD_STATUS = 'A' AND IC.OBJID = INS.INST_CODE_OID)	 ");
			sb.append("	          INST_CODE,	 ");
			sb.append("	       INS.AMOUNT AMOUNT	 ");
			sb.append("	  FROM INSTRUCTIONS ins	 ");
			sb.append("	WHERE     INS.RECORD_STATUS = 'A'	 ");
			sb.append("	       AND INS.VL_END_DATE = ?	 ");
			sb.append("	       AND INS.INST_CODE_OID IN (SELECT objid	 ");
			sb.append("	                                   FROM inst_codes	 ");
			sb.append("	                                  WHERE     record_status = 'A'	 ");
			sb.append("	                                        AND inst_code IN ('YTAKT',	 ");
			sb.append("	                                                          'OPSPV',	 ");
			sb.append("	                                                          'YTEMB'))	 ");
			sb.append("	MINUS	 ");
			sb.append("	SELECT INS.MSG_ID_OID MSG_ID_OID,	 ");
			sb.append("	       INS.MSG_SEQ_NO MSG_SEQ_NO,	 ");
			sb.append("	       INS.FROM_MBR_ID_OID FROM_MBR_ID_OID,	 ");
			sb.append("	       INS.FROM_CSD_ACC_ID_OID FROM_CSD_ACC_ID_OID,	 ");
			sb.append("	       INS.FROM_SUB_ACC_CODE_OID FROM_SUB_ACC_CODE_OID,	 ");
			sb.append("	       INS.TO_SUB_ACC_CODE_OID TO_SUB_ACC_CODE_OID,	 ");
			sb.append("	       INS.TO_MBR_ID_OID TO_MBR_ID_OID,	 ");
			sb.append("	       INS.TO_CSD_ACC_ID_OID TO_CSD_ACC_ID_OID,	 ");
			sb.append("	       INS.ISIN_MIC_OID ISIN_MIC_OID,	 ");
			sb.append("	       INS.ADD_DEF_CODE_OID ADD_DEF_CODE_OID,	 ");
			sb.append("	       (SELECT IC.INST_CODE	 ");
			sb.append("	          FROM INST_CODES IC	 ");
			sb.append("	         WHERE IC.RECORD_STATUS = 'A' AND IC.OBJID = INS.INST_CODE_OID)	 ");
			sb.append("	          INST_CODE,	 ");
			sb.append("	       INS.AMOUNT AMOUNT	 ");
			sb.append("	  FROM INSTRUCTIONS ins	 ");
			sb.append("	WHERE  	 ");
			sb.append("	 (   (    INS.INST_CODE_OID =	 ");
			sb.append("	                       (SELECT objid	 ");
			sb.append("	                          FROM inst_codes	 ");
			sb.append("	                         WHERE record_status = 'A' AND inst_code = 'YTAKT')	 ");
			sb.append("	                AND INS.TO_MBR_ID_OID = INS.FROM_MBR_ID_OID	 ");
			sb.append("	                AND INS.TO_CSD_ACC_ID_OID =	 ");
			sb.append("	                       (SELECT AIM.CSD_ACC_ID_OID	 ");
			sb.append("	                          FROM ACCS_IN_MBRS aim	 ");
			sb.append("	                         WHERE     AIM.RECORD_STATUS = 'A'	 ");
			sb.append("	                               AND AIM.MBR_ACC_NO = 'AKYTLHES'	 ");
			sb.append("	                               AND AIM.MBR_ID_OID = INS.FROM_MBR_ID_OID))	 ");
			sb.append("	            OR (    INS.INST_CODE_OID =	 ");
			sb.append("	                       (SELECT objid	 ");
			sb.append("	                          FROM inst_codes	 ");
			sb.append("	                         WHERE record_status = 'A' AND inst_code = 'OPSPV')	 ");
			sb.append("	                AND INS.TO_MBR_ID_OID =	 ");
			sb.append("	                       (SELECT mbr.objid	 ");
			sb.append("	                          FROM MEMBERS mbr	 ");
			sb.append("	                         WHERE MBR.MBR_ID = 'TVS' AND MBR.RECORD_STATUS = 'A')	 ");
			sb.append("	                AND INS.TO_CSD_ACC_ID_OID =	 ");
			sb.append("	                       (SELECT AIM.CSD_ACC_ID_OID	 ");
			sb.append("	                          FROM ACCS_IN_MBRS aim	 ");
			sb.append("	                         WHERE     AIM.RECORD_STATUS = 'A'	 ");
			sb.append("	                               AND AIM.MBR_ACC_NO = 'TBOPH'	 ");
			sb.append("	                               AND AIM.MBR_ID_OID = INS.TO_MBR_ID_OID))	 ");
			sb.append("	            OR (    INS.INST_CODE_OID =	 ");
			sb.append("	                       (SELECT objid	 ");
			sb.append("	                          FROM inst_codes	 ");
			sb.append("	                         WHERE record_status = 'A' AND inst_code = 'YTEMB')	 ");
			sb.append("	                AND INS.TO_MBR_ID_OID = INS.FROM_MBR_ID_OID	 ");
			sb.append("	                AND INS.TO_CSD_ACC_ID_OID IN (SELECT 	 ");
			sb.append("	                                                     AIM.CSD_ACC_ID_OID	 ");
			sb.append("	                                                FROM ACCS_IN_MBRS aim	 ");
			sb.append("	                                               WHERE     AIM.RECORD_STATUS =	 ");
			sb.append("	                                                            'A'	 ");
			sb.append("	                                                     AND (   AIM.MBR_ACC_NO =	 ");
			sb.append("	                                                                'AKTEH'	 ");
			sb.append("	                                                          OR (EXISTS	 ");
			sb.append("	                                                                 (SELECT 2	 ");
			sb.append("	                                                                    FROM ACCOUNT_CLASSES AC,	 ");
			sb.append("	                                                                         ACCOUNTS AA	 ");
			sb.append("	                                                                   WHERE     AC.RECORD_STATUS =	 ");
			sb.append("	                                                                                'A'	 ");
			sb.append("	                                                                         AND AA.RECORD_STATUS =	 ");
			sb.append("	                                                                                'A'	 ");
			sb.append("	                                                                         AND AA.OBJID =	 ");
			sb.append("	                                                                                AIM.CSD_ACC_ID_OID	 ");
			sb.append("	                                                                         AND AC.OBJID =	 ");
			sb.append("	                                                                                AA.ACC_CLASS_OID	 ");
			sb.append("	                                                                         AND AC.ACC_CLASS =	 ");
			sb.append("	                                                                                '26')))	 ");
			sb.append("	                                                     AND aim.mbr_id_oid =	 ");
			sb.append("	                                                            INS.FROM_MBR_ID_OID)))	 ");
			sb.append(
					"	       AND Ins.OBJID IN (SELECT inst.objid                                                                                            	 ");
			sb.append("	                           FROM INSTRUCTIONS inst	 ");
			sb.append("	                          WHERE     inst.RECORD_STATUS = 'A'	 ");
			sb.append("	                                AND inst.VL_END_DATE = ?	 ");
			sb.append("	                                AND inst.INST_CODE_OID IN (SELECT objid	 ");
			sb.append("	                                                             FROM inst_codes	 ");
			sb.append("	                                                            WHERE     record_status =	 ");
			sb.append("	                                                                        'A'	 ");
			sb.append("	                                                                  AND inst_code IN ('YTAKT',	 ");
			sb.append("	                                                                                    'OPSPV',	 ");
			sb.append("	                                                                                    'YTEMB')))	 ");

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
				spTemp.put("MODULE_NAME", "GU78");
				spTemp.put("OP_DETAIL", "Alan Hesapla Eşleşen Talimat Kayıtları");

				spTemp.put("MSG_ID_OID", rs.getString("MSG_ID_OID"));

				spTemp.put("MSG_SEQ_NO", rs.getString("MSG_SEQ_NO"));
				spTemp.put("SDR_MBR_ID_OID", rs.getString("FROM_MBR_ID_OID"));
				spTemp.put("SDR_ACC_ID_OID", rs.getString("FROM_CSD_ACC_ID_OID"));
				spTemp.put("SDR_SUBACC_CODE_OID", rs.getString("FROM_SUB_ACC_CODE_OID"));
				spTemp.put("RCV_SUBACC_CODE_OID", rs.getString("TO_SUB_ACC_CODE_OID"));
				spTemp.put("RCV_MBR_ID_OID", rs.getString("TO_MBR_ID_OID"));
				spTemp.put("RCV_ACC_ID_OID", rs.getString("TO_CSD_ACC_ID_OID"));
				spTemp.put("ISIN_MIC_OID", rs.getString("ISIN_MIC_OID"));
				spTemp.put("ADD_DEF_CODE_OID", rs.getString("ADD_DEF_CODE_OID"));
				spTemp.put("AMOUNT", rs.getString("AMOUNT"));
				spTemp.put("EXPLANATION", rs.getString("INST_CODE") + " talimat kodu hatalıdır.");

				spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				spOut = ServiceExecuter.executeInNewTx(spTemp);
				index++;

				MkkLogger.log(MkkLevel.INFO, "Kayıt sırası:" + index + " - BATCH_MSG_ID_OID:" + spTemp.getAsString("BATCH_MSG_ID_OID") + " - OP_DATE:"
						+ spTemp.getAsString("OP_DATE")
						+ " - MODULE_NAME:" + spTemp.getAsString("MODULE_NAME") + " - OP_DETAIL:" + spTemp.getAsString("OP_DETAIL") + " - MSG_ID_OID:"
						+ spTemp.getAsString("MSG_ID_OID"));

				spTemp.clear();

			}
			if (index == 0) {
				MkkLogger.log(MkkLevel.INFO, "Karsilastirma sonucu hatali kayit yoktur.");

				spTemp.put("BATCH_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				spTemp.put("OP_DATE", startDate.toString() + startTime.toString());
				spTemp.put("MODULE_NAME", "GU78");
				spTemp.put("EXPLANATION", "Fark Yoktur. Prosedur baslangic zamani:" + startTime.toTimeString(":") +
						" - Prosedur bitis zamani:" + endTime.toTimeString(":"));
				spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				spOut = ServiceExecuter.executeInNewTx(spTemp);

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