
package tr.com.mkk.ksp.securities.presentation.aurora;

import java.math.BigDecimal;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

public class RP188 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String isin1 = "", isin2 = "", date1 = "", date2 = "", islemTuru = "";
		BigDecimal startSerialNo = new BigDecimal(0);
		BigDecimal endSerialNo = new BigDecimal(0);
		boolean fullEntry = true;
		// parametreler
		if (bagIn.existsBagKey("ISIN1") && !bagIn.get("ISIN1").toString().equals(""))
			isin1 = bagIn.get("ISIN1").toString();
		if (bagIn.existsBagKey("ISIN2") && !bagIn.get("ISIN2").toString().equals(""))
			isin2 = bagIn.get("ISIN2").toString();
		if (bagIn.existsBagKey("DATE1") && !bagIn.get("DATE1").toString().equals(""))
			date1 = bagIn.get("DATE1").toString();
		if (bagIn.existsBagKey("DATE2") && !bagIn.get("DATE2").toString().equals(""))
			date2 = bagIn.get("DATE2").toString();
		if (bagIn.existsBagKey("START_SERIALNO") && !bagIn.get("START_SERIALNO").toString().equals(""))
			startSerialNo = bagIn.get("START_SERIALNO").toBigDecimal();
		else
			fullEntry = false;
		if (bagIn.existsBagKey("END_SERIALNO") && !bagIn.get("END_SERIALNO").toString().equals(""))
			endSerialNo = bagIn.get("END_SERIALNO").toBigDecimal();
		else
			fullEntry = false;
		if (bagIn.existsBagKey("ISLEM_TURU") && !bagIn.get("ISLEM_TURU").toString().equals(""))
			islemTuru = bagIn.get("ISLEM_TURU").toString();

		if (startSerialNo.compareTo(endSerialNo) > 0 && fullEntry)
			throw new KSPException(ErrorConstants.F062_errorCode, "ilk seri numarası son seri numarasından büyük olamaz");

		String mbrId = bagIn.get("VAR_MBR").toString();
		SP sqlSp = new SP();
		int index = 0;

		StringBuilder sqlStr = new StringBuilder("");
		sqlStr.append(" /* RP188 Küpür Log Raporu */ ");
		sqlStr.append("SELECT ");
		sqlStr.append("ISINS.ISIN ISIN,  ");
		sqlStr.append("ISINS.ISIN_DESC ISIN_DESC,  ");
		sqlStr.append("SADD.ADD_DEF_CODE EKTANIM,  ");
		sqlStr.append("DENLOGS.SERIES TERTIB, ");
		sqlStr.append("DENLOGS.SERIES TERTIB,   ");
		sqlStr.append("DENLOGS.SERIES_GROUP TERTIBGRUBU,  ");
		sqlStr.append("DENLOGS.NOMINEE_BEARER NAMAHAMILINE,  ");
		sqlStr.append("DENLOGS.KUPUR KUPUR,  ");
		sqlStr.append("DENLOGS.START_SERIALNO BASLANGICSERINO,  ");
		sqlStr.append("DENLOGS.END_SERIALNO BITISSERINO,  ");
		sqlStr.append("DENLOGS.AMOUNT ADET, ");
		sqlStr.append(
				"DECODE(DENLOGS.PAYMENT_BAN_STAT, 'O','Oppose','X','İptal','N','Normal','U','Uyarı','I','Kıymet birleşimi nedeniyle iptal') KIYMET_DURUMU,  ");
		sqlStr.append("CURR.CURR_DESC DOVIZKODU,  ");
		sqlStr.append("DENLOGS.DIVIDENT_COUPONNO TEMETTUKUPONNO,  ");
		sqlStr.append("DENLOGS.PREEMPTIVE_COUPONNO YENIPAYALMA, ");
		sqlStr.append("DECODE(DENLOGS.DESTRUCTION_STAT,'Y','MKK - İmha','T','YTM - İmha','N','HAYIR','U','BİLİNMİYOR') IMHADURUMU, ");
		sqlStr.append("DECODE(DENLOGS.DEMATERIALIZATION_STAT,'Y','EVET','N','HAYIR','U','BİLİNMİYOR','T','YTM DEVİR') KAYDILESMEDURUMU, ");
		sqlStr.append("DECODE(DENLOGS.CANCEL_STAT,'U','BİLİNMİYOR','C','İPTAL SPK 2006 151 9219','P','İPTAL SPK 2012 1188 10022') IPTAL_DURUMU, ");
		sqlStr.append("DECODE(DENLOGS.CMB_REC_STAT,'Y','EVET','N','HAYIR','U','BİLİNMİYOR') SPK_KAYIT_DURUMU, ");
		sqlStr.append("DENLOGS.PAYMENT_BAN_STAT_DESC ACIKLAMA, ");
		sqlStr.append(
				"DECODE(DENLOGS.OP_STAT,'ON','Giriş Onay','GN','Güncelleme','KB','Küpür Bölme','KD','Küpür Düzeltme', 'KI', 'Küpür İmha','KY','YTM İmha') ISLEM_TURU, ");
		sqlStr.append("DENLOGS.STATUS_CODE KAYIT_DURUMU, ");
		sqlStr.append("DENLOGS.MBR_USERCODE ISLEMI_YAPAN_KULLANICI, ");
		sqlStr.append("TO_CHAR(DENLOGS.LOG_DATE, 'dd/mm/yyyy hh24:mi:ss') ISLEM_TARIHI ");
		sqlStr.append("FROM DENOMINATIONS_LOGS DENLOGS, ISINS ISINS, SEC_ADDITIONAL_DEFS SADD, CURRENCIES CURR ");

		if (!mbrId.equals("")) {
			sqlStr.append(" ,members mbr ");
		}

		sqlStr.append("WHERE DENLOGS.RECORD_STATUS = 'A' ");
		sqlStr.append("AND ISINS.RECORD_STATUS = 'A'  ");
		sqlStr.append("AND SADD.RECORD_STATUS = 'A'  ");
		sqlStr.append("AND CURR.RECORD_STATUS = 'A'  ");
		sqlStr.append("AND DENLOGS.ISIN_OID=ISINS.OBJID   ");
		sqlStr.append("AND DENLOGS.ADD_DEF_CODE_OID=SADD.OBJID ");
		sqlStr.append("AND DENLOGS.CURR_CODE_OID=CURR.OBJID  ");
		sqlStr.append("  ");

		if (!mbrId.equals("")) {
			sqlStr.append(" AND MBR.RECORD_STATUS='A' ");
			sqlStr.append(" AND ISINS.MBR_ID_OID=MBR.OBJID ");
			sqlStr.append(" AND MBR.MBR_ID=?  ");

			sqlSp.put("PARAMS", index, "-1", mbrId);
			index++;
		}

		if (startSerialNo.compareTo(new BigDecimal(0)) == 1 && endSerialNo.compareTo(new BigDecimal(0)) == 1) {
			sqlStr.append("AND ((DENLOGS.START_SERIALNO >= ? AND DENLOGS.START_SERIALNO <= ?) ");
			sqlStr.append("OR (DENLOGS.START_SERIALNO <= ? AND DENLOGS.END_SERIALNO >= ?) ");
			sqlStr.append("OR (DENLOGS.END_SERIALNO >= ? AND DENLOGS.END_SERIALNO <= ?)) ");

			sqlSp.put("PARAMS", index, "-1", startSerialNo);
			index++;
			sqlSp.put("PARAMS", index, "-1", endSerialNo);
			index++;
			sqlSp.put("PARAMS", index, "-1", startSerialNo);
			index++;
			sqlSp.put("PARAMS", index, "-1", startSerialNo);
			index++;
			sqlSp.put("PARAMS", index, "-1", startSerialNo);
			index++;
			sqlSp.put("PARAMS", index, "-1", endSerialNo);
			index++;
		}
		if (startSerialNo.compareTo(new BigDecimal(0)) == 1 && endSerialNo.compareTo(new BigDecimal(0)) < 1) {
			sqlStr.append("AND DENLOGS.END_SERIALNO >= ? ");
			sqlSp.put("PARAMS", index, "-1", startSerialNo.toString());
			index++;
		}
		if (startSerialNo.compareTo(new BigDecimal(0)) < 1 && endSerialNo.compareTo(new BigDecimal(0)) == 1) {
			sqlStr.append("AND DENLOGS.START_SERIALNO <= ? ");
			sqlSp.put("PARAMS", index, "-1", endSerialNo.toString());
			index++;
		}

		if (!isin1.equals("")) {
			sqlStr.append("AND ISINS.ISIN >= ? ");
			sqlSp.put("PARAMS", index, "-1", isin1);
			index++;
		}
		if (!isin2.equals("")) {
			sqlStr.append(" AND ISINS.ISIN <=  ? ");
			sqlSp.put("PARAMS", index, "-1", isin2);
			index++;
		}
		if (!date1.equals("")) {
			sqlStr.append(" AND DENLOGS.LOG_DATE >= TO_DATE(?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", date1);
			index++;
		}
		if (!date2.equals("")) {
			sqlStr.append(" AND DENLOGS.LOG_DATE <= TO_DATE(?, 'YYYYMMDD') + .99999 ");
			sqlSp.put("PARAMS", index, "-1", date2);
			index++;
		}
		if (!islemTuru.equals("")) {
			sqlStr.append("AND DENLOGS.OP_STAT = ? ");
			sqlSp.put("PARAMS", index, "-1", islemTuru);
			index++;
		}

		if (bagIn.existsBagKey("EK_TANIM") && !bagIn.get("EK_TANIM").toString().equals("")) {
			sqlStr.append("AND SADD.ADD_DEF_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("EK_TANIM").toString());
			index++;
		}
		if (bagIn.existsBagKey("KUPUR") && !bagIn.get("KUPUR").toString().equals("0.000")) {
			sqlStr.append("AND DENLOGS.KUPUR = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("KUPUR").toString());
			index++;
		}
		if (bagIn.existsBagKey("DOVIZ_KODU") && !bagIn.get("DOVIZ_KODU").toString().equals("")) {
			sqlStr.append("AND CURR.CURR_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DOVIZ_KODU").toString());
			index++;
		}
		if (bagIn.existsBagKey("TERTIP") && !bagIn.get("TERTIP").toString().equals("")) {
			sqlStr.append("AND DENLOGS.SERIES = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TERTIP").toString());
			index++;
		}
		if (bagIn.existsBagKey("TERTIP_GRUBU") && !bagIn.get("TERTIP_GRUBU").toString().equals("")) {
			sqlStr.append("AND DENLOGS.SERIES_GROUP = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TERTIP_GRUBU").toString());
			index++;
		}

		sqlStr.append("ORDER BY ISINS.ISIN, DENLOGS.LOG_DATE, SADD.ADD_DEF_CODE, DENLOGS.SERIES, ");
		sqlStr.append("DENLOGS.NOMINEE_BEARER, DENLOGS.KUPUR, DENLOGS.START_SERIALNO, DENLOGS.END_SERIALNO, ");
		sqlStr.append("DENLOGS.STATUS_CODE DESC ");

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}
}
