package tr.com.mkk.ksp.transfer;

import static tr.com.mkk.ksp.common.intface.KSPConstants.ANLIK;
import static tr.com.mkk.ksp.common.intface.KSPConstants.DEFAULT_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPConstants.DEPO_GUN_AZALTIM_BILDIRIMI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.DEPO_GUN_AZALTIM_TALIMATI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.INST_NOT_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SERBEST;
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
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VALID_FROM;

import java.util.List;

import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Transfer)
public class KT86 {

	/**
	 * "KT86 DGAB alt hesabında kalan kıymetlerin serbest hesaba iadesi" isimli periyodik işlem tarafından çağrılır.
	 *  DGAB alt hesabındaki tüm bakiyeler bulunur, SERB alt hesabına aktarılır. 
	 *  DGAPI talimatı ile yapılan işlemde DGS sıfırlanır
	 * 
	 * Spec: https://confluence.mkk.com.tr/pages/viewpage.action?pageId=194746397
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KT86_TRANSFER_BALANCE_FOR_DGAB)
	public SP transferBalanceForDGAB(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String dgabSubAccOid = TransferUtil.getSubAccountCodeOid(DEPO_GUN_AZALTIM_BILDIRIMI);
			
			List<Balance> balanceList = getBalanceList(dgabSubAccOid);
			spIn.put(JOB_QUERY_SIZE, balanceList.size());
			
			if(balanceList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, "transferBalanceForDGAB >> DGAB alt hesabında aktarılacak bakiye bulunamamıştır");
				return spOut;
			}
			
			String msgIdOid        = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String serbSubAccOid   = TransferUtil.getSubAccountCodeOid(SERBEST);
			String dgapiInsCodeOid = TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(DEPO_GUN_AZALTIM_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			
			int msgSeqNo = 1;
			for (Balance balance : balanceList)
				createInstruction(balance, dgapiInsCodeOid, dgabSubAccOid, serbSubAccOid, msgIdOid, msgSeqNo++);
			
			TransferUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, KSPConstants.METIN_BASARILI);
		}
		catch (Exception e) {
			KSPException kspExc = new KSPException(e);
			TransferUtil.call_NOTIFICATION(spIn, "1", kspExc.getMessage(), kspExc.getMessage());
			
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	private static List<Balance> getBalanceList(String dgabSubAccOid) throws DaoException {
		StringBuilder balanceQueryBuilder = new StringBuilder();
		balanceQueryBuilder.append("select bal from Balance bal               ");
		balanceQueryBuilder.append(" where bal.isLast        = 'E'            ");
		balanceQueryBuilder.append("   and bal.balance       > 0              ");
		balanceQueryBuilder.append("   and bal.subAccountOid = :subAccountOid ");
		balanceQueryBuilder.append("   and bal.validFrom    >= :validFrom     ");
		
		Query<Balance> query = HibernateUtil.getSession().createQuery(balanceQueryBuilder.toString());
		query.setParameter(QUERY_PARAM_SUB_ACCOUNT_OID, dgabSubAccOid);
		query.setParameter(QUERY_PARAM_VALID_FROM     , MKKDateTimeUtil.addDays(-1).getTime());
		
		return query.list();
	}
	
	private static void createInstruction(Balance balance, String instCodeOid, String fromSubAccOid, String toSubAccOid, String msgIdOid, int msgSeqNo) throws KSPException {
		String today        = new MKKDateTime(true).toDateString();
		String earliestTime = new MKKDateTime(false).toTimeString();
		
		SP instruction = new SP();
		instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		instruction.put(PARAM_KEY_MKK_INST_ID              , SequenceGenerator.getNextValue(KSPConstants.SEQ_INSTRUCTION_ID));
		instruction.put(PARAM_KEY_MKK_INST_SEQ_NO          , msgSeqNo);
		instruction.put(PARAM_KEY_MKK_INST_CODE_OID        , instCodeOid);
		instruction.put(PARAM_KEY_MKK_INST_DATE            , today);
		instruction.put(PARAM_KEY_MKK_INST_STATUS          , ANLIK);
		instruction.put(PARAM_KEY_MKK_INST_TIME            , earliestTime);
		instruction.put(PARAM_KEY_MKK_INST_AMOUNT          , balance.getBalance());
		instruction.put(PARAM_KEY_MKK_INST_REMAINDER       , balance.getBalance());
		instruction.put(PARAM_KEY_MKK_INST_START_DATE      , today);
		instruction.put(PARAM_KEY_MKK_INST_START_TIME      , earliestTime);
		instruction.put(PARAM_KEY_MKK_INST_END_DATE        , today);
		instruction.put(PARAM_KEY_MKK_INST_END_TIME        , DEFAULT_INST_END_TIME);
		instruction.put(PARAM_KEY_MKK_INST_PIECED          , INST_NOT_PIECED);
		instruction.put(PARAM_KEY_MKK_INST_PRIORITY        , TransferConstants.KT_DEFAULT_PRIORITY);
		instruction.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID , balance.getMbrIdOid());
		instruction.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID   , balance.getMbrIdOid());
		instruction.put(PARAM_KEY_MKK_INST_FROM_ACC_OID    , balance.getAccountOid());
		instruction.put(PARAM_KEY_MKK_INST_TO_ACC_OID      , balance.getAccountOid());
		instruction.put(PARAM_KEY_MKK_INST_ISINMIC_OID     , balance.getIsinMicOid());
		instruction.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, balance.getAddDefCodeOid());
		instruction.put(PARAM_KEY_MKK_INST_FROM_SUB_OID    , fromSubAccOid);
		instruction.put(PARAM_KEY_MKK_INST_TO_SUB_OID      , toSubAccOid);
		instruction.put(PARAM_KEY_MKK_INST_CSD_PRIORITY    , TransferConstants.KT_DEFAULT_PRIORITY);
		instruction.put(PARAM_KEY_MKK_INST_MSG_ID_OID      , msgIdOid);
		instruction.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO      , msgSeqNo);
		
		ServiceExecuter.execute(instruction);
	}
}