
package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP118 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();

		String mbrId = bagIn.get("MBR_ID").toString();
		String mbrAccNo = bagIn.get("MBR_ACC_NO").toString();
		String accClass = bagIn.get("ACC_CLASS").toString();
		String chMemberCode = bagIn.get("TAKAS_UYE_KODU").toString();
		String custMbrId = bagIn.get("SAKLAMACI_UYE_KODU").toString();
		String invBlockage = bagIn.get("YATIRIMCI_BLOKAJ").toString();
		String prtfCode = bagIn.get("PORTFOY_KODU").toString();
		String prtfCode2 = bagIn.get("PORTFOY_KODU2").toString();
		String accClasses = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_CLASSES_RP118").getKeyValue();

		if (accClass.equals("") && (mbrId.equals("") || mbrAccNo.equals("")))
			ExceptionHandler.throwCSException("'Hesap sınıfı boş geçildi ise Üye ve Hesap No alanları zorunludur");

		String sqlStr = " SELECT /* RP118 - Hesap Sınıfı Bilgi Raporu */ " +
				"M_UYE.MBR_ID UYE, " +
				"ACCS_IN_MBRS.MBR_ACC_NO UYE_HESAP_NO,  " +
				"INVESTORS.REGISTRY_NO AS SICIL , " +
				"TRIM(INVESTORS.FIRST_NAME||' '||INVESTORS.LAST_NAME||' '||INVESTORS.TITLE) AD_SOYAD_UNVAN, " +
				"ACCOUNT_CLASSES.ACC_CLASS_DESC HESAP_SINIFI, " +
				"DECODE(ACCOUNT_CLASSES.ACC_CLASS,'2',DECODE(ACCOUNTS.PORTFOLIO_BLK_PERM,'0','Hayır','N','Hayır', '1', 'Evet', 'Y', 'Evet'),'') YATIRIMCI_BLOKAJI, "
				+
				"DECODE(ACCOUNT_CLASSES.ACC_CLASS,'7',M_SAKLAMACI_UYE.MBR_ID,  " +
				"DECODE(ACCOUNT_CLASSES.ACC_CLASS,'8',M_SAKLAMACI_UYE.MBR_ID,  " +
				"DECODE(ACCOUNT_CLASSES.ACC_CLASS,'9',M_SAKLAMACI_UYE.MBR_ID,  " +
				"DECODE(ACCOUNT_CLASSES.ACC_CLASS,'11',M_SAKLAMACI_UYE.MBR_ID,  " +
				"DECODE(ACCOUNT_CLASSES.ACC_CLASS,'33',M_SAKLAMACI_UYE.MBR_ID,' '  " +
				"))))) SAKLAMACI_UYE_KODU , " +
				// "M_SAKLAMACI_UYE.MBR_ID SAKLAMACI_UYE_KODU, " +
				"ACCS_IN_MBRS.CH_MBR_CODE PORTFOY_KODU_TAKAS_UYE_KODU " +
				"FROM " +
				"ACCOUNTS , " +
				"ACCOUNT_CLASSES , " +
				"INVESTORS , " +
				"ACCOUNT_IDENTITIES , " +
				"ACCS_IN_MBRS , " +
				"MEMBERS M_UYE, " +
				"MEMBERS M_SAKLAMACI_UYE " +
				"WHERE  " +
				" (ACCOUNT_CLASSES.RECORD_STATUS = 'A') AND (ACCOUNTS.RECORD_STATUS = 'A') " +
				" AND (ACCOUNT_IDENTITIES.RECORD_STATUS (+)= 'A') " +
				" AND (INVESTORS.RECORD_STATUS (+)= 'A') " +
				" AND (ACCS_IN_MBRS.RECORD_STATUS = 'A') " +
				" AND (M_UYE.RECORD_STATUS = 'A') " +
				" AND (M_SAKLAMACI_UYE.RECORD_STATUS = 'A') " +
				" AND (ACCOUNT_CLASSES.OBJID = ACCOUNTS.ACC_CLASS_OID) " +
				" AND (ACCOUNTS.OBJID = ACCOUNT_IDENTITIES.CSD_ACC_ID_OID(+)) " +
				" AND (INVESTORS.OBJID(+) = ACCOUNT_IDENTITIES.REGISTRY_NO_OID) " +
				" AND (ACCOUNTS.OBJID = ACCS_IN_MBRS.CSD_ACC_ID_OID) " +
				" AND (M_UYE.OBJID = ACCS_IN_MBRS.MBR_ID_OID) " +
				" AND (M_SAKLAMACI_UYE.OBJID(+) = ACCS_IN_MBRS.CUSTD_MBR_ID_OID) ";

		if (!mbrId.equals("")) {
			sqlStr += " AND (M_UYE.MBR_ID = ?) ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}
		if (!mbrAccNo.equals("")) {
			sqlStr += " AND (ACCS_IN_MBRS.MBR_ACC_NO = ?) ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrAccNo);
		}
		if (!accClass.equals("")) {
			sqlStr += " AND (ACCOUNT_CLASSES.ACC_CLASS = ?) ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accClass);
		}
		if (!chMemberCode.equals("")) {
			sqlStr += " AND (ACCS_IN_MBRS.CH_MBR_CODE = ?) ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", chMemberCode);
		}
		if (!custMbrId.equals("")) {
			sqlStr += " AND (M_SAKLAMACI_UYE.MBR_ID = ?) ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", custMbrId);
		}
		if (!invBlockage.equals("")) {
			sqlStr += " AND (ACCOUNTS.PORTFOLIO_BLK_PERM = ?) ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", invBlockage);
		}
		if (!prtfCode.equals("")) {
			sqlStr += " AND (UPPER(ACCS_IN_MBRS.CH_MBR_CODE) >= ?) ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", prtfCode);
		}
		if (!prtfCode2.equals("")) {
			sqlStr += " AND (UPPER(ACCS_IN_MBRS.CH_MBR_CODE) <= ?) ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", prtfCode2);
		}

		if (!prtfCode.equals("") || !prtfCode2.equals(""))
			sqlStr += " AND (ACCOUNT_CLASSES.ACC_CLASS IN ('2', '9')) ";

		else if (!accClasses.isEmpty()) {
			StringBuilder sb = new StringBuilder("");
			sb.append("AND (ACCOUNT_CLASSES.ACC_CLASS IN (");
			String[] classList = accClasses.split(",");
			for (int i = 0; i < classList.length; i++)
				sb.append("?,");

			sqlStr += StringUtils.removeEnd(sb.toString(), ",") + ")) ";
			for (int i = 0; i < classList.length; i++)
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", classList[i]);
		}
		spOut.put("SQL_STR", sqlStr);
		return spOut;
	}
}