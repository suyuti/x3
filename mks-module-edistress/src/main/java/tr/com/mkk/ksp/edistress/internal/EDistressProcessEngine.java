package tr.com.mkk.ksp.edistress.internal;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HACIZ_ISLEMLERI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.GENERAL_PARAM_HC158_NOTIF_ERROR_SUBJECT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.GENERAL_PARAM_HC58_NOTIF_ERROR_SUBJECT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.PURPOSE_DISTRESS_PROCESS_UNKNOWN_ACCOUNT_NOTIF;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_MBR_ACC_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_PACKAGE_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_PROCESS_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_PROCESS_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ACCOUNT_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ACC_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ACC_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_PROCESS_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_RMV_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_HBN;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_HBNO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ISIN;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_IS_SGK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_LIST;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MEMBER_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MSG_ID_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_NOTIF_TABLE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PACKAGE_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PRICE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PROCESS_ACCOUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PROCESS_ACCOUNT_EXIST;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PROCESS_ADDDEF;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PROCESS_AMOUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PROCESS_ISIN;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PROCESS_MEMBER;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PROCESS_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SECURITY_MEMBER_CODE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SUBJECT_PARAM;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TAX_OFFICE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_VDKOD;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.interfaces.EDistressPackageInf;
import tr.com.mkk.dao.interfaces.EDistressProcessInf;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.edistress.internal.enums.DistressType;
import tr.com.mkk.ksp.edistress.internal.enums.PackageReadFlag;
import tr.com.mkk.ksp.edistress.internal.enums.PackageStatus;
import tr.com.mkk.ksp.edistress.internal.enums.ProcessStatusCode;
import tr.com.mkk.ksp.edistress.internal.enums.ProcessType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public abstract class EDistressProcessEngine {
	
	public static int processPackageList(List<EDistressPackageInf> requestPackageList, String messageOid, int maxQueryCount, boolean isForSGK) throws KSPException {
		int orderCount = 0;
		// Process each cancel package
		for (EDistressPackageInf edistressPackage : requestPackageList) {
			maxQueryCount -= orderCount;
			if (maxQueryCount > 0)
				orderCount += processProcesPackage(edistressPackage, messageOid, maxQueryCount, isForSGK);
		}

		// Update message table
		EDistressUtil.updateMessageOrderCount(messageOid, orderCount);

		return orderCount;
	}
	
	public SP processEDistressDistRemovalRecordInNewTx(SP spIn, MksServiceEnum processorService, boolean isSGK) throws KSPException {
		String processOid = spIn.getAsString(SP_PARAM_DIST_PROCESS_OID);
		String logPrefix = "processEDistressDistRemovalRecord : requestOid[ " + processOid + " ] >> ";

		SP serviceSP = new SP(spIn);
		try {
			serviceSP.setServiceName(processorService);
			MkkLogger.log(MkkLevel.INFO, logPrefix + " kayıt işleme başladı.");
			ServiceExecuter.executeLongInNewTx(serviceSP);
			MkkLogger.log(MkkLevel.INFO, logPrefix + " kayıt işleme bitti");
		}
		catch (KSPException kex) {
			String errorCode = kex.getCode();
			String fatalErrorContent = (isSGK ? "SGK" : "GIB") + " haciz işlem sürecinde beklenmeyen bir hata oluştu!!\n\n";
			
			if (errorCode.equals(ErrorConstants.SYS0_errorCode)) {
				boolean isDistBalanceDuplicateError = false;
				EDistressProcessInf distressProcess = EDistressObjectFactory.getEDistressProcess(processOid, isSGK);
				Integer registryNo = EDistressUtil.getRegistryNoByMernis(distressProcess.getMernis());
				if (registryNo.intValue() > 0)
					isDistBalanceDuplicateError = EDistressUtil.hasInvestorDuplicateDistBalance(registryNo);

				String logFormat = "";
				if (isDistBalanceDuplicateError) {
					logFormat = "%s haciz işlem sürecinde mükerrer bakiye hatası bulunmaktadır!!%n Package_Oid : %s%n Request_Oid : %s%n Registry_No : %s%n VdKodu      : %s%n HbNo        : %s %n%n";
					EDistressUtil.makeNotificationForDistBalanceError(spIn, registryNo, distressProcess, EDistressConstants.OP_TYPE_C, isSGK);
				}
				else {
					logFormat = "%s haciz işlem sürecinde beklenmeyen bir hata oluştu!!%n Package_Oid : %s%n Request_Oid : %s%n Registry_No : %s%n VdKodu      : %s%n HbNo        : %s %n%n";
				}

				fatalErrorContent = String.format(logFormat,
				        EDistressUtil.getEdistressInstitutionName(isSGK), distressProcess.getPackageId(), distressProcess.getObjid(), registryNo,  EDistressUtil.sixDigitFormattedTaxOffice(distressProcess.getTaxOffice()), distressProcess.getHbno());
			}
			
			MkkLogger.log(MkkLevel.FATAL, fatalErrorContent + XmlUtil.formatXMLContent(serviceSP.convertSPToXml()), kex);
			
			// Y001 için bildirim çıkıp, işlendi olarak işaretliyoruz
			if (errorCode.equals(ErrorConstants.Y001_errorCode))
				updateDistressProcessOpStatInNewTx(processOid, ProcessStatusCode.ISLENDI, isSGK);
			else if (!errorCode.equals(ErrorConstants.HC080_errorCode))
				updateDistressProcessOpStatInNewTx(processOid, ProcessStatusCode.ISLENMEDI, isSGK);
		}

		return null;
	}
	
	private static int processProcesPackage(EDistressPackageInf distressPackage, String messageOid, int maxQueryCount, boolean isForSGK) {
		int orderCount = 0;
		String packageId = distressPackage.getPackageId();
		try {
			String logPrefix;
			SP serviceSP = new SP();
			MksServiceEnum processService;
			if(isForSGK)
				processService = MksServiceEnum.MKK_HC158_PROCESS_EDISTRESS_DIST_REMOVAL_RECORD;
			else
				processService = MksServiceEnum.MKK_HC58_PROCESS_EDISTRESS_DIST_REMOVAL_RECORD;
			
			List<String> processOidList = getEDistressProcessList(packageId, maxQueryCount, isForSGK);
			
			for (String processOid : processOidList) {
				logPrefix = String.format("processProcesPackage : packageId[ %s ] requestOid[ %s ] >> ", packageId, processOid);
				try {
					// Update opStat to KUYRUKTA_ISLENIYOR (2)
					updateDistressProcessOpStatInNewTx(processOid, ProcessStatusCode.KUYRUKTA_ISLENIYOR, isForSGK);
					
					serviceSP.clear();
					serviceSP.put(SP_PARAM_DIST_PROCESS_OID , processOid);
					serviceSP.put(SP_PARAM_PACKAGE_ID       , packageId);
					serviceSP.put(MESSAGE_PARAM_MESSAGE_OID , messageOid);
					serviceSP.setServiceName(processService);
					ServiceExecuter.executeInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_EDISTRESS_QUEUE);
					
					MkkLogger.log(MkkLevel.INFO, logPrefix + "işlenmek üzere kuyruğa gönderildi.");
					orderCount++;
				}
				catch (Exception e) {
					// Reset opStat to ISLENMEDI (0)
					updateDistressProcessOpStatInNewTx(processOid, ProcessStatusCode.ISLENMEDI, isForSGK);
					
					MkkLogger.log(MkkLevel.ERROR, logPrefix + "kuyruğa gönderilirken beklenmeyen bir hata oluştu! ", e);
				}
			}

			long packageProcessCount = getEDistressProcessCount(distressPackage.getPackageId(), isForSGK);
			if (packageProcessCount == 0) {
				// Update packages to IS
				EDistressUtil.updateDistressPackageFlags(packageId, PackageStatus.ISLEM_GONDERILDI, PackageReadFlag.OKUNDU, isForSGK);
				MkkLogger.log(MkkLevel.INFO, "processProcesPackage >> " + distressPackage.getPackageId() + " paket 'IS' olarak güncellendi.");
			}
			else
				MkkLogger.log(MkkLevel.INFO, "processProcesPackage >> " + distressPackage.getPackageId() + " icin islenecek kayit oldugundan dolayi paket kaydı güncellenmedi. Islenecek kayit sayisi : " + packageProcessCount);

		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.ERROR, "Error occured while processing record...", ex);
		}
		
		return orderCount;
	}

	// For common usage of HC58 and HC158
	public static SP processDistressRemovalForBlokage(EDistressProcessInf distProcess, String messageOid, boolean isForSGK) throws KSPException {
		SP distressRemovalSP = new SP();
		String logPrefix = "";
		try {
			String paketId    = distProcess.getPackageId();
			String processOid = distProcess.getObjid();
			String taxOffice  =  EDistressUtil.sixDigitFormattedTaxOffice(distProcess.getTaxOffice());
			String hbno       = distProcess.getHbno();
			
			logPrefix = String.format("processEDistressDistRemoval : packageOid[ %s ] processOid[ %s ] taxOffice[ %s ] hbNo[ %s ]>> ", paketId, processOid, taxOffice, hbno);
			
			List<Object[]> processAccountDetailList = getProcessAccountList(processOid, isForSGK);
			if (processAccountDetailList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "için EHaciz_Islem_Hesap kayıtları bulunamadı !");
				return new SP();
			}
				
			MkkLogger.log(MkkLevel.INFO, logPrefix + "için EHaciz_Islem_Hesap kayıtları var...");
			
			/**
			 *
			// ---------------------------------------------------------------------------------------------------------------------------------------------------------------
			// Çekilen paketlere ait önce elde tutulacak kayıtlar çekiliyor. Bunun için işlem tipi haczin tatbiki ve haczin devamı olan kayıtlar çekiliyor ve 
			// vdkod+hbno+üye+hesap+isin+ektanım bazında işlem tipi 1 veya 3 olan kayıtların tutar bilgisi işlem tipi 2 olan kayıtların tutar bilgisinden çıkarılarak 
			// bloke tutarı (Tutulacak miktar) veya kaldırılacak tutar hesaplanıyor
			//
			// Örneğin;
			// paketId , tip, vdKod, hbNo, üye, Hesap, isin, ektanım, tutar
			// 1111 , 1 , SISLI V.D., DOSYA001, MLH, 001, TRAADANA91F0, A, 100
			// 1111 , 2 , SISLI V.D., DOSYA001, MLH, 001, TRAADANA91F0, A, 50
			// 1111 , 3 , SISLI V.D., DOSYA001, MLH, 001, TRAADANA91F0, A, 200
			//
			// Bloke tutarının hesaplanması için işlem tipi 1 ve 3 olan kayıtların tutar miktarlarının toplanması gerekiyor.(100+200 = 300),
			// işlem tipi 2 olan kaydın (1 ve 3 lerle birlikte) dikkate alınmaması gerekiyor.
			//
			// 1112 , 2 , SISLI V.D., DOSYA001, MLH, 002, TRAADANA91F0, A, 50
			//
			// Şeklinde gönderildiği zaman ise tutulacak tutar 0 olarak hesaplanıyor.(o bakiye için hepsi kalkacak)
			//
			// DISTRESS_AUTOMATIC_DISTRESS_REMOVAL servisine tip 1 ve 3 olan kayıtlar için tip=1/tutar=hesaplanan toplam; tip 2 olan kayıtlar için tip=1/tutar=0 gönderiliyor.
			// ---------------------------------------------------------------------------------------------------------------------------------------------------------------
			*/
			
			int index = 0;
			String type;
			String mbrId;
			String mbrAccNo;
			String isin;
			String addDefCode;
			BigDecimal cancelPrice;
			StringBuilder detailLogBuilder = new StringBuilder();
			
			String distRemovalInfoStr = "Haciz Kaldırma Parametreleri index[ %d ]  MbrId[ %s ] AccountNo[ %s ] Isin[ %s ] AddDefCode[ %s ] %n";
			for (Object[] distProcessAccList : processAccountDetailList) {
				type        = Objects.toString(distProcessAccList[0], ""); // Tip
				mbrId       = Objects.toString(distProcessAccList[1], ""); // Üye
				mbrAccNo    = Objects.toString(distProcessAccList[2], ""); // Hesap
				isin        = Objects.toString(distProcessAccList[3], ""); // Isin
				addDefCode  = Objects.toString(distProcessAccList[4], ""); // Ektanım
				cancelPrice = (BigDecimal) distProcessAccList[5];          // tutar

				if (StringUtils.isEmpty(type) && StringUtils.isEmpty(mbrId) && StringUtils.isEmpty(mbrAccNo) && StringUtils.isEmpty(isin) && StringUtils.isEmpty(addDefCode))
					MkkLogger.log(MkkLevel.WARN, logPrefix + "icin tip, uye, hesap, isin, ektanım biri/birkaci bos. Hatali veri !! distProcessAccList :" + StringUtils.join(distProcessAccList, KSPConstants.CSV_DELIMITER));
				
				// Sadece 2 geldiği ve (tutar > 0) olduğu zaman haciz kaldırma işlemi yapılacak ! 1 veya 3 varsa herhangi bir işlem yapılmayacak
				else if (ProcessType.BLOKE_KALDIRMA.getDbValue().equals(type) 
						&& cancelPrice.compareTo(BigDecimal.ZERO) > 0
						&& isMoreProcessNotExists(processOid, mbrId, mbrAccNo, isin, addDefCode, isForSGK)) {
					distressRemovalSP.put(SP_PARAM_LIST, index, SP_PARAM_PROCESS_TYPE        , type);
					distressRemovalSP.put(SP_PARAM_LIST, index, SP_PARAM_SECURITY_MEMBER_CODE, mbrId);
					distressRemovalSP.put(SP_PARAM_LIST, index, SP_PARAM_ACCOUNT_NO          , mbrAccNo);
					distressRemovalSP.put(SP_PARAM_LIST, index, SP_PARAM_ISIN                , isin);
					distressRemovalSP.put(SP_PARAM_LIST, index, SP_PARAM_ADD_DEF_CODE        , addDefCode);
					distressRemovalSP.put(SP_PARAM_LIST, index, SP_PARAM_PRICE               , "0"); // bakiyeden 0 TUT gönderiliyor
					index++;
					
					// For log
					detailLogBuilder.append(String.format(distRemovalInfoStr, index, mbrId, mbrAccNo, isin, addDefCode));
				}
				// Sadece 1 veya 3 gelme durumu
				else if (ProcessType.HACZIN_TATBIKI.getDbValue().equals(type) || ProcessType.HACZIN_DEVAMI.getDbValue().equals(type))
					MkkLogger.log(MkkLevel.INFO, logPrefix + "haciz tipi 1 veya 3 olduğundan haciz kaldırma yapılmayacak, işlendi olarak işaretlenecek.");
			}

			if (distressRemovalSP.getSize(SP_PARAM_LIST) > 0) {
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + "DISTRESS_AUTOMATIC_DISTRESS_REMOVAL_HC12HC58 servisi aşağıdaki değerler için çağrılıyor; \n" + detailLogBuilder.toString());
				
				distressRemovalSP.setServiceName(MksServiceEnum.DISTRESS_AUTOMATIC_DISTRESS_REMOVAL_HC12HC58);
				distressRemovalSP.put(SP_PARAM_DIST_PROCESS_OID, processOid);
				distressRemovalSP.put(SP_PARAM_MSG_ID_OID      , messageOid);
				distressRemovalSP.put(SP_PARAM_VDKOD           , taxOffice);
				distressRemovalSP.put(SP_PARAM_HBN             , hbno);
				distressRemovalSP.put(SP_PARAM_DIST_TYPE       , ProcessType.HACZIN_TATBIKI.getDbValue());
				distressRemovalSP.put(SP_PARAM_DIST_RMV_TYPE   , isForSGK ? DistressType.E_SGK_HACIZ.getDbValue() : DistressType.E_HACIZ.getDbValue());
				ServiceExecuter.execute(distressRemovalSP);
			} 
			
			distProcess.setOpStat(ProcessStatusCode.ISLENDI.getDbValue());
			
			Session session = HibernateUtil.getSession(EDistressDS);
			session.update(distProcess);
			session.flush();
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "işlendi olarak işaretlendi.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, logPrefix + "hata oluştu !!", e);

			KSPException ex = new KSPException(e);
			if (ex.getCode().equals(ErrorConstants.Y001_errorCode))
				makeY001Notification(distressRemovalSP, isForSGK);
			
			throw ex;
		}
		
		return distressRemovalSP;
	}
	
	private static void updateDistressProcessOpStatInNewTx(String processOid, ProcessStatusCode processStatusCode, boolean isSGK) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.UPDATE_EDISTRESS_PROCESS_OP_STAT);
		serviceSP.put(SP_PARAM_IS_SGK          , isSGK);
		serviceSP.put(SP_PARAM_OP_STAT         , processStatusCode.getDbValue());
		serviceSP.put(SP_PARAM_DIST_PROCESS_OID, processOid);
		ServiceExecuter.executeInNewTx(serviceSP);
	}
	
	@SuppressWarnings("unchecked")
	private static List<Object[]> getProcessAccountList(String processOid, boolean isForSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			StringBuilder processAccountQueryBuilder = new StringBuilder();
			processAccountQueryBuilder.append("  select distProcessAcc.type, distProcessAcc.securityUserCode, distProcessAcc.accountNo, distProcessAcc.securityCode, distProcessAcc.addDefCode, sum(distProcessAcc.amount) ");
			if(isForSGK)
				processAccountQueryBuilder.append("from ESGKDistressProcess distProcess, ESGKDistressProcessAccount distProcessAcc");
			else
				processAccountQueryBuilder.append("from EDistressProcess distProcess, EDistressProcessAccount distProcessAcc");

			processAccountQueryBuilder.append("   where distProcessAcc.distressProcess = distProcess.objid");
			processAccountQueryBuilder.append("     and distProcess.objid = :processOid");
			processAccountQueryBuilder.append("   group by distProcessAcc.type, distProcessAcc.securityUserCode, distProcessAcc.accountNo, distProcessAcc.securityCode, distProcessAcc.addDefCode");
			
			Query<Object[]> processAccountQuery = session.createQuery(processAccountQueryBuilder.toString());
			processAccountQuery.setParameter(QUERY_PARAM_PROCESS_OID, processOid);
			return processAccountQuery.list();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	private static boolean isMoreProcessNotExists(String distProcessOid, String mbrId, String mbrAccNo, String isin, String addDefCode, boolean isForSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			StringBuilder moreProcessQueryBuilder = new StringBuilder();
			moreProcessQueryBuilder.append("  select distProcess.objid " );
			if(isForSGK)
				moreProcessQueryBuilder.append("from ESGKDistressProcess distProcess, ESGKDistressProcessAccount distProcessAcc ");
			else
				moreProcessQueryBuilder.append("from EDistressProcess distProcess, EDistressProcessAccount distProcessAcc ");
			
			moreProcessQueryBuilder.append("   where distProcess.objid               = distProcessAcc.distressProcess ");
			moreProcessQueryBuilder.append("     and distProcessAcc.type            <> :processType");
			moreProcessQueryBuilder.append("     and distProcessAcc.distressProcess  = :processOid  ");
			moreProcessQueryBuilder.append("     and distProcessAcc.securityUserCode = :mbrId ");
			moreProcessQueryBuilder.append("     and distProcessAcc.accountNo        = :mbrAccNo  ");
			moreProcessQueryBuilder.append("     and distProcessAcc.securityCode     = :isin  ");
			moreProcessQueryBuilder.append("     and distProcessAcc.addDefCode       = :addDefCode ");
			moreProcessQueryBuilder.append("     and distProcessAcc.amount           > 0 ");
			
			Query<String> moreProcessQuery = session.createQuery(moreProcessQueryBuilder.toString());
			moreProcessQuery.setParameter(QUERY_PARAM_PROCESS_OID  , distProcessOid);
			moreProcessQuery.setParameter(QUERY_PARAM_MBR_ID       , mbrId);
			moreProcessQuery.setParameter(QUERY_PARAM_MBR_ACC_NO   , mbrAccNo);
			moreProcessQuery.setParameter(QUERY_PARAM_ISIN         , isin);
			moreProcessQuery.setParameter(QUERY_PARAM_ADD_DEF_CODE , addDefCode);
			moreProcessQuery.setParameter(QUERY_PARAM_PROCESS_TYPE , new BigDecimal(ProcessType.BLOKE_KALDIRMA.getDbValue()));
			
			return moreProcessQuery.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
	
	@SuppressWarnings("unchecked")
	private static long getEDistressProcessCount(String packageId, boolean isForSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			StringBuilder processCountQueryBuilder = new StringBuilder();
			processCountQueryBuilder.append("  select count(distProcess.objid) ");
			if(isForSGK)
				processCountQueryBuilder.append("from ESGKDistressProcess distProcess");
			else
				processCountQueryBuilder.append("from EDistressProcess distProcess");
			
			processCountQueryBuilder.append("   where distProcess.packageId = :packageId");
			processCountQueryBuilder.append("     and distProcess.opStat   <> :opStat");
			
			Query<Long> query = session.createQuery(processCountQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_PACKAGE_ID , packageId);
			query.setParameter(QUERY_PARAM_OP_STAT    , ProcessStatusCode.ISLENDI.getDbValue());
			
			return query.uniqueResult().longValue();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return 0;
	}
	
	@SuppressWarnings("unchecked")
	private static List<String> getEDistressProcessList(String packageId, int maxQueryCount, boolean isForSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			StringBuilder distProcessQueryBuilder = new StringBuilder();
			distProcessQueryBuilder.append("  select distProcess.objid ");
			if(isForSGK)
				distProcessQueryBuilder.append("from ESGKDistressProcess distProcess");
			else
				distProcessQueryBuilder.append("from EDistressProcess distProcess");
			
			distProcessQueryBuilder.append("   where distProcess.packageId = :packageId");
			distProcessQueryBuilder.append("     and distProcess.opStat    = :opStat");
			
			Query<String> distProcessQuery = session.createQuery(distProcessQueryBuilder.toString());
			distProcessQuery.setMaxResults(maxQueryCount);
			distProcessQuery.setParameter(QUERY_PARAM_PACKAGE_ID , packageId);
			distProcessQuery.setParameter(QUERY_PARAM_OP_STAT    , ProcessStatusCode.ISLENMEDI.getDbValue());
			
			return distProcessQuery.list();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return new ArrayList<>();
	}
	
	private static void makeY001Notification(SP spIn, boolean isForSGK) throws KSPException {
		String subjectParam = "";
		if (isForSGK)
			subjectParam = CacheUtil.getGeneralParamValue(GENERAL_PARAM_HC158_NOTIF_ERROR_SUBJECT, "");
		else
			subjectParam = CacheUtil.getGeneralParamValue(GENERAL_PARAM_HC58_NOTIF_ERROR_SUBJECT, "");
		
		SP notifY001SP = new SP();
		notifY001SP.put(MESSAGE_PARAM_SENDER_MEMBER_CODE , MKK_CODE);
		notifY001SP.put(MESSAGE_PARAM_TYPE               , HACIZ_ISLEMLERI);
		notifY001SP.put(MESSAGE_PARAM_PURPOSE            , PURPOSE_DISTRESS_PROCESS_UNKNOWN_ACCOUNT_NOTIF);
		notifY001SP.put(MESSAGE_PARAM_MESSAGE_OID        , spIn.get(SP_PARAM_MSG_ID_OID));
		notifY001SP.put(SP_PARAM_HBNO                    , spIn.get(SP_PARAM_HBN));
		notifY001SP.put(SP_PARAM_TAX_OFFICE              , spIn.get(SP_PARAM_VDKOD));
		notifY001SP.put(SP_PARAM_SUBJECT_PARAM           , subjectParam);
		
		for (int i = 0; i < spIn.getSize(SP_PARAM_LIST); i++) {
			notifY001SP.put(SP_PARAM_NOTIF_TABLE, i, SP_PARAM_PROCESS_TYPE   , spIn.get(SP_PARAM_LIST, i, SP_PARAM_PROCESS_TYPE));
			notifY001SP.put(SP_PARAM_NOTIF_TABLE, i, SP_PARAM_PROCESS_MEMBER , spIn.get(SP_PARAM_LIST, i, SP_PARAM_SECURITY_MEMBER_CODE));
			notifY001SP.put(SP_PARAM_NOTIF_TABLE, i, SP_PARAM_PROCESS_ACCOUNT, spIn.get(SP_PARAM_LIST, i, SP_PARAM_ACCOUNT_NO));
			notifY001SP.put(SP_PARAM_NOTIF_TABLE, i, SP_PARAM_PROCESS_ISIN   , spIn.get(SP_PARAM_LIST, i, SP_PARAM_ISIN));
			notifY001SP.put(SP_PARAM_NOTIF_TABLE, i, SP_PARAM_PROCESS_ADDDEF , spIn.get(SP_PARAM_LIST, i, SP_PARAM_ADD_DEF_CODE));
			notifY001SP.put(SP_PARAM_NOTIF_TABLE, i, SP_PARAM_PROCESS_AMOUNT , spIn.get(SP_PARAM_LIST, i, SP_PARAM_PRICE));
			
			if (isAccountExists(spIn.getAsString(SP_PARAM_LIST, i, SP_PARAM_SECURITY_MEMBER_CODE), spIn.getAsString(SP_PARAM_LIST, i, SP_PARAM_ACCOUNT_NO)))
				notifY001SP.put(SP_PARAM_NOTIF_TABLE, i, SP_PARAM_PROCESS_ACCOUNT_EXIST, "1");
			else
				notifY001SP.put(SP_PARAM_NOTIF_TABLE, i, SP_PARAM_PROCESS_ACCOUNT_EXIST, "0");
		}
		
		EDistressUtil.makeNotification(notifY001SP, "1", ErrorConstants._0000_errorCode, "", true);
	}
	
	private static boolean isAccountExists(String mbrId, String accNo) throws KSPException {
		SP spAcc = new SP();
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spAcc.put(SP_PARAM_ACC_NO    , accNo);
		spAcc.put(SP_PARAM_MEMBER_ID , mbrId);
		return ServiceExecuter.execute(spAcc).existsKey(SP_PARAM_ACC_OID);
	}
	
}