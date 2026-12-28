package tr.com.mkk.ksp.account.oi;

import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Account)
public class TH13WS {

	/**
	 * <b>Servis adi: </b>OI_DELETE_ACCOUNT <br>
	 * <b>Amac: </b>Web servisleri üzerinden gelen istekler karşılığında ACCOUNT_DELETE_ACC servisini çağıran servis. <br>
	 * <b>Spec: </b>TH13 (http://confluence.mkk.com.tr/pages/viewpage.action?pageId=8127971) <br>
	 * <b>Input: </b>spBag <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>bos SP objesi
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI_DELETE_ACCOUNT)
	public SP deleteAccount(SP spIn) throws KSPException {
		try {
			spIn.setServiceName(MksServiceEnum.ACCOUNT_DELETE_ACC);
			spIn.put("PURPOSE", AccountConstants.PURPOSE_DELETE_ACCOUNT);
			return ServiceExecuter.execute(spIn);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}