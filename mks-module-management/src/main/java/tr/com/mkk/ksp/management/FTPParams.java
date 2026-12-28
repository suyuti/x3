package tr.com.mkk.ksp.management;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.CryptUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Genel Parametre Bilgileri
 * 
 * @author seren
 */
@Component(name = MksComponent.Management)
public class FTPParams implements ErrorConstants {

	@MksService(serviceName = MksServiceEnum.MKK_COMMON_ADD_FTP_PARAM)
	public SP processAddFTPParam(SP inSP) throws KSPException {

		Session session = null;
		Iterator it = null;

		try {

			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti giriş yetkisi olmalıdır.");
			}

			String userType = inSP.getAsString("SENDER_MEMBER");
			if (!userType.equals(KSPConstants.MKK_CODE)) {
				throw new KSPException(ErrorConstants.M048_errorCode, "Mesajı gönderen kullanıcı MKK kullanıcısı olmalıdır");
			}

			FTPParam newFTPParam = new FTPParam();
			session = HibernateUtil.getSession();

			String ftpParam = inSP.getAsString("FTPPARAM");

			Query<?> query = session.createQuery("select ftp from FTPParam as ftp where ftp.url=:url and ftp.ftpParam=:ftpParam");
			query.setParameter("url", inSP.getAsString("URL"));
			query.setParameter("ftpParam", ftpParam);
			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.PR01_errorCode, "FTP Parametresi tanımlı olmamalıdır.");
			}
			else {
				if (FtpParams.valueOf(ftpParam) != null) {
					newFTPParam.setFtpParam(ftpParam);
					newFTPParam.setUrl(inSP.getAsString("URL"));
					newFTPParam.setUsername(inSP.getAsString("USERNAME"));
					newFTPParam.setDirectory(inSP.getAsString("DIRECTORY"));

					if (inSP.getAsString("ENCRYPTED").equals("1")) {
						newFTPParam.setPassword(CryptUtil.encryptData(inSP.getAsString("PASSWORD")));
						newFTPParam.setEncrypted(KSPConstants.AKTIF);
					}
					else {
						newFTPParam.setPassword(inSP.getAsString("PASSWORD"));
						newFTPParam.setEncrypted(KSPConstants.PASIF);
					}

					newFTPParam.setReTryCount(inSP.get("RETRY_COUNT").toInteger());
					newFTPParam.setConnTimeout(inSP.get("TIMEOUT").toInteger());

					session.save(newFTPParam);
					session.flush();
					session.evict(newFTPParam);
				}
			}
		}
		catch (IllegalArgumentException e) {
			throw new KSPException(ErrorConstants.PR01_errorCode, "FTP Parametresi kodda tanımlı olmalıdır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	/**
	 * Veritabanındaki mevcut parametre bilgilerini günceller.
	 * 
	 * @param
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_COMMON_UPDATE_FTP_PARAM)
	public SP processUpdateFTPParam(SP inSP) throws KSPException {

		Session session = null;
		try {

			session = HibernateUtil.getSession();

			String userType = inSP.getAsString("SENDER_MEMBER");
			if (!userType.equals(KSPConstants.MKK_CODE)) {
				throw new KSPException(ErrorConstants.M048_errorCode, "Mesajı gönderen kullanıcı MKK kullanıcısı olmalıdır");
			}

			FTPParam updateFtpParam;
			Query<?> query = session.createQuery("select ftp from FTPParam as ftp where ftp.objid=:ftpObjid");
			query.setParameter("ftpObjid", inSP.getAsString("OBJID"));
			List ftpList = query.list();
			if (!(ftpList.size() > 0)) {
				throw new KSPException(ErrorConstants.PR01_errorCode, "FTP Parametresi tanımlı olmamalıdır.");
			}
			else {
				String ftpParam = inSP.getAsString("FTPPARAM");
				if (FtpParams.valueOf(ftpParam) != null) {
					updateFtpParam = (FTPParam) ftpList.get(0);

					FTPParam newFTPParam = new FTPParam();

					updateFtpParam.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.saveOrUpdate(updateFtpParam);
					newFTPParam.setFtpParam(ftpParam);
					newFTPParam.setUrl(inSP.getAsString("URL"));
					newFTPParam.setUsername(inSP.getAsString("USERNAME"));
					newFTPParam.setDirectory(inSP.getAsString("DIRECTORY"));

					if (inSP.getAsString("ENCRYPTED").equals("1")) {
						newFTPParam.setPassword(CryptUtil.encryptData(inSP.getAsString("PASSWORD")));
						newFTPParam.setEncrypted(KSPConstants.AKTIF);
					}
					else {
						newFTPParam.setPassword(inSP.getAsString("PASSWORD"));
						newFTPParam.setEncrypted(KSPConstants.PASIF);
					}

					newFTPParam.setReTryCount(inSP.get("RETRY_COUNT").toInteger());
					newFTPParam.setConnTimeout(inSP.get("TIMEOUT").toInteger());

					session.save(newFTPParam);
					session.flush();
					session.evict(newFTPParam);
				}
			}
		}
		catch (IllegalArgumentException e) {
			throw new KSPException(ErrorConstants.PR01_errorCode, "FTP Parametresi kodda tanımlı olmalıdır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * Service: local.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_COMMON_DELETE_FTP_PARAM)
	public SP processDeleteFtpParam(SP inSP) throws KSPException {
		Session session = null;
		try {
			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti silme yetkisi olmalıdır.");
			}

			String userType = inSP.getAsString("SENDER_MEMBER");
			if (!userType.equals(KSPConstants.MKK_CODE)) {
				throw new KSPException(ErrorConstants.M048_errorCode, "Mesajı gönderen kullanıcı MKK kullanıcısı olmalıdır");
			}

			FTPParam delFtpParam;
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ftp from FTPParam as ftp where ftp.objid=:objid");
			query.setParameter("objid", inSP.getAsString("OBJID"));
			List list = query.list();
			if (!(list.size() > 0)) {
				throw new KSPException(ErrorConstants.PR01_errorCode, "FTP Parametresi tanımlı olmamalıdır.");
			}
			else {
				String ftpParam = inSP.getAsString("FTPPARAM");
				if (FtpParams.valueOf(ftpParam) != null) {
					delFtpParam = (FTPParam) list.get(0);
					delFtpParam.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(delFtpParam);
					session.flush();
					session.evict(delFtpParam);
				}
			}
		}
		catch (IllegalArgumentException e) {
			throw new KSPException(ErrorConstants.PR01_errorCode, "FTP Parametresi koddan silinmelidir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SERVICE_COMMON_FTP_PARAM_MODIFICATION_DISPATCHER
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_COMMON_FTP_PARAM_MODIFICATION_DISPATCHER)
	public SP ftpParamClassModificationDispatcher(SP spin) throws KSPException {
		String ModificationType = spin.getAsString("MODIFICATION_TYPE");
		if (ModificationType.equals("CREATE")) {
			spin.setServiceName(MksServiceEnum.MKK_COMMON_ADD_FTP_PARAM);
		}
		else if (ModificationType.equals("UPDATE")) {
			spin.setServiceName(MksServiceEnum.MKK_COMMON_UPDATE_FTP_PARAM);
		}
		else if (ModificationType.equals("DELETE")) {
			spin.setServiceName(MksServiceEnum.MKK_COMMON_DELETE_FTP_PARAM);
		}

		ServiceExecuter.executeInNewTx(spin);

		try {
			if (ModificationType.equals("CREATE"))
				CacheUtil.refreshCache(FTPParam.class);
			else
				CacheUtil.refreshCacheWithClear(FTPParam.class, "");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "FTPParam cache refresh error ! ", e);
		}

		return null;
	}
}