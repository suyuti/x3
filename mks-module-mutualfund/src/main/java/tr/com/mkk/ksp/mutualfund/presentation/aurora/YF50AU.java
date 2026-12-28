package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUY_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IH_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MFBSFILE_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELL_TOTAL_AMOUNT;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.mutualfund.YF50;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;


public class YF50AU extends AuroraScreenUI implements ErrorConstants {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF50_LIST_MFOUND_BS_FILE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YF50_LIST_MFOUND_BS_FILE)
	public static CSBag listMfoundBsFile(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			SP spIn = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			SP outSp = YF50.listMfoundBsFile(spIn);

			for (int i = 0; i < outSp.getSize(PARAM_KEY_LIST); i++) {
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID,    outSp.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ENT_MSG_ID,       outSp.get(PARAM_KEY_LIST, i, PARAM_KEY_ENT_MSG_ID).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_FILE_NAME,        outSp.get(PARAM_KEY_LIST, i, PARAM_KEY_FILE_NAME).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN,             outSp.get(PARAM_KEY_LIST, i, PARAM_KEY_ISIN).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE,     outSp.get(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_AK_MBR_ID,        outSp.get(PARAM_KEY_LIST, i, PARAM_KEY_AK_MBR_ID).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_IH_MBR_ID, 		  outSp.get(PARAM_KEY_LIST, i, PARAM_KEY_IH_MBR_ID).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_BUY_TOTAL_AMOUNT, outSp.get(PARAM_KEY_LIST, i, PARAM_KEY_BUY_TOTAL_AMOUNT).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SELL_TOTAL_AMOUNT,outSp.get(PARAM_KEY_LIST, i, PARAM_KEY_SELL_TOTAL_AMOUNT).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PACKAGE_SIZE,     outSp.get(PARAM_KEY_LIST, i, PARAM_KEY_PACKAGE_SIZE).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_OP_STAT,  		  outSp.get(PARAM_KEY_LIST, i, PARAM_KEY_OP_STAT).toString());
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF50_PROCESS_MFOUND_BS_FILE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YF50_PROCESS_MFOUND_BS_FILE)
	public static CSBag processMfoundBsFile(CSBag inBag) throws CSException, KSPException {

		CSBag outBag = new CSBag();
		SP spOut = new SP();
		
		String screenMessage		    = "";
		String msgFunction   			= "";
		String outomaticAppMsgFunction  = "";
		boolean recordSelected 			= false;
		int orderIndex 					= 0;

		try {
			SP spIn = new SP();
			String processType = inBag.get("PROCESS_TYPE").toString();
			String opStat = inBag.get(PARAM_KEY_OP_STAT).toString();

			SPUtil.copyCSBagIntoSP(inBag, spIn);

			if (processType.equals("APPROVE")) {

				if (opStat.equals(KSPConstants.OP_STAT_GIRIS)) // Sadece AK yapar.
					msgFunction = MutualFundConstants.PURPOSE_YF50_APPROVE;
				else if (opStat.equals(KSPConstants.OP_STAT_ONAY)) {
					msgFunction = MutualFundConstants.PURPOSE_YF50_FIRST_ACCEPT;
					outomaticAppMsgFunction = MutualFundConstants.PURPOSE_YF50_ACCEPT;
				}
				else if (opStat.equals(KSPConstants.OP_STAT_ILK_KABUL))
					msgFunction = MutualFundConstants.PURPOSE_YF50_ACCEPT;
				else if (opStat.equals(KSPConstants.OP_STAT_ILK_RED))
					msgFunction = MutualFundConstants.PURPOSE_YF50_REFUSE;
				
				askForPrivilage(inBag, KSPConstants.YATIRIM_FONU, msgFunction, true);
				SP authBag = askForPrivilage(inBag, KSPConstants.YATIRIM_FONU, outomaticAppMsgFunction, false);
				
				for (int i = 0; i < spIn.getSize(PARAM_KEY_LIST); i++) {
					if (spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_SELECTED).equals("1")) {
						spIn.put(PARAM_KEY_MFBSFILE_OBJID, spIn.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID));
						spIn.put(PARAM_KEY_ORDER_INDEX,    orderIndex++);
						spIn.put(PARAM_KEY_MSG_FUNCTION,   msgFunction);
						spIn.setServiceName(MksServiceEnum.YF50_APPROVE_MUTUALFUND_BS_FILE);
						
						spOut = ServiceExecuter.execute(spIn);		
						
						if (!authBag.isEmpty()) {
							spIn.put(PARAM_KEY_MSG_FUNCTION, outomaticAppMsgFunction);
							spOut = ServiceExecuter.execute(spIn);
						}

						recordSelected = true;
					}
				}
			}
			else if (processType.equals("CANCEL")) {
				msgFunction = MutualFundConstants.PURPOSE_YF50_CANCEL;
				askForPrivilage(inBag, KSPConstants.YATIRIM_FONU, msgFunction, true);
				spIn.put(PARAM_KEY_MSG_FUNCTION, msgFunction);

				for (int i = 0; i < spIn.getSize(PARAM_KEY_LIST); i++) {
					if (spIn.getAsString(PARAM_KEY_LIST,   i, PARAM_KEY_SELECTED).equals("1")) {
						spIn.put(PARAM_KEY_MFBSFILE_OBJID, spIn.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID));
						spIn.put(PARAM_KEY_ORDER_INDEX,    orderIndex++);
						spIn.setServiceName(MksServiceEnum.YF50_CANCEL_MUTUALFUND_BS_FILE);
						spOut          = ServiceExecuter.execute(spIn);
						recordSelected = true;
					}
				}
			}
			else if (processType.equals("RED")) {
				
				if (opStat.equals(KSPConstants.OP_STAT_ONAY)) {
					msgFunction				= MutualFundConstants.PURPOSE_YF50_FIRST_REFUSE;
					outomaticAppMsgFunction = MutualFundConstants.PURPOSE_YF50_REFUSE;
				}

				askForPrivilage(inBag, KSPConstants.YATIRIM_FONU, msgFunction, true);
				SP authBag = askForPrivilage(inBag, KSPConstants.YATIRIM_FONU, outomaticAppMsgFunction, false);
				
				for (int i = 0; i < spIn.getSize(PARAM_KEY_LIST); i++) {
					if (spIn.getAsString(PARAM_KEY_LIST,   i, PARAM_KEY_SELECTED).equals("1")) {
						spIn.put(PARAM_KEY_MFBSFILE_OBJID, spIn.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID));
						spIn.put(PARAM_KEY_ORDER_INDEX,    orderIndex++);
						spIn.put(PARAM_KEY_MSG_FUNCTION,   msgFunction);
						spIn.setServiceName(MksServiceEnum.YF50_REFUSE_MUTUALFUND_BS_FILE);
						spOut = ServiceExecuter.execute(spIn);
						
						if (!authBag.isEmpty()) {
							spIn.put(PARAM_KEY_MSG_FUNCTION, outomaticAppMsgFunction);
							spIn.setServiceName(MksServiceEnum.YF50_APPROVE_MUTUALFUND_BS_FILE);
							spOut = ServiceExecuter.execute(spIn);
						}

						recordSelected = true;
					}
				}
			}

			if (!recordSelected)
				ExceptionHandler.throwCSException("Lütfen Kayıt Seçiniz.");

			screenMessage = "İşleminiz " + spOut.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir. \n";

		}
		catch (Exception e) {
			handleException(e);
		}

		if (!screenMessage.equals(""))
			createScreenMessage(outBag, screenMessage);

		return outBag;
	}

}
