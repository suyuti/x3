package tr.com.mkk.ksp.transfer;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Transfer)
public class KT92CSV  implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.KT92_AHT_VIRMAN_BLOKAGE_CSV)
	public SP process(SP csvSP) throws KSPException {
		String csvRow = null;
		CsvReader reader = null;
		String fromMbrOid = "";
		String fromAccOid = "";
		String fromSubAccOid = "";
		String toMbrOid = "";
		String toAccOid = "";
		String toSubAccOid = "";
		String isinMicOid = "";
		String addDefCodeOid = "";
		String orderIndex;
		String fromMbrId;
		String fromAccNo;
		String fromSubAcc;
		String toMbrId;
		String toAccNo;
		String toSubAcc;
		String mic;
		String isin;
		String addDef;
		String amount;
		BigDecimal msgSeqNo = BigDecimal.ONE;
		BigDecimal csdPriority = BigDecimal.ONE;

		try {
			String createInstSerial = CacheUtil.getGeneralParamValue(TransferConstants.GP_CSV_IS_SERIAL_FOR_KT92, "Y");
			String csvReaderString 	= csvSP.getAsString(KSPParameterConstants.PARAM_KEY_CSV);
			String msgIdOid 		= csvSP.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String todate 			= new MKKDateTime(true).toDateString();
			String toTime			= new MKKDateTime(false).toTimeString();
			String instCodeOid	 	= new InstructionCodeModel().findByInstCode(KIYMET_TRANSFER_TALIMATI).getObjid();
			SP spIn					= new SP();
			SP memberSP				= new SP();
			SP memberOutSP;
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			
			reader = CsvReader.parse(csvReaderString);
			while (reader.readRecord()) {
				fromMbrOid = "";
				fromAccOid = "";
				fromSubAccOid = "";
				toMbrOid = "";
				toAccOid = "";
				toSubAccOid = "";

				csvRow = reader.getRawRecord();
				orderIndex = reader.get(0);
				fromMbrId = reader.get(1);
				fromAccNo = reader.get(2);
				fromSubAcc = reader.get(3);
				toMbrId = reader.get(4);
				toAccNo = reader.get(5);
				toSubAcc = reader.get(6);
				mic = reader.get(7);
				isin = reader.get(8);
				addDef = reader.get(9);
				amount = reader.get(10);
				
				try {
					
					addDefCodeOid = TransferUtil.getAddDefOid(addDef);
					
					if(!StringUtils.equals(mic, KSPConstants.MICS_XIST))
						throw new KSPException(ErrorConstants.KT012_errorCode, "Mic kodu XIST olmalıdır.");
					
					isinMicOid = validateISIN(isin, mic, csvSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE), csvSP.getAsString(MESSAGE_PARAM_TYPE), csvSP.getAsString(MESSAGE_PARAM_PURPOSE));

					// Gonderen taraf
					memberSP.put(KSPParameterConstants.PARAM_KEY_MEMBER_ID, fromMbrId);
					memberOutSP = ServiceExecuter.execute(memberSP);
					if (!memberOutSP.existsKey(KSPParameterConstants.PARAM_KEY_MBR_OID))
						throw new KSPException(ErrorConstants.U001_errorCode, "Üye tanımlı olmalıdır");
					
					fromMbrOid = memberOutSP.getAsString(KSPParameterConstants.PARAM_KEY_MBR_OID);
					
					// Alan taraf
					memberSP.put(KSPParameterConstants.PARAM_KEY_MEMBER_ID, toMbrId);
					memberOutSP = ServiceExecuter.execute(memberSP);
					if (!memberOutSP.existsKey(KSPParameterConstants.PARAM_KEY_MBR_OID))
						throw new KSPException(ErrorConstants.U052_errorCode, "Üye tanımlı olmalıdır");
					
					toMbrOid = memberOutSP.getAsString(KSPParameterConstants.PARAM_KEY_MBR_OID);

					if(!StringUtils.equals(fromMbrOid, toMbrOid))
						throw new KSPException(ErrorConstants.KT016_errorCode, "Gönderen ve alan üye bilgileri aynı olmalıdır.");

					try {
						fromAccOid = validateAccount(csvSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE), csvSP.getAsString(MESSAGE_PARAM_TYPE), csvSP.getAsString(MESSAGE_PARAM_PURPOSE), fromMbrId, fromAccNo, KSPConstants.SENDER);
						toAccOid = validateAccount(csvSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE), csvSP.getAsString(MESSAGE_PARAM_TYPE), csvSP.getAsString(MESSAGE_PARAM_PURPOSE), toMbrId, toAccNo, KSPConstants.RECEIVER);
					}catch(KSPException e) {
						TransferUtil.checkKSPErrorForYTM(fromMbrId, toMbrId, fromAccNo, toAccNo, "", false, e);
						fromAccOid =  TransferUtil.call_ACCOUNT_GET_MBRID_ACCNO(fromMbrId, fromAccNo);
						toAccOid = TransferUtil.call_ACCOUNT_GET_MBRID_ACCNO(toMbrId, toAccNo);
					}
					
					if(!(StringUtils.equals(fromSubAcc, TAV) || StringUtils.equals(fromSubAcc, SERBEST)))
						throw new KSPException(ErrorConstants.KT013_errorCode, "Gönderen alt hesap bilgisi SERB veya TAVB olmalıdır.");
					
					if(StringUtils.equals(fromSubAcc, SERBEST))
						if(!StringUtils.equals(toSubAcc, TAV))
							throw new KSPException(ErrorConstants.KT014_errorCode, "Gönderen alt hesap bilgisi SERB ise alan alt hesap bilgisi TAVB olmalıdır.");

					if(StringUtils.equals(fromSubAcc, TAV))
						if(!StringUtils.equals(toSubAcc, SERBEST))
							throw new KSPException(ErrorConstants.KT015_errorCode, "Gönderen alt hesap bilgisi TAVB ise alan alt hesap bilgisi SERB olmalıdır.");

					
					fromSubAccOid =  TransferUtil.getSubAccountCodeOid(fromSubAcc);
					toSubAccOid = TransferUtil.getSubAccountCodeOid(toSubAcc);

					spIn.clear();
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ID, TransferUtil.getTalimatIDwithService());
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO, orderIndex);
					spIn.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, orderIndex);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_DATE, todate);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS, ANLIK);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TIME, toTime);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT, amount);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER, amount);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE, todate);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME, DEFAULT_INST_START_TIME);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE, todate);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME, DEFAULT_INST_END_TIME);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED, HAYIR);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY, TALIMAT_ONCELIK_BES);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID, fromMbrOid);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID, toMbrOid);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID, fromAccOid);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID, toAccOid);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID, isinMicOid);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID, fromSubAccOid);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID, toSubAccOid);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY, csdPriority);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO, msgSeqNo);
					spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);
					spIn.put(MESSAGE_PARAM_MESSAGE_OID, msgIdOid);
					spIn.put(KSPParameterConstants.PARAM_KEY_CSV_ROW, csvRow);

					if (!createInstSerial.equals(KSPConstants.EVET)) {
						spIn.setServiceName(MksServiceEnum.KT92_EXECUTE_INSTRUCTION);
						ServiceExecuter.executeInQueueNewTx(spIn, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);
					}
					else {
						spIn.setServiceName(MksServiceEnum.KT92_EXECUTE_INSTRUCTION);
						ServiceExecuter.executeInNewTx(spIn);
					}

					MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIndex, csvRow, null);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, MksServiceEnum.KT92_AHT_VIRMAN_BLOKAGE_CSV.name() + " hata olustu !! orderIndex: " + orderIndex + " >> ", e);
					MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIndex, csvRow, e);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (reader != null) {
				reader.close();
			}
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.KT92_EXECUTE_INSTRUCTION)
	public SP executeInstruction(SP spIn) throws KSPException {
		try {
			spIn.setServiceName(MksServiceEnum.KT92_CREATE_INSTRUCTION_FOR_CSV);
			ServiceExecuter.executeInNewTx(spIn);
		}
		catch(Exception e) {
			MkkLogger.log(MkkLevel.WARN, MksServiceEnum.KT92_CREATE_INSTRUCTION_FOR_CSV.name() + " hata olustu !! orderIndex: " + spIn.getAsString(KSPParameterConstants.PARAM_KEY_ORDER_INDEX) + " >> ", e);
			MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID), KSPParameterConstants.PARAM_KEY_ORDER_INDEX, spIn.getAsString(KSPParameterConstants.PARAM_KEY_CSV_ROW), e);
		}
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.KT92_CREATE_INSTRUCTION_FOR_CSV)
	public SP createInstruction(SP spIn) throws KSPException {
		try {
			spIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			
			ServiceExecuter.execute(spIn);
						
			SecTransEntry secTransEntry = new SecTransEntry();
			secTransEntry.setAddDefCodeOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID));
			secTransEntry.setBlockageCode(KSPConstants.TRANSFER_BLOCKAGE_CODE_ONLY_VALOR_DATE);
			secTransEntry.setConfirmMsgIdOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID));
			secTransEntry.setEarliestTime(DEFAULT_INST_START_TIME);
			secTransEntry.setErrorCode(ErrorConstants._0000_errorCode);
			secTransEntry.setGuaranteed(KSPConstants.TRANSFER_IS_NOT_GUARANTEED);
			secTransEntry.setImmediateTransfer(KSPConstants.TRANSFER_IS_NOT_IMMEDIATE);
			secTransEntry.setIsinMicOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID));
			secTransEntry.setLatestDate(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE));
			secTransEntry.setLatestTime(DEFAULT_INST_END_TIME);
			secTransEntry.setMbrPriority(new BigDecimal(50));
			secTransEntry.setMixType(null);
			secTransEntry.setMsgIdOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID));
			secTransEntry.setMsgSeqNo(spIn.get(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO).toBigDecimal());
			secTransEntry.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
			secTransEntry.setTransReason(KSPConstants.TRANSFER_REASON_DEVIR);
			secTransEntry.setOrderType(KSPConstants.ORDER_TYPE_NEW_ENTER);
			secTransEntry.setParcaliBlokaj(KSPConstants.TRANSFER_IS_NOT_PARTIAL_BLOCKAGE);
			secTransEntry.setParcaliTrans(KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER);
			secTransEntry.setPartialCompleted(KSPConstants.ORDER_IS_NOT_PARTIAL_COMPLETED);
			secTransEntry.setRcvInvAccNoOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID));
			secTransEntry.setRcvInvSubaccNoOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID));
			secTransEntry.setRcvMbrIdOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID));
			secTransEntry.setSdrInvAccNoOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID));
			secTransEntry.setSdrInvSubaccNoOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID));
			secTransEntry.setSdrMbrIdOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID));
			secTransEntry.setSecTransOpType(KSPConstants.TRANSFER_TYPE_DIRECT);
			secTransEntry.setTransAmount(spIn.get(KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT).toBigDecimal());
			secTransEntry.setTransDate(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE));
			secTransEntry.setValorDate(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE));
			
			Session session = HibernateUtil.getSession();
			session.save(secTransEntry);
			session.flush();
		}
		catch(Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	public static SP getMemberAcountOid(String member, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put(KSPParameterConstants.PARAM_KEY_MEMBER_ID, member);
		spIn.put(KSPParameterConstants.PARAM_KEY_ACC_NO, accNo);
		return ServiceExecuter.execute(spIn);
	}
	

	public static String validateAccount(String userType, String msgType, String msgFunction, String memberID, String accNo, String sendReceive)
			throws KSPException {
		SP accSP = new SP();
		accSP.put(KSPParameterConstants.PARAM_KEY_MEMBER_ID, memberID);
		accSP.put(KSPParameterConstants.PARAM_KEY_ACC_NO, accNo);
		accSP.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, userType);
		accSP.put(KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE, sendReceive);
		accSP.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, msgType);
		accSP.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION, msgFunction);
		accSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);

		return ServiceExecuter.execute(accSP).getAsString(KSPParameterConstants.PARAM_KEY_ACC_OID);

	}	
	
	public static String validateISIN(String isin, String mic, String userType, String msgType, String msgFunc) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		isinSP.put(KSPParameterConstants.PARAM_KEY_ISIN, isin);
		isinSP.put(KSPParameterConstants.PARAM_KEY_MIC, mic);
		isinSP.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, userType);
		isinSP.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, msgType);
		isinSP.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION, msgFunc);

		return ServiceExecuter.execute(isinSP).getAsString(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID);
	}
}
