package tr.com.mkk.ksp.core.conf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Properties;

import org.igfay.jfig.JFig;
import org.igfay.jfig.JFigException;
import org.igfay.jfig.JFigIF;
import org.igfay.jfig.JFigLocator;

import tr.com.mkk.ksp.core.conf.bean.SmtpConf;
import tr.com.mkk.ksp.core.util.Tools;

public final class ConfigurationFacade {

	private JFigIF confBase;
	private static ConfigurationFacade instance;
	private static final String confFileName = "ksp_config.xml";
	private SmtpConf smtpConf;

	/**
	 * Loads the given configuration file found in classpath
	 * 
	 * @throws JFigException
	 */
	public ConfigurationFacade(final JFigIF confBase) {
		if (null == confBase) {
			JFigLocator jl = new JFigLocator(confFileName);
			try {
				JFig.initialize(jl);
			}
			catch (Exception e) {
				throw new ConfigurationException("--------------JFig initialization failed!!!-----------------");
			}
			this.confBase = JFig.getInstance();
		}
	}

	public static void load(ConfigurationFacade facade) {
		instance = facade;
	}

	public JFigIF getConfigurationBase() {
		return this.confBase;
	}

	/**
	 * Returns ConfigurationFacade instance. If facade has not been created and
	 * loaded before, facade using is created by the confFileName static
	 * parameter.
	 * 
	 * @throws JFigException
	 */
	public static ConfigurationFacade getInstance() {
		if (instance == null) {
			ConfigurationFacade.load(new ConfigurationFacade(null));
		}
		return instance;
	}

	public String getXMLAsString() {
		return confBase.toString();
	}

	public String getProperty(String key) {
		return getAllProperties().getProperty(key);
	}

	public String getProperty(String key, String defaultValue) {
		return getProperty(key, defaultValue, null);
	}

	public String getProperty(String key, String defaultValue, String categoryName) {
		String result = defaultValue;
		if (categoryName == null) {
			if (getAllProperties().containsKey(key))
				result = getAllProperties().getProperty(key);
		}
		else if (getProperties(categoryName).containsKey(key))
			result = getProperties(categoryName).getProperty(key);

		return result;
	}

	public boolean getBooleanProperty(String key, boolean defaultValue) {
		return getBooleanProperty(key, defaultValue, null);
	}

	public boolean getBooleanProperty(String key, boolean defaultValue, String categoryName) {
		if (getProperties(categoryName).containsKey(key))
			return Boolean.valueOf(getProperties(categoryName).getProperty(key)).booleanValue();
		else
			return defaultValue;
	}

	public int getIntProperty(String key, int defaultValue) {
		return getIntProperty(key, defaultValue, null);
	}

	public int getIntProperty(String key, int defaultValue, String categoryName) {
		int result = defaultValue;
		if (categoryName == null) {
			if (getAllProperties().containsKey(key))
				result = Integer.parseInt(getProperty(key));
		}
		else {
			if (getProperties(categoryName).containsKey(key))
				result = Integer.parseInt(getProperties(categoryName).getProperty(key));
		}
		return result;
	}

	public SmtpConf getSmtpConf() {
		if (null == smtpConf) {
			loadSmtpConf();
		}
		return smtpConf;
	}

	private void loadSmtpConf() {
		String categoryName = "smtp";

		checkCategory(categoryName);
		smtpConf = new SmtpConf();
		ConfigurationBeanMapper.mapBean(smtpConf, getCategory(categoryName));
		// Decrypt password
		smtpConf.setPassword(Tools.decryptData(smtpConf.getPassword(), getInstance().getProperty("generalParamKey")));
	}

	public String[] getArray(String key) {
		return getAllProperties().getProperty(key).split(",");
	}

	public Properties getCategory(String categoryName) {
		return confBase.getSectionAsProperties(categoryName);
	}

	public boolean containsCategory(String categoryName) {
		return !confBase.getSectionAsProperties(categoryName).isEmpty();
	}

	public Properties getAllProperties() {
		Properties prop = new Properties();
		Iterator iterator = confBase.getConfigDictionary().getSectionIterator();
		String section = "";
		while (iterator.hasNext()) {
			section = (String) iterator.next();
			prop.putAll(confBase.getSection(section));
		}
		return prop;
	}

	public Properties getProperties(String section) {
		return confBase.getSectionAsProperties(section);
	}

	public void checkCategory(String categoryName) {
		if (!containsCategory(categoryName))
			throw new ConfigurationException("No '" + categoryName + "' category found in 'config.xml'");
		else
			return;
	}

	public void resetConfiguration() {
		confBase = null;
	}

	public ArrayList<String> getAllSections() {
		ArrayList<String> list = new ArrayList<String>();
		Iterator iterator = confBase.getConfigDictionary().getSectionIterator();
		while (iterator.hasNext())
			list.add((String) iterator.next());

		return list;
	}

	public Properties getAllPropertiesForSection(String section) {
		Properties prop = new Properties();
		prop.putAll(confBase.getSection(section));

		return prop;
	}

	public void setPropValue(String section, String propKey, String propValue) {
		confBase.setValue(section, propKey, propValue);
	}

	public void removePropValue(String section, String propKey) {
		confBase.removeEntry(section, propKey);
	}

	public void loadEntities() {
		loadSmtpConf();
	}

}