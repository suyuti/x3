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
public class RP053_01 extends AbstractReport {
	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String strSql = "/*RP053_01 Hak Kullanım Bilgi Raporu */ " +
				"SELECT  " +
				"MEMBERS.MBR_ID AS IHRACCI, " +
				"ISIHR.ISIN AS ISIN, " +
				"IMIHR.EXCH_CODE AS TAKAS_KODU, " +
				"DECODE(IMIHR.GROUP_CODE, 'BF', 'BORSA YATIRIM FONU', " +
				"DECODE(IMIHR.GROUP_CODE, 'E', 'ESKİ', " +
				"DECODE(IMIHR.GROUP_CODE, 'F', 'FON', " +
				"DECODE(IMIHR.GROUP_CODE, 'I', 'İMTİYAZ', " +
				"DECODE(IMIHR.GROUP_CODE, 'MZ', 'MAKBUZ', " +
				"DECODE(IMIHR.GROUP_CODE, 'R', 'RÜCHAN', " +
				"DECODE(IMIHR.GROUP_CODE, 'Y', 'YENİ',''))))))) AS TAKAS_GRUBU, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM, " +
				"TO_CHAR(SEC_RU_INFOS.CAP_INC_DATE,'DD/MM/YYYY') AS KAYIT_TAR, " +
				"TO_CHAR(SEC_RU_INFOS.TRANS_DATE,'DD/MM/YYYY') AS ISL_TAR, " +
				"DECODE(SEC_RU_INFOS.MAHSUP,'N','HAYIR','EVET') AS MAHSUP,  " +
				"NVL(DECODE(ISWOP.ISIN, NULL, '', ISWOP.ISIN), '') AS BEDELSIZ_ISIN, " +
				"DECODE(IMWOP.GROUP_CODE, 'BF', 'BORSA YATIRIM FONU', " +
				"DECODE(IMWOP.GROUP_CODE, 'E', 'ESKİ', " +
				"DECODE(IMWOP.GROUP_CODE, 'F', 'FON', " +
				"DECODE(IMWOP.GROUP_CODE, 'I', 'İMTİYAZ', " +
				"DECODE(IMWOP.GROUP_CODE, 'MZ', 'MAKBUZ', " +
				"DECODE(IMWOP.GROUP_CODE, 'R', 'RÜCHAN', " +
				"DECODE(IMWOP.GROUP_CODE, 'Y', 'YENİ',''))))))) AS BEDELSIZ_TAKAS_GRUBU, " +
				"SUM( NVL(TO_CHAR(SEC_RU_INFO_WOP.INC_AMOUNT), '')) AS BEDELSIZ_MIKTARI, " +
				"SUM( NVL(TO_CHAR(SEC_RU_INFO_WOP.TEMETTU_RU_RATIO), '')) AS TEMETTU_BEDELSIZ_ORANI, " +
				"SUM( NVL(TO_CHAR(SEC_RU_INFO_WOP.OTHER_RU_RATIO), '')) AS DIGER_BEDELSIZ_ORANI, " +
				"NVL(SUBSTR(SEC_RU_INFO_WOP.COUPON_NO,1,length(SEC_RU_INFO_WOP.COUPON_NO)-1),'') AS BEDELSIZ_KUPON_NO, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_RETAINED_EARNINGS, '')) AS BEDELSIZ_DETAY_YEDEK_AKCE, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_PROFIT_FOR_PERIOD, '')) AS BEDELSIZ_DETAY_DONEM_KAR, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_INCREASED_COST_FUND, '')) AS BEDELSIZ_DETAY_MALIYET_ARTIS, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_APPRECIATION_PROCEED, '')) AS BEDELSIZ_DETAY_DEGER_ARTIS, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_REVALUATION_FUND, '')) AS BEDELSIZ_DETAY_YENIDEN_DEGER, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_EMISSION_PREMIUM, '')) AS BEDELSIZ_DETAY_EMISYON_PIRIM, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_PROFIT_OF_PS_RP_SOLD, '')) AS BEDELSIZ_DETAY_ISTIRAK_GM, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_OTHER, '')) AS BEDELSIZ_DETAY_DIGER, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_INFLATION_EQUITY_ADJUST, '')) AS BEDELSIZ_DETAY_OZSERMAYE_EMS, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_SPECIAL_FUNDS, '')) AS BEDELSIZ_DETAY_OZEL_FON, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_GROWTH_FUNDS, '')) AS BEDELSIZ_DETAY_DEGER_ARTIS_FON, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_OTHER_CAPITAL_RESERVES, '')) AS BEDELSIZ_DETAY_DIGER_SERMAYE, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WOPD_OTHER_PROFIT_RESERVES, '')) AS BEDELSIZ_DETAY_DIGER_KAR_YDK, " +
				"SUM( NVL(SEC_RU_INFO_WOP.WORP_PROFIT_LAST_YEAR, '')) AS BEDELSIZ_DETAY_GECMIS_YIL_KAR " +
				"FROM  " +
				"MEMBERS,  " +
				"ISINS_MICS IMIHR, " +
				"ISINS ISIHR,  " +
				"ISINS_MICS IMRUC, " +
				"ISINS ISRUC,  " +
				"SEC_ADDITIONAL_DEFS, " +
				"SEC_RU_INFOS,  " +
				"SEC_RU_INFO_WP,  " +
				"SEC_RU_INFO_WOP, " +
				"SEC_RU_INFO_DIVIDENT, " +
				"ISINS ISWP,  " +
				"ISINS_MICS IMWP, " +
				"ISINS ISWOP,  " +
				"ISINS_MICS IMWOP " +
				"WHERE " +
				"((?='1' AND SEC_RU_INFO_WP.RU_INFOS_OID IS NOT NULL) OR (? ='1' AND SEC_RU_INFO_WOP.RU_INFOS_OID IS NOT NULL) OR (? ='1' AND SEC_RU_INFO_DIVIDENT.RU_INFOS_OID IS NOT NULL)) "
				+
				"AND MEMBERS.OBJID = SEC_RU_INFOS.MBR_ID_OID " +
				"AND IMIHR.OBJID = SEC_RU_INFOS.ISIN_MIC_OID " +
				"AND ISIHR.OBJID = IMIHR.ISIN_OID " +
				"AND SEC_ADDITIONAL_DEFS.OBJID = SEC_RU_INFOS.ADD_DEF_CODE_OID " +
				"AND SEC_RU_INFO_WP.RU_INFOS_OID(+) = SEC_RU_INFOS.OBJID " +
				"AND SEC_RU_INFO_WOP.RU_INFOS_OID(+) = SEC_RU_INFOS.OBJID " +
				"AND SEC_RU_INFO_DIVIDENT.RU_INFOS_OID(+) = SEC_RU_INFOS.OBJID " +
				"AND IMWOP.OBJID(+) = SEC_RU_INFO_WOP.RU_ISIN_MIC_OID " +
				"AND ISWOP.OBJID(+) = IMWOP.ISIN_OID " +
				"AND IMRUC.OBJID(+) = SEC_RU_INFO_WP.RU_RUCHAN_ISIN_MIC_OID " +
				"AND ISRUC.OBJID(+) = IMRUC.ISIN_OID " +
				"AND IMWP.OBJID(+) = SEC_RU_INFO_WP.RU_ISIN_MIC_OID " +
				"AND ISWP.OBJID(+) = IMWP.ISIN_OID " +
				"AND MEMBERS.RECORD_STATUS='A' " +
				"AND IMIHR.RECORD_STATUS='A'  " +
				"AND ISIHR.RECORD_STATUS='A' " +
				"AND SEC_ADDITIONAL_DEFS.RECORD_STATUS='A' " +
				"AND SEC_RU_INFOS.RECORD_STATUS='A' " +
				"AND (SEC_RU_INFO_WP.RECORD_STATUS(+)='A' ) " +
				"AND (SEC_RU_INFO_WOP.RECORD_STATUS(+)='A' ) " +
				"AND (SEC_RU_INFO_DIVIDENT.RECORD_STATUS(+)='A' ) " +
				"AND (ISWOP.RECORD_STATUS(+)='A' ) " +
				"AND (IMWOP.RECORD_STATUS(+)='A' ) " +
				"AND (ISRUC.RECORD_STATUS(+)='A' ) " +
				"AND (IMRUC.RECORD_STATUS(+)='A' ) " +
				"AND (ISWP.RECORD_STATUS(+)='A' ) " +
				"AND (IMWP.RECORD_STATUS(+)='A' ) " +
				"AND SEC_RU_INFOS.OP_STAT IN ('ON', 'OL', 'OK') " +
				"AND (ISIHR.ISIN = ? OR ? IS NULL) " +
				"AND (SEC_ADDITIONAL_DEFS.ADD_DEF_CODE = ? OR ? IS NULL) " +
				"AND (sec_ru_infos.cap_inc_date BETWEEN TO_DATE (NVL (?, '00010101'),'YYYYMMDD') AND TO_DATE (NVL (?, '29990101'),'YYYYMMDD') " +
				"OR (sec_ru_infos.trans_date >= TO_DATE (NVL (?, '00010101'),'YYYYMMDD') AND sec_ru_infos.cap_inc_date < TO_DATE (NVL (?, '29990101'),'YYYYMMDD')) "
				+
				"OR ( ? = '1' and sec_ru_info_wp.ru_end_date >= TO_DATE (NVL (?, '00010101'),'YYYYMMDD')AND sec_ru_infos.cap_inc_date < TO_DATE (NVL (?, '29990101'),'YYYYMMDD')))";
		/*
		 * "AND (SEC_RU_INFOS.CAP_INC_DATE BETWEEN TO_DATE(NVL(?, '00010101'),'YYYYMMDD') and TO_DATE(NVL(?, '29990101'),'YYYYMMDD') "
		 * +
		 * "OR SEC_RU_INFOS.TRANS_DATE BETWEEN TO_DATE(NVL(?, '00010101'),'YYYYMMDD') and TO_DATE(NVL(?, '29990101'),'YYYYMMDD') "
		 * +
		 * "OR SEC_RU_INFO_WP.RU_END_DATE BETWEEN TO_DATE(NVL(?, '00010101'),'YYYYMMDD') and TO_DATE(NVL(?, '29990101'),'YYYYMMDD')) "
		 * ;
		 */

		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("IS_BEDELLI").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("IS_BEDELSIZ").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("IS_DIVIDENT").toString());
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

		if (bagIn.existsBagKey("UYE1") && !bagIn.get("UYE1").toString().equals("")) {
			strSql += " AND MEMBERS.MBR_ID >= ? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("UYE1").toString());
		}
		if (bagIn.existsBagKey("UYE2") && !bagIn.get("UYE2").toString().equals("")) {
			strSql += " AND MEMBERS.MBR_ID <= ? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("UYE2").toString());
		}
		strSql = strSql
				+ "  group by MEMBERS.MBR_ID,ISIHR.ISIN,IMIHR.EXCH_CODE,IMIHR.GROUP_CODE,SEC_ADDITIONAL_DEFS.ADD_DEF_CODE,SEC_RU_INFOS.CAP_INC_DATE,SEC_RU_INFOS.TRANS_DATE,MAHSUP,"
				+
				" ISWP.ISIN,ISWOP.ISIN,SEC_RU_INFO_WOP.RU_INFOS_OID, SEC_RU_INFOS.NEW_NOMINEE_BEARER,IMWP.GROUP_CODE,SEC_RU_INFO_WP.COUPON_NO,ISRUC.ISIN,SEC_RU_INFO_WP.RU_RATIO,SEC_RU_INFO_WP.INC_AMOUNT,SEC_RU_INFO_WP.RU_PRICE,SEC_RU_INFO_WP.RU_END_DATE,"
				+
				" SEC_RU_INFO_WP.RU_END_TIME,SEC_RU_INFOS.NEW_NOMINEE_BEARER,IMWOP.GROUP_CODE,SEC_RU_INFO_WOP.COUPON_NO,SEC_RU_INFO_DIVIDENT.DIVIDENT_RATIO,SEC_RU_INFO_DIVIDENT.DIVIDENT_BRUT_RATIO "
				+
				" ,SEC_RU_INFO_DIVIDENT.COUPON_NO ";

		strSql = strSql + "ORDER BY SEC_RU_INFOS.CAP_INC_DATE,MEMBERS.MBR_ID ";

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
