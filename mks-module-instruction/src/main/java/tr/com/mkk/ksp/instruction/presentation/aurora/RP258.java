/*
 * Created on 22.Ağu.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author osari
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP258 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		int index = 0;

		StringBuilder sqlStr = new StringBuilder();
		SP sqlSp = new SP();

		sqlStr.append("/* RP258 */ ");
		sqlStr.append(" SELECT mbr.MBR_ID, mbr.TITLE MBR_TITLE, mc.MBR_CLASS_CODE||'-'|| mc.MBR_CLASS_DESC MBR_CLASS_CODE, ");
		sqlStr.append(" to_char(pmb.PRINT_DATE,'DD/MM/YYYY')||' '||pmb.PRINT_TIME PRINT_DATE, ");
		sqlStr.append(" to_char(pmb.REFUSAL_DATE,'DD/MM/YYYY')||' '||pmb.REFUSAL_TIME REFUSAL_DATE, ");
		sqlStr.append(" ms.MBR_STATUS_DESC MBR_STATUS ");
		sqlStr.append(" FROM MEMBERS mbr, PRINT_MEMBER_BALANCES pmb, MEMBER_CLASSES mc, MEMBER_STATUSES ms ");
		sqlStr.append(" WHERE mbr.RECORD_STATUS='A' ");
		sqlStr.append(" AND pmb.RECORD_STATUS='A' ");
		sqlStr.append(" AND mc.RECORD_STATUS='A' ");
		sqlStr.append(" AND pmb.MBR_ID_OID = mbr.OBJID ");
		sqlStr.append(" AND mbr.MBR_CLASS_CODE_OID = mc.OBJID ");
		sqlStr.append(" AND ms.MBR_STATUS_CODE IN (1,2,3,4,7,12)");
		sqlStr.append(" AND ms.OBJID = mbr.MBR_STATUS_CODE_OID ");

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			sqlStr.append("AND mbr.MBR_ID= ?  ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}
		if (!StringUtils.isEmpty(bagIn.get("MBR_STATUS").toString())) {
			sqlStr.append("AND ms.MBR_STATUS_CODE = ?  ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MBR_STATUS").toString());
		}
		if (!StringUtils.isEmpty(bagIn.get("MBR_CLASS_CODE").toString())) {
			sqlStr.append("AND mc.MBR_CLASS_CODE= ?  ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MBR_CLASS_CODE").toString());
		}
		if (!StringUtils.isEmpty(bagIn.get("PRINT_DATE").toString()) && !StringUtils.isEmpty(bagIn.get("PRINT_DATE_2").toString())) {
			sqlStr.append("AND pmb.PRINT_DATE between to_date(?,'YYYYMMDD') and to_date(?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("PRINT_DATE").toString());
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("PRINT_DATE_2").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("REFUSAL_DATE").toString()) && !StringUtils.isEmpty(bagIn.get("REFUSAL_DATE_2").toString())) {
			sqlStr.append("AND pmb.REFUSAL_DATE between to_date(?,'YYYYMMDD') and  to_date(?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("REFUSAL_DATE").toString());
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("REFUSAL_DATE_2").toString());
		}

		sqlStr.append(" ORDER BY MBR.MBR_ID, PMB.PRINT_DATE DESC");
		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;
	}

}
