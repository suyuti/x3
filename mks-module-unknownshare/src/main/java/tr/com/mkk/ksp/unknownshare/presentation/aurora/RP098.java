/*
 * Created on 31.Oca.2005
 */
package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author abaser
 */
public class RP098 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws CSException, KSPException {

		SP spOut = new SP();
		int index = 0;

		StringBuilder sqlStrBuffer = new StringBuilder("");
		sqlStrBuffer.append("SELECT  /* RP098 Bilinmeyen Pay Dönüşüm Formu Raporu */");
		sqlStrBuffer.append("  MBRS_2.MBR_ID ISLEM_YAPAN_KURUM, ");
		sqlStrBuffer.append("  MBRS_2.TITLE ISLEM_YAPAN_KURUM_DESC,      ");
		sqlStrBuffer.append("  TO_CHAR(SDE.PROCESS_DATE,'DD/MM/YYYY') TARIH,    ");
		sqlStrBuffer.append("  INVSTRS.REGISTRY_NO YATIRIMCI_SICIL_NO,   ");
		sqlStrBuffer.append("  TRIM(INVSTRS.FIRST_NAME||' '||INVSTRS.LAST_NAME||INVSTRS.TITLE) YATIRIMCI_AD_SOYAD_UNVAN,   ");
		sqlStrBuffer.append("  TI.SDR_INVS_TAX_NO INV_TAX_NO, ");
		sqlStrBuffer.append("  TO_CHAR(TI.PURCHASING_DATE,'DD/MM/YYYY') SEC_BUY_DATE, ");
		sqlStrBuffer.append("  TI.PURCHASING_COST SEC_BUY_PRICE, ");
		sqlStrBuffer.append("  TI.TAX_RATE TAX_RATE,           ");
		sqlStrBuffer.append("  MBRS.MBR_ID KURUM, ");
		sqlStrBuffer.append("  MBRS.TITLE MBR_TITLE, ");
		sqlStrBuffer.append("  AIM.MBR_ACC_NO HESAP,     ");
		sqlStrBuffer.append("  ISNS.ISIN ISIN, ");
		sqlStrBuffer.append("  ISNS.ISIN_DESC ISIN_ACIKLAMA,   ");
		sqlStrBuffer.append("  SAD.ADD_DEF_CODE EK_TANIM, ");
		sqlStrBuffer.append("  SAD.ADD_DEF_DESC EK_TANIM_ACIKLAMA, ");
		sqlStrBuffer.append("  SDE.AMOUNT AMOUNT, ");
		sqlStrBuffer.append("  SDE.UNKNOWN_REF_NO REF_NO, ");
		sqlStrBuffer.append("  SDE.OP_STAT OP_STAT ");
		sqlStrBuffer.append("FROM  ");
		sqlStrBuffer.append("  MEMBERS MBRS, ");
		sqlStrBuffer.append("  MEMBERS MBRS_2,   ");
		sqlStrBuffer.append("  UNKNOWN_INV_SHARES SDE,  ");
		sqlStrBuffer.append("  ACCS_IN_MBRS AIM,  ");
		sqlStrBuffer.append("  INVESTORS INVSTRS, ");
		sqlStrBuffer.append("  MICS MCS, ");
		sqlStrBuffer.append("  ISINS ISNS, ");
		sqlStrBuffer.append("  SEC_ADDITIONAL_DEFS SAD, ");
		sqlStrBuffer.append("  ISINS_MICS IM, ");
		sqlStrBuffer.append("  MSG_ORDER_TAX_INFOS  TI   ");
		sqlStrBuffer.append("WHERE ");
		sqlStrBuffer.append("      SDE.RECORD_STATUS='A'  ");
		sqlStrBuffer.append("  AND MBRS.RECORD_STATUS='A' ");
		sqlStrBuffer.append("  AND MBRS_2.RECORD_STATUS='A'   ");
		sqlStrBuffer.append("  AND AIM.RECORD_STATUS='A' ");
		sqlStrBuffer.append("  AND (INVSTRS.RECORD_STATUS='A' OR INVSTRS.OBJID IS NULL) ");
		sqlStrBuffer.append("  AND MCS.RECORD_STATUS='A' ");
		sqlStrBuffer.append("  AND ISNS.RECORD_STATUS='A' ");
		sqlStrBuffer.append("  AND SAD.RECORD_STATUS='A' ");
		sqlStrBuffer.append("  AND IM.RECORD_STATUS='A' ");
		sqlStrBuffer.append("  AND SDE.REGISTRY_NO_OID=INVSTRS.OBJID(+) ");
		sqlStrBuffer.append("  AND SDE.INV_ACC_ID_OID=AIM.CSD_ACC_ID_OID ");
		sqlStrBuffer.append("  AND SDE.ISSUER_MBR_ID_OID=MBRS_2.OBJID ");
		sqlStrBuffer.append("  AND SDE.RCV_MBR_ID_OID=MBRS.OBJID ");
		sqlStrBuffer.append("  AND SDE.RCV_MBR_ID_OID=AIM.MBR_ID_OID      ");
		sqlStrBuffer.append("  AND AIM.MBR_ID_OID = MBRS.OBJID   ");
		sqlStrBuffer.append("  AND SDE.ISIN_MIC_OID=IM.OBJID   ");
		sqlStrBuffer.append("  AND IM.ISIN_OID=ISNS.OBJID   ");
		sqlStrBuffer.append("  AND IM.MIC_OID=MCS.OBJID   ");
		sqlStrBuffer.append("  AND SDE.ADD_DEF_CODE_OID=SAD.OBJID ");
		sqlStrBuffer.append("  AND SDE.MSG_ID_OID = TI.MSG_ID_OID(+) ");
		sqlStrBuffer.append("  AND SDE.MSG_SEQ_NO = TI.MSG_SEQ_NO(+)   ");

