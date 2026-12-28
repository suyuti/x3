package tr.com.mkk.ksp.ivr.common;

import java.io.IOException;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.base.SPValue;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.ivr.constant.IVRMsgFunctionConstants;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;

@Component(name = MksComponent.IVRIntegration)
public class IVRReportBatch {

	@MksService(serviceName = MksServiceEnum.SERVICE_IVR_REPORT_BATCH)
	public SP process(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			String reports[] = CacheUtil.getGeneralParamByKeyCode(KSPConstants.IVR_REPORT_MSG_FUNCTIONS, "").getKeyValue().split(",");
			spIn.put(KSPConstants.JOB_QUERY_SIZE, reports.length);

			for (String report : reports) {

				report = StringUtils.trim(report);

				NotificationSimpleTemplate template = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(KSPConstants.IVR_TEMPLATE_PREFIX + report);

				if (template != null) {

					SP dataSP = getData(report, spIn);

					for (String lang : KSPConstants.LANGS.split(",")) {

						SP dataAllSP = IVRService.addLangParams(lang, dataSP);
						dataAllSP.put("LANG", lang);
						String fileContent = dataAllSP.fillTemplate(template);

						if (fileContent != null) {

							String fileName = new MKKDateTime(true).toDateString() + KSPConstants.SEP + report + KSPConstants.SEP + lang + KSPConstants.REPORT_EXT;

							FileUtil.writeTextToFile(fileName, fileContent, null);
							FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_WEB_FILESERVER, fileName);
						}
					}
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		spOut.put("RUN_DESC", "SERVICE_IVR_REPORT_BATCH Görevi başarılı olarak çalıştırıldı.");
		return spOut;
	}

	public static SP getData(String purpose, SP paramSP) throws KSPException, IOException {
		SP outSp = new SP();

		NotificationSimpleTemplate template = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(KSPConstants.IVR_TEMPLATE_PREFIX + purpose);

		if (template == null)
			return null;

		switch (purpose) {
		case IVRMsgFunctionConstants.REPORT_GENEL_KURUL:
			outSp = viewGeneralAssembly(paramSP);
			break;
		case IVRMsgFunctionConstants.REPORT_SERMAYE:
			outSp = viewCapitalIncAndDec(paramSP);
			break;
		case IVRMsgFunctionConstants.REPORT_TEMETTU:
			outSp = viewDividend(paramSP);
			break;
		case IVRMsgFunctionConstants.REPORT_MEMBER_IH:
			outSp = viewMemberIH(paramSP);
			break;
		case IVRMsgFunctionConstants.REPORT_MEMBER_AK:
			outSp = viewMemberAK(paramSP);
			break;
		case IVRMsgFunctionConstants.REPORT_MEMBER_DI:
			outSp = viewMemberDI(paramSP);
			break;
		case IVRMsgFunctionConstants.REPORT_ISIN_DIBS:
			paramSP.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_DIBS);
			paramSP.put("IS_VARANT", false);
			outSp = viewIsin(paramSP);
			break;
		case IVRMsgFunctionConstants.REPORT_ISIN_FUND:
			outSp = viewIsinFund(paramSP);
			break;
		case IVRMsgFunctionConstants.REPORT_ISIN_OST:
			paramSP.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL);
			paramSP.put("IS_VARANT", true);
			outSp = viewIsin(paramSP);
			break;
		case IVRMsgFunctionConstants.REPORT_ISIN_OTHER:
			outSp = viewIsinOther(paramSP);
			break;
		case IVRMsgFunctionConstants.REPORT_ISIN_STOCK:
			paramSP.put("SEC_CLASS_CODE", "HS");
			paramSP.put("IS_VARANT", false);
			outSp = viewIsin(paramSP);
			break;
		default:
			break;

		}

