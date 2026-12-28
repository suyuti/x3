package tr.com.mkk.ksp.mutualfund.tvs;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument;

/**
 * YF32 Fon Alış Satış ve İptal işlemleri
 * 
 * @author merden
 */
@Component(name = MksComponent.MutualFund)
public class YF32WS {

	@MksService(serviceName = MksServiceEnum.SERVICE_YF32WS_PROCESS_MESSAGE)
	public SP processMesssage(SP spIn) throws KSPException {

		SP mFundMakeTradeSP = new SP();

		try {

			mFundMakeTradeSP.putAll(spIn);
			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund msgMFund = ((MutualFundDocument) Tools.unmarshal(msgXml))
					.getMutualFund();
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody msgMFundBody = msgMFund
					.getMutualFundBody();
			spIn.remove("XML");

			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade mFundMakeTrade = msgMFundBody
					.getMFMakeTrade();
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder mFundMakeTradeorder[] = msgMFundBody
					.getMFMakeTrade().getMFMakeTradeOrderArray();

			String valueDate = mFundMakeTrade.getValueDate().toString();
			String mic = mFundMakeTrade.getMIC().toString();
			String isin = mFundMakeTrade.getISIN().toString();
			String addDefCode = mFundMakeTrade.getSecAddDef().toString();
			String mfType = mFundMakeTrade.getMFType();
			String cashTransfer = MutualFundConstants.N_FLAG;

			mFundMakeTradeSP.put("MIC", mic);
			mFundMakeTradeSP.put("ISIN", isin);
			mFundMakeTradeSP.put("VALUE_DATE", valueDate);
			mFundMakeTradeSP.put("MF_TYPE", mfType);
			mFundMakeTradeSP.put("ADD_DEF_CODE", addDefCode);

			int mFundMakeTradeorderSize = msgMFundBody.getMFMakeTrade().getMFMakeTradeOrderArray().length;

			// -------------------------------------
			// Mesajdaki emir numarası güncellenir.
			// -------------------------------------

			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			MutualFundUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgIdOid, String.valueOf(mFundMakeTradeorderSize));

			for (int i = 0; i < mFundMakeTradeorderSize; i++) {

				try {
					mFundMakeTradeSP.put("ORDER_INDEX", mFundMakeTradeorder[i].getOrderSeqNo().toString());
					mFundMakeTradeSP.put("ADD_DEF_CODE", addDefCode);
					mFundMakeTradeSP.put("CASH_TRANSFER", cashTransfer);
					mFundMakeTradeSP.put("SEND_INST_CODE", mFundMakeTradeorder[i].getSendInstCode().toString());
					mFundMakeTradeSP.put("SEND_INVS_ACC_NO", mFundMakeTradeorder[i].getSendInvsAccNo().toString());
					mFundMakeTradeSP.put("SEND_INVS_SUB_ACC_NO", mFundMakeTradeorder[i].getSendInvsSubAccNo().toString());
					mFundMakeTradeSP.put("RCV_INST_CODE", mFundMakeTradeorder[i].getRcvInstCode().toString());
					mFundMakeTradeSP.put("RCV_INVS_ACC_NO", mFundMakeTradeorder[i].getRcvInvsAccNo().toString());
					mFundMakeTradeSP.put("RCV_INVS_SUB_ACC_NO", mFundMakeTradeorder[i].getRcvInvsSubAccNo().toString());
					mFundMakeTradeSP.put("AMOUNT", mFundMakeTradeorder[i].getAmount().toString());
					mFundMakeTradeSP.put("PORTFOY_MEMBER_CODE", mFundMakeTradeorder[i].getIntInstCode());
					mFundMakeTradeSP.put("PORTFOY_ACCOUNT_NO", mFundMakeTradeorder[i].getIntInvsAccNo());
					mFundMakeTradeSP.put("PORTFOY_SUB_ACCOUNT_NO", mFundMakeTradeorder[i].getSendInvsSubAccNo());
					mFundMakeTradeSP.put("SEQUENCE_NO", i + 1);
					mFundMakeTradeSP.setServiceName(MksServiceEnum.YF_TEFASP_MAKE_TRADE);
					ServiceExecuter.executeInNewTx(mFundMakeTradeSP);
				}
				catch (Exception e) {
					KSPException kspExc = new KSPException(e);
					MutualFundUtil.call_NOTIFICATION_MAKE_NOTIFICATION(mFundMakeTradeSP, mFundMakeTradeSP.getAsString("ORDER_INDEX"), kspExc.getCode(), kspExc.getMessage());
					continue;
				}

			}


		}
		catch (Exception e) {
			MutualFundUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spIn, "1", new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

}