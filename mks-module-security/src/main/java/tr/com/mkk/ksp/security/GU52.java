package tr.com.mkk.ksp.security;

import java.sql.Connection;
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
public class GU52 {
	/**
	 * <b>Servis adi: </b>MKK_HC_CHECK_DIST_BALANCE <br>
	 * <b>Amac: </b>Periyodik işlem. DIST_BALANCE ve BALANCE tablosu arasında uye+hesap+kıymet bazında toplama bakiye tutarlılık kontrolü yapılır. <br>
	 * <b>Spect: </b> BAKİYE FARKLILIKLARI BATCH İŞLEMİ
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC_CHECK_DIST_BALANCE)
	public SP checkDistBalance(SP spIn) throws KSPException {
		Connection conn = null;
		Statement stmt = null;
		ResultSet result = null;
		SP controlSP;
		String sqlStr;
		boolean recordFound = false;
		String startDate = new MKKDateTime(true).toDateString() + new MKKDateTime(false).toTimeString();
		int orderSum = 0;

		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stmt = conn.createStatement();
			String msgIdOid = spIn.getAsString("MESSAGE_OID");

			sqlStr = createSqlStr1();
			result = stmt.executeQuery(sqlStr);

			while (result.next()) {
				orderSum++;
				controlSP = new SP();
				controlSP.put("MSG_ID_OID", msgIdOid);
				controlSP.put("BATCH_START_DATE_TIME", startDate);
				controlSP.put("BALANCE_SQL", sqlStr);
				controlSP.setServiceName(MksServiceEnum.MKK_GU_INSERT_BALANCE_COMP);
				controlSP.putAll(callServiceInsertBalanceComparision(result, true));
				ServiceExecuter.executeInNewTx(controlSP);
				recordFound = true;
			}

			sqlStr = createSqlStr2();
			result = stmt.executeQuery(sqlStr);

			while (result.next()) {
				orderSum++;
				controlSP = new SP();
				controlSP.put("MSG_ID_OID", msgIdOid);
				controlSP.put("BATCH_START_DATE_TIME", startDate);
				controlSP.put("MODULE_BALANCE_SQL", sqlStr);
				controlSP.setServiceName(MksServiceEnum.MKK_GU_INSERT_BALANCE_COMP);
				controlSP.putAll(callServiceInsertBalanceComparision(result, false));
				ServiceExecuter.executeInNewTx(controlSP);
				recordFound = true;
			}

			if (!recordFound)
				callServiceInsertBalanceComparision(startDate, msgIdOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
			JdbcUtil.close(result);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spIn;
	}

	private static void callServiceInsertBalanceComparision(String startDate, String msgIdOid) throws KSPException {
		SP inSP = new SP();
		String todayStr = new MKKDateTime(true).toDateString();

		try {
			inSP.setServiceName(MksServiceEnum.MKK_GU_INSERT_BALANCE_COMP);
			inSP.put("MODUL_NAME", KSPConstants.HACIZ_ISLEMLERI);
			inSP.put("BAL_DATE", todayStr);
			inSP.put("BATCH_START_DATE_TIME", startDate);
			inSP.put("BATCH_END_DATE_TIME", new MKKDateTime(true).toDateString() + new MKKDateTime(false).toTimeString());
			inSP.put("DESCRIPTION", "Fark Yoktur");
			inSP.put("DIFFERENCE_FLAG", false);
			inSP.put("MSG_ID_OID", msgIdOid);

			ServiceExecuter.executeInNewTx(inSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static String createSqlStr1() {
		String sqlStr = "";
		sqlStr += " SELECT B.MBR_ID_OID MBR_ID_OID, B.CSD_ACC_ID_OID CSD_ACC_ID_OID, B.SUB_ACC_CODE_OID SUB_ACC_CODE_OID, ";
		sqlStr += " B.ISIN_MIC_OID ISIN_MIC_OID, B.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, B.BALANCE BALANCE ";
		sqlStr += " FROM BALANCES B, SUB_ACCOUNTS SUB ";// , ISINS ISIN,
														// ISINS_MICS ISINMIC ";
		sqlStr += " WHERE B.IS_LAST = 'E' ";
		sqlStr += " AND B.SUB_ACC_CODE_OID = SUB.OBJID ";
		sqlStr += " AND SUB.SUB_ACC_CODE = 'HACZ' ";
		sqlStr += " AND B.BALANCE != 0 ";
		sqlStr += " AND SUB.RECORD_STATUS = 'A' ";
		sqlStr += " MINUS ";
		sqlStr += " ( ";
		sqlStr += " SELECT B.MBR_ID_OID MBR_ID_OID, B.CSD_ACC_ID_OID CSD_ACC_ID_OID, B.SUB_ACC_CODE_OID SUB_ACC_CODE_OID, ";
		sqlStr += " B.ISIN_MIC_OID ISIN_MIC_OID, B.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, SUM(B.BALANCE) BALANCE ";
		sqlStr += " FROM ";
		sqlStr += " ( ";
		sqlStr += " SELECT ";
		sqlStr += " DL.FROM_MBR_ID_OID MBR_ID_OID, DL.FROM_CSD_ACC_ID_OID CSD_ACC_ID_OID, 'HACZ' SUB_ACC_CODE_OID, ";
		sqlStr += " DB.ISIN_MIC_OID ISIN_MIC_OID, DB.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, DB.AMOUNT BALANCE ";
		sqlStr += " FROM ";
		sqlStr += " DIST_LISTS DL, DIST_BALANCES DB ";// , ISINS ISIN,
														// ISINS_MICS ISINMIC ";
		sqlStr += " WHERE DL.OBJID = DB.DIST_LIST_OID ";
		sqlStr += " AND DB.AMOUNT != 0 ";
		sqlStr += " AND DL.RECORD_STATUS ='A' ";
		sqlStr += " AND DB.RECORD_STATUS = 'A' ";
		sqlStr += " AND DL.PL_LIST_OID IS NULL ";
		sqlStr += " UNION ALL ";
		sqlStr += " SELECT ";
		sqlStr += " PL.SDR_MBR_ID_OID MBR_ID_OID, PL.SDR_ACC_ID_OID CSD_ACC_ID_OID, 'HACZ' SUB_ACC_CODE_OID, ";
		sqlStr += " DB.ISIN_MIC_OID ISIN_MIC_OID, DB.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, DB.AMOUNT BALANCE ";
		sqlStr += " FROM ";
		sqlStr += " DIST_LISTS DL, DIST_BALANCES DB, PL_LIST PL ";// , ISINS
																	// ISIN,
																	// ISINS_MICS
																	// ISINMIC,
																	// ";
		sqlStr += " WHERE ";
		sqlStr += " DL.OBJID = DB.DIST_LIST_OID ";
		sqlStr += " AND DL.PL_LIST_OID = PL.OBJID ";
		sqlStr += " AND DB.AMOUNT != 0 ";
		sqlStr += " AND DL.RECORD_STATUS ='A' ";
		sqlStr += " AND DB.RECORD_STATUS = 'A' ";
		sqlStr += " AND PL.RECORD_STATUS = 'A' ";
		sqlStr += " AND DL.PL_LIST_OID IS NOT NULL ";
		sqlStr += " ) B ";
		sqlStr += " GROUP BY B.MBR_ID_OID , B.CSD_ACC_ID_OID , B.SUB_ACC_CODE_OID , ";
		sqlStr += " B.ISIN_MIC_OID , B.ADD_DEF_CODE_OID ";
		sqlStr += " ) ";

		return sqlStr;
	}

	private static String createSqlStr2() {
		String sqlStr = "";
		sqlStr += " ( ";
		sqlStr += " SELECT B.MBR_ID_OID MBR_ID_OID, B.CSD_ACC_ID_OID CSD_ACC_ID_OID, B.SUB_ACC_CODE_OID SUB_ACC_CODE_OID, ";
		sqlStr += " B.ISIN_MIC_OID ISIN_MIC_OID, B.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, SUM(B.BALANCE) BALANCE ";
		sqlStr += " FROM ";
		sqlStr += " ( ";
		sqlStr += " SELECT ";
		sqlStr += " DL.FROM_MBR_ID_OID MBR_ID_OID, DL.FROM_CSD_ACC_ID_OID CSD_ACC_ID_OID, 'HACZ' SUB_ACC_CODE_OID, ";
		sqlStr += " DB.ISIN_MIC_OID ISIN_MIC_OID, DB.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, DB.AMOUNT BALANCE ";
		sqlStr += " FROM ";
		sqlStr += " DIST_LISTS DL, DIST_BALANCES DB ";// , ISINS ISIN,
														// ISINS_MICS ISINMIC ";
		sqlStr += " WHERE ";
		sqlStr += " DL.OBJID = DB.DIST_LIST_OID ";
		sqlStr += " AND DB.AMOUNT != 0 ";
		sqlStr += " AND DL.RECORD_STATUS ='A' ";
		sqlStr += " AND DB.RECORD_STATUS = 'A' ";
		sqlStr += " AND DL.PL_LIST_OID IS NULL ";
		sqlStr += " UNION ALL ";
		sqlStr += " SELECT ";
		sqlStr += " PL.SDR_MBR_ID_OID MBR_ID_OID, PL.SDR_ACC_ID_OID CSD_ACC_ID_OID, 'HACZ' SUB_ACC_CODE_OID, ";
		sqlStr += " DB.ISIN_MIC_OID ISIN_MIC_OID, DB.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, DB.AMOUNT BALANCE ";
		sqlStr += " FROM ";
		sqlStr += " DIST_LISTS DL, DIST_BALANCES DB, PL_LIST PL ";// ISINS ISIN,
																	// ISINS_MICS
																	// ISINMIC,
																	// ";
		sqlStr += " WHERE ";
		sqlStr += " DL.OBJID = DB.DIST_LIST_OID ";
		sqlStr += " AND DL.PL_LIST_OID = PL.OBJID ";
		sqlStr += " AND DB.AMOUNT != 0 ";
		sqlStr += " AND DL.RECORD_STATUS ='A' ";
		sqlStr += " AND DB.RECORD_STATUS = 'A' ";
		sqlStr += " AND PL.RECORD_STATUS = 'A' ";
		sqlStr += " AND DL.PL_LIST_OID IS NOT NULL ";
		sqlStr += " ) B ";
		sqlStr += " GROUP BY B.MBR_ID_OID , B.CSD_ACC_ID_OID , B.SUB_ACC_CODE_OID , ";
		sqlStr += " B.ISIN_MIC_OID , B.ADD_DEF_CODE_OID ";
		sqlStr += " ) ";
		sqlStr += " MINUS ";
		sqlStr += " ( ";
		sqlStr += " SELECT B.MBR_ID_OID MBR_ID_OID, B.CSD_ACC_ID_OID CSD_ACC_ID_OID, B.SUB_ACC_CODE_OID SUB_ACC_CODE_OID, ";
		sqlStr += " B.ISIN_MIC_OID ISIN_MIC_OID, B.ADD_DEF_CODE_OID ADD_DEF_CODE_OID, B.BALANCE BALANCE ";
		sqlStr += " FROM ";
		sqlStr += " BALANCES B, SUB_ACCOUNTS SUB ";// , ISINS ISIN, ISINS_MICS
													// ISINMIC ";
		sqlStr += " WHERE ";
		sqlStr += " B.IS_LAST = 'E' ";
		sqlStr += " AND B.SUB_ACC_CODE_OID = SUB.OBJID ";
		sqlStr += " AND SUB.SUB_ACC_CODE = 'HACZ' ";
		sqlStr += " AND B.BALANCE != 0 ";
		sqlStr += " AND SUB.RECORD_STATUS = 'A' ";
		sqlStr += " ) ";

		return sqlStr;
	}

	private static SP callServiceInsertBalanceComparision(ResultSet result, boolean isAccountBalance) throws KSPException {
		SP inSP = new SP();
		String todayStr = new MKKDateTime(true).toDateString();

		try {
			inSP.put("MODUL_NAME", KSPConstants.HACIZ_ISLEMLERI);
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
			inSP.put("DESCRIPTION", "");
			inSP.put("DIFFERENCE_FLAG", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return inSP;
	}
}