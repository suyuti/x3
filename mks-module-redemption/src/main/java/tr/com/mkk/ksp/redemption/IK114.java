package tr.com.mkk.ksp.redemption;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;

@Component(name = MksComponent.Redemption)
public class IK114 {
	IK114(){
		super();
	}
	@MksService(serviceName = MksServiceEnum.IK114_PROCESS_PAYMENT_DETAIL_VIEW)
	public static SP processPaymentDetailView(SP spin) throws KSPException {
		return IK14.processOdemeDetayGoster(spin);
	}
	
	@MksService(serviceName = MksServiceEnum.IK114_PROCESS_SEND_APPROVE)
	public static SP processSendApprove(SP spin) throws KSPException {
		return IK14.processIK14OnayaGonder(spin);
	}
	
	@MksService(serviceName = MksServiceEnum.IK114_PROCESS_APPROVE)
	public static SP processApprove(SP spin) throws KSPException {
		return IK14.processIK14Onay(spin);
	}
	
	@MksService(serviceName = MksServiceEnum.IK114_PROCESS_EDIT)
	public static SP processEdit(SP spin) throws KSPException {
		return IK14.processIK14Duzeltme(spin);
	}
}
