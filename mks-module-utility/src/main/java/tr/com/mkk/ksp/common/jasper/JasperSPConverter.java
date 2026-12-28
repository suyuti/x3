package tr.com.mkk.ksp.common.jasper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;
import net.sf.jasperreports.engine.export.JRCsvExporter;
import net.sf.jasperreports.engine.export.JRCsvExporterParameter;
import net.sf.jasperreports.engine.export.JRRtfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.BaseConstants;

/**
 * Converts SP to PDF, XLS, RTF, HTML or HTML by using Jasperreports.
 *
 */

public class JasperSPConverter {
	private static final boolean isEmbeddingImages = true;
	public static final Locale TR_LOCALE = new Locale("tr", "TR");
	private JasperReport jasperReport;
	private JasperPrint jasperPrint;

	public JasperSPConverter(String jrxmlPath) throws Exception {
		compileReport(jrxmlPath);
	}
	
	public JasperSPConverter(InputStream jrxmlInputStream) throws Exception {
		compileReport(jrxmlInputStream);
	}

	public JasperPrint getJasperPrint() {
		return jasperPrint;
	}

	public void setJasperPrint(JasperPrint jasperPrint) {
		this.jasperPrint = jasperPrint;
	}

	@SuppressWarnings("unchecked")
	private List getListFromSP(SP params, String tableName) throws Exception {
		List list = new ArrayList();
		if (null != tableName) {
			ConcurrentHashMap<String, Object> velocityParams = (ConcurrentHashMap<String, Object>) params.exposeAsVelocityMap().get(tableName);
			for (int i = 0; i < velocityParams.size(); i++)
				list.add(velocityParams.get(String.valueOf(i)));
		}
		else
			list.add(params.getInternalHashMap());
		
		return list;
	}

	/**
	 * compiles report, and generates JasperPrint
	 * 
	 * @param jrxmlPath jrxml file path
	 * @param params report parameters
	 * @param list report data
	 * @throws Exception
	 */
	private void compileAndFillReport(String jrxmlPath, Map params, List list) throws Exception {
		compileReport(jrxmlPath);
		fillReport(jasperReport, params, list);
	}

	private void compileReport(String jrxmlPath) throws Exception {
		if (jasperReport == null)
			jasperReport = JasperCompileManager.compileReport(jrxmlPath);
	}
	
	private void compileReport(InputStream jrxmlInputStream) throws Exception {
		if (jasperReport == null)
			jasperReport = JasperCompileManager.compileReport(jrxmlInputStream);
	}

	private void fillReport(JasperReport jr, Map params, List list) throws Exception {
		JRMapCollectionDataSource ds = new JRMapCollectionDataSource(list);
		params.put(JRParameter.REPORT_LOCALE, TR_LOCALE);
		jasperPrint = JasperFillManager.fillReport(jasperReport, params, ds);
	}

	private void prepareReport(String jrxmlFilePath, SP params, SP dataSource, String tableName) throws Exception {
		List list = getListFromSP(dataSource, tableName);
		compileAndFillReport(jrxmlFilePath, params.getInternalHashMap(), list);
		if (null == jasperPrint)
			throw new IllegalStateException("jasperPrint cannot be null");
	}

	public byte[] exportToPdf(String jrxmlFilePath, SP params, SP dataSource, String tableName) throws Exception {
		prepareReport(jrxmlFilePath, params, dataSource, tableName);
		return JasperExportManager.exportReportToPdf(jasperPrint);
	}
	
	public byte[] exportToPdf(SP paramSP, String keyCode) throws Exception {
		List<?> paramList = getListFromSP(paramSP, keyCode);
		fillReport(jasperReport, new HashMap<>(), paramList);
		if (null == jasperPrint)
			throw new IllegalStateException("jasperPrint cannot be null");
		
		return JasperExportManager.exportReportToPdf(jasperPrint);
	}

	public void exportToPdfFile(String jrxmlFilePath, String destinationFilePath,
			SP params, SP dataSource, String tableName) throws Exception {
		prepareReport(jrxmlFilePath, params, dataSource, tableName);
		JasperExportManager.exportReportToPdfFile(jasperPrint, destinationFilePath);
	}

	public byte[] exportToHtml(String jrxmlFilePath, SP params, SP dataSource, String tableName) throws Exception {
		prepareReport(jrxmlFilePath, params, dataSource, tableName);
		return null;
	}

	public void exportToHtmlFile(String jrxmlFilePath, String destinationFilePath, SP params, SP dataSource, String tableName) throws Exception {
		prepareReport(jrxmlFilePath, params, dataSource, tableName);
		JasperExportManager.exportReportToHtmlFile(jasperPrint, destinationFilePath);
	}

	public void exportToXlsFile(String jrxmlFilePath, String destinationFilePath, SP params, SP dataSource, String tableName) throws Exception {
		prepareReport(jrxmlFilePath, params, dataSource, tableName);
		JRXlsExporter xlsExporter = new JRXlsExporter();
		xlsExporter.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint);
		xlsExporter.setParameter(JRXlsExporterParameter.OUTPUT_FILE_NAME, destinationFilePath);
		xlsExporter.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE);
		xlsExporter.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
		xlsExporter.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
		xlsExporter.exportReport();
	}

	public String exportToXml(String jrxmlFilePath, SP params, SP dataSource, String tableName) throws Exception {
		prepareReport(jrxmlFilePath, params, dataSource, tableName);
		return JasperExportManager.exportReportToXml(jasperPrint);
	}

	public void exportToXmlFile(String jrxmlFilePath, String destinationFilePath, SP params, SP dataSource, String tableName) throws Exception {
		prepareReport(jrxmlFilePath, params, dataSource, tableName);
		JasperExportManager.exportReportToXmlFile(jasperPrint, destinationFilePath, isEmbeddingImages);
	}

	public void exportToCsvFile(String jrxmlFilePath, String destinationFilePath, SP params, SP dataSource, String tableName) throws Exception {
		prepareReport(jrxmlFilePath, params, dataSource, tableName);
		JRCsvExporter csvExporter = new JRCsvExporter();
		csvExporter.setParameter(JRCsvExporterParameter.CHARACTER_ENCODING, BaseConstants.ENCODING_ISO_8859_9);
		csvExporter.setParameter(JRCsvExporterParameter.JASPER_PRINT, jasperPrint);
		csvExporter.setParameter(JRCsvExporterParameter.OUTPUT_FILE_NAME, destinationFilePath);
		csvExporter.exportReport();
	}

	public void exportToRtfFile(String sourceFilePath, String destinationFilePath, SP params, SP dataSource, String tableName) throws Exception {
		prepareReport(sourceFilePath, params, dataSource, tableName);
		JRRtfExporter rtfExporter = new JRRtfExporter();
		rtfExporter.setParameter(JRExporterParameter.CHARACTER_ENCODING, BaseConstants.ENCODING_ISO_8859_9);
		rtfExporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
		rtfExporter.setParameter(JRExporterParameter.OUTPUT_FILE_NAME, destinationFilePath);
		rtfExporter.exportReport();
	}
}