/*
 * Created on 06.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Investor;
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

/**
 * @author fseyhan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH21AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : ACCOUNT_ACCOUNT_IDENTITY_CANCEL_LIST
	 * 
	 * @param inBag
	 * @return oBag (Investors in table)
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_ACCOUNT_IDENTITY_CANCEL_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_ACCOUNT_IDENTITY_CANCEL_LIST)
 public static CSBag getAccIdentityCancelList(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		try {

			List invList = AccountUtil.getAccIdentityCancelList(AccountConstants.AP_FLAG_A, AccountConstants.OP_STAT_GR);
			for (int i = 0; i < invList.size(); i++) {
				Object[] row = (Object[]) invList.get(i);
				Investor investor = (Investor) row[0];
				BigDecimal partnerPct = new BigDecimal(row[1].toString());
				Date matchDate = (Date) row[2];

				oBag.put("TABLE", i, "MBR_ID", row[3].toString());
				oBag.put("TABLE", i, "MBR_ACC_NO", row[4].toString());
				oBag.put("TABLE", i, "OID", row[5].toString());
				oBag.put("TABLE", i, "DOGUM_TARIHI", investor.getBirthDate());
				oBag.put("TABLE", i, "DOGUM_YERI", investor.getBirthPlace());
				oBag.put("TABLE", i, "ULKE", investor.getCountry() != null ? investor.getCountry().getCountryCode() : "");
				oBag.put("TABLE", i, "BABA_ADI", investor.getFatherName());
				oBag.put("TABLE", i, "ADI", investor.getFirstName());
				oBag.put("TABLE", i, "UYRUK", investor.getForeignFlg());
				oBag.put("TABLE", i, "CINSIYETI", investor.getGender());
				oBag.put("TABLE", i, "KIMLIK_TIPI", investor.getGercekTuzel());
				oBag.put("TABLE", i, "TC_KIMLIK_NO", investor.getMernis() != null ? investor.getMernis().toString() : "");
				oBag.put("TABLE", i, "KIMLIK_SERI", investor.getIdSerial());
				oBag.put("TABLE", i, "KIMLIK_SERI_NO", investor.getIdSerialNo());
				oBag.put("TABLE", i, "SOYADI", investor.getLastName());
				oBag.put("TABLE", i, "ANNE_ADI", investor.getMotherName());
				oBag.put("TABLE", i, "MKK_SICIL_NO", investor.getRegistryNo());
				oBag.put("TABLE", i, "SEKTOR", investor.getSector() != null ? investor.getSector().getSectorCode() : "");
				oBag.put("TABLE", i, "ALT_SEKTOR", investor.getSubSector() != null ? investor.getSubSector().getSubSectorCode() + "" : "");
				oBag.put("TABLE", i, "SEKTOR_DESC", investor.getSector() != null ? investor.getSector().getSectorDesc() : "");
				oBag.put("TABLE", i, "ALT_SEKTOR_DESC", investor.getSubSector() != null ? investor.getSubSector().getSubSectorDesc() + "" : "");
				oBag.put("TABLE", i, "SWIFT_KODU", investor.getLei());
				oBag.put("TABLE", i, "VERGI_KIMLIK_NO", investor.getTaxNo());
				oBag.put("TABLE", i, "VERGI_DAIRESI", investor.getTaxDept());
				oBag.put("TABLE", i, "MUKELLEF_TURU", investor.getTaxpayerType());
				oBag.put("TABLE", i, "UNVANI", investor.getTitle());
				oBag.put("TABLE", i, "ORTAKLIK_ORANI", partnerPct.toString());
				if (matchDate != null) {
					oBag.put("TABLE", i, "MATCH_DATE", MKKDateTimeUtil.formatAsDateTimeSlash(matchDate));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}

	/**
	 * SERVICE : ACCOUNT_CANCEL_ACCOUNT_IDENTITY_ENTRY
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_ACCOUNT_IDENTITY_CANCEL)
 public static CSBag processAccIdentityCancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_ACCOUNT_IDENTITY_APPROVE);

			boolean isChecked = false;
			int size = inBag.getSize("TABLE");
			String mbrIdAccNo = "";
			String tempMbrIdAccNo = "";
			for (int i = 0; i < size; i++) {
				mbrIdAccNo = inBag.get("TABLE", i, "MBR_ID").toString() + inBag.get("TABLE", i, "MBR_ACC_NO").toString();
				if (inBag.get("TABLE", i, "SECILI").toBoolean() && !mbrIdAccNo.equals(tempMbrIdAccNo)) {
					tempMbrIdAccNo = mbrIdAccNo;
					isChecked = true;
					spIn.put("OBJID", inBag.get("TABLE", i, "OID").toString());
					spIn.put("MEMBER_ID", inBag.get("TABLE", i, "MBR_ID").toString());
					spIn.put("MBR_ACC_NO", inBag.get("TABLE", i, "MBR_ACC_NO").toString());
					spIn.put("PROCESS_TYPE", inBag.get("PROCESS_TYPE").toString());
					spIn.put("CONTROL_FLAG", inBag.get("CONTROL_FLAG").toString());
					spIn.put("CHANNEL", inBag.get("CHANNEL").toString());
					spIn.put("ORDER_INDEX", i);
					spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_ACCOUNT_IDENTITY_DISPATCHER);
					ServiceExecuter.executeInNewTx(spIn);
				}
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
}
