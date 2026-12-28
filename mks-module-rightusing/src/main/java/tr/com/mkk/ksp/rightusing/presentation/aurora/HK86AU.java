package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUserCandidate;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class HK86AU extends AuroraScreenUI {
	
	private static final int		SCREEN_MAX_ROW_COUNT 	= 1000;
	private static final String		BAG_PARAM_CANDIDATE_LIST = "CANDIDATE_LIST";
	private static final String[] 	DATA_HEADERS = new String[] {
																"Hak Kullanım Ref No",
																"Hak Kullanım Tarihi",
																"Üye",
																"Hesap",
																"Althesap", 
																"MIC",
																"ISIN",
																"Ek Tanım",
																"Bakiye",
																"Hak Kullanım Tipi",
																"İntifa Verilecek Üye",
																"İntifa Verilecek Hesap",
																"Durum",
																"Hata" };
	
	private static final String[] 	DATA_BAG_PARAMS = new String[] { 
																"OBJID", 
																"RU_REF_OID",
																"RU_REFNO",
																"RU_DATE",
																"MBR_ID",
																"ACC_NO",
																"SUB_ACC_CODE", 
																"MIC",
																"ISIN",
																"ADD_DEF_CODE",
																"BALANCE",
																"RU_TYPE",
	        													"USUFRUCTARY_MBR_ID",
	        													"USUFRUCTARY_ACC_NO",
	        													"OP_STAT",
	        													"ERROR_DESC" };
	

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK86_GET_CANDIDATE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK86_GET_CANDIDATE_LIST)
	public static CSBag getCandidateList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			String ruRefNo 		= inBag.get("RU_REF_NO").toString();
			String opStat		= inBag.get("OP_STAT").toString();
			String capIncDate	= inBag.get("CAP_INC_DATE").toString();
			String transDate 	= inBag.get("TRANS_DATE").toString();
			boolean isForCSV 	= inBag.get("IS_FOR_CSV").toBoolean();
			
			if (isForCSV)
				askForPrivilage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK86_DOWNLOAD_AS_FILE, true);
			
			if(StringUtils.isBlank(ruRefNo) && StringUtils.isBlank(capIncDate) && StringUtils.isBlank(transDate))
				ExceptionHandler.throwCSException("Kayıt Tarihi, İşlem Tarihi veya Hak Kullanım Ref No bilgilerinden en az biri girilmelidir");
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT src.OBJID, sri.OBJID RU_INFO_OID, sri.RU_REFNO, to_char(src.RU_DATE,'dd.mm.yyyy'), mem1.MBR_ID, aim.MBR_ACC_NO, suba.SUB_ACC_CODE, mic.MIC, isin.ISIN, sad.ADD_DEF_CODE, ");
			if(isForCSV) // Binlik ayrac olmasin
				queryBuilder.append("   TO_CHAR(src.BALANCE, '999999999999990D999'), ");
			else
				queryBuilder.append("   TO_CHAR(src.BALANCE, '999G999G999G999G990D999'), ");
			queryBuilder.append("       decode(src.RU_TYPE, 15, 'Brüt Temettü', 16, 'Net Temettü', ''),");
			queryBuilder.append("       mem2.MBR_ID U_MBR_ID, uaim.MBR_ACC_NO U_MBR_ACC_NO, src.OP_STAT, err.ERROR_CODE || ' - ' || err.ERROR_DESC ");
			queryBuilder.append("  FROM SEC_RIGHT_CANDIDATES src, SEC_RU_INFOS sri, ACCS_IN_MBRS aim, ACCS_IN_MBRS uaim, SUB_ACCOUNTS suba, MEMBERS mem1, MEMBERS mem2, ");
			queryBuilder.append("       MICS mic, ISINS isin, ISINS_MICS ism, SEC_ADDITIONAL_DEFS sad, ERROR_CODES err ");
			queryBuilder.append(" WHERE src.RECORD_STATUS       = 'A' ");
			queryBuilder.append("   AND sri.RECORD_STATUS       = 'A' ");
			queryBuilder.append("   AND aim.RECORD_STATUS  (+)  = 'A' ");
			queryBuilder.append("   AND uaim.RECORD_STATUS (+)  = 'A' ");
			queryBuilder.append("   AND mem1.RECORD_STATUS (+)  = 'A' ");
			queryBuilder.append("   AND mem2.RECORD_STATUS (+)  = 'A' ");
			queryBuilder.append("   AND err.RECORD_STATUS  (+)  = 'A' ");
			queryBuilder.append("   AND suba.RECORD_STATUS      = 'A' ");
			queryBuilder.append("   AND mic.RECORD_STATUS       = 'A' ");
			queryBuilder.append("   AND isin.RECORD_STATUS      = 'A' ");
			queryBuilder.append("   AND ism.RECORD_STATUS       = 'A' ");
			queryBuilder.append("   AND sad.RECORD_STATUS       = 'A' ");
			queryBuilder.append("   AND src.RU_INFOS_OID        = sri.OBJID ");
			queryBuilder.append("   AND aim.CSD_ACC_ID_OID  (+) = src.CSD_ACC_ID_OID ");
			queryBuilder.append("   AND uaim.CSD_ACC_ID_OID (+) = src.USUFRUCTARY_ACC_ID_OID ");
			queryBuilder.append("   AND mem1.OBJID          (+) = aim.MBR_ID_OID ");
			queryBuilder.append("   AND mem2.OBJID          (+) = uaim.MBR_ID_OID ");
			queryBuilder.append("   AND err.OBJID           (+) = src.ERROR_CODE_OID ");
			queryBuilder.append("   AND suba.OBJID              = src.SUB_ACC_CODE_OID ");
			queryBuilder.append("   AND ism.OBJID               = src.ISIN_MIC_OID ");
			queryBuilder.append("   AND isin.OBJID              = ism.ISIN_OID ");
			queryBuilder.append("   AND mic.OBJID               = ism.MIC_OID ");
			queryBuilder.append("   AND sad.OBJID               = src.ADD_DEF_CODE_OID ");
			
			// Criterias
			if (StringUtils.isNotBlank(ruRefNo))
				queryBuilder.append(" AND sri.RU_REFNO         = :ruRefNo");
			
			if (StringUtils.isNotBlank(opStat))
				queryBuilder.append(" AND src.OP_STAT          = :opStat");
			
			if (StringUtils.isNotBlank(capIncDate))
				queryBuilder.append(" AND sri.CAP_INC_DATE     = :capIncDate");
			
			if (StringUtils.isNotBlank(transDate))
				queryBuilder.append(" AND sri.TRANS_DATE       = :transDate");
			
			queryBuilder.append(" ORDER BY sri.RU_REFNO, src.RU_DATE, mem1.MBR_ID, aim.MBR_ACC_NO, suba.SUB_ACC_CODE, sad.ADD_DEF_CODE");
			
			Query<Object[]> candidateQuery = session.createSQLQuery(queryBuilder.toString());
			if(!isForCSV)
				candidateQuery.setMaxResults(SCREEN_MAX_ROW_COUNT);
			
			// Criteria values
			if (StringUtils.isNotBlank(ruRefNo))
				candidateQuery.setParameter("ruRefNo", ruRefNo);

			if (StringUtils.isNotBlank(opStat))
				candidateQuery.setParameter("opStat", opStat);

			if (StringUtils.isNotBlank(capIncDate))
				candidateQuery.setParameter("capIncDate", new MKKDateTime(capIncDate).getTime());

			if (StringUtils.isNotBlank(transDate))
				candidateQuery.setParameter("transDate", new MKKDateTime(transDate).getTime());
			
			// Get candidateList
			List<Object[]> candidateList = candidateQuery.list();
			
			// For CSV
			List<String> csvRowList = new ArrayList<>();
			StringBuilder csvContentBuilder = new StringBuilder();
			csvContentBuilder.append(StringUtils.join(DATA_HEADERS, KSPConstants.CSV_DELIMITER)).append(KSPConstants.CSV_END_OF_LINE);
			
			String value;
			int rowIndex = 0;
			for (Object[] rowData : candidateList) {
				for (int paramNo = 0; paramNo < DATA_BAG_PARAMS.length; paramNo++) {
					value = rowData[paramNo] != null ? String.valueOf(rowData[paramNo]) : "";
					if (isForCSV && paramNo > 1)
						csvRowList.add(value.trim());
					else
						outBag.put(BAG_PARAM_CANDIDATE_LIST, rowIndex, DATA_BAG_PARAMS[paramNo], value);
				}

				rowIndex++;

				// Append CSV Row
				if (isForCSV) {
					csvContentBuilder.append(StringUtils.join(csvRowList, KSPConstants.CSV_DELIMITER)).append(KSPConstants.CSV_END_OF_LINE);
					csvRowList.clear();
				}
			}

			if (isForCSV)
				outBag.put("CSV_CONTENT", Base64Util.getBase64Encoder(csvContentBuilder.toString().getBytes(StandardCharsets.UTF_8)));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK86_REPROCESS_CANDIDATES)
	public static CSBag reProcessCandidates(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			SP commonSP = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK86_REPROCESS_FAILED_RECORD);
			
			Session session = HibernateUtil.getSession();
			
			// Group records with ruRefOid for packaging
			String ruRefOid;
			String ruCandidateOid;
			RightUserCandidate candidate;
			Map<String, List<String>> ruInfoRecordMap = new HashMap<>();
			for (int i = 0; i < inBag.getSize(BAG_PARAM_CANDIDATE_LIST); i++) {
				if (inBag.get(BAG_PARAM_CANDIDATE_LIST, i, "SELECTED").toBoolean()) {
					ruRefOid 		= inBag.get(BAG_PARAM_CANDIDATE_LIST, i, "RU_REF_OID").toString();
					ruCandidateOid	= inBag.get(BAG_PARAM_CANDIDATE_LIST, i, "OBJID").toString();

					candidate = session.get(RightUserCandidate.class, ruCandidateOid);
					if(!KSPConstants.OP_STAT_HATA.equals(candidate.getOpStat()))
						ExceptionHandler.throwCSException("Yeniden işlenecek kaydın durumu \"HT-Hatalı\" olmalıdır");
					
					if (!ruInfoRecordMap.containsKey(ruRefOid))
						ruInfoRecordMap.put(ruRefOid, new ArrayList<>());

					// Append ruCandidateOid
					ruInfoRecordMap.get(ruRefOid).add(ruCandidateOid);
				}
			}

			String ruInfoOid = "";
			RuInfoDivident ruInfoDiv;
			int totalRecordCount = 0;
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamValue(RightUsingConstants.GENERAL_PARAM_HK118_PACKAGE_SIZE, "100"));
			
			commonSP.put(RightUsingConstants.PARAM_KEY_UPDATE_SEC_RU_INFO, true);
			for (Entry<String, List<String>> ruInfoRecords : ruInfoRecordMap.entrySet()) {
				ruInfoOid = ruInfoRecords.getKey();
				ruInfoDiv = RightUsingUtil.getRUInfoDividentByRuRefOid(ruInfoOid);
				
				// Common parameters
				commonSP.put(RightUsingConstants.PARAM_KEY_RU_INFO_OID, ruInfoOid);
				commonSP.put(RightUsingConstants.PARAM_KEY_RU_DIV_NET_RATIO, ruInfoDiv.getDividentRatio());
				commonSP.put(RightUsingConstants.PARAM_KEY_RU_DIV_GROSS_RATIO, ruInfoDiv.getDividentBrutRatio());
				
				PackageUtil.doObjidPackaging(ruInfoRecords.getValue(),
				        packageSize,
				        commonSP,
				        RightUsingConstants.PURPOSE_HK86_REPROCESS_FAILED_RECORD,
				        JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE,
				        MksServiceEnum.MKK_HK_118_PROCESS_PACKAGES,
				        RightUserCandidate.class,
				        true);

				
				totalRecordCount += ruInfoRecords.getValue().size();
				MkkLogger.log(MkkLevel.INFO, ruInfoRecords.getValue().size() + " adet mesaj çalıştırılmak üzere kuyruğa yollandı. ruInfoOid: " + ruInfoOid);
			}
			
			createSuccessScreenMessage(outBag, commonSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID), "Görev başarılı olarak çalıştırıldı. Toplam " + totalRecordCount + " adet kayıt paketlenerek kuyruğa yollandı.");
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

}
