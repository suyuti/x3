package tr.com.mkk.ksp.mevitas;

import java.util.Iterator;
import java.util.List;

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
import tr.com.mkk.ksp.mevitas.orm.MemberFolder;

@Component(name = MksComponent.Mevitas)
public class MV20 {

	// SERVICE_USER_FOLDER_AUTH_ENTRY
	@MksService(serviceName = MksServiceEnum.SERVICE_USER_FOLDER_AUTH_ENTRY)
	public SP userFolderAuthEntry(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String mbrId = spin.getAsString("UYE_KODU");
		String userId = spin.getAsString("KULLANICI_KODU");
		String dizin = spin.getAsString("DIZIN");

		try {
			session = HibernateUtil.getSession();
			SP mbr = MevitasUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
			SP user = MevitasUtil.getDefinedUserByUserCode(userId);
			if (user == null)
				throw new KSPException(ErrorConstants.MV12_errorCode, "");

			Query quer = session.createQuery("select mf from MemberFolder mf " +
					"where (mf.mbrIdOid is not null and mf.mbrIdOid = :mbrIdOid and mf.folderName=:dizin ) " +
					"or (mf.mbrIdOid is null and mf.mbrTypeOid = (select mt.objid from MemberType mt " +
					"where mt.mbrTypeCode = :mbrTypeCode)and mf.folderName=:dizin ) ");

			quer.setParameter("mbrIdOid", mbr.getAsString("MBR_OID").toString());
			quer.setParameter("mbrTypeCode", mbr.getAsString("MBR_TYPE_CODE"));
			quer.setParameter("dizin", dizin);

			List list = quer.list();
			if (list.size() == 0)
				throw new KSPException(ErrorConstants.MV20_errorCode, "");
			if (list.size() > 0) {
				MemberFolder mf = (MemberFolder) list.get(0);

				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV20_EKLE_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", mbrId);
				SP mbrSp = MevitasUtil.validateMember(tmpMbr);
				Query q = session.createQuery("select fua from FolderUserAuthority fua " +
						"where fua.mbrIdOid=:mbrIdOid " +
						"and fua.userIdOid=:userIdOid " +
						"and fua.memberFolder.folderName=:dizin ");

				q.setParameter("mbrIdOid", mbrSp.getAsString("MBR_OID"));
				q.setParameter("userIdOid", user.getAsString("USER_OID"));
				q.setParameter("dizin", dizin);
				it = q.iterate();
				if (it.hasNext()) {
					throw new KSPException(ErrorConstants.MV31_errorCode, "");
				}
				Query<?> query = session.createQuery("select fua from FolderUserAuthEntry fua " +
						"where fua.mbrIdOid=:mbrIdOid " +
						"and fua.userIdOid=:userIdOid " +
						"and fua.memberFolder.folderName=:dizin " +
						"and fua.opStat=:enter ");

				query.setParameter("enter", MevitasConstants.STATUS_GIRIS);
				query.setParameter("mbrIdOid", mbrSp.getAsString("MBR_OID"));
				query.setParameter("userIdOid", user.getAsString("USER_OID"));
				query.setParameter("dizin", dizin);
				it = query.iterate();
				if (it.hasNext()) {
					throw new KSPException(ErrorConstants.MV19_errorCode, "");
				}
				else {
					FolderUserAuthEntry fua = new FolderUserAuthEntry();
					fua.setMemberFolder(mf);
					fua.setMbrIdOid(mbrSp.getAsString("MBR_OID"));
					fua.setUserIdOid(user.getAsString("USER_OID"));
					fua.setOpStat(MevitasConstants.STATUS_GIRIS);
					fua.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));

					session.save(fua);
					session.flush();

					// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
					// parametreler bildirim sistemine iletilir.
					MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
							KSPConstants.NOTIFY_SUCCESS_MESSAGE, null, null, null, null, null);
				}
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

	@MksService(serviceName = MksServiceEnum.SERVICE_USER_FOLDER_AUTH_DELETE)
	public SP userFolderAuthDelete(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String mbrId = spin.getAsString("UYE_KODU");
		String userId = spin.getAsString("KULLANICI_KODU");
		String dizin = spin.getAsString("DIZIN");

		try {
			session = HibernateUtil.getSession();
			SP mbr = MevitasUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
			SP user = MevitasUtil.getDefinedUserByUserCode(userId);

			Query quer = session.createQuery("select mf from MemberFolder mf " +
					"where (mf.mbrIdOid is not null and mf.mbrIdOid = :mbrIdOid and mf.folderName=:dizin ) " +
					"or (mf.mbrIdOid is null and mf.mbrTypeOid = (select mt.objid from MemberType mt " +
					"where mt.mbrTypeCode = :mbrTypeCode)and mf.folderName=:dizin ) ");
			quer.setParameter("mbrIdOid", mbr.getAsString("MBR_OID").toString());
			quer.setParameter("mbrTypeCode", mbr.getAsString("MBR_TYPE_CODE"));
			quer.setParameter("dizin", dizin);

			List list = quer.list();

			if (list.size() > 0) {
				MemberFolder mf = (MemberFolder) list.get(0);

				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV20_DELETE_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", mbrId);
				SP mbrSp = MevitasUtil.validateMember(tmpMbr);

				Query<?> query = session.createQuery("select fua from FolderUserAuthEntry fua " +
						"where fua.mbrIdOid =:mbrIdOid " +
						"and fua.userIdOid =:userIdOid " +
						"and fua.memberFolder.folderName =:dizin " +
						"and fua.opStat =:enter ");

				query.setParameter("enter", MevitasConstants.IPTAL_GIRIS);
				query.setParameter("mbrIdOid", mbrSp.getAsString("MBR_OID"));
				query.setParameter("userIdOid", user.getAsString("USER_OID"));
				query.setParameter("dizin", dizin);
				it = query.iterate();
				if (it.hasNext()) {
					throw new KSPException(ErrorConstants.MV35_errorCode, "");
				}
				else {

					// FolderUserAuthority tablosuna opType alanı "C" olan yeni
					// bir kayıt atılır.
					FolderUserAuthEntry fua = new FolderUserAuthEntry();
					fua.setMemberFolder(mf);
					fua.setMbrIdOid(mbrSp.getAsString("MBR_OID"));
					fua.setUserIdOid(user.getAsString("USER_OID"));
					fua.setOpStat(MevitasConstants.IPTAL_GIRIS);
					fua.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
					session.save(fua);
					session.flush();

					// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
					// parametreler bildirim sistemine iletilir.
					MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
							KSPConstants.NOTIFY_SUCCESS_MESSAGE, null, null, null, null, null);
				}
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