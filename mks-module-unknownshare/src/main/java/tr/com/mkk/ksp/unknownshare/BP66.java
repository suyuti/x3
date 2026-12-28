package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATE_RECORD;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.UnknownShare;

@Component(name = MksComponent.UnknownShare)
public class BP66 {
	/**
	 * Service Type : MKS service BATCH Service Name: BP_BP66_CANCEL_UNKNOWN_SHARE_BATCH
	 * 
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.BP_BP66_CANCEL_UNKNOWN_SHARE_BATCH)
	public SP cancelUnknownShare(SP spIn) throws KSPException {
		int orderSum = 0;
		try {
			spIn.put(PARAM_KEY_DATE, MKKDateTimeUtil.addDays(-10).toString());
			spIn.put(PARAM_KEY_PURPOSE, UnknownShareConstants.PURPOSE_CANCEL_SHARE_BP66);
			spIn.put(PARAM_KEY_UPDATE_RECORD, true);
			process(spIn);
			orderSum += spIn.getIntOrZero(KSPConstants.JOB_QUERY_SIZE);

			spIn.put(PARAM_KEY_DATE, MKKDateTimeUtil.addDays(-9).toString());
			spIn.put(PARAM_KEY_PURPOSE, UnknownShareConstants.PURPOSE_CANCEL_SHARE_BP66_UY);
			spIn.put(PARAM_KEY_UPDATE_RECORD, false);
			process(spIn);
			orderSum += spIn.getIntOrZero(KSPConstants.JOB_QUERY_SIZE);

			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	@SuppressWarnings("unchecked")
	public static SP process(SP spIn) throws KSPException {

		int orderSum = 0;
		try {
			Session session = HibernateUtil.getSession();
			String date = spIn.getAsString(PARAM_KEY_DATE);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select unkSh");
			queryBuilder.append("  from UnknownShare unkSh");
			queryBuilder.append(" where unkSh.opStat in (:opStat1,:opStat2,:opStat3)");
			queryBuilder.append("   and unkSh.processDate <= to_date(:processDate, 'yyyymmdd')");
			queryBuilder.append(" order by unkSh.rcvMbrOid, unkSh.sdrMbrOid");
			Query<UnknownShare> query = session.createQuery(queryBuilder.toString());

			query.setParameter("opStat1", KSPConstants.OP_STAT_GIRIS);
			query.setParameter("opStat2", KSPConstants.OP_STAT_ONAY);
			query.setParameter("opStat3", KSPConstants.OP_STAT_ONAY_GIRIS);// Onay giris																		
			query.setParameter("processDate", date);
			
			List<UnknownShare> listUnkSh = query.list();
			for (int k = 0; k < listUnkSh.size(); k++) {
				orderSum++;
				UnknownShare unkSh = listUnkSh.get(k);
				if (spIn.get(PARAM_KEY_UPDATE_RECORD).toBoolean()) {
					unkSh.setOpStat(UnknownShareConstants.BATCH_IPTAL);
					EntityUtil.saveOrUpdateEntity(unkSh);
				}
				
				Member sdrMemberCacheHelper = CacheHelper.getCacheByOid(unkSh.getSdrMbrOid(), Member.class);
				String sdrMbrIdByCache = sdrMemberCacheHelper.getMbrId();
				String sdrTitleByCache = sdrMemberCacheHelper.getTitle();
			
				Member rcvMemberCacheHelper = CacheHelper.getCacheByOid(unkSh.getRcvMbrOid(), Member.class);
				String rcvMbrId = rcvMemberCacheHelper.getMbrId();
				String rcvMbrTitle = rcvMemberCacheHelper.getTitle();
				
				spIn.put(PARAM_KEY_PURPOSE, spIn.getAsString(PARAM_KEY_PURPOSE));
				spIn.put("APPROVAL_DATE", unkSh.getApprovalDate());
				spIn.put("UNKNOWN_REF_NO", unkSh.getRefNo());
				spIn.put("ISSUER_MBR_ID",sdrMbrIdByCache);
				spIn.put("ISSUER_MBR_ID_TITLE",sdrTitleByCache);				
				spIn.put("RCV_MBR_ID",rcvMbrId);
				spIn.put("RCV_MBR_ID_TITLE", rcvMbrTitle);
				spIn.remove("MSG_FUNCTION_OID");
				UnknownShareUtil.callNotification(spIn, String.valueOf(k), ErrorConstants._0000_errorCode, "", false);
				HibernateUtil.evict(unkSh);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);

		return spIn;
	}
}