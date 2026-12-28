package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ELUS_TRADE_DOCUMENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURCHASE_SALE_DOCUMENT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_IS_DOCUMENT_CREATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ElusTradeDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US96 implements KSPConstants, USConstants {

	private US96() {
	}

	@MksService(serviceName = MksServiceEnum.US96_ELUS_TRADE_DOCUMENT_CREATE_PDF)
	public static SP elusTradeDocumentCreatePdf(SP spIn) throws KSPException {
		SP spOut = new SP();
		int errorCount = 0;
		int successCount = 0;
		try {
			Session session = HibernateUtil.getSession();
			@SuppressWarnings("unchecked")
			Query<ElusTradeDocument> query = session.createQuery(
			        "select etd from ElusTradeDocument etd where etd.isDocumentCreate =:isDocumentCreate and etd.opStat =:opStat and trunc(etd.processDate) > to_date( :settlementDate , 'YYYYMMDD')");

			query.setParameter(QUERY_PARAM_IS_DOCUMENT_CREATE, false);
			query.setParameter(QUERY_PARAM_OP_STAT, ELUS_TRADE_DOC_REQUEST_INSERT);
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE, SettlementCalendarUtil.getSettlementDateFirstBefore(
			        CacheUtil.getGeneralParamByKeyCode(CREATE_ELUS_TRADE_DOC_SETTLEMENT_DATE, new MKKDateTime().toDateString()).getKeyValue(), MICS_ELUS, ELUS_PIYASASI));
			query.setMaxResults(Integer.parseInt(spIn.getAsString(PARAM_KEY_MAX_QUERY_COUNT)));

			SP serviceSP = new SP();
			List<ElusTradeDocument> elusTradeDocumentList = query.list();

			for (ElusTradeDocument elusTradeDocument : elusTradeDocumentList) {
				try {
					serviceSP.putObject(PARAM_KEY_ELUS_TRADE_DOCUMENT, elusTradeDocument);
					serviceSP.setServiceName(MksServiceEnum.US96_ELUS_TRADE_DOCUMENT_CREATE_PDF_PROCESS);
					ServiceExecuter.executeInNewTx(serviceSP);
					successCount++;
				}
				catch (KSPException e) {
					errorCount++;
					MkkLogger.log(MkkLevel.WARN, "US96 >> Error occured ! >> objid: " + elusTradeDocument.getObjid(), e);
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

	@MksService(serviceName = MksServiceEnum.US96_ELUS_TRADE_DOCUMENT_CREATE_PDF_PROCESS)
	public static SP elusTradeDocumentCreatePdfProcess(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			ElusTradeDocument elusTradeDocument = (ElusTradeDocument) spIn.getAsObject(PARAM_KEY_ELUS_TRADE_DOCUMENT);

			String requestXml = HibernateUtil.clobToString(elusTradeDocument.getRequestXml());
			SP requestXmlSP = new SP().convertXmlToSP(requestXml);

			String purchaseSaleDocumentNo = USUtil.getPurchaseSaleDocumentNo();
			requestXmlSP.put(PARAM_KEY_PURCHASE_SALE_DOCUMENT_NO, purchaseSaleDocumentNo);

			byte[] elusTradeDocContent = USUtil.getElusTradeDocFile(ELUS_TRADE_DOC_FORM_FILE_DIRECTORY, ELUS_TRADE_DOC_FORM_REPORT_FILE_NAME, requestXmlSP);

			Session session = HibernateUtil.getSession();

			elusTradeDocument.setIsDocumentCreate(true);
			elusTradeDocument.setOpStat(ELUS_TRADE_DOC_CREATE_PDF_PERIODIC_PROCESS);
			elusTradeDocument.setDocument(HibernateUtil.byteToBlob(elusTradeDocContent));
			elusTradeDocument.setPurchaseSaleDocumentNo(Long.parseLong(purchaseSaleDocumentNo));
			elusTradeDocument.setFileCreationDate(new MKKDateTime().getDateTime());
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