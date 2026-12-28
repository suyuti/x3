package tr.com.mkk.ksp.common.ftp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.spi.FileTypeDetector;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.commons.lang3.StringUtils;
import org.apache.tika.Tika;
import org.apache.tika.mime.MimeTypes;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class FileUtil {

	private FileUtil() {
		super();
	}

	public static void writeTextToFile(String fileName, String fileText, String title) throws KSPException {

		String tempDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
		String filePath = tempDir + fileName;

		try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(filePath), KSPConstants.ENCODING_ISO_8859_9))) {
			if (StringUtils.isNotBlank(title)) {
				bw.write(title + Tools.LF);
			}
			bw.write(fileText);
			bw.flush();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, null, e);
			throw new KSPException(e);
		}
	}

	public static void fileDeleteOnExit(String fileDeletePath) {
		try {
			if (StringUtils.isNotEmpty(fileDeletePath)) {
				File file = new File(fileDeletePath);
				file.deleteOnExit();
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.INFO, e);
		}
	}

	public static void zipFile(String fileName, String zipFileName, boolean hasTitle, String title, StringBuilder strBuf) {

		String tempDir = null;
		FileOutputStream fos = null;
		ZipEntry theEntry = null;
		try (ZipOutputStream targetStream = new ZipOutputStream(new FileOutputStream(zipFileName))) {
			targetStream.setMethod(ZipOutputStream.DEFLATED);
			theEntry = new ZipEntry(fileName);
			targetStream.putNextEntry(theEntry);

			if (hasTitle) {
				byte bBaslik[] = title.getBytes(KSPConstants.ENCODING_ISO_8859_9);
				targetStream.write(bBaslik);
			}

			byte b[] = strBuf.toString().getBytes(KSPConstants.ENCODING_ISO_8859_9);
			targetStream.write(b);
			targetStream.flush();

			tempDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
			fos = new FileOutputStream(tempDir + fileName);
			fos.write(b);
			fos.flush();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, null, e);
		}
		finally {
			try {
				if (null != fos) {
					fos.close();
				}
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
		}
	}

	public static String decompress(String str, String encoding) throws IOException {
		if (str == null || str.length() == 0) {
			return str;
		}

		GZIPInputStream gis = new GZIPInputStream(new ByteArrayInputStream(str.getBytes(encoding)));
		BufferedReader bf = new BufferedReader(new InputStreamReader(gis, StandardCharsets.UTF_8));
		StringBuilder buf = new StringBuilder();
		String line;
		while ((line = bf.readLine()) != null) {
			buf.append(line);
		}

		return buf.toString();
	}

	public static byte[] convertFiletoByteArray(File file) throws KSPException {
		byte[] b = null;
		try (DataInputStream dis = new DataInputStream(new FileInputStream(file))) {
			b = new byte[dis.available()];
			int i = 0;
			while (dis.available() != 0) {
				b[i] = dis.readByte();
				i++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return b;
	}

	public static String readTextFile(File file, String encoding) throws KSPException {
		// Platform independent line separator
		String lineSeparator = System.getProperty("line.separator");

		try (InputStream is = new FileInputStream(file); BufferedReader rd = new BufferedReader(new InputStreamReader(is, encoding))) {
			// Get the response
			StringBuilder buf = new StringBuilder();
			String line = null;
			line = rd.readLine();
			if (null != line) {
				buf.append(line);
				while ((line = rd.readLine()) != null) {
					buf.append(lineSeparator);
					buf.append(line);
				}
			}

			return buf.toString();
		}
		catch (IOException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(e);
		}
	}

	public static void deleteFile(File file) {
			if (file == null)
				return;

			if (file.isDirectory()) {
				File[] files = file.listFiles();
				if (files == null || files.length == 0) {
					delete(file);
				}
				else {
					for (File tempFile : files) {
						delete(tempFile);
					}
					files = file.listFiles();
					if (files == null || files.length == 0)
						delete(file);
				}
			}
			else
				delete(file);

	}
	
	public static void delete(File file) {
		try {
			  Files.delete(file.toPath());
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "[" + file.getAbsolutePath() + "] dosya silinememiştir!", null);
		}
	}

	public static void close(Closeable closable) {
		if (closable != null) {
			try {
				closable.close();
			}
			catch (IOException e) {
				MkkLogger.log(MkkLevel.WARN, "Error occured when closing object !", e);
			}
		}
	}

	public static void addFolderToZip(String path, String srcFolder, ZipOutputStream zip) throws IOException {
		File folder = new File(srcFolder);
		String[] folderContent = folder.list();
		if (folderContent == null || folderContent.length == 0) {
			addFileToZipFile(path, srcFolder, zip, true);
		}
		else {
			for (String fileName : folderContent) {
				if (path.equals("")) {
					addFileToZipFile(folder.getName(), srcFolder + "/" + fileName, zip, false);
				}
				else {
					addFileToZipFile(path + "/" + folder.getName(), srcFolder + "/" + fileName, zip, false);
				}
			}
		}
	}

	public static void addFileToZipFile(String path, String srcFile, ZipOutputStream zip, boolean flag) throws IOException {
		try (FileInputStream in = new FileInputStream(srcFile)) {
			File folder = new File(srcFile);
			if (flag) {
				zip.putNextEntry(new ZipEntry(path + "/" + folder.getName() + "/"));
			}
			else {
				if (folder.isDirectory()) {
					addFolderToZip(path, srcFile, zip);
				}
				else {
					byte[] buf = new byte[1024];
					int len;
					zip.putNextEntry(new ZipEntry(path + "/" + folder.getName()));
					while ((len = in.read(buf)) > 0) {
						zip.write(buf, 0, len);
					}
				}
			}
		}
	}

	public static class FileType extends FileTypeDetector {
		private final Tika tika = new Tika();

		public FileType() {
			super();
		}

		@Override
		public String probeContentType(Path path) throws IOException {
			String fileNameDetect = tika.detect(path.toString());

			if (!fileNameDetect.equals(MimeTypes.OCTET_STREAM)) {
				return fileNameDetect;
			}

			String fileContentDetect = tika.detect(path.toFile());

			if (!fileContentDetect.equals(MimeTypes.OCTET_STREAM)) {
				return fileContentDetect;
			}

			return null;
		}

	}

	public static File createTempFolder(String folderName) {
		String tempDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
		String folderPath = tempDir + folderName;

		File folder = new File(folderPath);
		folder.mkdir();
		
		return folder;
	}
	
	public static Path writeByteArrayToFile(Path filePath, byte[] fileContent) throws IOException {
		return Files.write(filePath, fileContent);
	}
	
	public static byte[] addFolderToZip(File sourceFolder) throws IOException {
		File[] fileList = sourceFolder.listFiles();
		
		byte[] buffer = new byte[1024];
		try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
			try (ZipOutputStream zipOut = new ZipOutputStream(baos)) {
				for (File file : fileList) {
					try (FileInputStream fis = new FileInputStream(file);) {
						zipOut.putNextEntry(new ZipEntry(file.getName()));

						while (fis.read(buffer) > 0)
							zipOut.write(buffer, 0, buffer.length);

						zipOut.closeEntry();
					}
				}
			}
			
			return baos.toByteArray();
		}
	}
}