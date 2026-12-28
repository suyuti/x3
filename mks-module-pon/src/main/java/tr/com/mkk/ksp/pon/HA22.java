package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PublicOfferTransfer;
import tr.com.mkk.ksp.pon.orm.PublicOfferTransferLog;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Pon)
public class HA22 {

	// ----------------------------------------------------
	// Onaylanmamış ihraç dağıtım talep durumlarını tutar
	// ----------------------------------------------------
	private static String[] unapprvPubOffTransReqOpStats = { KSPConstants.ORDER_STATUE_ENTER, KSPConstants.ORDER_STATUE_CONFIRM,
			KSPConstants.ORDER_STATUE_FIRST_ENTER, KSPConstants.ORDER_STATUE_FIRST_REFUSE };

	// ----------------------------------------------------
	// Onaylanmamış ihraç dağıtım talep durumlarını tutar
	// ----------------------------------------------------
	private static String[] unapprvPubOffTransReqOpTrasferFlags = { null, PonConstants.PON_TRANSFER_NEW, null, null };

	// -----------------------------------------------------------------------------------------------
	// Onaylanmamış ihraç dağıtım talep durumlarını iptale çekmek için mesaj
	// fonksiyonlarını tutar
	// "unapprovedPubOffTransReqOpStats" arrayindeki durum kodlarıyla birebir
	// eşleşmesi gerekir.
	// -----------------------------------------------------------------------------------------------
	private static String[] cancelPubOffTransReqPurposes = { PonConstants.PURPOSE_HA22_CANCEL_NEW_PUB_OFF_TRANS_REQ,
			PonConstants.PURPOSE_HA22_CANCEL_APPROVE_PUB_OFF_TRANS_REQ, PonConstants.PURPOSE_HA22_CANCEL_FIRST_ENTER_PUB_OFF_TRANS_REQ,
			PonConstants.PURPOSE_HA22_CANCEL_FIRST_REJECT_PUB_OFF_TRANS_REQ };

