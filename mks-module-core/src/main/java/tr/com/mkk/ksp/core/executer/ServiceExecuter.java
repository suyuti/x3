package tr.com.mkk.ksp.core.executer;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.rmi.RemoteException;
import java.util.Map;

import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.apache.commons.lang3.StringUtils;

import com.google.gson.Gson;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.MksServiceContent;
import tr.com.mkk.ksp.common.base.MksServiceRepository;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.bean.ExternalBeanRemote;
import tr.com.mkk.ksp.core.bean.IVRBeanRemote;
import tr.com.mkk.ksp.core.bean.JMSBeanRemote;
import tr.com.mkk.ksp.core.bean.KSPBatchBeanRemote;
import tr.com.mkk.ksp.core.bean.KSPBeanRemote;
import tr.com.mkk.ksp.core.bean.KSPLongBeanRemote;
import tr.com.mkk.ksp.core.bean.OIBeanRemote;
import tr.com.mkk.ksp.core.bean.ReportBeanRemote;
import tr.com.mkk.ksp.core.bean.TVSBeanRemote;
import tr.com.mkk.ksp.core.bean.TuribBeanRemote;
import tr.com.mkk.ksp.core.cache.ServiceCacheOperations;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.ConcurrentLogUtils;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Service execution
 **/
public class ServiceExecuter {

	private static KSPBeanRemote kspBean;
	private static TVSBeanRemote tvsBean;
	private static KSPBatchBeanRemote kspBatchBean;
	private static OIBeanRemote oiBean;
	private static TuribBeanRemote turibBean;
	private static ReportBeanRemote reportBean;
	private static JMSBeanRemote jmsBean;
	private static ExternalBeanRemote externalBean;
	private static IVRBeanRemote ivrBean;
	private static KSPLongBeanRemote kspLongBean;
	private static final Class<?>[] SERVICE_FUNCTION_PARAMETER_TYPES = { SP.class };

	private static final String EXEC_BEAN_NAME = "EXEC_BEAN_NAME";
	private static final String BEAN_NAME_KSP = "KSPBean";
	private static final String BEAN_NAME_TVS = "TVSBean";
	private static final String BEAN_NAME_KSP_BATCH = "KSPBatchBean";
	private static final String BEAN_NAME_OI = "OIBean";
	private static final String BEAN_NAME_TURIB = "TuribBean";
	private static final String BEAN_NAME_REPORT = "ReportBean";
	private static final String BEAN_NAME_EXTERNAL = "ExternalBean";
	private static final String BEAN_NAME_IVR = "IVRBean";
	private static final String BEAN_NAME_LONG = "KSPLongBean";


	static {
		try {
			initialize();
		}
		catch (Throwable e) {
			MkkLogger.log(MkkLevel.FATAL, null, e);
			throw new RuntimeException("ServiceExecuter could not be initialized.");
		}
	}

	private static void initialize() throws Exception {
		initializeKSPBean();
		initializeTVSBean();
		initializeKSPBatchBean();
		initializeOIBean();
		initializeTuribBean();
		initializeReportBean();
		initializeJMSBean();
		initializeExternalBean();
		initializeIVRBean();
		initializeKSPLongBean();
	}

	private static void initializeKSPBean() throws Exception {
		try {
			InitialContext ic = new InitialContext();
			kspBean = (KSPBeanRemote) ic.lookup("java:global/mks/mks-module-core/KSPBean!" + KSPBeanRemote.class.getName());
			MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: KSPBean initializing with [java:global/mks/mks-module-core/KSPBean!]");
		}
		catch (NamingException e) {
			try {
				InitialContext ic = new InitialContext();
				kspBean = (KSPBeanRemote) ic.lookup("java:global/mks_ear_ear/mks-module-core/KSPBean!" + KSPBeanRemote.class.getName());
				MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: KSPBean initializing with [java:global/mks_ear_ear/mks-module-core/KSPBean!]");
			}
			catch (NamingException e2) {
				ExceptionHandler.throwException(e2);
			}

		}
		MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: KSPBean initialized");
	}

