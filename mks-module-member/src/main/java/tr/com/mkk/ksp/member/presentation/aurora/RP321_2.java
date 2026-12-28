package tr.com.mkk.ksp.member.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP321_2 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String mbrId = bagIn.get("MBR_ID").toString();
		String mbrClass = bagIn.get("MEMBER_CLASS").toString();
		String mbrType = bagIn.get("MEMBER_TYPE").toString();
		String mbrStatus = bagIn.get("MEMBER_STATUS").toString();
		String authMbr = bagIn.get("AUTH_MBR").toString();
		String date1 = bagIn.get("DATE_1").toString();
		String date2 = bagIn.get("DATE_2").toString();
		SP spOut = new SP();

		StringBuilder stringBuffer = new StringBuilder();
		stringBuffer.append(
				"SELECT mbr.mbr_id UYE_KODU,mbr.title UYE_UNVANI,mbr_classes.mbr_class_desc UYE_TURU,mbr_types.mbr_type_desc UYE_TIPI,mbr_statuses.mbr_status_desc UYE_STATUSU, ");
		stringBuffer.append(
				"(select mt.mbr_type_desc from member_types mt,members mem where mem.objid = cert_mbr_ent.cert_mbr_id_oid and mem.mbr_type_code_oid = mt.objid) fiz_tes_yet_bel_alan_uye_turu, ");
		stringBuffer.append("(select mem.mbr_id from members mem where mem.objid = cert_mbr_ent.cert_mbr_id_oid) fiz_tes_yet_bel_alan_uye_kodu, ");
		stringBuffer.append("(select mem.title from members mem where mem.objid = cert_mbr_ent.cert_mbr_id_oid)fiz_tes_yet_bel_alan_uye_unv,   ");
		stringBuffer.append(
				"(select mbr_usercode from mbr_users where objid = mbr_ent.mbr_user_entry) GIREN_KULLANICI,to_char(mbr_ent.entry_date,'DD/MM/YYYY') GIRIS_TARIHI,(select mbr_usercode from mbr_users where objid = mbr_ent.mbr_user_approve) ONAYLAYAN_KULLANICI, ");
		stringBuffer.append("to_char(mbr_ent.approval_date,'DD/MM/YYYY') ONAY_TARIHI, ");
		stringBuffer.append("DECODE(mbr_ent.op_stat,'GR','Giriş','ON','Onay','IP','İptal') ISLEM_DURUMU ");
		stringBuffer.append("FROM members mbr, ");
		stringBuffer.append("     member_classes mbr_classes, ");
		stringBuffer.append("     member_types mbr_types, ");
		stringBuffer.append("     member_statuses mbr_statuses, ");
		stringBuffer.append("     member_entries mbr_ent, ");
		stringBuffer.append("     CERTIFICATED_MEMBER_ENTRIES cert_mbr_ent ");
		stringBuffer.append("where mbr.record_status ='A' ");
		stringBuffer.append("and   mbr_ent.record_status ='A' ");
		stringBuffer.append("and   cert_mbr_ent.record_status ='A' ");
		stringBuffer.append("and   mbr_statuses.record_status ='A' ");
		stringBuffer.append("and   mbr_classes.record_status ='A' ");
		stringBuffer.append("and   mbr_types.record_status ='A' ");
		stringBuffer.append("and   cert_mbr_ent.mbr_entry_oid = mbr_ent.objid ");
		stringBuffer.append("and   mbr_ent.mbr_id = mbr.mbr_id ");
		stringBuffer.append("and   mbr.mbr_class_code_oid = mbr_classes.objid ");
		stringBuffer.append("and   mbr.mbr_type_code_oid = mbr_types.objid ");
		stringBuffer.append("and   mbr.mbr_status_code_oid = mbr_statuses.objid ");
		if (null != mbrId && !"".equals(mbrId)) {
			stringBuffer.append(" and   mbr.mbr_id = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}
		if (null != mbrClass && !"".equals(mbrClass)) {
			stringBuffer
					.append(" and   mbr.mbr_class_code_oid = (select objid from member_classes where record_status ='A' and mbr_class_code = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrClass);
		}
		if (null != mbrType && !"".equals(mbrType)) {
			stringBuffer.append(" and   mbr.mbr_type_code_oid = (select objid from member_types where record_status ='A' and mbr_type_code = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrType);
		}
		if (null != mbrStatus && !"".equals(mbrStatus)) {
			stringBuffer
					.append(" and   mbr.mbr_status_code_oid = (select objid from member_statuses where record_status ='A' and mbr_status_code = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrStatus);
		}

		if (null != authMbr && !"".equals(authMbr)) {
			stringBuffer.append(" and   cert_mbr_ent.cert_mbr_id_oid = (select objid from members where mbr_id = ? and record_status ='A') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", authMbr);
		}

		if (null != date1 && !"".equals(date1)) {
			stringBuffer.append(" and  trunc(mbr_ent.entry_date) >= to_date(?,'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", date1);
		}

		if (null != date2 && !"".equals(date2)) {
			stringBuffer.append(" and   trunc(mbr_ent.entry_date) <= to_date(?,'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", date2);
		}
		stringBuffer.append(" ORDER BY mbr_ent.entry_date ASC ");

		spOut.put("SQL_STR", stringBuffer.toString());
		return spOut;
	}

}
