package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LW_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_XML;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LW_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROCESS_DATE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.orm.ElusTradeDocument;

public class US97AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US97_GET_ELUS_TRADE_DOCUMENT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US97_GET_ELUS_TRADE_DOCUMENT_LIST)
	public static CSBag getElusTradeDocumentList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String processDate = inBag.get(PARAM_KEY_PROCESS_DATE).toString(); 		// İşlem Tarihi (YYYYMMDD)
			String lwMemberCode = inBag.get(PARAM_KEY_LW_MEMBER_CODE).toString(); 	// LD Üye Kodu
			String isin = inBag.get(PARAM_KEY_ISIN).toString(); 					// Kıymet Kodu
			String memberCode = inBag.get(PARAM_KEY_MEMBER_CODE).toString(); 		// Aracı Kurum Kodu

			if (StringUtils.isEmpty(processDate) || StringUtils.isEmpty(isin) || StringUtils.isEmpty(memberCode)) {
				ExceptionHandler.throwCSException("İşlem Tarihi, Kıymet Kodu ve Aracı Kurum Kodu alanları zorunludur.");
			}

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select etd from ElusTradeDocument etd          ");
			queryBuilder.append(" where etd.processDate     = :processDate      ");
			queryBuilder.append("   and etd.isin            = :isin             ");
			queryBuilder.append("   and etd.memberCode      = :memberCode       ");

			if (StringUtils.isNotBlank(lwMemberCode)) {
				queryBuilder.append(" and etd.lwMemberCode  = :lwMemberCode     ");
			}

			Session session = HibernateUtil.getSession();

			@SuppressWarnings("unchecked")
			Query<ElusTradeDocument> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_PROCESS_DATE, processDate);
			query.setParameter(QUERY_PARAM_ISIN, isin);
			query.setParameter(QUERY_PARAM_MEMBER_CODE, memberCode);
			
			if (StringUtils.isNotBlank(lwMemberCode)) {
				query.setParameter(QUERY_PARAM_LW_MEMBER_CODE, lwMemberCode);
			}

			List<ElusTradeDocument> elusTradeDocumentList = query.list();

			int index = 0;
			for (ElusTradeDocument elusTradeDocument : elusTradeDocumentList) {
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_OBJID, elusTradeDocument.getObjid());
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_CONTRACT_NO, elusTradeDocument.getContractNo());
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_MEMBER_CODE, elusTradeDocument.getMemberCode());
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_ISIN, elusTradeDocument.getIsin());
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_PROCESS_DATE, elusTradeDocument.getProcessDate());
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_LW_MEMBER_CODE, elusTradeDocument.getLwMemberCode());
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_REQUEST_XML, XmlUtil.formatXMLContent(HibernateUtil.clobToString(elusTradeDocument.getRequestXml())));
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US97_UPDATE_ELUS_TRADE_DOCUMENT, messagePurpose = AuroraPurposeEnum.PURPOSE_US97_UPDATE_ELUS_TRADE_DOCUMENT)
	public static CSBag updateElusTradeDocument(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			if (StringUtils.isNotEmpty(inBag.get(PARAM_KEY_OBJID).toString()) && StringUtils.isNotEmpty(inBag.get(PARAM_KEY_REQUEST_XML).toString())) {
				SP messageSP = createMessage(inBag, KSPConstants.ELUS, USConstants.PURPOSE_US97_UPDATE_ELUS_TRADE_DOCUMENT);
				SP serviceSP = new SP(messageSP);
				serviceSP.putAll(SPUtil.copyCSBagToSP(inBag));
				serviceSP.setServiceName(MksServiceEnum.US97_UPDATE_ELUS_TRADE_DOCUMENT_REQUEST_XML);
				ServiceExecuter.executeInNewTx(serviceSP);
				createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
			}
			else {
				ExceptionHandler.throwCSException("İşlem yapabilmek için lütfen kayıt seçiniz.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
