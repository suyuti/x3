package tr.com.mkk.dao.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.SQLException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import javax.persistence.Table;
import javax.sql.rowset.serial.SerialBlob;
import javax.sql.rowset.serial.SerialClob;

import org.hibernate.Hibernate;
import org.hibernate.HibernateException;
import org.hibernate.MultiIdentifierLoadAccess;
import org.hibernate.Session;
import org.hibernate.StatelessSession;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.engine.spi.SessionFactoryImplementor;
import org.hibernate.hql.internal.ast.ASTQueryTranslatorFactory;
import org.hibernate.hql.spi.QueryTranslator;
import org.hibernate.hql.spi.QueryTranslatorFactory;
import org.hibernate.service.ServiceRegistry;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class HibernateUtil {

	private static ConcurrentHashMap<String, SessionFactoryImplementor> sessionFactoryMap = new ConcurrentHashMap<>();

	private static final String FACTORYKEY = "FACTORY";

	private static final String DEFAULT_DATASOURCE = "MKKDS";
	
	private HibernateUtil() {
		
	}

	/**
	 * Do nothing except that letting the class to be loaded and static initializer of the class to be invoked.
	 */
	public static void initialize() {
		initialize("hibernate." + DEFAULT_DATASOURCE + ".cfg.xml", DEFAULT_DATASOURCE);
	}

	public static void initializeWithDataSources(String sources) {
		String[] dataSource = sources.split(",");
		for (int i = 0; i < dataSource.length; i++) {
			try {
				MkkLogger.log(MkkLevel.INFO, "initializeWithDataSources >> :" + dataSource[i]);

				initialize("hibernate." + dataSource[i] + ".cfg.xml", dataSource[i]);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.ERROR, "initializeWithDataSources >> Initial SessionFactory creation failed !! ", e);
			}
		}
	}

	public static String hqlToSqlConverter(String hqlQueryText, String datasource) {
		if (sessionFactoryMap.containsKey(datasource))
			throw new IllegalArgumentException("Couldn't find datasoure: " + datasource);

		SessionFactoryImplementor sessionFactoryImplementor = sessionFactoryMap.get(FACTORYKEY + datasource);

		final QueryTranslatorFactory translatorFactory = new ASTQueryTranslatorFactory();
		final QueryTranslator translator = translatorFactory.createQueryTranslator(hqlQueryText, hqlQueryText, Collections.emptyMap(), sessionFactoryImplementor, null);

		translator.compile(Collections.emptyMap(), false);

		return translator.getSQLString();
	}

	public static void initialize(String configFilePath, String dataSource) {
		ServiceRegistry serviceRegistry;
		Configuration hibernateConfiguration = new Configuration();
		if (null == configFilePath) {
			hibernateConfiguration = hibernateConfiguration.configure();
			serviceRegistry = new StandardServiceRegistryBuilder().configure().build();
		}
		else {
			hibernateConfiguration = hibernateConfiguration.configure(configFilePath);
			serviceRegistry = new StandardServiceRegistryBuilder().configure(configFilePath).build();
		}

		sessionFactoryMap.put(FACTORYKEY + dataSource, (SessionFactoryImplementor) hibernateConfiguration.buildSessionFactory(serviceRegistry));
	}

	public static Session getSession() throws DaoException {
		try {
			return sessionFactoryMap.get(FACTORYKEY + DEFAULT_DATASOURCE).getCurrentSession();
		}
		catch (HibernateException e) {
			throw new DaoException(e);
		}
	}
	
	public static StatelessSession getStatelessSession() throws DaoException {
		try {
			return sessionFactoryMap.get(FACTORYKEY + DEFAULT_DATASOURCE).openStatelessSession();
		}
		catch (HibernateException e) {
			throw new DaoException(e);
		}
	}
	
	public static void closeStatelessSession(StatelessSession session) {
		try {
			if (session != null)
				session.close();
		}
		catch (HibernateException e) {
			MkkLogger.log(MkkLevel.WARN, "StatelessSession was not closed.", e);
		}
	}

	public static Session getSession(String dataSource) throws DaoException {
		try {
			return sessionFactoryMap.get(FACTORYKEY + dataSource).getCurrentSession();
		}
		catch (HibernateException e) {
			throw new DaoException(e);
		}
	}
	
	public static StatelessSession getStatelessSession(String dataSource) throws DaoException {
		try {
			return sessionFactoryMap.get(FACTORYKEY + dataSource).openStatelessSession();
		}
		catch (HibernateException e) {
			throw new DaoException(e);
		}
	}

	public static void closeIterator(Iterator<?> iterator) {
		try {
			if (iterator != null)
				Hibernate.close(iterator);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured while closing iterator", e);
		}
	}

	public static String sequenceGenerator(String sequence) throws DaoException {
		return String.valueOf(getSession().createSQLQuery("select " + sequence + ".NEXTVAL from dual").uniqueResult());
	}
	
	public static BigDecimal getSequenceValue(String sequenceName) throws DaoException {
		return (BigDecimal) getSession().createSQLQuery("select " + sequenceName + ".NEXTVAL from dual").uniqueResult();
	}
	
	public static <T> List<T> getAll(Class<T> entityClazz, List<String> identifierList) throws DaoException {
		MultiIdentifierLoadAccess<T> multiLoadAccess = getSession().byMultipleIds(entityClazz);
		return multiLoadAccess.multiLoad(identifierList);
	}
	
	public static String clobToString(Clob data) throws DaoException {
		StringBuilder result = new StringBuilder();
		if (data != null) {
			int read = 0;
			char[] buffer = new char[1024];

			try (Reader reader = data.getCharacterStream();) {
				while ((read = reader.read(buffer)) != -1) {
					result.append(buffer, 0, read);
				}
			}
			catch (SQLException | IOException ex) {
				throw new DaoException(ex);
			}
		}

		return result.toString();
	}

	public static Clob stringToClob(String data) throws DaoException {
		if (data == null)
			return null;
		
		Clob clob = null;
		try {
			clob = new SerialClob(data.toCharArray());
		}
		catch (Exception e) {
			throw new DaoException(e);
		}
		return clob;
	}

	public static Blob byteToBlob(byte[] array) throws DaoException {
		if (array == null)
			return null;

		Blob blob = null;
		try {
			blob = new SerialBlob(array);
		}
		catch (Exception e) {
			throw new DaoException(e);
		}
		
		return blob;
	}

	public static Blob objectToBlob(Object obj) throws IOException, DaoException {
		try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);) {

			objectOutputStream.writeObject(obj);
			return byteToBlob(byteArrayOutputStream.toByteArray());
		}
	}

	public static Object blobToObject(Blob blob) throws IOException, SQLException, ClassNotFoundException {
		try (ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob.getBytes(1, (int) blob.length()));
		        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);) {

			return objectInputStream.readObject();
		}
	}

	public static void evict(Object obj) {
		try {
			Session session = HibernateUtil.getSession();
			if (obj != null)
				session.evict(obj);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Non-entity object instance passed to evict", e);
		}
	}

	public static void evict(Object obj, Session session) {
		try {
			if (obj != null)
				session.evict(obj);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Non-entity object instance passed to evict", e);
		}
	}

	public static String getTableName(Class<?> entityClass) {
		try {
			return entityClass.getAnnotation(Table.class).name();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured when getting table name of entity : " + entityClass.getName(), e);
		}

		return null;
	}
}