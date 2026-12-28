package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;

public class HK60AU extends AuroraScreenUI implements ErrorConstants, KSPConstants {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK60_CONFIRM)
 public static CSBag confirmDivDistinctionRequest(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			StringBuilder errMsg = new StringBuilder();
			SP spin = new SP();

			/**
			 * Mesaj alınma işlemleri yapılır.
			 */
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_CONFIRM);

			spin.putAll(spOut);
			boolean islemVarmi = false;

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "SELECT").toInteger() == 1) {
					if (inBag.get("TABLE", i, "ACCOUNT") == null || inBag.get("TABLE", i, "ACCOUNT").toString().equals("")) {
						ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
					}

					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.HK60_DIV_DISTINCTION_REQUEST_CONFIRM);
					spin.put("DIV_DIST_REQ_OBJID", inBag.get("TABLE", i, "DIV_DIST_REQ_OBJID").toString());
					spin.put("ORDER_INDEX", i + 1);
					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append(e.getMessage() + "\n");
					}
				}
			}
			if (!islemVarmi) {
				ExceptionHandler.throwCSException("En az bir mesaj kaydı işaretleyiniz.");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}
			if (islemVarmi) {
				createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK60_REFUSE)
 public static CSBag refuseDivDistinctionRequest(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			StringBuilder errMsg = new StringBuilder();
			SP spin = new SP();

			/**
			 * Mesaj alınma işlemleri yapılır.
			 */
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_REFUSE);

			spin.putAll(spOut);

			boolean islemVarmi = false;

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "SELECT").toInteger() == 1) {
					if (inBag.get("TABLE", i, "ACCOUNT") == null || inBag.get("TABLE", i, "ACCOUNT").toString().equals("")) {
						ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
					}

					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.HK60_DIV_DISTINCTION_REQUEST_REFUSE);
					spin.put("DIV_DIST_REQ_OBJID", inBag.get("TABLE", i, "DIV_DIST_REQ_OBJID").toString());
					spin.put("ORDER_INDEX", i + 1);
					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append(e.getMessage() + "\n");
					}
				}
			}
			if (!islemVarmi) {
				ExceptionHandler.throwCSException("En az bir mesaj kaydı işaretleyiniz.");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}
			if (islemVarmi) {
				createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK60_ACCEPT)
 public static CSBag acceptDivDistinctionRequest(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			StringBuilder errMsg = new StringBuilder();
			SP spin = new SP();

			/**
			 * Mesaj alınma işlemleri yapılır.
			 */
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_ACCEPT);

			spin.putAll(spOut);

			boolean islemVarmi = false;

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "SELECT").toInteger() == 1) {
					if (inBag.get("TABLE", i, "ACCOUNT") == null || inBag.get("TABLE", i, "ACCOUNT").toString().equals("")) {
						ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
					}
					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.HK60_DIV_DISTINCTION_REQUEST_ACCEPT);
					spin.put("DIV_DIST_REQ_OBJID", inBag.get("TABLE", i, "DIV_DIST_REQ_OBJID").toString());
					spin.put("ORDER_INDEX", i + 1);
					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append((i + 1) + ". emrin sonucu " + e.getMessage() + "\n");
					}
				}
			}
			if (!islemVarmi) {
				ExceptionHandler.throwCSException("En az bir mesaj kaydı işaretleyiniz.");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}
			if (islemVarmi) {
				createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}