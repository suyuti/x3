/*
 * Created on 22.Ağu.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.notification.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author merden
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP299 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		// final String FROM_SCREEN = "0";
		StringBuilder sqlStr = new StringBuilder();

		// String reportName = bagIn.get("REPORT_NAME").toString();
		// ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);

		String uyeKodu = bagIn.get("UYE_KODU").toString().trim();
		String mesajKodu = bagIn.get("MESAJ_KODU").toString();
		String mesajIslevi = bagIn.get("MESAJ_ISLEVI").toString();
		String uyeStatusu = bagIn.get("UYE_STATUSU").toString();
		String mailAdresi = bagIn.get("MAIL_ADRESI").toString();

		/*
		 * SELECT mbr.mbr_id AS uye_kodu, mt.msg_type_desc AS mesaj_kodu,
		 * mf.func_desc AS mesaj_islevi, mbrs.mbr_status_desc AS uye_statusu,
		 * nma.mail_address AS mail_adresi, TO_CHAR (DECODE
		 * (nma.last_change_date, NULL, nma.creation_date, nma.last_change_date
		 * ), 'YYDDMM hh24:mi:ss' ) AS notif_date FROM members mbr,
		 * notif_mbr_mail_addresses nma, msg_types mt, msg_functions mf,
		 * member_statuses mbrs WHERE nma.record_status = 'A' AND
		 * mbr.record_status = 'A' AND mt.record_status = 'A' AND
		 * mf.record_status = 'A' AND mbr.objid = nma.mbr_id_oid AND mt.objid =
		 * nma.msg_type_oid AND mf.objid = nma.msg_function_oid AND mbrs.objid =
		 * mbr.mbr_status_code_oid AND mbr.mbr_id LIKE ? UNION SELECT mbr.mbr_id
		 * AS uye_kodu, mt.msg_type_desc AS mesaj_kodu, '' AS mesaj_islevi,
		 * mbrs.mbr_status_desc AS uye_statusu, nma.mail_address AS mail_adresi,
		 * TO_CHAR (DECODE (nma.last_change_date, NULL, nma.creation_date,
		 * nma.last_change_date ), 'YYDDMM hh24:mi:ss' ) AS notif_date FROM
		 * members mbr, notif_mbr_mail_addresses nma, msg_types mt,
		 * member_statuses mbrs WHERE nma.record_status = 'A' AND
		 * mbr.record_status = 'A' AND mt.record_status = 'A' AND mbr.objid =
		 * nma.mbr_id_oid AND mt.objid = nma.msg_type_oid AND
		 * nma.msg_function_oid IS NULL AND mbrs.objid = mbr.mbr_status_code_oid
		 * AND mbr.mbr_id LIKE ? ORDER BY notif_date DESC
		 */
		sqlStr.append("SELECT ");
		sqlStr.append("mbr.mbr_id AS uye_kodu, ");
		sqlStr.append("mt.msg_type_desc AS mesaj_kodu, ");
		sqlStr.append("mf.func_desc AS mesaj_islevi, ");
		if (uyeKodu.equals("MKK")) {
			sqlStr.append("'' AS uye_statusu, ");
		}
		else {
			sqlStr.append("mbrs.mbr_status_desc AS uye_statusu, ");
		}
		sqlStr.append("nma.mail_address AS mail_adresi, ");
		sqlStr.append("TO_CHAR (DECODE (nma.last_change_date, NULL, nma.creation_date, nma.last_change_date), ");
		sqlStr.append("'YYDDMM hh24:mi:ss') AS NOTIF_DATE ");
		sqlStr.append("FROM members mbr, notif_mbr_mail_addresses nma, msg_types mt, msg_functions mf ");
		if (!uyeKodu.equals("MKK")) {
			sqlStr.append(", member_statuses mbrs ");
		}
		sqlStr.append("WHERE nma.record_status = 'A' ");
		sqlStr.append("AND mbr.record_status = 'A' ");
		sqlStr.append("AND mt.record_status = 'A' ");
		sqlStr.append("AND mf.record_status = 'A' ");
		// sqlStr.append("AND mbrs.record_status = 'A' ");
		sqlStr.append("AND mbr.objid = nma.mbr_id_oid ");
		sqlStr.append("AND mt.objid = nma.msg_type_oid ");
		sqlStr.append("AND mf.objid = nma.msg_function_oid ");
		if (!uyeKodu.equals("MKK")) {
			sqlStr.append("AND mbrs.objid = mbr.mbr_status_code_oid ");
		}
		if (!uyeKodu.equals("")) {
			sqlStr.append("AND mbr.mbr_id LIKE ? ");
			sqlSp.put("PARAMS", index, "-1", uyeKodu);
			index++;
		}
		if (!mesajKodu.equals("")) {
			sqlStr.append("AND mt.msg_type LIKE ? ");
			sqlSp.put("PARAMS", index, "-1", mesajKodu);
			index++;
		}
		if (!mesajIslevi.equals("")) {
			sqlStr.append("AND mf.msg_function LIKE ? ");
			sqlSp.put("PARAMS", index, "-1", mesajIslevi);
			index++;
		}
		if (!uyeStatusu.equals("")) {
			sqlStr.append("AND mbrs.mbr_status_code LIKE ? ");
			sqlSp.put("PARAMS", index, "-1", uyeStatusu);
			index++;
		}
		if (!mailAdresi.equals("")) {
			sqlStr.append("AND nma.mail_address LIKE '%" + mailAdresi + "%' ");
		}

		/* Mesaj işlevi boş durumu için */
		if (mesajIslevi.equals("")) {
			sqlStr.append("UNION ");
			sqlStr.append("SELECT ");
			sqlStr.append("mbr.mbr_id AS uye_kodu, ");
			sqlStr.append("mt.msg_type_desc AS mesaj_kodu, ");
			sqlStr.append("'' AS mesaj_islevi, ");
			if (uyeKodu.equals("MKK")) {
				sqlStr.append("'' AS uye_statusu, ");
			}
			else {
				sqlStr.append("mbrs.mbr_status_desc AS uye_statusu, ");
			}
			sqlStr.append("nma.mail_address AS mail_adresi, ");
			sqlStr.append("TO_CHAR (DECODE (nma.last_change_date, NULL, nma.creation_date, nma.last_change_date), ");
			sqlStr.append("'YYDDMM hh24:mi:ss') AS NOTIF_DATE ");
			sqlStr.append("FROM members mbr, notif_mbr_mail_addresses nma, msg_types mt ");
			if (!uyeKodu.equals("MKK")) {
				sqlStr.append(", member_statuses mbrs ");
			}
			sqlStr.append("WHERE nma.record_status = 'A' ");
			sqlStr.append("AND mbr.record_status = 'A' ");
			sqlStr.append("AND mt.record_status = 'A' ");
			// sqlStr.append("AND mbrs.record_status = 'A' ");
			sqlStr.append("AND mbr.objid = nma.mbr_id_oid ");
			sqlStr.append("AND mt.objid = nma.msg_type_oid ");
			sqlStr.append("AND nma.msg_function_oid is null ");
			if (!uyeKodu.equals("MKK")) {
				sqlStr.append("AND mbrs.objid = mbr.mbr_status_code_oid ");
			}
			if (!uyeKodu.equals("")) {
				sqlStr.append("AND mbr.mbr_id LIKE ? ");
				sqlSp.put("PARAMS", index, "-1", uyeKodu);
				index++;
			}
			if (!mesajKodu.equals("")) {
				sqlStr.append("AND mt.msg_type LIKE ? ");
				sqlSp.put("PARAMS", index, "-1", mesajKodu);
				index++;
			}
			if (!uyeStatusu.equals("")) {
				sqlStr.append("AND mbrs.mbr_status_code LIKE ? ");
				sqlSp.put("PARAMS", index, "-1", uyeStatusu);
				index++;
			}
			if (!mailAdresi.equals("")) {
				sqlStr.append("AND nma.mail_address LIKE '%" + mailAdresi + "%'" +
						" ");
			}
		}
		sqlStr.append(" ORDER BY NOTIF_DATE DESC ");

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;

	}

}
