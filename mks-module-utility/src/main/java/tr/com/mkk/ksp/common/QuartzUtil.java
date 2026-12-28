package tr.com.mkk.ksp.common;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.quartz.CronExpression;
import org.quartz.CronScheduleBuilder;
import org.quartz.CronTrigger;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.TriggerBuilder;
import org.quartz.TriggerKey;
import org.quartz.impl.calendar.DailyCalendar;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.batch.BatchJobRun;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.engine.EngineJobRun;
import tr.com.mkk.ksp.common.enums.BatchType;
import tr.com.mkk.ksp.common.enums.EngineType;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.JmsUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Quartz için ortak işlemleri yerine getiren sınıf
 * 
 * @author merden
 *
 */
public class QuartzUtil {

	public static final String SCHEDULER_BATCH_COMMAND_RESET = "SCHEDULER_BATCH_COMMAND_RESET";

	public static boolean isTriggerDefined(Scheduler scheduler, TriggerKey triggerKey) throws SchedulerException {
		return scheduler.checkExists(triggerKey);
	}

	/**
	 * Creates a jobDetail by adding given parameter.
	 * 
	 * @throws KSPException
	 */
	public static JobDetail addJob(String group, String jobName, Object enumObjectType) throws KSPException {
		JobDetail jobDetail = null;
		try {
			if (enumObjectType instanceof  BatchType)
				jobDetail = JobBuilder.newJob(BatchJobRun.class).withIdentity(jobName, group).storeDurably(true).build();
			else if (enumObjectType instanceof  EngineType)
				jobDetail = JobBuilder.newJob(EngineJobRun.class).withIdentity(jobName, group).storeDurably(true).build();
			else
				throw new IllegalArgumentException("enumObjectType is invalid!");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return jobDetail;
	}

	/**
	 * Creates a trigger and adds the job to the scheduler with existed Job.
	 * 
	 * @throws KSPException
	 */
	public static List<CronTrigger> addTrigger(Scheduler scheduler, String group, JobDetail jobDetail, String cronExp, JobDetail nextJobDetail, Long runTimeForward, boolean isInChain, Date startDate,
			Date endDate, BigDecimal maxQueryCount, String isDaily)
			throws KSPException {
		
		List<CronTrigger> triggerList = new ArrayList<>();
		try {
			if (null != cronExp) {

				if (!isInChain) {
					CronTrigger trigger;
					TriggerKey triggerKey;
					TriggerBuilder<CronTrigger> triggerBuilder;
					Set<CronTrigger> triggerSet = new HashSet<>();
					
					String completeTriggerName = "";
					String[] cronExpArr = cronExp.trim().split("&");
					String triggerName = jobDetail.getKey().getName();

					for (int j = 0; j < cronExpArr.length; j++) {
						triggerKey = new TriggerKey((triggerName + " - " + j + 1), group);
						if (isTriggerDefined(scheduler, triggerKey))
							completeTriggerName = triggerName + " - " + j + 2;
						else
							completeTriggerName = triggerName + " - " + j + 1;

						triggerBuilder = TriggerBuilder.newTrigger().withIdentity(completeTriggerName, group).withSchedule(CronScheduleBuilder.cronSchedule(cronExpArr[j]));

						if (isDaily == null || StringUtils.equals(isDaily, "0")) {
							if (startDate != null)
								triggerBuilder = triggerBuilder.startAt(new Date(startDate.getTime() + runTimeForward));
							else
								triggerBuilder = triggerBuilder.startAt(new Date(new MKKDateTime().getDateTime().getTime() + runTimeForward));

							if (endDate != null)
								triggerBuilder = triggerBuilder.endAt(new Date(endDate.getTime() + runTimeForward));
						}
						else {
							String startTime = MKKDateTimeUtil.formatDateTime(startDate, MKKDateTimeFormat.TimeWithHourMin);
							String endTime = MKKDateTimeUtil.formatDateTime(endDate, MKKDateTimeFormat.TimeWithHourMin);
							DailyCalendar dailyCalander = new DailyCalendar(Integer.parseInt(startTime.substring(0, 2)), Integer.parseInt(startTime.substring(2)), 0, 0,
							        Integer.parseInt(endTime.substring(0, 2)), Integer.parseInt(endTime.substring(2)), 0, 0);
							dailyCalander.setInvertTimeRange(true);
							String calanderName = "CN" + startTime + endTime;
							scheduler.addCalendar(calanderName, dailyCalander, true, true);
							triggerBuilder = triggerBuilder.modifiedByCalendar(calanderName);
						}

						trigger = triggerBuilder.build();
						if (maxQueryCount != null)
							trigger.getJobDataMap().put("maxQueryCount", maxQueryCount);

						triggerSet.add(trigger);
						triggerList.add(trigger);

					}
					scheduler.scheduleJob(jobDetail, triggerSet, true);
				}
				else
					scheduler.addJob(jobDetail, true);

				if (nextJobDetail != null)
					scheduler.addJob(nextJobDetail, true);
			}
			else
				MkkLogger.log(MkkLevel.WARN, jobDetail.getKey().getName() + " isimli ise ait cron taniminda problem var!");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return triggerList;
	}

	/**
	 * Bir cron expression'nın çalışacağı tarih Listesini döner.
	 * 
	 * @throws KSPException
	 */
	public static List<Date> getScheduledDates(String expression, Date startDate, Date endDate) throws KSPException {
		List<Date> dateList = null;
		int maxRecordCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("MAX_SCHEDULED_TIMES_COUNT", "100").getKeyValue());

		try {
			dateList = new ArrayList<>();
			if (null == expression)
				return dateList;
			
			CronExpression cronExpression = new CronExpression(expression);
			Calendar cal = Calendar.getInstance();
			cal.setTime(startDate);
			cal.add(Calendar.SECOND, -1);
			Date nextValidDate = cal.getTime();
			int recordCount = 0;
			while (nextValidDate.getTime() <= endDate.getTime()) {
				nextValidDate = cronExpression.getNextValidTimeAfter(nextValidDate);
				recordCount++;
				if (recordCount > maxRecordCount || null == nextValidDate)
					return dateList;

				if (nextValidDate.getTime() <= endDate.getTime())
					dateList.add(nextValidDate);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return dateList;
	}
	
	public static void resetBatchScheduler(String batchType, String userCode) throws KSPException {
		try {
			String message = SCHEDULER_BATCH_COMMAND_RESET + ";" + batchType + ";" + userCode;
			JmsUtil.sendTextMessageToTopic(JMSConstants.WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC, message);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}