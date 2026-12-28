package tr.com.mkk.ksp.core.cache;

import java.io.Serializable;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

public class CacheDataComparator implements Comparator<String[]>, Serializable {
	private static final long serialVersionUID = 1L;
	private int compColumn;

	public CacheDataComparator(int compColumn) {
		this.compColumn = compColumn;
	}

	@Override
	public int compare(String[] o1, String[] o2) {
		try {
			return Integer.parseInt(o1[compColumn]) - Integer.parseInt(o2[compColumn]);
		}
		catch (Exception e) {
			final Collator collator = Collator.getInstance(Locale.forLanguageTag("tr_TR"));
			return collator.compare(o1[compColumn].toUpperCase(), o2[compColumn].toUpperCase());
		}
	}
}
