package tr.com.mkk.ksp.management.presentation.aurora;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;
import org.quartz.CronExpression;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.QuartzUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.batch.orm.BatchRunDetail;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.management.BatchCronDef;
import tr.com.mkk.ksp.management.orm.QueryDef;
import tr.com.mkk.ksp.management.orm.QueryGroupDef;
import tr.com.mkk.ksp.securities.orm.Xmarket;

/**
 * Periyodik işlemler ekran tarafından gerçekleştirilen işlemler
 * 
 */

public class BatchCronDefAU extends AuroraScreenUI {

	public static final String SELECT_SERVICE = "S";
	public static final String SELECT_QUERY = "Q";
	
	/**
	 * Ekrandan gelen cron alanlarının okunabilir karşılıkları bir map içinde tutuluyor.
	 */
	private static HashMap<String, String> CRON_PARTTYPE_MAP = new HashMap<String, String>();

	public static HashMap<String, String> getCronPartTypeMap() {

		if (!CRON_PARTTYPE_MAP.containsKey("SECONDS")) {
			CRON_PARTTYPE_MAP.put("SECONDS", "Saniye");
			CRON_PARTTYPE_MAP.put("MINUTES", "Dakika");
			CRON_PARTTYPE_MAP.put("HOURS", "Saat");
			CRON_PARTTYPE_MAP.put("DAYS_OF_MONTH", "Ayın Günü");
			CRON_PARTTYPE_MAP.put("DAYS_OF_WEEK", "Haftanın Günü");
			CRON_PARTTYPE_MAP.put("YEARS", "Yıl");
			CRON_PARTTYPE_MAP.put("MONTHS", "Ay");
		}
		return CRON_PARTTYPE_MAP;
	}

	// ------------- Actual services --------------------

