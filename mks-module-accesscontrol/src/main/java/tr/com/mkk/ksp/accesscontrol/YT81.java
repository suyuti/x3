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
import tr.com.mkk.ksp.common.date.MKKDateTime;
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

@Component(name = MksComponent.AccessControl)
public class YT81 {
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YT81_NOTIFY_EXPIRED_PASSWORDS)
	public SP notifyExpiredPasswords(SP spin) throws KSPException {
		
		try {

			int expireDayCount = Integer.parseInt(CacheUtil.getGeneralParamValue(AccessControlConstants.YT81_DAY_COUNT, "7"));
			int termDayCount = Integer.parseInt(CacheUtil.getGeneralParamValue(AccessControlConstants.GP_OE_PASSWORD_TERMIN_DAYS, "365"));
					
			Date termDate = new MKKDateTime(new MKKDateTime(true).getMkkDate().minusDays(termDayCount - expireDayCount)).getTime();
			Date expireDate = MKKDateTimeUtil.addDays(expireDayCount).getTime();
			
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select m.title,mu.mbrUsercode, mu.lastPaswChange, m.mbrId           ");
			queryBuilder.append("  from MbrUser mu, Member m                                         ");
			queryBuilder.append(" where mu.mbrIdOid = m.objid                                        ");
			queryBuilder.append("   and substr(mu.mbrUsercode, length(mu.mbrUsercode) - 2, 2) = '99' ");
			queryBuilder.append("   and mu.pswdStat = 'A'                                            ");
			queryBuilder.append("   and to_date(mu.lastPaswChange) = : endDate                       ");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_END_DATE, termDate);
			
			List<Object[]> resultList = query.list();
			
			SP notifSP = new SP();
			notifSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, AccessControlConstants.PURPOSE_YT81_NOTIFY_EXPIRED_PASSWORDS);
						
			for (Object[] rowInfo : resultList) {
				notifSP.put(KSPParameterConstants.PARAM_KEY_TITLE , String.valueOf(rowInfo[0]));
				notifSP.put(KSPParameterConstants.PARAM_KEY_MBR_USERCODE , String.valueOf(rowInfo[1]));
				notifSP.put(KSPParameterConstants.PARAM_KEY_EXP_DATE  , MKKDateTimeUtil.formatAsDateSlash(expireDate));
				notifSP.put(KSPParameterConstants.PARAM_KEY_MBR_ID        , String.valueOf(rowInfo[3]));
				
				AccessControlUtil.call_NOTIFICATION(notifSP, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return spin;
		
	}

}
