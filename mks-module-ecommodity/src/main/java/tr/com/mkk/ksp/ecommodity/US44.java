
package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FTP_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DETAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TB_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TB_NAME;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECExchangeContract;
import tr.com.mkk.ksp.ecommodity.orm.ECExchangeContractsDepository;
import tr.com.mkk.ksp.ecommodity.orm.ECStockExchange;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US44 implements KSPConstants, USConstants {

	public static final String VERA_DEPO_GUN_SAYISI_ZERO = "0";
	public static final String VERA_ADET_ZERO = "0";
	public static final String PARAM_US44_INST_OID = "US44 >> instOid: ";
	public static final String PARAM_LOG_TB_NAME = " tbName: ";
	public static final String PARAM_LOG_AMOUNT = " Amount: ";
	public static final String PARAM_LOG_INST_OID = " InstOid : ";
	public static final String PARAM_LOG_TB_ORDER_SEQ_NO = " TbOrderSeqNo : ";
	public static final String PARAM_LOG_DEPOSITORY_COUNT = " depositoryCount: ";
	public static final String PARAM_LOG_PROCESS_BY_TB_NAME_FROM_MKS = "processByTbNameFromMks >> TBName[ ";

	@MksService(serviceName = MksServiceEnum.US44_NEW_ELUS_PROCESS_FTP_FILE)
	public static SP newProcess(SP spIn) throws KSPException {

		SP spOut = new SP();
		try {
			String[] tbNameParams = spIn.getAsStringNotFound(TB_NAME).split(",");

			List<ECStockExchange> stockExchangeList = new ArrayList<>();
			if (spIn.existsAndNotBlank(PARAM_KEY_TB_NAME) && tbNameParams.length > 0) {
				for (int i = 0; i < tbNameParams.length; i++)
					stockExchangeList.add(USUtil.getStockExchangeByTvsStockCode(tbNameParams[i]));
			}
			else {
				stockExchangeList = USUtil.getStockExchangeList();
			}

			spIn.put(JOB_QUERY_SIZE, stockExchangeList.size());

			String tbName;
			String logPrefix;
			Set<String> errorTbNameList = new HashSet<>();
			Set<String> successTbNameList = new HashSet<>();

			SP serviceSP = new SP();
			serviceSP.putAll(spIn);
			serviceSP.setServiceName(MksServiceEnum.US44_ELUS_PROCESS_FTP_FILE_BY_TB_NAME);

			for (ECStockExchange ecStockExchange : stockExchangeList) {
				tbName = ecStockExchange.getTvsStockCode();
				logPrefix = "US44processElusFTPFiles >> TBName [ " + tbName + " ] ";

				if (!Boolean.TRUE.equals(ecStockExchange.isOutProcess())) {
					MkkLogger.log(MkkLevel.INFO, logPrefix + " US44'e konu olmadığından işlenmedi.");
					continue;
				}

				if (StringUtils.isBlank(ecStockExchange.getOutFtpParam())) {
					errorTbNameList.add(tbName);
					continue;
				}

				serviceSP.put(PARAM_KEY_TB_NAME, tbName);
				serviceSP.put(PARAM_KEY_RUN_DETAIL, tbName + " işlemleri");
				serviceSP.put(PARAM_KEY_FTP_PARAM, ecStockExchange.getOutFtpParam());

				ServiceExecuter.executeBatchInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE);

				successTbNameList.add(tbName);
			}

			if (!errorTbNameList.isEmpty())
				spOut.put(RUN_DESC, USUtil.getRunDescError(successTbNameList, errorTbNameList));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.US44_ELUS_PROCESS_FTP_FILE_BY_TB_NAME)
	public SP processElusFTPFileByTbName(SP spIn) throws KSPException {
		SP spOut = new SP();
		SP serviceSP = new SP();
		String logPrefix = "US44processElusFTPFileByTbName >> ";
		String tbName = "";
		try {
			tbName = spIn.getAsString(PARAM_KEY_TB_NAME);
			boolean isRunFromVera = CacheUtil.getGeneralParamValue(GENERAL_PARAM_US_DEPO_LOOK_VERA_OR_MKS, "0").equals("0");

			logPrefix = logPrefix + "TBName [ " + tbName + " ] ";

			SP depoElusFile = generateFileName(tbName);

			MkkLogger.log(MkkLevel.WARN, logPrefix + "DepoElusFileName [ " + depoElusFile.getAsString(FILE_NAME) + " ] ");

			serviceSP.put(FILE_NAME, depoElusFile.getAsString(FILE_NAME));
			serviceSP.put(MESSAGE_PARAM_VERSION, depoElusFile.getAsString(MESSAGE_PARAM_VERSION));
			serviceSP.putAll(spIn);
			if (isRunFromVera)
				serviceSP.setServiceName(MksServiceEnum.US44_ELUS_PROCESS_BY_TB_NAME);
			else
				serviceSP.setServiceName(MksServiceEnum.US44_ELUS_PROCESS_BY_TB_NAME_FROM_MKS);

			// For notification
			serviceSP.putAll(spIn, new String[] {
			        MESSAGE_PARAM_MESSAGE_OID,
			        MESSAGE_PARAM_SENDER_USER_TYPE,
			        MESSAGE_PARAM_TYPE,
			        MESSAGE_PARAM_PURPOSE });

			ServiceExecuter.executeInNewTx(serviceSP);

			spOut.put(PARAM_KEY_RUN_DETAIL, tbName + " için işlemler bitmistir.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + "Error occured !! ", e);
			USUtil.makeNotificationInNewTx(spIn, "1", e);
			spOut.put(PARAM_KEY_RUN_DETAIL, tbName + " için işlem hata aldı. Hata : " + e.getMessage());
		}
		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US44_ELUS_PROCESS_BY_TB_NAME)
	public SP processByTbName(SP spIn) throws KSPException {
		Iterator<?> iterator = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		Connection connVera = null;
		Session session = null;
		SP spOut = new SP();
		SP createEcExhContractsDepositorSP = new SP();
		SP mksKontrolElus = new SP();


		try {
			session = HibernateUtil.getSession();
			String tvsStockCode = spIn.getAsString(PARAM_KEY_TB_NAME);
			String ftpParam = spIn.getAsString(PARAM_KEY_FTP_PARAM);
			String depoElusFileName = spIn.getAsString(FILE_NAME);
			String version = spIn.getAsString(MESSAGE_PARAM_VERSION);
			String depositoryCount = "0";
			String amount = "0";
			String instOid = "";
			String tbName = "";
			String tbOrderSeqNo = "";
			String sdrCsdAccIdOid = "";
			String sdrMbrIdOid = "";
			String settlementDate = "";
			int veraQueueNumber = 0;
			boolean recordFound = false;
			String todayStr = new MKKDateTime(true).toDateString();
			StringBuilder sbContract = new StringBuilder();

			connVera = JdbcUtil.getConnection(VERADS);

			StringBuilder queryStrECExchangeContract = new StringBuilder();

			queryStrECExchangeContract.append("select ece ");
			queryStrECExchangeContract.append("  from ECExchangeContract as ece ");
			queryStrECExchangeContract.append(" where ece.commercialExchangeName = :tbName  ");
			queryStrECExchangeContract.append("  and ece.errorCodeOid = :errorCodeOid ");
			queryStrECExchangeContract.append("  and ece.settlementDate = to_date(:settlementDate,'yyyyMMdd') ");

			Query<Object[]> query = session.createQuery(queryStrECExchangeContract.toString());

			query.setParameter(QUERY_PARAM_TB_NAME, tvsStockCode);
			query.setParameter(KSPQueryParameterConstants.ERROR_CODE_OID, ErrorConstants._0000_errorCode);
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE, spIn.existsAndNotBlank(DATE) ? spIn.getAsString(DATE) : todayStr);

			iterator = query.iterate();

			SP mksKontrolElusOutput;

			while (iterator.hasNext()) {

				ECExchangeContract exchCont = (ECExchangeContract) iterator.next();
				tbName = exchCont.getCommercialExchangeName();
				tbOrderSeqNo = exchCont.getOrderSeqNo();
				instOid = exchCont.getInstOid() != null ? exchCont.getInstOid() : "";
				sdrCsdAccIdOid = exchCont.getSdrCsdAccIdOid();
				sdrMbrIdOid = exchCont.getSdrMbrIdOid();
				settlementDate = exchCont.getSettlementDate();

				Instruction instruction = session.get(Instruction.class, instOid);
				Account account = session.get(Account.class, sdrCsdAccIdOid);
				AccsInMbr accInMbr = account.getAccsInMbrs();

				// EC_EXCH_CONTRACTS_DEPOSITORY tablosunda kayıt yok ve sartli virman'a konu degilse;
				if (!USUtil.isDvpContactInfoExists(tbOrderSeqNo, exchCont.getIsinMicOid())) {

					if (!USUtil.isContractDepositoryInfoExists(tbName, tbOrderSeqNo, true)) {

						MkkLogger.log(MkkLevel.INFO, PARAM_US44_INST_OID + instOid + PARAM_LOG_TB_NAME + tbName + " tbOrderSeqNo: " + tbOrderSeqNo + " icin  basladi");

						recordFound = false;
						mksKontrolElus.clear();
						mksKontrolElus.setServiceName(MksServiceEnum.ELUS_MKS_KONTROL_ELUS_01);
						mksKontrolElus.put(TODAY_STR, todayStr);
						mksKontrolElus.put(INST_OID, instOid);
						mksKontrolElusOutput = ServiceExecuter.execute(mksKontrolElus);

						veraQueueNumber = 1;
						String mbrIdInst = "";
						// VERA'dan kayıt dönerse VERA'dan dönen bakiye ve depo gün sayısına göre kayıt atılır.
						for (int i = 0; i < mksKontrolElusOutput.getSize(LIST); i++) {
							recordFound = true;
							amount = mksKontrolElusOutput.get(LIST, i, AMOUNT).toString();
							depositoryCount = mksKontrolElusOutput.get(LIST, i, DEPOSITORY_COUNT).toString();
							mbrIdInst = CacheHelper.getCacheByOid(instruction.getMemberByFromMbrIdOid(), Member.class).getMbrId();
							fillSbContract(settlementDate, veraQueueNumber, amount, tbName, depositoryCount, tbOrderSeqNo, sbContract, accInMbr, mbrIdInst);

							veraQueueNumber++;

							MkkLogger.log(MkkLevel.INFO, "US44 >>  Basarili Talimatlar Icin Veradan Deger Geldi -- amount and depositoryCount from VERA -- "
							        + PARAM_LOG_AMOUNT + amount + PARAM_LOG_TB_NAME + tbName + PARAM_LOG_DEPOSITORY_COUNT + depositoryCount + " tbOrderSeqNo: " + tbOrderSeqNo
							        + PARAM_LOG_INST_OID + instOid);

							createEcExhContractsDepositorSP.clear();
							createEcExhContractsDepositorSP.setServiceName(MksServiceEnum.ELUS_US44_CREATE_EC_EXCH_CONTRACTS_DEPOSITORY);
							createEcExhContractsDepositorSP.put(SETTLEMENT_DATE, settlementDate);
							createEcExhContractsDepositorSP.put(VERA_QUEUE_NUMBER, veraQueueNumber);
							createEcExhContractsDepositorSP.put(INST_OID, instOid);
							createEcExhContractsDepositorSP.put(AMOUNT, amount);
							createEcExhContractsDepositorSP.put(PARAM_KEY_TB_NAME, tbName);
							createEcExhContractsDepositorSP.put(DEPOSITORY_COUNT, depositoryCount);
							createEcExhContractsDepositorSP.put(TB_ORDER_SEQ_NO, tbOrderSeqNo);
							createEcExhContractsDepositorSP.put(FILE_NAME, depoElusFileName);
							ServiceExecuter.execute(createEcExhContractsDepositorSP);
						}

						// VERA'dan kayıt dönmezse bakiye ve depo gün sayısı değerleri '0' olarak kayıt atılır.
						if (!recordFound) {

							veraQueueNumber = 1;

							String mbrId = StringUtils.isNotBlank(sdrMbrIdOid) ? CacheHelper.getCacheByOid(sdrMbrIdOid, Member.class).getMbrId() : "";

							fillSbContract(settlementDate, veraQueueNumber, VERA_ADET_ZERO, tbName, VERA_DEPO_GUN_SAYISI_ZERO, tbOrderSeqNo, sbContract, accInMbr, mbrId);

							MkkLogger.log(MkkLevel.INFO, "US44 >> Basarili Talimatlar Icin Verada Instoid Bulunamadi -- " + PARAM_LOG_AMOUNT + VERA_ADET_ZERO + PARAM_LOG_TB_NAME
							        + tbName + PARAM_LOG_DEPOSITORY_COUNT + depositoryCount + PARAM_LOG_TB_ORDER_SEQ_NO + tbOrderSeqNo + PARAM_LOG_INST_OID + instOid);

							createEcExhContractsDepositorSP.clear();
							createEcExhContractsDepositorSP.setServiceName(MksServiceEnum.ELUS_US44_CREATE_EC_EXCH_CONTRACTS_DEPOSITORY);
							createEcExhContractsDepositorSP.put(SETTLEMENT_DATE, settlementDate);
							createEcExhContractsDepositorSP.put(VERA_QUEUE_NUMBER, veraQueueNumber);
							createEcExhContractsDepositorSP.put(INST_OID, instOid);
							createEcExhContractsDepositorSP.put(AMOUNT, VERA_ADET_ZERO);
							createEcExhContractsDepositorSP.put(PARAM_KEY_TB_NAME, tbName);
							createEcExhContractsDepositorSP.put(DEPOSITORY_COUNT, VERA_DEPO_GUN_SAYISI_ZERO);
							createEcExhContractsDepositorSP.put(TB_ORDER_SEQ_NO, tbOrderSeqNo);
							createEcExhContractsDepositorSP.put(FILE_NAME, depoElusFileName);
							ServiceExecuter.execute(createEcExhContractsDepositorSP);
						}

						MkkLogger.log(MkkLevel.INFO, PARAM_US44_INST_OID + instOid + PARAM_LOG_TB_NAME + tbName + " tbOrderSeqNo: " + tbOrderSeqNo + " icin  bitti");
					}

					MkkLogger.log(MkkLevel.INFO, "US44 >> Depository tablosunda kayit yok -- Vera Kontrol Yapilmadi -- tbName: " + tbName
					        + PARAM_LOG_DEPOSITORY_COUNT + depositoryCount + PARAM_LOG_TB_ORDER_SEQ_NO + tbOrderSeqNo + PARAM_LOG_INST_OID + instOid);
				}
				else {

					MkkLogger.log(MkkLevel.INFO, "US44 >> Sartli Virmana konu -- Vera Kontrol Yapilmadi -- tbName: " + tbName + PARAM_LOG_DEPOSITORY_COUNT
					        + depositoryCount + PARAM_LOG_TB_ORDER_SEQ_NO + tbOrderSeqNo + PARAM_LOG_INST_OID + instOid);
				}
			}

			StringBuilder queryStrErrorECExchangeContract = new StringBuilder();

			queryStrErrorECExchangeContract.append("select ece ");
			queryStrErrorECExchangeContract.append("  from ECExchangeContract as ece ");
			queryStrErrorECExchangeContract.append(" where ece.commercialExchangeName = :tbName ");
			queryStrErrorECExchangeContract.append("  and ece.errorCodeOid != :errorCodeOid ");
			queryStrErrorECExchangeContract.append("  and ece.settlementDate = to_date(:settlementDate,'yyyyMMdd') ");
			query = session.createQuery(queryStrErrorECExchangeContract.toString());

			query.setParameter(QUERY_PARAM_TB_NAME, tvsStockCode);
			query.setParameter(KSPQueryParameterConstants.ERROR_CODE_OID, ErrorConstants._0000_errorCode);
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE, spIn.existsAndNotBlank(DATE) ? spIn.getAsString(DATE) : todayStr);

			iterator = query.list().listIterator();

			while (iterator.hasNext()) {

				AccsInMbr accInMbr = null;
				ECExchangeContract exchCont = (ECExchangeContract) iterator.next();
				tbName = exchCont.getCommercialExchangeName();
				tbOrderSeqNo = exchCont.getOrderSeqNo();
				instOid = exchCont.getInstOid() != null ? exchCont.getInstOid() : "";
				sdrCsdAccIdOid = exchCont.getSdrCsdAccIdOid();
				settlementDate = exchCont.getSettlementDate();
				sdrMbrIdOid = exchCont.getSdrMbrIdOid();

				if (StringUtils.isNotBlank(sdrCsdAccIdOid)) {

					Account account = session.get(Account.class, sdrCsdAccIdOid);
					accInMbr = account.getAccsInMbrs();

					if (accInMbr == null)
						MkkLogger.log(MkkLevel.INFO, "US44 listaccInMbrs kaydi Bos");
				}

				if (!USUtil.isContractDepositoryInfoExists(tbName, tbOrderSeqNo, true)) {

					MkkLogger.log(MkkLevel.INFO, PARAM_US44_INST_OID + instOid + PARAM_LOG_TB_NAME + tbName + " tbOrderSeqNo: " + tbOrderSeqNo + " icin  basladi");

					veraQueueNumber = 1;
					String mbrId = StringUtils.isNotBlank(sdrMbrIdOid) ? CacheHelper.getCacheByOid(sdrMbrIdOid, Member.class).getMbrId() : "";

					fillSbContract(settlementDate, veraQueueNumber, VERA_ADET_ZERO, tbName, VERA_DEPO_GUN_SAYISI_ZERO, tbOrderSeqNo, sbContract, accInMbr, mbrId);

					MkkLogger.log(MkkLevel.INFO, "US44 >> Basarisiz Talimatlar Icin Vera Kontrol Yapilmadi -- " + PARAM_LOG_AMOUNT + VERA_ADET_ZERO
					        + PARAM_LOG_TB_NAME + tbName + PARAM_LOG_DEPOSITORY_COUNT + depositoryCount + PARAM_LOG_TB_ORDER_SEQ_NO + tbOrderSeqNo + PARAM_LOG_INST_OID + instOid);

					createEcExhContractsDepositorSP.clear();
					createEcExhContractsDepositorSP.setServiceName(MksServiceEnum.ELUS_US44_CREATE_EC_EXCH_CONTRACTS_DEPOSITORY);
					createEcExhContractsDepositorSP.put(SETTLEMENT_DATE, settlementDate);
					createEcExhContractsDepositorSP.put(VERA_QUEUE_NUMBER, veraQueueNumber);
					createEcExhContractsDepositorSP.put(INST_OID, instOid);
					createEcExhContractsDepositorSP.put(AMOUNT, VERA_ADET_ZERO);
					createEcExhContractsDepositorSP.put(PARAM_KEY_TB_NAME, tbName);
					createEcExhContractsDepositorSP.put(DEPOSITORY_COUNT, VERA_DEPO_GUN_SAYISI_ZERO);
					createEcExhContractsDepositorSP.put(TB_ORDER_SEQ_NO, tbOrderSeqNo);
					createEcExhContractsDepositorSP.put(FILE_NAME, depoElusFileName);
					ServiceExecuter.execute(createEcExhContractsDepositorSP);

					MkkLogger.log(MkkLevel.INFO, PARAM_US44_INST_OID + instOid + PARAM_LOG_TB_NAME + tbName + " tbOrderSeqNo: " + tbOrderSeqNo + " icin  basladi");
				}
				else {

					MkkLogger.log(MkkLevel.INFO, "US44 >> Basarisiz Talimatlar Icin Vera Kontrol Yapilmadi -- EC_EXCH_CONTRACTS_DEPOSITORY kaydi yok tbName: " + tbName
					        + PARAM_LOG_DEPOSITORY_COUNT + depositoryCount + PARAM_LOG_TB_ORDER_SEQ_NO + tbOrderSeqNo + PARAM_LOG_INST_OID + instOid);
				}
			}

			// FTP'ye yaziliyor.

			MkkLogger.log(MkkLevel.INFO, "US44 >> Ftp'ye yaziliyor : " + sbContract.toString() + " FtpParam : " + ftpParam + " DepoElusFileName : " + depoElusFileName);

			if (!version.equals("0") && StringUtils.isBlank(sbContract.toString())) {
				MkkLogger.log(MkkLevel.INFO, "US44 >> Ftp'ye versiyon 0'dan büyük ve dosya icerigi bos oldugu icin yazilmadi.");
			}
			else {
				FileUtil.writeTextToFile(depoElusFileName, sbContract.toString(), null);
				FtpUtil.copyTempFileToFTP(FtpParams.valueOf(ftpParam), depoElusFileName);
			}

			MkkLogger.log(MkkLevel.INFO, "US44 >> Ftp'ye yazildi FtpParam : " + ftpParam + " DepoElusFileName : " + depoElusFileName);

			sbContract.delete(0, sbContract.length());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(connVera);
			HibernateUtil.closeIterator(iterator);
		}

		return spOut;
	}

	/**
	 * SERVICE_NAME = ELUS_MKS_KONTROL_ELUS_01
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ELUS_MKS_KONTROL_ELUS_01)
	public SP elusMksKonrol(SP spIn) throws KSPException {

		SP spout = new SP();
		StringBuilder sqlStr = new StringBuilder();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {

			Date today = new Date(new MKKDateTime(true).getTimeInMillies());
			String todayStr = spIn.getAsString(TODAY_STR);
			String instOid = spIn.getAsString(INST_OID);

			conn = JdbcUtil.getConnection(VERADS);
			sqlStr.append("SELECT NVL(AMOUNT,0), (? - TARIH) ");
			sqlStr.append("  FROM MKS_KONTROL.ELUS_01 A ");
			sqlStr.append(" WHERE DATE_OID = ? ");
			sqlStr.append("  AND INST_OID = ? ");
			pstmt = conn.prepareStatement(sqlStr.toString());

			pstmt.setDate(1, today);
			pstmt.setString(2, todayStr);
			pstmt.setString(3, instOid);

			result = pstmt.executeQuery();

			int j = 0;
			while (result.next()) {
				spout.put(LIST, j, AMOUNT, result.getString(1));
				spout.put(LIST, j, DEPOSITORY_COUNT, result.getString(2));
				j++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return spout;
	}

	@MksService(serviceName = MksServiceEnum.US44_ELUS_PROCESS_BY_TB_NAME_FROM_MKS)
	public SP processByTbNameFromMks(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String tvsStockCode = spIn.getAsString(PARAM_KEY_TB_NAME);
			String ftpParam = spIn.getAsString(PARAM_KEY_FTP_PARAM);
			String depoElusFileName = spIn.getAsString(FILE_NAME);
			String version = spIn.getAsString(MESSAGE_PARAM_VERSION);
			String settlementDate = spIn.existsAndNotBlank(DATE) ? spIn.getAsString(DATE) : new MKKDateTime(true).toDateString();

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ELUS_GET_MKS_DEPOSITORY_DAY_COUNT);
			serviceSP.put(PARAM_KEY_TB_NAME, tvsStockCode);
			serviceSP.put(OP_DATE, settlementDate);

			SP depoDayCountResultSP = ServiceExecuter.execute(serviceSP);

			if (depoDayCountResultSP.getSize(DAY_COUNT_LIST) == 0) {
				MkkLogger.log(MkkLevel.INFO, PARAM_LOG_PROCESS_BY_TB_NAME_FROM_MKS + tvsStockCode + " ] >> depo gun sayisi bilgisi bulunmamaktadir!!");
				return spOut;
			}

			int veraQueueNumber = 0;
			String amount;
			String commercialExchangeName;
			String tbOrderSeqNo;
			String instOid;
			String mbrId;
			String mbrAccNo;
			String depositoryCount;
			String logPrefix;

			StringBuilder sbContract = new StringBuilder();
			SP serviceExcContractsDepository = new SP();

			for (int i = 0; i < depoDayCountResultSP.getSize(DAY_COUNT_LIST); i++) {
				commercialExchangeName = depoDayCountResultSP.getAsString(DAY_COUNT_LIST, i, PARAM_KEY_TB_NAME);
				tbOrderSeqNo = depoDayCountResultSP.getAsString(DAY_COUNT_LIST, i, TB_ORDER_SEQ_NO);
				mbrId = depoDayCountResultSP.getAsString(DAY_COUNT_LIST, i, MBR_ID);
				mbrAccNo = depoDayCountResultSP.getAsString(DAY_COUNT_LIST, i, MBR_ACC_NO);
				amount = depoDayCountResultSP.getAsString(DAY_COUNT_LIST, i, AMOUNT);
				depositoryCount = depoDayCountResultSP.getAsString(DAY_COUNT_LIST, i, DEPO_DAY_COUNT);
				instOid = depoDayCountResultSP.getAsString(DAY_COUNT_LIST, i, INST_OID);

				logPrefix = PARAM_LOG_PROCESS_BY_TB_NAME_FROM_MKS + commercialExchangeName + " ] OrderSeqNo[ " + tbOrderSeqNo + " ]  DepoCount[ " + depositoryCount + " ] Amount[ " + amount + " >> ";

				MkkLogger.log(MkkLevel.INFO, logPrefix + "islem basladi");

				fillSbContract(settlementDate, veraQueueNumber, amount, commercialExchangeName, depositoryCount, tbOrderSeqNo, sbContract, mbrAccNo, mbrId);

				serviceExcContractsDepository.setServiceName(MksServiceEnum.US44_ELUS_PROCESS_EXC_CONTRACT_DEPOSITORY);
				serviceExcContractsDepository.put(SETTLEMENT_DATE, settlementDate);
				serviceExcContractsDepository.put(VERA_QUEUE_NUMBER, veraQueueNumber);
				serviceExcContractsDepository.put(INST_OID, instOid);
				serviceExcContractsDepository.put(AMOUNT, amount);
				serviceExcContractsDepository.put(COMMERCIAL_EXCHANGE_NAME, commercialExchangeName);
				serviceExcContractsDepository.put(DEPOSITORY_COUNT, depositoryCount);
				serviceExcContractsDepository.put(TB_ORDER_SEQ_NO, tbOrderSeqNo);
				serviceExcContractsDepository.put(DEPO_ELUS_FILE_NAME, depoElusFileName);
				ServiceExecuter.execute(serviceExcContractsDepository);

				veraQueueNumber++;

				MkkLogger.log(MkkLevel.INFO, logPrefix + "islem bitti");
			}

			logPrefix = PARAM_LOG_PROCESS_BY_TB_NAME_FROM_MKS + tvsStockCode + " ] FtpParam[ " + tvsStockCode + " ] DepoElusFileName[ " + depoElusFileName + " ] >> ";

			// FTP'ye yaziliyor.
			MkkLogger.log(MkkLevel.INFO, logPrefix + "Ftp'ye yaziliyor : " + sbContract.toString());

			if (!version.equals("0") && StringUtils.isBlank(sbContract.toString()))
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Ftp'ye versiyon 0'dan büyük ve dosya icerigi bos oldugu icin yazilmadi.");
			else {
				FileUtil.writeTextToFile(depoElusFileName, sbContract.toString(), null);
				FtpUtil.copyTempFileToFTP(FtpParams.valueOf(ftpParam), depoElusFileName);
			}

			MkkLogger.log(MkkLevel.INFO, logPrefix + "Ftp'ye yazildi");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private static int getVersionNumber(String depoElusFileName) {
		return Integer.parseInt(depoElusFileName.substring(depoElusFileName.lastIndexOf('_') + 1, (depoElusFileName.length() - 4)));
	}

	private static SP generateFileName(String tbName) throws KSPException {

		int version = 0;
		SP outSP = new SP();
		String fileName = USUtil.getFileNameByTbName(tbName);
		if (!fileName.equals("")) {
			version = getVersionNumber(fileName) + 1;
		}
		outSP.put(FILE_NAME, DEPO_GUN + tbName + "_" + new MKKDateTime(true).toDateString() + "_" + version + ".csv");
		outSP.put(MESSAGE_PARAM_VERSION, String.valueOf(version));
		return outSP;
	}

	/**
	 * SERVICE_NAME: ELUS_US44_CREATE_EC_EXCH_CONTRACTS_DEPOSITORY
	 * 
	 * @param spin
	 * @return spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_US44_CREATE_EC_EXCH_CONTRACTS_DEPOSITORY)
	public SP createECExchangeContractsDepository(SP spIn) throws KSPException {
		SP spOut = new SP();

		String settlementDate = spIn.getAsString(SETTLEMENT_DATE);
		String veraQueNumber = spIn.getAsString(VERA_QUEUE_NUMBER);
		String instOid = spIn.getAsString(INST_OID);
		String amount = spIn.getAsString(AMOUNT);
		String tbName = spIn.getAsString(PARAM_KEY_TB_NAME);
		String depositoryCount = spIn.getAsString(DEPOSITORY_COUNT);
		String tbOrderSeqNo = spIn.getAsString(TB_ORDER_SEQ_NO);
		String depoElusFileName = spIn.getAsString(FILE_NAME);

		try {
			Session session = HibernateUtil.getSession();
			ECExchangeContractsDepository depository = new ECExchangeContractsDepository();
			depository.setAmount(new BigDecimal(amount));
			depository.setCommercialExchangeName(tbName);
			depository.setDepositoryCount(new BigDecimal(depositoryCount));
			depository.setOrderSeqNo(veraQueNumber);
			depository.setTbOrderSeqNo(tbOrderSeqNo);
			depository.setFileDate(settlementDate);
			depository.setFileName(depoElusFileName);
			session.save(depository);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, "US44 >> ECExchangeContractsDepository tablosuna insert edildi -- Amount: " + amount + " commercialExchangeName: " + tbName
			        + PARAM_LOG_DEPOSITORY_COUNT + depositoryCount + PARAM_LOG_TB_ORDER_SEQ_NO + tbOrderSeqNo + PARAM_LOG_INST_OID + instOid);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "US44 >> ECExchangeContractsDepository kaydi yaratilirken hata aldi -- Amount: " + amount + " commercialExchangeName: " + tbName
			        + PARAM_LOG_TB_ORDER_SEQ_NO + tbOrderSeqNo, e);
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.US44_ELUS_PROCESS_EXC_CONTRACT_DEPOSITORY)
	public SP createOrUpdateExchangeContractsDepository(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			ECExchangeContractsDepository exchContractsDepo = USUtil.getExchangeContractsDepositoryRecords(spIn.getAsStringNotFound(COMMERCIAL_EXCHANGE_NAME),
			        spIn.getAsStringNotFound(TB_ORDER_SEQ_NO), false);
			if (exchContractsDepo == null)
				exchContractsDepo = new ECExchangeContractsDepository();

			exchContractsDepo.setAmount(new BigDecimal(spIn.getAsStringNotFound(AMOUNT)));
			exchContractsDepo.setCommercialExchangeName(spIn.getAsStringNotFound(COMMERCIAL_EXCHANGE_NAME));
			exchContractsDepo.setDepositoryCount(new BigDecimal(spIn.getAsStringNotFound(DEPOSITORY_COUNT)));
			exchContractsDepo.setOrderSeqNo(Integer.toString(spIn.getIntOrZero(VERA_QUEUE_NUMBER)));
			exchContractsDepo.setTbOrderSeqNo(spIn.getAsStringNotFound(TB_ORDER_SEQ_NO));
			exchContractsDepo.setFileDate(spIn.getAsStringNotFound(SETTLEMENT_DATE));
			exchContractsDepo.setFileName(spIn.getAsStringNotFound(FILE_NAME));
			session.save(exchContractsDepo);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	private static void fillSbContract(String settlementDate, int veraQueueNumber, String amount, String commercialExchangeName, String depositoryCount, String tbOrderSeqNo,
	        StringBuilder sbContract, AccsInMbr accInMbr, String mbrId) {

		fillSbContract(settlementDate, veraQueueNumber, amount, commercialExchangeName, depositoryCount, tbOrderSeqNo, sbContract, accInMbr != null ? accInMbr.getMbrAccNo() : "", mbrId);
	}

	private static void fillSbContract(String settlementDate, int veraQueueNumber, String amount, String commercialExchangeName, String depositoryCount, String tbOrderSeqNo,
	        StringBuilder sbContract, String mbrAccNo, String mbrId) {

		sbContract.append(commercialExchangeName).append(",")
		        .append(tbOrderSeqNo).append(",")
		        .append(settlementDate).append(",")
		        .append(mbrId).append(",")
		        .append(mbrAccNo).append(",")
		        .append(veraQueueNumber).append(",")
		        .append(depositoryCount).append(",")
		        .append(amount).append("\r\n");
	}
}