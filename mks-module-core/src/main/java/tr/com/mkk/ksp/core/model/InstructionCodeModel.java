package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;

public class InstructionCodeModel {

	public InstructionCode findByInstCode(String instCode) {
		return CacheHelper.findByField(InstructionCode.class, "instCode", instCode);
	}
}