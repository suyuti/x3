package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.cache.CacheUtil;

public class RP261 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();
		StringBuilder strSql = new StringBuilder();

		String mbrId = bagIn.get("MBR_ID").toString();
		String regNo = bagIn.get("REGISTRY_NO").toString();
		String banRefNo = bagIn.get("BAN_REF_NO").toString(); // a.k.a
																// add_def_ref_no
		String isin = bagIn.get("ISIN").toString();
		String accNo = bagIn.get("ACC_NO").toString();
		String balanceDate = bagIn.get("BAL_DATE").toString();
		String accType = bagIn.get("ACC_TYPE").toString();

		String sqlHint = CacheUtil.getGeneralParamByKeyCode("RP261_SQL_HINT", "").getKeyValue();
		strSql.append("SELECT ");
		strSql.append(
				" innerq.tarih, innerq.mbr_id,innerq.mbr_acc_no,BALANCE_TYPE BALANCE_TYPE,PROCESS_TYPE PROCESS_TYPE, ");
		strSql.append(" decode(acc_owner_inv.inv_stat,'Y','Aktif','B','Yasaklı','N','Pasif','') as inv_stat, innerq.sub_acc_code,innerq.sec_class_code, innerq.mic,innerq.isin,innerq.add_def_code, ");
		strSql.append(" innerq.balance,innerq.registry_no,innerq.first_name,innerq.last_name,innerq.title, DECODE(accs.joint_acc,'I','TEKİL','J','MÜŞTEREK') acc_stat,NVL2(acc_owner_inv.title, ");
		strSql.append(" acc_owner_inv.registry_no||' ÜNVAN : '||acc_owner_inv.title || '  %'||acc_id.PARTNER_PCT, ");
		strSql.append(" acc_owner_inv.registry_no||' AD : '||acc_owner_inv.first_name||' SOYAD : '||acc_owner_inv.last_name || '  %'||acc_id.PARTNER_PCT) acc_owner FROM ( ");
		strSql.append(" SELECT ");
		strSql.append(" " + sqlHint + " ");
		strSql.append(" '" + MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(balanceDate))
				+ "' TARIH,mem.mbr_id MBR_ID,accmbr.mbr_acc_no MBR_ACC_NO, sub.sub_acc_code SUB_ACC_CODE,sec_class.SEC_CLASS_CODE SEC_CLASS_CODE, ");
		strSql.append(
				" mic.mic MIC, isin.isin ISIN,sec_add_def.add_def_code ADD_DEF_CODE, inv.inv_stat,DECODE(eb.BAN_TYPE_OID,'1','Yasaklı','2','Yasaklı','3','Yasaklı','4','Satış Kısıtlı','5','Satış Kısıtlı','6','Satış Kısıtlı','7','Satış Kısıtlı','8','Yasaklı') as BALANCE_TYPE,  ");
		strSql.append(
				" bal.balance BALANCE,inv.registry_no REGISTRY_NO,inv.FIRST_NAME FIRST_NAME,inv.LAST_NAME LAST_NAME,inv.TITLE TITLE,accmbr.CSD_ACC_ID_OID CSD_ACC_ID_OID,");
		strSql.append(
				" DECODE(eb.BAN_TYPE_OID,'1','Yasaklı','2','Yasaklı','3','Yasaklı','4','Satış Kısıtlı','5','Satış Kısıtlı','6','Halka Arz/Diğer Pay Devirli Satış Kısıtı','7','Halka Arz/Diğer Pay Devirsiz Satış Kısıtı','8','Yasaklı') as PROCESS_TYPE ");
		strSql.append(" FROM exchange_bans eb, ");
		strSql.append(" exch_banned_secadddefs ebad, ");
		strSql.append(" investors inv, ");
		strSql.append(" balances bal, ");
		strSql.append(" sec_additional_defs sec_add_def, ");
		strSql.append(" accs_in_mbrs accmbr, ");
		strSql.append(" members mem, ");
		strSql.append(" sub_accounts sub, ");
		strSql.append(" isins_mics isin_mic, ");
		strSql.append(" isins isin, ");
		strSql.append(" mics mic, ");
		strSql.append(" sec_classes sec_class, ");
		strSql.append(" sec_types sec_type ");
		strSql.append("WHERE eb.record_status = 'A' ");
		strSql.append(" AND ebad.record_status = 'A' ");
		strSql.append(" AND inv.record_status = 'A' ");
		strSql.append(" AND sec_add_def.record_status = 'A' ");
		strSql.append(" AND accmbr.record_status = 'A' ");
		strSql.append(" AND mem.record_status = 'A' ");
		strSql.append(" AND sub.record_status = 'A' ");
		strSql.append(" AND isin.record_status = 'A' ");
		strSql.append(" AND isin_mic.record_status = 'A' ");
		strSql.append(" AND mic.record_status = 'A' ");
		strSql.append(" AND eb.objid = ebad.ban_no_oid ");
		strSql.append(" AND eb.registry_no_oid = inv.objid ");
		strSql.append(" AND sec_add_def.ban_ref_no = ebad.add_def_ref_no ");
		strSql.append(" AND sec_add_def.objid = bal.add_def_code_oid ");
		strSql.append(" AND bal.balance > 0 ");
		strSql.append(" AND accmbr.csd_acc_id_oid = bal.csd_acc_id_oid ");
		strSql.append(" AND BAL.IS_LAST IN ('E','H') ");
		strSql.append(" AND bal.mbr_id_oid = mem.objid ");
		strSql.append(" AND bal.sub_acc_code_oid = sub.objid ");
		strSql.append(" AND isin_mic.objid = bal.isin_mic_oid ");
		strSql.append(" AND isin_mic.isin_oid = isin.objid ");
		strSql.append(" AND isin_mic.mic_oid = mic.objid ");
		strSql.append(" AND isin.DET_CLASS_CODE = sec_type.SEC_TYPE_CODE ");
		strSql.append(" AND sec_type.SEC_CLASS_CODE_OID = sec_class.OBJID ");
		if (null != balanceDate && !"".equals(balanceDate)) {
			strSql.append(" AND bal.bal_tarih <=  TO_DATE(?,'YYYYMMDD') ");
			strSql.append(" AND bal.valid_until > TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", balanceDate);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", balanceDate);
		}
		if (null != isin && !"".equals(isin)) {
			strSql.append(" AND isin.isin = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
		}
		if (null != accNo && !"".equals(accNo)) {
			strSql.append(" AND accmbr.mbr_acc_no = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accNo);
		}
		if (null != regNo && !"".equals(regNo)) {
			strSql.append(" AND inv.registry_no = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
		}
		if (null != banRefNo && !"".equals(banRefNo)) {
			strSql.append(" AND ebad.add_def_ref_no = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", banRefNo);
		}
		if (null != mbrId && !"".equals(mbrId)) {
			strSql.append(" AND mem.mbr_id = ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}

		strSql.append(" )INNERQ , INVESTORS ACC_OWNER_INV ,ACCOUNT_IDENTITIES acc_id,accounts accs ");
		strSql.append(" where acc_id.record_status(+) ='A' ");
		strSql.append(" AND acc_owner_inv.record_status(+) ='A' ");
		strSql.append(" AND accs.record_status ='A' ");
		strSql.append(" AND INNERQ.csd_acc_id_oid = acc_id.CSD_ACC_ID_OID(+) ");
		strSql.append(" AND acc_id.REGISTRY_NO_OID = acc_owner_inv.objid(+) ");
		strSql.append(" AND accs.objid= innerq.csd_acc_id_oid ");
		if (null != accType && !"".equals(accType)) {
			strSql.append(" AND accs.joint_acc = ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accType);
		}
		strSql.append(" order by INNERQ.mbr_id , innerq.mbr_acc_no ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
