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
public class RP096 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws CSException, KSPException {

		SP spOut = new SP();
		int index = 0;

		StringBuilder sqlStrBuffer = new StringBuilder(" /*RP096*/ ");
		sqlStrBuffer.append("SELECT ");
		sqlStrBuffer.append(" TO_CHAR (DECODE (SDE.UPDATE_DATE, NULL, SDE.ENTRY_DATE,SDE.UPDATE_DATE ),'DD/MM/YYYY' ) TARIH,  ");
		sqlStrBuffer.append("MBRS.MBR_ID KURUM,  ");
		sqlStrBuffer.append("AIM.MBR_ACC_NO HESAP,  ");
		sqlStrBuffer.append("ISNS.ISIN ISIN, ");
		sqlStrBuffer.append("ISNS.ISIN_DESC ISIN_ACIKLAMA,   ");
		sqlStrBuffer.append("SAD.ADD_DEF_CODE EK_TANIM, ");
		sqlStrBuffer.append("SDE.SERIES TERTIP, ");
		sqlStrBuffer.append("SDE.SERIES_GROUP SERI, ");
		sqlStrBuffer.append("SDE.NOMINEE_BEARER HN, ");
		sqlStrBuffer.append("SDE.DIVIDENT_COUPONNO TEMETTU, ");
		sqlStrBuffer.append("SDE.PREEMPTIVE_COUPONNO YENI_PAY,  ");
		sqlStrBuffer.append("SDE.KUPUR KUPUR, ");
		sqlStrBuffer.append("CUR.CURR_CODE DOVIZ_KODU, ");
		sqlStrBuffer.append("SDE.START_SERIALNO BAS_SERI_NO, ");
		sqlStrBuffer.append("SDE.END_SERIALNO BIT_SERI_NO, ");
		sqlStrBuffer.append("(SDE.END_SERIALNO - SDE.START_SERIALNO +1) SERI_FARK, ");
		sqlStrBuffer.append("SDE.AMOUNT ADET, ");
		sqlStrBuffer.append("SDE.OP_STAT ISLEM_DURUMU, ");
		sqlStrBuffer.append("SDE.DEMAT_REF_NO REFNO ");
		sqlStrBuffer.append("FROM  ");
		sqlStrBuffer.append("MEMBERS MBRS, ");
		sqlStrBuffer.append("SEC_DEMATERIAL_ENTRIES SDE, ");
		sqlStrBuffer.append("ACCS_IN_MBRS AIM, ");
		sqlStrBuffer.append("MICS MCS, ");
		sqlStrBuffer.append("ISINS ISNS, ");
		sqlStrBuffer.append("SEC_ADDITIONAL_DEFS SAD, ");
		sqlStrBuffer.append("ISINS_MICS IM, ");
		sqlStrBuffer.append("CURRENCIES CUR ");
		sqlStrBuffer.append("WHERE ");
		sqlStrBuffer.append("SDE.RECORD_STATUS='A'  ");
		sqlStrBuffer.append("AND MBRS.RECORD_STATUS='A' ");
		sqlStrBuffer.append("AND AIM.RECORD_STATUS(+)='A' ");
		sqlStrBuffer.append("AND MCS.RECORD_STATUS='A' ");
		sqlStrBuffer.append("AND ISNS.RECORD_STATUS='A' ");
		sqlStrBuffer.append("AND SAD.RECORD_STATUS='A' ");
		sqlStrBuffer.append("AND IM.RECORD_STATUS='A' ");
		sqlStrBuffer.append("AND CUR.RECORD_STATUS='A'  ");
		sqlStrBuffer.append("AND SDE.INV_ACC_NO_OID=AIM.CSD_ACC_ID_OID ");
		sqlStrBuffer.append("AND SDE.MBR_ID_OID=AIM.MBR_ID_OID    ");
		sqlStrBuffer.append("AND AIM.MBR_ID_OID = MBRS.OBJID   ");
		sqlStrBuffer.append("AND SDE.ISIN_MIC_OID=IM.OBJID   ");
		sqlStrBuffer.append("AND IM.ISIN_OID=ISNS.OBJID   ");
		sqlStrBuffer.append("AND IM.MIC_OID=MCS.OBJID   ");
		sqlStrBuffer.append("AND SDE.ADD_DEF_CODE_OID=SAD.OBJID ");
		sqlStrBuffer.append("AND SDE.CURR_CODE_OID=CUR.OBJID ");

		if (!inBag.get("MBR_ID").toString().equals("")) {
			// Üye
			String MBR_ID = inBag.get("MBR_ID").toString();
			SP mbrSp = new SP();
			mbrSp.put("MEMBER_ID", MBR_ID);
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp = ServiceExecuter.executeInNewTx(mbrSp);
			String MBR_ID_OID = mbrSp.getAsString("MBR_OID");

			sqlStrBuffer.append("AND SDE.MBR_ID_OID=? ");
			spOut.put("PARAMS", index++, "-1", MBR_ID_OID);
		}

