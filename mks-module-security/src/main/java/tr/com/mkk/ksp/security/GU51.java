package tr.com.mkk.ksp.security;

import java.sql.ResultSet;
import java.sql.Statement;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Security)
public class GU51 {

	/**
	 * <b>Servis adi: </b>MKK_RT_CHECK_PL_BALANCE <br>
	 * <b>Amac: </b>Periyodik işlem. PL_BALANCE ve BALANCE tablosu arasında uye+hesap+kıymet bazında toplama bakiye tutarlılık kontrolü yapılır. <br>
	 * <b>Spect: </b> BAKİYE FARKLILIKLARI BATCH İŞLEMİ
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_CHECK_PL_BALANCE)
	public SP checkPLBalances(SP spIn) throws KSPException {

		java.sql.Connection conn = null;
		Statement stmt = null;
		ResultSet resultBal = null;
		ResultSet resultPLBal = null;
		SP inSP = null;
		int orderSum = 0;

		try {

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stmt = conn.createStatement();
			String sqlStrBal = null;
			String sqlStrPLBal = null;
			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			String batchStarDateTime = new MKKDateTime(true).toDateString() + new MKKDateTime(false).toTimeString();
			boolean isBal = false;
			boolean isPLBal = false;

			sqlStrBal = createSqlBalanceMinusPLBalance();
			resultBal = stmt.executeQuery(sqlStrBal);
			while (resultBal.next()) {
				orderSum++;
				isBal = true;
				inSP = callServiceInsertBalanceComparision(resultBal, true, "Bakiyede fark var");
				inSP.put("BATCH_START_DATE_TIME", batchStarDateTime);
				inSP.put("MSG_ID_OID", msgIdOid);
				inSP.put("BALANCE_SQL", sqlStrBal);
				ServiceExecuter.executeInNewTx(inSP);
				inSP.clear();
			}
			resultBal.close();

			sqlStrPLBal = createSqlPLBalanceMinusBalance();
			resultPLBal = stmt.executeQuery(sqlStrPLBal);
			while (resultPLBal.next()) {
				orderSum++;
				isPLBal = true;
				inSP = callServiceInsertBalanceComparision(resultPLBal, false, "Rehinli bakiyede fark var");
				inSP.put("MSG_ID_OID", msgIdOid);
				inSP.put("BATCH_START_DATE_TIME", batchStarDateTime);
				inSP.put("MODULE_BALANCE_SQL", sqlStrPLBal);
				ServiceExecuter.executeInNewTx(inSP);
				inSP.clear();
			}

			if (!isBal && !isPLBal)
				callServiceInsertBalanceComparision(msgIdOid, batchStarDateTime);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(resultBal);
			JdbcUtil.close(resultPLBal);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return spIn;
	}

	private static SP callServiceInsertBalanceComparision(ResultSet result, boolean isAccountBalance, String description) throws KSPException {
		SP inSP = new SP();
		String todayStr = new MKKDateTime(true).toDateString();

		try {
			inSP.setServiceName(MksServiceEnum.MKK_GU_INSERT_BALANCE_COMP);
			inSP.put("MODUL_NAME", "RT");
			inSP.put("BAL_DATE", todayStr);
			inSP.put("MBR_ID_OID", result.getString("MBR_ID_OID"));
			inSP.put("CSD_ACC_ID_OID", result.getString("CSD_ACC_ID_OID"));
			inSP.put("SUB_ACC_CODE_OID", result.getString("SUB_ACC_CODE_OID"));
			inSP.put("ISIN_MIC_OID", result.getString("ISIN_MIC_OID"));
			inSP.put("ADD_DEF_CODE_OID", result.getString("ADD_DEF_CODE_OID"));
			if (isAccountBalance)
				inSP.put("ACCOUNT_BALANCE", result.getString("BALANCE"));
			else
				inSP.put("MODULE_BALANCE", result.getString("BALANCE"));

			inSP.put("DESCRIPTION", description);
			inSP.put("DIFFERENCE_FLAG", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return inSP;
	}

	private static void callServiceInsertBalanceComparision(String msgIdOid, String batchStarDateTime) throws KSPException {
		SP inSP = new SP();
		String todayStr = new MKKDateTime(true).toDateString();

		try {
			inSP.setServiceName(MksServiceEnum.MKK_GU_INSERT_BALANCE_COMP);
			inSP.put("MODUL_NAME", "RT");
			inSP.put("BAL_DATE", todayStr);
			inSP.put("BATCH_START_DATE_TIME", batchStarDateTime);
			inSP.put("BATCH_END_DATE_TIME", new MKKDateTime(true).toDateString() + new MKKDateTime(false).toTimeString());
			inSP.put("DESCRIPTION", "Fark YOktur");
			inSP.put("DIFFERENCE_FLAG", false);
			inSP.put("MSG_ID_OID", msgIdOid);

			ServiceExecuter.executeInNewTx(inSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static String createSqlBalanceMinusPLBalance() {

		String sqlStr = "SELECT b.mbr_id_oid mbr_id_oid, b.csd_acc_id_oid csd_acc_id_oid, b.sub_acc_code_oid sub_acc_code_oid, b.isin_mic_oid isin_mic_oid, "
				+
				"b.add_def_code_oid add_def_code_oid, b.balance balance " +
				"FROM balances b, " +
				" sub_accounts sub " +
				" WHERE b.sub_acc_code_oid = sub.objid " +
				" AND b.is_last = 'E' " +
				" AND b.balance !=0 " +
				" AND sub.record_status = 'A' " +
				" AND sub.sub_acc_code IN ('RHNA', 'RHNV') " +
				" MINUS" +
				" SELECT  pl.rcv_mbr_id_oid, pl.rcv_acc_id_oid, pl.rcv_subacc_no_oid, " +
				" pb.isin_mic_oid, pb.add_def_code_oid, SUM (pb.pl_balance) balance " +
				" FROM pl_balance pb, " +
				" pl_list pl " +
				" WHERE pl.objid = pb.pl_oid " +
				" AND pl.record_status = 'A' " +
				" AND pb.record_status = 'A' " +
				" AND pb.record_status = 'A' " +
				" AND pl.record_status = 'A' " +
				" AND pb.pl_balance !=0 " +
				" GROUP BY pl.rcv_mbr_id_oid, " +
				" pl.rcv_acc_id_oid, " +
				" pl.rcv_subacc_no_oid," +
				" pb.isin_mic_oid," +
				" pb.add_def_code_oid ";

		return sqlStr;

	}

	private static String createSqlPLBalanceMinusBalance() {

		String sqlStr = "SELECT   pl.rcv_mbr_id_oid mbr_id_oid, pl.rcv_acc_id_oid csd_acc_id_oid, " +
				" pl.rcv_subacc_no_oid sub_acc_code_oid, pb.isin_mic_oid isin_mic_oid," +
				" pb.add_def_code_oid add_def_code_oid, SUM (pb.pl_balance) balance " +
				" FROM pl_balance pb, pl_list pl " +
				" WHERE pl.objid = pb.pl_oid " +
				" AND pl.record_status = 'A' " +
				" AND pb.record_status = 'A' " +
				" AND pb.record_status = 'A' " +
				" AND pl.record_status = 'A' " +
				" AND pb.pl_balance !=0 " +
				" GROUP BY pl.rcv_mbr_id_oid, " +
				" pl.rcv_acc_id_oid, " +
				" pl.rcv_subacc_no_oid, " +
				" pb.isin_mic_oid, " +
				" pb.add_def_code_oid " +
				" MINUS " +
				" SELECT b.mbr_id_oid, b.csd_acc_id_oid, b.sub_acc_code_oid, b.isin_mic_oid, " +
				" b.add_def_code_oid, b.balance " +
				" FROM balances b " +
				" WHERE b.is_last = 'E' " +
				"and b.balance !=0";
		return sqlStr;

	}
}