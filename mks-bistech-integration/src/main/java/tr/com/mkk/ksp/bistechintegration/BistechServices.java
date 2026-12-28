package tr.com.mkk.ksp.bistechintegration;

import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.FTP_FILE_ENCONDING;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.SP_PARAM_KEY_FILE_DATE;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.SP_PARAM_KEY_FILE_VERSION;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.SP_PARAM_KEY_MESSAGE;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.SP_PARAM_KEY_PROCESS_NAME;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.SP_PARAM_KEY_RUN_DESC;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.SP_PARAM_KEY_VALIDATE;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlError;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bistech.orm.BistechMessages;
import tr.com.mkk.ksp.bistechintegration.constants.BistechConstants;
import tr.com.mkk.ksp.bistechintegration.util.BistechDBUtils;
import tr.com.mkk.ksp.bistechintegration.util.BistechFTPFiles;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.JmsUtil;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.BistechIntegration)
public class BistechServices {

	/**
	 * <b>Servis adi: </b>BISTECH_PROCESS_FTP_FILE <br>
	 * <b>Amac: </b>Bistech entegrasyonu kapsamında, FTP'den okunan dosyayı veritabanına yazar <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(PROCESS_NAME = BistechFTPFiles enum da tanımlı özellikler kullanılır.) (FILE_VERSION = Opsiyonel, Default = 1) <br>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return void
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BISTECH_PROCESS_FTP_FILE)
	public SP processFTPFile(SP spin) throws KSPException {
		SP outSP = new SP();
		if (!spin.existsAndNotEmpty(SP_PARAM_KEY_PROCESS_NAME))
			throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ001,
					"Periyodik işlem için " + SP_PARAM_KEY_PROCESS_NAME + " isimli parametre tanımlı olmalıdır.",
					new String[] { SP_PARAM_KEY_PROCESS_NAME });

		try {
			String processName = spin.getAsString(SP_PARAM_KEY_PROCESS_NAME);
			String version = null;
			if (spin.existsAndNotEmpty(SP_PARAM_KEY_FILE_VERSION))
				version = spin.getAsString(SP_PARAM_KEY_FILE_VERSION);

			Date dateParam = null;
			if (spin.existsAndNotEmpty(SP_PARAM_KEY_FILE_DATE)) {
				try {
					dateParam = MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(SP_PARAM_KEY_FILE_DATE));
				}
				catch (ParseException e) {
					throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ005, "FILE_DATE parametresi YYYYMMDD formatında olmalıdır.");
				}
			}

			BistechFTPFiles ftpFile = BistechFTPFiles.getFTPFileFromProcessName(processName);

			if (ftpFile == null) {
				MkkLogger.log(MkkLevel.WARN, processName.concat(" isimli süreç ile eşleştirilmiş FTP dosya tanımı bulunamamıştır."), null);
				throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ002, processName.concat(" isimli süreç ile eşleştirilmiş FTP dosya tanımı bulunamamıştır."),
						new String[] { processName });
			}
			
			boolean isPartial = ftpFile.isPartial();
			
			if(!isPartial) {
				String fileNameFilter = ftpFile.getFtpFileName(version, dateParam);

				HashMap<String, File> fileMap = FtpUtil.getFilesFromFTPWithFilter(FtpParams.valueOf(ftpFile.getFtpParam()), fileNameFilter, "CSV");

				if (fileMap != null && !fileMap.keySet().isEmpty()) {
					String fileName = String.valueOf((fileMap.keySet().toArray())[0]);
					if (BistechDBUtils.isFTPFileExist(fileName)) {
						MkkLogger.log(MkkLevel.WARN, fileName.concat(" isimli dosya daha önce aktarılmıştır."), null);
						throw new KSPException(ErrorConstants.Bistech_ErrorCode_FTP11,
								fileName.concat(" isimli dosya daha önce FTP'den alınarak, MKK sistemine kaydedilmiştir."), new String[] { fileName });
					}

					File fileFromFTP = fileMap.get(fileName);
					String ftpContent = FileUtil.readTextFile(fileFromFTP, FTP_FILE_ENCONDING);	
					BistechDBUtils.saveFTPMessage(ftpContent, fileName, ftpFile.getPurpose());

					// Delete temp file
					deleteTempFile(fileFromFTP);
				}
			}
			else {
				String runMessage = processFtpFiles(ftpFile, version, 1, dateParam, 0, "");
				outSP.put(SP_PARAM_KEY_RUN_DESC, runMessage);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}
	
	
	private static String processFtpFiles(BistechFTPFiles ftpFile, String version, int part, Date dateParam, int totalLines, String result) throws KSPException {
		
		String fileNameFilter = "";
		
		try {
			
			
			fileNameFilter = ftpFile.getFtpFileNameWithPart(version, part, dateParam);

			HashMap<String, File> fileMap = FtpUtil.getFilesFromFTPWithFilter(FtpParams.valueOf(ftpFile.getFtpParam()), fileNameFilter, "CSV");
						
			if (fileMap != null && !fileMap.keySet().isEmpty()) {
				String fileName = String.valueOf((fileMap.keySet().toArray())[0]);
				if (BistechDBUtils.isFTPFileExist(fileName)) {
					MkkLogger.log(MkkLevel.WARN, fileName.concat(" isimli dosya daha önce aktarılmıştır."), null);
					throw new KSPException(ErrorConstants.Bistech_ErrorCode_FTP11,
							fileName.concat(" isimli dosya daha önce FTP'den alınarak, MKK sistemine kaydedilmiştir."), new String[] { fileName });
				}

				File fileFromFTP = fileMap.get(fileName);
				
				String ftpContent = FileUtil.readTextFile(fileFromFTP, FTP_FILE_ENCONDING);
				
				String firstLine = ftpContent.split(System.lineSeparator())[0];
				MkkLogger.log(MkkLevel.INFO, "processFtpFiles >> firstLine >> " + firstLine);
				String[] titles = StringUtils.split(firstLine, KSPConstants.CSV_DELIMITER);
				int fileLines = Integer.parseInt(titles[titles.length-2]);
				int totalFileLines =  Integer.parseInt(titles[titles.length-1]);
				
				BistechDBUtils.saveFTPMessage(ftpContent, fileName, ftpFile.getPurpose());

				// Delete temp file
				deleteTempFile(fileFromFTP);
				
				totalLines = totalLines + fileLines;
				
				if(totalLines < totalFileLines) {
					part = part + 1;
					if (!StringUtils.isEmpty(result))
							result = result + " , ";
					result += processFtpFiles(ftpFile, version, part, dateParam, totalLines, fileName + " : " + fileLines + "/" + totalFileLines);
				}else
					result += " " + fileName + " : " + fileLines + "/" + totalFileLines;
				if (totalLines > totalFileLines) {
					throw new  IllegalArgumentException("Dosyalarda ki kayıt sayısı uygun degil!");
				}
				
			}else if (part>1) 
				throw new FileNotFoundException("Eksik Dosya!");
		}
		catch (Exception e) {
			if (part>1){
				MkkLogger.log(MkkLevel.ERROR, "fileNameFilter: " + fileNameFilter + " Error: " + e.getMessage());
				throw new KSPException(ErrorConstants.X018_errorCode,"Tüm dosyalardaki toplam kayıt sayısı, takasbank tarafından gönderilen toplam kayıt sayısı alanındaki değere eşit değildir!");
			}else
				ExceptionHandler.throwException(e);
		}
		return result;
	}

	/**
	 * <b>Servis adi: </b>BISTECH_SAVE_MQ_MESSAGE<br>
	 * <b>Amac: </b>Bistech entegrasyonu kapsamında, MQ dan okunan mesajın tabloya yazılmasını sağlar <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(MESSAGE = Tabloya yazılacak MQ mesajı, VALIDATE = Mesaj validasyondan geçirilecek mi?<br>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return void
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BISTECH_SAVE_MQ_MESSAGE)
	public SP saveBistechMQMessage(SP spin) throws KSPException {
		SP result = new SP();
		if (spin == null)
			return result;

		try {
			if (spin.existsAndNotBlank(SP_PARAM_KEY_MESSAGE)) {
				String validationResult = null;
				String message = spin.getAsString(SP_PARAM_KEY_MESSAGE);
				if (spin.existsKey(SP_PARAM_KEY_VALIDATE))
					validationResult = validateBistechMessage(message);

				String senderRef = BistechDBUtils.saveMQMessage(message, validationResult);
				result.put("SENDER_REFERENCE", senderRef);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return result;
	}

	/**
	 * <b>Servis adi: </b>BISTECH_PROCESS_FTP_FILES_FOR_SDD <br>
	 * <b>Amac: </b>Bistech entegrasyonu kapsamında, Temerrüt için FTP'den okunan dosyaları veritabanına yazar <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(FILE_VERSION = Opsiyonel, Default = 1) <br>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return void
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BISTECH_PROCESS_FTP_FILES_FOR_SDD)
	public SP processFTPFilesForSDD(SP spin) throws KSPException {
		SP spout = new SP();

		try {

			BistechFTPFiles ftpFile = BistechFTPFiles.TE141;
			String fileNameFilter = ftpFile.getFtpFileNameFilterForSDD();
			HashMap<String, File> fileMap = FtpUtil.getFilesFromFTPWithFilter(FtpParams.valueOf(ftpFile.getFtpParam()), fileNameFilter, "CSV");
			File tempFile;
			StringBuilder notTransferedFileNames = new StringBuilder();
			int errorCount = 0;

			String fileName;
			for (Entry<String, File> fileEntry : fileMap.entrySet()) {
				fileName = fileEntry.getKey();
				if (BistechDBUtils.isFTPFileExist(fileName)) {
					MkkLogger.log(MkkLevel.WARN, fileName.concat(" isimli dosya daha önce aktarılmıştır."), null);
					notTransferedFileNames.append(fileName);
					notTransferedFileNames.append(", ");
					errorCount++;
					continue;
				}

				tempFile = fileEntry.getValue();
				String ftpContent = FileUtil.readTextFile(tempFile, FTP_FILE_ENCONDING);
				BistechDBUtils.saveFTPMessage(ftpContent, fileName, ftpFile.getPurpose());

				// Delete temp file
				deleteTempFile(tempFile);
			}

			int successCount = fileMap.keySet().size() - errorCount;
			StringBuffer sb = new StringBuffer();
			sb.append("Başarılı aktarılan dosya sayısı : ");
			sb.append(String.valueOf(successCount));
			sb.append(".");

			if (notTransferedFileNames.length() > 0) {
				String notTransferedFileNamesStr = notTransferedFileNames.toString().substring(0, notTransferedFileNames.length() - 2);
				sb.append(" Daha önce aktarılmış ve tekrar aktarılmayan dosya isimleri : ");
				sb.append(notTransferedFileNamesStr);
			}

			spout.put(SP_PARAM_KEY_RUN_DESC, sb.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>BISTECH_SEND_MESSAGES_TO_FAILED_QUEUE <br>
	 * <b>Amac: </b>Bistech entegrasyonu kapsamında, MQ dan okunan mesajların veritabanına yazılması sağlar <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(JMS_MSG_ID, JMS_MSG_CONTENT<br>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return void
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.BISTECH_SEND_MESSAGES_TO_FAILED_QUEUE)
	public SP sendMessagesToFailedQueue(SP spin) throws KSPException {
		Query<BistechMessages> query;
		Session session;
		try {
			session = HibernateUtil.getSession();
			query = session.createQuery("select message from BistechMessages message where message.msgState = :msgState order by message.senderReference asc");
			query.setParameter("msgState", BistechConstants.BISTECH_MESSAGE_STATE_INVALID);
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));

			List<BistechMessages> bistechMessageList = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, bistechMessageList.size());

			if (!bistechMessageList.isEmpty()) {
				for (BistechMessages bistechMessage : bistechMessageList) {
					try {
						JmsUtil.sendBistechMessageToQueue(BistechConstants.BISTECH_FAILED_QUEUE_NAME, bistechMessage.getMsgLobStr());

						bistechMessage.setMsgState(BistechConstants.BISTECH_MESSAGE_STATE_SENT_TO_FAILED_QUEUE);
						session.update(bistechMessage);
						session.flush();

						HibernateUtil.evict(bistechMessage);

					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.INFO, "Objid: " + bistechMessage.getObjid() + " , " +
						        "SenderReference: " + bistechMessage.getSenderReference() + " li bistech mesaji failed queue ya gonderilememistir !! ", e);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static String validateBistechMessage(String xmlMessage) {
		XmlOptions xmloptions = new XmlOptions();
		ArrayList<XmlError> errorList = new ArrayList<>();
		xmloptions.setErrorListener(errorList);
		try {
			XmlObject xmlObject;
			xmlObject = XmlObject.Factory.parse(Tools.getResourceContentStream(BistechConstants.BISTECH_XSD_NAME), xmloptions.setLoadLineNumbers().setLoadMessageDigest());
			XmlObject[] schemas = new XmlObject[] { xmlObject };
			SchemaTypeLoader loader = XmlBeans.compileXsd(schemas, null, new XmlOptions().setErrorListener(null).setCompileDownloadUrls().setCompileNoPvrRule());
			XmlObject object = loader.parse(xmlMessage, null, new XmlOptions().setLoadLineNumbers(XmlOptions.LOAD_LINE_NUMBERS_END_ELEMENT));
			object.validate(new XmlOptions().setErrorListener(errorList));

			StringBuffer validateErrorBuffer = new StringBuffer();
			int i = 1;
			for (XmlError error : errorList) {
				validateErrorBuffer.append("Validasyon sonucu - ");
				validateErrorBuffer.append(i++);
				validateErrorBuffer.append(":\n");
				validateErrorBuffer.append("Hata Satırı : ");
				validateErrorBuffer.append(error.getLine());
				validateErrorBuffer.append("\n");
				validateErrorBuffer.append("Hata Mesajı : ");
				validateErrorBuffer.append(error.getMessage());
				validateErrorBuffer.append("\n \n");
			}

			return StringUtils.removeEnd(validateErrorBuffer.toString(), "\n \n");

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, Tools.stackTraceToString(e));
			return e.getMessage();
		}
	}

	private static void deleteTempFile(File tempFile) {
		boolean deleteResult = tempFile.delete();
		if (deleteResult == false)
			MkkLogger.log(MkkLevel.WARN, "[" + tempFile.getAbsolutePath() + "] dosya silinememiştir!", null);
	}
}