		if (inBag.existsBagKey("INV_REG_NO") && !inBag.get("INV_REG_NO").toString().equals("")) {
			sqlStrBuffer.append("  AND INVSTRS.REGISTRY_NO=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("INV_REG_NO").toString());
		}
		if (inBag.existsBagKey("ISSR_MBR_ID") && !inBag.get("ISSR_MBR_ID").toString().equals("")) {
			sqlStrBuffer.append("  AND MBRS_2.MBR_ID =?   ");
			spOut.put("PARAMS", index++, "-1", inBag.get("ISSR_MBR_ID").toString());
		}
		if (inBag.existsBagKey("RCV_MBR_ID") && !inBag.get("RCV_MBR_ID").toString().equals("")) {
			sqlStrBuffer.append("  AND MBRS.MBR_ID =?   ");
			spOut.put("PARAMS", index++, "-1", inBag.get("RCV_MBR_ID").toString());
		}
		if (inBag.existsBagKey("MBR_ACC_NO") && !inBag.get("MBR_ACC_NO").toString().equals("")) {
			sqlStrBuffer.append("  AND AIM.MBR_ACC_NO =?   ");
			spOut.put("PARAMS", index++, "-1", inBag.get("MBR_ACC_NO").toString());
		}
		if (inBag.existsBagKey("MIC") && !inBag.get("MIC").toString().equals("")) {
			sqlStrBuffer.append("  AND MCS.MIC =?   ");
			spOut.put("PARAMS", index++, "-1", inBag.get("MIC").toString());
		}
		if (inBag.existsBagKey("ISIN") && !inBag.get("ISIN").toString().equals("")) {
			sqlStrBuffer.append("  AND ISNS.ISIN =?   ");
			spOut.put("PARAMS", index++, "-1", inBag.get("ISIN").toString());
		}
		if (inBag.existsBagKey("ADD_DEF_CODE") && !inBag.get("ADD_DEF_CODE").toString().equals("")) {
			sqlStrBuffer.append("  AND SAD.ADD_DEF_CODE =?   ");
			spOut.put("PARAMS", index++, "-1", inBag.get("ADD_DEF_CODE").toString());
		}
		if (inBag.existsBagKey("UNKNOWN_REF_NO") && !inBag.get("UNKNOWN_REF_NO").toString().equals("")) {
			sqlStrBuffer.append("  AND SDE.UNKNOWN_REF_NO =?   ");
			spOut.put("PARAMS", index++, "-1", inBag.get("UNKNOWN_REF_NO").toString());
		}
		if (inBag.existsBagKey("TARIH1") && !inBag.get("TARIH1").toString().equals("")) {
			sqlStrBuffer.append("  AND SDE.PROCESS_DATE>=to_date(?,'yyyymmdd')   ");
			spOut.put("PARAMS", index++, "-1", inBag.get("TARIH1").toString());
		}
		if (inBag.existsBagKey("TARIH2") && !inBag.get("TARIH2").toString().equals("")) {
			sqlStrBuffer.append("  AND SDE.PROCESS_DATE<=to_date(?,'yyyymmdd')   ");
			spOut.put("PARAMS", index++, "-1", inBag.get("TARIH2").toString());
		}
		if (inBag.existsBagKey("ISLEM_TIPI") && !inBag.get("ISLEM_TIPI").toString().equals("")) {
			if (inBag.get("ISLEM_TIPI").toString().equals("IP"))
				sqlStrBuffer.append("  AND SDE.OP_STAT IN ('KO', 'IP', 'KP' )  ");
			else if (inBag.get("ISLEM_TIPI").toString().equals("GR"))
				sqlStrBuffer.append("  AND SDE.OP_STAT IN('GR','ON', 'IG', 'IO', 'KG', 'OG', 'OK')  ");
		}

		// BP10 Extra kriter
		if (inBag.existsBagKey("EXTRA"))
			sqlStrBuffer.append(" " + inBag.get("EXTRA").toString() + " ");

		sqlStrBuffer.append("  ORDER BY   ");
		sqlStrBuffer.append("  SDE.UNKNOWN_REF_NO   ");

		spOut.put("SQL_STR", sqlStrBuffer.toString());

		return spOut;
	}

}
