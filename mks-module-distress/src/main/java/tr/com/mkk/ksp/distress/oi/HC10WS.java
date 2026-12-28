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
public class HC10WS {
	/**
	 * <b>Servis adi: </b>OI_HC_NEW_DISTRESS <br>
	 * <b>Amac: </b>Online Entegrasyon kanalından haciz koyma işlemi için kullanılacaktır. <br>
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
	@MksService(serviceName = MksServiceEnum.OI_HC_NEW_DISTRESS)
	public SP newDistress(SP spIn) throws KSPException {
		try {
			if (spIn.getAsString("TABLE", 0, "MKK_HC_ARACI_KURUM").equals(""))
				spIn.put("TABLE", 0, "IS_EMPTY", true);
			else
				spIn.put("TABLE", 0, "IS_EMPTY", false);

			String fileNo = spIn.getAsString("DIST_RMV_FILE_NO");
			String notifyAgency = spIn.getAsString("DIST_RMV_EXEC_OFFICE");
			String order = spIn.getAsString("MKK_HC_KARAR");
			String distInvsRegNo = spIn.getAsString("REG_NO");
			String creditAmount = spIn.getAsString("MKK_HC_ALACAK_MIKTARI");
			String description = spIn.getAsString("MKK_HC_ACIKLAMA");
			String param3Prefix = distInvsRegNo + "_" + fileNo + "_" + notifyAgency + "_" + order + "_" + description + "_" + creditAmount;

			int rowCount = spIn.getSize("TABLE");
			for (int index = 0; index < rowCount; index++) {
				spIn.put("TABLE", index, "MKK_HC_DOSYA_NUMARASI", fileNo);
				spIn.put("TABLE", index, "MKK_HC_ICRA_DAIRESI", notifyAgency);
				spIn.put("TABLE", index, "MKK_HC_KARAR", order);
				spIn.put("TABLE", index, "MKK_HC_YATIRIMCI_SICIL", distInvsRegNo);
				spIn.put("TABLE", index, "MKK_HC_ALACAK_MIKTARI", creditAmount);
				spIn.put("TABLE", index, "MKK_HC_ACIKLAMA", description);
				spIn.put("TABLE", index, "PARAM3", param3Prefix + "_" + spIn.getAsString("TABLE", index, "MKK_HC_YATIRIMCI_HESAP") + "_"
						+ spIn.getAsString("TABLE", index, "MKK_HC_YATIRIMCI_ALT_HESAP")
						+ "_" + spIn.getAsString("TABLE", index, "MKK_HC_MIC") + "_" + spIn.getAsString("TABLE", index, "MKK_HC_ISIN") + "_"
						+ spIn.getAsString("TABLE", index, "MKK_HC_EK_TANIM"));
			}

			spIn.setServiceName(MksServiceEnum.MKK_HC10_PROCESS_CSV);// Service Name
			SP spOut = ServiceExecuter.execute(spIn);

			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}