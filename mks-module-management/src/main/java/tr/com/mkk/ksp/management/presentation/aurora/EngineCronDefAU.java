package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.quartz.CronExpression;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.engine.EngineConstant;
import tr.com.mkk.ksp.common.engine.EngineTimeRestriction;
import tr.com.mkk.ksp.common.engine.EngineUtil;
import tr.com.mkk.ksp.common.engine.orm.EngineCron;
import tr.com.mkk.ksp.common.engine.orm.EngineDefinition;
import tr.com.mkk.ksp.common.enums.EngineType;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;

public class EngineCronDefAU extends AuroraScreenUI {

	/**
	 * EngineDef ekranındaki ENGINE TABLOSUNU dolduran servis
	 * 
	 * @param inBag serviceName: MKK_COMMON_GET_ENGINE_DEFINITIONS_WITH_CRON
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_ENGINE_DEFINITIONS_WITH_CRON, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_ENGINE_DEFINITIONS_WITH_CRON)
	public static CSBag getEngineDefinitions(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			if (inBag.existsBagKey("PROCESS_TYPE") && StringUtils.equals(inBag.get("PROCESS_TYPE").toString(), "LC")) {
				Query<EngineCron> query = session.createQuery("select e from EngineCron e where e.engine.objid = :objid ");
				query.setParameter("objid", inBag.get("ENGINE_OID").toString());

				List<EngineCron> list = query.list();

				EngineCron engineCron;
				for (int i = 0; i < list.size(); i++) {
					engineCron = list.get(i);
					if (!outBag.existsBagKey("ENGINE_TITLE"))
						outBag.put("ENGINE_TITLE", engineCron.getEngine().getEngineName());

					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "OID", engineCron.getObjid());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "CRON", engineCron.getCronExpression());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "IS_DAILY", engineCron.getDaily());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "MAX_QUERY_COUNT", String.valueOf(engineCron.getMaxQueryCount()));

					if (StringUtils.equals(engineCron.getDaily(), "1")) {
						String startDate = MKKDateTimeUtil.formatAsDate() + MKKDateTimeUtil.formatDateTime(engineCron.getStartDate(), MKKDateTimeFormat.TimeWithHourMin);
						String endDate = MKKDateTimeUtil.formatAsDate() + MKKDateTimeUtil.formatDateTime(engineCron.getEndDate(), MKKDateTimeFormat.TimeWithHourMin);
						outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "START_DATE", startDate);
						outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "END_DATE", endDate);
					}
					else {
						outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "START_DATE", MKKDateTimeUtil.formatAsDateWithHourMinute(engineCron.getStartDate()));
						outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "END_DATE", MKKDateTimeUtil.formatAsDateWithHourMinute(engineCron.getEndDate()));
					}
				}
			}
			else {
				String engineType = inBag.get("ENGINE_TYPE").toString();

				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select ed from EngineDefinition ed where 1 = 1 ");
				queryBuilder.append("and ed.appVersion =:appVersion");

				if (StringUtils.isNotBlank(engineType))
					queryBuilder.append(" and ed.criticalStatus =:engineType ");

				queryBuilder.append(" order by ed.engineName ");

				Query<EngineDefinition> query = session.createQuery(queryBuilder.toString());
				query.setParameter("appVersion", KSPConstants.MKS3);
				
				if (StringUtils.isNotBlank(engineType))
					query.setParameter("engineType", engineType);

				EngineDefinition engineDefinition;
				List<EngineDefinition> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					engineDefinition = list.get(i);

					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "OBJID", engineDefinition.getObjid());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "ENGINE_NAME", engineDefinition.getEngineName());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "SERVICE_NAME", engineDefinition.getMksService());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "SERVICE_OID", engineDefinition.getMksService());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "ENGINE_ACTIVATION_STATUS", engineDefinition.getActivationStatus());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "CRITICAL_STATUS", engineDefinition.getCriticalStatus());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "EXECUTER_BEAN", engineDefinition.getExecuterBean());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Önceki bir Motor kaydını güncelleyen servis
	 * 
	 * @param inBag serviceName: MKK_PROCESS_ENGINE_DEFINITION
	 * @return outBag
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PROCESS_ENGINE_DEFINITION)
	public static CSBag processEngine(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String processType = inBag.get("PROCESS_TYPE").toString();

			if (StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_ADD_CRON)) {
				if (!inBag.existsBagKey("MAX_QUERY_COUNT") || StringUtils.isEmpty(inBag.get("MAX_QUERY_COUNT").toString()))
					ExceptionHandler.throwCSException("Okunacak Kayıt Sayısı alanı boş bırakılamaz.");

				if (StringUtils.equals(inBag.get("MAX_QUERY_COUNT").toString(), "0"))
					ExceptionHandler.throwCSException("Okunacak Kayıt Sayısı alanına 0 dan farklı bir değer giriniz.");
			}

			// Oncelikle mesaj alinma islemi yapilir
			String purpose = "";
			if (StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_UPDATE) || StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_ACTIVE_PASSIVE))
				purpose = EngineConstant.MSG_PURPOSE_UPDATE;
			else if (StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_DELETE) || StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_DELETE_CRON))
				purpose = EngineConstant.MSG_PURPOSE_DELETE;
			else if (StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_ADD) || StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_ADD_CRON))
				purpose = EngineConstant.MSG_PURPOSE_ADD;

			SP engineDefServiceSP = new SP();
			engineDefServiceSP.impose(inBag.expose());

			SP messageSP = createMessage(inBag, KSPConstants.MANAGE, purpose);
			messageSP.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, 0);
			engineDefServiceSP.putAll(messageSP);
			engineDefServiceSP.put(KSPParameterConstants.PARAM_KEY_APP_VERSION, KSPConstants.MKS3);

			if (StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_DELETE) || StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_DELETE_CRON)) {
				engineDefServiceSP.setServiceName(MksServiceEnum.DELETE_ENGINE_DEFINITION);
			}
			else {
				if (StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_ACTIVE_PASSIVE)) {
					return activatePassivateEngines(inBag, outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
				}
				else {
					if (StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_ADD) || StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_ADD_CRON))
						engineDefServiceSP.setServiceName(MksServiceEnum.ADD_ENGINE_DEFINITION);
					else if (StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_UPDATE))
						engineDefServiceSP.setServiceName(MksServiceEnum.UPDATE_ENGINE_DEFINITION);

					if (StringUtils.equals(inBag.get("PROCESS_TYPE").toString(), EngineConstant.PROCESS_TYPE_ADD_CRON)
					        && !org.quartz.CronExpression.isValidExpression(inBag.get("ENGINE_PERIOD").toString()))
						ExceptionHandler.throwCSException("Cron expression tanımı doğru olmalıdır.");
				}
			}

			ServiceExecuter.executeInNewTx(engineDefServiceSP);

			// Refresh Engine Cache
			CacheUtil.refreshCache(EngineDefinition.class);

			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e.getMessage());
		}

		return outBag;
	}

	/**
	 * EngineDef ekranındaki İLGİLİ MOTORUN ZAMAN KISITLAMALARINI DOLDURAN AURORA SERVİSİ
	 * 
	 * @param inBag serviceName: MKK_GET_ENGINE_TIME_RESTRICTION MKK_COMMON_GET_ENGINE_TIME_RESTRICTION
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_ENGINE_TIME_RESTRICTION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_ENGINE_TIME_RESTRICTION)
	public static CSBag getEngineTimeRestrictions(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String objid = inBag.get("OBJID").toString();
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			EngineDefinition engineDef = session.get(EngineDefinition.class, objid);
			if (StringUtils.isEmpty(engineDef.getTimeRestriction()))
				return outBag;

			String[] timeRestrictions = engineDef.getTimeRestriction().split(EngineTimeRestriction.TIME_RESTRICTION_RECORD_SEPERATOR);
			EngineTimeRestriction temp = new EngineTimeRestriction();
			for (int i = 0; i < timeRestrictions.length; i++) {
				temp.initFields(timeRestrictions[i]);
				outBag.put(EngineConstant.PARAM_ENGINE_TIME_RESTRICTIONS_LIST, i, "KEY_CODE", temp.getKeyCode());

				outBag.put(EngineConstant.PARAM_ENGINE_TIME_RESTRICTIONS_LIST, i, "START_TIME", temp.getStartHour() + ":" + temp.getStartMinute() + ":" + temp.getStartSecond());
				outBag.put(EngineConstant.PARAM_ENGINE_TIME_RESTRICTIONS_LIST, i, "START_HOUR", temp.getStartHour());
				outBag.put(EngineConstant.PARAM_ENGINE_TIME_RESTRICTIONS_LIST, i, "START_MINUTE", temp.getStartMinute());
				outBag.put(EngineConstant.PARAM_ENGINE_TIME_RESTRICTIONS_LIST, i, "START_SECOND", temp.getStartSecond());

				outBag.put(EngineConstant.PARAM_ENGINE_TIME_RESTRICTIONS_LIST, i, "END_TIME", temp.getEndHour() + ":" + temp.getEndMinute() + ":" + temp.getEndSecond());
				outBag.put(EngineConstant.PARAM_ENGINE_TIME_RESTRICTIONS_LIST, i, "END_HOUR", temp.getEndHour());
				outBag.put(EngineConstant.PARAM_ENGINE_TIME_RESTRICTIONS_LIST, i, "END_MINUTE", temp.getEndMinute());
				outBag.put(EngineConstant.PARAM_ENGINE_TIME_RESTRICTIONS_LIST, i, "END_SECOND", temp.getEndSecond());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * BİR MOTORA AİT OLAN ZAMAN KISITLAMASINI GÜNCELLEYEN AURORA SERVİSİ
	 * 
	 * @param inBag serviceName: MKK_PROCESS_ENGINE_TIME_RESTRICTION
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PROCESS_ENGINE_TIME_RESTRICTION)
	public static CSBag processTimeRestriction(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			validateTimeRestriction(inBag);

			String process = inBag.get("PROCESS").toString();

			SP engineTimeServiceSP = new SP();
			engineTimeServiceSP.impose(inBag.expose());

			// Oncelikle mesaj alinma islemi yapilir
			String purpose = "";
			if (StringUtils.equals(process, EngineConstant.PROCESS_TYPE_UPDATE)) {
				purpose = EngineConstant.MSG_PURPOSE_UPDATE_TIME_RESTRICTION;
				engineTimeServiceSP.setServiceName(MksServiceEnum.UPDATE_ENGINE_TIME_RESTRICTION);
			}
			else if (StringUtils.equals(process, EngineConstant.PROCESS_TYPE_DELETE)) {
				purpose = EngineConstant.MSG_PURPOSE_DELETE_TIME_RESTRICTION;
				engineTimeServiceSP.setServiceName(MksServiceEnum.DELETE_ENGINE_TIME_RESTRICTION);
			}
			else if (StringUtils.equals(process, EngineConstant.PROCESS_TYPE_ADD)) {
				purpose = EngineConstant.MSG_PURPOSE_ADD_TIME_RESTRICTION;
				engineTimeServiceSP.setServiceName(MksServiceEnum.ADD_ENGINE_TIME_RESTRICTION);
			}

			SP messageSP = createMessage(inBag, KSPConstants.MANAGE, purpose);
			messageSP.put("ORDER_INDEX", 0);

			engineTimeServiceSP.putAll(messageSP);

			ServiceExecuter.executeInNewTx(engineTimeServiceSP);

			// Hatasız çalıştığı için ekrana mesaj gönderilir.
			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Cron to time dönüşümü yapar. AURORA SERVICE : MKK_ENGINE_DEF_SIMULATE_CRON
	 * 
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ENGINE_DEF_SIMULATE_CRON, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ENGINE_DEF_SIMULATE_CRON)
	public static CSBag simulateCron(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP sp = new SP();
			if ("1".equals(inBag.get("FOR_CURRENT_CRON").toString()))
				cronValidation(inBag.get("CRON_EXPRESSION").toString());

			SPUtil.copyValuesIntoSP(inBag, sp, new String[] { "CRON_EXPRESSION", "START_DATE", "END_DATE", "FOR_CURRENT_CRON" });
			sp.setServiceName(MksServiceEnum.SERVICE_ENGINE_GET_SCHEDULED_TIMES);
			sp = ServiceExecuter.execute(sp);
			outBag = SPUtil.copySPIntoCSBag(sp);
		}
		catch (KSPException ke) {
			ExceptionHandler.throwCSException(ke);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_RESET_ENGINE)
	public static CSBag resetEngine(CSBag inbag) throws CSException {
		try {
			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			String criticalStatus = inbag.get("CRITICAL_STATUS").toString();
			EngineUtil.resetEngineScheduler(criticalStatus, userCode);

			EngineType engineType = EngineType.getEngineTypeFromDBColumnValue(criticalStatus);

			createScreenMessage(inbag, engineType.getEngineDesc() + " motor altyapı resetleme işleminiz başlatılmıştır.\nİşlem tamamlandığında bilgilendirme yapılacaktır.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return inbag;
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

	private static void validateTimeRestriction(CSBag inBag) throws CSException {
		try {
			checkFields(inBag, new String[] { "START_HOUR", "START_MINUTE", "START_SECOND", "END_HOUR", "END_MINUTE", "END_SECOND" },
			        new String[] { "Başlangıç Saati", "Başlangıç Dakikası", "Başlangıç Saniyesi", "Bitiş Saati", "Bitiş Dakikası", "Bitiş Saniyesi" });

			EngineTimeRestriction engineTimeRestriction = new EngineTimeRestriction();
			engineTimeRestriction.setStartHour(inBag.get("START_HOUR").toString());
			engineTimeRestriction.setStartMinute(inBag.get("START_MINUTE").toString());
			engineTimeRestriction.setStartSecond(inBag.get("START_SECOND").toString());
			engineTimeRestriction.setEndHour(inBag.get("END_HOUR").toString());
			engineTimeRestriction.setEndMinute(inBag.get("END_MINUTE").toString());
			engineTimeRestriction.setEndSecond(inBag.get("END_SECOND").toString());
			engineTimeRestriction.setKeyCode(inBag.get("KEY_CODE").toString());

			if (MKKDateTimeUtil.isAfterTime(engineTimeRestriction.getStartTime(), engineTimeRestriction.getEndTime())) {
				ExceptionHandler.throwCSException("Başlangıç zamanı bitiş zamanından büyük olamaz.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}

	private static void checkFields(CSBag csbag, String[] keyCode, String[] keyLabel) throws CSException {
		try {
			for (int i = 0; i < keyCode.length; i++) {
				if (!csbag.existsBagKey(keyCode[i]) || StringUtils.isEmpty(csbag.get(keyCode[i]).toString()))
					ExceptionHandler.throwCSException(keyLabel[i] + " bilgisi dolu olmalıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

	}

	private static CSBag activatePassivateEngines(CSBag inBag, CSBag outBag, String messageOid) throws Exception {
		SP activePassiveServiceSP = new SP();
		activePassiveServiceSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, messageOid);
		activePassiveServiceSP.setServiceName(MksServiceEnum.ACTIVE_PASSIVE_ENGINE);
		boolean isRecordSelected = false;
		boolean isActivate = inBag.existsBagKey("ACTIVATE");

		for (int i = 0; i < inBag.getSize(EngineConstant.PARAM_ENGINE_DEF_LIST); ++i) {
			if (inBag.get(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "CHECK").toString().equals("1")) {
				isRecordSelected = true;

				if (!(isActivate && inBag.get(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "ENGINE_ACTIVATION_STATUS").toString().equals(KSPConstants.ACTIVE)
				        || !isActivate && inBag.get(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "ENGINE_ACTIVATION_STATUS").toString().equals(KSPConstants.PASSIVE))) {

					if (isActivate)
						activePassiveServiceSP.put("ACTIVATE", true);

					activePassiveServiceSP.put("OBJID", inBag.get(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "OBJID").toString());
					ServiceExecuter.executeInNewTx(activePassiveServiceSP);
				}
			}
		}

		if (!isRecordSelected)
			ExceptionHandler.throwCSException("İşlem yapabilmek için lütfen en az 1 kayıt seçiniz");

		createScreenMessage(outBag, "Seçilen motorlar başarıyla " + (isActivate ? "aktifleştirilmiştir." : "pasifleştirilmiştir"));

		// Refresh Engine Cache
		CacheUtil.refreshCache(EngineDefinition.class);

		return outBag;
	}
}