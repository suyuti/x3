package tr.com.mkk.ksp.trade;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.SettlementCalender;
import tr.com.mkk.ksp.trade.orm.SettlementCalenderLog;

@Component(name = MksComponent.Trade)
public class PR12 implements KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.PARAMETER_CLEARING_DATE_INSERT_ENTRY)
	public SP clearingDateParamInsertEntry(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String msgIdOid = spin.get("MESSAGE_OID").toString();
			String micCode = spin.get("MIC").toString();
			String micOid = TradeUtil.call_SECURITIES_GET_MIC(micCode).getAsString("MIC_OID");

			String marketCode = spin.get("MarketGroup").toString();
			String marketOid = "";
			try {
				marketOid = TradeUtil.call_SECURITIES_GET_DEFINED_XMARKET(marketCode, "").getAsString("XMARKET_OID");
			}
			catch (KSPException e) {
				throw new KSPException("Market not found");
			}

			// Borsa işlem tarihi
			String exchTranDate = spin.get("StockProcessDate").toString();

			// Takas Tarihi
			String settlementDate = spin.get("ClearingDate").toString();

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(exchTranDate), new MKKDateTime(settlementDate)))
				throw new KSPException(TM62_errorCode, " Borsa İşlem tarihi < Takas tarihi olmalıdır.");

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(settlementDate), new MKKDateTime(true)))
				throw new KSPException(TM61_errorCode, " Güncel sistem tarihi < Takas Tarihi olmalıdır.");

			// Ayni MIC ve pazar kodu icin, o borsa islem tarihinde onceden
			// girilen kayit
			// var mi kontrolu

			SettlementCalender settCalender = TradeUtil.getSettlementCalendar(micOid, marketOid, exchTranDate);

			if (null != settCalender) {
				throw new KSPException(ErrorConstants.TM39_errorCode,
						"MIC kodu + Piyasa + Pazar + Borsa İşlem tarihi bazında TAKAS-TAKVIM listesinde kayıt olmamalıdır.");
			}

			SettlementCalenderLog settCalenderLog = TradeUtil.getSettlementCalendarLog(micOid, marketOid, exchTranDate,
					TradeConstants.REC_STAT_ACTIVE, true);

			if (null != settCalenderLog) {
				throw new KSPException(TM651_errorCode,
						"MIC kodu + Piyasa + Borsa işlem tarihi bazında TAKAS_TARIHLERI_ISLEM listesinde Giriş durumunda başka işlem olmamalıdır.");
			}

			// create the row
			SettlementCalenderLog newSettCalenderLog = new SettlementCalenderLog();
			newSettCalenderLog.setMarketOid(marketOid);
			newSettCalenderLog.setMicOid(micOid);
			newSettCalenderLog.setExchTranDate(exchTranDate);
			newSettCalenderLog.setSettlementDate(settlementDate);
			newSettCalenderLog.setRecordStatus(STATUS_ACTIVE);
			newSettCalenderLog.setRecStat(TradeConstants.REC_STAT_ACTIVE);
			newSettCalenderLog.setOpStat(TradeConstants.OP_STAT_GIRIS);
			newSettCalenderLog.setMsgIdOid(msgIdOid);
			session.save(newSettCalenderLog);
			session.flush();

			TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, spin);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.PARAMETER_CLEARING_DATE_UPDATE_ENTRY)
	public SP clearingDateParamUpdateEntry(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String msgIdOid = spin.get("MESSAGE_OID").toString();
			String micCode = spin.get("MIC").toString();
			String micOid = TradeUtil.call_SECURITIES_GET_MIC(micCode).getAsString("MIC_OID");

			String marketCode = spin.get("MarketGroup").toString();
			String marketOid = "";
			try {
				marketOid = TradeUtil.call_SECURITIES_GET_DEFINED_XMARKET(marketCode, "").getAsString("XMARKET_OID");
			}
			catch (KSPException e) {
				throw new KSPException("Market not found");
			}

			// Borsa işlem tarihi
			String exchTranDate = spin.get("StockProcessDate").toString();

			// Takas Tarihi
			String settlementDate = spin.get("ClearingDate").toString();

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(exchTranDate), new MKKDateTime(settlementDate)))
				throw new KSPException(TM62_errorCode, " Borsa İşlem tarihi < Takas tarihi olmalıdır.");

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(settlementDate), new MKKDateTime(true)))
				throw new KSPException(TM61_errorCode, " Güncel sistem tarihi < Takas Tarihi olmalıdır.");

			// Ayni MIC ve pazar kodu icin, o borsa islem tarihinde onceden
			// girilen kayit
			// var mi kontrolu

			SettlementCalender settCalender = TradeUtil.getSettlementCalendar(micOid, marketOid, exchTranDate);

			if (null == settCalender) {
				throw new KSPException(ErrorConstants.TM63_errorCode,
						"MIC kodu + Piyasa + Pazar + Borsa İşlem tarihi bazında TAKAS-TAKVIM listesinde kayıt olmalıdır.");
			}

			SettlementCalenderLog settCalenderLog = TradeUtil.getSettlementCalendarLog(micOid, marketOid, exchTranDate,
					TradeConstants.REC_STAT_ACTIVE, true);

			if (null != settCalenderLog) {
				throw new KSPException(TM651_errorCode,
						"MIC kodu + Piyasa + Borsa işlem tarihi bazında TAKAS_TARIHLERI_ISLEM listesinde Giriş durumunda başka işlem olmamalıdır.");
			}

			SettlementCalenderLog settCalenderLogONIP = TradeUtil.getSettlementCalendarLog(micOid, marketOid, exchTranDate,
					TradeConstants.REC_STAT_ACTIVE, false);

			if (null != settCalenderLogONIP) {
				settCalenderLogONIP.setRecStat(TradeConstants.REC_STAT_PASSIVE);
				session.update(settCalenderLogONIP);
			}

			// create the row
			SettlementCalenderLog newSettCalenderLog = new SettlementCalenderLog();
			newSettCalenderLog.setMarketOid(marketOid);
			newSettCalenderLog.setMicOid(micOid);
			newSettCalenderLog.setExchTranDate(exchTranDate);
			newSettCalenderLog.setSettlementDate(settlementDate);
			newSettCalenderLog.setRecordStatus(STATUS_ACTIVE);
			newSettCalenderLog.setRecStat(TradeConstants.REC_STAT_ACTIVE);
			newSettCalenderLog.setOpStat(TradeConstants.OP_STAT_GUNCELLEME);
			newSettCalenderLog.setMsgIdOid(msgIdOid);
			session.save(newSettCalenderLog);
			session.flush();

			TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, spin);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.PARAMETER_CLEARING_DATE_DELETE_ENTRY)
	public SP clearingDateParamDeleteEntry(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String msgIdOid = spin.get("MESSAGE_OID").toString();
			String micCode = spin.get("MIC").toString();
			String micOid = TradeUtil.call_SECURITIES_GET_MIC(micCode).getAsString("MIC_OID");

			String marketCode = spin.get("MarketGroup").toString();
			String marketOid = "";
			try {
				marketOid = TradeUtil.call_SECURITIES_GET_DEFINED_XMARKET(marketCode, "").getAsString("XMARKET_OID");
			}
			catch (KSPException e) {
				throw new KSPException("Market not found");
			}

			// Borsa işlem tarihi
			String exchTranDate = spin.get("StockProcessDate").toString();

			// Takas Tarihi
			String settlementDate = spin.get("ClearingDate").toString();

			SettlementCalenderLog settCalenderLog = TradeUtil.getSettlementCalendarLog(micOid, marketOid, exchTranDate,
					TradeConstants.REC_STAT_ACTIVE, true);

			if (null != settCalenderLog) {
				throw new KSPException(TM651_errorCode,
						"MIC kodu + Piyasa + Borsa işlem tarihi bazında TAKAS_TARIHLERI_ISLEM listesinde Giriş durumunda başka işlem olmamalıdır.");
			}

			SettlementCalenderLog settCalenderLogONIP = TradeUtil.getSettlementCalendarLog(micOid, marketOid, exchTranDate,
					TradeConstants.REC_STAT_ACTIVE, false);

			if (null != settCalenderLogONIP) {
				settCalenderLogONIP.setRecStat(TradeConstants.REC_STAT_PASSIVE);
				session.update(settCalenderLogONIP);
			}

			// create the row
			SettlementCalenderLog newSettCalenderLog = new SettlementCalenderLog();
			newSettCalenderLog.setMarketOid(marketOid);
			newSettCalenderLog.setMicOid(micOid);
			newSettCalenderLog.setExchTranDate(exchTranDate);
			newSettCalenderLog.setSettlementDate(settlementDate);
			newSettCalenderLog.setRecordStatus(STATUS_ACTIVE);
			newSettCalenderLog.setRecStat(TradeConstants.REC_STAT_ACTIVE);
			newSettCalenderLog.setOpStat(TradeConstants.OP_STAT_SILME);
			newSettCalenderLog.setMsgIdOid(msgIdOid);
			session.save(newSettCalenderLog);
			session.flush();

			TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, spin);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}
}