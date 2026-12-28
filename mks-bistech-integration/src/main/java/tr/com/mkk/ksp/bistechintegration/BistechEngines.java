package tr.com.mkk.ksp.bistechintegration;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.bistech.orm.BistechMessages;
import tr.com.mkk.ksp.bistechintegration.constants.BistechConstants;
import tr.com.mkk.ksp.bistechintegration.util.BistechUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.BistechIntegration)
public class BistechEngines {

	private static List<String> BISTECH_ACK_MSG_FUNCTIONS;

	static {
		BISTECH_ACK_MSG_FUNCTIONS = new ArrayList<>();
		BISTECH_ACK_MSG_FUNCTIONS.add(BistechConstants.PURPOSE_NACK_BISTECH);
		BISTECH_ACK_MSG_FUNCTIONS.add(BistechConstants.BISTECH_ACK_NACK_ERROR_NOTIF);
		BISTECH_ACK_MSG_FUNCTIONS.add(BistechConstants.BISTECH_ACK_NACK_SUCCESS_NOTIF);
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.BISTECH_ENGINE_MESSAGE_PARSER)
	public SP parseBistechMessages(SP spin) throws KSPException {
		try {

			Session session = HibernateUtil.getSession();

			Query<String> query = session.createQuery("select nomx.objid from BistechMessages nomx where nomx.msgState = :msgState and nomx.packageId is null order by nomx.senderReference asc ");
			query.setParameter("msgState", BistechConstants.BISTECH_MESSAGE_STATE_READY);
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));

