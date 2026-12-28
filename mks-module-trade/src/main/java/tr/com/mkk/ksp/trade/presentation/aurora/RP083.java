/*
 * Created on 22.Şub.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.trade.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author otortop
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP083 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT /* RP083 SAKLAMACI BILDIRIM RAPORU */ ");
		strSql.append(" INVS.REGISTRY_NO SICIL_NO, ");
		strSql.append(" AIM.MBR_ACC_NO HESAP_NO, ");
		strSql.append(" TRIM(INVS.FIRST_NAME||' '||INVS.LAST_NAME||' '||INVS.TITLE) AD_SOYAD_UNVAN, ");
		strSql.append(" MBRS_1.MBR_ID ARACI_KURUM_KODU, ");
		strSql.append(" MBRS_2.MBR_ID SAKLAMACI_KURUM_KODU, ");
		strSql.append(" TO_CHAR(ICSD.SETTLEMENT_DATE,'DD/MM/YYYY') TARIH, ");
		strSql.append(" MCS.MIC MIC, ");
		strSql.append(" ISNS.ISIN ISIN, ");
		strSql.append(" SAD.ADD_DEF_CODE EK_TANIM, ");
		strSql.append(" ICSD.AMOUNT MIKTAR, ");
		strSql.append(" DECODE(ICSD.DC_FLAG,'C','A','D','S') ALIS_SATIS, ");
		strSql.append(" TRL_AMOUNT  TUTAR ");
		strSql.append(" 		FROM          ");
		strSql.append(" TRADE_CI  ICSD, ");
		strSql.append(" Inv_settlement_Dc isd, ");
		strSql.append(" ACCS_IN_MBRS AIM, ");
		strSql.append(" ACCOUNT_IDENTITIES AI, ");
		strSql.append(" INVESTORS INVS, ");
		strSql.append(" MEMBERS MBRS_1, ");
		strSql.append(" MEMBERS MBRS_2, ");
		strSql.append(" ISINS_MICS IM, ");
		strSql.append(" ISINS ISNS, ");
		strSql.append(" MICS MCS, ");
		strSql.append(" SEC_ADDITIONAL_DEFS SAD, ");
		strSql.append(" MEMBER_CLASSES MC ");
		strSql.append(" 		WHERE          ");
		strSql.append(" ICSD.RECORD_STATUS='A' ");
		strSql.append(" AND AIM.RECORD_STATUS='A' ");
		strSql.append(" AND (AI.RECORD_STATUS='A' OR AI.OBJID IS NULL) ");
		strSql.append(" AND (INVS.RECORD_STATUS='A' OR INVS.OBJID IS NULL) ");
		strSql.append(" AND MBRS_1.RECORD_STATUS='A' ");
		strSql.append(" AND MBRS_2.RECORD_STATUS='A' ");
		strSql.append(" AND IM.RECORD_STATUS='A' ");
		strSql.append(" AND ISNS.RECORD_STATUS='A' ");
		strSql.append(" AND MCS.RECORD_STATUS='A' ");
		strSql.append(" AND SAD.RECORD_STATUS='A' ");
		strSql.append(" AND MC.RECORD_STATUS='A' ");
		strSql.append(" AND ICSD.CDS_ACC_ID_OID=AIM.CSD_ACC_ID_OID ");
		strSql.append(" AND AIM.CSD_ACC_ID_OID=AI.CSD_ACC_ID_OID(+) ");
		strSql.append(" AND AI.REGISTRY_NO_OID=INVS.OBJID(+) ");
		strSql.append(" AND ISD.CI_MBR_ID_OID=MBRS_1.OBJID ");
		strSql.append(" AND ICSD.CI_MBR_ID_OID=MBRS_2.OBJID ");
		strSql.append(" AND ICSD.ISIN_MIC_OID=IM.OBJID ");
		strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
		strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
		strSql.append(" AND ICSD.ADD_DEF_OID=SAD.OBJID ");
		strSql.append(" AND MBRS_1.MBR_CLASS_CODE_OID=MC.OBJID ");
		strSql.append(" and isd.objid = icsd.inv_Sett_dc_Oid ");

		// Parameters
		strSql.append(" AND (MBRS_1.MBR_ID LIKE NVL(?,'%') ");
		strSql.append(" OR MBRS_2.MBR_ID LIKE NVL(?,'%')) ");
		strSql.append(" AND MCS.MIC LIKE NVL(?,'%') ");
		strSql.append(" AND ISNS.ISIN LIKE NVL(?,'%') ");
		strSql.append(" AND SAD.ADD_DEF_CODE LIKE NVL(?,'%') ");
		strSql.append(" AND AIM.MBR_ACC_NO LIKE NVL(?,'%') ");
		strSql.append(" AND ICSD.AMOUNT BETWEEN NVL(?,'0') AND NVL(?,'999999999999999') ");
		strSql.append(" AND NVL(TO_CHAR(INVS.REGISTRY_NO),'%') LIKE NVL(?,'%') ");
		strSql.append(" AND TO_CHAR(ICSD.SETTLEMENT_DATE,'YYYYMMDD') BETWEEN NVL(?,'00010101') AND NVL(?,'99991231') ");

		// Parameters from aurora screen for JDBC
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MBR_ID").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MBR_ID").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MIC").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISIN").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ADD_DEF_CODE").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MBR_ACC_NO").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("NET_AMOUNT_1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("NET_AMOUNT_2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("REGISTRY_NO").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("SETTLEMENT_DATE_1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("SETTLEMENT_DATE_2").toString());

		// SQL Query into CSBag
		spOut.put("SQL_STR", strSql.toString());
		return spOut;

	}

}
