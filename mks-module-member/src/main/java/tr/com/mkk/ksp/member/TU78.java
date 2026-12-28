package tr.com.mkk.ksp.member;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * YTL Havuz Hesabi parametresini gunceller. MEMBERS tablosunda TRANSFER field i
 * guncellenir
 * 
 */
@Component(name = MksComponent.Member)
public class TU78 implements KSPConstants, ErrorConstants {

	/**
	 * DIBS Depo Devir Aktarim Parametresi bakimi. input : MBR_ID , TRANSFER
	 * ilgili uyenin DIBS_TRANSFER alanini girilen degere gore gunceller.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_DIBS_TRANSFER_FLAG)
	public SP processOrder_UPDATE_DIBS_TRANSFER_FLAG(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String msgOID = spin.getAsString("MESSAGE_OID");
			String sendRef = spin.getAsString("SENDER_REFERENCE");
			String sendMember = spin.getAsString("SENDER_MEMBER");
			String purpose = spin.getAsString("PURPOSE");
			String mbrId = spin.getAsString("MBR_ID");
			String transfer = spin.getAsString("DIBS_TRANSFER");
			update(mbrId, transfer);
			SP spNotif = new SP();
			spNotif.put("ERROR_CODE", _0000_errorCode);
			spNotif.put("TYPE", KSPConstants.DIBS);
			spNotif.put("PURPOSE", purpose);
			spNotif.put("MESSAGE_OID", msgOID);
			spNotif.put("SENDER_MEMBER", sendMember);
			spNotif.put("SENDER_REFERENCE", sendRef);
			spNotif.put("ORDER_INDEX", "1");
			spNotif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spNotif);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return spOut;
	}

	private static void update(String mbrId, String transfer) throws KSPException {
		Session session = null;
		try {
			Member member = null;
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mbr " +
					"from Member as mbr " +
					"where mbr.mbrId = :mbrId");
			query.setMaxResults(1);
			query.setParameter("mbrId", mbrId);
			List list = query.list();
			if (list.size() > 0)
				member = (Member) list.get(0);

			if (member != null)
				member.setDibsTransfer(Integer.parseInt(transfer));

			session.update(member);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}
}