	private static void initializeKSPBatchBean() throws Exception {
		try {
			InitialContext ic = new InitialContext();
			kspBatchBean = (KSPBatchBeanRemote) ic.lookup("java:global/mks/mks-module-core/KSPBatchBean!" + KSPBatchBeanRemote.class.getName());
			MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: KSPBatchBean initializing with [java:global/mks/mks-module-core/KSPBatchBean!]");
		}
		catch (NamingException e) {
			MkkLogger.log(MkkLevel.WARN, "ServiceExecuter: KSPBatchBean initializing first try is failed. Error : " + e.getMessage());
			try {
				InitialContext ic = new InitialContext();
				kspBatchBean = (KSPBatchBeanRemote) ic.lookup("java:global/mks_ear_ear/mks-module-core/KSPBatchBean!" + KSPBatchBeanRemote.class.getName());
				MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: KSPBatchBean initializing with [java:global/mks_ear_ear/mks-module-core/KSPBatchBean!]");
			}
			catch (NamingException e2) {
				MkkLogger.log(MkkLevel.WARN, "ServiceExecuter: KSPBatchBean initializing second try is failed. Error : " + e2.getMessage());
				ExceptionHandler.throwException(e2);
			}
		}

		MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: KSPBatchBean initialized");
	}

	private static void initializeTVSBean() throws Exception {
		try {
			InitialContext ic = new InitialContext();
			tvsBean = (TVSBeanRemote) ic.lookup("java:global/mks/mks-module-core/TVSBean!" + TVSBeanRemote.class.getName());
			MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: TVSBean initializing with [java:global/mks/mks-module-core/TVSBean!]");
		}
		catch (NamingException e) {
			MkkLogger.log(MkkLevel.WARN, "ServiceExecuter: TVSBean initializing first try is failed. Error : " + e.getMessage());
			try {
				InitialContext ic = new InitialContext();
				tvsBean = (TVSBeanRemote) ic.lookup("java:global/mks_ear_ear/mks-module-core/TVSBean!" + TVSBeanRemote.class.getName());
				MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: TVSBean initializing with [java:global/mks_ear_ear/mks-module-core/TVSBean!]");
			}
			catch (NamingException e2) {
				MkkLogger.log(MkkLevel.WARN, "ServiceExecuter: TVSBean initializing second try is failed. Error : " + e2.getMessage());
				ExceptionHandler.throwException(e2);
			}
		}

		MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: TVSBean initialized");
	}

	private static void initializeOIBean() throws Exception {
		try {
			InitialContext ic = new InitialContext();
			oiBean = (OIBeanRemote) ic.lookup("java:global/mks/mks-module-core/OIBean!" + OIBeanRemote.class.getName());
			MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: OIBean initializing with [java:global/mks/mks-module-core/OIBean!]");
		}
		catch (NamingException e) {
			try {
				InitialContext ic = new InitialContext();
				oiBean = (OIBeanRemote) ic.lookup("java:global/mks_ear_ear/mks-module-core/OIBean!" + OIBeanRemote.class.getName());
				MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: OIBean initializing with [java:global/mks_ear_ear/mks-module-core/OIBean!]");
			}
			catch (NamingException e2) {
				ExceptionHandler.throwException(e2);
			}

		}
		MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: OIBean initialized");
	}
	
	private static void initializeTuribBean() throws KSPException {
		try {
			InitialContext ic = new InitialContext();
			turibBean = (TuribBeanRemote) ic.lookup("java:global/mks/mks-module-core/TuribBean!" + TuribBeanRemote.class.getName());
			MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: TuribBean initializing with [java:global/mks/mks-module-core/TuribBean!]");
		}
		catch (NamingException e) {
			try {
				InitialContext ic = new InitialContext();
				turibBean = (TuribBeanRemote) ic.lookup("java:global/mks_ear_ear/mks-module-core/TuribBean!" + TuribBeanRemote.class.getName());
				MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: TuribBean initializing with [java:global/mks_ear_ear/mks-module-core/TuribBean!]");
			}
			catch (NamingException e2) {
				ExceptionHandler.throwException(e2);
			}

		}
		MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: TuribBean initialized");
	}	
	
