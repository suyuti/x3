package tr.com.mkk.ksp.income;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.orm.IncomeExemptAcc;

@Component(name = MksComponent.Income)
public class GE78 {

	/**
	 * BATCH_GE78_ADD_ACCOUNTS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.BATCH_GE78_ADD_ACCOUNTS)
	public SP processYeniHesapKontrol(SP spin) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			StringBuilder strBufSicil = new StringBuilder();
			strBufSicil.append(" select inv.registryNo, inexinv.entryDate, idef.objid  " +
					" from IncomeDef idef, IncomeExemptInv inexinv, Investor inv " +
					" where inv.objid = inexinv.registryNoOid " +
					" and inexinv.incCodeOid = idef.objid ");

			Query<Object[]> querySicil = session.createQuery(strBufSicil.toString());
			List<Object[]> resultList = querySicil.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, resultList.size());

			for (int i = 0; i < resultList.size(); i++) {
				Object[] bagList = resultList.get(i);
				int registerNo = Integer.parseInt(bagList[0].toString());
				String entryDate = MKKDateTimeUtil.formatAsMKKDate((Date) bagList[1]);
				String incomeDefOid = bagList[2].toString();
				StringBuilder strBuf = new StringBuilder();
				strBuf.append(" select aim.account.objid " +
						" from AccsInMbr aim, AccountIdentity aid " +
						" where aid.account.objid = aim.account.objid " +
						" and aid.member = aim.memberByMbrIdOid " +
						" and aid.investor.registryNo = :sicilNo " +
						" and aim.account.openingDate >= to_date(:entryDate, 'yyyyMMdd')");

				Query<String> query = session.createQuery(strBuf.toString());
				query.setParameter("sicilNo", registerNo);
				query.setParameter("entryDate", entryDate);
				List<String> hesapList = query.list();
				for (int j = 0; j < hesapList.size(); j++) {
					String hesapObjid = hesapList.get(j);
					StringBuilder strBufHes = new StringBuilder();
					strBufHes.append(" select inexac.objid " +
							" from AccsInMbr aim, AccountIdentity aid, IncomeDef idef, IncomeExemptAcc inexac " +
							" where aid.account.objid = aim.account.objid " +
							" and aid.member.objid = aim.memberByMbrIdOid.objid " +
							" and inexac.incCodeOid = idef.objid " +
							" and inexac.csdAccIdOid = aim.account.objid " +
							" and aid.investor.registryNo = :sicilNo " +
							" and idef.objid = :gelirKodu " +
							" and aim.account.objid = :accNoOid ");
					Query<?> queryHes = session.createQuery(strBufHes.toString());
					queryHes.setParameter("accNoOid", hesapObjid);
					queryHes.setParameter("sicilNo", registerNo);
					queryHes.setParameter("gelirKodu", incomeDefOid);
					List resultListHes = queryHes.list();
					// sicil gelir kodu bazında inexempt_acc tablosunda kayıt
					// yoksa yeni kayıt eklenir.
					if (resultListHes.size() == 0) {
						IncomeExemptAcc inExAcc = new IncomeExemptAcc();
						inExAcc.setCsdAccIdOid(hesapObjid);
						inExAcc.setIncCodeOid(incomeDefOid);
						EntityUtil.saveOrUpdateEntity(inExAcc);
						session.flush();
					}
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}
}