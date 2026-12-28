
package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP076 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		String ISIN = bagIn.get("ISIN").toString();
		String ADD_DEF_CODE = bagIn.get("ADD_DEF_CODE").toString();
		String KUPUR = "";

		if (!bagIn.get("KUPUR").toString().equals("0.000") && !bagIn.get("KUPUR").toString().equals("0")) {
			KUPUR = bagIn.get("KUPUR").toString();
		}

		String DIVIDENT_COUPONNO = bagIn.get("DIVIDENT_COUPONNO").toString();
		String PREEMPTIVE_COUPONNO = bagIn.get("PREEMPTIVE_COUPONNO").toString();
		String SERIES = bagIn.get("SERIES").toString();
		String SERIES_GROUP = bagIn.get("SERIES_GROUP").toString();
		String NOMINEE_BEARER = bagIn.get("NOMINEE_BEARER").toString();
		String DESTRUCTION_STAT = bagIn.get("DESTRUCTION_STAT").toString();
		String DEMATERIALIZATION_STAT = bagIn.get("DEMATERIALIZATION_STAT").toString();
		String OPPOSE_STAT = bagIn.get("OPPOSE_STAT").toString();
		String CANCEL_STAT = bagIn.get("CANCEL_STAT").toString();
		String CMB_REC_STAT = bagIn.get("CMB_REC_STAT").toString();
		String CURR_CODE = bagIn.get("CURR_CODE").toString();
		String START_SERIALNO = bagIn.get("START_SERIALNO").toString();
		String END_SERIALNO = bagIn.get("END_SERIALNO").toString();

		/* Denomination tablosunda null deger yok */
		String ilkSeri = "", sonSeri = "";
		if (START_SERIALNO.equals(""))
			ilkSeri = "0";
		else
			ilkSeri = START_SERIALNO;
		if (END_SERIALNO.equals(""))
			sonSeri = "0";
		else
			sonSeri = END_SERIALNO;

		sqlStr = sqlStr + " /* RP076 Küpür Bilgi Raporu */ ";

		sqlStr = sqlStr + "SELECT  ";
		sqlStr = sqlStr + "ISINS.ISIN ISIN, ";
		sqlStr = sqlStr + "SADD.ADD_DEF_CODE EKTANIM, ";
		sqlStr = sqlStr + "DEN.SERIES TERTIB,  ";
		sqlStr = sqlStr + "DEN.SERIES_GROUP TERTIBGRUBU, ";
		sqlStr = sqlStr + "DEN.NOMINEE_BEARER NAMAHAMILINE, ";
		sqlStr = sqlStr + "DEN.KUPUR KUPUR, ";
		sqlStr = sqlStr + "CASE ";
		sqlStr = sqlStr + "WHEN ('" + START_SERIALNO + "' <> '\"\"' AND DEN.START_SERIALNO > '" + START_SERIALNO + "') THEN DEN.START_SERIALNO ";
		sqlStr = sqlStr + "WHEN ('" + START_SERIALNO + "' <> '\"\"' AND DEN.START_SERIALNO < '" + START_SERIALNO + "') THEN TO_NUMBER('"
				+ START_SERIALNO + "') ";
		sqlStr = sqlStr + "WHEN ('" + START_SERIALNO + "' <> '\"\"' AND DEN.START_SERIALNO = '" + START_SERIALNO + "') THEN TO_NUMBER('"
				+ START_SERIALNO + "') ";
		sqlStr = sqlStr + "WHEN ('" + START_SERIALNO + "' = '\"\"' AND '" + END_SERIALNO + "' = '\"\"') THEN DEN.START_SERIALNO ";
		sqlStr = sqlStr + "WHEN ('" + START_SERIALNO + "' = '\"\"' AND '" + END_SERIALNO + "' <> '\"\"') THEN TO_NUMBER('" + END_SERIALNO + "') ";
		sqlStr = sqlStr + "ELSE DEN.START_SERIALNO END BASLANGICSERINO, ";
		sqlStr = sqlStr + "CASE ";
		sqlStr = sqlStr + "WHEN ('" + END_SERIALNO + "' <> '\"\"' AND DEN.END_SERIALNO < '" + END_SERIALNO + "') THEN DEN.END_SERIALNO ";
		sqlStr = sqlStr + "WHEN ('" + END_SERIALNO + "' <> '\"\"' AND DEN.END_SERIALNO > '" + END_SERIALNO + "') THEN TO_NUMBER('" + END_SERIALNO
				+ "') ";
		sqlStr = sqlStr + "WHEN ('" + END_SERIALNO + "' <> '\"\"' AND DEN.END_SERIALNO = '" + END_SERIALNO + "') THEN TO_NUMBER('" + END_SERIALNO
				+ "') ";
		sqlStr = sqlStr + "WHEN ('" + END_SERIALNO + "' = '\"\"' AND '" + START_SERIALNO + "' = '\"\"') THEN DEN.END_SERIALNO ";
		sqlStr = sqlStr + "WHEN ('" + END_SERIALNO + "' = '\"\"' AND '" + START_SERIALNO + "' <> '\"\"') THEN TO_NUMBER('" + START_SERIALNO + "') ";
		sqlStr = sqlStr + "ELSE DEN.END_SERIALNO END BITISSERINO, ";
		sqlStr = sqlStr + "CASE WHEN ('" + ilkSeri + "' <> '0' AND '" + sonSeri + "' <> '0') THEN " +
				"(LEAST(DEN.END_SERIALNO - DEN.START_SERIALNO, DEN.END_SERIALNO-" + ilkSeri + ", " +
				sonSeri + " - DEN.START_SERIALNO, " + sonSeri + " - " + ilkSeri + ")+1) ";
		sqlStr = sqlStr + "WHEN ('" + ilkSeri + "' <> '0' AND '" + sonSeri + "' = '0') THEN " +
				"(LEAST(DEN.END_SERIALNO - DEN.START_SERIALNO, DEN.END_SERIALNO-" + ilkSeri + ")+1) ";
		sqlStr = sqlStr + "WHEN ('" + ilkSeri + "' <> '0' AND '" + sonSeri + "' = '0') THEN " +
				"(LEAST(DEN.END_SERIALNO - DEN.START_SERIALNO, " + sonSeri + " - DEN.START_SERIALNO)+1) ";
		sqlStr = sqlStr + "ELSE DEN.AMOUNT END ADET, ";

		sqlStr = sqlStr
				+ "DECODE(DEN.PAYMENT_BAN_STAT, 'O','Oppose','X','İptal','N','Normal','U','Uyarı','I','Kıymet birleşimi nedeniyle iptal') KIYMET_DURUMU, ";
		sqlStr = sqlStr + "CURR.CURR_DESC DOVIZKODU, ";
		sqlStr = sqlStr + "DEN.DIVIDENT_COUPONNO TEMETTUKUPONNO, ";
		sqlStr = sqlStr + "DEN.PREEMPTIVE_COUPONNO YENIPAYALMA, ";
		sqlStr = sqlStr + "DECODE(DEN.DEMATERIALIZATION_STAT,'Y','EVET','N','HAYIR','U','BİLİNMİYOR','T','YTM DEVİR') KAYDILESMEDURUMU, ";
		sqlStr = sqlStr + "DECODE(DEN.DESTRUCTION_STAT,'Y','MKK - İmha','T','YTM - İmha','N','HAYIR','U','BİLİNMİYOR') IMHADURUMU, ";
		sqlStr = sqlStr + "DECODE(DEN.CANCEL_STAT,'U','BİLİNMİYOR','C','İPTAL SPK 2006 151 9219','P','İPTAL SPK 2012 1188 10022') IPTAL_DURUMU, ";
		sqlStr = sqlStr + "DECODE(DEN.CMB_REC_STAT,'Y','EVET','N','HAYIR','U','BİLİNMİYOR') SPK_KAYIT_DURUMU ";
		sqlStr = sqlStr + "FROM ";
		sqlStr = sqlStr + "DENOMINATIONS DEN, ";
		sqlStr = sqlStr + "ISINS ISINS, ";
		sqlStr = sqlStr + "SEC_ADDITIONAL_DEFS SADD,";
		sqlStr = sqlStr + "CURRENCIES CURR ";
		sqlStr = sqlStr + "WHERE ";
		sqlStr = sqlStr + "DEN.RECORD_STATUS='A' AND ";
		sqlStr = sqlStr + "ISINS.RECORD_STATUS='A' AND ";
		sqlStr = sqlStr + "SADD.RECORD_STATUS='A' AND ";
		sqlStr = sqlStr + "CURR.RECORD_STATUS='A' AND ";
		sqlStr = sqlStr + "DEN.ISIN_OID=ISINS.OBJID  AND ";
		sqlStr = sqlStr + "DEN.ADD_DEF_CODE_OID=SADD.OBJID AND ";
		sqlStr = sqlStr + "DEN.CURR_CODE_OID=CURR.OBJID(+) ";

		if (!START_SERIALNO.equals("") && !END_SERIALNO.equals("")) {
			sqlStr = sqlStr + "AND ((DEN.START_SERIALNO >=? AND DEN.START_SERIALNO<= ?) " +
					"OR (DEN.START_SERIALNO <=  ? AND DEN.END_SERIALNO>= ?) " +
					"OR (DEN.END_SERIALNO >=  ? AND DEN.END_SERIALNO<= ?)) ";
			sqlSp.put("PARAMS", index, "-1", START_SERIALNO);
			index++;
			sqlSp.put("PARAMS", index, "-1", END_SERIALNO);
			index++;
			sqlSp.put("PARAMS", index, "-1", START_SERIALNO);
			index++;
			sqlSp.put("PARAMS", index, "-1", START_SERIALNO);
			index++;
			sqlSp.put("PARAMS", index, "-1", START_SERIALNO);
			index++;
			sqlSp.put("PARAMS", index, "-1", END_SERIALNO);
			index++;
		}
		if (!START_SERIALNO.equals("") && END_SERIALNO.equals("")) {
			sqlStr = sqlStr + "AND DEN.END_SERIALNO>=? AND DEN.START_SERIALNO<=? ";
			sqlSp.put("PARAMS", index, "-1", START_SERIALNO);
			index++;
			sqlSp.put("PARAMS", index, "-1", START_SERIALNO);
			index++;
		}
		if (!END_SERIALNO.equals("") && START_SERIALNO.equals("")) {
			sqlStr = sqlStr + "AND DEN.END_SERIALNO>=? AND DEN.START_SERIALNO<=? ";
			sqlSp.put("PARAMS", index, "-1", END_SERIALNO);
			index++;
			sqlSp.put("PARAMS", index, "-1", END_SERIALNO);
			index++;
		}
		if (!DIVIDENT_COUPONNO.equals("")) {
			sqlStr = sqlStr + "AND DEN.DIVIDENT_COUPONNO =? ";
			sqlSp.put("PARAMS", index, "-1", DIVIDENT_COUPONNO);
			index++;
		}
		if (!PREEMPTIVE_COUPONNO.equals("")) {
			sqlStr = sqlStr + "AND DEN.PREEMPTIVE_COUPONNO =? ";
			sqlSp.put("PARAMS", index, "-1", PREEMPTIVE_COUPONNO);
			index++;
		}
		if (!SERIES.equals("")) {
			sqlStr = sqlStr + "AND DEN.SERIES =? ";
			sqlSp.put("PARAMS", index, "-1", SERIES);
			index++;
		}
		if (!KUPUR.equals("")) {
			sqlStr = sqlStr + "AND DEN.KUPUR =? ";
			sqlSp.put("PARAMS", index, "-1", KUPUR);
			index++;
		}
		if (!SERIES_GROUP.equals("")) {
			sqlStr = sqlStr + "AND DEN.SERIES_GROUP =? ";
			sqlSp.put("PARAMS", index, "-1", SERIES_GROUP);
			index++;
		}
		if (!NOMINEE_BEARER.equals("")) {
			sqlStr = sqlStr + "AND DEN.NOMINEE_BEARER =? ";
			sqlSp.put("PARAMS", index, "-1", NOMINEE_BEARER);
			index++;
		}
		if (!DESTRUCTION_STAT.equals("")) {
			sqlStr = sqlStr + "AND DEN.DESTRUCTION_STAT like ? ";
			sqlSp.put("PARAMS", index, "-1", DESTRUCTION_STAT);
			index++;
		}
		if (!ISIN.equals("")) {
			sqlStr = sqlStr + "AND ISINS.ISIN like  ? ";
			sqlSp.put("PARAMS", index, "-1", ISIN);
			index++;
		}
		if (!ADD_DEF_CODE.equals("")) {
			sqlStr = sqlStr + "AND SADD.ADD_DEF_CODE like  ? ";
			sqlSp.put("PARAMS", index, "-1", ADD_DEF_CODE);
			index++;
		}
		if (!DEMATERIALIZATION_STAT.equals("")) {
			sqlStr = sqlStr + "AND DEN.DEMATERIALIZATION_STAT like ? ";
			sqlSp.put("PARAMS", index, "-1", DEMATERIALIZATION_STAT);
			index++;
		}
		if (!OPPOSE_STAT.equals("")) {
			sqlStr = sqlStr + "AND DEN.PAYMENT_BAN_STAT like ? ";
			sqlSp.put("PARAMS", index, "-1", OPPOSE_STAT);
			index++;
		}
		if (!CANCEL_STAT.equals("")) {
			sqlStr = sqlStr + "AND DEN.CANCEL_STAT like  ? ";
			sqlSp.put("PARAMS", index, "-1", CANCEL_STAT);
			index++;
		}
		if (!CMB_REC_STAT.equals("")) {
			sqlStr = sqlStr + "AND DEN.CMB_REC_STAT like ? ";
			sqlSp.put("PARAMS", index, "-1", CMB_REC_STAT);
			index++;
		}
		if (!CURR_CODE.equals("")) {
			sqlStr = sqlStr + "AND CURR.CURR_CODE like ? ";
			sqlSp.put("PARAMS", index, "-1", CURR_CODE);
			index++;
		}

		sqlStr = sqlStr + "order by SADD.ADD_DEF_CODE, DEN.SERIES, DEN.NOMINEE_BEARER, DEN.KUPUR, DEN.START_SERIALNO, DEN.END_SERIALNO ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}
}