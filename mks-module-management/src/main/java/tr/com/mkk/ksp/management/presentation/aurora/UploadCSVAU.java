package tr.com.mkk.ksp.management.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author okayan
 *
 */
public class UploadCSVAU extends AuroraScreenUI implements KSPConstants, ErrorConstants {
	
	public static String FOR_MKK = "M";
	public static String FOR_ALL = "A";
	/**
	 * SERVICE : MKK_COMMON_UPLOAD_CSV
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("rawtypes")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_UPLOAD_CSV)
	public static CSBag uploadCSV(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		String message = "CSV sisteme okutulurken hata oluştu.Mesaj No : ";
		try {
			String csvmsgIdOid = inBag.get("MSG_FUNCTION_OID").toString();
			CsvMsgFunction csvMsgFunction = getCsvMsgFunctionByOid(csvmsgIdOid);

			String status = "";
			if (csvMsgFunction != null) {
				status = csvMsgFunction.getStatus();
			}
			else {
				throw new KSPException(ErrorConstants.CSV10_errorCode, "Mesaj Fonksiyonu tanımlı değil.");
			}

			if (StringUtils.equals(status, KSPConstants.PASSIVE)) {
				throw new KSPException(ErrorConstants.CSV8_errorCode, "Seçmiş olduğunuz mesaj işlevi geçiçi bir süre kullanım dışıdır.");
			}

			SP spMsgFunction = CsvUtil.callAccessControlGetDefinedMsgFuncByOid(csvMsgFunction.getMsgFunctionOid());

			SP spIn = createMessage(inBag, spMsgFunction.getAsString("MSG_TYPE"), spMsgFunction.getAsString("MSG_FUNC_CODE"));

			String fileName = inBag.get("FILE_NAME").toString();
			MkkLogger.log(MkkLevel.INFO, "Dosya : " + fileName + " Mesaj Objid : " + spIn.getAsString("MESSAGE_OID")
			        + " yuklenmistir! Gelen istek boyutu : " + String.valueOf(inBag.expose()).getBytes(KSPConstants.ENCODING_ISO_8859_9).length);

			SP spAuth = askForPrivilage(inBag, spMsgFunction.getAsString("MSG_TYPE"), spMsgFunction.getAsString("MSG_FUNC_CODE"), false);

			if (!spAuth.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullancının bu mesaj işlevine yetkisi olmalıdır.");
			}

			String csvContent = "";
			String maxFileSizeParam = CacheUtil.getGeneralParamByKeyCode("CSV_MAX_INBAG_SIZE_MB", "2").getKeyValue();

			if (inBag.get("ZIP_FILE").toString().equals("true")) {
				String tempFileDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
				File temp = File.createTempFile("temporaryFile", ".zip", new File(tempFileDir));
				temp.deleteOnExit();

				try (ZipFile zf = new ZipFile(temp); OutputStream out = new FileOutputStream(temp)) {
					byte[] buf = Base64Util.getBase64Decoder(inBag.get("CSV_TEXT").toString());
					out.write(buf);
					out.flush();

					long zipCsvFileSize = 0;
					maxFileSizeParam = CacheUtil.getGeneralParamByKeyCode("CSV_MAX_FILE_SIZE_MB", "10").getKeyValue();
					int maxFileSize = getMaxFileSizeCalculation(maxFileSizeParam);

					StringBuilder sbErrorMessage = new StringBuilder();
					String lineSeparator = System.getProperty("line.separator");
					StringBuilder strCSV = new StringBuilder();

					for (Enumeration entries = zf.entries(); entries.hasMoreElements();) {
						ZipEntry entry = (ZipEntry) entries.nextElement();
						zipCsvFileSize = zipCsvFileSize + entry.getSize();
						if (entry.getSize() > maxFileSize) {
							sbErrorMessage.append(message).append(spIn.getAsString(PARAM_KEY_MESSAGE_ID))
							        .append("\n")
							        .append("Zip içerisindeki dosya boyutu MKS limitlerini aşmaktadır, dosya boyutunu küçültüp tekrar deneyiniz.");
							outBag.put(PARAM_KEY_ERROR, sbErrorMessage.toString());
							return outBag;
						}

						InputStream ins = zf.getInputStream(entry);
						for (String str : IOUtils.readLines(ins, KSPConstants.ENCODING_ISO_8859_9)) {
							strCSV.append(str + lineSeparator);
						}

					}

					if (zipCsvFileSize > maxFileSize) {
						outBag.put(PARAM_KEY_ERROR, message + spIn.getAsString(PARAM_KEY_MESSAGE_ID) + "\n" +
						        "Zip içerisindeki dosyaların toplam boyutu MKS limitlerini aşmaktadır, dosya boyutunu küçültüp tekrar deneyiniz.");
						return outBag;
					}

					csvContent = strCSV.toString();
				}

			}
			else {
				csvContent = new String(Base64Util.getBase64Decoder(inBag.get("CSV_TEXT").toString()), KSPConstants.ENCODING_ISO_8859_9);
			}

			if (csvContent.getBytes(KSPConstants.ENCODING_ISO_8859_9).length > getMaxFileSizeCalculation(maxFileSizeParam)) {
				outBag.put(PARAM_KEY_ERROR, message + spIn.getAsString(PARAM_KEY_MESSAGE_ID) + "\n" +
				        "Dosya boyutu MKS limitlerini aşmaktadır, dosya boyutunu küçültüp tekrar deneyiniz.");
				return outBag;

			}

			inBag.remove("CSV_TEXT");
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			if (inBag.existsBagKey("CORE_RC")) {
				spIn.remove("CORE_RC");
				spIn.remove("CORE_SIGN");
			}

			spIn.put("FILE_NAME", fileName);
			spIn.put("CSV_CONTENT", csvContent);
			spIn.put("MSG_FUNCTION_OID", csvMsgFunction.getMsgFunctionOid());
			spIn.setServiceName(MksServiceEnum.MKS_CSV_EXECUTER);

			outBag.put(PARAM_KEY_ERROR, ServiceExecuter.execute(spIn).getAsString("RESULT"));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_GET_CSV_MSG_FUNCTIONS_AS_COMBO
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_CSV_MSG_FUNCTIONS_AS_COMBO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_CSV_MSG_FUNCTIONS_AS_COMBO)
	public static CSBag getCsvMsgFunctions(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("select distinct csvMsgFunc.objid, csvMsgFunc.title  from CsvMsgFunction csvMsgFunc, MbrUserAuth mbrAuth, Member mbr  ");
			sqlQuery.append(" where mbrAuth.msgFunction.objid=csvMsgFunc.msgFunctionOid");
			sqlQuery.append("   and mbrAuth.memberIdOid = mbr.objid");
			sqlQuery.append("   and mbrAuth.mbrUser.mbrUsercode =:mbrUserCode ");
			sqlQuery.append("   and mbr.mbrId =:mbrID ");

			Query<Object[]> query = session.createQuery(sqlQuery.toString());
			query.setParameter("mbrUserCode", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			query.setParameter("mbrID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			List<Object[]> list = query.list();

			int index = 0;

			for (Object[] resultObj : list) {
				outBag.put("CSV_MSG_FUNCTIONS", index, 0, String.valueOf(resultObj[0]));
				outBag.put("CSV_MSG_FUNCTIONS", index, 1, String.valueOf(resultObj[1]));
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * SERVICE : RPT_MKK_COMMON_UPLOAD_CSV
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException Ortak CSV den okutulan TH104 Pdf olusturma islemini REPORT_QUEUE ya atmak icin yazildi
	 */
	@AuroraService(serviceName = AuroraServiceEnum.RPT_MKK_COMMON_UPLOAD_CSV, messagePurpose = AuroraPurposeEnum.PURPOSE_RPT_MKK_COMMON_UPLOAD_CSV)
	public static CSBag uploadRptCsv(CSBag inBag) throws CSException {
		return uploadCSV(inBag);
	}

