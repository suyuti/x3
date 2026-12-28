package tr.com.mkk.ksp.trade;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.InvSettlementDc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

// AS110 Alim-Satim-Net Dosya Bilgilerinin Alinmasi
@Component(name = MksComponent.Trade)
public class AS110 implements KSPConstants {

	/**
	 * Service_Name: AS_AS110_PROCESS_TRADE_BLOCK
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.AS_AS110_PROCESS_TRADE_BLOCK)
	public SP processTradeBlock(SP spIn) throws KSPException, UnsupportedEncodingException {

		SP spBag = new SP();

		String settDate;
		String msgIdOID = null;
		String msgId;
		String micKod;
		SP tradeBlock = null;
		String purpose;
		String settlementType = null;
		int rowCount = 0;
		StringBuilder msgSeqNoList;

		try {

			settDate = spIn.getAsString("settDate");
			msgIdOID = spIn.getAsString("msgIdOID");
			msgId = spIn.getAsString("msgId");
			micKod = KSPConstants.MICS_XIST;
			tradeBlock = spIn.get("tradeBlock").toSP();
			purpose = spIn.getAsString("purpose");
			settlementType = spIn.getAsString("SETTLEMENT_TYPE");
			rowCount = tradeBlock.getSize("LIST");

			spBag.put("settDate", settDate);
			spBag.put("micKod", micKod);
			spBag.put("msgIdOID", msgIdOID);
			spBag.put("msgId", msgId);
			spBag.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));
			spBag.put("USER_TYPE", spIn.getAsString("USER_TYPE"));
			spBag.put("SETTLEMENT_TYPE", settlementType);

			if (spIn.existsKey("TRADE_PACKAGE_OID")) {
				MkkLogger.log(MkkLevel.INFO, "AS110 >> processTradeBlock >>  TRADE_PACKAGE_OID: " + spIn.getAsString("TRADE_PACKAGE_OID") + " işleniyor...");
			}

			MkkLogger.log(MkkLevel.INFO, "AS110 >> processTradeBlock >> Trade_Block_Reached with " + rowCount + " elements. START - msgIdOID: " + msgIdOID);

			String msgSeqNo = "";
			SP executeSP = new SP();

			executeSP.put("spParam", spIn.get("spParam").toSP());
			executeSP.put("spSubACC", spIn.get("spSubACC").toSP());
			executeSP.put("spInst", spIn.get("spInst").toSP());

			if (spIn.existsKey("TRADE_PACKAGE_OID") && (spIn.existsAndNotBlank("JMS_REDELIVERY_COUNT") && spIn.get("JMS_REDELIVERY_COUNT").toInteger() > 1)) {
				MkkLogger.log(MkkLevel.INFO,
						"AS110 >> processTradeBlock >> TRADE_PACKAGE_OID: " + spIn.getAsString("TRADE_PACKAGE_OID") + " AS_TRADEPACKAGES_DELETE_MSG_DETAILS_WITH_ERRORS ");
				// ilgili pakete ait msg details kayıtlarını sil
				SP spdeletMsgDetails = new SP();
				spdeletMsgDetails.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));
				spdeletMsgDetails.put("MSG_ID_OID", msgIdOID);
				spdeletMsgDetails.put("MSG_SEQ_NO_LIST", StringUtils.removeEnd(tradeBlock.getAsString("msgSeqNoList"), ","));
				spdeletMsgDetails.setServiceName(MksServiceEnum.AS_TRADEPACKAGES_DELETE_MSG_DETAILS_WITH_ERRORS);
				ServiceExecuter.execute(spdeletMsgDetails);
			}

			for (int orderIndex = 0; orderIndex < rowCount; orderIndex++) {

				msgSeqNo = tradeBlock.get("LIST", orderIndex, "msgSeqNo").toString();

				// OR50 ABS kontrolü parametreleri
				spBag.put("USER_CODE", spIn.existsAndNotEmpty("USER_CODE") ? spIn.getAsString("USER_CODE") : tradeBlock.get("LIST", orderIndex, "USER_CODE").toString());
				spBag.put("MSG_TYPE", spIn.getAsString("MSG_TYPE"));
				spBag.put("AK_PORTFOY", tradeBlock.get("LIST", orderIndex, "AK_PORTFOY").toString());
				spBag.put("AK_PORTFOY_STAT", tradeBlock.get("LIST", orderIndex, "AK_PORTFOY_STAT").toBoolean());
				spBag.put("II_POOL_ACCOUNT", tradeBlock.get("LIST", orderIndex, "II_POOL_ACCOUNT").toString());
				spBag.put("MEMBER_OID", tradeBlock.get("LIST", orderIndex, "MEMBER_OID").toString());
				spBag.put("ISIN_MIC_OID", tradeBlock.get("LIST", orderIndex, "ISIN_MIC_OID").toString());
				spBag.put("MEMBER_VALIDATION_CODE", tradeBlock.get("LIST", orderIndex, "MEMBER_VALIDATION_CODE").toString());
				spBag.put("ISIN_MIC_VALIDATION_CODE", tradeBlock.get("LIST", orderIndex, "ISIN_MIC_VALIDATION_CODE").toString());
				spBag.put("ADD_DEF_OID", new SecAdditionalDefModel().findByAddDefCode(KSPConstants.ADD_DEF_CODE_A).getObjid());
				spBag.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
				spBag.put("PURPOSE", purpose);
				spBag.put("ORDER_INDEX", msgSeqNo);
				spBag.put("msgSeqNo", msgSeqNo);// kayıt no
				spBag.put("intInstCode", tradeBlock.get("LIST", orderIndex, "intInstCode").toString());// aracı kurum kodu
				spBag.put("csdInstCode", tradeBlock.get("LIST", orderIndex, "csdInstCode").toString());// saklamacı kurum kodu
				spBag.put("invsAccNo", tradeBlock.get("LIST", orderIndex, "invsAccNo").toString());// yatırımcı hesap numarası,
				spBag.put("isinKod", tradeBlock.get("LIST", orderIndex, "isinKod").toString());
				spBag.put("secAddDef", tradeBlock.getAsString("LIST", orderIndex, "secAddDef"));// Ek Tanım
				spBag.put("debitOrCredit", tradeBlock.get("LIST", orderIndex, "debitOrCredit").toString());// Borç/Alacak
				spBag.put("amount", tradeBlock.get("LIST", orderIndex, "amount").toString());// Talimat adedi
				spBag.put("ccpFlag", tradeBlock.get("LIST", orderIndex, "ccpFlag").toString());// ccp/nccp
				spBag.put("bpFlag", tradeBlock.existsKey("LIST", orderIndex, "bpFlag") ? tradeBlock.get("LIST", orderIndex, "bpFlag").toString() : "");// bpFlag

				if ((purpose.equals(TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV)
						&& tradeBlock.getAsString("LIST", orderIndex, "type").equals(TradeConstants.PRELIMINARY))
						|| (purpose.equals(TradeConstants.PURPOSE_XB_AS133_AS_BATCH_CVS_REPORT)
								&& tradeBlock.getAsString("LIST", orderIndex, "type").equals(TradeConstants.PRELIMINARY))
						|| (purpose.equals(TradeConstants.PURPOSE_XB_AS163_AS_BATCH_CVS_REPORT)
								&& tradeBlock.getAsString("LIST", orderIndex, "type").equals(TradeConstants.PRELIMINARY))
						|| (purpose.equals(TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV_BRUT)
								&& tradeBlock.getAsString("LIST", orderIndex, "type").equals(TradeConstants.PRELIMINARY))) {
								
					if (tradeBlock.existsKey("cancelInstSP"))
						spBag.put("cancelInstSP", tradeBlock.get("cancelInstSP").toSP());
					else {
						spBag.remove("cancelInstSP");
					}
					spBag.setServiceName(MksServiceEnum.AS_AS112_DELETE_MICRO_TRADE_CORRECTION);
				}
				else {
					spBag.setServiceName(MksServiceEnum.AS_AS110_CREATE_TRADE);
				}

				// For creating message detail record
				String msgDetail = "";

				if (tradeBlock.existsAndNotEmpty("LIST", orderIndex, "MESSAGE_DETAIL_CSVROW"))
					msgDetail = tradeBlock.get("LIST", orderIndex, "MESSAGE_DETAIL_CSVROW").toString();
				else
					msgDetail = tradeBlock.get("LIST", orderIndex, "CSV_ROW").toString() + ";" + settlementType;

				spBag.put("msgDetail", msgDetail);
				
				try {

					Long time = System.currentTimeMillis();

					executeSP.put("SP", spBag);
					executeSP.setServiceName(MksServiceEnum.AS_AS110_EXECUTE_ONE_TRADE_ORDER);
					ServiceExecuter.execute(executeSP);

					MkkLogger.log(MkkLevel.INFO,
							"AS110 >> AS_AS110_EXECUTE_ONE_TRADE_ORDER msgIdOID: " + msgIdOID + " msgSeqNo: " + msgSeqNo + " execution time: " + (System.currentTimeMillis() - time));

				}
				catch (KSPException ex) {
					MkkLogger.log(MkkLevel.WARN, "AS110 >> AS_AS110_EXECUTE_ONE_TRADE_ORDER >> msgIdOID: " + msgIdOID + " msgSeqNo: " + msgSeqNo + ", error: " + ex.getMessage());
					throw ex;
				}

			}

			if (spIn.existsKey("TRADE_PACKAGE_OID")) {

				MkkLogger.log(MkkLevel.INFO,
						"AS110 >> processTradeBlock >> TRADE_PACKAGE_OID: " + spIn.getAsString("TRADE_PACKAGE_OID") + " AS_TRADEPACKAGE_UPDATE ");

				// Paket bilgisini hatasiz olarak guncelle
				SP spTradePackageUpdate = new SP();
				spTradePackageUpdate.setServiceName(MksServiceEnum.AS_TRADEPACKAGE_UPDATE);
				spTradePackageUpdate.put("OBJID", spIn.getAsString("TRADE_PACKAGE_OID"));
				spTradePackageUpdate.put("IS_PROCESSED", KSPConstants.EVET);
				spTradePackageUpdate.put("ERROR_DESC", "Hatasiz");
				spTradePackageUpdate.put("ERROR_CODE", ErrorConstants._0000_errorCode);
				spTradePackageUpdate.put("MSG_ID_OID", spIn.getAsString("msgIdOID"));
				spTradePackageUpdate.put("MAKE_NOTIF", false);
				ServiceExecuter.execute(spTradePackageUpdate);
			}
		}
		catch (Exception e) {
			/**
			 * Herhangi bir Sistem hatasında Paket içindeki bütün inv_Settlement_dcler, instructionlar rollcback edilecektir.
			 * 
			 */
			String errorCode = e instanceof KSPException ? ((KSPException) e).getCode() : new KSPException(e).getCode();
			String errorDetail = "AS110 >> processTradeBlock >> TRADE_PACKAGE_OID:" + (spIn.existsKey("TRADE_PACKAGE_OID") ? spIn.getAsString("TRADE_PACKAGE_OID") : "") + " için AS işlenemedi";

