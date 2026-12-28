
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

public class RP365 extends AbstractReport {

	int index = 0;

	public SP generateDWSQLString(CSBag bagIn) throws CSException, KSPException {

		int processType = bagIn.get("PROCESS_TYPE").toInteger();

		SP spOut = new SP();

		switch (processType) {
		case 1:
			spOut = temettuSelect(bagIn);
			break;
		case 2:
			spOut = bedelliSelect(bagIn);
			break;
		case 3:
			spOut = bedelsizSelect(bagIn);
			break;
		case 4:
			spOut = sermayeAzaltimSelect(bagIn);
			break;
		case 5:
			spOut = birlesmeSelect(bagIn);
			break;
		case 6:
			spOut = bolunmeSelect(bagIn);
			break;
		case 7:
			spOut = itfaVarantSelect(bagIn);
			break;
		case 8:
			spOut = itfaOsbSelect(bagIn);
			break;
		case 9:
			spOut = kuponOdemeSelect(bagIn);
			break;
		case 10:
			spOut = ortakliktanCikarmaNakitSelect(bagIn);
			break;
		case 11:
			spOut = ortakliktanCikarmaKiymetSelect(bagIn);
			break;
		default:
			spOut = getAllSelect(bagIn);
		}
		String preSql = "SELECT   TARIH, AD_SOYAD_UNVAN, TCKN_VKN, UYE_KODU, UYE_UNVANI, HESAP_NO, " +
				"ISIN, ISIN_ACIKLAMA, EKTANIM, SUM(KULLANILAN_BAKIYE) KULLANILAN_BAKIYE, ISLEM_TURU, SUM(ODENEN_NAKIT_TUTAR) ODENEN_NAKIT_TUTAR," +
				"PARA_BIRIMI, SUM(ODENEN_MIKTAR) ODENEN_MIKTAR, SUM(AZALTILAN_MIKTAR) AZALTILAN_MIKTAR, TARIHSIRALAMA, ORAN FROM ";

		String postSql = " WHERE ISLEM_TURU IN  ('Temettü BRÜT','Temettü BRÜT=NET','Temettü FARK','İtfa Varant','İtfa OSB','Kupon Ödeme','Ortaklıktan Çıkarma Nakit','Ortaklıktan Çıkarma Kıymet') OR NVL(ODENEN_MIKTAR,0) > 0 OR NVL(AZALTILAN_MIKTAR,0)> 0 "
				+
				"GROUP BY TARIH, AD_SOYAD_UNVAN, TCKN_VKN, UYE_KODU, UYE_UNVANI, HESAP_NO, " +
				"ISIN, ISIN_ACIKLAMA, EKTANIM, ISLEM_TURU, PARA_BIRIMI, TARIHSIRALAMA, ORAN ";

		spOut.put("SQL_STR", preSql + "(" + spOut.get("SQL_STR").toString() + " ) " + postSql
				+ " order by TARIHSIRALAMA asc, isin asc, ektanim asc, islem_turu asc, uye_kodu asc, hesap_no asc ");

		return spOut;
	}

