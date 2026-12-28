package tr.com.mkk.ksp.account.oi;

import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Account)
public class TH12WS {

	/**
	 * <b>Servis adi: </b>OI_UPDATE_ACCOUNT <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile hesap güncellemek için kullanılacaktır. <br>
	 * <b>Input: </b> SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX,MEMBER_ID,ACC_NO, MERNIS,TAX_NO <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_UPDATE_ACCOUNT)
	public SP updateAccount(SP spIn) throws KSPException {
		try {
			spIn.put("ONLINE_INTEGRATION", "1");
			spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ACC);
			SP spOut = ServiceExecuter.execute(spIn);

			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}