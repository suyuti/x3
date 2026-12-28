package tr.com.mkk.ksp.erec.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOCK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERTIFICATE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FLAT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FLOOR_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROSS_M2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTORS_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_NAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_CANCELATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NET_M2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJECT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJECT_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_INFO_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DED_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ARACI_KURUM;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BLOCK;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FLAT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROJECT_CODE;

import java.math.BigDecimal;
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
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequest;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationWithdraw;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aaytar
 *
 */

public class GS32AU extends AuroraScreenUI {

	/**
	 * MKK_GM32_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GM32_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout = new SP();
		String processType = "";
		try {
			processType = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();
			String purpose = "";
			String oldOpStat = "";
			if (inBag.existsBagKey(PARAM_KEY_LAST_CANCELATION_DATE)) {
				spout.put(PARAM_KEY_LAST_CANCELATION_DATE, inBag.get(PARAM_KEY_LAST_CANCELATION_DATE).toString());
			}
			boolean onay = true;
			if (StringUtils.equals(KSPConstants.ORDER_STATUE_CONFIRM, processType)) {
				purpose = ErecConstants.PURPOSE_GS32_APPROVE_REQ_WITHDRAW;
				oldOpStat = KSPConstants.ORDER_STATUE_ENTER;
			}
			else if (StringUtils.equals(KSPConstants.ORDER_STATUE_FIRST_ACCEPT, processType)) {
				purpose = ErecConstants.PURPOSE_GS34_FIRST_ACCEPT_REQ_WITHDRAW;
				oldOpStat = KSPConstants.ORDER_STATUE_CONFIRM;
			}
			else if (StringUtils.equals(KSPConstants.ORDER_STATUE_COMPLETED, processType)) {
				purpose = ErecConstants.PURPOSE_GS36_ACCEPT_REQ_WITHDRAW;
				oldOpStat = KSPConstants.ORDER_STATUE_FIRST_ACCEPT;
			}
			else if (StringUtils.equals(KSPConstants.ORDER_STATUE_CANCEL, processType)) {
				purpose = ErecConstants.PURPOSE_GS32_CANCEL_REQ_WITHDRAW;
				oldOpStat = KSPConstants.ORDER_STATUE_ENTER;
				onay = false;
			}
			else if (StringUtils.equals(KSPConstants.ORDER_STATUE_ENTER, processType)) {
				purpose = ErecConstants.PURPOSE_GS34_CANCEL_REQ_WITHDRAW;
				oldOpStat = KSPConstants.ORDER_STATUE_CONFIRM;
				onay = false;
			}
			else if (StringUtils.equals(KSPConstants.ORDER_STATUE_COMPLETED_CANCEL, processType)) {
				purpose = ErecConstants.PURPOSE_GS36_CANCEL_REQ_WITHDRAW;
				processType = KSPConstants.ORDER_STATUE_CONFIRM;
				oldOpStat = KSPConstants.ORDER_STATUE_FIRST_ACCEPT;
				onay = false;
			}
			SP messageSP = createMessage(inBag, KSPConstants.GS, purpose);
			SPUtil.copyCSBagIntoSP(inBag, spout);
			spout.put(PARAM_KEY_NEW_OP_STAT, processType);
			spout.put(PARAM_KEY_OLD_OP_STAT, oldOpStat);
			spout.putAll(messageSP);
			boolean checkedRecordExists = false;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_LIST); i++) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_CHECK).toString().equals("1")) {
					spout.put(PARAM_KEY_MSG_ID_OID, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					spout.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID).toString());
					spout.put(PARAM_KEY_DED_AMOUNT, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_DED_AMOUNT).toString());
					if (onay)
						spout.setServiceName(MksServiceEnum.GM30_APPROVE_WITHDRAW_REQUEST);
					else
						spout.setServiceName(MksServiceEnum.GM30_CANCEL_WITHDRAW_REQUEST);
					ServiceExecuter.execute(spout);
					checkedRecordExists = true;
				}
			}

			if (!checkedRecordExists)
				ExceptionHandler.throwCSException("İşleme devam edebilmek için lütfen kayıt seçiniz.");

			if (StringUtils.equals(KSPConstants.ORDER_STATUE_FIRST_ACCEPT, processType)) {
				boolean hasApprovementPrivilage = hasPrivilage(inBag, KSPConstants.GS, ErecConstants.PURPOSE_GS36_ACCEPT_REQ_WITHDRAW);

				try {
					if (hasApprovementPrivilage) {
						spout.put(PARAM_KEY_NEW_OP_STAT, KSPConstants.ORDER_STATUE_COMPLETED);
						spout.put(PARAM_KEY_OLD_OP_STAT, KSPConstants.ORDER_STATUE_FIRST_ACCEPT);
						spout.remove(PARAM_KEY_MSG_FUNCTION_OID);
						spout.put(PARAM_KEY_PURPOSE, ErecConstants.PURPOSE_GS36_ACCEPT_REQ_WITHDRAW);
						spout.setServiceName(MksServiceEnum.GM30_APPROVE_WITHDRAW_REQUEST);
						ServiceExecuter.execute(spout);
					}
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.INFO, "GS30 otomatik onay islemi hatali sonuclandi.");
				}
			}

			createSuccessScreenMessage(outBag, spout.getAsString(PARAM_KEY_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_GM32_LIST_OBL_WITH_DRAW_INFO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GM32_LIST_OBL_WITH_DRAW_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GM32_LIST_OBL_WITH_DRAW_INFO)
 public static CSBag listOblWithDrawInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opStat = inBag.existsBagKey(PARAM_KEY_STATE) ? inBag.get(PARAM_KEY_STATE).toString() : "";
			String projectCode = inBag.existsBagKey(PARAM_KEY_PROJECT_CODE) ? inBag.get(PARAM_KEY_PROJECT_CODE).toString() : "";
			String block = inBag.existsBagKey(PARAM_KEY_BLOCK) ? inBag.get(PARAM_KEY_BLOCK).toString() : "";
			String flatNo = inBag.existsBagKey(PARAM_KEY_FLAT_NO) ? inBag.get(PARAM_KEY_FLAT_NO).toString() : "";
			String isin = inBag.existsBagKey(PARAM_KEY_ISIN) ? inBag.get(PARAM_KEY_ISIN).toString() : "";
			String mbrId = inBag.existsBagKey(PARAM_KEY_MBR_ID) ? inBag.get(PARAM_KEY_MBR_ID).toString() : "";
			String accNo = inBag.existsBagKey(PARAM_KEY_ACC_NO) ? inBag.get(PARAM_KEY_ACC_NO).toString() : "";
			String state = inBag.existsBagKey(PARAM_KEY_STATE) ? inBag.get(PARAM_KEY_STATE).toString() : "";
			String araciKurum = inBag.existsBagKey(PARAM_KEY_SENDER_MEMBER) ? inBag.get(PARAM_KEY_SENDER_MEMBER).toString() : "";

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select gpor, gpow ,m.mbrId ,aim.mbrAccNo ,aim2.mbrAccNo");
			queryBuilder.append(" from GmsPrimaryObligationRequest gpor,GmsPrimaryObligationWithdraw gpow ,Member m ,AccsInMbr aim, AccsInMbr aim2 ");
			queryBuilder.append(" where  gpow.primaryOblReq = gpor.objid and m.objid = gpow.mbrIdOid and aim.account.objid = gpow.csdAccIdOid  and aim2.account.objid = gpor.accIdOid");

			if (StringUtils.isNotBlank(opStat))
				queryBuilder.append(" and gpow.opStat = :opStat ");

			if (StringUtils.isNotBlank(projectCode))
				queryBuilder.append(" and gpor.flatInfo.projectInfo.projectId = :projectCode ");

			if (StringUtils.isNotBlank(block))
				queryBuilder.append(" and gpor.flatInfo.blok = :block ");

			if (StringUtils.isNotBlank(flatNo))
				queryBuilder.append(" and gpor.flatInfo.daireNo = :flatNo ");

			if (StringUtils.isNotBlank(isin))
				queryBuilder.append(" and gpor.isinMicInfo.isin.isin = :isin ");

			if (StringUtils.isNotBlank(araciKurum))
				queryBuilder.append(" and aim.memberByMbrIdOid.mbrId = :araciKurum ");

			if (StringUtils.isNotBlank(mbrId))
				queryBuilder.append(" and m.mbrId = :mbrId ");

			if (StringUtils.isNotBlank(accNo))
				queryBuilder.append(" and gpow.csdAccIdOid = :accIdOid ");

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

			if (StringUtils.isNotBlank(araciKurum))
				query.setParameter(QUERY_PARAM_ARACI_KURUM, araciKurum);

			if (StringUtils.isNotBlank(mbrId))
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);

			if (StringUtils.isNotBlank(accNo))
				query.setParameter(QUERY_PARAM_ACC_ID_OID, ErecUtil.getAccountOid(mbrId, accNo));

			if (StringUtils.isNotBlank(state))
				query.setParameter(QUERY_PARAM_OP_STAT, state);

			GmsPrimaryObligationRequest gpor;
			GmsPrimaryObligationWithdraw gpow;
			String tempAccNo = "";
			String rcvMbr = "";
			String rcvAccNo = "";
			List<Object[]> list = query.list();
			SP invSP = new SP();

			for (int i = 0; i < list.size(); i++) {
				gpor = (GmsPrimaryObligationRequest) list.get(i)[0];
				gpow = (GmsPrimaryObligationWithdraw) list.get(i)[1];
				rcvMbr = String.valueOf(list.get(i)[2]);
				rcvAccNo = String.valueOf(list.get(i)[3]);
				tempAccNo = String.valueOf(list.get(i)[4]);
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
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_RCV_MBR_ID, rcvMbr);
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_RCV_ACC_NO, rcvAccNo);
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_REQUEST_DATE, MKKDateTimeUtil.formatAsDateWithHourMinuteDot(gpor.getRequestDate()));
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_OBJID, gpow.getObjid());
				invSP.put(PARAM_KEY_MEMBER_ID, StringUtils.isNotBlank(rcvMbr) ? rcvMbr : gpor.getMemberInfo().getMbrId());
				invSP.put(PARAM_KEY_ACC_NO, StringUtils.isNotBlank(rcvAccNo) ? rcvAccNo : tempAccNo);
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_INV_NAME_TITLE, ErecUtil.getInvestorsName(invSP).getAsString(PARAM_KEY_INVESTORS_NAME));
				outBag.put(PARAM_KEY_REQUEST_INFO_LIST, i, PARAM_KEY_DED_AMOUNT, gpow.getDedAmount() != null ? gpow.getDedAmount().toString() : "");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}