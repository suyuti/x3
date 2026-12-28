package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.ecommodity.report.RP423Base;

public class RP423 extends AbstractReport {

	@Override
	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spin = new SP();

		String settlementDate = bagIn.existsBagKey(PARAM_KEY_SETTLEMENT_DATE) ? bagIn.get(PARAM_KEY_SETTLEMENT_DATE).toString() : "";
		String member = bagIn.existsBagKey(PARAM_KEY_MEMBER) ? bagIn.get(PARAM_KEY_MEMBER).toString() : "";
		
		validateDate(settlementDate, member);
		
		SPUtil.copyCSBagIntoSP(bagIn, spin);
		return new RP423Base().getSqlStringWithParams(spin);
	}

	private static void validateDate(String settlementDate, String member) throws CSException {
		
		try {
			if (settlementDate.isEmpty())
				ExceptionHandler.throwCSException("Takas tarihi boş bırakılamaz.");

			MKKDateTime compareDate = MKKDateTimeUtil.addDays(new MKKDateTime(), -7);

			if (MKKDateTimeUtil.isAfterDate(compareDate, new MKKDateTime(settlementDate)) && !member.equals(KSPConstants.MKK_CODE))
				ExceptionHandler.throwCSException("Tarih en fazla 7 gün öncesi seçilebilir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}
}