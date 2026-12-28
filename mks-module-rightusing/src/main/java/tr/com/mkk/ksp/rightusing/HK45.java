package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.EngineIsinsMic;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoCapDecrease;
import tr.com.mkk.ksp.rightusing.orm.SecRuSqueezeOut;
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.ksp.securities.orm.DenominationLogs;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Component(name = MksComponent.RightUsing)
public class HK45 {

	private static final String PAYMENT_BAN_STAT_CANCEL = "I";
	private static final String PAYMENT_BAN_STAT_NO = "N";
	private static final String PAYMENT_BAN_STAT_NOTICE = "U";
	private static final String DEMATERIALIZATION_STAT_NO = "N";
	private static final String LOG_PURPOSE_GUNCELLEME = "GN";
	private static final String LOG_STATUS_ACTIVE = "A";
	private static final String LOG_STATUS_PASIF = "P";
	private static final String BAN_STAT_DESC = "SERMAYE AZALTIM NEDENIYLE";
	private static final String SERMAYE_AZALTIM = "SERMAYE_AZALTIM";
	private static final String ORTAKLIK_ISLEMLERI = "ORTAKLIK_ISLEMLERI";

	/**
	 * <b>Servis adi: </b>HK45_PROCESS <br>
	 * <b>Amac: </b> HK45 sermaye azaltım işleminden sonra kıymetin aktif hale
	 * getirilmesi <br>
	 * <b>Spect: </b>
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=22480193 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output: </b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HK45_PROCESS)
	public SP process(SP spin) throws KSPException {

		SP spout = new SP();
		Session session = null;
		String today = new MKKDateTime(true).toDateString();
		Query<?> query = null;
		List list = null;
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();

			query = session.createQuery(
					"select im,eim,secRuInfo,secRuCap from RightUsingInfo secRuInfo,RuInfoCapDecrease secRuCap,IsinsMic im,EngineIsinsMic eim  " +
							"where " +
							"( (secRuInfo.capIncDate=to_date(:date, 'yyyymmdd') " +
							"and secRuInfo.opStat='OL' " +
							"and secRuInfo.objid=secRuCap.ruRefOid) " +
							"or " +
							"(secRuInfo.transDate=to_date(:date, 'yyyymmdd') " +
							"and secRuInfo.opStat='OK' " +
							"and secRuInfo.objid=secRuCap.ruRefOid) ) " +
							"and secRuInfo.isinMicOid =im.objid " +
							"and eim.isinsMicsObjid = im.objid ");
			query.setParameter("date", today.toString());

			list = query.list();
			orderSum += list.size();
			isinsToActive(list, session, spin, SERMAYE_AZALTIM);

			// ortaklıktan çıkarma işlemleri
			query = session.createQuery(
					"select im,eim,secRuInfo,secRuSquee from RightUsingInfo secRuInfo,SecRuSqueezeOut secRuSquee,IsinsMic im,EngineIsinsMic eim  " +
							"where " +
							"secRuInfo.transDate=to_date(:date, 'yyyymmdd') " +
							"and secRuInfo.opStat='OK' " +
							"and secRuInfo.objid=secRuSquee.ruRefOid " +
							"and secRuInfo.isinMicOid =im.objid " +
							"and eim.isinsMicsObjid = im.objid ");
			query.setParameter("date", today);

			list = query.list();
			orderSum += list.size();
			isinsToActive(list, session, spin, ORTAKLIK_ISLEMLERI);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spout;
	}// end of method

	public static void createDenLog(Denomination den, String statusCode, String msgIdOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			DenominationLogs denLog = new DenominationLogs();
			denLog.setAddDefCodeOid(den.getSecAdditionalDef());
			denLog.setAmount(den.getAmount());
			denLog.setCancelStat(den.getCancelStat());
			denLog.setCmbRecStat(den.getCmbRecStat());
			denLog.setCurrCodeOid(den.getCurrCode());
			denLog.setDematerializationStat(den.getDematerializationStat());
			denLog.setDestructionStat(den.getDestructionStat());
			denLog.setDividentCouponno(den.getDividentCouponno());
			denLog.setEndSerialno(den.getEndSerialno());
			denLog.setIsinOid(den.getIsin());
			denLog.setKupur(den.getKupur());
			denLog.setLogDate(new MKKDateTime().getDateTime());
			denLog.setMbrUserCode(KSPConstants.MKK_BATCH_USER);
			denLog.setMsgFunctionOid(RightUsingUtil.getMsgFunctionOid(KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK45));
			denLog.setMsgIdOid(msgIdOid);
			denLog.setMsgPurpose(LOG_PURPOSE_GUNCELLEME);
			denLog.setNomineeBearer(den.getNomineeBearer());
			denLog.setOpStat(LOG_PURPOSE_GUNCELLEME);
			denLog.setOpposeIdOid(den.getOpposeIdOid());
			denLog.setPaymentBanStat(den.getPaymentBanStat());
			denLog.setPaymentBanStatDesc(BAN_STAT_DESC);
			denLog.setPreemptiveCouponno(den.getPreemptiveCouponno());
			denLog.setSeries(den.getSeries());
			denLog.setSeriesGroup(den.getSeriesGroup());
			denLog.setStartSerialno(den.getStartSerialno());
			denLog.setStatusCode(statusCode);
			denLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(denLog);
			session.flush();
			HibernateUtil.evict(denLog);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	public static void isinsToActive(List list, Session session, SP spin, String process) throws KSPException {

		String groupCodes = CacheUtil.getGeneralParamByKeyCode("HK44_GRUP_KONTROL", "").getKeyValue();
		String[] groupCodesList = groupCodes.split(";");
		String today = new MKKDateTime(true).toDateString();
		RuInfoCapDecrease capDec = null;
		SecRuSqueezeOut ruSqueezeOut = null;

		for (int i = 0; i < list.size(); i++) {
			Object[] rowList = (Object[]) list.get(i);

			// isins_mics tablosundaki kıymet durumu Pasif olarak güncellenir.
			IsinsMic im = (IsinsMic) rowList[0];
			im.setSecStat(KSPConstants.AKTIF);

			/* ISIN_IMICS_OP_LOGS tablosuna kayıt atılır. */
			SP tempSP = new SP();
			tempSP.put("ISIN_MIC_OID", im.getObjid());
			tempSP.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
			tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
			tempSP.put("LOG_FIELD_NAME", "SEC_STAT");
			tempSP.put("OLD_VALUE", KSPConstants.PASIF);
			tempSP.put("NEW_VALUE", KSPConstants.AKTIF);
			ServiceExecuter.execute(tempSP);

