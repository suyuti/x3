
package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationTemplate;

public class NotificationTemplateModel {

	public NotificationSimpleTemplate findNotificationTemplateByMsgFunctionOid(String msgFunctionOid) {
		return CacheHelper.findByField(NotificationTemplate.class, NotificationSimpleTemplate.class, "msgFunctionOid", msgFunctionOid);
	}

	public NotificationSimpleTemplate findNotificationTemplateByTemplateCode(String templateCode) {
		return CacheHelper.findByField(NotificationTemplate.class, NotificationSimpleTemplate.class, "templateCode", templateCode);
	}

	public NotificationSimpleTemplate findNotificationTemplateBySwiftMessageType(String swiftMessageType) {
		return CacheHelper.findByField(NotificationTemplate.class, NotificationSimpleTemplate.class, "swiftMessageType", swiftMessageType);
	}
}