/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.mevitas.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * Java class to produce the report SQL for RP040 report.
 *
 */
public class RP236 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		sqlStr += " SELECT /*RP236*/ UYE, ILETEN_KULLANICI, ILETEN_KULLANICI_AD_SOYAD, ";
		sqlStr += " MKK_KULLANICI, MKK_KULLANICI_AD_SOYAD, ";
		sqlStr += " TALEP_TARIHI, TALEP_KONUSU, REPLACE (REPLACE (talep_icerik, CHR (13), ' '), CHR (10), ' ') TALEP_ICERIK, TALEP_NO, TALEP_KAPATMA_TARIHI, ";
		sqlStr += " KOMISYON_MUAFIYET, TALEP_DURUMU, RAPOR_TURU, TALEP_ONCELIK, RET_ACIKLAMA,TALEP_KAPAMA_ACIKLAMA, DOSYA_ADI ";
		sqlStr += " FROM ( ";

		sqlStr += " SELECT mrr.request_id AS repid,MBR.MBR_ID AS UYE, ";
		sqlStr += " SDRUSER.MBR_USERCODE AS ILETEN_KULLANICI, ";
		sqlStr += " TRIM ( DECODE (SDRUSER.FIRST_NAME, NULL, '', SDRUSER.FIRST_NAME) ";
		sqlStr += " || ' ' ";
		sqlStr += " || DECODE (SDRUSER.LAST_NAME, NULL, '', SDRUSER.LAST_NAME) ";
		sqlStr += " ) AS ILETEN_KULLANICI_AD_SOYAD, ";
		sqlStr += " DECODE (MRR.REQUEST_STAT, ";
		sqlStr += " 'ON', DECODE (MRR.MKK_USERCODE_OID, ";
		sqlStr += " NULL, '', ";
		sqlStr += " (SELECT MKKUSER.MBR_USERCODE ";
		sqlStr += " FROM MBR_USERS MKKUSER ";
		sqlStr += " WHERE MKKUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MKKUSER.OBJID = MRR.MKK_USERCODE_OID) ";
		sqlStr += " ), ";
		sqlStr += " 'RT', DECODE (MRR.MKK_USERCODE_OID, ";
		sqlStr += " NULL, '', ";
		sqlStr += " (SELECT MKKUSER.MBR_USERCODE ";
		sqlStr += " FROM MBR_USERS MKKUSER ";
		sqlStr += " WHERE MKKUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MKKUSER.OBJID = MRR.MKK_USERCODE_OID) ";
		sqlStr += " ), ";
		sqlStr += " 'OK', (SELECT MKKUSER.MBR_USERCODE ";
		sqlStr += " FROM MBR_USERS MKKUSER, MEVITAS_REPORTS MR ";
		sqlStr += " WHERE MKKUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MR.RECORD_STATUS = 'A' ";
		sqlStr += " AND MR.UPL_USERCODE_OID = MKKUSER.OBJID ";
		sqlStr += " AND MR.REQUEST_ID_OID = MRR.OBJID ";
		sqlStr += " AND ROWNUM < 2), ";
		sqlStr += " '' ";
		sqlStr += " ) AS MKK_KULLANICI, ";
		sqlStr += " DECODE ";
		sqlStr += " (MRR.REQUEST_STAT, ";
		sqlStr += " 'ON', DECODE (MRR.MKK_USERCODE_OID, ";
		sqlStr += " NULL, '', ";
		sqlStr += " (SELECT DECODE (MKKUSER.FIRST_NAME, ";
		sqlStr += " NULL, '', ";
		sqlStr += " MKKUSER.FIRST_NAME ";
		sqlStr += " ) ";
		sqlStr += " || ' ' ";
		sqlStr += " || DECODE (MKKUSER.LAST_NAME, ";
		sqlStr += " NULL, '', ";
		sqlStr += " MKKUSER.LAST_NAME ";
		sqlStr += " ) ";
		sqlStr += " FROM MBR_USERS MKKUSER ";
		sqlStr += " WHERE MKKUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MKKUSER.OBJID = MRR.MKK_USERCODE_OID) ";
		sqlStr += " ), ";
		sqlStr += " 'RT', DECODE (MRR.MKK_USERCODE_OID, ";
		sqlStr += " NULL, '', ";
		sqlStr += " (SELECT DECODE (MKKUSER.FIRST_NAME, ";
		sqlStr += " NULL, '', ";
		sqlStr += " MKKUSER.FIRST_NAME ";
		sqlStr += " ) ";
		sqlStr += " || ' ' ";
		sqlStr += " || DECODE (MKKUSER.LAST_NAME, ";
		sqlStr += " NULL, '', ";
		sqlStr += " MKKUSER.LAST_NAME ";
		sqlStr += " ) ";
		sqlStr += " FROM MBR_USERS MKKUSER ";
		sqlStr += " WHERE MKKUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MKKUSER.OBJID = MRR.MKK_USERCODE_OID) ";
		sqlStr += " ), ";
		sqlStr += " 'OK', (SELECT DECODE (MKKUSER.FIRST_NAME, ";
		sqlStr += " NULL, '', ";
		sqlStr += " MKKUSER.FIRST_NAME ";
		sqlStr += " ) ";
		sqlStr += " || ' ' ";
		sqlStr += " || DECODE (MKKUSER.LAST_NAME, ";
		sqlStr += " NULL, '', ";
		sqlStr += " MKKUSER.LAST_NAME ";
		sqlStr += " ) ";
		sqlStr += " FROM MBR_USERS MKKUSER, MEVITAS_REPORTS MR ";
		sqlStr += " WHERE MKKUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MR.RECORD_STATUS = 'A' ";
		sqlStr += " AND MR.UPL_USERCODE_OID = MKKUSER.OBJID ";
		sqlStr += " AND MR.REQUEST_ID_OID = MRR.OBJID ";
		sqlStr += " AND ROWNUM < 2), ";
		sqlStr += " '' ";
		sqlStr += " ) AS MKK_KULLANICI_AD_SOYAD, ";
		sqlStr += " DECODE (MRR.REQUEST_STAT, 'IP', '', TO_CHAR (MRR.REQ_APPROVAL_TIME, 'DD/MM/YYYY')) AS TALEP_TARIHI, ";
		sqlStr += " MRR.REQUEST_TITLE AS TALEP_KONUSU, MRR.REQUEST_CONTENT AS TALEP_ICERIK, ";
		sqlStr += " MRR.REQUEST_ID AS TALEP_NO, ";
		sqlStr += " TO_CHAR(MRR.REQ_CLOSE_DATE, 'DD/MM/YYYY') AS TALEP_KAPATMA_TARIHI, ";
		sqlStr += " DECODE (MRR.COMM_EXMPT, 'Y','Evet', 'N','Hayır') AS KOMISYON_MUAFIYET, ";
		sqlStr += " DECODE (MRR.REQUEST_STAT, ";
		sqlStr += " 'GR', 'İlk Giriş', ";
		sqlStr += " 'GO', 'Açık', ";
		sqlStr += " 'ON', 'Onaylandı', ";
		sqlStr += " 'IP', 'İptal', ";
		sqlStr += " 'RT', 'Reddedildi', ";
		sqlStr += " 'PI', 'Periyodik İptal', ";
		sqlStr += " 'OK', 'Karşılandı' ";
		sqlStr += " ) AS TALEP_DURUMU, ";
		sqlStr += " DECODE (MRR.REQUEST_TYPE, 'N', 'Normal Talep', 'P', 'Periyodik Talep', 'V', 'Özellikli Talep') AS RAPOR_TURU, ";
		sqlStr += " DECODE (MRR.PRIORITY, 1, 'Çok Öncelikli', '2', 'Öncelikli', '3', 'Az Öncelikli') AS TALEP_ONCELIK, ";
		sqlStr += " MRR.ACIKLAMA AS RET_ACIKLAMA, ";
		sqlStr += " MRR.CLOSE_REQUEST_DEF AS TALEP_KAPAMA_ACIKLAMA, MRR.FILE_NAME DOSYA_ADI ";
		sqlStr += " FROM MEVITAS_REPORT_REQUESTS MRR, MEMBERS MBR, MBR_USERS SDRUSER ";
		sqlStr += " WHERE MRR.RECORD_STATUS = 'A' ";
		sqlStr += " AND MBR.RECORD_STATUS = 'A' ";
		sqlStr += " AND SDRUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MRR.MBR_ID_OID = MBR.OBJID ";
		sqlStr += " AND MRR.SDR_USERCODE_OID = SDRUSER.OBJID ";
		sqlStr += " AND MRR.REQUEST_TYPE in ('N','V') ";
		sqlStr += " AND MRR.REQUEST_STAT <> 'GR' ";

		if (bagIn.existsBagKey("TALEP_ILETEN_UYE") && !bagIn.get("TALEP_ILETEN_UYE").toString().equals("")) {
			sqlStr += " AND MBR.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TALEP_ILETEN_UYE").toString());
			index++;
		}

		if (bagIn.existsBagKey("TALEP_ILETEN_KULLANICI") && !bagIn.get("TALEP_ILETEN_KULLANICI").toString().equals("")) {
			sqlStr += " AND SDRUSER.MBR_USERCODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TALEP_ILETEN_KULLANICI").toString());
			index++;
		}

		if (bagIn.existsBagKey("TALEP_NO") && !bagIn.get("TALEP_NO").toString().equals("")) {
			sqlStr += " AND MRR.REQUEST_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TALEP_NO").toString());
			index++;
		}

		if (bagIn.existsBagKey("TALEP_ONCELIK") && !bagIn.get("TALEP_ONCELIK").toString().equals("")) {
			sqlStr += " AND MRR.PRIORITY = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TALEP_ONCELIK").toString());
			index++;
		}

		if (bagIn.existsBagKey("TALEP_DURUMU") && !bagIn.get("TALEP_DURUMU").toString().equals("")) {
			sqlStr += " AND MRR.REQUEST_STAT = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TALEP_DURUMU").toString());
			index++;
		}

		if (bagIn.existsBagKey("RAPOR_TURU") && !bagIn.get("RAPOR_TURU").toString().equals("")) {
			String durum = bagIn.get("RAPOR_TURU").toString();
			if (durum.equals("N"))
				sqlStr += " AND MRR.REQUEST_TYPE = 'N' ";
			else if (durum.equals("P"))
				sqlStr += " AND MRR.REQUEST_TYPE = 'P' ";
			else if (durum.equals("V"))
				sqlStr += " AND MRR.REQUEST_TYPE = 'V' ";
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqlStr += " AND TRUNC(MRR.REQ_APPROVAL_TIME) >= TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH1").toString());
			index++;
		}

		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqlStr += " AND TRUNC(MRR.REQ_APPROVAL_TIME) <= TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH2").toString());
			index++;
		}

		sqlStr += " UNION ALL ";
		sqlStr += " SELECT mrr.request_id AS repid, MBR.MBR_ID AS UYE, ";
		sqlStr += " SDRUSER.MBR_USERCODE AS ILETEN_KULLANICI, ";
		sqlStr += " TRIM ( DECODE (SDRUSER.FIRST_NAME, NULL, '', SDRUSER.FIRST_NAME) ";
		sqlStr += " || ' ' ";
		sqlStr += " || DECODE (SDRUSER.LAST_NAME, NULL, '', SDRUSER.LAST_NAME) ";
		sqlStr += " ) AS ILETEN_KULLANICI_AD_SOYAD, ";
		sqlStr += " DECODE (MRR.REQUEST_STAT, ";
		sqlStr += " 'ON', DECODE (MRR.MKK_USERCODE_OID, ";
		sqlStr += " NULL, '', ";
		sqlStr += " (SELECT MKKUSER.MBR_USERCODE ";
		sqlStr += " FROM MBR_USERS MKKUSER ";
		sqlStr += " WHERE MKKUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MKKUSER.OBJID = MRR.MKK_USERCODE_OID) ";
		sqlStr += " ), ";
		sqlStr += " 'RT', DECODE (MRR.MKK_USERCODE_OID, ";
		sqlStr += " NULL, '', ";
		sqlStr += " (SELECT MKKUSER.MBR_USERCODE ";
		sqlStr += " FROM MBR_USERS MKKUSER ";
		sqlStr += " WHERE MKKUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MKKUSER.OBJID = MRR.MKK_USERCODE_OID) ";
		sqlStr += " ), ";
		sqlStr += " 'OK', (SELECT MKKUSER.MBR_USERCODE ";
		sqlStr += " FROM MBR_USERS MKKUSER, MEVITAS_REPORTS MR ";
		sqlStr += " WHERE MKKUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MR.RECORD_STATUS = 'A' ";
		sqlStr += " AND MR.UPL_USERCODE_OID = MKKUSER.OBJID ";
		sqlStr += " AND MR.REQUEST_ID_OID = MRR.OBJID ";
		sqlStr += " AND ROWNUM < 2), ";
		sqlStr += " '' ";
		sqlStr += " ) AS MKK_KULLANICI, ";
		sqlStr += " DECODE ";
		sqlStr += " (MRR.REQUEST_STAT, ";
		sqlStr += " 'ON', DECODE (MRR.MKK_USERCODE_OID, ";
		sqlStr += " NULL, '', ";
		sqlStr += " (SELECT DECODE (MKKUSER.FIRST_NAME, ";
		sqlStr += " NULL, '', ";
		sqlStr += " MKKUSER.FIRST_NAME ";
		sqlStr += " ) ";
		sqlStr += " || ' ' ";
		sqlStr += " || DECODE (MKKUSER.LAST_NAME, ";
		sqlStr += " NULL, '', ";
		sqlStr += " MKKUSER.LAST_NAME ";
		sqlStr += " ) ";
		sqlStr += " FROM MBR_USERS MKKUSER ";
		sqlStr += " WHERE MKKUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MKKUSER.OBJID = MRR.MKK_USERCODE_OID) ";
		sqlStr += " ), ";
		sqlStr += " 'RT', DECODE (MRR.MKK_USERCODE_OID, ";
		sqlStr += " NULL, '', ";
		sqlStr += " (SELECT DECODE (MKKUSER.FIRST_NAME, ";
		sqlStr += " NULL, '', ";
		sqlStr += " MKKUSER.FIRST_NAME ";
		sqlStr += " ) ";
		sqlStr += " || ' ' ";
		sqlStr += " || DECODE (MKKUSER.LAST_NAME, ";
		sqlStr += " NULL, '', ";
		sqlStr += " MKKUSER.LAST_NAME ";
		sqlStr += " ) ";
		sqlStr += " FROM MBR_USERS MKKUSER ";
		sqlStr += " WHERE MKKUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MKKUSER.OBJID = MRR.MKK_USERCODE_OID) ";
		sqlStr += " ), ";
		sqlStr += " 'OK', (SELECT DECODE (MKKUSER.FIRST_NAME, ";
		sqlStr += " NULL, '', ";
		sqlStr += " MKKUSER.FIRST_NAME ";
		sqlStr += " ) ";
		sqlStr += " || ' ' ";
		sqlStr += " || DECODE (MKKUSER.LAST_NAME, ";
		sqlStr += " NULL, '', ";
		sqlStr += " MKKUSER.LAST_NAME ";
		sqlStr += " ) ";
		sqlStr += " FROM MBR_USERS MKKUSER, MEVITAS_REPORTS MR ";
		sqlStr += " WHERE MKKUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MR.RECORD_STATUS = 'A' ";
		sqlStr += " AND MR.UPL_USERCODE_OID = MKKUSER.OBJID ";
		sqlStr += " AND MR.REQUEST_ID_OID = MRR.OBJID ";
		sqlStr += " AND ROWNUM < 2), ";
		sqlStr += " '' ";
		sqlStr += " ) AS MKK_KULLANICI_AD_SOYAD, ";
		sqlStr += " DECODE (MRR.REQUEST_STAT, 'IP', '', TO_CHAR (MRR.REQ_APPROVAL_TIME, 'DD/MM/YYYY')) AS TALEP_TARIHI, ";
		sqlStr += " PR.REPORT_ID AS TALEP_KONUSU, PR.REPORT_NAME AS TALEP_ICERIK, ";
		sqlStr += " MRR.REQUEST_ID AS TALEP_NO, ";
		sqlStr += " TO_CHAR(MRR.REQ_CLOSE_DATE, 'DD/MM/YYYY') AS TALEP_KAPATMA_TARIHI, ";
		sqlStr += " DECODE (MRR.COMM_EXMPT, 'Y','Evet', 'N','Hayır') AS KOMISYON_MUAFIYET, ";
		sqlStr += " DECODE (MRR.REQUEST_STAT, ";
		sqlStr += " 'GR', 'İlk Giriş', ";
		sqlStr += " 'GO', 'Açık', ";
		sqlStr += " 'ON', 'Onaylandı', ";
		sqlStr += " 'IP', 'İptal', ";
		sqlStr += " 'RT', 'Reddedildi', ";
		sqlStr += " 'PI', 'Periyodik İptal', ";
		sqlStr += " 'OK', 'Karşılandı' ";
		sqlStr += " ) AS TALEP_DURUMU, ";
		sqlStr += " DECODE (MRR.REQUEST_TYPE, 'N', 'Normal Talep', 'P', 'Periyodik Talep', 'V', 'Özellikli Talep') AS RAPOR_TURU, ";
		sqlStr += " DECODE (MRR.PRIORITY, 1, 'Çok Öncelikli', '2', 'Öncelikli', '3', 'Az Öncelikli') AS TALEP_ONCELIK, ";
		sqlStr += " MRR.ACIKLAMA AS RET_ACIKLAMA, ";
		sqlStr += " MRR.CLOSE_REQUEST_DEF AS TALEP_KAPAMA_ACIKLAMA, MRR.FILE_NAME DOSYA_ADI ";
		sqlStr += " FROM MEVITAS_REPORT_REQUESTS MRR, MEMBERS MBR, MBR_USERS SDRUSER, PERIODICAL_REPORTS PR ";
		sqlStr += " WHERE MRR.RECORD_STATUS = 'A' ";
		sqlStr += " AND MBR.RECORD_STATUS = 'A' ";
		sqlStr += " AND SDRUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MRR.MBR_ID_OID = MBR.OBJID ";
		sqlStr += " AND MRR.SDR_USERCODE_OID = SDRUSER.OBJID ";
		sqlStr += " AND mrr.REQUEST_TYPE = 'P' ";
		sqlStr += " AND mrr.REPORT_ID_OID = pr.OBJID ";
		sqlStr += " AND pr.RECORD_STATUS = 'A' ";
		sqlStr += " AND MRR.REQUEST_STAT <> 'GR' ";

		if (bagIn.existsBagKey("TALEP_ILETEN_UYE") && !bagIn.get("TALEP_ILETEN_UYE").toString().equals("")) {
			sqlStr += " AND MBR.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TALEP_ILETEN_UYE").toString());
			index++;
		}

		if (bagIn.existsBagKey("TALEP_ILETEN_KULLANICI") && !bagIn.get("TALEP_ILETEN_KULLANICI").toString().equals("")) {
			sqlStr += " AND SDRUSER.MBR_USERCODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TALEP_ILETEN_KULLANICI").toString());
			index++;
		}

		if (bagIn.existsBagKey("TALEP_NO") && !bagIn.get("TALEP_NO").toString().equals("")) {
			sqlStr += " AND MRR.REQUEST_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TALEP_NO").toString());
			index++;
		}

		if (bagIn.existsBagKey("TALEP_ONCELIK") && !bagIn.get("TALEP_ONCELIK").toString().equals("")) {
			sqlStr += " AND MRR.PRIORITY = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TALEP_ONCELIK").toString());
			index++;
		}

		if (bagIn.existsBagKey("TALEP_DURUMU") && !bagIn.get("TALEP_DURUMU").toString().equals("")) {
			sqlStr += " AND MRR.REQUEST_STAT = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TALEP_DURUMU").toString());
			index++;
		}

		if (bagIn.existsBagKey("RAPOR_TURU") && !bagIn.get("RAPOR_TURU").toString().equals("")) {
			String durum = bagIn.get("RAPOR_TURU").toString();
			if (durum.equals("N"))
				sqlStr += " AND MRR.REQUEST_TYPE = 'N' ";
			else if (durum.equals("P"))
				sqlStr += " AND MRR.REQUEST_TYPE = 'P' ";
			else if (durum.equals("V"))
				sqlStr += " AND MRR.REQUEST_TYPE = 'V' ";
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqlStr += " AND TRUNC(MRR.REQ_APPROVAL_TIME) >= TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH1").toString());
			index++;
		}

		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqlStr += " AND TRUNC(MRR.REQ_APPROVAL_TIME) <= TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH2").toString());
			index++;
		}
		sqlStr += " ORDER BY repid ) ";

		boolean iswhere = false;

		if (bagIn.existsBagKey("MKK_KULLANICI") && !bagIn.get("MKK_KULLANICI").toString().equals("")) {
			if (iswhere)
				sqlStr += " AND ";
			else
				sqlStr += " WHERE ";
			sqlStr += " MKK_KULLANICI = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MKK_KULLANICI").toString());
			index++;
			iswhere = true;
		}

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}

}
