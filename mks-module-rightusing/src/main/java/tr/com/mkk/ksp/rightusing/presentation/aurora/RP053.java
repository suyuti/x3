/*
 * Created on 19-Feb-2007
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author fsobay
 *
 */
public class RP053 extends AbstractReport {
	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String strSql = "/*RP053 Hak Kullanım Bilgi Raporu */ " +
				"SELECT  " +
				"MEMBERS.MBR_ID AS IHRACCI, " +
				"ISIHR.ISIN AS ISIN, " +
				"NVL(TO_CHAR(SQUEEZE.SQU_OUT_DECREASE_RATIO), '') AS ORT_CIKARMA_ORANI, " +
				"NVL(TO_CHAR(SQUEEZE.SQU_OUT_NET_RATIO), '') AS ORT_CIKARMA_ODEME_ORANI, " +
				"NVL(TO_CHAR(SQUEEZE.SQU_OUT_AMOUNT), '') AS ORT_CIKARMA_MIKTARI, " +
				"CRORT.CURR_CODE AS ORT_CIKARMA_DOVIZ_KODU, " +
				"IMIHR.EXCH_CODE AS TAKAS_KODU, " +
				"? AS IS_ORTAKLIK, " +
				"DECODE(IMIHR.GROUP_CODE, 'BF', 'BORSA YATIRIM FONU', " +
				"DECODE(IMIHR.GROUP_CODE, 'E', 'ESKİ', " +
				"DECODE(IMIHR.GROUP_CODE, 'F', 'FON', " +
				"DECODE(IMIHR.GROUP_CODE, 'I', 'İMTİYAZ', " +
				"DECODE(IMIHR.GROUP_CODE, 'MZ', 'MAKBUZ', " +
				"DECODE(IMIHR.GROUP_CODE, 'R', 'RÜCHAN', " +
				"DECODE(IMIHR.GROUP_CODE, 'Y', 'YENİ',''))))))) AS TAKAS_GRUBU, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM, " +
				(bagIn.existsBagKey("FROM_IVR") ? "TO_CHAR(SECRUINFO.CAP_INC_DATE,'YYYY/MM/DD') AS KAYIT_TAR, " : "TO_CHAR(SECRUINFO.CAP_INC_DATE,'DD/MM/YYYY') AS KAYIT_TAR, ") +
				"TO_CHAR(SECRUINFO.TRANS_DATE,'DD/MM/YYYY') AS ISL_TAR, " +
				"DECODE(SECRUINFO.MAHSUP,'N','HAYIR','Y','EVET','') AS MAHSUP,  " +
				"ISWP.ISIN AS BEDELLI_ISIN, " +
				"SEC_RU_INFO_WOP.RU_INFOS_OID,NULL,'',NVL(DECODE(SECRUINFO.NEW_NOMINEE_BEARER,'N','NAMA',DECODE(SECRUINFO.NEW_NOMINEE_BEARER,'H','HAMILINE')), '') AS NEW_NOMINEE_BEARER, "
				+
				"DECODE(IMWP.GROUP_CODE, 'BF', 'BORSA YATIRIM FONU', " +
				"DECODE(IMWP.GROUP_CODE, 'E', 'ESKİ', " +
				"DECODE(IMWP.GROUP_CODE, 'F', 'FON', " +
				"DECODE(IMWP.GROUP_CODE, 'I', 'İMTİYAZ', " +
				"DECODE(IMWP.GROUP_CODE, 'MZ', 'MAKBUZ', " +
				"DECODE(IMWP.GROUP_CODE, 'R', 'RÜCHAN', " +
				"DECODE(IMWP.GROUP_CODE, 'Y', 'YENİ',''))))))) AS BEDELLI_TAKAS_GRUBU, " +
				"NVL (SUBSTR(SEC_RU_INFO_WP.COUPON_NO,1,LENGTH(SEC_RU_INFO_WP.COUPON_NO)-1),'') AS BEDELLI_KUPON_NO, " +
				"NVL(ISRUC.ISIN, '') AS RUCHAN_ISIN, " +
				"NVL(TO_CHAR(SEC_RU_INFO_WP.RU_RATIO), '') AS BEDELLI_ORANI, " +
				"NVL(TO_CHAR(SEC_RU_INFO_WP.INC_AMOUNT), '') AS BEDELLI_MIKTARI, " +
				"NVL(TO_CHAR(SEC_RU_INFO_WP.RU_PRICE), '') AS KUL_BEDELI, " +
				"NVL(TO_CHAR(SEC_RU_INFO_WP.RU_END_DATE,'DD/MM/YYYY'), '') AS SON_KUL_TAR, " +
				"NVL(TO_CHAR(TO_TIMESTAMP(SEC_RU_INFO_WP.RU_END_TIME,'HH24:MI:SS'), 'HH24:MI:SS'), '') AS SON_KUL_SAATI, " +
				"NVL(DECODE(ISWOP.ISIN, NULL, '', ISWOP.ISIN), '') AS BEDELSIZ_ISIN, " +
				"SEC_RU_INFO_WOP.RU_INFOS_OID,NULL,'',NVL(DECODE(SECRUINFO.NEW_NOMINEE_BEARER,'N','NAMA',DECODE(SECRUINFO.NEW_NOMINEE_BEARER,'H','HAMILINE')), '') AS NEW_NOMINEE_BEARER, "
				+
				"DECODE(IMWOP.GROUP_CODE, 'BF', 'BORSA YATIRIM FONU', " +
				"DECODE(IMWOP.GROUP_CODE, 'E', 'ESKİ', " +
				"DECODE(IMWOP.GROUP_CODE, 'F', 'FON', " +
				"DECODE(IMWOP.GROUP_CODE, 'I', 'İMTİYAZ', " +
				"DECODE(IMWOP.GROUP_CODE, 'MZ', 'MAKBUZ', " +
				"DECODE(IMWOP.GROUP_CODE, 'R', 'RÜCHAN', " +
				"DECODE(IMWOP.GROUP_CODE, 'Y', 'YENİ',''))))))) AS BEDELSIZ_TAKAS_GRUBU, " +
				"NVL (SUBSTR(SEC_RU_INFO_WOP.COUPON_NO,1,length(SEC_RU_INFO_WOP.COUPON_NO)-1),'') AS BEDELSIZ_KUPON_NO, " +
				"sum(NVL(TO_CHAR(SEC_RU_INFO_WOP.INC_AMOUNT), '')) AS BEDELSIZ_MIKTARI, " +
				"sum(NVL(TO_CHAR(SEC_RU_INFO_WOP.TEMETTU_RU_RATIO), '')) AS TEMETTU_BEDELSIZ_ORANI, " +
				"sum(NVL(TO_CHAR(SEC_RU_INFO_WOP.OTHER_RU_RATIO), '')) AS DIGER_BEDELSIZ_ORANI, " +
				"NVL(TO_CHAR(SEC_RU_INFO_DIVIDENT.DIVIDENT_RATIO), '') AS NET_TEMETTU_ORANI, " +
				"NVL(TO_CHAR(SEC_RU_INFO_DIVIDENT.DIVIDENT_BRUT_RATIO), '') AS BRUT_TEMETTU_ORANI, " +
				"NVL(SUBSTR(SEC_RU_INFO_DIVIDENT.COUPON_NO,1,LENGTH(SEC_RU_INFO_DIVIDENT.COUPON_NO)-1),'') AS TEMETTU_KUPON_NO , " +
				"SRCD.CAP_DEC_AMOUNT AZALTIM_MIKTARI , " +
				"SRCD.CAP_DEC_RATIO AZALTIM_ORANI, " +
				"CR.CURR_CODE AS DOVIZ_KODU " +
				"FROM  " +
				"MEMBERS,  " +
				"ISINS_MICS IMIHR, " +
				"ISINS ISIHR,  " +
				"ISINS_MICS IMRUC, " +
				"ISINS ISRUC,  " +
				"SEC_ADDITIONAL_DEFS, " +
				"SEC_RU_INFOS SECRUINFO,  " +
				"SEC_RU_SQUEEZE_OUT SQUEEZE,  " +
				"SEC_RU_INFO_WP,  " +
				"SEC_RU_INFO_WOP, " +
				"SEC_RU_INFO_DIVIDENT, " +
				"ISINS ISWP,  " +
				"ISINS_MICS IMWP, " +
				"ISINS ISWOP,  " +
				"ISINS_MICS IMWOP ," +
				"ISINS ISORT,  " +
				"ISINS_MICS IMORT ," +
				"SEC_RU_CAP_DECREASE SRCD , " +
				"CURRENCIES CR, " +
				"CURRENCIES CRORT " +
				"WHERE " +
				"((?='1' AND SEC_RU_INFO_WP.RU_INFOS_OID IS NOT NULL) " +
				"OR (? ='1' AND SEC_RU_INFO_WOP.RU_INFOS_OID IS NOT NULL) " +
				"OR (? ='1' AND SRCD.RU_INFOS_OID IS NOT NULL) " +
				"OR (? ='1' AND SQUEEZE.RU_INFOS_OID IS NOT NULL ) " +
				"OR (? ='1' AND SEC_RU_INFO_DIVIDENT.RU_INFOS_OID IS NOT NULL)) " +
				"AND MEMBERS.OBJID = SECRUINFO.MBR_ID_OID " +
				"AND IMIHR.OBJID = SECRUINFO.ISIN_MIC_OID " +
				"AND ISIHR.OBJID = IMIHR.ISIN_OID " +
				"AND SEC_ADDITIONAL_DEFS.OBJID = SECRUINFO.ADD_DEF_CODE_OID " +
				"AND SEC_RU_INFO_WP.RU_INFOS_OID(+) = SECRUINFO.OBJID " +
				"AND SRCD.RU_INFOS_OID(+) = SECRUINFO.OBJID " +
				"AND SEC_RU_INFO_WOP.RU_INFOS_OID(+) = SECRUINFO.OBJID " +
				"AND SEC_RU_INFO_DIVIDENT.RU_INFOS_OID(+) = SECRUINFO.OBJID " +
				"AND IMWOP.OBJID(+) = SEC_RU_INFO_WOP.RU_ISIN_MIC_OID " +
				"AND IMORT.OBJID(+) = SECRUINFO.ISIN_MIC_OID " +
				"AND ISORT.OBJID(+) = IMORT.ISIN_OID " +
				"AND ISWOP.OBJID(+) = IMWOP.ISIN_OID " +
				"AND IMRUC.OBJID(+) = SEC_RU_INFO_WP.RU_RUCHAN_ISIN_MIC_OID " +
				"AND ISRUC.OBJID(+) = IMRUC.ISIN_OID " +
				"AND IMWP.OBJID(+) = SEC_RU_INFO_WP.RU_ISIN_MIC_OID " +
				"AND ISWP.OBJID(+) = IMWP.ISIN_OID " +
				"AND SQUEEZE.RU_INFOS_OID(+) = SECRUINFO.OBJID " +
				"AND CR.OBJID(+) = SEC_RU_INFO_DIVIDENT.CURR_CODE_OID " +
				"AND CRORT.OBJID(+) = SQUEEZE.CURR_CODE_OID " +
				"AND MEMBERS.RECORD_STATUS='A' " +
				"AND IMIHR.RECORD_STATUS='A'  " +
				"AND ISIHR.RECORD_STATUS='A' " +
				"AND SEC_ADDITIONAL_DEFS.RECORD_STATUS='A' " +
				"AND SECRUINFO.RECORD_STATUS='A' " +
				"AND (SEC_RU_INFO_WP.RECORD_STATUS(+)='A' ) " +
				"AND (SEC_RU_INFO_WOP.RECORD_STATUS(+)='A' ) " +
				"AND (SEC_RU_INFO_DIVIDENT.RECORD_STATUS(+)='A' ) " +
				"AND (SRCD.RECORD_STATUS(+)='A' ) " +
				"AND (ISWOP.RECORD_STATUS(+)='A' ) " +
				"AND (IMWOP.RECORD_STATUS(+)='A' ) " +
				"AND (ISRUC.RECORD_STATUS(+)='A' ) " +
				"AND (IMRUC.RECORD_STATUS(+)='A' ) " +
				"AND (ISWP.RECORD_STATUS(+)='A' ) " +
				"AND (IMWP.RECORD_STATUS(+)='A' ) " +
				"AND (ISORT.RECORD_STATUS(+)='A' ) " +
				"AND (IMORT.RECORD_STATUS(+)='A' ) " +
				"AND SECRUINFO.OP_STAT IN ('ON', 'OL', 'OK') " +
				"AND (ISIHR.ISIN = ? OR ? IS NULL) " +
				"AND (ISORT.ISIN = ? OR ? IS NULL) " +
				"AND (SEC_ADDITIONAL_DEFS.ADD_DEF_CODE = ? OR ? IS NULL) " +
				"AND (SECRUINFO.cap_inc_date BETWEEN TO_DATE (NVL (?, '00010101'),'YYYYMMDD') AND TO_DATE (NVL (?, '29990101'),'YYYYMMDD') " +
				"OR (SECRUINFO.trans_date >= TO_DATE (NVL (?, '00010101'),'YYYYMMDD') AND SECRUINFO.cap_inc_date < TO_DATE (NVL (?, '29990101'),'YYYYMMDD')) "
				+
				"OR (? = '1' and sec_ru_info_wp.ru_end_date >= TO_DATE (NVL (?, '00010101'),'YYYYMMDD')AND SECRUINFO.cap_inc_date < TO_DATE (NVL (?, '29990101'),'YYYYMMDD')))"
				+
				"AND (SECRUINFO.CAP_INC_DATE BETWEEN TO_DATE(NVL(?, '00010101'),'YYYYMMDD') and TO_DATE(NVL(?, '29990101'),'YYYYMMDD') " +
				"OR SECRUINFO.TRANS_DATE BETWEEN TO_DATE(NVL(?, '00010101'),'YYYYMMDD') and TO_DATE(NVL(?, '29990101'),'YYYYMMDD'))";

		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("IS_ORTAKLIK").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("IS_BEDELLI").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("IS_BEDELSIZ").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("IS_AZALTIM").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("IS_ORTAKLIK").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("IS_DIVIDENT").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISIN").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISIN").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISIN").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISIN").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ADD_DEF").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ADD_DEF").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("START_DATE").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("END_DATE").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("START_DATE").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("START_DATE").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("IS_BEDELLI").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("START_DATE").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("START_DATE").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("START_DATE").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("END_DATE").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("START_DATE").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("END_DATE").toString());

		if (bagIn.existsBagKey("UYE1") && !bagIn.get("UYE1").toString().equals("")) {
			strSql += " AND MEMBERS.MBR_ID >= ? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("UYE1").toString());
		}
		if (bagIn.existsBagKey("UYE2") && !bagIn.get("UYE2").toString().equals("")) {
			strSql += " AND MEMBERS.MBR_ID <= ? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("UYE2").toString());
		}

		strSql = strSql
				+ " group by SQUEEZE.SQU_OUT_DECREASE_RATIO,CRORT.CURR_CODE,MEMBERS.MBR_ID,ISIHR.ISIN,IMIHR.EXCH_CODE,IMIHR.GROUP_CODE,SEC_ADDITIONAL_DEFS.ADD_DEF_CODE,SECRUINFO.CAP_INC_DATE,SECRUINFO.TRANS_DATE,SECRUINFO.MAHSUP,"
				+
				"ISWP.ISIN,ISWOP.ISIN,SQUEEZE.SQU_OUT_NET_RATIO,SEC_RU_INFO_WOP.RU_INFOS_OID, SECRUINFO.NEW_NOMINEE_BEARER,IMWP.GROUP_CODE,SEC_RU_INFO_WP.COUPON_NO,ISRUC.ISIN,SEC_RU_INFO_WP.RU_RATIO,SEC_RU_INFO_WP.INC_AMOUNT,SEC_RU_INFO_WP.RU_PRICE,SEC_RU_INFO_WP.RU_END_DATE,"
				+
				"SEC_RU_INFO_WP.RU_END_TIME,SECRUINFO.NEW_NOMINEE_BEARER,SQUEEZE.SQU_OUT_AMOUNT,IMWOP.GROUP_CODE,SEC_RU_INFO_WOP.COUPON_NO,SEC_RU_INFO_DIVIDENT.DIVIDENT_RATIO,SEC_RU_INFO_DIVIDENT.DIVIDENT_BRUT_RATIO"
				+
				",SEC_RU_INFO_DIVIDENT.COUPON_NO,SRCD.CAP_DEC_AMOUNT,SRCD.CAP_DEC_RATIO,CR.CURR_CODE ";
		strSql = strSql + " ORDER BY SECRUINFO.CAP_INC_DATE ,MEMBERS.MBR_ID ";

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
