package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.ExchangeRate;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.OverseasExpOp;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimitsIsinRel;
import tr.com.mkk.ksp.securities.orm.LmtOperation;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 */
@Component(name = MksComponent.Pon)
public class HA40CSV {

	/**
	 * HA40 Yurtdışı İhraç İşlemleri CSV
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HA40CSV_PROCESS_ORDER)
	public SP processOrder(SP spin) throws KSPException {
		SP outSP = new SP();
		String csvRow = null;
		CsvReader csv = null;
		try {
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");

			SP orderSP = new SP();
			while (csv.readRecord()) {

				csvRow = csv.getRawRecord();

				String orderIdx = csv.get(0);
				String ihracTavanNo = csv.get(1);
				String isin = csv.get(2);
				String ihracTutari = csv.get(3);
				String ihracTarihi = csv.get(4);
				String islemTipi = csv.get(5); // A,I
				String aciklama = csv.get(6);
				String kurTarihi = csv.get(7);

				orderSP.put("EXPLANATION", aciklama);
				orderSP.put("ORDER_INDEX", orderIdx);
				orderSP.put("ISIN", isin);
				orderSP.put("ISSUE_AMOUNT", ihracTutari);
				orderSP.put("ISSUE_DATE", ihracTarihi);
				orderSP.put("ISSUE_LIMIT_NO", ihracTavanNo);
				orderSP.put("KUR_TARIHI", kurTarihi);
				orderSP.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				orderSP.put("OP_TYPE", islemTipi);
				orderSP.put("ORDER_NO", orderIdx);

				orderSP.put("FROM_CSV", "true");
				orderSP.put("CSV_ROW", csvRow);
				orderSP.putAll(spin);

				orderSP.setServiceName(MksServiceEnum.HA40_PROCESS);
				ServiceExecuter.executeInNewTx(orderSP);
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

	// SERVICE_PON_HA40_PROCESS
	@MksService(serviceName = MksServiceEnum.HA40_PROCESS)
	public SP process(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();

			String ihracTavanNo = spin.getAsString("ISSUE_LIMIT_NO");
			String isin = spin.getAsString("ISIN");
			String ihracTarihi = spin.getAsString("ISSUE_DATE");
			String islemTipi = spin.getAsString("OP_TYPE");
			String kurTarihi = spin.getAsString("KUR_TARIHI");

			SP spIsin = new SP();
			spIsin.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			spIsin.put("ISIN", isin);
			spIsin = ServiceExecuter.execute(spIsin);
			if (!spIsin.existsKey("ISIN_OID")) {
				throw new KSPException(ErrorConstants.H099_errorCode, "");
			}

			PonUtil.checkHA65ErrorCode(spIsin.getAsString("ISIN_OID"));

			SP spIsinMic = new SP();
			spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			spIsinMic.put("ISIN", isin);
			spIsinMic.put("MIC", KSPConstants.MICS_XIST);
			spIsinMic = ServiceExecuter.execute(spIsinMic);

			LmtIssueLimit lmtIssueLmt = PonUtil.getDefinedLimit(ihracTavanNo, spIsin.getAsString("MBR_ID_OID"), KSPConstants.ONAY);

			LmtIssueLimitsIsinRel lmtIssueLmtRel = PonUtil.getDefinedLimitRel(spIsin.getAsString("ISIN_OID"));

			if (lmtIssueLmt == null) {
				throw new KSPException(ErrorConstants.HA15_errorCode, "");
			}
			if (StringUtils.isEmpty(ihracTarihi))
				throw new KSPException(ErrorConstants.H233_errorCode, "");

			Date issueDate = MKKDateTimeUtil.parseMKKDateFormattedString(ihracTarihi);

			if (!(lmtIssueLmt.getStartDate().before(issueDate) && lmtIssueLmt.getEndDate().after(issueDate)))
				throw new KSPException(ErrorConstants.HA16_errorCode, "");

			if (lmtIssueLmtRel != null && !lmtIssueLmtRel.getLmtIssueLimitOid().equals(lmtIssueLmt.getObjid())) {
				throw new KSPException(ErrorConstants.HA30_errorCode, "");
			}

			IsinsMic isinMic = session.get(IsinsMic.class, spIsinMic.getAsString("ISIN_MIC_OID"));
			Isin isinObj = isinMic.getIsin();

			if (!(StringUtils.contains(lmtIssueLmt.getSaleType(), spIsin.getAsString("SATIS_SEKLI"))))
				throw new KSPException(ErrorConstants.HA17_errorCode, "");

			if (!StringUtils.equals(lmtIssueLmt.getSalePlace(), PonConstants.YURT_DISI))
				throw new KSPException(ErrorConstants.HA21_errorCode, "");

			String limitCurrCode = CacheHelper.getCacheByOid(lmtIssueLmt.getCurrCodeOid(), Currency.class).getCurrencyCode();
			String isinCurrCode = CacheHelper.getCacheByOid(isinMic.getCurrCode(), Currency.class).getCurrencyCode();

			if (!StringUtils.equals(lmtIssueLmt.getCurrCodeOid(), isinMic.getCurrCode())) {
				if (!limitCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !isinCurrCode.equals(KSPConstants.CURR_CODE_TRY))
					if (StringUtils.isEmpty(kurTarihi))
						throw new KSPException(ErrorConstants.H228_errorCode, "İhraç kur tarihi girilmelidir.");
			}

			if (!StringUtils.equals(isinMic.getIsin().getKaydiIhrac(), KSPConstants.HAYIR)) {
				throw new KSPException(ErrorConstants.H226_errorCode, "");
			}

			BigDecimal remainderLimit = lmtIssueLmt.getRemainder();
			BigDecimal calcAmount = new BigDecimal(0);
			BigDecimal amount = spin.get("ISSUE_AMOUNT").toBigDecimal();

			if (StringUtils.equals(lmtIssueLmt.getCurrCodeOid(), isinMic.getCurrCode())) {
				calcAmount = amount;

				if (islemTipi.equals("A")) {
					if (remainderLimit.compareTo(calcAmount) < 0)
						throw new KSPException(ErrorConstants.HA31_errorCode, "");
				}
				else if (islemTipi.equals("I")) {
					BigDecimal amountVal = new BigDecimal(0);
					amountVal = lmtIssueLmt.getAmount().subtract(remainderLimit).subtract(lmtIssueLmt.getCanceledRemainder());
					if (amountVal.compareTo(calcAmount) < 0)
						throw new KSPException(ErrorConstants.HA28_errorCode, "");
				}
			}

			else if (!isinCurrCode.equals(KSPConstants.CURR_CODE_TRY) && limitCurrCode.equals(KSPConstants.CURR_CODE_TRY)) {
				calcAmount = amount.multiply(isinObj.getIhracDovizKuru());

				if (islemTipi.equals("A")) {
					if (remainderLimit.compareTo(calcAmount) < 0)
						throw new KSPException(ErrorConstants.HA31_errorCode, "");
				}
				else if (islemTipi.equals("I")) {
					BigDecimal amountVal = new BigDecimal(0);
					amountVal = lmtIssueLmt.getAmount().subtract(remainderLimit).subtract(lmtIssueLmt.getCanceledRemainder());
					if (amountVal.compareTo(calcAmount) < 0)
						throw new KSPException(ErrorConstants.HA28_errorCode, "");
				}
			}

			else if (isinCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !limitCurrCode.equals(KSPConstants.CURR_CODE_TRY)) {
				Query<?> query = session.createQuery(
						"select er from ExchangeRate er where er.currencyDate = to_date(:currencyDate,'YYYYMMDD') and er.currency.currencyCode = :currencyCode  ");
				query.setParameter("currencyDate", kurTarihi);
				query.setParameter("currencyCode", limitCurrCode);

				if (query.list().size() < 1)
					throw new KSPException(ErrorConstants.H232_errorCode);

				ExchangeRate exchangeRateLimit = (ExchangeRate) query.list().get(0);

				calcAmount = amount.divide(exchangeRateLimit.getBanknoteSelling(), 2, BigDecimal.ROUND_DOWN);

				if (islemTipi.equals("A")) {
					if (remainderLimit.compareTo(calcAmount) < 0)
						throw new KSPException(ErrorConstants.HA31_errorCode, "");
				}
				else if (islemTipi.equals("I")) {
					BigDecimal amountVal = new BigDecimal(0);
					amountVal = lmtIssueLmt.getAmount().subtract(remainderLimit).subtract(lmtIssueLmt.getCanceledRemainder());
					if (amountVal.compareTo(calcAmount) < 0)
						throw new KSPException(ErrorConstants.HA28_errorCode, "");
				}
			}

			else if (!isinCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !limitCurrCode.equals(KSPConstants.CURR_CODE_TRY)) {
				Query<?> query = session.createQuery(
						"select er from ExchangeRate er where er.currencyDate = to_date(:currencyDate,'YYYYMMDD') and er.currency.currencyCode = :currencyCode  ");
				query.setParameter("currencyDate", kurTarihi);
				query.setParameter("currencyCode", isinCurrCode);

				if (query.list().size() < 1)
					throw new KSPException(ErrorConstants.H232_errorCode);
				ExchangeRate exchangeRateIsin = (ExchangeRate) query.list().get(0);

				query = session.createQuery(
						"select er from ExchangeRate er where er.currencyDate = to_date(:currencyDate,'YYYYMMDD') and er.currency.currencyCode = :currencyCode  ");
				query.setParameter("currencyDate", kurTarihi);
				query.setParameter("currencyCode", limitCurrCode);

				if (query.list().size() < 1)
					throw new KSPException(ErrorConstants.H232_errorCode);

				ExchangeRate exchangeRateLimit = (ExchangeRate) query.list().get(0);

				calcAmount = amount
						.multiply((exchangeRateIsin.getForexSelling().add(exchangeRateIsin.getForexBuying()))
								.divide((exchangeRateLimit.getForexSelling().add(exchangeRateLimit.getForexBuying())), 4, BigDecimal.ROUND_HALF_UP))
						.setScale(2, BigDecimal.ROUND_DOWN);

				if (islemTipi.equals("A")) {
					if (remainderLimit.compareTo(calcAmount) < 0)
						throw new KSPException(ErrorConstants.HA31_errorCode, "");
				}
				else if (islemTipi.equals("I")) {
					BigDecimal amountVal = lmtIssueLmt.getAmount().subtract(remainderLimit).subtract(lmtIssueLmt.getCanceledRemainder());
					if (amountVal.compareTo(calcAmount) < 0)
						throw new KSPException(ErrorConstants.HA28_errorCode, "");
				}
			}

			if (spin.getAsString("OP_TYPE").equals("A")) {
				OverseasExpOp overSeasExpOp = new OverseasExpOp();
				overSeasExpOp.setExplanation(spin.getAsString("EXPLANATION"));
				overSeasExpOp.setIssueAmount(amount);
				overSeasExpOp.setIssueDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("ISSUE_DATE")));
				overSeasExpOp.setIssueLimitNo(spin.getAsString("ISSUE_LIMIT_NO"));
				overSeasExpOp.setMsgIdOid(spin.getAsString("MSG_ID_OID"));
				overSeasExpOp.setOpType(spin.getAsString("OP_TYPE"));
				overSeasExpOp.setIsinMicOid(spIsinMic.getAsString("ISIN_MIC_OID"));
				overSeasExpOp.setOrderNo(spin.getAsString("ORDER_NO"));
				overSeasExpOp.setOpStat(KSPConstants.OP_STAT_KABUL_ONAY);
				session.save(overSeasExpOp);
				session.flush();

				lmtIssueLmt.setRemainder(lmtIssueLmt.getRemainder().subtract(calcAmount));
				session.update(lmtIssueLmt);
				session.flush();

				LmtOperation lmtOperation = new LmtOperation();
				lmtOperation.setAmount(amount);
				lmtOperation.setIsinMicOid(isinMic.getObjid());
				lmtOperation.setIssueLimit(lmtIssueLmt);
				lmtOperation.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				lmtOperation.setOpDate(new MKKDateTime().getDateTime());

				session.save(lmtOperation);
				session.flush();

				if (lmtIssueLmtRel == null) {
					LmtIssueLimitsIsinRel newLmtIssueLmtRel = new LmtIssueLimitsIsinRel();
					newLmtIssueLmtRel.setIsinMicOid(lmtOperation.getIsinMicOid());
					newLmtIssueLmtRel.setLmtIssueLimitOid(lmtIssueLmt.getObjid());
					session.save(newLmtIssueLmtRel);
					session.flush();
				}

			}
			else if (spin.getAsString("OP_TYPE").equals("I")) {
				OverseasExpOp overSeasExpOp = new OverseasExpOp();
				overSeasExpOp.setExplanation(spin.getAsString("EXPLANATION"));
				overSeasExpOp.setIssueAmount(amount);
				overSeasExpOp.setIssueDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("ISSUE_DATE")));
				overSeasExpOp.setIssueLimitNo(spin.getAsString("ISSUE_LIMIT_NO"));
				overSeasExpOp.setMsgIdOid(spin.getAsString("MSG_ID_OID"));
				overSeasExpOp.setOpType(spin.getAsString("OP_TYPE"));
				overSeasExpOp.setIsinMicOid(spIsinMic.getAsString("ISIN_MIC_OID"));
				overSeasExpOp.setOrderNo(spin.getAsString("ORDER_NO"));
				overSeasExpOp.setOpStat(KSPConstants.OP_STAT_KABUL_ONAY);
				session.save(overSeasExpOp);
				session.flush();

				lmtIssueLmt.setRemainder(lmtIssueLmt.getRemainder().add(calcAmount));
				session.update(lmtIssueLmt);
				session.flush();

				LmtOperation lmtOperation = new LmtOperation();
				lmtOperation.setAmount(amount);
				lmtOperation.setIsinMicOid(isinMic.getObjid());
				lmtOperation.setIssueLimit(lmtIssueLmt);
				lmtOperation.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				lmtOperation.setOpDate(new MKKDateTime().getDateTime());

				session.save(lmtOperation);
				session.flush();
			}

			MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), spin.getAsString("ORDER_INDEX"),
			        spin.getAsString("CSV_ROW"), null);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, Tools.stackTraceToString(e));
				MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), spin.getAsString("ORDER_INDEX"),
					spin.getAsString("CSV_ROW"), new KSPException(e));
		}
		finally {

		}
		return spout;
	}

	public static OverseasExpOp findExistingData(String isin, String opType) throws KSPException {
		Query<?> query = null;
		OverseasExpOp data = null;
		try {
			Session session = HibernateUtil.getSession();
			if (StringUtils.equals(opType, "X")) {
				query = session.createQuery("select ove from OverseasExpOp ove where ove.opType in ('A','I') and ove.isin = :isin");
				query.setParameter("isin", isin);
			}
			else {
				query = session.createQuery("select ove from OverseasExpOp ove where ove.opType LIKE :opType and ove.isin = :isin");
				query.setParameter("isin", isin);
				query.setParameter("opType", opType + "%");
			}
			if (query.list().size() > 0) {
				data = (OverseasExpOp) query.list().get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return data;
	}

}