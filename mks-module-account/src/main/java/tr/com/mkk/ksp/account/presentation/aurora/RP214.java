
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.InvLogOperation;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP214 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		strSql.append("SELECT /* RP214 KİMLİK BİLGİLERİ DEĞİŞİKLİK RAPORU*/ ");
		strSql.append("TO_CHAR(IL.UPDATE_DATE,'DD/MM/YYYY') || ' ' ||UPDATE_TIME UPDATE_DATE, ");
		strSql.append("M.MESSAGE_ID, ");
		strSql.append("INV.REGISTRY_NO, ");
		strSql.append("DECODE(INV.GERCEK_TUZEL,'R',INV.FIRST_NAME||' '||INV.LAST_NAME,INV.TITLE) AD_SOYAD_UNVAN, ");
		strSql.append("case  when OP.OP_TYPE = 'TH64' then OP.OP_DESC ");
		strSql.append("when OP.OP_TYPE <> 'TH64' then DECODE (mf.msg_function, ");
		strSql.append("'UPDATE_INVESTOR_CONFIRM', 'TH40- Sicil Degisiklik', ");
		strSql.append("'MKK_UPDATE_INVESTOR_CONFIRM', 'TH41 Sicil Degisiklik MKK Onay',  op.op_desc ) end description, ");
		strSql.append(
				"DECODE (mf.msg_function,'UPDATE_INVESTOR_CONFIRM', 'TH40- Sicil Degisiklik','MKK_UPDATE_INVESTOR_CONFIRM', 'TH41 Sicil Degisiklik MKK Onay', op.op_desc) description, ");
		strSql.append("MBR.MBR_ID, ");
		strSql.append("AIM.MBR_ACC_NO, ");
		strSql.append("MUE.MBR_USERCODE ENT_MBR_USER, ");
		strSql.append("MUA.MBR_USERCODE APP_MBR_USER, ");
		strSql.append("FM.VALUE UPDATED_FIELD, ");
		strSql.append(
				"case FM.VALUE when 'Mavi Kart' then decode(NVL ((SELECT lu.KEY_VALUE FROM inv_log_field_lookups lu WHERE     lu.INV_LOG_FIELD_MAPPING_OID = fm.OBJID AND lu.KEY_CODE = il.old_value), il.OLD_VALUE),1,'Evet','Hayır')  ");
		strSql.append(
				"else nvl ((select lu.KEY_VALUE from inv_log_field_lookups lu where lu.INV_LOG_FIELD_MAPPING_OID = fm.OBJID and lu.KEY_CODE = il.old_value), il.OLD_VALUE) end OLD_VALUE,");
		strSql.append(
				"case FM.VALUE when 'Mavi Kart' then decode (NVL ((SELECT lu.KEY_VALUE FROM inv_log_field_lookups lu WHERE lu.INV_LOG_FIELD_MAPPING_OID = fm.OBJID AND lu.KEY_CODE = il.new_value and lu.key_code = ''), il.NEW_VALUE),1,'Evet','Hayır') ");
		strSql.append(
				"else nvl ((select lu.KEY_VALUE from inv_log_field_lookups lu where lu.INV_LOG_FIELD_MAPPING_OID = fm.OBJID and lu.KEY_CODE = il.new_value), il.NEW_VALUE) end NEW_VALUE ");

		strSql.append("FROM ");
		strSql.append("INVESTORS INV, ");
		strSql.append("INVESTOR_LOGS IL, ");
		strSql.append("INV_LOG_FIELD_MAPPINGS FM, ");
		strSql.append("MESSAGES M, ");
		strSql.append("MSG_FUNCTIONS MF, ");
		strSql.append("ACCS_IN_MBRS AIM, ");
		strSql.append("MEMBERS MBR, ");
		strSql.append("MBR_USERS MUE, ");
		strSql.append("MBR_USERS MUA, ");
		strSql.append("INV_LOG_OPS OP ");
		strSql.append("WHERE ");
		strSql.append("INV.OBJID = IL.REGISTRY_NO_OID ");
		strSql.append("AND IL.UPDATED_FIELD_OID = FM.OBJID ");
		strSql.append("AND M.OBJID = IL.MSG_ID_OID ");
		strSql.append("AND M.MSG_FUNCTION_OID = MF.OBJID ");
		strSql.append("AND IL.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID(+) ");
		strSql.append("AND AIM.MBR_ID_OID = MBR.OBJID(+) ");
		strSql.append("AND MUE.OBJID (+) = IL.ENT_MBR_USERCODE_OID ");
		strSql.append("AND MUA.OBJID (+) = IL.APP_MBR_USERCODE_OID ");
		strSql.append("AND IL.INV_LOG_OP_OID = OP.OBJID ");
		strSql.append("AND OP.RECORD_STATUS = 'A' ");
		strSql.append("AND IL.RECORD_STATUS = 'A' ");
		strSql.append("AND FM.RECORD_STATUS = 'A' ");
		strSql.append("AND M.RECORD_STATUS = 'A' ");
		strSql.append("AND MF.RECORD_STATUS = 'A' ");
		strSql.append("AND MUE.RECORD_STATUS(+) = 'A' ");
		strSql.append("AND MUA.RECORD_STATUS(+) = 'A' ");
		strSql.append("AND AIM.RECORD_STATUS(+) = 'A' ");
		strSql.append(" AND MBR.RECORD_STATUS(+) = 'A' ");

		String regNo = bagIn.get("REG_NO").toString();
		if (!"".equals(regNo)) {
			strSql.append("AND INV.REGISTRY_NO = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
		}

		String updateDate1 = bagIn.get("UPDATE_DATE1").toString();
		String updateDate2 = bagIn.get("UPDATE_DATE2").toString();
		if (!updateDate1.equals("") && !updateDate2.equals("")) {
			strSql.append("AND IL.UPDATE_DATE BETWEEN TO_DATE ( ?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') +.99999 ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate2);
		}
		else if (!updateDate1.equals("") && updateDate2.equals("")) {
			strSql.append("AND IL.UPDATE_DATE >= TO_DATE ( ?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate1);
		}
		else if (updateDate1.equals("") && !updateDate2.equals("")) {
			strSql.append("AND IL.UPDATE_DATE <= TO_DATE ( ?, 'YYYYMMDD') +.99999 ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate2);
		}

		String opType = bagIn.get("SUB_OP_TYPE").toString();
		if ("".equals(opType)) {
			opType = bagIn.get("OP_TYPE").toString();
		}

		if (!"".equals(opType)) {
			if ("TH40".equals(opType)) {
				strSql.append("AND MF.MSG_FUNCTION = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", "UPDATE_INVESTOR_CONFIRM");
			}
			else if ("TH41".equals(opType)) {
				strSql.append("AND MF.MSG_FUNCTION = ? AND OP.OP_TYPE<>'TH64' ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", "MKK_UPDATE_INVESTOR_CONFIRM");
			}
			else {
				strSql.append("AND OP.OP_TYPE LIKE ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", opType + "%");
			}
		}

		strSql.append("ORDER BY MESSAGE_ID, UPDATE_DATE, REGISTRY_NO, FM.SORT_ORDER ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>MKK_RP214_GETINVLOGOPSASCOMBO_000
	 * </ul>
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RP214_GETINVLOGOPSASCOMBO_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RP214_GETINVLOGOPSASCOMBO_000)
 public static CSBag getInvLogOps(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		Iterator<?> it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select op from InvLogOperation as op " +
					"where op.parentOperation is null " +
					"order by op.opType ");

			int index = 0;
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				InvLogOperation logOp = (InvLogOperation) list.get(i);
				outBag.put("INVLOGOPS", index, 0, logOp.getOpType());
				outBag.put("INVLOGOPS", index, 1, logOp.getDescription());
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}

		return outBag;
	}

	/**
	 * <b>Servis adi: </b>MKK_RP214_GETINVLOGSUBOPSASCOMBO_000
	 * </ul>
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RP214_GETINVLOGSUBOPSASCOMBO_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RP214_GETINVLOGSUBOPSASCOMBO_000)
 public static CSBag getInvLogSubOps(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			String opType = inBag.get("OP_TYPE").toString();
			session = HibernateUtil.getSession();
			Query<InvLogOperation> query = session.createQuery("select op from InvLogOperation as op " +
					"where op.parentOperation.opType = :opType " +
					"order by op.opType ");
			query.setParameter("opType", opType);
			int index = 0;
			List<InvLogOperation> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				InvLogOperation logOp = list.get(i);
				outBag.put("INVLOGSUBOPS", index, 0, logOp.getOpType());
				outBag.put("INVLOGSUBOPS", index, 1, logOp.getDescription());
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}

}
