
package tr.com.mkk.ksp.pon.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author merden
 */
public class RP232 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder("");

		sqlStr.append("select /* RP232 Halka Arz Bildirim Raporu*/ ");
		sqlStr.append("TO_CHAR(pn.pub_process_date, 'DD/MM/YYYY') AS TARIH, " +
				"mbr.mbr_id AS UYE, mic.mic AS MIC, isin.isin AS ISIN, " +
				"adddef.add_def_code AS EK_TANIM, " +
				"sc.sec_class_code AS KIYMET_SINIFI, " +
				"st.sec_type_code AS KIYMET_TURU, " +
				"st.sec_type_desc AS KIYMET_TURU_ACIKLAMASI, " +
				"pn.amount AS IHRAC_MIKTARI, " +
				"DECODE (pn.op_type, " +
				"'H', 'Kaydi İhraç ', " +
				"'T', 'Tahsisli Kaydi İhraç', " +
				"'M', 'Birleşme İhraç ', " +
				"'S', 'Bölünme İhraç ', " +
				"'') AS IHRAC_TURU, " +
				"pn.operation_desc AS ACIKLAMA ");
		sqlStr.append("FROM puboff_notifies pn, " +
				"members mbr, " +
				"mics mic, " +
				"isins isin, " +
				"isins_mics isinmic, " +
				"sec_classes sc, " +
				"sec_types st, " +
				"sec_additional_defs adddef ");
		sqlStr.append("WHERE pn.issuer_mbr_id_oid = mbr.objid " +
				"AND pn.isin_mic_oid = isinmic.objid " +
				"AND pn.add_def_code_oid = adddef.objid " +
				"AND pn.OP_CODE in ('KO','ON') " +
				"AND isinmic.isin_oid = isin.objid " +
				"AND isinmic.mic_oid = mic.objid " +
				"AND sc.objid = st.sec_class_code_oid " +
				"AND isin.det_class_code = st.sec_type_code " +
				"AND pn.record_status = 'A' " +
				"AND mbr.record_status = 'A' " +
				"AND isin.record_status = 'A' " +
				"AND mic.record_status = 'A' " +
				"AND isinmic.record_status = 'A' " +
				"AND sc.record_status = 'A' " +
				"AND st.record_status = 'A' " +
				"AND adddef.record_status = 'A' ");

		if (bagIn.existsBagKey("KIYMET_SINIFI") && !bagIn.get("KIYMET_SINIFI").toString().equals("")) {
			sqlStr.append("AND sc.sec_class_code = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_SINIFI").toString());
			index++;
		}

		if (bagIn.existsBagKey("KIYMET_TURU") && !bagIn.get("KIYMET_TURU").toString().equals("")) {
			sqlStr.append("AND st.sec_type_code = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_TURU").toString());
			index++;
		}

		if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
			sqlStr.append("AND mbr.mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("UYE").toString());
			index++;
		}
		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqlStr.append("AND pn.pub_process_date >= TO_DATE ( ?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH1").toString());
			index++;
		}
		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqlStr.append("AND pn.pub_process_date <= TO_DATE ( ?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH2").toString());
			index++;
		}
		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			sqlStr.append("AND mic.mic = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("AND isin.isin = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (bagIn.existsBagKey("EK_TANIM") && !bagIn.get("EK_TANIM").toString().equals("")) {
			sqlStr.append("AND adddef.add_def_code = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("EK_TANIM").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISLEM_TURU") && !bagIn.get("ISLEM_TURU").toString().equals("")) {
			sqlStr.append("AND pn.op_type = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISLEM_TURU").toString());
			index++;
		}

		sqlStr.append("ORDER BY pn.pub_process_date, " +
				"mbr.mbr_id, " +
				"isin.isin, " +
				"adddef.add_def_code, " +
				"pn.amount ");

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}

}
