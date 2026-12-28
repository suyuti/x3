package tr.com.mkk.ksp.mevitas.presentation.aurora;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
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
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MV11AU extends AuroraScreenUI {

	// MKK_MEVITAS_MV11_GET_REPORT_APPLICATION_LIST
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV11_GET_REPORT_APPLICATION_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV11_GET_REPORT_APPLICATION_LIST)
 public static CSBag getReportApplicationList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		String talep = inBag.get("TALEP_DURUMU").toString();
		String mbrId = inBag.get("UYE_KODU").toString();

		try {
			if ("".equals(mbrId))
				ExceptionHandler.throwCSException("Üye Kodu Giriniz");

			session = HibernateUtil.getSession();
			Query<MevitasReportRequest> query = session.createQuery("select mrr from MevitasReportRequest mrr " +
					"where mrr.requestStat = :requestStat " +
					"and mrr.sdrMbrIdOid = :mbrIdOid ");

			query.setParameter("requestStat", talep);
			query.setParameter("mbrIdOid", MevitasUtil.call_ACCOUNT_GET_MEMBER(mbrId, "").getAsString("MBR_OID"));
			List<MevitasReportRequest> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MevitasReportRequest mrr = list.get(i);
				outBag.put("MBR_LIST", i, "OID", mrr.getObjid());
				outBag.put("MBR_LIST", i, "REQUEST_ID", mrr.getRequestId().toString());
				SP user = MevitasUtil.getDefinedUserByUserOid(mrr.getSdrUsercodeOid());
				outBag.put("MBR_LIST", i, "USER_CODE", user.getAsString("USERCODE"));
				outBag.put("MBR_LIST", i, "USER_INFO", user.getAsString("FIRST_NAME") + " " + user.getAsString("LAST_NAME"));
				outBag.put("MBR_LIST", i, "REQUEST_TITLE", mrr.getRequestTitle());
				outBag.put("MBR_LIST", i, "REQUEST_CONTENT", mrr.getRequestContent());
				outBag.put("MBR_LIST", i, "DIZIN", mrr.getMemberFolder().getFolderName());

				if (mrr.getRequestType().equals("P")) {
					outBag.put("MBR_LIST", i, "REPORT_NAME", mrr.getPeriodicReport().getReportName());
					outBag.put("MBR_LIST", i, "REPORT_CODE", mrr.getPeriodicReport().getReportId());
					String period = mrr.getReportPeriod();
					if (period.equals("G"))
						outBag.put("MBR_LIST", i, "REPORT_PERIOD", "Günlük");
					else if (period.equals("H"))
						outBag.put("MBR_LIST", i, "REPORT_PERIOD", "Haftalık");
					else if (period.equals("A"))
						outBag.put("MBR_LIST", i, "REPORT_PERIOD", "Aylık");
					else if (period.equals("U"))
						outBag.put("MBR_LIST", i, "REPORT_PERIOD", "Üç Aylık");
					else if (period.equals("Y"))
						outBag.put("MBR_LIST", i, "REPORT_PERIOD", "Yıllık");
				}

				outBag.put("MBR_LIST", i, "PRIORITY", mrr.getPriority());
				outBag.put("MBR_LIST", i, "ACIKLAMA", mrr.getAciklama());
				outBag.put("MBR_LIST", i, "REQUEST_TYPE", mrr.getRequestType());
				outBag.put("MBR_LIST", i, "ATTACHMENT", mrr.getFileName());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MEVITAS_REPORT_REQUESTS tablosundaki ilgili dosyayı indiren servis AURORA Servis : MEVITAS_GET_ATTACHMENT
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MEVITAS_GET_ATTACHMENT, messagePurpose = AuroraPurposeEnum.PURPOSE_MEVITAS_GET_ATTACHMENT)
 public static CSBag getAttachment(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		DataInputStream dis = null;
		try {
			session = HibernateUtil.getSession();

			MevitasReportRequest mrr = session.get(MevitasReportRequest.class, inBag.get("OID").toString());

			String filePath = mrr.getFileLocation();
			String fileName = filePath.substring(filePath.lastIndexOf('/') + 1);
			filePath = filePath.substring(filePath.indexOf('/'));
			filePath = filePath.replaceFirst(fileName, "");
			int dotIndex = fileName.lastIndexOf('.');
			String ext = fileName.substring(dotIndex);

			fileName = fileName.substring(0, fileName.lastIndexOf(ext));

			dis = new DataInputStream(new FileInputStream(FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_MEVITAS, fileName + ext, filePath, false)));

			byte[] b = new byte[dis.available()];
			int i = 0;
			try {
				while (dis.available() != 0) {
					b[i] = dis.readByte();
					i++;
				}
			}
			catch (IOException e) {
				throw e;
			}

			outBag.put("CONTENT", Base64Util.getBase64Encoder(b));
			outBag.put("FILE_NAME", "\\" + mrr.getFileName());

			createScreenMessage(outBag, "Seçilen dosya indirilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			try {
				if (dis != null)
					dis.close();
			}
			catch (IOException e) {
				MkkLogger.log(MkkLevel.WARN, null, e);

			}

		}

		return outBag;
	}

	// MKK_MEVITAS_MV11_REPORT_APPLICATION_ONAY_GUNC_IPTAL
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV11_REPORT_APPLICATION_ONAY_GUNC_IPTAL)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			String purpose = "";

			if (inBag.get("PURPOSE").toString().equals("APPROVE"))
				purpose = MevitasConstants.MV11_ONAY_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("UPDATE"))
				purpose = MevitasConstants.MV11_GUNC_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("CANCEL"))
				purpose = MevitasConstants.MV11_IPTAL_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("CANCELLATION"))
				purpose = MevitasConstants.MV11_IPTAL_ON_GO_PURPOSE;

			SP message = createMessage(inBag, KSPConstants.MEVITAS, purpose);

			boolean isSelected = false;
			SP temp = new SP();
			temp.putAll(message);
			for (int i = 0; i < inBag.getSize("MBR_LIST"); i++) {
				if (inBag.get("MBR_LIST", i, "SELECTION").toString().equals("1")) {
					isSelected = true;
					temp.put("MBR_OID", inBag.get("MBR_LIST", i, "OID").toString());
					temp.put("UYE_KODU", inBag.get("UYE_KODU").toString());
					if (inBag.get("PURPOSE").toString().equals("APPROVE"))
						temp.setServiceName(MksServiceEnum.SERVICE_APPROVE_NEW_REPORT_APPLICATON);
					else if (inBag.get("PURPOSE").toString().equals("UPDATE")) {
						temp.setServiceName(MksServiceEnum.SERVICE_UPDATE_NEW_REPORT_APPLICATON);

						temp.put("KULLANICI_KODU", inBag.get("MBR_LIST", i, "USER_CODE").toString());
						temp.put("REQUEST_ID", inBag.get("MBR_LIST", i, "REQUEST_ID").toString());
						temp.put("TALEP_KONUSU", inBag.get("MBR_LIST", i, "REQUEST_TITLE").toString());
						temp.put("TALEP_ICERIK", inBag.get("MBR_LIST", i, "REQUEST_CONTENT").toString());
						temp.put("DIZIN", inBag.get("MBR_LIST", i, "DIZIN").toString());
						temp.put("TALEP_ONCELIK", inBag.get("MBR_LIST", i, "PRIORITY").toString());
						temp.put("RAPOR_ADI", inBag.get("MBR_LIST", i, "REPORT_NAME").toString());
						temp.put("RAPOR_PERIYOT", inBag.get("MBR_LIST", i, "REPORT_PERIOD").toString());
						temp.put("ACIKLAMA", inBag.get("MBR_LIST", i, "ACIKLAMA").toString());
						temp.put("TALEP_TIPI", inBag.get("MBR_LIST", i, "REQUEST_TYPE").toString());
					}
					else if (inBag.get("PURPOSE").toString().equals("CANCEL"))
						temp.setServiceName(MksServiceEnum.SERVICE_CANCEL_NEW_REPORT_APPLICATON);
					else if (inBag.get("PURPOSE").toString().equals("CANCELLATION"))
						temp.setServiceName(MksServiceEnum.SERVICE_SEND_MAIL_CANCEL_NEW_REPORT_APPLICATON);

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