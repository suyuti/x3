package tr.com.mkk.ksp.securities.ws;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.securities.internal.DarphaneConstants;
import tr.com.mkk.ksp.securities.internal.DarphaneUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.EmtiaTransform;
import tr.com.mkk.ksp.securities.orm.EmtiaTransformLog;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class DS20WS {

	DS20WS() {
	}

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_SECURITIES_GET_PYSCL_DEL_REQUEST_PROCESS)
	public static SP pysclDelReceivedProcess(SP spIn) throws KSPException {
		try {
			boolean isBalanceNotEnoughError = false;
			String msgIdOid = spIn.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID);
			String orderId = spIn.getAsString(KSPParameterConstants.PARAM_KEY_ORDER_ID);

			Session session = HibernateUtil.getSession();
			@SuppressWarnings("unchecked")
			Query<EmtiaTransform> query = session.createQuery("select et from EmtiaTransform et where et.orderId=:orderId and et.opStat <> :opStat");
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ORDER_ID, new BigDecimal(orderId));
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, KSPConstants.OP_STAT_TAMAM);
			List<EmtiaTransform> resultList = query.list();

			SP notifSP = new SP(spIn);

			if (!resultList.isEmpty()) {

				EmtiaTransform emtiaTransform = resultList.get(0);

				String requestDateStr = MKKDateTimeUtil.formatAsMKKDate(emtiaTransform.getRequestDate());
				MKKDateTime sysdate = new MKKDateTime();

				int paramHour = Integer.parseInt(CacheUtil.getGeneralParamValue(DarphaneConstants.GP_PYSCL_DEL_REQ_FIRST_HOUR, "0"));

				if (StringUtils.equals(sysdate.toDateString(), requestDateStr) && sysdate.getHour() < paramHour) {
					throw new KSPException(ErrorConstants.DS015_errorCode, "DS015: Güncel tarih için sorgu yapılıyorsa {0} saatten önce sorgulama yapılamaz.",
					        new String[] { String.valueOf(paramHour) });
				}

				IsinsMic isinMic = session.get(IsinsMic.class, emtiaTransform.getIsinMicOid());

				String isin = isinMic.getIsin().getIsin();
				String mic = isinMic.getMic().getMic();

				SP isinSP = new SP();
				isinSP.put(KSPParameterConstants.PARAM_KEY_ISIN, isin);
				isinSP.put(KSPParameterConstants.PARAM_KEY_MIC, mic);
				isinSP.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE));
				isinSP.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, spIn.getAsString(KSPConstants.MESSAGE_PARAM_TYPE));
				isinSP.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION, spIn.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE));
				isinSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
				SecuritiesUtil.validateIsinMic(isinSP);

				String opStat = emtiaTransform.getOpStat();
				if (!(StringUtils.equals(opStat, KSPConstants.OP_STAT_ONAY) || StringUtils.equals(opStat, KSPConstants.OP_STAT_ILK_GIRIS)
				        || StringUtils.equals(opStat, KSPConstants.OP_STAT_BAKIYE_YOK))) {
					throw new KSPException(ErrorConstants.DS017_errorCode, "Sadece ON, IG ve BY durumundaki kayıtlar darphane tarafından onaylanabilecektir.");
				}
				
				String subAccOid = new SubAccountModel().findBySubAccCode(KSPConstants.DARPHANE_DSBL).getObjid();
				String toSubAccOid = new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid();

				@SuppressWarnings("unchecked")
				Query<AccsInMbr> accQuery = session.createQuery("select ai from AccsInMbr ai where ai.account.objid=:accObjId and ai.memberByMbrIdOid.objid=:mbrOid");
				accQuery.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ACC_OBJID, emtiaTransform.getCsdAccIdOid());
				accQuery.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_OID, emtiaTransform.getMbrIdOid());
				AccsInMbr accInMbr = accQuery.list().get(0);

				String mbrId = accInMbr.getMemberByMbrIdOid().getMbrId();
				String mbrAccNo = accInMbr.getMbrAccNo();

				SP spAccountValidation = new SP();
				spAccountValidation.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				spAccountValidation.put(KSPParameterConstants.PARAM_KEY_MEMBER_ID, mbrId);
				spAccountValidation.put(KSPParameterConstants.PARAM_KEY_ACC_NO, mbrAccNo);
				spAccountValidation.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE));
				spAccountValidation.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, spIn.getAsString(KSPConstants.MESSAGE_PARAM_TYPE));
				spAccountValidation.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION, spIn.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE));
				spAccountValidation.put(KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.SENDER);
				ServiceExecuter.execute(spAccountValidation);

				notifSP.put(KSPParameterConstants.PARAM_KEY_REQUEST_DATE, MKKDateTimeUtil.formatAsDate(emtiaTransform.getRequestDate()));
				notifSP.put(KSPParameterConstants.PARAM_KEY_ORDER_ID, emtiaTransform.getOrderId());
				notifSP.put(KSPParameterConstants.PARAM_KEY_REQUEST_AMOUNT, emtiaTransform.getRequestAmount());

				notifSP.put(KSPParameterConstants.PARAM_KEY_MBR_ID, mbrId);
				notifSP.put(KSPParameterConstants.PARAM_KEY_ACC_NO, mbrAccNo);
				notifSP.put(KSPParameterConstants.PARAM_KEY_ISIN, isin);
				notifSP.put(KSPParameterConstants.PARAM_KEY_OBJID, emtiaTransform.getObjid());

				
				notifSP.setServiceName(MksServiceEnum.SECURITIES_UPDATE_EMTIA_TRANSFORM_AND_MAKE_NOTIF);

				BigDecimal currentBalance = DarphaneUtil.getBalance(emtiaTransform.getCsdAccIdOid(), isinMic.getObjid(), subAccOid, emtiaTransform.getAddDefCodeOid());
				if (currentBalance.compareTo(emtiaTransform.getRequestAmount()) < 0) {
					notifSP.put(KSPParameterConstants.PARAM_KEY_ERROR_CODE, ErrorConstants.DS016_errorCode);
					String errorDS016Desc = "DSBL alt hesabında yeterli bakiye olmalıdır.";
					notifSP.put(KSPParameterConstants.PARAM_KEY_ERROR_DESC, errorDS016Desc);
					ServiceExecuter.executeInNewTx(notifSP);
					throw new KSPException(ErrorConstants.DS016_errorCode, errorDS016Desc);
				}
				else {
					SP instructionSP = new SP();
					String localDateStr = new MKKDateTime(true).toDateString();
					String localTimeStr = new MKKDateTime(false).toTimeString();
					String sysDate = new MKKDateTime(true).toDateString();
					String earliestTime = new MKKDateTime(false).toTimeString();
					String latestTime = KSPConstants.DEFAULT_INST_END_TIME;
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ID, SecuritiesUtil.getTalimatID());
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO, String.valueOf(BigDecimal.ONE));
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID, new InstructionCodeModel().findByInstCode(KSPConstants.DARPHANE_SERTIFIKA_AKTARIM_TALIMATI).getObjid());
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_DATE, localDateStr);
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, CacheHelper.getCacheByOid(emtiaTransform.getAddDefCodeOid(), SecAdditionalDef.class).getObjid());
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS, KSPConstants.ANLIK);
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TIME, localTimeStr);
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT, emtiaTransform.getRequestAmount());
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER, emtiaTransform.getRequestAmount());
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE, sysDate);
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME, earliestTime);
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE, sysDate);
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME, latestTime);
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED, KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER);
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY, KSPConstants.TALIMAT_ONCELIK_BES);
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID, emtiaTransform.getMbrIdOid());
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID, "");
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID, emtiaTransform.getCsdAccIdOid());
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID, "");
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID, isinMic.getObjid());
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID, subAccOid);
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID, toSubAccOid);
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY, String.valueOf(BigDecimal.ZERO));
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO, String.valueOf(BigDecimal.ONE));
					instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);
					instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					
					isBalanceNotEnoughError = executeInstruction(instructionSP);
					if(isBalanceNotEnoughError) {
						notifSP.put(KSPParameterConstants.PARAM_KEY_ERROR_CODE, ErrorConstants.B065_errorCode);
						notifSP.put(KSPParameterConstants.PARAM_KEY_ERROR_DESC, "Bakiye yetersizdir.");						
					}
					ServiceExecuter.execute(notifSP);
				}

			}else {
				throw new KSPException(ErrorConstants.DS018_errorCode, "İşlem yapılacak kayıt bulunamamıştır.");
			}
			if (!isBalanceNotEnoughError)
				SecuritiesUtil.call_NOTIFICATION(notifSP, String.valueOf(BigDecimal.ONE), ErrorConstants._0000_errorCode, "Başarılı");
		
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_EMTIA_TRANSFORM_AND_MAKE_NOTIF)
	public static SP updateEmtiaTransformAndMakeNotif(SP spin) throws KSPException {
		try {
			
			String errorCode = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_ERROR_CODE);
			String errorDesc = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_ERROR_DESC);
			String msgIdOid = spin.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID);
			
			boolean isBalanceNotEnoughError = StringUtils.isNotBlank(errorCode);

			Session session = HibernateUtil.getSession();
			EmtiaTransform emtiaTransform = session.get(EmtiaTransform.class, spin.getAsString(KSPParameterConstants.PARAM_KEY_OBJID));
			
			if(isBalanceNotEnoughError) {
				spin.remove(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID);
				spin.put(KSPParameterConstants.PARAM_KEY_TYPE, KSPConstants.DARPHANE);
				spin.put(KSPParameterConstants.PARAM_KEY_PURPOSE, DarphaneConstants.PURPOSE_DS20WS_PYSCL_DEL_RECEIVED_ERROR_NOTIF);
				spin.put(KSPParameterConstants.PARAM_KEY_OLD_OPSTAT, emtiaTransform.getOpStat());
				spin.put(KSPParameterConstants.PARAM_KEY_NEW_OPSTAT, KSPConstants.OP_STAT_BAKIYE_YOK);
				SecuritiesUtil.call_NOTIFICATION(spin, BigDecimal.ONE.toString(), errorCode, errorDesc);
			}

			EmtiaTransformLog newTranformLog = new EmtiaTransformLog();
			newTranformLog.setEmtiaTransform(emtiaTransform);
			newTranformLog.setMsgIdOid(msgIdOid);
			newTranformLog.setOldOpStat(emtiaTransform.getOpStat());
			newTranformLog.setNewOpStat(isBalanceNotEnoughError ? KSPConstants.OP_STAT_BAKIYE_YOK : KSPConstants.OP_STAT_TAMAM);
			session.save(newTranformLog);

			emtiaTransform.setOpStat(isBalanceNotEnoughError ? KSPConstants.OP_STAT_BAKIYE_YOK : KSPConstants.OP_STAT_TAMAM);
			session.update(emtiaTransform);
			session.flush();
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	private static boolean executeInstruction(SP instructionSP) throws KSPException {
		
		try {
			ServiceExecuter.executeInNewTx(instructionSP);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "DS20WS >> pysclDelReceivedProcess create instruction error: ", e);
			if (StringUtils.equals(e.getCode(), ErrorConstants.B065_errorCode)) {
				return true;
			}
			else
				ExceptionHandler.throwException(e);
		}
		return false;
	}
}
