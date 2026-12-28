package tr.com.mkk.ksp.erec.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_APP_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BLOCK;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BLOK;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DAIRE_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FLAT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_KAT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MIC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROJECT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROJECT_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROJECT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROJE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REQUEST_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TALI_EDIM_ODEME_TARIHI;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.NoResultException;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.GmsParamMappingsModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.erec.orm.GmsCouponDesc;
import tr.com.mkk.ksp.erec.orm.GmsDesc;
import tr.com.mkk.ksp.erec.orm.GmsFlatDescription;
import tr.com.mkk.ksp.erec.orm.GmsOperationLogs;
import tr.com.mkk.ksp.erec.orm.GmsParamMappings;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequest;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequestLog;
import tr.com.mkk.ksp.erec.orm.GmsProjectDescription;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Erec)
public class ErecUtil {

	public static SP getMemberFromId(String mbrId) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		spIn.put(PARAM_KEY_MEMBER_ID, mbrId);
		return ServiceExecuter.execute(spIn);
	}

	public static String getAccountOid(String mbrId, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put(PARAM_KEY_MEMBER_ID, mbrId);
		spIn.put(PARAM_KEY_ACC_NO, accNo);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey(PARAM_KEY_ACC_OID))
			return spOut.getAsString(PARAM_KEY_ACC_OID);
		return null;
	}

	public static SP getAccountSP(String accIdOid) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		tempSp.put(PARAM_KEY_OID, accIdOid);
		return ServiceExecuter.execute(tempSp);
	}

	/**
	 * OR40 ISIN MIC Geçerlilik kontrolü
	 */
	public static String validateISIN(String isin, String mic, String userType, String msgType, String msgFunc) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		isinSP.put(PARAM_KEY_ISIN, isin);
		isinSP.put(PARAM_KEY_MIC, mic);
		isinSP.put(PARAM_KEY_USER_TYPE, userType);
		isinSP.put(PARAM_KEY_MSG_TYPE, msgType);
		isinSP.put(PARAM_KEY_MSG_FUNCTION, msgFunc);

		return ServiceExecuter.execute(isinSP).getAsString(PARAM_KEY_ISIN_MIC_OID);
	}

	/**
	 * OR44 Üye Geçerlilik kontrolü yapar.
	 * 
	 * @param userType
	 * @param memberID
	 * @param msgType
	 * @param msgFunction
	 * @param SendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String validateMember(String userType, String memberID, String msgType, String msgFunction, String sendReceive, String mbrIdOid)
	        throws KSPException {
		SP mbrSP = new SP();
		if (StringUtils.isEmpty(mbrIdOid))
			mbrSP.put(PARAM_KEY_MEMBER_ID, memberID);
		else
			mbrSP.put(PARAM_KEY_MBR_OID, mbrIdOid);
		mbrSP.put(PARAM_KEY_USER_TYPE, userType);
		mbrSP.put(PARAM_KEY_MSG_TYPE, msgType);
		mbrSP.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
		mbrSP.put(PARAM_KEY_SEND_OR_RECEIVE, sendReceive);
		mbrSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);

		return ServiceExecuter.execute(mbrSP).getAsString(PARAM_KEY_MBR_OID);

	}

	/**
	 * OR46 Hesap Geçerlilik kontrolü yapar.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param MemberID
	 * @param AccNo
	 * @param SendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String validateAccount(String userType, String msgType, String msgFunction, String memberId, String accNo, String accOid, String sendReceive)
	        throws KSPException {
		SP accSP = new SP();
		accSP.put(PARAM_KEY_MEMBER_ID, memberId);
		accSP.put(PARAM_KEY_USER_TYPE, userType);
		accSP.put(PARAM_KEY_SEND_OR_RECEIVE, sendReceive);
		accSP.put(PARAM_KEY_MSG_TYPE, msgType);
		accSP.put(PARAM_KEY_MSG_FUNCTION, msgFunction);

		if (StringUtils.isEmpty(accNo) && StringUtils.isEmpty(accOid))
			throw new KSPException(ErrorConstants.OR46_errorCode);

		if (StringUtils.isNotEmpty(accNo))
			accSP.put(PARAM_KEY_ACC_NO, accNo);

		if (StringUtils.isNotEmpty(accOid))
			accSP.put(PARAM_KEY_ACC_OID, accOid);

		accSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);

		return ServiceExecuter.execute(accSP).getAsString(PARAM_KEY_ACC_OID);
	}

	public static String validateAccount(String userType, String msgType, String msgFunction, String memberId, String accNo, String sendReceive)
	        throws KSPException {
		return validateAccount(userType, msgType, msgFunction, memberId, accNo, null, sendReceive);
	}

	/**
	 * Bildirim Sistemini çağıran servistir.
	 * 
	 * @param spin,orderIndex,errorCode,errorDescription
	 * @return void
	 * @throws KSPException
	 */

	public static void makeNotification(SP spin, String orderIndex,
	        String errorCode, String errorDescription, boolean newTx) throws KSPException {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put(PARAM_KEY_ORDER_INDEX, orderIndex);
		spNotification.put(PARAM_KEY_ERROR_CODE, errorCode);
		spNotification.put(PARAM_KEY_ERROR_DETAILS, errorDescription);

		if (newTx)
			ServiceExecuter.executeInNewTx(spNotification);
		else
			ServiceExecuter.execute(spNotification);

	}

	public static BigDecimal getBalance(String mbrIdOid, String accOid, String isinMicOid, String subAccountOid, String addDefCodeOid) throws KSPException {
		SP spIn = new SP();
		BigDecimal balance = new BigDecimal(0);
		try {
			spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			spIn.put(PARAM_KEY_MBR_ID_OID, mbrIdOid);
			spIn.put(PARAM_KEY_ACCOUNT_OID, accOid);
			spIn.put(PARAM_KEY_ISINMIC_OID, isinMicOid);
			spIn.put(PARAM_KEY_SUBACCOUNT_OID, subAccountOid);
			spIn.put(PARAM_KEY_ADD_DEF_CODE_OID, addDefCodeOid);

			SP spOut = ServiceExecuter.execute(spIn);
			if (spOut.existsKey(PARAM_KEY_TOTAL_BALANCE))
				balance = spOut.get(PARAM_KEY_TOTAL_BALANCE).toBigDecimal();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return balance;
	}

	@SuppressWarnings("unchecked")
	public static Map<String, Integer> getFlatRequestCountMap(String projectCode, String isinCode, String mbrId, String accNo, String block, String flatNo) throws KSPException {
		HashMap<String, Integer> flatReqCountMap = new HashMap<>();

		try {
			String accNoOid = "";

			if (StringUtils.isNotBlank(mbrId) && StringUtils.isNotBlank(accNo))
				accNoOid = ErecUtil.getAccountOid(mbrId, accNo);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select reqInfo.flatInfo.objid, count(*)");
			queryBuilder.append("  from GmsPrimaryObligationRequest reqInfo");
			queryBuilder.append(" where reqInfo.flatInfo.rezerveDurumu <> 'Y'");
			queryBuilder.append("   and reqInfo.opStat in ('ON','KG','RG','IG','KO')");

			if (StringUtils.isNotBlank(projectCode))
				queryBuilder.append(" and reqInfo.flatInfo.projectInfo.projectId = :projectCode");

			if (StringUtils.isNotBlank(isinCode))
				queryBuilder.append(" and reqInfo.isinMicInfo.isin.isin = :isinCode");

			if (StringUtils.isNotBlank(mbrId))
				queryBuilder.append(" and reqInfo.memberInfo.mbrId = :mbrId");

			if (StringUtils.isNotBlank(accNoOid))
				queryBuilder.append(" and reqInfo.accIdOid = :accNoOid");

			if (StringUtils.isNotBlank(block))
				queryBuilder.append(" and reqInfo.flatInfo.blok = :block");

			if (StringUtils.isNotBlank(flatNo))
				queryBuilder.append(" and reqInfo.flatInfo.daireNo = :flatNo");

			queryBuilder.append(" group by reqInfo.flatInfo.objid");

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			if (StringUtils.isNotBlank(projectCode))
				query.setParameter(QUERY_PARAM_PROJECT_CODE, projectCode);

			if (StringUtils.isNotBlank(isinCode))
				query.setParameter(QUERY_PARAM_ISIN_CODE, isinCode);

			if (StringUtils.isNotBlank(mbrId))
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);

			if (StringUtils.isNotBlank(accNoOid))
				query.setParameter(QUERY_PARAM_ACC_NO_OID, accNoOid);

			if (StringUtils.isNotBlank(block))
				query.setParameter(QUERY_PARAM_BLOCK, block);

			if (StringUtils.isNotBlank(flatNo))
				query.setParameter(QUERY_PARAM_FLAT_NO, flatNo);

			List<Object[]> flatReqCountList = query.list();

			Object[] rowObj;
			for (int i = 0; i < flatReqCountList.size(); i++) {
				rowObj = flatReqCountList.get(i);
				flatReqCountMap.put(String.valueOf(rowObj[0]), Integer.parseInt(String.valueOf(rowObj[1])));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return flatReqCountMap;
	}

	/**
	 * PROJE ve ISIN bilgisine bağlı GMS_DESC kaydını bulur.
	 */
	@SuppressWarnings({ "unchecked" })
	public static GmsDesc getGMSIsinDetails(String projectCode, String isinCode, String[] opStatList, String opType) throws KSPException {
		List<GmsDesc> descIter = null;
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select gmsDesc");
			queryBuilder.append("  from GmsDesc gmsDesc, GmsProjectDescription project, Isin isin");
			queryBuilder.append(" where gmsDesc.projeOid = project.objid");
			queryBuilder.append("   and gmsDesc.isinOid = isin.objid");
			queryBuilder.append("   and project.projectId = :projectCode");
			queryBuilder.append("   and isin.isin = :isinCode");
			if (!"".equals(opType))
				queryBuilder.append("   and gmsDesc.opType = :opType");
			if (null != opStatList && opStatList.length > 0) {
				queryBuilder.append("   and gmsDesc.opStat in (:opStatList)");
			}

			Query<GmsDesc> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_ISIN_CODE, isinCode);
			query.setParameter(QUERY_PARAM_PROJECT_CODE, projectCode);
			if (!"".equals(opType))
				query.setParameter(QUERY_PARAM_OP_TYPE, opType);
			if (null != opStatList && opStatList.length > 0) {
				query.setParameterList(QUERY_PARAM_OP_STAT_LIST, opStatList);
			}

			descIter = query.list();
			if (!descIter.isEmpty())
				return descIter.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP createInstruction(
	        String sdrMbrOid, String rcvMbrOid,
	        String sdrAccOid, String rcvAccOid,
	        String sdrSubAccOid, String rcvSubAccOid,
	        String isinMicOid,
	        String addDefCodeOid,
	        BigDecimal amount,
	        String instCode,
	        String msgIdOid, String msgSeqNo,
	        String instStatus) throws KSPException {

		MKKDateTime startTime = new MKKDateTime(false);
		MKKDateTime endTime = new MKKDateTime(KSPConstants.DEFAULT_INST_END_TIME);

		return createInstruction(null, sdrMbrOid, rcvMbrOid, sdrAccOid, rcvAccOid, sdrSubAccOid, rcvSubAccOid, isinMicOid, addDefCodeOid, amount, instCode, msgIdOid, msgSeqNo, instStatus, null,
		        startTime, endTime);
	}

	public static SP createInstruction(
	        String date,
	        String sdrMbrOid, String rcvMbrOid,
	        String sdrAccOid, String rcvAccOid,
	        String sdrSubAccOid, String rcvSubAccOid,
	        String isinMicOid,
	        String addDefCodeOid,
	        BigDecimal amount,
	        String instCode,
	        String msgIdOid, String msgSeqNo,
	        String instStatus,
	        BigDecimal priority,
	        MKKDateTime startTime, MKKDateTime endTime) throws KSPException {
		try {

			String talimatId = HibernateUtil.sequenceGenerator(PARAM_KEY_SEQ_INSTRUCTION_ID);

			MKKDateTime startDate = new MKKDateTime(true);
			if (StringUtils.isNotBlank(date)) {
				MKKDateTime valorDate = new MKKDateTime(date);
				if (MKKDateTimeUtil.isBeforeDate(startDate, valorDate))
					startDate = valorDate;
			}

			String startDateStr = startDate.toDateString();

			SP instSp = new SP();
			instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			instSp.put(PARAM_KEY_MKK_INST_CODE, instCode);
			instSp = ServiceExecuter.execute(instSp);
			String instCodeOid = instSp.getAsString(PARAM_KEY_MKK_INST_CODE_OID);

			if (priority == null)
				priority = new BigDecimal("50");

			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			spIn.put(PARAM_KEY_MKK_INST_ID, talimatId);
			spIn.put(PARAM_KEY_MKK_INST_SEQ_NO, Integer.toString(1));
			spIn.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
			spIn.put(PARAM_KEY_MKK_INST_DATE, new MKKDateTime(true).toDateString());
			spIn.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
			spIn.put(PARAM_KEY_MKK_INST_STATUS, instStatus);
			spIn.put(PARAM_KEY_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
			spIn.put(PARAM_KEY_MKK_INST_AMOUNT, amount);
			spIn.put(PARAM_KEY_MKK_INST_REMAINDER, amount);
			spIn.put(PARAM_KEY_MKK_INST_START_DATE, startDateStr);
			spIn.put(PARAM_KEY_MKK_INST_START_TIME, startTime.toString());
			spIn.put(PARAM_KEY_MKK_INST_END_DATE, startDateStr);
			spIn.put(PARAM_KEY_MKK_INST_END_TIME, endTime.toString());
			spIn.put(PARAM_KEY_MKK_INST_PIECED, KSPConstants.EVET);
			spIn.put(PARAM_KEY_MKK_INST_PRIORITY, priority);
			spIn.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, sdrMbrOid);
			spIn.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, rcvMbrOid);
			spIn.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, sdrAccOid);
			spIn.put(PARAM_KEY_MKK_INST_TO_ACC_OID, rcvAccOid);
			spIn.put(PARAM_KEY_MKK_INST_ISINMIC_OID, isinMicOid);
			spIn.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, sdrSubAccOid);
			spIn.put(PARAM_KEY_MKK_INST_TO_SUB_OID, rcvSubAccOid);
			spIn.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, new BigDecimal("0"));
			if (!msgSeqNo.equals(""))
				spIn.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, msgSeqNo);
			else
				spIn.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, "1");

			spIn.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);

			return ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("deprecation")
	public static boolean isPrimaryObligationRequestExists(String requestOid, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select 1 from GmsPrimaryObligationRequest request where request.objid = :requestOid and request.opStat = :opStat ");
			query.setParameter(QUERY_PARAM_REQUEST_OID, requestOid);
			query.setParameter(QUERY_PARAM_OP_STAT, opStat);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	public static SP getInvestorInfo(SP inSP) throws KSPException {
		SP outSP = new SP();
		SP accSP = new SP();
		SP invSP;
		String tckVkNo = null;
		StringBuilder memberTitle = new StringBuilder();
		String firstMemberTitle = "";
		String firstInvestorOid = "";
		int index = 0;

		try {

			tckVkNo = inSP.get(PARAM_KEY_MERNIS_TAXNO).toString();
			accSP.put(PARAM_KEY_MEMBER_ID, inSP.get(PARAM_KEY_MEMBER_ID).toString());
			accSP.put(PARAM_KEY_ACC_NO, inSP.get(PARAM_KEY_ACC_NO).toString());
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP = ServiceExecuter.execute(accSP);

			if (accSP.isEmpty()) {
				outSP.put(PARAM_KEY_HAS_INVESTOR, false);
				return outSP;
			}

			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
			invSP = ServiceExecuter.execute(accSP);

			outSP.putAll(invSP);
			outSP.put(PARAM_KEY_HAS_INVESTOR, false);

			if (invSP.getSize(PARAM_KEY_LIST) > 0) {

				for (int j = 0; j < invSP.getSize(PARAM_KEY_LIST); j++) {
					index++;
					if (StringUtils.equals(tckVkNo, invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_MERNIS)) ||
					        StringUtils.equals(tckVkNo, invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_TAX_NO))) {
						firstMemberTitle = invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_FIRST_NAME) + " " +
						        invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_LAST_NAME) + " " +
						        invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_TITLE);
						firstInvestorOid = invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_INV_OID);
						outSP.put(PARAM_KEY_HAS_INVESTOR, true);
					}
					else {
						memberTitle.append(invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_FIRST_NAME) + " " +
						        invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_LAST_NAME) + " " +
						        invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_TITLE));
						if (index > 1 && index < invSP.getSize(PARAM_KEY_LIST) - 1)
							memberTitle.append(",");
					}
				}
			}

			outSP.put(PARAM_KEY_ILK_AD_SOYAD_UNVAN, firstMemberTitle);

			if (index > 1)
				firstMemberTitle = firstMemberTitle + "," + memberTitle.toString();

			outSP.put(PARAM_KEY_AD_SOYAD_UNVAN, firstMemberTitle);
			accSP.clear();
			accSP.put(PARAM_KEY_INV_OID, firstInvestorOid);
			accSP.put(PARAM_KEY_ADRESS_CLASS, KSPConstants.ADRES_WEB);
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_INVESTOR);
			accSP = ServiceExecuter.execute(accSP);

			if (accSP.existsAndNotBlank(PARAM_KEY_OID)) {
				outSP.put(PARAM_KEY_ADDRESS, (accSP.existsAndNotBlank(PARAM_KEY_ADDRESS1) ? accSP.getAsString(PARAM_KEY_ADDRESS1) + " " : "") +
				        (accSP.existsAndNotBlank(PARAM_KEY_ADDRESS2) ? accSP.getAsString(PARAM_KEY_ADDRESS2) + " " : "") +
				        (accSP.existsAndNotBlank(PARAM_KEY_ADDRESS3) ? accSP.getAsString(PARAM_KEY_ADDRESS3) + " " : "") +
				        (accSP.existsAndNotBlank(PARAM_KEY_DISTRICT) ? accSP.getAsString(PARAM_KEY_DISTRICT) + " " : "") +
				        (accSP.existsAndNotBlank(PARAM_KEY_WARD) ? accSP.getAsString(PARAM_KEY_WARD) + " " : "") +
				        (accSP.existsAndNotBlank(PARAM_KEY_COUNTY_DESC) ? accSP.getAsString(PARAM_KEY_COUNTY_DESC) + " " : "") +
				        (accSP.existsAndNotBlank(PARAM_KEY_POSTAL_CODE) ? accSP.getAsString(PARAM_KEY_POSTAL_CODE) + " " : "") +
				        (accSP.existsAndNotBlank(PARAM_KEY_CITY_DESC) ? accSP.getAsString(PARAM_KEY_CITY_DESC) + " " : "") +
				        (accSP.existsAndNotBlank(PARAM_KEY_CITY_NAME) ? accSP.getAsString(PARAM_KEY_CITY_NAME) + " " : ""));

				if (accSP.existsAndNotBlank(PARAM_KEY_EMAIL1))
					outSP.put(PARAM_KEY_EMAIL, accSP.getAsString(PARAM_KEY_EMAIL1));
				else if (accSP.existsAndNotBlank(PARAM_KEY_EMAIL2))
					outSP.put(PARAM_KEY_EMAIL, accSP.getAsString(PARAM_KEY_EMAIL2));
				else if (accSP.existsAndNotBlank(PARAM_KEY_EMAIL3))
					outSP.put(PARAM_KEY_EMAIL, accSP.getAsString(PARAM_KEY_EMAIL3));
				else
					outSP.put(PARAM_KEY_EMAIL, "");
				if (accSP.existsAndNotBlank(PARAM_KEY_MOBILE))
					outSP.put(PARAM_KEY_TEL, accSP.getAsString(PARAM_KEY_MOBILE));
				else
					outSP.put(PARAM_KEY_TEL, accSP.getAsString(PARAM_KEY_TEL));
			}
			else {
				outSP.put(PARAM_KEY_ADDRESS, "");
				outSP.put(PARAM_KEY_EMAIL, "");
				outSP.put(PARAM_KEY_TEL, "");
			}

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		return outSP;
	}

	@SuppressWarnings("unchecked")
	public static SP getInvestorsName(SP spIn) throws CSException {
		SP spOut = new SP();
		Iterator<Address> addressIter = null;
		try {
			StringBuilder nameBuilder = new StringBuilder();
			boolean addressIsEmpy = true;

			String accNoOid = ErecUtil.getAccountOid(spIn.get(PARAM_KEY_MEMBER_ID).toString(), spIn.get(PARAM_KEY_ACC_NO).toString());

			Session session = HibernateUtil.getSession();

			if (accNoOid != null) {
				Query<Investor> query = session.createQuery("select accIdentity.investor from AccountIdentity as accIdentity where accIdentity.account.objid = :accNoOid");
				query.setParameter(QUERY_PARAM_ACC_NO_OID, accNoOid);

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

					if (addressIsEmpy) {
						Address address;
						addressIter = investor.getAddress().iterator();
						while (addressIter.hasNext()) {
							address = addressIter.next();
							if (StringUtils.isNotBlank(address.getEmail1()) || StringUtils.isNotBlank(address.getEmail2()) || StringUtils.isNotBlank(address.getEmail3())
							        || StringUtils.isNotBlank(address.getTel()) || StringUtils.isNotBlank(address.getMobile())) {
								addressIsEmpy = false;
								break;
							}
						}
					}

					HibernateUtil.evict(investor);
				}
			}

			spOut.put(PARAM_KEY_INVESTORS_NAME, StringUtils.removeEnd(nameBuilder.toString(), ","));
			spOut.put(PARAM_KEY_IS_ADDRESS_EMPTY, addressIsEmpy);
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	public static String getIsinOid(String isinCode) throws CSException {
		String isinOid = "";
		try {
			Query<Isin> query = null;
			Session session = HibernateUtil.getSession();

			query = session.createQuery(
			        "select isin " +
			                "from Isin as isin " +
			                "where isin.isin = :isinCode");

			query.setParameter(QUERY_PARAM_ISIN_CODE, isinCode);

			List<Isin> isinList = query.list();

			if (!isinList.isEmpty()) {
				isinOid = isinList.get(0).getObjid();
			}
			else
				throw new KSPException(ErrorConstants.H086_errorCode, "Isin bulunamadı!");

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return isinOid;
	}

	@SuppressWarnings({ "unchecked" })
	public static GmsFlatDescription getFlatDescription(String projectCode, String flat, String block, String floor) throws KSPException {
		Session session;
		GmsFlatDescription gmsFlatDescription = null;

		try {
			session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select gfd from GmsFlatDescription gfd ");
			queryBuilder.append(" where gfd.projectInfo.projectId=:projectId ");
			queryBuilder.append("   and gfd.daireNo=:daireNo");
			queryBuilder.append("   and gfd.blok=:blok ");
			queryBuilder.append("   and gfd.katNo=:katNo");

			Query<GmsFlatDescription> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_PROJECT_ID, projectCode);
			query.setParameter(QUERY_PARAM_DAIRE_NO, flat);
			query.setParameter(QUERY_PARAM_BLOK, block);
			query.setParameter(QUERY_PARAM_KAT_NO, floor);

			gmsFlatDescription = query.getSingleResult();

		}
		catch (NoResultException nre) {
			MkkLogger.log(MkkLevel.WARN, "GmsFlatDescription bilgisi bulunamamıştır. : ", nre);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return gmsFlatDescription;
	}

	@SuppressWarnings("unchecked")
	public static SP getFlatInfoList(String projectCode, String isinCode, String block, String flatNo, boolean isOnlySuitable) throws KSPException {
		SP spOut = new SP();
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select flatInfo, isin.isin");
			queryBuilder.append(" from GmsFlatDescription flatInfo, GmsDesc detail, Isin isin ");
			queryBuilder.append(" where flatInfo.projectInfo.objid = detail.projeOid ");
			queryBuilder.append("   and isin.objid = detail.isinOid ");
			queryBuilder.append("   and detail.opType = 'A' ");
			queryBuilder.append("   and detail.opStat = 'ON' ");

			if (isOnlySuitable)
				queryBuilder.append(" and flatInfo.rezerveDurumu <> 'Y'");

			if (StringUtils.isNotBlank(projectCode))
				queryBuilder.append(" and flatInfo.projectInfo.projectId = :projectCode");

			if (StringUtils.isNotBlank(isinCode))
				queryBuilder.append(" and isin.isin = :isinCode");

			if (StringUtils.isNotBlank(block))
				queryBuilder.append(" and flatInfo.blok = :block");

			if (StringUtils.isNotBlank(flatNo))
				queryBuilder.append(" and flatInfo.daireNo = :flatNo");

			queryBuilder.append(" order by flatInfo.projectInfo.projectName, isin.isin, flatInfo.blok, flatInfo.daireNo");

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			if (StringUtils.isNotBlank(projectCode))
				query.setParameter(QUERY_PARAM_PROJECT_CODE, projectCode);

			if (StringUtils.isNotBlank(isinCode))
				query.setParameter(QUERY_PARAM_ISIN_CODE, isinCode);

			if (StringUtils.isNotBlank(block))
				query.setParameter(QUERY_PARAM_BLOCK, block);

			if (StringUtils.isNotBlank(flatNo))
				query.setParameter(QUERY_PARAM_FLAT_NO, flatNo);

			String isinName = "";
			GmsFlatDescription flatInfo;
			Map<String, Integer> flatReqCountMap = new HashMap<>();

			List<Object[]> flatInfoList = query.list();

			int flatInfoListCount = flatInfoList.size();
			if (flatInfoListCount > 0)
				flatReqCountMap = ErecUtil.getFlatRequestCountMap(projectCode, isinCode, null, null, block, flatNo);

			for (int i = 0; i < flatInfoList.size(); i++) {
				flatInfo = (GmsFlatDescription) flatInfoList.get(i)[0];
				isinName = String.valueOf(flatInfoList.get(i)[1]);
				spOut.put(PARAM_KEY_FLAT_INFO_LIST, i, PARAM_KEY_FLAT_OID, flatInfo.getObjid());
				spOut.put(PARAM_KEY_FLAT_INFO_LIST, i, PARAM_KEY_PROJECT_NAME, flatInfo.getProjectInfo().getProjectName());
				spOut.put(PARAM_KEY_FLAT_INFO_LIST, i, PARAM_KEY_ISIN_CODE, isinName);
				spOut.put(PARAM_KEY_FLAT_INFO_LIST, i, PARAM_KEY_BLOCK, flatInfo.getBlok());
				spOut.put(PARAM_KEY_FLAT_INFO_LIST, i, PARAM_KEY_FLOOR_NO, flatInfo.getKatNo());
				spOut.put(PARAM_KEY_FLAT_INFO_LIST, i, PARAM_KEY_FLAT_NO, flatInfo.getDaireNo());
				spOut.put(PARAM_KEY_FLAT_INFO_LIST, i, PARAM_KEY_GROSS_M2, String.valueOf(flatInfo.getBrutMetre()));
				spOut.put(PARAM_KEY_FLAT_INFO_LIST, i, PARAM_KEY_NET_M2, String.valueOf(flatInfo.getNetMetre()));
				spOut.put(PARAM_KEY_FLAT_INFO_LIST, i, PARAM_KEY_CERTIFICATE_COUNT, String.valueOf(flatInfo.getSertifikaAdedi()));
				spOut.put(PARAM_KEY_FLAT_INFO_LIST, i, PARAM_KEY_RESERVE_STATUS, flatInfo.getRezerveDurumu());
				spOut.put(PARAM_KEY_FLAT_INFO_LIST, i, PARAM_KEY_REQUEST_COUNT, flatReqCountMap.get(flatInfo.getObjid()) != null ? flatReqCountMap.get(flatInfo.getObjid()) : 0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static boolean isStringNumeric(String code) {
		try {
			Integer.parseInt(code);
		}
		catch (NumberFormatException numberFormatException) {
			return false;
		}
		return true;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static GmsProjectDescription getProjectInfo(String projeKodu)
	        throws KSPException {
		Session session = null;
		GmsProjectDescription projectInfo;
		try {
			session = HibernateUtil.getSession();
			String str = ("select prj from GmsProjectDescription prj  where prj.projectId = :projeKodu ");

			Query q = session.createQuery(str);
			if (StringUtils.isNotEmpty(projeKodu)) {
				q.setParameter(QUERY_PARAM_PROJE_KODU, projeKodu);
			}

			List<GmsProjectDescription> list = q.list();
			if (!list.isEmpty()) {
				projectInfo = list.get(0);
				return projectInfo;
			}

		}
		catch (Exception e)

		{
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@MksService(serviceName = MksServiceEnum.CREATE_GMS_OPERATION_LOG)
	public static SP createGmsOperationLog(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		String logFieldName = spin.getAsString(PARAM_KEY_LOG_FIELD_NAME);
		String isinMicOid = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
		String msgIdOid = spin.getAsString(PARAM_KEY_MSG_ID_OID);
		String oldValue = spin.getAsString(PARAM_KEY_OLD_VALUE);
		String newValue = spin.getAsString(PARAM_KEY_NEW_VALUE);

		try {
			GmsParamMappings gmsParamMapping = new GmsParamMappingsModel().findGmsParamMappingByCode(logFieldName);
			session = HibernateUtil.getSession();
			GmsOperationLogs log = new GmsOperationLogs();
			log.setMsgIdOid(msgIdOid);
			log.setParamMapping(gmsParamMapping);
			log.setOpDate(new MKKDateTime().getDateTime());
			log.setIsinMicOid(isinMicOid);
			log.setOldValue(oldValue);
			log.setNewValue(newValue);
			session.save(log);
			session.flush();
			HibernateUtil.evict(log);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	@SuppressWarnings({ "unchecked" })
	public static IsinsMic getDefinedObj(String isin, String mic) throws KSPException {
		Session session = null;
		List<IsinsMic> isinMicList = null;
		IsinsMic isinMic = null;
		try {
			session = HibernateUtil.getSession();
			String str = "select isinmic from IsinsMic as isinmic where isinmic.isin.isin =:isin ";
			if (StringUtils.isNotEmpty(mic))
				str += "and isinmic.mic.mic =:mic";
			Query<IsinsMic> query = session.createQuery(str);
			query.setParameter(QUERY_PARAM_ISIN, isin);
			if (StringUtils.isNotEmpty(mic))
				query.setParameter(QUERY_PARAM_MIC, mic);
			query.setMaxResults(1);
			isinMicList = query.list();
			if (!isinMicList.isEmpty()) {
				isinMic = isinMicList.get(0);
			}
			HibernateUtil.evict(isinMic);
			return isinMic;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static SP findInstructionCallInvNotification(String instructionOid, String instCode, String mbrIdOid, String accIdOid) throws KSPException {
		try {
			SP spInstruction = new SP();
			spInstruction.put(PARAM_KEY_MKK_INST_OID, instructionOid);
			spInstruction.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_BY_OID);
			spInstruction = ServiceExecuter.execute(spInstruction);

			ErecUtil.callCreateInvNotification(instructionOid, spInstruction.getAsString(PARAM_KEY_FROM_MBR_OID),
			        spInstruction.getAsString(PARAM_KEY_FROM_ACC_OID), mbrIdOid, accIdOid,
			        spInstruction.getAsString(PARAM_KEY_FROM_SUBACC_OID), spInstruction.getAsString(PARAM_KEY_REMAINDER),
			        spInstruction.getAsString(PARAM_KEY_RCV_SUBACC_OID), spInstruction.getAsString(PARAM_KEY_ISIN_MIC_OID),
			        spInstruction.getAsString(PARAM_KEY_ADD_DEF_CODE_OID), spInstruction.getAsString(PARAM_KEY_MSG_SEQ_NO),
			        spInstruction.getAsString(PARAM_KEY_MSG_ID_OID), instCode, spInstruction.getAsString(PARAM_KEY_INST_CODE_OID),
			        spInstruction.getAsString(PARAM_KEY_INST_TIME), spInstruction.getAsString(PARAM_KEY_INST_DATE), KSPConstants.EVET);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static void callCreateInvNotification(String instOid, String fromMemberOid, String fromAccountOid, String toMemberOid,
	        String toAccountOid, String fromSubAccOid, String amount,
	        String toSubAccOid, String isinMicOid, String secAddDefOid, String msgSeqNo, String msgIdOid, String instCode, String instCodeOid,
	        String instTime, String instDate,
	        String instCancel) throws KSPException {

		SP invProcSP = new SP();
		invProcSP.put(PARAM_KEY_TRANS_OID, "");
		invProcSP.put(PARAM_KEY_INSTRUCTION_OID, instOid);
		invProcSP.put(PARAM_KEY_MKK_INST_FROM_MBR_CODE_OID, fromMemberOid);
		invProcSP.put(PARAM_KEY_MKK_INST_FROM_MBR_ACC_OID, fromAccountOid);
		invProcSP.put(PARAM_KEY_MKK_INST_TO_MBR_CODE_OID, toMemberOid);
		invProcSP.put(PARAM_KEY_MKK_INST_TO_MBR_ACC_OID, toAccountOid);
		invProcSP.put(PARAM_KEY_MKK_INST_FROM_MBR_SUB_ACC_OID, fromSubAccOid);
		invProcSP.put(PARAM_KEY_MKK_INST_TRANSFER_AMOUNT, amount);
		invProcSP.put(PARAM_KEY_MKK_INST_TO_MBR_SUB_ACC_OID, toSubAccOid);
		invProcSP.put(PARAM_KEY_MKK_INST_ISIN_MIC_OID, isinMicOid);
		invProcSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, secAddDefOid);
		invProcSP.put(PARAM_KEY_MKK_INST_MSG_SEQ, msgSeqNo);
		invProcSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);
		invProcSP.put(PARAM_KEY_MKK_INST_CODE, instCode);
		invProcSP.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
		invProcSP.put(PARAM_KEY_INST_CANCEL, instCancel);
		invProcSP.put(PARAM_KEY_MKK_INST_TIME, instTime);
		invProcSP.put(PARAM_KEY_MKK_INST_DATE, instDate);
		invProcSP.put(PARAM_KEY_MKK_INST_TRANSFER_DATE, new MKKDateTime(true).toDateString());
		invProcSP.put(PARAM_KEY_MKK_INST_TRANSFER_TIME, new MKKDateTime(false).toTimeString());

		invProcSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_INV_NOTIFICATION);

		ServiceExecuter.execute(invProcSP);
	}

	@SuppressWarnings("unchecked")
	public static GmsDesc getProjectDetail(String projectOid, String isinOid) throws CSException {
		GmsDesc detail = null;
		try {
			Query<GmsDesc> query = null;
			Session session = HibernateUtil.getSession();

			query = session.createQuery(
			        "select detail from GmsDesc as detail, Isin isin where detail.isinOid = isin.objid and isin.objid = :isinOid and detail.projeOid = :projectOid");

			query.setParameter(QUERY_PARAM_PROJECT_OID, projectOid);
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);

			List<GmsDesc> detailList = query.list();

			if (!detailList.isEmpty())
				detail = detailList.get(0);
			else
				return null;

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return detail;
	}

	/**
	 * 
	 * MKK_INST_FIND_INST_CODE servisini çağırır.
	 * 
	 * @param instCode
	 * @return
	 * @throws KSPException
	 */
	public static String findInstructionCodeOid(String instCode) throws KSPException {
		SP instSp = new SP();
		instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instSp.put(PARAM_KEY_MKK_INST_CODE, instCode);
		instSp = ServiceExecuter.execute(instSp);
		if (instSp.existsKey(PARAM_KEY_MKK_INST_CODE_OID))
			return instSp.getAsString(PARAM_KEY_MKK_INST_CODE_OID);
		return null;
	}

	/**
	 * 
	 * Sequence ismine göre yeni ID üretir.
	 * 
	 * @param sequenceName
	 * @return
	 * @throws Exception
	 */
	public static String getNewID(String sequenceName) throws KSPException {
		try {
			// Take new ID
			return HibernateUtil.sequenceGenerator(sequenceName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static String getSubAccFromCode(String subAccCode) throws KSPException {
		SP tmpSP = new SP();

		try {
			tmpSP.put(QUERY_PARAM_SUB_ACC_CODE, subAccCode);
			tmpSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);

			return ServiceExecuter.execute(tmpSP).getAsString(QUERY_PARAM_SUB_ACC_OID);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@MksService(serviceName = MksServiceEnum.DISTRESS_GMS_PROCESS)
	public SP distressGmsProcess(SP spin) throws KSPException {

		SP spout = new SP();
		String accIdOid = spin.getAsString(PARAM_KEY_ACC_ID_OID);
		String mbrIdOid = spin.getAsString(PARAM_KEY_MBR_ID_OID);
		String addDefCodeOid = spin.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);
		String isinMicOid = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
		String msgIdOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		String subAccOid = spin.getAsString(PARAM_KEY_SUB_ACC_OID);

		try {		
			List<String> selectOpStatsList = Arrays.asList(ErecConstants.OP_STAT_GIRIS_ONAY,ErecConstants.OP_STAT_KABUL_GIRIS,ErecConstants.OP_STAT_RED_GIRIS);
			List<String> gporUpdatedObjIdList = ErecUtil.updateGmsPrimaryObligationRequestOpStatByAccountIdAndMemberIdAndIsinMic(selectOpStatsList, ErecConstants.OP_STAT_HACIZ_IPTAL, accIdOid,
			        mbrIdOid, isinMicOid);
			
			BigDecimal gmsBalance = getBalance(mbrIdOid, accIdOid, isinMicOid, subAccOid, addDefCodeOid);
			
			SP instSP = ErecUtil.createInstruction(mbrIdOid, mbrIdOid, accIdOid, accIdOid,
			        new SubAccountModel().findBySubAccCode(ErecConstants.SUB_ACC_GSBL).getObjid(),
			        new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid(),
			        isinMicOid,
			        new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid(),
			        gmsBalance,
			        ErecConstants.INST_CODE_GSBLC, msgIdOid, "1", KSPConstants.ANLIK);
			
			SP serviceSp = new SP();
			for (String gporObjId : gporUpdatedObjIdList) {
				serviceSp.put(PARAM_KEY_OBJID, gporObjId);
				serviceSp.setServiceName(MksServiceEnum.SAVE_GMS_PRIMARY_OBLIGATION_REQUEST_LOG);
				serviceSp.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
				serviceSp.put(PARAM_KEY_INST_ID, instSP.getAsStringNotFound(PARAM_KEY_MKK_INST_ID));
				ServiceExecuter.execute(serviceSp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.DISTRESS_GMS_PROCESS_CREATE_INSTRUCTION)
	public SP returnBlockageAmount(SP spIn) throws KSPException {
		try {

			GmsPrimaryObligationRequest gpor = (GmsPrimaryObligationRequest) spIn.getAsObject(PARAM_KEY_GMS_PRIMARY_OBLIGATION_REQUEST_OBJECT);
			String msgIdOid = spIn.getAsString(PARAM_KEY_MSG_ID_OID);

			// Create GSBLC Instruction
			return ErecUtil.createInstruction(gpor.getMemberInfo().getObjid(),
			        gpor.getMemberInfo().getObjid(),
			        gpor.getAccIdOid(),
			        gpor.getAccIdOid(),
			        new SubAccountModel().findBySubAccCode(ErecConstants.SUB_ACC_GSBL).getObjid(),
			        new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid(),
			        gpor.getIsinMicInfo().getObjid(),
			        new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid(),
			        new BigDecimal(spIn.getAsString(PARAM_KEY_EXEC_AMOUNT)),
			        ErecConstants.INST_CODE_GSBLC, msgIdOid, "1", KSPConstants.ANLIK);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static SecAdditionalDef getSecAddDefInfo(String addDefCode)
	        throws KSPException {
		Session session = null;
		SecAdditionalDef secAddDefInfo;
		try {
			session = HibernateUtil.getSession();
			String str = ("select secAddDef from SecAdditionalDef secAddDef  where secAddDef.addDefCode = :addDefCode ");

			Query q = session.createQuery(str);
			if (StringUtils.isNotEmpty(addDefCode)) {
				q.setParameter(QUERY_PARAM_ADD_DEF_CODE, addDefCode);
			}

			List<SecAdditionalDef> list = q.list();
			if (!list.isEmpty()) {
				secAddDefInfo = list.get(0);
				return secAddDefInfo;
			}

		}
		catch (Exception e)

		{
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * ISIN_OID verilen GMS_DESC kaydı bigilerini döner. Service Adı : GET_GMSDESC_BY_ISINOID
	 * 
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GET_GMSDESC_BY_ISINOID)
	public SP getGmsDescByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session;
		try {
			session = HibernateUtil.getSession();
			Query<GmsDesc> query = session.createQuery("select dd from GmsDesc dd where dd.isinOid = :isinOid and dd.opType='A' and dd.opStat = 'ON' ");
			query.setParameter("isinOid", spin.getAsString(PARAM_KEY_ISIN_OID));
			List<GmsDesc> list = query.list();
			GmsDesc gmsDsc;
			if (!list.isEmpty())
				gmsDsc = list.get(0);
			else
				throw new KSPException(ErrorConstants.GS80_errorCode, "GmsDesc tablosunda ilgili kıymet koduna ait kayıt bulunamadı.");
			Isin isin = session.get(Isin.class, spin.getAsString(PARAM_KEY_ISIN_OID));
			spout.put(PARAM_KEY_OBJID, gmsDsc.getObjid());
			spout.put(PARAM_KEY_KIYMET_NEVI, (gmsDsc.getKiymetNevi() == null) ? "" : gmsDsc.getKiymetNevi());
			spout.put(PARAM_KEY_ODEME_TURU_DOVIZ_ENDEKS, "DE".equals(isin.getOdemeTuru()));

			spout.put(PARAM_KEY_ITFA_KURU, (gmsDsc.getIfaKuru() == null) ? "" : gmsDsc.getIfaKuru().toString());
			spout.put(PARAM_KEY_ITFA_ODM_KATSAYI, (gmsDsc.getItfaOdmKatsayi() == null) ? "0" : gmsDsc.getItfaOdmKatsayi().toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * ISIN_OID verilen GMS_COUPON_DESC kaydı bigilerini döner. Service Adı : GET_GMSCOUPON_BY_ISINOID
	 * 
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GET_GMSCOUPON_BY_ISINOID)
	public SP getGmsCpByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<GmsCouponDesc> query = session.createQuery("select dc from GmsCouponDesc dc where dc.isinOid = :isinOid and dc.opType = 'A' and dc.opStat ='ON' ");
			query.setParameter("isinOid", spin.getAsString(PARAM_KEY_ISIN_OID));
			List<GmsCouponDesc> list = query.list();
			BigDecimal divisor = new BigDecimal(100);
			for (int k = 0; k < list.size(); k++) {
				GmsCouponDesc gmsCp = list.get(k);
				spout.put(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_OBJID, gmsCp.getObjid());
				spout.put(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_ISIN_OID, gmsCp.getIsinOid());
				spout.put(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_ITFA_KURU, gmsCp.getIfaKuru());
				spout.put(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_FAIZ_ORANI, gmsCp.getFaizOrani());
				spout.put(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_FAIZ_ODEME_TARIHI, gmsCp.getFaizOdemeTarihi() != null ? MKKDateTimeUtil.formatAsMKKDate(gmsCp.getFaizOdemeTarihi()) : "");
				spout.put(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_HESAPLANMIS_FAIZ_ORANI, gmsCp.getFaizOrani() != null
				        ? gmsCp.getFaizOrani().divide(divisor, 8, RoundingMode.UNNECESSARY)
				        : BigDecimal.valueOf(0));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * Tali Edim Ödeme Tarihi güncel tarih olan GMS_DESC kayıtlarını döner. Service Adı : GET_GMSDESC_BY_TALIEDIMTARIHI
	 * 
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GET_GMSDESC_BY_TALIEDIMTARIHI)
	public SP getGmsDescByTaliEdimTarihi(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<GmsDesc> query = session.createQuery("select dc from GmsDesc dc where dc.taliEdimOdemeTarihi = to_date(:taliEdimOdemeTarihi,'yyyymmdd') and dc.opType = 'A' and dc.opStat ='ON' ");
			query.setParameter(QUERY_PARAM_TALI_EDIM_ODEME_TARIHI, spin.getAsString(PARAM_KEY_TALI_EDIM_ODEME_TARIHI));
			List<GmsDesc> list = query.list();
			for (int k = 0; k < list.size(); k++) {
				GmsDesc gmsDesc = list.get(k);
				SP isinMicSp = new SP();
				isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				isinMicSp.put(PARAM_KEY_ISIN_OID, gmsDesc.getIsinOid());
				isinMicSp.put(PARAM_KEY_MIC, KSPConstants.MICS_XIST);
				isinMicSp = ServiceExecuter.execute(isinMicSp);
				spout.put(PARAM_KEY_GMS_DESC_LIST, k, PARAM_KEY_OBJID, gmsDesc.getObjid());
				spout.put(PARAM_KEY_GMS_DESC_LIST, k, PARAM_KEY_ISIN_MIC_OID, isinMicSp.getAsString(PARAM_KEY_ISIN_MIC_OID));
				spout.put(PARAM_KEY_GMS_DESC_LIST, k, PARAM_KEY_ISIN_OID, gmsDesc.getIsinOid());
				spout.put(PARAM_KEY_GMS_DESC_LIST, k, PARAM_KEY_VADESI, spin.getAsString(PARAM_KEY_TALI_EDIM_ODEME_TARIHI));

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * FAIZ_ODEME_TARIHI verilen GMS_COUPON_DESC kaydı bigilerini döner. Service Adı : GET_GMSCOUPON_BY_FAIZODEMETARIHI
	 * 
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GET_GMSCOUPON_BY_FAIZODEMETARIHI)
	public SP getGmsCpByFaizOdemeTarihi(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<GmsCouponDesc> query = session.createQuery("select dc from GmsCouponDesc dc where dc.faizOdemeTarihi = to_date(:faizOdemeTarihi,'yyyymmdd') and dc.opType = 'A' and dc.opStat ='ON' ");
			query.setParameter(QUERY_PARAM_FAIZ_ODEME_TARIHI, spin.getAsString(PARAM_KEY_FAIZ_ODEME_TARIHI));
			List<GmsCouponDesc> list = query.list();
			for (int k = 0; k < list.size(); k++) {
				GmsCouponDesc gmsCp = list.get(k);
				SP isinMicSp = new SP();
				isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				isinMicSp.put(PARAM_KEY_ISIN_OID, gmsCp.getIsinOid());
				isinMicSp.put(PARAM_KEY_MIC, KSPConstants.MICS_XIST);
				isinMicSp = ServiceExecuter.execute(isinMicSp);
				spout.put(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_OBJID, gmsCp.getObjid());
				spout.put(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_ISIN_MIC_OID, isinMicSp.getAsString(PARAM_KEY_ISIN_MIC_OID));
				spout.put(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_FAIZ_ODEME_TARIHI, spin.getAsString(PARAM_KEY_FAIZ_ODEME_TARIHI));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static Isin getDefinedIsinByOid(String isinOid) throws KSPException {

		Session session = null;
		Isin isin = null;

		try {
			session = HibernateUtil.getSession();
			isin = session.get(Isin.class, isinOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return isin;
	}

	public static void makeNotification(String errorCode, SP spIn) throws KSPException {
		String orderIndex = "1";
		if (spIn.existsKey(PARAM_KEY_SEQ_NO))
			orderIndex = spIn.getAsString(PARAM_KEY_SEQ_NO);

		spIn.put(PARAM_KEY_ERROR_CODE, errorCode);
		spIn.put(PARAM_KEY_ORDER_INDEX, orderIndex);
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		ServiceExecuter.execute(spIn);
	}

	public static void createSwiftNotif(GmsDesc gmsDesc, SP spIn, String purpose) throws KSPException {

		Session session = null;
		String swiftProcessRef = "";
		try {

			session = HibernateUtil.getSession();
			Isin isin = ErecUtil.getDefinedIsinByOid(gmsDesc.getIsinOid());
			MKKDateTime asliEdimBitisTarihi = MKKDateTimeUtil.addDays(new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimBitisTarihi())), -2);
			MKKDateTime asliEdimBaslagicTarihi = new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimBaslangicTarihi()));
			MKKDateTime asliEdimIfaBaslangicTarihi = new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimIfaBaslangicTarihi()));
			MKKDateTime asliEdimIfaBitisTarihi = new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimIfaBitisTarihi()));
			MKKDateTime taliEdimIfaBaslangicTarihi = new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getTaliEdimIfaBaslangicTarihi()));
			MKKDateTime taliEdimIfaBitisTarihi = new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getTaliEdimIfaBitisTarihi()));

			if (StringUtils.isNotEmpty(gmsDesc.getSwiftRefNo()))
				swiftProcessRef = gmsDesc.getSwiftRefNo();
			else
				swiftProcessRef = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.GET_SWIFT_PROCESS_REF)).getAsString(PARAM_KEY_SWIFT_PROCESS_REF_NO);

			gmsDesc.setSwiftRefNo(swiftProcessRef);
			session.update(gmsDesc);
			session.flush();

			/**
			 * Swift Bildirimi
			 * 
			 * MSG_RCV_BIC, MSG_SDR_BIC, PURPOSE_MSG_TYPE, MKK_SEND_REF, MKK_SWIFT_SEND_REF bilgileri, bildirim hazirlamada set ediliyor.
			 */
			spIn.remove(PARAM_KEY_MSG_FUNC_OID);
			spIn.remove(PARAM_KEY_MSG_FUNCTION_OID);
			spIn.put(PARAM_KEY_PURPOSE, purpose);
			spIn.put(PARAM_KEY_TYPE, KSPConstants.GS);
			spIn.put(PARAM_KEY_SWIFT_PROCESS_REF, swiftProcessRef);
			spIn.put(PARAM_KEY_ISIN, isin != null ? isin.getIsin() : "");
			spIn.put(PARAM_KEY_BORSA_ISLEM_SIRASI, gmsDesc.getBorsaIslemSirasi());
			spIn.put(PARAM_KEY_TALI_EDIM_IFA_BITIS_TARIHI, taliEdimIfaBitisTarihi.toDateStringAs("-"));
			spIn.put(PARAM_KEY_ASLI_EDIM_IFA_BASLANGIC_TARIHI, asliEdimIfaBaslangicTarihi.toDateStringAs("-"));
			spIn.put(PARAM_KEY_BORSA_ISLEM_TARIHI, asliEdimBaslagicTarihi.toDateStringAs("-") + "/" + asliEdimBitisTarihi.toDateStringAs("-"));
			spIn.put(PARAM_KEY_ASLI_EDIM_BASLANGIC_TARIHI, asliEdimBaslagicTarihi.toDateStringAs("-"));
			spIn.put(PARAM_KEY_ASLI_EDIM_IFA_BITIS_TARIHI, asliEdimIfaBitisTarihi.toDateStringAs("-"));
			spIn.put(PARAM_KEY_TALI_EDIM_IFA_BASLANGIC_TARIHI, taliEdimIfaBaslangicTarihi.toDateStringAs("-"));

			ErecUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void updateGmsDesc(String objid, String opStat, String opType, String appMsgIdOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update GmsDesc gd set gd.opStat = :opStat, gd.opType = :opType, gd.appMsgIdOid = :appMsgIdOid where gd.objid=:objid");

		updateQuery.setParameter(QUERY_PARAM_APP_MSG_ID_OID, appMsgIdOid);
		updateQuery.setParameter(QUERY_PARAM_OP_TYPE, opType);
		updateQuery.setParameter(QUERY_PARAM_OP_STAT, opStat);
		updateQuery.setParameter(QUERY_PARAM_OBJID, objid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateGmsDesc [ %s ] >> %d record(s) update", objid, updatedRecordCount));
	}

	public static void updateGmsDesc(String objid, String opStat, String appMsgIdOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update GmsDesc gd set gd.opStat = :opStat, gd.appMsgIdOid = :appMsgIdOid where gd.objid=:objid");

		updateQuery.setParameter(QUERY_PARAM_APP_MSG_ID_OID, appMsgIdOid);
		updateQuery.setParameter(QUERY_PARAM_OP_STAT, opStat);
		updateQuery.setParameter(QUERY_PARAM_OBJID, objid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateGmsDesc [ %s ] >> %d record(s) update", objid, updatedRecordCount));
	}

	public static void updateGmsDesc(String objid, String opType) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update GmsDesc gd set gd.opType = :opType where gd.objid=:objid");

		updateQuery.setParameter(QUERY_PARAM_OP_TYPE, opType);
		updateQuery.setParameter(QUERY_PARAM_OBJID, objid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateGmsDesc [ %s ] >> %d record(s) update", objid, updatedRecordCount));
	}

	public static void updateGmsCouponDesc(List<String> objidList, String opStat, String opType, String appMsgIdOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update GmsCouponDesc gcd set gcd.opStat = :opStat, gcd.opType = :opType, gcd.appMsgIdOid = :appMsgIdOid where gcd.objid in (:objidList)");

		updateQuery.setParameter(QUERY_PARAM_APP_MSG_ID_OID, appMsgIdOid);
		updateQuery.setParameter(QUERY_PARAM_OP_TYPE, opType);
		updateQuery.setParameter(QUERY_PARAM_OP_STAT, opStat);
		updateQuery.setParameterList(QUERY_PARAM_OBJID_LIST, objidList);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateGmsCouponDesc [ %s ] >> %d record(s) update", "", updatedRecordCount));
	}

	public static void updateGmsCouponDescOpType(List<String> objidList, String opType) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update GmsCouponDesc gcd set gcd.opType=:opType where gcd.objid in (:objidList)");
		updateQuery.setParameter(QUERY_PARAM_OP_TYPE, opType);
		updateQuery.setParameterList(QUERY_PARAM_OBJID_LIST, objidList);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateGmsCouponDescOpType [ %s ] >> %d record(s) update", "", updatedRecordCount));
	}
	
	@SuppressWarnings("unchecked")
	public static List<String> updateGmsPrimaryObligationRequestOpStatByAccountIdAndMemberIdAndIsinMic(List<String> selectOpStatsList, String updateOpStat, String accIdOid, String mbrIdOid, String isinMicOid) throws DaoException, KSPException {
		List<String> gporObjIdList = new ArrayList<>();
		try {
			Session session = HibernateUtil.getSession();
			Query<GmsPrimaryObligationRequest> query = session.createQuery("select gpor "
			        + "from GmsPrimaryObligationRequest gpor "
			        + "where gpor.accIdOid = :accIdOid "
			        + "and gpor.memberInfo.objid = :mbrIdOid "
			        + "and gpor.isinMicInfo.objid = :isinMicOid "
			        + "and gpor.opStat in (:opStatList) "
			        + "order by gpor.flatInfo.sertifikaAdedi asc ");

			query.setParameter(QUERY_PARAM_ACC_ID_OID, accIdOid);
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_OP_STAT_LIST, selectOpStatsList);

			List<GmsPrimaryObligationRequest> list = query.list();
			for (GmsPrimaryObligationRequest gpor : list) {
				ErecUtil.updateGmsPrimaryObligationRequestOpStat(gpor.getObjid(), updateOpStat);
				gporObjIdList.add(gpor.getObjid());
			}
			
			return gporObjIdList;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return gporObjIdList;

	}

	public static void updateGmsPrimaryObligationRequestOpStat(String objid, String opStat) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update GmsPrimaryObligationRequest gpor set gpor.opStat = :opStat where gpor.objid=:objid");

		updateQuery.setParameter(QUERY_PARAM_OP_STAT, opStat);
		updateQuery.setParameter(QUERY_PARAM_OBJID, objid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateGmsPrimaryObligationRequestOpStat [ %s ] >> %d record(s) update", objid, updatedRecordCount));
	}

	@MksService(serviceName = MksServiceEnum.SAVE_GMS_PRIMARY_OBLIGATION_REQUEST_LOG)
	public SP saveGmsPrimaryObligationRequestLog(SP spIn) throws KSPException {
		try {

			Session session = HibernateUtil.getSession();

			GmsPrimaryObligationRequest request = session.get(GmsPrimaryObligationRequest.class, spIn.getAsString(PARAM_KEY_OBJID));

			GmsPrimaryObligationRequestLog requestLog = new GmsPrimaryObligationRequestLog();
			requestLog.setRequestInfo(request);
			requestLog.setAccIdOid(request.getAccIdOid());
			requestLog.setMemberInfo(request.getMemberInfo());
			requestLog.setMsgIdOid(spIn.getAsString(PARAM_KEY_MSG_ID_OID));
			requestLog.setInstOid(spIn.getAsStringNotFound(PARAM_KEY_INST_ID));
			requestLog.setOpStat(request.getOpStat());
			requestLog.setOpDate(new MKKDateTime().getDateTime());

			session.save(requestLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	public static SP getBlockList(String projectCode) throws KSPException{
		SP spOut = new SP();

		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct g.blok");
			queryBuilder.append(" from GmsFlatDescription g");
			queryBuilder.append(" where g.projectInfo.projectId= :projectCode");

			Session session = HibernateUtil.getSession();
			Query<String> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_PROJECT_CODE, projectCode);
			List<String> list = query.list();

			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					spOut.put(PARAM_KEY_BLOCK_LIST, i, PARAM_KEY_BLOCK, list.get(i));
				}
			}
		} catch(Exception e){
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

}
