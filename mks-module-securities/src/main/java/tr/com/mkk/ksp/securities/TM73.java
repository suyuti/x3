/*
 * Created on 28.Mar.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.securities;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.SecNomBearerEntry;
import tr.com.mkk.ksp.securities.orm.SecNomBearerState;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author meroglu
 *
 */
@Component(name = MksComponent.Securities)
public class TM73 {

	private TM73() {
	}
	
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM73_APPROVE)
	public static SP approveNevi(SP spin) throws KSPException {
		SP spOut = new SP();

		String msgFunction  = spin.getAsString("PURPOSE");
		String msgType      = spin.getAsString("TYPE");
		String senderMember = spin.getAsString("SENDER_MEMBER");
		String sender       = spin.getAsString("SENDER");
		String messageIdOid = spin.getAsString("MESSAGE_OID");
		String neviObjid    = spin.getAsString("OBJID");

		try {
			SP privilage = new SP();
			privilage.put("USER_CODE", sender);
			privilage.put("MSG_TYPE", msgType);
			privilage.put("MSG_PURPOSE", msgFunction);
			privilage.put("MBR_ID", senderMember);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			Session session = HibernateUtil.getSession();
			
			SecNomBearerEntry secNomBearerEntry = session.get(SecNomBearerEntry.class, neviObjid);

			if (!secNomBearerEntry.getOpStat().equals(SecuritiesConstants.NEVI_OP_STAT_ENTRY))
				throw new KSPException(ErrorConstants.TM616_errorCode, "Kıymet Nev\'i Bilgileri tablosunda kaydın durumu Giriş olmalıdır.");

			EntityUtil.lockObjectWithNoWait(secNomBearerEntry);

			secNomBearerEntry.setOpStat(SecuritiesConstants.NEVI_OP_STAT_APPROVE);
			secNomBearerEntry.setAppMsgIdOid(messageIdOid);
			session.update(secNomBearerEntry);

			deactiveStateRecords(secNomBearerEntry.getIsinMicOid());
			
			SecNomBearerState secNomBearerState = new SecNomBearerState();
			secNomBearerState.setSecNomBearerOid(neviObjid);
			secNomBearerState.setIsinMicOid(secNomBearerEntry.getIsinMicOid());
			secNomBearerState.setOpStat(SecuritiesConstants.NEVI_OP_STAT_ACTIVE);
			secNomBearerState.setNomBearer(secNomBearerEntry.getNomBearer());
			secNomBearerState.setMixDate(secNomBearerEntry.getMixDate());
			session.save(secNomBearerState);
			session.flush();
			
			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM73_CANCEL)
	public static SP cancelNevi(SP spin) throws KSPException {
		SP spOut = new SP();

		String msgFunction  = spin.getAsString("PURPOSE");
		String msgType      = spin.getAsString("TYPE");
		String senderMember = spin.getAsString("SENDER_MEMBER");
		String sender       = spin.getAsString("SENDER");
		String neviObjid    = spin.getAsString("OBJID");

		try {
			SP privilage = new SP();
			privilage.put("USER_CODE", sender);
			privilage.put("MSG_TYPE", msgType);
			privilage.put("MSG_PURPOSE", msgFunction);
			privilage.put("MBR_ID", senderMember);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			Session session = HibernateUtil.getSession();
			SecNomBearerEntry secNomBearerEntry = session.get(SecNomBearerEntry.class, neviObjid);

			if (!secNomBearerEntry.getOpStat().equals(SecuritiesConstants.NEVI_OP_STAT_ENTRY))
				throw new KSPException(ErrorConstants.TM616_errorCode, "Kıymet Nev\'i Bilgileri tablosunda kaydın durumu Giriş olmalıdır.");

			EntityUtil.lockObjectWithNoWait(secNomBearerEntry);

			secNomBearerEntry.setOpStat(SecuritiesConstants.NEVI_OP_STAT_CANCEL);
			session.update(secNomBearerEntry);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	public static void deactiveStateRecords(String isinMicOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("update SecNomBearerState set opStat = :newOpStat, dateUpdated = :updateDate where isinMicOid = :isinMicOid and opStat = :opStat");
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT     , SecuritiesConstants.NEVI_OP_STAT_ACTIVE);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_NEW_OP_STAT , SecuritiesConstants.NEVI_OP_STAT_PASIVE);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_UPDATE_DATE , new MKKDateTime().getDateTime());
			
			int updateResult = query.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "deactiveStateRecords >> " + updateResult + " records updated");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}