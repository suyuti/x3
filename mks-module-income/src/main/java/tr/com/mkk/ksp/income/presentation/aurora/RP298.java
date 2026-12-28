package tr.com.mkk.ksp.income.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
public class RP298 extends AbstractReport {

	private static final String NO_ACCESS = "N";
	private static final String HAS_ACCESS = "Y";
	private static final String FIRST_MONTH = "01";
	private static final String LAST_MONTH = "12";

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String komDonemDesc = bagIn.get("COM_PERIOD_DESC").toString();
		String gelirTuru    = "";
		String accNo        = bagIn.get("ACC_NO").toString();

		if (!bagIn.get("cbGE").toString().equals(""))
			gelirTuru = bagIn.get("cbGE").toString();

		if (gelirTuru.equals("") && accNo.equals(""))
			ExceptionHandler.throwCSException("Gelir Türü seçimi yapılması zorunludur.");

		int index = 0;
		SP sqlSp = new SP();
		
		String incExpFuncCodes = IncomeUtil.getIncExpFuncCodes();
		
		StringBuilder sb = new StringBuilder();
		sb.append(" SELECT '" + komDonemDesc + "' DONEM, MEM.MBR_ID UYE_KODU, AIM.MBR_ACC_NO HESAP_NO, AI.FUNC_CODE KOMISYON_TURU, ");
		sb.append(" 	   AI.DESCRIPTION ACIKLAMA, AI.MATRAH MATRAH, AI.KOMISYON KOMISYON, AI.BSMV BSMV                           ");
		sb.append("   FROM ACCOUNTS_INCOME AI, MEMBERS MEM, ACCS_IN_MBRS AIM                                                       ");
		sb.append("  WHERE AI.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID AND AI.MBR_ID_OID = MEM.OBJID                                    ");
		sb.append("    AND AI.RECORD_STATUS='A' AND MEM.RECORD_STATUS='A'                                                          ");
		sb.append("    AND KOMISYON > 0                                                                                            ");
		sb.append("    AND MEM.MBR_ID = ? AND AI.STORAGE_PERIOD = ?                                                                ");
		sb.append("    AND AI.FUNC_CODE NOT IN (" + incExpFuncCodes + ")                                                           ");
		
		if (!gelirTuru.equals("")) 
			sb.append(" AND AI.FUNC_CODE = ? ");
		
		if (!accNo.equals("")) 
			sb.append(" AND AIM.MBR_ACC_NO = ? ");
		
		sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", bagIn.get("MBR_ID").toString());
		sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", bagIn.get("COM_PERIOD").toString());

		if (!gelirTuru.equals("")) 
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", gelirTuru);
		

		if (!accNo.equals("")) 
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", accNo);
		

		sqlSp.put(PARAM_KEY_SQL_STR, sb.toString());

		return sqlSp;
	}

	/**
	 * 
	 * MKK_INCOME_PERIOD_FILL
	 * 
	 * @param bagin
	 * 
	 * @return
	 * 
	 * @throws CSException
	 * 
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_PERIOD_FILL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_PERIOD_FILL)
 public static CSBag periodInit(CSBag bagin) throws CSException {
		CSBag outbag = new CSBag();
		String[] month = { "OCAK", "ŞUBAT", "MART", "NİSAN", "MAYIS", "HAZİRAN",
				"TEMMUZ", "AĞUSTOS", "EYLÜL", "EKİM", "KASIM", "ARALIK" };
		int i = 0;
		try {
			String today = MKKDateTimeUtil.formatAsYearMonth();
			int stYear = MKKDateTimeUtil.addYears(-1).getYear();
			String period = "";
			outbag.put("LAST_PERIOD", today);
			int stMnth = new MKKDateTime(true).getMonth();
			period = String.valueOf(stYear) + (stMnth < 10 ? ("0" + String.valueOf(stMnth)) : String.valueOf(stMnth));
			while (period.compareTo(today) < 0) {
				outbag.put("LIST", i, 0, period);
				outbag.put("LIST", i, 1, String.valueOf(stYear) + " - " + month[stMnth - 1]);
				outbag.put("LAST_PERIOD_FOR_COMBO", String.valueOf(stYear) + " - " + month[stMnth - 1]);
				i++;
				if (stMnth == 12) {
					stYear++;
					stMnth = 1;
				}
				else {
					stMnth++;
				}
				period = String.valueOf(stYear) + (stMnth < 10 ? ("0" + String.valueOf(stMnth)) : String.valueOf(stMnth));

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outbag;
	}

	// MKK_RP238_CONTROL_MBR_ACCESS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RP238_CONTROL_MBR_ACCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RP238_CONTROL_MBR_ACCESS)
 public static CSBag controlMbrAccess(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String activePeriod = null;
			MKKDateTime currentDate = new MKKDateTime(true);
			String currentPeriod = currentDate.toString().substring(0, currentDate.toString().length() - 2);
			// Yılın ilk ayı değil ise
			if (!currentPeriod.substring(currentPeriod.length() - 2, currentPeriod.length()).equals(FIRST_MONTH))
				activePeriod = Integer.toString((Integer.parseInt(currentPeriod) - 1));
			else {
				int year = currentDate.getYear();
				activePeriod = Integer.toString((year - 1)) + LAST_MONTH;
			}

			String comissionPeriod = inBag.get("COMMISSION_PERIOD").toString();
			String mbrId = inBag.get("MBR_ID").toString();

			if (activePeriod.equals(comissionPeriod) && !KSPConstants.MKK_CODE.equals(mbrId)) {
				String mbrAccessParam = CacheUtil.getGeneralParamByKeyCode("INCOME_REPORTS_MBR_ACCESS_PARAMETER", NO_ACCESS).getKeyValue();
				outBag.put("HAS_ACCESS", mbrAccessParam);
			}
			else {
				outBag.put("HAS_ACCESS", HAS_ACCESS);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}
}