			// Fetch messages
			List<String> bistechMessageList = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, bistechMessageList.size());
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.BISTECH_ENGINE_PARSE_ONE_MESSAGE);
			String parseType = CacheUtil.getGeneralParamValue("NASDAQ_ENGINE_MESSAGE_PARSE_TYPE", BistechConstants.BISTECH_MESSAGE_STATE_PARALLEL);
			
			for (String objid : bistechMessageList) {
				serviceSP.put("OBJID", objid);			
				if (StringUtils.equals(parseType, BistechConstants.BISTECH_MESSAGE_STATE_PARALLEL))
					ServiceExecuter.executeInQueue(serviceSP, JMSConstants.WEBLOGIC_JMS_BISTECH_MESSAGE_PARSER_QUEUE);
				else
					ServiceExecuter.executeInNewTx(serviceSP);
			}
			
			if (StringUtils.equals(parseType, BistechConstants.BISTECH_MESSAGE_STATE_PARALLEL) && !bistechMessageList.isEmpty()) {
				query = session.createSQLQuery(" UPDATE BISTECH_MESSAGES n SET n.MSG_STATE = 'K' WHERE n.OBJID IN (:bistechMessageList) ");
				query.setParameterList("bistechMessageList", bistechMessageList);
				query.executeUpdate();
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}


	@MksService(serviceName = MksServiceEnum.BISTECH_ENGINE_PARSE_ONE_MESSAGE)
	public SP parseOneBistechMessage(SP spin) throws KSPException {
			String txId;
			String messageState;
			SP msgParseResultSP;
			String msgBody = null;
			MsgFunction processMsgFunction = null;
			String logPrefix = "parseOneBistechMessage >> ";
			try {
				
				Session session = HibernateUtil.getSession();

				BistechMessages bistechMessage = session.get(BistechMessages.class, spin.getAsString("OBJID"));
				
				logPrefix = "parseOneBistechMessage >> SenderReference [ " + bistechMessage.getSenderReference() + " ]";
					
				if (bistechMessage.getMsgLob() != null && bistechMessage.getMsgLob().length() > 0) {
					if (StringUtils.isNotBlank(bistechMessage.getMsgFuncOid())) {
						processMsgFunction = CacheHelper.getCacheByOid(bistechMessage.getMsgFuncOid(), MsgFunction.class);
						txId = "";
					}
					else {
						msgBody = HibernateUtil.clobToString(bistechMessage.getMsgLob());
						msgParseResultSP = BistechUtil.getMessagePurpose(msgBody, bistechMessage.getSenderReference(), spin);

						txId = msgParseResultSP.getAsStringNotFound("UNIQUE_TX_ID");
						processMsgFunction = new MsgFunctionModel().findByMsgFunction(msgParseResultSP.getAsString("PURPOSE"));
						msgParseResultSP.clear();
					}

					if (BISTECH_ACK_MSG_FUNCTIONS.contains(processMsgFunction.getMsgFunction())) {
						MkkLogger.log(MkkLevel.INFO, logPrefix + " mesaji ack motora birakildi. MsgFunction = " + processMsgFunction.getMsgFunction());
						messageState = BistechConstants.BISTECH_MESSAGE_STATE_ACK;
					}
					else if (processMsgFunction.getProcessType().equals(JMSConstants.MSG_EXECUTE_TYPE_SERIAL)) {
						MkkLogger.log(MkkLevel.INFO, logPrefix + " mesaji seri motora birakildi.");
						messageState = BistechConstants.BISTECH_MESSAGE_STATE_SERIAL;
					}
					else {
						MkkLogger.log(MkkLevel.INFO, logPrefix + " mesaji paralel motora birakildi.");
						messageState = BistechConstants.BISTECH_MESSAGE_STATE_PARALLEL;
					}				
					
					if (StringUtils.isNotBlank(txId) && checkIsTxIdUnique(txId)) {
						spin.setServiceName(MksServiceEnum.SERVICE_BISTECH_DUPLICATE_TX_ID);
						spin.put("TX_ID", txId);
						spin.put("SENDER_REFERENCE", bistechMessage.getSenderReference());
						ServiceExecuter.executeInNewTx(spin);
						MkkLogger.log(MkkLevel.WARN, logPrefix + " NOT UNIQUE TX_ID");
						throw new KSPException(BaseErrorConstants.Bistech_ErrorCode_NQ007);
					}			

					// Update Bistech message fields
					BistechUtil.updateBistechMessage(bistechMessage.getObjid(), messageState, txId, processMsgFunction.getObjid(), true);

					HibernateUtil.evict(bistechMessage);
				}
				else
					MkkLogger.log(MkkLevel.WARN, logPrefix + " mesaj icerigi bos! ");
			}
			catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, logPrefix + " mesaj icin durum atamasi yapilamadi, mesajin durumu hataliya (E) cekildi !", e);
			BistechUtil.updateBistechMessageState(spin.getAsString("OBJID"), BistechConstants.BISTECH_MESSAGE_STATE_ERROR, new KSPException(e).getCode());
			}

		return spin;
	}
	
	public static boolean checkIsTxIdUnique(String txId) throws KSPException {
		Query<?> query;
		boolean exist = false;
		try {
			query = HibernateUtil.getSession().createQuery("select nm from BistechMessages nm where trunc(nm.msgRcvTime) = trunc(sysdate) and nm.txId = :txId ");
			query.setParameter("txId", txId);
			if (query.list().size() > 0)
				exist = true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return exist;
	}


	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.BISTECH_ENGINE_PROCESS_ACK_MESSAGES)
	public SP processACKMessages(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<BistechMessages> query = session.createQuery("select nomx from BistechMessages nomx where nomx.msgState = :msgState order by nomx.txId, nomx.senderReference asc ");
			query.setParameter("msgState", BistechConstants.BISTECH_MESSAGE_STATE_ACK);
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));

			// Fetch messages
			List<BistechMessages> bistechMessageList = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, bistechMessageList.size());

			SP serviceSP;
			String logPrefix;
			String msgBody = null;
			for (BistechMessages bistechMessage : bistechMessageList) {
				logPrefix = "processACKMessages >> SenderReference [ " + bistechMessage.getSenderReference() + " ]";

				try {
					msgBody = HibernateUtil.clobToString(bistechMessage.getMsgLob());

					if (!msgBody.isEmpty()) {
						serviceSP = new SP();
						serviceSP.put("XML", msgBody);
						serviceSP.put("BISTECH_MSG_OID", bistechMessage.getObjid());
						serviceSP.put("FILE_NAME", bistechMessage.getFileName());
						serviceSP.put("SENDER_REFERENCE", bistechMessage.getSenderReference());
						serviceSP.put("MSG_RCV_DATE", MKKDateTimeUtil.formatAsMKKDate(bistechMessage.getMsgRcvTime()));
						serviceSP.put("MSG_SDR_DATE", MKKDateTimeUtil.formatAsMKKDate(bistechMessage.getMsgSdrTime()));
						serviceSP.put("PREPARATION_DATE", (new MKKDateTime(true)).toString());
						serviceSP.put("SENDER_MEMBER", KSPConstants.TAKASBANK_CODE);
						serviceSP.put("SENDER", KSPConstants.TVS_USER_TVS991);
						serviceSP.put("RECEIVER", KSPConstants.MKK_CODE);
						serviceSP.put("VERSION", "0");
						serviceSP.put("MSG_FUNC_OID", bistechMessage.getMsgFuncOid());
						serviceSP.put("TXT_ID", bistechMessage.getTxId());
						serviceSP.setServiceName(MksServiceEnum.SERVICE_BISTECH_MESSAGE_PARALLEL_EXECUTER);

						ServiceExecuter.executeInNewTx(serviceSP);

						MkkLogger.log(MkkLevel.INFO, logPrefix + " mesaji paralel islenecek.");

						HibernateUtil.evict(bistechMessage);
					}
					else
						MkkLogger.log(MkkLevel.WARN, logPrefix + " mesaj icerigi bos! ");
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " mesaji islenemedi !", e);
					BistechUtil.updateBistechMessageState(bistechMessage.getObjid(), BistechConstants.BISTECH_MESSAGE_STATE_ERROR, new KSPException(e).getCode());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_ENGINE_PROCESS_BISTECH_MESSAGE_PARALLEL)
	public SP processBistechMessageParallel(SP spin) throws KSPException {

		Session session;
		Query<?> query;
		try {

			session = HibernateUtil.getSession();

			query = session.createQuery("select nomx.objid from BistechMessages nomx, MsgFunction mf where nomx.msgState = :msgState and mf.objid = nomx.msgFuncOid "
					+ " and mf.processType = :processType and nomx.packageId is null order by nomx.senderReference asc, mf.priority desc ");
			query.setParameter("msgState", BistechConstants.BISTECH_MESSAGE_STATE_PARALLEL);
			query.setParameter("processType", JMSConstants.MSG_EXECUTE_TYPE_PARALLEL);
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));
			List<?> nomxList = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, nomxList.size());

			if(!nomxList.isEmpty())
				PackageUtil.doObjidPackaging(nomxList, Integer.parseInt(CacheUtil.getGeneralParamValue("NASDAQ_ENGINE_PARALLEL_PACKAGE_SIZE", "100")), null,
				        JMSConstants.WEBLOGIC_JMS_BISTECH_MESSAGE_QUEUE, MksServiceEnum.SERVICE_BISTECH_MESSAGE_PARALLEL_EXECUTE_PACKAGE, BistechMessages.class, false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_ENGINE_PROCESS_BISTECH_MESSAGE_SERIAL)
	public SP processBistechMessageSerial(SP spin) throws KSPException {

		Session session;
		Query<?> query;
		String msgBody = null;
		BistechMessages bistechMessage = null;

		try {

			session = HibernateUtil.getSession();

			query = session
			        .createQuery("select nomx from BistechMessages nomx, MsgFunction mf where nomx.msgState = :msgState and mf.objid = nomx.msgFuncOid "
							+ "and mf.processType = :processType order by mf.priority desc, nomx.txId, nomx.senderReference asc ");
			query.setParameter("msgState", BistechConstants.BISTECH_MESSAGE_STATE_SERIAL);
			query.setParameter("processType", JMSConstants.MSG_EXECUTE_TYPE_SERIAL);
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));
			List<?> nomxList = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, nomxList.size());

			SP spMessage = new SP();
			for (int i = 0; i < nomxList.size(); i++) {

				try {

					bistechMessage = (BistechMessages) nomxList.get(i);

					msgBody = HibernateUtil.clobToString(bistechMessage.getMsgLob());

					if (!msgBody.isEmpty()) {

						spMessage.put("XML", msgBody);
						spMessage.put("BISTECH_MSG_OID", bistechMessage.getObjid());
						spMessage.put("FILE_NAME", bistechMessage.getFileName());
						spMessage.put("SENDER_REFERENCE", bistechMessage.getSenderReference());
						spMessage.put("MSG_RCV_DATE", MKKDateTimeUtil.formatAsMKKDate(bistechMessage.getMsgRcvTime()));
						spMessage.put("MSG_SDR_DATE", MKKDateTimeUtil.formatAsMKKDate(bistechMessage.getMsgSdrTime()));
						spMessage.put("PREPARATION_DATE", (new MKKDateTime(true)).toString());
						spMessage.put("SENDER_MEMBER", KSPConstants.TAKASBANK_CODE);
						spMessage.put("SENDER", KSPConstants.TVS_USER_TVS991);
						spMessage.put("RECEIVER", KSPConstants.MKK_CODE);
						spMessage.put("VERSION", "0");
						spMessage.put("PROCESS_SERIAL", true);
						spMessage.put("MSG_FUNC_OID", bistechMessage.getMsgFuncOid());
						spMessage.put("BISTECH_MSG_OID", bistechMessage.getObjid());
						spMessage.setServiceName(MksServiceEnum.SERVICE_BISTECH_MESSAGE_SERIAL_EXECUTER);
						ServiceExecuter.executeInNewTx(spMessage);

						HibernateUtil.evict(bistechMessage);
					}
					else
						MkkLogger.log(MkkLevel.WARN, "BistechEngines >> processBistechMessageSerial, SENDER_REFERENCE: " + bistechMessage.getSenderReference() + " mesaj icerigi bos! ");

					spMessage.clear();
				}
				catch (Exception e) {
					if (bistechMessage != null) {
						MkkLogger.log(MkkLevel.WARN, "BistechEngines >> processBistechMessageSerial, Bistech: Referans : " + bistechMessage.getSenderReference() + " islenemedi. Hata aldi :" + e);
						BistechUtil.updateBistechMessageState(bistechMessage.getObjid(), BistechConstants.BISTECH_MESSAGE_STATE_ERROR, new KSPException(e).getCode());
					}
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_BISTECH_MESSAGE_PARALLEL_EXECUTE_PACKAGE)
	public SP bistechMessageParallelExecutePackage(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			BistechMessages bistechMessage = null;
			String msgBody;
			SP spMessage = new SP();
			List<String> nomxList;
			String logPrefix = "BistechEngines >> bistechMessageParallelExecutePackage ";

			try {
				nomxList = (List<String>) PackageUtil.getPackageContent(spin.getAsString("PROCESS_PACKAGE_OID"));
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				PackageUtil.clearTablePackageOid(Investor.class, spin.getAsString("PROCESS_PACKAGE_OID"));

				spin.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				spin.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);

				return spin;
			}

			for (int i = 0; i < nomxList.size(); i++) {

				try {
					bistechMessage = session.get(BistechMessages.class, nomxList.get(i));

					msgBody = HibernateUtil.clobToString(bistechMessage.getMsgLob());

					if (!msgBody.isEmpty()) {

						spMessage.put("XML", msgBody);
						spMessage.put("BISTECH_MSG_OID", bistechMessage.getObjid());
						spMessage.put("FILE_NAME", bistechMessage.getFileName());
						spMessage.put("SENDER_REFERENCE", bistechMessage.getSenderReference());
						spMessage.put("MSG_RCV_DATE", MKKDateTimeUtil.formatAsMKKDate(bistechMessage.getMsgRcvTime()));
						spMessage.put("MSG_SDR_DATE", MKKDateTimeUtil.formatAsMKKDate(bistechMessage.getMsgSdrTime()));
						spMessage.put("PREPARATION_DATE", (new MKKDateTime(true)).toString());
						spMessage.put("SENDER_MEMBER", KSPConstants.TAKASBANK_CODE);
						spMessage.put("SENDER", KSPConstants.TVS_USER_TVS991);
						spMessage.put("RECEIVER", KSPConstants.MKK_CODE);
						spMessage.put("VERSION", "0");
						spMessage.put("MSG_FUNC_OID", bistechMessage.getMsgFuncOid());
						spMessage.put("TXT_ID", bistechMessage.getTxId());
						spMessage.setServiceName(MksServiceEnum.SERVICE_BISTECH_MESSAGE_PARALLEL_EXECUTER);
						ServiceExecuter.executeInNewTx(spMessage);

						MkkLogger.log(MkkLevel.INFO, logPrefix + ", SENDER_REFERENCE: " + bistechMessage.getSenderReference() + " mesaji paralel isleniyor.");

						spMessage.clear();
						HibernateUtil.evict(bistechMessage);
					}
					else
						MkkLogger.log(MkkLevel.WARN, logPrefix + ", SENDER_REFERENCE: " + bistechMessage.getSenderReference() + " mesaj icerigi bos! ");
				}
				catch (Exception e) {
					if (bistechMessage != null) {
						MkkLogger.log(MkkLevel.WARN, logPrefix + ", Bistech: Referans : " + bistechMessage.getSenderReference() + " islenemedi. Hata aldi :", e);
						BistechUtil.updateBistechMessageState(bistechMessage.getObjid(), BistechConstants.BISTECH_MESSAGE_STATE_ERROR, new KSPException(e).getCode());
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_BISTECH_MESSAGE_PARALLEL_EXECUTER)
	public SP bistechMessageParallelExecuter(SP spin) throws KSPException {
		try {
			spin.setServiceName(MksServiceEnum.SERVICE_BISTECH_MESSAGE_DISPATCHER);
			ServiceExecuter.execute(spin);
			MkkLogger.log(MkkLevel.INFO, "BistechEngines >> bistechMessageParallelExecuter, SENDER_REFERENCE: " + spin.getAsString("SENDER_REFERENCE") + " mesaji queue ya atildi.");

			SP updateSP = new SP();
			updateSP.put("OBJID", spin.getAsString("BISTECH_MSG_OID"));
			updateSP.put("STATE", BistechConstants.BISTECH_MESSAGE_STATE_PROCESSED);
			updateSP.setServiceName(MksServiceEnum.SERVICE_BISTECH_MESSAGE_UPDATE);
			ServiceExecuter.execute(updateSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_BISTECH_MESSAGE_SERIAL_EXECUTER)
	public SP bistechMessageSerialExecuter(SP spin) throws KSPException {
		try {

			MkkLogger.log(MkkLevel.WARN, "BistechEngines >> bistechMessageSerialExecuter, BISTECH_SENDER_REFERENCE: " + spin.getAsString("SENDER_REFERENCE") + " mesaji seri olarak islemeye basladi.");

			bistechMessageDispatcher(spin);
			SP updateSP = new SP();
			updateSP.put("OBJID", spin.getAsString("BISTECH_MSG_OID"));
			updateSP.put("STATE", BistechConstants.BISTECH_MESSAGE_STATE_PROCESSED);
			updateSP.setServiceName(MksServiceEnum.SERVICE_BISTECH_MESSAGE_UPDATE);
			ServiceExecuter.execute(updateSP);

			MkkLogger.log(MkkLevel.WARN, "BistechEngines >> bistechMessageSerialExecuter, BISTECH_SENDER_REFERENCE: " + spin.getAsString("SENDER_REFERENCE") + " mesaji seri olarak islendi.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_BISTECH_MESSAGE_DISPATCHER)
	public SP bistechMessageDispatcher(SP spin) throws KSPException {

		String senderReference = "";
		String executeType = spin.existsAndNotBlank("PROCESS_SERIAL") ? JMSConstants.MSG_EXECUTE_TYPE_SERIAL : JMSConstants.MSG_EXECUTE_TYPE_PARALLEL;
		String executeQueue = CacheHelper.getCacheByOid(spin.getAsString("MSG_FUNC_OID"), MsgFunction.class).getQueueName();

		try {
			senderReference = spin.getAsString("SENDER_REFERENCE");
			BistechMessageExecuter executer = new BistechMessageExecuter(BaseConstants.CHANNEL_BISTECH, executeType, executeQueue);
			MkkLogger.log(MkkLevel.INFO, "BistechEngines >> bistechMessageDispatcher, Bistech: Referans : " + senderReference + " olan mesaj islenmeye baslaniyor!");
			executer.process(spin);
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
}