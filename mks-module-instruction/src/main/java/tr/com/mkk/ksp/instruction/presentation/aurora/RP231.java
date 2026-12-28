/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

/**
 * Java class to produce the report SQL for RP013 report.
 * 
 * @author Bekir Ziya Karaçöl
 * @author seren
 *
 */
public class RP231 extends AbstractReport {
	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		StringBuilder sqlStr = new StringBuilder();
		SP spOut = new SP();

		sqlStr.append("SELECT ");
		sqlStr.append("MBRS.MBR_ID UYE, ");
		sqlStr.append("AIM.MBR_ACC_NO HESAP, ");
		sqlStr.append("SA.SUB_ACC_CODE ALT_HESAP, ");
		sqlStr.append("MCS.MIC MIC, ");
		sqlStr.append("ISNS.ISIN ISIN, ");
		sqlStr.append("SAD.ADD_DEF_CODE EK_TANIM, ");
		sqlStr.append("ROUND(BLNCS.BALANCE, 3) BAKIYE ");
		sqlStr.append("FROM ");
		sqlStr.append("BALANCES BLNCS, ");
		sqlStr.append("ACCS_IN_MBRS AIM, ");
		sqlStr.append("SUB_ACCOUNTS SA, ");
		sqlStr.append("ISINS_MICS IM, ");
		sqlStr.append("MICS MCS, ");
		sqlStr.append("ISINS ISNS, ");
		sqlStr.append("SEC_ADDITIONAL_DEFS SAD, ");
		sqlStr.append("MEMBERS MBRS ");
		sqlStr.append("WHERE ");
		sqlStr.append("ISNS.RECORD_STATUS='A' ");
		sqlStr.append("AND MCS.RECORD_STATUS='A' ");
		sqlStr.append("AND SA.RECORD_STATUS='A' ");
		sqlStr.append("AND SAD.RECORD_STATUS='A' ");
		sqlStr.append("AND AIM.RECORD_STATUS='A' ");
		sqlStr.append("AND MBRS.RECORD_STATUS='A' ");
		sqlStr.append("AND BLNCS.IS_LAST='E' ");
		sqlStr.append("AND BLNCS.BALANCE>0 ");
		sqlStr.append("AND BLNCS.ISIN_MIC_OID=IM.OBJID ");
		sqlStr.append("AND BLNCS.SUB_ACC_CODE_OID=SA.OBJID ");
		sqlStr.append("AND BLNCS.ADD_DEF_CODE_OID=SAD.OBJID ");
		sqlStr.append("AND IM.ISIN_OID=ISNS.OBJID ");
		sqlStr.append("AND IM.MIC_OID=MCS.OBJID ");
		sqlStr.append("AND AIM.MBR_ID_OID=MBRS.OBJID ");
		sqlStr.append("AND BLNCS.CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID ");

		// ÜYE
		String mbr_id = bagIn.get("MBR_ID").toString();

		int index = 0;

		if (!mbr_id.equals("")) {
			String mbr_id_oid = ServiceExecuter.executeInNewTx(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
					.put("MEMBER_ID", mbr_id))
					.getAsString("MBR_OID");

			sqlStr.append(" AND MBRS.MBR_ID=? ");
			sqlStr.append(" AND BLNCS.MBR_ID_OID=? ");
			spOut.put("PARAMS", index++, "-1", mbr_id);
			spOut.put("PARAMS", index++, "-1", mbr_id_oid);
		}

		// ISIN
		String isin = bagIn.get("ISIN").toString();
		if (!isin.equals("")) {
			sqlStr.append(" AND ISNS.ISIN = ? ");
			spOut.put("PARAMS", index++, "-1", isin);
		}

		// HesapNo
		String mbr_acc_no = bagIn.get("MBR_ACC_NO").toString();
		if (!mbr_acc_no.equals("")) {
			sqlStr.append(" AND AIM.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", index++, "-1", mbr_acc_no);
		}

		// Alt HesapNo
		String sub_acc_code = bagIn.get("SUB_ACC_CODE").toString();
		if (!sub_acc_code.equals("")) {
			sqlStr.append(" AND SA.SUB_ACC_CODE=? ");
			spOut.put("PARAMS", index++, "-1", sub_acc_code);
		}
		else
			sqlStr.append("AND SA.SUB_ACC_CODE IN('OPSP','OPTD') ");

		sqlStr.append("ORDER BY UYE,HESAP,ALT_HESAP,ISIN, EK_TANIM ");

		spOut.put("SQL_STR", sqlStr.toString());
		return spOut;
	}

}
