/*
 * Created on 21.Aralik.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;

/**
 * Java class to produce the report SQL for RP090 report.
 * 
 * @author bzkaracol
 *
 */
public class RP090 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		int beklemeGunSayisi = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("ACCOUNT_DORMANT_DAY_COUNT").getKeyValue());
		int index = 0;
		SP sqlSp = new SP();
		String sqlStr = "";
		String today = new MKKDateTime(true).toDateString();

		// Üye
		String MBR_ID = bagIn.get("MBR_ID").toString();

		sqlStr = sqlStr + "SELECT /* RP090 - Hesap Hareketsizleştirme Raporu */ " +
				"KURUM_KODU," +
				"HESAP_NUMARASI," +
				"DECODE(HESAP_DURUMU,'A','AÇIK','P','KAPALI','S','ÜYEDE GEÇİCİ İŞLEM YAPAMAZ') HESAP_DURUMU," +
				"HESAP_ACILIS_TARIHI," +
				"TO_CHAR(HAREKETSIZLESTIRME_TARIHI,'DD/MM/YYYY') HAREKETSIZLESTIRME_TARIHI, " +
				"DECODE((TRUNC(HAREKETSIZLESTIRME_TARIHI)-TO_DATE(?, 'yyyymmdd')),0,0,DECODE(((TRUNC(HAREKETSIZLESTIRME_TARIHI)-TO_DATE(?, 'yyyymmdd'))/ABS((TRUNC(HAREKETSIZLESTIRME_TARIHI)-TO_DATE(?, 'yyyymmdd')))),-1,0,(TRUNC(HAREKETSIZLESTIRME_TARIHI)-TO_DATE(?, 'yyyymmdd')))) KALAN_GUN_SAYISI, "
				+
				"HESAP_ACILIS_NEDENI " +
				"FROM " +
				// Kimliksizler Başlangıç

				"( " +
				"SELECT " +
				"MBRS.MBR_ID KURUM_KODU, " +
				"AIM.MBR_ACC_NO HESAP_NUMARASI, " +
				"ACCS.ACC_OP_STAT HESAP_DURUMU, " +
				"TO_CHAR(ACCS.OPENING_DATE,'DD/MM/YYYY') HESAP_ACILIS_TARIHI, " +
				"TO_DATE(?, 'yyyymmdd') HAREKETSIZLESTIRME_TARIHI, " +
				"RC.REASON_DESC HESAP_ACILIS_NEDENI " +
				"FROM " +
				"MEMBERS MBRS, " +
				"ACCS_IN_MBRS AIM, " +
				"ACCOUNTS ACCS, " +
				"REASON_CODES RC " +
				"WHERE " +
				"	MBRS.RECORD_STATUS='A' " +
				"AND AIM.RECORD_STATUS='A' " +
				"AND ACCS.RECORD_STATUS='A' " +
				"AND ACCS.REASON_CODE_OID = RC.OBJID " +
				"AND AIM.MBR_ID_OID=MBRS.OBJID ";

		// today parameters
		sqlSp.put("PARAMS", index++, "-1", today);
		sqlSp.put("PARAMS", index++, "-1", today);
		sqlSp.put("PARAMS", index++, "-1", today);
		sqlSp.put("PARAMS", index++, "-1", today);
		sqlSp.put("PARAMS", index++, "-1", today);

		if (!MBR_ID.equals("")) {
			sqlStr = sqlStr + "AND MBRS.MBR_ID=? ";
			sqlSp.put("PARAMS", index, "-1", MBR_ID);
			index++;
		}
		sqlStr = sqlStr + "AND AIM.CSD_ACC_ID_OID=ACCS.OBJID " +
				"AND ACCS.ACC_TYPE<>'R' " +
				"AND " +
				"( " +
				"(AIM.MBR_ID_OID,AIM.MBR_ACC_NO) NOT IN " +
				"( " +
				"SELECT " +
				"MBRS.OBJID,TAIM.MBR_ACC_NO " +
				"FROM " +
				"MEMBERS MBRS,TEMP_ACCS_IN_MBRS TAIM " +
				"WHERE " +
				"	MBRS.RECORD_STATUS='A' " +
				"AND TAIM.RECORD_STATUS='A' " +
				"AND TAIM.MBR_ID=MBRS.MBR_ID ";
		if (!MBR_ID.equals("")) {
			sqlStr = sqlStr + "AND MBRS.MBR_ID=? ";
			sqlSp.put("PARAMS", index, "-1", MBR_ID);
			index++;
		}
		sqlStr = sqlStr + ") " +
				") " +
				"AND " +
				"( " +
				"AIM.CSD_ACC_ID_OID NOT IN " +
				"( " +
				"SELECT " +
				"AI.CSD_ACC_ID_OID " +
				"FROM " +
				"ACCOUNT_IDENTITIES AI " +
				"WHERE " +
				"RECORD_STATUS='A' " +
				") " +
				") " +

		// Kimliksizler Bitiş
				"UNION ALL " +
				"SELECT " +
				"MBRS.MBR_ID KURUM_KODU, " +
				"AIM.MBR_ACC_NO HESAP_NUMARASI, " +
				"ACCS.ACC_OP_STAT HESAP_DURUMU, " +
				"TO_CHAR(ACCS.OPENING_DATE,'DD/MM/YYYY') HESAP_ACILIS_TARIHI, " +
				"TO_DATE(?, 'yyyymmdd') HAREKETSIZLESTIRME_TARIHI, " +
				"RC.REASON_DESC HESAP_ACILIS_NEDENI " +
				"FROM " +
				"MEMBERS MBRS, " +
				"ACCS_IN_MBRS AIM, " +
				"ACCOUNTS ACCS, " +
				"REASON_CODES RC " +
				"WHERE " +
				"	MBRS.RECORD_STATUS='A' " +
				"AND AIM.RECORD_STATUS='A' " +
				"AND ACCS.RECORD_STATUS='A' " +
				"AND ACCS.REASON_CODE_OID = RC.OBJID " +
				"AND AIM.MBR_ID_OID=MBRS.OBJID ";

		// today parameters
		sqlSp.put("PARAMS", index++, "-1", today);

		if (!MBR_ID.equals("")) {
			sqlStr = sqlStr + "AND MBRS.MBR_ID=? ";
			sqlSp.put("PARAMS", index, "-1", MBR_ID);
			index++;
		}
		sqlStr = sqlStr + "AND AIM.CSD_ACC_ID_OID=ACCS.OBJID " +
				"AND ACCS.ACC_TYPE<>'R' " +
				"AND " +
				"( " +
				"(AIM.MBR_ID_OID,AIM.MBR_ACC_NO) IN " +
				"( " +
				"SELECT " +
				"MBRS.OBJID,TAIM.MBR_ACC_NO " +
				"FROM " +
				"MEMBERS MBRS,TEMP_ACCS_IN_MBRS TAIM " +
				"WHERE " +
				"	MBRS.RECORD_STATUS='A' " +
				"AND TAIM.RECORD_STATUS='A' " +
				"AND TAIM.MBR_ID=MBRS.MBR_ID ";
		if (!MBR_ID.equals("")) {
			sqlStr = sqlStr + "AND MBRS.MBR_ID=? ";
			sqlSp.put("PARAMS", index, "-1", MBR_ID);
			index++;
		}
		sqlStr = sqlStr + "AND TAIM.OP_STAT NOT IN ('ON', 'DZ', 'DG') " +
				") " +
				") " +
				"AND " +
				"( " +
				"AIM.CSD_ACC_ID_OID NOT IN " +
				"( " +
				"SELECT " +
				"AI.CSD_ACC_ID_OID " +
				"FROM " +
				"ACCOUNT_IDENTITIES AI " +
				"WHERE " +
				"RECORD_STATUS='A' " +
				") " +
				") " +
				"UNION ALL " +
				"SELECT " +
				"MBRS.MBR_ID KURUM_KODU, " +
				"AIM.MBR_ACC_NO HESAP_NUMARASI, " +
				"ACCS.ACC_OP_STAT HESAP_DURUMU, " +
				"TO_CHAR(ACCS.OPENING_DATE,'DD/MM/YYYY') HESAP_ACILIS_TARIHI, " +
				"(ACCS.OPENING_DATE + " + beklemeGunSayisi + ") HAREKETSIZLESTIRME_TARIHI, " +
				"RC.REASON_DESC HESAP_ACILIS_NEDENI " +
				"FROM " +
				"MEMBERS MBRS, " +
				"ACCS_IN_MBRS AIM, " +
				"ACCOUNTS ACCS, " +
				"REASON_CODES RC " +
				"WHERE " +
				"	MBRS.RECORD_STATUS='A' " +
				"AND AIM.RECORD_STATUS='A' " +
				"AND ACCS.RECORD_STATUS='A' " +
				"AND ACCS.REASON_CODE_OID = RC.OBJID " +
				"AND AIM.MBR_ID_OID=MBRS.OBJID ";
		if (!MBR_ID.equals("")) {
			sqlStr = sqlStr + "AND MBRS.MBR_ID=? ";
			sqlSp.put("PARAMS", index, "-1", MBR_ID);
			index++;
		}
		sqlStr = sqlStr + "AND AIM.CSD_ACC_ID_OID=ACCS.OBJID " +
				"AND ACCS.ACC_TYPE<>'R' " +
				"AND " +
				"( " +
				"(AIM.MBR_ID_OID,AIM.MBR_ACC_NO) IN " +
				"( " +
				"SELECT " +
				"MBRS.OBJID,TAIM.MBR_ACC_NO " +
				"FROM " +
				"MEMBERS MBRS,TEMP_ACCS_IN_MBRS TAIM,TEMP_INVESTORS TI " +
				"WHERE " +
				"	MBRS.RECORD_STATUS='A' " +
				"AND TAIM.RECORD_STATUS='A' " +
				"AND TI.RECORD_STATUS='A' " +
				"AND TAIM.MBR_ID=MBRS.MBR_ID ";
		if (!MBR_ID.equals("")) {
			sqlStr = sqlStr + "AND MBRS.MBR_ID=? ";
			sqlSp.put("PARAMS", index, "-1", MBR_ID);
			index++;
		}
		sqlStr = sqlStr + "AND TI.TEMP_ACC_ID_OID=TAIM.OBJID " +
				"AND TAIM.OP_STAT  IN ('ON', 'DZ', 'DG') " +
				"AND NOT (TI.ONLINE_CHECK='E' AND MALIYE_STAT='MK') " +
				") " +
				") " +
				"AND " +
				"( " +
				"AIM.CSD_ACC_ID_OID NOT IN " +
				"( " +
				"SELECT " +
				"AI.CSD_ACC_ID_OID " +
				"FROM " +
				"ACCOUNT_IDENTITIES AI " +
				"WHERE " +
				"RECORD_STATUS='A' " +
				") " +
				") " +
				") A " +
				"WHERE " +
				"    1=1 ";
		// Üye
		if (!MBR_ID.equals("")) {
			sqlStr = sqlStr + "AND KURUM_KODU=? ";
			sqlSp.put("PARAMS", index, "-1", MBR_ID);
			index++;
		}
		// MBR_ACC_NO
		String MBR_ACC_NO_1 = bagIn.get("MBR_ACC_NO_1").toString();
		if (!MBR_ACC_NO_1.equals("")) {
			sqlStr = sqlStr + "AND HESAP_NUMARASI>=? ";
			sqlSp.put("PARAMS", index, "-1", MBR_ACC_NO_1);
			index++;
		}
		String MBR_ACC_NO_2 = bagIn.get("MBR_ACC_NO_2").toString();
		if (!MBR_ACC_NO_2.equals("")) {
			sqlStr = sqlStr + "AND HESAP_NUMARASI<=? ";
			sqlSp.put("PARAMS", index, "-1", MBR_ACC_NO_2);
			index++;
		}

		// TARIH_1
		String TARIH_1 = bagIn.get("TARIH_1").toString();
		if (!TARIH_1.equals("")) {
			sqlStr = sqlStr + "AND TRUNC(HAREKETSIZLESTIRME_TARIHI)>=TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", TARIH_1);
			index++;
		}

		// TARIH_2
		String TARIH_2 = bagIn.get("TARIH_2").toString();
		if (!TARIH_2.equals("")) {
			sqlStr = sqlStr + "AND TRUNC(HAREKETSIZLESTIRME_TARIHI)<=TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", TARIH_2);
			index++;
		}

		String KAPALI_HESAPLAR_HARIC = bagIn.get("KAPALI_HESAPLAR_HARIC").toString();
		if (KAPALI_HESAPLAR_HARIC.equals("1")) {
			sqlStr = sqlStr + "AND HESAP_DURUMU<>'P' ";
		}

		sqlStr = sqlStr + "ORDER BY " +
				"KURUM_KODU, " +
				"HESAP_ACILIS_TARIHI, " +
				"HAREKETSIZLESTIRME_TARIHI, " +
				"HESAP_NUMARASI ";

		sqlSp.put("SQL_STR", sqlStr);
		return sqlSp;
	}
}