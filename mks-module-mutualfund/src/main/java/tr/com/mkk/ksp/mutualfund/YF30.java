package tr.com.mkk.ksp.mutualfund;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MutualFund)
public class YF30 {

	@MksService(serviceName = MksServiceEnum.YF_TEFASP_CANCEL_BLOCKAGE)
	public SP tefaspCancelBlockage(SP spin) throws KSPException {

		String orderNo = spin.getAsString("ORDER_NO");
		String orderIndex = spin.getAsString("ORDER_INDEX");
		MKKDateTime valueDate = new MKKDateTime(spin.getAsString("VALUE_DATE"));
		String mbrId = spin.getAsString("MBR_ID");
		String mbrAccNo = spin.getAsString("MBR_ACC_NO");
		String subAccCode = spin.getAsString("SUB_ACC_CODE");
		String mic = spin.getAsString("MIC");
		String isin = spin.getAsString("ISIN");
		String addDefCode = spin.getAsString("ADD_DEF_CODE");
		BigDecimal amount = new BigDecimal(spin.getAsString("AMOUNT"));

		String msgIdOid = spin.getAsString("MESSAGE_OID");
		String senderUserType = spin.getAsString("SENDER_TYPE");
		String messageType = KSPConstants.YATIRIM_FONU;
		String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);

