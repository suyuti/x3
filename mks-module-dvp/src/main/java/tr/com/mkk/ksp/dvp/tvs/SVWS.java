/*
 * Created on 14.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 *
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.DVP)
public class SVWS {

	@MksService(serviceName = MksServiceEnum.SV_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		String purpose = spIn.getAsString("PURPOSE");
		spIn.put("ORDER_INDEX", 0);

		try {
			if (purpose.equals(DVPConstants.PURPOSE_SV20_INSERT) || purpose.equals(DVPConstants.PURPOSE_SV20_INSERT_BB)) {
				SV20WS.processMessage(spIn);
			}
			else if (purpose.equals(KSPConstants.PURPOSE_TAKASBANK_REALIZE) || purpose.equals(KSPConstants.PURPOSE_TAKASBANK_REALIZE_BB)) {
				SV22WS.processMessage(spIn);
			}
			else if (purpose.equals(DVPConstants.PURPOSE_DVP_CRED_ALLOC)) {
				SV30WS.processMessage(spIn);
			}
			else if (purpose.equals(DVPConstants.PURPOSE_CANCEL_CONTRACT_NEW) || purpose.equals(DVPConstants.PURPOSE_CANCEL_CONTRACT_NEW_BB)) {
				SV36WS.processMessageEntry(spIn);
			}
			else if (purpose.equals(DVPConstants.PURPOSE_CANCEL_CONTRACT_REFUSE)) {
				SV36WS.processMessageRefuseApprove(spIn);
			}
			else if (purpose.equals(DVPConstants.PURPOSE_CANCEL_CONTRACT_APPROVE)) {
				SV36WS.processMessageRefuseApprove(spIn);
			}
			else {
				throw new KSPException(ErrorConstants.MF10_errorCode, "Çalıştırmak istediğiniz mesajın işlevi web service olarak tanımlanmamıştır");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}
}