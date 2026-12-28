/*
 * Created on 30.Mar.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author meroglu
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP256 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;

		StringBuilder sqlBuffer = new StringBuilder("");
		sqlBuffer.append(" SELECT TO_CHAR (IE.IMKB_DATE, 'DD/MM/YYYY') IMKB_DATE, MCS.MIC MIC, ");
		sqlBuffer.append(" ISN.ISIN ISIN, ISN.ISIN_DESC ISIN_DESC, ME.ENDEKS_CODE ENDEKS, ");
		sqlBuffer.append(" ME.ENDEKS_DESC ENDEKS_ACIKLAMA, ");
		sqlBuffer.append(" DECODE (IE.OP_STAT, 'GR', 'Aktif', 'IP', 'Pasif') DURUM_KODU, ");
		sqlBuffer.append(" MFGR.FUNC_DESC ISLEM_GR, MUGR.MBR_USERCODE KULLANICI_GR, ");
		sqlBuffer.append(" TO_CHAR (MGR.RECEIVED_DATE, 'DD/MM/YYYY') TARIH_GR, ");
		sqlBuffer.append(" MFIP.FUNC_DESC ISLEM_IP, MUIP.MBR_USERCODE KULLANICI_IP, ");
		sqlBuffer.append(" TO_CHAR (MIP.RECEIVED_DATE, 'DD/MM/YYYY') TARIH_IP ");
		sqlBuffer.append(" FROM ISIN_ENDEKS IE, ");
		sqlBuffer.append(" MIC_ENDEKS ME, ");
		sqlBuffer.append(" ISINS_MICS IM, ");
		sqlBuffer.append(" ISINS ISN, ");
		sqlBuffer.append(" MICS MCS, ");
		sqlBuffer.append(" MESSAGES MGR, ");
		sqlBuffer.append(" MESSAGES MIP, ");
		sqlBuffer.append(" MSG_FUNCTIONS MFGR, ");
		sqlBuffer.append(" MSG_FUNCTIONS MFIP, ");
		sqlBuffer.append(" MBR_USERS MUGR, ");
		sqlBuffer.append(" MBR_USERS MUIP ");
		sqlBuffer.append(" WHERE IM.RECORD_STATUS = 'A'  ");
		sqlBuffer.append(" AND ISN.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND MCS.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND MGR.RECORD_STATUS(+) = 'A' ");
		sqlBuffer.append(" AND MIP.RECORD_STATUS(+) = 'A' ");
		sqlBuffer.append(" AND MFGR.RECORD_STATUS(+) = 'A' ");
		sqlBuffer.append(" AND MFIP.RECORD_STATUS(+) = 'A' ");
		sqlBuffer.append(" AND MUGR.RECORD_STATUS(+) = 'A' ");
		sqlBuffer.append(" AND MUIP.RECORD_STATUS(+) = 'A' ");
		sqlBuffer.append(" AND IE.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND IE.MIC_ENDEKS_OID = ME.OBJID ");
		sqlBuffer.append(" AND IE.ISIN_MIC_OID = IM.OBJID ");
		sqlBuffer.append(" AND IM.ISIN_OID = ISN.OBJID ");
		sqlBuffer.append(" AND IM.MIC_OID = MCS.OBJID ");
		sqlBuffer.append(" AND IE.MSG_ID_OID = MGR.OBJID ");
		sqlBuffer.append(" AND IE.CANCEL_MSG_ID_OID = MIP.OBJID(+) ");
		sqlBuffer.append(" AND MGR.MSG_FUNCTION_OID = MFGR.OBJID(+) ");
		sqlBuffer.append(" AND MIP.MSG_FUNCTION_OID = MFIP.OBJID(+) ");
		sqlBuffer.append(" AND MGR.SDR_USERCODE_OID = MUGR.OBJID(+) ");
		sqlBuffer.append(" AND MIP.SDR_USERCODE_OID = MUIP.OBJID(+) ");

		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			sqlBuffer.append("AND ISN.ISIN = ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}
		if (bagIn.existsBagKey("ENDEKS_KODU") && !bagIn.get("ENDEKS_KODU").toString().equals("")) {
			sqlBuffer.append("AND ME.ENDEKS_CODE = ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("ENDEKS_KODU").toString());
		}
		if (bagIn.existsBagKey("DURUM_KODU") && !bagIn.get("DURUM_KODU").toString().equals("")) {
			sqlBuffer.append("AND IE.OP_STAT = ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("DURUM_KODU").toString());
		}
		if (bagIn.existsBagKey("GUNCELLEME_TARIHI") && !bagIn.get("GUNCELLEME_TARIHI").toString().equals("")) {
			sqlBuffer.append("AND ( MIP.RECEIVED_DATE= TO_DATE(?, 'YYYYMMDD') or MGR.RECEIVED_DATE= TO_DATE(?, 'YYYYMMDD') ) ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("GUNCELLEME_TARIHI").toString());
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("GUNCELLEME_TARIHI").toString());
		}
		sqlBuffer.append("ORDER BY IE.IMKB_DATE, MCS.MIC, ISN.ISIN, ME.ENDEKS_CODE ASC ");

		sqlSp.put("SQL_STR", sqlBuffer.toString());

		return sqlSp;
	}
}
