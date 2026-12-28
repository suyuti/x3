package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSDepoDevirListesi;

/**
 * @author osari
 *
 */
@Component(name = MksComponent.Dibs)
public class DB12 implements KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.DIBS_DEPODEVIR_PROCESS_DB12)
	public SP processOrder_GELEN_DEPODEVIR(SP spin) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		String relatedMsgId = "";
		String orderIndex = "";
		String processType = "";
		try {

			session = HibernateUtil.getSession();

			relatedMsgId = spin.getAsString("RELATED_MESSAGE_ID");
			orderIndex = spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_NO);
			processType = spin.getAsString("PROCESS_TYPE");

			// İlgili mesajın referans numarası sistemde tanımlı olmalıdır.
			SP msgSP = new SP();
			msgSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			msgSP.put(DIBSConstants.DB_MESSAGE_MESSAGE_ID, relatedMsgId);
			msgSP = ServiceExecuter.execute(msgSP);
			if (msgSP.isEmpty())
				throw new KSPException(M002_errorCode, "");

			DIBSDepoDevirListesi relatedDepoDevir = DIBSUtil.getDepoDevirInformation(msgSP.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID), orderIndex);

			// Emir sıra numaraları ilgili mesajda tanımlı olmalıdır.
			if (relatedDepoDevir == null)
				throw new KSPException(M006_errorCode, "");

			// DİBS DEPO DEVİR listesinde ilgili mesajın referansı için Emir
			// sıra numarasının
			// Durum Kodu “GR - Giriş” olmalıdır.
			if (!relatedDepoDevir.getState().equals(DIBSConstants.DB_STATE_GIRIS))
				throw new KSPException(DB003_errorCode, "");

			// Alan üye için üye geçerlilik kontrolü yapılır. (bk. OR44 Üye
			// Geçerlilik Kontrolü)
			SP receiverMemberSP = new SP();
			SP receiverMemberSPout;
			receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			receiverMemberSP.put("MBR_OID", relatedDepoDevir.getRcvMbrIdOid());
			receiverMemberSP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
			receiverMemberSP.put("MSG_TYPE", KSPConstants.DIBS);
			if (processType.equals("CANCEL"))
				receiverMemberSP.put("MSG_FUNCTION", DIBSConstants.DB_SEND_TRANS_INCOMING_BACK);
			else
				receiverMemberSP.put("MSG_FUNCTION", DIBSConstants.DB_CONFIRM_TRANS_INCOMING);
			receiverMemberSP.put("SEND_OR_RECEIVE", RECEIVER);
			receiverMemberSPout = ServiceExecuter.execute(receiverMemberSP);
			receiverMemberSP.putAll(receiverMemberSPout);

			/**
			 * // İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Kıymet Transfer Giriş,
			 * Üye Kodu :Kıymet Gönderen Üye Kodu, İşlev:Giriş
			 **/
			SP privilage = new SP();

			privilage.put("SENDER", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER));
			privilage.put("TYPE", KSPConstants.DIBS);
			if (processType.equals("CANCEL"))
				privilage.put("PURPOSE", DIBSConstants.DB_SEND_TRANS_INCOMING_BACK);
			else
				privilage.put("PURPOSE", DIBSConstants.DB_CONFIRM_TRANS_INCOMING);
			privilage.put("SENDER_MEMBER", receiverMemberSP.getAsString("MBR_ID"));

			DIBSUtil.accessControlAskForPrivilageThrowError(privilage);

			// Gönderen hesap no geçerlilik kontrolü yapılır. (DBDEPO için)
			SP senderAccountSP = new SP();
			SP senderAccountSPout;
			senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			senderAccountSP.put("OID", DIBSUtil.call_GET_ACCOUNT(receiverMemberSP.getAsString("MBR_ID"), DIBS_ACC_DBDEPO));
			senderAccountSPout = ServiceExecuter.execute(senderAccountSP);
			senderAccountSP.putAll(senderAccountSPout);
			if (!senderAccountSPout.existsKey("ACC_CLASS")) {
				throw new KSPException(Y001_errorCode, "");
			}
			else {
				if (!senderAccountSP.getAsString("ACC_OP_STAT").equals(NORMAL))
					throw new KSPException(Y051_errorCode, "");
				if (!senderAccountSP.getAsString("ACC_BANN_STAT").equals(NORMAL_ISLEM_YAPABILIR))
					throw new KSPException(Y078_errorCode, "");
			}

			// Alıcı yatırımcı hesap numarası geçerlilik kontrolü yapılır.
			SP receiverAccountSP = new SP();
			SP receiverAccountSPout;
			receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			if (processType.equals("CANCEL"))
				receiverAccountSP.put("ACC_OID", relatedDepoDevir.getRcvAccIdOid());
			else {
				receiverAccountSP.put("MEMBER_ID", receiverMemberSP.getAsString("MBR_ID"));
				receiverAccountSP.put("ACC_NO", relatedDepoDevir.getRcvAccNo());
			}
			receiverAccountSP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
			receiverAccountSP.put("MSG_TYPE", KSPConstants.DIBS);
			if (processType.equals("CANCEL"))
				receiverAccountSP.put("MSG_FUNCTION", DIBSConstants.DB_SEND_TRANS_INCOMING_BACK);
			else
				receiverAccountSP.put("MSG_FUNCTION", DIBSConstants.DB_CONFIRM_TRANS_INCOMING);
			receiverAccountSP.put("SEND_OR_RECEIVE", RECEIVER);
			receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
			receiverAccountSP.putAll(receiverAccountSPout);

			// Isin bilgileri bulunur.
			SP securitySP = new SP();
			SP securitySPout = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			securitySP.put("ISIN_MIC_OID", relatedDepoDevir.getIsinMicOid());
			securitySPout = ServiceExecuter.execute(securitySP);
			securitySP.putAll(securitySPout);

			// Kıymet geçerlilik kontrolü yapılır. (bk. OR40 ISIN MIC Geçerlilik
			// kontrolü)
			securitySP = new SP();
			securitySPout = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN_MIC_OID", relatedDepoDevir.getIsinMicOid());
			securitySP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", KSPConstants.DIBS);
			if (processType.equals("CANCEL"))
				securitySP.put("MSG_FUNCTION", DIBSConstants.DB_SEND_TRANS_INCOMING_BACK);
			else
				securitySP.put("MSG_FUNCTION", DIBSConstants.DB_CONFIRM_TRANS_INCOMING);
			securitySPout = ServiceExecuter.execute(securitySP);
			securitySP.putAll(securitySPout);

			if (processType.equals("CANCEL")) {
				relatedDepoDevir.setState(DIBSConstants.DB_STATE_GIRIS_IADE);
				// relatedDepoDevir.setEntryUserCodeOid(DIBSUtil.call_GET_DEFINED_USER(spin.getAsString(DB_MESSAGE_SENDER_USER)));
				session.update(relatedDepoDevir);
				session.flush();

				// DİBS DEPO DEVİR listesinde ilgili mesaj referansı ve emir
				// sıra numarası bilgilerinden hareketle
				// yeni bir kayıt yaratılır: ters kayit
				DIBSDepoDevirListesi newDepoDevir = new DIBSDepoDevirListesi();
				newDepoDevir.setMsgIdOid(spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
				newDepoDevir.setRelMsgIdOid(relatedDepoDevir.getMsgIdOid());
				newDepoDevir.setMsgSeqNo(new BigDecimal(spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX)));
				newDepoDevir.setSdrMbrIdOid(relatedDepoDevir.getRcvMbrIdOid());
				newDepoDevir.setSdrBankBranchCodeOid(relatedDepoDevir.getRcvBankBranchCodeOid());
				newDepoDevir.setSdrBankCodeOid(relatedDepoDevir.getRcvBankCodeOid());
				newDepoDevir.setSdrAccIdOid(DIBSUtil.call_GET_ACCOUNT(receiverMemberSP.getAsString("MBR_ID"), DIBS_ACC_DBDEPO));
				newDepoDevir.setSdrSubAccIdOid(DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
				newDepoDevir.setRcvBankCodeOid(relatedDepoDevir.getSdrBankCodeOid());
				newDepoDevir.setRcvBankBranchCodeOid(relatedDepoDevir.getSdrBankBranchCodeOid());
				newDepoDevir.setEntryDepoCode(relatedDepoDevir.getExitDepoCode());
				newDepoDevir.setExitDepoCode(relatedDepoDevir.getEntryDepoCode());

				newDepoDevir.setDescription(DIBSConstants.DB12_DESCRIPTION);
				newDepoDevir.setState(DIBSConstants.DB_STATE_GIRIS);
				newDepoDevir.setEntryExitCode(DIBSConstants.DB_DEPO_EXIT);
				newDepoDevir.setAddDefCode(relatedDepoDevir.getAddDefCode());
				newDepoDevir.setAmount(relatedDepoDevir.getAmount());
				newDepoDevir.setEntryUserCodeOid(DIBSUtil.call_GET_DEFINED_USER(spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER)));
				newDepoDevir.setIsinMicOid(relatedDepoDevir.getIsinMicOid());
				newDepoDevir.setMsgDate(relatedDepoDevir.getMsgDate());
				newDepoDevir.setErrorCodeOid(ErrorConstants._0000_errorCode);
				session.save(newDepoDevir);
				session.flush();
			}

			else if (processType.equals("ACCEPT")) {
				SP instruction = new SP();

				instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instruction.put("MKK_INST_MSG_ID_OID", spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
				instruction.put("MKK_INST_MSG_SEQ_NO", spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX));
				instruction.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
				instruction.put("MKK_INST_SEQ_NO", "1");
				instruction.put("MKK_INST_CODE_OID",
				        (DIBSUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(DIBS_TRANSFER_GELEN_DEPO_DEVIR_TALIMATI_GIRIS))
								.getAsString("MKK_INST_CODE_OID"));
				instruction.put("MKK_INST_STATUS", ANLIK);
				instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
				instruction.put("MKK_INST_ADD_DEF_CODE_OID", relatedDepoDevir.getAddDefCode());
				instruction.put("MKK_INST_AMOUNT", relatedDepoDevir.getAmount());
				instruction.put("MKK_INST_REMAINDER", relatedDepoDevir.getAmount());
				instruction.put("MKK_INST_FROM_MEMBER_OID", relatedDepoDevir.getRcvMbrIdOid());
				instruction.put("MKK_INST_TO_MEMBER_OID", relatedDepoDevir.getRcvMbrIdOid());
				instruction.put("MKK_INST_FROM_ACC_OID", DIBSUtil.call_GET_ACCOUNT(receiverMemberSP.getAsString("MBR_ID"), DIBS_ACC_DBDEPO));
				instruction.put("MKK_INST_FROM_SUB_OID", DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
				instruction.put("MKK_INST_TO_ACC_OID",
				        DIBSUtil.call_GET_ACCOUNT(receiverMemberSP.getAsString("MBR_ID"), relatedDepoDevir.getRcvAccNo()));
				instruction.put("MKK_INST_TO_SUB_OID", DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
				instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_PIECED", HAYIR);
				instruction.put("MKK_INST_PRIORITY", DIBSConstants.MKK_INST_PRIORITY);
				instruction.put("MKK_INST_CSD_PRIORITY", DIBSConstants.MKK_INST_CSD_PRIORITY);
				ServiceExecuter.execute(instruction);

				relatedDepoDevir.setConfirmUserCodeOid(DIBSUtil.call_GET_DEFINED_USER(spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER)));
				relatedDepoDevir.setConfirmMsgIdOid(spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
				relatedDepoDevir.setState(DIBSConstants.DB_STATE_ONAY);
				session.update(relatedDepoDevir);

			}

			session.flush();

			DIBSUtil.call_NOTIFICATION(spin,
			        spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX),
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (KSPException e) {
			DIBSUtil.call_NOTIFICATION(spin,
			        spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX),
					e.getCode(),
					e.getMessage());
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}