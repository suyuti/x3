
package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

public class RP366 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP spOut = new SP();

		if (!StringUtils.isEmpty(bagIn.get("STARTDATE").toString()) && !StringUtils.isEmpty(bagIn.get("ENDDATE").toString()))
			if ((!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(bagIn.get("STARTDATE").toString()), MKKDateTimeUtil.addDays(new MKKDateTime(bagIn.get("ENDDATE").toString()), 1)))) {
				ExceptionHandler.throwCSException("Başlangıç tarihi bitiş tarihinden küçük olmalıdır.");
			}

		int index = 0;

		StringBuilder strSql = new StringBuilder();

		strSql.append("/* RP366 Vekil Bilgi Raporu  */ " +
				"SELECT  MR.MBR_ID UYE_KODU, " +
				"AIM.MBR_ACC_NO HESAP_NO, " +
				" INV.FIRST_NAME     VEKIL_AD, " +
				" INV.LAST_NAME       VEKIL_SOYAD, " +
				"INV.REGISTRY_NO VEKIL_SICIL_NO, " +
				"INV.MERNIS VEKIL_TCKN, " +
				"INV.TAX_NO VEKIL_VKN, " +
				"(SELECT LISTAGG (INV.FIRST_NAME || ' ' ||INV.LAST_NAME ||  ' ' || INV.TITLE, ',') " +
				"WITHIN GROUP (ORDER BY INV.FIRST_NAME) " +
				"AS FIRST_NAME " +
				"FROM ACCOUNT_IDENTITIES AI, INVESTORS INV " +
				"WHERE     INV.OBJID = AI.REGISTRY_NO_OID " +
				"AND AI.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID) " +
				"YATIRIMCI_AD_SOYAD_UNVAN, " +
				"PR.C_ACC HESAP_ACIM, " +
				"PR.C_TRADE ALIM_SATIM, " +
				"PR.C_OTHER DIGER, " +
				"TO_CHAR (PR.P_START_DATE, 'DD/MM/YYYY')  VEKALET_BASLANGIC_TARIHI, " +
				"TO_CHAR (PR.P_END_DATE, 'DD/MM/YYYY') VEKALET_BITIS_TARIHI, " +
				"PR.P_DESC ACIKLAMA, " +
				"PR.F_REGISTRY_NO BILDIRILEN_SICIL, " +
				"PR.F_NAME BILDIRILEN_AD, " +
				"PR.F_SURNAME BILDIRILEN_SOYAD, " +
		        "TO_CHAR (PR.DEFINATION_DATE , 'DD/MM/YYYY') ILK_BILDIRIM_TARIHI, " +
				"PR.P_START_DATE TARIHSIRALA, " +
				"(SELECT LISTAGG (INV.REGISTRY_NO, ',') WITHIN GROUP (ORDER BY INV.REGISTRY_NO) AS REGISTRY_NO " +
				"FROM ACCOUNT_IDENTITIES AI, INVESTORS INV " +
				"WHERE INV.OBJID = AI.REGISTRY_NO_OID " +
				"AND AI.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ) YATIRIMCI_SICIL_NO " +
				"FROM   PROXIES pr, " +
				"MEMBERS mr, " +
				"ACCS_IN_MBRS aim, " +
		        "INVESTORS inv " +
				"WHERE       pr.RECORD_STATUS = 'A' " +
				"AND mr.RECORD_STATUS = 'A' " +
				"AND aim.RECORD_STATUS = 'A' " +
				"AND inv.RECORD_STATUS = 'A' " +
				"AND mr.OBJID = PR.MBR_ID_OID " +
				"AND AIM.CSD_ACC_ID_OID = PR.CSD_ACC_ID_OID " +
		        "AND INV.OBJID = PR.REGISTRY_NO_OID ");

		if (!StringUtils.isEmpty(bagIn.get("YATIRIMCI_SICIL_NO").toString())) {
			strSql.append(" AND aim.CSD_ACC_ID_OID in (select ai.CSD_ACC_ID_OID from INVESTORS INV, ACCOUNT_IDENTITIES AI ");
			strSql.append(" WHERE AI.CSD_ACC_ID_OID=aim.CSD_ACC_ID_OID ");
			strSql.append(" AND AI.REGISTRY_NO_OID=INV.OBJID ");
			strSql.append(" AND INV.REGISTRY_NO= ? )");
			spOut.put("PARAMS", index++, "-1", bagIn.get("YATIRIMCI_SICIL_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	AND MR.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACCOUNT_NO").toString())) {
			strSql.append(" AND AIM.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ACCOUNT_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("PROXY_REGISTRY_NO").toString())) {
			strSql.append(" AND INV.REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("PROXY_REGISTRY_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("PROXY_TCKN").toString())) {
			strSql.append(" AND INV.MERNIS = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("PROXY_TCKN").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("PROXY_VKN").toString())) {
			strSql.append("	AND INV.TAX_NO = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("PROXY_VKN").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("PROXY_NAME").toString())) {
			strSql.append("	AND INV.FIRST_NAME = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("PROXY_NAME").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("PROXY_SURNAME").toString())) {
			strSql.append("	AND INV.LAST_NAME = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("PROXY_SURNAME").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SUBJECT").toString())) {

			if (bagIn.get("SUBJECT").toString().equals("1")) {
				strSql.append("	AND PR.C_ACC = ? ");
			}
			else if (bagIn.get("SUBJECT").toString().equals("2")) {
				strSql.append("	AND PR.C_TRADE = ? ");
			}
			else {
				strSql.append("	AND PR.C_OTHER = ? ");
			}
			spOut.put("PARAMS", index++, "-1", KSPConstants.EVET);
		}

		if (!StringUtils.isEmpty(bagIn.get("STARTDATE").toString())) {
			strSql.append("	AND TO_DATE(PR.P_START_DATE) = TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("STARTDATE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ENDDATE").toString())) {
			strSql.append("	AND TO_DATE(PR.P_END_DATE) = TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ENDDATE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("BIL_TARIH1").toString())) {
			strSql.append("	AND TRUNC(PR.DEFINATION_DATE) >= TRUNC(TO_DATE(?, 'YYYYMMDD')) ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("BIL_TARIH1").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("BIL_TARIH2").toString())) {
			strSql.append("	AND TRUNC(PR.DEFINATION_DATE) <= TRUNC(TO_DATE(?, 'YYYYMMDD')) ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("BIL_TARIH2").toString());

		}

		if (!StringUtils.isEmpty(bagIn.get("EXPLANATION").toString())) {
			strSql.append(" AND PR.P_DESC = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("EXPLANATION").toString());
		}
		strSql.append(" order by VEKIL_SICIL_NO ASC, HESAP_NO ASC, UYE_KODU ASC, TARIHSIRALA ASC");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}