package tr.com.mkk.ksp.mutualfund.tvs;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 * @ex-author buner,skilic
 */
@Component(name = MksComponent.MutualFund)
public class PR14WS {

	/**
	 * İhraçcının kendi kıymetleri üzerine aracı kurumlara tanımladığı, aracı
	 * kurumların ilgili kıymet üzerinden gerçekleştireceği yatırım fonu
	 * girişleri için ihbar süresi bilgisinin sisteme iletilmesi ve sisteme daha
	 * önceden kaydedilmiş olan verinin silinmesi için gerekli olan metot.
	 * 
	 * @param spIn Mesaj yolu ile XML formatında gelen Katılma Belgeleri Genel
	 *            Parametrelerin Bakımı bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *            paket.
	 * @return new SP() Boş {@link tr.com.mkk.ksp.common.base.SP SP}
	 *         tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.PR14#openMutFund(SP) İhraçcının
	 *      kendi kıymetleri üzerine aracı kurumlara tanımladığı, aracı
	 *      kurumların ilgili kıymet üzerinden gerçekleştireceği yatırım fonu
	 *      girişleri için ihbar süresi bilgisini sisteme kaydeden metot(servis
	 *      ismi : PARAMETER_OPEN_MUT_FUND)
	 * @see tr.com.mkk.ksp.mutualfund.PR14#deleteMutFund(SP) İhraçcının
	 *      kendi kıymetleri üzerine aracı kurumlara tanımladığı, aracı
	 *      kurumların ilgili kıymet üzerinden gerçekleştireceği yatırım fonu
	 *      girişleri için ihbar süresi bilgisini sistemden kaydını iptal
	 *      statüsüne getiren metot(servis ismi : PARAMETER_DELETE_MUT_FUND)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP)
	 *      İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek
	 *      olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_PR14WS_PROCESS_MESSAGE)
	public SP processMesssage(SP spIn) throws KSPException {

		String xmlMessage = spIn.getAsString(MutualFundConstants.LBL_XML);
		tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund mess = null;

		try {
			mess = ((MutualFundDocument) Tools.unmarshal(xmlMessage)).getMutualFund();
		}
		catch (Exception e) {
			throw new KSPException(ErrorConstants.X001_errorCode, e.getMessage());
		}

		String purpose = spIn.getAsString(MutualFundConstants.LBL_PURPOSE);
		if (!mess.getMutualFundBody().isSetParam()) {
			throw new KSPException(ErrorConstants.MH_F_errorCode);
		}

		tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody securityDefaultBody = mess.getMutualFundBody();
		int msn = 1;
		int notfd = 0;
		if (purpose.equals(MutualFundConstants.PURPOSE_INSERT_MUT_FUND)) {
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param memberSecurityDefault = securityDefaultBody
					.getParam();
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam memberSecDefaultSection = memberSecurityDefault
					.getNewParam();
			String isin = memberSecDefaultSection.getISIN();
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member [] member = memberSecDefaultSection.getMemberArray();
			String mic = memberSecDefaultSection.getMIC();
			String noOfDays = memberSecDefaultSection.getNoOfDaysForNotification().toString();
			try {
				notfd = Integer.parseInt(noOfDays);
			}
			catch (Exception e) {
				throw new KSPException(MutualFundConstants.ERRDESC_IHBAR_SAYISAL);
			}

			if (notfd < 0) {
				throw new KSPException(MutualFundConstants.ERRDESC_IHBAR_PZTF);
			}

			int orderSize = memberSecDefaultSection.getMemberArray().length;
			SP spinOrder = new SP();
			SP spGv = new SP();
			for (int orderIndex = 0; orderIndex < orderSize; orderIndex++) {
				try {
					spinOrder.clear();
					spinOrder.setServiceName(MksServiceEnum.PARAMETER_OPEN_MUT_FUND);
					spinOrder.putAll(spIn);
					spinOrder.put(MutualFundConstants.LBL_NOOFDAYSFORNOTIFICATION_LC, notfd + MutualFundConstants.BLANK);
					spinOrder.put(MutualFundConstants.LBL_ISIN, isin);
					spinOrder.put(MutualFundConstants.LBL_MIC, mic);
					spinOrder.put(MutualFundConstants.LBL_ORDER_INDEX, msn);
					spinOrder.put(MutualFundConstants.LBL_MEMBERS_LC, 0, MutualFundConstants.LBL_MEMBERCODE_LC,member[orderIndex].getMbrCode());
					spinOrder.put(MutualFundConstants.LBL_MEMBERS_LC, 0, MutualFundConstants.LBL_REQ_LASTTIME, member[orderIndex].getNoticeTime());
					spGv = ServiceExecuter.execute(spinOrder);
				}
				catch (KSPException e) {
					spGv.put(MutualFundConstants.LBL_ORDER_INDEX, msn);
					spGv.putAll(spIn);
					spGv.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					spGv.put(MutualFundConstants.LBL_ERROR_CODE, e.getCode());
					spGv.put(MutualFundConstants.LBL_ERROR_DETAILS, e.getMessage());
					try {
						ServiceExecuter.execute(spGv);
					}
					catch (KSPException e1) {
						MkkLogger.log(MkkLevel.WARN, null, e1);
					}
				}
				msn++;
			}
		}
		else if (purpose.equals(MutualFundConstants.PURPOSE_DELETE_MUT_FUND)) {
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam memberSecurityDefault = securityDefaultBody
					.getParam().getCancelParam();
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member [] member = memberSecurityDefault.getMemberArray();
			int orderSize = member.length;
			String isin = memberSecurityDefault.getISIN();
			String mic = memberSecurityDefault.getMIC();
			for (int orderIndex = 0; orderIndex < orderSize; orderIndex++) {
				SP spGv = new SP();
				try {
					SP spinOrder = new SP();
					spinOrder.putAll(spIn);
					spinOrder.put(MutualFundConstants.LBL_ISIN, isin);
					spinOrder.put(MutualFundConstants.LBL_MIC, mic);
					spinOrder.put(MutualFundConstants.LBL_ORDER_INDEX, msn);
					spinOrder.put(MutualFundConstants.LBL_MEMBERCODE_LC, member[orderIndex].getMbrCode());
					spinOrder.put(MutualFundConstants.LBL_REQ_LASTTIME, KSPConstants.DEFAULT_INST_END_TIME);
					spinOrder.setServiceName(MksServiceEnum.PARAMETER_DELETE_MUT_FUND);
					ServiceExecuter.execute(spinOrder);
				}
				catch (KSPException e) {
					spGv.put(MutualFundConstants.LBL_ORDER_INDEX, msn);
					spGv.putAll(spIn);
					spGv.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					spGv.put(MutualFundConstants.LBL_ERROR_CODE, e.getCode());
					spGv.put(MutualFundConstants.LBL_ERROR_DETAILS, e.getMessage());
					try {
						ServiceExecuter.execute(spGv);
					}
					catch (KSPException e1) {
						MkkLogger.log(MkkLevel.WARN, null, e1);
					}
				}
				msn++;
			}
		}
		return new SP();
	}
}