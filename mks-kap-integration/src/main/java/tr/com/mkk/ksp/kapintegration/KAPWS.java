package tr.com.mkk.ksp.kapintegration;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DETAILS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_STATE;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.kapintegration.internal.KAPConstants;
import tr.com.mkk.ksp.kapintegration.internal.KAPMessageFieldMappingUtil;
import tr.com.mkk.ksp.kapintegration.internal.KAPMessageXPathConstants;
import tr.com.mkk.ksp.kapintegration.internal.KAPSpaUtil;
import tr.com.mkk.ksp.kapintegration.internal.KAPUtil;
import tr.com.mkk.ksp.kapintegration.orm.KAPMessageFieldMapping;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Kap_Integration)
public class KAPWS {

	/**
	 * KAP4_WS_HANDLER
	 * 
	 * @param spin
	 * @return spout
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAP4_WS_HANDLER)
	public static SP WSHandler(SP spin) throws KSPException {
		String senderReference = spin.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MksServiceEnum mksService = MksServiceEnum.valueOf("KAP4_" + spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_TYPE) + "_WS_HANDLER");

		MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : WS islemi basladi. ServiceName : ").concat(mksService.toString()));

		String logPrefix = "";
		boolean hasPartialError = false;
		boolean isProcessSuccess = false;
		SP spOut;

		String xmlMessage = spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_XML);
		List<SP> spList = null;

		try {
			// Surece ait olan ancak isin bazinda gruplanmamis olan data sp ye koyuluyor
			putGeneralFieldsToSP(spin, xmlMessage);
			spin.remove(KSPConstants.KAP_GENERAL_FIELD_XML);
			
			String[] purposes = spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES).split(KSPConstants.KAP_PURPOSE_SEPERATOR);

			// BIST_SA islemlerinde ISIN gelmiyor, bundan dolayi istisnai olarak spin kullanildi
			boolean isCancelProcess = isCancelProcess(spin);
			if (spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_EVENT_TYPE).equals(KSPConstants.KAP_EVENT_TYPE_GENERAL_ASSEMBLY)) {
				spList = new ArrayList<>();
				putGKIsinList(spin, xmlMessage);
				spin.put(KSPConstants.KAP_IS_CANCEL_PROCESS, isCancelProcess);
				spList.add(spin);
			}
			else if (spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_EVENT_TYPE).equals(KSPConstants.KAP_EVENT_TYPE_BIST_CAPITAL_INCREASE)
			        || isCancelProcess) {
				spList = new ArrayList<>();
				spin.put(KSPConstants.KAP_IS_CANCEL_PROCESS, isCancelProcess);
				spList.add(spin);
			}
			else if (spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_TYPE).equals(KSPConstants.KIYMET_TANIMLAMA)) {
				spList = KAPSpaUtil.parseKAPSpaMessage(xmlMessage, purposes);
			}
			else {
				spList = KAPUtil.convertKAPMessageToSPList(xmlMessage, purposes);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : SP olustururken hata alinmistir !"), e);
			ExceptionHandler.throwException(e);
		}

		if(spList.isEmpty())
			MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : SPList is empty, check incoming message !!"));
		
		int orderIndex = 1;
		String isinCode;
		Exception lastException = null;
		for (SP paramSP : spList) {
			isinCode = paramSP.getAsXString(new String[] {KSPConstants.KAP_GENERAL_FIELD_ISIN, KSPParameterConstants.PARAM_KEY_SPA_ISIN_CODE });
			if (StringUtils.isNotEmpty(isinCode))
				logPrefix = senderReference.concat(" : ").concat(isinCode).concat(" isin");
			else
				logPrefix = senderReference.concat(" : ");

			paramSP.putAll(spin);
			paramSP.put(KSPConstants.KAP_GENERAL_FIELD_MSG_SEQ_NO, orderIndex++);

			try {
				MkkLogger.log(MkkLevel.INFO, logPrefix.concat(" icin servis cagrimi basladi"));
				paramSP.setServiceName(mksService);
				MkkLogger.log(MkkLevel.INFO, logPrefix.concat(" paramSP: " + XmlUtil.formatXMLContent(paramSP.convertSPToXml())));
				spOut = ServiceExecuter.executeInNewTx(paramSP);
				// Bypass edilen surec varsa KAP_CA_MESSAGES tablosundaki kaydin statusu OK olmamali !
				if (spOut.existsAndNotBlank("BY_PASS_EXISTS") && spOut.get("BY_PASS_EXISTS").toBoolean())
					hasPartialError = true;
				else
					isProcessSuccess = true;

				MkkLogger.log(MkkLevel.INFO, logPrefix.concat(" icin servis cagrimi bitti"));
			}
			catch (Exception e) {
				lastException = e;
				hasPartialError = true;
				MkkLogger.log(MkkLevel.WARN, logPrefix.concat(" icin servis cagriminda hata alindi."), e);
				KAPUtil.makeNotification(paramSP, KAPConstants.KAP4_PURPOSE_PROCESS_EXCEPTION, e, true);
			}
		}

		int size = spList.size();
		String logErrorMessage = "";
		String messageObjid = spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_KAP_CA_MESSAGE_OID);
		String messageState = KSPConstants.OP_STAT_TAMAM;

		if (size > 0 && (!isProcessSuccess || hasPartialError)) {
			messageState = KSPConstants.OP_STAT_HATA;
			if (isProcessSuccess && (spList.size() > 1)) {
				messageState = KSPConstants.OP_STAT_KISMI_HATA;
				logErrorMessage = "kismi hatali (" + KSPConstants.OP_STAT_KISMI_HATA + ")";
			}
			else
				logErrorMessage = "hatali (" + KSPConstants.OP_STAT_HATA + ")";
		}

		updateKAPCaMessageStatus(messageObjid, messageState, lastException);

		MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : WS islemi ").concat(logErrorMessage).concat(" bitti."));

		return new SP();
	}

	private static void updateKAPCaMessageStatus(String messageObjid, String messageState, Exception exception) throws KSPException {
		SP updateSP = new SP();
		updateSP.put(KSPConstants.KAP_GENERAL_FIELD_KAP_CA_MESSAGE_OID, messageObjid);
		updateSP.put(PARAM_KEY_MESSAGE_STATE, messageState);
		if(exception != null) {
			updateSP.put(PARAM_KEY_ERROR_CODE         , KSPException.getErrorCodeForCause(exception));
			updateSP.put(PARAM_KEY_ERROR_DESC         , exception.getMessage());
			updateSP.put(PARAM_KEY_ERROR_DETAILS      , Tools.stackTraceToString(exception));
		}
		
		updateSP.setServiceName(MksServiceEnum.KAP4_KAP_CA_MESSAGE_STAT_UPDATER);

		ServiceExecuter.executeInNewTx(updateSP);
	}

	private static void putGeneralFieldsToSP(SP spIn, String xmlMessage) throws KSPException {
		try {

			Node messageNode = XmlUtil.getDocumentWithParser(new InputSource(new StringReader(xmlMessage)), Boolean.TRUE);

			String[] purposes = spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES).split(KSPConstants.KAP_PURPOSE_SEPERATOR);
			if (purposes.length > 0) {
				List<KAPMessageFieldMapping> kapMessageFieldMappingList = KAPMessageFieldMappingUtil.getGeneralFields();

				List<String> tablePurposeList;
				List<String> purposeList = Arrays.asList(purposes);
				String[] mksProcessFields;

				// Hem mesaj coklu purpose olabilir, hem de mapping tablosundaki purpose coklu olabilir. Karsilastirma yapiliyor.
				for (KAPMessageFieldMapping kapMessageFieldMapping : kapMessageFieldMappingList) {
					if (kapMessageFieldMapping.getPurpose() != null) {
						String[] tablePurposes = kapMessageFieldMapping.getPurpose().split(KSPConstants.KAP_PURPOSE_SEPERATOR);
						if (tablePurposes.length > 0) {
							tablePurposeList = new ArrayList<>();
							for (String tablePurpose : tablePurposes)
								tablePurposeList.add(tablePurpose.trim());

							tablePurposeList.retainAll(purposeList);

							if (tablePurposeList.size() > 0) {
								mksProcessFields = kapMessageFieldMapping.getMksProcessFields();
								for (String mksProcessField : mksProcessFields) {
									if (!spIn.existsAndNotBlank(mksProcessField))
										spIn.put(mksProcessField, KAPUtil.getGeneralDetailFieldValue(messageNode, kapMessageFieldMapping));
								}
							}
						}
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void putGKIsinList(SP spIn, String xmlMessage) throws KSPException {
		List<Node> gkIsinList = XmlUtil.selectNodesByXpath(xmlMessage, null, KAPMessageXPathConstants.GK_ISIN_LIST_EXP);
		for (int i = 0; i < gkIsinList.size(); i++)
			spIn.put("GK_ISIN_LIST", i, KSPConstants.KAP_GENERAL_FIELD_ISIN, gkIsinList.get(i).getTextContent().trim());

		List<Node> underlyingIsinList = XmlUtil.selectNodesByXpath(xmlMessage, null, KAPMessageXPathConstants.GK_UNDERLYING_ISIN_LIST_EXP);
		for (int i = 0; i < underlyingIsinList.size(); i++)
			spIn.put("UNDERLYING_ISIN_LIST", i, KSPConstants.KAP_GENERAL_FIELD_ISIN, gkIsinList.get(i).getTextContent().trim());
	}

	private static boolean isCancelProcess(SP spIn) throws KSPException {
		return (StringUtils.equals(spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_CANCEL_FLAG), KSPConstants.EVET))
		        || (StringUtils.equalsIgnoreCase(spIn.getAsStringNotFound(KAPConstants.KAP_CANCEL_FIELD_SPK_BASVURU), KAPConstants.KAP_CANCEL_KEY))
		        || (StringUtils.equalsIgnoreCase(spIn.getAsStringNotFound(KAPConstants.KAP_CANCEL_FIELD_ANA_SOZ_SPK), KAPConstants.KAP_CANCEL_KEY));

	}

}