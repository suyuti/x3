package tr.com.mkk.ksp.mutualfund.tvs;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument;

/**
 * YF34WS TEFAS Account Control Service
 * 
 * @author merden
 */
@Component(name = MksComponent.MutualFund)
public class YF34WS {

	@MksService(serviceName = MksServiceEnum.SERVICE_YF34WS_PROCESS_MESSAGE)
	public SP processMesssage(SP spIn) throws KSPException {

		try {
			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund msgMFund = ((MutualFundDocument) Tools.unmarshal(msgXml))
					.getMutualFund();
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody msgMFundBody = msgMFund
					.getMutualFundBody();
			spIn.remove("XML");

			// -------------------------------------
			// Mesajdaki emir numarası güncellenir.
			// -------------------------------------
			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			MutualFundUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgIdOid, "1");

			// -------------------------------------
			// Yetki kontrolü işlemleri yapılır.
			// -------------------------------------
			String senderUserCode = spIn.getAsString(MutualFundConstants.LBL_SENDER);
			String senderMember = spIn.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String msgType = KSPConstants.YATIRIM_FONU;
			String msgPurpose = spIn.getAsString(MutualFundConstants.LBL_PURPOSE);
			MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(senderUserCode, senderMember, msgType, msgPurpose);

			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl mFundAccControl = msgMFundBody
					.getMFAccountControl();
			String orderNo = mFundAccControl.getOrderSeqNo().toString();
			String mbrId = mFundAccControl.getInstCode().toString();
			String mbrAccNo = mFundAccControl.getInvsAccNo().toString();

			SP mFundAccControlSP = new SP();
			mFundAccControlSP.setServiceName(MksServiceEnum.YF_TEFASP_ACCOUNT_CONTROL);
			mFundAccControlSP.put("ORDER_INDEX", 0);
			mFundAccControlSP.put("ORDER_NO", orderNo);
			mFundAccControlSP.put("MBR_ID", mbrId);
			mFundAccControlSP.put("MBR_ACC_NO", mbrAccNo);
			mFundAccControlSP.putAll(spIn);
			ServiceExecuter.execute(mFundAccControlSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}