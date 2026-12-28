/*
 * Created on 06.May.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;

/**
 * YT21 Mesaj Tanımlama, Güncelleme, Silme ve Kullanıcı Tipi Bazında Yetkilendirme
 */
public class YT21AU extends AuroraScreenUI {
	/**
	 * YT21 Mesaj Güncelleme1
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT21_UPDATE_MSG_TYPE_AND_PURPOSE)
 public static CSBag updateMsgTypeAndPurposes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_UPDATE_MESSAGE);
			SP spin = new SP();
			spin.putAll(spout);
			int orderIndex = 1;
			boolean isSelected = false;
			int index = 0;

			for (int i = 0; i < inBag.getSize("PURPOSES"); i++) {
				if (inBag.get("PURPOSES", i, "SECIM").toBoolean()) {
					if (index > 0)
						ExceptionHandler.throwCSException("Aynı anda birden fazla kayıt güncellenemez.");
					index++;
					isSelected = true;
				}
			}

			if (isSelected) {
				for (int i = 0; i < inBag.getSize("PURPOSES"); ++i) {
					if (inBag.get("PURPOSES", i, "SECIM").toString().equals("1")) {
						if (inBag.get("PURPOSES", i, "MSG_FUNCTION") == null || inBag.get("PURPOSES", i, "MSG_FUNCTION").toString().equals("")) {
							throw new KSPException(ErrorConstants.MF10_errorCode, "mesaj işlevi tanımlı olmalıdır");
						}
						// mesajın işlenmesi
						isSelected = true;
						spin.put("MSG_CODE", inBag.get("MSG_CODE").toString());
						spin.put("MSG_DESC", inBag.get("MSG_DESC").toString());

						spin.put("MSG_FUNCTION", inBag.get("PURPOSES", i, "MSG_FUNCTION").toString());
						spin.put("MSG_FUNCTION_DESC", inBag.get("PURPOSES", i, "MSG_FUNCTION_DESC").toString());
						String priority = inBag.get("PURPOSES", i, "PRIORITY").toString();
						if (StringUtils.isEmpty(priority))
							ExceptionHandler.throwCSException("Öncelik bilgisi hatalı ya da eksik.");

						spin.put("PRIORITY", priority);
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.ARACI_KURULUS_KULLANICISI,   inBag.get("PURPOSES", i, "AK").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.IHRACCI_KULLANICISI,         inBag.get("PURPOSES", i, "IHR").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.TAKASBANK,                   inBag.get("PURPOSES", i, "TVS").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.KAMU_KULLANICISI,            inBag.get("PURPOSES", i, "SPK").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.TCMB_KULLANICISI,            inBag.get("PURPOSES", i, "TCMB").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.MKK_KULLANICISI,             inBag.get("PURPOSES", i, "MKK").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.ARACI_KURULUS_ANA_YETKILISI, inBag.get("PURPOSES", i, "AKA").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.IHRACCI_ANA_YETKILISI,       inBag.get("PURPOSES", i, "IHRA").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.IVR_KULLANICISI,             inBag.get("PURPOSES", i, "IVR").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.WEB_KULLANICISI,             inBag.get("PURPOSES", i, "WEB").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.SMS_KULLANICISI,             inBag.get("PURPOSES", i, "SMS").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.OI_KULLANICISI,              inBag.get("PURPOSES", i, "OI").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKKLD_KULLANICISI,           inBag.get("PURPOSES", i, "EKKLD").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKKYS_KULLANICISI,           inBag.get("PURPOSES", i, "EKKYS").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKKUP_KULLANICISI,           inBag.get("PURPOSES", i, "EKKUP").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKK_KULLANICISI_DIGER,       inBag.get("PURPOSES", i, "EKKD").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKK_LD_ANA_KULLANICISI,      inBag.get("PURPOSES", i, "EKKLD_A").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKK_UP_ANA_KULLANICISI,      inBag.get("PURPOSES", i, "EKKUP_A").toBoolean()); 
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKK_YS_ANA_KULLANICISI,      inBag.get("PURPOSES", i, "EKKYS_A").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKK_DIGER_ANA_KULLANICISI,   inBag.get("PURPOSES", i, "EKKD_A").toBoolean());
						putAuthorizedFieldMbrUserTypes(spin, KSPConstants.SISTEM_KULLANICISI,          inBag.get("PURPOSES", i, "SYS").toBoolean());

						spin.put(AccessControlConstants.MERNIS, inBag.get("PURPOSES", i, "MERNIS").toString());
						spin.put(AccessControlConstants.MALIYE, inBag.get("PURPOSES", i, "MALIYE").toString());
						spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
						spin.put("PROCESS_TYPE", inBag.get("PURPOSES", i, "PROCESS_TYPE").toString());
						spin.put("ISLEM_QUEUE", inBag.get("PURPOSES", i, "ISLEM_QUEUE").toString());
						spin.put("SENDER_REFERENCE", "");
						spin.put("MODIFICATION_TYPE", "UPDATE");
						spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_MSG_PURPOSE_MODIFICATION_DISPATCHER);
						ServiceExecuter.executeInNewTx(spin);
						orderIndex++;
					}
				}
			}
			else {
				ExceptionHandler.throwCSException("Bir mesajı ekranın sol tarafından işaretleyiniz...");
			}

			createScreenMessage(outBag, "Mesaj fonksiyonu Mesaj-Onay ekranına düşmüştür.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static void putAuthorizedFieldMbrUserTypes(SP spin, String value, Boolean authorized) {
		if (authorized)
			spin.put("USER_AUTH", spin.getSize("USER_AUTH"), "VALUE", value);
	}

	/**
	 * YT21 Mesaj Silme
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT21_DELETE_MSG_TYPE_AND_PURPOSE)
 public static CSBag deleteMsgTypeAndPurposes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_DELETE_MESSAGE);
			SP spin = new SP();
			spin.putAll(spout);
			int orderIndex = 1;

			// mesajın işlenmesi
			boolean selected = false;
			for (int i = 0; i < inBag.getSize("PURPOSES"); ++i) {
				if (inBag.get("PURPOSES", i, "SECIM").toString().equals("1")) {
					if (inBag.get("PURPOSES", i, "MSG_FUNCTION") == null || inBag.get("PURPOSES", i, "MSG_FUNCTION").toString().equals("")) {
						throw new KSPException(ErrorConstants.MF10_errorCode, "mesaj işlevi tanımlı olmalıdır");
					}

					selected = true;
					try {
						spin.put("MSG_CODE", inBag.get("MSG_CODE").toString());
						spin.put("MSG_FUNCTION", inBag.get("PURPOSES", i, "MSG_FUNCTION").toString());
						spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);

						spin.put("MODIFICATION_TYPE", "DELETE");
						spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_MSG_PURPOSE_MODIFICATION_DISPATCHER);

						ServiceExecuter.executeInNewTx(spin);

					}
					catch (KSPException e2) {
						ExceptionHandler.throwCSException(e2);
					}

					orderIndex++;
				}

				createScreenMessage(outBag, "Mesaj fonksiyonu Mesaj-Onay ekranına düşmüştür. ");
			}

			if (!selected) {
				ExceptionHandler.throwCSException("En az bir mesajı ekranın sol tarafından işaretleyiniz...");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static void createMsgAndPurposeValidator(CSBag inBag) throws CSException {
		if (inBag.get("MSG_TYPE_CODE").toString().equals("")) {
			ExceptionHandler.throwCSException("Mesaj tipi boş olamaz");
		}
		if (inBag.get("MSG_TYPE_DESC").toString().equals("")) {
			ExceptionHandler.throwCSException("Mesaj adı boş olamaz");
		}
		if (inBag.get("MSG_PURPOSE").toString().equals("")) {
			ExceptionHandler.throwCSException("Mesaj işlevi boş olamaz");
		}
		if (inBag.get("MSG_PURPOSE_DESC").toString().equals("")) {
			ExceptionHandler.throwCSException("İşlev adı boş olamaz");
		}
	}

	/**
	 * YT21 Mesaj Ekleme
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT21_CREATE_MSG_AND_PRUPOSE)
 public static CSBag createMsgTypeAndPurposes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			createMsgAndPurposeValidator(inBag);

			// mesajın ms10 a gönderilmesi
			SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_NEW_MESSAGE);
			SP spin = new SP();
			spin.putAll(spout);

			spin.put("MSG_TYPE_CODE", inBag.get("MSG_TYPE_CODE").toString());
			spin.put("MSG_TYPE_DESC", inBag.get("MSG_TYPE_DESC").toString());
			spin.put("MSG_PURPOSE", inBag.get("MSG_PURPOSE").toString());
			spin.put("MSG_PURPOSE_DESC", inBag.get("MSG_PURPOSE_DESC").toString());
			spin.put("PRIORITY", inBag.get("PRIORITY").toString());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.ARACI_KURULUS_KULLANICISI,   inBag.get("AK_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.IHRACCI_KULLANICISI,         inBag.get("IHR_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.TAKASBANK,                   inBag.get("TVS_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.KAMU_KULLANICISI,            inBag.get("SPK_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.TCMB_KULLANICISI,            inBag.get("TCMB_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.MKK_KULLANICISI,             inBag.get("MKK_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.ARACI_KURULUS_ANA_YETKILISI, inBag.get("AKA_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.IHRACCI_ANA_YETKILISI,       inBag.get("IHRA_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.IVR_KULLANICISI,             inBag.get("IVR_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.WEB_KULLANICISI,             inBag.get("WEB_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.SMS_KULLANICISI,             inBag.get("SMS_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.OI_KULLANICISI,              inBag.get("OI_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKKLD_KULLANICISI,           inBag.get("EKKLD_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKKYS_KULLANICISI,           inBag.get("EKKYS_SECIM").toBoolean());
			
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKKUP_KULLANICISI,           inBag.get("EKKUP_SECIM").toBoolean());
			
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKK_KULLANICISI_DIGER,       inBag.get("EKKD_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKK_LD_ANA_KULLANICISI,      inBag.get("EKKLD_A_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKK_UP_ANA_KULLANICISI,      inBag.get("EKKUP_A_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKK_YS_ANA_KULLANICISI,      inBag.get("EKKYS_A_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.EKK_DIGER_ANA_KULLANICISI,   inBag.get("EKKD_A_SECIM").toBoolean());
			putAuthorizedFieldMbrUserTypes(spin, KSPConstants.SISTEM_KULLANICISI,          inBag.get("SYS_SECIM").toBoolean());

			spin.put(AccessControlConstants.MERNIS, inBag.get("MERNIS").toString());
			spin.put(AccessControlConstants.MALIYE, inBag.get("MALIYE").toString());
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, 1);
			spin.put("PROCESS_TYPE", inBag.get("PROCESS_TYPE").toString().equals("") ? JMSConstants.MSG_EXECUTE_TYPE_PARALLEL
					: inBag.get("PROCESS_TYPE").toString());
			spin.put("ISLEM_QUEUE", inBag.get("ISLEM_QUEUE").toString().equals("") ? "" : inBag.get("ISLEM_QUEUE").toString());

			spin.put("MODIFICATION_TYPE", "CREATE");
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_MSG_PURPOSE_MODIFICATION_DISPATCHER);
			ServiceExecuter.executeInNewTx(spin);

			createScreenMessage(outBag, "Mesaj fonksiyonu Mesaj-Onay ekranına düşmüştür. ");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Mesaj Tipine Göre Mesaj İşlevlerini ve Kullanıcı Tiplerine Göre verilen yetkileri döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT21_GET_MSG_PURPOSES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT21_GET_MSG_PURPOSES)
 public static CSBag getMsgPurposes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			if (!SPUtil.existsInCSBagAndNotEmpty(inBag, "MSG_FUNC") &&
					!SPUtil.existsInCSBagAndNotEmpty(inBag, "MSG_TYPE_CODE") &&
					!SPUtil.existsInCSBagAndNotEmpty(inBag, "MSG_FUNC_DESC") &&
					!SPUtil.existsInCSBagAndNotEmpty(inBag, "MSG_TYPE_DESC") &&
					!SPUtil.existsInCSBagAndNotEmpty(inBag, "PROCESS_TYPE") &&
					!SPUtil.existsInCSBagAndNotEmpty(inBag, "ISLEM_QUEUE")) {
				ExceptionHandler.throwCSException("En az bir sorgu kriteri girilmelidir.");
			}

			SP purposes = SPUtil.copyValuesForExistingKeysIntoSP(inBag, new SP(),
					new String[] { "MSG_TYPE_CODE", "MSG_TYPE_DESC", "MSG_FUNC", "MSG_FUNC_DESC" });

			purposes.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC_FROM_DB);

			purposes = ServiceExecuter.execute(purposes);

			for (int i = 0; i < purposes.getSize("MSG_FUNC_LIST"); ++i) {
				outBag.put("MSG_FUNCTIONS", i, "MSG_FUNCTION", purposes.getAsString("MSG_FUNC_LIST", i, "MSG_FUNC_CODE"));
				outBag.put("MSG_FUNCTIONS", i, "MSG_FUNCTION_DESC", purposes.getAsString("MSG_FUNC_LIST", i, "MSG_FUNC_DESC"));
				outBag.put("MSG_FUNCTIONS", i, "PRIORITY", purposes.getAsString("MSG_FUNC_LIST", i, "PRIORITY"));
				outBag.put("MSG_FUNCTIONS", i, "ISLEM_QUEUE", purposes.getAsString("MSG_FUNC_LIST", i, "ISLEM_QUEUE"));
				outBag.put("MSG_FUNCTIONS", i, "PROCESS_TYPE", purposes.getAsString("MSG_FUNC_LIST", i, "PROCESS_TYPE"));
				outBag.put("MSG_FUNCTIONS", i, "MERNIS", purposes.get("MSG_FUNC_LIST", i, "MERNIS").toBoolean());
				outBag.put("MSG_FUNCTIONS", i, "MALIYE", purposes.get("MSG_FUNC_LIST", i, "MALIYE").toBoolean());
				List<?> list = AccessControlUtil.getMsgMbrMatrix(purposes.getAsString("MSG_FUNC_LIST", i, "MSG_TYPE_CODE"),
						purposes.getAsString("MSG_FUNC_LIST", i, "MSG_FUNC_CODE"));

				AccessControlUtil.prepareUserTypeAuthList(outBag, i, list);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}