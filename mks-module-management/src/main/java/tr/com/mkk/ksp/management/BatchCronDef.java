package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACTIVATION_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_RANK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_RUN_DETAIL_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_RUN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CRON_EXPRESSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_JMS_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_EXECUTION_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_METHOD_CALL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKS_SERVICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEXT_BATCH_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEXT_CHAIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECORD_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TIME_PERIOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_X_MARKET_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BATCH_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_RUN_DATE;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.QuartzUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.batch.BatchUtil;
import tr.com.mkk.ksp.common.batch.orm.BatchControlStatement;
import tr.com.mkk.ksp.common.batch.orm.BatchDefinitionRel;
import tr.com.mkk.ksp.common.batch.orm.BatchDefs;
import tr.com.mkk.ksp.common.batch.orm.BatchParam;
import tr.com.mkk.ksp.common.batch.orm.BatchRun;
import tr.com.mkk.ksp.common.batch.orm.BatchRunDetail;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.enums.BatchType;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.securities.orm.Xmarket;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Periodik islemlerle ilgili servisler
 * 
 */

@Component(name = MksComponent.Management)
public class BatchCronDef implements KSPConstants {

	public static final String PARAM_FROM_SCREEN = "FROM_SCREEN";
	private static final String RUN_DESC_FIRST = "Görev çalıştırılmaya başlandı.";
	private static final String GP_PI10_IS_ALREADY_EXECUTED_CONTROL = "PI10_IS_ALREADY_EXECUTED_CONTROL";
	private static final String GP_PI10_EXECUTE_BATCH_LOOK_LAST_EXECUTION_TIME = "PI10_EXECUTE_BATCH_LOOK_LAST_EXECUTION_TIME";

