package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.instruction.orm.ElusInstCodeRelation;

public class ElusInstCodeRelationModel {

	public ElusInstCodeRelation findByInstCodeOid(String instCodeOid) {
		return CacheHelper.findByField(ElusInstCodeRelation.class, "instCodeOid", instCodeOid);
	}
}