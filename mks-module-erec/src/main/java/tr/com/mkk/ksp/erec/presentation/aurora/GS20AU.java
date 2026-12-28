package tr.com.mkk.ksp.erec.presentation.aurora;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.Investor;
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
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecUtil;

public class GS20AU extends AuroraScreenUI {

	/**
	 * Service Name : MKK_GS20_LIST_PROJECT_FLATS_INFO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS20_LIST_PROJECT_FLATS_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GS20_LIST_PROJECT_FLATS_INFO)
 public static CSBag listProjectFlatsInfo(CSBag inBag) throws CSException {
		try {
			String projectCode = inBag.get("PROJECT_CODE").toString();
			String isinCode = inBag.get("ISIN_CODE").toString();
			String block = inBag.get("BLOCK").toString();
			String flatNo = inBag.get("FLAT_NO").toString();

			SP flatInfoListSP = ErecUtil.getFlatInfoList(projectCode, isinCode, block, flatNo, true);

			return SPUtil.copySPIntoCSBag(flatInfoListSP);
		}
		catch (Exception e) {
			handleException(e);
		}

		return new CSBag();
	}

	/**
	 * Service Name : MKK_GS20_MAKE_NEW_REQUEST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS20_MAKE_NEW_REQUEST)
 public static CSBag makeNewRequest(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP messageSP = createMessage(inBag, KSPConstants.GS, ErecConstants.PURPOSE_GS20_NEW_PRIMARY_OBLIGATION_REQUEST);

			// New request service SP
			SP serviceSP = new SP();
			serviceSP.putAll(messageSP);
			serviceSP.setServiceName(MksServiceEnum.GS20_MAKE_NEW_REQUEST);
			serviceSP.put("MBR_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			// Approvement service SP
			SP approvementService = new SP();
			approvementService.putAll(messageSP);
			approvementService.setServiceName(MksServiceEnum.GS22_APPROVE_PRIMARY_OBLIGATION_REQUEST);

			boolean hasApprovementPrivilage = hasPrivilage(inBag, KSPConstants.GS, ErecConstants.PURPOSE_GS22_APPROVE_PRIMARY_OBLIGATION_REQUEST);
			boolean checkedRecordExists = false;

			SP spOut;
			for (int i = 0; i < inBag.getSize("REQ_INFO_LIST"); i++) {
				if (inBag.get("REQ_INFO_LIST", i, "CHECK").toString().equals("1")) {
					if (StringUtils.isEmpty(inBag.get("REQ_INFO_LIST", i, "REQUEST_DATE").toString()))
						ExceptionHandler.throwCSException("Seçilen kayıtlar için Asli Edim Başvuru Tarihi alanı zorunludur.");
					serviceSP.put("MSG_ID_OID", messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					serviceSP.put("ISIN_CODE", inBag.get("REQ_INFO_LIST", i, "ISIN_CODE").toString());
					serviceSP.put("FLAT_OID", inBag.get("REQ_INFO_LIST", i, "FLAT_OID").toString());
					serviceSP.put("ACC_NO", inBag.get("REQ_INFO_LIST", i, "ACC_NO").toString());
					serviceSP.put("REQUEST_DATE", inBag.get("REQ_INFO_LIST", i, "REQUEST_DATE").toString());

					spOut = ServiceExecuter.execute(serviceSP);
					checkedRecordExists = true;

					if (hasApprovementPrivilage) {
						approvementService.put("REQUEST_OID", spOut.get("REQUEST_OID"));

						ServiceExecuter.execute(approvementService);
					}
				}
			}

			if (!checkedRecordExists)
				ExceptionHandler.throwCSException("İşleme devam edebilmek için lütfen kayıt seçiniz.");

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_GS20_GET_INVESTORS_NAME
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS20_GET_INVESTORS_NAME, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GS20_GET_INVESTORS_NAME)
 public static CSBag getInvestorsName(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Iterator<Address> addressIter = null;
		try {
			StringBuilder nameBuilder = new StringBuilder();

			String accNoOid = ErecUtil.getAccountOid(inBag.get("MEMBER_ID").toString(), inBag.get("ACC_NO").toString());

			Session session = HibernateUtil.getSession();

			if (accNoOid != null) {
				Query<Investor> query = session.createQuery("select accIdentity.investor from AccountIdentity as accIdentity where accIdentity.account.objid = :accNoOid");
				query.setParameter("accNoOid", accNoOid);

				List<Investor> list = query.list();
				for (Investor investor : list) {
					if (StringUtils.isNotBlank(investor.getTitle()))
						nameBuilder.append(investor.getTitle() + " ");
					else {
						if (StringUtils.isNotBlank(investor.getFirstName()))
							nameBuilder.append(investor.getFirstName() + " ");

						if (StringUtils.isNotBlank(investor.getLastName()))
							nameBuilder.append(investor.getLastName() + " ");
					}

					nameBuilder.append(",");
					HibernateUtil.evict(investor);
				}
			}
			outBag.put("INVESTORS_NAME", StringUtils.removeEnd(nameBuilder.toString(), ","));
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(addressIter);
		}

		return outBag;
	}

}