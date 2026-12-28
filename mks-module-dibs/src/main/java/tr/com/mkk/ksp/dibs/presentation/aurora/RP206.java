/*
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dibs.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP206 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder("");

		String KIYMET_KODU = bagIn.get("ISIN").toString();
		String BAKIYE_TARIHI = bagIn.get("BAKIYE_TARIHI").toString();

		if (BAKIYE_TARIHI.equals(""))
			ExceptionHandler.throwCSException("Bakiye Tarihi Girmelisiniz.");

		sqlStr.append("select	/*RP206 - EMKT DİBS Bakiye Bildirim Raporu*/ ");
		sqlStr.append("to_char(dsl.process_date,'DD/MM/YYYY') bakiye_tarihi, ");
		sqlStr.append("dsl.isin isin, ");
		sqlStr.append("dsl.mkk_nom_amount mkk_bakiye, ");
		sqlStr.append("dsl.tcmb_nom_amount tcmb_bakiye, ");
		sqlStr.append("dsl.banks_nom_amount bankalar_bakiye, ");
		sqlStr.append("dsl.total_nom_amount toplam_bakiye, ");
		sqlStr.append("ec.error_code||'-'||ec.error_desc hata_aciklamasi, ");
		sqlStr.append("decode (dsl.processed,'Y', 'İşlenmiş','N', 'İşlenmemiş','')islenme_durumu ");
		sqlStr.append("from dibs_stock_list dsl, error_codes ec ");
		sqlStr.append("where     dsl.record_status = 'A'  ");
		sqlStr.append("and ec.record_status = 'A' ");
		sqlStr.append("and dsl.error_code_oid = ec.objid ");

		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("AND dsl.isin = ? ");
			sqlSp.put("PARAMS", index, "-1", KIYMET_KODU);
			index++;
		}
		if (bagIn.existsBagKey("BAKIYE_TARIHI") && !bagIn.get("BAKIYE_TARIHI").toString().equals("")) {
			sqlStr.append("AND TRUNC(dsl.process_date) = TO_DATE(?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("BAKIYE_TARIHI").toString());
			index++;
		}

		sqlStr.append("ORDER BY dsl.isin ");
		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;
	}
}
