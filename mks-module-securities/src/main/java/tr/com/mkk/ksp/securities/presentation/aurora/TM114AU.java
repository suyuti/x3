package tr.com.mkk.ksp.securities.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

@Component(name = MksComponent.Securities)
public class TM114AU extends AuroraScreenUI {

	/**
	 * @servicename MKK_TM114_GET_MKKCODE
	 * @return @throws
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM114_GET_MKKCODE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM114_GET_MKKCODE)
	public static CSBag getMkkCode(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spOut = new SP();
		SP spIn = new SP();
		try {
			String kurumKodu = inBag.get("KURUM_KODU").toString();

			if (StringUtils.isEmpty(kurumKodu))
				ExceptionHandler.throwCSException("Kurum Kodu alanı zorunludur. ");

			if (StringUtils.equals(kurumKodu, KSPConstants.MKK_CODE)) {

				spIn.put("TITLE", inBag.get("TITLE").toString());
				spIn.put("TAX_NO", inBag.get("TAX_NO").toString());
				spIn.put("SHORT_CODE", inBag.get("SHORT_CODE").toString());
				spIn.put("LONG_CODE", inBag.get("LONG_CODE").toString());
				spIn.setServiceName(MksServiceEnum.OI_MKK_CODE_QUERY_MKK);
				spOut = ServiceExecuter.execute(spIn);

				int index = 0;
				for (int i = 0; i < spOut.getSize("CODE_LIST"); i++) {
					outBag.put("LIST", index, "TITLE", spOut.getAsString("CODE_LIST", i, "TITLE"));
					outBag.put("LIST", index, "TAX_NO", spOut.getAsString("CODE_LIST", i, "TAX_NO"));
					outBag.put("LIST", index, "CODE3", spOut.getAsString("CODE_LIST", i, "SHORT_CODE"));
					outBag.put("LIST", index, "CODE5", spOut.getAsString("CODE_LIST", i, "LONG_CODE"));
					index++;
				}

			}
			else if (StringUtils.equals(kurumKodu, KSPConstants.TAKASBANK_CODE)) {

				String selectRadioButtonValue = inBag.get("TAKAS_SELECTED_VALUE").toString();
				if (StringUtils.equals(selectRadioButtonValue, SecuritiesConstants.TAKAS_UYE)) {

					spIn.put("TITLE", inBag.get("UYE_UNVAN").toString());
					spIn.put("TAX_NO", inBag.get("TAX_NO").toString());
					spIn.put("MEMBER_CODE", inBag.get("UYE_KODU").toString());
					spIn.put("FOR_MEMBER", true);
					spIn.setServiceName(MksServiceEnum.OI_TVS_CODE_QUERY);
					spOut = ServiceExecuter.execute(spIn);

					if (spOut.getSize("MEMBER_CODE_LIST") > 0) {
						outBag.put("LIST", 0, "TITLE", spOut.getAsString("MEMBER_CODE_LIST", 0, "TITLE"));
						outBag.put("LIST", 0, "TAX_NO", spOut.getAsString("MEMBER_CODE_LIST", 0, "TAX_NO"));
						outBag.put("LIST", 0, "MEMBER_CODE", spOut.getAsString("MEMBER_CODE_LIST", 0, "MEMBER_CODE"));
						outBag.put("MEMBER_CODE", spOut.getAsString("MEMBER_CODE_LIST", 0, "MEMBER_CODE"));
					}
					else {
						String response = spOut.getAsString("RESULT_CODE") + " : " + spOut.getAsString("RESULT_DESCRIPTION");
						ExceptionHandler.throwCSException(response);
					}
				}
				else if (StringUtils.equals(selectRadioButtonValue, SecuritiesConstants.TAKAS_MENKUL)) {
					spIn.put("SECURITY_TITLE", inBag.get("MENKUL_UNVAN").toString());
					spIn.put("SECURITY_CODE", inBag.get("MENKUL_KODU").toString());
					spIn.setServiceName(MksServiceEnum.OI_TVS_CODE_QUERY);
					spOut = ServiceExecuter.execute(spIn);

					if (spOut.getSize("SECURITY_CODE_LIST") > 0) {
						outBag.put("LIST", 0, "TITLE", spOut.getAsString("SECURITY_CODE_LIST", 0, "TITLE"));
						outBag.put("LIST", 0, "SECURITY_CODE", spOut.getAsString("SECURITY_CODE_LIST", 0, "SECURITY_CODE"));
					}
					else {
						String response = spOut.getAsString("RESULT_CODE") + " : " + spOut.getAsString("RESULT_DESCRIPTION");
						ExceptionHandler.throwCSException(response);
					}
				}

			}
			else if (StringUtils.equals(kurumKodu, KSPConstants.BIAS_CODE)) {

				spIn.put("TITLE", inBag.get("TITLE").toString());
				spIn.put("TAX_NO", inBag.get("TAX_NO").toString());
				spIn.put("SHORT_CODE", inBag.get("SHORT_CODE").toString());
				spIn.put("LONG_CODE", inBag.get("LONG_CODE").toString());
				spIn.setServiceName(MksServiceEnum.OI_BIST_CODE_QUERY);
				spOut = ServiceExecuter.execute(spIn);

				int index = 0;
				for (int i = 0; i < spOut.getSize("CODE_LIST"); i++) {
					outBag.put("LIST", index, "TITLE", spOut.getAsString("CODE_LIST", i, "TITLE"));
					outBag.put("LIST", index, "TAX_NO", spOut.getAsString("CODE_LIST", i, "TAX_NO"));
					outBag.put("LIST", index, "CODE3", spOut.getAsString("CODE_LIST", i, "SHORT_CODE"));
					outBag.put("LIST", index, "CODE5", spOut.getAsString("CODE_LIST", i, "LONG_CODE"));
					index++;
				}

			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}