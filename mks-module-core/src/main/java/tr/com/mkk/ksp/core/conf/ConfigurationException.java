package tr.com.mkk.ksp.core.conf;

public class ConfigurationException extends RuntimeException {

	public ConfigurationException() {
	}

	public ConfigurationException(String message, Throwable cause) {
		super(message, cause);
	}

	public ConfigurationException(String message) {
		super(message);
	}

	public ConfigurationException(Throwable cause) {
		super(cause);
	}

	private static final long serialVersionUID = 1L;
}
