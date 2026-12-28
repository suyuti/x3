package tr.com.mkk.ksp.instruction.presentation.aurora;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class OR38AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_OR38_PROCESS_SERVICE)
	public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = null;
		DataInputStream dis = null;
		String ftpParamValue = "";

		try {
			if (StringUtils.isNotBlank(inBag.get("FTP_PARAM").toString())) {
				ftpParamValue = inBag.get("FTP_PARAM").toString();
			}
			else {
				ExceptionHandler.throwCSException("FTP Parametre bilgisi zorunludur");
			}

			outBag = new CSBag();

			if (inBag.get("PROCESS_TYPE").toString().equals("LIST")) {
				String filter = inBag.get("FILE_FILTER").toString();
				String path = "";

				if (filter.equals(".")) {
					path = "";
				}
				else if (filter.equals("..")) {
					String[] tempPath = inBag.get("FILE_PATH").toString().split("/");
					if (tempPath.length > 1) {
						path = StringUtils.stripEnd(inBag.get("FILE_PATH").toString(), "/" + tempPath[tempPath.length - 1]);
					}
					else {
						path = inBag.get("FILE_PATH").toString();
					}
				}
				else {
					path = inBag.get("FILE_PATH").toString() + "/" + inBag.get("FILE_FILTER").toString();
					if (path.equals("/")) {
						path = "";
					}
				}

				path = StringUtils.removeStart(path, "/");

				Map<String, MKKDateTime> files = FtpUtil.getFileNameAndCreationDateFromFtp(FtpParams.valueOf(ftpParamValue), path);
				if (files != null) {
					int index = 0;
					MKKDateTime queryFileDate = null;
					if (inBag.existsBagKey("FILE_DATE") && !inBag.get("FILE_DATE").toString().isEmpty()) {
						queryFileDate = new MKKDateTime(inBag.get("FILE_DATE").toString());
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
							outBag.put("TABLE", index, "PATH", path);
							outBag.put("TABLE", index, "DIZIN", entry.getKey());
							index++;
						}
					}
				}
			}
			else if (inBag.get("PROCESS_TYPE").toString().equals("DOWNLOAD")) {

				SP resultSP = createMessage(inBag, KSPConstants.ORTAK_ISLEMLER, InstructionConstants.PURPOSE_TAKAS_OR38_FILE_DOWN, "");

				String path = inBag.get("FILE_DOWNLOAD_PATH").toString();
				path = StringUtils.removeEnd(path, "/");
				path += "/";

				dis = new DataInputStream(new FileInputStream(FtpUtil.getUniqueFileFromFTP(FtpParams.valueOf(ftpParamValue), inBag.get("FILE_DOWNLOAD_FILTER").toString(), null, false)));

				byte[] b = new byte[dis.available()];
				int i = 0;
				try {
					while (dis.available() != 0) {
						b[i] = dis.readByte();
						i++;
					}
				}
				catch (IOException e) {
					MkkLogger.log(MkkLevel.WARN, e);
					throw e;
				}

				outBag.put("CONTENT", Base64Util.getBase64Encoder(b));
				outBag.put("FILE_NAME", "\\" + inBag.get("FILE_DOWNLOAD_FILTER").toString());

				createScreenMessage(outBag, "Seçilen dosya indirilmiştir. " + "Message id: " + resultSP.getAsString("MESSAGE_ID"));

			}
			else {
				ExceptionHandler.throwCSException("Çalıştırılmak istenen süreç hatalı!");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			if (dis != null)
				try {
					dis.close();
				}
				catch (IOException e) {
					MkkLogger.log(MkkLevel.WARN, "OR38AU >> process >> Method failed but ignored: " + e.getMessage());
				}
		}
		return outBag;
	}

}