		return outSp;
	}

	public static SP viewGeneralAssembly(SP paramSP) throws KSPException {
		SP inSp = new SP();
		inSp.put("START_DATE", paramSP.existsKey("BEGIN_DATE") ? paramSP.getAsString("BEGIN_DATE") : new MKKDateTime(true).toDateString());
		inSp.put("FROM_IVR", "");
		inSp.setServiceName(MksServiceEnum.SERVICE_GK_GET_GK_INFOS);
		return ServiceExecuter.execute(inSp);
	}

	public static SP viewCapitalIncAndDec(SP paramSP) throws KSPException {
		SP inSp = new SP();
		SP outSp;

		inSp.setServiceName(MksServiceEnum.SERVICE_COMMON_CREATE_REPORT);
		inSp.put("USER_CODE", KSPConstants.MKK_IVR_USER);
		inSp.put("OP_STAT", "Y");
		inSp.put("REPORT_NAME", "RP053");
		inSp.put("IS_BEDELLI", "1");
		inSp.put("IS_BEDELSIZ", "1");
		inSp.put("IS_DIVIDENT", "0");
		inSp.put("IS_AZALTIM", "1");
		inSp.put("IS_ORTAKLIK", 0);
		inSp.put("ISIN", "");
		inSp.put("ADD_DEF", "");
		inSp.put("START_DATE", paramSP.existsKey("BEGIN_DATE") ? paramSP.getAsString("BEGIN_DATE") : new MKKDateTime(true).toDateString());
		inSp.put("END_DATE", paramSP.existsKey("END_DATE") ? paramSP.getAsString("END_DATE") : "29991231");
		inSp.put("FROM_IVR", "");

		outSp = ServiceExecuter.execute(inSp);
		
		return outSp;

	}

	public static SP viewDividend(SP paramSP) throws KSPException {
		SP spOut = new SP();
		String beginDate = paramSP.existsKey("BEGIN_DATE") ? paramSP.getAsString("BEGIN_DATE") : new MKKDateTime(true).toDateString();
		String endDate = paramSP.existsKey("END_DATE") ? paramSP.getAsString("END_DATE") : "29991231";

		// DIVIDEND -----------------------------

		spOut.putAll(getRuInfo(beginDate, endDate));

		// VARANT ---------------------------------

		spOut.putAll(getVarant(beginDate, endDate));

		// OSBA -----------------------------------------

		spOut.putAll(getOsba(beginDate, endDate));

		// DIBS --------------------------------------

		spOut.putAll(getDibs(beginDate, endDate));

		return spOut;

	}

	public static SP getRuInfo(String beginDate, String endDate) throws KSPException {
		SP inSp = new SP();
		SP outSp;

		inSp.put("IS_BEDELLI", "0");
		inSp.put("IS_BEDELSIZ", "1");
		inSp.put("IS_DIVIDENT", "1");
		inSp.put("IS_ALL", "0");
		inSp.put("ISIN", "");
		inSp.put("ADD_DEF", "");
		inSp.put("CAP_INC_DATE", "");
		inSp.put("CAP_INC_END_DATE", "");
		inSp.put("TRANS_DATE", beginDate);
		inSp.put("TRANS_END_DATE", endDate);
		inSp.put("FROM_IVR", true);
		inSp.setServiceName(MksServiceEnum.SERVICE_HK_CREATE_RU_INFO_REPORT_FOR_WEB);
		outSp = ServiceExecuter.execute(inSp);

		return outSp;
	}

	public static SP getVarant(String beginDate, String endDate) throws KSPException {
		SP inSp = new SP();
		SP outSp;

		inSp.setServiceName(MksServiceEnum.SERVICE_COMMON_CREATE_REPORT);
		inSp.put("USER_CODE", KSPConstants.MKK_IVR_USER);
		inSp.put("OP_STAT", "Y");
		inSp.put("REPORT_NAME", "RP278");

		inSp.put("KIYMET_TURU", "");
		inSp.put("VARANT_TIPI", "");
		inSp.put("ISIN", "");
		inSp.put("HA_TARIH1", "");
		inSp.put("HA_TARIH2", "");
		inSp.put("MBR_ID", "");
		inSp.put("ITFA_TARIH1", beginDate);
		inSp.put("ITFA_TARIH2", endDate);
		inSp.put("FROM_IVR", true);

		outSp = ServiceExecuter.execute(inSp);
		
		return outSp;
	}

	public static SP viewMemberIH(SP paramSP) throws KSPException {
		SP inSp = new SP();
		SP outSp;
		inSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS);
		inSp.put("MEMBER_CLASS_CODE", "IH");
		inSp.put("FROM_IVR", "");
		outSp = ServiceExecuter.execute(inSp);
		
		return outSp;
	}

	public static SP viewMemberAK(SP paramSP) throws KSPException {
		SP inSp = new SP();
		SP outSp;
		inSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS);
		inSp.put("MEMBER_CLASS_CODE", "AK");
		inSp.put("FROM_IVR", "");
		outSp = ServiceExecuter.execute(inSp);
		
		return outSp;
	}

	public static SP viewMemberDI(SP paramSP) throws KSPException {
		SP inSp = new SP();
		SP outSp;
		inSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS);
		inSp.put("MEMBER_CLASS_CODE", "DI");
		inSp.put("FROM_IVR", "");
		outSp = ServiceExecuter.execute(inSp);
		
		return outSp;
	}

	public static SP getOsba(String beginDate, String endDate) throws KSPException {
		SP inSp = new SP();
		SP outSp;

		inSp.put("START_DATE", beginDate);
		inSp.put("END_DATE", endDate);
		inSp.put("FROM_IVR", "");
		inSp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSCOUPON_AND_ISINS_FOR_WEB);
		outSp = ServiceExecuter.execute(inSp);

		return outSp;
	}

	public static SP getDibs(String beginDate, String endDate) throws KSPException {
		SP inSp = new SP();
		SP outSp;

		inSp.put("FROM_IVR", "");
		inSp.put("START_DATE", beginDate);
		inSp.put("END_DATE", endDate);
		inSp.put("FROM_IVR", true);

		inSp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSCOUPON_AND_ISINS_FOR_IVR);
		outSp = ServiceExecuter.execute(inSp);

		return outSp;
	}

	public static SP viewIsin(SP paramSP) throws KSPException {
		SP inSp = new SP();
		SP outSp;

		inSp.put("SEC_CLASS_CODE_LIST", 0, "SEC_CLASS_CODE", paramSP.getAsString("SEC_CLASS_CODE"));
		if (paramSP.get("IS_VARANT").toBoolean()) {
			inSp.put("SEC_CLASS_CODE_LIST", 1, "SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_VARANT);
		}
		inSp.put("FROM_IVR", "");
		inSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		outSp = ServiceExecuter.execute(inSp);
		
		return outSp;
	}

	public static SP viewIsinFund(SP paramSP) throws KSPException {
		SP inSp = new SP();
		SP outSp;

		inSp.put("FON_TURU", "");
		inSp.put("ALL_ISINS", true);
		inSp.put("ALL_MICS", true);
		inSp.put("ALL_SEC_STAT", true);
		inSp.put("SEC_CLASS_CODE", "Fon");
		inSp.put("FROM_IVR", "");
		inSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISINS);
		outSp = ServiceExecuter.execute(inSp);
		
		return outSp;
	}

	public static SP viewIsinOther(SP paramSP) throws KSPException {
		SP inSp = new SP();
		SP outSp;

		inSp.put("SEC_CLASS_CODE_LIST", 0, "SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_VDK);
		inSp.put("SEC_CLASS_CODE_LIST", 1, "SEC_CLASS_CODE", "HK");
		inSp.put("FROM_IVR", "");
		inSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		outSp = ServiceExecuter.execute(inSp);
		
		return outSp;
	}

}
