package tr.com.mkk.ksp.accesscontrol;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author memek
 */
@Component(name = MksComponent.AccessControl)
public class YT92 {

	/**
	 * Spec : https://confluence.mkk.com.tr/pages/viewpage.action?pageId=147367737
	 * 
	 * @param  spIn  girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_YT92_NOTIFY_EXPIRED_CERTIFICATES)
	public SP notifyExpiredCertificates(SP spin) throws KSPException {
		try {
			int dayCount = Integer.parseInt(CacheUtil.getGeneralParamValue(AccessControlConstants.GP_YT92_DAY_COUNT, "7"));
			Date maxEndDate = MKKDateTimeUtil.addDays(dayCount).getTime();
			
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select m.mbrId, mu.mbrUsercode, to_char(mu.certEndDate, 'dd.MM.yyyy') ");
			queryBuilder.append("  from MbrUser mu, Member m        ");
			queryBuilder.append(" where mu.mbrIdOid = m.objid       ");
			queryBuilder.append("   and mu.certEndDate is not null  ");
			queryBuilder.append("   and mu.certEndDate = :endDate   ");
			
			@SuppressWarnings("unchecked")
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_END_DATE, maxEndDate);
			
			List<Object[]> resultList = query.list();
			
			SP notifSP = new SP();
			notifSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, AccessControlConstants.PURPOSE_YT92_NOTIFY_EXPIRED_CERTIFICATES);
						
			for (Object[] rowInfo : resultList) {
				notifSP.put(KSPParameterConstants.PARAM_KEY_MBR_ID        , String.valueOf(rowInfo[0]));
				notifSP.put(KSPParameterConstants.PARAM_KEY_MBR_USER_CODE , String.valueOf(rowInfo[1]));
				notifSP.put(KSPParameterConstants.PARAM_KEY_CERT_END_DATE , String.valueOf(rowInfo[2]));
				
				AccessControlUtil.call_NOTIFICATION(notifSP, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return new SP();
	}
}