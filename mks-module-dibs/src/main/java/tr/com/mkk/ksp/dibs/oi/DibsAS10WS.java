package tr.com.mkk.ksp.dibs.oi;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;

@Component(name = MksComponent.Dibs)
public class DibsAS10WS {

	/**
	 * <b>Servis adi: </b>OI_DIBS_CREATE_TRADE <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile dibs alım satım işlemi yapılır . <br>
	 * <b>Input: </b> MESSAGE_OID,SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX,MEMBER_ID,ACC_NO,IBAN,ACC_OPEN_REASON_CODE, ACC_PROCESS_STATUS,ACC_CLASS, REGISTERED_BEARED_ACC,
	 * CUSTD_MEMBER_ID,PORTFOLIO_CODE INVESTMENT_FUND_MEMBER_CODE, TRUST_COMPANY_MEMBER_CODE, ACC_JOINT_TYPE, ACC_PARTNERSHIP_TYPE, YATIRIMCI_BLOKAJ, VOB <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_DIBS_CREATE_TRADE)
	public SP createTrade(SP spIn) throws KSPException {
		try {
			spIn.put("PURPOSE", DIBSConstants.MSG_FUNCTION_AS10_FORM);
			spIn.setServiceName(MksServiceEnum.DIBS_AS10_PROCESS_ONEITEM);
			spIn.put("OPER_DATE", new MKKDateTime(true).toDateString());
			SP spOut = ServiceExecuter.execute(spIn);
			return spOut;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}