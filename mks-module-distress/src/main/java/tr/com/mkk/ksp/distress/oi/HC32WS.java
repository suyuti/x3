package tr.com.mkk.ksp.distress.oi;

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
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INPUT_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;

import org.apache.commons.lang3.StringUtils;

@Component(name = MksComponent.Distress)
public class HC32WS {
	/**
	 * <b>Servis adi: </b>OI_HC_PROCESS_CONFORMITY <br>
	 * <b>Amac: </b>Online Haciz Mutabık yada Değil<br>
	 * <b>Input: </b>PROCESS_TYPE,CONFORM_YES,CONFORM_NO<br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * 
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_HC_PROCESS_CONFORMITY)
	public SP processConformity(SP spIn) throws KSPException {

		String purpose = "";
		spIn.put("FROM_OI", true);

		try {
			SP temp = new SP();
			temp.putAll(spIn);
			temp.put("TYPE", KSPConstants.HACIZ_ISLEMLERI);
			
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
			
			for (int i = 0; i < spIn.getSize(PARAM_KEY_INPUT_TABLE); i++) {
				
				String memberCode = spIn.existsKey(PARAM_KEY_INPUT_TABLE, i, PARAM_KEY_MEMBER_CODE)
						? spIn.getAsString(PARAM_KEY_INPUT_TABLE, i, PARAM_KEY_MEMBER_CODE)
						: "";

				if (!StringUtils.equals(senderMember, memberCode)) {
					throw new KSPException(ErrorConstants.HC072_errorCode,
							"MemberCode ve senderMember alanında gönderilen üye kodu değeri aynı olmalıdır.");
				}

				if (spIn.get("INPUT_TABLE", i, "PROCESS_TYPE").toString().equals(KSPConstants.EVET)) {
					temp.setServiceName(MksServiceEnum.DISTRESS_ONLINE_CONFORMITY_YES_HC32);
					purpose = DistressConstants.HC32_MG_PURPOSE;
					temp.put("PURPOSE", purpose);

				}
				else {
					temp.setServiceName(MksServiceEnum.DISTRESS_ONLINE_CONFORMITY_NO_HC32);
					purpose = DistressConstants.HC32_MR_PURPOSE;
					temp.put("PURPOSE", purpose);

				}
				temp.put("REFNO", spIn.existsKey("INPUT_TABLE", i, "REFERENCE_NO") ? spIn.getAsString("INPUT_TABLE", i, "REFERENCE_NO") : "");
				temp.put("ISLEM_TARIHI", spIn.existsKey("INPUT_TABLE", i, "PROCESS_DATE") ? spIn.getAsString("INPUT_TABLE", i, "PROCESS_DATE") : "");
				temp.put("HESAP_NO", spIn.existsKey("INPUT_TABLE", i, "ACCOUNT_NO") ? spIn.getAsString("INPUT_TABLE", i, "ACCOUNT_NO") : "");
				temp.put("UYE_KODU", spIn.existsKey("INPUT_TABLE", i, "MEMBER_CODE") ? spIn.getAsString("INPUT_TABLE", i, "MEMBER_CODE") : "");

				ServiceExecuter.execute(temp);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>OI_HC_LOAD_CONFORMITY <br>
	 * <b>Amac: </b>Online Entegrasyon Haciz Sorgulama <br>
	 * <b>Input: </b>SICIL_NO, UYE_KODU, HESAP_NO, OP_STAT, ISLEM_TARIHI<br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * 
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_HC_LOAD_CONFORMITY)
	public SP loadConformity(SP spIn) throws KSPException {
		SP tmp = new SP();
		try {
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
			
			String memberCode = spIn.existsKey(PARAM_KEY_MEMBER_CODE) ? spIn.getAsString(PARAM_KEY_MEMBER_CODE) : "";

			if (!StringUtils.equals(senderMember, memberCode)) {
				throw new KSPException(ErrorConstants.HC072_errorCode,
						"MemberCode ve senderMember alanında gönderilen üye kodu değeri aynı olmalıdır.");
			}

			tmp.setServiceName(MksServiceEnum.OI_DISTRESS_ONLINE_CONFORMITY_LIST);
			tmp.put("SICIL_NO", (spIn.existsKey("REGISTRY_NUMBER") ? spIn.getAsString("REGISTRY_NUMBER") : ""));
			tmp.put("UYE_KODU", (spIn.existsKey("MEMBER_CODE") ? spIn.getAsString("MEMBER_CODE") : ""));
			tmp.put("HESAP_NO", (spIn.existsKey("ACCOUNT_NO") ? spIn.getAsString("ACCOUNT_NO") : ""));
			tmp.put("ISLEM_TARIHI", (spIn.existsKey("PROCESS_DATE") ? spIn.getAsString("PROCESS_DATE") : ""));
			tmp.put("REFERENCE_NO", (spIn.existsKey("REFERENCE_NO") ? spIn.getAsString("REFERENCE_NO") : ""));
			tmp.put("OP_STAT", (spIn.existsKey("OP_STAT") ? spIn.getAsString("OP_STAT") : ""));
			tmp = ServiceExecuter.execute(tmp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return tmp;
	}
}