	public static CsvMsgFunction getCsvMsgFunctionByOid(String oid) throws KSPException {
		try {
			return HibernateUtil.getSession().get(CsvMsgFunction.class, oid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static int getMaxFileSizeCalculation(String maxFileSize) {
		return Integer.parseInt(maxFileSize) * 1024 * 1024;
	}
	
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.CHECK_CSV_FOR_MKS4_AND_GET_URL)
	public static CSBag checkCsvForMKS4AndGetUrl(CSBag inBag) throws CSException, KSPException{
		Session session;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			String mbrId = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			
			String sql = "select cmf.OPEN_MKS4 from CSV_MSG_FUNCTIONS cmf where cmf.OBJID =:csvMsgFunctionOid";
			Query<String> query = session.createSQLQuery(sql);
			String msgFunctionOid = inBag.get("CSV_MSG_FUNCTION_OID").toString();
			query.setParameter("csvMsgFunctionOid", msgFunctionOid);
			List<String> resultList = query.list();
			if(resultList.size() > 0 && resultList.get(0) != null) {
				if(StringUtils.equals(resultList.get(0).toString(), FOR_ALL) ||
					StringUtils.equals(resultList.get(0).toString(), FOR_MKK) && StringUtils.equals(mbrId, MKK_CODE)) {
					outBag.put("OPEN_ON_MKS4", "1");
					outBag.put("CSV_MKS4_URL", "CSV?msgFunction=" + msgFunctionOid);
				}
				else {
					outBag.put("OPEN_ON_MKS4", "0");
				}
			}
			else {
				outBag.put("OPEN_ON_MKS4", "0");
			}
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outBag;
		
	}
	

}
