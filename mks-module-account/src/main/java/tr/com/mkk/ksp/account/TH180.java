package tr.com.mkk.ksp.account;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.mernis.MaliyeUtil;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo;
import tr.com.mkk.ksp.account.orm.Maliye;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH180 implements KSPConstants {

	/**
	 * Eski Maliye kayıtlarını güncelleyen servis
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH180_COMPLETE_FINANCE_RECORDS)
	public SP prepareAccInfForBistech(SP spIn) throws KSPException {

		Session session = null;
		int maxRowCount = 100;
		String taxNo = "";
		Maliye maliye = null;
		try {
			session = HibernateUtil.getSession();
			taxNo = CacheUtil.getGeneralParamByKeyCode("TH180_TAX_NO_PARAM", "").getKeyValue();
			maxRowCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("TH180_MAX_ROW_COUNT_PARAM", "100").getKeyValue());
			String str = "select m from Maliye m where m.taxCode is null and  m.read = :read";
			if (StringUtils.isNotEmpty(taxNo))
				str = "select m from Maliye m where m.taxCode is null and m.taxNo = :taxNo";
			Query qry = session.createQuery(str);
			if (StringUtils.isNotEmpty(taxNo))
				qry.setParameter("taxNo", taxNo);
			else
				qry.setParameter("read", AccountConstants.TH180_READ_FLAG);
			qry.setMaxResults(maxRowCount);

			List<?> lst = qry.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, lst.size());
			for (int i = 0; i < lst.size(); i++) {
				maliye = (Maliye) lst.get(i);

				TaxIdentityInfo taxInfo = MaliyeUtil.maliyeQueryDP(maliye.getTaxNo());
				if (StringUtils.isNotEmpty(taxInfo.getErrDesc())) {
					MkkLogger.log(MkkLevel.INFO, "Maliye taxNo :" + maliye.getTaxNo() + "TH180Error Desc:" + taxInfo.getErrDesc());
					maliye.setRead(AccountConstants.ERROR);
					session.update(maliye);
					session.flush();
				}
				else {
					MkkLogger.log(MkkLevel.INFO, "Maliye taxNo :" + maliye.getTaxNo());
					MaliyeUtil.insertMaliye(taxInfo);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}