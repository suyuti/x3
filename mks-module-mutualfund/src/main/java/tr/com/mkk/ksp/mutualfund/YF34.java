package tr.com.mkk.ksp.mutualfund;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;

@Component(name = MksComponent.MutualFund)
public class YF34 {

	@MksService(serviceName = MksServiceEnum.YF_TEFASP_ACCOUNT_CONTROL)
	public SP tefaspAccountControl(SP spin) throws KSPException {

		String orderIndex = spin.getAsString("ORDER_INDEX");
		String mbrId = spin.getAsString("MBR_ID");
		String mbrAccNo = spin.getAsString("MBR_ACC_NO");
		String senderUserType = spin.getAsString("SENDER_TYPE");
		String messageType = KSPConstants.YATIRIM_FONU;
		String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);

		try {

			// OR44 Üye geçerlilik kontrolleri
			SP validateMbrSP = new SP();
			validateMbrSP.put("USER_TYPE", senderUserType);
			validateMbrSP.put("MSG_TYPE", messageType);
			validateMbrSP.put("MSG_FUNCTION", messagePurpose);
			validateMbrSP.put("SEND_OR_RECEIVE", "S");
			validateMbrSP.put("MIC_CODE", KSPConstants.MICS_XIST);
			validateMbrSP.put("MEMBER_ID", mbrId);
			MutualFundUtil.validateMember(validateMbrSP);

			// OR46 Hesap geçerlilik kontrolleri
			SP validateAccSP = new SP();
			validateAccSP.put("USER_TYPE", senderUserType);
			validateAccSP.put("MSG_TYPE", messageType);
			validateAccSP.put("MSG_FUNCTION", messagePurpose);
			validateAccSP.put("SEND_OR_RECEIVE", "S");
			validateAccSP.put("MEMBER_ID", mbrId);
			validateAccSP.put("ACC_NO", mbrAccNo);
			MutualFundUtil.validateAccount(validateAccSP);

			// Üye kimlik kontrolü
			String identityType = KSPConstants.UYRUK_YERLI;
			String isQualified = KSPConstants.EVET;
			SP accSP = new SP();
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
			accSP.put("ACC_OID", MutualFundUtil.getAccountById(mbrId, mbrAccNo).getAsString("ACC_OID"));
			accSP = ServiceExecuter.execute(accSP);

			for (int i = 0; i < accSP.getSize("LIST"); i++) {
				if (accSP.getAsString("LIST", i, "FOREIGN_FLAG").equals(KSPConstants.UYRUK_YABANCI))
					identityType = KSPConstants.UYRUK_YABANCI;
				
				if(!(accSP.getAsString("LIST", i, "QUALIFICATION_STAT").equals(KSPConstants.EVET)))
					isQualified = accSP.getAsString("LIST", i, "QUALIFICATION_STAT");
			}

			spin.put("UYRUK", identityType);
			spin.put("NITELIKLILIK", isQualified);
			MutualFundUtil.makeNotification(spin, orderIndex, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			MutualFundUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, orderIndex, new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

}