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
public class RP237 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		sqlStr += " SELECT * from (";
		sqlStr += " SELECT MBR.MBR_ID AS UYE, SDRUSER.MBR_USERCODE AS ILETEN_KULLANICI, ";
		sqlStr += " TRIM ( DECODE (SDRUSER.FIRST_NAME, NULL, '', SDRUSER.FIRST_NAME) ";
		sqlStr += " || ' ' ";
		sqlStr += " || DECODE (SDRUSER.LAST_NAME, NULL, '', SDRUSER.LAST_NAME) ";
		sqlStr += " ) AS ILETEN_KULLANICI_AD_SOYAD, ";
		sqlStr += " TO_CHAR (MRR.REQ_APPROVAL_TIME, 'DD/MM/YYYY') AS TALEP_TARIHI, ";
		sqlStr += " MRR.REQUEST_TITLE AS TALEP_KONUSU, REPLACE (REPLACE (MRR.REQUEST_CONTENT, CHR (13), ' '), CHR (10), ' ') AS TALEP_ICERIK, ";
		sqlStr += " MRR.REQUEST_ID AS TALEP_NO, ";
		sqlStr += " DECODE (MRR.REQUEST_STAT, ";
		sqlStr += " 'GR', 'İlk Giriş', ";
		sqlStr += " 'GO', 'Açık', ";
		sqlStr += " 'ON', 'Onaylandı', ";
		sqlStr += " 'IP', 'İptal', ";
		sqlStr += " 'RT', 'Reddedildi', ";
		sqlStr += " 'OK', 'Karşılandı' ";
		sqlStr += " ) AS TALEP_DURUMU, ";
		sqlStr += " DECODE (MRR.REQUEST_TYPE, 'N', 'Normal Talep','P', 'Periyodik Talep','Y','Y.S. Piyasası') AS RAPOR_TURU, ";
		sqlStr += " MF.FOLDER_NAME AS DIZIN, MR.FILE_NAME AS YUKLENEN_DOSYA, ";
		sqlStr += " TO_CHAR (MR.UPLOAD_TIME, 'DD/MM/YYYY') AS YUKLEME_TARIHI, ";
		sqlStr += " UPLUSER.MBR_USERCODE AS YUKLEYEN_KULLANICI, ";
		sqlStr += " TRIM ( DECODE (UPLUSER.FIRST_NAME, NULL, '', UPLUSER.FIRST_NAME) ";
		sqlStr += " || ' ' ";
		sqlStr += " || DECODE (UPLUSER.LAST_NAME, NULL, '', UPLUSER.LAST_NAME) ";
		sqlStr += " ) AS YUKLEYEN_KULLANICI_AD_SOYAD ";
		sqlStr += " FROM MEVITAS_REPORT_REQUESTS MRR, ";
		sqlStr += " MEVITAS_REPORTS MR, ";
		sqlStr += " MEMBERS MBR, ";
		sqlStr += " MBR_USERS SDRUSER, ";
		sqlStr += " MBR_USERS UPLUSER, ";
		sqlStr += " MEMBER_FOLDERS MF ";
		sqlStr += " WHERE MRR.RECORD_STATUS = 'A' ";
		sqlStr += " AND MR.RECORD_STATUS = 'A' ";
		sqlStr += " AND MBR.RECORD_STATUS = 'A' ";
		sqlStr += " AND SDRUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND UPLUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MF.RECORD_STATUS = 'A' ";
		sqlStr += " AND MR.REQUEST_ID_OID = MRR.OBJID ";
		sqlStr += " AND MRR.MBR_ID_OID = MBR.OBJID ";
		sqlStr += " AND MRR.SDR_USERCODE_OID = SDRUSER.OBJID ";
		sqlStr += " AND MR.UPL_USERCODE_OID = UPLUSER.OBJID ";
		sqlStr += " AND MRR.FOLDER_ID_OID = MF.OBJID ";
		sqlStr += " AND mrr.REQUEST_TYPE in ('N','Y') ";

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

		if (bagIn.existsBagKey("YUKLEME_TARIHI") && !bagIn.get("YUKLEME_TARIHI").toString().equals("")) {
			sqlStr += " AND TRUNC(MR.UPLOAD_TIME) = TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("YUKLEME_TARIHI").toString());
			index++;
		}

		if (bagIn.existsBagKey("YUKLEYEN_KULLANICI") && !bagIn.get("YUKLEYEN_KULLANICI").toString().equals("")) {
			sqlStr += " AND UPLUSER.MBR_USERCODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("YUKLEYEN_KULLANICI").toString());
			index++;
		}

		sqlStr += " UNION ALL ";

		sqlStr += " SELECT MBR.MBR_ID AS UYE, SDRUSER.MBR_USERCODE AS ILETEN_KULLANICI, ";
		sqlStr += " TRIM ( DECODE (SDRUSER.FIRST_NAME, NULL, '', SDRUSER.FIRST_NAME) ";
		sqlStr += " || ' ' ";
		sqlStr += " || DECODE (SDRUSER.LAST_NAME, NULL, '', SDRUSER.LAST_NAME) ";
		sqlStr += " ) AS ILETEN_KULLANICI_AD_SOYAD, ";
		sqlStr += " TO_CHAR (MRR.REQ_APPROVAL_TIME, 'DD/MM/YYYY') AS TALEP_TARIHI, ";
		sqlStr += " PR.REPORT_ID AS TALEP_KONUSU,pr.REPORT_NAME AS TALEP_ICERIK, ";
		sqlStr += " MRR.REQUEST_ID AS TALEP_NO, ";
		sqlStr += " DECODE (MRR.REQUEST_STAT, ";
		sqlStr += " 'GR', 'İlk Giriş', ";
		sqlStr += " 'GO', 'Açık', ";
		sqlStr += " 'ON', 'Onaylandı', ";
		sqlStr += " 'IP', 'İptal', ";
		sqlStr += " 'RT', 'Reddedildi', ";
		sqlStr += " 'OK', 'Karşılandı' ";
		sqlStr += " ) AS TALEP_DURUMU, ";
		sqlStr += " DECODE (MRR.REQUEST_TYPE, 'N', 'Normal Talep','P', 'Periyodik Talep','Y','Y.S. Piyasası') AS RAPOR_TURU, ";
		sqlStr += " MF.FOLDER_NAME AS DIZIN, MR.FILE_NAME AS YUKLENEN_DOSYA, ";
		sqlStr += " TO_CHAR (MR.UPLOAD_TIME, 'DD/MM/YYYY') AS YUKLEME_TARIHI, ";
		sqlStr += " UPLUSER.MBR_USERCODE AS YUKLEYEN_KULLANICI, ";
		sqlStr += " TRIM ( DECODE (UPLUSER.FIRST_NAME, NULL, '', UPLUSER.FIRST_NAME) ";
		sqlStr += " || ' ' ";
		sqlStr += " || DECODE (UPLUSER.LAST_NAME, NULL, '', UPLUSER.LAST_NAME) ";
		sqlStr += " ) AS YUKLEYEN_KULLANICI_AD_SOYAD ";
		sqlStr += " FROM MEVITAS_REPORT_REQUESTS MRR, ";
		sqlStr += " MEVITAS_REPORTS MR, ";
		sqlStr += " PERIODICAL_REPORTS PR, ";
		sqlStr += " MEMBERS MBR, ";
		sqlStr += " MBR_USERS SDRUSER, ";
		sqlStr += " MBR_USERS UPLUSER, ";
		sqlStr += " MEMBER_FOLDERS MF ";
		sqlStr += " WHERE MRR.RECORD_STATUS = 'A' ";
		sqlStr += " AND MR.RECORD_STATUS = 'A' ";
		sqlStr += " AND PR.RECORD_STATUS = 'A' ";
		sqlStr += " AND MBR.RECORD_STATUS = 'A' ";
		sqlStr += " AND SDRUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND UPLUSER.RECORD_STATUS = 'A' ";
		sqlStr += " AND MF.RECORD_STATUS = 'A' ";
		sqlStr += " AND MR.REQUEST_ID_OID = MRR.OBJID ";
		sqlStr += " AND MRR.MBR_ID_OID = MBR.OBJID ";
		sqlStr += " AND MRR.SDR_USERCODE_OID = SDRUSER.OBJID ";
		sqlStr += " AND MR.UPL_USERCODE_OID = UPLUSER.OBJID ";
		sqlStr += " AND MRR.REQUEST_TYPE = 'P' ";
		sqlStr += " AND MRR.REPORT_ID_OID = PR.OBJID ";
		sqlStr += " AND MRR.FOLDER_ID_OID = MF.OBJID ";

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

		if (bagIn.existsBagKey("YUKLEME_TARIHI") && !bagIn.get("YUKLEME_TARIHI").toString().equals("")) {
			sqlStr += " AND TRUNC(MR.UPLOAD_TIME) = TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("YUKLEME_TARIHI").toString());
			index++;
		}

		if (bagIn.existsBagKey("YUKLEYEN_KULLANICI") && !bagIn.get("YUKLEYEN_KULLANICI").toString().equals("")) {
			sqlStr += " AND UPLUSER.MBR_USERCODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("YUKLEYEN_KULLANICI").toString());
			index++;
		}
		sqlStr += ") A ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}

}
