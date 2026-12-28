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

/**
 * Java class to produce the report SQL for RP046 report.
 *
 */
public class RP196G extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP sqlSp = new SP();
		int index = 0;

		String sqlStr = "";

		sqlStr += " SELECT 	 ";
		sqlStr += " a.ISLEM_TARIHI ISLEM_TARIHI, ";
		sqlStr += " a.ISIN ISIN, ";
		sqlStr += " a.ISLEM_TURU ISLEM_TURU, ";
		sqlStr += " a.GONDEREN_BANKA_KODU_VE_ADI GONDEREN_BANKA_KODU_VE_ADI, ";
		sqlStr += " a.GONDEREN_SUBE_KODU_VE_ADI GONDEREN_SUBE_KODU_VE_ADI, ";
		sqlStr += " a.ALAN_UYE ALAN_UYE, ";
		sqlStr += " a.ALICI_HESAP_NO ALICI_HESAP_NO, ";
		sqlStr += " a.NOMINAL NOMINAL, ";
		sqlStr += " a.ALICI_AD_SOYAD ALICI_AD_SOYAD, ";
		sqlStr += " a.ALIS_TARIHI ALIS_TARIHI, ";
		sqlStr += " a.ALIS_BEDELI ALIS_BEDELI, ";
		sqlStr += " a.ISLEM_DURUMU ISLEM_DURUMU, ";
		sqlStr += " a.ACIKLAMA ACIKLAMA, ";
		sqlStr += " (SELECT LISTAGG(dhgd.sdr_inv_name, ' ') WITHIN GROUP (ORDER BY dhgd.sdr_inv_name)  ";
		sqlStr += " FROM dibs_habr_genl_details dhgd ";
		sqlStr += " WHERE dhgd.record_status = 'A' ";
		sqlStr += " AND dhgd.depo_devir_oid = a.depo_devir_oid) ";
		sqlStr += " AS GONDEREN_AD_SOYAD_UNVAN, ";
		sqlStr += " (SELECT LISTAGG(dhgd.sdr_acc_no, ' ') WITHIN GROUP (ORDER BY dhgd.sdr_acc_no) ";
		sqlStr += " FROM dibs_habr_genl_details dhgd ";
		sqlStr += " WHERE dhgd.record_status = 'A' ";
		sqlStr += " AND dhgd.depo_devir_oid = a.depo_devir_oid) ";
		sqlStr += " AS GONDEREN_HESAP_NO, ";
		sqlStr += " a.GONDEREN_HESAP_SINIFI GONDEREN_HESAP_SINIFI, ";
		sqlStr += " (SELECT LISTAGG(dhgd.sdr_tckn_vkn, ' ') WITHIN GROUP (ORDER BY dhgd.sdr_tckn_vkn) ";
		sqlStr += " FROM dibs_habr_genl_details dhgd ";
		sqlStr += " WHERE dhgd.record_status = 'A' ";
		sqlStr += " AND dhgd.depo_devir_oid = a.depo_devir_oid) ";
		sqlStr += " AS GONDEREN_TCKN_VKN_YKN, ";
		sqlStr += " (SELECT LISTAGG(dhgd.address, ' ') WITHIN GROUP (ORDER BY dhgd.address) ";
		sqlStr += " FROM dibs_habr_genl_details dhgd ";
		sqlStr += " WHERE dhgd.record_status = 'A' ";
		sqlStr += " AND dhgd.depo_devir_oid = a.depo_devir_oid) ";
		sqlStr += " AS GONDEREN_ADRES, ";
		sqlStr += " a.MESAJ_ID MESAJ_ID, ";
		sqlStr += " a.SIRA_NO SIRA_NO ";
		sqlStr += " from ( ";
		sqlStr += " SELECT /* RP196 Depo Devir Giris İslemleri  Raporu */ ";
		sqlStr += " TO_CHAR (DB.MESAJ_TARIHI, 'DD/MM/YYYY') ISLEM_TARIHI, I.ISIN ISIN, ";
		sqlStr += " DECODE (DB.ENTRY_EXIT_CODE, ";
		sqlStr += " 'G', 'GİRİŞ', ";
		sqlStr += " 'C', 'ÇIKIŞ', ";
		sqlStr += " 'TANIMSIZ' ";
		sqlStr += " ) ISLEM_TURU, ";
		sqlStr += " BNK.BANK_CODE ||' '|| TRIM(BNK.BANK_NAME) GONDEREN_BANKA_KODU_VE_ADI, ";
		sqlStr += " BRCH.BRANCH_CODE ||' '|| TRIM(BRCH.BRANCH_NAME) GONDEREN_SUBE_KODU_VE_ADI, ";
		sqlStr += " MBR.MBR_ID ALAN_UYE, ";
		sqlStr += " DECODE (DB.OP_STAT, 'GR',AIM.MBR_ACC_NO, DB.RCV_ACC_NO) ALICI_HESAP_NO, ";
		sqlStr += " DB.AMOUNT NOMINAL, ";
		sqlStr += " DB.RCV_INV_NAME ALICI_AD_SOYAD, ";
		sqlStr += " TO_CHAR (DB.PURCHASING_DATE, 'DD/MM/YYYY') ALIS_TARIHI, ";
		sqlStr += " trim(to_char(DB.PURCHASING_COST,'999999999999999999.99')) ALIS_BEDELI, DB.OP_STAT ISLEM_DURUMU, ";
		sqlStr += " DB.DEPO_TRANSFER_COMMENT ACIKLAMA, ";
		sqlStr += " MSG.MESSAGE_ID MESAJ_ID, DB.MSG_SEQ_NO SIRA_NO, ";
		sqlStr += " AC.ACC_CLASS GONDEREN_HESAP_SINIFI, ";
		sqlStr += " DB.OBJID DEPO_DEVIR_OID ";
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
		sqlStr += " AND DB.RCV_MBR_ID_OID = MBR.OBJID ";
		sqlStr += " AND DB.RCV_ACC_ID_OID = AIM.CSD_ACC_ID_OID ";
		sqlStr += " AND AIM.MBR_ID_OID = MBR.OBJID ";
		sqlStr += " AND DB.RCV_SUB_ACC_CODE_OID = SUB.OBJID ";
		sqlStr += " AND BNK.OBJID = DB.SDR_BANK_CODE_OID ";
		sqlStr += " AND BRCH.OBJID = DB.SDR_BANK_BRANCH_OID ";
		sqlStr += " AND BRCH.BANK_CODE_OID = BNK.OBJID ";
		sqlStr += " AND MSG.OBJID = DB.MSG_ID_OID ";
		sqlStr += " AND MB.OBJID = DB.ENTRY_USERCODE_OID ";
		sqlStr += " AND DB.ENTRY_EXIT_CODE = 'G' ";

		if (bagIn.existsBagKey("TO_MEM") && !bagIn.get("TO_MEM").toString().equals("")) {
			sqlStr += " AND MBR.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TO_MEM").toString());
			index++;
		}
		if (bagIn.existsBagKey("TO_ACC") && !bagIn.get("TO_ACC").toString().equals("")) {
			sqlStr += " AND AIM.MBR_ACC_NO = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TO_ACC").toString());
			index++;
		}
		if (bagIn.existsBagKey("TO_SUB") && !bagIn.get("TO_SUB").toString().equals("")) {
			sqlStr += " AND SUB.SUB_ACC_CODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TO_SUB").toString());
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
		if (bagIn.existsBagKey("FROM_BANK") && !bagIn.get("FROM_BANK").toString().equals("")) {
			sqlStr += " AND BNK.BANK_CODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("FROM_BANK").toString());
			index++;
		}
		if (bagIn.existsBagKey("FROM_BRANCH") && !bagIn.get("FROM_BRANCH").toString().equals("")) {
			sqlStr += " AND BRCH.BRANCH_CODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("FROM_BRANCH").toString());
			index++;
		}

		sqlStr += " ) a ";

		sqlStr += " ORDER BY a.ISLEM_TARIHI DESC, a.MESAJ_ID, a.SIRA_NO ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}
}