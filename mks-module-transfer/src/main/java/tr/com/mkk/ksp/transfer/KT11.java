/*
 * Created on 26.Oca.2004
 *
 */
package tr.com.mkk.ksp.transfer;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.MsgOrderTaxInfos;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Transfer)
public class KT11 {

	public static void validator_TRANSFER(SP spin) throws KSPException {

		// Transfer tipi valid ve dolu mu?
		if (spin.get(TransferConstants.KT_RELATED_MESSAGE_ID) == null) {
			throw new KSPException("Onaylanmak istenen mesaj id tanımlı olmalıdır.");
		}
		else if (spin.get("ORDER_NO") == null) {
			throw new KSPException("Onaylanmak istenen mesaj emir numarası tanımlı olmalıdır.");
		}
		else if (spin.get("MESSAGE_ID") == null) {
			throw new KSPException("Gelen mesaj numarası tanımlı olmalıdır.");
		}
		else if (spin.get("MESSAGE_OID") == null) {
			throw new KSPException("Gelen mesaj numarası tanımlı olmalıdır.");
		}
		else if (spin.get("ORDER_INDEX") == null) {
			throw new KSPException("Kaçıncı emir olduğuna dair bilgi tanımlı olmalıdır.");
		}
		else if (spin.get("PARTIAL_CANCEL") == null) {
			throw new KSPException("Kısmi İptal tanımlı olmalıdır.");
		}

	}

