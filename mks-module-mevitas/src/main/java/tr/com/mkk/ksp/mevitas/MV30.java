package tr.com.mkk.ksp.mevitas;

import java.io.File;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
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
import tr.com.mkk.ksp.mevitas.orm.MemberFolder;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReportFile;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Mevitas)
public class MV30 {
	public static final String extension = ".zip";
	public static final String underline = "_";
	public static final String dizin = "DIZIN1";
	public static final String rpKonusu = "Mevitas Genel Kurul Pay Sahipleri Listesi";

	// MV30_NEW_UNSOLICITED_REPORT_ENTRY_FOR_GENERAL_ASSEMBLY
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MV30_NEW_UNSOLICITED_REPORT_ENTRY_FOR_GENERAL_ASSEMBLY)
	public SP reportEntry(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator<?> it = null, iter = null;
		String member = "", isin = "", fileName = "", date = "", mbrOid = "", userCodeOid = "";
		File file = null;
		MevitasUnsolicitedReport mur = null;
		boolean error = false;
		boolean copyError = false;
		String message = "";
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();
			date = new MKKDateTime(true).toDateString();
			userCodeOid = MevitasUtil.getDefinedUserByUserCode(KSPConstants.MKK_BATCH_USER).getAsString("USER_OID");

			Query<?> queryMain = session.createQuery("select distinct gi.issuerMbrOid from GkInfo gi where gi.startDate = :today and gi.status = 'ON' ");
			queryMain.setParameter("today", new MKKDateTime(true).toDateString());
			it = queryMain.iterate();
			while (it.hasNext()) {
				mbrOid = it.next().toString();
				Query<MemberFolder> query = session.createQuery("select f from MemberFolder f where f.folderName = :name and f.mbrIdOid = :mbrIdOid ");
				query.setParameter("name", dizin);
				query.setParameter("mbrIdOid", mbrOid);
				List<MemberFolder> list = query.list();
				MemberFolder folder = list.get(0);
				mur = MevitasUtil.definedMevitasUnsoliciatedReport(mbrOid, rpKonusu, folder.getObjid());
				if (null == mur) {
					String requestId = generateRequestId();
					mur = new MevitasUnsolicitedReport();
					mur.setReportId(requestId);
					mur.setReportTitle(rpKonusu);
					mur.setFolder(folder);
					mur.setMbrIdOid(mbrOid);
					mur.setApprovalUsercodeOid(userCodeOid);
					mur.setEntUsercodeOid(userCodeOid);
					mur.setApprovalDate(new MKKDateTime().getDateTime());
					mur.setEntranceDate(new MKKDateTime().getDateTime());
					mur.setOpStat(MevitasConstants.STATUS_ONAY);
					session.save(mur);
					session.flush();
				}

				Query<?> qry = session.createQuery("select distinct mem.mbrId ,i.isin " +
						"from GkInfo gi, Member mem,  Isin i where gi.startDate = :today " +
						"and gi.status = 'ON' and gi.issuerMbrOid = mem.objid " +
						"and  gi.issuerMbrOid =:mbrOid and i.objid= gi.isinOid");

				qry.setParameter("mbrOid", mbrOid);
				qry.setParameter("today", new MKKDateTime(true).toDateString());
				iter = qry.iterate();
				while (iter.hasNext()) {
					orderSum++;
					copyError = false;
					Object[] obj = (Object[]) iter.next();
					member = (String) obj[0];
					isin = (String) obj[1];
					fileName = date + underline + member + underline + isin + underline + KSPConstants.GENEL_KURUL + extension;
					try {

						file = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_MEVITAS_GK, fileName, null);

						FtpUtil.copyFileToFTP(FtpParams.FTP_HOST_MEVITAS, file.getAbsolutePath(), fileName, false);
					}
					catch (Exception e) {
						message += fileName + ", ";
						error = true;
						copyError = true;
					}
					if (!copyError && null == MevitasUtil.definedMevitasUnsoliciatedReportFile(mbrOid, rpKonusu, folder.getObjid(), fileName)) {
						String fileId = generateRequestId();
						FTPParam fp = CacheUtil.getFtpParam(FtpParams.FTP_HOST_MEVITAS);
						MevitasUnsolicitedReportFile murf = new MevitasUnsolicitedReportFile();
						murf.setUnsolicitedReport(mur);
						murf.setFileId(fileId);
						murf.setFileName(fileName);
						murf.setFileLocation(null != fp.getDirectory() ? fp.getDirectory() : "" + fileName);
						murf.setOpStat(MevitasConstants.STATUS_ONAY);
						session.save(murf);
						session.flush();
					}
				}
			}
		}
		catch (KSPException ex) {
			ExceptionHandler.throwException(ex);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (error) {
				spout.put("RUN_DESC", "Dosya yüklenemedi.Dosya adi:" + message);
				MkkLogger.log(MkkLevel.INFO, message);
			}
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(iter);
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);

		}
		return spout;
	}

	public static String generateRequestId() throws KSPException {
		String requestId = "";
		try {
			requestId = HibernateUtil.sequenceGenerator("SEQ_MEVITAS_REQUEST");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return requestId;
	}
}