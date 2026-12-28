package tr.com.mkk.ksp.securities.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author ecirpan
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP389 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		SP spOut = new SP();
		String isin = bagIn.get("ISIN").toString();
		String uyeKodu = bagIn.get("UYE_KODU").toString();

		int index = 0;

		StringBuilder strSql = new StringBuilder();
		strSql.append(" select MBR.MBR_ID MEMBER_ID,TEM.FAIZ_ORANI FAIZ_ORANI,TEM.FAIZ_TURU FAIZ_TURU, TEM.KREDI_REFERANSI KREDI_REFERANSI, ");
		strSql.append(
				" TO_CHAR (TEM.KREDI_VADE_TARIHI, 'DD/MM/YYYY') KREDI_VADE_TARIHI, TEM.BORCLU BORCLU, TEM.TOPLAM_KREDI_TUTARI TOPLAM_KREDI_TUTARI, ");
		strSql.append(" TEM.KALAN_KREDI_TUTARI KALAN_KREDI_TUTARI, TEM.PARA_BIRIMI PARA_BIRIMI, ");
		strSql.append(" TEM.KUR_BILGISI KUR, TEM.ACIKLAMA ACIKLAMA, TEM.BORCLU_KIMLIK_NO BORCLU_KIMLIK_NO, ");
		strSql.append(
				" TO_CHAR (TEM.KREDI_BASLANGIC_TARIHI, 'DD/MM/YYYY')  KREDI_BASLANGIC_TARIHI, ISIN.ISIN_DESC ISIN_DESC, ISIN.ISIN ISIN, TEM.ALINAN_TEMINATLAR ALINAN_TEMINATLAR ");
		strSql.append(
				" from teminat_defteri_bilgileri tem, ISINS isin, MEMBERS mbr where ISIN.OBJID(+)=tem.isin_oid and tem.MBR_ID_OID = MBR.OBJID AND ");
		strSql.append(" tem.RECORD_STATUS='A' AND isin.RECORD_STATUS(+)='A' AND mbr.RECORD_STATUS='A' ");
		if (!StringUtils.isEmpty(isin)) {
			strSql.append("AND  ISIN.ISIN =? ");
			spOut.put("PARAMS", index++, "-1", isin);
		}
		if (!StringUtils.isEmpty(uyeKodu)) {
			strSql.append("AND  MBR.MBR_ID =? ");
			spOut.put("PARAMS", index++, "-1", uyeKodu);
		}

		strSql.append(" ORDER BY TEM.CREATION_DATE ");

		spOut.put("SQL_STR", strSql.toString());

		return spOut;

	}

}
