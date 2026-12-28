package tr.com.mkk.ksp.unknownshare.tvs;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar kapsamında yer alan "Fizikselden Kaydiye Geçiş" için web servisi isteğinin karşılandığı class.
 * 
 * @author vdogan
 * @ex-author buner
 */

public class BP12WS {

	/**
	 * Fizikselden Kaydiye Geçiş bilgileri girilmiş olan verileri sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param spIn Mesaj yolu ile XML formatında gelen Fizikselden Kaydiye Geçiş bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return new SP() Boş {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.unknownshare.BP12#processOrder_NEW_BP12(SP) Fizikselden Kaydiye Geçiş bilgilerini sisteme kaydeden metot(servis ismi : BP12_NEW)
	 * @see tr.com.mkk.ksp.unknownshare.BP12#processOrder_APPROVE_BP12(SP) İlgili Fizikselden Kaydiye Geçiş bilgisini onay'a çeviren metot(servis ismi : BP12_APPROVE)
	 * @see tr.com.mkk.ksp.unknownshare.BP12#processOrder_CANCEL_BP12(SP) İlgili Fizikselden Kaydiye Geçiş bilgisini iptal'e çeviren metot(servis ismi : BP12_CANCEL)
	 * @see tr.com.mkk.ksp.unknownshare.BP12#processOrder_ACCEPT_BP12(SP) İlgili Fizikselden Kaydiye Geçiş bilgisini kabul onay'a çeviren metot(servis ismi : BP12_ACCEPT)
	 * @see tr.com.mkk.ksp.unknownshare.BP12#processOrder_REFUSE_BP12(SP) İlgili Fizikselden Kaydiye Geçiş bilgisini red'de çeviren metot(servis ismi : BP12_REFUSE)
	 */
	public static SP processMesssage(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare mess = null;
		tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message message = null;
		String purpose = spIn.getAsString("PURPOSE");

		try {
			SP spinOrder = new SP();

			if (purpose.equals(UnknownShareConstants.PURPOSE_NEW_BP12)) {

				message = ((MessageDocument) Tools.unmarshal(xmlMessage)).getMessage();

				tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest newRegReq = message
						.getReturnMessageBody().getNewRegistrationRequest();

				SP returnSp = new SP();
				returnSp.put("MBR_ID", newRegReq.getInstCode().toString());
				returnSp.put("ISIN", newRegReq.getISIN().toString());
				returnSp.put("MIC", newRegReq.getMIC().toString());
				returnSp.put("ADD_DEF", newRegReq.getSecAddDef().toString());
				returnSp.put("INV_ACC_NO", newRegReq.getInvsAccNo().toString());
				returnSp.put("TOTAL_AMOUNT", newRegReq.getSumAmount().toString());
				returnSp.put("DOVIZ_KUPUR", newRegReq.getDenominationCurreny().toString());

				for (int i = 0; i < newRegReq.getDenominationDetailsArray().length; i++) {
					tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest.DenominationDetails denomDet = newRegReq
							.getDenominationDetailsArray(i);

					returnSp.put("DENOMINATIONS", i, "ORDER_INDEX", denomDet.getOrderSeqNo().toString());
					returnSp.put("DENOMINATIONS", i, "STR_SERI_NO", denomDet.getFirstSerialNo().toString());
					returnSp.put("DENOMINATIONS", i, "END_SERI_NO", denomDet.getLastSerialNo().toString());
					returnSp.put("DENOMINATIONS", i, "TERTIP", denomDet.getFormation().toString());
					returnSp.put("DENOMINATIONS", i, "TERTIP_GRUBU", denomDet.getFormationGroup().toString());
					returnSp.put("DENOMINATIONS", i, "KUPUR", denomDet.getDenomination().toString());
					returnSp.put("DENOMINATIONS", i, "HAMILINE_NAMA", denomDet.getIsBearer().toString());
					returnSp.put("DENOMINATIONS", i, "TEMETTU_KUPON_NO", denomDet.getDividendCouponNo().toString());
					returnSp.put("DENOMINATIONS", i, "RUCHAN_KUPON_NO", denomDet.getPreferenceCouponNo().toString());
					returnSp.put("DENOMINATIONS", i, "AMOUNT", denomDet.getUnit().toString());
				}

				int orderSize = returnSp.getSize("DENOMINATIONS");

				String kupurDoviz = returnSp.get("DOVIZ_KUPUR").toString();
				BigDecimal totalAmount = new BigDecimal(returnSp.get("TOTAL_AMOUNT").toString());
				BigDecimal totalAmountReel = new BigDecimal(0);
				for (int i = 0; i < orderSize; i++) {

					BigDecimal bigdecimalBir = new BigDecimal(1);
					BigDecimal strSeriNo = new BigDecimal(returnSp.getAsString("DENOMINATIONS", i, "STR_SERI_NO").toString());
					BigDecimal endSeriNo = new BigDecimal(returnSp.get("DENOMINATIONS", i, "END_SERI_NO").toString());
					BigDecimal intStrEndSeriNo = (endSeriNo.subtract(strSeriNo)).add(bigdecimalBir);
					BigDecimal kupur = new BigDecimal(returnSp.get("DENOMINATIONS", i, "KUPUR").toString());

					BigDecimal temp = intStrEndSeriNo.multiply(kupur);

					if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL)) {
						try {
							temp.divide(new BigDecimal(1000000), 4, BigDecimal.ROUND_UNNECESSARY);
						}
						catch (Exception e5) {
							MkkLogger.log(MkkLevel.WARN, null, e5);
							throw new KSPException(ErrorConstants.TM427_errorCode, "Adet sıfırdan sonra 4 hane olmalıdır.");
						}
					}

					totalAmountReel = totalAmountReel.add(temp);
				}

				try {
					if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL))
						totalAmountReel = totalAmountReel.divide(new BigDecimal(1000000), 3, BigDecimal.ROUND_UNNECESSARY);
				}
				catch (Exception e4) {
					MkkLogger.log(MkkLevel.WARN, null, e4);
					throw new KSPException(ErrorConstants.TM425_errorCode, "Toplam adet sıfırdan sonra 3 hane olmalıdır.");
				}

				if ((totalAmountReel).subtract(totalAmount).signum() != 0) {
					if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL))
						throw new KSPException(ErrorConstants.B058_errorCode, "Toplam tutar yanlış");

					else if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRY))
						throw new KSPException(ErrorConstants.B057_errorCode, "Toplam tutar yanlış");

				}

				BigDecimal refNbr = new BigDecimal(UnknownShareUtil.getRefNo("SEQ_UNKNOWN_REF_NO"));
				spinOrder.setServiceName(MksServiceEnum.BP12_NEW);

				spinOrder.put(UnknownShareConstants.MESSAGE_ID, spIn.getAsString(UnknownShareConstants.MESSAGE_ID));
				spinOrder.put(UnknownShareConstants.MESSAGE_OID, spIn.getAsString(UnknownShareConstants.MESSAGE_OID));
				spinOrder.put(UnknownShareConstants.SENDER_MEMBER, spIn.getAsString(UnknownShareConstants.SENDER_MEMBER));
				spinOrder.put(UnknownShareConstants.SENDER_REFERENCE, spIn.getAsString(UnknownShareConstants.SENDER_REFERENCE));
				spinOrder.put(UnknownShareConstants.SENDER, spIn.getAsString(UnknownShareConstants.SENDER));
				spinOrder.put(UnknownShareConstants.SENDER_TYPE, spIn.getAsString(UnknownShareConstants.SENDER_TYPE));
				spinOrder.put(UnknownShareConstants.TYPE, KSPConstants.BILINMEYEN_PAYLAR);
				spinOrder.put(UnknownShareConstants.PURPOSE, spIn.getAsString(UnknownShareConstants.PURPOSE));

				spinOrder.put(UnknownShareConstants.MBR_ID, returnSp.getAsString(UnknownShareConstants.MBR_ID));
				spinOrder.put(UnknownShareConstants.INV_ACC_NO, returnSp.getAsString(UnknownShareConstants.INV_ACC_NO));
				spinOrder.put(UnknownShareConstants.ISIN, returnSp.getAsString(UnknownShareConstants.ISIN));
				spinOrder.put(UnknownShareConstants.MIC, returnSp.getAsString(UnknownShareConstants.MIC));
				spinOrder.put(UnknownShareConstants.ADD_DEF, returnSp.getAsString(UnknownShareConstants.ADD_DEF));
				spinOrder.put(UnknownShareConstants.DOVIZ_KUPUR, returnSp.getAsString(UnknownShareConstants.DOVIZ_KUPUR));

				for (int orderIndex = 0; orderIndex < orderSize; orderIndex++) {

					spinOrder.put(UnknownShareConstants.STR_SERI_NO,
							returnSp.getAsString("DENOMINATIONS", orderIndex, UnknownShareConstants.STR_SERI_NO));
					spinOrder.put(UnknownShareConstants.END_SERI_NO,
							returnSp.getAsString("DENOMINATIONS", orderIndex, UnknownShareConstants.END_SERI_NO));
					spinOrder.put(UnknownShareConstants.AMOUNT, returnSp.getAsString("DENOMINATIONS", orderIndex, UnknownShareConstants.AMOUNT));
					spinOrder.put(UnknownShareConstants.TERTIP, returnSp.getAsString("DENOMINATIONS", orderIndex, UnknownShareConstants.TERTIP));
					spinOrder.put(UnknownShareConstants.TERTIP_GRUBU,
							returnSp.getAsString("DENOMINATIONS", orderIndex, UnknownShareConstants.TERTIP_GRUBU));
					spinOrder.put(UnknownShareConstants.KUPUR, returnSp.getAsString("DENOMINATIONS", orderIndex, UnknownShareConstants.KUPUR));

					String hamilineNama = returnSp.getAsString("DENOMINATIONS", orderIndex, UnknownShareConstants.HAMILINE_NAMA);
					spinOrder.put(UnknownShareConstants.HAMILINE_NAMA, hamilineNama.equals("Y") ? "H" : hamilineNama);
					spinOrder.put(UnknownShareConstants.TEMETTU_KUPON_NO,
							returnSp.getAsString("DENOMINATIONS", orderIndex, UnknownShareConstants.TEMETTU_KUPON_NO));
					spinOrder.put(UnknownShareConstants.RUCHAN_KUPON_NO,
							returnSp.getAsString("DENOMINATIONS", orderIndex, UnknownShareConstants.RUCHAN_KUPON_NO));
					spinOrder.put(UnknownShareConstants.ORDER_INDEX,
							returnSp.getAsString("DENOMINATIONS", orderIndex, UnknownShareConstants.ORDER_INDEX));
					spinOrder.put("REF_NO", refNbr.toString());

					ServiceExecuter.execute(spinOrder);

				}

				UnknownShareUtil.callNotificationInNewTx(spIn, "1", ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir.");

				boolean hasPrivilege = false;
				try {
					UnknownShareUtil.hasPrivilege(spIn.getAsString("SENDER"), spIn.getAsString("SENDER_MEMBER"), KSPConstants.BILINMEYEN_PAYLAR,
							UnknownShareConstants.PURPOSE_APPROVE_BP12);
					hasPrivilege = true;
				}
				catch (Exception e2) {
					MkkLogger.log(MkkLevel.WARN, null, e2);
				}

				if (hasPrivilege) {
					spinOrder.put("PURPOSE", UnknownShareConstants.PURPOSE_APPROVE_BP12);
					spinOrder.setServiceName(MksServiceEnum.BP12_APPROVE);
					ServiceExecuter.execute(spinOrder);
				}
			}
			else {

				spinOrder.put(UnknownShareConstants.ORDER_INDEX, 1);
				spinOrder.putAll(spIn);

				mess = ((UnknownShareDocument) Tools.unmarshal(xmlMessage)).getUnknownShare();

				if (purpose.equals(UnknownShareConstants.PURPOSE_APPROVE_BP12)) {

					spinOrder.setServiceName(MksServiceEnum.BP12_APPROVE);
					spinOrder.put(UnknownShareConstants.MESSAGE_ID, spIn.getAsString(UnknownShareConstants.MESSAGE_ID));
					spinOrder.put(UnknownShareConstants.MESSAGE_OID, spIn.getAsString(UnknownShareConstants.MESSAGE_OID));
					spinOrder.put(UnknownShareConstants.SENDER_MEMBER, spIn.getAsString(UnknownShareConstants.SENDER_MEMBER));
					spinOrder.put(UnknownShareConstants.SENDER_REFERENCE, spIn.getAsString(UnknownShareConstants.SENDER_REFERENCE));
					spinOrder.put(UnknownShareConstants.SENDER, spIn.getAsString(UnknownShareConstants.SENDER));
					spinOrder.put(UnknownShareConstants.SENDER_TYPE, spIn.getAsString(UnknownShareConstants.SENDER_TYPE));
					spinOrder.put(UnknownShareConstants.TYPE, KSPConstants.BILINMEYEN_PAYLAR);
					spinOrder.put(UnknownShareConstants.PURPOSE, spIn.getAsString(UnknownShareConstants.PURPOSE));
					spinOrder.put(UnknownShareConstants.REF_NO,
							mess.getUnknownShareBody().getProcessRegistration().getUnknownShareRefNo().toString());

					try {
						ServiceExecuter.executeInNewTx(spinOrder);
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.WARN, null, e);
						UnknownShareUtil.callNotificationInNewTx(spIn, String.valueOf(1), e.getCode(), e.getMessage());
					}

				}
				if (purpose.equals(UnknownShareConstants.PURPOSE_CANCEL_BP12)) {

					spinOrder.setServiceName(MksServiceEnum.BP12_CANCEL);
					spinOrder.put(UnknownShareConstants.MESSAGE_ID, spIn.getAsString(UnknownShareConstants.MESSAGE_ID));
					spinOrder.put(UnknownShareConstants.MESSAGE_OID, spIn.getAsString(UnknownShareConstants.MESSAGE_OID));
					spinOrder.put(UnknownShareConstants.SENDER_MEMBER, spIn.getAsString(UnknownShareConstants.SENDER_MEMBER));
					spinOrder.put(UnknownShareConstants.SENDER_REFERENCE, spIn.getAsString(UnknownShareConstants.SENDER_REFERENCE));
					spinOrder.put(UnknownShareConstants.SENDER, spIn.getAsString(UnknownShareConstants.SENDER));
					spinOrder.put(UnknownShareConstants.SENDER_TYPE, spIn.getAsString(UnknownShareConstants.SENDER_TYPE));
					spinOrder.put(UnknownShareConstants.TYPE, KSPConstants.BILINMEYEN_PAYLAR);
					spinOrder.put(UnknownShareConstants.PURPOSE, spIn.getAsString(UnknownShareConstants.PURPOSE));
					spinOrder.put(UnknownShareConstants.REF_NO,
							mess.getUnknownShareBody().getProcessRegistration().getUnknownShareRefNo().toString());

					try {
						ServiceExecuter.executeInNewTx(spinOrder);
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.WARN, null, e);
						UnknownShareUtil.callNotificationInNewTx(spIn, String.valueOf(1), e.getCode(), e.getMessage());
					}

				}
				if (purpose.equals(UnknownShareConstants.PURPOSE_ACCEPT_BP12)) {

					spinOrder.setServiceName(MksServiceEnum.BP12_ACCEPT);
					spinOrder.put(UnknownShareConstants.MESSAGE_ID, spIn.getAsString(UnknownShareConstants.MESSAGE_ID));
					spinOrder.put(UnknownShareConstants.MESSAGE_OID, spIn.getAsString(UnknownShareConstants.MESSAGE_OID));
					spinOrder.put(UnknownShareConstants.SENDER_MEMBER, spIn.getAsString(UnknownShareConstants.SENDER_MEMBER));
					spinOrder.put(UnknownShareConstants.SENDER_REFERENCE, spIn.getAsString(UnknownShareConstants.SENDER_REFERENCE));
					spinOrder.put(UnknownShareConstants.SENDER, spIn.getAsString(UnknownShareConstants.SENDER));
					spinOrder.put(UnknownShareConstants.SENDER_TYPE, spIn.getAsString(UnknownShareConstants.SENDER_TYPE));
					spinOrder.put(UnknownShareConstants.TYPE, KSPConstants.BILINMEYEN_PAYLAR);
					spinOrder.put(UnknownShareConstants.PURPOSE, spIn.getAsString(UnknownShareConstants.PURPOSE));
					spinOrder.put(UnknownShareConstants.REF_NO,
							mess.getUnknownShareBody().getProcessRegistration().getUnknownShareRefNo().toString());

					try {
						ServiceExecuter.executeInQueue(spinOrder, JMSConstants.WEBLOGIC_JMS_UNKNOWN_SHARE_QUEUE);
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.WARN, null, e);
						UnknownShareUtil.callNotificationInNewTx(spIn, String.valueOf(1), e.getCode(), e.getMessage());
					}

				}
				if (purpose.equals(UnknownShareConstants.PURPOSE_REFUSE_BP12)) {

					spinOrder.setServiceName(MksServiceEnum.BP12_REFUSE);
					spinOrder.put(UnknownShareConstants.MESSAGE_ID, spIn.getAsString(UnknownShareConstants.MESSAGE_ID));
					spinOrder.put(UnknownShareConstants.MESSAGE_OID, spIn.getAsString(UnknownShareConstants.MESSAGE_OID));
					spinOrder.put(UnknownShareConstants.SENDER_MEMBER, spIn.getAsString(UnknownShareConstants.SENDER_MEMBER));
					spinOrder.put(UnknownShareConstants.SENDER_REFERENCE, spIn.getAsString(UnknownShareConstants.SENDER_REFERENCE));
					spinOrder.put(UnknownShareConstants.SENDER, spIn.getAsString(UnknownShareConstants.SENDER));
					spinOrder.put(UnknownShareConstants.SENDER_TYPE, spIn.getAsString(UnknownShareConstants.SENDER_TYPE));
					spinOrder.put(UnknownShareConstants.TYPE, KSPConstants.BILINMEYEN_PAYLAR);
					spinOrder.put(UnknownShareConstants.PURPOSE, spIn.getAsString(UnknownShareConstants.PURPOSE));
					spinOrder.put(UnknownShareConstants.REF_NO,
							mess.getUnknownShareBody().getProcessRegistration().getUnknownShareRefNo().toString());

					try {
						ServiceExecuter.executeInNewTx(spinOrder);
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.WARN, null, e);
						UnknownShareUtil.callNotificationInNewTx(spIn, String.valueOf(1), e.getCode(), e.getMessage());
					}
				}
				if (purpose.equals(UnknownShareConstants.PURPOSE_CANCEL_ACCEPT_BP12)) {

					spinOrder.setServiceName(MksServiceEnum.BP12_CANCEL_ACCEPT);
					spinOrder.put(UnknownShareConstants.MESSAGE_ID, spIn.getAsString(UnknownShareConstants.MESSAGE_ID));
					spinOrder.put(UnknownShareConstants.MESSAGE_OID, spIn.getAsString(UnknownShareConstants.MESSAGE_OID));
					spinOrder.put(UnknownShareConstants.SENDER_MEMBER, spIn.getAsString(UnknownShareConstants.SENDER_MEMBER));
					spinOrder.put(UnknownShareConstants.SENDER_REFERENCE, spIn.getAsString(UnknownShareConstants.SENDER_REFERENCE));
					spinOrder.put(UnknownShareConstants.SENDER, spIn.getAsString(UnknownShareConstants.SENDER));
					spinOrder.put(UnknownShareConstants.SENDER_TYPE, spIn.getAsString(UnknownShareConstants.SENDER_TYPE));
					spinOrder.put(UnknownShareConstants.TYPE, KSPConstants.BILINMEYEN_PAYLAR);
					spinOrder.put(UnknownShareConstants.PURPOSE, spIn.getAsString(UnknownShareConstants.PURPOSE));
					spinOrder.put(UnknownShareConstants.REF_NO,
							mess.getUnknownShareBody().getProcessRegistration().getUnknownShareRefNo().toString());

					try {
						ServiceExecuter.executeInNewTx(spinOrder);
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.WARN, null, e);
						UnknownShareUtil.callNotificationInNewTx(spIn, String.valueOf(1), e.getCode(), e.getMessage());
					}

				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}
