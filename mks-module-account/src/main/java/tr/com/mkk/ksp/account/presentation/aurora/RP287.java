package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.SP;

public class RP287 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();

		String sicilNo = bagIn.get("SICIL_NO").toString();
		String basimBasTarihi = bagIn.get("BASIM_TARIHI_BAS").toString();
		String basimBitisTarihi = bagIn.get("BASIM_TARIHI_SON").toString();
		String talepBasTarihi = bagIn.get("TALEP_TARIHI_BAS").toString();
		String talepBitisTarihi = bagIn.get("TALEP_TARIHI_SON").toString();
		String mektupTipi = bagIn.get("MEKTUP_TIPI").toString();

		StringBuilder strSql = new StringBuilder();

		switch (mektupTipi) {
		case "1": // Şifre
			strSql = getPassWordSqlStr(spOut, sicilNo, basimBasTarihi, basimBitisTarihi, talepBasTarihi, talepBitisTarihi);
			break;
		case "2": // hesap durumu bilgisi(Birleştirme) raporu için
			strSql = getIntegrationSqlStr(spOut, sicilNo, basimBasTarihi, basimBitisTarihi, talepBasTarihi, talepBitisTarihi);
			break;
		case "3": // Bakiye
			strSql = getBalanceSqlStr(spOut, sicilNo, basimBasTarihi, basimBitisTarihi, talepBasTarihi, talepBitisTarihi);
			break;
		case "4": // Üye Bakiye
			strSql = getMemberBalanceSqlStr(spOut, sicilNo, basimBasTarihi, basimBitisTarihi, talepBasTarihi, talepBitisTarihi);
			break;
		case "5": // Hepsi
			sicilNo = "";
			strSql = getPassWordSqlStr(spOut, sicilNo, basimBasTarihi, basimBitisTarihi, talepBasTarihi, talepBitisTarihi);
			strSql.append(" 	    UNION ALL");
			strSql.append(getIntegrationSqlStr(spOut, sicilNo, basimBasTarihi, basimBitisTarihi, talepBasTarihi, talepBitisTarihi));
			strSql.append(" 	    UNION ALL");
			strSql.append(getBalanceSqlStr(spOut, sicilNo, basimBasTarihi, basimBitisTarihi, talepBasTarihi, talepBitisTarihi));
			strSql.append(" 	    UNION ALL");
			strSql.append(getMemberBalanceSqlStr(spOut, sicilNo, basimBasTarihi, basimBitisTarihi, talepBasTarihi, talepBitisTarihi));
			break;
		default:
			ExceptionHandler.throwCSException("Mektup tipi alanı boş olamaz.");
			break;
		}

		strSql.append(" ORDER BY MEKTUP_TIPI, AD_SOYAD_UNVAN ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

	private StringBuilder getMemberBalanceSqlStr(SP spOut, String sicilNo, String basimBasTarihi, String basimBitisTarihi, String talepBasTarihi,
			String talepBitisTarihi) {

		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT  DISTINCT");
		strSql.append(" 	    MBR.TITLE AD_SOYAD_UNVAN, ");
		strSql.append(" 	    NULL SICIL_NO, ");
		strSql.append("		NULL TALEP_EDEN_KULLANICI, ");
		strSql.append(" 	    MBR.MBR_ID UYE_KODU, ");
		strSql.append("		'ÜYE BAKİYE' MEKTUP_TIPI, ");
		strSql.append(" 	    NULL TALEP_TARIHI, ");
		strSql.append(" 	    'EVET' BASIM_BILGISI, ");
		strSql.append(" 	    TO_CHAR(PMB.PRINT_DATE,'DD / MM / YYYY') BASIM_TARIHI, ");
		strSql.append(" 	    'EVET' GONDERIM_BILGISI, ");
		strSql.append(" 	    TO_CHAR(PMB.PRINT_DATE,'DD / MM / YYYY') GONDERIM_TARIHI, ");
		strSql.append(" 	    DECODE(PMB.REFUSAL_STAT, 'H', 'HAYIR', 'B', 'BULUNAMADI','') ULASIM_BILGISI, ");
		strSql.append(" 	    TO_CHAR(PMB.REFUSAL_DATE,'DD / MM / YYYY') ULASIM_TARIHI, ");
		strSql.append(" 	    PMB.POSTAL_BARCODE POSTA_BARKOD, ");
		strSql.append("        PMB.ADDRESS ADRES, '' MOBIL, '' EMAIL ");
		strSql.append(" from PRINT_MEMBER_BALANCES PMB, MEMBERS MBR ");
		strSql.append(" WHERE  PMB.RECORD_STATUS='A' AND MBR.RECORD_STATUS = 'A' ");
		strSql.append(" 	    AND PMB.MBR_ID_OID = MBR.OBJID ");

		if (!StringUtils.isEmpty(basimBasTarihi)) {
			strSql.append(" 	AND PMB.PRINT_DATE >= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", basimBasTarihi);
		}
		if (!StringUtils.isEmpty(basimBitisTarihi)) {
			strSql.append(" 	AND PMB.PRINT_DATE <= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", basimBitisTarihi);
		}

		return strSql;
	}

	private StringBuilder getBalanceSqlStr(SP spOut, String sicilNo, String basimBasTarihi, String basimBitisTarihi, String talepBasTarihi,
			String talepBitisTarihi) {

		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT  DISTINCT");
		strSql.append(" 	    TRIM(INV.FIRST_NAME||' '||INV.LAST_NAME||' '||INV.TITLE) AD_SOYAD_UNVAN, ");
		strSql.append(" 	    INV.REGISTRY_NO SICIL_NO, ");
		strSql.append("		'MKKUSER' TALEP_EDEN_KULLANICI, ");
		strSql.append(" 	    'MKK' UYE_KODU, ");
		strSql.append("		'BAKİYE' MEKTUP_TIPI, ");
		strSql.append(" 	    TO_CHAR(ASN.ACC_STAT_DATE,'DD / MM / YYYY') TALEP_TARIHI, ");
		strSql.append(" 	    DECODE(IAS.PRINT_STAT, 'H', 'HAYIR', 'E', 'EVET','') BASIM_BILGISI, ");
		strSql.append(" 	    TO_CHAR(IAS.PRINT_DATE,'DD / MM / YYYY') BASIM_TARIHI, ");
		strSql.append(" 	    DECODE(IAS.SEND_STAT, 'H', 'HAYIR', 'E', 'EVET','') GONDERIM_BILGISI, ");
		strSql.append(" 	    TO_CHAR(IAS.SEND_DATE,'DD / MM / YYYY') GONDERIM_TARIHI, ");
		strSql.append(" 	    DECODE(IAS.ARRIVAL_STAT, 'H', 'HAYIR', 'E', 'EVET','B', 'BULUNAMADI','') ULASIM_BILGISI, ");
		strSql.append(" 	    TO_CHAR(IAS.ARRIVAL_DATE,'DD / MM / YYYY') ULASIM_TARIHI, ");
		strSql.append(" 	    IAS.POSTAL_BARCODE POSTA_BARKOD, ");
		strSql.append("        ASN.NOTIF_ADDRESS ADRES, '' MOBIL, '' EMAIL");
		strSql.append(" from   INV_ACCOUNT_STAT IAS, ACC_STAT_NOTIFS ASN, INVESTORS INV, MEMBERS M, ACCOUNT_IDENTITIES AI");
		strSql.append(" WHERE  IAS.RECORD_STATUS='A' ");
		strSql.append(" 	    AND ASN.RECORD_STATUS='A' ");
		strSql.append(" 	    AND INV.RECORD_STATUS='A' ");
		strSql.append(" 	    AND AI.RECORD_STATUS='A' ");
		strSql.append(" 	    AND M.RECORD_STATUS='A' ");
		strSql.append("		AND AI.mbr_id_oid = m.objid ");
		strSql.append(" 		AND AI.REGISTRY_NO_OID = inv.objid ");
		strSql.append(" 	    AND INV.OBJID = IAS.INV_REG_OID ");
		strSql.append(" 	    AND ASN.REGISTRY_NO_OID = IAS.INV_REG_OID ");
		strSql.append(" 	    AND ASN.POSTAL_BARCODE IS NOT NULL ");
		strSql.append(" 	    AND ASN.POSTAL_BARCODE = IAS.POSTAL_BARCODE ");

		if (!StringUtils.isEmpty(sicilNo)) {
			strSql.append(" 	AND INV.REGISTRY_NO = ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sicilNo);
		}
		if (!StringUtils.isEmpty(talepBasTarihi)) {
			strSql.append(" 	AND ASN.ACC_STAT_DATE >= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", talepBasTarihi);
		}
		if (!StringUtils.isEmpty(talepBitisTarihi)) {
			strSql.append(" 	AND ASN.ACC_STAT_DATE <= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", talepBitisTarihi);
		}
		if (!StringUtils.isEmpty(basimBasTarihi)) {
			strSql.append(" 	AND IAS.PRINT_DATE >= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", basimBasTarihi);
		}
		if (!StringUtils.isEmpty(basimBitisTarihi)) {
			strSql.append(" 	AND IAS.PRINT_DATE <= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", basimBitisTarihi);
		}

		if (StringUtils.isEmpty(basimBitisTarihi)) {

			strSql.append(" 	    UNION ALL");
			strSql.append(" SELECT  ");
			strSql.append(" 	    TRIM(INV.FIRST_NAME||' '||INV.LAST_NAME||' '||INV.TITLE) AD_SOYAD_UNVAN, ");
			strSql.append(" 	    INV.REGISTRY_NO SICIL_NO, ");
			strSql.append("		'MKKUSER' TALEP_EDEN_KULLANICI, ");
			strSql.append(" 	    'MKK' UYE_KODU, ");
			strSql.append("		'BAKİYE' MEKTUP_TIPI, ");
			strSql.append(" 	    TO_CHAR(ASN.ACC_STAT_DATE,'DD / MM / YYYY') TALEP_TARIHI, ");
			strSql.append(" 	    'HAYIR' BASIM_BILGISI, ");
			strSql.append(" 	    NULL BASIM_TARIHI, ");
			strSql.append(" 	    'HAYIR' GONDERIM_BILGISI, ");
			strSql.append(" 	    NULL GONDERIM_TARIHI, ");
			strSql.append(" 	    'HAYIR' ULASIM_BILGISI, ");
			strSql.append(" 	    NULL ULASIM_TARIHI, ");
			strSql.append(" 	    NULL POSTA_BARKOD, ");
			strSql.append("        ASN.NOTIF_ADDRESS ADRES, '' MOBIL, '' EMAIL ");
			strSql.append(" from   ACC_STAT_NOTIFS ASN, INVESTORS INV, MEMBERS M, ACCOUNT_IDENTITIES AI ");
			strSql.append(" WHERE  ");
			strSql.append(" 	    ASN.RECORD_STATUS='A' ");
			strSql.append(" 	    AND INV.RECORD_STATUS='A' ");
			strSql.append(" 	    AND INV.OBJID = ASN.REGISTRY_NO_OID ");
			strSql.append(" 	    AND ASN.POSTAL_BARCODE IS NULL ");
			strSql.append(" 	    AND AI.RECORD_STATUS='A' ");
			strSql.append(" 	    AND M.RECORD_STATUS='A' ");
			strSql.append("		 AND AI.mbr_id_oid = m.objid ");
			strSql.append(" 		AND AI.REGISTRY_NO_OID = inv.objid ");

			if (!StringUtils.isEmpty(sicilNo)) {
				strSql.append(" 	AND INV.REGISTRY_NO = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sicilNo);
			}
			if (!StringUtils.isEmpty(talepBasTarihi)) {
				strSql.append(" 	AND ASN.ACC_STAT_DATE >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", talepBasTarihi);
			}
			if (!StringUtils.isEmpty(talepBitisTarihi)) {
				strSql.append(" 	AND ASN.ACC_STAT_DATE <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", talepBitisTarihi);
			}
		}

		return strSql;
	}

	private StringBuilder getIntegrationSqlStr(SP spOut, String sicilNo, String basimBasTarihi, String basimBitisTarihi, String talepBasTarihi,
			String talepBitisTarihi) {

		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT  DISTINCT");
		strSql.append(" 	    TRIM(INV.FIRST_NAME||' '||INV.LAST_NAME||' '||INV.TITLE) AD_SOYAD_UNVAN, ");
		strSql.append(" 	    INV.REGISTRY_NO SICIL_NO, ");
		strSql.append("		DECODE(MU.MBR_USERCODE, 'SYSTEM_BATCH_USER', 'BATCHUSER',MU.MBR_USERCODE) TALEP_EDEN_KULLANICI, ");
		strSql.append(" 	    M.MBR_ID UYE_KODU, ");
		strSql.append("		'BİRLEŞTİRME' MEKTUP_TIPI, ");
		strSql.append(" 	    TO_CHAR(PMR.REQUEST_DATE,'DD / MM / YYYY') TALEP_TARIHI, ");
		strSql.append(" 	    DECODE(PMR.PRINT_STAT, 'H', 'HAYIR', 'E', 'EVET','B', 'İPTAL','') BASIM_BILGISI, ");
		strSql.append(" 	    TO_CHAR(PMR.PRINT_DATE,'DD / MM / YYYY') BASIM_TARIHI, ");
		strSql.append(" 	    NULL GONDERIM_BILGISI, ");
		strSql.append(" 	    NULL GONDERIM_TARIHI, ");
		strSql.append(" 	    DECODE(PMR.ARRIVAL_STAT, 'H', 'HAYIR', 'E', 'EVET','B', 'BİLİNMİYOR','X', 'BULUNAMADI','') ULASIM_BILGISI, ");
		strSql.append(" 	    TO_CHAR(PMR.ARRIVAL_DATE,'DD / MM / YYYY') ULASIM_TARIHI, ");
		strSql.append(" 	    PMR.POSTAL_BARCODE POSTA_BARKOD, ");
		strSql.append("        NULL ADRES, '' MOBIL, '' EMAIL ");
		strSql.append(" from   PRINT_MERGE_REGISTRY PMR, INVESTORS INV, MBR_USERS MU, MEMBERS M ");
		strSql.append(" WHERE  PMR.RECORD_STATUS='A' ");
		strSql.append(" 	    AND M.OBJID = MU.MBR_ID_OID ");
		strSql.append(" 	    AND INV.REGISTRY_NO = PMR.NEW_REGISTRY_NO ");
		strSql.append(" 		AND PMR.MBR_USERCODE_OID = MU.OBJID ");

		if (!StringUtils.isEmpty(sicilNo)) {
			strSql.append(" 	AND INV.REGISTRY_NO = ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sicilNo);
		}
		if (!StringUtils.isEmpty(talepBasTarihi)) {
			strSql.append(" 	AND PMR.REQUEST_DATE >= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", talepBasTarihi);
		}
		if (!StringUtils.isEmpty(talepBitisTarihi)) {
			strSql.append(" 	AND PMR.REQUEST_DATE <= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", talepBitisTarihi);
		}
		if (!StringUtils.isEmpty(basimBasTarihi)) {
			strSql.append(" 	AND PMR.PRINT_DATE >= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", basimBasTarihi);
		}
		if (!StringUtils.isEmpty(basimBitisTarihi)) {
			strSql.append(" 	AND PMR.PRINT_DATE <= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", basimBitisTarihi);
		}
		return strSql;
	}

	private StringBuilder getPassWordSqlStr(SP spOut, String sicilNo, String basimBasTarihi, String basimBitisTarihi, String talepBasTarihi,
			String talepBitisTarihi) {

		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT  DISTINCT");
		strSql.append(" 	    TRIM(INV.FIRST_NAME||' '||INV.LAST_NAME||' '||INV.TITLE) AD_SOYAD_UNVAN, ");
		strSql.append(" 	    INV.REGISTRY_NO SICIL_NO, ");
		strSql.append("		DECODE(MU.MBR_USERCODE, 'SYSTEM_BATCH_USER', 'BATCHUSER',MU.MBR_USERCODE) TALEP_EDEN_KULLANICI, ");
		strSql.append(" 	    M.MBR_ID UYE_KODU, ");
		strSql.append("		'ŞİFRE' MEKTUP_TIPI, ");
		strSql.append(" 	    TO_CHAR(IRPR.REQ_DATE,'DD / MM / YYYY') TALEP_TARIHI, ");
		strSql.append(" 	    DECODE(IRPR.PWD_PRINT_STAT, 'H', 'HAYIR', 'E', 'EVET', 'B', 'BİLİNMİYOR','X', 'BASILMAYACAK','') BASIM_BILGISI, ");
		strSql.append(" 	    TO_CHAR(IRPR.PWD_PRINT_DATE,'DD / MM / YYYY') BASIM_TARIHI, ");
		strSql.append(" 	    DECODE(IRPR.PWD_SEND_STAT, 'H', 'HAYIR', 'E', 'EVET','') GONDERIM_BILGISI, ");
		strSql.append(" 	    TO_CHAR(IRPR.PWD_SEND_DATE,'DD / MM / YYYY') GONDERIM_TARIHI, ");
		strSql.append(" 	    DECODE(IRPR.PWD_ARRIVAL_STAT, 'H', 'HAYIR', 'E', 'EVET','B', 'BULUNAMADI','') ULASIM_BILGISI, ");
		strSql.append(" 	    TO_CHAR(IRPR.PWD_ARRIVAL_DATE,'DD / MM / YYYY') ULASIM_TARIHI, ");
		strSql.append(" 	    IRPR.POSTAL_BARCODE POSTA_BARKOD, ");
		strSql.append(
		        "        TRIM (AL.ADDRESS1 || ' ' || AL.ADDRESS2 || ' ' || AL.ADDRESS3 || ' ' || AL.DISTRICT || ' ' || CO.COUNTY_DESC || ' ' || AL.CITY_NAME || ' ' || AL.STATE || ' ' || C.CITY_DESC || ' ' || CT.COUNTRY_DESC )ADRES, ");
		strSql.append(" 	    IRPR.MOBILE MOBIL, IRPR.EMAIL EMAIL");
		strSql.append(
				" from INV_REG_PASSWD_REQ IRPR, INVESTORS INV, MBR_USERS MU, MEMBERS M, ADDRESS_LOGS AL, COUNTRIES  CT, CITIES C, COUNTIES CO ");
		strSql.append(" WHERE  IRPR.RECORD_STATUS='A' AND C.RECORD_STATUS(+) = 'A' AND CO.RECORD_STATUS(+) = 'A' ");
		strSql.append(" 	   AND M.OBJID = MU.MBR_ID_OID ");
		strSql.append(" 	   AND INV.OBJID = IRPR.REGISTRY_NO_OID ");
		strSql.append(" 	   AND IRPR.MBR_USERCODE_OID = MU.OBJID ");
		strSql.append("        AND AL.OBJID(+) = IRPR.ADDRESS_LOG_OID");
		strSql.append("        AND CT.OBJID(+) = AL.COUNTRY_CODE ");
		strSql.append("        AND C.OBJID(+) = AL.CITY_ID_OID ");
		strSql.append("        AND CO.COUNTY_CODE(+) = AL.TOWNSHIP ");

		if (!StringUtils.isEmpty(sicilNo)) {
			strSql.append(" 	AND INV.REGISTRY_NO = ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sicilNo);
		}
		if (!StringUtils.isEmpty(talepBasTarihi)) {
			strSql.append(" 	AND IRPR.REQ_DATE >= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", talepBasTarihi);
		}
		if (!StringUtils.isEmpty(talepBitisTarihi)) {
			strSql.append(" 	AND IRPR.REQ_DATE <= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", talepBitisTarihi);
		}
		if (!StringUtils.isEmpty(basimBasTarihi)) {
			strSql.append(" 	AND IRPR.PWD_PRINT_DATE >= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", basimBasTarihi);
		}
		if (!StringUtils.isEmpty(basimBitisTarihi)) {
			strSql.append(" 	AND IRPR.PWD_PRINT_DATE <= TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", basimBitisTarihi);
		}

		return strSql;
	}

}