	private static void initializeReportBean() throws Exception {
		try {
			InitialContext ic = new InitialContext();
			reportBean = (ReportBeanRemote) ic.lookup("java:global/mks/mks-module-core/ReportBean!" + ReportBeanRemote.class.getName());
			MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: ReportBean initializing with [java:global/mks/mks-module-core/ReportBean!]");
		}
		catch (NamingException e) {
			try {
				InitialContext ic = new InitialContext();
				reportBean = (ReportBeanRemote) ic.lookup("java:global/mks_ear_ear/mks-module-core/ReportBean!" + ReportBeanRemote.class.getName());
				MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: ReportBean initializing with [java:global/mks_ear_ear/mks-module-core/ReportBean!]");
			}
			catch (NamingException e2) {
				ExceptionHandler.throwException(e2);
			}

		}
		MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: ReportBean initialized");
	}	

	private static void initializeJMSBean() throws Exception {
		try {
			InitialContext ic = new InitialContext();
			jmsBean = (JMSBeanRemote) ic.lookup("java:global/mks/mks-module-core/JMSBean!" + JMSBeanRemote.class.getName());
			MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: JMSBean initializing with [java:global/mks/mks-module-core/JMSBean!]");
		}
		catch (NamingException e) {
			MkkLogger.log(MkkLevel.WARN, "ServiceExecuter: JMSBean initializing first try is failed. Error : " + e.getMessage());
			try {
				InitialContext ic = new InitialContext();
				jmsBean = (JMSBeanRemote) ic.lookup("java:global/mks_ear_ear/mks-module-core/JMSBean!" + JMSBeanRemote.class.getName());
				MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: JMSBean initializing with [java:global/mks_ear_ear/mks-module-core/JMSBean!]");
			}
			catch (NamingException e2) {
				MkkLogger.log(MkkLevel.WARN, "ServiceExecuter: JMSBean initializing second try is failed. Error : " + e2.getMessage());
				ExceptionHandler.throwException(e2);
			}
		}

		MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: JMSBean initialized");
	}

	private static void initializeExternalBean() throws Exception {
		try {
			InitialContext ic = new InitialContext();
			externalBean = (ExternalBeanRemote) ic.lookup("java:global/mks/mks-module-core/ExternalBean!" + ExternalBeanRemote.class.getName());
			MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: ExternalBean initializing with [java:global/mks/mks-module-core/ExternalBean!]");
		}
		catch (NamingException e) {
			MkkLogger.log(MkkLevel.WARN, "ServiceExecuter: ExternalBean initializing first try is failed. Error : " + e.getMessage());
			try {
				InitialContext ic = new InitialContext();
				externalBean = (ExternalBeanRemote) ic.lookup("java:global/mks_ear_ear/mks-module-core/ExternalBean!" + ExternalBeanRemote.class.getName());
				MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: ExternalBean initializing with [java:global/mks_ear_ear/mks-module-core/ExternalBean!]");
			}
			catch (NamingException e2) {
				MkkLogger.log(MkkLevel.WARN, "ServiceExecuter: ExternalBean initializing second try is failed. Error : " + e2.getMessage());
				ExceptionHandler.throwException(e2);
			}
		}

		MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: ExternalBean initialized");
	}

	private static void initializeIVRBean() throws Exception {
		try {
			InitialContext ic = new InitialContext();
			ivrBean = (IVRBeanRemote) ic.lookup("java:global/mks/mks-module-core/IVRBean!" + IVRBeanRemote.class.getName());
			MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: IVRBean initializing with [java:global/mks/mks-module-core/IVRBean!]");
		}
		catch (NamingException e) {
			MkkLogger.log(MkkLevel.WARN, "ServiceExecuter: IVRBean initializing first try is failed. Error : " + e.getMessage());
			try {
				InitialContext ic = new InitialContext();
				ivrBean = (IVRBeanRemote) ic.lookup("java:global/mks_ear_ear/mks-module-core/IVRBean!" + IVRBeanRemote.class.getName());
				MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: IVRBean initializing with [java:global/mks_ear_ear/mks-module-core/IVRBean!]");
			}
			catch (NamingException e2) {
				MkkLogger.log(MkkLevel.WARN, "ServiceExecuter: IVRBean initializing second try is failed. Error : " + e2.getMessage());
				ExceptionHandler.throwException(e2);
			}
		}

		MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: IVRBean initialized");
	}
	
