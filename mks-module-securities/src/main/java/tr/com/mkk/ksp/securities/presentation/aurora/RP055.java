package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Java class to produce the report SQL for RP055 report.
 * 
 * @author Özlem Atas
 * @author ergül
 * @author meroglu
 */
public class RP055 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		SP sqlSp = new SP();
		try {

			StringBuilder sqlStr = new StringBuilder("");

			sqlStr.append(" /* RP055 Isin Detay Sorgulama Raporu */ ");
			sqlStr.append("SELECT ");

			sqlStr.append("ISNS.ISIN ISIN,");
			sqlStr.append("ISNS.ISIN_DESC ISIN_ACIKLAMA,");
			sqlStr.append("ISNS.SERIES_GROUP TERTIP_GRUBU,");
			sqlStr.append("SC.SEC_CLASS_CODE KIYMET_SINIFI,");
			sqlStr.append("ISNS.DET_CLASS_CODE KIYMET_TURU,");
			sqlStr.append("MBRS.MBR_ID IHRACCI_UYE_KODU,");
			
			sqlStr.append("CASE ");
			sqlStr.append("WHEN IM.GROUP_CODE = 'F' THEN ISNS.LEI ");
			sqlStr.append("WHEN ISNS.DET_CLASS_CODE IN ('VDM','İDM','PDM') THEN ISNS.LEI ");
			sqlStr.append("ELSE MBRS.LEI ");
			sqlStr.append("END AS LEI, ");
			
			sqlStr.append("MBRS.TITLE IHRACCI_UYE_ADI,");
			sqlStr.append("IM.EXCH_CODE BORSA_KODU,");
			sqlStr.append("IM.CH_SEC_CODE TAKAS_KODU,");
			sqlStr.append("DECODE(IM.GROUP_CODE,'ET','ESKİ',");
			sqlStr.append("'YT','YENİ',");
			sqlStr.append("'MZ','MAKBUZ',");
			sqlStr.append("'RT','RÜÇHAN',");
			sqlStr.append("'E','ESKİ',");
			sqlStr.append("'DB','DIBS',");
			sqlStr.append("'GO','GOS',");
			sqlStr.append("'O1','ÖZEL SEKTÖR TAHVİLİ',");
			sqlStr.append("'KO','KOS',");
			sqlStr.append("'HZ','HARZ',");
			sqlStr.append("'TV','TAHV',");
			sqlStr.append("'F1','GAYRIMENKUL YATIRIM FONU',");
			sqlStr.append("'F2','GIRIŞIM SERMAYESI YATIRIM FONU',");
			sqlStr.append("'G','GAYRİMENKUL SERTİFİKASI',");
			sqlStr.append("'US','ÜRÜN SENEDI',");
			sqlStr.append("'BN','BONO',");
			sqlStr.append("'VK','VDMK',");
			sqlStr.append("'F','FON',");
			sqlStr.append("'BF','BORSA YATIRIM FONU',");
			sqlStr.append("'R','RÜÇHAN',");
			sqlStr.append("'I','İMTİYAZ',");
			sqlStr.append("'FG','FARKLI GRUP',");
			sqlStr.append("'V','VARANT',");
			sqlStr.append("'Y','YENİ') TAKAS_GRUP_KODU,");
			sqlStr.append("ISNS.ALOMKK ALO_MKK_NO,");
			sqlStr.append("MBRS.IVR_CODE IVR_KODU,");
			sqlStr.append("DECODE(IM.SEC_BAN_STAT,'N','NORMAL (işlem yapabilir) ',");
			sqlStr.append("'Y','MKK''da geçici olarak işlem yapılamaz.') KIYMET_YASAKLILIK_DURUMU, ");
			sqlStr.append("DECODE(SC.SEC_CLASS_CODE,'Fon',ISNS.REG_CAPITAL_CEILING,'BYF',ISNS.REG_CAPITAL_CEILING, '') KAYITLI_SERMAYE_TAVANI,");
			sqlStr.append("CASE SUBSTR(ISNS.DET_CLASS_CODE,1,1) WHEN 'F' THEN '' " +
					"ELSE DECODE(ISNS.SERMAYE_TURU,'1','ESAS',");
			sqlStr.append("DECODE(ISNS.SERMAYE_TURU,'2','KAYITLI',");
			sqlStr.append("DECODE(ISNS.SERMAYE_TURU,NULL,'SERMAYE TÜRÜ GİRİLMEMİŞ'))) END SERMAYE_TURU,");
			sqlStr.append("CASE SUBSTR(ISNS.DET_CLASS_CODE,1,1) WHEN 'F' THEN (NVL(ISNS.CAPITAL,0)/ISNS.REG_VALUE) " +
					"ELSE NVL(ISNS.CAPITAL,0) END CIKARILMIS_ODENMIS_SERMAYE,");
			sqlStr.append("YYF.YYF_CODE ||'  '|| YYF.YYF_NAME YYF_KURUCUSU, ");
			sqlStr.append("ISNS.KITLE_FONLAMA ISIN_NEDEN, ");
			sqlStr.append("ISNS.PROJECT_ID PROJE_ID, ");
			sqlStr.append("TO_CHAR(ISNS.PROJECT_START_DATE, 'DD/MM/YYYY') PROJE_BASLANGIC_TARIHI, ");
			sqlStr.append("TO_CHAR(ISNS.PROJECT_START_DATE + " + CacheUtil.getGeneralParamByKeyCode("TM142_RESTRICTION_END_DATE").getKeyValue() + ",'DD/MM/YYYY') KISIT_BITIS_TARIHI ");
			sqlStr.append("FROM ");
			sqlStr.append("ISINS ISNS, ");
			sqlStr.append("YYF_FAUND YYF, ");
			sqlStr.append("MEMBERS MBRS, ");
			sqlStr.append("ISINS_MICS IM, ");
			sqlStr.append("SEC_CLASSES SC, ");
			sqlStr.append("SEC_TYPES ST ");
			sqlStr.append("WHERE ");
			sqlStr.append("ISNS.RECORD_STATUS='A' ");
			sqlStr.append("AND MBRS.RECORD_STATUS='A' ");
			sqlStr.append("AND IM.RECORD_STATUS='A' ");
			sqlStr.append("AND SC.RECORD_STATUS='A' ");
			sqlStr.append("AND ST.RECORD_STATUS='A' ");
			sqlStr.append("AND ISNS.DET_CLASS_CODE=ST.SEC_TYPE_CODE ");
			sqlStr.append("AND YYF.OBJID (+) = ISNS.YYF_CODE_OID ");
			sqlStr.append("AND ST.SEC_CLASS_CODE_OID=SC.OBJID ");
			sqlStr.append("AND ISNS.MBR_ID_OID=MBRS.OBJID ");
			sqlStr.append("AND ISNS.OBJID=IM.ISIN_OID ");
			sqlStr.append("AND IM.SEC_STAT <> 'N' ");

			if (bagIn.existsBagKey("IS_TM76") && bagIn.get("IS_TM76").toString().equals("T")) {
				sqlStr.append("AND MBRS.MBR_ID NOT LIKE '%TEST%' ");
			}

			// TM76 kullanmiyorsa rapor islemlerini yap
			if (bagIn.existsBagKey("REPORT_NAME")) {
				int index = 0;

				if (bagIn.existsBagKey("MBR_ID") && !bagIn.get("MBR_ID").toString().equals("")) {
					sqlStr.append("AND MBRS.MBR_ID LIKE ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
					index++;
				}
				if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
					sqlStr.append("AND ISNS.ISIN LIKE ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
					index++;
				}
				
				if (bagIn.existsBagKey("ISIN_NEDEN") && !bagIn.get("ISIN_NEDEN").toString().equals("")) {
					sqlStr.append("AND ISNS.KITLE_FONLAMA = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN_NEDEN").toString());
					index++;
				}
				
				if (bagIn.existsBagKey("EXCH_CODE") && !bagIn.get("EXCH_CODE").toString().equals("")) {
					sqlStr.append("AND IM.EXCH_CODE LIKE ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("EXCH_CODE").toString());
					index++;
				}
				if (bagIn.existsBagKey("CH_SEC_CODE") && !bagIn.get("CH_SEC_CODE").toString().equals("")) {
					sqlStr.append("AND IM.CH_SEC_CODE LIKE ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("CH_SEC_CODE").toString());
					index++;
				}
				if (bagIn.existsBagKey("GROUP_CODE") && !bagIn.get("GROUP_CODE").toString().equals("")) {
					sqlStr.append("AND IM.GROUP_CODE LIKE ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("GROUP_CODE").toString());
					index++;
				}
				if (bagIn.existsBagKey("ALOMKK") && !bagIn.get("ALOMKK").toString().equals("")) {
					sqlStr.append("AND TO_CHAR(ISNS.ALOMKK) LIKE ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("ALOMKK").toString());
					index++;
				}
				if (bagIn.existsBagKey("DET_CLASS_CODE") && !bagIn.get("DET_CLASS_CODE").toString().equals("")) {
					sqlStr.append("AND ISNS.DET_CLASS_CODE LIKE ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("DET_CLASS_CODE").toString());
					index++;
				}
				if (bagIn.existsBagKey("SEC_CLASS_CODE") && !bagIn.get("SEC_CLASS_CODE").toString().equals("")) {
					sqlStr.append("AND SC.SEC_CLASS_CODE LIKE ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("SEC_CLASS_CODE").toString());
					index++;
				}
			}

			sqlStr.append(" ORDER BY ");
			sqlStr.append("ISNS.ISIN, ");
			sqlStr.append("ISNS.ISIN_DESC ");

			sqlSp.put("SQL_STR", sqlStr.toString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sqlSp;
	}
}