		if (!inBag.get("MBR_ACC_NO").toString().equals("")) {
			sqlStrBuffer.append("AND AIM.MBR_ACC_NO=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("MBR_ACC_NO").toString());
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
			sqlStrBuffer.append("AND SDE.KUPUR=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("KUPUR").toString());
		}

		if (!inBag.get("SERIES").toString().equals("")) {
			sqlStrBuffer.append("AND SDE.SERIES=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("SERIES").toString());
		}

		if (!inBag.get("NOMINEE_BEARER").toString().equals("")) {
			sqlStrBuffer.append("AND SDE.NOMINEE_BEARER=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("NOMINEE_BEARER").toString());
		}

		if (!inBag.get("SERIES_GROUP").toString().equals("")) {
			sqlStrBuffer.append("AND SDE.START_SERIALNO <= ? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("SERIES_GROUP").toString());
		}

		if (!inBag.get("SERIES_GROUP").toString().equals("")) {
			sqlStrBuffer.append("AND SDE.END_SERIALNO >= ? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("SERIES_GROUP").toString());
		}

		if (!inBag.get("CREATION_DATE_START").toString().equals("") && !inBag.get("CREATION_DATE_END").toString().equals("")) {
			sqlStrBuffer.append("AND ((SDE.UPDATE_DATE BETWEEN TO_DATE (?, 'YYYYMMDD')AND TO_DATE (?, 'YYYYMMDD')) ");
			sqlStrBuffer.append("OR      ");
			sqlStrBuffer.append("(SDE.ENTRY_DATE BETWEEN TO_DATE (?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD')) AND SDE.UPDATE_DATE IS NULL) ");

			spOut.put("PARAMS", index++, "-1", inBag.get("CREATION_DATE_START").toString());
			spOut.put("PARAMS", index++, "-1", inBag.get("CREATION_DATE_END").toString());
			spOut.put("PARAMS", index++, "-1", inBag.get("CREATION_DATE_START").toString());
			spOut.put("PARAMS", index++, "-1", inBag.get("CREATION_DATE_END").toString());

		}

		if (!inBag.get("DEMAT_REF_NO").toString().equals("")) {
			sqlStrBuffer.append("AND TO_CHAR(SDE.DEMAT_REF_NO)=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("DEMAT_REF_NO").toString());
		}

		if (!inBag.get("OP_STAT").toString().equals("")) {
			sqlStrBuffer.append("AND SDE.OP_STAT = ? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("OP_STAT").toString());
		}

		sqlStrBuffer.append("GROUP BY  ");
		sqlStrBuffer.append("TO_CHAR (DECODE (SDE.UPDATE_DATE, NULL, SDE.ENTRY_DATE,SDE.UPDATE_DATE ),'DD/MM/YYYY' ), ");
		sqlStrBuffer.append("MBRS.MBR_ID,  ");
		sqlStrBuffer.append("AIM.MBR_ACC_NO,  ");
		sqlStrBuffer.append("ISNS.ISIN, ");
		sqlStrBuffer.append("ISNS.ISIN_DESC,   ");
		sqlStrBuffer.append("SAD.ADD_DEF_CODE, ");
		sqlStrBuffer.append("SDE.SERIES, ");
		sqlStrBuffer.append("SDE.SERIES_GROUP, ");
		sqlStrBuffer.append("SDE.NOMINEE_BEARER, ");
		sqlStrBuffer.append("SDE.PREEMPTIVE_COUPONNO,  ");
		sqlStrBuffer.append("SDE.DIVIDENT_COUPONNO, ");
		sqlStrBuffer.append("SDE.KUPUR, ");
		sqlStrBuffer.append("SDE.START_SERIALNO, ");
		sqlStrBuffer.append("SDE.END_SERIALNO, ");
		sqlStrBuffer.append("(SDE.END_SERIALNO - SDE.START_SERIALNO +1), ");
		sqlStrBuffer.append("SDE.AMOUNT, ");
		sqlStrBuffer.append("SDE.DEMAT_REF_NO, ");
		sqlStrBuffer.append("CUR.CURR_CODE, ");
		sqlStrBuffer.append("SDE.OP_STAT ");

		sqlStrBuffer.append("ORDER BY ");
		sqlStrBuffer.append("MBRS.MBR_ID,  ");
		sqlStrBuffer.append("AIM.MBR_ACC_NO,  ");
		sqlStrBuffer.append("ISNS.ISIN, ");
		sqlStrBuffer.append("SAD.ADD_DEF_CODE ");

		spOut.put("SQL_STR", sqlStrBuffer.toString());

		return spOut;
	}

}
