package tr.com.mkk.ksp.rightusing;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuWpInvestor;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class HK24BATCH {
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_HK_2428_PROCESS_ENGINE)
	public SP process(SP spIn) throws KSPException {
		Session session = null;
		Iterator<RightUsingInfo> it = null;
		int orderSum=0;
		try {
			session = HibernateUtil.getSession();

			int index = 0;
			SP messageSP;
			StringBuilder hqlBuffer = new StringBuilder("select ruInfo  ")
					.append("from RightUsingInfo ruInfo, RuInfoWithPrice ruWp ")
					.append("where ruInfo.objid = ruWp.ruRefOid ")
					.append("and ruInfo.opStat in ( :opStat ) ")
					.append("and (to_char(ruWp.ruLastDate, 'yyyymmdd') >=:today ")
					.append("or (to_char(ruWp.ruLastDate, 'yyyymmdd') =:today and ruWp.ruLastTime>=:now )) ")
					.append("order by ruWp.ruLastDate desc ");

			Query<RightUsingInfo> query = session.createQuery(hqlBuffer.toString());
			query.setParameterList("opStat",
					new String[] { RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI, RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI });
			query.setParameter("today", new MKKDateTime(true).toDateString());
			query.setParameter("now", new MKKDateTime(false).toTimeString());
			it = query.iterate();
			while (it.hasNext()) {
				RightUsingInfo ruInfo = it.next();
				try {
					Query<RuWpInvestor> queryInv = session.createQuery(
									"select ruWpInv from RuWpInvestor ruWpInv, RightUsingInfo ruInfo where ruWpInv.ruRefOid = ruInfo.objid and ruWpInv.opStat =:opStat and ruInfo.objid = :objid and ruWpInv.instOid = null and to_char(ruWpInv.processDate, 'yyyymmdd') = :processDate order by ruWpInv.processTime asc");
					queryInv.setParameter("objid", ruInfo.getObjid());
					queryInv.setParameter("opStat", RightUsingConstants.ONAY);
					queryInv.setParameter("processDate", new MKKDateTime(true).toDateString());
					queryInv.setMaxResults(Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT")));
					List<RuWpInvestor> invList = queryInv.list();
					orderSum += invList.size();
					// Create message
					messageSP = RightUsingUtil.accessControlProcessMessage(spIn, RightUsingConstants.PURPOSE_HK24_APPROVE, "", KSPConstants.MKK_BATCH_USER,
					        KSPConstants.MKK_CODE, KSPConstants.HAK_KULLANIM, true, String.valueOf(BaseConstants.CHANNEL_INTERNAL));

					index = 0;
					for (RuWpInvestor inv : invList) {
						try {
							MkkLogger.log(MkkLevel.INFO, "RuWpInvestor Referans : " + inv.getRefNo() + " islenmeye basladi.");
							spIn.putAll(messageSP);
							spIn.setServiceName(MksServiceEnum.MKK_HK_HK24_PROCESS_APPROVE_ALL);
							spIn.put("REF_NO", inv.getRefNo());
							spIn.put("ORDER_INDEX", ++index);

							ServiceExecuter.executeInNewTx(spIn);
							MkkLogger.log(MkkLevel.INFO, "RuWpInvestor Referans : " + inv.getRefNo() + " islenmesi bitti.");
						}
						catch (Exception e) {
							MkkLogger.log(MkkLevel.WARN, "RuWpInvestor Referans : " + inv.getRefNo() + " islenirken hata alindi !", e);
						}
					}
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "RuWpInvestor kayitlari cekilip islenirken hata aldi : RuInfo : " + ruInfo.getObjid() + " " + Tools.stackTraceToString(e));
				}
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
			HibernateUtil.closeIterator(it);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return new SP();
	}
}
