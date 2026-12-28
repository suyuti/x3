/*
 * Created on 30.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.ohsp.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP124 report.
 * 
 * @author Özlem Ataş
 *
 */
public class RP124 extends AbstractReport {
	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP sqlSp = new SP();
		int index = 0;

		// parametreler
		String KURUM = bagIn.get("KURUM").toString();
		String HESAP_NO = bagIn.get("HESAP_NO").toString();
		String SICIL_NO = bagIn.get("SICIL_NO").toString();
		String ISIN_KODU = bagIn.get("ISIN_KODU").toString();
		String EK_TANIM_KODU = bagIn.get("EK_TANIM_KODU").toString();
		String ISLEM_TAR = bagIn.get("ISLEM_TAR").toString();
		String VADE_TAR = bagIn.get("VADE_TAR").toString();
		String ISLEM_TIP = bagIn.get("ISLEM_TIP").toString();
		if (ISLEM_TIP.equals(""))
			ISLEM_TIP = "H";
		String ISLEM_SONUC_BILG = bagIn.get("ISLEM_SONUC_BILG").toString();
		String KAPANMA_TAR = bagIn.get("KAPANMA_TAR").toString();
		String KOMISYON_ORANI = bagIn.get("KOMISYON_ORANI").toString();
		String SOZLESME_NO = bagIn.get("SOZLESME_NO").toString();
		String SOZLESME_GIRIS_TARIHI = bagIn.get("SOZLESME_GIRIS_TARIHI").toString();
		String TEMDIT = bagIn.get("TEMDIT").toString();

		String sqlStr = "";
		if (ISLEM_TIP.equals("H")) {
			sqlStr = sqlStr + "SELECT ";
			sqlStr = sqlStr + "* ";
			sqlStr = sqlStr + "FROM ";
			sqlStr = sqlStr + "(";
		}

		sqlStr = sqlStr + "SELECT /* RP124 - Ödünç İşlemleri Raporu */ ";
		sqlStr = sqlStr + "OC.OBJID OBJID,";
		sqlStr = sqlStr + "MBRS.MBR_ID UYE,";
		sqlStr = sqlStr + "AIM.MBR_ACC_NO HESAP,";
		sqlStr = sqlStr + "INVS.REGISTRY_NO SICIL,";
		sqlStr = sqlStr + "INVS.FIRST_NAME AD,";
		sqlStr = sqlStr + "INVS.LAST_NAME SOYAD,";
		sqlStr = sqlStr + "INVS.TITLE UNVAN,";
		sqlStr = sqlStr + "TO_CHAR(OC.MATURITY_DATE,'DD/MM/YYYY') VADE_TARIHI,";
		sqlStr = sqlStr + "DECODE(OC.CONTRACT_STAT,'T','Kapandı','K','Kısmi','O','Aktif','C', 'İptal') ISLEM_SONUC,";
		sqlStr = sqlStr + "TO_CHAR(OC.CLOSING_DATE,'DD/MM/YYYY') KAPANMA_TARIHI,";
		sqlStr = sqlStr + "OC.COMISSION KOMISYON,";
		sqlStr = sqlStr + "OC.CONTRACTNO SOZLESME_NO,";
		sqlStr = sqlStr + "TO_CHAR(OC.CONTRACT_DATE,'DD/MM/YYYY') SOZLESME_GIRIS_TARIHI,";
		sqlStr = sqlStr + "TO_CHAR(OT.TRANX_DATE,'DD/MM/YYYY') ISLEM_TARIHI,";
		sqlStr = sqlStr + "DECODE(OT.TRANX_TYPE,'A','Ödünç','V','Ödünç Kapama','S','Sermaye Arttırım') T_ISLEM_TIPI,"; // Fix
																														// PRT-16841
		sqlStr = sqlStr + "DECODE(TRIM(OC.RENEWED_CONTRACTNO_OID), NULL, 'Yok', (SELECT OHC.CONTRACTNO FROM OHSP_CONTRACTS OHC WHERE OBJID = OC.RENEWED_CONTRACTNO_OID)) TEMDIT_EDILEN_SOZLESME_NO,";
		sqlStr = sqlStr
				+ "DECODE(TRIM(OC.RENEWED_CONTRACTNO_OID), NULL, 'Yok', TO_CHAR((SELECT OHC.CONTRACT_DATE FROM OHSP_CONTRACTS OHC WHERE OBJID = OC.RENEWED_CONTRACTNO_OID),'DD/MM/YYYY')) TEMDIT_EDILEN_SOZLESME_TARIHI,";
		sqlStr = sqlStr + "ISNS.ISIN ISIN,";
		sqlStr = sqlStr + "MCS.MIC MIC,";
		sqlStr = sqlStr + "SAD.ADD_DEF_CODE EK_TANIM,";
		sqlStr = sqlStr + "OT.AMOUNT ADET ";
		if (ISLEM_TIP.equals("G") || ISLEM_TIP.equals("H"))
			sqlStr = sqlStr + ",'Ödünç Gönderen' ISLEM_TIPI ";
		else if (ISLEM_TIP.equals("A"))
			sqlStr = sqlStr + ",'Ödünç Alan' ISLEM_TIPI ";
		sqlStr = sqlStr + "FROM ";
		sqlStr = sqlStr + "MEMBERS MBRS,ACCS_IN_MBRS AIM,ACCOUNT_IDENTITIES AI,INVESTORS INVS,";
		sqlStr = sqlStr + "OHSP_CONTRACTS OC,OHSP_TRANSACTIONS OT,ISINS_MICS IM,ISINS ISNS,MICS MCS,";
		sqlStr = sqlStr + "SEC_ADDITIONAL_DEFS SAD ";
		sqlStr = sqlStr + "WHERE ";
		sqlStr = sqlStr + "AIM.CSD_ACC_ID_OID=AI.CSD_ACC_ID_OID(+) ";
		sqlStr = sqlStr + "AND AI.REGISTRY_NO_OID=INVS.OBJID(+) ";
		sqlStr = sqlStr + "AND OT.ISIN_MIC_OID=IM.OBJID ";
		sqlStr = sqlStr + "AND IM.ISIN_OID=ISNS.OBJID ";
		sqlStr = sqlStr + "AND IM.ISIN_OID=ISNS.OBJID ";
		sqlStr = sqlStr + "AND IM.MIC_OID=MCS.OBJID ";
		sqlStr = sqlStr + "AND OT.ADD_DEF_CODE_OID=SAD.OBJID ";
		sqlStr = sqlStr + "AND OC.OBJID=OT.CONTRACTNO_OID ";

