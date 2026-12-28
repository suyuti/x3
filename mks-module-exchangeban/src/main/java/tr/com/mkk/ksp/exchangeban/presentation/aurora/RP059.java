/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * Java class to produce the report SQL for RP184 report.
 *
 */
public class RP059 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		// REPORT_TO_ZIP
		String REPORT_TO_ZIP = "N";
		if (bagIn.existsBagKey("REPORT_TO_ZIP")) {
			REPORT_TO_ZIP = bagIn.get("REPORT_TO_ZIP").toString();
			if (REPORT_TO_ZIP.equals("")) {
				REPORT_TO_ZIP = "N";
			}
		}

		sqlStr += " SELECT ";
		sqlStr += " DISTINCT  ";
		sqlStr += " SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM,  ";
		sqlStr += " DECODE(SEC_ADDITIONAL_DEFS.CONTEXT, 'N', 'BAĞLAM YOK',  ";
		sqlStr += " DECODE(SEC_ADDITIONAL_DEFS.CONTEXT, 'Y', 'BAĞLAM VAR','')) AS BAGLAM,  ";
		sqlStr += " DECODE(SEC_ADDITIONAL_DEFS.BEAR_NOM, 'N', 'NAMA',  ";
		sqlStr += " DECODE(SEC_ADDITIONAL_DEFS.BEAR_NOM, 'H', 'HAMİLİNE','')) AS HAMILINE_NAMA,  ";
		sqlStr += " DECODE(SUBSTR(TRIM(SEC_ADDITIONAL_DEFS.ADD_DEF_CODE),3,1), 'H', 'HEPSİ',  ";
		sqlStr += " DECODE(SUBSTR(TRIM(SEC_ADDITIONAL_DEFS.ADD_DEF_CODE),3,1), 'O', 'OY HAKKI',   ";
		sqlStr += " DECODE(SUBSTR(TRIM(SEC_ADDITIONAL_DEFS.ADD_DEF_CODE),3,1), 'T', 'TEMETTÜ HAKKI',''))) AS INTIFA_KAPSAMI,  ";
		sqlStr += " DECODE(SUBSTR(TRIM(SEC_ADDITIONAL_DEFS.ADD_DEF_CODE),4,1), 'N', 'NORMAL',  ";
		sqlStr += " DECODE(SUBSTR(TRIM(SEC_ADDITIONAL_DEFS.ADD_DEF_CODE),4,1), 'Y', 'BORSA İŞLEM YASAĞI','')) AS YASAK_DURUMU,  ";
		sqlStr += " TO_CHAR(SEC_ADDITIONAL_DEFS.CREATION_DATE, 'DD.MM.YYYY') AS TANIMLANMA_TARIHI,  ";
		sqlStr += " DECODE(SUBSTR(TRIM(SEC_ADDITIONAL_DEFS.ADD_DEF_CODE),4,1), 'Y', SEC_ADDITIONAL_DEFS.BAN_REF_NO,'') AS YASAK_REFERANSI,  ";
		sqlStr += " DECODE(SEC_ADDITIONAL_DEFS.PAYMENT_BAN, 'N', 'NORMAL',  ";
		sqlStr += " DECODE(SEC_ADDITIONAL_DEFS.PAYMENT_BAN, 'O', 'OPPOSE',   ";
		sqlStr += " DECODE(SEC_ADDITIONAL_DEFS.PAYMENT_BAN, 'U', 'UYARI',  ";
		sqlStr += " DECODE(SEC_ADDITIONAL_DEFS.PAYMENT_BAN, 'X', 'IPTAL', '')))) AS KIYMET_DURUMU  ";
		sqlStr += " FROM SEC_ADDITIONAL_DEFS   ";
		sqlStr += " WHERE SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' ";

		if (bagIn.existsBagKey("ADD_DEF_CODE1") && !bagIn.get("ADD_DEF_CODE1").toString().equals("")) {
			sqlStr += " AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE >= NVL(?,' ') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ADD_DEF_CODE1").toString());
			index++;
		}
		if (bagIn.existsBagKey("ADD_DEF_CODE2") && !bagIn.get("ADD_DEF_CODE2").toString().equals("")) {
			sqlStr += " AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE <= NVL(?,' ') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ADD_DEF_CODE2").toString());
			index++;
		}

		if (bagIn.existsBagKey("OPEN_CLOSE_FLAG") && !bagIn.get("OPEN_CLOSE_FLAG").toString().equals("")) {
			sqlStr += " AND SEC_ADDITIONAL_DEFS.OPEN_CLOSE_FLAG LIKE NVL(?,'%')  ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("OPEN_CLOSE_FLAG").toString());
			index++;
		}

		if (bagIn.existsBagKey("CONTEXT") && !bagIn.get("CONTEXT").toString().equals("")) {
			sqlStr += " AND NVL(SEC_ADDITIONAL_DEFS.CONTEXT,'%') LIKE NVL(?,'%')  ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("CONTEXT").toString());
			index++;
		}

		if (bagIn.existsBagKey("BEAR_NOM") && !bagIn.get("BEAR_NOM").toString().equals("")) {
			sqlStr += " AND NVL(SEC_ADDITIONAL_DEFS.BEAR_NOM,'%') LIKE NVL(?,'%') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("BEAR_NOM").toString());
			index++;
		}

		if (bagIn.existsBagKey("USUFRUCT") && !bagIn.get("USUFRUCT").toString().equals("")) {
			sqlStr += " AND ((SUBSTR(TRIM(SEC_ADDITIONAL_DEFS.ADD_DEF_CODE),3,1) LIKE NVL(?,'%') ";
			sqlStr += " AND  length(TRIM(SEC_ADDITIONAL_DEFS.ADD_DEF_CODE))>2) or (? is null)) ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("USUFRUCT").toString());
			index++;
			sqlSp.put("PARAMS", index, "-1", bagIn.get("USUFRUCT").toString());
			index++;
		}

		if (bagIn.existsBagKey("BAN_STAT") && !bagIn.get("BAN_STAT").toString().equals("")) {
			sqlStr += " AND (((SUBSTR(TRIM(SEC_ADDITIONAL_DEFS.ADD_DEF_CODE),4,1) = 'Y' and length(TRIM(SEC_ADDITIONAL_DEFS.ADD_DEF_CODE))>3) and (? = 'Y' OR ? IS NULL)) or ((SUBSTR(TRIM(SEC_ADDITIONAL_DEFS.ADD_DEF_CODE),4,1) != 'Y' or length(TRIM(SEC_ADDITIONAL_DEFS.ADD_DEF_CODE))<=3) and (? = 'N' or ? is null)))   ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("BAN_STAT").toString());
			index++;
			sqlSp.put("PARAMS", index, "-1", bagIn.get("BAN_STAT").toString());
			index++;
			sqlSp.put("PARAMS", index, "-1", bagIn.get("BAN_STAT").toString());
			index++;
			sqlSp.put("PARAMS", index, "-1", bagIn.get("BAN_STAT").toString());
			index++;
		}

		sqlStr += " ORDER BY ADD_DEF_CODE   ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}

}