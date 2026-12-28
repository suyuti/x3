package tr.com.mkk.ksp.ecommodity.trade;

import static tr.com.mkk.ksp.common.intface.KSPConstants.TURIB_BLOKAJ;
import static tr.com.mkk.ksp.common.intface.KSPConstants.TURIB_TEV_BLOKAJ;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_BALANCE;
import static tr.com.mkk.ksp.ecommodity.internal.USConstants.MARKET_SPOT;
import static tr.com.mkk.ksp.ecommodity.internal.USConstants.MARKET_TEVERRUK;

import java.math.BigDecimal;

import javax.persistence.NoResultException;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EcommodityTrade)
public class US156 {

	private US156() {}

	@SuppressWarnings("unchecked")
	public static SP accountBalanceControl(String addDefCode, String isin, String market, String mbrId, String mbrAccNo) throws KSPException {
		SP spOut = new SP();
		BigDecimal balance = BigDecimal.ZERO;
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select b.balance");
			queryBuilder.append("  from Balance b, Member m, AccsInMbr aim, SubAccount sa, Isin i, IsinsMic im, SecAdditionalDef sad");
			queryBuilder.append(" where b.mbrIdOid = m.objid");
			queryBuilder.append("   and b.accountOid = aim.account.objid");
			queryBuilder.append("   and b.subAccountOid = sa.objid");
			queryBuilder.append("   and b.addDefCodeOid = sad.objid");
			queryBuilder.append("   and b.isinMicOid = im.objid");
			queryBuilder.append("   and im.isin.objid = i.objid");
			queryBuilder.append("   and b.isLast = 'E'");
			queryBuilder.append("   and sad.addDefCode = :addDefCode");
			queryBuilder.append("   and i.isin = :isin");
			queryBuilder.append("   and sa.subAccCode = :subAccCode");
			queryBuilder.append("   and m.mbrId = :mbrId");
			queryBuilder.append("   and aim.mbrAccNo = :mbrAccNo");

			Query<BigDecimal> accountBalanceQuery = session.createQuery(queryBuilder.toString());
			accountBalanceQuery.setParameter(QUERY_PARAM_ADD_DEF_CODE, addDefCode);
			accountBalanceQuery.setParameter(QUERY_PARAM_ISIN, isin);

			String subAccCode = null;
			if (StringUtils.equals(market, MARKET_SPOT)) {
				subAccCode = TURIB_BLOKAJ;
			}
			else if (StringUtils.equals(market, MARKET_TEVERRUK)) {
				subAccCode = TURIB_TEV_BLOKAJ;
			}

			accountBalanceQuery.setParameter(QUERY_PARAM_SUB_ACC_CODE, subAccCode);
			accountBalanceQuery.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			accountBalanceQuery.setParameter(QUERY_PARAM_MBR_ACC_NO, mbrAccNo);

			balance = accountBalanceQuery.getSingleResult();
		}
		catch (NoResultException nre){
			MkkLogger.log(MkkLevel.INFO, "Bakiye bilgisi bulunamamıştır. : " + nre);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		spOut.put(SERVICE_PARAM_BALANCE, balance);

		return spOut;
	}

}
