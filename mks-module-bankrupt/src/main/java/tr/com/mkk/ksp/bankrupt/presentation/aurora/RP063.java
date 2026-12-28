
package tr.com.mkk.ksp.bankrupt.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP063 extends AbstractReport {

	@Override
	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();
		int index = 0;

		StringBuilder queryBuilder = new StringBuilder();

		queryBuilder.append("    SELECT     /* RP063 Iflas Eden Yatirimci Raporu */ ");
		queryBuilder.append("               TO_CHAR (BANKRUPTS.NOTIF_DATE, 'DD/MM/YYYY') as IFLAS_KARAR_TARIHI, ");
		queryBuilder.append("               INVESTORS.REGISTRY_NO as SICIL_NUMARASI, ");
		queryBuilder.append("               INVESTORS.FIRST_NAME as AD, ");
		queryBuilder.append("               INVESTORS.LAST_NAME as SOYAD, ");
		queryBuilder.append("               INVESTORS.TITLE as UNVAN, ");
		queryBuilder.append("               MEMBERS.MBR_ID as UYE_KODU, ");
		queryBuilder.append("               BANKRUPTS.QUALIFIED_INSTITUTION AS BILDIREN_KURUM, ");
		queryBuilder.append("               ACCS_IN_MBRS.MBR_ACC_NO as HESAP_NUMARASI, ");
		queryBuilder.append("               ACCOUNT_IDENTITIES.PARTNER_PCT as HESAP_ORTAKLIK, ");
		queryBuilder.append("               BANKRUPTS.BANKRUPT_CLOSURE_REF_NO as IFLAS_KAPAMA_IPTALI_REF_NO, ");
		queryBuilder.append("               DECODE  (bankrupts.op_stat, ");
		queryBuilder.append("                               'GN', 'İFLAS GİRİŞ','ON', 'İFLAS ONAY','IN', 'İFLAS İPTAL', ");
		queryBuilder.append("                               'GR', 'İFLAS KALDIRMA GİRİŞ','IR', 'İFLAS KALDIRMA İPTAL','OR', 'İFLAS KALDIRMA ONAY','RN', 'KALDIRILAN İFLAS', ");
		queryBuilder.append("                               'KR', 'İFLAS KAPAMA GİRİŞ', 'KI','İFLAS KAPAMA İPTAL', 'KO', 'İFLAS KAPAMA ONAY', 'KN', 'KAPANAN İFLAS', ");
		queryBuilder.append("                               'KP','İFLAS KAPAMA İPTAL GİRİŞ','KM', 'İFLAS KAPAMA İPTALİNİN İPTALİ', 'KS', 'İFLAS KAPAMA İPTAL ONAY','' ");
		queryBuilder.append("                       ) AS DURUM, ");
		queryBuilder.append("               BANKRUPTS.COURT_NAME as MAHKEME_ADI, ");
		queryBuilder.append("               BANKRUPTS.CANCEL_CLOSURE_SENTENCE_NO as IFLAS_KAPAMA_IPTALI_KARAR_NO, ");
		queryBuilder.append("               BANKRUPTS.SENTENCE_NO as IFLAS_KARAR_NO, ");
		queryBuilder.append("               BANKRUPTS.BANKRUPT_BUREAU as IFLAS_DAIRESI, ");
		queryBuilder.append("               BANKRUPTS.CANCEL_CLOSURE_COMMENT as IFLAS_KAPAMA_IPTALI_ACIKLAMA, ");
		queryBuilder.append("               BANKRUPTS.BANKRUPT_FILE_NAME as IFLAS_DOSYA_NO, ");
		queryBuilder.append("               BANKRUPTS.EKLEYEN_KULLANICI as ISLEM_YAPAN, ");
		queryBuilder.append("               BANKRUPTS.BANKRUPT_REF_NO as IFLAS_REFERANS_NO, ");
		queryBuilder.append("               TO_CHAR(BANKRUPTS.CREATION_DATE, 'DD/MM/YYYY HH24:MI:SS') as MKK_ISLEM_TARIHI, ");
		queryBuilder.append("               BANKRUPTS.BANKRUPT_COMMENT AS ACIKLAMA, ");
		queryBuilder.append("               BANKRUPTS.QUALIFIED_INSTITUTION_NO as IFLAS_KAPAMA_BILDIREN_KURUM_NO ");
		queryBuilder.append("      FROM     BANKRUPTS, INVESTORS, ACCOUNT_IDENTITIES, ACCS_IN_MBRS, MEMBERS ");
		queryBuilder.append("     WHERE     BANKRUPTS.RECORD_STATUS = 'A' ");
		queryBuilder.append("       AND     INVESTORS.RECORD_STATUS = 'A' ");
		queryBuilder.append("       AND     ACCOUNT_IDENTITIES.RECORD_STATUS(+) = 'A'");
		queryBuilder.append("       AND     ACCS_IN_MBRS.RECORD_STATUS(+) = 'A' ");
		queryBuilder.append("       AND     MEMBERS.RECORD_STATUS(+) = 'A' ");
		queryBuilder.append("       AND     INVESTORS.OBJID = BANKRUPTS.INV_REG_NO_OID ");
		queryBuilder.append("       AND     ACCOUNT_IDENTITIES.REGISTRY_NO_OID(+) = BANKRUPTS.INV_REG_NO_OID ");
		queryBuilder.append("       AND     ACCS_IN_MBRS.CSD_ACC_ID_OID(+) = ACCOUNT_IDENTITIES.CSD_ACC_ID_OID ");
		queryBuilder.append("       AND     MEMBERS.OBJID(+) = ACCS_IN_MBRS.MBR_ID_OID");
		queryBuilder.append("       AND     TO_CHAR(BANKRUPTS.CREATION_DATE,'YYYYMMDD') BETWEEN NVL(?,'00010101') AND NVL(?,'99991231')");
		queryBuilder.append("       AND     BANKRUPTS.OP_STAT LIKE NVL(?,'%') ");


		if (!bagIn.get("USER_CREATED").toString().equals("")) {
			queryBuilder.append("   AND     BANKRUPTS.EKLEYEN_KULLANICI LIKE NVL(?,'%') ");
		}

		queryBuilder.append("       AND     BANKRUPTS.BANKRUPT_REF_NO LIKE NVL(?,'%') ");

		if (!bagIn.get("MBR_ID").toString().equals("")) {
			queryBuilder.append("   AND     MEMBERS.MBR_ID  = ? ");
		}

		queryBuilder.append("       AND     INVESTORS.REGISTRY_NO LIKE NVL(?,'%') ");
		queryBuilder.append("       AND     BANKRUPTS.NOTIF_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') ");
		queryBuilder.append("       AND     TO_DATE(NVL(?,'99991231'),'YYYYMMDD') ");
		queryBuilder.append("       AND     ACCS_IN_MBRS.MBR_ID_OID = BANKRUPTS.MBR_ID_OID");

		queryBuilder.append("  ORDER BY     BANKRUPTS.CREATION_DATE DESC ");

		spOut.put("SQL_STR", queryBuilder.toString());

		spOut.put("PARAMS", index, "-1", bagIn.get("START_DATE").toString());
		index++;

		spOut.put("PARAMS", index, "-1", bagIn.get("END_DATE").toString());
		index++;

		spOut.put("PARAMS", index, "-1", bagIn.get("OP_STAT").toString());
		index++;

		if (!bagIn.get("USER_CREATED").toString().equals("")) {
			spOut.put("PARAMS", index, "-1", bagIn.get("USER_CREATED").toString());
			index++;
		}

		spOut.put("PARAMS", index, "-1", bagIn.get("BANKRUPT_REF_NO").toString());
		index++;

		if (!bagIn.get("MBR_ID").toString().equals("")) {
			spOut.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}

		spOut.put("PARAMS", index, "-1", bagIn.get("REG_NO").toString());
		index++;

		spOut.put("PARAMS", index, "-1", bagIn.get("COURT_START_DATE").toString());
		index++;

		spOut.put("PARAMS", index, "-1", bagIn.get("COURT_END_DATE").toString());

		return spOut;
	}
}
