package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURCHASE_SALE_DOCUMENT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_XML;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ElusTradeDocument;

@Component(name = MksComponent.Ecommodity)
public class US97 implements KSPConstants, USConstants {

	private US97() {
	}

	@MksService(serviceName = MksServiceEnum.US97_UPDATE_ELUS_TRADE_DOCUMENT_REQUEST_XML)
	public static SP updateElusTradeDocumentRequestXml(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String elusTradeDocumentOid = spIn.getAsString(PARAM_KEY_OBJID);
			String requestXml = spIn.getAsString(PARAM_KEY_REQUEST_XML);

			ElusTradeDocument elusTradeDocument = session.get(ElusTradeDocument.class, elusTradeDocumentOid);
			elusTradeDocument.setRequestXml(HibernateUtil.stringToClob(requestXml));

			SP requestXmlSP = new SP().convertXmlToSP(XmlUtil.formatXMLContent(requestXml));

			String purchaseSaleDocumentNo = elusTradeDocument.getPurchaseSaleDocumentNo() == null ? USUtil.getPurchaseSaleDocumentNo() : String.valueOf(elusTradeDocument.getPurchaseSaleDocumentNo());
			requestXmlSP.put(PARAM_KEY_PURCHASE_SALE_DOCUMENT_NO, purchaseSaleDocumentNo);

			byte[] elusTradeDocContent = USUtil.getElusTradeDocFile(ELUS_TRADE_DOC_FORM_FILE_DIRECTORY, ELUS_TRADE_DOC_FORM_REPORT_FILE_NAME, requestXmlSP);
			elusTradeDocument.setDocument(HibernateUtil.byteToBlob(elusTradeDocContent));

			elusTradeDocument.setIsDocumentCreate(true);
			elusTradeDocument.setOpStat(ELUS_TRADE_DOC_UPDATE_REQUEST_XML_AND_CREATE_PDF);
			elusTradeDocument.setPurchaseSaleDocumentNo(Long.parseLong(purchaseSaleDocumentNo));
			elusTradeDocument.setRequestInfoId(null);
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
