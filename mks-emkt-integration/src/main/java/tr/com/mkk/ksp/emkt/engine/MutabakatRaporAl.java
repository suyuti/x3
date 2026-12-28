package tr.com.mkk.ksp.emkt.engine;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksEmktIntegration)
public class MutabakatRaporAl {

	/**
	 * serviceName : EMKT_MUTABAKAT_RAPOR_AL_GET_MESSAGE
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.EMKT_MUTABAKAT_RAPOR_AL_GET_MESSAGE)
	public SP emktMutabakatRaporAlGetMessage(SP spIn) throws Exception {
		SP messageSP = new SP();
		String fileResponse = "";

		try {

			if (spIn.existsAndNotEmpty("MUTABAKAT_RAPOR_TARIH")) {
				messageSP.put("RAPOR_URL", CacheUtil.getGeneralParamByKeyCode(EmktConstants.KAS_ADUP_REPORT_URL).getKeyValue().replace("${reportDate}",
						new MKKDateTime(spIn.getAsString("MUTABAKAT_RAPOR_TARIH")).toDateStringAs("-")));
			}
			messageSP.setServiceName(MksServiceEnum.KAS_MUTABAKAT_RAPOR_FILE_AL);
			messageSP = ServiceExecuter.executeInNewTx(messageSP);
			
			MkkLogger.log(MkkLevel.INFO, "MutabakatRaporAl >> kas mutabakat rapor file al result : " + messageSP.toString());
			
			fileResponse = messageSP.getAsStringNotFound("FILE_DATA");

			byte[] decryptedData = Base64Util.getBase64Decoder(fileResponse);

			String binaryData = new String(decryptedData, KSPConstants.ENCODING_ISO_8859_1);
			if (StringUtils.isBlank(binaryData))
				throw new KSPException(ErrorConstants.EM016_errorCode);

			String fileName = "RAPOR_" + new MKKDateTime(true) + ".xml";

			FileUtil.writeTextToFile(fileName, binaryData, null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_ADUP_GELEN_URL, fileName);

			spIn.put(KSPConstants.JOB_QUERY_SIZE, 1);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "EMKT Mutabakat Rapor Al >> Islenemeyen message: " + messageSP.toString(), e);

			KSPException kspExp = new KSPException(e);
			if (StringUtils.equals(kspExp.getCode(), ErrorConstants.SYS0_errorCode))
				throw new KSPException(ErrorConstants.EM015_errorCode, "Bir hata oluştu :{0}", new String[] { (e.getCause() != null ? e.getCause().getMessage() : e.getMessage())});
			else
				ExceptionHandler.throwException(e);
		}

		return messageSP;
	}

	public static String getMkkCertificateByUserCode(String userCode) throws KSPException {

		try {

			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("SELECT cert "
					+ "FROM MbrUser user, MKKCertificate cert, MbrUserCertificate muc "
					+ "WHERE muc.mbrUser.objid = user.objid and cert.objid = muc.certificate.objid AND user.mbrUsercode = :userCode AND muc.certificateStatus='Y' ");
			query.setParameter("userCode", userCode);
			List<?> list = query.list();

			if (list.size() == 0) {
				throw new KSPException(ErrorConstants.TM193_errorCode, "Sertifika sistemde tanımlı olmalıdır");
			}

			return HibernateUtil.clobToString(((MKKCertificate) list.get(0)).getCert());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

}