			// engine_isins_mics tablosundaki kıymet durumu Pasif olarak
			// güncellenir.
			EngineIsinsMic eim = (EngineIsinsMic) rowList[1];
			eim.setSecStat(KSPConstants.AKTIF);

			session.update(im);
			session.update(eim);
			session.flush();
			spin.put("ISIN_TABLE", i, "ISIN", im.getIsin().getIsin());

			RightUsingInfo ruInfo = (RightUsingInfo) rowList[2];
			if (SERMAYE_AZALTIM.equals(process))
				capDec = (RuInfoCapDecrease) rowList[3];
			else if (ORTAKLIK_ISLEMLERI.equals(process))
				ruSqueezeOut = (SecRuSqueezeOut) rowList[3];
			String isinOid = RightUsingUtil.getIsinOid(RightUsingUtil.getIsinFromIsinMicOid(ruInfo.getIsinMicOid()));

			/**
			 * Bugün sermaye azaltım kaydının işlem tarihi ise
			 */
			if ((StringUtils.equals(today, ruInfo.getTransDate()))) {
				Query denQuery = session.createQuery("select den from Denomination den " +
						"where den.isin=:isinOid and den.paymentBanStat=:banStat " +
						"and den.dematerializationStat=:demStat");
				denQuery.setParameter("isinOid", isinOid);
				denQuery.setParameter("banStat", PAYMENT_BAN_STAT_NO);
				denQuery.setParameter("demStat", DEMATERIALIZATION_STAT_NO);

				Iterator it = denQuery.iterate();
				while (it.hasNext()) {
					Denomination den = (Denomination) it.next();
					createDenLog(den, LOG_STATUS_PASIF, spin.getAsString("MESSAGE_OID"));
					den.setPaymentBanStat(PAYMENT_BAN_STAT_CANCEL);
					session.update(den);
					session.flush();
					createDenLog(den, LOG_STATUS_ACTIVE, spin.getAsString("MESSAGE_OID"));
					HibernateUtil.evict(den);
				}

			}

