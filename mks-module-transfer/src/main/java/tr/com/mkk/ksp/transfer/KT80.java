package tr.com.mkk.ksp.transfer;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.ksp.transfer.orm.SecAcceptancePolicy;

/**
 * @author CParlak Üye tanımlama işleminde çağırılır. Yeni tanımlanan üyeden daha önceden tanımlanmış tüm üyelere ve daha önce tanımlanmış tüm üyelerden yeni tanımlanan üyeye otomatik olarak karma
 *         transfer yetkisini verir.
 * @param spin
 * @throws KSPException
 */
@Component(name = MksComponent.Transfer)
public class KT80 {

	@MksService(serviceName = MksServiceEnum.KT80_GIVE_MIXED_TRANS_AUTH)
	public void giveAutomaticMixedTransAuth(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String newMbrID = spin.getAsString("MBR_ID");
			SP newMbrSP = new SP();
			newMbrSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			newMbrSP.put("MEMBER_ID", newMbrID);
			newMbrSP = ServiceExecuter.execute(newMbrSP);
			String newMbrOid = "";
			if (newMbrSP.existsKey("MBR_OID")) {
				newMbrOid = newMbrSP.getAsString("MBR_OID");
			}
			else {
				throw new KSPException(ErrorConstants.U001_errorCode, "üye kodu sistemde tanımlı olmalıdır.");
			}
			SP allMbrSP = new SP();
			allMbrSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ALL_MEMBERS);
			allMbrSP = ServiceExecuter.execute(allMbrSP);
			// yeni tanımlanmış üyeden tüm üyelere
			for (int i = 0; i < allMbrSP.getSize("LIST"); i++) {
				SecAcceptancePolicy secPol = new SecAcceptancePolicy();
				secPol.setMemberByMbrIdOid(newMbrOid);
				secPol.setMemberByForMbrIdOid(allMbrSP.getAsString("LIST", i, "MBR_OID"));
				secPol.setMixTransAccpt(KSPConstants.mixTransNotApp);
				secPol.setCaTransAccpt(KSPConstants.TRANSFER_ACCEPTED);
				secPol.setDirectSecTrans(KSPConstants.TRANSFER_NOT_ACCEPTED);
				secPol.setDirectApproval(KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ACCOUNT_AND_NAME_REQUIRED);
				secPol.setKuoBorcKabul(KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ACCOUNT_AND_NAME_REQUIRED);
				secPol.setPolicyChangeDate(new MKKDateTime().getDateTime());
				secPol.setInvVisible(KSPConstants.INV_NOT_VISIBLE);
				session.save(secPol);

			}
			// tüm üyelerden yeni tanımlanmış olan üyeye
			for (int i = 0; i < allMbrSP.getSize("LIST"); i++) {
				SecAcceptancePolicy secPol = new SecAcceptancePolicy();
				secPol.setMemberByMbrIdOid(allMbrSP.getAsString("LIST", i, "MBR_OID"));
				secPol.setMemberByForMbrIdOid(newMbrOid);
				secPol.setMixTransAccpt(KSPConstants.mixTransNotApp);
				secPol.setCaTransAccpt(KSPConstants.TRANSFER_ACCEPTED);
				secPol.setDirectSecTrans(KSPConstants.TRANSFER_NOT_ACCEPTED);
				secPol.setDirectApproval(KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ACCOUNT_AND_NAME_REQUIRED);
				secPol.setKuoBorcKabul(KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ACCOUNT_AND_NAME_REQUIRED);
				secPol.setPolicyChangeDate(new MKKDateTime().getDateTime());
				secPol.setInvVisible(KSPConstants.INV_NOT_VISIBLE);
				session.save(secPol);

			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}
}