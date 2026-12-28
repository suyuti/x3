package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACTIVATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACTIVATION_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APP_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CRITICAL_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENGINE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENGINE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXECUTER_BEAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATED_FIELD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATED_ROW_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ENGINE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.QuartzUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.engine.EngineConstant;
import tr.com.mkk.ksp.common.engine.EngineTimeRestriction;
import tr.com.mkk.ksp.common.engine.EngineUtil;
import tr.com.mkk.ksp.common.engine.orm.EngineCron;
import tr.com.mkk.ksp.common.engine.orm.EngineDefinition;
import tr.com.mkk.ksp.common.engine.orm.EngineDefinitionLog;
import tr.com.mkk.ksp.common.engine.orm.EngineStatus;
import tr.com.mkk.ksp.common.enums.EngineExecuterBean;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Management)
public class EngineCronDef {

	/**
	 * Önceki bir Motor kaydını güncelleyen servis
	 * 
	 * @param spIn serviceName: UPDATE_ENGINE_DEFINITION
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.UPDATE_ENGINE_DEFINITION)
	public SP updateEngineDef(SP spIn) throws KSPException {
		try {
			String objId             = spIn.getAsString(PARAM_KEY_OBJID);
			String engineName        = spIn.getAsString(PARAM_KEY_ENGINE_NAME);
			String serviceName       = spIn.getAsString(PARAM_KEY_SERVICE_NAME);
			String activationStatus  = spIn.getAsString(PARAM_KEY_ACTIVATION_STATUS);
			String newCriticalStatus = spIn.getAsString(PARAM_KEY_CRITICAL_STATUS);
			String executerBean      = spIn.getAsString(PARAM_KEY_EXECUTER_BEAN);

			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			EngineDefinition engineDef = getEngineDef(objId);

			String oldEngineName       = engineDef.getEngineName();
			String oldServiceName      = engineDef.getMksService();
			String oldActivationStatus = engineDef.getActivationStatus();
			String oldCriticalStatus   = engineDef.getCriticalStatus();

			engineDef.setEngineName(engineName);
			engineDef.setMksService(serviceName);
			engineDef.setActivationStatus(activationStatus);
			engineDef.setOpDate(new MKKDateTime().getDateTime());
			engineDef.setCriticalStatus(newCriticalStatus);
			engineDef.setExecuterBean(executerBean);
			session.update(engineDef);
			session.flush();

			if (!StringUtils.equals(oldCriticalStatus, newCriticalStatus))
				callEngineDefLogService(objId, newCriticalStatus, oldCriticalStatus, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), "CRITICAL_STATUS");

			if (!StringUtils.equals(oldEngineName, engineName))
				callEngineDefLogService(objId, engineName, oldEngineName, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), "ENGINE_NAME");

			if (!StringUtils.equals(oldActivationStatus, activationStatus))
				callEngineDefLogService(objId, activationStatus, oldActivationStatus, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), "ACTIVATION_STATUS");

			if (!StringUtils.equals(oldServiceName, serviceName))
				callEngineDefLogService(objId, serviceName, oldServiceName, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), "SERVICE_NAME");

			// kritiklik değiştiği durum
			if (!newCriticalStatus.equals(oldCriticalStatus)) 
				EngineUtil.deleteJob(oldCriticalStatus, engineDef.getObjid());
			
			
			// Reset job
			EngineUtil.resetJob(newCriticalStatus, engineDef.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.ACTIVE_PASSIVE_ENGINE)
	public SP activePassiveEngine(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			EngineDefinition engineDefinition = CacheHelper.getCacheByOid(spin.getAsString(PARAM_KEY_OBJID), EngineDefinition.class);
			
			String currentStatus = engineDefinition.getActivationStatus();

			engineDefinition.setActivationStatus(KSPConstants.PASSIVE);
			if (spin.existsKey(PARAM_KEY_ACTIVATE))
				engineDefinition.setActivationStatus(KSPConstants.ACTIVE);
			
			session.update(engineDefinition);
			session.flush();
			
			// Add EngineDefLog
			callEngineDefLogService(engineDefinition.getObjid(), engineDefinition.getActivationStatus(), currentStatus, spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), "ACTIVATION_STATUS");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * ENGINE_DEFS tablosundaki güncellemelerde ENGINE_DEFS_LOGS adlı tabloya kayıt atılması
	 * 
	 * @param spIn serviceName: ADD_ENGINE_DEFINITION_LOG
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ADD_ENGINE_DEFINITION_LOG)
	public SP addEngineDefsLog(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			EngineDefinitionLog engineDefinitionLog = new EngineDefinitionLog();

			engineDefinitionLog.setUpdateField(spIn.getAsString(PARAM_KEY_UPDATED_FIELD));
			engineDefinitionLog.setOldValue(spIn.getAsString(PARAM_KEY_OLD_VALUE));
			engineDefinitionLog.setNewValue(spIn.getAsString(PARAM_KEY_NEW_VALUE));
			engineDefinitionLog.setMsgIdOid(spIn.getAsString(PARAM_KEY_MSG_ID_OID));
			engineDefinitionLog.setUpdatedRowOid(spIn.getAsString(PARAM_KEY_UPDATED_ROW_OID));
			engineDefinitionLog.setLogDate(new MKKDateTime().getDateTime());

			session.save(engineDefinitionLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Yeni bir Motor kaydı ekleyen servis
	 * 
	 * @param spIn serviceName: ADD_ENGINE_DEFINITION
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ADD_ENGINE_DEFINITION)
	public SP addEngineDef(SP spIn) throws KSPException {

		EngineDefinition engineDef = null;
		try {

			String processType = spIn.getAsString(PARAM_KEY_PROCESS_TYPE);

			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			if (StringUtils.equals(processType, EngineConstant.PROCESS_TYPE_ADD_CRON)) {

				String engineDefOid = spIn.getAsString("ENGINE_DEF_OID");
				String period = spIn.getAsString("ENGINE_PERIOD");
				BigDecimal maxQueryCount = spIn.existsAndNotBlank(PARAM_KEY_MAX_QUERY_COUNT) ? spIn.get(PARAM_KEY_MAX_QUERY_COUNT).toBigDecimal() : new BigDecimal(99999);
				String startDate = spIn.getAsString("START_DATE");
				String endDate = spIn.getAsString("END_DATE");
				String isDaily = spIn.getAsString("IS_DAILY");

				engineDef = session.get(EngineDefinition.class, engineDefOid);

				EngineCron engineCron = new EngineCron();
				engineCron.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				engineCron.setEngine(engineDef);
				engineCron.setMaxQueryCount(maxQueryCount);
				engineCron.setCronExpression(period);
				engineCron.setDaily(isDaily);
				if (StringUtils.isNotBlank(startDate))
					engineCron.setStartDate(MKKDateTimeUtil.parseAsDate(startDate, MKKDateTimeFormat.DateWithHourMin));
				if (StringUtils.isNotBlank(endDate))
					engineCron.setEndDate(MKKDateTimeUtil.parseAsDate(endDate, MKKDateTimeFormat.DateWithHourMin));

				if (!StringUtils.isBlank(startDate) && !StringUtils.isBlank(endDate) && Long.parseLong(startDate) > Long.parseLong(endDate))
					throw new KSPException("Bitiş zamanı başlangıç zamanından önce olamaz.");

				if ((StringUtils.isBlank(startDate) && !StringUtils.isBlank(endDate)) || (StringUtils.isBlank(endDate) && !StringUtils.isBlank(startDate)))
					throw new KSPException("Başlangıç ve bitiş zamanını birlikte giriniz.");

				if (isDaily.equals("1")) {
					if (StringUtils.isBlank(startDate) || StringUtils.isBlank(endDate) || StringUtils.equals(startDate, endDate) ||
							!(StringUtils.equals(MKKDateTimeUtil.formatDateTime(engineCron.getStartDate(), MKKDateTimeFormat.MKKDate),
									MKKDateTimeUtil.formatDateTime(engineCron.getEndDate(), MKKDateTimeFormat.MKKDate))
									&&
									StringUtils.equals(MKKDateTimeUtil.formatAsMKKDate(), MKKDateTimeUtil.formatDateTime(engineCron.getStartDate(), MKKDateTimeFormat.MKKDate)))) {
						throw new KSPException("Günlük cron seçili ise başlangıç ve bitiş tarihi[dd.mm.yyyy] eşit, bugüne ait ve zamanları farklı olmalıdır.");
					}
				}

				Query<?> query = session.createQuery(
						"select ec from EngineCron ec where ec.engine.objid = :engineDefObjid and ("
								+ "(ec.cronExpression = :cronExpression and ec.startDate is null and ec.endDate is null and :isDaily <> '1' ) or "
								+ "(:startDate = to_char(ec.startDate, 'ddMMyyyyHH24mi') and "
								+ "ec.startDate is not null and :endDate = to_char(ec.endDate, 'ddMMyyyyHH24mi') and "
								+ "ec.endDate is not null) or "
								+ "(ec.startDate is null and :startDate is null and ec.endDate is null and :endDate is null) or"
								+ "(ec.daily=:isDaily and to_char(ec.startDate, 'HH24mi') =:startTime and to_char(ec.endDate, 'HH24mi') =:endTime )) ");
				query.setParameter("cronExpression", period);
				query.setParameter("engineDefObjid", engineDef.getObjid());
				query.setParameter("startDate", startDate);
				query.setParameter("endDate", endDate);
				query.setParameter("isDaily", isDaily);
				query.setParameter("startTime", MKKDateTimeUtil.formatDateTime(engineCron.getStartDate(), MKKDateTimeFormat.TimeWithHourMin));
				query.setParameter("endTime", MKKDateTimeUtil.formatDateTime(engineCron.getStartDate(), MKKDateTimeFormat.TimeWithHourMin));

				if (!query.list().isEmpty())
					throw new KSPException("Eklemek istediğiniz cron tanımı sistemde vardır.");

				engineDef.getEngineCrons().add(engineCron);
				session.save(engineCron);
				session.saveOrUpdate(engineDef);
				session.flush();
			}

			else {
				String engineName = spIn.getAsString(PARAM_KEY_ENGINE_NAME);
				String serviceName = spIn.getAsString(PARAM_KEY_SERVICE_NAME);
				String activationStatus = spIn.getAsString(PARAM_KEY_ACTIVATION_STATUS);
				String criticalStatus = spIn.getAsString(PARAM_KEY_CRITICAL_STATUS);
				String executerBean = spIn.getAsString(PARAM_KEY_EXECUTER_BEAN);
				String appVersion = spIn.getAsString(PARAM_KEY_APP_VERSION);

				engineDef = new EngineDefinition();
				engineDef.setEngineName(engineName);
				engineDef.setMksService(serviceName);
				engineDef.setActivationStatus(activationStatus);
				engineDef.setOpDate(new MKKDateTime().getDateTime());
				engineDef.setCriticalStatus(criticalStatus);
				engineDef.setExecuterBean(executerBean);
				engineDef.setAppVersion(appVersion);
				session.save(engineDef);
				session.flush();

				EngineStatus engineStatus = new EngineStatus();
				engineStatus.setEngineDefOid(engineDef.getObjid());
				engineStatus.setStatus(KSPConstants.STARTED);
				engineStatus.setOpDate(new MKKDateTime().getDateTime());
				session.save(engineStatus);
				session.flush();
			}

			// Reset Engine
			EngineUtil.resetJob(engineDef);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP().put(PARAM_KEY_OBJID, engineDef.getObjid());
	}

	/**
	 * Motor kaydı silen servis
	 * 
	 * @param spIn serviceName: DELETE_ENGINE_DEFINITION
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DELETE_ENGINE_DEFINITION)
	public SP deleteEngineDef(SP spIn) throws KSPException {
		try {
			String engineDefOid = spIn.getAsString(PARAM_KEY_OBJID);
		
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			EngineDefinition engineDef = getEngineDef(engineDefOid);
			
			if (StringUtils.equals(spIn.getAsString(PARAM_KEY_PROCESS_TYPE), EngineConstant.PROCESS_TYPE_DELETE_CRON)) {
				boolean isCronSelected = false;
				List<String> engineCronOidList = new ArrayList<>();
				for (int i = 0; i < spIn.getSize(PARAM_KEY_LIST); i++) {
					if (spIn.get(PARAM_KEY_LIST, i, PARAM_KEY_CHECK).toBoolean()) {
						engineCronOidList.add(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_OID));
						isCronSelected = true;
					}
				}

				if (isCronSelected) {
					// Delete selected EngineCrons
					deleteEngineCrons(engineCronOidList, "");
					
					// Reset Engine
					EngineUtil.resetJob(engineDef);
				} 
				else
					throw new KSPException(ErrorConstants.MV01_errorCode, "En az bir adet kayıt seçilmelidir.");
			}
			else {
				// Delete EngineCrons of engineDef
				deleteEngineCrons(null, engineDef.getObjid());

				EngineStatus engineStatus = getEngineStatus(engineDef.getObjid());
				if (engineStatus != null) {
					if ((StringUtils.equals(engineDef.getActivationStatus(), KSPConstants.ACTIVE) || StringUtils.equals(engineStatus.getStatus(), KSPConstants.WORKING)))
						throw new KSPException("Simek istediğiniz motor tanımı çalışır veya aktif durumda olmamalıdır.");

					engineStatus.setRecordStatus(KSPConstants.STATUS_DELETED);
					engineStatus.setOpDate(new MKKDateTime().getDateTime());
					
					session.update(engineStatus);
				}
				
				engineDef.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(engineDef);
				session.flush();

				// Delete Job
				EngineUtil.deleteJob(engineDef);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * Önceki bir Zaman Kısıtlamasını güncelleyen Servis
	 * 
	 * @param spIn serviceName:UPDATE_ENGINE_TIME_RESTRICTION
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.UPDATE_ENGINE_TIME_RESTRICTION)
	public SP updateEngineTimeRestriction(SP spIn) throws KSPException {
		return processEngineTimeRestriction(spIn, EngineTimeRestriction.PROCESS_TYPE_UPDATE);
	}

	/**
	 * Yeni bir Zaman Kısıtlaması ekleyen Servis
	 * 
	 * @param spIn serviceName: ADD_ENGINE_TIME_RESTRICTION
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ADD_ENGINE_TIME_RESTRICTION)
	public SP addEngineTimeRestriction(SP spIn) throws KSPException {
		return processEngineTimeRestriction(spIn, EngineTimeRestriction.PROCESS_TYPE_ADD);
	}

	/**
	 * Zaman Kısıtlaması silen Servis
	 * 
	 * @param spIn serviceName: DELETE_ENGINE_TIME_RESTRICTION
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DELETE_ENGINE_TIME_RESTRICTION)
	public SP deleteEngineTimeRestriction(SP spIn) throws KSPException {
		return processEngineTimeRestriction(spIn, EngineTimeRestriction.PROCESS_TYPE_DELETE);
	}

	/**
	 * <b>Servis adi: </b>SERVICE_ENGINE_GET_SCHEDULED_TIMES <br>
	 * <b>Amac: </b> Bir cron expression'ın hangi zamanlarda çalışacağını verilen tarih aralığına göre getirir. Eğer birden fazla cron girilmişse çakışma durumu da kontrol edilir. <br>
	 * <b>Input: </b>CRON_EXPRESSION, START_DATE, END_DATE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TABLE (SCHEDULED_DATE)
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spOut çıktı parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_ENGINE_GET_SCHEDULED_TIMES)
	public SP getScheduledTimes(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			List<Date> dateBag = new ArrayList<>();
			Date startDate = MKKDateTimeUtil.parseDateWithHourMinuteFormattedString(spin.getAsString("START_DATE"));
			Date endDate = MKKDateTimeUtil.parseDateWithHourMinuteFormattedString(spin.getAsString("END_DATE"));
			
			if ("1".equals(spin.get("FOR_CURRENT_CRON").toString())) {
				String[] cronExpArr = spin.getAsString("CRON_EXPRESSION").split("&");
				String cronExpression = null;
				if (endDate.getTime() < startDate.getTime())
					throw new KSPException("Başlangıç tarihi bitiş tarihinden küçük olmalıdır.");
				
				for (int j = 0; j < cronExpArr.length; j++) {
					cronExpression = cronExpArr[j].trim();
					dateBag.addAll(QuartzUtil.getScheduledDates(cronExpression, startDate, endDate));
				}

				Iterator<?> it = dateBag.iterator();
				int index = 0;
				while (it.hasNext()) {
					Date validDate = (Date) it.next();
					String dateMessage = MKKDateTimeUtil.formatAsDateTimeSlash((validDate));
					int count = Collections.frequency(dateBag, validDate);
					if (count > 1)
						dateMessage = dateMessage + "    Bu anda " + count + " Cron çakışmaktadır.";
					
					spOut.put(PARAM_KEY_TABLE, index++, PARAM_KEY_DATE, dateMessage);
				}
			}
			else {
				Calendar cal = Calendar.getInstance();
				cal.setTime(endDate);
				cal.add(Calendar.SECOND, 59);
				endDate = cal.getTime();
				Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
				
				@SuppressWarnings("unchecked")
				Query<EngineDefinition> query = session.createQuery("select engine from EngineDefinition engine where exists (select 1 from EngineCron ec where engine = ec.engine and ec.recordStatus = 'A' )");
				List<EngineDefinition> jobItems = query.list();
				
				int m = 0;
				List<Date> dateList = new ArrayList<>();
				for (int i = 0; i < jobItems.size(); i++) {
					EngineDefinition engineDef = jobItems.get(i);
					for (EngineCron engineCron : engineDef.getEngineCrons()) {

						String[] cronExpArr = engineCron.getCronExpression().trim().split("&");
						String cronExp = null;
						
						dateList.clear();
						for (int j = 0; j < cronExpArr.length; j++) {
							cronExp = cronExpArr[j].trim();
							dateList.addAll(QuartzUtil.getScheduledDates(cronExp, startDate, endDate));
						}
						for (int j = 0; j < dateList.size(); j++) {
							Date date = dateList.get(j);
							spOut.put(PARAM_KEY_TABLE, m, "CRON_EXPRESSION", engineCron.getCronExpression());
							spOut.put(PARAM_KEY_TABLE, m, PARAM_KEY_DATE, MKKDateTimeUtil.formatAsDateTimeSlash(date));
							spOut.put(PARAM_KEY_TABLE, m, "NAME", engineDef.getEngineName());
							m++;
						}
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * SERVICE_ENGINE_EXECUTE_JOB
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_ENGINE_EXECUTE_JOB)
	public SP executeEngineJob(SP spIn) throws KSPException {
		
		String jobOid = "";
		String runID = "";
		String activationStatus = "";
		String logPrefix  = "";
		String logPostfix = "";
		try {
			
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			jobOid = spIn.getAsString(PARAM_KEY_ENGINE_OID);
			String serverName = ConfigurationFacade.getInstance().getProperty("serverName", "", "general");
			String instanceId = ConfigurationFacade.getInstance().getProperty("instanceId", "", "general");

			EngineDefinition engineJob   = session.get(EngineDefinition.class, jobOid);
			EngineStatus engineStatusObj = getEngineStatus(engineJob.getObjid());

			MksServiceEnum serviceName = MksServiceEnum.valueOf(engineJob.getMksService());
			String engineName = engineJob.getEngineName();
			String engineStatus = engineStatusObj != null ? engineStatusObj.getStatus() : "";
			activationStatus = engineJob.getActivationStatus() != null ? engineJob.getActivationStatus() : "";

			logPrefix  = String.format("Engine [ %s ] with serviceName [ %s ] ", engineName, serviceName);
			logPostfix = String.format("InstanceId [ %s ] in server [ %s ] ", instanceId, serverName);
					
			if (engineStatus.equals(KSPConstants.STOPPED)) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "service was stopped. It has been skipped. " + logPostfix);
			}
			else {
				if (engineJob.getActivationStatus().equals(KSPConstants.ACTIVE)) {

					if (!isTimeRestricted(engineJob)) {
						MkkLogger.log(MkkLevel.INFO, logPrefix + "service started. " + logPostfix);

						// Start log
						runID = logEngineRun(jobOid, activationStatus, null, 0);
						spIn.put("ENGINE_ACTIVATION_STATUS", activationStatus);
						spIn.put("ENGINE_RUN_ID", runID);

						// Update engine status to W
						updateEngineStatus(jobOid, KSPConstants.WORKING);

						// Execute engine service
						SP sp = new SP();
						sp.setServiceName(serviceName);
						sp.put(PARAM_KEY_MAX_QUERY_COUNT, spIn.existsAndNotBlank(PARAM_KEY_MAX_QUERY_COUNT) ? spIn.getAsString(PARAM_KEY_MAX_QUERY_COUNT) : "999999");
						EngineExecuterBean executerBean = EngineExecuterBean.getExecuterBeanFromDBColumnValue(engineJob.getExecuterBean());
						EngineUtil.executeEngineJob(executerBean, sp);

						int size = sp.getIntOrZero(KSPConstants.JOB_QUERY_SIZE);
						// Update engine status to S
						updateEngineStatus(jobOid, KSPConstants.STARTED);

						// Finish log
						logEngineRun(jobOid, activationStatus, runID, size);

						MkkLogger.log(MkkLevel.INFO, logPrefix + "engine end time logging finished. " + logPostfix);
					}
					else {
						logEngineRunForUnWorkingCases(jobOid, KSPConstants.TIME_RESTRICTED);

						MkkLogger.log(MkkLevel.INFO, logPrefix + "service is restricted by time. It has been skipped. " + logPostfix);
					}
				}
				else {
					MkkLogger.log(MkkLevel.INFO, logPrefix + "service is not active. It has been skipped. " + logPostfix);
					logEngineRunForUnWorkingCases(jobOid, activationStatus);
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "Error occoured !!! >> " + logPrefix + logPostfix, e);

			// Update engine status to S
			updateEngineStatus(jobOid, KSPConstants.STARTED);

			// Finish log
			logEngineRun(jobOid, activationStatus, runID, 0);
		}

		return new SP();
	}

	/**
	 * Bir Motor kaydının durumunu güncelleyen servis
	 * 
	 * @param spIn serviceName: COMMON_UPDATE_ENGINE_STATUS
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_ENGINE_STATUS)
	public SP updateEngineStatus(SP spIn) throws KSPException {
		try {
			String objId = spIn.getAsString(PARAM_KEY_OBJID);
			String status = spIn.getAsString("ENGINE_STATUS");

			EngineStatus engineStatus = getEngineStatus(objId);
			
			if(engineStatus != null) {
				engineStatus.setStatus(status);
				engineStatus.setOpDate(new MKKDateTime().getDateTime());

				Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
				session.update(engineStatus);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	private SP processEngineTimeRestriction(SP spIn, String processType) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			EngineDefinition engineDef = getEngineDef(spIn.getAsString(PARAM_KEY_ENGINE_OID));

			String currentTimeRestriction = engineDef.getTimeRestriction();
			if (currentTimeRestriction == null)
				currentTimeRestriction = "";

			EngineTimeRestriction engineTimeRestriction = new EngineTimeRestriction();
			engineTimeRestriction.setStartHour(spIn.getAsString("START_HOUR"));
			engineTimeRestriction.setStartMinute(spIn.getAsString("START_MINUTE"));
			engineTimeRestriction.setStartSecond(spIn.getAsString("START_SECOND"));
			engineTimeRestriction.setEndHour(spIn.getAsString("END_HOUR"));
			engineTimeRestriction.setEndMinute(spIn.getAsString("END_MINUTE"));
			engineTimeRestriction.setEndSecond(spIn.getAsString("END_SECOND"));
			engineTimeRestriction.setKeyCode(spIn.getAsString("KEY_CODE"));

			if (StringUtils.equals(processType, EngineTimeRestriction.PROCESS_TYPE_UPDATE)) {
				if (StringUtils.isNotBlank(currentTimeRestriction)) {
					String[] timeRestrictions = currentTimeRestriction.split(EngineTimeRestriction.TIME_RESTRICTION_RECORD_SEPERATOR);
					
					EngineTimeRestriction temp = new EngineTimeRestriction();
					StringBuilder buf = new StringBuilder();
					for (String timeRestriction : timeRestrictions) {
						temp.initFields(timeRestriction);
						if (temp.getKeyCode().equals(engineTimeRestriction.getKeyCode())) {
							temp = engineTimeRestriction;
						}

						buf.append(temp.toString() + EngineTimeRestriction.TIME_RESTRICTION_RECORD_SEPERATOR);
					}
					currentTimeRestriction = buf.toString();
					currentTimeRestriction = currentTimeRestriction.substring(0, currentTimeRestriction.length() - 1);
				}
			}
			else if (StringUtils.equals(processType, EngineTimeRestriction.PROCESS_TYPE_DELETE)) {
				String deletedStr = engineTimeRestriction.toString();
				if (StringUtils.isNotBlank(currentTimeRestriction)) {
					if (currentTimeRestriction.contains(deletedStr.concat(EngineTimeRestriction.TIME_RESTRICTION_RECORD_SEPERATOR)))
						currentTimeRestriction = currentTimeRestriction.replaceAll(deletedStr.concat(EngineTimeRestriction.TIME_RESTRICTION_RECORD_SEPERATOR), "");
					else
						currentTimeRestriction = currentTimeRestriction.replaceAll(deletedStr, "");
				}
			}
			else if (StringUtils.equals(processType, EngineTimeRestriction.PROCESS_TYPE_ADD)) {
				if (currentTimeRestriction.length() > 0 && !currentTimeRestriction.endsWith(EngineTimeRestriction.TIME_RESTRICTION_RECORD_SEPERATOR))
					currentTimeRestriction += EngineTimeRestriction.TIME_RESTRICTION_RECORD_SEPERATOR;

				engineTimeRestriction.setKeyCode(UUID.randomUUID().toString());
				currentTimeRestriction += engineTimeRestriction.toString();
			}

			if (!StringUtils.equals(engineDef.getTimeRestriction(), currentTimeRestriction))
				callEngineDefLogService(spIn.getAsString(PARAM_KEY_ENGINE_OID), currentTimeRestriction, engineDef.getTimeRestriction(), spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), "TIME_RESTRICTIONS");

			engineDef.setTimeRestriction(currentTimeRestriction);

			session.save(engineDef);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	private static boolean isTimeRestricted(EngineDefinition engineDefinition) {
		try {
			if (engineDefinition == null || StringUtils.isEmpty(engineDefinition.getTimeRestriction()))
				return false;

			String[] timeRestrictions = engineDefinition.getTimeRestriction().split(EngineTimeRestriction.TIME_RESTRICTION_RECORD_SEPERATOR);
			EngineTimeRestriction temp = new EngineTimeRestriction();
			MKKDateTime now = new MKKDateTime(false);
			for (String timeRestriction : timeRestrictions) {
				temp.initFields(timeRestriction);
				if (temp.getStartHour() == null)
					MkkLogger.log(MkkLevel.WARN, "[ " + engineDefinition.getEngineName() + " ] için yapısal olarak geçersiz kısıt (time restriction) bulunmaktadır ! Kısıt : " + timeRestriction);
				else if (MKKDateTimeUtil.isBetweenTime(now, temp.getStartTime(), temp.getEndTime()))
					return true;
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			return false;
		}
		
		return false;
	}
	
	private void callEngineDefLogService(String rowObjId, String newValue, String oldValue, String msgIdOid, String fieldName) throws KSPException {
		try {
			SP serviceSP = new SP();
			serviceSP.put(PARAM_KEY_NEW_VALUE, newValue);
			serviceSP.put(PARAM_KEY_OLD_VALUE, oldValue);
			serviceSP.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
			serviceSP.put(PARAM_KEY_UPDATED_FIELD, fieldName);
			serviceSP.put(PARAM_KEY_UPDATED_ROW_OID, rowObjId);

			serviceSP.setServiceName(MksServiceEnum.ADD_ENGINE_DEFINITION_LOG);
			ServiceExecuter.executeInNewTx(serviceSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private void updateEngineStatus(String engineOid, String status) throws KSPException {
		SP statusSP;
		try {
			statusSP = new SP();
			statusSP.setServiceName(MksServiceEnum.COMMON_UPDATE_ENGINE_STATUS);
			statusSP.put(PARAM_KEY_OBJID, engineOid);
			statusSP.put("ENGINE_STATUS", status);
			ServiceExecuter.executeInNewTx(statusSP);
		}catch(Exception e) {
			MkkLogger.log(MkkLevel.WARN, "updateEngineStatus >> error: ", e);
		}

	}

	private String logEngineRun(String engineOid, String activationStatus, String runID, int size) throws KSPException {
		SP service;
		try {
			service = new SP();
			service.setServiceName(MksServiceEnum.LOG_ENGINE_RUN);
			service.put(PARAM_KEY_ACTIVATION_STATUS, activationStatus);
			service.put(PARAM_KEY_ENGINE_OID, engineOid);
			service.put("INSTANCE", EngineUtil.getInstanceId());
			service.put(KSPConstants.JOB_QUERY_SIZE, size);
			if (StringUtils.isNotEmpty(runID))
				service.put(PARAM_KEY_RUN_ID, runID);
	
			SP spResult = ServiceExecuter.executeInNewTx(service);
	
			if (spResult.existsKey(PARAM_KEY_RUN_ID))
				runID = spResult.getAsString(PARAM_KEY_RUN_ID);
		}catch(Exception e) {
			MkkLogger.log(MkkLevel.WARN, "logEngineRun >> error: ", e);
		}
		return runID;
	}

	private void logEngineRunForUnWorkingCases(String engineOid, String activationStatus) throws KSPException {
		// Start log
		String runID = logEngineRun(engineOid, activationStatus, null, 0);

		// Finish log
		logEngineRun(engineOid, activationStatus, runID, 0);
	}

	@SuppressWarnings("unchecked")
	private EngineStatus getEngineStatus(String engineOid) throws DaoException {
		Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

		Query<EngineStatus> queryEngineStatus = session.createQuery("select es from EngineStatus es where es.engineDefOid = :engineDefOid ");
		queryEngineStatus.setParameter("engineDefOid", engineOid);
		List<EngineStatus> list = queryEngineStatus.list();

		if (!list.isEmpty())
			return list.get(0);

		return null;
	}

	private static EngineDefinition getEngineDef(String engineDefOid) throws DaoException, KSPException {
		EngineDefinition engineDef = HibernateUtil.getSession(KSPConstants.QuartzDS).get(EngineDefinition.class, engineDefOid);
		if (engineDef == null)
			throw new KSPException(ErrorConstants.MN23_errorCode, "Belirtilen motor tanımı bulunamadı.");
		
		return engineDef;
	}
	
	private static void deleteEngineCrons(List<String> objidList, String engineOid) throws DaoException {
		Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
		
		StringBuilder updateBuilder = new StringBuilder();
		updateBuilder.append("update EngineCron e set e.recordStatus = 'D' ");
		if(objidList != null)
			updateBuilder.append(" where e.objid in (:objidList) ");
		else
			updateBuilder.append(" where e.engine.objid = :engineOid ");
		
		Query<?> updateQuery = session.createQuery(updateBuilder.toString());
		if(objidList != null)
			updateQuery.setParameterList(QUERY_PARAM_OBJID_LIST, objidList);
		else
			updateQuery.setParameter(QUERY_PARAM_ENGINE_OID, engineOid);
		
		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteEngineCrons >> %d record(s) deleted", updatedRecordCount));
	}
}