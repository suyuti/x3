package tr.com.mkk.ksp.instruction.oi;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;

@Component(name = MksComponent.Instruction)
public class RP011WS {

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_CREATE_RP011_REPORT)
	public SP createRp011ReportForOi(SP spIn) throws KSPException {
		try {

			spIn.setServiceName(MksServiceEnum.SERVICE_COMMON_CREATE_REPORT);
			
			spIn.put("TARIH", new MKKDateTime(true).toDateString());
			spIn.put("MBR_ID", spIn.get("SENDER_MEMBER").toString());
			spIn.put("MBR_ID2", spIn.get("SENDER_MEMBER").toString());
			
			ServiceExecuter.executeInNewTx(spIn);
			SP spOut = new SP();
			spOut.put("MESSAGE_OID", spIn.get("MESSAGE_OID").toString());
			spOut.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			spOut = ServiceExecuter.execute(spOut);
			ErrorCode er = new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode);
			spOut.put("RESULT", er.getErrorCode());
			spOut.put("RESULT_DESC", er.getErrorDesc());

			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}