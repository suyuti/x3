package tr.com.mkk.ksp.generalassembly.kap;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.generalassembly.internal.GKConstants;
import tr.com.mkk.ksp.generalassembly.internal.GKUtil;
import tr.com.mkk.ksp.generalassembly.orm.GkInfo;
import tr.com.mkk.ksp.kapintegration.internal.KAPMessageFieldMappingUtil;
import tr.com.mkk.ksp.member.orm.Member;

public class KAPGKMapper {

	private static final String[] DEFAULT_PARAM_KEYS = {
			KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
			KSPConstants.MESSAGE_PARAM_MESSAGE_OID,
			KSPConstants.MESSAGE_PARAM_SENDER_USER,
			KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,
			KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE,
			KSPConstants.KAP_GENERAL_FIELD_ISIN,
			KSPConstants.KAP_GENERAL_FIELD_ANNOUNCEMENT_ID,
			KSPConstants.KAP_GENERAL_FIELD_EVENT_ID
	};

	public static SP mapForAddSP(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			String[] defaultFields = (String[]) ArrayUtils.addAll(DEFAULT_PARAM_KEYS, KAPMessageFieldMappingUtil.getGeneralFields(KSPConstants.KAP4_PURPOSE_GENERAL_ASSEMBLY));

			// Common parameters
			spout.putAll(spin, defaultFields);

			String isin = spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_ISIN);
			SP spIsin = GKUtil.getIsin(isin, "");

			Member issuerMember = CacheHelper.getCacheByOid(spIsin.getAsString("MBR_ID_OID"), Member.class);

			spout.put("ISSUER_MBR_ID", issuerMember.getMbrId());
			spout.put("GEN_ASSL_START_TIME", StringUtils.remove(spin.getAsString("GEN_ASSL_START_TIME"), ":"));

			StringBuilder placeBuilder = new StringBuilder();
			placeBuilder.append(spin.getAsString("GEN_ASSL_ADDRESS"));
			placeBuilder.append(" ");
			placeBuilder.append(spin.getAsString("GEN_ASSL_DISTRICT"));
			placeBuilder.append("/");
			placeBuilder.append(spin.getAsString("GEN_ASSL_CITY"));
			placeBuilder.append(" ");
			placeBuilder.append(spin.getAsString("GEN_ASSL_COUNTRY"));

			spout.put("FROM_KAP", true);
			spout.put("MIC", KSPConstants.MICS_XIST);
			spout.put("GEN_ASSL_PLACE", placeBuilder.toString());
			spout.put("GEN_ASSL_DEFINITION", "");
			if (spout.existsAndNotBlank("GEN_ASSL_TYPE"))
				spout.put("GEN_ASSL_TYPE", getGKType(spout.getAsString("GEN_ASSL_TYPE")));

			spout.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.GENEL_KURUL);
			spout.put(KSPConstants.MESSAGE_PARAM_PURPOSE, GKConstants.PURPOSE_INSERT_GK_INFO);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	public static SP mapForCancelSP(SP spin, GkInfo gkInfo) throws KSPException {
		SP spout = new SP();
		try {
			String[] defaultFields = (String[]) ArrayUtils.addAll(DEFAULT_PARAM_KEYS, KAPMessageFieldMappingUtil.getGeneralFields(KSPConstants.KAP4_PURPOSE_GENERAL_ASSEMBLY));

			// Common parameters
			spout.putAll(spin, defaultFields);

			spout.put("MIC", KSPConstants.MICS_XIST);

			SP spIsin = GKUtil.getIsin("", gkInfo.getIsinOid());
			spout.put("ISIN", spIsin.getAsString("ISIN"));
			spout.put("ISIN_DEF", spIsin.getAsString("DESCRIPTION"));

			Member issuerMember = CacheHelper.getCacheByOid(gkInfo.getIssuerMbrOid(), Member.class);
			spout.put("ISSUER_MBR_ID", issuerMember.getMbrId());
			spout.put("ISSUER_MBR_TITLE", issuerMember.getTitle());

			spout.put("FROM_KAP", true);
			spout.put("REFNO", gkInfo.getGkRefNum());
			spout.put("GEN_ASSL_TYPE", gkInfo.getGkType());
			spout.put("GEN_ASSL_PLACE", gkInfo.getPlace());
			spout.put("GEN_ASSL_DEFINITION", gkInfo.getGkDef());
			spout.put("GEN_ASSL_START_DATE", gkInfo.getStartDate());
			spout.put("GEN_ASSL_START_TIME", gkInfo.getStartTime());
			spout.put("USER_CODE", spout.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER));
			spout.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.GENEL_KURUL);
			spout.put(KSPConstants.MESSAGE_PARAM_PURPOSE, GKConstants.PURPOSE_CANCEL_GK_INFO);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	private static String getGKType(String kapGKType) {
		switch (kapGKType) {
		case "OL":
			return "1";
		case "OU":
			return "2";
		case "IM":
			return "3";
		}

		return "";
	}
}