	private static void initializeKSPLongBean() throws Exception {
		try {
			InitialContext ic = new InitialContext();
			kspLongBean = (KSPLongBeanRemote) ic.lookup("java:global/mks/mks-module-core/KSPLongBean!" + KSPLongBeanRemote.class.getName());
			MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: KSPLongBean initializing with [java:global/mks/mks-module-core/KSPLongBean!]");
		}
		catch (NamingException e) {
			MkkLogger.log(MkkLevel.WARN, "ServiceExecuter: KSPLongBean initializing first try is failed. Error : " + e.getMessage());
			try {
				InitialContext ic = new InitialContext();
				kspLongBean = (KSPLongBeanRemote) ic.lookup("java:global/mks_ear_ear/mks-module-core/KSPLongBean!" + KSPLongBeanRemote.class.getName());
				MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: KSPLongBean initializing with [java:global/mks_ear_ear/mks-module-core/KSPLongBean!]");
			}
			catch (NamingException e2) {
				MkkLogger.log(MkkLevel.WARN, "ServiceExecuter: KSPLongBean initializing second try is failed. Error : " + e2.getMessage());
				ExceptionHandler.throwException(e2);
			}
		}

		MkkLogger.log(MkkLevel.INFO, "ServiceExecuter: KSPLongBean initialized");
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by KSPBean.
	 */
	public static SP executeInNewTx(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		SP oSP = null;
		try {
			sp.put(EXEC_BEAN_NAME, BEAN_NAME_KSP);
			oSP = kspBean.executeRequireNewTx(sp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		// Manage the exceptions in the service side
		if (null != oSP && "ERROR".equals(oSP.getServiceName())) {
			RemoteException ex = new RemoteException(oSP.getAsString("ERROR_STACK_TRACE"));
			KSPException kspe;
			if (oSP.existsKey("ERROR_HAS_DYNAMIC_MESSAGE"))
				kspe = new KSPException(oSP.getAsString("ERROR_CODE"), oSP.getAsString("ERROR_TEXT"), ex, oSP.get("ERROR_HAS_DYNAMIC_MESSAGE").toBoolean());
			else
				kspe = new KSPException(oSP.getAsString("ERROR_CODE"), oSP.getAsString("ERROR_TEXT"), ex);

			kspe.setMustBeRecovered(oSP.get("ERROR_MUST_BE_RECOREVED").toBoolean());
			kspe.setExceptionHasLogged(oSP.get("ERROR_IS_EXCEPTION_LOGGED").toBoolean());
			throw kspe;
		}
		return oSP;
	}

	/**
	 * Executes the service in the same transaction space. The service execution is based on Java reflection. Before the service execution, the validator is executed and watched for an exception. The
	 * service execution generates a performance log when performance logging is active.
	 * 
	 * @param sp
	 * @return
	 * @throws KSPException
	 */
	public static SP execute(SP sp) throws KSPException {
		long startTime, elapsedTime;
		String serviceName = sp.getServiceName();// get the service name
		MksServiceContent mksServiceContent = MksServiceRepository.getService(serviceName);
		startTime = System.currentTimeMillis();

		boolean generatedInThisExecution = false;
		String generatedId = ConcurrentLogUtils.getCurrentTransactionId();
		if (generatedId.equals("")) {
			generatedId = ConcurrentLogUtils.generateAndAttachTransactionId(sp);
			generatedInThisExecution = true;
		}

		if (mksServiceContent == null) { // check if service is defined
			throw new KSPException("SYS0", "Unknown Service Name:" + serviceName);
		}

		if (mksServiceContent.getMethodName() == null) { // try to get the "static" method
			throw (new KSPException("SYS0", "Method " + mksServiceContent.getClassName() + "."
					+ mksServiceContent.getMethodName() + "() not found for service "
					+ serviceName));
		}

		if (mksServiceContent.isLogging()) {
			MkkLogger.log(MkkLevel.INFO,
					"{" + generatedId + "} id, {" + serviceName + "} isimli islem " + " {" + new Gson().toJson(sp.convertSPToHasMap(), Map.class) + " } parametreleri ile calistiriliyor.");
		}

		// make the validation
		if (StringUtils.isNotBlank(mksServiceContent.getValidatorMethod())) {
			Object[] params = { sp };
			try {
				if (Modifier.isStatic(Class.forName(mksServiceContent.getClassName())
				        .getDeclaredMethod(mksServiceContent.getValidatorMethod(), SERVICE_FUNCTION_PARAMETER_TYPES)
						.getModifiers())) {
					Class.forName(mksServiceContent.getClassName())
					        .getDeclaredMethod(mksServiceContent.getValidatorMethod(), SERVICE_FUNCTION_PARAMETER_TYPES)
							.invoke(Class.forName(mksServiceContent.getClassName()), params);
				}
				else {
					Class<?> clazz = Class.forName(mksServiceContent.getClassName());
					Class.forName(mksServiceContent.getClassName())
					        .getDeclaredMethod(mksServiceContent.getValidatorMethod(), SERVICE_FUNCTION_PARAMETER_TYPES)
							.invoke(clazz.newInstance(), params);
				}
			}
			catch (InvocationTargetException e) {
				if (KSPException.class.isInstance(e.getTargetException())) {
					ExceptionHandler.throwException((KSPException) e.getTargetException());
				}
				else {
					throw (new KSPException(e.getTargetException()));
				}
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
		}

		// make the actual call
		SP result = null;
		Object[] params = { sp };
		String inputParamKey;
		String inputParamValue;
		try {
			if (mksServiceContent.isCacheable() && sp.existsAndNotBlank(mksServiceContent.getCacheParamKey())) {
				inputParamKey = mksServiceContent.getCacheParamKey();
				inputParamValue = sp.getAsString(mksServiceContent.getCacheParamKey());

				// Get result from cache
				result = ServiceCacheOperations.getServiceResult(serviceName, inputParamKey, inputParamValue);

				// If result not exists execute service and put the cache
				if (result == null) {
					result = getServiceResult(mksServiceContent, params);
					ServiceCacheOperations.putServiceResult(serviceName, inputParamKey, inputParamValue, result);
				}
			}
			else {
				result = getServiceResult(mksServiceContent, params);
			}

			if (mksServiceContent.isLogging())
				MkkLogger.log(MkkLevel.INFO, "{" + generatedId + "} id, {" + serviceName + "} isimli islem " + " {" +  new Gson().toJson(result.convertSPToHasMap(), Map.class)  + " } parametreleri ile sonuclandi.");

		}
		catch (InvocationTargetException e) {
			ExceptionHandler.throwException(e.getTargetException());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			elapsedTime = System.currentTimeMillis() - startTime;
			MkkLogger.log(MkkLevel.INFO, "{" + generatedId + "} id, {" + serviceName + "} isimli islem " + elapsedTime + " ms surede tamamlandi. Bean: " + sp.getAsStringNotFound(EXEC_BEAN_NAME));

			if (generatedInThisExecution)
				MkkLogger.removeMDC(ConcurrentLogUtils.CORE_TRANSACTION_ID_MDC_KEY);
		}

		return result;
	}

	private static SP getServiceResult(MksServiceContent mksServiceContent, Object[] params)
			throws NoSuchMethodException, ClassNotFoundException, IllegalAccessException, InvocationTargetException, InstantiationException {
		SP result;
		if (Modifier.isStatic(Class.forName(mksServiceContent.getClassName())
		        .getDeclaredMethod(mksServiceContent.getMethodName(), SERVICE_FUNCTION_PARAMETER_TYPES)
				.getModifiers())) {
			result = (SP) Class.forName(mksServiceContent.getClassName())
			        .getDeclaredMethod(mksServiceContent.getMethodName(), SERVICE_FUNCTION_PARAMETER_TYPES)
					.invoke(Class.forName(mksServiceContent.getClassName()), params);
		}
		else {
			Class<?> clazz = Class.forName(mksServiceContent.getClassName());
			result = (SP) Class.forName(mksServiceContent.getClassName())
			        .getDeclaredMethod(mksServiceContent.getMethodName(), SERVICE_FUNCTION_PARAMETER_TYPES)
					.invoke(clazz.newInstance(), params);
		}

		return result;
	}

	/**
	 * Sends SP to queue in new tx
	 * 
	 */
	public static SP executeInQueueNewTx(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		SP oSP = null;
		try {
			sp.put(EXEC_BEAN_NAME, BEAN_NAME_KSP);
			oSP = jmsBean.executeInQueueNewTx(sp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		// Manage the exceptions in the service side
		if (null != oSP && "ERROR".equals(oSP.getServiceName())) {
			RemoteException ex = new RemoteException(oSP.getAsString("ERROR_STACK_TRACE"));
			KSPException kspe;
			if (oSP.existsKey("ERROR_HAS_DYNAMIC_MESSAGE"))
				kspe = new KSPException(oSP.getAsString("ERROR_CODE"), oSP.getAsString("ERROR_TEXT"), ex, oSP.get("ERROR_HAS_DYNAMIC_MESSAGE").toBoolean());
			else
				kspe = new KSPException(oSP.getAsString("ERROR_CODE"), oSP.getAsString("ERROR_TEXT"), ex);

			kspe.setMustBeRecovered(oSP.get("ERROR_MUST_BE_RECOREVED").toBoolean());
			kspe.setExceptionHasLogged(oSP.get("ERROR_IS_EXCEPTION_LOGGED").toBoolean());
			throw kspe;
		}
		return oSP;
	}

	/**
	 * Sends SP and queueName in executeInQueueNewTx
	 * 
	 */
	public static SP executeInQueueNewTx(SP sp, String queueName) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		SP oSP = null;
		try {
			sp.put(EXEC_BEAN_NAME, BEAN_NAME_KSP);
			sp.put("SERVICE_QUEUE_NAME", queueName);
			oSP = jmsBean.executeInQueueNewTx(sp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		// Manage the exceptions in the service side
		if (null != oSP && "ERROR".equals(oSP.getServiceName())) {
			RemoteException ex = new RemoteException(oSP.getAsString("ERROR_STACK_TRACE"));
			KSPException kspe;
			if (oSP.existsKey("ERROR_HAS_DYNAMIC_MESSAGE"))
				kspe = new KSPException(oSP.getAsString("ERROR_CODE"), oSP.getAsString("ERROR_TEXT"), ex, oSP.get("ERROR_HAS_DYNAMIC_MESSAGE").toBoolean());
			else
				kspe = new KSPException(oSP.getAsString("ERROR_CODE"), oSP.getAsString("ERROR_TEXT"), ex);

			kspe.setMustBeRecovered(oSP.get("ERROR_MUST_BE_RECOREVED").toBoolean());
			kspe.setExceptionHasLogged(oSP.get("ERROR_IS_EXCEPTION_LOGGED").toBoolean());
			throw kspe;
		}
		return oSP;
	}

	/**
	 * Sends SP to specified queue in same tx
	 * 
	 */
	public static SP executeInQueue(SP spin) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(spin);
		SP oSP = null;
		try {
			spin.put(EXEC_BEAN_NAME, BEAN_NAME_KSP);
			oSP = jmsBean.executeInQueue(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		// Manage the exceptions in the service side
		if (null != oSP && "ERROR".equals(oSP.getServiceName())) {
			RemoteException ex = new RemoteException(oSP.getAsString("ERROR_STACK_TRACE"));
			KSPException kspe;
			if (oSP.existsKey("ERROR_HAS_DYNAMIC_MESSAGE"))
				kspe = new KSPException(oSP.getAsString("ERROR_CODE"), oSP.getAsString("ERROR_TEXT"), ex, oSP.get("ERROR_HAS_DYNAMIC_MESSAGE").toBoolean());
			else
				kspe = new KSPException(oSP.getAsString("ERROR_CODE"), oSP.getAsString("ERROR_TEXT"), ex);

			kspe.setMustBeRecovered(oSP.get("ERROR_MUST_BE_RECOREVED").toBoolean());
			kspe.setExceptionHasLogged(oSP.get("ERROR_IS_EXCEPTION_LOGGED").toBoolean());
			throw kspe;
		}
		return oSP;
	}

	/**
	 * Sends SP to specified queue in same tx
	 * 
	 */
	public static SP executeInQueue(SP spin, String queueName) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(spin);
		SP oSP = null;
		try {
			spin.put("SERVICE_QUEUE_NAME", queueName);
			spin.put(EXEC_BEAN_NAME, BEAN_NAME_KSP);
			oSP = jmsBean.executeInQueue(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		// Manage the exceptions in the service side
		if (null != oSP && "ERROR".equals(oSP.getServiceName())) {
			RemoteException ex = new RemoteException(oSP.getAsString("ERROR_STACK_TRACE"));
			KSPException kspe;
			if (oSP.existsKey("ERROR_HAS_DYNAMIC_MESSAGE"))
				kspe = new KSPException(oSP.getAsString("ERROR_CODE"), oSP.getAsString("ERROR_TEXT"), ex, oSP.get("ERROR_HAS_DYNAMIC_MESSAGE").toBoolean());
			else
				kspe = new KSPException(oSP.getAsString("ERROR_CODE"), oSP.getAsString("ERROR_TEXT"), ex);

			kspe.setMustBeRecovered(oSP.get("ERROR_MUST_BE_RECOREVED").toBoolean());
			kspe.setExceptionHasLogged(oSP.get("ERROR_IS_EXCEPTION_LOGGED").toBoolean());
			throw kspe;
		}
		return oSP;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by KSPBatchBean.
	 */
	public static SP executeBatchInNewTx(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_KSP_BATCH);
		SP spOut = kspBatchBean.executeRequireNewTx(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by KSPBatchBean.
	 */
	public static SP executeBatchInQueue(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_KSP_BATCH);
		SP spOut = kspBatchBean.executeInQueue(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by KSPBatchBean.
	 */
	public static SP executeBatchInQueueNewTx(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_KSP_BATCH);
		SP spOut = kspBatchBean.executeInQueueNewTx(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by KSPBatchBean.
	 */
	public static SP executeBatchInQueue(SP sp, String queueName) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);

		sp.put(EXEC_BEAN_NAME, BEAN_NAME_KSP_BATCH);
		sp.put("SERVICE_QUEUE_NAME", queueName);
		SP spOut = kspBatchBean.executeInQueue(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by KSPBatchBean.
	 */
	public static SP executeBatchInQueueNewTx(SP sp, String queueName) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);

		sp.put(EXEC_BEAN_NAME, BEAN_NAME_KSP_BATCH);
		sp.put("SERVICE_QUEUE_NAME", queueName);
		SP spOut = kspBatchBean.executeInQueueNewTx(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by KSPBatchBean.
	 */
	public static SP executeTVSInNewTx(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_TVS);
		SP spOut = tvsBean.executeRequireNewTx(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by TVSBean.
	 */
	public static SP executeTVSInQueue(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_TVS);
		SP spOut = tvsBean.executeInQueue(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by TVSBean.
	 */
	public static SP executeTVSInQueueNewTx(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_TVS);
		SP spOut = tvsBean.executeInQueueNewTx(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by TVSBean.
	 */
	public static SP executeTVSInQueue(SP sp, String queueName) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_TVS);
		sp.put("SERVICE_QUEUE_NAME", queueName);
		SP spOut = tvsBean.executeInQueue(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by TVSBean.
	 */
	public static SP executeTVSInQueueNewTx(SP sp, String queueName) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_TVS);
		sp.put("SERVICE_QUEUE_NAME", queueName);
		SP spOut = tvsBean.executeInQueueNewTx(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by OIBean.
	 */
	public static SP executeOIInNewTx(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_OI);
		SP spOut = oiBean.executeRequireNewTx(sp);

		checkError(spOut);

		return spOut;
	}
	
	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by OIBean.
	 */
	public static SP executeTuribInNewTx(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_TURIB);
		SP spOut = turibBean.executeRequireNewTx(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by OIBean.
	 */
	public static SP executeOIInQueue(SP sp, String queueName) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_OI);
		sp.put("SERVICE_QUEUE_NAME", queueName);
		SP spOut = oiBean.executeInQueue(sp);

		checkError(spOut);

		return spOut;
	}
	
	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by OIBean.
	 */
	public static SP executeTuribInQueue(SP sp, String queueName) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_TURIB);
		sp.put("SERVICE_QUEUE_NAME", queueName);
		SP spOut = turibBean.executeInQueue(sp);

		checkError(spOut);

		return spOut;
	}	
	
	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by ReportBean.
	 */
	public static SP executeReportInNewTx(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_REPORT);
		SP spOut = reportBean.executeRequireNewTx(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by ReportBean.
	 */
	public static SP executeReportInQueue(SP sp, String queueName) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_REPORT);
		sp.put("SERVICE_QUEUE_NAME", queueName);
		SP spOut = reportBean.executeInQueue(sp);

		checkError(spOut);

		return spOut;
	}	

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by ExternalBean.
	 */
	public static SP executeExternalInNewTx(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_EXTERNAL);
		SP spOut = externalBean.executeRequireNewTx(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by ExternalBean.
	 */
	public static SP executeExternalInQueue(SP sp, String queueName) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_EXTERNAL);
		sp.put("SERVICE_QUEUE_NAME", queueName);
		SP spOut = externalBean.executeInQueue(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by IVRBean.
	 */
	public static SP executeIVRInNewTx(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_IVR);
		SP spOut = ivrBean.executeRequireNewTx(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by IVRBean.
	 */
	public static SP executeIVRInQueue(SP sp, String queueName) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_IVR);
		sp.put("SERVICE_QUEUE_NAME", queueName);
		SP spOut = ivrBean.executeInQueue(sp);

		checkError(spOut);

		return spOut;
	}
	
	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by KSPLongBean.
	 */
	public static SP executeLongInNewTx(SP sp) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_LONG);
		SP spOut = kspLongBean.executeRequireNewTx(sp);

		checkError(spOut);

		return spOut;
	}

	/**
	 * Executes the specified service in a New transaction space. The service execution is carried out by KSPLongBean.
	 */
	public static SP executeLongInQueue(SP sp, String queueName) throws KSPException {
		ConcurrentLogUtils.attachTransactionId(sp);
		sp.put(EXEC_BEAN_NAME, BEAN_NAME_LONG);
		sp.put("SERVICE_QUEUE_NAME", queueName);
		SP spOut = kspLongBean.executeInQueue(sp);

		checkError(spOut);

		return spOut;
	}

	private static void checkError(SP spOut) throws KSPException {
		// Manage the exceptions in the service side
		if (null != spOut && MksServiceEnum.ERROR.equals(spOut.getMksServiceName())) {
			RemoteException ex = new RemoteException(spOut.getAsString("ERROR_STACK_TRACE"));
			KSPException kspException;
			if (spOut.existsKey("ERROR_HAS_DYNAMIC_MESSAGE"))
				kspException = new KSPException(spOut.getAsString("ERROR_CODE"), spOut.getAsString("ERROR_TEXT"), ex, spOut.get("ERROR_HAS_DYNAMIC_MESSAGE").toBoolean());
			else
				kspException = new KSPException(spOut.getAsString("ERROR_CODE"), spOut.getAsString("ERROR_TEXT"), ex);

			kspException.setMustBeRecovered(spOut.get("ERROR_MUST_BE_RECOREVED").toBoolean());
			kspException.setExceptionHasLogged(spOut.get("ERROR_IS_EXCEPTION_LOGGED").toBoolean());
			throw kspException;
		}
	}
}