package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author vdogan Yasak Loglarını getiren rapor EXCHANGE_BAN, EXCHANGE_BAN_LOGS,
 *         EXCAHNGE_BAN_UPDATES tablolarından oluşmakta, Yasak Girişinde
 *         EXCHANGE_BAN, EXCHANGE_BAN_LOGS tablolarına Yasak Güncellemesinde
 *         EXCHANGE_BAN, EXCHANGE_BAN_LOGS, EXCHANGE_BAN_UPDATES tablolarına
 *         Yasak Kaldırmada EXCHANGE_BAN, EXCHANGE_BAN_LOGS,
 *         EXCHANGE_BAN_UPDATES tablolarına atmakta
 */
public class RP266 extends AbstractReport {
	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();

		StringBuilder strSql = new StringBuilder();

		// ekrandan gelen kullanıcı tarafından girilen parametreler
		String regNo = bagIn.get("REG_NO").toString();
		String spkKararNo = bagIn.get("KARAR_NO").toString();
		String tcKimlikNo = bagIn.get("TC_NO").toString();
		String ad = bagIn.get("AD").toString();
		String soyad = bagIn.get("SOYAD").toString();
		String unvan = bagIn.get("UNVAN").toString();
		String basTar = bagIn.get("BAS_TAR").toString();
		String bitTar = bagIn.get("BIT_TAR").toString();

		String whereTest = "";
		String fromTest = "";

		if (bagIn.get("IS_TEST_USER").toBoolean()) {
			whereTest += " and mbr.mbr_id = '" + bagIn.get("MEMBER_TEST").toString() + "'";
			whereTest += " and ai.registry_no_oid = inv.objid";
			whereTest += " and aim.mbr_id_oid = mbr.objid";
			whereTest += " and aim.csd_acc_id_oid = ai.csd_acc_id_oid";
			whereTest += " and mbr.record_status = 'A'";
			whereTest += " and aim.record_status = 'A'";
			whereTest += " and ai.record_status = 'A'";
			fromTest += " ,members mbr, account_identities ai, accs_in_mbrs aim ";
		}

