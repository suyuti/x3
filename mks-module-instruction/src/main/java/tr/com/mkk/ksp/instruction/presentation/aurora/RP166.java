/*
 * Created on 09.09.2005
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

/**
 * Java class to produce the report SQL for RP166 report.
 * 
 * @author toner
 *
 */
public class RP166 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String sqlStr = "";
		SP spOut = new SP();
		int index = 0;

		String sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP166_HINT", "").getKeyValue();

		String TARIH = bagIn.get("TARIH").toString();
		String BAL_TARIH = TARIH.substring(6, 8) + "/" + TARIH.substring(4, 6) + "/" + TARIH.substring(0, 4);

		sqlStr = "/* RP166 RaporDS */";
		sqlStr = sqlStr + "SELECT  " + sqlHint + " ";
		sqlStr = sqlStr + "? BAKIYE_TARIHI,  ";
		spOut.put("PARAMS", index++, "-1", BAL_TARIH);
		sqlStr = sqlStr + "M.MBR_ID UYE,   ";
		sqlStr = sqlStr + "AIM.MBR_ACC_NO HESAP,  ";
		sqlStr = sqlStr + "SA.SUB_ACC_CODE ALT_HESAP,   ";
		sqlStr = sqlStr + "SC.SEC_CLASS_CODE KIYMET_SINIFI,  ";
		sqlStr = sqlStr + "MIC.MIC MIC,   ";
		sqlStr = sqlStr + "I.ISIN ISIN,   ";
		sqlStr = sqlStr + "SAD.ADD_DEF_CODE EK_TANIM,  ";
		sqlStr = sqlStr + "ROUND (B.BALANCE, 3) BAKIYE  ";

		sqlStr = sqlStr + "FROM BALANCES B,  ";
		sqlStr = sqlStr + "SEC_TYPES ST,  ";
		sqlStr = sqlStr + "SEC_CLASSES SC, ";
		sqlStr = sqlStr + "ACCS_IN_MBRS AIM, ";
		sqlStr = sqlStr + "MEMBERS M, ";
		sqlStr = sqlStr + "SUB_ACCOUNTS SA, ";
		sqlStr = sqlStr + "SEC_ADDITIONAL_DEFS SAD, ";
		sqlStr = sqlStr + "ISINS I, ";
		sqlStr = sqlStr + "ISINS_MICS IM, ";
		sqlStr = sqlStr + "MICS MIC ";

		sqlStr = sqlStr + "WHERE ST.RECORD_STATUS = 'A' ";
		sqlStr = sqlStr + "AND SC.RECORD_STATUS = 'A' ";
		sqlStr = sqlStr + "AND AIM.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND M.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND SA.RECORD_STATUS='A'   ";
		sqlStr = sqlStr + "AND SAD.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND MIC.RECORD_STATUS='A'  ";
		sqlStr = sqlStr + "AND I.RECORD_STATUS='A'  ";
		sqlStr = sqlStr + "AND IM.RECORD_STATUS='A'  ";

		sqlStr = sqlStr + "AND I.OBJID=IM.ISIN_OID ";
		sqlStr = sqlStr + "AND IM.MIC_OID=MIC.OBJID ";
		sqlStr = sqlStr + "AND IM.OBJID=B.ISIN_MIC_OID ";
		sqlStr = sqlStr + "AND B.MBR_ID_OID=M.OBJID ";
		sqlStr = sqlStr + "AND B.MBR_ID_OID=AIM.MBR_ID_OID ";
		sqlStr = sqlStr + "AND AIM.CSD_ACC_ID_OID=B.CSD_ACC_ID_OID ";
		sqlStr = sqlStr + "AND SA.OBJID=B.SUB_ACC_CODE_OID ";
		sqlStr = sqlStr + "AND SAD.OBJID=B.ADD_DEF_CODE_OID ";
		sqlStr = sqlStr + "AND ST.SEC_CLASS_CODE_OID = SC.OBJID ";
		sqlStr = sqlStr + "AND ST.SEC_TYPE_CODE = I.DET_CLASS_CODE ";

		// ÜYE
		String mbr_id = bagIn.get("MBR_ID").toString();
		String mbr_id_oid = "";
		if (!mbr_id.equals("")) {
			mbr_id_oid = ServiceExecuter.executeInNewTx(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
					.put("MEMBER_ID", mbr_id))
					.getAsString("MBR_OID");

			sqlStr = sqlStr + "AND M.MBR_ID=? ";
			sqlStr = sqlStr + "AND B.MBR_ID_OID=? ";
			spOut.put("PARAMS", index++, "-1", mbr_id);
			spOut.put("PARAMS", index++, "-1", mbr_id_oid);
		}

		// HesapNo
		String mbr_acc_no = bagIn.get("MBR_ACC_NO").toString();
		if (!mbr_acc_no.equals("")) {
			sqlStr = sqlStr + "AND AIM.MBR_ACC_NO=? ";
			spOut.put("PARAMS", index++, "-1", mbr_acc_no);
		}

		// Alt HesapNo
		String sub_acc_code = bagIn.get("SUB_ACC_CODE").toString();
		if (!sub_acc_code.equals("")) {
			sqlStr = sqlStr + "AND SA.SUB_ACC_CODE=? ";
			spOut.put("PARAMS", index++, "-1", sub_acc_code);
		}

		// ISIN
		String isin = bagIn.get("ISIN").toString();
		String isin2 = bagIn.get("ISIN2").toString();
		if (!isin.equals("")) {
			sqlStr = sqlStr + "AND I.ISIN>=? ";
			spOut.put("PARAMS", index++, "-1", isin);
		}
		if (!isin2.equals("")) {
			sqlStr = sqlStr + "AND I.ISIN<=? ";
			spOut.put("PARAMS", index++, "-1", isin2);
		}

		// KIYMET TÜRÜ
		String det_class_code = bagIn.get("DET_CLASS_CODE").toString();
		if (!det_class_code.equals("")) {
			sqlStr = sqlStr + "AND I.DET_CLASS_CODE=? ";
			spOut.put("PARAMS", index++, "-1", det_class_code);
		}

		String SEC_CLASS_CODE = bagIn.get("SEC_CLASS_CODE").toString();
		if (!SEC_CLASS_CODE.equals("")) {
			sqlStr = sqlStr + "AND SC.SEC_CLASS_CODE=? ";
			spOut.put("PARAMS", index++, "-1", SEC_CLASS_CODE);
		}

		// TARIH
		if (!TARIH.equals("")) {
			sqlStr = sqlStr + "AND B.BAL_TARIH<=TO_DATE(?,'YYYYMMDD') ";
			sqlStr = sqlStr + "AND VALID_UNTIL>TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", index++, "-1", TARIH);
			spOut.put("PARAMS", index++, "-1", TARIH);
		}

		// Bakiye
		float balance_1 = bagIn.get("BALANCE_1").toSimpleFloat();
		float balance_2 = bagIn.get("BALANCE_2").toSimpleFloat();
		String balance_1_str = bagIn.get("BALANCE_1").toString();
		String balance_2_str = bagIn.get("BALANCE_2").toString();
		if (!balance_1_str.equals("")) {
			sqlStr = sqlStr + "AND B.BALANCE>=? ";
			spOut.put("PARAMS", index++, "-1", balance_1);
		}
		if (!balance_2_str.equals("")) {
			sqlStr = sqlStr + "AND B.BALANCE<=? ";
			spOut.put("PARAMS", index++, "-1", balance_2);
		}
		sqlStr = sqlStr + "AND B.BALANCE !=0 ";
		sqlStr = sqlStr + "ORDER BY M.MBR_ID, ";
		sqlStr = sqlStr + "AIM.MBR_ACC_NO, ";
		sqlStr = sqlStr + "SC.SEC_CLASS_CODE, ";
		sqlStr = sqlStr + "MIC.MIC, ";
		sqlStr = sqlStr + "I.ISIN, ";
		sqlStr = sqlStr + "SAD.ADD_DEF_CODE, ";
		sqlStr = sqlStr + "SA.SUB_ACC_CODE ";

		spOut.put("SQL_STR", sqlStr);
		return spOut;
	}

	public SP generateDWSQLString(CSBag bagIn) throws CSException, KSPException {
		SP spOut = new SP();
		int index = 0;

		String TARIH = bagIn.get("TARIH").toString();
		String mbr_acc_no = bagIn.get("MBR_ACC_NO").toString();
		String sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP166_VERA_HINT", "").getKeyValue();
		String mbr_id = bagIn.get("MBR_ID").toString();

		StringBuilder strSql = new StringBuilder();
		strSql.append("/* RP166 VeraDS */ SELECT ");

		if (StringUtils.isEmpty(mbr_acc_no) && StringUtils.isNotEmpty(mbr_id)) {
			strSql.append(sqlHint);
		}

		strSql.append(" TO_CHAR(TO_DATE(B.DATE_OID,'YYYYMMDD'), 'DD/MM/YYYY') BAKIYE_TARIHI, ");
		strSql.append("M.MBR_ID UYE, ");
		strSql.append("A.MBR_ACC_NO HESAP, ");
		strSql.append("SA.SUB_ACC_CODE ALT_HESAP, ");
		strSql.append("IM.SEC_CLASS_CODE KIYMET_SINIFI, ");
		strSql.append("IM.MIC MIC, ");
		strSql.append("IM.ISIN ISIN, ");
		strSql.append("SAD.ADD_DEF_CODE EK_TANIM, ");
		strSql.append("ROUND(B.BALANCE_ACC, 3) BAKIYE ");
		strSql.append("FROM ");
		strSql.append("vera.BALANCES_ACC B, ");
		strSql.append("vera.ACCOUNTS A, ");
		strSql.append("vera.MEMBERS M, ");
		strSql.append("vera.SUB_ACCOUNTS SA, ");
		strSql.append("vera.SEC_ADDITIONAL_DEFS SAD, ");
		strSql.append("vera.ISINS_MICS IM ");
		strSql.append("WHERE ");
		strSql.append("A.RECORD_STATUS='A' ");
		strSql.append("AND M.RECORD_STATUS='A' ");
		strSql.append("AND SA.RECORD_STATUS='A' ");
		strSql.append("AND SAD.RECORD_STATUS='A' ");
		strSql.append("AND IM.RECORD_STATUS='A' ");
		strSql.append("AND IM.ISIN_MIC_OID=B.ISIN_MIC_OID ");
		strSql.append("AND B.MBR_OID=M.MBR_OID ");
		strSql.append("AND B.MBR_OID=A.MBR_OID ");
		strSql.append("AND A.ACC_OID=B.ACC_OID ");
		strSql.append("AND SA.SUB_ACC_OID=B.SUB_ACC_OID ");
		strSql.append("AND SAD.ADD_DEF_OID=B.ADD_DEF_OID ");
		strSql.append("AND B.BALANCE_ACC !=0 ");

		String mbr_id_oid = "";

		if (!mbr_id.equals("")) {
			mbr_id_oid = ServiceExecuter.executeInNewTx(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
					.put("MEMBER_ID", mbr_id))
					.getAsString("MBR_OID");

			strSql.append("AND B.MBR_OID=? ");
			spOut.put("PARAMS", index++, "-1", mbr_id_oid);
		}

		// HesapNo
		if (!mbr_acc_no.equals("")) {
			strSql.append("AND A.MBR_ACC_NO=? ");
			spOut.put("PARAMS", index++, "-1", mbr_acc_no);
		}

		// Alt HesapNo
		String sub_acc_code = bagIn.get("SUB_ACC_CODE").toString();
		if (!sub_acc_code.equals("")) {
			strSql.append("AND SA.SUB_ACC_CODE=? ");
			spOut.put("PARAMS", index++, "-1", sub_acc_code);
		}

		// Isin
		String isin = bagIn.get("ISIN").toString();
		String isin2 = bagIn.get("ISIN2").toString();
		if (!isin.equals("")) {
			strSql.append("AND IM.ISIN>=? ");
			spOut.put("PARAMS", index++, "-1", isin);
		}
		if (!isin2.equals("")) {
			strSql.append("AND IM.ISIN<=? ");
			spOut.put("PARAMS", index++, "-1", isin2);
		}

		// Kıymet Türü
		String det_class_code = bagIn.get("DET_CLASS_CODE").toString();
		if (!det_class_code.equals("")) {
			strSql.append("AND IM.SEC_TYPE_CODE=? ");
			spOut.put("PARAMS", index++, "-1", det_class_code);
		}

		// Kıymet Sınıfı
		String SEC_CLASS_CODE = bagIn.get("SEC_CLASS_CODE").toString();
		if (!SEC_CLASS_CODE.equals("")) {
			strSql.append("AND IM.SEC_CLASS_CODE=? ");
			spOut.put("PARAMS", index++, "-1", SEC_CLASS_CODE);
		}

		// Bakiye
		float balance_1 = bagIn.get("BALANCE_1").toSimpleFloat();
		float balance_2 = bagIn.get("BALANCE_2").toSimpleFloat();
		String balance_1_str = bagIn.get("BALANCE_1").toString();
		String balance_2_str = bagIn.get("BALANCE_2").toString();
		if (!balance_1_str.equals("")) {
			strSql.append("AND B.BALANCE_ACC>=? ");
			spOut.put("PARAMS", index++, "-1", balance_1);
		}
		if (!balance_2_str.equals("")) {
			strSql.append("AND B.BALANCE_ACC<=? ");
			spOut.put("PARAMS", index++, "-1", balance_2);
		}

		// Bakiye Tarihi
		if (!TARIH.equals("")) {
			strSql.append("AND B.DATE_OID=? ");
			spOut.put("PARAMS", index++, "-1", TARIH);
		}

		strSql.append("ORDER BY M.MBR_ID, ");
		strSql.append("A.MBR_ACC_NO, ");
		strSql.append("IM.SEC_CLASS_CODE, ");
		strSql.append("IM.MIC, ");
		strSql.append("IM.ISIN, ");
		strSql.append("SAD.ADD_DEF_CODE, ");
		strSql.append("SA.SUB_ACC_CODE ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;

	}

}
