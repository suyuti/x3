package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.trade.orm.MbrTavbPreference;

public class MbrTavbPreferenceModel {

	
	public MbrTavbPreference findByIiMbrIdOid(String iiMbrIdOid) {
		return CacheHelper.findByField(MbrTavbPreference.class, "iiMbrIdOid", iiMbrIdOid);
	}
}
