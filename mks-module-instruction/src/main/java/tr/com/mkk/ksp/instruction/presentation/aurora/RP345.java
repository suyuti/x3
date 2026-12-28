package tr.com.mkk.ksp.instruction.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP345 extends AbstractReport {

	public SP generateDWSQLString(CSBag bagIn) throws Exception {

		String islemTarihi = bagIn.get("TARIH").toString();// zorunlu
		String isin_mic_oid = bagIn.get("ISIN").toString();// ops
		String mbr_id_oid = bagIn.get("IHRACCI_UYE").toString();// ops
		int index = 0;
		SP sqlSp = new SP();
		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT                                      						                                    ");
		strSql.append("       TO_DATE (date_oid, 'yyyymmdd') TARIH ,                                                            ");
		strSql.append("       im.ihr_mbr_id as IHRACCI_UYE_KODU ,                                                               ");
		strSql.append("       im.isin as ISIN ,                                                                                 ");
		strSql.append("       im.isin_desc ISIN_ACIKLAMA  ,                                                                     ");
		strSql.append("       COUNT (DISTINCT (NVL (ai.inv_oid, b.acc_match_code))) YATIRIMCI_SAYISI ,                          ");
		strSql.append("       (DECODE (                                                                                         ");
		strSql.append("           TO_DATE (date_oid, 'yyyymmdd'),                                                               ");
		strSql.append("           TO_DATE (?, 'yyyymmdd'),                                                                      ");
		strSql.append("           (SELECT   TO_CHAR(MIN (commit_time),'dd/mm/yyyy hh24:mi:ss')                                  ");
		strSql.append("              FROM   ( (  SELECT   DECODE (cscn$,                                                        ");
		strSql.append("                                           (SELECT   MAX (cscn$)                                         ");
		strSql.append("                                              FROM   vera_cdc.balances_ct                                ");
		strSql.append("                                             WHERE   operation$ <> 'D'),                                 ");
		strSql.append("                                           MAX (commit_timestamp$),                                      ");
		strSql.append("                                           MAX (commit_timestamp$))                                      ");
		strSql.append("                                      commit_time                                                        ");
		strSql.append("                            FROM   vera_cdc.balances_ct                                                  ");
		strSql.append("                           WHERE   cscn$ IN                                                              ");
		strSql.append("                                         (SELECT   /*+ index(ab GI_LCCRC_02) */  MAX (ct_new_scn)        ");
		strSql.append("                                            FROM   vera.log_cdc_ct_record_counts ab                      ");
		strSql.append("                                           WHERE   date_oid = TO_NUMBER(?)                               ");
		strSql.append("                                                   AND table_oid = 340)                                  ");
		strSql.append("                        GROUP BY   cscn$)                                                                ");
		strSql.append("                      UNION ALL                                                                          ");
		strSql.append("                      (SELECT   DECODE (                                                                 ");
		strSql.append("                                     cscn$,                                                              ");
		strSql.append("                                     (SELECT   MAX (cscn$)                                               ");
		strSql.append("                                        FROM   vera_cdc.account_identities_ct),                          ");
		strSql.append("                                     MAX (commit_timestamp$),                                            ");
		strSql.append("                                     MAX (commit_timestamp$)                                             ");
		strSql.append("                                  )                                                                      ");
		strSql.append("                                     commit_time                                                         ");
		strSql.append("                           FROM   vera_cdc.account_identities_ct                                         ");
		strSql.append("                          WHERE   cscn$ IN                                                               ");
		strSql.append("                                        (SELECT   /*+ index(ab GI_LCCRC_02)  */ MAX (ct_new_scn)         ");
		strSql.append("                                           FROM   vera.log_cdc_ct_record_counts ab                       ");
		strSql.append("                                          WHERE   date_oid = TO_NUMBER(?)                                ");
		strSql.append("                                                  AND table_oid = 240)                                   ");
		strSql.append("                       GROUP BY   cscn$))),                                                              ");
		strSql.append("              TO_CHAR (TO_DATE (date_oid, 'yyyymmdd'), 'dd/mm/yyyy')                                     ");
		strSql.append("              || ' '                                                                                     ");
		strSql.append("              || '23:59:59'                                                                           	");
		strSql.append("        ))                                                                                               ");
		strSql.append("          TARIH_SAAT                                                                                     ");
		strSql.append(" FROM   vera.balances_acc b, vera.isins_mics im, vera.ACCOUNT_IDENTITiES ai                              ");
		strSql.append(" WHERE  b.date_oid = ?                							                                        ");
		strSql.append("       AND b.isin_mic_oid = im.isin_mic_oid                                                              ");
		if (StringUtils.isNotBlank(isin_mic_oid))
			strSql.append("       AND b.isin_mic_oid= ?                               	                                        ");

		if (StringUtils.isNotBlank(mbr_id_oid))
			strSql.append("       AND b.ihr_mbr_oid= ?				         		                                            ");

		strSql.append("       AND im.priv_placement_flag = 'E'                                                                  ");
		strSql.append("       AND balance_acc_owner > 0                                                                         ");
		strSql.append("       AND b.acc_oid = ai.acc_oid(+)                                                                     ");
		strSql.append("       AND ai.RECORD_STATUS(+) = 'A'                                                                     ");
		strSql.append("       AND im.record_Status = 'A'                                                                        ");
		strSql.append("       AND IM.SEC_CLASS_CODE='OST'                                                                       ");
		strSql.append("       AND ai.qualification_stat ='N'                                                                    ");
		strSql.append(" GROUP BY   TO_DATE (date_oid, 'yyyymmdd'),                                                              ");
		strSql.append("       im.ihr_mbr_id,                                                                                    ");
		strSql.append("       im.isin,                                                                                          ");
		strSql.append("       im.isin_desc    order by im.ihr_mbr_id , im.isin                                                  ");

		String todayStr = new MKKDateTime(true).toDateString();
		sqlSp.put("PARAMS", index++, "-1", todayStr);
		sqlSp.put("PARAMS", index++, "-1", todayStr);
		sqlSp.put("PARAMS", index++, "-1", todayStr);
		sqlSp.put("PARAMS", index++, "-1", islemTarihi);

		if (StringUtils.isNotBlank(isin_mic_oid))
			sqlSp.put("PARAMS", index++, "-1", isin_mic_oid);

		if (StringUtils.isNotBlank(mbr_id_oid))
			sqlSp.put("PARAMS", index++, "-1", mbr_id_oid);

		sqlSp.put("SQL_STR", strSql.toString());

		return sqlSp;
	}
}
