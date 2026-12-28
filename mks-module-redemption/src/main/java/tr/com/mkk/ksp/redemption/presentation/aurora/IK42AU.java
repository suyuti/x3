package tr.com.mkk.ksp.redemption.presentation.aurora;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;

public class IK42AU extends AuroraScreenUI {

	/**
	 * MKK_DIBS_ITFA_IK42_GET_DATA
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK42_GET_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DIBS_ITFA_IK42_GET_DATA)
 public static CSBag getData(CSBag inBag) throws CSException {
		CSBag outBag = null;
		try {
			String isin = inBag.get("ISIN").toString();
			if (StringUtils.isEmpty(isin))
				ExceptionHandler.throwCSException("ISIN bilgisi dolu olmalıdır");

			SP sp = new SP();
			sp.setServiceName(MksServiceEnum.DIBS_ITFA_IK42_GET_DATA);
			sp.put("ISIN", inBag.get("ISIN").toString());
			sp.put("OP_STAT", inBag.get("OP_STAT").toString());
			sp.put("GIRIS_TURU", inBag.existsBagKey("GIRIS_TURU") ? inBag.get("GIRIS_TURU").toString() : "");
			if (inBag.existsBagKey("ITBK_BALANCE"))
				sp.put("ITBK_BALANCE", "");

			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));
		}
		catch (KSPException ke) {
			ExceptionHandler.throwCSException(ke);
		}

		return outBag;
	}

	/**
	 * MKK_DIBS_ITFA_IK42_PROCESS
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK42_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DIBS_ITFA_IK42_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		SP sp = new SP();
		CSBag outBag = new CSBag();
		boolean acceptableRecord = false;
		boolean errorMessage = false;
		int i = 0;
		String screenMessage = "";
		MksServiceEnum servisName = null;
		String purpose = "";
		Map<String, SP> allMembersNotifMap = new HashMap<>();
		SP uniqueMemberNotifSP = new SP();
		try {
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String senderUser = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			if ("GIRIS".equals(inBag.get("PAGE").toString())) {
				if ("RED".equals(inBag.get("PAGE_TYPE").toString()))
					purpose = RedemptionConstants.PURPOSE_IK42_PROCESS_KABUL_TALEP_RED_GIRIS;
				else
					purpose = RedemptionConstants.PURPOSE_IK42_PROCESS_KABUL_TALEP_GIRIS;

				servisName = MksServiceEnum.DIBS_ITFA_IK42_PROCESS;
			}

			if ("ONAY".equals(inBag.get("PAGE").toString())) {
				if ("IPTAL".equals(inBag.get("PAGE_TYPE").toString())) {
					if ("RO".equals(inBag.get("OP_STAT").toString()))
						purpose = RedemptionConstants.PURPOSE_IK42_PROCESS_ONAY_RED_TALEP_GIRIS_RED;
					else
						purpose = RedemptionConstants.PURPOSE_IK42_PROCESS_ONAY_KABUL_TALEP_GIRIS_RED;
				}
				else {
					if ("RO".equals(inBag.get("OP_STAT").toString()))
						purpose = RedemptionConstants.PURPOSE_IK42_PROCESS_ONAY_RED_TALEP_GIRIS_ONAY;
					else
						purpose = RedemptionConstants.PURPOSE_IK42_PROCESS_ONAY_KABUL_TALEP_GIRIS_ONAY;
				}

				servisName = MksServiceEnum.DIBS_ITFA_IK42_PROCESS_ONAY;
			}

			sp.putAll(createMessage(inBag, KSPConstants.ITFA, purpose));

			for (i = 0; i < inBag.getSize("TABLE"); ++i) {

				if (inBag.get("TABLE", i, "SELECT").toString().equals("1") && Integer.parseInt(inBag.get("ROW_COUNT").toString()) > i) {
					acceptableRecord = true;

					try {
						sp.setServiceName(servisName);
						sp.put("HESAP_OBJID", inBag.get("TABLE", i, "HESAP_OBJID").toString());
						sp.put("TALEP_ADEDI", inBag.get("TABLE", i, "AMOUNT").toString());
						sp.put("ERR_OBJID", inBag.get("TABLE", i, "ERR_OBJID").toString());
						sp.put("REF_KEY", inBag.get("TABLE", i, "REF_KEY").toString());
						sp.put("ISIN_MIC_OID", inBag.get("TABLE", i, "ISIN_MIC_OID").toString());
						sp.put("EKTANIM", inBag.get("TABLE", i, "EKTANIM").toString());
						sp.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						sp.put("UYEKODU", inBag.get("TABLE", i, "UYEKODU").toString());
						sp.put("HESAP", inBag.get("TABLE", i, "HESAP").toString());
						sp.put("TALEP_BASLANGIC_TARIHI", inBag.get("TALEP_TABLE", 0, "START_DATE").toString());
						sp.put("TALEP_BITIS_TARIHI", inBag.get("TALEP_TABLE", 0, "END_DATE").toString());
						sp.put("ERKEN_ODEME_TARIHI", inBag.get("TALEP_TABLE", 0, "EARLY_DATE").toString());
						sp.put("ERKEN_ODEME_ORANI", inBag.get("TALEP_TABLE", 0, "EARLY_RATE").toString());
						sp.put("PAGE", inBag.get("PAGE").toString());
						sp.put("PAGE_TYPE", inBag.get("PAGE_TYPE").toString());
						sp.put("OP_STAT", inBag.existsBagKey("OP_STAT") ? inBag.get("OP_STAT").toString() : "");
						sp.put("SENDER_USER", senderUser);
						sp.put("SENDER_MEMBER", senderMember);
						sp.put("ORDER_INDEX", 0);
						ServiceExecuter.execute(sp);

						// UYEKODU kodu bazinda notifikasyon için
						int counter;
						if (allMembersNotifMap.containsKey(sp.getAsString("UYEKODU"))) {
							uniqueMemberNotifSP = (SP) allMembersNotifMap.get(sp.getAsString("UYEKODU"));
							counter = uniqueMemberNotifSP.get("ENTRY_COUNTER").toInteger() + 1;
						}
						else {
							counter = 0;
							uniqueMemberNotifSP = new SP();
							uniqueMemberNotifSP.put("PURPOSE", purpose + "_NT");
							uniqueMemberNotifSP.put("TYPE", KSPConstants.ITFA);
							uniqueMemberNotifSP.put("MESSAGE_OID", sp.getAsString("MESSAGE_OID"));
							uniqueMemberNotifSP.put("UYEKODU", inBag.get("TABLE", i, "UYEKODU").toString());
							uniqueMemberNotifSP.put("ISIN", sp.getAsString("ISIN"));
							allMembersNotifMap.put(sp.getAsString("UYEKODU"), uniqueMemberNotifSP);
						}

						uniqueMemberNotifSP.put("ENTRY_COUNTER", counter);
						uniqueMemberNotifSP.put("ITFATALEP", counter, "UYEKODU", sp.getAsString("UYEKODU"));
						uniqueMemberNotifSP.put("ITFATALEP", counter, "ISIN", sp.getAsString("ISIN"));
						uniqueMemberNotifSP.put("ITFATALEP", counter, "EKTANIM", sp.getAsString("EKTANIM"));
						uniqueMemberNotifSP.put("ITFATALEP", counter, "HESAP", sp.getAsString("HESAP"));
						uniqueMemberNotifSP.put("ITFATALEP", counter, "TALEP_ADEDI", sp.getAsString("TALEP_ADEDI"));
					}
					catch (Exception cse) {
						screenMessage += String.valueOf(i + 1) + ". satırda hata nedeniyle kayıtlar işlenmemiştir. Hata:" + cse.getLocalizedMessage() + "\n";
						errorMessage = true;
					}
				}
			}

			if (!allMembersNotifMap.isEmpty() && servisName.equals(MksServiceEnum.DIBS_ITFA_IK42_PROCESS_ONAY)) {
				Iterator<?> iterator = allMembersNotifMap.values().iterator();
				while (iterator.hasNext()) {
					uniqueMemberNotifSP = (SP) iterator.next();
					makeNotification(uniqueMemberNotifSP, RedemptionUtil._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", "1", false);
				}
			}

			if (acceptableRecord)
				screenMessage = "İşleminiz " + sp.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir." + "\n" + screenMessage;
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

			if (!errorMessage)
				createScreenMessage(outBag, screenMessage);
			else
				ExceptionHandler.throwCSException(screenMessage);
		}
		catch (Exception cse) {
			ExceptionHandler.throwCSException(cse);
		}

		return outBag;
	}
}