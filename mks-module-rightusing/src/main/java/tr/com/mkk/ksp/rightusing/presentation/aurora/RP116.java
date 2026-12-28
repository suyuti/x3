/*
 * Created on 07.Tem.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author hpekgoz
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP116 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();
		String strSql = "/* RP116 Mahsup istemeyen üye / yatırımcı raporu */ " +
				"SELECT " +
				"MAHSUP_UW_INVS.MAHSUP_REF_NO AS REF_NO, " +
				"MEMBERS.MBR_ID AS UYE_KODU,  " +
				"ACCS_IN_MBRS.MBR_ACC_NO AS HESAP_NO, " +
				"MICS.MIC AS MIC_CODE, " +
				"ISINS.ISIN AS ISIN_CODE, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM " +
				"FROM " +
				"MAHSUP_UW_INVS, " +
				"MEMBERS, " +
				"ACCS_IN_MBRS, " +
				"ISINS, " +
				"MICS, " +
				"SEC_ADDITIONAL_DEFS " +
				"WHERE " +
				"MAHSUP_UW_INVS.RECORD_STATUS = 'A' " +
				"AND  MEMBERS.RECORD_STATUS = 'A' " +
				"AND	 (ACCS_IN_MBRS.RECORD_STATUS = 'A' OR ACCS_IN_MBRS.RECORD_STATUS IS NULL) " +
				"AND	 (ISINS.RECORD_STATUS = 'A' OR ISINS.RECORD_STATUS IS NULL) " +
				"AND	 MICS.RECORD_STATUS = 'A' " +
				"AND	 (SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' OR SEC_ADDITIONAL_DEFS.RECORD_STATUS IS NULL) " +
				"AND	 MAHSUP_UW_INVS.INV_ACC_ID_OID = ACCS_IN_MBRS.CSD_ACC_ID_OID(+) " +
				"AND	 MAHSUP_UW_INVS.ISIN_OID = ISINS.OBJID(+) " +
				"AND	 MAHSUP_UW_INVS.ADD_DEF_CODE_OID = SEC_ADDITIONAL_DEFS.OBJID(+) " +
				"AND	 MAHSUP_UW_INVS.MIC_OID = MICS.OBJID " +
				"AND	 MAHSUP_UW_INVS.MBR_ID_OID = MEMBERS.OBJID " +
				"AND	 (MEMBERS.MBR_ID = ? OR ? IS NULL) " +
				"AND	 (ACCS_IN_MBRS.MBR_ACC_NO = ? OR ? IS NULL) " +
				"AND	 (MICS.MIC = ? OR ? IS NULL) " +
				"AND	 (ISINS.ISIN = ? OR ? IS NULL) " +
				"AND	 (SEC_ADDITIONAL_DEFS.ADD_DEF_CODE = ? OR ? IS NULL) ";

		strSql += "ORDER BY MAHSUP_UW_INVS.CREATION_DATE, HESAP_NO, ISIN";

		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppUye").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppUye").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppHesapNo").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppHesapNo").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppMic").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppMic").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppEkTanim").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppEkTanim").toString());

		spOut.put("SQL_STR", strSql);
		return spOut;
	}
}
