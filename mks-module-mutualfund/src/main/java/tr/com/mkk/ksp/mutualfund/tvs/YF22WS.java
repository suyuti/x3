package tr.com.mkk.ksp.mutualfund.tvs;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument;
import tr.com.mkk.ksp.mutualfund.presentation.aurora.YF22AU;

/**
 * @author merden
 * @ex-author buner
 */
@Component(name = MksComponent.MutualFund)
public class YF22WS {

	/**
	 * İhraçcının kendi satılabilir yatırım fonlarının pay artırımı için gerekli
	 * olan metot.
	 * 
	 * @param spIn Mesaj yolu ile XML formatında gelen Yatırım Fonu Satılabilir
	 *            Pay Artırım/Azaltım bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *            paket.
	 * @return new SP() Boş {@link tr.com.mkk.ksp.common.base.SP SP}
	 *         tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.YF22#processOrder_SHARE_INCREASE(SP)
	 *      Pay artırım işlemi için gerekli kontrollerin yapıldığı ve artırım
	 *      işleminin yapıldığı metot(servis ismi : YF_INCREASE_SHARE)
	 * @see tr.com.mkk.ksp.mutualfund.YF22#processOrder_SHARE_DECREASE(SP)
	 *      Pay azaltım işlemi için gerekli kontrollerin yapıldığı ve azaltım
	 *      işleminin yapıldığı metot(servis ismi : YF_DECREASE_SHARE)
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_YF22WS_PROCESS_MESSAGE)
	public SP processMesssage(SP spIn) throws KSPException {
		String msgXml = spIn.getAsString("XML");
		tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund mess = ((MutualFundDocument) Tools.unmarshal(msgXml))
				.getMutualFund();
		String purpose = spIn.getAsString(MutualFundConstants.LBL_PURPOSE);

		tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody securityDefaultBody = mess
				.getMutualFundBody();
		tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share memberSecurityDefault = securityDefaultBody
				.getShare();
		SP spinOrder = new SP();
		spinOrder.putAll(spIn);
		spinOrder.put(MutualFundConstants.LBL_ADET, memberSecurityDefault.getAmount().toString());
		spinOrder.put(MutualFundConstants.LBL_TARIH, memberSecurityDefault.getDate().toString());
		spinOrder.put(MutualFundConstants.LBL_ISIN, memberSecurityDefault.getISIN().toString());
		spinOrder.put(MutualFundConstants.LBL_MIC, memberSecurityDefault.getMIC().toString());
		spinOrder.put(MutualFundConstants.LBL_EKTANIM, memberSecurityDefault.getSecAddDef().toString());

		CSBag csLoadBalance = SPUtil.copySPIntoCSBag(spinOrder);
		try {
			csLoadBalance.put("FROM_XML", "true");
			csLoadBalance = YF22AU.loadBalance(csLoadBalance);
			spinOrder.put("SAT_PAY", csLoadBalance.get("SATILABILIR_PAY_ADET").toString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			;
		}

		if (purpose.equals(MutualFundConstants.PURPOSE_SHARE_DECREASE)) {
			spinOrder.setServiceName(MksServiceEnum.YF_DECREASE_SHARE);
		}
		else if (purpose.equals(MutualFundConstants.PURPOSE_SHARE_INCREASE)) {
			spinOrder.setServiceName(MksServiceEnum.YF_INCREASE_SHARE);
		}
		ServiceExecuter.execute(spinOrder);

		return new SP();
	}
}