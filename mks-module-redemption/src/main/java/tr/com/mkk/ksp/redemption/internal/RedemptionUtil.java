package tr.com.mkk.ksp.redemption.internal;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.EngineIsinsMic;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.dibs.orm.DIBSAnuiteDesc;
import tr.com.mkk.ksp.dibs.orm.DibsTCMBMKKBakiye;
import tr.com.mkk.ksp.instruction.orm.OldBalanceDetails;
import tr.com.mkk.ksp.redemption.orm.DibsPaymentPolicy;
import tr.com.mkk.ksp.redemption.orm.OdemeBilgileri;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilmayacaklar;
import tr.com.mkk.ksp.redemption.orm.RehinDetay;
import tr.com.mkk.ksp.securities.orm.FonCouponDesc;
import tr.com.mkk.ksp.securities.orm.FonDesc;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.Mic;
import tr.com.mkk.ksp.securities.orm.OSTDesc;
import tr.com.mkk.ksp.securities.orm.SecType;
import tr.com.mkk.ksp.securities.orm.TaksitliItfa;
import tr.com.mkk.ksp.securities.orm.Xmarket;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Redemption)
public class RedemptionUtil implements KSPConstants, ErrorConstants {

	public static SP call_ACCESS_CONTROL_PROCESS_MESSAGE(CSBag inBag, String msgType, String purpose) throws KSPException {
		try {
			return call_ACCESS_CONTROL_PROCESS_MESSAGE(inBag, msgType, purpose,
					CSSession.getSession().getSessionParameter("CORE_USERNAME").toString(),
					CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Mesaj ön işlemlerini yaparak mesajı kaydeder.
	 * 
	 * @param inBag ekrandan gelen input verilerini tutan HashMap nesnesi
	 * @param msgType mesaj tipi
	 * @param purpose mesaj işlevi
	 * @return genel mesaj bilgilerinin bulunduğu HashMap nesnesi
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_PROCESS_MESSAGE(CSBag inBag, String msgType, String purpose, String sender, String senderMember)
			throws KSPException {
		SP message = new SP();
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put("RECEIVER", MKK_CODE);
			message.put("SENDER", sender);
			message.put("SENDER_MEMBER", senderMember);

			// check the SmartCard ....
			if (inBag.existsBagKey("CORE_RC")) {
				// SmartCard present
				message.put("XML", inBag.get("CORE_RC").toString());
				message.put("SIGN", inBag.get("CORE_SIGN").toString());
			}
			else {
				// No Smartcard
				message.put("XML", "No SmartCard is present");
				message.put("SIGN", "");
			}
			message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			message.put("SENDER_REFERENCE", "");
			message.put("PURPOSE", purpose);
			message.put("VERSION", KSPConstants.VERSION);
			message.put("TYPE", msgType);
			try {
				SP spout = ServiceExecuter.executeInNewTx(message);
				message.put("MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
				message.put("MESSAGE_OID", spout.getAsString("MESSAGE_OID"));
				message.put("SENDER_TYPE", spout.getAsString("SENDER_TYPE"));
				message.put("MSG_FUNCTION_OID", spout.getAsString("MSG_FUNCTION_OID"));

				if (message.existsKey("XML"))
					message.remove("XML");
				if (message.existsKey("SIGN"))
					message.remove("SIGN");
			}
			catch (KSPException e1) {
				MkkLogger.log(MkkLevel.WARN, null, e1);
				throw e1;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return message;
	}

	public static SP call_ACCESS_CONTROL_PROCESS_MESSAGE(SP inSP, String msgType, String purpose, String sender, String senderMember)
			throws KSPException {
		SP message = new SP();
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put("RECEIVER", MKK_CODE);
			message.put("SENDER", sender);
			message.put("SENDER_MEMBER", senderMember);

			// check the SmartCard ....
			if (inSP.existsKey("CORE_RC")) {
				// SmartCard present
				message.put("XML", inSP.get("CORE_RC").toString());
				message.put("SIGN", inSP.get("CORE_SIGN").toString());
			}
			else {
				// No Smartcard
				message.put("XML", "No SmartCard is present");
				message.put("SIGN", "");
			}
			message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			message.put("SENDER_REFERENCE", "");
			message.put("PURPOSE", purpose);
			message.put("VERSION", KSPConstants.VERSION);
			message.put("TYPE", msgType);
			try {
				SP spout = ServiceExecuter.executeInNewTx(message);
				message.put("MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
				message.put("MESSAGE_OID", spout.getAsString("MESSAGE_OID"));
				message.put("SENDER_TYPE", spout.getAsString("SENDER_TYPE"));
				message.put("MSG_FUNCTION_OID", spout.getAsString("MSG_FUNCTION_OID"));

				if (message.existsKey("XML"))
					message.remove("XML");
				if (message.existsKey("SIGN"))
					message.remove("SIGN");
			}
			catch (KSPException e1) {
				MkkLogger.log(MkkLevel.WARN, null, e1);
				throw e1;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return message;
	}

	/**
	 * İşlev bazında kullanıcı yetki kontrolünü yapar.
	 * 
	 * @param userCode kullanıcı tipi
	 * @param mbrId üye kodu
	 * @param msgType mesaj tipi
	 * @param msgPurpose mesaj işlevi
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(String userCode, String mbrId, String msgType, String msgPurpose) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put("USER_CODE", userCode);
		spIn.put("MBR_ID", mbrId);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_PURPOSE", msgPurpose);
		return ServiceExecuter.execute(spIn);
	}

	public static void call_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDescription, boolean newTrsansaction)
			throws KSPException {
		SP spNotification = new SP();
		try {
			spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spNotification.putAll(spin);
			spNotification.put("ORDER_INDEX", orderIndex);
			spNotification.put("ERROR_CODE", errorCode);
			spNotification.put("ERROR_DETAILS", errorDescription);

			if (newTrsansaction)
				ServiceExecuter.executeInNewTx(spNotification);
			else
				ServiceExecuter.execute(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static SP call_SECURITIES_GET_DEFINED_ISIN_MIC(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_SECURITIES_GET_SEC_CLASS_BY_ISIN_MIC_OID(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_SECURITIES_GET_DEFINED_ISIN_MIC(String isin, String mic) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN", isin);
		spIn.put("MIC", mic);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_SECURITIES_GET_DEFINED_ISIN_MIC_BY_ISIN_OID(String isinOid, String mic) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN_OID", isinOid);
		spIn.put("MIC", mic);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_SECURITIES_GET_ISIN(String isinOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		spIn.put("ISIN_OID", isinOid);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_UPDATE_ISINMIC_SEC_STAT(String isinMicOid, String secStat, String msgIdOid, boolean tx) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.UPDATE_ISINMIC_SEC_STAT);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.put("MSG_ID_OID", msgIdOid);
		spIn.put("SEC_STAT", secStat);
		return (tx ? ServiceExecuter.executeInNewTx(spIn) : ServiceExecuter.execute(spIn));
	}

	/**
	 * <b>Servis adi: </b>UPDATE_ENGINE_ISINMIC_SEC_STAT <br>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.UPDATE_ENGINE_ISINMIC_SEC_STAT)
	public static SP updateEngineIsinMicSecStat(String isinMicOid, String secStat) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		Iterator itr = null;

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select engisinmic from EngineIsinsMic engisinmic where engisinmic.isinsMicsObjid =:isinMicOid ");
			query.setParameter("isinMicOid", isinMicOid);
			itr = query.iterate();
			if (itr.hasNext()) {
				EngineIsinsMic eim = (EngineIsinsMic) itr.next();
				eim.setSecStat(secStat);
				session.update(eim);
			}
			session.flush();

			spOut.put("SONUC", "TAMAM");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	public static SP call_CANCEL_WAITING_ONLY_INSTRUCTIONS(String isinMicOid, String relMsgIdOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.INSTRUCTION_CANCEL_ONLY_INSTRUCTIONS_BY_ISIN_MIC_OID);
			temp.put("ISIN_MIC_OID", isinMicOid);
			temp.put("REL_MSG_ID_OID", relMsgIdOid);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/*
	 * Hesaba ait rehin detaylarını getiren servis
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP call_RT_FIND_ACCOUNT_RELATED_PL_LIST(String accountOid, String isinMicOid, String addDefCodeOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST);
			temp.put("ACCOUNT_OID", accountOid);
			if (null != isinMicOid)
				temp.put("ISIN_MIC_OID", isinMicOid);
			if (null != addDefCodeOid)
				temp.put("ADD_DEF_OID", addDefCodeOid);
			temp.put("TYPE", true);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/*
	 * İsin Mic Sec Stat güncelleme. Sadece giriş aşamalarında kullanılır.
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP call_GET_ISIN_MIC_BALANCE_OF_INVESTORS(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("ISINMIC_OID", isinMicOid);
		spIn.put("BALANCE_GREATER_THAN_ZERO", "");
		spIn.put("GET_ALL_BALANCES", "");
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_GET_ISIN_MIC_BALANCE_OF_MEMBERS(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_MEMBER_BALANCE_BY_ISIN);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIn);
	}

	public static DibsTCMBMKKBakiye getTcmbRecord(String isinMicOid, String date) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select tcmb from DibsTCMBMKKBakiye tcmb " +
							"where tcmb.isinMicOid=:isinMicOid " +
							"and tcmb.bakiyeTarihi=to_date(:date,'YYYYMMDD') ");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("date", date);
			List list = query.list();
			if (!list.isEmpty())
				return (DibsTCMBMKKBakiye) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static SP call_GET_ISIN_MIC_BALANCE_OF_INVESTORS_BY_DATE(String isinMicOid, String balanceDate) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE_BY_ISINMICOID_DATE);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.put("BALANCE_DATE", balanceDate);
		return ServiceExecuter.execute(spIn);
	}

	/*
	 * Kurumlar altında tanımlı olan yatırımcıların itfaya konu ISIN koduna ait HACZ Alt hesabında bakiyesi olan tüm hesapları için saklama hesabındaki kıymetlerin ait olduğu yatırımcılara ait haciz
	 * detayları ve MKK tarafından kullanıcıya haciz uygulanıp uygulanmadığı saptanır
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP call_GET_ISIN_MIC_DIST_LIST_OF_INVESTORS(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_HC_GET_DIST_BALANCES_BY_ISIN_MIC);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_ACCOUNT_GET_INVESTOR_BY_ACC_OID(String accOid) throws KSPException {
		SP spSendParams = new SP();
		spSendParams.put("ACC_OID", accOid);
		spSendParams.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
		return ServiceExecuter.execute(spSendParams);
	}

	/*
	 * AccOid ile Hesap Bilgilerini getiren servis. Sadece giriş aşamalarında kullanılır.
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP call_ACCOUNT_GET_ACCOUNT(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("OID", accOid);
		return ServiceExecuter.execute(spIn);
	}

	/*
	 * AccOid ile Hesap Bilgilerini getiren servis. Sadece giriş aşamalarında kullanılır.
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP call_ACCOUNT_GET_ACCOUNT(String mbrId, String mbrAccNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_NO", mbrAccNo);
		return ServiceExecuter.execute(spIn);
	}


	public static SP call_ACCOUNT_GET_MEMBER(String mbrId, String mbrOid) throws KSPException {
		SP outSp = null;
		SP temp = new SP();
		temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		if (StringUtils.isNotEmpty(mbrId))
			temp.put("MEMBER_ID", mbrId);
		else if (StringUtils.isNotEmpty(mbrOid))
			temp.put("OID", mbrOid);
		outSp = ServiceExecuter.execute(temp);
		return outSp;
	}

	/*
	 * AccOid ile Hesap Bilgilerini getiren servis. Sadece giriş aşamalarında kullanılır.
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP call_ACCOUNT_GET_BANK_BY_EFT_CODE(String eftCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK);
		spIn.put("EFT_CODE", eftCode);
		return ServiceExecuter.execute(spIn);
	}



	/*
	 * AccOid ile Hesap Bilgilerini getiren servis. Sadece giriş aşamalarında kullanılır.
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE(String accClass, String exchangeCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE);
		spIn.put("ACC_CLASS", accClass);
		spIn.put("EXCHANGE_CODE", exchangeCode);
		return ServiceExecuter.execute(spIn);
	}

	public static String getCurrencyCode(String isinMicOid, String currencyCodeOid) throws KSPException {
		Session session = null;
		String currency = "";
		try {
			session = HibernateUtil.getSession();
			Query qry = session.createQuery("select dt.dovizeEndeksli  from DIBSDesc dd, IsinsMic im, DIBSTuru dt " +
					"where dd.isinOid = im.isin.objid " +
					"and im.objid =:isinMicOid " +
					"and dd.dibsTuru = dt.objid ");

			qry.setParameter("isinMicOid", isinMicOid);
			Iterator itr = qry.iterate();
			if (itr.hasNext()) {
				String dovizeEndeksli = itr.next().toString();
				if (StringUtils.equals(dovizeEndeksli, "0")) {
					currency = currencyCodeOid;
				}
				else if (StringUtils.equals(dovizeEndeksli, "1")) {
					currency = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY).getObjid();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return currency;
	}

	/*
	 * AccOid ile Hesap Bilgilerini getiren servis. Sadece giriş aşamalarında kullanılır.
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP call_ACCOUNT_GET_BANK_BRANCH(String eftCode, String branchCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK_BRANCH);
		spIn.put("EFT_CODE", eftCode);
		spIn.put("BRANCH_CODE", branchCode);
		return ServiceExecuter.execute(spIn);
	}

	public static SP getHcListByAccOid(String accOid) throws KSPException {
		SP outSp = new SP();

		outSp.put("MKK_HC_ACC_OID", accOid);
		outSp.setServiceName(MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS);// "MKK_HC_FIND_ACC_RELATED_DISTRESS");
		return ServiceExecuter.execute(outSp);
	}

	public static void exitHcTransaction(String hcListOid, String isinMicOid, String addDefCodeOid, BigDecimal amount, String reason)
			throws KSPException {
		SP distressCancelSp = new SP();
		distressCancelSp.setServiceName(MksServiceEnum.MKK_HC_EXIT_HC_TRANSACTION);// "MKK_HC_EXIT_HC_TRANSACTION");
		distressCancelSp.put("MKK_HC_LIST_OID", hcListOid);
		distressCancelSp.put("MKK_HC_ISIN_MIC_OID", isinMicOid);
		distressCancelSp.put("MKK_HC_ADD_DEF_CODE_OID", addDefCodeOid);
		distressCancelSp.put("MKK_HC_AMOUNT", amount);
		distressCancelSp.put("MKK_HC_REASON", reason);
		ServiceExecuter.execute(distressCancelSp);
	}

	public static SP findIsinRelatedPlLists(String isinMicOid, String addDefCodeOid) throws KSPException {
		SP plSp = new SP();
		plSp.put("ISIN_MIC_OID", isinMicOid);
		if (!"".equals(addDefCodeOid))
			plSp.put("ADD_DEF_CODE", addDefCodeOid);

		plSp.setServiceName(MksServiceEnum.MKK_FIND_ISIN_RELATED_PL_LISTS);

		return ServiceExecuter.execute(plSp);
	}

	public static void insertPlExitEntryWithPlOid(String plOid, String reason,
			String msgIdOid, String sender, String isinMicOid,
			String addDefCodeOid, BigDecimal amount) throws KSPException {
		SP spSendParams = new SP();
		spSendParams
				.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID);// "MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID");
		spSendParams.put("PL_OID", plOid);
		spSendParams.put("REASON", reason);
		spSendParams.put("MSG_ID_OID", msgIdOid);
		spSendParams.put("SENDER", sender);
		spSendParams.put("ISIN_MIC_OID", isinMicOid);
		spSendParams.put("ADD_DEF_OID", addDefCodeOid);
		spSendParams.put("AMOUNT", amount);
		ServiceExecuter.execute(spSendParams);
	}

	/*
	 * Talimat oluşturur. @param date @param sdrMbrOid @param rcvMbrOid
	 * 
	 * @param sdrAccOid @param rcvAccOid @param sdrSubAccOid @param rcvSubAccOid @param isinMicOid @param addDefCodeOid @param amount
	 * 
	 * @param instCode @param msgIdOid @param msgSeqNo @return @throws Exception
	 */
	public static SP createInstruction(String date, String sdrMbrOid, String rcvMbrOid, String sdrAccOid, String rcvAccOid, String sdrSubAccOid,
			String rcvSubAccOid, String isinMicOid, String addDefCodeOid, BigDecimal amount, String instCode, String msgIdOid, String msgSeqNo,
			BigDecimal priority) throws KSPException {
		return createInstruction(date, sdrMbrOid, rcvMbrOid, sdrAccOid, rcvAccOid, sdrSubAccOid, rcvSubAccOid, isinMicOid, addDefCodeOid, amount,
				instCode, msgIdOid, msgSeqNo, KSPConstants.ANLIK, priority);
	}

	/*
	 * Talimat oluşturur.
	 * 
	 * @param date
	 * 
	 * @param sdrMbrOid
	 * 
	 * @param rcvMbrOid
	 * 
	 * @param sdrAccOid
	 * 
	 * @param rcvAccOid
	 * 
	 * @param sdrSubAccOid
	 * 
	 * @param rcvSubAccOid
	 * 
	 * @param isinMicOid
	 * 
	 * @param addDefCodeOid
	 * 
	 * @param amount
	 * 
	 * @param instCode
	 * 
	 * @param msgIdOid
	 * 
	 * @param msgSeqNo
	 * 
	 * @return
	 * 
	 * @throws Exception
	 */
	private static final SP createInstruction(String date, String sdrMbrOid,
			String rcvMbrOid, String sdrAccOid, String rcvAccOid,
			String sdrSubAccOid, String rcvSubAccOid, String isinMicOid,
			String addDefCodeOid, BigDecimal amount, String instCode,
			String msgIdOid, String msgSeqNo, String instStatus,
			BigDecimal priority) throws KSPException {

		String talimatId = getTalimatID();

		MKKDateTime startDate = new MKKDateTime(true);
		MKKDateTime valorDate = new MKKDateTime(date);
		if (MKKDateTimeUtil.isBeforeDate(startDate, valorDate))
			startDate = valorDate;
		String startDateStr = startDate.toDateString();

		SP instSp = new SP();
		instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instSp.put("MKK_INST_CODE", instCode);
		instSp = ServiceExecuter.execute(instSp);
		String instCodeOid = instSp.getAsString("MKK_INST_CODE_OID");

		if (priority == null)
			priority = RedemptionConstants.DEFAULT_INSTRUCTION_PRIORITY;

		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

		spIn.put("MKK_INST_ID", talimatId);
		spIn.put("MKK_INST_SEQ_NO", Integer.toString(1));
		spIn.put("MKK_INST_CODE_OID", instCodeOid);
		spIn.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
		spIn.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
		spIn.put("MKK_INST_STATUS", instStatus);// KSPConstants.ANLIK);
		spIn.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
		spIn.put("MKK_INST_AMOUNT", amount);
		spIn.put("MKK_INST_REMAINDER", amount);
		spIn.put("MKK_INST_START_DATE", startDateStr);
		spIn.put("MKK_INST_START_TIME", DEFAULT_INST_START_TIME);
		spIn.put("MKK_INST_END_DATE", startDateStr);
		spIn.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
		spIn.put("MKK_INST_PIECED", KSPConstants.HAYIR);
		spIn.put("MKK_INST_PRIORITY", priority);
		spIn.put("MKK_INST_FROM_MEMBER_OID", sdrMbrOid);
		spIn.put("MKK_INST_TO_MEMBER_OID", rcvMbrOid);
		spIn.put("MKK_INST_FROM_ACC_OID", sdrAccOid);
		spIn.put("MKK_INST_TO_ACC_OID", rcvAccOid);
		spIn.put("MKK_INST_ISINMIC_OID", isinMicOid);
		spIn.put("MKK_INST_FROM_SUB_OID", sdrSubAccOid);
		spIn.put("MKK_INST_TO_SUB_OID", rcvSubAccOid);
		spIn.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0"));
		if (!msgSeqNo.equals(""))
			spIn.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
		else
			spIn.put("MKK_INST_MSG_SEQ_NO", "1");
		spIn.put("MKK_INST_MSG_ID_OID", msgIdOid);

		return ServiceExecuter.execute(spIn);

	}

	/*
	 * Talimat oluştururken kullanılacak olan TalimatId'yi üretir @return
	 * 
	 * @throws KSPException
	 */
	private static final String getTalimatID() throws KSPException {
		try {
			// Take Talimat Id'si
			return HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/*
	 * Verilen sequence için Referans Numarası refNo üretir. Sadece giriş aşamalarında kullanılır.
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String generateReferenceNo(String sequence) throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator(sequence);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/*
	 * Odeme Yapilacak Kiymet . Sadece giriş aşamalarında kullanılır.
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static OdemeYapilacakKiymet getOdemeYapilacakKiymet(String objid) throws Exception {
		Session session = HibernateUtil.getSession();
		OdemeYapilacakKiymet oyk = session.get(OdemeYapilacakKiymet.class, objid);
		return oyk;
	}

	public static List getOdemeYapilacakKiymetMiktari(String objid) throws Exception {
		Session session = null;
		List list = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select oyk from OdemeYapilacakKiymetMiktari oyk "
					+ "where oyk.odemeYapilacakKiymet.objid = :objid ");
			query.setParameter("objid", objid);

			list = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return list;
	}

	/**
	 * isin ve mic değerleri verilen kaydın isin_mic değerlerini döner.
	 * 
	 * @author hasan
	 *
	 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
	 */
	public static SP call_GET_DEFINED_ISINMIC(SP isinMic) throws KSPException {
		SP spout = null;
		try {
			isinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			spout = ServiceExecuter.execute(isinMic);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * isin ve mic değerleri verilen kaydın isin_mic değerlerini döner.
	 * 
	 * @author hasan
	 *
	 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
	 */
	public static SP call_GET_DEFINED_ISIN(String isinOid, String isin) throws KSPException {
		SP spout = new SP();
		try {
			if (!"".equals(isin))
				spout.put("ISIN", isin);
			else
				spout.put("ISIN_OID", isinOid);
			spout.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			return ServiceExecuter.execute(spout);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * ISIN_OID değerine sahip DIBS_COUPON bilgilerini döner.
	 * 
	 * @author hasan
	 *
	 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
	 */
	public static SP call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSCOUPON_BY_ISINOID(String isinOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSCOUPON_BY_ISINOID);
			temp.put("ISIN_OID", isinOid);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	// new
	public static SP call_SERVICE_DIBS_MENKULKIYMET_GET_VDMK_CP_DESC_BY_ISINOID(String isinOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_VDMKCOUPON_BY_ISINOID);
			temp.put("ISIN_OID", isinOid);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static SP call_SERVICE_DIBS_MENKULKIYMET_GET_GMS_CP_DESC_BY_ISINOID(String isinOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_GMSCOUPON_BY_ISINOID);
			temp.put("ISIN_OID", isinOid);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static SP call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSANUITE_BY_ISINOID(String isinOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSANUITE_BY_ISINOID);
			temp.put("ISIN_OID", isinOid);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * ISIN_OID değerine sahip DIBS_COUPON bilgilerini döner.
	 * 
	 * @author hasan
	 *
	 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
	 */
	public static SP call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID(String isinOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID);
			temp.put("ISIN_OID", isinOid);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
	 */
	public static SP getTaksitliItfaByIsinOid(String isinOid, String odemeTarihi) throws KSPException {

		SP spout = new SP();
		Session session = null;

		try {

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ti from TaksitliItfa ti where ti.isinOid = :isinOid and ti.odemeTarihi = to_date(:odemeTarihi,'YYYYMMDD')  ");
			query.setParameter("isinOid", isinOid);
			query.setParameter("odemeTarihi", odemeTarihi);
			List<?> list = query.list();
			TaksitliItfa tkstItf;

			if (list.size() > 0) {
				tkstItf = (TaksitliItfa) list.get(0);
				spout.put("OBJID", tkstItf.getObjid());
				spout.put("ODEME_DOVIZ_KURU", tkstItf.getOdemeDovizKuru());
				spout.put("ODEME_ORANI", tkstItf.getOdemeOrani());
				spout.put("ODEME_TARIHI", tkstItf.getOdemeTarihi().toString());
				HibernateUtil.evict(tkstItf);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;

	}

	// new
	public static SP call_SERVICE_DIBS_MENKULKIYMET_GET_VDMKDESC_BY_ISINOID(String isinOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_VDMKDESC_BY_ISINOID);
			temp.put("ISIN_OID", isinOid);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static SP call_SERVICE_DIBS_MENKULKIYMET_GET_GMSDESC_BY_ISINOID(String isinOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_GMSDESC_BY_ISINOID);
			temp.put("ISIN_OID", isinOid);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}
	/**
	 * Ödeme Yapılacak Kıymet referansına ait TCMB ITFA KUPON BILGILERI listesindeki kayıtlardan Banka Kodu:0132, Şube Kodu:99999 ve Hesap numarası seçili ısın’ın döviz kodunda ve muhabir banka hesap
	 * tipi 14 olan kaydın Toplam Nominal değeri hesaplanır.
	 * 
	 *
	 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
	 */
	public static String calculateTCMBNominal(String odemeYapilacakKiymetOid, String dovizKodu) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String takasEftOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BY_EFT_CODE(TAKASBANK_EFT_CODE).getAsString("BANK_OID");
			String mkkBranchOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(TAKASBANK_EFT_CODE, MKK_BANK_BRANCH_CODE)
					.getAsString("BANK_BRANCH_OID");
			String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("14", dovizKodu)
					.getAsString("ACCOUNT_NO");
			Query<?> query = session.createQuery("select sum(tb.toplamNominal) from TCMBBilgileri tb " +
					"where tb.odemeYapilacakKiymet.objid = :odemeYapilacakKiymetOid " +
					"and tb.bankOid = :bankOid " +
					"and tb.bankBranchOid = :bankBranchOid " +
					"and tb.hesapNo = :hesapNo ");
			query.setParameter("odemeYapilacakKiymetOid", odemeYapilacakKiymetOid);
			query.setParameter("bankOid", takasEftOid);
			query.setParameter("bankBranchOid", mkkBranchOid);
			query.setParameter("hesapNo", odemeYapilacakHesapNo);
			List list = query.list();
			if (list.size() == 1)
				if (list.get(0) != null)
					return list.get(0).toString();
				else
					return "0";
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static String getCorrBankAccBalance(String bankBranchOid, String accNo, String currCodeOid, String mbrIdOid) throws KSPException {

		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.CASH_GET_CORRBANK_ACC_BALANCE);
			temp.put("BANK_BRANCH_CODE_OID", bankBranchOid);
			temp.put("ACCOUNT_NO", accNo);
			temp.put("CURR_CODE_OID", currCodeOid);
			if (!mbrIdOid.equals(""))
				temp.put("MBR_ID_OID", mbrIdOid);
			SP spout = ServiceExecuter.execute(temp);
			if (spout.existsKey("BALANCE"))
				return spout.getAsString("BALANCE");
			else
				return "0";
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * objid'si verilen subacc bilgilerini döner.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static SP getSubAccountFromOid(String subAccOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
			temp.put("subAccOid", subAccOid);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * code bilgisi verilen subacc bilgilerini döner.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static SP getSubAccountByCode(String subAccCode) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			temp.put("subAccCode", subAccCode);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/*
	 * Kodu bilinen AltHesabın OID'sini bulur.
	 * 
	 * @param subAccCode
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getSubAccountOidFromCode(String subAccCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);// "GET_SUBACCOUNT_FROM_CODE");
		spIn.put("subAccCode", subAccCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("subAccOid"))
			return spOut.getAsString("subAccOid");
		return null;
	}

	public static Isin getIsinByIsinMicOid(String isinMicOid) throws KSPException {
		IsinsMic isinMic = null;
		try {
			Session session = HibernateUtil.getSession();
			isinMic = session.get(IsinsMic.class, isinMicOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		if (null != isinMic)
			return isinMic.getIsin();
		return null;
	}

	/**
	 * DIBS_ITFA_GET_ODEME_YAPILCAK_KIYMET_BY_OID
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_GET_ODEME_YAPILCAK_KIYMET_BY_OID)
	public SP getDibsOdemeYapilacakKiymetByOid(SP spin)
			throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select oyk from OdemeYapilacakKiymet oyk "
							+ "where oyk.objid = :objid ");
			query.setParameter("objid", spin.getAsString("OYK_OBJID"));
			it = query.iterate();
			if (it.hasNext()) {
				OdemeYapilacakKiymet oyk = (OdemeYapilacakKiymet) it.next();
				spout.put("OBJID", oyk.getObjid());
				spout.put("ISIN_MIC_OID", oyk.getIsinMicOid());
				spout.put("ISLEM_TURU", oyk.getIslemTuru());
				spout.put("MESAJ_NO", oyk.getMesajNo());
				spout.put("OP_STAT", oyk.getOpStat());
				spout.put("REF_NO", oyk.getRefNo());
				spout.put("TCMB_RAPOR_FLAG", oyk.getTcmbRaporFlag());
				spout.put("MESAJ_TARIHI", MKKDateTimeUtil.formatAsMKKDate(oyk.getMesajTarihi()));
				spout.put("VADE_TARIHI", MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	/**
	 * DIBS_ITFA_GET_ISINMIC_OLD_BALANCES
	 * 
	 * @param spin
	 * @return spout
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_GET_ISINMIC_OLD_BALANCES)
	public SP getIsinMicOldBalances(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			String isinMicOid = spin.getAsString("ISIN_MIC_OID");
			String balDate = spin.getAsString("BALANCE_DATE");
			session = HibernateUtil.getSession();
			String sqlStr = "select bal " + "from OldBalanceDetails as bal "
					+ "where bal.isinMicOid =:isinMicOid "
					+ "and bal.balTarih = to_date(:balDate,'YYYYMMDD')  ";

			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("balDate", balDate);

			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				OldBalanceDetails balance = (OldBalanceDetails) list.get(i);
				spout.put("BALANCE", i, "BALANCE_DATE", balance.getBalTarih().toString());
				spout.put("BALANCE", i, "CSD_ACC_ID_OID", balance.getCsdAccIdOid());
				spout.put("BALANCE", i, "ISIN_MIC_OID", balance.getIsinMicOid());
				spout.put("BALANCE", i, "ADD_DEF_CODE_OID", balance.getAddDefCodeOid());
				spout.put("BALANCE", i, "BALANCE", balance.getBalance().toString());
				spout.put("BALANCE", i, "PL_LIST_OID", balance.getPlListOid());
				spout.put("BALANCE", i, "MBR_ID_OID", balance.getMbrIdOid());
				spout.put("BALANCE", i, "SUB_ACC_CODE_OID", balance.getSubAccCodeOid());
				spout.put("BALANCE", i, "DIST_LIST_OID", balance.getDistListOid());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static SP call_INSTRUCTION_GET_BALANCE(String accOid, String subAccOid, String addDefOid, String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("SUBACCOUNT_OID", subAccOid);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.put("ADD_DEF_CODE_OID", addDefOid);
		return ServiceExecuter.execute(spIn);
	}

	/*
	 * Gönderilen bilgilerin Rehin Teminat'a girişini yapar.
	 * 
	 * @param plListOid
	 * 
	 * @param reason
	 * 
	 * @param msgIdOid
	 * 
	 * @param sender
	 * 
	 * @param isinMicOid
	 * 
	 * @param addDefOid
	 * 
	 * @param amount
	 * 
	 * @throws KSPException
	 */
	public static void insertNewPlEntry(String plListOid, String reason, String msgIdOid, BigDecimal msgSeqNo, String sender, String isinMicOid,
			String addDefOid, BigDecimal amount) throws KSPException {
		SP plSp = new SP();

		plSp.put("PL_LIST_OID", plListOid);
		plSp.put("REASON", reason);
		plSp.put("MSG_ID_OID", msgIdOid);
		plSp.put("MSG_SEQ_NO", msgSeqNo);
		plSp.put("SENDER", sender);
		plSp.put("ISIN_MIC_OID", isinMicOid);
		plSp.put("ADD_DEF_OID", addDefOid);
		plSp.put("AMOUNT", amount);
		plSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_ENTRY);// "MKK_RT_INSERT_NEW_ENTRY");

		ServiceExecuter.execute(plSp);
	}

	/*
	 * Kodu verilen ek tanımın OID'sini döner.
	 * 
	 * @param addDefCode
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String call_SECURITIES_GET_ADDITIONAL_DEF(String addDefCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);// "SECURITIES_GET_ADDITIONAL_DEF");
		spIn.put("ADD_DEF_CODE", addDefCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ADD_DEF_OID"))
			return spOut.getAsString("ADD_DEF_OID");
		return null;
	}

	/*
	 * Kodu bilinen AltHesabın OID'sini bulur.
	 * 
	 * @param subAccCode
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String call_ACCOUNT_GET_SUBACCOUNT_FROM_CODE(String subAccCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);// "GET_SUBACCOUNT_FROM_CODE");
		spIn.put("subAccCode", subAccCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("subAccOid"))
			return spOut.getAsString("subAccOid");
		return null;
	}





	/*
	 * OID'si verilen Isin'ın kodunu döner.
	 * 
	 * @param isinOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getIsinCode(String isinOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);// "SECURITIES_GET_ISIN");
		spIn.put("ISIN_OID", isinOid);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ISIN"))
			return spOut.getAsString("ISIN");
		return null;
	}

	/*
	 * Isin ve Mic alıp IsinMicOid döner.
	 * 
	 * @param isin
	 * 
	 * @param mic
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getIsinMicOid(String isin, String mic) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);// "SECURITIES_GET_DEFINED_ISIN_MIC");
		spIn.put("ISIN", isin);
		spIn.put("MIC", mic);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ISIN_MIC_OID"))
			return spOut.getAsString("ISIN_MIC_OID");
		return null;
	}

	/*
	 * Isin veya IsinOid degerlerini SP icinde alip OSTDesc döner.
	 * 
	 * @param isin
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static OSTDesc getOSTDescByIsin(SP isinSP) throws KSPException {
		Session session = null;
		Query<?> query = null;
		OSTDesc ostDesc = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder sqlStr = new StringBuilder();
			if (isinSP.existsKey("ISIN")) {
				sqlStr.append("select ostd ")
						.append(" from Isin as i, OSTDesc as ostd, DIBSDesc dd ")
						.append(" where i.objid = dd.isinOid ")
						.append(" and ostd.objid = dd.ostDescOid ")
						.append(" and i.isin = :isin ");
				query = session.createQuery(sqlStr.toString());
				query.setParameter("isin", isinSP.getAsString("ISIN"));
			}
			else if (isinSP.existsKey("ISIN_OID")) {
				sqlStr.append("select ostd from OSTDesc as ostd, DIBSDesc dd ")
						.append(" where ostd.objid = dd.ostDescOid ")
						.append(" and dd.isinOid =:isinOid ");
				query = session.createQuery(sqlStr.toString());
				query.setParameter("isinOid", isinSP.getAsString("ISIN_OID"));
			}
			if (query != null) {
				Iterator it = query.iterate();
				if (it.hasNext()) {
					ostDesc = (OSTDesc) it.next();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return ostDesc;
	}

	/*
	 * 
	 * @param userCode
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP getDefinedUser(String userCode) throws KSPException {
		SP memSp = new SP();
		memSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);// "ACCESS_CONTROL_GET_DEFINED_USER");
		memSp.put("USER_CODE", userCode);
		return ServiceExecuter.execute(memSp);
	}



	/*
	 * Oid'si verilen Ek tanımın kodunu döner.
	 * 
	 * @param addDefOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getAddDefCodeOid(String addDefCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);// "SECURITIES_GET_ADDITIONAL_DEF");
		spIn.put("ADD_DEF_CODE", addDefCode);
		SP spOut = ServiceExecuter.execute(spIn);
		// ADDITIONAL DEFINITION tanımlı olmalı
		if (spOut.existsKey("ADD_DEF_OID"))
			return spOut.getAsString("ADD_DEF_OID");
		return null;
	}

	/*
	 * Oid'si verilen Ek tanımın kodunu döner.
	 * 
	 * @param addDefOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getAddDefCode(String addDefCodeOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);// "SECURITIES_GET_ADDITIONAL_DEF");
		spIn.put("ADD_DEF_OID", addDefCodeOid);
		SP spOut = ServiceExecuter.execute(spIn);
		// ADDITIONAL DEFINITION tanımlı olmalı
		if (spOut.existsKey("ADD_DEF_CODE"))
			return spOut.getAsString("ADD_DEF_CODE");
		return null;
	}

	public static BigDecimal getSumSubAccountBalance(String subAccCode, String isinMicOid) throws KSPException {
		Session session = null;
		BigDecimal balance = new BigDecimal(0);
		try {
			session = HibernateUtil.getSession();
			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append("select  b.balance " +
					" from Balance b, SubAccount sa " +
					" where b.isinMicOid = :isinMicOid " +
					" and b.subAccountOid = sa.objid " +
					" and b.isLast = 'E' " +
					" and sa.subAccCode = :subAccCode ");
			Query<?> query = session.createQuery(sqlStr.toString());
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("subAccCode", subAccCode);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				balance = balance.add(null == ((BigDecimal) list.get(i)) ? new BigDecimal(0) : ((BigDecimal) list.get(i)));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return balance;
	}

	@SuppressWarnings("unchecked")
	public static List<Object[]> getSubAccountBalances(String subAccCode, String isinMicOid) throws KSPException {
		List<Object[]>  list = null;
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append(
					"select aim.memberByMbrIdOid.mbrId, aim.mbrAccNo, b.accountOid, b.balance, sad.addDefCode, b.objid, b.isinMicOid, b.subAccountOid "
							+
							" from Balance b, AccsInMbr aim, SubAccount sa, SecAdditionalDef sad " +
							" where b.isinMicOid = :isinMicOid " +
							" and b.subAccountOid = sa.objid " +
							" and b.accountOid = aim.account.objid " +
							" and b.mbrIdOid = aim.memberByMbrIdOid.objid " +
							" and b.addDefCodeOid = sad.objid " +
							" and b.isLast = 'E' " +
							" and b.balance > :zero " +
							" and sa.subAccCode = :subAccCode ");
			
			Query<Object[]> query = session.createQuery(sqlStr.toString());
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("subAccCode", subAccCode);
			query.setParameter("zero", new BigDecimal(0));
			list = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return list;
	}

	/**
	 * verilen parametrelere gore Odeme Bilgilerindeki ilk kaydi getirir
	 */
	public static OdemeBilgileri getOdemeBilgisi(String opStat, String odemeBilgileriRefNo) throws KSPException {
		OdemeBilgileri odemeBilgileri = null;
		try {
			Session session = HibernateUtil.getSession();
			Query q = session.createQuery("select ob from OdemeBilgileri ob where ob.refNo=:refNo and ob.opStat=:opStat");
			q.setParameter("refNo", odemeBilgileriRefNo);
			q.setParameter("opStat", opStat);

			List lst = q.list();
			if (lst.size() == 0)
				return null;

			odemeBilgileri = (OdemeBilgileri) lst.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return odemeBilgileri;
	}

	public static OdemeBilgileri getOdemeBilgisi(String odemeBilgileriOid) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query q = session.createQuery("select ob from OdemeBilgileri ob where ob.objid=:objid ");
			q.setParameter("objid", odemeBilgileriOid);

			List lst = q.list();
			if (lst.size() == 0)
				return null;

			return (OdemeBilgileri) lst.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * verilen parametrelere gore OdemeYapilmayacaklardaki aktif ilk kaydi getirir
	 */
	public static OdemeYapilmayacaklar getOdemeYapilmayacak(
			String opStat, String odemeBilgileriRefNo) throws KSPException {
		OdemeYapilmayacaklar odemeYapilmayacaklar = null;
		try {
			Session session = HibernateUtil.getSession();
			Query q = session.createQuery("select oy from OdemeYapilmayacaklar oy " +
					" where 1=1 " +
					"  and oy.odemeBilgileriRefNo=:odemeBilgileriRefNo " +
					"  and oy.opStat=:opStat and oy.apFlag='A' ");
			q.setParameter("odemeBilgileriRefNo", odemeBilgileriRefNo);
			q.setParameter("opStat", opStat);

			List lst = q.list();
			if (lst.size() == 0)
				return null;

			odemeYapilmayacaklar = (OdemeYapilmayacaklar) lst.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return odemeYapilmayacaklar;
	}

	public static void validateIban(String iban) throws KSPException {
		SP ibanSP = new SP();
		ibanSP.setServiceName(MksServiceEnum.COMMONS_VALIDATE_IBAN);
		ibanSP.put("IBAN", iban);
		ServiceExecuter.execute(ibanSP);
	}

	/**
	 * Verilen kiymet, vade tarihi ve islem turune (ITFA, KUPON) gore OdemeYapilacakKiymet kaydi yaratilir.
	 * 
	 * @param session
	 * @param isinMicOid
	 * @param vadeTarihi
	 * @throws KSPException
	 */
	public static void createOdemeYapilacakKiymet(String isinMicOid, Date vadeTarihi, String islemTuru, Date varantSonIslemTarihi) throws KSPException {
		try {
			SP tempSP = new SP();
			tempSP.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
			tempSP.put("ISIN_MIC_OID", isinMicOid);
			tempSP.put("VADE_TARIHI", vadeTarihi.toString().substring(0, 10).replaceAll("-", ""));
			tempSP.put("ISLEM_TURU", islemTuru);
			if (varantSonIslemTarihi != null)
				tempSP.put("VARANT_SON_ISLEM_TARIHI", varantSonIslemTarihi.toString());
			tempSP.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
			tempSP.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
			ServiceExecuter.execute(tempSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@MksService(serviceName = MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET)
	public SP createOdemeYapilacakKiymet(SP inSP) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			OdemeYapilacakKiymet oyk = new OdemeYapilacakKiymet();
			oyk.setRefNo(RedemptionUtil.generateReferenceNo(RedemptionConstants.SEQUENCE_ODEME_YAPILACAK_KIYMET));
			oyk.setIsinMicOid(inSP.getAsString("ISIN_MIC_OID"));
			oyk.setVadeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(inSP.getAsString("VADE_TARIHI")));
			oyk.setMesajTarihi(new MKKDateTime().getDateTime());
			oyk.setIslemTuru(inSP.getAsString("ISLEM_TURU"));
			oyk.setOpStat(inSP.getAsString("OP_STAT"));
			oyk.setTcmbRaporFlag(inSP.getAsString("TCMB_RAPOR_FLAG"));
			if (inSP.existsAndNotBlank("VARANT_SON_ISLEM_TARIHI"))
				oyk.setVarantSonIslemTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(inSP.getAsString("VARANT_SON_ISLEM_TARIHI")));
			session.save(oyk);
			session.flush();
			spout.put("OYK_OID", oyk.getObjid());
			HibernateUtil.evict(oyk);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.DIBS_CREATE_ODEME_BILGILERI)
	public SP createOdemeBilgileri(SP inSP) throws KSPException {
		Session session = null;
		try {
			// SP isinMicSp = RedemptionUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(inSP.getAsString("ISIN_MIC_OID"));
			session = HibernateUtil.getSession();

			OdemeBilgileri odemeBilgileri = new OdemeBilgileri();
			String refNo = RedemptionUtil.generateReferenceNo(RedemptionConstants.SEQUENCE_ODEME_BILGILERI);
			odemeBilgileri.setRefNo(refNo);
			odemeBilgileri.setIsinMicOid(inSP.getAsString("ISIN_MIC_OID"));
			OdemeYapilacakKiymet oyk = session.get(OdemeYapilacakKiymet.class, inSP.getAsString("OYK_OID"));
			odemeBilgileri.setOdemeYapilacakKiymet(oyk);
			odemeBilgileri.setCsdAccIdOid(inSP.getAsString("CSD_ACC_ID_OID"));
			odemeBilgileri.setSubAccountOid(inSP.getAsString("SUB_ACC_ID_OID"));
			odemeBilgileri.setNominal(new BigDecimal(inSP.getAsString("BALANCE")));
			boolean tvsTavControl = false;
			if (inSP.existsKey("IK26"))
				if (inSP.get("IK26").toBoolean() && StringUtils.isEmpty(inSP.getAsString("NAKAVT_TARIHI")))
					tvsTavControl = true;

			MkkLogger.log(MkkLevel.INFO, "DIBS_CREATE_ODEME_BILGILERI >> " + "OYK OID : " + oyk.getObjid());

			if ((inSP.getAsString("ACCOUNT_CLASS").equals(KSPConstants.IHRACCI_HAVUZ_HESABI)
					|| inSP.getAsString("ACCOUNT_CLASS").equals(KSPConstants.IHRACCI_VARANT_SAKLAMA_HESABI)
					|| inSP.getAsString("ACCOUNT_CLASS").equals(KSPConstants.YURTDISI_IHRAC_HESABI))
					|| tvsTavControl ||
					RedemptionUtil.hasPaymentPolicy(inSP.getAsString("IHRAC_MBR_ID_OID"), inSP.getAsString("SEC_TYPE_CODE_OID"),
							inSP.getAsString("CSD_ACC_ID_OID"))) {
				odemeBilgileri.setOpStat(RedemptionConstants.ODEME_YAPILMAYACAK);
				// Hesap sınıfı '17' ve '33' için bir önceki adımda 'OY' olarak
				// yaratılan herbir kayıt için;
				// DIBS_ODEME_YAPILMAYACAKLAR tablosunda aşağıdaki verilerle
				// kayıt yaratılır.

				OdemeYapilmayacaklar odemeYapilmayacaklar = new OdemeYapilmayacaklar();
				odemeYapilmayacaklar.setRefNo(oyk.getRefNo());
				odemeYapilmayacaklar.setIslemTuru(oyk.getIslemTuru());
				odemeYapilmayacaklar.setMbrIdOid(inSP.getAsString("IHRAC_MBR_ID_OID"));
				odemeYapilmayacaklar.setCsdAccIdOid(inSP.getAsString("CSD_ACC_ID_OID"));
				odemeYapilmayacaklar.setSubAccountOid(inSP.getAsString("SUB_ACC_ID_OID"));
				odemeYapilmayacaklar.setIsinMicOid(inSP.getAsString("ISIN_MIC_OID"));
				odemeYapilmayacaklar.setOpStat(RedemptionConstants.ODEME_BILGILERI_ONAY);
				odemeYapilmayacaklar.setMsgOid(inSP.getAsString("MESSAGE_OID"));

				SP spUser = new SP();
				spUser.put("USER_CODE", KSPConstants.MKK_BATCH_USER);
				spUser.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				spUser = ServiceExecuter.execute(spUser);
				odemeYapilmayacaklar.setMbrUserOid(spUser.getAsString("USER_OID"));
				odemeYapilmayacaklar.setApFlag("A");
				odemeYapilmayacaklar.setOdemeBilgileriRefNo(refNo);
				odemeYapilmayacaklar.setAmount(new BigDecimal(inSP.getAsString("BALANCE")));
				session.save(odemeYapilmayacaklar);

			}
			else {
				odemeBilgileri.setOpStat(RedemptionConstants.ODEME_BILGILERI_GIRIS);
			}

			odemeBilgileri.setSecAddDefCodeOid(inSP.getAsString("ADD_DEF_CODE_OID"));
			session.save(odemeBilgileri);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, "DIBS_CREATE_ODEME_BILGILERI >> " + "OYK OID : " + oyk.getObjid() + " OdemeBilgileri Oid " + odemeBilgileri.getObjid());

			if (inSP.getAsString("RHNA_OID").equals(inSP.getAsString("SUB_ACC_ID_OID"))
					|| inSP.getAsString("RHNV_OID").equals(inSP.getAsString("SUB_ACC_ID_OID"))) {
				SP spRhn = RedemptionUtil.call_RT_FIND_ACCOUNT_RELATED_PL_LIST(inSP.getAsString("CSD_ACC_ID_OID"), inSP.getAsString("ISIN_MIC_OID"),
						inSP.getAsString("ADD_DEF_CODE_OID"));
				for (int j = 0; j < spRhn.getSize("TABLE"); j++) {
					BigDecimal plBalance = spRhn.get("TABLE", j, "AMOUNT").toBigDecimal();
					String sdrMemberOid = spRhn.getAsString("TABLE", j, "SENDER_MEMBER");
					String sdrAccOid = spRhn.getAsString("TABLE", j, "SENDER_ACCOUNT");
					String plListOid = spRhn.getAsString("TABLE", j, "PL_LIST_OID");

					RehinDetay rehinDetay = new RehinDetay();
					rehinDetay.setOdemeBilgileri(odemeBilgileri);
					rehinDetay.setRehinTutari(plBalance);
					rehinDetay.setCsdAccIdOid(sdrAccOid);
					rehinDetay.setMbrIdOid(sdrMemberOid);
					rehinDetay.setPlListOid(plListOid);
					session.save(rehinDetay);
					session.flush();
				}
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.DIBS_CREATE_ODEME_BILGILERI_IK36)
	public SP createOdemeBilgileriIK36(SP inSP) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			OdemeBilgileri ob = new OdemeBilgileri();
			String refNo = RedemptionUtil.generateReferenceNo(RedemptionConstants.SEQUENCE_ODEME_BILGILERI);
			OdemeYapilacakKiymet oyk = session.get(OdemeYapilacakKiymet.class, inSP.getAsString("OYK_OID"));
			ob.setOdemeYapilacakKiymet(oyk);
			ob.setRefNo(refNo);
			ob.setIsinMicOid(inSP.getAsString("ISIN_MIC_OID"));
			ob.setCsdAccIdOid(inSP.getAsString("CSD_ACC_ID_OID"));
			ob.setSubAccountOid(inSP.getAsString("SUB_ACC_ID_OID"));
			ob.setNominal(inSP.get("NOMINAL").toBigDecimal());
			String accClass = RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(ob.getCsdAccIdOid()).getAsString("ACC_CLASS");

			if (RedemptionUtil.hasPaymentPolicy(inSP.getAsString("IHRAC_MBR_ID_OID"), inSP.getAsString("SEC_TYPE_CODE_OID"),
					inSP.getAsString("CSD_ACC_ID_OID")) || StringUtils.equals(accClass, KSPConstants.IHRACCI_HAVUZ_HESABI)
					|| StringUtils.equals(accClass, KSPConstants.IHRACCI_VARANT_SAKLAMA_HESABI)
					|| StringUtils.equals(accClass, KSPConstants.YURTDISI_IHRAC_HESABI)) {
				ob.setOpStat(RedemptionConstants.ODEME_YAPILMAYACAK);
				OdemeYapilmayacaklar odemeYapilmayacaklar = new OdemeYapilmayacaklar();
				odemeYapilmayacaklar.setRefNo(oyk.getRefNo());
				odemeYapilmayacaklar.setIslemTuru(oyk.getIslemTuru());
				odemeYapilmayacaklar.setMbrIdOid(inSP.getAsString("IHRAC_MBR_ID_OID"));
				odemeYapilmayacaklar.setCsdAccIdOid(inSP.getAsString("CSD_ACC_ID_OID"));
				odemeYapilmayacaklar.setSubAccountOid(inSP.getAsString("SUB_ACC_ID_OID"));
				odemeYapilmayacaklar.setIsinMicOid(inSP.getAsString("ISIN_MIC_OID"));
				odemeYapilmayacaklar.setOpStat(RedemptionConstants.ODEME_BILGILERI_ONAY);
				odemeYapilmayacaklar.setMsgOid(inSP.getAsString("MESSAGE_OID"));
				odemeYapilmayacaklar.setApFlag("A");
				odemeYapilmayacaklar.setOdemeBilgileriRefNo(refNo);
				odemeYapilmayacaklar.setAmount(new BigDecimal(inSP.getAsString("BALANCE")));
				SP spUser = new SP();
				spUser.put("USER_CODE", KSPConstants.MKK_BATCH_USER);
				spUser.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				spUser = ServiceExecuter.execute(spUser);
				odemeYapilmayacaklar.setMbrUserOid(spUser.getAsString("USER_OID"));
				session.save(odemeYapilmayacaklar);
			}
			else
				ob.setOpStat(RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);

			if (inSP.existsKey("DIST_LIST_OD") && inSP.existsKey("PL_LIST_OD")) {
				if (KSPConstants.HACZ.equals(inSP.getAsString("SUB_ACC_CODE")))
					ob.setDistListOid(inSP.getAsString("DIST_LIST_OD"));
				ob.setOdemeTutari(inSP.get("NOMINAL").toBigDecimal().multiply(
						inSP.get("VKID_RATIO").toBigDecimal()).setScale(3,
								BigDecimal.ROUND_DOWN));
				session.save(ob);
				session.flush();

				/** Rehin teminat detayı tablosuna kayıt atılır. */
				if ((KSPConstants.REHIN_ALINAN_KIYMETLER.equals(inSP.getAsString("SUB_ACC_CODE"))
						|| KSPConstants.REHIN_VERILEN_KIYMETLER.equals(inSP.getAsString("SUB_ACC_CODE")))) {

					RehinDetay rd = new RehinDetay();
					rd.setCsdAccIdOid(inSP.getAsString("CSD_ACC_ID_OID"));
					rd.setMbrIdOid(inSP.getAsString("MBR_ID_OID"));
					rd.setOdemeBilgileri(ob);
					rd.setPlListOid(inSP.getAsString("PL_LIST_OD"));
					rd.setRehinTutari(ob.getNominal());
					session.save(rd);
					session.flush();
				}
			}
			else if (inSP.existsKey("BALANCE_OID")) {

				if ((KSPConstants.YATIRIMCI_BLOKAJ.equals(inSP.getAsString("SUB_ACC_CODE"))
						|| KSPConstants.HAPIS_HESABI.equals(inSP.getAsString("SUB_ACC_CODE"))
						|| KSPConstants.OPPOSE_ALT_HESABI.equals(inSP.getAsString("SUB_ACC_CODE")))) {
					ob.setSubAccountOid(inSP.getAsString("SUB_ACC_ID_OID"));
				}
				else {
					ob.setSubAccountOid(RedemptionUtil.getSubAccountOidFromCode("SERB"));
				}

				ob.setOdemeTutari(
						inSP.get("NOMINAL").toBigDecimal().multiply(inSP.get("VKID_RATIO").toBigDecimal()).setScale(3, BigDecimal.ROUND_DOWN));

				if (KSPConstants.OPPOSE_ALT_HESABI.equals(inSP.getAsString("SUB_ACC_CODE")))
					ob.setBalanceOid(inSP.getAsString("BALANCE_OID"));
				session.save(ob);
				session.flush();
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * DIBS_ITFA_GET_MEMBER_ISIN_VADE_BY_SECCLASS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_GET_MEMBER_ISIN_VADE_BY_SECCLASS)
	public SP getMemberIsinVadeBySecClass(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select im.isin.isin, im.isin.vadesi, me.mbrId " +
					"from IsinsMic im, SecType st, SecClasses sc, Member me " +
					"where im.isin.detClassCode = st.secTypeCode " +
					"and st.secClassCodeOid = sc.objid " +
					"and me.objid = im.isin.mbrIdOid " +
					"and sc.secClassCode = :secClassCode " +
					"and im.isin.vadesi = to_date(:vadeTarihi,'yyyymmdd') " +
					"and im.isin.vadesi is not null ");

			query.setParameter("secClassCode", spin.getAsString("SEC_CLASS_CODE"));
			query.setParameter("vadeTarihi", spin.getAsString("VADE_TARIHI"));
			List list = query.list();
			Object output[] = null;
			for (int i = 0; i < list.size(); i++) {
				output = (Object[]) list.get(i);
				spout.put("LIST", i, "ISIN", output[0].toString());
				String d = output[1].toString();
				spout.put("LIST", i, "VADESI", d.substring(6, 8) + "." + d.substring(4, 6) + "." + d.substring(0, 4));
				spout.put("LIST", i, "MBR_ID", output[2].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * DIBS_ITFA_GET_MEMBER_ISIN_FAIZODEMETARIHI_BY_SECCLASS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_GET_MEMBER_ISIN_FAIZODEMETARIHI_BY_SECCLASS)
	public SP getMemberIsinFaizOdemeTarihiBySecClass(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select im.isin.isin, dibs.faizOdemeTarihi, me.mbrId  " +
					"from IsinsMic im, SecType st, SecClasses sc, Member me, DIBSCoupon dibs " +
					"where im.isin.detClassCode = st.secTypeCode " +
					"and me.objid = im.isin.mbrIdOid " +
					"and dibs.isinOid = im.isin.objid " +
					"and st.secClassCodeOid = sc.objid " +
					"and sc.secClassCode = :secClassCode " +
					"and dibs.faizOdemeTarihi = to_date(:faizOdemeTarihi,'yyyymmdd') " +
					"and dibs.faizOdemeTarihi is not null ");
			query.setParameter("secClassCode", spin.getAsString("SEC_CLASS_CODE"));
			query.setParameter("faizOdemeTarihi", spin.getAsString("FAIZ_ODEME_TARIHI"));

			List list = query.list();
			Object output[] = null;
			for (int i = 0; i < list.size(); i++) {
				output = (Object[]) list.get(i);
				spout.put("OC_LIST", i, "ISIN", output[0].toString());
				spout.put("OC_LIST", i, "FAIZ_ODEME_TARIHI", MKKDateTimeUtil.formatAsDateDot((Date) output[1]));
				spout.put("OC_LIST", i, "MBR_ID", output[2].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * DIBS_ITFA_GET_MEMBER_ISIN_ITFAVADETARIHI_BY_SECCLASS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_GET_MEMBER_ISIN_ITFAVADETARIHI_BY_SECCLASS)
	public SP getMemberIsinItfaVadeTarihiBySecClass(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select im.isin.isin, vrt.itfaVadeTarihi, me.mbrId  " +
					"from IsinsMic im, SecType st, SecClasses sc, Member me, VarantDesc vrt " +
					"where im.isin.detClassCode = st.secTypeCode " +
					"and me.objid = im.isin.mbrIdOid " +
					"and vrt.isin.objid = im.isin.objid " +
					"and st.secClassCodeOid = sc.objid " +
					"and sc.secClassCode = :secClassCode " +
					"and vrt.itfaVadeTarihi = to_date(:itfaVadeTarihi,'yyyymmdd') " +
					"and vrt.itfaVadeTarihi is not null " +
					"and vrt.opStat = '" + RedemptionConstants.OP_STAT_KABUL_ONAY + "'");
			query.setParameter("secClassCode", spin.getAsString("SEC_CLASS_CODE"));
			query.setParameter("itfaVadeTarihi", spin.getAsString("ITFA_VADE_TARIHI"));
			List list = query.list();
			Object output[] = null;
			for (int i = 0; i < list.size(); i++) {
				output = (Object[]) list.get(i);
				spout.put("VD_LIST", i, "ISIN", output[0].toString());
				spout.put("VD_LIST", i, "ITFA_VADE_TARIHI", MKKDateTimeUtil.formatAsDateDot((Date) output[1]));
				spout.put("VD_LIST", i, "MBR_ID", output[2].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * DIBS_ITFA_GET_MEMBER_ISIN_FAIZODEMETARIHI_BY_SECCLASS02
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_GET_MEMBER_ISIN_FAIZODEMETARIHI_BY_SECCLASS02)
	public SP getMemberIsinFaizOdemeTarihiBySecClass02(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select im.isin.isin, vdk.faizOdemeTarihi, me.mbrId  " +
					"from IsinsMic im, SecType st, SecClasses sc, Member me, VDMKCouponDesc vdk " +
					"where im.isin.detClassCode = st.secTypeCode " +
					"and me.objid = im.isin.mbrIdOid " +
					"and vdk.isinOid = im.isin.objid " +
					"and st.secClassCodeOid = sc.objid " +
					"and sc.secClassCode = :secClassCode " +
					"and vdk.faizOdemeTarihi = to_date(:faizOdemeTarihi,'yyyymmdd') " +
					"and vdk.faizOdemeTarihi is not null " +
					"and vdk.opStat = '" + RedemptionConstants.OP_STAT_KABUL_ONAY + "'" +
					"and vdk.opType = '" + RedemptionConstants.AKTIF + "'");
			query.setParameter("secClassCode", spin.getAsString("SEC_CLASS_CODE"));
			query.setParameter("faizOdemeTarihi", spin.getAsString("FAIZ_ODEME_TARIHI"));

			List list = query.list();
			Object output[] = null;
			for (int i = 0; i < list.size(); i++) {
				output = (Object[]) list.get(i);
				spout.put("VC_LIST", i, "ISIN", output[0].toString());
				spout.put("VC_LIST", i, "FAIZ_ODEME_TARIHI", MKKDateTimeUtil.formatAsDateDot((Date) output[1]));
				spout.put("VC_LIST", i, "MBR_ID", output[2].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static SP getItfaYontemi(String IsinOid) throws KSPException {

		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_VARANTDESC_BY_ISINOID);
		spIn.put("ISIN_OID", IsinOid);

		return ServiceExecuter.execute(spIn);
	}

	public static Mic getDefinedMic(String mic) throws KSPException {

		Session session = null;
		List iter = null;

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session
					.createQuery("select mic from Mic as mic where mic.mic =:mic");
			query.setParameter("mic", mic);
			query.setMaxResults(1);
			iter = query.list();
			if (iter.size() == 1) {
				Mic mics = (Mic) iter.get(0);
				return mics;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;

	}

	public static Xmarket getDefinedXMarket(String xMarket) throws KSPException {

		Session session = null;
		List iter = null;

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session
					.createQuery("select xmarket from Xmarket as xmarket where xmarket.xmarketCode =:xmarketCode");
			query.setParameter("xmarketCode", xMarket);
			query.setMaxResults(1);
			iter = query.list();
			if (iter.size() == 1) {
				Xmarket mark = (Xmarket) iter.get(0);
				return mark;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return null;

	}

	public static int createOdemeBilgileri(String messageOid, String secClassCode, String odemeYapilacakKiymetOid) throws KSPException {
		return createOdemeBilgileri(messageOid, secClassCode, odemeYapilacakKiymetOid, false, null);
	}
	
	/**
	 * OdemeYapilacakKiymet verilerinden OdemeBilgileri olusturulur
	 * 
	 * @param session
	 * @param messageOid
	 * @param secClassCode
	 * @throws KSPException
	 */
	public static int createOdemeBilgileri(String messageOid, String secClassCode, String odemeYapilacakKiymetOid, boolean fromIK26, String varantDescOid) throws KSPException {
		int orderSum = 0;
		try {
			Session session = HibernateUtil.getSession();
			
			OdemeYapilacakKiymet odemeYapilacakKiymet = session.get(OdemeYapilacakKiymet.class, odemeYapilacakKiymetOid);
			String isinMicOid = odemeYapilacakKiymet.getIsinMicOid();
			
			String logPrefix;
			if (StringUtils.isNotEmpty(varantDescOid))
				logPrefix = "IK26_processVarantItfa : createOdemeBilgileri >> varantDescOid[ " + varantDescOid + " ], oykOid[ " + odemeYapilacakKiymetOid + " ] >> ";
			else
				logPrefix = "createOdemeBilgileri >> ";
				
			MkkLogger.log(MkkLevel.INFO, logPrefix + " işlenmeye başlanıyor...");

			SP secClassSp = RedemptionUtil.call_SECURITIES_GET_SEC_CLASS_BY_ISIN_MIC_OID(isinMicOid);
			String chkSecClassCode = secClassSp.existsKey("SEC_CLASS_CODE") ? secClassSp.getAsString("SEC_CLASS_CODE") : "";
			
			if (secClassCode.equals(chkSecClassCode)) {
				SP isinMicSp = RedemptionUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(isinMicOid);
				SP isinSp = RedemptionUtil.call_SECURITIES_GET_ISIN(isinMicSp.getAsString("ISIN_OID"));
				String ihracMbrIdOid = isinSp.getAsString("MBR_ID_OID");

				String secTypeCodeOid = ServiceExecuter.execute(new SP()
				        .setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE).put("SEC_CODE", isinSp.getAsString("DET_CLASS_CODE")))
				        .getAsString("SEC_TYPE_OID");

				MkkLogger.log(MkkLevel.INFO, logPrefix + "Kiymet gecici islem yapamaz hale getiriliyor.");

				// Kiymetin ISINS_MICS Tablosundaki SEC_STAT= N (Pasif) olarak güncellenir.
				RedemptionUtil.call_UPDATE_ISINMIC_SEC_STAT(isinMicOid, KSPConstants.KIYMET_MKK_GECICI_ISLM_YAPAMAZ, messageOid, true);

				MkkLogger.log(MkkLevel.INFO, logPrefix + "Talimatlar iptal ediliyor.");

				// ISIN_MIC için sistemde bekleyen talimatlar bulunarak kalanı iptal edilir.
				RedemptionUtil.call_CANCEL_WAITING_ONLY_INSTRUCTIONS(isinMicOid, messageOid);

				MkkLogger.log(MkkLevel.INFO, logPrefix + "Odeme Bilgileri siliniyor.");

				deleteOdemeBilgileri(odemeYapilacakKiymet.getObjid());

				MKKDateTime today = new MKKDateTime(true);
				SP spInvestorIsinBalances = RedemptionUtil.call_GET_ISIN_MIC_BALANCE_OF_INVESTORS_BY_DATE(isinMicOid, MKKDateTimeUtil.addDays(today, -1).toString());

				String rhnaOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);
				String rhnvOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER);

				MkkLogger.log(MkkLevel.INFO, logPrefix + "olusturulacak toplam odemeBilgileri sayisi : " + spInvestorIsinBalances.getSize("BALANCE"));
				
				SP odemeBilgileri;
				for (int i = 0; i < spInvestorIsinBalances.getSize("BALANCE"); i++) {
					odemeBilgileri = new SP();
					odemeBilgileri.put("ISIN_MIC_OID", isinMicOid);
					odemeBilgileri.put("OYK_OID", odemeYapilacakKiymet.getObjid());
					odemeBilgileri.put("CSD_ACC_ID_OID", spInvestorIsinBalances.getAsString("BALANCE", i, "ACCOUNT_OID"));
					odemeBilgileri.put("SUB_ACC_ID_OID", spInvestorIsinBalances.getAsString("BALANCE", i, "SUBACCOUNT_OID"));
					odemeBilgileri.put("ADD_DEF_CODE_OID", spInvestorIsinBalances.getAsString("BALANCE", i, "ADD_DEF_CODE_OID"));
					odemeBilgileri.put("ACCOUNT_CLASS", RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(spInvestorIsinBalances.getAsString("BALANCE", i, "ACCOUNT_OID")).getAsString("ACC_CLASS"));
					odemeBilgileri.put("BALANCE", spInvestorIsinBalances.getAsString("BALANCE", i, "BALANCE"));
					odemeBilgileri.put("SEC_TYPE_CODE_OID", secTypeCodeOid);
					odemeBilgileri.put("IHRAC_MBR_ID_OID", ihracMbrIdOid);
					odemeBilgileri.put("RHNA_OID", rhnaOid);
					odemeBilgileri.put("RHNV_OID", rhnvOid);
					odemeBilgileri.put("MESSAGE_OID", messageOid);
					odemeBilgileri.put("IK26", fromIK26);
					odemeBilgileri.put("NAKAVT_TARIHI", null != odemeYapilacakKiymet.getVarantSonIslemTarihi() ? odemeYapilacakKiymet.getVarantSonIslemTarihi().toString() : "");
					odemeBilgileri.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_BILGILERI);
					ServiceExecuter.execute(odemeBilgileri);
				}
				session.flush();
				
				orderSum++;

				MkkLogger.log(MkkLevel.INFO, logPrefix + " tamamlandı.");
			}
			else
				MkkLogger.log(MkkLevel.WARN, logPrefix + "Isin beklenen türde degil! secClassCode:" + secClassCode + ", chkSecClassCode:" + chkSecClassCode);
			
			HibernateUtil.evict(odemeYapilacakKiymet);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return orderSum;
	}

	public static void deleteOdemeBilgileri(String odemeYapilacakKiymetOid) throws KSPException {
		SP tempSP = new SP();
		tempSP.put("OBJID", odemeYapilacakKiymetOid);
		tempSP.setServiceName(MksServiceEnum.DIBS_DELETE_ODEME_BILGILERI);
		ServiceExecuter.executeInNewTx(tempSP);
	}

	public static void deleteOdemeYapilacakKiymet(String isinMicOid, String islemTuru, String tarih, String op_stat) throws KSPException {
		SP tempSP = new SP();
		tempSP.put("ISIN_MIC_OID", isinMicOid);
		tempSP.put("ISLEM_TURU", islemTuru);
		tempSP.put("TARIH", tarih);
		tempSP.put("OP_STAT", op_stat);
		tempSP.setServiceName(MksServiceEnum.DIBS_DELETE_ODEME_YAPILACAK_KIYMET);
		ServiceExecuter.executeInNewTx(tempSP);
	}

	@MksService(serviceName = MksServiceEnum.DIBS_DELETE_ODEME_BILGILERI)
	public SP deleteOdemeBilgileri(SP inSP) throws KSPException {
		Connection conn = null;
		PreparedStatement stat = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stat = conn.prepareStatement("update dibs_odeme_bilgileri set record_Status = 'D' where odeme_yap_kiymet_oid = ? and record_status='A'");
			stat.setString(1, inSP.getAsString("OBJID"));
			stat.executeUpdate();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
			JdbcUtil.close(stat);
			JdbcUtil.close(conn);
		}
		return new SP();
	}

	public static void deleteOdemeBilgileriIK64(String oykOid, String isinMicOid) throws KSPException {
		Connection conn = null;
		PreparedStatement stat = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stat = conn.prepareStatement("update dibs_odeme_bilgileri set record_Status = 'D' where odeme_yap_kiymet_oid = ? and isin_mic_oid = ? and record_status='A'");
			stat.setString(1, oykOid);
			stat.setString(2, isinMicOid);
			stat.executeUpdate();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
			JdbcUtil.close(stat);
			JdbcUtil.close(conn);
		}
	}

	@MksService(serviceName = MksServiceEnum.DIBS_DELETE_ODEME_YAPILACAK_KIYMET)
	public SP deleteOdemeYapilacakKiymet(SP inSP) throws KSPException {
		Connection conn = null;
		PreparedStatement stat = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stat = conn.prepareStatement(
					"update dibs_odeme_Yapilacak_kiymet set record_Status = 'D' where isin_mic_oid = ? and vade_tarihi = to_date(?,'yyyyMMdd') and islem_turu = ? and op_stat = ? and record_status='A'");
			stat.setString(1, inSP.getAsString("ISIN_MIC_OID"));
			stat.setString(2, inSP.getAsString("TARIH"));
			stat.setString(3, inSP.getAsString("ISLEM_TURU"));
			stat.setString(4, inSP.getAsString("OP_STAT"));
			stat.executeUpdate();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
			JdbcUtil.close(stat);
			JdbcUtil.close(conn);
		}
		return new SP();
	}

	public static SP getFonDescByIsinOid(String isinOid) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fd from FonDesc fd " +
					"where fd.isin.objid =:isinOid ");
			query.setParameter("isinOid", isinOid);
			List list = query.list();
			FonDesc fonDesc;
			if (list.size() > 0) {
				fonDesc = (FonDesc) list.get(0);
				spout.put("OBJID", fonDesc.getObjid());
				spout.put("FAIZ_ORANI", fonDesc.getRdmpPayRate());
				spout.put("ITFA_KURU", fonDesc.getRdmpRate());
				spout.put("PAYMENT_TYPE", fonDesc.getIsin().getOdemeTuru());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static SP getFonCouponDescByIsinOid(String isinOid) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fdc from FonCouponDesc fdc " +
					"where fdc.isin.objid = :isinOid ");
			query.setParameter("isinOid", isinOid);
			List list = query.list();
			for (int k = 0; k < list.size(); k++) {
				FonCouponDesc fonCpDesc = (FonCouponDesc) list.get(k);
				spout.put("FON_CP_LIST", k, "OBJID", fonCpDesc.getObjid());
				spout.put("FON_CP_LIST", k, "ISIN_OID", fonCpDesc.getIsin().getObjid());
				spout.put("FON_CP_LIST", k, "BILD_GOST", "");
				spout.put("FON_CP_LIST", k, "SIL_GOST", "");
				spout.put("FON_CP_LIST", k, "ITFA_KURU", fonCpDesc.getRdmpRate());
				spout.put("FON_CP_LIST", k, "FAIZ_ORANI", fonCpDesc.getIntrRate());
				spout.put("FON_CP_LIST", k, "FAIZ_ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate(fonCpDesc.getIntrPayDate()));
				spout.put("FON_CP_LIST", k, "VADE_SONU", "");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	public static SP getFonCouponDescByIsinAndVade(String isinOid, String odemeTarihi) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fdc from FonCouponDesc fdc " +
					"where fdc.isin.objid = :isinOid " +
					"and fdc.intrPayDate = to_date(:payDate, 'yyyymmdd')");
			query.setParameter("isinOid", isinOid);
			query.setParameter("payDate", odemeTarihi);
			List list = query.list();
			if (list.size() > 0) {
				FonCouponDesc fonCpDesc = (FonCouponDesc) list.get(0);
				spout.put("OBJID", fonCpDesc.getObjid());
				spout.put("ISIN_OID", fonCpDesc.getIsin().getObjid());
				spout.put("ITFA_KURU", fonCpDesc.getRdmpRate());
				spout.put("FAIZ_ORANI", fonCpDesc.getIntrRate());
				spout.put("FAIZ_ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate(fonCpDesc.getIntrPayDate()));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static SP getOdemeBilgileri(String odemeYapilacakKiymetOid) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ob from OdemeBilgileri ob where ob.odemeYapilacakKiymet.objid =:odemeYapKiyOid ");
			query.setParameter("odemeYapKiyOid", odemeYapilacakKiymetOid);
			it = query.iterate();
			int i = 0;
			while (it.hasNext()) {
				OdemeBilgileri ob = (OdemeBilgileri) it.next();
				spOut.put("LIST", i, "ACCOUNT_OID", ob.getCsdAccIdOid());
				spOut.put("LIST", i, "SUBACCOUNT_OID", ob.getSubAccountOid());
				spOut.put("LIST", i, "AMOUNT", ob.getNominal());
				spOut.put("LIST", i, "ADD_DEF_CODE_OID", ob.getSecAddDefCodeOid());
				spOut.put("LIST", i, "OP_STAT", ob.getOpStat());
				spOut.put("LIST", i, "ODEME_YAPILACAK_KIYMET_OID", ob.getOdemeYapilacakKiymet().toString());
				spOut.put("LIST", i, "REF_NO", ob.getRefNo());
				i++;
				HibernateUtil.evict(ob);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spOut;
	}

	private static String getMbrOidForAccount(String csdIdOid) throws KSPException {
		String mbrIdOid = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select aim.memberByMbrIdOid.objid from AccsInMbr aim where aim.account.objid = :csdIdOid");
			query.setParameter("csdIdOid", csdIdOid);
			if (query.list().size() > 0)
				mbrIdOid = (String) query.list().get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return mbrIdOid;
	}
	
	public static DibsPaymentPolicy getPolicy(String issuerOid, String forMbrOid, String secTypeCodeOid, String opStat) throws KSPException {
		DibsPaymentPolicy existDpp = null;
		try {
			Session session = HibernateUtil.getSession();
			SecType secType = null;
			if (StringUtils.isNotEmpty(secTypeCodeOid))
				secType = session.get(SecType.class, secTypeCodeOid);
			Query<?> query = session.createQuery(
					"select dpp from DibsPaymentPolicy dpp where dpp.issuerOid = :issuerOid and dpp.mbrOid = :mbrOid and dpp.secType = :secType and dpp.opStat = :opStat ");
			query.setParameter("issuerOid", issuerOid);
			query.setParameter("mbrOid", forMbrOid);
			query.setParameter("secType", secType);
			query.setParameter("opStat", opStat);
			if (query.list().size() > 0)
				existDpp = (DibsPaymentPolicy) query.list().get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return existDpp;
	}

	public static boolean hasPaymentPolicy(String issuerMbrOid, String secTypeCodeOid, String csdIdOid) throws KSPException {
		String mbrIdOid = null;
		boolean result = false;
		try {
			mbrIdOid = getMbrOidForAccount(csdIdOid);
			if (mbrIdOid != null) {
				if (getPolicy(issuerMbrOid, mbrIdOid, secTypeCodeOid, RedemptionConstants.OP_STAT_KABUL_ONAY) != null)
					result = true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return result;
	}

	public static DIBSAnuiteDesc getDibsAnbyIsinOid(String isinOid, String paymentDate) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dba from DIBSAnuiteDesc dba " +
					"where dba.isinOid = :isinOid and dba.paymentDate=:paymentDate");

			query.setParameter("isinOid", isinOid);
			query.setParameter("paymentDate", MKKDateTimeUtil.parseMKKDateFormattedString(paymentDate));
			it = query.iterate();
			if (it.hasNext())
				return (DIBSAnuiteDesc) it.next();
			else
				return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static Currency getCurrency(String currencyOid) throws KSPException {

		Currency curr = CacheHelper.getCacheByOid(currencyOid, Currency.class);
		if (curr == null)
			throw new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil");
		return curr;

	}

	public static String getOdemeYapilacakKiymet(String isinMicOid, String islemTuru, String vadeTarihi, String opStat) throws KSPException {
		Session session = null;
		List list = null;
		OdemeYapilacakKiymet oyk = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select oyk from OdemeYapilacakKiymet oyk "
					+ "where oyk.isinMicOid=:isinMicOid and oyk.islemTuru=:islemTuru and oyk.vadeTarihi=to_date(:vadeTarihi,'yyyyMMdd') and oyk.opStat=:opStat ");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("islemTuru", islemTuru);
			query.setParameter("vadeTarihi", vadeTarihi);
			query.setParameter("opStat", opStat);

			list = query.list();
			if (list.size() > 0) {
				oyk = (OdemeYapilacakKiymet) list.get(0);
				return oyk.getObjid();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	public static String getOdemeYapilacakKiymetbyRefNo(String odemeYapilacakKıymetOid) throws KSPException {
		Session session = null;
		List list = null;
		OdemeYapilacakKiymet oyk = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select oyk from OdemeYapilacakKiymet oyk "
					+ "where oyk.objid= :odemeYapilacakKıymetOid ");
			query.setParameter("odemeYapilacakKıymetOid", odemeYapilacakKıymetOid);
			list = query.list();
			if (list.size() > 0) {
				oyk = (OdemeYapilacakKiymet) list.get(0);
				return oyk.getObjid();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	public static OdemeYapilacakKiymet getOdemeYapilacakKiymetByIsinAndVade(String isinMicOid, String vadeTarihi) throws KSPException {
		Session session = null;
		List<?> list = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select oyk from OdemeYapilacakKiymet oyk "
					+ "where oyk.isinMicOid=:isinMicOid and oyk.vadeTarihi=to_date(:vadeTarihi,'yyyyMMdd') ");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("vadeTarihi", vadeTarihi);
			it = query.iterate();
			if (it.hasNext())
				return (OdemeYapilacakKiymet) it.next();
			else
				return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static String splitText(String text) throws KSPException {
		StringBuilder concat = new StringBuilder("");
		try {
			String[] fields = text.split(",");
			for (int m = 0; m < fields.length; m++) {
				concat.append("'" + fields[m] + "',");
			}
			return StringUtils.removeEnd(concat.toString(), ",");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	public static String getIsinSecClassCode(String isinOid) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		serviceSP.put("ISIN_OID", isinOid);
		
		return ServiceExecuter.execute(serviceSP).getAsString("SEC_CLASS_CODE");
	}
	
	public static String getVaranFaizOrani(String isinOid) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.SECURITIES_GET_VARANTDESC_BY_ISINOID);
		serviceSP.put("ISIN_OID", isinOid);
		
		return ServiceExecuter.execute(serviceSP).getAsString("YATIRIM_ARACI_KIYMET_DEGISIM_ORANI");
	}
	
	public static String getProcessTypeDesc(String processType) {
		switch (processType) {
		case RedemptionConstants.ISLEM_TURU_ITFA:
			return RedemptionConstants.PROCESS_TYPE_DESC_ITFA;
		case RedemptionConstants.ISLEM_TURU_KUPON:
			return RedemptionConstants.PROCESS_TYPE_DESC_KUPON;
		case RedemptionConstants.ISLEM_TURU_EK_ODEME:
			return RedemptionConstants.PROCESS_TYPE_DESC_EK_ODEME;
		case RedemptionConstants.ISLEM_TURU_ANAPARA:
			return RedemptionConstants.PROCESS_TYPE_DESC_ANUITE;
		case RedemptionConstants.ISLEM_TURU_ERKEN_ITFA:
			return RedemptionConstants.PROCESS_TYPE_DESC_ERKEN_ITFA;
		case RedemptionConstants.ISLEM_TURU_DAGITIM:
			return RedemptionConstants.PROCESS_TYPE_DESC_DAGITIM;
		case RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA:
			return RedemptionConstants.PROCESS_TYPE_DESC_TAKSITLI_ITFA;
		default:
			return "";
		}
	}
}