/*
 * Created on 25.Şub.2004
 *
 */
package tr.com.mkk.ksp.securities.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.internal.UsufructUtil;
import tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Menkul kıymet fiyatlarının alınması ile ilgili sınıf
 * 
 * @author dcopur
 * @author Özlem Ataş
 */
public class TM48WS {

	/**
	 * Ekleme işlemi için ilgili servis çağrılır
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	public static SP processPURPOSE_NEW_PRICE(SP spin) throws Exception {

		// Get Message
		tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice mess = null;
		try {
			String msgXml = spin.getAsString("XML");
			mess = ((SecurityPriceDocument) Tools.unmarshal(msgXml)).getSecurityPrice();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			UsufructUtil.call_NOTIFICATIONInNewTx(spin, "0", ErrorConstants.X001_errorCode, "Xml Format Hatası!!!");
			throw e;
		}
		try {

			tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder secPriceType[] = mess
					.getSecurityPriceBody().getSecurityPriceOrderArray();

			// Process Each Order
			for (int orderIndex = 0; orderIndex < secPriceType.length; orderIndex++) {

				tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder price = secPriceType[orderIndex];

				spin.setServiceName(MksServiceEnum.SECURITIES_NEW_PRICE);
				spin.put("MIC", price.getMIC().toString());
				spin.put("ISIN", price.getISIN().toString());
				spin.put("CURRENCY_CODE", price.getCurrencyCode().toString());
				spin.put("STOCK_PROCE_DATE", mess.getSecurityPriceBody().getStockPriceDate().toString());

				if (price.getWeightedPrice() != null)
					spin.put("WEIGHTED_PRICE", price.getWeightedPrice().toString());
				if (price.getFirstSessionPrice() != null)
					spin.put("FIRST_SESSION_PRICE", price.getFirstSessionPrice().toString());
				if (price.getSecondSessionPrice() != null)
					spin.put("SECOND_SESSION_PRICE", price.getSecondSessionPrice().toString());

				spin.put("SENDER", spin.getAsString("SENDER"));
				spin.put("SENDER_MBR_ID", spin.getAsString("SENDER_MEMBER"));
				spin.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
				spin.put("MSG_TYPE", spin.getAsString("TYPE"));
				spin.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
				spin.put("ORDER_INDEX", orderIndex);

				ServiceExecuter.execute(spin);
			}
			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			SecuritiesUtil.call_NOTIFICATIONInNewTx(spin, "1", new KSPException(e).getCode(), new KSPException(e).getLocalizedMessage());
			ExceptionHandler.throwException(e);
		}

		return new SP();

	}

	/**
	 * silme işlemi için ilgili servis çağrılır
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	public static SP processPURPOSE_DELETE_PRICE(SP spin) throws Exception {

		String xmlMessage = spin.getAsString("XML");

		// Get Message
		tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice mess = null;

		try {
			mess = ((SecurityPriceDocument) Tools.unmarshal(xmlMessage)).getSecurityPrice();
		}
		catch (Exception e) {
			SecuritiesUtil.call_NOTIFICATIONInNewTx(spin, "0", ErrorConstants.X001_errorCode, "Xml Format Hatası!!!");
			ExceptionHandler.throwException(e);
		}
		try {
			tr.com.mkk.ksp.securities.message.sec.v0005.SecurityPriceDocument.SecurityPrice.SecurityPriceBody.SecurityPriceOrder secPriceType[] = mess
					.getSecurityPriceBody().getSecurityPriceOrderArray();

			// Process Each Order
			for (int orderIndex = 0; orderIndex < secPriceType.length; orderIndex++) {
				spin.setServiceName(MksServiceEnum.SECURITIES_DELETE_PRICE);
				spin.put("MIC", secPriceType[orderIndex].getMIC().toString());
				spin.put("ISIN", secPriceType[orderIndex].getISIN().toString());
				spin.put("CURRENCY_CODE", secPriceType[orderIndex].getCurrencyCode().toString());
				spin.put("STOCK_PROCE_DATE", mess.getSecurityPriceBody().getStockPriceDate().toString());
				if (secPriceType[orderIndex].getWeightedPrice() != null)
					spin.put("WEIGHTED_PRICE", secPriceType[orderIndex].getWeightedPrice().toString());

				if (secPriceType[orderIndex].getFirstSessionPrice() != null)
					spin.put("FIRST_SESSION_PRICE", secPriceType[orderIndex].getFirstSessionPrice().toString());

				if (secPriceType[orderIndex].getSecondSessionPrice() != null)
					spin.put("SECOND_SESSION_PRICE", secPriceType[orderIndex].getSecondSessionPrice().toString());

				spin.put("SENDER", spin.getAsString("SENDER"));
				spin.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
				spin.put("ORDER_INDEX", orderIndex);

				ServiceExecuter.execute(spin);
			}
			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			SecuritiesUtil.call_NOTIFICATIONInNewTx(spin, "1", new KSPException(e).getCode(), new KSPException(e).getLocalizedMessage());
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}