/*
 * Created on 06.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.mernis.MaliyeUtil;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;

public class TH148AU_DZ extends AuroraScreenUI implements KSPConstants, ErrorConstants {
	/**
	 * MKK_TH148AU_DZ_GET_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH148AU_DZ_GET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH148AU_DZ_GET_LIST)
 public static CSBag getTempInvWoAcc(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		final String TH22_OP_TYPE = "TH22";
		try {
			String mbrId = inBag.get("MEMBER_ID").toString();
			int pageIndex = inBag.get("PAGE_INDEX").toInteger();
			String opType = inBag.get("OP_TYPE").toString();
			if (pageIndex == 0)
				pageIndex = 1;

			List invList;
			if (TH22_OP_TYPE.equals(opType))
				invList = AccountUtil.getTempInvWoAccForMaliyeOnayRed(mbrId, ESLESME_DUZELTILECEK, MALIYE_RED, pageIndex);
			else
				invList = AccountUtil.getTempInvWoAccForMaliyeOnayRed(mbrId, ESLESME_ONAY, MALIYE_SORULACAK, pageIndex);

			Iterator iter = invList.iterator();
			for (int i = 0; iter.hasNext(); i++) {
				TempInvWithoutAccount tempInvWoAcc = (TempInvWithoutAccount) iter.next();
				String taxNo = tempInvWoAcc.getTaxNo();
				String firstName = tempInvWoAcc.getFirstName() == null ? "" : tempInvWoAcc.getFirstName();
				String title = tempInvWoAcc.getTitle() == null ? "" : tempInvWoAcc.getTitle();
				String lastName = tempInvWoAcc.getLastName() == null ? "" : tempInvWoAcc.getLastName();
				oBag.put("TABLE", i, "OID", tempInvWoAcc.getObjid());
				oBag.put("TABLE", i, "VERGI_KIMLIK_NO", taxNo);
				oBag.put("TABLE", i, "ADI", firstName + title);
				oBag.put("TABLE", i, "SOYADI", lastName);
				oBag.put("TABLE", i, "DOGUM_TARIHI", MKKDateTimeUtil.formatAsMKKDate(tempInvWoAcc.getBirthDate()));
				TaxIdentityInfo maliye = MaliyeUtil.maliyeQueryDP(taxNo);
				if (StringUtils.isEmpty(maliye.getErrDesc())) {
					firstName = maliye.getFirstName() == null ? "" : maliye.getFirstName();
					title = maliye.getTitle();
					lastName = maliye.getLastName() == null ? "" : maliye.getLastName();
					oBag.put("TABLE", i, "MALIYE_OID", "");
					oBag.put("TABLE", i, "MALIYE_ADI", firstName + title);
					oBag.put("TABLE", i, "MALIYE_SOYADI", StringUtils.isEmpty(title) ? lastName : "");
					oBag.put("TABLE", i, "MALIYE_DOGUM_TARIHI", "");
				}
			}
			oBag.put("HAS_NEXT_PAGE", AccountConstants.MALIYE_MAX_QUERY_RESULT == invList.size());
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}

		return oBag;
	}

	/**
	 * MKK_TH148AU_DZ_APPROVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH148AU_DZ_APPROVE)
 public static CSBag approveTaxNo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_APPROVE_TAXNO_WO_ACC);
			spIn.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
			spIn.setServiceName(MksServiceEnum.ACCOUNT_APPROVE_TAXNO_WO_ACC);
			int size = inBag.getSize("TABLE");
			boolean isChecked = false;
			StringBuilder strResultBuffer = new StringBuilder();
			String strMessage = "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.\n";
			for (int i = 0; i < size; i++) {
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					isChecked = true;
					spIn.put("TEMP_INV_WO_ACC_OID", inBag.get("TABLE", i, "OID").toString());
					spIn.put("OP_TYPE", inBag.get("OP_TYPE").toString());
					try {
						ServiceExecuter.executeInNewTx(spIn);
						strResultBuffer.append("Vergi No : " + inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString() + " Onaylandı.\n");
					}
					catch (KSPException e) {
						strResultBuffer.append("Vergi No : " + inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString() + " " +
								e.getCode() + ":" + new ErrorCodeModel().findByErrorCode(e.getCode()).getErrorDesc() + "\n");
					}
				}
			}

			if (isChecked) {
				createScreenMessage(outBag, strMessage + strResultBuffer.toString());
			}
			else {
				createScreenMessage(outBag, "Tablodan kayıt seçilmelidir.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}

		return outBag;
	}

	/**
	 * MKK_TH148AU_DZ_CANCEL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH148AU_DZ_CANCEL)
 public static CSBag cancelTaxNo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_TAXNO_WO_ACC);
			spIn.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_TAXNO_WO_ACC);
			int size = inBag.getSize("TABLE");
			boolean isChecked = false;
			StringBuilder strResultBuffer = new StringBuilder();
			String strMessage = "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.\n";
			for (int i = 0; i < size; i++) {
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					isChecked = true;
					spIn.put("TEMP_INV_WO_ACC_OID", inBag.get("TABLE", i, "OID").toString());
					try {
						ServiceExecuter.executeInNewTx(spIn);
						strResultBuffer.append("Vergi No : " + inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString() + " Reddedildi.\n");
					}
					catch (KSPException e) {
						strResultBuffer.append("Vergi No : " + inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString() + " " +
								e.getCode() + ":" + new ErrorCodeModel().findByErrorCode(e.getCode()).getErrorDesc() + "\n");
					}
				}
			}
			if (isChecked) {
				createScreenMessage(outBag, strMessage + strResultBuffer.toString());
			}
			else {
				createScreenMessage(outBag, "Tablodan kayıt seçilmelidir.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}
		return outBag;
	}

}
