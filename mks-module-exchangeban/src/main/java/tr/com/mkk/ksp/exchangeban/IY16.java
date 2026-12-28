package tr.com.mkk.ksp.exchangeban;

/*
 * Created on 14.Nis.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBan;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanUpdate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
/**
 * @author mdemir
 */
@Component(name = MksComponent.ExchangeBan)
public class IY16 implements ErrorConstants, ExchangeBanConstants, KSPConstants {

	/**
	 * EXCHANGEBAN_REMOVE_EXCHANGE_BAN_BATCH
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_REMOVE_EXCHANGE_BAN_BATCH)
	public SP removeExchangeBanBatch(SP spIn) throws KSPException {
		SP outSp = new SP();
		Session session = null;
		try {

			session = HibernateUtil.getSession();
			Query qExchBan = session.createQuery("select eb from ExchangeBan eb " +
					"where eb.banOpStat = '" + BAN_EXCHANGE_STATUE_YASAKLI + "' " +
					"and eb.opStat = '" + OP_STAT_APPROVE + "' " +
					"and eb.banEndDate = TO_DATE('" + new MKKDateTime(true).toDateString() + "','YYYYMMDD')" +
					"and eb.objid not in (select ebu.banNoOid from ExchangeBanUpdate ebu " +
			        "where ebu.opStat = '" + BAN_OP_STAT_YASAK_GIRIS + "') order by eb.banStartDate desc");

			List lExchBan = qExchBan.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, lExchBan.size());

			ExchangeBan exchBan;
			SP spPerform = new SP();


			int countTotal = 0;
			int countError = 0;

			for (int i = 0; i < lExchBan.size(); i++) {
				exchBan = (ExchangeBan) lExchBan.get(i);
				MkkLogger.log(MkkLevel.INFO, i + 1 + ". kayit icin islem yapiliyor. EXCH_BAN_OID: " + exchBan.getObjid());

				try {
					countTotal++;
					spPerform.put("ORDER_INDEX", i);
					spPerform.put("EXCH_BAN_OID", exchBan.getObjid());
					spPerform.put("MESSAGE_SP", spIn);
					spPerform.setServiceName(MksServiceEnum.EXCHANGEBAN_CREATE_EXCH_BAN_UPDATE_AND_DO_REMOVE);
					ServiceExecuter.executeInNewTx(spPerform);
				}
				catch (KSPException e) {
					countError++;
					MkkLogger.log(MkkLevel.INFO, "EXCH_BAN objid: " + exchBan.getObjid() + " kayit hata aldi. ");
					MkkLogger.log(MkkLevel.WARN, e);
				}
			}

			outSp.put("RUN_DESC", "Görev başarılı olarak gerçekleştirildi. Toplam kaldırılan yasak sayısı : "
					+ Integer.toString(countTotal - countError) + "/" + Integer.toString(countTotal));
		}
		catch (Exception e) {
			outSp.put("RUN_DESC", "Hata olustu : " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

	/**
	 * EXCHANGEBAN_CREATE_EXCH_BAN_UPDATE_AND_DO_REMOVE
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_CREATE_EXCH_BAN_UPDATE_AND_DO_REMOVE)
	public SP createExchBanUpdateAndDoRemove(SP spIn) throws KSPException {

		Session session = null;
		ExchangeBan exchBan = null;
		String orderIndex = "";

		try {
			String exchBanOid = spIn.getAsString("EXCH_BAN_OID");
			orderIndex = spIn.getAsString("ORDER_INDEX");
			SP spMessage = spIn.get("MESSAGE_SP").toSP();
			String msgIdOid = spMessage.getAsString(MESSAGE_MESSAGE_OID);
			spIn.putAll(spMessage);

			// Tanımlı kıymet sınıfları alınır.
			SP spSecClassBYF = ExchangeBanUtil.getDefinedSecClassSP("", "BYF"); // BYF
																				// kıymet
																				// sınıfı
																				// çekilir.
																				// Bu
																				// kıymet
																				// sınıfı
																				// genel
																				// parametrelerde
																				// tanımlı
																				// değildir.
			SP spSecClassVarant = ExchangeBanUtil.getDefinedSecClassSP("", KSPConstants.SECURITY_CLASS_CODE_VARANT);
			session = HibernateUtil.getSession();

			exchBan = (ExchangeBan) ExchangeBanUtil.getExchBan(exchBanOid);

			Query qExchBanUpdate = session.createQuery("select ebu from ExchangeBanUpdate ebu " +
					"where ebu.banNoOid = :exchBanOid " +
					"and ebu.opStat = '" + BAN_OP_STAT_KALDIRMA_GIRIS + "' ");

			qExchBanUpdate.setParameter("exchBanOid", exchBan.getObjid());
			List lExchBanUpdate = qExchBanUpdate.list();
			ExchangeBanUpdate exchBanUpdate;
			for (int j = 0; j < lExchBanUpdate.size(); j++) {
				exchBanUpdate = (ExchangeBanUpdate) lExchBanUpdate.get(j);
				exchBanUpdate.setOpStat(BAN_OP_STAT_KALDIRMA_IPTAL);
				session.update(exchBanUpdate);
			}

			ExchangeBanUpdate newExchBanUpdate = new ExchangeBanUpdate();
			newExchBanUpdate.setBanNoOid(exchBan.getObjid());
			if (null != exchBan.getCmbBanAdjNo())
				newExchBanUpdate.setCmbBanAdjNo(exchBan.getCmbBanAdjNo());
			if (null != exchBan.getBanStartDate())
				newExchBanUpdate.setBanStartDate(exchBan.getBanStartDate());
			if (null != exchBan.getBanEndDate())
				newExchBanUpdate.setBanEndDate(exchBan.getBanEndDate());
			newExchBanUpdate.setBanType(exchBan.getBanType());
			if (null != exchBan.getRegNoOid())
				newExchBanUpdate.setRegNoOid(exchBan.getRegNoOid());
			if (null != exchBan.getMernis())
				newExchBanUpdate.setMernis(exchBan.getMernis());
			if (null != exchBan.getFirstName())
				newExchBanUpdate.setFirstName(exchBan.getFirstName());
			if (null != exchBan.getLastName())
				newExchBanUpdate.setLastName(exchBan.getLastName());
			if (null != exchBan.getTitle())
				newExchBanUpdate.setTitle(exchBan.getTitle());
			if (null != exchBan.getFatherName())
				newExchBanUpdate.setFatherName(exchBan.getFatherName());
			if (null != exchBan.getMotherName())
				newExchBanUpdate.setMotherName(exchBan.getMotherName());
			if (null != exchBan.getBirthDate())
				newExchBanUpdate.setBirthDate(exchBan.getBirthDate());
			if (null != exchBan.getIsinMicOid())
				newExchBanUpdate.setIsinMicOid(exchBan.getIsinMicOid());

			newExchBanUpdate.setOpStat(BAN_OP_STAT_KALDIRMA_GIRIS);
			newExchBanUpdate.setBanOpStat(BAN_EXCHANGE_STATUE_YASAKSIZ);
			newExchBanUpdate.setEntryMsgIdOid(msgIdOid);

			if (null == exchBan.getIsinMicOid()) {
				newExchBanUpdate.setBanCancelTransType(ExchangeBanUtil.getExchBanBalanceTransType(BAL_TRANS_TYPE_CODE_BAKIYE_ISLEMI_YAPMA));
			}
			else {
				if (ExchangeBanUtil.isInDefinedSecClasses(
						ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchBan.getIsinMicOid()).getAsString(ISIN), spSecClassBYF)
						|| (ExchangeBanUtil.isInDefinedSecClasses(
								ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchBan.getIsinMicOid()).getAsString(ISIN),
								spSecClassVarant)))
					newExchBanUpdate.setBanCancelTransType(ExchangeBanUtil.getExchBanBalanceTransType(BAL_TRANS_TYPE_CODE_HALKA_ACIK_YAP));
				else
					newExchBanUpdate.setBanCancelTransType(ExchangeBanUtil.getExchBanBalanceTransType(BAL_TRANS_TYPE_CODE_HALKA_KAPALI_YAP));
			}

			newExchBanUpdate.setBanCancelType(ExchangeBanUtil.getExchBanCancelType(BAN_REMOVE_TYPE_CODE_BOARD_ORDER));
			session.save(newExchBanUpdate);
			session.flush();

			SP spPerform = new SP();
			spPerform.put("ORDER_INDEX", orderIndex);
			spPerform.put("EXCH_BAN_UPDATE_LIST", 0, "EXCH_BAN_UPDATE_OID", newExchBanUpdate.getObjid());
			// ----------------------------------------------------------------------------------------------------------------------------------
			// Yasak işleminde yapılan bildirimin batch mesajının fonksiyonuyla
			// değil yasak mesajının fonksiyonuyla yapılması için değiştirildi
			// ----------------------------------------------------------------------------------------------------------------------------------
			String purpose;

			spMessage.put("TYPE", YASAK_ISLEMLERI);
			if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode()) || BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode()))
				purpose = PURPOSE_SALE_BAN_CANCEL_APPROVE;
			else
				purpose = PURPOSE_IY_REMOVE_BAN_APPROVE;
			spMessage.put("PURPOSE", purpose);
			spMessage.put("MSG_FUNCTION", purpose);
			spPerform.put("IY16_BATCH", true);
			spMessage.put("MSG_FUNCTION_OID",
					ExchangeBanUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(purpose).getAsString("MSG_FUNC_OID"));
			spPerform.putAll(spMessage);
			spPerform.setServiceName(MksServiceEnum.EXCHANGEBAN_REMOVE_EXCHANGE_BAN_APPROVE);
			ServiceExecuter.execute(spPerform);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();

	}

}