		sqlStr = sqlStr + "AND OC.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND OT.RECORD_STATUS='A' ";

		if (ISLEM_TIP.equals("G")) {
			sqlStr = sqlStr + "AND OC.LEND_MBR_ID_OID=MBRS.OBJID ";
			sqlStr = sqlStr + "AND OC.LEND_ACC_ID_OID=AIM.CSD_ACC_ID_OID ";

			if (!KURUM.equals("")) {
				sqlStr = sqlStr + "AND MBRS.MBR_ID LIKE NVL(?,'%') ";
				sqlSp.put("PARAMS", index, "-1", KURUM);
				index++;

			}
			if (!HESAP_NO.equals("")) {
				sqlStr = sqlStr + "AND AIM.MBR_ACC_NO = ? ";
				sqlSp.put("PARAMS", index, "-1", HESAP_NO);
				index++;
			}
			if (!SICIL_NO.equals("")) {
				sqlStr = sqlStr + "AND INVS.REGISTRY_NO = ? ";
				sqlSp.put("PARAMS", index, "-1", SICIL_NO);
				index++;
			}
			if (!ISIN_KODU.equals("")) {
				sqlStr = sqlStr + "AND ISNS.ISIN LIKE  ? ";
				sqlSp.put("PARAMS", index, "-1", ISIN_KODU + "%");
				index++;
			}
			if (!EK_TANIM_KODU.equals("")) {
				sqlStr = sqlStr + "AND SAD.ADD_DEF_CODE LIKE  ? ";
				sqlSp.put("PARAMS", index, "-1", EK_TANIM_KODU + "%");
				index++;
			}
			if (!ISLEM_TAR.equals("")) {
				sqlStr = sqlStr + "AND TO_CHAR(OT.TRANX_DATE,'YYYYMMDD') =? ";
				sqlSp.put("PARAMS", index, "-1", ISLEM_TAR);
				index++;

			}
			if (!VADE_TAR.equals("")) {
				sqlStr = sqlStr + "AND TO_CHAR(OC.MATURITY_DATE,'YYYYMMDD') = ? ";
				sqlSp.put("PARAMS", index, "-1", VADE_TAR);
				index++;
			}
			if (!ISLEM_SONUC_BILG.equals("")) {
				sqlStr = sqlStr + "AND OC.CONTRACT_STAT = ? ";
				sqlSp.put("PARAMS", index, "-1", ISLEM_SONUC_BILG);
				index++;
			}
			if (!KAPANMA_TAR.equals("")) {
				sqlStr = sqlStr + "AND TO_CHAR(OC.CLOSING_DATE,'YYYYMMDD') =? ";
				sqlSp.put("PARAMS", index, "-1", KAPANMA_TAR);
				index++;
			}
			if (!KOMISYON_ORANI.equals("") && !(KOMISYON_ORANI.equals("0.000"))) {
				sqlStr = sqlStr + "AND OC.COMISSION = ? ";
				sqlSp.put("PARAMS", index, "-1", KOMISYON_ORANI);
				index++;
			}
			if (!SOZLESME_NO.equals("")) {
				sqlStr = sqlStr + "AND OC.CONTRACTNO = ? ";
				sqlSp.put("PARAMS", index, "-1", SOZLESME_NO);
				index++;
			}
			if (!SOZLESME_GIRIS_TARIHI.equals("")) {
				sqlStr = sqlStr + "AND OC.CONTRACT_DATE = TO_DATE( ? ,'YYYYMMDD') ";
				sqlSp.put("PARAMS", index, "-1", SOZLESME_GIRIS_TARIHI);
				index++;
			}
			if (!TEMDIT.equals("")) {
				sqlStr = sqlStr + "AND DECODE(TRIM(OC.RENEWED_CONTRACTNO_OID), NULL, 'Y', 'V') = ? ";
				sqlSp.put("PARAMS", index, "-1", TEMDIT);
				index++;
			}
			sqlStr = sqlStr + "ORDER BY OBJID";
		}
		else if (ISLEM_TIP.equals("A")) {
			sqlStr = sqlStr + "AND OC.BORROW_MBR_ID_OID=MBRS.OBJID ";
			sqlStr = sqlStr + "AND OC.BORROW_ACC_ID_OID=AIM.CSD_ACC_ID_OID ";
			if (!KURUM.equals("")) {
				sqlStr = sqlStr + "AND MBRS.MBR_ID LIKE NVL(?,'%') ";
				sqlSp.put("PARAMS", index, "-1", KURUM);
				index++;
			}
			if (!HESAP_NO.equals("")) {
				sqlStr = sqlStr + "AND AIM.MBR_ACC_NO = ? ";
				sqlSp.put("PARAMS", index, "-1", HESAP_NO);
				index++;
			}
			if (!SICIL_NO.equals("")) {
				sqlStr = sqlStr + "AND INVS.REGISTRY_NO = ? ";
				sqlSp.put("PARAMS", index, "-1", SICIL_NO);
				index++;
			}
			if (!ISIN_KODU.equals("")) {
				sqlStr = sqlStr + "AND ISNS.ISIN LIKE  ? ";
				sqlSp.put("PARAMS", index, "-1", ISIN_KODU + "%");
				index++;
			}
			if (!EK_TANIM_KODU.equals("")) {
				sqlStr = sqlStr + "AND SAD.ADD_DEF_CODE LIKE  ? ";
				sqlSp.put("PARAMS", index, "-1", EK_TANIM_KODU + "%");
				index++;
			}
			if (!ISLEM_TAR.equals("")) {
				sqlStr = sqlStr + "AND TO_CHAR(OT.TRANX_DATE,'YYYYMMDD') =? ";
				sqlSp.put("PARAMS", index, "-1", ISLEM_TAR);
				index++;
			}
			if (!VADE_TAR.equals("")) {
				sqlStr = sqlStr + "AND TO_CHAR(OC.MATURITY_DATE,'YYYYMMDD') =? ";
				sqlSp.put("PARAMS", index, "-1", VADE_TAR);
				index++;
			}
			if (!ISLEM_SONUC_BILG.equals("")) {
				sqlStr = sqlStr + "AND OC.CONTRACT_STAT = ? ";
				sqlSp.put("PARAMS", index, "-1", ISLEM_SONUC_BILG);
				index++;
			}
			if (!KAPANMA_TAR.equals("")) {
				sqlStr = sqlStr + "AND TO_CHAR(OC.CLOSING_DATE,'YYYYMMDD') =? ";
				sqlSp.put("PARAMS", index, "-1", KAPANMA_TAR);
				index++;
			}
			if (!KOMISYON_ORANI.equals("") && !(KOMISYON_ORANI.equals("0.000"))) {
				sqlStr = sqlStr + "AND OC.COMISSION = ? ";
				sqlSp.put("PARAMS", index, "-1", KOMISYON_ORANI);
				index++;
			}
			if (!SOZLESME_NO.equals("")) {
				sqlStr = sqlStr + "AND OC.CONTRACTNO = ? ";
				sqlSp.put("PARAMS", index, "-1", SOZLESME_NO);
				index++;
			}
			if (!SOZLESME_GIRIS_TARIHI.equals("")) {
				sqlStr = sqlStr + "AND OC.CONTRACT_DATE = TO_DATE( ? ,'YYYYMMDD') ";
				sqlSp.put("PARAMS", index, "-1", SOZLESME_GIRIS_TARIHI);
				index++;
			}
			if (!TEMDIT.equals("")) {
				sqlStr = sqlStr + "AND DECODE(TRIM(OC.RENEWED_CONTRACTNO_OID), NULL, 'Y', 'V') = ? ";
				sqlSp.put("PARAMS", index, "-1", TEMDIT);
				index++;
			}
			sqlStr = sqlStr + "ORDER BY OBJID";
		}
		else if (ISLEM_TIP.equals("H")) {
			sqlStr = sqlStr + "AND OC.LEND_MBR_ID_OID=MBRS.OBJID ";
			sqlStr = sqlStr + "AND OC.LEND_ACC_ID_OID=AIM.CSD_ACC_ID_OID ";
			if (!KURUM.equals("")) {
				sqlStr = sqlStr + "AND MBRS.MBR_ID LIKE NVL(?, '%') ";
				sqlSp.put("PARAMS", index, "-1", KURUM);
				index++;
			}
			if (!HESAP_NO.equals("")) {
				sqlStr = sqlStr + "AND AIM.MBR_ACC_NO = ? ";
				sqlSp.put("PARAMS", index, "-1", HESAP_NO);
				index++;
			}
			if (!SICIL_NO.equals("")) {
				sqlStr = sqlStr + "AND INVS.REGISTRY_NO = ? ";
				sqlSp.put("PARAMS", index, "-1", SICIL_NO);
				index++;
			}
			if (!ISIN_KODU.equals("")) {
				sqlStr = sqlStr + "AND ISNS.ISIN LIKE  ? ";
				sqlSp.put("PARAMS", index, "-1", ISIN_KODU + "%");
				index++;
			}
			if (!EK_TANIM_KODU.equals("")) {
				sqlStr = sqlStr + "AND SAD.ADD_DEF_CODE LIKE ? ";
				sqlSp.put("PARAMS", index, "-1", EK_TANIM_KODU + "%");
				index++;
			}
			if (!ISLEM_TAR.equals("")) {
				sqlStr = sqlStr + "AND TO_CHAR(OT.TRANX_DATE,'YYYYMMDD') =? ";
				sqlSp.put("PARAMS", index, "-1", ISLEM_TAR);
				index++;
			}
			if (!VADE_TAR.equals("")) {
				sqlStr = sqlStr + "AND TO_CHAR(OC.MATURITY_DATE,'YYYYMMDD') =? ";
				sqlSp.put("PARAMS", index, "-1", VADE_TAR);
				index++;
			}
			if (!ISLEM_SONUC_BILG.equals("")) {
				sqlStr = sqlStr + "AND OC.CONTRACT_STAT = ? ";
				sqlSp.put("PARAMS", index, "-1", ISLEM_SONUC_BILG);
				index++;
			}
			if (!KAPANMA_TAR.equals("")) {
				sqlStr = sqlStr + "AND TO_CHAR(OC.CLOSING_DATE,'YYYYMMDD') =? ";
				sqlSp.put("PARAMS", index, "-1", KAPANMA_TAR);
				index++;
			}
			if (!KOMISYON_ORANI.equals("") && !(KOMISYON_ORANI.equals("0.000"))) {
				sqlStr = sqlStr + "AND OC.COMISSION = ? ";
				sqlSp.put("PARAMS", index, "-1", KOMISYON_ORANI);
				index++;
			}
			if (!SOZLESME_NO.equals("")) {
				sqlStr = sqlStr + "AND OC.CONTRACTNO = ? ";
				sqlSp.put("PARAMS", index, "-1", SOZLESME_NO);
				index++;
			}
			if (!SOZLESME_GIRIS_TARIHI.equals("")) {
				sqlStr = sqlStr + "AND OC.CONTRACT_DATE = TO_DATE( ? ,'YYYYMMDD') ";
				sqlSp.put("PARAMS", index, "-1", SOZLESME_GIRIS_TARIHI);
				index++;
			}
			if (!TEMDIT.equals("")) {
				sqlStr = sqlStr + "AND DECODE(TRIM(OC.RENEWED_CONTRACTNO_OID), NULL, 'Y', 'V') = ? ";
				sqlSp.put("PARAMS", index, "-1", TEMDIT);
				index++;
			}

			sqlStr = sqlStr + "UNION ";

			sqlStr = sqlStr + "SELECT ";
			sqlStr = sqlStr + "OC.OBJID,";
			sqlStr = sqlStr + "MBRS.MBR_ID UYE,";
			sqlStr = sqlStr + "AIM.MBR_ACC_NO HESAP,";
			sqlStr = sqlStr + "INVS.REGISTRY_NO SICIL,";
			sqlStr = sqlStr + "INVS.FIRST_NAME AD,";
			sqlStr = sqlStr + "INVS.LAST_NAME SOYAD,";
			sqlStr = sqlStr + "INVS.TITLE UNVAN,";
			sqlStr = sqlStr + "TO_CHAR(OC.MATURITY_DATE,'DD/MM/YYYY') VADE_TARIHI,";
			sqlStr = sqlStr + "DECODE(OC.CONTRACT_STAT,'T','Kapandı','K','Kısmi','O','Aktif','C', 'İptal') ISLEM_SONUC,";
			sqlStr = sqlStr + "TO_CHAR(OC.CLOSING_DATE,'DD/MM/YYYY') KAPANMA_TARIHI,";
			sqlStr = sqlStr + "OC.COMISSION KOMISYON,";
			sqlStr = sqlStr + "OC.CONTRACTNO SOZLESME_NO,";
			sqlStr = sqlStr + "TO_CHAR(OC.CONTRACT_DATE,'DD/MM/YYYY') SOZLESME_GIRIS_TARIHI,";
			sqlStr = sqlStr + "TO_CHAR(OT.TRANX_DATE,'DD/MM/YYYY') ISLEM_TARIHI,";
			sqlStr = sqlStr + "DECODE(OT.TRANX_TYPE,'A','Ödünç','V','Ödünç Kapama','S','Sermaye Arttırım') T_ISLEM_TIPI,"; // Fix
																															// PRT-16841
			sqlStr = sqlStr
					+ "DECODE(TRIM(OC.RENEWED_CONTRACTNO_OID), NULL, 'Yok', (SELECT OHC.CONTRACTNO FROM OHSP_CONTRACTS OHC WHERE OBJID = OC.RENEWED_CONTRACTNO_OID)) TEMDIT_EDILEN_SOZLESME_NO,";
			sqlStr = sqlStr
					+ "DECODE(TRIM(OC.RENEWED_CONTRACTNO_OID), NULL, 'Yok', TO_CHAR((SELECT OHC.CONTRACT_DATE FROM OHSP_CONTRACTS OHC WHERE OBJID = OC.RENEWED_CONTRACTNO_OID),'DD/MM/YYYY')) TEMDIT_EDILEN_SOZLESME_TARIHI,";
			sqlStr = sqlStr + "ISNS.ISIN ISIN,";
			sqlStr = sqlStr + "MCS.MIC MIC,";
			sqlStr = sqlStr + "SAD.ADD_DEF_CODE EK_TANIM,";
			sqlStr = sqlStr + "OT.AMOUNT ADET, ";
			sqlStr = sqlStr + "'Ödünç Alan' ISLEM_TIPI ";
			sqlStr = sqlStr + "FROM ";
			sqlStr = sqlStr + "MEMBERS MBRS,ACCS_IN_MBRS AIM,ACCOUNT_IDENTITIES AI,INVESTORS INVS,";
			sqlStr = sqlStr + "OHSP_CONTRACTS OC,OHSP_TRANSACTIONS OT,ISINS_MICS IM,ISINS ISNS,MICS MCS,";
			sqlStr = sqlStr + "SEC_ADDITIONAL_DEFS SAD ";
			sqlStr = sqlStr + "WHERE ";
			sqlStr = sqlStr + "AIM.CSD_ACC_ID_OID=AI.CSD_ACC_ID_OID(+) ";
			sqlStr = sqlStr + "AND AI.REGISTRY_NO_OID=INVS.OBJID(+) ";
			sqlStr = sqlStr + "AND OT.ISIN_MIC_OID=IM.OBJID ";
			sqlStr = sqlStr + "AND IM.ISIN_OID=ISNS.OBJID ";
			sqlStr = sqlStr + "AND IM.ISIN_OID=ISNS.OBJID ";
			sqlStr = sqlStr + "AND IM.MIC_OID=MCS.OBJID ";
			sqlStr = sqlStr + "AND OT.ADD_DEF_CODE_OID=SAD.OBJID ";
			sqlStr = sqlStr + "AND OC.OBJID=OT.CONTRACTNO_OID ";
			sqlStr = sqlStr + "AND OC.BORROW_MBR_ID_OID=MBRS.OBJID ";
			sqlStr = sqlStr + "AND OC.BORROW_ACC_ID_OID=AIM.CSD_ACC_ID_OID ";

			sqlStr = sqlStr + "AND OC.RECORD_STATUS='A' ";
			sqlStr = sqlStr + "AND OT.RECORD_STATUS='A' ";

			if (!KURUM.equals("")) {
				sqlStr = sqlStr + "AND MBRS.MBR_ID LIKE NVL(?,'%') ";
				sqlSp.put("PARAMS", index, "-1", KURUM);
				index++;

			}
			if (!HESAP_NO.equals("")) {
				sqlStr = sqlStr + "AND AIM.MBR_ACC_NO = ? ";
				sqlSp.put("PARAMS", index, "-1", HESAP_NO);
				index++;
			}
			if (!SICIL_NO.equals("")) {
				sqlStr = sqlStr + "AND INVS.REGISTRY_NO = ? ";
				sqlSp.put("PARAMS", index, "-1", SICIL_NO);
				index++;
			}
			if (!ISIN_KODU.equals("")) {
				sqlStr = sqlStr + "AND ISNS.ISIN LIKE  ? ";
				sqlSp.put("PARAMS", index, "-1", ISIN_KODU + "%");
				index++;
			}
			if (!EK_TANIM_KODU.equals("")) {
				sqlStr = sqlStr + "AND SAD.ADD_DEF_CODE LIKE  ? ";
				sqlSp.put("PARAMS", index, "-1", EK_TANIM_KODU + "%");
				index++;
			}
			if (!ISLEM_TAR.equals("")) {
				sqlStr = sqlStr + "AND TO_CHAR(OT.TRANX_DATE,'YYYYMMDD') =? ";
				sqlSp.put("PARAMS", index, "-1", ISLEM_TAR);
				index++;
			}
			if (!VADE_TAR.equals("")) {
				sqlStr = sqlStr + "AND TO_CHAR(OC.MATURITY_DATE,'YYYYMMDD') =? ";
				sqlSp.put("PARAMS", index, "-1", VADE_TAR);
				index++;
			}
			if (!ISLEM_SONUC_BILG.equals("")) {
				sqlStr = sqlStr + "AND OC.CONTRACT_STAT = ? ";
				sqlSp.put("PARAMS", index, "-1", ISLEM_SONUC_BILG);
				index++;
			}
			if (!KAPANMA_TAR.equals("")) {
				sqlStr = sqlStr + "AND TO_CHAR(OC.CLOSING_DATE,'YYYYMMDD') =? ";
				sqlSp.put("PARAMS", index, "-1", KAPANMA_TAR);
				index++;
			}
			if (!KOMISYON_ORANI.equals("") && !(KOMISYON_ORANI.equals("0.000"))) {
				sqlStr = sqlStr + "AND OC.COMISSION = ? ";
				sqlSp.put("PARAMS", index, "-1", KOMISYON_ORANI);
				index++;
			}
			if (!SOZLESME_NO.equals("")) {
				sqlStr = sqlStr + "AND OC.CONTRACTNO = ? ";
				sqlSp.put("PARAMS", index, "-1", SOZLESME_NO);
				index++;
			}
			if (!SOZLESME_GIRIS_TARIHI.equals("")) {
				sqlStr = sqlStr + "AND OC.CONTRACT_DATE = TO_DATE( ? ,'YYYYMMDD') ";
				sqlSp.put("PARAMS", index, "-1", SOZLESME_GIRIS_TARIHI);
				index++;
			}
			if (!TEMDIT.equals("")) {
				sqlStr = sqlStr + "AND DECODE(TRIM(OC.RENEWED_CONTRACTNO_OID), NULL, 'Y', 'V') = ? ";
				sqlSp.put("PARAMS", index, "-1", TEMDIT);
				index++;
			}

			sqlStr = sqlStr + ") A ";

			sqlStr = sqlStr + " ORDER BY A.OBJID";

		}

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;

	}

}
