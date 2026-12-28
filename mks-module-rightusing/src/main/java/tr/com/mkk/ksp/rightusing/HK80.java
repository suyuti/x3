package tr.com.mkk.ksp.rightusing;

import java.util.Date;
import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;

/**
 * @author hisik
 * 
 *         Window - Preferences - Java - Code Style - Code Templates
 */

@Component(name = MksComponent.RightUsing)
public class HK80 implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.HK80_ISSUER_DISCLOSURE)
	public SP process(SP spIn) throws KSPException {
		Session session = null;
		Iterator<?> iter = null;
		Iterator<?> iterDetail = null;
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();
			Date yesterday = MKKDateTimeUtil.addDays(new MKKDateTime(true), -1).getTime();
			Query<?> query = session.createQuery(
					" select distinct mem " +
							"   from RuInfoWithPrice secRuInfoWp, RightUsingInfo secRuInfo, Member mem " +
							"  where secRuInfo.mbrIdOid = mem.objid " +
							"    and secRuInfoWp.ruRefOid = secRuInfo.objid " +
							"    and secRuInfo.opStat = 'OK' " +
							"    and trunc(secRuInfoWp.ruLastDate) = :yesterday ");

			query.setParameter("yesterday", yesterday);

			iter = query.iterate();

			while (iter.hasNext()) {
				orderSum++;
				Member mem = (Member) iter.next();

				Query<?> queryDetail = session.createQuery(
						" select secRuInfoWp, secRuInfo, mem " +
								"   from RuInfoWithPrice secRuInfoWp, RightUsingInfo secRuInfo, Member mem " +
								"  where secRuInfo.mbrIdOid = mem.objid " +
								"    and secRuInfoWp.ruRefOid = secRuInfo.objid " +
								"    and secRuInfo.opStat = 'OK' " +
								"    and trunc(secRuInfoWp.ruLastDate) = :yesterday " +
								"    and mem.objid =:mbrOid ");

				queryDetail.setParameter("mbrOid", mem.getObjid());
				queryDetail.setDate("yesterday", yesterday);

				iterDetail = queryDetail.iterate();

				StringBuilder strBfr1 = new StringBuilder();
				StringBuilder strBfr2 = new StringBuilder();
				RuInfoWithPrice sriw;
				RightUsingInfo sri;

				while (iterDetail.hasNext()) {
					Object resultsDetail[] = (Object[]) iterDetail.next();
					sriw = (RuInfoWithPrice) resultsDetail[0];
					sri = (RightUsingInfo) resultsDetail[1];
					strBfr1.append(sriw.getRuLastDate());
					strBfr1.append(',');
					strBfr2.append(sri.getCapIncDate());
					strBfr2.append(',');
				}

				spIn.put("MBR_ID", mem.getMbrId());
				spIn.put("MBR_TITLE", mem.getTitle());
				spIn.put("CAP_INC_DATE", strBfr2.toString());
				spIn.put("RU_END_DATE", strBfr1.toString());

				session.flush();

				RightUsingUtil.makeNotification(
						spIn,
						ErrorConstants._0000_errorCode,
						"1",
						spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"),
						spIn.getAsString("PURPOSE"),
						KSPConstants.HAK_KULLANIM,
						"",
						true);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);

		return new SP();
	}
}