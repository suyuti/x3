/*
 * Created on 11.May.2006
 *
 */
package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP191 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws CSException, KSPException {

		String sqlStr = "";
		SP sqlSp = new SP();

		String REPORT_TO_ZIP = "N";
		if (inBag.existsBagKey("REPORT_TO_ZIP")) {
			REPORT_TO_ZIP = inBag.get("REPORT_TO_ZIP").toString();
			if (REPORT_TO_ZIP.equals("")) {
				REPORT_TO_ZIP = "N";
			}
		}

		String whereTest = "";
		if (inBag.get("IS_TEST_USER").toBoolean()) {
			whereTest += " and m.mbr_id = '" + inBag.get("MEMBER_TEST").toString() + "'";
		}

		sqlStr += "/* RP191 GÜNLÜK YASAKLI SİCİL BAKİYE RAPORU*/ ";
		sqlStr += "SELECT ";
		sqlStr += "       inv.REGISTRY_NO, (inv.FIRST_NAME || ' ' || inv.LAST_NAME) FIRST_LAST_NAME, TO_CHAR(eb.ban_start_date, 'DD/MM/YYYY') BAN_START_DATE, m.mbr_id MBR_ID, "
				+
				"       aim.mbr_acc_no MBR_ACC_NO, sub_acc_code SUB_ACC_CODE,MIC, i.isin ISIN, sad.add_def_code ADD_DEF_CODE, b.balance BALANCE     "
				+
				"   from    " +
				"          account_identities ai,  " +
				"          accs_in_mbrs aim,   " +
				"          balances b, " +
				"          members m,  " +
				"          isins i,    " +
				"          mics mic,   " +
				"          isins_mics im,  " +
				"          sec_additional_defs sad,    " +
				"          sub_accounts sa,    " +
				"          investors inv,  " +
				"          exchange_bans eb,   " +
				"          sec_types st,   " +
				"          sec_classes sc  " +
				"    WHERE ai.record_status = 'A'   " +
				"      AND eb.record_status = 'A'   " +
				"      AND eb.registry_no_oid = inv.objid " +
				"      AND aim.record_status = 'A'  " +
				"      AND m.record_status = 'A'    " +
				"      AND mic.record_status = 'A'  " +
				"      AND im.record_status = 'A'   " +
				"      AND inv.record_status = 'A' " +
				"      AND i.record_status = 'A'    " +
				"      AND sad.record_status = 'A'  " +
				"      AND sa.record_status = 'A'   " +
				"      AND sc.record_status = 'A'   " +
				"      AND st.record_status = 'A'   " +
				"      AND SUBSTR (sad.add_def_code||'   ', 4, 1) != 'Y' " +
				"      AND eb.ban_type_oid in ('1','2','3','8')   " +
				"      AND i.DET_CLASS_CODE = st.objid  " +
				"      AND st.SEC_CLASS_CODE_OID = sc.OBJID " +
				"      AND sa.OBJID = b.SUB_ACC_CODE_OID    " +
				"      AND sad.objid = b.add_def_code_oid   " +
				"      AND im.objid = b.isin_mic_oid    " +
				"      AND im.mic_oid = mic.objid " +
				"      AND i.objid = im.isin_oid    " +
				"      AND aim.mbr_id_oid = m.objid " +
				"      AND b.csd_acc_id_oid = ai.csd_acc_id_oid " +
				"      AND aim.csd_acc_id_oid = ai.csd_acc_id_oid   " +
				"      AND ai.registry_no_oid = inv.objid   " +
				"      AND b.bal_tarih = to_date(?, 'yyyymmdd')  " +
				"      AND sc.SEC_CLASS_CODE in ('HS','BYF','HK')  " +
				"      AND b.is_last = 'E'  " +
				"      AND inv.inv_stat = 'B'   " +
				whereTest +
				// min(objid) cekilmesinin sebebi ayni sicile birden cok yasak
				// konulmasi durumunda kayitlarin ciftlememesi
				"      AND eb.objid = (select min(eb2.objid) from   exchange_bans eb2 where eb2.registry_no_oid = eb.REGISTRY_NO_oid and eb2.record_status='A')  ";

		sqlStr = sqlStr + "  order by inv.REGISTRY_NO, m.mbr_id, aim.mbr_acc_no,  sub_acc_code,MIC, isin, add_def_code   ";

		sqlSp.put("SQL_STR", sqlStr);
		sqlSp.put("PARAMS", 0, -1, new MKKDateTime(true).toDateString());

		return sqlSp;
	}
}
