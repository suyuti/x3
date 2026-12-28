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

/*
 * Hak Kullandırım Giriş, Değişiklik, Onay, İptal işlemlerini yapan fonksiyonları içerir.
 */
@Component(name = MksComponent.RightUsing)
public class HK15Y implements ErrorConstants {

	/**
	 * <b>Amac: </b>Hak Kullanım güncelleme işlemlerini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK14 Güncelleme <br>
	 * 
	 * @return Çıktı parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_HK_15Y_PROCESS_ORDER_UPDATE)
	public SP processOrder_UPDATE_RU_INFO(SP spIn) throws KSPException {

		String refNo = spIn.getAsString("REF_NO");
		Session session = null;
		Iterator<?> it = null;
		RightUsingInfo ruInfo = null;

		try {
			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_UPDATE_RU_INFO);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			RightUsingUtil.askForPrivilage(privilage);

			newRuValidator(spIn);

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.refNo=:refNo");
			query.setParameter("refNo", refNo);
			it = query.iterate();
			if (it.hasNext()) {
				RuInfoWithPrice ruwp = null;
				RuInfoWOPrice ruwop = null;
				RuInfoCapDecrease rucd = null;
				RuInfoDivident rudiv = null;
				SecRuSqueezeOut squOut = null;
				ruInfo = (RightUsingInfo) it.next();
				RightUsingInfo ruInfoOld = (RightUsingInfo) ruInfo.clone();
				boolean bedelli = spIn.get("IS_BEDELLI").toBoolean();
				boolean bedelsiz = spIn.get("IS_BEDELSIZ").toBoolean();
				boolean temettu = spIn.get("IS_TEMETTU").toBoolean();
				boolean sermayeAzlt = spIn.get("IS_SERMAYE_AZALTIM").toBoolean();
				boolean isOrtakliktanCikarma = spIn.get("IS_ORTAKLIKTAN_CIKARMA").toBoolean();

				String userType = RightUsingUtil.getDefinedUser(spIn.getAsString("SENDER")).getAsString("USER_TYPE");
				String ruDate = spIn.getAsString("RU_DATE");
				String transactionDate = spIn.getAsString("TRANSACTION_DATE");
				String ruMbrId = spIn.getAsString("RU_MBR_ID");
				String ruIsinCode = spIn.getAsString("RU_ISIN");
				String ruMicCode = spIn.getAsString("RU_MIC");
				String ruAddDefCode = spIn.getAsString("RU_ADD_DEF").equals("") ? RightUsingConstants.RIGHT_USING_ADD_DEF : spIn.getAsString("RU_ADD_DEF");
				String ruAddDefOid = RightUsingUtil.getAddDefOid(ruAddDefCode);
				String mahsup = KSPConstants.EVET;

				boolean isBedelliDeleted = false;
				boolean isBedelsizDeleted = false;
				boolean isSermayeAzaltDeleted = false;
				boolean isTemettuDeleted = false;

				if (!spIn.get("MAHSUP_YES").toBoolean())
					mahsup = KSPConstants.HAYIR;
				String msgIdOid = spIn.getAsString("MESSAGE_OID");

				if (bedelli) {
					RightUsingUtil.controlBankAccNo(spIn.getAsString("BEDELLI_BANK_ACC_NO"));
				}

				RightUsingUtil.controlRightUsingEntry(spIn, RightUsingConstants.PURPOSE_UPDATE_RU_INFO);

				MKKDateTime today = new MKKDateTime(true);
				List<?> list = null;
				Query ruwpQuery = session.createQuery("select ruiwp from RuInfoWithPrice ruiwp where ruiwp.ruRefOid=:ruRefOid");
				ruwpQuery.setParameter("ruRefOid", ruInfo.getObjid());
				list = ruwpQuery.list();
				if (list.size() > 0) {
					ruwp = (RuInfoWithPrice) list.get(0);

					if (!bedelli) {
						ruwp.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(ruwp);
						session.flush();
						isBedelliDeleted = true;
					}
					else {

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

						if (!ruwp.getRuLastTime().equals(spIn.getAsString("BEDELLI_LAST_TIME")) && !KSPConstants.MKK_KULLANICISI.equals(userType))
							throw new KSPException(ErrorConstants.HK83_errorCode, "HK83");
					}

				}
				else {
					if (bedelli)
						throw new KSPException(ErrorConstants.HK60_errorCode, "HK60");
				}

				boolean isRuwopList = false;
				BigDecimal ruwopIncAmount = new BigDecimal("0");
				BigDecimal ruwopRatio = new BigDecimal("0");
				BigDecimal temettuRuRatio = null;
				BigDecimal otherRuRatio = null;
				String ruIsinMicOid = "";
				String couponNo = null;

				Query ruwopQuery = session.createQuery("select ruwop from RuInfoWOPrice ruwop where ruwop.ruRefOid=:ruRefOid");
				ruwopQuery.setParameter("ruRefOid", ruInfo.getObjid());
				List<RuInfoWOPrice> listBedelsiz = ruwopQuery.list();

				for (int r = 0; r < listBedelsiz.size(); r++) {
					isRuwopList = true;
					ruwop = (RuInfoWOPrice) listBedelsiz.get(r);

					if (!bedelsiz) {
						ruwop.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(ruwop);
						session.flush();
						isBedelsizDeleted = true;
					}
					else {
						ruwopIncAmount = ruwopIncAmount.add(ruwop.getIncAmount());
						ruwopRatio = ruwopRatio.add(ruwop.getRuRatio());
						couponNo = ruwop.getCouponNo();
						ruIsinMicOid = ruwop.getRuIsinMicOid();

						if (ruwop.getTemettuRuRatio() != null)
							temettuRuRatio = ruwop.getTemettuRuRatio();

						if (ruwop.getOtherRuRatio() != null)
							otherRuRatio = ruwop.getOtherRuRatio();
					}
				}

				if (isRuwopList) {

					if (bedelsiz) {

						if (!MKKDateTimeUtil.isBeforeDate(today, new MKKDateTime(spIn.getAsString("RU_DATE")))) {
							if (!StringUtils.equals(String.valueOf(ruwopIncAmount.setScale(BigDecimal.ROUND_UNNECESSARY)),
									String.valueOf(spIn.get("BEDELSIZ_INC_AMOUNT").toBigDecimal().setScale(BigDecimal.ROUND_UNNECESSARY)))
									|| (ruIsinMicOid != null && !ruIsinMicOid
											.equals(RightUsingUtil.getIsinMicOid(spIn.getAsString("BEDELSIZ_ISIN"), spIn.getAsString("RU_MIC"))))
									|| !StringUtils.equals(String.valueOf(ruwopRatio.setScale(BigDecimal.ROUND_UNNECESSARY)),
											String.valueOf(spIn.get("BEDELSIZ_RATIO").toBigDecimal().setScale(BigDecimal.ROUND_UNNECESSARY)))
									|| (temettuRuRatio != null && temettuRuRatio.compareTo(spIn.get("BEDELSIZ_TEMETTU_RATIO").toBigDecimal()) != 0)
									|| (otherRuRatio != null && otherRuRatio.compareTo(spIn.get("BEDELSIZ_OTHER_RATIO").toBigDecimal()) != 0))
								throw new KSPException(T093_errorCode,
										"Tüm hak kullanım bilgileri içerisinde (bedelli, bedelsiz, temettü, sermaye azaltımı), bedelli kullanım işlemine ait son kullanım tarihi, son kullanım saati, verilecek ISIN dışındaki sahalar güncellenmemiş olmalıdır.");

							if (null != couponNo && !couponNo.equals(spIn.getAsString("BEDELSIZ_COUPON_NO")))
								throw new KSPException(T093_errorCode,
										"Tüm hak kullanım bilgileri içerisinde (bedelli, bedelsiz, temettü, sermaye azaltımı), bedelli kullanım işlemine ait son kullanım tarihi, son kullanım saati, verilecek ISIN dışındaki sahalar güncellenmemiş olmalıdır.");
						}
					}
				}
				else {
					if (bedelsiz)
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
						session.flush();
						isSermayeAzaltDeleted = true;
					}
					else {

						if (!MKKDateTimeUtil.isBeforeDate(today, new MKKDateTime(ruInfo.getCapIncDate()))) {
							if (rucd.getCapDecAmount().compareTo(spIn.get("CAP_DEC_AMOUNT").toBigDecimal()) != 0
									|| rucd.getCapDecRatio().compareTo(spIn.get("CAP_DEC_RATIO").toBigDecimal()) != 0)
								throw new KSPException(T093_errorCode,
										"Tüm hak kullanım bilgileri içerisinde (bedelli, bedelsiz, temettü, sermaye azaltımı), bedelli kullanım işlemine ait son kullanım tarihi, son kullanım saati, verilecek ISIN dışındaki sahalar güncellenmemiş olmalıdır.");
						}
					}
				}
				else {
					if (sermayeAzlt)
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
						session.flush();
						isTemettuDeleted = true;
					}
					else {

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
					if (temettu)
						throw new KSPException(ErrorConstants.HK60_errorCode, "HK60");
				}

				Query squOutQuery = session.createQuery("select ruSqu from SecRuSqueezeOut ruSqu where ruSqu.ruRefOid=:ruRefOid");
				squOutQuery.setParameter("ruRefOid", ruInfo.getObjid());
				list = squOutQuery.list();
				if (list.size() > 0) {
					squOut = (SecRuSqueezeOut) list.get(0);
				}

				String expectedTransDate = SettlementCalendarUtil.getSettlementDate(ruDate, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
				if (!spIn.get("IS_ORTAKLIKTAN_CIKARMA").toBoolean() && (null == expectedTransDate || !expectedTransDate.equals(transactionDate)))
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
				if (bedelsiz && !isBedelsizDeleted) {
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

				ruInfo.setAddDefOid(ruAddDefOid);
				ruInfo.setCapIncDate(ruDate);
				ruInfo.setIsinMicOid(RightUsingUtil.getIsinMicOid(ruIsinCode, ruMicCode));

				String ruMbrOid = null;
				SP ruMbrOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(ruMbrId, "", "");
				if (ruMbrOidSP.existsKey("MBR_OID"))
					ruMbrOid = ruMbrOidSP.getAsString("MBR_OID");
				ruInfo.setMbrIdOid(ruMbrOid);

				ruInfo.setMsgIdOid(msgIdOid);
				ruInfo.setTransDate(transactionDate);
				ruInfo.setMahsup(mahsup);
				session.update(ruInfo);
				spIn.put("NEW_REF_NO", ruInfo.getRefNo());

				if (bedelli && null != ruwp && !isBedelliDeleted) {
					RuInfoWithPrice ruwpOld = (RuInfoWithPrice) ruwp.clone();

					RightUsingUtil.saveBedelli(ruwp, spIn);
					ruwp.setRuRefOid(ruInfo.getObjid());
					session.update(ruwp);

					RightUsingUtil.secRuInfoLogger(ruwpOld, ruwp, ruwp.getClass().getName(), ruwp.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);
				}

				if (bedelsiz && !isBedelsizDeleted) {
					if (CacheUtil.getGeneralParamByKeyCode("SEC_RU_ACTIVITY_FLAG", "N").getKeyValue().equals("Y")) {

						BigDecimal bedelsizTemettuRatio = spIn.get("BEDELSIZ_TEMETTU_RATIO").toBigDecimal();
						BigDecimal bedelsizOtherRatio = spIn.get("BEDELSIZ_OTHER_RATIO").toBigDecimal();

						boolean bedelsizIcKaynakExist = bedelsizOtherRatio != null && bedelsizOtherRatio.compareTo(BigDecimal.ZERO) != 0;
						boolean bedelsizTemettuExist = bedelsizTemettuRatio != null && bedelsizTemettuRatio.compareTo(BigDecimal.ZERO) != 0;

						for (int r = 0; r < listBedelsiz.size(); r++) {
							ruwop = (RuInfoWOPrice) listBedelsiz.get(r);

							RuInfoWOPrice ruwopOld = (RuInfoWOPrice) ruwop.clone();
							RuInfoWOPrice ruInfoWOPrice = (RuInfoWOPrice) ruwop.clone();
							RuInfoWOPrice ruInfoWOPriceII = (RuInfoWOPrice) ruwop.clone();

							RightUsingUtil.saveBedelsiz(ruwop, spIn);

							// Ickaynak
							if (ruwopOld.getTemettuRuRatio() == null && ruwopOld.getOtherRuRatio() != null) {

								if (!bedelsizIcKaynakExist) {
									ruwop.setRecordStatus(KSPConstants.STATUS_DELETED);
									ruInfo.setHasInfoWopII(KSPConstants.HAYIR);
								}

								if (temettuRuRatio == null && bedelsizTemettuExist) {
									ruInfoWOPrice.setObjid(null);
									ruInfoWOPrice.setOtherRuRatio(null);
									ruInfoWOPrice.setTemettuRuRatio(bedelsizTemettuRatio);

									RightUsingUtil.saveBedelsiz(ruInfoWOPrice, spIn);

									ruInfoWOPrice.setRuRatio(bedelsizTemettuRatio);

									if (bedelsizIcKaynakExist)
										ruInfoWOPrice.setIncAmount(ruInfoWOPrice.getIncAmount().divide(new BigDecimal(2), 6, BigDecimal.ROUND_FLOOR));

									session.save(ruInfoWOPrice);

									ruInfo.setHasInfoWop(KSPConstants.EVET);
									session.update(ruInfo);
								}

								if (bedelsizIcKaynakExist) {
									ruwop.setTemettuRuRatio(null);
									ruwop.setRuRatio(bedelsizOtherRatio);
									ruwop.setOtherRuRatio(bedelsizOtherRatio);

									if (bedelsizTemettuExist)
										ruwop.setIncAmount(ruwop.getIncAmount().divide(new BigDecimal(2), 6, BigDecimal.ROUND_FLOOR));
								}
							}

							// Temettu
							if (ruwopOld.getTemettuRuRatio() != null && ruwopOld.getOtherRuRatio() == null) {

								if (!bedelsizTemettuExist) {
									ruwop.setRecordStatus(KSPConstants.STATUS_DELETED);
									ruInfo.setHasInfoWop(KSPConstants.HAYIR);
								}

								if (otherRuRatio == null && bedelsizIcKaynakExist) {
									ruInfoWOPriceII.setObjid(null);
									ruInfoWOPriceII.setTemettuRuRatio(null);
									ruInfoWOPriceII.setOtherRuRatio(bedelsizOtherRatio);

									RightUsingUtil.saveBedelsiz(ruInfoWOPriceII, spIn);

									ruInfoWOPriceII.setRuRatio(bedelsizOtherRatio);

									if (bedelsizTemettuExist)
										ruInfoWOPriceII.setIncAmount(ruInfoWOPriceII.getIncAmount().divide(new BigDecimal(2), 6, BigDecimal.ROUND_FLOOR));

									session.save(ruInfoWOPriceII);

									ruInfo.setHasInfoWopII(KSPConstants.EVET);
									session.update(ruInfo);
								}

								if (bedelsizTemettuExist) {
									ruwop.setOtherRuRatio(null);
									ruwop.setRuRatio(bedelsizTemettuRatio);
									ruwop.setTemettuRuRatio(bedelsizTemettuRatio);

									if (bedelsizIcKaynakExist)
										ruwop.setIncAmount(ruwop.getIncAmount().divide(new BigDecimal(2), 6, BigDecimal.ROUND_FLOOR));
								}
							}

							ruwop.setRuRefOid(ruInfo.getObjid());
							session.update(ruwop);

							RightUsingUtil.secRuInfoLogger(ruwopOld, ruwop, ruwopOld.getClass().getName(), ruwopOld.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);
						}

						session.flush();

						String ruMemberOid = null;
						SP ruMemberOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(ruMbrId, "", "");
						if (ruMemberOidSP.existsKey("MBR_OID"))
							ruMemberOid = ruMemberOidSP.getAsString("MBR_OID");

						RightUsingUtil.calculateWopdProfitForPeriod(ruMemberOid, spIn.get("BEDELSIZ_DETAY_DONEM_KAR").toBigDecimal());
					}
					else {
						RuInfoWOPrice ruwopOld = (RuInfoWOPrice) ruwop.clone();

						RightUsingUtil.saveBedelsiz(ruwop, spIn);
						ruwop.setRuRefOid(ruInfo.getObjid());
						session.update(ruwop);

						RightUsingUtil.secRuInfoLogger(ruwopOld, ruwop, ruwopOld.getClass().getName(), ruwopOld.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);
					}
				}

				if (sermayeAzlt && null != rucd && !isSermayeAzaltDeleted) {
					RuInfoCapDecrease rucdOld = (RuInfoCapDecrease) rucd.clone();

					RightUsingUtil.saveCapDecrease(rucd, spIn);
					rucd.setRuRefOid(ruInfo.getObjid());
					session.update(rucd);

					RightUsingUtil.secRuInfoLogger(rucdOld, rucd, rucdOld.getClass().getName(), rucdOld.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);

				}

				if (temettu && !isTemettuDeleted) {
					RuInfoDivident rudivOld = (RuInfoDivident) rudiv.clone();
					RightUsingUtil.saveDivident(rudiv, spIn, ruInfo.getIsinMicOid());
					rudiv.setRuRefOid(ruInfo.getObjid());
					session.update(rudiv);

					RightUsingUtil.secRuInfoLogger(rudivOld, rudiv, rudiv.getClass().getName(), rudiv.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);

				}

				if (isOrtakliktanCikarma) {

					SecRuSqueezeOut squOutOld = (SecRuSqueezeOut) squOut.clone();
					RightUsingUtil.saveSecRuSqueezeOut(squOut, spIn, ruInfo.getIsinMicOid());
					squOut.setRuRefOid(ruInfo.getObjid());
					session.update(squOut);

					RightUsingUtil.secRuInfoLogger(squOutOld, squOut, squOut.getClass().getName(), squOut.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);
				}

				SP chsecCodeSp = new SP();
				chsecCodeSp.setServiceName(MksServiceEnum.SECURITIES_PRIVILEGE_CHSECCODE_DEFINED);
				chsecCodeSp.put("ISIN_MIC_OID", ruInfo.getIsinMicOid());
				SP spOut = ServiceExecuter.execute(chsecCodeSp);
				spIn.put("EXIST", spOut.getAsString("EXIST"));

				session.flush();

				RightUsingUtil.secRuInfoLogger(ruInfoOld, ruInfo, ruInfo.getClass().getName(), ruInfoOld.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);

				String purpose = spIn.getAsString("PURPOSE");
				if (!ruInfo.getOpStat().equals(RightUsingConstants.ONAY)
						&& !ruInfo.getOpStat().equals(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI)
						&& !ruInfo.getOpStat().equals(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI))
					purpose = RightUsingConstants.PURPOSE_UPDATE_RU_INFO_ENTRY;
				session.flush();

				spIn.put("REFNO", ruInfo.getRefNo());

				if (ruInfoOld.getOpStat().equals("ON")) {
					KAPHKNotifUtils.makeEmailNotificationToAk(spIn, ruInfoOld, RightUsingConstants.PURPOSE_STEP_UPDATE_EMAIL_BILDIRIM);
				}

				RightUsingUtil.makeNotification(refNo, purpose, spIn.getAsString("MESSAGE_OID"), spIn.get("ORDER_INDEX").toInteger(),
						spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("MESSAGE_ID"), "HK14logNoteUpdate", spIn.existsKey("NEW_TX"), "", null);

				session.flush();

			}
			else
				throw new KSPException(ErrorConstants.TM138_errorCode, "Girdiğiniz referans numarasına ait hak kullanım tanımı bulunmamaktadır");

			if (ruInfo.getOpStat().equals(KSPConstants.OP_STAT_ONAY))
				RightUsingUtil.createSwiftNotif(ruInfo);

		}
		catch (Exception e) {
			if (spIn.existsKey("NEW_TX"))
				RightUsingUtil.makeNotification(spIn, ((KSPException) e).getCode(), spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK14logNoteApprove", true);
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		return spIn;
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_14_PROCESS_ORDER_APPROVE <br>
	 * <b>Amac: </b>Hak Kullanım onay işlemlerini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK14 Onay <br>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_15Y_PROCESS_ORDER_ACCEPT)
	public SP processOrder_ACCEPT_RU_INFO_ENTRY(SP spIn) throws KSPException {

		String refNo = spIn.getAsString("REF_NO");
		Session session = null;
		Iterator<?> it = null;

		try {

			SP privilage = new SP();

			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_ACCEPT_RU_INFO_ENTRY);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));

			RightUsingUtil.askForPrivilage(privilage);

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.refNo=:refNo");
			query.setParameter("refNo", refNo);
			it = query.iterate();
			if (it.hasNext()) {
				RightUsingInfo ruInfo = (RightUsingInfo) it.next();
				RightUsingInfo ruInfoOld = (RightUsingInfo) ruInfo.clone();
				HashMap<String, Object> ruDetail = KAPHKUtils.getRuInfoDetails(ruInfo.getObjid());
				RuInfoWithPrice ruInfoWithPrice = (RuInfoWithPrice) ruDetail.get("RuInfoWithPrice");

				if (!ruInfo.getOpStat().equals(RightUsingConstants.GIRIS_ONAY))
					throw new KSPException(ErrorConstants.HK69_errorCode, "HK69");

				String kayitTarihi = spIn.getAsString("RU_DATE");
				String islemTarihi = spIn.getAsString("TRANSACTION_DATE");

				if (null != ruInfoWithPrice) {
					String bankAccNo = ruInfoWithPrice.getBankAccNo();
					String bankCode = RightUsingUtil.call_GET_BANK("", ruInfoWithPrice.getBankCodeOid()).getAsString("BANK_CODE");
					if (!((bankAccNo == null || bankAccNo.length() != 26) || (!bankAccNo.startsWith(IbanUtil._TR)))) {
						String newBankCode = StringUtils.leftPad(bankCode.trim(), 5, '0');
						if (!StringUtils.equals(bankAccNo.substring(4, 9), newBankCode))
							throw new KSPException(Y317_errorCode);
					}
				}

				RightUsingUtil.checkHKApproveAndAcceptErrors(ruInfo, kayitTarihi, islemTarihi);

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(ruInfo);
					session.refresh(ruInfo);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
				}

				ruInfo.setOpStat(RightUsingConstants.KABUL_GIRIS);
				session.update(ruInfo);

				RightUsingUtil.secRuInfoLogger(ruInfoOld, ruInfo, ruInfo.getClass().getName(), ruInfo.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);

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
				RightUsingUtil.makeNotification(spIn, ((KSPException) e).getCode(), spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK14logNoteApprove", true);
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}

		return spIn;
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_14_PROCESS_ORDER_APPROVE <br>
	 * <b>Amac: </b>Hak Kullanım onay işlemlerini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK14 Onay <br>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_15Y_PROCESS_ORDER_APPROVE)
	public SP processOrder_APPROVE_RU_INFO(SP spIn) throws KSPException {
		String refNo = spIn.getAsString("REF_NO");
		Session session = null;
		Iterator<?> it = null;
		try {
			// Yetki kontrolü yapılır.
			SP privilage = new SP();

			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_APPROVE_RU_INFO);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));

			RightUsingUtil.askForPrivilage(privilage);

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.refNo=:refNo");
			query.setParameter("refNo", refNo);
			it = query.iterate();
			if (it.hasNext()) {
				RightUsingInfo ruInfo = (RightUsingInfo) it.next();
				RightUsingInfo ruInfoOld = (RightUsingInfo) ruInfo.clone();

				if (!ruInfo.getOpStat().equals(RightUsingConstants.KABUL_GIRIS))
					throw new KSPException(ErrorConstants.BP005_errorCode, "BP005");

				String kayitTarihi = spIn.getAsString("RU_DATE");
				String islemTarihi = spIn.getAsString("TRANSACTION_DATE");

				RightUsingUtil.checkHKApproveAndAcceptErrors(ruInfoOld, kayitTarihi, islemTarihi);

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(ruInfo);
					session.refresh(ruInfo);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
				}

				ruInfo.setOpStat(RightUsingConstants.ONAY);
				session.update(ruInfo);

				RightUsingUtil.secRuInfoLogger(ruInfoOld, ruInfo, ruInfo.getClass().getName(), ruInfo.getObjid(), spIn.getAsString("MESSAGE_OID"), refNo);

				SP chsecCodeSp = new SP();
				chsecCodeSp.setServiceName(MksServiceEnum.SECURITIES_PRIVILEGE_CHSECCODE_DEFINED);
				chsecCodeSp.put("ISIN_MIC_OID", ruInfo.getIsinMicOid());
				SP spOut = ServiceExecuter.execute(chsecCodeSp);
				spIn.put("EXIST", spOut.getAsString("EXIST"));

				session.flush();
				spIn.put("REFNO", ruInfo.getRefNo());

				SP tempSp = KAPHKNotifUtils.makeHKNotification(ruInfo, spIn.getAsString("PURPOSE"), spIn.getAsString("MESSAGE_OID"),
						spIn.get("ORDER_INDEX").toInteger(),
						spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("MESSAGE_ID"), "HK14logNoteUpdate", spIn.existsKey("NEW_TX"), "", null);

				if (StringUtils.contains(tempSp.getAsString("ISLEM_TURU"), "SERMAYE")) {
					String purpose = RightUsingConstants.PURPOSE_APPROVE_RU_INFO_DEC;
					spIn.put("PURPOSE", purpose);
					spIn.put("SUBJECT_PARAM", "Sermaye Azaltım Onayı");
					spIn.put("REF_NO", tempSp.getAsString("REF_NO"));
					spIn.put("RU_MBR_ID", tempSp.getAsString("RU_MBR_ID"));
					spIn.put("RU_MBR_ID_TITLE", tempSp.getAsString("RU_MBR_ID_TITLE"));
					spIn.put("RU_ISIN", tempSp.getAsString("RU_ISIN"));
					spIn.put("RU_ISIN_DESC", tempSp.getAsString("RU_ISIN_DESC"));
					spIn.put("ISLEM_TURU", tempSp.getAsString("ISLEM_TURU"));
					spIn.put("CAP_DEC_RATIO", tempSp.getAsString("CAP_DEC_RATIO"));
					spIn.put("CAP_DEC_AMOUNT", tempSp.getAsString("CAP_DEC_AMOUNT"));
					spIn.put("RU_DATE", tempSp.getAsString("RU_DATE"));
					spIn.put("TRANSACTION_DATE", tempSp.getAsString("TRANSACTION_DATE"));

					spIn.remove("MSG_FUNCTION_OID");
					RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"),
							"0", spIn.getAsString("SENDER_MEMBER"), purpose, KSPConstants.HAK_KULLANIM,
							"HK14logNoteUpdate", spIn.existsKey("NEW_TX"));
				}

				if (StringUtils.contains(tempSp.getAsString("ISLEM_TURU"), "ORTAKLIKTAN CIKARMA")) {
					String purpose = RightUsingConstants.PURPOSE_APPROVE_RU_INFO_SQU;
					spIn.put("PURPOSE", purpose);
					spIn.put("SUBJECT_PARAM", "Ortaklıktan Çıkarma Onayı");
					spIn.put("REF_NO", tempSp.getAsString("REF_NO"));
					spIn.put("RU_MBR_ID", tempSp.getAsString("RU_MBR_ID"));
					spIn.put("RU_MBR_ID_TITLE", tempSp.getAsString("RU_MBR_ID_TITLE"));
					spIn.put("RU_ISIN", tempSp.getAsString("RU_ISIN"));
					spIn.put("RU_ISIN_DESC", tempSp.getAsString("RU_ISIN_DESC"));
					spIn.put("ISLEM_TURU", tempSp.getAsString("ISLEM_TURU"));
					spIn.put("SQU_OUT_AMOUNT", tempSp.getAsString("SQU_OUT_AMOUNT"));
					spIn.put("SQU_OUT_NET_RATIO", tempSp.getAsString("SQU_OUT_NET_RATIO"));
					spIn.put("SQU_OUT_DECREASE_RATIO", tempSp.getAsString("SQU_OUT_DECREASE_RATIO"));
					spIn.put("RU_DATE", tempSp.getAsString("RU_DATE"));
					spIn.put("TRANSACTION_DATE", tempSp.getAsString("TRANSACTION_DATE"));
					spIn.remove("MSG_FUNCTION_OID");
					RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"),
							"0", spIn.getAsString("SENDER_MEMBER"), purpose, KSPConstants.HAK_KULLANIM,
							"HK14logNoteUpdate", spIn.existsKey("NEW_TX"));
				}

				RightUsingUtil.createSwiftNotif(ruInfo);

			}
			else
				throw new KSPException(ErrorConstants.TM138_errorCode, "Girdiğiniz referans numarasına ait hak kullanım tanımı bulunmamaktadır");

		}
		catch (Exception e) {
			if (spIn.existsKey("NEW_TX"))
				RightUsingUtil.makeNotification(spIn, ((KSPException) e).getCode(), spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK14logNoteApprove", true);
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}

		return spIn;
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_14_PROCESS_ORDER_APPROVE <br>
	 * <b>Amac: </b>Hak Kullanım onay işlemlerini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK14 Onay <br>
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_15Y_PROCESS_ORDER_REFUSE)
	public SP processOrder_REFUSE_RU_INFO_ENTRY(SP spIn) throws KSPException {

		String refNo = spIn.getAsString("REF_NO");
		Session session = null;
		Iterator<?> it = null;
		try {
			SP privilage = new SP();

			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_REFUSE_RU_INFO_ENTRY);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));

			RightUsingUtil.askForPrivilage(privilage);

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.refNo=:refNo");
			query.setParameter("refNo", refNo);
			it = query.iterate();
			if (it.hasNext()) {
				RightUsingInfo ruInfo = (RightUsingInfo) it.next();

				RightUsingInfo ruInfoOld = (RightUsingInfo) ruInfo.clone();

				if (!ruInfo.getOpStat().equals(RightUsingConstants.GIRIS_ONAY)
						&& !ruInfo.getOpStat().equals(RightUsingConstants.KABUL_GIRIS)
						&& !ruInfo.getOpStat().equals(RightUsingConstants.ONAY))
					throw new KSPException(ErrorConstants.HK89_errorCode, "HK89");

				String refuseReason = spIn.getAsString("REFUSE_REASON");
				if ("".equals(refuseReason))
					throw new KSPException(ErrorConstants.HK88_errorCode, "HK88");

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(ruInfo);
					session.refresh(ruInfo);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
				}

				if (RightUsingConstants.ONAY.equals(ruInfo.getOpStat())) {
					spIn.put("PURPOSE", RightUsingConstants.PURPOSE_CANCEL_APPROVED_RIGHT_USING_INFO);
					if (spIn.existsKey("MSG_FUNCTION_OID"))
						spIn.remove("MSG_FUNCTION_OID");
				}
				ruInfo.setOpStat(RightUsingConstants.KABUL_RED);
				session.update(ruInfo);
				session.flush();

				RightUsingUtil.secRuInfoLogger(ruInfoOld, ruInfo, ruInfo.getClass().getName(), ruInfo.getObjid(), spIn.getAsString("MESSAGE_OID"),
						refNo);

				spIn.put("REFNO", ruInfo.getRefNo());
				KAPHKNotifUtils.makeHKNotification(ruInfo, spIn.getAsString("PURPOSE"), spIn.getAsString("MESSAGE_OID"),
						spIn.get("ORDER_INDEX").toInteger(), spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("MESSAGE_ID"), "HK15Refuse",
						spIn.existsKey("NEW_TX"), refuseReason, null);
			}
			else
				throw new KSPException(ErrorConstants.TM138_errorCode, "Girdiğiniz referans numarasına ait hak kullanım tanımı bulunmamaktadır");

		}
		catch (Exception e) {
			if (spIn.existsKey("NEW_TX"))
				RightUsingUtil.makeNotification(spIn, ((KSPException) e).getCode(), spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK15Refuse", true);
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
				ExceptionHandler.throwCSException("Ortaklıktan Çıkarma Azaltım Miktarı girilmelidir");

			if (spIn.get("SQU_OUT_DECREASE_RATIO").toBigDecimal().compareTo(new BigDecimal(0)) < 1)
				ExceptionHandler.throwCSException("Ortaklıktan Çıkarma Azaltım Oran girilmelidir");

			if (spIn.get("SQU_OUT_NET_RATIO").toBigDecimal().compareTo(spIn.get("SQU_OUT_NET_RATIO").toBigDecimal()) > 0)
				ExceptionHandler.throwCSException("Ortaklıktan Çıkarma Net Oran girilmelidir");
		}
	}

}