package tr.com.mkk.ksp.management.presentation.aurora;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.management.orm.QueryDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class QueryRunAU extends AuroraScreenUI {

	// MKK_MANAGEMENT_GET_QUERY_RUN_INFO
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_QUERY_RUN_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_QUERY_RUN_INFO)
 public static CSBag getQueryRunLog(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String sql = "";

		try {
			sql = "   select  /*+ index (queryrunlo0_ I_QUERYRUNLOGS_QUERYDEFOID)*/ queryrunlo0_.Mbr_Usercode_Oid as Mbr_Usercode_Oid, to_char(queryrunlo0_.Run_Date, 'yyyymmdd') as Run_Date, to_char(queryrunlo0_.Run_Date, 'HH24MISS') as Run_Time "
					+ " from Query_Run_Logs queryrunlo0_ "
					+ "where queryrunlo0_.query_Def_Oid = ? order by queryrunlo0_.run_Date desc ";

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, inBag.get("QUERY_DEF_OID").toString());
			pstmt.setMaxRows(1);

			result = pstmt.executeQuery();
			if (result.next()) {
				SP user = ManagementUtil.getDefinedUser(result.getString("Mbr_Usercode_Oid"));
				outBag.put("QUERY_RUN_DATE", result.getString("Run_Date"));
				outBag.put("QUERY_RUN_TIME", result.getString("Run_Time"));
				if (user != null) {
					outBag.put("QUERY_RUN_USER", user.getAsString("USERCODE") + " " + user.getAsString("FIRST_NAME") + " " + user.getAsString("LAST_NAME"));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return outBag;
	}

	// MKK_MANAGEMENT_QUERY_POPUP
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_QUERY_POPUP, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_QUERY_POPUP)
	public static CSBag queryPopup(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		int succedd = 0;
		try {
			session = HibernateUtil.getSession();
			Query<QueryDef> query = session.createQuery("select qd from QueryDef qd where qd.objid = :queryDefOid ");
			query.setParameter("queryDefOid", inBag.get("QUERY_DEF_OID").toString());
			List<QueryDef> list = query.list();
			if (!list.isEmpty()) {
				QueryDef qd = list.get(0);
				outBag.put("QUERY_SQL", StringUtils.substring(HibernateUtil.clobToString(qd.getSqlQuery()), 0,
						Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(ManagementConstants.QUERY_DEF_LENGTH_TRIM_PARAM, "30").getKeyValue())));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			MkkLogger.log(MkkLevel.WARN, "Clob sahası okuma başarı durumu:" + succedd);
		}

		return outBag;
	}

	// MKK_MANAGEMENT_QUERY_RUN_PROCESS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_QUERY_RUN_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			SP message = createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.QUERY_DEF_RUN_PURPOSE);

			SP temp = new SP();
			temp.putAll(message);
			temp.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			if (inBag.existsBagKey("QUERY_DEF_OID"))
				temp.put("QUERY_DEF_OID", inBag.get("QUERY_DEF_OID").toString());

			temp.setServiceName(MksServiceEnum.MANAGEMENT_QUERY_RUN);
			temp = ServiceExecuter.execute(temp);
			CSBag bag = SPUtil.copySPIntoCSBag(temp);
			CSSession.getSession().setSessionParameter("TransferBag", bag);
			int recordCount = bag.getSize("RESULT_TABLE");
			int pageCount = 0;
			if (recordCount <= KSPConstants.pageSize) {
				pageCount = 1;
			}
			else {
				// https://stackoverflow.com/questions/17944/how-to-round-up-the-result-of-integer-division
				pageCount = ((recordCount + KSPConstants.pageSize - 1) / KSPConstants.pageSize);
			}

			outBag.put("ALL", pageCount);
			outBag.put("PAGE", 1);
			String screenMessage = "";
			if (bag.get("IS_LIMIT").toBoolean())
				screenMessage = "Mesajınız " + message.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.\r\n" +
						"Sorgu Sonucu 500 kaydı geçtiğinden tabloda yalnız 500 kayıt gösterilmektedir.\r\n" +
						"Kaytların tamamına dosyayı indirerek ulaşabilirsiniz. ";
			else if (bag.get("FILE_PATH").toString().equals("XXX"))
				screenMessage = "Mesajınız " + message.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.\r\n" +
						"Çalışan sql sonucu dosyaya yazıldı fakat upload edilirken hata alındı. ";
			else
				screenMessage = "Mesajınız " + message.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.\r\n" +
						"Sorgu başarılı şekilde gerçekleştirilmiştir.";

			outBag.put("FILE_NAME", bag.get("FILE_NAME").toString());
			outBag.put("FILE_PATH", bag.get("FILE_PATH").toString());

			createScreenMessage(outBag, screenMessage);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MANAGEMENT_GET_QUERY_RESULT_PAGE
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_QUERY_RESULT_PAGE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_QUERY_RESULT_PAGE)
 public static CSBag getListPage(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		outBag.impose(CSSession.getSession().getSessionParameter("TransferBag").toString().toCharArray());

		int current = inBag.get("PAGE").toInteger();
		int pages = inBag.get("ALL").toInteger();
		CSBag bag = new CSBag();

		int pageInc = 0;
		int returnPage = 0;
		String pageType = inBag.get("PAGE_TYPE").toString();
		if ("FIRST".equals(pageType)) {
			pageInc = 0;
			returnPage = 1;
		}
		else if ("LAST".equals(pageType)) {
			pageInc = (pages - 1) * KSPConstants.pageSize;
			returnPage = pages;
		}
		else if ("NEXT".equals(pageType)) {
			pageInc = current * KSPConstants.pageSize;
			returnPage = current + 1;
		}
		else if ("PREV".equals(pageType)) {
			pageInc = (current - 2) * KSPConstants.pageSize;
			returnPage = current - 1;
		}

		int columnCount = outBag.get("RESULT_COLUMN_COUNT").toInteger();
		for (int l = 0; l < columnCount; l++) {
			bag.put("RESULT_TABLE", 0, "COL_" + l, outBag.get("RESULT_TABLE", 0, "COL_" + l).toString());
		}
		for (int i = 1; i < KSPConstants.pageSize + 1 && i + pageInc < outBag.getSize("RESULT_TABLE"); i++) {
			for (int l = 0; l < columnCount; l++) {
				bag.put("RESULT_TABLE", i, "COL_" + l, outBag.get("RESULT_TABLE", i + pageInc, "COL_" + l).toString());
			}
		}

		bag.put("PAGE", returnPage);
		bag.put("ALL", pages);

		return bag;
	}

	// MKK_MANAGEMENT_DOWNLOAD_QUERY_RESULT
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_DOWNLOAD_QUERY_RESULT, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_DOWNLOAD_QUERY_RESULT)
 public static CSBag downloadFile(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		String fileName = "";
		File f = null;
		try {
			String content = "";
			fileName = inBag.get("FILE_NAME").toString();
			String repDir = inBag.get("FILE_PATH").toString();
			f = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_WEB_FILESERVER, fileName, repDir, false);
			content = Base64Util.getBase64Encoder(FileUtil.convertFiletoByteArray(f));
			outBag.put("CONTENT", content);
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			try {
				if (f != null)
					f.deleteOnExit();
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
		}

		return outBag;
	}

	// MKK_MANAGEMENT_GET_QUERY_DEFINITION_LIST
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_QUERY_DEFINITION_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_QUERY_DEFINITION_LIST)
	public static CSBag getQueryDefList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String sqlRef = null;
			if (inBag.existsBagKey("SQL_REF"))
				sqlRef = inBag.get("SQL_REF").toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select queryDef from QueryDef queryDef where queryDef.sqlStat = 'A' and queryDef.opStat = 'ON'";
			if (StringUtils.isNotEmpty(sqlRef))
				queryStr += " and queryDef.sqlRef like :sqlRef";

			queryStr += " order by queryDef.sqlRef";

			Query<QueryDef> query = session.createQuery(queryStr);

			if (StringUtils.isNotEmpty(sqlRef))
				query.setParameter("sqlRef", "%" + sqlRef + "%");

			List<QueryDef> queryList = query.list();
			if (!queryList.isEmpty()) {
				int i = 0;
				for (QueryDef queryDef : queryList) {
					outBag.put("QUERY_DEF", i, "QUERY_REF", queryDef.getSqlRef());
					outBag.put("QUERY_DEF", i, "QUERY_NAME", queryDef.getSqlName());
					outBag.put("QUERY_DEF", i, "QUERY_DEF_OID", queryDef.getObjid());
					outBag.put("QUERY_DEF", i, "EXPECTED_RESULT", queryDef.getExpectedResult());
					outBag.put("QUERY_DEF", i, "QUERY_SQL", 						
							StringUtils.substring(HibernateUtil.clobToString(queryDef.getSqlQuery()), 0,
									Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(ManagementConstants.QUERY_DEF_LENGTH_TRIM_PARAM, "30").getKeyValue())));
					i++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}