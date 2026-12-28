package tr.com.mkk.ksp.income;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeExemptIsinMic;
import tr.com.mkk.ksp.income.orm.IncomeExemptIsinMicEntry;
import tr.com.mkk.ksp.income.orm.IncomeExemptSecType;

@Component(name = MksComponent.Income)
public class GE146 {

	/**
	 * SERVICE_INCOME_GE146_BATCH
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_INCOME_GE146_BATCH)
	public SP processYeniHesapKontrol(SP spin) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			
			Query<?> query = session.createQuery(" select secType from IncomeExemptSecType secType where secType.opDate = :sysdate and secType.isinMicOid not in(select im.isinMicOid from IncomeExemptIsinMic im ) ");

			query.setParameter("sysdate", new MKKDateTime().getDateTime());
			List<?> lst = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, lst.size());
			
			Query<IncomeExemptIsinMic> incomeExemptIsinMicQuery = session.createQuery(" select isinMic from IncomeExemptIsinMic isinMic where isinMic.incomeDefOid=:incomeDefOid and isinMic.isinMicOid = :isinMicOid  ");

			for (int i = 0; i < lst.size(); i++) {
				IncomeExemptSecType secType = (IncomeExemptSecType) lst.get(i);
				
				incomeExemptIsinMicQuery.setParameter("incomeDefOid", secType.getIncomeDefOid());
				incomeExemptIsinMicQuery.setParameter("isinMicOid", secType.getIsinMicOid());
				
				if (incomeExemptIsinMicQuery.list().isEmpty()) {
					IncomeDef incomeDef = session.get(IncomeDef.class, secType.getIncomeDefOid());
					
					IncomeExemptIsinMicEntry entry = new IncomeExemptIsinMicEntry();
					entry.setIncExemptIsinMicOid(secType.getIsinMicOid());
					entry.setIncomeDef(incomeDef);
					entry.setOpStat(IncomeConstants.OP_STAT_ON);
					entry.setApproveMsgIdOid(spin.getAsString("MESSAGE_OID"));
					entry.setOpenCloseFlag(KSPConstants.NORMAL);
					
					EntityUtil.saveOrUpdateEntity(entry);
					
					IncomeExemptIsinMic ieim = new IncomeExemptIsinMic();
					ieim.setIsinMicOid(secType.getIsinMicOid());
					ieim.setIncomeDefOid(secType.getIncomeDefOid());
					ieim.setOpenCloseFlag(entry.getOpenCloseFlag());

					EntityUtil.saveOrUpdateEntity(ieim);
					
					session.flush();
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spin;
	}
}