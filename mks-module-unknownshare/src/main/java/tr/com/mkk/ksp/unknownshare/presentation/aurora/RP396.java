/*
 * Created on 31.Oca.2005
 */
package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

/**
 * @author abaser
 */
public class RP396 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws CSException, KSPException {

		SP spOut = new SP();
		int index = 0;

		StringBuilder sqlStrBuffer = new StringBuilder(" /*RP396*/ ");
		sqlStrBuffer.append("SELECT ");
		sqlStrBuffer.append(" TO_CHAR (DECODE (YTM.UPDATE_DATE, NULL, YTM.ENTRY_DATE,YTM.UPDATE_DATE ),'DD/MM/YYYY' ) TARIH,  ");
		sqlStrBuffer.append("MBRS.MBR_ID KURUM,  ");
		sqlStrBuffer.append("ISNS.ISIN ISIN, ");
		sqlStrBuffer.append("ISNS.ISIN_DESC ISIN_ACIKLAMA,   ");
		sqlStrBuffer.append("SAD.ADD_DEF_CODE EK_TANIM, ");
		sqlStrBuffer.append("YTM.SERIES TERTIP, ");
		sqlStrBuffer.append("YTM.SERIES_GROUP SERI, ");
		sqlStrBuffer.append("YTM.NOMINEE_BEARER HN, ");
		sqlStrBuffer.append("YTM.DIVIDENT_COUPONNO TEMETTU, ");
		sqlStrBuffer.append("YTM.PREEMPTIVE_COUPONNO YENI_PAY,  ");
		sqlStrBuffer.append("YTM.KUPUR KUPUR, ");
		sqlStrBuffer.append("CUR.CURR_CODE DOVIZ_KODU, ");
		sqlStrBuffer.append("YTM.START_SERIALNO BAS_SERI_NO, ");
		sqlStrBuffer.append("YTM.END_SERIALNO BIT_SERI_NO, ");
		sqlStrBuffer.append("(YTM.END_SERIALNO - YTM.START_SERIALNO +1) SERI_FARK, ");
		sqlStrBuffer.append("YTM.AMOUNT ADET, ");
		sqlStrBuffer.append("YTM.OP_STAT ISLEM_DURUMU, ");
		sqlStrBuffer.append("YTM.DEMAT_REF_NO REFNO, ");
		sqlStrBuffer.append("YTM.DIVIDENT_DEFICIENT_COUPONNO || DECODE(YTM.DIVIDENT_DEFICIENT_COUPONNO,'',' ',' / ') || YTM.PREEMPTIVE_DEFICIENT_COUPONNO  EKSIK_KUPON, ");
		sqlStrBuffer.append("YTM.DIVIDENT_EXTRA_COUPONNO || DECODE(YTM.DIVIDENT_EXTRA_COUPONNO,'',' ',' / ') || YTM.PREEMPTIVE_EXTRA_COUPONNO FAZLA_KUPON, ");
		sqlStrBuffer.append("YTM.First_Name AD,  ");
		sqlStrBuffer.append("YTM.Last_Name SOYAD,  ");
		sqlStrBuffer.append("YTM.Mernis TCKN,  ");
		sqlStrBuffer.append("YTM.Title UNVAN, ");
		sqlStrBuffer.append("YTM.Vkn VKN  ");
		sqlStrBuffer.append("FROM  ");
		sqlStrBuffer.append("MEMBERS MBRS, ");
		sqlStrBuffer.append("YTM_TRANSFER_ENTRIES YTM, ");
		sqlStrBuffer.append("ISINS ISNS, ");
		sqlStrBuffer.append("SEC_ADDITIONAL_DEFS SAD, ");
		sqlStrBuffer.append("ISINS_MICS IM, ");
		sqlStrBuffer.append("CURRENCIES CUR ");
		sqlStrBuffer.append("WHERE ");
		sqlStrBuffer.append("YTM.RECORD_STATUS='A'  ");
		sqlStrBuffer.append("AND MBRS.RECORD_STATUS='A' ");
		sqlStrBuffer.append("AND ISNS.RECORD_STATUS='A' ");
		sqlStrBuffer.append("AND SAD.RECORD_STATUS='A' ");
		sqlStrBuffer.append("AND IM.RECORD_STATUS='A' ");
		sqlStrBuffer.append("AND CUR.RECORD_STATUS='A'  ");
		sqlStrBuffer.append("AND YTM.ISIN_MIC_OID=IM.OBJID   ");
		sqlStrBuffer.append("AND IM.ISIN_OID=ISNS.OBJID   ");
		sqlStrBuffer.append("AND MBRS.OBJID=YTM.Issuer_Mbr_Id_Oid ");
		sqlStrBuffer.append("AND YTM.ADD_DEF_CODE_OID=SAD.OBJID ");
		sqlStrBuffer.append("AND YTM.CURR_CODE_OID=CUR.OBJID ");

		if (!inBag.get("MBR_ID").toString().equals("")) {
			// Üye
			String MBR_ID = inBag.get("MBR_ID").toString();
			SP mbrSp = new SP();
			mbrSp.put("MEMBER_ID", MBR_ID);
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp = ServiceExecuter.executeInNewTx(mbrSp);
			String MBR_ID_OID = mbrSp.getAsString("MBR_OID");

			sqlStrBuffer.append("AND YTM.ISSUER_MBR_ID_OID=? ");
			spOut.put("PARAMS", index++, "-1", MBR_ID_OID);
		}

