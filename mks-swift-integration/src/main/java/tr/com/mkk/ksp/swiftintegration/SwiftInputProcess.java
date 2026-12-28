package tr.com.mkk.ksp.swiftintegration;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.swiftintegration.constants.SwiftConstants;
import tr.com.mkk.ksp.swiftintegration.executer.SwiftMessageExecuter;
import tr.com.mkk.ksp.swiftintegration.orm.SwiftIn;
import tr.com.mkk.ksp.swiftintegration.orm.SwiftProcessMapping;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Swift_Integration)
public class SwiftInputProcess {

	@MksService(serviceName = MksServiceEnum.SWIFT_PROCESS_MESSAGE_SYNC_ENGINE)
	public SP processSwiftInForSync(SP spIn) throws Exception {
		spIn.put("IS_ASYNC", false);
		processSwiftIn(spIn);
		return spIn;
	}

	@MksService(serviceName = MksServiceEnum.SWIFT_PROCESS_MESSAGE_ASYNC_ENGINE)
	public SP processSwiftInForAsync(SP spIn) throws Exception {
		spIn.put("IS_ASYNC", true);
		processSwiftIn(spIn);
		return spIn;
	}

	public SP processSwiftIn(SP spIn) throws Exception {

		Session session = null;
		Query<?> query = null;
		SwiftIn swiftInObj = null;
		SP swiftMsgSP = new SP();
		SP spMsg = new SP();
		String purpose = "";
		String type = "";
		String queue = "";

		try {
			session = HibernateUtil.getSession();
			spMsg.put("SENDER", KSPConstants.SWIFT_USER);
			spMsg.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
			spMsg.put("MSG_CHANNEL", BaseConstants.CHANNEL_SWIFT);
			spMsg.put("ORDER_INDEX", spIn.existsKey("ORDER_INDEX") ? spIn.getAsString("ORDER_INDEX") : "1");

			String swiftInquery = "select si from SwiftIn si, SwiftProcessMapping sp where si.read =:read and si.msgFunction not in (:msgFunctionList) and si.msgType=sp.swiftMsgType and si.msgFunction=sp.swiftMsgFunction  ";

			if (spIn.existsAndNotEmpty("IS_ASYNC") && spIn.get("IS_ASYNC").toBoolean()) {
				swiftInquery += " and sp.queue is not null ";
			}
			else {
				swiftInquery += " and sp.queue is null ";
			}

			swiftInquery += " order by si.receivedDate desc";

			query = session.createQuery(swiftInquery);

			query.setParameterList("msgFunctionList", SwiftConstants.SWIFT_EGK_MSG_FUNCTIONS);
			query.setParameter("read", SwiftConstants.SWIFT_RECORD_UNREAD);
			query.setMaxResults(Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT")));

			List<?> list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (int i = 0; i < list.size(); i++) {

				try {

					swiftInObj = (SwiftIn) list.get(i);

					swiftMsgSP.clear();
					spMsg.remove("TYPE");
					spMsg.remove("PURPOSE");
					queue = "";

					String[] msgTypePupose = findPurpose(String.valueOf(swiftInObj.getMsgType()), swiftInObj.getMsgFunction());

					type = msgTypePupose[0];
					purpose = msgTypePupose[1];
					queue = msgTypePupose[2];

					spMsg.put("TYPE", type);
					spMsg.put("PURPOSE", purpose);
					spMsg.put("QUEUE_NAME", queue);
					spMsg.put("SENDER_REFERENCE", swiftInObj.getSendRef() + System.nanoTime());

					swiftMsgSP.putAll(spMsg);

					swiftMsgSP.put("XML", HibernateUtil.clobToString(swiftInObj.getMsgBodyMx()));

					swiftMsgSP.put("EXT_MSG_TYPE", swiftInObj.getMsgFunction());
					swiftMsgSP.put("RELATED_REF", swiftInObj.getSendRef());
					swiftMsgSP.put("SWIFT_IN_OID", swiftInObj.getObjid());
					swiftMsgSP.put("SWIFTIN_OBJID", swiftInObj.getObjid());
					swiftMsgSP.put("SWIFTIN_MSGTYPE", swiftInObj.getMsgType());
					swiftMsgSP.put("SWIFTIN_SENDER_BIC", swiftInObj.getSenderBic());
					swiftMsgSP.put("SWIFTIN_MSG_BODY_MT", HibernateUtil.clobToString(swiftInObj.getMsgBodyMt()));
					swiftMsgSP.put("SWIFTIN_MSGFUNCTION", swiftInObj.getMsgFunction());
					swiftMsgSP.putAll(processMessage(swiftMsgSP));

					if (swiftInObj.getMsgType() != Integer.parseInt(KSPConstants.MSG_TYPE_535)
							&& swiftInObj.getMsgType() != Integer.parseInt(KSPConstants.MSG_TYPE_565)) {
						if (swiftMsgSP.existsKey("FOP_ORDER_OID")) {
							swiftInObj.setMsgIdOid(swiftMsgSP.getAsString("FOP_ORDER_MSG_ID_OID"));
							swiftInObj.setErrorCodeOid(swiftMsgSP.getAsString("FOP_ORDER_ERROR_CODE_OID"));
							swiftInObj.setSwiftProcessRef(swiftMsgSP.getAsString("FOP_ORDER_SWIFT_PROCESS_REF"));
						}
					}
					swiftInObj.setReceivedDate(new MKKDateTime().getDateTime());
					swiftInObj.setRead(SwiftConstants.SWIFT_RECORD_READ);
					swiftInObj.setMsgIdOid(swiftMsgSP.getAsString("MESSAGE_OID"));
					session.update(swiftInObj);
					session.flush();
				}
				catch (Exception e) {

					MkkLogger.log(MkkLevel.WARN, "SWIFTIN tablosundan alınan hata: " + Tools.stackTraceToString(e));

					String excCode = "";
					if (e instanceof KSPException) {
						excCode = ((KSPException) e).getCode();
					}
					else {
						excCode = new KSPException(e).getCode();
					}

					if (swiftInObj != null) {
						MkkLogger.log(MkkLevel.WARN,
								"SWIFTIN tablosundan " + swiftInObj.getObjid() + " objidli kayıt işlenirken hata aldı alınan hata :" + Tools.stackTraceToString(e));
					}

					swiftInObj.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(excCode).getObjid());
					swiftInObj.setRead(excCode.equals(ErrorConstants.HK173_errorCode) ? SwiftConstants.SWIFT_RECORD_EGK : SwiftConstants.SWIFT_RECORD_ERROR);
					swiftInObj.setReceivedDate(new MKKDateTime().getDateTime());
					swiftInObj.setMsgIdOid(swiftMsgSP.existsKey("MESSAGE_OID") ? swiftMsgSP.getAsString("MESSAGE_OID") : "");
					session.update(swiftInObj);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		return new SP();
	}

	public String[] findPurpose(String swiftMsgType, String swiftMsgFunction) throws DaoException {
		String[] result = new String[] { "", "", "" };
		Query<?> query = HibernateUtil.getSession().createQuery("select sm from SwiftProcessMapping sm where sm.swiftMsgType = :swiftMsgType and sm.swiftMsgFunction = :swiftMsgFunction ");
		query.setParameter("swiftMsgType", swiftMsgType);
		query.setParameter("swiftMsgFunction", swiftMsgFunction);
		SwiftProcessMapping sm = (SwiftProcessMapping) query.list().get(0);
		result[0] = sm.getMsgType();
		result[1] = sm.getMsgFunction();
		result[2] = sm.getQueue();
		return result;
	}

	@MksService(serviceName = MksServiceEnum.SWIFT_CALL_PROCESS_MESSAGE)
	public SP callProcessSwiftIn(SP spIn) throws Exception {
		SP swiftMsgSP = new SP();
		SP spMsg = new SP();
		try {

			String msgType = spIn.getAsString("TYPE");
			String purpose = spIn.getAsString("PURPOSE");
			spMsg.put("SENDER", KSPConstants.SWIFT_USER);
			spMsg.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
			spMsg.put("MSG_CHANNEL", BaseConstants.CHANNEL_SWIFT);
			spMsg.put("ORDER_INDEX", spIn.existsKey("ORDER_INDEX") ? spIn.getAsString("ORDER_INDEX") : "1");
			spMsg.put("TYPE", msgType);
			spMsg.put("PURPOSE", purpose);
			spMsg.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));

			swiftMsgSP.putAll(spMsg);

			swiftMsgSP.put("EXT_MSG_TYPE", msgType);
			swiftMsgSP.put("RELATED_REF", spIn.getAsString("SENDER_REFERENCE"));
			swiftMsgSP.put("SWIFT_IN_OID", "");
			swiftMsgSP.put("SWIFTIN_OBJID", "");
			swiftMsgSP.put("XML", spIn.getAsString("XML"));
			swiftMsgSP.put("SWIFTIN_MSGTYPE", msgType);
			swiftMsgSP.put("SWIFTIN_MSGFUNCTION", purpose);
			swiftMsgSP.put("SWIFTIN_SENDER_BIC", CacheUtil.getGeneralParamByKeyCode("MKK_BIC_CODE", KSPConstants.MKK_BIC_CODE).getKeyValue());
			swiftMsgSP.put("SWIFTIN_MSG_BODY_MT", spIn.getAsString("XML"));
			swiftMsgSP.putAll(processMessage(swiftMsgSP));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return swiftMsgSP;
	}

	@MksService(serviceName = MksServiceEnum.SWIFT_PROCESS_MESSAGE_WSDISTPATCHER)
	public SP processMessage(SP spin) throws KSPException {
		SP spOut = null;
		try {
			MkkLogger.log(MkkLevel.INFO, "Referans : " + spin.getAsString("SENDER_REFERENCE") + " olan mesaj islenmeye baslaniyor!");

			String executeType = StringUtils.isNotBlank(spin.getAsStringNotFound("QUEUE_NAME")) ? JMSConstants.MSG_EXECUTE_TYPE_PARALLEL : JMSConstants.MSG_EXECUTE_TYPE_SERIAL;

			SwiftMessageExecuter executer = new SwiftMessageExecuter(BaseConstants.CHANNEL_SWIFT, executeType, spin.getAsStringNotFound("QUEUE_NAME"));
			spOut = executer.process(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@RemoteService
	@MksService(serviceName = MksServiceEnum.SWIFT_GET_EGK_SWIFT_MESSAGE)
	public static SP getEgkSwiftMessage(SP spin) throws KSPException {

		Session session = null;
		Query<?> query = null;
		SwiftIn swiftInObj = null;
		SP swiftMsgSP = new SP();
		SP spMsg = new SP();
		String purpose = "";
		String type = "";

		try {

			session = HibernateUtil.getSession();
			spMsg.put("SENDER", KSPConstants.SWIFT_USER);
			spMsg.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
			spMsg.put("MSG_CHANNEL", BaseConstants.CHANNEL_SWIFT);

			query = session.createQuery("select si from SwiftIn si where si.read =:read and si.msgFunction in (:msgFunctionList) order by si.receivedDate desc ");
			query.setParameterList("msgFunctionList", SwiftConstants.SWIFT_EGK_MSG_FUNCTIONS);
			query.setParameter("read", SwiftConstants.SWIFT_RECORD_UNREAD);

			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {

				swiftInObj = (SwiftIn) list.get(i);

				spMsg.put("TYPE", type);
				spMsg.put("PURPOSE", purpose);
				spMsg.put("SENDER_REFERENCE", swiftInObj.getSendRef() + System.nanoTime());

				swiftMsgSP.putAll(spMsg);

				swiftMsgSP.put("SWIFT_MSG_TABLE", i, "SWIFTIN_MSG_BODY_XML_MX", HibernateUtil.clobToString(swiftInObj.getMsgBodyMx()));
				swiftMsgSP.put("SWIFT_MSG_TABLE", i, "RELATED_REF", swiftInObj.getSendRef());
				swiftMsgSP.put("SWIFT_MSG_TABLE", i, "SWIFTIN_OBJID", swiftInObj.getObjid());
				swiftMsgSP.put("SWIFT_MSG_TABLE", i, "SWIFTIN_MSGTYPE", swiftInObj.getMsgType());
				swiftMsgSP.put("SWIFT_MSG_TABLE", i, "SWIFTIN_SENDER_BIC", swiftInObj.getSenderBic());
				swiftMsgSP.put("SWIFT_MSG_TABLE", i, "SWIFTIN_MSG_BODY_MT", HibernateUtil.clobToString(swiftInObj.getMsgBodyMt()));
				swiftMsgSP.put("SWIFT_MSG_TABLE", i, "SWIFTIN_MSGFUNCTION", swiftInObj.getMsgFunction());
				swiftMsgSP.put("SWIFT_MSG_TABLE", i, "SWIFT_OUTPUT_DATE", swiftInObj.getSwiftOutputDate());

				swiftInObj.setReceivedDate(new MKKDateTime().getDateTime());
				swiftInObj.setRead(SwiftConstants.SWIFT_RECORD_READ);
				session.update(swiftInObj);
				session.flush();
				MkkLogger.log(MkkLevel.INFO, "SWIFTINforEgk tablosundan objid : " + swiftInObj.getObjid() + " sendRef : " + swiftInObj.getSendRef() + " olan kayıt okundu.");

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return swiftMsgSP;
	}
}