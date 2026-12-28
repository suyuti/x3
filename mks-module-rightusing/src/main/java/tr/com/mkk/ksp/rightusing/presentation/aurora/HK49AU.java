package tr.com.mkk.ksp.rightusing.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPEN_CLOSE_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;

public class HK49AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK49_GET_DIVIDEND_APPROVE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK49_GET_DIVIDEND_APPROVE_LIST)
	public static CSBag getDividendApproveList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		try {
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			spIn.setServiceName(MksServiceEnum.SERVICE_HK_HK49_GET_DIVIDEND_APPROVE_LIST);
			SP spService = ServiceExecuter.execute(spIn);
			outBag = SPUtil.copySPIntoCSBag(spService);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK49_CONFIRM_DIVIDEND_APPROVE)
	public static CSBag confirmDividendApprove(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		boolean processed = false;
		try {
			boolean sentSelectedValue = false;
			
			for (int i = 0; i < inBag.getSize(KSPParameterConstants.PARAM_KEY_TABLE); i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean()) {
					if (StringUtils.isEmpty(inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_REF_NO).toString()))
						ExceptionHandler.throwCSException("Lütfen geçerli bir kaydı işaretleyiniz!");
					sentSelectedValue = true;
					break;
				}
			}

			if (!sentSelectedValue)
				ExceptionHandler.throwCSException("Lütfen tablodan en az bir kaydı işaretleyiniz!");

			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_CONFIRM_DIVIDENT_PAYMENT);
			
			String messageId = spOut.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID);
			
			spOut.put(PARAM_KEY_VALOR_DATE, inBag.get(PARAM_KEY_VALOR_DATE).toString());
			
			int tableIndex = 0;

			for (int i = 0; i < inBag.getSize(KSPParameterConstants.PARAM_KEY_TABLE); i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean() && StringUtils.isNotBlank(inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_REF_NO).toString())) {

				    spOut.put(PARAM_KEY_ORDER_INDEX,     tableIndex++);
				    spOut.put(PARAM_KEY_REF_NO,          inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_REF_NO).toString());
				    spOut.put(PARAM_KEY_ISIN,            inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString());
				    spOut.put(PARAM_KEY_TOTAL_AMOUNT,    inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_TOTAL_AMOUNT).toString());
				    spOut.put(PARAM_KEY_OPEN_CLOSE_FLAG, inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_OPEN_CLOSE_FLAG).toString());
				    spOut.setServiceName(MksServiceEnum.SERVICE_HK_HK49_DIVIDEND_APPROVE_CONFIRM);
				    
				    ServiceExecuter.execute(spOut);
				    
				    processed = true;
				}
			}
			
			if (processed)
				createSuccessScreenMessage(outBag, messageId);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK49_CANCEL_DIVIDEND_APPROVE)
	public static CSBag cancelDividendApprove(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		boolean sentSelectedValue = false;
		
		for (int i = 0; i < inBag.getSize(KSPParameterConstants.PARAM_KEY_TABLE); i++) {
			if (inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean()) {
				sentSelectedValue = true;
				break;
			}
		}

		if (!sentSelectedValue)
			ExceptionHandler.throwCSException("Lütfen tablodan en az bir kaydı işaretleyiniz!");

		boolean processed = false;
		
		try {
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_CANCEL_DIVIDENT_PAYMENT);

			String messageId = spOut.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID);

			int tableIndex = 0;

			spOut.put(PARAM_KEY_VALOR_DATE, inBag.get(PARAM_KEY_VALOR_DATE).toString());
			
			for (int i = 0; i < inBag.getSize(KSPParameterConstants.PARAM_KEY_TABLE); i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean()) {
					spOut.put(PARAM_KEY_ORDER_INDEX,     tableIndex++);
					spOut.put(PARAM_KEY_REF_NO,          inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_REF_NO).toString());
					spOut.put(PARAM_KEY_ISIN,            inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString());
					spOut.put(PARAM_KEY_OPEN_CLOSE_FLAG, inBag.get(KSPParameterConstants.PARAM_KEY_TABLE, i, PARAM_KEY_OPEN_CLOSE_FLAG).toString());
					spOut.setServiceName(MksServiceEnum.SERVICE_HK_HK49_DIVIDEND_APPROVE_CANCEL);
					
					ServiceExecuter.execute(spOut);
					
					processed = true;
				}
			}
			
			if (processed)
				createSuccessScreenMessage(outBag, messageId);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}