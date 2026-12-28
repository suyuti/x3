package tr.com.mkk.ksp.management.presentation.aurora;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.csv.orm.CsvTemplateParam;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.util.HtmlUtil;
import tr.com.mkk.ksp.core.util.Tools;

public class CSVParserAU extends AuroraScreenUI {

	/**
	 * Service Name : MKK_MANAGEMENT_PARSE_CSV
	 * 
	 * @param bagIn
	 * @return CSBag
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_PARSE_CSV, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_PARSE_CSV)
 public static CSBag parseCSV(CSBag bagIn) throws CSException {
		CSBag bagResult = new CSBag();

		String csvContent = String.valueOf(bagIn.get("CONTENT"));
		String msgFunctionOid = String.valueOf(bagIn.get("MSG_FUNCTION_OID"));
		String htmlResult = null;
		try {
			String[][] tableContent = CsvReader.parseAsMatrix(csvContent);
			String[] tableHeaders = getTemplateFields(msgFunctionOid);
			htmlResult = HtmlUtil.getTableDataHtml(tableHeaders, tableContent);

		}
		catch (Exception e) {
			htmlResult = e.getMessage();
		}

		bagResult.put("HTML_RESULT", htmlResult);

		return bagResult;
	}

	/**
	 * Service Name : MKK_MANAGEMENT_CREATE_CSV_FROM_HTML_CONTENT
	 * 
	 * @param bagIn
	 * @return CSBag
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_CREATE_CSV_FROM_HTML_CONTENT)
 public static CSBag createCSVFromHtmlContent(CSBag bagIn) throws CSException {
		CSBag bagResult = new CSBag();
		String csvContent = Tools.htmlToUnicode(String.valueOf(bagIn.get("HTML_CONTENT")));

		bagResult.put("CSV_CONTENT", Base64Util.getBase64Encoder(getCSVContentFromHTML(csvContent).getBytes(Charset.forName("UTF-8"))));

		return bagResult;
	}

	private static String[] getTemplateFields(String msgFunctionOid) throws KSPException {
		if (StringUtils.isEmpty(msgFunctionOid))
			return null;

		String[] templateFields = null;
		List<CsvTemplateParam> csvTemplateParamList = CsvUtil.getCSVTemplateParamsByMsgFunctionOid(msgFunctionOid);
		if (!csvTemplateParamList.isEmpty()) {
			templateFields = new String[csvTemplateParamList.size()];
			int index = 0;
			Collections.sort(csvTemplateParamList, new Comparator<CsvTemplateParam>() {
				@Override
				public int compare(CsvTemplateParam o1, CsvTemplateParam o2) {
					return o1.getParamNo().compareTo(o2.getParamNo());
				}
			});

			for (CsvTemplateParam csvTemplateParam : csvTemplateParamList)
				templateFields[index++] = csvTemplateParam.getParamDesc();
		}

		return templateFields;
	}

	private static String getCSVContentFromHTML(String htmlContent) {
		if (!StringUtils.isEmpty(htmlContent)) {
			ArrayList<String> rowList = getRowList(htmlContent);
			if (!rowList.isEmpty()) {
				StringBuffer sb = new StringBuffer();
				ArrayList<String> cellList;
				for (String row : rowList) {
					cellList = getCellList(row);
					if (!cellList.isEmpty()) {
						sb.append(StringUtils.join(cellList, ",").replace(" ,", ","));
						sb.append("\n");
					}
				}

				return sb.toString();
			}
		}

		return "";
	}

	private static ArrayList<String> getRowList(String htmlContent) {
		htmlContent = htmlContent.replace("\n", "");
		ArrayList<String> rowList = new ArrayList<String>();
		Pattern pattern = Pattern.compile("<tr>(.*?)</tr>");
		Matcher matcher = pattern.matcher(htmlContent);
		while (matcher.find()) {
			rowList.add(matcher.group(1).trim());
		}

		return rowList;
	}

	private static ArrayList<String> getCellList(String row) {
		row = row.replace("\n", "");
		ArrayList<String> cellList = new ArrayList<String>();
		Pattern pattern = Pattern.compile("<td>(.*?)</td>");
		Matcher matcher = pattern.matcher(row);
		while (matcher.find()) {
			cellList.add(matcher.group(1).trim());
		}

		return cellList;
	}
}