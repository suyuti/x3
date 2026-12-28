/*
 * Created on 31.Oca.2005
 */
package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author abaser
 */
public class RP099 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws CSException, KSPException {

		SP spOut = new SP();
		int index = 0;

		StringBuilder sqlStrBuffer = new StringBuilder("");
		sqlStrBuffer.append("/* RP099 Bilinmeyen Paylar */ ");
		sqlStrBuffer.append(" SELECT  TO_CHAR (ins.VL_END_DATE, 'DD/MM/YYYY') donusum_tarihi, ");
		sqlStrBuffer.append(" 		  members.mbr_id kurum_kodu, ");
		sqlStrBuffer.append("         aim.mbr_acc_no hesap_no, isins2.isin eski_isin, isins.isin yeni_isin,");
		sqlStrBuffer.append("         add_def2.add_def_code eski_ek_tanim,");
		sqlStrBuffer.append("         add_def.add_def_code yeni_ek_tanim, SUM (ins.amount) adet");
		sqlStrBuffer.append("    FROM ");
		sqlStrBuffer.append("         members members,");
		sqlStrBuffer.append("         isins_mics isin_mics,");
		sqlStrBuffer.append("         isins isins,");
		sqlStrBuffer.append("         sec_additional_defs add_def,");
		sqlStrBuffer.append("         sec_additional_defs add_def2,");
		sqlStrBuffer.append("         isins isins2,");
		sqlStrBuffer.append("         isins_mics isin_mics2,");
		sqlStrBuffer.append("         accs_in_mbrs aim,");
		sqlStrBuffer.append("         instructions ins,");
		sqlStrBuffer.append("         instructions ins2,");
		sqlStrBuffer.append("         inst_codes inst_code,");
		sqlStrBuffer.append("         inst_codes inst_code2");
		sqlStrBuffer.append("   WHERE ");
		sqlStrBuffer.append("     (members.record_status = 'A' OR members.objid IS NULL)");
		sqlStrBuffer.append("     AND isin_mics.record_status = 'A'");
		sqlStrBuffer.append("     AND isins.record_status = 'A'");
		sqlStrBuffer.append("     AND (add_def.record_status = 'A' OR add_def.objid IS NULL)");
		sqlStrBuffer.append("     AND (add_def2.record_status = 'A' OR add_def.objid IS NULL)");
		sqlStrBuffer.append("     AND isins2.record_status = 'A'");
		sqlStrBuffer.append("     AND isin_mics2.record_status = 'A'");
		sqlStrBuffer.append("     AND (aim.record_status = 'A' OR aim.objid IS NULL)");
		sqlStrBuffer.append("     AND ins.record_status = 'A'");
		sqlStrBuffer.append("     AND ins2.record_status = 'A'");
		sqlStrBuffer.append("     AND inst_code.record_status = 'A'");
		sqlStrBuffer.append("     AND inst_code2.record_status = 'A'");
		sqlStrBuffer.append("     AND ins.inst_code_oid = inst_code.objid ");
		sqlStrBuffer.append("     AND ins2.inst_code_oid = inst_code2.objid ");
		sqlStrBuffer.append("     AND inst_code.inst_code = 'MAKBG'");
		sqlStrBuffer.append("     AND inst_code2.inst_code = 'MAKBC'");
		sqlStrBuffer.append("     AND ins.INST_STAT = 'OK'");
		sqlStrBuffer.append("     AND ins2.INST_STAT = 'OK'");
		sqlStrBuffer.append("     AND ins.amount > 0");
		sqlStrBuffer.append("     AND ins2.amount > 0");
		sqlStrBuffer.append("     AND ins.to_mbr_id_oid = aim.mbr_id_oid");
		sqlStrBuffer.append("     AND aim.mbr_id_oid = members.objid");
		sqlStrBuffer.append("     AND ins.isin_mic_oid = isin_mics.objid");
		sqlStrBuffer.append("     AND ins.add_def_code_oid = add_def.objid");
		sqlStrBuffer.append("     AND ins2.add_def_code_oid = add_def2.objid");
		sqlStrBuffer.append("     AND ins2.isin_mic_oid = isin_mics2.objid");
		sqlStrBuffer.append("     AND ins.to_csd_acc_id_oid = aim.csd_acc_id_oid");
		sqlStrBuffer.append("     AND isin_mics.isin_oid = isins.objid");
		sqlStrBuffer.append("     AND isin_mics2.isin_oid = isins2.objid");
		sqlStrBuffer.append("     AND ins.inst_id = ins2.inst_id");

		if (inBag.existsBagKey("KURUM") && !inBag.get("KURUM").toString().equals("")) {
			sqlStrBuffer.append("     AND members.mbr_id=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("KURUM").toString());
		}

		if (inBag.existsBagKey("ESKI_ISIN") && !inBag.get("ESKI_ISIN").toString().equals("")) {
			sqlStrBuffer.append("     AND isins2.isin=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("ESKI_ISIN").toString());

		}
		if (inBag.existsBagKey("YENI_ISIN") && !inBag.get("YENI_ISIN").toString().equals("")) {
			sqlStrBuffer.append("     AND isins.isin=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("YENI_ISIN").toString());
		}

		if (inBag.existsBagKey("ESKI_EK_TANIM") && !inBag.get("ESKI_EK_TANIM").toString().equals("")) {
			sqlStrBuffer.append("     AND add_def2.add_def_code=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("ESKI_EK_TANIM").toString());
		}
		if (inBag.existsBagKey("YENI_EK_TANIM") && !inBag.get("YENI_EK_TANIM").toString().equals("")) {
			sqlStrBuffer.append("     AND add_def.add_def_code=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("YENI_EK_TANIM").toString());
		}

		if (inBag.existsBagKey("HESAP_NO") && !inBag.get("HESAP_NO").toString().equals("")) {
			sqlStrBuffer.append("     AND aim.mbr_acc_no=?");
			spOut.put("PARAMS", index++, "-1", inBag.get("HESAP_NO").toString());

		}

		if (inBag.existsBagKey("TARIH") && !inBag.get("TARIH").toString().equals("")) {
			sqlStrBuffer.append("     AND ins.VL_END_DATE = TO_DATE (?, 'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", inBag.get("TARIH").toString());
		}

		sqlStrBuffer.append(" GROUP BY ins.VL_END_DATE,");
		sqlStrBuffer.append("         members.mbr_id,");
		sqlStrBuffer.append("         aim.mbr_acc_no,");
		sqlStrBuffer.append("         isins2.isin,");
		sqlStrBuffer.append("         isins.isin,");
		sqlStrBuffer.append("         add_def2.add_def_code,");
		sqlStrBuffer.append("         add_def.add_def_code");
		sqlStrBuffer.append(" ORDER BY members.mbr_id,");
		sqlStrBuffer.append("         aim.mbr_acc_no,");
		sqlStrBuffer.append("         isins2.isin,");
		sqlStrBuffer.append("         add_def2.add_def_code,");
		sqlStrBuffer.append("         isins.isin,");
		sqlStrBuffer.append("         add_def.add_def_code");

		spOut.put("SQL_STR", sqlStrBuffer.toString());

		return spOut;
	}

}
