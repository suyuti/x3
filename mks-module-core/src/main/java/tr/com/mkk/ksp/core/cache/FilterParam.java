package tr.com.mkk.ksp.core.cache;

public class FilterParam {

	private String key;
	private String value;
	private boolean useLike;

	public FilterParam(String key, String value) {
		this(key, value, false);
	}

	public FilterParam(String key, String value, boolean useLike) {
		super();
		this.key = key;
		this.value = value;
		this.useLike = useLike;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public boolean isUseLike() {
		return useLike;
	}

	public void setUseLike(boolean useLike) {
		this.useLike = useLike;
	}

	@Override
	public String toString() {
		return key + " : " + value;
	}
}