	/**
	 * <b>Amac: </b>Aynı başlama zamanı ve çalışma önceliğinde iş yoksa, verilen işi veritabanına kaydeder. Güncel değerlerle takvimi yeniden yüklemek için bildirim yapar. Yeni yaratılan işin objId
	 * değerini BATCH_DEF_OID parametresi ile döndürür. <br>
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_BATCH_PROCESS_BATCH_DEFINITIONS)
	public SP processBatchDefinitions(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			MksServiceEnum mksService = null;
			
			switch (spIn.getAsString(MESSAGE_PARAM_PURPOSE)) {
			case PURPOSE_ADD_BATCH_CRON_DEF:
				mksService = MksServiceEnum.SERVICE_ADD_BATCH_CRON_DEF;
				break;
			case PURPOSE_UPDATE_BATCH_CRON_DEF:
				mksService = MksServiceEnum.SERVICE_UPDATE_BATCH_CRON_DEF;
				break;
			case PURPOSE_DELETE_BATCH_CRON_DEF:
				mksService = MksServiceEnum.SERVICE_DELETE_BATCH_CRON_DEF;
				break;
			case PURPOSE_BATCH_ACTIVE_PASSIVE:
				mksService = MksServiceEnum.SERVICE_BATCH_ACTIVE_PASSIVE;
				break;
			case PURPOSE_REMOVE_CHAIN_BATCH_CRON_DEF:
				mksService = MksServiceEnum.SERVICE_REMOVE_CHAIN_BATCH_CRON_DEF;
				break;
			default:
				ExceptionHandler.throwCSException("İşlem için uygun servis bulunamadı.");
				break;
			}

			if(mksService != null) {
				String batchDefOid = "";
				MkkLogger.log(MkkLevel.INFO, mksService.toString() + " is calling...");
				
				spIn.setServiceName(mksService);
				spOut = ServiceExecuter.executeInNewTx(spIn);

				// For Add Service
				if(spOut.existsAndNotBlank(PARAM_KEY_BATCH_DEF_OID))
					spIn.put(PARAM_KEY_BATCH_DEF_OID, spOut.get(PARAM_KEY_BATCH_DEF_OID));
				
				if (spIn.existsAndNotBlank(PARAM_KEY_BATCH_DEF_OID)) {
					batchDefOid = spIn.getAsString(PARAM_KEY_BATCH_DEF_OID);
					spOut.put(PARAM_KEY_BATCH_DEF_OID, batchDefOid);
					
					Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
					
					BatchDefs batchDf = session.get(BatchDefs.class, batchDefOid);
					if (batchDf != null) {
						if (spIn.existsAndNotBlank(PARAM_KEY_NEXT_CHAIN))
							BatchUtil.deleteOnlyTriggers(spIn.getAsString(PARAM_KEY_NEXT_CHAIN), BatchType.getBatchTypeFromDBColumnValue(batchDf.getCriticalStatus()));
						
						CacheUtil.refreshCacheObject(BatchDefs.class, batchDf.getObjid());
						BatchUtil.resetJob(batchDf.getObjid(), BatchType.getBatchTypeFromDBColumnValue(batchDf.getCriticalStatus()));
					}
				}
			}
			else
				MkkLogger.log(MkkLevel.WARN, "mksService is null !!");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * <b>Amac: </b>Calisma gecmisi yoksa null aksi durumda TABLE [DATE, DESCRIPTION] dondurur. DATE alanindaki tarih ddMMyyyyHHmm formatindadir. <br>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çıktı parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_BATCH_GET_EXECUTION_HISTORY_OF_BATCH)
	public SP getExecutionHistoryOfBatch(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String batchOid = spIn.getAsString(PARAM_KEY_BATCH_DEF_OID);

			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			BatchDefs batch = session.get(BatchDefs.class, batchOid);

			if (batch != null) {
				Query<BatchRun> query = session.createQuery("select br from BatchRun br where br.batchDef.objid =:objid and br.runDate > :rundate order by br.runDate desc ");
				query.setParameter(QUERY_PARAM_OBJID, batch.getObjid());
				query.setParameter(QUERY_RUN_DATE, MKKDateTimeUtil.addDays(-30).getTime());
				query.setMaxResults(100);
				
				List<BatchRun> historyItems = query.list();

				for (int i = 0; i < historyItems.size(); i++) {
					BatchRun run = historyItems.get(i);
					spOut.put(PARAM_KEY_TABLE, i, "DATE", MKKDateTimeUtil.formatAsDateWithHourMinute(run.getEndDate()));
					spOut.put(PARAM_KEY_TABLE, i, "DESCRIPTION", run.getDescription());
					spOut.put(PARAM_KEY_TABLE, i, "OBJID", run.getObjid());
					spOut.put(PARAM_KEY_TABLE, i, "INSTANCE", run.getInstance());
					Message message = null;
					if (run.getMsgIdOid() != null)
						message = HibernateUtil.getSession().get(Message.class, run.getMsgIdOid());
					
					spOut.put(PARAM_KEY_TABLE, i, "DETAIL", message != null ? ("Mesaj Id : " + message.getMessageId()) : "");
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_PARAMS, run.getParameters());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * <b>Amac: </b>Tüm işlerin ve onlara bağlı görevlerin detaylarını veritabanından döndürür. BATCH_TABLE içindeki her madde için BATCH_TABLE bulunur. <br>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çıktı parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_BATCH_GET_BATCH_RELATION_TREE)
	public SP getBatchRelationTree(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			String sqlStr = " select bd from BatchDefs bd where bd.appVersion=:appVersion and bd.objid not in(select bdr.batchDefOid from BatchDefinitionRel bdr) and  bd.objid not in(select bdr.nextBatchDefOid from BatchDefinitionRel bdr) ";
			
		
			if (spIn.getAsString("ORDER_TYPE").equals("RANK"))
				sqlStr = sqlStr + "order by bd.batchRank asc ";
			else
				sqlStr = sqlStr + "order by bd.batchName asc ";
			
			Query<BatchDefs> query = session.createQuery(sqlStr);
			query.setParameter("appVersion", spIn.getAsString("APP_VERSION"));
			
			List<BatchDefs> batchDefList = query.list();

			int row = 0;
			MsgFunction msgFunction = null;
			for (BatchDefs batchDef : batchDefList) {
				spOut.put(PARAM_KEY_BATCH_TABLE, row, "PARENT", "Root");
				spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_OID, batchDef.getObjid());
				spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_BATCH_NAME, batchDef.getBatchName());
				spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_BATCH_RANK, batchDef.getBatchRank());
				spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_CRON_EXPRESSION, batchDef.getCronExpression());
				spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_TIME_PERIOD, batchDef.getTimePeriod());
				spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_MKS_SERVICE, batchDef.getMksService());
				spOut.put(PARAM_KEY_BATCH_TABLE, row, "ACTIVATION_STATUS", batchDef.getActivationStatus().equals(KSPConstants.OP_STAT_AKTIF) ? "0" : "1");
				spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_LAST_EXECUTION_TIME, batchDef.getLastExecutionTime());
				spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_NEXT_CHAIN, "");
				spOut.put(PARAM_KEY_BATCH_TABLE, row, "TYPE", "Batch");
				spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_X_MARKET_CODE_OID, batchDef.getxMarketCodeOid());
				spOut.put(PARAM_KEY_BATCH_TABLE, row, "BATCH_TYPE", batchDef.getCriticalStatus());

				// Message Function
				if (StringUtils.isNotBlank(batchDef.getMsgFunctionOid())) {
					msgFunction = CacheHelper.getCacheByOid(batchDef.getMsgFunctionOid(), MsgFunction.class);
					spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_MSG_FUNCTION, msgFunction.getMsgFunction());
				}
				else
					spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_MSG_FUNCTION, "");

				row++;
			}

			HashMap<String, String> chainMap = new HashMap<>();

			Query<BatchDefinitionRel> qBdr = session.createQuery("select bdr from BatchDefinitionRel bdr ");
			List<BatchDefinitionRel> listBdr = qBdr.list();

			for (int i = 0; i < listBdr.size(); i++) {
				BatchDefinitionRel bdr = listBdr.get(i);
				chainMap.put(bdr.getBatchDefOid(), bdr.getNextBatchDefOid());
			}

			HashMap<String, String> tempChainMap = new HashMap<>(chainMap);

			for (Entry<String, String> defOidEntry : tempChainMap.entrySet()) {

				String defOid = defOidEntry.getKey();
				if (chainMap.containsKey(tempChainMap.get(defOid))) {

					chainMap.put(defOid, tempChainMap.get(defOid) + "-" + chainMap.get(tempChainMap.get(defOid)));
					chainMap.remove(tempChainMap.get(defOid));
				}
				else {
					for (Entry<String, String> ddefOidEntry : chainMap.entrySet()) {
						String ddefOid = ddefOidEntry.getKey();
						if (chainMap.get(ddefOid).contains(defOid)) {
							chainMap.put(ddefOid, chainMap.get(ddefOid).replace(tempChainMap.get(defOid) + "-" + tempChainMap.get(defOid), tempChainMap.get(defOid)));
							break;
						}
					}
				}
			}

			for (Entry<String, String> keyEntry : chainMap.entrySet()) {
				String key = keyEntry.getKey();
				String[] chainList = (key + "-" + chainMap.get(key)).split("-");
				String chainBatchDefOid = "";

				for (int n = 0; n < chainList.length; n++) {

					chainBatchDefOid = chainList[n];

					BatchDefs chahinBatchDef =session.get(BatchDefs.class, chainBatchDefOid);

					// Message Function
					if (StringUtils.isNotBlank(chahinBatchDef.getMsgFunctionOid())) {
						msgFunction = CacheHelper.getCacheByOid(chahinBatchDef.getMsgFunctionOid(), MsgFunction.class);
						spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_MSG_FUNCTION, msgFunction.getMsgFunction());
					}
					else
						spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_MSG_FUNCTION, "");

					spOut.put(PARAM_KEY_BATCH_TABLE, row, "PARENT", chainBatchDefOid.equals(key) ? "Root" : key);
					spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_OID, chahinBatchDef.getObjid());
					spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_BATCH_NAME, chahinBatchDef.getBatchName());
					spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_BATCH_RANK, chahinBatchDef.getBatchRank());
					spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_CRON_EXPRESSION, chahinBatchDef.getCronExpression());
					spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_TIME_PERIOD, chahinBatchDef.getTimePeriod());
					spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_MKS_SERVICE, chahinBatchDef.getMksService());
					spOut.put(PARAM_KEY_BATCH_TABLE, row, "ACTIVATION_STATUS", chahinBatchDef.getActivationStatus().equals(KSPConstants.OP_STAT_AKTIF) ? "0" : "1");
					spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_LAST_EXECUTION_TIME, chahinBatchDef.getLastExecutionTime());
					spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_NEXT_CHAIN, n + 1 < chainList.length ? chainList[n + 1] : "");
					spOut.put(PARAM_KEY_BATCH_TABLE, row, "TYPE", chainBatchDefOid.equals(key) ? "Batch" : "Chain");
					spOut.put(PARAM_KEY_BATCH_TABLE, row, PARAM_KEY_X_MARKET_CODE_OID, chahinBatchDef.getxMarketCodeOid());
					spOut.put(PARAM_KEY_BATCH_TABLE, row, "BATCH_TYPE", chahinBatchDef.getCriticalStatus());

					row++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * <b>Amac: </b> Bir işin altındaki tüm görevleri aynı transaction altında çalıştırır. Hata alınırsa, o ana kadar çalışan tüm işlemlerin geriye alınması sağlanır. <br>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return null
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_BATCH_EXECUTE)
	public SP executeJob(SP spIn) throws KSPException {

		Session quartzSession = null;
		BatchDefs batchDef = null;
		SP batchParamSP = null;
		String batchRunOid = "";
		String messageId = "";
		String messageOid = "";
		String batchObjid = spIn.getAsString(PARAM_KEY_BATCH_DEF_OID);
		String logPrefix = "executeJob [" + batchObjid + "]";
		String runDesc = "Görev başarılı şekilde gerçekleştirildi.";

		SP executeSP = new SP();
		executeSP.put(PARAM_KEY_BATCH_DEF_OID, batchObjid);
		try {
			quartzSession = HibernateUtil.getSession(KSPConstants.QuartzDS);

			batchDef = quartzSession.get(BatchDefs.class, batchObjid);

			/**
			 * Mesaj kaydı yaratılıyor
			 */
			MsgFunction msgFunction = CacheHelper.getCacheByOid(batchDef.getMsgFunctionOid(), MsgFunction.class);
			executeSP.putAll(createMessage(msgFunction.getMsgType().getMsgType(), msgFunction.getMsgFunction(),
			        spIn.existsKey(BatchCronDef.PARAM_FROM_SCREEN) ? BaseConstants.CHANNEL_SCREEN : BaseConstants.CHANNEL_INTERNAL, spIn));

