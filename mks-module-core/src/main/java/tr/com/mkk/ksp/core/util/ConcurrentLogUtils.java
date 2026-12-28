package tr.com.mkk.ksp.core.util;

import java.util.UUID;

import org.apache.logging.log4j.ThreadContext;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.logger.MkkLogger;

public class ConcurrentLogUtils {
	public static final String CORE_TRANSACTION_ID_SP_KEY = "CORE_TRANSACTION_ID";
	public static final String CORE_TRANSACTION_ID_MDC_KEY = "transactionId";

	public static void attachTransactionId(SP sp) throws KSPException {
		// Bu metod new tx ve queue'da servis cagirma islemlerinde kullanilir
		// Eger thread'e bagli bir transaction id var ise bunu sp icinde aktarir
		// Eger thread id yoksa, zaten servis cagiriminda thread id uretilecegi
		// icin burada ekstra bir islem yapilmaz
		if (sp == null)
			return;

		String generatedId = getCurrentTransactionId();

		if (!generatedId.equals("")) {
			sp.put(ConcurrentLogUtils.CORE_TRANSACTION_ID_SP_KEY, generatedId);
		}
	}

	public static String generateAndAttachTransactionId(SP sp) throws KSPException {
		// Bu metodun MDC'de transaction id olmadigi durumda cagirildigi kabul
		// edilmektedir
		String generatedTransactionId = "";

		// Eger MDC'de yoksa sp kontrol edilir, eger sp'de var ise bu MDC'ye
		// eklenir ve sonuc olarak donulur
		if (sp != null && sp.existsAndNotBlank(ConcurrentLogUtils.CORE_TRANSACTION_ID_SP_KEY)) {
			generatedTransactionId = sp.getAsString(ConcurrentLogUtils.CORE_TRANSACTION_ID_SP_KEY);
			MkkLogger.putMDC(CORE_TRANSACTION_ID_MDC_KEY, generatedTransactionId);
			return generatedTransactionId;
		}

		// Bu noktada artik yeni bir transaction uretilmesi ve MDC ile sp'ye
		// eklenmesi gerekmektedir.
		generatedTransactionId = UUID.randomUUID().toString();
		generatedTransactionId = generatedTransactionId.replaceAll("-", "");
		if (sp != null) {
			sp.put(ConcurrentLogUtils.CORE_TRANSACTION_ID_SP_KEY, generatedTransactionId);
		}

		MkkLogger.putMDC(CORE_TRANSACTION_ID_MDC_KEY, generatedTransactionId);
		return generatedTransactionId;
	}

	public static String getCurrentTransactionId() throws KSPException {
		String existedTransactionId = ThreadContext.get(CORE_TRANSACTION_ID_MDC_KEY);
		if (existedTransactionId != null)
			return existedTransactionId;

		return "";
	}

}
