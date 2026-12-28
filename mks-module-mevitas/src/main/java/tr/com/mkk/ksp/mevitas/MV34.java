package tr.com.mkk.ksp.mevitas;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MevitasReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Mevitas)
public class MV34 implements ErrorConstants, KSPConstants {

	@MksService(serviceName = MksServiceEnum.SERVICE_MEVITAS_VERA_BATCH_PROCESS)
	public static SP veraReportProcess(SP spIn) throws KSPException {
		Session session = null;
		String fileName = "";
		SP outSp = new SP();
		Iterator<?> it = null;
		String ext = "pdf";
		String selectedExt = "";
		ConcurrentHashMap<String, String> uploadedFiles = new ConcurrentHashMap<String, String>();

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select pr from MevitasReportRequest as pr where pr.requestType = :vera and pr.requestStat = :onay and trunc(pr.reqApprovalTime)= :yesterday ");
			query.setParameter("vera", MevitasConstants.VERA_REQUEST);
			query.setParameter("onay", MevitasConstants.STATUS_ONAY);
			query.setParameter("yesterday", MKKDateTimeUtil.addDays(-1).getTime());

			List<?> list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (int i = 0; i < list.size(); i++) {

					MevitasReportRequest mrr = (MevitasReportRequest) list.get(i);
					String mbrId = null;
					SP mbrIdSP = MevitasUtil.call_ACCOUNT_GET_MEMBER("", mrr.getSdrMbrIdOid());
					if (mbrIdSP.existsKey("MBR_OID"))
						mbrId = mbrIdSP.getAsString("MBR_ID");

					String Date = new MKKDateTime(true).toDateString();
					fileName = mbrId + "_" + Date + "_" + mrr.getRequestId();

					String[] extList = CacheUtil.getGeneralParamByKeyCode("MV34_FILE_EXTENTION", ext).getKeyValue().split(",");

					for (int e = 0; e < extList.length; e++) {
						try {
							selectedExt = "." + extList[e];
							File file = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_MEVITAS_VERA, fileName + selectedExt, null);
							FtpUtil.copyFileToFTP(FtpParams.FTP_HOST_MEVITAS, file.getAbsolutePath(), fileName + selectedExt, false);
							if (file.delete())
								MkkLogger.log(MkkLevel.INFO, fileName + selectedExt + " dosyasi silindi");
							uploadedFiles.put(mrr.getObjid(), fileName + selectedExt);
						}catch(Exception ex) {
							MkkLogger.log(MkkLevel.INFO, ex);
						}
						
						mrr.setRequestStat(MevitasConstants.STATUS_KARSILANMIS);
						mrr.setReqCloseDate(new MKKDateTime().getDateTime());
						session.update(mrr);
					}
					
					for (Map.Entry<String, String> entry : uploadedFiles.entrySet()) {
						try {
							String fileId = Long.valueOf(HibernateUtil.sequenceGenerator("SEQ_MEVITAS_REQUEST")).toString();
							Query q = session.createQuery("select mr from MevitasReport as mr where mr.fileName = :filename and  mr.reportRequest.objid = :request ");
							q.setParameter("filename", entry.getValue());
							q.setParameter("request", entry.getKey());
							it = q.iterate();
							if (!it.hasNext()) {
								MevitasReport mr = new MevitasReport();
								mr.setReportRequest(mrr);
								mr.setFileId(fileId);
								mr.setFileName(entry.getValue());
								mr.setFileLocation(CacheUtil.getFtpParam(FtpParams.FTP_HOST_MEVITAS).getDirectory() + entry.getValue());
								mr.setUploadTime(new MKKDateTime().getDateTime());
								mr.setAppRefTime(new MKKDateTime().getDateTime());
								mr.setOpStat(MevitasConstants.STATUS_ONAY);
								SP batchuser = MevitasUtil.getDefinedUserByUserCode(KSPConstants.MKK_BATCH_USER);
								mr.setAppRefUsercodeOid(batchuser.getAsString("USER_OID"));
								mr.setUplUsercodeOid(batchuser.getAsString("USER_OID"));
								session.save(mr);
							}
						}
						catch (Exception ex) {
							MkkLogger.log(MkkLevel.WARN, ex);
							throw ex;
						}
					}
					session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		}
		return outSp;
	}
}
