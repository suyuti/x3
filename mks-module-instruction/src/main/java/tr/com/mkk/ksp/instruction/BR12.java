package tr.com.mkk.ksp.instruction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;

@Component(name = MksComponent.Instruction)
public class BR12 {

	private static final String BR12_FILE_EXTENSION = ".csv";

	public BR12() {
	}

	@MksService(serviceName = MksServiceEnum.MKK_INST_PROCESS_BR12)
	public SP process(SP spIn) throws KSPException {

		SP spOut = null;
		try {

			MKKDateTime mkkDate = new MKKDateTime(true);
			mkkDate = MKKDateTimeUtil.addDays(mkkDate, -1);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_OP_MBR_BALANCES_BY_DATE);
			serviceSP.put("BALANCE_DATE", mkkDate.toString());
			serviceSP.put("OP_MEMBER_CODE", KSPConstants.TAKASBANK_CODE);

			spOut = ServiceExecuter.execute(serviceSP);

			StringBuilder strBuff = new StringBuilder();

			spIn.put(KSPConstants.JOB_QUERY_SIZE, spOut.getSize("BALANCE_TABLE"));

			for (int i = 0; i < spOut.getSize("BALANCE_TABLE"); i++) {
				strBuff.append(spOut.get("BALANCE_TABLE", i, "BAL_DATE") + ",");
				strBuff.append(spOut.get("BALANCE_TABLE", i, "MBR_ID") + ",");
				strBuff.append(spOut.get("BALANCE_TABLE", i, "MBR_ACC_NO") + ",");
				strBuff.append(spOut.get("BALANCE_TABLE", i, "SUB_ACC_CODE") + ",");
				strBuff.append(spOut.get("BALANCE_TABLE", i, "ISIN") + ",");
				strBuff.append(spOut.get("BALANCE_TABLE", i, "ADD_DEF_CODE") + ",");
				strBuff.append(spOut.get("BALANCE_TABLE", i, "BALANCE") + "\n");
			}
			spOut = null;
			String fileName = mkkDate.toString() + "TB" + BR12_FILE_EXTENSION;

			FileUtil.writeTextToFile(fileName, strBuff.toString(), null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_MKK, fileName);

			InstructionUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "HATASIZ", false);
		}
		catch (Exception e) {
			KSPException kex = new KSPException(e);
			InstructionUtil.call_NOTIFICATION(spIn, "1", kex.getCode(), kex.getMessage(), false);
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	// BR12
	/*
	 * INSTRUCTION_GET_OP_MBR_BALANCES_BY_DATE input: {BALANCE_DATE,
	 * OP_MEMBER_CODE } output: BALANCE_TABLE", j, "MIC" BALANCE_TABLE", j, "
	 * ISIN" BALANCE_TABLE", j, "ADD_DEF_CODE" BALANCE_TABLE", j, "BALANCE"
	 * BALANCE_TABLE", j, "MBR_ID" BALANCE_TABLE", j, "MBR_ACC_NO" BALANCE_TABLE
	 * ", j, "SUB_ACC_CODE"
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_OP_MBR_BALANCES_BY_DATE)
	public SP getOpMbrBalancesByDate(SP spin) throws KSPException {
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			String balDate = spin.getAsString("BALANCE_DATE");
			String opMbrId = spin.getAsString("OP_MEMBER_CODE");
			String br12Hint = CacheUtil.getGeneralParamByKeyCode("BR12_BALANCE_SQL_HINT", "/*+ FULL(b)*/").getKeyValue();
			String[] exceptedIsinsArray = InstructionUtil.getExceptedIsinsArray();

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			StringBuilder sqlBuffer = new StringBuilder();
			sqlBuffer.append(" SELECT" + br12Hint);
			sqlBuffer.append("mic.MIC as mic, ");
			sqlBuffer.append("i.ISIN as isin, ");
			sqlBuffer.append("sad.ADD_DEF_CODE as adddefCode, ");
			sqlBuffer.append("b.BALANCE as balance, ");
			sqlBuffer.append("m2.MBR_ID as mbrId, ");
			sqlBuffer.append("aim.MBR_ACC_NO as mbrAccNo, ");
			sqlBuffer.append("subacc.SUB_ACC_CODE as subAcc ");
			sqlBuffer.append("FROM ACCS_IN_MBRS aim, ");
			sqlBuffer.append("BALANCES b, ");
			sqlBuffer.append("SUB_ACCOUNTS subacc, ");
			sqlBuffer.append("SEC_ADDITIONAL_DEFS sad, ");
			sqlBuffer.append("ISINS_MICS im, ");
			sqlBuffer.append("MEMBERS m1, ");
			sqlBuffer.append("MEMBERS m2, ");
			sqlBuffer.append("MEMBER_CLASSES mc, ");
			sqlBuffer.append("MICS mic, ");
			sqlBuffer.append("ISINS i ");
			sqlBuffer.append("WHERE  aim.RECORD_STATUS = 'A' ");
			sqlBuffer.append("AND subacc.RECORD_STATUS = 'A' ");
			sqlBuffer.append("AND sad.RECORD_STATUS = 'A' ");
			sqlBuffer.append("AND im.RECORD_STATUS = 'A' ");
			sqlBuffer.append("AND m1.RECORD_STATUS = 'A' ");
			sqlBuffer.append("AND mc.RECORD_STATUS = 'A' ");
			sqlBuffer.append("AND mic.RECORD_STATUS = 'A' ");
			sqlBuffer.append("AND i.RECORD_STATUS = 'A' ");
			sqlBuffer.append("AND m2.RECORD_STATUS = 'A' ");
			sqlBuffer.append("AND aim.MBR_ID_OID = m2.OBJID ");
			sqlBuffer.append("AND im.MIC_OID = mic.OBJID ");
			sqlBuffer.append("AND im.ISIN_OID = i.OBJID ");
			sqlBuffer.append("AND m2.OP_MBR_ID_OID = m1.OBJID ");
			sqlBuffer.append("AND aim.MBR_ID_OID = m2.OBJID ");
			sqlBuffer.append("AND m1.MBR_ID = ? ");
			sqlBuffer.append("AND mc.MBR_CLASS_CODE != 'IH' ");
			sqlBuffer.append("AND aim.MBR_ID_OID = m2.OBJID ");
			sqlBuffer.append("AND m2.MBR_CLASS_CODE_OID = mc.OBJID ");
			sqlBuffer.append("AND b.SUB_ACC_CODE_OID = subacc.OBJID ");
			sqlBuffer.append("AND b.ADD_DEF_CODE_OID = sad.OBJID ");
			sqlBuffer.append("AND b.ISIN_MIC_OID = im.OBJID ");
			sqlBuffer.append("AND b.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID ");
			sqlBuffer.append("AND b.MBR_ID_OID = m2.OBJID ");
			sqlBuffer.append("AND aim.MBR_ID_OID = m2.OBJID ");
			sqlBuffer.append("AND b.BAL_TARIH <= TO_DATE (?, 'yyyymmdd') ");
			sqlBuffer.append("AND b.VALID_UNTIL > TO_DATE (?, 'yyyymmdd') ");
			
			if(exceptedIsinsArray != null && exceptedIsinsArray.length>0) {
				StringBuilder inStatement = new StringBuilder("");
				for(int k=0;k<exceptedIsinsArray.length;k++) {
					inStatement.append("?,");
				}						
				sqlBuffer.append("AND i.ISIN not in ("+StringUtils.removeEnd(inStatement.toString(), ",")+") ");
			}
			
			sqlBuffer.append("AND b.BALANCE > 0 ");
			sqlBuffer.append("ORDER BY m2.MBR_ID,aim.MBR_ACC_NO,subacc.SUB_ACC_CODE,mic.MIC,i.ISIN,sad.ADD_DEF_CODE ");

			pstmt = conn.prepareStatement(sqlBuffer.toString());
			int index = 0;
			pstmt.setString(++index, opMbrId);
			pstmt.setString(++index, balDate);
			pstmt.setString(++index, balDate);
			
			if(exceptedIsinsArray != null && exceptedIsinsArray.length > 0) {
				for(String isin : exceptedIsinsArray) {
					pstmt.setString(++index, isin);
				}
			}


			
			result = pstmt.executeQuery();
			int i = 0;
			while (result.next()) {
				spout.put("BALANCE_TABLE", i, "OrderSeqNo", i + 1);
				spout.put("BALANCE_TABLE", i, "MIC", result.getString("mic"));
				spout.put("BALANCE_TABLE", i, "ISIN", result.getString("isin"));
				spout.put("BALANCE_TABLE", i, "ADD_DEF_CODE", result.getString("adddefCode"));
				spout.put("BALANCE_TABLE", i, "BALANCE", result.getBigDecimal("balance").toString());
				spout.put("BALANCE_TABLE", i, "MBR_ID", result.getString("mbrId"));
				spout.put("BALANCE_TABLE", i, "MBR_ACC_NO", result.getString("mbrAccNo"));
				spout.put("BALANCE_TABLE", i, "SUB_ACC_CODE", result.getString("subAcc"));
				spout.put("BALANCE_TABLE", i, "BAL_DATE", balDate);
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return spout;
	}

}