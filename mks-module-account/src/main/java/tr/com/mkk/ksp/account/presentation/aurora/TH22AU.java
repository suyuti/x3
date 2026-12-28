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
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;

public class TH22AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {
	/**
	 * SERVICE : MKK_TM38_GET_TEMP_INVESTORS_AND_MALIYE
	 * 
	 * @param inBag
	 * @return oBag (Investors in table)
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM38_GET_TEMP_INVESTORS_AND_MALIYE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM38_GET_TEMP_INVESTORS_AND_MALIYE)
 public static CSBag getTempInvestorsAndMaliye(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		final String TH22_OP_TYPE = "TH22";
		try {
			String mbrId = inBag.get("MEMBER_ID").toString();
			String accNo = inBag.get("ACC_NO").toString();
			int pageIndex = inBag.get("PAGE_INDEX").toInteger();
			String opType = inBag.get("OP_TYPE").toString();
			if (pageIndex == 0)
				pageIndex = 1;

			int maxPageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("TH22_MAX_PAGE_SIZE", "20").getKeyValue());

			List invList;
			if (TH22_OP_TYPE.equals(opType))
				invList = AccountUtil.getTempInvestorsForMaliyeOnayRed(mbrId, accNo, ESLESME_DUZELTILECEK, MALIYE_RED, pageIndex, maxPageSize);
			else
				invList = AccountUtil.getTempInvestorsForMaliyeOnayRed(mbrId, accNo, ESLESME_ONAY, MALIYE_SORULACAK, pageIndex, maxPageSize);

			Iterator iter = invList.iterator();
			for (int i = 0; iter.hasNext(); i++) {
				TempInvestor tempInvestor = (TempInvestor) iter.next();
				String taxNo = tempInvestor.getTaxNo();
				oBag.put("TABLE", i, "OID", tempInvestor.getObjid());
				oBag.put("TABLE", i, "HESAP_NO", tempInvestor.getAccMbr().getMbrAccNo());
				oBag.put("TABLE", i, "VERGI_KIMLIK_NO", taxNo);

				String firstName = tempInvestor.getFirstName() == null ? "" : tempInvestor.getFirstName();
				String title = tempInvestor.getTitle() == null ? "" : tempInvestor.getTitle();
				oBag.put("TABLE", i, "ADI", firstName + title);
				String lastName = tempInvestor.getLastName() == null ? "" : tempInvestor.getLastName();
				oBag.put("TABLE", i, "SOYADI", lastName);
				oBag.put("TABLE", i, "DOGUM_TARIHI", tempInvestor.getBirthDate());
				TaxIdentityInfo maliye = MaliyeUtil.maliyeQueryDP(taxNo);
				if (StringUtils.isBlank(maliye.getErrDesc())) {
					firstName = maliye.getFirstName() == null ? "" : maliye.getFirstName();
					title = maliye.getTitle();
					oBag.put("TABLE", i, "MALIYE_ADI", StringUtils.isNotEmpty(firstName) ? firstName : title);
					lastName = maliye.getLastName() == null ? "" : maliye.getLastName();
					oBag.put("TABLE", i, "MALIYE_SOYADI", StringUtils.isEmpty(firstName) ? "" : lastName);
					// oBag.put("TABLE", i, "MALIYE_DOGUM_TARIHI", maliye.getBirthDate());
				}
			}
			oBag.put("HAS_NEXT_PAGE", maxPageSize == invList.size());
		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}

	/**
	 * SERVICE : MKK_TM38_CONFIRM_TAXNO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM38_CONFIRM_TAXNO)
 public static CSBag confirmTaxNo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CONFIRM_TAXNO);

			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....
			spIn.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());

			spIn.setServiceName(MksServiceEnum.ACCOUNT_CONFIRM_TAXNO);
			int size = inBag.getSize("TABLE");
			boolean isChecked = false;
			StringBuilder strResultBuffer = new StringBuilder();
			String strMessage = "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.\n";
			for (int i = 0; i < size; i++) {
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					isChecked = true;
					spIn.put("TEMP_INV_OID", inBag.get("TABLE", i, "OID").toString());
					spIn.put("ACC_NO", inBag.get("TABLE", i, "HESAP_NO").toString());
					spIn.put("OP_TYPE", inBag.get("OP_TYPE").toString());
					// SERVICE CALL
					try {
						ServiceExecuter.executeInNewTx(spIn);
						strResultBuffer.append("Hesap No : " + inBag.get("TABLE", i, "HESAP_NO").toString() + " Onaylandı.\n");
					}
					catch (KSPException e) {
						strResultBuffer.append("Hesap No : " + inBag.get("TABLE", i, "HESAP_NO").toString() + " " +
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
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_CANCEL_TAXNO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_CANCEL_TAXNO)
 public static CSBag cancelTaxNo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_TAXNO);

			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....
			spIn.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());

			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_TAXNO);
			int size = inBag.getSize("TABLE");
			boolean isChecked = false;
			StringBuilder strResultBuffer = new StringBuilder();
			String strMessage = "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.\n";
			for (int i = 0; i < size; i++) {
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					isChecked = true;
					spIn.put("TEMP_INV_OID", inBag.get("TABLE", i, "OID").toString());
					spIn.put("ACC_NO", inBag.get("TABLE", i, "HESAP_NO").toString());
					// SERVICE CALL
					try {
						ServiceExecuter.executeInNewTx(spIn);
						strResultBuffer.append("Hesap No : " + inBag.get("TABLE", i, "HESAP_NO").toString() + " Reddedildi.\n");
					}
					catch (KSPException e) {
						strResultBuffer.append("Hesap No : " + inBag.get("TABLE", i, "HESAP_NO").toString() + " " +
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
			handleException(e);
		}

		return outBag;
	}
}