package tr.com.mkk.ksp.unknownshare.kap;

import java.util.List;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.kapintegration.internal.KAPMessageFieldMappingUtil;
import tr.com.mkk.ksp.kapintegration.orm.KAPMessageFieldMapping;

public class KAPBPUtils {

	public static SP getIsinProcessSP(SP spIn) throws KSPException {
		if (spIn.existsAndNotEmpty(KSPConstants.PARAM_ISIN_DETAILS, 0, KSPConstants.PARAM_ISIN_PROCESS_SP))
			return spIn.get(KSPConstants.PARAM_ISIN_DETAILS, 0, KSPConstants.PARAM_ISIN_PROCESS_SP).toSP();
		else
			return null;
	}

	public static void checkMandatoryFields(SP spIn, String purpose) throws KSPException {
		List<KAPMessageFieldMapping> mandatoryFieldList = KAPMessageFieldMappingUtil.getMandatoryFields(purpose);
		SP processFieldSP = KAPBPUtils.getIsinProcessSP(spIn);

		String[] mksProcessFields;
		for (KAPMessageFieldMapping mandatoryField : mandatoryFieldList) {
			mksProcessFields = mandatoryField.getMksProcessFields();
			for (String mksProcessField : mksProcessFields) {
				if (!(processFieldSP.existsAndNotBlank(mksProcessField) || spIn.existsAndNotBlank(mksProcessField)))
					throw new KSPException(ErrorConstants.SP001_errorCode, "Bir hata oluştu. Eksik parametre: {0} ", new String[] { mksProcessField });
			}
		}
	}
}