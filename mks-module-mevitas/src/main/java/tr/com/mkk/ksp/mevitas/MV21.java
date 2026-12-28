package tr.com.mkk.ksp.mevitas;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.FolderUserAuthEntry;
import tr.com.mkk.ksp.mevitas.orm.FolderUserAuthority;

@Component(name = MksComponent.Mevitas)
public class MV21 {

	// SERVICE_USER_FOLDER_AUTH_APPROVE
	@MksService(serviceName = MksServiceEnum.SERVICE_USER_FOLDER_AUTH_APPROVE)
	public SP userFolderAuthApprove(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("FUA_OID") ? spin.getAsString("FUA_OID") : "";
		String mbrId = spin.existsKey("SENDER_MEMBER") ? spin.getAsString("SENDER_MEMBER") : "";

		try {
			session = HibernateUtil.getSession();

			SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));

			Query<?> query = session.createQuery("select fua from FolderUserAuthEntry fua " +
					"where fua.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.MV44_errorCode, "Dosya Yetki kaydı, KULLANICI DİZİN YETKİLERİ listesinde tanımlı olmalıdır.");
			else {
				FolderUserAuthEntry fua = (FolderUserAuthEntry) it.next();

				if (!fua.getOpStat().equals(MevitasConstants.STATUS_GIRIS))
					throw new KSPException(ErrorConstants.MV21_errorCode, "");

				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV20_EKLE_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", mbrId);
				MevitasUtil.validateMember(tmpMbr);

				fua.setOpStat(MevitasConstants.STATUS_ONAY);
				fua.setAppMsgIdOid(spin.getAsString("MESSAGE_OID"));
				session.update(fua);

				FolderUserAuthority newFua = new FolderUserAuthority();
				newFua.setMemberFolder(fua.getMemberFolder());
				newFua.setMbrIdOid(fua.getMbrIdOid());
				newFua.setUserIdOid(fua.getUserIdOid());
				session.save(newFua);
				session.flush();

				MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
						KSPConstants.NOTIFY_SUCCESS_MESSAGE, null, null, null, null, null);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	// SERVICE_USER_FOLDER_AUTH_CANCEL
	@MksService(serviceName = MksServiceEnum.SERVICE_USER_FOLDER_AUTH_CANCEL)
	public SP userFolderAuthCancel(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("FUA_OID") ? spin.getAsString("FUA_OID") : "";
		String mbrId = spin.existsKey("SENDER_MEMBER") ? spin.getAsString("SENDER_MEMBER") : "";
		try {
			session = HibernateUtil.getSession();

			SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));

			Query<?> query = session.createQuery("select fua from FolderUserAuthEntry fua " +
					"where fua.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.MV44_errorCode, "Dosya Yetki kaydı, KULLANICI DİZİN YETKİLERİ listesinde tanımlı olmalıdır.");
			else {
				FolderUserAuthEntry fua = (FolderUserAuthEntry) it.next();

				if (!fua.getOpStat().equals(MevitasConstants.STATUS_GIRIS))
					throw new KSPException(ErrorConstants.MV21_errorCode, "");

				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV20_EKLE_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", mbrId);
				MevitasUtil.validateMember(tmpMbr);

				fua.setOpStat(MevitasConstants.STATUS_IPTAL);
				fua.setAppMsgIdOid(spin.getAsString("MESSAGE_OID"));
				session.update(fua);
				session.flush();

				// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
				// parametreler bildirim sistemine iletilir.
				MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
						KSPConstants.NOTIFY_SUCCESS_MESSAGE, null, null, null, null, null);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_USER_FOLDER_AUTH_DELETE_APPROVE)
	public SP userFolderAuthDeleteApprove(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		Iterator it2 = null;
		String objid = spin.existsKey("FUA_OID") ? spin.getAsString("FUA_OID") : "";
		String mbrId = spin.existsKey("SENDER_MEMBER") ? spin.getAsString("SENDER_MEMBER") : "";
		String gercekUye = spin.existsKey("GERCEK_UYE_KODU") ? spin.getAsString("GERCEK_UYE_KODU") : "";
		try {
			session = HibernateUtil.getSession();
			SP member = MevitasUtil.call_ACCOUNT_GET_MEMBER(gercekUye, "");
			SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));
			SP realuser = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("USER"));
			Query<?> query = session.createQuery("select fua from FolderUserAuthEntry fua " +
					"where fua.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (it.hasNext()) {
				FolderUserAuthEntry fua = (FolderUserAuthEntry) it.next();

				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV20_DELETE_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", mbrId);
				MevitasUtil.validateMember(tmpMbr);

				Query q = session.createQuery("select fua from FolderUserAuthority fua " +
						"where fua.mbrIdOid = :mbrIdOid " +
						"and fua.userIdOid = :userIdOid " +
						"and fua.memberFolder.folderName = :dizin ");

				q.setParameter("mbrIdOid", member.getAsString("MBR_OID"));
				q.setParameter("userIdOid", realuser.getAsString("USER_OID"));
				q.setParameter("dizin", spin.getAsString("DIZIN"));

				it2 = q.iterate();
				if (it2.hasNext()) {
					FolderUserAuthority mfolder = (FolderUserAuthority) it2.next();
					mfolder.setRecordStatus(MevitasConstants.STATUS_DELETE);
					fua.setOpStat(MevitasConstants.IPTAL_ONAY);
					fua.setAppMsgIdOid(spin.getAsString("MESSAGE_OID"));
					session.update(fua);
					session.save(mfolder);
				}

				session.flush();

				// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
				// parametreler bildirim sistemine iletilir.
				MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
						KSPConstants.NOTIFY_SUCCESS_MESSAGE, null, null, null, null, null);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(it2);

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_USER_FOLDER_AUTH_DELETE_CANCEL)
	public SP userFolderAuthDeleteCancel(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("FUA_OID") ? spin.getAsString("FUA_OID") : "";
		String mbrId = spin.existsKey("SENDER_MEMBER") ? spin.getAsString("SENDER_MEMBER") : "";
		try {
			session = HibernateUtil.getSession();
			SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));
			Query<?> query = session.createQuery("select fua from FolderUserAuthEntry fua " +
					"where fua.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (it.hasNext()) {
				FolderUserAuthEntry fua = (FolderUserAuthEntry) it.next();
				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV20_DELETE_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", mbrId);
				MevitasUtil.validateMember(tmpMbr);

				fua.setOpStat(MevitasConstants.IPTAL_IPTAL);
				fua.setAppMsgIdOid(spin.getAsString("MESSAGE_OID"));
				session.update(fua);
				session.flush();

				// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
				// parametreler bildirim sistemine iletilir.
				MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
						KSPConstants.NOTIFY_SUCCESS_MESSAGE, null, null, null, null, null);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}
}