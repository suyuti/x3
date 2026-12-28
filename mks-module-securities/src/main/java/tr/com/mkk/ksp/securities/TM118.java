package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;

import java.math.BigDecimal;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.orm.VarantKiymetItfaDetay;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DistMbrsForVarantIsin;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aaytar
 */
@Component(name = MksComponent.Securities)
public class TM118 {

	public static void createDistMbrsForVarantIsin(DistMbrsForVarantIsin relatedEntry, String messageOid, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			DistMbrsForVarantIsin distMbr = new DistMbrsForVarantIsin();
			distMbr.setDistMbrIdOid(relatedEntry.getDistMbrIdOid());
			distMbr.setIsinOid(relatedEntry.getIsinOid());
			distMbr.setIssuerMbrIdOid(relatedEntry.getIssuerMbrIdOid());
			distMbr.setMsgIdOid(messageOid);
			distMbr.setDistCsdAccIdOid(relatedEntry.getDistCsdAccIdOid());
			distMbr.setProcessDate(new MKKDateTime().getDateTime());
			distMbr.setApFlag(KSPConstants.ACTIVE);
			distMbr.setProcessTime(new MKKDateTime(false).toTimeString(":"));
			distMbr.setOpStat(opStat);
			relatedEntry.setApFlag(KSPConstants.PASSIVE);
			session.update(relatedEntry);
			session.save(distMbr);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM118_APPROVE_ENTRY)
	public SP approveEntry(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String 	objid = inSp.getAsString(PARAM_KEY_OBJID);
			
			DistMbrsForVarantIsin relatedEntry = session.get(DistMbrsForVarantIsin.class, objid);
			if (null == SecuritiesUtil.anyDistMbrsForVarantIsin(relatedEntry.getIsinOid(), relatedEntry.getIssuerMbrIdOid(), SecuritiesConstants.OP_STAT_ENTRY))
				throw new KSPException(ErrorConstants.TM734_errorCode, "");

			createDistMbrsForVarantIsin(relatedEntry, inSp.getAsString(PARAM_KEY_MESSAGE_OID), SecuritiesConstants.OP_STAT_APPROVE);
			
			inSp.put(PARAM_KEY_PURPOSE, SecuritiesConstants.PURPOSE_TM118_APPROVE);
			inSp.put(PARAM_KEY_MSG_FUNCTION, SecuritiesConstants.PURPOSE_TM118_APPROVE);
			inSp.put(PARAM_KEY_MSG_FUNCTION_OID, SecuritiesUtil.getDefinedMsgFuncOid("", SecuritiesConstants.PURPOSE_TM118_APPROVE));
			
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return  new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM118_CANCEL_ENTRY)
	public SP cancelEntry(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			String objid = inSp.getAsString(PARAM_KEY_OBJID);
			
			DistMbrsForVarantIsin relatedEntry = session.get(DistMbrsForVarantIsin.class, objid);
			if (null == SecuritiesUtil.anyDistMbrsForVarantIsin(relatedEntry.getIsinOid(), relatedEntry.getIssuerMbrIdOid(), SecuritiesConstants.OP_STAT_ENTRY))
				throw new KSPException(ErrorConstants.TM734_errorCode, "");

			createDistMbrsForVarantIsin(relatedEntry, inSp.getAsString(PARAM_KEY_MESSAGE_OID), SecuritiesConstants.OP_STAT_CANCEL);
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	// SECURITIES_TM118_APPROVE_UPDATE_ENTRY
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM118_APPROVE_UPDATE_ENTRY)
	public SP approveUpdateEntry(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String objid = inSp.getAsString(PARAM_KEY_OBJID);
			DistMbrsForVarantIsin relatedEntry = session.get(DistMbrsForVarantIsin.class, objid);
			if (null == SecuritiesUtil.anyDistMbrsForVarantIsin(relatedEntry.getIsinOid(), relatedEntry.getIssuerMbrIdOid(), SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS))
				throw new KSPException(ErrorConstants.TM657_errorCode, "");

			createDistMbrsForVarantIsin(relatedEntry, inSp.getAsString(PARAM_KEY_MESSAGE_OID), SecuritiesConstants.OP_STAT_APPROVE);
		
			inSp.put(PARAM_KEY_PURPOSE, SecuritiesConstants.PURPOSE_TM118_APPROVE);
			inSp.put(PARAM_KEY_MSG_FUNCTION, SecuritiesConstants.PURPOSE_TM118_APPROVE); 
			inSp.put(PARAM_KEY_MSG_FUNCTION_OID, SecuritiesUtil.getDefinedMsgFuncOid("", SecuritiesConstants.PURPOSE_TM118_APPROVE));
			
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM118_CANCEL_UPDATE_ENTRY)
	public SP cancelUpdateEntry(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String objid = inSp.getAsString(PARAM_KEY_OBJID);
			DistMbrsForVarantIsin relatedEntry = session.get(DistMbrsForVarantIsin.class, objid);
			if (null == SecuritiesUtil.anyDistMbrsForVarantIsin(relatedEntry.getIsinOid(), relatedEntry.getIssuerMbrIdOid(), SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS))
				throw new KSPException(ErrorConstants.TM657_errorCode, "");

			createDistMbrsForVarantIsin(relatedEntry, inSp.getAsString(PARAM_KEY_MESSAGE_OID), SecuritiesConstants.OP_STAT_CANCEL);
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM118_ACCEPT_ENTRY)
	public SP acceptEntry(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String objid = inSp.getAsString(PARAM_KEY_OBJID);
			DistMbrsForVarantIsin relatedEntry = session.get(DistMbrsForVarantIsin.class, objid);
			if (null == SecuritiesUtil.anyDistMbrsForVarantIsin(relatedEntry.getIsinOid(), relatedEntry.getIssuerMbrIdOid(), SecuritiesConstants.OP_STAT_APPROVE))
				throw new KSPException(ErrorConstants.TM658_errorCode, "");

			createDistMbrsForVarantIsin(relatedEntry, inSp.getAsString(PARAM_KEY_MESSAGE_OID), SecuritiesConstants.OP_STAT_KABUL_GIRIS);
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM118_APPROVE_ACCEPT_ENTRY)
	public SP approvetAcceptEntry(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String objid = inSp.getAsString(PARAM_KEY_OBJID);
			
			DistMbrsForVarantIsin relatedEntry = session.get(DistMbrsForVarantIsin.class, objid);
			if (null == SecuritiesUtil.anyDistMbrsForVarantIsin(relatedEntry.getIsinOid(), relatedEntry.getIssuerMbrIdOid(), SecuritiesConstants.OP_STAT_KABUL_GIRIS))
				throw new KSPException(ErrorConstants.TM659_errorCode, "");
			
			DistMbrsForVarantIsin kontrolVisin = SecuritiesUtil.anyDistMbrsForVarantIsin(relatedEntry.getIsinOid(), relatedEntry.getIssuerMbrIdOid(), SecuritiesConstants.STAT_KABUL_ONAY);
			
			if (null != kontrolVisin) {
				kontrolVisin.setApFlag(KSPConstants.PASSIVE);
				session.update(kontrolVisin);
				session.flush();
			}
			
			createDistMbrsForVarantIsin(relatedEntry, inSp.getAsString(PARAM_KEY_MESSAGE_OID), SecuritiesConstants.OP_STAT_KABUL_ONAY);
			
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.SECURITIES_GET_VARANTDESC_BY_ISINOID);
			spIn.put(PARAM_KEY_ISIN_OID, relatedEntry.getIsinOid());
			spIn = ServiceExecuter.execute(spIn);

