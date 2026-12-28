package tr.com.mkk.ksp.ecommodity.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_BANN_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_DORMANT_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CONTRACT_NO;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.ecommodity.internal.TuribUtil;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECInvGrossPreOrder;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.EcommodityTrade)
public class US261 implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.TURIB_PROCESS_PTP_MAR_CREDIT_DISTRIBUTION)
	public static void processPtpMarketCreditDistribution(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			// From incoming SP
			String contractNo = spIn.getAsString(PARAM_KEY_CONTRACT_NO);
			String senderMember = spIn.getAsStringNotFound(PARAM_KEY_SENDER_MEMBER);
			
			String mbrCodesFromGp = CacheUtil.getGeneralParamByKeyCode("MBR_CODES_FOR_TVS_SERVICES", "TVS").getKeyValue();
			List<String> memberList = Arrays.asList(mbrCodesFromGp.trim().split(","));

			if (!memberList.contains(senderMember)) {
				throw new KSPException(ErrorConstants.Y350_errorCode, "Gönderilen üye kodu ile sorgulama yapılamamaktadır.");
			}
			
			// From message SP
			String messageOid = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			ECInvGrossPreOrder preOrder = TuribUtil.checkDataFromInvGrossPreOrder(contractNo);
			if (preOrder == null) {
				if (Boolean.TRUE.equals((getECInvGrossPreOrders(contractNo)))) {
					throw new KSPException(ErrorConstants.US116_errorCode,
							"İletilen sözleşme numarası ile bugün işlenmiş kayıt bulunmaktadır.");
				}
				throw new KSPException(ErrorConstants.YF92_errorCode, "Kayıt bulunamadı.");
			}
			else {
				String ptpPoolAccountNo = CacheUtil.getGeneralParamValue(GENERAL_PARAM_TVS_TTD_PTP_POOL_ACCOUNT_NUMBER, BBTAH);

				SP tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_MEMBER_ID, TAKASBANK_CODE);
				tempSp.put(PARAM_KEY_ACC_NO, ptpPoolAccountNo);
				SP tempSpOut = ServiceExecuter.execute(tempSp);

				String ptpPoolAccountNoOid = tempSpOut.getAsString(PARAM_KEY_ACC_OID);
				String reciverMbrOid = new MemberModel().findByMbrId(TAKASBANK_CODE).getObjid();

				EntityUtil.lockObjectWithNoWait(preOrder);

				String instCode = BBSAC;
				createInstruction(preOrder, instCode, ptpPoolAccountNoOid, reciverMbrOid, messageOid);

				instCode = BBALC;
				createInstruction(preOrder, instCode, ptpPoolAccountNoOid, reciverMbrOid, messageOid);

				preOrder.setPtpMsgIdOid(messageOid);
				preOrder.setOpStat(KSPConstants.OP_STAT_TAMAM);
				
				session.saveOrUpdate(preOrder);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static SP createInstruction(ECInvGrossPreOrder preOrder, String instCode, String ptpPoolAccountNoOid, String reciverMbrOid, String messageOid) throws KSPException {
		try {

			String todayStr = new MKKDateTime(true).toDateString();
			
			SP instructionSP = new SP();
			instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instructionSP.put(PARAM_KEY_MKK_INST_ID, USUtil.getTalimatID());
			instructionSP.put(PARAM_KEY_MKK_INST_SEQ_NO, String.valueOf(BigDecimal.ONE));
			instructionSP.put(PARAM_KEY_MKK_INST_DATE, todayStr);
			instructionSP.put(PARAM_KEY_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
			instructionSP.put(PARAM_KEY_MKK_INST_STATUS, ANLIK);
			instructionSP.put(PARAM_KEY_MKK_INST_AMOUNT, preOrder.getAmount());
			instructionSP.put(PARAM_KEY_MKK_INST_REMAINDER, preOrder.getAmount());
			instructionSP.put(PARAM_KEY_MKK_INST_PIECED, HAYIR);
			instructionSP.put(PARAM_KEY_MKK_INST_PRIORITY, new BigDecimal(TALIMAT_ONCELIK_BES));
			instructionSP.put(PARAM_KEY_MKK_INST_CODE_OID, USUtil.findInstructionCode(instCode).getAsString(PARAM_KEY_MKK_INST_CODE_OID));
			instructionSP.put(PARAM_KEY_MKK_INST_START_DATE, todayStr);
			instructionSP.put(PARAM_KEY_MKK_INST_END_DATE, todayStr);
			instructionSP.put(PARAM_KEY_MKK_INST_START_TIME, DEFAULT_INST_START_TIME);
			instructionSP.put(PARAM_KEY_MKK_INST_END_TIME, DEFAULT_INST_END_TIME);
			instructionSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, preOrder.getAddDefCodeOid());
			instructionSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID, preOrder.getIsinMicOid());

			if (StringUtils.equals(instCode, BBSAC)) {
				instructionSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, preOrder.getSellerMbrIdOid());
				instructionSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, reciverMbrOid);
				instructionSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, preOrder.getSellerCsdAccIdOid());
				instructionSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID, ptpPoolAccountNoOid);
				instructionSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, USUtil.getSubAccountFromCode(SARTLI_PIYASA_BLOKAJ));
			}
			else {
				instructionSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, reciverMbrOid);
				instructionSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, preOrder.getBuyerMbrIdOid());
				instructionSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, ptpPoolAccountNoOid);
				instructionSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID, getMkkInstToAccOid(preOrder));
				instructionSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, USUtil.getSubAccountFromCode(ALT_HESAP_SERBEST));
			}

			instructionSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID, USUtil.getSubAccountFromCode(ALT_HESAP_SERBEST));
			instructionSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, BigDecimal.ONE);
			instructionSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, BigDecimal.ONE);
			instructionSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID, messageOid);
		
			return	 ServiceExecuter.execute(instructionSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	private static String getMkkInstToAccOid(ECInvGrossPreOrder preOrder) throws KSPException {
		
		String mbrId = CacheHelper.getCacheByOid(preOrder.getBuyerMbrIdOid(), Member.class).getMbrId();

		ArrayList<String> errorCodes = new ArrayList<>(Arrays.asList("Y099", "Y179", "Y019", "Y183", "Y011"));
		
		String errorCode  =  makeAccountValidations(preOrder.getBuyerCsdAccIdOid());

		if (errorCodes.contains(errorCode)) {
			
			preOrder.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(errorCode).getObjid());
			
			EntityUtil.saveOrUpdateEntity(preOrder);
			
			return USUtil.getAccountOid(mbrId, KSPConstants.HESAP_UPAK_HATA);
		}

		return preOrder.getBuyerCsdAccIdOid(); 
	}
	
	
	private static String makeAccountValidations(String accOid) throws KSPException {
		try {
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			serviceSP.put(PARAM_KEY_ACC_OID, accOid);
			SP accountSP = ServiceExecuter.execute(serviceSP);
			
			if (!accountSP.isEmpty()) {

				String accOpStat      = accountSP.getAsString(PARAM_KEY_ACC_OP_STAT);
				String accBanStat     = accountSP.getAsString(PARAM_KEY_ACC_BANN_STAT);
				String accDormantStat = accountSP.getAsString(PARAM_KEY_ACC_DORMANT_STAT);

				if (!(accOpStat.equals(NORMAL) || accOpStat.equals(GECICI)))
					return ErrorConstants.Y019_errorCode;

				if (!accBanStat.equals(NORMAL_ISLEM_YAPABILIR))
					return ErrorConstants.Y011_errorCode;

				if (StringUtils.equalsIgnoreCase(accDormantStat, HESAP_HAREKETSIZ_HESAP) || StringUtils.equalsIgnoreCase(accDormantStat, HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP))
					return ErrorConstants.Y183_errorCode;
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
	
	@SuppressWarnings("unchecked")
	private static Boolean getECInvGrossPreOrders(String contractNo) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT * FROM");
			queryBuilder.append(" EC_INV_GROSS_PRE_ORDERS eigpo");
			queryBuilder.append(" WHERE");
			queryBuilder.append(" eigpo.CONTRACT_NO = :contractNo");
			queryBuilder.append(" AND TRUNC(eigpo.CREATION_DATE)= TRUNC(SYSDATE)");
			queryBuilder.append(" AND eigpo.OP_STAT = 'OK'");

			Session session = HibernateUtil.getSession();

			NativeQuery<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_CONTRACT_NO, contractNo);

			List<Object[]> list = query.list();
			if (!list.isEmpty())
				return Boolean.TRUE;
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return Boolean.FALSE;
	}
	
}