	/**
	 * @param orderSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KT_TRANSFER_CANCEL_REQUEST)
	public SP processOrder_TRANS_CANCEL_REQUEST(SP orderSP) throws KSPException {
		Session session = null;
		try {

			session = HibernateUtil.getSession();

			BigDecimal orderRowNo = new BigDecimal(orderSP.getAsString("ORDER_NO"));

			SP messageIn = new SP();
			messageIn.put("MESSAGE_ID", orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID));
			messageIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			messageIn = ServiceExecuter.execute(messageIn);

			if (messageIn.isEmpty()) {
				throw new KSPException(ErrorConstants.M015_errorCode, "");
			}

			SecTransEntry cancelledOrder = (SecTransEntry) TransferUtil
					.getTransferInformation(orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID), orderRowNo.intValue()).clone();

			try {

				// gelir vergisi değişkenleri
				MsgOrderTaxInfos cancelledMsgOrderTaxInfos = TransferUtil
						.getMsgOrderTaxInfos(orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID), orderRowNo.intValue());
				MsgOrderTaxInfos msgOrderTaxInfos = new MsgOrderTaxInfos();

				BigDecimal orderAmount = cancelledOrder.getTransAmount();

				SP privilage = new SP();

				privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
				privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
				privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
				privilage.put("MBR_ID_OID", cancelledOrder.getSdrMbrIdOid());

				TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

				SP securitySP = new SP();
				SP securitySPout;
				securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				securitySP.put("ISIN_MIC_OID", cancelledOrder.getIsinMicOid());

				securitySPout = ServiceExecuter.execute(securitySP);
				securitySP.putAll(securitySPout);

				SP senderMemberSP = new SP();
				SP senderMemberSPout;
				senderMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				senderMemberSP.put("OID", cancelledOrder.getSdrMbrIdOid());

				senderMemberSPout = ServiceExecuter.execute(senderMemberSP);
				senderMemberSP.putAll(senderMemberSPout);

				SP receiverMemberSP = new SP();
				SP receiverMemberSPout;
				receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				receiverMemberSP.put("OID", cancelledOrder.getRcvMbrIdOid());

				receiverMemberSPout = ServiceExecuter.execute(receiverMemberSP);
				receiverMemberSP.putAll(receiverMemberSPout);

				String invRegistrationFlag = CacheUtil.getGeneralParamByKeyCode("INVESTOR_COM_RECORD", "").getKeyValue();
				boolean anonymous = invRegistrationFlag.contains(cancelledOrder.getRcvRegNo() == null ? "  " : cancelledOrder.getRcvRegNo().toString())
						&& KSPConstants.TRANSFER_REASON_MEVZUAT.equals(cancelledOrder.getTransReason().toString());

				String rcvInvestorSubAccNo = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(cancelledOrder.getRcvInvSubaccNoOid()).getAsString("subAccCode");
				String sdrInvestorSubAccNo = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(cancelledOrder.getSdrInvSubaccNoOid()).getAsString("subAccCode");

				SP senderMemberValidSP = new SP();
				SP senderMemberValidSPout;
				senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				senderMemberValidSP.put("MBR_OID", cancelledOrder.getSdrMbrIdOid());
				senderMemberValidSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
				senderMemberValidSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				senderMemberValidSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
				senderMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				senderMemberValidSP.put("MIC_CODE", securitySP.getAsString("MIC"));
				senderMemberValidSP.put("KIMLIKSIZ_HESAP_KISITI", anonymous);
				senderMemberValidSP.put("RCV_INVESTOR_SUB_ACC_NO", rcvInvestorSubAccNo);
				senderMemberValidSP.put("SENDER_INVESTOR_SUB_ACC_NO", sdrInvestorSubAccNo);

				senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
				senderMemberValidSP.putAll(senderMemberValidSPout);

				String senderAccountNo = orderSP.getAsString("SENDER_ACCOUNT");
				String senderMember = orderSP.getAsString("SENDER_MEMBER");
				if (StringUtils.isNotEmpty(senderAccountNo) && StringUtils.isNotEmpty(senderMember)) {
					SP spIn = new SP();
					SP spOut;
					spIn.put("ACC_NO", senderAccountNo);
					spIn.put("MEMBER_ID", senderMember);
					spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					spOut = ServiceExecuter.execute(spIn);

					if (spOut.existsKey("ACC_OP_STAT")) {
						String accOpStat = spOut.getAsString("ACC_OP_STAT");
						if (StringUtils.isNotEmpty(accOpStat) && accOpStat.equals(KSPConstants.HESAP_ISLEM_DURUM_KAPALI)) {
							throw new KSPException(ErrorConstants.Y077_errorCode, " Kapalı hesaba kıymetler geri transfer edilemez.");
						}
					}
				}

				// Gönderen Üye Kodu, KIYMET TRANSFER KONTROL listesindeki mesaj
				// ID + emir sıra numarasına ait
				// gönderen aracı kurum kodu ile aynı olmalıdır. Hata
				// kodu=”KT35”
				if (!orderSP.getAsString("SENDER_MEMBER").equals(senderMemberSP.getAsString("MBR_ID"))) {
					throw new KSPException(ErrorConstants.KT35_errorCode, " İlgili emri gönderen üye ile mesajı gönderen üye kodu aynı değil.");
				}

				// Tamamı gerçekleşmiş bir işlemin iptali yapılırken
				// "Gerçekleşen kısım iptal edilmesin" seçeneği seçilemez
				// GErçekleşen adeti 0 olan işlemin iptali yapılırken
				// "Gerçekleşen kısım iptal edilmesin" seçeneği seçilemez
				SecTransEntry relatedOrder = TransferUtil.getTransferInformation(orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID),
						orderRowNo.intValue());
				SP relatedInstructionSP = TransferUtil.call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(relatedOrder.getMsgIdOid(),
						relatedOrder.getMsgSeqNo().toString());
				if (orderSP.getAsString("PARTIAL_CANCEL").equals(KSPConstants.ORDER_IS_NOT_PARTIAL_COMPLETED)) {
					if (relatedOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_COMPLETED)) {
						for (int j = 0; j < relatedInstructionSP.getSize("INST_TABLE"); j++) {

							if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
									.equals(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI)
											.getAsString("MKK_INST_CODE_OID"))) {
								if (new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"))
										.compareTo(new BigDecimal(0)) == 0) {
									throw new KSPException(ErrorConstants.KT63_errorCode, "Gerçekleşen kısım iptal edilmesin seçeneği seçilemez");
								}
								if (new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"))
										.equals(new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER")))) {
									throw new KSPException(ErrorConstants.KT65_errorCode, "Gerçekleşen kısım iptal edilmesin seçeneği seçilemez");
								}

							}
						}
					}

				}

				if (cancelledOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_REFUSE)) {
					throw new KSPException(ErrorConstants.M071_errorCode, "durum kodu RO olmamalıdır.");
				}

				if (orderSP.getAsString("PARTIAL_CANCEL").equals(KSPConstants.ORDER_IS_PARTIAL_COMPLETED)) {
					SP receiverMemberValidSP = new SP();
					SP receiverMemberValidSPout;
					receiverMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
					receiverMemberValidSP.put("MBR_OID", cancelledOrder.getRcvMbrIdOid());
					receiverMemberValidSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
					receiverMemberValidSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
					receiverMemberValidSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
					receiverMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
					receiverMemberValidSP.put("MIC_CODE", securitySP.getAsString("MIC"));
					receiverMemberValidSP.put("KIMLIKSIZ_HESAP_KISITI", anonymous);
					receiverMemberValidSP.put("RCV_INVESTOR_SUB_ACC_NO", rcvInvestorSubAccNo);
					receiverMemberValidSP.put("SENDER_INVESTOR_SUB_ACC_NO", sdrInvestorSubAccNo);

					receiverMemberValidSPout = ServiceExecuter.execute(receiverMemberValidSP);
					receiverMemberValidSP.putAll(receiverMemberValidSPout);

					SP senderAccountSP = new SP();
					SP senderAccountSPout;
					senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					senderAccountSP.put("OID", cancelledOrder.getSdrInvAccNoOid());

					senderAccountSPout = ServiceExecuter.execute(senderAccountSP);

					SP senderAccountValidSP = new SP();
					SP senderAccountValidSPout = null;
					SP receiverAccountSP;
					SP receiverAccountSPout;
					try {
						senderAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
						senderAccountValidSP.put("ACC_OID", cancelledOrder.getSdrInvAccNoOid().toString());
						senderAccountValidSP.put("MIC_CODE", securitySP.getAsString("MIC"));
						senderAccountValidSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
						senderAccountValidSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
						senderAccountValidSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
						senderAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

						try {
							senderAccountValidSPout = ServiceExecuter.execute(senderAccountValidSP);
						}
						catch (KSPException e) {
							if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, senderAccountSPout.getAsString("ACC_NO"))
									&& (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
								MkkLogger.log(MkkLevel.WARN, null, e);
							}
							else
								throw e;
						}

						senderAccountValidSP.putAll(senderAccountValidSPout);
						senderAccountSP.putAll(senderAccountSPout);

						receiverAccountSP = new SP();
						receiverAccountSPout = null;
						receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
						receiverAccountSP.put("ACC_OID", cancelledOrder.getRcvInvAccNoOid().toString());
						receiverAccountSP.put("MIC_CODE", securitySP.getAsString("MIC"));
						receiverAccountSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
						receiverAccountSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
						receiverAccountSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
						receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);

						try {
							receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
						}
						catch (KSPException e) {
							if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(cancelledOrder.getRcvInvAccNoOid().toString()))
							        && (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
								MkkLogger.log(MkkLevel.WARN, null, e);
							}
							else
								throw e;
						}
						receiverAccountSP.putAll(receiverAccountSPout);
					}
					catch (KSPException e) {
						TransferUtil.checkKSPErrorForYTM(cancelledOrder.getSdrMbrIdOid(), cancelledOrder.getRcvMbrIdOid(), cancelledOrder.getSdrInvAccNoOid(), cancelledOrder.getRcvInvAccNoOid(), cancelledOrder.getTransReason(),true, e);
					}
				}

				cancelledOrder.setOrderType(KSPConstants.ORDER_TYPE_CANCEL);
				cancelledOrder.setRelatedSecTransEntry(cancelledOrder.getObjid());
				cancelledOrder.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				cancelledOrder.setMsgSeqNo(new BigDecimal(orderSP.getAsString("ORDER_INDEX")));
				cancelledOrder.setTransAmount(orderAmount);
				cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_ENTER);

				if (orderSP.getAsString("PARTIAL_CANCEL").equals(KSPConstants.ORDER_IS_NOT_PARTIAL_COMPLETED)) {
					cancelledOrder.setPartialCompleted(KSPConstants.ORDER_IS_NOT_PARTIAL_COMPLETED);
				}
				else {
					cancelledOrder.setPartialCompleted(KSPConstants.ORDER_IS_PARTIAL_COMPLETED);
				}
				if (orderSP.existsKey("DESCRIPTION"))
					cancelledOrder.setTransferComment(orderSP.getAsString("DESCRIPTION"));

				String today = (new MKKDateTime(true)).toString();
				cancelledOrder.setValorDate(today);
				cancelledOrder.setLatestDate(today);
				cancelledOrder.setTransDate(today);

				// gelir vergisi değişkenleri
				if (cancelledMsgOrderTaxInfos.getObjid() != null) {
					msgOrderTaxInfos.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
					msgOrderTaxInfos.setMsgSeqNo(new BigDecimal(orderSP.getAsString("ORDER_INDEX")));
					msgOrderTaxInfos.setPurchasingCost(cancelledMsgOrderTaxInfos.getPurchasingCost());
					msgOrderTaxInfos.setPurchasingDate(cancelledMsgOrderTaxInfos.getPurchasingDate());
					msgOrderTaxInfos.setSenderInvsTaxNo(cancelledMsgOrderTaxInfos.getSenderInvsTaxNo());
					msgOrderTaxInfos.setTaxRate(cancelledMsgOrderTaxInfos.getTaxRate());
					msgOrderTaxInfos.setRecordStatus(KSPConstants.ACTIVE);

					session.save(msgOrderTaxInfos);
				}

				cancelledOrder.setConfirmMsgIdOid(null);
				cancelledOrder.setAcceptMsgIdOid(null);

				session.save(cancelledOrder);
				session.flush();

				// İptal edilmek istenen emre iptal istek kaydı düşülüyor..
				relatedOrder.setCanceledSecTransOid(cancelledOrder.getObjid());
				session.update(relatedOrder);
				session.flush();
				TransferUtil.call_NOTIFICATION(orderSP, orderSP.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				// mesajı gönderen işlemin yetkisinin sonuna kadar devam
				// etmesini istemiş mi ??

			}
			catch (KSPException e) {
				TransferUtil.call_NOTIFICATION(orderSP, orderSP.getAsString("ORDER_INDEX"), e.getCode(), e.getMessage());
				ExceptionHandler.throwException(e);
			}

			if (orderSP.getAsString(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG).equals(TransferConstants.PROCESS_TO_END_FLAG_IS_TRUE)) {
				// Mesajı gönderenin mesajı onaylamaya yetkisi varmı ???
				// Mesajı onaylamaya yetkisi varsa onaylamaya devam edilecek..
				SP privilageConfirm = new SP();

				privilageConfirm.put("USER_CODE", orderSP.getAsString("SENDER"));
				privilageConfirm.put("MSG_TYPE", orderSP.getAsString("TYPE"));

				privilageConfirm.put("MSG_PURPOSE", TransferConstants.PURPOSE_CONFIRM_TRANS);
				privilageConfirm.put("MBR_ID", orderSP.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER));

				try {
					TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilageConfirm);

					orderSP.put(TransferConstants.MESSAGE_PURPOSE, TransferConstants.PURPOSE_CONFIRM_TRANS);

					/**
					 * # ACCESS_CONTROL_GET_DEFINED_MSG_FUNC #input:MSG_FUNC_CODE output:MSG_FUNC_OID,MSG_FUNC_CODE #input:MSG_FUNC_OID output:MSG_FUNC_OID,MSG_FUNC_CODE #input:MSG_TYPE_OID
					 * output:MSG_FUNC_LIST
					 */
					orderSP.put(TransferConstants.KT_PRIVILAGE_OK, TransferConstants.CHECK_FLAG_IS_TRUE);
					SP msgFunction = new SP();
					msgFunction.put("MSG_FUNC_CODE", TransferConstants.PURPOSE_CONFIRM_TRANS);

					msgFunction.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
					SP msgFunctionOut = ServiceExecuter.execute(msgFunction);

					orderSP.put(TransferConstants.MESSAGE_FUNCTION_OID, msgFunctionOut.getAsString("MSG_FUNC_OID"));

					TransferUtil.call_SERVICE_KT(orderSP, Integer.parseInt(orderSP.getAsString("ORDER_INDEX")),
							orderSP.getAsString(TransferConstants.MESSAGE_MESSAGE_ID),
							orderSP.getAsString("ORDER_INDEX"), "", MksServiceEnum.KT_CONFIRM_TRANSFER, orderSP, TransferConstants.CHECK_FLAG_IS_FALSE,
							TransferConstants.KT_IN_EXISTING_TX);
				}
				catch (KSPException e) {
					// Yetkisi yok demektir işlemin devamına gerek yok...
					// Yetkisi olmadığı için exception throw etmiyoruz.
					if (e.getCode().equals(ErrorConstants.MY04_errorCode)) {
						MkkLogger.log(MkkLevel.WARN, null, e);
					}
					else {
						throw e;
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