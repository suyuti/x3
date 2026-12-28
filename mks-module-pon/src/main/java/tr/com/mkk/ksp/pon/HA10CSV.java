package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;
import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * İhraç Talebi Giriş İşlemlerinin gerçekleştirildiği sınıf.
 * 
 * @author merden
 */
@Component(name = MksComponent.Pon)
public class HA10CSV {
	private static final String GP_HA10_PUBOFF_PON_TYPES_PREFIX = "HA10_PUBOFF_PON_TYPES_";

	/**
	 * PON_NEW_ENTRY_CSV HA10 new pon CSV
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_NEW_ENTRY_CSV)
	public SP processOrder_NEW_PON_CSV(SP spin) throws KSPException {
		SP outSP = new SP();
		String csvRow = null;
		CsvReader csv = null;
		try {
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");

			SP orderSP = new SP();
			HashMap controlMap = new HashMap();
			HashMap controlMap2 = new HashMap();
			String key = "";
			SP secSp = null;
			String secClassCode = "";
			while (csv.readRecord()) {
				csvRow = csv.getRawRecord();
				key = csv.get(1) + "|" + csv.get(2) + "|" + csv.get(3) + "|" + csv.get(4) + "|" + csv.get(6);
				if (controlMap.containsKey(key))
					throw new KSPException(ErrorConstants.HA106_errorCode,
							"Aynı dosya içerisinde İhraççı Üye+ISIN+MIC+Ek Tanım+İhraç Türü bilgileri aynı olan birden fazla kayıt bulunmamalıdır.");
				else {
					if (new BigDecimal(csv.get(5)).compareTo(new BigDecimal(0)) < 1)
						throw new KSPException(ErrorConstants.HA107_errorCode, "Adet 0'dan büyük olmalıdır.");

					secSp = new SP();
					secSp.put("ISIN", csv.get(2));
					secSp = secSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
					secClassCode = ServiceExecuter.execute(secSp).getAsString("SEC_CLASS_CODE");
					if (!StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, secClassCode)
							&& !StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode)
							&& !StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode))
						throw new KSPException(ErrorConstants.HA108_errorCode, "Kıymet Sınıfı OST, VDK veya Varant olmalıdır");
					controlMap.put(key, "");
				}

				// HA14 hata kontrolü
				String gpSecClasses = CacheUtil.getGeneralParamByKeyCode(PonConstants.GP_HA10_PUBOFF_SEC_CLASSES, "HS,VR,OST,VDK").getKeyValue();
				String secClassCodes[] = gpSecClasses.trim().split(",");

				String ponType = "";
				boolean codeExist = false;
				for (int s = 0; s < secClassCodes.length; s++) {
					if (StringUtils.equals(secClassCode, secClassCodes[s])) {
						ponType = CacheUtil.getGeneralParamByKeyCode(GP_HA10_PUBOFF_PON_TYPES_PREFIX + secClassCodes[s], "").getKeyValue();
						if (!StringUtils.contains(ponType, csv.get(6)) || (csv.get(6).toString()).equals("")) {
							String params[] = new String[] { "", "" };
							params[0] = secClassCode;

							if (PonConstants.PON_KAYDI_IHRAC.equals(ponType))
								params[1] = PonConstants.PON_KAYDI_IHRAC_TEXT;
							else if (PonConstants.PON_TAHSISLI_KAYDI_IHRAC.equals(ponType))
								params[1] = PonConstants.PON_TAHSISLI_KAYDI_IHRAC_TEXT;
							else if (PonConstants.PON_BIRLESME_IHRAC.equals(ponType))
								params[1] = PonConstants.PON_BIRLESME_IHRAC_TEXT;
							else if (PonConstants.PON_BOLUNME_IHRAC.equals(ponType))
								params[1] = PonConstants.PON_BOLUNME_IHRAC_TEXT;
							try {
								controlMap2.put(csv.get(0), "");
								throw new KSPException(ErrorConstants.HA14_errorCode, "Kıymet Sınıfı {0} ise İhraç Türü {1} seçilmelidir.", params);
							}
							catch (Exception e) {
								MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), csv.get(0), csvRow, e);
								MkkLogger.log(MkkLevel.WARN, null, e);
							}
						}
						codeExist = true;
					}
				}
				if (!codeExist) {
					ExceptionHandler.throwCSException("Uyarı: İşlem yapılan ISIN: " + csv.get(2) +
							" için kıymet sınıfları " + gpSecClasses + " olmalıdır!");

				}

			}

			controlMap = null;

			csv = CsvReader.parse(csvStr);
			while (csv.readRecord()) {

				csvRow = csv.getRawRecord();

				if (controlMap2.containsKey(csv.get(0)))
					continue;

				String orderIdx = csv.get(0);
				String senderIssuerMbrId = csv.get(1); // Gönderen ihraççı kurum
														// kodu
				String isin = csv.get(2); // isin
				String mic = csv.get(3); // mic
				String addDefCode = csv.get(4); // ektanım
				String transAmount = csv.get(5); // adet
				String ihracTuru = csv.get(6); // Tahsisli satış

				secSp = new SP();
				secSp.put("ISIN", isin);
				secSp = secSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				secClassCode = ServiceExecuter.execute(secSp).getAsString("SEC_CLASS_CODE");

				orderSP.put(PonConstants.PON_ISSUER_MEMBER_CODE, senderIssuerMbrId);
				orderSP.put(PonConstants.PON_MIC, mic);
				orderSP.put(PonConstants.PON_ISIN, isin);
				orderSP.put(PonConstants.PON_ADDITIONAL_DEF_CODE, addDefCode);
				orderSP.put(PonConstants.PON_OFFER_AMOUNT, transAmount);
				orderSP.put(PonConstants.PON_OP_TYPE, ihracTuru);
				orderSP.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, PonUtil.createNewReferenceNumber());
				orderSP.put(PonConstants.PON_ORDER_INDEX, orderIdx);
				orderSP.put(PonConstants.PON_PROCESS_DATE, new MKKDateTime(true).toDateString());
				orderSP.put(PonConstants.PON_BOARD_PRICE, StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)
						? PonUtil.calculateBoardPrice(new SP().put(PonConstants.PON_ISIN, isin).put(PonConstants.PON_OFFER_AMOUNT, transAmount))
								.get("KURUL_UCRETI").toString()
						: "0");
				orderSP.put(PonConstants.PON_CURR_DATE, "");
				orderSP.put("FROM_CSV", "true");
				orderSP.put("CSV_ROW", csvRow);
				orderSP.putAll(spin);

				orderSP.setServiceName(MksServiceEnum.PON_NEW_ENTRY);
				ServiceExecuter.executeInQueue(orderSP, JMSConstants.WEBLOGIC_JMS_PON_QUEUE);
				orderSP.clear();
			}

			PonUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir.", true);
		}
		catch (Exception e) {
			if (csvRow != null) {
				MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), "1", csvRow,
						new KSPException(e));
			}
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return outSP;
	}

}