/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dibs.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;

/**
 * Java class to produce the report SQL for RP046 report.
 *
 */
public class RP196C extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP sqlSp = new SP();
		int index = 0;

		String sqlStr = "";

		sqlStr += " SELECT /* RP196 Depo Devir Cikis İslemleri  Raporu */ ";
		sqlStr += " TO_CHAR (DB.MESAJ_TARIHI, 'DD/MM/YYYY') ISLEM_TARIHI, I.ISIN ISIN, ";
		sqlStr += " DECODE (DB.ENTRY_EXIT_CODE, ";
		sqlStr += " 'G', 'GİRİŞ', ";
		sqlStr += " 'C', 'ÇIKIŞ', ";
		sqlStr += " 'TANIMSIZ' ";
		sqlStr += " ) ISLEM_TURU, ";
		sqlStr += " MBR.MBR_ID GONDEREN_UYE, AIM.MBR_ACC_NO GONDEREN_HESAP_NO, ";
		sqlStr += " AC.ACC_CLASS GONDEREN_HESAP_SINIFI, ";
		sqlStr += " BNK.BANK_CODE ||' '|| TRIM(BNK.BANK_NAME) ALAN_BANKA_KODU_VE_ADI, ";
		sqlStr += " BRCH.BRANCH_CODE ||' '|| TRIM(BRCH.BRANCH_NAME) ALAN_SUBE_KODU_VE_ADI, ";
		sqlStr += " DB.RCV_ACC_NO ALICI_HESAP_NO, DB.AMOUNT NOMINAL, ";
		sqlStr += " DB.RCV_INV_NAME ALICI_AD_SOYAD, ";
		sqlStr += " TO_CHAR(DB.PURCHASING_DATE,'DD/MM/YYYY') ALIS_TARIHI, trim(to_char(DB.PURCHASING_COST,'999999999999999999.99')) ALIS_BEDELI,";
		sqlStr += " DB.OP_STAT ISLEM_DURUMU ";
		sqlStr += " FROM DIBS_DEPO_DEVIR_LISTESI DB, ";
		sqlStr += " ISINS_MICS IM, ";
		sqlStr += " MICS M, ";
		sqlStr += " ISINS I, ";
		sqlStr += " SEC_ADDITIONAL_DEFS SAD, ";
		sqlStr += " MEMBERS MBR, ";
		sqlStr += " ACCS_IN_MBRS AIM, ";
		sqlStr += " ACCOUNTS A, ";
		sqlStr += " ACCOUNT_CLASSES AC, ";
		sqlStr += " SUB_ACCOUNTS SUB, ";
		sqlStr += " BANKS BNK, ";
		sqlStr += " BANK_BRANCHES BRCH, ";
		sqlStr += " MESSAGES MSG, ";
		sqlStr += " MBR_USERS MB ";
		sqlStr += " WHERE DB.RECORD_STATUS = 'A' ";
		sqlStr += " AND IM.RECORD_STATUS = 'A' ";
		sqlStr += " AND M.RECORD_STATUS = 'A' ";
		sqlStr += " AND I.RECORD_STATUS = 'A' ";
		sqlStr += " AND SAD.RECORD_STATUS = 'A' ";
		sqlStr += " AND MBR.RECORD_STATUS = 'A' ";
		sqlStr += " AND AIM.RECORD_STATUS = 'A' ";
		sqlStr += " AND SUB.RECORD_STATUS = 'A' ";
		sqlStr += " AND BNK.RECORD_STATUS = 'A' ";
		sqlStr += " AND BRCH.RECORD_STATUS = 'A' ";
		sqlStr += " AND MSG.RECORD_STATUS = 'A' ";
		sqlStr += " AND MB.RECORD_STATUS = 'A' ";
		sqlStr += " AND AC.RECORD_STATUS = 'A' ";
		sqlStr += " AND A.RECORD_STATUS = 'A' ";
		sqlStr += " AND AIM.CSD_ACC_ID_OID = A.OBJID ";
		sqlStr += " AND A.ACC_CLASS_OID = AC.OBJID ";
		sqlStr += " AND DB.ISIN_MIC_OID = IM.OBJID ";
		sqlStr += " AND IM.MIC_OID = M.OBJID ";
		sqlStr += " AND IM.ISIN_OID = I.OBJID ";
		sqlStr += " AND SAD.OBJID = DB.ADD_DEF_CODE ";
		sqlStr += " AND DB.SDR_MBR_ID_OID = MBR.OBJID ";
		sqlStr += " AND DB.SDR_ACC_ID_OID = AIM.CSD_ACC_ID_OID ";
		sqlStr += " AND AIM.MBR_ID_OID = MBR.OBJID ";
		sqlStr += " AND DB.SDR_SUB_ACC_CODE_OID = SUB.OBJID ";
		sqlStr += " AND BNK.OBJID = DB.RCV_BANK_CODE_OID ";
		sqlStr += " AND BRCH.OBJID = DB.RCV_BANK_BRANCH_OID ";
		sqlStr += " AND BRCH.BANK_CODE_OID = BNK.OBJID ";
		sqlStr += " AND MSG.OBJID = DB.MSG_ID_OID ";
		sqlStr += " AND MB.OBJID = DB.ENTRY_USERCODE_OID ";
		sqlStr += " AND DB.ENTRY_EXIT_CODE = 'C' ";
		sqlStr += " AND DB.OP_STAT IN ('OI', 'ON') ";

		if (bagIn.existsBagKey("FROM_MEM") && !bagIn.get("FROM_MEM").toString().equals("")) {
			sqlStr += " AND MBR.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("FROM_MEM").toString());
			index++;
		}
		if (bagIn.existsBagKey("FROM_ACC") && !bagIn.get("FROM_ACC").toString().equals("")) {
			sqlStr += " AND AIM.MBR_ACC_NO = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("FROM_ACC").toString());
			index++;
		}
		if (bagIn.existsBagKey("FROM_SUB") && !bagIn.get("FROM_SUB").toString().equals("")) {
			sqlStr += " AND SUB.SUB_ACC_CODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("FROM_SUB").toString());
			index++;
		}
		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			sqlStr += " AND M.MIC = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN1") && !bagIn.get("ISIN1").toString().equals("")) {
			sqlStr += " AND I.ISIN >= ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN1").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN2") && !bagIn.get("ISIN2").toString().equals("")) {
			sqlStr += " AND I.ISIN <= ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN2").toString());
			index++;
		}
		if (bagIn.existsBagKey("ADET1") && !bagIn.get("ADET1").toString().equals("")) {
			sqlStr += " AND DB.AMOUNT >= ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ADET1").toString());
			index++;
		}
		if (bagIn.existsBagKey("ADET2") && !bagIn.get("ADET2").toString().equals("")) {
			sqlStr += " AND DB.AMOUNT <= ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ADET2").toString());
			index++;
		}
		if (bagIn.existsBagKey("DATE1") && !bagIn.get("DATE1").toString().equals("")) {
			sqlStr += " AND DB.MESAJ_TARIHI >= TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DATE1").toString());
			index++;
		}
		if (bagIn.existsBagKey("DATE2") && !bagIn.get("DATE2").toString().equals("")) {
			sqlStr += " AND DB.MESAJ_TARIHI <= TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DATE2").toString());
			index++;
		}
		if (bagIn.existsBagKey("KULLANICI_KODU") && !bagIn.get("KULLANICI_KODU").toString().equals("")) {
			sqlStr += " AND MB.MBR_USERCODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("KULLANICI_KODU").toString());
			index++;
		}
		if (bagIn.existsBagKey("TO_BANK") && !bagIn.get("TO_BANK").toString().equals("")) {
			sqlStr += " AND BNK.BANK_CODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TO_BANK").toString());
			index++;
		}
		if (bagIn.existsBagKey("TO_BRANCH") && !bagIn.get("TO_BRANCH").toString().equals("")) {
			sqlStr += " AND BRCH.BRANCH_CODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TO_BRANCH").toString());
			index++;
		}
		if (bagIn.existsBagKey("TO_BANK_ACC") && !bagIn.get("TO_BANK_ACC").toString().equals("")) {
			sqlStr += " AND DB.RCV_ACC_NO = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TO_BANK_ACC").toString());
			index++;
		}
		if (bagIn.existsBagKey("IADE") && bagIn.get("IADE").toString().equals("1")) {
			sqlStr += " AND DB.DEPO_TRANSFER_COMMENT = '" + DIBSConstants.DB12_DESCRIPTION + "' ";
		}

		sqlStr += " ORDER BY DB.MESAJ_TARIHI DESC, MSG.MESSAGE_ID, DB.MSG_SEQ_NO ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}
}