			SP isinMicSP = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
			boolean groupCodeExists = false;
			for (int j = 0; j < groupCodesList.length; j++) {
				if (StringUtils.equals(groupCodesList[j], isinMicSP.getAsString("GROUP_CODE"))) {
					groupCodeExists = true;
					break;
				}
			}

			if ((StringUtils.equals(new MKKDateTime(true).toDateString(), ruInfo.getCapIncDate()) && groupCodeExists)
					|| (StringUtils.equals(new MKKDateTime(true).toDateString(), ruInfo.getTransDate()) && !groupCodeExists)) {
				Query denQuery = session.createQuery("select den.kupur, den.amount from Denomination den, Currency curr " +
						"where den.isin=:isinOid and den.paymentBanStat in (:banStat1, :banStat2) " +
						"and den.dematerializationStat=:demStat and den.currCode = curr.objid " +
						"and curr.currencyCode=:try");
				denQuery.setParameter("isinOid", isinOid);
				denQuery.setParameter("banStat1", PAYMENT_BAN_STAT_NO);
				denQuery.setParameter("banStat2", PAYMENT_BAN_STAT_NOTICE);
				denQuery.setParameter("demStat", DEMATERIALIZATION_STAT_NO);
				denQuery.setParameter("try", KSPConstants.CURR_CODE_TRY);

				BigDecimal amount = new BigDecimal(0);
				List denList = denQuery.list();
				for (int k = 0; k < denList.size(); k++) {
					Object[] row = (Object[]) denList.get(k);
					amount = amount.add(new BigDecimal(row[0].toString()).multiply(new BigDecimal(row[1].toString())));
				}

				denQuery = session.createQuery("select den.kupur, den.amount from Denomination den, Currency curr " +
						"where den.isin=:isinOid and den.paymentBanStat in (:banStat1, :banStat2)  " +
						"and den.dematerializationStat=:demStat and den.currCode = curr.objid " +
						"and curr.currencyCode=:trl");
				denQuery.setParameter("isinOid", isinOid);
				denQuery.setParameter("banStat1", PAYMENT_BAN_STAT_NO);
				denQuery.setParameter("banStat2", PAYMENT_BAN_STAT_NOTICE);
				denQuery.setParameter("demStat", DEMATERIALIZATION_STAT_NO);
				denQuery.setParameter("trl", KSPConstants.CURR_CODE_TRL);

				denList = denQuery.list();
				for (int k = 0; k < denList.size(); k++) {
					Object[] row = (Object[]) denList.get(k);
					amount = amount.add(new BigDecimal(row[0].toString()).multiply(new BigDecimal(row[1].toString())).divide(new BigDecimal(1000000),
							9, BigDecimal.ROUND_UNNECESSARY));
				}

				if (amount.compareTo(new BigDecimal(0)) > 0) {
					BigDecimal decrease = new BigDecimal(0);
					if (SERMAYE_AZALTIM.equals(process))
						decrease = amount.multiply(capDec.getCapDecRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					else if (ORTAKLIK_ISLEMLERI.equals(process))
						decrease = amount.multiply(ruSqueezeOut.getSquOutNetRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					amount = amount.subtract(decrease);
					String fzkbohOid = RightUsingUtil.getAccountOidByClassAndMbrOid(ruInfo.getMbrIdOid(),
							KSPConstants.FIZIKI_BILINMEYEN_ORTAK_HESABI);
					String kaydbohOid = RightUsingUtil.getAccountOidByClassAndMbrOid(ruInfo.getMbrIdOid(),
							KSPConstants.KAYDI_BILINMEYEN_ORTAK_HESABI);
					String serbOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST);

					RightUsingUtil.createInstruction(
							today.toString(),
							ruInfo.getMbrIdOid(), ruInfo.getMbrIdOid(),
							fzkbohOid, kaydbohOid,
							serbOid, serbOid,
							ruInfo.getIsinMicOid(),
							ruInfo.getAddDefOid(),
							amount.setScale(3, BigDecimal.ROUND_DOWN),
							KSPConstants.KIYMET_TRANSFER_TALIMATI,
							spin.getAsString("MESSAGE_OID"),
							"1",
							KSPConstants.BEKLEYEN,
							RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);
				}
			}
		}

		RightUsingUtil.makeNotification(spin, ErrorConstants._0000_errorCode, "1", spin.getAsString("MESSAGE_OID"), KSPConstants.MKK_CODE,
				RightUsingConstants.PURPOSE_HK45, KSPConstants.HAK_KULLANIM, "", true);
	}
}