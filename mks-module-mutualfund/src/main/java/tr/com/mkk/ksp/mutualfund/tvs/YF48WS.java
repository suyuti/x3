package tr.com.mkk.ksp.mutualfund.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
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
 * @author aaytar
 */
@Component(name = MksComponent.MutualFund)
public class YF48WS {

	/**
	 * İhraçcının kendi satılabilir yatırım fonlarının pay artırımı için gerekli olan metot.
	 * 
	 * @param spIn Mesaj yolu ile XML formatında gelen Yatırım Fonu Satılabilir Pay Artırım/Azaltım bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return new SP() Boş {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.YF22#processOrder_SHARE_INCREASE(SP) Pay artırım işlemi için gerekli kontrollerin yapıldığı ve artırım işleminin yapıldığı metot(servis ismi :
	 *      YF_INCREASE_SHARE)
	 * @see tr.com.mkk.ksp.mutualfund.YF22#processOrder_SHARE_DECREASE(SP) Pay azaltım işlemi için gerekli kontrollerin yapıldığı ve azaltım işleminin yapıldığı metot(servis ismi :
	 *      YF_DECREASE_SHARE)
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_YF48WS_PROCESS_MESSAGE)
	public SP processMesssage(SP spIn) throws KSPException {
		SP notifSP = new SP();
		try {
			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund msgMFund = ((MutualFundDocument) Tools.unmarshal(msgXml))
					.getMutualFund();
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody msgMFundBody = msgMFund
					.getMutualFundBody();
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48 msgMFundBodyYF48 = msgMFundBody.getYF48();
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

			int orderIndex = 1;
			spIn.put("ORDER_INDEX", orderIndex);
			spIn.put("ISIN", msgMFundBodyYF48.getISIN());
			spIn.put("OP_DATE", msgMFundBodyYF48.getOpDate());
			spIn.put("MF_TYPE", msgMFundBodyYF48.getMFType());
			spIn.put("SEC_ADD_DEF", msgMFundBodyYF48.getSecAddDef());
			spIn.put("SEND_INST_CODE", msgMFundBodyYF48.getSendInstCode());
			spIn.put("SEND_INVS_ACC_NO", msgMFundBodyYF48.getSendInvsAccNo());
			spIn.put("RCV_INST_CODE", msgMFundBodyYF48.getRcvInstCode());
			spIn.put("AMOUNT", msgMFundBodyYF48.getAmount());
			spIn.put("ORDER_SEQ_NO", msgMFundBodyYF48.getOrderSeqNo());
			spIn.setServiceName(MksServiceEnum.YF_YF48_SAVE_MFUND_BS_FILE);
			ServiceExecuter.execute(spIn);

			MutualFundUtil.makeNotification(spIn, "0", ErrorConstants._0000_errorCode,
					KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (KSPException e) {
			notifSP.putAll(spIn);
			notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			notifSP.put(MutualFundConstants.LBL_ERROR_CODE, e.getCode());
			notifSP.put(MutualFundConstants.LBL_ERROR_DETAILS, e.getMessage());
			ServiceExecuter.executeInNewTx(notifSP);
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}