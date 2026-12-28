package tr.com.mkk.ksp.instruction.oi;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;

@Component(name = MksComponent.Instruction)
public class RP013WS {

	/**
	 * <b>Servis adi: </b>OI_CREATE_BALANCE_REPORT <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile bakiye raporu almak için kullanılacaktır. <br>
	 * <b>Input: </b> MESSAGE_OID,SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX,MEMBER_ID <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_CREATE_BALANCE_REPORT)
	public SP createBalanceReport(SP spIn) throws KSPException {
		try {

			spIn.setServiceName(MksServiceEnum.SERVICE_COMMON_CREATE_REPORT);
			MKKDateTime dt = new MKKDateTime(spIn.getAsString("TARIH"));
			if (MKKDateTimeUtil.isBeforeDate(dt, new MKKDateTime(true))) {
				spIn.put("REPORT_NAME", InstructionConstants.REPORT_NAME_RP166);
			}
			
			spIn.put("MBR_ID", spIn.get("SENDER_MEMBER").toString());
			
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