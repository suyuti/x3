package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKNVKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.SEQ_UNKNOWN_REF_NO;

import java.math.BigDecimal;
import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.UnknownShare)
public class BP48CSV {

	@MksService(serviceName = MksServiceEnum.BP48_NEW_CSV)
	public SP processBP48Csv(SP spin) throws KSPException {
		CsvReader csv = CsvReader.parse(spin.getAsString("CSV"));
		try {
			spin.remove("CSV");
			// Put all message parameters
			SP serviceSP = new SP(spin);
			while (csv.readRecord()) {
				csvReadRecord(csv, serviceSP);
			}
		}
		catch (Exception ioExc) {
			ExceptionHandler.throwException(ioExc);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}

		return null;
	}

	private static void csvReadRecord(CsvReader csv, SP serviceSP) throws KSPException, DaoException {		
		HashMap<String, String> refNoMap = new HashMap<>();
		String msgOid = serviceSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
	
		try {
			// Map CSV fields to SP
			mapToSP(csv, serviceSP);

			// Validate SP before execution
			validateSP(serviceSP);

			// Set refNo according to Isin
			String isin = serviceSP.getAsString(PARAM_KEY_ISIN);
			if (!refNoMap.containsKey(isin)) {
				String seqRefNo = SequenceGenerator.getNextStringValue(SEQ_UNKNOWN_REF_NO); 							
				refNoMap.put(isin, seqRefNo);
			}

			serviceSP.put("REF_NO", refNoMap.get(isin));
			serviceSP.setServiceName(MksServiceEnum.BP48_NEW);
			ServiceExecuter.executeInNewTx(serviceSP);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			String orderIndex = Long.toString(csv.getCurrentRecord());
			if (serviceSP != null && serviceSP.existsAndNotBlank(PARAM_KEY_ORDER_INDEX))
				orderIndex = serviceSP.getAsString(PARAM_KEY_ORDER_INDEX);

			UnknownShareUtil.createCSVLog(msgOid, orderIndex, csv.getRawRecord(), e.getCode(), true);
			UnknownShareUtil.callNotificationInNewTx(serviceSP, orderIndex, e.getCode(), e.getMessage());
		}
		
	}
	