		strSql.append("/*RP266*/ SELECT ISLEM_TIPI,TARIH,TO_CHAR(C_DATE,'hh24:mi:ss') SAAT,ISLEM_REFERANS,SICILNO,SPK_KARAR_NO,BAS_TARIH,");
		strSql.append(
				" BIT_TARIH,AD,SOYAD,UNVAN,nvl(ISIN,'') ISIN,nvl(ISIN_ACIKLAMA,'') ISIN_ACIKLAMA,GIREN_KUL,ONAYLAYAN_KUL,ALAN,ESKI_DEGER,YENI_DEGER,BAN_NO,C_DATE,TCNO,SORGU_TARIH");
		strSql.append(" FROM (");
		strSql.append(" SELECT  mf.func_desc AS islem_tipi,");
		strSql.append(" TO_CHAR (m.preparation_date, 'dd/MM/yyyy') AS tarih,");
		strSql.append(" inv.registry_no sicilno, m.message_id islem_referans,");
		strSql.append(" ex.cmb_ban_adj_no spk_karar_no,");
		strSql.append(" TO_CHAR (ex.ban_start_date, 'dd/MM/yyyy') AS bas_tarih,");
		strSql.append(" TO_CHAR (ex.ban_end_date, 'dd/MM/yyyy') AS bit_tarih,");
		strSql.append(" ex.first_name ad, ex.last_name soyad, ex.title unvan,isn.isin ISIN, isn.isin_desc ISIN_ACIKLAMA,");
		strSql.append(" DECODE (el.new_value,'ON','','KO', '',mu.mbr_usercode) AS giren_kul,");
		strSql.append(" DECODE (el.new_value,'ON', mu.mbr_usercode,'KO', mu.mbr_usercode,'') AS onaylayan_kul,");
		strSql.append(
				" elm.key_value alan, DECODE(el.old_value,'GR','Giriş','ON','Onay','KO','Kaldırma Onay','IP','İptal','KI','Kaldırma İptal','Y','Yasaklı','N','Yasaklı Değil',el.old_value) eski_deger,");
		strSql.append(
				" DECODE(el.new_value,'GR','Giriş','ON','Onay','KO','Kaldırma Onay','IP','İptal','KI','Kaldırma İptal','Y','Yasaklı','N','Yasaklı Değil',el.new_value) yeni_deger, el.exch_ban_oid ban_no,el.CREATION_DATE c_date,ex.MERNIS tcno,m.preparation_date sorgu_tarih");
		strSql.append(
				" FROM exchange_bans ex,exchange_ban_logs el,investors inv,messages m,msg_functions mf,mbr_users mu,exch_ban_log_field_mappings elm,isins_mics im, isins isn");
		strSql.append(fromTest);
		strSql.append(" WHERE ex.objid = el.exch_ban_oid");
		strSql.append(" AND inv.objid(+) = ex.registry_no_oid");
		strSql.append(" AND m.objid = el.msg_id_oid");
		strSql.append(" AND mu.objid = m.sdr_usercode_oid");
		strSql.append(" AND el.updated_field_oid = elm.objid");
		strSql.append(" AND m.msg_function_oid = mf.objid");
		strSql.append(" AND el.new_value IN ('GR', 'ON')");
		strSql.append(" AND ex.OP_STAT in ('ON','KO')");
		strSql.append(" AND ex.record_status = 'A'");
		strSql.append(" AND el.record_status = 'A'");
		strSql.append(" AND inv.record_status(+) = 'A'");
		strSql.append(" AND im.isin_oid = isn.objid(+)");
		strSql.append(" AND isn.record_status(+) = 'A'");
		strSql.append(" AND ex.isin_mic_oid = im.objid(+)");
		strSql.append(" AND im.record_status(+) = 'A'");
		strSql.append(" AND m.record_status = 'A'");
		strSql.append(" AND mu.record_status = 'A'");
		strSql.append(" AND mf.record_status = 'A'");
		strSql.append(" AND elm.record_status = 'A'");
		strSql.append(whereTest);
		strSql.append(" UNION ALL");
		strSql.append(" SELECT DECODE (NVL (ep.app_cnl_msg_id_oid, ''),'', mf.func_desc,mf2.func_desc) AS islem_tipi,");
		strSql.append(
				" DECODE (NVL (ep.app_cnl_msg_id_oid, ''),'', TO_CHAR (m.preparation_date, 'dd/MM/yyyy'),TO_CHAR (m2.preparation_date, 'dd/MM/yyyy')) AS tarih,");
		strSql.append(" inv.registry_no sicilno,DECODE (NVL (ep.app_cnl_msg_id_oid, ''),'', m.message_id,m2.message_id) islem_referans,");
		strSql.append(" ex.cmb_ban_adj_no spk_karar_no,TO_CHAR (ex.ban_start_date, 'dd/MM/yyyy') AS bas_tarih,");
		strSql.append(
				" TO_CHAR (ex.ban_end_date, 'dd/MM/yyyy') AS bit_tarih,ex.first_name ad, ex.last_name soyad, ex.title unvan,isn.isin isin, isn.isin_desc isin_aciklama,");
		strSql.append(" DECODE (NVL (ep.entry_msg_id_oid, ''),m.objid, mu.mbr_usercode,'') AS giren_kul,");
		strSql.append(" DECODE (NVL (ep.app_cnl_msg_id_oid, ''),m2.objid, mu2.mbr_usercode,'') AS onaylayan_kul,");
		strSql.append(
				" elm.key_value alan, DECODE(el.old_value,'GR','Giriş','ON','Onay','KO','Kaldırma Onay','IP','İptal','KI','Kaldırma İptal','Y','Yasaklı','N','Yasaklı Değil',el.old_value) eski_deger,DECODE(el.new_value,'GR','Giriş','ON','Onay','KO','Kaldırma Onay','IP','İptal','KI','Kaldırma İptal','Y','Yasaklı','N','Yasaklı Değil',el.new_value) yeni_deger, el.exch_ban_oid ban_no,");
		strSql.append(
				" el.CREATION_DATE c_date,ex.MERNIS tcno,DECODE (NVL (ep.app_cnl_msg_id_oid, ''),'', m.preparation_date,m2.preparation_date) sorgu_tarih");
		strSql.append(
				" FROM exchange_bans ex,exchange_ban_updates ep,exchange_ban_logs el,investors inv,messages m,messages m2,isins_mics im,isins isn,");
		strSql.append(" msg_functions mf,msg_functions mf2,mbr_users mu,mbr_users mu2,exch_ban_log_field_mappings elm");
		strSql.append(fromTest);
		strSql.append(" WHERE ex.objid = ep.ban_no_oid");
		strSql.append(" AND ex.objid = el.exch_ban_oid");
		strSql.append(" AND ep.app_cnl_msg_id_oid = el.msg_id_oid");
		strSql.append(" AND inv.objid(+) = ex.registry_no_oid");
		strSql.append(" AND m.objid = ep.entry_msg_id_oid");
		strSql.append(" AND m2.objid = ep.app_cnl_msg_id_oid");
		strSql.append(" AND mu.objid = m.sdr_usercode_oid");
		strSql.append(" AND mu2.objid = m2.sdr_usercode_oid");
		strSql.append(" AND el.updated_field_oid = elm.objid");
		strSql.append(" AND m.msg_function_oid = mf.objid");
		strSql.append(" AND m2.msg_function_oid = mf2.objid");
		strSql.append(" AND el.new_value NOT IN ('GR', 'ON')");
		strSql.append(" AND ex.OP_STAT in ('ON','KO')");
		strSql.append(" AND ex.record_status = 'A'");
		strSql.append(" AND ep.record_status = 'A'");
		strSql.append(" AND el.record_status = 'A'");
		strSql.append(" AND im.isin_oid = isn.objid(+)");
		strSql.append(" AND isn.record_status(+) = 'A'");
		strSql.append(" AND ex.isin_mic_oid = im.objid(+)");
		strSql.append(" AND im.record_status(+) = 'A'");
		strSql.append(" AND inv.record_status(+) = 'A'");
		strSql.append(" AND m.record_status = 'A'");
		strSql.append(" AND mu.record_status = 'A'");
		strSql.append(" AND mf.record_status = 'A'");
		strSql.append(" AND m2.record_status = 'A'");
		strSql.append(" AND mu2.record_status = 'A'");
		strSql.append(" AND mf2.record_status = 'A'");
		strSql.append(" AND elm.record_status = 'A'");
		strSql.append(whereTest);
		strSql.append(" ) log_sorgu where ");

		if (null != regNo && !"".equals(regNo)) {
			strSql.append(" log_sorgu.SICILNO = ? and ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
		}

		if (null != spkKararNo && !"".equals(spkKararNo)) {
			strSql.append(" log_sorgu.SPK_KARAR_NO = ? and ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", spkKararNo);
		}

		if (null != tcKimlikNo && !"".equals(tcKimlikNo)) {
			strSql.append(" log_sorgu.TCNO = ? and ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", tcKimlikNo);
		}

		if (null != ad && !"".equals(ad)) {
			strSql.append(" log_sorgu.AD like ?||'%' and");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ad);
		}

		if (null != soyad && !"".equals(soyad)) {
			strSql.append(" log_sorgu.SOYAD like ?||'%' and ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", soyad);
		}

		if (null != unvan && !"".equals(unvan)) {
			strSql.append(" log_sorgu.UNVAN like ?||'%' and ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", unvan);
		}

		if (null != basTar && !"".equals(basTar) && null != bitTar && !"".equals(bitTar)) {
			strSql.append(" log_sorgu.SORGU_TARIH between to_date(?,'yyyymmdd') and to_date(?,'yyyymmdd')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", basTar);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bitTar);
		}

		strSql.append(" order by c_date ASC");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}