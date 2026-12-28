package tr.com.mkk.ksp.kapintegration;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BASE_DISCLOSURE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DISCLOSURE_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESPONSE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_BODY;

import java.io.StringReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.jaxen.JaxenException;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.kapintegration.internal.KAPConstants;
import tr.com.mkk.ksp.kapintegration.internal.KAPMessageFieldMappingUtil;
import tr.com.mkk.ksp.kapintegration.internal.KAPMessageXPathConstants;
import tr.com.mkk.ksp.kapintegration.internal.KAPUtil;
import tr.com.mkk.ksp.kapintegration.orm.KAPCaMessage;
import tr.com.mkk.ksp.kapintegration.orm.KAPMessageFieldMapping;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Kap_Integration)
public class KAPMessageReceiver implements KSPConstants {

	/**
	 * KAP mesajlarini web servisten alip, DB ye kaydeder. Motor tarafindan kullanilacaktir.
	 * 
	 * Service Name : KAP4_MESSAGE_RECEIVER_ENGINE
	 * 
	 * @param spIn
	 * @return SP spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAP4_MESSAGE_RECEIVER_ENGINE)
	public SP processKAPCaMessages(SP spIn) throws KSPException {
		try {
			BigDecimal initialDisclosureID = new BigDecimal(CacheUtil.getGeneralParamByKeyCode(KAPConstants.GENERAL_PARAM_KAP4_INITIAL_DISCLOSURE_ID, "0").getKeyValue());
			if (initialDisclosureID.equals(BigDecimal.ZERO))
				initialDisclosureID = getMaxDisclosureID();

			SP spOutTemp;
			SP spin = new SP();
			spin.setServiceName(MksServiceEnum.KAP4_GET_AND_SAVE_KAP_CA_MESSAGES);
			int maxProcessRecordCount = Integer.parseInt(spIn.getAsString(SP_PARAM_MAX_QUERY_COUNT));
			int index = 0;
			for (int i = 0; i < maxProcessRecordCount; i++) {
				try {
					spin.put(PARAM_KEY_BASE_DISCLOSURE_ID, initialDisclosureID);
					spOutTemp = ServiceExecuter.executeInNewTx(spin);
					if (spOutTemp.existsAndNotEmpty(PARAM_KEY_RESPONSE_CODE) && KAPConstants.RESPONSE_CODE_MESSAGE_NOT_FOUND.equals(spOutTemp.getAsString(PARAM_KEY_RESPONSE_CODE)))
						break;

					initialDisclosureID = spOutTemp.existsAndNotBlank(KAP_GENERAL_FIELD_ANNOUNCEMENT_ID) ? spOutTemp.get(KAP_GENERAL_FIELD_ANNOUNCEMENT_ID).toBigDecimal()
					        : (initialDisclosureID.add(BigDecimal.ONE));
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.FATAL, "KAP mesajı alıp veritabanına kaydedilirken hata alınmıştır. nextBaseDisclosureID = " + initialDisclosureID + " ] \n\n", e);
				}
				
				index++;
			}
			
			spin.put(JOB_QUERY_SIZE, index);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * KAP mesajlarini web servisten alip, DB ye kaydeder
	 * 
	 * Service Name : KAP4_GET_AND_SAVE_KAP_NEWS
	 * 
	 * @return SP spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAP4_GET_AND_SAVE_KAP_CA_MESSAGES)
	public SP getAndSaveKapCaMessages(SP spIn) throws KSPException {
		SP spOut = new SP();

		String baseDisclosureID = spIn.getAsString(PARAM_KEY_BASE_DISCLOSURE_ID);
		String senderReference = KAPUtil.getKapSenderReference();

		MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : KAP mesaji aliniyor. baseDisclosureID: ".concat(baseDisclosureID)));

		// Get next KAP news from KAP webservice
		SP getKapNews = new SP();
		getKapNews.put(MESSAGE_PARAM_SENDER_REFERENCE   , senderReference);
		getKapNews.put(MESSAGE_PARAM_SENDER_MEMBER_CODE , MKK_CODE);
		getKapNews.put(PARAM_KEY_DISCLOSURE_TYPE        , KAPConstants.DISCLOSURE_TYPE_CA);
		getKapNews.put(PARAM_KEY_BASE_DISCLOSURE_ID     , baseDisclosureID);
		getKapNews.put(PARAM_KEY_FILE_TYPE              , KAPConstants.FILE_TYPE);
		getKapNews.setServiceName(MksServiceEnum.KAP4_GET_KAP_NEXT_NEWS_BY_TYPE);

		SP getKapNewsResult = ServiceExecuter.execute(getKapNews);

		String msgReceiveDate = MKKDateTimeUtil.formatAsMKKDateTime();
		String kapNews = getKapNewsResult.getAsString(PARAM_KEY_XML_BODY);

		HashMap<String, String> responseFieldValueMap = null;
		String disclosureId = null;
		String kapCAMessageContent = null;
		String issuerTitle = null;

		Node documentNode = null;

		try {
			try {
				documentNode = XmlUtil.getDocumentWithParser(new InputSource(new StringReader(kapNews)), Boolean.TRUE);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : Kap mesaji parse edilirken hata alindi ! Gelen mesaj :").concat(kapNews));
				ExceptionHandler.throwException(e);
			}

			responseFieldValueMap = getResponseByXpath(documentNode);
			if (responseFieldValueMap.containsKey("responseCode")) {
				String responseCode = responseFieldValueMap.get("responseCode");
				String responseDesc = responseFieldValueMap.get("responseDesc");
				MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : servis sonucu : " + responseCode + "-" + responseDesc));

				spOut.put(PARAM_KEY_RESPONSE_CODE, responseCode);
				return spOut;
			}

			// Check KAP message exists in DB
			disclosureId = getDisclosureID(documentNode);
			if (StringUtils.isNotEmpty(disclosureId) && isKAPNewsExists(new BigDecimal(disclosureId))) {
				MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : KAP mesaji sistemde bulunmaktadir. disclosureId: " + disclosureId));
				spOut.put(KAP_GENERAL_FIELD_ANNOUNCEMENT_ID, disclosureId);
				return spOut;
			}

			// Get SOAP Body XML for DB record
			String flatData = getXMLFlatDataFromBody(documentNode);
			if (StringUtils.isEmpty(flatData)) {
				String kapMessageContent = XmlUtil.formatXMLContent(kapNews);
				MkkLogger.log(MkkLevel.FATAL, String.format("KAP mesajı içerisinde FlatData bilgisi bulunmadığı için işlenmemiştir !! disclosureId: %s%n%n%s", disclosureId, kapMessageContent));
				return spOut;
			}
				
			kapCAMessageContent = new String(Base64Util.decodeWithMimeDecoder(flatData), StandardCharsets.UTF_8);

			issuerTitle = getSenderTitle(documentNode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		// Save KAP news to DB
		SP saveKAPNews = new SP();
		saveKAPNews.putAll(getKAPMessageCoverFields(documentNode));
		saveKAPNews.put(PARAM_KEY_MESSAGE                 , kapCAMessageContent);
		saveKAPNews.put(MESSAGE_PARAM_RECEIVED_DATE       , msgReceiveDate);
		saveKAPNews.put(KAP_GENERAL_FIELD_ISSUER_TITLE    , issuerTitle);
		saveKAPNews.put(KAP_GENERAL_FIELD_ANNOUNCEMENT_ID , disclosureId);
		saveKAPNews.put(MESSAGE_PARAM_SENDER_REFERENCE    , senderReference);
		saveKAPNews.setServiceName(MksServiceEnum.KAP4_SAVE_KAP_CA_MESSAGE);
		ServiceExecuter.execute(saveKAPNews);

		spOut.put(KAP_GENERAL_FIELD_ANNOUNCEMENT_ID, disclosureId);

		return spOut;
	}

	/**
	 * KAP mesajlarini DB ye kaydeder
	 * 
	 * Service Name : KAP4_SAVE_KAP_NEWS
	 * 
	 * @param spIn
	 * @return SP spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAP4_SAVE_KAP_CA_MESSAGE)
	public SP saveKAPCaMessage(SP spIn) throws KSPException {

		String senderReference = "";
		SP spOut = new SP();
		try {
			String kapCAMessageContent = spIn.getAsString(PARAM_KEY_MESSAGE);

			if (spIn.existsAndNotBlank(MESSAGE_PARAM_SENDER_REFERENCE))
				senderReference = spIn.getAsString(MESSAGE_PARAM_SENDER_REFERENCE);
			else
				senderReference = KAPUtil.getKapSenderReference();

			// Convert kapMessage To SP
			SP kapCAMessageSP = KAPUtil.getKAPMessageGeneralDetails(kapCAMessageContent);

			KAPCaMessage kapCaMessage = new KAPCaMessage();

			try {
				kapCaMessage.setCaMessage(HibernateUtil.stringToClob(kapCAMessageContent));
				kapCaMessage.setSenderReference(senderReference);

				if (spIn.existsAndNotBlank(KAP_GENERAL_FIELD_ANNOUNCEMENT_ID))
					kapCaMessage.setAnnouncementId(spIn.get(KAP_GENERAL_FIELD_ANNOUNCEMENT_ID).toBigDecimal());
				else
					kapCaMessage.setAnnouncementId(kapCAMessageSP.get(KAP_GENERAL_FIELD_ANNOUNCEMENT_ID).toBigDecimal());

				// Cover
				if (spIn.existsAndNotBlank(KAP_GENERAL_FIELD_ANNOUNCEMENT_CATEGORY))
					kapCaMessage.setAnnouncementCategory(spIn.getAsString(KAP_GENERAL_FIELD_ANNOUNCEMENT_CATEGORY));

				if (spIn.existsAndNotBlank(KAP_GENERAL_FIELD_ANNOUNCEMENT_TYPE))
					kapCaMessage.setAnnouncementType(spIn.getAsString(KAP_GENERAL_FIELD_ANNOUNCEMENT_TYPE));

				if (spIn.existsAndNotBlank(KAP_GENERAL_FIELD_EVENT_ID))
					kapCaMessage.setEventId(spIn.get(KAP_GENERAL_FIELD_EVENT_ID).toBigDecimal());

				if (kapCAMessageSP.existsAndNotBlank(KAP_GENERAL_FIELD_EVENT_TYPE))
					kapCaMessage.setEventType(kapCAMessageSP.getAsString(KAP_GENERAL_FIELD_EVENT_TYPE));
				else if (spIn.existsAndNotBlank(KAP_GENERAL_FIELD_EVENT_TYPE))
					kapCaMessage.setEventType(spIn.getAsString(KAP_GENERAL_FIELD_EVENT_TYPE));

				if (spIn.existsAndNotBlank(KAP_GENERAL_FIELD_ISSUER_TITLE))
					kapCaMessage.setIssuerTitle(spIn.getAsString(KAP_GENERAL_FIELD_ISSUER_TITLE));

				if (spIn.existsAndNotBlank(KAP_GENERAL_FIELD_RECEIVED_DATE))
					kapCaMessage.setReceivedDate(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString(KAP_GENERAL_FIELD_RECEIVED_DATE)));
				else
					kapCaMessage.setReceivedDate(new MKKDateTime().getDateTime());

				if (kapCAMessageSP.existsAndNotBlank(KAP_GENERAL_FIELD_SUB_EVENT_TYPE))
					kapCaMessage.setSubEventType(kapCAMessageSP.getAsString(KAP_GENERAL_FIELD_SUB_EVENT_TYPE));

				if (kapCAMessageSP.existsAndNotBlank(KAP_GENERAL_FIELD_UPDATE_FLAG))
					kapCaMessage.setUpdateFlag(getYesNoResult(kapCAMessageSP.getAsString(KAP_GENERAL_FIELD_UPDATE_FLAG)));

				if (kapCAMessageSP.existsAndNotBlank(KAP_GENERAL_FIELD_CORRECTION_FLAG))
					kapCaMessage.setCorrectionFlag(getYesNoResult(kapCAMessageSP.getAsString(KAP_GENERAL_FIELD_CORRECTION_FLAG)));

				if (kapCAMessageSP.existsAndNotBlank(KAP_GENERAL_FIELD_CANCEL_FLAG))
					kapCaMessage.setCancelFlag(getYesNoResult(kapCAMessageSP.getAsString(KAP_GENERAL_FIELD_CANCEL_FLAG)));

				if (kapCAMessageSP.existsAndNotBlank(KAP_GENERAL_FIELD_MSG_STATE))
					kapCaMessage.setMessageState(kapCAMessageSP.getAsString(KAP_GENERAL_FIELD_MSG_STATE));

				String subEventType = kapCaMessage.getSubEventType();
				MkkLogger.log(MkkLevel.INFO, String.format("%s : KAP mesajı kaydediliyor. subEventType: %s, eventType: %s", senderReference, subEventType, kapCaMessage.getEventType()));
				if (StringUtils.isNotEmpty(subEventType)) {
					kapCaMessage.setMessageType(getKapNewsMessageType(subEventType));

					List<String> subEventTypeList = Arrays.asList(subEventType.split(KAPConstants.SUB_EVENT_TYPE_SEPERATOR));
					kapCaMessage.setMessagePurpose(getKapMessagePurposes(subEventTypeList));
				}
				else {
					kapCaMessage.setMessageType(getKapNewsMessageType(kapCaMessage.getEventType()));
					kapCaMessage.setMessagePurpose(getKapMessagePurposeByEventType(kapCaMessage.getEventType()));
					kapCaMessage.setSubEventType(kapCaMessage.getEventType());
				}

				// Control for SPA Messages
				boolean isProcessSPAMessages = CacheUtil.getGeneralParamValue("KAP_PROCESS_SPA_MESSAGES", KSPConstants.HAYIR).equals(KSPConstants.EVET);
				if (StringUtils.isEmpty(kapCaMessage.getMessagePurpose()) 
						|| (KAP4_PURPOSE_CAPITAL_MARKET_INSTRUMENT.equals(kapCaMessage.getMessagePurpose()) && !isProcessSPAMessages))
					kapCaMessage.setMessageState(OP_STAT_YOKSAY);
				else
					kapCaMessage.setMessageState(OP_STAT_GIRIS);

			}
			catch (Exception e) {
				kapCaMessage.setMessageState(OP_STAT_HATA);

				MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : kap mesaji olusturulurken hata alinmistir."), e);
			}

			Session session = HibernateUtil.getSession();
			session.save(kapCaMessage);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : mesaj veritabanina yazilmistir."));

			spOut.put(MESSAGE_PARAM_SENDER_REFERENCE, senderReference);
			if (spIn.existsKey("EXECUTE_MESSAGE") && spIn.get("EXECUTE_MESSAGE").toBoolean()) {
				if (kapCaMessage.getMessageState().equals(OP_STAT_GIRIS)) {
					new KAPMessageProcess().executeKAPCaMessage(kapCaMessage, true, null);
					spOut.put("RESULT_DESC", "Mesaj veritabanına yazılmış ve çalıştırılmıştır.");
					MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : mesaj calistirilmistir."));
				}
				else {
					spOut.put("RESULT_DESC", "Mesaj veritabanına yazılmış, geçerli bir işlev ile eşleştirilemediğinden çalıştırılmamıştır.");
					MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : gecerli bir islev ile eslestirilemediginden calistirilmamistir."));
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : mesaj veritabanina yazilirken hata alinmistir."), e);
		}

		return spOut;

	}

	public static String getSwiftProcessRef(Node documentNode) throws JaxenException {
		return XmlUtil.getFieldValueByXpath(documentNode, KAPConstants.kapNSContext, KAPMessageXPathConstants.SWIFT_PROCESS_REF_XPATH_EXP);
	}

	@SuppressWarnings("unchecked")
	private static BigDecimal getMaxDisclosureID() throws KSPException {
		BigDecimal result = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<BigDecimal> query = session.createQuery("select max(announcementId) from KAPCaMessage");
			List<BigDecimal> announcementIdList = query.list();
			if (!announcementIdList.isEmpty())
				result = announcementIdList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return (result != null ? result : BigDecimal.ZERO);
	}

	private static boolean isKAPNewsExists(BigDecimal announcementId) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select 1 from KAPCaMessage where announcementId = :announcementId");
			query.setParameter("announcementId", announcementId);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	private static String getKapMessagePurposes(List<String> subEventTypes) {
		ArrayList<String> purposeList = new ArrayList<>();
		String tempPurpose = "";
		for (String tempSubEventType : subEventTypes) {
			tempPurpose = getKapMessagePurpose(tempSubEventType);
			if (tempPurpose != null)
				purposeList.add(tempPurpose);
		}

		return StringUtils.join(purposeList, KAP_PURPOSE_SEPERATOR);
	}

	private static String getKapMessagePurpose(String subEventType) {
		switch (subEventType.trim()) {
		case KAPConstants.SUB_EVENT_TYPE_CAPITAL_DESCREASE:
			return KAP4_PURPOSE_CAPITAL_DECREASE;
		case KAPConstants.SUB_EVENT_TYPE_CAPITAL_INCREASE_WITH_PRICE:
			return KAP4_PURPOSE_CAPITAL_INCREASE_WITH_PRICE;
		case KAPConstants.SUB_EVENT_TYPE_CAPITAL_INCREASE_WITHOUT_PRICE:
			return KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE;
		case KAPConstants.SUB_EVENT_TYPE_CASH_PROFIT_SHARE:
			return KAP4_PURPOSE_DIVIDEND;
		case KAPConstants.SUB_EVENT_TYPE_BIST_CAPITAL_DESCREASE:
			return KAP4_PURPOSE_BIST_CAPITAL_DECREASE;
		case KAPConstants.SUB_EVENT_TYPE_BIST_CAPITAL_INCREASE_WITH_PRICE:
			return KAP4_PURPOSE_BIST_CAPITAL_INCREASE_WITH_PRICE;
		case KAPConstants.SUB_EVENT_TYPE_BIST_CAPITAL_INCREASE_WITHOUT_PRICE:
			return KAP4_PURPOSE_BIST_CAPITAL_INCREASE_WITHOUT_PRICE;
		case KAPConstants.SUB_EVENT_TYPE_REMOVAL_FROM_PARTNERSHIP:
			return KAP4_PURPOSE_REMOVAL_FROM_PARTNERSHIP;
		case KAP_EVENT_TYPE_CAPITAL_MARKET_INSTRUMENT:
			return KAP4_PURPOSE_CAPITAL_MARKET_INSTRUMENT;
		case KAP_EVENT_TYPE_CAPITAL_MARKET_INSTRUMENT_WITH_INTEREST:
			return KAP4_PURPOSE_CAPITAL_MARKET_INSTRUMENT;
		default:
			return null;
		}
	}

	private static String getKapMessagePurposeByEventType(String eventType) {
		if(StringUtils.isBlank(eventType))
			return null;
			
		switch (eventType.trim()) {
		case KAP_EVENT_TYPE_LOT_CONVERSION:
			return KAP4_PURPOSE_LOT_CONVERSION;
		case KAP_EVENT_TYPE_BIST_PROFIT_SHARE:
			return KAP4_PURPOSE_BIST_DIVIDENT;
		case KAP_EVENT_TYPE_PROFIT_SHARE_ADVANCE:
			return KAP4_PURPOSE_PROFIT_SHARE_ADVANCE;
		case KAP_EVENT_TYPE_BIST_PROFIT_SHARE_ADVANCE:
			return KAP4_PURPOSE_BIST_PROFIT_SHARE_ADVANCE;
		case KAP_EVENT_TYPE_GENERAL_ASSEMBLY:
			return KAP4_PURPOSE_GENERAL_ASSEMBLY;
		case KAP_EVENT_TYPE_REMOVAL_FROM_PARTNERSHIP:
			return KAP4_PURPOSE_REMOVAL_FROM_PARTNERSHIP;
		case KAP_EVENT_TYPE_CAPITAL_MARKET_INSTRUMENT:
			return KAP4_PURPOSE_CAPITAL_MARKET_INSTRUMENT;
		case KAP_EVENT_TYPE_CAPITAL_MARKET_INSTRUMENT_WITH_INTEREST:
			return KAP4_PURPOSE_CAPITAL_MARKET_INSTRUMENT;
		default:
			return null;
		}
	}

	private static String getKapNewsMessageType(String kapType) {
		if (KAP_EVENT_TYPE_LOT_CONVERSION.equals(kapType))
			return KAPConstants.MESSAGE_TYPE_LOT_CONVERSION;
		else if (KAP_EVENT_TYPE_GENERAL_ASSEMBLY.equals(kapType))
			return KAPConstants.MESSAGE_TYPE_GENERAL_ASSEMBLY;
		else if (KAP_EVENT_TYPE_CAPITAL_MARKET_INSTRUMENT_WITH_INTEREST.equals(kapType) || KAP_EVENT_TYPE_CAPITAL_MARKET_INSTRUMENT.equals(kapType))
			return KSPConstants.KIYMET_TANIMLAMA;
		else
			return KAPConstants.MESSAGE_TYPE_RIGHT_USING;
	}

	private static String getSenderTitle(Node documentNode) throws JaxenException {
		return XmlUtil.getFieldValueByXpath(documentNode, KAPConstants.kapNSContext, KAPMessageXPathConstants.SENDER_TITLE_XPATH_EXP);
	}

	private static String getDisclosureID(Node documentNode) throws JaxenException {
		return XmlUtil.getFieldValueByXpath(documentNode, KAPConstants.kapNSContext, KAPMessageXPathConstants.DISCLOSURE_ID_XPATH_EXP);
	}

	private static String getXMLFlatDataFromBody(Node documentNode) throws JaxenException {
		return XmlUtil.getFieldValueByXpath(documentNode, KAPConstants.kapNSContext, KAPMessageXPathConstants.FLAT_DATA_XPATH_EXP);
	}

	private static HashMap<String, String> getResponseByXpath(Node documentNode) throws JaxenException {
		return XmlUtil.getAllContentValueByXpath(documentNode, KAPConstants.kapNSContext, KAPMessageXPathConstants.ALL_CONTENT_XPATH_EXP);
	}

	private static HashMap<String, String> getResponseCoverByXpath(Node documentNode) throws JaxenException {
		return XmlUtil.getAllContentValueByXpath(documentNode, KAPConstants.kapNSContext, KAPMessageXPathConstants.RESPONSE_COVER_XPATH_EXP);
	}

	private String getYesNoResult(String input) {
		if (input.equalsIgnoreCase("TRUE") || input.equalsIgnoreCase("YES") || input.equals("1"))
			return EVET;
		else if (input.equalsIgnoreCase("FALSE") || input.equalsIgnoreCase("NO") || input.equals("0"))
			return HAYIR;

		return input;
	}

	private static SP getKAPMessageCoverFields(Node documentNode) throws KSPException {
		SP coverSP = new SP();
		try {
			List<KAPMessageFieldMapping> coverFieldsMappingList = KAPMessageFieldMappingUtil.findByPurpose(KAPMessageFieldMapping.FIELD_MAPPING_COVER_USAGE);
			HashMap<String, String> coverFieldsMap = getResponseCoverByXpath(documentNode);

			if (coverFieldsMappingList != null && coverFieldsMap != null) {
				for (KAPMessageFieldMapping coverFieldsMapping : coverFieldsMappingList) {
					if (StringUtils.isNotBlank(coverFieldsMapping.getKapMessageField()))
						coverSP.put(coverFieldsMapping.getMksProcessField(), coverFieldsMap.get(coverFieldsMapping.getKapMessageField()));
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return coverSP;
	}
}