package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP381 report.
 * 
 * @author myildirim
 *
 */
public class RP381 extends AbstractReport {

	public SP generateDWSQLString(CSBag bagIn) throws CSException, KSPException {

		StringBuilder sqlBuilder = new StringBuilder();
		SP spOut = new SP();
		int index = 0;

		if (!(bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals(""))) {
			ExceptionHandler.throwCSException("Rapor sorgulaması için Üye parametresinin girilmesi zorunludur.");
		}
		if (!(bagIn.existsBagKey("UPLOAD_START_DATE") && !bagIn.get("UPLOAD_START_DATE").toString().equals(""))) {
			ExceptionHandler.throwCSException("Rapor sorgulaması için Başlangıç Tarihi parametresinin girilmesi zorunludur.");
		}
		if (!(bagIn.existsBagKey("UPLOAD_END_DATE") && !bagIn.get("UPLOAD_END_DATE").toString().equals(""))) {
			ExceptionHandler.throwCSException("Rapor sorgulaması için Bitiş Tarihi parametresinin girilmesi zorunludur.");
		}

		String mbrId = bagIn.get("UYE").toString();
		String loadStartDate = bagIn.get("UPLOAD_START_DATE").toString();
		String loadEndDate = bagIn.get("UPLOAD_END_DATE").toString();

		sqlBuilder.append(" /*RP381*/ ");
		sqlBuilder.append("SELECT TO_CHAR(A10.START_DATE,'dd/mm/yyyy') BASLANGIC_TARIHI, ");
		sqlBuilder.append(" 	TO_CHAR(A10.END_DATE,'dd/mm/yyyy') BITIS_TARIHI, ");
		sqlBuilder.append(" 	TO_CHAR(A10.LOAD_DATE,'dd/mm/yyyy') YUKLEME_TARIHI, ");
		sqlBuilder.append(" 	A14.MBR_ID FON_KURUCUSU_KODU, ");
		sqlBuilder.append(" 	A14.MBR_TITLE FON_KURUCUSU_UNVANI, ");
		sqlBuilder.append(" 	A11.MBR_ID YATIRIM_KURULUSU_KODU, ");
		sqlBuilder.append(" 	A11.MBR_TITLE YATIRIM_KURULUSU_UNVANI, ");
		sqlBuilder.append(" 	A12.ISIN ISIN, ");
		sqlBuilder.append(" 	A13.MBR_ACC_NO HESAP_NO, ");
		sqlBuilder.append(" 	CASE A10.REASON_CODE ");
		sqlBuilder.append(" 		WHEN 'P' THEN 'Performans Ücreti' ");
		sqlBuilder.append(" 		WHEN 'F' THEN 'Fon Giriş Çıkış Komisyonu' ");
		sqlBuilder.append(" 		WHEN 'D' THEN 'Diğer' ");
		sqlBuilder.append(" 		ELSE A10.REASON_CODE ");
		sqlBuilder.append("     END  PERFORMANS_NEDEN_KODU, ");
		sqlBuilder.append(" 	A10.FEE PERFORMANS_UCRETI ");
		sqlBuilder.append("  FROM ");
		sqlBuilder.append("     VERA.MF_PERF_FEE_DECLARATIONS A10, ");
		sqlBuilder.append(" 	VERA.MEMBERS A11, ");
		sqlBuilder.append(" 	VERA.ISINS_MICS A12, ");
		sqlBuilder.append(" 	VERA.ACCOUNTS A13, ");
		sqlBuilder.append(" 	VERA.MEMBERS A14 ");
		sqlBuilder.append(" WHERE ");
		sqlBuilder.append("		A10.MBR_OID = A11.MBR_OID ");
		sqlBuilder.append(" 	AND A10.ISIN_MIC_OID = A12.ISIN_MIC_OID ");
		sqlBuilder.append(" 	AND A10.TEFAS_MBR_ACC_NO = A13.TEFAS_MBR_ACC_NO ");
		sqlBuilder.append(" 	AND A10.IHR_MBR_OID = A14.MBR_OID ");
		sqlBuilder.append(" 	AND A10.RECORD_STATUS = 'A' ");
		sqlBuilder.append(" 	AND A11.RECORD_STATUS = 'A' ");
		sqlBuilder.append(" 	AND A12.RECORD_STATUS = 'A' ");
		sqlBuilder.append(" 	AND A13.RECORD_STATUS = 'A' ");
		sqlBuilder.append(" 	AND A11.MBR_ID = ?  ");
		sqlBuilder.append(" 	AND A10.LOAD_DATE BETWEEN TO_DATE(?, 'YYYYMMDD')-1 AND TO_DATE(?, 'YYYYMMDD')  ");
		sqlBuilder.append(" ORDER BY  ");
		sqlBuilder.append(" 	BASLANGIC_TARIHI, FON_KURUCUSU_KODU,  YATIRIM_KURULUSU_KODU, ISIN, HESAP_NO ");
		spOut.put("PARAMS", index++, "-1", mbrId);
		spOut.put("PARAMS", index++, "-1", loadStartDate);
		spOut.put("PARAMS", index++, "-1", loadEndDate);

		spOut.put("SQL_STR", sqlBuilder.toString());

		return spOut;
	}

}