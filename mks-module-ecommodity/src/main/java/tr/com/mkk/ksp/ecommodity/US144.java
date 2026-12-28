package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DAY_COUNT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPO_DAY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FILE_DATE;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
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
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECExchangeContract;
import tr.com.mkk.ksp.ecommodity.orm.ECExchangeContractsDepository;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US144 implements KSPConstants, USConstants {

	private static final String VERA_DEPO_GUN_SAYISI_ZERO = "0";
	private static final String VERA_ADET_ZERO = "0";
	private static final String PARAM_US_ORDER_INDEX = "1";
	private static final String PARAM_GENERATE_RESPONSE_FILE = "generateResponseFile >> FtpParam[ ";
	private static final String PARAM_DEPO_ELUS_FILE_NAME = " ] DepoElusFileName[ ";

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US144_ELUS_PROCESS)
	public SP generateTubasResponseFile(SP spIn) throws KSPException {
		try {
			String lastFileName = USUtil.getFileNameByTbName(TUBAS_TB_NAME);
			int version = 0;
			if (StringUtils.isNotBlank(lastFileName))
				version = getVersionNumber(lastFileName) + 1;

			String fileName = DEPO_GUN + TUBAS_TB_NAME + "_" + new MKKDateTime(true).toDateString() + "_" + version + ".csv";
			String opDate = spIn.existsAndNotBlank(KSPParameterConstants.PARAM_KEY_DATE) ? spIn.getAsString(KSPParameterConstants.PARAM_KEY_DATE) : new MKKDateTime(true).toDateString();

			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ece.objid ");
			queryBuilder.append("  from ECExchangeContract as ece");
			queryBuilder.append(" where ece.commercialExchangeName= :tbName");
			queryBuilder.append("  and ece.settlementDate= :settlementDate");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_TB_NAME, TUBAS_TB_NAME);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE, new MKKDateTime(opDate).getTime());

			List<String> contractList = query.list();
			spIn.put(JOB_QUERY_SIZE, contractList.size());

			SP optionalSP = new SP(spIn);
			optionalSP.put(PARAM_KEY_OP_DATE, opDate);
			optionalSP.put(KSPParameterConstants.PARAM_KEY_FILE_NAME, fileName);
			optionalSP.put(KSPParameterConstants.PARAM_KEY_VERSION, version);

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamValue(GENERAL_PARAM_US144_PACKAGE_SIZE, "100"));

			if (!contractList.isEmpty()) {
				PackageUtil.doPackaging(contractList,
				        packageSize,
				        optionalSP,
				        spIn.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID),
				        JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE,
				        MksServiceEnum.US144_ELUS_PROCESS_PACKAGE,
				        true);
			}
		}
		catch (Exception e) {
			USUtil.makeNotificationInNewTx(spIn, "1", e);
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US144_ELUS_PROCESS_PACKAGE)
	public SP processPackage(SP spIn) throws KSPException {
		SP spout = new SP();
		String packageOid = spIn.getAsString(US_PROCESS_PACKAGE_OID);
		try {
			List<String> packageListSP;
			String logPrefix = "processPackage >> PackageId[ " + packageOid + " ] >> ";

			packageListSP = (List<String>) PackageUtil.getPackageContent(packageOid);

			SP executeSP = new SP();
			int successCount = 0;
			for (String contractOid : packageListSP) {
				executeSP.clear();
				executeSP.setServiceName(MksServiceEnum.US144_ELUS_GENERATE_TUBAS_FILE_CONTENT);
				try {

					executeSP.put(CONTRACT_OID, contractOid);
					executeSP.putAll(spIn);
					ServiceExecuter.executeInNewTx(executeSP);
					successCount++;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " contractOid[ " + contractOid + " ] hata alindi. Hata: " + e.getMessage());
				}
			}

			spout.put(RUN_DETAIL, "Başarı oranı : " + successCount + " / " + packageListSP.size());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@MksService(serviceName = MksServiceEnum.US144_ELUS_GENERATE_TUBAS_FILE_CONTENT)
	public SP generateTubasFileContent(SP spIn) throws KSPException {
		try {
			String logPrefix = "";

			String opDate = spIn.getAsString(PARAM_KEY_OP_DATE);
			String fileName = spIn.getAsString(KSPParameterConstants.PARAM_KEY_FILE_NAME);
			String contractOid = spIn.getAsString(KSPParameterConstants.PARAM_KEY_CONTRACT_OID);

			SP depositoryDayCount;
			String amount = "";
			String depositoryCount = "";

			Session session = HibernateUtil.getSession();

			ECExchangeContract exchangeContract = session.get(ECExchangeContract.class, contractOid);

			String commercialExchangeName = exchangeContract.getCommercialExchangeName();
			String tbOrderSeqNo = exchangeContract.getOrderSeqNo();
			String instOid = exchangeContract.getInstOid() != null ? exchangeContract.getInstOid() : "";
			String sdrCsdAccIdOid = exchangeContract.getSdrCsdAccIdOid();
			String settlementDate = exchangeContract.getSettlementDate();
			String errorDesc = exchangeContract.getErrorDesc();
			String sdrMbrIdOid = exchangeContract.getSdrMbrIdOid();

			SP serviceEcExcContractsDepository = new SP();

			serviceEcExcContractsDepository.put(FILE_NAME, fileName);
			serviceEcExcContractsDepository.put(COMMERCIAL_EXCHANGE_NAME, commercialExchangeName);
			serviceEcExcContractsDepository.put(TB_ORDER_SEQ_NO, tbOrderSeqNo);
			serviceEcExcContractsDepository.put(INST_OID, instOid);
			serviceEcExcContractsDepository.put(SDR_CSD_ACC_ID_OID, sdrCsdAccIdOid);
			serviceEcExcContractsDepository.put(SETTLEMENT_DATE, settlementDate);
			serviceEcExcContractsDepository.put(US144_ERROR_DESC, errorDesc);
			serviceEcExcContractsDepository.put(SDR_MBR_ID_OID, sdrMbrIdOid);
			// Basarili islemler
			if (exchangeContract.getErrorCodeOid().equals(ErrorConstants._0000_errorCode)) {
				logPrefix = "generateTubasFileContent (Hatasiz kayitlar) : tbOrderSeqNo[ " + tbOrderSeqNo + " ], instOid[ " + instOid + " ] >> ";

				// EC_EXCH_CONTRACTS_DEPOSITORY tablosunda kayıt yok ve sartli virman'a konu degilse;
				if (!USUtil.isDvpContactInfoExists(tbOrderSeqNo, exchangeContract.getIsinMicOid())) {

					if (!USUtil.isContractDepositoryInfoExists(commercialExchangeName, tbOrderSeqNo, true)) {

						// Depo Gun Sayisi cekilir. Genel parametreye gore MKS veya Vera dan
						depositoryDayCount = USUtil.getDepositoryDayCount(instOid, opDate);



						if (depositoryDayCount.getSize(PARAM_KEY_DAY_COUNT_LIST) > 0) {
							for (int i = 0; i < depositoryDayCount.getSize(PARAM_KEY_DAY_COUNT_LIST); i++) {
								amount = depositoryDayCount.getAsString(PARAM_KEY_DAY_COUNT_LIST, i, PARAM_KEY_AMOUNT);
								depositoryCount = depositoryDayCount.getAsString(PARAM_KEY_DAY_COUNT_LIST, i, PARAM_KEY_DEPO_DAY_COUNT);
								
								serviceEcExcContractsDepository.setServiceName(MksServiceEnum.US144_ELUS_PROCESS_EC_EXCH_CONTRACTS_DEPOSITORY);

								serviceEcExcContractsDepository.put(AMOUNT, amount);
								serviceEcExcContractsDepository.put(DEPOSITORY_COUNT, depositoryCount);
								serviceEcExcContractsDepository.put(US_ORDER_INDEX, (i + 1));
								ServiceExecuter.execute(serviceEcExcContractsDepository);

							}
						}
						else {
							MkkLogger.log(MkkLevel.INFO, logPrefix + "Basarili islem icin DepoGunSayisi gelmedi, 0 olarak kayit olusturuldu.");

							serviceEcExcContractsDepository.setServiceName(MksServiceEnum.US144_ELUS_PROCESS_EC_EXCH_CONTRACTS_DEPOSITORY);

							serviceEcExcContractsDepository.put(AMOUNT, VERA_ADET_ZERO);
							serviceEcExcContractsDepository.put(DEPOSITORY_COUNT, VERA_DEPO_GUN_SAYISI_ZERO);
							serviceEcExcContractsDepository.put(US_ORDER_INDEX, PARAM_US_ORDER_INDEX);
							ServiceExecuter.execute(serviceEcExcContractsDepository);
						}

						MkkLogger.log(MkkLevel.INFO, logPrefix.concat("islemler bitti."));
					}
					else
						MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Depository tablosunda kayit mevcut, tekrar eklenmedi"));
				}
				else
					MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Sartli Virmana konu, herhangi bir islem yapilmadi"));
			}
			// Hata alan kayitlar
			else {
				logPrefix = "generateTubasFileContent (Hatali kayitlar) : tbOrderSeqNo[ " + tbOrderSeqNo + " ], ecExchangeContractOid[ " + exchangeContract.getObjid() + " ] >> ";

				if (!USUtil.isContractDepositoryInfoExists(commercialExchangeName, tbOrderSeqNo, true)) {

					serviceEcExcContractsDepository.setServiceName(MksServiceEnum.US144_ELUS_PROCESS_EC_EXCH_CONTRACTS_DEPOSITORY);
					serviceEcExcContractsDepository.put(AMOUNT, VERA_ADET_ZERO);
					serviceEcExcContractsDepository.put(DEPOSITORY_COUNT, VERA_DEPO_GUN_SAYISI_ZERO);
					serviceEcExcContractsDepository.put(US_ORDER_INDEX, PARAM_US_ORDER_INDEX);
					ServiceExecuter.execute(serviceEcExcContractsDepository);

					MkkLogger.log(MkkLevel.INFO, logPrefix + "hatali islem icin kayit olusturuldu.");
				}
				else
					MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Depository tablosunda kayit mevcut, tekrar eklenmedi"));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@MksService(serviceName = MksServiceEnum.US144_ELUS_GET_DEPOSITORY_DAY_COUNT)
	public SP getDepositoryDayCount(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			boolean isRunFromVera = CacheUtil.getGeneralParamValue(GENERAL_PARAM_US_DEPO_LOOK_VERA_OR_MKS, "0").equals("0");

			int index = 0;
			String amount;
			String depositoryCount;
			String instOid = spIn.getAsString(PARAM_KEY_MKK_INST_OID);
			String opDateStr = spIn.existsAndNotBlank(PARAM_KEY_OP_DATE) ? spIn.getAsString(PARAM_KEY_OP_DATE) : new MKKDateTime(true).toDateString();
			String logPrefix = "getDepositoryDayCount instOid[ " + instOid + " ], isRunFromVera [ " + isRunFromVera + " ] >> ";

			if (isRunFromVera) {
				Connection connection = null;
				PreparedStatement statement = null;
				ResultSet resultSet = null;

				try {
					connection = JdbcUtil.getConnection(VERADS);

					statement = connection.prepareStatement("SELECT NVL(AMOUNT,0), (? - TARIH) FROM MKS_KONTROL.ELUS_01 A WHERE DATE_OID = ? AND INST_OID = ?");
					statement.setDate(1, new Date(new MKKDateTime(opDateStr).getTimeInMillies()));
					statement.setString(2, opDateStr);
					statement.setString(3, instOid);

					resultSet = statement.executeQuery();

					while (resultSet.next()) {
						amount = resultSet.getString(1);
						depositoryCount = resultSet.getString(2);

						spOut.put(PARAM_KEY_DAY_COUNT_LIST, index, PARAM_KEY_AMOUNT, amount);
						spOut.put(PARAM_KEY_DAY_COUNT_LIST, index, PARAM_KEY_DEPO_DAY_COUNT, depositoryCount);

						MkkLogger.log(MkkLevel.INFO, logPrefix + index + ". kayit icin Amount: " + amount + ", depositoryCount: " + depositoryCount);
						index++;
					}
				}
				finally {
					JdbcUtil.closeAll(connection, statement, resultSet);
				}
			}
			else {
				return USUtil.getMKSDepoDayCount(opDateStr, instOid, TICARET_BORSASI_BLOKAJ_ALT_HESABI);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.US144_ELUS_GENERATE_TUBAS_RESPONSE_FILE)
	public SP generateResponseFile(SP spIn) throws KSPException {
		java.util.Date opDate = spIn.existsAndNotBlank(KSPParameterConstants.PARAM_KEY_DATE) ? new MKKDateTime(spIn.getAsString(KSPParameterConstants.PARAM_KEY_DATE)).getTime()
		        : new MKKDateTime(true).getTime();

		// key = fileName, value = fileContent
		Map<String, String> fileContentMap = getResponseFileContent(opDate);

		// FTP'ye yaziliyor.
		if (fileContentMap == null)
			MkkLogger.log(MkkLevel.INFO, "generateResponseFile >> Dosya icerigi bos oldugu icin FTP ye yazilmadi.");
		else {
			spIn.put(JOB_QUERY_SIZE, 1);

			Entry<String, String> entrySet = fileContentMap.entrySet().iterator().next();
			String fileName = entrySet.getKey();

			MkkLogger.log(MkkLevel.INFO, PARAM_GENERATE_RESPONSE_FILE + FtpParams.FTP_HOST_ELUS_UIB_MKK.toString() + PARAM_DEPO_ELUS_FILE_NAME + fileName + " ] Ftp'ye yaziliyor...");

			FileUtil.writeTextToFile(fileName, entrySet.getValue(), null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_ELUS_UIB_MKK, fileName);

			MkkLogger.log(MkkLevel.INFO, PARAM_GENERATE_RESPONSE_FILE + FtpParams.FTP_HOST_ELUS_UIB_MKK.toString() + PARAM_DEPO_ELUS_FILE_NAME + fileName + " ] Ftp'ye yazildi ");
		}

		return new SP();
	}

	private int getVersionNumber(String depoElusFileName) {
		return Integer.parseInt(depoElusFileName.substring(depoElusFileName.lastIndexOf('_') + 1, (depoElusFileName.length() - 4)));
	}

	private String getMbrAccNo(String objid) throws KSPException {
		try {
			SP accountSP = new SP();
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountSP.put(OID, objid);
			return ServiceExecuter.execute(accountSP).getAsStringNotFound(ACC_NO);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	@MksService(serviceName = MksServiceEnum.US144_ELUS_PROCESS_EC_EXCH_CONTRACTS_DEPOSITORY)
	public SP createEcExchangeContractsDepository(SP spIn) throws KSPException {
		SP spOut = new SP();
		String amount = "";
		String tbOrderSeqNo = "";
		String commercialExchangeName = "";

		try {
			Session session = HibernateUtil.getSession();

			String depositoryCount = spIn.getAsStringNotFound(DEPOSITORY_COUNT);
			String veraQueueNumber = spIn.getAsStringNotFound(US_ORDER_INDEX);
			String fileName = spIn.getAsStringNotFound(FILE_NAME);
			String instOid = spIn.getAsStringNotFound(INST_OID);
			String sdrCsdAccIdOid = spIn.getAsStringNotFound(SDR_CSD_ACC_ID_OID);
			String settlementDate = spIn.getAsStringNotFound(SETTLEMENT_DATE);
			String errorDesc = spIn.getAsStringNotFound(US144_ERROR_DESC);
			String sdrMbrIdOid = spIn.getAsStringNotFound(SDR_MBR_ID_OID);

			amount = spIn.getAsStringNotFound(AMOUNT);
			commercialExchangeName = spIn.getAsStringNotFound(COMMERCIAL_EXCHANGE_NAME);
			tbOrderSeqNo = spIn.getAsStringNotFound(TB_ORDER_SEQ_NO);

			String mbrAccNo = StringUtils.isNotBlank(sdrCsdAccIdOid) ? getMbrAccNo(sdrCsdAccIdOid) : "";
			String mbrId = StringUtils.isNotBlank(sdrMbrIdOid) ? CacheHelper.getCacheByOid(sdrMbrIdOid, Member.class).getMbrId() : "";

			StringBuilder fileRowStr = new StringBuilder();
			fileRowStr.append(commercialExchangeName);
			fileRowStr.append(",");
			fileRowStr.append(tbOrderSeqNo);
			fileRowStr.append(",");
			fileRowStr.append(settlementDate);
			fileRowStr.append(",");
			fileRowStr.append(mbrId);
			fileRowStr.append(",");
			fileRowStr.append(mbrAccNo);
			fileRowStr.append(",");
			fileRowStr.append(veraQueueNumber);
			fileRowStr.append(",");
			fileRowStr.append(depositoryCount);
			fileRowStr.append(",");
			fileRowStr.append(amount);
			fileRowStr.append(",");
			fileRowStr.append(errorDesc == null ? "" : errorDesc);

			// ECExchangeContractsDepository de kayit olustur
			ECExchangeContractsDepository depository = new ECExchangeContractsDepository();
			depository.setAmount(new BigDecimal(amount));
			depository.setCommercialExchangeName(commercialExchangeName);
			depository.setDepositoryCount(new BigDecimal(depositoryCount));
			depository.setOrderSeqNo(veraQueueNumber);
			depository.setTbOrderSeqNo(tbOrderSeqNo);
			depository.setFileDate(settlementDate);
			depository.setFileName(fileName);
			depository.setFileRow(fileRowStr.toString());
			session.save(depository);
			session.flush();
			MkkLogger.log(MkkLevel.INFO, "US44 >> ECExchangeContractsDepository tablosuna insert edildi -- Amount: " + amount + " commercialExchangeName: " + commercialExchangeName
			        + " depositoryCount: " + depositoryCount + " TbOrderSeqNo : " + tbOrderSeqNo + " InstOid : " + instOid);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			MkkLogger.log(MkkLevel.WARN, "US44 >> ECExchangeContractsDepository kaydi yaratilirken hata aldi -- Amount: " + amount + " commercialExchangeName: " + commercialExchangeName
			        + " TbOrderSeqNo : " + tbOrderSeqNo, e);
		}
		return spOut;
	}

	@SuppressWarnings({ "unchecked", "deprecation" })
	private Map<String, String> getResponseFileContent(java.util.Date opDate) throws KSPException {
		Map<String, String> resultMap = null;
		Iterator<Object[]> iterator = null;
		StringBuilder fileContentBuilder = new StringBuilder();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select d.fileName, d.fileRow from ECExchangeContractsDepository d ");
			queryBuilder.append(" where fileDate = :fileDate");
			queryBuilder.append("   and fileCreated = '0'");
			queryBuilder.append("   and fileRow is not null");
			queryBuilder.append(" order by tbOrderSeqNo");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_FILE_DATE, opDate);
			iterator = query.iterate();

			String fileName = "";
			Object[] resultList;
			int recordCount = 0;
			while (iterator.hasNext()) {
				resultList = iterator.next();
				fileName = (String)resultList[0];
				fileContentBuilder.append((String) resultList[1]).append("\r\n");
				recordCount++;
			}

			if (recordCount > 0) {
				resultMap = new HashMap<>();
				resultMap.put(fileName, fileContentBuilder.toString());

				StringBuilder updateBuilder = new StringBuilder();
				updateBuilder.append("update ECExchangeContractsDepository");
				updateBuilder.append("   set fileCreated = '1'");
				updateBuilder.append(" where fileDate = :fileDate");
				updateBuilder.append("   and fileCreated = '0'");
				updateBuilder.append("   and fileRow is not null");

				Query<ECExchangeContractsDepository> updateQuery = session.createQuery(updateBuilder.toString());
				updateQuery.setDate(QUERY_PARAM_FILE_DATE, opDate);
				int updatedRecordCount = updateQuery.executeUpdate();

				if (updatedRecordCount != recordCount)
					MkkLogger.log(MkkLevel.WARN, "Dosyadaki satır sayısı ile güncellenen kayıt sayısı farklıdır! recordCount : " + recordCount + " updatedRecordCount: " + updatedRecordCount);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return resultMap;
	}
}
