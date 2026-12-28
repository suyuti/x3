
package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author ergül
 */

public class RP089 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP sqlSp = new SP();
		int index = 0;

		String MMBR_ID = bagIn.get("MMBR_ID").toString();
		String MMBR_ACC_NO = bagIn.get("MMBR_ACC_NO").toString();
		String MMBR_SUB_ACC_NO = bagIn.get("MMBR_SUB_ACC_NO").toString();
		String IMBR_ID = bagIn.get("IMBR_ID").toString();
		String IMBR_ACC_NO = bagIn.get("IMBR_ACC_NO").toString();
		String MIC = bagIn.get("MIC").toString();
		String ISIN = bagIn.get("ISIN").toString();
		String KAPSAM = bagIn.get("KAPSAM").toString();
		String HACIZ = bagIn.get("HACIZ").toString();
		String TMBR_ID = bagIn.get("TMBR_ID").toString();
		String TMBR_ACC_NO = bagIn.get("TMBR_ACC_NO").toString();
		String TESIS_TARIH = bagIn.get("TESIS_TARIH").toString();

		String sqlStr1 = "SELECT OBJID FROM SEC_ADDITIONAL_DEFS " +
				"WHERE SUBSTR (ADD_DEF_CODE, 3, 1) in ('O','T','H') " +
				"AND RECORD_STATUS='A' " +
				"AND length(ADD_DEF_CODE)>2 ";

		if (MMBR_SUB_ACC_NO.equals("")) {
			StringBuilder sqlStr = new StringBuilder(/*
														 * RP089 Intifa Raporu
														 * RHNA harici
														 */);
			sqlStr.append("SELECT DISTINCT ");
			sqlStr.append("OWMBRS.MBR_ID INTIFA_TESIS_KURUM_KODU, ");
			sqlStr.append("OWACC.MBR_ACC_NO INTIFA_TESIS_HESAP, ");
			sqlStr.append("USUFMBRS.MBR_ID INTIFA_KURUM_KODU, ");
			sqlStr.append("USUFACC.MBR_ACC_NO INTIFA_HESAP, ");
			sqlStr.append("MIC MIC, ");
			sqlStr.append("ISIN ISIN ,");
			sqlStr.append("EKTANIM EK_TANIM, ");
			sqlStr.append("DECODE(INTIFA,'H','HEPSİ','O','OY HAKKI','T','TEMETTÜ HAKKI') KAPSAM, ");
			sqlStr.append("BAL_MBR_ACC_NO MALIK_HESAP, ");
			sqlStr.append("BAL_MBR_ID MALIK_KURUM_KODU, ");
			sqlStr.append("SUB_ACC_CODE MALIK_ALT_HESAP, ");
			sqlStr.append("BALANCE BALANCE, ");
			sqlStr.append("DECODE(SUB_ACC_CODE,'HACZ','EVET','HAYIR') HACIZ, ");
			sqlStr.append("TO_CHAR(USUF.MATURITY_DATE,'DD/MM/YYYY') VADE, ");
			sqlStr.append("TO_CHAR(USUF.CREATION_DATE,'DD/MM/YYYY') TESIS_EDILEN_TARIH, ");
			sqlStr.append("BAL.INVTITLE MALIK_KURUM_TITLE, ");
			sqlStr.append("OWACC.TITLE TESIS_KURUM_TITLE, ");
			sqlStr.append("USUFACC.TITLE INTIFA_KURUM_TITLE, ");
			sqlStr.append("'' SAKLAMACI_KURUM, ");
			sqlStr.append("'' SAKLAMACI_HESAP, ");
			sqlStr.append("'' SAKLAMACI_ALT_HESAP ");
			sqlStr.append("from USUFRUCTS USUF, ");
			sqlStr.append("( select ");
			sqlStr.append("MIC.MIC MIC, ");
			sqlStr.append("ISIN.ISIN ISIN, ");

			sqlStr.append("SAD.ADD_DEF_CODE EKTANIM, ");
			sqlStr.append("sum(BAL.BALANCE) BALANCE, ");
			sqlStr.append("substr(SAD.ADD_DEF_CODE,3,1) INTIFA, ");
			sqlStr.append("substr(SAD.ADD_DEF_CODE,5,length(SAD.ADD_DEF_CODE)) REFERANS, ");
			sqlStr.append("ACMBRS.MBR_ACC_NO BAL_MBR_ACC_NO, ");
			sqlStr.append("ACMBRS.TITLE INVTITLE, ");
			sqlStr.append("MBR.MBR_ID BAL_MBR_ID, ");
			sqlStr.append("ISMIC.OBJID ISIN_MIC_OID, ");
			sqlStr.append("SAD.OBJID ADD_DEF_CODE_OID, ");
			sqlStr.append("SUB_ACC.SUB_ACC_CODE SUB_ACC_CODE ");
			sqlStr.append("from ");
			sqlStr.append("ACCS_IN_MBRS ACMBRS, ");
			sqlStr.append("BALANCES BAL, ");
			sqlStr.append("SUB_ACCOUNTS SUB_ACC, ");
			sqlStr.append("SEC_ADDITIONAL_DEFS SAD, ");
			sqlStr.append("ISINS_MICS ISMIC, ");
			sqlStr.append("MEMBERS MBR, ");
			sqlStr.append("MICS MIC, ");
			sqlStr.append("ISINS ISIN ");
			sqlStr.append("where ");
			sqlStr.append("ACMBRS.RECORD_STATUS='A' and ");
			sqlStr.append("SUB_ACC.RECORD_STATUS='A' and ");
			sqlStr.append("SAD.RECORD_STATUS = 'A' and ");
			sqlStr.append("ISMIC.RECORD_STATUS = 'A' and ");
			sqlStr.append("MBR.RECORD_STATUS='A' and ");
			sqlStr.append("ISMIC.MIC_OID=MIC.OBJID and ");
			sqlStr.append("MIC.RECORD_STATUS = 'A' and ");
			sqlStr.append("ISMIC.ISIN_OID=ISIN.OBJID and ");
			sqlStr.append("ISIN.RECORD_STATUS = 'A' and ");
			sqlStr.append("BAL.IS_LAST='E' and ");
			sqlStr.append("ACMBRS.CSD_ACC_ID_OID=BAL.CSD_ACC_ID_OID and ");
			sqlStr.append("BAL.ADD_DEF_CODE_OID=SAD.OBJID and ");
			sqlStr.append("BAL.ISIN_MIC_OID=ISMIC.OBJID and ");
			sqlStr.append("ACMBRS.MBR_ID_OID=MBR.OBJID and ");
			sqlStr.append("sub_acc.sub_acc_code <> 'RHNA' and ");
			sqlStr.append("SAD.OBJID IN (" + sqlStr1 + ") ");
			sqlStr.append("AND BAL.SUB_ACC_CODE_OID=SUB_ACC.OBJID ");
			sqlStr.append(
					"group by  MIC.MIC , ISIN.ISIN , SAD.ADD_DEF_CODE,substr(SAD.ADD_DEF_CODE,1),ISMIC.OBJID,SAD.OBJID,substr(SAD.ADD_DEF_CODE,5,length(SAD.ADD_DEF_CODE)),ACMBRS.MBR_ACC_NO,MBR.MBR_ID,ACMBRS.TITLE,SUB_ACC.SUB_ACC_CODE ");
			sqlStr.append("order by  MIC.MIC , ISIN.ISIN ) BAL, ");
			sqlStr.append("MEMBERS OWMBRS, ");
			sqlStr.append("MEMBERS USUFMBRS, ");
			sqlStr.append("ACCS_IN_MBRS OWACC, ");
			sqlStr.append("ACCS_IN_MBRS USUFACC ");
			sqlStr.append("WHERE USUF.RECORD_STATUS='A' ");
			sqlStr.append("AND OWMBRS.RECORD_STATUS='A' ");
			sqlStr.append("AND USUFMBRS.RECORD_STATUS='A' ");
			sqlStr.append("AND OWACC.RECORD_STATUS='A' ");
			sqlStr.append("AND USUFACC.RECORD_STATUS='A' ");
			sqlStr.append("AND BALANCE > 0 ");
			sqlStr.append("AND BAL.REFERANS=USUF.USUFRUCT_REF_NO ");
			sqlStr.append("AND USUF.OWNER_ACC_NO_OID=OWACC.CSD_ACC_ID_OID ");
			sqlStr.append("AND USUF.USUFRUCTARY_ACC_ID_OID=USUFACC.CSD_ACC_ID_OID ");
			sqlStr.append("AND OWACC.MBR_ID_OID=OWMBRS.OBJID ");
			sqlStr.append("AND USUFACC.MBR_ID_OID=USUFMBRS.OBJID ");

			if (!MMBR_ID.equals("")) {
				sqlStr.append("AND BAL.BAL_MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", MMBR_ID);
				index++;
			}
			if (!MMBR_ACC_NO.equals("")) {
				sqlStr.append("AND BAL.BAL_MBR_ACC_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", MMBR_ACC_NO);
				index++;
			}
			if (!IMBR_ID.equals("")) {
				sqlStr.append("AND USUFMBRS.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", IMBR_ID);
				index++;
			}
			if (!IMBR_ACC_NO.equals("")) {
				sqlStr.append("AND USUFACC.MBR_ACC_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", IMBR_ACC_NO);
				index++;
			}
			if (!MIC.equals("")) {
				sqlStr.append("AND BAL.MIC = ? ");
				sqlSp.put("PARAMS", index, "-1", MIC);
				index++;

			}
			if (!ISIN.equals("")) {
				sqlStr.append("AND BAL.ISIN = ? ");
				sqlSp.put("PARAMS", index, "-1", ISIN);
				index++;
			}
			if (!KAPSAM.equals("")) {
				sqlStr.append("AND BAL.INTIFA = ? ");
				sqlSp.put("PARAMS", index, "-1", KAPSAM);
				index++;
			}
			if (!HACIZ.equals("") && HACIZ.equals("Y")) {
				sqlStr.append("AND BAL.SUB_ACC_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", KSPConstants.HACZ);
				index++;
			}
			if (!HACIZ.equals("") && HACIZ.equals("N")) {
				sqlStr.append("AND BAL.SUB_ACC_CODE <> ? ");
				sqlSp.put("PARAMS", index, "-1", KSPConstants.HACZ);
				index++;
			}
			if (!TMBR_ID.equals("")) {
				sqlStr.append("AND OWMBRS.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", TMBR_ID);
				index++;
			}
			if (!TMBR_ACC_NO.equals("")) {
				sqlStr.append("AND OWACC.MBR_ACC_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", TMBR_ACC_NO);
				index++;
			}

			if (!TESIS_TARIH.equals("")) {
				sqlStr.append("AND TO_CHAR(USUF.CREATION_DATE,'YYYYMMDD') = ? ");
				sqlSp.put("PARAMS", index, "-1", TESIS_TARIH);
				index++;
			}

			sqlStr.append(" ORDER BY MIC, ISIN, EKTANIM, MALIK_KURUM_KODU, MALIK_HESAP ");

			sqlSp.put("SQL_STR", sqlStr.toString());

			return sqlSp;
		}
		else {
			StringBuilder sqlStr = new StringBuilder(" /* RP089 Intifa Raporu RHNA */ ");
			sqlStr.append("SELECT DISTINCT ");
			sqlStr.append("OWMBRS.MBR_ID INTIFA_TESIS_KURUM_KODU, ");
			sqlStr.append("OWACC.MBR_ACC_NO INTIFA_TESIS_HESAP, ");
			sqlStr.append("USUFMBRS.MBR_ID INTIFA_KURUM_KODU, ");
			sqlStr.append("USUFACC.MBR_ACC_NO INTIFA_HESAP, ");
			sqlStr.append("MIC MIC, ");
			sqlStr.append("ISIN ISIN, ");
			sqlStr.append("EKTANIM EK_TANIM, ");
			sqlStr.append("DECODE(INTIFA,'H','HEPSİ','O','OY HAKKI','T','TEMETTÜ HAKKI') KAPSAM, ");
			sqlStr.append("BAL_MBR_ACC_NO MALIK_HESAP, ");
			sqlStr.append("BAL_MBR_ID MALIK_KURUM_KODU, ");
			sqlStr.append("' ' MALIK_ALT_HESAP, ");
			sqlStr.append("BALANCE BALANCE, ");
			sqlStr.append("DECODE(SUB_ACC_CODE,'HACZ','EVET','HAYIR') HACIZ, ");
			sqlStr.append("TO_CHAR(USUF.MATURITY_DATE,'DD/MM/YYYY') VADE, ");
			sqlStr.append("TO_CHAR(USUF.CREATION_DATE,'DD/MM/YYYY') TESIS_EDILEN_TARIH, ");
			sqlStr.append("BAL.INVTITLE MALIK_KURUM_TITLE, ");
			sqlStr.append("OWACC.TITLE TESIS_KURUM_TITLE, ");
			sqlStr.append("USUFACC.TITLE INTIFA_KURUM_TITLE, ");
			sqlStr.append("BAL.RCV_MBR_ID SAKLAMACI_KURUM, ");
			sqlStr.append("BAL.RCV_MBR_ACC_NO SAKLAMACI_HESAP, ");
			sqlStr.append("BAL.RCV_SUB_ACC_NO SAKLAMACI_ALT_HESAP ");
			sqlStr.append("from USUFRUCTS USUF, ");
			sqlStr.append("( select ");
			sqlStr.append("MIC.MIC MIC, ");
			sqlStr.append("ISIN.ISIN ISIN, ");
			sqlStr.append("SAD.ADD_DEF_CODE EKTANIM, ");
			sqlStr.append("SUM (PL_BALANCE.PL_BALANCE) BALANCE, ");
			sqlStr.append("substr(SAD.ADD_DEF_CODE,3,1) INTIFA, ");
			sqlStr.append("substr(SAD.ADD_DEF_CODE,5,length(SAD.ADD_DEF_CODE)) REFERANS, ");
			sqlStr.append("ACMBRS.MBR_ACC_NO BAL_MBR_ACC_NO, "); // malik hesap
																	// RT deki
																	// gönderen
																	// hesap
			sqlStr.append("ACMBRS.TITLE INVTITLE, ");
			sqlStr.append("MBR.MBR_ID BAL_MBR_ID, "); // malik uye RT deki
														// gönderen üye
			sqlStr.append("ISMIC.OBJID ISIN_MIC_OID, ");
			sqlStr.append("SAD.OBJID ADD_DEF_CODE_OID, ");
			sqlStr.append("SUB_ACC.SUB_ACC_CODE SUB_ACC_CODE, "); // malik alt
																	// hesap
			sqlStr.append("sub_acc_csd.sub_acc_code csd_sub_acc_code, "); // saklayan
																			// alt
																			// hesap
			sqlStr.append("RCV_MBR.MBR_ID RCV_MBR_ID, RCV_AIM.MBR_ACC_NO RCV_MBR_ACC_NO, ");
			sqlStr.append("RCV_SUB_ACC.SUB_ACC_CODE	RCV_SUB_ACC_NO ");
			sqlStr.append("from ");
			sqlStr.append("ACCS_IN_MBRS ACMBRS, ");
			sqlStr.append("ACCS_IN_MBRS RCV_AIM, ");
			sqlStr.append("PL_BALANCE PL_BALANCE, ");
			sqlStr.append("PL_LIST PL_LIST, ");
			sqlStr.append("SUB_ACCOUNTS SUB_ACC, ");
			sqlStr.append("SUB_ACCOUNTS RCV_SUB_ACC, ");
			sqlStr.append("SEC_ADDITIONAL_DEFS SAD, ");
			sqlStr.append("ISINS_MICS ISMIC, ");
			sqlStr.append("MEMBERS MBR, ");
			sqlStr.append("MEMBERS RCV_MBR, ");
			sqlStr.append("MICS MIC, ");
			sqlStr.append("sub_accounts sub_acc_csd, "); // saklayan alt hesap
			sqlStr.append("ISINS ISIN ");
			sqlStr.append("where ");
			sqlStr.append("PL_BALANCE.RECORD_STATUS='A' and ");
			sqlStr.append("PL_LIST.RECORD_STATUS='A' and ");
			sqlStr.append("ACMBRS.RECORD_STATUS='A' and ");
			sqlStr.append("SUB_ACC.RECORD_STATUS='A' and ");
			sqlStr.append("SAD.RECORD_STATUS = 'A' and ");
			sqlStr.append("ISMIC.RECORD_STATUS = 'A' and ");
			sqlStr.append("MBR.RECORD_STATUS='A' and ");
			sqlStr.append("ISMIC.MIC_OID=MIC.OBJID and ");
			sqlStr.append("MIC.RECORD_STATUS = 'A' and ");
			sqlStr.append("ISMIC.ISIN_OID=ISIN.OBJID and ");
			sqlStr.append("ISIN.RECORD_STATUS = 'A' and ");
			sqlStr.append("ACMBRS.CSD_ACC_ID_OID=pl_list.sdr_acc_id_oid and ");
			sqlStr.append("pl_list.objid = pl_balance.pl_oid and ");
			sqlStr.append("pl_balance.add_def_code_oid = sad.objid and ");
			sqlStr.append("pl_balance.isin_mic_oid = ismic.objid and ");
			sqlStr.append("sub_acc_csd.objid = pl_list.rcv_subacc_no_oid and ");
			sqlStr.append("ACMBRS.MBR_ID_OID=MBR.OBJID and ");

			sqlStr.append("PL_LIST.RCV_MBR_ID_OID = RCV_MBR.OBJID and ");
			sqlStr.append("RCV_MBR.RECORD_STATUS = 'A' and ");
			sqlStr.append("RCV_AIM.RECORD_STATUS = 'A' and ");
			sqlStr.append("RCV_MBR.OBJID = RCV_AIM.MBR_ID_OID and ");
			sqlStr.append("PL_LIST.RCV_ACC_ID_OID = RCV_AIM.CSD_ACC_ID_OID and ");
			sqlStr.append("pl_list.RCV_SUBACC_NO_OID = rcv_sub_acc.OBJID and ");
			sqlStr.append("SAD.OBJID IN (" + sqlStr1 + ") ");
			sqlStr.append("AND pl_list.sdr_subacc_no_oid = sub_acc.objid ");
			sqlStr.append("group by  MIC.MIC , ISIN.ISIN , SAD.ADD_DEF_CODE, ");
			sqlStr.append("substr(SAD.ADD_DEF_CODE,1),ISMIC.OBJID,SAD.OBJID, ");
			sqlStr.append("substr(SAD.ADD_DEF_CODE,5,length(SAD.ADD_DEF_CODE)), ");
			sqlStr.append("ACMBRS.MBR_ACC_NO,MBR.MBR_ID,ACMBRS.TITLE,SUB_ACC.SUB_ACC_CODE, ");
			sqlStr.append("sub_acc_csd.sub_acc_code, ");
			sqlStr.append("RCV_MBR.MBR_ID, RCV_AIM.MBR_ACC_NO, ");
			sqlStr.append("RCV_SUB_ACC.SUB_ACC_CODE ");
			sqlStr.append("order by  MIC.MIC , ISIN.ISIN ) BAL, ");
			sqlStr.append("MEMBERS OWMBRS, ");
			sqlStr.append("MEMBERS USUFMBRS, ");
			sqlStr.append("ACCS_IN_MBRS OWACC, ");
			sqlStr.append("ACCS_IN_MBRS USUFACC ");
			sqlStr.append("WHERE USUF.RECORD_STATUS='A' ");
			sqlStr.append("AND OWMBRS.RECORD_STATUS='A' ");
			sqlStr.append("AND USUFMBRS.RECORD_STATUS='A' ");
			sqlStr.append("AND OWACC.RECORD_STATUS='A' ");
			sqlStr.append("AND USUFACC.RECORD_STATUS='A' ");
			sqlStr.append("AND BALANCE > 0 ");
			sqlStr.append("AND BAL.REFERANS=USUF.USUFRUCT_REF_NO ");
			sqlStr.append("AND USUF.OWNER_ACC_NO_OID=OWACC.CSD_ACC_ID_OID ");
			sqlStr.append("AND USUF.USUFRUCTARY_ACC_ID_OID=USUFACC.CSD_ACC_ID_OID ");
			sqlStr.append("AND OWACC.MBR_ID_OID=OWMBRS.OBJID ");
			sqlStr.append("AND USUFACC.MBR_ID_OID=USUFMBRS.OBJID ");
			sqlStr.append("AND bal.csd_sub_acc_code = 'RHNA' ");// RT saklamacy
																// alt hesaby
																// RHNA olan
			if (!MMBR_ID.equals("")) {
				sqlStr.append("AND BAL.BAL_MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", MMBR_ID);
				index++;
			}
			if (!MMBR_ACC_NO.equals("")) {
				sqlStr.append("AND BAL.BAL_MBR_ACC_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", MMBR_ACC_NO);
				index++;
			}
			if (!IMBR_ID.equals("")) {
				sqlStr.append("AND USUFMBRS.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", IMBR_ID);
				index++;
			}
			if (!IMBR_ACC_NO.equals("")) {
				sqlStr.append("AND USUFACC.MBR_ACC_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", IMBR_ACC_NO);
				index++;
			}
			if (!MIC.equals("")) {
				sqlStr.append("AND BAL.MIC = ? ");
				sqlSp.put("PARAMS", index, "-1", MIC);
				index++;

			}
			if (!ISIN.equals("")) {
				sqlStr.append("AND BAL.ISIN = ? ");
				sqlSp.put("PARAMS", index, "-1", ISIN);
				index++;
			}
			if (!KAPSAM.equals("")) {
				sqlStr.append("AND BAL.INTIFA = ? ");
				sqlSp.put("PARAMS", index, "-1", KAPSAM);
				index++;
			}
			if (!HACIZ.equals("") && HACIZ.equals("Y")) {
				sqlStr.append("AND BAL.SUB_ACC_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", KSPConstants.HACZ);
				index++;
			}
			if (!HACIZ.equals("") && HACIZ.equals("N")) {
				sqlStr.append("AND BAL.SUB_ACC_CODE <> ? ");
				sqlSp.put("PARAMS", index, "-1", KSPConstants.HACZ);
				index++;
			}
			if (!TMBR_ID.equals("")) {
				sqlStr.append("AND OWMBRS.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", TMBR_ID);
				index++;
			}
			if (!TMBR_ACC_NO.equals("")) {
				sqlStr.append("AND OWACC.MBR_ACC_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", TMBR_ACC_NO);
				index++;
			}

			if (!TESIS_TARIH.equals("")) {
				sqlStr.append("AND TO_CHAR(USUF.CREATION_DATE,'YYYYMMDD') = ? ");
				sqlSp.put("PARAMS", index, "-1", TESIS_TARIH);
				index++;
			}

			sqlStr.append(" ORDER BY MIC, ISIN, EKTANIM, MALIK_KURUM_KODU, MALIK_HESAP ");

			sqlSp.put("SQL_STR", sqlStr.toString());

			return sqlSp;
		}
	}
}
