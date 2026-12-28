/*
 * Created on Feb 12, 2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author meroglu
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP122 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder("");

		sqlStr.append("SELECT DISTINCT ");
		sqlStr.append("USUFMBRS.MBR_ID INTIFA_KURUM_KODU, ");
		sqlStr.append("USUFACC.MBR_ACC_NO INTIFA_HESAP, ");
		sqlStr.append("MIC MIC, ISIN ISIN, ");
		sqlStr.append("EKTANIM_KODU EK_TANIM_KODU, ");
		sqlStr.append("EKTANIM_ACIKLAMA EKTANIM_ACIKLAMA, ");
		sqlStr.append("DECODE(INTIFA,'H','HEPSİ','O','OY HAKKI') KAPSAM, ");
		sqlStr.append("BALANCE, TC_KIMLIK_NO TC_KIMLIK_NO, ORAN ORAN, ");
		sqlStr.append("USUFACC.TITLE INTIFA_KURUM_TITLE ");
		sqlStr.append("FROM USUFRUCTS USUF, ");
		sqlStr.append("( SELECT /* RP122 Oy HakkI TaŞIyan İntifali KIymet Raporu */ " +
				"MIC.MIC MIC, ISIN.ISIN ISIN, " +
				"SAD.ADD_DEF_CODE EKTANIM_KODU, " +
				"SAD.ADD_DEF_DESC EKTANIM_ACIKLAMA, " +
				"SUM(BAL.BALANCE) BALANCE, " +
				"SUBSTR(SAD.ADD_DEF_CODE,3,1) INTIFA, " +
				"SUBSTR(SAD.ADD_DEF_CODE,5,LENGTH(SAD.ADD_DEF_CODE)) REFERANS, " +
				"ACMBRS.MBR_ACC_NO BAL_MBR_ACC_NO, " +
				"ACMBRS.TITLE INVTITLE, " +
				"MBR_BAL.MBR_ID BAL_MBR_ID, " +
				"ISMIC.OBJID ISIN_MIC_OID, " +
				"SAD.OBJID ADD_DEF_CODE_OID, " +
				"INV.MERNIS TC_KIMLIK_NO, " +
				"AID.PARTNER_PCT ORAN " +
				"FROM " +
				"ACCS_IN_MBRS ACMBRS, " +
				"BALANCES BAL, " +
				"SUB_ACCOUNTS SUB_ACC, " +
				"SEC_ADDITIONAL_DEFS SAD, " +
				"ISINS_MICS ISMIC, " +
				"MEMBERS MBR_BAL, " +
				"MEMBERS MBR_ISIN, " +
				"MICS MIC, " +
				"ISINS ISIN, " +
				"INVESTORS INV, " +
				"ACCOUNT_IDENTITIES AID " +
				"WHERE " +
				"ACMBRS.RECORD_STATUS='A' and " +
				"SUB_ACC.RECORD_STATUS='A' and " +
				"SAD.RECORD_STATUS = 'A' and " +
				"ISMIC.RECORD_STATUS = 'A' and " +
				"MBR_BAL.RECORD_STATUS='A' and " +
				"ISMIC.MIC_OID=MIC.OBJID and " +
				"MIC.RECORD_STATUS = 'A' and " +
				"ISMIC.ISIN_OID=ISIN.OBJID and " +
				"ISIN.RECORD_STATUS = 'A' and " +
				"ISIN.MBR_ID_OID = MBR_ISIN.OBJID and " +
				"BAL.IS_LAST='E' and " +
				"ACMBRS.CSD_ACC_ID_OID=BAL.CSD_ACC_ID_OID and " +
				"BAL.ADD_DEF_CODE_OID=SAD.OBJID and " +
				"BAL.ISIN_MIC_OID=ISMIC.OBJID and " +
				"ACMBRS.MBR_ID_OID=MBR_BAL.OBJID and " +
				"length(SAD.ADD_DEF_CODE)>2 and " +
				"( substr(SAD.ADD_DEF_CODE,3,1)='O' or substr(SAD.ADD_DEF_CODE,3,1)='H' ) and " +
				"BAL.SUB_ACC_CODE_OID=SUB_ACC.OBJID " +
				"and AID.CSD_ACC_ID_OID = BAL.CSD_ACC_ID_OID " +
				"and INV.OBJID = AID.REGISTRY_NO_OID ");

		if (bagIn.existsBagKey("MBR_ID") && !bagIn.get("MBR_ID").toString().equals("")) {
			sqlStr.append("AND MBR_ISIN.MBR_ID = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}

		sqlStr.append("group by  MIC.MIC , ISIN.ISIN, " +
				"SAD.ADD_DEF_CODE,SAD.ADD_DEF_DESC,substr(SAD.ADD_DEF_CODE,1), " +
				"ISMIC.OBJID,SAD.OBJID,substr(SAD.ADD_DEF_CODE,5,length(SAD.ADD_DEF_CODE)), " +
				"ACMBRS.MBR_ACC_NO,MBR_BAL.MBR_ID,ACMBRS.TITLE," +
				"INV.MERNIS, AID.PARTNER_PCT ");
		sqlStr.append("order by  MIC.MIC , ISIN.ISIN ) BAL, MEMBERS USUFMBRS, ACCS_IN_MBRS USUFACC ");
		sqlStr.append("WHERE USUF.RECORD_STATUS='A' ");
		sqlStr.append("AND USUFMBRS.RECORD_STATUS='A' ");
		sqlStr.append("AND USUFACC.RECORD_STATUS='A' ");
		sqlStr.append("AND BALANCE > 0 ");
		sqlStr.append("AND BAL.REFERANS=USUF.USUFRUCT_REF_NO ");
		sqlStr.append("AND USUF.USUFRUCTARY_ACC_ID_OID=USUFACC.CSD_ACC_ID_OID ");
		sqlStr.append("AND USUFACC.MBR_ID_OID=USUFMBRS.OBJID ");
		sqlStr.append("AND (BAL.INTIFA ='O' or BAL.INTIFA ='H') ");

		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("AND BAL.ISIN = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}

		sqlStr.append("ORDER BY INTIFA_KURUM_KODU, INTIFA_HESAP,MIC, ISIN, EKTANIM_KODU ");

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}
}
