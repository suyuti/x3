package tr.com.mkk.oi.util;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.OILoggerConstants;
import tr.com.mkk.ksp.onlineintegration.orm.OIMessageDetails;
import tr.com.mkk.ksp.onlineintegration.orm.OIMessages;
import tr.com.mkk.ws.schemas.oilogger.LogRequestType;

public class OILoggerUtils {
	/**
	 * prepares a logresult xml document using the given response code and description.
	 * 
	 * used when jibx marshalling fails. should be updated on schema changes.
	 * 
	 * @param code
	 * @param desc
	 * @return
	 */
	public static String getLogResult(String code, String desc) {
		StringBuilder sb = new StringBuilder();

		sb.append("<logresult xmlns=\"").append(OILoggerConstants.NS_OILOGGER).append("\">")
				.append("<code>").append(code).append("</code>")
				.append("<desc>").append(desc).append("</desc>")
				.append("</logresult>");

		return sb.toString();
	}

	/**
	 * Creates a OIMessageDetail object out of a given LogRequestType object and the object id of the parent message record.
	 *
	 * @param logRequest
	 * @param mesgOid
	 * @return
	 */
	public static OIMessageDetails newMessageDetail(LogRequestType logRequest, OIMessages msg) throws Exception {
		OIMessageDetails mDetail = new OIMessageDetails();

		mDetail.setOiMessageOid(msg.getObjid());

		if (null != logRequest.getMessage())
			mDetail.setMessage(HibernateUtil.stringToClob(logRequest.getMessage()));

		mDetail.setReturnCode(logRequest.getReturnCode());
		String desc = logRequest.getReturnDesc();
		if (null != desc) {
			if (desc.length() > OILoggerConstants.MAX_LEN_RETURN_DESC)
				desc = desc.substring(0, OILoggerConstants.MAX_LEN_RETURN_DESC);
			
			mDetail.setReturnDesc(desc);
		}

		mDetail.setChannel(logRequest.getChannel());
		mDetail.setType(logRequest.getLogType());
		mDetail.setProcessDate(new MKKDateTime(true).getTime());
		mDetail.setProcessTime(MKKDateTimeUtil.formatAsTime());

		return mDetail;
	}

	public static String newMessage(LogRequestType logRequest) throws Exception {

		Session session = HibernateUtil.getSession(KSPConstants.KEPDS);

		OIMessages message = new OIMessages();

		message.setClientIp(logRequest.getClientIP());
		message.setDpTid(logRequest.getDpTid());
		message.setMemberCode(logRequest.getMemberCode());
		message.setSenderRef(logRequest.getSenderRef());
		message.setServiceName(logRequest.getServiceName());
		message.setMessage(HibernateUtil.stringToClob(logRequest.getMessage()));
		message.setSendFlag(OILoggerConstants.FLAG_UNSENT);
		message.setProcessDate(new MKKDateTime(true).getTime());
		message.setProcessTime(MKKDateTimeUtil.formatAsTime());
		if(StringUtils.isNoneBlank(logRequest.getApi()))
			message.setApiType(logRequest.getApi());

		session.save(message);
		session.flush();

		HibernateUtil.evict(message, session);

		return message.getObjid();
	}
}
