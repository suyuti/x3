package tr.com.mkk.ksp.fop;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.accesscontrol.orm.MsgType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopMatchedOrder;
import tr.com.mkk.ksp.fop.orm.FopNotifParam;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.transfer.orm.MsgOrderTaxInfos;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 */
@Component(name = MksComponent.Fop)
public class KTE20 {

	/**
	 * <b>Servis adi: </b>FOP_KTE20_MATCHING_PROCESS <br>
	 * <b>Amac: </b>Kıymet Transfer Eşleştirme Eşleşme İşlemleri <br>
	 * <b>Spec: </b>KTE20
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=30212304 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.FOP_KTE20_MATCHING_PROCESS)
	public SP matchingProcess(SP spin) throws KSPException {
		Session session = null;
		FopOrder matchFo = null;
		FopOrder fo = null;
		FopOrder createInstSecFromFo = null;
		try {
			BigDecimal messageSequenceNumber = new BigDecimal(spin.existsKey("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "1");
			int minValorDayCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("FOP_MIN_VALOR_DAY_COUNT", "30").getKeyValue());
			String createdNotifOid = "";
			session = HibernateUtil.getSession();
			fo = (FopOrder) session.get(FopOrder.class, spin.getAsString("FOP_ORDER_OID"));
			Message message = (Message) session.get(Message.class, fo.getMsgIdOid());

			String messageFunction = (CacheHelper.getCacheByOid(message.getMsgFunctionOid(), MsgFunction.class)).getMsgFunction();
			String msgType = (CacheHelper.getCacheByOid(message.getMsgTypeOid(), MsgType.class)).getMsgType();
			String userType = ((MbrUser) session.get(MbrUser.class, message.getSdrUsercodeOid())).getMbrUserType().getUserMbrType();

			String sdrMemberId = ((Member) session.get(Member.class, fo.getSdrMbrIdOid())).getMbrId();
			String rcvMemberId = ((Member) session.get(Member.class, fo.getRcvMbrIdOid())).getMbrId();

			String sdrMbrAccNo = null, rcvMbrAccNo = null;
			if (null != fo.getSdrInvAccOid())
				sdrMbrAccNo = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
						.put("OID", fo.getSdrInvAccOid())).getAsString("ACC_NO");

			if (null != fo.getRcvInvAccOid())
				rcvMbrAccNo = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
						.put("OID", fo.getRcvInvAccOid())).getAsString("ACC_NO");

			SP isinSP = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_ISIN)
					.put("ISIN_MIC_OID", fo.getIsinMicOid()));
			String isin = isinSP.getAsString("ISIN");
			String mic = isinSP.getAsString("MIC");

			String addDefCode = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF)
					.put("ADD_DEF_OID", fo.getAddDefCodeOid())).getAsString("ADD_DEF_CODE");

			/**
			 * ACCOUNT_VALIDATE_MEMBER OR44 Mesajı Gönderen üye Üye Geçerlilik
			 * kontrolu yapılır.
			 */
			SP senderMemberValidSP = new SP();
			senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			senderMemberValidSP.put("MEMBER_ID", sdrMemberId);
			senderMemberValidSP.put("USER_TYPE", userType);
			senderMemberValidSP.put("MSG_TYPE", msgType);
			senderMemberValidSP.put("MSG_FUNCTION", messageFunction);
			senderMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			senderMemberValidSP.put("MIC_CODE", mic);
			SP senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
			senderMemberValidSP.putAll(senderMemberValidSPout);

			/**
			 * ACCOUNT_VALIDATE_MEMBER OR44 Mesajı Alan üye Üye Geçerlilik
			 * kontrolu yapılır.
			 */
			senderMemberValidSP = new SP();
			senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			senderMemberValidSP.put("MEMBER_ID", rcvMemberId);
			senderMemberValidSP.put("USER_TYPE", userType);
			senderMemberValidSP.put("MSG_TYPE", msgType);
			senderMemberValidSP.put("MSG_FUNCTION", messageFunction);
			senderMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			senderMemberValidSP.put("MIC_CODE", mic);
			senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
			senderMemberValidSP.putAll(senderMemberValidSPout);

			/**
			 * ACCOUNT_VALIDATE_ACCOUNT OR46 Gönderen Yatırımcı Hesap Geçerlilik
			 * kontrolu yapılır.
			 */
			if (null != fo.getSdrInvAccOid())
				FopUtil.validateAccount(sdrMemberId, sdrMbrAccNo, mic, userType, msgType, messageFunction, KSPConstants.SENDER, null);

