/*
 * Created on Dec 30, 2003
 * 
 */
package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_KAP_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_IS_KAP_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


@Component(name = MksComponent.Securities)
public class TM140 {
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM140_UPDATE_SECURITY_ENTRY_FOR_IS_KAP_CHECK)
	public SP updateSecurityEntryForIsKapCheck(SP spIn) throws KSPException {
		try {
			List<String> securityEntryObjidList = (List<String>) spIn.getAsObject(PARAM_KEY_OBJID_LIST);
			boolean isKapCheck = spIn.get(PARAM_KEY_IS_KAP_CHECK).toBoolean();
			updateSecurityEntryForIsKapCheck(securityEntryObjidList, isKapCheck);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	public static void updateSecurityEntryForIsKapCheck(List<String> objidList, boolean isKapCheck) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update SecurityEntry se set se.isKapCheck = :isKapCheck where se.objid in (:objidList)");

		updateQuery.setParameter(QUERY_PARAM_IS_KAP_CHECK, isKapCheck);
		updateQuery.setParameterList(QUERY_PARAM_OBJID_LIST, objidList);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateSecurityEntryForIsKapCheck [ %s ] >> %d record(s) update", "", updatedRecordCount));
	}
		
}