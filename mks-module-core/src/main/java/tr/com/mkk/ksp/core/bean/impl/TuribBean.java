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
import tr.com.mkk.ksp.core.bean.TuribBeanRemote;

@Stateless(mappedName = "TuribBean", name = "TuribBean")
@Remote({ TuribBeanRemote.class })
@TransactionManagement(TransactionManagementType.CONTAINER)
public class TuribBean extends DefaultBean {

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