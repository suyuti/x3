package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class MessageChannelModel {

	public MessageChannel findById(String id) {
		return CacheHelper.findByField(MessageChannel.class, "id", id);
	}

	public MessageChannel findByName(String name) {
		return CacheHelper.findByField(MessageChannel.class, "name", name);
	}
}
