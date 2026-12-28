package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VOTING_RIGHT_VALUE;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

public class TM110AU extends AuroraScreenUI {

	/**
	 * @servicename MKK_TM110_GET_SECNOMVALUE_ENTERY_LIST
	 * @return @throws
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM110_GET_SECNOMVALUE_ENTERY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM110_GET_SECNOMVALUE_ENTERY_LIST)
 public static CSBag getSecNomValueEnteryList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {

			SP spin = new SP();
			spin.put(PARAM_KEY_PROCESS_TYPE, inBag.get(PARAM_KEY_PROCESS_TYPE).toString());
			spin.put(PARAM_KEY_OBJID, inBag.existsBagKey(PARAM_KEY_OBJID) ? inBag.get(PARAM_KEY_OBJID).toString() : "");
			spin.put(PARAM_KEY_OP_STAT, inBag.get(PARAM_KEY_OP_STAT).toString());
			spin.put(PARAM_KEY_MEMBER_ID, inBag.get(PARAM_KEY_MEMBER_ID).toString());
			spin.setServiceName(MksServiceEnum.TM110_GET_SECNOMVALUE_ENTERY_LIST);

			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.executeInNewTx(spin));

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * isin detayı onaylar. Service: MKK_TM110_SECNOMVALUE_OPERATION_APPROVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM110_SECNOMVALUE_OPERATION_APPROVE)
 public static CSBag secNomValueOperationApprove(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();		
		String propose = "";
		try {
			boolean recordSelected = false;
			StringBuilder errMsg = new StringBuilder();

			if (inBag.get(PARAM_KEY_PROCESS_TYPE).toString().equals(SecuritiesConstants.PROCESS_TYPE_APPROVE)) {
				if (inBag.get(PARAM_KEY_OP_STAT).toString().equals(SecuritiesConstants.STAT_GIRIS)) {
					propose = SecuritiesConstants.PROPOSE_VOTING_RIGHT_ENTRY_APPROVE;
				}
				else {
					propose = SecuritiesConstants.PROPOSE_VOTING_RIGHT_UPDATE_APPROVE;
				}
			}
			else {
				if (inBag.get(PARAM_KEY_OP_STAT).toString().equals(SecuritiesConstants.STAT_GIRIS)) {
					propose = SecuritiesConstants.PROPOSE_VOTING_RIGHT_ENTRY_CANCEL;
				}
				else {
					propose = SecuritiesConstants.PROPOSE_VOTING_RIGHT_UPDATE_CANCEL;
				}
			}

			SP spAccess = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, propose);

			SP spin = new SP();

			spin.putAll(spAccess);

			int sizeApplist = inBag.getSize(PARAM_KEY_TABLE);

			for (int i = 0; i < sizeApplist; ++i) {

				if (inBag.get(PARAM_KEY_TABLE, i, "CHECK").toBoolean()) {
					recordSelected = true;
					spin.setServiceName(MksServiceEnum.TM110_SECNOMVALUE_OPERATION_APPROVE);
					spin.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID).toString());
					spin.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString());
					spin.put(PARAM_KEY_VOTING_RIGHT_VALUE, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_VOTING_RIGHT_VALUE).toString());
					spin.put(PARAM_KEY_OP_STAT, inBag.get(PARAM_KEY_OP_STAT).toString());
					spin.put(PARAM_KEY_PROCESS_TYPE, inBag.get(PARAM_KEY_PROCESS_TYPE).toString());

					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append(i + 1 + ". kayıt hata aldı. Hata: " + e.getMessage() + "\n");
					}
				}
			}

			if (!recordSelected) {
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}

			createSuccessScreenMessage(outBag, spAccess.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}
