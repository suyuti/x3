package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_DAY_BEFORE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_RUN_DATE;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US88 implements KSPConstants, USConstants {

	@SuppressWarnings({ "unchecked" })
	@MksService(serviceName = MksServiceEnum.US88_NOTIF_LAST_DEPOSIT_DATE)
	public SP process(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String runDate = new MKKDateTime(true).toDateString();
			if (spIn.existsAndNotBlank(RUN_DATE))
				runDate = new MKKDateTime(spIn.getAsString(RUN_DATE)).toDateString();

			String dateCountStr = CacheUtil.getGeneralParamValue("US88_DATE_COUNT", "45");
			if (dateCountStr.contains(GENERAL_PARAM_DELIMITER))
				dateCountStr = dateCountStr.substring(0, dateCountStr.indexOf(GENERAL_PARAM_DELIMITER));

			int dayBefore = Integer.parseInt(dateCountStr);
			String batchUserCodeOid = new MbrUserModel().findMbrUserByMbrUsercode(MKK_BATCH_USER).getObjid();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select eid.isinMic.objid, i.mbrIdOid, i.isinDesc, i.isin, eid.lastDepositDate ");
			queryBuilder.append("   from ECIsinDetail eid, Isin i ");
			queryBuilder.append("  where i.objid = eid.isinMic.isin.objid");
			queryBuilder.append("    and trunc(eid.lastDepositDate - :dayBefore) = to_date(:rundate,'YYYYMMDD') ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_DAY_BEFORE, dayBefore);
			query.setParameter(QUERY_RUN_DATE, runDate);

			List<Object[]> objectList = query.list();
			spIn.put(JOB_QUERY_SIZE, objectList.size());
			
			SP spNotif = new SP();

			queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct m.mbrId ");
			queryBuilder.append("  from Balance b, Member m");
			queryBuilder.append(" where b.isinMicOid = :isinMicOid ");
			queryBuilder.append("   and m.objid != :mbrIdOid ");
			queryBuilder.append("   and b.mbrIdOid = m.objid");
			queryBuilder.append("   and b.balance > 0");
			queryBuilder.append("   and b.isLast = 'E'");

			Query<String> queryMember = session.createQuery(queryBuilder.toString());

			List<String> objectListMember;

			for (Object[] object : objectList) {

				queryMember.setParameter(QUERY_PARAM_ISIN_MIC_OID, object[0].toString());
				queryMember.setParameter(QUERY_PARAM_MBR_ID_OID, object[1].toString());

				objectListMember = queryMember.list();
				for (int i = 0; i < objectListMember.size(); i++) {
					try {
						spNotif.put(AK_MBR_ID, objectListMember.get(i));
						spNotif.put(ISIN_DESC, object[2].toString());
						spNotif.put(ISIN, object[3].toString());
						spNotif.put(LAST_DEPOSIT_DATE, MKKDateTimeUtil.formatAsMKKDate((Date) object[4]));
						spNotif.put(USER_CODE_OID, batchUserCodeOid);
						spNotif.put(RUN_DATE, runDate);
						spNotif.put(TYPE, ELUS);
						spNotif.put(PURPOSE, PURPOSE_US88_LAST_DEPOSIT_DATE_NOTIF);
						USUtil.makeNotification(spNotif, "1", ErrorConstants._0000_errorCode, SUCCESS, false);
					}
					catch (KSPException kspEx) {
						spNotif.put(TYPE, ELUS);
						spNotif.put(PURPOSE, PURPOSE_US88_LAST_DEPOSIT_DATE_NOTIF);
						USUtil.makeNotification(spNotif, "1", kspEx.getCode(), kspEx.getMessage(), true);
						MkkLogger.log(MkkLevel.WARN, objectListMember.get(i) + " islenirken hata alinmistir! Hata: " + kspEx.getMessage());
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

}
