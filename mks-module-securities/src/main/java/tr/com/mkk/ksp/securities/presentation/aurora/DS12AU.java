package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AURORA_COMBOBOX_TEXT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMMENTARY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELIVERY_METHOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEMAND_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IDENTITY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTOR_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REQUEST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.securities.internal.DarphaneConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.orm.EmtiaTransform;

public class DS12AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DS12_GET_DEMAND_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DS12_GET_DEMAND_INFO)
	public static CSBag getDemandInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {

			String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();
			String mbrAccNo = inBag.get(PARAM_KEY_MBR_ACC_NO).toString();
			String isin = inBag.get(PARAM_KEY_ISIN).toString();
			String secTypeCode = inBag.get(PARAM_KEY_SEC_TYPE_CODE).toString();
			String opStat = inBag.get(PARAM_KEY_OP_STAT).toString();

			if (StringUtils.isEmpty(opStat)) {
				ExceptionHandler.throwCSException("İşlem tipi bilgisi zorunludur");
			}

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT ET.OBJID,                                                                     ");
			queryBuilder.append("       M.MBR_ID,                                                                     ");
			queryBuilder.append("       AIM.MBR_ACC_NO,                                                               ");
			queryBuilder.append("       SA.SUB_ACC_CODE,                                                              ");
			queryBuilder.append("       MIC.MIC,                                                                      ");
			queryBuilder.append("       I.ISIN,                                                                       ");
			queryBuilder.append("       SAD.ADD_DEF_CODE,                                                             ");
			queryBuilder.append("       ET.REQUEST_AMOUNT,                                                            ");
			queryBuilder.append("       DECODE(ET.DELIVERY_METHOD, 'A','PTT Şube Teslim','D','Darphaneden Teslimat'), ");
			queryBuilder.append("       ET.COMMENTARY                                                                 ");
			queryBuilder.append("  FROM EMTIA_TRANSFORMS ET,                                                          ");
			queryBuilder.append("       MEMBERS M,                                                                    ");
			queryBuilder.append("       ACCS_IN_MBRS AIM,                                                             ");
			queryBuilder.append("       ISINS I,                                                                      ");
			queryBuilder.append("       ISINS_MICS IM,                                                                ");
			queryBuilder.append("       SUB_ACCOUNTS SA,                                                              ");
			queryBuilder.append("       SEC_ADDITIONAL_DEFS SAD,                                                      ");
			queryBuilder.append("       MICS MIC                                                                      ");
			queryBuilder.append(" WHERE ET.MBR_ID_OID          = M.OBJID                                              ");
			queryBuilder.append("   AND ET.CSD_ACC_ID_OID      = AIM.CSD_ACC_ID_OID                                   ");
			queryBuilder.append("   AND ET.ISIN_MIC_OID        = IM.OBJID                                             ");
			queryBuilder.append("   AND IM.ISIN_OID            = I.OBJID                                              ");
			queryBuilder.append("   AND ET.SUB_ACC_CODE_OID    = SA.OBJID                                             ");
			queryBuilder.append("   AND ET.ADD_DEF_CODE_OID    = SAD.OBJID                                            ");
			queryBuilder.append("   AND MIC.OBJID              = IM.MIC_OID                                           ");
			queryBuilder.append("   AND M.RECORD_STATUS        = 'A'                                                  ");
			queryBuilder.append("   AND AIM.RECORD_STATUS      = 'A'                                                  ");
			queryBuilder.append("   AND I.RECORD_STATUS        = 'A'                                                  ");
			queryBuilder.append("   AND IM.RECORD_STATUS       = 'A'                                                  ");
			queryBuilder.append("   AND SA.RECORD_STATUS       = 'A'                                                  ");
			queryBuilder.append("   AND SAD.RECORD_STATUS      = 'A'                                                  ");
			queryBuilder.append("   AND MIC.RECORD_STATUS      = 'A'                                                  ");
			queryBuilder.append("   AND ET.OP_STAT             = :opStat                                              ");
			queryBuilder.append("   AND TRUNC(ET.REQUEST_DATE) = TRUNC(:requestDate)                                  ");
			queryBuilder.append("   AND SA.SUB_ACC_CODE        = :subAccCode                                          ");
                                                                                                                      
			if (StringUtils.isNotBlank(mbrId)) {                                                                      
				queryBuilder.append("   AND M.MBR_ID           = :mbrId                                               ");
			}                                                                                                         
                                                                                                                      
			if (StringUtils.isNotBlank(mbrAccNo)) {                                                                   
				queryBuilder.append("   AND AIM.MBR_ACC_NO     = :mbrAccNo                                            ");
			}                                                                                                         
                                                                                                                      
			if (StringUtils.isNotBlank(isin)) {                                                                       
				queryBuilder.append("   AND I.ISIN           = :isin                                                  ");
			}                                                                                                         
                                                                                                                      
			if (StringUtils.isNotBlank(secTypeCode)) {                                                                
				queryBuilder.append("   AND I.DET_CLASS_CODE = :secTypeCode                                           ");
			}

			Session session = HibernateUtil.getSession();

			NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());

			if (StringUtils.isNotBlank(mbrId)) {
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			}

			if (StringUtils.isNotBlank(mbrAccNo)) {
				query.setParameter(QUERY_PARAM_MBR_ACC_NO, mbrAccNo);
			}

			if (StringUtils.isNotBlank(isin)) {
				query.setParameter(QUERY_PARAM_ISIN, isin);
			}

			if (StringUtils.isNotBlank(secTypeCode)) {
				query.setParameter(QUERY_PARAM_SEC_TYPE_CODE, secTypeCode);
			}

			query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			query.setParameter(QUERY_PARAM_SUB_ACC_CODE, SERBEST);
			query.setParameter(QUERY_PARAM_REQUEST_DATE, new MKKDateTime().getDateTime());

			List<Object[]> resultList = query.list();

			int index = 0;
			for (Object[] rowValue : resultList) {
				outBag.put(PARAM_KEY_DEMAND_LIST, index, PARAM_KEY_EMT_OID, Tools.defaultEmptyIfNull(rowValue[0]));
				outBag.put(PARAM_KEY_DEMAND_LIST, index, PARAM_KEY_MBR_ID, Tools.defaultEmptyIfNull(rowValue[1]));
				outBag.put(PARAM_KEY_DEMAND_LIST, index, PARAM_KEY_MBR_ACC_NO, Tools.defaultEmptyIfNull(rowValue[2]));
				outBag.put(PARAM_KEY_DEMAND_LIST, index, PARAM_KEY_SUB_ACC_CODE, Tools.defaultEmptyIfNull(rowValue[3]));
				outBag.put(PARAM_KEY_DEMAND_LIST, index, PARAM_KEY_MIC, Tools.defaultEmptyIfNull(rowValue[4]));
				outBag.put(PARAM_KEY_DEMAND_LIST, index, PARAM_KEY_ISIN, Tools.defaultEmptyIfNull(rowValue[5]));
				outBag.put(PARAM_KEY_DEMAND_LIST, index, PARAM_KEY_ADD_DEF_CODE, Tools.defaultEmptyIfNull(rowValue[6]));
				outBag.put(PARAM_KEY_DEMAND_LIST, index, PARAM_KEY_REQUEST_AMOUNT, Tools.defaultEmptyIfNull(rowValue[7]));
				outBag.put(PARAM_KEY_DEMAND_LIST, index, PARAM_KEY_DELIVERY_METHOD, Tools.defaultEmptyIfNull(rowValue[8]));
				outBag.put(PARAM_KEY_DEMAND_LIST, index, PARAM_KEY_COMMENTARY, Tools.defaultEmptyIfNull(rowValue[9]));

				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_DS12_GET_INVESTOR_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DS12_GET_INVESTOR_INFO)
	public static CSBag getInvestorInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String emtiaTransformOid = inBag.get(PARAM_KEY_EMT_OID).toString();

			Session session = HibernateUtil.getSession();
			EmtiaTransform emtiaTransform = session.get(EmtiaTransform.class, emtiaTransformOid);

			if (emtiaTransform != null) {
				outBag.put(PARAM_KEY_INVESTOR_LIST, 0, PARAM_KEY_FIRST_NAME, emtiaTransform.getFirstName());
				outBag.put(PARAM_KEY_INVESTOR_LIST, 0, PARAM_KEY_LAST_NAME, emtiaTransform.getLastName());
				outBag.put(PARAM_KEY_INVESTOR_LIST, 0, PARAM_KEY_TITLE, emtiaTransform.getTitle());
				outBag.put(PARAM_KEY_INVESTOR_LIST, 0, PARAM_KEY_IDENTITY_NO, emtiaTransform.getIdNo());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_DS12_UPDATE_EMTIA_TRANSFORM)
	public static CSBag updateEmtiaTransform(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP serviceSP = new SP();

			String processType = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();
			String opstat = inBag.get(PARAM_KEY_OP_STAT).toString();
			String purpose = "";

			if (StringUtils.equals(SecuritiesConstants.PROCESS_TYPE_APPROVE, processType)) {
				if (StringUtils.equals(SecuritiesConstants.OP_STAT_ENTRY, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_DS12_UPDATE_EMTIA_TRANSFORM_APPROVE);
					purpose = DarphaneConstants.PURPOSE_DS12_UPDATE_EMTIA_TRANSFORM_APPROVE;
				}
				else if (StringUtils.equals(SecuritiesConstants.OP_STAT_ENTRY_CANCEL, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_DS12_UPDATE_EMTIA_TRANSFORM_CANCEL);
					purpose = DarphaneConstants.PURPOSE_DS12_UPDATE_EMTIA_TRANSFORM_CANCEL;
				}
			}
			else if (StringUtils.equals(SecuritiesConstants.PROCESS_TYPE_CANCEL, processType)) {
				if (StringUtils.equals(SecuritiesConstants.OP_STAT_ENTRY, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_DS12_UPDATE_EMTIA_TRANSFORM_CANCEL_ENTRY);
					purpose = DarphaneConstants.PURPOSE_DS12_UPDATE_EMTIA_TRANSFORM_CANCEL_ENTRY;
				}
				else if (StringUtils.equals(SecuritiesConstants.OP_STAT_APPROVE, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_DS12_UPDATE_EMTIA_TRANSFORM_CANCEL_APPROVE);
					purpose = DarphaneConstants.PURPOSE_DS12_UPDATE_EMTIA_TRANSFORM_CANCEL_APPROVE;
				}
				else if (StringUtils.equals(SecuritiesConstants.OP_STAT_ENTRY_CANCEL, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_DS12_UPDATE_EMTIA_TRANSFORM_CANCEL_CANCEL);
					purpose = DarphaneConstants.PURPOSE_DS12_UPDATE_EMTIA_TRANSFORM_CANCEL_CANCEL;
				}
			}

			SP messageSP = createMessage(inBag, DARPHANE, purpose);
			String messageId = messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID);
			serviceSP.put(PARAM_KEY_MESSAGE_OID, messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID));

			boolean acceptableRecord = false;
			StringBuilder strBuilder = new StringBuilder();
			for (int i = 0; i < inBag.getSize(PARAM_KEY_DEMAND_LIST); ++i) {
				try {
					if (StringUtils.equals(inBag.get(PARAM_KEY_DEMAND_LIST, i, PARAM_KEY_SELECT).toString(), PARAM_KEY_AURORA_COMBOBOX_TEXT)) {
						acceptableRecord = true;
						serviceSP.put(PARAM_KEY_EMT_OID, inBag.get(PARAM_KEY_DEMAND_LIST, i, PARAM_KEY_EMT_OID).toString());
						serviceSP.put(PARAM_KEY_INDEX, String.valueOf(i + 1));
						ServiceExecuter.executeInNewTx(serviceSP);
						strBuilder.append(i + 1 + ". kayıt başarılı sonuçlandı." + " Mesaj numarası: " + messageId + "\n");
					}
				}
				catch (Exception e) {
					strBuilder.append(i + 1 + ". kayıt hata aldı. Hata: " + e.getMessage() + "\n");
				}
			}

			if (!acceptableRecord) {
				ExceptionHandler.throwCSException("Bir kayıt seçiniz.");
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID), strBuilder.toString());

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
