package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BARCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CITY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CRI_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE_END;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE_START;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_CONTROL_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_START;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDERI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ILCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_REG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTTR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOT_TR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRINTSP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_INVREGPASSREQ_POSTBARCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SIFRE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.HashSet;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.InvPrintPwdFiles;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.PasswdChangeLogs;
import tr.com.mkk.ksp.common.CryptUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author osari
 *
 */
@Component(name = MksComponent.AccessControl)
public class YT44 implements AccessControlConstants {
	private static final String PARAM_KEY_PAGE_BREAK = "%%XGF PAGEBRK\n";
	private static final String PARAM_KEY_DETA = "DETA ^8^\n";
	private static final String PARAM_KEY_ERROR_CSV_LINE = "ERROR_CSV_LINE";
	private static final int PARAM_KEY_MAX_RECORD_COUNT = 45;
	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_PRINT_INV_REG_PASSWORD <br>
	 * <b>Amac: </b>Kullanıcı şifrelerini oluşturur ve basar.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_PRINT_INV_REG_PASSWORD)
	public SP printInvRegPassword(SP spin) throws KSPException {

		String islemTipi = spin.getAsString(PARAM_KEY_ISLEM_TIPI);
		String userCode = spin.getAsString(PARAM_KEY_SENDER);
		Session session = null;
		SP requestSp = new SP();
		CsvReader csv = null;

		try {
			session = HibernateUtil.getSession();

			int fileRecordCount = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(AccessControlConstants.ACCESS_CONTROL_YT44_FILE_RECORD_COUNT, "200").getKeyValue());

			MbrUser sender = null;
			SP userSP = new SP();
			userSP.put(PARAM_KEY_USER_CODE, spin.get(PARAM_KEY_SENDER).toString());
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
				sender = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));

			if (sender != null && !sender.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI))
				throw new KSPException(ErrorConstants.YT008_errorCode, "");

			if (islemTipi.equals(PARAM_KEY_CSV)) {
				SP orderResult = new SP();

				String csvString = spin.getAsString(PARAM_KEY_CSV);
				csv = CsvReader.parse(csvString);

				if (csv == null)
					throw new KSPException(ErrorConstants.KT101_errorCode, "");

				int csvRowCount = CsvUtil.getCsvRowCount(csvString);
				SP orderCountSP = new SP();
				orderCountSP.put(PARAM_KEY_MESSAGE_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
				orderCountSP.put(PARAM_KEY_ORDER_COUNT, csvRowCount);
				orderCountSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT);
				ServiceExecuter.execute(orderCountSP);

				HashSet<String> set = new HashSet<>(csvRowCount * 3 / 2);
				HashSet<String> setRegNo = new HashSet<>(csvRowCount * 3 / 2);

				int maxCsvRow = Integer.parseInt(CacheUtil
						.getGeneralParamByKeyCode(AccessControlConstants.ACCESS_CONTROL_YT44_CSV_MAX_ROW, KSPConstants.DEFAULT_CSV_MAX_ROW_COUNT)
						.getKeyValue());

				if (csvRowCount > maxCsvRow) {
					putError(orderResult, ErrorConstants.X006_errorCode, csvRowCount, maxCsvRow);
					return orderResult;
				}
				String csvRow = null;
				int i = 0;
				while (csv.readRecord()) {
					csvRow = csv.getRawRecord();
					if (csv.getValues().length != 2) {
						putError(orderResult, i, String.valueOf(i), ErrorConstants.X002_errorCode, "CSV Format Hatası", csvRow);
						return orderResult;
					}
					String seqNo = csv.get(0);
					if (!isNumeric(seqNo)) {
						putError(orderResult, i, String.valueOf(i), ErrorConstants.M082_errorCode,
								"Emir sıra no sayısal değerler içermeli ve 17 karakterden uzun olmamalıdır.", csvRow);
						return orderResult;
					}
					if (!set.add(csv.get(0))) {
						putError(orderResult, i, String.valueOf(i), ErrorConstants.M068_errorCode,
								"Mesaj içerisinde aynı emir numarasına sahip başka bir emir olmamalıdır.", csvRow);
						return orderResult;
					}
					if (!setRegNo.add(csv.get(1))) {
						putError(orderResult, i, String.valueOf(i), ErrorConstants.X002_errorCode,
								"Mesaj içerisinde aynı sicil numarasına sahip başka bir emir olmamalıdır.", csvRow);
						return orderResult;
					}
					requestSp.put(PARAM_KEY_TABLE, i, PARAM_KEY_INV_REG_NO, csv.get(1));
					requestSp.put(PARAM_KEY_TABLE, i, PARAM_KEY_CSV_ROW, csvRow);
					requestSp.put(PARAM_KEY_TABLE, i, PARAM_KEY_ORDER_INDEX, csv.get(0));
					i++;
				}
			}
			else {
				if (islemTipi.equals(PARAM_KEY_DATE)) {
					requestSp.put(PARAM_KEY_START_DATE, spin.getAsString(PARAM_KEY_DATE_START));
					requestSp.put(PARAM_KEY_END_DATE, spin.getAsString(PARAM_KEY_DATE_END));
				}
				else if (islemTipi.equals(PARAM_KEY_TR)) {
					requestSp.put(PARAM_KEY_COUNTRY_CODE, PARAM_KEY_TR);
					requestSp.put(PARAM_KEY_CITY_CODE, spin.getAsString(PARAM_KEY_IL));
					requestSp.put(PARAM_KEY_COUNTY_CODE, spin.getAsString(PARAM_KEY_ILCE));
				}
				else if (islemTipi.equals(PARAM_KEY_NOTTR)) {
					requestSp.put(PARAM_KEY_COUNTRY_CODE, PARAM_KEY_NOT_TR);
				}
				requestSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_PASSWD_REQ_BY_CRITERIA);
				requestSp = ServiceExecuter.execute(requestSp);
				if (islemTipi.equals(PARAM_KEY_NOTTR))
					requestSp.put(PARAM_KEY_COUNTRY_CODE, PARAM_KEY_NOT_TR);
			}

			int fileRecordIndex = 0;
			SP packageSp = new SP();
			String barcode = "";
			int siraNo = 1;
			String fileHeader = "SS_" + userCode + "_" + new MKKDateTime(true).toDateString();
			String fileControlHeader = "PG_" + userCode + "_" + new MKKDateTime(true).toDateString();

			String fileName = "";
			String fileControlName = "";

			for (int i = 0; i < requestSp.getSize(PARAM_KEY_TABLE); i++) {

				barcode = String.valueOf(SequenceGenerator.getNextValue(PARAM_KEY_SEQ_INVREGPASSREQ_POSTBARCODE));
				barcode = AccessControlUtil.generateBarcode(barcode);

				packageSp.put(PARAM_KEY_LIST, fileRecordIndex, KSPParameterConstants.PARAM_KEY_BARCODE, barcode);
				packageSp.put(PARAM_KEY_LIST, fileRecordIndex, PARAM_KEY_INV_REG_NO, requestSp.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_INV_REG_NO));

				if (requestSp.existsKey(PARAM_KEY_TABLE, i, PARAM_KEY_CSV_ROW)) {
					packageSp.put(PARAM_KEY_LIST, fileRecordIndex, PARAM_KEY_CSV_ROW, requestSp.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_CSV_ROW));
					packageSp.put(PARAM_KEY_LIST, fileRecordIndex, "ORDER_INDEX", requestSp.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_ORDER_INDEX));
				}
				fileRecordIndex++;
				if (fileRecordIndex == fileRecordCount) {
					fileName = fileHeader + "_" + packageSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_BARCODE) + "_" + siraNo + ".txt";
					fileControlName = fileControlHeader + "_" + packageSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_BARCODE) + "_" + siraNo + ".txt";
					packageSp.put(PARAM_KEY_FILE_NAME, fileName);
					packageSp.put(PARAM_KEY_FILE_CONTROL_NAME, fileControlName);
					packageSp.put(PARAM_KEY_USER_CODE, userCode);
					packageSp.put(PARAM_KEY_MESSAGE_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
					if (requestSp.existsKey(PARAM_KEY_COUNTRY_CODE))
						packageSp.put(PARAM_KEY_COUNTRY_CODE, requestSp.getAsString(PARAM_KEY_COUNTRY_CODE));
					packageSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_PRINT_PWD_BY_QUEUE);
					MkkLogger.log(MkkLevel.INFO, siraNo + ". paket queueya atıldı.");
					ServiceExecuter.executeInQueue(packageSp, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);
					fileRecordIndex = 0;
					packageSp = new SP();
					siraNo++;
				}
			}
			if (fileRecordIndex > 0) {
				fileName = fileHeader + "_" + packageSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_BARCODE) + "_" + siraNo + ".txt";
				fileControlName = fileControlHeader + "_" + packageSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_BARCODE) + "_" + siraNo + ".txt";
				packageSp.put(PARAM_KEY_FILE_NAME, fileName);
				packageSp.put(PARAM_KEY_FILE_CONTROL_NAME, fileControlName);
				packageSp.put(PARAM_KEY_USER_CODE, userCode);
				packageSp.put(PARAM_KEY_MESSAGE_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
				if (requestSp.existsKey(PARAM_KEY_COUNTRY_CODE))
					packageSp.put(PARAM_KEY_COUNTRY_CODE, requestSp.getAsString(PARAM_KEY_COUNTRY_CODE));
				packageSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_PRINT_PWD_BY_QUEUE);
				MkkLogger.log(MkkLevel.INFO, siraNo + ". paket queueya atıldı.");
				ServiceExecuter.executeInQueue(packageSp, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_PRINT_PWD_BY_QUEUE)
	public SP printPwdByQueue(SP packageSp) throws KSPException {
		 
		try {
			String msgIdOid = packageSp.getAsString(PARAM_KEY_MESSAGE_OID);
			String userCode = packageSp.getAsString(PARAM_KEY_USER_CODE);
			String fileName = packageSp.getAsString(PARAM_KEY_FILE_NAME);
			String fileControlName = packageSp.getAsString(PARAM_KEY_FILE_CONTROL_NAME);
			SP printSP = new SP();
			int fileStart = 0;
			String today = new MKKDateTime(true).toDateString();
			
			Session session = HibernateUtil.getSession();
			
			for (int index = 0; index < packageSp.getSize(PARAM_KEY_LIST); index++) {
				String orderIndex = "";
				String orderDetail = "";
				try {
					if (packageSp.existsKey(PARAM_KEY_LIST, index, PARAM_KEY_CSV_ROW)) {
						orderIndex = packageSp.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_ORDER_INDEX);
						orderDetail = packageSp.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_CSV_ROW);
					}

					printSP.put(PARAM_KEY_INV_REG_NO, packageSp.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_INV_REG_NO));
					printSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_PASSWD_REQ_BY_REGISTRY_NO_FOR_TR);
					printSP = ServiceExecuter.execute(printSP);
					printSP.put(PARAM_KEY_INV_REG_NO, packageSp.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_INV_REG_NO));
					printSP.put(PARAM_KEY_BARCODE, packageSp.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_BARCODE));
					printSP.put(PARAM_KEY_USER_CODE, userCode);

					MkkLogger.log(MkkLevel.INFO, fileName + " isimli dosyada " + packageSp.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_INV_REG_NO) + " sicil icin "
							+ (index + 1) + ". kayit basim islemine basladi.");

					if (fileStart == 0) {					
						SP userSP = new SP();
						userSP.put(PARAM_KEY_USER_CODE, userCode);
						userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
						userSP = ServiceExecuter.execute(userSP);

						InvPrintPwdFiles invFile = new InvPrintPwdFiles();
						InvPrintPwdFiles invFileCntrl = new InvPrintPwdFiles();

						invFile.setFileName(fileName);
						invFile.setFileType(PARAM_KEY_SIFRE);
						invFile.setMbrUserCodeOid(userSP.getAsString(PARAM_KEY_USER_OID));
						invFile.setPrintDate(today);
						EntityUtil.saveOrUpdateEntity(invFile);						

						invFileCntrl.setFileName(fileControlName);
						invFileCntrl.setFileType(PARAM_KEY_GONDERI);
						invFileCntrl.setMbrUserCodeOid(userSP.getAsString(PARAM_KEY_USER_OID));
						invFileCntrl.setPrintDate(today);
						EntityUtil.saveOrUpdateEntity(invFileCntrl);
					}

					SP pSP = new SP();
					pSP.setServiceName(MksServiceEnum.PRINT_INVESTOR_PASSWORD_EXSTRE);
					pSP.put(PARAM_KEY_PRINTSP, printSP);
					pSP.put(PARAM_KEY_FILE_NAME, fileName);
					pSP.put(PARAM_KEY_FILE_CONTROL_NAME, fileControlName);
					pSP.put(KSPParameterConstants.PARAM_KEY_FILE_START, fileStart);
					pSP.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
					fileStart++;
					ServiceExecuter.executeInNewTx(pSP);
					if (packageSp.existsKey(PARAM_KEY_LIST, index, PARAM_KEY_CSV_ROW))
						MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIndex, orderDetail, null);
				}
				catch (Exception e) {
					if (packageSp.existsKey(PARAM_KEY_LIST, index, PARAM_KEY_CSV_ROW))
						MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIndex, orderDetail, e);
				}
			}
			
			session.flush();
			
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_WEB_FILESERVER, fileName);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_WEB_FILESERVER, fileControlName);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	// PRINT_INVESTOR_PASSWORD_EXSTRE
	@MksService(serviceName = MksServiceEnum.PRINT_INVESTOR_PASSWORD_EXSTRE)
	public SP printInvestorPasswordEkstre(SP spin) throws KSPException {
		try {
			SP printSp = spin.get(PARAM_KEY_PRINTSP).toSP();
			String fileName = spin.getAsString(PARAM_KEY_FILE_NAME);
			String fileControlName = spin.getAsString(PARAM_KEY_FILE_CONTROL_NAME);
			int fileStart = Integer.parseInt(spin.getAsString(PARAM_KEY_FILE_START));
			String msgIdOid = spin.getAsString(PARAM_KEY_MSG_ID_OID);
			printInvestorPasswordInfoEkstre(printSp, fileName, fileControlName, fileStart, msgIdOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	private static void printInvestorPasswordInfoEkstre(SP printSp, String fileName, String fileControlName, int fileStart, String msgIdOid) throws KSPException {
		StringBuilder buff = new StringBuilder();
		StringBuilder buffControl = new StringBuilder();

		BufferedWriter fileOut = null;
		BufferedWriter fileControlOut = null;

		SP hesapSP = new SP();
		SP updatePswdReq = new SP();

		String barcode = "";

		StringBuilder isim = new StringBuilder();
		String address = "";
		String ward = "";// MAHALLE KÖY
		String postalCode = "";
		String city = "";// İL
		String county = "";// İLÇE
		String district = ""; // SEMT
		StringBuilder cntCounty;// İLÇE
		StringBuilder cntCity ;// İL

		String mbrId = "";
		String mbrIvrCode = "";
		String accNo = "";
		String accJoint = "";
		String partnerPct = "";

		try { 
		    
			String tempFileDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
			barcode = printSp.getAsString(PARAM_KEY_BARCODE);

			if (fileStart == 0) {
				fileOut = new BufferedWriter(
				        new OutputStreamWriter(new FileOutputStream(tempFileDir + fileName, false), KSPConstants.ENCODING_ISO_8859_9));
				fileControlOut = new BufferedWriter(
				        new OutputStreamWriter(new FileOutputStream(tempFileDir + fileControlName, false), KSPConstants.ENCODING_ISO_8859_9));
				buffControl.append("1" + new MKKDateTime(true).toDateString("") + "0000MERKEZİ KAYIT KURULUŞU\n");
			}
			else {
				fileOut = new BufferedWriter(
				        new OutputStreamWriter(new FileOutputStream(tempFileDir + fileName, true), KSPConstants.ENCODING_ISO_8859_9));
				fileControlOut = new BufferedWriter(
				        new OutputStreamWriter(new FileOutputStream(tempFileDir + fileControlName, true), KSPConstants.ENCODING_ISO_8859_9));
			}

			if (!printSp.existsKey(PARAM_KEY_INV_REG_OID)) {
				throw new KSPException(ErrorConstants.YT013_errorCode, "Sifre basimi yapilacak kayit bulunamadi.");
			}

			String invRegNo = printSp.getAsString(PARAM_KEY_INV_REG_NO);
			String invOid = printSp.getAsString(PARAM_KEY_INV_REG_OID);

			SP invSp = new SP();
			invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			invSp.put(PARAM_KEY_CRI_REG_NO, invRegNo);
			invSp.put(PARAM_KEY_INV_STAT, KSPConstants.HEPSI);
			invSp = ServiceExecuter.execute(invSp);

			if (invSp.isEmpty())
				throw new KSPException(ErrorConstants.Y017_errorCode, "yatırımcı sicil numarası sistemde kayıtlı olmalıdır.");

			// Adres bilgileri hazirlanir
			if (printSp.existsAndNotBlank("ADDRESS1")) {
				address = printSp.getAsString("ADDRESS1");
			}
			if (printSp.existsAndNotBlank("ADDRESS2")) {
				address += printSp.getAsString("ADDRESS2");
			}
			if (printSp.existsAndNotBlank("ADDRESS3")) {
				address += printSp.getAsString("ADDRESS3");
			}
			if (printSp.existsAndNotBlank("WARD")) {
				ward = printSp.getAsString("WARD");
			}
			if (printSp.existsAndNotBlank("DISTRICT")) {
				district = printSp.getAsString("DISTRICT");
			}
			if (printSp.existsAndNotBlank("POSTAL_CODE")) {
				postalCode = printSp.getAsString("POSTAL_CODE");
			}
			if (printSp.existsAndNotBlank("COUNTY_DESC")) {
				county = printSp.getAsString("COUNTY_DESC");
			}
			if (printSp.existsAndNotBlank("CITY_DESC")) {
				city = printSp.getAsString("CITY_DESC");
			}
			else if (printSp.existsAndNotBlank("CITY_NAME")) {
				city = printSp.getAsString("CITY_NAME");
			}

			// Generate the password
			String password = CryptUtil.generatePassword();

			SP createPasswordInfoSP = new SP();
			createPasswordInfoSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_CREATE_OR_UPDATE_INVESTOR_PASSWORD);
			createPasswordInfoSP.put("REGISTRY_NO", invRegNo);
			createPasswordInfoSP.put("REGISTRY_NO_OID", invOid);
			createPasswordInfoSP.put("PASSWORD", password);
			createPasswordInfoSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, msgIdOid);
			ServiceExecuter.execute(createPasswordInfoSP);

			updatePswdReq.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_INV_PASSWD_REQ);
			updatePswdReq.put("INV_REG_OID", invOid);
			updatePswdReq.put("INV_PASS_PRINT_STAT", KSPConstants.STAT_EVET);
			updatePswdReq.put("INV_PASS_ARRIVAL_STAT", KSPConstants.STAT_HAYIR);
			updatePswdReq.put("INV_PASS_SEND_STAT", KSPConstants.STAT_EVET);
			updatePswdReq.put("POSTAL_BARCODE", barcode);
			ServiceExecuter.execute(updatePswdReq);

			// dosya olusturulur
			buffControl.append("2" + barcode);

			if (null == printSp.getAsString(PARAM_KEY_TITLE) || printSp.getAsString(PARAM_KEY_TITLE).equals(""))
				isim.append(printSp.getAsString(PARAM_KEY_FIRST_NAME) + " " + printSp.getAsString("LAST_NAME"));
			else
				isim.append(printSp.getAsString(PARAM_KEY_TITLE));

			int j = isim.toString().length();

			while (j < 32) {
				isim.append(" ");
				j++;
			}

			buffControl.append(isim.toString().substring(0, 31));

			j = county.length();
			cntCounty = new StringBuilder(county);
			if (j > 15)
				cntCounty = new StringBuilder(cntCounty.substring(0, 15));
			while (j < 15) {
				cntCounty.append(" ");
				j++;
			}
			buffControl.append(cntCounty);


			cntCity = new StringBuilder(city);
			
			StringUtils.rightPad(StringUtils.substring(cntCity.toString(), 0, 15), 15);
			
			buffControl.append(cntCity);
			buffControl.append("0002500300      00000000000000");
			buffControl.append(address + ward + district + "\n");

			Session session = HibernateUtil.getSession();
			session.save(new PasswdChangeLogs("", invRegNo, isim.toString().substring(0, 31), "YT44", new MKKDateTime().getDateTime(), msgIdOid));

			// Account bilgilerini geri döner
			hesapSP.put("CRI_REG_NO", invRegNo);
			hesapSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
			hesapSP = ServiceExecuter.execute(hesapSP);

			int hesapSize = hesapSP.getSize(PARAM_KEY_LIST);

			int pageCount = 1;
			int remindRecordCount = 0;

			int recordCount = 0;
			int currPageCount = 2;

			// ACCOUNT
			remindRecordCount = PARAM_KEY_MAX_RECORD_COUNT;

			if (hesapSize > 0) {
				remindRecordCount = remindRecordCount - 3;
				if (hesapSize == remindRecordCount) {
					pageCount++;
					remindRecordCount = PARAM_KEY_MAX_RECORD_COUNT;
				}
				else {
					if (hesapSize % remindRecordCount == 0)
						pageCount = pageCount + (hesapSize / (remindRecordCount));
					else
						pageCount = pageCount + (hesapSize / (remindRecordCount)) + 1;
					
					remindRecordCount = remindRecordCount - (hesapSize % (remindRecordCount));
				}
			}

			/// ****** BİRİNCİ SAYFA BİLGİLERİ ********///
			buff.append("%!"); 
			buff.append("\n");
			buff.append("(sifre.jdt) STARTLM");

			String fiyat = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_MEKTUP_FIYAT_BILGISI).getKeyValue();
			buff.append("\n");
			buff.append("SAYF ^1^" + pageCount + "^" + new MKKDateTime(true).toDateString("/") + "^25^" + fiyat + "^" + "\n");
			buff.append("GEN1 ^");

			if (null == printSp.getAsString(PARAM_KEY_TITLE) || printSp.getAsString(PARAM_KEY_TITLE).equals(""))
				buff.append(printSp.getAsString("FIRST_NAME") + "^" + printSp.getAsString("LAST_NAME") + "^");
			else
				buff.append(printSp.getAsString("TITLE") + "^^");
		
			buff.append("(" + printSp.getAsString("CON_REC_PERSON") + ")^");
			buff.append(address + "^" + district + "^" + postalCode + "^" + county + "^" + city + "^" + barcode + "^\n");
			buff.append("GEN2 ^");
			buff.append(invRegNo + "^" + password + "^\n");
			buff.append(PARAM_KEY_PAGE_BREAK);
			buff.append("%%XGF (detay.jdt) SETJDT\n");
			buff.append("SAYF ^2^" + pageCount + "^\n");
			buff.append("DETA ^1^" + MKKDateTimeUtil.addDays(-1).toDateString("/") + "^\n");

			if (hesapSP.getSize(PARAM_KEY_LIST) != 0) {
				/// ****** HESAP GENEL BİLGİLERİ ******///
				buff.append(PARAM_KEY_DETA);
				buff.append("DETA ^2^HESAP BİLGİLERİNİZ^\n");
				buff.append("DETA ^3^ÜYE KODU - ÜYE ADI^HESAP NO^HESAP TÜRÜ^ORTAKLIK %^\n");
				recordCount = recordCount + 3;
			}

			int hesapIndex = 0;
			while (hesapIndex < hesapSP.getSize(PARAM_KEY_LIST)) {
				mbrId = hesapSP.getAsString(PARAM_KEY_LIST, hesapIndex, "MBR_ID");
				mbrIvrCode = hesapSP.getAsString(PARAM_KEY_LIST, hesapIndex, "MBR_IVR_CODE");
				accNo = hesapSP.getAsString(PARAM_KEY_LIST, hesapIndex, "MBR_ACC_NO");
				if (hesapSP.getAsString(PARAM_KEY_LIST, hesapIndex, "JOINT_ACC").equals("I"))
					accJoint = "Tekil";
				else if (hesapSP.getAsString(PARAM_KEY_LIST, hesapIndex, "JOINT_ACC").equals("J"))
					accJoint = "Müşterek";
				
				partnerPct = hesapSP.getAsString(PARAM_KEY_LIST, hesapIndex, "PARTNER_PCT");
				buff.append("DETA ^4^" + mbrId + " - " + mbrIvrCode + "^" + accNo + "^" + accJoint + "^" + partnerPct + "^\n");

				hesapIndex++;

				if (recordCount == PARAM_KEY_MAX_RECORD_COUNT - 1 && hesapIndex != hesapSP.getSize(PARAM_KEY_LIST)) {
					currPageCount++;
					buff.append(PARAM_KEY_DETA);
					buff.append(PARAM_KEY_PAGE_BREAK);
					buff.append("SAYF ^" + currPageCount + "^" + pageCount + "^\n");
					buff.append("DETA ^1^" + MKKDateTimeUtil.addDays(-1).toDateString("/") + "^\n");
					buff.append(PARAM_KEY_DETA);
					buff.append("DETA ^2^HESAP BİLGİLERİNİZ^\n");
					buff.append("DETA ^3^ÜYE KODU - ÜYE ADI^HESAP NO^HESAP TÜRÜ^ORTAKLIK %^\n");
					recordCount = 2;
				}

				recordCount++;
			}

			buff.append(PARAM_KEY_DETA);
			buff.append(PARAM_KEY_PAGE_BREAK);
			buff.append("%%EOF\n");

			fileOut.write(buff.toString());
			fileControlOut.write(buffControl.toString());
			buff.delete(0, buff.length());
			buffControl.delete(0, buffControl.length());
		
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (fileOut != null) {
				try {
					fileOut.close();
				}
				catch (IOException e) {
					MkkLogger.log(MkkLevel.ERROR, "printInvestorPasswordInfoEkstre is failed !!", e);	
				}
			}

			if (fileControlOut != null) {
				try {
					fileControlOut.close();
				}
				catch (IOException e) {
					MkkLogger.log(MkkLevel.ERROR, "printInvestorPasswordInfoEkstre is failed !!", e);	
				}
			}
		}
	}

	private static SP putError(SP spout, String errorCode, int length, int maxCsvRow) {
		spout.put(PARAM_KEY_LIST, 0, "ORDER_NO", 0);
		spout.put(PARAM_KEY_LIST, 0, "ERROR_CODE", errorCode);
		spout.put(PARAM_KEY_LIST, 0, "STATE", "0");
		spout.put(PARAM_KEY_LIST, 0, "ERROR_DETAILS", new ErrorCodeModel().findByErrorCode(errorCode).getErrorDesc()
				+ "\n" + "max. emir sayısı : " + maxCsvRow
				+ ", Gönderilen emir sayısı : " + length);
		spout.put(PARAM_KEY_LIST, 0, PARAM_KEY_ERROR_CSV_LINE, PARAM_KEY_ERROR_CSV_LINE);
		
		return spout;
	}

	private static SP putError(SP spout, int orderIndex, String seqNo, String errorCode, String errDesc, String csvRowText) {
		spout.put(PARAM_KEY_LIST, orderIndex, "ORDER_NO", seqNo);
		spout.put(PARAM_KEY_LIST, orderIndex, "ERROR_CODE", errorCode);
		spout.put(PARAM_KEY_LIST, orderIndex, "ERROR_DETAILS", errDesc);
		spout.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CSV_LINE, csvRowText);

		return spout;
	}
	
	/**
	 * 
	 * @param 	str
	 * @return	
	 */
	private static boolean isNumeric(String str) {
		boolean result = false;
		try {
			Long.parseLong(str);
			if (str.length() > KSPConstants.MAX_ORDER_NO_LENGTH) {
				return result;				
			}
			result = true;
		}
		catch (NumberFormatException err) {
			return false;
		}
		return result;
	}

}