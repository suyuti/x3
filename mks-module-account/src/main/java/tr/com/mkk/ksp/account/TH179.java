package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Account)
public class TH179 implements KSPConstants {

	/**
	 * Artık kalan TEMP_INV_WITHOUT_ACCOUNT kayıtlarını temizler
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH179_BATCH_PROCESS)
	public SP process(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			Integer dayCount = Integer.valueOf(CacheUtil.getGeneralParamValue("TH179_DAY_COUNT", "30"));

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select tempInvWithoutAcc from TempInvWithoutAccount tempInvWithoutAcc ");
			queryBuilder.append(" where tempInvWithoutAcc.opStat <> :opStat");
			queryBuilder.append("   and tempInvWithoutAcc.matchDate < (:now - :dayCount)");

			Query<TempInvWithoutAccount> query = session.createQuery(queryBuilder.toString());
			query.setParameter("opStat", KSPConstants.OP_STAT_TAMAM);
			query.setParameter("now", new MKKDateTime().getDateTime());
			query.setParameter("dayCount", dayCount);

			List<TempInvWithoutAccount> tempInvWithoutAccountList = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, tempInvWithoutAccountList.size());
			for (TempInvWithoutAccount tempInvWithoutAccount : tempInvWithoutAccountList) {
				tempInvWithoutAccount.setRecordStatus(KSPConstants.STATUS_DELETED);
				tempInvWithoutAccount.setDeleteMsgIdOid(msgIdOid);
				session.update(tempInvWithoutAccount);
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Mernis ve TaxNo bazında artık kayıtları temizler
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH179_CLEAR_TEMP_INV_RECORDS)
	public SP clearTempInvRecord(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String mernis = spIn.getAsStringNotFound("MERNIS");
			String taxNo = spIn.getAsStringNotFound("TAX_NO");
			String msgIdOid = spIn.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select tempInvWithoutAcc from TempInvWithoutAccount tempInvWithoutAcc ");
			queryBuilder.append(" where tempInvWithoutAcc.opStat <> :opStat");
			if (StringUtils.isNotBlank(mernis))
				queryBuilder.append(" and tempInvWithoutAcc.mernis = :mernis");
			else if (StringUtils.isNotBlank(taxNo))
				queryBuilder.append(" and tempInvWithoutAcc.taxNo = :taxNo");

			Query<TempInvWithoutAccount> query = session.createQuery(queryBuilder.toString());
			query.setParameter("opStat", KSPConstants.OP_STAT_TAMAM);
			if (StringUtils.isNotBlank(mernis))
				query.setParameter("mernis", new BigDecimal(mernis));
			else if (StringUtils.isNotBlank(taxNo))
				query.setParameter("taxNo", taxNo);

			List<TempInvWithoutAccount> tempInvWithoutAccountList = query.list();
			for (TempInvWithoutAccount tempInvWithoutAccount : tempInvWithoutAccountList) {
				tempInvWithoutAccount.setRecordStatus(KSPConstants.STATUS_DELETED);
				tempInvWithoutAccount.setDeleteMsgIdOid(msgIdOid);
				session.update(tempInvWithoutAccount);
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}