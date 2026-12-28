package tr.com.mkk.ksp.account;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS3;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BARCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CITY_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CITY_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTY_AND_CITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTY_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CRI_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DISTRICT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POSTAL_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQUENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SIRA_NO_BASLANGIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SIRA_NO_BITIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;

import java.io.InputStream;
import java.math.BigDecimal;
import java.util.List;
import java.util.StringJoiner;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.InvPrintPwdFiles;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.orm.PrintMergeRegistry;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.jasper.JasperSPConverter;
import tr.com.mkk.ksp.common.jasper.JasperSPConverterFactory;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * TH114
 * 
 * @author ggunay
 */
@Component(name = MksComponent.Account)
public class TH114 implements KSPConstants, ErrorConstants {

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_PRINT_MERGE_REGISTRY)
	public SP printMergeRegistry(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String siraNoBaslangic 	= spIn.getAsString(PARAM_KEY_SIRA_NO_BASLANGIC);
			String siraNoBitis 		= spIn.getAsString(PARAM_KEY_SIRA_NO_BITIS);
			String userCode 		= spIn.getAsString(PARAM_KEY_SENDER);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select prm                             ");
			queryBuilder.append("    from PrintMergeRegistry prm          ");
			queryBuilder.append("   where prm.printStat=:printStat        ");
			
			if (StringUtils.isNotBlank(siraNoBaslangic))
				queryBuilder.append(" and prm.orderNo >= :siraNoBaslangic ");
			
			if (StringUtils.isNotBlank(siraNoBitis))
				queryBuilder.append(" and prm.orderNo <= :siraNoBitis     ");

			queryBuilder.append("order by prm.orderNo                     ");

			Query<PrintMergeRegistry> query = session.createQuery(queryBuilder.toString());
			query.setParameter("printStat", AccountConstants.STAT_HAYIR);
			
			if (StringUtils.isNotBlank(siraNoBaslangic))
				query.setParameter("siraNoBaslangic", new BigDecimal(siraNoBaslangic));
			
			if (StringUtils.isNotBlank(siraNoBitis))
				query.setParameter("siraNoBitis", new BigDecimal(siraNoBitis));

			List<PrintMergeRegistry> printMergeRegistryList = query.list();
			
			String fileNameHeader 	= "SS_" + userCode + "_" + new MKKDateTime(true).toDateString();
			String msgOid 			= spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			int rowNumber 			= 1;
			
			SP serviceSP = new SP();
			SP barcodeSP = new SP();

			for (PrintMergeRegistry printMergeRegistry : printMergeRegistryList) {

				String barcode = HibernateUtil.sequenceGenerator(AccountConstants.SEQ_INVMERGE_POSTBARCODE);

				barcodeSP.put(PARAM_KEY_SEQUENCE, barcode);
				barcodeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GENERATE_BARCODE);
				barcodeSP = ServiceExecuter.execute(barcodeSP);
				barcode = barcodeSP.getAsString(PARAM_KEY_BARCODE);

				serviceSP.put(PARAM_KEY_LIST, 0, PARAM_KEY_BARCODE, 	barcode);
				serviceSP.put(PARAM_KEY_LIST, 0, PARAM_KEY_NEW_REG_NO, 	printMergeRegistry.getNewRegNo());
				serviceSP.put(PARAM_KEY_LIST, 0, PARAM_KEY_OLD_REG_NO, 	printMergeRegistry.getOldRegNo());
				serviceSP.put(PARAM_KEY_LIST, 0, PARAM_KEY_OBJID, 		printMergeRegistry.getObjid());

				String fileName = fileNameHeader + "_" + barcode + "_" + rowNumber + ".pdf";
				serviceSP.put(PARAM_KEY_FILE_NAME, 					fileName);
				
				serviceSP.put(PARAM_KEY_USER_CODE, 					userCode);
				serviceSP.put(PARAM_KEY_MESSAGE_OID, 				msgOid);
				
				serviceSP.setServiceName(MksServiceEnum.ACCOUNT_PRINT_MERGE_REGISTRY_BY_QUEUE);

				ServiceExecuter.executeInQueue(serviceSP, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);
												
				rowNumber++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * 
	 * @param 	packageSp
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_PRINT_MERGE_REGISTRY_BY_QUEUE)
	public SP printRegistrationMergeLetterByQueue(SP packageSp) throws KSPException {
		try {
			
			String userCode = packageSp.getAsString(PARAM_KEY_USER_CODE);
			String fileName = packageSp.getAsString(PARAM_KEY_FILE_NAME);
		
			Session session = HibernateUtil.getSession();

			SP addressSP = new SP();
			SP investorSP = new SP();
			
			PrintMergeRegistry printMergeRegistry = session.get(PrintMergeRegistry.class, packageSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_OBJID));
		
			printMergeRegistry.setPrintDate(new MKKDateTime(true).toDateString());
			printMergeRegistry.setPrintTime(new MKKDateTime(false).toTimeString(":"));
			printMergeRegistry.setPrintStat(AccountConstants.STAT_EVET);
			printMergeRegistry.setPostalBarcode(packageSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_BARCODE));
			EntityUtil.saveOrUpdateEntity(printMergeRegistry);
			
			SP userSP = new SP();
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP.put(PARAM_KEY_USER_CODE, userCode);
			userSP = ServiceExecuter.execute(userSP);
			
			InvPrintPwdFiles invFile = new InvPrintPwdFiles();
			invFile.setFileName(fileName);
			invFile.setFileType(AccountConstants.FILE_TYPE_BIRLESIM);
			invFile.setMbrUserCodeOid(userSP.getAsString(PARAM_KEY_USER_OID));
			invFile.setPrintDate(new MKKDateTime(true).toDateString());
			EntityUtil.saveOrUpdateEntity(invFile);
			
			investorSP.clear();
			investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			investorSP.put(PARAM_KEY_CRI_REG_NO, 	packageSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_NEW_REG_NO));
			investorSP = ServiceExecuter.execute(investorSP);

			addressSP.put(PARAM_KEY_INV_OID, 		investorSP.getAsString(PARAM_KEY_INV_OID));
			addressSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_INVESTOR);
			addressSP = ServiceExecuter.execute(addressSP);

			addressSP.put(PARAM_KEY_NEW_INV_OID,	investorSP.getAsString(PARAM_KEY_INV_OID));
			addressSP.put(PARAM_KEY_NEW_REG_NO, 	packageSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_NEW_REG_NO));
			addressSP.put(PARAM_KEY_OLD_REG_NO, 	packageSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_OLD_REG_NO));
			addressSP.put(PARAM_KEY_FIRST_NAME, 	investorSP.getAsString(PARAM_KEY_FIRST_NAME));
			addressSP.put(PARAM_KEY_LAST_NAME, 		investorSP.getAsString(PARAM_KEY_LAST_NAME));
			addressSP.put(PARAM_KEY_TITLE, 			investorSP.getAsString(PARAM_KEY_TITLE));
							
			putRegistryMergeLetterOnFtp(getRegistrationMergeLetterPdfDocument(addressSP), fileName);
				
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * 
	 * @param 	addressSP
	 * @return
	 * @throws 	KSPException
	 */
	private static byte[] getRegistrationMergeLetterPdfDocument(SP spIn) throws KSPException {
		String city 				= "";
		String county 				= "";
		String countyAndCityContent = "";
		
		StringJoiner addressJoiner = new StringJoiner(" ");
		
		SP regMergeLetterContentSP = new SP();

		try {
			if (spIn.existsAndNotBlank(PARAM_KEY_ADDRESS1))
				addressJoiner.add(spIn.getAsString(PARAM_KEY_ADDRESS1));
			
			if (spIn.existsAndNotBlank(PARAM_KEY_ADDRESS2)) 
				addressJoiner.add(spIn.getAsString(PARAM_KEY_ADDRESS2));
			
			if (spIn.existsAndNotBlank(PARAM_KEY_ADDRESS3)) 
				addressJoiner.add(spIn.getAsString(PARAM_KEY_ADDRESS3));
			
			if (spIn.existsAndNotBlank(PARAM_KEY_DISTRICT)) 				// SEMT
				addressJoiner.add(spIn.getAsString(PARAM_KEY_DISTRICT));
			
			if (spIn.existsAndNotBlank(PARAM_KEY_POSTAL_CODE))
				addressJoiner.add(spIn.getAsString(PARAM_KEY_POSTAL_CODE));// POSTA KODU
			
			if (spIn.existsAndNotBlank(PARAM_KEY_COUNTY_DESC))
				county = spIn.getAsString(PARAM_KEY_COUNTY_DESC);			// İLÇE
			
			if (spIn.existsAndNotBlank(PARAM_KEY_CITY_DESC)) 
				city = spIn.getAsString(PARAM_KEY_CITY_DESC);				// İL
			else if (spIn.existsAndNotBlank(PARAM_KEY_CITY_NAME))
				city = spIn.getAsString(PARAM_KEY_CITY_NAME);				// İL
			
			if(StringUtils.isNotEmpty(county) && StringUtils.isNotEmpty(city))
				countyAndCityContent = county + "/" + city;
			else if(StringUtils.isNotEmpty(county))
				countyAndCityContent = county;
			else if(StringUtils.isNotEmpty(city))
				countyAndCityContent = city;
			
			String titleContent = "";			
			if (StringUtils.isEmpty(spIn.getAsString(PARAM_KEY_TITLE)))
				titleContent = spIn.getAsString(PARAM_KEY_FIRST_NAME) + " " + spIn.getAsString(PARAM_KEY_LAST_NAME);
			else
				titleContent = spIn.getAsString(PARAM_KEY_TITLE);
			
			String newRegNo = spIn.getAsString(PARAM_KEY_NEW_REG_NO);
			String oldRegNo = spIn.getAsString(PARAM_KEY_OLD_REG_NO);
			
			regMergeLetterContentSP.put(PARAM_KEY_ADDRESS, 			addressJoiner.toString());
			regMergeLetterContentSP.put(PARAM_KEY_TITLE, 			titleContent);
			regMergeLetterContentSP.put(PARAM_KEY_COUNTY_AND_CITY, 	countyAndCityContent);
			regMergeLetterContentSP.put(PARAM_KEY_OLD_REG_NO, 		oldRegNo);
			regMergeLetterContentSP.put(PARAM_KEY_NEW_REG_NO, 		newRegNo);
	
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return createRegistrationMergeLetterPdfDocumentWithSP(AccountConstants.REGISTRATION_MERGE_LETTER_DIRECTORY, 
				  											  AccountConstants.REGISTRATION_MERGE_LETTER_FILE_NAME, 
				  											  regMergeLetterContentSP);	
	}
	
	/**
	 * 
	 * @param 	fileDirectory
	 * @param 	fileName
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	private static byte[] createRegistrationMergeLetterPdfDocumentWithSP(String fileDirectory, String fileName, SP spIn) throws KSPException {
		byte[] registrationMergeLetter = null;
		
		try {
			String filePath = fileDirectory + fileName;
			try(InputStream formInputStream = TH114.class.getResourceAsStream(filePath)){
				if(formInputStream == null)
					throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadi");
				
				JasperSPConverter jasperSPConv = JasperSPConverterFactory.getInstance().getJasperSPConverter(fileName, formInputStream);
				registrationMergeLetter = jasperSPConv.exportToPdf(spIn, null);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return registrationMergeLetter;
	}
	
	/**
	 * 
	 * @param 	document
	 * @param 	fileName
	 * @throws 	KSPException
	 */
	private static void putRegistryMergeLetterOnFtp(byte[] document, String fileName) throws KSPException {
		try {			
			FileUtil.writeTextToFile(fileName, new String(document, KSPConstants.ENCODING_ISO_8859_9), null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_WEB_FILESERVER, fileName);	
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
}