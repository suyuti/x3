package tr.com.mkk.ksp.dvpe;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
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
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.dvpe.internal.DVPEConstants;
import tr.com.mkk.ksp.dvpe.internal.DVPEUtil;
import tr.com.mkk.ksp.fop.orm.FopMatchedOrder;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
/**
 * @author merden
 */
@Component(name = MksComponent.DVPE)
public class SVE20 {

	/**
	 * <b>Servis adi: </b>SVE20_MATCHING_ENGINE <br>
	 * <b>Amac: </b>SVE20 Şartlı Virman Eşleştirme Motoru <br>
	 * <b>Spec: </b>SVE
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=38086212 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SVE20_MATCHING_ENGINE)
	public SP matchingEngine(SP spin) throws KSPException {
		Session session = null;
		Query<?> query = null;
		try {
			session = HibernateUtil.getSession();
			query = session.createQuery("select fo.objid from FopOrder fo where fo.fopType = :fopType and fo.intExtFlag =:flag ");
			query.setParameter("fopType", KSPConstants.FOP_TYPE_UNMATCH);
			query.setParameter("flag", KSPConstants.FOP_SVE_FLAG);
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));
			List list = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			SP processSP = new SP();
			processSP.setServiceName(MksServiceEnum.SVE20_MATCHING_PROCESS);
			for (int i = 0; i < list.size(); i++) {
				SP message = new SP();
				message.put("RECEIVER", KSPConstants.MKK_CODE);
				message.put("SENDER", KSPConstants.MKK_BATCH_USER);
				message.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
				message.put("XML", "No SmartCard is present");
				message.put("SIGN", "");
				message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
				message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
				message.put("SENDER_REFERENCE", "");
				message.put("PURPOSE", DVPEConstants.PURPOSE_SVE20_MATCHING_ENGINE);
				message.put("VERSION", KSPConstants.VERSION);
				message.put("TYPE", KSPConstants.BATCH_MSG_TYPE);
				message.put("MSG_CHANNEL", String.valueOf(BaseConstants.CHANNEL_INTERNAL));
				message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
				message.putAll(ServiceExecuter.executeInNewTx(message));
				processSP.putAll(message);

				processSP.put("FOP_ORDER_OID", (String) list.get(i));
				processSP.put("ORDER_INDEX", i + 1);
				try {
					ServiceExecuter.executeInNewTx(processSP);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, e.getMessage());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SVE20_MATCHING_PROCESS <br>
	 * <b>Amac: </b>SVE20 Şartlı Virman Eşleştirme Süreci <br>
	 * <b>Spec: </b>SVE
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=38086212 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SVE20_MATCHING_PROCESS)
	public SP matchingProcess(SP spin) throws KSPException {
		Session session = null;
		FopOrder matchFo = null;
		FopOrder fo = null;
		try {
			BigDecimal messageSequenceNumber = new BigDecimal(spin.existsKey("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "1");
			String createdNotifOid = "";
			session = HibernateUtil.getSession();
			fo = (FopOrder) session.get(FopOrder.class, spin.getAsString("FOP_ORDER_OID"));
			Message message = (Message) session.get(Message.class, fo.getMsgIdOid());

			String messageFunction = CacheHelper.getCacheByOid(message.getMsgFunctionOid(), MsgFunction.class).getMsgFunction();
			String msgType = CacheHelper.getCacheByOid(message.getMsgTypeOid(), MsgType.class).getMsgType();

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

			if (null != fo.getSdrInvAccOid()) {
				SP accountSP = new SP();
				accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				accountSP.put("MEMBER_ID", sdrMemberId);
				accountSP.put("ACC_NO", sdrMbrAccNo);
				accountSP.put("MIC_CODE", mic);
				accountSP.put("USER_TYPE", userType);
				accountSP.put("MSG_TYPE", msgType);
				accountSP.put("MSG_FUNCTION", messageFunction);
				accountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				ServiceExecuter.execute(accountSP);
			}

			/**
			 * ACCOUNT_VALIDATE_ACCOUNT OR46 Alıcı Kurum Yatırımcı Hesap
			 * Geçerlilik kontrolu yapılır.
			 */
			if (null != fo.getRcvInvAccOid()) {
				SP accountSP = new SP();
				accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				accountSP.put("MEMBER_ID", rcvMemberId);
				accountSP.put("ACC_NO", rcvMbrAccNo);
				accountSP.put("MIC_CODE", mic);
				accountSP.put("USER_TYPE", userType);
				accountSP.put("MSG_TYPE", msgType);
				accountSP.put("MSG_FUNCTION", messageFunction);
				accountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
				ServiceExecuter.execute(accountSP);
			}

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

