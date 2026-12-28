package tr.com.mkk.ksp.common.csv;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.csv.orm.CSVTemplate;
import tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction;
import tr.com.mkk.ksp.common.csv.orm.CsvTemplateParam;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.UploadedCSVFiles;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author okayan
 *
 */
public class CsvValidator {

	private CsvMsgFunction csvMsgFunction = null;
	private CSVTemplate csvTemplate = null;
	private List<CsvTemplateParam> csvParams = null;
	public static final  String TRUE = "T";
	public static final  String FALSE = "F";
	public static final  String TAB = "\t";
	boolean breakOnErrorCommon = false;
	boolean breakOnErrorRegExp = false;

	CsvReader csv;
	private int csvRowCount;

	/*
	 * Find the related record from the CSVTEMPLATE table. set the validator Just database operations are realized. preferences.
	 * 
	 * @param csv
	 */

	@SuppressWarnings("unchecked")
	public CsvValidator(CsvMsgFunction csvMsgFunction) throws KSPException {
		Session session = null;
		this.csvMsgFunction = csvMsgFunction;
		try {
			session = HibernateUtil.getSession();
			String sSql = "Select csvtemplate from CSVTemplate csvtemplate where csvtemplate.csvMsgFunction.objid =:csvMsgFunctionOid ";
			Query<CSVTemplate> query = session.createQuery(sSql);
			query.setParameter("csvMsgFunctionOid", csvMsgFunction.getObjid());
			List<CSVTemplate> lstCSVTemplates =  query.list();
			if (lstCSVTemplates.size() != 1)
				throw new KSPException(csvMsgFunction.getTitle() + " csv bulunamadı.");
			csvTemplate =  lstCSVTemplates.get(0);

			Query<CsvTemplateParam> paramsQuery = session.createQuery("select ctp from CsvTemplateParam ctp where ctp.csvTemplate.objid =:csvTemplateOid");
			paramsQuery.setParameter("csvTemplateOid", csvTemplate.getObjid());
			csvParams = paramsQuery.list();		
			breakOnErrorCommon = TRUE.equals(csvTemplate.getBreakOnErrorCommon()) ? Boolean.TRUE : Boolean.FALSE;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
	}

	/**
	 * If the given csvfilename was stored before this csv, it returns an error. Else stores the csvFileName Just Control the csvFileName
	 * 
	 * @param csvContent
	 * @param csvFileName
	 * @return
	 * @throws KSPException
	 * 
	 */
	@SuppressWarnings("unchecked")
	public CsvError validateCsvFileName(String csvFileName, String mbrIdOid) throws KSPException {
		CsvError err = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sSql = " Select ucf from UploadedCSVFiles ucf " +
					"where ucf.msgFunctionOid =:msgFunctionOid " +
					"and ucf.fileName =:fileName " +
					"and ucf.sdrMbrIdOid = :sdrMbrIdOid " +
					"and ucf.processDate = to_date(:processDate,'yyyymmdd') ";

			Query<UploadedCSVFiles> query = session.createQuery(sSql);
			query.setParameter("msgFunctionOid", csvMsgFunction.getMsgFunctionOid());
			query.setParameter("fileName", csvFileName);
			query.setParameter("sdrMbrIdOid", mbrIdOid);
			query.setParameter("processDate", new MKKDateTime(true).toDateString());

			List<UploadedCSVFiles> lstCSVFileNames = query.list();
			if (!lstCSVFileNames.isEmpty()) {
				err = new FileNameValidation();
			}
			else {
				// Add uploaded csv file to database
				UploadedCSVFiles upCSVs = new UploadedCSVFiles();
				upCSVs.setFileName(csvFileName);
				upCSVs.setMsgFunctionOid(csvMsgFunction.getMsgFunctionOid());
				upCSVs.setProcessDate(new MKKDateTime(true).toDateString());
				upCSVs.setProcessTime(new MKKDateTime(false).toTimeString());
				upCSVs.setSdrMbrIdOid(mbrIdOid);
				session.save(upCSVs);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return err;
	}

	/**
	 * Get csv's rules and common validators. csvName bu servis icinde csv parserdan gecirilerek 2 boyutlu hale getirilecektir.
	 * 
	 * @param csvName
	 * @param csvContent
	 * 
	 * @return
	 * 
	 */
	public CSVResults validate(String csvContent, String csvFileName, String mbrIdOid, String msgIdOid) throws KSPException {
		CSVResults validationResults = new CSVResults();
		try {

			String [] csvArgs = { csvContent };
			CsvError fileEmptyValidation = new FileEmptyValidation(csvArgs);
			if (fileEmptyValidation.hasError()) {
				validationResults.addErrorResult(fileEmptyValidation);
				if (breakOnErrorCommon) {
					return validationResults;
				}
			}

			if (TRUE.equals(csvTemplate.getSameFileNameFlag())) {
				CsvError fileNameValidation = validateCsvFileName(csvFileName, mbrIdOid);
				if (null != fileNameValidation) {
					// break on fileNameError without looking break on common
					// error
					breakOnErrorCommon = true;
					validationResults.addErrorResult(fileNameValidation);
					return validationResults;
				}
			}

			CsvError legalCharErr = legalCharValidation(csvContent);
			if (null != legalCharErr) {
				validationResults.addErrorResult(legalCharErr);
				if (breakOnErrorCommon) {
					return validationResults;
				}
			}

			csvRowCount = CsvUtil.getCsvRowCount(csvContent);

			// MaxRowCountValidation -- X006
			if (TRUE.equals(csvTemplate.getMaxRowNumberFlag())) {
				int maxRowNumberParam = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("CSV_DEFAULT_MAX_ROW_NUMBER").getKeyValue());
				if (null != csvTemplate.getMaxRowNumberParam()) {
					maxRowNumberParam = csvTemplate.getMaxRowNumberParam().intValue();
				}

				String [] args = { maxRowNumberParam + "", csvRowCount + "" };
				CsvError err = new MaxRowCountValidation(args);
				if (err.hasError()) {
					validationResults.addErrorResult(err);
					if (breakOnErrorCommon) {
						return validationResults;
					}
				}
			}

			CsvError seqNoValidation = null;
			if (TRUE.equals(csvTemplate.getSeqNoNumberFlag())) {
				seqNoValidation = new SeqNoValidation();
			}

			CsvError sameSeqNoValidation = null;
			if (TRUE.equals(csvTemplate.getSameSecNoFlag())) {
				sameSeqNoValidation = new SameSeqNoValidation();
			}

			csv = CsvReader.parse(csvContent);

			if (TRUE.equals(csvTemplate.getDailyLimitFlag())) {
				CsvError dailyLimitValidation = new DailyLimitValidation();
				String [] args = { mbrIdOid + "", csvTemplate.getCsvMsgFunction().getObjid() + "", csvTemplate.getCsvMsgFunction().getTitle() + "",
						String.valueOf(csvRowCount) + "" };
				dailyLimitValidation.validate(args);
				if (dailyLimitValidation.hasError()) {
					validationResults.addErrorResult(dailyLimitValidation);
					if (breakOnErrorCommon)
						return validationResults;
				}
			}

			boolean hasError = false; // İlgili satırın hatalı olup olmadığını
										// tutar. Hatasız kaydın belirlenmesi
										// için tutulur
			String errorCode = ""; // hatalı kaydın hata kodunu tutar
			CsvRows successRows = new CsvRows();
			CsvRows headerRows = new CsvRows();
			CsvRows errorRows = new CsvRows();
			int i = -1;
		
			CsvError paramCntValidation = new ParamCountValidation();
			CsvError regExpErr = new RegExpValidation();
			while (csv.readRecord()) {
				i++;
				String csvRow = csv.getRawRecord();

				// ----------------------------------------------------------------------------
				// CSV'nin ilk satırı için kontrol yapılıp yapılmayacağını
				// belirtir
				// ----------------------------------------------------------------------------
				if (i == 0 && FALSE.equals(csvTemplate.getValidateFirstRowFlag())) {
					headerRows.addCsvRow(csvRow);
					continue;
				}

				// csv param count -- X002
				if (TRUE.equals(csvTemplate.getParamCountFlag())) {		
					String[] args = { csv.getValues().length + "", csvTemplate.getParamCountParam().intValue() + "" };
					paramCntValidation.resetHasError();
					paramCntValidation.validate(args);
					if (paramCntValidation.hasError()) {
						hasError = true;
						errorCode = paramCntValidation.getErrorCode();
						paramCntValidation.setRow(csvRow);
						validationResults.addErrorResult(paramCntValidation);
						if (breakOnErrorCommon)
							return validationResults;
					}
				}

				// M082
				if (TRUE.equals(csvTemplate.getSeqNoNumberFlag())) {
					int seqNoLengthParam = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("CSV_DEFAULT_SEQ_NO_LENGTH").getKeyValue());
					if (null != csvTemplate.getSeqNoNumberParam()) {
						seqNoLengthParam = csvTemplate.getSeqNoNumberParam().intValue();
					}
					String [] args = { csv.get(0) + "", seqNoLengthParam + "" };
					seqNoValidation.validate(args);
					if (seqNoValidation.hasError()) {
						hasError = true;
						errorCode = seqNoValidation.getErrorCode();
						seqNoValidation.setRow(csvRow);
						validationResults.addErrorResult(seqNoValidation);
						if (breakOnErrorCommon)
							return validationResults;
					}
				}

				// M068
				if (TRUE.equals(csvTemplate.getSameSecNoFlag())) {
					String [] args = { csv.get(0) + "" };
					sameSeqNoValidation.validate(args);
					if (sameSeqNoValidation.hasError()) {
						hasError = true;
						errorCode = sameSeqNoValidation.getErrorCode();
						sameSeqNoValidation.setRow(csvRow);
						validationResults.addErrorResult(sameSeqNoValidation);
						if (breakOnErrorCommon)
							return validationResults;
					}
				}

				// RegularExpression kontrolünde sadece ilk bulunan hata kodunun
				// loglanması için tutuluyor
				boolean firstRegExError = true;
				for (int j = 0; j < csvParams.size(); j++) {
					CsvTemplateParam csvParam = csvParams.get(j);
					if (null == csvParam.getClassName()) {
						// param, regExp,
						
						String [] args = { csv.get(csvParam.getParamNo().intValue() - 1), csvParam.getRegexp() };
						regExpErr.resetHasError();
						regExpErr.validate(args);
						if (regExpErr.hasError()) {
							hasError = true;
							if (firstRegExError) {
								errorCode = csvParam.getErrorCode().getErrorCode();
								firstRegExError = false;
							}
							regExpErr.setRow(csvRow);
							regExpErr.setErrorCode(csvParam.getErrorCode().getErrorCode());
							regExpErr.setErrorDesc(csvParam.getErrorCode().getErrorDesc());
							validationResults.addErrorResult(regExpErr);
							if (TRUE.equals(csvParam.getBreakOnError())) {
								breakOnErrorRegExp = true;
								return validationResults;
							}
						}
					}
					else {

						Class<?> clazz = Class.forName(csvParam.getClassName());
						CsvError classInstance = (CsvError) clazz.newInstance();
						// paramNo, regExp, paramDesc, paramType, errorCode
						String [] args = { csv.get(csvParam.getParamNo().intValue() - 1), csvParam.getRegexp(), csvParam.getParamDesc(),
								csvParam.getType(), csvParam.getErrorCode().getErrorCode() };
						classInstance.validate(args);
						if (classInstance.hasError()) {
							hasError = true;
							if (firstRegExError) {
								errorCode = csvParam.getErrorCode().getErrorCode();
								firstRegExError = false;
							}
							classInstance.setRow(csvRow);
							classInstance.setErrorCode(csvParam.getErrorCode().getErrorCode());
							classInstance.setErrorDesc(csvParam.getErrorCode().getErrorDesc());
							validationResults.addErrorResult(classInstance);
							if (TRUE.equals(csvParam.getBreakOnError())) {
								breakOnErrorRegExp = true;
								return validationResults;
							}
						}
					}
				}

				if (!hasError) {
					// İlgili csv satırında hata yoksa success result ekle
					String csvRowToSend = csvRow;
					if (i != csvRowCount - 1)
						csvRowToSend += KSPConstants.CSV_LINE_SEPARATOR;

					successRows.addCsvRow(csvRowToSend);

				}
				else {
					// İlgili csv satırında hata varsa log kaydı yarat
					String csvRowToSend = csvRow + KSPConstants.CSV_DELIMITER + errorCode;

					if (i != csvRowCount - 1)
						csvRowToSend += KSPConstants.CSV_LINE_SEPARATOR;

					errorRows.addCsvRow(csvRowToSend);
					String msgSeqNo = csv.get(0);
					String csvRowToLog = csvRow;

					if (i != csvRowCount - 1)
						csvRowToLog += KSPConstants.CSV_LINE_SEPARATOR;

					if (!StringUtils.isNumeric(msgSeqNo))
						msgSeqNo = "0";

					// ---------------------------------------------------------------------------------------------
					// CSV şablon ve parametre ekranında ortak tarafta log atma
					// seçeneği seçilmemiş ise log atılır
					// ---------------------------------------------------------------------------------------------
					if (TRUE.equals(csvTemplate.getDoCommonLoggingFlag())) {
						CsvUtil.createCSVLog(msgIdOid, msgSeqNo, csvRowToLog, errorCode);
					}
				}

				hasError = false;
				errorCode = "";
			}

			// ----------------------------------------------------------------------------
			// Hatasız, hatalı ve header satırları CsvResults nesnesine
			// kaydettirilir
			// ----------------------------------------------------------------------------
			validationResults.setHeaderRows(headerRows);
			validationResults.setSuccessRows(successRows);
			validationResults.setErrorRows(errorRows);

			// ------------------------------------------------------------
			// CSV içindeki emir sayısı MESSAGES tablosuna kaydedilir
			// ------------------------------------------------------------
			CsvUtil.callAccessControlUpdateMessageOrderCount(msgIdOid, String.valueOf(csvRowCount));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return validationResults;
	}

	private CsvError legalCharValidation(String csvContent) throws KSPException {
		if (TRUE.equals(csvTemplate.getLegalCharacterFlag()) && StringUtils.isNotEmpty(csvTemplate.getLegalCharacterParam())) {

			CsvError regExpErr = new RegExpValidation();

			String [] args = { csvContent, csvTemplate.getLegalCharacterParam() };
			regExpErr.validate(args);

			if (regExpErr.hasError()) {
				return new LegalCharValidation();
			}
		}
		return null;
	}

	public boolean breakOnCommonError() {
		return breakOnErrorCommon;
	}

	public boolean breakOnRegExpError() {
		return breakOnErrorRegExp;
	}

	public int getCsvRowCount() {
		return csvRowCount;
	}
}