			/**
			 * ACCOUNT_VALIDATE_ACCOUNT OR46 Alıcı Kurum Yatırımcı Hesap
			 * Geçerlilik kontrolu yapılır.
			 */
			if (null != fo.getRcvInvAccOid())
				FopUtil.validateAccount(rcvMemberId, rcvMbrAccNo, mic, userType, msgType, messageFunction, KSPConstants.RECEIVER, null);

			/**
			 * SECURITIES_VALIDATE_ISIN_MIC OR40 ISIN-MIC Geçerlilik kontrolu
			 * yapılır
			 */
			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", isin);
			securitySP.put("MIC", mic);
			securitySP.put("USER_TYPE", userType);
			securitySP.put("MSG_TYPE", msgType);
			securitySP.put("MSG_FUNCTION", messageFunction);
			ServiceExecuter.execute(securitySP);

			// OR42 Ek Tanım Geçerlilik kontrolü yapılır.
			FopUtil.validateSecAddDefCode(addDefCode, sdrMemberId, userType, msgType, messageFunction, "S");

			matchFo = (FopOrder) session.get(FopOrder.class, spin.getAsString("MATCH_FOP_ORDER_OID"));

			if (matchFo != null && StringUtils.equals(fo.getFopType(), KSPConstants.FOP_TYPE_UNMATCH) && StringUtils.equals(matchFo.getFopType(), KSPConstants.FOP_TYPE_UNMATCH)) {
				// create fop logs

				spin.put("FOP_MATCH_ORDER_OID", matchFo.getObjid());
				FopUtil.insertLog(spin.getAsString("MESSAGE_OID"), fo, KSPConstants.FOP_OPSTAT_DUZELTME_ONAY);
				FopUtil.insertLog(spin.getAsString("MESSAGE_OID"), matchFo, KSPConstants.FOP_OPSTAT_DUZELTME_ONAY);
				// update fop orders
				matchFo.setFopType(KSPConstants.FOP_TYPE_MATCH);
				fo.setFopType(KSPConstants.FOP_TYPE_MATCH);
				session.update(fo);
				session.update(matchFo);
				session.flush();

				if (fo.getFopMsgType().equals(KSPConstants.FOP_MSG_TYPE_SELLER)) {
					createInstSecFromFo = fo;
				}
				else {
					createInstSecFromFo = matchFo;
				}

				FopMatchedOrder foMatchOrder = new FopMatchedOrder();
				foMatchOrder.setFopMatchedOrderOid(matchFo.getObjid());
				foMatchOrder.setFopOrderOid(fo.getObjid());
				foMatchOrder.setMatchedDate(new MKKDateTime().getDateTime());
				foMatchOrder.setOpType(KSPConstants.FOP_OPTYPE_AKTIF);
				foMatchOrder.setSettledNotif(KSPConstants.FOP_SETTLED_NOTIF_00);
				session.save(foMatchOrder);
				session.flush();
				session.refresh(foMatchOrder);

				SecTransEntry secTrans = new SecTransEntry();
				secTrans.setErrorCode(createInstSecFromFo.getErrorCodeOid());
				secTrans.setMsgSeqNo(messageSequenceNumber);
				// Kıymet Gönderen Üye -Hesap -Alt Hesap
				secTrans.setSdrMbrIdOid(createInstSecFromFo.getSdrMbrIdOid());
				secTrans.setSdrInvAccNoOid(createInstSecFromFo.getSdrInvAccOid());
				secTrans.setSdrInvSubaccNoOid(createInstSecFromFo.getSdrInvSubAccOid());

				// Kıymet Gönderilen Üye -Hesap -Alt Hesap
				secTrans.setRcvMbrIdOid(createInstSecFromFo.getRcvMbrIdOid());
				secTrans.setRcvInvAccNoOid(createInstSecFromFo.getRcvInvAccOid());
				secTrans.setRcvInvSubaccNoOid(createInstSecFromFo.getRcvInvSubAccOid());

				// Kıymet Ek tanım kodu
				secTrans.setAddDefCodeOid(createInstSecFromFo.getAddDefCodeOid());

				secTrans.setSecTransOpType(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED);
				// ISIN MIC
				secTrans.setIsinMicOid(createInstSecFromFo.getIsinMicOid());

				secTrans.setTransDate(new MKKDateTime(true).toDateString());
				secTrans.setValorDate(MKKDateTimeUtil.formatAsMKKDate(fo.getValorDate()));

				secTrans.setSdrMbrText("");

				secTrans.setTransAmount(createInstSecFromFo.getTransferAmount());
				secTrans.setTransReason(createInstSecFromFo.getTransferReason());
				secTrans.setBlockageCode(KSPConstants.TRANSFER_BLOCKAGE_CODE_ONLY_VALOR_DATE);
				secTrans.setParcaliBlokaj(KSPConstants.TRANSFER_IS_NOT_PARTIAL_BLOCKAGE);
				secTrans.setEarliestTime(KSPConstants.DEFAULT_INST_START_TIME);
				secTrans.setLatestTime(KSPConstants.DEFAULT_INST_END_TIME);
				secTrans.setLatestDate(MKKDateTimeUtil.formatAsMKKDate(createInstSecFromFo.getLatestExpiryDate()));

				String transferIsPartial = KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER;
				if (StringUtils.equals(fo.getPieceTransfer(), KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER) &&
						StringUtils.equals(matchFo.getPieceTransfer(), KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER))
					transferIsPartial = KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER;

				secTrans.setParcaliTrans(transferIsPartial);
				secTrans.setGuaranteed(KSPConstants.TRANSFER_IS_NOT_GUARANTEED);

				String priority = createInstSecFromFo.getMemberPriority() != null ? createInstSecFromFo.getMemberPriority()
				        : FopConstants.KT_DEFAULT_PRIORITY;

				secTrans.setMbrPriority(new BigDecimal(priority));
				secTrans.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
				secTrans.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				secTrans.setOrderType(KSPConstants.ORDER_TYPE_NEW_ENTER);
				secTrans.setPartialCompleted(KSPConstants.ORDER_IS_NOT_PARTIAL_COMPLETED);
				secTrans.setImmediateTransfer(KSPConstants.TRANSFER_IS_IMMEDIATE);
				if (StringUtils.equals(fo.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER)) {
					secTrans.setConfirmMsgIdOid(fo.getMsgIdOid());
					secTrans.setAcceptMsgIdOid(matchFo.getMsgIdOid());
				}
				else {
					secTrans.setConfirmMsgIdOid(matchFo.getMsgIdOid());
					secTrans.setAcceptMsgIdOid(fo.getMsgIdOid());
				}
				secTrans.setSdrRef(createInstSecFromFo.getSdrInvRef());
				secTrans.setSdrRefKey("1");
				session.save(secTrans);

				if (MKKDateTimeUtil.isBeforeDate(MKKDateTimeUtil.addDays(new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(fo.getValorDate())), minValorDayCount), new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.KTE01_errorCode, "", new String[] { Integer.toString(minValorDayCount) });

				boolean isMsgOrderTxSave = false;
				if (fo.getPurchasingDate() != null || fo.getPurchasingCost() != null || fo.getTaxRate() != null || fo.getSdrInvTaxNo() != null) {
					// Kıymet transfer bilgilerinin tutulduğu nesne
					MsgOrderTaxInfos msgOrderTaxInfos = new MsgOrderTaxInfos();
					if (fo.getPurchasingDate() != null)
						msgOrderTaxInfos.setPurchasingDate(MKKDateTimeUtil.formatAsMKKDate(fo.getPurchasingDate()));
					if (fo.getPurchasingCost() != null)
						msgOrderTaxInfos.setPurchasingCost(fo.getPurchasingCost());
					if (fo.getSdrInvTaxNo() != null)
						msgOrderTaxInfos.setSenderInvsTaxNo(fo.getSdrInvTaxNo());
					if (fo.getTaxRate() != null)
						msgOrderTaxInfos.setTaxRate(fo.getTaxRate());
					msgOrderTaxInfos.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
					msgOrderTaxInfos.setMsgSeqNo(messageSequenceNumber);
					session.save(msgOrderTaxInfos);
					isMsgOrderTxSave = true;
				}
				if (!isMsgOrderTxSave) {
					if (matchFo.getPurchasingDate() != null || matchFo.getPurchasingCost() != null || matchFo.getTaxRate() != null
							|| matchFo.getSdrInvTaxNo() != null) {
						// Kıymet transfer bilgilerinin tutulduğu nesne
						MsgOrderTaxInfos msgOrderTaxInfos = new MsgOrderTaxInfos();
						if (matchFo.getPurchasingDate() != null)
							msgOrderTaxInfos.setPurchasingDate(MKKDateTimeUtil.formatAsMKKDate(matchFo.getPurchasingDate()));
						if (matchFo.getPurchasingCost() != null)
							msgOrderTaxInfos.setPurchasingCost(matchFo.getPurchasingCost());
						if (matchFo.getSdrInvTaxNo() != null)
							msgOrderTaxInfos.setSenderInvsTaxNo(matchFo.getSdrInvTaxNo());
						if (matchFo.getTaxRate() != null)
							msgOrderTaxInfos.setTaxRate(matchFo.getTaxRate());
						msgOrderTaxInfos.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
						msgOrderTaxInfos.setMsgSeqNo(messageSequenceNumber);
						session.save(msgOrderTaxInfos);
					}
				}

				session.flush();

				String instId = FopUtil.getTalimatID();
				SP createInstructionSP = new SP();
				createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				createInstructionSP.put("MKK_INST_ID", instId);
				createInstructionSP.put("MKK_INST_SEQ_NO", "1");// new BigDecimal(orderNo)
				
				String mkkInstTime = new MKKDateTime(false).toTimeString();			
				String mkkInstStartTime  = CacheUtil.getGeneralParamByKeyCode("FOPTR_START_TIME", "070000").getKeyValue();
				String mkkInstEndTime  = CacheUtil.getGeneralParamByKeyCode("FOPTR_END_TIME", "170000").getKeyValue();
				
				createInstructionSP.put("MKK_INST_CODE_OID",
				        (FopUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.FOP_TRANSFER_TALIMATI)).getAsString("MKK_INST_CODE_OID"));
				createInstructionSP.put("MKK_INST_STATUS",  new BigDecimal(mkkInstTime).compareTo(new BigDecimal(mkkInstStartTime)) < 0 || new BigDecimal(mkkInstTime).compareTo(new BigDecimal(mkkInstEndTime)) > 0  ? KSPConstants.TALIMAT_PASIF : KSPConstants.BEKLEYEN);
				createInstructionSP.put("MKK_INST_DATE", MKKDateTimeUtil.formatAsMKKDate(fo.getValorDate()));
				createInstructionSP.put("MKK_INST_TIME", mkkInstTime);
				createInstructionSP.put("MKK_INST_ADD_DEF_CODE_OID", secTrans.getAddDefCodeOid());// secAddDefOid
				createInstructionSP.put("MKK_INST_ISINMIC_OID", secTrans.getIsinMicOid());// isinMicOid
				createInstructionSP.put("MKK_INST_AMOUNT", secTrans.getTransAmount());
				createInstructionSP.put("MKK_INST_REMAINDER", secTrans.getTransAmount());
				if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(fo.getValorDate())), new MKKDateTime(true)))
					createInstructionSP.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				else
					createInstructionSP.put("MKK_INST_START_DATE", MKKDateTimeUtil.formatAsMKKDate(fo.getValorDate()));
				createInstructionSP.put("MKK_INST_START_TIME",
						CacheUtil.getGeneralParamByKeyCode("FOPTR_START_TIME", KSPConstants.DEFAULT_INST_START_TIME).getKeyValue());
				createInstructionSP.put("MKK_INST_END_DATE", new MKKDateTime(fo.getLatestExpiryDate()).toString());
				createInstructionSP.put("MKK_INST_END_TIME",
						CacheUtil.getGeneralParamByKeyCode("FOPTR_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue());
				createInstructionSP.put("MKK_INST_PIECED", transferIsPartial);

				createInstructionSP.put("MKK_INST_PRIORITY", priority);
				createInstructionSP.put("MKK_INST_FROM_MEMBER_OID", secTrans.getSdrMbrIdOid());
				createInstructionSP.put("MKK_INST_TO_MEMBER_OID", secTrans.getRcvMbrIdOid());
				createInstructionSP.put("MKK_INST_FROM_ACC_OID", secTrans.getSdrInvAccNoOid());
				createInstructionSP.put("MKK_INST_TO_ACC_OID", secTrans.getRcvInvAccNoOid());
				createInstructionSP.put("MKK_INST_FROM_SUB_OID", secTrans.getSdrInvSubaccNoOid());
				createInstructionSP.put("MKK_INST_TO_SUB_OID", secTrans.getRcvInvSubaccNoOid());
				createInstructionSP.put("MKK_INST_CSD_PRIORITY", FopConstants.KT_DEFAULT_CSD_PRIORITY);
				createInstructionSP.put("MKK_INST_MSG_SEQ_NO", secTrans.getMsgSeqNo());
				createInstructionSP.put("MKK_INST_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				createInstructionSP = ServiceExecuter.execute(createInstructionSP);

				foMatchOrder.setInstructionOid(createInstructionSP.getAsString("MKK_INST_OID"));
				foMatchOrder.setSecTransOid(secTrans.getObjid());
				session.update(foMatchOrder);
				session.flush();
				spin.put("MSG_FUNCTION_OID", ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC)
						.put("MSG_FUNC_CODE", FopConstants.FOP_PURPOSE_MT548_MATCH)).getAsString("MSG_FUNC_OID"));
				boolean hasRequest = false;
				boolean hasRequestForMt544mt546 = false;
				String notifMbrOid = "";
				String reciverBicMbrId = "";

				if (StringUtils.equals(fo.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER)) {
					notifMbrOid = fo.getSdrMbrIdOid();
					reciverBicMbrId = fo.getSdrMbrIdOid();
				}
				else {
					notifMbrOid = fo.getRcvMbrIdOid();
					reciverBicMbrId = fo.getRcvMbrIdOid();
				}

				FopNotifParam tempNotifParam = FopUtil.findFopNotifParam(notifMbrOid);
				if (tempNotifParam != null) {
					if ((tempNotifParam.getMt548().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
							&& !StringUtils.equals(fo.getSdrMbrIdOid(), fo.getRcvMbrIdOid())) ||
							(tempNotifParam.getMt548().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
									&& tempNotifParam.getMt548insideOp().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
									&& StringUtils.equals(fo.getSdrMbrIdOid(), fo.getRcvMbrIdOid()))) {
						spin.put("FOP_MT548_MEMBER_ID", FopUtil.getMbrBicCode(notifMbrOid, KSPConstants.BIC_CODE_CENTER));
						spin.put("PURPOSE", FopConstants.FOP_PURPOSE_MT548_MATCH);
						spin.put("MSG_REF", fo.getFopMsgRef());
						spin.put("RECEIVER_BIC", FopUtil.getMbrBicCode(reciverBicMbrId, KSPConstants.BIC_CODE_CENTER));
						spin.put("RELATED_MSG_REF", matchFo.getFopMsgRef());
						spin.put("FOP_ORDER_OID", fo.getObjid());
						SP notifSP = FopUtil.makeFopOrderNotification(spin);
						createdNotifOid = notifSP.getAsString("NOTIFICATION_OID");
						hasRequest = true;
						MkkLogger.log(MkkLevel.INFO, "KTE20_MATCHING SDR1_MEMBER_MT548, FOP_ORDER_OID: " + fo.getObjid() + " CREATED_NOTIF_OID: "
								+ createdNotifOid + " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID") + "MATCH_FOP_ORDER_OID: " + matchFo.getObjid()
								+ "MT548MATCH icin bildirim cikildi.");
					}
					
					if (((StringUtils.equals(tempNotifParam.getMt544mt546(), KSPConstants.FOP_NOTIF_PARAM_YES)
									&& !StringUtils.equals(fo.getSdrMbrIdOid(), fo.getRcvMbrIdOid())) ||
									(StringUtils.equals(fo.getSdrMbrIdOid(), fo.getRcvMbrIdOid())
											&& StringUtils.equals(tempNotifParam.getMt544mt546insideOp(), KSPConstants.FOP_NOTIF_PARAM_YES)))) {

						MkkLogger.log(MkkLevel.INFO, "KTE20_MATCHING >> FOP_ORDER_OID: " + fo.getObjid() + " icin Mt544mt546 bildirim cikabilir.");
						hasRequestForMt544mt546 = true;
					}
				}

				if (StringUtils.equals(matchFo.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER)) {
					notifMbrOid = matchFo.getSdrMbrIdOid();
					reciverBicMbrId = matchFo.getSdrMbrIdOid();
				}
				else {
					notifMbrOid = matchFo.getRcvMbrIdOid();
					reciverBicMbrId = matchFo.getRcvMbrIdOid();
				}

				tempNotifParam = FopUtil.findFopNotifParam(notifMbrOid);
				if (tempNotifParam != null) {
					if ((tempNotifParam.getMt548().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
							&& !StringUtils.equals(matchFo.getSdrMbrIdOid(), matchFo.getRcvMbrIdOid())) ||
							(tempNotifParam.getMt548().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
									&& tempNotifParam.getMt548insideOp().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
									&& StringUtils.equals(matchFo.getSdrMbrIdOid(), matchFo.getRcvMbrIdOid()))) {
						spin.put("FOP_MT548_MEMBER_ID", FopUtil.getMbrBicCode(notifMbrOid, KSPConstants.BIC_CODE_CENTER));
						spin.put("PURPOSE", FopConstants.FOP_PURPOSE_MT548_MATCH);
						spin.put("MSG_REF", matchFo.getFopMsgRef());
						spin.put("FOP_ORDER_OID", matchFo.getObjid());
						spin.put("RECEIVER_BIC", FopUtil.getMbrBicCode(reciverBicMbrId, KSPConstants.BIC_CODE_CENTER));
						spin.put("RELATED_MSG_REF", matchFo.getFopMsgRef());
						SP notifSP = FopUtil.makeFopOrderNotification(spin);
						createdNotifOid = notifSP.getAsString("NOTIFICATION_OID");
						hasRequest = true;
						MkkLogger.log(MkkLevel.INFO, "KTE20_MATCHING SDR2_MEMBER_MT548, FOP_ORDER_OID: " + matchFo.getObjid() + " CREATED_NOTIF_OID: "
								+ createdNotifOid + " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID") + "MATCH_FOP_ORDER_OID: " + fo.getObjid()
								+ "MT548MATCH icin bildirim cikildi.");
					}

					if (((StringUtils.equals(tempNotifParam.getMt544mt546(), KSPConstants.FOP_NOTIF_PARAM_YES)
					                && !StringUtils.equals(matchFo.getSdrMbrIdOid(), matchFo.getRcvMbrIdOid())) ||
					                (StringUtils.equals(matchFo.getSdrMbrIdOid(), matchFo.getRcvMbrIdOid())
					                        && StringUtils.equals(tempNotifParam.getMt544mt546insideOp(), KSPConstants.FOP_NOTIF_PARAM_YES)))) {

						MkkLogger.log(MkkLevel.INFO, "KTE20_MATCHING >> FOP_ORDER_OID: " + matchFo.getObjid() + " (Matched) icin Mt544mt546 bildirim cikabilir.");
						hasRequestForMt544mt546 = true;
					}
				}

				if (hasRequest) {
					foMatchOrder.setMatchedNotif(KSPConstants.FOP_MATCHED_NOTIF_01);
					session.update(foMatchOrder);
				}
				else
					foMatchOrder.setMatchedNotif(KSPConstants.FOP_MATCHED_NOTIF_02);

				if (!hasRequestForMt544mt546)
					foMatchOrder.setSettledNotif(KSPConstants.FOP_SETTLED_NOTIF_02);

				session.update(foMatchOrder);
				session.flush();

				MkkLogger.log(MkkLevel.INFO, "KTE20_MATCHING, FOP_ORDER_OID: " + fo.getObjid() + " FOP_MATCHED_ORDER_OID: " + foMatchOrder.getObjid()
						+ " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID"));
			}
			session.flush();
		}
		catch (Exception e) {
			try {
				ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(((KSPException) e).getCode());

				SP errorSP = new SP();
				errorSP.put("ERROR_CODE_OID",
						errorCode != null ? errorCode.getObjid() : new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS0_errorCode).getObjid());
				errorSP.put("FOP_ORDER_OID", fo != null ? fo.getObjid() : "FOP_OLSUMADI");
				errorSP.setServiceName(MksServiceEnum.KTE20_FOP_UPDATE_ERROR);
				ServiceExecuter.executeInNewTx(errorSP);
			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, null, ex);
			}

			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.KTE20_FOP_UPDATE_ERROR)
	public SP updateError(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			FopOrder fo = (FopOrder) session.get(FopOrder.class, spin.getAsString("FOP_ORDER_OID"));
			fo.setErrorCodeOid(spin.getAsString("ERROR_CODE_OID"));
			session.update(fo);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}
}