			SP addDefCodeSP = new SP();
			// (ADD_DEF_CODE , USER_TYPE, MSG_TYPE, MSG_FUNCTION ,
			// SENDER_RECEIVER,MBR_ID)
			addDefCodeSP.put("ADD_DEF_CODE", addDefCode);
			addDefCodeSP.put("MBR_ID", sdrMemberId);
			addDefCodeSP.put("USER_TYPE", userType);
			addDefCodeSP.put("MSG_TYPE", msgType);
			addDefCodeSP.put("MSG_FUNCTION", messageFunction);
			addDefCodeSP.put("SENDER_RECEIVER", "S");
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			ServiceExecuter.execute(addDefCodeSP);

			matchFo = DVPEUtil.getFopMatchItem(fo);

			if (matchFo != null && StringUtils.equals(fo.getFopType(), KSPConstants.FOP_TYPE_UNMATCH)) {
				// create fop logs
				MkkLogger.log(MkkLevel.INFO, "SVE20_MATCHING, FOP_ORDER_OID: " + fo.getObjid() + " MATCHED_FOP_OID: " + matchFo.getObjid()
						+ " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID"));

				spin.put("FOP_MATCH_ORDER_OID", matchFo.getObjid());
				DVPEUtil.insertLog(spin.getAsString("MESSAGE_OID"), fo, KSPConstants.FOP_OPSTAT_DUZELTME_ONAY);
				DVPEUtil.insertLog(spin.getAsString("MESSAGE_OID"), matchFo, KSPConstants.FOP_OPSTAT_DUZELTME_ONAY);
				// update fop orders
				matchFo.setFopType(KSPConstants.FOP_TYPE_MATCH);
				fo.setFopType(KSPConstants.FOP_TYPE_MATCH);
				session.update(fo);
				session.update(matchFo);
				session.flush();

				FopMatchedOrder foMatchOrder = new FopMatchedOrder();
				foMatchOrder.setFopMatchedOrderOid(matchFo.getObjid());
				foMatchOrder.setFopOrderOid(fo.getObjid());
				foMatchOrder.setMatchedDate(new MKKDateTime().getDateTime());
				foMatchOrder.setOpType(KSPConstants.FOP_OPTYPE_AKTIF);
				foMatchOrder.setSettledNotif(KSPConstants.FOP_SETTLED_NOTIF_00);
				foMatchOrder.setDvpNotif(new BigDecimal(KSPConstants.FOP_DVP_NOTIF_00));
				foMatchOrder.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(foMatchOrder);
				session.flush();

				DVPContract dvpContract = new DVPContract();

				dvpContract.setAddDefCodeOid(fo.getAddDefCodeOid());

