package tr.com.mkk.ksp.core.bean;

import javax.ejb.Remote;

import tr.com.mkk.ksp.common.base.SP;

/**
 * Typical remote interface for KSPBatchBean.
 * 
 * @author memek
 */
@Remote
public interface DefaultRemote {

	public SP executeRequireNewTx(SP spin);

	public SP executeInQueue(SP spin);

	public SP executeInQueueNewTx(SP spin);
}