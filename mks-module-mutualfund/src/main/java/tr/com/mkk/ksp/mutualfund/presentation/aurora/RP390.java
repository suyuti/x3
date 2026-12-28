package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author ecirpan
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP390 extends AbstractReport {

	public SP generateDWSQLString(CSBag bagIn) throws CSException, KSPException {

		SP spOut = new SP();
		String uyeKodu = bagIn.get("UYE_KODU").toString();
		String date1 = bagIn.get("TARIH_1").toString();
		String date2 = bagIn.get("TARIH_2").toString();
		String isin = bagIn.get("ISIN").toString();
		int index = 0;

		StringBuilder strSql = new StringBuilder();
		strSql.append(
				" SELECT to_char(to_date(A.DATE_OID,'YYYYMMDD'),'DD/MM/YYYY') TARIH, M.MBR_ID IHR_MBR_ID, M.MBR_TITLE IHR_MBR_TITLE, IM.ISIN ISIN, IM.ISIN_DESC, ");
		strSql.append(
				" SUM(BAKIYELI_HES_SAY) BAKIYELI_HES_SAY, SUM(BAKIYELI_YAT_SAY) BAKIYELI_YAT_SAY, SUM(SICILSIZ_BAKIYELI_HESAP_SAY) SICILSIZ_BAKIYELI_HESAP_SAY ");
		strSql.append(" FROM VERA.ISINS_MICS IM, VERA.MEMBERS M, ");
		strSql.append(" ( ");
		strSql.append(
				" SELECT A.DATE_OID, A.ISIN_MIC_OID, SUM (A.ACC_COUNT_BAKIYELI) BAKIYELI_HES_SAY, 0 BAKIYELI_YAT_SAY, 0 SICILSIZ_BAKIYELI_HESAP_SAY ");
		strSql.append(" FROM VERA.AGG_ACCOUNTS_MEMBERS_07 A ");
		strSql.append(" WHERE DATE_OID BETWEEN ? AND ? ");
		strSql.append(" AND A.SEC_CLASS_OID = '8a8ae4a407d628040107d815e2e430f0' ");
		strSql.append(" AND A.ACC_CLASS_OID <> '6' ");
		strSql.append(" GROUP BY A.DATE_OID, A.ISIN_MIC_OID ");
		strSql.append(" UNION ALL ");
		strSql.append(
				" SELECT B.DATE_OID, B.ISIN_MIC_OID, 0 BAKIYELI_HES_SAY, SUM (B.INV_COUNT_BAKIYELI) BAKIYELI_YAT_SAY, 0 SICILSIZ_BAKIYELI_HESAP_SAY ");
		strSql.append(" FROM VERA.AGG_INVESTORS_08 B ");
		strSql.append(" WHERE DATE_OID BETWEEN ? AND ? ");
		strSql.append(" AND B.SEC_CLASS_OID = '8a8ae4a407d628040107d815e2e430f0' ");
		strSql.append(" AND B.ADD_DEF_PROPERTY_OID = '7' ");
		strSql.append(" GROUP BY B.DATE_OID, B.ISIN_MIC_OID ");
		strSql.append(" UNION ALL ");
		strSql.append(
				" SELECT C.DATE_OID, C.ISIN_MIC_OID, 0 BAKIYELI_HES_SAY, 0 BAKIYELI_YAT_SAY, SUM (C.ACC_COUNT_BAKIYELI) SICILSIZ_BAKIYELI_HESAP_SAY ");
		strSql.append(" FROM VERA.AGG_ACCOUNTS_MEMBERS_07 C ");
		strSql.append(" WHERE DATE_OID BETWEEN ? AND ? ");
		strSql.append(" AND C.SEC_CLASS_OID = '8a8ae4a407d628040107d815e2e430f0' ");
		strSql.append(" AND C.ACC_CLASS_OID <> '6' ");
		strSql.append(" AND C.ACC_MATCH_CODE <> 'ES' ");
		strSql.append(" GROUP BY C.DATE_OID, C.ISIN_MIC_OID ");
		strSql.append(" ) A ");
		strSql.append(" WHERE A.ISIN_MIC_OID = IM.ISIN_MIC_OID ");
		strSql.append(" AND IM.RECORD_STATUS = 'A' ");
		strSql.append(" AND IM.IHR_MBR_OID = M.MBR_OID ");
		strSql.append(" AND M.RECORD_STATUS = 'A' ");
		if (!StringUtils.isEmpty(uyeKodu))
			strSql.append(" AND IM.IHR_MBR_ID = ? ");
		if (!StringUtils.isEmpty(isin))
			strSql.append(" AND IM.ISIN = ? ");
		strSql.append(" GROUP BY A.DATE_OID, M.MBR_ID, M.MBR_TITLE, IM.ISIN, IM.ISIN_DESC ");

		spOut.put("PARAMS", index++, "-1", date1);
		spOut.put("PARAMS", index++, "-1", date2);
		spOut.put("PARAMS", index++, "-1", date1);
		spOut.put("PARAMS", index++, "-1", date2);
		spOut.put("PARAMS", index++, "-1", date1);
		spOut.put("PARAMS", index++, "-1", date2);
		if (!StringUtils.isEmpty(uyeKodu))
			spOut.put("PARAMS", index++, "-1", uyeKodu);
		if (!StringUtils.isEmpty(isin))
			spOut.put("PARAMS", index++, "-1", isin);

		spOut.put("SQL_STR", strSql.toString());

		return spOut;

	}

}
