package tr.com.mkk.dao.util;

import java.io.Serializable;
import java.util.Properties;
import java.util.UUID;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.MappingException;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.Configurable;
import org.hibernate.id.IdentifierGenerator;
import org.hibernate.id.UUIDGenerationStrategy;
import org.hibernate.id.uuid.StandardRandomStrategy;
import org.hibernate.internal.CoreMessageLogger;
import org.hibernate.internal.util.ReflectHelper;
import org.hibernate.service.ServiceRegistry;
import org.hibernate.type.Type;
import org.hibernate.type.descriptor.java.UUIDTypeDescriptor;
import org.jboss.logging.Logger;

/**
 * An {@link IdentifierGenerator} which generates {@link UUID} values using a pluggable {@link UUIDGenerationStrategy generation strategy}. The values this generator can return include {@link UUID},
 * {@link String} and byte[16]
 * <p/>
 * Supports 2 config parameters:
 * <ul>
 * <li>{@link #UUID_GEN_STRATEGY} - names the {@link UUIDGenerationStrategy} instance to use</li>
 * <li>{@link #UUID_GEN_STRATEGY_CLASS} - names the {@link UUIDGenerationStrategy} class to use</li>
 * </ul>
 * <p/>
 * Currently there are 2 standard implementations of {@link UUIDGenerationStrategy}:
 * <ul>
 * <li>{@link StandardRandomStrategy} (the default, if none specified)</li>
 * <li>{@link org.hibernate.id.uuid.CustomVersionOneStrategy}</li>
 * </ul>
 *
 * @author Steve Ebersole
 */
public class HibernateUUIDGenerator implements IdentifierGenerator, Configurable {
	public static final String UUID_GEN_STRATEGY = "uuid_gen_strategy";
	public static final String UUID_GEN_STRATEGY_CLASS = "uuid_gen_strategy_class";

	private static final CoreMessageLogger LOG = Logger.getMessageLogger(CoreMessageLogger.class, HibernateUUIDGenerator.class.getName());

	private UUIDGenerationStrategy strategy;
	private UUIDTypeDescriptor.ValueTransformer valueTransformer;

	public static HibernateUUIDGenerator buildSessionFactoryUniqueIdentifierGenerator() {
		final HibernateUUIDGenerator generator = new HibernateUUIDGenerator();
		generator.strategy = StandardRandomStrategy.INSTANCE;
		generator.valueTransformer = UUIDTypeDescriptor.ToStringTransformer.INSTANCE;
		return generator;
	}

	@Override
	public void configure(Type type, Properties params, ServiceRegistry serviceRegistry) throws MappingException {
		// check first for the strategy instance
		strategy = (UUIDGenerationStrategy) params.get(UUID_GEN_STRATEGY);
		if (strategy == null) {
			// next check for the strategy class
			final String strategyClassName = params.getProperty(UUID_GEN_STRATEGY_CLASS);
			if (strategyClassName != null) {
				try {
					final Class strategyClass = ReflectHelper.classForName(strategyClassName);
					try {
						strategy = (UUIDGenerationStrategy) strategyClass.newInstance();
					}
					catch (Exception ignore) {
						LOG.unableToInstantiateUuidGenerationStrategy(ignore);
					}
				}
				catch (ClassNotFoundException ignore) {
					LOG.unableToLocateUuidGenerationStrategy(strategyClassName);
				}
			}
		}
		if (strategy == null) {
			// lastly use the standard random generator
			strategy = StandardRandomStrategy.INSTANCE;
		}

		if (UUID.class.isAssignableFrom(type.getReturnedClass())) {
			valueTransformer = UUIDTypeDescriptor.PassThroughTransformer.INSTANCE;
		}
		else if (String.class.isAssignableFrom(type.getReturnedClass())) {
			valueTransformer = UUIDTypeDescriptor.ToStringTransformer.INSTANCE;
		}
		else if (byte[].class.isAssignableFrom(type.getReturnedClass())) {
			valueTransformer = UUIDTypeDescriptor.ToBytesTransformer.INSTANCE;
		}
		else {
			throw new HibernateException("Unanticipated return type [" + type.getReturnedClass().getName() + "] for UUID conversion");
		}
	}

	/**
	 * Custom generate method for MKS databases
	 */
	@Override
	public Serializable generate(SharedSessionContractImplementor session, Object object) throws HibernateException {
		return StringUtils.remove(valueTransformer.transform(strategy.generateUUID(session)).toString(), "-");
	}
}
