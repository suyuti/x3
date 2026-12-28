package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.notification.orm.InvNotifRule;

public class InvNotifRuleModel {

	public InvNotifRule findByInstCodeOid(String instCodeOid) {
		return CacheHelper.findByField(InvNotifRule.class, "instCodeOid", instCodeOid);
	}

}