package tr.com.mkk.ksp.mevitas;

import java.io.File;
import java.time.DayOfWeek;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MevitasReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Mevitas)
public class MV26 implements ErrorConstants, KSPConstants {

	public static int loadFile(String periyod, Date date, SP outSp) throws KSPException {
		Session session = null;
		String fileName = "";
		Iterator<?> it = null;
		boolean result = false;
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select pr from MevitasReportRequest as pr, Member m  where pr.requestType = :periyodik and  pr.reportPeriod = :periyod and pr.requestStat = :onay and pr.sdrMbrIdOid = m.objid and m.memberStatus.mbrStatusCode <> :cancelMbr");
			query.setParameter("periyodik", MevitasConstants.PERIODIC_REQUEST);
			query.setParameter("periyod", periyod);
			query.setParameter("onay", MevitasConstants.STATUS_ONAY);
			query.setParameter("cancelMbr", KSPConstants.MEMBER_STATUS_CANCELED);
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				orderSum++;
				MevitasReportRequest mrr = (MevitasReportRequest) list.get(i);
				String raporKodu = mrr.getPeriodicReport().getReportId().toString();
				String Date = MKKDateTimeUtil.formatAsMKKDate(date);
				fileName = raporKodu + "_" + Date;
				
				String fileExt = mrr.getPeriodicReport().getFileExt();
				fileExt = StringUtils.isBlank(fileExt) ? ".zip" : "." + StringUtils.trim(fileExt);
				String dynamic = mrr.getPeriodicReport().getDynamic();
				if(mrr.getSdrMbrIdOid() != null && StringUtils.equals(dynamic, KSPConstants.EVET)) {
					Member uye = session.get(Member.class, mrr.getSdrMbrIdOid());
					fileName = uye.getMbrId() + "_" + fileName;
				}

				File file = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_MEVITAS_HATOR, fileName + fileExt, null);
				FtpUtil.copyFileToFTP(FtpParams.FTP_HOST_MEVITAS, file.getAbsolutePath(), fileName + fileExt, false);
				FileUtil.deleteFile(file);

				String fileId = Long.valueOf(HibernateUtil.sequenceGenerator("SEQ_MEVITAS_REQUEST")).toString();
				Query q = session.createQuery("select mr from MevitasReport as mr where mr.fileName = :filename and  mr.reportRequest.objid = :request ");
				q.setParameter("filename", fileName + fileExt);
				q.setParameter("request", mrr.getObjid());
				it = q.iterate();
				if (!it.hasNext()) {
					MevitasReport mr = new MevitasReport();
					mr.setReportRequest(mrr);
					mr.setFileId(fileId);
					mr.setFileName(fileName + fileExt);
					mr.setFileLocation(CacheUtil.getFtpParam(FtpParams.FTP_HOST_MEVITAS).getDirectory() + fileName + fileExt);
					mr.setUploadTime(new MKKDateTime().getDateTime());
					mr.setAppRefTime(new MKKDateTime().getDateTime());
					mr.setOpStat(MevitasConstants.STATUS_ONAY);
					SP batchuser = MevitasUtil.getDefinedUserByUserCode(KSPConstants.MKK_BATCH_USER);
					mr.setAppRefUsercodeOid(batchuser.getAsString("USER_OID"));
					mr.setUplUsercodeOid(batchuser.getAsString("USER_OID"));
					session.save(mr);
					session.flush();
				}

			}
			result = true;
		}
		catch (RuntimeException r_ex) {
			ExceptionHandler.throwException(r_ex);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Rapor yüklenemedi.Rapor adi:" + fileName);
			if (StringUtils.isBlank(fileName))
				ExceptionHandler.throwException(e);
		}
		finally {
			if (!result)
				outSp.put("RUN_DESC", "Rapor yüklenemedi.Rapor adi:" + fileName);

		}
		return orderSum;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_MEVITAS_BATCH_PROCESS)
	public SP periodicReportProcess(SP spIn) throws KSPException {
		SP outSp = new SP();
		int orderSum = 0;
		try {
			outSp.put("", "");
			MKKDateTime now = new MKKDateTime(true);

			orderSum += loadFile(MevitasConstants.GUNLUK_RAPOR, new MKKDateTime().getDateTime(), outSp);
			if (now.getDay() == 1 || CacheUtil.getGeneralParamValue("FIRST_DAY_CHECK_BYPASS", KSPConstants.HAYIR).equals(KSPConstants.EVET)) {
				orderSum += loadFile(MevitasConstants.AYLIK_RAPOR, now.getTime(), outSp);
				switch (now.getMonth()) {
				case 0:
				case 3:
				case 6:
				case 9:
					orderSum += loadFile(MevitasConstants.UC_AYLIK_RAPOR, new MKKDateTime().getDateTime(), outSp);
					break;
				default:
					break;
				}
			}
			else if (now.getDay() == 6)
				orderSum += loadFile(MevitasConstants.AYLIK_ALTI_RAPOR, new MKKDateTime().getDateTime(), outSp);
			if (now.getDayOfWeek() == DayOfWeek.MONDAY.getValue()) {
				orderSum += loadFile(MevitasConstants.HAFTALIK_RAPOR, new MKKDateTime().getDateTime(), outSp);
			}
			if (now.getDayOfYear() == 1) {
				orderSum += loadFile(MevitasConstants.YILLIK_RAPOR, new MKKDateTime().getDateTime(), outSp);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		return outSp;
	}

}