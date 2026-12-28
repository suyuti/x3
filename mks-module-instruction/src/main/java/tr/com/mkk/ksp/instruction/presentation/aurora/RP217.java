/*
 * Created on 22.Ağu.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author seren
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP217 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;
		String columnName = "";

		sqlStr += "/* RP217 */ " +
				"   SELECT   msg.message_id MESAJ_ID, TO_CHAR(btl.start_date,'DD/MM/YYYY') TARIH, m.mbr_id UYE,    " +
				"            aim.mbr_acc_no HESAP, sub.sub_acc_code ALT_HESAP, mic.mic MIC, i.isin ISIN, sad.add_def_code EK_TANIM,   " +
				"            btl.diff_amt FARK, btl.explanation ACIKLAMA " +
				"       FROM balances_trans_logs btl,   " +
				"            messages msg,  " +
				"            members m, " +
				"            accs_in_mbrs aim,  " +
				"            sub_accounts sub,  " +
				"            mics mic,  " +
				"            isins i,   " +
				"            isins_mics im, " +
				"            sec_additional_defs sad    " +
				"      WHERE btl.record_status = 'A'    " +
				"        AND msg.record_status(+) = 'A'    " +
				"        AND m.record_status(+) = 'A'  " +
				"        AND aim.record_status(+) = 'A'    " +
				"        AND sub.record_status(+) = 'A'    " +
				"        AND mic.record_status(+) = 'A'    " +
				"        AND i.record_status(+) = 'A'  " +
				"        AND sad.record_status(+) = 'A'    " +
				"        AND btl.csd_acc_id_oid = aim.csd_acc_id_oid(+)    " +
				"        AND btl.isin_mic_oid = im.objid(+)    " +
				"        AND btl.mbr_id_oid = m.objid(+)   " +
				"        AND btl.msg_id_oid = msg.objid(+) " +
				"        AND btl.sub_acc_code_oid = sub.objid(+)   " +
				"        AND btl.add_def_code_oid = sad.objid(+)   " +
				"        AND im.isin_oid = i.objid(+)  " +
				"        AND im.mic_oid = mic.objid(+) ";

		columnName = "TARIH";
		if (bagIn.existsBagKey(columnName) && !bagIn.get(columnName).toString().equals("")) {
			sqlStr += "AND trunc(btl.start_date)=to_date(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index++, "-1", bagIn.get(columnName).toString());
		}

		columnName = "UYE";
		if (bagIn.existsBagKey(columnName) && !bagIn.get(columnName).toString().equals("")) {
			sqlStr += "AND m.mbr_id=? ";
			sqlSp.put("PARAMS", index++, "-1", bagIn.get(columnName).toString());
		}

		columnName = "HESAP_NO";
		if (bagIn.existsBagKey(columnName) && !bagIn.get(columnName).toString().equals("")) {
			sqlStr += "AND aim.mbr_acc_no=? ";
			sqlSp.put("PARAMS", index++, "-1", bagIn.get(columnName).toString());
		}

		columnName = "ALT_HESAP";
		if (bagIn.existsBagKey(columnName) && !bagIn.get(columnName).toString().equals("")) {
			sqlStr += "AND sub.sub_acc_code=? ";
			sqlSp.put("PARAMS", index++, "-1", bagIn.get(columnName).toString());
		}

		columnName = "MIC";
		if (bagIn.existsBagKey(columnName) && !bagIn.get(columnName).toString().equals("")) {
			sqlStr += "AND mic.mic=? ";
			sqlSp.put("PARAMS", index++, "-1", bagIn.get(columnName).toString());
		}

		columnName = "ISIN";
		if (bagIn.existsBagKey(columnName) && !bagIn.get(columnName).toString().equals("")) {
			sqlStr += "AND i.isin=? ";
			sqlSp.put("PARAMS", index++, "-1", bagIn.get(columnName).toString());
		}

		columnName = "EK_TANIM";
		if (bagIn.existsBagKey(columnName) && !bagIn.get(columnName).toString().equals("")) {
			sqlStr += "AND sad.add_def_code=? ";
			sqlSp.put("PARAMS", index++, "-1", bagIn.get(columnName).toString());
		}

		sqlStr += "   ORDER BY msg.message_id,    " +
				"            btl.start_date,    " +
				"            m.mbr_id,  " +
				"            aim.mbr_acc_no,    " +
				"            sub.sub_acc_code,  " +
				"            mic.mic,   " +
				"            i.isin,    " +
				"            sad.add_def_code,  " +
				"            btl.diff_amt   ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}

}
