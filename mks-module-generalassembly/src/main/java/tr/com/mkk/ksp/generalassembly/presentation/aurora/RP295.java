package tr.com.mkk.ksp.generalassembly.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.generalassembly.internal.GKConstants;

public class RP295 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP sqlSp = new SP();
		int index = 0;

		StringBuilder strSql = new StringBuilder();
		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(GKConstants.FROM_SCREEN))
			strSql.append("SELECT * FROM (");

		strSql.append("SELECT gi.gk_refno referans, mbr.mbr_id ihracci_kurum_kodu, ");
		strSql.append("i.isin isin, i.isin_desc isin_aciklama, ");
		strSql.append("MAP.key_value degisen_alan, gkl.old_value eski_deger, ");
		strSql.append("gkl.new_value yeni_deger, ");
		strSql.append("DECODE (gkl.new_value, 'İptal', 'İptal', 'Güncelleme') durum ,to_char(gkl.rec_date,'dd/MM/yyyy hh24:mi') guncelleme_tarihi ");
		strSql.append("FROM gk_info_logs gkl, ");
		strSql.append("gk_infos gi, ");
		strSql.append("gk_info_log_field_mappings MAP, ");
		strSql.append("isins i, ");
		strSql.append("members mbr ");
		strSql.append("WHERE gkl.gk_info_oid = gi.objid ");
		strSql.append("AND gkl.record_status = 'A' ");
		strSql.append("AND gi.record_status = 'A' ");
		strSql.append("AND MAP.record_status = 'A' ");
		strSql.append("AND i.record_status = 'A' ");
		strSql.append("AND mbr.record_status = 'A' ");
		strSql.append("AND gi.issuer_mbr_id_oid = mbr.objid ");
		strSql.append("AND gi.isin_oid = i.objid ");
		strSql.append("AND gkl.updated_field_oid = MAP.objid ");

		String issuerMbrStart = bagIn.existsBagKey("IHRACCI_UYE1") ? bagIn.get("IHRACCI_UYE1").toString() : "";
		String issuerMbrEnd = bagIn.existsBagKey("IHRACCI_UYE2") ? bagIn.get("IHRACCI_UYE2").toString() : "";
		if (!StringUtils.equals("", issuerMbrStart) && !StringUtils.equals("", issuerMbrEnd)) {
			strSql.append("AND MBR.MBR_ID between ? and ? ");
			sqlSp.put("PARAMS", index++, "-1", issuerMbrStart);
			sqlSp.put("PARAMS", index++, "-1", issuerMbrEnd);
		}
		else if (!StringUtils.equals("", issuerMbrStart)) {
			strSql.append("AND MBR.MBR_ID >= ? ");
			sqlSp.put("PARAMS", index++, "-1", issuerMbrStart);
		}
		else if (!StringUtils.equals("", issuerMbrEnd)) {
			strSql.append("AND MBR.MBR_ID <= ? ");
			sqlSp.put("PARAMS", index++, "-1", issuerMbrEnd);
		}

		String isinStart = bagIn.existsBagKey("ISIN1") ? bagIn.get("ISIN1").toString() : "";
		String isinEnd = bagIn.existsBagKey("ISIN2") ? bagIn.get("ISIN2").toString() : "";
		if (!StringUtils.equals("", isinStart) && !StringUtils.equals("", isinEnd)) {
			strSql.append("AND I.ISIN between ?  and ?");
			sqlSp.put("PARAMS", index++, "-1", isinStart);
			sqlSp.put("PARAMS", index++, "-1", isinEnd);
		}
		else if (!StringUtils.equals("", isinStart)) {
			strSql.append("AND I.ISIN >= ? ");
			sqlSp.put("PARAMS", index++, "-1", isinStart);
		}
		else if (!StringUtils.equals("", isinEnd)) {
			strSql.append("AND I.ISIN <= ? ");
			sqlSp.put("PARAMS", index++, "-1", isinEnd);
		}

		String genAssStartDateStart = bagIn.existsBagKey("GENEL_KURUL_TARIHI1") ? bagIn.get("GENEL_KURUL_TARIHI1").toString() : "";
		String genAssStartDateEnd = bagIn.existsBagKey("GENEL_KURUL_TARIHI2") ? bagIn.get("GENEL_KURUL_TARIHI2").toString() : "";
		if (!StringUtils.equals("", genAssStartDateStart) && !StringUtils.equals("", genAssStartDateEnd)) {
			strSql.append("AND GI.GK_START_DATE between TO_DATE( ?, 'YYYYMMDD') and TO_DATE( ?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index++, "-1", genAssStartDateStart);
			sqlSp.put("PARAMS", index++, "-1", genAssStartDateEnd);
		}
		else if (!StringUtils.equals("", genAssStartDateStart)) {
			strSql.append("AND GI.GK_START_DATE >= TO_DATE( ?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index++, "-1", genAssStartDateStart);
		}
		else if (!StringUtils.equals("", genAssStartDateEnd)) {
			strSql.append("AND GI.GK_START_DATE <= TO_DATE( ?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index++, "-1", genAssStartDateEnd);
		}

		String processType = bagIn.get("ISLEM_TURU").toString();
		if (bagIn.existsBagKey("ISLEM_TURU") && StringUtils.equals(GKConstants.PROCESS_TYPE_UPDATE, processType)) {
			strSql.append("AND gkl.new_value <> ? ");
			sqlSp.put("PARAMS", index++, "-1", GKConstants.PROCESS_TYPE_CANCEL);
		}
		if (bagIn.existsBagKey("ISLEM_TURU") && StringUtils.equals(GKConstants.PROCESS_TYPE_CANCEL, processType)) {
			strSql.append("AND gkl.new_value = ? ");
			sqlSp.put("PARAMS", index++, "-1", processType);
		}

		strSql.append("ORDER BY ihracci_kurum_kodu,isin, referans ");

		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(GKConstants.FROM_SCREEN))
			strSql.append(" ) ");

		sqlSp.put("SQL_STR", strSql.toString());
		return sqlSp;
	}
}