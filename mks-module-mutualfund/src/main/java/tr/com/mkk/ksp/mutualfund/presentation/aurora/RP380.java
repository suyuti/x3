package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.SP;

public class RP380 extends AbstractReport {

	public SP generateDWSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();
		StringBuilder strSql = new StringBuilder();

		String dateStart = bagIn.existsBagKey("DATE_START") ? bagIn.get("DATE_START").toString() : null;
		String dateEnd = bagIn.existsBagKey("DATE_END") ? bagIn.get("DATE_END").toString() : null;
		String fonKurucusu = bagIn.existsBagKey("FON_KURUCUSU_KODU") ? bagIn.get("FON_KURUCUSU_KODU").toString() : null;
		String isin = bagIn.existsBagKey("ISIN") ? bagIn.get("ISIN").toString() : null;

		if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(dateStart), new MKKDateTime(dateEnd)))
			ExceptionHandler.throwCSException("Başlangıç tarihi bitiş tarihinden büyük olamaz.");

		int index = 0;

		strSql.append(" /*RP380*/  ");
		strSql.append(
				"SELECT TO_CHAR(TO_DATE (A10.DATE_OID, 'YYYYMMDD'), 'dd/MM/yyyy') ISLEM_TARIHI, A13.MBR_ID FON_KURUCUSU_KODU, A13.MBR_TITLE FON_KURUCUSU_UNVANI, A12.ISIN ISIN, A12.MIC MIC, ");
		strSql.append(
				"       A11.MBR_ID YATIRIMCI_KURULUSU_KODU, A11.TEFAS_MBR_ACC_NO YATIRIMCI_KURULUSU_HESAP_NO, ADET ISLEM_ADEDI, FIYAT ISLEM_FIYATI, TUTAR ISLEM_TUTARI,");
		strSql.append("       CASE ALIS_SATIS_STAT");
		strSql.append("       	 WHEN 'A' THEN 'Alış'");
		strSql.append("         WHEN 'S' THEN 'Satış'");
		strSql.append("         ELSE ''");
		strSql.append("       END ALIM_SATIM");
		strSql.append("  FROM VERA.TEFAS_ISLEM A10,");
		strSql.append("       VERA.ACCOUNTS A11,");
		strSql.append("       VERA.ISINS_MICS A12,");
		strSql.append("       VERA.MEMBERS A13");
		strSql.append(" WHERE A10.ACC_OID = A11.ACC_OID");
		strSql.append("   AND A10.ISIN_MIC_OID = A12.ISIN_MIC_OID");
		strSql.append("   AND A12.IHR_MBR_OID = A13.MBR_OID");

		if (StringUtils.isNotEmpty(fonKurucusu)) {
			strSql.append("  AND A12.IHR_MBR_ID = ?");
			spOut.put("PARAMS", index, "-1", fonKurucusu);
			index++;
		}

		if (StringUtils.isNotEmpty(isin)) {
			strSql.append("  AND A12.ISIN = ?");
			spOut.put("PARAMS", index, "-1", isin);
			index++;
		}

		if (StringUtils.isNotEmpty(dateStart)) {
			strSql.append("  AND A10.DATE_OID >= TO_NUMBER (?)");
			spOut.put("PARAMS", index, "-1", dateStart);
			index++;
		}

		if (StringUtils.isNotEmpty(dateEnd)) {
			strSql.append("  AND A10.DATE_OID <= TO_NUMBER (?)");
			spOut.put("PARAMS", index, "-1", dateEnd);
			index++;
		}

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