				dvpContract.setAmount(fo.getCashAmount());
				dvpContract.setCurrCodeOid(fo.getCurrCodeOid());
				// dvpContract.setDvpAmount(dvpAmount);
				dvpContract.setDvpContractNo(DVPEUtil.getNewRef("SEQ_SVE_DVP_CONTRACT_NO"));
				dvpContract.setDvpOpStat(KSPConstants.DVP_OPSTAT_KABULONAY);
				dvpContract.setDvpSource(KSPConstants.DVP_SOURCE_SWIFT);
				dvpContract.setIsinMicOid(fo.getIsinMicOid());
				dvpContract.setIsPieceBlockage(KSPConstants.TRANSFER_IS_NOT_PARTIAL_BLOCKAGE);
				dvpContract.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				dvpContract.setMsgSeqNo(messageSequenceNumber);
				dvpContract.setRcvAccIdOid(fo.getRcvInvAccOid());
				dvpContract.setRcvMbrIdOid(fo.getRcvMbrIdOid());
				dvpContract.setRcvSubAccNoOid(fo.getRcvInvSubAccOid());
				dvpContract.setSdrAccIdOid(fo.getSdrInvAccOid());
				dvpContract.setSdrMbrIdOid(fo.getSdrMbrIdOid());
				dvpContract.setSdrSubAccNoOid(fo.getSdrInvSubAccOid());
				dvpContract.setTransAmount(fo.getTransferAmount());
				dvpContract.setUpdateMsgIdOid(spin.getAsString("MESSAGE_OID"));
				dvpContract.setValorDate(MKKDateTimeUtil.formatAsMKKDate(fo.getValorDate()));
				session.save(dvpContract);
				session.flush();

