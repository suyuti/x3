package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP260_2 extends AbstractReport {
	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();

		String detailedReport = "DETAILED";
		String bannedInMemberYes = "YES";
		String bannedInMemberNo = "NO";
		String bannedMember = "Y";
		String unBannedMember = "N";

		String mbrId = bagIn.get("MBR_ID").toString();
		String regNo = bagIn.get("REGISTRY_NO").toString();
		String islemTipi = bagIn.get("ISLEM_TIPI").toString();
		String reportDetailType = bagIn.get("DETAIL_TYPE").toString();
		String banStartDate = bagIn.get("BAN_START_DATE").toString();
		String spkKararNo = bagIn.get("SPK_KARAR_NO").toString();
		String bannedInMember = bagIn.get("BANNED_IN_MEMBER").toString();
		String banType = bagIn.get("MEMBER_BAN_TYPE").toString();
		StringBuilder strSql = new StringBuilder();
		if (reportDetailType.equals(detailedReport)) {
			if (bannedInMember.equals(bannedInMemberYes)) { // here detailed and summarized reports have different kinf of queries
				strSql.append(" SELECT  distinct inv.registry_no registry_no, ");
				strSql.append("	  CASE    ");
				strSql.append("	  WHEN   eb.mernis is null THEN null ");
				strSql.append("	  WHEN  LENGTH(eb.mernis) > 10 THEN  (SUBSTR(eb.mernis, 1, 2) || '*******' || SUBSTR(eb.mernis,LENGTH(eb.mernis) - 1, LENGTH(eb.mernis))) ");
				strSql.append("    END  AS mernis, ");
				strSql.append(" eb.first_name first_name, eb.last_name last_name, eb.title title, ");
				strSql.append(" eb.father_name father_name, eb.mother_name mother_name, ");
				strSql.append(" TO_CHAR (eb.birth_date, 'DD/MM/YYYY') birth_date, ");
				strSql.append(" eb.cmb_ban_adj_no spk_ban_no, isin.isin isin, ");
				strSql.append(" ebs.add_def_ref_no, ");
				strSql.append(" TO_CHAR (eb.ban_start_date, 'DD/MM/YYYY') ban_start_date, ");
				strSql.append(" TO_CHAR (eb.ban_end_date, 'DD/MM/YYYY') ban_end_date, ");
				strSql.append(" eb_type.ban_desc ban_desc, ");
				strSql.append(" inv.TAX_NO tax_no ,inv.TRD_REG_NO trd_reg_no ,TO_CHAR (inv.TRD_REG_DATE, 'DD/MM/YYYY')  trd_reg_date, inv.BIRTH_PLACE birth_place, ");
				strSql.append(" CASE WHEN BAN_TYPE_oıd in ('1','2','3','8') then 'Yasak' else 'Satış Kısıtlı' end ISLEM_TIPI ");
				strSql.append(" FROM  ");
				strSql.append(" investors inv, ");
				strSql.append(" exchange_bans eb, ");
				strSql.append(" exch_banned_secadddefs ebs, ");
				strSql.append(" isins isin, ");
				strSql.append(" isins_mics isin_mic, ");
				strSql.append(" mics mic, ");
				strSql.append(" exchange_ban_types eb_type ");
				strSql.append(" WHERE eb.isin_mic_oid = isin_mic.objid(+) ");
				strSql.append("   AND isin_mic.isin_oid = isin.objid(+) ");
				strSql.append("   AND isin_mic.mic_oid = mic.objid(+) ");
				strSql.append("   AND eb_type.objid = eb.ban_type_oid ");
				strSql.append("   AND eb.objid = ebs.related_exch_ban_oid ");
				strSql.append("   AND ban_type_oid  not in ('6','7') ");
				strSql.append("   AND eb.record_status = 'A' ");
				strSql.append("   AND ebs.record_status = 'A' ");
				strSql.append("   AND eb_type.record_status = 'A' ");

				if (null != mbrId && !"".equals(mbrId)) {
					strSql.append(" and exists (");
					strSql.append(" select 'X' from accs_in_mbrs aim, account_identities ai, members m ");
					strSql.append(" where aim.record_status = 'A'");
					strSql.append(" and ai.record_status = 'A'");
					strSql.append(" and m.record_status = 'A'");
					strSql.append(" and ai.csd_acc_id_oid = aim.csd_acc_id_oid");
					strSql.append(" and m.objid = aim.mbr_id_oid");
					strSql.append(" and ai.registry_no_oid = inv.objid");
					strSql.append(" AND m.mbr_id = ? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
					strSql.append(")");
				}
				if (StringUtils.equals(banType, bannedMember)) {
					strSql.append(" AND eb.OP_STAT ='ON' ");
					strSql.append(" AND eb.BAN_OP_STAT ='Y' ");
				}
				else if (StringUtils.equals(banType, unBannedMember)) {
					strSql.append(" AND eb.OP_STAT = 'KO' ");
					strSql.append(" AND eb.BAN_OP_STAT = 'N' ");
					strSql.append(" AND ebs.ADD_DEF_REF_NO  NOT IN (SELECT USUFRUCT_REF_NO FROM USUFRUCTS ) ");
				}
				if (null != regNo && !"".equals(regNo)) {
					strSql.append(" AND eb.registry_no_oid = inv.objid ");
					strSql.append(" AND inv.record_status = 'A' ");
					strSql.append(" AND inv.registry_no = ? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
				}
				else {
					strSql.append(" AND eb.registry_no_oid = inv.objid(+) ");
					strSql.append(" AND inv.record_status(+) = 'A' ");
				}
				if (StringUtils.isNotBlank(islemTipi)) {
					if ("SK".equals(islemTipi))
						strSql.append(" AND eb.ban_type_oid in('4','5') ");
					else if ("YSK".equals(islemTipi))
						strSql.append(" AND eb.ban_type_oid in('1','2','3','8') ");
				}
				if (null != spkKararNo && !"".equals(spkKararNo)) {
					strSql.append(" AND eb.CMB_BAN_ADJ_NO = ? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", spkKararNo);
				}
				if (null != banStartDate && !"".equals(banStartDate)) {
					strSql.append(" AND eb.BAN_START_DATE = TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", banStartDate);
				}
			}
			else if (bannedInMember.equals(bannedInMemberNo)) { // just looking into EXCHANGE_BANS table
				strSql.append(" SELECT distinct  inv.registry_no registry_no, ");
				strSql.append("	  CASE    ");
				strSql.append("	  WHEN   eb.mernis is null THEN null ");
				strSql.append("	  WHEN  LENGTH(eb.mernis) > 10 THEN  (SUBSTR(eb.mernis, 1, 2) || '*******' || SUBSTR(eb.mernis,LENGTH(eb.mernis) - 1, LENGTH(eb.mernis))) ");
				strSql.append("    END AS mernis, ");
				strSql.append(" eb.first_name first_name, eb.last_name last_name, eb.title title, ");
				strSql.append(" eb.father_name father_name, eb.mother_name mother_name, ");
				strSql.append(" TO_CHAR (eb.birth_date, 'DD/MM/YYYY') birth_date, ");
				strSql.append(" eb.cmb_ban_adj_no spk_ban_no, isin.isin isin, ");
				strSql.append(" ebs.add_def_ref_no, ");
				strSql.append(" TO_CHAR (eb.ban_start_date, 'DD/MM/YYYY') ban_start_date, ");
				strSql.append(" TO_CHAR (eb.ban_end_date, 'DD/MM/YYYY') ban_end_date, ");
				strSql.append(" eb_type.ban_desc ban_desc, ");
				strSql.append(" eb.TAX_NO tax_no ,inv.TRD_REG_NO trd_reg_no ,TO_CHAR (inv.TRD_REG_DATE, 'DD/MM/YYYY')  trd_reg_date, inv.BIRTH_PLACE birth_place, ");
				strSql.append(" CASE WHEN BAN_TYPE_oıd in ('1','2','3','8') then 'Yasak' else 'Satış Kısıtlı' end ISLEM_TIPI ");
				strSql.append(" FROM investors inv, ");
				strSql.append(" exchange_bans eb, ");
				strSql.append(" exch_banned_secadddefs ebs, ");
				strSql.append(" isins isin, ");
				strSql.append(" isins_mics isin_mic, ");
				strSql.append(" mics mic, ");
				strSql.append(" exchange_ban_types eb_type ");
				strSql.append(" WHERE eb.isin_mic_oid = isin_mic.objid(+) ");
				strSql.append("   AND isin_mic.isin_oid = isin.objid(+) ");
				strSql.append("   AND isin_mic.mic_oid = mic.objid(+) ");
				strSql.append("   AND eb_type.objid = eb.ban_type_oid ");
				strSql.append("   AND eb.objid = ebs.related_exch_ban_oid ");
				strSql.append("   AND eb.record_status = 'A' ");
				strSql.append("   AND ebs.record_status = 'A' ");
				strSql.append("   AND eb_type.record_status = 'A' ");
				strSql.append("   AND isin.record_status(+) = 'A' ");
				strSql.append("   AND isin_mic.record_status(+) = 'A' ");
				strSql.append("   AND mic.record_status(+) = 'A' ");
				strSql.append("   AND ban_type_oıd  not in ('6','7') ");

				if (StringUtils.equals(banType, bannedMember)) {
					strSql.append(" AND eb.OP_STAT ='ON' ");
					strSql.append(" AND eb.BAN_OP_STAT ='Y' ");
				}
				else if (StringUtils.equals(banType, unBannedMember)) {
					strSql.append(" AND eb.OP_STAT = 'KO' ");
					strSql.append(" AND eb.BAN_OP_STAT = 'N' ");
					strSql.append(" AND ebs.ADD_DEF_REF_NO  NOT IN (SELECT USUFRUCT_REF_NO FROM USUFRUCTS ) ");
				}
				if (null != regNo && !"".equals(regNo)) {
					strSql.append(" AND eb.registry_no_oid = inv.objid ");
					strSql.append(" AND inv.record_status = 'A' ");
					strSql.append(" AND inv.registry_no = ? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
				}
				else {
					strSql.append(" AND eb.registry_no_oid = inv.objid(+) ");
					strSql.append(" AND inv.record_status(+) = 'A' ");
				}
				if (StringUtils.isNotBlank(islemTipi)) {
					if ("SK".equals(islemTipi))
						strSql.append(" AND eb.ban_type_oid in('4','5') ");
					else if ("YSK".equals(islemTipi))
						strSql.append(" AND eb.ban_type_oid in('1','2','3','8') ");
				}
				if (null != spkKararNo && !"".equals(spkKararNo)) {
					strSql.append(" AND eb.CMB_BAN_ADJ_NO = ? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", spkKararNo);
				}
				if (null != banStartDate && !"".equals(banStartDate)) {
					strSql.append(" AND eb.BAN_START_DATE = TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", banStartDate);
				}
			}
		}

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
