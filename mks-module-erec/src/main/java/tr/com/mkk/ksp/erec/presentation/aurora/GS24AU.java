package tr.com.mkk.ksp.erec.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESSES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPLICATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOCK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL3;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FLAT_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FLOOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GERCEK_TUZEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MOBILE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PHONE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJECT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERTIFICATE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YK_APPLICATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BLOCK;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FLAT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROJECT_CODE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequest;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author havar
 *
 */

public class GS24AU extends AuroraScreenUI {


	/**
	 * MKK_GS24_GET_PRIMARY_OBLIGATION_REQUESTS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS24_GET_PRIMARY_OBLIGATION_REQUESTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GS24_GET_PRIMARY_OBLIGATION_REQUESTS)
	public static CSBag getRequests(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {

			String projectCode = inBag.existsBagKey(PARAM_KEY_PROJECT_NO) ? inBag.get(PARAM_KEY_PROJECT_NO).toString() : "";
			String block = inBag.existsBagKey(PARAM_KEY_BLOCK) ? inBag.get(PARAM_KEY_BLOCK).toString() : "";
			String flatNo = inBag.existsBagKey(PARAM_KEY_NO) ? inBag.get(PARAM_KEY_NO).toString() : "";
			String isin = inBag.existsBagKey(PARAM_KEY_ISIN) ? inBag.get(PARAM_KEY_ISIN).toString() : "";

			String mbrId = CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			Member member = new MemberModel().findByMbrId(mbrId);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select gpor , aim.mbrAccNo ");
			queryBuilder.append(" from GmsPrimaryObligationRequest gpor, AccsInMbr aim");
			queryBuilder.append(" where aim.account.objid = gpor.accIdOid and gpor.opStat = :opStat ");
			queryBuilder.append(" and gpor.isinMicInfo.isin.mbrIdOid = :mbrOid ");

			if (StringUtils.isNotBlank(projectCode))
				queryBuilder.append(" and gpor.flatInfo.projectInfo.projectId = :projectCode ");

			if (StringUtils.isNotBlank(block))
				queryBuilder.append(" and gpor.flatInfo.blok = :block ");

			if (StringUtils.isNotBlank(flatNo))
				queryBuilder.append(" and gpor.flatInfo.daireNo = :flatNo ");

			if (StringUtils.isNotBlank(isin))
				queryBuilder.append(" and gpor.isinMicInfo.isin.isin = :isin ");

			queryBuilder.append(" order by gpor.flatInfo, gpor.opDate");

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_OP_STAT, ErecConstants.OP_STAT_GIRIS_ONAY);

			if (StringUtils.isNotBlank(projectCode))
				query.setParameter(QUERY_PARAM_PROJECT_CODE, projectCode);

			if (StringUtils.isNotBlank(block))
				query.setParameter(QUERY_PARAM_BLOCK, block);

			if (StringUtils.isNotBlank(flatNo))
				query.setParameter(QUERY_PARAM_FLAT_NO, flatNo);

			if (StringUtils.isNotBlank(isin))
				query.setParameter(QUERY_PARAM_ISIN, isin);

			query.setParameter(QUERY_PARAM_MBR_OID, member.getObjid());

			GmsPrimaryObligationRequest gpor;
			String tempAccNo = "";
			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				gpor = (GmsPrimaryObligationRequest) list.get(i)[0];
				tempAccNo = String.valueOf(list.get(i)[1]);
				outBag.put(PARAM_KEY_REQUEST, i, PARAM_KEY_OBJID, gpor.getObjid());
				outBag.put(PARAM_KEY_REQUEST, i, PARAM_KEY_YK_APPLICATION_DATE, MKKDateTimeUtil.formatAsDateTimeDot(gpor.getRequestDate()));
				outBag.put(PARAM_KEY_REQUEST, i, PARAM_KEY_APPLICATION_DATE, MKKDateTimeUtil.formatAsDateTimeDot(gpor.getOpDate()));
				outBag.put(PARAM_KEY_REQUEST, i, PARAM_KEY_ISIN, gpor.getIsinMicInfo().getIsin().getIsin());
				outBag.put(PARAM_KEY_REQUEST, i, PARAM_KEY_BLOCK, gpor.getFlatInfo().getBlok());
				outBag.put(PARAM_KEY_REQUEST, i, PARAM_KEY_FLOOR, gpor.getFlatInfo().getKatNo());
				outBag.put(PARAM_KEY_REQUEST, i, PARAM_KEY_NO, gpor.getFlatInfo().getDaireNo());
				outBag.put(PARAM_KEY_REQUEST, i, PARAM_KEY_SERTIFICATE_COUNT, String.valueOf(gpor.getFlatInfo().getSertifikaAdedi()));
				outBag.put(PARAM_KEY_REQUEST, i, PARAM_KEY_MEMBER, gpor.getMemberInfo().getMbrId());
				outBag.put(PARAM_KEY_REQUEST, i, PARAM_KEY_ACCOUNT_NUMBER, tempAccNo);
				outBag.put(PARAM_KEY_REQUEST, i, PARAM_KEY_FLAT_OBJID, gpor.getFlatInfo().getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_GS24_GET_ADDRESSES
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS24_GET_ADDRESSES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GS24_GET_ADDRESSES)
	public static CSBag getInvestorAdressesByAcount(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			SP spIn = new SP();
			spIn.put(PARAM_KEY_MEMBER_ID, inbag.get(PARAM_KEY_MEMBER_ID).toString());
			spIn.put(PARAM_KEY_ACC_NO, inbag.get(PARAM_KEY_ACCOUNT_NO).toString());
			spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			SP investorsSP = ServiceExecuter.execute(spIn);
			int investorCount = investorsSP.getSize(PARAM_KEY_LIST);

			spIn.clear();
			for (int i = 0; i < investorCount; i++) {

				outBag.put(PARAM_KEY_ADDRESSES, i, PARAM_KEY_ACCOUNT_NO, inbag.get(PARAM_KEY_ACCOUNT_NO).toString());
				outBag.put(PARAM_KEY_ADDRESSES, i, PARAM_KEY_MERNIS, investorsSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MERNIS));
				if (investorsSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_GERCEK_TUZEL).equals("R"))
					outBag.put(PARAM_KEY_ADDRESSES, i, PARAM_KEY_TITLE,
					        investorsSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME) + " " + investorsSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_LAST_NAME));
				else
					outBag.put(PARAM_KEY_ADDRESSES, i, PARAM_KEY_TITLE, investorsSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TITLE));

				spIn.put(PARAM_KEY_REGISTRY_NO, investorsSP.get(PARAM_KEY_LIST, i, PARAM_KEY_REG_NO).toString());
				spIn.put(PARAM_KEY_ADDRESS_TYPE, KSPConstants.ADRES_TURU_IS);
				spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_ADDRESS);
				
				SP adresses = serviceExecute(spIn);
				if (adresses != null) {
					String tel = adresses.getAsString(PARAM_KEY_TEL);
					String mobile = adresses.getAsString(PARAM_KEY_MOBILE);
					String email = "";

					if (StringUtils.isNotBlank(adresses.getAsString(PARAM_KEY_EMAIL1))) {
						email = adresses.getAsString(PARAM_KEY_EMAIL1);
					}
					else if (StringUtils.isNotBlank(adresses.getAsString(PARAM_KEY_EMAIL2))) {
						email = adresses.getAsString(PARAM_KEY_EMAIL2);
					}
					else if (StringUtils.isNotBlank(adresses.getAsString(PARAM_KEY_EMAIL3))) {
						email = adresses.getAsString(PARAM_KEY_EMAIL3);
					}

					outBag.put(PARAM_KEY_ADDRESSES, i, PARAM_KEY_PHONE, tel);
					outBag.put(PARAM_KEY_ADDRESSES, i, PARAM_KEY_MOBILE, mobile);
					outBag.put(PARAM_KEY_ADDRESSES, i, PARAM_KEY_EMAIL, email);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_GS24_APPROVE_PRIMARY_OBLIGATION_REQUEST
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS24_APPROVE_PRIMARY_OBLIGATION_REQUEST)
	public static CSBag approveRequest(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout = null;

		try {
			spout = createMessage(inbag, KSPConstants.GS, ErecConstants.PURPOSE_GS24_APPROVE_INV_FIRM_RESERVATION);

			SPUtil.copyCSBagIntoSP(inbag, spout);
			spout.put(PARAM_KEY_MBR_ID, CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spout.put(PARAM_KEY_MSG_ID_OID, spout.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			spout.setServiceName(MksServiceEnum.GS24_APPROVE_REQUEST);
			ServiceExecuter.execute(spout);

			createSuccessScreenMessage(outBag, spout.getAsString(PARAM_KEY_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;

	}

	/**
	 * MKK_GS24_REJECT_PRIMARY_OBLIGATION_REQUEST
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS24_REJECT_PRIMARY_OBLIGATION_REQUEST)
	public static CSBag rejectRequest(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout;

		try {
			spout = createMessage(inbag, KSPConstants.GS, ErecConstants.PURPOSE_GS24_CANCEL_INV_FIRM_RESERVATION);

			SPUtil.copyCSBagIntoSP(inbag, spout);
			spout.put(PARAM_KEY_MBR_ID, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			spout.put(PARAM_KEY_MSG_ID_OID, spout.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			spout.setServiceName(MksServiceEnum.GS24_REJECT_REQUEST);
			ServiceExecuter.execute(spout);

			createSuccessScreenMessage(outBag, spout.getAsString(PARAM_KEY_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static SP serviceExecute(SP spIn) {
		SP adresses = null;
		try {
			adresses = ServiceExecuter.execute(spIn);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.INFO, "GS24AU - Account Get Inv Adres servisinden hata alındı.");
		}
		return adresses;
	}

}