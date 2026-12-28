package tr.com.mkk.ksp.account;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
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

@Component(name = MksComponent.Account)
public class TH146 implements ErrorConstants {

	/**
	 * <b>Servis adi: </b>ACCOUNT_TH146_PROCESS_BATCH <br>
	 * <b>Amac: </b>Sicil no alanı boş olan kayıtların, haftalık olarak, ihraççı
	 * bazında, bilgileri gönderen kurumlara bildirimini sağlar. <br>
	 * <b>Spec: </b>
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=20382895 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH146_PROCESS_BATCH)
	public SP process(SP spIn) throws KSPException {
		Session session = null;
		int orderSum=0;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select jd.mbrIdOid from JointDeclaration jd " +
					"where jd.registryNoOid is null group by jd.mbrIdOid");
			Iterator it = query.iterate();
			String mbrId = null;
			SP notifSP = new SP();
			while (it.hasNext()) {
				mbrId = AccountUtil.getMemberByOid(it.next().toString()).getMbrId();
				notifSP.put("MBR_ID", mbrId);
				notifSP.put("PURPOSE", AccountConstants.PURPOSE_XB_TH146_BATCH_PROCESS);
				notifSP.put("TYPE", KSPConstants.BATCH_MSG_TYPE);
				notifSP.put("ERROR_CODE", _0000_errorCode);
				notifSP.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
				notifSP.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
				notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.execute(notifSP);
				notifSP.clear();
				orderSum++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return null;
	}
}