			if (spIn.existsKey("VARANT_DESC_OBJID")) {
				String varantDescOid = spIn.getAsString("VARANT_DESC_OBJID");

				StringBuilder updateBuilder = new StringBuilder();
				updateBuilder.append("update VarantKiymetItfaDetay ");
				updateBuilder.append("   set distMbrIdOid = :distMbrIdOid, distAccOid = :distAccOid");
				updateBuilder.append(" where varantDescOid = :vrntDescOid ");

				Query<?> query = session.createQuery(updateBuilder.toString());
				query.setParameter("vrntDescOid" , varantDescOid);
				query.setParameter("distMbrIdOid", relatedEntry.getDistMbrIdOid());
				query.setParameter("distAccOid"  , relatedEntry.getDistCsdAccIdOid());
				int updatedRecordCount = query.executeUpdate();

				MkkLogger.log(MkkLevel.INFO, "approvetAcceptEntry >> Güncellenen kayıt sayısı : " + updatedRecordCount);

				if (updatedRecordCount == 0) {
					VarantKiymetItfaDetay vkid = new VarantKiymetItfaDetay();
					vkid.setDistMbrIdOid(relatedEntry.getDistMbrIdOid());
					vkid.setDistAccOid(relatedEntry.getDistCsdAccIdOid());
					vkid.setVarantDescOid(varantDescOid);
					vkid.setRatio(BigDecimal.ZERO);
					
					session.save(vkid);
					session.flush();
				}
			}
			
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM118_CANCEL_ACCEPT_ENTRY)
	public SP cancelAcceptEntry(SP inSp) throws KSPException {
		try {
			Session	session = HibernateUtil.getSession();
			
			String objid = inSp.getAsString(PARAM_KEY_OBJID);
			DistMbrsForVarantIsin relatedEntry = session.get(DistMbrsForVarantIsin.class, objid);
			if (null == SecuritiesUtil.anyDistMbrsForVarantIsin(relatedEntry.getIsinOid(), relatedEntry.getIssuerMbrIdOid(), SecuritiesConstants.OP_STAT_KABUL_GIRIS))
				throw new KSPException(ErrorConstants.TM659_errorCode, "");

			createDistMbrsForVarantIsin(relatedEntry, inSp.getAsString(PARAM_KEY_MESSAGE_OID), SecuritiesConstants.OP_STAT_APPROVE);
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM118_REFUSE_ENTRY)
	public SP refuseEntry(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String objid = inSp.getAsString(PARAM_KEY_OBJID);
			DistMbrsForVarantIsin relatedEntry = session.get(DistMbrsForVarantIsin.class, objid);
			if (null == SecuritiesUtil.anyDistMbrsForVarantIsin(relatedEntry.getIsinOid(), relatedEntry.getIssuerMbrIdOid(), SecuritiesConstants.OP_STAT_APPROVE))
				throw new KSPException(ErrorConstants.TM658_errorCode, "");

			createDistMbrsForVarantIsin(relatedEntry, inSp.getAsString(PARAM_KEY_MESSAGE_OID), SecuritiesConstants.OP_STAT_RED_GIRIS);
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM118_APPROVE_REFUSE_ENTRY)
	public SP approveRefuseEntry(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String objid = inSp.getAsString(PARAM_KEY_OBJID);
			DistMbrsForVarantIsin relatedEntry = session.get(DistMbrsForVarantIsin.class, objid);
			if (null == SecuritiesUtil.anyDistMbrsForVarantIsin(relatedEntry.getIsinOid(), relatedEntry.getIssuerMbrIdOid(),  SecuritiesConstants.OP_STAT_RED_GIRIS))
				throw new KSPException(ErrorConstants.TM733_errorCode, "");

			createDistMbrsForVarantIsin(relatedEntry, inSp.getAsString(PARAM_KEY_MESSAGE_OID), SecuritiesConstants.OP_STAT_RED_ONAY);
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM118_CANCEL_REFUSE_ENTRY)
	public SP cancelRefuseEntry(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String objid = inSp.getAsString(PARAM_KEY_OBJID);
			DistMbrsForVarantIsin relatedEntry = session.get(DistMbrsForVarantIsin.class, objid);
			if (null == SecuritiesUtil.anyDistMbrsForVarantIsin(relatedEntry.getIsinOid(), relatedEntry.getIssuerMbrIdOid(),
					SecuritiesConstants.OP_STAT_RED_GIRIS))
				throw new KSPException(ErrorConstants.TM733_errorCode, "");

			createDistMbrsForVarantIsin(relatedEntry, inSp.getAsString(PARAM_KEY_MESSAGE_OID), SecuritiesConstants.OP_STAT_APPROVE);
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return new SP();
	}
}