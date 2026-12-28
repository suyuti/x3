/*
 * Created on 27.Oca.2004
 *
 */
package tr.com.mkk.ksp.transfer;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APP_OR_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFUSE_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RELATED_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KT_PROCESS_TO_END_AUTH_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RELATED_MSG_ID;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.MsgOrderTaxInfos;
import tr.com.mkk.ksp.transfer.orm.SecAcceptancePolicy;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Transfer)
public class KT18 {
	private static final String RET = "R";


	/**
	 * Kıymet Transfer işlemlerinde ilk red işlevinin yapılmasında kullanılan method
	 * 
	 * @param SP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KT_FIRST_REFUSE_TRANSFER)
	public SP processOrder_FIRST_REFUSE_TRANS(SP orderSP) throws KSPException {

		Session session = null;

		try {
			try {
				validator_TRANSFER(orderSP);
				session = HibernateUtil.getSession();

				// ilgili mesaj numarası
				String relatedMessageId = orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID);

				// ilgili mesaja ilişkin bilgiler...
				SP messageIn = new SP();
				messageIn.put("MESSAGE_ID", relatedMessageId);
				TransferUtil.call_GET_MESSAGE(messageIn);

				String orderIndex = orderSP.getAsString("ORDER_INDEX");
				Integer relatedOrderRowNo = Integer.valueOf(orderSP.getAsString("ORDER_NO"));
				String description = orderSP.getAsString("DESCRIPTION");

				// İlgili emirin bilgileri
				SecTransEntry cancelledOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderRowNo.intValue());
				// bir önceki mesaja ilişkin bilgiler alınır.
				SP message = new SP();
				message.put("MESSAGE_ID", relatedMessageId);
				message.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
				message = ServiceExecuter.execute(message);

				orderSP.put("REL_PREPARATION_DATE", message.getAsString("PREPARATION_DATE"));
				orderSP.put("REL_SENDER_REFERENCE", message.getAsString("SENDER_REFERENCE"));
				// emrin gönderen bilgisi
				SP member = new SP();
				member.put("OID", cancelledOrder.getSdrMbrIdOid().toString());
				member.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				member = ServiceExecuter.execute(member);

				orderSP.put("REL_MBR_ID", member.getAsString("MBR_ID"));
				// İlgili mesajı gönderenin Kıymet Transferin alıcısı için
				// yetkisi var mı?
				SP privilage = new SP();

				privilage.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
				privilage.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				privilage.put("MSG_PURPOSE", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
				privilage.put("MBR_ID_OID", cancelledOrder.getRcvMbrIdOid());

				TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

				if (!(cancelledOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_CONFIRM)
						|| cancelledOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_SEND_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE))) {
					throw new KSPException(ErrorConstants.M081_errorCode, "İlgili emirin statüsü Onay veya Düzeltme değil.");
				}

				/**
				 * OR50 ABS Kontrol Servisi-fyesiltas
				 */
				SP controlSP = new SP();
				controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
				controlSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				controlSP.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
				controlSP.put("FROM_MBR_ID_OID", cancelledOrder.getSdrMbrIdOid().toString());
				controlSP.put("FROM_CSD_ACC_ID_OID", cancelledOrder.getSdrInvAccNoOid().toString());
				controlSP.put("ISIN_MIC_OID", cancelledOrder.getIsinMicOid());
				controlSP.put("TO_CSD_ACC_ID_OID", cancelledOrder.getRcvInvAccNoOid());
				controlSP.put("TRANSFER_REASON", cancelledOrder.getTransReason());
				ServiceExecuter.execute(controlSP);

				cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_FIRST_REFUSE);
				cancelledOrder.setTransferComment(description);
				session.update(cancelledOrder);
				session.flush();
				// Notification'a bildirim yapılacak...
				TransferUtil.call_NOTIFICATION(orderSP,
						orderIndex,
				        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
			catch (KSPException e) {
				orderSP.put("PURPOSE", TransferConstants.PURPOSE_FIRST_REFUSE);
				orderSP.put("MSG_FUNCTION", TransferConstants.PURPOSE_FIRST_REFUSE);
				orderSP.put("MSG_FUNCTION_OID",
						TransferUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(TransferConstants.PURPOSE_FIRST_REFUSE).getAsString("MSG_FUNC_OID"));
				TransferUtil.call_NOTIFICATION(orderSP,
						orderSP.getAsString("ORDER_INDEX"),
						e.getCode(),
						e.getMessage());
				throw e;
			}

			// RED ONAY AŞAMASINA GEÇİŞ
			// mesajı gönderen işlemin yetkisinin sonuna kadar devam etmesini
			// istemiş mi ??
			if (orderSP.getAsString(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG).equals(TransferConstants.PROCESS_TO_END_FLAG_IS_TRUE)) {
				// Mesajı gönderenin mesajı onaylamaya yetkisi varmı ???
				// Mesajı onaylamaya yetkisi varsa onaylamaya devam edilecek..
				SP privilageRefuse = new SP();

				privilageRefuse.put("USER_CODE", orderSP.getAsString("SENDER"));
				privilageRefuse.put("MSG_TYPE", orderSP.getAsString("TYPE"));
				privilageRefuse.put("MSG_PURPOSE", TransferConstants.PURPOSE_REFUSE);
				privilageRefuse.put("MBR_ID", orderSP.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER));

				try {
					TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilageRefuse);

					orderSP.put(TransferConstants.MESSAGE_PURPOSE, TransferConstants.PURPOSE_REFUSE);

					/**
					 * # ACCESS_CONTROL_GET_DEFINED_MSG_FUNC #input:MSG_FUNC_CODE output:MSG_FUNC_OID,MSG_FUNC_CODE #input:MSG_FUNC_OID output:MSG_FUNC_OID,MSG_FUNC_CODE #input:MSG_TYPE_OID
					 * output:MSG_FUNC_LIST
					 */
					SP orderResult = new SP();
					SP msgFunction = new SP();
					msgFunction.put("MSG_FUNC_CODE", TransferConstants.PURPOSE_REFUSE);
					msgFunction.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);

					SP msgFuntionOut = ServiceExecuter.executeInNewTx(msgFunction);

					orderSP.put(TransferConstants.MESSAGE_FUNCTION_OID, msgFuntionOut.getAsString("MSG_FUNC_OID"));

					TransferUtil.call_SERVICE_KT(orderSP,
							Integer.parseInt(orderSP.getAsString("ORDER_INDEX")),
							orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID),
							orderSP.getAsString("ORDER_NO"),
							orderSP.getAsString("DESCRIPTION"),
							MksServiceEnum.KT_REFUSE_TRANSFER,
							orderResult,
							TransferConstants.CHECK_FLAG_IS_FALSE,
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
		finally {

		}
		return new SP();
	}

	/**
	 * Kıymet Transfer ilk kabul işlemleri için kullanılacak service
	 * 
	 * @param SP
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.KT_FIRST_ACCEPT_TRANSFER)
	public SP processOrder_FIRST_ACCEPT_TRANS(SP orderSP) throws KSPException {
		Session session = null;

		try {
			try {
				validator_TRANSFER(orderSP);
				String relatedMessageId = orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID);
				String orderIndex = orderSP.getAsString("ORDER_INDEX");
				Integer relatedOrderRowNo = Integer.valueOf(orderSP.getAsString("ORDER_NO"));
				String description = orderSP.getAsString("DESCRIPTION");
				String rcvInvestorSubAccNo = null;

				session = HibernateUtil.getSession();
				// ilgili mesaja ilişkin bilgiler...
				SP messageIn = new SP();
				messageIn.put("MESSAGE_ID", relatedMessageId);
				TransferUtil.call_GET_MESSAGE(messageIn);

				// orderRowNo = new Integer(1);

				// ilgili emir bilgileri
				SecTransEntry newCancelOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderRowNo.intValue());

				// İlgili mesajı gönderenin göndermeye yetkisi var mı?
				SP privilage = new SP();

				privilage.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
				privilage.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				privilage.put("MSG_PURPOSE", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
				privilage.put("MBR_ID_OID", newCancelOrder.getRcvMbrIdOid());

				TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
				// MIC kodu bulunur
				SP securitySP = new SP();
				SP securitySPout;
				securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				securitySP.put("ISIN_MIC_OID", newCancelOrder.getIsinMicOid());
				securitySPout = ServiceExecuter.execute(securitySP);
				securitySP.putAll(securitySPout);

				if (!(newCancelOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_CONFIRM)
						|| newCancelOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_SEND_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE))) {
					throw new KSPException(ErrorConstants.M081_errorCode, "İlgili emirin statüsü ONAY veya DÜZELTME değil.");
				}

				// Gönderen Yatırımcı Hesabının işlem durumu ‘A’ aktif olmalı ve
				// Hesabın Yasaklılık Durumu “N: Normal Yasaksız” olmalıdır.
				// Değil ise Hata kodu= “Y051”

				String invRegistrationFlag = CacheUtil.getGeneralParamByKeyCode("INVESTOR_COM_RECORD", "").getKeyValue();
				boolean anonymous = invRegistrationFlag.contains(newCancelOrder.getRcvRegNo() == null ? "  " : newCancelOrder.getRcvRegNo().toString())
						&& KSPConstants.TRANSFER_REASON_MEVZUAT.equals(newCancelOrder.getTransReason().toString());

				rcvInvestorSubAccNo = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(newCancelOrder.getRcvInvSubaccNoOid()).getAsString("subAccCode");
				String sdrInvestorSubAccNo = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(newCancelOrder.getSdrInvSubaccNoOid()).getAsString("subAccCode");

				SP senderAccountSP = new SP();
				SP senderAccountSPout;
				senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				senderAccountSP.put("OID", newCancelOrder.getSdrInvAccNoOid());

				senderAccountSPout = ServiceExecuter.execute(senderAccountSP);

				SP senderAccountValidSP = new SP();
				SP senderAccountValidSPout = null;
				SP receiverAccountSP = new SP();
				SP receiverAccountSPout = new SP();
				
				try{
				senderAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				senderAccountValidSP.put("ACC_OID", newCancelOrder.getSdrInvAccNoOid().toString());
				senderAccountValidSP.put("MIC_CODE", securitySP.getAsString("MIC"));
				senderAccountValidSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
				senderAccountValidSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				senderAccountValidSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
				senderAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				senderAccountValidSP.put("KIMLIKSIZ_HESAP_KISITI", anonymous);
				senderAccountValidSP.put("RCV_INVESTOR_SUB_ACC_NO", rcvInvestorSubAccNo);
				senderAccountValidSP.put("SENDER_INVESTOR_SUB_ACC_NO", sdrInvestorSubAccNo);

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


				receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				receiverAccountSP.put("ACC_OID", newCancelOrder.getRcvInvAccNoOid().toString());
				receiverAccountSP.put("MIC_CODE", securitySP.getAsString("MIC"));
				receiverAccountSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
				receiverAccountSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				receiverAccountSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
				receiverAccountSP.put("KIMLIKSIZ_HESAP_KISITI", anonymous);
				receiverAccountSP.put("RCV_INVESTOR_SUB_ACC_NO", rcvInvestorSubAccNo);
				receiverAccountSP.put("SENDER_INVESTOR_SUB_ACC_NO", sdrInvestorSubAccNo);
				if (newCancelOrder.getOrderType().equals(KSPConstants.ORDER_TYPE_CANCEL))
					receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				else
					receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);

				try {
					receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
				}
				catch (KSPException e) {
					if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(newCancelOrder.getRcvInvAccNoOid().toString()))
					        && (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
						MkkLogger.log(MkkLevel.WARN, null, e);
					}
					else
						throw e;
				}
				}
				catch(KSPException e) {
					TransferUtil.checkKSPErrorForYTM(newCancelOrder.getSdrMbrIdOid(), newCancelOrder.getRcvMbrIdOid(), newCancelOrder.getSdrInvAccNoOid(), newCancelOrder.getRcvInvAccNoOid(), newCancelOrder.getTransReason(),true, e);
				}

				receiverAccountSP.putAll(receiverAccountSPout);

				/**
				 * OR50 ABS Kontrol Servisi-fyesiltas
				 */
				SP controlSP = new SP();
				controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
				controlSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				controlSP.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
				controlSP.put("FROM_MBR_ID_OID", newCancelOrder.getSdrMbrIdOid().toString());
				controlSP.put("FROM_CSD_ACC_ID_OID", newCancelOrder.getSdrInvAccNoOid().toString());
				controlSP.put("ISIN_MIC_OID", newCancelOrder.getIsinMicOid());
				controlSP.put("TO_CSD_ACC_ID_OID", newCancelOrder.getRcvInvAccNoOid());
				controlSP.put("TRANSFER_REASON", newCancelOrder.getTransReason());
				ServiceExecuter.execute(controlSP);

				// KT10 Mesajına ait onaylanan Emir sıra numaraları için ilgili
				// mesajda aşağıdaki kontroller ve işlemler yapılır
				if (newCancelOrder.getOrderType().equals(KSPConstants.ORDER_TYPE_NEW_ENTER)) {
					// Onaylanan emir sıra numarasının son gerçekleşme zamanı
					// bitmemiş olmalıdır. Hata kodu= “KT26”
					if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(newCancelOrder.getLatestDate()), new MKKDateTime(true))) {
						throw new KSPException(ErrorConstants.KT26_errorCode, "İlgili emirin gerçekleşme zamanı geçmiş durumda.");
					}
					if (MKKDateTimeUtil.isBeforeTime(new MKKDateTime(newCancelOrder.getLatestTime()), new MKKDateTime(false)))
						throw new KSPException(ErrorConstants.T005_errorCode, "");

					newCancelOrder.setOpStat(KSPConstants.ORDER_STATUE_FIRST_ACCEPT);
					newCancelOrder.setTransferComment(description);
					session.update(newCancelOrder);
					session.flush();
				}

				// KT11 Mesajına ait onaylanan Emir sıra numaraları için ilgili
				// mesajda aşağıdaki kontroller ve işlemler yapılır
				if (newCancelOrder.getOrderType().equals(KSPConstants.ORDER_TYPE_CANCEL)) {

					SecTransEntry cancelOrder = TransferUtil.getTransferInformation(newCancelOrder.getRelatedSecTransEntry());

					// İlgili talimatlar bulunuyor
					TransferUtil.call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(cancelOrder.getMsgIdOid(), cancelOrder.getMsgSeqNo().toString());

					if (newCancelOrder.getPartialCompleted().equals(KSPConstants.ORDER_IS_PARTIAL_COMPLETED)) {

						newCancelOrder.setOpStat(KSPConstants.ORDER_STATUE_FIRST_ACCEPT);
						session.update(newCancelOrder);
						session.flush();
					}
				}
				// Notification'a bildirim yapılacak...
				TransferUtil.call_NOTIFICATION(orderSP,
						orderIndex,
				        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

				if (orderSP.existsKey(TransferConstants.KT_FROM_TVS))
					TransferUtil.makeTVSNotif(orderSP,
					        orderIndex,
					        TransferConstants.PURPOSE_FIRST_ACCEPT,
					        TransferConstants.PURPOSE_FIRST_ACCEPT_TRANS_TVS_NOTIF,
					        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
			catch (KSPException e) {
				TransferUtil.call_NOTIFICATION(orderSP,
						orderSP.getAsString("ORDER_INDEX"),
						e.getCode(),
						e.getMessage());

				if (orderSP.existsKey(TransferConstants.KT_FROM_TVS))
					TransferUtil.makeTVSNotif(orderSP,
					        orderSP.getAsString("ORDER_INDEX"),
					        TransferConstants.PURPOSE_FIRST_ACCEPT,
					        TransferConstants.PURPOSE_FIRST_ACCEPT_TRANS_TVS_NOTIF,
					        e.getCode(),
					        e.getMessage());
				throw e;
			}
			// KABUL ONAY AŞAMASINA GEÇİŞ
			// mesajı gönderen işlemin yetkisinin sonuna kadar devam etmesini
			// istemiş mi ??
			if (orderSP.getAsString(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG).equals(TransferConstants.PROCESS_TO_END_FLAG_IS_TRUE)) {
				// Mesajı gönderenin mesajı onaylamaya yetkisi varmı ???
				// Mesajı onaylamaya yetkisi varsa onaylamaya devam edilecek..
				SP privilageAccept = new SP();

				privilageAccept.put("USER_CODE", orderSP.getAsString("SENDER"));
				privilageAccept.put("MSG_TYPE", orderSP.getAsString("TYPE"));
				privilageAccept.put("MSG_PURPOSE", TransferConstants.PURPOSE_ACCEPT);
				privilageAccept.put("MBR_ID", orderSP.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER));

				try {
					TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilageAccept);

					orderSP.put(TransferConstants.MESSAGE_PURPOSE, TransferConstants.PURPOSE_ACCEPT);

					/**
					 * # ACCESS_CONTROL_GET_DEFINED_MSG_FUNC #input:MSG_FUNC_CODE output:MSG_FUNC_OID,MSG_FUNC_CODE #input:MSG_FUNC_OID output:MSG_FUNC_OID,MSG_FUNC_CODE #input:MSG_TYPE_OID
					 * output:MSG_FUNC_LIST
					 */
					SP orderResult = new SP();
					SP msgFunction = new SP();
					msgFunction.put("MSG_FUNC_CODE", TransferConstants.PURPOSE_ACCEPT);
					msgFunction.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);

					SP msgFuntionOut = ServiceExecuter.executeInNewTx(msgFunction);

					orderSP.put(TransferConstants.MESSAGE_FUNCTION_OID, msgFuntionOut.getAsString("MSG_FUNC_OID"));

					TransferUtil.call_SERVICE_KT(orderSP,
							Integer.parseInt(orderSP.getAsString("ORDER_INDEX")),
							orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID),
							orderSP.getAsString("ORDER_NO"),
							orderSP.getAsString("DESCRIPTION"),
							MksServiceEnum.KT_ACCEPT_TRANSFER,
							orderResult,
							TransferConstants.CHECK_FLAG_IS_FALSE,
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
		finally {

		}
		return new SP();
	}

	/**
	 * Kıymet Transfer red işlemleri için kullanılacak service
	 * 
	 * @param SP
	 * @throws Exception
	 */

	@MksService(serviceName = MksServiceEnum.KT_REFUSE_TRANSFER)
	public SP processOrder_REFUSE_TRANS(SP orderSP) throws Exception {
		Session session = null;

		try {
			boolean makeValidation = orderSP.existsKey(TransferConstants.CHECK_FLAG) ? orderSP.getAsString(TransferConstants.CHECK_FLAG).equals(TransferConstants.CHECK_FLAG_IS_TRUE) : true;
			if (makeValidation)
				validator_TRANSFER(orderSP);

			session = HibernateUtil.getSession();

			String relatedMessageId = orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID);
			// ilgili mesaja ilişkin bilgiler...
			SP messageIn = new SP();
			messageIn.put("MESSAGE_ID", relatedMessageId);
			TransferUtil.call_GET_MESSAGE(messageIn);

			String orderIndex = orderSP.getAsString("ORDER_INDEX");
			Integer relatedOrderRowNo = Integer.valueOf(orderSP.getAsString("ORDER_NO"));
			String description = orderSP.getAsString("DESCRIPTION");

			// ilgili order bilgileri alınıyor....
			SecTransEntry cancelledOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderRowNo.intValue());

			// GELİR VERGİSİ DEĞİŞKENLERİ
			MsgOrderTaxInfos msgOrderTaxInfos = TransferUtil.getMsgOrderTaxInfos(relatedMessageId, relatedOrderRowNo.intValue());
			if (msgOrderTaxInfos.getPurchasingCost() != null)
				orderSP.put(TransferConstants.KT_PURCHASING_COST, msgOrderTaxInfos.getPurchasingCost().toString());
			if (msgOrderTaxInfos.getPurchasingDate() != null)
				orderSP.put(TransferConstants.KT_PURCHASING_DATE, msgOrderTaxInfos.getPurchasingDate());
			if (msgOrderTaxInfos.getTaxRate() != null)
				orderSP.put(TransferConstants.KT_TAX_RATE, msgOrderTaxInfos.getTaxRate().toString());
			if (msgOrderTaxInfos.getSenderInvsTaxNo() != null)
				orderSP.put(TransferConstants.KT_SENDER_INV_TAX_NO, msgOrderTaxInfos.getSenderInvsTaxNo());

			// bir önceki mesaja ilişkin bilgiler alınır.
			SP message = new SP();
			message.put("MESSAGE_ID", relatedMessageId);
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			message = ServiceExecuter.execute(message);

			orderSP.put("REL_PREPARATION_DATE", message.getAsString("PREPARATION_DATE"));
			orderSP.put("REL_SENDER_REFERENCE", message.getAsString("SENDER_REFERENCE"));
			// emrin gönderen bilgisi
			SP member = new SP();
			member.put("OID", cancelledOrder.getSdrMbrIdOid().toString());
			member.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			member = ServiceExecuter.execute(member);

			orderSP.put("REL_MBR_ID", member.getAsString("MBR_ID"));
			// İlgili mesajı gönderenin göndermeye yetkisi var mı?
			SP privilage = new SP();

			privilage.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID_OID", cancelledOrder.getRcvMbrIdOid());

			TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (makeValidation) {
				/**
				 * OR50 ABS Kontrol Servisi-fyesiltas
				 */
				SP controlSP = new SP();
				controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
				controlSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				controlSP.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
				controlSP.put("FROM_MBR_ID_OID", cancelledOrder.getSdrMbrIdOid().toString());
				controlSP.put("FROM_CSD_ACC_ID_OID", cancelledOrder.getSdrInvAccNoOid().toString());
				controlSP.put("ISIN_MIC_OID", cancelledOrder.getIsinMicOid());
				controlSP.put("TO_CSD_ACC_ID_OID", cancelledOrder.getRcvInvAccNoOid());
				controlSP.put("TRANSFER_REASON", cancelledOrder.getTransReason());
				ServiceExecuter.execute(controlSP);
			}

			if (!(cancelledOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_FIRST_REFUSE))) {
				throw new KSPException(ErrorConstants.M069_errorCode, relatedMessageId + " mesaj numarası ve " + relatedOrderRowNo
						+ " emir numarası ile tanımlı emir sistemde başka bir statüde bulunmaktadır.");
			}

			TransferUtil.cancelInstructionsRelatedSecTransEntries(relatedMessageId, relatedOrderRowNo);

			cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_REFUSE);
			cancelledOrder.setTransferComment(description);
			session.update(cancelledOrder);
			session.flush();

			// Notification'a bildirim yapılacak...
			TransferUtil.call_NOTIFICATION(orderSP,
					orderIndex,
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

			// İptal işleminde ihraccı onay işleminden geçti ise ihraccıya
			// bildirim yapılacak...
			if (StringUtils.isNotEmpty(cancelledOrder.getIssuerConfirmMsgIdOid())) {

				orderSP.putAll(TransferUtil.getNotifiInfoForRequestTransfer(cancelledOrder.getMsgIdOid(), relatedOrderRowNo.toString()));
				orderSP.putAll(TransferUtil.getIssuerInfoForIssConfirmRequest(cancelledOrder.getIsinMicOid()));

				SP msgFuncSP = new SP();
				msgFuncSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				msgFuncSP.put("MSG_FUNC_CODE", TransferConstants.PURPOSE_ISS_RECEIVER_CANCEL_TRANS);
				msgFuncSP = ServiceExecuter.execute(msgFuncSP);
				orderSP.put("MSG_FUNCTION_OID", msgFuncSP.getAsString("MSG_FUNC_OID"));
				orderSP.put("PURPOSE", TransferConstants.PURPOSE_ISS_RECEIVER_CANCEL_TRANS);

				TransferUtil.call_NOTIFICATION(orderSP,
						orderIndex,
				        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
		}
		catch (KSPException e) {
			TransferUtil.call_NOTIFICATION(orderSP,
					orderSP.getAsString("ORDER_INDEX"),
					e.getCode(),
					e.getMessage());
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Kıymet Transfer kabul onay / kabul red aşamasında ilgili emri update etmek için güncellenmek üzere İlk Onay ekranına gönderilmesi
	 * 
	 * @param SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KT_SEND_TRANSFER_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE)
	public SP processOrder_TRANS_UP_ACC(SP orderSP) throws KSPException {

		Session session = null;

		try {
			validator_TRANSFER(orderSP);
			session = HibernateUtil.getSession();

			// ilgili mesaj numarası
			String relatedMessageId = orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID);

			// ilgili mesaja ilişkin bilgiler...
			SP messageIn = new SP();
			messageIn.put("MESSAGE_ID", relatedMessageId);
			TransferUtil.call_GET_MESSAGE(messageIn);

			String orderIndex = orderSP.getAsString("ORDER_INDEX");
			// İlgili emir numarası
			Integer relatedOrderRowNo = Integer.valueOf(orderSP.getAsString("ORDER_NO"));

			// ilgili işleme ilişkin açıklama geldiyse
			String description = orderSP.getAsString("DESCRIPTION");

			// ilgili order bilgileri alınıyor....
			SecTransEntry cancelledOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderRowNo.intValue());

			// İlgili mesajı gönderenin göndermeye yetkisi var mı?
			SP privilage = new SP();

			privilage.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID_OID", cancelledOrder.getRcvMbrIdOid());

			TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_SEND_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE);
			cancelledOrder.setTransferComment(description);
			session.update(cancelledOrder);
			session.flush();
			// Notification'a bildirim yapılacak...
			TransferUtil.call_NOTIFICATION(orderSP,
					orderIndex,
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (KSPException e) {
			TransferUtil.call_NOTIFICATION(orderSP,
					orderSP.getAsString("ORDER_INDEX"),
					e.getCode(),
					e.getMessage());
			throw e;
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		finally {

		}
		return new SP();
	}

	public static void validator_TRANSFER(SP spin) throws KSPException {

		// Transfer tipi valid ve dolu mu?
		if (spin.get("MESSAGE_ID") == null) {
			throw new KSPException(ErrorConstants.M002_errorCode, "Onaylanmak istenen mesaj id tanımlı olmalıdır.");
		}

		// Transfer tipi valid ve dolu mu?
		if (spin.get("ORDER_NO") == null) {
			throw new KSPException(ErrorConstants.M008_errorCode, "Onaylanmak istenen mesaj emir numarası tanımlı olmalıdır.");
		}
		if (spin.getAsString(TransferConstants.MESSAGE_PURPOSE).equals(TransferConstants.PURPOSE_FIRST_REFUSE)
				|| spin.getAsString(TransferConstants.MESSAGE_PURPOSE).equals(TransferConstants.PURPOSE_REFUSE)) {
			if (spin.getAsString("DESCRIPTION").equals("")) {
				throw new KSPException(ErrorConstants.M072_errorCode, "Mesajın işlevi red giriş yada red onay ise açıklama alanı dolu olmalıdır.");
			}
		}

	}

	/**
	 * Kıymet Transfer kabul onay aşamasında ilgili emri onaylayan servis
	 * 
	 * @param SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KT_ACCEPT_TRANSFER)
	public SP processOrder_ACCEPT_TRANS(SP orderSP) throws KSPException {

		Session session = null;

		try {
			boolean makeValidation = orderSP.existsKey(TransferConstants.CHECK_FLAG) ? orderSP.getAsString(TransferConstants.CHECK_FLAG).equals(TransferConstants.CHECK_FLAG_IS_TRUE) : true;
			if (makeValidation)
				validator_TRANSFER(orderSP);

			session = HibernateUtil.getSession();

			String relatedMessageId = orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID);
			String rcvInvestorSubAccNo = null;

			// ilgili mesaja ilişkin bilgiler...
			SP messageIn = new SP();
			messageIn.put("MESSAGE_ID", relatedMessageId);
			TransferUtil.call_GET_MESSAGE(messageIn);

			String orderIndex = orderSP.getAsString("ORDER_INDEX");
			Integer relatedOrderRowNo = Integer.valueOf(orderSP.getAsString("ORDER_NO"));
			// Integer relatedOrderRowNo = new Integer(3);
			String description = orderSP.getAsString("DESCRIPTION");

			// Mesajı gönderen üye kodu
			String memberCode = orderSP.getAsString("SENDER_MEMBER");

			// ilgili order bilgileri alınıyor....
			SecTransEntry cancelledOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderRowNo.intValue());

			// gelir vergisi değişkenleri
			MsgOrderTaxInfos msgOrderTaxInfos = TransferUtil.getMsgOrderTaxInfos(relatedMessageId, relatedOrderRowNo.intValue());
			if (msgOrderTaxInfos.getPurchasingCost() != null)
				orderSP.put(TransferConstants.KT_PURCHASING_COST, msgOrderTaxInfos.getPurchasingCost().toString());
			if (msgOrderTaxInfos.getPurchasingDate() != null)
				orderSP.put(TransferConstants.KT_PURCHASING_DATE, msgOrderTaxInfos.getPurchasingDate());
			if (msgOrderTaxInfos.getTaxRate() != null)
				orderSP.put(TransferConstants.KT_TAX_RATE, msgOrderTaxInfos.getTaxRate().toString());
			if (msgOrderTaxInfos.getSenderInvsTaxNo() != null)
				orderSP.put(TransferConstants.KT_SENDER_INV_TAX_NO, msgOrderTaxInfos.getSenderInvsTaxNo());

			// İlgili mesajı gönderenin göndermeye yetkisi var mı?
			SP privilage = new SP();

			privilage.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID_OID", cancelledOrder.getRcvMbrIdOid());

			TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			// Kıymet Kontrolü yapılır.
			SP securityValidSP = new SP();
			securityValidSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securityValidSP.put("ISIN_MIC_OID", cancelledOrder.getIsinMicOid());
			securityValidSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
			securityValidSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			securityValidSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));

			SP securityValidSPout = ServiceExecuter.execute(securityValidSP);
			securityValidSP.putAll(securityValidSPout);

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			securitySP.put("ISIN_MIC_OID", cancelledOrder.getIsinMicOid());
			securitySP.putAll(ServiceExecuter.execute(securitySP));

			String invRegistrationFlag = CacheUtil.getGeneralParamByKeyCode("INVESTOR_COM_RECORD", "").getKeyValue();
			boolean anonymous = invRegistrationFlag.contains(cancelledOrder.getRcvRegNo() == null ? "  " : cancelledOrder.getRcvRegNo().toString())
					&& KSPConstants.TRANSFER_REASON_MEVZUAT.equals(cancelledOrder.getTransReason().toString());

			rcvInvestorSubAccNo = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(cancelledOrder.getRcvInvSubaccNoOid()).getAsString("subAccCode");

			String sdrInvestorSubAccNo = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(cancelledOrder.getSdrInvSubaccNoOid()).getAsString("subAccCode");

			SP senderMemberValidSP = new SP();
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

			SP senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
			senderMemberValidSP.putAll(senderMemberValidSPout);

			SP senderMemberSP = new SP();
			senderMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			senderMemberSP.put("OID", cancelledOrder.getSdrMbrIdOid());

			SP senderMemberSPout = ServiceExecuter.execute(senderMemberSP);
			senderMemberSP.putAll(senderMemberSPout);

			// Kıymet Alan Üye Kodu kontrolleri yapılır.
			SP receiverMemberValidSP = new SP();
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

			SP receiverMemberValidSPout = ServiceExecuter.execute(receiverMemberValidSP);
			receiverMemberValidSP.putAll(receiverMemberValidSPout);

			SP receiverMemberSP = new SP();
			receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			receiverMemberSP.put("OID", cancelledOrder.getRcvMbrIdOid());

			SP receiverMemberSPout = ServiceExecuter.execute(receiverMemberSP);
			receiverMemberSP.putAll(receiverMemberSPout);

			if (cancelledOrder.getOrderType().equals(KSPConstants.ORDER_TYPE_NEW_ENTER)) {
				if (!cancelledOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_FIRST_ACCEPT)) {
					throw new KSPException(ErrorConstants.M010_errorCode,
							relatedMessageId + " mesaj numarası ve " + relatedOrderRowNo + " emir numarasının statüsü onaylanma değil.");
				}
				// Onaylanan emir sıra numarasının son gerçekleşme zamanı
				// bitmemiş olmalıdır. Hata kodu= “KT26”
				else if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(cancelledOrder.getLatestDate().toString()), new MKKDateTime(true))) {
					throw new KSPException(ErrorConstants.KT26_errorCode,
							relatedMessageId + " mesaj numarası ve " + relatedOrderRowNo + " emir numaralı emrin gerçekleşme süresi tamamlanmış.");
				}
				else if (MKKDateTimeUtil.isBeforeTime(new MKKDateTime(cancelledOrder.getLatestTime()), new MKKDateTime(false)))
					throw new KSPException(ErrorConstants.T005_errorCode, "");

				// aynı üyenin kendi hesapları arasında yapılan işlemlerde politika kontrolü yapmana gerek yok....
				if (!cancelledOrder.getRcvMbrIdOid().equals(cancelledOrder.getSdrMbrIdOid())) {
					// Sistem alıcı kurumun, gönderen kuruma ilişkin kıymet
					// transfer politikasını öğrenir.
					// İşlem tipinin karşı yatırımcı tarafından kabul edilip
					// edilmeyeceğini kontrol eder.
					TransferUtil.isTransferTypeAcceptableByReceivingMember(cancelledOrder.getSecTransOpType(),
					        senderMemberSP.getAsString("MBR_ID"), receiverMemberSP.getAsString("MBR_ID"),
					        cancelledOrder.getRcvInvAccNoOid().toString());

					// Sistem alıcı yatırımcıya ait kıymet transfer
					// politikasını öğrenir
					// ve işlem tipinin karşı yatırımcı tarafından kabul
					// edilip edilmeyeceğini kontrol eder.
					// Karşı yatırımcı tarafından sözkonusu işlem tipi kabul
					// edilir olmalıdır. Hata kodu= “KT28”

					// yatırımcılar sadece doğrudan transferlerde tercih
					// hakları olduğu için
					if (cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_DIRECT)) {
						// TransferUtil.checkAutomaticTransfer(cancelledOrder.getRcvMbrIdOid(),
						// cancelledOrder.getSdrMbrIdOid(),
						// cancelledOrder.getRcvInvAccNoOid());
					}

				} // iki kurumun aynı olup olmadığının kontrolü
				else {
					if (!cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_DIRECT)) {
						throw new KSPException(ErrorConstants.KT56_errorCode,
						        " Kurum içinde doğrudan virman dışında vir transfer tipi kullanılamaz.");
					}
				}

				if (!(memberCode.equals(senderMemberSP.getAsString("MBR_ID")))) {

					if (!senderMemberSP.get("MBR_OP_STAT").toString().equals(KSPConstants.NORMAL_ISLEM_YAPABILIR)) {
						throw new KSPException(ErrorConstants.U021_errorCode, " Üye Kodu:" + senderMemberSP.getAsString("MBR_ID")
								+ " olan üye işlem durumu “Normal İşlem yapabilir” olarak görülmemektedir.");
					}
				}

				// Mükerrer validasyon engellenmiştir.
				if (makeValidation)
					makeAcceptValidation(cancelledOrder, orderSP, securitySP.getAsString("MIC"), rcvInvestorSubAccNo, sdrInvestorSubAccNo, anonymous, true);

				// Kıymet ve ek tanım Kontrolleri
				cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
				cancelledOrder.setAcceptMsgIdOid(orderSP.getAsString(TransferConstants.MESSAGE_MESSAGE_OID));
				session.update(cancelledOrder);
				session.flush();

				// TEKA alt kodunun Oid'si
				String tekaOid = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER).getAsString("subAccOid");

				// diğer transfer tipleri için
				if (cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)
						|| cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_MIX)) {

					// EK tanım bilgisi alınıyor..
					SP secAddDefCodeSP = TransferUtil.call_SECURITIES_GET_ADDITIONAL_DEF_SERVICE_FROM_OID(cancelledOrder.getAddDefCodeOid());

					// Talimat oluşturma
					SP instruction = new SP();

					// talimatları yarat
					String instId = TransferUtil.getTalimatID();
					
					String ytmObjid = new MemberModel().findByMbrId(KSPConstants.YTM_MEMBER_CODE).getObjid();
					boolean isYTM = false;
					if(StringUtils.equals(cancelledOrder.getRcvMbrIdOid(),ytmObjid) || StringUtils.equals(cancelledOrder.getSdrMbrIdOid(),ytmObjid)) {
						isYTM = true;
					}

					instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					instruction.put("MKK_INST_ID", instId);
					instruction.put("MKK_INST_SEQ_NO", "1");
					instruction.put("MKK_INST_CODE_OID",
							(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI))
									.getAsString("MKK_INST_CODE_OID"));
					instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
					instruction.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefCodeSP.getAsString("ADD_DEF_OID"));
					instruction.put("MKK_INST_STATUS", isYTM ? KSPConstants.ANLIK : KSPConstants.ILK_GIRIS);
					instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
					instruction.put("MKK_INST_AMOUNT", cancelledOrder.getTransAmount());
					instruction.put("MKK_INST_REMAINDER", cancelledOrder.getTransAmount());
					instruction.put("MKK_INST_START_DATE", cancelledOrder.getValorDate());
					instruction.put("MKK_INST_START_TIME", cancelledOrder.getEarliestTime());
					instruction.put("MKK_INST_END_DATE", cancelledOrder.getLatestDate());
					instruction.put("MKK_INST_END_TIME", cancelledOrder.getLatestTime());
					instruction.put("MKK_INST_PIECED", cancelledOrder.getParcaliTrans());
					instruction.put("MKK_INST_PRIORITY", cancelledOrder.getMbrPriority());
					instruction.put("MKK_INST_FROM_MEMBER_OID", cancelledOrder.getSdrMbrIdOid());
					instruction.put("MKK_INST_TO_MEMBER_OID", receiverMemberSP.getAsString("MBR_OID"));
					instruction.put("MKK_INST_FROM_ACC_OID", cancelledOrder.getSdrInvAccNoOid());
					instruction.put("MKK_INST_TO_ACC_OID", cancelledOrder.getRcvInvAccNoOid());
					instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
					instruction.put("MKK_INST_FROM_SUB_OID", tekaOid);
					instruction.put("MKK_INST_TO_SUB_OID", cancelledOrder.getRcvInvSubaccNoOid());
					instruction.put("MKK_INST_CSD_PRIORITY", TransferConstants.KT_DEFAULT_CSD_PRIORITY);
					instruction.put("MKK_INST_MSG_SEQ_NO", cancelledOrder.getMsgSeqNo());
					instruction.put("MKK_INST_MSG_ID_OID", cancelledOrder.getMsgIdOid());

					SP returnInstruction = ServiceExecuter.execute(instruction);

					if(isYTM) {
						SP notifSPforYTM = new SP(orderSP);	      
						TransferUtil.collectInstructionsDetailsForYTM(notifSPforYTM, instruction, returnInstruction);
						TransferUtil.sendYTMNotification(notifSPforYTM, orderIndex);	
					}
				}
			}

			// iptal emrinin kabulu ise
			if (cancelledOrder.getOrderType().equals(KSPConstants.ORDER_TYPE_CANCEL)) {
				if (!(cancelledOrder.getPartialCompleted() == null)) {
					if ((cancelledOrder.getPartialCompleted().equals(KSPConstants.ORDER_IS_PARTIAL_COMPLETED))) {

						if (!cancelledOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_FIRST_ACCEPT)) {
							throw new KSPException(ErrorConstants.M010_errorCode,
									relatedMessageId + " mesaj numarası ve " + relatedOrderRowNo + " emir numarasının statüsü onaylanma değil.");
						}

						// Mükerrer validasyon engellenmiştir.
						if (makeValidation)
							makeAcceptValidation(cancelledOrder, orderSP, securitySP.getAsString("MIC"), rcvInvestorSubAccNo, sdrInvestorSubAccNo, anonymous, false);

						SecTransEntry relatedSecTransEntry = TransferUtil.getTransferInformation(cancelledOrder.getRelatedSecTransEntry());

						// İlgili talimatlar bulunuyor
						SP relatedInstructionSP = TransferUtil.call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(relatedSecTransEntry.getMsgIdOid(),
								relatedSecTransEntry.getMsgSeqNo().toString());
						BigDecimal executedAmount = new BigDecimal(0);
						for (int j = 0; j < relatedInstructionSP.getSize("INST_TABLE"); j++) {
							if (!(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_STAT").equals(KSPConstants.TUMU_IPTAL))) {
								if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
										.equals(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI)
												.getAsString("MKK_INST_CODE_OID"))
										|| relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
												.equals(TransferUtil
														.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(
																KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
														.getAsString("MKK_INST_CODE_OID"))) {

									if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
											.equals(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI)
													.getAsString("MKK_INST_CODE_OID"))) {
										BigDecimal remainder = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"));
										BigDecimal totalAmount = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"));
										executedAmount = executedAmount.add(totalAmount.subtract(remainder));
									}
								}
							}
						}
						// gerçekleşen miktar 0'dan büyükse
						if (executedAmount.compareTo(new BigDecimal(0)) > 0) {
							SP instruction2 = new SP();
							String instId = TransferUtil.getTalimatID();

							instruction2.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
							instruction2.put("MKK_INST_ID", instId);
							instruction2.put("MKK_INST_SEQ_NO", "1");
							instruction2.put("MKK_INST_CODE_OID",
							        (TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFERI_IPTAL_GERI_DONUS_TALIMATI)).getAsString("MKK_INST_CODE_OID"));
							instruction2.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
							instruction2.put("MKK_INST_ADD_DEF_CODE_OID", relatedSecTransEntry.getAddDefCodeOid().toString());
							instruction2.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
							instruction2.put("MKK_INST_AMOUNT", executedAmount);
							instruction2.put("MKK_INST_REMAINDER", executedAmount);
							instruction2.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
							instruction2.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
							instruction2.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
							instruction2.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
							instruction2.put("MKK_INST_PIECED", KSPConstants.INST_NOT_PIECED);
							instruction2.put("MKK_INST_PRIORITY", relatedSecTransEntry.getMbrPriority());
							instruction2.put("MKK_INST_FROM_MEMBER_OID", relatedSecTransEntry.getRcvMbrIdOid());
							instruction2.put("MKK_INST_TO_MEMBER_OID", relatedSecTransEntry.getSdrMbrIdOid());
							instruction2.put("MKK_INST_FROM_ACC_OID", relatedSecTransEntry.getRcvInvAccNoOid());
							instruction2.put("MKK_INST_TO_ACC_OID", relatedSecTransEntry.getSdrInvAccNoOid());
							instruction2.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
							instruction2.put("MKK_INST_FROM_SUB_OID", relatedSecTransEntry.getRcvInvSubaccNoOid());
							instruction2.put("MKK_INST_TO_SUB_OID", relatedSecTransEntry.getSdrInvSubaccNoOid());
							instruction2.put("MKK_INST_CSD_PRIORITY", TransferConstants.KT_DEFAULT_CSD_PRIORITY);
							instruction2.put("MKK_INST_MSG_SEQ_NO", cancelledOrder.getMsgSeqNo());
							instruction2.put("MKK_INST_MSG_ID_OID", cancelledOrder.getMsgIdOid());
							instruction2.put("MKK_INST_STATUS", KSPConstants.ANLIK);

							SP returnInstruction = ServiceExecuter.execute(instruction2);	
														
							String ytmObjid = new MemberModel().findByMbrId(KSPConstants.YTM_MEMBER_CODE).getObjid();
							if(StringUtils.equals(relatedSecTransEntry.getRcvMbrIdOid(),ytmObjid) || StringUtils.equals(relatedSecTransEntry.getSdrMbrIdOid(),ytmObjid)){
								SP notifSPforYTM = new SP(orderSP);
								TransferUtil.collectInstructionsDetailsForYTM(notifSPforYTM, instruction2, returnInstruction);
								TransferUtil.sendYTMNotification(notifSPforYTM, orderIndex);	
							}
						}

						// ilgili emrin durumu iptal olarak güncelleniyor.
						relatedSecTransEntry.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);
						session.update(relatedSecTransEntry);
						session.flush();

						cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
						cancelledOrder.setAcceptMsgIdOid(orderSP.getAsString(TransferConstants.MESSAGE_MESSAGE_OID));
						cancelledOrder.setTransferComment(description);
						session.update(cancelledOrder);
						session.flush();
					}
				}
			}
			// KT11 mesajına ilişkin kontrollerin sonudur burası....
			session.flush();

			// Notification'a bildirim yapılacak...
			TransferUtil.call_NOTIFICATION(orderSP,
					orderIndex,
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (KSPException e) {
			TransferUtil.call_NOTIFICATION(orderSP,
					orderSP.getAsString("ORDER_INDEX"),
					e.getCode(),
					e.getMessage());

			if (orderSP.existsKey(TransferConstants.KT_FROM_TVS))
				TransferUtil.makeTVSNotif(orderSP,
				        orderSP.getAsString("ORDER_INDEX"),
				        TransferConstants.PURPOSE_ACCEPT,
				        TransferConstants.PURPOSE_ACCEPT_TRANS_TVS_NOTIF,
				        e.getCode(),
				        e.getMessage());

			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.KT_CANCEL_TRANSFER)
	public SP processOrder_CANCEL_TRANSFER(SP orderSP) throws KSPException {
		Session session = null;

		try {
			validator_TRANSFER(orderSP);
			session = HibernateUtil.getSession();

			// ilgili mesaj numarası
			String relatedMessageId = orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID);

			// ilgili mesaj sistemde tanımlı mı?
			// ilgili mesaja ilişkin bilgiler...
			SP messageIn = new SP();
			messageIn.put("MESSAGE_ID", relatedMessageId);
			TransferUtil.call_GET_MESSAGE(messageIn);

			String orderIndex = orderSP.getAsString("ORDER_INDEX");
			// İlgili emir numarası
			Integer relatedOrderRowNo = Integer.valueOf(orderSP.getAsString("ORDER_NO"));

			// ilgili işleme ilişkin açıklama geldiyse
			String description = orderSP.getAsString("DESCRIPTION");

			// ilgili order bilgileri alınıyor....
			SecTransEntry cancelledOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderRowNo.intValue());

			if (!(cancelledOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_ENTER))) {
				throw new KSPException(ErrorConstants.KT30_errorCode, relatedMessageId + " mesaj numarası ve " + relatedOrderRowNo
						+ " emir numarası ile tanımlı emir sistemde başka bir statüde bulunmaktadır.");
			}

			// İlgili mesajı gönderenin göndermeye yetkisi var mı?
			SP privilage = new SP();

			privilage.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID_OID", cancelledOrder.getSdrMbrIdOid());

			TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			// ilgili order bilgileri değiştiriliyor....
			cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);
			cancelledOrder.setTransferComment(description);
			session.update(cancelledOrder);
			session.flush();

			// İptal edilmek istenen emir iptal emriyse onun bağlantılı olduğu
			// emir üzerindeki kayıt silinmelidir.
			if (cancelledOrder.getOrderType().toString().equals(KSPConstants.ORDER_TYPE_CANCEL)) {
				SecTransEntry relatedOrder = TransferUtil.getTransferInformation(cancelledOrder.getRelatedSecTransEntry());

				relatedOrder.setCanceledSecTransOid("");
				session.update(relatedOrder);
				session.flush();
			}
			// Notification'a bildirim yapılacak...
			TransferUtil.call_NOTIFICATION(orderSP,
					orderIndex,
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

			if (orderSP.existsKey(TransferConstants.KT_FROM_TVS))
				TransferUtil.makeTVSNotif(orderSP,
				        orderIndex,
				        TransferConstants.PURPOSE_CANCEL,
				        TransferConstants.PURPOSE_CANCEL_TRANS_TVS_NOTIF,
				        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (KSPException e) {
			TransferUtil.call_NOTIFICATION(orderSP,
					orderSP.getAsString("ORDER_INDEX"),
					e.getCode(),
					e.getMessage());

			if (orderSP.existsKey(TransferConstants.KT_FROM_TVS))
				TransferUtil.makeTVSNotif(orderSP,
				        orderSP.getAsString("ORDER_INDEX"),
				        TransferConstants.PURPOSE_CANCEL,
				        TransferConstants.PURPOSE_CANCEL_TRANS_TVS_NOTIF,
				        e.getCode(),
				        e.getMessage());

			throw e;
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.KT_SEND_TRANSFER_TO_UPDATE)
	public SP processOrder_SEND_TRANS_TO_UPDATE(SP orderSP) throws KSPException {
		Session session = null;

		try {
			validator_TRANSFER(orderSP);
			session = HibernateUtil.getSession();

			// ilgili mesaj numarası
			String relatedMessageId = orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID);

			// ilgili mesaj sistemde tanımlı mı?
			// ilgili mesaja ilişkin bilgiler...
			SP messageIn = new SP();
			messageIn.put("MESSAGE_ID", relatedMessageId);
			TransferUtil.call_GET_MESSAGE(messageIn);

			String orderIndex = orderSP.getAsString("ORDER_INDEX");
			// İlgili emir numarası
			Integer relatedOrderRowNo = Integer.valueOf(orderSP.getAsString("ORDER_NO"));

			// ilgili işleme ilişkin açıklama geldiyse
			String description = orderSP.getAsString("DESCRIPTION");

			// ilgili order bilgileri alınıyor....
			SecTransEntry cancelledOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderRowNo.intValue());

			// İlgili mesajı gönderenin göndermeye yetkisi var mı?
			SP privilage = new SP();

			privilage.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID_OID", cancelledOrder.getSdrMbrIdOid());

			TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (!cancelledOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_ENTER)) {
				throw new KSPException(ErrorConstants.KT31_errorCode, relatedMessageId + " mesaj numarası ve " + relatedOrderRowNo
						+ " emir numarası ile tanımlı emir sistemde GİRİŞ  statüsünde bulunmamaktadır.");
			}
			if (cancelledOrder.getOrderType().equals(KSPConstants.ORDER_TYPE_CANCEL)) {
				throw new KSPException(ErrorConstants.M070_errorCode, "");
			}
			// emir anlık ise güncelleme yapılamaz
			if (cancelledOrder.getImmediateTransfer().equals(KSPConstants.TRANSFER_IS_IMMEDIATE)) {
				throw new KSPException(ErrorConstants.KT54_errorCode, "Emir anlık ise güncelleme yapılamaz.");
			}
			// ilgili order bilgileri güncelleniyor....

			cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_SEND_TO_UPDATE_WHEN_CONFIRMATION);
			cancelledOrder.setTransferComment(description);

			session.update(cancelledOrder);
			session.flush();
			// Notification'a bildirim yapılacak...
			TransferUtil.call_NOTIFICATION(orderSP,
					orderIndex,
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (KSPException e) {
			TransferUtil.call_NOTIFICATION(orderSP,
					orderSP.getAsString("ORDER_INDEX"),
					e.getCode(),
					e.getMessage());
			throw e;
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.KT_CONFIRM_TRANSFER)
	public SP processOrder_CONFIRM_TRANSFER(SP orderSP) throws Exception {
		Session session = null;
		SP senderMemberSP = new SP();
		SP receiverMemberSP = new SP();
		SP securitySP = new SP();
		SP senderAccountSP = new SP();
		SP receiverAccountSP = new SP();
		String rcvInvestorSubAccNo = null;
		SP requestTransferTVSNotifSP = null;

		try {
			validator_TRANSFER(orderSP);

			session = HibernateUtil.getSession();

			// investor bilgilerinin dolu mu boş mu olduğunu kontrol için kullanılacak
			String investorMatch = null;

			MKKDateTime dogLastExecutionTime = new MKKDateTime(CacheUtil.getGeneralParamByKeyCode(TransferConstants.DIRECT_TRANS_LAST_EXECUTION_TIME).getKeyValue());

			// emir no
			Long orderIndex = Long.valueOf(orderSP.getAsString("ORDER_INDEX"));
			// İlgili Emir numarası
			Long relatedOrderRowNo = Long.valueOf(orderSP.getAsString("ORDER_NO"));

			// İlgili Mesaj numarası
			String relatedMessageId = orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID);

			// açıklama
			String description = orderSP.getAsString("DESCRIPTION");

			SP messageIn = new SP();
			messageIn.put("MESSAGE_ID", relatedMessageId);
			TransferUtil.call_GET_MESSAGE(messageIn);

			// ilgili order bilgileri alınıyor....
			SecTransEntry cancelledOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderRowNo.intValue());

			MsgOrderTaxInfos msgOrderTaxInfos = TransferUtil.getMsgOrderTaxInfos(relatedMessageId, relatedOrderRowNo.intValue());
			if (msgOrderTaxInfos.getPurchasingCost() != null)
				orderSP.put(TransferConstants.KT_PURCHASING_COST, msgOrderTaxInfos.getPurchasingCost().toString());
			if (msgOrderTaxInfos.getPurchasingDate() != null)
				orderSP.put(TransferConstants.KT_PURCHASING_DATE, msgOrderTaxInfos.getPurchasingDate());
			if (msgOrderTaxInfos.getTaxRate() != null)
				orderSP.put(TransferConstants.KT_TAX_RATE, msgOrderTaxInfos.getTaxRate().toString());
			if (msgOrderTaxInfos.getSenderInvsTaxNo() != null)
				orderSP.put(TransferConstants.KT_SENDER_INV_TAX_NO, msgOrderTaxInfos.getSenderInvsTaxNo());

			// İlgili emirin durum kodu "Giriş" olmalıdır. M018
			if (!(cancelledOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_ENTER))) {
				throw new KSPException(ErrorConstants.KT31_errorCode, relatedMessageId + " mesaj numarası ve " + relatedOrderRowNo
						+ " emir numarası ile tanımlı emir sistemde başka bir işlem statüsünde bulunmaktadır");
			}

			SP securitySPout = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			securitySP.put("ISIN_MIC_OID", cancelledOrder.getIsinMicOid());
			securitySPout = ServiceExecuter.execute(securitySP);
			securitySP.putAll(securitySPout);

			// Gönderen Üye Bilgileri
			senderMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			senderMemberSP.put("OID", cancelledOrder.getSdrMbrIdOid());
			senderMemberSP.putAll(ServiceExecuter.execute(senderMemberSP));

			// Alıcı Üye Bilgileri
			receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			receiverMemberSP.put("OID", cancelledOrder.getRcvMbrIdOid());
			receiverMemberSP.putAll(ServiceExecuter.execute(receiverMemberSP));

			// Gönderen Hesap Bilgileri
			senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			senderAccountSP.put("OID", cancelledOrder.getSdrInvAccNoOid());
			senderAccountSP.putAll(ServiceExecuter.execute(senderAccountSP));

			// Alıcı Hesap Bilgileri
			receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			receiverAccountSP.put("OID", cancelledOrder.getRcvInvAccNoOid());
			receiverAccountSP.putAll(ServiceExecuter.execute(receiverAccountSP));

			SP senderUserSP = new SP();
			senderUserSP.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
			senderUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			senderUserSP = ServiceExecuter.execute(senderUserSP);
			String userOid = senderUserSP.getAsString("USER_OID");
			MbrUser senderUser = null;
			session = HibernateUtil.getSession();

			if (senderUserSP.existsAndNotEmpty("USER_OID"))
				senderUser = CacheHelper.getCacheByOid(userOid, MbrUser.class);

			Member mbr = CacheHelper.getCacheByOid(senderUser.getMbrIdOid(), Member.class);

			String invRegistrationFlag = CacheUtil.getGeneralParamByKeyCode("INVESTOR_COM_RECORD", "").getKeyValue();
			boolean anonymous = invRegistrationFlag.contains(cancelledOrder.getRcvRegNo() == null ? "  " : cancelledOrder.getRcvRegNo().toString())
					&& KSPConstants.TRANSFER_REASON_MEVZUAT.equals(cancelledOrder.getTransReason().toString());

			rcvInvestorSubAccNo = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(cancelledOrder.getRcvInvSubaccNoOid()).getAsString("subAccCode");

			String sdrInvestorSubAccNo = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(cancelledOrder.getSdrInvSubaccNoOid()).getAsString("subAccCode");

			if (!mbr.getMbrId().equals(KSPConstants.MKK_CODE) && KSPConstants.YATIRIMCI_BLOKAJ.equals(sdrInvestorSubAccNo)
					&& KSPConstants.ALT_HESAP_SERBEST.equals(rcvInvestorSubAccNo)) {
				orderSP.put("NO_NOTIFICATION", true);
				throw new KSPException(ErrorConstants.KT216_errorCode, "Gönderen Alt Hesap YBLK ve Alan Alt Hesap SERB ise mesajı gönderen kullanıcı MKK kullanıcısı olmalıdır.");
			}

			if (!orderSP.existsKey(TransferConstants.KT_PRIVILAGE_OK)) {
				// İlgili mesajı gönderenin göndermeye yetkisi var mı?
				SP privilage = new SP();

				privilage.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
				privilage.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				privilage.put("MSG_PURPOSE", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
				privilage.put("MBR_ID_OID", cancelledOrder.getSdrMbrIdOid());

				TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

				SP senderMemberValidSP = new SP();
				SP senderMemberValidSPout = new SP();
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

				// ACCOUNT_VALIDATE_MEMBER
				SP receiverMemberValidSP = new SP();
				SP receiverMemberValidSPout = new SP();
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

				SP senderAccountValidSP = new SP();
				SP senderAccountValidSPout = new SP();
				
				try {
					senderAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
					senderAccountValidSP.put("ACC_OID", cancelledOrder.getSdrInvAccNoOid().toString());
					senderAccountValidSP.put("MIC_CODE", securitySP.getAsString("MIC"));
					senderAccountValidSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
					senderAccountValidSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
					senderAccountValidSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
					senderAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
					senderAccountValidSP.put("KIMLIKSIZ_HESAP_KISITI", anonymous);
					senderAccountValidSP.put("RCV_INVESTOR_SUB_ACC_NO", rcvInvestorSubAccNo);
					senderAccountValidSP.put("SENDER_INVESTOR_SUB_ACC_NO", sdrInvestorSubAccNo);
	
					try {
						senderAccountValidSPout = ServiceExecuter.execute(senderAccountValidSP);
					}
					catch (KSPException e) {
						if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(cancelledOrder.getSdrInvAccNoOid().toString()))
								&& (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
							MkkLogger.log(MkkLevel.WARN, null, e);
						}
						else
							throw e;
					}
				}catch(KSPException e) {
					TransferUtil.checkKSPErrorForYTM(cancelledOrder.getSdrMbrIdOid(), cancelledOrder.getRcvMbrIdOid(), cancelledOrder.getSdrInvAccNoOid(), cancelledOrder.getRcvInvAccNoOid(), cancelledOrder.getTransReason(),true, e);
				}

				senderAccountValidSP.putAll(senderAccountValidSPout);
			}

			// Onaylanacak transferin tipi KT10 ise
			if (cancelledOrder.getOrderType().equals(KSPConstants.ORDER_TYPE_NEW_ENTER)) {
				/** OR50 ABS kontrolu--ebitik */
				String isinMicOid = securitySP.getAsString("ISIN_MIC_OID");

				if (!orderSP.existsKey(TransferConstants.KT_PRIVILAGE_OK)) {
					SP controlSP = new SP();
					controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
					controlSP.put("MSG_TYPE", KSPConstants.KIYMET_TRANSFER);
					controlSP.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
					controlSP.put("FROM_MBR_ID_OID", cancelledOrder.getSdrMbrIdOid());
					controlSP.put("FROM_CSD_ACC_ID_OID", cancelledOrder.getSdrInvAccNoOid());
					controlSP.put("TO_CSD_ACC_ID_OID", cancelledOrder.getRcvInvAccNoOid());
					controlSP.put("ISIN_MIC_OID", isinMicOid);
					controlSP.put("TRANSFER_REASON", cancelledOrder.getTransReason());
					ServiceExecuter.execute(controlSP);

					// Geçerlilik tarih ve zamanı işlem zamanından büyük ya da eşit olmalıdır.
					if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(cancelledOrder.getLatestDate().toString()), new MKKDateTime(true))
							|| (MKKDateTimeUtil.isEqualsDate(new MKKDateTime(cancelledOrder.getLatestDate().toString()), new MKKDateTime(true))
									&& (MKKDateTimeUtil.isBeforeTime(new MKKDateTime(cancelledOrder.getLatestTime().toString()), new MKKDateTime(false))))) {
						throw new KSPException(ErrorConstants.M005_errorCode, relatedMessageId + " mesaj numarası ve " + relatedOrderRowNo
								+ " emirin geçerlilik tarihi işlem tarihinden önceye aittir.");
					}

					// Kullanıcı Limit kontrolü yapılır
					SP secSP = new SP();
					secSP.put("ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
					secSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
					secSP = ServiceExecuter.execute(secSP);


					// SENDER MEMBER ile RECEIVER MEMBER aynı değilse
					if (!(cancelledOrder.getSdrMbrIdOid().toString().equals(cancelledOrder.getRcvMbrIdOid().toString()))) {
						String transferAcceptancy = TransferUtil.isTransferTypeAcceptableByReceivingMember(cancelledOrder.getSecTransOpType(),
								senderMemberSP.getAsString("MBR_ID"), receiverMemberSP.getAsString("MBR_ID"), cancelledOrder.getRcvInvAccNoOid());

						if (cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_DIRECT))
							if (MKKDateTimeUtil.isBeforeTime(dogLastExecutionTime, new MKKDateTime(false)))
								throw new KSPException(ErrorConstants.KT115_errorCode, "");

						// işlem tipi DOG ve kabul stratejisi AD-SOYAD ile ise
						// ya da
						// işlem tipi KUO ve kabul stratejisi AD-SOYAD ile ise
						if ((cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_DIRECT) &&
								transferAcceptancy.equals(KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ACCOUNT_AND_NAME_REQUIRED)) ||
								(cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED) &&
										transferAcceptancy
												.equals(KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ACCOUNT_AND_NAME_REQUIRED))) {

							if (!(receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB) ||
									receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB) ||
									receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB) ||
									receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.AK_TEMERRUT_HESABI) ||
									receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.HALKA_ARZ) ||
									receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB))) {
								if (!(cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_DIRECT)
										&& transferAcceptancy.equals(KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ACCOUNT_AND_NAME_REQUIRED)
										&& (TransferUtil.hasAutomaticTransfer(senderMemberSP.getAsString("MBR_OID"),
												receiverMemberSP.getAsString("MBR_OID"))
												|| TransferUtil.hasAutomaticTransfer(receiverMemberSP.getAsString("MBR_OID"),
														senderMemberSP.getAsString("MBR_OID")))
										&& (receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.AK_HATA_PORTFOY_HESABI) ||
												senderAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.AK_HATA_PORTFOY_HESABI)))) {

									if (TransferUtil.isInvestorInfoEmpty(cancelledOrder.getRcvTitle(), cancelledOrder.getRcvRegNo(),
											cancelledOrder.getRcvFname(), cancelledOrder.getRcvLname())) {
										boolean isError = TransferUtil.checkKSPErrorForYTM(cancelledOrder.getSdrMbrIdOid(), cancelledOrder.getRcvMbrIdOid(), cancelledOrder.getSdrInvAccNoOid(), cancelledOrder.getRcvInvAccNoOid(), cancelledOrder.getTransReason(),true, null);
										if(isError)
											throw new KSPException(ErrorConstants.F043_errorCode, relatedMessageId + " mesaj numarası ve "
													+ relatedOrderRowNo
													+ " emirin alıcısı ad-soyad/Ünvan/Sicil No kontrolü istediği halde ilgili alanların tamamı boş bırakılmış");
									}
									// input : (ACC_OID veya MEMBER_ID/ACC_NO)
									// ve
									// (USER_TYPE,MSG_TYPE,MSG_FUNCTION,SEND_OR_RECEIVE)
									// output : ACC_OID
									SP receiverAccountValidSP = new SP();
									SP receiverAccountValidSPout = new SP();
									
									try {
										receiverAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
										receiverAccountValidSP.put("ACC_OID", cancelledOrder.getRcvInvAccNoOid().toString());
										receiverAccountValidSP.put("MIC_CODE", securitySP.getAsString("MIC"));
										receiverAccountValidSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
										receiverAccountValidSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
										receiverAccountValidSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
										receiverAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
										receiverAccountValidSP.put("KIMLIKSIZ_HESAP_KISITI", anonymous);
										receiverAccountValidSP.put("RCV_INVESTOR_SUB_ACC_NO", rcvInvestorSubAccNo);
										receiverAccountValidSP.put("SENDER_INVESTOR_SUB_ACC_NO", sdrInvestorSubAccNo);
	
										try {
											receiverAccountValidSPout = ServiceExecuter.execute(receiverAccountValidSP);
										}
										catch (KSPException e) {
											if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(cancelledOrder.getRcvInvAccNoOid().toString()))
													&& (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
												MkkLogger.log(MkkLevel.WARN, null, e);
											}
											else
												throw e;
										}
									}catch(KSPException e) {
										TransferUtil.checkKSPErrorForYTM(cancelledOrder.getSdrMbrIdOid(), cancelledOrder.getRcvMbrIdOid(), cancelledOrder.getSdrInvAccNoOid(), cancelledOrder.getRcvInvAccNoOid(), cancelledOrder.getTransReason(),true, e);
									}

									receiverAccountValidSP.putAll(receiverAccountValidSPout);
								}
							}
						}
					}
					// SENDER MEMBER ile RECEIVER MEMBER aynı ise
					else if (!cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_DIRECT))
						throw new KSPException(ErrorConstants.KT56_errorCode,
								" Alan ve gönderen üye aynı ise Doğrudan transfer dışında transfer yapılamaz.");

					SP receiverAccountValidSP = new SP();
					
					try {
						receiverAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
						receiverAccountValidSP.put("ACC_OID", cancelledOrder.getRcvInvAccNoOid().toString());
						receiverAccountValidSP.put("MIC_CODE", securitySP.getAsString("MIC"));
						receiverAccountValidSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
						receiverAccountValidSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
						receiverAccountValidSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
						receiverAccountValidSP.put("KIMLIKSIZ_HESAP_KISITI", anonymous);
						receiverAccountValidSP.put("RCV_INVESTOR_SUB_ACC_NO", rcvInvestorSubAccNo);
						receiverAccountValidSP.put("SENDER_INVESTOR_SUB_ACC_NO", sdrInvestorSubAccNo);
						// SENDER olarak gönderilmiş.
						receiverAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
	
						try {
							receiverAccountValidSP.putAll(ServiceExecuter.execute(receiverAccountValidSP));
						}
						catch (KSPException e) {
							if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(cancelledOrder.getRcvInvAccNoOid().toString()))
							        && (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
								MkkLogger.log(MkkLevel.WARN, null, e);
							}
							else
								throw e;
						}
					}catch(KSPException e) {
						TransferUtil.checkKSPErrorForYTM(cancelledOrder.getSdrMbrIdOid(), cancelledOrder.getRcvMbrIdOid(), cancelledOrder.getSdrInvAccNoOid(), cancelledOrder.getRcvInvAccNoOid(), cancelledOrder.getTransReason(),true, e);
					}

					SP securityValidSP = new SP();
					securityValidSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
					securityValidSP.put("ISIN_MIC_OID", cancelledOrder.getIsinMicOid());
					securityValidSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
					securityValidSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
					securityValidSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
					securityValidSP.putAll(ServiceExecuter.execute(securityValidSP));

				} // yetkisi varsa

				// TEKA alt kodunun Oid'si
				String tekaOid = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER).getAsString("subAccOid");
				String ktblkOid = TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM).getAsString("MKK_INST_CODE_OID");

				boolean isSenderAndReceiverDiffInv = false;
				boolean isAddDefBaglam = KSPConstants.BAGLAM_VAR.equals(TransferUtil.call_SECURITIES_GET_ADDITIONAL_DEF_SERVICE_FROM_OID(cancelledOrder.getAddDefCodeOid()).getAsString("BAGLAM"));

				if (isAddDefBaglam) {
					isSenderAndReceiverDiffInv = TransferUtil.isInvestorOfTwoAccountsDifferent(senderMemberSP.getAsString("MBR_ID"),
					        senderAccountSP.getAsString("ACC_NO"), receiverMemberSP.getAsString("MBR_ID"),
					        receiverAccountSP.getAsString("ACC_NO"));
				}

				boolean sendIssuerConfirm = isAddDefBaglam && isSenderAndReceiverDiffInv;
				
				SP instruction = new SP();
				instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instruction.put("MKK_INST_ID", TransferUtil.getTalimatID());
				instruction.put("MKK_INST_SEQ_NO", "1");
				instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_ADD_DEF_CODE_OID", cancelledOrder.getAddDefCodeOid());
				instruction.put("MKK_INST_AMOUNT", cancelledOrder.getTransAmount());
				instruction.put("MKK_INST_REMAINDER", cancelledOrder.getTransAmount());
				instruction.put("MKK_INST_START_DATE", cancelledOrder.getValorDate());
				instruction.put("MKK_INST_START_TIME", cancelledOrder.getEarliestTime());
				instruction.put("MKK_INST_END_DATE", cancelledOrder.getLatestDate());
				instruction.put("MKK_INST_END_TIME", cancelledOrder.getLatestTime());
				instruction.put("MKK_INST_PRIORITY", cancelledOrder.getMbrPriority());
				instruction.put("MKK_INST_ISINMIC_OID", cancelledOrder.getIsinMicOid());
				instruction.put("MKK_INST_FROM_MEMBER_OID", cancelledOrder.getSdrMbrIdOid());
				instruction.put("MKK_INST_FROM_ACC_OID", cancelledOrder.getSdrInvAccNoOid());
				instruction.put("MKK_INST_FROM_SUB_OID", cancelledOrder.getSdrInvSubaccNoOid());
				instruction.put("MKK_INST_MSG_SEQ_NO", cancelledOrder.getMsgSeqNo());
				instruction.put("MKK_INST_MSG_ID_OID", cancelledOrder.getMsgIdOid());
				instruction.put("MKK_INST_CSD_PRIORITY", TransferConstants.KT_DEFAULT_CSD_PRIORITY);
				if (cancelledOrder.getImmediateTransfer().equals(KSPConstants.TRANSFER_IS_IMMEDIATE)) {
					instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
				}
				else {
					instruction.put("MKK_INST_STATUS", KSPConstants.ILK_GIRIS);
				}

				// 1 işlem tipi DOG ise
				if (cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_DIRECT)) {

					if (sendIssuerConfirm) {
						instruction.put("MKK_INST_CODE_OID", ktblkOid);
						instruction.put("MKK_INST_PIECED", cancelledOrder.getParcaliBlokaj());
						instruction.put("MKK_INST_TO_MEMBER_OID", cancelledOrder.getSdrMbrIdOid());
						instruction.put("MKK_INST_TO_ACC_OID", cancelledOrder.getSdrInvAccNoOid());
						instruction.put("MKK_INST_TO_SUB_OID", tekaOid);
					}
					else {
						String instCode = KSPConstants.KIYMET_TRANSFER_TALIMATI;			
						instruction.put("MKK_INST_CODE_OID", (TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(instCode).getAsString("MKK_INST_CODE_OID")));
						instruction.put("MKK_INST_PIECED", cancelledOrder.getParcaliTrans());
						instruction.put("MKK_INST_TO_MEMBER_OID", cancelledOrder.getRcvMbrIdOid());
						instruction.put("MKK_INST_TO_ACC_OID", cancelledOrder.getRcvInvAccNoOid());
						instruction.put("MKK_INST_TO_SUB_OID", cancelledOrder.getRcvInvSubaccNoOid());
					}

					cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
				}

				// 2 işlem tipi KUO ise
				if (cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)) {
					instruction.put("MKK_INST_CODE_OID", ktblkOid);
					instruction.put("MKK_INST_PIECED", cancelledOrder.getParcaliBlokaj());
					instruction.put("MKK_INST_TO_MEMBER_OID", cancelledOrder.getSdrMbrIdOid());
					instruction.put("MKK_INST_TO_ACC_OID", cancelledOrder.getSdrInvAccNoOid());
					instruction.put("MKK_INST_TO_SUB_OID", tekaOid);

					cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
				}
				
				if (KSPConstants.EVET.equals(CacheUtil.getGeneralParamValue(TransferConstants.F072_ERROR_CODE_PARAM, KSPConstants.EVET))) {
					
					if (!(cancelledOrder.getSdrMbrIdOid().equals(cancelledOrder.getRcvMbrIdOid()))) {
					
						if(!(receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB) ||
								receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB) ||
								receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB) ||
								receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.AK_TEMERRUT_HESABI) ||
								receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.HALKA_ARZ) ||
								receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB)||
								receiverAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.AK_HATA_PORTFOY_HESABI))) {
						
							StringBuilder queryBuilder = new StringBuilder();
							
							queryBuilder.append(" select secPol from SecAcceptancePolicy as secPol where");
							queryBuilder.append(" (secPol.policyChangeDate, secPol.memberByForMbrIdOid, secPol.memberByMbrIdOid) in");
							queryBuilder.append(" (select max(sap.policyChangeDate),sap.memberByForMbrIdOid,sap.memberByMbrIdOid from SecAcceptancePolicy as sap");
							queryBuilder.append(" where sap.memberByForMbrIdOid =:uygulananOid and sap.memberByMbrIdOid =:uygulayanOid");
							queryBuilder.append(" and trunc(sap.policyChangeDate) < to_date(:today, 'YYYYMMDD') group by sap.memberByMbrIdOid, sap.memberByForMbrIdOid)");
							@SuppressWarnings("unchecked")
							Query<SecAcceptancePolicy> query = session.createQuery(queryBuilder.toString());
		
							query.setParameter("uygulananOid", cancelledOrder.getSdrMbrIdOid());
							query.setParameter("uygulayanOid",  cancelledOrder.getRcvMbrIdOid());
							query.setParameter("today", new MKKDateTime(true).toString());
							List<SecAcceptancePolicy> resultList = query.list();
		
							if(!resultList.isEmpty()) {
								String logPolicy = "KT18 >> validate >>" + KSPConstants.CSV_END_OF_LINE; 
								boolean checkControl = false;
								boolean hasError = false; 
								boolean infoEmpty = TransferUtil.isInvestorInfoEmpty(cancelledOrder.getRcvTitle(), cancelledOrder.getRcvRegNo(),
										cancelledOrder.getRcvFname(), cancelledOrder.getRcvLname());
								SecAcceptancePolicy policy = resultList.get(0);
								logPolicy += " SecAcceptancePolicy objid: " + policy.getObjid() + KSPConstants.CSV_END_OF_LINE;
								logPolicy += " infoEmpty: " + infoEmpty + KSPConstants.CSV_END_OF_LINE;
								logPolicy += " transferType: " + cancelledOrder.getSecTransOpType();
								
								if(StringUtils.equals(cancelledOrder.getSecTransOpType(),KSPConstants.TRANSFER_TYPE_DIRECT)) {
									if(!infoEmpty && StringUtils.equals(policy.getDirectApproval(),KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ONLY_ACCOUNT_NO_ENOUGH))
											checkControl = true;
								}
								if(StringUtils.equals(cancelledOrder.getSecTransOpType(),KSPConstants.TRANSFER_TYPE_DIRECT)) {
									if(StringUtils.equals(policy.getDirectApproval(),KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ACCOUNT_AND_NAME_REQUIRED)) {
										if (infoEmpty)
											hasError = true;
										else
											checkControl = true;
									}
								}
								if(StringUtils.equals(cancelledOrder.getSecTransOpType(),KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)) {
									if(!infoEmpty && StringUtils.equals(policy.getKuoBorcKabul(),KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ONLY_ACCOUNT_ENOUGH))
											checkControl = true;
								}
								if(StringUtils.equals(cancelledOrder.getSecTransOpType(),KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)) {
									if(StringUtils.equals(policy.getKuoBorcKabul(),KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ACCOUNT_AND_NAME_REQUIRED)) {
										if (infoEmpty) 
											hasError = true;								
										else 
											checkControl = true;
									}
								}
								
								MkkLogger.log(MkkLevel.INFO, logPolicy);

								if(hasError) {
									throw new KSPException(ErrorConstants.F072_errorCode, " Alan  Yatırımcı Ad/Soyad/Ünvan veya MKK Sicil No bilgisi uyumlu olmalıdır.");
								}
								if(checkControl)
									TransferUtil.findMatchInvestorToMessage(receiverMemberSP.getAsString("MBR_ID"),
											receiverAccountSP.getAsString("ACC_NO"), cancelledOrder.getRcvTitle(), cancelledOrder.getRcvRegNo(),
											cancelledOrder.getRcvFname(), cancelledOrder.getRcvLname(), true,true);
							}
						}
					}
				}
				

				boolean mixToCpaTransfer = true;
				// 3 işlem tipi KARMA ise
				if (cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_MIX)) {

					investorMatch = TransferUtil.findMatchInvestorToMessage(receiverMemberSP.getAsString("MBR_ID"),
							receiverAccountSP.getAsString("ACC_NO"), cancelledOrder.getRcvTitle(), cancelledOrder.getRcvRegNo(),
							cancelledOrder.getRcvFname(), cancelledOrder.getRcvLname(), false, false);
					
					if (!investorMatch.equals("Y079")) {
						mixToCpaTransfer = false;
					}

					// 3.1 işlem tipi KARMA KUO ise
					if (mixToCpaTransfer) {
						instruction.put("MKK_INST_CODE_OID", ktblkOid);
						instruction.put("MKK_INST_PIECED", cancelledOrder.getParcaliBlokaj());
						instruction.put("MKK_INST_TO_MEMBER_OID", cancelledOrder.getSdrMbrIdOid());
						instruction.put("MKK_INST_TO_ACC_OID", cancelledOrder.getSdrInvAccNoOid());
						instruction.put("MKK_INST_TO_SUB_OID", tekaOid);

						cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
					}
					else { // 3.2 işlem tipi KARMA DOG ise

						if (sendIssuerConfirm) {
							instruction.put("MKK_INST_CODE_OID", ktblkOid);
							instruction.put("MKK_INST_PIECED", cancelledOrder.getParcaliBlokaj());
							instruction.put("MKK_INST_TO_MEMBER_OID", cancelledOrder.getSdrMbrIdOid());
							instruction.put("MKK_INST_TO_ACC_OID", cancelledOrder.getSdrInvAccNoOid());
							instruction.put("MKK_INST_TO_SUB_OID", tekaOid);
						}
						else {
							instruction.put("MKK_INST_CODE_OID",
									(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI))
											.getAsString("MKK_INST_CODE_OID"));
							instruction.put("MKK_INST_PIECED", cancelledOrder.getParcaliTrans());
							instruction.put("MKK_INST_TO_MEMBER_OID", cancelledOrder.getRcvMbrIdOid());
							instruction.put("MKK_INST_TO_ACC_OID", cancelledOrder.getRcvInvAccNoOid());
							instruction.put("MKK_INST_TO_SUB_OID", cancelledOrder.getRcvInvSubaccNoOid());
						}

						cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
					}
				}

				// Ek tanım Bağlam ve mülküyet değişiyor ise ihraccı onayına gönderiliyor..
				if (sendIssuerConfirm)
					cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_ISSUER_CONFIRM);
				
				
				String ytmObjid = new MemberModel().findByMbrId(KSPConstants.YTM_MEMBER_CODE).getObjid();				
				boolean isYTM = false;
				if(StringUtils.equals(instruction.getAsString("MKK_INST_TO_MEMBER_OID"),ytmObjid) || StringUtils.equals(instruction.getAsString("MKK_INST_FROM_MEMBER_OID"),ytmObjid)) {
					if(instruction.getAsString("MKK_INST_CODE_OID").equals(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI)
							.getAsString("MKK_INST_CODE_OID"))){
						instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
						isYTM = true;
					}
				}
				
				SP returnInstruction = ServiceExecuter.execute(instruction);
				
				if(isYTM){
					SP notifSPforYTM = new SP(orderSP);
					TransferUtil.collectInstructionsDetailsForYTM(notifSPforYTM, instruction, returnInstruction);
					TransferUtil.sendYTMNotification(notifSPforYTM, String.valueOf(orderIndex));
				}

				cancelledOrder.setConfirmMsgIdOid(orderSP.getAsString(TransferConstants.MESSAGE_MESSAGE_OID));

				session.update(cancelledOrder);
				orderSP.put("orderIndex", ErrorConstants._0000_errorCode);

				// İşlem Karşı üyenin onayına düşecekse PURPOSE REQUEST_TRANSFER bildirimi yapılmalıdır.
				if (!sendIssuerConfirm && ((cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_MIX) && mixToCpaTransfer)
				        || cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED))) {

					SP transferDetailSP = TransferUtil.getNotifiInfoForRequestTransfer(cancelledOrder.getMsgIdOid(), relatedOrderRowNo.toString()); 
					if (receiverMemberSP.getAsString("MBR_ID").equals(KSPConstants.TAKASBANK_CODE)) {
						// Put transfer details
						requestTransferTVSNotifSP = new SP(transferDetailSP);
						
						// Other params
						requestTransferTVSNotifSP.putAll(orderSP, new String[] {
						        KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
						        KSPConstants.MESSAGE_PARAM_MESSAGE_OID,
						        KSPConstants.MESSAGE_PARAM_TYPE,
						        KSPConstants.MESSAGE_PARAM_SENDER_USER,
						        KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,
						        KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE
						});
						
						requestTransferTVSNotifSP.put("PURPOSE", TransferConstants.PURPOSE_REQUEST_TRANSFER_TVS_NOTIF);
						requestTransferTVSNotifSP.put("PURPOSE_RT", TransferConstants.PURPOSE_REQUEST_TRANSFER);
					}

					orderSP.putAll(transferDetailSP);
					orderSP.put("PURPOSE_RT", TransferConstants.PURPOSE_REQUEST_TRANSFER);
					SP msgFuncSP = new SP();
					msgFuncSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
					msgFuncSP.put("MSG_FUNC_CODE", TransferConstants.PURPOSE_REQUEST_TRANSFER);
					msgFuncSP = ServiceExecuter.execute(msgFuncSP);
					orderSP.put("MSG_FUNCTION_OID_RT", msgFuncSP.getAsString("MSG_FUNC_OID"));

					transferDetailSP = null;
				}
				if (sendIssuerConfirm) {
					orderSP.putAll(TransferUtil.getIssuerInfoForIssConfirmRequest(cancelledOrder.getIsinMicOid()));

					orderSP.put("PURPOSE_RT", TransferConstants.PURPOSE_ISS_CONFIRM_REQUESTS);
					SP msgFuncSP = new SP();
					msgFuncSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
					msgFuncSP.put("MSG_FUNC_CODE", TransferConstants.PURPOSE_ISS_CONFIRM_REQUESTS);
					msgFuncSP = ServiceExecuter.execute(msgFuncSP);
					orderSP.put("MSG_FUNCTION_OID_RT", msgFuncSP.getAsString("MSG_FUNC_OID"));
				}
			} // Tipi KT10 olanların sonu

			if (cancelledOrder.getOrderType().equals(KSPConstants.ORDER_TYPE_CANCEL)) {
				// gerçekleşen kısmı iptal
				if (cancelledOrder.getPartialCompleted().equals(KSPConstants.ORDER_IS_PARTIAL_COMPLETED)) {					// 
					SP receiverAccountValidSP = new SP();
					SP receiverAccountValidSPout = new SP();
					try {
						receiverAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
						receiverAccountValidSP.put("ACC_OID", cancelledOrder.getRcvInvAccNoOid().toString());
						receiverAccountValidSP.put("MIC_CODE", securitySP.getAsString("MIC"));
						receiverAccountValidSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
						receiverAccountValidSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
						receiverAccountValidSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
						receiverAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
						receiverAccountValidSP.put("KIMLIKSIZ_HESAP_KISITI", anonymous);
						receiverAccountValidSP.put("RCV_INVESTOR_SUB_ACC_NO", rcvInvestorSubAccNo);
						receiverAccountValidSP.put("SENDER_INVESTOR_SUB_ACC_NO", sdrInvestorSubAccNo);
	
						try {
							receiverAccountValidSPout = ServiceExecuter.execute(receiverAccountValidSP);
						}
						catch (KSPException e) {
							if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(cancelledOrder.getRcvInvAccNoOid().toString()))
							        && (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
								MkkLogger.log(MkkLevel.WARN, null, e);
							}
							else
								throw e;
						}
					}
					catch(KSPException e){
						TransferUtil.checkKSPErrorForYTM(cancelledOrder.getSdrMbrIdOid(), cancelledOrder.getRcvMbrIdOid(), cancelledOrder.getSdrInvAccNoOid(), cancelledOrder.getRcvInvAccNoOid(), cancelledOrder.getTransReason(),true, e);
					}
					receiverAccountValidSP.putAll(receiverAccountValidSPout);

					SP receiverAccountSPout = new SP();
					receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					receiverAccountSP.put("OID", cancelledOrder.getRcvInvAccNoOid());

					receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
					receiverAccountSP.putAll(receiverAccountSPout);
				} // Gerçekleşen kısım iptal sorusunun bittiği nokta

				orderSP.put("orderIndex", ErrorConstants._0000_errorCode);

				// İptal edilen ilgili emir....
				SecTransEntry relatedSecTransEntry = TransferUtil.getTransferInformation(cancelledOrder.getRelatedSecTransEntry());

				// İlgili talimatlar bulunuyor...
				SP relatedInstructionSP = TransferUtil.call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(relatedSecTransEntry.getMsgIdOid(),
						relatedSecTransEntry.getMsgSeqNo().toString());

				boolean kttrnVar = false;

				// kttrn TALİMATLARI YARATILMIŞ MI? YANİ KARŞI TARAFA AKTARIM İÇİN TALİMAT VAR MI?
				for (int j = 0; j < relatedInstructionSP.getSize("INST_TABLE"); j++) {

					if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID").equals(TransferUtil
							.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI).getAsString("MKK_INST_CODE_OID"))) {
						kttrnVar = true;
					}
				}

				// ilgili talimatların tamamı bitiyor..
				cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
				cancelledOrder.setConfirmMsgIdOid(orderSP.getAsString(TransferConstants.MESSAGE_MESSAGE_OID));
				session.update(cancelledOrder);

				session.flush();

				// KTTRN YOKSA
				if (!kttrnVar) {
					// ilgili iptal mesajı tamamlanıyor..
					cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
					cancelledOrder.setTransferComment(description);
					cancelledOrder.setConfirmMsgIdOid(orderSP.getAsString(TransferConstants.MESSAGE_MESSAGE_OID));
					session.update(cancelledOrder);
					session.flush();

					// İptal edilmek istenen emir KUG yada KUO ise ve henüz KO
					// aşamasına gelmemişse
					// gönderen üye tarafından iptal edildiği takdirde alan
					// üyeye bilgilendirme amacıyla
					// CANCELLED_REQUEST_TRANSFER mesajı gönderilir.
					// !relatedSecTransEntry.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_DIRECT)&&
					if ((relatedSecTransEntry.getOpStat().equals(KSPConstants.ORDER_STATUE_CONFIRM)
							|| relatedSecTransEntry.getOpStat().equals(KSPConstants.ORDER_STATUE_FIRST_ACCEPT)
							|| relatedSecTransEntry.getOpStat().equals(KSPConstants.ORDER_STATUE_FIRST_REFUSE)))

					/*
					 * &&(relatedSecTransEntry.getSecTransOpType().equals( KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED) ||relatedSecTransEntry.getSecTransOpType().equals(
					 * KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_ENTER)))
					 */
					{
						SP spNotifInfo = TransferUtil.getNotifiInfoForRequestTransfer(relatedSecTransEntry.getMsgIdOid(),
								relatedSecTransEntry.getMsgSeqNo().toString());
						orderSP.putAll(spNotifInfo);
						if (orderSP.existsKey("RCV_INVESTOR_REG_NO")) {
							if (orderSP.getAsString("RCV_INVESTOR_REG_NO").equals("-1")) {
								orderSP.put("RCV_INVESTOR_REG_NO", "0");
							}
						}
						// ilgili KT10 mesajının referansını almak için
						SP mesSP = new SP();
						mesSP.put("MESSAGE_OID", relatedSecTransEntry.getMsgIdOid().toString());
						mesSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
						mesSP = ServiceExecuter.execute(mesSP);
						orderSP.put("RELATED_ORDER_REF_NO", mesSP.getAsString("SENDER_REFERENCE"));
						orderSP.put("PURPOSE_RT", TransferConstants.PURPOSE_CANCELLED_REQUEST_TRANSFER);
						SP msgFuncSP = new SP();
						msgFuncSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
						msgFuncSP.put("MSG_FUNC_CODE", TransferConstants.PURPOSE_CANCELLED_REQUEST_TRANSFER);
						msgFuncSP = ServiceExecuter.execute(msgFuncSP);
						orderSP.put("MSG_FUNCTION_OID_RT", msgFuncSP.getAsString("MSG_FUNC_OID"));

					}

					// ilgili mesajın iptal edildiği işaretleniyor..
					relatedSecTransEntry.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);
					relatedSecTransEntry.setCanceledSecTransOid(cancelledOrder.getObjid());
					session.update(relatedSecTransEntry);
					session.flush();

					BigDecimal executedAmount = new BigDecimal(0);
					for (int j = 0; j < relatedInstructionSP.getSize("INST_TABLE"); j++) {
						if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
								.equals(TransferUtil
										.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
										.getAsString("MKK_INST_CODE_OID"))) {
							TransferUtil.call_CANCEL_INSTRUCTION(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_OID"),
									relatedSecTransEntry.getMsgIdOid(), KSPConstants.KALAN_IPTAL);
							BigDecimal remainder = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"));
							BigDecimal totalAmount = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"));

							executedAmount = executedAmount.add(totalAmount.subtract(remainder));
							// talimatın iptal edilmesi yerine ters yönde bir
							// KTIPT talimatı oluşturulmasına karar verildi.
						}
					}

					if (executedAmount.compareTo(new BigDecimal(0)) > 0) {
						SP instruction2 = new SP();
						String instId = TransferUtil.getTalimatID();
						String serbOid = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");
						String tekaOid = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER)
								.getAsString("subAccOid");

						instruction2.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
						instruction2.put("MKK_INST_ID", instId);
						instruction2.put("MKK_INST_SEQ_NO", "1");
						instruction2.put("MKK_INST_CODE_OID",
								(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI_IPTAL_TALIMATI))
										.getAsString("MKK_INST_CODE_OID"));
						instruction2.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
						instruction2.put("MKK_INST_ADD_DEF_CODE_OID", relatedSecTransEntry.getAddDefCodeOid().toString());
						instruction2.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
						instruction2.put("MKK_INST_AMOUNT", executedAmount);
						instruction2.put("MKK_INST_REMAINDER", executedAmount);
						instruction2.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
						instruction2.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
						instruction2.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
						instruction2.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
						instruction2.put("MKK_INST_PIECED", KSPConstants.INST_NOT_PIECED);
						instruction2.put("MKK_INST_PRIORITY", relatedSecTransEntry.getMbrPriority());
						instruction2.put("MKK_INST_FROM_MEMBER_OID", relatedSecTransEntry.getSdrMbrIdOid());
						instruction2.put("MKK_INST_TO_MEMBER_OID", relatedSecTransEntry.getSdrMbrIdOid());
						instruction2.put("MKK_INST_FROM_ACC_OID", relatedSecTransEntry.getSdrInvAccNoOid());
						instruction2.put("MKK_INST_TO_ACC_OID", relatedSecTransEntry.getSdrInvAccNoOid());
						instruction2.put("MKK_INST_ISINMIC_OID", relatedSecTransEntry.getIsinMicOid());
						instruction2.put("MKK_INST_FROM_SUB_OID", tekaOid);
						instruction2.put("MKK_INST_TO_SUB_OID", serbOid);
						instruction2.put("MKK_INST_CSD_PRIORITY", TransferConstants.KT_DEFAULT_CSD_PRIORITY);
						instruction2.put("MKK_INST_MSG_SEQ_NO", cancelledOrder.getMsgSeqNo());
						instruction2.put("MKK_INST_MSG_ID_OID", cancelledOrder.getMsgIdOid());

						instruction2.put("MKK_INST_STATUS", KSPConstants.ANLIK);

						ServiceExecuter.execute(instruction2);
					}
				}
				// KTTRN varsa
				else {
					// işlem dogrudansa ve gerçekleşen adet 0 ise iptal emrinin durumu KO yapılır.
					if (relatedSecTransEntry.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_DIRECT)
							&& new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", 0, "INST_REMAINDER"))
									.compareTo(new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", 0, "INST_AMOUNT"))) == 0) {
						cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
						cancelledOrder.setTransferComment(description);
						cancelledOrder.setConfirmMsgIdOid(orderSP.getAsString(TransferConstants.MESSAGE_MESSAGE_OID));
						session.update(cancelledOrder);
						session.flush();
					}

					// İlgili talimatlar bulunuyor
					relatedInstructionSP = TransferUtil.call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(relatedSecTransEntry.getMsgIdOid(),
							relatedSecTransEntry.getMsgSeqNo().toString());
					BigDecimal executedAmount = new BigDecimal(0);
					for (int j = 0; j < relatedInstructionSP.getSize("INST_TABLE"); j++) {
						// if(!(
						// relatedInstructionSP.getAsString("INST_TABLE",j,"INST_STAT").equals(KSPConstants.KALAN_IPTAL)||
						// relatedInstructionSP.getAsString("INST_TABLE",j,"INST_STAT").equals(KSPConstants.TUMU_IPTAL)))
						if (!(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_STAT").equals(KSPConstants.TUMU_IPTAL))) {
							if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID").equals(TransferUtil
									.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI).getAsString("MKK_INST_CODE_OID"))
									|| relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
											.equals(TransferUtil
													.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(
															KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
													.getAsString("MKK_INST_CODE_OID"))) {

								// TransferUtil.call_CANCEL_INSTRUCTION(relatedInstructionSP.getAsString("INST_TABLE",j,"INST_OID"),cancelledOrder.getMsgIdOid(),KSPConstants.TUMU_IPTAL);
								if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
										.equals(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI)
												.getAsString("MKK_INST_CODE_OID"))) {
									BigDecimal remainder = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"));
									BigDecimal totalAmount = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"));

									executedAmount = executedAmount.add(totalAmount.subtract(remainder));
								}
							}
						}
					}

					for (int j = 0; j < relatedInstructionSP.getSize("INST_TABLE"); j++) {
						// Tamamı gerçekleşmemiş KTTRN talimatları için
						if (new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER")).compareTo(new BigDecimal(0)) != 0) {
							if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
									.equals(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI)
											.getAsString("MKK_INST_CODE_OID"))) {
								// KTTRN'nin kalnı iptal ediliyor...
								TransferUtil.call_CANCEL_INSTRUCTION(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_OID"),
										relatedSecTransEntry.getMsgIdOid(), KSPConstants.KALAN_IPTAL);

								// String cancelStyle="X";
								// İlgili talimatlar iptal ediliyor
								// Tamamı bekleyen KTTRN talimatları için
								if (new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"))
										.compareTo(new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"))) == 0) {
									relatedSecTransEntry.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);
									relatedSecTransEntry.setCanceledSecTransOid(cancelledOrder.getObjid());
									session.update(relatedSecTransEntry);
									session.flush();

									for (int l = 0; l < relatedInstructionSP.getSize("INST_TABLE") && l != j; l++) {
										if (relatedInstructionSP.getAsString("INST_TABLE", l, "INST_CODE_OID")
												.equals(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)) {
											TransferUtil.call_CANCEL_INSTRUCTION(relatedInstructionSP.getAsString("INST_TABLE", l, "INST_OID"),
											        relatedSecTransEntry.getMsgIdOid(), KSPConstants.TUMU_IPTAL);

											// ilgili talimatların tamamı bitiyor..
											cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
											cancelledOrder.setTransferComment(description);
											cancelledOrder.setConfirmMsgIdOid(orderSP.getAsString(TransferConstants.MESSAGE_MESSAGE_OID));
											session.update(cancelledOrder);
											session.flush();
										}
									}
								}

								// Gerçekleşen kısmı sıfırdan büyük olan KTTRN talimatları için
								if (new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"))
										.compareTo(new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"))) != 0) {
									relatedSecTransEntry.setOpStat(KSPConstants.ORDER_STATUE_PARTIAL_CANCEL);
									relatedSecTransEntry.setCanceledSecTransOid(cancelledOrder.getObjid());
									session.update(relatedSecTransEntry);
									session.flush();

									for (int l = 0; l < relatedInstructionSP.getSize("INST_TABLE"); l++) {
										if (l != j && relatedInstructionSP.getAsString("INST_TABLE", l, "INST_CODE_OID")
												.equals(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)) {
											TransferUtil.call_CANCEL_INSTRUCTION(relatedInstructionSP.getAsString("INST_TABLE", l, "INST_OID"),
											        relatedSecTransEntry.getMsgIdOid(), KSPConstants.TUMU_IPTAL);

										}
									}
								}
							}
						}

						// işlem üye içi değilse ve KTTRN talimatının
						// gerçekleşen kısmı 0'dan büyükse iptal talep emri
						// karşı tarafın onayına düşeceğinden
						// REQUEST_CANCEL_TRANSFER bildirimi yapılması gerekir

						if ((new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"))
								.compareTo(new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"))) != 0)
								&& relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
										.equals(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI)
												.getAsString("MKK_INST_CODE_OID"))
								&& !cancelledOrder.getSdrMbrIdOid().toString().equals(cancelledOrder.getRcvMbrIdOid().toString()))

						{
							SP spNotifInfo = TransferUtil.getNotifiInfoForRequestTransfer(relatedSecTransEntry.getMsgIdOid(),
									relatedSecTransEntry.getMsgSeqNo().toString());
							orderSP.putAll(spNotifInfo);
							if (orderSP.existsKey("RCV_INVESTOR_REG_NO")) {
								if (orderSP.getAsString("RCV_INVESTOR_REG_NO").equals("-1")) {
									orderSP.put("RCV_INVESTOR_REG_NO", "0");
								}
							}
							// ilgili KT10 mesajının referansını almak için
							SP mesSP = new SP();
							mesSP.put("MESSAGE_OID", relatedSecTransEntry.getMsgIdOid().toString());
							mesSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
							mesSP = ServiceExecuter.execute(mesSP);
							orderSP.put("RELATED_ORDER_REF_NO", mesSP.getAsString("SENDER_REFERENCE"));
							if (new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"))
									.compareTo(new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"))) == 0) {
								orderSP.put("PURPOSE_RT", TransferConstants.PURPOSE_CANCELLED_REQUEST_TRANSFER);
							}
							else {
								orderSP.put("PURPOSE_RT", TransferConstants.PURPOSE_REQUEST_CANCEL_TRANSFER);
							}
							SP msgFuncSP = new SP();
							msgFuncSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
							if (new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"))
									.compareTo(new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"))) == 0) {
								msgFuncSP.put("MSG_FUNC_CODE", TransferConstants.PURPOSE_CANCELLED_REQUEST_TRANSFER);
							}
							else {
								msgFuncSP.put("MSG_FUNC_CODE", TransferConstants.PURPOSE_REQUEST_CANCEL_TRANSFER);
							}
							msgFuncSP = ServiceExecuter.execute(msgFuncSP);
							orderSP.put("MSG_FUNCTION_OID_RT", msgFuncSP.getAsString("MSG_FUNC_OID"));
						}

					} // KTTRN var ilgili KTBLK iptal edilecek for döngüsü....

					SP notifSP = new SP();
					notifSP.putAll(orderSP);
					notifSP.put("MESSAGE_OID", cancelledOrder.getMsgIdOid());
					// Notification'a bildirim yapılacak...
					TransferUtil.call_NOTIFICATION(notifSP,
							String.valueOf(orderIndex),
					        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

					// işlem üye içi ise ve gerceklesen kisim >0 ise
					// ilk onay ve kabul onay çağırılmadan ilgili talimatların
					// oluşması sağlanır
					// ve işlemler sona erdirilir

					if (cancelledOrder.getSdrMbrIdOid().toString().equals(cancelledOrder.getRcvMbrIdOid().toString())
							&& new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", 0, "INST_REMAINDER"))
									.compareTo(new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", 0, "INST_AMOUNT"))) != 0) {
						if (cancelledOrder.getPartialCompleted().equals(KSPConstants.ORDER_IS_PARTIAL_COMPLETED)) {
							SP instruction2 = new SP();
							String instId = TransferUtil.getTalimatID();
							instruction2.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
							instruction2.put("MKK_INST_ID", instId);
							instruction2.put("MKK_INST_SEQ_NO", "1");
							instruction2.put("MKK_INST_CODE_OID",
									(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFERI_IPTAL_GERI_DONUS_TALIMATI))
											.getAsString("MKK_INST_CODE_OID"));
							instruction2.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
							instruction2.put("MKK_INST_ADD_DEF_CODE_OID", relatedSecTransEntry.getAddDefCodeOid().toString());
							instruction2.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
							instruction2.put("MKK_INST_AMOUNT", executedAmount);
							instruction2.put("MKK_INST_REMAINDER", executedAmount);
							instruction2.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
							instruction2.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
							instruction2.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
							instruction2.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
							instruction2.put("MKK_INST_PIECED", KSPConstants.INST_NOT_PIECED);
							instruction2.put("MKK_INST_PRIORITY", relatedSecTransEntry.getMbrPriority());
							instruction2.put("MKK_INST_FROM_MEMBER_OID", relatedSecTransEntry.getRcvMbrIdOid());
							instruction2.put("MKK_INST_TO_MEMBER_OID", relatedSecTransEntry.getSdrMbrIdOid());
							instruction2.put("MKK_INST_FROM_ACC_OID", relatedSecTransEntry.getRcvInvAccNoOid());
							instruction2.put("MKK_INST_TO_ACC_OID", relatedSecTransEntry.getSdrInvAccNoOid());
							instruction2.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
							instruction2.put("MKK_INST_FROM_SUB_OID", relatedSecTransEntry.getRcvInvSubaccNoOid());
							instruction2.put("MKK_INST_TO_SUB_OID", relatedSecTransEntry.getSdrInvSubaccNoOid());
							instruction2.put("MKK_INST_CSD_PRIORITY", TransferConstants.KT_DEFAULT_CSD_PRIORITY);
							instruction2.put("MKK_INST_MSG_SEQ_NO", cancelledOrder.getMsgSeqNo());
							instruction2.put("MKK_INST_MSG_ID_OID", cancelledOrder.getMsgIdOid());
							instruction2.put("MKK_INST_STATUS", KSPConstants.ANLIK);

							SP returnInstruction = ServiceExecuter.execute(instruction2);
							
							SP notifSPforYTM = new SP(orderSP);	
							
							String ytmObjid = new MemberModel().findByMbrId(KSPConstants.YTM_MEMBER_CODE).getObjid();				
							if(relatedSecTransEntry.getRcvMbrIdOid().equals(ytmObjid) || relatedSecTransEntry.getSdrMbrIdOid().equals(ytmObjid)) {
								TransferUtil.collectInstructionsDetailsForYTM(notifSPforYTM, instruction2, returnInstruction);
								TransferUtil.sendYTMNotification(notifSPforYTM, String.valueOf(orderIndex));
							}
						}
						cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
						cancelledOrder.setConfirmMsgIdOid(orderSP.getAsString(TransferConstants.MESSAGE_MESSAGE_OID));
						session.update(cancelledOrder);

						relatedSecTransEntry.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);
						relatedSecTransEntry.setCanceledSecTransOid(cancelledOrder.getObjid());
						session.update(relatedSecTransEntry);
						session.flush();
					}
				}

				session.update(cancelledOrder);
			}

			session.flush();

			if (orderSP.existsKey("PURPOSE_RT") && orderSP.existsKey("MSG_FUNCTION_OID_RT")) {
				orderSP.put("PURPOSE", orderSP.getAsString("PURPOSE_RT"));
				orderSP.put("MSG_FUNCTION_OID", orderSP.getAsString("MSG_FUNCTION_OID_RT"));
				if (cancelledOrder.getOrderType().equals(KSPConstants.ORDER_TYPE_CANCEL))
					orderSP.put("KT11_MESSAGE_ID", relatedMessageId);
				
				if(orderSP.getAsString("PURPOSE_RT").equals(TransferConstants.PURPOSE_ISS_CONFIRM_REQUESTS)) {
					// ISS_CONFIRM_REQUEST icin sadece template de tanimli olan parametreler set ediliyor. (MKS2-6514)
					SP notifSP = new SP();
					notifSP.putAll(orderSP, new String[] { KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID, 
					        KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
							KSPConstants.MESSAGE_PARAM_MESSAGE_OID, 
							KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,
							KSPConstants.MESSAGE_PARAM_SENDER_USER,
							KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE,
							"ISSUER_MBR_ID", "ISSUER_MBR_TITLE"});
					
					TransferUtil.call_NOTIFICATION(notifSP,
							String.valueOf(orderIndex),
					        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				} 
				else {
					TransferUtil.call_NOTIFICATION(orderSP,
							String.valueOf(orderIndex),
					        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				}

				// For TVS
				if (requestTransferTVSNotifSP != null) {
					TransferUtil.call_NOTIFICATION(requestTransferTVSNotifSP,
					        String.valueOf(orderIndex),
					        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				}
			}

			if (orderSP.getAsString("SENDER_TYPE").equals(KSPConstants.MKK_KULLANICISI)) {
				if (TransferUtil.notifSecTransBetweenDifferentInvs(cancelledOrder.getRcvInvAccNoOid(), cancelledOrder.getSdrInvAccNoOid())) {
					orderSP.remove("MSG_FUNCTION_OID");
					orderSP.remove("PURPOSE");
					orderSP.put("PURPOSE", TransferConstants.PURPOSE_NOTIFY_SEC_TRANS_BETWEEN_DIFFERENT_INVS);
					orderSP.put("SDR_MEMBER_CODE", senderMemberSP.getAsString("MBR_ID"));
					orderSP.put("SDR_MBR_TITLE", senderMemberSP.getAsString("MBR_TITLE"));
					orderSP.put("SDR_ACC_NO", senderAccountSP.getAsString("ACC_NO"));
					orderSP.put("RCV_MEMBER_CODE", receiverMemberSP.getAsString("MBR_ID"));
					orderSP.put("RCV_MBR_TITLE", receiverMemberSP.getAsString("MBR_TITLE"));
					orderSP.put("RCV_ACC_NO", receiverAccountSP.getAsStringNotFound("ACC_NO"));
					orderSP.put("SDR_USER_CODE", orderSP.getAsString("SENDER"));
					TransferUtil.call_NOTIFICATION(orderSP,
							String.valueOf(orderIndex),
					        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				}
			}
		}
		catch (KSPException e) {
			// orderSP'nin içinde KT_NO_NOTIFICATION veya FROM_TVS parametresi varsa
			// KT10 ekranından gelen giriş işleminin onayıdır notification yapılmamalıdır veya TVSden gelen KT10 mesajının onayıdır bu durumda bildirim KT10 da atılacaktır.
			if (!orderSP.existsKey(TransferConstants.KT_NO_NOTIFICATION) && !orderSP.existsKey(TransferConstants.KT_FROM_TVS)) {
				TransferUtil.call_NOTIFICATION(orderSP,
						orderSP.getAsString("ORDER_INDEX"),
						e.getCode(),
						e.getMessage());
			}
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return orderSP;
	}

	private static void makeAcceptValidation(SecTransEntry cancelledOrder, SP orderSP, String micCode, String rcvInvestorSubAccNo, String sdrInvestorSubAccNo, boolean anonymous,
	        boolean makeABSCheck)
	        throws KSPException {
		try {
			SP senderAccountValidSP = new SP();
			SP receiverAccountSP = new SP();

			try {
				senderAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				senderAccountValidSP.put("ACC_OID", cancelledOrder.getSdrInvAccNoOid().toString());
				senderAccountValidSP.put("MIC_CODE", micCode);
				senderAccountValidSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
				senderAccountValidSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				senderAccountValidSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
				senderAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				senderAccountValidSP.put("KIMLIKSIZ_HESAP_KISITI", anonymous);
				senderAccountValidSP.put("RCV_INVESTOR_SUB_ACC_NO", rcvInvestorSubAccNo);
				senderAccountValidSP.put("SENDER_INVESTOR_SUB_ACC_NO", sdrInvestorSubAccNo);

				try {
					ServiceExecuter.execute(senderAccountValidSP);
				}
				catch (KSPException e) {
					if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(cancelledOrder.getSdrInvAccNoOid().toString()))
					        && (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
						MkkLogger.log(MkkLevel.WARN, null, e);
					}
					else
						throw e;
				}

				receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				receiverAccountSP.put("ACC_OID", cancelledOrder.getRcvInvAccNoOid().toString());
				receiverAccountSP.put("MIC_CODE", micCode);
				receiverAccountSP.put("USER_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
				receiverAccountSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				receiverAccountSP.put("MSG_FUNCTION", orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
				receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
				receiverAccountSP.put("KIMLIKSIZ_HESAP_KISITI", anonymous);
				receiverAccountSP.put("RCV_INVESTOR_SUB_ACC_NO", rcvInvestorSubAccNo);
				receiverAccountSP.put("SENDER_INVESTOR_SUB_ACC_NO", sdrInvestorSubAccNo);

				try {
					ServiceExecuter.execute(receiverAccountSP);
				}
				catch (KSPException e) {
					if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(cancelledOrder.getRcvInvAccNoOid().toString()))
					        && (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
						MkkLogger.log(MkkLevel.WARN, null, e);
					}
					else
						throw e;
				}
			}
			catch (KSPException e) {
				TransferUtil.checkKSPErrorForYTM(cancelledOrder.getSdrMbrIdOid(), cancelledOrder.getRcvMbrIdOid(), cancelledOrder.getSdrInvAccNoOid(), cancelledOrder.getRcvInvAccNoOid(), cancelledOrder.getTransReason(),true, e);
			}

			/**
			 * OR50 ABS Kontrol Servisi-fyesiltas
			 */
			if (makeABSCheck) {
				SP controlSP = new SP();
				controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
				controlSP.put("MSG_TYPE", orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				controlSP.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
				controlSP.put("FROM_MBR_ID_OID", cancelledOrder.getSdrMbrIdOid().toString());
				controlSP.put("FROM_CSD_ACC_ID_OID", cancelledOrder.getSdrInvAccNoOid().toString());
				controlSP.put("ISIN_MIC_OID", cancelledOrder.getIsinMicOid());
				controlSP.put("TO_CSD_ACC_ID_OID", cancelledOrder.getRcvInvAccNoOid());
				controlSP.put("TRANSFER_REASON", cancelledOrder.getTransReason());
				ServiceExecuter.execute(controlSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.KT_APP_OR_REF_SECURITY_TRANSFER)
	public SP processOrderAppOrRefSecurityTransfer(SP spin) throws KSPException {
		SP spOut = new SP();
		try {

			String messageId = spin.getAsString(PARAM_KEY_RELATED_MSG_ID);

 
			String seqNo = spin.getAsString(PARAM_KEY_SEQ_NO);
			String mbrId = spin.getAsString(PARAM_KEY_MBR_ID);
			String refuseReason = spin.getAsString(PARAM_KEY_REFUSE_REASON);
			String appOrRef = spin.getAsString(PARAM_KEY_APP_OR_REF);
			String sender = spin.getAsString(PARAM_KEY_SENDER);

			Session session = HibernateUtil.getSession();
			String msgOid = "";
			SP spInMessage = new SP();
			spInMessage.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			spInMessage.put(PARAM_KEY_MESSAGE_ID, messageId);
			SP spOutMessage = ServiceExecuter.execute(spInMessage);
			if (spOutMessage.existsKey(PARAM_KEY_MESSAGE_OID))
				msgOid = spOutMessage.getAsString(PARAM_KEY_MESSAGE_OID);
			else
				throw new KSPException(ErrorConstants.MY42_errorCode, "Mesaj Bilgisi kaydi tanimlanmis olmalidir.");
			

			SP controlSP = new SP();

			if (StringUtils.equals(appOrRef, RET)) {
				if (!StringUtils.isNotBlank(refuseReason)) {
					throw new KSPException(ErrorConstants.M072_errorCode,
									"Mesajın işlevi red giriş yada red onay ise açıklama alanı dolu olmalıdır.");
				}
				controlSP.setServiceName(MksServiceEnum.KT_FIRST_REFUSE_TRANSFER);
				controlSP.put(PARAM_KEY_PURPOSE, TransferConstants.PURPOSE_FIRST_REFUSE);

			} else {
				controlSP.setServiceName(MksServiceEnum.KT_FIRST_ACCEPT_TRANSFER);
				controlSP.put(PARAM_KEY_PURPOSE, TransferConstants.PURPOSE_FIRST_ACCEPT);

			}

			String opStat = "";
			String valorDateStr = "";
			String guaranteed ="";
			String remainder ="";
			String parcaliTrans="";
			String subractRemainderFromAmount ="";
			String instCode ="";

			StringBuilder stringQuery = new StringBuilder();	
			stringQuery.append("  SELECT sectransen0_.OP_STAT, ");
			stringQuery.append("    TO_CHAR (sectransen0_.VALOR_DATE, 'yyyyMMdd'), ");
			stringQuery.append("    sectransen0_.GUARANTEED, ");
			stringQuery.append("    instructio1_.REMAINDER, ");
			stringQuery.append("    sectransen0_.PARCALI_TRANS, ");
			stringQuery.append("    instructio1_.AMOUNT-instructio1_.REMAINDER, ");
			stringQuery.append("    instructio1_.INST_CODE_OID ");
			stringQuery.append("  FROM MESSAGES message3_, ");
			stringQuery.append("    (SEC_TRANS_ENTRIES sectransen0_  ");
			stringQuery.append("    LEFT OUTER JOIN INSTRUCTIONS instructio1_ ON instructio1_.MSG_ID_OID = sectransen0_.MSG_ID_OID  ");
			stringQuery.append("    AND instructio1_.MSG_SEQ_NO = sectransen0_.MSG_SEQ_NO ), ");
			stringQuery.append("    MEMBERS mbrs ");
			stringQuery.append("  WHERE sectransen0_.RECORD_STATUS = 'A' ");
			stringQuery.append("    AND message3_.RECORD_STATUS = 'A' ");
			stringQuery.append("    AND mbrs.RECORD_STATUS = 'A' ");
			stringQuery.append("    AND sectransen0_.CANCELED_SEC_TRANS_OID IS NULL ");
			stringQuery.append("    AND sectransen0_.MSG_ID_OID = message3_.objid ");
			stringQuery.append("    AND sectransen0_.RCV_MBR_ID_OID = mbrs.OBJID ");
			stringQuery.append("    AND sectransen0_.ORDER_TYPE = 'N' ");
			stringQuery.append("    AND message3_.MESSAGE_ID = :messageId ");
			stringQuery.append("    AND sectransen0_.MSG_SEQ_NO =  :msgSeqNo  ");
			stringQuery.append("    AND mbrs.MBR_ID = :mbrId ");
			stringQuery.append("    AND ROWNUM <= 1 ");
			
			Query<Object[]> query = session.createSQLQuery(stringQuery.toString());
			query.setParameter(QUERY_PARAM_MESSAGE_ID, messageId);
			query.setParameter(QUERY_PARAM_MSG_SEQ_NO, seqNo);
			query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			
			List<Object[]> list = query.list();	
			if (list.isEmpty()) {
				throw new KSPException(ErrorConstants.YF92_errorCode, "Kayıt bulunamadı.");
			} else {
				Object[] row = list.get(0);
				opStat                     = Tools.defaultEmptyIfNull(row[0]);
				valorDateStr               = Tools.defaultEmptyIfNull(row[1]);
				guaranteed                 = Tools.defaultEmptyIfNull(row[2]);
				remainder                  = Tools.defaultEmptyIfNull(row[3]);
				parcaliTrans               = Tools.defaultEmptyIfNull(row[4]);
				subractRemainderFromAmount = Tools.defaultEmptyIfNull(row[5]);
				instCode                   = Tools.defaultEmptyIfNull(row[6]);
	
				if (!StringUtils.equals(opStat, KSPConstants.OP_STAT_ONAY)) {
					throw new KSPException(ErrorConstants.KT164_errorCode, "Sadece “ON” statüsündeki kayıtlar için işlem yapılabilir.");
				} else {
					MKKDateTime valorDate = new MKKDateTime(valorDateStr);
					MKKDateTime today = new MKKDateTime(true);
					if (!MKKDateTimeUtil.isEqualsDate(valorDate, today)) {
						throw new KSPException(ErrorConstants.MB002_errorCode, "Valör tarihi güncel tarihe eşit olmalıdır");
					} else if (!((MKKDateTimeUtil.isEqualsDate(valorDate, today) 
									|| StringUtils.equals( guaranteed,"Y") 
									&& new BigDecimal(remainder).compareTo(BigDecimal.ZERO)== 0  
									&& MKKDateTimeUtil.isGreaterThanOrEqualToDate(valorDate, today))
							  && ((StringUtils.equals(opStat, KSPConstants.OP_STAT_ONAY) 
											  && (new BigDecimal(remainder).compareTo(BigDecimal.ZERO)== 0  && StringUtils.equals(parcaliTrans, "N") || StringUtils.equals(parcaliTrans, "Y") 
											  && new BigDecimal(subractRemainderFromAmount).compareTo(BigDecimal.ZERO) >= 0) 
											  && StringUtils.equals(instCode, "KTBLK"))
											  || StringUtils.equals(opStat, "DO")))) {
						throw new KSPException(ErrorConstants.KT163_errorCode, "Onay/Ret işlemi için uygun kayıt bulunamamıştır.");

					} else {
						controlSP.put(PARAM_KEY_TYPE, KSPConstants.KIYMET_TRANSFER);
						controlSP.put(PARAM_KEY_SENDER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
						controlSP.put(PARAM_KEY_CHECK_FLAG, "1");
						controlSP.put(PARAM_KEY_SENDER_MEMBER, mbrId);
						controlSP.put(PARAM_KEY_ORDER_NO, seqNo);
						controlSP.put(PARAM_KEY_KT_PROCESS_TO_END_AUTH_FLAG, "1");
						controlSP.put(PARAM_KEY_RELATED_MESSAGE_ID, messageId);
						controlSP.put(PARAM_KEY_MESSAGE_ID, spin.getAsString(PARAM_KEY_MESSAGE_ID));
						controlSP.put(PARAM_KEY_SENDER, sender);
						controlSP.put(PARAM_KEY_MESSAGE_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
						controlSP.put(PARAM_KEY_DESCRIPTION, refuseReason);
						controlSP.put(PARAM_KEY_ORDER_INDEX, KSPConstants.ORDER_INDEX_1);
						spOut = ServiceExecuter.execute(controlSP);
					}

				}
			}
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}