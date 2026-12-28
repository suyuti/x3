package tr.com.mkk.ksp.common.intface;

import java.lang.reflect.Method;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.aurora.utility.mks.constants.PaginationConstants;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.orm.BalanceQueryLog;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public abstract class AuroraScreenUI {

	public static SP createMessage(CSBag inBag, String type, String purpose) throws KSPException, CSException {
		return createMessage(inBag, type, purpose, null);
	}

	public static SP createMessage(CSBag inBag, String type, String purpose, String senderMember) throws KSPException, CSException {
		return createMessage(inBag, type, purpose, senderMember, null, BaseConstants.CHANNEL_SCREEN, true);
	}

	public static SP createMessageWithoutCheckAuthentication(CSBag inBag, String type, String purpose) throws KSPException, CSException {
		return createMessage(inBag, type, purpose, null, null, BaseConstants.CHANNEL_SCREEN, false);
	}

	public static SP createMessage(CSBag inBag, String type, String purpose, String senderMember, String sender, int channel, boolean checkAuth) throws KSPException, CSException {
		String todayStr = new MKKDateTime(true).toString();

		SP messageSP = new SP();
		messageSP.put(KSPConstants.MESSAGE_PARAM_RECEIVER, KSPConstants.MKK_CODE);
		messageSP.put(KSPConstants.MESSAGE_PARAM_PREPARATION_DATE, todayStr);
		messageSP.put(KSPConstants.MESSAGE_PARAM_RECEIVED_DATE, todayStr);
		messageSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, purpose);
		messageSP.put(KSPConstants.MESSAGE_PARAM_TYPE, type);
		messageSP.put(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL, channel);
		messageSP.put(KSPConstants.MESSAGE_PARAM_VERSION, KSPConstants.VERSION);
		messageSP.put(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE, getSuitableValue(inBag, KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE, ""));

		messageSP.put(KSPConstants.MESSAGE_PARAM_SENDER_USER,
		        getSuitableValue(inBag, sender, KSPConstants.MESSAGE_PARAM_SENDER_USER, getSessionParamValue(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE)));

		messageSP.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,
		        getSuitableValue(inBag, senderMember, KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, getSessionParamValue(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID)));

		if (inBag.existsBagKey("CORE_RC")) {
			messageSP.put("XML", inBag.get("CORE_RC").toString());
			messageSP.put("SIGN", inBag.get("CORE_SIGN").toString());
		}
		else {
			messageSP.put("XML", "No SmartCard is present");
			messageSP.put("SIGN", "");
		}

		if (!checkAuth)
			messageSP.put("MSG_CHECK_AUTHENTICATION", false);

		messageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);

		SP resultMessageSP = ServiceExecuter.executeInNewTx(messageSP);
		resultMessageSP.put(KSPConstants.MESSAGE_PARAM_RECEIVED_DATE, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_RECEIVED_DATE));

		return resultMessageSP;
	}

	public static void makeNotification(SP spIn, String orderIndex, boolean newTx) throws KSPException {
		makeNotification(spIn, null, orderIndex, newTx);
	}

	public static void makeNotification(SP spIn, Throwable throwable, String orderIndex, boolean newTx) throws KSPException {
		String errorCode = ErrorConstants._0000_errorCode;
		String errorDesc = "İşlem Başarıyla Tamamlanmıştır.";
		if (throwable != null) {
			errorCode = (throwable instanceof KSPException) ? ((KSPException) throwable).getCode() : ErrorConstants.SYS0_errorCode;
			errorDesc = throwable.getMessage();
		}

		makeNotification(spIn, errorCode, errorDesc, orderIndex, newTx);
	}

	public static void makeNotification(SP spIn, String errorCode, String errorDesc, String orderIndex, boolean newTx) throws KSPException {
		SP spNotif = new SP();
		spNotif.putAll(spIn);
		spNotif.put("RECEIVER", KSPConstants.MKK_CODE);
		spNotif.put("ERROR_CODE", errorCode);
		spNotif.put("ORDER_INDEX", orderIndex);
		spNotif.put("ERROR_DETAILS", errorDesc);
		spNotif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);

		if (newTx)
			ServiceExecuter.executeInNewTx(spNotif);
		else
			ServiceExecuter.execute(spNotif);
	}

	public static boolean hasPrivilage(CSBag inBag, String msgType, String msgFunction) throws KSPException {
		SP result = askForPrivilage(inBag, msgType, msgFunction, false);
		return result != null && result.existsKey(KSPConstants.PRIVILAGE_PARAM_KEY_AUTH_ID_OID);
	}

	public static SP askForPrivilage(CSBag inBag, String msgType, String msgFunction, boolean throwPrivilageError) throws KSPException {
		return askForPrivilage(inBag, msgType, msgFunction, null, null, throwPrivilageError);
	}

	public static SP askForPrivilage(CSBag inBag, String msgType, String msgFunction, String mbrID, String userCode, boolean throwPrivilageError) throws KSPException {
		SP spOut = null;
		try {
			SP privilageSP = new SP();
			privilageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilageSP.put(KSPConstants.PRIVILAGE_PARAM_KEY_MSG_TYPE, msgType);
			privilageSP.put(KSPConstants.PRIVILAGE_PARAM_KEY_MSG_PURPOSE, msgFunction);
			privilageSP.put(KSPConstants.PRIVILAGE_PARAM_KEY_MBR_ID,
			        getSuitableValue(inBag, mbrID, new String[] { KSPConstants.PRIVILAGE_PARAM_KEY_MBR_ID, KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE },
			                getSessionParamValue(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID)));

			privilageSP.put(KSPConstants.PRIVILAGE_PARAM_KEY_USER_CODE,
			        getSuitableValue(inBag, userCode, new String[] { KSPConstants.PRIVILAGE_PARAM_KEY_USER_CODE, KSPConstants.MESSAGE_PARAM_SENDER_USER },
			                getSessionParamValue(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE)));

			spOut = ServiceExecuter.execute(privilageSP);

			if (!spOut.existsKey(KSPConstants.PRIVILAGE_PARAM_KEY_AUTH_ID_OID) && throwPrivilageError)
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static CSBag createSuccessScreenMessage(CSBag messageBag) {
		return createSuccessScreenMessage(messageBag, null, null);
	}

	public static CSBag createSuccessScreenMessage(CSBag messageBag, String messageID) {
		return createSuccessScreenMessage(messageBag, messageID, null);
	}

	public static CSBag createSuccessScreenMessage(CSBag messageBag, String messageID, String message) {
		String messageStr = "";

		if (StringUtils.isNotEmpty(message)) {
			messageStr = message;
		}
		else {
			if (StringUtils.isNotEmpty(messageID)) {
				messageStr = "Mesajınız " + messageID + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n";
				messageBag.put("MESSAGE_ID", messageID);
			}
			else {
				messageStr = "Mesajınız sistemimize kaydedilmiştir." + "\n";
			}
		}

		messageBag.put("CORE_MESSAGE", messageStr);
		messageBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
		messageBag.put("ERROR", KSPConstants.HAYIR);

		return messageBag;
	}

	public static CSBag createScreenMessage(CSBag messageBag, String screenMessage) {
		messageBag.put("CORE_MESSAGE", screenMessage);
		messageBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
		return messageBag;
	}

	public static void handleException(Exception e) throws CSException {
		// extra codes may be add
		ExceptionHandler.throwCSException(e);
	}

	// Username den User_Oid ve Message_purpose dan MSG_FUNC_OID yi bulduktan sonra BALANCE_QUERY_LOGS tablosuna log kaydını atar.
	public static void createRemoteCallLog(CSBag inBag) throws CSException {
		String userOid = "";
		String msgFunctionOid = "";
		try {
			SP userSp = new SP();
			userSp.put("USER_CODE", getSessionParamValue(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE));
			userSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSp = ServiceExecuter.execute(userSp);
			userOid = userSp.getAsString("USER_OID");

			SP msgSp = new SP();
			msgSp.put("MSG_FUNC_CODE", inBag.get("LOG_MESSAGE_PURPOSE").toString());
			msgSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
			msgSp = ServiceExecuter.execute(msgSp);
			if (msgSp.existsKey("MSG_FUNC_OID"))
				msgFunctionOid = msgSp.getAsString("MSG_FUNC_OID");
			else
				throw new KSPException(ErrorConstants.MF10_errorCode, "Mesajın işlevi sistemde tanımlı olmalıdır.");

			BalanceQueryLog bLog = new BalanceQueryLog();
			bLog.setCriterias(
			        (inBag.existsBagKey("CORE_RC") && inBag.get("CORE_RC") != null && !inBag.get("CORE_RC").toString().equals("")) ? inBag.get("CORE_RC").toString() : "CORE_RC değeri gelmedi.");
			bLog.setDomain(getSessionParamValue(KSPConstants.CS_SESSION_PARAM_KEY_CORE_DOMAIN));
			bLog.setMessageFunction(msgFunctionOid);
			bLog.setService(inBag.getServiceName());
			bLog.setUserOid(userOid);
			bLog.setCallDate(new MKKDateTime(true).getTime());
			bLog.setCallTime(new MKKDateTime(false).toTimeString());
			bLog.setRecordStatus(KSPConstants.AKTIF);

			Session session = HibernateUtil.getSession();
			session.save(bLog);
			session.flush();
		}
		catch (Exception ex) {
			ExceptionHandler.throwCSException(ex);
		}
	}

	public static SP getDynamicPanelValues(String parameterName, CSBag inBag) {
		SP spOut = new SP();
		String key;

		Hashtable<?, ?> parametersMap = inBag.getColumns(parameterName, 0);
		Iterator<?> keySetIterator = parametersMap.keySet().iterator();
		while (keySetIterator.hasNext()) {
			key = String.valueOf(keySetIterator.next());
			spOut.put(key, String.valueOf(parametersMap.get(key)));
		}

		return spOut;
	}

	public static SP getDynamicTableValues(String parameterName, CSBag inBag) {
		SP spOut = new SP();
		for (int i = 0; i < inBag.getSize(parameterName); i++) {
			Hashtable<?, ?> table = inBag.getColumns(parameterName, i);
			for (Entry<?, ?> entry : table.entrySet())
				spOut.put(parameterName, i, entry.getKey().toString(), entry.getValue().toString());
		}

		return spOut;
	}

	public static void setPaginationPageSizeParam(CSBag outbag, int pageSize) {
		outbag.put(PaginationConstants.PAGINATION_PAGE_SIZE, pageSize);
	}

	public static void setPaginationMaxRowCountParam(CSBag outbag, int maxRowCount) {
		outbag.put(PaginationConstants.PAGINATION_MAX_ROW_COUNT, maxRowCount);
	}

	public static void setPaginationSelectAllAllowedParam(CSBag outbag, boolean selectAllAllowed) {
		outbag.put(PaginationConstants.PAGINATION_SELECT_ALL_ALLOWED, selectAllAllowed);
	}

	public static void setPaginationParams(CSBag outbag, String pageSizeParamKey, String maxRowCountParamKey, String selectAllAllowedParamKey) {
		if (StringUtils.isNotEmpty(pageSizeParamKey)) {
			String pageSize = CacheUtil.getGeneralParamByKeyCode(pageSizeParamKey, "").getKeyValue();
			if (StringUtils.isNotEmpty(pageSize))
				setPaginationPageSizeParam(outbag, Integer.parseInt(pageSize));
		}

		if (StringUtils.isNotEmpty(maxRowCountParamKey)) {
			String maxRowCount = CacheUtil.getGeneralParamByKeyCode(maxRowCountParamKey, "").getKeyValue();
			if (StringUtils.isNotEmpty(maxRowCount))
				setPaginationMaxRowCountParam(outbag, Integer.parseInt(maxRowCount));
		}

		if (StringUtils.isNotEmpty(selectAllAllowedParamKey)) {
			String selectAllAllowed = CacheUtil.getGeneralParamByKeyCode(selectAllAllowedParamKey, "").getKeyValue();
			if (StringUtils.isNotEmpty(selectAllAllowed))
				setPaginationSelectAllAllowedParam(outbag, selectAllAllowed.equalsIgnoreCase(KSPConstants.EVET));
		}
	}

	private static String getSuitableValue(CSBag inBag, String bagKey, String defaultValue) throws CSException {
		return getSuitableValue(inBag, null, new String[] { bagKey }, defaultValue);
	}

	private static String getSuitableValue(CSBag inBag, String checkFirstValue, String bagKey, String defaultValue) throws CSException {
		return getSuitableValue(inBag, checkFirstValue, new String[] { bagKey }, defaultValue);
	}

	private static String getSuitableValue(CSBag inBag, String checkFirstValue, String[] bagKeys, String defaultValue) throws CSException {
		if (StringUtils.isNotEmpty(checkFirstValue))
			return checkFirstValue;

		if (bagKeys != null && bagKeys.length > 0) {
			for (String bagKey : bagKeys) {
				if (inBag.existsBagKey(bagKey) && StringUtils.isNotBlank(inBag.get(bagKey).toString()))
					return inBag.get(bagKey).toString();
			}
		}

		return defaultValue;
	}

	public static void checkAnyRecordSelected(CSBag inBag, String tableKeyCode) throws CSException {
		checkAnyRecordSelected(inBag, tableKeyCode, "SELECT", null);
	}

	public static void checkAnyRecordSelected(CSBag inBag, String tableKeyCode, String opType) throws CSException {
		checkAnyRecordSelected(inBag, tableKeyCode, "SELECT", opType);
	}

	private static void checkAnyRecordSelected(CSBag inBag, String tableKeyCode, String selectParamCode, String opType) throws CSException {
		if (StringUtils.isNotBlank(opType) && !KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {
			boolean rowSelected = false;
			for (int i = 0; i < inBag.getSize(tableKeyCode); i++) {
				if (inBag.get(tableKeyCode, i, selectParamCode).toString().equals("1")) {
					rowSelected = true;
					break;
				}
			}

			if (!rowSelected)
				ExceptionHandler.throwCSException("İşleme devam edebilmek için lütfen kayıt seçiniz.");
		}
	}

	public static String getSessionParamValue(String paramKey) throws CSException {
		CSSession csSession = CSSession.getSession();
		if (csSession != null && csSession.existsSessionParameter(paramKey) && csSession.getSessionParameter(paramKey) != null)
			return csSession.getSessionParameter(paramKey).toString();
		else
			return "";
	}

	private static String getAuroraServiceName(StackTraceElement element) {
		try {
			String callerClassName = element.getClassName();
			String callerMethodName = element.getMethodName();

			Class<?> callerClass = Class.forName(callerClassName);
			Method callerMethod = callerClass.getDeclaredMethod(callerMethodName, CSBag.class);

			AuroraService auroraService;
			AuroraService[] auroraServiceAnnotatitons = callerMethod.getAnnotationsByType(AuroraService.class);
			if (auroraServiceAnnotatitons != null && auroraServiceAnnotatitons.length > 0) {
				auroraService = auroraServiceAnnotatitons[0];
				return auroraService.serviceName().toString();
			}
			else
				return "Method Name : " + callerMethodName;
		}
		catch (ClassNotFoundException e) {
			MkkLogger.log(MkkLevel.WARN, element.getClassName() + " isimli sınıf bulunamamıştır !", e);
		}
		catch (NoSuchMethodException e) {
			MkkLogger.log(MkkLevel.WARN, element.getMethodName() + " isimli metot bulunamamıştır !");
		}
		catch (SecurityException e) {
			MkkLogger.log(MkkLevel.WARN, "Belirtilen metoda ulaşılamamıştır (SecurityException)", e);
		}

		return null;
	}
}