			logPrefix += "[ " + batchDef.getBatchName() + " ] [ " + batchDef.getMksService() + " ]";

			if (batchDef.getActivationStatus().equals(KSPConstants.OP_STAT_AKTIF)) {

				MKKDateTime batchStartDate = new MKKDateTime(true);

				/**
				 * Piyasa bilgisi varsa, o piyasaya gore is gunu kontrolu yapilir.
				 */
				if (StringUtils.isNotBlank(batchDef.getxMarketCodeOid())) {
					Xmarket xMarketInfo = CacheHelper.getCacheByOid(batchDef.getxMarketCodeOid(), Xmarket.class);
					if (!SettlementCalendarUtil.isExchangeDateDefined(batchStartDate.toDateString(), KSPConstants.MICS_XIST, xMarketInfo.getXmarketCode())) {
						String errorDesc = "Çalışma zamanı (" + batchStartDate.toDateString("/") + ") geçerli bir " + xMarketInfo.getXmarketDesc() + " tarihi olmadığı için görev çalıştırılmadı!";
						throw new KSPException(ErrorConstants.PI06_errorCode, errorDesc, new String[] { batchStartDate.toDateString("/"), xMarketInfo.getXmarketDesc() });
					}
				}

				/**
				 * Parametreler alınıyor
				 */
				SP spParameter = new SP();
				spParameter.put(PARAM_KEY_BATCH_DEF_OID, batchObjid);
				spParameter.put(PARAM_KEY_METHOD_CALL, true);
				batchParamSP = getBatchParams(spParameter);
				if (batchParamSP.getSize(PARAM_KEY_BATCH_PARAMS) > 0) {
					for (int i = 0; i < batchParamSP.getSize(PARAM_KEY_BATCH_PARAMS); i++)
						if (batchParamSP.existsKey(PARAM_KEY_BATCH_PARAMS, i, "KEY"))
							executeSP.put(batchParamSP.getAsString(PARAM_KEY_BATCH_PARAMS, i, "KEY"), batchParamSP.getAsString(PARAM_KEY_BATCH_PARAMS, i, PARAM_KEY_VALUE));
				}

				messageId = executeSP.getAsString(MESSAGE_PARAM_MESSAGE_ID);
				messageOid = executeSP.getAsString(MESSAGE_PARAM_MESSAGE_OID);

				/**
				 * Halihazırda çalışan var mı kontrolü yapılıyor
				 */
				String isAlreadyExecutedControl = CacheUtil.getGeneralParamByKeyCode(GP_PI10_IS_ALREADY_EXECUTED_CONTROL, "false").getKeyValue();
				if (isAlreadyExecutedControl.equals("true") && isBatchRunning(batchDef.getObjid()))
					throw new KSPException(ErrorConstants.PI03_errorCode);

				/**
				 * Son çalışma zamanı kontrolü yapılıyor
				 */
				String executeBatchLastExecutionTime = CacheUtil.getGeneralParamByKeyCode(GP_PI10_EXECUTE_BATCH_LOOK_LAST_EXECUTION_TIME, "false").getKeyValue();
				if (executeBatchLastExecutionTime.equals("true")
				        && batchDef.getLastExecutionTime() != null && MKKDateTimeUtil.isAfterTime(new MKKDateTime(false), new MKKDateTime(batchDef.getLastExecutionTime()))) {
					throw new KSPException(ErrorConstants.PI04_errorCode);
				}

				/**
				 * BatchRun ilk log kaydı atılıyor
				 */
				batchRunOid = BatchUtil.addBatchHistory(batchObjid, null, messageOid, false, false, RUN_DESC_FIRST, batchParamSP, true, 0);
				spIn.put(MESSAGE_PARAM_MESSAGE_OID, messageOid);
				spIn.put(PARAM_KEY_BATCH_RUN_OID, batchRunOid);

				String tiggerName = spIn.existsKey("TRIGGER_NAME") ? spIn.getAsString("TRIGGER_NAME") : batchObjid + " - 01";
				String triggerGroup = spIn.existsKey("TRIGGER_GROUP") ? spIn.getAsString("TRIGGER_GROUP") : "";

				/**
				 * Pre kontroller yapıldı
				 */
				boolean againSchedule = BatchUtil.controlBatchCondition(executeSP, batchObjid, KSPConstants.BATCH_CONDITION_TYPE_PRE, spIn.existsKey(PARAM_FROM_SCREEN)); // pre control
				if (againSchedule) {
					// Add History
					BatchUtil.addBatchHistory(batchObjid, batchRunOid, messageOid, false, true, "Koşullar sağlanmamıştır, otomatik olarak tekrar çalıştırılacaktır. - (PRE)", batchParamSP, true, 0);

					shiftExecutionRuntime(batchObjid, tiggerName, triggerGroup, (Long.parseLong(batchDef.getTimePeriod()) * 60000));

					/**
					 * Shift edildigi icin flag guncelle
					 */
					batchDef.setIsShifted(true);
					quartzSession.update(batchDef);
					quartzSession.flush();

					return spIn;
				}

				String serverName = ConfigurationFacade.getInstance().getProperty("serverName", "", "general");
				String instanceId = ConfigurationFacade.getInstance().getProperty("instanceId", "", "general");

				MkkLogger.log(MkkLevel.INFO, logPrefix + " - gorevi baslatilacaktir. ServerName[ " + serverName + " ] instanceId[ " + instanceId + "]");

				/**
				 * Servis çağırma işlemine başlandı
				 */
				executeSP.setServiceName(MksServiceEnum.valueOf(batchDef.getMksService()));
				executeSP.put(PARAM_KEY_BATCH_RUN_OID, batchRunOid);
				SP returnSP = ServiceExecuter.execute(executeSP);
				if (null != returnSP && returnSP.existsKey("RUN_DESC"))
					runDesc = returnSP.getAsString("RUN_DESC");

				runDesc = messageId + "-" + runDesc;

				MkkLogger.log(MkkLevel.INFO, logPrefix + " - gorevi basariyla sonuclanmistir. Mesaj no: " + messageId);

				int size = executeSP.getIntOrZero(KSPConstants.JOB_QUERY_SIZE);

				BatchUtil.addBatchHistory(batchObjid, batchRunOid, messageOid, false, true, runDesc, batchParamSP, true, size);

				/**
				 * Post kontroller yapılıyor
				 */
				againSchedule = BatchUtil.controlBatchCondition(executeSP, batchObjid, KSPConstants.BATCH_CONDITION_TYPE_POST, spIn.existsKey(PARAM_FROM_SCREEN)); // post

				if (MKKDateTimeUtil.isEqualsDate(batchStartDate, new MKKDateTime(true)) && againSchedule)
					BatchUtil.addBatchHistory(batchObjid, batchRunOid, messageOid, false, true, runDesc + " Koşullar sağlanmamıştır. - (POST)", batchParamSP, true, 0);
			}
			else
				throw new KSPException(ErrorConstants.PI02_errorCode);
		}
		catch (Exception e) {
			KSPException kspExc = new KSPException(e);
			boolean isBatchExecuted = !(kspExc.getCode().equals(ErrorConstants.PI02_errorCode) || kspExc.getCode().equals(ErrorConstants.PI03_errorCode) || kspExc.getCode().equals(ErrorConstants.PI04_errorCode));

			runDesc = (StringUtils.isNotBlank(messageId) ? messageId + "-" : "") + (e.getMessage().length() <= 255 ? e.getMessage() : e.getMessage().substring(0, 255));

			if (isBatchExecuted) {
				MkkLogger.log(MkkLevel.ERROR, logPrefix + " - gorevi calisirken hata alinmistir. Mesaj no: " + messageId, e);
				BatchUtil.addBatchHistory(batchObjid, batchRunOid, messageOid, false, true, runDesc, batchParamSP, true, 0);
			}
			else {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " - " + kspExc.getMessage() + " Mesaj no: " + messageId);
				BatchUtil.addBatchHistory(batchObjid, batchRunOid, messageOid, true, true, runDesc, batchParamSP, true, 0);
			}

			if (isBatchExecuted) {
				SP batchNotifSP = new SP(executeSP);
				batchNotifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				batchNotifSP.put("TYPE", KSPConstants.BATCH_MSG_TYPE);
				batchNotifSP.put("PURPOSE", KSPConstants.PURPOSE_BATCH_ERROR_NOTIF);
				batchNotifSP.remove(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
				batchNotifSP.put(MESSAGE_PARAM_MESSAGE_OID, messageOid);
				batchNotifSP.put(PARAM_KEY_BATCH_NAME, batchDef != null ? batchDef.getBatchName() : "");
				batchNotifSP.put("ERROR_CODE", new KSPException(e).getCode());
				batchNotifSP.put("ERROR_DESC", e.getMessage());
				ServiceExecuter.executeInNewTx(batchNotifSP);
			}

			ExceptionHandler.throwException(e);
		}
		finally {
			if (null != batchDef && batchDef.getIsShifted()) {
				resetBatch(batchDef.getObjid(), 3000L);

				if (quartzSession != null) {
					batchDef.setIsShifted(false);
					quartzSession.update(batchDef);
					quartzSession.flush();
				}
			}
		}

		return null;
	}

	/**
	 * <b>Amac: </b> Bir işe ait çalışma durumu açıklaması Batch run tablosuna girillir. <br>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return null
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_BATCH_ADD_TO_BATCH_EXECUTION_HISTORY)
	public SP addToBatchExecutionHistory(SP spIn) throws KSPException {

		String jobOid = spIn.getAsString(PARAM_KEY_BATCH_DEF_OID);
		String runDescription = spIn.getAsString("RUN_DESCRIPTION");
		String messageOid = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
		String parameters = spIn.existsAndNotBlank(PARAM_KEY_BATCH_PARAMS) ? spIn.get(PARAM_KEY_BATCH_PARAMS).toSP().convertSPToXml() : "";
		int totalCount = spIn.getIntOrZero(KSPConstants.JOB_QUERY_SIZE);
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			BatchDefs job = session.get(BatchDefs.class, jobOid);
			BatchRun batchRun = null;

			// Eğer batch_run_oid elimizde varsa daha önce log amaçlı atılan kayıt bulunup end_date eklenerek güncellenir.
			// Eğer new_history parametresi elimizde varsa log amaçlı değil bilgi amaçlı kayıt atılıyordur. End_date ve run_date alanı birbirine eşit kayıt atılır.
			// Batch_run tablosunda flag alanı 0 ise bilgi 1 ise log amaçlı kayıt atılmıştır.

			if (spIn.existsAndNotBlank(PARAM_KEY_BATCH_RUN_OID)) {

				batchRun = session.get(BatchRun.class, spIn.getAsString(PARAM_KEY_BATCH_RUN_OID));
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(batchRun);
					session.refresh(batchRun);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}
				batchRun.setEndDate(new MKKDateTime().getDateTime());
				batchRun.setFlag(KSPConstants.LOG);
			}
			else if (spIn.existsKey("NEW_HISTORY")) {
				batchRun = new BatchRun();
				batchRun.setFlag(KSPConstants.INFO);
				batchRun.setRunDate(new MKKDateTime().getDateTime());
				batchRun.setEndDate(new MKKDateTime().getDateTime());
			}
			else {
				batchRun = new BatchRun();
				batchRun.setRunDate(new MKKDateTime().getDateTime());
				batchRun.setFlag(KSPConstants.LOG);
				if (spIn.existsKey("SET_END_DATE") && spIn.get("SET_END_DATE").toBoolean())
					batchRun.setEndDate(new MKKDateTime().getDateTime());
			}

			if (totalCount > 0)
				batchRun.setTotalCount(totalCount);
			
			batchRun.setDescription(runDescription);
			batchRun.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			batchRun.setMsgIdOid(messageOid);
			batchRun.setBatchDef(job);
			batchRun.setParameters(parameters);
			batchRun.setInstance(BatchUtil.getInstanceId(BatchType.getBatchTypeFromDBColumnValue(job.getCriticalStatus())));
			session.saveOrUpdate(batchRun);
			session.flush();

			spOut.put(PARAM_KEY_BATCH_RUN_OID, batchRun.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_BATCH_UPDATE_TO_BATCH_EXECUTION_HISTORY)
	public SP updateToBatchDetailExecutionHistory(SP spIn) throws KSPException {
		String batchRunOid = spIn.getAsString(PARAM_KEY_BATCH_RUN_OID);
		String batchRunDetailOid = spIn.getAsString(PARAM_KEY_BATCH_RUN_DETAIL_OID);
		String runDetail = spIn.getAsString("RUN_DETAIL");
		String status = spIn.getAsString("STATUS");
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			BatchRunDetail batchRunDetail = null;
			if (!batchRunDetailOid.equals("") && !spIn.existsKey("NEW_HISTORY")) {
				batchRunDetail = session.get(BatchRunDetail.class, batchRunDetailOid);
			}
			else {
				if (spIn.existsAndNotBlank(PARAM_KEY_JMS_MESSAGE_ID)) {
					Query<?> updateQuery = session.createQuery("update BatchRunDetail br set br.recordStatus = 'D' where br.jmsMsgId =:jmsMsgId and br.batchRun.objid =:batchRunOid");
					updateQuery.setParameter("jmsMsgId", spIn.getAsString(PARAM_KEY_JMS_MESSAGE_ID));
					updateQuery.setParameter("batchRunOid", batchRunOid);
					
					int updatedRecordCount = updateQuery.executeUpdate();
					MkkLogger.log(MkkLevel.INFO, "updateToBatchDetailExecutionHistory >> " + updatedRecordCount + " record(s) deleted" );
				}
				
				batchRunDetail = new BatchRunDetail();
				BatchRun batchRun = session.get(BatchRun.class, batchRunOid);
				batchRunDetail.setBatchRun(batchRun);
				batchRunDetail.setRunDate(new MKKDateTime().getDateTime());
				batchRunDetail.setJmsMsgId(spIn.getAsString(PARAM_KEY_JMS_MESSAGE_ID));
			}

			batchRunDetail.setRunDetail(runDetail);
			batchRunDetail.setStatus(status);
			batchRunDetail.setInstance(BatchUtil.getInstanceId(BatchType.getBatchTypeFromDBColumnValue(batchRunDetail.getBatchRun().getBatchDef().getCriticalStatus())));
			session.saveOrUpdate(batchRunDetail);
			session.flush();
			
			spOut.put(PARAM_KEY_BATCH_RUN_OID, batchRunOid);
			spOut.put(PARAM_KEY_BATCH_RUN_DETAIL_OID, batchRunDetail.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_BATCH_GET_SCHEDULED_TIMES <br>
	 * <b>Amac: </b> Bir cron expression'ın hangi zamanlarda çalışacağını verilen tarih aralığına göre getirir. Eğer birden fazla cron girilmişse çakışma durumu da kontrol edilir. <br>
	 * <b>Spec: </b>Periyodik (https://confluence.mkk.com.tr/x/4YSo) <br>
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
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_BATCH_GET_SCHEDULED_TIMES)
	public SP getScheduledTimes(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			List<Date> dateBag = new ArrayList<>();
			Date startDate = MKKDateTimeUtil.parseDateWithHourMinuteFormattedString(spin.getAsString("START_DATE"));
			Date endDate = MKKDateTimeUtil.parseDateWithHourMinuteFormattedString(spin.getAsString("END_DATE"));
			if ("1".equals(spin.get("FOR_CURRENT_CRON").toString())) {
				String[] cronExpArr = spin.getAsString(PARAM_KEY_CRON_EXPRESSION).split("&");
				String cronExpression = null;
				if (endDate.getTime() < startDate.getTime()) {
					throw new KSPException("Başlangıç tarihi bitiş tarihinden küçük olmalıdır.");
				}
				for (int j = 0; j < cronExpArr.length; j++) {
					cronExpression = cronExpArr[j].trim();
					dateBag.addAll(QuartzUtil.getScheduledDates(cronExpression, startDate, endDate));
				}

				Iterator<Date> it = dateBag.iterator();
				int index = 0;
				while (it.hasNext()) {
					Date validDate = it.next();
					String dateMessage = MKKDateTimeUtil.formatAsDateTimeSlash((validDate));
					int count = Collections.frequency(dateBag, validDate);
					if (count > 1) {
						dateMessage = dateMessage + " Bu anda " + count + " Cron çakışmaktadır.";
					}
					spOut.put(PARAM_KEY_TABLE, index++, "DATE", dateMessage);
				}
			}
			else {
				Calendar cal = Calendar.getInstance();
				cal.setTime(endDate);
				cal.add(Calendar.SECOND, 59);
				endDate = cal.getTime();
				
				Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
				
				Query<BatchDefs> q = session.createQuery("select br from BatchDefs br where br.cronExpression is not null ");
				List<BatchDefs> jobItems = q.list();
				
				int index = 0;
				List<Date> dateList = new ArrayList<>();
				for (BatchDefs bj : jobItems) {
					String[] cronExpArr = bj.getCronExpression().trim().split("&");
					String cronExp = null;
					
					dateList.clear();
					for (int j = 0; j < cronExpArr.length; j++) {
						cronExp = cronExpArr[j].trim();
						dateList.addAll(QuartzUtil.getScheduledDates(cronExp, startDate, endDate));
					}
					
					for (int j = 0; j < dateList.size(); j++) {
						Date date = dateList.get(j);
						spOut.put(PARAM_KEY_TABLE, index, PARAM_KEY_CRON_EXPRESSION, bj.getCronExpression());
						spOut.put(PARAM_KEY_TABLE, index, "DATE", MKKDateTimeUtil.formatAsDateTimeSlash(date));
						spOut.put(PARAM_KEY_TABLE, index, "NAME", bj.getBatchName());
						index++;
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
	 * SERVICE_BATCH_GET_PARAMS
	 * <p>
	 * <b>Amac:</b> Bir cron expression'ın hangi zamanlarda çalışacağını verilen tarih aralığına göre getirir. <br>
	 * <b>Input:</b> CRON_EXPRESSION, START_DATE, END_DATE <br>
	 * <b>Output:</b> TABLE (SCHEDULED_DATE)
	 * 
	 * @param spIn
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_BATCH_GET_PARAMS)
	public SP getBatchParams(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String batchDefOid = spIn.existsKey(PARAM_KEY_BATCH_DEF_OID) ? spIn.getAsString(PARAM_KEY_BATCH_DEF_OID) : "";

			if (!"".equals(batchDefOid)) {
				
				Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
				BatchDefs batchDf = session.get(BatchDefs.class, batchDefOid);
				if (null == batchDf)
					throw new KSPException(ErrorConstants.SYS0_errorCode, "[" + batchDefOid + "] oid'sine sahip görev bulunamadı.");
				
				Query<BatchParam> q = session.createQuery(" select br from BatchParam br where br.batchDef.objid =:objid ");
				q.setParameter(QUERY_PARAM_OBJID, batchDf.getObjid());
				List<BatchParam> params = q.list();

				for (int i = 0; i < params.size(); i++) {
					BatchParam param = params.get(i);

					spOut.put("KEY_LIST", i, "0", param.getObjid());
					spOut.put("KEY_LIST", i, "1", param.getKey());

					if (param.getValue() != null && !param.getValue().equals("")) {
						spOut.put(PARAM_KEY_BATCH_PARAMS, i, PARAM_KEY_OBJID, param.getObjid());
						spOut.put(PARAM_KEY_BATCH_PARAMS, i, PARAM_KEY_KEY  , param.getKey());
						spOut.put(PARAM_KEY_BATCH_PARAMS, i, PARAM_KEY_VALUE, param.getValue());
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
	 * SERVICE_BATCH_PROCESS_PARAMS
	 * <p>
	 * <b>Amac:</b> Bir cron expression'ın hangi zamanlarda çalışacağını verilen tarih aralığına göre getirir. <br>
	 * <b>Input:</b> CRON_EXPRESSION, START_DATE, END_DATE <br>
	 * <b>Output:</b> TABLE (SCHEDULED_DATE)
	 * 
	 * @param spIn
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_BATCH_PROCESS_PARAMS)
	public SP processBatchParams(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String keyOid = spIn.existsKey("KEY_OID") ? spIn.getAsString("KEY_OID") : "";
			String jobOid = spIn.existsKey(PARAM_KEY_BATCH_DEF_OID) ? spIn.getAsString(PARAM_KEY_BATCH_DEF_OID) : "";
			String value = spIn.existsKey(PARAM_KEY_VALUE) ? spIn.getAsString(PARAM_KEY_VALUE) : "";
			String processType = spIn.existsKey(PARAM_KEY_PROCESS_TYPE) ? spIn.getAsString(PARAM_KEY_PROCESS_TYPE) : "";

			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			BatchDefs job = session.get(BatchDefs.class, jobOid);
			if (null == job)
				throw new KSPException(ErrorConstants.SYS0_errorCode, "[ " + jobOid + " ] oid'sine sahip görev bulunamadı.");

			Query<BatchParam> query = session.createQuery(" select br from BatchParam br where br.objid =:objid ");
			query.setParameter(QUERY_PARAM_OBJID, keyOid);
			query.setMaxResults(1);
			List<BatchParam> params = query.list();
			BatchParam bp = params.get(0);

			if (AU_PROCESS_TYPE_UPDATE.equals(processType)) {
				bp.setValue(value);
				session.update(bp);
			}
			else if (AU_PROCESS_TYPE_ADD.equals(processType)) {
				bp.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				bp.setBatchDef(job);
				bp.setValue(value);
				session.save(bp);
			}
			else if (AU_PROCESS_TYPE_DELETE.equals(processType)) {
				bp.setValue(null);
				session.update(bp);
			}
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * Mesaj kaydi yaratilir
	 * 
	 * @param purpose
	 * @param msgType
	 * @return
	 * @throws KSPException
	 */
	public static final SP createMessage(String msgType, String msgFunction, int msgChannel, SP spIn) throws KSPException {
		SP message = new SP();
		String sender = KSPConstants.MKK_BATCH_USER;
		String senderMember = KSPConstants.MKK_CODE;

		if (spIn.existsAndNotBlank(KSPConstants.MESSAGE_PARAM_SENDER_USER))
			sender = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);

		if (spIn.existsAndNotBlank(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE))
			senderMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);

		message.put("RECEIVER", KSPConstants.MKK_CODE);
		message.put("SENDER", sender);
		message.put("SENDER_MEMBER", senderMember);
		if (spIn.existsKey("CORE_RC")) {
			message.put("XML", spIn.get("CORE_RC").toString());
			message.put("SIGN", spIn.get("CORE_SIGN").toString());
		}
		else {
			message.put("XML", spIn.convertSPToXml());
			message.put("SIGN", "");
		}
		message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
		message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
		message.put("SENDER_REFERENCE", "");
		message.put("VERSION", KSPConstants.VERSION);
		message.put("PURPOSE", msgFunction);
		message.put("TYPE", msgType);
		message.put("MSG_CHANNEL", String.valueOf(msgChannel));

		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
		return message.putAll(ServiceExecuter.executeInNewTx(message));
	}

	/**
	 * Her bir batch control statement ekler ADD_BATCH_CONTROL_STATEMENT
	 * 
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ADD_BATCH_CONTROL_STATEMENT)
	public SP addBatchControl(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String jobOid = spIn.getAsString(PARAM_KEY_BATCH_DEF_OID);
			String mksService = spIn.getAsString("MKS_SERVICE_OID");
			String queryDefOid = spIn.getAsString("QUERY_DEF_OID");
			String state = spIn.getAsString("STATE");
			
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			Query<BatchControlStatement> query = session.createQuery(
			        "select 1 from BatchControlStatement bcs where bcs.batchDefOid =:batchDefOid and bcs.mksService =:mksService and bcs.queryDefOid =:queryDefOid and bcs.state =:state");
			query.setParameter(QUERY_PARAM_BATCH_DEF_OID, jobOid);
			query.setParameter("mksService", mksService);
			query.setParameter("queryDefOid", queryDefOid);
			query.setParameter("state", KSPConstants.ACTIVE);
			List<BatchControlStatement> list = query.list();
			if (!list.isEmpty())
				throw new KSPException(ErrorConstants.PI07_errorCode, "Sistemde aynı bilgilerle girilmiş aktif durumda kayıt olmamalıdır. ");
			
			BatchControlStatement control = new BatchControlStatement();
			control.setBatchDefOid(jobOid);
			control.setMksService(mksService);
			control.setQueryDefOid(queryDefOid);
			control.setQueryGroupDefOid(spIn.getAsString("GROUP_DEF_OID"));
			control.setGroupExecType(spIn.getAsString("GROUP_EXEC_TYPE"));
			control.setConditionType(spIn.getAsString("CONDITION_TYPE"));
			control.setState(state);
			session.save(control);

			BatchDefs job = session.get(BatchDefs.class, jobOid);
			job.setTimePeriod(spIn.getAsString(PARAM_KEY_TIME_PERIOD));
			job.setLastExecutionTime(spIn.getAsString(PARAM_KEY_LAST_EXECUTION_TIME));
			session.update(job);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@SuppressWarnings("unchecked")
	public static SP updateBatchControl(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			String objid = spIn.getAsString(QUERY_PARAM_OBJID);
			Query<BatchControlStatement> query = session.createQuery(" select br from BatchControlStatement bcs where bcs.objid =:objid ");
			query.setParameter(QUERY_PARAM_OBJID, objid);
			List<BatchControlStatement> list = query.list();
			
			if (!list.isEmpty()) {
				BatchControlStatement updateControl = list.get(0);
				updateControl.setConditionType(spIn.getAsString("CONDITIONAL_TYPE"));
				updateControl.setState(spIn.getAsString("STATE"));
				session.update(updateControl);

				BatchDefs job = session.get(BatchDefs.class, updateControl.getBatchDefOid());
				job.setTimePeriod(spIn.getAsString(PARAM_KEY_TIME_PERIOD));
				job.setLastExecutionTime(spIn.getAsString("LAST_WORKING_TIME"));
				session.update(job);

				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * Batch control statement siler DELETE_BATCH_CONTROL_STATEMENT
	 * 
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DELETE_BATCH_CONTROL_STATEMENT)
	public SP deleteBatchControl(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			String objid = spIn.getAsString(QUERY_PARAM_OBJID);
		
			BatchControlStatement batchControlSt = session.get(BatchControlStatement.class, objid);
			BatchDefs bt = session.get(BatchDefs.class, batchControlSt.getBatchDefOid());
			
			Query<BatchControlStatement> qb = session.createQuery("select bcs from BatchControlStatement bcs where bcs.batchDefOid =:batchDefOid ");
			qb.setParameter(QUERY_PARAM_BATCH_DEF_OID, bt.getObjid());
			List<BatchControlStatement> lst = qb.list();
			if (lst.size() == 1) {
				bt.setLastExecutionTime("");
				bt.setTimePeriod("");
				session.update(bt);
			}

			batchControlSt.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(batchControlSt);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_GET_CHAIN_BATCH)
	public SP getChainBatch(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			Query<String> query = session.createQuery("select b.nextBatchDefOid from BatchDefinitionRel b where b.batchDefOid = :batchDefOid  ");
			List<String> list = query.setParameter(QUERY_PARAM_BATCH_DEF_OID, spIn.getAsString(PARAM_KEY_BATCH_DEF_OID)).list();
			String nextObjid = !list.isEmpty() ? list.get(0) : "";
			spOut.put("NEXT_BATCH_OID", nextObjid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_ADD_BATCH_CRON_DEF)
	public SP addBatchCronDef(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			BatchDefs batchDf = new BatchDefs();
			batchDf.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			batchDf.setBatchName(spIn.get(PARAM_KEY_BATCH_NAME).toString());
			batchDf.setCronExpression(spIn.get(PARAM_KEY_CRON_EXPRESSION).toString());
			batchDf.setActivationStatus(KSPConstants.OP_STAT_AKTIF);
			batchDf.setBatchRank(spIn.get(PARAM_KEY_BATCH_RANK).toString());
			batchDf.setMksService(spIn.get(PARAM_KEY_MKS_SERVICE).toString());
			batchDf.setMsgFunctionOid(new MsgFunctionModel().findByMsgFunction(spIn.get(PARAM_KEY_MSG_FUNCTION).toString()).getObjid());
			batchDf.setLastExecutionTime(spIn.get(PARAM_KEY_LAST_EXECUTION_TIME).toString());
			batchDf.setxMarketCodeOid(spIn.getAsString(PARAM_KEY_X_MARKET_CODE_OID));
			batchDf.setCriticalStatus(spIn.get(PARAM_KEY_BATCH_STATUS).toString());
			batchDf.setAppVersion(MKS3);
			session.save(batchDf);

			if (StringUtils.isNotBlank(spIn.getAsString(PARAM_KEY_NEXT_CHAIN))) {
				BatchDefinitionRel bdr = new BatchDefinitionRel();
				bdr.setBatchDefOid(batchDf.getObjid());
				bdr.setNextBatchDefOid(spIn.getAsString(PARAM_KEY_NEXT_CHAIN));
				session.save(bdr);
			}
			
			session.flush();
			
			spOut.put(PARAM_KEY_BATCH_DEF_OID, batchDf.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}	
	
	@MksService(serviceName = MksServiceEnum.SERVICE_UPDATE_BATCH_CRON_DEF)
	public SP updateBatchCronDef(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			String jobOid = spIn.getAsString(PARAM_KEY_BATCH_DEF_OID);
			
			BatchDefs batchDf = session.get(BatchDefs.class, jobOid);
			batchDf.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			batchDf.setBatchName(spIn.get(PARAM_KEY_BATCH_NAME).toString());
			batchDf.setCronExpression(spIn.get(PARAM_KEY_CRON_EXPRESSION).toString());
			batchDf.setCriticalStatus(spIn.get("BATCH_STATUS").toString());
			batchDf.setBatchRank(spIn.get(PARAM_KEY_BATCH_RANK).toString());
			batchDf.setMksService(spIn.get(PARAM_KEY_MKS_SERVICE).toString());
			batchDf.setMsgFunctionOid(new MsgFunctionModel().findByMsgFunction(spIn.get(PARAM_KEY_MSG_FUNCTION).toString()).getObjid());
			batchDf.setLastExecutionTime(spIn.get(PARAM_KEY_LAST_EXECUTION_TIME).toString());
			batchDf.setxMarketCodeOid(spIn.getAsString(PARAM_KEY_X_MARKET_CODE_OID));
			session.update(batchDf);

			String nexChainOid = spIn.getAsString(PARAM_KEY_NEXT_CHAIN);
			if (StringUtils.isNotBlank(nexChainOid)) {
				
				BatchDefinitionRel bdr = getBatchDefinitionRel(batchDf.getObjid(), false);
				if (bdr != null) {
					SP tempSP = new SP();
					tempSP.setServiceName(MksServiceEnum.SERVICE_UPDATE_BATCH_DEF_REL);
					tempSP.put(PARAM_KEY_OID, bdr.getObjid());
					tempSP.put(PARAM_KEY_NEXT_BATCH_DEF_OID, nexChainOid);
					ServiceExecuter.execute(tempSP);
					
					BatchDefinitionRel bdrFront = getBatchDefinitionRel(nexChainOid, false);
					if (bdrFront != null) {
						tempSP.put(PARAM_KEY_OID, bdrFront.getObjid());
						tempSP.put(PARAM_KEY_BATCH_DEF_OID, nexChainOid);
						ServiceExecuter.execute(tempSP);
					}
				}
				else {
					BatchDefinitionRel newBdr = new BatchDefinitionRel();
					newBdr.setBatchDefOid(batchDf.getObjid());
					newBdr.setNextBatchDefOid(nexChainOid);
					session.save(newBdr);
				}
			}
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_DELETE_BATCH_CRON_DEF)
	public SP deleteBatchCronDef(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			String batchOid = spIn.getAsString(PARAM_KEY_BATCH_DEF_OID);
			BatchDefs batchDf = session.get(BatchDefs.class, batchOid);
			
			Query<?> updateQuery = session.createQuery("update BatchParam bp set bp.recordStatus = 'D' where bp.batchDef.objid =:objid");
			updateQuery.setParameter(QUERY_PARAM_OBJID, batchDf.getObjid());
			
			int updatedRecordCount = updateQuery.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "deleteBatchCronDef >> " + updatedRecordCount + " record(s) deleted" );
			
			// Delete BatchDef
			SP batchDefSP = new SP();
			batchDefSP.setServiceName(MksServiceEnum.SERVICE_UPDATE_BATCH_DEF);
			batchDefSP.put(PARAM_KEY_BATCH_DEF_OID, batchOid);
			batchDefSP.put(PARAM_KEY_RECORD_STATUS, STATUS_DELETED);
			ServiceExecuter.execute(batchDefSP);
			
			SP batchDefRelSP = new SP();
			batchDefRelSP.setServiceName(MksServiceEnum.SERVICE_UPDATE_BATCH_DEF_REL);
			
			BatchDefinitionRel bdr = getBatchDefinitionRel(batchDf.getObjid(), false);
			String nextBatchDefObjid = "";
			if (bdr != null) {
				nextBatchDefObjid = bdr.getNextBatchDefOid();
				
				batchDefRelSP.put(PARAM_KEY_OID, bdr.getObjid());
				batchDefRelSP.put(PARAM_KEY_RECORD_STATUS, STATUS_DELETED);
				ServiceExecuter.execute(batchDefRelSP);
			}

			BatchDefinitionRel nextBdr = getBatchDefinitionRel(batchDf.getObjid(), true);
			if(nextBdr != null) {
				batchDefRelSP.put(PARAM_KEY_OID, nextBdr.getObjid());
				if (!nextBatchDefObjid.equals("")) 
					batchDefRelSP.put(PARAM_KEY_NEXT_BATCH_DEF_OID, nextBatchDefObjid);
				else
					batchDefRelSP.put(PARAM_KEY_RECORD_STATUS, STATUS_DELETED);
				
				ServiceExecuter.execute(batchDefRelSP);			
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_BATCH_ACTIVE_PASSIVE)
	public SP batchActicePassive(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			String processType = spIn.getAsString(PARAM_KEY_PROCESS_TYPE);
			
			String activationStatus = "";
			if (StringUtils.equals(processType, "ACTIVE"))
				activationStatus = KSPConstants.OP_STAT_AKTIF;
			else
				activationStatus = KSPConstants.OP_STAT_PASIF;

			SP tempSP = new SP();
			tempSP.setServiceName(MksServiceEnum.SERVICE_UPDATE_BATCH_DEF);
			
			String batchDefOid = spIn.getAsString(PARAM_KEY_BATCH_DEF_OID);
			BatchDefs batchDf = session.get(BatchDefs.class, batchDefOid);
			String activationStatusOld = batchDf.getActivationStatus();
			
			// Update activationStatus
			tempSP.put(PARAM_KEY_BATCH_DEF_OID, batchDf.getObjid());
			tempSP.put(PARAM_KEY_ACTIVATION_STATUS, activationStatus);
			ServiceExecuter.execute(tempSP);
			
			if (activationStatusOld.equals(KSPConstants.OP_STAT_AKTIF) && batchDf.getActivationStatus().equals(KSPConstants.OP_STAT_PASIF)) {
				BatchDefs bDfNext = null;
				BatchDefinitionRel bdr = null;
				String bdfObjid = batchDf.getObjid();
				
				
				do {
					bdr = getBatchDefinitionRel(bdfObjid, false);
					if (bdr != null) {
						bDfNext = session.get(BatchDefs.class, bdr.getNextBatchDefOid());
						
						// Update activationStatus
						tempSP.put(PARAM_KEY_BATCH_DEF_OID, bDfNext.getObjid());
						tempSP.put(PARAM_KEY_ACTIVATION_STATUS, OP_STAT_PASIF);
						ServiceExecuter.execute(tempSP);
						
						bdfObjid = bdr.getNextBatchDefOid();
					}
				}
				while (bdr != null);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_REMOVE_CHAIN_BATCH_CRON_DEF)
	public SP removeChainBatchCronDef(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			String nextBatchDefObjid = "";
			String batchDefOid = spIn.getAsString(PARAM_KEY_BATCH_DEF_OID);
			BatchDefs batchDf  = session.get(BatchDefs.class, batchDefOid);

			SP tempSP = new SP();
			tempSP.setServiceName(MksServiceEnum.SERVICE_UPDATE_BATCH_DEF_REL);
			
			BatchDefinitionRel bdr = getBatchDefinitionRel(batchDf.getObjid(), false);
			if (bdr != null) {
				nextBatchDefObjid = bdr.getNextBatchDefOid();
				
				// Delete BatchDefinitionRel
				tempSP.put(PARAM_KEY_OID, bdr.getObjid());
				tempSP.put(PARAM_KEY_RECORD_STATUS, STATUS_DELETED);
				ServiceExecuter.execute(tempSP);
			}

			BatchDefinitionRel nextBdr = getBatchDefinitionRel(batchDf.getObjid(), true);
			if (nextBdr != null) {
				// Delete BatchDefinitionRel
				tempSP.put(PARAM_KEY_OID, nextBdr.getObjid());
				
				if (StringUtils.isNotEmpty(nextBatchDefObjid))
					tempSP.put(PARAM_KEY_NEXT_BATCH_DEF_OID, nextBatchDefObjid);
				else
					tempSP.put(PARAM_KEY_RECORD_STATUS, STATUS_DELETED);

				ServiceExecuter.execute(tempSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_UPDATE_BATCH_DEF)
	public SP updateBatchDef(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			BatchDefs batchDef = session.get(BatchDefs.class, spIn.getAsString(PARAM_KEY_BATCH_DEF_OID));
			
			if(spIn.existsAndNotBlank(PARAM_KEY_ACTIVATION_STATUS))
				batchDef.setActivationStatus(spIn.getAsString(PARAM_KEY_ACTIVATION_STATUS));
			
			if(spIn.existsAndNotBlank(PARAM_KEY_RECORD_STATUS))
				batchDef.setRecordStatus(spIn.getAsString(PARAM_KEY_RECORD_STATUS));
			
			session.update(batchDef);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_UPDATE_BATCH_DEF_REL)
	public SP updateBatchDefRel(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			BatchDefinitionRel batchDefRel = session.get(BatchDefinitionRel.class, spIn.getAsString(PARAM_KEY_OID));
			
			if(spIn.existsAndNotBlank(PARAM_KEY_BATCH_DEF_OID))
				batchDefRel.setBatchDefOid(spIn.getAsString(PARAM_KEY_BATCH_DEF_OID));
			
			if(spIn.existsAndNotBlank(PARAM_KEY_NEXT_BATCH_DEF_OID))
				batchDefRel.setNextBatchDefOid(spIn.getAsString(PARAM_KEY_NEXT_BATCH_DEF_OID));
			
			if(spIn.existsAndNotBlank(PARAM_KEY_RECORD_STATUS))
				batchDefRel.setRecordStatus(spIn.getAsString(PARAM_KEY_RECORD_STATUS));
			
			session.update(batchDefRel);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	public static void shiftExecutionRuntime(String jobName, String triggerName, String triggerGroup, Long timeInMillies) throws KSPException {
		try {
			BatchUtil.updateBatchTrigger(jobName, triggerName, triggerGroup, new Date(new MKKDateTime().getDateTime().getTime() + timeInMillies));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private void resetBatch(String batchOid, long runTimeForward) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.MKS_RESET_BATCH);
		serviceSP.put("BATCH_OID", batchOid);
		serviceSP.put("RUN_TIME_FORWARD", runTimeForward);

		ServiceExecuter.executeInNewTx(serviceSP);
	}

	@SuppressWarnings("unchecked")
	private boolean isBatchRunning(String batchDefOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			Query<BatchRun> query = session.createQuery("select br from BatchRun br where br.batchDef.objid =:batchDefOid and trunc(br.runDate) = trunc(sysdate)"
			        + "and br.flag = '1'  order by br.runDate desc ");
			query.setParameter(QUERY_PARAM_BATCH_DEF_OID, batchDefOid);
			query.setMaxResults(1);
			List<BatchRun> list = query.list();
			
			BatchRun bRun = null;
			if (list.size() == 1) {
				bRun = list.get(0);
				if (bRun.getEndDate() == null)
					return true;
			}

			if (bRun != null) {
				Query<BatchRunDetail> query2 = session.createQuery("select brd from BatchRunDetail brd where brd.batchRun.objid =:batchRunOid ");
				query2.setParameter("batchRunOid", bRun.getObjid());
				query2.setMaxResults(1);
				List<BatchRunDetail> list2 = query2.list();
				if (list2.size() == 1) {
					BatchRunDetail bRunDtl = list2.get(0);
					if (!bRunDtl.getStatus().equals("2"))
						return false;
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}
	
	@SuppressWarnings("unchecked")
	private static BatchDefinitionRel getBatchDefinitionRel(String batchDefOid, boolean isNext) throws DaoException {
		Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select bdr from BatchDefinitionRel bdr ");
		if(isNext)
			queryBuilder.append("where bdr.nextBatchDefOid =:batchDefOid ");
		else
			queryBuilder.append("where bdr.batchDefOid =:batchDefOid ");
		
		Query<BatchDefinitionRel> query = session.createQuery(queryBuilder.toString());
		query.setParameter(QUERY_PARAM_BATCH_DEF_OID, batchDefOid);
		List<BatchDefinitionRel> list = query.list();
		return !list.isEmpty() ? list.get(0) : null;
	}
}