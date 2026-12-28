package tr.com.mkk.ksp.ecommodity.turib;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_REST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_MIC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_NEW_INST_CODES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESTRICTION_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ORDER_ID;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_RESPONSE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_RESPONSE_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_RESPONSE_DESC;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_SALES_RESTRICTION_RESULT;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.TuribUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US94WS implements KSPConstants {

	private static final String SERVICE_SALES_RESTRICTION = "ssr";

	// ELÜS Satış Kısıtı
	@MksService(serviceName = MksServiceEnum.OI_ELUS_TURIB_SET_SALES_RESTRICTION)
	public SP setSalesRestriction(SP spIn) throws KSPException {
		return makeSalesRestriction(spIn, PARAM_KEY_SET);
	}

	private static SP makeSalesRestriction(SP spIn, String processType) throws KSPException {
		SP spOut = new SP();
		SP xmlSP = new SP();
		try {
			int index = 0;
			String errorCode = "";
			String errorMsg = "";
			String orderId = "";
			
			int numberOfSetSalesRestriction = spIn.getSize(PARAM_KEY_RESTRICTION_LIST);

			String accCodeStrSales = CacheUtil.getGeneralParamValue(USConstants.SALES_RESTR_SUB_ACC_CODES, "SERB,YBLK,HAPS");
			List<String> accCodeListSales = Arrays.asList(accCodeStrSales.split(KSPConstants.GENERAL_PARAM_DELIMITER));

			String accCodeStrCancel = CacheUtil.getGeneralParamValue(USConstants.CANCEL_SALES_RESTR_SUB_ACC_CODES, "SERB,YBLK,HAPS");
			List<String> accCodeListCancel = Arrays.asList(accCodeStrCancel.split(KSPConstants.GENERAL_PARAM_DELIMITER));

			int maxNumberOfSetSalesRestriction = Integer.parseInt(CacheUtil.getGeneralParamValue(USConstants.SET_SALES_RESTRICTION_LIST_COUNT, "5"));

			if (numberOfSetSalesRestriction > maxNumberOfSetSalesRestriction)
				throw new KSPException(ErrorConstants.US204_errorCode, "En fazla 5 ELÜS Satış Kısıtı yada ELÜS Satış Kısıtı İPTALİ iletilebilir.");

			String instCodes = ELUS_KIYMET_BAKIYESININ_CIKIS_TALIMATI + "-" + ELUS_KIYMET_BAKIYESININ_GIRIS_TALIMATI;
			String micCode = KSPConstants.MICS_ELUS;

			SP setSalesRestrictionSp = new SP(spIn);
			setSalesRestrictionSp.setServiceName(MksServiceEnum.SECURITIES_TM50CSV_PROCESS_ROW);
			setSalesRestrictionSp.remove(PARAM_KEY_RESTRICTION_LIST);
			
			String addDefCode = "";
			String subAccCode = "";
			String isin       = "";
			String mbrId      = "";
			String accountNo  = "";
			
			for (int i = 0; i < numberOfSetSalesRestriction; i++) {
				try {
					orderId    = spIn.getAsString(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_ORDER_ID);
					subAccCode = spIn.getAsString(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_SUB_ACC_CODE);
					isin       = spIn.getAsString(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_ISIN);
					mbrId      = spIn.getAsString(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_MEMBER_CODE);
					accountNo  = spIn.getAsString(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_ACCOUNT_NO);
					
					TuribUtil.callAccessControlAskForPrivilage(spIn.getAsString(KSPParameterConstants.PARAM_KEY_SENDER), spIn.getAsString(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_MEMBER_CODE),
					        spIn.getAsString(KSPParameterConstants.PARAM_KEY_TYPE), spIn.getAsString(KSPParameterConstants.PARAM_KEY_PURPOSE));
					
					USUtil.validateISIN(isin, micCode, spIn.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_TYPE),
							spIn.getAsString(KSPParameterConstants.PARAM_KEY_TYPE),
							spIn.getAsString(KSPParameterConstants.PARAM_KEY_PURPOSE));

					USUtil.validateLastDepositDate(isin);

					if(accountNo.equals(KSPConstants.HESAP_UPAK_HATA))
						throw new KSPException(ErrorConstants.Y351_errorCode, "UPHATAP hesabında bulunan kıymet için satış kısıtı işlemi gerçekleştirilemez.");
					
					setSalesRestrictionSp.put(PARAM_KEY_ORDER_ID, orderId);
					setSalesRestrictionSp.put(PARAM_KEY_MKK_MIC_CODE, micCode);
					setSalesRestrictionSp.put(PARAM_KEY_MKK_ISIN_CODE, isin);
					setSalesRestrictionSp.put(PARAM_KEY_MBR_ID, mbrId);
					setSalesRestrictionSp.put(PARAM_KEY_MBR_ACC_NO, accountNo);
					setSalesRestrictionSp.put(PARAM_KEY_SUB_ACC_CODE, subAccCode);
					setSalesRestrictionSp.put(PARAM_KEY_OLD_NEW_INST_CODES, instCodes);
					setSalesRestrictionSp.put(PARAM_KEY_AMOUNT, spIn.getAsString(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_AMOUNT));

					addDefCode = spIn.getAsString(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_ADD_DEF_CODE);
					
					if (StringUtils.equals(processType, PARAM_KEY_SET)) {
						if (!StringUtils.equals(addDefCode, KSPConstants.EK_TANIM_ACIK)) 
							throw new KSPException(ErrorConstants.US154_errorCode, "Ek tanım bilgisi 'A' olmalıdır.");
						
						setSalesRestrictionSp.put(PARAM_KEY_OLD_ADD_DEF_CODE, addDefCode);
						setSalesRestrictionSp.put(PARAM_KEY_NEW_ADD_DEF_CODE, KSPConstants.EK_TANIM_KAPALI_HAMILINE);
						
						if (!accCodeListSales.contains(subAccCode)) 
							throw new KSPException(ErrorConstants.US156_errorCode, "Gönderilen Alt Hesap için dönüşüm işlemine izin verilmemektedir.");
					}
					else if (StringUtils.equals(processType, PARAM_KEY_CANCEL)) {
						if (!StringUtils.equals(addDefCode, KSPConstants.EK_TANIM_KAPALI_HAMILINE)) 
							throw new KSPException(ErrorConstants.US155_errorCode, " Ek tanım bilgisi 'KZ' olmalıdır. ");
						
						setSalesRestrictionSp.put(PARAM_KEY_OLD_ADD_DEF_CODE, addDefCode);
						setSalesRestrictionSp.put(PARAM_KEY_NEW_ADD_DEF_CODE, KSPConstants.EK_TANIM_ACIK);
						
						if (!accCodeListCancel.contains(subAccCode)) 
							throw new KSPException(ErrorConstants.US156_errorCode, "Gönderilen Alt Hesap için dönüşüm işlemine izin verilmemektedir.");
					}
					else 
						MkkLogger.log(MkkLevel.INFO, "Ek tanım Tipi eksik");
					
					ServiceExecuter.executeInNewTx(setSalesRestrictionSp);

					errorCode = ErrorConstants._0000_errorCode;
					errorMsg = "";
				}
				catch (Exception e) {
					KSPException kspEx = new KSPException(e);
					MkkLogger.log(MkkLevel.WARN, "orderId : " + orderId + " islenirken hata aldı: ", e);
					errorCode = kspEx.getCode();
					errorMsg = kspEx.getMessage();
				}

				SP resultSp = new SP();

				resultSp.put(SERVICE_PARAM_ORDER_ID, orderId);
				resultSp.put(SERVICE_PARAM_RESPONSE_CODE, errorCode);
				resultSp.put(SERVICE_PARAM_RESPONSE_DESC, errorMsg);

				if (spIn.existsKey(PARAM_KEY_IS_REST)) {
					spOut.put(PARAM_KEY_TABLE, index, SERVICE_PARAM_ORDER_ID, orderId);
					spOut.put(PARAM_KEY_TABLE, index, SERVICE_PARAM_RESPONSE_CODE, errorCode);
					spOut.put(PARAM_KEY_TABLE, index, SERVICE_PARAM_RESPONSE_DESC, errorMsg);
				}
				else 
					xmlSP.putTableCell(SERVICE_PARAM_RESPONSE, index, resultSp);
				
				index++;
			}
			if (!spIn.existsKey(PARAM_KEY_IS_REST)) {
				String serviceXmlResult = xmlSP.convert2ServiceXml(SERVICE_PARAM_SALES_RESTRICTION_RESULT, SERVICE_SALES_RESTRICTION);
				spOut.put(PARAM_KEY_XML_RESULT, serviceXmlResult);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

}
