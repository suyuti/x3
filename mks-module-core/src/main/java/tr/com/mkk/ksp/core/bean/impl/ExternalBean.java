package tr.com.mkk.ksp.core.bean.impl;

import javax.annotation.Resource;
import javax.ejb.Remote;
import javax.ejb.SessionContext;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.bean.ExternalBeanRemote;

/**
 * Implementation of the generic session bean, used in KSP service executing mechanism.
 * 
 * @author merden
 */
@Stateless(mappedName = "ExternalBean", name = "ExternalBean")
@Remote({ ExternalBeanRemote.class })
@TransactionManagement(TransactionManagementType.CONTAINER)
public class ExternalBean extends DefaultBean {

	/**
	 * Session context is used to control transactional attributes on session beans.
	 */
	@Resource
	private SessionContext context;

	/**
	 * Executes the provided service in a new transaction space.
	 * 
	 * @param spin
	 * @return
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	public SP executeRequireNewTx(SP spin) {
		return executeSP(spin, context);
	}

	/**
	 * Executes the provided service in existing transaction space.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public SP executeInQueue(SP spin) {
		return executeSPInQueue(spin, context);
	}

	/**
	 * Executes the provided service in existing transaction space.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	public SP executeInQueueNewTx(SP spin) {
		return executeSPInQueue(spin, context);
	}
}