package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_OID;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;

public class US14AU extends AuroraScreenUI {

	/**
	 * Yeni ISIN detay ekleme Service: MKK_US14_CREATE_NEW_ISIN_DETAIL_LOG
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US14_CREATE_NEW_ISIN_DETAIL_LOG)
 public static CSBag createNewISINDetailLog(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout;
		try {
			if (MKKDateTimeUtil.parseMKKDateFormattedString(inBag.get("LAST_DEPOSIT_DATE").toString()).before(new MKKDateTime().getDateTime()))
				throw new KSPException(ErrorConstants.US42_errorCode, "Son depolama tarihi güncel tarihinden büyük olmalıdır. ");

			if (!inBag.get("HARVERST_DATE").toString().equals("") && (Integer.parseInt(inBag.get("LAST_DEPOSIT_DATE").toString()) <= Integer
					.parseInt(inBag.get("HARVERST_DATE").toString() + "0101")
					|| (inBag.get("HARVERST_DATE").toString() + "0101").equals(inBag.get("LAST_DEPOSIT_DATE").toString())))
				throw new KSPException(ErrorConstants.US39_errorCode, "Hasat dönemi, son depolama tarihinden küçük olmalıdır.");

			String secTypeCode = inBag.get("SEC_TYPE_CODE").toString();
			boolean isOnlyActive = inBag.get("ONLY_ACTIVE").toBoolean();

			if (StringUtils.isBlank(inBag.get("COMM_TYPE_OID").toString()) && USUtil.getCommodityType(secTypeCode, isOnlyActive).getSize("COMMODITY_TYPE") > 0)
				throw new KSPException(ErrorConstants.US76_errorCode, "Tip/Çeşit/Bölge bilgisi dolu olmalıdır");

			if (StringUtils.isBlank(inBag.get("COMM_CLASS_OID").toString()) && USUtil.getCommodityClass(inBag.get("COMM_TYPE_OID").toString(), isOnlyActive).getSize("COMMODITY_CLASS") > 0)
				throw new KSPException(ErrorConstants.US77_errorCode, "Sınıf bilgisi dolu olmalıdır");

			if (StringUtils.isBlank(inBag.get("COMM_GROUP_OID").toString()) && USUtil.getCommodityGroup(inBag.get("COMM_TYPE_OID").toString(), isOnlyActive).getSize("COMMODITY_GROUP") > 0)
				throw new KSPException(ErrorConstants.US78_errorCode, "Grup/Çırçırlama Yöntemi/Boy bilgisi dolu olmalıdır");

			// US14_EXC_SUB_TYPE isimli genel parametrede belirtilen türler için US79 hatası verilmeyecek
			String secTypeCodeParamValue = CacheUtil.getGeneralParamValue("US14_EXC_SUB_TYPE", "");
			List<String> secTypeCodeList = Arrays.asList(secTypeCodeParamValue.split(","));
			if (!secTypeCodeList.contains(secTypeCode) && StringUtils.isBlank(inBag.get("COMM_SUBGROUP_OID").toString())
			        && StringUtils.isNotBlank(inBag.get("COMM_GROUP_OID").toString())
			        && USUtil.getCommoditySubGroup(inBag.get("COMM_GROUP_OID").toString(), isOnlyActive).getSize("COMMODITY_SUBGROUP") > 0)
				throw new KSPException(ErrorConstants.US79_errorCode, "Alt Grup bilgisi dolu olmalıdır");

			spout = createMessage(inBag, KSPConstants.ELUS, USConstants.PURPOSE_ELUS_US14_NEW_ISIN_DETAIL);

			SP isinDetSP = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spout);
			isinDetSP.putAll(spout);
			isinDetSP.put("ORDER_INDEX", 1);
			isinDetSP.setServiceName(MksServiceEnum.ELUS_CREATE_NEW_ISIN_DETAIL_LOG);
			ServiceExecuter.execute(isinDetSP);

			createSuccessScreenMessage(outBag, spout.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * ürün detay getirir Service: MKK_US14_GET_COMMODITY_TYPE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US14_GET_COMMODITY_TYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US14_GET_COMMODITY_TYPE)
	public static CSBag getCommodityType(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			boolean isOnlyActive = inBag.existsBagKey("ONLY_ACTIVE") ? inBag.get("ONLY_ACTIVE").toBoolean() : false;
			String secTypeCode = inBag.existsBagKey("SEC_TYPE_CODE") ? inBag.get("SEC_TYPE_CODE").toString() : "";
			outBag = SPUtil.copySPIntoCSBag(USUtil.getCommodityType(secTypeCode, isOnlyActive));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * ürün detay getirir Service: MKK_US14_GET_COMMODITY_TYPE_COMBO_DATA
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US14_GET_COMMODITY_TYPE_COMBO_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US14_GET_COMMODITY_TYPE_COMBO_DATA)
	public static CSBag getCommodityTypeComboData(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String secTypeOid    = inBag.existsBagKey(PARAM_KEY_SEC_TYPE_OID) ? inBag.get(PARAM_KEY_SEC_TYPE_OID).toString() : "";
			outBag = SPUtil.copySPIntoCSBag(USUtil.getCommodityTypeList(secTypeOid, true));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * ürün detay getirir Service: MKK_US14_GET_COMMODITY_CLASS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US14_GET_COMMODITY_CLASS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US14_GET_COMMODITY_CLASS)
	public static CSBag getCommodityClass(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			boolean isOnlyActive = inBag.existsBagKey("ONLY_ACTIVE") ? inBag.get("ONLY_ACTIVE").toBoolean() : true;
			String commTypeOid = inBag.existsBagKey("COMM_TYPE_OID") ? inBag.get("COMM_TYPE_OID").toString() : "";
			outBag = SPUtil.copySPIntoCSBag(USUtil.getCommodityClass(commTypeOid, isOnlyActive));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * ürün grubunu getirir Service: MKK_US14_GET_COMMODITY_GROUP
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US14_GET_COMMODITY_GROUP, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US14_GET_COMMODITY_GROUP)
 public static CSBag getCommodityGroup(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			boolean isOnlyActive = inBag.existsBagKey("ONLY_ACTIVE") ? inBag.get("ONLY_ACTIVE").toBoolean() : true;
			String commTypeOid = inBag.existsBagKey("COMM_TYPE_OID") ? inBag.get("COMM_TYPE_OID").toString() : "";
			outBag = SPUtil.copySPIntoCSBag(USUtil.getCommodityGroup(commTypeOid, isOnlyActive));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * ürün alt grubunu getirir Service: MKK_US14_GET_COMMODITY_SUBGROUP
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US14_GET_COMMODITY_SUBGROUP, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US14_GET_COMMODITY_SUBGROUP)
 public static CSBag getCommoditySubGroup(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			boolean isOnlyActive = inBag.existsBagKey("ONLY_ACTIVE") ? inBag.get("ONLY_ACTIVE").toBoolean() : true;
			String groupCode = inBag.existsBagKey("GROUP_CODE") ? inBag.get("GROUP_CODE").toString() : "";
			outBag = SPUtil.copySPIntoCSBag(USUtil.getCommoditySubGroup(groupCode, isOnlyActive));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * ürün detay bilgisini getirir. Service: MKK_US14_GET_COMMODITY_TYPE_DETAIL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US14_GET_COMMODITY_TYPE_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US14_GET_COMMODITY_TYPE_DETAIL)
 public static CSBag getCommodityTypeDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			outBag = SPUtil.copySPIntoCSBag(USUtil.getCommodityTypeDetail(inBag.get("COMMODITY_OID").toString()));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_SERVİCE_US14_GET_YEARS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SERVICE_US14_GET_YEARS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SERVICE_US14_GET_YEARS)
 public static CSBag getHasatYears(CSBag inBag) throws CSException {
		CSBag list = new CSBag();

		try {
			int thisYear = new MKKDateTime(true).getYear();

			int Dates[] = new int[11];
			for (int m = 0; m < Dates.length; m++)
				Dates[m] = thisYear - m;
			for (int i = 0; i < Dates.length; i++) {
				list.put("YEARS", i, 1, String.valueOf(Dates[i]));
				list.put("YEARS", i, 0, String.valueOf(Dates[i]));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return list;
	}

	// MKK_SERVİCE_US14_GET_LAST_STORAGE_DATE
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SERVICE_US14_GET_LAST_STORAGE_DATE)
 public static CSBag getLastStorageDate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String period = inBag.get("PERIOD").toString();
			String secTypeCode = inBag.get("SEC_TYPE_CODE").toString();
			boolean isOnlyActive = inBag.existsBagKey("ONLY_ACTIVE") ? inBag.get("ONLY_ACTIVE").toBoolean() : false;
			if (StringUtils.isBlank(secTypeCode))
				return outBag;

			String secTypeOid = USUtil.getSecTypeByCode(secTypeCode).getAsString("SEC_TYPE_OID");

			Date lastStorageDate = USUtil.getLastStorageDate(secTypeOid, period, isOnlyActive);
			if (lastStorageDate != null)
				outBag.put("LAST_STORAGE_DATE", new MKKDateTime(lastStorageDate).toDateString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_US14_IS_LAST_DEPO_DATE_EDITABLE
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US14_IS_LAST_DEPO_DATE_EDITABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US14_IS_LAST_DEPO_DATE_EDITABLE)
 public static CSBag getIsLastDepoDateEditable(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String secTypeCode = inBag.get("SEC_TYPE_CODE").toString();

			String generalParamValue = CacheUtil.getGeneralParamValue(USConstants.GENERAL_PARAM_US14_LAST_DEPO_SEC_TYPE, "");
			if(StringUtils.isNotBlank(generalParamValue)) {
				List<String> secTypeList = Arrays.asList(generalParamValue.split(","));
				outBag.put("IS_EDITABLE", secTypeList.contains(secTypeCode));
			}
			else
				outBag.put("IS_EDITABLE", false);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}