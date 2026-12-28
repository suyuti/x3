package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import java.util.Arrays;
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
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;

public class US06AU extends AuroraScreenUI {
	
	/**
	 * Yeni ELUS_ISIN_ENTRY  ekleme Service: MKK_US06_ELUS_ISIN_ENTRY_PROCESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US06_ELUS_ISIN_ENTRY_PROCESS)
	 public static CSBag entryProcess(CSBag inBag) throws CSException {
			CSBag outBag = new CSBag();
			SP spout;
			try {
				String opType = inBag.get(USConstants.OP_TYPE).toString();
				if (MKKDateTimeUtil.parseMKKDateFormattedString(inBag.get(USConstants.LAST_DEPOSIT_DATE).toString()).before(new MKKDateTime().getDateTime()))
					throw new KSPException(ErrorConstants.US42_errorCode, "Son depolama tarihi güncel tarihinden büyük olmalıdır. ");
	
				if (!inBag.get(USConstants.US_HARVERST_DATE).toString().equals("") && (Integer.parseInt(inBag.get("LAST_DEPOSIT_DATE").toString()) <= Integer
						.parseInt(inBag.get(USConstants.US_HARVERST_DATE).toString() + "0101")
				        || (inBag.get(USConstants.US_HARVERST_DATE).toString() + "0101").equals(inBag.get(USConstants.LAST_DEPOSIT_DATE).toString())))
					throw new KSPException(ErrorConstants.US39_errorCode, "Hasat dönemi, son depolama tarihinden küçük olmalıdır.");
	
				String secTypeCode = inBag.get(USConstants.US_SEC_TYPE_CODE).toString();
				boolean isOnlyActive = inBag.get(USConstants.ONLY_ACTIVE).toBoolean();
	
				if (StringUtils.isBlank(inBag.get(USConstants.US_COMM_TYPE_OID).toString()) && USUtil.getCommodityType(secTypeCode, isOnlyActive).getSize(USConstants.COMMODITY_TYPE) > 0)
					throw new KSPException(ErrorConstants.US76_errorCode, "Tip/Çeşit/Bölge bilgisi dolu olmalıdır");
	
				if (StringUtils.isBlank(inBag.get(USConstants.US_COMM_CLASS_OID).toString())
				        && USUtil.getCommodityClass(inBag.get(USConstants.US_COMM_TYPE_OID).toString(), isOnlyActive).getSize(USConstants.COMMODITY_CLASS) > 0)
					throw new KSPException(ErrorConstants.US77_errorCode, "Sınıf bilgisi dolu olmalıdır");
	
				if (StringUtils.isBlank(inBag.get(USConstants.US_COMM_GROUP_OID).toString())
				        && USUtil.getCommodityGroup(inBag.get(USConstants.US_COMM_TYPE_OID).toString(), isOnlyActive).getSize(USConstants.COMMODITY_GROUP) > 0)
					throw new KSPException(ErrorConstants.US78_errorCode, "Grup/Çırçırlama Yöntemi/Boy bilgisi dolu olmalıdır");
	
				// US14_EXC_SUB_TYPE isimli genel parametrede belirtilen türler için US79 hatası verilmeyecek
				String secTypeCodeParamValue = CacheUtil.getGeneralParamValue("US14_EXC_SUB_TYPE", "");
				List<String> secTypeCodeList = Arrays.asList(secTypeCodeParamValue.split(","));
				if (!secTypeCodeList.contains(secTypeCode) && StringUtils.isBlank(inBag.get(USConstants.US_COMM_SUBGROUP_OID).toString())
				        && StringUtils.isNotBlank(inBag.get(USConstants.US_COMM_GROUP_OID).toString())
				        && USUtil.getCommoditySubGroup(inBag.get(USConstants.US_COMM_GROUP_OID).toString(), isOnlyActive).getSize(USConstants.COMMODITY_SUBGROUP) > 0)
					throw new KSPException(ErrorConstants.US79_errorCode, "Alt Grup bilgisi dolu olmalıdır");
	
				spout = createMessage(inBag, KSPConstants.ELUS, opType.equals(USConstants.OP_TYPE_DEFINITION)?USConstants.PURPOSE_NEW_ELUS_ISIN_ENTRY:USConstants.PURPOSE_UPDATE_ELUS_ISIN_ENTRY);
				String messageId = spout.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID);
				SP isinDetSP = new SP();
				SPUtil.copyCSBagIntoSP(inBag, spout);
				isinDetSP.putAll(spout);
				isinDetSP.put(USConstants.US_CFI, USConstants.DEFAULT_CFI);
				isinDetSP.put(USConstants.US_ORDER_INDEX, 1);
				isinDetSP.setServiceName(MksServiceEnum.ELUS_ISIN_ENTRY_CREATOR);
				spout = ServiceExecuter.execute(isinDetSP);
					
				createSuccessScreenMessage(outBag, messageId, "İşleminiz başarıyla gerçekleşti. Mesaj ID: "+ messageId + " İşlem Referansı: " + spout.getAsString(USConstants.US_REFERENCE));
			}
			catch (Exception e) {
				handleException(e);
			}
	
			return outBag;
	}

}
