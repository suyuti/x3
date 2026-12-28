package tr.com.mkk.ksp.management.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_DATE_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_DONUS_MESAJ;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_GELEN_MESAJ;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INCOMING_MESSAGE_SEARCH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_MESSAGE_SEARCH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TURIB;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_TIME_DURATION;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.aurora.utility.mks.constants.PaginationConstants;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.onlineintegration.orm.OIMessages;
import tr.com.mkk.ksp.onlineintegration.orm.TuribOIMessage;
import tr.com.mkk.oi.constants.OnlineIntegrationConstants;

public class OE10AU extends AuroraScreenUI implements OnlineIntegrationConstants {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OE10_GET_OI_MESSAGES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OE10_GET_OI_MESSAGES)
	public static CSBag getOnlineIntegrationMessages(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int maxRowCount = PaginationConstants.PAGINATION_MAX_ROW_COUNT_DEFAULT_VALUE;
			int timestart = 0;
			int timeEnd = 0;
			String tarih = inBag.get(PARAM_KEY_DATE).toString();
			String startTime = inBag.get(PARAM_KEY_START_TIME).toString();
			String endTime = inBag.get(PARAM_END_TIME).toString();
			String serviceName = inBag.get(PARAM_KEY_SERVICE_NAME).toString();
			String memberCode = inBag.get(PARAM_KEY_MEMBER_CODE).toString();
			String senderRef = inBag.get(PARAM_KEY_SENDER_REF).toString();
			String apiType = inBag.get(PARAM_API_TYPE).toString();
			String incomingMessageSearch = inBag.get(PARAM_KEY_INCOMING_MESSAGE_SEARCH).toString();
			String returnMessageSearch = inBag.get(PARAM_KEY_RETURN_MESSAGE_SEARCH).toString();

			startTime = startTime.replace(":", "");
			endTime = endTime.replace(":", "");

			if ((StringUtils.isNotEmpty(incomingMessageSearch) || StringUtils.isNotEmpty(returnMessageSearch))
			        && (!StringUtils.isNotEmpty(serviceName) || !StringUtils.isNotEmpty(memberCode))) {
				ExceptionHandler.throwCSException("Üye Kodu ve Servis İsmi zorunludur.");
			}
			
			if (StringUtils.isEmpty(tarih))
				ExceptionHandler.throwCSException("Tarih bilgisi dolu olmalıdır.");

			if (StringUtils.isEmpty(startTime) || StringUtils.isEmpty(endTime))
				ExceptionHandler.throwCSException("Başlangıç ve bitiş saati dolu olmalıdır.");

			if (StringUtils.isNotEmpty(startTime) && StringUtils.isNotEmpty(endTime)) {
				timestart = Integer.valueOf(startTime);
				timeEnd = Integer.valueOf(endTime);
				if (timestart > timeEnd)
					ExceptionHandler.throwCSException("bitiş saati başlangıç saatinden küçük olmamalıdır.");
			}

			String senderMember = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			String userType = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_TYPE).toString();
			if (!(senderMember.equals(KSPConstants.MKK_CODE) || userType.equals(KSPConstants.MKK_KULLANICISI))) {
				memberCode = senderMember;
			}
			Session session = HibernateUtil.getSession(KSPConstants.MKKDS);

			StringBuilder stringQuery = new StringBuilder();

			stringQuery.append("SELECT OI.OBJID  AS OBJID, ");
			stringQuery.append("       'OI'  AS CHANNEL, ");
			stringQuery.append("       OI.SENDER_REF AS REFERENCE_NO, ");
			stringQuery.append("       OI.MEMBER_CODE AS MEMBER_CODE, ");
			stringQuery.append("       TO_DATE( CONCAT(TO_CHAR(OI.PROCESS_DATE, 'YYYY-MM-DD'), OI.PROCESS_TIME), 'YYYY-MM-DD hh24:mi:ss') AS DATE_TIME, ");
			stringQuery.append("       OI.SERVICE_NAME  AS SERVICE_NAME, ");
			stringQuery.append("       DECODE(OI.SEND_FLAG, 'S', 'İşlendi', 'X', 'Hatalı', 'İşleniyor') AS  STATE, ");
			stringQuery.append("       (OI.LAST_CHANGE_DATE-OI.CREATION_DATE)* 24 * 60 * 60 * 1000 AS TIME_DURATION, ");
			stringQuery.append("       OI.API_TYPE  AS API_TYPE, ");
			stringQuery.append("       CASE WHEN OI.API_TYPE = 'REST' AND m.objid IS NOT NULL then e.ERROR_CODE else OMD.RETURN_CODE end AS RETURN_CODE, ");
			stringQuery.append("       CASE WHEN OI.API_TYPE = 'REST' AND m.objid IS NOT NULL then e.ERROR_DESC else OMD.RETURN_DESC end AS RETURN_DESC  ");	
			stringQuery.append(" FROM  KEPOWNER.OI_MESSAGES OI, ");
			stringQuery.append("       KEPOWNER.OI_MESSAGE_DETAILS omd, MESSAGES m, MEMBERS mbr, ERROR_CODES e ");
			stringQuery.append(" WHERE OI.OBJID = omd.OI_MESSAGE_OID(+) ");
			stringQuery.append("      AND OMD.TYPE(+) IN ('4', 'E') ");
			stringQuery.append("      AND m.SENDER_REF(+) = oi.SENDER_REF  ");
			stringQuery.append("      AND m.SDR_MBR_ID_OID(+) = mbr.objid  "); 
			stringQuery.append("      AND m.RECEIVED_DATE(+)  = oi.PROCESS_DATE  ");
			stringQuery.append("      AND e.OBJID(+)  = m.ERROR_CODE_OID  ");
			stringQuery.append("      AND mbr.mbr_id = oi.MEMBER_CODE   ");      
			stringQuery.append("      AND OI.PROCESS_DATE = TO_DATE(:tarih, 'YYYYMMDD') ");
			stringQuery.append("   AND OI.PROCESS_TIME BETWEEN :startTime AND  :endTime ");

			if (StringUtils.isNotBlank(serviceName)) {
				stringQuery.append(" AND OI.SERVICE_NAME = :serviceName ");
			}
			if (StringUtils.isNotBlank(memberCode)) {
				stringQuery.append(" AND OI.MEMBER_CODE = :memberCode ");
			}
			if (StringUtils.isNotBlank(senderRef)) {
				stringQuery.append(" AND OI.SENDER_REF = :senderRef ");
			}

			if (StringUtils.isNotBlank(incomingMessageSearch)) {
				stringQuery.append(" AND OI.MESSAGE LIKE :incomingMessageSearch ");
			}
			
			if (StringUtils.isNotBlank(returnMessageSearch)) {
				stringQuery.append(" AND OI.RETURN_MESSAGE LIKE :returnMessageSearch ");
			}
			
			if (StringUtils.isNotBlank(apiType)) {
				stringQuery.append(" AND OI.API_TYPE = :apiType ");
			}
			
			if (StringUtils.isBlank(memberCode) || StringUtils.equals(KSPConstants.TURIB, memberCode) || StringUtils.equals(KSPConstants.TRTURIB, memberCode)
			        || StringUtils.equals(KSPConstants.TRTURIS, memberCode)) {
				stringQuery.append("UNION ALL ");

				stringQuery.append("SELECT TOM.OBJID  AS OBJID, ");
				stringQuery.append("       'TURIB' AS CHANNEL, ");
				stringQuery.append("       TOM.SENDER_REF AS REFERENCE_NO, ");
				stringQuery.append("       TOM.MEMBER_CODE AS MEMBER_CODE, ");
				stringQuery.append("       TO_DATE( CONCAT(TO_CHAR(TOM.PROCESS_DATE, 'YYYY-MM-DD'), TOM.PROCESS_TIME), 'YYYY-MM-DD hh24:mi:ss') AS DATE_TIME, ");
				stringQuery.append("       TOM.SERVICE_NAME AS SERVICE_NAME, ");
				stringQuery.append("       DECODE(TOM.SEND_FLAG, 'S', 'İşlendi', 'X', 'Hatalı', 'İşleniyor') AS  STATE, ");
				stringQuery.append("       (TOM.LAST_CHANGE_DATE-TOM.CREATION_DATE)* 24 * 60 * 60 * 1000 AS TIME_DURATION, ");
				stringQuery.append("       TOM.API_TYPE AS API_TYPE, ");
				stringQuery.append("       CASE WHEN TOM.API_TYPE = 'REST' AND m.objid IS NOT NULL then e.ERROR_CODE else TOM.RETURN_CODE end AS RETURN_CODE, ");
				stringQuery.append("       CASE WHEN TOM.API_TYPE = 'REST' AND m.objid IS NOT NULL then e.ERROR_DESC else TOM.RETURN_DESC end AS RETURN_DESC  ");	
				stringQuery.append(" FROM  KEPOWNER.TURIB_OI_MESSAGES TOM, MESSAGES m, MEMBERS mbr, ERROR_CODES e ");
				stringQuery.append(" WHERE TOM.RECORD_STATUS = 'A' ");
				stringQuery.append("      AND m.SENDER_REF(+) = TOM.SENDER_REF  ");
				stringQuery.append("      AND m.SDR_MBR_ID_OID(+) = mbr.objid  "); 
				stringQuery.append("      AND m.RECEIVED_DATE(+)  = TOM.PROCESS_DATE  ");
				stringQuery.append("      AND e.OBJID(+)  = m.ERROR_CODE_OID  ");
				stringQuery.append("      AND mbr.mbr_id = TOM.MEMBER_CODE   ");
				stringQuery.append("   AND TOM.PROCESS_DATE = TO_DATE(:tarih, 'YYYYMMDD') ");
				stringQuery.append("   AND TOM.PROCESS_TIME BETWEEN :startTime  AND :endTime ");

				if (StringUtils.isNotBlank(serviceName)) {
					stringQuery.append(" AND TOM.SERVICE_NAME = :serviceName ");
				}
				if (StringUtils.isNotBlank(memberCode)) {
					stringQuery.append(" AND TOM.MEMBER_CODE = :memberCode");
				}
				if (StringUtils.isNotBlank(senderRef)) {
					stringQuery.append("   AND TOM.SENDER_REF = :senderRef");
				}
				
				if (StringUtils.isNotBlank(incomingMessageSearch)) {
					stringQuery.append(" AND TOM.INCOMING_MESSAGE LIKE :incomingMessageSearch ");
				}
				
				if (StringUtils.isNotBlank(returnMessageSearch)) {
					stringQuery.append(" AND TOM.RETURN_MESSAGE LIKE :returnMessageSearch ");
				}				
				
				if (StringUtils.isNotBlank(apiType)) {
					stringQuery.append(" AND TOM.API_TYPE = :apiType ");
				}
				
			}
			String maxRowCountStr = CacheUtil.getGeneralParamByKeyCode(OE10_MAX_ROW_COUNT, "2000").getKeyValue();
			if (StringUtils.isNotBlank(maxRowCountStr))
				maxRowCount = Integer.parseInt(maxRowCountStr);

			Query<Object> querylist = session.createSQLQuery(stringQuery.toString());
			querylist.setMaxResults(maxRowCount);

			querylist.setParameter("tarih", tarih);
			querylist.setParameter("startTime", startTime);
			querylist.setParameter("endTime", endTime);

			if (StringUtils.isNotBlank(serviceName)) {
				querylist.setParameter("serviceName", serviceName);
			}
			if (StringUtils.isNotBlank(memberCode)) {
				querylist.setParameter("memberCode", memberCode);
			}
			if (StringUtils.isNotBlank(senderRef)) {
				querylist.setParameter("senderRef", senderRef);
			}
			if (StringUtils.isNotBlank(incomingMessageSearch)) {
				querylist.setParameter("incomingMessageSearch", "%" +incomingMessageSearch + "%");
			}
			if (StringUtils.isNotBlank(returnMessageSearch)) {
				querylist.setParameter("returnMessageSearch", "%" + returnMessageSearch + "%");
			}
			if (StringUtils.isNotBlank(apiType)) {
				querylist.setParameter("apiType", apiType);
			}

			List<Object> list = querylist.list();
			Object[] rows = null;
			for (int i = 0; i < list.size(); i++) {
				rows = (Object[]) list.get(i);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID, Tools.defaultEmptyIfNull(rows[0]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_CHANNEL, Tools.defaultEmptyIfNull(rows[1]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_REFERENCE_NO, Tools.defaultEmptyIfNull(rows[2]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_MEMBER_CODE, Tools.defaultEmptyIfNull(rows[3]));

				Date matchDate = (Date) rows[4];
				if (matchDate != null)
					outBag.put(PARAM_KEY_TABLE, i, PARAM_DATE_TIME, MKKDateTimeUtil.formatAsDateTimeDot(matchDate));
				else
					outBag.put(PARAM_KEY_TABLE, i, PARAM_DATE_TIME, "");

				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_SERVICE_NAME, Tools.defaultEmptyIfNull(rows[5]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_STATE, Tools.defaultEmptyIfNull(rows[6]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_TIME_DURATION, Tools.defaultEmptyIfNull(rows[7]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_API_TYPE, Tools.defaultEmptyIfNull(rows[8]));

				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_RETURN_CODE, Tools.defaultEmptyIfNull(rows[9]));

				String returnCode = Tools.defaultEmptyIfNull(rows[9]);
				if (StringUtils.equals(returnCode, "0000")) {
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_RETURN_DESC, "Başarılı");
				}
				else {
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_RETURN_DESC, String.valueOf(rows[10]));
				}
			}

			setPaginationParams(outBag, OE10_PAGE_SIZE, OE10_MAX_ROW_COUNT, OE10_SELECT_ALL_ALLOWED);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * AURORA Servis: MKK_BS12_GETONENOTIFICATIONTEMPLATEDEF_000
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OE10_GET_ROW_SELECTED_MESSAGES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OE10_GET_ROW_SELECTED_MESSAGES)
	public static CSBag getRowSelectedMessage(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String objId = inBag.get(PARAM_KEY_OBJID).toString();
		String channel = inBag.get(PARAM_KEY_CHANNEL).toString();
		try {
			if (StringUtils.isNotEmpty(objId)) {
				Session session = HibernateUtil.getSession(KSPConstants.KEPDS);
				if (StringUtils.equals(channel, PARAM_KEY_TURIB)) {
					TuribOIMessage turibOiMessage = session.get(TuribOIMessage.class, objId);
					outBag.put(PARAM_GELEN_MESAJ, XmlUtil.formatXMLContent(HibernateUtil.clobToString(turibOiMessage.getIncomingMessage())));
					outBag.put(PARAM_DONUS_MESAJ, XmlUtil.formatXMLContent(HibernateUtil.clobToString(turibOiMessage.getReturnMessage())));
				}
				else {
					OIMessages oiMessage = session.get(OIMessages.class, objId);
					outBag.put(PARAM_GELEN_MESAJ, XmlUtil.formatXMLContent(HibernateUtil.clobToString(oiMessage.getMessage())));
					outBag.put(PARAM_DONUS_MESAJ, XmlUtil.formatXMLContent(HibernateUtil.clobToString(oiMessage.getReturnMessage())));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
