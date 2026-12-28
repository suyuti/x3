package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CRI_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ELUS_TRADE_DOCUMENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_INFO_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INVESTOR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_IS_DOCUMENT_CREATE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ELUS_TRADE_DOCUMENT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_PDF_CONTENT;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.orm.ElusTradeDocument;

@Component(name = MksComponent.Ecommodity)
public class US100 implements KSPConstants, USConstants {

	private US100() {
	}

	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_ELUS_TURIB_TRADE_DOCUMENT_INFO)
	public static SP getElusTradeDocumentPdf(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			String registryNo = spIn.getAsString(PARAM_KEY_REGISTRY_NO);

			SP serviceSp = new SP();
			serviceSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			serviceSp.put(PARAM_KEY_CRI_REG_NO, registryNo);
			serviceSp.put(PARAM_KEY_INV_STAT, KSPConstants.HEPSI);
			String invObjid = ServiceExecuter.executeInNewTx(serviceSp).getAsStringNotFound(PARAM_KEY_INV_OID);

			if (StringUtils.isNotBlank(invObjid)) {
				Session session = HibernateUtil.getSession();
				@SuppressWarnings("unchecked")
				Query<ElusTradeDocument> query = session.createQuery(
				        "select etd from ElusTradeDocument etd where etd.isDocumentCreate =:isDocumentCreate and (etd.sellingInvestorOid =:investorOid or etd.buyingInvestorOid =:investorOid) and etd.oiRequestInfoId is null order by etd.opDate desc");
				query.setParameter(QUERY_PARAM_IS_DOCUMENT_CREATE, true);
				query.setParameter(QUERY_PARAM_INVESTOR_OID, invObjid);
				query.setMaxResults(Integer.parseInt(CacheUtil.getGeneralParamValue(USConstants.GET_ELUS_TRADE_DOC_LIMIT, "5")));

				SP serviceSP = new SP();
				List<ElusTradeDocument> elusTradeDocumentList = query.list();

				int index = 0;
				for (ElusTradeDocument elusTradeDocument : elusTradeDocumentList) {
					spOut.put(SERVICE_PARAM_ELUS_TRADE_DOCUMENT, index, SERVICE_PARAM_PDF_CONTENT, Base64Util.getBase64Encoder((byte[]) HibernateUtil.blobToObject(elusTradeDocument.getDocument())));

					serviceSP.put(PARAM_KEY_REQUEST_INFO_ID, spIn.getAsString(PARAM_KEY_MESSAGE_ID));
					serviceSP.setServiceName(MksServiceEnum.EYATIRIMCI_ELUS_TURIB_TRADE_DOCUMENT_INFO_PROCESS);
					ServiceExecuter.executeInNewTx(serviceSP);

					index++;
				}
			}
			else {
				throw new KSPException(ErrorConstants.TM994_errorCode, "Sicil numarası bulunamadı.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_ELUS_TURIB_TRADE_DOCUMENT_INFO_PROCESS)
	public static SP elusTradeDocumentCreatePdfProcess(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			ElusTradeDocument elusTradeDocument = (ElusTradeDocument) spIn.getAsObject(PARAM_KEY_ELUS_TRADE_DOCUMENT);

			Session session = HibernateUtil.getSession();

			elusTradeDocument.setRequestInfoId(spIn.getAsString(PARAM_KEY_REQUEST_INFO_ID));

			session.update(elusTradeDocument);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

}
