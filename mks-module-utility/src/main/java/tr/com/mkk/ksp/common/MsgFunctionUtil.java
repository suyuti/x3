/*
 * Created on 27.Eyl.2005
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunctionEntries;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author osari
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public final class MsgFunctionUtil {

	// MSGTYPE ve MSGFUNCTIONCODE ile msgFunction döner
	public static MsgFunction getMsgFunctionByMsgTypeFuncCode(String msgTypeCode, String msgFunctionCode) {
		return new MsgFunctionModel().findByTypeAndMsgFunction(msgTypeCode, msgFunctionCode);
	}

	public ArrayList<MsgFunction> getMsgFunctionByMsgType(String msgTypeCode) {
		Collection<Object> arr = CacheHelper.getCacheAllCollectionByCacheName(MsgFunction.class);
		Iterator<Object> it = arr.iterator();
		MsgFunction msgFunction = null;
		ArrayList<MsgFunction> msgFunctionList = new ArrayList<MsgFunction>();
		while (it.hasNext()) {
			msgFunction = (MsgFunction) it.next();
			if (msgTypeCode.equals(msgFunction.getMsgType().getMsgType()))
				msgFunctionList.add(msgFunction);
		}

		return msgFunctionList;
	}

	public ArrayList<String> getMsgFunctionObjidListByMsgType(String msgTypeCode) {
		Collection<Object> arr = CacheHelper.getCacheAllCollectionByCacheName(MsgFunction.class);
		Iterator<Object> it = arr.iterator();
		MsgFunction msgFunction = null;
		ArrayList<String> msgFunctionObjidList = new ArrayList<String>();
		while (it.hasNext()) {
			msgFunction = (MsgFunction) it.next();
			if (msgTypeCode.equals(msgFunction.getMsgType().getMsgType()))
				msgFunctionObjidList.add(msgFunction.getObjid());
		}

		return msgFunctionObjidList;
	}

	/** Erdal */
	public MsgFunctionEntries getMsgFunctionEntriesByMsgTypeFuncCode(String msgTypeEntriesOid, String msgFunctionCode, String opType)
			throws KSPException {
		Session session = null;
		MsgFunctionEntries msgFuncEntries = null;
		try {
			if (null == msgFunctionCode)
				throw new IllegalArgumentException("Parameter cannot be null");
			session = HibernateUtil.getSession();
			String sqlStrUp = "select  mf" +
					" from MsgFunctionEntries  mf" +
					" where mf.msgType=:msgTypeOid" +
					" and mf.msgFunction=:msgFunctionCode" +
					" and mf.opStat=:opStat ";
			if (!"".equals(opType))
				sqlStrUp += "and mf.opType=:opType ";

			Query<?> query = session.createQuery(sqlStrUp);

			query.setParameter("msgTypeOid", msgTypeEntriesOid);
			query.setParameter("msgFunctionCode", msgFunctionCode);
			query.setParameter("opStat", "GR");
			if (!"".equals(opType))
				query.setParameter("opType", opType);

			List liste = null;
			liste = query.list();

			if (liste.size() > 0)
				msgFuncEntries = (MsgFunctionEntries) liste.get(0);

			return msgFuncEntries;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public SP getMsgFunction(SP spIn) throws KSPException {
		int order = 0;
		SP spout = new SP();
		MsgFunction msgFunction = null;
		if (spIn.existsKey("MSG_FUNC_OID")) {
			msgFunction = CacheHelper.getCacheByOid(spIn.getAsString("MSG_FUNC_OID"), MsgFunction.class);
		}
		else if (spIn.existsKey("MSG_TYPE_CODE") && spIn.existsKey("MSG_FUNC_CODE")) {
			msgFunction = getMsgFunctionByMsgTypeFuncCode(spIn.getAsString("MSG_TYPE_CODE"), spIn.getAsString("MSG_FUNC_CODE"));
		}
		else if (spIn.existsKey("MSG_FUNC_CODE")) {
			msgFunction = new MsgFunctionModel().findByMsgFunction(spIn.getAsString("MSG_FUNC_CODE"));
		}
		else if (spIn.existsKey("MSG_TYPE_OID")) {
			String msgTypeOid = spIn.getAsString("MSG_TYPE_OID");

			Collection<Object> arr = CacheHelper.getCacheAllCollectionByCacheName(MsgFunction.class);
			Iterator<Object> it = arr.iterator();
			while (it.hasNext()) {
				msgFunction = (MsgFunction) it.next();
				if (msgFunction.getMsgType().getObjid().equals(msgTypeOid)) {
					spout.put("MSG_FUNC_LIST", order, "MSG_FUNC_OID", msgFunction.getObjid());
					spout.put("MSG_FUNC_LIST", order, "MSG_FUNC_CODE", msgFunction.getMsgFunction());
					spout.put("MSG_FUNC_LIST", order, "MSG_FUNC_DESC", msgFunction.getFunctionDesc());
					spout.put("MSG_FUNC_LIST", order, "MSG_QUEUE", msgFunction.getQueueName());
					order++;
				}
			}
			return spout;
		}

		if (msgFunction != null) {
			spout.put("MSG_FUNC_OID", msgFunction.getObjid());
			spout.put("MSG_FUNC_CODE", msgFunction.getMsgFunction());
			spout.put("MSG_TYPE_OID", msgFunction.getMsgType().getObjid());
			spout.put("MSG_DESC", msgFunction.getFunctionDesc());
			spout.put("MSG_TYPE", msgFunction.getMsgType().getMsgType());
			spout.put("MSG_QUEUE", msgFunction.getQueueName());

		}
		return spout;
	}

	public static MsgFunction getMsgFunctionByOid(String msgFunctionOid) {
		if (null == msgFunctionOid)
			throw new IllegalArgumentException("Parameter cannot be null");

		return CacheHelper.getCacheByOid(msgFunctionOid, MsgFunction.class);
	}
}
