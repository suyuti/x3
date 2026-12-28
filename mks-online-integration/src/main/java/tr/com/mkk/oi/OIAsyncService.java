package tr.com.mkk.oi;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.util.Strings;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.onlineintegration.orm.OIAsyncServiceResult;

@Component(name = MksComponent.Online_Integration)
public class OIAsyncService {

	private static String GENERAL_PARAM_OE_QUERY_CSV_RESULT_ORDER_COUNT = "OE_QUERY_CSV_RESULT_ORDER_COUNT";

	@MksService(serviceName = MksServiceEnum.OI_GET_ASYNC_SERVICE_RESULT)
	@SuppressWarnings("unchecked")
	public SP getAsyncServiceResult(SP spin) throws KSPException {
		SP spOut = new SP();
		List<OIAsyncServiceResult> responseList = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<OIAsyncServiceResult> query = null;

			call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);

			if (spin.existsAndNotBlank("REFERENCE_KEY")) {
				query = session.createQuery("select response from OIAsyncServiceResult response where referenceKey = :referenceKey");
				query.setParameter("referenceKey", spin.getAsString("REFERENCE_KEY"));
			}
			else if (spin.existsAndNotBlank("ORDER_ID") && spin.existsAndNotBlank("MBR_ID") && spin.existsAndNotBlank("SERVICE_NAME") && spin.existsAndNotBlank("PROCESS_DATE")) {
				String apiType = spin.getAsStringNotFound(KSPParameterConstants.PARAM_API_TYPE);
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select response from OIAsyncServiceResult response ");
				queryBuilder.append(" where mbrId 		= :mbrId ");
				queryBuilder.append("   and serviceName = :serviceName ");
				queryBuilder.append("   and trunc(processDate) = :processDate ");
				queryBuilder.append("   and orderId 	= :orderId ");
				queryBuilder.append("   and apiType = :apiType ");


				query = session.createQuery(queryBuilder.toString());
				query.setParameter("orderId", spin.get("ORDER_ID").toBigDecimal());
				query.setParameter("mbrId", spin.getAsString("MBR_ID"));
				query.setParameter("serviceName", spin.getAsString("SERVICE_NAME"));
				query.setParameter("processDate", new MKKDateTime(spin.getAsString("PROCESS_DATE")).getTime());
				query.setParameter("apiType", Strings.isEmpty(apiType) ? KSPConstants.SOAP : apiType);

			}
			else
				throw new KSPException(ErrorConstants.BS043_errorCode, "Sorgulama için gerekli parametreler dolu olmalıdır");

