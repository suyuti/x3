package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.member.orm.Member;

public class MemberModel {
	public Member findByMbrId(String mbrId) {
		return CacheHelper.findByField(Member.class, "mbrId", mbrId);
	}

	public Member findByAloMkkKodu(String aloMkkKodu) {
		return CacheHelper.findByField(Member.class, "aloMkkKodu", aloMkkKodu);
	}

}