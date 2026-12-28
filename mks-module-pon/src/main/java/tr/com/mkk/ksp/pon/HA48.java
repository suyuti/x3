package tr.com.mkk.ksp.pon;

import static tr.com.mkk.ksp.common.intface.KSPConstants.OP_STAT_IPTAL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.OP_STAT_ONAY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_LMT_ISSUE_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_LMT_ISSUE_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISSUE_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;
import tr.com.mkk.ksp.securities.orm.LmtOperation;
import tr.com.mkk.ksp.securities.orm.LmtOperationUpdate;
@Component(name = MksComponent.Pon)
public class HA48 {

	@MksService(serviceName = MksServiceEnum.MKK_HA48_APPROVE_LMT_OPERATION_UPDATE)
	public SP approveLmtOperationUpdate(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			Session session     = HibernateUtil.getSession();
			String userCode     = spIn.getAsString(PARAM_KEY_SENDER);
			String msgFunction  = spIn.getAsString(PARAM_KEY_PURPOSE);
			String msgType      = spIn.getAsString(PARAM_KEY_TYPE);
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
			String messageIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);

			PonUtil.checkUserPrivilage(userCode, senderMember, msgType, msgFunction);
			
			SP notificationSP = new SP();
			notificationSP.put(KSPConstants.MESSAGE_PARAM_TYPE,    msgType);
			notificationSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, msgFunction);

			String oldIssueLimNo = spIn.getAsString(PARAM_KEY_OLD_LMT_ISSUE_LIMIT_NO);
			String newIssueLimNo = spIn.getAsString(PARAM_KEY_NEW_LMT_ISSUE_LIMIT_NO);
			String isinMicOid    = spIn.getAsString(PARAM_KEY_ISIN_MIC_OID);
			BigDecimal oldAmount = new BigDecimal(spIn.getAsString(PARAM_KEY_OLD_AMOUNT));
			BigDecimal newAmount = new BigDecimal(spIn.getAsString(PARAM_KEY_NEW_AMOUNT));

			LmtIssueLimit oldLmtIssueLimit = getDefinedLimit(oldIssueLimNo, OP_STAT_ONAY);
			
			if (null == oldLmtIssueLimit)
				throw new KSPException(ErrorConstants.LM006_errorCode, "Limit numarası sistemde mevcut değildir!");
			
			LmtIssueLimit newLmtIssueLimit = getDefinedLimit(newIssueLimNo, OP_STAT_ONAY);
			
			if (null == newLmtIssueLimit)
				throw new KSPException(ErrorConstants.LM006_errorCode, "Limit numarası sistemde mevcut değildir!");
			
			BigDecimal updatedOldLmtIssueLimitRemainder = oldLmtIssueLimit.getRemainder().add(oldAmount);
			BigDecimal updatedNewLmtIssueLimitRemainder = newLmtIssueLimit.getRemainder().subtract(newAmount);
			
			if(updatedOldLmtIssueLimitRemainder.compareTo(oldLmtIssueLimit.getAmount()) > 0 )
				throw new KSPException(ErrorConstants.HA76_errorCode, "İhraç Tavan limiti aşılamaz.");
					
			if(updatedNewLmtIssueLimitRemainder.compareTo(new BigDecimal(0)) < 0 )
				throw new KSPException(ErrorConstants.HA77_errorCode, "İhraç Tavan limiti yeterli değildir.");
			
			oldLmtIssueLimit.setRemainder(updatedOldLmtIssueLimitRemainder);
			newLmtIssueLimit.setRemainder(updatedNewLmtIssueLimitRemainder);
			
			session.update(oldLmtIssueLimit);
			session.update(newLmtIssueLimit);

			LmtOperation lmtOperation = getLmtOperation(oldLmtIssueLimit.getObjid(), isinMicOid);
			lmtOperation.setIssueLimit(newLmtIssueLimit);
			session.update(lmtOperation);

			LmtOperationUpdate lmtOperationUpdate = getLmtOperationUpdate(spIn.getAsString(PARAM_KEY_OBJID));
			
			if (null == lmtOperationUpdate)
				throw new KSPException(ErrorConstants.HA75_errorCode, "Hatalı limit bilgisi güncelleme talebi sistemde mevcut değildir!");
			
			lmtOperationUpdate.setAppMsgIdOid(messageIdOid);
			lmtOperationUpdate.setOpStat(OP_STAT_ONAY);
			
			session.update(lmtOperationUpdate);
			session.flush();
			
			PonUtil.call_NOTIFICATION(notificationSP, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.MKK_HA48_REJECT_LMT_OPERATION_UPDATE)
	public SP refuseLmtOperationUpdate(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			Session session = HibernateUtil.getSession();
			
			String userCode     = spIn.getAsString(PARAM_KEY_SENDER);
			String msgFunction  = spIn.getAsString(PARAM_KEY_PURPOSE);
			String msgType      = spIn.getAsString(PARAM_KEY_TYPE);
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
			String messageIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);

			PonUtil.checkUserPrivilage(userCode, senderMember, msgType, msgFunction);
			
			SP notificationSP = new SP();
			notificationSP.put(KSPConstants.MESSAGE_PARAM_TYPE,    msgType);
			notificationSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, msgFunction);
			
			LmtOperationUpdate lmtOperationUpdate = getLmtOperationUpdate( spIn.getAsString(PARAM_KEY_OBJID));
			
			if (null == lmtOperationUpdate)
				throw new KSPException(ErrorConstants.HA75_errorCode, "Hatalı limit bilgisi güncelleme talebi sistemde mevcut değildir!");
			
			lmtOperationUpdate.setRecordStatus(KSPConstants.STATUS_DELETED);
			lmtOperationUpdate.setAppMsgIdOid(messageIdOid);
			lmtOperationUpdate.setOpStat(OP_STAT_IPTAL);
			
			session.update(lmtOperationUpdate);
			session.flush();
			
			PonUtil.call_NOTIFICATION(notificationSP, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	private LmtIssueLimit getDefinedLimit(String issueLimitNo, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select issueLim                              ");
			queryBuilder.append("    from LmtIssueLimit issueLim                ");
			queryBuilder.append("   where issueLim.issueLimitNo =:issueLimitNo  ");

			if (!StringUtils.isEmpty(opStat))
				queryBuilder.append(" and issueLim.opStat =:opStat              ");

			Query<LmtIssueLimit> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISSUE_LIMIT_NO, issueLimitNo);

			if (!StringUtils.isEmpty(opStat))
				query.setParameter(QUERY_PARAM_OP_STAT, opStat);

			List<LmtIssueLimit> list = query.list();
			
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	private LmtOperation getLmtOperation(String issueLimitObjectId, String isinMicOid) throws DaoException {

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select lmtOp                                ");
		queryBuilder.append("  from LmtOperation lmtOp                   ");
		queryBuilder.append(" where lmtOp.issueLimit.objid =:issueLimOid ");
		queryBuilder.append(" and lmtOp.isinMicOid         =:isinMicOid  ");

		Query<LmtOperation> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
		query.setParameter("issueLimOid", issueLimitObjectId);
		query.setParameter("isinMicOid",  isinMicOid);

		return query.list().get(0);

	}

	@SuppressWarnings("unchecked")
	private LmtOperationUpdate getLmtOperationUpdate(String objectId) throws DaoException {

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select lmtOperationUpdate                     ");
		queryBuilder.append("  from LmtOperationUpdate lmtOperationUpdate  ");
		queryBuilder.append(" where lmtOperationUpdate.objid=:objid        ");

		Query<LmtOperationUpdate> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
		query.setParameter(QUERY_PARAM_OBJID, objectId);

		return query.list().get(0);

	}

}
