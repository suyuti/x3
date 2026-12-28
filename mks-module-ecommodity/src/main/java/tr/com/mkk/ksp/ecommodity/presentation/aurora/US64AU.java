package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AURORA_COMBOBOX_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AURORA_COMBOBOX_TEXT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.enums.ServiceGroup;
import tr.com.mkk.ksp.common.enums.Services;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.orm.ECStockExchange;

/**
 * @author merden
 */

public class US64AU extends AuroraScreenUI implements USConstants {

	private static final String SLASH = "/";

	// MKK_US64_PROCESS_SERVICE
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US64_PROCESS_SERVICE)
	public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = null;
		Session session;

		
		try {
			outBag = new CSBag();
			Query<ECStockExchange> query;
			session = HibernateUtil.getSession();
			
			if (inBag.get(PROCESS_TYPE).toString().equals(PROCESS_TYPE_STOCK)) {
				
				List<ECStockExchange> list;
				if (inBag.existsBagKey(IN_PROCESS)) {
					query = session.createQuery("select e from ECStockExchange e where e.inProcess = :inProcess order by e.stockCode asc");
					query.setParameter(IN_PROCESS_QUERY , inBag.get("IN_PROCESS").toBoolean());
				}
				else {

					query = session.createQuery("select e from ECStockExchange e where e.outProcess = :outProcess order by e.stockCode asc");
					query.setParameter(OUT_PROCESS_QUERY, inBag.get(OUT_PROCESS).toBoolean());
				}

				list = query.list();

				for (int i = 0; i < list.size(); i++) {
					ECStockExchange eCStockExchange = list.get(i);
					outBag.put(LIST, i, 0, eCStockExchange.getStockCode());
					outBag.put(LIST, i, 1, eCStockExchange.getStockName());
				}

			}
			else if (inBag.get(PROCESS_TYPE).toString().equals(PROCESS_TYPE_SERVICE_RESULT_FILES)) {
				String serviceName = inBag.get(PARAM_KEY_SERVICE_NAME).toString();
				String date        = inBag.get(PARAM_KEY_DATE).toString();

				StringBuilder fileNameFilterAppender = new StringBuilder();
				
				// Apply serviceName filter
				if (StringUtils.isNotEmpty(serviceName)) {
					Services turibInfoService = Services.getByComboBoxKey(serviceName);
					if(turibInfoService != null)
						fileNameFilterAppender.append(turibInfoService.getFilePrefix());
				}

				// Apply fileDate filter
				if (StringUtils.isNotEmpty(date)) {
					if(fileNameFilterAppender.length() > 0)
						fileNameFilterAppender.append("_");
					else
						fileNameFilterAppender.append("*");
					
					fileNameFilterAppender.append(new MKKDateTime(date).toDateString());	
				}
				
				fileNameFilterAppender.append("*");
				fileNameFilterAppender.append(KSPConstants.FILE_EXTENSION_XML);
				
				// Get all 
				Map<String, MKKDateTime> files = FtpUtil.getFileNameAndCreationDateFromFtp(FtpParams.FTP_HOST_TURIB_SERVICE_RESULTS_PATH, fileNameFilterAppender.toString());
				
				if (files != null) {
					int index = 0;
					MKKDateTime fileDate;
					String fileName;
					String fileServicePrefix;
					TreeMap<String, MKKDateTime> sortedFiles = new TreeMap<>(files);
					for (Entry<String, MKKDateTime> entry : sortedFiles.entrySet()) {
						fileName = entry.getKey();
						fileDate = entry.getValue();
						fileServicePrefix = getServiceNamePrefix(fileName);
						
						outBag.put(LIST, index, PARAM_KEY_DATE         , fileDate.toFormatedString(MKKDateTimeFormat.Date_Dot));
						outBag.put(LIST, index, PARAM_KEY_SERVICE_NAME , Services.getServiceNameByFilePrefix(fileServicePrefix));
						outBag.put(LIST, index, PARAM_KEY_FILE_NAME    , entry.getKey());
						index++;
					}
				}
			}
			else if (inBag.get(PROCESS_TYPE).toString().equals(LIST) || inBag.get(PROCESS_TYPE).toString().equals(GET_FTP_PARAM)) {

				String ftpParamValue = "";

				if (inBag.existsBagKey(FTP_PARAM) && !inBag.get(FTP_PARAM).toString().isEmpty()) {
					ftpParamValue = inBag.get(FTP_PARAM).toString();
				}
				else {

					if (inBag.get(STOCK_CODE).toString().isEmpty())
						ExceptionHandler.throwCSException("Ticaret Borsa bilgisi zorunludur.");

					Query<String> queryFtpParam;

					if (inBag.existsBagKey(IN_PROCESS)) {
						queryFtpParam = session.createQuery("select e.inFtpParam from ECStockExchange e  where e.stockCode = :stockCode and e.inProcess = :inProcess ");
						queryFtpParam.setParameter(IN_PROCESS_QUERY, inBag.get(IN_PROCESS).toBoolean());
						queryFtpParam.setParameter(STOCK_CODE_QUERY , inBag.get(STOCK_CODE).toString());
					}
					else {
						queryFtpParam = session.createQuery("select e.outFtpParam from ECStockExchange e  where e.stockCode = :stockCode and e.outProcess = :outProcess ");
						queryFtpParam.setParameter(OUT_PROCESS_QUERY, inBag.get(OUT_PROCESS).toBoolean());
						queryFtpParam.setParameter(STOCK_CODE_QUERY, inBag.get(STOCK_CODE).toString());
					}

					ftpParamValue = queryFtpParam.list().get(0);
				}

				outBag.put(FTP_PARAM, ftpParamValue);

				if (inBag.get(PROCESS_TYPE).toString().equals(GET_FTP_PARAM))
					return outBag.put(FTP_PARAM, ftpParamValue);

				if (ftpParamValue != null) {

					String filter = inBag.get(FILE_FILTER).toString();
					String path = "";

					if (filter.equals(".")) {
						path = "";
					}
					else if (filter.equals("..")) {

						String[] tempPath = inBag.get(FILE_PATH).toString().split(SLASH);

						if (tempPath.length > 1) {

							path = StringUtils.stripEnd(inBag.get(FILE_PATH).toString(), SLASH + tempPath[tempPath.length - 1]);

						}
						else {
							path = inBag.get(FILE_PATH).toString();
						}

					}
					else {

						path = inBag.get(FILE_PATH).toString() + SLASH + inBag.get(FILE_FILTER).toString();

						if (path.equals(SLASH))
							path = "";

					}

					path = StringUtils.removeStart(path, SLASH);

					Map<String, MKKDateTime> files = FtpUtil.getFileNameAndCreationDateFromFtp(FtpParams.valueOf(ftpParamValue), path);
					if (files != null) {
						int index = 0;
						MKKDateTime queryFileDate = null;
						if (inBag.existsBagKey(FILE_DATE) && !inBag.get(FILE_DATE).toString().isEmpty()) {
							queryFileDate = new MKKDateTime(inBag.get(FILE_DATE).toString());
						}
						TreeMap<String, MKKDateTime> sortedFiles = new TreeMap<>(files);
						MKKDateTime fileDate;
						for (Entry<String, MKKDateTime> entry : sortedFiles.entrySet()) {
							if ((!entry.getKey().equals(".") && !entry.getKey().equals(".."))) {
								if (queryFileDate != null) {
									fileDate = entry.getValue();
									if (!(fileDate.getYear() == queryFileDate.getYear() && fileDate.getMonth() == queryFileDate.getMonth() && fileDate.getDay() == queryFileDate.getDay()))
										continue;
								}
								outBag.put(TABLE, index, TICARET_BORSASI, inBag.get(STOCK_CODE).toString());
								outBag.put(TABLE, index, PATH, path);
								outBag.put(TABLE, index, DIZIN, entry.getKey());
								index++;
							}
						}
					}
				}
			}
			else if (inBag.get(PROCESS_TYPE).toString().equals(UPDATE_FTP_PARAM)) {

				SP resultSP = createMessage(inBag, KSPConstants.ELUS, USConstants.PURPOSE_ELUS_US64_ELUS_FTP_PARAM_UPDATE, "");

				if (inBag.existsBagKey(IN_PROCESS)) {
					query = session.createQuery("update ECStockExchange e set e.inFtpParam = :inFtpParam  where e.stockCode = :stockCode and e.inProcess = :inProcess ");
					query.setParameter(IN_FTP_PARAM_QUERY, inBag.get(FTP_PARAM).toString());
					query.setParameter(IN_PROCESS_QUERY, inBag.get(IN_PROCESS).toBoolean());
					query.setParameter(STOCK_CODE_QUERY, inBag.get(STOCK_CODE).toString());
				}
				else {
					query = session.createQuery("update ECStockExchange e set e.outFtpParam = :outFtpParam  where e.stockCode = :stockCode and e.outProcess = :outProcess ");
					query.setParameter(OUT_FTP_PARAM_QUERY, inBag.get(FTP_PARAM).toString());
					query.setParameter(OUT_PROCESS_QUERY, inBag.get(OUT_PROCESS).toBoolean());
					query.setParameter(STOCK_CODE_QUERY, inBag.get(STOCK_CODE).toString());
				}

				query.executeUpdate();

				createScreenMessage(outBag, "Ticaret Borsası Ftp parametresi güncellenmiştir. " + "Message id: " + resultSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));

			}
			else if (inBag.get(PROCESS_TYPE).toString().equals(DOWNLOAD)) {

				SP resultSP = createMessage(inBag, KSPConstants.ELUS, USConstants.PURPOSE_ELUS_US64_ELUS_FILE_DOWN, "");

				String ftpParamValue = "";

				if (inBag.existsBagKey(FTP_PARAM) && !inBag.get(FTP_PARAM).toString().isEmpty()) {
					ftpParamValue = inBag.get(FTP_PARAM).toString();
				}
				else {
					Query<String> queryFtpParam2;

					if (inBag.get(STOCK_CODE).toString().isEmpty())
						ExceptionHandler.throwCSException("Ticaret Borsa bilgisi zorunludur.");

					if (inBag.existsBagKey(IN_PROCESS)) {
						queryFtpParam2 = session.createQuery("select e.inFtpParam from ECStockExchange e  where e.stockCode = :stockCode and e.inProcess = :inProcess ");
						queryFtpParam2.setParameter(IN_PROCESS_QUERY, inBag.get(IN_PROCESS).toBoolean());
						queryFtpParam2.setParameter(STOCK_CODE_QUERY, inBag.get(STOCK_CODE).toString());
					}
					else {
						queryFtpParam2 = session.createQuery("select e.outFtpParam from ECStockExchange e  where e.stockCode = :stockCode and e.outProcess = :outProcess ");
						queryFtpParam2.setParameter(OUT_PROCESS_QUERY, inBag.get(OUT_PROCESS).toBoolean());
						queryFtpParam2.setParameter(STOCK_CODE_QUERY, inBag.get(STOCK_CODE).toString());
					}

					ftpParamValue = queryFtpParam2.list().get(0);
				}

				String path = inBag.get(FILE_DOWNLOAD_PATH).toString();
				path = StringUtils.removeEnd(path, SLASH);
				path += SLASH;

				try(DataInputStream dis = new DataInputStream(
				        new FileInputStream(FtpUtil.getUniqueFileFromFTP(FtpParams.valueOf(ftpParamValue), inBag.get(FILE_DOWNLOAD_FILTER).toString(), null, false)))){

					byte[] b = new byte[dis.available()];
					int i = 0;

					while (dis.available() != 0) {
						b[i] = dis.readByte();
						i++;
					}

					outBag.put(CONTENT, Base64Util.getBase64Encoder(b));
					outBag.put(FILE_NAME, "\\" + inBag.get(FILE_DOWNLOAD_FILTER).toString());
				}

				createScreenMessage(outBag, "Seçilen dosya indirilmiştir. " + "Message id: " + resultSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
			}
			else if (inBag.get(PROCESS_TYPE).toString().equals(PROCESS_TYPE_DOWLOAD_SERVICE_RESULT_FILES)) {
				SP resultSP = createMessage(inBag, KSPConstants.ELUS, USConstants.PURPOSE_ELUS_US64_ELUS_FILE_DOWN, "");
				
				String fileName = inBag.get(PARAM_KEY_FILE_NAME).toString();
				if(StringUtils.isBlank(fileName))
					ExceptionHandler.throwCSException("Lütfen indirmek istediğiniz dosyayı seçiniz.");	

				String fileContent = Base64Util.getBase64Encoder(FileUtil.convertFiletoByteArray(FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_TURIB_SERVICE_RESULTS_PATH, fileName, null, false)));
				outBag.put(CONTENT  , fileContent);
				outBag.put(FILE_NAME, fileName);
				
				createScreenMessage(outBag, "Seçilen dosya indirilmiştir. MessageID: " + resultSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
			}
			else {
				ExceptionHandler.throwCSException("Çalıştırılmak istenen süreç hatalı!");
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US64_GET_TURIB_SERVICE_NAME_COMBO_DATA)
	public static CSBag getTuribServiceNameComboData(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			List<Services> infoServiceList = Services.getByGroupServiceGroupName(ServiceGroup.TURIB_INFORMATIONAL);
			
			int index=0;
			for (Services turibInformationServices : infoServiceList) {
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_AURORA_COMBOBOX_KEY , turibInformationServices.getComboBoxKey());
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_AURORA_COMBOBOX_TEXT, turibInformationServices.getComboBoxText());
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
	private static String getServiceNamePrefix(String fileName) {
		return fileName.substring(0, fileName.indexOf("_"));
	}
}