/*
 * Created on 20.Oca.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.CancelledRuWpInvestor;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.RuWpInvestor;

/**
 * <b>Servis adi: </b>MKK_HK_25_PROCESS_NEW <br>
 * <b>Amac: </b>Hak Kullanım giriş işlemlerini yapar. <br>
 * <b>Spect: </b>Hak Kullanım HK25 Giriş <br>
 * <b>Input: </b>BEDELLI_HAK_KULLANDIRIM_REF_NO <br>
 * <b>Output:</b>-
 * 
 * @param spIn girdi parametrelerini tutan SP nesnesi
 * @return Cikti parametrelerini tutan SP nesnesi
 * @throws KSPException
 */
@Component(name = MksComponent.RightUsing)
public class HK25 {
	@MksService(serviceName = MksServiceEnum.MKK_HK_25_PROCESS_NEW)
	public SP processOrderNew(SP spIn) throws KSPException {
		SP spOut = new SP();

		String wpInvRefNo = spIn.getAsString("WP_INV_REFNO");

		Session session = null;
		try {
			SP privilage = new SP();

			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK25_NEW);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			RightUsingUtil.askForPrivilage(privilage);

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("from RuWpInvestor wpinv, RightUsingInfo ruinfo, RuInfoWithPrice ruwp " +
					"where wpinv.refNo=:refNo and ruinfo.objid = wpinv.ruRefOid " +
					"and ruwp.ruRefOid = ruinfo.objid");
			query.setParameter("refNo", wpInvRefNo);
			List list = query.list();

			// Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarası
			// tanımlı olmalıdır.
			if (list.size() == 0)
				throw new KSPException(ErrorConstants.TM144_errorCode);

			Object[] row = (Object[]) list.get(0);
			RuWpInvestor ruWpInv = (RuWpInvestor) row[0];
			RuInfoWithPrice ruWp = (RuInfoWithPrice) row[2];

			spIn.put("REF_NO", ruWpInv.getRefNo());
			// Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarasına ait
			// kaydın durum kodu “ON”= Onay olmalıdır.
			if (!((ruWpInv.getOpStat().equals(RightUsingConstants.ONAY) || ruWpInv.getOpStat().equals(RightUsingConstants.KABUL_ONAY)) && StringUtils.isNotBlank(ruWpInv.getInstOid())))
				throw new KSPException(ErrorConstants.TM505_errorCode,
						"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarasına ait kaydın durum kodu “ON”= Onay olmalıdır.");

			// Bedelli son kullanım tarih ve saati güncel tarih ve saatten küçük
			// olmamalıdır.
			if (MKKDateTimeUtil.isAfterDate((new MKKDateTime(true)), new MKKDateTime(ruWp.getRuLastDate())))
				throw new KSPException(ErrorConstants.HK27_errorCode,
						"Bedelli son kullanım tarih ve saati güncel tarih ve saatten küçük olmamalıdır. ");

			if (MKKDateTimeUtil.isEqualsDate((new MKKDateTime(true)), new MKKDateTime(ruWp.getRuLastDate())) && MKKDateTimeUtil.isAfterTime((new MKKDateTime(false)), new MKKDateTime(ruWp.getRuLastTime())))
				throw new KSPException(ErrorConstants.HK27_errorCode,
						"Bedelli son kullanım tarih ve saati güncel tarih ve saatten küçük olmamalıdır. ");

			// Bedelli kullanım sonunda verilen kıymet bakiye kontrolü yapılır.
			SP balSp = RightUsingUtil.getAccountBalance(ruWpInv.getAccIdOid(), ruWpInv.getSubAccOid(), ruWpInv.getAddDefCodeOid(),
					ruWp.getRuIsinMicOid());
			BigDecimal currentBalance = balSp.get("BALANCE").toBigDecimal();

			BigDecimal[] balArray = RightUsingUtil.calculateAmounts(ruWpInv.getBalance(), ruWp.getRuRatio(), ruWp.getRuPrice());
			if (balArray[1].compareTo(currentBalance) > 0)
				throw new KSPException(ErrorConstants.B070_errorCode,
						"Onay iptal işleminin gerçekleşmesi için yatırımcı hesabında en az bedelli kullanım sonucu verilen adet kadar bakiye olmalıdır");

			if (!KSPConstants.IHRACCI.equals(RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruWpInv.getMbrIdOid(), "").getAsString("MBR_CLASS_CODE"))
					&& !RightUsingConstants.processTypeHK28.equals(ruWpInv.getProcessType())) {
				// Üye sınıfı İhraçcı değil ise Bedelli Kullanım Onay İptal
				// işlemi için gerekli nakit bakiye kontrolü yapılır.
				SP spCheckCashTrans = new SP();
				spCheckCashTrans.setServiceName(MksServiceEnum.CASH_GET_TRANSACTIONS_WITHOUT_PAYMENT_REFNO);
				spCheckCashTrans.put("RU_INFO_OID", ruWp.getRuRefOid());
				SP spAvailableTrans = ServiceExecuter.execute(spCheckCashTrans);
				BigDecimal availableTrans = spAvailableTrans.get("CORRBANK_ACC_TRANS_AMOUNT").toBigDecimal();
				if (balArray[2].compareTo(availableTrans) > 0)
					throw new KSPException(ErrorConstants.MB21_errorCode,
							"Muhabir Banka Nakit Hareket Listesinde, “ işlem tipi = 2 , hareket tipi = Çıkış, durum kodu = GR-Giriş, MKK ödeme referansı: boş olan bir kayıtların tutar toplamı” iptal edilmek istenen kaydın iade nakit tutarından büyük olmalıdır");
			}

