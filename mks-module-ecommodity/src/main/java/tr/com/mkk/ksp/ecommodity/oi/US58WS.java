package tr.com.mkk.ksp.ecommodity.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.common.intface.KspServiceParamConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US58WS {

	private static final String SERVICE_PARAM_REQUEST_EXPORT_LIST = "exportList";
	private static final String SERVICE_PARAM_REQUEST_EXPORT = "export";

	US58WS() {
	}

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_TOB_EC_EXPORT_CONTROL)
	public static SP processEcExportControl(SP spin) throws KSPException {
		SP resultSP = getEcExportControl(spin);
		if (spin.getAsString(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE))
			return resultSP;
		String serviceXmlResult = resultSP.convert2ServiceXml(SERVICE_PARAM_REQUEST_EXPORT_LIST, "tbs");
		return new SP().put(PARAM_KEY_XML_RESULT, serviceXmlResult);
	}

	public static SP getEcExportControl(SP spin) throws KSPException {

		SP spout = new SP();
		try {

			String mernis = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_MERNIS);
			String taxNo = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_TAX_NO);
			String reference = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_REFERENCE);

			if (StringUtils.isEmpty(mernis) && StringUtils.isEmpty(taxNo))
				throw new KSPException(ErrorConstants.US170_errorCode,
								"TCKN ya da VKN değerinden biri girilmiş olmalıdır.");

			if (StringUtils.isEmpty(reference))
				throw new KSPException(ErrorConstants.US171_errorCode, "Elus İhraç Referansı girilmiş olmalıdır.");

			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append("SELECT ");
			queryBuilder.append("    INV.MERNIS TCKN,");
			queryBuilder.append("    INV.TAX_NO VKN,");
			queryBuilder.append("    EOE.REFERENCE,");
			queryBuilder.append("    NVL2 (INV.TITLE,");
			queryBuilder.append("    INV.TITLE,");
			queryBuilder.append("    INV.FIRST_NAME || ' ' || INV.LAST_NAME),");
			queryBuilder.append("    I.ISIN ISIN,");
			queryBuilder.append("    I.ISIN_DESC,");
			queryBuilder.append("    ST.SEC_TYPE_DESC,");
			queryBuilder.append("    EID.HARVEST_DATE,");
			queryBuilder.append("    to_char(EID.LAST_DEPOSIT_DATE,'dd/MM/YYYY'),");
			queryBuilder.append("    EOE.AMOUNT,");
			queryBuilder.append("    M.MBR_ID ,");
			queryBuilder.append("    M.TITLE ,");
			queryBuilder.append("    AIM.MBR_ACC_NO ,");
			queryBuilder.append("    DECODE (A.JOINT_ACC,");
			queryBuilder.append("    'I',");
			queryBuilder.append("    'TEKIL',");
			queryBuilder.append("    'J',");
			queryBuilder.append("    'MÜŞTEREK') ,");
			queryBuilder.append("    to_char(EOE.INST_DATE,'dd/MM/YYYY')  ");
			queryBuilder.append("FROM");
			queryBuilder.append("    EC_OPERATION_ENTRIES EOE,");
			queryBuilder.append("    ACCS_IN_MBRS AIM,");
			queryBuilder.append("    ACCOUNT_IDENTITIES AI,");
			queryBuilder.append("    INVESTORS INV,");
			queryBuilder.append("    ACCOUNTS A,");
			queryBuilder.append("    MEMBERS M,");
			queryBuilder.append("    ISINS I,");
			queryBuilder.append("    ISINS_MICS IM,");
			queryBuilder.append("    EC_ISIN_DETAIL EID,");
			queryBuilder.append("    SEC_TYPES ST ");
			queryBuilder.append("WHERE");
			queryBuilder.append("    EOE.OP_TYPE = 'E'");
			queryBuilder.append("    AND EOE.OP_STAT = 'ON'");
			queryBuilder.append("    AND EOE.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID");
			queryBuilder.append("    AND AIM.MBR_ID_OID = M.OBJID");
			queryBuilder.append("    AND AIM.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID");
			queryBuilder.append("    AND AI.REGISTRY_NO_OID = INV.OBJID");
			queryBuilder.append("    AND A.OBJID = AIM.CSD_ACC_ID_OID");
			queryBuilder.append("    AND EOE.ISIN_MIC_OID = IM.OBJID");
			queryBuilder.append("    AND IM.ISIN_OID = I.OBJID");
			queryBuilder.append("    AND EID.ISIN_MIC_OID = IM.OBJID");
			queryBuilder.append("    AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE");
			queryBuilder.append("    AND EOE.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND AIM.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND AI.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND INV.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND A.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND M.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND I.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND IM.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND EID.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND ST.RECORD_STATUS = 'A' ");
			if (StringUtils.isNotEmpty(mernis))
				queryBuilder.append("    AND INV.MERNIS = :mernis ");
			if (StringUtils.isNotEmpty(taxNo))
				queryBuilder.append("    AND INV.TAX_NO = :taxNo ");
			queryBuilder.append("    AND EOE.REFERENCE = :referenceNo ");
			queryBuilder.append("ORDER BY");
			queryBuilder.append("    EOE.REFERENCE");

			Session session = HibernateUtil.getSession();

			@SuppressWarnings("unchecked")
			NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			query.setMaxResults(Integer.parseInt(
							CacheUtil.getGeneralParamValue(USConstants.GP_OI_TOB_SERVICE_MAX_RESULT, "5000")));

			if (StringUtils.isNotEmpty(mernis))
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MERNIS, mernis);
			if (StringUtils.isNotEmpty(taxNo))
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_TAX_NO, taxNo);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_REFERENCE_NO, reference);

			List<Object[]> list = query.list();

			SP infoSP = new SP();
			SP contentSP = new SP();
			int index = 0;
			for (Object[] row : list) {
				infoSP.clear();
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_MERNIS, Tools.defaultEmptyIfNull(row[0]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_TAX_NO, Tools.defaultEmptyIfNull(row[1]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ELUS_EXPORT_REFERENCE,
								Tools.defaultEmptyIfNull(row[2]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_NAME_SURNAME_TITLE, Tools.defaultEmptyIfNull(row[3]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ISIN, Tools.defaultEmptyIfNull(row[4]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ISIN_DESC, Tools.defaultEmptyIfNull(row[5]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_SEC_TYPE, Tools.defaultEmptyIfNull(row[6]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_HARVEST_PERIOD, Tools.defaultEmptyIfNull(row[7]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_LAST_DEPOSIT_DATE, Tools.defaultEmptyIfNull(row[8]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_EXPORT_AMOUNT, Tools.defaultEmptyIfNull(row[9]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_MEMBER_CODE, Tools.defaultEmptyIfNull(row[10]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_MEMBER_TITLE, Tools.defaultEmptyIfNull(row[11]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ACCOUNT_NO, Tools.defaultEmptyIfNull(row[12]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ACCOUNT_JOINT_TYPE, Tools.defaultEmptyIfNull(row[13]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_EXPORT_DATE, Tools.defaultEmptyIfNull(row[14]));
				// SADASF
				contentSP.putTableCell(SERVICE_PARAM_REQUEST_EXPORT, index, SERVICE_PARAM_REQUEST_EXPORT, infoSP);
				index++;
			}

			spout.putAll(contentSP);
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "US58WS >> getEcExportControl error occured: ", e);
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

}
