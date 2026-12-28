package tr.com.mkk.ksp.distress;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.distress.orm.DistressBalance;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.securities.orm.Isin;

/***
 * https://confluence.mkk.com.tr/display/MKS/HC68+Vadesi+Dolan+Hacizli+Bakiye+ Bildirimi HC68 Vadesi Dolan Hacizli Bakiye Bildirimi
 * 
 * @author vdogan
 */

@Component(name = MksComponent.Distress)
public class HC68 {

	/**
	 * <b>Servis adi: </b>HC68_BATCH_PROCESS <br>
	 * <b>Amac: </b>HC68 Vadesi Dolan Hacizli Bakiye Bildirimi <br>
	 * <b>Spec: </b>HC68 https://confluence.mkk.com.tr/display/MKS/HC68+Vadesi+Dolan+Hacizli+ Bakiye+Bildirimi <br>
	 * <b>Input: <br>
	 * <b>Output:
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.HC68_BATCH_PROCESS)
	public SP process(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		SP notifSP = new SP();
		boolean notifFlag = false;
		int orderSum = 0;
		try {
			notifSP.put("TYPE", KSPConstants.HACIZ_ISLEMLERI);
			notifSP.put("PURPOSE", DistressConstants.HC68_PURPOSE_VADESI_DOLAN_BAKIYE);
			notifSP.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
			notifSP.put("NOTIF_DATE", new MKKDateTime(true).toDateString());
			session = HibernateUtil.getSession();
			String sorguStr = "select oyk from OdemeYapilacakKiymet oyk where oyk.vadeTarihi=trunc(:today)";
			Query<?> query = session.createQuery(sorguStr);
			query.setParameter("today", new MKKDateTime().getDateTime());
			Iterator iti = query.iterate();
			while (iti.hasNext()) {
				orderSum++;
				OdemeYapilacakKiymet oyk = (OdemeYapilacakKiymet) iti.next();
				Query<?> queryOdemeBilgileri = session.createQuery(
						"select ob from OdemeBilgileri ob where ob.odemeYapilacakKiymet.objid = :odemeYapilacakKiymetOid and ob.distListOid is not null");
				queryOdemeBilgileri.setParameter("odemeYapilacakKiymetOid", oyk.getObjid());
				if (queryOdemeBilgileri.list().size() > 0) {
					notifFlag = true;
					break;
				}
				HibernateUtil.evict(oyk);
			}

			if (!notifFlag) {
				sorguStr = "select isin from Isin isin where isin.vadesi = trunc(:today) and isin.detClassCode like 'F%'";
				query = session.createQuery(sorguStr);
				query.setParameter("today", new MKKDateTime().getDateTime());
				Iterator itISın = query.iterate();
				outer: while (itISın.hasNext()) {
					orderSum++;
					Isin isin = (Isin) itISın.next();
					sorguStr = "select db from DistressBalance db,IsinsMic im where db.isinsMicOid = im.objid and db.amount > 0 and im.isin.objid = :iobjid ";
					Query qDb = session.createQuery(sorguStr);
					qDb.setParameter("iobjid", isin.getObjid());
					List dbList = qDb.list();
					for (int j = 0; j < dbList.size(); j++) {
						DistressBalance db = (DistressBalance) dbList.get(j);
						DistressList dList = session.get(DistressList.class, db.getDistListOid());
						if (null != dList.getReferenceNo()) {
							sorguStr = "select distInfoRel from DistressInfoRelation distInfoRel,Member mbr where distInfoRel.distInfo.usercodeMbrIdOid = mbr.objid and mbr.mbrId = :mkk and distInfoRel.referenceNo = :reference";
							Query qDistInfo = session.createQuery(sorguStr);
							qDistInfo.setParameter("reference", dList.getReferenceNo());
							qDistInfo.setParameter("mkk", KSPConstants.MKK_CODE);
							if (qDistInfo.list().size() > 0) {
								notifFlag = true;
								HibernateUtil.evict(isin);
								break outer;
							}
						}
					}
					HibernateUtil.evict(isin);
				}
			}

			if (notifFlag)
				DistressUtil.call_NOTIFICATION(notifSP, "1", ErrorConstants._0000_errorCode, "", true);

			DistressUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "", true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spout;
	}
}