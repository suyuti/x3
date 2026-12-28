package tr.com.mkk.ksp.core.handler;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class ExceptionHandler {

	private static final String GENERAL_PARAM_ERROR_CODES_FOR_NO_STACK_TRACE = "ERROR_CODES_FOR_NO_STACK_TRACE";

	private static final List<String> SYSTEM_ERROR_CODES = Stream.of(
			BaseErrorConstants.SYS0_errorCode,
			BaseErrorConstants.X001_errorCode,
			BaseErrorConstants.X004_errorCode,
			BaseErrorConstants.XS001_errorCode,
			BaseErrorConstants.XS002_errorCode,
			BaseErrorConstants.XS003_errorCode,
			BaseErrorConstants.XS004_errorCode,
			BaseErrorConstants.XS013_errorCode,
			BaseErrorConstants.SP001_errorCode,
			BaseErrorConstants.SP002_errorCode).collect(Collectors.toList());
	
	public static void throwException(Throwable e) throws KSPException {
		MkkLevel mkkLogLevel = MkkLevel.ERROR;
		KSPException throwedException;

		if (e instanceof KSPException) {
			throwedException = (KSPException) e;
		}
		else if (e instanceof CSException) {
			throwedException = new KSPException(e.getMessage());
		}
		else {
			throwedException = new KSPException(e);
		}

		if (!throwedException.isExceptionHasLogged()) {
			String errorCodesNoStacTrace = CacheUtil.getGeneralParamByKeyCode(GENERAL_PARAM_ERROR_CODES_FOR_NO_STACK_TRACE, "").getKeyValue();
			if (StringUtils.contains(errorCodesNoStacTrace, throwedException.getCode()))
				MkkLogger.log(mkkLogLevel, "Error occured : " + throwedException.getCode());
			else
				MkkLogger.log(mkkLogLevel, "Error occured : ", throwedException);

			throwedException.setExceptionHasLogged(true);
		}

		throw throwedException;
	}
	
	public static void throwExceptionWithoutLog(Throwable e) throws KSPException {
		KSPException throwedException;
		if (e instanceof KSPException)
			throwedException = (KSPException) e;
		else if (e instanceof CSException)
			throwedException = new KSPException(e.getMessage());
		else
			throwedException = new KSPException(e);

		throwedException.setExceptionHasLogged(true);
		throw throwedException;
	}

	public static void throwCSException(Throwable e) throws CSException {
		if (e instanceof CSException) {
			throw new CSException(e);
		}
		else {
			try {
				throwException(e);
			}
			catch (KSPException kspException) {
				String errorCode = kspException.getCode();

				if (errorCode != null && SYSTEM_ERROR_CODES.contains(errorCode)) {
					Throwable cause = kspException;
					String errorMessage = kspException.getMessage();
					// 2 level deep
					if ((e.getCause() != null && e.getCause().toString().contains("TimedOutException")) || 
							 (e.getCause() != null && e.getCause().getCause() != null && e.getCause().getCause().toString().contains("TimedOutException"))) {
						cause = (e.getCause()!= null && e.getCause().getCause() != null) ? e.getCause().getCause() : e.getCause() ;
						errorMessage =  "İşleminiz belirlenen sürede tamamlanamamıştır (Timeout)";
					}

					CSException csException = new CSException(errorMessage, cause, true);
					csException.setBusinessError(false);
					throw csException;
				}
				else if (errorCode == null) {
					throw new CSException("", kspException, true);
				}
				else {
					throw new CSException(kspException.getMessage(), kspException, true);
				}
			}
		}
	}

	public static void throwCSException(String message) throws CSException {
		throw new CSException(0, message);
	}

	public static boolean isSystemError(String errorCode) {
		return SYSTEM_ERROR_CODES.contains(errorCode);
	}
}