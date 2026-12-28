/*
 * Created on 12.Eki.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP167 report.
 * 
 * @author seren
 *
 */
public class RP167 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		String selectStr = "";
		SP sqlSp = new SP();
		SP whereSP = whereStatement(bagIn);
		String whereStr = whereSP.getAsString("WHERE_STR");

		selectStr = selectStr + "SELECT /* RP167 - Sicil Şifre Basım Bilgi Raporu */ ";
		selectStr = selectStr + "INV.REGISTRY_NO SICIL_NO, ";
		selectStr = selectStr + "(INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE) ADSOYADUNVAN, ";
		selectStr = selectStr + "MBR.MBR_ID UYE_KODU, ";
		selectStr = selectStr + "MU.MBR_USERCODE TALEP_KULLANICI, ";
		selectStr = selectStr + "DECODE(IRPR.PWD_PRINT_STAT, 'E', 'EVET', 'H', 'HAYIR','B','B') SIFRE_BASIM_BILGISI, ";
		selectStr = selectStr + "TO_CHAR(IRPR.PWD_PRINT_DATE,'DD/MM/YYYY') SIFRE_BASIM_TARIHI, ";
		selectStr = selectStr + "DECODE(IRPR.PWD_SEND_STAT, 'E', 'EVET', 'H', 'HAYIR') SIFRE_GONDERIM_BILGISI, ";
		selectStr = selectStr + "TO_CHAR(IRPR.PWD_SEND_DATE,'DD/MM/YYYY') SIFRE_GONDERIM_TARIHI, ";
		selectStr = selectStr + "DECODE(IRPR.PWD_ARRIVAL_STAT, 'E', 'EVET', 'H', 'HAYIR', 'B', 'BULUNAMADI') SIFRE_ULASIM_BILGISI, ";
		selectStr = selectStr + "TO_CHAR(IRPR.PWD_ARRIVAL_DATE,'DD/MM/YYYY') SIFRE_ULASIM_TARIHI, ";
		selectStr = selectStr
				+ "DECODE(IRPR.COMM_COLLECT_STAT, 'E', 'EVET', 'H', 'HAYIR', 'T', 'TAHAKKUK', 'X', 'X', 'F', 'F') KOMISYON_TAHSIL_DURUMU, ";
		selectStr = selectStr + "TO_CHAR(IRPR.COMM_COLLECT_DATE,'DD/MM/YYYY') KOMISYON_TAHAKKUK_TARIHI, ";
		selectStr = selectStr + "TO_CHAR(IRPR.REQ_DATE,'DD/MM/YYYY') TALEP_TARIHI, ";
		selectStr = selectStr + "IRPR.POSTAL_BARCODE POSTA_BARKOD, ";
		selectStr = selectStr + "TO_CHAR(irpr.last_change_date,'DD/MM/YYYY HH24:MI:SS') GUNCELLENME_TARIHI, ";
		selectStr = selectStr + "TO_CHAR(irpr.creation_date,'DD/MM/YYYY HH24:MI:SS') YARATILMA_TARIHI,";
		selectStr = selectStr + "DECODE(IRPR.OP_STAT, 'A', 'AKTIF', 'P', 'PASIF','B','B') SIFRE_DURUMU, ";
		selectStr = selectStr + "(SELECT MBR_USERCODE FROM MBR_USERS WHERE OBJID=IRPR.UPD_MBR_USERCODE_OID) GUNCELLEYEN_KULLANICI ";
		selectStr = selectStr + whereStr;

		sqlSp.put("SQL_STR", selectStr);
		sqlSp.putAll(whereSP);
		return sqlSp;

	}

	private static final SP whereStatement(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		int index = 0;

		StringBuilder whereStrBuff = new StringBuilder();

		whereStrBuff.append("FROM ");
		whereStrBuff.append("INVESTORS INV, ");
		whereStrBuff.append("INV_REG_PASSWD_REQ IRPR,  ");
		whereStrBuff.append("MEMBERS MBR,  ");
		whereStrBuff.append("MBR_USERS MU  ");
		whereStrBuff.append("WHERE  ");
		whereStrBuff.append("IRPR.RECORD_STATUS = 'A'  ");
		whereStrBuff.append("AND MBR.RECORD_STATUS = 'A'  ");
		whereStrBuff.append("AND INV.RECORD_STATUS = 'A'  ");
		whereStrBuff.append("AND MU.RECORD_STATUS = 'A'  ");
		whereStrBuff.append("AND INV.OBJID = IRPR.REGISTRY_NO_OID  ");
		whereStrBuff.append("AND MBR.OBJID = IRPR.MBR_ID_OID  ");
		whereStrBuff.append("AND MU.OBJID = IRPR.MBR_USERCODE_OID  ");

		if (bagIn.existsBagKey("IS_TEST_USER") && bagIn.existsBagKey("MEMBER_TEST") && "1".equals(bagIn.get("IS_TEST_USER").toString())) {
			whereStrBuff.append(" and MBR.MBR_ID = '" + bagIn.get("MEMBER_TEST").toString() + "'");
		}

		String TALEP_TARIHI = bagIn.get("TALEP_TARIHI").toString();
		String TALEP_TARIHI2 = bagIn.get("TALEP_TARIHI2").toString();
		if (!(TALEP_TARIHI.equals("") || TALEP_TARIHI2.equals(""))) {
			whereStrBuff.append(" AND NVL(TO_CHAR(IRPR.REQ_DATE, 'YYYYMMDD'), ?) BETWEEN NVL(?, '00010101') AND NVL(?, '99991231') ");
			spOut.put("PARAMS", index++, "-1", new MKKDateTime(true).toDateString());
			spOut.put("PARAMS", index++, "-1", TALEP_TARIHI);
			spOut.put("PARAMS", index++, "-1", TALEP_TARIHI2);
		}

		String SICIL_NO = bagIn.get("SICIL_NO").toString();
		String SICIL_NO2 = bagIn.get("SICIL_NO2").toString();
		if (!SICIL_NO.equals("")) {
			whereStrBuff.append("AND INV.REGISTRY_NO BETWEEN NVL(?, 0) AND NVL(?, 99999999999999999999) ");
			spOut.put("PARAMS", index++, "-1", SICIL_NO);
			spOut.put("PARAMS", index++, "-1", SICIL_NO2);
		}

		String SIFRE_BASIM_BILGISI = bagIn.get("SIFRE_BASIM_BILGISI").toString();
		if (!SIFRE_BASIM_BILGISI.equals("")) {
			whereStrBuff.append("AND IRPR.PWD_PRINT_STAT LIKE NVL(?, '%') ");
			spOut.put("PARAMS", index++, "-1", SIFRE_BASIM_BILGISI);
		}

		String SIFRE_DURUMU = bagIn.get("SIFRE_DURUMU").toString();
		if (!SIFRE_DURUMU.equals("")) {
			whereStrBuff.append("AND IRPR.OP_STAT =? ");
			spOut.put("PARAMS", index++, "-1", SIFRE_DURUMU);
		}

		String SIFRE_GONDERIM_BILGISI = bagIn.get("SIFRE_GONDERIM_BILGISI").toString();
		if (!SIFRE_GONDERIM_BILGISI.equals("")) {
			whereStrBuff.append("AND IRPR.PWD_SEND_STAT LIKE NVL(?, '%') ");
			spOut.put("PARAMS", index++, "-1", SIFRE_GONDERIM_BILGISI);
		}

		String SIFRE_ULASIM_BILGISI = bagIn.get("SIFRE_ULASIM_BILGISI").toString();
		if (!SIFRE_ULASIM_BILGISI.equals("")) {
			whereStrBuff.append("AND IRPR.PWD_ARRIVAL_STAT LIKE NVL(?, '%') ");
			spOut.put("PARAMS", index++, "-1", SIFRE_ULASIM_BILGISI);
		}

		String tmpParam;

		tmpParam = bagIn.get("SIFRE_BASIM_TARIHI").toString();
		if (!tmpParam.equals("")) {
			whereStrBuff.append("AND IRPR.PWD_PRINT_DATE BETWEEN TO_DATE(NVL(?, '00010101'), 'YYYYMMDD') AND " +
					"TO_DATE(NVL(?, '99991231'), 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", tmpParam);
			spOut.put("PARAMS", index++, "-1", tmpParam);
		}

		tmpParam = bagIn.get("SIFRE_GONDERIM_TARIHI").toString();
		if (!tmpParam.equals("")) {
			whereStrBuff.append("AND IRPR.PWD_SEND_DATE BETWEEN TO_DATE(NVL(?, '00010101'), 'YYYYMMDD') AND " +
					"TO_DATE(NVL(?, '99991231'), 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", tmpParam);
			spOut.put("PARAMS", index++, "-1", tmpParam);
		}

		tmpParam = bagIn.get("SIFRE_ULASIM_TARIHI").toString();
		if (!tmpParam.equals("")) {
			whereStrBuff.append("AND IRPR.PWD_ARRIVAL_DATE BETWEEN TO_DATE(NVL(?, '00010101'), 'YYYYMMDD') AND " +
					"TO_DATE(NVL(?, '99991231'), 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", tmpParam);
			spOut.put("PARAMS", index++, "-1", tmpParam);
		}

		tmpParam = bagIn.get("KOMISYON_TAHSIL_DURUMU").toString();
		if (!tmpParam.equals("")) {
			whereStrBuff.append("AND IRPR.COMM_COLLECT_STAT LIKE NVL(?, '%') ");
			spOut.put("PARAMS", index++, "-1", tmpParam);
		}

		tmpParam = bagIn.get("KOMISYON_TAHAKKUK_TARIHI").toString();
		if (!tmpParam.equals("")) {
			whereStrBuff.append("AND IRPR.COMM_COLLECT_DATE BETWEEN TO_DATE(NVL(?, '00010101'), 'YYYYMMDD') AND " +
					"TO_DATE(NVL(?, '99991231'), 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", tmpParam);
			spOut.put("PARAMS", index++, "-1", tmpParam);
		}

		tmpParam = bagIn.get("POSTA_BARKOD").toString();
		if (!tmpParam.equals("")) {
			whereStrBuff.append("AND IRPR.POSTAL_BARCODE LIKE NVL(?, '%') ");
			spOut.put("PARAMS", index++, "-1", tmpParam);
		}
		// Talep Eden Kullanici BATCH ISE System_batch_user gelecek , eger
		// degilse mbr_usercode_oid gelecek

		tmpParam = bagIn.get("NEDENI").toString();
		if (!tmpParam.equals("")) {
			if (tmpParam.equals("TA")) {
				tmpParam = bagIn.get("TALEP_EDEN_KULLANICI").toString();

				if (!tmpParam.equals("")) {
					whereStrBuff.append("AND IRPR.MBR_USERCODE_OID=(SELECT MU.OBJID FROM MBR_USERS MU WHERE MU.MBR_USERCODE=?)  ");
					spOut.put("PARAMS", index++, "-1", tmpParam);
				}
				else {

					// eger talep eden kullanici kismi bos ise tum talep eden
					// kullanicilar gelsin
					whereStrBuff.append("AND IRPR.MBR_USERCODE_OID != 'SYSTEM_BATCH_USER'  ");

				}
			}
			else {
				whereStrBuff.append("AND IRPR.MBR_USERCODE_OID = ? ");
				spOut.put("PARAMS", index++, "-1", tmpParam);

			}
		}

		whereStrBuff.append(" order by guncellenme_tarihi desc");

		spOut.put("WHERE_STR", whereStrBuff.toString());
		return spOut;
	}
}
