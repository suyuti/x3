package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CATEGORY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ELUS_TRADE_DOCUMENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ELUS_TRADE_DOCUMENT_SEND_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL_SUBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_CONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OUTGOING_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PERIOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIPENTS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIPENT_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIPENT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_IS_DOCUMENT_CREATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.orm.ElusTradeDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US98 implements KSPConstants, USConstants {

	private US98() {
	}

	@MksService(serviceName = MksServiceEnum.US98_SEND_EMAIL_ELUS_TRADE_DOCUMENT_PDF)
	public static SP sendElusTradeDocumentWithPdfToUlak(SP spIn) throws KSPException {
		SP spOut = new SP();
		int errorCount = 0;
		int successCount = 0;
		try {
			Session session = HibernateUtil.getSession();
			@SuppressWarnings("unchecked")
			Query<ElusTradeDocument> query = session.createQuery(
			        "select etd from ElusTradeDocument etd where etd.isDocumentCreate =:isDocumentCreate and etd.opStat =:opStat1 or etd.opStat =:opStat2 and trunc(etd.processDate) > to_date( :settlementDate , 'YYYYMMDD')");

			query.setParameter(QUERY_PARAM_IS_DOCUMENT_CREATE, true);
			query.setParameter(QUERY_PARAM_OP_STAT1, ELUS_TRADE_DOC_CREATE_PDF_PERIODIC_PROCESS);
			query.setParameter(QUERY_PARAM_OP_STAT2, ELUS_TRADE_DOC_UPDATE_REQUEST_XML_AND_CREATE_PDF);
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE, SettlementCalendarUtil.getSettlementDateFirstBefore(
			        CacheUtil.getGeneralParamByKeyCode(SEND_EMAIL_ELUS_TRADE_DOC_SETTLEMENT_DATE, new MKKDateTime().toDateString()).getKeyValue(), MICS_ELUS, ELUS_PIYASASI));
			query.setMaxResults(Integer.parseInt(spIn.getAsString(PARAM_KEY_MAX_QUERY_COUNT)));

			List<ElusTradeDocument> elusTradeDocumentList = query.list();

			SP bulkMessageSendSP = new SP(spIn);
			bulkMessageSendSP.setServiceName(MksServiceEnum.NOTIFICATION_ULAK_SEND_BULK_ASYNC_EMAIL);

			int index = 0;
			SP serviceSP = new SP();

			List<ElusTradeDocument> elusTradeDocumentArrayList = new ArrayList<>();

			for (ElusTradeDocument elusTradeDocument : elusTradeDocumentList) {
				serviceSP.putObject(PARAM_KEY_ELUS_TRADE_DOCUMENT, elusTradeDocument);
				serviceSP.put(PARAM_KEY_INDEX, index);
				serviceSP.setServiceName(MksServiceEnum.US98_CREATE_BULK_MAIL);
				bulkMessageSendSP.putAll(ServiceExecuter.executeInNewTx(serviceSP));

				elusTradeDocumentArrayList.add(elusTradeDocument);
				index++;
			}

			SP returnSP = ServiceExecuter.executeInNewTx(bulkMessageSendSP);

			if (returnSP.existsAndNotBlank(PARAM_KEY_OUTGOING_OID)) {

				serviceSP.clear();

				for (ElusTradeDocument elusTradeDocument : elusTradeDocumentArrayList) {
					try {
						serviceSP.putObject(PARAM_KEY_ELUS_TRADE_DOCUMENT, elusTradeDocument);
						serviceSP.setServiceName(MksServiceEnum.US98_SEND_EMAIL_ELUS_TRADE_DOCUMENT_PDF_PROCESS);
						serviceSP.put(PARAM_KEY_OUTGOING_OID, returnSP.getAsString(PARAM_KEY_OUTGOING_OID));
						ServiceExecuter.executeInNewTx(serviceSP);
						successCount++;
					}
					catch (Exception e) {
						errorCount++;
						MkkLogger.log(MkkLevel.WARN, "US98 >> Error occured ! >> objid: " + elusTradeDocument.getObjid(), e);
					}
				}
			}

			if (errorCount > 0) {
				spOut.put(PARAM_KEY_RUN_DESC, "Başarılı kayıt sayısı : " + successCount + ", hatalı kayıt sayısı : " + errorCount);
			}
			else {
				spOut.put(PARAM_KEY_RUN_DESC, "İşlem başarıyla tamamlanmıştır. Kayıt sayısı : " + successCount);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.US98_CREATE_BULK_MAIL)
	public static SP createBulkMail(SP spIn) throws KSPException {
		SP bulkMessageSendSP = new SP();
		SP receipentListSP = new SP();

		try {

			ElusTradeDocument elusTradeDocument = (ElusTradeDocument) spIn.getAsObject(PARAM_KEY_ELUS_TRADE_DOCUMENT);
			Integer index = spIn.get(PARAM_KEY_INDEX).toInteger();

			bulkMessageSendSP.put(PARAM_KEY_ELUS_TRADE_DOCUMENT_SEND_EMAIL, true);

			bulkMessageSendSP.put(PARAM_KEY_EMAIL_LIST, index, PARAM_KEY_MESSAGE_CONTENT,
			        CacheUtil.getGeneralParamValue(USConstants.ELUS_TRADE_DOC_EMAIL_BODY, "Merhaba Sayın Yetkili" + "\n" + "\n" + "ELUS Alım Satım Belgesi ektedir." + "\n" + "\n" + "MKK"));
			bulkMessageSendSP.put(PARAM_KEY_EMAIL_LIST, index, PARAM_KEY_CATEGORY_CODE, "");
			bulkMessageSendSP.put(PARAM_KEY_EMAIL_LIST, index, PARAM_KEY_EMAIL_SUBJECT, CacheUtil.getGeneralParamValue(USConstants.ELUS_TRADE_DOC_EMAIL_SUBJECT, "ELUS Alım Satım Belgesi"));
			bulkMessageSendSP.put(PARAM_KEY_EMAIL_LIST, index, PARAM_KEY_PERIOD, ELUS_TRADE_DOC_SEND_EMAIL_PERIOD); // ANLIK
			bulkMessageSendSP.put(PARAM_KEY_EMAIL_LIST, index, PARAM_KEY_INST_CODE_DESC, "");

			SP serviceSP = new SP();

			serviceSP.put(PARAM_KEY_INV_OID, elusTradeDocument.getBuyingInvestorOid());
			serviceSP.put(PARAM_KEY_ADDRESS_TYPE, KSPConstants.ADRES_IRTIBAT);
			serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_ADDRESS);
			String buyingInvestorEmail = ServiceExecuter.executeInNewTx(serviceSP).getAsStringNotFound(PARAM_KEY_EMAIL1);

			receipentListSP.put(PARAM_KEY_RECEIPENT_LIST, 0, PARAM_KEY_RECEIPENT_ADDRESS, buyingInvestorEmail);

			serviceSP.clear();

			serviceSP.put(PARAM_KEY_INV_OID, elusTradeDocument.getSellingInvestorOid());
			serviceSP.put(PARAM_KEY_ADDRESS_TYPE, KSPConstants.ADRES_IRTIBAT);
			serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_ADDRESS);
			String sellingInvestorEmail = ServiceExecuter.executeInNewTx(serviceSP).getAsStringNotFound(PARAM_KEY_EMAIL1);

			receipentListSP.put(PARAM_KEY_RECEIPENT_LIST, 1, PARAM_KEY_RECEIPENT_ADDRESS, sellingInvestorEmail);

			bulkMessageSendSP.put(PARAM_KEY_EMAIL_LIST, index, PARAM_KEY_RECEIPENTS, receipentListSP);

			byte[] attachment = (byte[]) HibernateUtil.blobToObject(elusTradeDocument.getDocument());
			bulkMessageSendSP.put(PARAM_KEY_EMAIL_LIST, index, PARAM_KEY_FILE_NAME,
			        elusTradeDocument.getPurchaseSaleDocumentNo() + "_" + new MKKDateTime().getDateTime() + KSPConstants.FILE_EXTENSION_PDF);
			bulkMessageSendSP.put(PARAM_KEY_EMAIL_LIST, index, PARAM_KEY_CONTENT, Base64Util.getBase64Encoder(attachment));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return bulkMessageSendSP;
	}

	@MksService(serviceName = MksServiceEnum.US98_SEND_EMAIL_ELUS_TRADE_DOCUMENT_PDF_PROCESS)
	public static SP sendElusTradeDocumentWithPdfToUlakProcess(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			ElusTradeDocument elusTradeDocument = (ElusTradeDocument) spIn.getAsObject(PARAM_KEY_ELUS_TRADE_DOCUMENT);

			Session session = HibernateUtil.getSession();

			elusTradeDocument.setUlakOutgoingOid(spIn.getAsString(PARAM_KEY_OUTGOING_OID));
			elusTradeDocument.setOpStat(ELUS_TRADE_DOC_PDF_SEND_EMAIL);
			elusTradeDocument.setOpDate(new MKKDateTime().getDateTime());

			session.update(elusTradeDocument);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

}
