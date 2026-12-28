/*
 * Created on 06.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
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

/**
 * @author tyildirim
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH134AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {
	/**
	 * SERVICE : MKK_TH132_GET_QUALIFY_INVS_BY_STATUS_CODE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH134_GET_QUALIFY_INVS_APPROVE_CANCEL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH134_GET_QUALIFY_INVS_APPROVE_CANCEL)
 public static CSBag processOrder_GET_QUALIFY_INVS_APPROVE_CANCEL(CSBag inBag) throws CSException {
		CSBag outBag;
		SP spIn = new SP();
		try {

			spIn.put("STATUS_CODE", inBag.get("STATUS_CODE").toString());
			spIn.put("MBR_ID", inBag.get("MBR_ID").toString());
			spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS_APPROVE_CANCEL);
			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(spIn));
			outBag.copyTo(inBag);

		}
		catch (Exception e) {
			handleException(e);
		}
		return addMbrIdandAccNo(inBag);
	}

	/**
	 * SERVICE : MKK_TH128_UPDATE_CHR_MBR_CODE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH134_APPROVE_DELETE_QUALIFY_INVS)
 public static CSBag processOrder_APPROVE_DELETE_QUALIFY_INVS(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn;
		try {
			String userCode = inBag.get("SENDER").toString();
			String mbrID = inBag.get("MBR_ID").toString();
			spIn = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_ACCEPT_NEW_DELETE_QUALIFY_INVS);
			if (spIn.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının bu işleme yetkisi olmalıdır.");
			}
			spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_ACCEPT_NEW_DELETE_QUALIFY_INVS);
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			validate_QUALIFY_INVS(inBag);
			spIn.put("QUALIFICATION_STAT", PASIF);
			spIn.put("STATUS_CODE", QUALIFY_INVS_SILME_ONAY);
			spIn.put("STATUS_CODE_SEARCH", QUALIFY_INVS_SILME_GIRIS);
			spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_QUALIFY_INVS);
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TH128_UPDATE_CHR_MBR_CODE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH134_APPROVE_QUALIFY_INVS)
 public static CSBag processOrder_APPROVE_ENTRY_QUALIFY_INVS(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms128 a gönderilmesi
			String userCode = inBag.get("SENDER").toString();
			String mbrID = inBag.get("MBR_ID").toString();
			SP spIn = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_ACCEPT_QUALIFY_INVS);
			if (spIn.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının bu işleme yetkisi olmalıdır.");
			}
			spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_ACCEPT_QUALIFY_INVS);
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			validate_QUALIFY_INVS(inBag);
			spIn.put("QUALIFICATION_STAT", AKTIF);
			spIn.put("STATUS_CODE", ONAY);
			spIn.put("STATUS_CODE_SEARCH", QUALIFY_INVS_GIRIS);
			spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_QUALIFY_INVS);
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH134_CANCEL_QUALIFY_INVS)
 public static CSBag processOrder_CANCEL_QUALIFY_INVS(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms128 a gönderilmesi
			String userCode = inBag.get("SENDER").toString();
			String mbrID = inBag.get("MBR_ID").toString();
			SP spIn = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CANCEL_QUALIFY_INVS);
			if (spIn.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının bu işleme yetkisi olmalıdır.");
			}
			spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_QUALIFY_INVS);
			validate_QUALIFY_INVS(inBag);
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_QUALIFY_INVS);
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static CSBag addMbrIdandAccNo(CSBag bag) throws CSException {

		for (int i = 0; i < bag.getSize("LIST"); i++) {
			bag.put("LIST", i, "MBR_ID", bag.get("MEMBER_ID").toString());
			bag.put("LIST", i, "MBR_ACC_NO", bag.get("ACC_NO").toString());
		}

		return bag;
	}

	public static void validate_QUALIFY_INVS(CSBag csBag) throws CSException, KSPException {
		boolean anyRowSelected = false;
		for (int i = 0; i < csBag.getSize("TABLE"); i++) {

			if (csBag.get("TABLE", i, "SELECT").toBoolean())
				anyRowSelected = true;
		}

		if (!anyRowSelected)
			ExceptionHandler.throwCSException("Nitelikli  Yatırımcı Hesap Bilgileri tablosundan en az bir kayıt seçilmelidir.");
	}
}
