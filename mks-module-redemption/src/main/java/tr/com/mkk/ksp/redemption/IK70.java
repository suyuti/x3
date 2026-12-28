package tr.com.mkk.ksp.redemption;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.securities.orm.VarantDesc;

/**
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.Redemption)
public class IK70 {
	/**
	 * Service Type : MKS service BATCH Service Name: VARANT_ODEME_YAPILMAYACAK_BAKIYE_SILME
	 * 
	 * @throws KSPException
	 * @throws CSException Spect : http://confluence.mkk.com.tr/pages/viewpage.action?pageId= 12455025
	 */
	@MksService(serviceName = MksServiceEnum.VARANT_ODEME_YAPILMAYACAK_BAKIYE_SILME)
	public SP process(SP spin) throws KSPException {

		SP spout = new SP();
		Session session = null;
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();
			String isinMicOid = null;

			String sqlStr = "select varantDesc from VarantDesc varantDesc where itfaVadeTarihi = to_date(:itfaVadeTarihi, 'YYYYMMDD') "
					+ " and nvl(yatArcKiymDegOrani,0)=0  "
					+ " and opStat = :opStat "
					+ " and (itfaYontemCesidi = :itfaYontemCesidi1 or itfaYontemCesidi = :itfaYontemCesidi2) ";

			Query<VarantDesc> query = session.createQuery(sqlStr);
			query.setParameter("itfaVadeTarihi", new MKKDateTime(true).toDateString());
			query.setParameter("opStat", KSPConstants.OP_STAT_ONAY);
			query.setParameter("itfaYontemCesidi1", RedemptionConstants.ITFA_YONTEM_NAKIT_KIYMET_ODEME);
			query.setParameter("itfaYontemCesidi2", RedemptionConstants.ITFA_YONTEM_NAKIT_ODEME);
			List<VarantDesc> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				VarantDesc varantDesc = (VarantDesc) list.get(i);
				isinMicOid = varantDesc.getIsin().getIsinsMics().getObjid();
				
				Query<OdemeYapilacakKiymet> queryOyk = session.createQuery("select oyk from OdemeYapilacakKiymet oyk  " +
						"where oyk.vadeTarihi = to_date(:vadeTarihi, 'YYYYMMDD') " +
						" and oyk.islemTuru = :islemTuru " +
						" and isinMicOid = :isinMicOid ");
				queryOyk.setParameter("vadeTarihi", new MKKDateTime(true).toDateString());
				queryOyk.setParameter("islemTuru", RedemptionConstants.ISLEM_TURU_ITFA);
				queryOyk.setParameter("isinMicOid", isinMicOid);

				List<OdemeYapilacakKiymet> listOyk = queryOyk.list();
				for (int j = 0; j < listOyk.size(); j++) {
					orderSum++;
					OdemeYapilacakKiymet odemeYapilacakKiymet = (OdemeYapilacakKiymet) listOyk.get(j);
					// Call IK18
					SP serviceSP = new SP();
					serviceSP.setServiceName(MksServiceEnum.DIBS_ITFA_IK18);
					serviceSP.putAll(spin);
					serviceSP.put("ODEME_YAPILACAK_KIYMET_OID", odemeYapilacakKiymet.getObjid());
					ServiceExecuter.execute(serviceSP);

					odemeYapilacakKiymet.setOpStat(RedemptionConstants.ODEME_YAPILACAK_KIYMET_ONAY);
					session.update(odemeYapilacakKiymet);

					RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", true);
				}
			}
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
			

	
	