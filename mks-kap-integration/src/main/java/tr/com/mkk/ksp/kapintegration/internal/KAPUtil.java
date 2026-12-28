package tr.com.mkk.ksp.kapintegration.internal;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.jaxen.JaxenException;
import org.w3c.dom.Node;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.kapintegration.orm.KAPMessageFieldMapping;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class KAPUtil {

	public static boolean filterMessage(String HKL, String SHL) {

		String token = "";
		if (HKL == null && SHL == null)
			return false;

		if (HKL == null)
			HKL = "";
		if (SHL == null)
			SHL = "";

		StringTokenizer tokenizerHKL = new StringTokenizer(HKL, ";");
		StringTokenizer tokenizerSHL = new StringTokenizer(SHL, ";");

		if (tokenizerHKL.countTokens() == 0 && tokenizerSHL.countTokens() == 0)
			return false; // no shl or hkl

		String REGEX_VALIDHK = "[a-zA-Z0-9]{3,}";
		Pattern validHK = Pattern.compile(REGEX_VALIDHK);

		while (tokenizerHKL.hasMoreTokens()) {
			token = tokenizerHKL.nextToken();
			if (token.equals("") || token == null)
				continue;
			if (validHK.matcher(token.trim()).matches()) {
				return true; // found one; do not go further
			}
		}

		while (tokenizerSHL.hasMoreTokens()) {
			token = tokenizerSHL.nextToken();
			if (token.equals("") || token == null)
				continue;
			if (validHK.matcher(token.trim()).matches()) {
				return true; // found one; do not go further
			}
		}
		return false;
	}

	/**
	 * Parse edilmis olan KAP mesajini isin bazinda gruplar
	 * 
	 * @param message
	 * @return SP spOut
	 * @throws KSPException
	 */
	public static List<SP> convertKAPMessageToSPList(String message, String[] purposes) throws KSPException {
		List<SP> spList = parseKAPCaMessage(message, purposes);

		if (spList.isEmpty())
			return spList;

		String isin;
		int installmentNo;
		HashMap<String, SP> spMap = new HashMap<>();
		SP spTemp;
		for (SP tempSp : spList) {
			if (tempSp.existsAndNotEmpty(KSPConstants.KAP_GENERAL_FIELD_ISIN)) {

				isin = tempSp.getAsString(KSPConstants.KAP_GENERAL_FIELD_ISIN);

				// Pesin : P olarak geliyor, bu durumda taksit = 0 olacak
				if (tempSp.existsAndNotEmpty(KSPConstants.KAP_GENERAL_FIELD_INSTALLMENT_NO)) {
					if (tempSp.getAsString(KSPConstants.KAP_GENERAL_FIELD_INSTALLMENT_NO).equals(KAPConstants.KAP_PAYMENT_TYPE_CASH))
						tempSp.put(KSPConstants.KAP_GENERAL_FIELD_INSTALLMENT_NO, 0);

					installmentNo = tempSp.get(KSPConstants.KAP_GENERAL_FIELD_INSTALLMENT_NO).toInteger();
				}
				else
					installmentNo = 0;

				if (spMap.containsKey(isin)) {
					if (installmentNo == 0) {
						spTemp = spMap.get(isin).get(KSPConstants.PARAM_ISIN_DETAILS, installmentNo, KSPConstants.PARAM_ISIN_PROCESS_SP).toSP();
						spTemp.putAll(tempSp);
						spMap.get(isin).put(KSPConstants.PARAM_ISIN_DETAILS, installmentNo, KSPConstants.PARAM_ISIN_PROCESS_SP, spTemp);
					}
					else {
						spMap.get(isin).put(KSPConstants.PARAM_ISIN_DETAILS, installmentNo, KSPConstants.PARAM_ISIN_PROCESS_SP, tempSp);
					}
				}
				else {
					spTemp = new SP();
					spTemp.put(KSPConstants.KAP_GENERAL_FIELD_ISIN, isin);
					spTemp.put(KSPConstants.PARAM_ISIN_DETAILS, installmentNo, KSPConstants.PARAM_ISIN_PROCESS_SP, tempSp);
					spMap.put(isin, spTemp);
				}
			}
		}

		return new ArrayList<>(spMap.values());
	}

	/**
	 * KAP mesajini parse edip, SP Listesine donusturur ye donusturur
	 * 
	 * @param message
	 * @return SP spOut
	 * @throws KSPException
	 */
	public static List<SP> parseKAPCaMessage(String message, String[] purposes) throws KSPException {

		List<SP> spList = new ArrayList<>();

		if (StringUtils.isNotBlank(message)) {

			NotificationSimpleTemplate template = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(KAPConstants.KAP_CA_MESSAGE_XSLT_TEMPLATE);
			String result = XmlUtil.parseXMLMessageByXSLT(message, template);

			Map<String, KAPMessageFieldMapping> kapFieldMapping = KAPMessageFieldMappingUtil.findByPurposeList(purposes);

			if (kapFieldMapping == null)
				throw new KSPException(ErrorConstants.KAP07_errorCode, "Mapping bulunmadi !!");

			if (StringUtils.isNotBlank(result)) {

				SP tempSP = null;
				String[] lines = result.split("\n");
				KAPMessageFieldMapping fieldMapping;
				if (lines != null && lines.length > 0) {
					String[] dataParts;
					String[] objectKeyPart;
					String[] objectValuePart;
					String[] mksProcessFields;
					String tempObjectName = "", tempObjectKey = "";

					for (String line : lines) {
						line = line.trim();
						dataParts = line.split(KAPConstants.KAP_MESSAGE_RESULT_PART_SEPERATOR);
						if (dataParts.length != 2)
							continue;

						objectKeyPart = dataParts[0].split(KAPConstants.KAP_MESSAGE_RESULT_VALUE_SEPERATOR);
						objectValuePart = dataParts[1].split(KAPConstants.KAP_MESSAGE_RESULT_VALUE_SEPERATOR);

						if (objectKeyPart.length != 2 || objectValuePart.length != 2)
							continue;

						tempObjectName = objectValuePart[0];

						if (!StringUtils.equals(objectKeyPart[1], tempObjectKey)) {
							if (tempSP != null)
								spList.add(tempSP);

							tempSP = new SP();
							tempObjectKey = objectKeyPart[1];
						}

						fieldMapping = kapFieldMapping.get(tempObjectName);

						if (fieldMapping != null) {
							mksProcessFields = fieldMapping.getMksProcessFields();
							for (String mksProcessField : mksProcessFields) {
								tempSP.put(mksProcessField, getMKSValue(fieldMapping, objectValuePart[1]));
							}
						}
					}

					if (tempSP != null)
						spList.add(tempSP);
				}
			}
		}

		return spList;
	}

	public static SP getKAPMessageGeneralDetails(String message) throws KSPException {
		List<KAPMessageFieldMapping> commonFieldsMappingList = KAPMessageFieldMappingUtil.findByPurpose(KAPMessageFieldMapping.FIELD_MAPPING_COMMON_USAGE);
		Node messageNode = XmlUtil.getXMLNode(message);

		SP generalDetailSP = new SP();
		for (KAPMessageFieldMapping kapMessageFieldMapping : commonFieldsMappingList)
			generalDetailSP.put(kapMessageFieldMapping.getMksProcessField(), getGeneralDetailFieldValue(messageNode, kapMessageFieldMapping));

		return generalDetailSP;
	}

	public static void makeNotification(SP spIn, String purpose, Throwable t, boolean executeInNewTx) throws KSPException {
		String errorCode = ErrorConstants._0000_errorCode;
		if (t != null) {
			errorCode = new KSPException(t).getCode();
			spIn.put("EXCEPTION_DETAIL", t.getMessage());
		}

		spIn.remove("MSG_FUNCTION_OID");

		spIn.put("ERROR_CODE", errorCode);
		spIn.put("ORDER_INDEX", "1");
		spIn.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
		spIn.put("PURPOSE", purpose);
		spIn.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
		spIn.put("TYPE", "KAP");
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);

		if (executeInNewTx)
			ServiceExecuter.executeInNewTx(spIn);
		else
			ServiceExecuter.execute(spIn);
	}

	public static String getKapSenderReference() throws KSPException {
		try {
			return KAPConstants.KAP_SENDER_REF_PREFIX.concat(HibernateUtil.sequenceGenerator(KAPConstants.SEQUENCE_KAP_SENDER_REFERENCE));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static String getGeneralDetailFieldValue(Node messageNode, KAPMessageFieldMapping fieldMapping) throws KSPException {
		if (fieldMapping.isGeneral() && StringUtils.isNotEmpty(fieldMapping.getKapMessageField())) {
			String xPathExp = "";
			if (fieldMapping.isComboBox()) {
				if (fieldMapping.isUseComboBoxTextValue())
					xPathExp = KAPMessageXPathConstants.GENERAL_DETAIL_COMBO_TEXT_XPATH_EXP;
				else
					xPathExp = KAPMessageXPathConstants.GENERAL_DETAIL_COMBO_XPATH_EXP;
			}
			else
				xPathExp = KAPMessageXPathConstants.GENERAL_DETAIL_XPATH_EXP;

			String fullExp = xPathExp.replaceAll(KAPMessageXPathConstants.GENERAL_DETAIL_FIELD_PARAM, StringUtils.lowerCase(fieldMapping.getKapMessageField()));

			try {
				return getMKSValue(fieldMapping, XmlUtil.getFieldValueByXpath(messageNode, null, fullExp));
			}
			catch (JaxenException e) {
				ExceptionHandler.throwException(e);
			}
		}

		return null;
	}

	public static String getMKSValue(KAPMessageFieldMapping fieldMapping, String value) throws KSPException {
		try {
			if (StringUtils.isNotBlank(value)) {
				if (fieldMapping.isDate()) {
					value = (new MKKDateTime(MKKDateTimeUtil.parseMKKDateDashFormattedString(value))).toDateString();
				}
				else if (fieldMapping.isIsin()) {
					value = getIsinMicsFromIsin(value).getAsString("ISIN_MIC", 0, "ISIN_MIC_OID");
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, fieldMapping.getMksProcessField() + " (" + fieldMapping.getKapMessageField() + ") : deger bulunurken hata alinmistir !! KAP'tan gelen deger : " + value);
			value = "";
		}

		return value;
	}

	public static SP getIsinMicsFromIsin(String isin) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN", isin);
		return ServiceExecuter.execute(spIn);
	}

	public static List getFopNotifParamMembers(String flag, String flagValue) throws KSPException {
		List list = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fnp.mbrIdOid from FopNotifParam fnp " +
					"where  " +
					(flag.equals("mt564") ? "fnp.mt564 = :flagValue "
							: flag.equals("mt548") ? "fnp.mt548 = :flagValue "
									: flag.equals("mt578") ? "fnp.mt578 = :flagValue "
											: flag.equals("mt567") ? "fnp.mt567 = :flagValue" : "fnp.mt544mt546 = :flagValue "));
			query.setParameter("flagValue", flagValue);
			list = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return list;
	}

	public static String getNewSwiftProcessRef() throws KSPException {
		String swiftProcessRef = KAPConstants.SWIFT_PROCESS_REF_START_VALUE + getNewID(KAPConstants.SEQ_SWIFT_PROCESS_REF_KAP).toString();
		return swiftProcessRef;
	}

	/**
	 * 
	 * Sequence ismine göre yeni ID üretir.
	 * 
	 * @param sequenceName
	 * @return
	 * @throws Exception
	 */
	public static BigDecimal getNewID(String sequenceName) throws KSPException {
		String newID = "";
		try {
			// Take new ID
			newID = HibernateUtil.sequenceGenerator(sequenceName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new BigDecimal(newID);
	}
}