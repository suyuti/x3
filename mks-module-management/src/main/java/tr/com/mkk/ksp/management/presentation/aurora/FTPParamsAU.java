package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.jcraft.jsch.ChannelSftp;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.CryptUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class FTPParamsAU extends AuroraScreenUI implements ErrorConstants {

	private static final String PURPOSE_ADD_FTP_PARAM = "ADD_FTP_PARAMS";
	private static final String PURPOSE_DELETE_FTP_PARAM = "DELETE_FTP_PARAMS";

	/**
	 * AURORA Service: MKK_COMMON_LOAD_FTP_PARAM Ekrandaki tabloyu doldurur.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LOAD_FTP_PARAM)
	public static CSBag loadFtpParam(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			Query<FTPParam> query = session.createQuery("select ftp from FTPParam ftp order by ftp.ftpParam asc");
			List<FTPParam> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				FTPParam ftpParam = list.get(i);
				outBag.put("TABLE", i, "OBJID", ftpParam.getObjid());
				outBag.put("TABLE", i, "URL", ftpParam.getUrl());
				outBag.put("TABLE", i, "USERNAME", ftpParam.getUsername());
				outBag.put("TABLE", i, "DIRECTORY", ftpParam.getDirectory());
				outBag.put("TABLE", i, "PASSWORD", ftpParam.getPassword());
				outBag.put("TABLE", i, "ENCRYPTED", ftpParam.getEncrypted());
				outBag.put("TABLE", i, "FTPPARAM", ftpParam.getFtpParam());
				outBag.put("TABLE", i, "RETRY_COUNT", ftpParam.getReTryCount());
				outBag.put("TABLE", i, "TIMEOUT", ftpParam.getConnTimeout());

			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * AURORA Service: MKK_COMMON_LOAD_FTP_DATA Seçilen parametre ile ilgili detayları ekrana yükler.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LOAD_FTP_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LOAD_FTP_DATA)
	public static CSBag loadFtpData(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// Genel Parametre ile ilgili bilgilere ulaşılır.
			String ftpPrm = inBag.get("FTP_PARAM").toString();
			Session session = HibernateUtil.getSession();
			
			Query<FTPParam> query = session.createQuery("select ftp from FTPParam as ftp where ftp.ftpParam=:ftpPrm");
			query.setParameter("ftpPrm", ftpPrm);
			List<FTPParam> list = query.list();
			if (!list.isEmpty()) {
				FTPParam ftpParam = list.get(0);
				outBag.put("OBJID", ftpParam.getObjid());
				outBag.put("URL", ftpParam.getUrl());
				outBag.put("USERNAME", ftpParam.getUsername());
				outBag.put("DIRECTORY", ftpParam.getDirectory());
				outBag.put("FTPPARAM", ftpParam.getFtpParam());
				outBag.put("ENCRYPT", StringUtils.equals(ftpParam.getEncrypted(), KSPConstants.AKTIF));
				outBag.put("RETRY_COUNT", ftpParam.getReTryCount());
				outBag.put("TIMEOUT", ftpParam.getConnTimeout());				
				if (ftpParam.getPassword() == null)
					outBag.put("PASSWORD", " ");
				else
					outBag.put("PASSWORD", StringUtils.equals(ftpParam.getEncrypted(), KSPConstants.AKTIF) ? CryptUtil.decryptData(ftpParam.getPassword()) : ftpParam.getPassword());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}

		return outBag;
	}

	/**
	 * AURORA Servis: MKK_DELETE_FTP_PARAM
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DELETE_FTP_PARAM)
	public static CSBag deleteFtpParam(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spOut = createMessage(inBag, KSPConstants.MANAGE, PURPOSE_DELETE_FTP_PARAM);
			spOut.put("OBJID", inBag.get("OBJID").toString());
			spOut.put("MODIFICATION_TYPE", "DELETE");
			spOut.setServiceName(MksServiceEnum.SERVICE_COMMON_FTP_PARAM_MODIFICATION_DISPATCHER);
			ServiceExecuter.execute(spOut);

			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		
		return outBag;
	}

	// MKK_COMMON_ADD_FTP_PARAM
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_ADD_FTP_PARAM)
	public static CSBag addFtpParam(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spOut = new SP();

		try {
			if (inBag.get("FTPPARAM") == null || inBag.get("FTPPARAM").toString().trim().equals(""))
				ExceptionHandler.throwCSException("FTP Parametre bilgisi boş bırakılamaz");
			if (inBag.get("URL") == null || inBag.get("URL").toString().trim().equals(""))
				ExceptionHandler.throwCSException("URL boş bırakılamaz");
			if (inBag.get("USERNAME") == null || inBag.get("USERNAME").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Kullanıcı değeri boş bırakılamaz");
			if (inBag.get("PASSWORD") == null || inBag.get("PASSWORD").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Şifre boş bırakılamaz.");

			if (inBag.get("OBJID") == null || inBag.get("OBJID").toString().trim().equals("")) {

				try {
					spOut = createMessage(inBag, KSPConstants.MANAGE, PURPOSE_ADD_FTP_PARAM);
				}
				catch (KSPException e1) {
					ExceptionHandler.throwCSException("Mesaj kayıt işlemi başarılamadı.");
				}

				spOut.put("URL", inBag.get("URL").toString());
				spOut.put("FTPPARAM", inBag.get("FTPPARAM").toString());
				spOut.put("DIRECTORY", inBag.get("DIRECTORY").toString());
				spOut.put("USERNAME", inBag.get("USERNAME").toString());
				spOut.put("PASSWORD", inBag.get("PASSWORD").toString());
				spOut.put("ENCRYPTED", inBag.get("ENCRYPTED").toString());
				spOut.put("RETRY_COUNT", inBag.get("RETRY_COUNT").toInteger());
				spOut.put("TIMEOUT", inBag.get("TIMEOUT").toInteger());				
				spOut.put("USERCODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
				int index = 0;
				for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
					if (Integer.parseInt(inBag.get("TABLE", i, "CHECK_BOX").toString()) == 1) {
						spOut.put("AUTH_TABLE", index, "USEROBJID", inBag.get("TABLE", i, "OBJID").toString());
						index++;
					}
				}
				spOut.put("MODIFICATION_TYPE", "CREATE");
				spOut.setServiceName(MksServiceEnum.SERVICE_COMMON_FTP_PARAM_MODIFICATION_DISPATCHER);
				ServiceExecuter.execute(spOut);

				createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
			}
			else {
				spOut.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
				spOut.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
				spOut.put("OBJID", inBag.get("OBJID").toString());
				spOut.put("FTPPARAM", inBag.get("FTPPARAM").toString());
				spOut.put("URL", inBag.get("URL").toString());
				spOut.put("DIRECTORY", inBag.get("DIRECTORY").toString());
				spOut.put("USERNAME", inBag.get("USERNAME").toString());
				spOut.put("PASSWORD", inBag.get("PASSWORD").toString());
				spOut.put("ENCRYPTED", inBag.get("ENCRYPTED").toString());
				spOut.put("RETRY_COUNT", inBag.get("RETRY_COUNT").toInteger());
				spOut.put("TIMEOUT", inBag.get("TIMEOUT").toInteger());

				spOut.put("USERCODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
				int index = 0;
				for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
					if (Integer.parseInt(inBag.get("TABLE", i, "CHECK_BOX").toString()) == 1) {
						spOut.put("TABLE", index, "USEROBJID", inBag.get("TABLE", i, "OBJID").toString());
						index++;
					}
				}
				spOut.put("MODIFICATION_TYPE", "UPDATE");
				// Verilen objid'ye ait GENERAL_PARAMS_AUTH listesindeki
				// kayıtların RECORD_STATUS'u "D" yapılır,
				// GENERAL_PARAMS tablosundaki kaydın RECORD_STATUS'u "D"
				// yapılıp yeni bir kayıt atılır.
				spOut.setServiceName(MksServiceEnum.SERVICE_COMMON_FTP_PARAM_MODIFICATION_DISPATCHER);
				ServiceExecuter.execute(spOut);

				createScreenMessage(outBag, "Güncelleme işlemi başarıyla gerçekleşti.");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		return outBag;
	}

	/**
	 * AURORA Service: MKK_COMMON_REFRESH_CACHE Hashtable da tutulan session listesini döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_REFRESH_CACHE)
	public static CSBag refreshFtpSession(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			CacheUtil.refreshCache(FTPParam.class);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * AURORA Service: MKK_COMMON_LOAD_COMBO_FTP_PARAM Ekrandaki tabloyu doldurur.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LOAD_COMBO_FTP_PARAM, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LOAD_COMBO_FTP_PARAM)
	public static CSBag loadComboFtpParam(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery("select ftp.objid, ftp.ftpParam from FTPParam ftp order by ftp.ftpParam asc");
			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] obj = list.get(i);
				outBag.put("LIST", i, 0, obj[0].toString());
				outBag.put("LIST", i, 1, obj[1].toString());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		
		return outBag;
	}

	// MKK_COMMON_TEST_FTP_CONNECTION
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_TEST_FTP_CONNECTION)
	public static CSBag testFtpConnection(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		ChannelSftp sftp = null;
		try {
			FTPParam fp = CacheUtil.getFtpParam(FtpParams.valueOf(inBag.get("FTPPARAM").toString()));
			sftp = FtpUtil.connect(fp);
			if (null != sftp) {
				createScreenMessage(outBag, "FTP bağlantı testi başarıyla gerçekleşti.");
				sftp.disconnect();
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		return outBag;
	}
}
