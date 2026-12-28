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
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author fseyhan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH149AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * MKK_TH149AU_GET_ADDRESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH149AU_GET_ADDRESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH149AU_GET_ADDRESS)
 public static CSBag getTempAddrWoAcc(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		try {
			TempInvWithoutAccount tempInvWoAcc = null;
			String tempInvOid = inBag.get("TEMP_INV_OID").toString();
			tempInvWoAcc = AccountUtil.getTempInvWoAccByOid(tempInvOid);

			if (tempInvWoAcc != null) {
				Iterator addList = tempInvWoAcc.getAddress().iterator();
				while (addList.hasNext()) {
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
	 * MKK_TH149AU_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH149AU_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH149AU_LIST)
 public static CSBag getTempInvWoAccList(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		try {
			String mbrId = inBag.get("MEMBER_ID").toString();
			String processType = inBag.get("PROCESS_TYPE").toString();
			List list = null;
			int pageIndex = inBag.get("PAGE_INDEX").toInteger();

			if (processType.equals("ONAYLI")) {
				list = AccountUtil.getTempInvWoAccList(mbrId, AccountConstants.OP_STAT_ON, pageIndex);
			}
			else if (processType.equals("HATALI")) {
				list = AccountUtil.getTempInvWoAccList(mbrId, AccountConstants.OP_STAT_DZ, pageIndex);
			}
			else if (processType.equals("HEPSI")) {
				list = AccountUtil.getTempInvWoAccList(mbrId, AccountConstants.OP_STAT_GR, AccountConstants.OP_STAT_DG, pageIndex);
			}
			else if (processType.equals("GIRIS")) {
				list = AccountUtil.getTempInvWoAccList(mbrId, AccountConstants.OP_STAT_GR, pageIndex);
			}
			else if (processType.equals("DUZELT")) {
				list = AccountUtil.getTempInvWoAccList(mbrId, AccountConstants.OP_STAT_DG, pageIndex);
			}
			if (null != list) {
				oBag.put("HAS_NEXT_PAGE", AccountConstants.MALIYE_MAX_QUERY_RESULT == list.size());
				for (int i = 0; i < list.size(); i++) {
					TempInvWithoutAccount tempInvWoAcc = (TempInvWithoutAccount) list.get(i);
					oBag.put("TABLE", i, "MERNIS", tempInvWoAcc.getInvStat());
					oBag.put("TABLE", i, "MALIYE", tempInvWoAcc.getMaliyeStat());
					oBag.put("TABLE", i, "ONLINE_CHECK", tempInvWoAcc.getOnlineCheck());
					oBag.put("TABLE", i, "OID", tempInvWoAcc.getObjid());
					oBag.put("TABLE", i, "DOGUM_TARIHI", MKKDateTimeUtil.formatAsMKKDate(tempInvWoAcc.getBirthDate()));
					oBag.put("TABLE", i, "DOGUM_YERI", tempInvWoAcc.getBirthPlace());
					oBag.put("TABLE", i, "ULKE", tempInvWoAcc.getCountry() != null ? tempInvWoAcc.getCountry().getCountryCode() : "");
					oBag.put("TABLE", i, "BABA_ADI", tempInvWoAcc.getFatherName());
					oBag.put("TABLE", i, "ADI", tempInvWoAcc.getFirstName());
					oBag.put("TABLE", i, "UYRUK", tempInvWoAcc.getForeignFlg());
					oBag.put("TABLE", i, "CINSIYETI", tempInvWoAcc.getGender());
					oBag.put("TABLE", i, "KIMLIK_TIPI", tempInvWoAcc.getGercekTuzel());
					oBag.put("TABLE", i, "TC_KIMLIK_NO", tempInvWoAcc.getMernis() != null ? tempInvWoAcc.getMernis().toString() : "");
					oBag.put("TABLE", i, "KIMLIK_SERI_NO", tempInvWoAcc.getIdSerialNo());
					oBag.put("TABLE", i, "SOYADI", tempInvWoAcc.getLastName());
					oBag.put("TABLE", i, "ANNE_ADI", tempInvWoAcc.getMotherName());
					oBag.put("TABLE", i, "MKK_SICIL_NO", tempInvWoAcc.getRegNoOid());
					oBag.put("TABLE", i, "SEKTOR", tempInvWoAcc.getSector() != null ? tempInvWoAcc.getSector().getSectorDesc() : "");
					oBag.put("TABLE", i, "ALT_SEKTOR",
							tempInvWoAcc.getSubSector() != null ? tempInvWoAcc.getSubSector().getSubSectorDesc() + "" : "");
					oBag.put("TABLE", i, "SWIFT_KODU", tempInvWoAcc.getLei());
					oBag.put("TABLE", i, "VERGI_KIMLIK_NO", tempInvWoAcc.getTaxNo());
					oBag.put("TABLE", i, "VERGI_DAIRESI", tempInvWoAcc.getTaxDept());
					oBag.put("TABLE", i, "MUKELLEF_TURU", tempInvWoAcc.getTaxpayerType());
					oBag.put("TABLE", i, "UNVANI", tempInvWoAcc.getTitle());
					oBag.put("TABLE", i, "MERNIS_STAT_REASON", tempInvWoAcc.getMernisStatReason());
					oBag.put("TABLE", i, "MEMBER_ID", tempInvWoAcc.getMember().getMbrId());
					oBag.put("TABLE", i, "MK_FLAG", tempInvWoAcc.getMkFlag());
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
	 * MKK_TH149AU_PROCESS_APPROVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH149AU_PROCESS_APPROVE)
 public static CSBag processApprove(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_TH148_APPROVE_INV_WO_ACC);

			spIn.put("SENDER", inBag.get("SENDER").toString());
			int size = inBag.getSize("TABLE");
			boolean isChecked = false;
			for (int i = 0; i < size; i++) {
				spIn.setServiceName(MksServiceEnum.ACCOUNT_APPROVE_INVESTOR);
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean() && StringUtils.isNotBlank(inBag.get("TABLE", i, "OID").toString())) {
					isChecked = true;
					spIn.put("TEMP_INV_WO_ACC_OID", inBag.get("TABLE", i, "OID").toString());
					ServiceExecuter.execute(spIn);
				}
			}
			if (isChecked) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Lütfen geçerli bir kayıt seçiniz!");
			}

		}
		catch (Exception e) {
			handleException(e);

		}
		return outBag;
	}

	/**
	 * MKK_TH149AU_PROCESS_CANCEL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH149AU_PROCESS_CANCEL)
 public static CSBag processCancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_TH148_CANCEL_INV_WO_ACC);
			spIn.put("SENDER", inBag.get("SENDER").toString());
			boolean isChecked = false;
			int size = inBag.getSize("TABLE");
			for (int i = 0; i < size; i++) {
				spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_INVESTOR);
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean() && StringUtils.isNotBlank(inBag.get("TABLE", i, "OID").toString())) {
					isChecked = true;
					spIn.put("TEMP_INV_WO_ACC_OID", inBag.get("TABLE", i, "OID").toString());
					ServiceExecuter.execute(spIn);
				}
			}
			if (isChecked) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Lütfen geçerli bir kayıt seçiniz!");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);

		}
		return outBag;
	}

}
