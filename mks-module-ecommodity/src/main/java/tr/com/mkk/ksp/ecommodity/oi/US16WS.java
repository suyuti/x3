package tr.com.mkk.ksp.ecommodity.oi;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;

@Component(name = MksComponent.Ecommodity)
public class US16WS {

	/**
	 * <b>Servis adi: </b>OI_ELUS_AMOUNT_PROCESS <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile tutar girmek için kullanılacaktır. <br>
	 * <b>Input: </b> MESSAGE_OID,SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX, <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_AMOUNT_PROCESS)
	public SP newAmountProcess(SP spIn) throws KSPException {
		try {
			USUtil.accessControlAskForPrivilage(spIn.getAsString("SENDER"), spIn.getAsString("TYPE"),
					USConstants.PURPOSE_ELUS_US18_CONFIRM, spIn.getAsString("SENDER_MEMBER"), null);
			spIn.setServiceName(MksServiceEnum.ELUS_AMOUNT_PROCESS);
			SP elusSPOut = ServiceExecuter.execute(spIn);

			spIn.put("OBJID", elusSPOut.getAsString("OBJID"));
			spIn.put("PURPOSE", USConstants.PURPOSE_ELUS_US18_CONFIRM);
			SP returnSP = ServiceExecuter.execute(spIn);

			return returnSP;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}