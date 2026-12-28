
package tr.com.mkk.ksp.mutualfund;

import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MutualFund)
public class YF36CSV implements ErrorConstants {
	// MUTUALFUND_YF36_CSV
	@MksService(serviceName = MksServiceEnum.MUTUALFUND_YF36_CSV)
	public SP processMessage_NEW_TRADE_CSV(SP orderSP) throws KSPException {
		SP outSP = new SP();
		SP order = new SP();
		HashMap mapControl = new HashMap();// Girilen CSV dosyasında aynı
											// özelliklere sahip birden fazla
											// satır olmamalıdır kontrolü için
		String msgOid = "";
		String orderNo = "";
		CsvReader csv = null;
		try {
			String messageId = orderSP.getAsString(MutualFundConstants.LBL_MESSAGE_ID);
			csv = CsvReader.parse(orderSP.getAsString(MutualFundConstants.LBL_CSV));
			msgOid = orderSP.getAsString(MutualFundConstants.LBL_MESSAGE_OID);

			order.putAll(orderSP);
			order.put("FROM_CSV", "true");
			order.put(MutualFundConstants.LBL_MESSAGE_OID, orderSP.getAsString(MutualFundConstants.LBL_MESSAGE_OID));
			order.put(MutualFundConstants.LBL_PURPOSE, orderSP.getAsString(MutualFundConstants.LBL_PURPOSE));
			order.put(MutualFundConstants.LBL_SENDER, orderSP.getAsString(MutualFundConstants.LBL_SENDER));
			order.put(MutualFundConstants.LBL_TYPE, orderSP.getAsString(MutualFundConstants.LBL_TYPE));
			order.put(MutualFundConstants.LBL_MESSAGE_ID, orderSP.getAsString(MutualFundConstants.LBL_MESSAGE_ID));
			order.put("SENDER_TYPE", orderSP.getAsString("SENDER_TYPE"));

			while (csv.readRecord()) {
				// CSV Logging
				try {
					String csvRow = csv.getRawRecord();
					order.put(MutualFundConstants.LBL_CSV_ROW, csvRow);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}

				orderNo = csv.get(0);
				String isin = csv.get(1);
				String unvan = csv.get(2);
				String gunlukOran = csv.get(3);
				String yillikOran = csv.get(4);
				String gunlukUygulanan = csv.get(5);
				String yillikUygulanan = csv.get(6);
				String girisKomisyonu = csv.get(7);
				String grKomAciklama = csv.get(8);
				String cikisKomisyonu = csv.get(9);
				String ckKomAciklama = csv.get(10);
				String islemTipi = csv.get(11);

				order.put(MutualFundConstants.LBL_ORDER_NO, orderNo);
				order.put(MutualFundConstants.LBL_ISIN, isin);
				order.put(MutualFundConstants.LBL_FON_UNVANI, unvan);
				order.put(MutualFundConstants.LBL_GUNLUK_YONETIM_UCRETI_ORANI, gunlukOran);
				order.put(MutualFundConstants.LBL_YILLIK_YONETIM_UCRETI_ORANI, yillikOran);
				order.put(MutualFundConstants.LBL_GUNLUK_UYGULANAN_YONETIM_UCRETI, gunlukUygulanan);
				order.put(MutualFundConstants.LBL_YILLIK_UYGULANAN_YONETIM_UCRETI, yillikUygulanan);
				order.put(MutualFundConstants.LBL_GIRIS_KOMISYONU, girisKomisyonu);
				order.put(MutualFundConstants.LBL_GIRIS_KOMISYONU_ACIKLAMA, grKomAciklama);
				order.put(MutualFundConstants.LBL_CIKIS_KOMISYONU, cikisKomisyonu);
				order.put(MutualFundConstants.LBL_CIKIS_KOMISYONU_ACIKLAMA, ckKomAciklama);
				order.put(MutualFundConstants.LBL_ISLEM_TIPI, islemTipi);
				order.put(MutualFundConstants.LBL_SENDER_REFERENCE, MutualFundConstants.BLANK);

				if (StringUtils.equals(islemTipi, MutualFundConstants.LBL_ISLEM_TIPI_EKLE))
					order.setServiceName(MksServiceEnum.MUTUALFUND_YF36_NEW_ENTRY);
				else if (StringUtils.equals(islemTipi, MutualFundConstants.LBL_ISLEM_TIPI_SILME))
					order.setServiceName(MksServiceEnum.MUTUALFUND_YF36_DELETE);
				try {

					String key = isin;
					if (mapControl.containsKey(key)) {
						throw new KSPException(ErrorConstants.YF65_errorCode);
					}
					else
						mapControl.put(key, isin);

					ServiceExecuter.executeInNewTx(order);
				}
				catch (KSPException e) {
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo, order.getAsString(MutualFundConstants.LBL_CSV_ROW), e);
				}
			}
		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return outSP;
	}

}