package tr.com.mkk.ksp.common.csv;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CREATE_LOG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_CONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ERROR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ERROR_ROWS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_HEADER_ROWS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_TEXT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERRORS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_VALIDATION_ERRORS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_ONLINE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_REST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESULT_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALIDATION_ONLY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_CSV_HEADER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ZIP_FILE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CSV_MSG_FUNC_OID;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import org.apache.commons.lang3.StringUtils;
import org.apache.tika.io.IOUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.orm.CSVDailyLimit;
import tr.com.mkk.ksp.common.csv.orm.CSVTemplate;
import tr.com.mkk.ksp.common.csv.orm.CsvContent;
import tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction;
import tr.com.mkk.ksp.common.csv.orm.CsvTemplateParam;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author okayan
 *
 */
@Component(name = MksComponent.Common)
public class CsvUtil implements KSPConstants, ErrorConstants {
	
	public static final String MESSAGE = "CSV sisteme okutulurken hata oluştu.Mesaj No : ";
	
	/**
	 * Mesaj ön işlemlerini yaparak mesajı kaydeder.
	 * 
	 * @param inBag ekrandan gelen input verilerini tutan HashMap nesnesi
	 * @param msgType mesaj tipi
	 * @param purpose mesaj işlevi
	 * @return genel mesaj bilgilerinin bulunduğu HashMap nesnesi
	 * @throws KSPException
	 */
	public static SP callAccessControlProcessMessage(SP inBag, String msgType, String purpose) throws KSPException {
		SP message = new SP();
		SP spout;
		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
		message.put(MESSAGE_PARAM_RECEIVER, MKK_CODE);
		message.put(MESSAGE_PARAM_SENDER_USER, inBag.getAsString(PARAM_KEY_USER_CODE));
		message.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, inBag.getAsString(PARAM_KEY_MBR_ID));

		// check the SmartCard ....
		if (inBag.existsKey(CS_SESSION_PARAM_KEY_CORE_CORE_RC)) {
			// SmartCard present
			message.put(MESSAGE_PARAM_XML, inBag.get(CS_SESSION_PARAM_KEY_CORE_CORE_RC).toString());
			message.put(MESSAGE_PARAM_SIGN, inBag.get(CS_SESSION_PARAM_KEY_CORE_CORE_SIGN).toString());
		}
		else {
			// No Smartcard
			message.put(MESSAGE_PARAM_XML, "No SmartCard is present");
			message.put(MESSAGE_PARAM_SIGN, "");
		}
		message.put(MESSAGE_PARAM_PREPARATION_DATE, new MKKDateTime(true).toDateString());
		message.put(MESSAGE_PARAM_RECEIVED_DATE, new MKKDateTime(true).toDateString());
		message.put(MESSAGE_PARAM_SENDER_REFERENCE, "");
		message.put(MESSAGE_PARAM_PURPOSE, purpose);
		message.put(MESSAGE_PARAM_VERSION, KSPConstants.VERSION);
		message.put(MESSAGE_PARAM_TYPE, msgType);
		try {
			spout = ServiceExecuter.executeInNewTx(message);

			message.put(MESSAGE_PARAM_MESSAGE_ID, spout.getAsString(MESSAGE_PARAM_MESSAGE_ID));
			message.put(MESSAGE_PARAM_MESSAGE_OID, spout.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			message.put(MESSAGE_PARAM_SENDER_USER_TYPE, spout.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE));
			message.put(MESSAGE_PARAM_MESSAGE_FUNCTION_OID, spout.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID));

