package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REQUEST_DATE;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.orm.EmtiaTransform;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author memek
 *
 */
@Component(name = MksComponent.Securities)
public class DS16 {

	@MksService(serviceName = MksServiceEnum.SECURITIES_DS16_APPROVE_EMTIA_TRANSFORM_BATCH_PROCESS)
	public SP approveEmtiaTransforms(SP spIn) throws KSPException {
		SP spOut = new SP();

		List<EmtiaTransform> transformList = getEmtiaTransformList();

		if (transformList.isEmpty()) {
			MkkLogger.log(MkkLevel.INFO, "approveEmtiaTransforms >> No record found !!");
			return spOut;
		}

		SP approveSP = new SP();
		approveSP.setServiceName(MksServiceEnum.OI_SECURITIES_GET_PYSCL_DEL_REQUEST_PROCESS);
		approveSP.putAll(spIn, new String[] { MESSAGE_PARAM_MESSAGE_OID, MESSAGE_PARAM_SENDER_USER_TYPE, MESSAGE_PARAM_TYPE, MESSAGE_PARAM_PURPOSE });
		
		String logPrefix;
		for (EmtiaTransform emtiaTransform : transformList) {
			logPrefix = String.format("approveEmtiaTransforms >> orderId [ %s ] : ", emtiaTransform.getOrderId());
			
			try {
				approveSP.put(PARAM_KEY_ORDER_ID, emtiaTransform.getOrderId());
				ServiceExecuter.executeInNewTx(approveSP);
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + "approved successfully");
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + "failed !! ErrorDesc : " + e.getMessage());
			}
		}

		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	private List<EmtiaTransform> getEmtiaTransformList() throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<EmtiaTransform> query = session.createQuery("select ef from EmtiaTransform ef where trunc(ef.requestDate) = :requestDate and ef.opStat in (:opStatList)");
			query.setParameter    (QUERY_PARAM_REQUEST_DATE, new MKKDateTime(true).getTime());
			query.setParameterList(QUERY_PARAM_OP_STAT_LIST, new String[] { KSPConstants.OP_STAT_ILK_GIRIS, KSPConstants.OP_STAT_ONAY });
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
}