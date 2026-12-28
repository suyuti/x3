package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.kps.vatandas.degisen.VatandasDegisenBilgisi;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.mernis.ChangeType;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.orm.InvAdnksAddressOperation;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH186 implements KSPConstants {

	/**
	 * TH186 Kimlik ve Adres Bilgileri Değişen Sorgulama İşlemleri
	 * 
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH186_CHECK_MERNIS_CHANGES)
	public SP checkInvestorChanges(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			int dayCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("TH186_DAY_COUNT", "1").getKeyValue());
			int maxRowCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("TH186_MAX_ROW_COUNT", "100").getKeyValue());
			BigDecimal priority = new BigDecimal(CacheUtil.getGeneralParamByKeyCode("TH185_ADNKS_ADDRESS_PRIORITY", "990").getKeyValue());

			Query qry = session.createQuery("select inv from Investor inv where inv.queryDate <= :date and inv.foreignFlg = :foreignFlg and inv.gercekTuzel = :gercekTuzel order by inv.queryDate");
			qry.setDate("date", MKKDateTimeUtil.addDays(-dayCount).getTime());
			qry.setParameter("foreignFlg", UYRUK_YERLI);
			qry.setParameter("gercekTuzel", KIMLIK_GERCEK);
			qry.setMaxResults(maxRowCount);

			List<Investor> resultList = qry.list();

			if (resultList.size() == 0) {
				MkkLogger.log(MkkLevel.INFO, "checkInvestorChanges >> no record exists for process");
				return new SP();
			}

			SP messageSp = AccountUtil.call_ACCESS_CONTROL_PROCESS_MESSAGE(AccountConstants.PURPOSE_TH186_PROCESS_MERNIS_CHANGES,
			        KSPConstants.MKK_BATCH_USER,
			        KSPConstants.MKK_CODE,
			        KSPConstants.HESAP,
			        String.valueOf(BaseConstants.CHANNEL_SCREEN));

			String msgIdOid = messageSp.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			Date queryDate;
			Date minQueryDate = new MKKDateTime().getDateTime();
			Map<String, Investor> investorOidMap = new HashMap<String, Investor>();
			List<String> investorOidList = new ArrayList<>();
			for (Investor investorInfo : resultList) {
				queryDate = investorInfo.getQueryDate();
				if (minQueryDate.after(queryDate))
					minQueryDate = queryDate;

				investorOidMap.put(String.valueOf(investorInfo.getMernis()), investorInfo);
				investorOidList.add(investorInfo.getObjid());
			}

			List<String> mernisList = new ArrayList<>(investorOidMap.keySet());

			List<VatandasDegisenBilgisi> citizenChangeList = MernisUtil.getCitizenChangeListFromMernis(msgIdOid, mernisList, minQueryDate);

			String mernis;
			Investor investorInfo;
			for (VatandasDegisenBilgisi citizenChangeInfo : citizenChangeList) {
				mernis = String.valueOf(citizenChangeInfo.getTCKimlikNo().getValue());
				investorInfo = investorOidMap.get(mernis);

				// Address changed
				if (ChangeType.isAddressChanged(citizenChangeInfo.getDegisimTuru().getValue().getKod().getValue())) {
					MkkLogger.log(MkkLevel.INFO, "checkInvestorChanges >> mernis[ " + mernis + " ] " + " investorOid[ " + investorInfo.getObjid() + " ] address change exists");

					InvAdnksAddressOperation adnksAddress = new InvAdnksAddressOperation();
					adnksAddress.setRegistryNoOid(investorInfo.getObjid());
					adnksAddress.setOpStat(KSPConstants.OP_STAT_GIRIS);
					adnksAddress.setMsgIdOid(msgIdOid);
					adnksAddress.setPriority(priority);
					session.save(adnksAddress);
				}

				// Personal info changed
				if (ChangeType.isPersonChanged(citizenChangeInfo.getDegisimTuru().getValue().getKod().getValue())) {
					MkkLogger.log(MkkLevel.INFO, "checkInvestorChanges >> mernis[ " + mernis + " ] " + " investorOid[ " + investorInfo.getObjid() + " ] personel info change exists");

					spIn.setServiceName(MksServiceEnum.UPDATE_INVESTOR_BY_MERNIS_ONLINE);
					spIn.put("SENDER_MEMBER", messageSp.getAsString("SENDER_MEMBER"));
					spIn.put("SENDER_REFERENCE", messageSp.getAsString("SENDER_REFERENCE"));
					spIn.put("MESSAGE_OID", messageSp.getAsString("MESSAGE_OID"));
					spIn.put("FOREIGN_FLAG", investorInfo.getForeignFlg());
					spIn.put("GERCEK_TUZEL", investorInfo.getGercekTuzel());
					spIn.put("MERNIS", mernis);
					spIn.put("INV_OID", investorInfo.getObjid());
					spIn.put("SENDER", KSPConstants.MKK_BATCH_USER);
					ServiceExecuter.executeInQueue(spIn, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
				}
			}
			// Update query date
			updateInvestorQueryDate(investorOidList);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static void updateInvestorQueryDate(List<String> investorOidList) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<?> query = session.createSQLQuery("update investors set query_date = :now where objid in (:investorOidList)");
			query.setParameter("now", new MKKDateTime().getDateTime());

			int minRecordNum = 0;
			int maxRecordNum = 0;
			final int maxParamCount = 1000; // Max record for in statement
			final int investorOidListSize = investorOidList.size();
			while (maxRecordNum < investorOidListSize) {
				if (investorOidListSize > minRecordNum + maxParamCount)
					maxRecordNum = minRecordNum + maxParamCount;
				else
					maxRecordNum = minRecordNum + (investorOidListSize - minRecordNum);

				query.setParameterList("investorOidList", investorOidList.subList(minRecordNum, maxRecordNum));
				query.executeUpdate();

				minRecordNum = maxRecordNum;
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}