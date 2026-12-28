package tr.com.mkk.ksp.account;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.ControlMbrAccClose;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * TH118
 * 
 * @author osari
 */
@Component(name = MksComponent.Account)
public class TH118 implements KSPConstants, ErrorConstants {

	/**
	 * ACCOUNT_CONTROL_MBR_ACC_CLOSE
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CONTROL_MBR_ACC_CLOSE)
	public SP controlMbrAccCloseControl(SP spin) throws KSPException {

		SP spout = new SP();
		Session session = null;

		String msgOID = spin.getAsString("MESSAGE_OID");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String purpose = spin.getAsString("PURPOSE");
		String senderType = spin.getAsString("SENDER_TYPE");

		BigDecimal seqNo = new BigDecimal(spin.getAsString("ORDER_INDEX"));
		String sdrMbrId = spin.getAsString("SENDER_MEMBER_ID");
		String sdrMbrAccNo = spin.getAsString("SENDER_MBR_ACC_NO");
		String rcvMbrId = spin.getAsString("RECEIVER_MEMBER_ID");
		String rcvMbrAccNo = spin.getAsString("RECEIVER_MBR_ACC_NO");
		
		Iterator iterSdrAccIden = null;
		Iterator iterRcvAccIden = null;
		
		try {

			session = HibernateUtil.getSession();

			// Gonderen Üye geçerlilik kontrolü yapılır. (Bk. OR44 Üye
			// Geçerlilik kontrolü)
			SP senderMemberSP = new SP();
			senderMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			senderMemberSP.put("MEMBER_ID", sdrMbrId);
			senderMemberSP.put("USER_TYPE", senderType);
			senderMemberSP.put("MSG_TYPE", KSPConstants.HESAP);
			senderMemberSP.put("MSG_FUNCTION", purpose);
			senderMemberSP.put("SEND_OR_RECEIVE", SENDER);
			ServiceExecuter.execute(senderMemberSP);

			// Alan Üye geçerlilik kontrolü yapılır. (Bk. OR44 Üye Geçerlilik
			// kontrolü)
			SP receiverMemberSP = new SP();
			receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			receiverMemberSP.put("MEMBER_ID", rcvMbrId);
			receiverMemberSP.put("USER_TYPE", senderType);
			receiverMemberSP.put("MSG_TYPE", KSPConstants.HESAP);
			receiverMemberSP.put("MSG_FUNCTION", purpose);
			receiverMemberSP.put("SEND_OR_RECEIVE", RECEIVER);
			ServiceExecuter.execute(receiverMemberSP);

			// Gönderen hesap no geçerlilik kontrolü yapılır. (Bk. OR46 Hesap
			// Geçerlilik kontrolü)
			SP senderAccountSP = new SP();
			senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			senderAccountSP.put("MEMBER_ID", sdrMbrId);
			senderAccountSP.put("ACC_NO", sdrMbrAccNo);
			senderAccountSP.put("USER_TYPE", senderType);
			senderAccountSP.put("MSG_TYPE", KSPConstants.HESAP);
			senderAccountSP.put("MSG_FUNCTION", purpose);
			senderAccountSP.put("SEND_OR_RECEIVE", SENDER);
			String sdrAccOid = ServiceExecuter.execute(senderAccountSP).getAsString("ACC_OID");
			Account sdrAccount = AccountUtil.getAccountByOid(sdrAccOid);

			// Alan hesap no geçerlilik kontrolü yapılır. (Bk. OR46 Hesap
			// Geçerlilik kontrolü)
			SP receiverAccountSP = new SP();
			receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			receiverAccountSP.put("MEMBER_ID", rcvMbrId);
			receiverAccountSP.put("ACC_NO", rcvMbrAccNo);
			receiverAccountSP.put("USER_TYPE", senderType);
			receiverAccountSP.put("MSG_TYPE", KSPConstants.HESAP);
			receiverAccountSP.put("MSG_FUNCTION", purpose);
			receiverAccountSP.put("SEND_OR_RECEIVE", RECEIVER);
			String rcvAccOid = ServiceExecuter.execute(receiverAccountSP).getAsString("ACC_OID");
			Account rcvAccount = AccountUtil.getAccountByOid(rcvAccOid);

			SP invSP = new SP();
			invSP.put("SDR_MBR_ID", sdrMbrId);
			invSP.put("SDR_MBR_ACC_NO", sdrMbrAccNo);
			invSP.put("RCV_MBR_ID", rcvMbrId);
			invSP.put("RCV_MBR_ACC_NO", rcvMbrAccNo);
			invSP.setServiceName(MksServiceEnum.CONTROL_ACCOUNT_REGISTRY_NO);
			invSP = ServiceExecuter.execute(invSP);

			if (invSP.getAsString("IS_REG_NO_MATCHED").equals("false")) {
				throw new KSPException(ErrorConstants.TH202_errorCode, "Gönderen hesaba ait sicil ile alan hesaba ait sicil eşleşmelidir.");
			}

			
			iterSdrAccIden = AccountUtil.getAccountIdentitesByAccountOid(sdrAccount.getObjid());
			iterRcvAccIden = AccountUtil.getAccountIdentitesByAccountOid(rcvAccount.getObjid());

			if (!iterSdrAccIden.hasNext() && !iterRcvAccIden.hasNext())
				saveCntMbrAccClose(msgOID, seqNo, sdrAccount, sdrMbrId, sdrMbrAccNo, "", rcvAccount, rcvMbrId, rcvMbrAccNo, "");
			else if (!iterSdrAccIden.hasNext() && iterRcvAccIden.hasNext()) {
				while (iterRcvAccIden.hasNext()) {
					AccountIdentity rcvAccIdentity = (AccountIdentity) iterRcvAccIden.next();
					String rcvRegistryNo = String.valueOf(rcvAccIdentity.getInvestor().getRegistryNo());
					saveCntMbrAccClose(msgOID, seqNo, sdrAccount, sdrMbrId, sdrMbrAccNo, "", rcvAccount, rcvMbrId, rcvMbrAccNo, rcvRegistryNo);
				}
			}
			else if (iterSdrAccIden.hasNext() && !iterRcvAccIden.hasNext()) {
				while (iterSdrAccIden.hasNext()) {
					AccountIdentity sdrAccIdentity = (AccountIdentity) iterSdrAccIden.next();
					String sdrRegistryNo = String.valueOf(sdrAccIdentity.getInvestor().getRegistryNo());
					saveCntMbrAccClose(msgOID, seqNo, sdrAccount, sdrMbrId, sdrMbrAccNo, sdrRegistryNo, rcvAccount, rcvMbrId, rcvMbrAccNo, "");
				}
			}
			else if (iterSdrAccIden.hasNext() && iterRcvAccIden.hasNext()) {
				while (iterSdrAccIden.hasNext()) {
					AccountIdentity sdrAccIdentity = (AccountIdentity) iterSdrAccIden.next();
					String sdrRegistryNo = String.valueOf(sdrAccIdentity.getInvestor().getRegistryNo());
					while (iterRcvAccIden.hasNext()) {
						AccountIdentity rcvAccIdentity = (AccountIdentity) iterRcvAccIden.next();
						String rcvRegistryNo = String.valueOf(rcvAccIdentity.getInvestor().getRegistryNo());
						saveCntMbrAccClose(msgOID, seqNo, sdrAccount, sdrMbrId, sdrMbrAccNo, sdrRegistryNo, rcvAccount, rcvMbrId, rcvMbrAccNo,
								rcvRegistryNo);
					}
					iterRcvAccIden = AccountUtil.getAccountIdentitesByAccountOid(rcvAccount.getObjid());
				}
			}

			session.flush();

			String csvRow = spin.getAsString("CSV_ROW");
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo.toString(), csvRow, null);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, Tools.stackTraceToString(e));
			String csvRow = spin.getAsString("CSV_ROW");
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo.toString(), csvRow, new KSPException(e));
			AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo.toString(), msgOID, purpose, sendRef, sendMember, spin, true);
		}
		finally {
			HibernateUtil.closeIterator(iterSdrAccIden);
			HibernateUtil.closeIterator(iterRcvAccIden);
		}
		return spout;
	}

	private static void saveCntMbrAccClose(String msgOID, BigDecimal seqNo, Account sdrAccount, String sdrMbrId, String sdrMbrAccNo,
			String sdrRegistryNo, Account rcvAccount, String rcvMbrId, String rcvMbrAccNo, String rcvRegistryNo) throws KSPException {
		try {

			Session session = HibernateUtil.getSession();
			ControlMbrAccClose cntMbrAccClose = new ControlMbrAccClose();
			cntMbrAccClose.setMsgIdOid(msgOID);
			cntMbrAccClose.setMsgSeqNo(seqNo);
			cntMbrAccClose.setSdrMbrId(sdrMbrId);
			cntMbrAccClose.setSdrMbrAccNo(sdrMbrAccNo);
			cntMbrAccClose.setSdrJointAcc(sdrAccount.getJointAcc());
			cntMbrAccClose.setSdrMbrAccBannedStat(sdrAccount.getAccBannedStat());
			cntMbrAccClose.setSdrMbrAccOpStat(sdrAccount.getAccOpStat());
			cntMbrAccClose.setSdrRegistryNo(sdrRegistryNo);

			cntMbrAccClose.setRcvMbrId(rcvMbrId);
			cntMbrAccClose.setRcvMbrAccNo(rcvMbrAccNo);
			cntMbrAccClose.setRcvJointAcc(rcvAccount.getJointAcc());
			cntMbrAccClose.setRcvMbrAccBannedStat(rcvAccount.getAccBannedStat());
			cntMbrAccClose.setRcvMbrAccOpStat(rcvAccount.getAccOpStat());
			cntMbrAccClose.setRcvRegistryNo(rcvRegistryNo);

			session.save(cntMbrAccClose);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * ACCOUNT_CONTROL_MBR_ACC_CLOSE_CSV
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CONTROL_MBR_ACC_CLOSE_CSV)
	public SP controlMbrAccCloseControlCSV(SP spin) throws KSPException {

		String msgOID = spin.getAsString("MESSAGE_OID");
		String messageId = spin.getAsString("MESSAGE_ID");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String purpose = spin.getAsString("PURPOSE");
		String csvString = spin.getAsString("CSV");
		String sender = spin.getAsString("SENDER");
		String type = spin.getAsString("TYPE");
		String receiver = spin.getAsString("RECEIVER");
		String senderType = spin.getAsString("SENDER_TYPE");
		CsvReader csv = CsvReader.parse(csvString);

		SP spService = new SP();
		spService.put("MESSAGE_OID", msgOID);
		spService.put("MESSAGE_ID", messageId);
		spService.put("SENDER", sender);
		spService.put("RECEIVER", receiver);
		spService.put("PURPOSE", purpose);
		spService.put("TYPE", type);
		spService.put("SENDER_TYPE", senderType);
		spService.put("SENDER_REFERENCE", sendRef);
		spService.put("SENDER_MEMBER", sendMember);

		try {
			while (csv.readRecord()) {
				// 1,GLB,1001,AKM,1002
				// 2,TIB,1002,GRM,1003
				// 3,CAM,9394,ATA,5

				spService.put("ORDER_INDEX", csv.get(0));
				spService.put("SENDER_MEMBER_ID", csv.get(1));
				spService.put("SENDER_MBR_ACC_NO", csv.get(2));
				spService.put("RECEIVER_MEMBER_ID", csv.get(3));
				spService.put("RECEIVER_MBR_ACC_NO", csv.get(4));
				String csvRow = csv.getRawRecord();
				spService.put("CSV_ROW", csvRow);
				spService.setServiceName(MksServiceEnum.ACCOUNT_CONTROL_MBR_ACC_CLOSE);
				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
			}
		}
		catch (IOException e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}

		return new SP();
	}
}// end class