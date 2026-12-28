package tr.com.mkk.ksp.generalassembly;

import java.util.Date;
import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.generalassembly.internal.GKConstants;
import tr.com.mkk.ksp.generalassembly.orm.GkControlInfo;

@Component(name = MksComponent.GeneralAssembly)
public class GK24 {

	// GK_CONTROL_INFO_CREATE_GK24
	@MksService(serviceName = MksServiceEnum.GK_CONTROL_INFO_CREATE_GK24)
	public SP controlInfoCreate_GK24(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		String uyeKodu = inSP.existsKey("UYE_KODU") ? inSP.getAsString("UYE_KODU") : "";
		String gkDate = inSP.existsKey("GK_DATE") ? inSP.getAsString("GK_DATE") : "";
		String sender = inSP.existsKey("SENDER") ? inSP.getAsString("SENDER") : "";

		try {
			session = HibernateUtil.getSession();
			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti silme yetkisi olmalıdır.");
			}

			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			temp.put("USER_CODE", sender);
			temp = ServiceExecuter.execute(temp);
			if (temp.existsKey("MBR_OID")) {
				if (!temp.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI))
					throw new KSPException(ErrorConstants.YT008_errorCode, "Mesajı gönderen kullanıcı MKK kullanıcısı  olmalıdır.");
			}
			String mbrIdOid = "";
			temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			temp.put("MEMBER_ID", uyeKodu);
			temp = ServiceExecuter.execute(temp);
			if (temp.existsKey("MBR_OID")) {
				mbrIdOid = temp.getAsString("MBR_OID");
				if (!temp.getAsString("MBR_CLASS_CODE").equals(KSPConstants.IHRACCI))
					throw new KSPException(ErrorConstants.YT017_errorCode, "Mesaja konu olan Üye türü ihraççı olmalıdır.");
			}
			else
				throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { uyeKodu });

			Query q = session
					.createQuery("select mice.objid from MbrIssueClass mice where mice.hisseSenedi = :hisseSenedi and mice.member.mbrId =:mbrId ");
			q.setParameter("hisseSenedi", KSPConstants.EVET);
			q.setParameter("mbrId", uyeKodu);
			Iterator iter = q.iterate();
			if (!iter.hasNext())
				throw new KSPException(ErrorConstants.GK041_errorCode, "GK041 işlem yapılacak üyenin ihraç türü hisse senedi olmalıdır");

			Date gk_date = MKKDateTimeUtil.parseMKKDateFormattedString(gkDate);
			if (!gk_date.after(new MKKDateTime().getDateTime()))
				throw new KSPException(ErrorConstants.T105_errorCode, "Gk Tarihi güncel tarihten büyük olmalıdır");

			Query<?> query = session.createQuery("select gci from GkControlInfo gci " +
					"where gci.mbrIdOid = :mbrIdOid " +
					"and gci.gkDate = to_date(:gkDate, 'YYYYMMDD')" +
					"and gci.opStat in ('ON','GR') ");
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("gkDate", gkDate);
			it = query.iterate();
			if (it.hasNext())
				throw new KSPException(ErrorConstants.GK016_errorCode,
						"Genel Kurul Kontrol tablosunda ilgili (üye +tarih) için giriş veya onay durumunda kayıt olmamalıdır.");
			else {
				GkControlInfo gci = new GkControlInfo();
				gci.setMbrIdOid(mbrIdOid);
				gci.setGkDate(MKKDateTimeUtil.parseMKKDateFormattedString(gkDate));

				gci.setOpStat(GKConstants.GK_OP_STAT_GR);
				gci.setMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				gci.setAppCanMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				session.save(gci);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	// GK_CONTROL_INFO_APPROVE_GK22
	@MksService(serviceName = MksServiceEnum.GK_CONTROL_INFO_APPROVE_GK24)
	public SP controlInfoApprove_GK24(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;

		String objid = inSP.existsKey("OBJID") ? inSP.getAsString("OBJID") : "";
		String sender = inSP.existsKey("SENDER") ? inSP.getAsString("SENDER") : "";
		try {
			session = HibernateUtil.getSession();
			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti silme yetkisi olmalıdır.");
			}

			GkControlInfo gci = null;
			Query<?> query = session.createQuery("select gci from GkControlInfo gci " +
					"where gci.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.GK029_errorCode, "İlgili kontrol kaydı tanımlı olmalıdır.");
			else {
				gci = (GkControlInfo) it.next();
				if (!gci.getOpStat().equals(GKConstants.GK_OP_STAT_GR))
					throw new KSPException(ErrorConstants.GK017_errorCode, "Genel Kurul Kontrol tablosundaki kaydın durumu Giriş olmalıdır.");

				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				temp.put("USER_CODE", sender);
				temp = ServiceExecuter.execute(temp);
				if (temp.existsKey("MBR_OID")) {
					if (!temp.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI))
						throw new KSPException(ErrorConstants.YT008_errorCode, "Mesajı gönderen kullanıcı MKK kullanıcısı  olmalıdır.");
				}

				if (!gci.getGkDate().after(new MKKDateTime().getDateTime()))
					throw new KSPException(ErrorConstants.T105_errorCode, "Gk Tarihi güncel tarihten büyük olmalıdır");

				gci.setOpStat(GKConstants.GK_OP_STAT_ON);
				gci.setAppCanMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				session.update(gci);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	// GK_CONTROL_INFO_CANCEL_GK22
	@MksService(serviceName = MksServiceEnum.GK_CONTROL_INFO_CANCEL_GK24)
	public SP controlInfoCancel_GK24(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;

		String objid = inSP.existsKey("OBJID") ? inSP.getAsString("OBJID") : "";
		try {
			session = HibernateUtil.getSession();
			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti silme yetkisi olmalıdır.");
			}

			GkControlInfo gci = null;
			Query<?> query = session.createQuery("select gci from GkControlInfo gci " +
					"where gci.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.GK029_errorCode, "İlgili kontrol kaydı tanımlı olmalıdır.");
			else {
				gci = (GkControlInfo) it.next();
				if (!gci.getOpStat().equals(GKConstants.GK_OP_STAT_GR) && !gci.getOpStat().equals(GKConstants.GK_OP_STAT_ON))
					throw new KSPException(ErrorConstants.GK018_errorCode,
							"Genel Kurul Kontrol tablosundaki kaydın durumu Giriş veya Onay olmalıdır.");

				gci.setOpStat(GKConstants.GK_OP_STAT_IP);
				gci.setAppCanMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				session.update(gci);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}
}