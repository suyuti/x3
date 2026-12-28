package tr.com.mkk.ksp.account.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CRI_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXECUTIVE_OFFICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FOREIGN_FLG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GERCEK_TUZEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERSIS_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MK_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTICE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATE_TIME;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.distress.orm.DistressInformation;

@Component(name = MksComponent.Account)
public class TH208 {

	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_WEB_GET_INVESTOR_QUALIFICATION_STATUS_QUERY)
	public SP getInvestorsInfo(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String startDate = spIn.getAsStringNotFound(PARAM_KEY_START_DATE);
			String endDate = spIn.getAsStringNotFound(PARAM_KEY_END_DATE);
			String startTime = spIn.getAsStringNotFound(PARAM_KEY_START_TIME);
			String endTime = spIn.getAsStringNotFound(PARAM_END_TIME);

			int maxRowCount =  Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(AccountConstants.TH208_MAX_ROW_COUNT, "1000").getKeyValue());
					
			if (StringUtils.isBlank(startDate) || StringUtils.isBlank(endDate) || StringUtils.isBlank(startTime) || StringUtils.isBlank(endTime)) {
				throw new KSPException(ErrorConstants.US212_errorCode, "Başlangıç ve bitiş tarih ve saat bilgileri girilmelidir  ");
			}

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(endDate), new MKKDateTime(startDate))) {
				throw new KSPException(ErrorConstants.OI22_errorCode, "Başlangıç tarihi bitiş tarihinden küçük olmalıdır.");
			}
			if (MKKDateTimeUtil.isBeforeTime(new MKKDateTime(endTime), new MKKDateTime(startTime))) {
				throw new KSPException(ErrorConstants.OI23_errorCode, "Başlangıç saati bitiş saatinden küçük olmalıdır.");
			}

			Session session = HibernateUtil.getSession();

			StringBuilder stringQuery = new StringBuilder();
			stringQuery.append(" SELECT  * FROM ( SELECT ");
			stringQuery.append("           I.REGISTRY_NO AS REGISTRY_NO, ");
			stringQuery.append("           IL.OLD_VALUE AS OLD_VALUE, ");
		    stringQuery.append("           IL.NEW_VALUE AS NEW_VALUE, ");
		    stringQuery.append("           I.MERNIS AS MERNIS, ");
		    stringQuery.append("           I.MERSIS AS MERSIS, ");
		    stringQuery.append("           I.FOREIGN_FLG AS FOREIGN_FLG, ");
		    stringQuery.append("           I.GERCEK_TUZEL AS GERCEK_TUZEL, ");
		    stringQuery.append("           I.MK_FLAG AS MK_FLAG, ");
		    stringQuery.append("           I.TAX_NO AS TAX_NO, TO_CHAR (IL.UPDATE_DATE, 'YYYYMMDD') AS UPDATE_DATE, ");
		    stringQuery.append("           TO_CHAR (TO_DATE (IL.UPDATE_TIME, 'hh24:mi:ss'), 'hh24miss') AS UPDATE_TIME ");
		    stringQuery.append("    FROM   INVESTOR_LOGS IL, ");
		    stringQuery.append("           INVESTORS I, ");
		    stringQuery.append("           INV_LOG_FIELD_MAPPINGS FM,");
		    stringQuery.append("    ( SELECT I.REGISTRY_NO AS REGISTRY_NO, ");
		    stringQuery.append("             MAX(TO_CHAR (IL.UPDATE_DATE, 'YYYYMMDD') || update_time) AS MAX_UPDATE_DATE ");
		    stringQuery.append("        FROM INVESTOR_LOGS IL,");
		    stringQuery.append("             INVESTORS I, ");
		    stringQuery.append("             INV_LOG_FIELD_MAPPINGS FM ");
		    stringQuery.append("       WHERE IL.REGISTRY_NO_OID = I.OBJID ");
		    stringQuery.append("         AND IL.UPDATED_FIELD_OID = FM.OBJID ");
		    stringQuery.append("         AND IL.RECORD_STATUS = 'A' ");
		    stringQuery.append("         AND I.RECORD_STATUS  = 'A' ");
		    stringQuery.append("         AND FM.RECORD_STATUS = 'A' ");
		    stringQuery.append("         AND FM.KEY_CODE = 'QUALIFICATION_STAT' ");
		    stringQuery.append("         AND IL.UPDATE_DATE BETWEEN TO_DATE (:startDate, 'YYYYMMDD') AND TO_DATE (:endDate, 'YYYYMMDD') ");
		    stringQuery.append("         AND TO_DATE ( TO_CHAR (IL.UPDATE_DATE, 'YYYYMMDD') || REPLACE(IL.UPDATE_TIME, ':', ''), 'YYYYMMDDhh24miss') BETWEEN TO_DATE (:startDateTime, 'YYYYMMDDhh24miss') AND TO_DATE (:endDateTime, 'YYYYMMDDhh24miss') ");
		    stringQuery.append("   GROUP BY  I.REGISTRY_NO) a ");
		    stringQuery.append("     WHERE IL.REGISTRY_NO_OID = I.OBJID ");
		    stringQuery.append("       AND IL.UPDATED_FIELD_OID = FM.OBJID ");
		    stringQuery.append("       AND FM.KEY_CODE = 'QUALIFICATION_STAT' ");
		    stringQuery.append("         AND IL.RECORD_STATUS = 'A' ");
		    stringQuery.append("         AND I.RECORD_STATUS  = 'A' ");
		    stringQuery.append("         AND FM.RECORD_STATUS = 'A' ");
		    stringQuery.append("       AND I.REGISTRY_NO = a.REGISTRY_NO ");
		    stringQuery.append("       AND TO_CHAR (IL.UPDATE_DATE, 'YYYYMMDD') || update_time = a.MAX_UPDATE_DATE ");
		    stringQuery.append("     UNION ALL ");
		    stringQuery.append("        SELECT ");
		    stringQuery.append("             I.REGISTRY_NO AS REGISTRY_NO, ");
		    stringQuery.append("             '' AS OLD_VALUE, ");
		    stringQuery.append("             I.QUALIFICATION_STAT AS NEW_VALUE, ");
		    stringQuery.append("             I.MERNIS AS MERNIS, ");
		    stringQuery.append("             I.MERSIS AS MERSIS, ");
		    stringQuery.append("             I.FOREIGN_FLG AS FOREIGN_FLG, ");
		    stringQuery.append("             I.GERCEK_TUZEL AS GERCEK_TUZEL, ");
		    stringQuery.append("             I.MK_FLAG AS MK_FLAG, ");
		    stringQuery.append("             I.TAX_NO AS TAX_NO, ");
		    stringQuery.append("             TO_CHAR (I.REGNO_DATE, 'YYYYMMDD') AS UPDATE_DATE, ");
		    stringQuery.append("             TO_CHAR (I.REGNO_DATE, 'hh24miss') AS UPDATE_TIME ");
		    stringQuery.append("       FROM  INVESTORS I, ");
		    stringQuery.append("    ( SELECT I.REGISTRY_NO AS REGISTRY_NO, ");
		    stringQuery.append("         MAX(I.REGNO_DATE) AS MAX_REGNO_DATE ");
		    stringQuery.append("    FROM INVESTORS I ");
		    stringQuery.append("   WHERE I.REGNO_DATE BETWEEN TO_DATE (:startDateTime, 'YYYYMMDDhh24miss')AND TO_DATE (:endDateTime,'YYYYMMDDhh24miss') ");
		    stringQuery.append("         AND I.RECORD_STATUS = 'A' ");
		    stringQuery.append("         AND I.QUALIFICATION_STAT IN ('Y','G') ");
		    stringQuery.append("         AND NOT EXISTS (  ");
		    stringQuery.append("  SELECT 1   ");
		    stringQuery.append("         FROM INVESTOR_LOGS IL,  ");
		    stringQuery.append("              INV_LOG_FIELD_MAPPINGS FM  ");
		    stringQuery.append("        WHERE IL.REGISTRY_NO_OID = I.OBJID  ");
		    stringQuery.append("          AND IL.UPDATED_FIELD_OID = FM.OBJID  ");
		    stringQuery.append("          AND FM.KEY_CODE = 'QUALIFICATION_STAT'  ");
		    stringQuery.append("          AND IL.UPDATE_DATE BETWEEN TO_DATE (:startDate, 'YYYYMMDD') AND TO_DATE (:endDate, 'YYYYMMDD')  ");
		    stringQuery.append("          AND TO_DATE ( TO_CHAR (IL.UPDATE_DATE, 'YYYYMMDD') || REPLACE(IL.UPDATE_TIME, ':', ''),  'YYYYMMDDhh24miss') BETWEEN TO_DATE (:startDateTime, 'YYYYMMDDhh24miss') AND TO_DATE (:endDateTime, 'YYYYMMDDhh24miss') ");
		    stringQuery.append("          AND IL.RECORD_STATUS = 'A' ");
		 	stringQuery.append("          AND FM.RECORD_STATUS = 'A'  ) ");
		    stringQuery.append(" GROUP BY I.REGISTRY_NO) b ");
		    stringQuery.append("    WHERE i.REGISTRY_NO = b.REGISTRY_NO ");
		    stringQuery.append("         AND I.RECORD_STATUS = 'A' ");
		    stringQuery.append(" AND I.REGNO_DATE = b.MAX_REGNO_DATE  )  ");
		    stringQuery.append(" ORDER BY UPDATE_DATE, ");
		    stringQuery.append("          UPDATE_TIME ");

			NativeQuery<Object[]> querylist = session.createNativeQuery(stringQuery.toString());
			querylist.setMaxResults(maxRowCount);
			
			querylist.setParameter("startDate", startDate);
			querylist.setParameter("endDate", endDate);
			querylist.setParameter("startDateTime", (startDate + startTime));
			querylist.setParameter("endDateTime", (endDate + endTime));
			List<Object[]> list = querylist.list();

			int index = 0;
			for (Object[] rows : list) {
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_REGISTRY_NO, Tools.defaultEmptyIfNull(rows[0]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_OLD_VALUE, Tools.defaultEmptyIfNull(rows[1]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_NEW_VALUE, Tools.defaultEmptyIfNull(rows[2]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MERNIS, Tools.defaultEmptyIfNull(rows[3]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MERSIS_NO, Tools.defaultEmptyIfNull(rows[4]));
				
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_FOREIGN_FLG, Tools.defaultEmptyIfNull(rows[5]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_GERCEK_TUZEL, Tools.defaultEmptyIfNull(rows[6]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MK_FLAG, Tools.defaultEmptyIfNull(rows[7]));
				
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_TAX_NO, Tools.defaultEmptyIfNull(rows[8]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_UPDATE_DATE, Tools.defaultEmptyIfNull(rows[9]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_UPDATE_TIME, Tools.defaultEmptyIfNull(rows[10]));
				index++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_WEB_GET_INVESTOR_DISTRAINT_INFO )
	public SP getInvestorsDistraintInfos(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String registryNo = spIn.getAsStringNotFound(PARAM_KEY_REGISTRY_NO);

			if (StringUtils.isBlank(registryNo) || registryNo.length() > 8 || !NumberUtils.isCreatable(registryNo))
				throw new KSPException(ErrorConstants.TM552_errorCode, "Sicil No alanı zorunludur, nümerik ve 8 karakter uzunluğunda olmalıdır.");

			SP invSP = new SP();
			invSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			invSP.put(PARAM_KEY_CRI_REG_NO, spIn.getAsString(PARAM_KEY_REGISTRY_NO));
			invSP.put(PARAM_KEY_INV_STAT, KSPConstants.HEPSI);
			invSP = ServiceExecuter.execute(invSP);

			if (invSP.isEmpty())
				throw new KSPException(ErrorConstants.TM994_errorCode, "Sicil bulunamadı.");

			String invRegistryNo = invSP.getAsString(PARAM_KEY_REGISTRY_NO);

			StringBuilder stringQuery = new StringBuilder();
			stringQuery.append("SELECT di                                                                     ");
			stringQuery.append("  FROM DistressInformation di                                                 ");
			stringQuery.append(" WHERE di.distressInvOid = :invOid                                            ");
			stringQuery.append("   AND (COALESCE(di.distRemovalFlag, :distRemovalFlagX)<> :distRemovalFlagT ) ");

			Query<DistressInformation> querylist = HibernateUtil.getSession().createQuery(stringQuery.toString());
			querylist.setParameter("invOid", invSP.getAsString(PARAM_KEY_INV_OID));
			querylist.setParameter("distRemovalFlagX", KSPConstants.STAT_X);
			querylist.setParameter("distRemovalFlagT", KSPConstants.STAT_T);
			List<DistressInformation> list = querylist.list();

			if (list.isEmpty())
				throw new KSPException(ErrorConstants.Y308_errorCode, "Kayıt bulunamadı.");

			int index = 0;
			for (DistressInformation distressInformation : list) {
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_REGISTRY_NO, invRegistryNo);
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_EXECUTIVE_OFFICE, distressInformation.getExecutiveOffice());
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_FILE_NO, distressInformation.getFileNo());
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_NOTICE_DATE, MKKDateTimeUtil.formatAsMKKDateTimeDash(distressInformation.getNoticeDate()));
				index++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
		
	}
}