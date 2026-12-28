/*
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dibs.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author oatas
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP192 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		String KIYMET_KODU = bagIn.get("KIYMET_KODU").toString();
		String BAKIYE_TARIHI = bagIn.get("BAKIYE_TARIHI").toString();

		if (BAKIYE_TARIHI.equals(""))
			ExceptionHandler.throwCSException("Bakiye Tarihi Girmelisiniz!");

		sqlStr = sqlStr + " SELECT	/*RP192 - TCMB Bakiye Raporu*/";
		sqlStr = sqlStr + " A.ISIN KIYMET_KODU,	";
		sqlStr = sqlStr + " SUM(A.TCMB_BAKIYE) TCMB_BAKIYE,";
		sqlStr = sqlStr + " SUM(A.MKK_BAKIYE) MKK_BAKIYE, ";
		sqlStr = sqlStr + BAKIYE_TARIHI + " TARIH,";
		sqlStr = sqlStr + " SUM(A.FARK) FARK, ";
		sqlStr = sqlStr + " 0 TOPLAM_TCMB_BAKIYE, ";
		sqlStr = sqlStr + " 0 TOPLAM_MKK_BAKIYE, ";
		sqlStr = sqlStr + " 0 TOPLAM_FARK ";
		sqlStr = sqlStr + " FROM ";
		sqlStr = sqlStr + " ( 	";
		sqlStr = sqlStr + " SELECT ";
		sqlStr = sqlStr + " ISNS.ISIN ISIN, ";
		sqlStr = sqlStr + " 0 TCMB_BAKIYE, ";
		sqlStr = sqlStr + " 0 MKK_BAKIYE, ";
		sqlStr = sqlStr + " 0 FARK 	";
		sqlStr = sqlStr + " FROM  ";
		sqlStr = sqlStr + " ISINS ISNS,";
		sqlStr = sqlStr + " MICS MCS, ";
		sqlStr = sqlStr + " ISINS_MICS IS_MIC,";
		sqlStr = sqlStr + " SEC_TYPES ST, ";
		sqlStr = sqlStr + " SEC_CLASSES SC  ";
		sqlStr = sqlStr + " WHERE ISNS.RECORD_STATUS='A'";
		sqlStr = sqlStr + " AND MCS.RECORD_STATUS='A' ";
		sqlStr = sqlStr + " AND IS_MIC.RECORD_STATUS='A'";
		sqlStr = sqlStr + " AND ST.RECORD_STATUS='A' ";
		sqlStr = sqlStr + " AND SC.RECORD_STATUS='A'  ";
		sqlStr = sqlStr + " AND IS_MIC.ISIN_OID=ISNS.OBJID ";
		sqlStr = sqlStr + " AND IS_MIC.MIC_OID=MCS.OBJID  ";
		sqlStr = sqlStr + " AND ISNS.VADESI>TO_DATE(?,'YYYYMMDD') ";
		sqlStr = sqlStr + " AND ISNS.DET_CLASS_CODE=ST.SEC_TYPE_CODE ";
		sqlStr = sqlStr + " AND ST.SEC_CLASS_CODE_OID=SC.OBJID   ";
		sqlStr = sqlStr + " AND SC.SEC_CLASS_CODE = ? ";
		sqlStr = sqlStr + " AND MCS.MIC = ?  ";
		sqlStr = sqlStr + " AND ISNS.ISIN LIKE  ? ";
		sqlStr = sqlStr + " GROUP BY ";
		sqlStr = sqlStr + " ISIN ";
		sqlStr = sqlStr + " UNION ALL ";
		sqlStr = sqlStr + " SELECT 		";
		sqlStr = sqlStr + " ISNS.ISIN ISIN,";
		sqlStr = sqlStr + " DIBS_TCMB.KALAN_MIKTAR TCMB_BAKIYE, ";
		sqlStr = sqlStr + " DIBS_TCMB.DOLASIM_BAKIYE MKK_BAKIYE, ";
		sqlStr = sqlStr + " DIBS_TCMB.KALAN_MIKTAR-DIBS_TCMB.DOLASIM_BAKIYE FARK ";
		sqlStr = sqlStr + " FROM  ";
		sqlStr = sqlStr + " DIBS_TCMB_MKK_BAKIYE DIBS_TCMB,";
		sqlStr = sqlStr + " ISINS ISNS,	";
		sqlStr = sqlStr + " MICS MCS, ";
		sqlStr = sqlStr + " ISINS_MICS IS_MIC,";
		sqlStr = sqlStr + " SEC_TYPES ST, ";
		sqlStr = sqlStr + " SEC_CLASSES SC  ";
		sqlStr = sqlStr + " WHERE DIBS_TCMB.RECORD_STATUS='A' ";
		sqlStr = sqlStr + " AND ISNS.RECORD_STATUS='A' ";
		sqlStr = sqlStr + " AND MCS.RECORD_STATUS='A' ";
		sqlStr = sqlStr + " AND IS_MIC.RECORD_STATUS='A' ";
		sqlStr = sqlStr + " AND ST.RECORD_STATUS='A' ";
		sqlStr = sqlStr + " AND SC.RECORD_STATUS='A'  ";
		sqlStr = sqlStr + " AND DIBS_TCMB.ISIN_MIC_OID=IS_MIC.OBJID ";
		sqlStr = sqlStr + " AND IS_MIC.ISIN_OID=ISNS.OBJID   ";
		sqlStr = sqlStr + " AND IS_MIC.MIC_OID=MCS.OBJID  ";
		sqlStr = sqlStr + " AND ISNS.VADESI>TO_DATE(?,'YYYYMMDD') ";
		sqlStr = sqlStr + " AND ISNS.DET_CLASS_CODE=ST.SEC_TYPE_CODE ";
		sqlStr = sqlStr + " AND ST.SEC_CLASS_CODE_OID=SC.OBJID   ";
		sqlStr = sqlStr + " AND SC.SEC_CLASS_CODE = ? ";
		sqlStr = sqlStr + " AND MCS.MIC = ?  ";
		sqlStr = sqlStr + " AND ISNS.ISIN LIKE  ? ";
		sqlStr = sqlStr + " AND DIBS_TCMB.BAKIYE_TARIHI = TO_DATE(?,'YYYYMMDD') ";
		sqlStr = sqlStr + " ) ";
		sqlStr = sqlStr + " A ";

		sqlStr = sqlStr + " GROUP BY ISIN";

		sqlSp.put("SQL_STR", sqlStr);

		sqlSp.put("PARAMS", index, "-1", BAKIYE_TARIHI);
		index++;
		sqlSp.put("PARAMS", index, "-1", KSPConstants.SECURITY_CLASS_CODE_DIBS);
		index++;
		sqlSp.put("PARAMS", index, "-1", KSPConstants.MICS_XIST);
		index++;
		sqlSp.put("PARAMS", index, "-1", KIYMET_KODU + "%");
		index++;
		sqlSp.put("PARAMS", index, "-1", BAKIYE_TARIHI);
		index++;
		sqlSp.put("PARAMS", index, "-1", KSPConstants.SECURITY_CLASS_CODE_DIBS);
		index++;
		sqlSp.put("PARAMS", index, "-1", KSPConstants.MICS_XIST);
		index++;
		sqlSp.put("PARAMS", index, "-1", KIYMET_KODU + "%");
		index++;
		sqlSp.put("PARAMS", index, "-1", BAKIYE_TARIHI);
		index++;

		sqlSp.put("BAKIYE_TARIHI", BAKIYE_TARIHI);

		return sqlSp;
	}

}
