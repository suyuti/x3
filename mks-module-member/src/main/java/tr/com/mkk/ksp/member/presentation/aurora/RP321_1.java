package tr.com.mkk.ksp.member.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP321_1 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String mbrId = bagIn.get("MBR_ID").toString();
		String mbrClass = bagIn.get("MEMBER_CLASS").toString();
		String mbrType = bagIn.get("MEMBER_TYPE").toString();
		String mbrStatus = bagIn.get("MEMBER_STATUS").toString();
		String authType = bagIn.get("AUTH_TYPE").toString();
		String date1 = bagIn.get("DATE_1").toString();
		String date2 = bagIn.get("DATE_2").toString();
		SP spOut = new SP();

		StringBuilder stringBuffer = new StringBuilder();
		stringBuffer.append("SELECT /*RP321_1  Üye Yetki Detay Log Raporu*/ ");
		stringBuffer.append(
				"mbr.mbr_id UYE_KODU,mbr.title UYE_UNVANI,mbr_classes.mbr_class_desc UYE_TURU,mbr_types.mbr_type_desc UYE_TIPI,mbr_statuses.mbr_status_desc UYE_STATUSU, ");
		stringBuffer.append("DECODE(mbr_mic_def_ent.ban_stat,'Y','NORMAL-YASAKSIZ','N','BORSA İŞLEM YASAĞI') YASAK_DURUMU, ");
		stringBuffer.append("DECODE(mbr_ent.YABANCI_SAKLAMA_HIZMETI,'Y','VAR','N','YOK') YABANCI_SAKLAMA_HIZMETI, ");
		stringBuffer.append("DECODE(mbr_ent.PORT_MNG_CUST_CUSTD_AUTH,'Y','VAR','N','YOK') P_YON_MUSTERI_SAKLAMA_YETKISI, ");
		stringBuffer.append("DECODE(mbr_mic_def_ent.YATIRIM_DANISMANLIGI_YETKISI,'Y','VAR','N','YOK') YATIRIM_DANISMANLIGI_YETKISI, ");
		stringBuffer.append("DECODE(mbr_mic_def_ent.TRADE_AUTH,'Y','VAR','N','YOK') AL_SAT_ARACILIK, ");
		stringBuffer.append("DECODE(mbr_mic_def_ent.OTC_TRADE_AUTH,'Y','VAR','N','YOK') BORSA_DISI_AL_SAT_ARACILIK, ");
		stringBuffer.append("DECODE(mbr_mic_def_ent.PUBLIC_OFFERING_AUTH,'Y','VAR','N','YOK') HALKA_ARZ_ARACILIK, ");
		stringBuffer.append("DECODE(mbr_mic_def_ent.MARGIN_TRADING_PERM,'Y','VAR','N','YOK') KREDILI_ISLEM_IZNI, ");
		stringBuffer.append("DECODE(mbr_mic_def_ent.PORTFOLIO_MNG_AUTH,'Y','VAR','N','YOK') PORTFOY_YONETICILIGI, ");
		stringBuffer.append("DECODE(mbr_mic_def_ent.REPO_RVREPO_AUTH,'Y','VAR','N','YOK') REPO_TERS_REPO_Y_B, ");
		stringBuffer.append("DECODE(mbr_mic_def_ent.FUTURE_OPT_VOBAS_AUTH,'Y','VAR','N','YOK') TUREV, ");
		stringBuffer.append("DECODE(mbr_mic_def_ent.FUTURE_OPT_IAB_AUTH,'Y','VAR','N','YOK') TUREV_IAB, ");
		stringBuffer.append("DECODE(mbr_mic_def_ent.LEVERAGED_TRADE_AUTH,'Y','VAR','N','YOK') KALDIRACLI_ALIM_SATIM_YETKISI, ");
		stringBuffer.append(
				"(select mbr_usercode from mbr_users where objid = mbr_ent.mbr_user_entry) GIREN_KULLANICI,to_char(mbr_ent.entry_date,'DD/MM/YYYY') GIRIS_TARIHI, ");
		stringBuffer.append("(select mbr_usercode from mbr_users where objid = mbr_ent.mbr_user_approve) ONAYLAYAN_KULLANICI, ");
		stringBuffer.append("to_char(mbr_ent.approval_date,'DD/MM/YYYY') ONAY_TARIHI, ");
		stringBuffer.append("DECODE(mbr_ent.op_stat,'GR','Giriş','ON','Onay','IP','İptal') ISLEM_DURUMU ");
		stringBuffer.append("FROM members mbr, ");
		stringBuffer.append("member_classes mbr_classes, ");
		stringBuffer.append("member_types mbr_types, ");
		stringBuffer.append("member_statuses mbr_statuses, ");
		stringBuffer.append("member_entries mbr_ent, ");
		stringBuffer.append("mbr_mic_def_entries mbr_mic_def_ent ");
		stringBuffer.append("WHERE mbr.record_status ='A' ");
		stringBuffer.append("and   mbr_ent.record_status ='A' ");
		stringBuffer.append("and   mbr_mic_def_ent.record_status ='A' ");
		stringBuffer.append("and   mbr_statuses.record_status ='A' ");
		stringBuffer.append("and   mbr_classes.record_status ='A' ");
		stringBuffer.append("and   mbr_types.record_status ='A' ");
		stringBuffer.append("and   mbr_statuses.record_status ='A' ");
		stringBuffer.append("and   mbr_mic_def_ent.mbr_entry_oid = mbr_ent.objid ");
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
			stringBuffer.append(" and   mbr.mbr_type_code_oid = (select objid from member_types where record_status ='A' and objid = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrType);
		}
		if (null != mbrStatus && !"".equals(mbrStatus)) {
			stringBuffer
					.append(" and   mbr.mbr_status_code_oid = (select objid from member_statuses where record_status ='A' and mbr_status_code = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrStatus);
		}

		if (null != authType && !"".equals(authType)) {
			if (authType.equals("1"))
				stringBuffer.append("and mbr_ent.YABANCI_SAKLAMA_HIZMETI = ? ");
			else if (authType.equals("2"))
				stringBuffer.append("and mbr_ent.PORT_MNG_CUST_CUSTD_AUTH = ? ");
			else if (authType.equals("3"))
				stringBuffer.append("and mbr_ent.YATIRIM_DANISMANLIGI_YETKISI = ? ");
			else if (authType.equals("4"))
				stringBuffer.append("and mbr_mic_def_ent.TRADE_AUTH = ? ");
			else if (authType.equals("5"))
				stringBuffer.append("and mbr_mic_def_ent.OTC_TRADE_AUTH = ? ");
			else if (authType.equals("6"))
				stringBuffer.append("and mbr_mic_def_ent.PUBLIC_OFFERING_AUTH = ? ");
			else if (authType.equals("7"))
				stringBuffer.append("and mbr_mic_def_ent.MARGIN_TRADING_PERM = ? ");
			else if (authType.equals("8"))
				stringBuffer.append("and mbr_mic_def_ent.PORTFOLIO_MNG_AUTH = ? ");
			else if (authType.equals("9"))
				stringBuffer.append("and mbr_mic_def_ent.REPO_RVREPO_AUTH = ? ");
			else if (authType.equals("10"))
				stringBuffer.append("and mbr_mic_def_ent.FUTURE_OPT_VOBAS_AUTH = ? ");
			else if (authType.equals("11"))
				stringBuffer.append("and mbr_mic_def_ent.FUTURE_OPT_IAB_AUTH = ? ");
			else if (authType.equals("12"))
				stringBuffer.append("and mbr_mic_def_ent.LEVERAGED_TRADE_AUTH = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", "Y");
		}

		if (null != date1 && !"".equals(date1)) {
			stringBuffer.append(" and   trunc(mbr_ent.entry_date) >= to_date(?,'YYYYMMDD') ");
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
