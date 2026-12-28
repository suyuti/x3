package tr.com.mkk.ksp.mevitas.presentation.aurora;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.FolderUserAuthority;
import tr.com.mkk.ksp.mevitas.orm.MemberFolder;

public class MV20AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV20_GET_USER_MEMBER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV20_GET_USER_MEMBER)
 public static CSBag getUserMember(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator<?> it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select m from Member m ,MbrUser mu " +
					"where m.objid =  mu.mbrIdOid " +
					"and  mu.objid = :userObjid ");
			query.setParameter("userObjid", inBag.get("USER_OBJID").toString());

			it = query.iterate();
			if (it.hasNext()) {
				Member m = (Member) it.next();
				outBag.put("MBR_ID", m.getMbrId());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}

		return outBag;
	}

	// MKK_MEVITAS_MV20_GET_FOLDER_USER_AUTH_LIST
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV20_GET_FOLDER_USER_AUTH_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV20_GET_FOLDER_USER_AUTH_LIST)
 public static CSBag getFolderUserAuthList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		String mbrId = inBag.get("UYE_KODU").toString();
		String userId = inBag.get("KULLANICI_KODU").toString();
		try {
			session = HibernateUtil.getSession();
			String sql = "";
			sql += "select fua from FolderUserAuthority fua where fua.recordStatus = 'A' ";

			if (!mbrId.equals(""))
				sql += "and fua.mbrIdOid = :mbrIdOid ";

			if (!userId.equals(""))
				sql += "and fua.userIdOid = :userIdOid ";

			Query<FolderUserAuthority> query = session.createQuery(sql);

			if (!mbrId.equals(""))
				query.setParameter("mbrIdOid", MevitasUtil.call_ACCOUNT_GET_MEMBER(mbrId, "").getAsString("MBR_OID"));

			if (!userId.equals(""))
				query.setParameter("userIdOid", MevitasUtil.getDefinedUserByUserCode(userId).getAsString("USER_OID"));

			List<FolderUserAuthority> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				FolderUserAuthority fua = list.get(i);
				outBag.put("FUA_LIST", i, "OID", fua.getObjid());
				
				String memberByMbrOid = null;
				SP memberByMbrOidSP = MevitasUtil.call_ACCOUNT_GET_MEMBER("", fua.getMbrIdOid());
				if (memberByMbrOidSP.existsKey("MBR_OID"))
					memberByMbrOid = memberByMbrOidSP.getAsString("MBR_ID");
				outBag.put("FUA_LIST", i, "UYE_KODU", memberByMbrOid);

				SP user = MevitasUtil.getDefinedUserByUserOid(fua.getUserIdOid());
				outBag.put("FUA_LIST", i, "USER_CODE", user.getAsString("USERCODE"));
				outBag.put("FUA_LIST", i, "USER_INFO", user.getAsString("FIRST_NAME") + " " + user.getAsString("LAST_NAME"));
				outBag.put("FUA_LIST", i, "DIZIN", fua.getMemberFolder().getFolderName());
			}

			SP mbr = MevitasUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
			Query<MemberFolder> queryMemberFolder = session.createQuery("select mf from MemberFolder mf " +
					"where (mf.mbrIdOid is not null and mf.mbrIdOid = :mbrIdOid) " +
					"or (mf.mbrIdOid is null and mf.mbrTypeOid = (select mt.objid from MemberType mt " +
					"where mt.mbrTypeCode = :mbrTypeCode)) " +
					"order by mf.folderName ");

			queryMemberFolder.setParameter("mbrIdOid", mbr.getAsString("MBR_OID"));
			queryMemberFolder.setParameter("mbrTypeCode", mbr.getAsString("MBR_TYPE_CODE"));

			List<MemberFolder> memberFolderList = queryMemberFolder.list();
			for (int i = 0; i < memberFolderList.size(); i++) {
				MemberFolder mf = memberFolderList.get(i);
				outBag.put("MF_LIST", i, 0, mf.getFolderName());
				outBag.put("MF_LIST", i, 1, mf.getFolderName());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MEVITAS_MV20_FUA_PRIVILEGE_CONTROL
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV20_FUA_PRIVILEGE_CONTROL)
 public static CSBag privilegeControl(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			String memberID = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			SP approvePrivilageSP = askForPrivilage(inBag, KSPConstants.MEVITAS, MevitasConstants.MV21_ONAY_PURPOSE, memberID, userCode, false);
			if (!approvePrivilageSP.existsKey("AUTH_ID_OID"))
				outBag.put("ONAY_PRIVILEGE", "0");
			else
				outBag.put("ONAY_PRIVILEGE", "1");

			SP cancelPrivilageSP = askForPrivilage(inBag, KSPConstants.MEVITAS, MevitasConstants.MV21_IPTAL_PURPOSE, memberID, userCode, false);
			if (!cancelPrivilageSP.existsKey("AUTH_ID_OID"))
				outBag.put("IPTAL_PRIVILEGE", "0");
			else
				outBag.put("IPTAL_PRIVILEGE", "1");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MEVITAS_MV20_FOLDER_USER_AUTH_ENTRY
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV20_FOLDER_USER_AUTH_ENTRY)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			String purpose = "";
			if (MevitasConstants.PUPOSE_ENTER.equals(inBag.get("PURPOSE").toString()))
				purpose = MevitasConstants.MV20_EKLE_PURPOSE;
			else if (MevitasConstants.PURPOSE_DELETE.equals(inBag.get("PURPOSE").toString()))
				purpose = MevitasConstants.MV20_DELETE_PURPOSE;

			SP message = createMessage(inBag, KSPConstants.MEVITAS, purpose);

			SP temp = new SP();
			if (MevitasConstants.PUPOSE_ENTER.equals(inBag.get("PURPOSE").toString())) {
				temp.putAll(message);
				temp.setServiceName(MksServiceEnum.SERVICE_USER_FOLDER_AUTH_ENTRY);
				temp.put("UYE_KODU", inBag.get("UYE_KODU").toString());
				temp.put("KULLANICI_KODU", inBag.get("KULLANICI_KODU").toString());
				temp.put("DIZIN", inBag.get("DIZIN").toString());
				ServiceExecuter.execute(temp);
			}
			else {
				boolean isSelected = false;
				for (int i = 0; i < inBag.getSize("LIST"); i++) {

					if (inBag.get("LIST", i, "SELECTION").toString().equals("1")) {
						isSelected = true;
						temp.putAll(message);
						temp.put("UYE_KODU", inBag.get("LIST", i, "UYE_KODU").toString());
						temp.put("KULLANICI_KODU", inBag.get("LIST", i, "USER_CODE").toString());
						temp.put("DIZIN", inBag.get("LIST", i, "DIZIN").toString());
						temp.setServiceName(MksServiceEnum.SERVICE_USER_FOLDER_AUTH_DELETE);
						ServiceExecuter.execute(temp);
					}
				}
				if (!isSelected)
					ExceptionHandler.throwCSException("En az bir kayıt seçilmelidir.");
			}

			createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}