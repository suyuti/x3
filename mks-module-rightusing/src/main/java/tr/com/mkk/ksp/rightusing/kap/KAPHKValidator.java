package tr.com.mkk.ksp.rightusing.kap;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.kapintegration.internal.KAPMessageFieldMappingUtil;
import tr.com.mkk.ksp.kapintegration.orm.KAPMessageFieldMapping;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class KAPHKValidator {

	public static boolean checkMandatoryFieldsUpdateToBlankOrZero(SP detailSP, String purpose) throws KSPException {
		List<KAPMessageFieldMapping> mandatoryFieldList = KAPMessageFieldMappingUtil.getMandatoryFields(purpose);
		
		for (KAPMessageFieldMapping mandatoryField : mandatoryFieldList) {
			for (String mksProcessField : mandatoryField.getMksProcessFields()) {
				if (StringUtils.isBlank(detailSP.getAsString(mksProcessField)) || detailSP.getAsString(mksProcessField).equals("0"))
					return true;
			}
		}

		return false;
	}

	public static boolean checkMandatoryFields(SP spIn, String purpose) throws KSPException {
		return checkMandatoryFields(spIn, purpose, 0);
	}

	public static boolean checkMandatoryFields(SP spIn, String purpose, int installmentNo) throws KSPException {
		boolean byPass = false;
		try {
			List<KAPMessageFieldMapping> mandatoryFieldList = KAPMessageFieldMappingUtil.getMandatoryFields(purpose);
			String[] mksProcessFields;

			for (KAPMessageFieldMapping mandatoryField : mandatoryFieldList) {

				mksProcessFields = mandatoryField.getMksProcessFields();

				for (String mksProcessField : mksProcessFields) {

					if (mandatoryField.isGeneral() && !spIn.existsAndNotBlank(mksProcessField))
						throw new KSPException(ErrorConstants.SP001_errorCode, "Bir hata oluştu. Eksik parametre: {0} ", new String[] { mksProcessField });
					
					else {
						// Pesin icin 0. kayit olarak geliyor, ancak taksitlide taksitler 1 den basliyor
						SP processFieldSP = KAPHKUtils.getIsinProcessSP(spIn, installmentNo);

						if (!(processFieldSP.existsKey(mksProcessField) || spIn.existsKey(mksProcessField))) 
							throw new KSPException(ErrorConstants.SP001_errorCode, "Bir hata oluştu. Eksik parametre: {0} ", new String[] { mksProcessField });
						
						else {
							if (isZero(processFieldSP.getAsStringNotFound(mksProcessField)))
								byPass = true;

							if (isZero(spIn.getAsStringNotFound(mksProcessField)))
								byPass = true;
						}

						if (purpose.equals(KSPConstants.KAP4_PURPOSE_DIVIDEND) && processFieldSP.existsAndNotEmpty(RightUsingConstants.KAP4_HK_PARAM_RATIO)) {
							BigDecimal brutPercentage = processFieldSP.get(RightUsingConstants.KAP4_HK_PARAM_BRUT_RATIO).toBigDecimalByTR();
							BigDecimal netPercentage  = processFieldSP.get(RightUsingConstants.KAP4_HK_PARAM_RATIO).toBigDecimalByTR();

							if (brutPercentage.compareTo(netPercentage) == -1)
								throw new KSPException(RightUsingConstants.KAP4_HK_PARAM_BRUT_RATIO + " değerinden " + RightUsingConstants.KAP4_HK_PARAM_RATIO + " değerinden küçük olamaz");
						}
					}
				}
			}
		}
		catch (KSPException kspExc) {
			byPass = true;
			String senderReference = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);
			MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : Kap mesaj parametreleri zorunlu alan kontrol hatası : ").concat(kspExc.getMessage()));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return byPass;
	}

	private static boolean isZero(String paramValue) {
		try {
			return new BigDecimal(paramValue).compareTo(BigDecimal.ZERO) == 0;
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "KAPHKValidator >> isZero >> Method failed but ignored: " + e.getMessage());
		}

		return false;
	}

	public static boolean chechMandatoryFieldsForBIST(String purpose, SP spIn, int installmentNo) throws KSPException {
		List<KAPMessageFieldMapping> mandatoryFieldList = KAPMessageFieldMappingUtil.getMandatoryFields(purpose);
		String senderReference = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);
		String[] mksProcessFields;

		SP processFieldSP = KAPHKUtils.getIsinProcessSP(spIn, installmentNo);

		for (KAPMessageFieldMapping mandatoryField : mandatoryFieldList) {

			mksProcessFields = mandatoryField.getMksProcessFields();

			for (String mksProcessField : mksProcessFields) {
				if (!(spIn.existsAndNotEmpty(mksProcessField) || (processFieldSP != null && processFieldSP.existsAndNotEmpty(mksProcessField)))) {
					MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : Eksik parametre : ").concat(mksProcessField));
					return false;
				}

				if (isZero(spIn.getAsStringNotFound(mksProcessField))) {
					MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : Surec bazli sifir (0) olan parametre : ").concat(mksProcessField));
					return false;
				}

				if (processFieldSP != null && isZero(processFieldSP.getAsStringNotFound(mksProcessField))) {
					MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : Detay bazli sifir (0) olan parametre : ").concat(mksProcessField));
					return false;
				}
			}
		}

		return true;
	}
}