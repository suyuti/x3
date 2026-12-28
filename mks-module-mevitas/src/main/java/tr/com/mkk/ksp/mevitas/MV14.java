package tr.com.mkk.ksp.mevitas;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MRR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KOMISYON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YAZILI_TALEP_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ICK_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DSY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;

import static tr.com.mkk.ksp.mevitas.internal.MevitasConstants.PARAM_SEQ_MEVITAS_REQUEST;
import static tr.com.mkk.ksp.mevitas.internal.MevitasConstants.YES;
import static tr.com.mkk.ksp.mevitas.internal.MevitasConstants.NO;
import static tr.com.mkk.ksp.mevitas.internal.MevitasConstants.TRUE;
import static tr.com.mkk.ksp.mevitas.internal.MevitasConstants.FALSE;
import static tr.com.mkk.ksp.mevitas.internal.MevitasConstants.CHECKED;
import static tr.com.mkk.ksp.mevitas.internal.MevitasConstants.UNCHECKED;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FileUtil;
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
import tr.com.mkk.ksp.mevitas.orm.MevitasReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;

@Component(name = MksComponent.Mevitas)
public class MV14 {
	
	// SERVICE_NEW_REPORT_APPLICATON_ENTRY
	@MksService(serviceName = MksServiceEnum.SERVICE_UPLOAD_NEW_FILE)
	public SP uploadNewFile(SP spin) throws KSPException {
		SP spout = new SP();

		String objid = spin.existsKey(PARAM_KEY_MRR_OID) ? spin.getAsString(PARAM_KEY_MRR_OID) : "";

		try {

			Session session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select mrr from MevitasReportRequest mrr " +
					"where mrr.objid = :objid ");
			query.setParameter("objid", objid);
			
			List<?> mvtReportList = query.list();
			
				if (!mvtReportList.isEmpty()) {

					MevitasReportRequest mrr = (MevitasReportRequest) mvtReportList.get(0);
					if (!StringUtils.equals("1", spin.getAsString(PARAM_KEY_YAZILI_TALEP_SELECTED))) {
						if (spin.getSize(PARAM_KEY_DSY_LIST) < 1)
							throw new KSPException(ErrorConstants.MV12_errorCode, "");

						if (!mrr.getRequestStat().equals(MevitasConstants.STATUS_ONAY))
							throw new KSPException(ErrorConstants.MV14_errorCode, "");

						if (mrr.getPeriodicReport() != null)
							throw new KSPException(ErrorConstants.MV13_errorCode, "");
					}

					String dsy = "", fileName = "", ick = "";

					int sizeInsertedFile = spin.getSize(PARAM_KEY_DSY_LIST);
					if (sizeInsertedFile > 0) {
						for (int i = 0; i < sizeInsertedFile; i++) {
							dsy = spin.getAsString(PARAM_KEY_DSY_LIST, i, "DSY");
							ick = spin.getAsString(PARAM_KEY_ICK_LIST, i, "ICK");
							fileName = dsy.substring(dsy.lastIndexOf('\\') + 1);
							fileName = MevitasUtil.characterReplace(fileName);

							try {
								byte[] buf = Base64Util.getBase64Decoder(ick);

								FileUtil.writeTextToFile(fileName, new String(buf, KSPConstants.ENCODING_ISO_8859_9), null);
								FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_MEVITAS, fileName);

							}
							catch (Exception e) {
								ExceptionHandler.throwException(e);
							}

							// request id üretilmekte
							String fileId = HibernateUtil.sequenceGenerator(PARAM_SEQ_MEVITAS_REQUEST);

							FTPParam fp = CacheUtil.getFtpParam(FtpParams.FTP_HOST_MEVITAS);
							String path = null != fp.getDirectory() ? fp.getDirectory() : "";

							MevitasReport mr = new MevitasReport();
							if(spin.getAsString(PARAM_KEY_KOMISYON).equals(FALSE))
								mrr.setCommExmpt(NO);
							else if (spin.getAsString(PARAM_KEY_KOMISYON).equals(TRUE))
								mrr.setCommExmpt(YES);
							mr.setReportRequest(mrr);
							mr.setFileId(fileId);
							mr.setFileName(fileName);
							mr.setFileLocation(path + fileName);
							mr.setUplUsercodeOid(MevitasUtil.getDefinedUserByUserCode(spin.getAsString(PARAM_KEY_SENDER)).getAsString(PARAM_KEY_USER_OID));
							mr.setUploadTime(new MKKDateTime().getDateTime());
							mr.setOpStat(MevitasConstants.STATUS_GIRIS);

							if (StringUtils.equals("1", spin.getAsString(PARAM_KEY_YAZILI_TALEP_SELECTED)))
								mr.setRequestCheck(CHECKED);
							else
								mr.setRequestCheck(UNCHECKED);
							
							EntityUtil.saveOrUpdateEntity(mr);
						}
						session.flush();
					}
					else {
						MevitasReport mr = new MevitasReport();
						
						if(spin.getAsString(PARAM_KEY_KOMISYON).equals(FALSE))
							mrr.setCommExmpt(NO);
						else if (spin.getAsString(PARAM_KEY_KOMISYON).equals(TRUE))
							mrr.setCommExmpt(YES);
						mr.setReportRequest(mrr);
						mr.setUplUsercodeOid(MevitasUtil.getDefinedUserByUserCode(spin.getAsString(PARAM_KEY_SENDER)).getAsString(PARAM_KEY_USER_OID));
						mr.setUploadTime(new MKKDateTime().getDateTime());
						mr.setOpStat(MevitasConstants.STATUS_GIRIS);
						mr.setRequestCheck(CHECKED);
						EntityUtil.saveOrUpdateEntity(mr);
						
					}
					session.flush();
				
				}
				else {
					throw new KSPException("Rapor Talebi, MEVITAS RAPOR TALEPLERI listesinde tanımlı olmalıdır.");
				}


		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}
}