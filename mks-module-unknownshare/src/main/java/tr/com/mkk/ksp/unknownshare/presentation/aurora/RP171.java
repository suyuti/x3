/*
 * Created on 31.Oca.2005
 */
package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author abaser
 */
public class RP171 extends AbstractReport {

	/**
	 * 
	 */

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();
		int index = 0;
		StringBuilder sqlStrBuffer = new StringBuilder("");

		sqlStrBuffer.append(" 	SELECT	 ");
		sqlStrBuffer.append(" 	  /* RP171 Bilinmeyen Paylar */	 ");
		sqlStrBuffer.append(" 	  ISLEM_TARIHI,	 ");
		sqlStrBuffer.append(" 	  AK_ONAY_TARIHI,	 ");
		sqlStrBuffer.append(" 	  DONUSUM_TARIHI,	 ");
		sqlStrBuffer.append(" 	  KURUM,	 ");
		sqlStrBuffer.append(" 	  ESKI_ISIN,	 ");
		sqlStrBuffer.append(" 	  YENI_ISIN,	 ");
		sqlStrBuffer.append(" 	  YENI_ISIN_BIST_KODU,	 ");
		sqlStrBuffer.append(" 	  YENI_ISIN_ACIKLAMA,	 ");
		sqlStrBuffer.append(" 	  BIST_GRUBU,	 ");
		sqlStrBuffer.append(" 	  ISLEM_DURUMU,	 ");
		sqlStrBuffer.append(" 	  ESKI_EK_TANIM,	 ");
		sqlStrBuffer.append(" 	  YENI_EK_TANIM,	 ");
		sqlStrBuffer.append(" 	  HESAP_NO,	 ");
		sqlStrBuffer.append(" 	  ALT_HESAP,	 ");
		sqlStrBuffer.append(" 	  MKK_SICIL_NO,	 ");
		sqlStrBuffer.append(" 	  AD_SOYAD_UNVAN,	 ");
		sqlStrBuffer.append(" 	  ADET,	 ");
		sqlStrBuffer.append(" 	  KAYIT_UCRETI,	 ");
		sqlStrBuffer.append(" 	  RT_GONDEREN_UYE,	 ");
		sqlStrBuffer.append(" 	  RT_GONDEREN_HESAP,	 ");
		sqlStrBuffer.append(" 	  SATIS_SURESI,	 ");
		sqlStrBuffer.append(" 	  TSP_ISLEMI,	 ");
		sqlStrBuffer.append(" 	  SATIS_KISITI,	 ");
		sqlStrBuffer.append(" 	  SATIS_FORMU,	 ");
		sqlStrBuffer.append(" 	  ACIKLAMA       ");
		sqlStrBuffer.append(" 	FROM	 ");
		sqlStrBuffer.append(" 	  (SELECT	 ");
		sqlStrBuffer.append(" 	    /* RP171 Bilinmeyen Paylar */	 ");
		sqlStrBuffer.append(" 	    TO_CHAR(adct.CREATION_DATE, 'DD/MM/YYYY') ISLEM_TARIHI,	 ");
		sqlStrBuffer.append(" 	    TO_CHAR(adct.AK_TRANSF_APP_DATE, 'DD/MM/YYYY') AK_ONAY_TARIHI,	 ");
		sqlStrBuffer.append(" 	    DECODE(adct.OP_STAT, 'KP', '','GR','', TO_CHAR(adct.TRANSFORM_DATE, 'DD/MM/YYYY') ) DONUSUM_TARIHI,	 ");
		sqlStrBuffer.append(" 	    m.MBR_ID KURUM,	 ");
		sqlStrBuffer.append(" 	    isn_old.ISIN ESKI_ISIN,	 ");
		sqlStrBuffer.append(" 	    isn_new.ISIN YENI_ISIN,	 ");
		sqlStrBuffer.append(" 	    isn_mic_new.EXCH_CODE YENI_ISIN_BIST_KODU,	 ");
		sqlStrBuffer.append(" 	    isn_new.ISIN_DESC YENI_ISIN_ACIKLAMA,	 ");
		sqlStrBuffer.append(" 	    isn_mic_new.GROUP_CODE BIST_GRUBU,	 ");
		sqlStrBuffer.append(" 	    adct.OP_STAT ISLEM_DURUMU,	 ");
		sqlStrBuffer.append(" 	    add_def_old.ADD_DEF_CODE ESKI_EK_TANIM,	 ");
		sqlStrBuffer.append(" 	    add_def_new.ADD_DEF_CODE YENI_EK_TANIM,	 ");
		sqlStrBuffer.append(" 	    aim.MBR_ACC_NO HESAP_NO,	 ");
		sqlStrBuffer.append(" 	    sa.SUB_ACC_CODE ALT_HESAP,	 ");
		sqlStrBuffer.append(" 	    inv.REGISTRY_NO MKK_SICIL_NO,	 ");
		sqlStrBuffer.append(" 	    TRIM (inv.FIRST_NAME || ' ' || inv.LAST_NAME || inv.TITLE) AD_SOYAD_UNVAN,");
		sqlStrBuffer.append(" 	    NVL(adct.AMOUNT, 0) ADET,	 ");
		sqlStrBuffer.append(" 	    NVL(adct.REG_PRICE, 0) KAYIT_UCRETI,	 ");
		sqlStrBuffer.append(" 	    plmbr.MBR_ID RT_GONDEREN_UYE,	 ");
		sqlStrBuffer.append(" 	    plaim.MBR_ACC_NO RT_GONDEREN_HESAP,	 ");
		sqlStrBuffer.append(" 	    NVL((SUBSTR(adct.SELLING_PERIOD,0,LENGTH(adct.SELLING_PERIOD)-1)	 ");
		sqlStrBuffer.append(" 	    || ' '	 ");
		sqlStrBuffer.append(" 	    || DECODE(SUBSTR(adct.SELLING_PERIOD,LENGTH(adct.SELLING_PERIOD)),'A','AY','Y','YIL', 'H','HAFTA')),'') SATIS_SURESI,	 ");
		sqlStrBuffer.append(" 	    NVL2(adct.DEBIT_CONSTR,'EVET','') TSP_ISLEMI,	 ");
		sqlStrBuffer.append(" 	    DECODE(adct.DEBIT_CONSTR, 'Y','EVET','N','HAYIR') SATIS_KISITI,	 ");
		sqlStrBuffer.append(" 	    DECODE(adct.SALES_FORM,'Y','EVET') SATIS_FORMU,	 ");
		sqlStrBuffer.append(" 	    adct.DESCRIPTION ACIKLAMA ");
		sqlStrBuffer.append(" 	  FROM add_def_code_trans adct,	 ");
		sqlStrBuffer.append(" 	    members m,	 ");
		sqlStrBuffer.append(" 	    isins_mics isn_mic_old,	 ");
		sqlStrBuffer.append(" 	    isins_mics isn_mic_new,	 ");
		sqlStrBuffer.append(" 	    isins isn_old,	 ");
		sqlStrBuffer.append(" 	    isins isn_new,	 ");
		sqlStrBuffer.append(" 	    sec_additional_defs add_def_old,	 ");
		sqlStrBuffer.append(" 	    sec_additional_defs add_def_new,	 ");
		sqlStrBuffer.append(" 	    accs_in_mbrs aim,	 ");
		sqlStrBuffer.append(" 	    sub_accounts sa,	 ");
		sqlStrBuffer.append(" 	    investors inv,	 ");
		sqlStrBuffer.append(" 	    pl_list pl,	 ");
		sqlStrBuffer.append(" 	    members plmbr,	 ");
		sqlStrBuffer.append(" 	    accs_in_mbrs plaim	 ");
		sqlStrBuffer.append(" 	  WHERE adct.RECORD_STATUS         = 'A'	 ");
		sqlStrBuffer.append(" 	  AND m.RECORD_STATUS(+)           = 'A'	 ");
		sqlStrBuffer.append(" 	  AND inv.RECORD_STATUS(+)         = 'A'	 ");
		sqlStrBuffer.append(" 	  AND isn_mic_old.RECORD_STATUS    = 'A'	 ");
		sqlStrBuffer.append(" 	  AND isn_mic_new.RECORD_STATUS    = 'A'	 ");
		sqlStrBuffer.append(" 	  AND isn_old.RECORD_STATUS        = 'A'	 ");
		sqlStrBuffer.append(" 	  AND isn_new.RECORD_STATUS        = 'A'	 ");
		sqlStrBuffer.append(" 	  AND add_def_old.RECORD_STATUS(+) = 'A'	 ");
		sqlStrBuffer.append(" 	  AND add_def_new.RECORD_STATUS(+) = 'A'	 ");
		sqlStrBuffer.append(" 	  AND aim.RECORD_STATUS(+)         = 'A'	 ");
		sqlStrBuffer.append(" 	  AND sa.RECORD_STATUS(+)          = 'A'	 ");
		sqlStrBuffer.append(" 	  AND pl.record_status(+)          = 'A'	 ");
		sqlStrBuffer.append(" 	  AND plmbr.record_status(+)       = 'A'	 ");
		sqlStrBuffer.append(" 	  AND plaim.record_status(+)       = 'A'	 ");
		sqlStrBuffer.append(" 	  AND adct.REGISTRY_NO_OID         = inv.OBJID(+)	 ");
		sqlStrBuffer.append(" 	  AND isn_mic_old.ISIN_OID         = isn_old.OBJID	 ");
		sqlStrBuffer.append(" 	  AND isn_mic_new.ISIN_OID         = isn_new.OBJID	 ");
		sqlStrBuffer.append(" 	  AND adct.MBR_ID_OID              = m.OBJID(+)	 ");
		sqlStrBuffer.append(" 	  AND adct.OLD_ISIN_MIC_OID        = isn_mic_old.OBJID	 ");
		sqlStrBuffer.append(" 	  AND adct.ISIN_MIC_OID            = isn_mic_new.OBJID	 ");
		sqlStrBuffer.append(" 	  AND adct.OLD_ADD_DEF_CODE_OID    = add_def_old.OBJID(+)	 ");
		sqlStrBuffer.append(" 	  AND adct.ADD_DEF_CODE_OID        = add_def_new.OBJID(+)	 ");
		sqlStrBuffer.append(" 	  AND adct.INV_ACC_ID_OID          = aim.CSD_ACC_ID_OID(+)	 ");
		sqlStrBuffer.append(" 	  AND adct.INV_SUB_ACC_ID_OID      = sa.OBJID (+)	 ");
		sqlStrBuffer.append(" 	  AND adct.PL_LIST_OID             = pl.OBJID (+)	 ");
		sqlStrBuffer.append(" 	  AND pl.SDR_MBR_ID_OID            = plmbr.OBJID (+)	 ");
		sqlStrBuffer.append(" 	  AND pl.SDR_ACC_ID_OID            = plaim.CSD_ACC_ID_OID (+)	 ");
		sqlStrBuffer.append(" 	  AND (sa.sub_acc_code            <> 'RHNA' or sa.sub_acc_code is null )	 ");

