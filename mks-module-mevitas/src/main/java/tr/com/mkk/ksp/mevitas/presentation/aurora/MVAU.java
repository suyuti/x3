package tr.com.mkk.ksp.mevitas.presentation.aurora;

import java.io.File;
import java.io.FileInputStream;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MVAU extends AuroraScreenUI {

	// MKK_MEVITAS_DOWNLOAD_FILE
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_DOWNLOAD_FILE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_DOWNLOAD_FILE)
	public static CSBag downloadFile(CSBag inBag) throws CSException, KSPException {
		String fileName = inBag.get("FILE_NAME").toString();
		if (StringUtils.isEmpty(fileName))
			ExceptionHandler.throwCSException("Dosya ismi boş olmamalidir!");

		CSBag outBag = new CSBag();
		File mevitasFile = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_MEVITAS, fileName, null, false);
		try (FileInputStream fileInput = new FileInputStream(mevitasFile)) {
			byte[] b = new byte[(int) mevitasFile.length()];
			fileInput.read(b);
			String content = Base64Util.getBase64Encoder(b);
			MevitasUtil.fileExtensionControl(fileName, false, content);

			outBag.put("CONTENT", content);
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			try {
				FileUtil.deleteFile(mevitasFile);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
		}

		return outBag;
	}

	// MKK_MEVITAS_GET_MEMBER_USER_TYPE
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_GET_MEMBER_USER_TYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_GET_MEMBER_USER_TYPE)
 public static CSBag getMemberUserType(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String user = inBag.get("USER_CODE").toString();

			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			temp.put("USER_CODE", user);
			temp = ServiceExecuter.execute(temp);
			if (temp.existsKey("USER_TYPE"))
				outBag.put("USER_TYPE", temp.getAsString("USER_TYPE"));
			else
				outBag.put("USER_TYPE", "");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
