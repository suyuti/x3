package tr.com.mkk.ksp.management.presentation.aurora;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import org.apache.velocity.app.Velocity;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.XmlValidate;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;
import tr.com.mkk.ksp.notification.orm.NotificationTemplate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class TestTemplateAU extends AuroraScreenUI {

	// MKK_MANAGEMENT_TEST_TEMPLATE
	/**
	 * @param inBag
	 * @return
	 * @author ecirpan
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_TEST_TEMPLATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_TEST_TEMPLATE)
 public static CSBag testTemplate(CSBag inBag) throws CSException, KSPException {

		CSBag outBag = new CSBag();

		String params = null;
		String result = "";
		boolean hasError = false;
		SP spin = new SP();

		String inMsgType = null, inMsgFuncCode = null;
		boolean sorgula = false;

		if (inBag.existsBagKey("SORGULA") && inBag.get("SORGULA").toString().equals("1"))
			sorgula = true;

		if (!sorgula) {
			String template = inBag.get("TEMPLATE").toString();
			// separate parameters from String as key and value

			if (inBag.existsBagKey("PARAMETERS")) {
				params = inBag.get("PARAMETERS").toString();
				try {

					if ("".equals(params) || "".equals(template))
						throw new KSPException("Template ve Parmetreler Bölümleri Boş Geçilemez");
					spin.convertXmlToSP(params);
				}
				catch (Exception e) {
					handleException(e);
				}

			}

			// separate parameters from table as key and value
			else {
				for (int i = 0; i < inBag.getSize("PARAMS"); i++) {
					if (!"".equals(inBag.get("PARAMS", i, "PARAM_NAME").toString()))
						spin.put(inBag.get("PARAMS", i, "PARAM_NAME").toString(), inBag.get("PARAMS", i, "PARAM_VALUE").toString());
				}
			}

			// if template area is empty
			if ("".equals(template)) {
				hasError = true;
				outBag.put("RESULT", "Template Ekleyiniz!!!");
			}

			// if template is a xml format,check xml is valid
			if (!hasError && template.contains("?xml version")) {
				try {
					XmlValidate.xmlValidator(template);
				}
				catch (Exception e) {
					result = e.getMessage().toString();
					hasError = true;
					outBag.put("RESULT", result);
				}
			}

			// velocity template validator
			TemplateRendererType rendererType = TemplateRendererType.getTemplateRendererTypeByRendererType(inBag.get("RENDERER_TYPE").toString());
			if (!hasError) {
				if (rendererType == TemplateRendererType.VELOCITY)
					Velocity.init();

				try {
					result = spin.fillTemplateCore(template, rendererType);
				}
				catch (Exception e1) {
					result = e1.getMessage().toString();
					hasError = true;
					outBag.put("RESULT", result);
				}
			}

			if (!hasError)
				outBag.put("RESULT", "BAŞARILI..." + "\n" + result);
		}

		if (sorgula) {
			if (sorgula && !inBag.get("MSG_TYPE").toString().equals(""))
				inMsgType = inBag.get("MSG_TYPE").toString();
			if (sorgula && !inBag.get("MSG_FUNCTION").toString().equals(""))
				inMsgFuncCode = inBag.get("MSG_FUNCTION").toString();

			spin.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			spin.put("ORDER_INDEX", "1");
			spin.put("MESSAGE_OID", "0");
			spin.put("PURPOSE", inMsgFuncCode);
			spin.put("SENDER_MEMBER", "MKK");
			spin.put("TYPE", inMsgType);

			if (inBag.existsBagKey("PARAMETERS") && inBag.get("SP_TYPE").toString().equals("1")) {
				params = inBag.get("PARAMETERS").toString();
				try {
					spin.convertXmlToSP(params);
				}
				catch (Exception e) {
					handleException(e);
				}
			}
			// separate parameters from table as key and value
			else {
				for (int i = 0; i < inBag.getSize("PARAMS"); i++) {
					if (!"".equals(inBag.get("PARAMS", i, "PARAM_NAME").toString()))
						spin.put(inBag.get("PARAMS", i, "PARAM_NAME").toString(), inBag.get("PARAMS", i, "PARAM_VALUE").toString());
				}
			}

			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(spin);
			}
			catch (Exception e) {
				throw new KSPException(e);
			}

		}

		return outBag;

	}

	// MKK_MANAGEMENT_TEST_TEMPLATE_GET_VALUES

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_TEST_TEMPLATE_GET_VALUES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_TEST_TEMPLATE_GET_VALUES)
 public static CSBag testTemplateGetValues(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			if (inBag.existsBagKey("TEMPLATE_CODE")) {
				NotificationSimpleTemplate template = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(inBag.get("TEMPLATE_CODE").toString());
				return new CSBag().put("TEMPLATE", template.getTemplate()).put("RENDERER_TYPE", template.getRendererType().getRendererType());
			}

			ArrayList<NotificationSimpleTemplate> templateList = new ArrayList<NotificationSimpleTemplate>();
			NotificationSimpleTemplate tempList = null;
			List list = CacheHelper.getCacheAllListByCacheName(NotificationTemplate.class);

			for (int i = 0; i < list.size(); i++) {
				tempList = (NotificationSimpleTemplate) list.get(i);
				if (tempList.getTemplateDesc() == null) {
					tempList.setTemplateDesc(tempList.getTemplateCode());
				}

				templateList.add(tempList);
			}

			// hibernate query de türkçe karakterler sıralamayı bozduğu için collection sınıfı kullanıldı.
			Collections.sort(templateList, new Comparator<NotificationSimpleTemplate>() {

				@Override
				public int compare(NotificationSimpleTemplate o1, NotificationSimpleTemplate o2) {
					Collator trCollator = Collator.getInstance(new Locale("tr", "TR"));
					if (o1.getTemplateDesc() == null && o2.getTemplateDesc() == null) {
						return 0;
					}
					else if (o1.getTemplateDesc() == null) {
						return -1;
					}
					else if (o2.getTemplateDesc() == null) {
						return 1;
					}
					else {
						return trCollator.compare(o1.getTemplateDesc(), o2.getTemplateDesc());
					}
				}
			});

			for (int i = 0; i < templateList.size(); i++) {
				tempList = (NotificationSimpleTemplate) templateList.get(i);
				try {
					outBag.put("TEMPLATE_LIST", i, 0, tempList.getTemplateCode());
					outBag.put("TEMPLATE_LIST", i, 1, tempList.getTemplateDesc());
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, e);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}

}