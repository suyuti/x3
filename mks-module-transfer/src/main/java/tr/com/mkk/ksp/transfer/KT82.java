/*
 * Created on 30.Oca.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer;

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
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.InstructionAuth;

/**
 * @author msurav
 * 
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Transfer)
public class KT82 {

	public static void grantTransferPrivilageValidator(SP spin)
			throws KSPException {
	}

	@MksService(serviceName = MksServiceEnum.TRANSFER_GRANT_TRANSFER_PRIVILAGE, validatorMethod = "grantTransferPrivilageValidator")
	public SP process_grantTransferPrivilage(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String userCode = spin.getAsString("KULLANICIADI");
			String rcvMember = spin.getAsString("ALANUYE");

			SP rcvSp = new SP();
			rcvSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			rcvSp.put("MEMBER_ID", rcvMember);
			rcvSp = ServiceExecuter.execute(rcvSp);

			if (!rcvSp.existsKey("MBR_OID")) {
				throw new KSPException(ErrorConstants.U052_errorCode, "Alan üye kodu tanımlı olmalıdır");
			}

			if (TransferUtil.isUserAuthorizedForThisVirman(userCode,
					spin.getAsString("MBR_OID"), rcvSp
							.getAsString("MBR_OID"))) {
				throw new KSPException(ErrorConstants.MY18_errorCode,
						"kullanıcı kodu,gönderen alan üye bazında sistemde kayıt olmamalıdır.");
			}

			/**
			 * hata kontrol bitiş
			 * 
			 */
			InstructionAuth userAuth = new InstructionAuth();
			userAuth.setMbrUser(spin.getAsString("USER_OID"));
			userAuth.setSdrMemberIdOid(spin.getAsString("MBR_OID"));
			userAuth.setRcvMemberIdOid(rcvSp.getAsString("MBR_OID"));
			userAuth.setMsgTypeOid(spin.getAsString("MSG_TYPE_OID"));
			userAuth.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(userAuth);
			session.flush();

			TransferUtil.call_NOTIFICATION(spin, spin.getAsString("ORDER_INDEX"),
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	public static void revokeTransferPrivilageValidator(SP spin)
			throws KSPException {
	}

	@MksService(serviceName = MksServiceEnum.TRANSFER_REVOKE_TRANSFER_PRIVILAGE, validatorMethod = "revokeTransferPrivilageValidator")
	public SP process_revokeTransferPrivilage(SP spin) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String userCode = spin.getAsString("KULLANICIADI");
			String senderMember = spin.getAsString("GONDERENUYE");
			String rcvMember = spin.getAsString("ALANUYE");

			SP senderSp = new SP();
			senderSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			senderSp.put("MEMBER_ID", senderMember);
			senderSp = ServiceExecuter.execute(senderSp);
			if (!senderSp.existsKey("MBR_OID"))
				throw new KSPException(ErrorConstants.MY17_errorCode, "kullanıcı kodu,gönderen alan üye bazında sistemde kayıt olmalıdır.");

			SP rcvSp = new SP();
			rcvSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			rcvSp.put("MEMBER_ID", rcvMember);
			rcvSp = ServiceExecuter.execute(rcvSp);
			if (!rcvSp.existsKey("MBR_OID"))
				throw new KSPException(ErrorConstants.MY17_errorCode, "kullanıcı kodu,gönderen alan üye bazında sistemde kayıt olmalıdır.");

			if (!TransferUtil.isUserAuthorizedForThisVirman(userCode, senderSp.getAsString("MBR_OID"), rcvSp.getAsString("MBR_OID"))) {
				throw new KSPException(ErrorConstants.MY17_errorCode, "kullanıcı kodu,gönderen alan üye bazında sistemde kayıt olmalıdır.");
			}

			InstructionAuth userAuth = TransferUtil.getInstructionAuth(userCode, senderSp.getAsString("MBR_OID"), rcvSp.getAsString("MBR_OID"));
			userAuth.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(userAuth);
			session.flush();

			TransferUtil.call_NOTIFICATION(spin, spin.getAsString("ORDER_INDEX"),
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}
}