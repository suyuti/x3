package tr.com.mkk.ksp.fop.internal;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.dvpe.orm.SVEDetail;
import tr.com.mkk.ksp.fop.orm.FopBicCode;
import tr.com.mkk.ksp.fop.orm.FopExtAcc;
import tr.com.mkk.ksp.fop.orm.FopExtSubAcc;
import tr.com.mkk.ksp.fop.orm.FopMatchedOrder;
import tr.com.mkk.ksp.fop.orm.FopNotifParam;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.fop.orm.FopOrderEntry;
import tr.com.mkk.ksp.fop.orm.FopOrderLog;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.member.orm.Bank;
import tr.com.mkk.ksp.member.orm.BankBranch;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.transfer.orm.MsgOrderTaxInfos;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


/**
 * FOP işlemleri yardımcı servislerinin bulunduğu sınıf.
 * 
 * @author merden
 */
@Component(name = MksComponent.Fop)
public final class FopUtil {
	/**
	 * Bildirim sistemini çağırır.
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 */
	public static SP call_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDescription) throws KSPException {
		SP spNotification = new SP();
		try {
			spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spNotification.putAll(spin);
			spNotification.put("ORDER_INDEX", orderIndex);
			spNotification.put("ERROR_CODE", errorCode);
			spNotification.put("ERROR_DETAILS", errorDescription);
			spNotification.put("LOG_RELATED_MSG_ID", spin.getAsString("MESSAGE_ID"));
			spNotification.put("LOG_RELATED_MSG_SEQ_NO", orderIndex);

			if (errorCode.equals(ErrorConstants._0000_errorCode))
				return ServiceExecuter.execute(spNotification);
			else
				return ServiceExecuter.executeInNewTx(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	public static void insertLog(String msgIdOid, FopOrder fopOrder, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			FopOrderLog fLog = new FopOrderLog();
			fLog.setAcceptMsgIdOid(fopOrder.getMsgIdOid());
			fLog.setAddDefCodeOid(fopOrder.getAddDefCodeOid());
			fLog.setErrorCodeOid(fopOrder.getErrorCodeOid());
			fLog.setFopMsgType(fopOrder.getFopMsgType());
			fLog.setIsinMicOid(fopOrder.getIsinMicOid());
			fLog.setLatestExpiryDate(fopOrder.getLatestExpiryDate());
			fLog.setMemberPriority(fopOrder.getMemberPriority());
			fLog.setMsgIdOid(msgIdOid);
			fLog.setOpStat(opStat);
			fLog.setOrderSeqNo(fopOrder.getOrderSeqNo());
			fLog.setPieceTransfer(fopOrder.getPieceTransfer());
			fLog.setPurchasingCost(fopOrder.getPurchasingCost());
			fLog.setPurchasingDate(fopOrder.getPurchasingDate());
			fLog.setRcvInvAccOid(fopOrder.getRcvInvAccOid());
			fLog.setRcvInvSubAccOid(fopOrder.getRcvInvSubAccOid());
			fLog.setRcvMbrIdOid(fopOrder.getRcvMbrIdOid());
			fLog.setSdrInvAccOid(fopOrder.getSdrInvAccOid());
			fLog.setSdrInvRef(fopOrder.getSdrInvRef());
			fLog.setSdrInvSubAccOid(fopOrder.getSdrInvSubAccOid());
			fLog.setSdrInvTaxNo(fopOrder.getSdrInvTaxNo());
			fLog.setSdrMbrIdOid(fopOrder.getSdrMbrIdOid());
			fLog.setValorDate(fopOrder.getValorDate());
			fLog.setTaxRate(fopOrder.getTaxRate());
			fLog.setTradeDate(fopOrder.getTradeDate());
			fLog.setTransferAmount(fopOrder.getTransferAmount());
			fLog.setFopMsgRef(fopOrder.getFopMsgRef());
			fLog.setAcceptMsgIdOid("");
			fLog.setPlaceOfSettlExt(fopOrder.getPlaceOfSettlExt());
			fLog.setFop95P(fopOrder.getFop95P());
			fLog.setFop97A(fopOrder.getFop97A());
			fLog.setIntExtFlag(fopOrder.getIntExtFlag());
			fLog.setTlrnFlag(fopOrder.getTlrnFlag());
			fLog.setCurrCodeOid(fopOrder.getCurrCodeOid());
			fLog.setExpl(fopOrder.getErrorCodeOid());
			fLog.setSveDtlOid(fopOrder.getSveDtlOid());
			session.save(fLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static String call_ACCOUNT_GET_MBRID_ACCNO(String mbrId, String accNo) throws KSPException {
		String accNoOid = "";
		SP mbrAccNoSp = new SP();
		mbrAccNoSp.put("MEMBER_ID", mbrId);
		mbrAccNoSp.put("ACC_NO", accNo);
		mbrAccNoSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		mbrAccNoSp = ServiceExecuter.execute(mbrAccNoSp);
		accNoOid = mbrAccNoSp.isEmpty() ? "" : mbrAccNoSp.getAsString("ACC_OID");
		return accNoOid;
	}

	/**
	 * CSV logu atan metot COMMON_LOG_CSV_OPERATIONS servisini çağırır. MESSAGE_OID, MSG_SEQ_NO, CSV_ROW, ERROR_CODE
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param csvRow
	 * @param errorCode
	 */
	public static void createCSVLog(String msgOid, String msgSeqNo, String csvRow, String errorCode, boolean bNewTx) throws KSPException {
		MessageDetailUtil.createMessageDetail(msgOid, msgSeqNo, csvRow, errorCode, bNewTx);
	}

	public static SP call_ACCOUNT_GET_INVESTOR_BY_ACC_OID(String csdAccIdOid) throws KSPException {
		SP spAcc = new SP();
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
		spAcc.put("ACC_OID", csdAccIdOid);
		return ServiceExecuter.execute(spAcc);
	}



	public static String call_ACCOUNT_GET_MBR_ACCNO(String mbrId, String accOid) throws KSPException {
		SP mbrAccNoSp = new SP();
		mbrAccNoSp.put("MEMBER_ID", mbrId);
		mbrAccNoSp.put("ACC_OID", accOid);
		mbrAccNoSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		mbrAccNoSp = ServiceExecuter.execute(mbrAccNoSp);
		return mbrAccNoSp.getAsString("ACC_NO");
	}

	public static String call_ACCOUNT_GET_MBR_ACCNO(String accOid) throws KSPException {
		SP mbrAccNoSp = new SP();
		mbrAccNoSp.put("OID", accOid);
		mbrAccNoSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		mbrAccNoSp = ServiceExecuter.execute(mbrAccNoSp);
		return mbrAccNoSp.getAsString("ACC_NO");
	}

	/**
	 * Transfer detayının öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @param messageId,orderNo
	 * @return SecTransEntry
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	public static MsgOrderTaxInfos getMsgOrderTaxInfos(String messageId, int orderNo) throws KSPException {
		MsgOrderTaxInfos msgOrderTaxInfos = new MsgOrderTaxInfos();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<MsgOrderTaxInfos> query = session
			        .createQuery("select sc from MsgOrderTaxInfos as sc, Message as ms where sc.msgIdOid=ms.objid and ms.messageId=:messageId and  sc.msgSeqNo=:orderno ");
			query.setParameter("messageId", messageId);
			query.setParameter("orderno", new BigDecimal(orderNo));
			query.setMaxResults(1);
			List<MsgOrderTaxInfos> list = query.list();
			if (!list.isEmpty()) {
				msgOrderTaxInfos = list.get(0);
				if (msgOrderTaxInfos != null) {
					return msgOrderTaxInfos;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return msgOrderTaxInfos;
	}

	public static String getDefinedUserCode(String userCodeOid) throws KSPException {
		SP userSP = new SP();
		userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		userSP.put("USER_OID", userCodeOid);
		userSP = ServiceExecuter.execute(userSP);
		if (!userSP.existsKey("USER_OID")) {
			throw new KSPException(ErrorConstants.TM162_errorCode, "Kullanıcı kodu tanımlı olmalıdır.");
		}
		return userSP.getAsString("USERCODE");
	}

	/**
	 * Althesap kodunu oid ile bulmak için kulanılan servis.
	 * 
	 * @param subAccountOid
	 * @return
	 * @throws KSPException
	 */
	public static SP call_GET_SUBACCOUNT_SERVICE_BY_OID(String subAccountOid) throws KSPException {
		SP subAccountSP = new SP();
		SP subAccountOutSP;
		subAccountSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		subAccountSP.put("subAccOid", subAccountOid);

		subAccountOutSP = ServiceExecuter.execute(subAccountSP);

		if (subAccountOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.TM44_errorCode, "Alt hesap türü tanımlı değil.");
		}
		return subAccountOutSP;
	}

	/**
	 * calss ACCOUNT_VALIDATE_ACCOUNT service OR46 Hesap Geçerlilik kontrolu.
	 * 
	 * @throws KSPException
	 */
	public static SP validateAccount(String memberId, String accNo, String micCode, String userType, String msgType, String msgFunction,
	        String senderOrReceiver, MKKDateTime date) throws KSPException {
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
		accountSP.put("MEMBER_ID", memberId);
		accountSP.put("ACC_NO", accNo);
		accountSP.put("MIC_CODE", micCode);
		accountSP.put("USER_TYPE", userType);
		accountSP.put("MSG_TYPE", msgType);
		accountSP.put("MSG_FUNCTION", msgFunction);
		accountSP.put("SEND_OR_RECEIVE", senderOrReceiver);
		if (null != date)
			accountSP.put("DATE", date.toString());

		return ServiceExecuter.execute(accountSP);

	}

	// Instruction ID generator
	public static String getTalimatID() throws KSPException {
		try {
			String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
			return talimatId;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Verilen talimat koduna karşılık oid'yi döner.
	 * 
	 * @param instCode
	 * @return
	 * @throws KSPException
	 */
	public static SP call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(String instCode) throws KSPException {
		SP instructionCodeSP = new SP();
		SP instructionCodeOutSP;
		instructionCodeSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instructionCodeSP.put("MKK_INST_CODE", instCode);

		instructionCodeOutSP = ServiceExecuter.execute(instructionCodeSP);

		if (instructionCodeOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.TM258_errorCode, "instcode+ ile tanımlı talimat tipi tanımlı değil.");
		}
		return instructionCodeOutSP;
	}

	/**
	 * Althesap kodunu bulmak için kullanılan servis.
	 * 
	 * @param subAccountCode
	 * @return
	 * @throws KSPException
	 */
	public static SP call_GET_SUBACCOUNT_SERVICE_BY_CODE(String subAccountCode) throws KSPException {
		SP subAccountSP = new SP();
		SP subAccountOutSP;
		subAccountSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccountSP.put("subAccCode", subAccountCode);

		subAccountOutSP = ServiceExecuter.execute(subAccountSP);

		if (subAccountOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.Y001_errorCode, subAccountCode + " kodu ile tanımlı alt hesap türü bulunamadı.");
		}
		return subAccountOutSP;
	}

	// SERVICE_MAKE_FOP_ORDER_NOTIFICATION: MAKE_FOP_ORDER_NOTIFICATION
	@MksService(serviceName = MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION)
	public static SP makeFopOrderNotification(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		String taxr = "";
		String valu = "";
		String book = "";
		String trsn = "";
		String createdNotifOid = "";

		try {

			SP notifSP = new SP();
			spin.put("SENDER_REFERENCE_SW", KSPConstants.MKK_CODE + FopUtil.getNewRef(KSPConstants.MKK_SWIFT_SEND_REF));
			notifSP.putAll(spin);

			session = HibernateUtil.getSession();

			if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT548_REJECT)
			        || spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT548_CANCEL_REJECT)
			        || spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT548_REJECT_SVE)
			        || spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT548_CANCEL_REJECT_SVE)) {
				makeMT548REJTNotif(notifSP, spin.getAsString("FOP_ORDER_OID"));
			}
			else {
				FopOrder fo = (FopOrder) session.get(FopOrder.class, spin.getAsString("FOP_ORDER_OID"));

				String sdrMemberId = ((Member) session.get(Member.class, fo.getSdrMbrIdOid())).getMbrId();
				String rcvMemberId = ((Member) session.get(Member.class, fo.getRcvMbrIdOid())).getMbrId();

				String sdrMbrAccNo = "";
				String rcvMbrAccNo = "";
				if (StringUtils.isNotBlank(fo.getSdrInvAccOid()))
					sdrMbrAccNo = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
					        .put("OID", fo.getSdrInvAccOid())).getAsString("ACC_NO");

				if (null != fo.getRcvInvAccOid())
					rcvMbrAccNo = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT).put("OID", fo.getRcvInvAccOid()))
					        .getAsString("ACC_NO");

				String isin = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_ISIN).put("ISIN_MIC_OID", fo.getIsinMicOid()))
				        .getAsString("ISIN");
				String secClassCode = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS).put("ISIN", isin))
				        .getAsString("SEC_CLASS_CODE");
				String addDefCode = ServiceExecuter
				        .execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF).put("ADD_DEF_OID", fo.getAddDefCodeOid()))
				        .getAsString("ADD_DEF_CODE");

				notifSP.put("FOP_MSG_ID", ((Message) session.get(Message.class, fo.getMsgIdOid())).getMessageId());
				notifSP.put("FOP_CANCEL_MSG_ID",
				        fo.getCancMsgIdOid() == null ? "" : ((Message) session.get(Message.class, fo.getCancMsgIdOid())).getMessageId());
				notifSP.put("FOP_ADD_DEF_CODE", addDefCode);
				notifSP.put("FOP_ERROR_CODE",
				        fo.getErrorCodeOid() != null ? CacheHelper.getCacheByOid(fo.getErrorCodeOid(), ErrorCode.class).getErrorCode() : "");
				notifSP.put("FOP_MSG_REF", fo.getFopMsgRef());
				notifSP.put("FOP_MSG_TYPE", fo.getFopMsgType());
				notifSP.put("FOP_TYPE", fo.getFopType());
				notifSP.put("FOP_ISIN", isin);
				notifSP.put("FOP_LATEST_EXPIRY_DATE", fo.getLatestExpiryDate() != null
				        ? FopUtil.formatDateAsyyyy_mm_dd(MKKDateTimeUtil.formatAsMKKDate(fo.getLatestExpiryDate()))
				        : "");
				notifSP.put("FOP_MEMBER_PRIORITY", fo.getMemberPriority());
				notifSP.put("FOP_MSG_CHANNEL", fo.getMsgChannel());
				notifSP.put("FOP_OBJID", fo.getObjid());
				notifSP.put("FOP_ORDER_SEQ_NO", fo.getOrderSeqNo());
				notifSP.put("FOP_PIECE_TRANSFER", fo.getPieceTransfer());
				notifSP.put("FOP_RCV_INV_ACC_NO", rcvMbrAccNo);
				notifSP.put("FOP_RCV_INV_SUB_ACC_NO", KSPConstants.SERBEST);
				notifSP.put("FOP_RCV_MBR_ID", rcvMemberId);
				notifSP.put("FOP_REL_MSG_REF", fo.getRelFopMsgRef());
				notifSP.put("FOP_SDR_INV_ACC_NO", sdrMbrAccNo);
				notifSP.put("FOP_SDR_INV_REF", fo.getSdrInvRef());
				notifSP.put("FOP_SDR_INV_SUB_ACC_NO", KSPConstants.SERBEST);
				notifSP.put("FOP_SDR_INV_TAX_NO", fo.getSdrInvTaxNo());
				notifSP.put("FOP_SDR_MBR_ID", sdrMemberId);
				notifSP.put("FOP_SETTLEMENT_DATE",
				        fo.getValorDate() != null ? FopUtil.formatDateAsyyyy_mm_dd(MKKDateTimeUtil.formatAsMKKDate(fo.getValorDate())) : "");
				notifSP.put("FOP_TRADE_DATE",
				        fo.getTradeDate() != null ? FopUtil.formatDateAsyyyy_mm_dd(MKKDateTimeUtil.formatAsMKKDate(fo.getTradeDate())) : "");
				notifSP.put("FOP_TRANSFER_AMOUNT", fo.getTransferAmount());
				notifSP.put("FOP_UNMATCHED_NOTIF", String.valueOf(fo.getUnmatchedNotif()));
				notifSP.put("SEC_CLASS_CODE", secClassCode);
				notifSP.put("PURPOSE", spin.getAsString("PURPOSE"));
				notifSP.put("TYPE", spin.existsAndNotBlank("MSG_TYPE") ? spin.getAsString("MSG_TYPE") : KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
				notifSP.put("MSG_FUNCTION_OID",
				        ServiceExecuter
				                .execute(new SP().setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC_FROM_DB).put("MSG_FUNC",
				                        spin.getAsString("PURPOSE")))
				                .put("MSG_TYPE_CODE", notifSP.getAsString("TYPE")).getAsString("MSG_FUNC_LIST", 0, "MSG_FUNC_OID"));
				notifSP.put("MSG_SDR_BIC", CacheUtil.getGeneralParamByKeyCode("MKK_BIC_CODE", KSPConstants.MKK_BIC_CODE).getKeyValue());
				notifSP.put("FOP_PREPARATION_DATE", FopUtil.formatDateAsyyyy_mm_dd(spin.getAsString("PREPARATION_DATE")));
				notifSP.put("RELATED_MSG_REF", fo.getFopMsgRef());
				if (spin.existsKey("MSG_REF"))
					notifSP.put("FOP_MSG_REF", spin.getAsString("MSG_REF"));

				taxr = fo.getTaxRate() != null ? fo.getTaxRate().toString() : "";
				valu = fo.getPurchasingDate() != null ? MKKDateTimeUtil.formatAsMKKDate(fo.getPurchasingDate()) : "";
				book = fo.getPurchasingCost() != null ? fo.getPurchasingCost().toString() : "";
				trsn = fo.getTransferReason();

				spin.put("PAYMENT_TYPE", KSPConstants.PAYMENT_TYPE_FREE);

				if (StringUtils.equals(fo.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER))
					spin.put("SENDER_RECEIVER", KSPConstants.XML_MSG_FUNCTION_RECE);
				else
					spin.put("SENDER_RECEIVER", KSPConstants.XML_MSG_FUNCTION_DELI);

				if (spin.existsKey("RECEIVER_BIC"))
					notifSP.put("RECEIVER_BIC", spin.getAsString("RECEIVER_BIC"));

				String mvmntType = "";
				String notifMbrOid = "";
				String notifOppMbrOid = "";
				if (StringUtils.equals(fo.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER)) {
					notifMbrOid = fo.getSdrMbrIdOid();
					notifOppMbrOid = fo.getRcvMbrIdOid();
				}
				else {
					notifMbrOid = fo.getRcvMbrIdOid();
					notifOppMbrOid = fo.getSdrMbrIdOid();
				}

				String bicCode = FopUtil.getMbrBicCode(notifMbrOid, KSPConstants.BIC_CODE_CENTER);
				String oppBicCode = FopUtil.getMbrBicCode(notifOppMbrOid, KSPConstants.BIC_CODE_CENTER);

				spin.put("FOP_MT540_MEMBER_ID", bicCode);
				spin.put("FOP_MT542_MEMBER_ID", bicCode);
				notifSP.put("RECEIVER_BIC", bicCode);

				if (!spin.existsKey("FOP_MT548_MEMBER_ID")) {
					notifSP.put("FOP_MT548_MEMBER_ID", bicCode);
				}
				else {
					notifSP.put("FOP_MT548_MEMBER_ID", spin.getAsString("FOP_MT548_MEMBER_ID"));
				}

				if (!spin.existsKey("FOP_MT578_MEMBER_ID")) {
					notifSP.put("RECEIVER_BIC", oppBicCode);
					notifSP.put("FOP_MT578_MEMBER_ID", oppBicCode);
				}
				else {
					notifSP.put("FOP_MT578_MEMBER_ID", spin.getAsString("FOP_MT578_MEMBER_ID"));
				}
				if (!spin.existsKey("FOP_MT546_MEMBER_ID")) {
					notifSP.put("FOP_MT546_MEMBER_ID", bicCode);
				}
				else {
					notifSP.put("FOP_MT546_MEMBER_ID", spin.getAsString("FOP_MT546_MEMBER_ID"));
				}

				if (!spin.existsKey("FOP_MT544_MEMBER_ID")) {
					notifSP.put("FOP_MT544_MEMBER_ID", oppBicCode);
					notifSP.put("RECEIVER_BIC", oppBicCode);
				}
				else {
					notifSP.put("FOP_MT544_MEMBER_ID", spin.getAsString("FOP_MT544_MEMBER_ID"));
				}

				String cdtDbt = "";
				if (KSPConstants.FOP_MSG_TYPE_BUYER.equals(fo.getFopMsgType()))
					cdtDbt = "CRDT";
				else if (KSPConstants.FOP_MSG_TYPE_SELLER.equals(fo.getFopMsgType()))
					cdtDbt = "DBIT";
				if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT540_NEW)) {
					mvmntType = "RECE";
					cdtDbt = "CRDT";
				}
				else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT542_NEW)
				        || spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT542_NEW_SVE)) {
					mvmntType = "DELI";
					cdtDbt = "DBIT";
				}
				else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT544SETTLE)) {
					mvmntType = "RECE";
					cdtDbt = "CRDT";
				}
				else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT546SETTLE)) {
					notifSP.remove("FOP_MEMBER_PRIORITY");
					FopMatchedOrder fmo = getFopMatchedOrder(fo.getObjid());
					Instruction instruction = (Instruction) session.get(Instruction.class, fmo.getInstructionOid());
					notifSP.put("FOP_MEMBER_PRIORITY", instruction.getPriority());
					mvmntType = "DELI";
					cdtDbt = "DBIT";
				}
				else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT578_ALLEGEMENT)
				        || spin.getAsString("PURPOSE").equals(FopConstants.PURPOSE_MT578_ALLEGEMENT_SVE)) {
					notifSP.put("FOP_MT578_MEMBER_ID", notifSP.getAsString("FOP_MT578_MEMBER_ID"));
					mvmntType = fo.getFopMsgType().equals(KSPConstants.FOP_MSG_TYPE_SELLER) ? "DELI" : "RECE";
					if (StringUtils.equals(fo.getMsgChannel(), String.valueOf(BaseConstants.CHANNEL_SCREEN))) {

						if (null != fo.getTransferReason() && FopUtil.isTransReasonOdunc(fo.getTransferReason())) {
							if (fo.getFopMsgType().equals(KSPConstants.FOP_MSG_TYPE_SELLER))
								notifSP.put("TAKAS_TALIMAT_KODU", "SECL");
							else
								notifSP.put("TAKAS_TALIMAT_KODU", "SECB");
						}
						else
							notifSP.put("TAKAS_TALIMAT_KODU", "TRAD");
					}
					else
						notifSP.put("TAKAS_TALIMAT_KODU", fo.getTransferReason());
				}
				else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT548_MATCH)
				        || spin.getAsString("PURPOSE").equals(FopConstants.PURPOSE_MT548_MATCH_SVE)) {
					notifSP.put("RELATED_MSG_REF", spin.getAsString("RELATED_MSG_REF"));
					notifSP.put("OP_CODE", KSPConstants.MATCHED_OP_CODE);
					notifSP.put("STATUS_CODE", KSPConstants.MATCHED_STATUS_CODE);
					notifSP.put("REASON", "");
					notifSP.put("REASON_DESC", "");
					notifSP.put("MTCHG_STS", "");
					notifSP.put("MTCHD", "");
					notifSP.put("NO_SPCFD_RSN", "NORE");

				}
				else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT548_UNMATCH)
				        || spin.getAsString("PURPOSE").equals(FopConstants.PURPOSE_MT548_UNMATCH_SVE)) {
					notifSP.put("RELATED_MSG_REF", spin.existsKey("RELATED_MSG_REF") ? spin.getAsString("RELATED_MSG_REF") : "");
					notifSP.put("OP_CODE", KSPConstants.UNMATCHED_OP_CODE);
					notifSP.put("STATUS_CODE", KSPConstants.MATCHED_STATUS_CODE);
					notifSP.put("REASON", KSPConstants.REASON_CODE_UNMATCHED);
					notifSP.put("REASON_DESC", "");
					notifSP.put("MTCHG_STS", "");
					notifSP.put("UMTCHD", "");

					if (notifSP.existsAndNotEmpty("FOP_TYPE_FOR_REASON_CODE")
					        && notifSP.getAsString("FOP_TYPE_FOR_REASON_CODE").equals(KSPConstants.FOP_TYPE_MATCH))
						notifSP.put("REASON_CODE", spin.existsAndNotEmpty("REASON_FOR_CHANGE") ? spin.getAsString("REASON_FOR_CHANGE") : "CPCA");
					else
						notifSP.put("REASON_CODE", spin.existsAndNotEmpty("REASON_FOR_CHANGE") ? spin.getAsString("REASON_FOR_CHANGE") : "CMIS");

				}
				else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT548_CANCEL)
				        || spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT548_CANCEL_SVE)) {
					notifSP.put("PRCG_STS", "");
					notifSP.put("CANC", "");
					notifSP.put("NO_SPCFD_RSN", "NORE");
				}
				else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT548_SETT_CANCEL)) {
					notifSP.put("STTLM_STS", "");
					notifSP.put("FLNG", "");
					notifSP.put("REASON_CODE", "PENF");
					notifSP.put("REASON_DESC", "Talimat son gerçekleşme zamanı geçmiştir.");
				}
				else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT545SETTLE_SVE)) {
					mvmntType = "RECE";
				}
				else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT547SETTLE_SVE)) {
					mvmntType = "DELI";
				}

				notifSP.put("MVMNT_TYPE", mvmntType);
				notifSP.put("CDT_DBT", cdtDbt);
				notifSP.put("PARTIAL", fo.getPieceTransfer().equals("Y") ? "1" : "0");
				notifSP.put("PMT", "FREE");

				if (notifSP.existsAndNotBlank("FOP_TRADE_DATE"))
					notifSP.put("TRADE_DATE", notifSP.getAsString("FOP_TRADE_DATE"));

				notifSP.put("SETT_DATE", notifSP.getAsString("FOP_SETTLEMENT_DATE"));
				notifSP.put("ISIN", isin);
				notifSP.put("SCTIES_TX_TP", fo.getSwiftTransType());
				notifSP.put("AMOUNT", fo.getTransferAmount());

				String rcvMemberIdBic = FopUtil.getMbrBicCode(fo.getRcvMbrIdOid(), KSPConstants.BIC_CODE_BRANCH);
				String sdrMemberIdBic = FopUtil.getMbrBicCode(fo.getSdrMbrIdOid(), KSPConstants.BIC_CODE_BRANCH);

				notifSP.put("RCV_MBR", rcvMemberIdBic.equals("") ? rcvMemberId : rcvMemberIdBic);
				notifSP.put("RCV_ACC", rcvMbrAccNo);
				notifSP.put("SDR_MBR", sdrMemberIdBic.equals("") ? sdrMemberId : sdrMemberIdBic);
				notifSP.put("AMT", "TRY0");
				
				String mkkCodeOid = null;
				SP mkkCodeOidSP = FopUtil.call_ACCOUNT_GET_MEMBER(KSPConstants.MKK_CODE, "");
				if (mkkCodeOidSP.existsKey("MBR_OID"))
					mkkCodeOid = mkkCodeOidSP.getAsString("MBR_OID");
				notifSP.put("DEPOSITORY", FopUtil.getMbrBicCode(mkkCodeOid, KSPConstants.BIC_CODE_CENTER));

				if (StringUtils.isNotBlank(sdrMbrAccNo))
					notifSP.put("SDR_ACC", sdrMbrAccNo);

				if (KSPConstants.FOP_MSG_TYPE_BUYER.equals(fo.getFopMsgType()))
					notifSP.put("MSG_SDR_ACC", rcvMbrAccNo);
				else if (KSPConstants.FOP_MSG_TYPE_SELLER.equals(fo.getFopMsgType()))
					notifSP.put("MSG_SDR_ACC", sdrMbrAccNo);

				if (notifSP.existsAndNotBlank("FOP_SDR_INV_REF"))
					notifSP.put("PROC", notifSP.getAsString("FOP_SDR_INV_REF"));

				if (notifSP.existsAndNotBlank("FOP_SDR_INV_TAX_NO"))
					notifSP.put("TAX_ID", notifSP.getAsString("FOP_SDR_INV_TAX_NO"));

				notifSP.put("TAXR", taxr);
				notifSP.put("VALU", valu);
				notifSP.put("BOOK", book);
				notifSP.put("EKTRN", addDefCode);
				notifSP.put("EKTN", addDefCode);
				notifSP.put("TRSN", trsn);
				notifSP.put("PRIO", notifSP.getAsString("FOP_MEMBER_PRIORITY"));

				if (spin.existsKey("TRANS_DATE"))
					notifSP.put("FCTV_SETT_DATE", FopUtil.formatDateAsyyyy_mm_dd(spin.getAsString("TRANS_DATE")));

				String fopNotifRef = getNewRef(KSPConstants.MKK_SWIFT_SEND_REF);

				notifSP.put("MKK_SEND_REF", fopNotifRef);
				notifSP.put("SWIFT_PROCESS_REF", fo.getSwiftProcessRef());

				String msgType = notifSP.getAsString("PURPOSE").substring(2, 5);
				notifSP.put("PURPOSE_MSG_TYPE", msgType);
				if (msgType.equals(KSPConstants.MSG_TYPE_544))
					notifSP.put("MSG_RCV_BIC", notifSP.getAsString("FOP_MT544_MEMBER_ID"));
				else if (msgType.equals(KSPConstants.MSG_TYPE_546))
					notifSP.put("MSG_RCV_BIC", notifSP.getAsString("FOP_MT546_MEMBER_ID"));
				else if (msgType.equals(KSPConstants.MSG_TYPE_548))
					notifSP.put("MSG_RCV_BIC", notifSP.getAsString("FOP_MT548_MEMBER_ID"));
				else if (msgType.equals(KSPConstants.MSG_TYPE_578))
					notifSP.put("MSG_RCV_BIC", notifSP.getAsString("FOP_MT578_MEMBER_ID"));
				else if (msgType.equals(KSPConstants.MSG_TYPE_545))
					notifSP.put("MSG_RCV_BIC", notifSP.getAsString("FOP_MT545_MEMBER_ID"));
				else if (msgType.equals(KSPConstants.MSG_TYPE_547))
					notifSP.put("MSG_RCV_BIC", notifSP.getAsString("FOP_MT547_MEMBER_ID"));

				notifSP.put("EXPL", fo.getExpl());
				notifSP.put("TLRN_FLAG", fo.getTlrnFlag());
				// SVE sartli virman notif parametreleri.
				if (spin.existsKey("SVE_NOTIF") && fo.getSveDtlOid() != null) {
					SVEDetail sveDtl = (SVEDetail) session.get(SVEDetail.class, fo.getSveDtlOid());
					String corrBankMbr = "";
					String emktMbr = "";
					if (sveDtl.getCorrBankMbr() != null)
						corrBankMbr = sveDtl.getCorrBankMbr();
					if (sveDtl.getEmktMbrOid() != null)
						emktMbr = ((Bank) session.get(Bank.class, sveDtl.getEmktMbrOid())).getBankCode();

					String corrBankAcc = "";
					String emktAcc = "";
					if (sveDtl.getCorrBankAcc() != null)
						corrBankAcc = sveDtl.getCorrBankAcc();

					if (sveDtl.getEmktAcc() != null)
						emktAcc = sveDtl.getEmktAcc();
					notifSP.put("CASH_AMOUNT", fo.getCashAmount());
					notifSP.put("CORRBANK_MBR", corrBankMbr);
					notifSP.put("CORRBANK_ACC", corrBankAcc);
					notifSP.put("EMKT_MBR", emktMbr);
					notifSP.put("EMKT_ACC", emktAcc);
					notifSP.put("EMKT_BRNC", sveDtl.getEmktBrncOid() != null
					        ? ((BankBranch) session.get(BankBranch.class, sveDtl.getEmktBrncOid())).getBranchCode()
					        : "");
					notifSP.put("EMKT_DEPO_ID", sveDtl.getEmktDepoId());
				}
				else {
					notifSP.put("CASH_AMOUNT", fo.getCashAmount());
					notifSP.put("CORRBANK_MBR", "");
					notifSP.put("CORRBANK_ACC", "");
					notifSP.put("EMKT_MBR", "");
					notifSP.put("EMKT_ACC", "");
					notifSP.put("EMKT_BRNC", "");
					notifSP.put("EMKT_DEPO_ID", "");
				}

				createdNotifOid = FopUtil.call_NOTIFICATION(notifSP,
				        notifSP.getAsString("ORDER_INDEX"),
				        ErrorConstants._0000_errorCode,
				        KSPConstants.NOTIFY_SUCCESS_MESSAGE).getAsString("OBJID");

				spout.put("NOTIFICATION_OID", createdNotifOid);
				spout.put("MKK_SEND_REF", fopNotifRef);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.INSERT_FOP_ORDERS)
	public static SP insertUpdateFopOrder(SP spin) throws KSPException {

		Session session = null;
		FopOrder fo = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			fo = (FopOrder) (spin.getAsObject("FOP_ORDER"));
			if (fo != null) {
				fo.setMsgChannel(String.valueOf(BaseConstants.CHANNEL_SWIFT));
				fo.setSenderBicCode(spin.getAsString("SWIFTIN_SENDER_BIC"));
				fo.setFopMessageLob(HibernateUtil.stringToClob(spin.getAsString("SWIFTIN_MSG_BODY_MT")));

				session.save(fo);
			}

			session.flush();
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static SP makeFopOrderNotificationExternal(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		SP notifSP = new SP();
		String createdNotifOid = "";
		String mvmntType = "";
		String cdtDbt = "";

		try {

			session = HibernateUtil.getSession();
			notifSP.putAll(spin);

			FopOrder fo = (FopOrder) session.get(FopOrder.class, spin.getAsString("FOP_ORDER_OID"));
			String fopExtAcc_Acc = ((FopExtAcc) session.get(FopExtAcc.class, fo.getAccExtIdOid())).getFopExtAcc();
			String fopExtSubAcc_Acc = ((FopExtSubAcc) session.get(FopExtSubAcc.class, fo.getSubAccExtCodeOid())).getFopExtSubAccCode();
			String isin = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_ISIN).put("ISIN_MIC_OID", fo.getIsinMicOid()))
			        .getAsString("ISIN");

			notifSP.put("PURPOSE", spin.getAsString("PURPOSE"));
			notifSP.put("TYPE", KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
			notifSP.put("MSG_FUNCTION_OID",
			        ServiceExecuter.execute(
			                new SP().setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC).put("MSG_FUNC_CODE", spin.getAsString("PURPOSE")))
			                .getAsString("MSG_FUNC_OID"));
			notifSP.put("MSG_SDR_BIC", CacheUtil.getGeneralParamByKeyCode("MKK_BIC_CODE", KSPConstants.MKK_BIC_CODE).getKeyValue());
			String fopNotifRef = getNewRef(KSPConstants.MKK_SWIFT_SEND_REF);
			notifSP.put("MKK_SEND_REF", fopNotifRef);
			notifSP.put("PREPARATION_DATE", FopUtil.formatDateAsyyyy_mm_dd(spin.getAsString("PREPARATION_DATE")));
			notifSP.put("RELATED_MSG_REF", fo.getFopMsgRef());
			notifSP.put("PARTIAL", fo.getPieceTransfer().equals("Y") ? "1" : "0");
			notifSP.put("PMT", "FREE");
			notifSP.put("ISIN", isin);
			notifSP.put("SCTIES_TX_TP", fo.getSwiftTransType());
			notifSP.put("AMOUNT", fo.getTransferAmount());
			notifSP.put("SDR_SUB_ACC", fo.getFop97A());
			notifSP.put("SDR_SUB_MBR", fo.getFop95P());
			FopExtAcc fopExtAccObj = getFopExtAcc(KSPConstants.MKK_CODE, "", "");
			if (fopExtAccObj == null)
				throw new KSPException(ErrorConstants.KTE64_errorCode);
			notifSP.put("OEKB_MKK_ACC", fopExtAccObj.getFopExtAcc());
			notifSP.put("AMT", "TRY0");

			fopExtAccObj = getFopExtAcc(fo.getPlaceOfSettlExt(), "", "");
			if (fopExtAccObj == null)
				throw new KSPException(ErrorConstants.KTE64_errorCode);

			notifSP.put("PLC_OF_STTLM", fopExtAccObj.getPlaceOfSettlBic());
			notifSP.put("TAKAS_TARIHI", FopUtil.formatDateAsyyyy_mm_dd(spin.getAsString("TAKAS_TARIHI")));
			notifSP.put("ISLEM_TARIHI", FopUtil.formatDateAsyyyy_mm_dd(spin.getAsString("ISLEM_TARIHI")));

			if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT540NEWM_EXT)) {
				notifSP.put("FOP_MT540_MEMBER_ID", spin.getAsString("FOP_MT540_MEMBER_ID"));
				mvmntType = "RECE";
				cdtDbt = "CRDT";
			}
			else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT542NEWM_EXT)) {
				notifSP.put("FOP_MT542_MEMBER_ID", spin.getAsString("FOP_MT542_MEMBER_ID"));
				mvmntType = "DELI";
				cdtDbt = "DBIT";
			}
			else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT540CANC_EXT)) {
				notifSP.put("FOP_MT540_MEMBER_ID", spin.getAsString("FOP_MT540_MEMBER_ID"));
				mvmntType = "RECE";
				cdtDbt = "CRDT";
				notifSP.put("RELATED_MSG_REF", fo.getFopMsgRef());
			}
			else if (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT542CANC_EXT)) {
				notifSP.put("FOP_MT542_MEMBER_ID", spin.getAsString("FOP_MT542_MEMBER_ID"));
				mvmntType = "DELI";
				cdtDbt = "DBIT";
				notifSP.put("RELATED_MSG_REF", fo.getFopMsgRef());
			}

			notifSP.put("MVMNT_TYPE", mvmntType);
			notifSP.put("CDT_DBT", cdtDbt);
			notifSP.put("SWIFT_PROCESS_REF", fo.getSwiftProcessRef());
			String msgType = notifSP.getAsString("PURPOSE").substring(2, 5);
			notifSP.put("PURPOSE_MSG_TYPE", msgType);

			if (msgType.equals(KSPConstants.MSG_TYPE_540)) {
				notifSP.put("MSG_RCV_BIC", notifSP.getAsString("FOP_MT540_MEMBER_ID"));
				notifSP.put("RCV_MBR", fopExtSubAcc_Acc);
				notifSP.put("RCV_ACC", fopExtSubAcc_Acc);
				notifSP.put("SDR_MBR", fopExtAcc_Acc);
				notifSP.put("SDR_ACC", fopExtAcc_Acc);
				notifSP.put("MT540_GONDEREN_UYE_BIC", StringUtils.isNotEmpty(fopExtAcc_Acc) ? getMemberBicCodeForSwift(fopExtAcc_Acc) : "");

			}
			else if (msgType.equals(KSPConstants.MSG_TYPE_542)) {
				notifSP.put("MSG_RCV_BIC", notifSP.getAsString("FOP_MT542_MEMBER_ID"));
				notifSP.put("RCV_MBR", fopExtAcc_Acc);
				notifSP.put("RCV_ACC", fopExtAcc_Acc);
				notifSP.put("SDR_MBR", fopExtSubAcc_Acc);
				notifSP.put("SDR_ACC", fopExtSubAcc_Acc);
				notifSP.put("MT542_ALAN_UYE_BIC", StringUtils.isNotEmpty(fopExtAcc_Acc) ? FopUtil.getMemberBicCodeForSwift(fopExtAcc_Acc) : "");
			}

			createdNotifOid = FopUtil.call_NOTIFICATION(notifSP,
			        notifSP.getAsString("ORDER_INDEX"),
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE).getAsString("OBJID");

			spout.put("NOTIFICATION_OID", createdNotifOid);
			spout.put("MKK_SEND_REF", fopNotifRef);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static String getNewRef(String sequenceName) throws KSPException {
		String newRef = "";
		try {
			newRef = HibernateUtil.sequenceGenerator(sequenceName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return newRef;
	}

	public static BigDecimal getFopExtAccBalanceDailyRecordCount(String isin) throws KSPException {

		BigDecimal recordCount = new BigDecimal("0");

		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select max(feb.orderNo) from FopExtAccBalance feb where feb.messageDate = :messageDate and feb.isin = :isin ";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("messageDate", new MKKDateTime().getDateTime());
			query.setParameter("isin", isin);
			List list = query.list();

			recordCount = list.get(0) == null ? recordCount : new BigDecimal(list.get(0).toString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return recordCount;
	}

	public static String getMbrBicCode(String mbrIdOid, String cbFlag) throws KSPException {
		String bicCode = "";
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.bicCode from MbrBicCode bic where bic.mbrIdOid = :mbrIdOid ";
			if (StringUtils.isNotBlank(cbFlag))
				hqlForMbrBicCode = hqlForMbrBicCode + "and bic.cbFlag = :cbFlag";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("mbrIdOid", mbrIdOid);
			if (StringUtils.isNotBlank(cbFlag))
				query.setParameter("cbFlag", cbFlag);
			List list = query.list();
			if (!list.isEmpty())
				bicCode = (String) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return bicCode;
	}

	public static boolean isBicCodeConsistentWithMbrId(String mbrIdOid, String bicCode) throws KSPException {
		boolean consistent = false;
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.bicCode from MbrBicCode bic where bic.mbrIdOid = :mbrIdOid " +
			        "and bic.bicCode=:bicCode";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("bicCode", bicCode);
			List list = query.list();
			if (!list.isEmpty())
				consistent = true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return consistent;
	}

	public static FopNotifParam findFopNotifParam(String mbrIdOid) throws KSPException {
		FopNotifParam fnp = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fnp from FopNotifParam fnp where fnp.mbrIdOid=:mbrIdOid ");
			query.setParameter("mbrIdOid", mbrIdOid);
			List list = query.list();
			if (!list.isEmpty())
				fnp = (FopNotifParam) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return fnp;
	}

	@SuppressWarnings("unchecked")
	private static final List<Map<String, Object>> getFopMatchedOrdersForNotification(int maxCount) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT FMO.OBJID, FMO.FOP_ORDER_OID, FMO.MATCHED_FOP_ORDER_OID, MAX (TRANS.TRANSACTION_DATE) ");
			queryBuilder.append("  FROM FOP_MATCHED_ORDERS FMO, ");
			queryBuilder.append("       FOP_ORDERS         FO, ");
			queryBuilder.append("       INSTRUCTIONS       INST, ");
			queryBuilder.append("       TRANSACTIONS       TRANS ");
			queryBuilder.append(" WHERE FO.OBJID 			= FMO.FOP_ORDER_OID ");
			queryBuilder.append("   AND INST.OBJID 			= FMO.INST_OID ");
			queryBuilder.append("   AND TRANS.INST_OID 		= INST.OBJID ");
			queryBuilder.append("   AND FMO.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND FO.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND INST.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND TRANS.RECORD_STATUS = 'A' ");
			queryBuilder.append("   AND FMO.SETTLED_NOTIF 	= :settledNotif ");
			queryBuilder.append("   AND FMO.OP_TYPE 		= :opType ");
			queryBuilder.append("   AND FO.IE_FLAG 			= :intExtFlag ");
			queryBuilder.append("   AND INST.INST_STAT 		= :instStat ");
			queryBuilder.append("GROUP BY FMO.OBJID, FMO.FOP_ORDER_OID, FMO.MATCHED_FOP_ORDER_OID ");

			Query<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter("settledNotif", KSPConstants.FOP_SETTLED_NOTIF_00);
			query.setParameter("opType", KSPConstants.FOP_OPTYPE_AKTIF);
			query.setParameter("intExtFlag", KSPConstants.FOP_INTERNAL_FLAG);
			query.setParameter("instStat", KSPConstants.GERCEKLESTI);
			query.setMaxResults(maxCount);

			Map<String, Object> recordMap;
			List<Map<String, Object>> returnList = new ArrayList<>();

			List<Object[]> resutlList = query.list();
			for (Object[] resultSet : resutlList) {
				recordMap = new HashMap<String, Object>();
				recordMap.put(FopConstants.BS80_PARAM_FOP_MATCHED_ORDER_OID, resultSet[0]);
				recordMap.put(FopConstants.BS80_PARAM_FOP_ORDER_OID, resultSet[1]);
				recordMap.put(FopConstants.BS80_PARAM_MATCHED_FOP_ORDER_OID, resultSet[2]);
				recordMap.put(FopConstants.BS80_PARAM_TRANSACTION_DATE, resultSet[3]);

				returnList.add(recordMap);
			}

			return returnList;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}

	@MksService(serviceName = MksServiceEnum.FOP_TRANSFER_NOTIFICATION)
	public SP transferNotification(SP spin) throws KSPException {
		try {
			List<Map<String, Object>> list = getFopMatchedOrdersForNotification(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));
			spin.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			if (list.size() == 0) {
				MkkLogger.log(MkkLevel.INFO, "transferNotification >> Islenecek kayit bulunamadi.");
				return new SP();
			}

			FopOrder fo = null;
			FopOrder fom = null;
			FopOrder foSeller = null;
			FopOrder foBuyer = null;
			int orderIndex = 0;
			boolean hasRequest = false;
			MKKDateTime transDate;
			String fopMatchedOrderOid;
			String createdNotifOid = "";

			List<String> hasRequestFMOList = new ArrayList<>();
			List<String> notHasRequestFMOList = new ArrayList<>();

			// Create Message
			SP message = new SP();
			message.put("RECEIVER", KSPConstants.MKK_CODE);
			message.put("SENDER", KSPConstants.MKK_BATCH_USER);
			message.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
			message.put("XML", "No SmartCard is present");
			message.put("SIGN", "");
			message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			message.put("SENDER_REFERENCE", "");
			message.put("PURPOSE", FopConstants.FOP_PURPOSE_BS80_TRANSFER_NOTIFICATION);
			message.put("VERSION", KSPConstants.VERSION);
			message.put("TYPE", KSPConstants.BATCH_MSG_TYPE);
			message.put("MSG_CHANNEL", String.valueOf(BaseConstants.CHANNEL_INTERNAL));
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.putAll(ServiceExecuter.executeInNewTx(message));
			spin.putAll(message);

			Session session = HibernateUtil.getSession();

			for (Map<String, Object> recordMap : list) {

				fo = (FopOrder) session.get(FopOrder.class, (String) recordMap.get(FopConstants.BS80_PARAM_FOP_ORDER_OID));
				fom = (FopOrder) session.get(FopOrder.class, (String) recordMap.get(FopConstants.BS80_PARAM_MATCHED_FOP_ORDER_OID));
				fopMatchedOrderOid = (String) recordMap.get(FopConstants.BS80_PARAM_FOP_MATCHED_ORDER_OID);
				transDate = new MKKDateTime((Date) recordMap.get(FopConstants.BS80_PARAM_TRANSACTION_DATE));

				if (StringUtils.equals(fo.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_BUYER)) {
					foBuyer = fo;
					foSeller = fom;
				}
				else {
					foBuyer = fom;
					foSeller = fo;
				}

				SP notifSP = new SP();
				notifSP.putAll(spin);
				notifSP.put("ORDER_INDEX", ++orderIndex);
				notifSP.remove("MSG_FUNCTION_OID");
				notifSP.put("TRANS_DATE", transDate.toString());

				hasRequest = false;

				FopNotifParam tempNotifParam = FopUtil.findFopNotifParam(foSeller.getSdrMbrIdOid());
				if (tempNotifParam != null) {
					if (StringUtils.equals(foSeller.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER)
					        && ((StringUtils.equals(tempNotifParam.getMt544mt546(), KSPConstants.FOP_NOTIF_PARAM_YES)
					                && !StringUtils.equals(foSeller.getSdrMbrIdOid(), foSeller.getRcvMbrIdOid())) ||
					                (StringUtils.equals(foSeller.getSdrMbrIdOid(), foSeller.getRcvMbrIdOid())
					                        && StringUtils.equals(tempNotifParam.getMt544mt546insideOp(), KSPConstants.FOP_NOTIF_PARAM_YES)))) {
						notifSP.put("FOP_MT546_MEMBER_ID", FopUtil.getMbrBicCode(foSeller.getSdrMbrIdOid(), KSPConstants.BIC_CODE_CENTER));
						notifSP.put("PURPOSE", FopConstants.FOP_PURPOSE_MT546SETTLE);
						notifSP.put("FOP_ORDER_OID", foSeller.getObjid());
						notifSP.put("GOND_AD_SOYAD_UNVAN", foBuyer.getGondAdSoyadUnvan());
						notifSP.put("GOND_TCKN_VKN_ADRES", foBuyer.getGondTcknVknAdres());
						SP spOut = new SP();
						SP notifSPSend = new SP();
						notifSPSend.putAll(notifSP);
						spOut = FopUtil.makeFopOrderNotification(notifSPSend);
						createdNotifOid = spOut.getAsString("NOTIFICATION_OID");
						hasRequest = true;
						MkkLogger.log(MkkLevel.INFO, "FopUtil_transferNotification SDR1_MEMBER_MT546, FOP_ORDER_OID: " + foSeller.getObjid() + " CREATED_NOTIF_OID: " + createdNotifOid);
					}
				}

				tempNotifParam = FopUtil.findFopNotifParam(foBuyer.getRcvMbrIdOid());
				if (tempNotifParam != null) {
					if (StringUtils.equals(foBuyer.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_BUYER)
					        && ((StringUtils.equals(tempNotifParam.getMt544mt546(), KSPConstants.FOP_NOTIF_PARAM_YES)
					                && !StringUtils.equals(foBuyer.getSdrMbrIdOid(), foBuyer.getRcvMbrIdOid())) ||
					                (StringUtils.equals(foBuyer.getSdrMbrIdOid(), foBuyer.getRcvMbrIdOid())
					                        && StringUtils.equals(tempNotifParam.getMt544mt546insideOp(), KSPConstants.FOP_NOTIF_PARAM_YES)))) {
						notifSP.put("FOP_MT544_MEMBER_ID", FopUtil.getMbrBicCode(foBuyer.getRcvMbrIdOid(), KSPConstants.BIC_CODE_CENTER));
						notifSP.put("PURPOSE", FopConstants.FOP_PURPOSE_MT544SETTLE);
						notifSP.put("FOP_ORDER_OID", foBuyer.getObjid());
						notifSP.put("GOND_AD_SOYAD_UNVAN", foSeller.getGondAdSoyadUnvan());
						notifSP.put("GOND_TCKN_VKN_ADRES", foSeller.getGondTcknVknAdres());

						SP spOut = new SP();
						SP notifSPSend = new SP();
						notifSPSend.putAll(notifSP);
						spOut = FopUtil.makeFopOrderNotification(notifSPSend);
						createdNotifOid = spOut.getAsString("NOTIFICATION_OID");
						hasRequest = true;
						MkkLogger.log(MkkLevel.INFO, "FopUtil_transferNotification SDR2_MEMBER_MT544, FOP_ORDER_OID: " + foBuyer.getObjid() + " CREATED_NOTIF_OID: " + createdNotifOid);
					}
				}

				if (hasRequest)
					hasRequestFMOList.add(fopMatchedOrderOid);
				else
					notHasRequestFMOList.add(fopMatchedOrderOid);

				HibernateUtil.evict(fom);
				HibernateUtil.evict(fo);
			}

			if (hasRequestFMOList.size() > 0) {
				MkkLogger.log(MkkLevel.INFO, "FopUtil_transferNotification [ " + hasRequestFMOList.size() + " ] record updated to 01");
				updateFopMatchedOrderSettledNotif(hasRequestFMOList, KSPConstants.FOP_SETTLED_NOTIF_01);
			}

			if (notHasRequestFMOList.size() > 0) {
				MkkLogger.log(MkkLevel.INFO, "FopUtil_transferNotification [ " + notHasRequestFMOList.size() + " ] record updated to 02");
				updateFopMatchedOrderSettledNotif(notHasRequestFMOList, KSPConstants.FOP_SETTLED_NOTIF_02);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static boolean isRefUsed(String islemReferansi) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session
			        .createQuery("select fo from FopOrder fo where fo.fopMsgRef=:ref and fo.fopType not in (:fopTypeCancelled, :fopTypeRejected) ");
			query.setParameter("ref", islemReferansi);
			query.setParameter("fopTypeCancelled", KSPConstants.FOP_TYPE_CANCEL);
			query.setParameter("fopTypeRejected", KSPConstants.FOP_TYPE_REJECTED);
			if (query.list().size() > 0)
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	public static void updateFopMatchedOrderSettledNotif(List<String> objidList, String settledNotif) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query updateStmt = session.createSQLQuery("update fop_matched_orders set settled_notif = :settledNotif where objid in (:objidList)");
			updateStmt.setParameterList("objidList", objidList);
			updateStmt.setParameter("settledNotif", settledNotif);
			updateStmt.executeUpdate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static boolean isRefUsedInSameDayEntry(String islemReferansi) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session
			        .createQuery("select foe from FopOrderEntry foe where foe.fopMsgRef=:ref and trunc(foe.creationDate)=trunc(:today) ");
			query.setParameter("ref", islemReferansi);
			query.setParameter("today", new MKKDateTime().getDateTime());
			if (query.list().size() > 0)
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	public static boolean controlFopNotifParamEntry(String mbrIdOid, String opStat) throws KSPException {
		boolean result = false;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fopParamEntry from FopNotifParamEntry fopParamEntry " +
			        "where fopParamEntry.mbrIdOid =:mbrIdOid " +
			        "and fopParamEntry.opStat =:opStat ");
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("opStat", opStat);
			List list = query.list();
			if (list.size() > 0) {
				result = true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return result;
	}

	public static SP getExecutedAmountOfInst(String fopOrderOid) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select inst from FopMatchedOrder fmo, Instruction inst " +
			        "where fmo.instructionOid = inst.objid and (fmo.fopOrderOid=:fopOrderOid or fmo.fopMatchedOrderOid=:fopOrderOid) and fmo.opType =:opType ");
			query.setParameter("fopOrderOid", fopOrderOid);
			query.setParameter("opType", KSPConstants.FOP_OPTYPE_AKTIF);
			List list = query.list();
			if (list.size() > 0) {
				Instruction inst = (Instruction) list.get(0);
				if (inst.getRemainder().compareTo(new BigDecimal("0")) == 0)
					spOut.put("EXECUTED", "ALL");
				else if (inst.getAmount().compareTo(inst.getRemainder()) == 0)
					spOut.put("EXECUTED", "NONE");
				else
					spOut.put("EXECUTED", "PARTIAL");
				spOut.put("INST_OID", inst.getObjid());
				spOut.put("EXECUTED_AMOUNT", inst.getAmount().subtract(inst.getRemainder()));
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	public static SecTransEntry getSecTransEntry(String fopOrderOid) throws KSPException {
		SecTransEntry ste = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ste from FopMatchedOrder fmo, SecTransEntry ste " +
			        "where fmo.secTransOid = ste.objid and (fmo.fopOrderOid=:fopOrderOid1 or fmo.fopMatchedOrderOid=:fopOrderOid2) " +
			        "and fmo.opType = :opType");

			query.setParameter("fopOrderOid1", fopOrderOid);
			query.setParameter("fopOrderOid2", fopOrderOid);
			query.setParameter("opType", KSPConstants.FOP_OPTYPE_AKTIF);

			List list = query.list();

			if (list.size() > 0) {
				ste = (SecTransEntry) list.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return ste;
	}

	public static SecTransEntry getSecTransEntryWithFopOrderOid(String fopOrderOid) throws KSPException {

		SecTransEntry ste = null;

		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ste from FopMatchedOrder fmo, SecTransEntry ste " +
			        "where fmo.secTransOid = ste.objid and fmo.fopOrderOid=:fopOrderOid ");

			query.setParameter("fopOrderOid", fopOrderOid);

			List list = query.list();

			if (list.size() > 0) {
				ste = (SecTransEntry) list.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return ste;
	}

	public static FopMatchedOrder getFopMatchedOrder(String fopOrderOid) throws KSPException {

		FopMatchedOrder fmo = null;

		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fmo from FopMatchedOrder fmo " +
			        "where (fmo.fopOrderOid=:fopOrderOid1 or fmo.fopMatchedOrderOid=:fopOrderOid2) and fmo.opType = :opType");

			query.setParameter("fopOrderOid1", fopOrderOid);
			query.setParameter("fopOrderOid2", fopOrderOid);
			query.setParameter("opType", KSPConstants.FOP_OPTYPE_AKTIF);

			List list = query.list();

			if (list.size() > 0) {
				fmo = (FopMatchedOrder) list.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return fmo;
	}

	public static FopMatchedOrder getFopMatchedOrderWithFopOrderOid(String fopOrderOid) throws KSPException {

		FopMatchedOrder fmo = null;

		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fmo from FopMatchedOrder fmo " +
			        "where fmo.fopOrderOid=:fopOrderOid and fmo.opType =:opType");

			query.setParameter("fopOrderOid", fopOrderOid);
			query.setParameter("opType", KSPConstants.FOP_OPTYPE_AKTIF);

			List list = query.list();

			if (list.size() > 0) {
				fmo = (FopMatchedOrder) list.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return fmo;
	}

	/**
	 * Talimat iptal işlemlerini çağırır.
	 * 
	 * @param instructionOid
	 * @param msgIdOid
	 * @param cancelType
	 * @throws KSPException
	 */
	public static void cancelInstruction(String instructionOid, String msgIdOid, String cancelType) throws KSPException {
		SP instructionSP = new SP();
		instructionSP.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
		instructionSP.put("MKK_INST_CANCEL_OID", instructionOid);
		instructionSP.put("MKK_INST_MSG_ID_OID", msgIdOid);
		instructionSP.put("MKK_INST_CANCEL_TYPE", cancelType);
		ServiceExecuter.execute(instructionSP);
	}

	public static FopNotifParam getFopNotifParamForMember(String mbrIdOid) throws KSPException {
		FopNotifParam fnp = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fnp from FopNotifParam fnp " +
			        "where fnp.mbrIdOid=:mbrIdOid ");
			query.setParameter("mbrIdOid", mbrIdOid);
			List list = query.list();
			if (list.size() > 0) {
				fnp = (FopNotifParam) list.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return fnp;
	}

	private static final SP makeMT548REJTNotif(SP spin, String objid) throws KSPException {
		SP returnSP = new SP();
		try {
			Session session = HibernateUtil.getSession();
			SP spNotification = new SP();
			FopOrder fo = (FopOrder) session.get(FopOrder.class, objid);
			String fopNotifRef = getNewRef(KSPConstants.MKK_SWIFT_SEND_REF);
			String errorCdOid;
			String msgRef = "";
			if (null != fo.getCancErrorCodeOid()) {
				errorCdOid = fo.getCancErrorCodeOid();
				msgRef = fo.getRelFopMsgRef();
			}
			else {
				errorCdOid = fo.getErrorCodeOid();
				msgRef = fo.getFopMsgRef();
			}
			String errorCode = CacheHelper.getCacheByOid(errorCdOid, ErrorCode.class).getErrorCode();
			spNotification.putAll(spin);
			spNotification.put("PRCG_STS", "");
			if (errorCode.equals(ErrorConstants.KTE01_errorCode))
				spNotification.put("REASON_CODE", "DDAT");
			else if (errorCode.equals(ErrorConstants.KTE24_errorCode) || errorCode.equals(ErrorConstants.KTE39_errorCode))
				spNotification.put("REASON_CODE", "DEPT");
			else if (errorCode.equals(ErrorConstants.KTE32_errorCode))
				spNotification.put("REASON_CODE", "DMON");
			else if (errorCode.equals(ErrorConstants.KTE42_errorCode))
				spNotification.put("REASON_CODE", "DQUA");
			else if (errorCode.equals(ErrorConstants.OR40_errorCode))
				spNotification.put("REASON_CODE", "DSEC");
			else if (errorCode.equals(ErrorConstants.OR44_errorCode))
				spNotification.put("REASON_CODE", "ICUS");
			else if (errorCode.equals(ErrorConstants.OR46_errorCode))
				spNotification.put("REASON_CODE", "SAFE");
			else if (errorCode.equals(ErrorConstants.KTE02_errorCode))
				spNotification.put("REASON_CODE", "ICUS");
			else if (errorCode.equals(ErrorConstants.KTE33_errorCode))
				spNotification.put("REASON_CODE", "NCRR");
			else if (errorCode.equals(ErrorConstants.KTE09_errorCode))
				spNotification.put("REASON_CODE", "NRGN");
			else if (errorCode.equals(ErrorConstants.OR46_errorCode))
				spNotification.put("REASON_CODE", "SAFE");
			else if (errorCode.equals(ErrorConstants.KTE30_errorCode))
				spNotification.put("REASON_CODE", "SETR");
			else {
				spNotification.put("REASON_CODE", "OTHR");
				spNotification.put("ADDTL_RSN_INF", errorCode);
			}
			String notifMbrOid = "";
			if (StringUtils.equals(fo.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER)) {
				notifMbrOid = fo.getSdrMbrIdOid();
			}
			else {
				notifMbrOid = fo.getRcvMbrIdOid();
			}

			if ((errorCode.equals(ErrorConstants.KTE29_errorCode) && (spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT548_REJECT)
			        || spin.getAsString("PURPOSE").equals(FopConstants.FOP_PURPOSE_MT548_REJECT_SVE)))
			        || StringUtils.isBlank(notifMbrOid)) {
				spNotification.put("FOP_MT548_MEMBER_ID", fo.getSenderBicCode());
				spNotification.put("RECEIVER_BIC", fo.getSenderBicCode());
			}
			else if (StringUtils.isNotBlank(notifMbrOid)) {
				String notifBic = FopUtil.getMbrBicCode(notifMbrOid, KSPConstants.BIC_CODE_CENTER);
				spNotification.put("FOP_MT548_MEMBER_ID", notifBic.equals("") ? fo.getSenderBicCode() : notifBic);
				spNotification.put("RECEIVER_BIC", notifBic.equals("") ? fo.getSenderBicCode() : notifBic);
			}

			spNotification.put("MSG_SENDER_BIC", fo.getSenderBicCode());
			spNotification.put("MSG_SDR_BIC", KSPConstants.MKK_SETTL_PLACE_CODE);
			spNotification.put("MKK_SEND_REF", fopNotifRef);
			spNotification.put("FOP_MSG_REF", msgRef);
			spNotification.put("FOP_PREPARATION_DATE", FopUtil.formatDateAsyyyy_mm_dd(spin.getAsString("PREPARATION_DATE")));
			spNotification.put("MSG_FUNCTION_OID",
			        ServiceExecuter.execute(
			                new SP().setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC).put("MSG_FUNC_CODE", spin.getAsString("PURPOSE")))
			                .getAsString("MSG_FUNC_OID"));
			spNotification.put("PURPOSE", spin.getAsString("PURPOSE"));
			spNotification.put("MSG_TYPE", KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
			spNotification.put("ORDER_INDEX", "1");
			spNotification.put("SWIFT_PROCESS_REF", fo.getSwiftProcessRef());
			spNotification.put("ERROR_CODE", errorCode);

			String msgType = spNotification.getAsString("PURPOSE").substring(2, 5);
			spNotification.put("PURPOSE_MSG_TYPE", msgType);
			if (msgType.equals(KSPConstants.MSG_TYPE_544))
				spNotification.put("MSG_RCV_BIC", spNotification.getAsString("FOP_MT544_MEMBER_ID"));
			else if (msgType.equals(KSPConstants.MSG_TYPE_546))
				spNotification.put("MSG_RCV_BIC", spNotification.getAsString("FOP_MT546_MEMBER_ID"));
			else if (msgType.equals(KSPConstants.MSG_TYPE_548))
				spNotification.put("MSG_RCV_BIC", spNotification.getAsString("FOP_MT548_MEMBER_ID"));
			else if (msgType.equals(KSPConstants.MSG_TYPE_578))
				spNotification.put("MSG_RCV_BIC", spNotification.getAsString("FOP_MT578_MEMBER_ID"));

			FopUtil.call_NOTIFICATION(spNotification, spNotification.getAsString("ORDER_INDEX"), errorCode,
			        CacheHelper.getCacheByOid(errorCdOid, ErrorCode.class).getErrorDesc());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return returnSP;
	}





	public static String getAddDefOid(String addDefCode) throws KSPException {
		SP senderMemberSP = new SP();
		SP secAddDefOutSP;
		senderMemberSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		senderMemberSP.put("ADD_DEF_CODE", addDefCode);

		secAddDefOutSP = ServiceExecuter.execute(senderMemberSP);

		if (secAddDefOutSP.existsAndNotBlank("ADD_DEF_OID"))
			return secAddDefOutSP.getAsString("ADD_DEF_OID");
		else
			return null;
	}

	public static String formatDate(String rawDate) throws KSPException {
		String ddmmyyyyDate = "";
		try {
			ddmmyyyyDate = rawDate.substring(0, 4) + rawDate.substring(5, 7) + rawDate.substring(8);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return ddmmyyyyDate;
	}

	private static final String formatDateAsyyyy_mm_dd(String rawDate) throws KSPException {
		String yyyy_mm_ddDate = "";
		try {
			yyyy_mm_ddDate = rawDate.substring(0, 4) + "-" + rawDate.substring(4, 6) + "-" + rawDate.substring(6);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return yyyy_mm_ddDate;
	}

	public static String getMbrIdByBicCode(String bicCode, String cbFlag) throws KSPException {
		String mbrId = "";
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.mbrIdOid from MbrBicCode bic where bic.bicCode = :bicCode ";
			if (StringUtils.isNotBlank(cbFlag))
				hqlForMbrBicCode = hqlForMbrBicCode + "and bic.cbFlag = :cbFlag";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("bicCode", bicCode);
			if (StringUtils.isNotBlank(cbFlag))
				query.setParameter("cbFlag", cbFlag);
			List list = query.list();
			if (!list.isEmpty()) {
				SP tmpSP = FopUtil.call_ACCOUNT_GET_MEMBER("", (String) list.get(0));
				if (tmpSP.existsKey("MBR_ID"))
					mbrId = tmpSP.getAsString("MBR_ID");
				else
					mbrId = null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return mbrId;
	}

	public static boolean isBicCodeExists(String bicCode, String mbrIdOid) throws KSPException {
		boolean exist = false;
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.mbrIdOid from MbrBicCode bic where bic.bicCode = :bicCode and bic.mbrIdOid=:mbrIdOid";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("bicCode", bicCode);
			query.setParameter("mbrIdOid", mbrIdOid);
			List list = query.list();
			if (!list.isEmpty())
				exist = true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return exist;
	}




	public static SP call_ACCOUNT_GET_MEMBER(String mbrId, String mbrOid) throws KSPException {
		SP outSp = null;
		SP temp = new SP();
		temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		if (StringUtils.isNotEmpty(mbrId))
			temp.put("MEMBER_ID", mbrId);
		else if (StringUtils.isNotEmpty(mbrOid))
			temp.put("OID", mbrOid);
		outSp = ServiceExecuter.execute(temp);
		return outSp;
	}

	public static String getSecClassCodeByIsin(String isin) throws KSPException {

		SP tmp = new SP();
		tmp.put("ISIN", isin);
		tmp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		tmp = ServiceExecuter.execute(tmp);
		return tmp.isEmpty() ? null : tmp.getAsString("SEC_CLASS_CODE");
	}

	public static FopExtAcc getFopExtAccForExtMbrBic(String extMbrBic) throws KSPException {

		FopExtAcc fopExtAcc = null;

		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select fopExt from FopExtAcc fopExt where fopExt.extMbrBic = :extMbrBic ";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("extMbrBic", extMbrBic);

			List list = query.list();

			if (!list.isEmpty())
				fopExtAcc = (FopExtAcc) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return fopExtAcc;
	}

	public static FopExtAcc getFopExtAccForExtMember(String fopExtMemberId) throws KSPException {

		FopExtAcc fopExtAcc = null;

		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select fopExt from FopExtAcc fopExt where fopExt.extMbrId = :fopExtMemberId ";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("fopExtMemberId", fopExtMemberId);

			List list = query.list();

			if (!list.isEmpty())
				fopExtAcc = (FopExtAcc) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return fopExtAcc;
	}

	public static FopExtAcc getFopExtAccForExtMember(String fopExtMemberId, String account) throws KSPException {

		FopExtAcc fopExtAcc = null;

		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select fopExt from FopExtAcc fopExt where fopExt.extMbrId = :fopExtMemberId and fopExt.fopExtAcc= :account  ";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("fopExtMemberId", fopExtMemberId);
			query.setParameter("account", account);

			List list = query.list();

			if (!list.isEmpty())
				fopExtAcc = (FopExtAcc) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return fopExtAcc;
	}

	public static FopBicCode getFopBicCode(String bicCode, String branchCode) throws KSPException {

		FopBicCode fopBicCode = null;

		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select fopBic from FopBicCode fopBic where fopBic.bicCode = :bicCode ";
			if (StringUtils.isNotBlank(branchCode))
				hqlForMbrBicCode = hqlForMbrBicCode + "and fopBic.branchCode = :branchCode";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("bicCode", bicCode);
			if (StringUtils.isNotBlank(branchCode))
				query.setParameter("branchCode", branchCode);
			List list = query.list();

			if (!list.isEmpty())
				fopBicCode = (FopBicCode) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return fopBicCode;
	}

	public static FopExtAcc getFopExtAcc(String searchValuAllColumn, String fpextAcc, String placeOfSettlBic) throws KSPException {

		FopExtAcc fopExtAcc = null;
		Session session = null;

		try {

			session = HibernateUtil.getSession();

			String hqlForMbrBicCode = "select fopExt from FopExtAcc fopExt where 1=1 ";

			if (!searchValuAllColumn.equals(""))
				hqlForMbrBicCode = hqlForMbrBicCode + " and (fopExt.fopExtAcc =:fopExtAcc or fopExt.extMbrId = :extMbrId " +
				        "or fopExt.extMbrTitle = :extMbrTitle or fopExt.extMbrBic = :extMbrBic or fopExt.placeOfSettl = :placeOfSettl or fopExt.placeOfSettlBic = :placeOfSettlBic)";
			if (!fpextAcc.equals(""))
				hqlForMbrBicCode = hqlForMbrBicCode + " and fopExt.fopExtAcc =:fpextAcc";
			if (!placeOfSettlBic.equals(""))
				hqlForMbrBicCode = hqlForMbrBicCode + " and fopExt.placeOfSettlBic like :placeOfSettlBic";

			Query<?> query = session.createQuery(hqlForMbrBicCode);

			if (!searchValuAllColumn.equals("")) {
				query.setParameter("fopExtAcc", searchValuAllColumn);
				query.setParameter("extMbrId", searchValuAllColumn);
				query.setParameter("extMbrTitle", searchValuAllColumn);
				query.setParameter("extMbrBic", searchValuAllColumn);
				query.setParameter("placeOfSettl", searchValuAllColumn);
				query.setParameter("placeOfSettlBic", searchValuAllColumn);
			}

			if (!fpextAcc.equals(""))
				query.setParameter("fpextAcc", fpextAcc);
			if (!placeOfSettlBic.equals(""))
				query.setParameter("placeOfSettlBic", placeOfSettlBic + "%");

			List list = query.list();

			if (!list.isEmpty())
				fopExtAcc = (FopExtAcc) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return fopExtAcc;
	}

	public static FopExtSubAcc getFopExtSubAccForExtMember(String fopExtMemberId) throws KSPException {

		FopExtSubAcc fopExtSubAcc = null;

		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select fopExtSub from FopExtSubAcc fopExtSub where fopExtSub.mbrIdOid = :mbrIdOid ";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			
			String fopExtMemberIdOid = null;
			SP fopExtMemberIdSP = FopUtil.call_ACCOUNT_GET_MEMBER(fopExtMemberId, "");
			if (fopExtMemberIdSP.existsKey("MBR_OID"))
				fopExtMemberIdOid = fopExtMemberIdSP.getAsString("MBR_OID");
			query.setParameter("mbrIdOid", fopExtMemberIdOid);

			List list = query.list();

			if (!list.isEmpty())
				fopExtSubAcc = (FopExtSubAcc) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return fopExtSubAcc;
	}

	public static FopExtSubAcc getFopExtSubAccForExtSubAccCode(String fopExtSubAccCode) throws KSPException {

		FopExtSubAcc fopExtSubAcc = null;

		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select fopExtSub from FopExtSubAcc fopExtSub where fopExtSub.fopExtSubAccCode = :fopExtSubAccCode ";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("fopExtSubAccCode", fopExtSubAccCode);

			List list = query.list();

			if (!list.isEmpty())
				fopExtSubAcc = (FopExtSubAcc) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return fopExtSubAcc;
	}

	public static String getFopExtSubAccForFopExtAccOid(String fopExtAccOid) throws KSPException {

		String fopExtSubAccOid = "";

		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select fopExtSub from FopExtSubAcc fopExtSub where fopExtSub.fopExtAccOid = :fopExtAccOid ";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("fopExtAccOid", fopExtAccOid);

			List list = query.list();

			if (!list.isEmpty())
				fopExtSubAccOid = ((FopExtSubAcc) list.get(0)).getObjid();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return fopExtSubAccOid;
	}

	public static void createInstruction(FopOrder fop) throws KSPException {

		try {
			String fpblkSubAccOid = "";
			String serbSubAccOid = "";

			// Talimat Oid sini alalim
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			tempSp.put("MKK_INST_CODE", KSPConstants.FOP_EXTERNAL_FPBLK_TALIMAT_KODU);
			tempSp = ServiceExecuter.execute(tempSp);
			String instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");

			// Use With Take Sequence

			String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

			// FPBL Alt Hesabı Oid
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.FOP_ALT_HESABI);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				fpblkSubAccOid = tempSp.get("subAccOid").toString();
			}
			else {
				throw new KSPException(ErrorConstants.TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			}

			// SERB Alt Hesabı Oid
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.SERBEST);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				serbSubAccOid = tempSp.get("subAccOid").toString();
			}
			else {
				throw new KSPException(ErrorConstants.TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			}

			SP instruction = new SP();
			instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			instruction.put("MKK_INST_MSG_ID_OID", fop.getMsgIdOid());
			instruction.put("MKK_INST_MSG_SEQ_NO", fop.getOrderSeqNo());
			instruction.put("MKK_INST_ID", talimatId);
			instruction.put("MKK_INST_SEQ_NO", "1");
			instruction.put("MKK_INST_CODE_OID", instCodeOid);
			instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_ISINMIC_OID", fop.getIsinMicOid());
			instruction.put("MKK_INST_ADD_DEF_CODE_OID", fop.getAddDefCodeOid());
			instruction.put("MKK_INST_AMOUNT", fop.getTransferAmount());
			instruction.put("MKK_INST_REMAINDER", fop.getTransferAmount());
			instruction.put("MKK_INST_FROM_MEMBER_OID", fop.getSdrMbrIdOid());
			instruction.put("MKK_INST_TO_MEMBER_OID", fop.getSdrMbrIdOid());
			instruction.put("MKK_INST_FROM_ACC_OID", fop.getSdrInvAccOid());
			instruction.put("MKK_INST_FROM_SUB_OID", serbSubAccOid);
			instruction.put("MKK_INST_TO_ACC_OID", fop.getSdrInvAccOid());
			instruction.put("MKK_INST_TO_SUB_OID", fpblkSubAccOid);
			instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_PIECED", KSPConstants.HAYIR);
			instruction.put("MKK_INST_PRIORITY", KSPConstants.TALIMAT_ONCELIK_BES);
			instruction.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0").toString());
			ServiceExecuter.execute(instruction);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static boolean chechkBalance(FopOrderEntry foe) throws KSPException {
		boolean rturn = false;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			        "from Balance balance " +
			                "where balance.isLast = 'E' and " +
			                "balance.addDefCodeOid =:addDefCodeOid and " +
			                "balance.accountOid =:accountOid and " +
			                "balance.subAccountOid =:subAccountOid and " +
			                "balance.isinMicOid =:isinsMicOid");

			query.setParameter("addDefCodeOid", foe.getAddDefCodeOid());
			query.setParameter("accountOid", foe.getSdrInvAccOid());
			query.setParameter("subAccountOid", foe.getSdrInvSubAccOid());
			query.setParameter("isinsMicOid", foe.getIsinMicOid());

			List list = query.list();

			Balance balanceFrom = null;
			if (!list.isEmpty()) {
				balanceFrom = (Balance) list.get(0);
				if (balanceFrom.getBalance().compareTo(foe.getTransferAmount()) < 0)
					rturn = true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return rturn;
	}

	public static SP getIsinMicOid(String isin, String mic) throws KSPException {
		SP tmp = new SP();
		tmp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		tmp.put("ISIN", isin);
		SP spOut = new SP();

		if (mic == null || "".equals(mic)) {
			tmp = ServiceExecuter.execute(tmp);
			if (!tmp.isEmpty()) {
				spOut.put("ISIN_MIC_OID", tmp.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID"));
				spOut.put("MIC", tmp.getAsString("ISIN_MIC", 0, "MIC"));
				return spOut;
			}
		}
		else {
			tmp.put("MIC", mic);
			tmp = ServiceExecuter.execute(tmp);
			return tmp.isEmpty() ? null : tmp;
		}
		return spOut;
	}

	public static boolean checkIsinForExternal(String isin) throws KSPException {

		Session session = null;
		String isinMicOid = "";

		try {

			SP spIsinMic = FopUtil.getIsinMicOid(isin, "");

			if (spIsinMic.existsKey("ISIN_MIC_OID"))
				isinMicOid = spIsinMic.getAsString("ISIN_MIC_OID");

			session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select crs.isinMicOid from CrossListingIsin crs where crs.isinMicOid =:isinMicOid";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("isinMicOid", isinMicOid);

			List list = query.list();
			if (!list.isEmpty())
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;

	}

	public static String getInsiderOpNotifParam(String param) throws KSPException {
		String returnParam = "";
		try {
			returnParam = (null != param) ? (param.equals("1") ? "0" : "1") : "0";
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return returnParam;
	}

	public static FopOrderEntry getFopOrderEntByRefNo(String fopMsgRef, String opStat) throws KSPException {
		FopOrderEntry fopOrderEntry = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select foe from FopOrderEntry foe where foe.fopMsgRef =:fopMsgRef and foe.opStat =:opStat  ");
			query.setParameter("fopMsgRef", fopMsgRef);
			query.setParameter("opStat", opStat);

			List list = query.list();

			if (!list.isEmpty()) {
				fopOrderEntry = (FopOrderEntry) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return fopOrderEntry;
	}

	public static String createInstruction(String mkkInstCode, FopOrder fop, SP swiftMsgSP) throws KSPException {
		String rtrun = "";
		try {
			String fpblkSubAccOid = "";
			String serbSubAccOid = "";

			// Talimat Oid sini alalim
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			tempSp.put("MKK_INST_CODE", mkkInstCode);
			tempSp = ServiceExecuter.execute(tempSp);
			String instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");

			// Use With Take Sequence

			String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

			// FPBL Alt Hesabı Oid
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.FOP_ALT_HESABI);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				fpblkSubAccOid = tempSp.get("subAccOid").toString();
			}
			else {
				throw new KSPException(ErrorConstants.TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			}

			// SERB Alt Hesabı Oid
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.SERBEST);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				serbSubAccOid = tempSp.get("subAccOid").toString();
			}
			else {
				throw new KSPException(ErrorConstants.TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			}

			SP instruction = new SP();
			instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			instruction.put("MKK_INST_MSG_ID_OID", swiftMsgSP.getAsString("MESSAGE_OID"));
			instruction.put("MKK_INST_MSG_SEQ_NO", new BigDecimal(swiftMsgSP.getAsString("ORDER_INDEX")));
			instruction.put("MKK_INST_ID", talimatId);
			instruction.put("MKK_INST_SEQ_NO", "1");
			instruction.put("MKK_INST_CODE_OID", instCodeOid);
			instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_ISINMIC_OID", fop.getIsinMicOid());
			instruction.put("MKK_INST_ADD_DEF_CODE_OID", fop.getAddDefCodeOid());
			instruction.put("MKK_INST_AMOUNT", fop.getTransferAmount());
			instruction.put("MKK_INST_REMAINDER", fop.getTransferAmount());
			instruction.put("MKK_INST_FROM_MEMBER_OID", mkkInstCode.equals(KSPConstants.FOP_FOPGR_TALIMAT_KODU) ? "" : fop.getSdrMbrIdOid());
			instruction.put("MKK_INST_TO_MEMBER_OID", mkkInstCode.equals(KSPConstants.FOP_FOPGR_TALIMAT_KODU) ? fop.getRcvMbrIdOid()
			        : mkkInstCode.equals(KSPConstants.FOP_FOPCK_TALIMAT_KODU) ? "" : fop.getSdrMbrIdOid());
			instruction.put("MKK_INST_FROM_ACC_OID", mkkInstCode.equals(KSPConstants.FOP_FOPGR_TALIMAT_KODU) ? "" : fop.getSdrInvAccOid());
			instruction.put("MKK_INST_FROM_SUB_OID", mkkInstCode.equals(KSPConstants.FOP_FOPGR_TALIMAT_KODU) ? serbSubAccOid : fpblkSubAccOid);
			instruction.put("MKK_INST_TO_ACC_OID", mkkInstCode.equals(KSPConstants.FOP_FOPGR_TALIMAT_KODU) ? fop.getRcvInvAccOid()
			        : mkkInstCode.equals(KSPConstants.FOP_FOPCK_TALIMAT_KODU) ? "" : fop.getSdrInvAccOid());
			instruction.put("MKK_INST_TO_SUB_OID", serbSubAccOid);
			instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_PIECED", KSPConstants.HAYIR);
			instruction.put("MKK_INST_PRIORITY", KSPConstants.TALIMAT_ONCELIK_BES);
			instruction.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0").toString());
			rtrun = ServiceExecuter.execute(instruction).getAsString("MKK_INST_OID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return rtrun;
	}

	@SuppressWarnings("unchecked")
	private static String getMemberBicCodeForSwift(String accNo) throws KSPException {
		try {
			Query<String> query = HibernateUtil.getSession().createQuery("select fopExtAcc.extMbrBic from FopExtAcc fopExtAcc where fopExtAcc.fopExtAcc = :accNo");
			query.setParameter("accNo", accNo);
			List<String> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	public static FopOrder doFopUnmatchNotification(SP spin, Session session, FopOrder fo) throws KSPException {
		String createdNotifOid;
		boolean hasRequest = false;
		String notifMbrOid = "";
		String notifOppMbrOid = "";
		if (StringUtils.equals(fo.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER)) {
			notifMbrOid = fo.getSdrMbrIdOid();
			notifOppMbrOid = fo.getRcvMbrIdOid();
		}
		else {
			notifMbrOid = fo.getRcvMbrIdOid();
			notifOppMbrOid = fo.getSdrMbrIdOid();
		}

		String reasonValue = "";
		reasonValue = getFopMatchItem(fo, "transferAmount").size() != 0 ? "DQUA" : reasonValue;
		reasonValue = getFopMatchItem(fo, "valorDate").size() != 0 ? "DDAT" : reasonValue;
		reasonValue = getFopMatchItem(fo, "isinMicOid").size() != 0 ? "DSEC" : reasonValue;

		FopNotifParam tempNotifParam = FopUtil.findFopNotifParam(notifMbrOid);
		MkkLogger.log(MkkLevel.INFO,
		        "KTE20_UNMATCHING, FOP_ORDER_OID: " + fo.getObjid() + " NOTIF_PARAM_MEMBER: " + notifMbrOid + " 548->: "
		                + (tempNotifParam != null ? tempNotifParam.getMt548() : "null") + " Notifobjid: "
		                + (tempNotifParam != null ? tempNotifParam.getObjid() : "null"));
		if (tempNotifParam != null) {
			if ((tempNotifParam.getMt548().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
			        && !StringUtils.equals(fo.getSdrMbrIdOid(), fo.getRcvMbrIdOid()))
			        || (tempNotifParam.getMt548().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
			                && tempNotifParam.getMt548insideOp().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
			                && StringUtils.equals(fo.getSdrMbrIdOid(), fo.getRcvMbrIdOid()))) {
				hasRequest = true;
				if (fo.getUnmatchedNotif().equals(KSPConstants.FOP_UNMATCHED_NOTIF_00)) {
					SP mt548NotifSP = new SP(spin);
					mt548NotifSP.put("FOP_MT548_MEMBER_ID", FopUtil.getMbrBicCode(notifMbrOid, KSPConstants.BIC_CODE_CENTER));
					mt548NotifSP.put("PURPOSE", FopConstants.FOP_PURPOSE_MT548_UNMATCH);
					mt548NotifSP.put("MSG_REF", fo.getFopMsgRef());
					mt548NotifSP.put("RELATED_MSG_REF", "");
					mt548NotifSP.put("REASON_FOR_CHANGE", reasonValue);
					mt548NotifSP.put("FOP_ORDER_OID", fo.getObjid());
					SP notifSP = FopUtil.makeFopOrderNotification(mt548NotifSP);
					createdNotifOid = notifSP.getAsString("NOTIFICATION_OID");
					MkkLogger.log(MkkLevel.INFO, "KTE20_UNMATCHING_MT548, FOP_ORDER_OID: " + fo.getObjid() + " CREATED_NOTIF_OID: "
					        + createdNotifOid + " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID"));
				}
			}
		}
		tempNotifParam = FopUtil.findFopNotifParam(notifOppMbrOid);
		if (tempNotifParam != null) {
			if ((tempNotifParam.getMt578().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
			        && !StringUtils.equals(fo.getSdrMbrIdOid(), fo.getRcvMbrIdOid()))
			        || (tempNotifParam.getMt578insideOp().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
			                && StringUtils.equals(fo.getSdrMbrIdOid(), fo.getRcvMbrIdOid()))) {
				hasRequest = true;
				if (fo.getUnmatchedNotif().equals(KSPConstants.FOP_UNMATCHED_NOTIF_00)) {
					SP mt578NotifSP = new SP(spin);
					mt578NotifSP.put("FOP_MT578_MEMBER_ID", FopUtil.getMbrBicCode(notifOppMbrOid, KSPConstants.BIC_CODE_CENTER));
					mt578NotifSP.put("PURPOSE", FopConstants.FOP_PURPOSE_MT578_ALLEGEMENT);
					mt578NotifSP.put("FOP_ORDER_OID", fo.getObjid());
					mt578NotifSP.put("REASON_FOR_CHANGE", reasonValue);
					mt578NotifSP.put("FOP_ORDER_OID", fo.getObjid());
					SP notifSP = FopUtil.makeFopOrderNotification(mt578NotifSP);
					createdNotifOid = notifSP.getAsString("NOTIFICATION_OID");
					MkkLogger.log(MkkLevel.INFO, "KTE20_UNMATCHING_MT578, FOP_ORDER_OID: " + fo.getObjid() + " CREATED_NOTIF_OID: "
					        + createdNotifOid + " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID"));
				}
			}
		}

		if (hasRequest && fo.getUnmatchedNotif().equals(KSPConstants.FOP_UNMATCHED_NOTIF_00)) {
			fo.setUnmatchedNotif(KSPConstants.FOP_UNMATCHED_NOTIF_01);
		}
		else if (!hasRequest && fo.getUnmatchedNotif().equals(KSPConstants.FOP_UNMATCHED_NOTIF_00)) {
			fo.setUnmatchedNotif(KSPConstants.FOP_UNMATCHED_NOTIF_02);
		}

		session.update(fo);
		return fo;
	}

	public static List getFopMatchItem(FopOrder fopOrder, String paramName) throws KSPException {

		List list = null;
		String querySql = "";

		try {
			Session session = HibernateUtil.getSession();
			querySql = "from FopOrder fo where fo.sdrMbrIdOid = :sdrMbrIdOid and fo.addDefCodeOid = :addDefCodeOid " +
			        " and fo.rcvMbrIdOid = :rcvMbrIdOid and fo.rcvInvAccOid = :rcvInvAccOid " +
			        " and ((fo.sdrInvAccOid is not null and fo.sdrInvAccOid = :sdrInvAccOid and :sdrInvAccOid is not null) " +
			        " or fo.sdrInvAccOid is null or :sdrInvAccOid is  null) and fo.fopMsgType in ('B','S') and fo.fopMsgType != :fopMsgType  and fo.fopType = :fopType ";

			if (!paramName.equals("transferAmount"))
				querySql = querySql + " and fo.transferAmount = :transferAmount ";
			if (!paramName.equals("isinMicOid"))
				querySql = querySql + " and fo.isinMicOid = :isinMicOid ";
			if (!paramName.equals("valorDate"))
				querySql = querySql + " and fo.valorDate = :valorDate ";

			Query<?> query = session.createQuery(querySql);

			query.setParameter("sdrMbrIdOid", fopOrder.getSdrMbrIdOid());
			query.setParameter("addDefCodeOid", fopOrder.getAddDefCodeOid());
			query.setParameter("rcvMbrIdOid", fopOrder.getRcvMbrIdOid());
			query.setParameter("rcvInvAccOid", fopOrder.getRcvInvAccOid());
			query.setParameter("sdrInvAccOid", fopOrder.getSdrInvAccOid());
			query.setParameter("fopMsgType", fopOrder.getFopMsgType());
			query.setParameter("fopType", KSPConstants.FOP_TYPE_UNMATCH);

			if (!paramName.equals("transferAmount"))
				query.setParameter("transferAmount", fopOrder.getTransferAmount());
			if (!paramName.equals("isinMicOid"))
				query.setParameter("isinMicOid", fopOrder.getIsinMicOid());
			if (!paramName.equals("valorDate"))
				query.setParameter("valorDate", fopOrder.getValorDate());

			list = query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return list;
	}

	public static String validateSecAddDefCode(String addDefCode, String mbrId, String userType, String msgType, String purpose,
	        String senderOrReceiverFlag) throws KSPException {

		SP tmp = new SP();
		// (ADD_DEF_CODE , USER_TYPE, MSG_TYPE, MSG_FUNCTION ,
		// SENDER_RECEIVER,MBR_ID)
		tmp.put("ADD_DEF_CODE", addDefCode);
		tmp.put("MBR_ID", mbrId);
		tmp.put("USER_TYPE", userType);
		tmp.put("MSG_TYPE", msgType);
		tmp.put("MSG_FUNCTION", purpose);
		tmp.put("SENDER_RECEIVER", senderOrReceiverFlag);

		tmp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);

		tmp = ServiceExecuter.execute(tmp);
		return tmp.getAsString("ADD_DEF_CODE_OID");
	}

	public static boolean isTransReasonOdunc(String transReason) {
		return KSPConstants.TRANSFER_REASON_ODUNC.equals(transReason) || KSPConstants.TRANSFER_REASON_ODUNC_IADESI.equals(transReason);
	}

	/**
	 * Yetki kontrolünü çağıran servis.
	 * 
	 * @param orderSP
	 * @throws KSPException
	 */
	public static void call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(SP orderSP) throws KSPException {
		SP message = new SP();
		SP spout;
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", orderSP.getAsString("USER_CODE"));
			message.put("MSG_TYPE", orderSP.getAsString("MSG_TYPE"));
			message.put("MSG_PURPOSE", orderSP.getAsString("MSG_PURPOSE"));
			// check the SmartCard ....
			if (orderSP.existsKey("MBR_ID_OID")) {
				message.put("MBR_ID_OID", orderSP.getAsString("MBR_ID_OID"));
			}
			else if (orderSP.existsKey("MBR_ID")) {
				message.put("MBR_ID", orderSP.getAsString("MBR_ID"));
			}
			spout = ServiceExecuter.execute(message);
			if (!spout.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan kıymet transfer etmeye yetkisi yok");
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Alan ve gönderen hesapların kontrolleri yapılır.
	 * 
	 * @param sdrAccClass
	 * @param sdrAccMbrId
	 * @param sdrAccChMbrId
	 * @param rcvAccClass
	 * @param rcvAccMbrId
	 * @param rcvAccChMbrId
	 * @param transferReason
	 * @throws KSPException
	 */
	public static void checkSenderAndReceiverAccountClasses(String sdrAccClass, String sdrAccMbrId, String sdrAccChMbrId, String rcvAccClass,
	        String rcvAccMbrId, String rcvAccChMbrId, String transferReason, String sdrSubAccNo, String rcvSubAccNo, String userType, Boolean secClassCodeByf, String sdrAccNo, String rcvAccNo, String secClassCode)
	        throws KSPException {

		try {
			// gönderen 1 veya 33 nolu hesap sınıfı ise alan 5 olmamalıdır.
			if ((sdrAccClass.equals(KSPConstants.YTRMC_SKLM_HSB) || sdrAccClass.equals(KSPConstants.IHRACCI_VARANT_SAKLAMA_HESABI)
			        || sdrAccClass.equals(KSPConstants.YMSK_GLOBAL_HESAP)) && rcvAccClass.equals(KSPConstants.HALKA_ARZ) && !KSPConstants.TRANSFER_REASON_HALKA_ARZ.equals(transferReason)) {
				throw new KSPException(ErrorConstants.TM339_errorCode, "gönderen 1 nolu hesap sınıfı ise alan 5 olmamalıdır.");
			}

			// gönderen hesap sınıfı 2 ise
			if (sdrAccClass.equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB)) {
				// alan 3,5,7,11 olmamalıdır.
				if (rcvAccClass.equals(KSPConstants.YTRMC_FONU_SKLM_HSB) || rcvAccClass.equals(KSPConstants.HALKA_ARZ)
				        || rcvAccClass.equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB) || rcvAccClass.equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
					throw new KSPException(ErrorConstants.TM340_errorCode, "gönderen 2 ise alan 3,5,7,11 olamalıdır.");
				}
				// transfer nedeni TAV ise alan hesap sınıfı 9 olmalıdır.
				if (transferReason.equals(KSPConstants.TRANSFER_REASON_TAV)) {
					if (!(rcvAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB) && sdrAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB)))
						if (!(rcvAccClass.equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB) && sdrAccClass.equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB) && StringUtils.equals(sdrAccNo, rcvAccNo))) {
							if (!rcvAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB) || !sdrAccChMbrId.equals(rcvAccChMbrId)) {
								throw new KSPException(ErrorConstants.TM169_errorCode, "transfer nedeni TAV ise alan hesap sınıfı 9 olmalıdır.");
							}
						}
				}
			}

			// gönderen hesap sınıfı 3 ise
			if (sdrAccClass.equals(KSPConstants.YTRMC_FONU_SKLM_HSB)) {
				// alan hesap sınıfı 5,7,9,11 olmamalıdır.
				if (rcvAccClass.equals(KSPConstants.HALKA_ARZ) || rcvAccClass.equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
					throw new KSPException(ErrorConstants.TM341_errorCode, "alan hesap sınıfı 5,7,9,11 olmamalıdır.");
				}
				// alan hesap sınıfı 8 ise
				if (rcvAccClass.equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB)) {
					// takas üye kodları aynı olmalıdır.
					if (!sdrAccChMbrId.equals(rcvAccChMbrId)) {
						throw new KSPException(ErrorConstants.TM175_errorCode, "takas üye kodları aynı olmalıdır.");
					}
				}

			}

			// gönderen hesap sınıfı 4 ise alan hesap sınıfı 5 olmamalıdır.
			if (sdrAccClass.equals(KSPConstants.AK_PORTFOY_HESABI) && rcvAccClass.equals(KSPConstants.HALKA_ARZ)) {
				throw new KSPException(ErrorConstants.TM342_errorCode, "gönderen hesap sınıfı 4 ise alan hesap sınıfı 5 olmamalıdır.");
			}

			// gönderen hesap sınıfı 5 ise
			if (sdrAccClass.equals(KSPConstants.HALKA_ARZ)) {
				// alan hesap sınıfı 6,7,8,9,11,19 olmamalıdır.
				if (rcvAccClass.equals(KSPConstants.IHRACCI_ORTAK_HESABI) || rcvAccClass.equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
					throw new KSPException(ErrorConstants.TM343_errorCode, "alan hesap sınıfı 6,7,8,9,11,19 olmamalıdır.");
				}
				// transfer nedeni halka arz olmalıdır
				if (!transferReason.equals(KSPConstants.TRANSFER_REASON_HALKA_ARZ)
				        && !(KSPConstants.TRANSFER_REASON_TAV.equals(transferReason) && KSPConstants.TAV.equals(rcvSubAccNo))) {
					throw new KSPException(ErrorConstants.TM386_errorCode, "transfer nedeni halka arz olmalıdır.");
				}
				// alan hesap sınıfı 5 ise alan ve gönderen üyeden farklı
				// olmalıdır
				if (rcvAccClass.equals(KSPConstants.HALKA_ARZ)) {
					if (sdrAccMbrId.equals(rcvAccMbrId)) {
						if (!secClassCodeByf) {
							if (!(KSPConstants.SERBEST.equals(sdrSubAccNo) && KSPConstants.TAV.equals(rcvSubAccNo)))
								throw new KSPException(ErrorConstants.TM344_errorCode,
								        "alan hesap sınıfı 5 ise alan ve gönderen üyeden farklı olmalıdır");
						}
					}
				}
			}

			// gönderen hesap sınıfı 6 ise alan hesap sınıfı 5,7,8,9,11,19
			// olmamalıdır.
			if (sdrAccClass.equals(KSPConstants.IHRACCI_ORTAK_HESABI) &&
			        (rcvAccClass.equals(KSPConstants.HALKA_ARZ) || rcvAccClass.equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB)
			                || rcvAccClass.equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB)
			                || rcvAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB)
			                || rcvAccClass.equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB))) {
				throw new KSPException(ErrorConstants.TM345_errorCode, "gönderen hesap sınıfı 6 ise alan hesap sınıfı 5,7,8,9,11,19 olmamalıdır.");
			}

			// gönderen hesap sınıfı 7 ise alan hesap sınıfı
			// 3,5,6,7,8,9,10,11,19 olmamalıdır.
			if (sdrAccClass.equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB)
			        && (rcvAccClass.equals(KSPConstants.YTRMC_FONU_SKLM_HSB) || rcvAccClass.equals(KSPConstants.HALKA_ARZ)
			                || rcvAccClass.equals(KSPConstants.IHRACCI_ORTAK_HESABI) || rcvAccClass.equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB)
			                || rcvAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB) || rcvAccClass.equals(KSPConstants.YTRM_ORTK_SKLM_HSB)
			                || rcvAccClass.equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB))) {
				throw new KSPException(ErrorConstants.TM346_errorCode,
				        "gönderen hesap sınıfı 7 ise alan hesap sınıfı 3,5,6,7,8,9,10,11,19 olmamalıdır.");
			}

			// gönderen hesap sınıfı 8 ise
			if (sdrAccClass.equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB)) {
				// alan hesap sınıfı 5,6,7,8,9,10,11,19 olmamalıdır.
				if (rcvAccClass.equals(KSPConstants.HALKA_ARZ) || rcvAccClass.equals(KSPConstants.IHRACCI_ORTAK_HESABI)
				        || rcvAccClass.equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB) || rcvAccClass.equals(KSPConstants.YTRM_ORTK_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
					throw new KSPException(ErrorConstants.TM347_errorCode, "alan hesap sınıfı 5,6,7,8,9,10,11,19 olmamalıdır.");
				}
				// alan hesap sınıfı 3 ise
				if (rcvAccClass.equals(KSPConstants.YTRMC_FONU_SKLM_HSB)) {
					// transfer nedeni TAV olmalıdır
					if (!transferReason.equals(KSPConstants.TRANSFER_REASON_TAV)) {
						throw new KSPException(ErrorConstants.TM84_errorCode, "transfer nedeni TAV olmalıdır");
					}
					// takas üye kodları aynı olmalıdır
					if (!sdrAccChMbrId.equals(rcvAccChMbrId)) {
						throw new KSPException(ErrorConstants.TM175_errorCode, "takas üye kodları aynı olmalıdır");
					}
				}
			}

			// göderen hesap sınıfı 9 ise
			if (sdrAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
				// alan hesap sınıfı 3,5,6,7,8,10,11,19 olmamalıdır.
				if (rcvAccClass.equals(KSPConstants.YTRMC_FONU_SKLM_HSB) || rcvAccClass.equals(KSPConstants.HALKA_ARZ)
				        || rcvAccClass.equals(KSPConstants.IHRACCI_ORTAK_HESABI) || rcvAccClass.equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB) || rcvAccClass.equals(KSPConstants.YTRM_ORTK_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
					throw new KSPException(ErrorConstants.TM348_errorCode, "alan hesap sınıfı 3,5,6,7,8,9,10,11,19 olmamalıdır.");
				}

				if (rcvAccClass.equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB) && sdrAccChMbrId.equals(rcvAccChMbrId)) {
					if (!transferReason.equals(KSPConstants.TRANSFER_REASON_TAV)) {
						throw new KSPException(ErrorConstants.TM84_errorCode, "");
					}
				}
				else if (rcvAccClass.equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB) && !sdrAccChMbrId.equals(rcvAccChMbrId))
					throw new KSPException(ErrorConstants.TM83_errorCode, "");

			}

			// gönderen hesap sınıfı 10 ise
			if (sdrAccClass.equals(KSPConstants.YTRM_ORTK_SKLM_HSB)) {
				// alan hesap sınıfı 5,7,8,9 olmamalıdır
				if (rcvAccClass.equals(KSPConstants.HALKA_ARZ) || rcvAccClass.equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
					throw new KSPException(ErrorConstants.TM349_errorCode, "alan hesap sınıfı 5,7,8,9 olmamalıdır");
				}
				// alan hesap sınıfı 11 ise
				if (rcvAccClass.equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
					// takas üye kodları aynı olmalıdır
					if (!sdrAccChMbrId.equals(rcvAccChMbrId)) {
						throw new KSPException(ErrorConstants.TM175_errorCode, "takas üye kodları aynı olmalıdır");
					}
				}
			}

			// gönderen hesap sınıfı 11 ise
			if (sdrAccClass.equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
				// alan hesap sınıfı 2,3,5,6,7,8,9,11,19 olmamalıdır.
				if (rcvAccClass.equals(KSPConstants.YTRMC_FONU_SKLM_HSB) || rcvAccClass.equals(KSPConstants.HALKA_ARZ)
				        || rcvAccClass.equals(KSPConstants.IHRACCI_ORTAK_HESABI) || rcvAccClass.equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB)
				        || rcvAccClass.equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB)) {
					throw new KSPException(ErrorConstants.TM350_errorCode, "alan hesap sınıfı 2,3,5,6,7,8,9,11,19 olmamalıdır.");
				}
				// alan hesap sınıfı 10 ise
				if (rcvAccClass.equals(KSPConstants.YTRM_ORTK_SKLM_HSB)) {
					// takas üye kodları aynı olmalıdır
					if (!sdrAccChMbrId.equals(rcvAccChMbrId)) {
						throw new KSPException(ErrorConstants.TM175_errorCode, "takas üye kodları aynı olmalıdır");
					}
					// transfer nedeni TAV olmalıdır
					if (!transferReason.equals(KSPConstants.TRANSFER_REASON_TAV)) {
						throw new KSPException(ErrorConstants.TM84_errorCode, "transfer nedeni TAV olmalıdır");
					}
				}
			}

			// Gönderen Hesap Sınıfı 22 (AK Hata Portföyü hesabı) ise Alan Hesap
			// sınıfı 5 (Halka Arz) olmamalıdır.
			if (sdrAccClass.equals(KSPConstants.AK_HATA_PORTFOY_HESABI) && rcvAccClass.equals(KSPConstants.HALKA_ARZ)) {
				throw new KSPException(ErrorConstants.TM900_errorCode,
				        "Gönderen Hesap Sınıfı 22 (AK Hata Portföyü hesabı) ise Alan Hesap sınıfı 5 (Halka Arz) olmamalıdır.");
			}

			// TM901 Alan hesap sınıfı 31 olmamalıdır.
			if (rcvAccClass.equals(KSPConstants.FON_DEPO_HESABI)) {
				throw new KSPException(ErrorConstants.TM901_errorCode, "Alan hesap sınıfı 31 olmamalıdır. ");
			}

			// TM902 Gönderen hesap sınıfı 31 olmamalıdır.
			boolean fonDepoHesabındanGonderebilir = KSPConstants.YTRMC_SKLM_HSB.equals(rcvAccClass)// alan
			                                                                                       // hesap
			                                                                                       // sınıfı
			                                                                                       // 1
			                                                                                       // ise,
			        || (KSPConstants.MKK_KULLANICISI.equals(userType) && KSPConstants.IHRACCI_STLBLR_PYLR_HSB.equals(rcvAccClass)); // alan
			                                                                                                                // hesap
			                                                                                                                // sınıfı
			                                                                                                                // 18,
			                                                                                                                // kullanici
			                                                                                                                // MKK
			                                                                                                                // ise
			                                                                                                                // hata
			                                                                                                                // almaz.

			if (!fonDepoHesabındanGonderebilir && sdrAccClass.equals(KSPConstants.FON_DEPO_HESABI)) {
				throw new KSPException(ErrorConstants.TM902_errorCode, "Gönderen hesap sınıfı 31 olmamalıdır. ");
			}

			// TM904 Alan hesap sınıfı 41 olmamalıdır.
			if (rcvAccClass.equals(KSPConstants.TAKASBANK_TERS_REPO_BLOKE_HESABI) && !StringUtils.equals(secClassCode, KSPConstants.SECURITY_CLASS_CODE_FON)) {
				throw new KSPException(ErrorConstants.TM904_errorCode, "Alan hesap sınıfı 41 olmamalıdır. ");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

 	}

	public static void controlOmniBus(String sender, String sdrAccOid, String rcvaccOid, String isin, boolean isMkk) throws KSPException {
		String omniBusSecType = CacheUtil.getGeneralParamByKeyCode(KSPConstants.OMNIBAS_SEC_TYPES, "").getKeyValue();
		List<String> secTypeList = Arrays.asList(omniBusSecType.split(","));

		Member mkkMember = new MemberModel().findByMbrId(KSPConstants.MKK_CODE);

		SP userSP = new SP();

		userSP.put("USER_CODE", sender);
		userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		userSP = ServiceExecuter.execute(userSP);

		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		isinSP.put("ISIN", isin);
		isinSP = ServiceExecuter.execute(isinSP);

		SP accSP = new SP();

		if (StringUtils.isNotBlank(sdrAccOid)) {
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP.put("OID", sdrAccOid);
			accSP = ServiceExecuter.execute(accSP);

			if ((!mkkMember.getObjid().equals(userSP.getAsString("MBR_ID_OID")) || !isMkk) && KSPConstants.YMSK_GLOBAL_HESAP.equals(accSP.getAsString("ACC_CLASS"))
			        && !secTypeList.contains(isinSP.getAsString("DET_CLASS_CODE")))
				throw new KSPException(ErrorConstants.KT300_errorCode, "Gönderen veya alan hesabın sınıfı 46 (YMSK Global Hesap) ise kıymet tipi {0} olmalıdır.", new String[] { omniBusSecType });
		}

		if (StringUtils.isNotBlank(rcvaccOid)) {
			accSP.clear();
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP.put("OID", rcvaccOid);
			accSP = ServiceExecuter.execute(accSP);

			if ((!mkkMember.getObjid().equals(userSP.getAsString("MBR_ID_OID")) || !isMkk) && KSPConstants.YMSK_GLOBAL_HESAP.equals(accSP.getAsString("ACC_CLASS"))
			        && !secTypeList.contains(isinSP.getAsString("DET_CLASS_CODE")))
				throw new KSPException(ErrorConstants.KT300_errorCode, "Gönderen veya alan hesabın sınıfı 46 (YMSK Global Hesap) ise kıymet tipi {0} olmalıdır.", new String[] { omniBusSecType });
		}
	}

	public static SP call_SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID(String isinMicOid) throws KSPException {
		SP spIsinMic = new SP();
		spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
		spIsinMic.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIsinMic);
	}
}