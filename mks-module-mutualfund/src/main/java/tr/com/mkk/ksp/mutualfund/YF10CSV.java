
package tr.com.mkk.ksp.mutualfund;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 * @ex-author buner
 */
@Component(name = MksComponent.MutualFund)
public class YF10CSV implements ErrorConstants {

	/**
	 * CSV yolu ile gelen metot tarafından karşılanıp servis nesnesi ile
	 * veritabanına kaydedilecek olan yatırım fonu alım satım bilgilerinin
	 * doğruluğunu kontrol ederek veritabanına kaydetme işlemini gerçekleştiren
	 * metoda gönderen metot.
	 * 
	 * @param orderSP CSV yolu ile gelen Yatırım Fonu Alım Satım giriş
	 *            bilgilerini karşılayan metottan gelen ve yatırım fonu alım
	 *            satım - giriş için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *            paket.
	 * @return outSP Metoda gelen bilgilerden hatalı olanların bilgilerini
	 *         içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *         paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.YF10#processOrderNewMf(SP)
	 *      Yatırım Fonu giriş bilgilerini sisteme kaydeden metot(servis ismi :
	 *      YF_SAVE)
	 */
	@MksService(serviceName = MksServiceEnum.YF_NEW_TRADE_CSV)
	public SP processMessage_NEW_TRADE_CSV(SP orderSP) throws KSPException {
		SP outSP = new SP();
		CsvReader csv = null;
		String csvRow = "";
		String msgOid = "";
		String seqNo = "";
		try {
			String messageId = orderSP.getAsString(MutualFundConstants.LBL_MESSAGE_ID);

			csv = CsvReader.parse(orderSP.getAsString(MutualFundConstants.LBL_CSV));

			while (csv.readRecord()) {
				SP order = new SP();
				order.put("FROM_CSV", "true");
				csvRow = "";
				msgOid = "";
				seqNo = "";

				csvRow = csv.getRawRecord();
				msgOid = orderSP.getAsString(MutualFundConstants.LBL_MESSAGE_OID);
				seqNo = csv.get(0);

				order.put(MutualFundConstants.LBL_MESSAGE_OID, orderSP.getAsString(MutualFundConstants.LBL_MESSAGE_OID));
				order.put(MutualFundConstants.LBL_PURPOSE, orderSP.getAsString(MutualFundConstants.LBL_PURPOSE));
				order.put(MutualFundConstants.LBL_SENDER, orderSP.getAsString(MutualFundConstants.LBL_SENDER));
				order.put(MutualFundConstants.LBL_TYPE, orderSP.getAsString(MutualFundConstants.LBL_TYPE));
				order.put(MutualFundConstants.LBL_MESSAGE_ID, orderSP.getAsString(MutualFundConstants.LBL_MESSAGE_ID));
				order.put("SENDER_TYPE", orderSP.getAsString("SENDER_TYPE"));
				order.put(MutualFundConstants.LBL_SENDER_MEMBER, csv.get(3));
				order.put(MutualFundConstants.LBL_ORDER_INDEX, csv.get(0));
				order.put(MutualFundConstants.LBL_ORDER_NO, csv.get(0));
				order.put(MutualFundConstants.LBL_VALORDATE_LC, csv.get(1));
				order.put(MutualFundConstants.LBL_PUR_TRA, csv.get(2));
				order.put(MutualFundConstants.LBL_COND_FREE, MutualFundConstants.N_FLAG);
				order.put(MutualFundConstants.LBL_INV_ACCNO, csv.get(4));
				order.put(MutualFundConstants.LBL_INV_SUB_ACCNO, KSPConstants.SERBEST);
				order.put(MutualFundConstants.LBL_MIC, csv.get(5));
				order.put(MutualFundConstants.LBL_ISIN, csv.get(6));
				order.put(MutualFundConstants.LBL_EK_TANIM, csv.get(7));
				order.put(MutualFundConstants.LBL_AMOUNT_LC, csv.get(8));
				order.put("MBR_PROC_DATE", csv.get(9));
				order.put(MutualFundConstants.LBL_ORDERNO_LC, csv.get(0));
				order.put(MutualFundConstants.LBL_PREPARATION_DATE, new MKKDateTime(true).toDateString());
				order.put(MutualFundConstants.LBL_RECEIVED_DATE, new MKKDateTime(true).toDateString());
				order.put(MutualFundConstants.LBL_SENDER_REFERENCE, MutualFundConstants.BLANK);
				order.put(MutualFundConstants.LBL_ORDER_INDEX, csv.get(0));
				order.setServiceName(MksServiceEnum.YF_CSV_SAVE);

				try {
					order.put(MutualFundConstants.LBL_CSV_ROW, csvRow);
					ServiceExecuter.executeInNewTx(order);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					if (!csvRow.equals("")) {
						MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, seqNo, csvRow,
								new KSPException(e));
					}
				}
			}

		}
		catch (Exception e) {
			if (!csvRow.equals("")) {
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, seqNo, csvRow,
						new KSPException(e));
			}
			MkkLogger.log(MkkLevel.INFO, e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return outSP;
	}

}