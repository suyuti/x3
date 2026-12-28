/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author mdemir
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class ReportDefAU extends AuroraScreenUI {

	private static final String MSG_PURPOSE_UPDATE = "REP_UPDATE_REPORT_DEF";
	private static final String MSG_PURPOSE_ADD = "REP_ADD_REPORT_DEF";
	private static final String MSG_PURPOSE_DELETE = "REP_DELETE_REPORT_DEF";

	/**
	 * ReportDefinition tablosundaki rapor tanımlamalarını döndürür
	 * 
	 * @param inBag serviceName: MKK_COMMON_GET_REPORT_DEFINITIONS
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_REPORT_DEFINITIONS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_REPORT_DEFINITIONS)
	public static CSBag getReportDefinitions(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			Query<ReportDefinition> query = session.createQuery("select rd from ReportDefinition rd order by rd.reportName ");
			List<ReportDefinition> reportDefList = query.list();

			int i = 0;
			for (ReportDefinition reportDefinition : reportDefList) {
				outBag.put("REPORT_DEF_LIST", i, "OBJID", reportDefinition.getObjid());
				outBag.put("REPORT_DEF_LIST", i, "REPORT_NAME", reportDefinition.getReportName());
				outBag.put("REPORT_DEF_LIST", i, "REPORT_DESC", reportDefinition.getReportDesc());
				outBag.put("REPORT_DEF_LIST", i, "REPORT_CLASS", reportDefinition.getReportClass());
				outBag.put("REPORT_DEF_LIST", i, "MSG_TYPE_CODE", reportDefinition.getReportMsgTypeCode().getMsgType());
				outBag.put("REPORT_DEF_LIST", i, "FILE_NAME", reportDefinition.getFileName());
				outBag.put("REPORT_DEF_LIST", i, "DATA_SOURCE", reportDefinition.getDataSource());
				outBag.put("REPORT_DEF_LIST", i, "ZIP_DATA_SOURCE", reportDefinition.getZipDataSource());
				outBag.put("REPORT_DEF_LIST", i, "FILE_EXT", reportDefinition.getFileExt());
				outBag.put("REPORT_DEF_LIST", i, "ZIP_FILE_EXT", reportDefinition.getZipFileExt());
				outBag.put("REPORT_DEF_LIST", i, "MAX_ZIP_ROWS", reportDefinition.getMaxZipRows());
				outBag.put("REPORT_DEF_LIST", i, "MAX_SCREEN_ROWS", reportDefinition.getMaxScreenRows());
				outBag.put("REPORT_DEF_LIST", i, "RP_DURATION", reportDefinition.getRepExpectedDuration() == null ? "" : reportDefinition.getRepExpectedDuration().toString());
				outBag.put("REPORT_DEF_LIST", i, "ZIP_DURATION", reportDefinition.getZipExpectedDuration() == null ? "" : reportDefinition.getZipExpectedDuration().toString());
				outBag.put("REPORT_DEF_LIST", i, "SQL_HINT", reportDefinition.getSqlHint());
				outBag.put("REPORT_DEF_LIST", i, "REPORT_TYPE", reportDefinition.getReportType());
				outBag.put("REPORT_DEF_LIST", i, "FILE_TRANSFER", null != reportDefinition.getFtpParam() ? true : false);
				outBag.put("REPORT_DEF_LIST", i, "FTP_PARAM_OID", reportDefinition.getFtpParam());
				outBag.put("REPORT_DEF_LIST", i, "MKS_SERVICE_OID", reportDefinition.getCustomService());
				outBag.put("REPORT_DEF_LIST", i, "MKS_SERVICE_NAME", null != reportDefinition.getCustomService() ? reportDefinition.getCustomService() : "");
				outBag.put("REPORT_DEF_LIST", i, "MSG_FUNCTION", reportDefinition.getReportMsgFunction() != null ? reportDefinition.getReportMsgFunction().getMsgFunction() : "");
				outBag.put("REPORT_DEF_LIST", i, "CAN_POSTDATE", reportDefinition.canPostDate());
				outBag.put("REPORT_DEF_LIST", i, "REPORT_FOOTER", reportDefinition.getReportFooter());
				outBag.put("REPORT_DEF_LIST", i, "DATA_SOURCE_SERVICE", null != reportDefinition.getDataSourceService() ? reportDefinition.getDataSourceService() : "");
				outBag.put("REPORT_DEF_LIST", i, "DATA_SOURCE_SERVICE_OID", reportDefinition.getCustomService());
				outBag.put("REPORT_DEF_LIST", i, "MAX_ZIP_QUERY_SIZE", reportDefinition.getMaxZipQuerySize());

				i++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * FTPParam tablosundaki bağlantı bilgilerini döner.
	 * 
	 * @param inBag serviceName: MKK_COMMON_GET_REPORT_FTP_PARAMS
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_REPORT_FTP_PARAMS)
	public static CSBag getReportFTPParams(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			Query<FTPParam> query = session.createQuery("select fp from FTPParam fp order by fp.url desc ");
			List<FTPParam> list = query.list();
			FTPParam ftpParam;
			for (int i = 0; i < list.size(); i++) {
				ftpParam = list.get(i);
				if (inBag.existsBagKey("FTP_OID"))
					if (StringUtils.isNotEmpty(inBag.get("FTP_OID").toString()) && StringUtils.equals(ftpParam.getObjid(), inBag.get("FTP_OID").toString()))
						outBag.put("INDEX_FTP", i);

				outBag.put("LIST", i, "OBJID", ftpParam.getObjid());
				outBag.put("LIST", i, "URL", ftpParam.getUrl());
				outBag.put("LIST", i, "DIRECTORY", null != ftpParam.getDirectory() ? ftpParam.getDirectory() : "");
				outBag.put("LIST", i, "USER", ftpParam.getUsername());
				outBag.put("LIST", i, "PASSWORD", ftpParam.getPassword());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * ReportDefinition tablosundaki rapor tanımlamasını günceller
	 * 
	 * @param inBag serviceName: MKK_COMMON_UPDATE_REPORT_DEFINITION
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_UPDATE_REPORT_DEFINITION)
	public static CSBag updateReportDefinition(CSBag inBag) throws CSException {

		SP spUpdate = new SP();
		CSBag outBag = new CSBag();

		try {
			spUpdate.impose(inBag.expose());

			// Oncelikle mesaj alinma islemi yapilir
			SP spMessOut = null;
			try {
				spMessOut = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_UPDATE);
				spMessOut.put("ORDER_INDEX", 0);

				spUpdate.putAll(spMessOut);
			}
			catch (KSPException e) {
				ExceptionHandler.throwCSException(e);
			}

			// İlgili alan kontrolleri yapılır
			validateCSBag(inBag);

			spUpdate.setServiceName(MksServiceEnum.COMMON_UPDATE_REPORT_DEFINITION);
			ServiceExecuter.execute(spUpdate);

			// Hatasız çalıştığı için ekrana mesaj gönderilir.
			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * ReportDefinition tablosuna rapor tanımlaması ekler
	 * 
	 * @param inBag input: - serviceName: MKK_COMMON_ADD_REPORT_DEFINITION
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_ADD_REPORT_DEFINITION)
	public static CSBag addReportDefinition(CSBag inBag) throws CSException {

		SP spAdd = new SP();
		CSBag outBag = new CSBag();

		try {
			spAdd.impose(inBag.expose());

			// Oncelikle mesaj alinma islemi yapilir
			SP spMessOut = null;
			try {
				spMessOut = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_ADD);
				spMessOut.put("ORDER_INDEX", 0);

				spAdd.putAll(spMessOut);

			}
			catch (KSPException e) {
				ExceptionHandler.throwCSException(e);
			}

			// İlgili alan kontrolleri yapılır
			validateCSBag(inBag);

			spAdd.setServiceName(MksServiceEnum.COMMON_ADD_REPORT_DEFINITION);
			ServiceExecuter.execute(spAdd);

			// Hatasız çalıştığı için ekrana mesaj gönderilir.
			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * ReportDefinition tablosundaki rapor tanımlamasını siler.
	 * 
	 * @param inBag input: - serviceName: MKK_COMMON_DELETE_REPORT_DEFINITION
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_DELETE_REPORT_DEFINITION)
	public static CSBag deleteReportDefinition(CSBag inBag) throws CSException {

		SP spUpdate = new SP();
		CSBag outBag = new CSBag();

		try {
			spUpdate.impose(inBag.expose());

			// Oncelikle mesaj alinma islemi yapilir
			SP spMessOut = null;
			try {
				spMessOut = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_DELETE);
				spMessOut.put("ORDER_INDEX", 0);

				spUpdate.putAll(spMessOut);
			}
			catch (KSPException e) {
				ExceptionHandler.throwCSException(e);
			}

			spUpdate.setServiceName(MksServiceEnum.COMMON_DELETE_REPORT_DEFINITION);
			ServiceExecuter.execute(spUpdate);

			// Hatasız çalıştığı için ekrana mesaj gönderilir.
			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static CSBag getReportDsxmlFromDB() throws CSException {
		CSBag outBag = new CSBag();
		Statement stm = null;
		ResultSet result = null;
		Connection conn = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stm = conn.createStatement();
			result = stm.executeQuery("select rp.report_name report_name, nvl(rp.report_dsxml,'0') report_dsxml from report_definitions rp where rp.record_status = 'A' ");
			int i = 0;
			while (result.next()) {
				outBag.put("CORE_DATA", i, "CODE", result.getString("report_name"));
				outBag.put("CORE_DATA", i, "NAME", result.getString("report_dsxml"));
				i++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.closeAll(conn, stm, result);
		}
		
		return outBag;
	}

	private static void validateCSBag(CSBag inBag) throws CSException {
		if (inBag.existsBagKey("MSG_TYPE_CODE") && (null == inBag.get("MSG_TYPE_CODE") || "".equals(inBag.get("MSG_TYPE_CODE").toString())))
			ExceptionHandler.throwCSException("Mesaj Kodu alanı boş girilemez");
		if (inBag.existsBagKey("MSG_FUNCTION") && (null == inBag.get("MSG_FUNCTION") || "".equals(inBag.get("MSG_FUNCTION").toString())))
			ExceptionHandler.throwCSException("Mesaj İşlevi alanı boş girilemez");
		if (inBag.existsBagKey("REPORT_NAME") && (null == inBag.get("REPORT_NAME") || "".equals(inBag.get("REPORT_NAME").toString())))
			ExceptionHandler.throwCSException("Rapor Adı alanı boş girilemez");
		if (inBag.existsBagKey("REPORT_DESC") && (null == inBag.get("REPORT_DESC") || "".equals(inBag.get("REPORT_DESC").toString())))
			ExceptionHandler.throwCSException("Açıklama alanı boş girilemez");
		if (inBag.existsBagKey("REPORT_CLASS") && (null == inBag.get("REPORT_CLASS") || "".equals(inBag.get("REPORT_CLASS").toString())))
			ExceptionHandler.throwCSException("Rapor Sınıfı alanı boş girilemez");
		if (inBag.existsBagKey("FILE_NAME") && (null == inBag.get("FILE_NAME") || "".equals(inBag.get("FILE_NAME").toString())))
			ExceptionHandler.throwCSException("Dosya İsmi alanı boş girilemez");
		if (inBag.existsBagKey("FILE_EXT") && (null == inBag.get("FILE_EXT") || "".equals(inBag.get("FILE_EXT").toString())))
			ExceptionHandler.throwCSException("Dosya Uzantısı alanı boş girilemez");
		if (inBag.existsBagKey("ZIP_FILE_EXT") && (null == inBag.get("ZIP_FILE_EXT") || "".equals(inBag.get("ZIP_FILE_EXT").toString())))
			ExceptionHandler.throwCSException("Zip Uzantısı alanı boş girilemez");
		if (inBag.existsBagKey("MAX_ZIP_ROWS") && (null == inBag.get("MAX_ZIP_ROWS") || "".equals(inBag.get("MAX_ZIP_ROWS").toString())))
			ExceptionHandler.throwCSException("Max Zip Satırı alanı boş girilemez");
		if (inBag.existsBagKey("MAX_SCREEN_ROWS") && (null == inBag.get("MAX_SCREEN_ROWS") || "".equals(inBag.get("MAX_SCREEN_ROWS").toString())))
			ExceptionHandler.throwCSException("Max Ekran Satırı alanı boş girilemez");
		if (inBag.existsBagKey("MAX_ZIP_QUERY_SIZE") && (null == inBag.get("MAX_ZIP_QUERY_SIZE") || "".equals(inBag.get("MAX_ZIP_QUERY_SIZE").toString())))
			ExceptionHandler.throwCSException("Max Kayıt Sayısı alanı boş girilemez");
		if (inBag.existsBagKey("REPORT_DSXML") && !"".equals(inBag.get("REPORT_DSXML").toString())) {
			if (inBag.get("REPORT_DSXML").toString().length() > 10000)
				ExceptionHandler.throwCSException("Max dsxml tanımı 10000 karakter olabilir!");
		}
		if (inBag.existsBagKey("SQL_HINT") && !StringUtils.isEmpty(inBag.get("SQL_HINT").toString())
				&& (!inBag.get("SQL_HINT").toString().startsWith("/*+") || !inBag.get("SQL_HINT").toString().endsWith("*/")))
			ExceptionHandler.throwCSException("Sql Hint alanı '/*+' karakterleri ile başlayıp, \n'*/' karakterleri ile bitmelidir");
	}
}
