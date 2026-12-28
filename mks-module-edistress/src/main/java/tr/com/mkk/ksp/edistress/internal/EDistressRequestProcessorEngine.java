package tr.com.mkk.ksp.edistress.internal;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HACZ;
import static tr.com.mkk.ksp.common.intface.KSPConstants.IFLAS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.KIMLIK_FON;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_E_DISTRESS_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.REHIN_ALINAN_KIYMETLER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.UYRUK_YERLI;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.EHACIZ_TEKRAR;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_DORMANT_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_MEMBER_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_OP_STATS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_PACKAGE_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_REPLY_FLAG;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SENDER_HC148;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SENDER_HC48;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ACCOUNT_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ACC_BANN_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ACC_BAN_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ACC_JOINT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ACC_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_AMOUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_BAKIYE_VAR;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_BALANCE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_BALANCE_COUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_BAL_TABLE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_CHECK_CONTROL;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_REQUEST_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DORMANT_STATUS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_EHACIZ;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_EHACIZ_ISTEK_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_EMAIL_NOTIF;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_FILE_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_FOREIGN_FLAG;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_GERCEK_TUZEL;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_GET_ALL_BALANCES;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_GONDEREN;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_H_CHK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_INV_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_JOINT_ACC;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_LIST;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MBR_ACC_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MBR_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MBR_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MERNIS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_RT_RESULT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PACKAGE_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PARTNER_PCT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_REGNO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_REG_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_REPEAT_FLAG;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_RT_CHECK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_R_CHK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SUBACCOUNT_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TABLE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TAX_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TOTAL_TRL_AMOUNT;

