package tr.com.mkk.ksp.retention.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP205 report.
 * 
 * @author yyilmaz
 *
 */
public class RP205 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		StringBuilder strSql = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;

		strSql.append(" /* RP205 Opoze Raporu */ ");
		strSql.append("  SELECT MBR.MBR_ID UYE_KODU, TO_CHAR(PBNS.PAYMENT_BANS_DATE,'dd/mm/yyyy') ISLEM_TARIHI, AIM.MBR_ACC_NO YAT_HESAP_NO, ");
		strSql.append("  'OPOZ' YAT_ALT_HESAP, MCS.MIC MIC, ISN.ISIN ISIN, SAD.ADD_DEF_CODE EK_TANIM, ");
		strSql.append("  PBNS.AMOUNT OPOZE_ADEDI, PBNS.PAYMENT_BANS_COMMENT ACIKLAMA, ");
		strSql.append("  DECODE(PBNS.OP_TYPE ,'G','Giriş','C','Kaldırma')ISLEM_TIPI, ");
		strSql.append("  PBNS.ENT_USERCODE GIRIS_KULLANICISI,  PBNS.APP_USERCODE ONAY_KULLANICISI ");
		strSql.append("  FROM PAYMENT_BANS_ENTRIES PBNS, ACCS_IN_MBRS AIM, MEMBERS MBR, ISINS_MICS ISMC, ");
		strSql.append("  ISINS ISN, SEC_ADDITIONAL_DEFS SAD, SUB_ACCOUNTS SAC, MICS MCS ");
		strSql.append("  WHERE PBNS.OP_STAT in ('ON','OK') ");
		strSql.append("  AND ISN.RECORD_STATUS = 'A' ");
		strSql.append("  AND ISMC.RECORD_STATUS = 'A' ");
		strSql.append("  AND MBR.RECORD_STATUS = 'A' ");
		strSql.append("  AND AIM.RECORD_STATUS = 'A' ");
		strSql.append("  AND PBNS.RECORD_STATUS = 'A' ");
		strSql.append("  AND SAD.RECORD_STATUS = 'A' ");
		strSql.append("  AND SAC.RECORD_STATUS = 'A' ");
		strSql.append("  AND MCS.RECORD_STATUS = 'A' ");
		strSql.append("  AND PBNS.ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
		strSql.append("  AND PBNS.MBR_ID_OID = MBR.OBJID ");
		strSql.append("  AND PBNS.MBR_ID_OID = AIM.MBR_ID_OID ");
		strSql.append("  AND PBNS.ADD_DEF_CODE_OID = SAD.OBJID ");
		strSql.append("  AND PBNS.SUB_ACC_CODE_OID = SAC.OBJID ");
		strSql.append("  AND PBNS.ISIN_MIC_OID = ISMC.OBJID ");
		strSql.append("  AND ISMC.ISIN_OID = ISN.OBJID ");
		strSql.append("  AND ISMC.MIC_OID = MCS.OBJID ");

		if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
			strSql.append("  AND MBR.MBR_ID = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("UYE").toString());
			index++;
		}

		if (!bagIn.existsBagKey("ACC_ALL") && bagIn.get("ACC_ALL").toString().equals("1")) {
			String hesap1 = "", hesap2 = "";
			if (bagIn.existsBagKey("HESAP1") && !bagIn.get("HESAP1").toString().equals(""))
				hesap1 = bagIn.get("HESAP1").toString();
			if (bagIn.existsBagKey("HESAP2") && !bagIn.get("HESAP2").toString().equals(""))
				hesap2 = bagIn.get("HESAP2").toString();
			if (!hesap1.equals("")) {
				strSql.append("  AND AIM.MBR_ACC_NO >= ? ");
				sqlSp.put("PARAMS", index, "-1", hesap1);
				index++;
			}
			if (!hesap2.equals("")) {
				strSql.append("  AND AIM.MBR_ACC_NO <= ? ");
				sqlSp.put("PARAMS", index, "-1", hesap2);
				index++;
			}
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			strSql.append("  AND PBNS.PAYMENT_BANS_DATE >= TO_DATE(?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH1").toString());
			index++;
		}

		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			strSql.append("  AND PBNS.PAYMENT_BANS_DATE <= TO_DATE(?, 'YYYYMMDD') + .99999 ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH2").toString());
			index++;
		}
		// yok
		if (bagIn.existsBagKey("ALT_HESAP") && !bagIn.get("ALT_HESAP").toString().equals("")) {
			strSql.append("  AND SAC.SUB_ACC_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ALT_HESAP").toString());
			index++;
		}

		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			strSql.append("  AND MCS.MIC = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			strSql.append("  AND ISN.ISIN = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}

		if (bagIn.existsBagKey("EK_TANIM") && !bagIn.get("EK_TANIM").toString().equals("")) {
			strSql.append("  AND SAD.ADD_DEF_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("EK_TANIM").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISLEM_TIPI") && (!StringUtils.isEmpty(bagIn.get("ISLEM_TIPI").toString()))
				&& (!bagIn.get("ISLEM_TIPI").toString().equals("H"))) {

			strSql.append(" AND PBNS.OP_TYPE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISLEM_TIPI").toString());
			index++;
		}

		strSql.append("  ORDER BY PBNS.PAYMENT_BANS_DATE, MBR.MBR_ID, AIM.MBR_ACC_NO ");

		sqlSp.put("SQL_STR", strSql.toString());

		return sqlSp;
	}
}