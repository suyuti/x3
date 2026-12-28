package tr.com.mkk.ksp.bankrupt.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

public class TS10AU extends AuroraScreenUI {

	/**
	 * Tasfiye Giriş İşlemini Yapar. MKK_BANKRUPT_TS10_ENTRY
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BANKRUPT_TS10_ENTRY)
 public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP inSp = new SP();
		try {

			inSp = inSp.putAll(createMessage(inBag, BankruptConstants.TS_MESSAGE_TYPE, BankruptConstants.PURPOSE_TS10_ENTRY));

			inSp.setServiceName(MksServiceEnum.BANKRUPT_TS10_CREATE);

			inSp.put(BankruptConstants.SICILNO, inBag.get(BankruptConstants.SICILNO).toString());
			inSp.put(BankruptConstants.REG_NO_OID, inBag.get(BankruptConstants.REG_NO_OID).toString());
			inSp.put(BankruptConstants.ADSOYAD, inBag.get(BankruptConstants.ADSOYAD).toString());
			inSp.put(BankruptConstants.KARARTARIHI, inBag.get(BankruptConstants.KARARTARIHI).toString());
			inSp.put(BankruptConstants.KARARNO, inBag.get(BankruptConstants.KARARNO).toString());
			inSp.put(BankruptConstants.BILDIREN, inBag.get(BankruptConstants.BILDIREN).toString());
			inSp.put(BankruptConstants.ACIKLAMA, inBag.get(BankruptConstants.ACIKLAMA).toString());
			inSp.put(BankruptConstants.UYEKODU, CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());

			SP outSp = ServiceExecuter.execute(inSp);

			// Referans numarası dönebiliyorsa,işlem başarılı demektir.
			if (outSp.existsKey(BankruptConstants.REF_NO)) {
				createScreenMessage(outBag, "İşleminiz " + inSp.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir.");
			}

			// Eğer onay yetkisi varsa işlem onaylanır Yetki kontrolü yapılıyor
			if (askForPrivilage(inBag, BankruptConstants.TS_MESSAGE_TYPE, BankruptConstants.PURPOSE_TS14_APPROVE_TASFIYE_GIRIS, false).existsKey("AUTH_ID_OID")) {
				inSp.setServiceName(MksServiceEnum.TS14_TASFIYE_PROCESS);
				inSp.put("TASFIYE_OID", outSp.get("TASFIYE_OID").toString());
				inSp.put("PROCESS_TYPE", BankruptConstants.ISLEMTIPI_ON);
				inSp.put("TASFIYE_TYPE", BankruptConstants.TASFIYETIPI_TS);
				inSp.put("REG_NO", inSp.getAsString(BankruptConstants.SICILNO));
				inSp.put("ORDER_INDEX", 0);
				inSp.put("INV_REG_NO_OID", inSp.getAsString(BankruptConstants.REG_NO_OID));
				inSp.put("AD_SOYAD_UNVAN", inSp.getAsString(BankruptConstants.ADSOYAD));

				ServiceExecuter.execute(inSp);
			}
			// Bildirim İşlemi Yapılır

			makeNotification(inSp, "1", true);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
