package tr.com.mkk.ksp.securities.kap;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Securities)
public class KAPTMWS {

	@MksService(serviceName = MksServiceEnum.KAP4_TM_WS_HANDLER)
	public SP dispatcher(SP spIn) throws KSPException {
		try {
			boolean isCancelProcess = KSPConstants.EVET.equals(spIn.getAsStringNotFound(KSPConstants.KAP_GENERAL_FIELD_CANCEL_FLAG));
			
			if(isCancelProcess || KAPTMMapper.isIncompleteSaleProcess(spIn))
				spIn.setServiceName(MksServiceEnum.KAP4_SECURITIES_CANCEL_ISIN);
			else
				spIn.setServiceName(MksServiceEnum.KAP4_SECURITIES_SAVE_OR_UPDATE_ISIN);
				
			ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}