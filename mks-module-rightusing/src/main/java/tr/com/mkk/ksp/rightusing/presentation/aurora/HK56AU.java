/*
 * Created on 03.Eki.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;

/**
 * @author okayan
 *
 */
public class HK56AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * SERVICE : MKK_HK56_GET_GROSS_DIVIDEND_REQUEST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK56_GET_GROSS_DIVIDEND_REQUESTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK56_GET_GROSS_DIVIDEND_REQUESTS)
 public static CSBag getGrossDividendRequest(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		try {
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			spIn.setServiceName(MksServiceEnum.SERVICE_HK56_GET_GROSS_DIVIDEND_REQUEST);
			SP spService = ServiceExecuter.execute(spIn);
			outBag = SPUtil.copySPIntoCSBag(spService);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * SERVICE : MKK_HK56_NEW_GROSS_DIVIDEND_REQUEST input : OLD_REG_NO, NEW_REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK56_NEW_GROSS_DIVIDEND_REQUEST)
 public static CSBag saveGrossDividendRequest(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK56_NEW_GROSS_DIVIDEND_REQUEST);

			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MBR_ID", inBag.get("MBR_ID").toString());
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));
			RightUsingUtil.askForPrivilage(privilage);

			SPUtil.copyCSBagIntoSP(inBag, spIn);

			
			spIn.setServiceName(MksServiceEnum.SERVICE_HK56_NEW_GROSS_DIVIDEND_REQUEST);
			ServiceExecuter.execute(spIn);

			createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * SERVICE : MKK_HK56_CANCEL_GROSS_DIVIDEND_REQUEST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK56_CANCEL_GROSS_DIVIDEND_REQUEST)
 public static CSBag cancelGrossDividendRequest(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String purpose = "";
			String opStat = "";
			if (inBag.get("CONFIRM_REQ").toBoolean()) {
				purpose = RightUsingConstants.PURPOSE_HK56_CONFIRM_GROSS_DIVIDEND_REQUEST;
				opStat = KSPConstants.BRUT_TEMETTU_ONAY;
			}
			else {
				purpose = RightUsingConstants.PURPOSE_HK56_CANCEL_GROSS_DIVIDEND_REQUEST;
				opStat = KSPConstants.BRUT_TEMETTU_IPTAL;
			}

			SP spIn = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			boolean isChecked = false;
			int size = inBag.getSize("TABLE");
			spIn.setServiceName(MksServiceEnum.SERVICE_HK56_UPDATE_GROSS_DIVIDEND_REQUEST_STAT);
			for (int i = 0; i < size; i++) {
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					isChecked = true;
					spIn.put("MBR_ID", inBag.get("TABLE", i, "MBR_ID").toString());
					spIn.put("ACC_NO", inBag.get("TABLE", i, "ACC_NO").toString());
					spIn.put("REF_NO", inBag.get("TABLE", i, "REF_NO").toString());
					spIn.put("OP_STAT", opStat);

					SP privilage = new SP();
					privilage.put("USER_CODE", spIn.getAsString("SENDER"));
					privilage.put("MBR_ID", spIn.getAsString("MBR_ID"));
					privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
					privilage.put("MSG_PURPOSE", purpose);
					RightUsingUtil.askForPrivilage(privilage);

					ServiceExecuter.execute(spIn);
				}
			}

			if (isChecked) {
				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}