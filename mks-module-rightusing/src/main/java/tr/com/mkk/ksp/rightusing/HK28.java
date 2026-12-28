/*
 * Created on 23.Ara.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.RuWpInvestor;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author hpekgoz
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.RightUsing)
public class HK28 {

	@MksService(serviceName = MksServiceEnum.MKK_HK28_PROCESS_NEW_ORDER_CSV)
	public SP processNewCSVOrder(SP orderSP) throws KSPException {

		Query<?> query = null;
		Session session = null;
		List list = null;
		String csvString = orderSP.getAsString("CSV");
		CsvReader newCsv = CsvReader.parse(csvString);

		String headerString = orderSP.getAsString("CSV_HEADER_ROWS");
		CsvReader header = CsvReader.parse(headerString);
		SP order = new SP();

		try {

			header.readRecord();
			String isin = header.get(2);
			String mic = header.get(1);
			String mbrId = header.get(0);

			String hkRefNo = null;
			order.put("MESSAGE_OID", orderSP.getAsString("MESSAGE_OID"));
			order.put("MESSAGE_ID", orderSP.getAsString("MESSAGE_ID"));
			order.put("SENDER", orderSP.getAsString("SENDER"));
			order.put("RECEIVER", orderSP.getAsString("RECEIVER"));
			order.put("PURPOSE", orderSP.getAsString("PURPOSE"));
			order.put("TYPE", orderSP.getAsString("TYPE"));
			order.put("SENDER_TYPE", orderSP.getAsString("SENDER_TYPE"));
			order.put("SENDER_REFERENCE", orderSP.getAsString("SENDER_REFERENCE"));
			order.put("SENDER_MEMBER", orderSP.getAsString("SENDER_MEMBER"));
			order.put("MBR_ID", mbrId);
			order.put("MIC", mic);
			order.put("RUCHAN_ISIN", isin);
			order.put("SERMAYE_AVANSI", true);
			order.put("CHANNEL", RightUsingConstants.KANAL_CSV);

			String orderDetail = "";

			session = HibernateUtil.getSession();
			String isinMicOid = RightUsingUtil.getIsinMicOid(isin, mic);
			StringBuilder hqlBuffer = new StringBuilder("select ruInfo.refNo ")
					.append("from RightUsingInfo ruInfo, RuInfoWithPrice ruWp ")
					.append("where ruInfo.objid = ruWp.ruRefOid ")
					.append("and ruInfo.opStat in (:opStat) ")
					.append("and ruWp.ruRuchanIsinMicOid=:isinMicOid ")
					.append("and (to_char(ruWp.ruLastDate, 'yyyymmdd') >=:today ")
					.append("	or (to_char(ruWp.ruLastDate, 'yyyymmdd') =:today and ruWp.ruLastTime>=:now)) ")
					.append("order by ruWp.ruLastDate desc");
			query = session.createQuery(hqlBuffer.toString());
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameterList("opStat",
					new String[] { RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI, RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI });
			query.setParameter("today", new MKKDateTime(true).toDateString());
			query.setParameter("now", new MKKDateTime(false).toTimeString());
			list = query.list();
			if (list.size() > 0)
				hkRefNo = list.get(0).toString();

			order.put("HK_REF_NO", hkRefNo);
			while (newCsv.readRecord()) {
				// Emir bilgisini bir String'e yazmak için
				orderDetail = newCsv.getRawRecord();
				order.put("CSV_ROW", orderDetail);
				order.put("ORDER_INDEX", newCsv.get(0));
				/**
				 * Hesap geçerlilik kontrolü yapılır.
				 */
				SP accSP = new SP();
				try {
					accSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);// "ACCOUNT_VALIDATE_ACCOUNT");
					accSP.put("MEMBER_ID", mbrId);
					accSP.put("ACC_NO", newCsv.get(1));
					accSP.put("MIC_CODE", mic);
					accSP.put("USER_TYPE", orderSP.getAsString("SENDER_TYPE"));
					accSP.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
					accSP.put("MSG_FUNCTION", RightUsingConstants.PURPOSE_HK28_NEW_CSV);
					accSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
					ServiceExecuter.execute(accSP);
				}
				catch (KSPException e) {
					RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), orderDetail, e);
					continue;
				}
				order.put("ACC_NO", newCsv.get(1));
				if (newCsv.get(2).equals(KSPConstants.REHIN_ALINAN_KIYMETLER) || newCsv.get(2).equals(KSPConstants.REHIN_VERILEN_KIYMETLER)
						|| newCsv.get(2).equals(KSPConstants.HACZ)) {
					RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), orderDetail,
							new KSPException(ErrorConstants.HK129_errorCode, "CSV ekranından Haciz, RHNV,RHNA,GKRL Alt Hesabı işlemi yapılamaz"));
					continue;
				}
				/**
				 * Alt Hesap Tanımlı olmalıdır.
				 */
				try {
					RightUsingUtil.getSubAccountFromCode(newCsv.get(2));
				}
				catch (KSPException e) {
					RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), orderDetail, e);
					continue;
				}
				order.put("SUB_ACC_CODE", newCsv.get(2).toString());

				/**
				 * Ek tanim Geçerlilik kontrolu yapilir
				 */
				SP spAddDef = new SP();
				try {
					spAddDef.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
					spAddDef.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
					spAddDef.put("MSG_FUNCTION", RightUsingConstants.PURPOSE_HK28_NEW_CSV);
					spAddDef.put("USER_TYPE", orderSP.getAsString("SENDER_TYPE"));
					spAddDef.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
					spAddDef.put("MBR_TYPE", RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", ""));
					spAddDef.put("ADD_DEF_CODE", newCsv.get(3));
					ServiceExecuter.execute(spAddDef);
				}
				catch (KSPException e) {
					RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), orderDetail, e);
					continue;
				}
				order.put("ADD_DEF_CODE", newCsv.get(3).toString());
				BigDecimal amount = new BigDecimal(newCsv.get(4).toString());
				if (amount.compareTo(new BigDecimal("0")) == 0) {
					RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), orderDetail,
							new KSPException(ErrorConstants.TM369_errorCode, "bakiye girilmelidir."));
					continue;
				}

				order.put("AMOUNT", newCsv.get(4).toString());
				if (null != newCsv.get(5))
					order.put("COMMENT", newCsv.get(5).toString());
				else
					order.put("COMMENT", "");
				order.setServiceName(MksServiceEnum.MKK_HK28_PROCESS_NEW_ORDER);
				ServiceExecuter.executeInQueue(order, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
			}
		}
		catch (Exception e) {
			RightUsingUtil.logCsv(orderSP.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID), order.getAsString("ORDER_INDEX"),
					order.getAsString("CSV_ROW"), new KSPException(e));
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		finally {
			if (newCsv != null) {
				newCsv.close();
			}
			if (header != null) {
				header.close();
			}
		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.MKK_HK28_PROCESS_NEW_ORDER)
	public static SP processOrderNew(SP spIn) throws KSPException {

		Session session = null;

		SP outSp = new SP();
		boolean fromCSV = false;
		try {
			String hkRefNo = spIn.getAsString("HK_REF_NO");
			String mbrId = spIn.getAsString("MBR_ID");
			String mic = spIn.getAsString("MIC");
			String ruchanIsin = spIn.getAsString("RUCHAN_ISIN");
			boolean sermayeAvansi = spIn.get("SERMAYE_AVANSI").toBoolean();
			String accNo = spIn.getAsString("ACC_NO");
			String subAccCode = spIn.getAsString("SUB_ACC_CODE");
			String addDefCode = spIn.getAsString("ADD_DEF_CODE");
			BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();
			String comment = spIn.getAsString("COMMENT");
			if (spIn.existsKey("CHANNEL") && RightUsingConstants.KANAL_CSV.equals(spIn.getAsString("CHANNEL")))
				fromCSV = true;

			String subAccCodeOid = RightUsingUtil.getSubAccountFromCode(subAccCode);

			SP ruchanIsinSp = RightUsingUtil.getDefinedIsinMic(ruchanIsin, mic);
			String ruchanIsinMicOid = ruchanIsinSp.getAsString("ISIN_MIC_OID");

			String addDefCodeOid = RightUsingUtil.getAddDefOid(addDefCode);

			SP senderSp = RightUsingUtil.getDefinedUser(spIn.getAsString("SENDER"));

			// Giriş mesajını gönderen kullanıcı, MKK, AK veya TVS kullanıcısı
			// olmalıdır. Hata Kodu= ?MY56?
			String userType = senderSp.getAsString("USER_TYPE");
			if (!userType.equals(KSPConstants.MKK_KULLANICISI) && !userType.equals(KSPConstants.TAKASBANK)
					&& !userType.equals(KSPConstants.ARACI_KURULUS_KULLANICISI) && !userType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI)) {
				throw new KSPException(ErrorConstants.MY36_errorCode, "Giriş mesajını gönderen kullanıcı, MKK, AK veya TVS kullanıcısı olmalıdır.");
			}

			if (userType.equals(KSPConstants.TAKASBANK) || userType.equals(KSPConstants.ARACI_KURULUS_KULLANICISI)
					|| userType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI)) {
				if (false == sermayeAvansi) {
					throw new KSPException("Gönderen kullanıcı AK veya TVS ise Sermaye Avansı işaretli olmalıdır");
				}
			}

			// Üye kontrolü yapılır
			SP spSendParams = new SP();
			spSendParams.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			spSendParams.put("MSG_FUNCTION", spIn.get("PURPOSE"));
			spSendParams.put("MIC_CODE", mic);
			spSendParams.put("MEMBER_ID", mbrId);
			spSendParams.put("USER_TYPE", senderSp.getAsString("USER_TYPE"));
			spSendParams.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			spSendParams.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);// "ACCOUNT_VALIDATE_MEMBER");
			ServiceExecuter.execute(spSendParams);
			// Üye Kontrolü yapıldı

			SP memberSp = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			String mbrIdOid = memberSp.getAsString("MBR_OID");
			String mbrClassCode = memberSp.getAsString("MBR_CLASS_CODE");

			// Yetki Kontrolü yapılır.
			SP privilage = new SP();

			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			if (fromCSV)
				privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK28_NEW_CSV);
			else
				privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK28_NEW);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));

			RightUsingUtil.askForPrivilage(privilage);

			// Yatırımcı Kontrolü yapılır (Hesap Geçerlilik Kontrolü)
			SP senderAccountValidSP = new SP();
			senderAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);// "ACCOUNT_VALIDATE_ACCOUNT");
			senderAccountValidSP.put("MEMBER_ID", mbrId);
			senderAccountValidSP.put("ACC_NO", accNo);
			senderAccountValidSP.put("MIC_CODE", spIn.getAsString("MIC"));
			senderAccountValidSP.put("USER_TYPE", RightUsingUtil.getDefinedUser(spIn.getAsString("SENDER")).getAsString("USER_TYPE"));
			senderAccountValidSP.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			senderAccountValidSP.put("MSG_FUNCTION", spIn.getAsString("PURPOSE"));
			senderAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			String accOid = ServiceExecuter.execute(senderAccountValidSP).getAsString("ACC_OID");
			// Hesap Geçerlilik Kontrolü yapıldı

			String hcListOid = null;
			String plListOid = null;
			if (subAccCode.equals(KSPConstants.REHIN_ALINAN_KIYMETLER) ||
					subAccCode.equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {
				if (spIn.existsKey("PL_LIST_OID")) {
					plListOid = spIn.getAsString("PL_LIST_OID");
					try {
						RightUsingUtil.findPlListInformationByOid(plListOid);
					}
					catch (KSPException e) {
						MkkLogger.log(null, e);
						if (e.getCode().equals(ErrorConstants.RT06_errorCode))
							throw new KSPException(ErrorConstants.TM190_errorCode,
									"Rehin teminat detay bilgisi var ise; RT LİSTE tablosunda ilgili verilere karşılık gelen bir RT_Liste_OID tanımlı olmalıdır.");
					}
				}
				else {
					String plSenderMember = null;
					SP plSenderMemberSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("PL_SENDER_MEMBER"), "", "");
					if (plSenderMemberSP.existsKey("MBR_OID"))
						plSenderMember = plSenderMemberSP.getAsString("MBR_OID");

					String plSenderAccount = RightUsingUtil.getAccountOid(spIn.getAsString("PL_SENDER_MEMBER"),
							spIn.getAsString("PL_SENDER_ACCOUNT"));
					String plReason = spIn.getAsString("PL_REASON");
					String plRef = spIn.getAsString("PL_REFERENCE");
					String plRcvAccount = RightUsingUtil.getAccountOid(mbrId, spIn.getAsString("PL_RCV_ACCOUNT"));
					plListOid = RightUsingUtil.findPlListOidByDetails(accOid, subAccCodeOid, plSenderMember, plSenderAccount, plRef, plReason,
							plRcvAccount);
					if (plListOid == null) {
						throw new KSPException(ErrorConstants.TM190_errorCode,
								"Rehin teminat detay bilgisi var ise; RT LİSTE tablosunda ilgili verilere karşılık gelen bir RT_Liste_OID tanımlı olmalıdır.");
					}
				}
			}
			else if (subAccCode.equals(KSPConstants.HACZ)) {
				hcListOid = spIn.getAsString("HC_LIST_OID");
			}

			// iii. Bedelli Hak Kullanılacak ISIN kodunun “Takas grup kodu”; “R”
			// Rüçhan olmalıdır. Hata kodu= “H023”
			if (!ruchanIsinSp.existsKey("GROUP_CODE") || !ruchanIsinSp.getAsString("GROUP_CODE").equals(KSPConstants.TAKAS_GRUP_KODU_RUCHAN)) {
				throw new KSPException(ErrorConstants.H023_errorCode, "Takas grup kodu”; “R” Rüçhan olmalıdır");
			}

			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("from RightUsingInfo ruinfo, RuInfoWithPrice ruiwp where ruinfo.refNo =:refNo and ruiwp.ruRefOid = ruinfo.objid");
			query.setParameter("refNo", hkRefNo);
			List list = query.list();

			if (list.size() <= 0)
				throw new KSPException(ErrorConstants.HK02_errorCode, "Hak Kullanım referans numarası Bedelli olmalıdır.");

			Object[] row = (Object[]) list.get(0);
			RightUsingInfo ruinfo = (RightUsingInfo) row[0];
			RuInfoWithPrice ruWp = (RuInfoWithPrice) row[1];

			if (!sermayeAvansi) {
				// TL Kontrolu Baslama
				/* Üye nakit bilgisi kontrol edilir. */
				BigDecimal[] results = RightUsingUtil.calculateAmounts(amount, ruWp.getRuRatio(), ruWp.getRuPrice());
				BigDecimal cashRequired = results[2];
				if (mbrClassCode.equals(KSPConstants.ARACI_KURULUS)) // !mbrClassCode.equals(KSPConstants.IHRACCI))//
					if (RightUsingUtil.getBankAccBalance(mbrIdOid, RightUsingUtil.getCurrencyOid(RightUsingConstants.defaultCurrency4HK24))
							.compareTo(cashRequired) < 0)
						throw new KSPException(ErrorConstants.B030_errorCode, "Nakit hareketleri listesinde üye koduna ait yeterli bakiye olmalıdır");
				// TL Kontrolu Bitis
			}

			// Bakiye Kontrolü Yapılır
			SP ruchanBalanceSp = RightUsingUtil.getAccountBalance(accOid, subAccCodeOid, addDefCodeOid, ruchanIsinMicOid);
			BigDecimal ruchanBalance = ruchanBalanceSp.existsKey("BALANCE") ? ruchanBalanceSp.get("BALANCE").toBigDecimal() : new BigDecimal("0");
			if (ruchanBalance.compareTo(amount) < 0) {
				throw new KSPException(ErrorConstants.B014_errorCode,
						"Üye koduna ait yatırımcının, bedelli hak kullanım rüçhan kıymet __Takas Grup Kodu =“R” olan__ bakiyesi olmalıdır");
			}
			// Bakiye Kontrolü Bitiş

			// HC_Liste_OID Kontrolü Yapılır
			if (subAccCode.equals(KSPConstants.HACZ)) {
				SP hacizSp = RightUsingUtil.getDistressListByOid(hcListOid);
				if (hacizSp.isEmpty())
					throw new KSPException(ErrorConstants.TM189_errorCode, "HC_Liste_OID bilgisi var ise HACİZ LİSTE Tablosunda tanımlı olmalıdır");
			}
			// HC_Liste_OID kontrolü bitiş

			// Bedelli son kullanım tarihi güncel tarihten küçük olmamalıdır.
			// Hata Kod = “HK30”
			if (ruWp.getRuLastDate().compareTo(new MKKDateTime(true).toDateString()) < 0)
				throw new KSPException(ErrorConstants.HK30_errorCode, "Bedelli son kullanım tarihi güncel tarihten küçük olmamalıdır.");

			String wpInvRefNo = RightUsingUtil.generateHK24ReferenceNo();
			outSp.put("REF_NO", wpInvRefNo);

			RuWpInvestor ruWpInv = new RuWpInvestor();
			ruWpInv.setComissionDate(new MKKDateTime(true).toDateString());
			ruWpInv.setAccIdOid(accOid);
			ruWpInv.setAddDefCodeOid(addDefCodeOid);
			ruWpInv.setBalance(amount);
			ruWpInv.setExplanation(comment);
			ruWpInv.setHcListOid(hcListOid);
			ruWpInv.setMbrIdOid(mbrIdOid);
			ruWpInv.setOpStat(RightUsingConstants.GIRIS);
			ruWpInv.setPlListOid(plListOid);
			ruWpInv.setRefNo(wpInvRefNo);
			ruWpInv.setRuRefOid(ruinfo.getObjid());
			ruWpInv.setSubAccOid(subAccCodeOid);
			ruWpInv.setProcessType(RightUsingConstants.processTypeHK28);
			ruWpInv.setSermayeAvansi(sermayeAvansi ? RightUsingConstants.sermayeAvansiEvet : RightUsingConstants.sermayeAvansiHayir);
			ruWpInv.setProcessDate(new MKKDateTime(true).toDateString());
			ruWpInv.setProcessTime(new MKKDateTime(false).toTimeString());
			session.save(ruWpInv);
			session.flush();

			/** gelen sp aynen bildirime gidecek */
			RightUsingUtil
					.makeNotification(spIn, ErrorConstants._0000_errorCode,
							spIn.existsAndNotBlank("ORDER_INDEX") ? spIn.getAsString("ORDER_INDEX") : "0",
							spIn.getAsString("MESSAGE_OID"),
							spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "", true);

			if (fromCSV)
				RightUsingUtil.createCSVLog(spIn.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID), spIn.getAsString("ORDER_INDEX"),
						spIn.getAsString("CSV_ROW"), ErrorConstants._0000_errorCode, false);
			else if (spIn.existsKey("MSG_CHANNEL") && String.valueOf(BaseConstants.CHANNEL_SCREEN).equals(spIn.getAsString("MSG_CHANNEL"))) {/**
																																				 * ekran
																																				 * icin
																																				 */

				SP msgSP = RightUsingUtil.accessControlProcessMessage(new SP(),
						RightUsingConstants.PURPOSE_HK28_NEW_ALLOTMENT_RESPONSE_NOTIF, "", spIn
								.getAsString("SENDER"),
						spIn
								.getAsString("SENDER_MEMBER"),
						KSPConstants.HAK_KULLANIM,
						false, String.valueOf(BaseConstants.CHANNEL_INTERNAL));

				// Alan üye Kodu(RECEIVER_MBR_ID)
				// Alan üye ünvanı(RECEIVER_TITLE)
				// Gönderen Üye Kodu(SENDER_MBR_ID)
				// Gönderen Üye Ünvanı(SENDER_TITLE)
				// Gönderen Hesap No(SENDER_ACC_NO)
				// Gönderen Hesap Ünvan(SENDER_ACC_TITLE)
				// Alt Hesap (SUB_ACCOUNT)
				// ISIN Kodu(ISIN)
				// Ektanım(SEC_ADD_DEF_CODE)
				// Kupon Bakiyesi(COUPON_BALANCE)
				String accTitle = ServiceExecuter.execute(new SP().put("OID", accOid).setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT))
						.getAsString("TITLE");

				String sdrTitle = ServiceExecuter.execute(new SP().put("OID", mbrIdOid).setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER))
						.getAsString("MBR_TITLE");

				SP isinSP = ServiceExecuter
						.execute(new SP().put("ISIN_OID", ruchanIsinSp.getAsString("ISIN_OID")).setServiceName(MksServiceEnum.SECURITIES_GET_ISIN));

				SP rcvMbrSP = ServiceExecuter
						.execute(new SP().put("OID", isinSP.getAsString("MBR_ID_OID")).setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER));
				String rcvMbrId = rcvMbrSP.getAsString("MBR_ID");
				String rcvMbrTitle = rcvMbrSP.getAsString("MBR_TITLE");

				msgSP.put("RECEIVER_MBR_ID", rcvMbrId);
				msgSP.put("RECEIVER_TITLE", rcvMbrTitle);
				msgSP.put("SENDER_MBR_ID", mbrId);
				msgSP.put("SENDER_TITLE", sdrTitle);
				msgSP.put("SENDER_ACC_NO", accNo);
				msgSP.put("SENDER_ACC_TITLE", accTitle);

				msgSP.put("SUB_ACCOUNT", subAccCode);
				msgSP.put("ISIN", ruchanIsin);
				msgSP.put("SEC_ADD_DEF_CODE", addDefCode);
				msgSP.put("COUPON_BALANCE", amount);

				RightUsingUtil
						.makeNotification(msgSP, ErrorConstants._0000_errorCode,
								spIn.existsAndNotBlank("ORDER_INDEX") ? spIn.getAsString("ORDER_INDEX") : "0",
								msgSP.getAsString("MESSAGE_OID"),
								msgSP.getAsString("SENDER_MEMBER"), msgSP.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "", true);

			}

		}
		catch (Exception e) {
			if (fromCSV) {
				/** Onay servis çağrısında hata alınırsa csv logu atılır. */
				RightUsingUtil.createCSVLog(spIn.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID), spIn.getAsString("ORDER_INDEX"),
						spIn.getAsString("CSV_ROW"), new KSPException(e).getCode(), true);
			}
			ExceptionHandler.throwException(e);
		}

		finally {

		}
		return outSp;
	}

	public static SP processOrderApprove(SP spIn) throws KSPException {
		String refNo = spIn.getAsString("REF_NO");
		Session session = null;

		String orgClass = spIn.getAsString("ORGANIZATION_CLASS");
		String orgId = spIn.getAsString("ORGANIZATION_ID");
		if (null == orgClass) {
			throw new KSPException(ErrorConstants.MY37_errorCode, "Onay  mesajını gönderen kullanıcı, MKK veya IH kullanıcısı olmalıdır.");
		}
		if (!orgClass.equals(KSPConstants.IHRACCI) && !orgId.equals(KSPConstants.MKK_CODE)) {
			throw new KSPException(ErrorConstants.MY37_errorCode, "Onay  mesajını gönderen kullanıcı, MKK veya IH kullanıcısı olmalıdır.");
		}
		String msgIdOid = spIn.getAsString("MESSAGE_OID");
		MKKDateTime today = new MKKDateTime(true);
		try {
			SP privilage = new SP();

			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK28_APPROVE);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));

			RightUsingUtil.askForPrivilage(privilage);

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ruinfo,ruiwp,ruwpinv from RightUsingInfo ruinfo, RuInfoWithPrice ruiwp, RuWpInvestor ruwpinv " +
					" where ruwpinv.refNo =:refNo" +
					" and ruinfo.objid = ruwpinv.ruRefOid" +
					" and ruiwp.ruRefOid = ruwpinv.ruRefOid");
			query.setParameter("refNo", refNo);
			List list = query.list();

			if (list.size() == 0)
				throw new KSPException(ErrorConstants.TM144_errorCode,
						"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarası tanımlı olmalıdır");

			Object[] row = (Object[]) list.get(0);
			RightUsingInfo ruInfo = (RightUsingInfo) row[0];
			RuInfoWithPrice ruiwp = (RuInfoWithPrice) row[1];
			RuWpInvestor ruWpInv = (RuWpInvestor) row[2];
			if (!ruWpInv.getOpStat().equals(RightUsingConstants.GIRIS))
				throw new KSPException(ErrorConstants.TM145_errorCode,
						"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarasına ait kaydın durum kodu= “GR” olmalıdır");

			BigDecimal[] calculatedAmounts = RightUsingUtil.calculateAmounts(ruWpInv.getBalance(), ruiwp.getRuRatio(), ruiwp.getRuPrice());
			BigDecimal isinAmount = calculatedAmounts[1];
			BigDecimal cashAmount = calculatedAmounts[2];
			// Sermaye Avansı değilse Bakiye Kontrolü yapılır.
			if (!ruWpInv.getSermayeAvansi().equals(RightUsingConstants.sermayeAvansiEvet)) {
				/** PRT-11231 */
				BigDecimal bankBalance = RightUsingUtil.getBankAccBalance(ruWpInv.getMbrIdOid(),
						RightUsingUtil.getCurrencyOid(RightUsingConstants.defaultCurrency4HK24));
				if (bankBalance.compareTo(cashAmount) < 0) {
					throw new KSPException(ErrorConstants.B030_errorCode,
							"Muhabir banka hesap bakiye listesinde aracı kurum bazında ödeme için yeterli bakiye olmalıdır");
				}

			}

			// Bakiye Kontrolü Yapılır
			SP ruchanBalanceSp = RightUsingUtil.getAccountBalance(ruWpInv.getAccIdOid(), ruWpInv.getSubAccOid(), ruWpInv.getAddDefCodeOid(),
					ruiwp.getRuRuchanIsinMicOid());
			BigDecimal ruchanBalance = ruchanBalanceSp.existsKey("BALANCE") ? ruchanBalanceSp.get("BALANCE").toBigDecimal() : new BigDecimal("0");
			if (ruchanBalance.compareTo(ruWpInv.getBalance()) < 0) {
				throw new KSPException(ErrorConstants.B014_errorCode,
						"Üye koduna ait yatırımcının, bedelli hak kullanım rüçhan kıymet __Takas Grup Kodu =“R” olan__ bakiyesi olmalıdır");
			}
			// Bakiye Kontrolü Bitiş

			// Bedelli son kullanım tarihi güncel tarihten küçük olmamalıdır.
			// Hata Kod = “HK30”
			if (ruiwp.getRuLastDate().compareTo(today.toString()) < 0)
				throw new KSPException(ErrorConstants.HK30_errorCode, "Bedelli son kullanım tarihi güncel tarihten küçük olmamalıdır.");

			if (CacheUtil.getGeneralParamByKeyCode("HK2428_ONAY_TIP", "1").getKeyValue().equals("1"))
				ruWpInv.setOpStat(RightUsingConstants.ONAY);
			else
				ruWpInv.setOpStat(RightUsingConstants.KABUL_ONAY);

			// HKBKY = “HAK KULLANIM BEDELLİ KARŞILIĞINI YATIRAN YATIRIMCI KAYIT
			// TALİMATI” yaratılır
			SP instObjID = RightUsingUtil.createInstruction(today.toString(),
					ruWpInv.getMbrIdOid(),
					"",
					ruWpInv.getAccIdOid(),
					"",
					ruWpInv.getSubAccOid(),
					RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
					ruiwp.getRuRuchanIsinMicOid(),
					ruWpInv.getAddDefCodeOid(),
					ruWpInv.getBalance(),
					KSPConstants.HAK_KULLANIM_BEDELLI_KARSILIGINI_YATIRAN_YATIRIMCI_KAYIT_TALIMATI,
					msgIdOid,
					spIn.getAsString("ORDER_INDEX"),
					new BigDecimal("50"));

			String ihrachOid = RightUsingUtil.getAccountOidByClassAndMbrOid(ruInfo.getMbrIdOid(), KSPConstants.IHRACCI_HAVUZ_HESABI);

			// HKBDL=BEDELLİ HAK KULLANIM AKTARIM TALİMATI talimatı yaratılır
			SP instSp = RightUsingUtil.createInstruction(today.toString(),
					"",
					ruWpInv.getMbrIdOid(),
					"", 
					ruWpInv.getAccIdOid(),
					RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
					ruWpInv.getSubAccOid(),
					ruiwp.getRuIsinMicOid(),
					ruWpInv.getAddDefCodeOid(),
					isinAmount,
					KSPConstants.BEDELLI_HAK_KULLANIM_AKTARIM_TALIMATI,
					msgIdOid,
					spIn.getAsString("ORDER_INDEX"),
					KSPConstants.BAKIYE_HAZIR,
					RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);

			// Yaratılan HKBDL talimat Id’si BEDELLİ HAKKULLANAN YATIRIMCI
			// listesinde ilgili kayıtlar için güncellenir
			ruWpInv.setInstOid(instSp.getAsString("MKK_INST_OID"));
			// PRT-12666
			ruWpInv.setMsgIdOid(msgIdOid);
			ruWpInv.setMsgSeqNo(spIn.get("ORDER_INDEX").toBigDecimal());

			// HACZ alt hesabından bedelli kullanılıyorsa
			if (ruWpInv.getSubAccOid().equals(RightUsingUtil.getSubAccountFromCode(KSPConstants.HACZ))) {
				// HACİZ SAKLAMACI SORGU kullanılarak saklama hesaplarındaki
				// rüchan kıymetlerin detayları bulunur.
				// Bulunan detaylara göre; HACİZ ÇIKIŞ BİLDİRİM dış servisi ile
				// RÜÇHAN kıymetlerin haciz kayıtlarından çıkışı sağlanır
				RightUsingUtil.exitHcTransaction(ruWpInv.getHcListOid(),
						ruiwp.getRuRuchanIsinMicOid(),
						ruWpInv.getAddDefCodeOid(),
						ruWpInv.getBalance(),
						RightUsingConstants.exitHcReason, instObjID.getAsString("MKK_INST_OID"));

				RightUsingUtil.insertNewHcTransaction(ruWpInv.getHcListOid(),
						ruiwp.getRuIsinMicOid(),
						ruWpInv.getAddDefCodeOid(),
						"BEDELLI ISIN GIRIS",
						isinAmount,
						ruiwp.getRuRuchanIsinMicOid(), instSp.getAsString("MKK_INST_OID"));
			}

			// RHNA veya RHNV alt hesabından bedelli kullanılıyorsa
			if (ruWpInv.getSubAccOid().equals(RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER)) ||
					ruWpInv.getSubAccOid().equals(RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER))) {
				// REHIN SAKLAMACI SORGU kullanılarak saklama hesaplarındaki
				// rüchan kıymetlerin detayları bulunur.
				// Bulunan detaylara göre; REHİN TEMİNAT ÇIKIŞ BİLDİRİM dış
				// servisi ile RÜÇHAN kıymetlerin
				// rehin kayıtlarından çıkışı sağlanır
				RightUsingUtil.insertPlExitEntryWithPlOid(ruWpInv.getPlListOid(),
						RightUsingConstants.exitPlReason,
						msgIdOid,
						ruWpInv.getMsgSeqNo(),
						spIn.getAsString("SENDER"),
						ruiwp.getRuRuchanIsinMicOid(),
						ruWpInv.getAddDefCodeOid(),
						ruWpInv.getBalance());

				RightUsingUtil.insertNewPlEntry(ruWpInv.getPlListOid(),
						"HK",
						msgIdOid,
						ruWpInv.getMsgSeqNo(),
						spIn.getAsString("SENDER"),
						ruiwp.getRuIsinMicOid(),
						ruWpInv.getAddDefCodeOid(),
						isinAmount);
			}

			ruWpInv.setProcessDate(new MKKDateTime(true).toDateString());
			ruWpInv.setProcessTime(new MKKDateTime(false).toTimeString());

			session.update(ruWpInv);
			session.flush();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return new SP();
	}

	public static SP processOrderUpdate(SP spIn) throws KSPException {
		String refNo = spIn.getAsString("WP_INV_REFNO");
		String mbrId = spIn.getAsString("MBR_ID");
		String accNo = spIn.getAsString("ACC_NO");
		String subAccCode = spIn.getAsString("SUB_ACC_CODE");
		String ruchanIsin = spIn.getAsString("RUCHAN_ISIN");
		String addDefCode = spIn.getAsString("ADD_DEF_CODE");
		BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();
		boolean sermayeAvansi = spIn.get("SERMAYE_AVANSI").toBoolean();
		String mic = spIn.getAsString("MIC");
		String addDefCodeOid = RightUsingUtil.getAddDefOid(addDefCode);
		String ruchanIsinMicOid = RightUsingUtil.getIsinMicOid(ruchanIsin, mic);

		Session session = null;
		try {
			SP privilage = new SP();

			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK28_UPDATE);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));

			RightUsingUtil.askForPrivilage(privilage);

			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select ruinfo, ruiwp, ruwpinv  from RightUsingInfo ruinfo, RuInfoWithPrice ruiwp, RuWpInvestor ruwpinv " +
							" where ruwpinv.refNo =:refNo" +
							" and ruinfo.objid = ruwpinv.ruRefOid" +
							" and ruiwp.ruRefOid = ruwpinv.ruRefOid");
			query.setParameter("refNo", refNo);
			List list = query.list();

			if (list.size() == 0)
				throw new KSPException(ErrorConstants.TM144_errorCode,
						"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarası tanımlı olmalıdır");

			Object[] row = (Object[]) list.get(0);
			RuInfoWithPrice ruWp = (RuInfoWithPrice) row[1];
			RuWpInvestor ruWpInv = (RuWpInvestor) row[2];
			if (!ruWpInv.getOpStat().equals(RightUsingConstants.GIRIS))
				throw new KSPException(ErrorConstants.TM145_errorCode,
						"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarasına ait kaydın durum kodu= “GR” olmalıdır");

			SP senderSp = RightUsingUtil.getDefinedUser(spIn.getAsString("SENDER"));

			// Duzeltme mesajını gönderen kullanıcı, MKK, AK veya TVS
			// kullanıcısı olmalıdır. Hata Kodu= ?MY56?
			String userType = senderSp.getAsString("USER_TYPE");
			if (!userType.equals(KSPConstants.MKK_KULLANICISI) && !userType.equals(KSPConstants.TAKASBANK)
					&& !userType.equals(KSPConstants.ARACI_KURULUS_KULLANICISI) && !userType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI)) {
				throw new KSPException(ErrorConstants.MY36_errorCode, "Giriş mesajını gönderen kullanıcı, MKK, AK veya TVS kullanıcısı olmalıdır.");
			}

			if (userType.equals(KSPConstants.TAKASBANK) || userType.equals(KSPConstants.ARACI_KURULUS_KULLANICISI)
					|| userType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI)) {
				if (false == sermayeAvansi) {
					throw new KSPException("Gönderen kullanıcı AK veya TVS ise Sermaye Avansı işaretli olmalıdır");
				}
			}

			// Üye kontrolü yapılır
			SP spSendParams = new SP();
			spSendParams.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			spSendParams.put("MSG_FUNCTION", spIn.get("PURPOSE"));
			spSendParams.put("MIC_CODE", mic);
			spSendParams.put("MEMBER_ID", mbrId);
			spSendParams.put("USER_TYPE", senderSp.getAsString("USER_TYPE"));
			spSendParams.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			spSendParams.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);// "ACCOUNT_VALIDATE_MEMBER");
			ServiceExecuter.execute(spSendParams);
			// Üye Kontrolü yapıldı

			SP memberSp = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			String mbrIdOid = memberSp.getAsString("MBR_OID");
			String mbrClassCode = memberSp.getAsString("MBR_CLASS_CODE");

			// Yatırımcı Kontrolü yapılır (Hesap Geçerlilik Kontrolü)
			SP senderAccountValidSP = new SP();
			senderAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);// "ACCOUNT_VALIDATE_ACCOUNT");
			senderAccountValidSP.put("MEMBER_ID", mbrId);
			senderAccountValidSP.put("ACC_NO", accNo);
			senderAccountValidSP.put("MIC_CODE", spIn.getAsString("MIC"));
			senderAccountValidSP.put("USER_TYPE", RightUsingUtil.getDefinedUser(spIn.getAsString("SENDER")).getAsString("USER_TYPE"));
			senderAccountValidSP.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			senderAccountValidSP.put("MSG_FUNCTION", spIn.getAsString("PURPOSE"));
			senderAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			ServiceExecuter.execute(senderAccountValidSP);
			// Hesap Geçerlilik Kontrolü yapıldı

			String accOid = RightUsingUtil.getAccountOid(mbrId, accNo);

			if (!sermayeAvansi) {
				// TL Kontrolu Baslama
				/* Üye nakit bilgisi kontrol edilir. */
				BigDecimal[] results = RightUsingUtil.calculateAmounts(amount, ruWp.getRuRatio(), ruWp.getRuPrice());
				BigDecimal cashRequired = results[2];
				if (mbrClassCode.equals(KSPConstants.ARACI_KURULUS)) // !mbrClassCode.equals(KSPConstants.IHRACCI))//
					if (RightUsingUtil.getBankAccBalance(mbrIdOid, RightUsingUtil.getCurrencyOid(RightUsingConstants.defaultCurrency4HK24))
							.compareTo(cashRequired) < 0)
						throw new KSPException(ErrorConstants.B030_errorCode, "Nakit hareketleri listesinde üye koduna ait yeterli bakiye olmalıdır");
				// TL Kontrolu Bitis
			}

			String subAccCodeOid = RightUsingUtil.getSubAccountFromCode(subAccCode);
			String plListOid = null;
			String hcListOid = null;
			if (subAccCode.equals(KSPConstants.REHIN_ALINAN_KIYMETLER) ||
					subAccCode.equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {
				if (spIn.existsKey("PL_LIST_OID")) {
					plListOid = spIn.getAsString("PL_LIST_OID");
					try {
						RightUsingUtil.findPlListInformationByOid(plListOid);
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.WARN, null, e);
						if (e.getCode().equals(ErrorConstants.RT06_errorCode))
							throw new KSPException(ErrorConstants.TM190_errorCode,
									"Rehin teminat detay bilgisi var ise; RT LİSTE tablosunda ilgili verilere karşılık gelen bir RT_Liste_OID tanımlı olmalıdır.");
					}
				}
				else {

					String plSenderMember = null;
					SP plSenderMemberSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("PL_SENDER_MEMBER"), "", "");
					if (plSenderMemberSP.existsKey("MBR_OID"))
						plSenderMember = plSenderMemberSP.getAsString("MBR_OID");

					String plSenderAccount = RightUsingUtil.getAccountOid(spIn.getAsString("PL_SENDER_MEMBER"),
							spIn.getAsString("PL_SENDER_ACCOUNT"));
					String plReason = spIn.getAsString("PL_REASON");
					String plRef = spIn.getAsString("PL_REFERENCE");
					String plRcvAccount = RightUsingUtil.getAccountOid(mbrId, spIn.getAsString("PL_RCV_ACCOUNT"));
					plListOid = RightUsingUtil.findPlListOidByDetails(accOid, subAccCodeOid, plSenderMember, plSenderAccount, plRef, plReason,
							plRcvAccount);
					if (plListOid == null) {
						throw new KSPException(ErrorConstants.TM190_errorCode,
								"Rehin teminat detay bilgisi var ise; RT LİSTE tablosunda ilgili verilere karşılık gelen bir RT_Liste_OID tanımlı olmalıdır.");
					}
				}
			}
			else if (subAccCode.equals(KSPConstants.HACZ)) {
				hcListOid = spIn.getAsString("HC_LIST_OID");
			}

			// Bakiye Kontrolü Yapılır
			SP ruchanBalanceSp = RightUsingUtil.getAccountBalance(accOid, subAccCodeOid, addDefCodeOid, ruchanIsinMicOid);
			BigDecimal ruchanBalance = ruchanBalanceSp.existsKey("BALANCE") ? ruchanBalanceSp.get("BALANCE").toBigDecimal() : new BigDecimal("0");
			if (ruchanBalance.compareTo(amount) < 0) {
				throw new KSPException(ErrorConstants.B014_errorCode,
						"Üye koduna ait yatırımcının, bedelli hak kullanım rüçhan kıymet __Takas Grup Kodu =“R” olan__ bakiyesi olmalıdır");
			}
			// Bakiye Kontrolü Bitiş

			// HC_Liste_OID Kontrolü Yapılır
			if (subAccCode.equals(KSPConstants.HACZ)) {
				SP hacizSp = RightUsingUtil.getDistressListByOid(hcListOid);
				if (hacizSp.isEmpty())
					throw new KSPException(ErrorConstants.TM189_errorCode, "HC_Liste_OID bilgisi var ise HACİZ LİSTE Tablosunda tanımlı olmalıdır");
			}
			// HC_Liste_OID kontrolü bitiş

			// Bedelli son kullanım tarihi güncel tarihten küçük olmamalıdır.
			// Hata Kod = “HK30”
			if (ruWp.getRuLastDate().compareTo(new MKKDateTime(true).toDateString()) < 0)
				throw new KSPException(ErrorConstants.HK30_errorCode, "Bedelli son kullanım tarihi güncel tarihten küçük olmamalıdır.");

			ruWpInv.setAccIdOid(accOid);
			ruWpInv.setBalance(amount);
			ruWpInv.setSermayeAvansi(sermayeAvansi ? RightUsingConstants.sermayeAvansiEvet : RightUsingConstants.sermayeAvansiHayir);
			ruWpInv.setOpStat(RightUsingConstants.GIRIS);
			ruWpInv.setProcessDate(new MKKDateTime(true).toDateString());
			ruWpInv.setProcessTime(new MKKDateTime(false).toTimeString());
			session.update(ruWpInv);
			session.flush();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}

		return new SP();
	}

	public static SP processOrderCancel(SP spIn) throws KSPException {
		String refNo = spIn.getAsString("REF_NO");

		Session session = null;
		try {
			SP privilage = new SP();

			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK28_CANCEL);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));

			RightUsingUtil.askForPrivilage(privilage);

			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select ruinfo, ruiwp, ruwpinv from RightUsingInfo ruinfo, RuInfoWithPrice ruiwp, RuWpInvestor ruwpinv " +
							" where ruwpinv.refNo =:refNo" +
							" and ruinfo.objid = ruwpinv.ruRefOid" +
							" and ruiwp.ruRefOid = ruwpinv.ruRefOid");
			query.setParameter("refNo", refNo);
			List list = query.list();

			if (list.size() == 0)
				throw new KSPException(ErrorConstants.TM144_errorCode,
						"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarası tanımlı olmalıdır");

			Object[] row = (Object[]) list.get(0);
			RuWpInvestor ruWpInv = (RuWpInvestor) row[2];
			if (!ruWpInv.getOpStat().equals(RightUsingConstants.GIRIS))
				throw new KSPException(ErrorConstants.TM145_errorCode,
						"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarasına ait kaydın durum kodu= “GR” olmalıdır");

			ruWpInv.setOpStat(RightUsingConstants.IPTAL);
			ruWpInv.setProcessDate(new MKKDateTime(true).toDateString());
			ruWpInv.setProcessTime(new MKKDateTime(false).toTimeString());
			session.update(ruWpInv);
			session.flush();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return new SP();
	}
}