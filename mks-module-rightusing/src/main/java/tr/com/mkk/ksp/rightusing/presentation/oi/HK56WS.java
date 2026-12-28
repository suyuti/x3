package tr.com.mkk.ksp.rightusing.presentation.oi;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.RightUsing)
public class HK56WS {

	@OnlineService
	@MksService(serviceName = MksServiceEnum.HK56_OI_DEFINE_GROSS_DIVIDEND_REQUEST)
	public SP processMesssage(SP spIn) throws KSPException {

		try {
			spIn.setServiceName(MksServiceEnum.SERVICE_HK56_NEW_GROSS_DIVIDEND_REQUEST);
			boolean reprFlag = StringUtils.equals(KSPConstants.AKTIF, spIn.getAsString("REPR_FLAG")) ? true : false;
			spIn.put("REPR_FLAG", reprFlag);
			SP returnSP = ServiceExecuter.execute(spIn);
			return returnSP;
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
		}
		return null;
	}

	@OnlineService
	@MksService(serviceName = MksServiceEnum.HK56_OI_CANCEL_GROSS_DIVIDEND_REQUEST)
	public SP processCancelMesssage(SP spIn) throws KSPException {

		try {
			spIn.put("OP_STAT", KSPConstants.BRUT_TEMETTU_IPTAL);
			spIn.setServiceName(MksServiceEnum.SERVICE_HK56_UPDATE_GROSS_DIVIDEND_REQUEST_STAT);
			SP returnSP = ServiceExecuter.execute(spIn);
			return returnSP;
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
		}
		return null;
	}
}