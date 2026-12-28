package tr.com.mkk.ksp.common.base;

import java.io.Serializable;
import java.text.MessageFormat;

import javax.jms.JMSException;
import javax.validation.ConstraintViolationException;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;

public class KSPException extends Exception implements Serializable {

	private static final long serialVersionUID = 1L;

	// Default value for unknown errors.
	private static final String SYSTEM_ERROR = BaseErrorConstants.SYS0_errorCode;
	private static final String UNDEFINED_ERROR_CODE = BaseErrorConstants.SYS3_errorCode;
	private static final String WITHOUT_ERROR_CODE = BaseErrorConstants.SYS4_errorCode;

	// If the error code is one of following we must recover the message by putting the message back to the queue
	private boolean mustBeRecovered = false;

	// to decrease log count.
	private boolean exceptionHasLogged = false;

	// is used to hold the error code associated with the exception. Its default value is system error.
	private String errorCode;

	private String msgErrorCode;

	// is used to hold dynamic message parameter values for formatted like {0} {1} ..
	private String[] dynamicMessageParams;

	/**
	 * Inherited constructor from <code>java.lang.Exception</code>
	 * 
	 * @param cause
	 */
	public KSPException(Throwable cause) {
		this(getErrorMessage(getErrorCodeForCause(cause), null, null), cause);
	}

	/**
	 * Inherited constructor from <code>java.lang.Exception</code>
	 * 
	 * @param message
	 */
	public KSPException(String message) {
		this(message, message);

		if (UNDEFINED_ERROR_CODE.equals(this.msgErrorCode) && message.length() > 5)
			setErrorCode(WITHOUT_ERROR_CODE);
	}

	/**
	 * Inherited constructor from <code>java.lang.Exception</code>
	 * 
	 * @param message
	 * @param cause
	 */
	public KSPException(String message, Throwable cause) {
		this(getErrorCodeForCause(cause), message, cause);
	}

	/**
	 * Constructs a KSPException for given code.
	 * 
	 * @param errorCode ERROR_CODES tablosunda tanımlanmış kod.
	 * 
	 * @param errorMessage Hata açıklaması. Eğer hata ERROR_CODES tablosunda tanımlanmışsa ve sistem hatası değilse bu parametre dikkate alınmaz, ERROR_CODES tablosundaki açıklama kullanılır.
	 */
	public KSPException(String errorCode, String errorMessage) {
		super(getErrorMessage(errorCode, errorMessage, null));
		setErrorCode(errorCode);
	}

	/**
	 * Constructs a <code>KSPException</code> for given code.
	 * 
	 * @param errorCode ERROR_CODES tablosunda tanimlanmis kod.
	 * 
	 * @param errorMessage Hata aciklamasi. Eger hata ERROR_CODES tablosunda tanimlanmissa ve sistem hatasi degilse bu parametre dikkate alinmaz, ERROR_CODES tablosundaki aciklama kullanilir.
	 * 
	 * @param dynamicMessageParams
	 */
	public KSPException(String errorCode, String errorMessage, String[] dynamicMessageParams) {
		super(getErrorMessage(errorCode, errorMessage, dynamicMessageParams));

		this.dynamicMessageParams = dynamicMessageParams;
		setErrorCode(errorCode);
	}

	/**
	 * Constructs a <code>KSPException</code> for given code.
	 * 
	 * @param errorCode ERROR_CODES tablosunda tanimlanmis kod.
	 * 
	 * @param errorMessage Hata aciklamasi. Eger hata ERROR_CODES tablosunda tanimlanmissa ve sistem hatasi degilse bu parametre dikkate alinmaz, ERROR_CODES tablosundaki aciklama kullanilir.
	 * 
	 * @param cause
	 */
	public KSPException(String errorCode, String errorMessage, Throwable cause) {
		this(errorCode, errorMessage, cause, false);

		setErrorCode(errorCode);
	}

	/**
	 * Constructs a <code>KSPException</code> for given code.
	 * 
	 * @param errorCode ERROR_CODES tablosunda tanimlanmis kod.
	 * 
	 * @param errorMessage Hata aciklamasi. Eger hata ERROR_CODES tablosunda tanimlanmissa ve sistem hatasi degilse bu parametre dikkate alinmaz, ERROR_CODES tablosundaki aciklama kullanilir.
	 * 
	 * @param cause
	 * 
	 * @param isDynamic : Daha once olusan bir dinamik mesaj ise errorMessage kullanilir.
	 */
	public KSPException(String errorCode, String errorMessage, Throwable cause, boolean isDynamic) {
		super(isDynamic ? errorMessage : getErrorMessage(errorCode, errorMessage, null), cause);

		setErrorCode(errorCode);
	}

	/**
	 * Constructs a <code>KSPException</code> for given code.
	 * 
	 * @param errorCode : ERROR_CODES tablosunda tanimlanmis kod.
	 * 
	 * @param errorMessage Hata aciklamasi. Eger hata ERROR_CODES tablosunda tanimlanmissa ve sistem hatasi degilse bu parametre dikkate alinmaz, ERROR_CODES tablosundaki aciklama kullanilir.
	 * 
	 * @param mustBeRecovered : If the error code is one of following we must recover the message by putting the message back to the queue
	 * 
	 */
	public KSPException(String errorCode, String errorMessage, boolean mustBeRecovered) {
		this(errorCode, errorMessage);

		setMustBeRecovered(mustBeRecovered);
	}

