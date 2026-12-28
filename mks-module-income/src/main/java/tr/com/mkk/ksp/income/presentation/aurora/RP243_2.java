package tr.com.mkk.ksp.income.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INC_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
public class RP243_2 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("/* RP243_2 Komisyon Bagisiklik Raporu(Kiymet) */     ");
		queryBuilder.append(" SELECT indef.inc_code inc_code,                     ");
		queryBuilder.append("        mic.mic||'-'||isin.isin||'-'||incexpisinmic.open_close_flag exp_mic_isin_adddef,");
		queryBuilder.append("        isin.isin_desc isin_desc                     ");
		queryBuilder.append("        FROM incexp_isinmics incexpisinmic,          ");
		queryBuilder.append("        income_defs indef,                           ");
		queryBuilder.append("        isins_mics isinmic,                          ");
		queryBuilder.append("        isins isin, mics mic                         ");
		queryBuilder.append(" WHERE  incexpisinmic.record_status  = 'A'           "); 
		queryBuilder.append("   AND  indef.record_status          = 'A'           ");
		queryBuilder.append("   AND  isinmic.record_status        = 'A'           ");
		queryBuilder.append("   AND  isin.record_status           = 'A'           ");
		queryBuilder.append("   AND  mic.record_status            = 'A'           ");
		queryBuilder.append("   AND  incexpisinmic.income_def_oid = indef.objid   ");
		queryBuilder.append("   AND  incexpisinmic.isin_mic_oid   = isinmic.objid ");
		queryBuilder.append("   AND  isinmic.isin_oid             = isin.objid    ");
		queryBuilder.append("   AND  isinmic.mic_oid              = mic.objid     ");
		
		SP sqlSp = new SP();
		
		if (bagIn.existsBagKey(PARAM_KEY_INC_TYPE_OID) && !(bagIn.get(PARAM_KEY_INC_TYPE_OID).toString().equals("") || bagIn.get(PARAM_KEY_INC_TYPE_OID).toString().equals("0"))) {
			queryBuilder.append("AND indef.objid = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", bagIn.get(PARAM_KEY_INC_TYPE_OID).toString());
		}

		if (bagIn.existsBagKey(PARAM_KEY_MIC) && !bagIn.get(PARAM_KEY_MIC).toString().equals("")) {
			queryBuilder.append("AND  mic.mic = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", bagIn.get(PARAM_KEY_MIC).toString());
		}

		if (bagIn.existsBagKey(PARAM_KEY_ISIN) && !bagIn.get(PARAM_KEY_ISIN).toString().equals("")) {
			checkIsinActive(bagIn.get(PARAM_KEY_ISIN).toString());
			
			queryBuilder.append("AND isin.isin = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", bagIn.get(PARAM_KEY_ISIN).toString());
		}

		if (bagIn.existsBagKey(PARAM_KEY_SEC_STAT) && !bagIn.get(PARAM_KEY_SEC_STAT).toString().equals("") && 
				(bagIn.get(PARAM_KEY_SEC_STAT).toString().equals(KSPConstants.AKTIF) || bagIn.get(PARAM_KEY_SEC_STAT).toString().equals(KSPConstants.PASIF))) {
			queryBuilder.append("AND isinmic.sec_stat = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", bagIn.get(PARAM_KEY_SEC_STAT).toString());
		}

		if (bagIn.existsBagKey(PARAM_KEY_ADD_DEF_CODE) && !bagIn.get(PARAM_KEY_ADD_DEF_CODE).toString().equals("")) {
			queryBuilder.append("AND incexpisinmic.open_close_flag = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", bagIn.get(PARAM_KEY_ADD_DEF_CODE).toString());
		}

		queryBuilder.append("ORDER BY indef.inc_code, exp_mic_isin_adddef ");

		sqlSp.put(PARAM_KEY_SQL_STR, queryBuilder.toString());

		return sqlSp;

	}

	private static void checkIsinActive(String isin) throws KSPException, CSException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		tempSp.put(PARAM_KEY_ISIN, isin);
		tempSp = ServiceExecuter.execute(tempSp);

		String secStat = tempSp.getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_SEC_STAT);

		if (secStat.equals(KSPConstants.PASIF))
			ExceptionHandler.throwCSException("Girilen ISIN'ın durumu aktif olmalıdır.");
	}

}
