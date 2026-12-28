/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dibs.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * Java class to produce the report SQL for RP184 report.
 *
 */
public class RP200 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		// REPORT_TO_ZIP
		String REPORT_TO_ZIP = "N";
		if (bagIn.existsBagKey("REPORT_TO_ZIP")) {
			REPORT_TO_ZIP = bagIn.get("REPORT_TO_ZIP").toString();
			if (REPORT_TO_ZIP.equals("")) {
				REPORT_TO_ZIP = "N";
			}
		}

		sqlStr += " SELECT /*RP200 - Dibs Alım Satım Raporu*/ M.MBR_ID,  AIM.MBR_ACC_NO, ";
		sqlStr += " MIC, ISIN,  ";
		sqlStr += " DECODE (STO.AS_FLAG, 'B', 'Alış', 'Satış') AS_FLAG, ";
		sqlStr += " DECODE (STO.OP_TYPE, ";
		sqlStr += " 'B', 'Borsa', ";
		sqlStr += " 'P', 'Portfoy', ";
		sqlStr += " 'I', 'Ihale' ";
		sqlStr += " ) OP_TYPE, ";
		sqlStr += " TO_CHAR (STO.MSG_DATE, 'DD/MM/YYYY') MSG_DATE, ";// , ";
		sqlStr += " SUM(STO.AS_AMOUNT) AS_AMOUNT, ";
		sqlStr += " DECODE (STO.OP_STAT, 'GR', 'Giris', 'ON', 'Onay', 'IP', 'Iptal','HT', 'Hata') OP_STAT ";
		sqlStr += " FROM DIBS_TRADE_ORDERS STO, ";
		sqlStr += " MEMBERS M, ";
		sqlStr += " MEMBER_TYPES MB, ";
		sqlStr += " ISINS_MICS IM, ";
		sqlStr += " ISINS I, ";
		sqlStr += " MICS, ";
		sqlStr += " SEC_ADDITIONAL_DEFS SAD, ";
		sqlStr += " ACCS_IN_MBRS AIM ";
		sqlStr += " WHERE STO.ISIN_MIC_OID = IM.OBJID ";
		sqlStr += " AND IM.ISIN_OID = I.OBJID ";
		sqlStr += " AND IM.MIC_OID = MICS.OBJID ";
		sqlStr += " AND STO.ADD_DEF_CODE_OID = SAD.OBJID ";
		sqlStr += " AND STO.MBR_ID_OID = M.OBJID ";
		sqlStr += " AND M.MBR_TYPE_CODE_OID = MB.OBJID ";
		sqlStr += " AND STO.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ";
		sqlStr += " AND STO.MBR_ID_OID = AIM.MBR_ID_OID ";

		if (bagIn.existsBagKey("MBR_ID") && !bagIn.get("MBR_ID").toString().equals("")) {
			sqlStr += " AND MBR_ID like ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}

		if (bagIn.existsBagKey("AS_FLAG") && !bagIn.get("AS_FLAG").toString().equals("")) {
			sqlStr += " AND AS_FLAG like ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("AS_FLAG").toString());
			index++;
		}

		if (bagIn.existsBagKey("OPER_TYPE") && !bagIn.get("OPER_TYPE").toString().equals("")) {
			sqlStr += " AND OP_TYPE like ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("OPER_TYPE").toString());
			index++;
		}

		if (bagIn.existsBagKey("BILDIRIMTARIHI1") && !bagIn.get("BILDIRIMTARIHI1").toString().equals("")) {
			sqlStr += " AND MSG_DATE >= TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("BILDIRIMTARIHI1").toString());
			index++;
		}
		if (bagIn.existsBagKey("BILDIRIMTARIHI2") && !bagIn.get("BILDIRIMTARIHI2").toString().equals("")) {
			sqlStr += " AND MSG_DATE <= TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("BILDIRIMTARIHI2").toString());
			index++;
		}

		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			sqlStr += " AND MIC LIKE ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			sqlStr += " AND ISIN LIKE ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}

		if (bagIn.existsBagKey("EKTANIM") && !bagIn.get("EKTANIM").toString().equals("")) {
			sqlStr += " AND ADD_DEF_CODE LIKE ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("EKTANIM").toString());
			index++;
		}

		if (bagIn.existsBagKey("HESAPNO") && !bagIn.get("HESAPNO").toString().equals("")) {
			sqlStr += " AND MBR_ACC_NO LIKE ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("HESAPNO").toString());
			index++;
		}

		if (bagIn.existsBagKey("OP_STAT") && !bagIn.get("OP_STAT").toString().equals("")) {
			sqlStr += " AND STO.OP_STAT = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("OP_STAT").toString());
			index++;
		}

		sqlStr += " GROUP BY M.MBR_ID, ";
		sqlStr += " AIM.MBR_ACC_NO, ";
		sqlStr += " MIC, ";
		sqlStr += " ISIN, ";
		sqlStr += " AS_FLAG, ";
		sqlStr += " STO.OP_TYPE, ";
		sqlStr += " MSG_DATE, ";
		sqlStr += " STO.OP_STAT ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}

}