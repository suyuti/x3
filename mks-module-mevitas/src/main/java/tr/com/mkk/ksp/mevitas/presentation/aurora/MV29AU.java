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
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReportFile;

public class MV29AU extends AuroraScreenUI {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MV29AU_GET_UNSOLICITED_REPORT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MV29AU_GET_UNSOLICITED_REPORT_LIST)
 public static CSBag getUnsolicitedReportList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sql = "";
			sql += "select mur from MevitasUnsolicitedReport mur " +
					"where mur.opStat = :opStat ";
			Query<MevitasUnsolicitedReport> query = session.createQuery(sql);
			query.setParameter("opStat", MevitasConstants.STATUS_GIRIS);

			List<MevitasUnsolicitedReport> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MevitasUnsolicitedReport mur = list.get(i);
				outBag.put("LIST", i, "OBJID", mur.getObjid());
				outBag.put("LIST", i, "RAPOR_KODU", mur.getReportId());
				outBag.put("LIST", i, "RAPOR_ADI", mur.getReportTitle());

				String mbrIdOid = null;
				SP mbrIdOidSP = MevitasUtil.call_ACCOUNT_GET_MEMBER("", mur.getMbrIdOid());
				if (mbrIdOidSP.existsKey("MBR_OID"))
					mbrIdOid = mbrIdOidSP.getAsString("MBR_ID");
				outBag.put("LIST", i, "UYE_KODU", mbrIdOid);

				SP user = MevitasUtil.getDefinedUserByUserOid(mur.getEntUsercodeOid());
				outBag.put("LIST", i, "KULLANICI_KODU", user.getAsString("USERCODE"));
				outBag.put("LIST", i, "USER_INFO", user.getAsString("FIRST_NAME") + " " + user.getAsString("LAST_NAME"));
				outBag.put("LIST", i, "DIZIN", mur.getFolder().getFolderName());
				outBag.put("LIST", i, "FOLDER_OBJ", mur.getFolder().getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MV29AU_GET_UNSOLICITED_REPORT_FILE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MV29AU_GET_UNSOLICITED_REPORT_FILE_LIST)
 public static CSBag getUnsolicitedReportFileList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String objid = inBag.get("OBJID").toString();
			session = HibernateUtil.getSession();
			String sql = "";
			sql += "select file from MevitasUnsolicitedReportFile file " +
					"where file.unsolicitedReport.objid = :mur ";
			Query<MevitasUnsolicitedReportFile> query = session.createQuery(sql);
			query.setParameter("mur", objid);

			List<MevitasUnsolicitedReportFile> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MevitasUnsolicitedReportFile file = list.get(i);
				outBag.put("ONAY_LIST", i, "DOSYA_NO", file.getFileId());
				outBag.put("ONAY_LIST", i, "DOSYA_ADI", file.getFileName());
				outBag.put("ONAY_LIST", i, "FILE_LOCATION", file.getFileLocation());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV29AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			String purpose = "";
			if (inBag.get("PURPOSE").toString().equals("APPROVE"))
				purpose = MevitasConstants.MV29_ONAY_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("CANCEL"))
				purpose = MevitasConstants.MV29_IPTAL_PURPOSE;

			SP message = createMessage(inBag, KSPConstants.MEVITAS, purpose);

			SP temp = new SP();
			temp.putAll(message);
			if (inBag.get("OBJID").toString().equals("")) {
				ExceptionHandler.throwCSException("Yapmak istediğiniz işlem için  bir kayıt seçilmelidir.");
			}

			if (inBag.get("PURPOSE").toString().equals("APPROVE")) {
				temp.setServiceName(MksServiceEnum.SERVICE_MEVITAS_UNSOLICITED_REPORT_APPLICATION_APPROVE);
				if (inBag.getSize("ONAY_LIST") == 0) {
					ExceptionHandler.throwCSException("Onay işlemi için Onaylanacak Dosyalar listesinde en az bir kayıt olmalıdır.");
				}
			}
			else if (inBag.get("PURPOSE").toString().equals("CANCEL"))
				temp.setServiceName(MksServiceEnum.SERVICE_MEVITAS_UNSOLICITED_REPORT_APPLICATION_CANCEL);

			temp.put("USER_OID", inBag.get("USER_OID").toString());
			temp.put("OBJID", inBag.get("OBJID").toString());

			for (int k = 0; k < inBag.getSize("ONAY_LIST"); k++) {
				temp.put("ONAY_LIST", k, "DOSYA_NO", inBag.get("ONAY_LIST", k, "DOSYA_NO").toString());
				temp.put("ONAY_LIST", k, "DOSYA_ADI", inBag.get("ONAY_LIST", k, "DOSYA_ADI").toString());
			}

			for (int m = 0; m < inBag.getSize("RED_LIST"); m++) {
				temp.put("RED_LIST", m, "DSY_NO", inBag.get("RED_LIST", m, 0).toString());
				temp.put("RED_LIST", m, "DSY_ADI", inBag.get("RED_LIST", m, 1).toString());
			}

			ServiceExecuter.execute(temp);

			createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}