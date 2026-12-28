package tr.com.mkk.ksp.mevitas;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;

@Component(name = MksComponent.Mevitas)
public class MV10 {
	// SERVICE_NEW_REPORT_APPLICATON_ENTRY
	@MksService(serviceName = MksServiceEnum.SERVICE_NEW_REPORT_APPLICATON_ENTRY)
	public SP reportEntryProcess(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		String talepTipi = spin.getAsString("TALEP_TIPI");
		try {
			session = HibernateUtil.getSession();

			SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("KULLANICI_KODU"));
			SP tmpMbr = new SP();
			tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
			tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
			tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV10_PURPOSE);
			tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tmpMbr.put("MEMBER_ID", spin.getAsString("UYE_KODU"));
			SP mbrSp = MevitasUtil.validateMember(tmpMbr);
			if (talepTipi.equals("NORMAL") || talepTipi.equals("YSPA")) {
				if (!((spin.getAsString("TALEP_KONUSU").equals("") && spin.getAsString("TALEP_ICERIK").equals("") &&
						spin.getAsString("TALEP_DIZIN").equals("") && spin.getAsString("TALEP_ONCELIK").equals("")) ||
						(!spin.getAsString("TALEP_KONUSU").equals("") && !spin.getAsString("TALEP_ICERIK").equals("") &&
								!spin.getAsString("TALEP_DIZIN").equals("") && !spin.getAsString("TALEP_ONCELIK").equals(""))))
					throw new KSPException(ErrorConstants.MV22_errorCode, "");
			}
			if (talepTipi.equals("PERIODIC")) {
				if (spin.getAsString("RAPOR_DIZIN").equals("") || spin.getAsString("RAPOR_PERIYOT").equals(""))
					throw new KSPException(ErrorConstants.MV23_errorCode, "");
			}

			// request id üretilmekte
			String requestId = Long.valueOf(HibernateUtil.sequenceGenerator("SEQ_MEVITAS_REQUEST")).toString();
			spout.put("TALEP_ID", requestId);

			MevitasReportRequest mrr = new MevitasReportRequest();
			mrr.setRequestId(new BigDecimal(requestId));
			mrr.setSdrMbrIdOid(mbrSp.getAsString("MBR_OID"));
			mrr.setSdrUsercodeOid(user.getAsString("USER_OID"));
			mrr.setReqSentTime(new MKKDateTime().getDateTime());
			mrr.setRequestStat(MevitasConstants.STATUS_GIRIS);
			if (talepTipi.equals("NORMAL") || talepTipi.equals("YSPA")) {
				mrr.setRequestTitle(spin.getAsString("TALEP_KONUSU"));
				mrr.setRequestContent(spin.getAsString("TALEP_ICERIK"));
				mrr.setMemberFolder(MevitasUtil.getMemberFolderByName(spin.getAsString("TALEP_DIZIN")));
				mrr.setPriority(spin.getAsString("TALEP_ONCELIK"));
				if (talepTipi.equals("YSPA")) {
					mrr.setRequestType(MevitasConstants.YSPA_REQUEST);
				}
				else {
					mrr.setRequestType(MevitasConstants.NORMAL_REQUEST);
				}
			}
			else if (talepTipi.equals("PERIODIC")) {
				Query<?> query = session.createQuery("select mrr from MevitasReportRequest mrr " +
						"where mrr.periodicReport.reportId = :reportId " +
						"and mrr.requestType = :requestType ");

				query.setParameter("requestType", MevitasConstants.PERIODIC_REQUEST);
				query.setParameter("reportId", spin.getAsString("RAPOR_KODU"));
				List list = query.list();
				for (int i = 0; i < list.size(); i++) {
					MevitasReportRequest m = (MevitasReportRequest) list.get(i);
					String kod = spin.getAsString("UYE_KODU");
					SP mbrOid = MevitasUtil.call_ACCOUNT_GET_MEMBER(kod, "");
					if ((m.getSdrMbrIdOid().equals(mbrOid.getAsString("MBR_OID")) && (m.getRequestStat().equals("GR")))
							|| ((m.getSdrMbrIdOid().equals(mbrOid.getAsString("MBR_OID")) && (m.getRequestStat().equals("ON"))))) {
						throw new KSPException(ErrorConstants.MV40_errorCode, "MV40");

					}
				}
				mrr.setMemberFolder(MevitasUtil.getMemberFolderByName(spin.getAsString("RAPOR_DIZIN")));
				mrr.setPeriodicReport(MevitasUtil.getPeriodicalReportById(spin.getAsString("RAPOR_KODU")));
				mrr.setReportPeriod(spin.getAsString("RAPOR_PERIYOT"));
				mrr.setRequestType(MevitasConstants.PERIODIC_REQUEST);
			}
			if (spin.existsAndNotBlank("FILE_CONTENT_EXIST")) {
				String fileName = spin.getAsString("FILE_PATH");

				try {
					fileName = fileName.substring(fileName.lastIndexOf('\\') + 1);
					mrr.setFileName(fileName);
					int dotIndex = fileName.lastIndexOf('.');
					String fileType = fileName.substring(dotIndex + 1);
					fileName = MevitasUtil.characterReplace(fileName);
					String remoteFileName = fileName.substring(0, dotIndex) + "_" + mrr.getRequestId() + "." + fileType;
					FTPParam fp = CacheUtil.getFtpParam(FtpParams.FTP_HOST_MEVITAS);
					String directory = null != fp.getDirectory() ? fp.getDirectory() : "";
					String fileLocation = directory + remoteFileName;
					fileLocation = fileLocation.replace(' ', '_');

					FtpUtil.copyFileToFTP(FtpParams.FTP_HOST_MEVITAS, fileName, remoteFileName, true);

					mrr.setFileLocation(fileLocation);
				}
				catch (Exception e) {
					ExceptionHandler.throwException(e);
				}
			}

			session.save(mrr);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}
}