
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.Date;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP065 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String eslesmemisRegNoHint = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP065_ESLESMEMIS_REGISTRYNO_HINT", "").getKeyValue();
		String eslesmisWithoutMbraccnoHint = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP065_ESLESMIS_WITHOUT_MBRACCNO_HINT", "").getKeyValue();
		String hintEslesmisKimlikBildTarihi = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP065_ESLESMIS_KIMLIK_BILD_TARIHI_HINT", "").getKeyValue();
		String hintEslesmisHesapEslesmeTarihi = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP065_ESLESMIS_HESAP_ESLESME_TARIHI_HINT", "")
				.getKeyValue();
		String hintEslesmisHesapAcilisTarihi = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP065_ESLESMIS_HESAP_ACILIS_TARIHI_HINT", "")
				.getKeyValue();
		int dateDiff = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP065_DATE_DIFFERENCE", "11").getKeyValue());

		final String ESLESMEMIS = "0";
		final String ESLESMIS = "1";
		String strSql = "";
		String strSqlEslesmis = "";
		String strSqlEslesmemis = "";
		String strSqlWhere = "";

		String message_id = bagIn.get("MESSAGE_ID").toString();
		String mbrId1 = bagIn.get("MBR_ID1").toString();
		String mbrId2 = bagIn.get("MBR_ID2").toString();

		String mbrAccNo = bagIn.get("MBR_ACC_NO").toString();
		String mbrAccNo2 = bagIn.get("MBR_ACC_NO2").toString();
		if (!StringUtils.isEmpty(mbrAccNo) && mbrAccNo2.equals(""))
			mbrAccNo2 = mbrAccNo;
		String regNo = bagIn.get("SICIL_NO").toString();
		String opStat = bagIn.get("OP_STAT").toString();
		String invStat = bagIn.get("INV_STAT").toString();
		String maliyeStat = bagIn.get("MALIYE_STAT").toString();
		String accOpDate = bagIn.get("HESAP_GIRIS_TARIHI").toString();
		String accOpDate2 = bagIn.get("HESAP_GIRIS_TARIHI2").toString();
		String accRegDate = bagIn.get("HESAP_ESLESME_TARIHI").toString();
		String accRegDate2 = bagIn.get("HESAP_ESLESME_TARIHI2").toString();
		String eslestirmeStat = bagIn.get("ESLESTIRME_STATU").toString();
		String kimlikBildirimTarihi = bagIn.get("KIMLIK_BILDIRIM_GIRIS").toString();
		String kimlikBildirimTarihi2 = bagIn.get("KIMLIK_BILDIRIM_GIRIS2").toString();

		strSqlEslesmemis = " \n--eslesmemis\n " +
				" SELECT ";

		if (!StringUtils.isEmpty(regNo)) {
			strSqlEslesmemis += eslesmemisRegNoHint + " ";
		}

		if (!StringUtils.isEmpty(message_id)) {
			strSqlEslesmemis += " MSG.MESSAGE_ID MESAJ_ID, ";
		}

		strSqlEslesmemis += "TAIM.OP_STAT ISLEM_TIPI_KODU, " +
				"DECODE(TAIM.OP_STAT,'GR','GİRİŞ','ON','ONAY','DG','GÜNCELLE','DZ','DÜZELTİLECEK') ISLEM_TIPI, " +
				"TAIM.MBR_ID UYE_KODU, " +
				"TAIM.MBR_ACC_NO HESAP, " +
				"TINVSTRS.REGISTRY_NO YATIRIMCI_SICIL_NO, " +
				"TINVSTRS.MERNIS TC_KIMLIK_NO, " +
				"TINVSTRS.TAX_NO VERGI_NO, " +
				"TINVSTRS.FIRST_NAME AD, " +
				"TINVSTRS.LAST_NAME SOYAD, " +
				"TINVSTRS.TITLE UNVAN, " +
				"'EŞLEŞMEMİŞ' ESLESTIRME_STATU, " +
				"NULL ESLESME_TARIHI, " +
				"TINVSTRS.INV_STAT KIMLIK_STATU, " +
				"TINVSTRS.MALIYE_STAT MALIYE_STATU, " +
				"TINVSTRS.MATCH_DATE KIMLIK_BILDIRIM_GIRIS, " +
				"AIM.OPENING_DATE  HESAP_ACILIS_TARIHI," +
				"TINVSTRS.BIRTH_DATE DOGUM_TARIHI, " +
				"TINVSTRS.MERNIS_STAT_REASON HATA_NEDENI, " +
				"TINVSTRS.ONLINE_CHECK ONLINE_KONTROL " +
				"FROM " +
				"TEMP_ACCS_IN_MBRS TAIM,TEMP_INVESTORS TINVSTRS, MEMBERS MBRS, ACCS_IN_MBRS AIM ";

		if (!StringUtils.isEmpty(message_id)) {
			strSqlEslesmemis += ", MESSAGES MSG ";
		}

		strSqlEslesmemis += "WHERE " +
				"TAIM.RECORD_STATUS='A' " +
				"AND TINVSTRS.RECORD_STATUS='A' " +
				"AND MBRS.RECORD_STATUS = 'A'" +
				"AND MBRS.RECORD_STATUS = 'A' " +
				"AND AIM.MBR_ACC_NO = TAIM.MBR_ACC_NO " +
				"AND AIM.MBR_ID_OID = MBRS.OBJID ";

		if (!StringUtils.isEmpty(message_id)) {
			strSqlEslesmemis += "AND MSG.RECORD_STATUS = 'A' " +
					"AND TAIM.MSG_ID_OID=MSG.OBJID ";
		}

		strSqlEslesmemis += "AND TAIM.OBJID=TINVSTRS.TEMP_ACC_ID_OID " +
				"AND MBRS.MBR_ID = TAIM.MBR_ID ";

		strSqlEslesmis = " \n--eslesmis\n " +
				"	SELECT ";

		if (StringUtils.isEmpty(mbrAccNo) || mbrAccNo.equals("0")) {
			strSqlEslesmis += eslesmisWithoutMbraccnoHint + " ";
		}
		else {
			strSqlEslesmis += " ";
		}

		if (!StringUtils.isEmpty(message_id)) {
			strSqlEslesmis += "MSG.MESSAGE_ID MESAJ_ID, ";
		}

		if (!StringUtils.isEmpty(accRegDate) && !StringUtils.isEmpty(accRegDate2)) {
			strSqlEslesmis += hintEslesmisHesapEslesmeTarihi + " ";
		}
		else if (!StringUtils.isEmpty(kimlikBildirimTarihi) && !StringUtils.isEmpty(kimlikBildirimTarihi2)) {
			strSqlEslesmis += hintEslesmisKimlikBildTarihi + " ";
		}
		else if (!StringUtils.isEmpty(accOpDate)) {
			strSqlEslesmis += hintEslesmisHesapAcilisTarihi + " ";
		}

		strSqlEslesmis += "'ON' ISLEM_TIPI_KODU, " +
				"'ONAY' ISLEM_TIPI, " +
				"MBRS.MBR_ID UYE_KODU, " +
				"AIM.MBR_ACC_NO HESAP, " +
				"INVSTRS.REGISTRY_NO YATIRIMCI_SICIL_NO, " +
				"INVSTRS.MERNIS TC_KIMLIK_NO, " +
				"INVSTRS.TAX_NO VERGI_NO, " +
				"INVSTRS.FIRST_NAME AD, " +
				"INVSTRS.LAST_NAME SOYAD, " +
				"INVSTRS.TITLE UNVAN, " +
				"'EŞLEŞMİŞ' ESLESTIRME_STATU, " +
				"AI.CREATION_DATE ESLESME_TARIHI, " +
				"' ' KIMLIK_STATU, " +
				"' ' MALIYE_STATU, " +
				"AI.MATCH_DATE KIMLIK_BILDIRIM_GIRIS, " +
				"AIM.OPENING_DATE HESAP_ACILIS_TARIHI, " +
				"INVSTRS.BIRTH_DATE DOGUM_TARIHI, " +
				"'' HATA_NEDENI, " +
				"'' ONLINE_KONTROL " +
				"FROM " +
				"ACCS_IN_MBRS AIM, " +
				"ACCOUNT_IDENTITIES AI, " +
				"INVESTORS INVSTRS, " +
				"MEMBERS MBRS ";

		if (!StringUtils.isEmpty(message_id)) {
			strSqlEslesmis += ", MESSAGES MSG ";
		}

		strSqlEslesmis += " WHERE " +
				"AIM.RECORD_STATUS='A' " +
				"AND AI.RECORD_STATUS='A' " +
				"AND MBRS.RECORD_STATUS='A' ";

		if (!StringUtils.isEmpty(message_id)) {
			strSqlEslesmis += "AND MSG.RECORD_STATUS(+)='A' " +
					"AND AI.MSG_ID_OID=MSG.OBJID(+) ";
		}

		strSqlEslesmis += "AND INVSTRS.RECORD_STATUS='A' " +
				"AND MBRS.OBJID=AIM.MBR_ID_OID " +
				"AND AIM.CSD_ACC_ID_OID=AI.CSD_ACC_ID_OID " +
				"AND AI.REGISTRY_NO_OID=INVSTRS.OBJID " +
				"AND MBRS.OBJID = AI.MBR_ID_OID ";

		if (eslestirmeStat.equals(ESLESMIS) ||
				(!StringUtils.isEmpty(accRegDate) && !StringUtils.isEmpty(accRegDate2))) {
			strSqlEslesmemis += " AND 1 = 0 ";
		}
		else if (eslestirmeStat.equals(ESLESMEMIS) ||
				!StringUtils.isEmpty(invStat) ||
				!StringUtils.isEmpty(maliyeStat) ||
				(!StringUtils.isEmpty(opStat) && !"ON".equals(opStat))) {
			strSqlEslesmis += " AND 1 = 0 ";
		}

		strSql = "SELECT /* RP065 - Hesap Eşleşme Durum Raporu */ ";

		if (!StringUtils.isEmpty(message_id)) {
			strSql += "MESAJ_ID, ";
		}

		strSql += "ISLEM_TIPI, " +
				"UYE_KODU, " +
				"HESAP, " +
				"YATIRIMCI_SICIL_NO, " +
				"TC_KIMLIK_NO, " +
				"VERGI_NO, " +
				"TRIM(AD || ' ' || SOYAD || ' ' || UNVAN) AD_SOYAD_UNVAN, " +
				"ESLESTIRME_STATU, " +
				"TO_CHAR(ESLESME_TARIHI,'DD/MM/YYYY') ESLESME_TARIHI, " +
				"TO_CHAR(DOGUM_TARIHI,'DD/MM/YYYY') DOGUM_TARIHI, " +
				"TO_CHAR(KIMLIK_BILDIRIM_GIRIS,'DD/MM/YYYY HH24:MI:SS') KIMLIK_BILDIRIM_GIRIS, " +
				"TO_CHAR(HESAP_ACILIS_TARIHI,'DD/MM/YYYY') HESAP_ACILIS_TARIHI, " +
				"KIMLIK_STATU, " +
				"MALIYE_STATU, " +
				"HATA_NEDENI, " +
				"ONLINE_KONTROL ";

		if (!"".equals(message_id)) {
			strSqlEslesmemis += "AND MSG.MESSAGE_ID = ? ";
			strSqlEslesmis += "AND MSG.MESSAGE_ID = ? ";
		}

		boolean accNoSame = false;
		if (!StringUtils.isEmpty(mbrAccNo)) {
			if (mbrAccNo.equals(mbrAccNo2)) {
				strSqlEslesmemis += "AND TAIM.MBR_ACC_NO = ? ";
				strSqlEslesmis += "AND AIM.MBR_ACC_NO = ? ";
				accNoSame = true;
			}
			else {
				strSqlEslesmemis += "AND TAIM.MBR_ACC_NO BETWEEN ? AND ? ";
				strSqlEslesmis += "AND AIM.MBR_ACC_NO BETWEEN ? AND ? ";
			}
		}

		boolean mbrIdSame = false;
		if (mbrId1.equals(mbrId2) && !mbrId1.equals("")) {
			mbrIdSame = true;
			strSqlEslesmemis += "AND MBRS.MBR_ID = ? ";
			strSqlEslesmemis += "AND TAIM.MBR_ID = ? ";
			strSqlEslesmis += "AND MBRS.MBR_ID = ? ";
		}
		else if (!mbrId1.equals("") && !mbrId2.equals("")) {
			strSqlEslesmemis += "AND MBRS.MBR_ID BETWEEN ? AND ? ";
			strSqlEslesmemis += "AND TAIM.MBR_ID BETWEEN ? AND ? ";
			strSqlEslesmis += "AND MBRS.MBR_ID BETWEEN ? AND ? ";
		}

		if (!regNo.equals("")) {
			strSqlEslesmis += "AND INVSTRS.REGISTRY_NO = ? ";
			strSqlEslesmemis += "AND TINVSTRS.REGISTRY_NO = ? ";
		}

		boolean eslesmisAddAccRegDate = false;
		if (!StringUtils.isEmpty(accRegDate) && !StringUtils.isEmpty(accRegDate2)) {
			MKKDateTime date1 = new MKKDateTime(accRegDate);
			MKKDateTime date2 = new MKKDateTime(accRegDate2);
			if (MKKDateTimeUtil.isBeforeDate(date2, MKKDateTimeUtil.addDays(date1, dateDiff))) {
				strSqlEslesmis += " AND TRUNC(AI.CREATION_DATE) BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ";
				eslesmisAddAccRegDate = true;
			}
		}

		int addBildirimDate = 0; // 1 eslesmemis, 2 eslesmis
		if (!StringUtils.isEmpty(kimlikBildirimTarihi) && !StringUtils.isEmpty(kimlikBildirimTarihi2)) {
			MKKDateTime date1 = new MKKDateTime(kimlikBildirimTarihi);
			MKKDateTime date2 = new MKKDateTime(kimlikBildirimTarihi2);
			if (MKKDateTimeUtil.isBeforeDate(date2, MKKDateTimeUtil.addDays(date1, dateDiff))) {
				strSqlEslesmis += " AND TRUNC(AI.MATCH_DATE) BETWEEN  TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ";
				addBildirimDate++;
			}
			strSqlEslesmemis += " AND TRUNC(TINVSTRS.MATCH_DATE) BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ";
			addBildirimDate++;
		}

		if (StringUtils.isNotEmpty(accOpDate))
			strSqlEslesmis += "AND TRUNC(AIM.OPENING_DATE) >= TO_DATE (" + accOpDate + ", 'YYYYMMDD') ";

		if (StringUtils.isNotEmpty(accOpDate2))
			strSqlEslesmis += "AND TRUNC(AIM.OPENING_DATE) <= TO_DATE (" + accOpDate2 + ", 'YYYYMMDD') ";

		if (StringUtils.isNotEmpty(accOpDate))
			strSqlEslesmemis += "AND TRUNC(AIM.OPENING_DATE) >= TO_DATE (" + accOpDate + ", 'YYYYMMDD') ";

		if (StringUtils.isNotEmpty(accOpDate2))
			strSqlEslesmemis += "AND TRUNC(AIM.OPENING_DATE) <= TO_DATE (" + accOpDate2 + ", 'YYYYMMDD') ";

		// ESLESMİS
		if (!"".equals(message_id)) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", message_id);
		}

		if (!StringUtils.isEmpty(mbrAccNo)) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrAccNo);
			if (!accNoSame) {
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrAccNo2);
			}
		}
		if (!mbrId1.equals(""))
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId1);

		if (!mbrIdSame && !mbrId2.equals("")) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId2);
		}
		if (!regNo.equals("")) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
		}

		if (eslesmisAddAccRegDate) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accRegDate);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accRegDate2);
		}

		if (addBildirimDate > 1) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kimlikBildirimTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kimlikBildirimTarihi2);
		}

		// eslesmemis
		if (!"".equals(message_id)) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", message_id);
		}

		if (!StringUtils.isEmpty(mbrAccNo)) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrAccNo);
			if (!accNoSame) {
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrAccNo2);
			}
		}

		if (mbrIdSame) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId1);
		}
		else if (!mbrId1.equals("") && !mbrId2.equals("")) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId2);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId2);
		}

		if (!regNo.equals("")) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
		}

		if (addBildirimDate > 0) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kimlikBildirimTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kimlikBildirimTarihi2);
		}

		String eslesmisStr = "";
		if (ESLESMIS.equals(eslestirmeStat))
			eslesmisStr = "EŞLEŞMİŞ";
		else if (ESLESMEMIS.equals(eslestirmeStat))
			eslesmisStr = "EŞLEŞMEMİŞ";
		boolean hasCriteria = false;
		if (!"".equals(eslesmisStr)) {
			strSqlWhere += " WHERE ESLESTIRME_STATU = ? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", eslesmisStr);
			hasCriteria = true;
		}

		if (!"".equals(opStat)) {
			strSqlWhere += (hasCriteria ? " AND " : " WHERE ") + " ISLEM_TIPI_KODU = ? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", opStat);
			hasCriteria = true;
		}

		if (!"".equals(invStat)) {
			strSqlWhere += (hasCriteria ? " AND " : " WHERE ") + " KIMLIK_STATU = ? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", invStat);
			hasCriteria = true;
		}

		if (!"".equals(maliyeStat)) {
			strSqlWhere += (hasCriteria ? " AND " : " WHERE ") + " MALIYE_STATU = ? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", maliyeStat);
			hasCriteria = true;
		}

		if (!StringUtils.isEmpty(accRegDate)) {
			strSqlWhere += (hasCriteria ? " AND " : " WHERE ") + " (TRUNC(ESLESME_TARIHI) >= TO_DATE(?,'YYYYMMDD') )";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accRegDate);
			hasCriteria = true;
		}

		if (!StringUtils.isEmpty(accRegDate2)) {
			strSqlWhere += (hasCriteria ? " AND " : " WHERE ") + " (TRUNC(ESLESME_TARIHI) <= TO_DATE(?,'YYYYMMDD') )";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accRegDate2);
			hasCriteria = true;
		}

		if (!"".equals(kimlikBildirimTarihi)) {
			strSqlWhere += (hasCriteria ? " AND " : " WHERE ") + " TRUNC(KIMLIK_BILDIRIM_GIRIS) >= TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kimlikBildirimTarihi);
			hasCriteria = true;
		}
		if (!"".equals(kimlikBildirimTarihi2)) {
			strSqlWhere += (hasCriteria ? " AND " : " WHERE ") + " TRUNC(KIMLIK_BILDIRIM_GIRIS) <= TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kimlikBildirimTarihi2);
			hasCriteria = true;
		}

		strSql = strSql + " FROM (" + strSqlEslesmis + " UNION ALL " + strSqlEslesmemis + ") " + strSqlWhere;

		spOut.put("SQL_STR", strSql);
		return spOut;
	}

	@AuroraService(serviceName = AuroraServiceEnum.RPT_RP065_DATE_COUPLING_CONTROL, messagePurpose = AuroraPurposeEnum.PURPOSE_RPT_RP065_DATE_COUPLING_CONTROL)
 public static CSBag dateCouplingControl(CSBag bagIn) throws CSException {
		String accRegDate = bagIn.get("HESAP_ESLESME_TARIHI").toString();
		String accRegDate2 = bagIn.get("HESAP_ESLESME_TARIHI2").toString();
		String eslestirmeStat = bagIn.get("ESLESTIRME_STATU").toString();
		String mesajId = bagIn.get("MESAJ_ID").toString();
		String sicilNo = bagIn.get("SICIL_NO").toString();
		String hesap1 = bagIn.get("HESAP1").toString();
		String hesap2 = bagIn.get("HESAP2").toString();
		int limitDiff = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("RP065_MATCH_DATE_LIMIT", "30").getKeyValue());

		try {
			if (StringUtils.equals(eslestirmeStat, "1")) {
				if (!((hesap1.equals(hesap2) && StringUtils.isNotEmpty(hesap1)) || StringUtils.isNotEmpty(mesajId) || StringUtils.isNotEmpty(sicilNo))) {
					if (StringUtils.isEmpty(accRegDate) || StringUtils.isEmpty(accRegDate2)) {
						ExceptionHandler.throwCSException("Eşleşme Statüsü 'Eşleşmiş' olarak seçilmiş ise hesap eşleşme tarih aralığı girilmeli ve " +
								limitDiff + " günü geçmemelidir.");
					}

					Date date1 = MKKDateTimeUtil.parseMKKDateFormattedString(accRegDate);
					Date date2 = MKKDateTimeUtil.parseMKKDateFormattedString(accRegDate2);
					long dat1MilSc = date1.getTime();
					long dat2MilSc = date2.getTime();
					long timeDiff = (dat1MilSc - dat2MilSc) / (24 * 60 * 60 * 1000);
					if (Math.abs(timeDiff) > Math.abs(limitDiff)) {
						ExceptionHandler.throwCSException("Eşleşme Statüsü 'Eşleşmiş' olarak seçilmiş ise hesap eşleşme tarih aralığı girilmeli ve " +
								limitDiff + " günü geçmemelidir.");
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return new CSBag();
	}

}
