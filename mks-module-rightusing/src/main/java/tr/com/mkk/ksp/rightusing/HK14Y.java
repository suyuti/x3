package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.IbanUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.kap.KAPHKNotifUtils;
import tr.com.mkk.ksp.rightusing.kap.KAPHKUtils;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoCapDecrease;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWOPrice;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.SecRuSqueezeOut;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/*
 * Hak Kullandırım Giriş, Değişiklik, Onay, İptal işlemlerini yapan fonksiyonları içerir.
 * 
 * @author merden
 */
@Component(name = MksComponent.RightUsing)
public class HK14Y implements ErrorConstants {

	/**
	 * <b>Servis adi: </b>MKK_HK_14Y_PROCESS_ORDER_NEW <br>
	 * <b>Amac: </b>Ekrandan gönderilen bilgilerle Hak Kullanım giriş işlemlerini yapar. Hak Kullanım bilgilerini ve detay kayıtlarını kullanılacak olan tablolara 'GR' durum koduyla kaydeder. <br>
	 * <b>Spect: </b>Hak Kullanım HK14 Giriş <br>
	 * <b>Input: </b>-<!--RU_MBR_ID, RU_ISIN, RU_MIC, RU_ADD_DEF, RU_DATE, TRANSACTION_DATE, IS_BEDELLI, IS_BEDELSIZ, IS_TEMETTU, IS_SERMAYE_AZALTIM, SENDER, PURPOSE, RU_MIC, MAHSUP_YES <br>
	 * Bedelli Hak Kullanım için : BEDELLI_LAST_DATE, BEDELLI_LAST_TIME, BEDELLI_RATIO, BEDELLI_INC_AMOUNT, BEDELLI_PRICE, BEDELLI_RUCHAN_ISIN, BEDELLI_ISIN, BEDELLI_COUPON_NO <br>
	 * Bedelsiz Hak Kullanım için : BEDELSIZ_ISIN, BEDELSIZ_RATIO, BEDELSIZ_INC_AMOUNT, BEDELSIZ_COUPON_NO <br>
	 * Sermaye Azaltımı için : CAP_DEC_RATIO, CAP_DEC_AMOUNT <br>
	 * Temettü dağıtımı için : DIVIDENT_RATIO, DIVIDENT_BRUT_RATIO, TEMETTU_COUPON_NO--> <br>
	 * <b>Output:</b>-<!--
	 * <ul>
	 * <li>MEMBER_ID, ACC_NO, CH_MBR_CODE,
	 * </ul>
	 * -->
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.MKK_HK_14Y_PROCESS_ORDER_NEW)
	public SP processOrder_NEW_RU_INFO(SP spIn) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			boolean isBedelli = false;
			boolean isBedelsiz = false;
			boolean isSermayeAzaltim = false;
			boolean isTemettu = false;
			boolean isOrtakliktanCikarma = false;
			String islemTuru = "";

			/**
			 * Yetki kontrolü yapılır.
			 */
			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_NEW_RU_INFO);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			RightUsingUtil.askForPrivilage(privilage);

			String ruMbrId = spIn.getAsString("RU_MBR_ID");
			String ruIsinCode = spIn.getAsString("RU_ISIN");
			String ruMicCode = spIn.getAsString("RU_MIC");
			String ruAddDefCode = spIn.getAsString("RU_ADD_DEF").equals("") ? RightUsingConstants.RIGHT_USING_ADD_DEF
					: spIn.getAsString("RU_ADD_DEF");
			String ruDate = spIn.getAsString("RU_DATE");
			String transactionDate = spIn.getAsString("TRANSACTION_DATE");
			String isinMicOid = RightUsingUtil.getIsinMicOid(ruIsinCode, ruMicCode);

			// İşlem yapılan üyede mesaj işlevi bazında yetkisi yoksa MY04
			// Hatası
			SP newPrivilage = new SP();
			newPrivilage.put("USER_CODE", spIn.getAsString("SENDER"));
			newPrivilage.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			newPrivilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_NEW_RU_INFO);
			newPrivilage.put("MBR_ID", ruMbrId);
			RightUsingUtil.askForPrivilage(newPrivilage);

			/**
			 * Validation metodu çağırılır
			 */
			newRuValidator(spIn);

			/**
			 * IB01
			 */
			if (spIn.get("IS_BEDELLI").toBoolean()) {
				String bedelliBankAccNo = spIn.getAsString("BEDELLI_BANK_ACC_NO");
				RightUsingUtil.controlBankAccNo(bedelliBankAccNo);
				/** Y317 hata kontrolu */
				if (!((bedelliBankAccNo == null || bedelliBankAccNo.length() != 26) || (!bedelliBankAccNo.startsWith(IbanUtil._TR)))) {
					String newBankCode = StringUtils.leftPad(spIn.getAsString("BEDELLI_BANK_CODE").trim(), 5, '0');
					if (!StringUtils.equals(bedelliBankAccNo.substring(4, 9), newBankCode))
						throw new KSPException(ErrorConstants.Y317_errorCode);
				}
			}

			/**
			 * Hak Kullanım Kontrolleri yapılır.
			 */
			RightUsingUtil.controlRightUsingEntry(spIn, RightUsingConstants.PURPOSE_NEW_RU_INFO);

			String mahsup = KSPConstants.EVET;
			if (!spIn.get("MAHSUP_YES").toBoolean())
				mahsup = KSPConstants.HAYIR;

			if (spIn.get("IS_BEDELLI").toBoolean()) {
				isBedelli = true;
				islemTuru = islemTuru.concat("BEDELLİ");
			}
			if (spIn.get("IS_BEDELSIZ").toBoolean()) {
				isBedelsiz = true;
				islemTuru = islemTuru.concat(",").concat("BEDELSİZ");
			}
			if (spIn.get("IS_SERMAYE_AZALTIM").toBoolean()) {
				isSermayeAzaltim = true;
				islemTuru = islemTuru.concat(",").concat("SERMAYE AZALTIMI");
			}
			if (spIn.get("IS_TEMETTU").toBoolean()) {
				isTemettu = true;
				islemTuru = islemTuru.concat(",").concat("TEMETTÜ");
			}
			if (spIn.get("IS_ORTAKLIKTAN_CIKARMA").toBoolean()) {
				isOrtakliktanCikarma = true;
				islemTuru = islemTuru.concat("ORTAKLIKTAN ÇIKARMA");
			}

			/**
			 * Kayıt tarihine ilişkin İşlem tarihi bulunur. Ekrandan girilen değer farklı ise hata verilir.
			 */
			String expectedTransDate = SettlementCalendarUtil.getSettlementDate(ruDate, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
			if (!isOrtakliktanCikarma && (null == expectedTransDate || !expectedTransDate.equals(transactionDate)))
				throw new KSPException(ErrorConstants.T106_errorCode, "T105");

			/**
			 * ISIN kodu için aynı kayıt tarihli GR,GO,KG vaya ON durumunda kayıt varsa hata verilir.
			 */

			Query<?> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.isinMicOid=:isinMicOid " +
					"and (ruInfo.opStat=:opStat1 or ruInfo.opStat=:opStat2 or ruInfo.opStat=:opStat3 or  ruInfo.opStat=:opStat4) " +
					"and ruInfo.capIncDate=to_date(:capIncDate , 'YYYYMMDD')");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("opStat1", RightUsingConstants.GIRIS);
			query.setParameter("opStat2", RightUsingConstants.GIRIS_ONAY);
			query.setParameter("opStat3", RightUsingConstants.KABUL_GIRIS);
			query.setParameter("opStat4", RightUsingConstants.ONAY);
			query.setParameter("capIncDate", ruDate);
			Iterator it = query.iterate();
			RightUsingInfo ruInfo = null;
			if (it.hasNext()) {
				ruInfo = (RightUsingInfo) it.next();
				if (CacheUtil.getGeneralParamByKeyCode("SEC_RU_ACTIVITY_FLAG", "N").getKeyValue().equals("Y")) {
					HashMap<String, Object> ruDetail = KAPHKUtils.getRuInfoDetails(ruInfo.getObjid());
					RuInfoWithPrice ruInfoWithPrice = (RuInfoWithPrice) ruDetail.get("RuInfoWithPrice");
					RuInfoWOPrice ruInfoWOPrice = (RuInfoWOPrice) ruDetail.get("RuInfoWOPrice");
					RuInfoWOPrice ruInfoWOPriceII = (RuInfoWOPrice) ruDetail.get("RuInfoWOPriceII");
					RuInfoCapDecrease ruInfoCapDecrease = (RuInfoCapDecrease) ruDetail.get("RuInfoCapDecrease");
					RuInfoDivident ruInfoDivident = (RuInfoDivident) ruDetail.get("RuInfoDivident");

					if ((ruInfoWithPrice != null && isBedelli) ||
							(ruInfoCapDecrease != null && isSermayeAzaltim) ||
							(ruInfoDivident != null && isTemettu) ||
							(ruInfoWOPrice != null && isBedelsiz
									&& (new BigDecimal("0").compareTo(spIn.get("BEDELSIZ_TEMETTU_RATIO").toBigDecimal()) != 0))
							||
							(ruInfoWOPriceII != null && isBedelsiz
									&& (new BigDecimal("0").compareTo(spIn.get("BEDELSIZ_OTHER_RATIO").toBigDecimal()) != 0)))
						throw new KSPException(ErrorConstants.HK59_errorCode,
								"Sistemde aynı ISIN kodu ve aynı hak kullanım kayıt tarihinde tanımlanmış kayıt olmamalıdır.");
				}
				else
					throw new KSPException(ErrorConstants.HK59_errorCode,
							"Sistemde aynı ISIN kodu ve aynı hak kullanım kayıt tarihinde tanımlanmış kayıt olmamalıdır.");

			}

			spIn.put("ISLEM_TURU", islemTuru);
			String ruRefNo = "";
			if (CacheUtil.getGeneralParamByKeyCode("SEC_RU_ACTIVITY_FLAG", "N").getKeyValue().equals("Y") && ruInfo != null) {
				ruRefNo = ruInfo.getRefNo();
				ruInfo.setOpStat(RightUsingConstants.GIRIS);
				session.update(ruInfo);
				session.flush();
				spIn.put("NEW_REF_NO", ruRefNo);
				spIn.put("RU_REF_NO", ruRefNo);
			}
			else {
				ruRefNo = RightUsingUtil.generateReferenceNo();
				ruInfo = new RightUsingInfo();
				ruInfo.setAddDefOid(RightUsingUtil.getAddDefOid(ruAddDefCode));
				ruInfo.setCapIncDate(ruDate);
				ruInfo.setIsinMicOid(RightUsingUtil.getIsinMicOid(ruIsinCode, ruMicCode));

				String ruMbrOid = null;
				SP ruMbrOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(ruMbrId, "", "");
				if (ruMbrOidSP.existsKey("MBR_OID"))
					ruMbrOid = ruMbrOidSP.getAsString("MBR_OID");

				ruInfo.setMbrIdOid(ruMbrOid);
				ruInfo.setMsgIdOid(msgIdOid);
				ruInfo.setOpStat(RightUsingConstants.GIRIS);
				ruInfo.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				spIn.put("RU_REF_NO", ruRefNo);
				ruInfo.setRefNo(ruRefNo);
				ruInfo.setInstallmentNo(0);
				spIn.put("NEW_REF_NO", ruRefNo);
				ruInfo.setTransDate(transactionDate);
				ruInfo.setMahsup(mahsup);
				session.save(ruInfo);
				session.flush();
			}

			if (isBedelli) {
				RuInfoWithPrice ruInfoWithPrice = new RuInfoWithPrice();
				RightUsingUtil.saveBedelli(ruInfoWithPrice, spIn);
				ruInfoWithPrice.setRuRefOid(ruInfo.getObjid());
				session.save(ruInfoWithPrice);
				ruInfo.setHasInfoWp(KSPConstants.EVET);
				session.update(ruInfo);
				if (spIn.existsKey("BEDELLI_NEV")) {
					String nev = spIn.getAsString("BEDELLI_NEV").trim();
					if (null != nev && !nev.equals("")) {
						if (nev.equals("N")) {
							ruInfo.setNewNomineeBearer(RightUsingConstants.NAMA);
							session.save(ruInfo);
						}
						else if (nev.equals("H")) {
							ruInfo.setNewNomineeBearer(RightUsingConstants.HAMILINE);
							session.save(ruInfo);
						}
					}
				}
			}

			if (isBedelsiz) {
				BigDecimal bedelsizUseRatio = spIn.get("BEDELSIZ_RATIO").toBigDecimal();
				BigDecimal bedelsizTemettuRatio = spIn.get("BEDELSIZ_TEMETTU_RATIO").toBigDecimal();
				BigDecimal bedelsizOtherRatio = spIn.get("BEDELSIZ_OTHER_RATIO").toBigDecimal();
				BigDecimal incAmount = spIn.get("BEDELSIZ_INC_AMOUNT").toBigDecimal();

				if (!bedelsizUseRatio.equals(bedelsizTemettuRatio.add(bedelsizOtherRatio)))
					throw new KSPException(ErrorConstants.T100_errorCode,
							"Hak kullanım oranı, Temettüden hak kullanım oranı ile Diğer hak kullanım oranı toplamına eşit olmalı");

				RuInfoWOPrice ruInfoWOPrice = new RuInfoWOPrice();

				if (CacheUtil.getGeneralParamByKeyCode("SEC_RU_ACTIVITY_FLAG", "N").getKeyValue().equals("Y")) {

					ruInfoWOPrice.setRuRefOid(ruInfo.getObjid());

					if (bedelsizTemettuRatio.compareTo(new BigDecimal("0")) != 0) {
						ruInfoWOPrice.setOtherRuRatio(null);
						ruInfoWOPrice.setTemettuRuRatio(bedelsizTemettuRatio);
						RightUsingUtil.saveBedelsiz(ruInfoWOPrice, spIn);
						ruInfoWOPrice.setRuRatio(bedelsizTemettuRatio);
						session.save(ruInfoWOPrice);
						ruInfo.setHasInfoWop(KSPConstants.EVET);
						session.update(ruInfo);
					}

					RuInfoWOPrice ruInfoWOPriceII = null;
					if (bedelsizOtherRatio.compareTo(new BigDecimal("0")) != 0) {
						ruInfoWOPriceII = (RuInfoWOPrice) ruInfoWOPrice.clone();
						ruInfoWOPriceII.setTemettuRuRatio(null);
						ruInfoWOPriceII.setOtherRuRatio(bedelsizOtherRatio);
						RightUsingUtil.saveBedelsiz(ruInfoWOPriceII, spIn);
						ruInfoWOPriceII.setRuRatio(bedelsizOtherRatio);
						session.save(ruInfoWOPriceII);
						ruInfo.setHasInfoWopII(KSPConstants.EVET);
						session.update(ruInfo);
					}

					if (bedelsizOtherRatio.compareTo(new BigDecimal("0")) != 0 && bedelsizTemettuRatio.compareTo(new BigDecimal("0")) != 0) {
						ruInfoWOPrice.setIncAmount(incAmount.divide(new BigDecimal("2"), 6, BigDecimal.ROUND_FLOOR));
						session.update(ruInfoWOPrice);
					}

					if (bedelsizOtherRatio.compareTo(new BigDecimal("0")) != 0 && bedelsizTemettuRatio.compareTo(new BigDecimal("0")) != 0) {
						ruInfoWOPriceII.setIncAmount(incAmount.divide(new BigDecimal("2"), 6, BigDecimal.ROUND_FLOOR));
						session.update(ruInfoWOPriceII);
					}
					session.flush();

					String ruMbrOid = null;
					SP ruMbrOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("RU_MBR_ID"), "", "");
					if (ruMbrOidSP.existsKey("MBR_OID"))
						ruMbrOid = ruMbrOidSP.getAsString("MBR_OID");

					RightUsingUtil.calculateWopdProfitForPeriod(ruMbrOid,
							spIn.get("BEDELSIZ_DETAY_DONEM_KAR").toBigDecimal());
				}
				else {
					ruInfoWOPrice.setTemettuRuRatio(spIn.get("BEDELSIZ_TEMETTU_RATIO").toBigDecimal());
					ruInfoWOPrice.setOtherRuRatio(spIn.get("BEDELSIZ_OTHER_RATIO").toBigDecimal());
					RightUsingUtil.saveBedelsiz(ruInfoWOPrice, spIn);
					ruInfoWOPrice.setRuRefOid(ruInfo.getObjid());
					session.save(ruInfoWOPrice);
					ruInfo.setHasInfoWop(KSPConstants.EVET);
					session.update(ruInfo);
				}

				if (spIn.existsKey("BEDELSIZ_NEV")) {
					String nev = spIn.getAsString("BEDELSIZ_NEV").trim();
					if (null != nev && !nev.equals("")) {
						if (nev.equals("N")) {
							ruInfo.setNewNomineeBearer(RightUsingConstants.NAMA);
							session.save(ruInfo);
						}
						else if (nev.equals("H")) {
							ruInfo.setNewNomineeBearer(RightUsingConstants.HAMILINE);
							session.save(ruInfo);
						}
					}
				}

			}

			if (isSermayeAzaltim) {
				RuInfoCapDecrease ruInfoCapDecrease = new RuInfoCapDecrease();
				RightUsingUtil.saveCapDecrease(ruInfoCapDecrease, spIn);
				ruInfoCapDecrease.setRuRefOid(ruInfo.getObjid());
				session.save(ruInfoCapDecrease);
				ruInfo.setHasCapDecrease(KSPConstants.EVET);
				session.update(ruInfo);
			}

			if (isTemettu) {
				RuInfoDivident ruInfoDivident = new RuInfoDivident();
				RightUsingUtil.saveDivident(ruInfoDivident, spIn, ruInfo.getIsinMicOid());
				ruInfoDivident.setRuRefOid(ruInfo.getObjid());
				session.save(ruInfoDivident);
				ruInfo.setHasInfoDivident(KSPConstants.EVET);
				session.update(ruInfo);
			}

			if (isOrtakliktanCikarma) {
				SecRuSqueezeOut squeezeOut = new SecRuSqueezeOut();
				RightUsingUtil.saveSecRuSqueezeOut(squeezeOut, spIn, ruInfo.getIsinMicOid());
				squeezeOut.setRuRefOid(ruInfo.getObjid());
				session.save(squeezeOut);
				ruInfo.setHasSqueezeOut(KSPConstants.EVET);
				session.update(ruInfo);
			}

			/**
			 * Kıymetin imtiyazlısı var mı kontrolü yapılır.
			 */
			SP chsecCodeSp = new SP();
			chsecCodeSp.setServiceName(MksServiceEnum.SECURITIES_PRIVILEGE_CHSECCODE_DEFINED);
			chsecCodeSp.put("ISIN_MIC_OID", ruInfo.getIsinMicOid());
			SP spOut = ServiceExecuter.execute(chsecCodeSp);
			spIn.put("EXIST", spOut.getAsString("EXIST"));

			session.flush();

			RightUsingUtil.makeNotification(ruRefNo, spIn.getAsString("PURPOSE"), spIn.getAsString("MESSAGE_OID"),
					spIn.get("ORDER_INDEX").toInteger(), spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("MESSAGE_ID"), "HK14logNoteGr",
					spIn.existsKey("NEW_TX"), "", null);

			/**
			 * Onay yetkisi varsa onaya gönderilir.
			 */
			// İşlem yapılan üyede Giriş yetkisi var ama Onay Yetkisi yoksa
			// burda hata ekrana yansıtılmaz
			// Giriş durumunda kaydını atar ve güncelleme ekranından onaylamak
			// istediğinde hata alır.
			// privilage.put("MSG_PURPOSE",
			// HKConstants.PURPOSE_APPROVE_RU_INFO_ENTRY);
			try {
				newPrivilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_APPROVE_RU_INFO_ENTRY);
				RightUsingUtil.askForPrivilage(newPrivilage);
				SP spApprove = new SP();
				spApprove.putAll(spIn);
				spApprove.setServiceName(MksServiceEnum.MKK_HK_14Y_PROCESS_ORDER_APPROVE);
				spApprove.put("PURPOSE", RightUsingConstants.PURPOSE_APPROVE_RU_INFO_ENTRY);
				spApprove.remove("MSG_FUNCTION_OID");
				spApprove.put("REF_NO", ruInfo.getRefNo());
				ServiceExecuter.execute(spApprove);
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, "MESSAGE_OID : " + msgIdOid + "HK14 giris otomatik onay isleminde hata alindi: ", e);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_14Y_PROCESS_ORDER_UPDATE <br>
	 * <b>Amac: </b>Hak Kullanım güncelleme işlemlerini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK14 Güncelleme <br>
	 * <b>Input: </b>-<!--RU_MBR_ID, RU_ISIN, RU_MIC, RU_ADD_DEF, RU_DATE, TRANSACTION_DATE, IS_BEDELLI, IS_BEDELSIZ, IS_TEMETTU, IS_SERMAYE_AZALTIM, SENDER, PURPOSE, RU_MIC, MAHSUP_YES <br>
	 * Bedelli Hak Kullanım için : BEDELLI_LAST_DATE, BEDELLI_LAST_TIME, BEDELLI_RATIO, BEDELLI_INC_AMOUNT, BEDELLI_PRICE, BEDELLI_RUCHAN_ISIN, BEDELLI_ISIN, BEDELLI_COUPON_NO <br>
	 * Bedelsiz Hak Kullanım için : BEDELSIZ_ISIN, BEDELSIZ_RATIO, BEDELSIZ_INC_AMOUNT, BEDELSIZ_COUPON_NO <br>
	 * Sermaye Azaltımı için : CAP_DEC_RATIO, CAP_DEC_AMOUNT <br>
	 * Temettü dağıtımı için : DIVIDENT_RATIO, DIVIDENT_BRUT_RATIO, TEMETTU_COUPON_NO--> <br>
	 * <b>Output:</b>-<!--
	 * <ul>
	 * <li>MEMBER_ID, ACC_NO, CH_MBR_CODE,
	 * </ul>
	 * -->
	 * 
	 * @param spIn Girdi parametrelerini tutan SP nesnesi
	 * @return Çıktı parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.MKK_HK_14Y_PROCESS_ORDER_UPDATE)
	public SP processOrder_UPDATE_RU_INFO_ENTRY(SP spIn) throws KSPException {

		String refNo = spIn.getAsString("REF_NO");
		Session session = null;
		Iterator it = null;
		try {
			/**
			 * Yetki kontrolü yapılır
			 */
			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_UPDATE_RU_INFO_IHR);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			RightUsingUtil.askForPrivilage(privilage);

			/**
			 * Validation metodu çağırılır
			 */
			newRuValidator(spIn);

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.refNo=:refNo");
			query.setParameter("refNo", refNo);
			it = query.iterate();
			if (it.hasNext()) {
				RuInfoWithPrice ruwp = null;
				RuInfoWOPrice ruwopIckaynaktan = null;
				RuInfoWOPrice ruwopTemettu = null;
				RuInfoCapDecrease rucd = null;
				RuInfoDivident rudiv = null;
				SecRuSqueezeOut squeezeOut = null;
				RightUsingInfo ruInfo = (RightUsingInfo) it.next();
				RightUsingInfo ruInfoOld = (RightUsingInfo) ruInfo.clone();
				String userType = RightUsingUtil.getDefinedUser(spIn.getAsString("SENDER")).getAsString("USER_TYPE");
				boolean bedelli = spIn.get("IS_BEDELLI").toBoolean();
				boolean bedelsiz = spIn.get("IS_BEDELSIZ").toBoolean();
				boolean bedelsizIckaynaktan = false;
				boolean bedelsizTemettu = false;
				boolean temettu = spIn.get("IS_TEMETTU").toBoolean();
				boolean sermayeAzlt = spIn.get("IS_SERMAYE_AZALTIM").toBoolean();
				boolean ortakliktanCikarma = spIn.get("IS_ORTAKLIKTAN_CIKARMA").toBoolean();
				String ruDate = spIn.getAsString("RU_DATE");
				String transactionDate = spIn.getAsString("TRANSACTION_DATE");
				String ruMbrId = spIn.getAsString("RU_MBR_ID");
				String ruIsinCode = spIn.getAsString("RU_ISIN");
				String ruMicCode = spIn.getAsString("RU_MIC");
				String ruAddDefCode = spIn.getAsString("RU_ADD_DEF").equals("") ? RightUsingConstants.RIGHT_USING_ADD_DEF : spIn.getAsString("RU_ADD_DEF");
				String ruAddDefOid = RightUsingUtil.getAddDefOid(ruAddDefCode);
				String mahsup = KSPConstants.EVET;
				if (!spIn.get("MAHSUP_YES").toBoolean())
					mahsup = KSPConstants.HAYIR;
				String msgIdOid = spIn.getAsString("MESSAGE_OID");

				// İşlem yapılan üyede mesaj işlevi bazında yetkisi yoksa MY04
				// Hatası
				SP newPrivilage = new SP();
				newPrivilage.put("USER_CODE", spIn.getAsString("SENDER"));
				newPrivilage.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
				newPrivilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_UPDATE_RU_INFO_IHR);
				newPrivilage.put("MBR_ID", ruMbrId);
				RightUsingUtil.askForPrivilage(newPrivilage);

				boolean isBedelliDeleted = false;
				boolean isBedelsizIckaynakDeleted = false;
				boolean isBedelsizTemettuDeleted = false;
				boolean isSermayeAzaltDeleted = false;
				boolean isTemettuDeleted = false;

				// iban kontrolu
				if (bedelli) {
					String bedelliBankAccNo = spIn.getAsString("BEDELLI_BANK_ACC_NO");
					RightUsingUtil.controlBankAccNo(bedelliBankAccNo);
					/** Y317 hata kontrolu IBAN oldugu durum icin */
					if (!((bedelliBankAccNo == null || bedelliBankAccNo.length() != 26) || (!bedelliBankAccNo.startsWith(IbanUtil._TR)))) {
						String newBankCode = StringUtils.leftPad(spIn.getAsString("BEDELLI_BANK_CODE").trim(), 5, '0');
						if (!StringUtils.equals(bedelliBankAccNo.substring(4, 9), newBankCode))
							throw new KSPException(ErrorConstants.Y317_errorCode);
					}
				}

				// Hak kullanımı kontrolü
				RightUsingUtil.controlRightUsingEntry(spIn, RightUsingConstants.PURPOSE_UPDATE_RU_INFO_IHR);

				MKKDateTime today = new MKKDateTime(true);
				List list = null;
				Query ruwpQuery = session.createQuery("select ruiwp from RuInfoWithPrice ruiwp where ruiwp.ruRefOid=:ruRefOid");
				ruwpQuery.setParameter("ruRefOid", ruInfo.getObjid());
				list = ruwpQuery.list();
				if (list.size() > 0) {
					ruwp = (RuInfoWithPrice) list.get(0);
					/**
					 * Hak Kullanım Tipi Değiştirilemez
					 */
					if (!bedelli) {
						ruwp.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(ruwp);
						ruInfo.setHasInfoWp(KSPConstants.HAYIR);
						session.update(ruInfo);
						isBedelliDeleted = true;
					}
					else {
						/**
						 * Güncel tarih >= kayıt tarihi ise değiştirilemeyecek alanların kontrolü yapılır.
						 */
						if (!MKKDateTimeUtil.isBeforeDate(today, new MKKDateTime(ruInfo.getCapIncDate()))) {
							if (ruwp.getIncAmount().compareTo(spIn.get("BEDELLI_INC_AMOUNT").toBigDecimal()) != 0
									|| ruwp.getRuPrice().compareTo(spIn.get("BEDELLI_PRICE").toBigDecimal()) != 0
									|| ruwp.getRuRatio().compareTo(spIn.get("BEDELLI_RATIO").toBigDecimal()) != 0
									|| (ruwp.getRuRuchanIsinMicOid() != null && !ruwp.getRuRuchanIsinMicOid().equals(
											RightUsingUtil.getIsinMicOid(spIn.getAsString("BEDELLI_RUCHAN_ISIN"), spIn.getAsString("RU_MIC")))))
								throw new KSPException(T093_errorCode,
										"Tüm hak kullanım bilgileri içerisinde (bedelli, bedelsiz, temettü, sermaye azaltımı), bedelli kullanım işlemine ait son kullanım tarihi, son kullanım saati, verilecek ISIN dışındaki sahalar güncellenmemiş olmalıdır.");

							if (null != ruwp.getCouponNo() && !ruwp.getCouponNo().equals(spIn.getAsString("BEDELLI_COUPON_NO")))
								throw new KSPException(T093_errorCode,
										"Tüm hak kullanım bilgileri içerisinde (bedelli, bedelsiz, temettü, sermaye azaltımı), bedelli kullanım işlemine ait son kullanım tarihi, son kullanım saati, verilecek ISIN dışındaki sahalar güncellenmemiş olmalıdır.");
						}
						/**
						 * Bedelli Son Kullanma Saati yalnızca MKK Kullanıcıları tarafından değiştirilebilir.
						 */
						if (!ruwp.getRuLastTime().equals(spIn.getAsString("BEDELLI_LAST_TIME")) && !KSPConstants.MKK_KULLANICISI.equals(userType))
							throw new KSPException(ErrorConstants.HK83_errorCode, "HK83");
					}

				}
				else {
					if (spIn.existsKey("CALLER_PAGE") && spIn.getAsString("CALLER_PAGE").toString().equals("HK14Y") && bedelli)
						throw new KSPException(ErrorConstants.HK60_errorCode, "HK60");
				}

				boolean errorHK60 = false;

				Query ruwopIckaynaktanQuery = session
						.createQuery("select ruwop from RuInfoWOPrice ruwop where ruwop.ruRefOid=:ruRefOid and ruwop.temettuRuRatio is null ");
				ruwopIckaynaktanQuery.setParameter("ruRefOid", ruInfo.getObjid());
				list = ruwopIckaynaktanQuery.list();
				if (list.size() > 0) {
					ruwopIckaynaktan = (RuInfoWOPrice) list.get(0);
					bedelsizIckaynaktan = true;
					if (!bedelsiz) {
						ruwopIckaynaktan.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(ruwopIckaynaktan);
						ruInfo.setHasInfoWopII(KSPConstants.HAYIR);
						session.update(ruInfo);
						isBedelsizIckaynakDeleted = true;
					}
					else {
						/**
						 * Güncel tarih >= kayıt tarihi ise değiştirilemeyecek alanların kontrolü yapılır.
						 */
						if (!MKKDateTimeUtil.isBeforeDate(today, new MKKDateTime(ruInfo.getCapIncDate()))) {
							if (ruwopIckaynaktan.getIncAmount().compareTo(spIn.get("BEDELSIZ_INC_AMOUNT").toBigDecimal()) != 0
									|| !StringUtils.equals(ruwopIckaynaktan.getRuIsinMicOid(), RightUsingUtil.getIsinMicOid(spIn.getAsString("BEDELSIZ_ISIN"), spIn.getAsString("RU_MIC")))
									|| ruwopIckaynaktan.getRuRatio().compareTo(spIn.get("BEDELSIZ_RATIO").toBigDecimal()) != 0
									|| (ruwopIckaynaktan.getTemettuRuRatio() != null
											&& ruwopIckaynaktan.getTemettuRuRatio().compareTo(spIn.get("BEDELSIZ_TEMETTU_RATIO").toBigDecimal()) != 0)
									|| (ruwopIckaynaktan.getOtherRuRatio() != null
											&& ruwopIckaynaktan.getOtherRuRatio().compareTo(spIn.get("BEDELSIZ_OTHER_RATIO").toBigDecimal()) != 0))
								throw new KSPException(T093_errorCode,
										"Tüm hak kullanım bilgileri içerisinde (bedelli, bedelsiz, temettü, sermaye azaltımı), bedelli kullanım işlemine ait son kullanım tarihi, son kullanım saati, verilecek ISIN dışındaki sahalar güncellenmemiş olmalıdır.");

							if (null != ruwopIckaynaktan.getCouponNo()
									&& !ruwopIckaynaktan.getCouponNo().equals(spIn.getAsString("BEDELSIZ_COUPON_NO")))
								throw new KSPException(T093_errorCode,
										"Tüm hak kullanım bilgileri içerisinde (bedelli, bedelsiz, temettü, sermaye azaltımı), bedelli kullanım işlemine ait son kullanım tarihi, son kullanım saati, verilecek ISIN dışındaki sahalar güncellenmemiş olmalıdır.");
						}
					}
				}
				else {
					if (spIn.existsKey("CALLER_PAGE") && spIn.getAsString("CALLER_PAGE").toString().equals("HK14Y") && bedelsiz) {
						errorHK60 = true;
					}
				}

				Query ruwopTemettuQuery = session
						.createQuery("select ruwop from RuInfoWOPrice ruwop where ruwop.ruRefOid=:ruRefOid and ruwop.temettuRuRatio is not null ");
				ruwopTemettuQuery.setParameter("ruRefOid", ruInfo.getObjid());
				list = ruwopTemettuQuery.list();
				if (list.size() > 0) {
					errorHK60 = false;
					ruwopTemettu = (RuInfoWOPrice) list.get(0);
					bedelsizTemettu = true;
					if (!bedelsiz) {
						ruwopTemettu.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(ruwopTemettu);
						ruInfo.setHasInfoWop(KSPConstants.HAYIR);
						session.update(ruInfo);
						isBedelsizTemettuDeleted = true;
					}
					else {
						/**
						 * Güncel tarih >= kayıt tarihi ise değiştirilemeyecek alanların kontrolü yapılır.
						 */
						if (!MKKDateTimeUtil.isBeforeDate(today, new MKKDateTime(ruInfo.getCapIncDate()))) {
							if (ruwopTemettu.getIncAmount().compareTo(spIn.get("BEDELSIZ_INC_AMOUNT").toBigDecimal()) != 0
									|| !StringUtils.equals(ruwopTemettu.getRuIsinMicOid(), RightUsingUtil.getIsinMicOid(spIn.getAsString("BEDELSIZ_ISIN"), spIn.getAsString("RU_MIC")))
									|| ruwopTemettu.getRuRatio().compareTo(spIn.get("BEDELSIZ_RATIO").toBigDecimal()) != 0
									|| (ruwopTemettu.getTemettuRuRatio() != null
											&& ruwopTemettu.getTemettuRuRatio().compareTo(spIn.get("BEDELSIZ_TEMETTU_RATIO").toBigDecimal()) != 0)
									|| (ruwopTemettu.getOtherRuRatio() != null
											&& ruwopTemettu.getOtherRuRatio().compareTo(spIn.get("BEDELSIZ_OTHER_RATIO").toBigDecimal()) != 0))
								throw new KSPException(T093_errorCode,
										"Tüm hak kullanım bilgileri içerisinde (bedelli, bedelsiz, temettü, sermaye azaltımı), bedelli kullanım işlemine ait son kullanım tarihi, son kullanım saati, verilecek ISIN dışındaki sahalar güncellenmemiş olmalıdır.");

							if (null != ruwopTemettu.getCouponNo() && !ruwopTemettu.getCouponNo().equals(spIn.getAsString("BEDELSIZ_COUPON_NO")))
								throw new KSPException(T093_errorCode,
										"Tüm hak kullanım bilgileri içerisinde (bedelli, bedelsiz, temettü, sermaye azaltımı), bedelli kullanım işlemine ait son kullanım tarihi, son kullanım saati, verilecek ISIN dışındaki sahalar güncellenmemiş olmalıdır.");
						}
					}
				}
				else {
					if (spIn.existsKey("CALLER_PAGE") && spIn.getAsString("CALLER_PAGE").toString().equals("HK14Y") && bedelsiz
							&& !bedelsizIckaynaktan) {
						throw new KSPException(ErrorConstants.HK60_errorCode, "HK60");
					}
				}

				if (errorHK60) {
					throw new KSPException(ErrorConstants.HK60_errorCode, "HK60");
				}

				Query rucdQuery = session.createQuery("select rucd from RuInfoCapDecrease rucd where rucd.ruRefOid=:ruRefOid");
				rucdQuery.setParameter("ruRefOid", ruInfo.getObjid());
				list = rucdQuery.list();
				if (list.size() > 0) {
					rucd = (RuInfoCapDecrease) list.get(0);
					if (!sermayeAzlt) {
						rucd.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(rucd);
						ruInfo.setHasCapDecrease(KSPConstants.HAYIR);
						session.update(ruInfo);
						isSermayeAzaltDeleted = true;
					}
					else {
						/**
						 * Güncel tarih >= kayıt tarihi ise değiştirilemeyecek alanların kontrolü yapılır.
						 */
						if (!MKKDateTimeUtil.isBeforeDate(today, new MKKDateTime(ruInfo.getCapIncDate()))) {
							if (rucd.getCapDecAmount().compareTo(spIn.get("CAP_DEC_AMOUNT").toBigDecimal()) != 0
									|| rucd.getCapDecRatio().compareTo(spIn.get("CAP_DEC_RATIO").toBigDecimal()) != 0)
								throw new KSPException(T093_errorCode,
										"Tüm hak kullanım bilgileri içerisinde (bedelli, bedelsiz, temettü, sermaye azaltımı), bedelli kullanım işlemine ait son kullanım tarihi, son kullanım saati, verilecek ISIN dışındaki sahalar güncellenmemiş olmalıdır.");
						}
					}
				}
				else {
					if (spIn.existsKey("CALLER_PAGE") && spIn.getAsString("CALLER_PAGE").toString().equals("HK14Y") && sermayeAzlt)
						throw new KSPException(ErrorConstants.HK60_errorCode, "HK60");
				}

				Query dividQuery = session.createQuery("select rudiv from RuInfoDivident rudiv where rudiv.ruRefOid=:ruRefOid");
				dividQuery.setParameter("ruRefOid", ruInfo.getObjid());
				list = dividQuery.list();
				if (list.size() > 0) {
					rudiv = (RuInfoDivident) list.get(0);
					if (!temettu) {
						rudiv.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(rudiv);
						ruInfo.setHasInfoDivident(KSPConstants.HAYIR);
						session.update(ruInfo);
						isTemettuDeleted = true;
					}
					else {
						/**
						 * Güncel tarih >= kayıt tarihi ise değiştirilemeyecek alanların kontrolü yapılır.
						 */
						if (!MKKDateTimeUtil.isBeforeDate(today, new MKKDateTime(ruInfo.getCapIncDate()))) // Güncel tarih >= kayıt tarihi ise
						{
							if (rudiv.getDividentBrutRatio().compareTo(spIn.get("DIVIDENT_BRUT_RATIO").toBigDecimal()) != 0
									|| rudiv.getDividentRatio().compareTo(spIn.get("DIVIDENT_RATIO").toBigDecimal()) != 0)
								throw new KSPException(T093_errorCode,
										"Tüm hak kullanım bilgileri içerisinde (bedelli, bedelsiz, temettü, sermaye azaltımı), bedelli kullanım işlemine ait son kullanım tarihi, son kullanım saati, verilecek ISIN dışındaki sahalar güncellenmemiş olmalıdır.");

							if (null != rudiv.getCouponNo() && !rudiv.getCouponNo().equals(spIn.getAsString("TEMETTU_COUPON_NO")))
								throw new KSPException(T093_errorCode,
										"Tüm hak kullanım bilgileri içerisinde (bedelli, bedelsiz, temettü, sermaye azaltımı), bedelli kullanım işlemine ait son kullanım tarihi, son kullanım saati, verilecek ISIN dışındaki sahalar güncellenmemiş olmalıdır.");
						}
					}
				}
				else {
					if (spIn.existsKey("CALLER_PAGE") && spIn.getAsString("CALLER_PAGE").toString().equals("HK14Y") && temettu)
						throw new KSPException(ErrorConstants.HK60_errorCode, "HK60");
				}

				/**
				 * Kayıt tarihine ilişkin İşlem tarihi bulunur. Ekrandan girilen değer farklı ise hata verilir.
				 */
				String expectedTransDate = SettlementCalendarUtil.getSettlementDate(ruDate, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
				if (!ortakliktanCikarma && (null == expectedTransDate || !expectedTransDate.equals(transactionDate)))
					throw new KSPException(ErrorConstants.T106_errorCode, "T105");

				if (!ruInfo.getTransDate().equals(transactionDate) && !KSPConstants.MKK_KULLANICISI.equals(userType))
					throw new KSPException(ErrorConstants.HK84_errorCode, "HK84");

				if (bedelli && !isBedelliDeleted) {
					if (spIn.existsKey("BEDELLI_NEV")) {
						String nev = spIn.getAsString("BEDELLI_NEV").trim();
						if (null != nev) {
							if (nev.equals("N")) {
								ruInfo.setNewNomineeBearer(RightUsingConstants.NAMA);
							}
							else if (nev.equals("H")) {
								ruInfo.setNewNomineeBearer(RightUsingConstants.HAMILINE);
							}
							else {
								ruInfo.setNewNomineeBearer(null);
							}
							session.update(ruInfo);
						}
					}
				}
				if ((bedelsizIckaynaktan && !isBedelsizIckaynakDeleted) || (bedelsizTemettu && isBedelsizTemettuDeleted)) {
					if (spIn.existsKey("BEDELSIZ_NEV")) {
						String nev = spIn.getAsString("BEDELSIZ_NEV").trim();
						if (null != nev) {
							if (nev.equals("N")) {
								ruInfo.setNewNomineeBearer(RightUsingConstants.NAMA);
							}
							else if (nev.equals("H")) {
								ruInfo.setNewNomineeBearer(RightUsingConstants.HAMILINE);
							}
							else {
								ruInfo.setNewNomineeBearer(null);
							}
							session.save(ruInfo);
						}
					}
				}

				ruInfo.setOpStat(RightUsingConstants.GIRIS);
				ruInfo.setAddDefOid(ruAddDefOid);
				ruInfo.setCapIncDate(ruDate);
				ruInfo.setIsinMicOid(RightUsingUtil.getIsinMicOid(ruIsinCode, ruMicCode));

				String mbrOid = null;
				SP mbrOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(ruMbrId, "", "");
				if (mbrOidSP.existsKey("MBR_OID"))
					mbrOid = mbrOidSP.getAsString("MBR_OID");
				ruInfo.setMbrIdOid(mbrOid);

				ruInfo.setMsgIdOid(msgIdOid);
				ruInfo.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				ruInfo.setTransDate(transactionDate);
				ruInfo.setMahsup(mahsup);
				session.update(ruInfo);
				spIn.put("NEW_REF_NO", ruInfo.getRefNo());

				if (bedelli && !isBedelliDeleted) {
					RuInfoWithPrice ruwpOld = null;
					if (ruwp == null)
						ruwp = new RuInfoWithPrice();
					else
						ruwpOld = (RuInfoWithPrice) ruwp.clone();
					RightUsingUtil.saveBedelli(ruwp, spIn);
					ruwp.setRuRefOid(ruInfo.getObjid());
					session.saveOrUpdate(ruwp);
					ruInfo.setHasInfoWp(KSPConstants.EVET);
					session.update(ruInfo);

					if (ruwpOld != null)
						RightUsingUtil.secRuInfoLogger(ruwpOld, ruwp, ruwp.getClass().getName(), ruwp.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);
				}

				BigDecimal otherRuRatio = spIn.get("BEDELSIZ_OTHER_RATIO").toBigDecimal();
				BigDecimal temettuRuRatio = spIn.get("BEDELSIZ_TEMETTU_RATIO").toBigDecimal();

				boolean bedelsizIcKaynakExist = otherRuRatio != null && otherRuRatio.compareTo(BigDecimal.ZERO) != 0;
				boolean bedelsizTemettuExist = temettuRuRatio != null && temettuRuRatio.compareTo(BigDecimal.ZERO) != 0;

				if (bedelsizIckaynaktan && !isBedelsizIckaynakDeleted) {

					RuInfoWOPrice ruwopOld = null;
					if (ruwopIckaynaktan == null)
						ruwopIckaynaktan = new RuInfoWOPrice();
					else
						ruwopOld = (RuInfoWOPrice) ruwopIckaynaktan.clone();

					RuInfoWOPrice ruInfoWOPrice = (RuInfoWOPrice) ruwopIckaynaktan.clone();

					ruwopIckaynaktan.setRuRefOid(ruInfo.getObjid());

					if (CacheUtil.getGeneralParamByKeyCode("SEC_RU_ACTIVITY_FLAG", "N").getKeyValue().equals("Y")) {

						if (bedelsizIckaynaktan) {

							if (bedelsizIcKaynakExist) {
								RightUsingUtil.saveBedelsiz(ruwopIckaynaktan, spIn);

								ruwopIckaynaktan.setTemettuRuRatio(null);
								ruwopIckaynaktan.setRuRatio(ruwopIckaynaktan.getOtherRuRatio());
								ruInfo.setHasInfoWopII(KSPConstants.EVET);

								if (bedelsizTemettuExist)
									ruwopIckaynaktan.setIncAmount(ruwopIckaynaktan.getIncAmount().divide(new BigDecimal(2), 6, BigDecimal.ROUND_FLOOR));
							}
							else {
								ruwopIckaynaktan.setRecordStatus(KSPConstants.STATUS_DELETED);
								ruInfo.setHasInfoWopII(KSPConstants.HAYIR);
							}

							// Create new record
							if (bedelsizTemettu == false && temettuRuRatio != null && temettuRuRatio.compareTo(BigDecimal.ZERO) != 0) {
								ruInfoWOPrice.setObjid(null);
								ruInfoWOPrice.setOtherRuRatio(null);
								ruInfoWOPrice.setTemettuRuRatio(temettuRuRatio);

								RightUsingUtil.saveBedelsiz(ruInfoWOPrice, spIn);

								ruInfoWOPrice.setRuRatio(temettuRuRatio);

								if (bedelsizIcKaynakExist)
									ruInfoWOPrice.setIncAmount(ruInfoWOPrice.getIncAmount().divide(new BigDecimal(2), 6, BigDecimal.ROUND_FLOOR));

								session.save(ruInfoWOPrice);

								ruInfo.setHasInfoWop(KSPConstants.EVET);
								session.update(ruInfo);
							}
						}
					}

					session.saveOrUpdate(ruwopIckaynaktan);
					session.update(ruInfo);

					if (ruwopOld != null)
						RightUsingUtil.secRuInfoLogger(ruwopOld, ruwopIckaynaktan, ruwopIckaynaktan.getClass().getName(), ruwopIckaynaktan.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);

				}

				if (bedelsizTemettu && !isBedelsizTemettuDeleted) {
					RuInfoWOPrice ruwopOld = null;
					if (ruwopTemettu == null)
						ruwopTemettu = new RuInfoWOPrice();
					else
						ruwopOld = (RuInfoWOPrice) ruwopTemettu.clone();

					RuInfoWOPrice ruInfoWOPrice = (RuInfoWOPrice) ruwopTemettu.clone();
					ruwopTemettu.setRuRefOid(ruInfo.getObjid());

					if (CacheUtil.getGeneralParamByKeyCode("SEC_RU_ACTIVITY_FLAG", "N").getKeyValue().equals("Y")) {

						if (bedelsizTemettu) {

							if (bedelsizTemettuExist) {
								RightUsingUtil.saveBedelsiz(ruwopTemettu, spIn);

								ruwopTemettu.setOtherRuRatio(null);
								ruwopTemettu.setRuRatio(ruwopTemettu.getTemettuRuRatio());
								ruInfo.setHasInfoWop(KSPConstants.EVET);

								if (bedelsizIcKaynakExist)
									ruwopTemettu.setIncAmount(ruwopTemettu.getIncAmount().divide(new BigDecimal(2), 6, BigDecimal.ROUND_FLOOR));
							}
							else {
								ruwopTemettu.setRecordStatus(KSPConstants.STATUS_DELETED);
								ruInfo.setHasInfoWop(KSPConstants.HAYIR);
							}

							if (bedelsizIckaynaktan == false && otherRuRatio != null && otherRuRatio.compareTo(BigDecimal.ZERO) != 0) {
								ruInfoWOPrice.setObjid(null);
								ruInfoWOPrice.setTemettuRuRatio(null);
								ruInfoWOPrice.setOtherRuRatio(otherRuRatio);

								RightUsingUtil.saveBedelsiz(ruInfoWOPrice, spIn);

								ruInfoWOPrice.setRuRatio(otherRuRatio);

								if (bedelsizTemettuExist)
									ruInfoWOPrice.setIncAmount(ruInfoWOPrice.getIncAmount().divide(new BigDecimal(2), 6, BigDecimal.ROUND_FLOOR));

								session.save(ruInfoWOPrice);

								ruInfo.setHasInfoWopII(KSPConstants.EVET);
								session.update(ruInfo);
							}
						}
					}

					session.saveOrUpdate(ruwopTemettu);
					session.update(ruInfo);

					if (ruwopOld != null)
						RightUsingUtil.secRuInfoLogger(ruwopOld, ruwopTemettu, ruwopTemettu.getClass().getName(), ruwopTemettu.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);

					session.flush();

					String ruMbrOid = null;
					SP ruMbrOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("RU_MBR_ID"), "", "");
					if (ruMbrOidSP.existsKey("MBR_OID"))
						ruMbrOid = ruMbrOidSP.getAsString("MBR_OID");

					RightUsingUtil.calculateWopdProfitForPeriod(ruMbrOid, spIn.get("BEDELSIZ_DETAY_DONEM_KAR").toBigDecimal());
				}

				if (sermayeAzlt && !isSermayeAzaltDeleted) {

					RuInfoCapDecrease rucdOld = null;

					if (rucd == null)
						rucd = new RuInfoCapDecrease();
					else
						rucdOld = (RuInfoCapDecrease) rucd.clone();
					RightUsingUtil.saveCapDecrease(rucd, spIn);
					rucd.setRuRefOid(ruInfo.getObjid());
					session.saveOrUpdate(rucd);
					ruInfo.setHasCapDecrease(KSPConstants.EVET);
					session.update(ruInfo);

					if (rucdOld != null)
						RightUsingUtil.secRuInfoLogger(rucdOld, rucd, rucd.getClass().getName(), rucd.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);
				}

				if (temettu && !isTemettuDeleted) {

					RuInfoDivident rudivOld = null;

					if (rudiv == null)
						rudiv = new RuInfoDivident();
					else
						rudivOld = (RuInfoDivident) rudiv.clone();

					RightUsingUtil.saveDivident(rudiv, spIn, ruInfo.getIsinMicOid());
					rudiv.setRuRefOid(ruInfo.getObjid());
					session.saveOrUpdate(rudiv);
					ruInfo.setHasInfoDivident(KSPConstants.EVET);
					session.update(ruInfo);

					if (rudivOld != null)
						RightUsingUtil.secRuInfoLogger(rudivOld, rudiv, rudiv.getClass().getName(), rudiv.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);
				}

				if (ortakliktanCikarma) {

					SecRuSqueezeOut squeezeOutOld = null;

					Query squeezeOutQuery = session.createQuery("select ruSqu from SecRuSqueezeOut ruSqu where ruSqu.ruRefOid=:ruRefOid");
					squeezeOutQuery.setParameter("ruRefOid", ruInfo.getObjid());
					list = squeezeOutQuery.list();

					if (list.size() > 0) {
						squeezeOut = (SecRuSqueezeOut) list.get(0);
						squeezeOutOld = (SecRuSqueezeOut) squeezeOut.clone();
					}
					else {
						squeezeOut = new SecRuSqueezeOut();
					}

					RightUsingUtil.saveSecRuSqueezeOut(squeezeOut, spIn, ruInfo.getIsinMicOid());
					squeezeOut.setRuRefOid(ruInfo.getObjid());
					session.saveOrUpdate(squeezeOut);
					ruInfo.setHasSqueezeOut(KSPConstants.EVET);
					session.update(ruInfo);

					if (squeezeOutOld != null)
						RightUsingUtil.secRuInfoLogger(squeezeOutOld, squeezeOut, squeezeOut.getClass().getName(), squeezeOut.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);
				}

				/*
				 * Kıymetin imtiyazlısı var mı kontrolü yapılır. Eğer varsa uyarı mesajı gösterilir.
				 */
				SP chsecCodeSp = new SP();
				chsecCodeSp.setServiceName(MksServiceEnum.SECURITIES_PRIVILEGE_CHSECCODE_DEFINED);
				chsecCodeSp.put("ISIN_MIC_OID", ruInfo.getIsinMicOid());
				SP spOut = ServiceExecuter.execute(chsecCodeSp);
				spIn.put("EXIST", spOut.getAsString("EXIST"));

				session.flush();

				RightUsingUtil.secRuInfoLogger(ruInfoOld, ruInfo, ruInfo.getClass().getName(), ruInfo.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);

				if (ruInfoOld.getOpStat().equals(KSPConstants.OP_STAT_ONAY)) {
					KAPHKNotifUtils.makeNotificationForUser(spIn, ruInfo, RightUsingConstants.KAP4_NOTIF_PURPOSE_KAP_GUNCELLEME_UYE);
				}

				RightUsingUtil.makeNotification(refNo, RightUsingConstants.PURPOSE_UPDATE_RU_INFO_ENTRY, spIn.getAsString("MESSAGE_OID"),
						spIn.get("ORDER_INDEX").toInteger(), spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("MESSAGE_ID"), "HK14logNoteUpdate",
						spIn.existsKey("NEW_TX"), "", null);

			}
			else
				throw new KSPException(ErrorConstants.TM138_errorCode, "Girdiğiniz referans numarasına ait hak kullanım tanımı bulunmamaktadır");

			/**
			 * Onay yetkisi varsa onaya gönderilir.
			 */
			try {
				privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_APPROVE_RU_INFO_ENTRY);
				RightUsingUtil.askForPrivilage(privilage);
				SP spApprove = new SP();
				spApprove.putAll(spIn);
				spApprove.setServiceName(MksServiceEnum.MKK_HK_14Y_PROCESS_ORDER_APPROVE);
				spApprove.put("PURPOSE", RightUsingConstants.PURPOSE_APPROVE_RU_INFO_ENTRY);
				spApprove.remove("MSG_FUNCTION_OID");
				ServiceExecuter.execute(spApprove);
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, "MESSAGE_OID : " + spIn.getAsString("MESSAGE_OID") + "HK14 güncelleme otomatik onay isleminde hata alindi: ", e);
			}

		}
		catch (Exception e) {
			if (spIn.existsKey("NEW_TX"))
				RightUsingUtil.makeNotification(spIn, new KSPException(e).getCode(),
						spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"), spIn.getAsString("SENDER_MEMBER"),
						spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK14logNoteUpdate", true);
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spIn;
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_14Y_PROCESS_ORDER_APPROVE <br>
	 * <b>Amac: </b>Hak Kullanım onay işlemlerini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK14 Onay <br>
	 * <b>Input: </b>-<!--REF_NO--> <br>
	 * <b>Output:</b>-<!--
	 * <ul>
	 * <li>MEMBER_ID, ACC_NO, CH_MBR_CODE,
	 * </ul>
	 * -->
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_14Y_PROCESS_ORDER_APPROVE)
	public SP processOrder_APPROVE_RU_INFO_ENTRY(SP spIn) throws KSPException {
		String refNo = spIn.getAsString("REF_NO");
		Session session = null;
		Iterator it = null;

		try {
			// Yetki kontrolü yapılır.
			SP privilage = new SP();

			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_APPROVE_RU_INFO_ENTRY);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));

			RightUsingUtil.askForPrivilage(privilage);

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.refNo=:refNo");
			query.setParameter("refNo", refNo);
			it = query.iterate();
			if (it.hasNext()) {
				RightUsingInfo ruInfo = (RightUsingInfo) it.next();

				RightUsingInfo ruInfoOld = (RightUsingInfo) ruInfo.clone();

				// İşlem yapılan üyede mesaj işlevi bazında yetkisi yoksa MY04
				// Hatası
				SP newPrivilage = new SP();
				newPrivilage.put("USER_CODE", spIn.getAsString("SENDER"));
				newPrivilage.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
				newPrivilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_APPROVE_RU_INFO_ENTRY);

				String mbrId = null;
				SP mbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid().toString(), "");
				if (mbrIdSP.existsKey("MBR_ID"))
					mbrId = mbrIdSP.getAsString("MBR_ID");
				newPrivilage.put("MBR_ID", mbrId);

				RightUsingUtil.askForPrivilage(newPrivilage);

				/**
				 * Hak kullanım kontrolleri için gereken bilgiler hazırlanır.
				 */
				SP controlSP = new SP();
				controlSP.putAll(spIn);
				controlSP.put("RU_DATE", ruInfo.getCapIncDate());
				controlSP.put("TRANSACTION_DATE", ruInfo.getTransDate());
				controlSP.put("BEDELLI_RUCHAN_ISIN", "");
				controlSP.put("BEDELLI_ISIN", "");
				controlSP.put("BEDELSIZ_ISIN", "");
				controlSP.put("RU_MIC", RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid().toString()).getAsString("MIC"));
				controlSP.put("RU_ISIN", RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid().toString()).getAsString("ISIN"));

				String memberId = null;
				SP memberIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid().toString(), "");
				if (memberIdSP.existsKey("MBR_ID"))
					memberId = memberIdSP.getAsString("MBR_ID");
				controlSP.put("RU_MBR_ID", memberId);

				controlSP.put("RU_ADD_DEF", RightUsingUtil.getAddDefCode(ruInfo.getAddDefOid()));
				List list = null;

				if (controlSP.get("IS_BEDELLI").toBoolean()) {
					Query ruwpQuery = session.createQuery("select ruiwp from RuInfoWithPrice ruiwp where ruiwp.ruRefOid=:ruRefOid");
					ruwpQuery.setParameter("ruRefOid", ruInfo.getObjid());
					list = ruwpQuery.list();
					if (list.size() > 0) {
						RuInfoWithPrice ruwp = (RuInfoWithPrice) list.get(0);
						controlSP.put("BEDELLI_COUPON_NO", ruwp.getCouponNo() != null ? ruwp.getCouponNo().toString() : "");
						controlSP.put("BEDELLI_INC_AMOUNT", ruwp.getIncAmount().toString());
						controlSP.put("BEDELLI_LAST_DATE", ruwp.getRuLastDate());
						controlSP.put("BEDELLI_LAST_TIME", ruwp.getRuLastTime());
						controlSP.put("BEDELLI_PRICE", ruwp.getRuPrice().toString());
						controlSP.put("BEDELLI_RATIO", ruwp.getRuRatio().toString());
						controlSP.put("BEDELLI_ISIN",
								StringUtils.isNotBlank(ruwp.getRuIsinMicOid()) ? RightUsingUtil.getIsinMicFromOid(ruwp.getRuIsinMicOid()).getAsString("ISIN") : "");
						controlSP.put("BEDELLI_RUCHAN_ISIN",
								StringUtils.isNotBlank(ruwp.getRuRuchanIsinMicOid()) ? RightUsingUtil.getIsinMicFromOid(ruwp.getRuRuchanIsinMicOid()).getAsString("ISIN") : "");
						controlSP.put("BEDELLI_BANK_CODE", RightUsingUtil.call_GET_BANK("", ruwp.getBankCodeOid()).getAsString("BANK_CODE"));
						controlSP.put("BEDELLI_BANK_BRANCH", RightUsingUtil.getBranch(ruwp.getBankBranchOid()).getAsString("BANK_BRANCH_CODE"));
						controlSP.put("BEDELLI_BANK_ACC_NO", ruwp.getBankAccNo());
					}
				}

				if (controlSP.get("IS_BEDELSIZ").toBoolean()) {
					Query ruwopQuery = session.createQuery("select ruwop from RuInfoWOPrice ruwop where ruwop.ruRefOid=:ruRefOid");
					ruwopQuery.setParameter("ruRefOid", ruInfo.getObjid());
					list = ruwopQuery.list();
					if (list.size() > 0) {
						BigDecimal incAmount = BigDecimal.ZERO;
						BigDecimal ruRation = BigDecimal.ZERO;
						RuInfoWOPrice ruwop;
						for (int i = 0; i < list.size(); i++) {
							ruwop = (RuInfoWOPrice) list.get(i);
							incAmount = incAmount.add(ruwop.getIncAmount());
							ruRation = ruRation.add(ruwop.getRuRatio());
							if (i == 0) {
								controlSP.put("BEDELSIZ_COUPON_NO", ruwop.getCouponNo() != null ? ruwop.getCouponNo().toString() : "");
								controlSP.put("BEDELSIZ_TEMETTU_RATIO", ruwop.getTemettuRuRatio() != null ? ruwop.getTemettuRuRatio().toString() : "0");
								controlSP.put("BEDELSIZ_OTHER_RATIO", ruwop.getOtherRuRatio() != null ? ruwop.getOtherRuRatio().toString() : "0");
								controlSP.put("BEDELSIZ_ISIN", StringUtils.isNotBlank(ruwop.getRuIsinMicOid()) ? RightUsingUtil.getIsinMicFromOid(ruwop.getRuIsinMicOid()).getAsString("ISIN") : "");
							}
						}

						controlSP.put("BEDELSIZ_INC_AMOUNT", incAmount);
						controlSP.put("BEDELSIZ_RATIO", ruRation);
					}
				}

				if (controlSP.get("IS_TEMETTU").toBoolean()) {
					Query dividQuery = session.createQuery("select rudiv from RuInfoDivident rudiv where rudiv.ruRefOid=:ruRefOid");
					dividQuery.setParameter("ruRefOid", ruInfo.getObjid());
					list = dividQuery.list();
					if (list.size() > 0) {
						RuInfoDivident rudiv = (RuInfoDivident) list.get(0);
						controlSP.put("DIVIDENT_RATIO", rudiv.getDividentRatio().toString());
						controlSP.put("DIVIDENT_BRUT_RATIO", rudiv.getDividentBrutRatio().toString());
						controlSP.put("TEMETTU_COUPON_NO", rudiv.getCouponNo() != null ? rudiv.getCouponNo().toString() : "");
					}
				}
				RightUsingUtil.controlRightUsingEntry(controlSP, RightUsingConstants.PURPOSE_APPROVE_RU_INFO_ENTRY);

				if (!ruInfo.getOpStat().equals(RightUsingConstants.GIRIS))
					throw new KSPException(ErrorConstants.TM139_errorCode, refNo + " referans numaralı kaydın durum kodu GR olmalıdır");

				// Onay icin tarih kontrolu Hak Kullanim Kontrolundeki tarih
				// kontrolu ile ayni olacak.
				String kayitTarihi = spIn.getAsString("RU_DATE");
				String islemTarihi = spIn.getAsString("TRANSACTION_DATE");

				/**
				 * Kayıt tarihine ilişkin İşlem tarihi bulunur. Ekrandan girilen değer farklı ise hata verilir.
				 */
				String expectedTransDate = SettlementCalendarUtil.getSettlementDate(kayitTarihi, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
				if (!controlSP.get("IS_ORTAKLIKTAN_CIKARMA").toBoolean() && (null == expectedTransDate || !expectedTransDate.equals(islemTarihi)))
					throw new KSPException(ErrorConstants.T106_errorCode, "T105");

				/**
				 * ISIN kodu için aynı kayıt tarihli GR,GO,KG vaya ON durumunda kayıt varsa hata verilir.
				 */

				query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.isinMicOid=:isinMicOid " +
						"and (ruInfo.opStat=:opStat1 or ruInfo.opStat=:opStat2 or ruInfo.opStat=:opStat3 or  ruInfo.opStat=:opStat4) " +
						"and ruInfo.capIncDate=to_date(:capIncDate , 'YYYYMMDD') " +
						"and ruInfo.refNo !=:refNo");
				query.setParameter("isinMicOid", ruInfo.getIsinMicOid());
				query.setParameter("opStat1", RightUsingConstants.GIRIS);
				query.setParameter("opStat2", RightUsingConstants.GIRIS_ONAY);
				query.setParameter("opStat3", RightUsingConstants.KABUL_GIRIS);
				query.setParameter("opStat4", RightUsingConstants.ONAY);
				query.setParameter("capIncDate", ruInfo.getCapIncDate());
				query.setParameter("refNo", ruInfo.getRefNo());
				it = query.iterate();
				if (it.hasNext()) {

					RightUsingInfo existedRuInfo = (RightUsingInfo) it.next();

					if (CacheUtil.getGeneralParamByKeyCode("SEC_RU_ACTIVITY_FLAG", "N").getKeyValue().equals("Y")) {

						if ((ruInfo.hasInfoWp() && existedRuInfo.hasInfoWp()) ||
								(ruInfo.hasCapDecrease() && existedRuInfo.hasCapDecrease()) ||
								(ruInfo.hasInfoDivident() && existedRuInfo.hasInfoDivident()) ||
								(ruInfo.hasInfoWop() && existedRuInfo.hasInfoWop()
										&& (new BigDecimal("0").compareTo(spIn.get("BEDELSIZ_TEMETTU_RATIO").toBigDecimal()) != 0))
								||
								(ruInfo.hasInfoWopII() && existedRuInfo.hasInfoWopII()
										&& (new BigDecimal("0").compareTo(spIn.get("BEDELSIZ_OTHER_RATIO").toBigDecimal()) != 0)))

							throw new KSPException(ErrorConstants.HK59_errorCode,
									"Sistemde aynı ISIN kodu ve aynı hak kullanım kayıt tarihinde tanımlanmış kayıt olmamalıdır.");
					}
					else
						throw new KSPException(ErrorConstants.HK59_errorCode,
								"Sistemde aynı ISIN kodu ve aynı hak kullanım kayıt tarihinde tanımlanmış kayıt olmamalıdır.");
				}

				/**
				 * SEC_RU_INFOS tablosunda değişiklik yapılmadan önce kayıt kilitlenir.
				 */
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(ruInfo);
					session.refresh(ruInfo);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
				}

				ruInfo.setOpStat(RightUsingConstants.GIRIS_ONAY);
				ruInfo.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				session.update(ruInfo);

				RightUsingUtil.secRuInfoLogger(ruInfoOld, ruInfo, ruInfo.getClass().getName(), ruInfo.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);

				/**
				 * Kıymetin imtiyazlısı var mı kontrolü yapılır.Eğer varsa uyarı mesajı gösterilir.
				 */
				SP chsecCodeSp = new SP();
				chsecCodeSp.setServiceName(MksServiceEnum.SECURITIES_PRIVILEGE_CHSECCODE_DEFINED);
				chsecCodeSp.put("ISIN_MIC_OID", ruInfo.getIsinMicOid());
				SP spOut = ServiceExecuter.execute(chsecCodeSp);
				spIn.put("EXIST", spOut.getAsString("EXIST"));

				session.flush();

				spIn.put("REFNO", ruInfo.getRefNo());
				KAPHKNotifUtils.makeHKNotification(ruInfo, spIn.getAsString("PURPOSE"), spIn.getAsString("MESSAGE_OID"),
						spIn.get("ORDER_INDEX").toInteger(), spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("MESSAGE_ID"), "HK14logNoteUpdate",
						spIn.existsKey("NEW_TX"), "", null);
			}
			else
				throw new KSPException(ErrorConstants.TM138_errorCode, "Girdiğiniz referans numarasına ait hak kullanım tanımı bulunmamaktadır");

		}
		catch (Exception e) {
			if (spIn.existsKey("NEW_TX"))
				RightUsingUtil.makeNotification(spIn, new KSPException(e).getCode(),
						spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK14logNoteApprove", true);
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}

		return spIn;
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_14Y_PROCESS_ORDER_CANCEL <br>
	 * <b>Amac: </b>Hak Kullanım iptal işlemlerini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK14 iptal <br>
	 * <b>Input: </b>-<!--REF_NO--> <br>
	 * <b>Output:</b>-<!--
	 * <ul>
	 * <li>MEMBER_ID, ACC_NO, CH_MBR_CODE,
	 * </ul>
	 * -->
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_14Y_PROCESS_ORDER_CANCEL)
	public SP processOrder_CANCEL_RU_INFO_ENTRY(SP spIn) throws KSPException {

		String refNo = spIn.getAsString("REF_NO");
		Session session = null;
		Iterator it = null;
		try {
			/**
			 * Yetki kontrolü yapılır
			 */
			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_CANCEL_RU_INFO_ENTRY);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			RightUsingUtil.askForPrivilage(privilage);

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.refNo=:refNo");
			query.setParameter("refNo", refNo);
			it = query.iterate();
			if (it.hasNext()) {
				RightUsingInfo ruInfo = (RightUsingInfo) it.next();
				RightUsingInfo ruInfoOld = (RightUsingInfo) ruInfo.clone();

				// İşlem yapılan üyede mesaj işlevi bazında yetkisi yoksa MY04
				// Hatası
				SP newPrivilage = new SP();
				newPrivilage.put("USER_CODE", spIn.getAsString("SENDER"));
				newPrivilage.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
				newPrivilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_CANCEL_RU_INFO_ENTRY);

				String memberId = null;
				SP memberIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid().toString(), "");
				if (memberIdSP.existsKey("MBR_ID"))
					memberId = memberIdSP.getAsString("MBR_ID");
				newPrivilage.put("MBR_ID", memberId);

				RightUsingUtil.askForPrivilage(newPrivilage);

				if (!ruInfo.getOpStat().equals(RightUsingConstants.GIRIS) && !ruInfo.getOpStat().equals(RightUsingConstants.KABUL_RED)
						&& !ruInfo.getOpStat().equals(RightUsingConstants.GIRIS_ONAY))
					throw new KSPException(ErrorConstants.HK85_errorCode, "HK85");

				if (!ruInfo.getOpStat().equals(RightUsingConstants.GIRIS) && !ruInfo.getOpStat().equals(RightUsingConstants.KABUL_RED)) {
					MKKDateTime today = new MKKDateTime(true);
					if (today.toString().compareTo(ruInfo.getCapIncDate().toString()) > 0)
						throw new KSPException(ErrorConstants.T066_errorCode, "Güncel Tarih Hak Kullanım Tarihinden küçük olmalıdır");
				}

				ruInfo.setOpStat(RightUsingConstants.IPTAL);
				session.update(ruInfo);
				session.flush();

				String purpose = spIn.getAsString("PURPOSE");
				spIn.put("REFNO", ruInfo.getRefNo());

				if (ruInfoOld.getOpStat().equals("KR"))
					RightUsingUtil.createSwiftNotif(ruInfo);

				RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), purpose, KSPConstants.HAK_KULLANIM, "HK14logNoteCancel", true);

				if (ruInfoOld.getOpStat().equals("KR")) {
					KAPHKNotifUtils.makeEmailNotificationToAk(spIn, ruInfoOld, RightUsingConstants.PURPOSE_PROCESS_CANCEL_EMAIL_BILDIRIM);
				}

				RightUsingUtil.secRuInfoLogger(ruInfoOld, ruInfo, ruInfo.getClass().getName(), ruInfo.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);

				if (ruInfoOld.getOpStat().equals(KSPConstants.OP_STAT_ONAY)) {
					KAPHKNotifUtils.makeNotificationForUser(spIn, ruInfo, RightUsingConstants.KAP4_NOTIF_PURPOSE_KAP_IPTAL_UYE);
				}

			}
			else
				throw new KSPException(ErrorConstants.TM138_errorCode, "Girdiğiniz referans numarasına ait hak kullanım tanımı bulunmamaktadır");

		}
		catch (Exception e) {
			if (spIn.existsKey("NEW_TX"))
				RightUsingUtil.makeNotification(spIn, new KSPException(e).getCode(), spIn.getAsString("ORDER_INDEX"),
						spIn.getAsString("MESSAGE_OID"), spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK14logNoteCancel", true);
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spIn;
	}

	public static void newRuValidator(SP spIn) throws KSPException, CSException {
		/**
		 * Spectte yer almayan fakat kodun daha önceki versiyonunda yer alan kontroller
		 */
		if (!spIn.existsKey("IS_BEDELLI") && !spIn.existsKey("IS_BEDELSIZ") && !spIn.existsKey("IS_TEMETTU") && !spIn.existsKey("IS_SERMAYE_AZALTIM")
				&& !spIn.existsKey("IS_ORTAKLIKTAN_CIKARMA"))
			throw new KSPException(HK03_errorCode, "Yapılacak işlem türü seçilmelidir");
		if (!spIn.get("IS_BEDELLI").toBoolean() && !spIn.get("IS_BEDELSIZ").toBoolean() && !spIn.get("IS_TEMETTU").toBoolean()
				&& !spIn.get("IS_SERMAYE_AZALTIM").toBoolean() && !spIn.get("IS_ORTAKLIKTAN_CIKARMA").toBoolean())
			throw new KSPException(HK03_errorCode, "Yapılacak işlem türü seçilmelidir");
		if (spIn.get("IS_BEDELLI").toBoolean()) {
			if (spIn.getAsString("BEDELLI_RATIO").equals("") || spIn.get("BEDELLI_RATIO").toBigDecimal().compareTo(new BigDecimal(0)) < 1)
				throw new KSPException(HK05_errorCode, "Bedelli arttırım oranı girilmelidir");

			if (spIn.getAsString("BEDELLI_INC_AMOUNT").equals("") || spIn.get("BEDELLI_INC_AMOUNT").toBigDecimal().compareTo(new BigDecimal(0)) < 1)
				throw new KSPException(HK06_errorCode, "Bedelli arttırım miktarı girilmelidir");

			if (spIn.getAsString("BEDELLI_LAST_DATE").equals(""))
				throw new KSPException(HK07_errorCode, "Bedelli arttırım son kullanım tarihi girilmelidir");

			if (spIn.getAsString("BEDELLI_LAST_TIME").equals(""))
				throw new KSPException(HK08_errorCode, "Bedelli arttırım son kullanım saati girilmelidir");

			if (spIn.getAsString("BEDELLI_PRICE").equals("") || spIn.get("BEDELLI_PRICE").toBigDecimal().compareTo(new BigDecimal(0)) < 1)
				throw new KSPException(HK09_errorCode, "Bedelli arttırım kullanım bedeli girilmelidir");

			if (!spIn.existsKey("BEDELLI_RUCHAN_ISIN") || spIn.getAsString("BEDELLI_RUCHAN_ISIN").equals(""))
				throw new KSPException(HK10_errorCode, "Rüçhan ISIN girilmelidir");

			if (!spIn.existsKey("BEDELLI_ISIN") || spIn.getAsString("BEDELLI_ISIN").equals(""))
				throw new KSPException(HK11_errorCode, "Bedelli arttırım sonucunda verilecek ISIN girilmelidir");

		}

		if (spIn.get("IS_BEDELSIZ").toBoolean()) {
			if (!spIn.existsKey("BEDELSIZ_ISIN") || spIn.getAsString("BEDELSIZ_ISIN").equals(""))
				throw new KSPException(HK12_errorCode, "Bedelsiz arttırım sonucunda verilecek ISIN girilmelidir");

			if (spIn.getAsString("BEDELSIZ_RATIO").equals("") || spIn.get("BEDELSIZ_RATIO").toBigDecimal().compareTo(new BigDecimal(0)) < 1)
				throw new KSPException(HK13_errorCode, "Bedelsiz arttırım hak kullanım oranı girilmelidir");

			if (spIn.getAsString("BEDELSIZ_INC_AMOUNT").equals("") || spIn.get("BEDELSIZ_INC_AMOUNT").toBigDecimal().compareTo(new BigDecimal(0)) < 1)
				throw new KSPException(HK14_errorCode, "Bedelsiz arttırım miktarı girilmelidir");

		}
		/**
		 * Sermaye azaltim kontrolleri yapilir.
		 */
		if (spIn.get("IS_SERMAYE_AZALTIM").toBoolean()) {
			if (spIn.getAsString("CAP_DEC_RATIO").equals("") || spIn.get("CAP_DEC_RATIO").toBigDecimal().compareTo(new BigDecimal(0)) < 1)
				throw new KSPException(HK15_errorCode, "Sermaye azaltım oranı girilmelidir");

			if (spIn.getAsString("CAP_DEC_AMOUNT").equals("") || spIn.get("CAP_DEC_AMOUNT").toBigDecimal().compareTo(new BigDecimal(0)) < 1)
				throw new KSPException(HK16_errorCode, "Sermaye azaltım miktarı girilmelidir");
		}
		/**
		 * Temettu hak kullanim kontrolleri yapilir.
		 */
		if (spIn.get("IS_TEMETTU").toBoolean()) {
			if (spIn.getAsString("DIVIDENT_RATIO").equals("") || spIn.get("DIVIDENT_RATIO").toBigDecimal().compareTo(new BigDecimal(0)) < 1)
				throw new KSPException(HK17_errorCode, "Net temettü oranı girilmelidir");

			if (spIn.getAsString("DIVIDENT_BRUT_RATIO").equals("") || spIn.get("DIVIDENT_BRUT_RATIO").toBigDecimal().compareTo(new BigDecimal(0)) < 1)
				throw new KSPException(HK18_errorCode, "Brüt temettü oranı girilmelidir");

			if (spIn.get("DIVIDENT_RATIO").toBigDecimal().compareTo(spIn.get("DIVIDENT_BRUT_RATIO").toBigDecimal()) > 0)
				throw new KSPException(HK21_errorCode, "Temettü Brüt Oranı, Temettü Net Oranından büyük olmalıdır");
		}

		if (spIn.get("IS_ORTAKLIKTAN_CIKARMA").toBoolean()) {
			if (spIn.get("SQU_OUT_AMOUNT").toBigDecimal().compareTo(new BigDecimal(0)) < 1)
				throw new KSPException(HK177_errorCode, "Ortaklıktan Çıkarma Azaltım Miktarı girilmelidir");

			if (spIn.get("SQU_OUT_DECREASE_RATIO").toBigDecimal().compareTo(new BigDecimal(0)) < 1)
				throw new KSPException(HK178_errorCode, "Ortaklıktan Çıkarma Azaltım Oran girilmelidir");

			if (spIn.get("SQU_OUT_NET_RATIO").toBigDecimal().compareTo(spIn.get("SQU_OUT_NET_RATIO").toBigDecimal()) > 0)
				throw new KSPException(HK179_errorCode, "Ortaklıktan Çıkarma Net Oran girilmelidir");
		}
	}

	public static void default_validator(SP spIn) throws KSPException {
	}
}