	private static void mapToSP(CsvReader csv, SP serviceSP) throws KSPException {
		try {
			serviceSP.put(PARAM_KEY_ORDER_INDEX, csv.get(0));
			serviceSP.put("MBR_ID", csv.get(1));
			serviceSP.put(PARAM_KEY_ISIN, csv.get(2));
			serviceSP.put("MIC", csv.get(3));
			serviceSP.put("STR_SERI_NO", csv.get(4));
			serviceSP.put("END_SERI_NO", csv.get(5));
			serviceSP.put("AMOUNT", csv.get(6));
			serviceSP.put("TERTIP", csv.get(7));
			serviceSP.put("TERTIP_GRUBU", csv.get(8));
			serviceSP.put("KUPUR", csv.get(9));
			serviceSP.put("HAMILINE_NAMA", csv.get(10));
			serviceSP.put("TEMETTU_KUPON_NO", csv.get(11));
			serviceSP.put("RUCHAN_KUPON_NO", csv.get(12));
			if (StringUtils.isNotBlank(csv.get(13))) {
				serviceSP.put("BOL_TCKN", true);
				serviceSP.put(PARAM_KEY_TCKNVKN, csv.get(13));
			}
			if (StringUtils.isNotBlank(csv.get(14))) {
				serviceSP.put("BOL_VKN", true);
				serviceSP.put(PARAM_KEY_TCKNVKN, csv.get(14));
			}
			serviceSP.put(PARAM_KEY_FIRST_NAME, csv.get(15));
			serviceSP.put(PARAM_KEY_LAST_NAME, csv.get(16));
			serviceSP.put(PARAM_KEY_TITLE, csv.get(17));
			serviceSP.put("DOVIZ_KUPUR", csv.get(18));
			serviceSP.put("FROM_CSV", true);
			serviceSP.put("CSV_ROW", csv.getRawRecord());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void validateSP(SP serviceSP) throws KSPException {
		if (!serviceSP.existsAndNotBlank(PARAM_KEY_TCKNVKN))
			throw new KSPException(ErrorConstants.TM956_errorCode, "TCKN ve VKN alanlarından biri dolu olmalıdır. ");

		if (serviceSP.existsAndNotBlank("BOL_TCKN")) {
			if (serviceSP.getAsString(PARAM_KEY_TCKNVKN).length() != 11)
				throw new KSPException(ErrorConstants.TM913_errorCode, "TCKN alanı nümerik ve 11 karakter uzunluğunda olmalıdır.");

			if (StringUtils.isEmpty(serviceSP.getAsString(PARAM_KEY_FIRST_NAME)) || StringUtils.isEmpty(serviceSP.getAsString(PARAM_KEY_LAST_NAME)))
				throw new KSPException(ErrorConstants.BP033_errorCode, "TCKN/YKN bilgisi ile birlikte Ad-Soyad bilgisi girilmelidir.");
		}
		else if (serviceSP.existsAndNotBlank("BOL_VKN")) {
			if (serviceSP.getAsString(PARAM_KEY_TCKNVKN).length() != 10 && serviceSP.getAsString(PARAM_KEY_TCKNVKN).length() != 11)
				throw new KSPException(ErrorConstants.HK87_errorCode, "VKN alanı nümerik ve 10 karakter uzunluğunda olmalıdır. ");

			if (StringUtils.isEmpty(serviceSP.getAsString(PARAM_KEY_TITLE)) && (StringUtils.isEmpty(serviceSP.getAsString(PARAM_KEY_FIRST_NAME)) || StringUtils.isEmpty(serviceSP.getAsString(PARAM_KEY_LAST_NAME))))
				throw new KSPException(ErrorConstants.BP034_errorCode, "VKN bilgisi ile birlikte Ad- Soyad veya Ünvan Bilgisi girilmeldir.");
		}

		String bannedIsins = CacheUtil.getGeneralParamByKeyCode("BP48_ALLOWED_ISINS", "").getKeyValue();

		String isin = serviceSP.getAsString(PARAM_KEY_ISIN);
		if (!bannedIsins.contains(isin))
			throw new KSPException(ErrorConstants.BP030_errorCode, "İlgili kıymet için YTM devir gerçekleştirilemez.");

		String isrMbrIdOid = UnknownShareUtil.getSecurityByIsinMic(isin, serviceSP.getAsString("MIC")).getAsString("ISSUER_MBR_OID");
		String isrMbrID = CacheHelper.getCacheByOid(isrMbrIdOid, Member.class).getMbrId();
		if (!StringUtils.equals(serviceSP.getAsString("MBR_ID"), isrMbrID))
			throw new KSPException(ErrorConstants.H022_errorCode, "MIC + ISIN kodu ihraçcı üye koduna ait olmalıdır. ");

		BigDecimal numberOne = BigDecimal.ONE;

		String kupurDoviz = serviceSP.getAsString("DOVIZ_KUPUR");
		BigDecimal strSeriNo = serviceSP.get("STR_SERI_NO").toBigDecimal();
		BigDecimal endSeriNo = serviceSP.get("END_SERI_NO").toBigDecimal();
		BigDecimal kupur = serviceSP.get("KUPUR").toBigDecimal();
		BigDecimal intStrEndSeriNo = (endSeriNo.subtract(strSeriNo)).add(numberOne);
		BigDecimal temp = intStrEndSeriNo.multiply(kupur);
		if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL) && temp.scale() > 4)
			throw new KSPException(ErrorConstants.TM427_errorCode, "Adet sıfırdan sonra 4 hane olmalıdır.");

		int totalCertCount = 0;

		/* Tevdiat Sertifika adedi kontrolünde kullanılacaktır. */
		intStrEndSeriNo = (endSeriNo.subtract(strSeriNo)).add(numberOne);
		totalCertCount += intStrEndSeriNo.intValue();

		int maxCertCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("BP48_CSV_TEVDIAT_SERTIFIKA_COUNT", Integer.toString(KSPConstants.DEFAULT_BP12_CSV_TEVDIAT_SERTIFIKA_COUNT)).getKeyValue());

		if (totalCertCount > maxCertCount)
			throw new KSPException(ErrorConstants.X009_errorCode, "Tevdiat sertifika adedi toplami limiti asmaktadir, tevdiat kayitlarini tekrar gönderiniz.");
	}
}