import java.lang.reflect.Member;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.edistress.internal.enums.DistressType;
import tr.com.mkk.ksp.edistress.internal.enums.PackageReadFlag;
import tr.com.mkk.ksp.edistress.internal.enums.PackageStatus;
import tr.com.mkk.ksp.edistress.internal.enums.RequestDormantStatusCode;
import tr.com.mkk.ksp.edistress.internal.enums.RequestReplyFlag;
import tr.com.mkk.ksp.edistress.internal.enums.RequestStatusCode;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public abstract class EDistressRequestProcessorEngine {
	
	public static int processRequestPackageList(List<EDistressPackageInf> requestPackageList, String messageOid, int maxQueryCount, boolean isForSGK) throws KSPException {
		int orderCount = 0;
		// Process each cancel package
		for (EDistressPackageInf edistressPackage : requestPackageList) {
			maxQueryCount -= orderCount;
			if (maxQueryCount > 0)
				orderCount += processRequestPackage(edistressPackage, messageOid, maxQueryCount, isForSGK);
		}

		// Update message table
		EDistressUtil.updateMessageOrderCount(messageOid, orderCount);

		return orderCount;
	}
	
	public SP processDistressRequestRecordInNewTx(SP spIn, MksServiceEnum processorService, boolean isForSGK) throws KSPException {
		String requestOid = spIn.getAsString(SP_PARAM_DIST_REQUEST_OID);
		String logPrefix = "processDistressRequestRecordInNewTx : requestOid[ " + requestOid + " ] >> ";

		SP serviceSP = new SP(spIn);
		try {
			serviceSP.setServiceName(processorService);
			MkkLogger.log(MkkLevel.INFO, logPrefix + " kayıt işleme başladı.");
			ServiceExecuter.executeInNewTx(serviceSP);
			MkkLogger.log(MkkLevel.INFO, logPrefix + " kayıt işleme bitti");
		}
		catch (KSPException kex) {
			String fatalErrorContent = (isForSGK ? "SGK" : "GIB") + " haciz istek işleme sürecinde beklenmeyen bir hata oluştu!!\n\n";
			MkkLogger.log(MkkLevel.FATAL, fatalErrorContent + XmlUtil.formatXMLContent(serviceSP.convertSPToXml()), kex);
			if (!kex.getCode().equals(ErrorConstants.HC080_errorCode))
				EDistressUtil.updateDistressRequestOpStatInNewTx(requestOid, RequestStatusCode.KAYIT_YARATILMA_ASAMASINDA, isForSGK);
		}

		return null;
	}
	
	public static SP processDistressRequestRecord(SP spIn, EDistressRequestInf distressRequest, boolean isForSGK) throws KSPException {
		SP spOut = new SP();
		String messageOid = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
		try {
			String senderSource;
			String distressType;
			if (isForSGK) {
				senderSource = SENDER_HC148;
				distressType = DistressType.E_SGK_HACIZ.getDbValue();
			}
			else {
				senderSource = SENDER_HC48;
				distressType = DistressType.E_HACIZ.getDbValue();
			}
			
			String packageId         = distressRequest.getPackageId();
			String requestOid        = distressRequest.getObjid();
			String taxOffice         = distressRequest.getTaxOffice();
			String hbno              = distressRequest.getHbno();
			String mernis            = distressRequest.getMernis();
			String taxNo             = distressRequest.getTaxNo();
			BigDecimal blokeTutar    = distressRequest.getAmount();
			String sixDigitTaxOffice = EDistressUtil.sixDigitFormattedTaxOffice(taxOffice);

			String logPrefix = String.format("processDistressRequest : packageId[ %s ] requestOid[ %s ] taxOffice[ %s ] hbNo[ %s ]>> ", packageId, requestOid, sixDigitTaxOffice, hbno);
			
			// EDistressCancel tablosunda iptal kayıdı olup olmadığına bakılır
			if (EDistressUtil.isCancelPackageExists(taxOffice, hbno, isForSGK)) {
				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("kaydın iptali gelmiştir, durumu 5 yapıldı !"));

				// WLUPG-857
				EDistressUtil.makeNotificationForCancelOperation(spIn, distressRequest, isForSGK);

				spOut.put(SP_PARAM_OP_STAT, RequestStatusCode.HACIZ_IPTAL.getDbValue());
				return spOut;
			}
			
			// İptal kaydi yok, kontroller devam ediyor
			List<String> investorList = getInvestorList(mernis, taxNo);
			if(investorList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("kaydın yatırımcı yok, durumu 1 yapıldı  !"));
				spOut.put(SP_PARAM_OP_STAT, RequestStatusCode.YATIRIMCI_YOK.getDbValue());
				return spOut;
			}
			
			// Bulunan yatırımcılara ait sistemdeki hesaplar çekilir
			SP balanceSP;
			SP accountSP = new SP();
			SP accByInvSP = new SP();
			SP dormantSP = new SP();
			SP ownerShipBalanceSP = new SP();
			int index = 0;
			boolean hesapVar = false;
			boolean bakiyeVar = false;
			for (int i = 0; i < investorList.size(); i++) {
				accByInvSP.clear();
				accByInvSP.put(SP_PARAM_INV_OID, investorList.get(i));
				accByInvSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_OID);
				accByInvSP = ServiceExecuter.execute(accByInvSP);
				for (int j = 0; j < accByInvSP.getSize(SP_PARAM_LIST); j++) {
					// hesabın üyesinin istisnai üye olup olmadığı kontrol edilmektedir
					if (!isExceptionalMemberForEDistress(accByInvSP.getAsString(SP_PARAM_LIST, j, SP_PARAM_MBR_OID))) {
						accountSP.clear();
						accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						accountSP.put(SP_PARAM_OID, accByInvSP.get(SP_PARAM_LIST, j, SP_PARAM_ACC_OID));
						accountSP = ServiceExecuter.execute(accountSP);
						if (!(accountSP.getAsString(SP_PARAM_ACC_BANN_STAT).equals(IFLAS))) {
							// hesap yasaklılık durumunun iflastan farklı olması gerekir
							hesapVar = true;

							// Mülkiyet bazlı bakiye kontrolü yapılır
							ownerShipBalanceSP.clear();
							ownerShipBalanceSP.setServiceName(MksServiceEnum.MKK_GET_OWNERSHIP_BALANCE);
							ownerShipBalanceSP.put(SP_PARAM_CHECK_CONTROL, true);
							ownerShipBalanceSP.put(SP_PARAM_ACC_OID, accByInvSP.get(SP_PARAM_LIST, j, SP_PARAM_ACC_OID).toString());
							
							balanceSP = ServiceExecuter.execute(ownerShipBalanceSP);
							if (balanceSP.existsKey(SP_PARAM_BAKIYE_VAR)) {
								bakiyeVar = true;
								dormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_MBR_ID      , accByInvSP.getAsString(SP_PARAM_LIST, j, SP_PARAM_MBR_ID));
								dormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_MBR_ACC_NO  , accByInvSP.getAsString(SP_PARAM_LIST, j, SP_PARAM_MBR_ACC_NO));
								dormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_ACC_OID     , accByInvSP.getAsString(SP_PARAM_LIST, j, SP_PARAM_ACC_OID));
								dormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_PARTNER_PCT , accByInvSP.getAsString(SP_PARAM_LIST, j, SP_PARAM_PARTNER_PCT));
								dormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_ACC_BAN_STAT, accountSP.getAsString(SP_PARAM_ACC_BANN_STAT));
								dormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_JOINT_ACC   , accountSP.getAsString(SP_PARAM_ACC_JOINT));
								dormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_REGNO       , investorList.get(i));
								dormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_H_CHK       , "1");
								if (balanceSP.existsKey(SP_PARAM_RT_CHECK))
									dormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_R_CHK, "1");
								else
									dormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_R_CHK, "0");

								index++;
							}

							balanceSP.clear();
						}
					}
				}
			}

			String opStat = "";
			String repeatFlag = "";
			String dormantOpStat = "";
			
			if (!hesapVar) {
				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("kayıt için sistemde tanımlı hesap yok, durumu 2 yapıldı !"));
				spOut.put(SP_PARAM_OP_STAT, RequestStatusCode.HESAP_YOK.getDbValue());
				return spOut;
			}

			if (!bakiyeVar) {
				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("kayıt için bakiye yok, durumu 3 yapıldı !"));
				spOut.put(SP_PARAM_OP_STAT, RequestStatusCode.BAKIYE_YOK.getDbValue());
				return spOut;
			}
			else {
				opStat = RequestStatusCode.BAKIYE_VAR.getDbValue();
				if (isDistressAlreadyExist(hbno, sixDigitTaxOffice, distressType)) {
					repeatFlag = EHACIZ_TEKRAR;

					// Get current dist balance
					balanceSP = EDistressUtil.getCurrentDistressBalance(hbno, sixDigitTaxOffice, distressType);
					
					BigDecimal guncelHacizTutari = balanceSP.get(SP_PARAM_TOTAL_TRL_AMOUNT).toBigDecimal();
					if (blokeTutar.compareTo(guncelHacizTutari) == 0) {
						// bloke tutar eğer güncel haciz tutarına eşit ise
						dormantOpStat = RequestDormantStatusCode.TEKRAR_HACIZ_YAPILMADI.getDbValue();
						EDistressUtil.updateCurrentDistressInfo(hbno, sixDigitTaxOffice, distressType, blokeTutar);
					}
					else if (blokeTutar.compareTo(guncelHacizTutari) < 0) {
						// bloke tutar eğer güncel haciz tutarından küçük ise bir önceki gelen istekteki tutara bakmak gerekli
						BigDecimal gecmisBlokeTutar = EDistressUtil.getLastDistressBlockageAmount(sixDigitTaxOffice, hbno, distressType);
						if (blokeTutar.compareTo(gecmisBlokeTutar) < 0) {
							try {
								// Remove distress
								EDistressUtil.removeDistress(messageOid, sixDigitTaxOffice, hbno, requestOid, senderSource, distressType, guncelHacizTutari.subtract(blokeTutar));
							}
							catch (KSPException e) {
								if (e.getCode().equals(ErrorConstants.DB057_errorCode))
									MkkLogger.log(MkkLevel.INFO, logPrefix.concat("kayıt için 995 bakiye hatasi aldi, isleme devam ediyoruz."));
								else
									throw e;
							}

							dormantOpStat = RequestDormantStatusCode.TEKRAR_HACIZ_KALKTI.getDbValue();
						}
						else
							dormantOpStat = RequestDormantStatusCode.TEKRAR_HACIZ_DEVAM.getDbValue();

						EDistressUtil.updateCurrentDistressInfo(hbno, sixDigitTaxOffice, distressType, blokeTutar);
					}
					else if (blokeTutar.compareTo(guncelHacizTutari) > 0) {
						// bloke tutar eğer güncel haciz tutarından büyük ise
						SP diffSP = takeBalanceDiff(balanceSP, dormantSP);
						dormantSP.clear();
						balanceSP.clear();
						if (diffSP.getSize(SP_PARAM_TABLE) > 0) {
							callDormantAccount(diffSP, investorList, messageOid, distressRequest, isForSGK);
							dormantOpStat = RequestDormantStatusCode.HAREKETSIZLESTIRILDI.getDbValue();
						}
						else {
							// tekrar kayıt geldi ama hacizli bakiyesinin dışında bir bakiye bulunamadı
							dormantOpStat = RequestDormantStatusCode.TEKRAR_HACIZ_YAPILMADI.getDbValue();
							EDistressUtil.updateCurrentDistressInfo(hbno, sixDigitTaxOffice, distressType, blokeTutar);
						}
					}
				}
				else {
					callDormantAccount(dormantSP, investorList, messageOid, distressRequest, isForSGK);
					dormantOpStat = RequestDormantStatusCode.HAREKETSIZLESTIRILDI.getDbValue();
				}
			}
			
			// Results
			spOut.put(SP_PARAM_OP_STAT, opStat);
			spOut.put(SP_PARAM_REPEAT_FLAG, repeatFlag);
			spOut.put(SP_PARAM_DORMANT_STATUS, dormantOpStat);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	private static int processRequestPackage(EDistressPackageInf distressPackage, String messageOid, int maxQueryCount, boolean isForSGK) {
		int orderCount = 0;
		String packageId = distressPackage.getPackageId();
		try {
			MksServiceEnum processRequestService;
			if(isForSGK)
				processRequestService = MksServiceEnum.MKK_HC148_PROCESS_ESGKDISTRESS_REQUEST_RECORD;
			else
				processRequestService = MksServiceEnum.MKK_HC48_PROCESS_EDISTRESS_REQUEST_RECORD;
			
			List<String> requestList = getEDistressRequestListForFirstProcess(packageId, maxQueryCount, isForSGK);
			
			String logPrefix;
			SP serviceSP = new SP();
			for (String requestOid : requestList) {
				logPrefix = String.format("processRequestPackage : packageOid[ %s ] requestOid[ %s ] >> ", packageId, requestOid);
				try {
					// Update opStat to KUYRUKTA_ISLENIYOR (9)
					EDistressUtil.updateDistressRequestOpStatInNewTx(requestOid, RequestStatusCode.KUYRUKTA_ISLENIYOR, isForSGK);

					serviceSP.clear();
					serviceSP.put(SP_PARAM_DIST_REQUEST_OID , requestOid);
					serviceSP.put(SP_PARAM_PACKAGE_ID       , packageId);
					serviceSP.put(MESSAGE_PARAM_MESSAGE_OID , messageOid);
					serviceSP.setServiceName(processRequestService);
					ServiceExecuter.executeInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_EDISTRESS_QUEUE);
					
					MkkLogger.log(MkkLevel.INFO, logPrefix + "işlenmek üzere kuyruğa gönderildi.");
					orderCount++;
				}
				catch (Exception e) {
					// Reset opStat to BAKIYE_VAR (4)
					EDistressUtil.updateDistressRequestOpStatInNewTx(requestOid, RequestStatusCode.KAYIT_YARATILMA_ASAMASINDA, isForSGK);

					MkkLogger.log(MkkLevel.ERROR, logPrefix + "kuyruğa gönderilirken beklenmeyen bir hata oluştu! ", e);
				}
			}
			
			if (getEDistressRequestCount(packageId, isForSGK) == 0) {
				if (distressPackage.getRecordCount() == 0)
					// Update packages to OK
					EDistressUtil.updateDistressPackageFlags(packageId, PackageStatus.ISTEK_GONDERILDI, PackageReadFlag.OKUNDU, isForSGK);
				else
					EDistressUtil.updateDistressPackageFlags(packageId, null, PackageReadFlag.OKUNDU, isForSGK);
				
				MkkLogger.log(MkkLevel.INFO, "processRequestPackage >> " + packageId + " paketi okundu olarak güncellendi.");
			}
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.FATAL, "Error occured while processing HC148 request...", ex);
		}
		
		return orderCount;
	}
	
	private static List<String> getInvestorList(String mernis, String taxNo) throws KSPException {
		List<String> investorList = new ArrayList<>();
		try {
			SP investorSP = new SP();
			investorSP.put(SP_PARAM_EHACIZ, "1");
			
			if (StringUtils.isNotEmpty(mernis)) {
				// tckn dolu ise gerçek kişidir bu durumda ACCOUNT_GET_INVESTOR_BY_MERNIS servisi ile sistemde bu tckn ye tanımlı inv_oid ler çekilir
				investorSP.put(SP_PARAM_MERNIS, mernis);
				investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MERNIS);
				investorSP = ServiceExecuter.execute(investorSP);
				for (int i = 0; i < investorSP.getSize(SP_PARAM_TABLE); i++)
					investorList.add(investorSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_INV_OID));
			}
			else if (StringUtils.isNotEmpty(taxNo)) {
				// vkn dolu ise tüzel kişidir bu durumda ACCOUNT_GET_INVESTOR_BY_TAXNO servisi ile sistemde bu vkn ye tanımlı inv_oid ler çekilir
				investorSP.put(SP_PARAM_TAX_NO, taxNo);
				investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_TAX_NO);
				investorSP = ServiceExecuter.execute(investorSP);
				for (int i = 0; i < investorSP.getSize(SP_PARAM_TABLE); i++) {
					if (!(StringUtils.equals(investorSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_FOREIGN_FLAG), UYRUK_YERLI)
					        && StringUtils.equals(investorSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_GERCEK_TUZEL), KIMLIK_FON))) {

						investorList.add(investorSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_INV_OID));
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return investorList;
	}
	
	/**
	 * E Haciz için members tablosunda E_HACIZ_FLAG 'Y' olanlar için istisnai olduğu bilgisini döner
	 * 
	 * @param memberOid
	 */
	@SuppressWarnings("unchecked")
	private static boolean isExceptionalMemberForEDistress(String memberOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<Member> query = session.createQuery("select uye from Member uye where uye.objid = :memberoid and uye.hacizFlag = 'Y'");
			query.setParameter(QUERY_PARAM_MEMBER_OID, memberOid);
			List<Member> list = query.list();
			if (!list.isEmpty())
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
	
	/**
	 * Hacizin daha önce sisteme gelmiş olup olmadığını kontrol eder
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	private static boolean isDistressAlreadyExist(String fileNo, String taxOffice, String distType) throws KSPException {
		return !EDistressUtil.getDistressInformationListByOpStat(distType, fileNo, taxOffice).isEmpty();
	}
	
	private static void callDormantAccount(SP dormantSP, List<String> investorList, String messageIdOid, EDistressRequestInf distressRequest, boolean isSGK) throws KSPException {
		int index = 0;
		SP realDormantSP = new SP();
		String investorOid;
		for (int i = 0; i < investorList.size(); i++) {
			realDormantSP.clear();
			index = 0;
			investorOid = investorList.get(i);
			for (int j = 0; j < dormantSP.getSize(SP_PARAM_TABLE); j++) {
				if (investorOid.equals(dormantSP.getAsString(SP_PARAM_TABLE, j, SP_PARAM_REGNO))) {
					realDormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_MBR_ID       , dormantSP.getAsString(SP_PARAM_TABLE, j, SP_PARAM_MBR_ID));
					realDormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_MBR_ACC_NO   , dormantSP.getAsString(SP_PARAM_TABLE, j, SP_PARAM_MBR_ACC_NO));
					realDormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_ACC_OID      , dormantSP.getAsString(SP_PARAM_TABLE, j, SP_PARAM_ACC_OID));
					realDormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_ACC_BAN_STAT , dormantSP.getAsString(SP_PARAM_TABLE, j, SP_PARAM_ACC_BAN_STAT));
					realDormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_JOINT_ACC    , dormantSP.getAsString(SP_PARAM_TABLE, j, SP_PARAM_JOINT_ACC));
					realDormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_PARTNER_PCT  , dormantSP.getAsString(SP_PARAM_TABLE, j, SP_PARAM_PARTNER_PCT));
					realDormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_H_CHK        , dormantSP.getAsString(SP_PARAM_TABLE, j, SP_PARAM_H_CHK));
					realDormantSP.put(SP_PARAM_TABLE, index, SP_PARAM_R_CHK        , dormantSP.getAsString(SP_PARAM_TABLE, j, SP_PARAM_R_CHK));
					index++;
				}
			}
			
			if (realDormantSP.getSize(SP_PARAM_TABLE) > 0) {
				realDormantSP.put(MESSAGE_PARAM_MESSAGE_OID        , messageIdOid);
				realDormantSP.put(MESSAGE_PARAM_SENDER_MEMBER_CODE , MKK_CODE);
				realDormantSP.put(MESSAGE_PARAM_SENDER_USER        , MKK_E_DISTRESS_USER);
				realDormantSP.put(MESSAGE_PARAM_SENDER_REFERENCE   , "");
				realDormantSP.put(SP_PARAM_REG_NO                  , getInvestorRegNo(investorOid));
				realDormantSP.put(SP_PARAM_EMAIL_NOTIF             , "1");
				realDormantSP.put(SP_PARAM_OP_TYPE                 , "A");
				realDormantSP.put(SP_PARAM_GONDEREN                , EDistressUtil.sixDigitFormattedTaxOffice(distressRequest.getTaxOffice()));
				realDormantSP.put(SP_PARAM_AMOUNT                  , distressRequest.getAmount());
				realDormantSP.put(SP_PARAM_FILE_NO                 , distressRequest.getHbno());
				realDormantSP.put(SP_PARAM_EHACIZ_ISTEK_OID        , distressRequest.getObjid());
				realDormantSP.put(SP_PARAM_DIST_TYPE               , isSGK ? DistressType.E_SGK_HACIZ.getDbValue() : DistressType.E_HACIZ.getDbValue());
				realDormantSP.setServiceName(MksServiceEnum.ACCOUNT_DORMANT_ACCOUNTS_ENTRY);
				ServiceExecuter.execute(realDormantSP);
			}
		}
	}
	
	/**
	 * Yatırımcının hacizli bakiyesi ile sistemdeki bakiyesi arasındaki farkı bulan metod
	 * 
	 * @param currentDistressBalance
	 * @param dormantSP
	 * @return
	 */
	private static SP takeBalanceDiff(SP currentDistressBalance, SP dormantSP) throws KSPException {
		SP tempSP = new SP();
		SP outSP = new SP();
		int index = 0;
		boolean mulkiBakiyeVar = false;
		BigDecimal constZero   = BigDecimal.ZERO;
		BigDecimal hacizAmount = BigDecimal.ZERO;
		BigDecimal digerAmount = BigDecimal.ZERO;
		BigDecimal amount      = BigDecimal.ZERO;
		for (int i = 0; i < dormantSP.getSize(SP_PARAM_TABLE); i++) {
			mulkiBakiyeVar = false;
			String csdAccIdOid = dormantSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_ACC_OID);
			tempSP.clear();
			tempSP.put(SP_PARAM_ACCOUNT_OID, csdAccIdOid);
			tempSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			tempSP.put(SP_PARAM_GET_ALL_BALANCES, "");
			tempSP = ServiceExecuter.execute(tempSP);
			if (tempSP.get(SP_PARAM_BALANCE_COUNT).toBigDecimal().compareTo(constZero) > 0) {
				String subAccCode;
				for (int j = 0; j < tempSP.getSize(SP_PARAM_BALANCE); j++) {
					if (!tempSP.get(SP_PARAM_BALANCE, j, SP_PARAM_BALANCE).toString().equals("0")) {
						subAccCode = EDistressUtil.getSubAccountCode(tempSP.getAsString(SP_PARAM_BALANCE, j, SP_PARAM_SUBACCOUNT_OID));
						if (subAccCode.equals(HACZ)) {
							hacizAmount = hacizAmount.add(tempSP.get(SP_PARAM_BALANCE, j, SP_PARAM_BALANCE).toBigDecimal());
						}
						else {
							if (!subAccCode.equals(REHIN_ALINAN_KIYMETLER))
								digerAmount = digerAmount.add(tempSP.get(SP_PARAM_BALANCE, j, SP_PARAM_BALANCE).toBigDecimal());
						}
					}
				}
			}

			for (int k = 0; k < currentDistressBalance.getSize(SP_PARAM_BAL_TABLE); k++) {
				if (dormantSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_ACC_OID).equals(currentDistressBalance.get(SP_PARAM_BAL_TABLE, k, SP_PARAM_CSD_ACC_ID_OID).toString()))
					amount = amount.add(currentDistressBalance.get(SP_PARAM_BAL_TABLE, k, SP_PARAM_AMOUNT).toBigDecimal());
			}

			tempSP.clear();
			tempSP.setServiceName(MksServiceEnum.MKK_RT_IS_ACCOUNT_IN_PL);
			tempSP.put(SP_PARAM_ACCOUNT_OID, csdAccIdOid);
			SP spPlBalances = ServiceExecuter.execute(tempSP);
			if (spPlBalances.get(SP_PARAM_MKK_RT_RESULT).toBoolean()) {
				mulkiBakiyeVar = true;
			}

			if ((digerAmount.compareTo(constZero) > 0) || mulkiBakiyeVar || (hacizAmount.compareTo(amount) > 0)) {
				outSP.put(SP_PARAM_TABLE, index, SP_PARAM_MBR_ID       , dormantSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_MBR_ID));
				outSP.put(SP_PARAM_TABLE, index, SP_PARAM_MBR_ACC_NO   , dormantSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_MBR_ACC_NO));
				outSP.put(SP_PARAM_TABLE, index, SP_PARAM_ACC_OID      , dormantSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_ACC_OID));
				outSP.put(SP_PARAM_TABLE, index, SP_PARAM_ACC_BAN_STAT , dormantSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_ACC_BAN_STAT));
				outSP.put(SP_PARAM_TABLE, index, SP_PARAM_JOINT_ACC    , dormantSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_JOINT_ACC));
				outSP.put(SP_PARAM_TABLE, index, SP_PARAM_PARTNER_PCT  , dormantSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_PARTNER_PCT));
				outSP.put(SP_PARAM_TABLE, index, SP_PARAM_H_CHK        , dormantSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_H_CHK));
				outSP.put(SP_PARAM_TABLE, index, SP_PARAM_R_CHK        , dormantSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_R_CHK));
				outSP.put(SP_PARAM_TABLE, index, SP_PARAM_REGNO        , dormantSP.getAsString(SP_PARAM_TABLE, i, SP_PARAM_REGNO));
				index++;
			}
		}
		
		return outSP;
	}
	
	public void updateDistressRequestFlags(EDistressRequestInf distressRequest, SP resultSP) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);

			// Lock the request object
			EDistressUtil.lockObject(distressRequest, session);

			// Get result parameters and set them to object if not empty
			if(resultSP.existsAndNotEmpty(SP_PARAM_OP_STAT))
				distressRequest.setOpStat(resultSP.getAsString(SP_PARAM_OP_STAT));
			
			if(resultSP.existsAndNotEmpty(SP_PARAM_REPEAT_FLAG))
				distressRequest.setRepeatFlag(resultSP.getAsString(SP_PARAM_REPEAT_FLAG));
			
			if(resultSP.existsAndNotEmpty(SP_PARAM_DORMANT_STATUS))
				distressRequest.setDormantOpStat(resultSP.getAsString(SP_PARAM_DORMANT_STATUS));

			session.update(distressRequest);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	private static String getInvestorRegNo(String oid) throws KSPException {
		SP investorSP = new SP();
		investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
		investorSP.put(SP_PARAM_OID, oid);
		return ServiceExecuter.execute(investorSP).getAsString(SP_PARAM_REG_NO);
	}
	
	@SuppressWarnings("unchecked")
	private static List<String> getEDistressRequestListForFirstProcess(String packageId, int maxQueryCount, boolean isSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			StringBuilder requestQueryBuilder = new StringBuilder();
			requestQueryBuilder.append("   select request.objid ");
			if(isSGK)
				requestQueryBuilder.append(" from ESGKDistressRequest request");
			else
				requestQueryBuilder.append(" from EDistressRequest request");
			
			requestQueryBuilder.append(" where request.opStat        = :opStat");
			requestQueryBuilder.append("   and request.replyFlag     = :replyFlag");
			requestQueryBuilder.append("   and request.packageId     = :packageId");
			requestQueryBuilder.append("   and request.dormantOpStat = :dormantOpStat");
			
			Query<String> requestQuery = session.createQuery(requestQueryBuilder.toString());
			requestQuery.setParameter(QUERY_PARAM_PACKAGE_ID      , packageId);
			requestQuery.setParameter(QUERY_PARAM_OP_STAT         , RequestStatusCode.KAYIT_YARATILMA_ASAMASINDA.getDbValue());
			requestQuery.setParameter(QUERY_PARAM_REPLY_FLAG      , RequestReplyFlag.YANIT_VERILMEDI.getDbValue());
			requestQuery.setParameter(QUERY_PARAM_DORMANT_OP_STAT , RequestDormantStatusCode.GIRIS.getDbValue());
			requestQuery.setMaxResults(maxQueryCount);
			
			return requestQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	private static long getEDistressRequestCount(String packageId, boolean isForSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			StringBuilder requestCountQueryBuilder = new StringBuilder();
			requestCountQueryBuilder.append("  select count(request.objid) ");
			if(isForSGK)
				requestCountQueryBuilder.append("from ESGKDistressRequest request");
			else
				requestCountQueryBuilder.append("from EDistressRequest request");
			
			requestCountQueryBuilder.append("   where request.opStat       in (:opStats) ");
			requestCountQueryBuilder.append("     and request.replyFlag     = :replyFlag");
			requestCountQueryBuilder.append("     and request.packageId     = :packageId");
			requestCountQueryBuilder.append("     and request.dormantOpStat = :dormantOpStat");
			
			Query<Long> query = session.createQuery(requestCountQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_PACKAGE_ID      , packageId);
			query.setParameter(QUERY_PARAM_REPLY_FLAG      , RequestReplyFlag.YANIT_VERILMEDI.getDbValue());
			query.setParameter(QUERY_PARAM_DORMANT_OP_STAT , RequestDormantStatusCode.GIRIS.getDbValue());
			// opStats
			query.setParameterList(QUERY_PARAM_OP_STATS    , new String[] { RequestStatusCode.KAYIT_YARATILMA_ASAMASINDA.getDbValue(),RequestStatusCode.KUYRUKTA_ISLENIYOR.getDbValue() });
			
			return query.uniqueResult().longValue();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return 0;
	}
}