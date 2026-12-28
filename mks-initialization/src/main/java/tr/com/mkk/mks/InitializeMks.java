package tr.com.mkk.mks;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COLUMN_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE_NAME;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Properties;
import java.util.jar.Manifest;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.AuroraServiceRepository;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.MksServiceRepository;
import tr.com.mkk.ksp.common.base.MksVersionInfo;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.batch.BatchUtil;
import tr.com.mkk.ksp.common.engine.EngineUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheConfigStorage;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationException;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.conf.bean.SmtpConf;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.constants.MksTableServiceMap;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.ReflectionsUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@WebServlet(name = "InitializeMks", displayName = "InitializeMks", description = "Initilizes MKS Hibernate startup", loadOnStartup = 1, urlPatterns = "/InitializeMks")
public class InitializeMks extends javax.servlet.http.HttpServlet {
	private static final long serialVersionUID = 1L;
	
	/**
	 * Default content type: text/html; charset=utf-8
	 */
	private static final String CONTENT_TYPE = "text/html; charset=utf-8";

	public InitializeMks() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)  {
		try {
			response.setContentType(CONTENT_TYPE);
			
			PrintWriter out = response.getWriter();
			out.println("<html>                                                ");
			out.println("   <head><title>Merkezi Kayıt Kuruluşu</title></head> ");
			out.println("   <body>                                             ");
			out.println("       <h2>MKS Initialize Servlet</h2>                ");
			out.println("       <p>Init method is run only</p>                 ");
			out.println("   </body>                                            ");
			out.println("</html>                                               ");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "InitializeMks method failed !!", e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) {
		try {
			response.setContentType(CONTENT_TYPE);
			
			PrintWriter out = response.getWriter();
			out.println("<html>                                                ");
			out.println("   <head><title>Merkezi Kayıt Kuruluşu</title></head> ");
			out.println("   <body>                                             ");
			out.println("       <h2>MKS Initialize Servlet</h2>                ");
			out.println("       <p>Init method is run only</p>                 ");
			out.println("   </body>                                            ");
			out.println("</html>                                               ");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "InitializeMks method failed !!", e);
		}
	}

	@Override
	public void init() throws ServletException {
		super.init();

		InputStream manifestStream = null;

		try {
			MkkLogger.log(MkkLevel.INFO, "InitializeMks : MKS is initializing...");
			long initStartTime = System.currentTimeMillis();

			// loading manifest file for version, build etc. info
			manifestStream = this.getServletContext().getResourceAsStream("/META-INF/MANIFEST.MF");
			Manifest manifest = new Manifest(manifestStream);
			MksVersionInfo.init(manifest);

			// loading ksp-config file
			checkConfigurations();

			// hibernate initialization
			HibernateUtil.initializeWithDataSources(ConfigurationFacade.getInstance().getProperty("hibernateDataSources"));

			// initialize for services
			ReflectionsUtil.init();

			// Init CacheConfigStorage
			CacheConfigStorage.init();

			// init hazelcast cache
			CacheUtil.initializeHazelcast(null);

			// loading repositories
			MksServiceRepository.loadServices();

			// Load aurora services for only senkCluster !
			if (!isMultiInstanceEnv() || isSenkCluster()) {
				AuroraServiceRepository.loadServices();
			}

			// checking MksServiceEnum / AuroraServiceEnum versus workspace
			checkMksService();

			if (!isMultiInstanceEnv() || isSenkCluster()) {
				checkAuroraService();
			}

			// loading mks cache....
			ServiceExecuter.executeInNewTx(new SP().setServiceName(MksServiceEnum.MKS_LOAD_CACHE));

			// updating report_logs
			if (!isMultiInstanceEnv() || isReportCluster()) {
				MkkLogger.log(MkkLevel.INFO, "Rapor artik kayitlari temizlenmekte....");
				ServiceExecuter.executeInNewTx(new SP().setServiceName(MksServiceEnum.SERVICE_COMMON_INITIALIZE_REPORT_LOGS));
			}

			// loading mks batches....
			BatchUtil.initializeBatches();

			// loading mks engines....
			EngineUtil.initializeEngines();

			MkkLogger.log(MkkLevel.INFO, "InitializeMks : Initialization completed successfully in " + (System.currentTimeMillis() - initStartTime) + " msn. User Timezone : " + System.getProperty("user.timezone"));

			// System.out kullanımının sebebi sunucu loguna yazılması ve ortakatman ekibinin sunucu açılışının başarılı olduğunu görmesi
			System.out.println("INITIALIZATION SUCCESSFUL");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.FATAL, "MKS INITIALIZATION FAILED !!!", e);
			// System.out kullanımının sebebi sunucu loguna yazılması ve ortakatman ekibinin sunucu açılışının başarılı olduğunu görmesi
			System.out.println("INITIALIZATION FAILED");
			throw new ServletException(e);
		}
		finally {
			try {
				if (manifestStream != null)
					manifestStream.close();
			}
			catch (IOException ex) {
				System.out.println("INITIALIZATION FAILED");
			}
		}
	}

	/**
	 * checks system parameters on startup
	 *
	 * @throws ConfigurationException if any required parameter is not specified in config file
	 */
	private void checkConfigurations() {
		ConfigurationFacade confFacade = ConfigurationFacade.getInstance();

		// logs configuration file contents
		MkkLogger.log(MkkLevel.INFO, "config file is listed as below : \n" + confFacade.getAllProperties().toString());

		Properties batchProps = null;
		Properties engineProps = null;

		batchProps = confFacade.getCategory("quartz-batch");
		engineProps = confFacade.getCategory("quartz-engine");

		if (batchProps == null)
			throw new ConfigurationException("Failed while getting Batch Configurations");

		if (engineProps == null)
			throw new ConfigurationException("Failed while getting Engine Configurations");

		MkkLogger.log(MkkLevel.INFO, "engineProps.. : " + engineProps.toString());
		MkkLogger.log(MkkLevel.INFO, "batchProps.. : " + batchProps.toString());

		// logs Smtp configurations
		SmtpConf smtpConf = confFacade.getSmtpConf();
		MkkLogger.log(MkkLevel.INFO, "SMTP Configurations.. : \r\n" + smtpConf);
		if (!smtpConf.isApplicable())
			throw new ConfigurationException("Failed while getting SMTP Configurations");

		// logs instance id parameter
		String instanceId = confFacade.getProperty("instanceId");
		if ((StringUtils.isEmpty(instanceId)))
			throw new ConfigurationException("Failed while getting instanceId parameter");

		MkkLogger.log(MkkLevel.INFO, "instanceId.. : " + instanceId);

		// hibernate datasources to be initialized
		String hibernateDS = confFacade.getProperty("hibernateDataSources");
		if ((StringUtils.isEmpty(hibernateDS)))
			throw new ConfigurationException("Failed while getting hibernateDataSources parameter");

		MkkLogger.log(MkkLevel.INFO, "hibernateDataSources.. : " + hibernateDS);

		// report.jasperCompileTempPath
		String jasperCompileTempPath = confFacade.getProperty("jasperCompileTempPath", null, "report");
		MkkLogger.log(MkkLevel.INFO, "report.jasperCompileTempPath.. : " + jasperCompileTempPath);
		System.setProperty("jasper.reports.compile.temp", jasperCompileTempPath);

		// logs MKK Datasource name
		String mkkDataSourceName = KSPConstants.MKKDS;
		MkkLogger.log(MkkLevel.INFO, "mkkDataSourceName.. : " + mkkDataSourceName);
		if (StringUtils.isEmpty(mkkDataSourceName))
			throw new ConfigurationException("Failed while getting mkkDataSourceName parameter");

		// logs takas data source name
		String takasDataSourceName = KSPConstants.TakasbankDS;
		MkkLogger.log(MkkLevel.INFO, "takasDataSourceName.. : " + takasDataSourceName);
		if (StringUtils.isEmpty(takasDataSourceName))
			throw new ConfigurationException("Failed while getting takasDataSourceName parameter");

		String webServiceTestUrl = confFacade.getProperty("webServiceTestUrl");
		MkkLogger.log(MkkLevel.INFO, "webServiceTestUrl.. : " + webServiceTestUrl);

		String serverName = confFacade.getProperty("serverName");
		MkkLogger.log(MkkLevel.INFO, "serverName.. :" + serverName);
		if (StringUtils.isEmpty(serverName))
			throw new ConfigurationException("Failed while getting serverName parameter");

		String mernisQueryEnvironment = confFacade.getProperty("mernisQueryEnvironment");
		MkkLogger.log(MkkLevel.INFO, "mernisQueryEnvironment.. :" + mernisQueryEnvironment);
		if (StringUtils.isEmpty(mernisQueryEnvironment))
			throw new ConfigurationException("Failed while getting mernisQueryEnvironment parameter");

		String buttonSetColorRGB = confFacade.getProperty("buttonSetColorRGB");
		MkkLogger.log(MkkLevel.INFO, "buttonSetColorRGB.. :" + buttonSetColorRGB);

		final String[] queueFactoryDefinitions = confFacade.getArray("queueConnectionFactories");
		MkkLogger.log(MkkLevel.INFO, "queueConnectionFactories.. :" + ArrayUtils.toString(queueFactoryDefinitions));

		final String[] topicFactoryDefinitions = confFacade.getArray("topicConnectionFactories");
		MkkLogger.log(MkkLevel.INFO, "topicConnectionFactories.. :" + ArrayUtils.toString(topicFactoryDefinitions));

		for (int i = 0; i < queueFactoryDefinitions.length; i++) {
			String[] queues = confFacade.getArray(queueFactoryDefinitions[i]);
			if (null == queues)
				throw new ConfigurationException("Failed while getting JMS queues : " + queueFactoryDefinitions[i]);
			else
				MkkLogger.log(MkkLevel.INFO, queueFactoryDefinitions[i] + ".. :" + ArrayUtils.toString(queues));
		}

		for (int i = 0; i < topicFactoryDefinitions.length; i++) {
			String[] topics = confFacade.getArray(topicFactoryDefinitions[i]);
			if (null == topics)
				throw new ConfigurationException("Failed while getting JMS topics : " + topicFactoryDefinitions[i]);
			else
				MkkLogger.log(MkkLevel.INFO, topicFactoryDefinitions[i] + ".. :" + ArrayUtils.toString(topics));
		}

		String tempFileDir = confFacade.getProperty("tempFileDir");
		MkkLogger.log(MkkLevel.INFO, "tempFileDir.. :" + mernisQueryEnvironment);
		if (StringUtils.isEmpty(tempFileDir))
			throw new ConfigurationException("Failed while getting tempFileDir parameter");

		MkkLogger.log(MkkLevel.INFO, "configuration file has been read successfully");
	}

	private static void checkMksService() throws KSPException {
		StringBuilder serviceNameBuilder = new StringBuilder();

		for (MksServiceEnum mksService : MksServiceEnum.values()) {
			// DON'T CHECK (Aurora Services)
			if (mksService.equals(MksServiceEnum.MKK_SESSION_SELECT_MEMBER) || mksService.equals(MksServiceEnum.ERROR) || mksService.equals(MksServiceEnum.EMPTY))
				continue;

			if (MksServiceRepository.getService(mksService) == null)
				serviceNameBuilder.append("\n").append("[" + mksService + "]");
		}

		if (serviceNameBuilder.length() > 0)
			throw new ConfigurationException(getFatalErrorMsg("MKS Service(s) definitions not exists !!, please check [MksServiceEnum.java] : ", serviceNameBuilder.toString()));

		// Check mks services for tables
		for (String table : MksTableServiceMap.SERVICE_NAME.getTables().split(","))
			serviceNameBuilder.append(checkTableService(table, MksTableServiceMap.SERVICE_NAME.toString()));

		if (serviceNameBuilder.length() > 0)
			throw new ConfigurationException(serviceNameBuilder.toString());
	}

	private static void checkAuroraService() {
		StringBuilder serviceNameBuilder = new StringBuilder();
		for (AuroraServiceEnum auroraService : AuroraServiceEnum.values()) {
			if (AuroraServiceRepository.getService(auroraService) == null)
				serviceNameBuilder.append("\n").append("[" + auroraService + "]");
		}

		if (serviceNameBuilder.length() > 0)
			throw new ConfigurationException(getFatalErrorMsg("Aurora Service(s) definitions not exists !!, please check [AuroraServiceEnum.java] : ", serviceNameBuilder.toString()));
	}

	private static String checkTableService(String table, String column) throws KSPException {
		SP spIn = new SP();
		spIn.put(PARAM_KEY_TABLE_NAME , table);
		spIn.put(PARAM_KEY_COLUMN_NAME, column);
		spIn.setServiceName(MksServiceEnum.CHECK_TABLE_SERVICE_EXISTS);
		String serviceList = ServiceExecuter.executeInNewTx(spIn).getAsString(PARAM_KEY_SERVICE_LIST);

		if (StringUtils.isNotBlank(serviceList))
			return getFatalErrorMsg("MKS Service(s) definitions not exists !!, please check table [" + table + "] : ", serviceList);
		else
			return "";
	}

	private static String getFatalErrorMsg(String msgDescription, String msgContent) {
		StringBuilder errorMsgBuilder = new StringBuilder();
		errorMsgBuilder.append("\n*******************************************  FATAL ERROR  **************************************************\n");
		errorMsgBuilder.append(msgDescription);
		errorMsgBuilder.append("\n");
		errorMsgBuilder.append(msgContent);
		errorMsgBuilder.append("\n*******************************************  FATAL ERROR  **************************************************\n");

		return errorMsgBuilder.toString();
	}
	
	private static boolean isMultiInstanceEnv() {
		String instanceId = ConfigurationFacade.getInstance().getProperty("instanceId");
		return instanceId.equalsIgnoreCase("MKSPROD") || instanceId.equalsIgnoreCase("MKSPROD2") || instanceId.equalsIgnoreCase("MKSPREPROD") || instanceId.equalsIgnoreCase("MKSPREPROD2");
	}
	
	private static boolean isSenkCluster() {
		return ConfigurationFacade.getInstance().getProperty("clusterGroupName", "", "hazelcast").equals("senkGroup");
	}
	
	private static boolean isReportCluster() {
		String serverName = ConfigurationFacade.getInstance().getProperty("serverName");
		return serverName.equalsIgnoreCase("RAPOR1") || serverName.equalsIgnoreCase("RAPOR2");
	}
}