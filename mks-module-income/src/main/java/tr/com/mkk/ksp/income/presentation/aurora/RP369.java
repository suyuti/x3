package tr.com.mkk.ksp.income.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.income.internal.IncomeUtil;

public class RP369 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String komDonemDesc = bagIn.get("COM_PERIOD_DESC").toString();

		int index = 0;
		SP sqlSp = new SP();
	
		String incExpFuncCodes = IncomeUtil.getIncExpFuncCodes();
        
		StringBuilder strbuffer = new StringBuilder();
		strbuffer.append(" SELECT                                                   ");
		strbuffer.append("      '" + komDonemDesc + "' DONEM,                       ");
		strbuffer.append("       MEM.MBR_ID UYE_KODU, AIM.MBR_ACC_NO HESAP_NO,      ");
		strbuffer.append("       SUM(AI.KOMISYON) MKS_KOMISYON, SUM(AI.BSMV) BSMV   ");
		strbuffer.append("  FROM ACCOUNTS_INCOME AI, MEMBERS MEM, ACCS_IN_MBRS AIM  ");
		strbuffer.append(" WHERE AI.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID             ");
		strbuffer.append("   AND AI.MBR_ID_OID = MEM.OBJID                          ");
		strbuffer.append("   AND AI.RECORD_STATUS = 'A'                             ");
		strbuffer.append("   AND MEM.RECORD_STATUS = 'A'                            ");
		strbuffer.append("   AND AI.FUNC_CODE NOT IN (" + incExpFuncCodes + ")      ");

		if (bagIn.existsBagKey("MBR_ID") && !bagIn.get("MBR_ID").toString().equals("")) {
			strbuffer.append(" AND MEM.MBR_ID = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}
		if (bagIn.existsBagKey("COM_PERIOD") && !bagIn.get("COM_PERIOD").toString().equals("")) {
			strbuffer.append(" AND AI.STORAGE_PERIOD = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("COM_PERIOD").toString());
			index++;
		}
		if (bagIn.existsBagKey("ACC_NO") && !bagIn.get("ACC_NO").toString().equals("")) {
			strbuffer.append(" AND AIM.MBR_ACC_NO = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ACC_NO").toString());
			index++;
		}
		strbuffer.append(" GROUP BY  MEM.MBR_ID, AIM.MBR_ACC_NO ");
		sqlSp.put("SQL_STR", strbuffer.toString());

		return sqlSp;
	}

}