			if (message.existsKey(MESSAGE_PARAM_XML))
				message.remove(MESSAGE_PARAM_XML);
			if (message.existsKey(MESSAGE_PARAM_SIGN))
				message.remove(MESSAGE_PARAM_SIGN);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return message;
	}

	public static SP callAccessControlGetDefinedMsgFuncByOid(String msgIdOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		spIn.put(PARAM_KEY_MSG_FUNC_OID, msgIdOid);
		return ServiceExecuter.execute(spIn);
	}

	private static final SP getMessageFunction(String messageFunction) throws KSPException {
		SP sp = new SP();
		sp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		sp.put(PARAM_KEY_MSG_FUNC_CODE, messageFunction);
		return ServiceExecuter.execute(sp);
	}

	/*
	 * ID'si verilen Üyenin OID'sini döner.
	 * 
	 * @param mbrId
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getMemberOidFromId(String mbrId) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		spIn.put(PARAM_KEY_MEMBER_ID, mbrId);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey(PARAM_KEY_MBR_OID))
			return spOut.getAsString(PARAM_KEY_MBR_OID);
		return null;
	}

	/**
	 * İşlev bazında kullanıcı yetki kontrolünü yapar.
	 * 
	 * @param userCode kullanıcı tipi
	 * @param mbrId üye kodu
	 * @param msgType mesaj tipi
	 * @param msgPurpose mesaj işlevi
	 * @return
	 * @throws KSPException
	 */
	public static SP callAccessControlAskForPrivilage(String userCode, String mbrId, String msgType, String msgPurpose) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put(PARAM_KEY_USER_CODE, userCode);
		spIn.put(PARAM_KEY_MBR_ID, mbrId);
		spIn.put(PARAM_KEY_MSG_TYPE, msgType);
		spIn.put(PARAM_KEY_MSG_PURPOSE, msgPurpose);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * COMMON_CREATE_CSV_LOG_ON_ERROR Csv satırı validation sırasında hata almışsa alınan hatayı döner ve csv logunu oluşturur
	 * 
	 * @param CSV_ROW_INDEX csv'nin ilgili satır indeksi
	 * @param CSV_ROW csv'nin ilgili satırı
	 * @param CSV_ERROR validation sonrası servise gönderilen sp'deki CSV_ERROR değeri
	 * @param MESSAGE_OID mesaj oid
	 * @param CREATE_LOG boolean / (TRUE/FALSE) default true
	 * @return ERROR_CODE, ERROR_DESC
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_CREATE_CSV_LOG_ON_ERROR)
	public SP createCSVLogOnError(SP spin) throws KSPException {
		SP spOut = new SP();
		SP spErrors = spin.get(PARAM_KEY_CSV_ERROR).toSP();
		String csvRowIndex = spin.getAsString(PARAM_KEY_CSV_ROW_INDEX);
		String msgOid = spin.getAsString(MESSAGE_PARAM_MESSAGE_OID);
		String csvRow = spin.getAsStringNotFound(PARAM_KEY_CSV_ROW);
		String[] csvValues = csvRow.split(KSPConstants.CSV_DELIMITER);
		String msgSeqNo = csvValues[0];				
		boolean createCsvLog = spin.existsKey(PARAM_KEY_CREATE_LOG) ? spin.get(PARAM_KEY_CREATE_LOG).toBoolean() : Boolean.TRUE;
	 
		for (int i = 0; i < spErrors.getSize(PARAM_KEY_ERRORS); i++) {
			if (spErrors.getAsString(PARAM_KEY_ERRORS, i, PARAM_KEY_CSV_ROW_INDEX).equals(csvRowIndex)) {
				String errorCode = spErrors.getAsString(PARAM_KEY_ERRORS, i, PARAM_KEY_ERROR_CODE);
				spOut.put(PARAM_KEY_ERROR_CODE, errorCode);
				String errorCodeDesc = ErrorCodeModel.findByErrorCodeByStatic(errorCode).getErrorDesc();
				spOut.put(PARAM_KEY_ERROR_DESC,errorCodeDesc != null ? errorCodeDesc : "" );
				if (createCsvLog)
					createCSVLog(msgOid, msgSeqNo, csvRow, errorCode);
				return spOut;
			}
		}
		return spOut;
	}
	
	/**
	 * CSV logu atan metot COMMON_LOG_CSV_OPERATIONS servisini çağırır. MESSAGE_OID, MSG_SEQ_NO, CSV_ROW, ERROR_CODE
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param csvRow
	 * @param e Log atılmasını gerektiren hata. Eğer hata olmayan bir durum için log atılıyorsa <tt>null</tt> gönderilir.
	 */
	public static void createCSVLog(String msgOid, String msgSeqNo, String csvRow, String errorCode) throws KSPException {
		MessageDetailUtil.createMessageDetail(msgOid, msgSeqNo, csvRow, errorCode, true);
	}


	@SuppressWarnings("unchecked")
	public static CsvMsgFunction getCsvMsgFunctionByOid(String csvMsgFuncOid) throws KSPException {
		CsvMsgFunction cmf = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<CsvMsgFunction> query = session.createQuery("select cmf from CsvMsgFunction cmf where cmf.objid = :objid ");
			query.setParameter("objid", csvMsgFuncOid);
			List<CsvMsgFunction> list = query.list();
			if (!list.isEmpty())
				cmf =  list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return cmf;
	}

 
	@SuppressWarnings("unchecked")
	private static final CsvMsgFunction getCsvMsgFunctionByMessageFunctionOid(String msgFuncOid) throws KSPException {
		CsvMsgFunction cmf = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<CsvMsgFunction> query = session.createQuery("select cmf from CsvMsgFunction cmf where cmf.msgFunctionOid = :msgFuncOid ");
			query.setParameter("msgFuncOid", msgFuncOid);
			List<CsvMsgFunction> list = query.list();
			if (!list.isEmpty())
				cmf =  list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return cmf;
	}

 
	@SuppressWarnings("unchecked")
	public static CSVTemplate getCSVTemplateByMsgFuncOid(String csvMsgFuncOid) throws KSPException {
		CSVTemplate ct = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<CSVTemplate> query = session.createQuery("select ct from CSVTemplate ct where ct.csvMsgFunction.objid = :csvMsgFuncOid ");
			query.setParameter(QUERY_PARAM_CSV_MSG_FUNC_OID, csvMsgFuncOid);
			List<CSVTemplate> list = query.list();
			if (!list.isEmpty())
				ct =  list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return ct;
	}

	@SuppressWarnings("unchecked")
	public static List<CsvTemplateParam> getCSVTemplateParamsByMsgFunctionOid(String csvMsgFunctionOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<CsvTemplateParam> query = session.createQuery("select ctp from CsvTemplateParam ctp where ctp.csvTemplate.csvMsgFunction.objid = :csvMsgFunctionOid");
			query.setParameter("csvMsgFunctionOid", csvMsgFunctionOid);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return new ArrayList<>();
	}

 
	@SuppressWarnings("unchecked")
	public static CSVTemplate getCSVTemplateByOid(String csvTemplateOid) throws KSPException {
		CSVTemplate ct = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<CSVTemplate> query = session.createQuery("select ct from CSVTemplate ct where ct.objid = :objid ");
			query.setParameter("objid", csvTemplateOid);
			List<CSVTemplate> list = query.list();
			if (!list.isEmpty())
				ct =  list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return ct;
	}

 
	@SuppressWarnings("unchecked")
	public static CSVDailyLimit getCSVDailyLimit(String mbrIdOid, String csvMsgFuncOid) throws KSPException {
		CSVDailyLimit ct = null;
		Session session = null;
		try {

			session = HibernateUtil.getSession();
			Query<CSVDailyLimit> query = session.createQuery("select ct from CSVDailyLimit ct " +
					"where ct.csvMsgFunction.objid = :csvMsgFuncOid " +
					"and ct.mbrIdOid = :mbrIdOid " +
					"and ct.processDate <=to_date(:today,'YYYYMMDD') ");
			query.setParameter("csvMsgFuncOid", csvMsgFuncOid);
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("today", new MKKDateTime(true).toDateString());

			List<CSVDailyLimit> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return ct;
	}

 
	@SuppressWarnings("unchecked")
	public static void updateCSVDailyLimit(String mbrIdOid, String csvMsgFuncOid, BigDecimal processRow) throws KSPException {
		CSVDailyLimit ct = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<CSVDailyLimit> query = session.createQuery("select ct from CSVDailyLimit ct " +
					"where ct.csvMsgFunction.objid = :csvMsgFuncOid " +
					"and ct.mbrIdOid = :mbrIdOid " +
					"and ct.processDate =to_date(:today,'YYYYMMDD') ");
			query.setParameter("csvMsgFuncOid", csvMsgFuncOid);
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("today", new MKKDateTime(true).toDateString());

			List<CSVDailyLimit> list = query.list();
			if (!list.isEmpty()) {
				ct = list.get(0);
				BigDecimal totalProcessRow = ct.getProcessRow().add(processRow);
				ct.setProcessRow(totalProcessRow);
				session.update(ct);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
	}

	/**
	 * CSV icindeki emir sayısını(ORDER_COUNT) MESSAGES tablosuna kaydeder
	 * 
	 * @param msgOid mesaj objidsi
	 * @param orderCount emir sayısı
	 * @throws KSPException
	 */
	public static void callAccessControlUpdateMessageOrderCount(String msgOid, String orderCount) throws KSPException {
		SP messageSP = new SP();
		messageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT);
		messageSP.put(MESSAGE_PARAM_MESSAGE_OID, msgOid);
		messageSP.put(MESSAGE_PARAM_ORDER_COUNT, orderCount);
		ServiceExecuter.execute(messageSP);
	}

	/**
	 * CSV'de Break on error'e neden olan bir hata alındığında ekrana verilen hatayı MESSAGES tablosuna kaydeder
	 * 
	 * @param msgOid mesaj objidsi
	 * @param errorCodeOid hata objidsi
	 * @throws KSPException
	 */
	public static void callAccessControlUpdateMessageError(String msgOid, String errorCodeOid) throws KSPException {
		SP messageSP = new SP();
		messageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE);
		messageSP.put(MESSAGE_PARAM_MESSAGE_OID, msgOid);
		messageSP.put(MESSAGE_PARAM_ERROR_CODE_OID, errorCodeOid);
		ServiceExecuter.execute(messageSP);
	}

	/**
	 * SERVICE : MKS2_UPLOAD_CSV used by MKS 2.0
	 * 
	 * @param SP contains MSG_FUNCTION_OID, FILE_NAME, USER_CODE, MBR_ID, ZIP_FILE ("true"|"false"), CSV_TEXT(base64 encoded file)
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings({ "rawtypes" })
	@RemoteService
	@MksService(serviceName = MksServiceEnum.MKS2_UPLOAD_CSV)
	public SP uploadCSV(SP inBag) throws KSPException {
		
		SP outBag = new SP();
		try {
			String messageFunction = inBag.get(PARAM_KEY_MSG_FUNCTION).toString();
			String fileName = inBag.get(PARAM_KEY_FILE_NAME).toString();		
			boolean validationOnly = inBag.existsKey(PARAM_KEY_VALIDATION_ONLY) ?  inBag.get(PARAM_KEY_VALIDATION_ONLY).toBoolean() : Boolean.FALSE;
	 
			SP spMsgFunction = getMessageFunction(messageFunction);

			CsvMsgFunction csvMsgFunction = getCsvMsgFunctionByMessageFunctionOid(spMsgFunction.getAsString(PARAM_KEY_MSG_FUNC_OID));
			if(csvMsgFunction== null)
				throw new KSPException(ErrorConstants.BS044_errorCode, "Tanımsız CSV mesaj fonksiyonu bulunmaktadır. Tanımlanması gereken  mesaj fonksiyonu: " +messageFunction );
			
			SP spin = CsvUtil.callAccessControlProcessMessage(inBag, spMsgFunction.getAsString(PARAM_KEY_MSG_TYPE),
			        spMsgFunction.getAsString(PARAM_KEY_MSG_FUNC_CODE));

			MkkLogger.log(MkkLevel.INFO, "Dosya : " + fileName + " Mesaj Objid : " + spin.getAsString(MESSAGE_PARAM_MESSAGE_OID) + " yuklenmistir!");

			if (!validationOnly) {
				SP spAuth = CsvUtil.callAccessControlAskForPrivilage(
				        inBag.get(PARAM_KEY_USER_CODE).toString(),
				        inBag.get(PARAM_KEY_MBR_ID).toString(),
				        spMsgFunction.getAsString(PARAM_KEY_MSG_TYPE),
				        spMsgFunction.getAsString(PARAM_KEY_MSG_FUNC_CODE));
				if (!spAuth.existsKey(PARAM_KEY_AUTH_ID_OID))
					throw new KSPException(tr.com.mkk.ksp.common.intface.ErrorConstants.MY04_errorCode, "Kullancının bu mesaj işlevine yetkisi olmalıdır.");
			}

			String mbrIdOid = CsvUtil.getMemberOidFromId(spin.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE));
			CsvValidator validator = new CsvValidator(csvMsgFunction);

			String csvContent = "";
			if (inBag.get(PARAM_KEY_ZIP_FILE).toString().equals("true")) {

				String tempFileDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
				File temp = File.createTempFile("temporaryFile", ".zip", new File(tempFileDir));
				temp.deleteOnExit();

				try (OutputStream out = new FileOutputStream(temp); ZipFile zf = new ZipFile(temp);) {

					byte[] buf = Base64Util.getBase64Decoder(inBag.get(PARAM_KEY_CSV_TEXT).toString());
					out.write(buf);

					StringBuilder strCSV = new StringBuilder();
					for (Enumeration entries = zf.entries(); entries.hasMoreElements();) {
						ZipEntry entry = (ZipEntry) entries.nextElement();
						InputStream ins = zf.getInputStream(entry);

						String lineSeparator = System.getProperty("line.separator");
						for (String str : IOUtils.readLines(ins, KSPConstants.ENCODING_ISO_8859_9)) {
							strCSV.append(str + lineSeparator);
						}
					}
					csvContent = strCSV.toString();
				}
			}
			else {
				// if the selected file is not zip file, then directly put the file content to the CSV key of SP 
					csvContent = new String(Base64Util.getBase64Decoder(inBag.get(PARAM_KEY_CSV_TEXT).toString()), KSPConstants.ENCODING_ISO_8859_9);
			}

			String msgIdOid = spin.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			CSVResults csvResults = validator.validate(csvContent, fileName, mbrIdOid, msgIdOid);
			csvContent = null;
			String messageId = spin.getAsString(MESSAGE_PARAM_MESSAGE_ID);
			String message = "";
			StringBuilder sbErrorMessage = new StringBuilder();
			inBag.remove(PARAM_KEY_CSV_TEXT);
			spin = spin.putAll(inBag);
			if ((validator.breakOnCommonError() && csvResults.hasCommonError()) || (validator.breakOnRegExpError() && csvResults.hasRegExpError())) {
				message = MESSAGE + messageId;
				List errors = csvResults.getErrorResults();
				for (int i = 0; i < errors.size(); i++) {
					CsvError er = (CsvError) errors.get(i);
					// if there are more than one error, overrides first errors and updates last one.
					CsvUtil.callAccessControlUpdateMessageError(msgIdOid, ErrorCodeModel.findByErrorCodeByStatic(er.getErrorCode()).getObjid());
					sbErrorMessage.append(er.getRow()).append("...").append(er.getErrorCode()).append(",").append(er.getErrorDesc()).append(" \n");

				}
			}
			else {
				String serviceName = csvMsgFunction.getMksService();
				// make the actual CSV processin
				spin.setServiceName(MksServiceEnum.valueOf(serviceName));
				spin.put(PARAM_KEY_CSV, csvResults.getSucessesRowsAsString());
				spin.put(PARAM_KEY_CSV_HEADER_ROWS, csvResults.getHeaderRowsAsString());
				spin.put(PARAM_KEY_CSV_ERROR_ROWS, csvResults.getErrorRowsAsString());
				spin.put(MESSAGE_PARAM_MSG_FUNCTION_OID, csvMsgFunction.getMsgFunctionOid());
				boolean hasValidationErrors = false;
				try {
					if (null != csvMsgFunction.getValidatorClassName() && !"".equals(csvMsgFunction.getValidatorClassName())) {
						Class clazz = Class.forName(csvMsgFunction.getValidatorClassName());
						PreCsvValidator csvValidator = (PreCsvValidator) clazz.newInstance();
						csvValidator.validateCSV(spin);
					}
				}
				catch (KSPException ex) {
					message = MESSAGE + messageId;
					ErrorCode er = new ErrorCodeModel().findByErrorCode(ex.getCode());
					sbErrorMessage.append("...").append(ex.getCode()).append(" - ").append(er.getErrorDesc()).append(" \n");
					CsvUtil.callAccessControlUpdateMessageError(msgIdOid, er.getObjid());
					hasValidationErrors = true;
				}
				catch (Exception ex) {
					ExceptionHandler.throwException(ex);
				}
				outBag.put(PARAM_KEY_HAS_VALIDATION_ERRORS, hasValidationErrors);
				if (!hasValidationErrors) {
					// -------------------------------------------------------------------------------------
					// CSV_MSG_FUNCTIONS tablosunda tanımlanan queue ismine göre
					// execute işlemi gerçekleşir
					// -------------------------------------------------------------------------------------
					if (!validationOnly)
						ServiceExecuter.executeInQueue(spin, csvMsgFunction.getQueueName());

					CsvUtil.updateCSVDailyLimit(mbrIdOid, csvMsgFunction.getObjid(), new BigDecimal(validator.getCsvRowCount()));
					if (serviceName.equals(MksServiceEnum.YF_BATCH_TRADE_CSV.toString()))
						message = "CSV Dosyası başarı ile sisteme kaydedilmiştir. Mesaja ait sonuçları mesaj numarası kullanarak RP151 Yatırım Fonu Batch CSV Raporu'ndan takip edebilirsiniz. Mesaj No : "
						        + messageId;
					else
						message = "CSV Dosyası başarı ile sisteme kaydedilmiştir. Mesaja ait sonuçları mesaj numarası kullanarak LOG RAPORU'ndan takip edebilirsiniz. Mesaj No : "
						        + messageId;
				}
			}
			outBag.put(PARAM_KEY_RESULT_MESSAGE, message + "\n" + sbErrorMessage.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return outBag;
	}

	public static int getCsvRowCount(String csvContent) {
		// Dosya sonunda enter karakteri varsa temizleniyor..
		while (csvContent.endsWith(KSPConstants.CSV_END_OF_LINE)) {
			csvContent = csvContent.substring(0, csvContent.length() - 2);
		}

		return StringUtils.countMatches(csvContent, KSPConstants.CSV_END_OF_LINE) + 1;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKS_CSV_EXECUTER)
	public SP validateAndExecute(SP spin) throws KSPException {

		String messageId = "";
		String message = "";
		String msgIdOid = "";
		StringBuilder sbErrorMessage = new StringBuilder("");
		SP spOut = new SP();
		String errorCode = ErrorConstants._0000_errorCode;
		String errorDesc = "";
		try {
			CsvMsgFunction csvMsgFunction = getCsvMsgFunctionByMessageFunctionOid(spin.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID));
			if (csvMsgFunction == null)
				throw new KSPException(ErrorConstants.BS044_errorCode, "Tanımsız CSV mesaj fonksiyonu bulunmaktadır.");

			CsvValidator validator = new CsvValidator(csvMsgFunction);
			String mbrIdOid = CsvUtil.getMemberOidFromId(spin.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE));

			String csvContent = "";

			if (spin.existsKey(PARAM_KEY_IS_ONLINE) && StringUtils.equals(csvMsgFunction.getOnline(), KSPConstants.EVET)) {

				if (spin.existsAndNotBlank(PARAM_KEY_XML_CSV_HEADER))
					csvContent += spin.getAsString(PARAM_KEY_XML_CSV_HEADER) + "\n";

				csvContent += XmlUtil.xmlToCSV(HibernateUtil.clobToString(csvMsgFunction.getXslStyle()), XmlUtil.formatXMLContent(spin.getAsString("XML_CSV")));
			}
			else {
				csvContent = spin.getAsString(PARAM_KEY_CSV_CONTENT);
			}

			msgIdOid = spin.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			CSVResults csvResults = validator.validate(csvContent, spin.getAsString(PARAM_KEY_FILE_NAME), mbrIdOid, msgIdOid);

			messageId = spin.getAsString(MESSAGE_PARAM_MESSAGE_ID);

			if (spin.existsKey(PARAM_KEY_MAX_ROW) && validator.getCsvRowCount() > spin.get(PARAM_KEY_MAX_ROW).toInteger())
				sbErrorMessage.append("Mesaj sisteme okutulurken hata oluştu. En fazla emir adedi: " + spin.get(PARAM_KEY_MAX_ROW).toInteger());
			else {
				if (validator.breakOnCommonError() && csvResults.hasCommonError()) {
					message = MESSAGE + messageId;
					List<CsvError> errors = csvResults.getErrorResults();
					for (int i = 0; i < errors.size(); i++) {
						CsvError er =  errors.get(i);
						// if there are more than one error, overrides first errors
						// and updates last one.
						CsvUtil.callAccessControlUpdateMessageError(msgIdOid, ErrorCodeModel.findByErrorCodeByStatic(er.getErrorCode()).getObjid());
						errorCode = er.getErrorCode();
						errorDesc = er.getErrorDesc();
						sbErrorMessage.append(er.getRow()).append("...").append(er.getErrorCode()).append(",").append(er.getErrorDesc()).append("...");
					}
				}
				else if (validator.breakOnRegExpError() && csvResults.hasRegExpError()) {
					message = MESSAGE + messageId;
					List<CsvError> errors = csvResults.getErrorResults();
					for (int i = 0; i < errors.size(); i++) {
						CsvError er =   errors.get(i);
						CsvUtil.callAccessControlUpdateMessageError(msgIdOid, ErrorCodeModel.findByErrorCodeByStatic(er.getErrorCode()).getObjid());
						errorCode = er.getErrorCode();
						errorDesc = er.getErrorDesc();
						sbErrorMessage.append(er.getRow()).append("...").append(er.getErrorCode()).append(",").append(er.getErrorDesc()).append(" \n");
					}
				}
				else {
					// make the actual CSV processing
					String serviceName = csvMsgFunction.getMksService();
					spin.setServiceName(MksServiceEnum.valueOf(serviceName));
					spin.put(PARAM_KEY_CSV, csvResults.getSucessesRowsAsString());
					spin.put(PARAM_KEY_CSV_HEADER_ROWS, csvResults.getHeaderRowsAsString());
					spin.put(PARAM_KEY_CSV_ERROR_ROWS, csvResults.getErrorRowsAsString());
					spin.put(MESSAGE_PARAM_MSG_FUNCTION_OID, csvMsgFunction.getMsgFunctionOid());

					boolean hasValidationErrors = false;
					try {
						if (null != csvMsgFunction.getValidatorClassName() && !"".equals(csvMsgFunction.getValidatorClassName())) {
							Class<?> clazz = Class.forName(csvMsgFunction.getValidatorClassName());
							PreCsvValidator csvValidator = (PreCsvValidator) clazz.newInstance();
							csvValidator.validateCSV(spin);
						}
					}
					catch (Exception ex) {
						message = MESSAGE + messageId;
						ErrorCode er = new ErrorCodeModel().findByErrorCode(KSPException.getErrorCodeForCause(ex));
						errorCode = er.getErrorCode();
						errorDesc = er.getErrorDesc();
						sbErrorMessage.append("...").append(ex.getMessage()).append(" \n");
						CsvUtil.callAccessControlUpdateMessageError(msgIdOid, er.getObjid());
						hasValidationErrors = true;
					}
					
					if (!hasValidationErrors) {
						Session session = HibernateUtil.getSession();

						// Clear CSV content
						spin.remove(PARAM_KEY_CSV);
						spin.remove(PARAM_KEY_CSV_HEADER_ROWS);
						spin.remove(PARAM_KEY_CSV_ERROR_ROWS);

						// Store results on DB
						CsvContent csvContentObj = new CsvContent();
						csvContentObj.setCsvMsgFuncOid(csvMsgFunction.getObjid());
						csvContentObj.setMsgIdOid(msgIdOid);
						csvContentObj.setSuccessRows(HibernateUtil.stringToClob(csvResults.getSucessesRowsAsString()));
						csvContentObj.setErrorRows(HibernateUtil.stringToClob(csvResults.getErrorRowsAsString()));
						csvContentObj.setHeaderRows(HibernateUtil.stringToClob(csvResults.getHeaderRowsAsString()));
						csvContentObj.setSuccessRowCount(csvResults.getSuccessRowsCount());
						csvContentObj.setErrorRowCount(csvResults.getErrorRowsCount());

						session.save(csvContentObj);
						session.flush();

						spin.put(KSPConstants.CSV_CONTENT_OID, csvContentObj.getObjid());

						// -------------------------------------------------------------------------------------
						// CSV_MSG_FUNCTIONS tablosunda tanımlanan queue ismine göre
						// execute işlemi gerçekleşir
						// -------------------------------------------------------------------------------------
						ServiceExecuter.executeInQueue(spin, csvMsgFunction.getQueueName());

						CsvUtil.updateCSVDailyLimit(mbrIdOid, csvMsgFunction.getObjid(), new BigDecimal(validator.getCsvRowCount()));
						if (serviceName.equals(MksServiceEnum.YF_BATCH_TRADE_CSV.toString()))
							message = "CSV Dosyası başarı ile sisteme kaydedilmiştir. Mesaja ait sonuçları mesaj numarası kullanarak RP151 Yatırım Fonu Batch CSV Raporu'ndan takip edebilirsiniz. Mesaj No : "
							        + messageId;
						else
							message = "CSV Dosyası başarı ile sisteme kaydedilmiştir. Mesaja ait sonuçları mesaj numarası kullanarak LOG RAPORU'ndan takip edebilirsiniz. Mesaj No : "
							        + messageId;
					}
				}
			}

			spOut.put("RESULT", message + "\n" + sbErrorMessage.toString());
			spOut.put(KSPParameterConstants.PARAM_KEY_ERROR_DESC, sbErrorMessage.toString());

			if (!StringUtils.equals(errorCode, ErrorConstants._0000_errorCode) && ((spin.existsKey(PARAM_KEY_IS_ONLINE) || spin.existsKey(PARAM_KEY_IS_REST)) && StringUtils.equals(csvMsgFunction.getOnline(), KSPConstants.EVET)))
				throw new KSPException(errorCode, errorDesc);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}