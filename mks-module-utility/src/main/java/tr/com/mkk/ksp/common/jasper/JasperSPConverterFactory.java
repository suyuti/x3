package tr.com.mkk.ksp.common.jasper;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class JasperSPConverterFactory {
	private static JasperSPConverterFactory instance = new JasperSPConverterFactory();

	private Map<String, JasperSPConverter> cachedConverters = new HashMap<>();

	private JasperSPConverterFactory() {
	}

	public static JasperSPConverterFactory getInstance() {
		return instance;
	}

	public JasperSPConverter getJasperSPConverter(String jrxmlFilePath) throws Exception {
		JasperSPConverter jasperConverter = cachedConverters.get(jrxmlFilePath);
		if (null == jasperConverter) {
			synchronized (cachedConverters) {
				jasperConverter = new JasperSPConverter(jrxmlFilePath);
				cachedConverters.put(jrxmlFilePath, jasperConverter);
			}
		}
		return jasperConverter;
	}
	
	public JasperSPConverter getJasperSPConverter(String jrxmlFilePath, InputStream jrxmlInputStream) throws Exception {
		JasperSPConverter jasperConverter = cachedConverters.get(jrxmlFilePath);
		if (null == jasperConverter) {
			synchronized (cachedConverters) {
				jasperConverter = new JasperSPConverter(jrxmlInputStream);
				cachedConverters.put(jrxmlFilePath, jasperConverter);
			}
		}
		return jasperConverter;
	}

	public void refresh() {
		cachedConverters.clear();
	}

}