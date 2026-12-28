/*
 * Created on 23.Oca.2004
 *
 */
package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.MbrIssueClass;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecurityPrice;
import tr.com.mkk.ksp.securities.orm.SecurityPriceLog;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM48 {

	private static void copySecPriceLogToSecPrice(SecurityPriceLog spLog) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sp from SecurityPrice sp " +
					"where sp.isinMicOid = :isinMicOid " +
					"and sp.exchPriceDate = to_date(:exchPriceDate, 'yyyymmdd') ");
			query.setParameter("isinMicOid", spLog.getIsinMicOid());
			query.setParameter("exchPriceDate", spLog.getExchPriceDate());
			List list = query.list();
			if (list.size() == 0) {
				SecurityPrice sPrice = new SecurityPrice();
				sPrice.setIsinMicOid(spLog.getIsinMicOid());
				sPrice.setExchPriceDate(spLog.getExchPriceDate());
				sPrice.setOriginalDate(spLog.getOriginalDate());
				sPrice.setCurrCode(spLog.getCurrCode());
				sPrice.setClosingPriceS1(spLog.getClosingPriceS1());
				sPrice.setClosingPriceS2(spLog.getClosingPriceS2());
				sPrice.setWeightedAvgPrice(spLog.getWeightedAvgPrice());
				sPrice.setDailyAvgPrice(spLog.getDailyAvgPrice());
				sPrice.setSourceType(KSPConstants.SEC_PRICE_SOURCE_SCREEN);
				sPrice.setRecordStatus(SecuritiesConstants.STATUS_ACTIVE);
				session.save(sPrice);
			}
			else {
				SecurityPrice sPrice = (SecurityPrice) list.get(0);
				sPrice.setIsinMicOid(spLog.getIsinMicOid());
				sPrice.setExchPriceDate(spLog.getExchPriceDate());
				sPrice.setOriginalDate(spLog.getOriginalDate());
				sPrice.setCurrCode(spLog.getCurrCode());
				sPrice.setClosingPriceS1(spLog.getClosingPriceS1());
				sPrice.setClosingPriceS2(spLog.getClosingPriceS2());
				sPrice.setWeightedAvgPrice(spLog.getWeightedAvgPrice());
				sPrice.setDailyAvgPrice(spLog.getDailyAvgPrice());
				sPrice.setSourceType(KSPConstants.SEC_PRICE_SOURCE_SCREEN);
				sPrice.setRecordStatus(SecuritiesConstants.STATUS_ACTIVE);
				session.update(sPrice);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_NEW_BATCH_PRICE)
	public SP newBatchPrice(SP spin) throws KSPException {
		Session session = null;
		Iterator iter = null;

		try {
			session = HibernateUtil.getSession();
			String securityWeightedPrice = null;
			String securityFirstSessionPrice = null;
			String dailySecurityWeightedPrice = null;

			String micKodu = spin.getAsString("MIC");
			String isinKodu = spin.getAsString("ISIN");
			String currencyCode = spin.getAsString("CURRENCY_CODE");
			MKKDateTime stockPriceDate = new MKKDateTime(spin.getAsString("STOCK_PROCE_DATE"));

			MKKDateTime oriPriceDate = null;
			if (spin.existsAndNotBlank("ORI_PRICE_DATE"))
				oriPriceDate = new MKKDateTime(spin.getAsString("ORI_PRICE_DATE"));

			if (spin.existsKey("WEIGHTED_PRICE"))
				securityWeightedPrice = spin.getAsString("WEIGHTED_PRICE");
			if (spin.existsKey("FIRST_SESSION_PRICE"))
				securityFirstSessionPrice = spin.getAsString("FIRST_SESSION_PRICE");
			if (spin.existsKey("DAILY_WEIGHTED_PRICE"))
				dailySecurityWeightedPrice = spin.getAsString("DAILY_WEIGHTED_PRICE");

			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Kıymet Transfer Giriş, Üye Kodu :Kıymet Gönderen Üye Kodu, İşlev:Giriş
			 **/
			if (!spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER).equals(KSPConstants.MKK_BATCH_USER)) {
				SP privilage = new SP();

				privilage.put("USER_CODE", spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER));
				privilage.put("MSG_TYPE", spin.getAsString(SecuritiesConstants.MESSAGE_TYPE_CODE));
				privilage.put("MSG_PURPOSE", spin.getAsString(SecuritiesConstants.MESSAGE_PURPOSE));
				privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));

				SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
			}

			/**
			 * MIC + ISIN kontrolü yapılır. input:ISIN,MIC,USER_TYPE,MSG_TYPE,MSG_FUNCTION output:ISIN_MIC_OID
			 * 
			 */

			SP param = new SP();
			param.put("ISIN", isinKodu);
			param.put("MIC", micKodu);
			param.put("USER_TYPE", spin.getAsString("USER_TYPE"));
			param.put("MSG_TYPE", spin.getAsString("MSG_TYPE"));
			param.put("MSG_FUNCTION", spin.getAsString("MSG_FUNCTION"));
			param.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);

			param = SecuritiesUtil.validateIsinMic(param);

			Currency curr = null;

			curr = new CurrencyModel().findByCurrencyCode(currencyCode);

			if (curr == null) {
				throw new KSPException(ErrorConstants.TM352_errorCode, "Doviz kodu tanımlı değil", new String[] { currencyCode });
			}
			// Fiyat Tarihi güncel tarihten küçük eşit olmalıdır
			if (MKKDateTimeUtil.isAfterDate(stockPriceDate, new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.YF09_errorCode, "Fiyat Tarihi Güncel Tarihten Küçük Eşit Olmalıdır.");

			// Orijinal Fiyat Tarihi güncel tarihten küçük olmalıdır
			if (oriPriceDate != null && MKKDateTimeUtil.isAfterDate(oriPriceDate, new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.YF10_errorCode, "Orjinal fiyat tarihi Güncel tarihten küçük eşit olmalıdır.");

			// MIC+ISIN+Borsa Fiyat Tarihi Kontrol
			String todayExistingPriceOid = SecuritiesUtil._getDefinedSecPrice("", param.getAsString("ISIN_MIC_OID"), stockPriceDate.toString());

			if (StringUtils.isNotBlank(todayExistingPriceOid) && ( !spin.existsKey("IS_BYPASS_TM75_ERROR_CODE") || (spin.existsKey("IS_BYPASS_TM75_ERROR_CODE") && StringUtils.equals(spin.getAsString("IS_BYPASS_TM75_ERROR_CODE"),KSPConstants.HAYIR)))) {
				throw new KSPException(ErrorConstants.TM75_errorCode,
						"MIC + ISIN + Borsa Fiyat Tarihine ait MENKUL KIYMET FİYAT listesinde kayıt olmamalıdır.  ");
			}

			IsinsMic isinMic = (IsinsMic) session.get(IsinsMic.class, param.getAsString("ISIN_MIC_OID"));

			// Kıymet türünün ilk karakteri F ise Yatırım fonu demektir.
			if (isinMic.getIsin().getDetClassCode().charAt(0) == 'F') {

				if (!spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER).equals(KSPConstants.MKK_BATCH_USER)) {
					// bildirim yapan üye o fonun ihraçcı üyesi olmalıdır.

					SP userSP = new SP();
					SP userOutSP = null;
					userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
					userSP.put("USER_CODE", spin.getAsString("SENDER"));

					userOutSP = ServiceExecuter.execute(userSP);

					userSP.putAll(userOutSP);

					if (!isinMic.getIsin().getMbrIdOid().equals(userSP.getAsString("MBR_ID_OID"))) {
						throw new KSPException(ErrorConstants.U028_errorCode, "Bildirimi yapan Üye Kodu  fonun ihraçcısı olmalıdır");
					}

				}

				// MIC+ISIN+Borsa Fiyat Tarihi Kontrol
				String yesterdayPriceOid = SecuritiesUtil._getDefinedSecPrice("", isinMic.getObjid(), (MKKDateTimeUtil.addDays(stockPriceDate, -1)).toString());
				BigDecimal price = spin.get("SECOND_SESSION_PRICE").toBigDecimal();
				BigDecimal yesterdayClosingPrice = StringUtils.isNotBlank(yesterdayPriceOid) ? ((SecurityPrice) session.get(SecurityPrice.class, yesterdayPriceOid)).getClosingPriceS2()
						: new BigDecimal("-1");
				BigDecimal per = price.divide(yesterdayClosingPrice, BigDecimal.ROUND_UP);
				if ((!(per.compareTo(new BigDecimal(90)) >= 0) && (per.compareTo(new BigDecimal(110)) <= 0))) {
					SecuritiesUtil.call_NOTIFICATIONInNewTx(spin, "1", ErrorConstants.TM374_errorCode,
							"Bir önceki fiyat ile girilen fiyat arasında %10'dan büyük fark var. Fiyat kaydedilmiştir. Bilgilerinizi kontrol ediniz.");
				}

			}

			SecurityPrice securityPrice = new SecurityPrice();

			SP secTypeSP = SecuritiesUtil.getSecType(new SP().put("SEC_CODE", isinMic.getIsin().getDetClassCode()));

			if (securityFirstSessionPrice != null)
				securityPrice.setClosingPriceS1(new BigDecimal(securityFirstSessionPrice)
						.multiply(secTypeSP.existsAndNotBlank("SEC_TYPE_PRICE_FACTOR") ? secTypeSP.get("SEC_TYPE_PRICE_FACTOR").toBigDecimal() : BigDecimal.valueOf(1)));

			if (spin.existsKey("SECOND_SESSION_PRICE")) {
				securityPrice.setClosingPriceS2(spin.get("SECOND_SESSION_PRICE").toBigDecimal()
						.multiply(secTypeSP.existsAndNotBlank("SEC_TYPE_PRICE_FACTOR") ? secTypeSP.get("SEC_TYPE_PRICE_FACTOR").toBigDecimal() : BigDecimal.valueOf(1)));
			}

			if (securityWeightedPrice != null && !securityWeightedPrice.equals(""))
				securityPrice.setWeightedAvgPrice(new BigDecimal(securityWeightedPrice)
						.multiply(secTypeSP.existsAndNotBlank("SEC_TYPE_PRICE_FACTOR") ? secTypeSP.get("SEC_TYPE_PRICE_FACTOR").toBigDecimal() : BigDecimal.valueOf(1)));

			if (dailySecurityWeightedPrice != null && !dailySecurityWeightedPrice.equals(""))
				securityPrice.setDailyAvgPrice(new BigDecimal(dailySecurityWeightedPrice)
						.multiply(secTypeSP.existsAndNotBlank("SEC_TYPE_PRICE_FACTOR") ? secTypeSP.get("SEC_TYPE_PRICE_FACTOR").toBigDecimal() : BigDecimal.valueOf(1)));

			if (oriPriceDate != null)
				securityPrice.setOriginalDate(oriPriceDate.toString());

			securityPrice.setIsinMicOid(isinMic.getObjid());
			securityPrice.setCurrCode(curr.getObjid());
			securityPrice.setExchPriceDate(stockPriceDate.toString());
			securityPrice.setSourceType(KSPConstants.SEC_PRICE_SOURCE_SCREEN);
			session.save(securityPrice);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_BATCH_PRICE)
	public SP updateBatchPrice(SP spin) throws KSPException {

		Session session = null;
		List listPrice = null;
		Query<?> query = null;

		try {

			session = HibernateUtil.getSession();
			String securityWeightedPrice = null;
			String securitySecondSessionPrice = null;
			String dailySecurityWeightedPrice = null;
			IsinsMic isinMic = null;

			String stockPriceDate = spin.getAsString("STOCK_PROCE_DATE");
			String mic = spin.getAsString("MIC");

			if (spin.existsKey("WEIGHTED_PRICE"))
				securityWeightedPrice = spin.getAsString("WEIGHTED_PRICE");
			if (spin.existsKey("SECOND_SESSION_PRICE"))
				securitySecondSessionPrice = spin.getAsString("SECOND_SESSION_PRICE");
			if (spin.existsKey("DAILY_WEIGHTED_PRICE"))
				dailySecurityWeightedPrice = spin.getAsString("DAILY_WEIGHTED_PRICE");

			MKKDateTime oriPriceDate = null;
			if (spin.existsAndNotBlank("ORI_PRICE_DATE"))
				oriPriceDate = new MKKDateTime(spin.getAsString("ORI_PRICE_DATE"));

			// Orijinal Fiyat Tarihi güncel tarihten küçük olmalıdır // hata
			// kodu gerekli bunun icin yeni bir tane
			if (oriPriceDate != null && MKKDateTimeUtil.isAfterDate(oriPriceDate, new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.YF10_errorCode, "Orjinal fiyat tarihi Güncel tarihten küçük eşit olmalıdır.");

			SP param = new SP();
			param.put("ISIN", spin.getAsString("ISIN"));
			param.put("MIC", mic);
			param.put("USER_TYPE", spin.getAsString("USER_TYPE"));
			param.put("MSG_TYPE", spin.getAsString("MSG_TYPE"));
			param.put("MSG_FUNCTION", spin.getAsString("MSG_FUNCTION"));
			param.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);

			param = SecuritiesUtil.validateIsinMic(param);

			isinMic = (IsinsMic) session.get(IsinsMic.class, param.getAsString("ISIN_MIC_OID"));

			query = session.createQuery(
					"select sp from SecurityPrice as sp where sp.exchPriceDate=to_date(:stokPriceDate,'YYYYMMDD') and sp.isinMicOid=:isinMicOid");
			query.setParameter("stokPriceDate", stockPriceDate);
			query.setParameter("isinMicOid", isinMic.getObjid());
			listPrice = query.list();

			SecurityPrice securityPrice = (SecurityPrice) listPrice.get(0);
			
			MkkLogger.log(MkkLevel.INFO, "TM49BATCH [ " + isinMic.getObjid() + " ] >> [ " + stockPriceDate + " ] >> [ " + securityPrice.getObjid() + " ]");

			if (oriPriceDate != null)
				securityPrice.setOriginalDate(oriPriceDate.toString());
			else
				securityPrice.setOriginalDate(null);

			SP secTypeSP = SecuritiesUtil.getSecType(new SP().put("SEC_CODE", isinMic.getIsin().getDetClassCode()));

			MkkLogger.log(MkkLevel.INFO,
					"TM49BATCH [ " + isinMic.getObjid() + " ] >> [ " + stockPriceDate + " ] >> [ " + securityPrice.getObjid() + " ]" + " >> [ " + isinMic.getIsin().getDetClassCode() + " ]" + " >> ["
							+ securitySecondSessionPrice + " ] >> [ " + securityWeightedPrice + " ]" + "[ " + dailySecurityWeightedPrice + "]");

			if (StringUtils.isNotBlank(securitySecondSessionPrice))
				securityPrice.setClosingPriceS2(new BigDecimal(securitySecondSessionPrice)
						.multiply(secTypeSP.existsAndNotBlank("SEC_TYPE_PRICE_FACTOR") ? secTypeSP.get("SEC_TYPE_PRICE_FACTOR").toBigDecimal() : BigDecimal.valueOf(1)));

			if (StringUtils.isNotBlank(securityWeightedPrice))
				securityPrice.setWeightedAvgPrice(new BigDecimal(securityWeightedPrice)
						.multiply(secTypeSP.existsAndNotBlank("SEC_TYPE_PRICE_FACTOR") ? secTypeSP.get("SEC_TYPE_PRICE_FACTOR").toBigDecimal() : BigDecimal.valueOf(1)));

			if (StringUtils.isNotBlank(dailySecurityWeightedPrice))
				securityPrice.setDailyAvgPrice(new BigDecimal(dailySecurityWeightedPrice)
						.multiply(secTypeSP.existsAndNotBlank("SEC_TYPE_PRICE_FACTOR") ? secTypeSP.get("SEC_TYPE_PRICE_FACTOR").toBigDecimal() : BigDecimal.valueOf(1)));

			securityPrice.setSourceType(KSPConstants.SEC_PRICE_SOURCE_SCREEN);
			session.saveOrUpdate(securityPrice);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_NEW_PRICE)
	public SP newPrice(SP spin) throws KSPException {

		String messageIdOid = "";
		String messageSeqNo = "";
		try {
			Session session = HibernateUtil.getSession();
			String securityWeightedPrice = null;
			String securityFirstSessionPrice = null;
			String securityDailyAvgPrice = null;

			String micKodu = spin.getAsString("MIC");
			String isinKodu = spin.getAsString("ISIN");
			String currencyCode = spin.getAsString("CURRENCY_CODE");

			if (spin.existsKey("CSV_ROW")) {
				messageIdOid = spin.getAsString("MESSAGE_OID");
				messageSeqNo = spin.getAsString("MSQ_SEQ_NO");
			}
			
			/**
			 * MIC + ISIN kontrolü yapılır. input:ISIN,MIC,USER_TYPE,MSG_TYPE,MSG_FUNCTION output:ISIN_MIC_OID
			 * 
			 */
			SP param = new SP();
			param.put("ISIN", isinKodu);
			param.put("MIC", micKodu);
			param.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			param.put("MSG_TYPE", spin.getAsString("TYPE"));
			param.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			param.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			param = SecuritiesUtil.validateIsinMic(param);
			
			IsinsMic isinMic = session.get(IsinsMic.class, param.getAsString("ISIN_MIC_OID"));

			MKKDateTime stockPriceDate = new MKKDateTime(spin.getAsString("STOCK_PROCE_DATE"));
			if (spin.existsKey("CSV_ROW") && !spin.getAsString("SENDER_MEMBER").equals(KSPConstants.MKK_CODE)) {

				String mbrIdOid = new MemberModel().findByMbrId(spin.getAsString("SENDER_MEMBER")).getObjid();

				MbrIssueClass mbrIssueClass = SecuritiesUtil.getMbrIssueClass(mbrIdOid);

				if (mbrIssueClass == null)
					throw new KSPException(ErrorConstants.T011_errorCode, "İşlem yapan üyenin ihraç türü Yabancı Yatırım Fonu Temsilcisi olmaıldır");

				if (!isinMic.getIsin().getDetClassCode().equals(SecuritiesConstants.DET_CLASS_CODE_YYF))
					throw new KSPException(ErrorConstants.T012_errorCode, "Fiyat bilgisi girilen kıymetin türü F51-Yabancı Yatırım Fonu olmalıdır.");

				if (!isinMic.getIsin().getMbrIdOid().equals(mbrIdOid))
					throw new KSPException(ErrorConstants.T014_errorCode, "İşlemi gerçekleştiren üye, fiyat bilgisi girilen Yabancı Yatırım Fonu'nun temsilcisi olmalıdır.");
			}

			MKKDateTime oriPriceDate = null;
			if (spin.existsAndNotBlank("ORI_PRICE_DATE"))
				oriPriceDate = new MKKDateTime(spin.getAsString("ORI_PRICE_DATE"));

			if (spin.existsKey("WEIGHTED_PRICE"))
				securityWeightedPrice = spin.getAsString("WEIGHTED_PRICE");
			if (spin.existsKey("FIRST_SESSION_PRICE"))
				securityFirstSessionPrice = spin.getAsString("FIRST_SESSION_PRICE");
			if (spin.existsKey("DAILY_AVG_PRICE"))
				securityDailyAvgPrice = spin.getAsString("DAILY_AVG_PRICE");

			/**
			 * // İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir.
			 * Hata kodu = "MY04” Mesaj Kodu : Kıymet Transfer Giriş, Üye Kodu :Kıymet Gönderen Üye Kodu, İşlev:Giriş
			 **/
			if (!spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER).equals(KSPConstants.MKK_BATCH_USER)) {
				SP privilage = new SP();

				privilage.put("USER_CODE", spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER));
				privilage.put("MSG_TYPE", spin.getAsString(SecuritiesConstants.MESSAGE_TYPE_CODE));
				privilage.put("MSG_PURPOSE", spin.getAsString(SecuritiesConstants.MESSAGE_PURPOSE));
				privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));

				SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
			}

			Currency curr = null;

			curr = new CurrencyModel().findByCurrencyCode(currencyCode);

			if (curr == null)
				throw new KSPException(ErrorConstants.TM352_errorCode, "Doviz kodu tanımlı değil", new String[] { currencyCode });

			// Fiyat Tarihi güncel tarihten küçük eşit olmalıdır
			if (MKKDateTimeUtil.isAfterDate(stockPriceDate, new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.YF09_errorCode, "Fiyat Tarihi Güncel Tarihten Küçük Eşit Olmalıdır.");

			// Orijinal Fiyat Tarihi güncel tarihten küçük eşit olmalıdır
			if (oriPriceDate != null && MKKDateTimeUtil.isAfterDate(oriPriceDate, new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.YF10_errorCode, "Orjinal fiyat tarihi Güncel tarihten küçük eşit olmalıdır.");

			// MIC+ISIN+Borsa Fiyat Tarihi Kontrol
			String todayExistingPriceOid = SecuritiesUtil._getDefinedSecPrice("", param.getAsString("ISIN_MIC_OID"), stockPriceDate.toString());

			if (StringUtils.isNotBlank(todayExistingPriceOid)  && ( !spin.existsKey("IS_BYPASS_TM75_ERROR_CODE") || (spin.existsKey("IS_BYPASS_TM75_ERROR_CODE") && StringUtils.equals(spin.getAsString("IS_BYPASS_TM75_ERROR_CODE"),KSPConstants.HAYIR))))
				throw new KSPException(ErrorConstants.TM75_errorCode,
						"MIC + ISIN + Borsa Fiyat Tarihine ait MENKUL KIYMET FİYAT listesinde kayıt olmamalıdır.  ");

			if (isinMic.getGroupCode().equals(KSPConstants.TAKAS_GRUP_KODU_IMTIYAZ))
				throw new KSPException(ErrorConstants.TM30_errorCode, "TM30");

			if (!isinMic.getIsin().getDetClassCode().equals(SecuritiesConstants.DET_CLASS_CODE_YYF)) {
				// Kıymet türünün ilk karakteri F ise Yatırım fonu demektir.
				if (isinMic.getIsin().getDetClassCode().charAt(0) == 'F') {
					// bildirim yapan üye o fonun ihraçcı üyesi olmalıdır.
					SP userSP = new SP();
					userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
					userSP.put("USER_CODE", spin.getAsString("SENDER"));
					userSP = ServiceExecuter.execute(userSP);

					if (!isinMic.getIsin().getMbrIdOid().equals(userSP.getAsString("MBR_ID_OID")) && !spin.existsKey("MSG_FROM")) {
						throw new KSPException(ErrorConstants.U028_errorCode, "Bildirimi yapan Üye Kodu  fonun ihraçcısı olmalıdır");
					}

					// MIC+ISIN+Borsa Fiyat Tarihi Kontrol
					// SecurityPrice
					// yesterdayPrice=SecuritiesUtil._getTodaySecondSessionSecurityPrice(isinMic.getObjid(),(stockPriceDate.add(-1)).toString());
					// BigDecimal
					// price=spin.get("SECOND_SESSION_PRICE").toBigDecimal();
					// BigDecimal
					// per=price.divide(yesterdayPrice.getClosingPriceS2(),BigDecimal.ROUND_UP);
					// if( (!(per.compareTo(new BigDecimal(90))>=0) &
					// (per.compareTo(new BigDecimal(110))<=0)))
					// {
					// UsufructMyInternal.call_NOTIFICATION(spin,"1",ErrorConstants.TM374_errorCode,"Bir
					// önceki fiyat ile girilen fiyat arasında %10'dan büyük fark
					// var. Fiyat kaydedilmiştir. Bilgilerinizi kontrol ediniz.");
					// }
				}
			}
			SecurityPriceLog sPLogDef = SecuritiesUtil._getDefinedSecPriceLogByIsinMicOidExchPriceDate(isinMic.getObjid(), stockPriceDate.toString());
			if (sPLogDef != null && !sPLogDef.getOpStat().equals(SecuritiesConstants.STAT_ONAY_SILME) &&
					!sPLogDef.getOpStat().equals(SecuritiesConstants.STAT_GIRIS_IPTAL)) {
				throw new KSPException(ErrorConstants.TM647_errorCode,
						"Kıymete ait MENKUL KIYMET FİYAT LOG listesinde durumu OS veya IG olmayan aktif kayıt olmamalıdır.");
			}
			if (sPLogDef != null) {
				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(sPLogDef);
					session.refresh(sPLogDef);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				sPLogDef.setRecStat(SecuritiesConstants.REC_STAT_PASIF);
				session.update(sPLogDef);
			}
			SecurityPriceLog spLog = new SecurityPriceLog();
			spLog.setIsinMicOid(isinMic.getObjid());
			spLog.setExchPriceDate(stockPriceDate.toString());
			if (securityFirstSessionPrice != null)
				spLog.setClosingPriceS1(new BigDecimal(securityFirstSessionPrice));
			spLog.setClosingPriceS2(spin.get("SECOND_SESSION_PRICE").toBigDecimal());
			spLog.setCurrCode(curr.getObjid());
			spLog.setExchPriceDate(stockPriceDate.toString());
			if (oriPriceDate != null)
				spLog.setOriginalDate(oriPriceDate.toString());
			spLog.setIsinMicOid(isinMic.getObjid());
			if (securityWeightedPrice != null)
				spLog.setWeightedAvgPrice(new BigDecimal(securityWeightedPrice));
			if (securityDailyAvgPrice != null)
				spLog.setDailyAvgPrice(new BigDecimal(securityDailyAvgPrice));

			spLog.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
			spLog.setOpStat(SecuritiesConstants.STAT_GIRIS);
			spLog.setRecStat(SecuritiesConstants.REC_STAT_AKTIF);
			if (spin.existsKey("CSV_ROW"))
				spLog.setPurpose("TM48_CSV");
			else
				spLog.setPurpose("TM48_EKRAN");
			spLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(spLog);
			session.flush();

			if (spin.existsKey("CSV_ROW"))
				MessageDetailUtil.createMessageDetailWithNewTrx(messageIdOid, messageSeqNo, spin.getAsString("CSV_ROW"), null);

			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured !!", e);
			if (spin.existsKey("CSV_ROW")) {
				MessageDetailUtil.createMessageDetailWithNewTrx(messageIdOid, messageSeqNo, spin.getAsString("CSV_ROW"), e);
				SecuritiesUtil.call_NOTIFICATION(spin, messageSeqNo, new KSPException(e).getCode(), e.getMessage());
			}
			else
				ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_DELETE_PRICE <br>
	 * <b>Amac: </b>Kıymet Fiyat Silme işlemi gerçekleştirilir <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımlamaları->Menkul Kıymet Fiyatlarının Alınması <br>
	 * <b>Input: </b>MIC, ISIN, CURRENCY_CODE, STOCK_PROCE_DATE, WEIGHTED_PRICE, FIRST_SESSION_PRICE, SECOND_SESSION_PRICE SENDER, ORDER_INDEX, SENDER, TYPE, PURPOSE, SENDER_MEMBER <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_DELETE_PRICE)
	public SP deletePrice(SP spin) throws KSPException {

		Session session = null;
		Iterator iter = null;

		try {

			session = HibernateUtil.getSession();
			String sPriceOid = SecuritiesUtil._getDefinedSecPrice(spin.getAsString("SP_OBJID"), "", "");
			if (StringUtils.isBlank(sPriceOid)) {
				throw new KSPException(ErrorConstants.TM372_errorCode,
						"MIC + ISIN + Borsa Fiyat Tarihine ait MENKUL KIYMET FİYAT listesinde kayıt olmalıdır ");
			}
			else {
				Isin isin = new Isin();
				IsinsMic isinMic = new IsinsMic();
				boolean errTM75 = false;
				SecurityPrice sPrice = (SecurityPrice) session.get(SecurityPrice.class, sPriceOid);

				Query<?> query = session.createQuery("select im from IsinsMic as im where im.objid = :isinMicOid");
				query.setParameter("isinMicOid", sPrice.getIsinMicOid());
				iter = query.iterate();
				if (iter.hasNext())
					isinMic = (IsinsMic) iter.next();
				else
					errTM75 = true;

				query = session.createQuery("select mic from Mic as mic where mic.mic=:micKodu");
				query.setParameter("micKodu", isinMic.getMic().getMic());
				iter = query.iterate();
				if (iter.hasNext()) {
				}
				else
					errTM75 = true;

				query = session.createQuery("select isin from Isin as isin where isin.isin=:isinKodu");
				query.setParameter("isinKodu", isinMic.getIsin().getIsin());
				iter = query.iterate();
				if (iter.hasNext())
					isin = (Isin) iter.next();
				else
					errTM75 = true;

				if (errTM75) {
					throw new KSPException(ErrorConstants.H001_errorCode, " ");
				}

				if (!spin.existsKey("MSG_FROM")) {
					// bildirim yapan üye o fonun ihraçcı üyesi olmalıdır.
					if (isin.getDetClassCode().charAt(0) == 'F') {
						String userCode = spin.getAsString("SENDER");
						SP userSP = new SP();
						userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
						userSP.put("USER_CODE", userCode);

						userSP = ServiceExecuter.execute(userSP);
						if (!isin.getMbrIdOid().equals(userSP.getAsString("MBR_ID_OID"))) {
							throw new KSPException(ErrorConstants.U028_errorCode, "Bildirimi yapan Üye Kodu  fonun ihraçcısı olmalıdır");
						}
					}
				}
				String stockPriceDate = sPrice.getExchPriceDate();

				if (!stockPriceDate.equals((new MKKDateTime(true)).toString())) {
					throw new KSPException(ErrorConstants.T028_errorCode, "Fiyat tarihi güncel tarihe eşit olmalıdır");
				}

				SecurityPriceLog sPLogDef = SecuritiesUtil._getDefinedSecPriceLogByIsinMicOidExchPriceDate(isinMic.getObjid(),
						stockPriceDate.toString());
				if (sPLogDef != null && !sPLogDef.getOpStat().equals(SecuritiesConstants.STAT_ONAY)
						&& !sPLogDef.getOpStat().equals(SecuritiesConstants.STAT_IPTAL))
					throw new KSPException(ErrorConstants.TM646_errorCode,
							"Kıymete ait MENKUL KIYMET FİYAT LOG listesinde durumu ON veya IP olmayan aktif kayıt olmamalıdır.");

				if (sPLogDef != null) {
					// Update edilecek kayıt, birbirini ezme durumunu engellemek
					// için kilitlenir.
					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(sPLogDef);
						session.refresh(sPLogDef);
					}
					catch (HibernateException e) {
						throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
					}

					sPLogDef.setRecStat(SecuritiesConstants.REC_STAT_PASIF);
					session.update(sPLogDef);
				}

				SecurityPriceLog spLog = new SecurityPriceLog();
				spLog.setIsinMicOid(sPrice.getIsinMicOid());
				spLog.setExchPriceDate(sPrice.getExchPriceDate());
				spLog.setOriginalDate(sPrice.getOriginalDate());
				spLog.setCurrCode(sPrice.getCurrCode());
				spLog.setClosingPriceS1(sPrice.getClosingPriceS1());
				spLog.setClosingPriceS2(sPrice.getClosingPriceS2());
				spLog.setWeightedAvgPrice(sPrice.getWeightedAvgPrice());
				spLog.setDailyAvgPrice(sPrice.getDailyAvgPrice());

				spLog.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				spLog.setOpStat(SecuritiesConstants.STAT_SILME);
				spLog.setRecStat(SecuritiesConstants.REC_STAT_AKTIF);
				spLog.setPurpose(spin.existsKey("MSG_FROM") ? "TM48_EKRAN" : "TM49_BATCH");
				spLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(spLog);
				session.flush();
			}
			SecuritiesUtil.call_NOTIFICATION(spin, spin.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_UPDATE_PRICE <br>
	 * <b>Amac: </b>Kıymet Fiyat Güncelleme işlemi gerçekleştirilir <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımlamaları->Menkul Kıymet Fiyatlarının Alınması <br>
	 * <b>Input: </b>MIC, ISIN, CURRENCY_CODE, STOCK_PROCE_DATE, WEIGHTED_PRICE, FIRST_SESSION_PRICE, SECOND_SESSION_PRICE SENDER, ORDER_INDEX, SENDER, TYPE, PURPOSE, SENDER_MEMBER <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_PRICE)
	public SP updatePrice(SP spin) throws KSPException {

		Session session = null;
		Iterator iter = null;

		try {
			session = HibernateUtil.getSession();
			String securityWeightedPrice = "", securitySecondSessionPrice = "", securityDailyAvgPrice = "", currencyCode = "";
			if (spin.existsKey("WEIGHTED_PRICE"))
				securityWeightedPrice = spin.getAsString("WEIGHTED_PRICE");
			if (spin.existsKey("SECOND_SESSION_PRICE"))
				securitySecondSessionPrice = spin.getAsString("SECOND_SESSION_PRICE");
			if (spin.existsKey("DAILY_AVG_PRICE"))
				securityDailyAvgPrice = spin.getAsString("DAILY_AVG_PRICE");
			if (spin.existsKey("CURRENCY_CODE"))
				currencyCode = spin.getAsString("CURRENCY_CODE");

			Currency curr = null;

			curr = new CurrencyModel().findByCurrencyCode(currencyCode);

			if (curr == null)
				throw new KSPException(ErrorConstants.TM352_errorCode, "Doviz kodu tanımlı değil", new String[] { currencyCode });

			MKKDateTime oriPriceDate = null;
			if (spin.existsAndNotBlank("ORI_PRICE_DATE"))
				oriPriceDate = new MKKDateTime(spin.getAsString("ORI_PRICE_DATE"));

			String sPriceOid = SecuritiesUtil._getDefinedSecPrice(spin.getAsString("SP_OBJID"), "", "");
			if (StringUtils.isBlank(sPriceOid)) {
				throw new KSPException(ErrorConstants.TM372_errorCode,
						"MIC + ISIN + Borsa Fiyat Tarihine ait MENKUL KIYMET FİYAT listesinde kayıt olmalıdır ");
			}
			else {
				if (oriPriceDate != null && MKKDateTimeUtil.isAfterDate(oriPriceDate, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.YF10_errorCode, "Orjinal fiyat tarihi Güncel tarihten küçük eşit olmalıdır.");

				SecurityPrice sPrice = (SecurityPrice) session.get(SecurityPrice.class, sPriceOid);

				Query<?> query = session.createQuery("select im from IsinsMic as im where im.objid = :isinMicOid");
				query.setParameter("isinMicOid", sPrice.getIsinMicOid());
				iter = query.iterate();

				IsinsMic isinMic = null;
				if (iter.hasNext())
					isinMic = (IsinsMic) iter.next();
				else
					throw new KSPException(ErrorConstants.H001_errorCode, " ");

				if (isinMic.getGroupCode().equals(KSPConstants.TAKAS_GRUP_KODU_IMTIYAZ))
					throw new KSPException(ErrorConstants.TM30_errorCode, "TM30");

				SecurityPriceLog sPLogDef = SecuritiesUtil._getDefinedSecPriceLogByIsinMicOidExchPriceDate(sPrice.getIsinMicOid(),
						sPrice.getExchPriceDate());
				if (sPLogDef != null && !sPLogDef.getOpStat().equals(SecuritiesConstants.STAT_ONAY) &&
						!sPLogDef.getOpStat().equals(SecuritiesConstants.STAT_IPTAL))
					throw new KSPException(ErrorConstants.TM646_errorCode,
							"Kıymete ait MENKUL KIYMET FİYAT LOG listesinde durumu ON veya IP olmayan aktif kayıt olmamalıdır.");

				if (sPLogDef != null) {
					// Update edilecek kayıt, birbirini ezme durumunu engellemek
					// için kilitlenir.
					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(sPLogDef);
						session.refresh(sPLogDef);
					}
					catch (HibernateException e) {
						throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
					}
					sPLogDef.setRecStat(SecuritiesConstants.REC_STAT_PASIF);
					session.update(sPLogDef);
				}

				SecurityPriceLog spLog = new SecurityPriceLog();
				spLog.setIsinMicOid(sPrice.getIsinMicOid());
				spLog.setExchPriceDate(sPrice.getExchPriceDate());
				if (oriPriceDate != null)
					spLog.setOriginalDate(oriPriceDate.toString());
				spLog.setCurrCode(curr.getObjid());
				spLog.setClosingPriceS1(sPrice.getClosingPriceS1());
				spLog.setClosingPriceS2(new BigDecimal(securitySecondSessionPrice));
				spLog.setWeightedAvgPrice(new BigDecimal(securityWeightedPrice));
				spLog.setDailyAvgPrice(new BigDecimal(securityDailyAvgPrice));
				spLog.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				spLog.setOpStat(SecuritiesConstants.STAT_GUNCELLEME);
				spLog.setRecStat(SecuritiesConstants.REC_STAT_AKTIF);
				spLog.setPurpose(spin.existsKey("MSG_FROM") ? "TM48_EKRAN" : "TM49_BATCH");
				spLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(spLog);
				session.flush();
			}
			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_APPROVE_PRICE)
	public SP approvePrice(SP spin) throws KSPException {

		Session session = null;
		Iterator iter = null;

		try {

			session = HibernateUtil.getSession();
			SecurityPriceLog sPriceLog = SecuritiesUtil._getDefinedSecPriceLogByOid(spin.getAsString("SP_OBJID"));
			if (sPriceLog == null) {
				throw new KSPException(ErrorConstants.TM648_errorCode,
						"MIC + ISIN + Borsa Fiyat Tarihine ait MENKUL KIYMET FİYAT LOG listesinde kayıt olmalıdır ");
			}
			else {
				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(sPriceLog);
					session.refresh(sPriceLog);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}
				Isin isin = new Isin();
				IsinsMic isinMic = new IsinsMic();
				boolean errTM75 = false;

				Query<?> query = session.createQuery("select im from IsinsMic as im where im.objid = :isinMicOid");
				query.setParameter("isinMicOid", sPriceLog.getIsinMicOid());
				iter = query.iterate();
				if (iter.hasNext())
					isinMic = (IsinsMic) iter.next();
				else
					errTM75 = true;

				query = session.createQuery("select mic from Mic as mic where mic.mic=:micKodu");
				query.setParameter("micKodu", isinMic.getMic().getMic());
				iter = query.iterate();
				if (iter.hasNext()) {
				}
				else
					errTM75 = true;

				query = session.createQuery("select isin from Isin as isin where isin.isin=:isinKodu");
				query.setParameter("isinKodu", isinMic.getIsin().getIsin());
				iter = query.iterate();
				if (iter.hasNext())
					isin = (Isin) iter.next();
				else
					errTM75 = true;

				if (errTM75) {
					throw new KSPException(ErrorConstants.H001_errorCode, " ");
				}

				// bildirim yapan üye o fonun ihraçcı üyesi olmalıdır.
				if (!spin.existsKey("MSG_FROM")) {
					if (isin.getDetClassCode().charAt(0) == 'F') {
						String userCode = spin.getAsString("SENDER");
						SP userSP = new SP();
						userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
						userSP.put("USER_CODE", userCode);

						userSP = ServiceExecuter.execute(userSP);
						if (!isin.getMbrIdOid().equals(userSP.getAsString("MBR_ID_OID"))) {
							throw new KSPException(ErrorConstants.U028_errorCode, "Bildirimi yapan Üye Kodu  fonun ihraçcısı olmalıdır");
						}
					}
				}
				sPriceLog.setRecStat(SecuritiesConstants.REC_STAT_PASIF);
				session.update(sPriceLog);

				SecurityPriceLog spLog = new SecurityPriceLog();
				spLog.setIsinMicOid(sPriceLog.getIsinMicOid());
				spLog.setExchPriceDate(sPriceLog.getExchPriceDate());
				spLog.setOriginalDate(sPriceLog.getOriginalDate());
				spLog.setCurrCode(sPriceLog.getCurrCode());
				spLog.setClosingPriceS1(sPriceLog.getClosingPriceS1());
				spLog.setClosingPriceS2(sPriceLog.getClosingPriceS2());
				spLog.setWeightedAvgPrice(sPriceLog.getWeightedAvgPrice());
				spLog.setDailyAvgPrice(sPriceLog.getDailyAvgPrice());

				spLog.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				if (sPriceLog.getOpStat().equals(SecuritiesConstants.STAT_SILME))
					spLog.setOpStat(SecuritiesConstants.STAT_ONAY_SILME);
				else
					spLog.setOpStat(SecuritiesConstants.STAT_ONAY);
				spLog.setRecStat(SecuritiesConstants.REC_STAT_AKTIF);
				spLog.setPurpose(spin.existsKey("MSG_FROM") ? "TM48_EKRAN" : "TM49_BATCH");
				spLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(spLog);

				String sPriceOid = SecuritiesUtil._getDefinedSecPrice("", sPriceLog.getIsinMicOid(), sPriceLog.getExchPriceDate());
				if (sPriceLog.getOpStat().equals(SecuritiesConstants.STAT_GIRIS)) {
					if (StringUtils.isNotBlank(sPriceOid) && ( !spin.existsKey("IS_BYPASS_TM75_ERROR_CODE") || (spin.existsKey("IS_BYPASS_TM75_ERROR_CODE") && StringUtils.equals(spin.getAsString("IS_BYPASS_TM75_ERROR_CODE"),KSPConstants.HAYIR))))
						throw new KSPException(ErrorConstants.TM75_errorCode,
								"MIC + ISIN + Borsa Fiyat Tarihine ait MENKUL KIYMET FİYAT listesinde kayıt olmamalıdır.  ");
					else {
						copySecPriceLogToSecPrice(spLog);
					}
				}
				else if (sPriceLog.getOpStat().equals(SecuritiesConstants.STAT_GUNCELLEME)) {
					if (StringUtils.isBlank(sPriceOid))
						throw new KSPException(ErrorConstants.TM372_errorCode,
								"MIC + ISIN + Borsa Fiyat Tarihine ait MENKUL KIYMET FİYAT listesinde kayıt olmalıdır ");
					else {
						copySecPriceLogToSecPrice(spLog);
					}
				}
				else if (sPriceLog.getOpStat().equals(SecuritiesConstants.STAT_SILME)) {
					String stockPriceDate = sPriceLog.getExchPriceDate();

					if (!stockPriceDate.equals((new MKKDateTime(true)).toString())) {
						throw new KSPException(ErrorConstants.T028_errorCode, "Fiyat tarihi güncel tarihe eşit olmalıdır");
					}

					if (StringUtils.isBlank(sPriceOid))
						throw new KSPException(ErrorConstants.TM372_errorCode,
								"MIC + ISIN + Borsa Fiyat Tarihine ait MENKUL KIYMET FİYAT listesinde kayıt olmalıdır ");
					else {
						SecurityPrice sPrice = (SecurityPrice) session.get(SecurityPrice.class, sPriceOid);
						sPrice.setRecordStatus(SecuritiesConstants.STATUS_DELETED);
						session.update(sPrice);
					}
				}
				session.flush();
			}
			SecuritiesUtil.call_NOTIFICATION(spin, spin.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_CANCEL_PRICE)
	public SP cancelPrice(SP spin) throws KSPException {

		Session session = null;
		Iterator iter = null;

		try {

			session = HibernateUtil.getSession();
			SecurityPriceLog sPriceLog = SecuritiesUtil._getDefinedSecPriceLogByOid(spin.getAsString("SP_OBJID"));
			if (sPriceLog == null) {
				throw new KSPException("MIC + ISIN + Borsa Fiyat Tarihine ait MENKUL KIYMET FİYAT LOG listesinde kayıt olmalıdır ");
			}
			else {
				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(sPriceLog);
					session.refresh(sPriceLog);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				sPriceLog.setRecStat(SecuritiesConstants.REC_STAT_PASIF);
				session.update(sPriceLog);

				SecurityPriceLog spLog = new SecurityPriceLog();
				spLog.setIsinMicOid(sPriceLog.getIsinMicOid());
				spLog.setExchPriceDate(sPriceLog.getExchPriceDate());
				spLog.setOriginalDate(sPriceLog.getOriginalDate());
				spLog.setCurrCode(sPriceLog.getCurrCode());
				spLog.setClosingPriceS1(sPriceLog.getClosingPriceS1());
				spLog.setClosingPriceS2(sPriceLog.getClosingPriceS2());
				spLog.setWeightedAvgPrice(sPriceLog.getWeightedAvgPrice());
				spLog.setDailyAvgPrice(sPriceLog.getDailyAvgPrice());

				spLog.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				if (sPriceLog.getOpStat().equals(SecuritiesConstants.STAT_GIRIS))
					spLog.setOpStat(SecuritiesConstants.STAT_GIRIS_IPTAL);
				else
					spLog.setOpStat(SecuritiesConstants.STAT_IPTAL);
				spLog.setRecStat(SecuritiesConstants.REC_STAT_AKTIF);
				spLog.setPurpose(spin.existsKey("MSG_FROM") ? "TM48_EKRAN" : "TM49_BATCH");
				spLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(spLog);

				session.flush();
			}
			SecuritiesUtil.call_NOTIFICATION(spin, spin.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return new SP();
	}
}