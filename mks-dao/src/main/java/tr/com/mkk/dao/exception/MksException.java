package tr.com.mkk.dao.exception;

public class MksException extends Exception {

	public MksException() {
		super();
	}

	public MksException(String message, Throwable cause) {
		super(message, cause);
	}

	public MksException(String message) {
		super(message);
	}

	public MksException(Throwable cause) {
		super(cause);
	}

	private String errorCode = "GENERIC_MKS_ERROR";

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * @param errorCode
	 * @param message
	 * @param cause
	 */
	public MksException(String errorCode, String message, Throwable cause) {
		super(message, cause);
		this.errorCode = errorCode;
	}

	public String getErrorCode() {
		return errorCode;
	}

}
