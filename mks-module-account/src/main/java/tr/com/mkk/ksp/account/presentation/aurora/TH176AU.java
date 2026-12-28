package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;

public class TH176AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * Service Name : MKK_ACCOUNT_GET_MERNIS_ADDRESS_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ACCOUNT_GET_MERNIS_ADDRESS_LIST)
	public static CSBag getMernisAddressInfoList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String tckn = inBag.get("TCKN").toString();
			String birthDate = inBag.get("BIRTH_DATE").toString();
			
			if (tckn.length() < 11)
				throw new KSPException(ErrorConstants.TM913_errorCode, "TCKN 11 nümerik karakterden oluşabilir.");

			SP messageSP = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_TH176_ADDRESS_QUERY);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ADNKS_ADDRESS_INFO_LIST);
			serviceSP.putAll(messageSP);
			serviceSP.put("TCKN", tckn);
			serviceSP.put("BIRTH_DATE", birthDate);

			SP spOut = ServiceExecuter.execute(serviceSP);

			outBag = SPUtil.copySPIntoCSBag(spOut);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}