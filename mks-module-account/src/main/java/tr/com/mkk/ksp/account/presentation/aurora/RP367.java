
package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

public class RP367 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP spOut = new SP();

		if (!StringUtils.isEmpty(bagIn.get("STARTDATE").toString()) && !StringUtils.isEmpty(bagIn.get("ENDDATE").toString()))
			if ((!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(bagIn.get("STARTDATE").toString()), MKKDateTimeUtil.addDays(new MKKDateTime(bagIn.get("ENDDATE").toString()), 1)))) {
				ExceptionHandler.throwCSException("Başlangıç tarihi bitiş tarihinden küçük olmalıdır.");
			}

		int index = 0;

		StringBuilder strSql = new StringBuilder();

		strSql.append("/* RP367 Vekil Bilgi Log Raporu   */ " +
				" SELECT   DECODE (PRL.PRX_LOG_OP_TYPE, 'VG', 'Vekalet Güncelleme', 'SB', 'Sicil Birleştirme', 'VI', 'Vekalet İptal', 'VT', 'Vekalet Tanımlama') ISLEM_TIPI, "
				+
				"MR.MBR_ID  UYE_KODU, " +
				"AIM.MBR_ACC_NO  HESAP_NO, " +
				"INV.REGISTRY_NO  VEKIL_SICIL_NO, " +
				"INV.FIRST_NAME  VEKIL_AD, " +
				"INV.LAST_NAME  VEKIL_SOYAD, " +
				"PRMP.KEY_VALUE  DEGISEN_ALAN, " +
				"PRL.OLD_VALUE  ESKI_DEGER, " +
				"PRL.NEW_VALUE  YENI_DEGER, " +
				"TO_CHAR (PRL.UPDATE_DATE, 'DD/MM/YYYY') ISLEM_TARIHI, " +
				"MBRUSER.MBR_USERCODE KULLANICI_KODU , PRL.UPDATE_DATE TARIHSIRALA " +
				"FROM   PROXY_LOGS prl, " +
				"MEMBERS mr, " +
				"ACCS_IN_MBRS aim, " +
				"INVESTORS inv, " +
				"PROXY_MAPPINGS prmp, " +
				"MBR_USERS mbruser, " +
				"PROXIES pr " +
				"WHERE PRL.RECORD_STATUS = 'A' " +
				"AND MR.RECORD_STATUS = 'A' " +
				"AND aim.RECORD_STATUS = 'A' " +
				"AND prmp.RECORD_STATUS = 'A' " +
				"AND MBRUSER.RECORD_STATUS = 'A' " +
				"AND MR.OBJID = PRL.MBR_ID_OID " +
				"AND AIM.CSD_ACC_ID_OID = PRL.CSD_ACC_ID_OID " +
				"AND AIM.MBR_ID_OID = PRL.MBR_ID_OID " +
				"AND INV.OBJID = PRL.REGISTRY_NO_OID " +
				"AND PRMP.OBJID = PRL.UPDATED_FIELD_OID " +
				"AND MBRUSER.OBJID = PRL.APP_MBR_USERCODE_OID " +
				"AND pr.OBJID = prl.PROXY_OID ");

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	AND MR.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACCOUNT_NO").toString())) {
			strSql.append(" AND AIM.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ACCOUNT_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("THAT_REGISTRY_NO").toString())) {
			strSql.append(" AND PR.F_REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("THAT_REGISTRY_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("PROXY_REGISTRY_NO").toString())) {
			strSql.append(" AND INV.REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("PROXY_REGISTRY_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("STARTDATE").toString())) {
			strSql.append("	AND TO_DATE(PRL.UPDATE_DATE) > = TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("STARTDATE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ENDDATE").toString())) {
			strSql.append("	AND TO_DATE(PRL.UPDATE_DATE) < = TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ENDDATE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("PROCESS_TYPE").toString())) {
			strSql.append(" AND PRL.PRX_LOG_OP_TYPE = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("PROCESS_TYPE").toString());
		}
		if (StringUtils.equals(bagIn.get("PROCESS_TYPE").toString(), AccountConstants.PROXY_OPTYPE_VEKALET_TANIMLAMA)) {
			strSql.append("UNION ALL ");
			strSql.append(" 	SELECT DECODE (PRL.PRX_LOG_OP_TYPE,	 ");
			strSql.append(" 	               'VG', 'Vekalet Güncelleme',	 ");
			strSql.append(" 	               'SB', 'Sicil Birleştirme',	 ");
			strSql.append(" 	               'VI', 'Vekalet İptal',	 ");
			strSql.append(" 	               'VT', 'Vekalet Tanımlama')	 ");
			strSql.append(" 	          ISLEM_TIPI,	 ");
			strSql.append(" 	       MR.MBR_ID UYE_KODU,	 ");
			strSql.append(" 	       AIM.MBR_ACC_NO HESAP_NO,	 ");
			strSql.append(" 	       INV.REGISTRY_NO VEKIL_SICIL_NO,	 ");
			strSql.append(" 	       INV.FIRST_NAME VEKIL_AD,	 ");
			strSql.append(" 	       INV.LAST_NAME VEKIL_SOYAD,	 ");
			strSql.append(" 	       '' DEGISEN_ALAN,	 ");
			strSql.append(" 	       PRL.OLD_VALUE ESKI_DEGER,	 ");
			strSql.append(" 	       PRL.NEW_VALUE YENI_DEGER,	 ");
			strSql.append(" 	       TO_CHAR (PRL.UPDATE_DATE, 'DD/MM/YYYY HH24:MI:SS') ISLEM_TARIHI,	 ");
			strSql.append(" 	       MBRUSER.MBR_USERCODE KULLANICI_KODU,	 ");
			strSql.append(" 	       PRL.UPDATE_DATE TARIHSIRALA	 ");
			strSql.append(" 	  FROM PROXY_LOGS prl,	 ");
			strSql.append(" 	       MEMBERS mr,	 ");
			strSql.append(" 	       ACCS_IN_MBRS aim,	 ");
			strSql.append(" 	       INVESTORS inv,	 ");
			strSql.append(" 	       MBR_USERS mbruser,	 ");
			strSql.append(" 	       PROXIES pr	 ");
			strSql.append(" 	 WHERE     PRL.RECORD_STATUS = 'A'	 ");
			strSql.append(" 	       AND MR.RECORD_STATUS = 'A'	 ");
			strSql.append(" 	       AND aim.RECORD_STATUS = 'A'	 ");
			strSql.append(" 	       AND MBRUSER.RECORD_STATUS = 'A'	 ");
			strSql.append(" 	       AND MR.OBJID = PRL.MBR_ID_OID	 ");
			strSql.append(" 	       AND AIM.CSD_ACC_ID_OID = PRL.CSD_ACC_ID_OID	 ");
			strSql.append(" 	       AND AIM.MBR_ID_OID = PRL.MBR_ID_OID	 ");
			strSql.append(" 	       AND INV.OBJID = PRL.REGISTRY_NO_OID	 ");
			strSql.append(" 	       AND MBRUSER.OBJID = PRL.APP_MBR_USERCODE_OID	 ");
			strSql.append(" 	       AND pr.OBJID = prl.PROXY_OID	 ");

			if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
				strSql.append("	AND MR.MBR_ID = ? ");
				spOut.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
			}

			if (!StringUtils.isEmpty(bagIn.get("ACCOUNT_NO").toString())) {
				strSql.append(" AND AIM.MBR_ACC_NO = ? ");
				spOut.put("PARAMS", index++, "-1", bagIn.get("ACCOUNT_NO").toString());
			}

			if (!StringUtils.isEmpty(bagIn.get("THAT_REGISTRY_NO").toString())) {
				strSql.append(" AND PR.F_REGISTRY_NO = ? ");
				spOut.put("PARAMS", index++, "-1", bagIn.get("THAT_REGISTRY_NO").toString());
			}

			if (!StringUtils.isEmpty(bagIn.get("PROXY_REGISTRY_NO").toString())) {
				strSql.append(" AND INV.REGISTRY_NO = ? ");
				spOut.put("PARAMS", index++, "-1", bagIn.get("PROXY_REGISTRY_NO").toString());
			}

			if (!StringUtils.isEmpty(bagIn.get("STARTDATE").toString())) {
				strSql.append("	AND TO_DATE(PRL.UPDATE_DATE) > = TO_DATE(?, 'YYYYMMDD') ");
				spOut.put("PARAMS", index++, "-1", bagIn.get("STARTDATE").toString());
			}

			if (!StringUtils.isEmpty(bagIn.get("ENDDATE").toString())) {
				strSql.append("	AND TO_DATE(PRL.UPDATE_DATE) < = TO_DATE(?, 'YYYYMMDD') ");
				spOut.put("PARAMS", index++, "-1", bagIn.get("ENDDATE").toString());
			}

			if (!StringUtils.isEmpty(bagIn.get("PROCESS_TYPE").toString())) {
				strSql.append(" AND PRL.PRX_LOG_OP_TYPE = ? ");
				spOut.put("PARAMS", index++, "-1", bagIn.get("PROCESS_TYPE").toString());
			}
		}
		strSql.append("UNION ALL ");

		strSql.append("  SELECT   'Sicil Güncelleme' ISLEM_TIPI, " +
				"MR.MBR_ID UYE_KODU, " +
				"AIM.MBR_ACC_NO HESAP_NO, " +
				"INV.REGISTRY_NO VEKIL_SICIL_NO, " +
				"INV.FIRST_NAME VEKIL_AD, " +
				"INV.LAST_NAME VEKIL_SOYAD, " +
				"INVFMP.VALUE DEGISEN_ALAN, " +
				"INVLG.OLD_VALUE ESKI_DEGER, " +
				"INVLG.NEW_VALUE YENI_DEGER, " +
				"TO_CHAR (INVLG.UPDATE_DATE,'DD/MM/YYYY') || ' ' || INVLG.UPDATE_TIME ISLEM_TARIHI, " +
				"MBRUSER.MBR_USERCODE KULLANICI_KODU, " +
				"INVLG.UPDATE_DATE TARIHSIRALA " +
				"FROM   PROXIES pr, " +
				"INVESTOR_LOGS INVLG, " +
				"MEMBERS mr, " +
				"INV_LOG_FIELD_MAPPINGS invfmp, " +
				"ACCS_IN_MBRS aim, " +
				"INVESTORS inv, " +
				"MBR_USERS mbruser, " +
				"PROXY_ENTRIES prent, " +
				"MESSAGES msg " +
				"WHERE       PR.RECORD_STATUS = 'A' " +
				"AND INVLG.RECORD_STATUS = 'A' " +
				"AND MR.RECORD_STATUS = 'A' " +
				"AND invfmp.RECORD_STATUS = 'A' " +
				"AND aim.RECORD_STATUS = 'A' " +
				"AND inv.RECORD_STATUS = 'A' " +
				"AND MBRUSER.RECORD_STATUS = 'A' " +
				"AND prent.RECORD_STATUS = 'A' " +
				"AND msg.RECORD_STATUS = 'A' " +
				"AND PR.REGISTRY_NO_OID = INVLG.REGISTRY_NO_OID " +
				"AND PR.MBR_ID_OID = MR.OBJID " +
				"AND PR.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID " +
				"AND MR.OBJID = AIM.MBR_ID_OID " +
				"AND INV.OBJID = INVLG.REGISTRY_NO_OID " +
				"AND INVFMP.OBJID = INVLG.UPDATED_FIELD_OID " +
				"AND INVFMP.KEY_CODE IN ('FIRST_NAME', 'LAST_NAME') " +
				"AND INVLG.APP_MBR_USERCODE_OID = MBRUSER.OBJID " +
				"AND prent.PROXY_OID = pr.OBJID  " +
				"AND prent.OP_TYPE = 'GR' " +
				"AND prent.APPROVE_MSG_ID_OID  is not null " +
				"AND prent.APPROVE_MSG_ID_OID = msg.OBJID " +
				"AND TO_DATE(invlg.UPDATE_DATE) > = TO_DATE(msg.RECEIVED_DATE)  ");

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	AND MR.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACCOUNT_NO").toString())) {
			strSql.append(" AND AIM.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ACCOUNT_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("THAT_REGISTRY_NO").toString())) {
			strSql.append(" AND PR.F_REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("THAT_REGISTRY_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("PROXY_REGISTRY_NO").toString())) {
			strSql.append(" AND INV.REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("PROXY_REGISTRY_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("STARTDATE").toString())) {
			strSql.append("	AND TO_DATE(INVLG.UPDATE_DATE) > = TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("STARTDATE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ENDDATE").toString())) {
			strSql.append("	AND TO_DATE(INVLG.UPDATE_DATE) < = TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ENDDATE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("PROCESS_TYPE").toString())) {
			strSql.append(" AND 'SG' = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("PROCESS_TYPE").toString());
		}

		strSql.append(" order by TARIHSIRALA ASC, UYE_KODU ASC, HESAP_NO ASC, VEKIL_SICIL_NO ASC");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
