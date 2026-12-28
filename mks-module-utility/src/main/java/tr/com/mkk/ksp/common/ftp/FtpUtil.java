package tr.com.mkk.ksp.common.ftp;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.commons.lang3.StringUtils;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.ChannelSftp.LsEntry;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author vdogan
 *
 *         SFTP helper class
 */

public class FtpUtil {

	/**
	 * Connects to sftp site and returns ChannelSftp object
	 * 
	 * @param urlString
	 * @param user
	 * @param passwd
	 * @return
	 * @throws Exception
	 */

	public static ChannelSftp connect(FTPParam fp) throws Exception {
		Session session = null;
		ChannelSftp sftp = null;
		int i = 1;
		int maxTryCount = fp.getReTryCount();
		String logPrefix = "connect : urlString[ " + fp.getUrl() + " ] user[ " + fp.getUsername() + " ] >> ";
		String innerLogPrefix = "";
		try {
			while (true) {
				try {
					innerLogPrefix = logPrefix + "denemeNo [ " + i + " ] >> ";

					MkkLogger.log(MkkLevel.WARN, innerLogPrefix + " kullanici ile baglanti kurmaya calisiliyor.");
					session = FtpSession.createSession(fp);
					Channel channel = session.openChannel("sftp");
					channel.connect(fp.getConnTimeout());
					sftp = (ChannelSftp) channel;
					break;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + " baglanti basarisiz! Hata : ", e);
					if (i == maxTryCount)
						throw new KSPException(ErrorConstants.FTP5_errorCode, "FTP ye bağlantı sağlanamadı. Hata : " + e.getMessage(), new String[] { e.getMessage() });
					else {
						Thread.sleep(500L);
						i++;
					}
				}
			}

			MkkLogger.log(MkkLevel.WARN, innerLogPrefix + " baglanti basarili");
		}
		catch (Exception e1) {
			MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + " baglanti basarisiz!", e1);
			ExceptionHandler.throwException(e1);
		}

		return sftp;
	}

	/**
	 * disconnects from sftp site
	 */

	private static void disconnect(ChannelSftp sftp) {
		try {
			if (sftp != null) {

				if (sftp.getSession() != null) {
					sftp.getSession().disconnect();
				}
					sftp.disconnect();
			}
		}
		catch (Exception e) {
			sftp = null;
			MkkLogger.log(MkkLevel.ERROR, e);
		}
	}

	/**
	 * get file from SFTP adress
	 * 
	 * @param urlString
	 * @param filePath
	 * @param fileName
	 * @param extension
	 * @param user
	 * @param passwd
	 * @return
	 * @throws KSPException
	 */

	public static File getUniqueFileFromFTP(Enum<FtpParams> ftpServerParam, String fileName, String filePath) throws KSPException {
		return getUniqueFileFromFTP(ftpServerParam, fileName, filePath, true);
	}

	@SuppressWarnings("unchecked")
	public static File getUniqueFileFromFTP(Enum<FtpParams> ftpServerParam, String fileName, String filePath, boolean isBatch) throws KSPException {
		File file = null;
		Vector<ChannelSftp.LsEntry> files = null;
		ChannelSftp sftp = null;
		FileOutputStream fos = null;
		String innerLogPrefix = "";
		String fullFilePath = "";

		try {
			int tryCount = 1;
			FTPParam fp = CacheUtil.getFtpParam(ftpServerParam);
			int maxTryCount = fp.getReTryCount();

			if (filePath == null) 
				fullFilePath = (null != fp.getDirectory() ? fp.getDirectory() : "") + fileName;
			
			else 
				fullFilePath = filePath + fileName;
			

			String logPrefix = "getFileFromFTP : ftpServerParam[ " + ftpServerParam + " ] user[ " + fp.getUsername() + " ] fullFilePath[ " + fullFilePath + " ] ";

			if (StringUtils.isBlank(fileName)) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " >> Dosya ismi bos !");
				throw new KSPException(ErrorConstants.X012_errorCode, "Dosya ismi hatalidir");
			}

			while (true) {
				try {
					innerLogPrefix = logPrefix + "denemeNo [ " + tryCount + " ] >> ";
					
					MkkLogger.log(MkkLevel.WARN, innerLogPrefix + "indirilmek istenmektedir.");

					sftp = connect(fp);

					long fileSizeLimit;
					if (isBatch)
						fileSizeLimit = Long.parseLong(CacheUtil.getGeneralParamByKeyCode("FTP_FILE_MAX_SIZE_LIMIT_BATCH", String.valueOf(50*1024*1024)).getKeyValue());
					else
						fileSizeLimit = Long.parseLong(CacheUtil.getGeneralParamByKeyCode("FTP_FILE_MAX_SIZE_LIMIT", String.valueOf(5*1024*1024)).getKeyValue());

					try {
						files = sftp.ls(fullFilePath);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + " ls yaparken hata alinmistir ! : " + e.getMessage());
						throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadi.");
					}
					
					Enumeration<ChannelSftp.LsEntry> enumFiles = files.elements();
					
					if (!enumFiles.hasMoreElements()) {
						MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + " dosya bulunamadi");
						throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadi.");
					}
					else {
						long fileSize = enumFiles.nextElement().getAttrs().getSize(); // bytes
						
						if (fileSize > fileSizeLimit) {
							MkkLogger.log(MkkLevel.FATAL,
							        "İndirilmek istenen dosyanın boyutu limit aşımındadır." +
							                " Path: " + fullFilePath +
							                " Dosyanın boyutu: " + fileSize + " bytes" +
							                " Limit: " + fileSizeLimit + " bytes");
							throw new KSPException(ErrorConstants.X017_errorCode, "İndirilmek istenen dosyanın boyutu limit aşımındadır.");
						}
					}

					String tmpDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
					file = File.createTempFile(fileName.substring(0, fileName.indexOf(".")), fileName.substring(fileName.indexOf("."), fileName.length()), new File(tmpDir));
					fos = new FileOutputStream(file);
					
					try {
						sftp.get(fullFilePath, fos);
					}
					catch (SftpException ex) {
						MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + " get ederken hata alinmistir ! : " + ex.getMessage());
						throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadi.");
					}

					fos.flush();

					MkkLogger.log(MkkLevel.WARN, innerLogPrefix + "basariyla indirildi.");
					break;
				}
				catch (Exception e) {
					
					KSPException kspEx = new KSPException(e);
					
					if (StringUtils.equals(ErrorConstants.X017_errorCode, kspEx.getCode()) || tryCount == maxTryCount)
						ExceptionHandler.throwException(e);
					
					else {
						MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + "hata alindi ! Hata : " + e.getMessage());
						
						Thread.sleep(500L);
						
						tryCount++;
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			disconnect(sftp);
			
			if (fos != null) {
				try {
					fos.close();
				}
				catch (IOException e) {
					MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + "baglanti kapatilirken hata alindi ! : " + e.getMessage());
				}
			}
		}

		return file;
	}

	@SuppressWarnings("unchecked")
	public static List<String> getFileNameList(Enum<?> ftpParam, String fileNameFilter, String extension) throws KSPException {
		ChannelSftp sftp = null;
		Vector<ChannelSftp.LsEntry> files = null;
		List<String> filePathList = new ArrayList<>();
		try {
			int tryCount = 1;
			FTPParam fp = CacheUtil.getFtpParam(ftpParam);
			int maxTryCount = fp.getReTryCount();
			while (true) {
				try {
					String filePath = null != fp.getDirectory() ? fp.getDirectory() : "";
					String fullFilePathFilter = filePath + fileNameFilter + extension;

					sftp = connect(fp);
					MkkLogger.log(MkkLevel.WARN, "USER : " + fp.getUsername() + " getFileNameList : " + fullFilePathFilter + " sorgulanmak isteniyor. Deneme: " + (tryCount));
					try {
						files = sftp.ls(fullFilePathFilter);
						for (LsEntry entry : files) {
							if (entry.getFilename().indexOf(extension) < 0)
								continue;

							filePathList.add(entry.getFilename());
						}
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.ERROR, null, e);
						throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadi.  Deneme: " + (tryCount));
					}

					break;
				}
				catch (Exception e) {
					if (tryCount == maxTryCount)
						ExceptionHandler.throwException(e);
					else {
						MkkLogger.log(MkkLevel.ERROR, e);
						Thread.sleep(500L);
						tryCount++;
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			disconnect(sftp);
		}

		return filePathList;
	}

	public static void copyTempFileToFTP(Enum<FtpParams> ftpParams, String fileName) throws KSPException {
		copyFileToFTP(ftpParams, null, null, fileName, false);
	}

	public static void copyFileToFTP(Enum<FtpParams> ftpParams, String localFilePath, String remoteFileName, boolean localFileUpload) throws KSPException {
		copyFileToFTP(ftpParams, localFilePath, remoteFileName, null, localFileUpload);
	}

	private static void copyFileToFTP(Enum<FtpParams> ftpParams, String fromFilePathWithName, String remoteFileName, String fileName, boolean localFileUpload) throws KSPException {
		ChannelSftp sftp = null;
		InputStream fileInputStream = null;
		String toFilePath = "";
		String fromFilePath = "";
		String logPrefix = "copyFileToFTP : ftpServerParam[ " + ftpParams.toString() + " ] ";
		String tempFileDir = "";

		try {
			FTPParam remoteFTPServer = CacheUtil.getFtpParam(ftpParams);
			if (remoteFTPServer == null)
				throw new KSPException(ErrorConstants.FTP7_errorCode, "Geçersiz FTPParam !");

			String remoteDirectory = null != remoteFTPServer.getDirectory() ? remoteFTPServer.getDirectory() : "";

			tempFileDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");

			if (StringUtils.isNotBlank(fileName)) {
				fromFilePath = tempFileDir + fileName;
				toFilePath = remoteDirectory + fileName;
			}
			else if (StringUtils.isNotBlank(remoteFileName) && StringUtils.isNotBlank(fromFilePathWithName)) {
				if (!localFileUpload) {
					fromFilePath = fromFilePathWithName;
				}
				else {
					fromFilePath = tempFileDir + fromFilePathWithName;
				}
				toFilePath = remoteDirectory + remoteFileName;
			}
			else {
				MkkLogger.log(MkkLevel.FATAL, logPrefix + "Dosya FTP ye kopyalanamadı !! Parametreler >> "
				        + "fromFilePathWithName[ " + fromFilePathWithName + " ], remoteFileName [ " + remoteFileName + " ], fileName [" + fileName + "]");

				throw new KSPException(ErrorConstants.FTP6_errorCode, "Kopyalanacak dosya isimleri dolu olmalıdır");
			}

			logPrefix += "user[ " + remoteFTPServer.getUsername() + " ] localFilePath[" + fromFilePath + " ] remoteFilePath[ " + toFilePath + " ] >> ";

			// Connect to remote server
			sftp = connect(remoteFTPServer);

			// Create local file
			fileInputStream = new FileInputStream(fromFilePath);

			MkkLogger.log(MkkLevel.INFO, logPrefix + "dosyası yazılmaya başlandı");

			// Upload file
			sftp.put(fileInputStream, toFilePath);

			MkkLogger.log(MkkLevel.INFO, logPrefix + "dosyası yazıldı");
		}
		catch (FileNotFoundException e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + "Dosya bulunamadı");
			throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadı");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + "FTP ye dosya kopyalanırken hata alındı", e);
			throw new KSPException(ErrorConstants.FTP2_errorCode, "FTP ye dosya kopyalanırken hata alındı.");
		}
		finally {
			try {
				if (fileInputStream != null) {
					fileInputStream.close();
				}
				if (StringUtils.isNotBlank(fromFilePath)) {
					FileUtil.fileDeleteOnExit(fromFilePath);
				}
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.ERROR, e);
			}

			try {
				disconnect(sftp);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.ERROR, e);
			}
		}
	}

	/**
	 * Remove file from sftp site
	 * 
	 * @param urlString
	 * @param filePath
	 * @param user
	 * @param passwd
	 * @return
	 * @throws KSPException
	 */

	public static boolean removeFile(Enum<?> ftpServerParam, String fileName) throws KSPException {

		boolean exist = false;
		ChannelSftp sftp = null;

		try {
			FTPParam fp = CacheUtil.getFtpParam(ftpServerParam);
			String removeFileNameWithPath = (null != fp.getDirectory() ? fp.getDirectory() : "") + fileName;
			sftp = connect(fp);
			try {
				sftp.rm(removeFileNameWithPath);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.ERROR, e);
				throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadı");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			disconnect(sftp);
		}
		return exist;
	}

	/**
	 * get files from SFTP adress by filename filter
	 * 
	 * @param urlString
	 * @param filePath
	 * @param fileNameFilter
	 * @param user
	 * @param passwd
	 * @return
	 * @throws KSPException
	 */
	public static HashMap<String, File> getFilesFromFTPWithFilter(Enum<?> ftpParam, String fileNameFilter, String extension) throws KSPException {
		HashMap<String, File> fileMap = null;
		File file = null;
		Vector files;
		ChannelSftp sftp = null;
		String innerLogPrefix = "";
		try {
			FTPParam fp = CacheUtil.getFtpParam(ftpParam);

			int tryCount = 1;
			int maxTryCount = fp.getReTryCount();
			String filePath = null != fp.getDirectory() ? fp.getDirectory() : "";
			String fullFilePathFilter = filePath + fileNameFilter;
			String logPrefix = "getFilesFromFTPWithFilter : ftpServerParam[ " + ftpParam + " ] user[ " + fp.getUsername() + " ] fullFilePath[ " + fullFilePathFilter + " ] ";

			while (true) {
				try {
					innerLogPrefix = logPrefix + "denemeNo [ " + tryCount + " ] >> ";

					MkkLogger.log(MkkLevel.WARN, innerLogPrefix + "indirilmek istenmektedir.");

					sftp = connect(fp);

					try {
						files = sftp.ls(fullFilePathFilter);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + "ls yaparken hata alinmistir ! : " + e.getMessage());
						throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadi");
					}

					Enumeration enumFiles = files.elements();
					
					if (!enumFiles.hasMoreElements()) {
						MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + "dosya bulunamadi");
						throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadi");
					}

					String tmpDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
					String ftpFileName = "";
					String ftpFilePath = "";
					
					fileMap = new HashMap<String, File>();
					
					for (Object tempFile : files) {
						if (tempFile instanceof LsEntry) {
							LsEntry f = (LsEntry) tempFile;
							
							if (f.getAttrs().isDir())
								continue;

							ftpFilePath = filePath.concat(f.getFilename());
							ftpFileName = f.getFilename().toUpperCase();
							
							if (ftpFileName.indexOf(".".concat(extension).toUpperCase()) < 0)
								continue;

							int index = ftpFileName.lastIndexOf('.');
							String prefix = (index == -1) ? ftpFileName : ftpFileName.substring(0, index);
							
							if (prefix.length() < 3) 
								prefix = "tmp" + prefix; // NOI18N
							
							String suffix = (index == -1) ? "" : ftpFileName.substring(index);
							file = File.createTempFile(prefix, suffix, new File(tmpDir));

							try (FileOutputStream fos = new FileOutputStream(file);) {
								
								try {
									sftp.get(ftpFilePath, fos);
								}
								catch (SftpException ex) {
									MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + "get ederken hata alinmistir ! : " + ex.getMessage());
									throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadi");
								}

								fos.flush();
								fileMap.put(ftpFileName, file);
							}
							catch (FileNotFoundException e) {
								MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + "FileNotFoundException !", e);
								throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadi");
							}
							catch (IOException e) {
								MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + "IOException !", e);
								throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadi");
							}
						}
					}

					break;
				}
				catch (Exception e) {
					
					if (tryCount == maxTryCount)
						ExceptionHandler.throwException(e);
					else {
						MkkLogger.log(MkkLevel.ERROR, innerLogPrefix + "hata alindi !", e);
						Thread.sleep(500L);
						tryCount++;
						disconnect(sftp);
					}

				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			disconnect(sftp);
		}

		return fileMap;
	}

	public static File getMultipleFilesFromFTP(Enum<?> ftpServerParam, List<String> fileNameList, String uniqueZipFileName) throws KSPException {
		if (fileNameList == null || fileNameList.size() == 0)
			throw new KSPException(ErrorConstants.X012_errorCode, "Dosya ismi hatalidir");

		int maxFileCount = Integer.parseInt(CacheUtil.getGeneralParamValue("FTPUTIL_MAX_FILE_COUNT_FOR_ZIP", "250"));
		if (fileNameList.size() > maxFileCount)
			throw new KSPException(ErrorConstants.X016_errorCode, "Tek seferde 250 dosya indirebilirsiniz.", new String[] { String.valueOf(maxFileCount) });

		String logPrefix = "";
		ChannelSftp sftp = null;
		ZipEntry zipEntry = null;

		FTPParam fp = CacheUtil.getFtpParam(ftpServerParam);
		String fullDirectory = (null != fp.getDirectory() ? fp.getDirectory() : "");

		String tempDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
		File zipFile = new File(tempDir + uniqueZipFileName);

		try (ZipOutputStream targetStream = new ZipOutputStream(new FileOutputStream(zipFile))) {

			targetStream.setMethod(ZipOutputStream.DEFLATED);

			// Connect to FTP
			sftp = connect(fp);

			for (String fileName : fileNameList) {
				try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream(); BufferedOutputStream buffOutputStream = new BufferedOutputStream(outputStream);) {
					logPrefix = "getFilesFromFTP ftpServerParam[ " + ftpServerParam + " ] fileName[ " + fileName + " ] >> ";

					sftp.get(fullDirectory.concat(fileName), buffOutputStream);

					MkkLogger.log(MkkLevel.WARN, logPrefix + "basariyla indirildi.");

					buffOutputStream.flush();

					zipEntry = new ZipEntry(fileName);
					targetStream.putNextEntry(zipEntry);
					targetStream.write(outputStream.toByteArray());
					targetStream.flush();

					MkkLogger.log(MkkLevel.WARN, logPrefix + "zip eklendi.");
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.ERROR, logPrefix + " indirilirken hata alinmistir ! : " + ex.getMessage());
				}
			}

			targetStream.finish();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			disconnect(sftp);
		}

		return zipFile;
	}

	@SuppressWarnings("unchecked")
	public static Map<String, MKKDateTime> getFileNameAndCreationDateFromFtp(Enum<FtpParams> ftpParam, String fileNameFilter) throws KSPException {
		ChannelSftp sftp = null;
		Vector<ChannelSftp.LsEntry> files = null;
		Map<String, MKKDateTime> fileMap = new HashMap<>();

		FTPParam fp = CacheUtil.getFtpParam(ftpParam);
		String directoryPath = null != fp.getDirectory() ? fp.getDirectory() : "";
		String fullFilePathFilter = directoryPath + fileNameFilter;
		String logPrefix = "getFileNameAndCreationDateFromFtp : ftpParam[ " + ftpParam + " ] fileNameFilter[ " + fileNameFilter + " ] >> ";
		try {
			sftp = connect(fp);

			MkkLogger.log(MkkLevel.INFO, logPrefix + "basladi");
			files = sftp.ls(fullFilePathFilter);
			for (ChannelSftp.LsEntry entry : files) {
				fileMap.put(entry.getFilename(), getMKKDateTimeFromInt(entry.getAttrs().getMTime()));
			}

			MkkLogger.log(MkkLevel.INFO, logPrefix + fileMap.size() + " adet dosya bulundu");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + "hata alindi !! Hata : " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {
			disconnect(sftp);
		}

		return fileMap;
	}
	
	
	private static MKKDateTime getMKKDateTimeFromInt(int time) {
		return new MKKDateTime(new Date(time * 1000L));
	}

}