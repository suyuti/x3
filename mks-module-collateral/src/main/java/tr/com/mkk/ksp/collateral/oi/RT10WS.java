package tr.com.mkk.ksp.collateral.oi;

import tr.com.mkk.ksp.collateral.RT10;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Collateral)
public class RT10WS {
	/**
	 * <b>Servis adi: </b>OI_ENTER_EXIT_PL <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile rehin işlemi için kullanılacaktır. <br>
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
	@MksService(serviceName = MksServiceEnum.OI_ENTER_EXIT_PL)
	public SP newPlEntry(SP spIn) throws KSPException {
		try {

			SP tempSp;
			SP msgRelParam = new SP();
			msgRelParam.put("MKK_RT_FROM_MBR_CODE", spIn.getAsString("MKK_RT_FROM_MBR_CODE"));// Gönderen
																								// Üye
																								// Kodu
			msgRelParam.put("MKK_RT_VALOR_DATE", spIn.getAsString("MKK_RT_VALOR_DATE"));// Valör
																						// Tarihi
			msgRelParam.put("MKK_RT_TO_MBR_CODE", spIn.getAsString("MKK_RT_TO_MBR_CODE"));// Saklamacı
																							// Üye
																							// Kodu
			msgRelParam.put("MKK_RT_FROM_ACCOUNT", spIn.getAsString("MKK_RT_FROM_ACCOUNT"));// gonderen
																							// hesap
			msgRelParam.put("MKK_RT_TO_ACCOUNT", spIn.getAsString("MKK_RT_TO_ACCOUNT"));// alacakli
																						// Hesabı
			msgRelParam.put("MKK_RT_TO_SUBACCOUNT", spIn.getAsString("MKK_RT_TO_SUBACCOUNT"));// Saklama
																								// Alt
																								// Hesabı
			msgRelParam.put("MKK_RT_REF", spIn.getAsString("MKK_RT_REF"));// RT
																			// Referansı
			msgRelParam.put("MKK_RT_SENDER", spIn.getAsString("SENDER"));// Gönderen
																			// Kullanıcı
			msgRelParam.put("MKK_RT_SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));// Gönderen
																						// Üye

			tempSp = RT10.orderFreeCheck(msgRelParam);
			spIn.putAll(tempSp);
			spIn.put("MKK_RT_MSG_ID_OID", spIn.get("MESSAGE_OID").toString());
			spIn.put("MKK_RT_MSG_FUNCTION_OID", spIn.getAsString("MSG_FUNCTION_OID"));
			spIn.put("MKK_RT_MSG_ID", spIn.get("MESSAGE_ID").toString());
			spIn.put("MKK_RT_TYPE", spIn.getAsString("TYPE"));
			spIn.put("MKK_RT_PURPOSE", spIn.getAsString("PURPOSE"));
			spIn.put("MKK_RT_SENDER", spIn.getAsString("SENDER"));// Gönderen
																	// Kullanıcı
			spIn.put("MKK_RT_SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));// Gönderen
																				// Üye
			spIn.put("MKK_RT_ORDER_NO", spIn.getAsString("ORDER_INDEX"));// Gönderen
																			// Üye

			spIn.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_ENTRY);// Service Name
			SP spOut = ServiceExecuter.execute(spIn);

			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}
