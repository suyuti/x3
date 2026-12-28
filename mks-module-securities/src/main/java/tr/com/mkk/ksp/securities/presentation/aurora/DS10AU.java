package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELIVERY_METHOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IDENTITY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ID_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTOR_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_CODE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.securities.internal.DarphaneConstants;
import tr.com.mkk.ksp.securities.internal.DarphaneUtil;

public class DS10AU extends AuroraScreenUI implements KSPConstants, ErrorConstants  {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DS10_GET_BALANCE_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DS10_GET_BALANCE_INFO)
	public static CSBag getBalanceInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			String mbrID          = inBag.get(PARAM_KEY_MBR_ID).toString();
			String mbrAccNo       = inBag.get(PARAM_KEY_MBR_ACC_NO).toString();
			String isin           = inBag.get(PARAM_KEY_ISIN).toString();
			
			if(StringUtils.isEmpty(mbrID) || StringUtils.isEmpty(mbrAccNo))
				ExceptionHandler.throwCSException("Üye kodu ve hesap no bilgileri zorunludur");
			
			// For Balance Query Log
			createRemoteCallLog(inBag);
						
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT AIM.CSD_ACC_ID_OID,                     ");
			queryBuilder.append("       M.MBR_ID,                               ");
			queryBuilder.append("       AIM.MBR_ACC_NO,                         ");
			queryBuilder.append("       SA.SUB_ACC_CODE,                        ");
			queryBuilder.append("       MIC.MIC,                                ");
			queryBuilder.append("       I.ISIN,                                 ");
			queryBuilder.append("       SAD.ADD_DEF_CODE,                       ");
			queryBuilder.append("       B.BALANCE                               ");
			queryBuilder.append("  FROM BALANCES B,                             ");
			queryBuilder.append("       MEMBERS M,                              ");
			queryBuilder.append("       ACCS_IN_MBRS AIM,                       ");
			queryBuilder.append("       ISINS I,                                ");
			queryBuilder.append("       ISINS_MICS IM,                          ");
			queryBuilder.append("       SUB_ACCOUNTS SA,                        ");
			queryBuilder.append("       SEC_ADDITIONAL_DEFS SAD,                ");
			queryBuilder.append("       MICS MIC                                ");
			queryBuilder.append(" WHERE B.MBR_ID_OID = M.OBJID                  ");
			queryBuilder.append("   AND B.CSD_ACC_ID_OID   = AIM.CSD_ACC_ID_OID ");
			queryBuilder.append("   AND B.ISIN_MIC_OID     = IM.OBJID           ");
			queryBuilder.append("   AND IM.ISIN_OID        = I.OBJID            ");
			queryBuilder.append("   AND B.SUB_ACC_CODE_OID = SA.OBJID           ");
			queryBuilder.append("   AND B.ADD_DEF_CODE_OID = SAD.OBJID          ");
			queryBuilder.append("   AND MIC.OBJID          = IM.MIC_OID         ");
			queryBuilder.append("   AND M.RECORD_STATUS    = 'A'                ");
			queryBuilder.append("   AND AIM.RECORD_STATUS  = 'A'                ");
			queryBuilder.append("   AND I.RECORD_STATUS    = 'A'                ");
			queryBuilder.append("   AND IM.RECORD_STATUS   = 'A'                ");
			queryBuilder.append("   AND SA.RECORD_STATUS   = 'A'                ");
			queryBuilder.append("   AND SAD.RECORD_STATUS  = 'A'                ");
			queryBuilder.append("   AND MIC.RECORD_STATUS  = 'A'                ");
			queryBuilder.append("   AND B.IS_LAST          = 'E'                ");
			queryBuilder.append("   AND B.BALANCE          > 0                  ");
			queryBuilder.append("   AND M.MBR_ID           = :mbrId             ");
			queryBuilder.append("   AND AIM.MBR_ACC_NO     = :mbrAccNo          ");
			queryBuilder.append("   AND SA.SUB_ACC_CODE    = :subAccCode        ");
			queryBuilder.append("   AND I.DET_CLASS_CODE IN (:secTypeCodeList)  ");
			if(StringUtils.isNotBlank(isin))
				queryBuilder.append(" AND I.ISIN           = :isin              ");
			
			Session session = HibernateUtil.getSession();
			
			NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID       , mbrID);
			query.setParameter(QUERY_PARAM_MBR_ACC_NO   , mbrAccNo);
			query.setParameter(QUERY_PARAM_SUB_ACC_CODE , SERBEST);
			query.setParameterList(QUERY_PARAM_SEC_TYPE_CODE_LIST , DarphaneUtil.getDarphaneSecTypeList());
			if(StringUtils.isNotBlank(isin))
				query.setParameter(QUERY_PARAM_ISIN     , isin);
			
			List<Object[]> resultList = query.list();
			
			int index = 0;
			for (Object[] rowValue : resultList) {
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_ACC_OID      , Tools.defaultEmptyIfNull(rowValue[0]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_MBR_ID       , Tools.defaultEmptyIfNull(rowValue[1]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_MBR_ACC_NO   , Tools.defaultEmptyIfNull(rowValue[2]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_SUB_ACC_CODE , Tools.defaultEmptyIfNull(rowValue[3]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_MIC          , Tools.defaultEmptyIfNull(rowValue[4]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_ISIN         , Tools.defaultEmptyIfNull(rowValue[5]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_ADD_DEF_CODE , Tools.defaultEmptyIfNull(rowValue[6]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_BALANCE      , Tools.defaultEmptyIfNull(rowValue[7]));
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DS10_GET_INVESTOR_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DS10_GET_INVESTOR_INFO)
	public static CSBag getInvestorInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			String accOid = inBag.get(PARAM_KEY_ACC_OID).toString();
			if(StringUtils.isEmpty(accOid))
				ExceptionHandler.throwCSException("Geçerli bir hesap girilmelidir.");
			
			// Get investor info
			SP investorSP = DarphaneUtil.getAccountInvestors(accOid);
			
			String mernis;
			String taxNo;
			String idSerialNo;
			for (int index = 0; index < investorSP.getSize(PARAM_KEY_LIST); index++) {
				outBag.put(PARAM_KEY_INVESTOR_LIST, index, PARAM_KEY_INV_OID    , investorSP.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_INV_OID));
				outBag.put(PARAM_KEY_INVESTOR_LIST, index, PARAM_KEY_FIRST_NAME , investorSP.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_FIRST_NAME));
				outBag.put(PARAM_KEY_INVESTOR_LIST, index, PARAM_KEY_LAST_NAME  , investorSP.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_LAST_NAME));
				outBag.put(PARAM_KEY_INVESTOR_LIST, index, PARAM_KEY_TITLE      , investorSP.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_TITLE));
				
				mernis     = investorSP.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_MERNIS);
				taxNo      = investorSP.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_TAX_NO);
				idSerialNo = investorSP.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_ID_SERIAL_NO);
				outBag.put(PARAM_KEY_INVESTOR_LIST, index, PARAM_KEY_IDENTITY_NO, DarphaneUtil.getIdentityNo(mernis, taxNo, idSerialNo));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DS10_SAVE_EMTIA_TRANSFORM)
	public static CSBag saveEmtiaTransform(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP messageSP = createMessage(inBag, DARPHANE, DarphaneConstants.PURPOSE_DS10_NEW_EMTIA_TRANSFORM);
			
			if(StringUtils.isBlank(inBag.get(PARAM_KEY_AMOUNT).toString()))
				ExceptionHandler.throwCSException("Sertifika adedi bilgisi boş geçilemez");
			
			if(StringUtils.isBlank(inBag.get(PARAM_KEY_DELIVERY_METHOD).toString()))
				ExceptionHandler.throwCSException("Fiziki teslimat yönetimi bilgisi boş geçilemez");
			
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.SECURITIES_DS10_SAVE_EMTIA_TRANSFORM);
			serviceSP.put(MESSAGE_PARAM_MESSAGE_OID, messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			serviceSP.put(PARAM_KEY_MBR_ID         , inBag.get(PARAM_KEY_MBR_ID).toString());
			serviceSP.put(PARAM_KEY_MBR_ACC_NO     , inBag.get(PARAM_KEY_MBR_ACC_NO).toString());
			serviceSP.put(PARAM_KEY_MIC            , inBag.get(PARAM_KEY_MIC).toString());
			serviceSP.put(PARAM_KEY_ISIN           , inBag.get(PARAM_KEY_ISIN).toString());
			serviceSP.put(PARAM_KEY_ADD_DEF_CODE   , inBag.get(PARAM_KEY_ADD_DEF_CODE).toString());
			serviceSP.put(PARAM_KEY_DELIVERY_METHOD, inBag.get(PARAM_KEY_DELIVERY_METHOD).toString());
			serviceSP.put(PARAM_KEY_DESCRIPTION    , inBag.get(PARAM_KEY_DESCRIPTION).toString());
			serviceSP.put(PARAM_KEY_AMOUNT         , inBag.get(PARAM_KEY_AMOUNT).toString());

			ServiceExecuter.execute(serviceSP);
			
			createSuccessScreenMessage(outBag, messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DS10_FILL_SEC_TYPES_COMBO_FOR_EMTIA)
	public static CSBag fillSecTypesCombo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			Query<Object[]> query = session.createQuery("select st.secTypeCode, st.secTypeDesc from SecType st where st.secTypeCode in (:secTypeCodeList) order by st.secTypeCode");
			query.setParameterList(KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_CODE_LIST, DarphaneUtil.getDarphaneSecTypeList());

			List<Object[]> secTypeList = query.list();
			int index = 0;
			for (Object[] secType : secTypeList) {
				outBag.put(PARAM_KEY_LIST, index, 0, secType[0].toString());
				outBag.put(PARAM_KEY_LIST, index, 1, secType[1].toString());
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DS10_FILL_DELIVERY_METHOD_COMBO)
	public static CSBag fillDeliveryMethodCombo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		outBag.put(PARAM_KEY_LIST, 0, 0, DarphaneConstants.DELIVERY_METHOD_DARPHANE);
		outBag.put(PARAM_KEY_LIST, 0, 1, "Darphaneden Teslimat");

		if (CacheUtil.getGeneralParamValue(DarphaneConstants.GP_DS10_ADRESE_TESLIM, EVET).equals(EVET)) {
			outBag.put(PARAM_KEY_LIST, 1, 0, DarphaneConstants.DELIVERY_METHOD_ADDRESS);
			outBag.put(PARAM_KEY_LIST, 1, 1, "PTT Şube Teslim");
		}

		return outBag;
	}
}