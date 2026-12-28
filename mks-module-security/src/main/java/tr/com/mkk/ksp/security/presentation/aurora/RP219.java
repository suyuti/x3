/*
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.security.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.GeneralParam;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class RP219 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		String MODUL_NAME = bagIn.get("MODUL_NAME").toString();
		String TARIH1 = bagIn.get("TARIH1").toString();
		String TARIH2 = bagIn.get("TARIH2").toString();

		sqlStr = sqlStr
				+ " SELECT /*RP219 TALİMAT HAREKET TUTARLILIK RAPORU*/ M.MESSAGE_ID, IC.MSG_SEQ_NO, TO_CHAR(IC.OP_DATE,'DD/MM/YYYY') BATCH_DATE,  DECODE(IC.MODULE_NAME, 'AS', TO_CHAR(IC.OP_DATE,'DD/MM/YYYY'), 'BP', TO_CHAR(IC.OP_DATE,'DD/MM/YYYY'), 'HK', TO_CHAR(IC.OP_DATE,'DD/MM/YYYY'), TO_CHAR(trunc(IC.OP_DATE)-1,'DD/MM/YYYY')) OP_DATE, ";
		sqlStr = sqlStr + " MBR1.MBR_ID SDR_MBR_ID, AIM1.MBR_ACC_NO SDR_ACC_ID, SUB1.SUB_ACC_CODE SDR_SUB_ACC_CODE, ";
		sqlStr = sqlStr + " MBR2.MBR_ID RCV_MBR_ID, AIM2.MBR_ACC_NO RCV_ACC_ID, SUB2.SUB_ACC_CODE RCV_SUB_ACC_CODE, ";
		sqlStr = sqlStr + " ISIN.ISIN, MIC.MIC, SAD.ADD_DEF_CODE,   ";
		sqlStr = sqlStr + " nvl(IC.AMOUNT,0) AMOUNT, IC.MODULE_NAME, IC.OP_DETAIL, IC.EXPLANATION ";
		sqlStr = sqlStr + " FROM MEMBERS MBR1,   ";
		sqlStr = sqlStr + " ACCS_IN_MBRS AIM1,   ";
		sqlStr = sqlStr + " MEMBERS MBR2,   ";
		sqlStr = sqlStr + " ACCS_IN_MBRS AIM2, ";
		sqlStr = sqlStr + " ISINS ISIN,   ";
		sqlStr = sqlStr + " SEC_ADDITIONAL_DEFS SAD, ";
		sqlStr = sqlStr + " ISINS_MICS ISMIC,   ";
		sqlStr = sqlStr + " MICS MIC,   ";
		sqlStr = sqlStr + " SUB_ACCOUNTS SUB1, ";
		sqlStr = sqlStr + " SUB_ACCOUNTS SUB2, ";
		sqlStr = sqlStr + " INST_COMPARISIONS IC,";
		sqlStr = sqlStr + " MESSAGES M  ";
		sqlStr = sqlStr + " WHERE IC.SDR_MBR_ID_OID = MBR1.OBJID(+) ";
		sqlStr = sqlStr + " AND IC.SDR_ACC_ID_OID = AIM1.CSD_ACC_ID_OID(+) ";
		sqlStr = sqlStr + " AND IC.SDR_SUB_ACC_CODE_OID = SUB1.OBJID(+) ";
		sqlStr = sqlStr + " AND IC.RCV_MBR_ID_OID = MBR2.OBJID(+)  ";
		sqlStr = sqlStr + " AND IC.RCV_ACC_ID_OID = AIM2.CSD_ACC_ID_OID(+) ";
		sqlStr = sqlStr + " AND IC.RCV_SUB_ACC_CODE_OID = SUB2.OBJID(+) ";
		sqlStr = sqlStr + " AND IC.ISIN_MIC_OID = ISMIC.OBJID(+)  ";
		sqlStr = sqlStr + " AND IC.ADD_DEF_CODE_OID = SAD.OBJID(+)  ";
		sqlStr = sqlStr + " AND ISMIC.ISIN_OID = ISIN.OBJID(+)  ";
		sqlStr = sqlStr + " AND ISMIC.MIC_OID = MIC.OBJID(+)  ";
		sqlStr = sqlStr + " AND IC.MSG_ID_OID = M.OBJID(+)  ";
		sqlStr = sqlStr + " AND IC.RECORD_STATUS = 'A'  ";
		sqlStr = sqlStr + " AND (MBR1.RECORD_STATUS='A' OR MBR1.OBJID IS NULL)  ";
		sqlStr = sqlStr + " AND (AIM1.RECORD_STATUS = 'A' OR AIM1.OBJID IS NULL)  ";
		sqlStr = sqlStr + " AND (SUB1.RECORD_STATUS = 'A' OR SUB1.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND (MBR2.RECORD_STATUS='A' OR MBR2.OBJID IS NULL)  ";
		sqlStr = sqlStr + " AND (AIM2.RECORD_STATUS = 'A' OR AIM2.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND (SUB2.RECORD_STATUS = 'A' OR SUB2.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND (ISIN.RECORD_STATUS = 'A' OR ISIN.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND (MIC.RECORD_STATUS = 'A' OR MIC.OBJID IS NULL)  ";
		sqlStr = sqlStr + " AND (SAD.RECORD_STATUS ='A' OR SAD.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND (ISMIC.RECORD_STATUS= 'A' OR ISMIC.OBJID IS NULL)  ";
		sqlStr = sqlStr + " AND (M.RECORD_STATUS = 'A' OR M.OBJID IS NULL)   ";
		sqlStr = sqlStr + " AND IC.MODULE_NAME like ?   ";
		sqlStr = sqlStr + " AND trunc(IC.OP_DATE) BETWEEN  TO_DATE(NVL(?,'00010101'), 'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD')  ";

		sqlStr = sqlStr + " ORDER BY M.MESSAGE_ID, IC.MSG_SEQ_NO ";

		sqlSp.put("SQL_STR", sqlStr);

		sqlSp.put("PARAMS", index, "-1", MODUL_NAME + "%");
		index++;
		sqlSp.put("PARAMS", index, "-1", TARIH1);
		index++;
		sqlSp.put("PARAMS", index, "-1", TARIH2);
		index++;

		return sqlSp;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_RP219_GET_MODULE_NAMES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RP219_GET_MODULE_NAMES)
 public static CSBag getModules(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String[] modules;

		try {
			GeneralParam moduleParam = CacheUtil.getGeneralParamByKeyCode("RP219_MODULE_NAMES");
			if (null != moduleParam) {
				String moduleParams = moduleParam.getKeyValue();
				String pattern = ",";
				modules = moduleParams.split(pattern);
				for (int i = 0; i < modules.length; i++) {
					outBag.put("MODULE_LIST", i, KSPConstants.EBML_COMBO_BOX_KEY, modules[i]);
					outBag.put("MODULE_LIST", i, KSPConstants.EBML_COMBO_BOX_VALUE, modules[i + 1]);
					i++;
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN," getModules >> Method failed but ignored: "+e.getMessage()); 
		}

		return outBag;
	}
}
