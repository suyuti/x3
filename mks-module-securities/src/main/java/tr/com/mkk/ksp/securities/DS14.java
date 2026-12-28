package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CREATE_INSTRUCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMTIA_TRANS_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE;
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
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.EmtiaTransform;
import tr.com.mkk.ksp.securities.orm.EmtiaTransformLog;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class DS14 implements KSPConstants, ErrorConstants {

	/**
	 * <b>Servis adi: </b> DS14_MINT_CERTIFICATES_PHYSICAL_DELIVERY_REQUEST_CANCEL <br>
	 * <b>Amac : </b> DS14 Darphane Sertifikaları Fiziki Teslim Talep İptal İşlemi <br>
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DS14_MINT_CERTIFICATES_PHYSICAL_DELIVERY_REQUEST_CANCEL)
	public SP process(SP spIn) throws KSPException {

		SP createEmtlogIPSP = new SP();
		SP createEmtlogMISP = new SP();
		StringBuilder errMsg = new StringBuilder();
		int jobQuerySize = 0;

		try {
			Session session = HibernateUtil.getSession();
			String msgIdOid = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);

			SP instSp = new SP();
			instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			instSp.put(PARAM_KEY_MKK_INST_CODE, DSMKI);
			instSp = ServiceExecuter.execute(instSp);
			String instCodeOid = instSp.getAsString(PARAM_KEY_MKK_INST_CODE_OID);

			int index = 0;

			Query<EmtiaTransform> queryEmtiaTransformIP = session.createQuery("select ef from  EmtiaTransform ef where trunc(ef.requestDate) = trunc(sysdate) and ef.opStat = 'GR'");
			List<EmtiaTransform> emtiaTransformIPList = queryEmtiaTransformIP.list();

			jobQuerySize += emtiaTransformIPList.size();

			for (EmtiaTransform emtiaTransformIP : emtiaTransformIPList) {
				try {
					createEmtlogIPSP.clear();
					createEmtlogIPSP.put(PARAM_KEY_MESSAGE_OID, msgIdOid);
					createEmtlogIPSP.put(PARAM_KEY_EMTIA_TRANS_OBJID, emtiaTransformIP.getObjid());
					createEmtlogIPSP.put(PARAM_KEY_OLD_OP_STAT, OP_STAT_GIRIS);
					createEmtlogIPSP.put(PARAM_KEY_NEW_OP_STAT, OP_STAT_PERIYODIK_IPTAL);
					createEmtlogIPSP.put(PARAM_KEY_CREATE_INSTRUCTION, false);
					createEmtlogIPSP.setServiceName(MksServiceEnum.DS14_CREATE_EMTIA_TRANSFORM_INSTRUCTION_WITH_LOGS);
					ServiceExecuter.executeInNewTx(createEmtlogIPSP);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "DS14 >>DS14_CREATE_EMTIA_TRANSFORM_INSTRUCTION_WITH_LOGS servis çağrımda hata oluştu. " , e);
					errMsg.append("\n" + (index + 1) + emtiaTransformIP.getObjid() + " objId kayıt hata aldı. Hata: " + e.getLocalizedMessage());
				}
			}

			String today = new MKKDateTime(true).toDateString();
			if (spIn.existsAndNotBlank("RUN_DATE"))
				today = new MKKDateTime(spIn.getAsString("RUN_DATE")).toDateString();
			
			Query<EmtiaTransform> queryEmtiaTransformMI = session.createQuery("select ef from  EmtiaTransform ef where trunc(ef.requestDate)= to_date(:date,'yyyyMMdd') and ef.opStat in ('ON','IG')");
				queryEmtiaTransformMI.setParameter(QUERY_PARAM_DATE, today);
		
			List<EmtiaTransform> emtiaTransformMIList = queryEmtiaTransformMI.list();

			jobQuerySize += emtiaTransformMIList.size();

			for (EmtiaTransform emtiaTransformMI : emtiaTransformMIList) {

				try {
					createEmtlogMISP.clear();
					createEmtlogMISP.setServiceName(MksServiceEnum.DS14_CREATE_EMTIA_TRANSFORM_INSTRUCTION_WITH_LOGS);
					createEmtlogMISP.put(PARAM_KEY_MESSAGE_OID, msgIdOid);
					createEmtlogMISP.put(PARAM_KEY_EMTIA_TRANS_OBJID, emtiaTransformMI.getObjid());
					if (StringUtils.equals(emtiaTransformMI.getOpStat(), OP_STAT_ONAY))
						createEmtlogMISP.put(PARAM_KEY_OLD_OP_STAT, OP_STAT_ONAY);
					else if (StringUtils.equals(emtiaTransformMI.getOpStat(), OP_STAT_ILK_GIRIS))
						createEmtlogMISP.put(PARAM_KEY_OLD_OP_STAT, OP_STAT_ILK_GIRIS);

					createEmtlogMISP.put(PARAM_KEY_NEW_OP_STAT, OP_STAT_MKK_IPTAL);
					createEmtlogMISP.put(PARAM_KEY_CREATE_INSTRUCTION, true);
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_ID, SecuritiesUtil.getTalimatID());
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_SEQ_NO, String.valueOf(BigDecimal.ONE));
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, CacheHelper.getCacheByOid(emtiaTransformMI.getAddDefCodeOid(), SecAdditionalDef.class).getObjid());
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_STATUS, ANLIK);
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_AMOUNT, emtiaTransformMI.getRequestAmount());
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_REMAINDER, emtiaTransformMI.getRequestAmount());
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_PIECED, KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER);
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_PRIORITY, TALIMAT_ONCELIK_BES);
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, emtiaTransformMI.getMbrIdOid());
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, emtiaTransformMI.getMbrIdOid()); 
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, emtiaTransformMI.getCsdAccIdOid());
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_TO_ACC_OID, emtiaTransformMI.getCsdAccIdOid());
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_ISINMIC_OID, emtiaTransformMI.getIsinMicOid());
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, String.valueOf(BigDecimal.ZERO));
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, String.valueOf(BigDecimal.ONE));
					createEmtlogMISP.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);

					ServiceExecuter.executeInNewTx(createEmtlogMISP);

				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "DS14 >>DS14_CREATE_EMTIA_TRANSFORM_INSTRUCTION_WITH_LOGS servis çağrımda hata oluştu. " , e);
					errMsg.append("\n" + (index + 1) + emtiaTransformMI.getObjid() + " objIdli kayıt hata aldı. Hata: " + e.getLocalizedMessage());
				}

				session.flush();
			}
			if (!StringUtils.isEmpty(errMsg))
				MkkLogger.log(MkkLevel.WARN, "DS14 >> Darphane Sertifikaları Fiziki Teslim Talep İptal İşleminde alınan hatalar : " + errMsg.toString());
			
			spIn.put(KSPConstants.JOB_QUERY_SIZE, jobQuerySize);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.DS14_CREATE_EMTIA_TRANSFORM_INSTRUCTION_WITH_LOGS)
	public SP createEmtiaTransformLog(SP spIn) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			String emtiaTransObjid = spIn.getAsString(PARAM_KEY_EMTIA_TRANS_OBJID);
			String messageOid = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			EmtiaTransform emtiaTransform = session.get(EmtiaTransform.class, emtiaTransObjid);
			String newOpStat = "";
			String oldOpStat = "";

			if (spIn.get(PARAM_KEY_CREATE_INSTRUCTION).toBoolean()) {

				newOpStat = spIn.getAsString(PARAM_KEY_NEW_OP_STAT);
				oldOpStat = spIn.getAsString(PARAM_KEY_OLD_OP_STAT);

				emtiaTransform.setOpStat(OP_STAT_MKK_IPTAL);
				session.update(emtiaTransform);

				SP instructionSP = new SP();
				String localDateStr = new MKKDateTime(true).toDateString();
				String localTimeStr = new MKKDateTime(false).toTimeString();
				String sysDate = new MKKDateTime(true).toDateString();
				String earliestTime = new MKKDateTime(false).toTimeString();
				String latestTime = KSPConstants.DEFAULT_INST_END_TIME;
				String toSubAccOid = new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid();
				String subAccOid = new SubAccountModel().findBySubAccCode(KSPConstants.DARPHANE_DSBL).getObjid();
				 
				instructionSP.put(PARAM_KEY_MKK_INST_ID, SecuritiesUtil.getTalimatID());
				instructionSP.put(PARAM_KEY_MKK_INST_SEQ_NO, String.valueOf(BigDecimal.ONE));
				instructionSP.put(PARAM_KEY_MKK_INST_CODE_OID, spIn.getAsString(PARAM_KEY_MKK_INST_CODE_OID));
				instructionSP.put(PARAM_KEY_MKK_INST_DATE, localDateStr);
				instructionSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, spIn.getAsString(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID));
				instructionSP.put(PARAM_KEY_MKK_INST_STATUS, ANLIK);
				instructionSP.put(PARAM_KEY_MKK_INST_TIME, localTimeStr);
				instructionSP.put(PARAM_KEY_MKK_INST_AMOUNT, spIn.getAsString(PARAM_KEY_MKK_INST_AMOUNT));
				instructionSP.put(PARAM_KEY_MKK_INST_REMAINDER, spIn.getAsString(PARAM_KEY_MKK_INST_REMAINDER));
				instructionSP.put(PARAM_KEY_MKK_INST_START_DATE, sysDate);
				instructionSP.put(PARAM_KEY_MKK_INST_START_TIME, earliestTime);
				instructionSP.put(PARAM_KEY_MKK_INST_END_DATE, sysDate);
				instructionSP.put(PARAM_KEY_MKK_INST_END_TIME, latestTime);
				instructionSP.put(PARAM_KEY_MKK_INST_PIECED, KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER);
				instructionSP.put(PARAM_KEY_MKK_INST_PRIORITY, TALIMAT_ONCELIK_BES);
				instructionSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, spIn.getAsString(PARAM_KEY_MKK_INST_FROM_MEMBER_OID));
				instructionSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, spIn.getAsString(PARAM_KEY_MKK_INST_TO_MEMBER_OID));
				instructionSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, spIn.getAsString(PARAM_KEY_MKK_INST_FROM_ACC_OID));
				instructionSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID, spIn.getAsString(PARAM_KEY_MKK_INST_TO_ACC_OID));
				instructionSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID, spIn.getAsString(PARAM_KEY_MKK_INST_ISINMIC_OID));
				instructionSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, subAccOid);
				instructionSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID, toSubAccOid);
				instructionSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, String.valueOf(BigDecimal.ZERO));
				instructionSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, String.valueOf(BigDecimal.ONE));
				instructionSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID, spIn.getAsString(PARAM_KEY_MKK_INST_MSG_ID_OID));
				instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				ServiceExecuter.execute(instructionSP);

			}
			else {

				newOpStat = spIn.getAsString(PARAM_KEY_NEW_OP_STAT);
				oldOpStat = spIn.getAsString(PARAM_KEY_OLD_OP_STAT);

				emtiaTransform.setOpStat(OP_STAT_PERIYODIK_IPTAL);
				session.update(emtiaTransform);
			}

			EmtiaTransformLog emtiaTransformLog = new EmtiaTransformLog();
			emtiaTransformLog.setEmtiaTransform(emtiaTransform);
			emtiaTransformLog.setMsgIdOid(messageOid);
			emtiaTransformLog.setNewOpStat(newOpStat);
			emtiaTransformLog.setOldOpStat(oldOpStat);
			session.save(emtiaTransformLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}
