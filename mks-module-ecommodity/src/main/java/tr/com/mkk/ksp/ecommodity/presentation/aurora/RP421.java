package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DC_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP421 extends AbstractReport {

	@Override
	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();
		
		String startDate  = bagIn.existsBagKey(PARAM_KEY_START_DATE) ? bagIn.get(PARAM_KEY_START_DATE).toString() : "";
		String endDate    = bagIn.existsBagKey(PARAM_KEY_END_DATE)   ? bagIn.get(PARAM_KEY_END_DATE).toString()   : "";
		String mbrId      = bagIn.existsBagKey(PARAM_KEY_MBR_ID)     ? bagIn.get(PARAM_KEY_MBR_ID).toString()     : "";
		String isin       = bagIn.existsBagKey(PARAM_KEY_ISIN)       ? bagIn.get(PARAM_KEY_ISIN).toString()       : "";
		String mic        = bagIn.existsBagKey(PARAM_KEY_MIC)        ? bagIn.get(PARAM_KEY_MIC).toString()        : "";
		String dcFlag     = bagIn.existsBagKey(PARAM_KEY_DC_FLAG)    ? bagIn.get(PARAM_KEY_DC_FLAG).toString()    : "";
		String member     = bagIn.existsBagKey(PARAM_KEY_MEMBER)     ? bagIn.get(PARAM_KEY_MEMBER).toString()     : "";
		
		
		StringBuilder stringBuilder = new StringBuilder();
		
		stringBuilder.append(" /* RP421 ELÜS Hatalı Emirler Raporu */                                       ");	
		stringBuilder.append(" SELECT  ETO.MBR_ID                                           UYE,            ");
		stringBuilder.append("         ETO.ISIN                                             ISIN,           "); 
		stringBuilder.append("         ETO.ADD_DEF_CODE                                     EK_TANIM,       ");
		stringBuilder.append("         ETO.MBR_ACC_NO                                       HESAP_NO,       ");
		stringBuilder.append("         ETO.AMOUNT                                           ADET,           ");
		stringBuilder.append("         DECODE(ETO.DC_FLAG, 'C', 'ALIM', 'D', 'SATIM')       ALIM_SATIM,     ");
		stringBuilder.append("         TO_CHAR(ETO.SETTLEMENT_DATE, 'DD/MM/YYYY')           TAKAS_TARIHI,   ");
		stringBuilder.append("         EC.ERROR_CODE                                        HATA_KODU,      ");
		stringBuilder.append("         EC.ERROR_DESC                                        HATA_ACIKLAMASI ");
		
		stringBuilder.append("   FROM  EC_TRADE_ORDERS ETO, ERROR_CODES EC, ISINS_MICS IM, MICS MIC         ");
		                                                                                                     
		stringBuilder.append("  WHERE  EC.OBJID            =  ETO.ERROR_CODE_OID                            ");
		stringBuilder.append("    AND  IM.OBJID            =  ETO.ISIN_MIC_OID                              ");
		stringBuilder.append("    AND  MIC.OBJID           =  IM.MIC_OID                                    ");
 		stringBuilder.append("    AND  ETO.ERROR_CODE_OID != '0000'                                         ");

		
	
		validateDates(startDate, endDate, member);
		
		if (StringUtils.isNotBlank(startDate) && StringUtils.isNotBlank(endDate)) {
			stringBuilder.append(" AND TRUNC(ETO.CREATION_DATE) BETWEEN TO_DATE(?, 'YYYYMMDD') AND TO_DATE(?, 'YYYYMMDD') ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", startDate);
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", endDate);
		}

		if (StringUtils.isNotBlank(mbrId)) {
			stringBuilder.append(" AND ETO.MBR_ID = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", mbrId);
		}

		if (StringUtils.isNotBlank(isin)) {
			stringBuilder.append(" AND ETO.ISIN = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", isin);
		}

		if (StringUtils.isNotBlank(mic)) {
			stringBuilder.append(" AND MIC.MIC = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", mic);
		}

		if (StringUtils.isNotBlank(dcFlag)) {
			stringBuilder.append(" AND ETO.DC_FLAG = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", dcFlag);
		}

		stringBuilder.append(" ORDER BY ETO.SETTLEMENT_DATE DESC ");
		
		spOut.put(PARAM_KEY_SQL_STR, stringBuilder.toString());

		return spOut;
	}
	
	public static void validateDates(String startDate, String finishDate, String member) throws CSException {
		try {
			if (startDate.isEmpty())
				ExceptionHandler.throwCSException("Başlangıç tarihi boş bırakılamaz.");

			MKKDateTime compareDate = MKKDateTimeUtil.addDays(new MKKDateTime(startDate), 7);

			if (MKKDateTimeUtil.isBeforeDate(compareDate, new MKKDateTime(finishDate)) && !member.equals(KSPConstants.MKK_CODE))
				ExceptionHandler.throwCSException("Tarih aralığı en fazla bir hafta olmalıdır.");
			
			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(startDate), new MKKDateTime(finishDate))) 
				ExceptionHandler.throwCSException("Başlangıç tarihi, bitiş tarihinden büyük olamaz.");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}

}