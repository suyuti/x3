package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP260_1 extends AbstractReport {
	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();

		String summarizedReport = "SUMMARIZED";
		String bannedInMemberYes = "YES";
		String bannedInMemberNo = "NO";

		String mbrId = bagIn.get("MBR_ID").toString();
		String regNo = bagIn.get("REGISTRY_NO").toString();
		String islemTipi = bagIn.get("ISLEM_TIPI").toString();
		String reportDetailType = bagIn.get("DETAIL_TYPE").toString();
		String bannedInMember = bagIn.get("BANNED_IN_MEMBER").toString();
		StringBuilder strSql = new StringBuilder();
		if (reportDetailType.equals(summarizedReport)) {
			if (bannedInMember.equals(bannedInMemberYes)) { // here detailed and summarized reports have different kind of 
				strSql.append(" SELECT   inv.registry_no registry_no, ");
				strSql.append("	  CASE    ");
				strSql.append("	  WHEN   eb.mernis is null THEN null ");
				strSql.append("	  WHEN  LENGTH(eb.mernis) > 10 THEN  (SUBSTR(eb.mernis, 1, 2) || '*******' || SUBSTR(eb.mernis,LENGTH(eb.mernis) - 1, LENGTH(eb.mernis))) ");
				strSql.append("    END  AS mernis, ");
				strSql.append(" eb.first_name first_name, eb.last_name last_name, eb.title title, ");
				strSql.append(" eb.father_name father_name, eb.mother_name mother_name, ");
				strSql.append(" TO_CHAR (eb.birth_date, 'DD/MM/YYYY') birth_date, ");
				strSql.append(" TO_CHAR(MAX (eb.ban_end_date), 'DD/MM/YYYY') ban_end_date, ");
				strSql.append(" inv.TAX_NO tax_no ,inv.TRD_REG_NO trd_reg_no ,TO_CHAR (inv.TRD_REG_DATE, 'DD/MM/YYYY')  trd_reg_date, inv.BIRTH_PLACE birth_place, ");
				strSql.append(" CASE WHEN BAN_TYPE_oıd in ('1','2','3','8') then 'Yasak' else 'Satış Kısıtlı' end ISLEM_TIPI ");
				strSql.append(" FROM members mem, ");
				strSql.append(" accs_in_mbrs accmbr, ");
				strSql.append(" investors inv, ");
				strSql.append(" exchange_bans eb, ");
				strSql.append(" account_identities acc_id, ");
				strSql.append(" accounts acc, ");
				strSql.append(" isins isin, ");
				strSql.append(" isins_mics isin_mic, ");
				strSql.append(" mics mic ");
				strSql.append(" WHERE eb.registry_no_oid = inv.objid(+) ");
				strSql.append("   AND inv.objid = acc_id.registry_no_oid(+) ");
				strSql.append("   AND acc.objid(+) = acc_id.csd_acc_id_oid ");
				strSql.append("   AND accmbr.csd_acc_id_oid(+) = acc.objid ");
				strSql.append("   AND accmbr.mbr_id_oid = mem.objid(+) ");
				strSql.append("   AND eb.isin_mic_oid = isin_mic.objid(+) ");
				strSql.append("   AND isin_mic.isin_oid = isin.objid(+) ");
				strSql.append("   AND isin_mic.mic_oid = mic.objid(+) ");
				strSql.append("   AND eb.record_status = 'A' ");
				strSql.append("   AND mem.record_status(+) = 'A' ");
				strSql.append("   AND inv.record_status(+) = 'A' ");
				strSql.append("   AND accmbr.record_status(+) = 'A' ");
				strSql.append("   AND acc_id.record_status(+) = 'A' ");
				strSql.append("   AND eb.OP_STAT ='ON' ");
				strSql.append("   AND eb.BAN_OP_STAT ='Y' ");
				strSql.append("   AND ban_type_oıd  not in ('6','7') ");
				if (null != mbrId && !"".equals(mbrId)) {
					strSql.append(" AND mem.mbr_id = ? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
				}
				if (null != regNo && !"".equals(regNo)) {
					strSql.append(" AND inv.registry_no = ? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
				}
				if (StringUtils.isNotBlank(islemTipi)) {
					if ("SK".equals(islemTipi))
						strSql.append(" AND eb.ban_type_oid in('4','5') ");
					else if ("YSK".equals(islemTipi))
						strSql.append(" AND eb.ban_type_oid in('1','2','3','8') ");
				}
				strSql.append(
						" GROUP BY  inv.registry_no,eb.mernis,eb.first_name,eb.last_name,eb.title,eb.father_name,eb.mother_name,eb.birth_date,inv.tax_no,inv.trd_reg_no,inv.trd_reg_date,inv.birth_place,CASE WHEN BAN_TYPE_oıd in ('1','2','3','8') then 'Yasak' else 'Satış Kısıtlı' end ");
			}
			else if (bannedInMember.equals(bannedInMemberNo)) { // just looking
																// into
																// EXCHANGE_BANS
																// table
				strSql.append(" SELECT   inv.registry_no registry_no,  ");
				strSql.append("	  CASE    ");
				strSql.append("	  WHEN   eb.mernis is null THEN null ");
				strSql.append("	  WHEN  LENGTH(eb.mernis) > 10 THEN (SUBSTR(eb.mernis, 1, 2) || '*******' || SUBSTR(eb.mernis,LENGTH(eb.mernis) - 1, LENGTH(eb.mernis))) ");
				strSql.append("    END  AS mernis, ");
				strSql.append(" eb.first_name first_name, eb.last_name last_name, eb.title title, ");
				strSql.append(" eb.father_name father_name, eb.mother_name mother_name, ");
				strSql.append(" TO_CHAR (eb.birth_date, 'DD/MM/YYYY') birth_date, ");
				strSql.append(" TO_CHAR(MAX (eb.ban_end_date), 'DD/MM/YYYY') ban_end_date, ");
				strSql.append(" eb.TAX_NO tax_no ,inv.TRD_REG_NO trd_reg_no ,TO_CHAR (inv.TRD_REG_DATE, 'DD/MM/YYYY')  trd_reg_date, inv.BIRTH_PLACE birth_place, ");
				strSql.append(" CASE WHEN BAN_TYPE_oıd in ('1','2','3','8') then 'Yasak' else 'Satış Kısıtlı' end ISLEM_TIPI ");
				strSql.append(" FROM investors inv, ");
				strSql.append(" exchange_bans eb, ");
				strSql.append(" isins isin, ");
				strSql.append(" isins_mics isin_mic, ");
				strSql.append(" mics mic ");
				strSql.append(" WHERE eb.registry_no_oid = inv.objid(+) ");
				strSql.append("   AND eb.isin_mic_oid = isin_mic.objid(+) ");
				strSql.append("   AND isin_mic.isin_oid = isin.objid(+) ");
				strSql.append("   AND isin_mic.mic_oid = mic.objid(+) ");
				strSql.append("   AND eb.record_status = 'A' ");
				strSql.append("   AND inv.record_status(+) = 'A' ");
				strSql.append("   AND isin.record_status(+) = 'A' ");
				strSql.append("   AND isin_mic.record_status(+) = 'A' ");
				strSql.append("   AND mic.record_status(+) = 'A' ");
				strSql.append("   AND eb.OP_STAT ='ON' ");
				strSql.append("   AND eb.BAN_OP_STAT ='Y' ");
				strSql.append("   AND ban_type_oıd  not in ('6','7') ");
				if (null != regNo && !"".equals(regNo)) {
					strSql.append(" AND inv.registry_no = ? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
				}
				if (StringUtils.isNotBlank(islemTipi)) {
					if ("SK".equals(islemTipi))
						strSql.append(" AND eb.ban_type_oid in('4','5') ");
					else if ("YSK".equals(islemTipi))
						strSql.append(" AND eb.ban_type_oid in('1','2','3','8') ");
				}
				strSql.append(
						" GROUP BY  inv.registry_no,eb.mernis,eb.first_name,eb.last_name,eb.title,eb.father_name,eb.mother_name,eb.birth_date,eb.tax_no,inv.trd_reg_no,inv.trd_reg_date,inv.birth_place,CASE WHEN BAN_TYPE_oıd in ('1','2','3','8') then 'Yasak' else 'Satış Kısıtlı' end ");
			}
		}

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
