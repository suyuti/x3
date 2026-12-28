/*
 * Created on 30.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.ksp.core.util.SPUtil;

/**
 * Java class to produce the report SQL for RP088 report.
 * 
 * @author bzkaracol
 *
 */
@Component(name = MksComponent.Instruction)
public class RP132 extends AbstractReport {
	private static String[] COLUMNS = { "UYE_KODU", "UYE_UNVANI", "CSD_ACC_ID_OID", "MBR_ID_OID", "HESAP", "BAKIYE_TARIHI", "BAKIYE", "BAKIYE_STR",
			"DEVIR_BAKIYESI", "DEVIR_BAKIYESI_STR", "HAREKET_ADEDI", "HAREKET_ADEDI_STR", "HAREKET_YONU", "HAREKET_TARIHI", "HAREKET_SAATI",
			"ISIN_MIC_OID", "MIC",
			"ISIN", "ISIN_ACIKLAMA", "ADD_DEF_CODE_OID", "EK_TANIM_KOD", "EK_TANIM_ACIKLAMA", "TALIMAT_KODU", "TALIMAT_ACIKLAMASI",
			"GONDEREN_KURUM_KODU",
			"GONDEREN_HESAP_NO", "GONDEREN_ALT_HESAP_NO", "ALAN_KURUM_KODU", "ALAN_HESAP_NO", "ALAN_ALT_HESAP_NO", "SICIL_NO", "AD_SOYAD_UNVAN",
			"ORTAK_SAYISI",
			"ORTAKLAR", "HESABIN_NITELIGI", "HESABIN_DURUMU", "ISLEM_SONU_BAKIYE", "ISLEM_SONU_BAKIYE_STR", "TARIH_2" };

