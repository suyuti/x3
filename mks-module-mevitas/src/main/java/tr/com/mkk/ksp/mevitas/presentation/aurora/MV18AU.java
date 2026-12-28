package tr.com.mkk.ksp.mevitas.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
import tr.com.mkk.ksp.mevitas.orm.MevitasReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReportFile;

public class MV18AU extends AuroraScreenUI {

	// MKK_MEVITAS_MV18_GET_DOSYA_INDIRME_LIST
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV18_GET_DOSYA_INDIRME_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV18_GET_DOSYA_INDIRME_LIST)
 public static CSBag getUploadFilesList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		String talepId = inBag.get("TALEP_ID").toString();
		String mbrId = inBag.get("UYE_KODU").toString();
		String dizin = inBag.get("DIZIN").toString();

		try {
			if (dizin.equals("")) {
				ExceptionHandler.throwCSException("Dizin alanı dolu olmalıdır.");
			}
			session = HibernateUtil.getSession();
			String sql = "";
			sql += "select mr from MevitasReport mr " +
					"where mr.reportRequest.requestStat in (:requestStat1, :requestStat2) " +
					"and mr.reportRequest.requestType in (:requestType1, :requestType2, :requestType3, :requestType4) " +
					"and mr.opStat = :opStat ";
			if (StringUtils.isNotBlank(talepId))
				sql += "and mr.reportRequest.requestId = :talepId ";

			if (!mbrId.equals(""))
				sql += "and mr.reportRequest.sdrMbrIdOid = :mbrIdOid ";

			if (!dizin.equals(""))
				sql += "and mr.reportRequest.memberFolder.folderName = :dizin ";

			sql += "order by  mr.uploadTime desc";

			Query<MevitasReport> query = session.createQuery(sql);
			query.setParameter("requestStat1", MevitasConstants.STATUS_KARSILANMIS);
			query.setParameter("requestStat2", MevitasConstants.STATUS_ONAY);
			query.setParameter("requestType1", MevitasConstants.TYPE_NORMAL);
			query.setParameter("requestType2", MevitasConstants.YSPA_REQUEST);
			query.setParameter("requestType3", MevitasConstants.TYPE_PERIYODIK);
			query.setParameter("requestType4", MevitasConstants.VERA_REQUEST);
			query.setParameter("opStat", MevitasConstants.STATUS_ONAY);
			if (StringUtils.isNotBlank(talepId))
				query.setParameter("talepId", new BigDecimal(talepId));

			if (!mbrId.equals(""))
				query.setParameter("mbrIdOid", MevitasUtil.call_ACCOUNT_GET_MEMBER(mbrId, "").getAsString("MBR_OID"));

			if (!dizin.equals(""))
				query.setParameter("dizin", dizin);

			List<MevitasReport> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MevitasReport mr = list.get(i);
				outBag.put("DSY_LIST", i, "OID", mr.getObjid());
				outBag.put("DSY_LIST", i, "TALEP_NO", mr.getReportRequest().getRequestId().toString());
				outBag.put("DSY_LIST", i,"UYE_KODU", mbrId);
				if (mr.getReportRequest().getPeriodicReport() != null)
					outBag.put("DSY_LIST", i, "RAPOR_ADI", mr.getReportRequest().getPeriodicReport().getReportName());
				else
					outBag.put("DSY_LIST", i, "RAPOR_ADI", "");
				outBag.put("DSY_LIST", i, "TALEP_ICERIK", mr.getReportRequest().getRequestContent());
				outBag.put("DSY_LIST", i, "DIZIN", mr.getReportRequest().getMemberFolder().getFolderName());
				outBag.put("DSY_LIST", i, "DOSYA_ADI", mr.getFileName());
				outBag.put("DSY_LIST", i, "YUKLENME_TARIHI", MKKDateTimeUtil.formatAsDateTimeSlash(mr.getUploadTime()));
				outBag.put("DSY_LIST", i, "DOSYA_PATH", mr.getFileLocation());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MV18_GET_UNSOLICITED_FILE_LIST
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MV18_GET_UNSOLICITED_FILE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MV18_GET_UNSOLICITED_FILE_LIST)
 public static CSBag getUnsolicitedFileList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		String talepId = inBag.get("RAPOR_ID").toString();
		String mbrId = inBag.get("UYE_KODU").toString();
		String dizin = inBag.get("DIZIN").toString();

		try {
			if (dizin.equals("")) {
				ExceptionHandler.throwCSException("Dizin alanı dolu olmalıdır.");
			}
			session = HibernateUtil.getSession();
			String sql = "";
			sql += "select f from MevitasUnsolicitedReportFile f where " +
					"f.opStat = :opStat ";
			if (!talepId.equals(""))
				sql += "and f.unsolicitedReport.reportId = :talepId ";
			if (!mbrId.equals(""))
				sql += "and f.unsolicitedReport.mbrIdOid = :mbrIdOid ";
			if (!dizin.equals(""))
				sql += "and f.unsolicitedReport.folder.folderName = :dizin ";
			sql += "order by f.unsolicitedReport.approvalDate desc";

			Query<MevitasUnsolicitedReportFile> query = session.createQuery(sql);
			query.setParameter("opStat", MevitasConstants.STATUS_ONAY);
			if (!talepId.equals(""))
				query.setParameter("talepId", talepId);
			if (!mbrId.equals(""))
				query.setParameter("mbrIdOid", MevitasUtil.call_ACCOUNT_GET_MEMBER(mbrId, "").getAsString("MBR_OID"));
			if (!dizin.equals(""))
				query.setParameter("dizin", dizin);

			List<MevitasUnsolicitedReportFile> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MevitasUnsolicitedReportFile mr = list.get(i);
				outBag.put("LIST", i, "OBJID", mr.getObjid());
				outBag.put("LIST", i, "UYE_KODU", mbrId);
				outBag.put("LIST", i, "RAPOR_NO", mr.getUnsolicitedReport().getReportId());
				outBag.put("LIST", i, "RAPOR_KONUSU", mr.getUnsolicitedReport().getReportTitle());
				outBag.put("LIST", i, "DIZIN", mr.getUnsolicitedReport().getFolder().getFolderName());
				outBag.put("LIST", i, "DOSYA_ADI", mr.getFileName());
				outBag.put("LIST", i, "LOCATION", mr.getFileLocation());
				outBag.put("LIST", i, "YUKLENME_TARIHI", mr.getUnsolicitedReport().getApprovalDate().toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MEVITAS_MV18_DOSYA_INDIRME_SILME
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_DOWNLOAD_OR_DELETE)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			String purpose = "";
			if (inBag.get("PURPOSE").toString().equals("DOWNLOAD"))
				purpose = MevitasConstants.MV18_DWL_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("ERASE"))
				purpose = MevitasConstants.MV18_SIL_PURPOSE;

			SP message = createMessage(inBag, KSPConstants.MEVITAS, purpose);

			SP temp = new SP();
			temp.putAll(message);

			if (inBag.get("MR_OID").toString().equals(""))
				ExceptionHandler.throwCSException(ErrorConstants.MV01_errorCode + ": " + "En az bir adet kayıt seçilmelidir.");

			temp.put("MR_OID", inBag.get("MR_OID").toString());
			if (inBag.get("PURPOSE").toString().equals("DOWNLOAD")) {
				temp.setServiceName(MksServiceEnum.SERVICE_DOWNLOAD_FILE);
				temp.put("FILE_NAME", inBag.get("FILE_NAME").toString());
				temp.put("FILE_PATH", inBag.get("FILE_PATH").toString());
				temp.put("DWL_IP", inBag.get("DWL_IP").toString());
				temp.put("TIP", inBag.get("TALEP_TIPI").toString());
			}
			else if (inBag.get("PURPOSE").toString().equals("ERASE"))
				temp.setServiceName(MksServiceEnum.SERVICE_ERASE_FILE);

			temp.put("TIP", inBag.get("TALEP_TIPI").toString());
			temp = ServiceExecuter.execute(temp);
			if (temp.existsKey("FILE_CONTENT"))
				outBag.put("FILE_CONTENT", temp.getAsString("FILE_CONTENT"));
			else {
				createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}