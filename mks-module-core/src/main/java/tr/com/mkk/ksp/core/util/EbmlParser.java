package tr.com.mkk.ksp.core.util;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.XMLConstants;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import tr.com.mkk.aurora.cms.server.util.ServerConfig;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author merden
 * 
 *         // This class is required by mks-build //
 *
 */
public class EbmlParser {

	public static void main(String[] args)  {
		try {

			File currentDir = new File("./target/"); // current directory

			// root elements
			Document doc = XmlUtil.getDocument();

			Element mainRootElement = doc.createElement("aurora");
			doc.appendChild(mainRootElement);

			displayDirectoryContents(currentDir, doc);

			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			transformerFactory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, ""); 
			transformerFactory.setAttribute(XMLConstants.ACCESS_EXTERNAL_STYLESHEET, ""); 
			Transformer transformer = transformerFactory.newTransformer();
			DOMSource source = new DOMSource(doc);

			StringWriter sw = new StringWriter();
			StreamResult result = new StreamResult(sw);
			transformer.transform(source, result);

			File file = new File("./target/ADS/CMS/Server/Cache/ebml/aurora.xml");
			try(BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))){
				bw.write(sw.toString());
				bw.flush();
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "EbmlParser error: ", e);
		}
	}

	public static void displayDirectoryContents(File dir, Document doc) throws KSPException {
		try {
			File[] files = dir.listFiles();
			if (files != null)
				for (File file : files) {
					if (file.isDirectory()) {
						displayDirectoryContents(file, doc);
					}
					else if (file.getAbsolutePath().toUpperCase(Locale.ENGLISH).endsWith(".EBML") || file.getAbsolutePath().toUpperCase(Locale.ENGLISH).endsWith(".EBL")) {
						Element rootElement = doc.getDocumentElement();
						Element fe = null;
						Node node = null;
						String fileName = file.getName().substring(0, file.getName().lastIndexOf("."));
						if (doc.getElementsByTagName(fileName).getLength() > 0) {
							node = doc.getElementsByTagName(fileName).item(0);
							rootElement.appendChild(node);
						}
						else {
							fe = doc.createElement(fileName);
							rootElement.appendChild(fe);
						}
						

						HashMap<String, String> serviceMap = new HashMap<String, String>();
	
						patterFinder(file,serviceMap,"\\ss=\"(.+?)\"\\s?");

						appendOperation( fe,  doc,  node, serviceMap, "service");

						HashMap<String, String> regionMap = new HashMap<String, String>();
						
						patterFinder(file,regionMap,"\\sname=\"regionName\">(.+?)<.*?");

						appendOperation( fe,  doc,  node, regionMap, "region");

						HashMap<String, String> popupMap = new HashMap<String, String>();

						
						try(Scanner inputPopup = new Scanner(file, StandardCharsets.UTF_8.toString())){
							while (inputPopup.hasNext()) {
								Pattern pattern = Pattern.compile("\\sname=\"popup\">(.+?)<.*?");
								Matcher matcher = pattern.matcher(inputPopup.nextLine());
								while (matcher.find()) {
									if (!popupMap.containsKey(matcher.group(1)) && !matcher.group(1).equals("true") && !matcher.group(1).equals("false"))
										popupMap.put(matcher.group(1), matcher.group(1));
								}
							}
						}
						
						appendOperation( fe,  doc,  node, popupMap, "popup");

					}
				}
		}
		catch (IOException e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	protected static void patterFinder(File file,HashMap<String, String> dataMap,String patternString) throws FileNotFoundException {
		
		try(Scanner scanner = new Scanner(file, StandardCharsets.UTF_8.toString())){
			while (scanner.hasNext()) {
				Pattern pattern = Pattern.compile(patternString);
				Matcher matcher = pattern.matcher(scanner.nextLine());
				while (matcher.find()) {
					if (!dataMap.containsKey(matcher.group(1)))
						dataMap.put(matcher.group(1), matcher.group(1));
				}
			}
		}
	}
	
	protected static void appendOperation(Element fe, Document doc, Node node, HashMap<String, String> dataMap, String elementName) {
		for (Entry<String, String> e : dataMap.entrySet()) {
			Element element = doc.createElement(elementName);
			element.appendChild(doc.createTextNode(e.getValue()));
			if (fe != null) {
				try {
					fe.removeChild(element);
				}
				catch (DOMException d) {
					MkkLogger.log(MkkLevel.WARN, "appendOperation >> error but ignored: " + d.getMessage());
				}
				fe.appendChild(element);
			}
			else {
				try {
					node.removeChild(element);
				}
				catch (DOMException d) {
					MkkLogger.log(MkkLevel.WARN, "appendOperation >> error but ignored: " + d.getMessage());
				}
				node.appendChild(element);
			}
		}
		
	}

	public static void unusedPageFinder(File dir, HashMap<String, String> pageMap, HashMap<String, String> unusedPageMap) throws KSPException {
		try {
			File[] files = dir.listFiles();
			if (files != null)
				for (File file : files) {
					if (file.isDirectory()) {
						unusedPageFinder(file, pageMap, unusedPageMap);
					}
					else if (file.getAbsolutePath().toUpperCase(Locale.ENGLISH).endsWith(".EBML") || file.getAbsolutePath().toUpperCase(Locale.ENGLISH).endsWith(".EBL")) {
						String fileName = file.getName().substring(0, file.getName().lastIndexOf("."));
						if (!pageMap.containsKey(fileName) && !fileName.startsWith("PP_") && !fileName.startsWith("RG_") && !fileName.startsWith("DICT_") && !fileName.startsWith("MENU_MKK$")) {
							unusedPageMap.put(fileName, fileName);
						}
					}
				}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void unusedPageCallFinder(File dir, HashMap<String, String> pageMap, HashMap<String, String> unusedPageMap) throws KSPException {
		try {
			File[] files = dir.listFiles();
			if (files != null)
				for (File file : files) {
					if (file.isDirectory()) {
						unusedPageCallFinder(file, pageMap, unusedPageMap);
					}
					else if (file.getAbsolutePath().toUpperCase(Locale.ENGLISH).endsWith(".EBML") || file.getAbsolutePath().toUpperCase(Locale.ENGLISH).endsWith(".EBL")) {

						String fileName = file.getName().substring(0, file.getName().lastIndexOf("."));

						if (!fileName.startsWith("MENU_MKK$")) {

							StringBuilder sb = new StringBuilder(new String(Files.readAllBytes(Paths.get(file.toURI())), StandardCharsets.UTF_8));

							for (Entry<String, String> page : pageMap.entrySet()) {
								if (StringUtils.containsIgnoreCase(sb.toString(), ">" + page.getKey() + ".ebml<"))
									unusedPageMap.remove(page.getKey());

							}

						}
					}
				}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static SP mkkMenuUnusedPageFinder(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			@SuppressWarnings("unchecked")
			List<String> list = session.createQuery("select m.pageName from MkkMenuPage m ").list();
			HashMap<String, String> pageMap = new HashMap<>(list.size());

			for (int i = 0; i < list.size(); i++) {
				pageMap.put(list.get(i), list.get(i));
			}

			File currentDir = new File(ServerConfig.getInstance().getServerEBMLRoot() + "/page"); // current directory

			HashMap<String, String> unusedPageMap = new HashMap<>();

			unusedPageFinder(currentDir, pageMap, unusedPageMap);

			currentDir = new File(ServerConfig.getInstance().getServerEBMLRoot()); // current directory

			unusedPageCallFinder(currentDir, new HashMap<String, String>(unusedPageMap), unusedPageMap);

			StringBuilder sb = new StringBuilder("");

			for (Entry<String, String> entry : unusedPageMap.entrySet()) {
				sb.append(entry.getValue() + ",\n");
			}

			MkkLogger.log(MkkLevel.ERROR, "MKK_MENU_UNUSED_PAGE_FINDER_ENGINE result >> \n" + sb.toString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

}