				String instId = DVPEUtil.getTalimatID();
				SP createInstructionSP = new SP();
				createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				createInstructionSP.put("MKK_INST_ID", instId);
				createInstructionSP.put("MKK_INST_SEQ_NO", "1");// new
																// BigDecimal(orderNo)
				createInstructionSP.put("MKK_INST_CODE_OID", DVPEUtil.findInstructionCodeOid(KSPConstants.EMKT_SARTLI_VIRMAN_BLOKAJ_TALIMATI));
				createInstructionSP.put("MKK_INST_STATUS", KSPConstants.BEKLEYEN);
				createInstructionSP.put("MKK_INST_DATE", MKKDateTimeUtil.formatAsMKKDate(fo.getValorDate()));
				createInstructionSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				createInstructionSP.put("MKK_INST_ADD_DEF_CODE_OID", dvpContract.getAddDefCodeOid());
				createInstructionSP.put("MKK_INST_ISINMIC_OID", dvpContract.getIsinMicOid());
				createInstructionSP.put("MKK_INST_AMOUNT", dvpContract.getTransAmount());
				createInstructionSP.put("MKK_INST_REMAINDER", dvpContract.getTransAmount());
				if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(fo.getValorDate())), new MKKDateTime(true)))
					createInstructionSP.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				else
					createInstructionSP.put("MKK_INST_START_DATE", MKKDateTimeUtil.formatAsMKKDate(fo.getValorDate()));
				createInstructionSP.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
				createInstructionSP.put("MKK_INST_END_DATE", MKKDateTimeUtil.formatAsMKKDate(fo.getLatestExpiryDate()));
				createInstructionSP.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);

				String transferIsPartial = KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER;
				if (StringUtils.equals(fo.getPieceTransfer(), KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER) &&
						StringUtils.equals(matchFo.getPieceTransfer(), KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER))
					transferIsPartial = KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER;

				String priority = "50";
				if (StringUtils.equals(fo.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER))
					priority = fo.getMemberPriority();
				else if (StringUtils.equals(matchFo.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER))
					priority = matchFo.getMemberPriority();

				createInstructionSP.put("MKK_INST_PIECED", transferIsPartial);
				createInstructionSP.put("MKK_INST_PRIORITY", priority);
				createInstructionSP.put("MKK_INST_FROM_MEMBER_OID", fo.getSdrMbrIdOid());
				createInstructionSP.put("MKK_INST_TO_MEMBER_OID", fo.getSdrMbrIdOid());
				createInstructionSP.put("MKK_INST_FROM_ACC_OID", fo.getSdrInvAccOid());
				createInstructionSP.put("MKK_INST_TO_ACC_OID", fo.getSdrInvAccOid());
				createInstructionSP.put("MKK_INST_FROM_SUB_OID", DVPEUtil.getSubAccountFromCode(KSPConstants.SERBEST));
				createInstructionSP.put("MKK_INST_TO_SUB_OID", DVPEUtil.getSubAccountFromCode(KSPConstants.ESBL_SUBACCOUNT));
				createInstructionSP.put("MKK_INST_CSD_PRIORITY", "0");
				createInstructionSP.put("MKK_INST_MSG_SEQ_NO", dvpContract.getMsgSeqNo());
				createInstructionSP.put("MKK_INST_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				createInstructionSP = ServiceExecuter.execute(createInstructionSP);

				foMatchOrder.setInstructionOid(createInstructionSP.getAsString("MKK_INST_OID"));
				foMatchOrder.setDvpContractOid(dvpContract.getObjid());

				session.update(foMatchOrder);
				session.flush();
				spin.put("MSG_FUNCTION_OID",
						ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC)
								.put("MSG_FUNC_CODE", DVPEConstants.PURPOSE_MT548_MATCH_SVE)
								.put("MSG_TYPE_CODE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME)).getAsString("MSG_FUNC_OID"));
				boolean hasRequest = false;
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

				spin.put("FOP_NOTIF_MEMBER_ID", CacheHelper.getCacheByOid(notifMbrOid, Member.class).getMbrId());
				spin.put("FOP_MT548_MEMBER_ID", DVPEUtil.getMbrBicCode(notifMbrOid, KSPConstants.BIC_CODE_CENTER));
				spin.put("PURPOSE", DVPEConstants.PURPOSE_MT548_MATCH_SVE);
				spin.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
				spin.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
				spin.put("MSG_REF", fo.getFopMsgRef());
				spin.put("SVE_NOTIF", true);
				spin.put("RECEIVER_BIC", DVPEUtil.getMbrBicCode(reciverBicMbrId, KSPConstants.BIC_CODE_CENTER));
				spin.put("RELATED_MSG_REF", matchFo.getFopMsgRef());
				spin.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
				SP notifSP = ServiceExecuter.execute(spin);
				createdNotifOid = notifSP.getAsString("NOTIFICATION_OID");
				hasRequest = true;
				MkkLogger.log(MkkLevel.INFO, "SVE20_MATCHING SDR1_MEMBER_MT548, FOP_ORDER_OID: " + fo.getObjid() + " CREATED_NOTIF_OID: "
						+ createdNotifOid + " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID"));

				if (StringUtils.equals(matchFo.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER)) {
					notifMbrOid = matchFo.getSdrMbrIdOid();
					reciverBicMbrId = matchFo.getSdrMbrIdOid();
				}
				else {
					notifMbrOid = matchFo.getRcvMbrIdOid();
					reciverBicMbrId = matchFo.getRcvMbrIdOid();
				}

				spin.put("FOP_NOTIF_MEMBER_ID", CacheHelper.getCacheByOid(notifMbrOid, Member.class).getMbrId());
				spin.put("FOP_MT548_MEMBER_ID", DVPEUtil.getMbrBicCode(notifMbrOid, KSPConstants.BIC_CODE_CENTER));
				spin.put("PURPOSE", DVPEConstants.PURPOSE_MT548_MATCH_SVE);
				spin.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
				spin.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
				spin.put("MSG_REF", matchFo.getFopMsgRef());
				spin.put("FOP_ORDER_OID", matchFo.getObjid());
				spin.put("SVE_NOTIF", true);
				spin.put("RECEIVER_BIC", DVPEUtil.getMbrBicCode(reciverBicMbrId, KSPConstants.BIC_CODE_CENTER));
				spin.put("RELATED_MSG_REF", fo.getFopMsgRef());
				spin.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
				SP notfSP = ServiceExecuter.execute(spin);
				createdNotifOid = notfSP.getAsString("NOTIFICATION_OID");
				hasRequest = true;
				spin.put("FOP_ORDER_OID", fo.getObjid());
				MkkLogger.log(MkkLevel.INFO, "SVE20_MATCHING SDR2_MEMBER_MT548, FOP_ORDER_OID: " + matchFo.getObjid() + " CREATED_NOTIF_OID: "
						+ createdNotifOid + " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID"));

				if (hasRequest) {
					foMatchOrder.setMatchedNotif(KSPConstants.FOP_MATCHED_NOTIF_01);
					session.update(foMatchOrder);
				}
				else
					foMatchOrder.setMatchedNotif(KSPConstants.FOP_MATCHED_NOTIF_02);

				session.update(foMatchOrder);
				session.flush();

			}
			else if (matchFo == null && StringUtils.equals(fo.getFopType(), KSPConstants.FOP_TYPE_UNMATCH)) {

				MkkLogger.log(MkkLevel.INFO,
						"SVE20_UNMATCHING, FOP_ORDER_OID: " + fo.getObjid() + " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID"));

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

				MkkLogger.log(MkkLevel.INFO, "SVE20_UNMATCHING, FOP_ORDER_OID: " + fo.getObjid() + " NOTIF_PARAM_MEMBER: " + notifMbrOid);

				hasRequest = true;
				if (fo.getUnmatchedNotif().equals(KSPConstants.FOP_UNMATCHED_NOTIF_00)) {
					spin.put("FOP_NOTIF_MEMBER_ID", CacheHelper.getCacheByOid(notifMbrOid, Member.class).getMbrId());
					spin.put("FOP_MT548_MEMBER_ID", DVPEUtil.getMbrBicCode(notifMbrOid, KSPConstants.BIC_CODE_CENTER));
					spin.put("PURPOSE", DVPEConstants.PURPOSE_MT548_UNMATCH_SVE);
					spin.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spin.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spin.put("MSG_REF", fo.getFopMsgRef());
					spin.put("RELATED_MSG_REF", "");
					spin.put("SVE_NOTIF", true);
					spin.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
					SP notifSP = ServiceExecuter.execute(spin);
					createdNotifOid = notifSP.getAsString("NOTIFICATION_OID");
					MkkLogger.log(MkkLevel.INFO, "SVE20_UNMATCHING_MT548, FOP_ORDER_OID: " + fo.getObjid() + " CREATED_NOTIF_OID: "
							+ createdNotifOid + " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID"));
				}

				hasRequest = true;
				if (fo.getUnmatchedNotif().equals(KSPConstants.FOP_UNMATCHED_NOTIF_00)) {
					spin.put("FOP_NOTIF_MEMBER_ID", CacheHelper.getCacheByOid(notifOppMbrOid, Member.class).getMbrId());
					spin.put("FOP_MT578_MEMBER_ID", DVPEUtil.getMbrBicCode(notifOppMbrOid, KSPConstants.BIC_CODE_CENTER));
					spin.put("PURPOSE", DVPEConstants.PURPOSE_MT578_ALLEGEMENT_SVE);
					spin.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spin.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spin.put("FOP_ORDER_OID", fo.getObjid());
					spin.put("SVE_NOTIF", true);
					spin.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
					SP notifSP = ServiceExecuter.execute(spin);
					createdNotifOid = notifSP.getAsString("NOTIFICATION_OID");
					MkkLogger.log(MkkLevel.INFO, "SVE20_UNMATCHING_MT578, FOP_ORDER_OID: " + fo.getObjid() + " CREATED_NOTIF_OID: "
							+ createdNotifOid + " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID"));
				}

				if (hasRequest && fo.getUnmatchedNotif().equals(KSPConstants.FOP_UNMATCHED_NOTIF_00)) {
					fo.setUnmatchedNotif(KSPConstants.FOP_UNMATCHED_NOTIF_01);
				}
				else if (!hasRequest && fo.getUnmatchedNotif().equals(KSPConstants.FOP_UNMATCHED_NOTIF_00)) {
					fo.setUnmatchedNotif(KSPConstants.FOP_UNMATCHED_NOTIF_02);
				}

				session.update(fo);
				session.flush();

			}
			session.flush();
		}
		catch (Exception e) {
			try {
				ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(((KSPException) e).getCode());

				SP errorSP = new SP();
				errorSP.put("ERROR_CODE_OID",
						errorCode != null ? errorCode.getObjid() : new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS0_errorCode).getObjid());
				if (fo != null)
					errorSP.put("FOP_ORDER_OID", fo.getObjid());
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

}