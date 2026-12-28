package tr.com.mkk.ksp.ecommodity;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US146 {

	private static final String FILE_NAME_POSTFIX = "_ELUS_DONUSUM.csv";
	private static final String DEFAULT_PARAM_MIC_CODE = KSPConstants.MICS_ELUS;
	private static final String DEFAULT_PARAM_OLD_ADD_DEF_CODE = "A";
	private static final String DEFAULT_PARAM_NEW_ADD_DEF_CODE = "KZ";
	private static final String DEFAULT_PARAM_SUB_ACC_CODE = KSPConstants.SERBEST;
	private static final String DEFAULT_PARAM_OLD_NEW_INST_CODES = KSPConstants.ELUS_KIYMET_BAKIYESININ_CIKIS_TALIMATI + "-" + KSPConstants.ELUS_KIYMET_BAKIYESININ_GIRIS_TALIMATI;

	@MksService(serviceName = MksServiceEnum.US146_ELUS_PROCESS_TRANSFORM_FILE)
	public SP processTransformFile(SP spIn) throws KSPException {
		int orderSum = 0;
		try {
			String fileDate = spIn.existsAndNotBlank("FILE_DATE") ? spIn.getAsString("FILE_DATE") : new MKKDateTime(true).toDateString();
			String fileName = fileDate + FILE_NAME_POSTFIX;

			BufferedReader bufferedReader = null;
			try {
				File file = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_ELUS_UIB_TAHSISLI_SATIS_DON, fileName, null);
				bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), KSPConstants.ENCODING_UTF8));

				String messageOID = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
				String msgFunctionOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
				
				SP optionalSP = new SP();
				optionalSP.putAll(spIn, new String[] {
				        KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
				        KSPConstants.MESSAGE_PARAM_MESSAGE_OID,
				        KSPConstants.MESSAGE_PARAM_SENDER_USER,
				        KSPConstants.MESSAGE_PARAM_TYPE,
				        KSPConstants.MESSAGE_PARAM_PURPOSE,
				        KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE });
				
				// Default parameters
				optionalSP.put("MIC_CODE", DEFAULT_PARAM_MIC_CODE);
				optionalSP.put("OLD_ADD_DEF_CODE", DEFAULT_PARAM_OLD_ADD_DEF_CODE);
				optionalSP.put("NEW_ADD_DEF_CODE", DEFAULT_PARAM_NEW_ADD_DEF_CODE);
				optionalSP.put("SUB_ACC_CODE", DEFAULT_PARAM_SUB_ACC_CODE);
				optionalSP.put("OLD_NEW_INST_CODES", DEFAULT_PARAM_OLD_NEW_INST_CODES);

				String data[];
				String rowStr, orderID, isinCode, us97KeyCode;
				Map<String, List<SP>> groupSPMap = new HashMap<String, List<SP>>();
				Map<String, String> us97ControlMap = new HashMap<String, String>();

				while ((rowStr = bufferedReader.readLine()) != null) {
					if (StringUtils.isBlank(rowStr.trim()))
						continue;

					data = rowStr.split(","); // Emir Sıra No, ISIN, Üye , Hesap, Adet

					orderID = data[0];
					isinCode = data[1];
					
					SP serviceSP = new SP();
					serviceSP.put("ORDER_ID", orderID);
					serviceSP.put("ISIN_CODE", isinCode);
					serviceSP.put("MBR_ID", data[2]);
					serviceSP.put("MBR_ACC_NO", data[3]);
					serviceSP.put("AMOUNT", data[4]);
					serviceSP.put("CSV_ROW", rowStr);

					// Aynı kayıt olmaması için kontrol yapılıyor.
					us97KeyCode = generateKey(isinCode, data[2], data[3], data[4]);
					if (us97ControlMap.containsKey(us97KeyCode)) {
						MessageDetailUtil.createMessageDetail(messageOID, orderID, rowStr, ErrorConstants.US97_errorCode, false);
						continue;
					}

					us97ControlMap.put(us97KeyCode, "1");

					// MS080 hatası alınmaması için kıymet bazında gruplama yapılıyor.
					if (!groupSPMap.containsKey(isinCode))
						groupSPMap.put(isinCode, new ArrayList<SP>());

					groupSPMap.get(isinCode).add(serviceSP);
				}

				int packageSize = Integer.parseInt(CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_TM50_ISIN_PACKAGE_SIZE, "500"));
				for (List<SP> serviceSPList : groupSPMap.values()) {
					orderSum += serviceSPList.size();
					PackageUtil.doPackaging(serviceSPList, packageSize, optionalSP, msgFunctionOid,
					        JMSConstants.WEBLOGIC_JMS_SECURITIES_QUEUE, MksServiceEnum.SECURITIES_TM50CSV_PROCESS_PACKAGE, false);
				}
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
			finally {
				if (bufferedReader != null) {
					try {
						bufferedReader.close();
					}
					catch (IOException e1) {
						MkkLogger.log(MkkLevel.WARN, fileName + " isimli dosya kapatılırken hata alındı !", e1);
					}
				}
				spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static String generateKey(String isin, String mbrID, String accNo, String amount) {
		return isin + "#" + mbrID + "#" + accNo + "#" + amount;
	}
}