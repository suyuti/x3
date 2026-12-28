/*
 * Created on 30.Oca.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.orm.DirectTransException;
import tr.com.mkk.ksp.transfer.orm.SecAcceptancePolicy;
/**
 * @author msurav
 * 
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Transfer)
public class KT76 {

	@MksService(serviceName = MksServiceEnum.TRANSFER_PROCESS_DIRECT_TRANS_POLICY_CHANGES)
	public SP process_directTransferPolicyChanges(SP spin) throws KSPException {
		Session session = null;
		try {
			String rcvMbrOid = "";
			String sdrMbrOid = "";
			MKKDateTime yesterday = MKKDateTimeUtil.addDays(-1);
			SecAcceptancePolicy secLast = null;
			SecAcceptancePolicy secPrev = null;
			DirectTransException dirExcp = null;
			session = HibernateUtil.getSession();
			// kıymet transfer politikası önceki gün değişmiş olan kayıtlar
			// bulunur.
			Query<?> query = session.createQuery("select secPol from SecAcceptancePolicy as secPol " +
					"where trunc(secPol.policyChangeDate) = to_date(:yesterday, 'YYYYMMDD')");
			query.setParameter("yesterday", yesterday.toString());
			List list = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			// bulunan kayıtların doğrudan transfer politikalarının değişip
			// değişmediğini anlamak amacıyla
			// önceki günden önceki en güncel kayıt bulunur ve bu iki kaydın
			// dogrudan transfer politikaları karşılaştırılır.
			for (int i = 0; i < list.size(); i++) {
				secLast = (SecAcceptancePolicy) list.get(i);
				sdrMbrOid = secLast.getMemberByMbrIdOid().toString();
				rcvMbrOid = secLast.getMemberByForMbrIdOid().toString();
				Query<?> queryOld = session.createQuery("select secPol from SecAcceptancePolicy secPol " +
						"where (secPol.policyChangeDate, secPol.memberByForMbrIdOid, secPol.memberByMbrIdOid) in " +
						"(select max(sap.policyChangeDate),sap.memberByForMbrIdOid,sap.memberByMbrIdOid from SecAcceptancePolicy sap " +
						"where sap.memberByForMbrIdOid =:receiverMember and sap.memberByMbrIdOid =:senderMember " +
						"and trunc(sap.policyChangeDate) < to_date(:yesterday, 'YYYYMMDD') group by sap.memberByMbrIdOid, sap.memberByForMbrIdOid)");
				queryOld.setParameter("receiverMember", rcvMbrOid);
				queryOld.setParameter("senderMember", sdrMbrOid);
				queryOld.setParameter("yesterday", yesterday.toString());
				List listOld = queryOld.list();
				if (listOld.size() > 0) {
					secPrev = (SecAcceptancePolicy) listOld.get(0);
				}
				if (secPrev != null) {
					// dogrudan transfer politikası değişmiş demektir
					if (!secLast.getDirectSecTrans().toString().equals(secPrev.getDirectSecTrans().toString())) {
						Query<?> queryDTE = session.createQuery("select dirExcp from DirectTransException as dirExcp " +
								"where dirExcp.memberByForMbrIdOid =:rcvMbrOid and dirExcp.memberByMbrIdOid =:sdrMbrOid ");
						queryDTE.setParameter("rcvMbrOid", rcvMbrOid);
						queryDTE.setParameter("sdrMbrOid", sdrMbrOid);
						List listDTE = queryDTE.list();
						if (listDTE.size() > 0) {
							for (int k = 0; k < listDTE.size(); k++) {
								dirExcp = (DirectTransException) listDTE.get(k);
								dirExcp.setRecordStatus(KSPConstants.STATUS_DELETED);
								session.update(dirExcp);
							}
							session.flush();
						}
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
}