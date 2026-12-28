package tr.com.mkk.ksp.management;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Iterator;

import org.apache.commons.io.IOUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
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
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.management.orm.QueryDef;
import tr.com.mkk.ksp.management.orm.QueryRunLog;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Management)
public class QueryRun {

	@SuppressWarnings({ "unchecked", "deprecation" })
	@MksService(serviceName = MksServiceEnum.MANAGEMENT_QUERY_RUN)
	public SP queryRunProcess(SP spin) throws KSPException {
		SP spout = new SP();
		Iterator<QueryDef> it = null;

		String objid = spin.existsKey("QUERY_DEF_OID") ? spin.getAsString("QUERY_DEF_OID") : "";

		SP privilage = new SP();
		privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		privilage.put("USER_CODE", spin.getAsString("SENDER"));
		privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
		privilage.put("MSG_TYPE", spin.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", spin.getAsString("PURPOSE"));
		privilage = ServiceExecuter.executeInNewTx(privilage);
		if (privilage.isEmpty()) {
			throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti giriş yetkisi olmalıdır.");
		}

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		BufferedWriter out = null;
		FTPParam fp = CacheUtil.getFtpParam(FtpParams.FTP_HOST_WEB_FILESERVER);
		String reportDirectoryPath = null;
		String tempDir = null;
		try {
			reportDirectoryPath = fp.getDirectory();
			tempDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
		}
		catch (Exception e) {
			reportDirectoryPath = KSPConstants.REPORT_DIRECTORY;
		}

		try {
			Session session = HibernateUtil.getSession();

			Query<QueryDef> query = session.createQuery("select qd from QueryDef qd where qd.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.MN13_errorCode, "Çalıştırılacak Sorgu Referansı seçilmiş olmalıdır.");
			else {
				QueryDef qd = it.next();

				SP user = ManagementUtil.getDefinedUserOid(spin.getAsString("SENDER"));
				if (!user.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI))
					throw new KSPException(ErrorConstants.YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır.");
				if (!qd.getOpStat().equals("ON") || !qd.getSqlStat().equals("A"))
					throw new KSPException(ErrorConstants.MN14_errorCode, "Çalıştırılacak sorgu, Onaylı ve Aktif olmalıdır.");

				conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
				pstmt = conn.prepareStatement(HibernateUtil.clobToString(qd.getSqlQuery()));
				result = pstmt.executeQuery();

				int rowCounter = 0;
				int columnCount = result.getMetaData().getColumnCount();
				spout.put("RESULT_COLUMN_COUNT", columnCount);
				SP temp = new SP();
				StringBuilder sbTitle = new StringBuilder();
				String title;
				for (int i = 0; i < result.getMetaData().getColumnCount(); i++) {
					spout.put("RESULT_TABLE", 0, "COL_" + i, result.getMetaData().getColumnLabel(i + 1) == null
					        ? result.getMetaData().getColumnName(i + 1)
					        : result.getMetaData().getColumnLabel(i + 1));
					sbTitle.append((result.getMetaData().getColumnLabel(i + 1) == null ? result.getMetaData().getColumnName(i + 1)
					        : result.getMetaData().getColumnLabel(i + 1))).append(";");
				}

				title = sbTitle.toString().substring(0, sbTitle.length() - 1);
				while (result.next()) {
					for (int i = 0; i < result.getMetaData().getColumnCount(); i++) {
						temp.put("RESULT_TABLE", rowCounter, "COL_" + i, result.getString(i + 1) == null ? "" : result.getString(i + 1));
					}
					rowCounter++;
				} // end of for

				int count = 0;

				String reportName = qd.getSqlRef() + "_" + new MKKDateTime(true).toDateString() + "_" + user.getAsString("USERCODE");

				out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(tempDir + reportName + ".csv"), StandardCharsets.UTF_8));

				out.write(title + "\r\n");

				StringBuilder strBuilder = new StringBuilder();
				for (int k = 0; k < temp.getSize("RESULT_TABLE"); k++) {
					strBuilder.setLength(0);
					for (int l = 0; l < columnCount; l++) {
						strBuilder.append(temp.getAsString("RESULT_TABLE", count, "COL_" + l) + ";");
					}
					count++;
					out.write(strBuilder.toString().substring(0, strBuilder.length() - 1) + "\r\n");
				}
				out.flush();
				out.close();

				count = 0;
				for (int k = 0; k < temp.getSize("RESULT_TABLE"); k++) {
					if (count > 500)
						break;
					for (int l = 0; l < columnCount; l++) {
						spout.put("RESULT_TABLE", count + 1, "COL_" + l, temp.getAsString("RESULT_TABLE", count, "COL_" + l));
					}
					count++;
				}

				boolean isLimit = false;
				if (rowCounter > 500) {
					isLimit = true;
				}
				spout.put("IS_LIMIT", isLimit);

				QueryRunLog qrl = new QueryRunLog();
				qrl.setFilePath(reportDirectoryPath + reportName + ".csv");
				qrl.setQueryDefOid(qd.getObjid());
				qrl.setRunDate(new MKKDateTime().getDateTime());
				qrl.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				qrl.setMbrUsercodeOid(user.getAsString("USER_OID"));
				qrl.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(qrl);
				session.flush();

				spout.putAll(getFilePathAndFileName(reportName, reportDirectoryPath));

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(conn, pstmt, result);
			HibernateUtil.closeIterator(it);
			IOUtils.closeQuietly(out);
		}
		return spout;
	}

	public SP getFilePathAndFileName(String reportName, String reportDirectoryPath) {
		SP spOut = new SP();
		try {
			FtpUtil.copyFileToFTP(FtpParams.FTP_HOST_WEB_FILESERVER, reportName + ".csv", reportName + ".csv", true);
			spOut.put("FILE_PATH", reportDirectoryPath);
			spOut.put("FILE_NAME", reportName + ".csv");
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, "Calistirilan sql sonucu dosyaya yazildi upload edilemedi : ", ex);
			spOut.put("FILE_PATH", "XXX");
			spOut.put("FILE_NAME", reportName + ".csv");
		}
		return spOut;
	}
}