		if (!bagIn.get("KURUM").toString().equals("")) {
			sqlStrBuffer.append("AND m.MBR_ID=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("KURUM").toString());
		}

		if (!bagIn.get("ISLEM_TARIHI_1").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.CREATION_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISLEM_TARIHI_1").toString());
		}

		if (!bagIn.get("ISLEM_TARIHI_2").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.CREATION_DATE) <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISLEM_TARIHI_2").toString());
		}

		if (!bagIn.get("AK_ONAY_TARIHI_1").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.AK_TRANSF_APP_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("AK_ONAY_TARIHI_1").toString());
		}

		if (!bagIn.get("AK_ONAY_TARIHI_2").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.AK_TRANSF_APP_DATE) <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("AK_ONAY_TARIHI_2").toString());
		}

		if (!bagIn.get("DONUSUM_TARIHI_1").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.TRANSFORM_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("DONUSUM_TARIHI_1").toString());
		}

		if (!bagIn.get("DONUSUM_TARIHI_2").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.TRANSFORM_DATE) <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("DONUSUM_TARIHI_2").toString());
		}

		if (!bagIn.get("OP_STAT").toString().equals("")) {
			sqlStrBuffer.append("AND adct.OP_STAT=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("OP_STAT").toString());
		}


		if (!bagIn.get("ESKI_ISIN").toString().equals("")) {
			sqlStrBuffer.append("AND isn_old.ISIN=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ESKI_ISIN").toString());
		}

		if (!bagIn.get("YENI_ISIN").toString().equals("")) {
			sqlStrBuffer.append("AND isn_new.ISIN =? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("YENI_ISIN").toString());
		}

		if (!bagIn.get("ESKI_EK_TANIM").toString().equals("")) {
			sqlStrBuffer.append("AND add_def_old.ADD_DEF_CODE=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ESKI_EK_TANIM").toString());
		}

		if (!bagIn.get("YENI_EK_TANIM").toString().equals("")) {
			sqlStrBuffer.append("AND add_def_new.ADD_DEF_CODE=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("YENI_EK_TANIM").toString());
		}

		if (!bagIn.get("HESAP_NO").toString().equals("")) {
			sqlStrBuffer.append("AND aim.MBR_ACC_NO=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("HESAP_NO").toString());
		}

		if (!bagIn.get("ISLEM_TIPI").toString().equals("H")) {
			sqlStrBuffer.append("AND adct.DEBIT_CONSTR is not null ");
		}

		if (!"".equals(bagIn.get("TALIMAT_KODU").toString())) {
			if ("KIYDC-KIYDG".equals(bagIn.get("TALIMAT_KODU").toString()))
				sqlStrBuffer.append("AND (adct.TALIMAT_KODU = ?  OR adct.TALIMAT_KODU is null) ");
			else
				sqlStrBuffer.append("AND adct.TALIMAT_KODU = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("TALIMAT_KODU").toString());
		}
		
		if (!bagIn.get("REG_NO").toString().equals("")) {
			sqlStrBuffer.append(" AND inv.REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("REG_NO").toString());
		}

		sqlStrBuffer.append(" 	    UNION ALL	 ");
		sqlStrBuffer.append(" 	    SELECT	 ");
		sqlStrBuffer.append(" 	    /* RP171 Bilinmeyen Paylar */	 ");
		sqlStrBuffer.append(" 	    TO_CHAR(adct.CREATION_DATE, 'DD/MM/YYYY') ISLEM_TARIHI,	 ");
		sqlStrBuffer.append(" 	    TO_CHAR(adct.AK_TRANSF_APP_DATE, 'DD/MM/YYYY') AK_ONAY_TARIHI,	 ");
		sqlStrBuffer.append(" 	    DECODE(adct.OP_STAT, 'KP', '','GR','', TO_CHAR(adct.TRANSFORM_DATE, 'DD/MM/YYYY') ) DONUSUM_TARIHI,	 ");
		sqlStrBuffer.append(" 	    m.MBR_ID KURUM,	 ");
		sqlStrBuffer.append(" 	    isn_old.ISIN ESKI_ISIN,	 ");
		sqlStrBuffer.append(" 	    isn_new.ISIN YENI_ISIN,	 ");
		sqlStrBuffer.append(" 	    isn_mic_new.EXCH_CODE YENI_ISIN_BIST_KODU,	 ");
		sqlStrBuffer.append(" 	    isn_new.ISIN_DESC YENI_ISIN_ACIKLAMA,	 ");
		sqlStrBuffer.append(" 	    isn_mic_new.GROUP_CODE BIST_GRUBU,	 ");
		sqlStrBuffer.append(" 	    adct.OP_STAT ISLEM_DURUMU,	 ");
		sqlStrBuffer.append(" 	    add_def_old.ADD_DEF_CODE ESKI_EK_TANIM,	 ");
		sqlStrBuffer.append(" 	    add_def_new.ADD_DEF_CODE YENI_EK_TANIM,	 ");
		sqlStrBuffer.append(" 	    aim.MBR_ACC_NO HESAP_NO,	 ");
		sqlStrBuffer.append(" 	    sa.SUB_ACC_CODE ALT_HESAP,	 ");
		sqlStrBuffer.append(" 	    inv2.REGISTRY_NO MKK_SICIL_NO,	 ");
		sqlStrBuffer.append(" 	    TRIM (inv.FIRST_NAME || ' ' || inv.LAST_NAME || inv.TITLE) AD_SOYAD_UNVAN,");
		sqlStrBuffer.append(" 	    NVL(adct.AMOUNT, 0) ADET,	 ");
		sqlStrBuffer.append(" 	    NVL(adct.REG_PRICE, 0) KAYIT_UCRETI,	 ");
		sqlStrBuffer.append(" 	    plmbr.MBR_ID RT_GONDEREN_UYE,	 ");
		sqlStrBuffer.append(" 	    plaim.MBR_ACC_NO RT_GONDEREN_HESAP,	 ");
		sqlStrBuffer.append(" 	    NVL((SUBSTR(adct.SELLING_PERIOD,0,LENGTH(adct.SELLING_PERIOD)-1)	 ");
		sqlStrBuffer.append(" 	    || ' '	 ");
		sqlStrBuffer.append(" 	    || DECODE(SUBSTR(adct.SELLING_PERIOD,LENGTH(adct.SELLING_PERIOD)),'A','AY','Y','YIL', 'H','HAFTA')),'') SATIS_SURESI,	 ");
		sqlStrBuffer.append(" 	    NVL2(adct.DEBIT_CONSTR,'EVET','') TSP_ISLEMI,	 ");
		sqlStrBuffer.append(" 	    DECODE(adct.DEBIT_CONSTR, 'Y','EVET','N','HAYIR') SATIS_KISITI,	 ");
		sqlStrBuffer.append(" 	    DECODE(adct.SALES_FORM,'Y','EVET') SATIS_FORMU,	 ");
		sqlStrBuffer.append(" 	    adct.DESCRIPTION ACIKLAMA ");
		sqlStrBuffer.append(" 	  FROM add_def_code_trans adct,	 ");
		sqlStrBuffer.append(" 	    members m,	 ");
		sqlStrBuffer.append(" 	    isins_mics isn_mic_old,	 ");
		sqlStrBuffer.append(" 	    isins_mics isn_mic_new,	 ");
		sqlStrBuffer.append(" 	    isins isn_old,	 ");
		sqlStrBuffer.append(" 	    isins isn_new,	 ");
		sqlStrBuffer.append(" 	    sec_additional_defs add_def_old,	 ");
		sqlStrBuffer.append(" 	    sec_additional_defs add_def_new,	 ");
		sqlStrBuffer.append(" 	    accs_in_mbrs aim,	 ");
		sqlStrBuffer.append(" 	    sub_accounts sa,	 ");
		sqlStrBuffer.append(" 	    investors inv,	 ");
		sqlStrBuffer.append(" 	    investors inv2,	 ");
		sqlStrBuffer.append(" 	   pl_list pl,	 ");
		sqlStrBuffer.append(" 	   members plmbr,	 ");
		sqlStrBuffer.append(" 	    accs_in_mbrs plaim	 ");
		sqlStrBuffer.append(" 	  WHERE adct.RECORD_STATUS         = 'A'	 ");
		sqlStrBuffer.append(" 	  AND m.RECORD_STATUS(+)           = 'A'	 ");
		sqlStrBuffer.append(" 	  AND inv.RECORD_STATUS(+)         = 'A'	 ");
		sqlStrBuffer.append(" 	  AND isn_mic_old.RECORD_STATUS    = 'A'	 ");
		sqlStrBuffer.append(" 	  AND isn_mic_new.RECORD_STATUS    = 'A'	 ");
		sqlStrBuffer.append(" 	  AND isn_old.RECORD_STATUS        = 'A'	 ");
		sqlStrBuffer.append(" 	  AND isn_new.RECORD_STATUS        = 'A'	 ");
		sqlStrBuffer.append(" 	  AND add_def_old.RECORD_STATUS(+) = 'A'	 ");
		sqlStrBuffer.append(" 	  AND add_def_new.RECORD_STATUS(+) = 'A'	 ");
		sqlStrBuffer.append(" 	  AND aim.RECORD_STATUS(+)         = 'A'	 ");
		sqlStrBuffer.append(" 	  AND sa.RECORD_STATUS(+)          = 'A'	 ");
		sqlStrBuffer.append(" 	  AND pl.record_status(+)          = 'A'	 ");
		sqlStrBuffer.append(" 	  AND plmbr.record_status(+)       = 'A'	 ");
		sqlStrBuffer.append(" 	  AND plaim.record_status(+)       = 'A'	 ");
		sqlStrBuffer.append(" 	  AND adct.RHNA_INV_OID            = inv.OBJID(+)	 ");
		sqlStrBuffer.append(" 	  AND adct.registry_no_oid         = inv2.OBJID(+)	 ");
		sqlStrBuffer.append(" 	  AND isn_mic_old.ISIN_OID         = isn_old.OBJID	 ");
		sqlStrBuffer.append(" 	  AND isn_mic_new.ISIN_OID         = isn_new.OBJID	 ");
		sqlStrBuffer.append(" 	  AND adct.MBR_ID_OID              = m.OBJID(+)	 ");
		sqlStrBuffer.append(" 	  AND adct.OLD_ISIN_MIC_OID        = isn_mic_old.OBJID	 ");
		sqlStrBuffer.append(" 	  AND adct.ISIN_MIC_OID            = isn_mic_new.OBJID	 ");
		sqlStrBuffer.append(" 	  AND adct.OLD_ADD_DEF_CODE_OID    = add_def_old.OBJID(+)	 ");
		sqlStrBuffer.append(" 	  AND adct.ADD_DEF_CODE_OID        = add_def_new.OBJID(+)	 ");
		sqlStrBuffer.append(" 	  AND adct.INV_ACC_ID_OID          = aim.CSD_ACC_ID_OID(+)	 ");
		sqlStrBuffer.append(" 	  AND adct.INV_SUB_ACC_ID_OID      = sa.OBJID(+)	 ");
		sqlStrBuffer.append(" 	  AND adct.PL_LIST_OID             = pl.OBJID (+)	 ");
		sqlStrBuffer.append(" 	  AND pl.SDR_MBR_ID_OID            = plmbr.OBJID (+)	 ");
		sqlStrBuffer.append(" 	  AND pl.SDR_ACC_ID_OID            = plaim.CSD_ACC_ID_OID (+)	 ");
		sqlStrBuffer.append(" 	  AND sa.sub_acc_code            = 'RHNA'	 ");

		if (!bagIn.get("KURUM").toString().equals("")) {
			sqlStrBuffer.append("AND m.MBR_ID=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("KURUM").toString());
		}

		if (!bagIn.get("ISLEM_TARIHI_1").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.CREATION_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISLEM_TARIHI_1").toString());
		}

		if (!bagIn.get("ISLEM_TARIHI_2").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.CREATION_DATE) <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISLEM_TARIHI_2").toString());
		}

		if (!bagIn.get("AK_ONAY_TARIHI_1").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.AK_TRANSF_APP_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("AK_ONAY_TARIHI_1").toString());
		}

		if (!bagIn.get("AK_ONAY_TARIHI_2").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.AK_TRANSF_APP_DATE) <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("AK_ONAY_TARIHI_2").toString());
		}

		if (!bagIn.get("DONUSUM_TARIHI_1").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.TRANSFORM_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("DONUSUM_TARIHI_1").toString());
		}

		if (!bagIn.get("DONUSUM_TARIHI_2").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.TRANSFORM_DATE) <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("DONUSUM_TARIHI_2").toString());
		}

		if (!bagIn.get("OP_STAT").toString().equals("")) {
			sqlStrBuffer.append("AND adct.OP_STAT=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("OP_STAT").toString());
		}

		if (!bagIn.get("ESKI_ISIN").toString().equals("")) {
			sqlStrBuffer.append("AND isn_old.ISIN=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ESKI_ISIN").toString());
		}

		if (!bagIn.get("YENI_ISIN").toString().equals("")) {
			sqlStrBuffer.append("AND isn_new.ISIN =? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("YENI_ISIN").toString());
		}

		if (!bagIn.get("ESKI_EK_TANIM").toString().equals("")) {
			sqlStrBuffer.append("AND add_def_old.ADD_DEF_CODE=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ESKI_EK_TANIM").toString());
		}

		if (!bagIn.get("YENI_EK_TANIM").toString().equals("")) {
			sqlStrBuffer.append("AND add_def_new.ADD_DEF_CODE=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("YENI_EK_TANIM").toString());
		}

		if (!bagIn.get("HESAP_NO").toString().equals("")) {
			sqlStrBuffer.append("AND aim.MBR_ACC_NO=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("HESAP_NO").toString());
		}

		if (!bagIn.get("ISLEM_TIPI").toString().equals("H")) {
			sqlStrBuffer.append("AND adct.DEBIT_CONSTR is not null ");
		}

		if (!"".equals(bagIn.get("TALIMAT_KODU").toString())) {
			if ("KIYDC-KIYDG".equals(bagIn.get("TALIMAT_KODU").toString()))
				sqlStrBuffer.append("AND (adct.TALIMAT_KODU = ?  OR adct.TALIMAT_KODU is null) ");
			else
				sqlStrBuffer.append("AND adct.TALIMAT_KODU = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("TALIMAT_KODU").toString());
		}
		
		if (!bagIn.get("REG_NO").toString().equals("")) {
			sqlStrBuffer.append(" AND inv2.REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("REG_NO").toString());
		}

		sqlStrBuffer.append(" 	  )	 ");
		sqlStrBuffer.append(" 	ORDER BY ISLEM_TARIHI,	 ");
		sqlStrBuffer.append(" 	  DONUSUM_TARIHI,	 ");
		sqlStrBuffer.append(" 	  KURUM,	 ");
		sqlStrBuffer.append(" 	  ESKI_ISIN,	 ");
		sqlStrBuffer.append(" 	  YENI_ISIN,	 ");
		sqlStrBuffer.append(" 	  ESKI_EK_TANIM,	 ");
		sqlStrBuffer.append(" 	  YENI_EK_TANIM,	 ");
		sqlStrBuffer.append(" 	  HESAP_NO,	 ");
		sqlStrBuffer.append(" 	  ALT_HESAP,	 ");
		sqlStrBuffer.append(" 	  ADET,	 ");
		sqlStrBuffer.append(" 	  ISLEM_DURUMU	 ");

		spOut.put("SQL_STR", sqlStrBuffer.toString());

		return spOut;

	}

}
