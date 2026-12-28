package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUSPEND_DECREASE_DATE_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUSPEND_DECREASE_DATE_AMOUNT;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


@Component(name = MksComponent.Ecommodity)
public class US155 implements USConstants, KSPConstants {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US155_ELUS_SUSPENDED_DATE_FOR_LD_DGS_STOP)
	public SP suspendedDateLDDgsStop(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String suspendDecreaseDateAmount = spIn.getAsStringNotFound(PARAM_KEY_SUSPEND_DECREASE_DATE_AMOUNT);
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("  UPDATE ELUS_ISIN_BALANCES EIB                                                                                                ");
			queryBuilder.append("     SET EIB.DEPO_DATE =                                                                                                       ");
			queryBuilder.append("    CASE                                                                                                                       ");
			queryBuilder.append("         WHEN EIB.DEPO_DATE + :suspendDecreaseDateAmount > TRUNC (SYSDATE) THEN TRUNC (SYSDATE)                                ");
			queryBuilder.append("         ELSE EIB.DEPO_DATE + :suspendDecreaseDateAmount                                                                       ");
			queryBuilder.append("     END                                                                                                                       ");
			queryBuilder.append("   WHERE EIB.AMOUNT > 0                                                                                                        ");
			queryBuilder.append("     AND EIB.RECORD_STATUS = 'A'                                                                                               ");
			queryBuilder.append("     AND EIB.ISIN_MIC_OID IN (                                                                                                 ");
			queryBuilder.append("                               SELECT EID.ISIN_MIC_OID                                                                         ");
			queryBuilder.append("                                 FROM EC_ISIN_DETAIL EID, EC_BRANCHES EC                                                       ");
			queryBuilder.append("                                WHERE EID.RECORD_STATUS = 'A'                                                                  ");
			queryBuilder.append("                                  AND EC.RECORD_STATUS = 'A'                                                                   ");
			queryBuilder.append("                                  AND EC.OBJID = EID.BRANCH_OID                                                                ");
			queryBuilder.append("                                  AND EXISTS (                                                                                 ");
			queryBuilder.append("                                               SELECT * FROM FAZ1ADM2.EC_BRANCH_SUSPENDED_DATES SD                             ");
			queryBuilder.append("                                                WHERE SD.EC_BRANCH_OID = EC.OBJID                                              ");
			queryBuilder.append("                                                  AND SD.OP_STAT = 'ON'                                                        ");
			queryBuilder.append("                                                  AND SD.AP_FLAG = 'A'                                                         ");
			queryBuilder.append("                                                  AND ( SD.START_DATE < TRUNC (SYSDATE) AND SD.END_DATE IS NULL )              ");
			queryBuilder.append("                                                   OR ( SD.START_DATE < TRUNC (SYSDATE) AND SD.END_DATE > TRUNC (SYSDATE) - 1) ");
			queryBuilder.append("                                             )                                                                                 ");
			queryBuilder.append("                             )                                                                                                 ");

			Query<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_SUSPEND_DECREASE_DATE_AMOUNT, suspendDecreaseDateAmount);
			
			int updateResult = query.executeUpdate();
			
			spIn.put(JOB_QUERY_SIZE, updateResult);
			
			MkkLogger.log(MkkLevel.INFO, String.format("suspendedDateLDDgsStop >> [ %d ] ELUS_ISIN_BALANCES records updated", updateResult));
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

}
