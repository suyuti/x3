package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;

public class RP317 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlHint1 = CacheUtil.getGeneralParamByKeyCode("SECURITIES_RP317_HINT_1", "").getKeyValue();
		String sqlHint2 = CacheUtil.getGeneralParamByKeyCode("SECURITIES_RP317_HINT_2", "").getKeyValue();
		String sqlHint3 = CacheUtil.getGeneralParamByKeyCode("SECURITIES_RP317_HINT_OUTER", "").getKeyValue();

		SP spOut = new SP();

		String reportName = bagIn.get("REPORT_NAME").toString();
		SP info = this.getUserAndMemberInfoForRP317(reportName);

		StringBuilder str = new StringBuilder();

		str.append(" /* RP317 Varant Bakiye Dagilim Raporu */ ");
		str.append("SELECT   " + sqlHint3 + " V1.IHRACCI_UYE_KODU, V1.TARIH, V1.ISIN, V2.MBR_ID IHRACCI_SAKLAMA_HESABI_UYE, ");
		str.append("         V2.MBR_ACC_NO IHRACCI_SAKLAMA_HESAP_NUMARASI, ");
		str.append("         NVL (V1.IHRACCI_SAKLAMA_HESABI_BAKIYE, 0) IHRACCI_SAKLAMA_HESABI_BAKIYE, ");
		str.append("         NVL (V1.IHRAC_HESABI_BAKIYE, 0) IHRAC_HESABI_BAKIYE, ");
		str.append("         NVL (V1.HALKA_ARZ_SINIFLI_HESAP_BAKIYE, 0) HALKA_ARZ_SINIFLI_HESAP_BAKIYE, ");
		str.append("         NVL (V1.DIGER_BAKIYE, 0) DIGER_BAKIYE, NVL (V1.TOPLAM_BAKIYE, 0) TOPLAM_BAKIYE ");
		str.append("  FROM   (  SELECT  " + sqlHint1 + " isin_info.MBR_ID_OID, isin_info.MBR_ID IHRACCI_UYE_KODU, ");
		str.append("                     TO_CHAR (TO_DATE (?, 'yyyymmdd'), 'dd/mm/yyyy') TARIH, isin_info.ISIN ISIN, ");
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TARIH1").toString());
		str.append("                     SUM (CASE WHEN ACLS.ACC_CLASS = '33' THEN BLN.BALANCE END) ");
		str.append("                        IHRACCI_SAKLAMA_HESABI_BAKIYE, ");
		str.append("                     SUM (CASE WHEN ACLS.ACC_CLASS = '5' THEN BLN.BALANCE END) ");
		str.append("                        HALKA_ARZ_SINIFLI_HESAP_BAKIYE, ");
		str.append("                     SUM (CASE WHEN ACLS.ACC_CLASS = '17' THEN BLN.BALANCE END) IHRAC_HESABI_BAKIYE, ");
		str.append("                     SUM (CASE WHEN ACLS.ACC_CLASS NOT IN ('17', '5', '33') THEN BLN.BALANCE END) ");
		str.append("                        DIGER_BAKIYE, SUM (BLN.BALANCE) TOPLAM_BAKIYE ");
		str.append("              FROM   (SELECT   im.objid AS im_oid, ISN.OBJID, ISN.ISIN, ISN.MBR_ID_OID, MBR.MBR_ID ");
		str.append("                        FROM   ISINS ISN, SEC_TYPES ST, SEC_CLASSES SC, ");
		str.append("                               ISINS_MICS im, MEMBERS MBR ");
		str.append("                       WHERE       IM.ISIN_OID = ISN.OBJID ");
		str.append("                               AND ISN.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
		str.append("                               AND MBR.OBJID = ISN.MBR_ID_OID ");
		if (!info.get("HAS_PRIVILEGE").toBoolean()) {
			str.append("                    AND ISN.MBR_ID_OID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", info.get("MBR_OID").toString());
		}
		str.append("                               AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
		str.append("                               AND SC.RECORD_STATUS = 'A' ");
		str.append("                               AND MBR.RECORD_STATUS = 'A' ");
		str.append("                               AND ST.RECORD_STATUS = 'A' ");
		str.append("                               AND ISN.RECORD_STATUS = 'A' ");
		str.append("                               AND IM.RECORD_STATUS = 'A' ");
		str.append("                               AND SC.SEC_CLASS_CODE in ('VR','OST','VDK') ");
		if (SPUtil.existsInCSBagAndNotBlank(bagIn, "ISIN1")) {
			str.append("                    AND ISN.ISIN >=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISIN1").toString());
		}
		if (SPUtil.existsInCSBagAndNotBlank(bagIn, "ISIN2")) {
			str.append("                    AND ISN.ISIN <=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISIN2").toString());
		}
		if (SPUtil.existsInCSBagAndNotBlank(bagIn, "UYE")) {
			str.append("                    AND MBR.MBR_ID =? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("UYE").toString());
		}
		str.append("          ) isin_info, BALANCES bln, ");
		str.append("                     ACCOUNTS acc, ACCOUNT_CLASSES acls ");
		str.append("             WHERE       BLN.IS_LAST = 'E' ");
		str.append("                     AND BLN.BALANCE > 0 ");
		str.append("                     AND BLN.CSD_ACC_ID_OID = acc.objid ");
		str.append("                     AND BLN.ISIN_MIC_OID = isin_info.im_oid ");
		str.append("                     AND ACC.ACC_CLASS_OID = acls.objid ");
		str.append("                     AND ACC.RECORD_STATUS = 'A' ");
		str.append("                     AND ACLS.RECORD_STATUS = 'A' ");
		str.append("                     AND BLN.BAL_TARIH <= TO_DATE (?, 'yyyymmdd') ");
		str.append("                     AND BLN.VALID_UNTIL > TO_DATE (?, 'yyyymmdd') ");
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TARIH1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TARIH1").toString());
		str.append("          GROUP BY   isin_info.ISIN, isin_info.MBR_ID, isin_info.MBR_ID_OID) V1, ");
		str.append("         (SELECT   " + sqlHint2 + " AIM001.CUSTD_MBR_ID_OID, ");
		str.append("                   M001.MBR_ID, ");
		str.append("                   AIM001.MBR_ACC_NO ");
		str.append("            FROM   ACCS_IN_MBRS AIM001, ");
		str.append("                   MEMBERS M001, ");
		str.append("                   MEMBERS M002, ");
		str.append("                   ACCOUNTS AC001, ");
		str.append("                   ACCOUNT_CLASSES ACL001 ");
		str.append("           WHERE       M001.OBJID = AIM001.MBR_ID_OID ");
		str.append("                   AND AC001.OBJID = AIM001.CSD_ACC_ID_OID ");
		str.append("                   AND AIM001.CUSTD_MBR_ID_OID = M002.OBJID ");
		if (SPUtil.existsInCSBagAndNotBlank(bagIn, "UYE")) {
			str.append("                    AND M002.MBR_ID=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("UYE").toString());
		}
		str.append("                   AND AC001.ACC_CLASS_OID = ACL001.OBJID ");
		str.append("                   AND ACL001.ACC_CLASS = '33' ");
		str.append("                   AND AIM001.RECORD_STATUS = 'A' ");
		str.append("                   AND M001.RECORD_STATUS = 'A' ");
		str.append("                   AND M002.RECORD_STATUS = 'A' ");
		str.append("                   AND AC001.RECORD_STATUS = 'A' ");
		str.append("                   AND ACL001.RECORD_STATUS = 'A') V2 ");
		str.append(" WHERE   V1.MBR_ID_OID = V2.CUSTD_MBR_ID_OID(+) ");

		str.append("ORDER BY V1.TARIH DESC, V1.IHRACCI_UYE_KODU, V1.ISIN ");

		spOut.put("SQL_STR", str.toString());

		return spOut;
	}

	public SP generateDWSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();

		String reportName = bagIn.get("REPORT_NAME").toString();
		SP info = this.getUserAndMemberInfoForRP317(reportName);

		StringBuilder str = new StringBuilder();
		String isin1 = bagIn.get("ISIN1").toString();
		String isin2 = bagIn.get("ISIN2").toString();
		String uye = bagIn.get("UYE").toString();

		str.append("  /* RP317 Varant Bakiye Dagilim Raporu  VERA */ ");
		str.append("select * from (");
		str.append("SELECT   ");
		str.append(" A.IHRACCI_UYE_KOD IHRACCI_UYE_KODU,  ");
		str.append(" A.TARIH TARIH, ");
		str.append(" A.ISIN ISIN, ");
		str.append(" B.UYE_KOD IHRACCI_SAKLAMA_HESABI_UYE, ");
		str.append(" B.UYE_HESAP_NO IHRACCI_SAKLAMA_HESAP_NUMARASI , ");
		str.append(" NVL(A.IHRACCI_SAKLAMA_BAKIYE, 0) IHRACCI_SAKLAMA_HESABI_BAKIYE , ");
		str.append(" NVL(A.IHRACH_BAKIYE, 0) IHRAC_HESABI_BAKIYE, ");
		str.append(" NVL(A.HALKA_ARZ_BAKIYE, 0) HALKA_ARZ_SINIFLI_HESAP_BAKIYE, ");
		str.append(" NVL(A.DIGER_BAKIYE, 0) DIGER_BAKIYE, ");
		str.append(" NVL(A.TOPLAM_BAKIYE, 0) TOPLAM_BAKIYE ");
		str.append("FROM   (  SELECT   DATE_OID, TO_CHAR (TO_DATE (DATE_OID, 'YYYYMMDD'), 'DD/MM/YYYY') TARIH, ");
		str.append("                        IM.IHR_MBR_ID IHRACCI_UYE_KOD, IM.ISIN ISIN, NULL UYE_KOD, NULL UYE_HESAP_NO, ");
		str.append("                        SUM (CASE WHEN ACC_CLASS_CODE = '33' THEN BALANCE_ACC END) ");
		str.append("                           IHRACCI_SAKLAMA_BAKIYE, ");
		str.append("                        SUM (CASE WHEN ACC_CLASS_CODE = '17' THEN BALANCE_ACC END) IHRACH_BAKIYE, ");
		str.append("                        SUM (CASE WHEN ACC_CLASS_CODE = '5' THEN BALANCE_ACC END) HALKA_ARZ_BAKIYE, ");
		str.append("                        SUM (CASE WHEN ACC_CLASS_CODE NOT IN ('17', '5','33') THEN BALANCE_ACC END) ");
		str.append("                           DIGER_BAKIYE, SUM (BALANCE_ACC) TOPLAM_BAKIYE ");
		str.append("                 FROM   VERA.AGG_ACCOUNTS_MEMBERS_07 A, VERA.ISINS_MICS IM ");
		str.append("                WHERE       IM.ISIN_MIC_OID = A.ISIN_MIC_OID ");
		str.append("                        AND IM.SEC_CLASS_CODE in ('VR','OST','VDK') ");
		if (!info.get("HAS_PRIVILEGE").toBoolean()) {
			str.append("            AND IM.IHR_MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", info.get("MBR_ID").toString());
		}
		if (!"".equals(uye)) {
			str.append("            AND IM.IHR_MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", uye);
		}
		if (!isin1.equals("")) {
			str.append("            AND A.ISIN >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin1);
		}
		if (!isin2.equals("")) {
			str.append("            AND A.ISIN <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin2);
		}
		str.append("            AND A.DATE_OID BETWEEN ? AND ? ");
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TARIH1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TARIH2").toString());
		str.append("             GROUP BY   A.DATE_OID, IM.IHR_MBR_ID, IM.ISIN) A, ");

		str.append("            (SELECT ");
		str.append("                   TO_CHAR (TO_DATE (E.DATE_OID, 'YYYYMMDD'), 'DD/MM/YYYY') TARIH, ");
		str.append("                      M.IHR_MBR_ID IHRACCI_UYE_KOD, ");
		str.append("                      M.ISIN ISIN, B.MBR_ID UYE_KOD, ");
		str.append("                      B.MBR_ACC_NO UYE_HESAP_NO, ");
		str.append("                      NULL, NULL, NULL, NULL, NULL ");
		str.append("                      FROM VERA.ACCOUNTS_UPDATES A, ");
		str.append("                      VERA.ISINS_MICS M, ");
		str.append("                      VERA.ACCOUNTS B, ");
		str.append("    ( SELECT ");
		str.append(
				"     C.DATE_OID, NEW_CUST_MBR_OID, MAX (A.DATE_OID) MAX_DATE_OID, MAX ( TO_DATE ( TO_CHAR (APP_LOG_DATE, 'DD.MM.YYYY') || APP_LOG_TIME, 'DD.MM.YYYYHH24:MI:SS')) APP_LOG_DATE_TIME ");
		str.append("     FROM ");
		str.append("     VERA.ACCOUNTS_UPDATES A, VERA.CALENDER C ");
		str.append("     WHERE ");
		str.append("     C.DATE_OID BETWEEN ? AND ? ");
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TARIH1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TARIH2").toString());
		str.append("     AND NEW_ACC_CLASS_OID IN ");
		str.append("     (SELECT ACC_CLASS_OID ");
		str.append("     FROM VERA.ACCOUNT_CLASSES WHERE ACC_CLASS_CODE = '33' ");
		str.append("     AND RECORD_STATUS = 'A' ) ");
		str.append("     AND NEW_CUST_MBR_OID = ");
		str.append("     (SELECT MBR_OID ");
		str.append("     FROM VERA.MEMBERS ");
		str.append("      WHERE     1 = 1 ");
		if (!"".equals(uye)) {
			str.append("            AND MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", uye);
		}
		if (!"".equals(uye)) {
			str.append("            AND MBR_ID = ? )");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", uye);
		}
		str.append("     AND A.DATE_OID <= C.DATE_OID ");
		str.append("     GROUP BY C.DATE_OID, NEW_CUST_MBR_OID) E ");
		str.append("     WHERE ");
		str.append("     M.SEC_CLASS_CODE in ('VR','OST','VDK') ");
		if (!info.get("HAS_PRIVILEGE").toBoolean()) {
			str.append("            AND M.IHR_MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", info.get("MBR_ID").toString());
		}
		if (!"".equals(uye)) {
			str.append("            AND M.IHR_MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", uye);
		}
		if (!isin1.equals("")) {
			str.append("            AND M.ISIN >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin1);
		}
		if (!isin2.equals("")) {
			str.append("            AND M.ISIN <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin2);
		}
		str.append("      AND A.ACC_OID = B.ACC_OID ");
		str.append("      AND NEW_ACC_CLASS_OID IN (SELECT ACC_CLASS_OID FROM VERA.ACCOUNT_CLASSES WHERE ACC_CLASS_CODE='33' AND RECORD_STATUS='A')  ");
		str.append("      AND A.NEW_CUST_MBR_OID=M.IHR_MBR_OID ");
		str.append("      AND M.IHR_MBR_OID=E.NEW_CUST_MBR_OID ");
		str.append("      AND A.DATE_OID=E.MAX_DATE_OID ");
		str.append("      AND TO_DATE ( TO_CHAR (APP_LOG_DATE, 'DD.MM.YYYY') || APP_LOG_TIME, 'DD.MM.YYYYHH24:MI:SS')=E.APP_LOG_DATE_TIME ) B ");
		str.append("      WHERE     A.TARIH = B.TARIH(+) ");
		str.append("      AND A.IHRACCI_UYE_KOD = B.IHRACCI_UYE_KOD(+) ");
		str.append("      AND A.ISIN = B.ISIN(+) ");
		str.append("      ORDER BY A.DATE_OID DESC, A.IHRACCI_UYE_KOD, A.ISIN) ");
		str.append("      WHERE     1 = 1");

		spOut.put("SQL_STR", str.toString());
		return spOut;
	}

	private SP getUserAndMemberInfoForRP317(String reportName) throws Exception {

		SP rSp = new SP();
		{
			SP tmp = new SP();
			tmp.setServiceName(MksServiceEnum.MKK_COMMON_ASK_REPORT_PRIVALAGE_FOR_MBR_USER_TYPE);
			tmp.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			tmp.put("REPORT_NAME", reportName);
			tmp = ServiceExecuter.executeInNewTx(tmp);

			rSp.put("HAS_PRIVILEGE", tmp.get("HAS_PRIVILEGE"));// boolean
			rSp.put("MBR_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			tmp = new SP();
			tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tmp.put("MEMBER_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			tmp = ServiceExecuter.executeInNewTx(tmp);

			rSp.put("MBR_OID", tmp.get("MBR_OID"));
		}
		return rSp;
	}
}
