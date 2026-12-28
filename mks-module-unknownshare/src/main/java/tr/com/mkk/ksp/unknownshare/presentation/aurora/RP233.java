/*
 * Created on 31.Oca.2005
 */
package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author abaser
 */
public class RP233 extends AbstractReport {

	/**
	 * 
	 */

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();
		int index = 0;

		StringBuilder sqlStrBuffer = new StringBuilder("");

		sqlStrBuffer.append("SELECT  /* RP233 Bilinmeyen Paylar */");

		sqlStrBuffer.append("s.REF_NO DUZELTME_NO,  decode(s.op_stat,'GR','Giriş','ON', 'Onay', 'IP', 'İptal') ISLEM_TURU, ");
		sqlStrBuffer.append("TO_CHAR(s.PROCESS_DATE,'DD/MM/YYYY') ISLEM_TARIHI,    ");
		sqlStrBuffer.append("mbr.MBR_ID UYE, aim.MBR_ACC_NO HESAP, i.ISIN ISIN, sad.ADD_DEF_CODE EK_TANIM, ");
		sqlStrBuffer.append("s.SERIES TERTIB, s.SERIES_GROUP TERTIB_GRUBU, s.NOMINEE_BEARER NAMA_HAMILINE,  ");
		sqlStrBuffer.append("s.KUPUR KUPUR, s.START_SERIALNO BAS_SERI_NO, s.END_SERIALNO BIT_SERI_NO, c.CURR_CODE DOVIZ_KODU, ");
		sqlStrBuffer.append("s.DIVIDENT_COUPONNO TEMETTU_KUPON_NO, s.PREEMPTIVE_COUPONNO YENI_PAY_ALMA,  ");
		sqlStrBuffer.append(
				"s.DEMAT_REF_NO KAYDILESME_REF_NO, TO_CHAR(se.APPROVAL_DATE,'DD/MM/YYYY') KAYDILESME_TARIHI, s.AMOUNT ADET, s.STATUS_CODE DURUM_KODU ");
		sqlStrBuffer.append("FROM SEC_DEMATERIAL_UPDATE_ENTRIES s, SEC_DEMATERIAL_ENTRIES se ,   ");
		sqlStrBuffer.append("MEMBERS mbr,ACCS_IN_MBRS aim, ISINS_MICS im,  ");
		sqlStrBuffer.append("ISINS i, SEC_ADDITIONAL_DEFS sad, CURRENCIES c ");
		sqlStrBuffer.append("WHERE s.MBR_ID_OID=mbr.OBJID ");
		sqlStrBuffer.append("and s.INV_ACC_NO_OID=aim.CSD_ACC_ID_OID ");
		sqlStrBuffer.append("and aim.MBR_ID_OID=mbr.OBJID ");
		sqlStrBuffer.append("and s.ISIN_MIC_OID=im.OBJID ");
		sqlStrBuffer.append("and im.ISIN_OID=i.OBJID ");
		sqlStrBuffer.append("and s.ADD_DEF_CODE_OID=sad.OBJID ");
		sqlStrBuffer.append("and c.OBJID=s.CURR_CODE_OID ");
		sqlStrBuffer.append("and s.SEC_DEMAT_ENTRY_OID=se.OBJID ");
		sqlStrBuffer.append("AND S.RECORD_STATUS='A' ");
		sqlStrBuffer.append("AND se.RECORD_STATUS='A' ");
		sqlStrBuffer.append("and mbr.RECORD_STATUS='A' ");
		sqlStrBuffer.append("and aim.RECORD_STATUS='A' ");
		sqlStrBuffer.append("and im.RECORD_STATUS='A' ");
		sqlStrBuffer.append("and i.RECORD_STATUS='A' ");
		sqlStrBuffer.append("and sad.RECORD_STATUS='A' ");
		sqlStrBuffer.append("and c.RECORD_STATUS='A' ");

		// Tarih_1
		String tarih_1 = bagIn.get("TARIH_1").toString();
		if (!tarih_1.equals("")) {
			sqlStrBuffer.append(" AND trunc(s.PROCESS_DATE)>=to_date(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", tarih_1);
		}

		// Tarih_2
		String tarih_2 = bagIn.get("TARIH_2").toString();
		if (!tarih_2.equals("")) {
			sqlStrBuffer.append(" AND trunc(s.PROCESS_DATE)<=to_date(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", tarih_2);
		}

		// KURUM_KODU
		String kurumKodu = bagIn.get("KURUM_KODU").toString();
		if (!kurumKodu.equals("")) {
			sqlStrBuffer.append(" and mbr.MBR_ID=? ");
			spOut.put("PARAMS", index++, "-1", kurumKodu);
		}

		// HESAP_NO
		String hesapNo = bagIn.get("HESAP_NO").toString();
		if (!hesapNo.equals("")) {
			sqlStrBuffer.append(" and aim.MBR_ACC_NO=? ");
			spOut.put("PARAMS", index++, "-1", hesapNo);
		}

		// KAYDILESME_REF_NO
		String kaydilesmeRefNo = bagIn.get("KAYDILESME_REF_NO").toString();
		if (!kaydilesmeRefNo.equals("")) {
			sqlStrBuffer.append(" and s.DEMAT_REF_NO=?  ");
			spOut.put("PARAMS", index++, "-1", kaydilesmeRefNo);
		}

		// TERTIB
		String tertib = bagIn.get("TERTIP").toString();
		if (!tertib.equals("")) {
			sqlStrBuffer.append(" and s.SERIES=?  ");
			spOut.put("PARAMS", index++, "-1", tertib);
		}

		// KUPUR
		String kupur = bagIn.get("KUPUR").toString();
		if (!kupur.equals("")) {
			sqlStrBuffer.append(" and s.KUPUR=?  ");
			spOut.put("PARAMS", index++, "-1", kupur);
		}

		// ISIN
		String isin = bagIn.get("ISIN").toString();
		if (!isin.equals("")) {
			sqlStrBuffer.append(" and i.ISIN=?  ");
			spOut.put("PARAMS", index++, "-1", isin);
		}

		sqlStrBuffer.append(" ORDER BY S.REF_NO, S.OP_STAT ");

		spOut.put("SQL_STR", sqlStrBuffer.toString());

		return spOut;

	}

}
