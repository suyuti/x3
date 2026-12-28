package tr.com.mkk.ksp.common.generator;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQUENCE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQUENCE_NO;

import java.math.BigDecimal;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Common)
public class SequenceGenerator {
	/**
	 * İlgili sequence in bir sonraki değerini döner
	 * 
	 * @param spIn (SEQUENCE_NAME)
	 * @return (SEQUENCE_NO)
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_SEQUENCE_GENERATOR)
	public SP generator(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			BigDecimal sequenceValue = HibernateUtil.getSequenceValue(spIn.getAsString(PARAM_KEY_SEQUENCE_NAME));
			spOut.put(PARAM_KEY_SEQUENCE_NO, sequenceValue);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * İlgili sequence in bir sonraki değerini dönen COMMON_GET_SEQUENCE_VALUE servisi çağırmaktadır
	 * 
	 * CAST Bulguları için kullanılmaktadır.
	 * 
	 * @param sequenceName
	 * @return
	 * @throws KSPException
	 */
	public static BigDecimal getNextValue(String sequenceName) throws KSPException {
		SP entitySP = new SP();
		entitySP.setServiceName(MksServiceEnum.SERVICE_SEQUENCE_GENERATOR);
		entitySP.put(PARAM_KEY_SEQUENCE_NAME, sequenceName);
		return ServiceExecuter.execute(entitySP).get(PARAM_KEY_SEQUENCE_NO).toBigDecimal();
	}
	
	/**
	 * İlgili sequence in bir sonraki string değerini dönen COMMON_GET_SEQUENCE_VALUE servisi çağırmaktadır
	 * 
	 * CAST Bulguları için kullanılmaktadır.
	 * 
	 * @param sequenceName
	 * @return
	 * @throws KSPException
	 */
	public static String getNextStringValue(String sequenceName) throws KSPException {
		SP entitySP = new SP();
		entitySP.setServiceName(MksServiceEnum.SERVICE_SEQUENCE_GENERATOR);
		entitySP.put(PARAM_KEY_SEQUENCE_NAME, sequenceName);
		return ServiceExecuter.execute(entitySP).get(PARAM_KEY_SEQUENCE_NO).toString();
	}

}