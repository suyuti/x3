package tr.com.mkk.mks.rest.api.util;

public class ApiException extends Exception{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final int code;
    public ApiException (int code, String msg) {
        super(msg);
        this.code = code;
    }
}