	public static CSBag createReportSp(SP sqlSP) throws CSException {
		SP spOldTrx = new SP();
		SP spDaily = new SP();
		SP spOut = new SP();
		int oldIndex = 0;
		CSBag outBag = new CSBag();
		try {
			String TARIH_2 = sqlSP.getAsString("DATE_2");
			String TARIH_1 = sqlSP.getAsString("DATE_1");
			boolean isReportDaily = (TARIH_1.equals(TARIH_2) && TARIH_1.equals(new MKKDateTime(true).toDateString())) ? true : false;
			boolean lastDayToday = TARIH_2.equals(new MKKDateTime(true).toDateString()) ? true : false;

			if (!isReportDaily) {
				spOldTrx.putAll(sqlSP);
				if (lastDayToday)
					spOldTrx.put("DATE_2", MKKDateTimeUtil.addDays(new MKKDateTime(TARIH_2), -1).toString());
				spOldTrx.put("TARIH_2", TARIH_2);
				spOldTrx.setServiceName(MksServiceEnum.INSTRUCTION_RP132_GET_OLD_TRX);
				spOldTrx = ServiceExecuter.executeInNewTx(spOldTrx);
				spOut.putAll(spOldTrx);
				oldIndex = spOut.getSize("CORE_DATA");
				outBag.put("KAYIT_SAYISI", oldIndex);
			}
			if (isReportDaily || lastDayToday) {
				spDaily.setServiceName(MksServiceEnum.INSTRUCTION_RP132_GET_DAILY_TRX);
				spDaily.putAll(sqlSP);
				spDaily.put("INDEX", oldIndex);
				spDaily = ServiceExecuter.executeInNewTx(spDaily);
				spOut.putAll(spDaily);
				if (spDaily.existsKey("KAYIT_SAYISI"))
					outBag.put("KAYIT_SAYISI", spDaily.getAsString("KAYIT_SAYISI"));

			}

			if (isReportDaily)
				outBag = SPUtil.copySPIntoCSBag(spOut);
			else {
				Map dataMap = new HashMap();
				String sortingFields = "";
				for (int i = 0; i < spOut.getSize("CORE_DATA"); i++) {
					Object[] row = new Object[COLUMNS.length];
					for (int j = 0; j < COLUMNS.length; j++) {
						row[j] = spOut.get("CORE_DATA", i, COLUMNS[j]);
					}
					sortingFields = spOut.getAsString("CORE_DATA", i, "UYE_KODU") + "#" +
							spOut.getAsString("CORE_DATA", i, "HESAP") + "#" +
							spOut.getAsString("CORE_DATA", i, "MIC") + "#" +
							spOut.getAsString("CORE_DATA", i, "ISIN") + "#" +
							spOut.getAsString("CORE_DATA", i, "EK_TANIM_KOD") + "#" +
							spOut.getAsString("CORE_DATA", i, "TRANSACTION_ID");

					dataMap.put(sortingFields, row);
				}
				Map sortedMap = new TreeMap(dataMap);
				Object[] list = sortedMap.keySet().toArray();

				int index = 0;
				String oncekiUyeKodu = "";
				String oncekiHesap = "";
				String oncekiSicil = "";
				String oncekiIsin = "";
				String oncekiEkTanim = "";
				for (int i = 0; i < list.length; i++) {
					Object[] record = (Object[]) sortedMap.get(list[i]);
					for (int j = 0; j < COLUMNS.length; j++) {
						if (j == 9 && oncekiUyeKodu.equals(record[0].toString()) &&
								oncekiHesap.equals(record[4].toString()) &&
								oncekiSicil.equals(record[30].toString()) &&
								oncekiIsin.equals(record[17].toString()) &&
								oncekiEkTanim.equals(record[20].toString()))
							outBag.put("CORE_DATA", index, COLUMNS[j], "");
						else
							outBag.put("CORE_DATA", index, COLUMNS[j], record[j].toString());

					}
					oncekiUyeKodu = outBag.get("CORE_DATA", index, COLUMNS[0]).toString();
					oncekiHesap = outBag.get("CORE_DATA", index, COLUMNS[4]).toString();
					oncekiSicil = outBag.get("CORE_DATA", index, COLUMNS[30]).toString();
					oncekiIsin = outBag.get("CORE_DATA", index, COLUMNS[17]).toString();
					oncekiEkTanim = outBag.get("CORE_DATA", index, COLUMNS[20]).toString();
					index++;
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}

	@MksService(serviceName = MksServiceEnum.INSTRUCTION_RP132_GET_OLD_TRX)
	public SP getOldTrx(SP spIn) throws KSPException {
		SP spout = new SP();

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			int index = 0;
			String tarih2 = spIn.getAsString("DATE_2");

			String registryNo = spIn.getAsString("REGISTRY_NO");

			String sqlHint1 = "/**/";
			String sqlHint2 = "/**/";
			sqlHint1 = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP132_OLD_HINT1", "/**/").getKeyValue();
			sqlHint2 = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP132_OLD_HINT2", "/**/").getKeyValue();

			StringBuilder str = new StringBuilder();
			ArrayList params = new ArrayList();

			str.append(" SELECT  ");
			str.append(" UYE, UYE_UNVANI, MBR_ID_OID, CSD_ACC_ID_OID, HESAP, TO_CHAR(BAL_TARIH,'DD/MM/YYYY') BAL_TARIH, BAKIYE, ");
			str.append("        BASLANGIC_BAKIYE, HAREKET_ADEDI, GIRIS_CIKIS_FLAG, TO_CHAR(HAREKET_TARIHI,'DD/MM/YYYY') HAREKET_TARIHI, ");
			str.append("        NVL (HAREKET_SAATI, ' ') HAREKET_SAATI, MIC, ISIN, ISIN_ACIKLAMA, ");
			str.append("        ADD_DEF_CODE_OID, EK_TANIM, EK_TANIM_ACIKLAMA, ");
			str.append("        NVL (TALIMAT_KODU, ' ') TALIMAT_KODU, ");
			str.append("        NVL (TALIMAT_ACIKLAMASI, ' ') TALIMAT_ACIKLAMASI, ");
			str.append("        NVL (GONDEREN_KURUM_KODU, ' ') GONDEREN_KURUM_KODU, ");
			str.append("        NVL (GONDEREN_HESAP_NO, ' ') GONDEREN_HESAP_NO, ");
			str.append("        NVL (GONDEREN_ALT_HESAP_NO, ' ') GONDEREN_ALT_HESAP_NO, ");
			str.append("        NVL (ALAN_KURUM_KODU, ' ') ALAN_KURUM_KODU, ");
			str.append("        NVL (ALAN_HESAP_NO, ' ') ALAN_HESAP_NO, ");
			str.append("        NVL (ALAN_ALT_HESAP_NO, ' ') ALAN_ALT_HESAP_NO, ");
			str.append("        DECODE (HESABIN_NITELIGI, ");
			str.append("                'I', 'TEKIL', ");
			str.append("                'J', 'ORTAK', ");
			str.append("                ' ' ");
			str.append("               ) HESABIN_NITELIGI, ");
			str.append("        DECODE (HESABIN_DURUMU, ");
			str.append("                'A', 'AKTIF', ");
			str.append("                'P', 'PASIF', ");
			str.append("                'S', 'ÜYEDE GEÇICI ISLEM YAPAMAZ', ");
			str.append("                ' ' ");
			str.append("               ) HESABIN_DURUMU, ");
			str.append("        ISLEM_SONU_BAKIYE, ISIN_MIC_OID ,LPAD(NVL(TALIMAT_NO,0),15,'0') TALIMAT_NO ");
			str.append(" FROM  ");
			str.append(" ( ");
			str.append(" (SELECT DISTINCT * FROM ( ");
			str.append(" 	   SELECT   ");
			str.append(sqlHint1);
			str.append(" 	   T.TRANSACTION_OID,T.TRANSACTION_ID TALIMAT_NO, M.MBR_OID MBR_ID_OID, M.MBR_ID UYE, M.MBR_TITLE UYE_UNVANI, ");
			str.append("        A1.ACC_OID CSD_ACC_ID_OID, A1.MBR_ACC_NO HESAP, ");
			str.append("        IM.ISIN_MIC_OID ISIN_MIC_OID, IM.MIC MIC, IM.ISIN_OID ISIN_OID, ");
			str.append("        IM.ISIN ISIN, IM.ISIN_DESC ISIN_ACIKLAMA, IM.IVR_CODE IVR_CODE, ");
			str.append("        SAD.ADD_DEF_OID ADD_DEF_CODE_OID, SAD.ADD_DEF_CODE EK_TANIM, ");
			str.append("        SAD.ADD_DEF_DESC EK_TANIM_ACIKLAMA, ");
			str.append("        TO_DATE (T.DATE_OID, 'yyyymmdd') BAL_TARIH, ");
			str.append(
					"        ROUND(NVL((SELECT SUM(BALANCE_ACC) FROM VERA.BALANCES_ACC WHERE TO_DATE(DATE_OID,'yyyymmdd')+1=TO_DATE(T.DATE_OID,'yyyymmdd') ");
			str.append(
					" 	   AND ACC_OID=A1.ACC_OID AND ISIN_MIC_OID=IM.ISIN_MIC_OID AND ADD_DEF_OID=SAD.ADD_DEF_OID GROUP BY T.DATE_OID,ACC_OID,ISIN_MIC_OID,ADD_DEF_OID),0),3)  ");
			str.append(" 	   BASLANGIC_BAKIYE, ");
			str.append(
					"        NVL((SELECT SUM(BALANCE_ACC) FROM VERA.BALANCES_ACC WHERE TO_DATE(DATE_OID,'yyyymmdd')+1=TO_DATE(T.DATE_OID,'yyyymmdd') ");
			str.append(
					" 	   AND ACC_OID=A1.ACC_OID AND ISIN_MIC_OID=IM.ISIN_MIC_OID AND ADD_DEF_OID=SAD.ADD_DEF_OID GROUP BY T.DATE_OID,ACC_OID,ISIN_MIC_OID,ADD_DEF_OID),0)+ ");
			str.append(
					"        SUM(DECODE (TRANS_DIRECTION_01,1,TRNS_AMOUNT,-TRNS_AMOUNT)) OVER (PARTITION BY T.DATE_OID,A1.MBR_ID,A1.MBR_ACC_NO,IM.MIC,IM.ISIN,SAD.ADD_DEF_CODE) ");
			str.append("        BAKIYE, ");
			str.append(
					" 	   CASE WHEN TRANS_DIRECTION_01 = -1 THEN DECODE(A1.ACC_OID,'X', NULL, A1.MBR_ID) ELSE DECODE(A2.ACC_OID,'X', NULL,A2.MBR_ID) END ");
			str.append(" 	   GONDEREN_KURUM_KODU, ");
			str.append(
					" 	   CASE WHEN TRANS_DIRECTION_01 = -1 THEN DECODE(A1.ACC_OID,'X', NULL, A1.MBR_ACC_NO) ELSE DECODE(A2.ACC_OID,'X', NULL,A2.MBR_ACC_NO) END ");
			str.append(" 	   GONDEREN_HESAP_NO, ");
			str.append(
					" 	   CASE WHEN TRANS_DIRECTION_01 = -1 THEN DECODE(A1.ACC_OID,'X', NULL, T.SUB_ACC_CODE) ELSE DECODE(A2.ACC_OID,'X', NULL,T.FROM_TO_SUB_ACC_CODE) END  ");
			str.append(" 	   GONDEREN_ALT_HESAP_NO, ");
			str.append(
					" 	   CASE WHEN TRANS_DIRECTION_01 = -1 THEN DECODE(A2.ACC_OID,'X', NULL, A2.MBR_ID) ELSE DECODE(A1.ACC_OID,'X', NULL,A1.MBR_ID) END  ");
			str.append(" 	   ALAN_KURUM_KODU, ");
			str.append(
					" 	   CASE WHEN TRANS_DIRECTION_01 = -1 THEN DECODE(A2.ACC_OID,'X', NULL, A2.MBR_ACC_NO) ELSE DECODE(A1.ACC_OID,'X', NULL,A1.MBR_ACC_NO) END  ");
			str.append(" 	   ALAN_HESAP_NO, ");
			str.append(
					" 	   CASE WHEN TRANS_DIRECTION_01 = -1 THEN DECODE(A2.ACC_OID,'X', NULL, T.FROM_TO_SUB_ACC_CODE) ELSE DECODE(A1.ACC_OID,'X', NULL,T.SUB_ACC_CODE) END  ");
			str.append(" 	   ALAN_ALT_HESAP_NO, ");
			str.append(" 	   I.INST_CODE TALIMAT_KODU, ");
			str.append(" 	   I.INST_CODE_DESC TALIMAT_ACIKLAMASI, ");
			str.append(" 	   TO_DATE (T.DATE_OID, 'yyyymmdd') HAREKET_TARIHI, ");
			str.append(
					"        SUBSTR(T.TRANSACTION_TIME,1,2)||':'||SUBSTR(T.TRANSACTION_TIME,3,2)||':'||SUBSTR(T.TRANSACTION_TIME,5,2) HAREKET_SAATI, ");
			str.append(" 	   TO_DATE(PROCESS_DATE) VALOR_TARIHI, ");
			str.append(" 	   CASE WHEN IN_ACC_FLG = 'Y' THEN T.TRNS_AMOUNT ELSE (T.TRNS_AMOUNT*TRANS_DIRECTION_01) END  ");
			str.append(" 	   HAREKET_ADEDI, ");
			str.append(" 	   CASE WHEN IN_ACC_FLG = 'Y' THEN 0 ELSE TRANS_DIRECTION_01 END   ");
			str.append(" 	   GIRIS_CIKIS_FLAG, ");
			str.append("       A1.ACC_JOINT HESABIN_NITELIGI, ");
			str.append("       A1.ACC_OP_STAT HESABIN_DURUMU, ");
			str.append(
					"        ROUND(SUM(DECODE (TRANS_DIRECTION_01,1,TRNS_AMOUNT,-TRNS_AMOUNT)) OVER (PARTITION BY T.DATE_OID,A1.MBR_ID,A1.MBR_ACC_NO,IM.MIC,IM.ISIN,SAD.ADD_DEF_CODE ORDER BY TRANSACTION_TIME,DECODE(IN_ACC_FLG,'Y',' ',ORDER_PRIORITY),CASE WHEN IN_ACC_FLG = 'Y' THEN T.TRNS_AMOUNT ELSE (T.TRNS_AMOUNT*TRANS_DIRECTION_01) END,DECODE(IN_ACC_FLG,'Y',' ',ROWNUM) )+ ");
			str.append(
					"        NVL((SELECT SUM(BALANCE_ACC) FROM VERA.BALANCES_ACC WHERE TO_DATE(DATE_OID,'yyyymmdd')+1=TO_DATE(T.DATE_OID,'yyyymmdd') AND ACC_OID=A1.ACC_OID AND ISIN_MIC_OID=IM.ISIN_MIC_OID AND ADD_DEF_OID=SAD.ADD_DEF_OID GROUP BY T.DATE_OID,ACC_OID,ISIN_MIC_OID,ADD_DEF_OID),0) ,3) ");
			str.append(" 	   ISLEM_SONU_BAKIYE ");
			str.append("   FROM VERA.TRANS_EKSTRE T,  ");
			str.append("        VERA.ACCOUNTS A1, ");
			str.append("        VERA.ACCOUNTS A2, ");
			str.append("        VERA.ISINS_MICS IM, ");
			str.append(" 	   VERA.MEMBERS M, ");
			str.append("        VERA.SEC_ADDITIONAL_DEFS SAD, ");
			str.append(" 	   VERA.INST_CODES I ");
			str.append("  WHERE A1.RECORD_STATUS = 'A' ");
			str.append("    AND A2.RECORD_STATUS = 'A' ");
			str.append("    AND T.RECORD_STATUS = 'A' ");
			str.append("    AND IM.RECORD_STATUS = 'A' ");
			str.append("    AND SAD.RECORD_STATUS = 'A' ");
			str.append("    AND M.RECORD_STATUS = 'A' ");
			str.append("    AND I.RECORD_STATUS = 'A' ");
			str.append("    AND I.INST_CODE_OID = T.INST_CODE_OID ");
			str.append("    AND M.MBR_OID = T.MBR_OID ");
			str.append("    AND NVL(TRANSACTION_STAT,'X') <> 'I' ");
			str.append("    AND IM.ISIN_MIC_OID = T.ISIN_MIC_OID ");
			str.append("    AND SAD.ADD_DEF_OID = T.ADD_DEF_OID ");
			str.append("    AND T.ACC_OID = A1.ACC_OID ");
			str.append("    AND T.FROM_TO_ACC_OID = A2.ACC_OID ");

			str.append("    AND T.DATE_OID BETWEEN  ?  AND  ?  ");
			params.add(spIn.get("DATE_1").toString());
			params.add(spIn.get("DATE_2").toString());

			if (spIn.existsAndNotEmpty("MBR_ID")) {
				str.append("    AND A1.MBR_ID = ? ");
				params.add(spIn.get("MBR_ID").toString());
			}
			if (spIn.existsAndNotEmpty("MBR_ACC_NO")) {
				str.append("    AND A1.MBR_ACC_NO = ? ");
				params.add(spIn.get("MBR_ACC_NO").toString());
			}

			if (spIn.existsAndNotEmpty("MIC")) {
				str.append("    AND IM.MIC = ?  ");
				params.add(spIn.get("MIC").toString());
			}

			if (spIn.existsAndNotEmpty("REGISTRY_NO")) {
				str.append(
						"    AND A1.ACC_OID in (select ACC_OID from VERA.ACCOUNT_IDENTITIES where REGISTRY_NO = to_number(?)  and RECORD_STATUS='A') ");
				params.add(spIn.get("REGISTRY_NO").toString());
			}

			if (spIn.existsAndNotEmpty("ISIN_1")) {
				str.append("    AND IM.ISIN = ?  ");
				params.add(spIn.get("ISIN_1").toString());
			}

			if (spIn.existsAndNotEmpty("ADD_DEF_CODE_1")) {
				str.append("    AND SAD.ADD_DEF_CODE >= ?  ");
				params.add(spIn.get("ADD_DEF_CODE_1").toString());
			}

			if (spIn.existsAndNotEmpty("ADD_DEF_CODE_2")) {
				str.append("    AND SAD.ADD_DEF_CODE <= ?   ");
				params.add(spIn.get("ADD_DEF_CODE_2").toString());
			}

			str.append("    ) ");
			str.append(" ) ");
			str.append(" UNION ");
			str.append(" (SELECT ");
			str.append(sqlHint2);
			str.append("  NULL TRANSACTION_OID, NULL TALIMAT_NO, M.MBR_OID MBR_OID, M.MBR_ID UYE, M.MBR_TITLE UYE_UNVANI, ");
			str.append("           A.ACC_OID CSD_ACC_ID_OID, A.MBR_ACC_NO HESAP, ");
			str.append("           IM.ISIN_MIC_OID ISIN_MIC_OID, IM.MIC MIC, IM.ISIN_OID ISIN_OID, ");
			str.append("           IM.ISIN ISIN, IM.ISIN_DESC ISIN_ACIKLAMA, IM.IVR_CODE IVR_CODE, ");
			str.append("           SAD.ADD_DEF_OID ADD_DEF_CODE_OID, SAD.ADD_DEF_CODE EK_TANIM, ");
			str.append("           SAD.ADD_DEF_DESC EK_TANIM_ACIKLAMA, ");
			str.append("           TO_DATE ( ? , 'yyyymmdd') BAL_TARIH, ");
			params.add(spIn.get("DATE_1").toString());

			str.append("           ROUND(SUM (B.BALANCE_ACC),3) BASLANGIC_BAKIYE, ");
			str.append("           NULL BAKIYE, NULL GONDEREN_KURUM_KODU, NULL GONDEREN_HESAP_NO, ");
			str.append("           NULL GONDEREN_ALT_HESAP_NO, NULL ALAN_KURUM_KODU, ");
			str.append("           NULL ALAN_HESAP_NO, NULL ALAN_ALT_HESAP_NO, NULL TALIMAT_KODU, NULL TALIMAT_ACIKLAMASI, ");
			str.append("           NULL HAREKET_TARIHI, NULL HAREKET_SAATI, NULL VALOR_TARIHI, ");
			str.append("           NULL HAREKET_ADEDI, NULL GIRIS_CIKIS_FLAG, NULL HESABIN_NITELIGI, ");
			str.append("           NULL HESABIN_DURUMU, NULL ISLEM_SONU_BAKIYE ");
			str.append("      FROM VERA.BALANCES_ACC B, ");
			str.append("           VERA.ACCOUNTS A, ");
			str.append("           VERA.TRANS_EKSTRE D, ");
			str.append("           VERA.ISINS_MICS IM, ");
			str.append("           VERA.SEC_ADDITIONAL_DEFS SAD, ");
			str.append("           VERA.MEMBERS M ");
			str.append("     WHERE D.ACC_OID(+) = B.ACC_OID ");
			str.append("       AND D.ISIN_MIC_OID(+) = B.ISIN_MIC_OID ");
			str.append("       AND D.ADD_DEF_OID(+) = B.ADD_DEF_OID ");
			str.append("       AND D.DATE_OID IS NULL ");
			str.append("       AND IM.ISIN_MIC_OID = B.ISIN_MIC_OID ");
			str.append("       AND SAD.ADD_DEF_OID = B.ADD_DEF_OID ");
			str.append("       AND B.ACC_OID = A.ACC_OID ");
			str.append(" 	  AND M.MBR_OID=B.MBR_OID ");
			str.append("       AND M.RECORD_STATUS = 'A' ");
			str.append("       AND SAD.RECORD_STATUS = 'A' ");
			str.append("       AND A.RECORD_STATUS = 'A' ");
			str.append("       AND IM.RECORD_STATUS = 'A' ");

			str.append("       AND D.DATE_OID(+) BETWEEN  ?  AND  ? ");
			params.add(spIn.get("DATE_1").toString());
			params.add(spIn.get("DATE_2").toString());

			str.append("       AND B.DATE_OID = TO_NUMBER (TO_CHAR (TO_DATE ( ? , 'yyyymmdd') - 1,'yyyymmdd')) ");
			params.add(spIn.get("DATE_1").toString());

			if (spIn.existsAndNotEmpty("MBR_ID")) {
				str.append("    AND A.MBR_ID = ? ");
				params.add(spIn.get("MBR_ID").toString());
			}

			if (spIn.existsAndNotEmpty("MBR_ACC_NO")) {
				str.append("    AND A.MBR_ACC_NO = ? ");
				params.add(spIn.get("MBR_ACC_NO").toString());
			}

			if (spIn.existsAndNotEmpty("REGISTRY_NO")) {
				str.append(
						"    AND A.ACC_OID in (select ACC_OID from VERA.ACCOUNT_IDENTITIES where REGISTRY_NO = to_number(?) and RECORD_STATUS='A') ");
				params.add(spIn.get("REGISTRY_NO").toString());
			}

			if (spIn.existsAndNotEmpty("MIC")) {
				str.append("    AND IM.MIC = ?  ");
				params.add(spIn.get("MIC").toString());
			}

			if (spIn.existsAndNotEmpty("ISIN_1")) {
				str.append("    AND IM.ISIN = ?  ");
				params.add(spIn.get("ISIN_1").toString());
			}

			if (spIn.existsAndNotEmpty("ADD_DEF_CODE_1")) {
				str.append("    AND SAD.ADD_DEF_CODE >= ?  ");
				params.add(spIn.get("ADD_DEF_CODE_1").toString());
			}

			if (spIn.existsAndNotEmpty("ADD_DEF_CODE_2")) {
				str.append("    AND SAD.ADD_DEF_CODE <= ?   ");
				params.add(spIn.get("ADD_DEF_CODE_2").toString());
			}

			str.append("  GROUP BY M.MBR_OID, ");
			str.append("           M.MBR_ID, ");
			str.append(" 		  M.MBR_TITLE, ");
			str.append("           A.ACC_OID, ");
			str.append("           A.MBR_ACC_NO, ");
			str.append("           IM.ISIN_MIC_OID, ");
			str.append("           IM.MIC, ");
			str.append("           IM.ISIN_OID, ");
			str.append("           IM.ISIN, ");
			str.append("           IM.ISIN_DESC, ");
			str.append("           IM.IVR_CODE, ");
			str.append("           SAD.ADD_DEF_OID, ");
			str.append("           SAD.ADD_DEF_CODE, ");
			str.append("           SAD.ADD_DEF_DESC) ");
			str.append(" ) ");
			str.append(" ORDER BY ");
			str.append(" UYE, ");
			str.append(" HESAP, ");
			str.append(" ISIN, ");
			str.append(" MIC, ");
			str.append(" EK_TANIM, ");
			str.append(" BAL_TARIH, ");
			str.append(" HAREKET_SAATI ");

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);
			pstmt = conn.prepareStatement(str.toString());

			for (int i = 0; i < params.size(); i++) {
				pstmt.setString(i + 1, params.get(i).toString());
			}

			if (CacheUtil.getGeneralParamValue(KSPConstants.MAX_ZIP_QUERY_SIZE_ENABLED, "1").equals("1") && spIn.existsKey("REPORT_NAME")) {
				String reportName = spIn.get("REPORT_NAME").toString();
				ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
				if (!spIn.existsKey("IS_ONLINE") && reportInfo.getReportDefinition().getMaxZipQuerySize() != null) {
					pstmt.setMaxRows(reportInfo.getReportDefinition().getMaxZipQuerySize());
				}
			}

			result = pstmt.executeQuery();

			String ortaklar = "";
			int ortakSayisi = 0;
			String sicilNo = "";
			String adSoyadUnvan = "";

			String oncekiCsdAccIdOid = "";
			String csdAccIdOid = "";

			while (result.next()) {
				spout.put("CORE_DATA", index, "UYE_KODU", result.getString(1));
				spout.put("CORE_DATA", index, "UYE_UNVANI", result.getString(2));
				spout.put("CORE_DATA", index, "MBR_ID_OID", result.getString(3));
				csdAccIdOid = result.getString(4);
				spout.put("CORE_DATA", index, "CSD_ACC_ID_OID", csdAccIdOid);
				spout.put("CORE_DATA", index, "HESAP", result.getString(5));
				spout.put("CORE_DATA", index, "BAKIYE_TARIHI", result.getString(6));
				spout.put("CORE_DATA", index, "BAKIYE", result.getString(7));
				spout.put("CORE_DATA", index, "BAKIYE_STR", BigDecimalFormatter.getInstance().getTRFormattedValue(result.getString(7), 3));
				spout.put("CORE_DATA", index, "DEVIR_BAKIYESI", result.getString(8));
				spout.put("CORE_DATA", index, "DEVIR_BAKIYESI_STR", BigDecimalFormatter.getInstance().getTRFormattedValue(result.getString(8), 3));
				spout.put("CORE_DATA", index, "HAREKET_ADEDI", result.getString(9));
				spout.put("CORE_DATA", index, "HAREKET_ADEDI_STR", BigDecimalFormatter.getInstance().getTRFormattedValue(result.getString(9), 3));
				if (null == result.getString(10))
					spout.put("CORE_DATA", index, "HAREKET_YONU", "");
				else
					spout.put("CORE_DATA", index, "HAREKET_YONU", result.getString(10));
				if (null == result.getString(11))
					spout.put("CORE_DATA", index, "HAREKET_TARIHI", "");
				else
					spout.put("CORE_DATA", index, "HAREKET_TARIHI", result.getString(11));
				spout.put("CORE_DATA", index, "HAREKET_SAATI", result.getString(12));
				spout.put("CORE_DATA", index, "MIC", result.getString(13));
				spout.put("CORE_DATA", index, "ISIN", result.getString(14));
				spout.put("CORE_DATA", index, "ISIN_ACIKLAMA", result.getString(15));
				spout.put("CORE_DATA", index, "ADD_DEF_CODE_OID", result.getString(16));
				spout.put("CORE_DATA", index, "EK_TANIM_KOD", result.getString(17));
				spout.put("CORE_DATA", index, "EK_TANIM_ACIKLAMA", result.getString(18));
				spout.put("CORE_DATA", index, "TALIMAT_KODU", result.getString(19));
				spout.put("CORE_DATA", index, "TALIMAT_ACIKLAMASI", result.getString(20));
				spout.put("CORE_DATA", index, "GONDEREN_KURUM_KODU", result.getString(21));
				spout.put("CORE_DATA", index, "GONDEREN_HESAP_NO", result.getString(22));
				spout.put("CORE_DATA", index, "GONDEREN_ALT_HESAP_NO", result.getString(23));
				spout.put("CORE_DATA", index, "ALAN_KURUM_KODU", result.getString(24));
				spout.put("CORE_DATA", index, "ALAN_HESAP_NO", result.getString(25));
				spout.put("CORE_DATA", index, "ALAN_ALT_HESAP_NO", result.getString(26));
				spout.put("CORE_DATA", index, "HESABIN_NITELIGI", result.getString(27));
				spout.put("CORE_DATA", index, "HESABIN_DURUMU", result.getString(28));
				spout.put("CORE_DATA", index, "ISLEM_SONU_BAKIYE", result.getString(29));
				spout.put("CORE_DATA", index, "ISLEM_SONU_BAKIYE_STR",
						BigDecimalFormatter.getInstance().getTRFormattedValue(result.getString(29), 3));
				spout.put("CORE_DATA", index, "ISIN_MIC_OID", result.getString(30));
				spout.put("CORE_DATA", index, "TARIH_2", tarih2);
				spout.put("CORE_DATA", index, "TRANSACTION_ID", result.getString("TALIMAT_NO"));
				if (!oncekiCsdAccIdOid.equals(csdAccIdOid)) {
					ortaklar = "";
					ortakSayisi = 0;
					sicilNo = "";
					adSoyadUnvan = "";

					if (!StringUtils.isEmpty(registryNo)) {
						SP regSp = new SP();
						regSp.put("REGISTERY_NO", registryNo);
						regSp.setServiceName(MksServiceEnum.INSTRUCTION_WEB_EKSTRE_RETURN_INVESTOR);
						regSp = ServiceExecuter.executeInNewTx(regSp);
						if (regSp.existsAndNotBlank("SICIL_NO")) {
							sicilNo = regSp.getAsString("SICIL_NO");
							adSoyadUnvan = regSp.getAsString("AD_SOYAD_UNVAN");
						}
					}

					SP regAccSp = new SP();
					regAccSp.setServiceName(MksServiceEnum.INSTRUCTION_WEB_EKSTRE_RETURN_INVESTOR_ACCOUNT);
					regAccSp.put("CSD_ACC_ID_OID", csdAccIdOid);
					regAccSp.put("REGISTRY_NO", registryNo);
					regAccSp = ServiceExecuter.executeInNewTx(regAccSp);
					if (regAccSp.existsAndNotBlank("SICIL_NO")) {
						sicilNo = regAccSp.getAsString("SICIL_NO");
						adSoyadUnvan = regAccSp.getAsString("AD_SOYAD_UNVAN");
					}
					ortaklar = regAccSp.getAsString("ORTAKLAR");

					SP accSp = new SP();
					accSp.setServiceName(MksServiceEnum.INSTRUCTION_WEB_EKSTRE_RETURN_ACCOUNT);
					accSp.put("CSD_ACC_ID_OID", csdAccIdOid);
					accSp = ServiceExecuter.executeInNewTx(accSp);
					ortakSayisi = Integer.parseInt(accSp.existsKey("ORTAK_SAYISI") ? accSp.getAsString("ORTAK_SAYISI") : "0");

					oncekiCsdAccIdOid = csdAccIdOid;
				}
				spout.put("CORE_DATA", index, "SICIL_NO", sicilNo);
				spout.put("CORE_DATA", index, "AD_SOYAD_UNVAN", adSoyadUnvan);
				spout.put("CORE_DATA", index, "ORTAK_SAYISI", ortakSayisi);
				spout.put("CORE_DATA", index++, "ORTAKLAR", ortaklar);

			}
			spout.put("KAYIT_SAYISI", (index));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return spout;
	}

	@MksService(serviceName = MksServiceEnum.INSTRUCTION_RP132_GET_DAILY_TRX)
	public SP getTodaysTrx(SP spIn) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		PreparedStatement stmt2 = null;
		ResultSet result2 = null;
		SP spOut = new SP();
		final String FROM_SCREEN = "0";
		try {
			String sqlStr = "";
			String reportName = spIn.getAsString("REPORT_NAME");
			String REGISTRY_NO = spIn.getAsString("REGISTRY_NO");
			String TARIH_2 = spIn.getAsString("DATE_2");
			String TARIH_1 = spIn.getAsString("DATE_1");
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			conn = JdbcUtil.getConnection(KSPConstants.RAPORDS);

			// Bu degiskenler uye sahiplerini ve yuzdelerini bulan servisin
			// sadece uye degistiginde cagrilmasini sagliyor
			String oncekiCSD_ACC_ID_OID = "";
			String CSD_ACC_ID_OID = "";
			String oncekiISIN_OID = "";
			String ISIN_OID = "";
			String oncekiADD_DEF_CODE_OID = "";
			String ADD_DEF_CODE_OID = "";
			BigDecimal islemSonuBakiye = new BigDecimal(0);
			String sicilNo = "";
			String adSoyadUnvan = "";
			String ortaklar = "";
			String hesabinNiteligi = "";
			String hesabinDurumu = "";
			int startRow = Integer.parseInt(spIn.getAsString("INDEX"));
			int row = startRow;
			int rowBaslangic = startRow;
			int rowBitis = startRow;
			int ortakSayisi = 0;

			if (!REGISTRY_NO.equals("")) {
				sqlStr = "SELECT INVS.REGISTRY_NO SICIL_NO," +
						"TRIM(INVS.FIRST_NAME||' '||" +
						" INVS.LAST_NAME||' '||" +
						" INVS.TITLE) AD_SOYAD_UNVAN " +
						"FROM " +
						"INVESTORS INVS " +
						"WHERE " +
						"    INVS.RECORD_STATUS='A' " +
						"AND INVS.REGISTRY_NO= ? ";
				stmt2 = conn.prepareStatement(sqlStr);
				stmt2.setString(1, REGISTRY_NO);
				result2 = stmt2.executeQuery();
				while (result2.next()) {
					sicilNo = result2.getString("SICIL_NO");
					adSoyadUnvan = result2.getString("AD_SOYAD_UNVAN");
				}
				JdbcUtil.close(result2);
				JdbcUtil.close(stmt2);
			}

			pstmt = JdbcUtil.prepareStatement(conn, spIn);
			result = pstmt.executeQuery();

			while (result.next()) {
				if (spIn.getAsString("FROM").equals(FROM_SCREEN))
					if (row > reportInfo.getReportDefinition().getMaxScreenRows() + 5) {
						break;
					}
				String UYE_KODU = result.getString("UYE_KODU");
				String UYE_UNVANI = result.getString("UYE_UNVANI");
				String HESAP = result.getString("HESAP");
				CSD_ACC_ID_OID = result.getString("CSD_ACC_ID_OID");
				String MBR_ID_OID = result.getString("MBR_ID_OID");
				String BAKIYE_TARIHI = result.getString("BAKIYE_TARIHI");
				BigDecimal BAKIYE = result.getBigDecimal("BAKIYE");
				BigDecimal BALANCE_DEVIR = result.getBigDecimal("BALANCE_DEVIR");

				BigDecimal HAREKET_ADEDI = result.getBigDecimal("HAREKET_ADEDI");
				if (!TARIH_1.equals(TARIH_2) && HAREKET_ADEDI.compareTo(new BigDecimal("0")) == 0)
					continue;
				BigDecimal HAREKET_YONU = result.getBigDecimal("HAREKET_YONU");
				if (HAREKET_YONU.compareTo(new BigDecimal("0")) != 0)
					HAREKET_ADEDI = HAREKET_ADEDI.multiply(HAREKET_YONU);
				String HAREKET_TARIHI = result.getString("HAREKET_TARIHI");
				String HAREKET_SAATI = result.getString("HAREKET_SAATI");
				String ISIN_MIC_OID = result.getString("ISIN_MIC_OID");
				String columnMIC = result.getString("MIC");
				ISIN_OID = result.getString("ISIN_OID");
				String ISIN = result.getString("ISIN");
				String ISIN_ACIKLAMA = result.getString("ISIN_ACIKLAMA");
				ADD_DEF_CODE_OID = result.getString("ADD_DEF_CODE_OID");
				String EK_TANIM_KOD = result.getString("EK_TANIM_KOD");
				String EK_TANIM_ACIKLAMA = result.getString("EK_TANIM_ACIKLAMA");
				String TALIMAT_KODU = result.getString("TALIMAT_KODU");
				String TALIMAT_ACIKLAMASI = result.getString("TALIMAT_ACIKLAMASI");

				String GONDEREN_KURUM_KODU = result.getString("GONDEREN_KURUM_KODU");
				String GONDEREN_HESAP_NO = result.getString("GONDEREN_HESAP_NO");
				String GONDEREN_ALT_HESAP_NO = result.getString("GONDEREN_ALT_HESAP_NO");
				String ALAN_KURUM_KODU = result.getString("ALAN_KURUM_KODU");
				String ALAN_HESAP_NO = result.getString("ALAN_HESAP_NO");
				String ALAN_ALT_HESAP_NO = result.getString("ALAN_ALT_HESAP_NO");
				String TRANSACTION_ID = result.getString("TRANSACTION_ID");

				spOut.put("CORE_DATA", row, "UYE_KODU", UYE_KODU);
				spOut.put("CORE_DATA", row, "UYE_UNVANI", UYE_UNVANI);
				spOut.put("CORE_DATA", row, "CSD_ACC_ID_OID", CSD_ACC_ID_OID);
				spOut.put("CORE_DATA", row, "MBR_ID_OID", MBR_ID_OID);
				spOut.put("CORE_DATA", row, "HESAP", HESAP);
				spOut.put("CORE_DATA", row, "BAKIYE_TARIHI", BAKIYE_TARIHI);
				spOut.put("CORE_DATA", row, "BAKIYE", BAKIYE.toString());
				spOut.put("CORE_DATA", row, "BAKIYE_STR", BigDecimalFormatter.getInstance().getTRFormattedValue(BAKIYE, 3));
				spOut.put("CORE_DATA", row, "DEVIR_BAKIYESI", BALANCE_DEVIR.toString());
				spOut.put("CORE_DATA", row, "DEVIR_BAKIYESI_STR", BigDecimalFormatter.getInstance().getTRFormattedValue(BALANCE_DEVIR, 3));
				spOut.put("CORE_DATA", row, "HAREKET_ADEDI", HAREKET_ADEDI.toString());
				spOut.put("CORE_DATA", row, "HAREKET_ADEDI_STR", BigDecimalFormatter.getInstance().getTRFormattedValue(HAREKET_ADEDI, 3));
				spOut.put("CORE_DATA", row, "HAREKET_YONU", HAREKET_YONU.toString());
				spOut.put("CORE_DATA", row, "HAREKET_TARIHI", HAREKET_TARIHI);
				spOut.put("CORE_DATA", row, "HAREKET_SAATI", HAREKET_SAATI);
				spOut.put("CORE_DATA", row, "ISIN_MIC_OID", ISIN_MIC_OID);
				spOut.put("CORE_DATA", row, "MIC", columnMIC);
				spOut.put("CORE_DATA", row, "ISIN", ISIN);
				spOut.put("CORE_DATA", row, "ISIN_ACIKLAMA", ISIN_ACIKLAMA);
				spOut.put("CORE_DATA", row, "ADD_DEF_CODE_OID", ADD_DEF_CODE_OID);
				spOut.put("CORE_DATA", row, "EK_TANIM_KOD", EK_TANIM_KOD);
				spOut.put("CORE_DATA", row, "EK_TANIM_ACIKLAMA", EK_TANIM_ACIKLAMA);
				spOut.put("CORE_DATA", row, "TALIMAT_KODU", TALIMAT_KODU);
				spOut.put("CORE_DATA", row, "TALIMAT_ACIKLAMASI", TALIMAT_ACIKLAMASI);
				spOut.put("CORE_DATA", row, "GONDEREN_KURUM_KODU", GONDEREN_KURUM_KODU);
				spOut.put("CORE_DATA", row, "GONDEREN_HESAP_NO", GONDEREN_HESAP_NO);
				spOut.put("CORE_DATA", row, "GONDEREN_ALT_HESAP_NO", GONDEREN_ALT_HESAP_NO);
				spOut.put("CORE_DATA", row, "ALAN_KURUM_KODU", ALAN_KURUM_KODU);
				spOut.put("CORE_DATA", row, "ALAN_HESAP_NO", ALAN_HESAP_NO);
				spOut.put("CORE_DATA", row, "ALAN_ALT_HESAP_NO", ALAN_ALT_HESAP_NO);
				spOut.put("CORE_DATA", row, "TRANSACTION_ID", TRANSACTION_ID);

				spOut.put("CORE_DATA", row, "TARIH_2", TARIH_2);

				CSD_ACC_ID_OID = result.getString("CSD_ACC_ID_OID");

				// Sadece hesap degistiginde servis cagriliyor, cunku raporda
				// hesaba gore gruplama var
				if (oncekiCSD_ACC_ID_OID.equals(CSD_ACC_ID_OID)) {
					spOut.put("CORE_DATA", row, "SICIL_NO", sicilNo);
					spOut.put("CORE_DATA", row, "AD_SOYAD_UNVAN", adSoyadUnvan);
					spOut.put("CORE_DATA", row, "ORTAKLAR", ortaklar);
					spOut.put("CORE_DATA", row, "HESABIN_NITELIGI", hesabinNiteligi);
					spOut.put("CORE_DATA", row, "HESABIN_DURUMU", hesabinDurumu);
					spOut.put("CORE_DATA", row, "ORTAK_SAYISI", ortakSayisi);

					if (oncekiISIN_OID.equals(ISIN_OID) && oncekiADD_DEF_CODE_OID.equals(ADD_DEF_CODE_OID)) {
						rowBitis = row;
					}
					else {
						islemSonuBakiye = spOut.get("CORE_DATA", rowBaslangic, "DEVIR_BAKIYESI").toBigDecimal();
						for (int i = rowBaslangic; i < (rowBitis + 1); i++) {
							BigDecimal hareketAdedi = spOut.get("CORE_DATA", i, "HAREKET_ADEDI").toBigDecimal();
							BigDecimal hareketYonu = spOut.get("CORE_DATA", i, "HAREKET_YONU").toBigDecimal();
							if (hareketYonu.compareTo(new BigDecimal("0")) != 0)
								islemSonuBakiye = islemSonuBakiye.add(hareketAdedi);
							spOut.put("CORE_DATA", i, "ISLEM_SONU_BAKIYE", islemSonuBakiye.toString());
							spOut.put("CORE_DATA", i, "ISLEM_SONU_BAKIYE_STR",
									BigDecimalFormatter.getInstance().getTRFormattedValue(islemSonuBakiye, 3));
						}
						rowBaslangic = row;
						rowBitis = row;
						oncekiCSD_ACC_ID_OID = CSD_ACC_ID_OID;
						oncekiISIN_OID = ISIN_OID;
						oncekiADD_DEF_CODE_OID = ADD_DEF_CODE_OID;
						islemSonuBakiye = new BigDecimal("0");
					}
				}
				else {
					// Sicil No,Ad Soyad Ünvan,Hesabın Niteliği,Ortak Sayısı
					// bulunacak.CORE_DATA'YA yazılacak.
					// row<>0 ise devirBakiyesi CORE_DATA'ya yazılacak.
					ortaklar = "";
					hesabinNiteligi = "";
					hesabinDurumu = "";
					ortakSayisi = 0;
					if (REGISTRY_NO.equals("")) {
						sicilNo = "";
						adSoyadUnvan = "";
					}
					sqlStr = "SELECT INVS.REGISTRY_NO SICIL_NO," +
							"TRIM(INVS.FIRST_NAME||' '||" +
							"     INVS.LAST_NAME||' '||" +
							"     INVS.TITLE) AD_SOYAD_UNVAN " +
							"FROM " +
							"INVESTORS INVS,ACCOUNT_IDENTITIES AI " +
							"WHERE " +
							"    INVS.RECORD_STATUS='A' " +
							"AND AI.RECORD_STATUS='A' " +
							"AND AI.REGISTRY_NO_OID=INVS.OBJID " +
							"AND AI.CSD_ACC_ID_OID= ? ";
					if (!REGISTRY_NO.equals("")) {
						sqlStr = sqlStr + "AND INVS.REGISTRY_NO != ? ";
					}
					sqlStr = sqlStr + "ORDER BY INVS.REGISTRY_NO ";
					stmt2 = conn.prepareStatement(sqlStr);
					stmt2.setString(1, CSD_ACC_ID_OID);
					if (!REGISTRY_NO.equals("")) {
						stmt2.setString(2, REGISTRY_NO);
					}
					result2 = stmt2.executeQuery();
					int sicilSayisi = 0;
					StringBuilder sb = new StringBuilder("");
					while (result2.next()) {
						if (REGISTRY_NO.equals("")) {
							if (sicilSayisi == 0) {
								sicilNo = result2.getString("SICIL_NO");
								adSoyadUnvan = result2.getString("AD_SOYAD_UNVAN");
							}
							else {
								if (sicilSayisi > 1) {
									sb.append(" , " + result2.getString("SICIL_NO") + " - " + result2.getString("AD_SOYAD_UNVAN"));
								}
								else
									sb.append(result2.getString("SICIL_NO") + " - " + result2.getString("AD_SOYAD_UNVAN"));
							}
						}
						else {
							if (sicilSayisi > 0) {
								sb.append(" , " + result2.getString("SICIL_NO") + " - " + result2.getString("AD_SOYAD_UNVAN"));
							}
							else
								sb.append(result2.getString("SICIL_NO") + " - " + result2.getString("AD_SOYAD_UNVAN"));
						}
						sicilSayisi++;
					}
					ortaklar = sb.toString();
					JdbcUtil.close(result2);
					JdbcUtil.close(stmt2);

					sqlStr = "SELECT DECODE(ACCS.JOINT_ACC,'I','TEKİL','J','ORTAK') HESABIN_NITELIGI, " +
							"       DECODE(ACCS.ACC_OP_STAT,'A','AKTİF','P','PASİF','S','ÜYEDE GEÇİCİ İŞLEM YAPAMAZ') HESABIN_DURUMU, " +
							"       COUNT(AI.OBJID) ORTAK_SAYISI " +
							"FROM " +
							"ACCOUNTS ACCS,ACCOUNT_IDENTITIES AI " +
							"WHERE " +
							"    ACCS.RECORD_STATUS='A' " +
							"AND AI.RECORD_STATUS='A' " +
							"AND ACCS.OBJID=AI.CSD_ACC_ID_OID " +
							"AND AI.CSD_ACC_ID_OID= ? " +
							"GROUP BY ACCS.JOINT_ACC,ACCS.ACC_OP_STAT ";
					stmt2 = conn.prepareStatement(sqlStr);
					stmt2.setString(1, CSD_ACC_ID_OID);
					result2 = stmt2.executeQuery();
					while (result2.next()) {
						hesabinNiteligi = result2.getString("HESABIN_NITELIGI");
						hesabinDurumu = result2.getString("HESABIN_DURUMU");
						ortakSayisi = result2.getInt("ORTAK_SAYISI");
					}
					JdbcUtil.close(result2);
					JdbcUtil.close(stmt2);

					spOut.put("CORE_DATA", row, "SICIL_NO", sicilNo);
					spOut.put("CORE_DATA", row, "AD_SOYAD_UNVAN", adSoyadUnvan);
					spOut.put("CORE_DATA", row, "ORTAKLAR", ortaklar);
					spOut.put("CORE_DATA", row, "HESABIN_NITELIGI", hesabinNiteligi);
					spOut.put("CORE_DATA", row, "HESABIN_DURUMU", hesabinDurumu);
					spOut.put("CORE_DATA", row, "ORTAK_SAYISI", ortakSayisi);

					if (row != 0) {
						islemSonuBakiye = spOut.get("CORE_DATA", rowBaslangic, "DEVIR_BAKIYESI").toBigDecimal();
						for (int i = rowBaslangic; i < (rowBitis + 1); i++) {
							BigDecimal hareketAdedi = spOut.get("CORE_DATA", i, "HAREKET_ADEDI").toBigDecimal();
							BigDecimal hareketYonu = spOut.get("CORE_DATA", i, "HAREKET_YONU").toBigDecimal();
							if (hareketYonu.compareTo(new BigDecimal("0")) != 0)
								islemSonuBakiye = islemSonuBakiye.add(hareketAdedi);
							spOut.put("CORE_DATA", i, "ISLEM_SONU_BAKIYE", islemSonuBakiye.toString());
							spOut.put("CORE_DATA", i, "ISLEM_SONU_BAKIYE_STR",
									BigDecimalFormatter.getInstance().getTRFormattedValue(islemSonuBakiye, 3));
						}
					}
					rowBaslangic = row;
					rowBitis = row;
					oncekiCSD_ACC_ID_OID = CSD_ACC_ID_OID;
					oncekiISIN_OID = ISIN_OID;
					oncekiADD_DEF_CODE_OID = ADD_DEF_CODE_OID;
					islemSonuBakiye = new BigDecimal("0");
				}
				row++;
			}

			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);

			islemSonuBakiye = new BigDecimal("0");
			if (row != 0)
				spOut.put("KAYIT_SAYISI", (row));
			if (rowBaslangic != rowBitis) {
				for (int i = rowBaslangic; i < (rowBitis + 1); i++) {
					spOut.put("CORE_DATA", i, "SICIL_NO", sicilNo);
					spOut.put("CORE_DATA", i, "AD_SOYAD_UNVAN", adSoyadUnvan);
					spOut.put("CORE_DATA", i, "ORTAKLAR", ortaklar);
					spOut.put("CORE_DATA", i, "HESABIN_NITELIGI", hesabinNiteligi);
					spOut.put("CORE_DATA", i, "HESABIN_DURUMU", hesabinDurumu);
					spOut.put("CORE_DATA", i, "ORTAK_SAYISI", ortakSayisi);
				}
				islemSonuBakiye = spOut.get("CORE_DATA", rowBaslangic, "DEVIR_BAKIYESI").toBigDecimal();
				for (int i = rowBaslangic; i < (rowBitis + 1); i++) {
					BigDecimal hareketAdedi = spOut.get("CORE_DATA", i, "HAREKET_ADEDI").toBigDecimal();
					BigDecimal hareketYonu = spOut.get("CORE_DATA", i, "HAREKET_YONU").toBigDecimal();
					if (hareketYonu.compareTo(new BigDecimal("0")) != 0)
						islemSonuBakiye = islemSonuBakiye.add(hareketAdedi);
					spOut.put("CORE_DATA", i, "ISLEM_SONU_BAKIYE", islemSonuBakiye.toString());
					spOut.put("CORE_DATA", i, "ISLEM_SONU_BAKIYE_STR", BigDecimalFormatter.getInstance().getTRFormattedValue(islemSonuBakiye, 3));
				}
			}
			if ((rowBaslangic == rowBitis) && (row != startRow + 1) && (row != startRow)) {
				islemSonuBakiye = spOut.get("CORE_DATA", rowBaslangic, "DEVIR_BAKIYESI").toBigDecimal();
				for (int i = rowBaslangic; i < (rowBitis + 1); i++) {
					BigDecimal hareketAdedi = spOut.get("CORE_DATA", i, "HAREKET_ADEDI").toBigDecimal();
					BigDecimal hareketYonu = spOut.get("CORE_DATA", i, "HAREKET_YONU").toBigDecimal();
					if (hareketYonu.compareTo(new BigDecimal("0")) != 0)
						islemSonuBakiye = islemSonuBakiye.add(hareketAdedi);
					spOut.put("CORE_DATA", i, "ISLEM_SONU_BAKIYE", islemSonuBakiye.toString());
					spOut.put("CORE_DATA", i, "ISLEM_SONU_BAKIYE_STR", BigDecimalFormatter.getInstance().getTRFormattedValue(islemSonuBakiye, 3));
				}
			}
			if (row == startRow + 1) {
				for (int i = rowBaslangic; i < (rowBitis + 1); i++) {
					spOut.put("CORE_DATA", i, "SICIL_NO", sicilNo);
					spOut.put("CORE_DATA", i, "AD_SOYAD_UNVAN", adSoyadUnvan);
					spOut.put("CORE_DATA", i, "ORTAKLAR", ortaklar);
					spOut.put("CORE_DATA", i, "HESABIN_NITELIGI", hesabinNiteligi);
					spOut.put("CORE_DATA", i, "HESABIN_DURUMU", hesabinDurumu);
					spOut.put("CORE_DATA", i, "ORTAK_SAYISI", ortakSayisi);
				}
				islemSonuBakiye = spOut.get("CORE_DATA", rowBaslangic, "DEVIR_BAKIYESI").toBigDecimal();
				for (int i = rowBaslangic; i < (rowBitis + 1); i++) {
					BigDecimal hareketAdedi = spOut.get("CORE_DATA", i, "HAREKET_ADEDI").toBigDecimal();
					BigDecimal hareketYonu = spOut.get("CORE_DATA", i, "HAREKET_YONU").toBigDecimal();
					if (hareketYonu.compareTo(new BigDecimal("0")) != 0)
						islemSonuBakiye = islemSonuBakiye.add(hareketAdedi);
					spOut.put("CORE_DATA", i, "ISLEM_SONU_BAKIYE", islemSonuBakiye.toString());
					spOut.put("CORE_DATA", i, "ISLEM_SONU_BAKIYE_STR", BigDecimalFormatter.getInstance().getTRFormattedValue(islemSonuBakiye, 3));
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(result2);
			JdbcUtil.close(stmt2);
			JdbcUtil.close(conn);
		}
		return spOut;
	}

	public static String returnCsdAccIdOid(String mbr_id, String mbr_acc_no) throws KSPException {

		String csd_acc_id_oid = "";
		String sqlStr = "";

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;

		sqlStr = "SELECT " +
				"AIM.CSD_ACC_ID_OID " +
				"FROM " +
				"ACCS_IN_MBRS AIM, " +
				"MEMBERS MBRS " +
				"WHERE " +
				"AIM.RECORD_STATUS='A' " +
				"AND AIM.MBR_ID_OID=MBRS.OBJID " +
				"AND AIM.MBR_ACC_NO = ? " +
				"AND MBRS.MBR_ID = ? ";
		try {
			conn = JdbcUtil.getConnection(KSPConstants.RAPORDS);
			stmt = conn.prepareStatement(sqlStr);
			stmt.setString(1, mbr_acc_no);
			stmt.setString(2, mbr_id);
			result = stmt.executeQuery();
			StringBuilder sb = new StringBuilder();
			while (result.next()) {
				sb.append(result.getString("CSD_ACC_ID_OID") + ",");
			}
			csd_acc_id_oid = StringUtils.removeEnd(sb.toString(), ",");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return csd_acc_id_oid;
	}

	public static String returnCsdAccIdOid(String registry_no, String mbr_id, String mbr_acc_no) throws KSPException {

		String csd_acc_id_oid = "";
		String sqlStr = "";

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;

		sqlStr = "SELECT DISTINCT " +
				"AIM.CSD_ACC_ID_OID " +
				"FROM " +
				"ACCS_IN_MBRS AIM, " +
				"ACCOUNT_IDENTITIES AI, " +
				"INVESTORS I, " +
				"MEMBERS MBRS " +
				"WHERE " +
				"AIM.RECORD_STATUS='A' " +
				"AND AI.RECORD_STATUS='A' " +
				"AND I.RECORD_STATUS='A' " +
				"AND MBRS.RECORD_STATUS='A' " +
				"AND AIM.MBR_ID_OID=MBRS.OBJID " +
				"AND AIM.MBR_ID_OID=AI.MBR_ID_OID " +
				"AND AIM.CSD_ACC_ID_OID=AI.CSD_ACC_ID_OID " +
				"AND AI.REGISTRY_NO_OID=I.OBJID " +
				"AND AIM.MBR_ACC_NO= ? " +
				"AND MBRS.MBR_ID= ? " +
				"AND I.REGISTRY_NO= ? ";
		try {
			conn = JdbcUtil.getConnection(KSPConstants.RAPORDS);
			stmt = conn.prepareStatement(sqlStr);
			stmt.setString(1, mbr_acc_no);
			stmt.setString(2, mbr_id);
			stmt.setString(3, registry_no);
			result = stmt.executeQuery();
			StringBuilder sb = new StringBuilder("");
			while (result.next()) {
				sb.append(result.getString("CSD_ACC_ID_OID") + ",");
			}
			csd_acc_id_oid = StringUtils.removeEnd(sb.toString(), ",");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return csd_acc_id_oid;
	}

	public static String returnHesaplarSicilBazli(String registry_no) throws KSPException {

		String hesaplar = "";
		String sqlStr = "";
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;

		sqlStr = "SELECT " +
				"AI.CSD_ACC_ID_OID HESAP " +
				"FROM " +
				"ACCOUNT_IDENTITIES AI, " +
				"INVESTORS INVS " +
				"WHERE " +
				"    AI.RECORD_STATUS='A' " +
				"AND AI.REGISTRY_NO_OID=INVS.OBJID " +
				"AND INVS.RECORD_STATUS='A' " +
				"AND INVS.REGISTRY_NO= ? ";
		try {
			conn = JdbcUtil.getConnection(KSPConstants.RAPORDS);
			stmt = conn.prepareStatement(sqlStr);
			stmt.setString(1, registry_no);
			result = stmt.executeQuery();
			StringBuilder sb = new StringBuilder("");
			while (result.next()) {
				sb.append(result.getString("HESAP") + ",");
			}
			hesaplar = StringUtils.removeEnd(sb.toString(), ",");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return hesaplar;
	}

	public CSBag createReport(SP sqlSP) throws CSException {

		CSBag bagOut = createReportSp(sqlSP);
		if (bagOut.existsBagKey("KAYIT_SAYISI"))
			bagOut.put("REPORT_COUNT", bagOut.get("KAYIT_SAYISI"));
		else
			bagOut.put("REPORT_COUNT", 0);
		return bagOut;
	}

	// MKK_SERVİCE_RP132_ZIP_REPORT
	@MksService(serviceName = MksServiceEnum.MKK_SERVICE_RP132_ZIP_REPORT)
	public SP create132ZipReport(SP sqlSP) throws Exception {
		SP spOldTrx = new SP();
		SP spDaily = new SP();
		SP spOut = new SP();
		int oldIndex = 0;
		SP outBag = new SP();
		try {
			String TARIH_2 = sqlSP.getAsString("DATE_2");
			String TARIH_1 = sqlSP.getAsString("DATE_1");
			boolean isReportDaily = (TARIH_1.equals(TARIH_2) && TARIH_1.equals(new MKKDateTime(true).toDateString())) ? true : false;
			boolean lastDayToday = TARIH_2.equals(new MKKDateTime(true).toDateString()) ? true : false;

			if (!isReportDaily) {
				spOldTrx.putAll(sqlSP);
				if (lastDayToday)
					spOldTrx.put("DATE_2", MKKDateTimeUtil.addDays(new MKKDateTime(TARIH_2), -1).toString());
				spOldTrx.put("TARIH_2", TARIH_2);
				spOldTrx.setServiceName(MksServiceEnum.INSTRUCTION_RP132_GET_OLD_TRX);
				spOldTrx = ServiceExecuter.executeInNewTx(spOldTrx);
				spOut.putAll(spOldTrx);
				oldIndex = spOut.getSize("CORE_DATA");
				outBag.put("KAYIT_SAYISI", oldIndex);
			}
			if (isReportDaily || lastDayToday) {
				spDaily.setServiceName(MksServiceEnum.INSTRUCTION_RP132_GET_DAILY_TRX);
				spDaily.putAll(sqlSP);
				spDaily.put("INDEX", oldIndex);
				spDaily = ServiceExecuter.executeInNewTx(spDaily);
				spOut.putAll(spDaily);
				if (spDaily.existsKey("KAYIT_SAYISI"))
					outBag.put("KAYIT_SAYISI", spDaily.getAsString("KAYIT_SAYISI"));

			}

			if (isReportDaily)
				outBag = spOut;
			else {
				Map dataMap = new HashMap();
				String sortingFields = "";
				for (int i = 0; i < spOut.getSize("CORE_DATA"); i++) {
					Object[] row = new Object[COLUMNS.length];
					for (int j = 0; j < COLUMNS.length; j++) {
						row[j] = spOut.get("CORE_DATA", i, COLUMNS[j]);
					}
					sortingFields = spOut.getAsString("CORE_DATA", i, "UYE_KODU") + "#" +
							spOut.getAsString("CORE_DATA", i, "HESAP") + "#" +
							spOut.getAsString("CORE_DATA", i, "MIC") + "#" +
							spOut.getAsString("CORE_DATA", i, "ISIN") + "#" +
							spOut.getAsString("CORE_DATA", i, "EK_TANIM_KOD") + "#" +
							spOut.getAsString("CORE_DATA", i, "TRANSACTION_ID");

					dataMap.put(sortingFields, row);
				}
				Map sortedMap = new TreeMap(dataMap);
				Object[] list = sortedMap.keySet().toArray();

				int index = 0;
				String oncekiUyeKodu = "";
				String oncekiHesap = "";
				String oncekiSicil = "";
				String oncekiIsin = "";
				String oncekiEkTanim = "";
				for (int i = 0; i < list.length; i++) {
					Object[] record = (Object[]) sortedMap.get(list[i]);
					for (int j = 0; j < COLUMNS.length; j++) {
						if (j == 9 && oncekiUyeKodu.equals(record[0].toString()) &&
								oncekiHesap.equals(record[4].toString()) &&
								oncekiSicil.equals(record[30].toString()) &&
								oncekiIsin.equals(record[17].toString()) &&
								oncekiEkTanim.equals(record[20].toString()))
							outBag.put("CORE_DATA", index, COLUMNS[j], "");
						else
							outBag.put("CORE_DATA", index, COLUMNS[j], record[j].toString());

					}
					oncekiUyeKodu = outBag.get("CORE_DATA", index, COLUMNS[0]).toString();
					oncekiHesap = outBag.get("CORE_DATA", index, COLUMNS[4]).toString();
					oncekiSicil = outBag.get("CORE_DATA", index, COLUMNS[30]).toString();
					oncekiIsin = outBag.get("CORE_DATA", index, COLUMNS[17]).toString();
					oncekiEkTanim = outBag.get("CORE_DATA", index, COLUMNS[20]).toString();
					index++;
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outBag;
	}

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		StringBuilder sqlStr = new StringBuilder("");
		SP spOut = new SP();
		String csd_acc_id_oid = "";
		int index = 0;

		String REGISTRY_NO = bagIn.get("REGISTRY_NO").toString();

		// Üye
		String MBR_ID = bagIn.get("MBR_ID").toString();
		SP mbrSp = new SP();
		mbrSp.put("MEMBER_ID", MBR_ID);
		mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		mbrSp = ServiceExecuter.executeInNewTx(mbrSp);
		if (!mbrSp.existsAndNotBlank("MBR_OID"))
			throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanimli olmalidir.");
		String MBR_ID_OID = mbrSp.getAsString("MBR_OID");

		String MBR_ACC_NO = bagIn.get("MBR_ACC_NO").toString();

		String MIC = bagIn.get("MIC").toString();
		String ISIN_1 = bagIn.get("ISIN_1").toString();
		String ADD_DEF_CODE_1 = bagIn.get("ADD_DEF_CODE_1").toString();
		String ADD_DEF_CODE_2 = bagIn.get("ADD_DEF_CODE_2").toString();
		String DATE_1 = bagIn.get("DATE_2").toString();
		String DATE_1_EKSI_1 = MKKDateTimeUtil.addDays(new MKKDateTime(DATE_1), -1).toString();
		String DATE_2 = bagIn.get("DATE_2").toString();

		if (!MBR_ID.equals("") && !MBR_ACC_NO.equals("") && !REGISTRY_NO.equals(""))
			csd_acc_id_oid = returnCsdAccIdOid(REGISTRY_NO, MBR_ID, MBR_ACC_NO);
		else if (!MBR_ID.equals("") && !MBR_ACC_NO.equals("")) {
			csd_acc_id_oid = returnCsdAccIdOid(MBR_ID, MBR_ACC_NO);
		}
		else if (!REGISTRY_NO.equals("")) {
			csd_acc_id_oid = returnHesaplarSicilBazli(REGISTRY_NO);
		}

		String sqlHintBakiyeDevir = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP132_BAKIYE_DEVIR", "").getKeyValue();
		String sqlHintBakiyeHesap = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP132_BAKIYE_HESAP", "").getKeyValue();
		String sqlHintHareketAlanHesap = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP132_HAREKET_ALAN_HESAP", "").getKeyValue();
		String sqlHintHareketGonderenHesap = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP132_HAREKET_GONDEREN_HESAP", "").getKeyValue();

		sqlStr.append("/* RP132 */ ");
		sqlStr.append("SELECT ");
		sqlStr.append("BLNCS.MBR_ID UYE_KODU, ");
		sqlStr.append("BLNCS.TITLE UYE_UNVANI, ");
		sqlStr.append("BLNCS.MBR_ACC_NO HESAP, ");
		sqlStr.append("BLNCS.CSD_ACC_ID_OID CSD_ACC_ID_OID, ");
		sqlStr.append("BLNCS.MBR_ID_OID MBR_ID_OID, ");
		sqlStr.append("TO_CHAR(BLNCS.BAL_TARIH,'DD/MM/YYYY') BAKIYE_TARIHI, ");
		sqlStr.append("NVL(( ");
		sqlStr.append("SELECT  ");

		sqlStr.append(sqlHintBakiyeDevir);

		sqlStr.append("ROUND(SUM(BALANCE),3) BALANCE_DEVIR ");
		sqlStr.append("FROM ");
		sqlStr.append("BALANCES ");
		sqlStr.append("WHERE ");
		sqlStr.append("    CSD_ACC_ID_OID=BLNCS.CSD_ACC_ID_OID ");
		sqlStr.append("AND ISIN_MIC_OID=BLNCS.ISIN_MIC_OID ");
		sqlStr.append("AND IS_LAST IN ('E','H') ");
		sqlStr.append("AND ADD_DEF_CODE_OID=BLNCS.ADD_DEF_CODE_OID ");
		sqlStr.append("AND (((VALID_UNTIL-1)=TO_DATE(?,'YYYYMMDD')) OR ");
		sqlStr.append("     (BAL_TARIH<=TO_DATE(?,'YYYYMMDD') AND VALID_UNTIL>TO_DATE(?,'YYYYMMDD'))) ");
		sqlStr.append("),0) BALANCE_DEVIR, ");
		sqlStr.append("BLNCS.BALANCE BAKIYE, ");
		sqlStr.append("TRNS.AMOUNT HAREKET_ADEDI, ");
		sqlStr.append(
				"DECODE(TRNS.FROM_CSD_ACC_ID_OID,TRNS.TO_CSD_ACC_ID_OID,0,DECODE(BLNCS.CSD_ACC_ID_OID,TRNS.FROM_CSD_ACC_ID_OID,-1,TRNS.TO_CSD_ACC_ID_OID,1)) HAREKET_YONU, ");
		sqlStr.append("TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') HAREKET_TARIHI,");
		sqlStr.append(
				"SUBSTR(TRNS.TRANSACTION_TIME,1,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,3,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,5,2) HAREKET_SAATI,");
		sqlStr.append("BLNCS.ISIN_MIC_OID,");
		sqlStr.append("BLNCS.MIC MIC,");
		sqlStr.append("BLNCS.ISIN_OID ISIN_OID,");
		sqlStr.append("BLNCS.ISIN ISIN,");
		sqlStr.append("BLNCS.ISIN_DESC ISIN_ACIKLAMA,");
		sqlStr.append("BLNCS.ADD_DEF_CODE_OID ADD_DEF_CODE_OID,");
		sqlStr.append("BLNCS.ADD_DEF_CODE EK_TANIM_KOD,");
		sqlStr.append("BLNCS.ADD_DEF_DESC EK_TANIM_ACIKLAMA,");
		sqlStr.append("TRNS.INST_CODE TALIMAT_KODU,");
		sqlStr.append("TRNS.INST_CODE_DESC TALIMAT_ACIKLAMASI, ");
		sqlStr.append("DECODE(TRNS.GONDEREN_KURUM_KODU,NULL,' ',TRNS.GONDEREN_KURUM_KODU) GONDEREN_KURUM_KODU,");
		sqlStr.append("DECODE(TRNS.GONDEREN_HESAP_NO,NULL,' ',TRNS.GONDEREN_HESAP_NO) GONDEREN_HESAP_NO,");
		sqlStr.append("TRNS.GONDEREN_ALT_HESAP_NO GONDEREN_ALT_HESAP_NO,");
		sqlStr.append("DECODE(TRNS.ALAN_KURUM_KODU,NULL,' ',TRNS.ALAN_KURUM_KODU) ALAN_KURUM_KODU,");
		sqlStr.append("DECODE(TRNS.ALAN_HESAP_NO,NULL,' ',TRNS.ALAN_HESAP_NO) ALAN_HESAP_NO,");
		sqlStr.append("TRNS.ALAN_ALT_HESAP_NO ALAN_ALT_HESAP_NO, LPAD(NVL(TRNS.TRANSACTION_ID,0),15,'0') TRANSACTION_ID ");
		sqlStr.append("FROM ");
		sqlStr.append("( ");
		sqlStr.append("SELECT  ");

		spOut.put("PARAMS", index++, "-1", DATE_1_EKSI_1);
		spOut.put("PARAMS", index++, "-1", DATE_1_EKSI_1);
		spOut.put("PARAMS", index++, "-1", DATE_1_EKSI_1);

		sqlStr.append(sqlHintBakiyeHesap);

		sqlStr.append("MBRS.MBR_ID,");
		sqlStr.append("MBRS.TITLE,");
		sqlStr.append("BLNCS.CSD_ACC_ID_OID,");
		sqlStr.append("BLNCS.MBR_ID_OID, ");
		sqlStr.append("AIM.MBR_ACC_NO,");
		sqlStr.append("BLNCS.BAL_TARIH, ");
		sqlStr.append("BLNCS.ISIN_MIC_OID, ");
		sqlStr.append("MCS.MIC,");
		sqlStr.append("IM.ISIN_OID,");
		sqlStr.append("ISNS.ISIN,");
		sqlStr.append("ISNS.ISIN_DESC,");
		sqlStr.append("BLNCS.ADD_DEF_CODE_OID, ");
		sqlStr.append("SAD.ADD_DEF_CODE,");
		sqlStr.append("SAD.ADD_DEF_DESC,");
		sqlStr.append("SUM(BLNCS.BALANCE) BALANCE ");
		sqlStr.append("FROM ");
		sqlStr.append("BALANCES BLNCS, ");
		sqlStr.append("ACCS_IN_MBRS AIM, ");
		sqlStr.append("MEMBERS MBRS, ");
		sqlStr.append("ISINS_MICS IM,");
		sqlStr.append("MICS MCS,");
		sqlStr.append("ISINS ISNS,");
		sqlStr.append("SEC_ADDITIONAL_DEFS SAD ");
		sqlStr.append("WHERE ");
		sqlStr.append("MBRS.RECORD_STATUS='A' ");
		sqlStr.append("AND AIM.RECORD_STATUS='A' ");
		sqlStr.append("AND IM.RECORD_STATUS='A' ");
		sqlStr.append("AND ISNS.RECORD_STATUS='A' ");
		sqlStr.append("AND MCS.RECORD_STATUS='A' ");
		sqlStr.append("AND BLNCS.CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID ");
		sqlStr.append("AND AIM.MBR_ID_OID=MBRS.OBJID ");
		sqlStr.append("AND BLNCS.ISIN_MIC_OID=IM.OBJID ");
		sqlStr.append("AND IM.MIC_OID=MCS.OBJID ");
		sqlStr.append("AND IM.ISIN_OID=ISNS.OBJID ");
		sqlStr.append("AND IS_LAST IN ('E','H') ");
		sqlStr.append("AND BLNCS.ADD_DEF_CODE_OID=SAD.OBJID ");
		sqlStr.append("AND BLNCS.BAL_TARIH BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");

		spOut.put("PARAMS", index++, "-1", DATE_1);
		spOut.put("PARAMS", index++, "-1", DATE_2);

		if (!MBR_ID.equals("") && !MBR_ACC_NO.equals("")) {
			sqlStr.append("AND BLNCS.CSD_ACC_ID_OID = ? ");
			spOut.put("PARAMS", index++, "-1", csd_acc_id_oid);
		}
		else if (!REGISTRY_NO.equals("")) {
			String a[] = csd_acc_id_oid.split(",");
			sqlStr.append("AND BLNCS.CSD_ACC_ID_OID IN (");
			for (int j = 0; j < a.length; j++) {
				sqlStr.append("?");
				if (j < a.length - 1)
					sqlStr.append(",");
				spOut.put("PARAMS", index++, "-1", a[j].trim());
			}

			sqlStr.append(")  ");
		}
		if (!MBR_ID.equals("")) {
			sqlStr.append("AND MBRS.MBR_ID=? ");
			spOut.put("PARAMS", index++, "-1", MBR_ID);
		}
		if (!MIC.equals("")) {
			sqlStr.append("AND MCS.MIC=? ");
			spOut.put("PARAMS", index++, "-1", MIC);
		}
		if (!ISIN_1.equals("")) {
			sqlStr.append("AND ISNS.ISIN=? ");
			spOut.put("PARAMS", index++, "-1", ISIN_1);
		}
		if (!ADD_DEF_CODE_1.equals("")) {
			sqlStr.append("AND SAD.ADD_DEF_CODE>=? ");
			spOut.put("PARAMS", index++, "-1", ADD_DEF_CODE_1);
		}
		if (!ADD_DEF_CODE_2.equals("")) {
			sqlStr.append("AND SAD.ADD_DEF_CODE<=? ");
			spOut.put("PARAMS", index++, "-1", ADD_DEF_CODE_2);
		}
		sqlStr.append("GROUP BY ");
		sqlStr.append("MBRS.MBR_ID,");
		sqlStr.append("MBRS.TITLE,");
		sqlStr.append("AIM.MBR_ACC_NO,");
		sqlStr.append("BLNCS.BAL_TARIH, ");
		sqlStr.append("BLNCS.CSD_ACC_ID_OID, ");
		sqlStr.append("BLNCS.MBR_ID_OID, ");
		sqlStr.append("BLNCS.ISIN_MIC_OID, ");
		sqlStr.append("MCS.MIC,");
		sqlStr.append("IM.ISIN_OID,");
		sqlStr.append("ISNS.ISIN,");
		sqlStr.append("ISNS.ISIN_DESC,");
		sqlStr.append("BLNCS.ADD_DEF_CODE_OID, ");
		sqlStr.append("SAD.ADD_DEF_CODE,");
		sqlStr.append("SAD.ADD_DEF_DESC ");
		sqlStr.append(") BLNCS, ");

		sqlStr.append("(SELECT   transaction_date, transaction_time, from_csd_acc_id_oid, ");
		sqlStr.append("to_csd_acc_id_oid, gonderen_kurum_kodu, gonderen_hesap_no, ");
		sqlStr.append("gonderen_alt_hesap_no, alan_kurum_kodu, alan_hesap_no, ");
		sqlStr.append("alan_alt_hesap_no, isin_mic_oid, add_def_code_oid, inst_code, ");
		sqlStr.append("inst_code_desc, transaction_id, SUM (amount) amount ");
		sqlStr.append("from ( ");

		sqlStr.append("(SELECT  ");
		sqlStr.append(sqlHintHareketAlanHesap);
		sqlStr.append("TRNS.TRANSACTION_DATE TRANSACTION_DATE,");
		sqlStr.append("TRNS.TRANSACTION_TIME TRANSACTION_TIME,");
		sqlStr.append("NVL(TRNS.FROM_CSD_ACC_ID_OID,'X') FROM_CSD_ACC_ID_OID,");
		sqlStr.append("NVL(TRNS.TO_CSD_ACC_ID_OID,'X') TO_CSD_ACC_ID_OID,");
		sqlStr.append("MBRS_1.MBR_ID GONDEREN_KURUM_KODU,");
		sqlStr.append("AIM_1.MBR_ACC_NO GONDEREN_HESAP_NO,");
		sqlStr.append("SA_1.SUB_ACC_CODE GONDEREN_ALT_HESAP_NO,");
		sqlStr.append("MBRS_2.MBR_ID ALAN_KURUM_KODU,");
		sqlStr.append("AIM_2.MBR_ACC_NO ALAN_HESAP_NO,");
		sqlStr.append("SA_2.SUB_ACC_CODE ALAN_ALT_HESAP_NO,");
		sqlStr.append("TRNS.ISIN_MIC_OID,");
		sqlStr.append("TRNS.ADD_DEF_CODE_OID,");
		sqlStr.append("IC.INST_CODE,");
		sqlStr.append("IC.INST_CODE_DESC, ");
		sqlStr.append("TRNS.TRANSACTION_ID, ");
		sqlStr.append("trns.amount ");
		sqlStr.append("FROM ");
		sqlStr.append("TRANSACTIONS TRNS,");
		sqlStr.append("ISINS_MICS IM,");
		sqlStr.append("MICS MCS,");
		sqlStr.append("ISINS ISNS,");
		sqlStr.append("SEC_ADDITIONAL_DEFS SAD, ");
		sqlStr.append("INST_CODES IC, ");
		sqlStr.append("ACCS_IN_MBRS AIM_1,");
		sqlStr.append("MEMBERS MBRS_1,");
		sqlStr.append("SUB_ACCOUNTS SA_1, ");
		sqlStr.append("ACCS_IN_MBRS AIM_2,");
		sqlStr.append("MEMBERS MBRS_2, ");
		sqlStr.append("SUB_ACCOUNTS SA_2 ");
		sqlStr.append("WHERE ");
		sqlStr.append("TRNS.RECORD_STATUS='A' ");
		sqlStr.append("AND IC.RECORD_STATUS='A' ");
		sqlStr.append("AND IM.RECORD_STATUS='A' ");
		sqlStr.append("AND MCS.RECORD_STATUS='A' ");
		sqlStr.append("AND ISNS.RECORD_STATUS='A' ");
		sqlStr.append("AND SAD.RECORD_STATUS='A' ");
		sqlStr.append("AND AIM_1.RECORD_STATUS ='A' ");
		sqlStr.append("AND MBRS_1.RECORD_STATUS ='A' ");
		sqlStr.append("AND AIM_2.RECORD_STATUS (+)='A' ");
		sqlStr.append("AND MBRS_2.RECORD_STATUS(+)='A' ");
		sqlStr.append("AND SA_1.RECORD_STATUS='A' ");
		sqlStr.append("AND SA_2.RECORD_STATUS='A' ");
		sqlStr.append("AND TRNS.INST_CODE_OID=IC.OBJID ");
		sqlStr.append("AND TRNS.FROM_CSD_ACC_ID_OID=AIM_1.CSD_ACC_ID_OID ");
		sqlStr.append("AND AIM_1.MBR_ID_OID=MBRS_1.OBJID ");
		sqlStr.append("AND TRNS.FROM_SUB_ACC_CODE_OID=SA_1.OBJID ");
		sqlStr.append("AND TRNS.TO_CSD_ACC_ID_OID=AIM_2.CSD_ACC_ID_OID(+) ");
		sqlStr.append("AND AIM_2.MBR_ID_OID=MBRS_2.OBJID(+) ");
		sqlStr.append("AND TRNS.TO_SUB_ACC_CODE_OID=SA_2.OBJID ");
		sqlStr.append("AND TRNS.ISIN_MIC_OID=IM.OBJID ");
		sqlStr.append("AND IM.MIC_OID=MCS.OBJID ");
		sqlStr.append("AND IM.ISIN_OID=ISNS.OBJID ");
		sqlStr.append("AND TRNS.ADD_DEF_CODE_OID=SAD.OBJID ");
		sqlStr.append("AND TRNS.TRANSACTION_DATE BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");

		spOut.put("PARAMS", index++, "-1", DATE_1);
		spOut.put("PARAMS", index++, "-1", DATE_2);

		if (!REGISTRY_NO.equals("")) {
			String a[] = csd_acc_id_oid.split(",");
			sqlStr.append("AND ( TRNS.FROM_CSD_ACC_ID_OID IN (");
			for (int j = 0; j < a.length; j++) {
				sqlStr.append("?");
				if (j < a.length - 1)
					sqlStr.append(",");
				spOut.put("PARAMS", index++, "-1", a[j].trim());
			}

			sqlStr.append(") ) ");
		}
		if (!MBR_ID.equals("")) {
			sqlStr.append("AND ( MBRS_1.MBR_ID=? ) ");
			spOut.put("PARAMS", index++, "-1", MBR_ID);
		}
		if (!MBR_ID.equals("") && !MBR_ACC_NO.equals("")) {
			sqlStr.append("AND ((AIM_1.MBR_ACC_NO=? AND MBRS_1.MBR_ID=?) ) ");
			spOut.put("PARAMS", index++, "-1", MBR_ACC_NO);
			spOut.put("PARAMS", index++, "-1", MBR_ID);
		}
		if (!MIC.equals("")) {
			sqlStr.append("AND MCS.MIC=? ");
			spOut.put("PARAMS", index++, "-1", MIC);
		}
		if (!ISIN_1.equals("")) {
			sqlStr.append("AND ISNS.ISIN=? ");
			spOut.put("PARAMS", index++, "-1", ISIN_1);
		}
		if (!ADD_DEF_CODE_1.equals("")) {
			sqlStr.append("AND SAD.ADD_DEF_CODE>=? ");
			spOut.put("PARAMS", index++, "-1", ADD_DEF_CODE_1);
		}
		if (!ADD_DEF_CODE_2.equals("")) {
			sqlStr.append("AND SAD.ADD_DEF_CODE<=? ");
			spOut.put("PARAMS", index++, "-1", ADD_DEF_CODE_2);
		}

		sqlStr.append(") UNION (SELECT  ");
		sqlStr.append(sqlHintHareketGonderenHesap);
		sqlStr.append("TRNS.TRANSACTION_DATE TRANSACTION_DATE,");
		sqlStr.append("TRNS.TRANSACTION_TIME TRANSACTION_TIME,");
		sqlStr.append("NVL(TRNS.FROM_CSD_ACC_ID_OID,'X') FROM_CSD_ACC_ID_OID,");
		sqlStr.append("NVL(TRNS.TO_CSD_ACC_ID_OID,'X') TO_CSD_ACC_ID_OID,");
		sqlStr.append("MBRS_1.MBR_ID GONDEREN_KURUM_KODU,");
		sqlStr.append("AIM_1.MBR_ACC_NO GONDEREN_HESAP_NO,");
		sqlStr.append("SA_1.SUB_ACC_CODE GONDEREN_ALT_HESAP_NO,");
		sqlStr.append("MBRS_2.MBR_ID ALAN_KURUM_KODU,");
		sqlStr.append("AIM_2.MBR_ACC_NO ALAN_HESAP_NO,");
		sqlStr.append("SA_2.SUB_ACC_CODE ALAN_ALT_HESAP_NO,");
		sqlStr.append("TRNS.ISIN_MIC_OID,");
		sqlStr.append("TRNS.ADD_DEF_CODE_OID,");
		sqlStr.append("IC.INST_CODE,");
		sqlStr.append("IC.INST_CODE_DESC, ");
		sqlStr.append("TRNS.TRANSACTION_ID, ");
		sqlStr.append("trns.amount ");
		sqlStr.append("FROM ");
		sqlStr.append("TRANSACTIONS TRNS,");
		sqlStr.append("ISINS_MICS IM,");
		sqlStr.append("MICS MCS,");
		sqlStr.append("ISINS ISNS,");
		sqlStr.append("SEC_ADDITIONAL_DEFS SAD, ");
		sqlStr.append("INST_CODES IC, ");
		sqlStr.append("ACCS_IN_MBRS AIM_1,");
		sqlStr.append("MEMBERS MBRS_1,");
		sqlStr.append("SUB_ACCOUNTS SA_1, ");
		sqlStr.append("ACCS_IN_MBRS AIM_2,");
		sqlStr.append("MEMBERS MBRS_2, ");
		sqlStr.append("SUB_ACCOUNTS SA_2 ");
		sqlStr.append("WHERE ");
		sqlStr.append("    TRNS.RECORD_STATUS='A' ");
		sqlStr.append("AND IC.RECORD_STATUS='A' ");
		sqlStr.append("AND IM.RECORD_STATUS='A' ");
		sqlStr.append("AND MCS.RECORD_STATUS='A' ");
		sqlStr.append("AND ISNS.RECORD_STATUS='A' ");
		sqlStr.append("AND SAD.RECORD_STATUS='A' ");
		sqlStr.append("AND AIM_1.RECORD_STATUS (+)='A' ");
		sqlStr.append("AND MBRS_1.RECORD_STATUS (+)='A' ");
		sqlStr.append("AND AIM_2.RECORD_STATUS  ='A' ");
		sqlStr.append("AND MBRS_2.RECORD_STATUS  ='A' ");
		sqlStr.append("AND SA_1.RECORD_STATUS='A' ");
		sqlStr.append("AND SA_2.RECORD_STATUS='A' ");
		sqlStr.append("AND TRNS.INST_CODE_OID=IC.OBJID ");
		sqlStr.append("AND TRNS.FROM_CSD_ACC_ID_OID=AIM_1.CSD_ACC_ID_OID(+) ");
		sqlStr.append("AND AIM_1.MBR_ID_OID=MBRS_1.OBJID(+) ");
		sqlStr.append("AND TRNS.FROM_SUB_ACC_CODE_OID=SA_1.OBJID ");
		sqlStr.append("AND TRNS.TO_CSD_ACC_ID_OID=AIM_2.CSD_ACC_ID_OID ");
		sqlStr.append("AND AIM_2.MBR_ID_OID=MBRS_2.OBJID ");
		sqlStr.append("AND TRNS.TO_SUB_ACC_CODE_OID=SA_2.OBJID ");
		sqlStr.append("AND TRNS.ISIN_MIC_OID=IM.OBJID ");
		sqlStr.append("AND IM.MIC_OID=MCS.OBJID ");
		sqlStr.append("AND IM.ISIN_OID=ISNS.OBJID ");
		sqlStr.append("AND TRNS.ADD_DEF_CODE_OID=SAD.OBJID ");
		sqlStr.append("AND TRNS.TRANSACTION_DATE BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");

		spOut.put("PARAMS", index++, "-1", DATE_1);
		spOut.put("PARAMS", index++, "-1", DATE_2);

		if (!REGISTRY_NO.equals("")) {
			String a[] = csd_acc_id_oid.split(",");
			sqlStr.append("AND ( TRNS.TO_CSD_ACC_ID_OID IN (");
			for (int j = 0; j < a.length; j++) {
				sqlStr.append("?");
				if (j < a.length - 1)
					sqlStr.append(",");
				spOut.put("PARAMS", index++, "-1", a[j].trim());
			}

			sqlStr.append(") ) ");
		}
		if (!MBR_ID.equals("")) {
			sqlStr.append("AND ( MBRS_2.MBR_ID=? ) ");
			spOut.put("PARAMS", index++, "-1", MBR_ID);
			sqlStr.append("AND ( TRNS.TO_MBR_ID_OID=? ) ");
			spOut.put("PARAMS", index++, "-1", MBR_ID_OID);
		}
		if (!MBR_ID.equals("") && !MBR_ACC_NO.equals("")) {
			sqlStr.append("AND ((AIM_2.MBR_ACC_NO=? AND MBRS_2.MBR_ID=?)) ");
			spOut.put("PARAMS", index++, "-1", MBR_ACC_NO);
			spOut.put("PARAMS", index++, "-1", MBR_ID);
		}
		if (!MIC.equals("")) {
			sqlStr.append("AND MCS.MIC=? ");
			spOut.put("PARAMS", index++, "-1", MIC);
		}
		if (!ISIN_1.equals("")) {
			sqlStr.append("AND ISNS.ISIN=? ");
			spOut.put("PARAMS", index++, "-1", ISIN_1);
		}
		if (!ADD_DEF_CODE_1.equals("")) {
			sqlStr.append("AND SAD.ADD_DEF_CODE>=? ");
			spOut.put("PARAMS", index++, "-1", ADD_DEF_CODE_1);
		}
		if (!ADD_DEF_CODE_2.equals("")) {
			sqlStr.append("AND SAD.ADD_DEF_CODE<=? ");
			spOut.put("PARAMS", index++, "-1", ADD_DEF_CODE_2);
		}
		sqlStr.append(")) GROUP BY ");
		sqlStr.append("TRANSACTION_DATE,");
		sqlStr.append("TRANSACTION_TIME,");
		sqlStr.append("FROM_CSD_ACC_ID_OID,");
		sqlStr.append("TO_CSD_ACC_ID_OID,");
		sqlStr.append("gonderen_kurum_kodu, ");
		sqlStr.append("gonderen_hesap_no, ");
		sqlStr.append("gonderen_alt_hesap_no, ");
		sqlStr.append("alan_kurum_kodu, ");
		sqlStr.append("alan_hesap_no, ");
		sqlStr.append("alan_alt_hesap_no, ");
		sqlStr.append("ISIN_MIC_OID,");
		sqlStr.append("ADD_DEF_CODE_OID,");
		sqlStr.append("TRANSACTION_ID, ");
		sqlStr.append("INST_CODE,");
		sqlStr.append("INST_CODE_DESC ");
		sqlStr.append(") TRNS ");
		sqlStr.append("WHERE ");
		sqlStr.append("    BLNCS.BAL_TARIH=TRNS.TRANSACTION_DATE ");
		sqlStr.append("AND BLNCS.ISIN_MIC_OID=TRNS.ISIN_MIC_OID ");
		sqlStr.append("AND BLNCS.ADD_DEF_CODE_OID=TRNS.ADD_DEF_CODE_OID ");
		sqlStr.append("AND ( ");
		sqlStr.append("      BLNCS.CSD_ACC_ID_OID=TRNS.FROM_CSD_ACC_ID_OID ");
		sqlStr.append("      OR ");
		sqlStr.append("      BLNCS.CSD_ACC_ID_OID=TRNS.TO_CSD_ACC_ID_OID ");
		sqlStr.append("    ) ");

		sqlStr.append(" UNION ");
		sqlStr.append("SELECT   mbrs.mbr_id, mbrs.title,aim.mbr_acc_no,blncs.csd_acc_id_oid, ");
		sqlStr.append("BLNCS.MBR_ID_OID MBR_ID_OID, ");
		sqlStr.append("to_char(blncs.bal_tarih,'dd/mm/yyyy'),");
		sqlStr.append("NVL(( ");
		sqlStr.append("SELECT  ");

		sqlStr.append(sqlHintBakiyeDevir);

		sqlStr.append("ROUND(SUM(BALANCE),3) BALANCE_DEVIR ");
		sqlStr.append("FROM ");
		sqlStr.append("BALANCES ");
		sqlStr.append("WHERE ");
		sqlStr.append("    CSD_ACC_ID_OID=BLNCS.CSD_ACC_ID_OID ");
		sqlStr.append("AND ISIN_MIC_OID=BLNCS.ISIN_MIC_OID ");
		sqlStr.append("AND ADD_DEF_CODE_OID=BLNCS.ADD_DEF_CODE_OID ");
		sqlStr.append("AND IS_LAST IN ('E','H') ");
		sqlStr.append("AND (((VALID_UNTIL-1)=TO_DATE(?,'YYYYMMDD')) OR ");
		sqlStr.append("     (BAL_TARIH<=TO_DATE(?,'YYYYMMDD') AND VALID_UNTIL>TO_DATE(?,'YYYYMMDD'))) ");
		sqlStr.append("),0) BALANCE_DEVIR, ");
		sqlStr.append("SUM (blncs.balance) balance ,0,0,' ',' ', ");
		sqlStr.append("blncs.isin_mic_oid, ");
		sqlStr.append("mcs.mic, im.isin_oid, isns.isin, isns.isin_desc, ");
		sqlStr.append("blncs.add_def_code_oid, sad.add_def_code, sad.add_def_desc, ");
		sqlStr.append("' ',' ',' ',' ',' ',' ',' ',' ',LPAD('0',15,'0')  ");
		sqlStr.append("FROM balances blncs, ");
		sqlStr.append("accs_in_mbrs aim, ");
		sqlStr.append("members mbrs, ");
		sqlStr.append("isins_mics im, ");
		sqlStr.append("mics mcs, ");
		sqlStr.append("isins isns,  ");
		sqlStr.append("sec_additional_defs sad ");
		sqlStr.append("WHERE mbrs.record_status = 'A' ");
		sqlStr.append("AND aim.record_status = 'A' ");
		sqlStr.append("AND im.record_status = 'A' ");
		sqlStr.append("AND isns.record_status = 'A' ");
		sqlStr.append("AND mcs.record_status = 'A' ");
		sqlStr.append("AND blncs.csd_acc_id_oid = aim.csd_acc_id_oid ");
		sqlStr.append("AND aim.mbr_id_oid = mbrs.objid ");
		sqlStr.append("AND blncs.isin_mic_oid = im.objid ");
		sqlStr.append("AND im.mic_oid = mcs.objid ");
		sqlStr.append("AND im.isin_oid = isns.objid ");
		sqlStr.append("AND blncs.IS_LAST ='E' ");
		sqlStr.append("AND blncs.add_def_code_oid = sad.objid ");
		sqlStr.append("AND (((VALID_UNTIL-1)=TO_DATE(?,'YYYYMMDD')) OR ");
		sqlStr.append("(BAL_TARIH<=TO_DATE(?,'YYYYMMDD') AND VALID_UNTIL>TO_DATE(?,'YYYYMMDD'))) ");

		spOut.put("PARAMS", index++, "-1", DATE_1_EKSI_1);
		spOut.put("PARAMS", index++, "-1", DATE_1_EKSI_1);
		spOut.put("PARAMS", index++, "-1", DATE_1_EKSI_1);
		spOut.put("PARAMS", index++, "-1", DATE_1_EKSI_1);
		spOut.put("PARAMS", index++, "-1", DATE_1_EKSI_1);
		spOut.put("PARAMS", index++, "-1", DATE_1_EKSI_1);

		if (!MBR_ID.equals("") && !MBR_ACC_NO.equals("")) {
			sqlStr.append("AND BLNCS.CSD_ACC_ID_OID = ? ");
			spOut.put("PARAMS", index++, "-1", csd_acc_id_oid);
		}
		else if (!REGISTRY_NO.equals("")) {
			String a[] = csd_acc_id_oid.split(",");
			sqlStr.append("AND BLNCS.CSD_ACC_ID_OID IN (");
			for (int j = 0; j < a.length; j++) {
				sqlStr.append("?");
				if (j < a.length - 1)
					sqlStr.append(",");
				spOut.put("PARAMS", index++, "-1", a[j].trim());
			}

			sqlStr.append(")  ");
		}
		if (!MBR_ID.equals("")) {
			sqlStr.append("AND MBRS.MBR_ID=? ");
			spOut.put("PARAMS", index++, "-1", MBR_ID);
		}
		if (!MIC.equals("")) {
			sqlStr.append("AND MCS.MIC=? ");
			spOut.put("PARAMS", index++, "-1", MIC);
		}
		if (!ISIN_1.equals("")) {
			sqlStr.append("AND ISNS.ISIN=? ");
			spOut.put("PARAMS", index++, "-1", ISIN_1);
		}
		if (!ADD_DEF_CODE_1.equals("")) {
			sqlStr.append("AND SAD.ADD_DEF_CODE>=? ");
			spOut.put("PARAMS", index++, "-1", ADD_DEF_CODE_1);
		}
		if (!ADD_DEF_CODE_2.equals("")) {
			sqlStr.append("AND SAD.ADD_DEF_CODE<=? ");
			spOut.put("PARAMS", index++, "-1", ADD_DEF_CODE_2);
		}
		sqlStr.append("group by mbrs.mbr_id, mbrs.title, blncs.csd_acc_id_oid, ");
		sqlStr.append("BLNCS.MBR_ID_OID, ");
		sqlStr.append("aim.mbr_acc_no, blncs.bal_tarih, blncs.isin_mic_oid, ");
		sqlStr.append("mcs.mic, im.isin_oid, isns.isin, isns.isin_desc, ");
		sqlStr.append("blncs.add_def_code_oid, sad.add_def_code, sad.add_def_desc ");
		sqlStr.append("having sum(balance)>0 ");
		sqlStr.append("ORDER BY 1,3,14,16,19,29 ");

		spOut.put("SQL_STR", sqlStr.toString());
		spOut.put("REGISTRY_NO", REGISTRY_NO);
		spOut.put("MBR_ID", MBR_ID);
		spOut.put("MBR_ACC_NO", MBR_ACC_NO);
		spOut.put("MIC", MIC);
		spOut.put("ISIN_1", ISIN_1);
		spOut.put("ADD_DEF_CODE_1", ADD_DEF_CODE_1);
		spOut.put("ADD_DEF_CODE_2", ADD_DEF_CODE_2);
		spOut.put("DATE_1", bagIn.get("DATE_1").toString());
		spOut.put("DATE_2", DATE_2);
		spOut.put("FROM", bagIn.get("FROM").toString());

		return spOut;
	}
}