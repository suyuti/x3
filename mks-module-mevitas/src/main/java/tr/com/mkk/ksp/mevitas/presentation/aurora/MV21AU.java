package tr.com.mkk.ksp.mevitas.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.FolderUserAuthEntry;

public class MV21AU extends AuroraScreenUI {

	// MKK_MEVITAS_MV21_GET_FUA_APPROVE_CANCEL_LIST
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV21_GET_FUA_APPROVE_CANCEL_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV21_GET_FUA_APPROVE_CANCEL_LIST)
 public static CSBag getFolderUserAuthList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String mbrId = inBag.get("UYE_KODU").toString();

		try {
			session = HibernateUtil.getSession();
			String sql = "";
			sql += "select fua from FolderUserAuthEntry fua " +
					"where fua.opStat = :opStat ";

			if (!mbrId.equals(""))
				sql += "and fua.mbrIdOid = :mbrIdOid ";

			Query<FolderUserAuthEntry> query = session.createQuery(sql);

			query.setParameter("opStat", inBag.get("GR_IP").toString());
			if (!mbrId.equals(""))
				query.setParameter("mbrIdOid", MevitasUtil.call_ACCOUNT_GET_MEMBER(mbrId, "").getAsString("MBR_OID"));

			List<FolderUserAuthEntry> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				FolderUserAuthEntry fua = list.get(i);
				outBag.put("FUA_LIST", i, "OID", fua.getObjid());

				String mbrIdOid = null;
				SP mbrIdOidSP = MevitasUtil.call_ACCOUNT_GET_MEMBER("", fua.getMbrIdOid());
				if (mbrIdOidSP.existsKey("MBR_OID"))
					mbrIdOid = mbrIdOidSP.getAsString("MBR_ID");
				outBag.put("FUA_LIST", i, "UYE_KODU", mbrIdOid);

				SP user = MevitasUtil.getDefinedUserByUserOid(fua.getUserIdOid());
				outBag.put("FUA_LIST", i, "USER_CODE", user.getAsString("USERCODE"));
				outBag.put("FUA_LIST", i, "USER_INFO", user.getAsString("FIRST_NAME") + " " + user.getAsString("LAST_NAME"));
				outBag.put("FUA_LIST", i, "DIZIN", fua.getMemberFolder().getFolderName());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MEVITAS_MV21_FOLDER_USER_AUTH_APPROVE_CANCEL
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV21_FOLDER_USER_AUTH_APPROVE_CANCEL)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			String purpose = "";
			if (inBag.get("PURPOSE").toString().equals("APPROVE"))
				purpose = MevitasConstants.MV21_ONAY_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("CANCEL"))
				purpose = MevitasConstants.MV21_IPTAL_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("DELETE_APPROVE"))
				purpose = MevitasConstants.MV21_SILME_ONAY_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("DELETE_CANCEL"))
				purpose = MevitasConstants.MV21_SILME_IPTAL_PURPOSE;

			SP message = createMessage(inBag, KSPConstants.MEVITAS, purpose);

			boolean isSelected = false;
			SP temp = new SP();
			temp.putAll(message);

			if (inBag.get("PURPOSE").toString().equals("APPROVE"))
				temp.setServiceName(MksServiceEnum.SERVICE_USER_FOLDER_AUTH_APPROVE);
			else if (inBag.get("PURPOSE").toString().equals("CANCEL"))
				temp.setServiceName(MksServiceEnum.SERVICE_USER_FOLDER_AUTH_CANCEL);
			else if (inBag.get("PURPOSE").toString().equals("DELETE_APPROVE"))
				temp.setServiceName(MksServiceEnum.SERVICE_USER_FOLDER_AUTH_DELETE_APPROVE);
			else if (inBag.get("PURPOSE").toString().equals("DELETE_CANCEL"))
				temp.setServiceName(MksServiceEnum.SERVICE_USER_FOLDER_AUTH_DELETE_CANCEL);
			for (int k = 0; k < inBag.getSize("FUA_LIST"); k++) {
				if (inBag.get("FUA_LIST", k, "SELECTION").toString().equals("1")) {
					isSelected = true;
					temp.put("FUA_OID", inBag.get("FUA_LIST", k, "OID").toString());
					temp.put("DIZIN", inBag.get("FUA_LIST", k, "DIZIN").toString());
					temp.put("USER", inBag.get("FUA_LIST", k, "USER_CODE").toString());
					temp.put("GERCEK_UYE_KODU", inBag.get("FUA_LIST", k, "UYE_KODU").toString());
					ServiceExecuter.execute(temp);
				}
			}

			if (!isSelected)
				ExceptionHandler.throwCSException(ErrorConstants.MV01_errorCode + ": " + "En az bir adet kayıt seçilmelidir.");

			createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}