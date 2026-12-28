package tr.com.mkk.ksp.mutualfund.tvs;

import java.math.BigDecimal;
import java.util.HashMap;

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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * YF28 Fon Blokeye Alma (PUT_BLOCKAGE Aracı Kurum için bloke koy / ISSUER_PUT_BLOCKAGE Kurucu için bloke koy)
 * 
 * @author merden
 * @ex-author mdemir
 */
@Component(name = MksComponent.MutualFund)
public class YF28WS {

	@MksService(serviceName = MksServiceEnum.SERVICE_YF28WS_PROCESS_MESSAGE)
	public SP processMesssage(SP spIn) throws KSPException {
		String mbrIdOid = "";
		String csdAccIdOid = "";
		String addDefCodeOid = "";
		String subAccCodeOid = "";
		String isinMicOid = "";
		HashMap<String, String> mbrMap = new HashMap<>();
		HashMap<String, String> addDefMap = new HashMap<>();
		HashMap<String, String> accMap = new HashMap<>();
		HashMap<String, String> isinMicMap = new HashMap<>();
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
			String senderUserType = spIn.getAsString("SENDER_TYPE");
			String messageType = KSPConstants.YATIRIM_FONU;
			String messagePurpose = spIn.getAsString(MutualFundConstants.LBL_PURPOSE);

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
				BigDecimal amount = mFundBlockage.getAmount();
				String checkAmount = mFundBlockage.getCheckAmount().toString();

				SP mFundBlokageSP = new SP();
				mFundBlokageSP.setServiceName(MksServiceEnum.YF_TEFASP_PUT_BLOCKAGE);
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
				mFundBlokageSP.put("CHECK_AMOUNT", checkAmount);
				mFundBlokageSP.putAll(spIn);
				try {
					// ---------------------------------
					// OR44 Üye geçerlilik kontrolleri
					// ---------------------------------
					if (!mbrMap.containsKey(mbrId)) {
						SP validateMbrSP = new SP();
						validateMbrSP.put("USER_TYPE", senderUserType);
						validateMbrSP.put("MSG_TYPE", messageType);
						validateMbrSP.put("MSG_FUNCTION", messagePurpose);
						validateMbrSP.put("SEND_OR_RECEIVE", "S");
						validateMbrSP.put("MIC_CODE", mic);
						validateMbrSP.put("MEMBER_ID", mbrId);
						SP mbrRetSP = MutualFundUtil.validateMember(validateMbrSP);
						mbrIdOid = mbrRetSP.getAsString("MBR_OID");
						mbrMap.put(mbrId, mbrIdOid);
					}
					else
						mbrIdOid = mbrMap.get(mbrId);
					// ---------------------------------
					// OR46 Hesap geçerlilik kontrolleri
					// ---------------------------------
					if (!accMap.containsKey(mbrId + "-" + mbrAccNo)) {
						SP validateAccSP = new SP();
						validateAccSP.put("USER_TYPE", senderUserType);
						validateAccSP.put("MSG_TYPE", messageType);
						validateAccSP.put("MSG_FUNCTION", messagePurpose);
						validateAccSP.put("SEND_OR_RECEIVE", "S");
						validateAccSP.put("MEMBER_ID", mbrId);
						validateAccSP.put("ACC_NO", mbrAccNo);
						SP accRetSP = MutualFundUtil.validateAccount(validateAccSP);
						csdAccIdOid = accRetSP.getAsString("ACC_OID");
						accMap.put(mbrId + mbrAccNo, csdAccIdOid);
					}
					else
						csdAccIdOid = accMap.get(mbrId + "-" + mbrAccNo);
					// ---------------------------------
					// OR40 Isin geçerlilik kontrolleri
					// ---------------------------------
					if (!isinMicMap.containsKey(isin + "-" + mic)) {
						SP isinRetSP = MutualFundUtil.validateISIN(isin, mic, senderUserType, messageType, messagePurpose);
						isinMicOid = isinRetSP.getAsString("ISIN_MIC_OID");
						isinMicMap.put(isin + "-" + mic, isinMicOid);
					}
					else
						isinMicOid = isinMicMap.get(mbrId + "-" + mbrAccNo);


					// ---------------------------------
					// OR42 Ektanım geçerlilik kontrolleri
					// ---------------------------------
					if (!addDefMap.containsKey(addDefCode)) {
						SP validateAddDefSP = new SP();
						validateAddDefSP.put("USER_TYPE", senderUserType);
						validateAddDefSP.put("MSG_TYPE", messageType);
						validateAddDefSP.put("MSG_FUNCTION", messagePurpose);
						validateAddDefSP.put("SENDER_RECEIVER", "S");
						validateAddDefSP.put("MBR_ID", mbrId);
						validateAddDefSP.put("ADD_DEF_CODE", addDefCode);
						MutualFundUtil.validateAddDefCode(validateAddDefSP);

						SP addDefRetSP = MutualFundUtil.getSecAddDefById(addDefCode);
						addDefCodeOid = addDefRetSP.getAsString("ADD_DEF_OID");
						addDefMap.put(addDefCode, addDefCodeOid);
					}
					else
						addDefCodeOid = addDefMap.get(addDefCode);
					// ------------------
					// Althesap alınır
					// ------------------
					SP subAccRetSP = MutualFundUtil.call_GET_SUBACCOUNT_FROM_CODE(subAccCode);
					subAccCodeOid = subAccRetSP.getAsString("subAccOid");
					if (checkAmount.equals(MutualFundConstants.Y_FLAG)) {
						// ---------------------------------------------------------------------------------
						// Gönderilen üye-hesap-althesap-isin-mic-ektanım altında yeterli
						// bakiye olmalıdır.
						// Bunun için belirtilen kriterler için 0'dan büyük bakiyeler
						// çekilir.
						// ---------------------------------------------------------------------------------
						SP balanceSP = new SP();
						balanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
						balanceSP.put("MBR_ID_OID", mbrIdOid);
						balanceSP.put("ACCOUNT_OID", csdAccIdOid);
						balanceSP.put("SUBACCOUNT_OID", subAccCodeOid);
						balanceSP.put("ISIN_MIC_OID", isinMicOid);
						balanceSP.put("ADD_DEF_CODE_OID", addDefCodeOid);
						balanceSP.put("BALANCE", "");
						SP balanceRetSP = ServiceExecuter.execute(balanceSP);
						if (balanceRetSP.get("BALANCE_COUNT").toInteger() == 0) {
							MkkLogger.log(MkkLevel.INFO, "UYE:\"" + mbrId + "\" - HESAP:\"" + mbrAccNo + "\" - ALTHESAP:\"" + subAccCode + "\" - MIC:\"" + mic +
									"\" - ISIN:\"" + isin + "\" - EKTANIM:\"" + addDefCode + "\" icin bakiye 0 !!!");

							throw new KSPException(ErrorConstants.B082_errorCode,
									"Mesajla gönderilen gönderen üye hesap althesapta belirtilen adet kadar bakiye olmalıdır.");

						}
						else {
							BigDecimal balance = new BigDecimal(balanceRetSP.getAsString("BALANCE"));
							if (balance.compareTo(amount) < 0) {
								MkkLogger.log(MkkLevel.INFO,
										"UYE:\"" + mbrId + "\" - HESAP:\"" + mbrAccNo + "\" - ALTHESAP:\"" + subAccCode + "\" - MIC:\"" + mic +
												"\" - ISIN:\"" + isin + "\" - EKTANIM:\"" + addDefCode + "\" icin yetersiz bakiye !!! ( BAKIYEDE:\"" + balance
												+ "\" - GONDERILEN:\"" + amount + "\")");

								throw new KSPException(ErrorConstants.B082_errorCode,
										"Mesajla gönderilen gönderen üye hesap althesapta belirtilen adet kadar bakiye olmalıdır.");
							}

							if (balance.compareTo(amount) != 0) {
								throw new KSPException(ErrorConstants.YF70_errorCode, "Gönderilen mesajdaki ADET ile hesaptaki bakiye eşit olmalı.");
							}
						}
					}
				}
				catch (Exception e) {
					MutualFundUtil.call_NOTIFICATION_MAKE_NOTIFICATION(mFundBlokageSP, mFundBlokageSP.getAsString("ORDER_INDEX"), new KSPException(e).getCode(), new KSPException(e).getMessage());
					ExceptionHandler.throwException(e);
				}
				mFundBlokageSP.put("MBR_ID_OID", mbrIdOid);
				mFundBlokageSP.put("CSD_ACC_OID", csdAccIdOid);
				mFundBlokageSP.put("ISIN_MIC_OID", isinMicOid);
				mFundBlokageSP.put("ADD_DEF_OID", addDefCodeOid);
				mFundBlokageSP.put("SUB_ACC_OID", subAccCodeOid);
				ServiceExecuter.execute(mFundBlokageSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}