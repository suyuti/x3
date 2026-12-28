package tr.com.mkk.ksp.bankrupt.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * 
 * @author yyilmaz
 * @date 28.01.2008
 * @see TS10,TS12,TS14
 * @category Hukuki İşlemler-Tasfiye Raporu
 *
 */

public class RP296 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {

		int index = 0;
		SP spOut = new SP();

		String temp = null;
		String sicilNo = inBag.get(BankruptConstants.SICILNO).toString();
		String tasfiyeTipi = inBag.get(BankruptConstants.TASFIYETIPI).toString();
		String islemTarihi1 = inBag.get(BankruptConstants.ISLEMTARIHI + "1").toString();
		String islemTarihi2 = inBag.get(BankruptConstants.ISLEMTARIHI + "2").toString();
		String kararTarihi1 = inBag.get(BankruptConstants.KARARTARIHI + "1").toString();
		String kararTarihi2 = inBag.get(BankruptConstants.KARARTARIHI + "2").toString();
		String kayitDurumu = inBag.get(BankruptConstants.KAYITDURUMU).toString();
		String uyeKodu = inBag.get(BankruptConstants.UYEKODU).toString();

		/**
		 * Kullanıcın ilk ve son işlem ya da karar tarihlerini yanlış girmesi
		 * durumunda ilk ve son tarihler kontrol edilerek yer değiştirilir.
		 */

		if (!StringUtils.isEmpty(islemTarihi2) && islemTarihi1.compareTo(islemTarihi2) > 0) {
			temp = islemTarihi2;
			islemTarihi2 = islemTarihi1;
			islemTarihi1 = temp;
		}

		if (!StringUtils.isEmpty(kararTarihi2) && kararTarihi1.compareTo(kararTarihi2) > 0) {
			temp = kararTarihi2;
			kararTarihi2 = kararTarihi1;
			kararTarihi1 = temp;
		}

		StringBuilder strSql = new StringBuilder();
		strSql.append("/*RP296 TASFIYE RAPORU*/ SELECT DISTINCT ");
		strSql.append("i.REGISTRY_NO as SICIL_NO, ");
		strSql.append("TRIM(i.FIRST_NAME || ' ' ||i.LAST_NAME || ' ' || i.TITLE) as AD_SOYAD_UNVAN, ");
		strSql.append("DECODE(t.TASFIYE_TIPI,'TS','TASFİYE','TASFİYE KALDIRMA') as ISLEM, ");
		strSql.append("TO_CHAR(t.islem_tarihi,'DD/MM/YYYY') as ISLEMTARIHI, ");
		strSql.append("TO_CHAR(t.KARAR_TARIHI,'DD/MM/YYYY') as KARARTARIHI, ");
		strSql.append("t.KARAR_NUMARASI as KARARSAYISI, ");
		strSql.append("t.ACIKLAMA as ACIKLAMA, ");
		strSql.append("t.BILDIREN_KURUM as BILDIREN_KURUM_KISI, ");
		strSql.append("DECODE(t.ISLEM_TIPI,'GR','GİRİŞ','ON','ONAY','IP','İPTAL') as ISLEMTIPI, ");
		strSql.append("DECODE(t.KAYIT_DURUMU,'A','AKTİF','P','PASİF') as KAYITDURUMU, ");
		strSql.append("m.MBR_USERCODE  as KULLANICI ");
		strSql.append("FROM TASFIYE t,INVESTORS i,MBR_USERS m,MEMBERS mem, ");
		strSql.append("ACCOUNT_IDENTITIES ai,ACCS_IN_MBRS aim ");
		strSql.append("WHERE t.RECORD_STATUS='A' ");
		strSql.append("AND i.RECORD_STATUS ='A' ");
		strSql.append("AND m.RECORD_STATUS ='A' ");
		strSql.append("AND mem.RECORD_STATUS ='A' ");
		strSql.append("AND ai.RECORD_STATUS= 'A' ");
		strSql.append("AND aim.RECORD_STATUS= 'A' ");
		strSql.append("AND i.OBJID=t.REG_NO_OID ");
		strSql.append("AND m.OBJID=t.MBR_USERCODE_OID ");
		strSql.append("AND ai.REGISTRY_NO_OID= t.REG_NO_OID ");
		strSql.append("AND aim.CSD_ACC_ID_OID=ai.CSD_ACC_ID_OID ");
		strSql.append("AND mem.OBJID=aim.MBR_ID_OID ");

		if (!StringUtils.isEmpty(sicilNo)) {
			strSql.append("AND i.REGISTRY_NO=? ");
			spOut.put("PARAMS", index++, "-1", sicilNo);
		}

		if (!StringUtils.isEmpty(tasfiyeTipi)) {
			strSql.append("AND t.TASFIYE_TIPI=? ");
			spOut.put("PARAMS", index++, "-1", tasfiyeTipi);
		}

		if (!StringUtils.isEmpty(uyeKodu)) {
			strSql.append("AND mem.MBR_ID=? ");
			spOut.put("PARAMS", index++, "-1", uyeKodu);
		}

		if (!StringUtils.isEmpty(islemTarihi1) || !StringUtils.isEmpty(islemTarihi2)) {
			strSql.append("AND t.ISLEM_TARIHI BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
			spOut.put("PARAMS", index++, "-1", islemTarihi1);
			spOut.put("PARAMS", index++, "-1", islemTarihi2);
		}

		if (!StringUtils.isEmpty(kararTarihi1) || !StringUtils.isEmpty(kararTarihi2)) {
			strSql.append("AND t.KARAR_TARIHI BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");

			spOut.put("PARAMS", index++, "-1", kararTarihi1);
			spOut.put("PARAMS", index++, "-1", kararTarihi2);
		}

		if (kayitDurumu.equals("A")) {
			strSql.append("AND t.KAYIT_DURUMU='A' AND t.ISLEM_TIPI!='IP' ");
		}

		strSql.append("ORDER BY ");
		strSql.append("i.REGISTRY_NO ASC, ");
		strSql.append("islemtarihi DESC ");

		spOut.put("SQL_STR", strSql.toString());

		return spOut;

	}

}