	private SP ortakliktanCikarmaKiymetSelect(CSBag bagIn) throws CSException {
		StringBuilder strSql = new StringBuilder();
		SP spParam = new SP();

		strSql.append("    SELECT  ");
		strSql.append("         TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih,  ");
		strSql.append("         AI.FIRST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.LAST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.INV_TITLE AD_SOYAD_UNVAN,  ");
		strSql.append("         NVL (TO_CHAR(MERNIS), AI.TAX_NO) TCKN_VKN,  ");
		strSql.append("         M.MBR_ID UYE_KODU,  ");
		strSql.append("         M.MBR_TITLE UYE_UNVANI,  ");
		strSql.append("         A.MBR_ACC_NO HESAP_NO,  ");
		strSql.append("         IM.ISIN ISIN,  ");
		strSql.append("         IM.ISIN_DESC ISIN_ACIKLAMA,  ");
		strSql.append("         SAD.ADD_DEF_CODE EKTANIM,  ");
		strSql.append("         SUM (SRU.BAL_SUBJECT_TO_RU * NVL (ACC_PARTNER_PCT, 100) / 100 )  ");
		strSql.append("         KULLANILAN_BAKIYE,  ");
		strSql.append("         'Ortaklıktan Çıkarma Kıymet' ISLEM_TURU,  ");
		strSql.append("         NULL ODENEN_NAKIT_TUTAR,  ");
		strSql.append("         NULL PARA_BIRIMI,  ");
		strSql.append("         NULL ODENEN_MIKTAR,  ");
		strSql.append("         SUM (SRU.AMOUNT * NVL (ACC_PARTNER_PCT, 100) / 100) AZALTILAN_MIKTAR,  ");
		strSql.append("         SRU.DATE_OID TARIHSIRALAMA,  ");
		strSql.append("         to_char(SRI.SQU_OUT_DECREASE_RATIO)   ORAN");
		strSql.append("       FROM  ");
		strSql.append("         VERA.SEC_RU_INFOS SRI,  ");
		strSql.append("         VERA.SEC_RIGHT_USERS SRU,  ");
		strSql.append("         VERA.ACCOUNTS A,  ");
		strSql.append("         VERA.MEMBERS M,  ");
		strSql.append("         VERA.ISINS_MICS IM,  ");
		strSql.append("         VERA.SEC_ADDITIONAL_DEFS SAD,  ");
		strSql.append("         VERA.ACCOUNT_IDENTITIES AI  ");
		strSql.append("       WHERE  ");
		strSql.append("         SRI.RECORD_STATUS   = 'A'  ");
		strSql.append("       AND SRU.RECORD_STATUS = 'A'  ");
		strSql.append("       AND A.RECORD_STATUS   = 'A'  ");
		strSql.append("       AND M.RECORD_STATUS   = 'A'  ");
		strSql.append("       AND IM.RECORD_STATUS  = 'A'  ");
		strSql.append("       AND SAD.RECORD_STATUS = 'A'  ");
		strSql.append("       AND AI.RECORD_STATUS  = 'A'  ");
		strSql.append("       AND AI.ACC_OID        = A.ACC_OID  ");
		strSql.append("       AND SRI.RU_INFO_OID   = SRU.RU_INFO_OID  ");
		strSql.append("       AND SRU.ACC_OID       = A.ACC_OID  ");
		strSql.append("       AND M.MBR_OID         = A.MBR_OID  ");
		strSql.append("       AND IM.ISIN_MIC_OID   = SRI.ISIN_MIC_OID  ");
		strSql.append("       AND SAD.ADD_DEF_OID   = SRU.ADD_DEF_OID  ");
		strSql.append("       AND SRU.SUB_ACC_OID  <>'RHNA'  ");
		strSql.append("       AND SRU.OP_STAT       = 'OK'  ");
		strSql.append("       AND SRU.RU_TYPE       = '19'  ");
		strSql.append("       AND AI.REGISTRY_NO    = ?  ");
		strSql.append("       AND SRU.DATE_OID     >= ?  ");
		strSql.append("       AND SRU.DATE_OID     <= ?  ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toString());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	     AND M.MBR_ID= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	     AND A.MBR_ACC_NO = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	     AND IM.SEC_CLASS_CODE= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	     and IM.ISIN= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		strSql.append("       GROUP BY  ");
		strSql.append("         TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') ,  ");
		strSql.append("         SAD.ADD_DEF_CODE,  ");
		strSql.append("         M.MBR_ID,  ");
		strSql.append("         A.MBR_ACC_NO,  ");
		strSql.append("         M.MBR_TITLE,  ");
		strSql.append("         IM.ISIN,  ");
		strSql.append("         IM.ISIN_DESC,  ");
		strSql.append("         AI.REGISTRY_NO,  ");
		strSql.append("         AI.FIRST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.LAST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.INV_TITLE,  ");
		strSql.append("         NVL (TO_CHAR (MERNIS), AI.TAX_NO),  ");
		strSql.append("         SRU.DATE_OID,  ");
		strSql.append("         to_char(SRI.SQU_OUT_DECREASE_RATIO)  ");
		strSql.append("       UNION ALL  ");
		strSql.append("       SELECT  ");
		strSql.append("         TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih,  ");
		strSql.append("         AI.FIRST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.LAST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.INV_TITLE AD_SOYAD_UNVAN,  ");
		strSql.append("         NVL (TO_CHAR(MERNIS), AI.TAX_NO) TCKN_VKN,  ");
		strSql.append("         M.MBR_ID UYE_KODU,  ");
		strSql.append("         M.MBR_TITLE UYE_UNVANI,  ");
		strSql.append("         A.MBR_ACC_NO HESAP_NO,  ");
		strSql.append("         IM.ISIN ISIN,  ");
		strSql.append("         IM.ISIN_DESC ISIN_ACIKLAMA,  ");
		strSql.append("         SAD.ADD_DEF_CODE EKTANIM,  ");
		strSql.append("         SUM (SRU.BAL_SUBJECT_TO_RU * NVL (ACC_PARTNER_PCT, 100) / 100 )  ");
		strSql.append("         KULLANILAN_BAKIYE,  ");
		strSql.append("         'Ortaklıktan Çıkarma Kıymet' ISLEM_TURU,  ");
		strSql.append("         NULL ODENEN_NAKIT_TUTAR,  ");
		strSql.append("         NULL PARA_BIRIMI,  ");
		strSql.append("         NULL ODENEN_MIKTAR,  ");
		strSql.append("         SUM (SRU.AMOUNT * NVL (ACC_PARTNER_PCT, 100) / 100) AZALTILAN_MIKTAR,  ");
		strSql.append("         SRU.DATE_OID TARIHSIRALAMA,  ");
		strSql.append("         to_char(SRI.SQU_OUT_NET_RATIO)  ORAN");
		strSql.append("       FROM  ");
		strSql.append("         VERA.SEC_RU_INFOS SRI,  ");
		strSql.append("         VERA.SEC_RIGHT_USERS SRU,  ");
		strSql.append("         VERA.ACCOUNTS A,  ");
		strSql.append("         VERA.MEMBERS M,  ");
		strSql.append("         VERA.ISINS_MICS IM,  ");
		strSql.append("         VERA.SEC_ADDITIONAL_DEFS SAD,  ");
		strSql.append("         VERA.ACCOUNT_IDENTITIES AI,  ");
		strSql.append("         VERA.PL_LIST PL  ");
		strSql.append("       WHERE  ");
		strSql.append("         SRI.RECORD_STATUS    = 'A'  ");
		strSql.append("       AND SRU.RECORD_STATUS  = 'A'  ");
		strSql.append("       AND A.RECORD_STATUS    = 'A'  ");
		strSql.append("       AND M.RECORD_STATUS    = 'A'  ");
		strSql.append("       AND IM.RECORD_STATUS   = 'A'  ");
		strSql.append("       AND SAD.RECORD_STATUS  = 'A'  ");
		strSql.append("       AND AI.RECORD_STATUS   = 'A'  ");
		strSql.append("       AND AI.ACC_OID         = A.ACC_OID  ");
		strSql.append("       AND SRI.RU_INFO_OID    = SRU.RU_INFO_OID  ");
		strSql.append("       AND PL.SDR_ACC_OID     = A.ACC_OID  ");
		strSql.append("       AND M.MBR_OID          = A.MBR_OID  ");
		strSql.append("       AND IM.ISIN_MIC_OID    = SRI.ISIN_MIC_OID  ");
		strSql.append("       AND SAD.ADD_DEF_OID    = SRU.ADD_DEF_OID  ");
		strSql.append("       AND SRU.OP_STAT        = 'OK'  ");
		strSql.append("       AND SRU.RU_TYPE        = '19'  ");
		strSql.append("       AND PL.RCV_ACC_OID     = SRU.ACC_OID  ");
		strSql.append("       AND PL.RCV_SUB_ACC_OID = SRU.SUB_ACC_OID  ");
		strSql.append("       AND SRU.SUB_ACC_OID    ='RHNA'  ");
		strSql.append("       AND SRU.PL_LIST_OID    =PL.PL_LIST_OID  ");
		strSql.append("       AND AI.REGISTRY_NO     = ?  ");
		strSql.append("       AND SRU.DATE_OID      >= ?  ");
		strSql.append("       AND SRU.DATE_OID      <= ?  ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toString());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	     AND M.MBR_ID= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	     AND A.MBR_ACC_NO = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	     AND IM.SEC_CLASS_CODE= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	     and IM.ISIN= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		strSql.append("       GROUP BY  ");
		strSql.append("         TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') ,  ");
		strSql.append("         SAD.ADD_DEF_CODE,  ");
		strSql.append("         M.MBR_ID,  ");
		strSql.append("         A.MBR_ACC_NO,  ");
		strSql.append("         M.MBR_TITLE,  ");
		strSql.append("         IM.ISIN,  ");
		strSql.append("         IM.ISIN_DESC,  ");
		strSql.append("         AI.FIRST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.LAST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.INV_TITLE,  ");
		strSql.append("         NVL (TO_CHAR(MERNIS), AI.TAX_NO),  ");
		strSql.append("         SRU.DATE_OID,  ");
		strSql.append("         to_char(SRI.SQU_OUT_NET_RATIO)  ");

		spParam.put("SQL_STR", strSql.toString());

		return spParam;
	}

	private SP ortakliktanCikarmaNakitSelect(CSBag bagIn) throws CSException {
		StringBuilder strSql = new StringBuilder();
		SP spParam = new SP();

		strSql.append("   SELECT  ");
		strSql.append("         TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih,  ");
		strSql.append("         AI.FIRST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.LAST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.INV_TITLE AD_SOYAD_UNVAN,  ");
		strSql.append("         NVL (TO_CHAR(MERNIS), AI.TAX_NO) TCKN_VKN,  ");
		strSql.append("         M.MBR_ID UYE_KODU,  ");
		strSql.append("         M.MBR_TITLE UYE_UNVANI,  ");
		strSql.append("         A.MBR_ACC_NO HESAP_NO,  ");
		strSql.append("         IM.ISIN ISIN,  ");
		strSql.append("         IM.ISIN_DESC ISIN_ACIKLAMA,  ");
		strSql.append("         SAD.ADD_DEF_CODE EKTANIM,  ");
		strSql.append("         SUM (SRU.BAL_SUBJECT_TO_RU * NVL (ACC_PARTNER_PCT, 100) / 100 )  ");
		strSql.append("         KULLANILAN_BAKIYE,  ");
		strSql.append("         'Ortaklıktan Çıkarma Nakit' ISLEM_TURU,  ");
		strSql.append("         SUM (SRU.AMOUNT * NVL (ACC_PARTNER_PCT, 100) / 100) ODENEN_NAKIT_TUTAR,  ");
		strSql.append("         C.CURR_CODE PARA_BIRIMI,  ");
		strSql.append("         NULL ODENEN_MIKTAR,  ");
		strSql.append("         NULL AZALTILAN_MIKTAR,  ");
		strSql.append("         SRU.DATE_OID TARIHSIRALAMA,  ");
		strSql.append("         to_char(SRI.SQU_OUT_NET_RATIO)  ORAN");
		strSql.append("       FROM  ");
		strSql.append("         VERA.SEC_RU_INFOS SRI,  ");
		strSql.append("         VERA.SEC_RIGHT_USERS SRU,  ");
		strSql.append("         VERA.ACCOUNTS A,  ");
		strSql.append("         VERA.MEMBERS M,  ");
		strSql.append("         VERA.ISINS_MICS IM,  ");
		strSql.append("         VERA.SEC_ADDITIONAL_DEFS SAD,  ");
		strSql.append("         VERA.ACCOUNT_IDENTITIES AI,  ");
		strSql.append("         VERA.CURRENCIES C  ");
		strSql.append("       WHERE  ");
		strSql.append("         C.RECORD_STATUS     ='A'  ");
		strSql.append("       AND C.CURRENCIES_OID  =SRI.CURR_CODE_OID  ");
		strSql.append("       AND SRI.RECORD_STATUS = 'A'  ");
		strSql.append("       AND SRU.RECORD_STATUS = 'A'  ");
		strSql.append("       AND A.RECORD_STATUS   = 'A'  ");
		strSql.append("       AND M.RECORD_STATUS   = 'A'  ");
		strSql.append("       AND IM.RECORD_STATUS  = 'A'  ");
		strSql.append("       AND SAD.RECORD_STATUS = 'A'  ");
		strSql.append("       AND AI.RECORD_STATUS  = 'A'  ");
		strSql.append("       AND AI.ACC_OID        = A.ACC_OID  ");
		strSql.append("       AND SRI.RU_INFO_OID   = SRU.RU_INFO_OID  ");
		strSql.append("       AND SRU.ACC_OID       = A.ACC_OID  ");
		strSql.append("       AND M.MBR_OID         = A.MBR_OID  ");
		strSql.append("       AND IM.ISIN_MIC_OID   = SRI.ISIN_MIC_OID  ");
		strSql.append("       AND SAD.ADD_DEF_OID   = SRU.ADD_DEF_OID  ");
		strSql.append("       AND SRU.SUB_ACC_OID  <>'RHNA'  ");
		strSql.append("       AND SRU.OP_STAT       = 'OK'  ");
		strSql.append("       AND SRU.RU_TYPE      IN ('18')  ");
		strSql.append("       AND AI.REGISTRY_NO    = ?  ");
		strSql.append("       AND SRU.DATE_OID     >= ?  ");
		strSql.append("       AND SRU.DATE_OID     <= ?  ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toString());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	     AND M.MBR_ID= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	     AND A.MBR_ACC_NO = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	     AND IM.SEC_CLASS_CODE= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	     and IM.ISIN= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		strSql.append("       GROUP BY  ");
		strSql.append("         TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') ,  ");
		strSql.append("         SAD.ADD_DEF_CODE,  ");
		strSql.append("         M.MBR_ID,  ");
		strSql.append("         A.MBR_ACC_NO,  ");
		strSql.append("         M.MBR_TITLE,  ");
		strSql.append("         IM.ISIN,  ");
		strSql.append("         IM.ISIN_DESC,  ");
		strSql.append("         C.CURR_CODE,  ");
		strSql.append("         AI.FIRST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.LAST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.INV_TITLE,  ");
		strSql.append("         NVL (TO_CHAR(MERNIS), AI.TAX_NO),  ");
		strSql.append("         SRU.DATE_OID,");
		strSql.append("			to_char(SRI.SQU_OUT_NET_RATIO)  ");
		strSql.append("       UNION ALL  ");
		strSql.append("       SELECT  ");
		strSql.append("         TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih,  ");
		strSql.append("         AI.FIRST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.LAST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.INV_TITLE AD_SOYAD_UNVAN,  ");
		strSql.append("         NVL (TO_CHAR(MERNIS), AI.TAX_NO) TCKN_VKN,  ");
		strSql.append("         M.MBR_ID UYE_KODU,  ");
		strSql.append("         M.MBR_TITLE UYE_UNVANI,  ");
		strSql.append("         A.MBR_ACC_NO HESAP_NO,  ");
		strSql.append("         IM.ISIN ISIN,  ");
		strSql.append("         IM.ISIN_DESC ISIN_ACIKLAMA,  ");
		strSql.append("         SAD.ADD_DEF_CODE EKTANIM,  ");
		strSql.append("         SUM (SRU.BAL_SUBJECT_TO_RU * NVL (ACC_PARTNER_PCT, 100) / 100 )  ");
		strSql.append("         KULLANILAN_BAKIYE,  ");
		strSql.append("         'Ortaklıktan Çıkarma Nakit' ISLEM_TURU,  ");
		strSql.append("         SUM (SRU.AMOUNT * NVL (ACC_PARTNER_PCT, 100) / 100) ODENEN_NAKIT_TUTAR,  ");
		strSql.append("         C.CURR_CODE PARA_BIRIMI,  ");
		strSql.append("         NULL ODENEN_MIKTAR,  ");
		strSql.append("         NULL AZALTILAN_MIKTAR,  ");
		strSql.append("         SRU.DATE_OID TARIHSIRALAMA,  ");
		strSql.append("         to_char(SRI.SQU_OUT_NET_RATIO)  ORAN");
		strSql.append("       FROM  ");
		strSql.append("         VERA.SEC_RU_INFOS SRI,  ");
		strSql.append("         VERA.SEC_RIGHT_USERS SRU,  ");
		strSql.append("         VERA.ACCOUNTS A,  ");
		strSql.append("         VERA.MEMBERS M,  ");
		strSql.append("         VERA.ISINS_MICS IM,  ");
		strSql.append("         VERA.SEC_ADDITIONAL_DEFS SAD,  ");
		strSql.append("         VERA.ACCOUNT_IDENTITIES AI,  ");
		strSql.append("         VERA.CURRENCIES C,  ");
		strSql.append("         VERA.PL_LIST PL  ");
		strSql.append("       WHERE  ");
		strSql.append("         C.RECORD_STATUS      ='A'  ");
		strSql.append("       AND C.CURRENCIES_OID   =SRI.CURR_CODE_OID  ");
		strSql.append("       AND SRI.RECORD_STATUS  = 'A'  ");
		strSql.append("       AND SRU.RECORD_STATUS  = 'A'  ");
		strSql.append("       AND A.RECORD_STATUS    = 'A'  ");
		strSql.append("       AND M.RECORD_STATUS    = 'A'  ");
		strSql.append("       AND IM.RECORD_STATUS   = 'A'  ");
		strSql.append("       AND SAD.RECORD_STATUS  = 'A'  ");
		strSql.append("       AND AI.RECORD_STATUS   = 'A'  ");
		strSql.append("       AND AI.ACC_OID         = A.ACC_OID  ");
		strSql.append("       AND SRI.RU_INFO_OID    = SRU.RU_INFO_OID  ");
		strSql.append("       AND PL.SDR_ACC_OID     = A.ACC_OID  ");
		strSql.append("       AND M.MBR_OID          = A.MBR_OID  ");
		strSql.append("       AND IM.ISIN_MIC_OID    = SRI.ISIN_MIC_OID  ");
		strSql.append("       AND SAD.ADD_DEF_OID    = SRU.ADD_DEF_OID  ");
		strSql.append("       AND SRU.OP_STAT        = 'OK'  ");
		strSql.append("       AND SRU.RU_TYPE       IN ('18')  ");
		strSql.append("       AND PL.RCV_ACC_OID     = SRU.ACC_OID  ");
		strSql.append("       AND PL.RCV_SUB_ACC_OID = SRU.SUB_ACC_OID  ");
		strSql.append("       AND SRU.SUB_ACC_OID    ='RHNA'  ");
		strSql.append("       AND SRU.PL_LIST_OID    =PL.PL_LIST_OID  ");
		strSql.append("       AND AI.REGISTRY_NO     = ?  ");
		strSql.append("       AND SRU.DATE_OID      >= ?  ");
		strSql.append("       AND SRU.DATE_OID      <= ?  ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toString());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	     AND M.MBR_ID= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	     AND A.MBR_ACC_NO = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	     AND IM.SEC_CLASS_CODE= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	     and IM.ISIN= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		strSql.append("       GROUP BY  ");
		strSql.append("         TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') ,  ");
		strSql.append("         SAD.ADD_DEF_CODE,  ");
		strSql.append("         M.MBR_ID,  ");
		strSql.append("         A.MBR_ACC_NO,  ");
		strSql.append("         M.MBR_TITLE,  ");
		strSql.append("         IM.ISIN,  ");
		strSql.append("         IM.ISIN_DESC,  ");
		strSql.append("         C.CURR_CODE,  ");
		strSql.append("         AI.FIRST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.LAST_NAME  ");
		strSql.append("         || ' '  ");
		strSql.append("         || AI.INV_TITLE,  ");
		strSql.append("         NVL (TO_CHAR(MERNIS), AI.TAX_NO),  ");
		strSql.append("         SRU.DATE_OID,  ");
		strSql.append("         to_char(SRI.SQU_OUT_NET_RATIO)   ");

		spParam.put("SQL_STR", strSql.toString());

		return spParam;
	}

	private SP getAllSelect(CSBag bagIn) throws CSException, KSPException {

		StringBuilder strSql = new StringBuilder();
		SP spOutAllSp = new SP();

		SP spOut1 = temettuSelect(bagIn);
		SP spOut2 = bedelliSelect(bagIn);
		SP spOut3 = bedelsizSelect(bagIn);
		SP spOut4 = sermayeAzaltimSelect(bagIn);
		SP spOut5 = birlesmeSelect(bagIn);
		SP spOut6 = bolunmeSelect(bagIn);
		SP spOut7 = itfaVarantSelect(bagIn);
		SP spOut8 = itfaOsbSelect(bagIn);
		SP spOut9 = kuponOdemeSelect(bagIn);
		SP spOut10 = ortakliktanCikarmaNakitSelect(bagIn);
		SP spOut11 = ortakliktanCikarmaKiymetSelect(bagIn);

		spOutAllSp.putAll(spOut1).putAll(spOut2).putAll(spOut3).putAll(spOut4).putAll(spOut5).putAll(spOut6).putAll(spOut7).putAll(spOut8)
				.putAll(spOut9).putAll(spOut10).putAll(spOut11);

		strSql.append(spOut1.getAsString("SQL_STR")).append(" UNION ALL ").append(spOut2.getAsString("SQL_STR")).append(" UNION ALL ")
				.append(spOut3.getAsString("SQL_STR")).append(" UNION ALL ").append(spOut4.getAsString("SQL_STR")).append(" UNION ALL ")
				.append(spOut5.getAsString("SQL_STR")).append(" UNION ALL ").append(spOut6.getAsString("SQL_STR")).append(" UNION ALL ")
				.append(spOut7.getAsString("SQL_STR")).append(" UNION ALL ").append(spOut8.getAsString("SQL_STR")).append(" UNION ALL ")
				.append(spOut9.getAsString("SQL_STR")).append(" UNION ALL ").append(spOut10.getAsString("SQL_STR")).append(" UNION ALL ")
				.append(spOut11.getAsString("SQL_STR"));

		spOutAllSp.put("SQL_STR", strSql.toString());

		return spOutAllSp;
	}

	private SP temettuSelect(CSBag bagIn) throws CSException {

		StringBuilder strSql = new StringBuilder();
		SP spParam = new SP();
		strSql.append("	SELECT  TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih,	");
		strSql.append("	AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' ' || AI.INV_TITLE AD_SOYAD_UNVAN,	");
		strSql.append("	NVL (to_char(MERNIS), AI.TAX_NO) TCKN_VKN,	");
		strSql.append("	M.MBR_ID UYE_KODU, M.MBR_TITLE UYE_UNVANI, A.MBR_ACC_NO HESAP_NO,	");
		strSql.append("	IM.ISIN ISIN, IM.ISIN_DESC ISIN_ACIKLAMA,  SAD.ADD_DEF_CODE EKTANIM,	");
		strSql.append("	SUM (SRU.BAL_SUBJECT_TO_RU * NVL (ACC_PARTNER_PCT, 100) / 100	) KULLANILAN_BAKIYE,	");
		strSql.append("	DECODE(SRU.RU_TYPE,'15','Temettü BRÜT','16','Temettü BRÜT=NET','17','Temettü FARK') ISLEM_TURU,	");
		strSql.append("	SUM (SRU.AMOUNT * NVL (ACC_PARTNER_PCT, 100) / 100) ODENEN_NAKIT_TUTAR, C.CURR_CODE PARA_BIRIMI,	");
		strSql.append("	NULL ODENEN_MIKTAR, NULL AZALTILAN_MIKTAR, SRU.DATE_OID TARIHSIRALAMA,	");
		strSql.append(" SRI.DIV_DIVIDENT_RATIO||' / '|| SRI.DIV_DIVIDENT_BRUT_RATIO ORAN ");
		strSql.append("	    FROM VERA.SEC_RU_INFOS SRI,	     ");
		strSql.append("	         VERA.SEC_RIGHT_USERS SRU,	     ");
		strSql.append("	         VERA.ACCOUNTS A,	     ");
		strSql.append("	         VERA.MEMBERS M,	     ");
		strSql.append("	         VERA.ISINS_MICS IM,	     ");
		strSql.append("	         VERA.SEC_ADDITIONAL_DEFS SAD,	     ");
		strSql.append("	         VERA.ACCOUNT_IDENTITIES AI,	     ");
		strSql.append("	         VERA.CURRENCIES C	     ");
		strSql.append("	   WHERE C.RECORD_STATUS='A'	     ");
		strSql.append("	     AND C.CURRENCIES_OID=SRI.CURR_CODE_OID	     ");
		strSql.append("	     AND SRI.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SRU.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND A.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND M.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND IM.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SAD.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND AI.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND AI.ACC_OID = A.ACC_OID	     ");
		strSql.append("	     AND SRI.RU_INFO_OID = SRU.RU_INFO_OID	     ");
		strSql.append("	     AND SRU.ACC_OID = A.ACC_OID	     ");
		strSql.append("	     AND M.MBR_OID = A.MBR_OID	     ");
		strSql.append("	     AND IM.ISIN_MIC_OID = SRI.ISIN_MIC_OID	     ");
		strSql.append("	     AND SAD.ADD_DEF_OID = SRU.ADD_DEF_OID	     ");
		strSql.append("	     AND SRU.SUB_ACC_OID <>'RHNA' 	     ");
		strSql.append("	     AND SRU.OP_STAT = 'OK'	     ");
		strSql.append("	     AND SRU.RU_TYPE IN ('15', '16', '17')	     ");
		strSql.append("	     AND AI.REGISTRY_NO = ? ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	     AND M.MBR_ID= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	     AND A.MBR_ACC_NO = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	     AND IM.SEC_CLASS_CODE= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	     and IM.ISIN= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		strSql.append("	     AND SRU.DATE_OID >= ? ");
		strSql.append("	     AND SRU.DATE_OID <= ? ");
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());

		strSql.append("	GROUP BY TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') ,");
		strSql.append("	         SAD.ADD_DEF_CODE,	");
		strSql.append("	         M.MBR_ID,	");
		strSql.append("	         A.MBR_ACC_NO,	");
		strSql.append("	         M.MBR_TITLE,	");
		strSql.append("	         IM.ISIN,	");
		strSql.append("	         IM.ISIN_DESC,	");
		strSql.append("	         C.CURR_CODE,	");
		strSql.append("	         AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' ' || AI.INV_TITLE,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO),	");
		strSql.append("	         SRU.DATE_OID,	");
		strSql.append(" SRI.DIV_DIVIDENT_RATIO||' / '|| SRI.DIV_DIVIDENT_BRUT_RATIO, ");
		strSql.append(" SRU.RU_TYPE ");
		strSql.append("	         UNION ALL	     ");
		strSql.append("	SELECT  TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih,	");
		strSql.append("	AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' ' || AI.INV_TITLE AD_SOYAD_UNVAN,	");
		strSql.append("	NVL (to_char(MERNIS), AI.TAX_NO) TCKN_VKN,	");
		strSql.append("	M.MBR_ID UYE_KODU, M.MBR_TITLE UYE_UNVANI, A.MBR_ACC_NO HESAP_NO,	");
		strSql.append("	IM.ISIN ISIN, IM.ISIN_DESC ISIN_ACIKLAMA, SAD.ADD_DEF_CODE EKTANIM,	");
		strSql.append("	SUM (SRU.BAL_SUBJECT_TO_RU * NVL (ACC_PARTNER_PCT, 100) / 100	) KULLANILAN_BAKIYE,	");
		strSql.append("	DECODE(SRU.RU_TYPE,'15','Temettü BRÜT ','16','Temettü BRÜT=NET','17','Temettü FARK') ISLEM_TURU,	");
		strSql.append("	SUM (SRU.AMOUNT * NVL (ACC_PARTNER_PCT, 100) / 100) ODENEN_NAKIT_TUTAR, C.CURR_CODE PARA_BIRIMI,	");
		strSql.append("	NULL ODENEN_MIKTAR, NULL AZALTILAN_MIKTAR, SRU.DATE_OID TARIHSIRALAMA,	");
		strSql.append(" SRI.DIV_DIVIDENT_RATIO||' / '|| SRI.DIV_DIVIDENT_BRUT_RATIO ORAN ");
		strSql.append("	    FROM VERA.SEC_RU_INFOS SRI,	     ");
		strSql.append("	         VERA.SEC_RIGHT_USERS SRU,	     ");
		strSql.append("	         VERA.ACCOUNTS A,	     ");
		strSql.append("	         VERA.MEMBERS M,	     ");
		strSql.append("	         VERA.ISINS_MICS IM,	     ");
		strSql.append("	         VERA.SEC_ADDITIONAL_DEFS SAD,	     ");
		strSql.append("	         VERA.ACCOUNT_IDENTITIES AI,	     ");
		strSql.append("	         VERA.CURRENCIES C,	     ");
		strSql.append("	         VERA.PL_LIST PL     ");
		strSql.append("	   WHERE C.RECORD_STATUS='A'	     ");
		strSql.append("	     AND C.CURRENCIES_OID=SRI.CURR_CODE_OID	     ");
		strSql.append("	     AND SRI.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SRU.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND A.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND M.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND IM.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SAD.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND AI.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND AI.ACC_OID = A.ACC_OID	     ");
		strSql.append("	     AND SRI.RU_INFO_OID = SRU.RU_INFO_OID	     ");
		strSql.append("	     AND PL.SDR_ACC_OID = A.ACC_OID	     ");
		strSql.append("	     AND M.MBR_OID = A.MBR_OID	     ");
		strSql.append("	     AND IM.ISIN_MIC_OID = SRI.ISIN_MIC_OID	     ");
		strSql.append("	     AND SAD.ADD_DEF_OID = SRU.ADD_DEF_OID	     ");
		strSql.append("	     AND SRU.OP_STAT = 'OK'	     ");
		strSql.append("	     AND SRU.RU_TYPE IN ('15', '16', '17')	     ");
		strSql.append("	     AND PL.RCV_ACC_OID = SRU.ACC_OID	     ");
		strSql.append("	     AND PL.RCV_SUB_ACC_OID = SRU.SUB_ACC_OID	     ");
		strSql.append("	     AND SRU.SUB_ACC_OID='RHNA'	     ");
		strSql.append("	     AND SRU.PL_LIST_OID=PL.PL_LIST_OID	     ");
		strSql.append("	     AND AI.REGISTRY_NO = ? ");
		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	     AND M.MBR_ID= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	     AND A.MBR_ACC_NO = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	     AND IM.SEC_CLASS_CODE= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	     and IM.ISIN= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		strSql.append("	     AND SRU.DATE_OID >= ? ");
		strSql.append("	     AND SRU.DATE_OID <= ? ");
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());

		strSql.append("	GROUP BY TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') ,");
		strSql.append("	         SAD.ADD_DEF_CODE,	");
		strSql.append("	         M.MBR_ID,	");
		strSql.append("	         A.MBR_ACC_NO,	");
		strSql.append("	         M.MBR_TITLE,	");
		strSql.append("	         IM.ISIN,	");
		strSql.append("	         IM.ISIN_DESC,	");
		strSql.append("	         C.CURR_CODE,	");
		strSql.append("	         AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' ' || AI.INV_TITLE,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO),	");
		strSql.append("	         SRU.DATE_OID,	");
		strSql.append(" SRI.DIV_DIVIDENT_RATIO||' / '|| SRI.DIV_DIVIDENT_BRUT_RATIO, ");
		strSql.append(" SRU.RU_TYPE ");

		spParam.put("SQL_STR", strSql.toString());

		return spParam;
	}

	private SP kuponOdemeSelect(CSBag bagIn) throws CSException, KSPException {

		StringBuilder strSql = new StringBuilder();
		SP spParam = new SP();

		strSql.append(
				"	SELECT TO_CHAR (TO_DATE (doba.date_oid, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih, i.inv_title || i.first_name || ' ' || i.last_name ad_soyad_unvan,	");
		strSql.append(
				"	       NVL (to_char(i.mernis), i.tax_no) tckn_vkn, m.mbr_id uye_kodu, m.mbr_title uye_unvani, ai.mbr_acc_no hesap_no, im.isin isin, IM.ISIN_DESC ISIN_ACIKLAMA,	");
		strSql.append("	       sad.add_def_code ektanim, (ai.acc_partner_pct * doba.isin_nominal_amt_acc_owner ) / 100 kullanilan_bakiye,	");
		strSql.append("	       'Kupon Ödeme' islem_turu, (ai.acc_partner_pct * doba.odeme_tutari_acc_owner ) / 100 odenen_nakit_tutar,	");
		strSql.append("	       cr.curr_code para_birimi, NULL odenen_miktar, NULL azaltilan_miktar, doba.date_oid TARIHSIRALAMA,	");
		strSql.append("        TO_CHAR(100*DOBA.ODEME_TUTARI_ACC/DOBA.ISIN_NOMINAL_AMT_ACC)  ORAN");
		strSql.append("	  FROM vera.dibs_odeme_bilgileri_acc doba,	");
		strSql.append("	       vera.investors i,	");
		strSql.append("	       vera.dibs_odeme_yapilacak_kiymet doyk,	");
		strSql.append("	       vera.account_identities ai,	");
		strSql.append("	       vera.members m,	");
		strSql.append("	       vera.isins_mics im,	");
		strSql.append("	       vera.sec_additional_defs sad,	");
		strSql.append("	       vera.currencies cr	");
		strSql.append("	 WHERE doba.odeme_yap_kiymet_oid = doyk.doy_oid	");
		strSql.append("	   AND doyk.record_status = 'A'	");
		strSql.append("	   AND doyk.islem_turu IN ('K')	");
		strSql.append("	   AND ai.inv_oid = i.inv_oid	");
		strSql.append("	   AND doba.record_status = 'A'	");
		strSql.append("	   AND i.record_status = 'A'	");
		strSql.append("	   AND ai.acc_oid = doba.acc_oid	");
		strSql.append("	   AND ai.record_status = 'A'	");
		strSql.append("	   AND ai.mbr_oid = m.mbr_oid	");
		strSql.append("	   AND m.record_status = 'A'	");
		strSql.append("	   AND im.isin_mic_oid = doba.isin_mic_oid	");
		strSql.append("	   AND im.record_status = 'A'	");
		strSql.append("	   AND sad.add_def_oid = doba.add_def_oid	");
		strSql.append("	   AND sad.record_status = 'A'	");
		strSql.append("	   AND im.sec_class_code IN ('OST')	");
		strSql.append("	   AND cr.record_status = 'A'	");
		strSql.append("	   AND im.curr_oid = cr.currencies_oid	");
		strSql.append("	   AND doba.odeme_tutari_acc_owner IS NOT NULL	");
		strSql.append("	   AND doba.corrbank_acc_trans_oid IS NOT NULL	");
		strSql.append("	   AND doba.balance_oid IS NULL	");
		strSql.append("	   AND doba.DATE_OID >= ? ");
		strSql.append("	   AND doba.DATE_OID <= ? ");
		strSql.append("	   AND i.registry_no = ? ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	   AND m.mbr_id = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	   AND ai.mbr_acc_no = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	   AND im.SEC_CLASS_CODE = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	   AND im.isin = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		spParam.put("SQL_STR", strSql.toString());

		return spParam;
	}

	private SP itfaOsbSelect(CSBag bagIn) throws CSException, KSPException {

		StringBuilder strSql = new StringBuilder();
		SP spParam = new SP();

		strSql.append(
				"	SELECT TO_CHAR (TO_DATE (doba.date_oid, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih, i.inv_title || i.first_name || ' ' || i.last_name ad_soyad_unvan,	");
		strSql.append("	       NVL (to_char(i.mernis), i.tax_no) tckn_vkn, m.mbr_id uye_kodu,	");
		strSql.append("	       m.mbr_title uye_unvani, ai.mbr_acc_no hesap_no, im.isin isin, IM.ISIN_DESC ISIN_ACIKLAMA,	");
		strSql.append("	       sad.add_def_code ektanim, 	");
		strSql.append("	           (ai.acc_partner_pct*doba.isin_nominal_amt_acc_owner)/100 kullanilan_bakiye,	");
		strSql.append("	       'İtfa OSB' islem_turu, 	");
		strSql.append("	           (ai.acc_partner_pct*doba.odeme_tutari_acc_owner)/100 odenen_nakit_tutar,	");
		strSql.append("	       cr.curr_code para_birimi, NULL odenen_miktar, NULL azaltilan_miktar, doba.date_oid TARIHSIRALAMA,	");
		strSql.append("        TO_CHAR(d.FAIZ_ORANI) ORAN");
		strSql.append("	  FROM vera.dibs_odeme_bilgileri_acc doba,	");
		strSql.append("	       vera.investors i,	");
		strSql.append("	       vera.dibs_odeme_yapilacak_kiymet doyk,	");
		strSql.append("	       vera.account_identities ai,	");
		strSql.append("	       vera.members m,	");
		strSql.append("	       vera.isins_mics im,	");
		strSql.append("	       vera.sec_additional_defs sad,	");
		strSql.append("	       vera.currencies cr,	");
		strSql.append("        (SELECT ISIN_MIC_OID,MAX(FAIZ_ORANI) FAIZ_ORANI FROM VERA.DIBS_DESC WHERE RECORD_STATUS='A' GROUP BY ISIN_MIC_OID) D");
		strSql.append("	 WHERE doba.odeme_yap_kiymet_oid = doyk.doy_oid	");
		strSql.append("	   AND doyk.record_status = 'A'	");
		strSql.append("	   AND doyk.islem_turu IN ('I', 'E')	");
		strSql.append("	   AND ai.inv_oid = i.inv_oid	");
		strSql.append("	   AND doba.record_status = 'A'	");
		strSql.append("	   AND i.record_status = 'A'	");
		strSql.append("	   AND ai.acc_oid = doba.acc_oid	");
		strSql.append("	   AND ai.record_status = 'A'	");
		strSql.append("	   AND ai.mbr_oid = m.mbr_oid	");
		strSql.append("	   AND m.record_status = 'A'	");
		strSql.append("	   AND im.isin_mic_oid = doba.isin_mic_oid	");
		strSql.append("	   AND im.record_status = 'A'	");
		strSql.append("	   AND sad.add_def_oid = doba.add_def_oid	");
		strSql.append("	   AND sad.record_status = 'A'	");
		strSql.append("	   AND im.sec_class_code IN ('OST')	");
		strSql.append("	   AND cr.record_status = 'A'	");
		strSql.append("	   AND im.curr_oid = cr.currencies_oid	");
		strSql.append("	   AND doba.odeme_tutari_acc_owner IS NOT NULL	");
		strSql.append("	   AND doba.corrbank_acc_trans_oid IS NOT NULL	");
		strSql.append("	   AND doba.balance_oid IS NULL	");
		strSql.append("    And IM.ISIN_MIC_OID=D.ISIN_MIC_OID");
		strSql.append("	   AND doba.DATE_OID >= ? ");
		strSql.append("	   AND doba.DATE_OID <= ? ");
		strSql.append("	   AND i.registry_no = ? ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	   AND m.mbr_id = ? 	");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	   AND ai.mbr_acc_no = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	   AND im.SEC_CLASS_CODE = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	   AND im.isin = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		spParam.put("SQL_STR", strSql.toString());

		return spParam;
	}

	private SP itfaVarantSelect(CSBag bagIn) throws CSException, KSPException {

		StringBuilder strSql = new StringBuilder();
		SP spParam = new SP();

		strSql.append(
				"	SELECT TO_CHAR (TO_DATE (doba.date_oid, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih, i.inv_title || i.first_name || ' ' || i.last_name ad_soyad_unvan,	");
		strSql.append("	       NVL (to_char(i.mernis), i.tax_no) tckn_vkn, m.mbr_id uye_kodu,	");
		strSql.append("	       m.mbr_title uye_unvani, ai.mbr_acc_no hesap_no, im.isin isin, IM.ISIN_DESC ISIN_ACIKLAMA,	");
		strSql.append("	       sad.add_def_code ektanim, 	");
		strSql.append("	           (ai.acc_partner_pct*doba.isin_nominal_amt_acc_owner)/100 kullanilan_bakiye,	");
		strSql.append("	       'İtfa Varant' islem_turu, 	");
		strSql.append("	           (ai.acc_partner_pct*doba.odeme_tutari_acc_owner)/100 odenen_nakit_tutar,	");
		strSql.append("	       cr.curr_code para_birimi, NULL odenen_miktar, NULL azaltilan_miktar, doba.date_oid TARIHSIRALAMA,	");
		strSql.append(" TO_CHAR(V.YATARC_KIYM_DEG_ORANI) ORAN");
		strSql.append("	  FROM vera.dibs_odeme_bilgileri_acc doba,	");
		strSql.append("	       vera.investors i,	");
		strSql.append("	       vera.dibs_odeme_yapilacak_kiymet doyk,	");
		strSql.append("	       vera.account_identities ai,	");
		strSql.append("	       vera.members m,	");
		strSql.append("	       vera.isins_mics im,	");
		strSql.append("	       vera.sec_additional_defs sad,	");
		strSql.append("	       vera.currencies cr,	");
		strSql.append("        (SELECT ISIN_MIC_OID,MAX(YATARC_KIYM_DEG_ORANI) YATARC_KIYM_DEG_ORANI FROM VERA.VARANT WHERE RECORD_STATUS='A' GROUP BY ISIN_MIC_OID) V ");
		strSql.append("	 WHERE doba.odeme_yap_kiymet_oid = doyk.doy_oid	");
		strSql.append("	   AND doyk.record_status = 'A'	");
		strSql.append("	   AND doyk.islem_turu IN ('I')	");
		strSql.append("	   AND ai.inv_oid = i.inv_oid	");
		strSql.append("	   AND doba.record_status = 'A'	");
		strSql.append("	   AND i.record_status = 'A'	");
		strSql.append("	   AND ai.acc_oid = doba.acc_oid	");
		strSql.append("	   AND ai.record_status = 'A'	");
		strSql.append("	   AND ai.mbr_oid = m.mbr_oid	");
		strSql.append("	   AND m.record_status = 'A'	");
		strSql.append("	   AND im.isin_mic_oid = doba.isin_mic_oid	");
		strSql.append("	   AND im.record_status = 'A'	");
		strSql.append("	   AND sad.add_def_oid = doba.add_def_oid	");
		strSql.append("	   AND sad.record_status = 'A'	");
		strSql.append("	   AND im.sec_class_code IN ('VR')	");
		strSql.append("	   AND cr.record_status = 'A'	");
		strSql.append("	   AND im.curr_oid = cr.currencies_oid	");
		strSql.append("	   AND doba.odeme_tutari_acc_owner IS NOT NULL	");
		strSql.append("	   AND doba.corrbank_acc_trans_oid IS NOT NULL	");
		strSql.append("	   AND doba.balance_oid IS NULL	");
		strSql.append("    AND IM.ISIN_MIC_OID=V.ISIN_MIC_OID ");
		strSql.append("	   AND doba.DATE_OID >= ? ");
		strSql.append("	   AND doba.DATE_OID <= ? ");
		strSql.append("	   AND i.registry_no = ? ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	   AND m.mbr_id = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	   AND ai.mbr_acc_no = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	   AND im.SEC_CLASS_CODE = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	   AND im.isin = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		spParam.put("SQL_STR", strSql.toString());

		return spParam;
	}

	private SP bolunmeSelect(CSBag bagIn) throws CSException, KSPException {

		StringBuilder strSql = new StringBuilder();
		SP spParam = new SP();

		strSql.append(
				"	SELECT TO_CHAR (TO_DATE (cm.date_oid, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih, i.inv_title || i.first_name || ' ' || i.last_name ad_soyad_unvan,	");
		strSql.append("	       NVL (to_char(i.mernis), i.tax_no) tckn_vkn, m.mbr_id uye_kodu,	");
		strSql.append("	       m.mbr_title uye_unvani, ai.mbr_acc_no hesap_no,	");
		strSql.append(
				"	       DECODE (yon, 'G', nim.isin, 'C', oim.isin) isin, DECODE (yon, 'G', nim.isin_desc, 'C', oim.isin_desc) ISIN_ACIKLAMA,	");
		strSql.append("	       sad.add_def_code ektanim, NULL kullanilan_bakiye,	");
		strSql.append("	       DECODE (yon, 'G', 'Bölünme - Giren', 'C', 'Bölünme - Çıkan') islem_turu,	");
		strSql.append("	       NULL odenen_nakit_tutar, NULL para_birimi,	");
		strSql.append("	       DECODE (yon, 'G', (ai.acc_partner_pct*cm.new_balance_acc_owner)/100) odenen_miktar,	");
		strSql.append("	       DECODE (yon, 'C', (ai.acc_partner_pct*cm.balance_acc_owner)/100) azaltilan_miktar, cm.date_oid TARIHSIRALAMA,	");
		strSql.append(" TO_CHAR(NEW_BALANCE_ACC/BALANCE_ACC) ORAN");
		strSql.append("	  FROM vera.cm_balances_acc cm,	");
		strSql.append("	       vera.investors i,	");
		strSql.append("	       vera.account_identities ai,	");
		strSql.append("	       vera.members m,	");
		strSql.append("	       vera.isins_mics nim,	");
		strSql.append("	       vera.isins_mics oim,	");
		strSql.append("	       vera.sec_additional_defs sad,	");
		strSql.append("	       (SELECT 'G' yon FROM DUAL UNION SELECT 'C' yon FROM DUAL) d	");
		strSql.append("	 WHERE ai.inv_oid = i.inv_oid	");
		strSql.append("	   AND nvl(cm.record_status, 'A') = 'A'	");
		strSql.append("	   AND cm.op_type = 'D'	");
		strSql.append("	   AND i.record_status = 'A'	");
		strSql.append("	   AND cm.acc_oid = ai.acc_oid	");
		strSql.append("	   AND ai.record_status = 'A'	");
		strSql.append("	   AND ai.mbr_oid = m.mbr_oid	");
		strSql.append("	   AND m.record_status = 'A'	");
		strSql.append("	   AND cm.new_isin_mic_oid = nim.isin_mic_oid	");
		strSql.append("	   AND nim.record_status = 'A'	");
		strSql.append("	   AND cm.old_isin_mic_oid = oim.isin_mic_oid	");
		strSql.append("	   AND oim.record_status = 'A'	");
		strSql.append("	   AND cm.add_def_oid = sad.add_def_oid	");
		strSql.append("	   AND sad.record_status = 'A'	");
		strSql.append("	   AND cm.date_oid >= ? ");
		strSql.append("	   AND cm.date_oid <= ? ");
		strSql.append("	   AND i.registry_no = ? ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	   AND m.mbr_id = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	   AND ai.mbr_acc_no = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	   AND (nim.SEC_CLASS_CODE = ? OR oim.SEC_CLASS_CODE = ?) ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	   AND (nim.isin = ? OR oim.isin = ?) ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		spParam.put("SQL_STR", strSql.toString());

		return spParam;
	}

	private SP birlesmeSelect(CSBag bagIn) throws CSException, KSPException {

		StringBuilder strSql = new StringBuilder();
		SP spParam = new SP();

		strSql.append("	SELECT TO_CHAR (TO_DATE (cm.date_oid, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih, 	");
		strSql.append("	        i.inv_title || i.first_name || ' ' || i.last_name ad_soyad_unvan,	");
		strSql.append("	       NVL (to_char(i.mernis), i.tax_no) tckn_vkn, m.mbr_id uye_kodu,	");
		strSql.append("	       m.mbr_title uye_unvani, ai.mbr_acc_no hesap_no,	");
		strSql.append(
				"	       DECODE (yon, 'G', nim.isin, 'C', oim.isin) isin, DECODE (yon, 'G', nim.isin_desc, 'C', oim.isin_desc) ISIN_ACIKLAMA,	");
		strSql.append("	       sad.add_def_code ektanim, NULL kullanilan_bakiye,	");
		strSql.append("	       DECODE (yon, 'G', 'Birleşme - Giren', 'C', 'Birleşme - Çıkan') islem_turu,	");
		strSql.append("	       NULL odenen_nakit_tutar, NULL para_birimi,	");
		strSql.append("	       DECODE (yon, 'G', (ai.acc_partner_pct*cm.new_balance_acc_owner)/100)	 odenen_miktar,	");
		strSql.append("	       DECODE (yon, 'C', (ai.acc_partner_pct*cm.balance_acc_owner)/100) azaltilan_miktar, cm.date_oid TARIHSIRALAMA,	");
		strSql.append(" TO_CHAR(NEW_BALANCE_ACC/BALANCE_ACC) ORAN ");
		strSql.append("	  FROM vera.cm_balances_acc cm,	");
		strSql.append("	       vera.investors i,	");
		strSql.append("	       vera.account_identities ai,	");
		strSql.append("	       vera.members m,	");
		strSql.append("	       vera.isins_mics nim,	");
		strSql.append("	       vera.isins_mics oim,	");
		strSql.append("	       vera.sec_additional_defs sad,	");
		strSql.append("	       (SELECT 'G' yon FROM DUAL UNION SELECT 'C' yon FROM DUAL) d	");
		strSql.append("	 WHERE ai.inv_oid = i.inv_oid	");
		strSql.append("	   AND nvl(cm.record_status, 'A') = 'A'	");
		strSql.append("	   AND cm.op_type = 'C'	");
		strSql.append("	   AND i.record_status = 'A'	");
		strSql.append("	   AND cm.acc_oid = ai.acc_oid	");
		strSql.append("	   AND ai.record_status = 'A'	");
		strSql.append("	   AND ai.mbr_oid = m.mbr_oid	");
		strSql.append("	   AND m.record_status = 'A'	");
		strSql.append("	   AND cm.new_isin_mic_oid = nim.isin_mic_oid	");
		strSql.append("	   AND nim.record_status = 'A'	");
		strSql.append("	   AND cm.old_isin_mic_oid = oim.isin_mic_oid	");
		strSql.append("	   AND oim.record_status = 'A'	");
		strSql.append("	   AND cm.add_def_oid = sad.add_def_oid	");
		strSql.append("	   AND sad.record_status = 'A'	");
		strSql.append("	   AND cm.date_oid >= ? ");
		strSql.append("	   AND cm.date_oid <= ? ");
		strSql.append("	   AND i.registry_no = ? ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	   AND m.mbr_id = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	   AND ai.mbr_acc_no = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	   AND (nim.SEC_CLASS_CODE = ? OR oim.SEC_CLASS_CODE = ?)	");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	   AND (nim.isin = ? OR oim.isin = ?) ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		spParam.put("SQL_STR", strSql.toString());

		return spParam;
	}

	private SP sermayeAzaltimSelect(CSBag bagIn) throws CSException {

		StringBuilder strSql = new StringBuilder();
		SP spParam = new SP();
		strSql.append("	SELECT TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih,	");
		strSql.append("	            AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' '	|| AI.INV_TITLE AD_SOYAD_UNVAN,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO) TCKN_VKN,	");
		strSql.append("	         M.MBR_ID UYE_KODU, M.MBR_TITLE UYE_UNVANI, A.MBR_ACC_NO HESAP_NO,	");
		strSql.append("	         IM.ISIN ISIN, IM.ISIN_DESC ISIN_ACIKLAMA, SAD.ADD_DEF_CODE EKTANIM,	");
		strSql.append("	         SUM (SRU.BAL_SUBJECT_TO_RU * NVL (ACC_PARTNER_PCT, 100) / 100 ) KULLANILAN_BAKIYE,	");
		strSql.append("	         'Sermaye Azaltım' ISLEM_TURU, NULL ODENEN_NAKIT_TUTAR,	");
		strSql.append("	         NULL PARA_BIRIMI, NULL ODENEN_MIKTAR,	");
		strSql.append("	         SUM (SRU.AMOUNT * NVL (ACC_PARTNER_PCT, 100) / 100) AZALTILAN_MIKTAR, SRU.DATE_OID TARIHSIRALAMA,	");
		strSql.append(" TO_CHAR(SRI.DEC_CAP_DEC_RATIO) ORAN");
		strSql.append("	    FROM VERA.SEC_RU_INFOS SRI,	");
		strSql.append("	         VERA.SEC_RIGHT_USERS SRU,	");
		strSql.append("	         VERA.ACCOUNTS A,	");
		strSql.append("	         VERA.MEMBERS M,	");
		strSql.append("	         VERA.ISINS_MICS IM,	");
		strSql.append("	         VERA.SEC_ADDITIONAL_DEFS SAD,	");
		strSql.append("	         VERA.ACCOUNT_IDENTITIES AI	 ");
		strSql.append("	         WHERE SRI.RECORD_STATUS = 'A' ");
		strSql.append("	         AND SRU.RECORD_STATUS = 'A' ");
		strSql.append("	         AND A.RECORD_STATUS = 'A' ");
		strSql.append("	         AND M.RECORD_STATUS = 'A' ");
		strSql.append("	         AND IM.RECORD_STATUS = 'A' ");
		strSql.append("	         AND SAD.RECORD_STATUS = 'A' ");
		strSql.append("	         AND AI.RECORD_STATUS = 'A' ");
		strSql.append("	         AND AI.ACC_OID = A.ACC_OID ");
		strSql.append("	         AND SRI.RU_INFO_OID = SRU.RU_INFO_OID ");
		strSql.append("	         AND SRU.ACC_OID = A.ACC_OID ");
		strSql.append("	         AND M.MBR_OID = A.MBR_OID ");
		strSql.append("	         AND IM.ISIN_MIC_OID = SRI.ISIN_MIC_OID ");
		strSql.append("	         AND SAD.ADD_DEF_OID = SRU.ADD_DEF_OID ");
		strSql.append("	         AND SRU.SUB_ACC_OID <>'RHNA'  ");
		strSql.append("	         AND SRU.OP_STAT = 'OK' ");
		strSql.append("	         AND SRU.RU_TYPE = '05' ");
		strSql.append("	         AND AI.REGISTRY_NO = ? ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	     AND M.MBR_ID= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	     AND A.MBR_ACC_NO = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	     AND IM.SEC_CLASS_CODE= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	     and IM.ISIN= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		strSql.append("	         AND SRU.DATE_OID >= ?  ");
		strSql.append("	         AND SRU.DATE_OID <= ?  ");
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());

		strSql.append("	GROUP BY TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') ,	");
		strSql.append("	         SAD.ADD_DEF_CODE, ");
		strSql.append("	                 M.MBR_ID, ");
		strSql.append("	         A.MBR_ACC_NO, ");
		strSql.append("	         M.MBR_TITLE, ");
		strSql.append("	         IM.ISIN, ");
		strSql.append("	         IM.ISIN_DESC,	");
		strSql.append("	         AI.REGISTRY_NO, ");
		strSql.append("	         AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' ' || AI.INV_TITLE, ");
		strSql.append("	         NVL (TO_CHAR (MERNIS), AI.TAX_NO), ");
		strSql.append("	         SRU.DATE_OID, ");
		strSql.append(" TO_CHAR(SRI.DEC_CAP_DEC_RATIO) ");
		strSql.append("	         UNION ALL ");
		strSql.append("			SELECT TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih,	");
		strSql.append("	            AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' '	|| AI.INV_TITLE AD_SOYAD_UNVAN,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO) TCKN_VKN,	");
		strSql.append("	         M.MBR_ID UYE_KODU, M.MBR_TITLE UYE_UNVANI, A.MBR_ACC_NO HESAP_NO,	");
		strSql.append("	         IM.ISIN ISIN, IM.ISIN_DESC ISIN_ACIKLAMA, SAD.ADD_DEF_CODE EKTANIM,	");
		strSql.append("	         SUM (SRU.BAL_SUBJECT_TO_RU * NVL (ACC_PARTNER_PCT, 100) / 100 ) KULLANILAN_BAKIYE,	");
		strSql.append("	         'Sermaye Azaltım' ISLEM_TURU, NULL ODENEN_NAKIT_TUTAR,	");
		strSql.append("	         NULL PARA_BIRIMI, NULL ODENEN_MIKTAR,	");
		strSql.append("	         SUM (SRU.AMOUNT * NVL (ACC_PARTNER_PCT, 100) / 100) AZALTILAN_MIKTAR, SRU.DATE_OID TARIHSIRALAMA,	");
		strSql.append(" TO_CHAR(SRI.DEC_CAP_DEC_RATIO) ORAN");
		strSql.append("	           FROM VERA.SEC_RU_INFOS SRI,	     ");
		strSql.append("	                VERA.SEC_RIGHT_USERS SRU,	     ");
		strSql.append("	                VERA.ACCOUNTS A,	     ");
		strSql.append("	                VERA.MEMBERS M,	     ");
		strSql.append("	                VERA.ISINS_MICS IM,	     ");
		strSql.append("	                VERA.SEC_ADDITIONAL_DEFS SAD,	     ");
		strSql.append("	                VERA.ACCOUNT_IDENTITIES AI,	     ");
		strSql.append("	                VERA.PL_LIST PL	     ");
		strSql.append("	          WHERE SRI.RECORD_STATUS = 'A'	     ");
		strSql.append("	            AND SRU.RECORD_STATUS = 'A'	     ");
		strSql.append("	            AND A.RECORD_STATUS = 'A'	     ");
		strSql.append("	            AND M.RECORD_STATUS = 'A'	     ");
		strSql.append("	            AND IM.RECORD_STATUS = 'A'	     ");
		strSql.append("	            AND SAD.RECORD_STATUS = 'A'	     ");
		strSql.append("	            AND AI.RECORD_STATUS = 'A'	     ");
		strSql.append("	            AND AI.ACC_OID = A.ACC_OID	     ");
		strSql.append("	            AND SRI.RU_INFO_OID = SRU.RU_INFO_OID	     ");
		strSql.append("	            AND PL.SDR_ACC_OID = A.ACC_OID	     ");
		strSql.append("	            AND M.MBR_OID = A.MBR_OID	     ");
		strSql.append("	            AND IM.ISIN_MIC_OID = SRI.ISIN_MIC_OID	     ");
		strSql.append("	            AND SAD.ADD_DEF_OID = SRU.ADD_DEF_OID	     ");
		strSql.append("	            AND SRU.OP_STAT = 'OK'	     ");
		strSql.append("	            AND SRU.RU_TYPE = '05'	     ");
		strSql.append("	            AND PL.RCV_ACC_OID = SRU.ACC_OID	     ");
		strSql.append("	            AND PL.RCV_SUB_ACC_OID = SRU.SUB_ACC_OID	     ");
		strSql.append("	            AND SRU.SUB_ACC_OID='RHNA'	     ");
		strSql.append("	            AND SRU.PL_LIST_OID=PL.PL_LIST_OID	     ");
		strSql.append("	            AND AI.REGISTRY_NO = ?  ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());
		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	     AND M.MBR_ID= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	     AND A.MBR_ACC_NO = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	     AND IM.SEC_CLASS_CODE= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	     and IM.ISIN= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		strSql.append("	     AND SRU.DATE_OID >= ? ");
		strSql.append("	     AND SRU.DATE_OID <= ? ");
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());

		strSql.append("	GROUP BY TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') ,	");
		strSql.append("	         SAD.ADD_DEF_CODE,	");
		strSql.append("	         M.MBR_ID,	");
		strSql.append("	         A.MBR_ACC_NO,	");
		strSql.append("	         M.MBR_TITLE,	");
		strSql.append("	         IM.ISIN,	");
		strSql.append("	         IM.ISIN_DESC,	");
		strSql.append("	         AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' ' || AI.INV_TITLE,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO),	");
		strSql.append("	        	SRU.DATE_OID, ");
		strSql.append(" TO_CHAR(SRI.DEC_CAP_DEC_RATIO) ");

		spParam.put("SQL_STR", strSql.toString());

		return spParam;
	}

	private SP bedelliSelect(CSBag bagIn) throws CSException {

		StringBuilder strSql = new StringBuilder();
		SP spParam = new SP();
		strSql.append("	SELECT  TO_CHAR (TO_DATE (SRWI.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih,	");
		strSql.append("	         AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' '	|| AI.INV_TITLE AD_SOYAD_UNVAN,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO) TCKN_VKN,	");
		strSql.append("	         M.MBR_ID UYE_KODU, M.MBR_TITLE UYE_UNVANI, A.MBR_ACC_NO HESAP_NO,	");
		strSql.append("	         IM.ISIN ISIN, IM.ISIN_DESC ISIN_ACIKLAMA, SAD.ADD_DEF_CODE EKTANIM,	");
		strSql.append("	         SUM (SRWI.AMOUNT * NVL (ACC_PARTNER_PCT, 100)	");
		strSql.append("	              / 100) KULLANILAN_BAKIYE, 'Bedelli' ISLEM_TURU,	");
		strSql.append(
				"	         SUM(CEIL( (S.WP_RU_PRICE* TRUNC(SRWI.AMOUNT*(S.WP_RU_RATIO/100),3))*100)/100 ) ODENEN_NAKIT_TUTAR, 'TL' PARA_BIRIMI,	");
		strSql.append("	         SUM (TRUNC (  NVL (SRWI.AMOUNT * NVL (ACC_PARTNER_PCT, 100) / 100,	'0')	");
		strSql.append("	                     * (S.WP_RU_RATIO / 100),	3)) ODENEN_MIKTAR,	");
		strSql.append("	         NULL AZALTILAN_MIKTAR, SRWI.DATE_OID TARIHSIRALAMA,	");
		strSql.append(" TO_CHAR(S.WP_RU_RATIO) ORAN");
		strSql.append("	 FROM VERA.SEC_RU_INFOS S,	 ");
		strSql.append("	         VERA.ISINS_MICS IM,	     ");
		strSql.append("	         VERA.SEC_ADDITIONAL_DEFS SAD,	     ");
		strSql.append("	         VERA.SEC_RU_WP_INVS SRWI,	     ");
		strSql.append("	         VERA.ACCOUNTS A,	     ");
		strSql.append("	         VERA.ACCOUNT_IDENTITIES AI,	     ");
		strSql.append("	         VERA.MEMBERS M	     ");
		strSql.append("	   WHERE S.WP_RU_ISIN_MIC_OID = IM.ISIN_MIC_OID	     ");
		strSql.append("	     AND SRWI.RU_INFO_OID = S.RU_INFO_OID	     ");
		strSql.append("	     AND SAD.ADD_DEF_OID = SRWI.ADD_DEF_OID     	     ");
		strSql.append("	     AND SRWI.ACC_OID = A.ACC_OID	     ");
		strSql.append("	     AND A.MBR_OID = M.MBR_OID	     ");
		strSql.append("	     AND A.ACC_OID = AI.ACC_OID	     ");
		strSql.append("	     AND AI.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND M.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SRWI.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND S.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SAD.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND IM.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND A.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SRWI.AMOUNT > 0	     ");
		strSql.append("	     AND SRWI.SUB_ACC_OID  <>'RHNA' 	     ");
		strSql.append("	     AND ( (SRWI.OP_STAT in ('ON','KO') AND SRWI.OP_STAT IS NOT NULL)  OR SRWI.OP_STAT IS NULL)	     ");
		strSql.append("	     AND AI.REGISTRY_NO = ?  ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	     AND M.MBR_ID= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	     AND A.MBR_ACC_NO = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	     AND IM.SEC_CLASS_CODE= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	     and IM.ISIN= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		strSql.append("	     AND SRWI.DATE_OID >= ? ");
		strSql.append("	     AND SRWI.DATE_OID <= ? ");
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());

		strSql.append("	GROUP BY TO_CHAR (TO_DATE (SRWI.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY'),	");
		strSql.append("	         SAD.ADD_DEF_CODE,	");
		strSql.append("	         M.MBR_ID,	");
		strSql.append("	         A.MBR_ACC_NO,	");
		strSql.append("	         M.MBR_TITLE,	");
		strSql.append("	         IM.ISIN,	");
		strSql.append("	         IM.ISIN_DESC,	");
		strSql.append("	         AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' ' || AI.INV_TITLE,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO),	");
		strSql.append("	         SRWI.DATE_OID,	");
		strSql.append(" TO_CHAR(S.WP_RU_RATIO) ");
		strSql.append("	         UNION ALL	     ");
		strSql.append("	SELECT  TO_CHAR (TO_DATE (SRWI.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih,	");
		strSql.append("	         AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' '	|| AI.INV_TITLE AD_SOYAD_UNVAN,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO) TCKN_VKN,	");
		strSql.append("	         M.MBR_ID UYE_KODU, M.MBR_TITLE UYE_UNVANI, A.MBR_ACC_NO HESAP_NO,	");
		strSql.append("	         IM.ISIN ISIN, IM.ISIN_DESC ISIN_ACIKLAMA, SAD.ADD_DEF_CODE EKTANIM,	");
		strSql.append("	         SUM (SRWI.AMOUNT * NVL (ACC_PARTNER_PCT, 100)	");
		strSql.append("	              / 100) KULLANILAN_BAKIYE, 'Bedelli' ISLEM_TURU,	");
		strSql.append(
				"	         SUM(CEIL( (S.WP_RU_PRICE* TRUNC(SRWI.AMOUNT*(S.WP_RU_RATIO/100),3))*100)/100 ) ODENEN_NAKIT_TUTAR, 'TL' PARA_BIRIMI,	");
		strSql.append("	         SUM (TRUNC (  NVL (SRWI.AMOUNT * NVL (ACC_PARTNER_PCT, 100) / 100,	'0')	");
		strSql.append("	                     * (S.WP_RU_RATIO / 100),	3)) ODENEN_MIKTAR,	");
		strSql.append("	         NULL AZALTILAN_MIKTAR, SRWI.DATE_OID TARIHSIRALAMA,	");
		strSql.append(" TO_CHAR(S.WP_RU_RATIO) ORAN");
		strSql.append("	    FROM VERA.SEC_RU_INFOS S,	     ");
		strSql.append("	         VERA.ISINS_MICS IM,	     ");
		strSql.append("	         VERA.SEC_ADDITIONAL_DEFS SAD,	     ");
		strSql.append("	         VERA.SEC_RU_WP_INVS SRWI,	     ");
		strSql.append("	         VERA.ACCOUNTS A,	     ");
		strSql.append("	         VERA.ACCOUNT_IDENTITIES AI,	     ");
		strSql.append("	         VERA.PL_LIST PL,	     ");
		strSql.append("	         VERA.MEMBERS M	     ");
		strSql.append("	   WHERE S.WP_RU_ISIN_MIC_OID = IM.ISIN_MIC_OID	     ");
		strSql.append("	     AND SRWI.RU_INFO_OID = S.RU_INFO_OID	     ");
		strSql.append("	     AND SAD.ADD_DEF_OID = SRWI.ADD_DEF_OID     	     ");
		strSql.append("	     AND PL.SDR_ACC_OID = A.ACC_OID	     ");
		strSql.append("	     AND A.MBR_OID = M.MBR_OID	     ");
		strSql.append("	     AND A.ACC_OID = AI.ACC_OID	     ");
		strSql.append("	     AND AI.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND M.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SRWI.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND S.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SAD.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND IM.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND A.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SRWI.AMOUNT > 0	     ");
		strSql.append("	     AND ( (SRWI.OP_STAT in ('ON','KO') AND SRWI.OP_STAT IS NOT NULL)  OR SRWI.OP_STAT IS NULL)	     ");
		strSql.append("	     AND PL.RCV_ACC_OID = SRWI.ACC_OID	     ");
		strSql.append("	     AND PL.RCV_SUB_ACC_OID = SRWI.SUB_ACC_OID	     ");
		strSql.append("	     AND SRWI.SUB_ACC_OID='RHNA'	     ");
		strSql.append("	     AND SRWI.PL_LIST_OID=PL.PL_LIST_OID	     ");
		strSql.append("	     AND AI.REGISTRY_NO = ? ");
		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	     AND M.MBR_ID= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	     AND A.MBR_ACC_NO = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	     AND IM.SEC_CLASS_CODE= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	     and IM.ISIN= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		strSql.append("	     AND SRWI.DATE_OID >= ? ");
		strSql.append("	     AND SRWI.DATE_OID <= ? ");
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());

		strSql.append("	GROUP BY TO_CHAR (TO_DATE (SRWI.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY'),	");
		strSql.append("	         SAD.ADD_DEF_CODE,	");
		strSql.append("	         M.MBR_ID,	");
		strSql.append("	         A.MBR_ACC_NO,	");
		strSql.append("	         M.MBR_TITLE,	");
		strSql.append("	         IM.ISIN,	");
		strSql.append("	         IM.ISIN_DESC,	");
		strSql.append("	         AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' ' || AI.INV_TITLE,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO),	");
		strSql.append("	         SRWI.DATE_OID,	");
		strSql.append(" TO_CHAR(S.WP_RU_RATIO) ");

		spParam.put("SQL_STR", strSql.toString());

		return spParam;
	}

	private SP bedelsizSelect(CSBag bagIn) throws CSException {

		StringBuilder strSql = new StringBuilder();
		SP spParam = new SP();

		strSql.append("	SELECT    TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih,	");
		strSql.append("	            AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' '	|| AI.INV_TITLE AD_SOYAD_UNVAN,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO) TCKN_VKN,	");
		strSql.append("	         M.MBR_ID UYE_KODU, M.MBR_TITLE UYE_UNVANI, A.MBR_ACC_NO HESAP_NO,	");
		strSql.append("	         IM.ISIN ISIN, IM.ISIN_DESC ISIN_ACIKLAMA, SAD.ADD_DEF_CODE EKTANIM, 	");
		strSql.append("	         SUM (SRU.BAL_SUBJECT_TO_RU * NVL (ACC_PARTNER_PCT, 100) / 100) KULLANILAN_BAKIYE,	");
		strSql.append("	         'Bedelsiz' ISLEM_TURU, NULL ODENEN_NAKIT_TUTAR, NULL PARA_BIRIMI,	");
		strSql.append("	         SUM (SRU.AMOUNT * NVL (ACC_PARTNER_PCT, 100) / 100) ODENEN_MIKTAR,	");
		strSql.append("	         NULL AZALTILAN_MIKTAR, SRU.DATE_OID TARIHSIRALAMA,	");
		strSql.append(" TO_CHAR(SRI.WOP_RU_RATIO) ORAN");
		strSql.append("	    FROM VERA.SEC_RU_INFOS SRI,	     ");
		strSql.append("	         VERA.SEC_RIGHT_USERS SRU,	     ");
		strSql.append("	         VERA.ACCOUNTS A,	     ");
		strSql.append("	         VERA.MEMBERS M,	     ");
		strSql.append("	         VERA.ISINS_MICS IM,	     ");
		strSql.append("	         VERA.SEC_ADDITIONAL_DEFS SAD,	     ");
		strSql.append("	         VERA.ACCOUNT_IDENTITIES AI	     ");
		strSql.append("	   WHERE SRI.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SRU.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND A.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND M.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND IM.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SAD.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND AI.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND AI.ACC_OID = A.ACC_OID	     ");
		strSql.append("	     AND SRI.RU_INFO_OID = SRU.RU_INFO_OID	     ");
		strSql.append("	     AND SRU.ACC_OID = A.ACC_OID	     ");
		strSql.append("	     AND M.MBR_OID = A.MBR_OID	     ");
		strSql.append("	     AND IM.ISIN_MIC_OID = SRI.WOP_RU_ISIN_MIC_OID     ");
		strSql.append("	     AND SAD.ADD_DEF_OID = SRU.ADD_DEF_OID	     ");
		strSql.append("	     AND SRU.SUB_ACC_OID <>'RHNA' 	     ");
		strSql.append("	     AND SRU.OP_STAT = 'OK'	     ");
		strSql.append("	     AND SRU.RU_TYPE = '02'	     ");
		strSql.append("	     AND AI.REGISTRY_NO = ? ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	     AND M.MBR_ID= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	     AND A.MBR_ACC_NO = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	     AND IM.SEC_CLASS_CODE= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	     and IM.ISIN= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		strSql.append("	     AND SRU.DATE_OID >= ? ");
		strSql.append("	     AND SRU.DATE_OID <= ? ");
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());

		strSql.append("	GROUP BY TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY'), ");
		strSql.append("	         SAD.ADD_DEF_CODE,	");
		strSql.append("	         M.MBR_ID,	");
		strSql.append("	         A.MBR_ACC_NO,	");
		strSql.append("	         M.MBR_TITLE,	");
		strSql.append("	         IM.ISIN,	");
		strSql.append("	         IM.ISIN_DESC,	");
		strSql.append("	         AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' ' || AI.INV_TITLE,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO),	");
		strSql.append("	         SRU.DATE_OID,	");
		strSql.append(" TO_CHAR(SRI.WOP_RU_RATIO) ");
		strSql.append("	         UNION ALL	     ");
		strSql.append("	SELECT    TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY') tarih,	");
		strSql.append("	            AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' '	|| AI.INV_TITLE AD_SOYAD_UNVAN,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO) TCKN_VKN,	");
		strSql.append("	         M.MBR_ID UYE_KODU, M.MBR_TITLE UYE_UNVANI, A.MBR_ACC_NO HESAP_NO,	");
		strSql.append("	         IM.ISIN ISIN, IM.ISIN_DESC ISIN_ACIKLAMA, SAD.ADD_DEF_CODE EKTANIM, 	");
		strSql.append("	         SUM (SRU.BAL_SUBJECT_TO_RU * NVL (ACC_PARTNER_PCT, 100) / 100) KULLANILAN_BAKIYE,	");
		strSql.append("	         'Bedelsiz' ISLEM_TURU, NULL ODENEN_NAKIT_TUTAR, NULL PARA_BIRIMI,	");
		strSql.append("	         SUM (SRU.AMOUNT * NVL (ACC_PARTNER_PCT, 100) / 100) ODENEN_MIKTAR,	");
		strSql.append("	         NULL AZALTILAN_MIKTAR, SRU.DATE_OID TARIHSIRALAMA,	");
		strSql.append(" TO_CHAR(SRI.WOP_RU_RATIO) ORAN ");
		strSql.append("	    FROM VERA.SEC_RU_INFOS SRI,	     ");
		strSql.append("	         VERA.SEC_RIGHT_USERS SRU,	     ");
		strSql.append("	         VERA.ACCOUNTS A,	     ");
		strSql.append("	         VERA.MEMBERS M,	     ");
		strSql.append("	         VERA.ISINS_MICS IM,	     ");
		strSql.append("	         VERA.SEC_ADDITIONAL_DEFS SAD,	     ");
		strSql.append("	         VERA.ACCOUNT_IDENTITIES AI,	     ");
		strSql.append("	         VERA.PL_LIST PL	     ");
		strSql.append("	   WHERE SRI.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SRU.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND A.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND M.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND IM.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND SAD.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND AI.RECORD_STATUS = 'A'	     ");
		strSql.append("	     AND AI.ACC_OID = A.ACC_OID	     ");
		strSql.append("	     AND SRI.RU_INFO_OID = SRU.RU_INFO_OID	     ");
		strSql.append("	     AND PL.SDR_ACC_OID = A.ACC_OID	     ");
		strSql.append("	     AND M.MBR_OID = A.MBR_OID	     ");
		strSql.append("	     AND IM.ISIN_MIC_OID = SRI.WOP_RU_ISIN_MIC_OID	     ");
		strSql.append("	     AND SAD.ADD_DEF_OID = SRU.ADD_DEF_OID	     ");
		strSql.append("	     AND SRU.OP_STAT = 'OK'	     ");
		strSql.append("	     AND SRU.RU_TYPE = '02'	     ");
		strSql.append("	     AND PL.RCV_ACC_OID = SRU.ACC_OID 	     ");
		strSql.append("	     AND PL.RCV_SUB_ACC_OID = SRU.SUB_ACC_OID	     ");
		strSql.append("	     AND SRU.SUB_ACC_OID='RHNA'	     ");
		strSql.append("	     AND SRU.PL_LIST_OID=PL.PL_LIST_OID	     ");
		strSql.append("	     AND AI.REGISTRY_NO = ? ");

		spParam.put("PARAMS", index++, "-1", bagIn.get("REGISTRY_NO").toString());

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			strSql.append("	     AND M.MBR_ID= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ACC_NO").toString())) {
			strSql.append("	     AND A.MBR_ACC_NO = ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ACC_NO").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("SEC_CLASS_CODE").toString())) {
			strSql.append("	     AND IM.SEC_CLASS_CODE= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("SEC_CLASS_CODE").toString());
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			strSql.append("	     and IM.ISIN= ? ");
			spParam.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		strSql.append("	     AND SRU.DATE_OID >= ? ");
		strSql.append("	     AND SRU.DATE_OID <= ? ");
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE1").toInteger());
		spParam.put("PARAMS", index++, "-1", bagIn.get("DATE2").toInteger());

		strSql.append("	GROUP BY TO_CHAR (TO_DATE (SRU.DATE_OID, 'YYYY/MM/DD'), 'DD/MM/YYYY'), ");
		strSql.append("	         SAD.ADD_DEF_CODE,	");
		strSql.append("	         M.MBR_ID,	");
		strSql.append("	         A.MBR_ACC_NO,	");
		strSql.append("	         M.MBR_TITLE,	");
		strSql.append("	         IM.ISIN,	");
		strSql.append("	         IM.ISIN_DESC,	");
		strSql.append("	         AI.FIRST_NAME || ' ' || AI.LAST_NAME || ' ' || AI.INV_TITLE,	");
		strSql.append("	         NVL (to_char(MERNIS), AI.TAX_NO),	");
		strSql.append("	         SRU.DATE_OID,	");
		strSql.append(" TO_CHAR(SRI.WOP_RU_RATIO) ");

		spParam.put("SQL_STR", strSql.toString());

		return spParam;
	}

}
