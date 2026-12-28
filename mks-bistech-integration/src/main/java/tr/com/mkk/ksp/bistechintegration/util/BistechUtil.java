package tr.com.mkk.ksp.bistechintegration.util;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import swiftNetBusinessEnvelope.RequestPayloadType;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bistech.orm.BistechMessages;
import tr.com.mkk.ksp.bistechintegration.constants.BistechConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.BistechIntegration)
public class BistechUtil {

	public static SP getMessagePurpose(String xmlMessage, String senderReference, SP spIn) throws KSPException {
		String msgPurpose = null;
		String uniqueTxId = "";
		RequestPayloadType requestPayloadType = null;
		SP spOut = new SP();

		try {
			requestPayloadType = ((RequestPayloadDocument) Tools.unmarshal(xmlMessage)).getRequestPayload();

			String msgDefIdr = parseMsgDefIdr(requestPayloadType, senderReference);

			if (StringUtils.equals(msgDefIdr, "sese.025.001.05")) {
				String id = parseSese025Id(requestPayloadType, senderReference);
				uniqueTxId = parseSese025TxId(requestPayloadType, senderReference);
				/*
				 * if(!(StringUtils.equals(id, "SELI)"))) throw new KSPException(ErrorConstants.NS003_errorCode,
				 * "Document/SctiesSttlmTxInstr/SttlmParams/SctiesTxTp/Prtry/Id =  SEEB or SEED or EXRS or EXST kodlarından biri olmalıdır." );
				 */
				if (StringUtils.equals(id, BistechConstants.SELI)) {
					msgPurpose = BistechConstants.PURPOSE_REALIZE_LINK_DVP_BISTECH;
				}
				else if (StringUtils.equals(id, BistechConstants.SEBI)) {
					msgPurpose = BistechConstants.BISTECH_ACK_NACK_SUCCESS_NOTIF;
				}
				else {
					throw new Exception("Mesaj parse edilemedi...! BISTECH_SENDER_REFERENCE: " + senderReference);
				}

			}
			else if (StringUtils.equals(msgDefIdr, "sese.024.001.05")) {

				String id = parseSese024Id(requestPayloadType, senderReference);
				uniqueTxId = parseSese024TxId(requestPayloadType, senderReference);
				if (StringUtils.equals(id, BistechConstants.SEBI)) {
					msgPurpose = BistechConstants.BISTECH_ACK_NACK_ERROR_NOTIF;
				}
				else {
					throw new Exception("Mesaj parse edilemedi...! BISTECH_SENDER_REFERENCE: " + senderReference);
				}
			}
			else if (StringUtils.equals(msgDefIdr, "sese.023.001.05")) {
				String id = parseId(requestPayloadType, senderReference);
				uniqueTxId = parseSese023TxId(requestPayloadType, senderReference);
				String cd = parseCd(requestPayloadType, senderReference);
				String nbCounts = parseNbCounts(requestPayloadType, senderReference);
				String linkagesCd = parseLinkagesCd(requestPayloadType, senderReference);
				String linkagesId = parseLinkagesId(requestPayloadType, senderReference);
				String accNo = parseAccNo(requestPayloadType, senderReference);

				if (!(StringUtils.equals(id, BistechConstants.SEEB) || StringUtils.equals(id, BistechConstants.SEED) || StringUtils.equals(id, BistechConstants.SEMN)
						|| StringUtils.equals(id, BistechConstants.EXRS) || StringUtils.equals(id, BistechConstants.EXST) || StringUtils.equals(id, BistechConstants.SELO)))
					throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ003,
							"Document/SctiesSttlmTxInstr/SttlmParams/SctiesTxTp/Prtry/Id =  SEEB or SEED or SEMN or EXRS or EXST kodlarından biri olmalıdır.");
				if (cd != null && !cd.equals(BistechConstants.SPDL))
					throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ004,
							"Document/SctiesSttlmTxInstr/SttlmParams/SttlmTxCond/Cd mevcut ise, değeri yalnızca SPDL olmalıdır.");

				if (StringUtils.equals(id, BistechConstants.SEEB) || StringUtils.equals(id, BistechConstants.SEED) || StringUtils.equals(id, BistechConstants.SELO)) {
					if (StringUtils.equals(cd, BistechConstants.SPDL)) {
						if(accNo.equals(BistechConstants.TPTAH) || accNo.equals(BistechConstants.TPNCH)) {
							msgPurpose = BistechConstants.PURPOSE_SKP_DEBT_DISTRIBUTION_REFUND;
						}else if(accNo.equals(BistechConstants.TKTAH) || accNo.equals(BistechConstants.TKNCH)) {
							msgPurpose = BistechConstants.PURPOSE_SKO_DEBT_DISTRIBUTION_REFUND;
						}						
						else
							msgPurpose = BistechConstants.PURPOSE_DISTRIBUTE_SETTL_RCV_BRUT;
							// AS150 TAKASBANK BRUT ALACAK DAĞITIMI
					}
					else if (StringUtils.equals(cd, null)
							&& (StringUtils.equals(id, BistechConstants.SEEB) || StringUtils.equals(id, BistechConstants.SEED))) {

						if (accNo.equals(KSPConstants.HESAP_RPTAH) || accNo.equals(KSPConstants.HESAP_RPNCH)) {
							msgPurpose = BistechConstants.PURPOSE_HTR_DEBT_DISTRIBUTION_REFUND;
							// HTR120 HİSSE TERCİHLİ REPO ALACAK DAĞITIM, BORÇ İADE
						}
						else if (accNo.equals(BistechConstants.OSTH) || accNo.equals(BistechConstants.OSTHNC)) {
							msgPurpose = BistechConstants.PURPOSE_OI_DEBT_DISTRIBUTION_REFUND;
							// OI110 OSBA TAKASBANK NET ALACAK DAĞITIMI
						}else if(accNo.equals(BistechConstants.MRTAH) || accNo.equals(BistechConstants.MRNCH)) {
							msgPurpose = BistechConstants.PURPOSE_MKTR_DEBT_DISTRIBUTION_REFUND;
						}else if(accNo.equals(BistechConstants.TPTAH) || accNo.equals(BistechConstants.TPNCH)) {
							msgPurpose = BistechConstants.PURPOSE_SKP_DEBT_DISTRIBUTION_REFUND;
						}else if(accNo.equals(BistechConstants.TKTAH) || accNo.equals(BistechConstants.TKNCH)) {
							msgPurpose = BistechConstants.PURPOSE_SKO_DEBT_DISTRIBUTION_REFUND;
						}
						else {
							msgPurpose = BistechConstants.PURPOSE_DISTRIBUTE_SETTL_RCV;
							// AS120 TAKASBANK NET ALACAK DAĞITIMI
						}
					}
					else if (StringUtils.equals(id, BistechConstants.SELO))
						msgPurpose = BistechConstants.PURPOSE_REALIZE_LINK_DVP_BISTECH;

				}
				else if (StringUtils.equals(id, BistechConstants.EXRS) || StringUtils.equals(id, BistechConstants.EXST)) {

					if (nbCounts != null && StringUtils.equals("WITH", linkagesId)) {
						if (StringUtils.equals(id, BistechConstants.EXRS)) {
							// Zincir Şartlı Virman Blokaj ve NSDQ06- Bistech
							// Mesaj Detayları servisi çağırılmalıdır.
							msgPurpose = BistechConstants.PURPOSE_MAKE_CHAIN_BISTECH;
						}
						else if (StringUtils.equals(id, BistechConstants.EXST)) {
							// Zincir Şartlı Virman Gerçekleştirme ve NSDQ06-
							// Bistech Mesaj Detayları servisi çağırılmalıdır.
							msgPurpose = BistechConstants.PURPOSE_REALIZE_CHAIN_BISTECH;
						}
						else {
							throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ000,
							        "Mesaj parse edilemedi...! BISTECH_SENDER_REFERENCE: " + senderReference);
						}
					}
					else if (nbCounts == null && StringUtils.equals("NETS", linkagesId)) {

						if (StringUtils.equals(id, BistechConstants.EXRS)) {
							// Takasa Tanımlı Şartlı Virman Blokaj ve NSDQ06-
							// Bistech Mesaj Detayları servisi çağırılmalıdır.
							msgPurpose = BistechConstants.PURPOSE_MAKE_LINK_DVP_BISTECH;
						}
						else if (StringUtils.equals(id, BistechConstants.EXST)) {
							// Takasa Tanımlı Şartlı Virman Gerçekleştirme ve
							// NSDQ06- Bistech Mesaj Detayları servisi
							// çağırılmalıdır.

							if (getSendSecuritiesToXcsdBistech(requestPayloadType, senderReference))
								msgPurpose = BistechConstants.PURPOSE_SEND_SECURITIES_TO_XCSD_BISTECH;
							else
								msgPurpose = BistechConstants.PURPOSE_SENDER_EXST_BISTECH;
						}
						else {
							throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ000,
							        "Mesaj parse edilemedi...! BISTECH_SENDER_REFERENCE: " + senderReference);
						}
					}
					else if (nbCounts == null && linkagesCd == null) {
						if (StringUtils.equals(id, BistechConstants.EXRS)) {
							// Normal Şartlı Virman Blokaj ve NSDQ06- Bistech
							// Mesaj Detayları servisi çağırılmalıdır.
							msgPurpose = BistechConstants.PURPOSE_SEND_DVP_CONTRACTS_BISTECH;
						}
						else if (StringUtils.equals(id, BistechConstants.EXST)) {
							// Normal Şartlı Virman Gerçekleştirme ve NSDQ06-
							// Bistech Mesaj Detayları servisi çağırılmalıdır.
							msgPurpose = BistechConstants.PURPOSE_REALIZE_SEC_TRANSFER_BISTECH;
						}
						else {
							throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ000,
							        "Mesaj parse edilemedi...! BISTECH_SENDER_REFERENCE: " + senderReference);
						}
					}
					else {
						throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ000,
						        "Mesaj parse edilemedi...! BISTECH_SENDER_REFERENCE: " + senderReference);
					}
				}
				else if (StringUtils.equals(id, BistechConstants.SEMN) && !StringUtils.equals(cd, BistechConstants.SPDL) && (accNo.equals(KSPConstants.HESAP_RPTAH) || accNo.equals(BistechConstants.OSTH)
						|| accNo.equals(BistechConstants.OSTHNC) || accNo.equals(BistechConstants.MRTAH) || accNo.equals(BistechConstants.MRNCH))) {
					if (accNo.equals(KSPConstants.HESAP_RPTAH)) {
						msgPurpose = BistechConstants.PURPOSE_HTR_DEBT_DISTRIBUTION_REFUND;
						// HTR120 HİSSE TERCİHLİ REPO ALACAK DAĞITIM, BORÇ İADE
					}
					else if (accNo.equals(BistechConstants.OSTH) || accNo.equals(BistechConstants.OSTHNC)) {
						msgPurpose = BistechConstants.PURPOSE_OI_DEBT_DISTRIBUTION_REFUND;
						// OI110 OSBA TAKASBANK NET ALACAK DAĞITIMI
					}else if(accNo.equals(BistechConstants.MRTAH) || accNo.equals(BistechConstants.MRNCH)) {
						msgPurpose = BistechConstants.PURPOSE_MKTR_DEBT_DISTRIBUTION_REFUND;
					}else if(accNo.equals(BistechConstants.TPTAH) || accNo.equals(BistechConstants.TPNCH)) {
						msgPurpose = BistechConstants.PURPOSE_SKP_DEBT_DISTRIBUTION_REFUND;
					}else if(accNo.equals(BistechConstants.TKTAH) || accNo.equals(BistechConstants.TKNCH)) {
						msgPurpose = BistechConstants.PURPOSE_SKO_DEBT_DISTRIBUTION_REFUND;
					}
				}
				else if (StringUtils.equals(id, BistechConstants.SEMN) && !StringUtils.equals(cd, BistechConstants.SPDL) && accNo.equals(KSPConstants.HESAP_AKTAH)) {
					msgPurpose = BistechConstants.PURPOSE_RETURN_DEBIT_CLEARING; // AS121 net
				}
				else if (StringUtils.equals(id, BistechConstants.SEMN) && StringUtils.equals(cd, BistechConstants.SPDL) && !accNo.equals(KSPConstants.HESAP_AKTAH)) {
					msgPurpose = BistechConstants.PURPOSE_DISTRIBUTE_SETTL_SEMN_BRUT; // AS151 (AS121) Bürüt
				}
				else if (StringUtils.equals(id, BistechConstants.SEMN) && !StringUtils.equals(cd, BistechConstants.SPDL) && !accNo.equals(KSPConstants.HESAP_AKTAH)) {
					msgPurpose = BistechConstants.PURPOSE_DISTRIBUTE_SETTL_SEMN; // AS151 (AS121) Bürüt
				}
				else if (StringUtils.equals(id, BistechConstants.SEMN) && StringUtils.equals(cd, BistechConstants.SPDL) && accNo.equals(KSPConstants.HESAP_AKTAH)) {
					msgPurpose = BistechConstants.PURPOSE_RETURN_DEBIT_CLEARING_BRUT; // AS151 (AS121) Bürüt
				}
				else {
					throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ000,
					        "Mesaj parse edilemedi...! BISTECH_SENDER_REFERENCE: " + senderReference);
				}

			}
			else if (StringUtils.equals(msgDefIdr, "semt.002.001.07")) {
				uniqueTxId = parseSemt002TxId(requestPayloadType, senderReference);
				msgPurpose = BistechConstants.PURPOSE_BISTECH_BALANCE_INFOS;
				// NSDQ04 - Bakiye Bilgilerinin Alınması - Bistech
			}
			else if (StringUtils.equals(msgDefIdr, "sese.020.001.04")) {

				String mktInfrstrctrTxId = parseMktInfrstrctrTxId(requestPayloadType, senderReference);
				uniqueTxId = parseSese020TxId(requestPayloadType, senderReference);
				if (StringUtils.equals(mktInfrstrctrTxId, "EXRC") || StringUtils.equals(mktInfrstrctrTxId, "EXSC")) {
					msgPurpose = BistechConstants.PURPOSE_CANCEL_DVP_CONTRACTS_BISTECH;
				}
				else {
					throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ000,
					        "Mesaj parse edilemedi...! BISTECH_SENDER_REFERENCE: " + senderReference);
				}
			}
			else if (StringUtils.equals(msgDefIdr, "admi.002.001.01")) {
				uniqueTxId = parseAdmi002TxId(requestPayloadType, senderReference);
				msgPurpose = BistechConstants.PURPOSE_NACK_BISTECH;
			}
			else {
				throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ000,
				        "Mesaj parse edilemedi...! BISTECH_SENDER_REFERENCE: " + senderReference);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Mesaj parse edilemedi...! BISTECH_SENDER_REFERENCE: " + senderReference + " >> errorDesc: " +  (e.getCause() != null ? e.getCause().getMessage() : e.getMessage()));
			ExceptionHandler.throwException(e);
		}

		spOut.put("PURPOSE", msgPurpose);
		spOut.put("UNIQUE_TX_ID", uniqueTxId);
		return spOut;
	}

	public static String parseMsgDefIdr(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getAppHdr().getMsgDefIdr();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseMsgDefIdr, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseId(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument().getSctiesSttlmTxInstr().getSttlmParams().getSctiesTxTp().getPrtry().getId();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseId, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseAccNo(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getSfkpgAcct().getId();
			String valueAcc[] = StringUtils.split(value, "-");
			value = valueAcc[1];
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseAccNo, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseSese025Id(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument4().getSctiesSttlmTxConf().getSttlmParams().getSctiesTxTp().getPrtry().getId();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseId, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseSese024Id(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument8().getSctiesSttlmTxStsAdvc().getTxId().getPrcrTxId();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseId, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseSese024TxId(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getAppHdr().getBizMsgIdr();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseId, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseSese025TxId(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument4().getSctiesSttlmTxConf().getTxIdDtls().getAcctSvcrTxId();
			// Document/SctiesSttlmTxConf/TxIdDtls/AcctSvcrTxId
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseId, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseSese023TxId(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument().getSctiesSttlmTxInstr().getTxId();
			// Document/SctiesSttlmTxInstr/TxId
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseId, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseSemt002TxId(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument2().getSctiesBalCtdyRpt().getStmtGnlDtls().getQryRef();
			// Document/SctiesBalCtdyRpt/StmtGnlDtls/QryRef
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseId, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseSese020TxId(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getAppHdr().getBizMsgIdr();
			// Document>AppHdr>BizMsgIdr
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseId, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseAdmi002TxId(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getAppHdr().getBizMsgIdr();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseId, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseCd(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument().getSctiesSttlmTxInstr().getSttlmParams().getSttlmTxCondArray(0).getCd().toString();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseCd, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseNbCounts(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument().getSctiesSttlmTxInstr().getNbCounts().toString();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseNbCounts, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseLinkagesCd(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument().getSctiesSttlmTxInstr().getLnkgsArray(0).getPrcgPos().getCd().toString();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseLinkagesCd, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseLinkagesId(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument().getSctiesSttlmTxInstr().getLnkgsArray(0).getPrcgPos().getPrtry().getId();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseLinkagesId, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseMktInfrstrctrTxId(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument3().getSctiesTxCxlReq().getMktInfrstrctrTxId();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseMktInfrstrctrTxId, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static String parseTxId(RequestPayloadType rpt, String senderReference) {
		String value = null;
		try {
			value = rpt.getDocument3().getSctiesTxCxlReq().getAcctOwnrTxId().getSctiesSttlmTxId().getTxId();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ERROR_parseTxId, BISTECH_SENDER_REFERENCE: " + senderReference);
		}
		return value;
	}

	public static boolean getSendSecuritiesToXcsdBistech(RequestPayloadType rpt, String senderReference) throws KSPException {
		String value = "";
		String mbrId = "";
		String rcvMbrId = "";

		value = "";
		try {
			value = rpt.getDocument().getSctiesSttlmTxInstr().getTradDtls().getSttlmInstrPrcgAddtlDtls().split("/")[2];
			if (value.length() > 6) {
				mbrId = getMemberByBicCode(value);
			}
			else {
				mbrId = value.substring(value.length() - 3, value.length());
			}
		}
		catch (Exception e) {
			mbrId = value;
		}

		value = "";
		try {
			value = rpt.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getId().getAnyBIC();

			if (value.length() > 6) {
				rcvMbrId = getMemberByBicCode(value);
			}
			else {
				if (value.length() > 3)
					rcvMbrId = value.substring(value.length() - 3, value.length());
				else
					rcvMbrId = value;
			}
		}
		catch (Exception e) {
			value = rpt.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getId().getPrtryId().getId();

			if (value != null && value.length() > 6) {
				rcvMbrId = getMemberByBicCode(value);
			}
			else {
				if (value != null && value.length() > 3)
					rcvMbrId = value.substring(value.length() - 3, value.length());
				else
					rcvMbrId = value;
			}
		}

		if (mbrId.equals(rcvMbrId)) {
			return true;
		}
		else {
			return false;
		}
	}

	public static String getMemberByBicCode(String bicCode) throws KSPException {
		Query<?> query;
		String mbrId = "";
		try {
			query = HibernateUtil.getSession()
					.createQuery("select mbr.mbrId from Member mbr, MbrBicCode mbic where mbic.bicCode = :bicCode and mbic.mbrIdOid = mbr.objid ");
			query.setParameter("bicCode", bicCode);
			if (query.list().size() > 0)
				mbrId = (String) query.list().get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return mbrId;
	}

	public static void updateBistechMessageState(String bistechMsgOid, String state, String errorCode) throws KSPException {
		updateBistechMessage(bistechMsgOid, state, "", "", false, errorCode);
	}

	public static void updateBistechMessage(String bistechMsgOid, String state, String txId, String msgFunctionOid, boolean setPreparationDate) throws KSPException {
		updateBistechMessage(bistechMsgOid, state, txId, msgFunctionOid, setPreparationDate, null);
	}

	public static void updateBistechMessage(String bistechMsgOid, String state, String txId, String msgFunctionOid, boolean setPreparationDate, String errorCode) throws KSPException {
		SP updateSP = new SP();
		updateSP.setServiceName(MksServiceEnum.SERVICE_BISTECH_MESSAGE_UPDATE);
		updateSP.put("OBJID", bistechMsgOid);
		updateSP.put("TXT_ID", txId);
		updateSP.put("MSG_FUNC_OID", msgFunctionOid);
		updateSP.put("STATE", state);
		updateSP.put("ERROR_CODE", errorCode);
		if (setPreparationDate)
			updateSP.put("SET_PREPARATION_DATE", true);

		ServiceExecuter.executeInNewTx(updateSP);
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_BISTECH_DUPLICATE_TX_ID)
	public SP duplicateTxId(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			SP notif = new SP();
			notif.putAll(spin);
			notif.remove("PURPOSE");
			notif.remove("MSG_FUNCTION_OID");
			notif.put("PURPOSE", BaseConstants.PURPOSE_BISTECH_DUPLICATE_TX_ID);
			notif.put("TYPE", KSPConstants.ALIM_SATIM);
			notif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			notif.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			ServiceExecuter.execute(notif);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_BISTECH_MESSAGE_UPDATE)
	public SP updateBistechMessagesStatus(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			BistechMessages bistechMessage = session.get(BistechMessages.class, spin.getAsString("OBJID"));
			bistechMessage.setMsgState(spin.getAsString("STATE"));

			if (spin.existsAndNotEmpty("MSG_FUNC_OID"))
				bistechMessage.setMsgFuncOid(spin.getAsString("MSG_FUNC_OID"));

			if (spin.existsAndNotEmpty("TXT_ID"))
				bistechMessage.setTxId(spin.getAsString("TXT_ID"));
			
			if (spin.existsAndNotEmpty("SET_PREPARATION_DATE"))
				bistechMessage.setPreparationDate(new MKKDateTime().getDateTime());

			if (spin.existsAndNotEmpty("ERROR_CODE")) {
				ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(spin.getAsString("ERROR_CODE"));
				if (errorCode != null)
					bistechMessage.setErrorCodeOid(errorCode.getObjid());
				else
					MkkLogger.log(MkkLevel.WARN, "Error code not defined ! [ " + spin.getAsString("ERROR_CODE") + " ]");
			}

			session.update(bistechMessage);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}
}