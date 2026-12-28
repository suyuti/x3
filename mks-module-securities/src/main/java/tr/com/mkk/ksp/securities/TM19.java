package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BIST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCHANGE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FREE_FLOAT_RATIO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INDEX_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INDEX_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISINS_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKAS_GRUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_NUMBER_OF_SHARES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TVS_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_WEIGHT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_WEIGHTING_FACTOR;

import java.io.File;
import java.io.StringReader;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MicEndeksModel;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.IsinEndeks;
import tr.com.mkk.ksp.securities.orm.MicEndeks;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM19 {

	private static final String FILE_NAME_PREFIX = "endeks_agirlik_ds_genel_";
	private static final String SP_PARAM_INDEX_INFO_LIST = "INDEX_INFO_LIST";
	private String arrow = " ] >> ";
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM19_PROCESS_BIST_MESSAGE_CSV)
	public SP processBistMessageCSV(SP spIn) throws KSPException {
		CsvReader csv = null;
		HashMap<String, SP> indexMap = new HashMap<>();
		HashMap<String, String> indexForDBMap = new HashMap<>();
		SP spOut = new SP();
		String fileName = "";
		int orderSum = 0;
		try {

			String today = new MKKDateTime(true).toDateString();
			boolean isSettlementDefined = SettlementCalendarUtil.isSettlementDateDefined(today, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);

			if (!isSettlementDefined) {
				spOut.put("RUN_DESC", "Çalışma zamanı (" + new MKKDateTime(today).toDateString("/") + ") nakit piyasası tarihi olmadığı için görev çalıştırılmadı! ");
				return spOut;
			}

			String orderIndex = "";
			String indexDate;
			String indexCode;
			String indexDesc;
			String exhangeCode;
			String tvsGroupCode;
			String exhangeGroupCode;
			String csvRow;
			String totalNumberOfShares;
			String freeFloatRation;
			String weightingFactor;
			String weight;

			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			MKKDateTime fileDate = new MKKDateTime(true);
			boolean isExchangeDateDefined = false;
			while (!isExchangeDateDefined) {
				fileDate = MKKDateTimeUtil.addDays(fileDate, -1);
				isExchangeDateDefined = SettlementCalendarUtil.isSettlementDateDefined(fileDate.toDateString(), KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
			}

			if (spIn.existsAndNotBlank(PARAM_KEY_DATE))
				fileName = FILE_NAME_PREFIX + spIn.getAsString(PARAM_KEY_DATE) + ".csv";
			else
				fileName = FILE_NAME_PREFIX + fileDate.toDateString() + ".csv";

			// Get CSV file from FTP
			File fileFromFTP = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_TM19_ISIN_ENDEKS, fileName, null);
			String ftpCSVContent = FileUtil.readTextFile(fileFromFTP, KSPConstants.ENCODING_ISO_8859_9);

			csv = new CsvReader(new StringReader(ftpCSVContent), ';');

			int i = 0;
			int rowNum;
			while (csv.readRecord()) {
				if (i++ < 2) // For ignore 2 line header
					continue;

				orderSum++;
				orderIndex = String.valueOf(i - 2);
				csvRow = orderIndex + ";" + csv.getRawRecord();

				String logPrefix = "";

				try {
					indexDate = csv.get(0);
					indexCode = csv.get(1);
					indexDesc = csv.get(2);
					exhangeGroupCode = csv.get(9);
					exhangeCode = exhangeGroupCode.substring(0, exhangeGroupCode.indexOf("."));
					tvsGroupCode = exhangeGroupCode.substring(exhangeGroupCode.indexOf(".") + 1);
					totalNumberOfShares = csv.get(11);
					freeFloatRation = csv.get(13);
					weightingFactor = csv.get(14);
					weight = csv.get(15);

					logPrefix = "processBistMessageCSV exhangeCode[ " + exhangeCode + " ] indexCode[ " + indexCode + arrow;

					if (!indexForDBMap.containsKey(exhangeCode + "#" + indexCode + "#" + tvsGroupCode)) {
						indexForDBMap.put(exhangeCode + "#" + indexCode + "#" + tvsGroupCode, "");
						// Group by exhangeGroupCode (HALKB.E)
						if (!indexMap.containsKey(exhangeGroupCode)) {
							SP indexSP = new SP(spIn);
							indexSP.setServiceName(MksServiceEnum.SECURITIES_TM19_PROCESS_ISIN_ENDEKS);

							SP isinsMicSP = new SP();
							isinsMicSP.put(PARAM_KEY_EXCH_CODE, exhangeCode);
							isinsMicSP.put(PARAM_KEY_TAKAS_GRUP_CODE, tvsGroupCode);
							isinsMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
							isinsMicSP = ServiceExecuter.execute(isinsMicSP);
							if (!(isinsMicSP.existsKey(PARAM_KEY_ISIN_MIC_OID)))
								throw new KSPException(ErrorConstants.TM20_errorCode, "Borsa Kodu ve Grup kodu bazında ISIN_MIC tanımlı olmalıdır");

							indexSP.put(PARAM_KEY_EXCHANGE_CODE, exhangeCode);
							indexSP.put(PARAM_KEY_TAKAS_GRUP_CODE, tvsGroupCode);
							indexSP.put(PARAM_KEY_ISINS_MIC_OID, isinsMicSP.getAsString(PARAM_KEY_ISIN_MIC_OID));

							indexMap.put(exhangeGroupCode, indexSP);
						}

						SP indexSP = indexMap.get(exhangeGroupCode);
						rowNum = indexSP.getSize(SP_PARAM_INDEX_INFO_LIST);
						indexSP.put(SP_PARAM_INDEX_INFO_LIST, rowNum, PARAM_KEY_CSV_ROW, csvRow);
						indexSP.put(SP_PARAM_INDEX_INFO_LIST, rowNum, PARAM_KEY_ORDER_INDEX, orderIndex);
						indexSP.put(SP_PARAM_INDEX_INFO_LIST, rowNum, PARAM_KEY_BIST_DATE, indexDate);
						indexSP.put(SP_PARAM_INDEX_INFO_LIST, rowNum, PARAM_KEY_INDEX_CODE, indexCode);
						indexSP.put(SP_PARAM_INDEX_INFO_LIST, rowNum, PARAM_KEY_INDEX_DESC, indexDesc);
						indexSP.put(SP_PARAM_INDEX_INFO_LIST, rowNum, PARAM_KEY_EXCHANGE_CODE, exhangeCode);
						indexSP.put(SP_PARAM_INDEX_INFO_LIST, rowNum, PARAM_KEY_TVS_GROUP_CODE, tvsGroupCode);
						indexSP.put(SP_PARAM_INDEX_INFO_LIST, rowNum, PARAM_KEY_TOTAL_NUMBER_OF_SHARES, StringUtils.isNotBlank(totalNumberOfShares) ? new BigDecimal(totalNumberOfShares.replace("\\.", "")) : BigDecimal.ZERO);
						indexSP.put(SP_PARAM_INDEX_INFO_LIST, rowNum, PARAM_KEY_FREE_FLOAT_RATIO, StringUtils.isNotBlank(freeFloatRation) ? new BigDecimal(freeFloatRation) : BigDecimal.ZERO);
						indexSP.put(SP_PARAM_INDEX_INFO_LIST, rowNum, PARAM_KEY_WEIGHTING_FACTOR, StringUtils.isNotBlank(weightingFactor) ? new BigDecimal(weightingFactor.replace("\\.", "")) : BigDecimal.ZERO);
						indexSP.put(SP_PARAM_INDEX_INFO_LIST, rowNum, KSPParameterConstants.PARAM_KEY_WEIGHT, StringUtils.isNotBlank(weight) ? new BigDecimal(weight) : BigDecimal.ZERO);
					}
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + "Hata alindi !!", e);
					MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, orderIndex, csvRow, e);
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Hata alindi : ", e);
			SecuritiesUtil.call_NOTIFICATIONInNewTx(spIn, "0", new KSPException(e).getCode(), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null)
				csv.close();
		}

		for (SP serviceSP : indexMap.values()) {
			try {
				ServiceExecuter.executeInNewTx(serviceSP);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "processBistMessageCSV exhangeCode [ " + serviceSP.getAsString(PARAM_KEY_EXCHANGE_CODE) + arrow, e);
			}
		}
		if (!indexForDBMap.isEmpty()) {
			try {

				StringBuilder sb = new StringBuilder("");
				Session session = HibernateUtil.getSession();

				String cancelMsgOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

				sb.append("    SELECT     DISTINCT IM.EXCH_CODE || '#' || M.ENDEKS_CODE || '#' || IM.GROUP_CODE ");
				sb.append("      FROM     ISIN_ENDEKS i, ISINS_MICS im, MIC_ENDEKS m                            ");
				sb.append("     WHERE     I.ISIN_MIC_OID = IM.OBJID                                             ");
				sb.append("       AND     M.OBJID = I.MIC_ENDEKS_OID                                            ");
				sb.append("       AND     I.RECORD_STATUS = 'A'                                                 ");
				sb.append("       AND     IM.RECORD_STATUS = 'A'                                                ");
				sb.append("       AND     M.RECORD_STATUS = 'A'                                                 ");
				sb.append("       AND     I.OP_STAT = 'GR'                                                      ");

				List<String> list = session.createSQLQuery(sb.toString()).list();

				for (String key : list) {
					if (!indexForDBMap.containsKey(key)) {
						String[] params = key.split("#");
						
						SP sp = new SP();						
						sp.setServiceName(MksServiceEnum.SECURITIES_TM19_GET_AND_UPDATE_ISIN_ENDEKS);
						sp.putObject("PARAMS", params);
						sp.put("CANCEL_MSG_OID", cancelMsgOid);
						sp = ServiceExecuter.execute(sp);						
					}
				}
			}

			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "processBistMessageCSV delete remain indexCode from DB ", e);
			}
		}
		else {
			MkkLogger.log(MkkLevel.WARN, fileName + " >> adlı dosyanın içeriği  boş !");
			spOut.put("RUN_DESC", "Aktarılan dosyanın içeriği boş olduğu için işlem yapılamadı! ");
		}
		spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);

		return spOut;

	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM19_GET_AND_UPDATE_ISIN_ENDEKS)
	public void getAndUpdateIsinEndeks(SP spin) throws KSPException, DaoException{

		try {
			Session session = HibernateUtil.getSession();
			String[] params = (String[]) spin.getAsObject("PARAMS");
			String cancelMsgOid = spin.getAsString("CANCEL_MSG_OID");
			
			StringBuilder sb = new StringBuilder();			
			sb.append("     select                                                                 ");
			sb.append("                i                                                           ");
			sb.append("       from                                                                 ");
			sb.append("                IsinEndeks i,                                               ");
			sb.append("                IsinsMic im,                                                ");
			sb.append("                MicEndeks m                                                 ");
			sb.append("      where                                                                 ");
			sb.append("                i.isinMicOid = im.objid                                     ");
			sb.append("        and     m.objid = i.endeksOid                                       ");
			sb.append("        and     im.exchCode = :exchCode                                     ");
			sb.append("        and     m.endeksCode = :endeksCode                                  ");
			sb.append("        and     im.groupCode = :groupCode                                   ");
			sb.append("        and     i.opStat = :opStat                                          ");
			
			Query<IsinEndeks> query = session.createQuery(sb.toString());
			query.setParameter("exchCode", params[0]);
			query.setParameter("endeksCode", params[1]);
			query.setParameter("groupCode", params[2]);
			query.setParameter("opStat", KSPConstants.OP_STAT_GIRIS);

			List<IsinEndeks> isinEndeksList = query.list();

			for (IsinEndeks isinEndeks : isinEndeksList) {
				isinEndeks.setOpStat(KSPConstants.OP_STAT_IPTAL);
				isinEndeks.setCancelMsgIdOid(cancelMsgOid);
				EntityUtil.saveOrUpdateEntity(isinEndeks);
			}				
			session.flush();
			
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		
	}
	
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM19_PROCESS_ISIN_ENDEKS)
	public SP processIsinEndeks(SP spin) throws KSPException {
		try {
	
			String messageOid  = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String exhangeCode = spin.getAsString(PARAM_KEY_EXCHANGE_CODE);
			String isinsMicOid = spin.getAsString(PARAM_KEY_ISINS_MIC_OID);
			String logPrefix   = "processIsinEndeks exhangeCode[ " + exhangeCode + arrow;

			boolean isExists;
			String tempIndexCode;
			String currentIndexCode;

			MkkLogger.log(MkkLevel.INFO, logPrefix + " isinsMicOid: " + isinsMicOid);

			List<IsinEndeks> isinEndekList = SecuritiesUtil.getIsinEndekList(isinsMicOid);

			for (IsinEndeks isinEndeks : isinEndekList) {

				MkkLogger.log(MkkLevel.INFO, logPrefix + " isinEndeks: " + isinEndeks.getObjid());

				isExists = false;
				currentIndexCode = CacheHelper.getCacheByOid(isinEndeks.getEndeksOid(), MicEndeks.class).getEndeksCode();
				MkkLogger.log(MkkLevel.INFO, logPrefix + " currentIndexCode : " + currentIndexCode);
				for (int i = 0; i < spin.getSize(SP_PARAM_INDEX_INFO_LIST); i++) {
					tempIndexCode = spin.getAsString(SP_PARAM_INDEX_INFO_LIST, i, PARAM_KEY_INDEX_CODE);
					MkkLogger.log(MkkLevel.INFO, logPrefix + " tempIndexCode : " + tempIndexCode);
					if (tempIndexCode.equals(currentIndexCode)) {
						isExists = true;
						spin.put(SP_PARAM_INDEX_INFO_LIST, i, "EXISTS", true);
						break;
					}
					else {
						MkkLogger.log(MkkLevel.INFO, logPrefix + " currentIndexCode : " + currentIndexCode + " tempIndexCode : " + tempIndexCode + " farklı!");
					}
				}

				if (!isExists) {
					isinEndeks.setOpStat(KSPConstants.OP_STAT_IPTAL);
					isinEndeks.setCancelMsgIdOid(messageOid);
					EntityUtil.saveOrUpdateEntity(isinEndeks);
					MkkLogger.log(MkkLevel.INFO, logPrefix + "silinen isinEndeksOid : " + isinEndeks.getObjid());
				}
				else {
					MkkLogger.log(MkkLevel.INFO, logPrefix + "silinmedi isinEndeksOid : " + isinEndeks.getObjid());
				}
			}

			String csvRow = "";
			String orderIndex = "";
			SP createNewIsinEndeksSP;
			for (int i = 0; i < spin.getSize(SP_PARAM_INDEX_INFO_LIST); i++) {
				try {
					logPrefix = "processIsinEndeks exhangeCode[ " + exhangeCode + " ] indexCode[ " + spin.getAsString(SP_PARAM_INDEX_INFO_LIST, i, PARAM_KEY_INDEX_CODE) + arrow;

					csvRow = spin.getAsString(SP_PARAM_INDEX_INFO_LIST, i, PARAM_KEY_CSV_ROW);
					orderIndex = spin.getAsString(SP_PARAM_INDEX_INFO_LIST, i, PARAM_KEY_ORDER_INDEX);

					if (spin.existsAndNotBlank(SP_PARAM_INDEX_INFO_LIST, i, "EXISTS")) {
						MkkLogger.log(MkkLevel.INFO, logPrefix + "Endeks bilgilerinde degisiklik yok.");
					}
					else {
						createNewIsinEndeksSP = new SP();
						createNewIsinEndeksSP.setServiceName(MksServiceEnum.SECURITIES_TM19_CREATE_ISIN_ENDEKS);
						createNewIsinEndeksSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, messageOid);
						createNewIsinEndeksSP.put(PARAM_KEY_EXCHANGE_CODE, exhangeCode);
						createNewIsinEndeksSP.put(PARAM_KEY_ISINS_MIC_OID, isinsMicOid);
						createNewIsinEndeksSP.put(PARAM_KEY_BIST_DATE, spin.getAsString(SP_PARAM_INDEX_INFO_LIST, i, PARAM_KEY_BIST_DATE));
						createNewIsinEndeksSP.put(PARAM_KEY_INDEX_CODE, spin.getAsString(SP_PARAM_INDEX_INFO_LIST, i, PARAM_KEY_INDEX_CODE));
						createNewIsinEndeksSP.put(PARAM_KEY_INDEX_DESC, spin.getAsString(SP_PARAM_INDEX_INFO_LIST, i, PARAM_KEY_INDEX_DESC));
						createNewIsinEndeksSP.put(PARAM_KEY_TOTAL_NUMBER_OF_SHARES, spin.get(SP_PARAM_INDEX_INFO_LIST, i, PARAM_KEY_TOTAL_NUMBER_OF_SHARES));
						createNewIsinEndeksSP.put(PARAM_KEY_FREE_FLOAT_RATIO, spin.get(SP_PARAM_INDEX_INFO_LIST, i, PARAM_KEY_FREE_FLOAT_RATIO));
						createNewIsinEndeksSP.put(PARAM_KEY_WEIGHTING_FACTOR, spin.get(SP_PARAM_INDEX_INFO_LIST, i, PARAM_KEY_WEIGHTING_FACTOR));
						createNewIsinEndeksSP.put(PARAM_KEY_WEIGHT, spin.get(SP_PARAM_INDEX_INFO_LIST, i, PARAM_KEY_WEIGHT));

						ServiceExecuter.executeInNewTx(createNewIsinEndeksSP);
					}

					MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, orderIndex, csvRow != null ? csvRow : "-", null);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + "Hata alindi !!", e);
					MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, orderIndex, csvRow != null ? csvRow : "-", e);
				}
			}

			CacheUtil.refreshCache(MicEndeks.class);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM19_CREATE_ISIN_ENDEKS)
	public SP createIsinEndeks(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();

			String messageOid                 = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String isinsMicOid                = spin.getAsString(PARAM_KEY_ISINS_MIC_OID);
			String indexDate                  = spin.getAsString(PARAM_KEY_BIST_DATE);
			String indexCode                  = spin.getAsString(PARAM_KEY_INDEX_CODE);
			String indexDesc                  = spin.getAsString(PARAM_KEY_INDEX_DESC);
			String exhangeCode                = spin.getAsString(PARAM_KEY_EXCHANGE_CODE);
			BigDecimal totalNumberOfShares    = spin.get(PARAM_KEY_TOTAL_NUMBER_OF_SHARES).toBigDecimal();
			BigDecimal freeFloatRation        = spin.get(PARAM_KEY_FREE_FLOAT_RATIO).toBigDecimal();
			BigDecimal weightingFactor        = spin.get(PARAM_KEY_WEIGHTING_FACTOR).toBigDecimal();
			BigDecimal weight                 = spin.get(PARAM_KEY_WEIGHT).toBigDecimal();
			Date imkbDate                     = MKKDateTimeUtil.parseDateSlashFormattedString(indexDate);

			String logPrefix = "createIsinEndeks exhangeCode[ " + exhangeCode + " ] indexCode[" + indexCode + arrow;

			String micIndexOid;
			MicEndeks micEndeks = new MicEndeksModel().findByEndeksCode(indexCode);
			if (micEndeks == null) {
				SP spMic = new SP();
				spMic.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
				spMic.put("MIC", KSPConstants.MICS_XIST);
				spMic = ServiceExecuter.execute(spMic);

				micEndeks = new MicEndeks();
				micEndeks.setEndeksCode(indexCode);
				micEndeks.setEndeksDesc(indexDesc);
				micEndeks.setMicOid(spMic.getAsString("MIC_OID"));
				session.save(micEndeks);

				MkkLogger.log(MkkLevel.INFO, logPrefix + "Endeks tanımı olmadığından yeni bir Endeks olusturuldu. Oid : " + micEndeks.getObjid());
			}

			micIndexOid = micEndeks.getObjid();

			IsinEndeks newIsinEndeks = new IsinEndeks();
			newIsinEndeks.setIsinMicOid(isinsMicOid);
			newIsinEndeks.setEndeksOid(micIndexOid);
			newIsinEndeks.setImkbDate(imkbDate);
			newIsinEndeks.setTotalNumberOfShares(totalNumberOfShares);
			newIsinEndeks.setFreeFloatRation(freeFloatRation);
			newIsinEndeks.setWeightingFactor(weightingFactor);
			newIsinEndeks.setWeight(weight);
			newIsinEndeks.setOpStat(SecuritiesConstants.STAT_GIRIS);
			newIsinEndeks.setMsgIdOid(messageOid);

			session.save(newIsinEndeks);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, logPrefix + "Yeni endeks bilgisi oluşturuldu. Oid : " + newIsinEndeks.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}