package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.common.menu.orm.MkkMenuPage;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class MkkMenuPageModel {

	public MkkMenuPage findByPageName(String pageName) {
		return CacheHelper.findByField(MkkMenuPage.class, "pageName", pageName);
	}
}