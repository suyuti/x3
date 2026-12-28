
package tr.com.mkk.ksp.trade.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP294 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder();

		String startDate = bagIn.get("TARIH1").toString();
		String endDate = bagIn.get("TARIH2").toString();
		String mbrId = bagIn.get("UYE_KODU").toString();
		String islemTipi = bagIn.get("ISLEM_TIPI").toString();

		sqlStr.append("SELECT DISTINCT TO_CHAR  (inv.settlement_date,'DD/MM/YYYY') AS takas_tarihi,m.MBR_ID uye_kodu , m.TITLE  uye_unvani, ");
		sqlStr.append("decode(inv.settlement_type, 'B', 'Pay Senedi', 'N', 'Pay Senedi', 'R', 'Pay Tercihli Repo') ISLEM_TIPI ");
		sqlStr.append("FROM inv_settlement_dc inv, ");
		sqlStr.append("members m ");
		sqlStr.append("WHERE inv.record_status = 'A' ");
		sqlStr.append("AND m.record_status = 'A' ");
		sqlStr.append("AND m.objid = inv.ii_mbr_id_oid ");
		if (!mbrId.equals("")) {
			sqlStr.append("AND m.MBR_ID = ?");
			sqlSp.put("PARAMS", index++, "-1", mbrId);
		}

		if ((!("".equals(bagIn.get("TARIH1").toString()))) && (!("".equals(bagIn.get("TARIH2").toString())))) {
			sqlStr.append("AND inv.settlement_date between TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index++, "-1", startDate);
			sqlSp.put("PARAMS", index++, "-1", endDate);
		}
		if (StringUtils.isNotBlank(islemTipi)) {
			if (islemTipi.equals("HS"))
				sqlStr.append("AND inv.settlement_type in ('B', 'N') ");
			else if (islemTipi.equals("R"))
				sqlStr.append("AND inv.settlement_type = 'R' ");
		}

		sqlStr.append("MINUS  ");
		sqlStr.append("SELECT DISTINCT TO_CHAR (ms.settlement_date, 'DD/MM/YYYY')takas_tarihi, m.MBR_ID uye_kodu,m.TITLE  uye_unvani, ");
		sqlStr.append("decode (xm.xmarket_code, 'HS', 'Pay Senedi', 'TB', 'Pay Tercihli Repo') ISLEM_TIPI ");
		sqlStr.append("FROM MBR_SETTLEMENT_CONFIRMS ms, MEMBERS m, XMARKETS xm ");
		sqlStr.append("WHERE ms.OP_STAT = 'O'  ");
		sqlStr.append("AND ms.CI_MBR_ID_OID = m.OBJID ");
		sqlStr.append("and ms.xmarket_code_oid = xm.objid ");
		sqlStr.append("and xm.record_status='A' ");
		sqlStr.append("and ms.record_status='A' ");

		if (!mbrId.equals("")) {
			sqlStr.append("AND m.MBR_ID = ?  ");
			sqlSp.put("PARAMS", index++, "-1", mbrId);
		}

		if ((!("".equals(bagIn.get("TARIH1").toString()))) && (!("".equals(bagIn.get("TARIH2").toString())))) {
			sqlStr.append("AND ms.SETTLEMENT_DATE between TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index++, "-1", startDate);
			sqlSp.put("PARAMS", index++, "-1", endDate);
		}
		if (StringUtils.isNotBlank(islemTipi)) {
			if (islemTipi.equals("HS"))
				sqlStr.append("AND xm.xmarket_code = 'HS' ");
			else if (islemTipi.equals("R"))
				sqlStr.append("AND xm.xmarket_code = 'TB' ");
		}

		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;
	}

}
