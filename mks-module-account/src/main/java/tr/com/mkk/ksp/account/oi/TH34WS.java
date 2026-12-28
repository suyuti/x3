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
public class TH34WS {

	/**
	 * <b>Servis adi: </b>OI_UPDATE_ADDRESS <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile yatırımcı adresi güncellemek için kullanılacaktır. <br>
	 * <b>Input: </b> MESSAGE_OID,SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX,MBR_ID,MKK_SICIL_NO,ADRES_IRTIBAT_ADRES_TURU, ADRES_IRTIBAT_TEL_N0,
	 * ADRES_IRTIBAT_CEP_NO,ADRES_IRTIBAT_FAX_N0, ADRES_IRTIBAT_EMAIL1,ADRES_IRTIBAT_WEB, ADRES_IRTIBAT_SEMT,ADRES_IRTIBAT_MAHALLE,ADRES_IRTIBAT_ADRES1, ADRES_IRTIBAT_ADRES2,
	 * ADRES_IRTIBAT_ADRES3,ADRES_IRTIBAT_ULKE,ADRES_IRTIBAT_YABANCI_IL, ADRES_IRTIBAT_YABANCI_BOLGE, ADRES_IRTIBAT_POSTA_KODU,ADRES_IRTIBAT_IL,ADRES_IRTIBAT_ILCE <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_UPDATE_ADDRESS)
	public SP updateAddress(SP spIn) throws KSPException {
		try {
			spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ADDRESS);
			SP spOut = ServiceExecuter.execute(spIn);

			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}