package tr.com.mkk.ksp.edistress.internal;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_E_DISTRESS_USER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.CANCEL_DEAD_STATE_LIST;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.EHACIZ_CEVAP_HESAP_YOK_IPTAL;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.OP_TYPE_C;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_FILE_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_PACKAGE_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_TAX_OFFICE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_STATEMENT_DELETE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_STATEMENT_FROM;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SENDER_HC60;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_CANCEL_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_REQUEST_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_IS_SGK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PACKAGE_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SOURCE;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.interfaces.EDistressCancelInf;
import tr.com.mkk.dao.interfaces.EDistressPackageInf;
import tr.com.mkk.dao.interfaces.EDistressRequestInf;
import tr.com.mkk.dao.interfaces.EDistressResponseInf;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.ksp.edistress.internal.enums.DistressType;
import tr.com.mkk.ksp.edistress.internal.enums.PackageReadFlag;
import tr.com.mkk.ksp.edistress.internal.enums.PackageStatus;
import tr.com.mkk.ksp.edistress.internal.enums.RequestDormantStatusCode;
import tr.com.mkk.ksp.edistress.internal.enums.RequestReplyFlag;
import tr.com.mkk.ksp.edistress.internal.enums.RequestStatusCode;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public abstract class EDistressCancellationEngine {

	public static int processCancelPackageList(List<EDistressPackageInf> cancelPackageList, String messageOid, int maxQueryCount, boolean isForSGK) throws KSPException {
		int orderCount = 0;
		// Process each cancel package
		for (EDistressPackageInf edistressPackage : cancelPackageList) {
			maxQueryCount -= orderCount;
			if (maxQueryCount > 0)
				orderCount += processCancelPackage(edistressPackage, messageOid, maxQueryCount, isForSGK);
		}

		// Update message table
		EDistressUtil.updateMessageOrderCount(messageOid, orderCount);
		
		return orderCount;
	}
	
	public SP processCancelRecordInNewTx(SP spIn, MksServiceEnum processorService, boolean isForSGK) throws KSPException {
		String cancelOid = spIn.getAsString(SP_PARAM_DIST_CANCEL_OID);
		String logPrefix = "processCancelRecord : cancelOid[ " + cancelOid + " ] >> ";

		SP serviceSP = new SP(spIn);
		try {
			serviceSP.setServiceName(processorService);
			MkkLogger.log(MkkLevel.INFO, logPrefix + " kayıt işleme başladı.");
			ServiceExecuter.executeLongInNewTx(serviceSP);
			MkkLogger.log(MkkLevel.INFO, logPrefix + " kayıt işleme bitti");
		}
		catch (Exception e) {
			KSPException kex = new KSPException(e);
			
			if(!kex.getCode().equals(ErrorConstants.M080_errorCode)) {
				EDistressCancelInf distressCancel = EDistressObjectFactory.getEDistressCancel(cancelOid, isForSGK);
				
				String logPostFix = "";
				Integer registryNo = getRegistryNo(distressCancel, isForSGK);
				
				boolean isDistBalanceDuplicateError = false;
				if(registryNo != null)
					isDistBalanceDuplicateError = EDistressUtil.hasInvestorDuplicateDistBalance(registryNo);	
				
				if (isDistBalanceDuplicateError) {
					logPostFix = "haciz iptal sürecinde mükerrer bakiye hatası bulunmaktadır!!\nRegistry_No : " + registryNo + " \n\n";
					List<EDistressRequestInf> requestList = getEDistressRequestListForCancelProcess(distressCancel.getTaxOffice(), distressCancel.getHbno(), isForSGK);
					if (!requestList.isEmpty())
						EDistressUtil.makeNotificationForDistBalanceError(spIn, registryNo, requestList.get(0), OP_TYPE_C, isForSGK);
				}
				else {
					logPostFix = "haciz iptal sürecinde beklenmeyen bir hata oluştu!!\\n\\n";
				}

				MkkLogger.log(MkkLevel.FATAL, (isForSGK ? "SGK" : "GIB") + logPostFix + XmlUtil.formatXMLContent(serviceSP.convertSPToXml()), kex);
			}
			else
				MkkLogger.log(MkkLevel.WARN, logPrefix + " beklenmeyen bir hata oluştu !!", kex);
			
			if (!kex.getCode().equals(ErrorConstants.HC080_errorCode))
				updateDistressCancelOpStatInNewTx(cancelOid, PackageStatus.GIRIS, isForSGK);
		}

		return null;
	}

	public static void processDistressCancelRecord(SP spin, EDistressCancelInf distressCancel, boolean isForSGK) throws KSPException {
		String distressRequestOid = "";
		String distressCancelOid  = distressCancel.getObjid();
		StringBuilder logBuilder  = new StringBuilder();
		String msgOid 			  = spin.getAsString(MESSAGE_PARAM_MESSAGE_OID);
		
		try {
			logBuilder.append("Haciz iptal\n");
			logBuilder.append("CANCEL_OID[ " + distressCancelOid + " ]  ");
			logBuilder.append("HBN[ "        + distressCancel.getHbno() + " ]  ");
			logBuilder.append("TAX_OFFICE[ " + distressCancel.getTaxOffice() + " ]\n\n");

			// Get request list for cancel operation
			List<EDistressRequestInf> requestList = getEDistressRequestListForCancelProcess(distressCancel.getTaxOffice(), distressCancel.getHbno(), isForSGK);

			if (requestList.isEmpty()) {
				logBuilder.append(" * İstek kaydı bulunamadı !\n");
			}
			else {
				EDistressPackageInf requestPackage;
				
				logBuilder.append("İstek İşlemleri :\n");
				logBuilder.append("--------------------------------------------------------\n");

				for (EDistressRequestInf distressRequest : requestList) {
					// For log
					distressRequestOid = distressRequest.getObjid();

					logBuilder.append("REQUEST_OID[ " + distressRequestOid + " ]\n");

					requestPackage = EDistressUtil.getEDistressPackage(distressRequest.getPackageId(), isForSGK);

					if (requestPackage != null) {
						// Lock the object
						EntityUtil.lockObjectWithNoWaitByServiceCall(distressRequest, EDistressDS, ErrorConstants.HC080_errorCode);

						logBuilder.append("İstek Durum Kodu : " + distressRequest.getOpStat() + ", Hareketsizlestirme Durumu : " + distressRequest.getDormantOpStat() + " \n");

						// Hareketsizleştirme iptal yapılmış ve haciz konmuş ise haczi kaldırıp, istek kaydının durumunu iptale çekiyoruz >> 5
						if ((RequestStatusCode.BAKIYE_VAR.getDbValue().equals(distressRequest.getOpStat()) &&
						        RequestDormantStatusCode.HAREKETSIZLESTIRME_IPTAL.getDbValue().equals(distressRequest.getDormantOpStat()))
						        || RequestStatusCode.MUTABAKAT_SONRASI_BAKIYE_YOK_TEKRARLI.getDbValue().equals(distressRequest.getOpStat())) {

							// Haciz Kaldırma
							EDistressUtil.removeDistress(msgOid,
									EDistressUtil.sixDigitFormattedTaxOffice(distressRequest.getTaxOffice()),
							        distressRequest.getHbno(),
							        distressRequest.getObjid(),
							        SENDER_HC60,
							        DistressType.E_HACIZ.getDbValue());

							logBuilder.append("* Haciz kaldirma islemi yapildi.\n");

							// Update edistress request opStat
							updateDistressRequestOpStat(distressRequest, RequestStatusCode.HACIZ_IPTAL);

							logBuilder.append("* Istek statusu HACIZ_IPTAL (5) yapildi. (4 + HI)\n");
						}
						// Hareketsizleştirme yapılmış fakat haciz daha konmamıştır. Hesabı tekrar hareketli hale getirip, istek kaydının durumunu iptale çekiyoruz >> 5
						else if (RequestStatusCode.BAKIYE_VAR.getDbValue().equals(distressRequest.getOpStat()) &&
						        RequestDormantStatusCode.HAREKETSIZLESTIRILDI.getDbValue().equals(distressRequest.getDormantOpStat())) {

							// Hareketsizleştirme İptal
							cancelDormantAccount(msgOid,
							        distressRequest.getObjid(),
							        spin.getAsString(MESSAGE_PARAM_SENDER_REFERENCE),
							        spin.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE),
							        spin.getAsString(MESSAGE_PARAM_SENDER_USER),
							        SENDER_HC60);

							logBuilder.append("* Hesap hareketsizlesirme iptal islemi tamamlandi\n");

							// Update edistress request opStat
							updateDistressRequestOpStat(distressRequest, RequestStatusCode.HACIZ_IPTAL);
							
							// WLUPG-857
							EDistressUtil.makeNotificationForCancelOperation(spin, distressRequest, isForSGK);
							
							logBuilder.append("* Istek statusu HACIZ_IPTAL (5) yapildi ve bildirim çıkıldı. (4 + HE)\n");
						}
						// Ölü durumlarda ise sadece istek kaydının durumunu iptale çekiyoruz >> 5
						else if (isDeadStateForCancel(distressRequest.getOpStat())) {
							// Update edistress request opStat
							updateDistressRequestOpStat(distressRequest, RequestStatusCode.HACIZ_IPTAL);

							logBuilder.append("* Istek statusu HACIZ_IPTAL (5) yapildi. (Ölü Durumlar)\n");
						}

						// Get response list
						List<EDistressResponseInf> responseList = EDistressUtil.getEDistressResponseList(distressRequest.getPackageId(), distressRequest.getTaxOffice(), distressRequest.getHbno(), isForSGK);

						if (responseList != null && !responseList.isEmpty()) {

							// Cevap paketi olusturulmamis olan kayıtları temizle
							for (EDistressResponseInf distressResponse : responseList) {
								if (StringUtils.isEmpty(distressResponse.getResponsePackageId())) {
									// Update response
									updateDistressResponseOpStat(distressResponse, EHACIZ_CEVAP_HESAP_YOK_IPTAL);

									// Delete all response records
									deleteAllResponseRelations(distressResponse.getObjid(), isForSGK);

									logBuilder.append("* " + distressResponse.getObjid() + " icin kayıtlar temizlendi.\n");
								}
							}
						}
						else {
							// Istek Paket durumu GR degil ise GR ye cek
							if (!requestPackage.getOpStat().equals(PackageStatus.GIRIS.getDbValue())) {
								// Update packages to GR
								EDistressUtil.updateDistressPackageFlags(requestPackage.getPackageId(), PackageStatus.GIRIS, null, isForSGK);
								
								logBuilder.append("* " + requestPackage.getObjid() + " Paket durumu GR olmadigindan GR ye cekildi.\n");
							}

							updateDistressRequestReplyFlag(distressRequest, RequestReplyFlag.YANIT_VERILMEDI);

							logBuilder.append("* Cevap verilmediginden dolayi YANIT_FLAG = 0 yapildi\n");
						}
					}
					else
						logBuilder.append("Haciz paket kaydı bulunmamaktadır !!\n");

					logBuilder.append("--------------------------------------------------------\n");
				}
			}

			// Update EDistress Cancel record OpStat
			EDistressUtil.updateDistressCancelOpStat(distressCancel, PackageStatus.ISTEK_GONDERILDI);
			
		}
		catch (Exception e) {
			logBuilder.append("Error occured !! >> " + e.getMessage());
			MkkLogger.log(MkkLevel.WARN, "processDistressRemoval >> cancelOid[ " + distressCancelOid + " ], requestOid[ " + distressRequestOid + " ] Error was occured !", e);
			ExceptionHandler.throwException(e);
		}
		finally {
			MkkLogger.log(MkkLevel.INFO, logBuilder.toString());
		}
	}
	
	private static int processCancelPackage(EDistressPackageInf distressPackage, String messageOid, int maxQueryCount, boolean isForSGK) {
		int orderCount = 0;
		String packageID = distressPackage.getPackageId();
		try {
			
			MksServiceEnum cancelService;
			if(isForSGK)
				cancelService = MksServiceEnum.MKK_HC160_PROCESS_EDISTRESS_CANCEL_RECORD;
			else
				cancelService = MksServiceEnum.MKK_HC60_PROCESS_EDISTRESS_CANCEL_RECORD;
			
			// Get cancel process oid list
			List<String> cancelOidList = getEDistressCancelList(packageID, maxQueryCount, isForSGK);
			
			String logPrefix;
			SP serviceSP = new SP();
			for (String distressCancelOid : cancelOidList) {
				logPrefix = "processCancelPackage : cancelOid[ " + distressCancelOid + " ] >> ";
				try {
					// Update opStat to PAKET_KUYRUKTA_ISLENIYOR (W)
					updateDistressCancelOpStatInNewTx(distressCancelOid, PackageStatus.KUYRUKTA_ISLENIYOR, isForSGK);
					
					serviceSP.clear();
					serviceSP.setServiceName(cancelService);
					serviceSP.put(SP_PARAM_DIST_CANCEL_OID         , distressCancelOid);
					serviceSP.put(SP_PARAM_PACKAGE_ID              , packageID);
					serviceSP.put(MESSAGE_PARAM_MESSAGE_OID        , messageOid);
					serviceSP.put(MESSAGE_PARAM_SENDER_USER        , MKK_E_DISTRESS_USER);
					serviceSP.put(MESSAGE_PARAM_SENDER_MEMBER_CODE , MKK_CODE);
					serviceSP.put(MESSAGE_PARAM_SENDER_REFERENCE   , "");

					ServiceExecuter.executeInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_EDISTRESS_CANCELLATION_QUEUE);

					MkkLogger.log(MkkLevel.INFO, logPrefix + "işlenmek üzere kuyruğa gönderildi.");
					
					orderCount++;
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.ERROR, logPrefix + " kayit işlenirken hata alındı !!", ex);
					
					// Reset opStat to GIRIS (GR)
					updateDistressCancelOpStatInNewTx(distressCancelOid, PackageStatus.GIRIS, isForSGK);
				}
			}
			
			if (getEDistressCancelCount(packageID, isForSGK) == 0) {
				// Update packages to IP
				EDistressUtil.updateDistressPackageFlags(packageID, PackageStatus.IPTAL_GONDERILDI, PackageReadFlag.OKUNDU, isForSGK);
				MkkLogger.log(MkkLevel.INFO, "processCancelPackage : " + packageID + " paketi IP olarak güncellendi.");
			}
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.FATAL, "Error occured while processing cancel record !!", ex);
		}
		
		return orderCount;
	}
	
	private static void deleteAllResponseRelations(String distressResponseOid, boolean isForSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);

			String entityNameDha;
			String entityNameAccount;
			if (isForSGK) {
				entityNameAccount = "ESGKDistressResponseAccount";
				entityNameDha = "ESGKDistressResponseAccountDHA";
			}
			else {
				entityNameAccount = "EDistressResponseAccount";
				entityNameDha = "EDistressResponseAccountDHA";
			}

			String deleteQueryDhaStr = QUERY_STATEMENT_DELETE + entityNameDha + " where distressResponseAccountOid in (select objid from " + entityNameAccount + " where distressResponseOid = :responseOid )";
			String deleteQueryAccountStr = QUERY_STATEMENT_DELETE + entityNameAccount + " where distressResponseOid = :responseOid";
			
			Query<?> deleteDhaQuery = session.createQuery(deleteQueryDhaStr);
			deleteDhaQuery.setParameter(EDistressConstants.QUERY_PARAM_RESPONSE_OID, distressResponseOid);
			int deletedDHACount = deleteDhaQuery.executeUpdate();

			Query<?> deleteAccountQuery = session.createQuery(deleteQueryAccountStr);
			deleteAccountQuery.setParameter(EDistressConstants.QUERY_PARAM_RESPONSE_OID, distressResponseOid);
			int deletedAccountCount = deleteAccountQuery.executeUpdate();

			MkkLogger.log(MkkLevel.INFO, "deleteAllResponseRelations >> deleteAccountCount: " + deletedAccountCount + ", deletedDHACount: " + deletedDHACount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void updateDistressRequestOpStat(EDistressRequestInf distressRequest, RequestStatusCode statusCode) throws KSPException {
		distressRequest.setOpStat(statusCode.getDbValue());
		
		EntityUtil.saveOrUpdateEntity(distressRequest, EDistressDS);
	}
	
	private static void updateDistressRequestReplyFlag(EDistressRequestInf distressRequest, RequestReplyFlag replyFlag) throws KSPException {
		distressRequest.setReplyFlag(replyFlag.getDbValue());
		
		EntityUtil.saveOrUpdateEntity(distressRequest, EDistressDS);
	}
	
	private static void updateDistressResponseOpStat(EDistressResponseInf distressResponse, Integer opStat) throws KSPException {
		distressResponse.setOpStat(opStat);
		
		EntityUtil.saveOrUpdateEntity(distressResponse, EDistressDS);
	}
	
	private static void updateDistressCancelOpStatInNewTx(String cancelOid, PackageStatus opStat, boolean isSGK) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.UPDATE_EDISTRESS_CANCEL_OP_STAT);
		serviceSP.put(SP_PARAM_IS_SGK          , isSGK);
		serviceSP.put(SP_PARAM_OP_STAT         , opStat.getDbValue());
		serviceSP.put(SP_PARAM_DIST_CANCEL_OID , cancelOid);
		ServiceExecuter.executeInNewTx(serviceSP);
	}
	
	private static void cancelDormantAccount(String msgIdOid, String distRequestOid, String senderReference, String senderMember, String sender, String source) throws KSPException {
		try {
			SP docSp = new SP();
			docSp.setServiceName(MksServiceEnum.CANCEL_DORMANT_ACCOUNT_BY_REQ_OID);
			docSp.put(SP_PARAM_DIST_REQUEST_OID       , distRequestOid);
			docSp.put(MESSAGE_PARAM_MESSAGE_OID       , msgIdOid);
			docSp.put(MESSAGE_PARAM_SENDER_REFERENCE  , senderReference);
			docSp.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			docSp.put(MESSAGE_PARAM_SENDER_USER       , sender);
			docSp.put(SP_PARAM_SOURCE                 , source);
			ServiceExecuter.execute(docSp); 
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	private static boolean isDeadStateForCancel(String state) {
		return CANCEL_DEAD_STATE_LIST.contains(state);
	}

	@SuppressWarnings("unchecked")
	private static long getEDistressCancelCount(String packageId, boolean isForSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			StringBuilder cancelCountQueryBuilder = new StringBuilder();
			cancelCountQueryBuilder.append("  select count(distCancel.objid) ");
			if(isForSGK)
				cancelCountQueryBuilder.append("from ESGKDistressCancel distCancel");
			else
				cancelCountQueryBuilder.append("from EDistressCancel distCancel");
			
			cancelCountQueryBuilder.append("   where distCancel.packageId = :packageId");
			cancelCountQueryBuilder.append("     and distCancel.opStat   <> :opStat");
			
			Query<Long> query = session.createQuery(cancelCountQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_PACKAGE_ID , packageId);
			query.setParameter(QUERY_PARAM_OP_STAT    , PackageStatus.ISTEK_GONDERILDI.getDbValue());
			
			return query.uniqueResult().longValue();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return 0;
	}
	
	@SuppressWarnings("unchecked")
	private static List<EDistressRequestInf> getEDistressRequestListForCancelProcess(String taxOffice, String fileNo, boolean isSGK) throws KSPException {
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
			requestQueryBuilder.append(" where distressRequest.hbno      = :fileNo   ");
			requestQueryBuilder.append("   and distressRequest.taxOffice = :taxOffice");
			requestQueryBuilder.append("   and distressRequest.opStat   <> :opStat   ");
			
			Query<EDistressRequestInf> requestQuery = session.createQuery(requestQueryBuilder.toString());
			requestQuery.setParameter(QUERY_PARAM_TAX_OFFICE , taxOffice);
			requestQuery.setParameter(QUERY_PARAM_FILE_NO    , fileNo);
			requestQuery.setParameter(QUERY_PARAM_OP_STAT    , RequestStatusCode.HACIZ_IPTAL.getDbValue());
			
			return requestQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	private static List<String> getEDistressCancelList(String packageId, int maxQueryCount, boolean isSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			StringBuilder cancelQueryBuilder = new StringBuilder();
			cancelQueryBuilder.append("   select cancel.objid ");
			if(isSGK)
				cancelQueryBuilder.append(" from ESGKDistressCancel cancel");
			else
				cancelQueryBuilder.append(" from EDistressCancel cancel");
			
			cancelQueryBuilder.append(" where cancel.opStat        = :opStat");
			cancelQueryBuilder.append("   and cancel.packageId     = :packageId");
			
			Query<String> cancelQuery = session.createQuery(cancelQueryBuilder.toString());
			cancelQuery.setParameter(QUERY_PARAM_PACKAGE_ID , packageId);
			cancelQuery.setParameter(QUERY_PARAM_OP_STAT    , PackageStatus.GIRIS.getDbValue());
			cancelQuery.setMaxResults(maxQueryCount);
			
			return cancelQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
	private static Integer getRegistryNo(EDistressCancelInf distressCancel, boolean isForSGK) throws KSPException {
		try {
			String distType = isForSGK ? DistressType.E_SGK_HACIZ.getDbValue() : DistressType.E_HACIZ.getDbValue();
			DistressInformation distressInformation = EDistressUtil.getDistressInformation(distType, distressCancel.getHbno(), EDistressUtil.sixDigitFormattedTaxOffice(distressCancel.getTaxOffice()));
			if (distressInformation != null) {
				SP invSp = new SP();
				invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
				invSp.put(PARAM_KEY_OID, distressInformation.getDistressInvOid());
				invSp = ServiceExecuter.execute(invSp);
				return invSp.existsAndNotBlank(PARAM_KEY_REG_NO) ? invSp.get(PARAM_KEY_REG_NO).toInteger() : null;
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return null;
	}

}