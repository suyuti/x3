package tr.com.mkk.ksp.unknownshare.kap;

import org.apache.commons.lang3.ArrayUtils;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.kapintegration.internal.KAPMessageFieldMappingUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;

public class KAPBPMapper {

	private static final String[] DEFAULT_PARAM_KEYS = {
			KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
			KSPConstants.MESSAGE_PARAM_MESSAGE_OID,
			KSPConstants.MESSAGE_PARAM_TYPE,
			KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,
			KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE,
			KSPConstants.KAP_GENERAL_FIELD_ANNOUNCEMENT_ID,
			KSPConstants.KAP_GENERAL_FIELD_EVENT_ID,
			KSPConstants.KAP_GENERAL_FIELD_MSG_SEQ_NO
	};

	public static SP mapSP(String purpose, SP spin) throws KSPException {
		SP spout = new SP();
		try {
			String[] defaultFields = (String[]) ArrayUtils.addAll(DEFAULT_PARAM_KEYS, KAPMessageFieldMappingUtil.getGeneralFields(purpose));

			spout.putAll(spin, defaultFields);
			spout.putAll(KAPBPUtils.getIsinProcessSP(spin));

			spout.put(UnknownShareConstants.PURPOSE, purpose);
			spout.put(UnknownShareConstants.KAP4_BP_PARAM_KAP_EVENT_ID, spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_EVENT_ID));

			// For notification
			putNotifParams(spin, spout);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	public static SP mapSPForCancelProcess(SP spin) throws KSPException {
		SP spout = new SP();

		spout.putAll(spin, DEFAULT_PARAM_KEYS);
		spout.put(UnknownShareConstants.KAP4_BP_PARAM_KAP_EVENT_ID, spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_EVENT_ID));

		// For notification
		putNotifParams(spin, spout);
		spout.put(UnknownShareConstants.KAP4_BP_PARAM_TRANSFORM_DATE, spin.get(UnknownShareConstants.KAP4_BP_PARAM_TRANSFORM_DATE));

		return spout;
	}

	public static void putNotifParams(SP spin, SP spout) throws KSPException {
		if (spin.existsAndNotBlank(KSPConstants.KAP_GENERAL_FIELD_ISIN)) {
			String isin = spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_ISIN);
			SP isinMicSP = UnknownShareUtil.getIsinMicsFromIsin(isin);
			String mbrIdOid = isinMicSP.getAsString("ISIN_MIC", 0, "ISSUER_MBR_OID");

			Member issuer = CacheHelper.getCacheByOid(mbrIdOid, Member.class);
			spout.put(UnknownShareConstants.KAP4_BP_PARAM_MBR_ID, issuer.getMbrId());
			spout.put(UnknownShareConstants.KAP4_BP_PARAM_MBR_TITLE, issuer.getTitle() != null ? issuer.getTitle() : "");
			spout.put(UnknownShareConstants.KAP4_BP_PARAM_ISIN, isin);
			spout.put(UnknownShareConstants.KAP4_BP_PARAM_OLD_ISIN_MIC_OID, isinMicSP.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID"));
		}
	}
}