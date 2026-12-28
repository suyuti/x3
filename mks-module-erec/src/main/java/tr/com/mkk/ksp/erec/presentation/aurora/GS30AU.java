package tr.com.mkk.ksp.erec.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DED_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOCK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERTIFICATE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FLAT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FLOOR_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROSS_M2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTORS_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_NAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_CANCELATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NET_M2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJECT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJECT_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_INFO_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQ_INFO_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKN_VKN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BLOCK;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FLAT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_IHRACCI_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROJECT_CODE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequest;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author aaytar
 *
 */

public class GS30AU extends AuroraScreenUI {
	/**
	 * Service Name : MKK_LIST_PROJECT_REQUEST_INFO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_LIST_PROJECT_REQUEST_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_LIST_PROJECT_REQUEST_INFO)
	public static CSBag listProjectRequestInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opStat = inBag.existsBagKey(PARAM_KEY_OP_STAT) ? inBag.get(PARAM_KEY_OP_STAT).toString() : "";
			String projectCode = inBag.existsBagKey(PARAM_KEY_PROJECT_CODE) ? inBag.get(PARAM_KEY_PROJECT_CODE).toString() : "";
			String block = inBag.existsBagKey(PARAM_KEY_BLOCK) ? inBag.get(PARAM_KEY_BLOCK).toString() : "";
			String flatNo = inBag.existsBagKey(PARAM_KEY_FLAT_NO) ? inBag.get(PARAM_KEY_FLAT_NO).toString() : "";
			String isin = inBag.existsBagKey(PARAM_KEY_ISIN) ? inBag.get(PARAM_KEY_ISIN).toString() : "";
			String mbrId = inBag.existsBagKey(PARAM_KEY_MBR_ID) ? inBag.get(PARAM_KEY_MBR_ID).toString() : "";
			String accNo = inBag.existsBagKey(PARAM_KEY_ACC_NO) ? inBag.get(PARAM_KEY_ACC_NO).toString() : "";
			String ihracci = inBag.existsBagKey(PARAM_KEY_IHRACCI) ? inBag.get(PARAM_KEY_IHRACCI).toString() : "";
			
			String GS22mbrId = inBag.existsBagKey("GS22_MBR_ID") ? inBag.get("GS22_MBR_ID").toString() : "";
			boolean isGS22 = inBag.existsBagKey("IS_GS22");

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select gpor, aim.mbrAccNo");
			queryBuilder.append(" from GmsPrimaryObligationRequest gpor, AccsInMbr aim ");
			queryBuilder.append(" where aim.account.objid = gpor.accIdOid ");

			if (StringUtils.isNotBlank(opStat))
				queryBuilder.append(" and gpor.opStat = :opStat ");

			if (StringUtils.isNotBlank(projectCode))
				queryBuilder.append(" and gpor.flatInfo.projectInfo.projectId = :projectCode ");

			if (StringUtils.isNotBlank(block))
				queryBuilder.append(" and gpor.flatInfo.blok = :block ");

			if (StringUtils.isNotBlank(flatNo))
				queryBuilder.append(" and gpor.flatInfo.daireNo = :flatNo ");

			if (StringUtils.isNotBlank(isin))
				queryBuilder.append(" and gpor.isinMicInfo.isin.isin = :isin ");

			if (StringUtils.isNotBlank(ihracci))
				queryBuilder.append(" and gpor.isinMicInfo.isin.mbrIdOid = :ihracciOid ");

			if((StringUtils.isNotBlank(mbrId)) || (isGS22 && StringUtils.isNotBlank(GS22mbrId)))
				queryBuilder.append(" and gpor.memberInfo.mbrId = :mbrId ");

			if (StringUtils.isNotBlank(accNo))
				queryBuilder.append(" and gpor.accIdOid = :accIdOid ");

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			if (StringUtils.isNotBlank(opStat))
				query.setParameter(QUERY_PARAM_OP_STAT, opStat);

			if (StringUtils.isNotBlank(projectCode))
				query.setParameter(QUERY_PARAM_PROJECT_CODE, projectCode);

			if (StringUtils.isNotBlank(block))
				query.setParameter(QUERY_PARAM_BLOCK, block);

			if (StringUtils.isNotBlank(flatNo))
				query.setParameter(QUERY_PARAM_FLAT_NO, flatNo);

			if (StringUtils.isNotBlank(isin))
				query.setParameter(QUERY_PARAM_ISIN, isin);

			if (StringUtils.isNotBlank(ihracci)) {
				Member member = new MemberModel().findByMbrId(ihracci);
				query.setParameter(QUERY_PARAM_IHRACCI_OID, member.getObjid());
			}

			if (StringUtils.isNotBlank(mbrId))
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			else if(isGS22 && StringUtils.isNotBlank(GS22mbrId))
				query.setParameter(QUERY_PARAM_MBR_ID, GS22mbrId);

			if (StringUtils.isNotBlank(accNo))
				query.setParameter(QUERY_PARAM_ACC_ID_OID, ErecUtil.getAccountOid(mbrId, accNo));

			GmsPrimaryObligationRequest gpor;
			String tempAccNo = "";
			List<Object[]> list = query.list();
			SP invSP = new SP();
			for (int i = 0; i < list.size(); i++) {
				gpor = (GmsPrimaryObligationRequest) list.get(i)[0];
				tempAccNo = String.valueOf(list.get(i)[1]);
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_PROJECT_NAME, gpor.getFlatInfo().getProjectInfo().getProjectName());
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_ISIN_CODE, gpor.getIsinMicInfo().getIsin().getIsin());
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_BLOCK, gpor.getFlatInfo().getBlok());
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_FLOOR_NO, gpor.getFlatInfo().getKatNo());
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_FLAT_NO, gpor.getFlatInfo().getDaireNo());
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_GROSS_M2, String.valueOf(gpor.getFlatInfo().getBrutMetre()));
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_NET_M2, String.valueOf(gpor.getFlatInfo().getNetMetre()));
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_CERTIFICATE_COUNT, String.valueOf(gpor.getFlatInfo().getSertifikaAdedi()));
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_REQUEST_COUNT, "");
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_MBR_ID, gpor.getMemberInfo().getMbrId());
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_ACC_NO, tempAccNo);
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_REQUEST_DATE, MKKDateTimeUtil.formatAsDateWithHourMinuteDot(gpor.getRequestDate()));
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_OBJID, gpor.getObjid());

				invSP.put(PARAM_KEY_MEMBER_ID, gpor.getMemberInfo().getMbrId());
				invSP.put(PARAM_KEY_ACC_NO, tempAccNo);
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_INV_NAME_TITLE, ErecUtil.getInvestorsName(invSP).getAsString(PARAM_KEY_INVESTORS_NAME));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_GM30_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GM30_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout = new SP();

		try {
			String purpose = ErecConstants.PURPOSE_GS30_NEW_REQ_WITHDRAW;

			SP messageSP = createMessage(inBag, KSPConstants.GS, purpose);
			SPUtil.copyCSBagIntoSP(inBag, spout);
			spout.putAll(messageSP);
			boolean checkedRecordExists = false;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_REQ_INFO_LIST); i++) {
				if (inBag.get(PARAM_KEY_REQ_INFO_LIST, i, PARAM_KEY_CHECK).toString().equals("1")) {
					spout.setServiceName(MksServiceEnum.GM30_PROCESS_WITHDRAW_REQUEST);
					spout.put(PARAM_KEY_MSG_ID_OID, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					spout.put(PARAM_KEY_MBR_ID, inBag.get(PARAM_KEY_REQ_INFO_LIST, i, PARAM_KEY_MBR_ID).toString());
					spout.put(PARAM_KEY_ACC_NO, inBag.get(PARAM_KEY_REQ_INFO_LIST, i, PARAM_KEY_ACC_NO).toString());
					spout.put(PARAM_KEY_RCV_MBR_ID, inBag.get(PARAM_KEY_REQ_INFO_LIST, i, PARAM_KEY_RCV_MBR_ID).toString());
					spout.put(PARAM_KEY_RCV_ACC_NO, inBag.get(PARAM_KEY_REQ_INFO_LIST, i, PARAM_KEY_RCV_ACC_NO).toString());
					spout.put(PARAM_KEY_REQUEST_OID, inBag.get(PARAM_KEY_REQ_INFO_LIST, i, PARAM_KEY_OBJID).toString());
					spout.put(PARAM_KEY_TCKN_VKN, inBag.get(PARAM_KEY_REQ_INFO_LIST, i, PARAM_KEY_TCKN_VKN).toString());
					spout.put(PARAM_KEY_DED_AMOUNT, inBag.get(PARAM_KEY_REQ_INFO_LIST, i, PARAM_KEY_DED_AMOUNT).toString());
					spout = ServiceExecuter.execute(spout);

					boolean hasApprovementPrivilage = hasPrivilage(inBag, KSPConstants.GS, ErecConstants.PURPOSE_GS32_APPROVE_REQ_WITHDRAW);

					if (hasApprovementPrivilage) {
						approveWithDraw(spout, inBag, messageSP);
					}

					checkedRecordExists = true;
				}
			}

			if (!checkedRecordExists)
				ExceptionHandler.throwCSException("İşleme devam edebilmek için lütfen kayıt seçiniz.");

			createSuccessScreenMessage(outBag, messageSP.getAsString(PARAM_KEY_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static void approveWithDraw(SP spIn, CSBag inBag, SP messageSP) throws CSException {
		try {
			spIn.putAll(messageSP);
			spIn.put(PARAM_KEY_NEW_OP_STAT, KSPConstants.ORDER_STATUE_CONFIRM);
			spIn.put(PARAM_KEY_OLD_OP_STAT, KSPConstants.ORDER_STATUE_ENTER);
			spIn.put(PARAM_KEY_MSG_ID_OID, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			spIn.remove(PARAM_KEY_MSG_FUNCTION_OID);
			spIn.put(PARAM_KEY_PURPOSE, ErecConstants.PURPOSE_GS32_APPROVE_REQ_WITHDRAW);
			if (inBag.existsBagKey(PARAM_KEY_LAST_CANCELATION_DATE)) {
				spIn.put(PARAM_KEY_LAST_CANCELATION_DATE, inBag.get(PARAM_KEY_LAST_CANCELATION_DATE).toString());
			}
			spIn.setServiceName(MksServiceEnum.GM30_APPROVE_WITHDRAW_REQUEST);
			ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}

}