/*
 * Created on 16.Ara.2005
 *
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author osari
 *
 */
public class RP110 extends AbstractReport {

	public SP generateDWSQLString(CSBag bagIn) throws CSException, KSPException {

		String sqlStr = "";
		SP spOut = new SP();
		int index = 0;
		String isin = bagIn.get("ISIN").toString();
		String islemTarihi = bagIn.get("ISLEM_TARIHI").toString();

		sqlStr = " SELECT IM.ISIN ISIN, " +
				" DECODE (A.ACC_CLASS_CODE, " +
				" '3', 'YATIRIM FONU', " +
				" '10', 'YATIRIM ORTAKLIĞI', " +
				" M.MBR_ID) " +
				" KURUM_KODU, " +
				" SUM (A.BALANCE) BAKIYE, " +
				" TO_CHAR (BALANCE_DATE, 'dd/mm/yyyy') TARIH, " +
				" SUBSTR ('0' || SUBSTR (A.BALANCE_TIME + 1, 0, 2) || ':00', -5) SAAT " +
				" FROM VERA.MEMBER_BALANCES_HOURLY_TVS A, VERA.ISINS_MICS IM, VERA.MEMBERS M " +
				" WHERE     A.ISIN_MIC_OID = IM.ISIN_MIC_OID  " +
				" AND A.MBR_OID = M.MBR_OID  " +
				" AND IM.SEC_CLASS_CODE <> 'OST'  " +
				" AND HOUR_OID = (SELECT MAX (HOUR_OID) " +
				" FROM VERA.MEMBER_BALANCES_HOURLY_TVS C  " +
				" WHERE A.DATE_OID = C.DATE_OID) ";
		if (!"".equals(isin)) {
			sqlStr += " AND ISIN = ? ";
			spOut.put("PARAMS", index++, "-1", isin);
		}
		sqlStr += " AND DATE_OID = ? ";
		spOut.put("PARAMS", index++, "-1", islemTarihi);
		sqlStr += "  GROUP BY IM.ISIN, " +
				" DECODE (A.ACC_CLASS_CODE, " +
				" '3', 'YATIRIM FONU', " +
				" '10', 'YATIRIM ORTAKLIĞI', " +
				" M.MBR_ID), " +
				" TO_CHAR (BALANCE_DATE, 'dd/mm/yyyy'), " +
				" SUBSTR ('0' || SUBSTR (A.BALANCE_TIME + 1, 0, 2) || ':00', -5) " +
				" ORDER BY kurum_kodu,isin";
		spOut.put("SQL_STR", sqlStr);
		return spOut;
	}

}
