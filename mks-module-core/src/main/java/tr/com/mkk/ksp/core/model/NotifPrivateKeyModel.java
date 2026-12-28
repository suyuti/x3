package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.notification.orm.NotifPrivateKey;

public class NotifPrivateKeyModel {

	public NotifPrivateKey findByPrivateKeyCode(String privateKeyCode) {
		return CacheHelper.findByField(NotifPrivateKey.class, "privateKeyCode", privateKeyCode);
	}
}