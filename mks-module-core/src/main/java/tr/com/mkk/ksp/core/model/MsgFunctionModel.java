package tr.com.mkk.ksp.core.model;

import java.util.Collection;
import java.util.Iterator;

import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MsgFunctionModel {

	public MsgFunction findByMsgFunction(String msgFunction) {
		return CacheHelper.findByField(MsgFunction.class, "msgFunction", msgFunction);
	}

	public MsgFunction findByTypeAndMsgFunction(String msgTypeCode, String msgFunctionCode) {
		if (null == msgFunctionCode)
			throw new IllegalArgumentException("Parameter cannot be null");

		Collection<Object> arr = CacheHelper.getCacheAllCollectionByCacheName(MsgFunction.class);
		Iterator<Object> it = arr.iterator();
		MsgFunction msgFunction = null;
		Object obj;
		while (it.hasNext()) {
			obj = it.next();
			if (obj == null) {
				MkkLogger.log(MkkLevel.INFO, "findByTypeAndMsgFunction : obj is null");
				return null;
			}

			msgFunction = (MsgFunction) obj;
			if (msgFunctionCode.equals(msgFunction.getMsgFunction())
			        && (msgTypeCode.equals(msgFunction.getMsgType().getMsgType())))
				return msgFunction;
		}

		return null;
	}
}