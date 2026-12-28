package tr.com.mkk.ksp.mevitas.presentation.aurora;

import java.io.File;
import java.io.FileOutputStream;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MV10AU extends AuroraScreenUI {

	// MKK_MEVITAS_MV10_REPORT_APPLICATION_ENTRY
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV10_REPORT_APPLICATION_ENTRY)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP message = createMessage(inBag, KSPConstants.MEVITAS, MevitasConstants.MV10_PURPOSE);

			if (inBag.get("TALEP_TIPI").toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen talep tipi seçiniz.");

			if (inBag.get("TALEP_TIPI").toString().equals("PERIODIC") && inBag.get("RAPOR_ADI").toString().equals(""))
				ExceptionHandler.throwCSException("Periyodik Rapor Talepleri için Rapor Adı sahasının girilmesi zorunludur.");

			if (inBag.get("TALEP_TIPI").toString().equals("NORMAL") && inBag.get("TALEP_KONUSU").toString().equals(""))
				ExceptionHandler.throwCSException("Normal Talepler için Talep Konusu sahasının girilmesi zorunludur.");

			SP temp = new SP();
			temp.putAll(message);
			temp.setServiceName(MksServiceEnum.SERVICE_NEW_REPORT_APPLICATON_ENTRY);
			temp.put("UYE_KODU", inBag.get("UYE_KODU").toString());
			temp.put("KULLANICI_KODU", inBag.get("KULLANICI_KODU").toString());
			temp.put("TALEP_KONUSU", inBag.get("TALEP_KONUSU").toString());
			temp.put("TALEP_ICERIK", inBag.get("TALEP_ICERIK").toString());
			temp.put("TALEP_DIZIN", inBag.get("TALEP_DIZIN").toString());
			temp.put("TALEP_ONCELIK", inBag.get("TALEP_ONCELIK").toString());
			temp.put("RAPOR_ADI", inBag.get("RAPOR_ADI").toString());
			temp.put("RAPOR_KODU", inBag.get("RAPOR_KODU").toString());
			temp.put("RAPOR_DIZIN", inBag.get("RAPOR_DIZIN").toString());
			temp.put("RAPOR_PERIYOT", inBag.get("RAPOR_PERIYOT").toString());
			temp.put("TALEP_TIPI", inBag.get("TALEP_TIPI").toString());
			temp.put("FILE_PATH", inBag.get("FILE_PATH").toString());
			temp.put("FILE_CONTENT", inBag.get("FILE_CONTENT").toString());

			if (temp.existsAndNotBlank("FILE_CONTENT")) {
				String tmpDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");

				String fileName = temp.getAsString("FILE_PATH");
				fileName = fileName.substring(fileName.lastIndexOf('\\') + 1);
				// Replace turkish characters to english characters
				fileName = MevitasUtil.characterReplace(fileName);
				File file = new File(tmpDir + fileName);

				try (FileOutputStream fos = new FileOutputStream(file)) {

					byte[] buf = Base64Util.getBase64Decoder(temp.getAsString("FILE_CONTENT"));
					temp.put("FILE_CONTENT_EXIST", "true");
					temp.put("FILE_CONTENT", "");
					fos.write(buf);

					String contentType = new FileUtil.FileType().probeContentType(file.toPath());

					if (contentType == null || (!contentType.equals("application/x-zip-compressed") && !contentType.equals("application/zip")))
						ExceptionHandler.throwCSException("Sadece zip tipindeki dosyaları ekleyebilirsiniz.");

					String maxFileSize = CacheUtil.getGeneralParamByKeyCode("MV10_MAX_FILE_SIZE_MB", MevitasConstants.MAX_FILE_SIZE_MB).getKeyValue();
					if (file.length() > (Integer.parseInt(maxFileSize) * 1024L * 1024)) {
						if (file.delete())
							MkkLogger.log(MkkLevel.DEBUG, null);

						ExceptionHandler.throwCSException("Eklemek istediğiniz dosya boyutu en çok " + maxFileSize + " MB olabilir.");
					}
				}

			}

			temp = ServiceExecuter.execute(temp);
			outBag.put("FILE_CONTENT", "");
			createScreenMessage(outBag, "Mesajınız başarılı olarak işlenmiştir." + temp.getAsString("TALEP_ID") + "numaralı talebiniz MV11 giriş listesinde onay işlemini beklemektedir." +
					"Mesaj No: " + message.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