	/**
	 * @servicename:MKK_BATCH_EXECUTE_BATCH Seçilen işin altındaki görevleri çalıştırır. Görevin "stop on error" bayrağı 1 ise, ilgili görev çalıştırılırken hata alındığında kalan işlemlere devam
	 *                                      edilmez ve hata atılır. Aksi durumda, hata alınsa bile kalan görevlerin çalıştırılmasına devam edilir. <br>
	 *                                      İster başarılı ister başarısız olsun, çalışan her görev sonunda çalışma geçmişi kaydı atılır. <br>
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BATCH_EXECUTE_BATCH)
	public static CSBag executeBatch(CSBag iBag) throws CSException {
		CSBag oBag = new CSBag();

		try {
			SP sp = SPUtil.copyCSBagToSP(iBag);
			sp.put("BATCH_DEF_OID", iBag.get("BATCH_DEF_OID").toString());
			sp.put(BatchCronDef.PARAM_FROM_SCREEN, true);
			sp.put(KSPConstants.MESSAGE_PARAM_SENDER_USER, getSessionParamValue(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE));
			sp.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, getSessionParamValue(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID));
			sp.setServiceName(MksServiceEnum.SERVICE_BATCH_EXECUTE);
			ServiceExecuter.execute(sp);

			createScreenMessage(oBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return oBag;
	}

	public static CSBag getFaund(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select yyf.yyfCode, yyf.yyfName from YYFFaund yyf order by yyf.yyfCode ");
			List list = query.list();
			Object[] row = null;
			for (int i = 0; i < list.size(); i++) {
				row = (Object[]) list.get(i);
				outBag.put("LIST_YYF", i, 0, row[0].toString());
				outBag.put("LIST_YYF", i, 1, row[0].toString() + " - " + row[1].toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException("Yabancı Fon Kurucusu combo doldurmada hata alındı.");
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.CONTROL_BATCH_DEF_REL, messagePurpose = AuroraPurposeEnum.PURPOSE_CONTROL_BATCH_DEF_REL)
	public static CSBag controlBatchDefRel(CSBag iBag) throws CSException {
		CSBag oBag = new CSBag();
		Session session = null;
		String result = "0";
		try {
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			Query<?> query = session.createQuery("select bdr from BatchDefinitionRel bdr where bdr.nextBatchDefOid =:nextBatchDefOid ");
			query.setParameter("nextBatchDefOid", iBag.get("BATCH_DEF_OID").toString());
			List list = query.list();
			if (!list.isEmpty()) {
				result = "1";
				oBag.put("TEXT", "Çalıştırılmak istenen batchden önce çalışması gereken başka bir batch bulunmaktadır. Devam etmek istiyor musunuz?");
			}

			if (result.equals("0")) {
				query = session.createQuery("select bcs from BatchControlStatement bcs where bcs.conditionType='I' and bcs.state='A' "
						+ "and bcs.queryDefOid is not null and bcs.batchDefOid =:batchDefOid");
				query.setParameter("batchDefOid", iBag.get("BATCH_DEF_OID").toString());
				list = query.list();
				if (!list.isEmpty()) {
					result = "1";
					oBag.put("TEXT", "Çalıştırılmak istenen göreve ait ön/son koşul bulunmaktadır. Devam etmek istiyor musunuz?");
				}
			}
			oBag.put("RESULT", result);
		}
		catch (Exception e) {
			handleException(e);
		}
		return oBag;
	}

	/**
	 * Aurora Servis Ismi: MKK_BATCH_PROCESS_BATCH_DEFINITIONS Belirli Bir İşe Bir Görev Eklemek İçin Yazılmış Bir Servistir.
	 * 
	 * @param iBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BATCH_PROCESS_BATCH_DEFINITIONS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BATCH_PROCESS_BATCH_DEFINITIONS)
	public static CSBag processBatchDefinitions(CSBag iBag) throws CSException {

		CSBag oBag = new CSBag();
		String purpose = "";

		try {

			SP sp = new SP();

			String processType = iBag.get("PROCESS_TYPE").toString();
			if (StringUtils.equals(processType, "INSERT"))
				purpose = KSPConstants.PURPOSE_ADD_BATCH_CRON_DEF;
			else if (StringUtils.equals(processType, "UPDATE"))
				purpose = KSPConstants.PURPOSE_UPDATE_BATCH_CRON_DEF;
			else if (StringUtils.equals(processType, "REMOVE_CHAIN"))
				purpose = KSPConstants.PURPOSE_REMOVE_CHAIN_BATCH_CRON_DEF;
			else if (StringUtils.equals(processType, "ACTIVE") || StringUtils.equals(processType, "PASSIVE"))
				purpose = KSPConstants.PURPOSE_BATCH_ACTIVE_PASSIVE;
			else
				purpose = KSPConstants.PURPOSE_DELETE_BATCH_CRON_DEF;

			createMessage(iBag, KSPConstants.MANAGE, purpose);

			if (StringUtils.equals(processType, "INSERT") || StringUtils.equals(processType, "UPDATE")) {

				String batchStatus = iBag.get("BATCH_STATUS").toString();

				if (StringUtils.isNoneBlank(batchStatus))
					sp.put("BATCH_STATUS", batchStatus);
				else
					ExceptionHandler.throwCSException("Periyodik İşlem Türü Boş Olmamalıdır.");
			}

			if (iBag.existsBagKey("BATCH_DEF_OID"))
				sp.put("BATCH_DEF_OID", iBag.get("BATCH_DEF_OID").toString());

			sp.put("BATCH_NAME", iBag.get("BATCH_NAME").toString());
			sp.put("CRON_EXPRESSION", iBag.get("CRON_EXPRESSION").toString());
			sp.put("NEXT_CHAIN", iBag.get("NEXT_CHAIN").toString());
			sp.put("MKS_SERVICE", iBag.get("MKS_SERVICE").toString());
			sp.put("MSG_FUNCTION", iBag.get("MSG_FUNCTION").toString());
			sp.put("BATCH_RANK", iBag.get("BATCH_RANK").toString());
			sp.put("PROCESS_TYPE", processType);
			sp.put("PURPOSE", purpose);
			sp.put("LAST_EXECUTION_TIME", iBag.existsBagKey("LAST_EXECUTION_TIME") ? iBag.get("LAST_EXECUTION_TIME").toString() : "");
			sp.put("X_MARKET_CODE_OID", iBag.get("X_MARKET_CODE_OID").toString());

			sp.setServiceName(MksServiceEnum.SERVICE_BATCH_PROCESS_BATCH_DEFINITIONS);
			SP spOut = ServiceExecuter.executeInNewTx(sp);

			oBag.put("BATCH_DEF_OID", spOut.getAsString("BATCH_DEF_OID"));

			createScreenMessage(oBag, "İşlem Başarılı bir şekilde gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}

	// MKK_BATCH_RESET_BATCH
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BATCH_RESET_BATCH, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BATCH_RESET_BATCH)
	public static CSBag resetBatch(CSBag inbag) throws CSException {
		try {
			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			QuartzUtil.resetBatchScheduler(KSPConstants.QRTZ_TYPE_BATCH, userCode);

			createScreenMessage(inbag, "Quartz sistem resetleme işleminiz yapılmaktadır. İşlem tamamlandığında bildirilecektir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return inbag;
	}

	/**
	 * Aurora Servis Ismi: MKK_BATCH_GET_EXECUTION_HISTORY_OF_BATCH
	 * 
	 * İlgili görevlerin çalışma geçmişini verir
	 * 
	 * @param iBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BATCH_GET_EXECUTION_HISTORY_OF_BATCH, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BATCH_GET_EXECUTION_HISTORY_OF_BATCH)
	public static CSBag getExecutionHistoryOfBatch(CSBag iBag) throws CSException {

		CSBag oBag = new CSBag();

		try {
			SP sp = new SP();
			sp.put("BATCH_DEF_OID", iBag.get("BATCH_DEF_OID").toString());
			sp.setServiceName(MksServiceEnum.SERVICE_BATCH_GET_EXECUTION_HISTORY_OF_BATCH);
			SP spOut = ServiceExecuter.execute(sp);
			if (null != spOut) {
				int itemCount = spOut.getSize("TABLE");
				for (int i = 0; i < itemCount; i++) {
					oBag.put("TABLE", i, "Date", spOut.getAsString("TABLE", i, "DATE"));
					oBag.put("TABLE", i, "Description", spOut.getAsString("TABLE", i, "DESCRIPTION"));
					oBag.put("TABLE", i, "DETAIL", "");
					oBag.put("TABLE", i, "INSTANCE", spOut.getAsString("TABLE", i, "INSTANCE"));
					oBag.put("TABLE", i, "BATCH_RUN_OID", spOut.getAsString("TABLE", i, "OBJID"));
					oBag.put("TABLE", i, "PARAMS", spOut.getAsString("TABLE", i, "PARAMS"));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return oBag;
	}

	/**
	 * Aurora Servis Ismi: MKK_GET_BATCH_RUN_DETAILS
	 * 
	 * İlgili görevlerin çalışma geçmişini verir
	 * 
	 * @param iBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_BATCH_RUN_DETAILS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_BATCH_RUN_DETAILS)
	public static CSBag getBatchRunDetails(CSBag iBag) throws CSException {
		CSBag oBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			Query<?> query = session.createQuery("select brd from BatchRunDetail brd where brd.batchRun.objid = :objid ");
			query.setParameter("objid", iBag.get("BATCH_RUN_OID").toString());

			List<?> batchRunList = query.list();

			for (int i = 0; i < batchRunList.size(); i++) {
				BatchRunDetail brd = (BatchRunDetail) batchRunList.get(i);
				oBag.put("TABLE", i, "BATCH_NAME", brd.getBatchRun().getBatchDef().getBatchName());
				oBag.put("TABLE", i, "INSTANCE", brd.getInstance());
				oBag.put("TABLE", i, "DATE", MKKDateTimeUtil.formatAsMKKDate(brd.getRunDate()));
				oBag.put("TABLE", i, "TIME", brd.getRunDate().getTime());
				oBag.put("TABLE", i, "DETAIL", brd.getRunDetail());
				oBag.put("TABLE", i, "STATUS", brd.getStatus());

			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return oBag;
	}

	/**
	 * Aurora Servis Ismi: MKK_BATCH_GET_BATCH_RELATION_TREE Tanımlanmış işleri ekrana listelemek için yazılmış bir servistir.
	 * 
	 * @param iBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BATCH_GET_BATCH_RELATION_TREE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BATCH_GET_BATCH_RELATION_TREE)
	public static CSBag getBatchRelationTree(CSBag iBag) throws CSException {

		CSBag oBag = new CSBag();

		try {

			SP sp = new SP();
			sp.put("ORDER_TYPE", iBag.get("ORDER_TYPE").toString());
			sp.put("APP_VERSION", KSPConstants.MKS3);
			sp.setServiceName(MksServiceEnum.SERVICE_BATCH_GET_BATCH_RELATION_TREE);
			SP spJobs = ServiceExecuter.execute(sp);

			if (null != spJobs) {
				int row = 0;

				oBag.put("TREE", row, "CORE_OID", "Root");
				oBag.put("TREE", row, "CORE_NAME", "Batch Tanımları");
				oBag.put("TREE", row, "CORE_EDITABLE", "0");
				oBag.put("TREE", row, "CORE_IMAGE", "core/Service.gif");
				oBag.put("TREE", row, "TYPE", "Root");

				row++;

				int jobCount = spJobs.getSize("BATCH_TABLE");
				for (int i = 0; i < jobCount; i++) {

					String parent = spJobs.getAsString("BATCH_TABLE", i, "PARENT");
					String jobOid = spJobs.getAsString("BATCH_TABLE", i, "OID");
					String jobName = spJobs.getAsString("BATCH_TABLE", i, "BATCH_NAME");
					String jobRank = spJobs.getAsString("BATCH_TABLE", i, "BATCH_RANK");
					String jobCron = spJobs.getAsString("BATCH_TABLE", i, "CRON_EXPRESSION");
					String timePeriod = spJobs.getAsString("BATCH_TABLE", i, "TIME_PERIOD");
					String service = spJobs.getAsString("BATCH_TABLE", i, "MKS_SERVICE");
					String msgFunction = spJobs.getAsString("BATCH_TABLE", i, "MSG_FUNCTION");
					String activationStatus = spJobs.getAsString("BATCH_TABLE", i, "ACTIVATION_STATUS");
					String lastExecutionTime = spJobs.getAsString("BATCH_TABLE", i, "LAST_EXECUTION_TIME");
					String nextChain = spJobs.getAsString("BATCH_TABLE", i, "NEXT_CHAIN");
					String lastExecTime = spJobs.getAsString("BATCH_TABLE", i, "LAST_EXECUTION_TIME");
					String type = spJobs.getAsString("BATCH_TABLE", i, "TYPE");
					String batchType = spJobs.getAsString("BATCH_TABLE", i, "BATCH_TYPE");
					oBag.put("BATCH_LIST", i, 0, jobOid);
					oBag.put("BATCH_LIST", i, 1, jobName);

					oBag.put("TREE", row, "CORE_OID", jobOid);
					oBag.put("TREE", row, "CORE_PARENTOID", parent);
					oBag.put("TREE", row, "CORE_NAME", jobName);
					oBag.put("TREE", row, "CORE_EDITABLE", "0");
					oBag.put("TREE", row, "CORE_IMAGE", parent.equals("Root") ? "core/Component.gif" : "core/Service.gif");
					oBag.put("TREE", row, "TYPE", type);
					oBag.put("TREE", row, "BATCH_TYPE", batchType);
					oBag.put("TREE", row, "BATCH_RANK", jobRank);
					oBag.put("TREE", row, "CRON_EXPRESSION", jobCron);
					oBag.put("TREE", row, "TIME_PERIOD", timePeriod);
					oBag.put("TREE", row, "MKS_SERVICE", service);
					oBag.put("TREE", row, "MSG_FUNCTION", msgFunction);
					oBag.put("TREE", row, "ACTIVATION_STATUS", activationStatus);
					oBag.put("TREE", row, "LAST_EXECUTION_TIME", lastExecutionTime);
					oBag.put("TREE", row, "NEXT_CHAIN", nextChain);
					oBag.put("TREE", row, "LAST_EXECUTION_TIME", lastExecTime);
					oBag.put("TREE", row, "X_MARKET_CODE_OID", spJobs.getAsString("BATCH_TABLE", i, "X_MARKET_CODE_OID"));
					row++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return oBag;
	}

	/**
	 * Cron to time dönüşümü yapar. AURORA SERVICE : PI10_SIMULATE_CRON
	 * 
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BATCH_SIMULATE_CRON, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BATCH_SIMULATE_CRON)
	public static CSBag simulateCron(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {

			SP sp = new SP();
			if ("1".equals(inBag.get("FOR_CURRENT_CRON").toString()))
				cronValidation(inBag.get("CRON_EXPRESSION").toString());
			SPUtil.copyValuesIntoSP(inBag, sp, new String[] { "CRON_EXPRESSION", "START_DATE", "END_DATE", "FOR_CURRENT_CRON" });
			sp.setServiceName(MksServiceEnum.SERVICE_BATCH_GET_SCHEDULED_TIMES);
			sp = ServiceExecuter.execute(sp);
			outBag = SPUtil.copySPIntoCSBag(sp);

		}
		catch (KSPException ke) {
			ExceptionHandler.throwCSException(ke);
		}
		return outBag;
	}

	/**
	 * AURORA SERVICE : MKK_BATCH_GET_BATCH_PARAMS
	 * 
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BATCH_GET_BATCH_PARAMS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BATCH_GET_BATCH_PARAMS)
	public static CSBag getBatchParams(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		try {

			SP sp = new SP();
			SPUtil.copyValuesIntoSP(inBag, sp, new String[] { "BATCH_DEF_OID" });
			sp.setServiceName(MksServiceEnum.SERVICE_BATCH_GET_PARAMS);
			sp = ServiceExecuter.execute(sp);
			outBag = SPUtil.copySPIntoCSBag(sp);

		}
		catch (KSPException pe) {
			ExceptionHandler.throwCSException(pe);
		}
		return outBag;
	}

	/**
	 * AURORA SERVICE : MKK_BATCH_PROCESS_BATCH_PARAMS
	 * 
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BATCH_PROCESS_BATCH_PARAMS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BATCH_PROCESS_BATCH_PARAMS)
	public static CSBag processBatchParams(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP sp = new SP();
			SPUtil.copyValuesIntoSP(inBag, sp, new String[] { "KEY_OID", "BATCH_DEF_OID", "OBJID", "VALUE", "PROCESS_TYPE" });
			sp.setServiceName(MksServiceEnum.SERVICE_BATCH_PROCESS_PARAMS);
			sp = ServiceExecuter.execute(sp);
			outBag = SPUtil.copySPIntoCSBag(sp);

			createScreenMessage(outBag, "İşleminiz başarıyla gerçekleşmiştir.");

		}
		catch (KSPException pe) {
			ExceptionHandler.throwCSException(pe);
		}
		return outBag;
	}

	/** Cron Expression'ının doğruluğu kontrol edilir. */
	private static void cronValidation(final String cronExpression) throws CSException {
		String[] cronExpArr = cronExpression.trim().split("&");
		for (int j = 0; j < cronExpArr.length; j++) {
			if (!CronExpression.isValidExpression(cronExpArr[j].trim())) {
				String errorMessage = cronExpArr.length > 1 ? j + 1 + ". Cron Expression tanımı hatalıdır!" : "Hatalı bir Cron Expression girdiniz!";
				ExceptionHandler.throwCSException(errorMessage);
			}
		}
	}

