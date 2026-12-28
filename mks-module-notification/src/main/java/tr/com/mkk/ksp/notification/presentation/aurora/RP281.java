/*
 * Created on 30.07.2008
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.notification.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author aaytar
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP281 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder();

		String startDate = bagIn.get("TARIH1").toString();
		String endDate = bagIn.get("TARIH2").toString();
		String regNo = bagIn.get("SICIL_NO").toString();
		String statu = bagIn.get("STATU").toString();

		sqlStr.append("	SELECT  sicil_no,  rapor_tercihi, ");
		sqlStr.append(" statu, ");
		sqlStr.append(" e_posta_adresi, ");
		sqlStr.append(" to_char(tanimlama_tarihi_saati,'dd/MM/yyyy hh24:mi:ss') tanimlama_tarihi_saati2 ");
		sqlStr.append(" from (");

		sqlStr.append("	SELECT  sicil_no,  rapor_tercihi, ");
		sqlStr.append(" statu, ");
		sqlStr.append("DECODE (a_email, '', b_email, a_email) AS e_posta_adresi, ");
		sqlStr.append("MAX (NVL (last_change_date, creation_date)) tanimlama_tarihi_saati ");
		sqlStr.append("FROM (SELECT inv.registry_no AS sicil_no, ");
		sqlStr.append(" DECODE (inc.last_change_date, ");
		sqlStr.append("NULL, inc.creation_date, ");
		sqlStr.append("inc.last_change_date ");
		sqlStr.append(") AS tanimlama_tarihi_saati, ");
		sqlStr.append("decode(inc.record_status,'A','Aktif','Pasif') AS statu, ");
		sqlStr.append("decode(inc.ecas_type,'C','KOMİSYON','P','PORTFOY','E','EKSTRE','') AS rapor_tercihi, ");
		sqlStr.append("(SELECT NVL (email1, '') ");
		sqlStr.append("FROM addresses ");
		sqlStr.append("WHERE registry_no_oid = inv.objid ");
		sqlStr.append("AND record_status = 'A' and address_class = 'W') AS a_email, ");
		sqlStr.append("(SELECT NVL (email1, '') ");
		sqlStr.append("FROM addresses ");
		sqlStr.append("WHERE registry_no_oid = inv.objid ");
		sqlStr.append("AND record_status = 'A' and address_class = 'I') AS b_email, ");
		sqlStr.append("inc.creation_date, inc.last_change_date ");
		sqlStr.append("FROM INV_NOTIFICATION_CHOICES inc, ");
		sqlStr.append("investors inv ");
		sqlStr.append("WHERE inv.record_status = 'A' ");
		sqlStr.append("AND inc.registry_no_oid = inv.objid ");
		sqlStr.append("AND inc.ecas_type in ('C','P','E') ");

		

		if (!regNo.equals("")) {
			sqlStr.append("AND inv.registry_no = ? ");
			sqlSp.put("PARAMS", index, "-1", regNo);
			index++;
		}

		if (!statu.equals("")) {
			sqlStr.append("AND inc.record_status = ? ");
			sqlSp.put("PARAMS", index, "-1", statu);
			index++;
		}

		if ((!("".equals(startDate))) && (!("".equals(endDate)))) {
			sqlStr.append(
					"AND ((TRUNC(INC.LAST_CHANGE_DATE) BETWEEN TO_DATE(? ,'YYYYMMDD') AND TO_DATE(? ,'YYYYMMDD') AND INC.LAST_CHANGE_DATE IS NOT NULL) OR (TRUNC(INC.CREATION_DATE) BETWEEN TO_DATE( ?,'YYYYMMDD') AND TO_DATE(? ,'YYYYMMDD') AND INC.LAST_CHANGE_DATE IS NULL)) ");
			sqlSp.put("PARAMS", index++, "-1", startDate);
			sqlSp.put("PARAMS", index++, "-1", endDate);
			sqlSp.put("PARAMS", index++, "-1", startDate);
			sqlSp.put("PARAMS", index++, "-1", endDate);
		}
		if ((!"".equals(startDate)) && ("".equals(endDate))) {
			sqlStr.append(
					"AND ((TRUNC(INC.LAST_CHANGE_DATE) >= TO_DATE(? ,'YYYYMMDD') AND INC.LAST_CHANGE_DATE IS NOT NULL) OR (TRUNC(INC.CREATION_DATE) >= TO_DATE( ?,'YYYYMMDD') AND INC.LAST_CHANGE_DATE IS NULL)) ");
			sqlSp.put("PARAMS", index++, "-1", startDate);
			sqlSp.put("PARAMS", index++, "-1", startDate);
		}
		if ((!"".equals(endDate)) && ("".equals(startDate))) {
			sqlStr.append(
					"AND ((TRUNC(INC.LAST_CHANGE_DATE) <= TO_DATE(? ,'YYYYMMDD') AND INC.LAST_CHANGE_DATE IS NOT NULL) OR (TRUNC(INC.CREATION_DATE) <= TO_DATE( ?,'YYYYMMDD') AND INC.LAST_CHANGE_DATE IS NULL)) ");
			sqlSp.put("PARAMS", index++, "-1", endDate);
			sqlSp.put("PARAMS", index++, "-1", endDate);
		}

		sqlStr.append(" ) GROUP BY sicil_no, ");
		sqlStr.append("rapor_tercihi, ");
		sqlStr.append("statu, ");
		sqlStr.append("DECODE (a_email, '', b_email, a_email)) ");

		sqlStr.append("order by tanimlama_tarihi_saati desc ");

		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;
	}
}
