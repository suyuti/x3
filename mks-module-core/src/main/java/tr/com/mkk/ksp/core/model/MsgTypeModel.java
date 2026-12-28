package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.accesscontrol.orm.MsgType;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class MsgTypeModel {

	public MsgType findByMsgType(String msgType) {
		return CacheHelper.findByField(MsgType.class, "msgType", msgType);
	}
}