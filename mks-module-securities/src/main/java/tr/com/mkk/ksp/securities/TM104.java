package tr.com.mkk.ksp.securities;

import org.hibernate.Session;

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
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Emtia;
import tr.com.mkk.ksp.securities.orm.EmtiaEntry;

@Component(name = MksComponent.Securities)
public class TM104 {

	@MksService(serviceName = MksServiceEnum.SECURITIES_NEW_EMTIA_ENTRY)
	public SP newEmtia(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String emtia = spIn.getAsString("EMTIA");
			String emtiaDesc = spIn.getAsString("EMTIA_DESC");
			String user_code = spIn.getAsString("SENDER");
			String senderMember = spIn.getAsString("SENDER_MEMBER");

			SP privilage = new SP();
			privilage.put("USER_CODE", user_code);
			privilage.put("MSG_TYPE", KSPConstants.KIYMET_TANIMLAMA);
			privilage.put("MSG_PURPOSE", SecuritiesConstants.PURPOSE_NEW_EMTIA_ENTRY);
			privilage.put("MBR_ID", senderMember);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (null != SecuritiesUtil.getDefinedEmtia(emtia, ""))
				throw new KSPException(ErrorConstants.TM041_errorCode, "İlgili Emtia kodu önceden tanımlanmıştır.");

			if (null != SecuritiesUtil.getDefinedEmtiaEntry(emtia, "", ""))
				throw new KSPException(ErrorConstants.TM042_errorCode, "İlgili Emtia kodunun Giriş durumunda kaydı bulunmaktadır. ");

			EmtiaEntry entry = new EmtiaEntry();
			entry.setEmtiaCode(emtia);
			entry.setEmtiaDesc(emtiaDesc);
			entry.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			entry.setOpStat(SecuritiesConstants.STAT_GIRIS);
			session.save(entry);
			session.flush();
			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_EMTIA_ENTRY)
	public SP updateEmtia(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String emtiaCode = spIn.getAsString("EMTIA");
			String emtiaDesc = spIn.getAsString("EMTIA_DESC");
			String userCode = spIn.getAsString("SENDER");
			String senderMember = spIn.getAsString("SENDER_MEMBER");
			String objIdEmtia = spIn.getAsString("OBJID");

			SP privilage = new SP();
			privilage.put("USER_CODE", userCode);
			privilage.put("MSG_TYPE", KSPConstants.KIYMET_TANIMLAMA);
			privilage.put("MSG_PURPOSE", SecuritiesConstants.PURPOSE_UPDATE_EMTIA);
			privilage.put("MBR_ID", senderMember);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (null != SecuritiesUtil.getDefinedEmtia(emtiaCode, objIdEmtia))
				throw new KSPException(ErrorConstants.TM041_errorCode, "İlgili Emtia kodu önceden tanımlanmıştır.");

			if (null != SecuritiesUtil.getDefinedEmtiaEntry("", "", emtiaCode))
				throw new KSPException(ErrorConstants.TM042_errorCode, "İlgili Emtia kodunun Giriş durumunda kaydı bulunmaktadır. ");

			Emtia emtia = SecuritiesUtil.getDefinedEmtia("", objIdEmtia);
			if (null == emtia)
				throw new KSPException(ErrorConstants.TM043_errorCode, "İlgili Emtia kodu tanımlı değildir.");
			else {
				if (null != SecuritiesUtil.getDefinedEmtiaEntry(objIdEmtia, "", ""))
					throw new KSPException(ErrorConstants.TM042_errorCode, "İlgili Emtia kodunun Giriş durumunda kaydı bulunmaktadır. ");

				EmtiaEntry entry = new EmtiaEntry();
				entry.setEmtiaCode(emtiaCode);
				entry.setEmtiaDesc(emtiaDesc);
				entry.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				entry.setOpStat(SecuritiesConstants.STAT_GUNCELLEME);
				entry.setEmtia(emtia);
				session.save(entry);
				session.flush();

				SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_DELETE_EMTIA_ENTRY)
	public SP deleteEmtia(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String emtiaCode = spIn.getAsString("EMTIA");
			String emtiaDesc = spIn.getAsString("EMTIA_DESC");
			String objid = spIn.getAsString("OBJID");
			String userCode = spIn.getAsString("SENDER");
			String senderMember = spIn.getAsString("SENDER_MEMBER");

			SP privilage = new SP();
			privilage.put("USER_CODE", userCode);
			privilage.put("MSG_TYPE", KSPConstants.KIYMET_TANIMLAMA);
			privilage.put("MSG_PURPOSE", SecuritiesConstants.PURPOSE_DELETE_EMTIA);
			privilage.put("MBR_ID", senderMember);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			Emtia emt = SecuritiesUtil.getDefinedEmtia("", objid);
			if (null == emt)
				throw new KSPException(ErrorConstants.TM043_errorCode, "İlgili Emtia kodu tanımlı değildir.");
			else {
				if (null != SecuritiesUtil.getDefinedEmtiaEntry(objid, "", ""))
					throw new KSPException(ErrorConstants.TM042_errorCode, "İlgili Emtia kodunun Giriş durumunda kaydı bulunmaktadır. ");
				
				if (SecuritiesUtil.hasRedemptionEmtiaVarant(objid))
					throw new KSPException(ErrorConstants.TM045_errorCode, "");

				EmtiaEntry entry = new EmtiaEntry();
				entry.setEmtiaCode(emtiaCode);
				entry.setEmtiaDesc(emtiaDesc);
				entry.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				entry.setOpStat(SecuritiesConstants.STAT_SILME_GIRIS);
				entry.setEmtia(emt);
				session.save(entry);
				session.flush();

				SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
}