package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import java.util.ArrayList;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;

public class RP352 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		SP spSql = new SP();
		StringBuilder queryBuilder = new StringBuilder();
		int paramIndex = 0;

		String balanceDate = bagIn.get("TARIH").toString();
		boolean isZipReport = "1".equals(bagIn.get("FROM").toString());
		boolean isBalanceDateToday = (balanceDate.equalsIgnoreCase(new MKKDateTime(true).toDateString()));
		boolean isUnionAllAdded = true;
		String sqlHint = CacheUtil.getGeneralParamByKeyCode("RP352_HINT", "").getKeyValue();

		ArrayList<String> balanceTableList = new ArrayList<>();
		balanceTableList.add("balances");
		if (isZipReport) {
			balanceTableList.add("balances_old");
			isUnionAllAdded = false;
		}

		queryBuilder.append("SELECT ? tarih,");
		queryBuilder.append("       uye_kodu, ");
		queryBuilder.append("       sube_kodu, ");
		queryBuilder.append("       isin, ");
		queryBuilder.append("       DECODE(add_def_code, 'KZ', 'Mislen Kapalı', DECODE (SUBSTR (add_def_code, 0, 1), 'A', 'Mislen Açık', 'K', 'Aynen')) islem_tipi, ");
		queryBuilder.append("       sec_class, ");
		queryBuilder.append("       sec_type, ");
		queryBuilder.append("       SUM (balance) miktar ");
		queryBuilder.append(" FROM ( ");

		spSql.put("PARAMS", paramIndex++, "-1", new MKKDateTime(balanceDate).toDateString("/"));

		for (String balanceTable : balanceTableList) {
			queryBuilder.append("( SELECT ");
			queryBuilder.append(sqlHint);
			queryBuilder.append("		  mem.mbr_id uye_kodu,");
			queryBuilder.append("         eb.branch_code sube_kodu,");
			queryBuilder.append("         i.isin isin,");
			queryBuilder.append("         add_def_code,");
			queryBuilder.append("         sc.sec_class_code || ' ' || sc.sec_class_desc sec_class, ");
			queryBuilder.append("         st.sec_type_code || ' ' || st.sec_type_desc sec_type, ");
			queryBuilder.append("         balance");
			queryBuilder.append("    FROM " + balanceTable + " b ,");
			queryBuilder.append("         isins_mics im,");
			queryBuilder.append("         isins i,");
			queryBuilder.append("         sec_additional_defs sad,");
			queryBuilder.append("         ec_isin_detail eid,");
			queryBuilder.append("         sec_types st,");
			queryBuilder.append("         sec_classes sc,");
			queryBuilder.append("         ec_branches eb,");
			queryBuilder.append("         members mem");
			queryBuilder.append("   WHERE b.isin_mic_oid = im.objid");

			if (balanceTable.equals("balances")) {
				if (isBalanceDateToday)
					queryBuilder.append(" AND b.is_last = 'E' ");
				else
					queryBuilder.append(" AND b.is_last in ('E','H') ");
			}
			else {
				queryBuilder.append(" AND b.is_last = 'H' ");
			}

			queryBuilder.append("     AND b.add_def_code_oid = sad.objid");
			queryBuilder.append("     AND b.balance > 0");
			queryBuilder.append("     AND im.isin_oid = i.objid");
			queryBuilder.append("     AND eid.isin_mic_oid = im.objid");
			queryBuilder.append("     AND eb.objid = eid.branch_oid");
			queryBuilder.append("     AND mem.objid = eb.mbr_id_oid");
			queryBuilder.append("     AND i.det_class_code = st.sec_type_code");
			queryBuilder.append("     AND st.sec_class_code_oid = sc.objid");
			queryBuilder.append("     AND eb.record_status = 'A'");
			queryBuilder.append("     AND eid.record_status = 'A'");
			queryBuilder.append("     AND mem.record_status = 'A'");
			queryBuilder.append("     AND im.record_status = 'A'");
			queryBuilder.append("     AND i.record_status = 'A'");
			queryBuilder.append("     AND st.record_status = 'A'");
			queryBuilder.append("     AND sc.record_status = 'A'");
			queryBuilder.append("     AND sad.record_status = 'A'");

			if ((isZipReport && balanceTable.equals("balances_old")) || !isBalanceDateToday) {
				queryBuilder.append("AND B.BAL_TARIH <= TO_DATE(?,'YYYYMMDD') ");
				queryBuilder.append("AND B.VALID_UNTIL > TO_DATE(?,'YYYYMMDD') ");
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH").toString());
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH").toString());
			}

			if (!bagIn.get("ISIN").toString().equals("")) {
				queryBuilder.append("AND i.isin = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ISIN").toString());
			}

			if (!bagIn.get("UYE_KODU").toString().equals("")) {
				queryBuilder.append("AND mem.mbr_id = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("UYE_KODU").toString());
			}

			if (!bagIn.get("SUBE_KODU").toString().equals("")) {
				queryBuilder.append("AND eb.branch_code = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("SUBE_KODU").toString());
			}

			if (!bagIn.get("SEC_CLASS").toString().equals("")) {
				queryBuilder.append("AND sc.sec_class_code = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("SEC_CLASS").toString());
			}

			if (!bagIn.get("SEC_TYPE").toString().equals("")) {
				queryBuilder.append("AND st.sec_type_code = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("SEC_TYPE").toString());
			}

			if (!bagIn.get("ISLEM_TIPI").toString().equals("") && !bagIn.get("ISLEM_TIPI").toString().equals("T")) {
				if (USConstants.MISLEN_KAPALI.equals(bagIn.get("ISLEM_TIPI").toString())) {
					queryBuilder.append("AND sad.add_def_code = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", KSPConstants.EK_TANIM_KAPALI_HAMILINE);
				}
				else {
					queryBuilder.append("AND substr(sad.add_def_code,0,1) = ?  and sad.add_def_code != 'KZ'");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ISLEM_TIPI").toString());
				}
			}

			queryBuilder.append(" ) ");

			if (!isUnionAllAdded) {
				queryBuilder.append(" UNION ALL ");
				isUnionAllAdded = true;
			}
		}

		queryBuilder.append(" ) ");
		queryBuilder.append(" GROUP BY uye_kodu, sube_kodu, isin, add_def_code, sec_class, sec_type");
		queryBuilder.append(" ORDER BY uye_kodu, sube_kodu, isin ");

		spSql.put("SQL_STR", queryBuilder.toString());

		return spSql;
	}
}
