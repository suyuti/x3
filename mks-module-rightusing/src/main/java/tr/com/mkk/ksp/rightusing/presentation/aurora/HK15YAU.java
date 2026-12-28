package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;

/**
 * Hak Kullanım Onay EKRANI ile ilgili işlemler yapılır
 */
public class HK15YAU extends AuroraScreenUI {

	/**
	 * Onay ve İptal butonları tıklandığında yapılması gereken işlemleri yapar.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK15Y_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		boolean veriGeldi = false;
		for (int i = 0; i < inBag.getSize("TABLE"); i++)
			if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {
				veriGeldi = true;
				break;
			}

		CSBag outBag = new CSBag();

		if (!veriGeldi) // eger gelen veriler icerisinde islenecek veri yoksa islem yapma
			return outBag;

		SP spIn = new SP();
		int index = 0;

		try {
			String processType = inBag.get("PROCESS_TYPE").toString();
			String opStat = inBag.get("OP_STAT").toString();
			String purpose = "";
			if (processType.equals("1")) {// Onay
				if (RightUsingConstants.GIRIS_ONAY.equals(opStat))
					purpose = RightUsingConstants.PURPOSE_ACCEPT_RU_INFO_ENTRY;
				else if (RightUsingConstants.KABUL_GIRIS.equals(opStat))
					purpose = RightUsingConstants.PURPOSE_APPROVE_RU_INFO;
			}
			else if (processType.equals("2")) // Red
				purpose = RightUsingConstants.PURPOSE_REFUSE_RU_INFO_ENTRY;

			spIn.put("PURPOSE", purpose);
			spIn.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			spIn.put("USERCODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spIn.put("SENDER_MBR_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			SP spMsg = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spMsg);
			spMsg = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			spIn.putAll(spMsg);

			String message = "";
			int count = inBag.getSize("TABLE");
			for (int i = 0; i < count; i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {
					index++;
					spIn.put("ORDER_INDEX", index);
					spIn.put("REF_NO", inBag.get("TABLE", i, "REF_NO").toString());
					spIn.put("RU_DATE", inBag.get("TABLE", i, "RU_DATE").toString());
					spIn.put("TRANSACTION_DATE", inBag.get("TABLE", i, "TRANSACTION_DATE").toString());

					if (inBag.existsBagKey("IS_BEDELLI"))
						spIn.put("IS_BEDELLI", inBag.get("IS_BEDELLI").toString());

					if (inBag.existsBagKey("BEDELLI_LAST_DATE"))
						spIn.put("BEDELLI_LAST_DATE", inBag.get("BEDELLI_LAST_DATE").toString());

					if (inBag.existsBagKey("BEDELLI_LAST_USE_TIME"))
						spIn.put("BEDELLI_LAST_USE_TIME", inBag.get("BEDELLI_LAST_USE_TIME").toString());

					if (processType.equals("1")) // Kabul Giriş ve Kabul Onay
					{
						if (RightUsingConstants.PURPOSE_ACCEPT_RU_INFO_ENTRY.equals(purpose))
							spIn.setServiceName(MksServiceEnum.MKK_HK_15Y_PROCESS_ORDER_ACCEPT);
						else if (RightUsingConstants.PURPOSE_APPROVE_RU_INFO.equals(purpose))
							spIn.setServiceName(MksServiceEnum.MKK_HK_15Y_PROCESS_ORDER_APPROVE);
						SP spOut = ServiceExecuter.executeInNewTx(spIn);
						message = spOut.get("EXIST").toBoolean()
								? "\n" + String.valueOf(i + 1) + " sıradaki işlemde Hak Kullanım yapılan kıymetin imtiyazlı kıymeti mevcuttur!" : "";
					}
					else if (processType.equals("2")) // Red
					{
						if ("".equals(inBag.get("TABLE", i, "REFUSE_REASON").toString()))
							ExceptionHandler.throwCSException("Lütfen red nedeni açıklamasını giriniz!");
						spIn.put("REFUSE_REASON", inBag.get("TABLE", i, "REFUSE_REASON").toString());
						spIn.setServiceName(MksServiceEnum.MKK_HK_15Y_PROCESS_ORDER_REFUSE);
						ServiceExecuter.executeInNewTx(spIn);
					}
				}
			}

			createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"), "İşleminiz " + spIn.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir" + message);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}