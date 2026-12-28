package tr.com.mkk.ksp.bankrupt.presentation.aurora;

import java.util.List;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
import tr.com.mkk.ksp.bankrupt.internal.BankruptUtil;
import tr.com.mkk.ksp.bankrupt.orm.Tasfiye;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * TS12 Tasfiye kaldırma giriş ekranına hizmet veren class
 */

public class TS12AU extends AuroraScreenUI {

	/**
	 * AURORA_SERVICE_NAME : MKK_TS12_GET_ENTRY {@link http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11044071}
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TS12_GET_ENTRY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TS12_GET_ENTRY)
 public static CSBag getEntry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// Ekrandan yatırımcı sicil no alınır.
			String inRegNoOid = inBag.get("INV_REG_NO_OID").toString();
			// Tasfiye tablosundan ilgili kayıtları yatırımcı sicil no ya göre dönen sorgu
			List<?> tasfiyeList = BankruptUtil.getTasfiye(inRegNoOid, "TS", "ON", "A");

			if (tasfiyeList.size() == 0) {
				ExceptionHandler.throwCSException("Girilen sicile ait tasfiye yoktur.");
			}

			Tasfiye tasfiye = (Tasfiye) tasfiyeList.get(0);
			outBag.put("KARAR_TARIHI", MKKDateTimeUtil.formatAsMKKDate(tasfiye.getKararTarihi()));
			outBag.put("KARAR_NO", tasfiye.getKararNumarasi());
			outBag.put("BILDIREN_KURUM", tasfiye.getBildirenKurum());
			outBag.put("ACIKLAMA", tasfiye.getAciklama());

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * AURORA_SERVICE_NAME : MKK_TS12_ADD_NEW_ENTRY MESAJ_FONKSIYONU : TS12_ADD_NEW_ENTRY
	 * 
	 * @param inBag TS12.ebml ekranından gelen data bag
	 * @return outBag TS12.ebml ekranına data sunan bag
	 * @exception CSException hata {@link http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11044071}
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TS12_ADD_NEW_ENTRY)
 public static CSBag addNewEntry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sp = new SP();
		try {

			SP msp = createMessage(inBag, BankruptConstants.TS_MESSAGE_TYPE, BankruptConstants.PURPOSE_TS12_ADD_NEW_ENTRY);
			sp.putAll(msp);
			String invRegNoOid = inBag.get("INV_REG_NO_OID").toString();

			sp.put("KARAR_TARIHI", inBag.get("KARAR_TARIHI").toString());
			sp.put("KARAR_NO", inBag.get("KARAR_NO").toString());
			sp.put("BILDIREN_KURUM", inBag.get("BILDIREN_KURUM").toString());
			sp.put("ACIKLAMA", inBag.get("ACIKLAMA").toString());
			sp.put("INV_REG_NO_OID", invRegNoOid);
			sp.setServiceName(MksServiceEnum.TS12_ADD_NEW_ENTRY);
			sp = ServiceExecuter.execute(sp);

			if (askForPrivilage(inBag, BankruptConstants.TS_MESSAGE_TYPE, BankruptConstants.PURPOSE_TS14_APPROVE_TASFIYE_KALDIRMA_GIRIS, false).existsKey("AUTH_ID_OID")) {

				sp.setServiceName(MksServiceEnum.TS14_TASFIYE_PROCESS);
				sp.put("TASFIYE_OID", sp.get("TASFIYE_OID").toString());
				sp.put("PROCESS_TYPE", "ON");
				sp.put("TASFIYE_TYPE", "TK");
				sp.put("REG_NO", inBag.get("REG_NO").toString());
				sp.put("AD_SOYAD_UNVAN", inBag.get("AD_SOYAD_UNVAN").toString());
				sp.put("ORDER_INDEX", 0);
				ServiceExecuter.execute(sp);
			}

			createScreenMessage(outBag, "İşleminiz " + sp.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