		try {

			// -----------------------------------------
			// Valör tarihi güncel tarihe eşit olmalı
			// ------------------------------------------
			MKKDateTime sysDate = new MKKDateTime(true);
			if (!MKKDateTimeUtil.isEqualsDate(sysDate, valueDate))
				throw new KSPException(ErrorConstants.MB002_errorCode, "ValorTarihi guncel tarihe esit olmalidir");

			// ---------------------------------
			// OR44 Üye geçerlilik kontrolleri
			// ---------------------------------
			SP validateMbrSP = new SP();
			validateMbrSP.put("USER_TYPE", senderUserType);
			validateMbrSP.put("MSG_TYPE", messageType);
			validateMbrSP.put("MSG_FUNCTION", messagePurpose);
			validateMbrSP.put("SEND_OR_RECEIVE", "S");
			validateMbrSP.put("MIC_CODE", mic);
			validateMbrSP.put("MEMBER_ID", mbrId);
			SP mbrRetSP = MutualFundUtil.validateMember(validateMbrSP);
			String mbrIdOid = mbrRetSP.getAsString("MBR_OID");

			// ---------------------------------
			// OR46 Hesap geçerlilik kontrolleri
			// ---------------------------------
			SP validateAccSP = new SP();
			validateAccSP.put("USER_TYPE", senderUserType);
			validateAccSP.put("MSG_TYPE", messageType);
			validateAccSP.put("MSG_FUNCTION", messagePurpose);
			validateAccSP.put("SEND_OR_RECEIVE", "S");
			validateAccSP.put("MEMBER_ID", mbrId);
			validateAccSP.put("ACC_NO", mbrAccNo);
			SP accRetSP = MutualFundUtil.validateAccount(validateAccSP);
			String csdAccIdOid = accRetSP.getAsString("ACC_OID");

			// ---------------------------------
			// OR40 Isin geçerlilik kontrolleri
			// ---------------------------------
			SP isinRetSP = MutualFundUtil.validateISIN(isin, mic, senderUserType, messageType, messagePurpose);
			String isinMicOid = isinRetSP.getAsString("ISIN_MIC_OID");

			// ---------------------------------
			// OR42 Ektanım geçerlilik kontrolleri
			// ---------------------------------
			SP validateAddDefSP = new SP();
			validateAddDefSP.put("USER_TYPE", senderUserType);
			validateAddDefSP.put("MSG_TYPE", messageType);
			validateAddDefSP.put("MSG_FUNCTION", messagePurpose);
			validateAddDefSP.put("SENDER_RECEIVER", "S");
			validateAddDefSP.put("MBR_ID", mbrId);
			validateAddDefSP.put("ADD_DEF_CODE", addDefCode);
			MutualFundUtil.validateAddDefCode(validateAddDefSP);

			SP addDefRetSP = MutualFundUtil.getSecAddDefById(addDefCode);
			String addDefCodeOid = addDefRetSP.getAsString("ADD_DEF_OID");

			// ------------------
			// Althesap alınır
			// ------------------
			SP subAccRetSP = MutualFundUtil.call_GET_SUBACCOUNT_FROM_CODE(subAccCode);
			String subAccCodeOid = subAccRetSP.getAsString("subAccOid");

			// -------------------------
			// Gönderen althesap bulunur
			// -------------------------
			SP fromSubAccCodeRetSP = MutualFundUtil.call_GET_SUBACCOUNT_FROM_CODE(KSPConstants.TEFASP_ISLEM_BLOKAJ);
			String fromSubAccCodeOid = fromSubAccCodeRetSP.getAsString("subAccOid");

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
			balanceSP.put("SUBACCOUNT_OID", fromSubAccCodeOid);
			balanceSP.put("ISIN_MIC_OID", isinMicOid);
			balanceSP.put("ADD_DEF_CODE_OID", addDefCodeOid);
			balanceSP.put("BALANCE", "");
			SP balanceRetSP = ServiceExecuter.execute(balanceSP);
			if (balanceRetSP.get("BALANCE_COUNT").toInteger() == 0) {
				MkkLogger.log(MkkLevel.INFO,
						"UYE:\"" + mbrId + "\" - HESAP:\"" + mbrAccNo + "\" - ALTHESAP:\"" + KSPConstants.TEFASP_ISLEM_BLOKAJ + "\" - MIC:\"" + mic +
								"\" - ISIN:\"" + isin + "\" - EKTANIM:\"" + addDefCode + "\" icin bakiye 0 !!!");

				throw new KSPException(ErrorConstants.B082_errorCode,
						"Mesajla gönderilen gönderen üye hesap althesapta belirtilen adet kadar bakiye olmalıdır.");

			}
			else {
				BigDecimal balance = new BigDecimal(balanceRetSP.getAsString("BALANCE"));
				if (balance.compareTo(amount) < 0) {
					MkkLogger.log(MkkLevel.INFO, "UYE:\"" + mbrId + "\" - HESAP:\"" + mbrAccNo + "\" - ALTHESAP:\"" + KSPConstants.TEFASP_ISLEM_BLOKAJ
							+ "\" - MIC:\"" + mic +
							"\" - ISIN:\"" + isin + "\" - EKTANIM:\"" + addDefCode + "\" icin yetersiz bakiye !!! ( BAKIYEDE:\"" + balance
							+ "\" - GONDERILEN:\"" + amount + "\")");

					throw new KSPException(ErrorConstants.B082_errorCode,
							"Mesajla gönderilen gönderen üye hesap althesapta belirtilen adet kadar bakiye olmalıdır.");
				}
			}

			String instCodeOid = "";
			// ----------------------------------------------------
			// Aracı kurum için fon blokajından çıkış talimatı çekilir
			// ----------------------------------------------------
			if (KSPConstants.PURPOSE_TEFASP_CANCEL_BLOCKAGE.equals(messagePurpose)) {
				SP instCodeSP = MutualFundUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TEFASP_ARACI_KURUM_FON_BLOKAJINDAN_CIKIS_TALIMATI);
				instCodeOid = instCodeSP.getAsString("MKK_INST_CODE_OID");
			}
			else {
				// ------------------------------------------------
				// Kurucu için fon blokajından çıkış talimatı çekilir
				// ------------------------------------------------
				SP instCodeSP = MutualFundUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TEFASP_KURUCU_FON_BLOKAJINDAN_CIKIS_TALIMATI);
				instCodeOid = instCodeSP.getAsString("MKK_INST_CODE_OID");
			}

			MkkLogger.log(MkkLevel.INFO, "Olusturulacak talimat: UYE:\"" + mbrId + "\" - HESAP:\"" + mbrAccNo + "\" - FROM_ALTHESAP:\""
					+ fromSubAccCodeOid + "\" - TO_ALTHESAP:\"" + subAccCodeOid + "\" - MIC:\"" + mic +
					"\" - ISIN:\"" + isin + "\" - EKTANIM:\"" + addDefCode + "\" - MIKTAR:\"" + amount + "\")");

			// -----------------------
			// Talimat oluşturulur
			// -----------------------
			SP newInstSP = new SP();
			newInstSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			newInstSP.put("MKK_INST_ID", MutualFundUtil.getInstructionId());
			newInstSP.put("MKK_INST_SEQ_NO", orderNo);
			newInstSP.put("MKK_INST_CODE_OID", instCodeOid);

			newInstSP.put("MKK_INST_FROM_MEMBER_OID", mbrIdOid);
			newInstSP.put("MKK_INST_TO_MEMBER_OID", mbrIdOid);
			newInstSP.put("MKK_INST_FROM_ACC_OID", csdAccIdOid);
			newInstSP.put("MKK_INST_TO_ACC_OID", csdAccIdOid);
			newInstSP.put("MKK_INST_FROM_SUB_OID", fromSubAccCodeOid);
			newInstSP.put("MKK_INST_TO_SUB_OID", subAccCodeOid);
			newInstSP.put("MKK_INST_ISINMIC_OID", isinMicOid);
			newInstSP.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
			newInstSP.put("MKK_INST_AMOUNT", amount);
			newInstSP.put("MKK_INST_REMAINDER", amount);

			newInstSP.put("MKK_INST_DATE", valueDate.toString());
			newInstSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			newInstSP.put("MKK_INST_START_DATE", valueDate.toString());
			newInstSP.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
			newInstSP.put("MKK_INST_END_DATE", valueDate.toString());
			newInstSP.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);

			newInstSP.put("MKK_INST_STATUS", KSPConstants.ILK_GIRIS);
			newInstSP.put("MKK_INST_PIECED", MutualFundConstants.N_FLAG);
			newInstSP.put("MKK_INST_PRIORITY", new BigDecimal(50));
			newInstSP.put("MKK_INST_CSD_PRIORITY", new BigDecimal(1));
			newInstSP.put("MKK_INST_MSG_ID_OID", msgIdOid);
			newInstSP.put("MKK_INST_MSG_SEQ_NO", orderIndex);
			ServiceExecuter.execute(newInstSP);

			MutualFundUtil.makeNotification(spin, orderIndex, ErrorConstants._0000_errorCode,
					KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			MutualFundUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, orderIndex, new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spin;
	}

}