		if (!inBag.get("ISIN").toString().equals("")) {
			sqlStrBuffer.append("AND ISNS.ISIN=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("ISIN").toString());
		}

		if (!inBag.get("ADD_DEF_CODE").toString().equals("")) {
			sqlStrBuffer.append("AND SAD.ADD_DEF_CODE=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("ADD_DEF_CODE").toString());
		}

		if (!inBag.get("KUPUR").toString().equals("")) {
			sqlStrBuffer.append("AND YTM.KUPUR=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("KUPUR").toString());
		}

		if (!inBag.get("SERIES").toString().equals("")) {
			sqlStrBuffer.append("AND YTM.SERIES=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("SERIES").toString());
		}

		if (!inBag.get("NOMINEE_BEARER").toString().equals("")) {
			sqlStrBuffer.append("AND YTM.NOMINEE_BEARER=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("NOMINEE_BEARER").toString());
		}

		if (!inBag.get("SERIES_GROUP").toString().equals("")) {
			sqlStrBuffer.append("AND YTM.START_SERIALNO <= ? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("SERIES_GROUP").toString());
		}

		if (!inBag.get("SERIES_GROUP").toString().equals("")) {
			sqlStrBuffer.append("AND YTM.END_SERIALNO >= ? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("SERIES_GROUP").toString());
		}

		if (!inBag.get("CREATION_DATE_START").toString().equals("") && !inBag.get("CREATION_DATE_END").toString().equals("")) {
			sqlStrBuffer.append("AND ((YTM.UPDATE_DATE BETWEEN TO_DATE (?, 'YYYYMMDD')AND TO_DATE (?, 'YYYYMMDD')) ");
			sqlStrBuffer.append("OR      ");
			sqlStrBuffer.append("(YTM.ENTRY_DATE BETWEEN TO_DATE (?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD')) AND YTM.UPDATE_DATE IS NULL) ");

			spOut.put("PARAMS", index++, "-1", inBag.get("CREATION_DATE_START").toString());
			spOut.put("PARAMS", index++, "-1", inBag.get("CREATION_DATE_END").toString());
			spOut.put("PARAMS", index++, "-1", inBag.get("CREATION_DATE_START").toString());
			spOut.put("PARAMS", index++, "-1", inBag.get("CREATION_DATE_END").toString());

		}

		if (!inBag.get("DEMAT_REF_NO").toString().equals("")) {
			sqlStrBuffer.append("AND TO_CHAR(YTM.DEMAT_REF_NO)=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("DEMAT_REF_NO").toString());
		}

		if (!inBag.get("OP_STAT").toString().equals("")) {
			sqlStrBuffer.append("AND YTM.OP_STAT = ? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("OP_STAT").toString());
		}

		sqlStrBuffer.append("GROUP BY  ");
		sqlStrBuffer.append("TO_CHAR (DECODE (YTM.UPDATE_DATE, NULL, YTM.ENTRY_DATE,YTM.UPDATE_DATE ),'DD/MM/YYYY' ), ");
		sqlStrBuffer.append("MBRS.MBR_ID,  ");
		sqlStrBuffer.append("ISNS.ISIN, ");
		sqlStrBuffer.append("ISNS.ISIN_DESC,   ");
		sqlStrBuffer.append("SAD.ADD_DEF_CODE, ");
		sqlStrBuffer.append("YTM.SERIES, ");
		sqlStrBuffer.append("YTM.SERIES_GROUP, ");
		sqlStrBuffer.append("YTM.NOMINEE_BEARER, ");
		sqlStrBuffer.append("YTM.PREEMPTIVE_COUPONNO,  ");
		sqlStrBuffer.append("YTM.DIVIDENT_COUPONNO, ");
		sqlStrBuffer.append("YTM.KUPUR, ");
		sqlStrBuffer.append("YTM.START_SERIALNO, ");
		sqlStrBuffer.append("YTM.END_SERIALNO, ");
		sqlStrBuffer.append("(YTM.END_SERIALNO - YTM.START_SERIALNO +1), ");
		sqlStrBuffer.append("YTM.AMOUNT, ");
		sqlStrBuffer.append("YTM.DEMAT_REF_NO, ");
		sqlStrBuffer.append("CUR.CURR_CODE, ");
		sqlStrBuffer.append("YTM.OP_STAT, ");
		sqlStrBuffer.append("YTM.Stat_Desc,  ");
		sqlStrBuffer.append("YTM.First_Name,  ");
		sqlStrBuffer.append("YTM.Last_Name,  ");
		sqlStrBuffer.append("YTM.Mernis,  ");
		sqlStrBuffer.append("YTM.Title, ");
		sqlStrBuffer.append("YTM.DIVIDENT_DEFICIENT_COUPONNO, ");
		sqlStrBuffer.append("YTM.DIVIDENT_EXTRA_COUPONNO, ");
		sqlStrBuffer.append("YTM.PREEMPTIVE_DEFICIENT_COUPONNO, ");
		sqlStrBuffer.append("YTM.PREEMPTIVE_EXTRA_COUPONNO, ");
		sqlStrBuffer.append("YTM.Vkn   ");

		sqlStrBuffer.append("ORDER BY ");
		sqlStrBuffer.append("MBRS.MBR_ID,  ");
		sqlStrBuffer.append("ISNS.ISIN, ");
		sqlStrBuffer.append("SAD.ADD_DEF_CODE ");

		spOut.put("SQL_STR", sqlStrBuffer.toString());

		return spOut;
	}

}
