/*
 * Created on 30.07.2008
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.distress.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author aaytar
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP283 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		// final String FROM_SCREEN = "0";
		StringBuilder sqlStr = new StringBuilder();

		// String reportName = bagIn.get("REPORT_NAME").toString();
		// ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
		String startDate = bagIn.get("TARIH1").toString();
		String endDate = bagIn.get("TARIH2").toString();
		String regNo = bagIn.get("SICIL_NO").toString();
		String tutar1 = bagIn.get("TUTAR1").toString();
		String tutar2 = bagIn.get("TUTAR2").toString();

		String fromTest = "";
		String whereTest = "";
		if (bagIn.get("IS_TEST_USER").toBoolean()) {
			fromTest = " members m, ";
			whereTest += " and m.record_status = 'A' ";
			whereTest += " and m.objid 	= di.usercode_mbr_id_oid ";
			whereTest += " and m.mbr_id 	= '" + bagIn.get("MEMBER_TEST").toString() + "'";
		}

		sqlStr.append("select sicil_no, ad_soyad_unvan,TO_CHAR (haciz_tarihi,'dd/mm/yyyy')haciz_tarihi,haciz_tutari from( ");
		sqlStr.append("SELECT /* RP283 Haciz Tutar Raporu  */ di_objid, sicil_no, ad_soyad_unvan, ");
		sqlStr.append("haciz_tarihi, SUM (haciz_tutari) AS haciz_tutari ");
		sqlStr.append(" FROM (SELECT di.objid AS di_objid, inv.registry_no AS sicil_no, ");
		sqlStr.append("TRIM (inv.first_name || ' ' || inv.last_name || ' ' ");
		sqlStr.append("|| inv.title ");
		sqlStr.append(") ad_soyad_unvan, ");
		sqlStr.append("(trunc(NVL (dt.transaction_date, dt.creation_date ");
		sqlStr.append("))) AS haciz_tarihi, ");
		sqlStr.append("dt.trl_amount AS haciz_tutari ");
		sqlStr.append("FROM dist_transactions dt, ");
		sqlStr.append("dist_infos di, ");
		sqlStr.append("investors inv, ");

		sqlStr.append(fromTest);

		sqlStr.append("dist_lists dl ");
		sqlStr.append("WHERE dt.record_status = 'A' ");
		sqlStr.append("AND di.record_status = 'A' ");
		sqlStr.append("AND inv.record_status = 'A' ");
		sqlStr.append("AND dl.record_status = 'A' ");
		sqlStr.append("AND dt.related_ref_oid = di.objid ");
		sqlStr.append("AND dt.op_stat = 'ON' ");
		sqlStr.append("AND dt.op_type = 'G' ");
		sqlStr.append("AND dt.trans_reason IS NULL ");
		sqlStr.append("AND inv.objid = dl.inv_reg_no_oid ");
		sqlStr.append("AND dt.dist_list_oid = dl.objid ");
		sqlStr.append("AND (di.dist_removal_flag = 'K' OR di.dist_removal_flag IS NULL ");
		sqlStr.append(") ");

		if (!regNo.equals("")) {
			sqlStr.append("AND inv.registry_no = ? ");
			sqlSp.put("PARAMS", index, "-1", regNo);
			index++;
		}

		if ((!("".equals(startDate))) && (!("".equals(endDate)))) {
			sqlStr.append(
					"AND ((TRUNC(dt.transaction_date) BETWEEN TO_DATE(? ,'YYYYMMDD') AND TO_DATE(? ,'YYYYMMDD') AND dt.transaction_date IS NOT NULL)) ");
			sqlSp.put("PARAMS", index++, "-1", startDate);
			sqlSp.put("PARAMS", index++, "-1", endDate);
		}
		if ((!"".equals(startDate)) && ("".equals(endDate))) {
			sqlStr.append("AND ((TRUNC(dt.transaction_date) >= TO_DATE(? ,'YYYYMMDD') AND dt.transaction_date IS NOT NULL)) ");
			sqlSp.put("PARAMS", index++, "-1", startDate);
		}
		if ((!"".equals(endDate)) && ("".equals(startDate))) {
			sqlStr.append("AND ((TRUNC(dt.transaction_date) <= TO_DATE(? ,'YYYYMMDD') AND dt.transaction_date IS NOT NULL)) ");
			sqlSp.put("PARAMS", index++, "-1", endDate);
		}

		sqlStr.append(whereTest);

		sqlStr.append(") ");
		sqlStr.append("GROUP BY di_objid, sicil_no, ad_soyad_unvan, haciz_tarihi ");
		if (!(("".equals(tutar1)) && ("".equals(tutar2)))) {
			sqlStr.append("HAVING SUM (haciz_tutari) BETWEEN ? AND ?  ");
			sqlSp.put("PARAMS", index++, "-1", tutar1);
			sqlSp.put("PARAMS", index++, "-1", tutar2);
		}
		sqlStr.append("ORDER BY haciz_tarihi DESC) ");

		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;
	}
}
