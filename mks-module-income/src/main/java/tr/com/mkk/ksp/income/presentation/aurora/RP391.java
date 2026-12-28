package tr.com.mkk.ksp.income.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author ecirpan
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP391 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP spOut = new SP();
		String uyeKodu = bagIn.get("UYE_KODU").toString();
		String komisyon_donemi = bagIn.get("DONEM").toString();
		String hesapNo = bagIn.get("HESAP_NO").toString();

		String recordExists = "-1";

		StringBuilder strSql = new StringBuilder();
		strSql.append("SELECT CONCAT (	");
		strSql.append("          TO_CHAR (TO_DATE (SUB_RESULTS.STORAGE_PERIOD, 'YYYYMM'), 'YYYY'),	");
		strSql.append("          CONCAT (	");
		strSql.append("             ' - ',	");
		strSql.append("             DECODE (	");
		strSql.append("                TO_CHAR (TO_DATE (SUB_RESULTS.STORAGE_PERIOD, 'YYYYMM'), 'MM'),	");
		strSql.append("                '01', 'OCAK',	");
		strSql.append("                '02', 'ŞUBAT',	");
		strSql.append("                '03', 'MART',	");
		strSql.append("                '04', 'NİSAN',	");
		strSql.append("                '05', 'MAYIS',	");
		strSql.append("                '06', 'HAZİRAN',	");
		strSql.append("                '07', 'TEMMUZ',	");
		strSql.append("                '08', 'AĞUSTOS',	");
		strSql.append("                '09', 'EYLÜL',	");
		strSql.append("                '10', 'EKİM',	");
		strSql.append("                '11', 'KASIM',	");
		strSql.append("                '12', 'ARALIK')))	");
		strSql.append("          KOMISYON_DONEMI,	");
		strSql.append("       TO_CHAR (SUB_RESULTS.INST_DATE, 'DD/MM/YYYY') ISLEM_TARIHI,	");
		strSql.append("       SUB_RESULTS.FROM_MBR_ID GONDEREN_UYE,	");
		strSql.append("       SUB_RESULTS.FROM_MBR_ACC_NO GONDEREN_HESAP, ");
		strSql.append("       DECODE (SUB_RESULTS.TRANS_REASON,	");
		strSql.append("               '1', 'Devir',	");
		strSql.append("               '3', 'BİST İşlemleri', ");
		strSql.append("               '7', 'Ödünç', ");
		strSql.append("               '12','Ödünç İadesi')	");
		strSql.append("          DEVIR_NEDENI,	");
		strSql.append("       SUB_RESULTS.SDR_REF UYE_REFERANSI, ");
		strSql.append("       DECODE (SUB_RESULTS.PARCALI_TRANS,  'N', 'Hayır',  'Y', 'Evet') PARCALI_TRANSFER,	");
		strSql.append("       SUB_RESULTS.TO_MBR_ID ALAN_UYE, ");
		strSql.append("       SUB_RESULTS.TO_MBR_ACC_NO ALAN_HESAP,	");
		strSql.append("       SUB_RESULTS.ISIN ISIN, ");
		strSql.append("       DECODE(FROM_MBR_ID, 'TVS', (SUB_RESULTS.GE142_KOMISYON_TUTARI / 2), SUB_RESULTS.GE142_KOMISYON_TUTARI) GE142_KOMISYON_TUTARI, ");
		strSql.append("       DECODE(SUB_RESULTS.INST_CODE, 'KTTRN', DECODE(FROM_MBR_ID, 'TVS', (SUB_RESULTS.GE42_KOMISYON_TUTARI / 2),SUB_RESULTS.GE42_KOMISYON_TUTARI), 0) GE42_KOMISYON_TUTARI,");
		strSql.append("       DECODE(SUB_RESULTS.INST_CODE, 'KTTRN', 0, DECODE(FROM_MBR_ID,'TVS',(SUB_RESULTS.GE140_KOMISYON_TUTARI / 2), SUB_RESULTS.GE140_KOMISYON_TUTARI)) GE140_KOMISYON_TUTARI,");
		strSql.append("       SUB_RESULTS.PARCALI_SAYISI PARCA_ADEDI, ");
		strSql.append("       SUB_RESULTS.INST_ID TALIMAT_ID, ");
		strSql.append("       SUB_RESULTS.AMOUNT TALIMAT_ADEDI,	");
		strSql.append("       SUB_RESULTS.GERCEKLESEN_ADET ");
		strSql.append("FROM ( ");
		strSql.append("	SELECT COUNTS.STORAGE_PERIOD, ");
		strSql.append("		   COUNTS.PARCALI_SAYISI, ");
		strSql.append("		   INST.INST_DATE,	");
		strSql.append("		   MBR.MBR_ID FROM_MBR_ID, ");
		strSql.append("		   ACC.MBR_ACC_NO FROM_MBR_ACC_NO,	");
		strSql.append("		   SEC.TRANS_REASON, ");
		strSql.append("		   SEC.SDR_REF,	");
		strSql.append("		   SEC.PARCALI_TRANS, ");
		strSql.append("		   MBR2.MBR_ID TO_MBR_ID, ");
		strSql.append("		   ACC2.MBR_ACC_NO TO_MBR_ACC_NO, ");
		strSql.append("		   ISIN.ISIN, ");
		strSql.append("		   INST.INST_ID, ");
		strSql.append("		   INST.AMOUNT,	");
		strSql.append("		   (INST.AMOUNT - INST.REMAINDER) GERCEKLESEN_ADET,	");
		strSql.append("		   IC.INST_CODE,	");
		strSql.append(
				"		   DECODE((SELECT 1 FROM INCEXP_MBRS x1 WHERE X1.RECORD_STATUS = 'A' AND X1.INC_DEF_OID IN (SELECT objid FROM INCOME_DEFS WHERE inc_type_oid  = 250 AND record_status = 'A'  ) AND  X1.MBR_ID_OID = COUNTS.FROM_MBR_ID_OID AND ROWNUM = 1 ),1, "
						+ recordExists + ",");
		strSql.append(
				"				DECODE((SELECT 1 FROM INCEXP_ACC x2 WHERE X2.RECORD_STATUS = 'A' AND X2.INC_CODE_OID IN (SELECT objid FROM INCOME_DEFS WHERE inc_type_oid  = 250 AND record_status = 'A'  ) AND X2.CSD_ACC_ID_OID = COUNTS.FROM_CSD_ACC_ID_OID AND ROWNUM = 1 ),1, "
						+ recordExists + ",");
		strSql.append(
				"					DECODE((SELECT 1 FROM INCEXP_ACCCLASS x3 WHERE X3.RECORD_STATUS = 'A' AND X3.INC_DEF_OID IN (SELECT objid FROM INCOME_DEFS WHERE inc_type_oid  = 250 AND record_status = 'A'  ) AND X3.ACC_CLASS_OID = A.ACC_CLASS_OID AND ROWNUM = 1 ),1, "
						+ recordExists + ",");
		strSql.append(
				"						DECODE((SELECT 1 FROM INCEXP_ISINMICS x4 WHERE X4.RECORD_STATUS = 'A' AND X4.INCOME_DEF_OID IN (SELECT objid FROM INCOME_DEFS WHERE inc_type_oid  = 250 AND record_status = 'A'  ) AND X4.ISIN_MIC_OID = MIC.OBJID AND ROWNUM = 1 ),1, "
						+ recordExists + ",");
		strSql.append("							COUNTS.KOMISYON )))) GE142_KOMISYON_TUTARI,	");
		strSql.append(
				"		   DECODE((SELECT 1 FROM INCEXP_MBRS x1 WHERE X1.RECORD_STATUS = 'A' AND X1.INC_DEF_OID IN (SELECT objid FROM INCOME_DEFS WHERE inc_type_oid  = 60 AND record_status = 'A'  ) AND  X1.MBR_ID_OID = COUNTS.FROM_MBR_ID_OID AND ROWNUM = 1 ),1, "
						+ recordExists + ",");
		strSql.append(
				"				DECODE((SELECT 1 FROM INCEXP_ACC x2 WHERE X2.RECORD_STATUS = 'A' AND X2.INC_CODE_OID IN (SELECT objid FROM INCOME_DEFS WHERE inc_type_oid  = 60 AND record_status = 'A'  ) AND X2.CSD_ACC_ID_OID = COUNTS.FROM_CSD_ACC_ID_OID AND ROWNUM = 1 ),1, "
						+ recordExists + ",");
		strSql.append(
				"					DECODE((SELECT 1 FROM INCEXP_ACCCLASS x3 WHERE X3.RECORD_STATUS = 'A' AND X3.INC_DEF_OID in (SELECT objid FROM INCOME_DEFS WHERE inc_type_oid  = 60 AND record_status = 'A'  ) AND X3.ACC_CLASS_OID = A.ACC_CLASS_OID AND ROWNUM = 1 ),1, "
						+ recordExists + ",");
		strSql.append(
				"						DECODE((SELECT 1 FROM INCEXP_ISINMICS x4 WHERE X4.RECORD_STATUS = 'A' AND X4.INCOME_DEF_OID IN (SELECT objid FROM INCOME_DEFS WHERE inc_type_oid  = 60 AND record_status = 'A'  ) AND X4.ISIN_MIC_OID = MIC.OBJID AND ROWNUM = 1 ),1, "
						+ recordExists + ",");
		strSql.append("							COUNTS.PARCALI_KOMISYON )))) GE42_KOMISYON_TUTARI, ");
		strSql.append(
				"		   DECODE((SELECT 1 FROM INCEXP_MBRS x1 WHERE X1.RECORD_STATUS = 'A' AND X1.INC_DEF_OID IN (SELECT objid FROM INCOME_DEFS WHERE inc_type_oid  = 240 AND record_status = 'A'  ) AND  X1.MBR_ID_OID = COUNTS.FROM_MBR_ID_OID AND ROWNUM = 1 ),1, "
						+ recordExists + ",");
		strSql.append(
				"				DECODE((SELECT 1 FROM INCEXP_ACC x2 WHERE X2.RECORD_STATUS = 'A' AND X2.INC_CODE_OID IN (SELECT objid FROM INCOME_DEFS WHERE inc_type_oid  = 240 AND record_status = 'A'  ) AND X2.CSD_ACC_ID_OID = COUNTS.FROM_CSD_ACC_ID_OID AND ROWNUM = 1 ),1, "
						+ recordExists + ",");
		strSql.append(
				"					DECODE((SELECT 1 FROM INCEXP_ACCCLASS x3 WHERE X3.RECORD_STATUS = 'A' AND X3.INC_DEF_OID IN (SELECT objid FROM INCOME_DEFS WHERE inc_type_oid  = 240 AND record_status = 'A'  ) AND X3.ACC_CLASS_OID = A.ACC_CLASS_OID AND ROWNUM = 1 ),1, "
						+ recordExists + ",");
		strSql.append(
				"						DECODE((SELECT 1 FROM INCEXP_ISINMICS x4 WHERE X4.RECORD_STATUS = 'A' AND X4.INCOME_DEF_OID IN (SELECT objid FROM INCOME_DEFS WHERE inc_type_oid  = 240 AND record_status = 'A'  ) AND X4.ISIN_MIC_OID = MIC.OBJID AND ROWNUM = 1 ),1, "
						+ recordExists + ",");
		strSql.append("							COUNTS.PARCALI_KOMISYON )))) GE140_KOMISYON_TUTARI ");
		strSql.append("	 FROM INC_MONTHLY_TRANS_CNTS_2 counts, ");
		strSql.append("		  MEMBERS MBR, ");
		strSql.append("		  INSTRUCTIONS INST, ");
		strSql.append("		  SEC_TRANS_ENTRIES SEC, ");
		strSql.append("		  ACCS_IN_MBRS ACC, ");
		strSql.append("		  MEMBERS MBR2, ");
		strSql.append("		  ACCS_IN_MBRS ACC2, ");
		strSql.append("		  ISINS ISIN, ");
		strSql.append("		  ISINS_MICS MIC, ");
		strSql.append("		  INST_CODES IC, ");
		strSql.append("		  ACCOUNTS A ");
		strSql.append("	WHERE MBR.OBJID = COUNTS.FROM_MBR_ID_OID ");
		strSql.append("	  AND COUNTS.INSTRUCTION_OID = INST.OBJID ");
		strSql.append("	  AND ACC.CSD_ACC_ID_OID = COUNTS.FROM_CSD_ACC_ID_OID ");
		strSql.append("	  AND INST.MSG_ID_OID = SEC.MSG_ID_OID ");
		strSql.append("	  AND MBR2.OBJID = COUNTS.TO_MBR_ID_OID ");
		strSql.append("	  AND ACC2.CSD_ACC_ID_OID = COUNTS.TO_CSD_ACC_ID_OID ");
		strSql.append("	  AND INST.MSG_SEQ_NO = SEC.MSG_SEQ_NO ");
		strSql.append("	  AND COUNTS.ISIN_MIC_OID = MIC.OBJID ");
		strSql.append("	  AND MIC.ISIN_OID = ISIN.OBJID ");
		strSql.append("	  AND MBR.RECORD_STATUS = 'A' ");
		strSql.append("	  AND INST.RECORD_STATUS = 'A' ");
		strSql.append("	  AND SEC.RECORD_STATUS = 'A' ");
		strSql.append("	  AND ACC2.RECORD_STATUS = 'A' ");
		strSql.append("	  AND ACC.RECORD_STATUS = 'A' ");
		strSql.append("	  AND MBR2.RECORD_STATUS = 'A' ");
		strSql.append("	  AND ISIN.RECORD_STATUS = 'A' ");
		strSql.append("	  AND MIC.RECORD_STATUS = 'A' ");
		strSql.append("	  AND COUNTS.RECORD_STATUS = 'A' ");
		strSql.append("	  AND ACC.CSD_ACC_ID_OID = A.OBJID  ");
		strSql.append("	  AND INST.INST_CODE_OID = IC.OBJID ");
		strSql.append("	  AND IC.INST_CODE IN ('KTTRN', 'FOPTR') ");

		if (StringUtils.isNotEmpty(uyeKodu)) {
			strSql.append(" AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", uyeKodu);
		}

		if (StringUtils.isNotEmpty(hesapNo)) {
			strSql.append(" AND ACC.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", hesapNo);
		}

		if (StringUtils.isNotEmpty(komisyon_donemi)) {
			strSql.append(" AND COUNTS.STORAGE_PERIOD = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", komisyon_donemi);
		}

		strSql.append(" ) SUB_RESULTS ");
		strSql.append(" WHERE GE140_KOMISYON_TUTARI <> " + recordExists);
		strSql.append("   AND GE42_KOMISYON_TUTARI  <> " + recordExists);
		strSql.append("   AND GE142_KOMISYON_TUTARI <> " + recordExists);

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

	/**
	 * 
	 * MKK_INCOME_PERIOD_FILL_FOR391
	 * 
	 * @param bagin
	 * 
	 * @return
	 * 
	 * @throws CSException
	 * 
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_PERIOD_FILL_FOR391, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_PERIOD_FILL_FOR391)
 public static CSBag periodInitForRp391(CSBag bagin) throws CSException {
		CSBag outbag = new CSBag();
		String[] month = { "OCAK", "ŞUBAT", "MART", "NİSAN", "MAYIS", "HAZİRAN",
				"TEMMUZ", "AĞUSTOS", "EYLÜL", "EKİM", "KASIM", "ARALIK" };
		int i = 0;
		try {
			String today = MKKDateTimeUtil.formatAsYearMonth();
			String period = "";
			outbag.put("LAST_PERIOD", today);
			int stYear = 2005;
			int stMnth = 1;
			period = String.valueOf(stYear) + (stMnth < 10 ? ("0" + String.valueOf(stMnth)) : String.valueOf(stMnth));
			while (period.compareTo(today) < 1) {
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

}
