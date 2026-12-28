package tr.com.mkk.ksp.edistress.internal;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_DORMANT_OP_STATS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_OP_STATS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_PACKAGE_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_REPLY_FLAG;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_STATEMENT_FROM;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_AD;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_BABA_ADI;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_REQUEST_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DURUM;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_HBNO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_IS_SGK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_IS_SHORT_RESPONSE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MERNIS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PACKAGE_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_REPLY_FLAG;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_RESPONSE_ACC_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SOYAD;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TAX_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TAX_OFFICE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.interfaces.EDistressPackageInf;
import tr.com.mkk.dao.interfaces.EDistressRequestInf;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.edistress.internal.enums.PackageStatus;
import tr.com.mkk.ksp.edistress.internal.enums.RequestDormantStatusCode;
import tr.com.mkk.ksp.edistress.internal.enums.RequestReplyFlag;
import tr.com.mkk.ksp.edistress.internal.enums.RequestStatusCode;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public abstract class EDistressResponsePreparerEngine {
	
	public static int processRequestPackageList(List<EDistressPackageInf> requestPackageList, int maxQueryCount, boolean isForSGK) throws KSPException {
		int orderCount = 0;
		// Process each cancel package
		for (EDistressPackageInf edistressPackage : requestPackageList) {
			maxQueryCount -= orderCount;
			if (maxQueryCount > 0)
				orderCount += prepareResponseForRequestPackage(edistressPackage, maxQueryCount, isForSGK);
		}

		return orderCount;
	}
	
	public SP prepareResponseInNewTx(SP spIn , boolean isForSGK) throws KSPException {
		String requestOid = spIn.getAsString(SP_PARAM_DIST_REQUEST_OID);
		String logPrefix = "prepareResponseInNewTx : requestOid[ " + requestOid + " ] >> ";

		SP serviceSP  = new SP(spIn);
		try {
			if (isForSGK) {
				if (serviceSP.existsAndNotBlank(SP_PARAM_IS_SHORT_RESPONSE))
					serviceSP.setServiceName(MksServiceEnum.MKK_HC152_CREATE_EHACIZ_SHORT_RESPONSE);
				else
					serviceSP.setServiceName(MksServiceEnum.MKK_HC152_CREATE_EHACIZ_RESPONSE);
			}
			else {
				if (serviceSP.existsAndNotBlank(SP_PARAM_IS_SHORT_RESPONSE))
					serviceSP.setServiceName(MksServiceEnum.MKK_HC52_CREATE_EHACIZ_SHORT_RESPONSE);
				else
					serviceSP.setServiceName(MksServiceEnum.MKK_HC52_CREATE_EHACIZ_RESPONSE);
			}
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + " kayıt işleme başladı.");
			ServiceExecuter.executeInNewTx(serviceSP);
			MkkLogger.log(MkkLevel.INFO, logPrefix + " kayıt işleme bitti");
		}
		catch (KSPException kex) {
			String fatalErrorContent = (isForSGK ? "SGK" : "GIB") + " haciz cevap hazırlama sürecinde beklenmeyen bir hata oluştu!!\n\n";
			MkkLogger.log(MkkLevel.FATAL, fatalErrorContent + XmlUtil.formatXMLContent(serviceSP.convertSPToXml()), kex);
			if (!kex.getCode().equals(ErrorConstants.HC080_errorCode))
				updateDistressRequestReplyFlagInNewTx(requestOid, RequestReplyFlag.YANIT_VERILMEDI, isForSGK);
		}

		return null;
	}
	
	public static String createResponseAccountRecord(String responseOid, DistressList distressList, String addDefCodeOid, String isinMicOid, BigDecimal amount, BigDecimal tryAmount, boolean isForSGK) throws KSPException {
		// Create EDistressResponseAccount record
		SP createResponseAccSP = new SP();
		if(isForSGK)
			createResponseAccSP.setServiceName(MksServiceEnum.MKK_HC152_CREATE_EDISTRESS_RESPONSE_ACCOUNT);
		else
			createResponseAccSP.setServiceName(MksServiceEnum.MKK_HC52_CREATE_EDISTRESS_RESPONSE_ACCOUNT);
		
		createResponseAccSP.put(EDistressConstants.SP_PARAM_DIST_RESPONSE_OID , responseOid);
		createResponseAccSP.put(EDistressConstants.SP_PARAM_ADD_DEF_CODE_OID  , addDefCodeOid);
		createResponseAccSP.put(EDistressConstants.SP_PARAM_ISIN_MIC_OID      , isinMicOid);
		createResponseAccSP.put(EDistressConstants.SP_PARAM_AMOUNT            , amount);
		createResponseAccSP.put(EDistressConstants.SP_PARAM_TOTAL_TRL_AMOUNT  , tryAmount);
		createResponseAccSP.put(EDistressConstants.SP_PARAM_PL_LIST_OID       , distressList.getPlListOid());
		createResponseAccSP.put(EDistressConstants.SP_PARAM_SUB_ACC_ID_OID    , distressList.getFromSubAccIdOid());
		createResponseAccSP.put(EDistressConstants.SP_PARAM_CSD_ACC_ID_OID    , distressList.getFromCsdAccIdOid());
		createResponseAccSP.put(EDistressConstants.SP_PARAM_MBR_ID_OID        , distressList.getFromMbrIdOid());
		
		return ServiceExecuter.execute(createResponseAccSP).getAsString(SP_PARAM_RESPONSE_ACC_OID);
	}
	
	private static int prepareResponseForRequestPackage(EDistressPackageInf distressPackage, int maxQueryCount, boolean isForSGK) {
		int orderCount = 0;
		String packageId = distressPackage.getPackageId();
		try {
			MksServiceEnum processRequestService;
			if(isForSGK)
				processRequestService = MksServiceEnum.MKK_HC152_PREPARE_EDISTRESS_RESPONSE_RECORD;
			else
				processRequestService = MksServiceEnum.MKK_HC52_PREPARE_EDISTRESS_RESPONSE_RECORD;
			
			Session session = HibernateUtil.getSession(EDistressDS);

			List<EDistressRequestInf> requestList = getEDistressRequestListForPreparingResponse(packageId, maxQueryCount, isForSGK);
			
			String logPrefix;
			SP prepareSP = new SP();
			for (EDistressRequestInf request : requestList) {
				logPrefix = String.format("processRequestPackage : packageOid[ %s ] requestOid[ %s ] hbNo[ %s ] taxOffice[ %s ] >> ", request.getPackageId(), request.getObjid(), request.getHbno(), EDistressUtil.sixDigitFormattedTaxOffice(request.getTaxOffice()));
				try {
					// Update replyFlag to CEVAP_ISLENIYOR (3)
					updateDistressRequestReplyFlagInNewTx(request.getObjid(), RequestReplyFlag.CEVAP_ISLENIYOR, isForSGK);
					
					prepareSP.clear();
					prepareSP.setServiceName(processRequestService);
					prepareSP.put(SP_PARAM_TAX_OFFICE  , request.getTaxOffice());
					prepareSP.put(SP_PARAM_HBNO        , request.getHbno());
					prepareSP.put(SP_PARAM_MERNIS      , request.getMernis());
					prepareSP.put(SP_PARAM_TAX_NO      , request.getTaxNo());
					prepareSP.put(SP_PARAM_DURUM       , request.getOpStat());
					prepareSP.put(SP_PARAM_PACKAGE_ID  , packageId);
					prepareSP.put(SP_PARAM_DIST_REQUEST_OID , request.getObjid());
					
					if (request.getOpStat().equals(RequestStatusCode.YATIRIMCI_YOK.getDbValue())
					        || request.getOpStat().equals(RequestStatusCode.HESAP_YOK.getDbValue())
					        || request.getOpStat().equals(RequestStatusCode.BAKIYE_YOK.getDbValue())
					        || request.getOpStat().equals(RequestStatusCode.MUTABAKAT_SONRASI_BAKIYE_YOK.getDbValue())
					        || request.getOpStat().equals(RequestStatusCode.HACIZ_IPTAL.getDbValue())) {

						prepareSP.put(SP_PARAM_IS_SHORT_RESPONSE , true);
						prepareSP.put(SP_PARAM_AD                , request.getName());
						prepareSP.put(SP_PARAM_SOYAD             , request.getSurname());
						prepareSP.put(SP_PARAM_BABA_ADI          , request.getFatherName());
					}
					
					HibernateUtil.evict(request, session);
					
					ServiceExecuter.executeInQueueNewTx(prepareSP, JMSConstants.WEBLOGIC_JMS_EDISTRESS_QUEUE);
					MkkLogger.log(MkkLevel.INFO, logPrefix + "işlenmek üzere kuyruğa gönderildi.");
					
					orderCount++;
				}
				catch (Exception e) {
					// Reset replyFlag
					updateDistressRequestReplyFlagInNewTx(request.getObjid(), RequestReplyFlag.YANIT_VERILMEDI, isForSGK);
					
					MkkLogger.log(MkkLevel.ERROR, logPrefix + "kuyruğa gönderilirken beklenmeyen bir hata oluştu! ", e);
				}
			}
			
			if (getEDistressRepliedRequestCount(packageId, isForSGK) == distressPackage.getRecordCount()) {
				// Update packages to ON
				EDistressUtil.updateDistressPackageFlags(packageId, PackageStatus.CEVAPLAR_HAZIRLANDI, null, isForSGK);
				
				MkkLogger.log(MkkLevel.INFO, "processRequestPackage >> " + packageId + " paket cevaplar oluşturuldu olarak güncellendi.");
			}
			
			session.flush();
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.ERROR, "Error occured while preparing responses...", ex);
		}
		
		return orderCount;
	}
	
	private static void updateDistressRequestReplyFlagInNewTx(String requestOid, RequestReplyFlag replyFlag, boolean isSGK) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.UPDATE_EDISTRESS_REQUEST_FLAGS);
		serviceSP.put(SP_PARAM_IS_SGK           , isSGK);
		serviceSP.put(SP_PARAM_REPLY_FLAG       , replyFlag.getDbValue());
		serviceSP.put(SP_PARAM_DIST_REQUEST_OID , requestOid);
		ServiceExecuter.executeInNewTx(serviceSP);
	}
	
	@SuppressWarnings("unchecked")
	private static long getEDistressRepliedRequestCount(String packageId, boolean isForSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			StringBuilder requestCountQueryBuilder = new StringBuilder();
			requestCountQueryBuilder.append("  select count(request.objid) ");
			if(isForSGK)
				requestCountQueryBuilder.append("from ESGKDistressRequest request");
			else
				requestCountQueryBuilder.append("from EDistressRequest request");
			
			requestCountQueryBuilder.append(" where request.packageId = :packageId ");
			requestCountQueryBuilder.append("   and request.replyFlag = :replyFlag ");
			
			Query<Long> query = session.createQuery(requestCountQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_PACKAGE_ID , packageId);
			query.setParameter(QUERY_PARAM_REPLY_FLAG , RequestReplyFlag.YANIT_VERILDI.getDbValue());
			
			return query.uniqueResult().longValue();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return 0;
	}
	
	@SuppressWarnings("unchecked")
	private static List<EDistressRequestInf> getEDistressRequestListForPreparingResponse(String packageId, int maxQueryCount, boolean isSGK) throws KSPException {
		try {
			String entityName;
			if(isSGK)
				entityName = "ESGKDistressRequest";
			else
				entityName = "EDistressRequest";
						
			Session session = HibernateUtil.getSession(EDistressDS);

			StringBuilder requestQueryBuilder = new StringBuilder();
			requestQueryBuilder.append("select distressRequest ");
			requestQueryBuilder.append(QUERY_STATEMENT_FROM).append(entityName).append(" distressRequest");
			requestQueryBuilder.append(" where distressRequest.packageId = :packageId");
			requestQueryBuilder.append("   and distressRequest.replyFlag = :replyFlag");
			requestQueryBuilder.append("   and ((distressRequest.opStat  = :opStat and distressRequest.dormantOpStat in (:dormantOpStats)) or distressRequest.opStat in(:opStats))");
			
			Query<EDistressRequestInf> requestQuery = session.createQuery(requestQueryBuilder.toString());
			requestQuery.setMaxResults(maxQueryCount);
			requestQuery.setParameter(QUERY_PARAM_PACKAGE_ID       , packageId);
			requestQuery.setParameter(QUERY_PARAM_REPLY_FLAG       , RequestReplyFlag.YANIT_VERILMEDI.getDbValue());
			requestQuery.setParameter(QUERY_PARAM_OP_STAT          , RequestStatusCode.BAKIYE_VAR.getDbValue());
			
			// dormantOpStats 
			requestQuery.setParameterList(QUERY_PARAM_DORMANT_OP_STATS , new String[] { RequestDormantStatusCode.HAREKETSIZLESTIRME_IPTAL.getDbValue(), 
					                                                                    RequestDormantStatusCode.TEKRAR_HACIZ_KALKTI.getDbValue(),
					                                                                    RequestDormantStatusCode.TEKRAR_HACIZ_YAPILMADI.getDbValue(), 
					                                                                    RequestDormantStatusCode.TEKRAR_HACIZ_DEVAM.getDbValue() });
			
			// opStats
			requestQuery.setParameterList(QUERY_PARAM_OP_STATS         , new String[] { RequestStatusCode.YATIRIMCI_YOK.getDbValue(), 
                                                                                        RequestStatusCode.HESAP_YOK.getDbValue(),
                                                                                        RequestStatusCode.BAKIYE_YOK.getDbValue(),
                                                                                        RequestStatusCode.HACIZ_IPTAL.getDbValue(),
                                                                                        RequestStatusCode.MUTABAKAT_SONRASI_BAKIYE_YOK.getDbValue(),
                                                                                        RequestStatusCode.MUTABAKAT_SONRASI_BAKIYE_YOK_TEKRARLI.getDbValue() });
			return requestQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}
}