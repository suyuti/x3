package tr.com.mkk.ksp.notification.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * 
 * @author memek
 *
 */
public class RP410 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {

		SP spOut = new SP();

		String registryNo = inBag.get("REGISTRY_NO").toString();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("/* RP410 - Yatırımcı Şifre Durum Raporu */");
		queryBuilder.append("SELECT INV_PASS_LOG.REGISTRY_NO, INV_PASS_LOG.FULL_NAME, ");
		queryBuilder.append("       DECODE(PASS_INFO.PASSWORD_STATUS, 'A', 'AKTİF', 'P', 'PASİF') AS PASSWORD_STATUS, ");
		queryBuilder.append("       TO_CHAR(INV_PASS_LOG.OP_DATE, 'DD/MM/YYYY HH24:MI:SS') AS OP_DATE,");
		queryBuilder.append("	    CASE ");
		queryBuilder.append("	   		WHEN OP_TYPE = 'B' 													THEN 'BLOKE' ");
		queryBuilder.append("			WHEN MSG_FUNC.MSG_FUNCTION = 'PRINT_INV_PASSWORD' 					THEN 'ŞİFRE BASIM' ");
		queryBuilder.append("			WHEN MSG_FUNC.MSG_FUNCTION = 'SICIL_SIFRE_IADE_LISTE_ISLEME' 		THEN 'İADE' ");
		queryBuilder.append("			WHEN MSG_FUNC.MSG_FUNCTION = 'ACC_CTRL_WS_CREATE_INV_REG_NO_PASSWD' THEN 'IVR ŞİFRE BASIM' ");
		queryBuilder.append("			WHEN MSG_FUNC.MSG_FUNCTION = 'ACC_CTRL_WS_CHANGE_INV_REG_NO_PASSWD' THEN 'IVR ŞİFRE GÜNCELLEME' ");
		queryBuilder.append("			WHEN MSG_FUNC.MSG_FUNCTION = 'EYATIRIMCI_UPDATE_INVESTOR_PASSWORD' 	THEN 'E-YATIRIMCI ŞİFRE GÜNCELLEME' ");
		queryBuilder.append("			WHEN MSG_FUNC.MSG_FUNCTION = 'UPDATE_INVESTOR_PASSWORD_STATUS' 		THEN MU.MBR_USERCODE || ' tarafından değiştirildi' ");
		queryBuilder.append("	    END AS OP_DESC ");
		queryBuilder.append("  FROM INVESTOR_PASSWORD_INFOS PASS_INFO, MESSAGES MSG, MSG_FUNCTIONS MSG_FUNC, MBR_USERS MU, ");
		queryBuilder.append("       (SELECT INV.OBJID AS INV_OID, INV.REGISTRY_NO, TRIM(INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE) AS FULL_NAME, ");
		queryBuilder.append("       	    PASS_LOG.MSG_ID_OID, PASS_LOG.OP_DATE, PASS_LOG.OP_TYPE FROM INVESTOR_PASSWORD_INFO_LOGS PASS_LOG, INVESTORS INV ");
		queryBuilder.append(" 		  WHERE INV.OBJID = PASS_LOG.REGISTRY_NO_OID 			");
		queryBuilder.append("   		AND PASS_LOG.RECORD_STATUS = 'A' 				");
		queryBuilder.append("   		AND INV.RECORD_STATUS = 'A' 					");
		queryBuilder.append("           AND PASS_LOG.OP_TYPE <> 'G'    					");
		queryBuilder.append("           AND INV.REGISTRY_NO   = ?		 				");
		queryBuilder.append("         ORDER BY PASS_LOG.CREATION_DATE DESC) INV_PASS_LOG");
		queryBuilder.append(" WHERE ROWNUM <=1 											");
		queryBuilder.append("   AND MSG.RECORD_STATUS = 'A' 							");
		queryBuilder.append("   AND MU.RECORD_STATUS(+) = 'A' 							");
		queryBuilder.append("   AND MSG_FUNC.RECORD_STATUS = 'A' 						");
		queryBuilder.append("   AND PASS_INFO.RECORD_STATUS = 'A' 						");
		queryBuilder.append("   AND MU.OBJID(+)= MSG.SDR_USERCODE_OID					");
		queryBuilder.append("   AND MSG.OBJID = INV_PASS_LOG.MSG_ID_OID 				");
		queryBuilder.append("   AND MSG_FUNC.OBJID = MSG.MSG_FUNCTION_OID 				");
		queryBuilder.append("   AND PASS_INFO.REGISTRY_NO_OID = INV_PASS_LOG.INV_OID 	");

		spOut.put("PARAMS", 0, "-1", registryNo);
		spOut.put("SQL_STR", queryBuilder.toString());

		return spOut;
	}
}