package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENCY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DAILY_WEIGHTED_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXTENTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FTP_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPERATOR_PRICE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DETAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECOND_SESSION_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STOCK_PROCE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_WEIGHTED_PRICE;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import javax.ws.rs.core.Response;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecurityPrice;
import tr.com.mkk.ksp.securities.ws.model.IsinPrice;
import tr.com.mkk.ksp.securities.ws.model.TuribSecuritiesPricesRequest;
import tr.com.mkk.ksp.securities.ws.model.TuribSecuritiesPricesResponse;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM49BATCH {

	private static final String NEW_PRICE_ERROR    = "Yeni Fiyat Hata";
	private static final String UPDATE_PRICE_ERROR = "Güncelle Fiyat Hata";

	private static final String T_PROCESS      = "T_PROCESS";
	private static final String T1_PROCESS     = "T1_PROCESS";
	private static final String T_SUCCESS      = "T_SUCCESS";
	private static final String T1_SUCCESS 	   = "T1_SUCCESS";
	private static final String DATE_ERROR 	   = "DATE_ERROR";
	private static final String CSV_ROW        = "CSV_ROW";
	private static final String ORDER_INDEX    = "ORDER_INDEX";
	private static final String DATE_T 		   = "DATE_T";
	private static final String DATE_T_MINUS_1 = "DATE_T_MINUS_1";

	/**
	 * <b>Servis adi: </b>SECURITIES_BATCH_NEW_PRICE <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_BATCH_NEW_PRICE)
	public SP processCSV(SP spIn) throws KSPException {
		SP spOut = new SP();
		File file = null;
		BufferedReader bufferedReader = null;
		try {
			String ftpParam  = spIn.existsKey(PARAM_KEY_FTP_PARAM) ? spIn.getAsString(PARAM_KEY_FTP_PARAM) : FtpParams.SECURITIES_FIYAT_PATH_STARTING.toString();
			
			if (StringUtils.equals(ftpParam, FtpParams.FTP_HOST_ELUS_UIB_PRICE.toString())
							&& StringUtils.equals(CacheUtil.getGeneralParamValue(SecuritiesConstants.GP_WEB_TI_PRICE_STATISTICS_SERVICE_ENABLED,
											KSPConstants.HAYIR), KSPConstants.EVET)) {
				spOut = processTuribSecuritiesPricesWS(spIn);
			} else {
					
			String extension = spIn.existsKey(PARAM_KEY_EXTENTION) ? spIn.getAsString(PARAM_KEY_EXTENTION) : ".csv";

			String fileName = "";
			if (spIn.existsKey(PARAM_KEY_OPERATOR_PRICE_DATE))
				fileName = spIn.getAsString(PARAM_KEY_OPERATOR_PRICE_DATE);
			else
				fileName = new MKKDateTime(true).toDateString();

			fileName = spIn.existsKey(PARAM_KEY_FILE_NAME) ? spIn.getAsString(PARAM_KEY_FILE_NAME) : fileName;

			fileName += extension;

			file = FtpUtil.getUniqueFileFromFTP(FtpParams.valueOf(ftpParam), fileName, null);
			bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));

			MKKDateTime dateT = MKKDateTimeUtil.addDays(1);
			boolean isExchangeDateDefined = false;
			while (!isExchangeDateDefined) {
				dateT = MKKDateTimeUtil.addDays(dateT, -1);
				isExchangeDateDefined = SettlementCalendarUtil.isExchangeDateDefined(dateT.toDateString(), KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
			}

			MKKDateTime dateTminus1 = new MKKDateTime(dateT.toString());
			isExchangeDateDefined = false;
			while (!isExchangeDateDefined) {
				dateTminus1 = MKKDateTimeUtil.addDays(dateTminus1, -1);
				isExchangeDateDefined = SettlementCalendarUtil.isExchangeDateDefined(dateTminus1.toDateString(), KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
			}

			SP optionalSP = new SP(spIn);
			optionalSP.put(DATE_T, dateT.toDateString());
			optionalSP.put(DATE_T_MINUS_1, dateTminus1.toDateString());

			String str = null;
			BigDecimal orderIndex = BigDecimal.ZERO;
			List<SP> csvRowSPList = new ArrayList<>();
			while ((str = bufferedReader.readLine()) != null) {
				orderIndex = orderIndex.add(BigDecimal.ONE);
				
				SP serviceSP = new SP();
				serviceSP.put(CSV_ROW, str);
				serviceSP.put(ORDER_INDEX, orderIndex);

				csvRowSPList.add(serviceSP);
			}

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(SecuritiesConstants.GENERAL_PARAM_TM49_PACKAGE_SIZE, "100").getKeyValue());

			spIn.put(KSPConstants.JOB_QUERY_SIZE, csvRowSPList.size());

			PackageUtil.doPackaging(csvRowSPList,
			        packageSize,
			        optionalSP,
			        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID),
			        JMSConstants.WEBLOGIC_JMS_SECURITIES_QUEUE,
			        MksServiceEnum.SECURITIES_TM49_PROCESS_PACKAGE,
			        true);

			spOut.put(PARAM_KEY_RUN_DESC, "Görev başarılı şekilde gerçekleştirildi. CSV'deki toplam satır sayısı : " + csvRowSPList.size());
		
			}
		
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			FileUtil.deleteFile(file);
			FileUtil.close(bufferedReader);
		}

		return spOut;
	}
	
	
	
	
	
	/**
	 * <b>Metod adi: </b>processTuribSecuritiesPricesWS <br>
	 * <b>Amac: </b> Turib Web servisini üzerinden kiymet fiyatlarini alir. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public SP processTuribSecuritiesPricesWS(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			MKKDateTime dateT = MKKDateTimeUtil.addDays(1);
			boolean isExchangeDateDefined = false;
			while (!isExchangeDateDefined) {
				dateT = MKKDateTimeUtil.addDays(dateT, -1);
				isExchangeDateDefined = SettlementCalendarUtil.isExchangeDateDefined(dateT.toDateString(), KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
			}

			MKKDateTime dateTminus1 = new MKKDateTime(dateT.toString());
			isExchangeDateDefined = false;
			while (!isExchangeDateDefined) {
				dateTminus1 = MKKDateTimeUtil.addDays(dateTminus1, -1);
				isExchangeDateDefined = SettlementCalendarUtil.isExchangeDateDefined(dateTminus1.toDateString(), KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
			}

			SP optionalSP = new SP(spIn);
			optionalSP.put(DATE_T, dateT.toDateString());
			optionalSP.put(DATE_T_MINUS_1, dateTminus1.toDateString());

			BigDecimal orderIndex = BigDecimal.ZERO;
			List<SP> rowSPList = new ArrayList<>();
			
			Response response = null;
			TuribSecuritiesPricesResponse entityResponse = null;
			
			TuribSecuritiesPricesRequest turibSecuritiesPricesRequest = new TuribSecuritiesPricesRequest();
			
			String url = CacheUtil.getGeneralParamValue(SecuritiesConstants.GP_MKK_TURIB_WEB_SERVICE_URL, "https://dpothers.mkk.com.tr/turib/pricestatistics?pageSize=10");
			
			int pageNumber = -1;
			String dateString = dateT.toFormatedString(MKKDateTimeFormat.MKKDate_Dash);
			turibSecuritiesPricesRequest.setPageSize(10);
			turibSecuritiesPricesRequest.setStatisticsDate(dateString);
			String urlGet = url+"&pageNumber=%s&statisticsDate="+dateString;	
			String row = "%s,%s,%s,%s,%s,%s";
			
			do {
				pageNumber += 1;
				turibSecuritiesPricesRequest.setPageNumber(pageNumber);
			
				String serviceCallType = CacheUtil.getGeneralParamValue(SecuritiesConstants.GP_WEB_TI_PRICE_STATISTICS_SERVICE_CALL_TYPE, "GET");
				if (StringUtils.equals(serviceCallType, "POST")) {
					response = RestClientUtil.restJsonCall(url, turibSecuritiesPricesRequest, true);
				} else {
					response = RestClientUtil.restJsonCall(String.format(urlGet, pageNumber),
									turibSecuritiesPricesRequest, false);
				}
				if(response.getStatus() == Response.Status.OK.getStatusCode()) {						
				
					entityResponse =  (response.readEntity(TuribSecuritiesPricesResponse.class));
					
					for( IsinPrice isinPrice :  entityResponse.getIsinPriceList()) {
					
						BigDecimal closingPrice= isinPrice.getClosingPrice();
						if(closingPrice.compareTo(BigDecimal.ZERO)==0)
							closingPrice=isinPrice.getVwap();
					
						orderIndex = orderIndex.add(BigDecimal.ONE);
						
						SP serviceSP = new SP();
						serviceSP.put(CSV_ROW, String.format(row, 
										turibSecuritiesPricesRequest.getStatisticsDate().replace("-","/"),
										isinPrice.getIsin(),
										isinPrice.getAdditionalInfo(),
										closingPrice,
										isinPrice.getVwap(),
										isinPrice.getVwap()));
						serviceSP.put(ORDER_INDEX, orderIndex);
	
						rowSPList.add(serviceSP);
					}	
				
				}else {
					String warn = "processTuribSecuritiesPricesWS >> web servis hata aldı. Response statusCode: " + response.getStatusInfo().getStatusCode() + " Response statusCode: " + response.getStatusInfo().getReasonPhrase();
					MkkLogger.log(MkkLevel.WARN, warn);
					spOut.put(KSPParameterConstants.PARAM_KEY_RUN_DESC, warn);
					break;
				}
				
			}while(response!=null && response.getStatus() == Response.Status.OK.getStatusCode()  && entityResponse != null && !entityResponse.getLast());
			

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(SecuritiesConstants.GENERAL_PARAM_TM49_PACKAGE_SIZE, "100").getKeyValue());

			spIn.put(KSPConstants.JOB_QUERY_SIZE, rowSPList.size());
			if (!rowSPList.isEmpty()) {
				PackageUtil.doPackaging(rowSPList, packageSize, optionalSP,
								spIn.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID),
								JMSConstants.WEBLOGIC_JMS_SECURITIES_QUEUE,
								MksServiceEnum.SECURITIES_TM49_PROCESS_PACKAGE, true);
			}
			MkkLogger.log(MkkLevel.INFO, "processTuribSecuritiesPricesWS >> başarılı şekilde gerçekleştirildi. Toplam satır sayısı : " + rowSPList.size());
		}
		catch (Exception e) {
			KSPException kex = new KSPException(e);
			SecuritiesUtil.call_NOTIFICATIONInNewTx(spIn, String.valueOf(BigDecimal.ONE), kex.getCode(), kex.getMessage());
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	
	

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM49_PROCESS_PACKAGE)
	public SP processPackage(SP spIn) throws KSPException {
		SP spout = new SP();
		
		try {
			int successOrdersCountT  = 0;
			int successOrdersCountT1 = 0;
			int allOrdersCountT 	 = 0;
			int allOrdersCountT1 	 = 0;
			int totalSuccessCount 	 = 0;
			int dateErrorCount		 = 0;

			String messageOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			String packageOid = spIn.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID);

			String logPrefix = "TM49_Batch : processPackage >> MessageOid [ " + messageOid + " ] PackageId[ " + packageOid + " ] >> ";

			List<SP> packageListSP = (List<SP>) PackageUtil.getPackageContent(packageOid);
			
			SP resultSP;
			for (SP executeSP : packageListSP) {
				executeSP.setServiceName(MksServiceEnum.SECURITIES_TM49_PROCESS_NEW_PRICE);
				executeSP.putAll(spIn);

				try {
					resultSP = ServiceExecuter.executeInNewTx(executeSP);
					if (resultSP.existsAndNotBlank(T_PROCESS))
						allOrdersCountT++;

					if (resultSP.existsAndNotBlank(T1_PROCESS))
						allOrdersCountT1++;

					if (resultSP.existsAndNotBlank(T_SUCCESS))
						successOrdersCountT++;

					if (resultSP.existsAndNotBlank(T1_SUCCESS))
						successOrdersCountT1++;

					if (resultSP.existsAndNotBlank(DATE_ERROR))
						dateErrorCount++;

					totalSuccessCount++;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " hata aldi. executeSP >> \n" + executeSP.exposeAsXML() + "\n\n Hata: ", e);
				}
			}

			String runDetail = String.format("Toplam Kayıt İşlem Durumu [%1$03d / %2$03d]	(T) Başarı Oranı [%3$03d/%4$03d]	(T-1) Başarı Oranı [%5$03d/%6$03d]	Tarih hatası [%7$03d]",
			        totalSuccessCount,
			        packageListSP.size(),
			        successOrdersCountT,
			        allOrdersCountT,
			        successOrdersCountT1,
			        allOrdersCountT1,
			        dateErrorCount);

			spout.put(PARAM_KEY_RUN_DETAIL, runDetail);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM49_PROCESS_NEW_PRICE)
	public SP processNewPrice(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String csvRowStr  = spIn.getAsString(CSV_ROW);
			String orderIndex = spIn.getAsString(ORDER_INDEX);
			MKKDateTime dateT = new MKKDateTime(spIn.getAsString(DATE_T));
			MKKDateTime dateTminus1 = new MKKDateTime(spIn.getAsString(DATE_T_MINUS_1));

			// Parse CSV Row
			String[] row = csvRowStr.split(KSPConstants.CSV_DELIMITER);
			String date 			 = row[0]; // Fiyat Tarihi
			String isin         	 = row[1]; // ISIN Kodu
			String addDefCode  	 	 = row[2]; // Ek tanım Kodu (Kullanilmayacak)
			String closingPrice 	 = row[3]; // ikinci seans sonu (Kapanis) Fiyati
			String averagePrice 	 = row[4]; // Agirlikli Ortalama Fiyati
			String dailyAveragePrice = row[5]; // Günlük Ağırlıklı Ortalama Fiyatı

			String logPrefix = "processNewPrice >> isin[ " + isin + " ], date[ " + date + " ], orderIndex [ " + orderIndex + " ] : ";

			MkkLogger.log(MkkLevel.INFO, logPrefix + " CSV_ROW : " + csvRowStr);

			String mic = "";
			IsinsMic isinsMic = null;

			String classCode = getSecClassCode(isin);
			if (KSPConstants.SECURITY_CLASS_CODE_FON.equalsIgnoreCase(classCode)) {
				// Yatirim fonlari icin kapanis ve ortalama bilgileri ayni olacaktir.
				if (averagePrice.equals(""))
					averagePrice = closingPrice;

				mic = KSPConstants.MICS_XXXX;
				isinsMic = SecuritiesUtil._getDefinedOBj(isin, mic);
				if (isinsMic == null) {
					MkkLogger.log(MkkLevel.INFO, logPrefix + "Mic = XXXX icin isinsMic kaydi bulunamadı. XIST olarak kontrol ediliyor.");
					mic = KSPConstants.MICS_XIST;
					isinsMic = SecuritiesUtil._getDefinedOBj(isin, mic);
				}
			}
			else {
				if (KSPConstants.SECURITY_CLASS_CODE_EUS.equalsIgnoreCase(classCode))
					mic = KSPConstants.MICS_ELUS;
				else
					mic = KSPConstants.MICS_XIST;

				isinsMic = SecuritiesUtil._getDefinedOBj(isin, mic);
			}
		 
			date = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseMKKDateSlashFormattedString(date));
			
			String currencyCode = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY).getCurrencyCode();

			SP spNewUpdate = new SP();
			spNewUpdate.putAll(spIn);
			spNewUpdate.put(PARAM_KEY_ISIN					, isin);
			spNewUpdate.put(PARAM_KEY_MIC					, mic);
			spNewUpdate.put(PARAM_KEY_CURRENCY_CODE			, currencyCode);
			spNewUpdate.put(PARAM_KEY_STOCK_PROCE_DATE		, date);
			spNewUpdate.put(PARAM_KEY_SECOND_SESSION_PRICE	, closingPrice);
			spNewUpdate.put(PARAM_KEY_ADD_DEF_CODE			, addDefCode);
			spNewUpdate.put(PARAM_KEY_WEIGHTED_PRICE		, averagePrice);
			spNewUpdate.put(PARAM_KEY_DAILY_WEIGHTED_PRICE	, dailyAveragePrice);
			spNewUpdate.put(PARAM_KEY_SENDER_MBR_ID			, spIn.getAsString(PARAM_KEY_SENDER_MEMBER));
			spNewUpdate.put(PARAM_KEY_USER_TYPE				, spIn.getAsString(PARAM_KEY_SENDER_TYPE));
			spNewUpdate.put(PARAM_KEY_MSG_TYPE				, spIn.getAsString(PARAM_KEY_TYPE));
			spNewUpdate.put(PARAM_KEY_MSG_FUNCTION			, spIn.getAsString(PARAM_KEY_PURPOSE));
			spNewUpdate.put(PARAM_KEY_ORDER_INDEX			, orderIndex);

			if (dateT.toString().equals(date)) {// tarih = T
				// kayit ekle
				spOut.put(T_PROCESS, true);
				try {
					spNewUpdate.setServiceName(MksServiceEnum.SECURITIES_NEW_BATCH_PRICE);
					ServiceExecuter.execute(spNewUpdate);
					spOut.put(T_SUCCESS, true);
					MkkLogger.log(MkkLevel.INFO, logPrefix + "(T) icin yeni kayit olusturuldu");
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + "(T) icin yeni kayit olustururken hata olustu : " + e.getMessage());
					SecuritiesUtil.call_NOTIFICATIONInNewTx(spNewUpdate, orderIndex, e.getCode(), NEW_PRICE_ERROR);
				}
			}
			else if (dateTminus1.toString().equals(date)) {// tarih = T-1
				spOut.put(T1_PROCESS, true);
				String secPriceOid = null;
				if (null == isinsMic)
					MkkLogger.log(MkkLevel.INFO, logPrefix + "ISIN_MIC bulanamadi. Mic = " + mic);
				else
					secPriceOid = SecuritiesUtil._getDefinedSecPrice("", isinsMic.getObjid(), date);

				if (StringUtils.isBlank(secPriceOid)) {// t-1 icin kayit yok
					// yeni kayit ekle
					try {
						spNewUpdate.setServiceName(MksServiceEnum.SECURITIES_NEW_BATCH_PRICE);
						ServiceExecuter.execute(spNewUpdate);
						spOut.put(T1_SUCCESS, true);
						MkkLogger.log(MkkLevel.INFO, logPrefix + "(T-1) icin kiymet yok, yeni kayit olusturuldu");
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, logPrefix + "(T-1) icin kiymet yok, yeni kayit olustururken hata olustu : " + e.getMessage());
						SecuritiesUtil.call_NOTIFICATIONInNewTx(spNewUpdate, orderIndex, new KSPException(e).getCode(), NEW_PRICE_ERROR);
					}

					// T ile T-1 arasindaki gunler icin de kayit ekle
					for (MKKDateTime dateTmp = MKKDateTimeUtil.addDays(dateT, -1); MKKDateTimeUtil.isAfterDate(dateTmp, dateTminus1); dateTmp = MKKDateTimeUtil.addDays(dateTmp, -1)) {
						try {
							spNewUpdate.put(PARAM_KEY_STOCK_PROCE_DATE, dateTmp.toString());
							spNewUpdate.setServiceName(MksServiceEnum.SECURITIES_NEW_BATCH_PRICE);
							ServiceExecuter.execute(spNewUpdate);
							MkkLogger.log(MkkLevel.INFO, logPrefix + "(T-1) icin kiymet yok, [ " + dateTmp.toString() + " ] icin yeni kayit olusturuldu");
						}
						catch (KSPException e) {
							MkkLogger.log(MkkLevel.WARN, logPrefix + "(T-1) icin kiymet yok, [ " + dateTmp.toString() + " ] icin yeni kayit olustururken hata alindi : " + e.getMessage());
							SecuritiesUtil.call_NOTIFICATIONInNewTx(spNewUpdate, orderIndex, e.getCode(), NEW_PRICE_ERROR);
						}
					}
				}
				else {// t-1 icin kayit var
					// kaydın fiyat bilgileri Fiyat dosyasında gönderilenlerden farklı ise bu kaydın fiyat bilgileri Fiyat dosyasında gönderilenle aynı olup original_price_date alnı dolu ise
					SecurityPrice secPrice = HibernateUtil.getSession().get(SecurityPrice.class, secPriceOid);
					boolean cpEqs = new BigDecimal(closingPrice).compareTo(secPrice.getClosingPriceS2()) == 0;
					boolean avEqs = new BigDecimal(averagePrice).compareTo(secPrice.getWeightedAvgPrice()) == 0;
					boolean updateIt = (!cpEqs || !avEqs || secPrice.getOriginalDate() != null);

					if (updateIt) {
						// guncelle
						try {
							spNewUpdate.setServiceName(MksServiceEnum.SECURITIES_UPDATE_BATCH_PRICE);
							ServiceExecuter.executeInNewTx(spNewUpdate);
							spOut.put(T1_SUCCESS, true);
							MkkLogger.log(MkkLevel.INFO, logPrefix + "(T-1) icin kiymet var, kayit guncellendi");
						}
						catch (Exception e) {
							MkkLogger.log(MkkLevel.WARN, logPrefix + "(T-1) icin kiymet var, kayit guncellenirken hata alindi", e);
							SecuritiesUtil.call_NOTIFICATIONInNewTx(spNewUpdate, orderIndex, new KSPException(e).getCode(), UPDATE_PRICE_ERROR);
						}
						
						// T ile T-1 arasindaki gunler icin de kayit ekle
						for (MKKDateTime dateTmp = MKKDateTimeUtil.addDays(dateT, -1); MKKDateTimeUtil.isAfterDate(dateTmp, dateTminus1); dateTmp = MKKDateTimeUtil.addDays(dateTmp, -1)) {
							try {
								spNewUpdate.put(PARAM_KEY_STOCK_PROCE_DATE, dateTmp.toString());
								spNewUpdate.setServiceName(MksServiceEnum.SECURITIES_UPDATE_BATCH_PRICE);
								ServiceExecuter.executeInNewTx(spNewUpdate);
								MkkLogger.log(MkkLevel.INFO, logPrefix + "(T-1) icin kiymet var, [ " + dateTmp.toString() + " ] icin kayit guncellendi");
							}
							catch (KSPException e) {
								MkkLogger.log(MkkLevel.WARN, logPrefix + "(T-1) icin kiymet var, [ " + dateTmp.toString() + " ] icin kayit guncellenirken hata alindi : " + e.getMessage());
								SecuritiesUtil.call_NOTIFICATIONInNewTx(spNewUpdate, orderIndex, e.getCode(), UPDATE_PRICE_ERROR);
							}
						}
					}
					else {
						spOut.put(T1_SUCCESS, true);
						MkkLogger.log(MkkLevel.INFO, logPrefix + "(T-1) icin kiymet var, degerler ayni guncellenmedi !");
					}

					HibernateUtil.evict(secPrice);
				}
			}
			else {
				MkkLogger.log(MkkLevel.WARN, logPrefix.concat("TM49Batch.processCSV beklenmedik bir tarihe ait satirla karsilasildi."));
				spOut.put(DATE_ERROR, true);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private String getSecClassCode(String isin) throws KSPException {
		try {
			SP secClassSP = new SP();
			secClassSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			secClassSP.put(PARAM_KEY_ISIN, isin);
			secClassSP = ServiceExecuter.execute(secClassSP);
			
			return secClassSP.getAsStringNotFound(PARAM_KEY_SEC_CLASS_CODE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}
}