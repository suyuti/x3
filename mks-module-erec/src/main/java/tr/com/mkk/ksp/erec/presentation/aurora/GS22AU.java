package tr.com.mkk.ksp.erec.presentation.aurora;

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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.erec.internal.ErecConstants;

public class GS22AU extends AuroraScreenUI {

	/**
	 * Service Name : MKK_GS22_MAKE_NEW_CANCEL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS22_MAKE_NEW_CANCEL)
 public static CSBag makeNewCancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP messageSP = createMessage(inBag, KSPConstants.GS, ErecConstants.PURPOSE_GS22_CANCEL_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.GS22_CANCEL_APPROVED_PRIMARY_OBLIGATION_REQUEST);
			serviceSP.putAll(messageSP);

			boolean hasApprovementPrivilage = hasPrivilage(inBag, KSPConstants.GS, ErecConstants.PURPOSE_GS22_APPROVE_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST);
			boolean checkedRecordExists = false;
			String requestOid;
			for (int i = 0; i < inBag.getSize("REQ_INFO_LIST"); i++) {
				if (inBag.get("REQ_INFO_LIST", i, "CHECK").toString().equals("1")) {
					requestOid = inBag.get("REQ_INFO_LIST", i, "OBJID").toString();
					serviceSP.put("REQUEST_OID", requestOid);

					ServiceExecuter.execute(serviceSP);
					checkedRecordExists = true;

					if (hasApprovementPrivilage)
						callApprovementService(requestOid, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
				}
			}

			if (!checkedRecordExists)
				ExceptionHandler.throwCSException("İşleme devam edebilmek için lütfen kayıt seçiniz.");

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_GS22_APPROVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS22_APPROVE)
 public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String opType = inBag.get("OP_TYPE").toString();

			String purpose = "";
			MksServiceEnum approveService = null;

			if (opType.equals(ErecConstants.OP_STAT_GIRIS)) {
				purpose = ErecConstants.PURPOSE_GS22_APPROVE_PRIMARY_OBLIGATION_REQUEST;
				approveService = MksServiceEnum.GS22_APPROVE_PRIMARY_OBLIGATION_REQUEST;
			}
			else if (opType.equals(ErecConstants.OP_STAT_ONAY_IPTAL_GIRIS)) {
				purpose = ErecConstants.PURPOSE_GS22_APPROVE_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST;
				approveService = MksServiceEnum.GS22_APPROVE_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST;
			}
			else
				ExceptionHandler.throwCSException("Lütfen geçerli bir işlem giriniz.");

			SP messageSP = createMessage(inBag, KSPConstants.GS, purpose);

			SP serviceSP = new SP();
			serviceSP.setServiceName(approveService);
			serviceSP.putAll(messageSP);

			boolean checkedRecordExists = false;
			for (int i = 0; i < inBag.getSize("REQ_INFO_LIST"); i++) {
				if (inBag.get("REQ_INFO_LIST", i, "CHECK").toString().equals("1")) {
					serviceSP.put("REQUEST_OID", inBag.get("REQ_INFO_LIST", i, "OBJID").toString());

					ServiceExecuter.execute(serviceSP);
					checkedRecordExists = true;
				}
			}

			if (!checkedRecordExists)
				ExceptionHandler.throwCSException("İşleme devam edebilmek için lütfen kayıt seçiniz.");

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_GS22_CANCEL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS22_CANCEL)
 public static CSBag cancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String opType = inBag.get("OP_TYPE").toString();

			String purpose = "";
			MksServiceEnum approveService = null;

			if (opType.equals(ErecConstants.OP_STAT_GIRIS)) {
				purpose = ErecConstants.PURPOSE_GS22_CANCEL_PRIMARY_OBLIGATION_REQUEST;
				approveService = MksServiceEnum.GS22_CANCEL_PRIMARY_OBLIGATION_REQUEST;
			}
			else if (opType.equals(ErecConstants.OP_STAT_ONAY_IPTAL_GIRIS)) {
				purpose = ErecConstants.PURPOSE_GS22_CANCEL_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST;
				approveService = MksServiceEnum.GS22_CANCEL_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST;
			}
			else
				ExceptionHandler.throwCSException("Lütfen geçerli bir işlem giriniz.");

			SP messageSP = createMessage(inBag, KSPConstants.GS, purpose);

			SP serviceSP = new SP();
			serviceSP.setServiceName(approveService);
			serviceSP.putAll(messageSP);

			boolean checkedRecordExists = false;
			for (int i = 0; i < inBag.getSize("REQ_INFO_LIST"); i++) {
				if (inBag.get("REQ_INFO_LIST", i, "CHECK").toString().equals("1")) {
					serviceSP.put("REQUEST_OID", inBag.get("REQ_INFO_LIST", i, "OBJID").toString());

					ServiceExecuter.execute(serviceSP);
					checkedRecordExists = true;
				}
			}

			if (!checkedRecordExists)
				ExceptionHandler.throwCSException("İşleme devam edebilmek için lütfen kayıt seçiniz.");

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static void callApprovementService(String requestOid, String messageOid) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.GS22_APPROVE_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST);
		serviceSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, messageOid);
		serviceSP.put("REQUEST_OID", requestOid);

		ServiceExecuter.execute(serviceSP);
	}
}