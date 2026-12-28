/*
 * Created on 04.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

/**
 * YT26 Şifre Bastırma Ekranı
 * 
 * @author bsavurur, cparlak
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class YT44AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT44_SAVE_MESSAGE)
 public static CSBag saveMessage(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		// mesajın ms10 a gönderilmesi
		try {
			// mesaj oluşturulur
			SP spMes = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PRINT_INV_PASSWORD);
			spMes.put("DATE_START", inBag.get("DATE_START").toString());
			spMes.put("DATE_END", inBag.get("DATE_END").toString());
			spMes.put("IL", inBag.get("IL").toString());
			spMes.put("ILCE", inBag.get("ILCE").toString());
			spMes.put("CSV", new String(Base64Util.getBase64Decoder(inBag.get("CSV_TEXT").toString()), KSPConstants.ENCODING_UTF8));
			spMes.put("ISLEM_TIPI", inBag.get("ISLEM_TIPI").toString());
			spMes.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, 1);

			// bildirim yapılır
			makeNotification(spMes, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE, "0", true);

			// şifre basılır
			spMes.setServiceName(MksServiceEnum.ACCESS_CONTROL_PRINT_INV_REG_PASSWORD);
			spMes.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());

			SP spResult = ServiceExecuter.execute(spMes);

			String messageId = spMes.getAsString("MESSAGE_ID");
			String message = "";
			StringBuilder errormessage = new StringBuilder();

			if (inBag.get("ISLEM_TIPI").toString().equals("CSV")) {
				int size = spResult.getSize("LIST");
				if (size == 0)
					message = "CSV Dosyası başarı ile sisteme kaydedilmiştir. Mesaja ait sonuçları mesaj numarası kullanarak LOG RAPORU'ndan takip edebilirsiniz. Mesaj No : "
							+ messageId;
				else
					message = "CSV sisteme okutulurken hata oluştu.Mesaj No : " + messageId;
				for (int j = 0; j < size; j++) {
					// Eğer hata almışsa;
					if (spResult.existsKey("LIST", j, "ERROR_CODE")
							&& !spResult.getAsString("LIST", j, "ERROR_CODE").equals(ErrorConstants._0000_errorCode)) {
						errormessage.append(spResult.getAsString("LIST", j, "ERROR_CSV_LINE") + "...");
						errormessage.append(spResult.getAsString("LIST", j, "ERROR_CODE") + ",");
						errormessage.append(spResult.getAsString("LIST", j, "ERROR_DETAILS") + " \n");
					}
				}
			}
			else
				message = "İşleminiz başarı ile sisteme kaydedilmiştir. Mesaj No : " + messageId;

			outBag.put("ERROR", message);
			outBag.put("ERROR_ORDER", errormessage.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}