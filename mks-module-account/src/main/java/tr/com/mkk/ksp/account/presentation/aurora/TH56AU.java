package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.TH56;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Investor;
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
import tr.com.mkk.ksp.core.util.SPUtil;

public class TH56AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : ACCOUNT_TH56_GET_INV_MERGE_REGISTRY input : OLD_REG_NO , NEW_REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH56_GET_INV_MERGE_REGISTRY, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH56_GET_INV_MERGE_REGISTRY)
 public static CSBag getInvestorMergeRegistry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		try {
			if (inBag.existsBagKey("MAX_RESULT_COUNT"))
				spIn.put("MAX_RESULT_COUNT", inBag.get("MAX_RESULT_COUNT").toString());

			spIn.put("OLD_REG_NO", inBag.get("OLD_REG_NO").toString());
			spIn.put("NEW_REG_NO", inBag.get("NEW_REG_NO").toString());
			spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_MERGE_REGISTRY);
			SP spService = ServiceExecuter.execute(spIn);
			outBag = SPUtil.copySPIntoCSBag(spService);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH56_CONTROL_OLD_NEW_REGISTRY input : OLD_REG_NO , NEW_REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH56_CONTROL_OLD_NEW_REGISTRY, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH56_CONTROL_OLD_NEW_REGISTRY)
 public static CSBag controlOldNewRegistry(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			String oldRegNo = inBag.get("OLD_REG_NO").toString();
			String newRegNo = inBag.get("NEW_REG_NO").toString();

			if (null == TH56.getInvestorByRegNo(oldRegNo))
				throw new KSPException(Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır");

			if (null == TH56.getInvestorByRegNo(newRegNo))
				throw new KSPException(Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır");

			SP spService = TH56.determineOldAndNewRegNo(oldRegNo, newRegNo);
			outBag = SPUtil.copySPIntoCSBag(spService);
			outBag.put("REG_MSG", "Eski Sicil No : " + outBag.get("OLD_REG_NO") + "\n" + "Yeni Sicil No : " + outBag.get("NEW_REG_NO"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH56_SAVE_INV_MERGE_REGISTRY input : OLD_REG_NO, NEW_REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH56_NEW_INV_MERGE_REGISTRY)
 public static CSBag saveInvestorMergeRegistry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_NEW_MERGE_REGISTRY);

			spIn.put("OLD_REG_NO", inBag.get("OLD_REG_NO").toString());
			spIn.put("NEW_REG_NO", inBag.get("NEW_REG_NO").toString());
			spIn.put("HACIZ_KONTROL", inBag.get("HACIZ_KONTROL").toString());
			spIn.put("ISLEM_YASAGI_KONTROL", inBag.get("ISLEM_YASAGI_KONTROL").toString());
			spIn.put("KIMLIK_TIPI_KONTROL", inBag.get("KIMLIK_TIPI_KONTROL").toString());

			if (inBag.existsBagKey("FROM_TH41"))
				spIn.put("FROM_TH41", inBag.get("FROM_TH41").toString());
			if (inBag.existsBagKey("INV_UPDATE_OID"))
				spIn.put("INV_UPDATE_OID", inBag.get("INV_UPDATE_OID").toString());
			spIn.setServiceName(MksServiceEnum.ACCOUNT_NEW_INVESTOR_MERGE_REGISTRY);
			ServiceExecuter.execute(spIn);

			// Kullanıcının Onay yetkisi var ise kayıt onaylanmaya çalışılır.
			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CONFIRM_MERGE_REGISTRY);
			if (!authBag.isEmpty()) {
				spIn.setServiceName(MksServiceEnum.ACCOUNT_CONFIRM_INVESTOR_MERGE_REGISTRIES);
				ServiceExecuter.execute(spIn);
			}

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH56_CONFIRM_INV_MERGE_REGISTRY input : OLD_REG_NO, NEW_REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH56_CONFIRM_INV_MERGE_REGISTRY)
 public static CSBag confirmInvestorMergeRegistry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CONFIRM_MERGE_REGISTRY);

			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CONFIRM_MERGE_REGISTRY);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			boolean isChecked = false;
			int size = 0;
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CONFIRM_INVESTOR_MERGE_REGISTRIES);

			if (inBag.existsBagKey("TABLE")) {
				size = inBag.getSize("TABLE");
				for (int i = 0; i < size; i++) {
					if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
						isChecked = true;
						spIn.put("OLD_REG_NO", inBag.get("TABLE", i, "OLD_REG_NO").toString());
						spIn.put("NEW_REG_NO", inBag.get("TABLE", i, "NEW_REG_NO").toString());
						spIn.put("HACIZ_KONTROL", inBag.get("TABLE", i, "HACIZ_KONTROL").toString());
						spIn.put("ISLEM_YASAGI_KONTROL", inBag.get("TABLE", i, "ISLEM_YASAGI_KONTROL").toString());
						ServiceExecuter.execute(spIn);
					}
				}
			}
			else {
				isChecked = true;
				spIn.put("OLD_REG_NO", inBag.get("OLD_REG_NO").toString());
				spIn.put("NEW_REG_NO", inBag.get("NEW_REG_NO").toString());
				spIn.put("HACIZ_KONTROL", inBag.get("HACIZ_KONTROL").toString());
				spIn.put("ISLEM_YASAGI_KONTROL", inBag.get("ISLEM_YASAGI_KONTROL").toString());
				ServiceExecuter.execute(spIn);
			}

			if (isChecked) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH56_CANCEL_INV_MERGE_REGISTRY input : OLD_REG_NO, NEW_REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH56_CANCEL_INV_MERGE_REGISTRY)
 public static CSBag cancelInvestorMergeRegistry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_MERGE_REGISTRY);

			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CANCEL_MERGE_REGISTRY);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			boolean isChecked = false;
			int size = 0;
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_INVESTOR_MERGE_REGISTRY);
			if (inBag.existsBagKey("TABLE")) {
				size = inBag.getSize("TABLE");
				for (int i = 0; i < size; i++) {
					if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
						isChecked = true;
						spIn.put("OLD_REG_NO", inBag.get("TABLE", i, "OLD_REG_NO").toString());
						spIn.put("NEW_REG_NO", inBag.get("TABLE", i, "NEW_REG_NO").toString());
						ServiceExecuter.execute(spIn);
					}
				}
			}
			else {
				isChecked = true;
				spIn.put("OLD_REG_NO", inBag.get("OLD_REG_NO").toString());
				spIn.put("NEW_REG_NO", inBag.get("NEW_REG_NO").toString());
				ServiceExecuter.execute(spIn);
			}

			if (isChecked) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH56_GET_INVESTOR
	 * 
	 * input : REG_NO
	 * 
	 * Bu serviste Capthca Kontrolü Yapılmaktadır !!
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH56_GET_INVESTOR, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH56_GET_INVESTOR)
 public static CSBag getInvestor(CSBag inBag) throws CSException {
		return getInvestorInfo(inBag);
	}

	/**
	 * SERVICE : ACCOUNT_TH56_GET_INVESTOR_INFO
	 * 
	 * input : REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH56_GET_INVESTOR_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH56_GET_INVESTOR_INFO)
 public static CSBag getInvestorInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String regNo = inBag.get("REG_NO").toString();
			Investor inv = TH56.getInvestorByRegNo(regNo);
			if (null != inv) {
				outBag.put("TITLE", inv.getTitle());
				outBag.put("FIRST_NAME", inv.getFirstName());
				outBag.put("LAST_NAME", inv.getLastName());
				outBag.put("TAX_NO", inv.getTaxNo());
				outBag.put("MERNIS", inv.getMernis() != null ? inv.getMernis().toString() : "");
				outBag.put("FATHER_NAME", inv.getFatherName());
				outBag.put("MOTHER_NAME", inv.getMotherName());
				outBag.put("BIRTH_DATE", inv.getBirthDate());
				outBag.put("BIRTH_PLACE", inv.getBirthPlace());
				outBag.put("OLD_TAX_NO", inv.getOldTaxNo());
				outBag.put("IDENTITY_TYPE", inv.getGercekTuzel());
				outBag.put("NATIONALITY", inv.getForeignFlg());
				outBag.put("TAX_DEPT", inv.getTaxDept());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}