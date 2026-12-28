package tr.com.mkk.ksp.rightusing;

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
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;

@Component(name = MksComponent.RightUsing)
public class HK75 {

	@MksService(serviceName = MksServiceEnum.SERVICE_HK75_PROCESS)
	public SP process(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();
			SP notifSP = new SP();
			Query mbrQry = session.createQuery("select distinct ruInfo.mbrIdOid from RightUsingInfo ruInfo, RuInfoDivident ruDiv " +
					" where ruDiv.ruRefOid = ruInfo.objid " +
					" and ruInfo.capIncDate = to_date(:today, 'yyyymmdd') " +
					" and ruInfo.opStat=:opStat ");
			mbrQry.setParameter("today", new MKKDateTime(true).toDateString());
			mbrQry.setParameter("opStat", RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI);
			Iterator mbrItr = mbrQry.iterate();
			while (mbrItr.hasNext()) {
				orderSum++;
				String mbrOid = mbrItr.next().toString();
				boolean makeNotif = false;
				Query capIncDateQuery = session.createQuery("select ruInfo.objid from RightUsingInfo ruInfo, RuInfoDivident ruDiv " +
						" where ruDiv.ruRefOid = ruInfo.objid " +
						" and ruInfo.capIncDate = to_date(:today, 'yyyymmdd') " +
						" and ruInfo.opStat=:opStat and ruInfo.mbrIdOid =:mbrIdOid ");
				capIncDateQuery.setParameter("today", new MKKDateTime(true).toDateString());
				capIncDateQuery.setParameter("opStat", RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI);
				capIncDateQuery.setParameter("mbrIdOid", mbrOid);
				List capIncDateList = capIncDateQuery.list();

				for (int i = 0; i < capIncDateList.size(); i++) {
					orderSum++;
					Query secRightUsersQuery = session.createQuery("select ruUser.mbrIdOid from RightUsers ruUser " +
							"where ruUser.ruRefOid =:ruRefOid and ruUser.mbrIdOid <>:mbrIdOid  ");
					secRightUsersQuery.setParameter("ruRefOid", capIncDateList.get(i).toString());
					secRightUsersQuery.setParameter("mbrIdOid", mbrOid);
					List secRightUsersList = secRightUsersQuery.list();

					if (secRightUsersList.size() > 0)
						makeNotif = true;

				}
				if (makeNotif) {
					SP mbrSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", mbrOid, "");
					notifSP.put("RU_DATE", new MKKDateTime(true).toDateString());
					notifSP.put("MBR_ID", mbrSP.getAsString("MBR_ID"));
					notifSP.put("MBR_TITLE", mbrSP.getAsString("MBR_TITLE"));
					RightUsingUtil.makeNotification(
							notifSP, ErrorConstants._0000_errorCode,
							"0",
							spIn.getAsString("MESSAGE_OID"),
							spIn.getAsString("SENDER_MEMBER"),
							RightUsingConstants.PURPOSE_HK75_BATCH,
							KSPConstants.BATCH_MSG_TYPE, "", true);
				}

			}
			Query transMbrQuery = session.createQuery("select distinct ruInfo.mbrIdOid from RightUsingInfo ruInfo, RuInfoDivident ruDiv " +
					"where ruDiv.ruRefOid = ruInfo.objid " +
					"and ruInfo.transDate = to_date(:today, 'yyyymmdd') " +
					"and ruInfo.opStat=:opStat ");
			transMbrQuery.setParameter("today", new MKKDateTime(true).toDateString());
			transMbrQuery.setParameter("opStat", RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
			Iterator mbrTransItr = transMbrQuery.iterate();
			while (mbrTransItr.hasNext()) {
				orderSum++;
				boolean makeNotif = false;
				String mbrOid = mbrTransItr.next().toString();
				Query transDateQuery = session.createQuery("select ruInfo.objid from RightUsingInfo ruInfo, RuInfoDivident ruDiv " +
						" where ruDiv.ruRefOid = ruInfo.objid " +
						" and ruInfo.transDate = to_date(:today, 'yyyymmdd') " +
						" and ruInfo.opStat=:opStat and ruInfo.mbrIdOid =:mbrIdOid ");
				transDateQuery.setParameter("today", new MKKDateTime(true).toDateString());
				transDateQuery.setParameter("opStat", RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
				transDateQuery.setParameter("mbrIdOid", mbrOid);
				List transDateList = transDateQuery.list();
				for (int i = 0; i < transDateList.size(); i++) {
					orderSum++;
					Query secRightUsersQuery = session.createQuery("select ruUser.mbrIdOid from RightUsers ruUser " +
							"where ruUser.ruRefOid =:ruRefOid  ");
					secRightUsersQuery.setParameter("ruRefOid", transDateList.get(i).toString());
					List secRightUsersList = secRightUsersQuery.list();

					if (secRightUsersList.size() > 0)
						makeNotif = true;

				}
				if (makeNotif) {
					SP mbrSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", mbrOid, "");
					notifSP.put("RU_DATE", new MKKDateTime(true).toDateString());
					notifSP.put("MBR_ID", mbrSP.getAsString("MBR_ID"));
					notifSP.put("MBR_TITLE", mbrSP.getAsString("MBR_TITLE"));
					RightUsingUtil.makeNotification(
							notifSP, ErrorConstants._0000_errorCode,
							"0",
							spIn.getAsString("MESSAGE_OID"),
							spIn.getAsString("SENDER_MEMBER"),
							RightUsingConstants.PURPOSE_HK75_BATCH,
							KSPConstants.BATCH_MSG_TYPE, "", true);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spOut;
	}
}