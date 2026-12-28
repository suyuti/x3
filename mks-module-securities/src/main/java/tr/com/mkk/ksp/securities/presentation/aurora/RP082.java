
package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP082 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		String KIYMET_TURU = bagIn.get("KIYMET_TURU").toString();
		String MIC = bagIn.get("MIC").toString();
		String ISIN = bagIn.get("ISIN").toString();

		sqlStr += " /* RP082 Kıymet Raporu */ ";
		sqlStr += " SELECT ";
		sqlStr += " CONCAT(CONCAT(SC.SEC_CLASS_CODE,'-'),SC.SEC_CLASS_DESC) KIYMET_SINIFI, ";
		sqlStr += " ST.SEC_TYPE_DESC KIYMET_TURU, ";
		sqlStr += " MICS.MIC MIC, ";
		sqlStr += " ISINS.ISIN ISIN, ";
		sqlStr += " ISINS.ISIN_DESC ISIN_ACIKLAMA, ";
		sqlStr += " ISINS.ALOMKK ALO_MKK_KODU, ";
		sqlStr += " DD.KIYMET_NEVI KIYMET_NEVI, ";
		sqlStr += " DD.KIYMET_ADI KIYMET_ADI ";
		sqlStr += " FROM ";
		sqlStr += " ISINS ISINS, ";
		sqlStr += " ISINS_MICS IM, ";
		sqlStr += " MICS MICS, ";
		sqlStr += " SEC_TYPES ST, ";
		sqlStr += " DIBS_DESC DD, ";
		sqlStr += " SEC_CLASSES SC ";
		sqlStr += " WHERE ISINS.OBJID=IM.ISIN_OID ";
		sqlStr += " AND IM.MIC_OID=MICS.OBJID ";
		sqlStr += " AND ISINS.DET_CLASS_CODE=ST.SEC_TYPE_CODE ";
		sqlStr += " AND ISINS.OBJID = DD.ISIN_OID(+) ";
		sqlStr += " AND ST.SEC_CLASS_CODE_OID = SC.OBJID ";
		sqlStr += " AND ISINS.RECORD_STATUS = 'A' ";
		sqlStr += " AND IM.RECORD_STATUS = 'A' ";
		sqlStr += " AND MICS.RECORD_STATUS = 'A' ";
		sqlStr += " AND ST.RECORD_STATUS = 'A' ";
		sqlStr += " AND SC.RECORD_STATUS = 'A' ";
		sqlStr += " AND DD.RECORD_STATUS(+) = 'A' ";

		if (!KIYMET_TURU.equals("")) {
			sqlStr = sqlStr + "AND ISINS.DET_CLASS_CODE =? ";
			sqlSp.put("PARAMS", index, "-1", KIYMET_TURU);
			index++;
		}
		if (!MIC.equals("")) {
			sqlStr = sqlStr + "AND MICS.MIC =? ";
			sqlSp.put("PARAMS", index, "-1", MIC);
			index++;
		}
		if (!ISIN.equals("")) {
			sqlStr = sqlStr + "AND ISINS.ISIN =? ";
			sqlSp.put("PARAMS", index, "-1", ISIN);
			index++;
		}

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}
}
