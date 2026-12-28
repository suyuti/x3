package tr.com.mkk.ksp.income.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.income.internal.IncomeUtil;

public class GE19AU extends AuroraScreenUI {
	public final static String PURPOSE_BAG_SICIL_VE_HESAP_EKLE = "BAG_SICIL_VE_HESAP_EKLE";
	public final static String PURPOSE_BAG_SICIL_VE_HESAP_SIL = "BAG_SICIL_VE_HESAP_SIL";

	/**
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BAGISIK_SICIL_LISTELE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BAGISIK_SICIL_LISTELE)
 public static CSBag bagSicilList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		try {
			SPUtil.copyCSBagIntoSP(inBag, spin);
			spin.setServiceName(MksServiceEnum.INCOME_BAGISIK_SICIL_LIST);
			SP spOut = ServiceExecuter.execute(spin);
			outBag = SPUtil.copySPIntoCSBag(spOut);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_IS_REGISTRY_NO_CHECKED, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IS_REGISTRY_NO_CHECKED)
 public static CSBag isChecked(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String exist = "";
		try {
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECTED").toString().equals("1")) {
					exist = "1";
					break;
				}
			}
			outBag.put("EXIST", exist);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BAGISIK_SICIL_HESAP_LISTELE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BAGISIK_SICIL_HESAP_LISTELE)
 public static CSBag bagSicilveHesapList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		try {
			SPUtil.copyCSBagIntoSP(inBag, spin);
			spin.setServiceName(MksServiceEnum.INCOME_BAGISIK_SICIL_HESAP_LIST);
			SP spOut = ServiceExecuter.execute(spin);
			outBag = SPUtil.copySPIntoCSBag(spOut);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BAGISIK_SICIL_HESAP_EKLE)
 public static CSBag bagSicilveHesapEkle(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		boolean exist = false;
		int i = 0;
		String screenMessage = "";
		boolean errorMessage = false;
		SP spOut = new SP();
		try {
			String purpose = PURPOSE_BAG_SICIL_VE_HESAP_EKLE;
			String mbrID = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			spin.put("PURPOSE", purpose);
			spin.put("SENDER_MEMBER", mbrID);
			spin.put("ENTER_USER", userCode);

			SPUtil.copyCSBagIntoSP(inBag, spin);

			// Kullanıcının yetkisi var mı kontrolü. MY04 kontrolü
			if (!IncomeUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.GELIR_ISLEMLERI, purpose).existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, purpose);
			spin.putAll(spOut);

			for (i = 0; i < inBag.getSize("UYE_HESAP_TABLE"); i++) {
				if (inBag.get("UYE_HESAP_TABLE", i, "SELECTED").toString().equals("1")) {
					exist = true;
					try {
						spin.setServiceName(MksServiceEnum.INCOME_BAGISIK_SICIL_HESAP_EKLE);
						spin.put("UYE_KODU", inBag.get("UYE_HESAP_TABLE", i, "UYE_KODU").toString());
						spin.put("HESAP_NO", inBag.get("UYE_HESAP_TABLE", i, "HESAP_NO").toString());
						spin.put("START_DATE", inBag.get("START_DATE").toString());
						spin.put("END_DATE", inBag.get("END_DATE").toString());
						spin.put("REG_NO_OID", inBag.get("UYE_HESAP_TABLE", i, "REG_NO_OID").toString());
						spin.put("CSD_ACC_ID_OID", inBag.get("UYE_HESAP_TABLE", i, "CSD_ACC_ID_OID").toString());
						if (inBag.get("GELIR_KODU").toString().equals("0")) {
							SP incomeSp = IncomeUtil.getAllIncomeDefOid();
							for (int k = 0; k < incomeSp.getSize("LIST"); k++) {
								spin.put("GELIR_KODU", incomeSp.get("LIST", k, "INCOME_DEF_OID"));
								ServiceExecuter.execute(spin);
							}
						}
						else {
							spin.put("GELIR_KODU", inBag.get("GELIR_KODU").toString());
							ServiceExecuter.execute(spin);
						}
						screenMessage += String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n";
					}
					catch (KSPException kspe) {
						screenMessage += String.valueOf(i + 1) + ". satırda hata :" + kspe.getLocalizedMessage() + "\n";
						errorMessage = true;
					}
					catch (Exception e) {
						screenMessage += String.valueOf(i + 1) + ". satırda hata :" + e.getLocalizedMessage() + "\n";
						errorMessage = true;
					}
				}
			}
			if (!exist)
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

		}
		catch (Exception e) {
			handleException(e);
		}
		/**
		 * İşlemler sonucu oluşan çıktı mesajı ekrana gönderilir.Eğer hiç hatalı mesaj yoksa info popup çıkar. bir hata bile varsa error message popup çıkar.
		 */
		if (!errorMessage) {
			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		else {
			ExceptionHandler.throwCSException(screenMessage);
		}
		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BAGISIK_SICIL_HESAP_SIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BAGISIK_SICIL_HESAP_SIL)
 public static CSBag bagSicilveHesapSil(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		boolean exist = false;
		int i = 0;
		StringBuilder screenMessage = new StringBuilder();
		boolean errorMessage = false;
		SP spOut = new SP();
		try {
			String purpose = PURPOSE_BAG_SICIL_VE_HESAP_SIL;
			String mbrID = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			spin.put("PURPOSE", purpose);
			spin.put("SENDER_MEMBER", mbrID);
			spin.put("ENTER_USER", userCode);
			SPUtil.copyCSBagIntoSP(inBag, spin);

			if (!IncomeUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.GELIR_ISLEMLERI, purpose).existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}
			spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, purpose);
			spin.putAll(spOut);