			responseList = query.list();
			if (!responseList.isEmpty()) {
				OIAsyncServiceResult serviceResponse = responseList.get(0);
				spOut.put("SERVICE_NAME", serviceResponse.getServiceName());
				spOut.put("ORDER_ID", serviceResponse.getOrderId());
				spOut.put("MBR_ID", serviceResponse.getMbrId());
				spOut.put("REFERENCE_KEY", serviceResponse.getReferenceKey());
				spOut.put("PROCESS_DATE", new MKKDateTime(serviceResponse.getProcessDate()).toDateString());
				spOut.put("SERVICE_RESULT", HibernateUtil.clobToString(serviceResponse.getServiceResult()));
			}
			else
				throw new KSPException(ErrorConstants.BS040_errorCode, "Kayıt bulunamamıştır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.OI_GET_NEXT_ASYNC_SERVICE_RESULT)
	public SP getNextAsyncServiceResult(SP spin) throws KSPException {
		SP spOut = new SP();

		Connection connection = null;
		ResultSet resultSet = null;
		PreparedStatement prepareStatement = null;
		try {

			call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);

			String mbrId = spin.getAsString("MBR_ID");
			String processDate = spin.getAsString("PROCESS_DATE");
			String serviceName = spin.getAsString("SERVICE_NAME");
			BigDecimal orderId = spin.existsAndNotBlank("ORDER_ID") ? spin.get("ORDER_ID").toBigDecimal() : BigDecimal.ONE;
			String apiType = spin.getAsStringNotFound(KSPParameterConstants.PARAM_API_TYPE);


			// Get maxOrderId
			SP serviceSP = new SP();
			serviceSP.put("MBR_ID", mbrId);
			serviceSP.put("SERVICE_NAME", serviceName);
			serviceSP.put("PROCESS_DATE", processDate);
			serviceSP.put("PRIVILAGE_EXISTS", true);
			serviceSP.put(KSPParameterConstants.PARAM_API_TYPE, apiType);
			serviceSP.setServiceName(MksServiceEnum.OI_GET_MAX_ASYNC_SERVICE_ORDER_ID);

			BigDecimal maxOrderId = ServiceExecuter.execute(serviceSP).get("MAX_ORDER_ID").toBigDecimal();

			if (orderId.compareTo(maxOrderId) <= 0)
				throw new KSPException(ErrorConstants.BS041_errorCode, "Belirtilen sıra numarası sistemdeki sıra numarasından büyük olmalıdır.");
			else if (orderId.compareTo(maxOrderId.add(BigDecimal.ONE)) > 0 && isRestrictedMember(mbrId))
				throw new KSPException(ErrorConstants.BS042_errorCode, "Sıra numarası ardışık olmalıdır. Son sıra numarası = {0} ", new String[] { maxOrderId.toString()});

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT ORDER_ID, REFERENCE_KEY, SERVICE_RESULT FROM OI_ASYNC_SERVICE_RESULT");
			queryBuilder.append(" WHERE MBR_ID = ?");
			queryBuilder.append("   AND SERVICE_NAME = ?");
			queryBuilder.append("   AND TRUNC(PROCESS_DATE) = ?");
			queryBuilder.append("   AND ORDER_ID IS NULL");
			queryBuilder.append("   AND API_TYPE = ?");
			queryBuilder.append(" FOR UPDATE SKIP LOCKED"); // Islem yapilan kaydi kilitlemek ve kilitli kaydi secmemek icin
			queryBuilder.append(" ORDER BY PROCESS_DATE");

			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);
			prepareStatement = connection.prepareStatement(queryBuilder.toString(), ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
			prepareStatement.setMaxRows(1);
			prepareStatement.setString(1, mbrId);
			prepareStatement.setString(2, serviceName);
			prepareStatement.setDate(3, new Date(new MKKDateTime(processDate).getTimeInMillies()));
			prepareStatement.setString(4, Strings.isEmpty(apiType) ? KSPConstants.SOAP : apiType);

			resultSet = prepareStatement.executeQuery();
			if (resultSet.next()) {
				// Update row OrderId
				resultSet.updateBigDecimal("ORDER_ID", orderId);
				resultSet.updateRow();

				// Return selected record
				spOut.put("MBR_ID", mbrId);
				spOut.put("SERVICE_NAME", serviceName);
				spOut.put("ORDER_ID", orderId);
				spOut.put("PROCESS_DATE", processDate);
				spOut.put("REFERENCE_KEY", resultSet.getString("REFERENCE_KEY"));
				spOut.put("SERVICE_RESULT", HibernateUtil.clobToString(resultSet.getClob("SERVICE_RESULT")));
			}
			else
				throw new KSPException(ErrorConstants.BS040_errorCode, "Kayıt bulunamamıştır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(connection, prepareStatement, resultSet);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.OI_GET_PENDING_ASYNC_SERVICE_RESULT_COUNT)
	public SP getPendingAsyncServiceResultCount(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);

			String mbrId = spin.getAsString("MBR_ID");
			String processDate = spin.getAsString("PROCESS_DATE");
			String serviceName = spin.getAsString("SERVICE_NAME");
			String apiType = spin.getAsStringNotFound(KSPParameterConstants.PARAM_API_TYPE);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select count(*) from OIAsyncServiceResult");
			queryBuilder.append(" where mbrId = :mbrId");
			queryBuilder.append("   and serviceName = :serviceName");
			queryBuilder.append("   and trunc(processDate) = :processDate");
			queryBuilder.append("   and orderId is null");
			queryBuilder.append("   and apiType = :apiType");


			@SuppressWarnings("unchecked")
			Query<Long> query = session.createQuery(queryBuilder.toString());
			query.setParameter("mbrId", mbrId);
			query.setParameter("serviceName", serviceName);
			query.setParameter("processDate", new MKKDateTime(processDate).getTime());
			query.setParameter("apiType", Strings.isEmpty(apiType) ? KSPConstants.SOAP : apiType);

			List<Long> list = query.list();

			spOut.put("PENDING_RESULT_COUNT", String.valueOf(!list.isEmpty() ? list.get(0) : BigDecimal.ZERO));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.OI_GET_MAX_ASYNC_SERVICE_ORDER_ID)
	public SP getMaxOrderId(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			if (!spin.existsAndNotBlank("PRIVILAGE_EXISTS"))
				call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);

			String mbrId = spin.getAsString("MBR_ID");
			String processDate = spin.getAsString("PROCESS_DATE");
			String serviceName = spin.getAsString("SERVICE_NAME");
			String apiType = spin.getAsStringNotFound(KSPParameterConstants.PARAM_API_TYPE);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select max(orderId) from OIAsyncServiceResult");
			queryBuilder.append(" where mbrId = :mbrId");
			queryBuilder.append("   and serviceName = :serviceName");
			queryBuilder.append("   and trunc(processDate) = :processDate");
			queryBuilder.append("   and apiType = :apiType");


			@SuppressWarnings("unchecked")
			Query<BigDecimal> query = session.createQuery(queryBuilder.toString());
			query.setParameter("mbrId", mbrId);
			query.setParameter("serviceName", serviceName);
			query.setParameter("processDate", new MKKDateTime(processDate).getTime());
			query.setParameter("apiType", Strings.isEmpty(apiType) ? KSPConstants.SOAP : apiType);


			List<BigDecimal> list = query.list();

			spOut.put("MAX_ORDER_ID", !list.isEmpty() ? list.get(0) : BigDecimal.ZERO);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.OI_GET_BULK_ASYNC_SERVICE_RESULT)
	public SP getBulkAsyncServiceResult(SP spin) throws KSPException {
		SP spOut = new SP();
		Iterator<Object[]> resultIterator = null;
		try {
			Session session = HibernateUtil.getSession();
			
			String mbrId = spin.getAsString("MBR_ID");
			
			Member memberInfo = new MemberModel().findByMbrId(mbrId);
			if (memberInfo == null)
				throw new KSPException(ErrorConstants.U001_errorCode, "Üye kodu geçerli değildir.");

			call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);

			String resultOrderCountStr = CacheUtil.getGeneralParamValue(GENERAL_PARAM_OE_QUERY_CSV_RESULT_ORDER_COUNT, "500");

			String messageId = spin.getAsString("MSG_ID");
			long firstMsgSeqNo = spin.get("FIRST_MSG_SEQ_NO").toLong();
			long lastMsgSeqNo = spin.get("LAST_MSG_SEQ_NO").toLong();
			if (lastMsgSeqNo - firstMsgSeqNo > Long.parseLong(resultOrderCountStr))
				throw new KSPException(ErrorConstants.RP100_errorCode, resultOrderCountStr +" den fazla sıra numarası sorgulanamaz", new String[] { resultOrderCountStr });

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select d.msgSeqNo, e.errorCode, d.dynamicErrorMessage, e.errorDesc ");
			queryBuilder.append("  from Message m, MessageDetail d, ErrorCode e");
			queryBuilder.append(" where m.objid = d.msgIdOid");
			queryBuilder.append("   and e.objid = d.errorCodeOid");
			queryBuilder.append("   and m.sdrMbrIdOid = :mbrIdOid");
			queryBuilder.append("   and m.messageId = :messageId");
			queryBuilder.append("   and d.msgSeqNo >= :firstMsgSeqNo");
			queryBuilder.append("   and d.msgSeqNo <= :lastMsgSeqNo");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("mbrIdOid", memberInfo.getObjid());
			query.setParameter("messageId", messageId);
			query.setParameter("firstMsgSeqNo", firstMsgSeqNo);
			query.setParameter("lastMsgSeqNo", lastMsgSeqNo);

			resultIterator = query.iterate();
			int index = 0;
			Object[] rowData;
			while (resultIterator.hasNext()) {
				rowData = resultIterator.next();
				spOut.put("LIST", index, "MSG_SEQ_NO", String.valueOf(rowData[0]));
				spOut.put("LIST", index, "ERROR_CODE", String.valueOf(rowData[1]));
				if (rowData[2] != null && StringUtils.isNotBlank(String.valueOf(rowData[2])))
					spOut.put("LIST", index, "ERROR_DESC", String.valueOf(rowData[2]));
				else
					spOut.put("LIST", index, "ERROR_DESC", String.valueOf(rowData[3]));

				index++;
			}

			if (spOut.getSize("LIST") == 0)
				throw new KSPException(ErrorConstants.RP008_errorCode, "Sorgu sonucu kayıt yoktur");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(resultIterator);
		}

		return spOut;
	}

