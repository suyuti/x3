package tr.com.mkk.ksp.member.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.member.internal.MemberConstants;

public class RP368 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String mbrId = bagIn.get("MBR_ID").toString();
		String mbrClassCode = bagIn.get("MBR_CLASS_CODE").toString();
		String mbrStatusCode = bagIn.get("MBR_STATUS_CODE").toString();
		String mbrTypeCode = bagIn.get("MBR_TYPE_CODE").toString();
		String typeFlag = bagIn.get("TYPE_FLAG").toString();
		int index = 0;
		SP spOut = new SP();

		
		StringBuilder strSql = new StringBuilder();

		strSql.append("SELECT /* RP368 */ ");
		strSql.append("mbr.mbr_id mbr_id, ");
		strSql.append("mc.mbr_class_desc mbr_class, ");
		strSql.append("mt.mbr_type_desc mbr_type, ");
		strSql.append("mbremg.tel tel, ");
		strSql.append("mbremg.fax fax, ");
		strSql.append("mbremg.first_name  first_name, ");
		strSql.append("mbremg.last_name last_name, ");
		strSql.append("mbremg.title title, ");
		strSql.append("mbremg.address1 address1, ");
		strSql.append("mbremg.address2 address2, ");
		strSql.append("mbremg.address3 address3, ");
		if (typeFlag.equals(MemberConstants.TYPE_FLAG_A)) {
			strSql.append("cnt.country_desc country, ");
			strSql.append("cty.city_desc city, ");
			strSql.append("coun.county_desc county, ");
		}
		

		strSql.append("(SELECT distinct usr.mbr_usercode ");
		strSql.append("FROM mbr_users usr, messages msg, mbr_emg_contact_entries entry ");
		strSql.append("WHERE     ENTRY.MBR_EMG_CONTACT_OID = mbremg.objid ");
		strSql.append("AND msg.sdr_usercode_oid = usr.objid ");
		strSql.append("AND ENTRY.APP_MSG_ID_OID = msg.objid ");
		strSql.append("AND ENTRY.TYPE_FLAG = ? ");
		strSql.append("AND ENTRY.OP_STAT = 'ON' ");
		strSql.append("AND entry.record_status = 'A' ");
		strSql.append("AND usr.record_status = 'A' ");
		strSql.append("AND msg.record_status = 'A' ");
		strSql.append("and entry.APPROVE_DATE = ");

		spOut.put("PARAMS", index++, "-1", typeFlag);

		strSql.append("(SELECT MAX(ENTRY.APPROVE_DATE) ");
		strSql.append("FROM mbr_emg_contact_entries entry ");
		strSql.append("WHERE     ENTRY.MBR_EMG_CONTACT_OID = mbremg.objid ");
		strSql.append("AND ENTRY.TYPE_FLAG = ? ");
		strSql.append("AND ENTRY.OP_STAT = 'ON' ");
		strSql.append("AND entry.record_status = 'A') ");

		spOut.put("PARAMS", index++, "-1", typeFlag);

		strSql.append(") ");
		strSql.append("approve_usercode, ");

		strSql.append("(SELECT TO_CHAR (MAX(ENTRY.APPROVE_DATE), 'DD/MM/YYYY') ");
		strSql.append("FROM mbr_emg_contact_entries entry ");
		strSql.append("WHERE     ENTRY.MBR_EMG_CONTACT_OID = mbremg.objid ");
		strSql.append("AND ENTRY.TYPE_FLAG = ? ");
		strSql.append("AND ENTRY.OP_STAT = 'ON' ");
		strSql.append("AND entry.record_status = 'A') ");
		strSql.append("approve_date, ");
		spOut.put("PARAMS", index++, "-1", typeFlag);

		strSql.append("mbremg.e_mail email, ");
		strSql.append("mbremg.web_site web_site, ");
		strSql.append("mbremg.postal_code postal_code, ");
		strSql.append("(select max(to_char (entry.entry_date, 'DD/MM/YYYY'))from mbr_emg_contact_entries entry where entry.mbr_emg_contact_oid = mbremg.objid and entry.record_status = 'A' and entry.op_stat = 'ON' ) entry_date, ");
		strSql.append("(select max(usr.mbr_usercode) from mbr_users usr, messages msg, mbr_emg_contact_entries entry where msg.sdr_usercode_oid = usr.objid and entry.ent_msg_id_oid = msg.objid and entry.mbr_emg_contact_oid = mbremg.objid and entry.op_stat = 'ON' and entry.record_status = 'A' and usr.record_status = 'A' and msg.record_status = 'A') mbr_usercode ");
		strSql.append("from members mbr, mbr_emg_contacts mbremg,  ");
		if (typeFlag.equals(MemberConstants.TYPE_FLAG_A)) {
			strSql.append("countries cnt, ");
			strSql.append("cities cty, ");
			strSql.append("counties coun, ");
		}
		strSql.append("member_classes mc, ");
		strSql.append("member_types mt, ");
		strSql.append("mbr_types_classes mtc, ");
		strSql.append("member_statuses ms ");
		strSql.append("where mbr.objid=mbremg.mbr_id_oid ");
		if (typeFlag.equals(MemberConstants.TYPE_FLAG_A)) {
			strSql.append("and cnt.record_status = 'A' ");
			strSql.append("and cty.record_status(+) = 'A' ");
			strSql.append("and coun.record_status(+) = 'A' ");
		}
		strSql.append("and mbr.record_status='A' ");
		strSql.append("and mbremg.record_status='A' ");
		strSql.append("and mc.record_status = 'A' ");
		strSql.append("and mt.record_status = 'A' ");
		strSql.append("and mtc.record_status = 'A' ");
		strSql.append("and mbr.mbr_class_code_oid = mc.objid ");
		strSql.append("and mbr.mbr_type_code_oid = mt.objid ");
		strSql.append("and mtc.mbr_class_code_oid = mc.objid ");
		strSql.append("and mtc.mbr_type_code_oid = mt.objid ");
		strSql.append("and mbr.mbr_status_code_oid = ms.objid ");
		if (typeFlag.equals(MemberConstants.TYPE_FLAG_A)) {
			strSql.append("and mbremg.country_code= cnt.country_code ");
			strSql.append("and mbremg.city_id_oid=cty.city_code (+) ");
			strSql.append("and mbremg.county_code_oid=coun.county_code(+) ");
		}
		if (!mbrId.equals("")) {
			strSql.append("and mbr.mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}
		if (!mbrClassCode.equals("")) {
			strSql.append("and mc.mbr_class_code like ? ");
			spOut.put("PARAMS", index++, "-1", mbrClassCode + '%');
		}
		if (!mbrTypeCode.equals("")) {
			strSql.append("and mt.mbr_type_code like ? ");
			spOut.put("PARAMS", index++, "-1", mbrTypeCode + '%');
		}
		if (!mbrStatusCode.equals("")) {
			strSql.append("and ms.mbr_status_code = ? ");
			strSql.append("and ms.record_status = 'A' ");
			spOut.put("PARAMS", index++, "-1", mbrStatusCode);
		}
		if (!typeFlag.equals("")) {
			strSql.append("and mbremg.type_flag = ? ");
			spOut.put("PARAMS", index++, "-1", typeFlag);
		}

		strSql.append(" order by mbr.mbr_id, mbremg.first_name, mbremg.last_name, mbremg.title ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
