package tr.com.mkk.ksp.core.util;

public class HtmlUtil {

	public static String getTableDataHtml(String[] tableHeaders, String[][] tableContent) throws Exception {
		StringBuilder stringBuilder = getHtmlStyle();
		stringBuilder.append("<table style='width:100%' border='1' class='tftable'>");

		int difference = (tableHeaders != null && tableContent.length > 0) ? (tableHeaders.length - tableContent[0].length) : 0;
		if (tableHeaders != null)
			stringBuilder.append(addTableHeaders(tableHeaders, difference * -1));

		if (tableContent == null) {
			if (tableHeaders == null)
				stringBuilder.append(addTableRow(new String[] { "Gösterilecek veri bulunmamaktadır." }));
		}
		else {
			for (int i = 0; i < tableContent.length; i++)
				stringBuilder.append(addTableRow(tableContent[i], difference));
		}

		stringBuilder.append("</table>");

		return stringBuilder.toString();
	}

	private static StringBuilder getHtmlStyle() {
		StringBuilder stringBuilder = new StringBuilder();

		stringBuilder.append("<style type='text/css'>");
		stringBuilder.append(".tftable {font-size:10px;font-family:Verdana;color:#333333;width:100%;border-width: 1px;border-color: #729ea5;border-collapse: collapse;}");
		stringBuilder.append(".tftable th {font-size:10px;background-color:#acc8cc;border-width: 1px;padding: 3px;border-style: solid;border-color: #729ea5;text-align:center;}");
		stringBuilder.append(".tftable tr {background-color:#ffffff;}");
		stringBuilder.append(".tftable td {font-size:10px;border-width: 1px;padding: 3px;border-style: solid;border-color: #729ea5;}");
		stringBuilder.append(".tftable tr:hover {background-color:#ffff99;}");
		stringBuilder.append("</style>");

		return stringBuilder;
	}

	private static String addTableRow(String[] rowContent) {
		return addTableRow(rowContent, 0);
	}

	private static String addTableRow(String[] rowContent, int emptyColumnCount) {
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append("<tr>");
		for (String columnText : rowContent)
			stringBuilder.append(addTableColumn(columnText));

		if (emptyColumnCount > 0) {
			for (int i = 0; i < emptyColumnCount; i++)
				stringBuilder.append(addTableColumn(""));
		}

		stringBuilder.append("</tr>");

		return stringBuilder.toString();
	}

	private static String addTableHeaders(String[] tableHeaders, int emptyColumnCount) {
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append("<tr>");
		for (String header : tableHeaders)
			stringBuilder.append(addTableHeader(header));

		if (emptyColumnCount > 0) {
			for (int i = 0; i < emptyColumnCount; i++)
				stringBuilder.append(addTableHeader(""));
		}

		stringBuilder.append("</tr>");

		return stringBuilder.toString();
	}

	private static String addTableColumn(String columnText) {
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append("<td>");
		stringBuilder.append(columnText);
		stringBuilder.append("</td>");

		return stringBuilder.toString();
	}

	private static String addTableHeader(String header) {
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append("<th>");
		stringBuilder.append(header);
		stringBuilder.append("</th>");

		return stringBuilder.toString();
	}
}