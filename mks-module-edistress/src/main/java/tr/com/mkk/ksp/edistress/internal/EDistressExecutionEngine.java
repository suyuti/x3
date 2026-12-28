package tr.com.mkk.ksp.edistress.internal;

import static tr.com.mkk.ksp.common.intface.KSPConstants.ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CURR_CODE_TRL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.GIB;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_E_DISTRESS_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SGK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.EHACIZ_TEKRAR;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.HACIZ_ACIKLAMA_E_HACIZ;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.HACIZ_ACIKLAMA_E_SGK_HACIZ;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.MSG_CHANNEL_EDISTRESS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.OP_TYPE_G;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_DOC_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_DORMANT_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_REC_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_REQUEST_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_SOURCE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_TAX_OFFICE_CODE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SENDER_HC150;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SENDER_HC50;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_REQUEST_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_ACIKLAMA;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_ALACAK_MIKTARI;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_ALACAK_PARA_BIRIMI;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_BEKLENEN_ALACAK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_BILDIRIM_TARIHI;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_DOSYA_NUMARASI;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_EDISTRESS_REQ_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_FERILERI_ICER;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_ICRA_DAIRESI;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_INV_REG_NO_TABLE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_KARAR;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_MSG_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_OTOMATIK_HACIZ;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_SENDER;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_SENDER_MEMBER;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_SOURCE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_TEKRAR_ALACAK_MIKTARI;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_VERGI_DAIRESI;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_YATIRIMCI_SICIL;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_REG_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SOURCE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TOTAL_TRL_AMOUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.STAT_HC_ONLINE_CONFORM_YES_APPROVE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.dao.interfaces.EDistressPackageInf;
import tr.com.mkk.dao.interfaces.EDistressRequestInf;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.TaxOffice;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.edistress.internal.enums.DistressType;
import tr.com.mkk.ksp.edistress.internal.enums.RequestDormantStatusCode;
import tr.com.mkk.ksp.edistress.internal.enums.RequestStatusCode;
import tr.com.mkk.ksp.edistress.orm.EDistressRequest;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressRequest;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public abstract class EDistressExecutionEngine {
	
	public SP processRequestRecords(String messageId, String messageOid, int maxQueryCount, MksServiceEnum processorService, boolean isSGK) throws KSPException {
		SP outSP = new SP();
		int orderCount = 0;
		
		try {
			String logPrefix = "";
			SP serviceSP = new SP();
			
			// Confirmed edistress request list
			List<String> confirmedRequestOidList = getConfirmedDistRequestList(maxQueryCount, isSGK);

			MkkLogger.log(MkkLevel.INFO, String.format("Mutabakat süreci tamamlanmış istek sayısı [ %d ]", confirmedRequestOidList.size()));

			for (String requestOid : confirmedRequestOidList) {
				logPrefix = String.format("process : requestOid[ %s ] >> ", requestOid);
				try {
					// Update opStat to KUYRUKTA_ISLENIYOR (9)
					EDistressUtil.updateDistressRequestOpStatInNewTx(requestOid, RequestStatusCode.KUYRUKTA_ISLENIYOR, isSGK);

					serviceSP.clear();
					serviceSP.put(SP_PARAM_DIST_REQUEST_OID, requestOid);
					serviceSP.put(MESSAGE_PARAM_MESSAGE_OID, messageOid);
					serviceSP.put(MESSAGE_PARAM_MESSAGE_ID, messageId);
					serviceSP.setServiceName(processorService);

					ServiceExecuter.executeInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_EDISTRESS_EXECUTION_QUEUE);

					MkkLogger.log(MkkLevel.INFO, logPrefix + "işlenmek üzere kuyruğa gönderildi.");
					orderCount++;
				}
				catch (Exception e) {
					// Reset opStat to BAKIYE_VAR (4)
					EDistressUtil.updateDistressRequestOpStatInNewTx(requestOid, RequestStatusCode.BAKIYE_VAR, isSGK);

					MkkLogger.log(MkkLevel.ERROR, logPrefix + "kuyruğa gönderilirken beklenmeyen bir hata oluştu! ", e);
				}
			}
			
			EDistressUtil.updateMessageOrderCount(messageOid, orderCount);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.ERROR, "Error occured in distress executing engine", ex);
		}

		return outSP;
	}
	
	public SP processRequestRecordInNewTx(SP spIn, MksServiceEnum processorService, boolean isSGK) throws KSPException {
		String requestOid = spIn.getAsString(SP_PARAM_DIST_REQUEST_OID);
		String logPrefix = "processRequestRecord : requestOid[ " + requestOid + " ] >> ";

		SP serviceSP = new SP(spIn);
		try {
			serviceSP.setServiceName(processorService);
			MkkLogger.log(MkkLevel.INFO, logPrefix + " kayıt işleme başladı.");
			ServiceExecuter.executeBatchInNewTx(serviceSP);
			MkkLogger.log(MkkLevel.INFO, logPrefix + " kayıt işleme bitti");
		}
		catch (Exception e) {
			KSPException kex = new KSPException(e);
			
			// bakiye hatası
			if (kex.getCode().equals(ErrorConstants.HC001_errorCode) || kex.getCode().equals(ErrorConstants.B001_errorCode)) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " bakiye yetersiz hatası alındı. Hata: " + kex.getMessage());
				updateEDistressRequestForBalanceError(requestOid, spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID), isSGK);
			}
			else {
				if (kex.getCode().equals(ErrorConstants.M080_errorCode)) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " beklenmeyen bir hata oluştu !!", kex);
				}
				else {
					EDistressRequestInf distressRequest = EDistressObjectFactory.getEDistressRequest(requestOid, isSGK);
					Integer registryNo = getRegistryNo(requestOid);
					
					String fatalErrorContent = "";
					if (kex.getCode().equals(ErrorConstants.H103_errorCode)) {
						String isinDesc = "";
						String isinCode = getIsinCodeFromException(kex);
						if(StringUtils.isNotBlank(isinCode)) {
							isinDesc = EDistressUtil.getIsinDesc(isinCode);
							EDistressUtil.makeNotificationForPassiveIsin(spIn, registryNo, isinCode, isinDesc, distressRequest, isSGK);	
						}
						
						fatalErrorContent = String.format("%s haciz koyma sürecinde pasif durumdaki kıymet hatası bulunmaktadır!!%n Package_Oid : %s%n Request_Oid : %s%n Registry_No : %s%n Isin_Code   : %s%n Isin_Desc   : %s%n VdKodu      : %s%n HbNo        : %s %n%n",
						        EDistressUtil.getEdistressInstitutionName(isSGK), 
						        distressRequest.getPackageId(), 
						        distressRequest.getObjid(), 
						        registryNo, 
						        isinCode, 
						        isinDesc,
						        EDistressUtil.sixDigitFormattedTaxOffice(distressRequest.getTaxOffice()), distressRequest.getHbno());
					}
					else {
						boolean isDistBalanceDuplicateError = false;
						if (registryNo != null)
							isDistBalanceDuplicateError = EDistressUtil.hasInvestorDuplicateDistBalance(registryNo);
						
						String logFormat = "";
						if (isDistBalanceDuplicateError) {
							logFormat = "%s haciz koyma sürecinde mükerrer bakiye hatası bulunmaktadır!!%n Package_Oid : %s%n Request_Oid : %s%n Registry_No : %s%n VdKodu      : %s%n HbNo        : %s %n%n";
							EDistressUtil.makeNotificationForDistBalanceError(spIn, registryNo, distressRequest, OP_TYPE_G, isSGK);
						}
						else {
							logFormat = "%s haciz koyma sürecinde beklenmeyen bir hata oluştu!!%n Package_Oid : %s%n Request_Oid : %s%n Registry_No : %s%n VdKodu      : %s%n HbNo        : %s %n%n";
						}
						
						fatalErrorContent = String.format(logFormat,
														  EDistressUtil.getEdistressInstitutionName(isSGK), 
														  distressRequest.getPackageId(), 
														  distressRequest.getObjid(), 
														  registryNo, 
														  EDistressUtil.sixDigitFormattedTaxOffice(distressRequest.getTaxOffice()), 
														  distressRequest.getHbno());
					}
					
					MkkLogger.log(MkkLevel.FATAL, fatalErrorContent + XmlUtil.formatXMLContent(serviceSP.convertSPToXml()), kex);
				}
				
				if (!kex.getCode().equals(ErrorConstants.HC080_errorCode))
					// Update opStat to BAKIYE_VAR (4)
					EDistressUtil.updateDistressRequestOpStatInNewTx(requestOid, RequestStatusCode.BAKIYE_VAR, isSGK);
			}
		}

		return null;
	}

	// For common usage of HC50 and HC150
	public static void executeAutoDistress(SP spIn, EDistressRequestInf request, boolean isSGK) throws KSPException {
		try {
			boolean canUpdateDormantOpStat= false;
			boolean canExecuteAutoDistress= false;
			String messageId              = spIn.getAsString(MESSAGE_PARAM_MESSAGE_ID);
			String messageOid             = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			BigDecimal creditAmount       = BigDecimal.ZERO;
			BigDecimal repeatCreditAmount = BigDecimal.ZERO;
			String requestOid             = request.getObjid();
			String taxOfficeCode          = EDistressUtil.sixDigitFormattedTaxOffice(request.getTaxOffice());
			String hbNo                   = request.getHbno();
			BigDecimal blokageAmount      = request.getAmount();
			String repeatFlag             = request.getRepeatFlag();
			
			String distressDesc;
			String senderSource;
			String distressType;
			String taxOfficeSource;
			Integer investorRegNo;
			if(isSGK) {
				taxOfficeSource = SGK;
				senderSource = SENDER_HC150;
				distressDesc = HACIZ_ACIKLAMA_E_SGK_HACIZ;
				distressType = DistressType.E_SGK_HACIZ.getDbValue();
			} else {
				taxOfficeSource = GIB;
				senderSource = SENDER_HC50;
				distressDesc = HACIZ_ACIKLAMA_E_HACIZ;
				distressType = DistressType.E_HACIZ.getDbValue();
			}
			
			// Get ContentDate of Package (BANKA_IN)
			String contentDate = getEDistressPackageContentDate(request.getPackageId(), isSGK);
			
			String logPrefix = String.format("createAutoDistress : distType [ %s ] requestOid[ %s ] hbNo[ %s ] taxOffice[ %s ] >> ", distressType, requestOid, hbNo, taxOfficeCode);
			
			// Get registyNo of investors whose request confirmed
			List<Integer> confirmedInvestorRegNoList = getConfirmedInvestorList(requestOid);

			Session session = HibernateUtil.getSession(EDistressDS);
			
			// If no record then exit
			if (confirmedInvestorRegNoList.isEmpty()) {
				MkkLogger.log(MkkLevel.WARN, logPrefix.concat("mutabakat süreci tamamlanmamış !!"));
				
				// EDistressCancel tablosunda iptal kayıdı olup olmadığına bakılır
				if (EDistressUtil.isCancelPackageExists(EDistressUtil.eightDigitFormattedTaxOffice(taxOfficeCode), hbNo, isSGK)) {
					MkkLogger.log(MkkLevel.INFO, logPrefix.concat("kaydın iptali gelmiştir, durumu 5 yapıldı !"));
					
					request.setOpStat(RequestStatusCode.HACIZ_IPTAL.getDbValue());
					session.update(request);
					session.flush();
				}
				
				return;
			}
			
			// Check taxOffice
			TaxOffice taxOffice = getTaxOfficeByTaxOfficeCode(taxOfficeCode, taxOfficeSource);
			if ((null == taxOffice || StringUtils.isEmpty(taxOffice.getTaxOfficeDesc())))
				throw new KSPException(ErrorConstants.HC070_errorCode, taxOfficeCode + " nolu Vergi Dairesi Tanımlı Değil veya Açıklama sahası boş", new String[] { taxOfficeCode });

			
			// Deciding execute auto distress or not
			if (!repeatFlag.equals(EHACIZ_TEKRAR)) {
				creditAmount           = blokageAmount;
				canExecuteAutoDistress = true; // Execute Auto Distress Below !!
				
				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("otomatik haciz koyuluyor (Tekrarsız) creditAmount: " + creditAmount));
			}
			else {
				BigDecimal guncelHacizTutari = EDistressUtil.getCurrentDistressBalance(hbNo, taxOfficeCode, distressType).get(SP_PARAM_TOTAL_TRL_AMOUNT).toBigDecimal();
				
				if (blokageAmount.compareTo(guncelHacizTutari) > 0) {
					// bloke tutar eğer güncel haciz tutarından büyük ise
					creditAmount           = blokageAmount.subtract(guncelHacizTutari);
					repeatCreditAmount     = blokageAmount;
					canExecuteAutoDistress = true; // Execute Auto Distress Below!!
					
					MkkLogger.log(MkkLevel.INFO, logPrefix.concat("bloke tutar güncel haciz tutarından büyük, otomatik haciz koyuluyor (Tekrarlı) creditAmount: " + creditAmount));
				}
				else if (blokageAmount.compareTo(guncelHacizTutari) == 0) {
					// Cancel Dormant Account
					cancelDormantAccount(requestOid, messageOid, senderSource);
					
					// Update DistressInformation
					EDistressUtil.updateCurrentDistressInfo(hbNo, taxOfficeCode, distressType, blokageAmount);
					
					// Update to HI
					canUpdateDormantOpStat = true;
					
					MkkLogger.log(MkkLevel.INFO, logPrefix.concat("bloke tutar güncel haciz tutarına eşit"));
				}
				else if (blokageAmount.compareTo(guncelHacizTutari) < 0) {
					// bloke tutar eğer güncel haciz tutarından küçük ise
					BigDecimal gecmisBlokeTutar = EDistressUtil.getLastDistressBlockageAmount(taxOfficeCode, hbNo, distressType);
					if (blokageAmount.compareTo(gecmisBlokeTutar) < 0) {
						MkkLogger.log(MkkLevel.INFO, logPrefix.concat("bloke tutar son haciz tutarından küçük, haciz kaldırılıyor..."));
						
						EDistressUtil.removeDistress(messageOid, taxOfficeCode, hbNo, requestOid, senderSource, distressType, guncelHacizTutari.subtract(blokageAmount));
					}
					else {
						// Cancel Dormant Account
						cancelDormantAccount(requestOid, messageOid, senderSource);
					}
					
					// Update DistressInformation
					EDistressUtil.updateCurrentDistressInfo(hbNo, taxOfficeCode, distressType, blokageAmount);
					
					// Update to HI
					canUpdateDormantOpStat = true;
				}
			}
			
			if(canExecuteAutoDistress) {
				// Create Auto Distress Service SP
				SP serviceSP = new SP();
				serviceSP.putAll(spIn);
				serviceSP.setServiceName(MksServiceEnum.MKK_HC_CREATE_AUTO_DISTRESS);
				serviceSP.put(SP_PARAM_SOURCE					   , senderSource);
				serviceSP.put(SP_PARAM_MKK_HC_SENDER_MEMBER        , MKK_CODE);
				serviceSP.put(SP_PARAM_MKK_HC_SENDER               , MKK_E_DISTRESS_USER);
				serviceSP.put(SP_PARAM_MKK_HC_BILDIRIM_TARIHI      , contentDate);
				serviceSP.put(SP_PARAM_MKK_HC_DOSYA_NUMARASI       , hbNo);
				serviceSP.put(SP_PARAM_MKK_HC_ICRA_DAIRESI         , taxOffice.getTaxOfficeDesc());
				serviceSP.put(SP_PARAM_MKK_HC_VERGI_DAIRESI        , taxOffice.getTaxOfficeCode());
				serviceSP.put(SP_PARAM_MKK_HC_ALACAK_PARA_BIRIMI   , CURR_CODE_TRL);
				serviceSP.put(SP_PARAM_MKK_HC_BEKLENEN_ALACAK      , "0");
				serviceSP.put(SP_PARAM_MKK_HC_FERILERI_ICER        , "1");
				serviceSP.put(SP_PARAM_MKK_HC_KARAR                , "A");
				serviceSP.put(SP_PARAM_MKK_HC_OTOMATIK_HACIZ       , "1");
				serviceSP.put(SP_PARAM_MKK_HC_ACIKLAMA             , distressDesc);
				serviceSP.put(SP_PARAM_MKK_HC_MSG_OID              , messageOid);
				serviceSP.put(SP_PARAM_MKK_RT_MSG_ID               , messageId);
				serviceSP.put(SP_PARAM_MKK_HC_SOURCE               , MSG_CHANNEL_EDISTRESS);
				serviceSP.put(SP_PARAM_MKK_HC_EDISTRESS_REQ_OID    , requestOid);
				serviceSP.put(SP_PARAM_DIST_TYPE                   , distressType);
				serviceSP.put(SP_PARAM_MKK_HC_ALACAK_MIKTARI       , creditAmount);
				serviceSP.put(SP_PARAM_MKK_HC_TEKRAR_ALACAK_MIKTARI, repeatCreditAmount);
				
				// Add regNo list to serviceSP 
				for (int i = 0; i < confirmedInvestorRegNoList.size(); i++) {
					investorRegNo = confirmedInvestorRegNoList.get(i);

					serviceSP.put(SP_PARAM_MKK_HC_INV_REG_NO_TABLE, i, SP_PARAM_REG_NO, investorRegNo);
					serviceSP.put(SP_PARAM_MKK_HC_YATIRIMCI_SICIL, investorRegNo);
					MkkLogger.log(MkkLevel.INFO, logPrefix.concat(investorRegNo + " sicil numarası işlenecek."));
				}
				
				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("otomatik haciz koyuluyor..."));
				
				// Execute auto distress service
				ServiceExecuter.execute(serviceSP);
				
				// Update to HI
				canUpdateDormantOpStat = true;
			}
			
			// Lock the request object
			EDistressUtil.lockObject(request, session);
			
			// Update to HI
			if (canUpdateDormantOpStat)
				request.setDormantOpStat(RequestDormantStatusCode.HAREKETSIZLESTIRME_IPTAL.getDbValue());
						
			// Reset opstat
			request.setOpStat(RequestStatusCode.BAKIYE_VAR.getDbValue());
			session.update(request);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	@SuppressWarnings("unchecked")
	private static TaxOffice getTaxOfficeByTaxOfficeCode(String taxOfficeCode, String source) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<TaxOffice> query = session.createQuery("select tOffice from TaxOffice tOffice where tOffice.taxOfficeCode=:taxOfficeCode and tOffice.source=:source ");
			query.setParameter(QUERY_PARAM_TAX_OFFICE_CODE, taxOfficeCode);
			query.setParameter(QUERY_PARAM_SOURCE         , source);
			return query.uniqueResult();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	
		return null;
	}
	
	@SuppressWarnings("unchecked")
	private static List<Integer> getConfirmedInvestorList(String requestOid) throws KSPException {
		try {
			StringBuilder regNoQueryBuilder = new StringBuilder();
			regNoQueryBuilder.append("select distinct inv.registryNo from DistressOnlineConformity doc, Investor inv ");
			regNoQueryBuilder.append(" where doc.electronicDistressRequestOid = :requestOid ");
			regNoQueryBuilder.append("   and doc.invRegNoOid = inv.objid ");
			regNoQueryBuilder.append("   and doc.recStat     = :recStat ");
			regNoQueryBuilder.append("   and doc.opStat      = :opStat ");
			regNoQueryBuilder.append("   and not exists (select doc2.objid from DistressOnlineConformity doc2 ");
			regNoQueryBuilder.append("                    where doc2.electronicDistressRequestOid = doc.electronicDistressRequestOid ");
			regNoQueryBuilder.append("                      and doc2.opStat <> doc.opStat and doc2.recStat=:recStat) ");
			
			Session session = HibernateUtil.getSession();
			Query<Integer> regNoQuery = session.createQuery(regNoQueryBuilder.toString());
			regNoQuery.setParameter(QUERY_PARAM_REQUEST_OID , requestOid);
			regNoQuery.setParameter(QUERY_PARAM_REC_STAT    , ACTIVE);
			regNoQuery.setParameter(QUERY_PARAM_OP_STAT     , STAT_HC_ONLINE_CONFORM_YES_APPROVE);
			
			return regNoQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
	private static void updateEDistressRequestForBalanceError(String requestOid, String messageOid, boolean isSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			String senderSource;
			DistressType distressType;
			if(isSGK) {
				senderSource = SENDER_HC150;
				distressType = DistressType.E_SGK_HACIZ;
			} else {
				senderSource = SENDER_HC50;
				distressType = DistressType.E_HACIZ;
			}
			
			EDistressRequestInf distressRequest = EDistressObjectFactory.getEDistressRequest(requestOid, isSGK);
			
			distressRequest.setOpStat(RequestStatusCode.MUTABAKAT_SONRASI_BAKIYE_YOK.getDbValue());
			distressRequest.setDormantOpStat(RequestDormantStatusCode.HAREKETSIZLESTIRME_IPTAL.getDbValue());
			session.update(distressRequest);
			session.flush();
			
			if (distressRequest.getRepeatFlag().equals(EHACIZ_TEKRAR))
				EDistressUtil.updateCurrentDistressInfo(distressRequest.getHbno(), EDistressUtil.sixDigitFormattedTaxOffice(distressRequest.getTaxOffice()), distressType.getDbValue(), distressRequest.getAmount());
			
			cancelDormantAccount(distressRequest.getObjid(), messageOid, senderSource);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}
	
	@SuppressWarnings("unchecked")
	private static List<String> getConfirmedDistRequestList(int maxQueryCount, boolean isSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String requestTableName = HibernateUtil.getTableName(isSGK ? ESGKDistressRequest.class : EDistressRequest.class);
			
			StringBuilder confirmedRequestQueryBuilder = new StringBuilder();
			confirmedRequestQueryBuilder.append("SELECT R1.OID                                                                           ");
			confirmedRequestQueryBuilder.append("  FROM (SELECT DISTINCT REQUEST.OID, REQUEST.CREATION_DATE                              ");
			confirmedRequestQueryBuilder.append("		  FROM DIST_ONLINE_CONFORMITIES DOC, " + requestTableName +" REQUEST             ");
			confirmedRequestQueryBuilder.append("		 WHERE DOC.EDISTRESS_REQUEST_OID = REQUEST.OID                                   ");
			confirmedRequestQueryBuilder.append("		   AND DOC.REC_STAT				 = :recStat                                      ");
			confirmedRequestQueryBuilder.append("		   AND DOC.OP_STAT 				 = :docOpStat                                    ");
			confirmedRequestQueryBuilder.append("		   AND REQUEST.DURUM_KODU        = :opStat                                       ");
			confirmedRequestQueryBuilder.append("		   AND REQUEST.HAREKET_DURUM_KOD = :dormantOpStat                                ");
			confirmedRequestQueryBuilder.append("		   AND REQUEST.RECORD_STATUS     = 'A'                                           ");
			confirmedRequestQueryBuilder.append("		   AND DOC.RECORD_STATUS		 = 'A'                                  		 ");
			confirmedRequestQueryBuilder.append("		   AND NOT EXISTS (SELECT 1                                                      ");
			confirmedRequestQueryBuilder.append("							 FROM DIST_ONLINE_CONFORMITIES DOC2                          ");
			confirmedRequestQueryBuilder.append("							WHERE DOC2.RECORD_STATUS		 = 'A'                       ");
			confirmedRequestQueryBuilder.append("							  AND DOC2.EDISTRESS_REQUEST_OID = DOC.EDISTRESS_REQUEST_OID ");
			confirmedRequestQueryBuilder.append("							  AND DOC2.OP_STAT 				<> DOC.OP_STAT               ");
			confirmedRequestQueryBuilder.append("							  AND DOC2.REC_STAT 			 = :recStat)) R1             ");
			confirmedRequestQueryBuilder.append("ORDER BY R1.CREATION_DATE ASC                                                           ");
			
			NativeQuery<String> confirmedDistRequestQuery = session.createNativeQuery(confirmedRequestQueryBuilder.toString());
			confirmedDistRequestQuery.setMaxResults(maxQueryCount);
			confirmedDistRequestQuery.setParameter(QUERY_PARAM_REC_STAT        , ACTIVE);
			confirmedDistRequestQuery.setParameter(QUERY_PARAM_DOC_OP_STAT     , STAT_HC_ONLINE_CONFORM_YES_APPROVE);
			confirmedDistRequestQuery.setParameter(QUERY_PARAM_OP_STAT         , RequestStatusCode.BAKIYE_VAR.getDbValue());
			confirmedDistRequestQuery.setParameter(QUERY_PARAM_DORMANT_OP_STAT , RequestDormantStatusCode.HAREKETSIZLESTIRILDI.getDbValue());
			
			return confirmedDistRequestQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
	private static void cancelDormantAccount(String requestOid, String messageOid, String source) throws KSPException {
		try {
			SP docSp = new SP();
			docSp.setServiceName(MksServiceEnum.CANCEL_DORMANT_ACCOUNT_BY_REQ_OID);
			docSp.put(SP_PARAM_SOURCE                 , source);
			docSp.put(SP_PARAM_DIST_REQUEST_OID       , requestOid);
			docSp.put(MESSAGE_PARAM_MESSAGE_OID       , messageOid);
			docSp.put(MESSAGE_PARAM_SENDER_REFERENCE  , "");
			docSp.put(MESSAGE_PARAM_SENDER_USER       , MKK_E_DISTRESS_USER);
			docSp.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, MKK_CODE);
			
			ServiceExecuter.execute(docSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	private static String getEDistressPackageContentDate(String packageId, boolean isSGK) throws KSPException {
		try {
			EDistressPackageInf eDistressPackage = EDistressUtil.getEDistressPackage(packageId, isSGK);
			if (eDistressPackage != null)
				return eDistressPackage.getPackageContentDate();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return "";
	}
	
	@SuppressWarnings("unchecked")
	private static Integer getRegistryNo(String requestOid) throws KSPException {
		try {
			StringBuilder registryNoQueryBuilder = new StringBuilder();
			registryNoQueryBuilder.append("select inv.registryNo from DistressOnlineConformity doc, Investor inv");
			registryNoQueryBuilder.append(" where inv.objid = doc.invRegNoOid");
			registryNoQueryBuilder.append("   and doc.electronicDistressRequestOid = :requestOid");
			registryNoQueryBuilder.append("   and doc.recStat = :recStat ");

			Session session = HibernateUtil.getSession();
			Query<Integer> registryNoQuery = session.createQuery(registryNoQueryBuilder.toString());
			registryNoQuery.setParameter(QUERY_PARAM_REQUEST_OID , requestOid);
			registryNoQuery.setParameter(QUERY_PARAM_REC_STAT    , ACTIVE);
			List<Integer> registryNoList = registryNoQuery.list();
			if(!registryNoList.isEmpty())
				return registryNoList.get(0);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return null;
	}

	private static String getIsinCodeFromException(Exception ex) {
		try {
			// H103: TRAKENTW91A2 kıymeti için, Kıymet Durumu AKTİF olmalıdır.
			if(ex.getCause() instanceof KSPException) {
				String errorMsg = ((KSPException)ex.getCause()).getMessage();
				Pattern pattern = Pattern.compile("H103: (.+?)kıymeti");
				Matcher matcher = pattern.matcher(errorMsg);
				if(matcher.find())
					return StringUtils.trim(matcher.group(1));
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured when getting isinCode from exception !!", e);
		}
		
		return "";
	}
}