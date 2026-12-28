package tr.com.mkk.ksp.exchangeban;

/*
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchBannedSecadddef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aaytar
 */
@Component(name = MksComponent.ExchangeBan)
public class IY24 implements ErrorConstants, ExchangeBanConstants, KSPConstants {
	/**
	 * IY24_EXCHANGE_BAN_BATCH_SERVICE
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.IY24_EXCHANGE_BAN_BATCH_SERVICE)
	public SP IY24ExchangeBanBatch(SP spIn) throws KSPException {
		SP outSp = new SP();
		Session session = null;
		SP spNotif = new SP();
		SP spBalance = null;
		SP spNotifSonic = new SP();
		SP spNotifRegistry = new SP();
		SP spRegBalance = null;
		SP spRegBalanceNotif = new SP();
		SP invSp = new SP();
		String settlementDate = "";
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();
			MkkLogger.log(MkkLevel.INFO, "IY24 Yasakli yatirimci hesabindaki gunu dolan bakiyelerin yasaklanmasi islemi "
					+ new MKKDateTime(true).toDateString("/") + " " + new MKKDateTime(false).toTimeString(":") + " de başladı.");

			String today = new MKKDateTime(true).toDateString();
			if (spIn.existsAndNotBlank("RUN_DATE"))
				today = new MKKDateTime(spIn.getAsString("RUN_DATE")).toDateString();

			if (!SettlementCalendarUtil.isExchangeDateDefined(today, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI)) {
				outSp.put("RUN_DESC", "Çalışma zamanı (" + new MKKDateTime(today).toDateString("/") + ") nakit piyasası tarihi olmadığı için görev çalıştırılmadı! ");
				return outSp;
			}

			String msgPurpose = PURPOSE_IY24_EXCH_BAN_BATCH;
			SP spMessage = new SP();
			spMessage.putAll(spIn);
			spMessage.put("MSG_FUNCTION", msgPurpose);
			spNotifRegistry.putAll(spIn);
			spNotifRegistry.put("PURPOSE", PURPOSE_IY24_EXCH_BAN_NOTIF_FOR_SPK);
			spNotifRegistry.put("MSG_FUNCTION", PURPOSE_IY24_EXCH_BAN_NOTIF_FOR_SPK);
			spNotifRegistry.put("MSG_FUNCTION_OID",
					ExchangeBanUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(PURPOSE_IY24_EXCH_BAN_NOTIF_FOR_SPK).getAsString("MSG_FUNC_OID"));
			List<?> dateList = MKKDateTimeUtil.getDateList(today, "IY24_EXCHANGE_BAN_DATE_COUNT", KSPConstants.NAKIT_PIYASASI);
			String dateCount = CacheUtil.getGeneralParamByKeyCode("IY24_EXCHANGE_BAN_DATE_COUNT", "30,7").getKeyValue();
			String[] dateValue = dateCount.split(",");
			int setDate = Integer.parseInt(dateValue[1].toString());

			String notifDate = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(today, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI, KSPConstants.NDAY_BEFORE, setDate);

			for (int i = 0; i < dateList.size(); i++) {
				settlementDate = dateList.get(i).toString();
				if (StringUtils.equals(notifDate, settlementDate)) {
					Query q = session.createQuery("select distinct eb.regNoOid from ExchangeBan eb " +
							" where eb.banOpStat = '" + BAN_EXCHANGE_STATUE_YASAKLI + "' " +
							" and eb.opStat = '" + OP_STAT_APPROVE + "' " +
							" and eb.banStartDate >= to_date('" + settlementDate + "','yyyyMMdd')" +
							" and eb.banType.banTypeCode in ('0','1','2')" +
							" and eb.regNoOid is not null ");
					Iterator<?> regIter = q.iterate();
					while (regIter.hasNext()) {
						orderSum++;
						String regNoOid = (String) regIter.next();

						invSp.put("OID", regNoOid);
						invSp.put("INV_STAT", KSPConstants.HEPSI);
						invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
						invSp = ServiceExecuter.execute(invSp);
						// Yasaksız bakiye bildirimi

						spRegBalance = ExchangeBanUtil.call_INSTRUCTION_GET_BALANCE_BY_REG_NO(regNoOid, new SP().put("CHECK_BAN_ADD_DEF", true));
						if (spRegBalance.get("NOTIF").toBoolean()) {
							for (int s = 0; s < spRegBalance.getSize("MEMBER_LIST"); s++) {
								int id = 0;
								for (int index = 0; index < spRegBalance.getSize("BALANCE"); index++) {
									if (StringUtils.equals(spRegBalance.getAsString("MEMBER_LIST", s, "MBR_ID"), spRegBalance.getAsString("BALANCE", index, "MBR_ID"))) {
										spRegBalanceNotif.put("BALANCE", id, "ISIN", spRegBalance.getAsString("BALANCE", index, "ISIN"));
										spRegBalanceNotif.put("BALANCE", id, "ACC_NO", spRegBalance.getAsString("BALANCE", index, "ACC_NO"));
										id++;
									}
								}
								spRegBalanceNotif.put("REG_NO", invSp.existsKey("REG_NO") ? invSp.getAsString("REG_NO") : "");
								spRegBalanceNotif.putAll(spMessage);
								spRegBalanceNotif.put("PURPOSE", PURPOSE_SALEABLE_BALANCE_NOTIFY_BANNED_INVESTOR);
								spRegBalanceNotif.put("MSG_FUNCTION", PURPOSE_SALEABLE_BALANCE_NOTIFY_BANNED_INVESTOR);
								spRegBalanceNotif.put("MSG_FUNCTION_OID",
										ExchangeBanUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(PURPOSE_SALEABLE_BALANCE_NOTIFY_BANNED_INVESTOR).getAsString("MSG_FUNC_OID"));
								spRegBalanceNotif.put("MBR_ID", spRegBalance.get("MEMBER_LIST", s, "MBR_ID"));
								spRegBalanceNotif.put("TITLE", spRegBalance.get("MEMBER_LIST", s, "MBR_TITLE"));
								ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spRegBalanceNotif, Integer.toString(0), ErrorConstants._0000_errorCode,
										NOTIFY_SUCCESS_MESSAGE);
							}
						}
					}
				}

				Query exchBanRegistry = session.createQuery("select distinct eb.regNoOid from ExchangeBan eb " +
						" where eb.banOpStat = '" + BAN_EXCHANGE_STATUE_YASAKLI + "' " +
						" and eb.opStat = '" + OP_STAT_APPROVE + "' " +
						" and eb.banStartDate = to_date('" + settlementDate + "','yyyyMMdd')" +
						" and eb.banType.banTypeCode in ('0','1','2')" +
						" and eb.regNoOid is not null ");
				Iterator iterRegistry = exchBanRegistry.iterate();

				if (!iterRegistry.hasNext())
					MkkLogger.log(MkkLevel.INFO, "IY24 " + settlementDate + " icin yasak kaydi bulunamadi.Yasaklama yapilmayacak ");

				while (iterRegistry.hasNext()) {
					orderSum++;
					boolean makeNotifByRegNo = false;
					String regOid = (String) iterRegistry.next();

					invSp.put("OID", regOid);
					invSp.put("INV_STAT", KSPConstants.HEPSI);
					invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
					invSp = ServiceExecuter.execute(invSp);

					Query qExchBan = session.createQuery("select eb from ExchBannedSecadddef eb " +
							" where eb.exchangeBan.banOpStat = '" + BAN_EXCHANGE_STATUE_YASAKLI + "' " +
							" and eb.exchangeBan.opStat = '" + OP_STAT_APPROVE + "' " +
							"and eb.exchangeBan.banStartDate = to_date('" + settlementDate + "','yyyyMMdd') " +
							" and eb.exchangeBan.regNoOid ='" + regOid + "' " +
							" and eb.addDefRefNo not in(select us.banRefNo from Usufruct us )" +
							" order by eb.addDefRefNo asc ");
					Iterator lExchBanIter = qExchBan.iterate();

					int index = 0;
					SP spBanSecClasses = ExchangeBanUtil.getDefinedSecClassSP("EXCH_BAN_SUM_OF_BANNABLE_SEC_CLASS_CODES_FOR_IY24", "3");
					SP spNonBanSecClasses = ExchangeBanUtil.getDefinedSecClassSP("EXCH_BAN_SUM_OF_NON_BAN_RELATED_SEC_CLASS_CODES", "1");

					int notifIdx = 0;
					while (lExchBanIter.hasNext()) {
						ExchBannedSecadddef exchBan = (ExchBannedSecadddef) lExchBanIter.next();
						spNotif.setServiceName(MksServiceEnum.EXCHANGEBAN_BAN_BALANCE_OF_INVESTOR);
						spNotif.put("SP_BAN_SEC_CLASSES", spBanSecClasses);
						spNotif.put("SP_NON_BAN_SEC_CLASSES", spNonBanSecClasses);
						spNotif.putAll(spMessage);
						spNotif.put("REG_NO_OID", regOid);
						spNotif.put("CH_IY24", true);

						SP spBanRelIsins = new SP();
						if (null != exchBan.getExchangeBan().getIsinMicOid())
							spBanRelIsins = ExchangeBanUtil.getBanRelatedIsins(spBanSecClasses, exchBan.getExchangeBan().getIsinMicOid().toString(),
									"", "");
						spNotif.put("EXCH_BAN_LIST", index, "SP_BAN_REL_ISINS", spBanRelIsins);
						spNotif.put("EXCH_BAN_LIST", index, "EXCH_BAN_OID", exchBan.getExchangeBan().getObjid());
						spNotif.put("EXCH_BAN_LIST", index, "BAN_REF_NO", exchBan.getAddDefRefNo());
						MkkLogger.log(MkkLevel.INFO, "IY24 Sicil:" + regOid + " icin yasaklanacak " + index + ". exch_ban_oid: "
								+ exchBan.getExchangeBan().getObjid() + " banRefNo: " + exchBan.getAddDefRefNo());
						spBalance = ServiceExecuter.executeInNewTx(spNotif);
						spNotif.putAll(spBalance);
						spNotif.put("BAN_REF_NO", exchBan.getAddDefRefNo());
						if (spNotif.getSize("BALANCE") > 0)
							spNotif.put("BALANCE_FLAG", KSPConstants.BAKIYE_VAR);
						else
							spNotif.put("BALANCE_FLAG", KSPConstants.BAKIYE_YOK);
						for (int k = 0; k < spNotif.getSize("BALANCE"); k++) {
							spNotifSonic.put(BALANCE, notifIdx, MBR_ID, spNotif.get(BALANCE, k, MBR_ID));
							spNotifSonic.put(BALANCE, notifIdx, ACC_NO, spNotif.get(BALANCE, k, ACC_NO));
							spNotifSonic.put(BALANCE, notifIdx, SUB_ACC_CODE, spNotif.get(BALANCE, k, SUB_ACC_CODE));
							spNotifSonic.put(BALANCE, notifIdx, MIC, spNotif.get(BALANCE, k, MIC));
							spNotifSonic.put(BALANCE, notifIdx, ISIN, spNotif.get(BALANCE, k, ISIN));
							spNotifSonic.put(BALANCE, notifIdx, ADD_DEF_CODE, spNotif.get(BALANCE, k, ADD_DEF_CODE));
							spNotifSonic.put(BALANCE, notifIdx, BALANCE, spNotif.get(BALANCE, k, BALANCE));
							spNotifSonic.put(BALANCE, notifIdx, NEW_ADD_DEF_CODE, spNotif.get(BALANCE, k, NEW_ADD_DEF_CODE));
							spNotifSonic.put(BALANCE, notifIdx, "TRANS_FLAG", spNotif.get(BALANCE, k, "TRANS_FLAG"));
							if (spNotif.existsKey(BALANCE, k, "ERROR_T073"))
								spNotifSonic.put(BALANCE, notifIdx, "ERROR_T073", spNotif.get(BALANCE, k, "ERROR_T073"));
							if (spNotif.existsKey(BALANCE, k, "PL_DETAIL"))
								spNotifSonic.put(BALANCE, notifIdx, "PL_DETAIL", spNotif.get(BALANCE, k, "PL_DETAIL"));
							if (spNotif.existsKey(BALANCE, k, "HC_DETAIL"))
								spNotifSonic.put(BALANCE, notifIdx, "HC_DETAIL", spNotif.get(BALANCE, k, "HC_DETAIL"));
							notifIdx++;
						}

						spNotif.put("BAN_START_DATE", StringUtils.isEmpty(exchBan.getExchangeBan().getBanStartDate()) ? ""
								: MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(exchBan.getExchangeBan().getBanStartDate())));
						spNotif.put("BAN_END_DATE", StringUtils.isEmpty(exchBan.getExchangeBan().getBanEndDate()) ? ""
								: MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(exchBan.getExchangeBan().getBanEndDate())));
						spNotif.put("TC_NO", exchBan.getExchangeBan().getMernis());
						spNotif.put("TAX_NO", invSp.existsKey("TAX_NO") ? invSp.getAsString("TAX_NO") : "");
						spNotif.put("NAME_TITLE", exchBan.getExchangeBan().getFirstName() + exchBan.getExchangeBan().getLastName()
								+ exchBan.getExchangeBan().getTitle());
						spNotif.put("REGISTRY_NO", invSp.existsKey("REG_NO") ? invSp.getAsString("REG_NO") : "");

						spNotifRegistry.put("REGISTRY_NO", invSp.existsKey("REG_NO") ? invSp.getAsString("REG_NO") : "");
						spNotifRegistry.put("TCKN", exchBan.getExchangeBan().getMernis());
						spNotifRegistry.put("FIRST_NAME", exchBan.getExchangeBan().getFirstName());
						spNotifRegistry.put("LAST_NAME", exchBan.getExchangeBan().getLastName());
						spNotifRegistry.put("TITLE", exchBan.getExchangeBan().getTitle());
						makeNotifByRegNo = true;

						if (!StringUtils.isEmpty(exchBan.getExchangeBan().getIsinMicOid())) {
							invSp.clear();
							invSp.put("ISIN_MIC_OID", exchBan.getExchangeBan().getIsinMicOid());
							invSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
							invSp = ServiceExecuter.execute(invSp);
							spNotif.put("CRIME_ISIN", invSp.existsKey("ISIN") ? invSp.getAsString("ISIN") : "");
						}
						spNotif.putAll(spMessage);
						spNotif.put("PURPOSE", PURPOSE_XB_IY24_MAIL);
						spNotif.put("MSG_FUNCTION", PURPOSE_XB_IY24_MAIL);
						spNotif.put("MSG_FUNCTION_OID",
								ExchangeBanUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(PURPOSE_XB_IY24_MAIL).getAsString("MSG_FUNC_OID"));
						ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spNotif, Integer.toString(index), ErrorConstants._0000_errorCode,
								NOTIFY_SUCCESS_MESSAGE);
						spNotif.removeAll("BALANCE");
						spBalance.clear();
						index++;
						HibernateUtil.evict(exchBan);
					}
					// Sonic bildirimi yapılırken TYPE, XByerine IY olacak.
					spMessage.put("TYPE", KSPConstants.YASAK_ISLEMLERI);
					IY11.notifyBanApproveBySonic(spNotifSonic, spMessage);
				}
			}
			outSp.put("RUN_DESC", "Gorev basarili olarak gerceklestirildi");
		}
		catch (Exception e) {
			outSp.put("RUN_DESC", "Hata olustu : " + new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return outSp;
	}

}