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
 * 
 * @author cparlak
 *
 */
@Component(name = MksComponent.Security)
public class GU80 implements KSPConstants {

	/**
	 * GU80 Kıymet Dönüşüm Giriş Talimat Bilgileri Kontrol Batchi
	 * 
	 * @param spIn
	 * @return spOut Service Name = XB_GU80_INSTRUCTIONS_CONTROL_BATCH
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.XB_GU80_INSTRUCTIONS_CONTROL_BATCH)
	public SP process_GU80_DIBS_CONTROL_BATCH(SP spin) throws KSPException {
		MKKDateTime startDate = new MKKDateTime(true);
		MKKDateTime startTime = new MKKDateTime(false);
		MKKDateTime endTime = null;
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet rs = null;

		SP spOut = new SP();

		try {

			StringBuilder sb = new StringBuilder();

			sb.append("SELECT I.TO_MBR_ID_OID TO_MBR_ID_OID, ");
			sb.append("I.TO_CSD_ACC_ID_OID TO_CSD_ACC_ID_OID, ");
			sb.append("I.TO_SUB_ACC_CODE_OID TO_SUB_ACC_CODE_OID, ");
			sb.append("I.AMOUNT AMOUNT ");
			sb.append("FROM INSTRUCTIONS I, INST_CODES IC ");
			sb.append("WHERE     I.INST_CODE_OID = IC.OBJID ");
			sb.append("AND IC.INST_CODE IN ('MAKBG', 'HATDG', 'KIYDG') ");
			sb.append("AND I.VL_END_DATE = ? ");
			sb.append("AND I.ISIN_MIC_OID IN ");
			sb.append("(SELECT ISIN_MIC_OID ");
			sb.append("FROM ADD_DEF_CODE_TRANS ");
			sb.append("WHERE TALIMAT_KODU IN ");
			sb.append("('MAKBC-MAKBG', 'HATDC-HATDG', 'KIYDC-KIYDG') ");
			sb.append("AND TRANSFORM_DATE = ? ");
			sb.append("AND OP_STAT = 'OK' ");
			sb.append("AND ERROR_CODE is null ) ");
			sb.append("MINUS ");
			sb.append("SELECT I.FROM_MBR_ID_OID, ");
			sb.append("I.FROM_CSD_ACC_ID_OID, ");
			sb.append("I.FROM_SUB_ACC_CODE_OID, ");
			sb.append("I.AMOUNT ");
			sb.append("FROM INSTRUCTIONS I, INST_CODES IC ");
			sb.append("WHERE     I.INST_CODE_OID = IC.OBJID ");
			sb.append("AND IC.INST_CODE IN ('MAKBC', 'HATDC', 'KIYDC') ");
			sb.append("AND I.VL_END_DATE = ? ");
			sb.append("AND I.ISIN_MIC_OID IN ");
			sb.append("(SELECT OLD_ISIN_MIC_OID ");
			sb.append("FROM ADD_DEF_CODE_TRANS ");
			sb.append("WHERE     TALIMAT_KODU IN ");
			sb.append("('MAKBC-MAKBG', 'HATDC-HATDG', 'KIYDC-KIYDG') ");
			sb.append("AND TRANSFORM_DATE = ? ");
			sb.append("AND OP_STAT = 'OK' ");
			sb.append("AND ERROR_CODE is null )  ");

			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pStatement = connection.prepareStatement(sb.toString());

			java.sql.Date yesterday = new java.sql.Date(MKKDateTimeUtil.addDays(-1).getTime().getTime());
			for (int i = 1; i < 5; i++)
				pStatement.setDate(i, yesterday);

			rs = pStatement.executeQuery();

			endTime = new MKKDateTime(false);

			SP spTemp = new SP();
			int index = 0;

			while (rs.next()) {
				spTemp.put("BATCH_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				spTemp.put("OP_DATE", startDate.toString() + startTime.toString());
				spTemp.put("MODULE_NAME", "GU80");
				spTemp.put("OP_DETAIL", "Kıymet Dönüşüm Giriş Talimat Bilgileri");

				spTemp.put("RCV_MBR_ID_OID", rs.getString("TO_MBR_ID_OID"));
				spTemp.put("RCV_ACC_ID_OID", rs.getString("TO_CSD_ACC_ID_OID"));
				spTemp.put("TO_SUB_ACC_CODE_OID", rs.getString("TO_SUB_ACC_CODE_OID"));
				spTemp.put("AMOUNT", rs.getString("AMOUNT"));

				spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				spOut = ServiceExecuter.executeInNewTx(spTemp);
				index++;

				MkkLogger.log(MkkLevel.INFO, "Kayıt sırası:" + index + " - BATCH_MSG_ID_OID:" + spTemp.getAsString("BATCH_MSG_ID_OID") + " - OP_DATE:"
						+ spTemp.getAsString("OP_DATE")
						+ " - MODULE_NAME:" + spTemp.getAsString("MODULE_NAME") + " - OP_DETAIL:" + spTemp.getAsString("OP_DETAIL") + " - MSG_ID_OID:"
						+ spTemp.getAsString("BATCH_MSG_ID_OID"));

				spTemp.clear();
			}

			if (index == 0) {

				spTemp.put("BATCH_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				spTemp.put("OP_DATE", startDate.toString() + startTime.toString());
				spTemp.put("MODULE_NAME", "GU80");
				spTemp.put("EXPLANATION", "Fark Yoktur. Prosedur baslangic zamani:" + startTime.toTimeString(":") +
						" - Prosedur bitis zamani:" + endTime.toTimeString(":"));
				spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				spOut = ServiceExecuter.executeInNewTx(spTemp);

			}
			else
				MkkLogger.log(MkkLevel.INFO, "GU80 Karşılaştırma sonucu hatalı kayıt vardır. Toplam hatalı kayıt: " + index);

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