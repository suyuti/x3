/*
 * Created on 23.Haz.2006
 *
 */
package tr.com.mkk.ksp.distress.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;

/**
 * Java class to produce the report SQL for RP113 report.
 * 
 * @author Bekir Ziya Karaçöl
 * @author seren
 *
 */
@Component(name = MksComponent.Distress)
public class RP226 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String controlDate = CacheUtil.getGeneralParamByKeyCode("SECURITY_DISTRESS_PRICE_CONTROL_DATE", "20080202").getKeyValue();
		String sqlStr = "";
		SP spOut = new SP();
		int paramIndex = 0;

		String distRmvFlag = "";
		if (bagIn.existsBagKey("DIST_RMV_FLAG") && !bagIn.get("DIST_RMV_FLAG").toString().equals("")) {
			distRmvFlag = bagIn.get("DIST_RMV_FLAG").toString();
		}

		String rp226Union1Hint = CacheUtil.getGeneralParamByKeyCode("RP226UNION1HINT", "").getKeyValue();
		String rp226Union2Hint = CacheUtil.getGeneralParamByKeyCode("RP226UNION2HINT", "").getKeyValue();
		String rp226Union3Hint = CacheUtil.getGeneralParamByKeyCode("RP226UNION3HINT", "").getKeyValue();
		String rp226Union6Hint = CacheUtil.getGeneralParamByKeyCode("RP226UNION6HINT", "").getKeyValue();
		String rp226Union8Hint = CacheUtil.getGeneralParamByKeyCode("RP226UNION8HINT", "").getKeyValue();
		String rp226Union10Hint = CacheUtil.getGeneralParamByKeyCode("RP226UNION10HINT", "").getKeyValue();

		sqlStr = "   /* RP226 */             " +
				"       SELECT          " +
				"           DECODE(G_C,'GIRIS','GİRİŞ','CIKIS','ÇIKIŞ') G_C, " +
				"           USERCODE,       " +
				"           ISLEM_TURU,     " +
				"           SICIL,      " +
				"           TRIM(AD || ' ' || SOYAD || ' ' || UNVAN) AD_SOYAD_UNVAN,         " +
				"           BILDIREN_KURUM,         " +
				"           BILDIREN_KURUM_KODU, " +
				"           DOSYA_NO,       " +
				"           TO_CHAR(BILDIRIM_TARIHI,'DD/MM/YYYY HH24:MI:SS') BILDIRIM_TARIHI,       " +
				"           ROUND(HACIZ_TUTARI,2) HACIZ_TUTARI,     " +
				// " DECODE(TOPLAM_HACIZ_TUTARI,null,0,TOPLAM_HACIZ_TUTARI)o
				// TOPLAM_HACIZ_TUTARI, " +
				"           KIYMET_HAREKET,         " +
				"           KH_UYE,         " +
				"           KH_HESAP,       " +
				"           HACIZ_KALDIRMA_NEDENI,          " +
				"           HACIZ_KALDIRMA_DURUMU,   " +
				"           DURUM_KODU,     " +
				"           ACIKLAMA,           " +
				"           UYE,        " +
				"           UYE_HESAP,          " +
				"           DECODE(ALT_HESAP,NULL,'',ALT_HESAP||' ( '||ALT_HESAP_DESC||' )') ALT_HESAP,      " +
				"           KIYMETTURU,         " +
				"           MIC,        " +
				"           ISIN,       " +
				"           EK_TANIM,       " +
				"           TALEP_ADETI,        " +
				"           HAREKET_NEDENI,     " +
				"           GERCEKLESEN_ADET,       " +
				"           NVL(CASE WHEN A.FIYAT_TARIHI < TO_DATE('" + controlDate
				+ "','YYYYMMDD') THEN DECODE(SP.CLOSING_PRICE_S2,NULL, DECODE(SP.CLOSING_PRICE_S1, NULL, SP.CLOSING_PRICE_S2),SP.CLOSING_PRICE_S2) ELSE DSP.DISTRESS_PRICE END, 0) KIYMET_FIYATI,      "
				+
				"           TO_CHAR(FIYAT_TARIHI,'DD/MM/YYYY') FIYAT_TARIHI,        " +
				"           ROUND(TL_TUTARI,2) TL_TUTARI,       " +
				"           RT_DETAYI,      " +
				"           OID,        " +
				"           (SELECT DECODE(SUM(DTR.TRL_AMOUNT),NULL,0,SUM(DTR.TRL_AMOUNT)) FROM DIST_TRANSACTIONS DTR " +
				"            WHERE DTR.RELATED_REF_OID = OID " +
				"            AND DTR.OP_TYPE = 'G' ) TOPLAM_HACIZ_TUTARI, " +
				"           BILDIRIM_TARIHI BILDIRIM_TARIHI_SIRALAMA_ICIN," +
				"           ISIN_CODE,       " +
				"           ISTIRAK_DURUMU,   " +
				"           PL_LIST_OID,       " +
				"           'X' REHIN_LEHDARI  " +
				"       FROM            " +
				"       (           " +
				"       /* Transaction tablosunda kayıdı olmayan, hareketsiz hacizleri(iştirak) */         " +
				"       SELECT          ";

		// ************************************************************************************************
		// UNION-1
		// ************************************************************************************************/

		if (!rp226Union1Hint.equals(""))
			sqlStr += rp226Union1Hint;
		sqlStr += "           'GIRIS' G_C,        " +
				"           DI.MBR_USERCODE USERCODE,       " +
				"           DECODE(DI.DIST_REASON,'A','Haciz','C','İhtiyati Haciz','P','İhtiyati Tedbir(Kıymete Tedbir)','H','İhtiyati Tedbir(Hesaba Tedbir)') ISLEM_TURU,       "
				+
				"           INVS.REGISTRY_NO SICIL,         " +
				"           INVS.FIRST_NAME AD,         " +
				"           INVS.LAST_NAME SOYAD,       " +
				"           INVS.TITLE UNVAN,       " +
				"           DI.EXECUTIVE_OFFICE BILDIREN_KURUM,         " +
				"           DI.TAX_OFFICE BILDIREN_KURUM_KODU, " +
				"           DI.NOTICE_DATE BILDIRIM_TARIHI,     " +
				"           DI.FILE_NO DOSYA_NO,        " +
				"           NVL(DI.CREDIT_AMOUNT,0) HACIZ_TUTARI,       " +
				"           NULL KIYMET_HAREKET,            " +
				"           NULL KH_UYE,        " +
				"           NULL KH_HESAP,      " +
				"           NULL HACIZ_KALDIRMA_NEDENI,         " +
				"           NULL HAREKET_NEDENI,        " +
				"           DI.DIST_DESC ACIKLAMA,          " +
				"           NULL KIYMETTURU,        " +
				"           NULL UYE,       " +
				"           NULL UYE_HESAP,         " +
				"           NULL ALT_HESAP,     " +
				"           NULL ALT_HESAP_DESC,     " +
				"           NULL MIC,       " +
				"           NULL ISIN,      " +
				"           NULL ISIN_MIC_OID,      " +
				"           NULL EK_TANIM,      " +
				"           NVL(NULL,0) TALEP_ADETI,        " +
				"           NULL FIYAT_TARIHI,      " +
				"           NVL(NULL,0) GERCEKLESEN_ADET,       " +
				"           NVL(NULL,0) TL_TUTARI,      " +
				"           NULL RT_DETAYI,         " +
				"           DECODE(DI.DIST_REMOVAL_FLAG, 'K', 'KISMİ', 'T', 'TAMAMI') HACIZ_KALDIRMA_DURUMU,   " +
				"           DI.OP_STAT DURUM_KODU,      " +
				"           DI.OBJID OID, " +
				"           NULL ISIN_CODE,       " +
				"           NULL PL_LIST_OID,  " +
				"           'İŞTİRAKEN HACZEDİLMİŞTİR' ISTIRAK_DURUMU     " +
				// " null TOPLAM_HACIZ_TUTARI " +
				"       FROM            " +
				"           DIST_INFOS DI,          " +
				"           INVESTORS INVS          " +
				"       WHERE           " +
				"           DI.RECORD_STATUS = 'A' " +
				"       AND INVS.RECORD_STATUS = 'A' " +
				"       AND DI.INV_REGNO_OID=INVS.OBJID          " +
				"       AND not exists (SELECT 1 FROM dist_transactions where RECORD_STATUS='A' and related_ref_oid=di.objid)         ";
		if (!distRmvFlag.equals("")) {
			if (distRmvFlag.equals("K")) {
				sqlStr += "       AND (DI.DIST_REMOVAL_FLAG = ? OR DI.DIST_REMOVAL_FLAG IS NULL)   ";
				spOut.put("PARAMS", paramIndex++, "-1", distRmvFlag);
			}
			else if (distRmvFlag.equals("T")) {
				sqlStr += "       AND DI.DIST_REMOVAL_FLAG = ?   ";
				spOut.put("PARAMS", paramIndex++, "-1", distRmvFlag);
			}
		}
		if (bagIn.existsBagKey("MKKSICILNO") && !bagIn.get("MKKSICILNO").toString().equals("")) {
			sqlStr += "       AND INVS.REGISTRY_NO = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("MKKSICILNO").toString());
		}
		else {
			if (bagIn.existsBagKey("UYE_KODU") && !bagIn.get("UYE_KODU").toString().equals("%")) {
				if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
					sqlStr += " AND DI.INV_REGNO_OID IN ( SELECT AI.REGISTRY_NO_OID FROM ACCOUNT_IDENTITIES AI, ACCS_IN_MBRS AIM, MEMBERS M, BALANCES B, SUB_ACCOUNTS SA "
							+
							" WHERE AI.RECORD_STATUS = 'A' " +
							" AND AIM.RECORD_STATUS = 'A' " +
							" AND M.RECORD_STATUS = 'A' " +
							" AND SA.RECORD_STATUS = 'A' " +
							" AND B.IS_LAST = 'E' " +
							" AND B.MBR_ID_OID = AIM.MBR_ID_OID " +
							" AND B.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID " +
							" AND B.SUB_ACC_CODE_OID = SA.OBJID " +
							" AND SA.SUB_ACC_CODE = 'HACZ' " +
							" and B.BALANCE > 0 " +
							" AND AI.REGISTRY_NO_OID = DI.INV_REGNO_OID " +
							" AND AIM.MBR_ID_OID = M.OBJID " +
							" AND AIM.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID " +
							" AND M.MBR_ID = ? ";
					spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("UYE").toString());
					if (bagIn.existsBagKey("HESAPNO") && !bagIn.get("HESAPNO").toString().equals("")) {
						sqlStr += " AND AIM.MBR_ACC_NO = ? ";
						spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("HESAPNO").toString());

					}
					sqlStr += " ) ";
				}
			}
		}
		if (bagIn.existsBagKey("UYE_KODU") && !bagIn.get("UYE_KODU").toString().equals("")) {
			String uyeKodu = bagIn.get("UYE_KODU").toString();
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			temp.put("MEMBER_ID", "MKK");
			temp = ServiceExecuter.executeInNewTx(temp);

			sqlStr += "       AND ( DI.USERCODE_MBR_ID_OID = ? OR DI.USERCODE_MBR_ID_OID = '" + temp.getAsString("MBR_OID") + "') ";// IN
																																	// (SELECT
																																	// MU.MBR_USERCODE
																																	// FROM
																																	// MEMBERS
																																	// M,
																																	// MBR_USERS
																																	// MU
																																	// WHERE
																																	// MU.MBR_ID_OID
																																	// =
																																	// M.OBJID
																																	// AND
																																	// (M.MBR_ID
																																	// LIKE
																																	// ?
																																	// OR
																																	// M.MBR_ID
																																	// =
																																	// 'MKK'))
																																	// ";
			if (!bagIn.get("UYE_KODU").toString().equals("%")) {
				temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				temp.put("MEMBER_ID", uyeKodu);
				temp = ServiceExecuter.executeInNewTx(temp);
				spOut.put("PARAMS", paramIndex++, "-1", temp.getAsString("MBR_OID"));
			}
			else
				spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("UYE_KODU").toString());
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqlStr += "		AND   (TRUNC(di.notice_date) >= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
		}
		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqlStr += "     AND  (TRUNC(di.notice_date) <= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
		}

		// ************************************************************************************************
		// UNION-2
		// ************************************************************************************************/

		sqlStr += "       UNION ALL           " +
				"       /* Transaction tablosunda kayıdı olmayan, hareketsiz hacizlerinin(iştirak) kaldırılması */         " +
				"       SELECT          ";
		if (!rp226Union2Hint.equals(""))
			sqlStr += rp226Union2Hint;
		sqlStr += "           'CIKIS' G_C,        " +
				"           DRI.MBR_USERCODE USERCODE,      " +
		        "           DECODE(DRI.RMV_REASON_FLAG,'A','Haciz','C','İhtiyati Haciz','P','İhtiyati Tedbir(Kıymete Tedbir)','H','İhtiyati Tedbir(Hesaba Tedbir)') ISLEM_TURU,      " +
				"           INVS.REGISTRY_NO SICIL,         " +
				"           INVS.FIRST_NAME AD,         " +
				"           INVS.LAST_NAME SOYAD,       " +
				"           INVS.TITLE UNVAN,       " +
				"           DRI.EXECUTIVE_OFFICE BILDIREN_KURUM,        " +
				"           DI.TAX_OFFICE BILDIREN_KURUM_KODU, " +
				"           DRI.NOTICE_DATE BILDIRIM_TARIHI,        " +
				"           DRI.FILE_NO DOSYA_NO,       " +
				"           0 HACIZ_TUTARI,     " +
				"           NULL KIYMET_HAREKET,            " +
				"           NULL KH_UYE,        " +
				"           NULL KH_HESAP,      " +
				"           DECODE (DRI.RMV_REASON_FLAG,'P','Satış Amaçlı','C','Haczin Düşmesi','A','DİĞER') HACIZ_KALDIRMA_NEDENI,         " +
				"           NULL HAREKET_NEDENI,        " +
				"           DRI.DIST_REM_COMMENT ACIKLAMA,          " +
				"           NULL KIYMETTURU,            " +
				"           NULL UYE,       " +
				"           NULL UYE_HESAP,         " +
				"           NULL ALT_HESAP,     " +
				"           NULL ALT_HESAP_DESC,     " +
				"           NULL MIC,       " +
				"           NULL ISIN,      " +
				"           NULL ISIN_MIC_OID,      " +
				"           NULL EK_TANIM,      " +
				"           0 TALEP_ADETI,      " +
				"           NULL FIYAT_TARIHI,      " +
				"           0 GERCEKLESEN_ADET,         " +
				"           0 TL_TUTARI,        " +
				"           'REHİN YOK' RT_DETAYI,        " +
				"           DECODE(DRI.DIST_REMOVAL_FLAG, 'K', 'KISMİ', 'T', 'TAMAMI') HACIZ_KALDIRMA_DURUMU,  " +
				"           DRI.OP_STAT DURUM_KODU,     " +
				"           DRI.OBJID OID, " +
				"           NULL ISIN_CODE,       " +
				// " null TOPLAM_HACIZ_TUTARI " +
				"           NULL PL_LIST_OID, " +
				"           NULL ISTIRAK_DURUMU     " +
				"       FROM            " +
				"           DIST_RMV_INFOS DRI,             " +
				"           DIST_INFOS DI,             " +
				"           INVESTORS INVS          " +
				"       WHERE           " +
				"           DRI.RECORD_STATUS = 'A' " +
				"       AND DI.RECORD_STATUS (+) = 'A' " +
				"       AND INVS.RECORD_STATUS = 'A' " +
				"       AND DRI.INV_REG_NO_OID=INVS.OBJID            " +
				"           AND DRI.DIST_INFO_OID=DI.OBJID(+)         " +
				"       AND not exists (SELECT 1 FROM dist_transactions where RECORD_STATUS='A' and related_ref_oid=dri.objid)         ";
		if (!distRmvFlag.equals("")) {
			if (distRmvFlag.equals("K")) {
				sqlStr += "       AND (DRI.DIST_REMOVAL_FLAG = ? OR DRI.DIST_REMOVAL_FLAG IS NULL)   ";
				spOut.put("PARAMS", paramIndex++, "-1", distRmvFlag);
			}
			else if (distRmvFlag.equals("T")) {
				sqlStr += "       AND DRI.DIST_REMOVAL_FLAG = ?   ";
				spOut.put("PARAMS", paramIndex++, "-1", distRmvFlag);
			}
		}
		if (bagIn.existsBagKey("MKKSICILNO") && !bagIn.get("MKKSICILNO").toString().equals("")) {
			sqlStr += "       AND INVS.REGISTRY_NO = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("MKKSICILNO").toString());
		}
		else {
			if (bagIn.existsBagKey("UYE_KODU") && !bagIn.get("UYE_KODU").toString().equals("%")) {
				if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
					sqlStr += " AND DRI.INV_REG_NO_OID IN ( SELECT AI.REGISTRY_NO_OID FROM ACCOUNT_IDENTITIES AI, ACCS_IN_MBRS AIM, MEMBERS M, BALANCES B, SUB_ACCOUNTS SA "
							+
							" WHERE AI.RECORD_STATUS = 'A' " +
							" AND AIM.RECORD_STATUS = 'A' " +
							" AND M.RECORD_STATUS = 'A' " +
							" AND SA.RECORD_STATUS = 'A' " +
							" AND B.IS_LAST = 'E' " +
							" AND B.MBR_ID_OID = AIM.MBR_ID_OID " +
							" AND B.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID " +
							" AND B.SUB_ACC_CODE_OID = SA.OBJID " +
							" AND SA.SUB_ACC_CODE = 'HACZ' " +
							" and B.BALANCE > 0 " +
							" AND AI.REGISTRY_NO_OID = DRI.INV_REG_NO_OID " +
							" AND AIM.MBR_ID_OID = M.OBJID " +
							" AND AIM.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID " +
							" AND M.MBR_ID = ? ";
					spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("UYE").toString());
					if (bagIn.existsBagKey("HESAPNO") && !bagIn.get("HESAPNO").toString().equals("")) {
						sqlStr += " AND AIM.MBR_ACC_NO = ? ";
						spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("HESAPNO").toString());

					}
					sqlStr += " ) ";
				}
			}
		}
		if (bagIn.existsBagKey("UYE_KODU") && !bagIn.get("UYE_KODU").toString().equals("")) {
			String uyeKodu = bagIn.get("UYE_KODU").toString();
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			temp.put("MEMBER_ID", "MKK");
			temp = ServiceExecuter.executeInNewTx(temp);

			sqlStr += "       AND ( DRI.USERCODE_MBR_ID_OID = ? OR DRI.USERCODE_MBR_ID_OID = '" + temp.getAsString("MBR_OID") + "') ";// IN
																																		// (SELECT
																																		// MU.MBR_USERCODE
																																		// FROM
																																		// MEMBERS
																																		// M,
																																		// MBR_USERS
																																		// MU
																																		// WHERE
																																		// MU.MBR_ID_OID
																																		// =
																																		// M.OBJID
																																		// AND
																																		// (M.MBR_ID
																																		// LIKE
																																		// ?
																																		// OR
																																		// M.MBR_ID
																																		// =
																																		// 'MKK'))
																																		// ";
			if (!bagIn.get("UYE_KODU").toString().equals("%")) {
				temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				temp.put("MEMBER_ID", uyeKodu);
				temp = ServiceExecuter.executeInNewTx(temp);
				spOut.put("PARAMS", paramIndex++, "-1", temp.getAsString("MBR_OID"));
			}
			else
				spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("UYE_KODU").toString());
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqlStr += "     AND  (TRUNC(dri.notice_date) >= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
		}
		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqlStr += "     AND  (TRUNC(dri.notice_date) <= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
		}

		// ************************************************************************************************
		// UNION-3
		// ************************************************************************************************/

		sqlStr += "       UNION ALL           " +
				"       SELECT          ";
		if (!rp226Union3Hint.equals(""))
			sqlStr += rp226Union3Hint;
		sqlStr += "           DECODE(DT.OP_TYPE,'G','GIRIS','C','CIKIS' ) G_C,        " +
				"           DI.MBR_USERCODE USERCODE,       " +
				"           DECODE(DI.DIST_REASON,'A','Haciz','C','İhtiyati Haciz','P','İhtiyati Tedbir(Kıymete Tedbir)','H','İhtiyati Tedbir(Hesaba Tedbir)') ISLEM_TURU,       "
				+
				"           INVS.REGISTRY_NO SICIL,         " +
				"           INVS.FIRST_NAME AD,         " +
				"           INVS.LAST_NAME SOYAD,       " +
				"           INVS.TITLE UNVAN,       " +
				"           DI.EXECUTIVE_OFFICE BILDIREN_KURUM,         " +
				"           DI.TAX_OFFICE BILDIREN_KURUM_KODU, " +
				"           DI.NOTICE_DATE BILDIRIM_TARIHI,     " +
				"           DI.FILE_NO DOSYA_NO,        " +
				"           NVL(DI.CREDIT_AMOUNT,0) HACIZ_TUTARI,       " +
				"           NULL KIYMET_HAREKET,            " +
				"           NULL KH_UYE,        " +
				"           NULL KH_HESAP,      " +
				"           NULL HACIZ_KALDIRMA_NEDENI,         " +
				"           DT.TRANS_REASON HAREKET_NEDENI,     " +
				"           DI.DIST_DESC ACIKLAMA,          " +
				"           ISNS.DET_CLASS_CODE KIYMETTURU,         " +
				"           MBRS.TITLE UYE,        " +
				"           AIM.MBR_ACC_NO UYE_HESAP,           " +
				"           SA.SUB_ACC_CODE ALT_HESAP,      " +
				"           SA.SUB_ACC_DESC ALT_HESAP_DESC,      " +
				"           MCS.MIC MIC,        " +
				"           ISNS.ISIN_DESC ISIN,         " +
				"           IM.OBJID ISIN_MIC_OID,      " +
				"           SAD.ADD_DEF_CODE EK_TANIM,      " +
				"           NVL(DT.AMOUNT,0) TALEP_ADETI,       " +
				"           DT.EXCH_PRICE_DATE FIYAT_TARIHI,        " +
				"           NVL(DT.EXEC_AMOUNT,0) GERCEKLESEN_ADET,         " +
				"           NVL(DT.TRL_AMOUNT,0) TL_TUTARI,     " +
				"           'REHİN YOK' RT_DETAYI,        " +
				"           DECODE(DI.DIST_REMOVAL_FLAG, 'K', 'KISMİ', 'T', 'TAMAMI') HACIZ_KALDIRMA_DURUMU,  " +
				"           DI.OP_STAT DURUM_KODU,      " +
				"           DT.RELATED_REF_OID OID, " +
				"           ISNS.ISIN ISIN_CODE,       " +
				// " 'YOK' ISTIRAK_DURUMU, " +
				"           NULL PL_LIST_OID, " +
				"           CASE WHEN (SELECT COUNT(DIR.OBJID) FROM DIST_INFO_RELS DIR WHERE DIR.REFERENCE_NO = DL.REFERENCE_NO )>1 " +
				"                THEN 'İŞTİRAKEN HACZEDİLMİŞTİR' ELSE 'YOK' END ISTIRAK_DURUMU  " +
				// " (SELECT SUM (dt2.trl_amount) " +
				// " FROM dist_transactions dt2 " +
				// " WHERE dt2.related_ref_oid = di.objid " +
				// //" and (dt2.trans_reason <> 'SIRKET BIRLESIMI' or
				// dt2.trans_reason is null)" +
				//// " and dt2.dist_list_oid = dl.objid " +
				// " and dt2.op_type = 'G' ) toplam_haciz_tutari " +
				"       FROM            " +
				"           DIST_LISTS DL,          " +
				"           DIST_INFOS DI,          " +
				"           DIST_TRANSACTIONS DT,           " +
				"           MEMBERS MBRS,           " +
				"           ACCS_IN_MBRS AIM,           " +
				"           SEC_ADDITIONAL_DEFS SAD,            " +
				"           ISINS_MICS IM,          " +
				"           ISINS ISNS,             " +
				"           MICS MCS,           " +
				"           SUB_ACCOUNTS SA,            " +
				"           INVESTORS INVS          " +
				"       WHERE           " +
				"           DL.RECORD_STATUS = 'A' " +
				"           AND DI.RECORD_STATUS(+) = 'A' " +
				"           AND DT.RECORD_STATUS = 'A' " +
				" 			AND MBRS.RECORD_STATUS = 'A' " +
				"			AND AIM.RECORD_STATUS = 'A' " +
				"			AND SAD.RECORD_STATUS = 'A' " +
				"			AND IM.RECORD_STATUS = 'A' " +
				"			AND ISNS.RECORD_STATUS = 'A' " +
				" 			AND MCS.RECORD_STATUS = 'A' " +
				"			AND SA.RECORD_STATUS = 'A' " +
				"			AND INVS.RECORD_STATUS = 'A' " +
				// " AND SP.RECORD_STATUS = 'A' " +
				"           AND DL.OBJID=DT.DIST_LIST_OID           " +
				"           AND DT.RELATED_REF_OID=DI.OBJID(+)          " +
				"           AND DI.INV_REGNO_OID=INVS.OBJID             " +
				"           AND DL.FROM_CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID           " +
				"           AND DL.FROM_MBR_ID_OID=AIM.MBR_ID_OID           " +
				"           AND DL.FROM_MBR_ID_OID=MBRS.OBJID           " +
				"           AND DL.FROM_SUB_ACC_ID_OID=SA.OBJID             " +
				"           AND DT.ISIN_MIC_OID=IM.OBJID            " +
				"           AND IM.ISIN_OID=ISNS.OBJID          " +
				"           AND IM.MIC_OID=MCS.OBJID            " +
				"           AND DT.ADD_DEF_CODE_OID=SAD.OBJID           " +
				"           AND DL.PL_LIST_OID IS NULL          " +
				"           AND DT.OP_TYPE IN ('G','C')          ";
		if (bagIn.existsBagKey("MKKSICILNO") && !bagIn.get("MKKSICILNO").toString().equals("")) {
			sqlStr += "       AND INVS.REGISTRY_NO = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("MKKSICILNO").toString());
		}
		if (!distRmvFlag.equals("")) {
			if (distRmvFlag.equals("K")) {
				sqlStr += "       AND (DI.DIST_REMOVAL_FLAG = ? OR DI.DIST_REMOVAL_FLAG IS NULL)   ";
				spOut.put("PARAMS", paramIndex++, "-1", distRmvFlag);
			}
			else if (distRmvFlag.equals("T")) {
				sqlStr += "       AND DI.DIST_REMOVAL_FLAG = ?   ";
				spOut.put("PARAMS", paramIndex++, "-1", distRmvFlag);
			}
		}
		if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
			sqlStr += "       AND MBRS.MBR_ID = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("UYE").toString());
		}
		if (bagIn.existsBagKey("HESAPNO") && !bagIn.get("HESAPNO").toString().equals("")) {
			sqlStr += "       AND AIM.MBR_ACC_NO = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("HESAPNO").toString());
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqlStr += "     AND  (TRUNC(di.notice_date) >= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
		}
		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqlStr += "     AND  (TRUNC(di.notice_date) <= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
		}

		// ************************************************************************************************
		// UNION-4
		// ************************************************************************************************/

		sqlStr += "       UNION ALL           " +
				"       SELECT          ";
		if (!rp226Union6Hint.equals(""))
			sqlStr += rp226Union6Hint;
		sqlStr += "           DECODE(DT.OP_TYPE,'G','GIRIS','C','CIKIS' ) G_C,        " +
				"           DI.MBR_USERCODE USERCODE,       " +
				"           DECODE(DI.DIST_REASON,'A','Haciz','C','İhtiyati Haciz','P','İhtiyati Tedbir(Kıymete Tedbir)','H','İhtiyati Tedbir(Hesaba Tedbir)') ISLEM_TURU,       "
				+
				"           INVS.REGISTRY_NO SICIL,         " +
				"           INVS.FIRST_NAME AD,         " +
				"           INVS.LAST_NAME SOYAD,       " +
				"           INVS.TITLE UNVAN,       " +
				"           DI.EXECUTIVE_OFFICE BILDIREN_KURUM,         " +
				"           DI.TAX_OFFICE BILDIREN_KURUM_KODU, " +
				"           DI.NOTICE_DATE BILDIRIM_TARIHI,     " +
				"           DI.FILE_NO DOSYA_NO,        " +
				"           NVL(DI.CREDIT_AMOUNT,0) HACIZ_TUTARI,       " +
				"           NULL KIYMET_HAREKET,        " +
				"           NULL KH_UYE,        " +
				"           NULL KH_HESAP,      " +
				"           NULL HACIZ_KALDIRMA_NEDENI,     " +
				"           DT.TRANS_REASON HAREKET_NEDENI,     " +
				"           DI.DIST_DESC ACIKLAMA,      " +
				"           ISNS.DET_CLASS_CODE KIYMETTURU,     " +
				"           MBRS.TITLE UYE,        " +
				"           AIM.MBR_ACC_NO UYE_HESAP,           " +
				"           SA.SUB_ACC_CODE ALT_HESAP,      " +
				"           SA.SUB_ACC_DESC ALT_HESAP_DESC,      " +
				"           MCS.MIC MIC,        " +
				"           ISNS.ISIN_DESC ISIN,         " +
				"           IM.OBJID ISIN_MIC_OID,      " +
				"           SAD.ADD_DEF_CODE EK_TANIM,      " +
				"           NVL(DT.AMOUNT,0) TALEP_ADETI,       " +
				"           DT.EXCH_PRICE_DATE FIYAT_TARIHI,        " +
				"           NVL(DT.EXEC_AMOUNT,0) GERCEKLESEN_ADET,         " +
				"           NVL(DT.TRL_AMOUNT,0) TL_TUTARI,     " +
				"           'REHİN VAR' RT_DETAYI,       " +
				"           DECODE(DI.DIST_REMOVAL_FLAG, 'K', 'KISMİ', 'T', 'TAMAMI') HACIZ_KALDIRMA_DURUMU,  " +
				"           DI.OP_STAT DURUM_KODU,      " +
				"           DT.RELATED_REF_OID OID, " +
				"           ISNS.ISIN ISIN_CODE,       " +
				// " 'YOK' ISTIRAK_DURUMU, " +
				"           PL.OBJID PL_LIST_OID, " +
				"           CASE WHEN (SELECT COUNT(DIR.OBJID) FROM DIST_INFO_RELS DIR WHERE DIR.REFERENCE_NO = DL.REFERENCE_NO )>1 " +
				"                THEN 'İŞTİRAKEN HACZEDİLMİŞTİR' ELSE 'YOK' END ISTIRAK_DURUMU " +
				// " (SELECT SUM (dt2.trl_amount) " +
				// " FROM dist_transactions dt2 " +
				// " WHERE dt2.related_ref_oid = di.objid " +
				// " and (dt2.trans_reason <> 'SIRKET BIRLESIMI' or
				// dt2.trans_reason is null)) toplam_haciz_tutari " +
				"       FROM            " +
				"           DIST_LISTS DL,          " +
				"           DIST_INFOS DI,          " +
				"           DIST_TRANSACTIONS DT,           " +
				"           MEMBERS MBRS,           " +
				"           ACCS_IN_MBRS AIM,           " +
				"           SEC_ADDITIONAL_DEFS SAD,            " +
				"           ISINS_MICS IM,          " +
				"           ISINS ISNS,             " +
				"           MICS MCS,           " +
				"           SUB_ACCOUNTS SA,            " +
				"           INVESTORS INVS,         " +
				"           PL_LIST PL,         " +
				"           MEMBERS MBR2, " +
				"			ACCS_IN_MBRS AIM2 " +
				"       WHERE           " +
				"           DL.RECORD_STATUS = 'A' " +
				"           AND DI.RECORD_STATUS(+) = 'A' " +
				"           AND DT.RECORD_STATUS = 'A' " +
				" 			AND MBRS.RECORD_STATUS = 'A' " +
				"			AND AIM.RECORD_STATUS = 'A' " +
				"			AND SAD.RECORD_STATUS = 'A' " +
				"			AND IM.RECORD_STATUS = 'A' " +
				"			AND ISNS.RECORD_STATUS = 'A' " +
				" 			AND MCS.RECORD_STATUS = 'A' " +
				"			AND SA.RECORD_STATUS = 'A' " +
				"			AND INVS.RECORD_STATUS = 'A' " +
				// " AND SP.RECORD_STATUS = 'A' " +
				"           AND PL.RECORD_STATUS = 'A' " +
				"           AND DL.OBJID=DT.DIST_LIST_OID           " +
				"           AND DT.RELATED_REF_OID=DI.OBJID(+)          " +
				"           AND DI.INV_REGNO_OID=INVS.OBJID             " +
				"           AND DL.FROM_CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID           " +
				"           AND DL.FROM_MBR_ID_OID=AIM.MBR_ID_OID           " +
				"           AND DL.FROM_MBR_ID_OID=MBRS.OBJID           " +
				"           AND DL.FROM_SUB_ACC_ID_OID=SA.OBJID             " +
				"           AND DT.ISIN_MIC_OID=IM.OBJID            " +
				"           AND IM.ISIN_OID=ISNS.OBJID          " +
				"           AND IM.MIC_OID=MCS.OBJID            " +
				"           AND DT.ADD_DEF_CODE_OID=SAD.OBJID           " +
				"           AND DL.PL_LIST_OID=PL.OBJID         " +
				// " AND DT.OP_TYPE='G' " +
				"           AND PL.SDR_MBR_ID_OID = MBR2.OBJID    " +
				"           AND PL.SDR_ACC_ID_OID = AIM2.CSD_ACC_ID_OID ";
		if (bagIn.existsBagKey("MKKSICILNO") && !bagIn.get("MKKSICILNO").toString().equals("")) {
			sqlStr += "       AND INVS.REGISTRY_NO = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("MKKSICILNO").toString());
		}
		if (!distRmvFlag.equals("")) {
			if (distRmvFlag.equals("K")) {
				sqlStr += "       AND (DI.DIST_REMOVAL_FLAG = ? OR DI.DIST_REMOVAL_FLAG IS NULL)   ";
				spOut.put("PARAMS", paramIndex++, "-1", distRmvFlag);
			}
			else if (distRmvFlag.equals("T")) {
				sqlStr += "       AND DI.DIST_REMOVAL_FLAG = ?   ";
				spOut.put("PARAMS", paramIndex++, "-1", distRmvFlag);
			}
		}
		if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
			sqlStr += "     AND MBR2.MBR_ID = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("UYE").toString());
		}
		if (bagIn.existsBagKey("HESAPNO") && !bagIn.get("HESAPNO").toString().equals("")) {
			sqlStr += "       AND AIM2.MBR_ACC_NO = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("HESAPNO").toString());
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqlStr += "     AND  (TRUNC(di.notice_date) >= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
		}
		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqlStr += "     AND   (TRUNC(di.notice_date) <= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
		}

		// ************************************************************************************************
		// UNION-5
		// ************************************************************************************************/

		sqlStr += "       UNION ALL           " +
				"       SELECT          ";
		if (!rp226Union8Hint.equals(""))
			sqlStr += rp226Union8Hint;
		sqlStr += "           DECODE(DT.OP_TYPE,'G','GIRIS','C','CIKIS' ) G_C,        " +
				"           DRI.MBR_USERCODE USERCODE,      " +
		        "           DECODE(DRI.RMV_REASON_FLAG,'A','Haciz','C','İhtiyati Haciz','P','İhtiyati Tedbir(Kıymete Tedbir)','H','İhtiyati Tedbir(Hesaba Tedbir)') ISLEM_TURU,      " +
				"           INVS.REGISTRY_NO SICIL,         " +
				"           INVS.FIRST_NAME AD,         " +
				"           INVS.LAST_NAME SOYAD,       " +
				"           INVS.TITLE UNVAN,       " +
				"           DRI.EXECUTIVE_OFFICE BILDIREN_KURUM,        " +
				"           DI.TAX_OFFICE BILDIREN_KURUM_KODU, " +
				"           DRI.NOTICE_DATE BILDIRIM_TARIHI,        " +
				"           DRI.FILE_NO DOSYA_NO,       " +
				"           NVL(NULL,0) HACIZ_TUTARI,       " +
				"           DECODE(DT.IS_SEC_TRANS,'N','Hayır','Y','Evet') KIYMET_HAREKET,         " +
				"           MBRS_2.MBR_ID KH_UYE,       " +
				"           AIM_2.MBR_ACC_NO KH_HESAP,      " +
				"           DECODE (DRI.RMV_REASON_FLAG,'P','Satış Amaçlı','C','Haczin Düşmesi','A','DİĞER') HACIZ_KALDIRMA_NEDENI,     " +
				"           DT.TRANS_REASON HAREKET_NEDENI,     " +
				"           DRI.DIST_REM_COMMENT ACIKLAMA,      " +
				"           ISNS.DET_CLASS_CODE KIYMETTURU,     " +
				"           MBRS.TITLE UYE,        " +
				"           AIM.MBR_ACC_NO UYE_HESAP,           " +
				"           SA.SUB_ACC_CODE ALT_HESAP,      " +
				"           SA.SUB_ACC_DESC ALT_HESAP_DESC,      " +
				"           MCS.MIC MIC,        " +
				"           ISNS.ISIN_DESC ISIN,         " +
				"           NULL ISIN_MIC_OID,      " +
				"           SAD.ADD_DEF_CODE EK_TANIM,      " +
				"           NVL(DT.AMOUNT,0) TALEP_ADETI,       " +
				"           NULL FIYAT_TARIHI,      " +
				"           NVL(DT.EXEC_AMOUNT,0) GERCEKLESEN_ADET,         " +
				"           NVL(DT.TRL_AMOUNT,0) TL_TUTARI,     " +
				"           'REHİN YOK' RT_DETAYI,        " +
				"           DECODE(DRI.DIST_REMOVAL_FLAG, 'K', 'KISMİ', 'T', 'TAMAMI') HACIZ_KALDIRMA_DURUMU,  " +
				"           DRI.OP_STAT DURUM_KODU,         " +
				"           DT.RELATED_REF_OID OID, " +
				"           ISNS.ISIN ISIN_CODE,       " +
				"           NULL PL_LIST_OID, " +
				"           NULL ISTIRAK_DURUMU     " +
				// " (SELECT SUM (dt2.trl_amount) " +
				// " FROM dist_transactions dt2 " +
				// " WHERE dt2.related_ref_oid = dri.objid " +
				// " and (dt2.trans_reason <> 'SIRKET BIRLESIMI' or
				// dt2.trans_reason is null)) toplam_haciz_tutari " +
				"       FROM            " +
				"           DIST_LISTS DL,          " +
				"           DIST_INFOS DI,          " +
				"           DIST_RMV_INFOS DRI,             " +
				"           DIST_TRANSACTIONS DT,           " +
				"           MEMBERS MBRS,           " +
				"           MEMBERS MBRS_2,         " +
				"           ACCS_IN_MBRS AIM_2,             " +
				"           ACCS_IN_MBRS AIM,           " +
				"           SEC_ADDITIONAL_DEFS SAD,            " +
				"           ISINS_MICS IM,          " +
				"           ISINS ISNS,             " +
				"           MICS MCS,           " +
				"           SUB_ACCOUNTS SA,            " +
				"           INVESTORS INVS          " +
				"       WHERE           " +
				"           DL.RECORD_STATUS = 'A' " +
				"           AND DRI.RECORD_STATUS(+) = 'A' " +
				"           AND DI.RECORD_STATUS(+) = 'A' " +
				"           AND DT.RECORD_STATUS = 'A' " +
				" 			AND MBRS.RECORD_STATUS = 'A' " +
				"			AND AIM.RECORD_STATUS = 'A' " +
				"			AND SAD.RECORD_STATUS = 'A' " +
				"			AND IM.RECORD_STATUS = 'A' " +
				"			AND ISNS.RECORD_STATUS = 'A' " +
				" 			AND MCS.RECORD_STATUS = 'A' " +
				"			AND SA.RECORD_STATUS = 'A' " +
				"			AND INVS.RECORD_STATUS = 'A' " +
				"			AND MBRS_2.RECORD_STATUS(+) = 'A' " +
				"           AND AIM_2.RECORD_STATUS(+) = 'A' " +
				"           AND DL.OBJID=DT.DIST_LIST_OID           " +
				"           AND DRI.DIST_INFO_OID=DI.OBJID(+)         " +
				"           AND DT.RELATED_REF_OID=DRI.OBJID(+)         " +
				"           AND DRI.INV_REG_NO_OID=INVS.OBJID           " +
				"           AND DL.FROM_CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID           " +
				"           AND DL.FROM_MBR_ID_OID=AIM.MBR_ID_OID           " +
				"           AND DL.FROM_MBR_ID_OID=MBRS.OBJID           " +
				"           AND DL.FROM_SUB_ACC_ID_OID=SA.OBJID             " +
				"           AND DT.ISIN_MIC_OID=IM.OBJID            " +
				"           AND IM.ISIN_OID=ISNS.OBJID          " +
				"           AND IM.MIC_OID=MCS.OBJID            " +
				"           AND DT.ADD_DEF_CODE_OID=SAD.OBJID           " +
				"           AND DRI.CREDIT_MBR_OID=MBRS_2.OBJID(+)          " +
				"           AND DRI.CREDIT_CSD_ACC_ID_OID=AIM_2.CSD_ACC_ID_OID(+)           " +
				"           AND DL.PL_LIST_OID IS NULL          " +
				"           AND DT.OP_TYPE='C'          ";
		if (bagIn.existsBagKey("MKKSICILNO") && !bagIn.get("MKKSICILNO").toString().equals("")) {
			sqlStr += "       AND INVS.REGISTRY_NO = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("MKKSICILNO").toString());
		}
		if (!distRmvFlag.equals("")) {
			if (distRmvFlag.equals("K")) {
				sqlStr += "       AND (DRI.DIST_REMOVAL_FLAG = ? OR DRI.DIST_REMOVAL_FLAG IS NULL)   ";
				spOut.put("PARAMS", paramIndex++, "-1", distRmvFlag);
			}
			else if (distRmvFlag.equals("T")) {
				sqlStr += "       AND DRI.DIST_REMOVAL_FLAG = ?   ";
				spOut.put("PARAMS", paramIndex++, "-1", distRmvFlag);
			}
		}
		if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
			sqlStr += "       AND MBRS.MBR_ID = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("UYE").toString());
		}
		if (bagIn.existsBagKey("HESAPNO") && !bagIn.get("HESAPNO").toString().equals("")) {
			sqlStr += "       AND AIM.MBR_ACC_NO = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("HESAPNO").toString());
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqlStr += "     AND  (TRUNC(dri.notice_date) >= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
		}
		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqlStr += "     AND  (TRUNC(dri.notice_date) <= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
		}

		// ************************************************************************************************
		// UNION-6
		// ************************************************************************************************/

		sqlStr += "       UNION ALL           " +
				"       SELECT          ";
		if (!rp226Union10Hint.equals(""))
			sqlStr += rp226Union10Hint;
		sqlStr += "           DECODE(DT.OP_TYPE,'G','GIRIS','C','CIKIS' ) G_C,        " +
				"           DRI.MBR_USERCODE USERCODE,      " +
		        "           DECODE(DRI.RMV_REASON_FLAG,'A','Haciz','C','İhtiyati Haciz','P','İhtiyati Tedbir(Kıymete Tedbir)','H','İhtiyati Tedbir(Hesaba Tedbir)') ISLEM_TURU,      " +
				"           INVS.REGISTRY_NO SICIL,         " +
				"           INVS.FIRST_NAME AD,         " +
				"           INVS.LAST_NAME SOYAD,       " +
				"           INVS.TITLE UNVAN,       " +
				"           DRI.EXECUTIVE_OFFICE BILDIREN_KURUM,        " +
				"           DI.TAX_OFFICE BILDIREN_KURUM_KODU, " +
				"           DRI.NOTICE_DATE BILDIRIM_TARIHI,        " +
				"           DRI.FILE_NO DOSYA_NO,       " +
				"           NVL(NULL,0) HACIZ_TUTARI,       " +
				"           DECODE(DT.IS_SEC_TRANS,'N','Hayır','Y','Evet') KIYMET_HAREKET,         " +
				"           MBRS_2.MBR_ID KH_UYE,       " +
				"           AIM_2.MBR_ACC_NO KH_HESAP,      " +
				"           DECODE (DRI.RMV_REASON_FLAG,'P','Satış Amaçlı','C','Haczin Düşmesi','A','DİĞER') HACIZ_KALDIRMA_NEDENI,     " +
				"           DT.TRANS_REASON HAREKET_NEDENI,     " +
				"           DRI.DIST_REM_COMMENT ACIKLAMA,      " +
				"           ISNS.DET_CLASS_CODE KIYMETTURU,     " +
				"           MBRS.TITLE UYE,        " +
				"           AIM.MBR_ACC_NO UYE_HESAP,           " +
				"           SA.SUB_ACC_CODE ALT_HESAP,      " +
				"           SA.SUB_ACC_DESC ALT_HESAP_DESC,      " +
				"           MCS.MIC MIC,        " +
				"           ISNS.ISIN_DESC ISIN,         " +
				"           NULL ISIN_MIC_OID,      " +
				"           SAD.ADD_DEF_CODE EK_TANIM,      " +
				"           NVL(DT.AMOUNT,0) TALEP_ADETI,       " +
				"           NULL FIYAT_TARIHI,      " +
				"           NVL(DT.EXEC_AMOUNT,0) GERCEKLESEN_ADET,         " +
				"           NVL(DT.TRL_AMOUNT,0) TL_TUTARI,     " +
				"           'REHİN VAR' RT_DETAYI,       " +
				"           DECODE(DRI.DIST_REMOVAL_FLAG, 'K', 'KISMİ', 'T', 'TAMAMI') HACIZ_KALDIRMA_DURUMU, " +
				"           DRI.OP_STAT DURUM_KODU,         " +
				"           DT.RELATED_REF_OID OID, " +
				"           ISNS.ISIN ISIN_CODE,       " +
				"           PL.OBJID PL_LIST_OID, " +
				"           NULL ISTIRAK_DURUMU     " +
				// " (SELECT SUM (dt2.trl_amount) " +
				// " FROM dist_transactions dt2 " +
				// " WHERE dt2.related_ref_oid = dri.objid " +
				// " and (dt2.trans_reason <> 'SIRKET BIRLESIMI' or
				// dt2.trans_reason is null)) toplam_haciz_tutari " +
				"       FROM            " +
				"           DIST_LISTS DL,          " +
				"           DIST_INFOS DI,          " +
				"           DIST_RMV_INFOS DRI,             " +
				"           DIST_TRANSACTIONS DT,           " +
				"           MEMBERS MBRS,           " +
				"           ACCS_IN_MBRS AIM,           " +
				"           SEC_ADDITIONAL_DEFS SAD,            " +
				"           ISINS_MICS IM,          " +
				"           ISINS ISNS,             " +
				"           MICS MCS,           " +
				"           SUB_ACCOUNTS SA,            " +
				"           INVESTORS INVS,         " +
				"           PL_LIST PL,         " +
				"           MEMBERS MBRS_2,         " +
				"           ACCS_IN_MBRS AIM_2,         " +
				"           MEMBERS MBR3, 	" +
				"           ACCS_IN_MBRS AIM3 " +
				"       WHERE           " +
				"               DL.RECORD_STATUS = 'A' " +
				"           AND DRI.RECORD_STATUS(+) = 'A' " +
				"           AND DI.RECORD_STATUS(+) = 'A' " +
				"           AND DT.RECORD_STATUS = 'A' " +
				" 			AND MBRS.RECORD_STATUS = 'A' " +
				"			AND AIM.RECORD_STATUS = 'A' " +
				"			AND SAD.RECORD_STATUS = 'A' " +
				"			AND IM.RECORD_STATUS = 'A' " +
				"			AND ISNS.RECORD_STATUS = 'A' " +
				" 	        AND MCS.RECORD_STATUS = 'A' " +
				"			AND SA.RECORD_STATUS = 'A' " +
				"			AND INVS.RECORD_STATUS = 'A' " +
				"			AND MBRS_2.RECORD_STATUS(+) = 'A' " +
				"           AND AIM_2.RECORD_STATUS(+) = 'A' " +
				"			AND PL.RECORD_STATUS = 'A' " +
				"           AND DL.OBJID=DT.DIST_LIST_OID           " +
				"           AND DT.RELATED_REF_OID=DRI.OBJID(+)         " +
				"           AND DRI.DIST_INFO_OID=DI.OBJID(+)         " +
				"           AND DRI.INV_REG_NO_OID=INVS.OBJID           " +
				"           AND DL.FROM_CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID           " +
				"           AND DL.FROM_MBR_ID_OID=AIM.MBR_ID_OID           " +
				"           AND DL.FROM_MBR_ID_OID=MBRS.OBJID           " +
				"           AND DL.FROM_SUB_ACC_ID_OID=SA.OBJID             " +
				"           AND DT.ISIN_MIC_OID=IM.OBJID            " +
				"           AND IM.ISIN_OID=ISNS.OBJID          " +
				"           AND IM.MIC_OID=MCS.OBJID            " +
				"           AND DT.ADD_DEF_CODE_OID=SAD.OBJID           " +
				"           AND DRI.CREDIT_MBR_OID=MBRS_2.OBJID(+)          " +
				"           AND DRI.CREDIT_CSD_ACC_ID_OID=AIM_2.CSD_ACC_ID_OID(+)           " +
				"           AND DL.PL_LIST_OID=PL.OBJID         " +
				"           AND DT.OP_TYPE='C'          " +
				"           AND PL.SDR_MBR_ID_OID = MBR3.OBJID  " +
				"           AND PL.SDR_ACC_ID_OID = AIM3.CSD_ACC_ID_OID ";
		if (bagIn.existsBagKey("MKKSICILNO") && !bagIn.get("MKKSICILNO").toString().equals("")) {
			sqlStr += "       AND INVS.REGISTRY_NO = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("MKKSICILNO").toString());
		}
		if (!distRmvFlag.equals("")) {
			if (distRmvFlag.equals("K")) {
				sqlStr += "       AND (DRI.DIST_REMOVAL_FLAG = ? OR DRI.DIST_REMOVAL_FLAG IS NULL)   ";
				spOut.put("PARAMS", paramIndex++, "-1", distRmvFlag);
			}
			else if (distRmvFlag.equals("T")) {
				sqlStr += "       AND DRI.DIST_REMOVAL_FLAG = ?   ";
				spOut.put("PARAMS", paramIndex++, "-1", distRmvFlag);
			}
		}
		if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
			sqlStr += "     AND MBR3.MBR_ID = ?   ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("UYE").toString());
		}
		if (bagIn.existsBagKey("HESAPNO") && !bagIn.get("HESAPNO").toString().equals("")) {
			sqlStr += "       AND AIM3.MBR_ACC_NO = ?            ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("HESAPNO").toString());
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqlStr += "     AND  (TRUNC(dri.notice_date) >= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
		}
		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqlStr += "     AND  (TRUNC(dri.notice_date) <= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
		}

		sqlStr += "           )  A, SECURITY_PRICES SP, DISTRESS_SECURITY_PRICES DSP         " +
				"           WHERE A.ISIN_MIC_OID = SP.ISIN_MIC_OID(+)   " +
				"     		AND A.ISIN_MIC_OID = DSP.ISIN_MIC_OID(+)   " +
				"			AND A.FIYAT_TARIHI = SP.EXCH_PRICE_DATE(+)   " +
				"			AND A.FIYAT_TARIHI = DSP.EXCH_PRICE_DATE(+) " +
				"           AND SP.RECORD_STATUS(+) = 'A' " +
				"           AND DSP.RECORD_STATUS(+) = 'A'   ";
		String whereStr = "";
		boolean isWhere = true;
		if (bagIn.existsBagKey("GIRISCIKIS") && !bagIn.get("GIRISCIKIS").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       G_C = ?    ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("GIRISCIKIS").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("ISLEMTURU") && !bagIn.get("ISLEMTURU").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       ( ISLEM_TURU = ? OR ISLEM_TURU IS NULL )      ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("ISLEMTURU").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("KIYMETTURU") && !bagIn.get("KIYMETTURU").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       ( KIYMETTURU = ? OR KIYMETTURU IS NULL )        ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("KIYMETTURU").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("MKKSICILNO") && !bagIn.get("MKKSICILNO").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       SICIL = ?       ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("MKKSICILNO").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("ADI") && !bagIn.get("ADI").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       ( AD = ? OR AD IS NULL )        ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("ADI").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("SOYADI") && !bagIn.get("SOYADI").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       ( SOYAD = ? OR SOYAD IS NULL )     ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("SOYADI").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("UNVANI") && !bagIn.get("UNVANI").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       ( UNVAN = ? OR UNVAN IS NULL )     ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("UNVANI").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("DOSYANO") && !bagIn.get("DOSYANO").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       ( DOSYA_NO = ? OR DOSYA_NO IS NULL )    ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("DOSYANO").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("BILDIRENKURUM") && !bagIn.get("BILDIRENKURUM").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       ( BILDIREN_KURUM = ? OR BILDIREN_KURUM IS NULL )  ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("BILDIRENKURUM").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       ( ISIN = ? OR ISIN IS NULL )   ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("ISIN").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       ( MIC = ? OR MIC IS NULL )   ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("MIC").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("EKTANIM") && !bagIn.get("EKTANIM").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       ( EK_TANIM = ? OR EK_TANIM IS NULL )         ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("EKTANIM").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       (TRUNC(BILDIRIM_TARIHI) >= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       (TRUNC(BILDIRIM_TARIHI) <= TO_DATE(?,'YYYYMMDD') ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
			isWhere = true;
		}
		if (bagIn.existsBagKey("ACIKLAMA") && !bagIn.get("ACIKLAMA").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       (ACIKLAMA LIKE ? OR ACIKLAMA IS NULL ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("ACIKLAMA").toString() + "%");
			isWhere = true;
		}
		if (bagIn.existsBagKey("RT_DURUMU") && !bagIn.get("RT_DURUMU").toString().equals("")) {
			if (isWhere)
				whereStr += " AND ";
			else
				whereStr += " WHERE ";
			whereStr += "       (RT_DETAYI LIKE ? OR RT_DETAYI IS NULL ) ";
			spOut.put("PARAMS", paramIndex++, "-1", bagIn.get("RT_DURUMU").toString() + "%");
			isWhere = true;
		}

		sqlStr += whereStr;

		sqlStr += "       ORDER BY            " +
				"           BILDIRIM_TARIHI_SIRALAMA_ICIN,      " +
				"           G_C,        " +
				"           OID,        " +
				"           ISIN,       " +
				"           SICIL,      " +
				"           UYE,        " +
				"           UYE_HESAP,      " +
				"           AD,     " +
				"           SOYAD,      " +
				"           UNVAN       ";

		spOut.put("SQL_STR", sqlStr);

		return spOut;
	}

	public CSBag createReport(SP sqlSP) throws CSException {
		CSBag bagOut = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			String reportName = sqlSP.get("REPORT_NAME").toString();
			String dataSource = sqlSP.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			conn = JdbcUtil.getConnection(dataSource);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSP);
			result = pstmt.executeQuery();
			int row = 0;
			while (result.next()) {
				if (row > reportInfo.getReportDefinition().getMaxScreenRows() + 5) {
					break;
				}
				for (int i = 0; i < reportInfo.getReportFields().size(); i++) {
					ReportField reportField = (ReportField) reportInfo.getReportFields().get(i);
					if (!reportField.getFieldName().equals("REHIN_LEHDARI")) {
						String fieldValue = getFieldValue(result, reportField.getFieldName());
						bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), fieldValue);
					}
				}
				if (bagOut.get("CORE_DATA", row, "PL_LIST_OID").toString() != null
						&& !bagOut.get("CORE_DATA", row, "PL_LIST_OID").toString().equals("")) {
					SP tmp = new SP();
					tmp.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);
					tmp.put("PL_LIST_OID", bagOut.get("CORE_DATA", row, "PL_LIST_OID").toString());
					tmp = ServiceExecuter.executeInNewTx(tmp);
					if (tmp.existsAndNotBlank("PL_RCV_ACCOUNT")) {
						SP temp = new SP();
						temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
						temp.put("ACC_OID", tmp.getAsString("PL_RCV_ACCOUNT"));
						temp = ServiceExecuter.executeInNewTx(temp);
						StringBuilder lehdar = new StringBuilder();
						for (int k = 0; k < temp.getSize("LIST"); k++)
							lehdar.append(temp.getAsString("LIST", k, "FIRST_NAME") + " " + temp.getAsString("LIST", k, "LAST_NAME") + " " +
									temp.getAsString("LIST", k, "TITLE") + "-");
						if (!lehdar.toString().equals(""))
							bagOut.put("CORE_DATA", row, "REHIN_LEHDARI", lehdar.toString().substring(0, lehdar.toString().length() - 1));
						else
							bagOut.put("CORE_DATA", row, "REHIN_LEHDARI", "");
					}
				}
				else
					bagOut.put("CORE_DATA", row, "REHIN_LEHDARI", "");
				
				row++;
			}
			bagOut.put("REPORT_COUNT", String.valueOf(row));
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return bagOut;
	}

	// MKK_HC_RP226_CREATE_ZIP_FILES
	@MksService(serviceName = MksServiceEnum.MKK_HC_RP226_CREATE_ZIP_FILES)
	public SP RP226_createZipFiles(SP spIn) throws CSException {
		SP spOut = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String sqlStr = "";
		try {
			String reportName = spIn.get("REPORT_NAME").toString();
			String dataSource = spIn.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			conn = JdbcUtil.getConnection(dataSource);
			sqlStr = spIn.existsAndNotEmpty("SQL_STR") ? spIn.getAsString("SQL_STR") : "";
			pstmt = JdbcUtil.prepareStatement(conn, spIn);
			result = pstmt.executeQuery();
			int row = 0;
			while (result.next()) {

				for (int i = 0; i < reportInfo.getReportFields().size(); i++) {
					ReportField reportField = (ReportField) reportInfo.getReportFields().get(i);
					if (!reportField.getFieldName().equals("REHIN_LEHDARI")) {
						String fieldValue = getFieldValue(result, reportField.getFieldName());
						spOut.put("CORE_DATA", row, reportField.getFieldTitle(), fieldValue);
					}
				}
				if (spOut.existsAndNotBlank("CORE_DATA", row, "PL_LIST_OID")) {
					SP tmp = new SP();
					tmp.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);
					tmp.put("PL_LIST_OID", spOut.getAsString("CORE_DATA", row, "PL_LIST_OID"));
					tmp = ServiceExecuter.executeInNewTx(tmp);
					if (tmp.existsKey("PL_RCV_ACCOUNT") && tmp.getAsString("PL_RCV_ACCOUNT") != null &&
							!tmp.getAsString("PL_RCV_ACCOUNT").equals("")) {
						SP temp = new SP();
						temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
						temp.put("ACC_OID", tmp.getAsString("PL_RCV_ACCOUNT"));
						temp = ServiceExecuter.executeInNewTx(temp);
						StringBuilder lehdar = new StringBuilder();
						for (int k = 0; k < temp.getSize("LIST"); k++)
							lehdar.append(temp.getAsString("LIST", k, "FIRST_NAME") + " " + temp.getAsString("LIST", k, "LAST_NAME") + " " +
									temp.getAsString("LIST", k, "TITLE") + "-");
						if (!lehdar.toString().equals(""))
							spOut.put("CORE_DATA", row, "REHIN_LEHDARI", lehdar.toString().substring(0, lehdar.toString().length() - 1));
					}
				}
				else
					spOut.put("CORE_DATA", row, "REHIN_LEHDARI", "");
				row++;
			}
			spOut.put("REPORT_COUNT", String.valueOf(row));
			spOut.put("SQL_STR", sqlStr);
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return spOut;
	}
}