	/**
	 * AURORA SERVICE : MKK_BATCH_CREATE_CRON_EXPRESSION
	 * 
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BATCH_CREATE_CRON_EXPRESSION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BATCH_CREATE_CRON_EXPRESSION)
	public static CSBag createCronExpression(final CSBag inbag)
			throws CSException {

		try {

			String cronSecond = createCronPart(inbag, "SECONDS");
			String cronMinute = createCronPart(inbag, "MINUTES");
			String cronHour = createCronPart(inbag, "HOURS");
			String cronDayOfMonth = createCronPart(inbag, "DAYS_OF_MONTH");
			String cronDayOfWeek = createCronPart(inbag, "DAYS_OF_WEEK");
			cronDayOfMonth = "".equals(cronDayOfMonth) ? "?" : cronDayOfMonth;
			cronDayOfWeek = "".equals(cronDayOfWeek) ? "?" : cronDayOfWeek;

			if ("?".equals(cronDayOfMonth) && "?".equals(cronDayOfWeek)) {// iki alan da seçilmediyse
				ExceptionHandler.throwCSException("'Haftanın Günü' veya 'Ayın Günü' alanlarından birini giriniz.");
			}
			else if (!("?".equals(cronDayOfMonth) || "?".equals(cronDayOfWeek))) {// her iki alan da seçildiyse
				ExceptionHandler.throwCSException("'Haftanın Günü' veya 'Ayın Günü' alanlarından sadece birini giriniz.");
			}

			String cronMonth = createCronPart(inbag, "MONTHS");
			String cronYear = createCronPart(inbag, "YEARS");

			return new CSBag().put("CRON_EXPRESSION", cronSecond + " " + cronMinute + " " + cronHour + " " + cronDayOfMonth + " " + cronMonth + " " + cronDayOfWeek + " " + cronYear);

		}
		catch (Exception e) {
			handleException(e);
		}
		return null;

	}

	private static String createCronPart(final CSBag inbag,
			final String partType) throws CSException {

		List<String> cronPartList = new ArrayList<String>();
		for (int i = 0; i < inbag.getSize(partType + "_LISTCONTENT"); i++) {
			if (inbag.get(partType + "_LISTCONTENT", i, "CORE_SELECTED").toString().equals("1")) {
				cronPartList.add(inbag.get(partType + "_LISTCONTENT", i, "CORE_NAME").toString());
			}
		}

		if (!(partType.equals("DAYS_OF_MONTH") || partType.equals("DAYS_OF_WEEK")) && cronPartList.isEmpty()) {
			ExceptionHandler.throwCSException(getCronPartTypeMap().get(partType) + " alanı boş bırakılamaz.");
		}

		StringBuilder cronPart = new StringBuilder("");

		if (cronPartList.contains("*")) {
			return "*";
		}
		else {
			for (int i = 0; i < cronPartList.size(); i++, cronPart.append(",")) {
				cronPart.append(cronPartList.get(i).toString());
			}
		}

		return StringUtils.removeEnd(cronPart.toString(), ",");

	}

	/**
	 * Aurora Servis Ismi: MKK_GET_QUERY_DEFS
	 * 
	 * @param iBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_QUERY_DEFS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_QUERY_DEFS)
	public static CSBag getQueryDefs(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String str = ("select qd from QueryDef qd where qd.sqlStat = :active ");
			if (inBag.existsBagKey("OBJID"))
				str += " and qd.objid =:objid ";
			str += " order by qd.sqlRef asc ";
			Query<?> query = session.createQuery(str);
			if (inBag.existsBagKey("OBJID"))
				query.setParameter("objid", inBag.get("OBJID").toString());
			query.setParameter("active", KSPConstants.ACTIVE);
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				QueryDef qd = (QueryDef) list.get(i);
				String sql = HibernateUtil.clobToString(qd.getSqlQuery());
				outBag.put("TABLE", i, "QUERY", sql);
				outBag.put("TABLE", i, "SQL_REF", qd.getSqlRef());
				outBag.put("TABLE", i, "SQL_NAME", qd.getSqlName());
				outBag.put("TABLE", i, "EXPECTED_RESULT", qd.getExpectedResult());
				outBag.put("TABLE", i, "QUERY_DEF_OID", qd.getObjid());
				outBag.put("QUERY", sql);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Aurora Servis Ismi: MKK_GET_BATCH_RESULTS
	 * 
	 * @param iBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_BATCH_RESULTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_BATCH_RESULTS)
	public static CSBag getResults(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select bd.batchName,bcs.conditionType,bcs.state,bd.lastExecutionTime, bd.timePeriod, bcs.mksService, bcs.queryDefOid, bcs.objid, bcs.queryGroupDefOid ");
			queryBuilder.append("  from BatchControlStatement bcs, BatchDefs bd");
			queryBuilder.append(" where bcs.batchDefOid = bd.objid ");
			queryBuilder.append("   and bd.appVersion = :appVersion ");

			if (StringUtils.isNotEmpty(inBag.get("BATCH_DEF_OID").toString()))
				queryBuilder.append(" and bd.objid = :batchDefOid");
			
			if (StringUtils.isNotEmpty(inBag.get("CONDITION_TYPE").toString()))
				queryBuilder.append(" and bcs.conditionType = :conditionType");
			
			if (StringUtils.isNotEmpty(inBag.get("STATE").toString()))
				queryBuilder.append(" and bcs.state = :state");
			
			if (StringUtils.isNotEmpty(inBag.get("LAST_EXECUTION_TIME").toString()))
				queryBuilder.append(" and bd.lastExecutionTime = :lastExecutionTime");
			
			if (StringUtils.isNotEmpty(inBag.get("TIME_PERIOD").toString()))
				queryBuilder.append(" and bd.timePeriod = :timePeriod");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			
			query.setParameter("appVersion", KSPConstants.MKS3);
			
			if (StringUtils.isNotEmpty(inBag.get("BATCH_DEF_OID").toString()))
				query.setParameter("batchDefOid", inBag.get("BATCH_DEF_OID").toString());
			if (StringUtils.isNotEmpty(inBag.get("CONDITION_TYPE").toString()))
				query.setParameter("conditionType", inBag.get("CONDITION_TYPE").toString());
			if (StringUtils.isNotEmpty(inBag.get("STATE").toString()))
				query.setParameter("state", inBag.get("STATE").toString());
			if (StringUtils.isNotEmpty(inBag.get("LAST_EXECUTION_TIME").toString()))
				query.setParameter("lastExecutionTime", inBag.get("LAST_EXECUTION_TIME").toString());
			if (StringUtils.isNotEmpty(inBag.get("TIME_PERIOD").toString()))
				query.setParameter("timePeriod", inBag.get("TIME_PERIOD").toString());

			Session mkkSession = HibernateUtil.getSession();
			
			Object[] row;
			QueryDef queryDef = null;
			QueryGroupDef queryGroupDef = null;
			List<Object[]> resultList = query.list();
			for (int i = 0; i < resultList.size(); i++) {
				row = resultList.get(i);
				outBag.put("TABLE", i, "BATCH_NAME", row[0].toString());
				outBag.put("TABLE", i, "CONDITION_TYPE", row[1].toString());
				outBag.put("TABLE", i, "STATE", row[2].toString());
				outBag.put("TABLE", i, "LAST_EXECUTION_TIME", row[3].toString());
				outBag.put("TABLE", i, "TIME_PERIOD", row[4].toString());
				outBag.put("TABLE", i, "SERVICE_NAME", null != row[5] ? row[5].toString() : "");
				
				if (null != row[6]) {
					queryDef = mkkSession.get(QueryDef.class, row[6].toString());
					outBag.put("TABLE", i, "QUERY_DEF", queryDef.getSqlRef());
				}
				
				outBag.put("TABLE", i, "OBJID", row[7].toString());
				
				if (null != row[8]) {
					queryGroupDef = mkkSession.get(QueryGroupDef.class, row[8].toString());
					outBag.put("TABLE", i, "QUERY_GROUP_NAME", queryGroupDef.getGroupName());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Aurora Servis Ismi: MKK_BATCH_PROCESS_BATCH_CONTROL_STATEMENT
	 * 
	 * @param iBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BATCH_PROCESS_BATCH_CONTROL_STATEMENT)
	public static CSBag processBatchControlStatement(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spout;
		String purpose = "";

		try {

			String processType = inBag.get("PROCESS_TYPE").toString();
			if (StringUtils.equals(processType, KSPConstants.PROCESS_TYPE_UPDATE))
				purpose = KSPConstants.BATCH_CONTROL_STATEMENT_UPDATE_PURPOSE;
			else if (StringUtils.equals(processType, KSPConstants.PROCESS_TYPE_NEW))
				purpose = KSPConstants.BATCH_CONTROL_STATEMENT_NEW_PURPOSE;
			else
				purpose = KSPConstants.BATCH_CONTROL_STATEMENT_DELETE_PURPOSE;

			spout = createMessage(inBag, KSPConstants.MANAGE, purpose);

			if (StringUtils.equals(processType, KSPConstants.PROCESS_TYPE_NEW)) {
				if (StringUtils.isEmpty(inBag.get("CONDITION_TYPE").toString())
						|| StringUtils.isEmpty(inBag.get("LAST_EXECUTION_TIME").toString())
						|| StringUtils.isEmpty(inBag.get("TIME_PERIOD").toString())
						|| StringUtils.isEmpty(inBag.get("STATE").toString())
						|| (StringUtils.isEmpty(inBag.get("QUERY_DEF_OID").toString()) && StringUtils.isEmpty(inBag.get("SERVICE_NAME").toString()) && StringUtils.isEmpty(inBag.get("GROUP_DEF_OID").toString())))
					ExceptionHandler.throwCSException("Ön-Son kontrol , Son Çalışma Saati, Tekrar Periyodu, Durum, Sorgu veya Servis bilgisi dolu olmalıdır.");
				
				spout.put("CONDITION_TYPE", inBag.get("CONDITION_TYPE").toString());
				spout.put("LAST_EXECUTION_TIME", inBag.get("LAST_EXECUTION_TIME").toString());
				spout.put("TIME_PERIOD", inBag.get("TIME_PERIOD").toString());
				spout.put("STATE", inBag.get("STATE").toString());
				spout.put("BATCH_DEF_OID", inBag.get("BATCH_DEF_OID").toString());
				
				spout.put("QUERY_DEF_OID", "");
				spout.put("MKS_SERVICE_OID", "");
				spout.put("GROUP_DEF_OID", "");
				spout.put("GROUP_EXEC_TYPE", "");
				if (StringUtils.equals(inBag.get("SELECTION").toString(), SELECT_SERVICE))
					spout.put("MKS_SERVICE_OID", inBag.get("SERVICE_NAME").toString());
				else if (StringUtils.equals(inBag.get("SELECTION").toString(), SELECT_QUERY))
					spout.put("QUERY_DEF_OID", inBag.get("QUERY_DEF_OID").toString());
				else {
					spout.put("GROUP_DEF_OID", inBag.get("GROUP_DEF_OID").toString());
					spout.put("GROUP_EXEC_TYPE", inBag.get("GROUP_EXEC_TYPE").toString());
				}

				if (!(spout.existsAndNotBlank("MKS_SERVICE_OID") || spout.existsAndNotBlank("QUERY_DEF_OID") || spout.existsAndNotBlank("GROUP_DEF_OID")))
					ExceptionHandler.throwCSException("Koşul olarak servis veya sorgu seçilmelidir.");

				spout.setServiceName(MksServiceEnum.ADD_BATCH_CONTROL_STATEMENT);
				ServiceExecuter.execute(spout);
			}
			else {
				spout.put("OBJID", inBag.get("OBJID").toString());
				spout.setServiceName(MksServiceEnum.DELETE_BATCH_CONTROL_STATEMENT);
				ServiceExecuter.execute(spout);
			}

			createSuccessScreenMessage(outBag, spout.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	// AURORA_SERVİCES
	@AuroraService(serviceName = AuroraServiceEnum.SERVICE_BATCH_GET_JOB, messagePurpose = AuroraPurposeEnum.PURPOSE_SERVICE_BATCH_GET_JOB)
	public static CSBag getJobsList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sp = new SP();
		try {
			sp.setServiceName(MksServiceEnum.SERVICE_BATCH_GET_BATCH_RELATION_TREE);
			sp.put("APP_VERSION", KSPConstants.MKS3);
			SP spJobs = ServiceExecuter.execute(sp);
			int jobCount = spJobs.getSize("BATCH_TABLE");
			for (int i = 0; i < jobCount; i++) {
				String jobOid = spJobs.getAsString("BATCH_TABLE", i, "OID");
				String jobName = spJobs.getAsString("BATCH_TABLE", i, "NAME");

				outBag.put("JOBLIST", i, 0, jobOid);
				outBag.put("JOBLIST", i, 1, jobName);

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	// Service Name : MKK_GET_XMARKET_CODES_BY_OID
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_XMARKET_CODES_BY_OID)
	public static CSBag getXMarketCodes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			List<Xmarket> xMarketList = CacheHelper.getCacheAllListByCacheName(Xmarket.class);

			outBag.put("XMARKET_LIST", 0, 0, "");
			outBag.put("XMARKET_LIST", 0, 1, "");

			int index = 1;
			for (Xmarket xmarket : xMarketList) {
				outBag.put("XMARKET_LIST", index, 0, xmarket.getObjid());
				outBag.put("XMARKET_LIST", index, 1, xmarket.getXmarketDesc());
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BATCH_MONITOR_SERVICE)
	public static CSBag batchMonitorService(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			
			StringBuilder queryBuilder = new StringBuilder("");

			int dateParam = Integer.parseInt(CacheUtil.getGeneralParamValue("BATCH_MONITOR_DAY_PARAM", "30"));
			queryBuilder.append("SELECT ");
			queryBuilder.append("d.BATCH_NAME AS ADI, ");
			queryBuilder.append("r.OBJID, ");
			queryBuilder.append("to_char(r.RUN_DATE, 'DD.MM.YYYY HH24:mi:ss') AS CALISMA_ZAMANI, ");
			queryBuilder.append("to_char(r.RUN_DATE,'HH24:mi:ss') AS BASLANGIC_SAATI, ");
			queryBuilder.append("to_char(r.END_DATE,'HH24:mi:ss') AS BITIS_SAATI, ");
			queryBuilder.append("decode ( (SELECT u.MBR_USERCODE FROM MBR_USERS u, MESSAGES m WHERE m.objid = r.MSG_ID_OID  and m.SDR_USERCODE_OID = u.OBJID ");
			queryBuilder.append("AND u.RECORD_STATUS = 'A' AND m.RECORD_STATUS = 'A'),'BATCHUSER','Otomatik',NULL,'','Manuel' ) AS CALISMA_MODU, ");
			queryBuilder.append("r.JOB_DESC SONUC, ");
			queryBuilder.append("(SELECT u.MBR_USERCODE || ' : ' || u.FIRST_NAME || ' ' || u.LAST_NAME FROM MBR_USERS u, MESSAGES m WHERE m.objid = r.MSG_ID_OID  ");
			queryBuilder.append("AND m.SDR_USERCODE_OID = u.OBJID AND u.RECORD_STATUS = 'A' AND m.RECORD_STATUS = 'A') AS KULLANICI, ");
			queryBuilder.append("(SELECT count(*) FROM BATCH_RUNS_DETAIL WHERE BATCH_RUN_OID = R.OBJID AND RECORD_STATUS='A') AS DETAIL_EXISTS, ");
			queryBuilder.append("r.INSTANCE AS INSTANCE ");
			queryBuilder.append("FROM ");
			queryBuilder.append("BATCH_DEFS d, ");
			queryBuilder.append("BATCH_RUNS r ");
			queryBuilder.append("WHERE ");
			queryBuilder.append("d.RECORD_STATUS = 'A' ");
			queryBuilder.append("AND r.RECORD_STATUS(+) = 'A' ");
			queryBuilder.append("AND d.OBJID = r.BATCH_DEF_OID(+) ");
			if(!StringUtils.isEmpty(inBag.get("RUN_TIME1").toString()) || !StringUtils.isEmpty(inBag.get("RUN_TIME2").toString()))
				queryBuilder.append("AND r.RUN_DATE is not null	");
				
			queryBuilder.append("AND r.RUN_DATE(+) >= trunc(sysdate - :dateParam)	");

			
			if(!StringUtils.isEmpty(inBag.get("RUN_DATE").toString()))
				queryBuilder.append("AND to_char(r.RUN_DATE(+), 'YYYYMMDD') = :RUN_DATE	");
			if(!StringUtils.isEmpty(inBag.get("RUN_TIME1").toString()))
				queryBuilder.append("AND to_char(r.RUN_DATE(+), 'HH24miss') >= :RUN_TIME1	");
			if(!StringUtils.isEmpty(inBag.get("RUN_TIME2").toString()))
				queryBuilder.append("AND to_char(r.END_DATE(+), 'HH24miss') <= :RUN_TIME2	");
			
			queryBuilder.append("ORDER BY decode(r.RUN_DATE,NULL,to_date('1970','YYYY'),r.RUN_DATE) DESC, BATCH_NAME asc ");
			
			NativeQuery<Object[]> query = HibernateUtil.getStatelessSession().createSQLQuery(queryBuilder.toString());
			if(!StringUtils.isEmpty(inBag.get("RUN_DATE").toString()))
				query.setParameter("RUN_DATE", inBag.get("RUN_DATE").toString());
			if(!StringUtils.isEmpty(inBag.get("RUN_TIME1").toString()))
				query.setParameter("RUN_TIME1", inBag.get("RUN_TIME1").toString());
			if(!StringUtils.isEmpty(inBag.get("RUN_TIME2").toString()))
				query.setParameter("RUN_TIME2", inBag.get("RUN_TIME2").toString());
			
			query.setParameter("dateParam", dateParam);

			
			List<Object[]> list = query.list();

			int index = 0;
			for (Object[] row : list) {
				outBag.put("MONITOR_TABLE", index, "ADI",getStringValue(row[0]));
				outBag.put("MONITOR_TABLE", index, "OBJID",getStringValue(row[1]));
				outBag.put("MONITOR_TABLE", index, "CALISMA_ZAMANI",getStringValue(row[2]));
				outBag.put("MONITOR_TABLE", index, "BASLANGIC_SAATI",getStringValue(row[3]));
				outBag.put("MONITOR_TABLE", index, "BITIS_SAATI",getStringValue(row[4]));
				outBag.put("MONITOR_TABLE", index, "CALISMA_MODU",getStringValue(row[5]));
				outBag.put("MONITOR_TABLE", index, "SONUC",getStringValue(row[6]));
				outBag.put("MONITOR_TABLE", index, "KULLANICI",getStringValue(row[7]));
				outBag.put("MONITOR_TABLE", index, "DETAY_DURUMU", ((BigDecimal) row[8]).compareTo(BigDecimal.ZERO) > 0 ? "VAR" : "YOK");
				outBag.put("MONITOR_TABLE", index, "INSTANCE", getStringValue(row[9]));

				index++;
			}
			outBag.put("BATCH_SIZE", outBag.getSize("MONITOR_TABLE"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
	
	protected static String getStringValue(Object object) {
		return object != null ? String.valueOf(object) : "";
	}

}
