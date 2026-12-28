package tr.com.mkk.ksp.pon;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISSUE_LIMIT_NO;

import java.util.List;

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
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.securities.orm.LmtOperationUpdate;

@Component(name = MksComponent.Pon)
public class HA47 {
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.HA47_CREATE_LMT_OPERATION_UPDATE)
	public SP createLmtOperationUpdate(SP spIn) throws KSPException, DaoException {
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
			
			Query<String> queryGetLmtIssueOid = session.createQuery("select objid from LmtIssueLimit where issueLimitNo = :issueLimitNo ");
			queryGetLmtIssueOid.setParameter(QUERY_PARAM_ISSUE_LIMIT_NO, spIn.getAsString(PonConstants.NEW_ISSUE_LIMIT_NO));
			
			List<String> lmtIssueOid = queryGetLmtIssueOid.list();
			
			if (lmtIssueOid == null)
				throw new KSPException(ErrorConstants.LM006_errorCode, "Limit numarası sistemde mevcut değildir!");

			LmtOperationUpdate lmtOperationUpdate = new LmtOperationUpdate();
			lmtOperationUpdate.setOldLmtIssueLimitOid(spIn.getAsString(PonConstants.OLD_ISSUE_LIMIT_NO_OID));
			lmtOperationUpdate.setIsinMicOid(spIn.getAsString(PARAM_KEY_ISIN_MIC_OID));
			lmtOperationUpdate.setNewLmtIssueLimitOid(lmtIssueOid.get(0));
			lmtOperationUpdate.setEntMsgIdOid(messageIdOid);
			lmtOperationUpdate.setAmount(spIn.get(PARAM_KEY_AMOUNT).toBigDecimal());
			lmtOperationUpdate.setOpStat(KSPConstants.OP_STAT_GIRIS);

			session.save(lmtOperationUpdate);
			session.flush();
			
			PonUtil.call_NOTIFICATION(notificationSP, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", false);			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
}
