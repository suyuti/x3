/*
 * Created on 17.Mar.2004
 * 
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

public class TH70AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR20_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = null;
		try {
			// mesajın ms10 a gönderilmesi
			SP spAccesControl = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_INSERT_SUB_ACC);

			spin = createSP(inBag);
			spin.putAll(spAccesControl);

			spin.setServiceName(MksServiceEnum.ACCOUNT_OPEN_SUB_ACC);

			ServiceExecuter.executeInNewTx(spin);

			createScreenMessage(outBag, "Mesajınız " + spin.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR20_UPDATE)
 public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = null;
		try {
			// mesajın ms10 a gönderilmesi
			SP spAccesControl = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_DELETE_SUB_ACC);

			spin = createSP(inBag);
			spin.putAll(spAccesControl);

			spin.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_SUB_ACC);

			ServiceExecuter.executeInNewTx(spin);

			createScreenMessage(outBag, "Mesajınız " + spin.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR20_DELETE)
 public static CSBag delete(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = null;
		try {
			// mesajın ms10 a gönderilmesi
			SP spAccesControl = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_DELETE_SUB_ACC);

			spin = createSP(inBag);
			spin.putAll(spAccesControl);

			spin.setServiceName(MksServiceEnum.ACCOUNT_DELETE_SUB_ACC);

			ServiceExecuter.executeInNewTx(spin);

			createScreenMessage(outBag, "Mesajınız " + spin.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	protected static final SP createSP(CSBag inBag) throws CSException {
		SP spin = new SP();
		try {
			spin.put("ORDER_INDEX", "0");
			spin.put("SubAccCode", inBag.get("SUB_ACC_CODE").toString());
			spin.put("SubAccCodeDesc", inBag.get("SUB_ACC_DESC").toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return spin;
	}

	protected void validate(CSBag inbag) throws CSException {
	}

	/**
	 * SERVICE : MKK_TM24_LIST_SUBACC_FOR_TABLE
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR20_LIST_SUBACC_FOR_TABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PR20_LIST_SUBACC_FOR_TABLE)
 public static CSBag listSubAccountForTable(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP outSp = AccountUtil.getAllSubAccounts(null);

			for (int i = 0; i < outSp.getSize("SUBACCOUNTS"); ++i) {
				outBag.put("TABLE", i, "SUB_ACC_CODE", outSp.getAsString("SUBACCOUNTS", i, "SUB_ACC_CODE"));
				outBag.put("TABLE", i, "SUB_ACC_DESC", outSp.getAsString("SUBACCOUNTS", i, "SUB_ACC_DESC"));
				outBag.put("TABLE", i, "OBJID", outSp.getAsString("SUBACCOUNTS", i, "SUB_ACC_OID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}