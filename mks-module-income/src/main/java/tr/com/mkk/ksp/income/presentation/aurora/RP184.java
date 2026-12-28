/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.income.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * Java class to produce the report SQL for RP184 report.
 * 
 * @author meroglu
 *
 */
public class RP184 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		sqlStr += " /* RP184 Saklama Komisyon Raporu */ ";
		sqlStr += " SELECT MBR.MBR_ID UYE, AIM.MBR_ACC_NO HESAP, ";
		sqlStr += " DECODE(SUBSTR(IMCB.STORAGE_PERIOD,5),'01', 'OCAK', ";
		sqlStr += " '02', 'ŞUBAT', ";
		sqlStr += " '03', 'MART', ";
		sqlStr += " '04', 'NİSAN', ";
		sqlStr += " '05', 'MAYIS', ";
		sqlStr += " '06', 'HAZİRAN', ";
		sqlStr += " '07', 'TEMMUZ', ";
		sqlStr += " '08', 'AĞUSTOS', ";
		sqlStr += " '09', 'EYLÜL', ";
		sqlStr += " '10', 'EKİM', ";
		sqlStr += " '11', 'KASIM', ";
		sqlStr += " '12', 'ARALIK') AY, ";
		sqlStr += " SUBSTR(IMCB.STORAGE_PERIOD,1,4) YIL, ";
		sqlStr += " SECCLASS.SEC_CLASS_CODE KIYMET_SINIFI, ";
		sqlStr += " ROUND(SUM(IMCB.A_BALANCE),2) ACIK_NOMINAL, ";
		sqlStr += " ROUND(SUM(IMCB.K_BALANCE),2) KAPALI_NOMINAL ";
		sqlStr += " FROM INC_MONTHLY_CI_BALANCES IMCB, MEMBERS MBR, ACCS_IN_MBRS AIM, SEC_CLASSES SECCLASS";
		sqlStr += " WHERE IMCB.RECORD_STATUS = 'A' ";
		sqlStr += " AND MBR.RECORD_STATUS = 'A' ";
		sqlStr += " AND AIM.RECORD_STATUS = 'A' ";
		sqlStr += " AND SECCLASS.RECORD_STATUS = 'A' ";
		sqlStr += " AND SECCLASS.SEC_CLASS_CODE in ('HS','HK','OST') ";
		sqlStr += " AND IMCB.MBR_ID_OID = MBR.OBJID ";
		sqlStr += " AND IMCB.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ";
		sqlStr += " AND MBR.OBJID = AIM.MBR_ID_OID ";
		sqlStr += " AND IMCB.SEC_CLASS_CODE_OID = SECCLASS.OBJID ";

		if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
			sqlStr += " AND MBR.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("UYE").toString());
			index++;
		}

		if (!(bagIn.existsBagKey("ACC_ALL") && bagIn.get("ACC_ALL").toString().equals("1"))) {
			String hesap1 = "", hesap2 = "";
			if (bagIn.existsBagKey("HESAP1") && !bagIn.get("HESAP1").toString().equals(""))
				hesap1 = bagIn.get("HESAP1").toString();
			if (bagIn.existsBagKey("HESAP2") && !bagIn.get("HESAP2").toString().equals(""))
				hesap2 = bagIn.get("HESAP2").toString();
			if (!hesap1.equals("")) {
				sqlStr += " AND AIM.MBR_ACC_NO >= ? ";
				sqlSp.put("PARAMS", index, "-1", hesap1);
				index++;
			}
			if (!hesap2.equals("")) {
				sqlStr += " AND AIM.MBR_ACC_NO <= ? ";
				sqlSp.put("PARAMS", index, "-1", hesap2);
				index++;
			}
		}

		if (bagIn.existsBagKey("STORAGE_PERIOD") && !bagIn.get("STORAGE_PERIOD").toString().equals("")) {
			sqlStr += " AND IMCB.STORAGE_PERIOD = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("STORAGE_PERIOD").toString());
			index++;
		}

		sqlStr += " GROUP BY(MBR.MBR_ID, SECCLASS.SEC_CLASS_CODE, AIM.MBR_ACC_NO, IMCB.STORAGE_PERIOD) ";
		sqlStr += " ORDER BY MBR.MBR_ID, AIM.MBR_ACC_NO ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}
}