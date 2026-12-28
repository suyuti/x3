package tr.com.mkk.ksp.account;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_RECORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.GrossSettlementInvestors;
import tr.com.mkk.ksp.common.HttpUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH204 implements KSPConstants {

	private static final String CAUTION_CODE_YBRUT = "YBRUT";
	private static final String GENERAL_PARAM_TH204_QUERY_URL = "TH204_QUERY_URL";
	private static final String DEFAULT_VALUE_TH204_QUERY_URL = "https://www.borsaistanbul.com/erd/yatirimci_tedbir_listesi.csv";

	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH204_PROCESS_FILE)
	public SP processFile(SP spIn) throws KSPException {
		int orderIndex = 0;
		CsvReader csvReader = null;
		InputStream csvInputStream = null;
		HttpsURLConnection urlConnection = null;
		String logPrefix = "TH204_PROCESS_FILE [ " + spIn.getAsStringNotFound(MESSAGE_PARAM_MESSAGE_OID) + " ] >> ";

		try {
			String serverURL = CacheUtil.getGeneralParamValue(GENERAL_PARAM_TH204_QUERY_URL, DEFAULT_VALUE_TH204_QUERY_URL);

			urlConnection = HttpUtil.getURLConnection(serverURL, HttpUtil.CONTENT_TYPE_CSV);
			
			SP notificationSP = new SP();
			notificationSP.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.BATCH_MSG_TYPE);
			notificationSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, "XB_TH204_BATCH_PROCESS");

			if (urlConnection != null) {
				int registryNo;
				String cautionCode = "";
				String cautionFirstDate = "";
				String cautionLastDate = "";

				csvInputStream = urlConnection.getInputStream();

				csvReader = new CsvReader(csvInputStream, ';', StandardCharsets.UTF_8);

				/**
				 * 
				 * Titles  : Adı Soyadı/Unvanı; MKK Sicil No; Uygulanan Tedbir Kodu; Uygulanan Tedbir Adı; Tedbirin İlk Tarihi; Tedbirin Son Tarihi
				 * 
				 * Example : AD SOYAD; 12345678; YBRUT; BRÜT_TAKAS; 18.06.2020; 17.12.2020
				 * 
				 */
				int index = 0;
				boolean isRecord = false;
				while (csvReader.readRecord()) {
					
					orderIndex++;

					// Ilk 2 satir header
					if (orderIndex < 3)
						continue;

					registryNo = Integer.parseInt(csvReader.get(1)); // MKK Sicil No
					cautionCode = csvReader.get(2); // Uygulanan Tedbir Kodu
					cautionFirstDate = csvReader.get(4); // Tedbirin İlk Tarihi
					cautionLastDate = csvReader.get(5); // Tedbirin Son Tarihi

					if (CAUTION_CODE_YBRUT.equals(cautionCode)) {
						boolean isNotif = processRow(registryNo, cautionFirstDate, cautionLastDate);
						if(isNotif) {
							notificationSP.put(PARAM_KEY_LIST, index, PARAM_KEY_REGISTRY_NO, registryNo);						
							isRecord = true;							
						}
					}

					index++;
				}
				
				if(!isRecord)
					notificationSP.put(PARAM_KEY_IS_RECORD, KSPConstants.HAYIR);
				else
					notificationSP.put(PARAM_KEY_IS_RECORD, KSPConstants.EVET);

				AccountUtil.callNotification(notificationSP, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", false);
				
			}
			else
				MkkLogger.log(MkkLevel.WARN, logPrefix + "Connection kurulamadı!");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + orderIndex + ". kayitta hata alindi! Hata >> " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csvReader != null)
				csvReader.close();
			
			if (csvInputStream != null)
				try {
					csvInputStream.close();
				}
				catch (IOException e) {
					MkkLogger.log(MkkLevel.ERROR, e);
				}
			
			if (urlConnection != null)
				urlConnection.disconnect();
		}

		return null;
	}

	/**
	 * 
	 * @param registryNo
	 * @param cautionFirstDate
	 * @param cautionLastDate
	 * @return
	 * @throws KSPException
	 */
	private static boolean processRow(int registryNo, String cautionFirstDate, String cautionLastDate) throws KSPException {
		boolean isNotification = false;
		try {
			Session session = HibernateUtil.getSession();

			GrossSettlementInvestors grossSettlementInvestor = getGrossSettlementInvestor(registryNo);
			Date startDate = MKKDateTimeUtil.parseDateDotFormattedString(cautionFirstDate);
			Date endDate = MKKDateTimeUtil.parseDateDotFormattedString(cautionLastDate);

			if (grossSettlementInvestor != null) {
				boolean isRecordChanged = false;
				if (startDate.compareTo(grossSettlementInvestor.getStartDate()) != 0) {
					grossSettlementInvestor.setStartDate(startDate);
					isRecordChanged = true;
				}

				if (endDate.compareTo(grossSettlementInvestor.getEndDate()) != 0) {
					grossSettlementInvestor.setEndDate(endDate);
					isRecordChanged = true;
				}

				if (isRecordChanged) {
					session.update(grossSettlementInvestor);
					isNotification = true;					
				}
				
			}
			else {
				GrossSettlementInvestors grossSettInv = new GrossSettlementInvestors();
				grossSettInv.setInvestorregistryNo(String.valueOf(registryNo));
				
				if (grossSettInv.getInvestor() == null) {
					isNotification = false;
					MkkLogger.log(MkkLevel.WARN, registryNo + " sicil numarasına karşılık yatırımcı sistemde bulunamadi !");
					return isNotification;
				}

				grossSettInv.setOpStat(ACTIVE);
				grossSettInv.setStartDate(startDate);
				grossSettInv.setEndDate(endDate);

				session.save(grossSettInv);

				isNotification = true;
			}

			session.flush();
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return isNotification;

	}

	@SuppressWarnings("unchecked")
	private static GrossSettlementInvestors getGrossSettlementInvestor(int registryNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<GrossSettlementInvestors> query = session.createQuery("select gsi from GrossSettlementInvestors gsi where opStat = 'A' and investor.registryNo = :registryNo");
			query.setMaxResults(1);
			query.setParameter("registryNo", registryNo);

			List<GrossSettlementInvestors> gsiList = query.list();
			if (!gsiList.isEmpty())
				return gsiList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}