package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author cparlak
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP170_02 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String kullanimOrani = bagIn.get("varKullanimOrani").toString();
		String kullanimBedeli = bagIn.get("varKullanimBedeli").toString();
		String ppUye = bagIn.get("ppUye").toString();
		String ppIsin = bagIn.get("ppIsin").toString();
		String ppEkTanim1 = bagIn.get("ppEkTanim1").toString();
		String ppEkTanim2 = bagIn.get("ppEkTanim2").toString();
		String ppMic = bagIn.get("ppMic").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append("/* RP170_02 */");
		strSql.append(" SELECT ");
		strSql.append(" MBRS.MBR_ID UYE_KODU, ");
		strSql.append(" MCS.MIC MIC, ");
		strSql.append(" ISNS.ISIN ISIN, ");
		strSql.append(" SAD.ADD_DEF_CODE EK_TANIM, ");
		strSql.append(" SUM(BLNCS.BALANCE) BAKIYE, ");

		if (!kullanimOrani.equals("")) {
			strSql.append(" ? KULLANIM_ORANI, ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kullanimOrani);
		}

		if (!kullanimBedeli.equals("")) {
			strSql.append(" ? KULLANIM_BEDELI, ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kullanimBedeli);
		}

		if (!(kullanimOrani.equals("") || kullanimBedeli.equals(""))) {
			strSql.append("SUM(CEIL((TRUNC(BLNCS.BALANCE*(?/100), 3)*?)*100)/100) NAKIT_TUTARI ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kullanimOrani);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kullanimBedeli);
		}

		strSql.append(" FROM BALANCES BLNCS, ");
		strSql.append(" ACCS_IN_MBRS AIM, ");
		strSql.append(" SUB_ACCOUNTS SA, ");
		strSql.append(" ISINS_MICS IM, ");
		strSql.append(" MICS MCS, ");
		strSql.append(" ISINS ISNS, ");
		strSql.append(" SEC_ADDITIONAL_DEFS SAD, ");
		strSql.append(" MEMBERS MBRS ");
		strSql.append(" WHERE ISNS.RECORD_STATUS = 'A' ");
		strSql.append(" AND MCS.RECORD_STATUS = 'A' ");
		strSql.append(" AND SA.RECORD_STATUS = 'A' ");
		strSql.append(" AND SAD.RECORD_STATUS = 'A' ");
		strSql.append(" AND AIM.RECORD_STATUS = 'A' ");
		strSql.append(" AND MBRS.RECORD_STATUS = 'A' ");
		strSql.append(" AND BLNCS.IS_LAST = 'E' ");
		strSql.append(" AND BLNCS.ISIN_MIC_OID = IM.OBJID ");
		strSql.append(" AND BLNCS.SUB_ACC_CODE_OID = SA.OBJID ");
		strSql.append(" AND BLNCS.ADD_DEF_CODE_OID = SAD.OBJID ");
		strSql.append(" AND IM.ISIN_OID = ISNS.OBJID ");
		strSql.append(" AND IM.MIC_OID = MCS.OBJID ");
		strSql.append(" AND AIM.MBR_ID_OID = MBRS.OBJID ");
		strSql.append(" AND BLNCS.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");

		if (!ppUye.equals("")) {
			strSql.append(" AND (MBRS.MBR_ID = ? OR ? IS NULL) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppUye);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppUye);
		}

		if (!ppIsin.equals("")) {
			strSql.append(" AND ISNS.ISIN = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppIsin);
		}

		if (!(ppEkTanim1.equals("") || ppEkTanim2.equals(""))) {
			strSql.append(" AND SAD.ADD_DEF_CODE BETWEEN NVL(?, ' ') AND NVL(?, 'ZZZZZZZZZZZZZZZ') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppEkTanim1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppEkTanim2);
		}
		strSql.append(" AND BLNCS.BALANCE != 0 ");

		if (!ppMic.equals("")) {
			strSql.append(" AND MCS.MIC = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppMic);
		}
		strSql.append(" GROUP BY MBRS.MBR_ID, MCS.MIC, ISNS.ISIN, SAD.ADD_DEF_CODE  ");
		strSql.append(" ORDER BY MBRS.MBR_ID, ");
		strSql.append(" MCS.MIC, ");
		strSql.append(" ISNS.ISIN, ");
		strSql.append(" SAD.ADD_DEF_CODE ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}