package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPORT_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_DEAD_QUEUE_MESSAGES_LIST;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_OLD_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_REPORT_NAME;

import java.sql.Clob;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

@Component(name = MksComponent.Management)
public class DeadQueueMessage {
	
 
	private DeadQueueMessage() {}

	@SuppressWarnings("unchecked")
	public static SP getDeadQueueMessage(String duration) throws KSPException {
		
		SP deadQueueMessage = new SP();
		try {
			Session session = HibernateUtil.getSession();
			SP deadQueueMessageMSGLOB = new SP();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select dqm.message, dqm.errorCode, dqm.errorDesc, dqm.opDate, msg.messageId ");
			queryBuilder.append("  from DeadQueueMessage dqm, Message msg ");
			queryBuilder.append(" where dqm.msgIdOid = msg.objid");
			queryBuilder.append("   and dqm.opDate >= :opDate ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_DATE, MKKDateTimeUtil.addMinutes(-(Integer.parseInt(duration))).getTime());
			
			List<Object[]> deadQueueMsgList = query.list();
			
			int index = 0;	
			for (Object[] deadQueueMsg : deadQueueMsgList) {
				String msgLob = HibernateUtil.clobToString((Clob) deadQueueMsg[0]);
				String errorCode = Tools.defaultEmptyIfNull(deadQueueMsg[1]);
				String errorDesc = Tools.defaultEmptyIfNull(deadQueueMsg[2]);
				Date opDate = (Date) deadQueueMsg[3];
				String msgId = String.valueOf(deadQueueMsg[4]);

				deadQueueMessage.putTableCell(SERVICE_PARAM_DEAD_QUEUE_MESSAGES_LIST, index, SERVICE_PARAM_MESSAGE_ID, msgId);
				deadQueueMessage.putTableCell(SERVICE_PARAM_DEAD_QUEUE_MESSAGES_LIST, index, SERVICE_PARAM_ERROR_CODE, errorCode);
				deadQueueMessage.putTableCell(SERVICE_PARAM_DEAD_QUEUE_MESSAGES_LIST, index, SERVICE_PARAM_ERROR_DESC, errorDesc);
				deadQueueMessage.putTableCell(SERVICE_PARAM_DEAD_QUEUE_MESSAGES_LIST, index, SERVICE_PARAM_OP_DATE, MKKDateTimeUtil.formatAsTuribDateTime(opDate));

				deadQueueMessageMSGLOB.impose(msgLob.toCharArray());
				
			
					deadQueueMessage.putTableCell(SERVICE_PARAM_DEAD_QUEUE_MESSAGES_LIST, index, SERVICE_PARAM_REPORT_NAME, deadQueueMessageMSGLOB.getAsStringNotFound(PARAM_KEY_REPORT_NAME));
					deadQueueMessage.putTableCell(SERVICE_PARAM_DEAD_QUEUE_MESSAGES_LIST, index, SERVICE_PARAM_PURPOSE, deadQueueMessageMSGLOB.getAsStringNotFound(PARAM_KEY_PURPOSE));
					deadQueueMessage.putTableCell(SERVICE_PARAM_DEAD_QUEUE_MESSAGES_LIST, index, SERVICE_PARAM_OLD_SERVICE_NAME, deadQueueMessageMSGLOB.getAsStringNotFound(PARAM_KEY_OLD_SERVICE_NAME));
				
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return deadQueueMessage;
		
	}

}
