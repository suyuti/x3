package tr.com.mkk.ksp.pon;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_AUTO_APPROVAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID_FROM_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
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
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PUB_OFF_TRANS_FILE_OBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ORDER_SEQ_NO;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PublicOfferTransferBatch;
import tr.com.mkk.ksp.pon.orm.PublicOfferTransferFile;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Pon)
public class HA52 {
	
	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_HA52_PROCESS_CSV)
	public SP processCSV(SP spIn) throws KSPException {
		CsvReader csvReader = null;
		
		try {
			csvReader = CsvReader.parse(spIn.getAsString(PARAM_KEY_CSV));
			
			spIn.remove(PARAM_KEY_CSV);
			
			while (csvReader.readRecord()) {
				spIn.put(PARAM_KEY_CSV_ROW, 			csvReader.getRawRecord());
				spIn.put(PARAM_KEY_ORDER_INDEX, 		csvReader.get(0));
				spIn.put(PARAM_KEY_MESSAGE_ID_FROM_CSV, csvReader.get(1));
				spIn.put(PARAM_KEY_PROCESS_TYPE, 		csvReader.get(2));
				
				spIn.setServiceName(MksServiceEnum.PON_HA52_PROCESS_CSV_NEW_TX);
				
				ServiceExecuter.executeInQueueNewTx(spIn, JMSConstants.WEBLOGIC_JMS_PON_QUEUE);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csvReader != null)
				csvReader.close();
		}

		return new SP();
	}
	
	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_HA52_PROCESS_CSV_NEW_TX)
	public SP provessCSVNewTx(SP spIn) throws KSPException {
		
		String messageOid 		= spIn.getAsString(PARAM_KEY_MESSAGE_OID);
		String csvRow 			= spIn.getAsString(PARAM_KEY_CSV_ROW);
		String orderIndex   	= spIn.getAsString(PARAM_KEY_ORDER_INDEX);
		String messageIdFromCsv = spIn.getAsString(PARAM_KEY_MESSAGE_ID_FROM_CSV);
		String processType 		= spIn.getAsString(PARAM_KEY_PROCESS_TYPE);

		try {
			SP messageSP = new SP();
			messageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			messageSP.put(PARAM_KEY_MESSAGE_ID, messageIdFromCsv);

			String entryPubOffTransFileMsgIdOid = ServiceExecuter.execute(messageSP).getAsStringNotFound(PARAM_KEY_MESSAGE_OID);

			if (StringUtils.isNotEmpty(entryPubOffTransFileMsgIdOid)) {

				PublicOfferTransferFile publicOfferTransferFile = getPublicOfferTransferFile(entryPubOffTransFileMsgIdOid);

				if (publicOfferTransferFile != null) {
					
					SP serviceSP = new SP();
					serviceSP.putObject(PARAM_KEY_PUB_OFF_TRANS_FILE_OBJECT, publicOfferTransferFile);
					serviceSP.putAll(spIn);

					if (publicOfferTransferFile.getOpStat().equals(KSPConstants.OP_STAT_GIRIS)) {
						
						if(processType.equals(PonConstants.ONAY)) 
							serviceSP.setServiceName(MksServiceEnum.PON_HA52_APROVE);
						else if(processType.equals(PonConstants.IPTAL))
							serviceSP.setServiceName(MksServiceEnum.PON_HA52_CANCEL);
						
						ServiceExecuter.execute(serviceSP);
					}
					else
						throw new KSPException(ErrorConstants.HA82_errorCode, "Halka Arz Transfer dosyasında onaylanan ya da iptal edilecek kaydın durum kodu 'GR' olmalıdır.");
				}
				else
					throw new KSPException(ErrorConstants.HA83_errorCode, "Halka Arz Transfer dosyası bulunamamıştır.");
			}
			else
				throw new KSPException(ErrorConstants.HA87_errorCode, "Halka Arz Transfer dosyasındaki içeriğe göre mesaj kaydı bulunamamıştır.");
			
			MessageDetailUtil.createMessageDetail(messageOid, orderIndex, csvRow, ErrorConstants._0000_errorCode, false);			
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, orderIndex, csvRow, e);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	/**
	 * 
	 * @param publicOfferTransferFile
	 * @param spIn
	 * @throws KSPException
	 * @throws DaoException 
	 */
	@MksService(serviceName = MksServiceEnum.PON_HA52_APROVE)
	public SP aprovePubOffTransferFile(SP spIn) throws KSPException{
		
		PublicOfferTransferFile publicOfferTransferFile = null;
		String messageOid 								= "";
		
		try {
			Session session = HibernateUtil.getSession();
			
			messageOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);

			if (spIn.existsKey(PARAM_KEY_IS_AUTO_APPROVAL) && spIn.getAsObject(PARAM_KEY_IS_AUTO_APPROVAL).equals(true))
				publicOfferTransferFile = session.get(PublicOfferTransferFile.class, spIn.getAsString(PARAM_KEY_OBJID));
			else
				publicOfferTransferFile = spIn.getAsObject(PARAM_KEY_PUB_OFF_TRANS_FILE_OBJECT, PublicOfferTransferFile.class);
			
			String senderType 	= spIn.getAsString(PARAM_KEY_SENDER_TYPE);
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);

			String instCodeOid = PonUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.HALKA_ARZ_TRANSFER_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);

			String subAccountOid = PonUtil.getSubAccountServiceByCode(KSPConstants.SERBEST);

			List<String> accClassList = CacheUtil.getGeneralParamValueAsList(PonConstants.GENERAL_PARAM_HA52_ACC_CLASSES);

			CsvReader csv = CsvReader.parse(HibernateUtil.clobToString(publicOfferTransferFile.getFileContent()));

			// header bilgisi için ilk satır okunuyor.
			csv.readRecord();
			
			int index    = 1;
			SP serviceSP = new SP();
			while (csv.readRecord()) {
				try {
					serviceSP.clear();

					serviceSP.put(PARAM_KEY_ORDER_SEQ_NO, csv.get(0));
					serviceSP.put(PARAM_KEY_RCV_ACC_NO, csv.get(1));
					serviceSP.put(PARAM_KEY_AMOUNT, csv.get(2));
					serviceSP.put(PARAM_KEY_CSV_ROW, csv.getRawRecord());
					serviceSP.put(PARAM_KEY_MESSAGE_OID, messageOid);
					serviceSP.put(PARAM_KEY_SENDER_TYPE, senderType);
					serviceSP.put(PARAM_KEY_SENDER_MEMBER, senderMember);
					serviceSP.put(PARAM_KEY_INDEX, index);
					serviceSP.put(PARAM_KEY_INST_CODE_OID, instCodeOid);
					serviceSP.put(PARAM_KEY_SUB_ACCOUNT_OID, subAccountOid);
					serviceSP.putObject(PARAM_KEY_PUB_OFF_TRANS_FILE_OBJECT, publicOfferTransferFile);
					serviceSP.putObject(PARAM_KEY_ACC_CLASS_LIST, accClassList);
					serviceSP.setServiceName(MksServiceEnum.PON_HA52_CREATE_PUB_OFF_TRANSFER_BATCH);
					ServiceExecuter.executeInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_PON_QUEUE);

					index++;
				}
				catch (Exception e) {
					if(spIn.existsKey(PARAM_KEY_IS_AUTO_APPROVAL) && spIn.getAsObject(PARAM_KEY_IS_AUTO_APPROVAL).equals(true))
						MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString(PARAM_KEY_MESSAGE_OID), csv.get(0), spIn.getAsStringNotFound(PARAM_KEY_FILE_NAME), e);
					
					MkkLogger.log(MkkLevel.WARN, "Response : " + e.getMessage());
				}
			}
		}
		catch (Exception e) {
			if(spIn.existsKey(PARAM_KEY_IS_AUTO_APPROVAL) && spIn.getAsObject(PARAM_KEY_IS_AUTO_APPROVAL).equals(true))
				MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString(PARAM_KEY_MESSAGE_OID), "1", spIn.getAsStringNotFound(PARAM_KEY_FILE_NAME), e);
			
			ExceptionHandler.throwException(e);
		}
		finally {
			if (publicOfferTransferFile != null) {
				publicOfferTransferFile.setOpStat(KSPConstants.OP_STAT_ONAY);
				publicOfferTransferFile.setAppCanctMsgIdOid(messageOid);
				EntityUtil.saveOrUpdateEntityWithNewTx(publicOfferTransferFile);
			}
		}

		return new SP();
	}

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.PON_HA52_CREATE_PUB_OFF_TRANSFER_BATCH)
	public SP createPubOffTransferBatch(SP spIn) throws KSPException {

		PublicOfferTransferBatch publicOfferTransferBatch = null;
		PublicOfferTransferFile publicOfferTransferFile   = null;

		try {
			publicOfferTransferFile	 = spIn.getAsObject(PARAM_KEY_PUB_OFF_TRANS_FILE_OBJECT, PublicOfferTransferFile.class);
			BigDecimal orderSeqNo 	 = spIn.get(PARAM_KEY_ORDER_SEQ_NO).toBigDecimal();
			
			if(!isPublicOfferTransferBatchRecordExists(orderSeqNo, publicOfferTransferFile.getObjid())) {
				
				publicOfferTransferBatch = new PublicOfferTransferBatch();
				publicOfferTransferBatch.setPublicOfferTransferFileOid(publicOfferTransferFile.getObjid());

				String rcvAccNo 	= spIn.getAsString(PARAM_KEY_RCV_ACC_NO);
				publicOfferTransferBatch.setRcvMbrAccNo(rcvAccNo);

				BigDecimal amount 	= new BigDecimal(spIn.getAsString(PARAM_KEY_AMOUNT));
				publicOfferTransferBatch.setAmount(amount);

				publicOfferTransferBatch.setOrderSeqNo(orderSeqNo);

				String csvRow = spIn.getAsString(PARAM_KEY_CSV_ROW);
				publicOfferTransferBatch.setCsvRow(csvRow);
				
				// Alıcı için hesap geçerlilik kontrolü yapılır. (OR46)
				PonUtil.validateAccount(spIn.getAsString(PARAM_KEY_SENDER_TYPE),
				        KSPConstants.ILK_HALKA_ARZ,
				        KSPConstants.HA52_PUBOFF_TRANS_FILE_BATCH_CSV,
				        spIn.getAsString(PARAM_KEY_SENDER_MEMBER),
				        rcvAccNo,
				        KSPConstants.RECEIVER);

				SP serviceSPForAccInMbr = new SP();
				serviceSPForAccInMbr.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				serviceSPForAccInMbr.put(PARAM_KEY_ACC_NO, rcvAccNo);
				serviceSPForAccInMbr.put(PARAM_KEY_MEMBER_OID, publicOfferTransferFile.getMbrIdOid());
				SP accountSP = ServiceExecuter.execute(serviceSPForAccInMbr);

				if (!accountSP.isEmpty()) {

					String accClass = accountSP.getAsString(PARAM_KEY_ACC_CLASS);
					String rcvAccNoOid = accountSP.getAsString(PARAM_KEY_ACC_OID);
					publicOfferTransferBatch.setRcvAccIdOid(rcvAccNoOid);

					List<String> accClassList = (List<String>) spIn.getAsObject(PARAM_KEY_ACC_CLASS_LIST);

					if (accClassList.contains(accClass)) {
						publicOfferTransferBatch.setOpStat(KSPConstants.ONAY);
						publicOfferTransferBatch.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
						
						String instId = createInstruction(publicOfferTransferFile,
						        spIn.getAsString(PARAM_KEY_INST_CODE_OID),
						        amount,
						        rcvAccNoOid,
						        spIn.getAsString(PARAM_KEY_SUB_ACCOUNT_OID),
						        spIn.getAsString(PARAM_KEY_MESSAGE_OID),
						        spIn.getAsString(PARAM_KEY_INDEX)).getAsString(PARAM_KEY_MKK_INST_ID);

						publicOfferTransferBatch.setInstId(instId);

						publicOfferTransferBatch.setPackageId(null);

						EntityUtil.saveOrUpdateEntity(publicOfferTransferBatch);
					}
					else
						throw new KSPException(ErrorConstants.HA81_errorCode, "Alan hesabın hesap sınıfı uygun olmalıdır.");
				}
			}
			else
				MkkLogger.log(MkkLevel.WARN, String.format("PUBOFF_TRANS_BATCH tablosunda ORDER_SEQ_NO : [ %d ] ve PUBOFF_TRANS_FILE_OID : [ %s ] ye göre kayıt bulunmaktadır.", orderSeqNo, publicOfferTransferFile.getObjid()));
		}
		catch (Exception e) {
			if (publicOfferTransferFile != null && publicOfferTransferBatch != null) {
				MkkLogger.log(MkkLevel.WARN, String.format("PUBOFF_TRANS_FILE_OBJID : [ %s ] hata aldı.", publicOfferTransferFile.getObjid()), e);

				ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(KSPException.getErrorCodeForCause(e));
				publicOfferTransferBatch.setOpStat(KSPConstants.OP_STAT_HATA);
				publicOfferTransferBatch.setErrorCodeOid(errorCode != null ? errorCode.getObjid() : new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS0_errorCode).getObjid());
				EntityUtil.saveOrUpdateEntity(publicOfferTransferBatch);
			}
		}

		return new SP();
	}
	
	/**
	 * 
	 * @param publicOfferTransferFile
	 * @param messageOid
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_HA52_CANCEL)
	public SP cancelPubOffTransferFile(SP spIn) throws KSPException {
		try {
			PublicOfferTransferFile publicOfferTransferFile = spIn.getAsObject(PARAM_KEY_PUB_OFF_TRANS_FILE_OBJECT, PublicOfferTransferFile.class);
			String messageOid 								= spIn.getAsString(PARAM_KEY_MESSAGE_OID);

			publicOfferTransferFile.setOpStat(KSPConstants.OP_STAT_IPTAL);
			publicOfferTransferFile.setAppCanctMsgIdOid(messageOid);
			
			EntityUtil.saveOrUpdateEntity(publicOfferTransferFile);			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	/**
	 * 
	 * @param publicOfferTransferFile
	 * @param instCodeOid
	 * @param amount
	 * @param rcvAccNo
	 * @param subAccountOid
	 * @param msgIdOid
	 * @param i
	 * @return
	 * @throws KSPException
	 */
	public static SP createInstruction(PublicOfferTransferFile publicOfferTransferFile, String instCodeOid, BigDecimal amount, String rcvAccNo, String subAccountOid, String msgIdOid, String i)  throws KSPException {		
		try {
			String instId = SequenceGenerator.getNextStringValue(KSPConstants.SEQ_INSTRUCTION_ID);
			
			SP instructionSP = new SP();	
			instructionSP.put(PARAM_KEY_MKK_INST_ID, 				instId	                                                                );
			instructionSP.put(PARAM_KEY_MKK_INST_SEQ_NO, 			i										                             	);
			instructionSP.put(PARAM_KEY_MKK_INST_CODE_OID, 			instCodeOid							                            		);
			instructionSP.put(PARAM_KEY_MKK_INST_DATE, 				new MKKDateTime(true).toDateString()	                            	);
			instructionSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, 	publicOfferTransferFile.getAddDefCodeOid()                          	);
			instructionSP.put(PARAM_KEY_MKK_INST_STATUS, 			KSPConstants.BEKLEYEN				                            		);
			instructionSP.put(PARAM_KEY_MKK_INST_TIME, 				new MKKDateTime(false).toTimeString()                           		);
			instructionSP.put(PARAM_KEY_MKK_INST_AMOUNT, 			amount								                            		);
			instructionSP.put(PARAM_KEY_MKK_INST_REMAINDER, 		amount							                             			);
			instructionSP.put(PARAM_KEY_MKK_INST_START_DATE, 		new MKKDateTime(true).toDateString()	                            	);
			instructionSP.put(PARAM_KEY_MKK_INST_START_TIME, 		new MKKDateTime(false).toTimeString()	                             	);
			instructionSP.put(PARAM_KEY_MKK_INST_END_DATE, 			MKKDateTimeUtil.formatAsMKKDate(publicOfferTransferFile.getValorDate()) );
			instructionSP.put(PARAM_KEY_MKK_INST_END_TIME, 			KSPConstants.DEFAULT_INST_END_TIME		                            	);
			instructionSP.put(PARAM_KEY_MKK_INST_PIECED, 			"N"									                            		);
			instructionSP.put(PARAM_KEY_MKK_INST_PRIORITY, 			"50"									                            	);
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, 	publicOfferTransferFile.getMbrIdOid()	                            	);
			instructionSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, 	publicOfferTransferFile.getMbrIdOid()	                            	);
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, 		publicOfferTransferFile.getSdrAccIdOid()                            	);
			instructionSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID, 		rcvAccNo								                            	);
			instructionSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID, 		publicOfferTransferFile.getIsinMicOid()	                            	);
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, 		subAccountOid					                            			);
			instructionSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID, 		subAccountOid					                            			);
			instructionSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, 		"0"							                              				);
			instructionSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO,	 	"1"						                            					);
			instructionSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID, 		msgIdOid				                             					);
			instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			return ServiceExecuter.execute(instructionSP);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	/**
	 * 
	 * @param messageId
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static PublicOfferTransferFile getPublicOfferTransferFile(String messageOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<PublicOfferTransferFile> query = session.createQuery("select potf from PublicOfferTransferFile potf where potf.entMsgIdOid =: messageOid");
			List<PublicOfferTransferFile> publicOfferTransferFileList = query.setParameter(QUERY_PARAM_MESSAGE_OID, messageOid).list();
			
			if (!publicOfferTransferFileList.isEmpty())
				return publicOfferTransferFileList.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	/**
	 * 
	 * @param orderSeqNo
	 * @param publicOfferTransferFileOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static boolean isPublicOfferTransferBatchRecordExists(BigDecimal orderSeqNo, String publicOfferTransferFileOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<PublicOfferTransferFile> query = session.createQuery("select potb from PublicOfferTransferBatch potb where potb.orderSeqNo =: orderSeqNo and potb.publicOfferTransferFileOid =: objid");
			query.setParameter(QUERY_PARAM_ORDER_SEQ_NO, orderSeqNo);
			query.setParameter(QUERY_PARAM_OBJID, publicOfferTransferFileOid);

			List<PublicOfferTransferFile> publicOfferTransferFileList = query.list();
			
			if(!publicOfferTransferFileList.isEmpty())
				return true;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
	
}