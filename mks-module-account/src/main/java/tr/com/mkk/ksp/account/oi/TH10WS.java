package tr.com.mkk.ksp.account.oi;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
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

@Component(name = MksComponent.Account)
public class TH10WS {

	/**
	 * <b>Servis adi: </b>OI_OPEN_ACCOUNT <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile hesap açmak için kullanılacaktır. <br>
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
	@MksService(serviceName = MksServiceEnum.OI_OPEN_ACCOUNT)
	public SP openAccount(SP spIn) throws KSPException {
		try {
			spIn.setServiceName(MksServiceEnum.ACCOUNT_OPEN_ACC);
			spIn.put("REGISTERED_BEARED_ACC", KSPConstants.HESAP_TIPI_NAMA);
			if (!spIn.existsKey("VOB"))
				spIn.put("VOB", KSPConstants.HAYIR);

			SP spOut = ServiceExecuter.execute(spIn);

			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>OI_VALIDATE_ACCOUNT <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile hesap doğrulamak için kullanılacaktır. <br>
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
	@MksService(serviceName = MksServiceEnum.OI_VALIDATE_ACCOUNT)
	public SP validateAccount(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			spIn.put("MSG_TYPE", spIn.getAsString("TYPE"));
			spIn.put("MSG_FUNCTION", spIn.getAsString("PURPOSE"));
			spIn.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			ServiceExecuter.execute(spIn);

			spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			SP spInvestors = ServiceExecuter.execute(spIn);

			String taxNo = spIn.existsKey("TAX_NO") ? spIn.getAsString("TAX_NO") : null;
			String mernis = spIn.existsKey("MERNIS") ? spIn.getAsString("MERNIS") : null;
			for (int i = 0; i < spInvestors.getSize("LIST"); i++) {
				if ((null != mernis && mernis.equals(spInvestors.getAsString("LIST", i, "MERNIS")))
				        || (null != taxNo && taxNo.equals(spInvestors.getAsString("LIST", i, "TAX_NO")))) {

					// Add registryNo to returnList
					spOut.put("INVESTOR_LIST", i, "REG_NO", spInvestors.getAsString("LIST", i, "REG_NO"));
				}
			}

			if (spOut.getSize("INVESTOR_LIST") == 0)
				throw new KSPException(ErrorConstants.US49_errorCode, "Gönderilen Hesap ve Kimlik bilgileri uyumsuzdur");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

}