			// ONAYLANMIŞ BEDELLİ KULLANIM İPTALİ Listesinde Bedelli
			// karşılıklarını yatırıran yatırımcı Referans Numarası için durumu
			// IP-İptal olmayan bir kayıt olmamalıdır
			query = session.createQuery(
					" from CancelledRuWpInvestor crwi where crwi.opStat != '" + RightUsingConstants.IPTAL + "' and crwi.wpInvOid=:wpinvOid");
			query.setParameter("wpinvOid", ruWpInv.getObjid());
			list = query.list();

			if (list.size() != 0)
				throw new KSPException(ErrorConstants.HK131_errorCode,
						"ONAYLANMIŞ BEDELLİ KULLANIM İPTALİ Listesinde Bedelli karşılıklarını yatırıran yatırımcı Referans Numarası için durumu IP-İptal olmayan bir kayıt olmamalıdır");

			BigDecimal cancelRefNo = RightUsingUtil.generateReferenceNo("SEQ_SECRUWPCANCELINV_REFNO");

			CancelledRuWpInvestor crwi = new CancelledRuWpInvestor();
			crwi.setWpInvOid(ruWpInv.getObjid());
			crwi.setOpStat(RightUsingConstants.GIRIS);
			crwi.setRefNo(cancelRefNo);

			session.save(crwi);
			session.flush();

