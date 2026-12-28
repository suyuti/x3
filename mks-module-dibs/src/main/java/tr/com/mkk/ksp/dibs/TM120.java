package tr.com.mkk.ksp.dibs;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.securities.orm.SecurityPrice;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Dibs)
public class TM120 {
	private static final String CSV_EXTENSION = ".csv";

	/**
	 * <b>Servis adi: </b>TM120_ELUS_INSERT_SEC_PRICES <br>
	 * <b>Amac: </b>TM120 Elüs Fiyat Bilgilerinin Alınması <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=42271451 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spIn ...
	 * @return ...
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.TM120_ELUS_INSERT_SEC_PRICES)
	public SP process(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String tarih = (new MKKDateTime(true)).toString();
			String formattedDate = MKKDateTimeUtil.formatAsDateDot();

			List<Map<String, Object>> dataList = getMessage(tarih + "_ELUS_FIYAT" + CSV_EXTENSION);

			spIn.put(KSPConstants.JOB_QUERY_SIZE, dataList.size());

			Map<String, Object> dataMap;
			String fiyatTarihi;
			String isin;
			BigDecimal sonIslemFiyati;
			BigDecimal aOrtFiyat;
			for (int i = 0; i < dataList.size(); i++) {
				dataMap = dataList.get(i);

				fiyatTarihi = dataMap.get("FIYAT_TARIHI").toString();
				isin = dataMap.get("ISIN").toString();
				sonIslemFiyati = (BigDecimal) dataMap.get("SON_ISLEM_FIYATI");
				aOrtFiyat = (BigDecimal) dataMap.get("AORT_FIYAT");

				if (sonIslemFiyati.compareTo(new BigDecimal(0)) == 0 || aOrtFiyat.compareTo(new BigDecimal(0)) == 0)
					continue;

				SP isinSP = new SP();
				isinSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
				isinSP.put("ISIN", isin);
				isinSP.put("MIC", KSPConstants.MICS_ELUS);
				isinSP.put("USER_TYPE", spIn.getAsString("SENDER_TYPE"));
				isinSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
				isinSP.put("MSG_FUNCTION", spIn.getAsString("PURPOSE"));
				String isiMicOid = ServiceExecuter.execute(isinSP).getAsString("ISIN_MIC_OID");

				if (!formattedDate.equals(fiyatTarihi))
					throw new KSPException(ErrorConstants.YF78_errorCode, "");

				SecurityPrice secPrice = new SecurityPrice();
				secPrice.setExchPriceDate(tarih);
				secPrice.setWeightedAvgPrice(aOrtFiyat);
				secPrice.setClosingPriceS1(null);
				secPrice.setClosingPriceS2(sonIslemFiyati);
				secPrice.setIsinMicOid(isiMicOid);
				secPrice.setCurrCode(new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY).getObjid());
				secPrice.setOriginalDate(null);
				secPrice.setDailyAvgPrice(sonIslemFiyati);
				secPrice.setSourceType("5");
				session.save(secPrice);
				session.flush();
			}

			DIBSUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static List<Map<String, Object>> getMessage(String fileName) throws KSPException {
		List<Map<String, Object>> list = new ArrayList<>();
		try {
			String [] dirs = CacheUtil.getGeneralParamByKeyCode(KSPConstants.TM120_DIRECTORY_VALUE, "").getKeyValue().split(",");
			for (int i = 0; i < dirs.length; i++)
				addMessageDataMap(fileName, list, dirs[i].trim());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return list;
	}

	private static void addMessageDataMap(String fileName, List<Map<String, Object>> list, String directory) {
		File file;
		String[] data;
		Map<String, Object> dataMap;
		try {
			file = FtpUtil.getUniqueFileFromFTP(FtpParams.TM120_BATCH, fileName, directory);

			try (BufferedReader in = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));) {
				String str;
				while ((str = in.readLine()) != null) {
					data = str.split(";");
					dataMap = new HashMap<>();

					dataMap.put("FIYAT_TARIHI", data[0]);
					dataMap.put("ISIN", data[1]);
					dataMap.put("ILK_ISLEM_FIYATI", new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleStringFromTRLocale(data[2])));
					dataMap.put("SON_ISLEM_FIYATI", new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleStringFromTRLocale(data[3])));
					dataMap.put("EN_DUSUK_FIYAT", new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleStringFromTRLocale(data[4])));
					dataMap.put("EN_YUKSEK_FIYAT", new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleStringFromTRLocale(data[5])));
					dataMap.put("AORT_FIYAT", new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleStringFromTRLocale(data[6])));
					list.add(dataMap);
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, fileName + " için hata alınmıştır. Hata : " + e.getMessage());
		}
	}

}