			MkkLogger.log(MkkLevel.WARN, errorDetail, e);

			if (spIn.existsKey("TRADE_PACKAGE_OID")) {
				msgSeqNoList = new StringBuilder("");
				for (int orderIndex = 0; orderIndex < rowCount; orderIndex++) {
					msgSeqNoList.append(tradeBlock.get("LIST", orderIndex, "msgSeqNo").toString() + ",");
				}

				SP spdeletMsgDetails = new SP();
				spdeletMsgDetails.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));
				spdeletMsgDetails.put("MSG_ID_OID", msgIdOID);
				spdeletMsgDetails.put("MSG_SEQ_NO_LIST", StringUtils.removeEnd(msgSeqNoList.toString(), ","));
				spdeletMsgDetails.put("ERROR_CODE", errorCode);
				spdeletMsgDetails.setServiceName(MksServiceEnum.AS_TRADEPACKAGES_DELETE_MSG_DETAILS_WITH_ERRORS);
				ServiceExecuter.executeInNewTx(spdeletMsgDetails);
			}

			String tempMsgSeqNo;
			String msgDetail;
			for (int orderIndex = 0; orderIndex < rowCount; orderIndex++) {
				tempMsgSeqNo = tradeBlock.get("LIST", orderIndex, "msgSeqNo").toString();

				if (tradeBlock.existsAndNotEmpty("LIST", orderIndex, "MESSAGE_DETAIL_CSVROW"))
					msgDetail = tradeBlock.get("LIST", orderIndex, "MESSAGE_DETAIL_CSVROW").toString();
				else
					msgDetail = tradeBlock.get("LIST", orderIndex, "CSV_ROW").toString() + ";" + settlementType;

				MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOID, tempMsgSeqNo, msgDetail, e);
			}

			if (spIn.existsKey("TRADE_PACKAGE_OID")) {
				// Paket bilgisini hatali guncelle
				SP spTradePackageUpdate = new SP();
				spTradePackageUpdate.setServiceName(MksServiceEnum.AS_TRADEPACKAGE_UPDATE);
				spTradePackageUpdate.put("OBJID", spIn.getAsString("TRADE_PACKAGE_OID"));
				spTradePackageUpdate.put("IS_PROCESSED", KSPConstants.STAT_ERROR);
				spTradePackageUpdate.put("ERROR_DESC", StringUtils.isNotBlank(e.getMessage()) ? e.getMessage() : e.toString());
				spTradePackageUpdate.put("ERROR_CODE", errorCode);
				spTradePackageUpdate.put("MSG_ID_OID", spIn.getAsString("msgIdOID"));
				spTradePackageUpdate.put("MAKE_NOTIF", true);
				ServiceExecuter.executeInNewTx(spTradePackageUpdate);
			}

			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.AS_AS110_EXECUTE_ONE_TRADE_ORDER)
	public SP executeOneTrade(SP spIn) throws KSPException {
		try {

			SP spBag = spIn.get("SP").toSP();

			SP spOut = ServiceExecuter.execute(spBag);

			SP spInvSettlementDcSP = spOut.get("spInvSettlementDcObject").toSP();
			spInvSettlementDcSP.putAll(spBag);

			// 10. Sistem, ALIM-SATIM-NET listesindeki hatasız ve hesap sınıfı
			// 10 olmayan kayıtlar için, takas amaçlı virman talimatlarını
			// hazırlar. AS110 TAKAS AMAÇLI VİRMAN TALİMATLARININ OLUŞTURULMASI
			SP spParam = spIn.get("spParam").toSP();

			SP spSubACC = spIn.get("spSubACC").toSP();
			SP spInst = spIn.get("spInst").toSP();
			AS110.createInstructions(spBag.getAsString("settDate"), spBag.getAsString("msgIdOID"), spBag.getAsString("MSG_TYPE"), spBag.getAsString("PURPOSE"), spParam, spSubACC, spInst,
					spBag.getAsString("SETTLEMENT_TYPE"),
					spInvSettlementDcSP);

			MessageDetailUtil.createMessageDetail(spBag.getAsString("msgIdOID"), spBag.getAsString("msgSeqNo"), spBag.getAsString("msgDetail"),
					spInvSettlementDcSP.getAsStringNotFound("ERROR_CODE"), false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Service_Name: AS_AS110_CREATE_TRADE
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.AS_AS110_CREATE_TRADE)
	public SP createTrade(SP spin) throws KSPException, UnsupportedEncodingException {

		SP spOut = new SP();
		String errCode = ErrorConstants._0000_errorCode;
		String accountValidationErrorCode = ErrorConstants._0000_errorCode;
		String isinValidationErrorCode = ErrorConstants._0000_errorCode;
		String memberValidationErrorCode = ErrorConstants._0000_errorCode;
		String msgType = spin.getAsString("MSG_TYPE");
		boolean isMemberValidationFailed = false;
		boolean isIsinValidationFailed = false;
		boolean isAccountValidationFailed = false;
		boolean makePackageFailed = false;

		SP spInvSettlementDcObject = new SP();
		try {

			String settDate               = spin.getAsString("settDate");
			String micKod                 = spin.getAsString("micKod");
			String msgIdOID               = spin.getAsString("msgIdOID");
			String msgSeqNo               = spin.getAsString("msgSeqNo");
			String senderMember           = spin.getAsString("SENDER_MEMBER");
			String intInstCode            = spin.getAsString("intInstCode");
			String csdInstCode            = spin.getAsString("csdInstCode");
			String invsAccNo              = spin.getAsString("invsAccNo");
			String isinKod                = spin.getAsString("isinKod");
			String debitOrCredit          = spin.getAsString("debitOrCredit");
			String amount                 = spin.getAsString("amount");
			String intInstOID             = spin.getAsString("MEMBER_OID");
			String addDefOID              = spin.getAsString("ADD_DEF_OID");
			String isinMicOID             = spin.getAsString("ISIN_MIC_OID");
			String akPortfoy              = spin.getAsString("AK_PORTFOY");
			String userCode               = spin.getAsString("USER_CODE");
			String orderIndex             = spin.getAsString("ORDER_INDEX");
			String settlementType         = spin.getAsString("SETTLEMENT_TYPE");
			String operatorAccNo          = ""; // AK İşlemci Saklamacı Hesap Numarası
			String operatorAccClass       = ""; // AK İşlemci Saklamacı Hesap Sınıfı (7,8,9,10)
			String ccpFlag                = spin.getAsString("ccpFlag");
			String bpFlag				  = spin.getAsStringNotFound("bpFlag");
			String invAccClass            = "";
			boolean accNoDefinedForMember = false;
			
			SP srvOut = null;

			// 6. ARACI KURUM KONTROL
			if (!spin.getAsString("MEMBER_VALIDATION_CODE").equals(ErrorConstants._0000_errorCode)) {
				// create a failure record in INV_SETTLEMENT_DC
				errCode = spin.getAsString("MEMBER_VALIDATION_CODE");
				isMemberValidationFailed  = true;
				memberValidationErrorCode = errCode;
			}

			// MIC+ISIN bilgilerini kontrol et
			if (!spin.getAsString("ISIN_MIC_VALIDATION_CODE").equals(ErrorConstants._0000_errorCode)) {
				// create a failure record in INV_SETTLEMENT_DC
				errCode = spin.getAsString("ISIN_MIC_VALIDATION_CODE");
				isIsinValidationFailed  = true;
				isinValidationErrorCode = errCode;
			}
			
			String beforeAccountValidationErrorCode = errCode;	
			
			// 8. Saklamacı Kurum ve İşlemci Hesap Numarası bulma ve kaydetme
			// işlemleri yapılır. AS306 10 Hata varsa hata_portföy_kodu false
			// yapılır
			
			srvOut = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(csdInstCode, invsAccNo);

			if (!srvOut.isEmpty()) {
				accNoDefinedForMember = true;
				invAccClass = srvOut.getAsString("ACC_CLASS");
			}

			// AS306--Saklamacı Hesap numarası yoksa hesap türü hata portfoy olan hesabı alınır.
			if (!accNoDefinedForMember && 
						(	(!settlementType.equals(SETTLEMENT_TYPE_REPO) || (settlementType.equals(SETTLEMENT_TYPE_REPO) && intInstCode.equals(csdInstCode))) 
							|| 	(!settlementType.equals(SETTLEMENT_TYPE_MKTR) || (settlementType.equals(SETTLEMENT_TYPE_MKTR) && intInstCode.equals(csdInstCode)))
							|| 	(!settlementType.equals(SETTLEMENT_TYPE_SKP) || (settlementType.equals(SETTLEMENT_TYPE_SKP) && intInstCode.equals(csdInstCode)))
							|| 	(!settlementType.equals(SETTLEMENT_TYPE_SKO) || (settlementType.equals(SETTLEMENT_TYPE_SKO) && intInstCode.equals(csdInstCode)))
						)
			   ) 
			{
				errCode = ErrorConstants.Y001_errorCode;
				if (spin.existsKey("AK_PORTFOY") && spin.existsKey("AK_PORTFOY_STAT")) {
					if (spin.get("AK_PORTFOY_STAT").toBoolean()) {
						accNoDefinedForMember = true;
						invAccClass = KSPConstants.AK_HATA_PORTFOY_HESABI;
					}
				}
			}

			if (accNoDefinedForMember) {// Yatırımcı hesap numarası saklamacı kurumda tanımlı Yatırımcı kontrol
				if (!invAccClass.equals(KSPConstants.AK_HATA_PORTFOY_HESABI))
					errCode = controlInvestor(csdInstCode, invsAccNo, debitOrCredit, settDate, isinKod, micKod, amount, errCode, userCode, msgType,msgIdOID, senderMember, orderIndex, true, settlementType);

				if (!(invAccClass.equals(YTRMC_SKLM_HSB) || invAccClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)
						|| invAccClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB) || invAccClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)
						|| invAccClass.equals(PRTFY_YTRMC_SKLM_HSB) || invAccClass.equals(AK_PORTFOY_HESABI) || invAccClass.equals(HALKA_ARZ)
						|| invAccClass.equals(AK_HATA_PORTFOY_HESABI)
						|| invAccClass.equals(TBCCP_HESABI) || invAccClass.equals(TBNCCP_HESABI) || invAccClass.equals(TVSONBEHALF_HESABI))) {

					if (errCode.equals(ErrorConstants._0000_errorCode)) 
						errCode = ErrorConstants.Y099_errorCode; // invAccClass: AK_HATA_PORTFOY_HESABI
					
				}

				// AK != SK ve hesap sınıfı = 1
				if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
					if (!intInstCode.equals(csdInstCode)) {
						operatorAccClass = ACENTE_ISLEMCI_SKLM_HSB;
						srvOut = TradeUtil.call_ACCOUNT_GET_OPER_ACC_NO(intInstCode, csdInstCode, operatorAccClass);
						if (!srvOut.isEmpty()) {
							operatorAccNo = srvOut.getAsString("ACC_NO");
							errCode = controlInvestor(intInstCode, operatorAccNo, debitOrCredit, settDate, isinKod, micKod, amount, errCode,
									userCode, msgType, msgIdOID, senderMember, orderIndex, false, settlementType);
						}
						else 
							errCode = ErrorConstants.Y097_errorCode; // invAccClass: AK_HATA_PORTFOY_HESABI
						
					}
				}
			}
			else // Hata Portfoy hesabı bulunamadı. Yatırımcı hesap numarası saklamacı kurumda tanımlı değil
				errCode = ErrorConstants.E910_errorCode; // Hata Portfoy hesabı bulunamadı
			
			if(!beforeAccountValidationErrorCode.equals(errCode)) {
				isAccountValidationFailed = true;
				accountValidationErrorCode = errCode;
			}
			
			if((isMemberValidationFailed && isIsinValidationFailed) || (isMemberValidationFailed && isAccountValidationFailed) || (isIsinValidationFailed && isAccountValidationFailed)) {
				StringBuilder logBuilder = new StringBuilder();
				logBuilder.append("AS110 kaydı işlenirken 2 hata birlikte alınmıştır !!!");
				logBuilder.append("\n* memberValidationErrorCode  = ").append(memberValidationErrorCode);
				logBuilder.append("\n* isinValidationErrorCode    = ").append(isinValidationErrorCode);
				logBuilder.append("\n* accountValidationErrorCode = ").append(accountValidationErrorCode);
				logBuilder.append("\n\nSP içeriği:\n");
				logBuilder.append(spin.convertSPToXml());
				
				// Fatal log for developer team
				MkkLogger.log(MkkLevel.FATAL, logBuilder.toString());
				
				makePackageFailed = true;
				
				if (isMemberValidationFailed && isIsinValidationFailed) {
					errCode = ErrorConstants.AS028_errorCode;
					throw new KSPException(errCode, "AS110 sürecinde hem üye hem de kıymet hatası alınmıştır. Üye hatası:"
					        + memberValidationErrorCode + ", Kıymet hatası:" + isinValidationErrorCode, new String[] { memberValidationErrorCode, isinValidationErrorCode });
				}

				if (isMemberValidationFailed && isAccountValidationFailed) {
					errCode = ErrorConstants.AS029_errorCode;
					throw new KSPException(errCode, "AS110 sürecinde hem üye hem de hesap hatası alınmıştır. Üye hatası:"
					        + memberValidationErrorCode + ", Hesap hatası:" + accountValidationErrorCode, new String[] { memberValidationErrorCode, accountValidationErrorCode });
				}

				if (isAccountValidationFailed && isIsinValidationFailed) {
					errCode = ErrorConstants.AS030_errorCode;
					throw new KSPException(errCode, "AS110 sürecinde hem kıymet hem de hesap hatası alınmıştır. Kıymet hatası:"
					        + isinValidationErrorCode + ", Hesap hatası:" + accountValidationErrorCode, new String[] { isinValidationErrorCode, accountValidationErrorCode });
				}
			}

			create(errCode, msgSeqNo, debitOrCredit, amount, intInstCode, intInstOID, csdInstCode, operatorAccNo, operatorAccClass, settDate,
					invsAccNo, msgIdOID, isinMicOID, isinKod, addDefOID, akPortfoy, settlementType, ccpFlag, spInvSettlementDcObject, bpFlag);

			// For messageDetail
			if (!spInvSettlementDcObject.existsKey("ERROR_CODE"))
				spInvSettlementDcObject.put("ERROR_CODE", errCode);
			
			spOut.put("spInvSettlementDcObject", spInvSettlementDcObject);

		}
		catch (Exception e) {
			if(makePackageFailed)
				ExceptionHandler.throwException(e);
			
			try {
				ExceptionHandler.throwException(e);
			}
			catch (KSPException kex) {

				MkkLogger.log(MkkLevel.WARN, null, e);
				
				if (!spInvSettlementDcObject.existsKey("IS_INV_SETTLEMENT_DC_CREATED"))
					spInvSettlementDcObject.put("IS_INV_SETTLEMENT_DC_CREATED", false);
				
				if (!spInvSettlementDcObject.existsKey("ERROR_CODE"))
					spInvSettlementDcObject.put("ERROR_CODE", kex.getCode());
				
				if (kex.mustBeRecovered())
					throw kex;
			}

		}

		spOut.put("spInvSettlementDcObject", spInvSettlementDcObject);

		return spOut;
	}

	public static String controlInvestor(String mbrId, String accNo, String debitOrCredit, String settDate, String isinKod, String micKod, String amount, String errorCode,
			String userCode, String msgType, String msgIdOid, String senderMember, String orderIndex, boolean performABSControl, String settlementType) throws KSPException {

		String result = "";

		try {
			String accOid = "";
			String accOpStat = "";
			String accBanStat = "";
			String accDormantStat = "";

			SP srvOut = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, accNo);
			if (!srvOut.isEmpty()) {
				accOid = srvOut.getAsString("ACC_OID");
				accOpStat = srvOut.getAsString("ACC_OP_STAT");// heasp işlem durumu
				accBanStat = srvOut.getAsString("ACC_BANN_STAT");// hesap işlem durumu
				accDormantStat = srvOut.getAsString("ACC_DORMANT_STAT"); // hesap hareketsizlik durumu
			}
			
			if (debitOrCredit.equals(BORC) && !accOpStat.equals(NORMAL)) {
				result = ErrorConstants.Y012_errorCode;
			}
			
			if (debitOrCredit.equals(ALACAK) && !(accOpStat.equals(NORMAL) || accOpStat.equals(GECICI))) {
				result = ErrorConstants.Y019_errorCode;
			}
			
			if (!accBanStat.equals(NORMAL_ISLEM_YAPABILIR)) {
				result = ErrorConstants.Y011_errorCode;
			}
			
			if (accDormantStat.equalsIgnoreCase(HESAP_HAREKETSIZ_HESAP) ||
					accDormantStat.equalsIgnoreCase(HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP)) {
				result = ErrorConstants.Y004_errorCode;
			}

			String isinMicOid = "";
			String xMarketCode = "";
			try {
				// Yasakli yatirimci kontrolü Yatırımcıya ait aktif yasak kaydı varsa bildirim kaydı atılacak (Hisse - Repo piyasası için yapılmayacaktır)
				SP srvIsin = TradeUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByCode(isinKod, micKod);
				isinMicOid = srvIsin.getAsStringNotFound("ISIN_MIC_OID");
				xMarketCode = srvIsin.getAsStringNotFound("XMARKET_CODE");
			}
			catch (KSPException e) {
				result = e.getCode();
			}

			if (!settlementType.equals(SETTLEMENT_TYPE_REPO) && !settlementType.equals(SETTLEMENT_TYPE_MKTR) && !settlementType.equals(SETTLEMENT_TYPE_SKP) && !settlementType.equals(SETTLEMENT_TYPE_SKO)) {
				SP bannedSP = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BANNED_STATUS).put("MEMBER_ID", mbrId).put("ACC_NO", accNo));

				if (bannedSP.getAsString("BANNED_STATUS").equals(KSPConstants.INVESTOR_BANNED)) { // Yatırımcı üzerinde yasak var ise
					srvOut = TradeUtil.call_ACCOUNT_GET_INVESTOR_BANN_DATE(mbrId, accNo);

					MKKDateTime borsaIslemTrh = new MKKDateTime(SettlementCalendarUtil.getExchTranDate(settDate, micKod, xMarketCode));
					MKKDateTime yskBslngTrh = new MKKDateTime(srvOut.get("BAN_START_DATE").toString());

					if (MKKDateTimeUtil.isAfterDate(borsaIslemTrh, yskBslngTrh)) {

						SP spFirstBan = new SP();
						spFirstBan.setServiceName(MksServiceEnum.EXCHANGEBAN_GET_FIRST_BAN_OF_INVESTOR);
						spFirstBan.put("MBR_ID", mbrId);
						spFirstBan.put("ACC_NO", accNo);
						SP spFirstBanRes = ServiceExecuter.execute(spFirstBan);

						if (!spFirstBanRes.isEmpty()) {
							String regNo = spFirstBanRes.getAsString("REGISTRY_NO");
							String fNameLNameTitle = spFirstBanRes.getAsString("FNAME_LNAME_TITLE");
							String banStartDate = spFirstBanRes.getAsString("BAN_START_DATE");

							MkkLogger.log(MkkLevel.INFO, regNo + " icin aktif statulu yasak kaydi var. Bildirim yapilacak.");

							SP spNotif = new SP();
							spNotif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
							spNotif.put("ERROR_CODE", ErrorConstants._0000_errorCode);
							spNotif.put("ORDER_INDEX", orderIndex);
							spNotif.put("MSG_TYPE", KSPConstants.ALIM_SATIM);
							spNotif.put("PURPOSE", TradeConstants.PURPOSE_TRADE_NOTIFY_BANNED_INVESTOR);
							SP spMsgFunction = TradeUtil.call_ACCESS_CONTROL_GET_MSG_FUNCTION(TradeConstants.PURPOSE_TRADE_NOTIFY_BANNED_INVESTOR);
							spNotif.put("MSG_FUNCTION_OID", spMsgFunction.getAsString("MSG_FUNC_OID"));
							spNotif.put("MESSAGE_OID", msgIdOid);
							spNotif.put("SENDER_MEMBER", senderMember);
							spNotif.put("SETTLEMENT_DATE", settDate);
							spNotif.put("MBR_ID", mbrId);
							spNotif.put("ACC_NO", accNo);
							spNotif.put("REGISTRY_NO", regNo);
							spNotif.put("FNAME_LNAME_TITLE", fNameLNameTitle);
							spNotif.put("BAN_START_DATE", banStartDate);
							spNotif.put("ISIN", isinKod);
							spNotif.put("AMOUNT", amount);
							spNotif.put("DEBIT_OR_CREDIT", debitOrCredit);
							ServiceExecuter.execute(spNotif);

						}
						else
							MkkLogger.log(MkkLevel.INFO, "MBR_ID:" + mbrId + " ACC_NO:" + accNo + " icin aktif statulu yasak kaydi yok. Bildirim yapilamayacak.");
					}
					else
						MkkLogger.log(MkkLevel.INFO, "MBR_ID:" + mbrId + " ACC_NO:" + accNo + " icin borsa islem tarihi:" + borsaIslemTrh.toDateString("/")
								+ " yasak Baslangic Tarihi:" + yskBslngTrh.toDateString("/") + "'nden sonra olmadigi icin bildirim yapilmayacak.");
				}
			}


			// Borç/Alacak durumu Borç ise OR50 ABS (Anlık Bildirim Sistemi) kontrolü yapılır. Y242 hatası alındığında akhatap'a yönlendirilir
			if (performABSControl && debitOrCredit.equals(BORC)) {
				try {
					SP spMbr = TradeUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
					String mbrIdOid = spMbr.getAsString("MBR_OID");
					TradeUtil.call_NOTIFICATION_CONTROL_FOR_ABS(mbrIdOid, accOid, isinMicOid, msgType, userCode);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					result = ErrorConstants.Y242_errorCode;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		if (result.equals(""))
			return errorCode;
		
		return result;

	}

	/*
	 * INV_SETTLEMENT_DC KAYIT YARAT
	 */
	private static void create(String errCode, String msgSeqNo, String debitOrCredit, String instrNumber, String intInstCode, String intInstOID,
			String csdInstCode, String islemciHspNo,
			String islmcHspSinif, String settDate, String invsAccNo, String msgIdOID, String isinMicOID, String isinKod, String secAddDefOID, String akPortfoy,
			String settlementType, String ccpFlag, SP spInvSettlementDcObject, String bpFlag) throws KSPException {
		try {

			Session session = null;
			String opStat = KSPConstants.PASSIVE; // Yaratılacak inv_Settlement_dc Kaydı ALım satımda işlenecek mi , işlenmeyecek mi kararı verilir.

			String[] index = new String[15];
			int s;
			for (s = 0; s < index.length; s++)
				index[s] = "" + s + "";
			s = 0;

			if (errCode.equals(ErrorConstants._0000_errorCode) || errCode.equals(ErrorConstants.Y001_errorCode)
					|| errCode.equals(ErrorConstants.Y099_errorCode) || errCode.equals(ErrorConstants.H103_errorCode)
					|| errCode.equals(ErrorConstants.Y011_errorCode) || errCode.equals(ErrorConstants.Y012_errorCode)
					|| errCode.equals(ErrorConstants.Y019_errorCode)
					|| errCode.equals(ErrorConstants.T045_errorCode) || errCode.equals(ErrorConstants.Y072_errorCode)
					|| errCode.equals(ErrorConstants.Y004_errorCode)
					|| errCode.equals(ErrorConstants.Y097_errorCode) || errCode.equals(ErrorConstants.Y242_errorCode)
					|| errCode.equals(ErrorConstants.Y323_errorCode)) {
				opStat = KSPConstants.ACTIVE;// Alım Satım gerçekleşecektir.
			}
			else {
				opStat = KSPConstants.PASSIVE; // pasif, Alım Satım gerçekleşemeyecektir.
			}
			session = HibernateUtil.getSession();

			String csdInstOID = "";
			String iICiAccIdOid = "";
			String iICsdAccIdOid = "";
			SP srvOut = null;

			if (intInstOID.equals("")) {
				intInstOID = null;
			}

			if (!intInstCode.equals(csdInstCode)) {
				csdInstOID = new MemberModel().findByMbrId(csdInstCode) != null ? new MemberModel().findByMbrId(csdInstCode).getObjid() : null;
			}
			else {
				csdInstOID = intInstOID;
			}

			if (!islemciHspNo.equals("")) {
				srvOut = TradeUtil.SERVICE_ACCOUNT_GET_OPER_ACC_NO(intInstCode, csdInstCode, islmcHspSinif, islemciHspNo);

				if (srvOut.isEmpty())
					MkkLogger.log(MkkLevel.INFO, "AS110 >> TradeUtil.SERVICE_ACCOUNT_GET_OPER_ACC_NO >> intInstCode: " + intInstCode + " csdInstCode: " + csdInstCode +
							" islmcHspSinif: " + islmcHspSinif + " islemciHspNo: " + islemciHspNo);

				if (!srvOut.isEmpty())
					iICiAccIdOid = srvOut.getAsString("ACC_OID");
			}

			if (!errCode.equals(ErrorConstants._0000_errorCode) && !errCode.equals(ErrorConstants.H103_errorCode)) {
				iICsdAccIdOid = akPortfoy;
				if (errCode.equals(ErrorConstants.Y323_errorCode))
					csdInstOID = intInstOID;
			}
			else {
				/**
				 * HİSSE-REPO piyasasında aracı - saklamacı kurum farklı olduğunda saklamacı kurum olarak gönderdikleri fon koduna denk geliyor, aracı kurum kodu ve fon kodu ile hesap numarası
				 * aranıyor, eğer hesap 1 den fazla ise veya yok ise AKHATAP a yönlendiriyoruz aksi takdirde bulunan hesabın oid ve hesapno sunu inv_settlement_dc ye kaydediyoruz burada aslında Y323
				 * hatası fırlatmalıyız ama bu durumda inv_Settlement_dc kaydı yaratılmamış olur, biz yaratılmasını istiyoruz
				 * 
				 * Y323 hatası kaldirilmistir. Bknz: MKS2-5431
				 */
				srvOut = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrOidAccNo(csdInstOID, invsAccNo);

				if (srvOut.isEmpty())
					MkkLogger.log(MkkLevel.INFO, "AS110 >> TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrOidAccNo >> csdInstOID: " + csdInstOID + " invsAccNo: " + invsAccNo);

				iICsdAccIdOid = srvOut.isEmpty() ? null : srvOut.getAsString("ACC_OID");
			}

			// 9. Takas Tarihi + Üye kodu + MIC Kodu + ISIN kodu + Ek tanım + BPFlag
			// yatırımcı hesap numarası bazında sistemde yaşayan, hatasız(hata
			// kodu 0000 olan), başka bir alım-satım bilgisi olmamalıdır. Hata
			// kodu = "D010”
			if (opStat.equals(KSPConstants.ACTIVE)) {
				if (TradeUtil.hasInvSettlementDcRecord(settDate, intInstOID, csdInstOID, invsAccNo, isinMicOID, secAddDefOID, debitOrCredit, null, settlementType, ccpFlag, bpFlag)) {
					errCode = ErrorConstants.D010_errorCode;
					opStat = KSPConstants.PASSIVE;
				}
			}

			InvSettlementDc invSettlementDc = new InvSettlementDc();

			ErrorCode errorCodeObject = new ErrorCodeModel().findByErrorCode(errCode);

			MkkLogger.log(MkkLevel.INFO, "AS110 >> invSettlementDc_save_error_code: " + errCode + " msgSeqNo: " + msgSeqNo + " msgIdOID: " + msgIdOID);


			invSettlementDc.setErrorCode(errorCodeObject);
			invSettlementDc.setOpStat(opStat);
			invSettlementDc.setMsgSeqNo(Long.parseLong(msgSeqNo));
			invSettlementDc.setDcFlag(debitOrCredit);
			invSettlementDc.setAmount(new BigDecimal(instrNumber));
			invSettlementDc.setIiMbrIdOid(intInstOID);
			invSettlementDc.setCiMbrIdOid(csdInstOID);
			invSettlementDc.setIiCsdAccIdOid(iICsdAccIdOid);
			invSettlementDc.setIiMbrAccNoUpdate(invsAccNo);
			invSettlementDc.setIiCiAccIdOid(iICiAccIdOid);
			invSettlementDc.setAddDefCodeOid(secAddDefOID);
			invSettlementDc.setSettlementDate(settDate);
			invSettlementDc.setIiMbrAccNo(invsAccNo);
			invSettlementDc.setMsgIdOid(msgIdOID);
			invSettlementDc.setIsinMicOid(isinMicOID);
			invSettlementDc.setIsinCode(isinKod);
			invSettlementDc.setRecordStatus(STATUS_ACTIVE);
			invSettlementDc.setSettlementType(settlementType);
			invSettlementDc.setCcpFlag(ccpFlag);
			invSettlementDc.setNettingFlag(TradeConstants.UNSUCCESS_NETTING);
			invSettlementDc.setOpDate(new MKKDateTime(true).getTime());
			invSettlementDc.setBpFlag(bpFlag);

			session.save(invSettlementDc);
			session.flush();

			spInvSettlementDcObject.put("OPSTAT", opStat);
			spInvSettlementDcObject.put("ERROR_CODE", errCode);
			spInvSettlementDcObject.put("CCP_FLAG", ccpFlag);
			spInvSettlementDcObject.put("BP_FLAG", bpFlag);
			spInvSettlementDcObject.put(index[s++], invSettlementDc.getObjid());
			spInvSettlementDcObject.put(index[s++], invSettlementDc.getDcFlag());
			spInvSettlementDcObject.put(index[s++], invSettlementDc.getAmount());
			spInvSettlementDcObject.put(index[s++], invSettlementDc.getIiCiAccIdOid());
			spInvSettlementDcObject.put(index[s++], invSettlementDc.getAddDefCodeOid());
			spInvSettlementDcObject.put(index[s++], invSettlementDc.getIsinMicOid());
			spInvSettlementDcObject.put(index[s++], invSettlementDc.getMsgSeqNo());
			spInvSettlementDcObject.put(index[s++], invSettlementDc.getSettlementDate());
			spInvSettlementDcObject.put(index[s++], invSettlementDc.getIiMbrIdOid());
			spInvSettlementDcObject.put(index[s++], invSettlementDc.getCiMbrIdOid());
			spInvSettlementDcObject.put(index[s++], invSettlementDc.getIiMbrAccNo());

			if ((!errCode.equals(ErrorConstants.Y097_errorCode) && !errCode.equals(ErrorConstants.Y323_errorCode) && !errCode.equals(ErrorConstants.Y001_errorCode))) {

				srvOut = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrOidAccNo(invSettlementDc.getCiMbrIdOid(), invSettlementDc.getIiMbrAccNo());

				if (srvOut.isEmpty()) {
					MkkLogger.log(MkkLevel.INFO, "AS110 >> TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrOidAccNo >> msgSeqNo: " + msgSeqNo + " msgIdOID: " + msgIdOID + " mbrOid: " +
							invSettlementDc.getCiMbrIdOid() + " accNo: " + invSettlementDc.getIiMbrAccNo());
				}

				spInvSettlementDcObject.put(index[s++], srvOut.existsAndNotEmpty("ACC_OID") ? srvOut.getAsString("ACC_OID") : "");
				spInvSettlementDcObject.put(index[s++], srvOut.existsAndNotEmpty("ACC_CLASS") ? srvOut.getAsString("ACC_CLASS") : "");
				spInvSettlementDcObject.put(index[s++], errCode);

			}
			else {
				spInvSettlementDcObject.put(index[s++], "");
				spInvSettlementDcObject.put(index[s++], "");
				spInvSettlementDcObject.put(index[s++], errCode);
			}
			
			spInvSettlementDcObject.put(index[s++], invSettlementDc.getIsinCode());


			spInvSettlementDcObject.put("IS_INV_SETTLEMENT_DC_CREATED", true);

			if (opStat.equals(KSPConstants.PASSIVE)) {
				throw new KSPException(errCode, errCode);
			}
		}
		catch (Exception e) {
			try {

				if (!spInvSettlementDcObject.existsKey("IS_INV_SETTLEMENT_DC_CREATED"))
					spInvSettlementDcObject.put("IS_INV_SETTLEMENT_DC_CREATED", false);

				ExceptionHandler.throwException(e);
			}
			catch (KSPException kex) {
				spInvSettlementDcObject.put("ERROR_CODE", kex.getCode());
				if (kex.mustBeRecovered())
					throw kex;
			}
		}
	}

	public static void createInstructions(String settlementDate, String msgIdOID, String type, String purpose,
			SP spParam, SP spSubACC, SP spInst, String settlementType, SP spInvSettlementDcSP) throws KSPException {
		try {

			Object[] objects;

			if (spInvSettlementDcSP.isEmpty()) {
				throw new KSPException(ErrorConstants.SYS0_errorCode, "Oluşturulan INV_SETTLEMENT_DC kayıları okunamadı.");
			}

			if (spInvSettlementDcSP.existsKey("IS_INV_SETTLEMENT_DC_CREATED") && spInvSettlementDcSP.get("IS_INV_SETTLEMENT_DC_CREATED").toBoolean()) {

				String errorCode = spInvSettlementDcSP.getAsString("ERROR_CODE");
				boolean hasNoError = !errorCode.equals(ErrorConstants.Y097_errorCode) && !errorCode.equals(ErrorConstants.Y323_errorCode) && !errorCode.equals(ErrorConstants.Y001_errorCode);
				if (spInvSettlementDcSP.getAsString("OPSTAT").equals(KSPConstants.OP_STAT_AKTIF)) {
					objects = new Object[15];
					for (int o = 0; o < objects.length; o++) {
						objects[o] = spInvSettlementDcSP.getAsObject("" + o + "");
					}

					String ccpFlag = spInvSettlementDcSP.getAsString("CCP_FLAG");
					String bpFlag = spInvSettlementDcSP.getAsStringNotFound("BP_FLAG");
					String akTakasHvz = spInvSettlementDcSP.getAsString("II_POOL_ACCOUNT"); // AK Takas Havuzu
					String akAkPortfoy = spInvSettlementDcSP.getAsString("AK_PORTFOY"); // AK Portfoy
					String skInvAccOid = (String) objects[11];// SK yatırımcı hesabı
					// AK TAVB Preferences
					String sTavbPref = TradeConstants.MBR_TAVB_PREFERENCE_1;// TAVB Default Value
					if (spInvSettlementDcSP.existsKey("TAVB_PREF"))
						sTavbPref = spInvSettlementDcSP.getAsString("TAVB_PREF");

					if (hasNoError) {
						AS111.createTAVInstruction(settlementDate, msgIdOID, objects, type, purpose, spParam, spSubACC, spInst, akTakasHvz, skInvAccOid, akAkPortfoy,
						        (!errorCode.equals(ErrorConstants._0000_errorCode) && !errorCode.equals(ErrorConstants.H103_errorCode)) ? false : true, sTavbPref,
								settlementType, ccpFlag, bpFlag);
					}
					else {
						skInvAccOid = akAkPortfoy;// SK yatırımcı hesabı
						AS111.createTAVInstruction(settlementDate, msgIdOID, objects, type, purpose, spParam, spSubACC, spInst, akTakasHvz, skInvAccOid, akAkPortfoy, false, sTavbPref,
								settlementType,
								ccpFlag, bpFlag);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}