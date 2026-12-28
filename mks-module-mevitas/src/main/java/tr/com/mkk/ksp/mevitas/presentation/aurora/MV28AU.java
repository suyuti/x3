package tr.com.mkk.ksp.mevitas.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;

public class MV28AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV28_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			if (inBag.get("RAPOR_KONUSU").toString().equals("") || inBag.get("UYE_KODU").toString().equals("") || inBag.get("DIZIN").toString().equals(""))
				ExceptionHandler.throwCSException("Rapor Konusu,Uye Kodu,Dizin alanları zorunlu alandır,boş bırakılamaz.");

			SP message = createMessage(inBag, KSPConstants.MEVITAS, MevitasConstants.MV28_PURPOSE);

			String variables = null;
			SP temp = new SP();
			temp.putAll(message);
			temp.setServiceName(MksServiceEnum.SERVICE_NEW_UNSOLICITED_REPORT_APPLICATON_ENTRY);
			String requestId = HibernateUtil.sequenceGenerator("SEQ_MEVITAS_REQUEST");
			temp.put("RAPOR_ILETIM_NO", requestId);
			temp.put("RAPOR_KONUSU", inBag.get("RAPOR_KONUSU").toString());
			temp.put("UYE_KODU", inBag.get("UYE_KODU").toString());
			temp.put("DIZIN", inBag.get("DIZIN").toString());
			temp.put("KULLANICI_KODU", inBag.get("KULLANICI_KODU").toString());

			int index = 0;
			variables = inBag.get("DSY_LIST").toString();
			String subString = "", subString2 = "", subString3 = "";
			if (StringUtils.isNotBlank(variables)) {
				subString = variables.substring(variables.lastIndexOf("\\"), variables.length());
				temp.put("DSY_LIST", index, "DSY", inBag.get("DSY_LIST").toString());
				temp.put("ICK_LIST", index, "ICK", inBag.get("CONTENT").toString());
				MevitasUtil.fileExtensionControl(inBag.get("DSY_LIST").toString(), false, inBag.get("CONTENT").toString());
				index++;
			}

			variables = inBag.get("DSY_LIST2").toString();
			if (StringUtils.isNotBlank(variables)) {
				subString2 = variables.substring(variables.lastIndexOf("\\"), variables.length());
				temp.put("DSY_LIST", index, "DSY", inBag.get("DSY_LIST2").toString());
				temp.put("ICK_LIST", index, "ICK", inBag.get("CONTENT2").toString());
				MevitasUtil.fileExtensionControl(inBag.get("DSY_LIST2").toString(), false, inBag.get("CONTENT2").toString());
				index++;
			}

			variables = inBag.get("DSY_LIST3").toString();
			if (StringUtils.isNotBlank(variables)) {
				subString3 = variables.substring(variables.lastIndexOf("\\"), variables.length());
				temp.put("DSY_LIST", index, "DSY", inBag.get("DSY_LIST3").toString());
				temp.put("ICK_LIST", index, "ICK", inBag.get("CONTENT3").toString());
				MevitasUtil.fileExtensionControl(inBag.get("DSY_LIST3").toString(), false, inBag.get("CONTENT3").toString());
				index++;
			}

			if (subString.length() > 100 || subString2.length() > 100 || subString3.length() > 100) {
				ExceptionHandler.throwCSException("Yüklemeye çalıştığınız dosya adı 100 karakterden kısa olmalıdır.");
			}

			ServiceExecuter.execute(temp);

			createScreenMessage(outBag,
					"Rapor iletim giriş işlemi" + temp.getAsString("RAPOR_ILETIM_NO") + " nolu rapor iletim numarası ile sisteme alınmıştır. İşlem MV29 onay ekranından onaylanabilir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}