			spOut.put("CANCEL_REF_NO", crwi.getRefNo());
			return spOut;
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}

		return spOut;
	}

	// MKK_HK_25_PROCESS_APPROVE
	@MksService(serviceName = MksServiceEnum.MKK_HK_25_PROCESS_APPROVE)
	public SP processOrderApprove(SP spIn) throws KSPException {
		SP spOut = new SP();
		BigDecimal refNo = spIn.get("REF_NO").toBigDecimal();
		MKKDateTime today = new MKKDateTime(true);
		MKKDateTime now = new MKKDateTime(false);

		Session session = null;
		try {

			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK25_APPROVE);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			RightUsingUtil.askForPrivilage(privilage);

			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select crwi from CancelledRuWpInvestor crwi where crwi.refNo=:refNo");
			query.setParameter("refNo", refNo);
			List list = query.list();

			CancelledRuWpInvestor crwi = (CancelledRuWpInvestor) list.get(0);
			RuWpInvestor ruWpInv = session.get(RuWpInvestor.class, crwi.getWpInvOid());
			query = session.createQuery("select ruWp from RuInfoWithPrice ruWp where ruWp.ruRefOid = :ruRefOid");
			query.setParameter("ruRefOid", ruWpInv.getRuRefOid());
			list = query.list();
			RuInfoWithPrice ruWp = (RuInfoWithPrice) list.get(0);

			// Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarasına ait
			// kaydın durum kodu “ON”= Onay olmalıdır
			if (!((ruWpInv.getOpStat().equals(RightUsingConstants.ONAY) || ruWpInv.getOpStat().equals(RightUsingConstants.KABUL_ONAY)) && StringUtils.isNotBlank(ruWpInv.getInstOid())))
				throw new KSPException(ErrorConstants.TM505_errorCode,
						"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarasına ait kaydın durum kodu “ON”= Onay olmalıdır");

			// Onaylanmış Bedelli Kullanım İptal Referans numarasına ait kaydın
			// durum kodu= “GR” olmalıdır
			if (!crwi.getOpStat().equals(RightUsingConstants.GIRIS))
				throw new KSPException(ErrorConstants.HK29_errorCode,
						"Onaylanmış Bedelli Kullanım İptal Referans numarasına ait kaydın durum kodu= “GR” olmalıdır");

			// Bedelli son kullanım tarih ve saati güncel tarih ve saatten küçük
			// olmamalıdır.
			if (MKKDateTimeUtil.isAfterDate(today, new MKKDateTime(ruWp.getRuLastDate())))
				throw new KSPException(ErrorConstants.HK27_errorCode,
						"Bedelli son kullanım tarih ve saati güncel tarih ve saatten küçük olmamalıdır. ");

			if (MKKDateTimeUtil.isEqualsDate(today, new MKKDateTime(ruWp.getRuLastDate())) && MKKDateTimeUtil.isAfterTime(now, new MKKDateTime(ruWp.getRuLastTime())))
				throw new KSPException(ErrorConstants.HK27_errorCode,
						"Bedelli son kullanım tarih ve saati güncel tarih ve saatten küçük olmamalıdır. ");
			
			// Bedelli kullanım sonunda verilen kıymet bakiye kontrolü yapılır.
			SP balSp = RightUsingUtil.getAccountBalance(ruWpInv.getAccIdOid(), ruWpInv.getSubAccOid(), ruWpInv.getAddDefCodeOid(),
					ruWp.getRuIsinMicOid());
			BigDecimal currentBalance = balSp.get("BALANCE").toBigDecimal();

			BigDecimal[] balArray = RightUsingUtil.calculateAmounts(ruWpInv.getBalance(), ruWp.getRuRatio(), ruWp.getRuPrice());
			if (balArray[1].compareTo(currentBalance) > 0)
				throw new KSPException(ErrorConstants.B070_errorCode,
						"Onay iptal işleminin gerçekleşmesi için yatırımcı hesabında en az bedelli kullanım sonucu verilen adet kadar bakiye olmalıdır");
			String mbrClassCode = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruWpInv.getMbrIdOid(), "").getAsString("MBR_CLASS_CODE");
			if (!KSPConstants.IHRACCI.equals(mbrClassCode) && !RightUsingConstants.processTypeHK28.equals(ruWpInv.getProcessType())) {
				// Üye sınıfı İhraçcı değil ise Bedelli Kullanım Onay İptal
				// işlemi için gerekli nakit bakiye kontrolü yapılır.
				SP spCheckCashTrans = new SP();
				spCheckCashTrans.setServiceName(MksServiceEnum.CASH_GET_TRANSACTIONS_WITHOUT_PAYMENT_REFNO);
				spCheckCashTrans.put("RU_INFO_OID", ruWp.getRuRefOid());
				SP spAvailableTrans = ServiceExecuter.execute(spCheckCashTrans);
				BigDecimal availableTrans = spAvailableTrans.get("CORRBANK_ACC_TRANS_AMOUNT").toBigDecimal();
				if (balArray[2].compareTo(availableTrans) > 0)
					throw new KSPException(ErrorConstants.MB21_errorCode,
							"Muhabir Banka Nakit Hareket Listesinde, “ işlem tipi = 2 , hareket tipi = Çıkış, durum kodu = GR-Giriş, MKK ödeme referansı: boş olan bir kayıtların tutar toplamı” iptal edilmek istenen kaydın iade nakit tutarından büyük olmalıdır");
			}
			// ONAYLANMIŞ BEDELLİ KULLANIM İPTALİ listesindeki kaydın durum kodu
			// “ON” olarak güncellenir.
			crwi.setOpStat(RightUsingConstants.ONAY);

			// Bedelli Karşılıklarını Yatıran Yatırımcı listesinde ilgili kaydın
			// durum kodu “IA” = İade olarak güncellenir
			ruWpInv.setOpStat(RightUsingConstants.IADE);
			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, ruWp.getRuRefOid());

			if (!KSPConstants.IHRACCI.equals(mbrClassCode) && !RightUsingConstants.processTypeHK28.equals(ruWpInv.getProcessType())) {
				SP spSendParams = new SP();
				spSendParams.setServiceName(MksServiceEnum.MB_ALLOTMENT_RIGHT_MBR_COMPLETED);// "CASH_INSERT_CORR_BANK_SUBSCR_AMOUNT");
				spSendParams.put("MSG_CHANNEL", spIn.getAsString("MSG_CHANNEL"));
				spSendParams.put("MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
				spSendParams.put("ORDER_INDEX", spIn.getAsString("ORDER_INDEX"));
				spSendParams.put("BANK_BRANCH_CODE_OID", RightUsingUtil.getCorrBankBranchOid(""));
				spSendParams.put("CORRBANK_ACCOUNT_NO", RightUsingUtil.getCorrBankWPAccNo(RightUsingUtil.getCorrBankBranchOid("")));
				spSendParams.put("MBR_ID_OID", ruWpInv.getMbrIdOid());
				spSendParams.put("AMOUNT", balArray[2].negate());// ruWpInv.getBalance().multiply(ruWP.getRuRatio().divide(new
																	// BigDecimal(100),2,BigDecimal.ROUND_HALF_UP)).multiply(ruWP.getRuPrice()));
				// RightUsers tablosunda Balance olarak Kisinin o andaki mevcut
				// bakiyesi kadar Ruchan Bakiye Tutuluyor
				// RuWpInv tablosunda Balance olarak Ruchan Bakiye'den dusen
				// bakiye miktari tutuluyor. (Bedelli orani ve Bedelli tutari
				// ile carpilmamis hali)
				// gerekli olmasi durumunda kisinin o ana kadar kullandigi
				// Ruchan Bakiyesini hesaplayabilmek icin uygun.
				spSendParams.put("VALOR_DATE", today.toString());
				spSendParams.put("RU_OID", ruWp.getRuRefOid());
				spSendParams.put("CURR_CODE_OID", RightUsingUtil.getCurrencyOid(RightUsingConstants.defaultCurrency4HK24));
				spSendParams.put("ISSUER_MBR_ID_OID", ruInfo.getMbrIdOid());
				SP isinSp = RightUsingUtil.getIsinMicFromOid(ruWp.getRuRuchanIsinMicOid());
				spSendParams.put("ISIN_OID", isinSp.getAsString("ISIN_OID"));
				spSendParams.put("ISIN", isinSp.getAsString("ISIN"));
				spSendParams.put("COMMENT", "İPTAL NEDENİYLE NAKİT İADESİ");
				SP spGetParams = ServiceExecuter.execute(spSendParams);

				// Servisten dönen Muhabir banka nakit hareket referansı
				// ONAYLANMIŞ BEDELLİ KULLANIM İPTALİ listesinde ilgili kayıt
				// için güncellenir.
				crwi.setCorrbankTransOid(spGetParams.getAsString("TRANS_OID"));
			}

			String sdrMbrId = null;
			SP sdrMbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");
			if (sdrMbrIdSP.existsKey("MBR_ID"))
				sdrMbrId = sdrMbrIdSP.getAsString("MBR_ID");
			
			// İlgili yatırımcı hesabındaki Bedelli Kullanım karşılığında
			// verilen kıymet bakiyesi geri alınır
			SP instHCExit = RightUsingUtil.createInstruction(today.toString(),
					ruWpInv.getMbrIdOid(),
					ruInfo.getMbrIdOid(),
					ruWpInv.getAccIdOid(),
					"",
					ruWpInv.getSubAccOid(),
					RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
					ruWp.getRuIsinMicOid(),
					ruWpInv.getAddDefCodeOid(),
					balArray[1],
					KSPConstants.HAK_KULLANIM_ONAYLI_BEDELLI_KULLANIM_TALIMATI,
					spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("ORDER_INDEX"),
					RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);

			SP instHCInstert = RightUsingUtil.createInstruction(today.toString(),
					"",
					ruWpInv.getMbrIdOid(),
					"",
					ruWpInv.getAccIdOid(),
					RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
					ruWpInv.getSubAccOid(),
					/** PRT-12123 */
					ruWp.getRuRuchanIsinMicOid(),
					ruWpInv.getAddDefCodeOid(),
					ruWpInv.getBalance(),
					KSPConstants.HAK_KULLANIM_RUCHAN_IADE_TALIMATI,
					spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("ORDER_INDEX"),
					RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);

			/*
			 * RHNA veya RHNV alt hesaplarından kullanılıyorsa rehindeki Rüçhan miktarı azaltılır. Kımyet miktarı arttırılır.
			 */
			if (ruWpInv.getPlListOid() != null && !ruWpInv.getPlListOid().equals("")) {
				// Rehin/Teminat listelerinden Ruchan Bakiye cikilir.
				RightUsingUtil.insertPlExitEntryWithPlOid(ruWpInv.getPlListOid(),
						RightUsingConstants.exitPlReason,
						spIn.getAsString("MESSAGE_OID"),
						ruWpInv.getMsgSeqNo(),
						spIn.getAsString("SENDER"),
						ruWp.getRuIsinMicOid(),
						ruWpInv.getAddDefCodeOid(),
						balArray[1]);

				// Rehin Teminat listelerinden cikilan Ruchan Bakiyelerin
				// yerine, bedelli artirim sonucu verilecek olan ISIN girisi
				// yapilir.
				RightUsingUtil.insertNewPlEntry(ruWpInv.getPlListOid(),
						"HK",
						spIn.getAsString("MESSAGE_OID"),
						ruWpInv.getMsgSeqNo(),
						spIn.getAsString("SENDER"),
						ruWp.getRuRuchanIsinMicOid(),
						ruWpInv.getAddDefCodeOid(),
						ruWpInv.getBalance());
			}
			// HACIZ tablolarından rüçhan kıymetler çıkılır, verilecek olan
			// kıymetler girilir.
			/*
			 * HACZ alt hesabından kullanılıyorsa hacizdeki Rüçhan miktarı azaltılır. Kımyet miktarı arttırılır.
			 */
			else if (ruWpInv.getHcListOid() != null && !ruWpInv.getHcListOid().equals("")) {
				RightUsingUtil.exitHcTransaction(ruWpInv.getHcListOid(), ruWp.getRuIsinMicOid(), ruWpInv.getAddDefCodeOid(), balArray[1],
						RightUsingConstants.exitHcReason, instHCExit.getAsString("MKK_INST_OID"));
				RightUsingUtil.insertNewHcTransaction(ruWpInv.getHcListOid(), ruWp.getRuRuchanIsinMicOid(), ruWpInv.getAddDefCodeOid(),
						"BEDELLI IPTALI RUCHAN ISIN GIRIS", ruWpInv.getBalance(), ruWp.getRuIsinMicOid(), instHCInstert.getAsString("MKK_INST_OID"));
			}
			
			session.update(ruWpInv);
			session.flush();
			spIn.put("REF_NO", ruWpInv.getRefNo());
			spIn.put("ISIN", RightUsingUtil.getIsinFromIsinMicOid(ruWp.getRuRuchanIsinMicOid()));
			spIn.put("BALANCE", ruWpInv.getBalance());
			spIn.put("SWIFT_PROCESS_REF", ruWp.getSwiftProcessRef());
			spIn.put("ACC_NO", RightUsingUtil.getAccountNoFromOid(ruWpInv.getAccIdOid()));
			RightUsingUtil.makeSwiftNotifForMembers(spIn, RightUsingConstants.PURPOSE_MT567CPRC, KSPConstants.SWIFT_NOTIF_PARAM_MT567);

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}

		return spOut;
	}

	// MKK_HK_25_PROCESS_CANCEL
	@MksService(serviceName = MksServiceEnum.MKK_HK_25_PROCESS_CANCEL)
	public SP processOrderCancel(SP spIn) throws KSPException {
		SP spOut = new SP();
		BigDecimal refNo = spIn.get("REF_NO").toBigDecimal();
		MKKDateTime today = new MKKDateTime(true);
		MKKDateTime now = new MKKDateTime(false);

		Session session = null;
		try {

			SP privilage = new SP();

			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK25_CANCEL);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			RightUsingUtil.askForPrivilage(privilage);

			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select crwi from CancelledRuWpInvestor crwi where crwi.refNo=:refNo");
			query.setParameter("refNo", refNo);
			List list = query.list();

			CancelledRuWpInvestor crwi = (CancelledRuWpInvestor) list.get(0);
			RuWpInvestor ruWpInv = session.get(RuWpInvestor.class, crwi.getWpInvOid());
			query = session.createQuery(" select ruWp from RuInfoWithPrice ruWp where ruWp.ruRefOid = :ruRefOid");
			query.setParameter("ruRefOid", ruWpInv.getRuRefOid());
			list = query.list();
			RuInfoWithPrice ruWp = (RuInfoWithPrice) list.get(0);

			// Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarasına ait
			// kaydın durum kodu “ON”= Onay olmalıdır
			if (!ruWpInv.getOpStat().equals(RightUsingConstants.ONAY))
				throw new KSPException(ErrorConstants.TM505_errorCode,
						"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarasına ait kaydın durum kodu “ON”= Onay olmalıdır");

			// Onaylanmış Bedelli Kullanım İptal Referans numarasına ait kaydın
			// durum kodu= “GR” olmalıdır
			if (!crwi.getOpStat().equals(RightUsingConstants.GIRIS))
				throw new KSPException(ErrorConstants.HK29_errorCode,
						"Onaylanmış Bedelli Kullanım İptal Referans numarasına ait kaydın durum kodu= GR olmalıdır");

			// Bedelli son kullanım tarih ve saati güncel tarih ve saatten küçük
			// olmamalıdır.
			if (MKKDateTimeUtil.isAfterDate(today, new MKKDateTime(ruWp.getRuLastDate())))
				throw new KSPException(ErrorConstants.HK27_errorCode,
						"Bedelli son kullanım tarih ve saati güncel tarih ve saatten küçük olmamalıdır. ");

			if (MKKDateTimeUtil.isEqualsDate(today, new MKKDateTime(ruWp.getRuLastDate())) && MKKDateTimeUtil.isAfterTime(now, new MKKDateTime(ruWp.getRuLastTime())))
				throw new KSPException(ErrorConstants.HK27_errorCode,
						"Bedelli son kullanım tarih ve saati güncel tarih ve saatten küçük olmamalıdır. ");

			crwi.setOpStat(RightUsingConstants.IPTAL);
			session.save(crwi);
			session.flush();

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}

		return spOut;
	}
}