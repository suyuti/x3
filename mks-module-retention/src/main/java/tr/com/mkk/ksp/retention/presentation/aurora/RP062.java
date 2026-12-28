/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.retention.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

public class RP062 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		StringBuilder strSql = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;

		strSql.append(" /* RP062 Hapis Raporu */ ");
		strSql.append(" SELECT MBR.MBR_ID UYE_KODU, TO_CHAR(RETEN.RETEN_DATE,'dd/mm/yyyy') HAPIS_TARIHI, AIM.MBR_ACC_NO YAT_HESAP_NO, ");
		strSql.append(" 'HAPS' YAT_ALT_HESAP, MCS.MIC MIC, ISN.ISIN ISIN, SAD.ADD_DEF_CODE EK_TANIM, ");
		strSql.append(" RETEN.AMOUNT HAPIS_ADEDI, RETEN.RETEN_REFNO HAPIS_REF_NO, ");
		strSql.append(" DECODE(RETEN.OP_TYPE, 'G' ,'GİRİŞ', 'C','KALDIRMA','H','HEPSİ') ISLEM_TIPI, ");
		strSql.append(" RETEN.ENT_USERCODE GIRIS_KULLANICISI, RETEN.APP_USERCODE ONAY_KULLANICISI, ");
		strSql.append(" RC.REASON_DESC HAPIS_KALDIRMA_NEDENI, RETEN.RETEN_COMMENT ACIKLAMA ");
		strSql.append(" FROM RETENTIONS_ENTRIES RETEN, ACCS_IN_MBRS AIM, MEMBERS MBR, ISINS_MICS ISMC, ");
		strSql.append(" ISINS ISN, SEC_ADDITIONAL_DEFS SAD, SUB_ACCOUNTS SAC, MICS MCS, REASON_CODES RC ");
		strSql.append(" WHERE RETEN.OP_STAT in ('ON', 'OK') ");
		strSql.append(" AND ISN.RECORD_STATUS = 'A' ");
		strSql.append(" AND ISMC.RECORD_STATUS = 'A' ");
		strSql.append(" AND MBR.RECORD_STATUS = 'A' ");
		strSql.append(" AND AIM.RECORD_STATUS = 'A' ");
		strSql.append(" AND RETEN.RECORD_STATUS = 'A' ");
		strSql.append(" AND SAD.RECORD_STATUS = 'A' ");
		strSql.append(" AND SAC.RECORD_STATUS = 'A' ");
		strSql.append(" AND MCS.RECORD_STATUS = 'A' ");
		strSql.append(" AND RETEN.ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
		strSql.append(" AND RETEN.MBR_ID_OID = MBR.OBJID ");
		strSql.append(" AND RETEN.MBR_ID_OID = AIM.MBR_ID_OID ");
		strSql.append(" AND RETEN.ADD_DEF_CODE_OID = SAD.OBJID ");
		strSql.append(" AND RETEN.SUB_ACC_CODE_OID = SAC.OBJID ");
		strSql.append(" AND RETEN.ISIN_MIC_OID = ISMC.OBJID ");
		strSql.append(" AND ISMC.ISIN_OID = ISN.OBJID ");
		strSql.append(" AND ISMC.MIC_OID = MCS.OBJID ");
		strSql.append(" AND RETEN.CANCEL_REASON_CODE_OID = RC.OBJID (+) ");

		if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
			strSql.append(" AND MBR.MBR_ID = ? ");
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
				strSql.append(" AND AIM.MBR_ACC_NO >= ? ");
				sqlSp.put("PARAMS", index, "-1", hesap1);
				index++;
			}
			if (!hesap2.equals("")) {
				strSql.append(" AND AIM.MBR_ACC_NO <= ? ");
				sqlSp.put("PARAMS", index, "-1", hesap2);
				index++;
			}
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			strSql.append(" AND RETEN.RETEN_DATE >= TO_DATE(?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH1").toString());
			index++;
		}

		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			strSql.append(" AND RETEN.RETEN_DATE <= TO_DATE(?, 'YYYYMMDD') + .99999 ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH2").toString());
			index++;
		}

		if (bagIn.existsBagKey("ALT_HESAP") && !bagIn.get("ALT_HESAP").toString().equals("")) {
			strSql.append(" AND SAC.SUB_ACC_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ALT_HESAP").toString());
			index++;
		}

		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			strSql.append(" AND MCS.MIC = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			strSql.append(" AND ISN.ISIN = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}

		if (bagIn.existsBagKey("EK_TANIM") && !bagIn.get("EK_TANIM").toString().equals("")) {
			strSql.append(" AND SAD.ADD_DEF_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("EK_TANIM").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISLEM_TIPI") && !bagIn.get("ISLEM_TIPI").toString().equals("")) {
			if (!bagIn.get("ISLEM_TIPI").toString().equals("H")) {
				strSql.append(" AND RETEN.OP_TYPE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISLEM_TIPI").toString());
				index++;
			}
		}

		strSql.append(" ORDER BY RETEN.CREATION_DATE, MBR.MBR_ID, AIM.MBR_ACC_NO ");

		sqlSp.put("SQL_STR", strSql.toString());

		return sqlSp;
	}
}