	private boolean isRestrictedMember(String mbrId) {
		String[] restrictedMembers = CacheUtil.getGeneralParamValue("OI_RESTRICTED_ORDER_ID_MEMBER_LIST", "").split(";");
		for (String restrictedMemberId : restrictedMembers) {
			if (mbrId.equals(restrictedMemberId))
				return true;
		}

		return false;
	}

	@SuppressWarnings("unchecked")
	@OnlineService
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE_FOR_REPORT)
	public SP authForReports(SP spin) throws KSPException {
		SP authSP = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<Message> query = session.createQuery("select m from Message m where m.messageId =:messageId ");
			query.setParameter("messageId", spin.getAsStringNotFound("REQ_MESSAGE_ID"));
			List<Message> messageList = query.list();
			if (messageList.isEmpty())
				throw new KSPException(ErrorConstants.MY42_errorCode, "Mesaj Bilgisi kaydi tanimlanmis olmalidir.");
			Message message = messageList.get(0);
								
			String regexResponseCode = "<mks:Pair Name=\"REPORT_NAME\"><mks:Value>(.*?)</mks:Value>";
			Pattern patternResponse = Pattern.compile(regexResponseCode);
			Matcher matcherResponse = patternResponse.matcher(HibernateUtil.clobToString(message.getMsgLob()));
			String reportName = "";
			if (matcherResponse.find()) {
				reportName = matcherResponse.group(1);
			}		
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			query = session.createQuery("select rua from ReportUserAuth rua where rua.reportDefinition.objid = :reportDefOid and rua.mbrUserType.userMbrType = :userType  ");
			query.setParameter("reportDefOid", reportInfo.getReportDefinition().getObjid());
			query.setParameter("userType", KSPConstants.OI_KULLANICISI);
			if(query.list().isEmpty())
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının yetkisi olmalıdır.");
			authSP = new SP(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return authSP;
	}
	
	public static SP call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(SP spin) throws KSPException {
		SP spIn = new SP();

		String userCode = spin.getAsString("SENDER");
		String mbrId = spin.existsAndNotBlank("MBR_ID") ? spin.getAsString("MBR_ID") : spin.getAsString("SENDER_MEMBER");
		String msgType = spin.getAsString("TYPE");
		String msgPurpose = spin.getAsString("PURPOSE");

		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put("USER_CODE", userCode);
		spIn.put("MBR_ID", mbrId);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_PURPOSE", msgPurpose);
		spIn = ServiceExecuter.execute(spIn);

		if (spIn.isEmpty()) {
			throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının yetkisi olmalıdır.");
		}

		return spIn;
	}

}