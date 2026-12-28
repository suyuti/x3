/*
 * Created on 30.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP106 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws CSException, KSPException {

		String sqlStr = "";
		SP sqlSp = new SP();

		String REPORT_TO_ZIP = "N";
		if (inBag.existsBagKey("REPORT_TO_ZIP")) {
			REPORT_TO_ZIP = inBag.get("REPORT_TO_ZIP").toString();
			if (REPORT_TO_ZIP.equals("")) {
				REPORT_TO_ZIP = "N";
			}
		}

		sqlStr = "/* RP106 YASAKLI / SATIŞ KISITLI YATIRIMCI BAKİYE RAPOR */ " +
				"SELECT " +
				"TO_CHAR(TARIH,'DD/MM/YYYY') TARIH, KURUM_KODU, HESAP, ALT_HESAP, MIC, ISIN, EK_TANIM, ISIN_ACIKLAMA AS ISIN_DESC, " +
				"BAKIYE, SICIL_NO, AD_SOYAD_UNVAN, HESAP_TURU, SPK_KARAR_NO, PL_GONDEREN_KURUM_KODU, PL_GONDEREN_HESAP " +
				"FROM " +
				"( /* eslesmis hesaplar */ " +
				"SELECT " +
				"     MEMBERS.MBR_ID AS KURUM_KODU, " +
				"     EXCHANGE_BANS.CMB_BAN_ADJ_NO AS SPK_KARAR_NO, " +
				"     EXCHANGE_BANS.BAN_START_DATE AS TARIH, " +
				"     EXCHANGE_BANS.MERNIS AS MERNIS, " +
				"     ACCS_IN_MBRS.MBR_ACC_NO AS HESAP, " +
				"     ACCOUNT_CLASSES.ACC_CLASS_DESC AS HESAP_TIPI, " +
				"     INVESTORS.REGISTRY_NO AS SICIL_NO, " +
				"     ACCS_IN_MBRS.TITLE AS AD_SOYAD_UNVAN, " +
				"     ISIN AS ISIN, " +
				"     ISIN_DESC AS ISIN_ACIKLAMA, " +
				"     ADD_DEF_CODE AS EK_TANIM, " +
				"     ADD_DEF_DESC AS EK_TANIM_ACIKLAMA, " +
				"     SUB_ACCOUNTS.SUB_ACC_CODE AS ALT_HESAP, " +
				"     BALANCES.BALANCE AS BAKIYE, " +
				"     DECODE(ACCOUNTS.JOINT_ACC,'I', 'TEKİL','J','MÜŞTEREK') AS HESAP_TURU, " +
				"     MICS.MIC AS MIC, " +
				"	  '' AS PL_GONDEREN_KURUM_KODU, '' AS PL_GONDEREN_HESAP " +
				"FROM " +
				"     BALANCES, ACCOUNT_IDENTITIES, INVESTORS, EXCHANGE_BANS, ISINS_MICS, ISINS, SEC_ADDITIONAL_DEFS, ACCOUNTS, ACCOUNT_CLASSES, ACCS_IN_MBRS, MEMBERS,EXCHANGE_BAN_TYPES , "
				+
				"     SUB_ACCOUNTS,MICS " +
				"WHERE " +
				"     ACCOUNT_IDENTITIES.RECORD_STATUS = 'A' " +
				"AND	  INVESTORS.RECORD_STATUS = 'A' " +
				"AND	  EXCHANGE_BANS.RECORD_STATUS = 'A' " +
				"AND	  EXCHANGE_BANS.BAN_OP_STAT  = 'Y' " +
				"AND	  EXCHANGE_BANS.OP_STAT = 'ON' " +
				"AND	  ISINS_MICS.RECORD_STATUS = 'A' " +
				"AND	  ISINS.RECORD_STATUS = 'A' " +
				"AND	  SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' " +
				"AND	  ACCOUNTS.RECORD_STATUS = 'A' " +
				"AND	  ACCOUNT_CLASSES.RECORD_STATUS = 'A' " +
				"AND	  ACCS_IN_MBRS.RECORD_STATUS = 'A' " +
				"AND	  MEMBERS.RECORD_STATUS = 'A' " +
				"AND	  SUB_ACCOUNTS.RECORD_STATUS = 'A' " +
				"AND	  BALANCES.CSD_ACC_ID_OID = ACCOUNT_IDENTITIES.CSD_ACC_ID_OID " +
				"AND	  ACCOUNT_IDENTITIES.REGISTRY_NO_OID = INVESTORS.OBJID " +
				"AND	  INVESTORS.OBJID(+) = EXCHANGE_BANS.REGISTRY_NO_OID " +
				"AND 	  EXCHANGE_BAN_TYPES.OBJID = EXCHANGE_BANS.BAN_TYPE_OID " +
				"AND 	  EXCHANGE_BANS.BAN_TYPE_OID IN ('1','2','3','4','5','8') " +
				"AND	  IS_LAST = 'E' " +
				"AND      BALANCE >0 " +
				"AND	  ISINS_MICS.OBJID = BALANCES.ISIN_MIC_OID " +
				"AND      ISINS.OBJID = ISINS_MICS.ISIN_OID " +
				"AND      MICS.OBJID = ISINS_MICS.MIC_OID " +
				"AND	  SEC_ADDITIONAL_DEFS.OBJID = BALANCES.ADD_DEF_CODE_OID " +
				"AND	  ACCOUNTS.OBJID = BALANCES.CSD_ACC_ID_OID " +
				"AND	  ACCOUNT_CLASSES.OBJID = ACCOUNTS.ACC_CLASS_OID " +
				"AND	  ACCS_IN_MBRS.CSD_ACC_ID_OID = BALANCES.CSD_ACC_ID_OID " +
				"AND	  MEMBERS.OBJID = ACCS_IN_MBRS.MBR_ID_OID " +
				"AND	  SUB_ACCOUNTS.OBJID = BALANCES.SUB_ACC_CODE_OID " +
				"AND SUB_ACCOUNTS.SUB_ACC_CODE != 'RHNA' " +
				"AND      EXCHANGE_BANS.CREATION_DATE = (" +
				"           SELECT MAX(EB.CREATION_DATE) " +
				"           FROM EXCHANGE_BANS EB " +
				"           WHERE EB.RECORD_STATUS = 'A' " +
				"           AND EB.BAN_OP_STAT = 'Y' " +
				"           AND EB.OP_STAT = 'ON' " +
				"           AND EB.REGISTRY_NO_OID = exchange_bans.REGISTRY_NO_OID) " +
				"UNION ALL " +
				"SELECT       " +
				"MBR_S.MBR_ID AS KURUM_KODU,  EXCHANGE_BANS.CMB_BAN_ADJ_NO AS SPK_KARAR_NO, EXCHANGE_BANS.BAN_START_DATE AS TARIH,  " +
				"EXCHANGE_BANS.MERNIS AS MERNIS,      AIM_S.MBR_ACC_NO AS HESAP,      ACCOUNT_CLASSES.ACC_CLASS_DESC AS HESAP_TIPI,   " +
				"INVESTORS.REGISTRY_NO AS SICIL_NO,      AIM.TITLE AS AD_SOYAD_UNVAN,      ISIN AS ISIN,      ISIN_DESC AS ISIN_ACIKLAMA,   " +
				"ADD_DEF_CODE AS EK_TANIM,      ADD_DEF_DESC AS EK_TANIM_ACIKLAMA,      SUB_ACCOUNTS.SUB_ACC_CODE AS ALT_HESAP,      PB.PL_BALANCE AS BAKIYE,   "
				+
				"DECODE(ACCOUNTS.JOINT_ACC,'I', 'TEKİL','J','MÜŞTEREK') AS HESAP_TURU,      MICS.MIC AS MIC,   " +
				"MBR.MBR_ID AS PL_GONDEREN_KURUM_KODU, AIM.MBR_ACC_NO AS PL_GONDEREN_HESAP " +
				"FROM  PL_BALANCE PB, PL_LIST PL, ACCOUNT_IDENTITIES, INVESTORS,  " +
				"EXCHANGE_BANS, ISINS_MICS, ISINS, SEC_ADDITIONAL_DEFS, ACCOUNTS, ACCOUNT_CLASSES,ACCS_IN_MBRS AIM, MEMBERS MBR,EXCHANGE_BAN_TYPES ,  " +
				"ACCS_IN_MBRS AIM_S, MEMBERS MBR_S,  SUB_ACCOUNTS, MICS  " +
				"WHERE      ACCOUNT_IDENTITIES.RECORD_STATUS = 'A'  " +
				"AND	  INVESTORS.RECORD_STATUS = 'A'  " +
				"AND	  EXCHANGE_BANS.RECORD_STATUS = 'A'  " +
				"AND	  EXCHANGE_BANS.BAN_OP_STAT  = 'Y'  " +
				"AND	  EXCHANGE_BANS.OP_STAT = 'ON' " +
				"AND	  ISINS_MICS.RECORD_STATUS = 'A'  " +
				"AND	  ISINS.RECORD_STATUS = 'A'  " +
				"AND	  SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A'  " +
				"AND	  ACCOUNTS.RECORD_STATUS = 'A'  " +
				"AND	  ACCOUNT_CLASSES.RECORD_STATUS = 'A'  " +
				"AND	  AIM.RECORD_STATUS = 'A'  " +
				"AND	  AIM_S.RECORD_STATUS = 'A'  " +
				"AND	  MBR.RECORD_STATUS = 'A'  " +
				"AND	  MBR_S.RECORD_STATUS = 'A'  " +
				"AND	  SUB_ACCOUNTS.RECORD_STATUS = 'A'  " +
				"AND	  PL.RECORD_STATUS = 'A' " +
				"AND	  PB.RECORD_STATUS = 'A' " +
				"AND	  PL.SDR_ACC_ID_OID = ACCOUNT_IDENTITIES.CSD_ACC_ID_OID  " +
				"AND  	  PB.PL_OID = PL.OBJID " +
				"AND	  ACCOUNT_IDENTITIES.REGISTRY_NO_OID = INVESTORS.OBJID  " +
				"AND	  INVESTORS.OBJID(+) = EXCHANGE_BANS.REGISTRY_NO_OID  " +
				"AND 	  EXCHANGE_BAN_TYPES.OBJID = EXCHANGE_BANS.BAN_TYPE_OID " +
				"AND 	  EXCHANGE_BANS.BAN_TYPE_OID IN ('1','2','3','4','5','8') " +
				"AND      PB.PL_BALANCE >0  " +
				"AND	  ISINS_MICS.OBJID = PB.ISIN_MIC_OID  " +
				"AND      ISINS.OBJID = ISINS_MICS.ISIN_OID  " +
				"AND      MICS.OBJID = ISINS_MICS.MIC_OID  " +
				"AND	  SEC_ADDITIONAL_DEFS.OBJID = PB.ADD_DEF_CODE_OID " +
				"AND	  ACCOUNTS.OBJID = PL.SDR_ACC_ID_OID " +
				"AND	  ACCOUNT_CLASSES.OBJID = ACCOUNTS.ACC_CLASS_OID  " +
				"AND	  AIM.CSD_ACC_ID_OID = PL.SDR_ACC_ID_OID " +
				"AND	  AIM_S.CSD_ACC_ID_OID = PL.RCV_ACC_ID_OID " +
				"AND	  MBR.OBJID = AIM.MBR_ID_OID  " +
				"AND	  MBR_S.OBJID = AIM_S.MBR_ID_OID  " +
				"AND	  SUB_ACCOUNTS.OBJID = PL.RCV_SUBACC_NO_OID " +
				"AND  	  SUB_ACCOUNTS.SUB_ACC_CODE = 'RHNA' " +
				"AND      EXCHANGE_BANS.CREATION_DATE = (SELECT MAX(EB.CREATION_DATE)  FROM EXCHANGE_BANS EB,EXCHANGE_BAN_TYPES ebt      " +
				"WHERE EB.RECORD_STATUS = 'A' AND EB.BAN_OP_STAT = 'Y' AND  EB.OP_STAT = 'ON' AND ebt.OBJID = EB.BAN_TYPE_OID AND EB.BAN_TYPE_OID IN ('1','2','3','4','5','8') " +
				"AND EB.REGISTRY_NO_OID = exchange_bans.REGISTRY_NO_OID)  " +
				"UNION " +
				"/* sicilsiz yasaklar */ " +
				"SELECT " +
				"     '' AS KURUM_KODU, " +
				"     EXCHANGE_BANS.CMB_BAN_ADJ_NO AS SPK_KARAR_NO, " +
				"     EXCHANGE_BANS.BAN_START_DATE AS TARIH, " +
				"     EXCHANGE_BANS.MERNIS AS MERNIS, " +
				"     '' AS HESAP, " +
				"     '' AS HESAP_TIPI, " +
				"     null AS SICIL_NO, " +
				"     EXCHANGE_BANS.FIRST_NAME||' '||EXCHANGE_BANS.LAST_NAME||' '||EXCHANGE_BANS.TITLE AS AD_SOYAD_UNVAN, " +
				"     '' AS ISIN, " +
				"     '' AS ISIN_ACIKLAMA, " +
				"     '' AS EK_TANIM, " +
				"     '' AS EK_TANIM_ACIKLAMA, " +
				"     '' AS ALT_HESAP, " +
				"     0 AS BAKIYE," +
				"     '' AS HESAP_TURU, " +
				"     '' AS MIC, " +
				"	  '' AS PL_GONDEREN_KURUM_KODU, '' AS PL_GONDEREN_HESAP " +
				"FROM " +
				"     EXCHANGE_BANS, " +
				"EXCHANGE_BAN_TYPES " +
				"WHERE " +
				"     EXCHANGE_BANS.RECORD_STATUS = 'A' " +
				"AND      EXCHANGE_BANS.BAN_OP_STAT  = 'Y' " +
				"AND EXCHANGE_BAN_TYPES.OBJID = EXCHANGE_BANS.BAN_TYPE_OID " +
				"AND EXCHANGE_BANS.BAN_TYPE_OID IN ('1','2','3','4','5','8') " +
				"AND	  EXCHANGE_BANS.OP_STAT = 'ON' " +
				"AND      EXCHANGE_BANS.REGISTRY_NO_OID  is null " +
				") A ";

		String sqlParameters[] = new String[] {
				"KURUM_KODU",
				"HESAP_NO",
				"SICIL_NO",
				"ISIN",
				"EK_TANIM",
				"TARIH"
		};

		String sqlCriterias[] = new String[] {
				"KURUM_KODU BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZ') ",
				"HESAP BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZ') ",
				"SICIL_NO BETWEEN NVL(?,0) AND NVL(?, 99999999999) ",
				"ISIN BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZ') ",
				"EK_TANIM BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZ') ",
				"TARIH BETWEEN TO_DATE(NVL(?,'00010101'), 'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') "
		};

		int paramIndex = 0;
		boolean hasWhereCondition = false;
		String whereStr = "";

		for (int index = 0; index < sqlParameters.length; index++) {
			whereStr += sqlCriterias[index] + " AND ";
			hasWhereCondition = true;
			sqlSp.put("PARAMS", paramIndex++, "-1", inBag.get(sqlParameters[index] + "1").toString());
			sqlSp.put("PARAMS", paramIndex++, "-1", inBag.get(sqlParameters[index] + "2").toString());
		}

		if (hasWhereCondition)
			sqlStr += "WHERE " + whereStr.substring(0, whereStr.length() - 5);

		sqlStr += " ORDER BY TO_CHAR(A.TARIH,'YYYYMMDD') ";

		sqlSp.put("SQL_STR", sqlStr);
		return sqlSp;
	}

}