			for (i = 0; i < inBag.getSize("GELIR_UYE_HESAP_TABLE"); i++) {
				if (inBag.get("GELIR_UYE_HESAP_TABLE", i, "SELECTED").toString().equals("1")) {
					exist = true;
					try {
						spin.setServiceName(MksServiceEnum.INCOME_BAGISIK_SICIL_HESAP_SIL);
						spin.put("INEXAC_OBJID", inBag.get("GELIR_UYE_HESAP_TABLE", i, "INEXAC_OBJID").toString());
						spin.put("FROM", "UYE_HESAP");
						spin.put("GELIR_KODU", inBag.get("GELIR_UYE_HESAP_TABLE", i, "GELIR_KODU").toString());
						ServiceExecuter.executeInNewTx(spin);
						screenMessage.append(String.valueOf(i + 1) + ". satır başarılıyla bağışık hesap listesinden silinmiştir." + "\n");
					}
					catch (Exception e) {
						screenMessage.append(String.valueOf(i + 1) + ". satırda hata :" + e.getLocalizedMessage() + "\n");
						errorMessage = true;
					}
				}
			}
			for (i = 0; i < inBag.getSize("GELIR_SICIL_TABLE"); i++) {
				if (inBag.get("GELIR_SICIL_TABLE", i, "SELECTED").toString().equals("1")) {
					exist = true;
					try {
						spin.setServiceName(MksServiceEnum.INCOME_BAGISIK_SICIL_HESAP_SIL);
						spin.put("INEXINV_OBJID", inBag.get("GELIR_SICIL_TABLE", i, "INEXINV_OBJID").toString());
						spin.put("SICIL_NO", inBag.get("GELIR_SICIL_TABLE", i, "SICIL_NO").toString());
						spin.put("FROM", "SICIL");
						spin.put("GELIR_KODU", inBag.get("GELIR_SICIL_TABLE", i, "GELIR_KODU").toString());
						ServiceExecuter.executeInNewTx(spin);
						screenMessage.append(String.valueOf(i + 1) + ". satır başarılıyla bağışık sicil listesinden silinmiştir." + "\n");
					}
					catch (Exception e) {
						screenMessage.append(String.valueOf(i + 1) + ". satırda hata :" + e.getLocalizedMessage() + "\n");
						errorMessage = true;
					}
				}
			}

			if (!exist)
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

		}
		catch (Exception e) {
			handleException(e);
		}
		/**
		 * İşlemler sonucu oluşan çıktı mesajı ekrana gönderilir.Eğer hiç hatalı mesaj yoksa info popup çıkar. bir hata bile varsa error message popup çıkar.
		 */
		if (!errorMessage) {
			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		else {
			ExceptionHandler.throwCSException(screenMessage.toString());
		}
		return outBag;
	}
}
