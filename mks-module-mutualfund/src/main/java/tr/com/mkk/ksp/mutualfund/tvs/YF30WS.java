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
 * YF30 Fon Bloke Iptal (CANCEL_BLOCKAGE Aracı Kurum için blokeden çıkış / ISSUER_CANCEL_BLOCKAGE Kurucu için blokeden çıkış)
 * 
 * @author merden
 * @ex-author mdemir
 */
@Component(name = MksComponent.MutualFund)
public class YF30WS {

	@MksService(serviceName = MksServiceEnum.SERVICE_YF30WS_PROCESS_MESSAGE)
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
			int mFundBlockageSize = msgMFundBody.getMFBlockageArray().length;
			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			MutualFundUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgIdOid, String.valueOf(mFundBlockageSize));

			// -------------------------------------
			// Yetki kontrolü işlemleri yapılır.
			// -------------------------------------
			String senderUserCode = spIn.getAsString(MutualFundConstants.LBL_SENDER);
			String senderMember = spIn.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String msgType = KSPConstants.YATIRIM_FONU;
			String msgPurpose = spIn.getAsString(MutualFundConstants.LBL_PURPOSE);
			MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(senderUserCode, senderMember, msgType, msgPurpose);

			for (int i = 0; i < mFundBlockageSize; i++) {

				tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage mFundBlockage = msgMFundBody
						.getMFBlockageArray(i);
				String orderSeqNo = mFundBlockage.getOrderSeqNo().toString();
				String valueDate = mFundBlockage.getValueDate().toString();
				String mbrId = mFundBlockage.getInstCode().toString();
				String mbrAccNo = mFundBlockage.getInvsAccNo().toString();
				String subAccCode = mFundBlockage.getInvsSubAccNo().toString();
				String mic = mFundBlockage.getMIC().toString();
				String isin = mFundBlockage.getISIN().toString();
				String addDefCode = mFundBlockage.getSecAddDef().toString();
				String amount = mFundBlockage.getAmount().toString();

				SP mFundBlokageSP = new SP();
				mFundBlokageSP.setServiceName(MksServiceEnum.YF_TEFASP_CANCEL_BLOCKAGE);
				mFundBlokageSP.put("ORDER_NO", i + 1);
				mFundBlokageSP.put("ORDER_INDEX", orderSeqNo);
				mFundBlokageSP.put("VALUE_DATE", valueDate);
				mFundBlokageSP.put("MBR_ID", mbrId);
				mFundBlokageSP.put("MBR_ACC_NO", mbrAccNo);
				mFundBlokageSP.put("SUB_ACC_CODE", subAccCode);
				mFundBlokageSP.put("MIC", mic);
				mFundBlokageSP.put("ISIN", isin);
				mFundBlokageSP.put("ADD_DEF_CODE", addDefCode);
				mFundBlokageSP.put("AMOUNT", amount);
				mFundBlokageSP.putAll(spIn);
				ServiceExecuter.execute(mFundBlokageSP);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}