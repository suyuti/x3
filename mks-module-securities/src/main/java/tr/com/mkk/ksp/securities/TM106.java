package tr.com.mkk.ksp.securities;

import org.apache.commons.lang3.StringUtils;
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
public class TM106 {

	@MksService(serviceName = MksServiceEnum.SECURITIES_APPROVE_EMTIA_ENTRY)
	public SP approveEmtia(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String objid = spIn.getAsString("OBJID");
			String userCode = spIn.getAsString("SENDER");
			String senderMember = spIn.getAsString("SENDER_MEMBER");
			String selection = spIn.getAsString("SELECTION");
			String msgOid = spIn.getAsString("MESSAGE_OID");

			SP privilage = new SP();
			privilage.put("USER_CODE", userCode);
			privilage.put("MSG_TYPE", KSPConstants.KIYMET_TANIMLAMA);
			privilage.put("MSG_PURPOSE", SecuritiesConstants.PURPOSE_APPROVE_EMTIA);
			privilage.put("MBR_ID", senderMember);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			EmtiaEntry entry = SecuritiesUtil.getDefinedEmtiaEntry("", objid, "");
			if (null == entry)
				throw new KSPException(ErrorConstants.TM044_errorCode,
				        "İlgili Emtia Kodunun EMTIA_ENTRY listesinde OP_STAT:GR / GN / SG durumunda bekleyen RECORD_STATUS='A' durumunda kayıt yoktur. ");

			if (StringUtils.equals(SecuritiesConstants.STAT_GIRIS, selection)) {
				if (null != SecuritiesUtil.getDefinedEmtia(entry.getEmtiaCode(), ""))
					throw new KSPException(ErrorConstants.TM041_errorCode, "İlgili Emtia kodu önceden tanımlanmıştır.");

				Emtia emt = new Emtia();
				emt.setEmtiaCode(entry.getEmtiaCode());
				emt.setEmtiaDesc(entry.getEmtiaDesc());
				emt.setMsgIdOid(msgOid);
				session.save(emt);
				session.flush();
				entry.setEmtia(emt);
				
				spIn.put("OP_STAT", SecuritiesConstants.PROCESS_TYPE_INSERT);
			}
			else if (StringUtils.equals(SecuritiesConstants.STAT_GUNCELLEME, selection)) {
				if (null == SecuritiesUtil.getDefinedEmtia("", entry.getEmtia().getObjid()))
					throw new KSPException(ErrorConstants.TM043_errorCode, "İlgili Emtia kodu tanımlı değildir.");

				entry.getEmtia().setEmtiaCode(entry.getEmtiaCode());
				entry.getEmtia().setEmtiaDesc(entry.getEmtiaDesc());
				spIn.put("OP_STAT", SecuritiesConstants.PROCESS_TYPE_UPDATE);
			}
			else {
				if (null == SecuritiesUtil.getDefinedEmtia(entry.getEmtiaCode(), ""))
					throw new KSPException(ErrorConstants.TM043_errorCode, "İlgili Emtia kodu tanımlı değildir.");

				if (SecuritiesUtil.hasRedemptionEmtiaVarant(objid))
					throw new KSPException(ErrorConstants.TM045_errorCode, "");

				entry.setOpStat(SecuritiesConstants.STAT_SILME_IPTAL);
				entry.getEmtia().setRecordStatus(KSPConstants.STATUS_DELETED);
				spIn.put("OP_STAT", SecuritiesConstants.PROCESS_TYPE_DELETE);
			}

			entry.setAppMsgIdOid(msgOid);
			entry.setOpStat(SecuritiesConstants.STAT_ONAY);
			session.save(entry);
			session.flush();

			spIn.put("EMTIA", entry.getEmtiaCode());
			spIn.put("EMTIA_DESC", entry.getEmtiaDesc());
			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_CANCEL_EMTIA_ENTRY)
	public SP cancelEmtia(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String objid = spIn.getAsString("OBJID");
			String userCode = spIn.getAsString("SENDER");
			String senderMember = spIn.getAsString("SENDER_MEMBER");
			String selection = spIn.getAsString("SELECTION");

			SP privilage = new SP();
			privilage.put("USER_CODE", userCode);
			privilage.put("MSG_TYPE", KSPConstants.KIYMET_TANIMLAMA);
			privilage.put("MSG_PURPOSE", SecuritiesConstants.PURPOSE_CANCEL_EMTIA);
			privilage.put("MBR_ID", senderMember);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			EmtiaEntry entry = SecuritiesUtil.getDefinedEmtiaEntry("", objid, "");
			if (null == entry)
				throw new KSPException(ErrorConstants.TM044_errorCode,
				        "İlgili Emtia Kodunun EMTIA_ENTRY listesinde OP_STAT:GR / GN / SG durumunda bekleyen RECORD_STATUS='A' durumunda kayıt yoktur. ");

			if (StringUtils.equals(SecuritiesConstants.STAT_GIRIS, selection))
				entry.setOpStat(SecuritiesConstants.STAT_GIRIS_IPTAL);
			else if (StringUtils.equals(SecuritiesConstants.STAT_GUNCELLEME, selection))
				entry.setOpStat(SecuritiesConstants.STAT_GUNCELLEME_IPTAL);
			else
				entry.setOpStat(SecuritiesConstants.STAT_SILME_IPTAL);

			entry.setAppMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			session.save(entry);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}