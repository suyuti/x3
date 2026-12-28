/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP184 report.
 *
 */
public class RP210OZET extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		sqlStr += " SELECT /* RP210 Kıymet Birleşim Raporu */ TO_CHAR(I.BIRLESIM_TARIHI, 'DD/MM/YYYY') ISLEM_TARIHI, DECODE(I.OP_TYPE,'C','BİRLEŞİM','D','BÖLÜNME') ISLEM_TIPI, I.ESKI_ISIN ESKI_ISIN, I.YENI_ISIN YENI_ISIN, ";
		sqlStr += " M.MBR_ID UYE, ";
		sqlStr += " SUM(I.BALANCE) ISLEME_KONU_BAKIYE, SUM(DECODE(I.OP_TYPE,'C',I.BALANCE,'D','0')) CIKAN_BAKIYE, SUM(I.YENI_BALANCE) GIREN_BAKIYE ";
		sqlStr += " FROM ESKI_KIYMET_BAKIYELERI I, ";
		sqlStr += " SUB_ACCOUNTS SA,SEC_ADDITIONAL_DEFS SE, ";
		sqlStr += " ACCS_IN_MBRS AIM, ";
		sqlStr += " MEMBERS M ";
		sqlStr += " WHERE  I.CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID ";
		sqlStr += " AND AIM.MBR_ID_OID=M.OBJID ";
		sqlStr += " AND SA.OBJID=I.SUB_ACC_ID_OID ";
		sqlStr += " AND SE.OBJID=I.ADD_DEF_CODE_OID ";
		sqlStr += " AND M.RECORD_STATUS='A' ";
		sqlStr += " AND SE.RECORD_STATUS='A' ";
		sqlStr += " AND SA.RECORD_STATUS='A' ";
		sqlStr += " AND AIM.RECORD_STATUS='A' ";

		if (bagIn.existsBagKey("KURUM_KODU") && !bagIn.get("KURUM_KODU").toString().equals("")) {
			sqlStr += " AND M.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("KURUM_KODU").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISLEM_TARIHI") && !bagIn.get("ISLEM_TARIHI").toString().equals("")) {
			sqlStr += " AND I.BIRLESIM_TARIHI = TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISLEM_TARIHI").toString());
			index++;
		}

		if (bagIn.existsBagKey("ESKI_ISIN") && !bagIn.get("ESKI_ISIN").toString().equals("")) {
			sqlStr += " AND I.ESKI_ISIN = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ESKI_ISIN").toString());
			index++;
		}

		if (bagIn.existsBagKey("YENI_ISIN") && !bagIn.get("YENI_ISIN").toString().equals("")) {
			sqlStr += " AND I.YENI_ISIN = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("YENI_ISIN").toString());
			index++;
		}

		if (bagIn.existsBagKey("HESAP_NO") && !bagIn.get("HESAP_NO").toString().equals("")) {
			sqlStr += " AND AIM.MBR_ACC_NO = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("HESAP_NO").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISLEM_TIPI") && !bagIn.get("ISLEM_TIPI").toString().equals("")) {
			sqlStr += " AND I.OP_TYPE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISLEM_TIPI").toString());
			index++;
		}

		sqlStr += " GROUP BY TO_CHAR(I.BIRLESIM_TARIHI, 'DD/MM/YYYY'),OP_TYPE,ESKI_ISIN,YENI_ISIN,MBR_ID ";
		sqlStr += " ORDER BY M.MBR_ID ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}
}