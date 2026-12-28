package tr.com.mkk.ksp.dibs.presentation.aurora;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;

/**
 * @author osari
 *
 */
public class DB18AU extends AuroraScreenUI {
	/**
	 * fill Giriş Yapılacak Depo Kodu Combo DIBS_DB_PORTFOY_AKTAR_DB18
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_DB18_GET_DEPOT_CODES, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_DB18_GET_DEPOT_CODES)
 public static CSBag getDepotCodes(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		String bankaKodu = inbag.get("BANKA_KODU").toString();
		String depoKodu = "";
		String[] depoKoduList = null;
		try {
			if (StringUtils.equals(bankaKodu, KSPConstants.MKK_BANK_CODE))
				ExceptionHandler.throwCSException("Alan Banka Kodu MKK(0806) seçilemez.");
			else if (StringUtils.equals(bankaKodu, KSPConstants.TAKASBANK_EFT_CODE))
				depoKodu = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_DEPOT_CODE_FOR_TVS, "007").getKeyValue().toString();
			else
				depoKodu = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_DEPOT_CODE_FOR_BANKS, "007").getKeyValue().toString();

			if (StringUtils.isNotEmpty(depoKodu))
				depoKoduList = depoKodu.split(DIBSConstants.GENERAL_PARAM_SPLIT_CHARACTER);
			if (depoKoduList != null) {
				for (int i = 0; i < depoKoduList.length; i++) {
					outBag.put("LIST", i + 1, 0, depoKoduList[i]);
					outBag.put("LIST", i + 1, 1, depoKoduList[i]);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Ekran tarafından YATIRIMCI PORTFÖY tuşunu karşılayan service: DIBS_DB_DB18_GET_DEPO_DEVIR
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_DB_DB18_GET_DEPO_DEVIR, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_DB_DB18_GET_DEPO_DEVIR)
 public static CSBag getDepoDevir(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String balance = "";
		try {
			SP depoDevirSp = new SP();
			depoDevirSp.put("OBJID", inBag.get("OBJID").toString());
			depoDevirSp.setServiceName(MksServiceEnum.DIBS_DEPODEVIR_GET_DEPO_DEVIR);
			depoDevirSp = ServiceExecuter.execute(depoDevirSp);

			SP balanceSp = new SP();
			balanceSp.put("ACCOUNT_OID", depoDevirSp.getAsString("SDR_ACC_OID"));
			balanceSp.put("SUBACCOUNT_OID", depoDevirSp.getAsString("SDR_SUB_OID"));
			balanceSp.put("ISIN_MIC_OID", depoDevirSp.getAsString("ISIN_MIC_OID"));
			balanceSp.put("MBR_ID_OID", depoDevirSp.getAsString("SDR_MBR_ID_OID"));
			balanceSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			balanceSp = ServiceExecuter.execute(balanceSp);

			if (balanceSp.existsAndNotBlank("BALANCE"))
				balance = balanceSp.getAsString("BALANCE");

			outBag.put("TABLE", 0, "MIC", depoDevirSp.getAsString("MIC"));
			outBag.put("TABLE", 0, "ISIN", depoDevirSp.getAsString("ISIN"));
			outBag.put("TABLE", 0, "ADD_DEF_CODE", depoDevirSp.getAsString("ADD_DEF_CODE"));
			outBag.put("TABLE", 0, "BALANCE", balance);
			outBag.put("TABLE", 0, "AMOUNT", depoDevirSp.getAsString("AMOUNT").toString());
			outBag.put("TABLE", 0, "INVESTOR_NAME", depoDevirSp.getAsString("INVESTOR_NAME"));
			outBag.put("TABLE", 0, "PURCHASING_COST", depoDevirSp.getAsString("PURCHASING_COST"));
			outBag.put("TABLE", 0, "RECEIVER_INVESTOR_ACCOUNT_NO", depoDevirSp.getAsString("RECEIVER_ACCOUNT_NO").toString());
			outBag.put("TABLE", 0, "DESCRIPTION", depoDevirSp.getAsString("DESCRIPTION").toString());

			outBag.put("BAKIYE_VAR", "Y");
			outBag.put("DEPO_KODU", depoDevirSp.getAsString("DEPO_KODU"));
			outBag.put("ALAN_BANKA_KODU", depoDevirSp.getAsString("ALAN_BANKA_KODU"));
			outBag.put("ALAN_SUBE_KODU", depoDevirSp.getAsString("ALAN_SUBE_KODU"));
			outBag.put("ACC", depoDevirSp.getAsString("SENDER_ACCOUNT_NO"));
		}
		catch (NumberFormatException e) {
			ExceptionHandler.throwCSException("Hesap no uygun değil");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Ekran tarafından YATIRIMCI PORTFÖY tuşunu karşılayan service: DIBS_DB_PORTFOY_AKTAR_DB18
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_DB_DB18_GET_UYEHESAPLARI, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_DB_DB18_GET_UYEHESAPLARI)
 public static CSBag getInvestorAccountBalance(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP balanceIn = new SP();
		SP balanceOut = new SP();
		try {
			String altHesapNo = null;
			if (inBag.get("ALT_HESAP_NO").toString().equals("")) {
				altHesapNo = "SERB";
			}
			else {
				altHesapNo = inBag.get("ALT_HESAP_NO").toString();
			}
			balanceIn.put("MEMBER_CODE", inBag.get("MEMBER_CODE").toString());
			balanceIn.put("ACCOUNT_ID", inBag.get("HESAP_NO").toString());
			balanceIn.put("SUBACCOUNT_ID", altHesapNo);
			balanceIn.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_DIBS);
			balanceIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE);
			try {
				balanceOut = ServiceExecuter.execute(balanceIn);
			}
			catch (KSPException e) {
				handleException(e);
			}
			String degerVar = "N";
			int index = 0;
			for (int i = 0; i < balanceOut.getSize("BALANCE"); i++) {
				if (new BigDecimal(balanceOut.getAsString("BALANCE", i, "BALANCE")).compareTo(new BigDecimal("0")) > 0) {
					outBag.put("TABLE", index, "MIC", balanceOut.getAsString("BALANCE", i, "MIC"));
					outBag.put("TABLE", index, "ISIN", balanceOut.getAsString("BALANCE", i, "ISIN"));
					outBag.put("TABLE", index, "ADD_DEF_CODE", balanceOut.getAsString("BALANCE", i, "ADD_DEF_CODE"));
					outBag.put("TABLE", index, "BALANCE", balanceOut.getAsString("BALANCE", i, "BALANCE"));
					outBag.put("TABLE", index, "ACC", inBag.get("HESAP_NO").toString());
					outBag.put("TABLE", index, "SUB_ACC", altHesapNo);
					// PORTFOY AC'da yeni popup tanımlamamak icin eklendi.
					// (RG_INVESTOR_PORTFOY kullanılıyor.)
					outBag.put("TABLE", index, "EK_TANIM", balanceOut.getAsString("BALANCE", i, "ADD_DEF_CODE"));
					outBag.put("TABLE", index, "BAKIYE", balanceOut.getAsString("BALANCE", i, "BALANCE"));

					index++;
					degerVar = "Y";
				}
			}
			if (degerVar.equals("N")) {
				ExceptionHandler.throwCSException("Seçilen Hesap ve Alt hesap için bakiye bilgisi bulunamadı...");
			}
			outBag.put("BAKIYE_VAR", degerVar);

		}
		catch (NumberFormatException e) {
			ExceptionHandler.throwCSException("Hesap no uygun değil");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Ekran tarafından YATIRIMCI PORTFÖY tuşunu karşılayan service: DIBS_DB_PORTFOY_AKTAR_DB18
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_DB_DB18_GET_BRANCH_CODE, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_DB_DB18_GET_BRANCH_CODE)
 public static CSBag getBranchCode(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP branchSp = new SP();
		try {
			branchSp.put("MEMBER_ID", inBag.get("MBR_ID").toString());
			branchSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			branchSp = ServiceExecuter.execute(branchSp);

			if (branchSp.existsAndNotBlank("BANK_BRANCH_CODE_OID"))
				outBag.put("BRANCH_CODE", DIBSUtil.call_ACCOUNT_GET_BANK_BRANCH(branchSp.getAsString("BANK_BRANCH_CODE_OID")).getAsString("BANK_BRANCH_CODE"));
			else
				ExceptionHandler.throwCSException("Üye'nin şube kodu sistemde tanımlı değil.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Gelen DIBS Depo Devir mesajının onaylanmasını sağlar. DIBS_DB12AU_CONFIRM_TRANS_INCOMING
	 * 
	 *
	 * @author osari
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.DIBS_DB_DB18_NEW_TRANS_OUTGOING)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		String message = "";
		int orderIndex = 1;
		try {
			boolean kayit_var_mi = false;
			SP spout = createMessage(inBag, KSPConstants.DIBS, DIBSConstants.DB_NEW_TRANS_OUTGOING);
			String msgFunctionOid = spout.getAsString(DIBSConstants.DB_MESSAGE_FUNCTION_OID);

			SP spin = new SP();

			String micColumn = "MIC";
			String isinColumn = "ISIN";
			String addDefCodeColumn = "ADD_DEF_CODE";
			String balanceColumn = "BALANCE";
			String amountColumn = "AMOUNT";
			String purchasingDateColumn = "PURCHASING_DATE";
			String invNameColumn = "INVESTOR_NAME";
			String purchasingCostColumn = "PURCHASING_COST";
			String rcvInvAccNoColumn = "RECEIVER_INVESTOR_ACCOUNT_NO";
			String descriptionColumn = "DESCRIPTION";
			if (inBag.get("RECEIVER_BANK_CODE").toString().equals(KSPConstants.TAKASBANK_EFT_CODE))
				if (inBag.get("RECEIVER_BRANCH_CODE").toString().equals("77777") || inBag.get("RECEIVER_BRANCH_CODE").toString().equals("88888") ||
						inBag.get("RECEIVER_BRANCH_CODE").toString().equals("99999")
						|| inBag.get("RECEIVER_BRANCH_CODE").toString().equals("90008")) {
					ExceptionHandler.throwCSException("Girilen Şube Kodu Aracı Kuruluş Şube Kodu değildir");
				}

			// Kaç adet order geldiğine ekrandan gelen tabloya göre karar
			// verilecek
			int depoDevirOderCount = inBag.getSize("INVESTOR_ACC_TABLE");
			for (int i = 0; i < depoDevirOderCount; i++) {
				if (!(inBag.get("INVESTOR_ACC_TABLE", i, amountColumn).toBigDecimal().compareTo(new BigDecimal(0)) == 0)) {
					kayit_var_mi = true;
					try {

						spout.put(DIBSConstants.DB_MESSAGE_FUNCTION_OID, msgFunctionOid);

						// Mesaja ilişkin bilgiler
						spin.putAll(spout);

						spin.put(DIBSConstants.DB_MESSAGE_PURPOSE, DIBSConstants.DB_NEW_TRANS_OUTGOING);

						// Order'dan bağımsız olarak alınan bilgiler..

						spin.put("SENDER_MEMBER_ID", inBag.get("SENDER_MEMBER_ID").toString());
						spin.put("SENDER_BRANCH_CODE", inBag.get("SENDER_BRANCH_CODE").toString());
						spin.put("SENDER_ACCOUNT_NO", inBag.get("SENDER_ACCOUNT_NO").toString());
						spin.put("SENDER_SUB_ACCOUNT_NO", inBag.get("SENDER_SUB_ACCOUNT_NO").toString());
						spin.put("RECEIVER_BANK_CODE", inBag.get("RECEIVER_BANK_CODE").toString());
						spin.put("RECEIVER_BRANCH_CODE", inBag.get("RECEIVER_BRANCH_CODE").toString());
						spin.put("ENTRY_DEPO_CODE", inBag.get("ENTRY_DEPO_CODE").toString());
						spin.put("DUZELTME_MESAJ_ID", inBag.get("DUZELTME_MESAJ_ID").toString());
						spin.put("DUZELTME_SIRA_NO", inBag.get("DUZELTME_SIRA_NO").toString());

						spin.put("MIC", inBag.get("INVESTOR_ACC_TABLE", i, micColumn).toString());
						spin.put("ISIN", inBag.get("INVESTOR_ACC_TABLE", i, isinColumn).toString());
						spin.put("ADD_DEF_CODE", inBag.get("INVESTOR_ACC_TABLE", i, addDefCodeColumn).toString());
						spin.put("BALANCE", inBag.get("INVESTOR_ACC_TABLE", i, balanceColumn).toString());
						spin.put("AMOUNT", inBag.get("INVESTOR_ACC_TABLE", i, amountColumn).toString());
						spin.put("PURCHASING_DATE", inBag.get("INVESTOR_ACC_TABLE", i, purchasingDateColumn).toString());
						spin.put("INVESTOR_NAME", inBag.get("INVESTOR_ACC_TABLE", i, invNameColumn).toString());
						spin.put("PURCHASING_COST", inBag.get("INVESTOR_ACC_TABLE", i, purchasingCostColumn).toString());
						spin.put("RCV_INV_ACCOUNT_NO", inBag.get("INVESTOR_ACC_TABLE", i, rcvInvAccNoColumn).toString());
						spin.put("DESCRIPTION", inBag.get("INVESTOR_ACC_TABLE", i, descriptionColumn).toString());
						spin.put("ORDER_INDEX", orderIndex);

						spin.setServiceName(MksServiceEnum.DIBS_DEPODEVIR_PROCESS_DB18);

						ServiceExecuter.execute(spin);

					}
					catch (KSPException e) {
						ExceptionHandler.throwException(e);
					}
					orderIndex++;
				}
			}

			if (!kayit_var_mi) {
				ExceptionHandler.throwCSException("Tablodan depo devri için kaydedilecek adet tutarına sahip bir emir bilgisi gelmedi.");
			}

			message = " Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n";

			createScreenMessage(outBag, message);
			outBag.put("ERROR", "");
			outBag.put("MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			message = "Mesajınız " + orderIndex + ". emirde hata aldığı için kaydedilemedi.\n";
			message += "Hata Mesajı: " + e.getMessage();
			ExceptionHandler.throwCSException(message);
		}
		return outBag;
	}
}
