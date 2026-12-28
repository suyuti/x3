package tr.com.mkk.ksp.distress.oi;


import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Distress)
public class HC12WS {
	/**
	 * <b>Servis adi: </b>OI_HC_REMOVE_DISTRESS <br>
	 * <b>Amac: </b>Online Entegrasyon kanalından haciz koyma kaldırma için kullanılacaktır. <br>
	 * <b>Input: </b> MESSAGE_OID,SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX,... <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_HC_REMOVE_DISTRESS)
	public SP removeDistress(SP spIn) throws KSPException {
		try {
			spIn.put("MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
			spIn.put("MBR_USER_CODE", spIn.getAsString("SENDER"));

			String removeFileNo = spIn.getAsString("DIST_RMV_FILE_NO");
			String removeExecOffice = spIn.getAsString("DIST_RMV_EXEC_OFFICE");
			String registryNo = spIn.getAsString("REG_NO");
			String explanation = spIn.getAsString("EXPLANATION");
			String creditAmount = spIn.getAsString("MKK_HC_ALACAK_MIKTARI");
			String order = spIn.getAsString("MKK_HC_KARAR");
			String removeReasonFlag = spIn.getAsString("DIST_RMV_REASON_FLAG");
			String taxOffice = spIn.getAsString("TAX_OFFICE");

			int rowCount = spIn.getSize("LIST");
			for (int index = 0; index < rowCount; index++) {
				spIn.put("LIST", index, "MBR_USER_CODE", spIn.getAsString("SENDER"));
				spIn.put("LIST", index, "DIST_RMV_FILE_NO", removeFileNo);
				spIn.put("LIST", index, "DIST_RMV_EXEC_OFFICE", removeExecOffice);
				spIn.put("LIST", index, "REG_NO", registryNo);
				spIn.put("LIST", index, "EXPLANATION", explanation);
				spIn.put("LIST", index, "MKK_HC_ALACAK_MIKTARI", creditAmount);
				spIn.put("LIST", index, "MKK_HC_KARAR", order);
				spIn.put("LIST", index, "DIST_RMV_REASON_FLAG", removeReasonFlag);
				spIn.put("LIST", index, "TAX_OFFICE", taxOffice);
			}

			spIn.setServiceName(MksServiceEnum.DISTRESS_AUTOMATIC_DISTRESS_REMOVAL_HC12HC58);// Service
																							// Name
			SP spOut = ServiceExecuter.execute(spIn);

			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}