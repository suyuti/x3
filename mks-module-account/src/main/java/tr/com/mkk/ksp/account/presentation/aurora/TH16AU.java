/*
 * Created on 06.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

/**
 * @author fseyhan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH16AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : MKK_TM32_GET_TEMP_ADDRESS
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM32_GET_TEMP_ADDRESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM32_GET_TEMP_ADDRESS)
 public static CSBag getTempAddress(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		try {
			TempInvestor tempInvestor = null;
			String tempInvOid = inBag.get("TEMP_INV_OID").toString();
			tempInvestor = AccountUtil.getTempInvestorsByOid(tempInvOid);

			if (tempInvestor != null) {
				Iterator addList = tempInvestor.getAddress().iterator();
				while (addList.hasNext()) {// MAX 2
					TempAddress address = (TempAddress) addList.next();
					City city = CacheHelper.getCacheByOid(address.getCityIdOId(), City.class);
					String cityCode = city != null ? city.getCityCode() : "";
					if (address.getAddressClass().equals(ADRES_IRTIBAT)) {
						oBag.put("ADRES_IRTIBAT_ADRES_TURU", address.getAddressType());
						oBag.put("ADRES_IRTIBAT_ULKE", address.getCountryCode());
						oBag.put("ADRES_IRTIBAT_ADRES1", address.getAddress1());
						oBag.put("ADRES_IRTIBAT_ADRES2", address.getAddress2());
						oBag.put("ADRES_IRTIBAT_ADRES3", address.getAddress3());
						oBag.put("ADRES_IRTIBAT_MAHALLE", address.getWard());
						oBag.put("ADRES_IRTIBAT_SEMT", address.getDistrict());
						oBag.put("ADRES_IRTIBAT_POSTA_KODU", address.getPostalCode());
						oBag.put("ADRES_IRTIBAT_IL", cityCode);
						oBag.put("ADRES_IRTIBAT_ILCE", address.getTownship());
						oBag.put("ADRES_IRTIBAT_YABANCI_IL", address.getCityName());
						oBag.put("ADRES_IRTIBAT_YABANCI_BOLGE", address.getState());
						oBag.put("ADRES_IRTIBAT_CEP_N0", address.getMobile());
						oBag.put("ADRES_IRTIBAT_EMAIL1", address.getEmail1());
						oBag.put("ADRES_IRTIBAT_EMAIL2", address.getEmail2());
						oBag.put("ADRES_IRTIBAT_EMAIL3", address.getEmail3());
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * SERVICE : MKK_TM32_GET_TEMP_ACCMBR
	 * 
	 * @param inBag
	 * @return oBag (TempAccMbr in table)
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM32_GET_TEMP_ACCMBR, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM32_GET_TEMP_ACCMBR)
 public static CSBag getTempAccMbr(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		try {
			String mbrId = inBag.get("MEMBER_ID").toString();
			String accNo = inBag.get("ACC_NO").toString();
			String processType = inBag.get("PROCESS_TYPE").toString();
			List accMbrList = null;
			int pageIndex = inBag.get("PAGE_INDEX").toInteger();

			if (processType.equals("ONAYLI")) {
				accMbrList = AccountUtil.getTempAccInMbList(mbrId, accNo, ESLESME_ONAY, pageIndex);
			}
			else if (processType.equals("HATALI")) {
				accMbrList = AccountUtil.getTempAccInMbList(mbrId, accNo, ESLESME_DUZELTILECEK, pageIndex);
			}
			else if (processType.equals("HEPSI")) {
				accMbrList = AccountUtil.getTempAccInMbList(mbrId, accNo, ESLESME_GIRIS, ESLESME_GUNCELLE, pageIndex);
			}
			else if (processType.equals("GIRIS")) {
				accMbrList = AccountUtil.getTempAccInMbList(mbrId, accNo, ESLESME_GIRIS, pageIndex);
			}
			else if (processType.equals("DUZELT")) {
				accMbrList = AccountUtil.getTempAccInMbList(mbrId, accNo, ESLESME_GUNCELLE, pageIndex);
			}
			if (null != accMbrList) {
				oBag.put("HAS_NEXT_PAGE", AccountConstants.MALIYE_MAX_QUERY_RESULT == accMbrList.size());
				for (int i = 0, j = 0; i < accMbrList.size(); i++) {
					TempAccsInMbr tempAccsInMbr = (TempAccsInMbr) accMbrList.get(i);
					Iterator iterInv = tempAccsInMbr.getInvestors().iterator();
					for (; iterInv.hasNext(); j++) {
						oBag.put("TABLE", j, "ACC_NO", tempAccsInMbr.getMbrAccNo());
						oBag.put("TABLE", j, "MEMBER_ID", tempAccsInMbr.getMbrId());

						TempInvestor tempInvestor = (TempInvestor) iterInv.next();
						// dar mükellef değilse ve null ise boş dar mükellefse
						// evet ya da hayır
						oBag.put("TABLE", j, "MERNIS", tempInvestor.getInvStat());
						oBag.put("TABLE", j, "MALIYE", tempInvestor.getMaliyeStat());
						oBag.put("TABLE", j, "ONLINE_CHECK", tempInvestor.getOnlineCheck());
						oBag.put("TABLE", j, "OID", tempInvestor.getObjid());
						oBag.put("TABLE", j, "DOGUM_TARIHI", tempInvestor.getBirthDate());
						oBag.put("TABLE", j, "DOGUM_YERI", tempInvestor.getBirthPlace());
						oBag.put("TABLE", j, "ULKE", tempInvestor.getCountry() != null ? tempInvestor.getCountry().getCountryCode() : "");
						oBag.put("TABLE", j, "BABA_ADI", tempInvestor.getFatherName());
						oBag.put("TABLE", j, "ADI", tempInvestor.getFirstName());
						oBag.put("TABLE", j, "UYRUK", tempInvestor.getForeignFlg());
						oBag.put("TABLE", j, "CINSIYETI", tempInvestor.getGender());
						oBag.put("TABLE", j, "KIMLIK_TIPI", tempInvestor.getGercekTuzel());
						oBag.put("TABLE", j, "TC_KIMLIK_NO", tempInvestor.getMernis() != null ? tempInvestor.getMernis().toString() : "");
						oBag.put("TABLE", j, "KIMLIK_SERI_NO", tempInvestor.getIdSerialNo());
						oBag.put("TABLE", j, "SOYADI", tempInvestor.getLastName());
						oBag.put("TABLE", j, "ANNE_ADI", tempInvestor.getMotherName());
						oBag.put("TABLE", j, "MKK_SICIL_NO", tempInvestor.getRegistryNo());
						oBag.put("TABLE", j, "SEKTOR", tempInvestor.getSector() != null ? tempInvestor.getSector().getSectorDesc() : "");
						oBag.put("TABLE", j, "ALT_SEKTOR",
								tempInvestor.getSubSector() != null ? tempInvestor.getSubSector().getSubSectorDesc() + "" : "");
						oBag.put("TABLE", j, "SWIFT_KODU", tempInvestor.getLei());
						oBag.put("TABLE", j, "VERGI_KIMLIK_NO", tempInvestor.getTaxNo());
						oBag.put("TABLE", j, "VERGI_DAIRESI", tempInvestor.getTaxDept());
						oBag.put("TABLE", j, "MUKELLEF_TURU", tempInvestor.getTaxpayerType());
						oBag.put("TABLE", j, "UNVANI", tempInvestor.getTitle());
						oBag.put("TABLE", j, "ORTAKLIK_ORANI", tempInvestor.getPartnerPct() != null ? tempInvestor.getPartnerPct().toString() : "");
						oBag.put("TABLE", j, "MERNIS_STAT_REASON", tempInvestor.getMernisStatReason());
						oBag.put("TABLE", j, "MK_FLAG", tempInvestor.getMkFlag());
					}
				}
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return oBag;
	}

	/**
	 * SERVICE : MKK_TM32_MATCHING_CONFIRM
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM32_MATCHING_CONFIRM)
 public static CSBag matchingConfirm(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_MATCHING_CONFIRM);
			// MESAJIN İŞLENMESİ
			int size = inBag.getSize("TABLE");
			boolean isChecked = false;
			HashMap map = new HashMap();
			for (int i = 0; i < size; i++) {
				spIn.setServiceName(MksServiceEnum.ACCOUNT_MATCHING_CONFIRM);
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					isChecked = true;

					String mapKey = inBag.get("TABLE", i, "MEMBER_ID").toString() + "+" + inBag.get("TABLE", i, "ACC_NO").toString();
					if (!map.containsKey(mapKey)) {
						map.put(mapKey, null);
						spIn.put("MEMBER_ID", inBag.get("TABLE", i, "MEMBER_ID").toString());
						spIn.put("ACC_NO", inBag.get("TABLE", i, "ACC_NO").toString());
						// ServiceExecuter.executeInNewTx(spIn);
						ServiceExecuter.execute(spIn);
					}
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

	/**
	 * SERVICE : MKK_TM32_MATCHING_CANCEL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM32_MATCHING_CANCEL)
 public static CSBag matchingCancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_MATCHING_CANCEL);
			String mbrId = "";
			String accNo = "";
			boolean isChecked = false;
			HashSet setMbrIdAccNo = new HashSet();
			int size = inBag.getSize("TABLE");
			for (int i = 0; i < size; i++) {
				spIn.setServiceName(MksServiceEnum.ACCOUNT_MATCHING_CANCEL);
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					mbrId = inBag.get("TABLE", i, "MEMBER_ID").toString();
					accNo = inBag.get("TABLE", i, "ACC_NO").toString();
					if (!setMbrIdAccNo.contains(mbrId + accNo)) {
						isChecked = true;
						setMbrIdAccNo.add(mbrId + accNo);
						spIn.put("MEMBER_ID", mbrId);
						spIn.put("ACC_NO", accNo);
						// SERVICE CALL
						// ServiceExecuter.executeInNewTx(spIn);
						ServiceExecuter.execute(spIn);
					}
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

	/**
	 * SERVICE : ACCOUNT_TH16_CHANGE_OP_STAT
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH16_CHANGE_OP_STAT)
 public static CSBag changeOpStat(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_ACCOUNT_CHANGE_OP_STAT);
			String mbrId = "";
			String accNo = "";
			boolean isChecked = false;
			boolean isValid = false;
			HashSet setMbrIdAccNo = new HashSet();
			int size = inBag.getSize("TABLE");
			for (int i = 0; i < size; i++) {
				spIn.setServiceName(MksServiceEnum.ACCOUNT_CHANGE_OP_STAT);
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					isChecked = true;
					mbrId = inBag.get("TABLE", i, "MEMBER_ID").toString();
					accNo = inBag.get("TABLE", i, "ACC_NO").toString();
					String maliyeStat = inBag.get("TABLE", i, "MALIYE").toString();
					String mernisStat = inBag.get("TABLE", i, "MERNIS").toString();
					if (!setMbrIdAccNo.contains(mbrId + accNo) &&
							(MALIYE_RED.equals(maliyeStat) || MERNIS_RED.equals(mernisStat))) {
						isValid = true;
						setMbrIdAccNo.add(mbrId + accNo);
						spIn.put("MEMBER_ID", mbrId);
						spIn.put("ACC_NO", accNo);
						// SERVICE CALL
						// ServiceExecuter.executeInNewTx(spIn);
						ServiceExecuter.execute(spIn);
					}
				}
			}
			if (isValid) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else if (isChecked) {
				createScreenMessage(outBag, "Seçilen kayıtların arasında hatalı kayıt ('Maliye Red' ya da 'Mernis Red' durumunda olan) yok.");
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
