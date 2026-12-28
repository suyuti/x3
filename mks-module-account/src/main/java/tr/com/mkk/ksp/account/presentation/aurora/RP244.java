
package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;

public class RP244 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		strSql.append("SELECT /* RP244*/ ");
		strSql.append(" m.MBR_ID, aim.MBR_ACC_NO ACC_NO, i.REGISTRY_NO,  ");
		strSql.append(" DECODE(i.GERCEK_TUZEL,'R',i.FIRST_NAME|| ' ' || i.LAST_NAME, i.TITLE) REGISTRY_NAME,");
		strSql.append(" TO_CHAR(mes.RECEIVED_DATE,'DD/MM/YYYY') UPDATE_DATE, mu.MBR_USERCODE, m.TITLE, 1 ADET ,iu.STATUS_CODE, iu.DESCRIPTION, ");
		strSql.append(" CASE " +
				"   WHEN IU.STATUS_CODE = 'IP' THEN " +
				" 	 DECODE (MF2.MSG_FUNCTION, " +
				" 		'UPDATE_INVESTOR_CANCEL', 'TH40- Sicil Degişiklik', " +
				" 		'MKK_UPDATE_INVESTOR_CANCEL', 'TH41- Sicil Degişiklik MKK','' ) " +
				"   ELSE " +
				" 	 DECODE (MF.MSG_FUNCTION, " +
				" 		'UPDATE_INVESTOR', 'TH40- Sicil Degişiklik', " +
				" 		'UPDATE_INVESTOR_CONFIRM', 'TH41- Sicil Degişiklik MKK', " +
				" 		'UPDATE_INVESTOR_MERNIS_VKN', 'TH64-Mernis/VKN Tamamlama','' ) " +
				" END OP_TYPE, ");
		strSql.append(" (SELECT  musers.MBR_USERCODE from mbr_users musers where musers.OBJID=cancel_mes.sdr_usercode_oid) IPT_KULL  ,");
		strSql.append(" TO_CHAR(CANCEL_MES.RECEIVED_DATE,'DD/MM/YYYY') IPT_TARIH");
		strSql.append(
				" FROM  ACCOUNT_IDENTITIES ai, ACCS_IN_MBRS aim, MBR_USERS mu, INVESTORS i, MEMBERS m, MESSAGES mes, MSG_FUNCTIONS mf, MSG_FUNCTIONS mf2 , INVESTORS_UPDATE iu, ");
		strSql.append(" MESSAGES CANCEL_MES ");
		strSql.append(" WHERE m.RECORD_STATUS='A' ");
		strSql.append(" AND iu.RECORD_STATUS='A' ");
		strSql.append(" AND ai.RECORD_STATUS='A' ");
		strSql.append(" AND aim.RECORD_STATUS='A' ");
		strSql.append(" AND mu.RECORD_STATUS='A' ");
		strSql.append(" AND i.RECORD_STATUS='A'  ");
		strSql.append(" AND ai.REGISTRY_NO_OID=i.OBJID  ");
		strSql.append(" AND IU.CANCEL_MSG_ID_OID = CANCEL_MES.OBJID(+)");
		strSql.append(" AND iu.ENT_MBR_USERCODE_OID=mu.OBJID ");
		strSql.append(" AND iu.REG_NO_OID=i.OBJID ");
		strSql.append(" AND ai.CSD_ACC_ID_OID=aim.CSD_ACC_ID_OID ");
		strSql.append(" AND m.OBJID=aim.MBR_ID_OID ");
		strSql.append(" AND iu.UPDATING_MBR_ID_OID=m.OBJID ");
		strSql.append(" AND iu.MSG_ID_OID=mes.OBJID ");
		strSql.append(" AND mes.MSG_FUNCTION_OID=mf.OBJID ");
		strSql.append(" AND CANCEL_MES.MSG_FUNCTION_OID=mf2.OBJID(+) ");
		strSql.append(" AND iu.STATUS_CODE in ('GR', 'IP', 'IG') ");

		if (bagIn.get("OP_TYPE").toString().equalsIgnoreCase("TH40")) {
			strSql.append(" AND( (iu.STATUS_CODE='IP' AND mf2.MSG_FUNCTION in ('" + AccountConstants.PURPOSE_UPDATE_INVESTOR_CANCEL + "')  )" +
					" OR (iu.STATUS_CODE='IG' AND mf.MSG_FUNCTION in ('" + AccountConstants.PURPOSE_UPDATE_INVESTOR + "') ))");
		}
		else if (bagIn.get("OP_TYPE").toString().equalsIgnoreCase("TH64")) {
			strSql.append(" AND mf.MSG_FUNCTION = '" + AccountConstants.PURPOSE_UPDATE_INVESTOR_MERNIS_VKN + "' ");
		}
		else if (bagIn.get("OP_TYPE").toString().equalsIgnoreCase("TH41")) {
			strSql.append(" AND( (iu.STATUS_CODE='IP' AND mf2.MSG_FUNCTION in ('" + AccountConstants.PURPOSE_MKK_UPDATE_INVESTOR_CANCEL + "')  ) " +
					" OR (iu.STATUS_CODE='GR' AND mf.MSG_FUNCTION in ('" + AccountConstants.PURPOSE_UPDATE_INVESTOR_CONFIRM + "') )) ");
		}
		else
			strSql.append(" AND MF.MSG_FUNCTION in ('UPDATE_INVESTOR', 'UPDATE_INVESTOR_CONFIRM', 'UPDATE_INVESTOR_MERNIS_VKN') ");
		int index = 0;
		String regNo = bagIn.get("REGISTRY_NO").toString();
		if (!"".equals(regNo)) {
			strSql.append(" AND i.REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", regNo);
		}

		String statusCode = bagIn.get("STATUS_CODE").toString();
		if (!StringUtils.isEmpty(statusCode)) {
			strSql.append(" AND iu.STATUS_CODE = ? ");
			spOut.put("PARAMS", index++, "-1", statusCode);
		}

		String updateDate1 = bagIn.get("UPDATE_DATE1").toString();
		String updateDate2 = bagIn.get("UPDATE_DATE2").toString();
		if (!updateDate1.equals("") && !updateDate2.equals("")) {
			strSql.append(" AND TRUNC(iu.CREATION_DATE) BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", updateDate1);
			spOut.put("PARAMS", index++, "-1", updateDate2);
		}
		else if (!updateDate1.equals("") && updateDate2.equals("")) {
			strSql.append(" AND TRUNC(iu.CREATION_DATE) > TO_DATE ( ?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", updateDate1);
		}
		else if (updateDate1.equals("") && !updateDate2.equals("")) {
			strSql.append(" AND TRUNC(iu.CREATION_DATE) < TO_DATE ( ?, 'YYYYMMDD') +.99999 ");
			spOut.put("PARAMS", index++, "-1", updateDate2);
		}

		String mbrId = bagIn.get("MBR_ID").toString();
		if (!"".equals(mbrId)) {
			strSql.append(" AND m.MBR_ID= ?  ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}

		String accNo = bagIn.get("ACC_NO").toString();
		if (!"".equals(accNo)) {
			strSql.append(" AND aim.MBR_ACC_NO= ?  ");
			spOut.put("PARAMS", index++, "-1", accNo);
		}

		strSql.append("ORDER BY MBR_ID, ACC_NO, REGISTRY_NO ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>MKK_RP244_GETINVLOGOPSASCOMBO_000
	 * </ul>
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RP244_GETINVLOGOPSASCOMBO_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RP244_GETINVLOGOPSASCOMBO_000)
 public static CSBag getInvLogOps(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		outBag.put("INVLOGOPS", 0, 0, "TH40");
		outBag.put("INVLOGOPS", 0, 1, "TH40- Sicil Degişiklik");

		outBag.put("INVLOGOPS", 1, 0, "TH41");
		outBag.put("INVLOGOPS", 1, 1, "TH41 Sicil Değişiklik MKK");

		outBag.put("INVLOGOPS", 2, 0, "TH64");
		outBag.put("INVLOGOPS", 2, 1, "TH64-Mernis/VKN Tamamlama");
		return outBag;
	}

}
