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
public class PR16 implements KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.PARAMETER_CLEARING_DATE_INSERT_APPROVE)
	public SP clearingDateParamInsertApprove(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String msgIdOid = spin.get("MESSAGE_OID").toString();
			String settCalenderLogOid = spin.get("OID").toString();

			SettlementCalenderLog settCalenderLog = TradeUtil.getSettlementCalendarLog(settCalenderLogOid);

			if (null == settCalenderLog)
				throw new KSPException(TM652_errorCode,
						"MIC kodu + Piyasa + Borsa işlem tarihi bazında TAKAS_TARIHLERI_ISLEM listesinde Giriş durumunda işlem olmalıdır.");

			String micOid = settCalenderLog.getMicOid();
			String marketOid = settCalenderLog.getMarketOid();
			String exchTranDate = settCalenderLog.getExchTranDate();
			String settlementDate = settCalenderLog.getSettlementDate();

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

			settCalenderLog.setRecStat(TradeConstants.REC_STAT_PASSIVE);
			session.update(settCalenderLog);

			SettlementCalenderLog newSettCalenderLog = new SettlementCalenderLog();
			newSettCalenderLog.setMarketOid(marketOid);
			newSettCalenderLog.setMicOid(micOid);
			newSettCalenderLog.setExchTranDate(exchTranDate);
			newSettCalenderLog.setSettlementDate(settlementDate);
			newSettCalenderLog.setRecordStatus(STATUS_ACTIVE);
			newSettCalenderLog.setRecStat(TradeConstants.REC_STAT_ACTIVE);
			newSettCalenderLog.setOpStat(TradeConstants.OP_STAT_ONAY);
			newSettCalenderLog.setMsgIdOid(msgIdOid);
			session.save(newSettCalenderLog);

			// create the row
			SettlementCalender newSettCalender = new SettlementCalender();
			newSettCalender.setMarketOid(marketOid);
			newSettCalender.setMicOid(micOid);
			newSettCalender.setExchTranDate(exchTranDate);
			newSettCalender.setSettlementDate(settlementDate);
			newSettCalender.setRecordStatus(STATUS_ACTIVE);

			session.save(newSettCalender);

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

	@MksService(serviceName = MksServiceEnum.PARAMETER_CLEARING_DATE_UPDATE_APPROVE)
	public SP clearingDateParamUpdateApprove(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String msgIdOid = spin.get("MESSAGE_OID").toString();
			String settCalenderLogOid = spin.get("OID").toString();

			SettlementCalenderLog settCalenderLog = TradeUtil.getSettlementCalendarLog(settCalenderLogOid);

			if (null == settCalenderLog)
				throw new KSPException(TM652_errorCode,
						"MIC kodu + Piyasa + Borsa işlem tarihi bazında TAKAS_TARIHLERI_ISLEM listesinde Giriş durumunda işlem olmalıdır.");

			String micOid = settCalenderLog.getMicOid();
			String marketOid = settCalenderLog.getMarketOid();
			String exchTranDate = settCalenderLog.getExchTranDate();
			String settlementDate = settCalenderLog.getSettlementDate();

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

			settCalenderLog.setRecStat(TradeConstants.REC_STAT_PASSIVE);
			session.update(settCalenderLog);

			SettlementCalenderLog newSettCalenderLog = new SettlementCalenderLog();
			newSettCalenderLog.setMarketOid(marketOid);
			newSettCalenderLog.setMicOid(micOid);
			newSettCalenderLog.setExchTranDate(exchTranDate);
			newSettCalenderLog.setSettlementDate(settlementDate);
			newSettCalenderLog.setRecordStatus(STATUS_ACTIVE);
			newSettCalenderLog.setRecStat(TradeConstants.REC_STAT_ACTIVE);
			newSettCalenderLog.setOpStat(TradeConstants.OP_STAT_ONAY);
			newSettCalenderLog.setMsgIdOid(msgIdOid);
			session.save(newSettCalenderLog);

			// upadate the row
			if (!marketOid.equals(settCalender.getMarketOid()))
				settCalender.setMarketOid(marketOid);
			if (!micOid.equals(settCalender.getMicOid()))
				settCalender.setMicOid(micOid);
			if (!exchTranDate.equals(settCalender.getExchTranDate()))
				settCalender.setExchTranDate(exchTranDate);
			if (!settlementDate.equals(settCalender.getSettlementDate()))
				settCalender.setSettlementDate(settlementDate);

			session.update(settCalender);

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

	@MksService(serviceName = MksServiceEnum.PARAMETER_CLEARING_DATE_DELETE_APPROVE)
	public SP clearingDateParamDeleteApprove(SP spin) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String msgIdOid = spin.get("MESSAGE_OID").toString();
			String settCalenderLogOid = spin.get("OID").toString();

			SettlementCalenderLog settCalenderLog = TradeUtil.getSettlementCalendarLog(settCalenderLogOid);

			if (null == settCalenderLog)
				throw new KSPException(TM652_errorCode,
						"MIC kodu + Piyasa + Borsa işlem tarihi bazında TAKAS_TARIHLERI_ISLEM listesinde Giriş durumunda işlem olmalıdır.");

			String micOid = settCalenderLog.getMicOid();
			String marketOid = settCalenderLog.getMarketOid();
			String exchTranDate = settCalenderLog.getExchTranDate();
			String settlementDate = settCalenderLog.getSettlementDate();

			// Ayni MIC ve pazar kodu icin, o borsa islem tarihinde onceden
			// girilen kayit
			// var mi kontrolu

			SettlementCalender settCalender = TradeUtil.getSettlementCalendar(micOid, marketOid, exchTranDate);

			if (null == settCalender) {
				throw new KSPException(ErrorConstants.TM63_errorCode,
						"MIC kodu + Piyasa + Pazar + Borsa İşlem tarihi bazında TAKAS-TAKVIM listesinde kayıt olmalıdır.");
			}

			settCalenderLog.setRecStat(TradeConstants.REC_STAT_PASSIVE);
			session.update(settCalenderLog);

			SettlementCalenderLog newSettCalenderLog = new SettlementCalenderLog();
			newSettCalenderLog.setMarketOid(marketOid);
			newSettCalenderLog.setMicOid(micOid);
			newSettCalenderLog.setExchTranDate(exchTranDate);
			newSettCalenderLog.setSettlementDate(settlementDate);
			newSettCalenderLog.setRecordStatus(STATUS_ACTIVE);
			newSettCalenderLog.setRecStat(TradeConstants.REC_STAT_ACTIVE);
			newSettCalenderLog.setOpStat(TradeConstants.OP_STAT_ONAY);
			newSettCalenderLog.setMsgIdOid(msgIdOid);
			session.save(newSettCalenderLog);

			// delete the row
			settCalender.setRecordStatus(STATUS_DELETED);

			session.update(settCalender);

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

	@MksService(serviceName = MksServiceEnum.PARAMETER_CLEARING_DATE_CANCEL)
	public SP clearingDateParamCancel(SP spin) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String msgIdOid = spin.get("MESSAGE_OID").toString();
			String settCalenderLogOid = spin.get("OID").toString();

			SettlementCalenderLog settCalenderLog = TradeUtil.getSettlementCalendarLog(settCalenderLogOid);

			if (null == settCalenderLog)
				throw new KSPException(TM652_errorCode,
						"MIC kodu + Piyasa + Borsa işlem tarihi bazında TAKAS_TARIHLERI_ISLEM listesinde Giriş durumunda işlem olmalıdır.");

			String micOid = settCalenderLog.getMicOid();
			String marketOid = settCalenderLog.getMarketOid();
			String exchTranDate = settCalenderLog.getExchTranDate();
			String settlementDate = settCalenderLog.getSettlementDate();

			settCalenderLog.setRecStat(TradeConstants.REC_STAT_PASSIVE);
			session.update(settCalenderLog);

			SettlementCalenderLog newSettCalenderLog = new SettlementCalenderLog();
			newSettCalenderLog.setMarketOid(marketOid);
			newSettCalenderLog.setMicOid(micOid);
			newSettCalenderLog.setExchTranDate(exchTranDate);
			newSettCalenderLog.setSettlementDate(settlementDate);
			newSettCalenderLog.setRecordStatus(STATUS_ACTIVE);
			newSettCalenderLog.setRecStat(TradeConstants.REC_STAT_ACTIVE);
			newSettCalenderLog.setOpStat(TradeConstants.OP_STAT_IPTAL);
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