	/**
	 * Service_name: XB_HA22_CANCEL_PUB_OFFER_TRANS_REQUESTS HA22 ihraç dağıtım
	 * talep giriş kayıtlarını iptal eden periyodik işlem. Her bir kayıt için
	 * yeni transactionda SMS_INTEGRATION_PROCESS_INCOMING_UPDATE_SMS_REQUEST
	 * servisini çağırır
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.XB_HA22_CANCEL_PUB_OFFER_TRANS_REQUESTS)
	public SP cancelPubOfferTransRequests(SP spIn) throws Exception {
		Session session = null;
		SP spOut = new SP();
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();

			List lPubOffTransReq = null;
			PublicOfferTransfer pubOffTransferToCancel;
			SP spPubOffTransfer = new SP();

			spPubOffTransfer.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
			spPubOffTransfer.put("MSG_FUNCTION_OID", spIn.getAsString("MSG_FUNCTION_OID"));

			for (int i = 0; i < unapprvPubOffTransReqOpStats.length; i++) {

				String qPubOffTransReqStr = "select pt from PublicOfferTransfer pt " +
						"where pt.stateCode = :stateCode ";

				if (null != unapprvPubOffTransReqOpTrasferFlags[i])
					qPubOffTransReqStr += "and pt.transferFlag = :transferFlag ";

				Query qPubOffTransReq = session.createQuery(qPubOffTransReqStr);

				qPubOffTransReq.setParameter("stateCode", unapprvPubOffTransReqOpStats[i]);

				if (null != unapprvPubOffTransReqOpTrasferFlags[i])
					qPubOffTransReq.setParameter("transferFlag", unapprvPubOffTransReqOpTrasferFlags[i]);

				lPubOffTransReq = qPubOffTransReq.list();

				if (lPubOffTransReq.isEmpty())
					MkkLogger.log(MkkLevel.INFO, "Islenecek " + unapprvPubOffTransReqOpStats[i] + " durumunda PUBOFF_TRANS kaydi yok.");
				else {
					spPubOffTransfer.setServiceName(MksServiceEnum.HA22_CANCEL_PUB_OFFER_TRANS_REQUEST);
					spPubOffTransfer.put("MSG_PURPOSE", cancelPubOffTransReqPurposes[i]);

					for (int j = 0; j < lPubOffTransReq.size(); j++) {
						orderSum++;
						pubOffTransferToCancel = (PublicOfferTransfer) lPubOffTransReq.get(j);
						spPubOffTransfer.put("PUBOFF_TRANS_OID", pubOffTransferToCancel.getObjid());
						ServiceExecuter.executeInNewTx(spPubOffTransfer);
					}
				}
			}

			if (!(null == lPubOffTransReq || lPubOffTransReq.isEmpty()))
				PonUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "", true);

			spOut.put("RUN_DESC", "Görev başarılı olarak gerçekleştirildi.");

		}
		catch (Exception e) {
			PonUtil.call_NOTIFICATION(spIn, "1", new KSPException(e).getCode(), new KSPException(e).getMessage(), true);
			spOut.put("RUN_DESC", "Hata oluştu : " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return spOut;
	}// end of method

	/**
	 * Service_name: HA22_CANCEL_PUB_OFFER_TRANS_REQUEST BS64 Gelen SMS aktarım
	 * işlemini gerçekleştiren servis. Gönderilen INCOMING objidli kayıt
	 * çekildikten sonra SMS_REQUEST tablosuna GR durumunda olacak şekilde
	 * aktarılır.
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.HA22_CANCEL_PUB_OFFER_TRANS_REQUEST)
	public SP cancelPubOfferTransRequest(SP spin) throws Exception {
		Session session = null;
		SP spNotif = new SP();
		String pubOffTransferOid = "";

		try {
			session = HibernateUtil.getSession();

			pubOffTransferOid = spin.getAsString("PUBOFF_TRANS_OID");
			String msgPurpose = spin.getAsString("MSG_PURPOSE");
			String msgIdOid = spin.getAsString("MESSAGE_OID");

			spNotif.put("MESSAGE_OID", msgIdOid);
			spNotif.put("MSG_FUNCTION_OID", spin.getAsString("MSG_FUNCTION_OID"));

			Query qPubOffTransReq = session.createQuery("select pt from PublicOfferTransfer pt " +
					"where pt.objid= :pubOffTransferOid ");

			qPubOffTransReq.setParameter("pubOffTransferOid", pubOffTransferOid);

			List lPubOffTransReq = qPubOffTransReq.list();
			PublicOfferTransfer pubOffTransferToCancel;

			if (lPubOffTransReq.size() == 1) {
				pubOffTransferToCancel = (PublicOfferTransfer) lPubOffTransReq.get(0);

				if (PonConstants.PURPOSE_HA22_CANCEL_NEW_PUB_OFF_TRANS_REQ.equals(msgPurpose))
					pubOffTransferToCancel.setStateCode(PonConstants.OP_STAT_CANCEL_ENTER);
				else
					pubOffTransferToCancel.setStateCode(PonConstants.OP_STAT_CANCEL_APPROVE);

				session.update(pubOffTransferToCancel);

				PublicOfferTransferLog ponOrderLog = new PublicOfferTransferLog();
				ponOrderLog.setAddDefCodeOid(pubOffTransferToCancel.getAddDefCodeOid());
				ponOrderLog.setIsinMicOid(pubOffTransferToCancel.getIsinMicOid());
				ponOrderLog.setIssuerMbrCodeOid(pubOffTransferToCancel.getIssuerMbrCodeOid());
				ponOrderLog.setIssuerAccountOid(pubOffTransferToCancel.getIssuerAccountOid());
				ponOrderLog.setMsgIdOid(msgIdOid);
				ponOrderLog.setMsgSeqNo(new BigDecimal(1));
				ponOrderLog.setPublicOfferAmount(pubOffTransferToCancel.getPublicOfferAmount());
				ponOrderLog.setPublicOfferReferenceNumber(pubOffTransferToCancel.getPublicOfferReferenceNumber());
				ponOrderLog.setStateCode(pubOffTransferToCancel.getStateCode());
				ponOrderLog.setInvestorAccountOid(pubOffTransferToCancel.getInvestorAccountOid());
				ponOrderLog.setMemberCodeOid(pubOffTransferToCancel.getMemberCodeOid());
				ponOrderLog.setProcessDate(pubOffTransferToCancel.getProcessDate());
				ponOrderLog.setRecordStatus(pubOffTransferToCancel.getRecordStatus());
				ponOrderLog.setTransferFlag(pubOffTransferToCancel.getTransferFlag());
				ponOrderLog.setPonTransferOid(pubOffTransferToCancel.getObjid());

				session.save(ponOrderLog);
				session.flush();

				SP spSenderMember = PonUtil.getMemberSP(null, pubOffTransferToCancel.getIssuerMbrCodeOid());
				if (!(null == spSenderMember || spSenderMember.isEmpty())) {
					spNotif.put("SENDER_MBR_ID", spSenderMember.getAsString("MBR_ID"));
					spNotif.put("SENDER_MBR_TITLE", spSenderMember.getAsString("MBR_TITLE"));
				}

				SP spSenderAcc = PonUtil.getAccountSP(pubOffTransferToCancel.getIssuerAccountOid());
				if (!(null == spSenderAcc || spSenderAcc.isEmpty())) {
					spNotif.put("SENDER_ACC_NO", spSenderAcc.getAsString("ACC_NO"));
				}

				SP spReceiverMember = PonUtil.getMemberSP(null, pubOffTransferToCancel.getMemberCodeOid());
				if (!(null == spReceiverMember || spReceiverMember.isEmpty())) {
					spNotif.put("RECEIVER_MBR_ID", spReceiverMember.getAsString("MBR_ID"));
					spNotif.put("RECEIVER_MBR_TITLE", spReceiverMember.getAsString("MBR_TITLE"));
				}

				SP spReceiverAcc = PonUtil.getAccountSP(pubOffTransferToCancel.getInvestorAccountOid());
				if (!(null == spReceiverAcc || spReceiverAcc.isEmpty())) {
					spNotif.put("RECEIVER_ACC_NO", spReceiverAcc.getAsString("ACC_NO"));
				}

				SP spIsinMic = PonUtil.getIsinMicSP(pubOffTransferToCancel.getIsinMicOid());
				if (!(null == spIsinMic || spIsinMic.isEmpty())) {
					spNotif.put("ISIN", spIsinMic.getAsString("ISIN"));
					spNotif.put("ISIN_DESC", spIsinMic.getAsString("ISIN_DESC"));
				}

				SP spAddDef = PonUtil.getAddDefSP(null, pubOffTransferToCancel.getAddDefCodeOid());
				if (!(null == spAddDef || spAddDef.isEmpty())) {
					spNotif.put("ADD_DEF_CODE", spAddDef.getAsString("ADD_DEF_CODE"));
				}

				spNotif.put("AMOUNT", pubOffTransferToCancel.getPublicOfferAmount());

				PonUtil.call_NOTIFICATION(spNotif, "1", ErrorConstants._0000_errorCode, "", true);
				MkkLogger.log(MkkLevel.INFO, "PUBOFF_TRANS objid:" + pubOffTransferOid + " kayit basariyla islendi");
			}
			else
				MkkLogger.log(MkkLevel.INFO, "PUBOFF_TRANS objid: " + pubOffTransferOid + " kayit bulunamadi");

		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.INFO, "PUBOFF_TRANS objid:" + pubOffTransferOid + " kayit hata aldi");
			PonUtil.call_NOTIFICATION(spNotif, "1", e.getCode(), "", true);
		}
		finally {

		}
		return new SP();
	}// end of method

}