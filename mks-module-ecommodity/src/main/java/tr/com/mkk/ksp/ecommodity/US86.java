package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_GRUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_GRUP_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXP_REG_LAST_DEPO_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GRUP_CIRCIRLAMA_BOY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GRUP_CIRCIRLAMA_BOY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HASAT_DONEMI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_KATSAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_SUBE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIN_TESLIM_MIKTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLCU_BIRIMI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORIGIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_SUB_ACC_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_DURUMU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SINIF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SINIF_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SON_DEPOLAMA_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TIP_CESIT_BOLGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TIP_CESIT_BOLGE_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORIGIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REG_NO_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECCommStorageDate;
import tr.com.mkk.ksp.ecommodity.orm.ECExpiredIsinTransaction;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetailLog;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US86 implements KSPConstants, USConstants {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US86_ELUS_PROCESS_EXPIRED_ISIN_TRANSFER)
	public SP processExpiredIsinTransfer(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			// Get expired isin list
			Query<ECIsinDetail> query = session.createQuery("select eid from ECIsinDetail eid where trunc(eid.lastDepositDate) = :depositDate ");
			query.setParameter(QUERY_PARAM_DEPOSIT_DATE, MKKDateTimeUtil.addDays(-1).getTime());
			
			List<ECIsinDetail> isinDetailList = query.list();
			
			spIn.put(JOB_QUERY_SIZE, isinDetailList.size());

			if(isinDetailList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, "processExpiredIsinTransfer >> Isin list is empty!");
				return spIn;
			}
			
			SP serviceSP = new SP(spIn);
			serviceSP.setServiceName(MksServiceEnum.US86_ELUS_PROCESS_ONE_EXPIRED_ISIN_TRANSFER);
			
			for (ECIsinDetail ecIsinDetail : isinDetailList) {
				serviceSP.put(PARAM_KEY_OBJID, ecIsinDetail.getObjid());
				ServiceExecuter.executeInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE);
			}
			
			spOut.put(RUN_DESC, isinDetailList.size() + " kıymet işlenmek üzere kuyruğa yönlendirilmiştir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.US86_ELUS_PROCESS_ONE_EXPIRED_ISIN_TRANSFER)
	public SP processOneExpiredIsinTransfer(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			// Incoming parameters
			String ecIsinDetailOid    = spIn.getAsString(PARAM_KEY_OBJID);
			String messageOid         = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String serbSubAccountOid  = USUtil.getSubAccountOidFromCode(SERBEST);
			String addDefCodeOidAcik  = USUtil.getAddDefCodeOid(EK_TANIM_ACIK);
			String batchUserCodeOid   = new MbrUserModel().findMbrUserByMbrUsercode(MKK_BATCH_USER).getObjid();
			
			// Isin detail variables
			ECIsinDetail ecIsinDetail = session.get(ECIsinDetail.class, ecIsinDetailOid);
			String isin               = ecIsinDetail.getIsinMic().getIsin().getIsin();
			String isinDesc           = ecIsinDetail.getIsinMic().getIsin().getIsinDesc();
			String isinMicOid         = ecIsinDetail.getIsinMic().getObjid();
			String mbrIdOid           = ecIsinDetail.getIsinMic().getIsin().getMbrIdOid();
			String lastDepoDate       = MKKDateTimeUtil.formatAsMKKDate(ecIsinDetail.getLastDepositDate());
			String mbrId              = CacheHelper.getCacheByOid(mbrIdOid, Member.class).getMbrId();
			Date excRegNoLastDepoDate = getExcRegNoLastStorageDate(ecIsinDetail);
			
			// Helper variables
			List<String> exceptionalRegSecTypeList = CacheUtil.getGeneralParamValueAsList(USConstants.GP_ELUS_EXC_REG_SEC_TYPE);
			String excRegNoLastDepoDateStr = excRegNoLastDepoDate != null ? MKKDateTimeUtil.formatAsMKKDate(excRegNoLastDepoDate) : "";
			boolean isExcRegSecTypeExist   = exceptionalRegSecTypeList.contains(ecIsinDetail.getIsinMic().getIsin().getDetClassCode());
			boolean isExcRegNoExistForIsin = false;
			
			MkkLogger.log(MkkLevel.INFO, String.format("processOneExpiredIsinTransfer >> isin [ %s ] started", isin));
			
			// Is sec type of isin in the exceptional secTypeList?
			if (isExcRegSecTypeExist) {
				MkkLogger.log(MkkLevel.INFO, String.format("processOneExpiredIsinTransfer >> SecType [ %s ] of isin [ %s ] exists in the secTypeList", ecIsinDetail.getIsinMic().getIsin().getDetClassCode(), isin));
				
				// Has exceptional registries balances for this isin?
				isExcRegNoExistForIsin = isBalanceExistsForExceptionalRegistries(isinMicOid, mbrIdOid);
			}
			
			List<SP> balanceDetailList;
			
			if (isExcRegNoExistForIsin) {
				MkkLogger.log(MkkLevel.INFO, String.format("processOneExpiredIsinTransfer >> Exceptional registries have balances for isin [ %s ]", isin));
				
				// Getting only not exceptional registries balances
				balanceDetailList = getIsinBalanceWithoutIhrMember(isinMicOid, mbrIdOid, US86_QUERY_TYPE_NOT_EXCEPTIONAL);
			}
			else
				// Getting all balances
				balanceDetailList = getIsinBalanceWithoutIhrMember(isinMicOid, mbrIdOid, US86_QUERY_TYPE_ALL, serbSubAccountOid);
			
			// Finding target LDH account
			Account ldhAccount = USUtil.getAccount(mbrId, LDH);
			
			// Notification parameters
			SP notifSP = new SP();
			notifSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, messageOid);
			notifSP.put(PARAM_KEY_IHR_MBR_ID             , mbrId);
			notifSP.put(PARAM_KEY_ISIN_DESC		  	     , isinDesc);
			notifSP.put(PARAM_KEY_ISIN			  	     , isin);
			notifSP.put(PARAM_KEY_LAST_DEPOSIT_DATE 	 , lastDepoDate);
			notifSP.put(PARAM_KEY_EXP_REG_LAST_DEPO_DATE , excRegNoLastDepoDateStr);
			notifSP.put(PARAM_KEY_USER_CODE_OID	         , batchUserCodeOid);

			HashSet<String> uniqueMbrSet = new HashSet<>();
			
			for (SP balanceDetailSP : balanceDetailList) {
				uniqueMbrSet.add(balanceDetailSP.getAsString(PARAM_KEY_AK_MBR_ID));
				notifSP.put(PARAM_KEY_AK_MBR_ID , balanceDetailSP.getAsString(PARAM_KEY_AK_MBR_ID));
				notifSP.put(PARAM_KEY_MBR_ACC_NO, balanceDetailSP.getAsString(PARAM_KEY_MBR_ACC_NO));
				
				try {
					processIsinBalance(balanceDetailSP, ldhAccount, serbSubAccountOid, addDefCodeOidAcik, isExcRegNoExistForIsin);
					
					USUtil.makeNotification(notifSP, PURPOSE_US86_ELUS_PROCESS_EXPIRED_ISIN_TRANSFER_NOTIF, 0, null, false);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "processOneExpiredIsinTransfer >> Error occured while processing balanceOid [ " + balanceDetailSP.getAsString(PARAM_KEY_BALANCE_OID) + " ]", e);
					
					USUtil.makeNotification(notifSP, PURPOSE_US86_ELUS_PROCESS_EXPIRED_ISIN_TRANSFER_NOTIF, 0, e, true);
				}
			}
			
			if (isExcRegNoExistForIsin) {

				if (ecIsinDetail.isLastDepositDateUpdated())
					MkkLogger.log(MkkLevel.INFO, "processOneExpiredIsinTransfer >> LastDepositDate has not been updated because it was previously updated. Isin : " + isin);
				else {
					if (excRegNoLastDepoDate != null) {
						ecIsinDetail.setLastDepositDate(excRegNoLastDepoDate);
						ecIsinDetail.setIsLastDepositDateUpdated(KSPConstants.EVET);
						session.update(ecIsinDetail);

						// Creation log
						createECIsinDetailLog(ecIsinDetail, messageOid);
						
						// Notif for OI
						makeNotificationForLastDepositDateChange(ecIsinDetail, messageOid);
						
						notifSP.remove(PARAM_KEY_MBR_ACC_NO);
						
						// Notif for LD
						USUtil.makeNotification(notifSP, PURPOSE_US86_ELUS_UPDATE_DATE_NOTIF_LD, 0, null, false);

						// Notif for AK
						int mbrOrderIndex = 1;
						for (String akMbrID : uniqueMbrSet) {
							notifSP.put(PARAM_KEY_AK_MBR_ID, akMbrID);
							USUtil.makeNotification(notifSP, PURPOSE_US86_ELUS_UPDATE_DATE_NOTIF, mbrOrderIndex, null, false);
							mbrOrderIndex++;
						}
						
						MkkLogger.log(MkkLevel.INFO, "processOneExpiredIsinTransfer >> LastDepositDate is updated for isin : " + isin);
					}
					else
						MkkLogger.log(MkkLevel.WARN, "processOneExpiredIsinTransfer >> LastDepositDate for exceptional registries is null for isin : " + isin);
				}
				
				session.flush();
			}
			else
				MkkLogger.log(MkkLevel.INFO, "processOneExpiredIsinTransfer >> LastDepositDate has not been updated because of exceptional investor case. Isin : " + isin);
			
			spOut.put(RUN_DETAIL, isin + " >> başarıyla işlenmiştir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US86_ELUS_PROCESS_EXPIRED_ISIN_TRANSFER_INSTRUCTION)
	public SP processExpiredIsinTransferInstruction(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT M.MBR_ID, AIM.CSD_ACC_ID_OID, COUNT(*)     			          ");
			queryBuilder.append("  FROM EC_EXPIRED_ISIN_TRANSACTIONS EIT, ACCS_IN_MBRS AIM, MEMBERS M ");
			queryBuilder.append(" WHERE EIT.RCV_CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID                   ");
			queryBuilder.append("   AND AIM.MBR_ID_OID    = M.OBJID                                   ");
			queryBuilder.append("   AND EIT.IS_SEC_ADD_DEF_TRANS = 'N'                                ");
			queryBuilder.append("   AND EIT.OP_STAT       = 'GR'					                  ");
			queryBuilder.append("   AND EIT.RECORD_STATUS = 'A'                                       ");
			queryBuilder.append("   AND AIM.RECORD_STATUS = 'A'                                       ");
			queryBuilder.append("   AND M.RECORD_STATUS   = 'A'                                       ");
			queryBuilder.append(" GROUP BY AIM.CSD_ACC_ID_OID, M.MBR_ID, AIM.MBR_ACC_NO               ");

			Session session = HibernateUtil.getSession();

			Query<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			List<Object[]> accountList = query.list();
			
			SP serviceSP = new SP(spIn);
			serviceSP.setServiceName(MksServiceEnum.US86_ELUS_PROCESS_ONE_LDH_ACCOUNT_FOR_EXPIRED_ISIN_TRANSFER);
			
			String mbrID;
			String rcvAccOid;
			BigDecimal recordCount;
			for (Object[] accountInfo : accountList) {
				mbrID       = (String)    accountInfo[0];
				rcvAccOid   = (String)    accountInfo[1];
				recordCount = (BigDecimal)accountInfo[2];
				
				serviceSP.put(PARAM_KEY_MBR_ID      , mbrID);
				serviceSP.put(PARAM_KEY_RCV_ACC_OID , rcvAccOid);
				
				ServiceExecuter.executeInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE);
				
				MkkLogger.log(MkkLevel.INFO, String.format("processExpiredIsinTransferInstruction >> mbrID [ %s ], recordCount [ %d ] sent to queue", mbrID, recordCount.intValue()));
			}
			
			spOut.put(RUN_DESC, accountList.size() + " hesaba aktarım için kayıtlar kuyruğa yönlendirilmiştir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US86_ELUS_PROCESS_ONE_LDH_ACCOUNT_FOR_EXPIRED_ISIN_TRANSFER)
	public SP processOneLDHAccountForExpiredIsin(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String mbrID      = spIn.getAsString(PARAM_KEY_MBR_ID);
			String rcvAccOid  = spIn.getAsString(PARAM_KEY_RCV_ACC_OID);
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select eit from ECExpiredIsinTransaction eit ");
			queryBuilder.append("  where eit.opStat           = 'GR' 	  	   ");
			queryBuilder.append("    and eit.isSecAddDefTrans = 'N'        	   ");
			queryBuilder.append("    and eit.rcvCsdAccIdOid   = :rcvAccOid 	   ");

			Session session = HibernateUtil.getSession();

			Query<ECExpiredIsinTransaction> query = session.createQuery(queryBuilder.toString());
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RCV_ACC_OID, rcvAccOid);
			
			List<ECExpiredIsinTransaction> ecExpiredIsinTransactionsList = query.list();
			
			String logPrefix = String.format("processOneLDHAccountForExpiredIsin : mbrID [ %s ] >> ", mbrID);
			MkkLogger.log(MkkLevel.INFO, logPrefix + " started.");

			SP instSp = new SP();
			instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			instSp.put(MKK_INST_CODE, ELLDH);
			instSp = ServiceExecuter.execute(instSp);
			String instCodeOid = instSp.getAsString(MKK_INST_CODE_OID);

			int successRecordCount = 0;
			int errorRecordCount   = 0;

			String batchUserCodeOid = new MbrUserModel().findMbrUserByMbrUsercode(MKK_BATCH_USER).getObjid();
			String instOid = "";

			SP spNotif = new SP();
			spNotif.put(USER_CODE_OID, batchUserCodeOid);
			
			String expiredIsinOid;
			String localTime = new MKKDateTime(false).toTimeString();
			String localDate = new MKKDateTime(true).toDateString();
			BigDecimal priority = new BigDecimal(TALIMAT_ONCELIK_BES);

			for (ECExpiredIsinTransaction ecExpiredIsinTransaction : ecExpiredIsinTransactionsList) {
				expiredIsinOid = ecExpiredIsinTransaction.getObjid();
				
				try {
					instOid = USUtil.createInstruction(USUtil.getTalimatID(),
					        Integer.toString(1),
					        instCodeOid,
					        localDate,
					        ecExpiredIsinTransaction.getAddDefCodeOid(),
					        ANLIK,
					        localTime,
					        ecExpiredIsinTransaction.getAmount(),
					        ecExpiredIsinTransaction.getAmount(),
					        localDate,
					        DEFAULT_INST_START_TIME,
					        localDate,
					        DEFAULT_INST_END_TIME,
					        PASIF,
					        priority,
					        ecExpiredIsinTransaction.getSdrMbrIdOid(),
					        ecExpiredIsinTransaction.getRcvMbrIdOid(),
					        ecExpiredIsinTransaction.getSdrCsdAccIdOid(),
					        ecExpiredIsinTransaction.getRcvCsdAccIdOid(),
					        ecExpiredIsinTransaction.getIsinMicOid(),
					        ecExpiredIsinTransaction.getSdrSubAccCodeOid(),
					        ecExpiredIsinTransaction.getRcvSubAccCodeOid(),
					        BigDecimal.ZERO,
					        BigDecimal.ONE,
					        messageOid).getAsString(MKK_INST_OID);
					
					spNotif.put(MKK_INST_OID , instOid);
					spNotif.put(EC_EXP_ISIN_TRANS_OID, expiredIsinOid);
					USUtil.makeNotification(spNotif, PURPOSE_US86_ELUS_PROCESS_EXPIRED_ISIN_TRANS_INST_NOTIF, 1, null, false);

					updateEcExpiredIsinTransaction(expiredIsinOid, USConstants.ONAY, instOid);
					successRecordCount++;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, expiredIsinOid + " islenirken hata alinmistir! Hata: ", e);
					
					spNotif.put(MKK_INST_OID , instOid);
					spNotif.put(EC_EXP_ISIN_TRANS_OID, expiredIsinOid);
					USUtil.makeNotification(spNotif, PURPOSE_US86_ELUS_PROCESS_EXPIRED_ISIN_TRANS_INST_NOTIF, 1, e, true);
					
					errorRecordCount++;
				}
			}
			
			session.flush();
			
			MkkLogger.log(MkkLevel.INFO, String.format("%s finished with successRecordCount [ %d ], errorRecordCount [ %d ]", logPrefix, successRecordCount, errorRecordCount));
			
			spOut.put(KSPParameterConstants.PARAM_KEY_RUN_DETAIL, String.format("%s >> Başarılı: %d, Hatalı: %d", mbrID, successRecordCount, errorRecordCount));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	public static void updateEcExpiredIsinTransaction(String objid, String opStat, String instOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			ECExpiredIsinTransaction isinTransaction = session.get(ECExpiredIsinTransaction.class, objid);
			isinTransaction.setOpStat(opStat);
			if(StringUtils.isNotEmpty(instOid))
				isinTransaction.setInstOid(instOid);
			
			EntityUtil.saveOrUpdateEntity(isinTransaction);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param isinMicOid
	 * @param mbrIdOid
	 * @param queryType >> A = All, E = Exceptional, NE = Not Exceptional
	 * @return M.MBR_ID, I.DET_CLASS_CODE, B.OBJID, B.MBR_ID_OID, B.CSD_ACC_ID_OID, B.ISIN_MIC_OID, B.ADD_DEF_CODE_OID, B.SUB_ACC_CODE_OID, B.BALANCE
	 * @throws KSPException
	 */
	protected static List<SP> getIsinBalanceWithoutIhrMember(String isinMicOid, String mbrIdOid, String queryType) throws KSPException {
		return getIsinBalanceWithoutIhrMember(isinMicOid, mbrIdOid, queryType, null);
	}
	
	/**
	 * 
	 * @param isinMicOid
	 * @param mbrIdOid
	 * @param queryType >> A = All, E = Exceptional, NE = Not Exceptional
	 * @param subAccOid
	 * @return M.MBR_ID, I.DET_CLASS_CODE, B.OBJID, B.MBR_ID_OID, B.CSD_ACC_ID_OID, B.ISIN_MIC_OID, B.ADD_DEF_CODE_OID, B.SUB_ACC_CODE_OID, B.BALANCE
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	protected static List<SP> getIsinBalanceWithoutIhrMember(String isinMicOid, String mbrIdOid, String queryType, String subAccOid) throws KSPException {
		List<SP> resultList = new ArrayList<>();
		
		try {
			Session session = HibernateUtil.getSession();
			
		    StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT M.MBR_ID, AIM.MBR_ACC_NO, B.OBJID, B.MBR_ID_OID, B.CSD_ACC_ID_OID, B.ISIN_MIC_OID, B.ADD_DEF_CODE_OID, B.SUB_ACC_CODE_OID, B.BALANCE ");
			queryBuilder.append("  FROM BALANCES B, MEMBERS M, ACCS_IN_MBRS AIM ");
			queryBuilder.append(" WHERE B.IS_LAST        = 'E'                ");
			queryBuilder.append("   AND B.BALANCE        > 0                  ");
			queryBuilder.append("   AND B.MBR_ID_OID     = M.OBJID            ");
			queryBuilder.append("   AND B.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
			queryBuilder.append("   AND B.ISIN_MIC_OID   = :isinMicOid  	  ");
			queryBuilder.append("   AND B.MBR_ID_OID    != :mbrIdOid    	  ");
			
			if(StringUtils.isNotEmpty(subAccOid))
				queryBuilder.append("   AND B.SUB_ACC_CODE_OID = :subAccOid ");
			
			if (!US86_QUERY_TYPE_ALL.equals(queryType)) {
				if (US86_QUERY_TYPE_EXCEPTIONAL.equals(queryType))
					queryBuilder.append(" AND EXISTS					  ");
				else
					queryBuilder.append(" AND NOT EXISTS				  ");

				queryBuilder.append(" (SELECT 1 FROM ACCOUNT_IDENTITIES AI, INVESTORS INV 	 ");
				queryBuilder.append("   WHERE INV.OBJID = AI.REGISTRY_NO_OID                 ");
				queryBuilder.append("     AND CSD_ACC_ID_OID    = B.CSD_ACC_ID_OID			 ");
				queryBuilder.append("     AND AI.RECORD_STATUS  = 'A'                        ");
				queryBuilder.append("     AND INV.RECORD_STATUS = 'A' 				         ");
				queryBuilder.append("     AND INV.REGISTRY_NO  IN (:regNoList) 				 ");
				queryBuilder.append("  )          											 ");
			}

			Query<Object[]> queryBalance = session.createNativeQuery(queryBuilder.toString());
			queryBalance.setParameter(QUERY_PARAM_ISIN_MIC_OID , isinMicOid);
			queryBalance.setParameter(QUERY_PARAM_MBR_ID_OID   , mbrIdOid);
			
			if(StringUtils.isNotEmpty(subAccOid))
				queryBalance.setParameter(QUERY_PARAM_SUB_ACC_OID, subAccOid);
			
			if (!US86_QUERY_TYPE_ALL.equals(queryType))
				queryBalance.setParameter(QUERY_PARAM_REG_NO_LIST, CacheUtil.getGeneralParamValueAsList(USConstants.GP_ELUS_EXC_REG_INFO));
			
			List<Object[]> balanceDetailList = queryBalance.list();
			if(!balanceDetailList.isEmpty()) {
				for (Object[] balanceDetail : balanceDetailList) {
					SP balanceDetailSP = new SP();
					balanceDetailSP.put(PARAM_KEY_AK_MBR_ID		        , String.valueOf(balanceDetail[0]));
					balanceDetailSP.put(PARAM_KEY_MBR_ACC_NO			, String.valueOf(balanceDetail[1]));
					balanceDetailSP.put(PARAM_KEY_BALANCE_OID			, String.valueOf(balanceDetail[2]));
					balanceDetailSP.put(PARAM_KEY_SDR_MBR_ID_OID		, String.valueOf(balanceDetail[3]));
					balanceDetailSP.put(PARAM_KEY_SDR_ACC_ID_OID		, String.valueOf(balanceDetail[4]));
					balanceDetailSP.put(PARAM_KEY_ISIN_MIC_OID			, String.valueOf(balanceDetail[5]));
					balanceDetailSP.put(PARAM_KEY_ADD_DEF_CODE_OID		, String.valueOf(balanceDetail[6]));
					balanceDetailSP.put(PARAM_KEY_SDR_SUB_ACC_CODE_OID	, String.valueOf(balanceDetail[7]));
					balanceDetailSP.put(PARAM_KEY_AMOUNT				, String.valueOf(balanceDetail[8]));
					
					resultList.add(balanceDetailSP);
				}
			}
		}
		catch (DaoException e) {
			ExceptionHandler.throwException(e);
		}
		
		return resultList;
	}
	
	/**
	 * 
	 * @param balanceDetailSP
	 * @param ldhAccount
	 * @param serbSubAccountOid
	 * @param isSecTransform
	 * @throws KSPException
	 */
	protected static void saveEcExpiredIsinTransaction(SP balanceDetailSP, Account ldhAccount, String serbSubAccountOid, String isSecTransform) throws KSPException {
		try {
			ECExpiredIsinTransaction ecExpiredIsinTransaction = new ECExpiredIsinTransaction();
			ecExpiredIsinTransaction.setSdrMbrIdOid(balanceDetailSP.getAsString(PARAM_KEY_SDR_MBR_ID_OID));
			ecExpiredIsinTransaction.setSdrCsdAccIdOid(balanceDetailSP.getAsString(PARAM_KEY_SDR_ACC_ID_OID));
			ecExpiredIsinTransaction.setSdrSubAccCodeOid(balanceDetailSP.getAsString(PARAM_KEY_SDR_SUB_ACC_CODE_OID));
			ecExpiredIsinTransaction.setIsinMicOid(balanceDetailSP.getAsString(PARAM_KEY_ISIN_MIC_OID));
			ecExpiredIsinTransaction.setAddDefCodeOid(balanceDetailSP.getAsString(PARAM_KEY_ADD_DEF_CODE_OID));
			ecExpiredIsinTransaction.setAmount(balanceDetailSP.get(PARAM_KEY_AMOUNT).toBigDecimal());
			ecExpiredIsinTransaction.setRcvCsdAccIdOid(ldhAccount.getObjid());
			ecExpiredIsinTransaction.setRcvMbrIdOid(ldhAccount.getAccsInMbrs().getMemberByMbrIdOid().getObjid());
			ecExpiredIsinTransaction.setRcvSubAccCodeOid(serbSubAccountOid);
			ecExpiredIsinTransaction.setIsSecAddDefTrans(isSecTransform);
			ecExpiredIsinTransaction.setOpDate(new MKKDateTime().getDateTime());
			ecExpiredIsinTransaction.setOpStat(USConstants.GIRIS);
			
			EntityUtil.saveOrUpdateEntity(ecExpiredIsinTransaction);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * 
	 * @param balanceDetailSP
	 * @param ldhAccount
	 * @param serbSubAccountOid
	 * @param isExcRegNoExistForIsin
	 * @throws KSPException
	 */
	private static void processIsinBalance(SP balanceDetailSP, Account ldhAccount, String serbSubAccountOid, String addDefCodeOidAcik, boolean isExcRegNoExistForIsin) throws KSPException {
		String balanceOid    = balanceDetailSP.getAsString(PARAM_KEY_BALANCE_OID);
		String sdrSubAccOid  = balanceDetailSP.getAsString(PARAM_KEY_SDR_SUB_ACC_CODE_OID);
		String addDefCodeOid = balanceDetailSP.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);

		boolean isSdrSubAccCodeSerb = serbSubAccountOid.equals(sdrSubAccOid);
		boolean isAddDefCodeOidAcik = addDefCodeOidAcik.equals(addDefCodeOid);

		// If balance in SERB the transfer it to LDH
		if (isSdrSubAccCodeSerb)
			saveEcExpiredIsinTransaction(balanceDetailSP, ldhAccount, serbSubAccountOid, KSPConstants.HAYIR);
		// If addDefCode = 'A' and there is any exception reg balance for this isin then transform it to KZ
		else if (isExcRegNoExistForIsin && isAddDefCodeOidAcik)
			saveEcExpiredIsinTransaction(balanceDetailSP, ldhAccount, serbSubAccountOid, KSPConstants.EVET);
		else
			MkkLogger.log(MkkLevel.INFO, String.format("No action taken for balanceOid [ %s ] because of isExcRegNoExistForIsin [ %b ], isAddDefCodeOidAcik [ %b ]",
			        balanceOid, isExcRegNoExistForIsin, isAddDefCodeOidAcik));
	}

	/**
	 * 
	 * @param isinMicOid
	 * @param mbrIdOid
	 * @return
	 * @throws KSPException
	 */
	private static boolean isBalanceExistsForExceptionalRegistries(String isinMicOid, String mbrIdOid) throws KSPException {
		return !getIsinBalanceWithoutIhrMember(isinMicOid, mbrIdOid, US86_QUERY_TYPE_EXCEPTIONAL, null).isEmpty();
	}

	private static java.util.Date getExcRegNoLastStorageDate(ECIsinDetail isinDetail) throws KSPException {
		try {
			ECCommStorageDate commStorageDate = USUtil.getECCommStorageDate(isinDetail.getCommType().getSecTypeCode(), isinDetail.getHarvestDate(), true);
			if(commStorageDate != null)
				return commStorageDate.getExcRegLastStorageDate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	private static void createECIsinDetailLog(ECIsinDetail ecIsinDetail, String messageOid) throws KSPException {
		ECIsinDetailLog ecIsinDetailLog = new ECIsinDetailLog();
		ecIsinDetailLog.setBranchOid(ecIsinDetail.getBranch()!=null?ecIsinDetail.getBranch().getObjid():null);
		ecIsinDetailLog.setCommClassOid(ecIsinDetail.getCommClass()!=null?ecIsinDetail.getCommClass().getObjid():null);
		ecIsinDetailLog.setCommGroupOid(ecIsinDetail.getCommGroup()!=null?ecIsinDetail.getCommGroup().getObjid():null);
		ecIsinDetailLog.setCommSubGroupOid(ecIsinDetail.getCommSubGroup()!=null?ecIsinDetail.getCommSubGroup().getObjid():null);
		ecIsinDetailLog.setCommTypeOid(ecIsinDetail.getCommType().getObjid());
		ecIsinDetailLog.setEcIsinDetail(ecIsinDetail);
		ecIsinDetailLog.setHarvestDate(ecIsinDetail.getHarvestDate());
		ecIsinDetailLog.setIsinMicOid(ecIsinDetail.getIsinMic().getObjid());
		ecIsinDetailLog.setLastDepositDate(ecIsinDetail.getLastDepositDate());
		ecIsinDetailLog.setOpDate(new MKKDateTime().getDateTime());
		ecIsinDetailLog.setOpStat(USConstants.ONAY);
		ecIsinDetailLog.setOpType(USConstants.OP_TYPE_UPDATE);
		ecIsinDetailLog.setEntryMsgIdOid(messageOid);
		ecIsinDetailLog.setAppCancMsgIdOid(messageOid);

		EntityUtil.saveOrUpdateEntity(ecIsinDetailLog);
	}
	
	private static void makeNotificationForLastDepositDateChange(ECIsinDetail ecIsinDetail, String messageOid) throws KSPException {
		String isin = ecIsinDetail.getIsinMic().getIsin().getIsin();
		
		SP secSp = new SP();
		secSp.put(PARAM_KEY_ISIN, isin);
		secSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		secSp = ServiceExecuter.execute(secSp);
		
		SP notifSP = new SP();
		notifSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID  , messageOid);
		notifSP.put(PARAM_KEY_ISLEM_TIPI					, "TANIMLAMA");
		notifSP.put(PARAM_KEY_ISIN_DESC                     , ecIsinDetail.getIsinMic().getIsin().getIsinDesc());
		notifSP.put(PARAM_KEY_ISIN							, ecIsinDetail.getIsinMic().getIsin().getIsin());
		notifSP.put(PARAM_KEY_ISIN_DESC                     , ecIsinDetail.getIsinMic().getIsin().getIsinDesc());
		notifSP.put(PARAM_KEY_LD_UYE_KODU					, CacheHelper.getCacheByOid(ecIsinDetail.getBranch().getMbrIdOid(), Member.class).getMbrId());
		notifSP.put(PARAM_KEY_LD_SUBE_KODU					, ecIsinDetail.getBranch().getBranchCode());
		notifSP.put(PARAM_KEY_SINIF                  		, null != ecIsinDetail.getCommClass() ? ecIsinDetail.getCommClass().getClassCode():KSPConstants.EMPTY);
		notifSP.put(PARAM_KEY_SINIF_ACIKLAMA         		, null != ecIsinDetail.getCommClass() ? ecIsinDetail.getCommClass().getClassDesc():KSPConstants.EMPTY);
		notifSP.put(PARAM_KEY_GRUP_CIRCIRLAMA_BOY    		, null != ecIsinDetail.getCommGroup() ? ecIsinDetail.getCommGroup().getGroupCode():KSPConstants.EMPTY);
		notifSP.put(PARAM_KEY_GRUP_CIRCIRLAMA_BOY_ACIKLAMA  , null != ecIsinDetail.getCommGroup() ? ecIsinDetail.getCommGroup().getGroupDesc():KSPConstants.EMPTY);
		notifSP.put(PARAM_KEY_TIP_CESIT_BOLGE        		, ecIsinDetail.getCommType().getCommCode());
		notifSP.put(PARAM_KEY_TIP_CESIT_BOLGE_ACIKLAMA      , ecIsinDetail.getCommType().getCommDesc());			
		notifSP.put(PARAM_KEY_MIN_TESLIM_MIKTARI     		, ecIsinDetail.getCommType().getMinimumAmount());
		notifSP.put(PARAM_KEY_ISLEM_KATSAYISI        		, ecIsinDetail.getCommType().getCommOpCoefficient());
		notifSP.put(PARAM_KEY_ALT_GRUP      		 		, null != ecIsinDetail.getCommSubGroup() ? ecIsinDetail.getCommSubGroup().getSubGroupCode():KSPConstants.EMPTY);
		notifSP.put(PARAM_KEY_ALT_GRUP_ACIKLAMA      		, null != ecIsinDetail.getCommSubGroup() ? ecIsinDetail.getCommSubGroup().getSubGroupDesc():KSPConstants.EMPTY);
		notifSP.put(PARAM_KEY_OLCU_BIRIMI            		, ecIsinDetail.getCommType().getCommUnit());
		notifSP.put(PARAM_KEY_SON_DEPOLAMA_TARIHI    		, MKKDateTimeUtil.formatAsMKKDate(ecIsinDetail.getLastDepositDate()));
		notifSP.put(PARAM_KEY_HASAT_DONEMI           		, ecIsinDetail.getHarvestDate());
		notifSP.put(PARAM_KEY_KIYMET_SINIFI          		, secSp.getAsString(PARAM_KEY_SEC_CLASS_CODE));
		notifSP.put(PARAM_KEY_KIYMET_SINIFI_ACIKLAMA 		, secSp.getAsString(PARAM_KEY_SEC_CLASS_DESC));
		notifSP.put(PARAM_KEY_KIYMET_TIPI            		, ecIsinDetail.getIsinMic().getIsin().getDetClassCode());
		notifSP.put(PARAM_KEY_KIYMET_TIPI_ACIKLAMA   		, USUtil.getSecTypeByCode(ecIsinDetail.getIsinMic().getIsin().getDetClassCode()).getAsString(PARAM_KEY_SEC_TYPE_DESC));
		notifSP.put(PARAM_KEY_ORIGIN            		    , ecIsinDetail.getOrigin());
		notifSP.put(PARAM_KEY_KIYMET_DURUMU                 , ecIsinDetail.getIsinMic().getSecStat());
		
		USUtil.makeNotification(notifSP, PURPOSE_EC_ISIN_DETAIL_NOTIF, 0, null, false);
	}
	
}