	/**
	 * If the error code is one of following we must recover the message by putting the message back to the queue:
	 * <p>
	 * <ul>
	 * </ul>
	 * 
	 * @throws KSPException
	 * 
	 */
	public boolean mustBeRecovered() throws KSPException {
		return mustBeRecovered || StringUtils.equals(CacheUtil.getErrorCode(getCode()).getErrorState(), BaseErrorConstants.ERROR_STATE_TRY_AGAIN);
	}

	/**
	 * Returns the exception text in "CODE: Message text" format.
	 */
	public String getMessage() {
		if (!errorCode.equals(msgErrorCode) && !errorCode.equals(super.getMessage()))
			return msgErrorCode + ": " + "(" + errorCode + ") " + super.getMessage();
		else {
			if (super.getMessage() == null || !super.getMessage().startsWith(msgErrorCode))
				return msgErrorCode + ": " + super.getMessage();
			else
				return super.getMessage();
		}
	}

	/**
	 * Returns the exception text only (that is, without exception code)
	 */
	public String getSimpleMessage() {
		return super.getMessage();
	}

	/**
	 * Used to get the error code associated with the exception
	 * 
	 * @return error code
	 */
	public String getCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
		this.msgErrorCode = errorCode;

		if (!StringUtils.equals(errorCode, SYSTEM_ERROR)) {
			ErrorCode errorDefinition = CacheUtil.getErrorCode(errorCode);
			if (errorDefinition == null)
				this.msgErrorCode = UNDEFINED_ERROR_CODE;
		}
	}

	public void setMustBeRecovered(boolean mustBeRecovered) {
		this.mustBeRecovered = mustBeRecovered;
	}

	public boolean getMustBeRecovered() {
		return mustBeRecovered;
	}

	public boolean hasDynamicMessage() {
		return dynamicMessageParams != null && dynamicMessageParams.length > 0;
	}

	public boolean isExceptionHasLogged() {
		return exceptionHasLogged;
	}

	public void setExceptionHasLogged(boolean exceptionHasLogged) {
		this.exceptionHasLogged = exceptionHasLogged;
	}

	public String[] getDynamicMessageParams() {
		return dynamicMessageParams;
	}

	private static String getErrorMessage(String errorCode, String errorMessage, String[] dynamicMessageParams) {
		String returnMessage = "";
		String dynamicMessage = "";

		if (SYSTEM_ERROR.equals(errorCode) && StringUtils.isNotBlank(errorMessage))
			returnMessage = errorMessage;
		else if (StringUtils.isNotBlank(errorCode) && !WITHOUT_ERROR_CODE.equals(errorCode)) {
			ErrorCode errorDefinition = CacheUtil.getErrorCode(errorCode);

			if (errorDefinition != null) {
				returnMessage = errorDefinition.getErrorDesc();
				dynamicMessage = errorDefinition.getDynamicErrorDesc();
			}
		}

		if (dynamicMessageParams != null && dynamicMessageParams.length > 0) {
			dynamicMessage = StringUtils.isEmpty(dynamicMessage) ? errorMessage : dynamicMessage;
			returnMessage = MessageFormat.format(dynamicMessage, (Object[]) dynamicMessageParams);
		}

		if (StringUtils.isEmpty(returnMessage))
			returnMessage = errorMessage;

		return returnMessage;
	}

	public static String getErrorCodeForCause(Throwable cause) {
		String errorCode = SYSTEM_ERROR;
		if (cause instanceof RuntimeException) {
			if (cause instanceof org.hibernate.HibernateException) {
				if (cause instanceof org.hibernate.QueryException) {
					errorCode = BaseErrorConstants.XS001_errorCode;
				}
				else if (cause instanceof org.hibernate.JDBCException) {
					if (cause instanceof org.hibernate.exception.LockAcquisitionException)
						errorCode = BaseErrorConstants.X004_errorCode;
					else {
						if (cause.getCause() instanceof java.sql.SQLIntegrityConstraintViolationException)
							errorCode = BaseErrorConstants.XS018_errorCode;
						else if (cause.getCause() instanceof java.sql.SQLException && !cause.getMessage().equals("Could not open connection"))
							errorCode = SYSTEM_ERROR;
						else
							errorCode = BaseErrorConstants.XS002_errorCode;
					}
				}
				else if (cause instanceof org.hibernate.NonUniqueResultException)
					errorCode = BaseErrorConstants.XS002_errorCode;
			}
			else if (cause instanceof NullPointerException)
				errorCode = BaseErrorConstants.XS013_errorCode;
			else if (cause instanceof ConstraintViolationException)
				errorCode = BaseErrorConstants.XS020_errorCode;
		}
		else if (cause instanceof java.io.IOException)
			errorCode = BaseErrorConstants.XS003_errorCode;
		else if (cause instanceof JMSException)
			errorCode = BaseErrorConstants.XS004_errorCode;
		else {
			if (cause instanceof KSPException) {
				errorCode = ((KSPException) cause).getCode();
			}
		}

		if (errorCode.equals(SYSTEM_ERROR)) {
			if (StringUtils.containsIgnoreCase(cause.toString(), "timeout")) {
				errorCode = BaseErrorConstants.SYS9_errorCode;
			}
		}
		return errorCode;
	}
}