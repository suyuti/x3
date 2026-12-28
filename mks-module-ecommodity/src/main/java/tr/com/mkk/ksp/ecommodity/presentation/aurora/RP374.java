package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.TuribUtil;

/**
 * Java class to produce the report SQL for RP381 report.
 * 
 * @author myildirim
 *
 */
public class RP374 extends AbstractReport {

	public SP generateDWSQLString(CSBag bagIn) throws CSException, KSPException {

		StringBuilder sqlBuilder = new StringBuilder();
		SP spOut = new SP();
		int index = 0;

		String ldUyeKodu = bagIn.get("LD_UYE_KODU").toString();
		String ldSubeKodu = bagIn.get("LD_SUBE_KODU").toString();
		String isinKodu1 = bagIn.get("ISIN_KODU1").toString();
		String isinKodu2 = bagIn.get("ISIN_KODU2").toString();
		String date1 = bagIn.get("DATE1").toString();
		String date2 = bagIn.get("DATE2").toString();
		String uyeKodu = bagIn.get("UYE_KODU").toString();
		String hesapNo = bagIn.get("HESAP_NO").toString();

		if (!StringUtils.isNotBlank(ldUyeKodu))
			ExceptionHandler.throwCSException("LD Üye Kodu girilmesi zorunlu");
		
		TuribUtil.checkTradeDateBeforeTuribProdDate(date1,date2);

		sqlBuilder.append(" /*RP374*/ ");
		sqlBuilder.append(" SELECT  ");
		sqlBuilder.append(" 	TO_CHAR (TO_DATE(A.DATE_OID, 'YYYYMMDD'), 'DD/MM/YYYY') 	ISLEM_TARIHI, ");
		sqlBuilder.append(" 	I.IHR_MBR_ID 												IHRACCI_KODU, ");
		sqlBuilder.append(" 	D.BRANCH_NAME   											SUBE, ");
		sqlBuilder.append(" 	A.ISIN 														ISIN, ");
		sqlBuilder.append(" 	A.ISIN_DESC 												ISIN_ACIKLAMA, ");
		sqlBuilder.append(" 	E.SATICI_UYE_KODU 											UYE_KODU, ");
		sqlBuilder.append(" 	E.SATICI_MUSTERI_NO 										HESAP_NO, ");
		sqlBuilder.append(" 	FI.FROM_AD_SOYAD_UNVAN 										SATICI_AD_SOYAD_UNVAN, ");
		sqlBuilder.append(" 	FI.FROM_ADRES												SATICI_ADRES, ");
		sqlBuilder.append(" 	FI.FROM_TAX_NO 												SATICI_TCKN_VKN, ");
		sqlBuilder.append(" 	FI.FROM_TAX_DEPT 											SATICI_VERGI_DAIRESI, ");
		sqlBuilder.append(" 	FI.FROM_ACC_PARTNER_PCT 									SATICI_SAHIPLIK_ORANI, ");
		sqlBuilder.append(" 	FI2.TO_AD_SOYAD_UNVAN 										ALICI_AD_SOYAD_UNVAN, ");
		sqlBuilder.append(" 	FI2.TO_ADRES 												ALICI_ADRES, ");
		sqlBuilder.append(" 	FI2.TO_TAX_NO 												ALICI_TCKN_VKN, ");
		sqlBuilder.append(" 	FI2.TO_TAX_DEPT 											ALICI_VERGI_DAIRESI, ");
		sqlBuilder.append(" 	FI2.TO_ACC_PARTNER_PCT 										ALICI_SAHIPLIK_ORANI, ");
		sqlBuilder.append(" 	A.ADET 														ISLEM_NOMINAL_ADET, ");
		sqlBuilder.append(" 	DC.DEPOSITORY_COUNT 										DEPO_GUN_SAYISI, ");
		sqlBuilder.append(" 	DC.AMOUNT 													DEPO_GUN_ADET, ");
		sqlBuilder.append(" 	A.DEPO_UCRET 												DEPO_UCRET, ");
		sqlBuilder.append(" 	A.SOZLESMENO_SRV 											SARTLI_VIRMAN_SOZLESME_NO, ");
		sqlBuilder.append(" 	FI.AL_SAT_BELGE_NO 											ALIM_SATIM_BELGE_NO, ");
		sqlBuilder.append(" 	E.Sozlesmeno_Borsa 											BORSA_SOZLESME_NO,  ");
		sqlBuilder.append(" 	A.FIYAT 											        FIYAT  ");
		sqlBuilder.append(" FROM ");
		sqlBuilder.append(" 	VERA.ELUS_AS_ACC A, ");
		sqlBuilder.append(" 	VERA.ELUS_AS_ACC A2, ");
		sqlBuilder.append(" 	VERA.ELUS_AS_FROM_EXT E, ");
		sqlBuilder.append(" 	VERA.ISINS_MICS I, ");
		sqlBuilder.append(" 	VERA.EC_ISIN_DETAIL C, ");
		sqlBuilder.append(" 	VERA.EC_BRANCHES D , ");
		sqlBuilder.append(" 	VERA.Ec_Exch_Contracts_Depository DC , ");
		sqlBuilder.append(" 	( ");
		sqlBuilder.append(" 	SELECT ");
		sqlBuilder.append(" 		DISTINCT S.DATE_OID, ");
		sqlBuilder.append(" 		S.AL_SAT_BELGE_NO, ");
		sqlBuilder.append(" 		S.INST_ID, ");
		sqlBuilder.append(" 		S.FROM_AD_SOYAD_UNVAN, ");
		sqlBuilder.append(" 		S.FROM_ADRES, ");
		sqlBuilder.append(" 		S.FROM_TAX_NO, ");
		sqlBuilder.append(" 		S.FROM_TAX_DEPT, ");
		sqlBuilder.append(" 		D.MOBILE, ");
		sqlBuilder.append(" 		S.FROM_INV_EMAIL, ");
		sqlBuilder.append(" 		S.FROM_ACC_PARTNER_PCT ");
		sqlBuilder.append(" 	FROM ");
		sqlBuilder.append(" 		VERA.ELUS_AS_INV S, ");
		sqlBuilder.append(" 		VERA.INV_ADDRESSES D ");
		sqlBuilder.append(" 	WHERE ");
		sqlBuilder.append(" 		S.RECORD_STATUS = 'A' ");
		sqlBuilder.append(" 		AND S.FROM_INV_OID = D.INV_OID ");
		sqlBuilder.append(" 		AND D.RECORD_STATUS = 'A' ");
		sqlBuilder.append(" 		AND D.ADRS_CLASS_CODE = 'I' ");

		if (StringUtils.isNotEmpty(date1)) {
			sqlBuilder.append(" AND S.DATE_OID BETWEEN TO_NUMBER(TO_CHAR(TO_DATE(?, 'YYYYMMDD'), 'YYYYMMDD')) ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", date1);
		}
		if (StringUtils.isNotEmpty(date2)) {
			sqlBuilder.append("  AND TO_NUMBER(TO_CHAR(TO_DATE(?, 'YYYYMMDD'), 'YYYYMMDD')) ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", date2);
		}
		sqlBuilder.append(" ) FI, ");
		sqlBuilder.append(" 	( ");
		sqlBuilder.append(" 	SELECT ");
		sqlBuilder.append(" 		DISTINCT S.DATE_OID, ");
		sqlBuilder.append(" 		S.AL_SAT_BELGE_NO, ");
		sqlBuilder.append(" 		S.INST_ID, ");
		sqlBuilder.append(" 		S.TO_AD_SOYAD_UNVAN, ");
		sqlBuilder.append(" 		S.TO_ADRES, ");
		sqlBuilder.append(" 		S.TO_TAX_NO, ");
		sqlBuilder.append(" 		S.TO_TAX_DEPT, ");
		sqlBuilder.append(" 		D.MOBILE TO_MOBILE, ");
		sqlBuilder.append(" 		S.TO_INV_EMAIL, ");
		sqlBuilder.append(" 		S.TO_ACC_PARTNER_PCT ");
		sqlBuilder.append(" 	FROM ");
		sqlBuilder.append(" 		VERA.ELUS_AS_INV S, ");
		sqlBuilder.append(" 		VERA.INV_ADDRESSES D ");
		sqlBuilder.append(" 	WHERE ");
		sqlBuilder.append(" 		S.RECORD_STATUS = 'A' ");
		sqlBuilder.append(" 		AND S.TO_INV_OID = D.INV_OID ");
		sqlBuilder.append(" 		AND D.RECORD_STATUS = 'A' ");
		sqlBuilder.append(" 		AND D.ADRS_CLASS_CODE = 'I' ");

		if (StringUtils.isNotEmpty(date1)) {
			sqlBuilder.append(" AND S.DATE_OID BETWEEN TO_NUMBER(TO_CHAR(TO_DATE(?, 'YYYYMMDD'), 'YYYYMMDD')) ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", date1);
		}

		if (StringUtils.isNotEmpty(date2)) {
			sqlBuilder.append("  AND TO_NUMBER(TO_CHAR(TO_DATE(?, 'YYYYMMDD'), 'YYYYMMDD')) ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", date2);
		}

		sqlBuilder.append(" ) FI2 ");
		sqlBuilder.append(" WHERE ");
		sqlBuilder.append(" 	A.RECORD_STATUS = 'A' ");
		sqlBuilder.append(" 	AND C.RECORD_STATUS = 'A' ");
		sqlBuilder.append(" 	AND A2.RECORD_STATUS = 'A' ");

		if (StringUtils.isNotEmpty(date1)) {
			sqlBuilder.append(" AND A.DATE_OID BETWEEN TO_NUMBER(TO_CHAR(TO_DATE(?, 'YYYYMMDD'), 'YYYYMMDD')) ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", date1);
		}

		if (StringUtils.isNotEmpty(date2)) {
			sqlBuilder.append("  AND TO_NUMBER(TO_CHAR(TO_DATE(?, 'YYYYMMDD'), 'YYYYMMDD'))  ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", date2);
		}

		sqlBuilder.append(" 	AND A.DATE_OID = E.DATE_OID ");
		sqlBuilder.append(" 	AND A2.DATE_OID = E.DATE_OID ");
		sqlBuilder.append(" 	AND A.SOZLESMENO_SRV = E.SOZLESMENO_SRV ");
		sqlBuilder.append(" 	AND A2.SOZLESMENO_SRV = E.SOZLESMENO_SRV ");
		sqlBuilder.append(" 	AND E.RECORD_STATUS = 'A' ");
		sqlBuilder.append(" 	AND A.ISIN_MIC_OID = I.ISIN_MIC_OID ");
		sqlBuilder.append(" 	AND I.RECORD_STATUS = 'A' ");
		sqlBuilder.append(" 	AND A.DATE_OID = FI.DATE_OID ");
		sqlBuilder.append(" 	AND A.AL_SAT_BELGE_NO = FI.AL_SAT_BELGE_NO ");
		sqlBuilder.append(" 	AND A.INST_ID = FI.INST_ID ");
		sqlBuilder.append(" 	AND A2.DATE_OID = FI2.DATE_OID ");
		sqlBuilder.append(" 	AND A2.AL_SAT_BELGE_NO = FI2.AL_SAT_BELGE_NO ");
		sqlBuilder.append(" 	AND A2.INST_ID = FI2.INST_ID ");
		sqlBuilder.append(" 	AND I.ISIN_MIC_OID = C.ISIN_MIC_OID ");
		sqlBuilder.append(" 	AND C.BRANCH_OID = D.EC_BRANCH_OID ");
		sqlBuilder.append(" 	AND DC.TB_ORDER_SEQ = E.Sozlesmeno_Borsa ");
		sqlBuilder.append(" 	AND E.Tic_Borsa_Kodu = A.Tic_Borsa_Kodu ");
		sqlBuilder.append(" 	AND DC.TB_NAME = E.Tic_Borsa_Kodu ");
		sqlBuilder.append(" 	AND DC.Record_Status = 'A' ");

		if (StringUtils.isNotEmpty(ldUyeKodu)) {
			sqlBuilder.append(" AND I.IHR_MBR_ID  =? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", ldUyeKodu);
		}
		if (StringUtils.isNotEmpty(ldSubeKodu)) {
			sqlBuilder.append(" AND D.BRANCH_CODE  =? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", ldSubeKodu);
		}

		if (StringUtils.isNotEmpty(isinKodu1)) {
			sqlBuilder.append(" AND A.ISIN >=? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", isinKodu1);
		}
		if (StringUtils.isNotEmpty(isinKodu2)) {
			sqlBuilder.append(" AND A.ISIN <=? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", isinKodu2);
		}
		if (StringUtils.isNotEmpty(date1)) {
			sqlBuilder.append(" AND A.DATE_OID >= TO_NUMBER(TO_CHAR(TO_DATE(?, 'YYYYMMDD'), 'YYYYMMDD'))  ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", date1);
		}

		if (StringUtils.isNotEmpty(date2)) {
			sqlBuilder.append("  AND A.DATE_OID <= TO_NUMBER(TO_CHAR(TO_DATE(?, 'YYYYMMDD'), 'YYYYMMDD'))  ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", date2);
		}

		if (StringUtils.isNotEmpty(uyeKodu)) {
			sqlBuilder.append(" AND E.SATICI_UYE_KODU =? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", uyeKodu);
		}

		if (StringUtils.isNotEmpty(hesapNo)) {
			sqlBuilder.append("AND E.SATICI_MUSTERI_NO =? ");
			spOut.put(PARAM_KEY_PARAMS, index, "-1", hesapNo);
		}

		spOut.put("SQL_STR", sqlBuilder.toString());

		return spOut;
	}
	
}