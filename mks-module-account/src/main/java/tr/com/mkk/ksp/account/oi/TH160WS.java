package tr.com.mkk.ksp.account.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_KONU_H;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_KONU_A;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_KONU_D;

import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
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
public class TH160WS {

	/**
	 * <b>Servis adi: </b>OI_DEFINE_PROXY <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile vekil atamak için kullanılacaktır. <br>
	 * <b>Input: </b> SENDER_REFERENCE,SENDER,SENDER_MEMBER, TYPE,PURPOSE ORDER_INDEX,PROXY_SICIL_NO, PROXY_UYE, PROXY_HESAP_NO, PROXY_AD, PROXY_SOYAD, PROXY_KONU_H (Account Opening), PROXY_KONU_A
	 * (Trade), PROXY_KONU_D (Other) PROXY_BAS_TARIH ,PROXY_BIT_TARIH,PROXY_ACIKLAMA, <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_DEFINE_PROXY)
	public SP defineProxy(SP spIn) throws KSPException {
		try {
			spIn.put("PROCESS", AccountConstants.PROCESS_PROXY_NEW);
			spIn.put("PURPOSE", AccountConstants.PURPOSE_NEW_TH160_REQUEST);
			spIn.setServiceName(MksServiceEnum.NEW_UPDATE_TH160);

			if (!spIn.get("PROXY_BIT_TARIH").toString().equals("")
					&& (!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(spIn.get("PROXY_BAS_TARIH").toString()), MKKDateTimeUtil.addDays(new MKKDateTime(spIn.get("PROXY_BIT_TARIH").toString()), 1)))) {
				throw new KSPException(ErrorConstants.OI22_errorCode, "Başlangıç tarihi bitiş tarihinden küçük olmalıdır.");
			}
			
			checkProxy(spIn);

			SP spOut = ServiceExecuter.execute(spIn);

			try {
				spIn.put("PROCESS", AccountConstants.PROCESS_PROXY_CONFIRM_NEW);
				spIn.put("PURPOSE", AccountConstants.PURPOSE_CONFIRM_TH162_REQUEST);
				spIn.put("OP_TYPE", AccountConstants.PROXY_OPTYPE_GIRIS);
				spIn.put("PROXY_REQ_OID", spOut.getAsString("PROXY_REQ_OID"));
				spIn.setServiceName(MksServiceEnum.CONFIRM_CANCEL_TH162);
				ServiceExecuter.execute(spIn);
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}

			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>OI_UPDATE_PROXY <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile vekil güncellemek için kullanılacaktır. <br>
	 * <b>Input: </b> SENDER_REFERENCE,SENDER,SENDER_MEMBER, TYPE,PURPOSE ORDER_INDEX,PROXY_SICIL_NO, PROXY_UYE, PROXY_HESAP_NO, PROXY_AD, PROXY_SOYAD, PROXY_KONU_H (Account Opening), PROXY_KONU_A
	 * (Trade), PROXY_KONU_D (Other) PROXY_BAS_TARIH ,PROXY_BIT_TARIH,PROXY_ACIKLAMA, <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_UPDATE_PROXY)
	public SP updateProxy(SP spIn) throws KSPException {
		try {
			spIn.put("PROCESS", AccountConstants.PROCESS_PROXY_UPDATE);
			spIn.put("PURPOSE", AccountConstants.PURPOSE_UPDATE_TH160_REQUEST);

			spIn.setServiceName(MksServiceEnum.NEW_UPDATE_TH160);
			
			checkProxy(spIn);

			SP spOut = ServiceExecuter.execute(spIn);

			try {
				spIn.put("PROCESS", AccountConstants.PROCESS_PROXY_CONFIRM_UPDATE);
				spIn.put("PURPOSE", AccountConstants.PURPOSE_CONFIRM_TH162_REQUEST);
				spIn.put("OP_TYPE", AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS);
				spIn.put("PROXY_REQ_OID", spOut.getAsString("PROXY_REQ_OID"));
				spIn.setServiceName(MksServiceEnum.CONFIRM_CANCEL_TH162);
				ServiceExecuter.execute(spIn);
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}

			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>OI_DELETE_PROXY <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile vekil girişi silmek için kullanılacaktır. <br>
	 * <b>Input: </b> SENDER_REFERENCE,SENDER,SENDER_MEMBER, TYPE,PURPOSE ORDER_INDEX,PROXY_SICIL_NO, PROXY_UYE, PROXY_HESAP_NO, PROXY_AD, PROXY_SOYAD, PROXY_KONU_H (Account Opening), PROXY_KONU_A
	 * (Trade), PROXY_KONU_D (Other) PROXY_BAS_TARIH ,PROXY_BIT_TARIH,PROXY_ACIKLAMA, <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_DELETE_PROXY)
	public SP deleteProxy(SP spIn) throws KSPException {
		try {
			spIn.put("PROCESS", AccountConstants.PROCESS_PROXY_DELETE);
			spIn.put("PURPOSE", AccountConstants.PURPOSE_DELETE_TH160_REQUEST);
			spIn.setServiceName(MksServiceEnum.DELETE_TH160);

			SP spOut = ServiceExecuter.execute(spIn);
			try {
				spIn.put("PROCESS", AccountConstants.PROCESS_PROXY_CONFIRM_DELETE);
				spIn.put("PURPOSE", AccountConstants.PURPOSE_CONFIRM_TH162_REQUEST);
				spIn.put("OP_TYPE", AccountConstants.PROXY_OPTYPE_SILME_GIRIS);
				spIn.put("PROXY_REQ_OID", spOut.getAsString("PROXY_REQ_OID"));
				spIn.setServiceName(MksServiceEnum.CONFIRM_CANCEL_TH162);
				ServiceExecuter.execute(spIn);
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	/**
	 * Vekalet konusunu kontrol eder. Hiç seçilmemişse hata atar.
	 * @param spIn
	 * @throws KSPException
	 */
	private void checkProxy(SP spIn) throws KSPException {
		if (spIn.getAsString(PARAM_KEY_PROXY_KONU_H).equals("0")
				&& spIn.getAsString(PARAM_KEY_PROXY_KONU_A).equals("0")
				&& spIn.getAsString(PARAM_KEY_PROXY_KONU_D).equals("0")) {
			throw new KSPException(ErrorConstants.OI24_errorCode, "En az bir vekalet konusu seçilmelidir.");
		}
	}

}