package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

public class TM108AU extends AuroraScreenUI {

	/**
	 * <b>Servis adi: </b>MKK_TM108_SECNOMVALUE_OPERATION
	 * 
	 * @return @throws Exception
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM108_SECNOMVALUE_OPERATION)
 public static CSBag secNomValueOperation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spOut = null;

		try {

			String propose = "";
			String proposeApp = "";

			if (inBag.get("OP_STAT").toString().equals(SecuritiesConstants.STAT_GIRIS)) {
				propose = SecuritiesConstants.PROPOSE_VOTING_RIGHT_ENTRY;
				proposeApp = SecuritiesConstants.PROPOSE_VOTING_RIGHT_ENTRY_APPROVE;
			}
			else {
				propose = SecuritiesConstants.PROPOSE_VOTING_RIGHT_UPDATE;
				proposeApp = SecuritiesConstants.PROPOSE_VOTING_RIGHT_UPDATE_APPROVE;
			}

			spOut = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, propose);

			spOut.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
			spOut.put("ISIN", inBag.get("ISIN").toString());
			spOut.put("MIC_KODU", inBag.get("MIC_KODU").toString());
			spOut.put("VOTING_RIGHT_VALUE", inBag.get("VOTING_RIGHT_VALUE").toString());
			spOut.put("OP_STAT", inBag.get("OP_STAT").toString());
			spOut.setServiceName(MksServiceEnum.TM108_SECNOMVALUE_OPERATION);
			SP spOutExecute = ServiceExecuter.execute(spOut);

			// onay yetkisi varsa işlem onaylanır.
			SP privilage = askForPrivilage(inBag, spOut.getAsString("TYPE"), proposeApp, spOut.getAsString("SENDER_MEMBER"), spOut.getAsString("SENDER"), false);

			if (!privilage.isEmpty()) {

				SP spAccess = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, proposeApp);

				SP spApprove = new SP();
				spApprove.putAll(spAccess);
				spApprove.setServiceName(MksServiceEnum.TM110_SECNOMVALUE_OPERATION_APPROVE);
				spApprove.put("OBJID", spOutExecute.get("OBJID").toString());
				spApprove.put("ISIN", inBag.get("ISIN").toString());
				spApprove.put("VOTING_RIGHT_VALUE", inBag.get("VOTING_RIGHT_VALUE").toString());
				spApprove.put("OP_STAT", inBag.get("OP_STAT").toString());
				spApprove.put("PROCESS_TYPE", SecuritiesConstants.PROCESS_TYPE_APPROVE);
				ServiceExecuter.execute(spApprove);
			}

			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}
