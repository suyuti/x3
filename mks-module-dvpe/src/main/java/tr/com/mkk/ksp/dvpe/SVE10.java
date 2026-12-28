package tr.com.mkk.ksp.dvpe;

import java.math.BigDecimal;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dvpe.internal.DVPEConstants;
import tr.com.mkk.ksp.dvpe.internal.DVPEUtil;
import tr.com.mkk.ksp.dvpe.orm.SVEDetail;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.fop.orm.FopOrderEntry;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVPE)
public class SVE10 implements KSPConstants {

	/**
	 * FOP_NEW_TRANS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SVE10_NEW_ENTRY)
	public SP processEntry(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		String msgIdOid = "";
		BigDecimal orderIndex = spin.get("ORDER_INDEX").toBigDecimal();
		try {
			session = HibernateUtil.getSession();
			msgIdOid = spin.getAsString("MESSAGE_OID");
			String islemTipi = spin.getAsString("GONDERIM_ALIM");
			BigDecimal adet = spin.get("ADET").toBigDecimal();
			String kusuratKabul = spin.getAsString("KUSURAT_KABUL");
			BigDecimal tutar = spin.get("TUTAR").toBigDecimal();
			String yatirimciRef = spin.getAsString("YATIRIMCI_REF");
			String paraBirimi = spin.getAsString("PARA_BIRIMI");
			String aciklama = spin.getAsString("ACIKLAMA");
			String oncelik = spin.getAsString("ONCELIK");
			String islemRef = spin.getAsString("ISLEM_REF");
			String vergiNo = spin.getAsString("VERGI_NO");
			String alisMaliyeti = spin.getAsString("ALIS_MALIYETI");
			String vergiOrani = spin.getAsString("VERGI_ORANI");
			String valorTarihi = spin.getAsString("VALOR_TARIHI");
			String alisTarihi = spin.getAsString("ALIS_TARIHI");
			String emktUye = spin.getAsString("EMKT_UYE");
			String emktHesap = spin.getAsString("EMKT_HESAP");
			String emktSube = spin.getAsString("EMKT_SUBE");
			String emktDepo = spin.getAsString("EMKT_DEPO");

			String fopOrderOid = null;
			FopOrder fo = null;
			if (spin.existsAndNotBlank("FOP_ORDER_OID")) {
				fopOrderOid = spin.getAsString("FOP_ORDER_OID");
				try {
					fo = session.get(FopOrder.class, fopOrderOid);
				}
				catch (Exception e) {
					throw new IllegalArgumentException("Karşı Talimatı oluşturulacak fop order kaydında sorun var!");
				}
			}
			if (fo != null) {
				if (!fo.getFopType().equals(FOP_TYPE_UNMATCH))
					throw new KSPException(ErrorConstants.KTE16_errorCode,
							"Karşı Talimatı oluşturulacak kayıt, onay durumunda ve eşleşmemiş olmalıdır. (FOP_ORDERS listesinde unmatch durumunda olan kayıtlar için karşı talimat oluşturulabilir.)");
			}

			SP validSp = validate(spin);
			String serbSubAccOid = DVPEUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");
			String sdrMemberOid = validSp.existsKey("GONDEREN_UYE_OID") ? validSp.getAsString("GONDEREN_UYE_OID") : "";
			String rcvMemberOid = validSp.getAsString("ALAN_UYE_OID");
			String addDefCodeOid = validSp.getAsString("ADD_DEF_CODE_OID");
			String senderAccOid = validSp.existsKey("GONDEREN_HESAP_OID") ? validSp.getAsString("GONDEREN_HESAP_OID") : "";
			String receiverAccOid = validSp.getAsString("ALAN_HESAP_OID");
			String emktUyeOid = !StringUtils.isEmpty(emktUye) ? validSp.getAsString("EMKT_BANKA_OID") : "";
			String emktSubeOid = !StringUtils.isEmpty(emktSube) ? validSp.getAsString("EMKT_SUBE_OID") : "";
			String curOid = !StringUtils.isEmpty(paraBirimi) ? validSp.getAsString("CUR_CODE_OID") : "";
			String isinMicOid = validSp.getAsString("ISIN_MIC_OID");

			if (!islemRef.startsWith(spin.getAsString("SENDER_MEMBER")))
				throw new KSPException(ErrorConstants.KTE04_errorCode, "İşlem referansı, sisteme bağlanan üye kodu ile başlamalıdır.");

			if (DVPEUtil.isRefUsed(islemRef))
				throw new KSPException(ErrorConstants.KTE03_errorCode, "İşlem referansı daha önce kullanılmamış olmalıdır.");

			if (spin.existsAndNotBlank("FROM_CSV")) {
				if (!StringUtils.equals(spin.getAsString("GONDEREN_ALT_HESAP"), KSPConstants.SERBEST)
						|| !StringUtils.equals(spin.getAsString("ALAN_ALT_HESAP"), KSPConstants.SERBEST))
					throw new KSPException(ErrorConstants.KTE17_errorCode, "KTE17");
			}
			FopOrderEntry foe = new FopOrderEntry();
			foe.setAddDefCodeOid(addDefCodeOid);
			foe.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
			foe.setFopMsgType(islemTipi);
			foe.setIsinMicOid(isinMicOid);
			foe.setLatestExpiryDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(valorTarihi).toString()));
			foe.setMemberPriority(StringUtils.isEmpty(oncelik) ? "50" : oncelik);
			foe.setMsgChannel(spin.getAsString("MSG_CHANNEL"));
			foe.setMsgIdOid(msgIdOid);
			foe.setOpStat(DVPEConstants.OP_STAT_NEW_ENTRY);
			foe.setOrderSeqNo(orderIndex.toString());
			foe.setPieceTransfer(FOP_CONSTANT_NO);
			if (StringUtils.isNotBlank(alisMaliyeti))
				foe.setPurchasingCost(new BigDecimal(alisMaliyeti));
			if (StringUtils.isNotBlank(alisTarihi))
				foe.setPurchasingDate(MKKDateTimeUtil.parseMKKDateFormattedString(alisTarihi));
			foe.setRcvInvAccOid(receiverAccOid);
			foe.setRcvInvSubAccOid(serbSubAccOid);
			foe.setRcvMbrIdOid(rcvMemberOid);
			foe.setSdrInvAccOid(senderAccOid);
			foe.setSdrInvRef(yatirimciRef);
			foe.setSdrInvSubAccOid(serbSubAccOid);
			foe.setSdrInvTaxNo(vergiNo);
			foe.setSdrMbrIdOid(sdrMemberOid);
			if (StringUtils.isNotBlank(valorTarihi))
				foe.setValorDate(MKKDateTimeUtil.parseMKKDateFormattedString(valorTarihi));
			if (StringUtils.isNotBlank(vergiOrani))
				foe.setTaxRate(new BigDecimal(vergiOrani));
			foe.setTransferAmount(adet);
			foe.setTransferReason("");
			foe.setFopMsgRef(islemRef);
			foe.setCurrCodeOid(curOid);
			foe.setCashAmount(tutar);
			foe.setTlrnFlag(kusuratKabul);
			foe.setExpl(aciklama);
			foe.setIntExtFlag(DVPEConstants.INT_EXT_FLAG_DVP);
			Member member = null;
			if (StringUtils.equals(islemTipi, DVPEConstants.PROCESS_TYPE_SELLER)) {
				member = session.get(Member.class, sdrMemberOid);
			}
			else
				member = session.get(Member.class, rcvMemberOid);
			SVEDetail sveDetail = new SVEDetail();
			sveDetail.setEmktMbrOid(emktUyeOid);
			sveDetail.setEmktAcc(emktHesap);
			sveDetail.setEmktBrncOid(emktSubeOid);
			sveDetail.setEmktDepoId(emktDepo);
			sveDetail.setCorrBankBranch(member.getCorrBankBranch() != null ? member.getCorrBankBranch() : "");
			sveDetail.setCorrBankAcc(member.getCorrBankAcc() != null ? member.getCorrBankAcc() : "");
			sveDetail.setCorrBankMbr(member.getCorrBankMbr() != null ? member.getCorrBankMbr() : "");
			session.save(sveDetail);
			foe.setSveDtlOid(sveDetail.getObjid());
			session.save(foe);
			session.flush();
			DVPEUtil.call_NOTIFICATION(spin,
					orderIndex.toString(),
					ErrorConstants._0000_errorCode,
					KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			if (spin.existsKey("FROM_CSV")) {
				if (spin.get("FROM_CSV").toBoolean()) {
					String csvRow = spin.getAsString("CSV_ROW");
					DVPEUtil.createCSVLog(msgIdOid, orderIndex.toString(), csvRow, ErrorConstants._0000_errorCode, false);
				}
			}
			// otomatik onay
			try {
				SP privilage = new SP();
				privilage.put("USER_CODE", spin.getAsString("SENDER"));
				privilage.put("MSG_TYPE", spin.getAsString("TYPE"));
				privilage.put("MSG_PURPOSE", DVPEConstants.PURPOSE_SVE12_APPROVE);
				privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
				DVPEUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
				spin.setServiceName(MksServiceEnum.SVE12_APPROVE);
				spin.put("OBJID", foe.getObjid());
				spin.put("FOP_MSG_CHANNEL", KSPConstants.FOP_MSG_CHANNEL_SCREEN);
				spin.put("ISLEM_TIPI", foe.getOpStat());
				spin.remove("MSG_FUNCTION_OID");
				spin.put("MSG_PURPOSE", DVPEConstants.PURPOSE_SVE12_APPROVE);
				spin.put("MSG_TYPE", spin.getAsString("TYPE"));
				spin.put("SENDER_TYPE", spin.getAsString("SENDER_TYPE"));
				ServiceExecuter.execute(spin);
			}
			catch (KSPException e) {
				if (e.getCode().equals(ErrorConstants.MY04_errorCode) || e.getCode().equals(ErrorConstants.KTE28_errorCode)) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					spOut.put("ERROR_CODE", e.getCode());
					DVPEUtil.call_NOTIFICATION(spin, spin.existsAndNotBlank("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "0", e.getCode(),
							e.getMessage());
				}
				else {
					throw e;
				}
			}
		}
		catch (Exception e) {
			if (spin.existsKey("FROM_CSV")) {
				if (spin.get("FROM_CSV").toBoolean()) {
					String csvRow = spin.getAsString("CSV_ROW");
					DVPEUtil.createCSVLog(msgIdOid, orderIndex.toString(), csvRow, new KSPException(e).getCode(), true);
				}
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spOut;
	}

	public static SP validate(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			int minValorDayCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("FOP_MIN_VALOR_DAY_COUNT", "30").getKeyValue());
			String userType = spin.getAsString("SENDER_TYPE");
			String type = spin.getAsString("TYPE");
			String purpose = spin.getAsString("PURPOSE");
			String ekTanim = spin.getAsString("EK_TANIM");
			String isin = spin.getAsString("ISIN");
			BigDecimal adet = spin.get("ADET").toBigDecimal();
			String gonderenUye = spin.getAsString("GONDEREN_UYE");
			String gonderenHesap = spin.getAsString("GONDEREN_HESAP");
			String alanUye = spin.getAsString("ALAN_UYE");
			String alanHesap = spin.getAsString("ALAN_HESAP");
			String vergiNo = spin.getAsString("VERGI_NO");
			BigDecimal alisMaliyeti = (spin.get("ALIS_MALIYETI") != null && StringUtils.isBlank(spin.get("ALIS_MALIYETI").toString()))
					? new BigDecimal("0.00") : spin.get("ALIS_MALIYETI").toBigDecimal();
			BigDecimal vergiOrani = (spin.get("VERGI_ORANI") != null && StringUtils.isBlank(spin.get("VERGI_ORANI").toString()))
					? new BigDecimal("0.00") : spin.get("VERGI_ORANI").toBigDecimal();
			String valorTarihi = spin.getAsString("VALOR_TARIHI");
			String alisTarihi = spin.getAsString("ALIS_TARIHI");
			String paraBirimi = spin.getAsString("PARA_BIRIMI");
			String emktBanka = spin.getAsString("EMKT_UYE");
			String emktSube = spin.getAsString("EMKT_SUBE");
			String emktDepoKodu = spin.getAsString("EMKT_DEPO");
			String emktHesap = spin.getAsString("EMKT_HESAP");
			String islemTipi = spin.getAsString("GONDERIM_ALIM");
			String yatirimciRef = spin.getAsString("YATIRIMCI_REF");
			String oncelik = spin.getAsString("ONCELIK");
			/**
			 * Yetki Kontrolü yapılır.
			 */
			SP privilage = new SP();
			privilage.put("USER_CODE", spin.getAsString("SENDER"));
			privilage.put("MSG_TYPE", type);
			privilage.put("MSG_PURPOSE", purpose);
			privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
			DVPEUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
			String mic = "";
			SP isinSP = DVPEUtil.getIsinMicOid(isin, "");
			if (isinSP.existsKey("MIC"))
				mic = isinSP.getAsString("MIC");
			else
				throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { "", isin });

			/**
			 * Kurum içi işlem yapılamaz.
			 */
			if (StringUtils.equals(alanUye, gonderenUye))
				throw new KSPException(ErrorConstants.KTE05_errorCode, " Kurum içi işlem yapılamaz.");

			if (StringUtils.equals(islemTipi, DVPEConstants.PROCESS_TYPE_SELLER)) {
				if (!(StringUtils.isEmpty(emktBanka) && StringUtils.isEmpty(emktHesap) && StringUtils.isEmpty(emktSube)
						&& StringUtils.isEmpty(emktDepoKodu)))
					throw new KSPException(ErrorConstants.SVE03_errorCode, "EMKT bilgileri yalnızca alım talimatlarında iletilmelidir.");
			}
			else if (StringUtils.equals(islemTipi, DVPEConstants.PROCESS_TYPE_BUYER)) {
				if (!(StringUtils.isEmpty(yatirimciRef) && StringUtils.isEmpty(vergiNo) && StringUtils.isEmpty(alisTarihi)
						&& alisMaliyeti.compareTo(new BigDecimal(0)) == 0 && vergiOrani.compareTo(new BigDecimal(0)) == 0))
					throw new KSPException(ErrorConstants.SVE48_errorCode, "");
			}
			if (!((StringUtils.isEmpty(emktBanka) && StringUtils.isEmpty(emktSube) && StringUtils.isEmpty(emktDepoKodu))
					|| (!StringUtils.isEmpty(emktBanka) && !StringUtils.isEmpty(emktSube) && !StringUtils.isEmpty(emktDepoKodu))))
				throw new KSPException(ErrorConstants.SVE02_errorCode, "EMKT bilgilerinin tamamı dolu veya boş olmalıdır.");

			SP senderMemberValidSP = new SP();
			// Gönderen Üye ve hesap Geçerlilik Kontrolü yapılır.
			SP senderMemberValidSPout = null;
			senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			senderMemberValidSP.put("MEMBER_ID", gonderenUye);
			senderMemberValidSP.put("USER_TYPE", userType);
			senderMemberValidSP.put("MSG_TYPE", type);
			senderMemberValidSP.put("MSG_FUNCTION", purpose);
			senderMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

			if (spin.existsKey("FOP_MSG_CHANNEL") && spin.getAsString("FOP_MSG_CHANNEL").equals(FOP_MSG_CHANNEL_MOM)) {
				try {
					senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
				}
				catch (Exception e) {
					throw new KSPException(ErrorConstants.OR44_errorCode, "OR44");
				}
			}
			else {
				senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
			}
			senderMemberValidSP.putAll(senderMemberValidSPout);

			if (!gonderenHesap.equals("")) {
				SP senderAccountSP = new SP();
				SP senderAccountSPout = null;
				senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				senderAccountSP.put("MEMBER_ID", gonderenUye);
				senderAccountSP.put("ACC_NO", gonderenHesap);
				senderAccountSP.put("USER_TYPE", userType);
				senderAccountSP.put("MSG_TYPE", type);
				senderAccountSP.put("MSG_FUNCTION", purpose);
				senderAccountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				if (spin.existsKey("FOP_MSG_CHANNEL") && spin.getAsString("FOP_MSG_CHANNEL").equals(FOP_MSG_CHANNEL_MOM)) {
					try {
						senderAccountSPout = ServiceExecuter.execute(senderAccountSP);
					}
					catch (KSPException e) {
						throw new KSPException(ErrorConstants.OR46_errorCode, "", new String[] { e.getCode(), e.getMessage() });
					}
				}
				else {
					senderAccountSPout = ServiceExecuter.execute(senderAccountSP);
				}
				senderMemberValidSP.putAll(senderAccountSPout);
				spout.put("GONDEREN_HESAP_OID", senderMemberValidSP.getAsString("ACC_OID"));
			}
			spout.put("GONDEREN_UYE_OID", senderMemberValidSP.getAsString("MBR_OID"));
			/**
			 * Alan banka kodu BANKS listesinde tanımlı olmalıdır.
			 */
			if (!StringUtils.isEmpty(emktBanka))
				spout.put("EMKT_BANKA_OID", DVPEUtil.call_GET_BANK(emktBanka, "").getAsString("BANK_OID"));
			/**
			 * Alan banka kodu BANK_BRANCHES listesinde tanımlı olmalıdır.
			 */
			if (!StringUtils.isEmpty(emktBanka) && !StringUtils.isEmpty(emktSube))
				spout.put("EMKT_SUBE_OID", DVPEUtil.call_GET_BANK_BRANCH(emktBanka, emktSube));

			if (!StringUtils.isEmpty(emktBanka) && !StringUtils.isEmpty(emktSube) && !StringUtils.isEmpty(emktDepoKodu))
				if (emktDepoKodu.length() != 3 || !Tools.isStringNumeric(emktDepoKodu))
					throw new KSPException(ErrorConstants.DB026_errorCode, "Giriş yapılacak depo kodu nümerik olmalı ve 3 karakterden oluşmalıdır.");

			SP receiverMemberValidSP = new SP();
			// Alan Üye ve hesap geçerlilik kontrolü yapılır.;
			SP receiverMemberValidSPout = null;
			receiverMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			receiverMemberValidSP.put("MEMBER_ID", alanUye);
			receiverMemberValidSP.put("USER_TYPE", userType);
			receiverMemberValidSP.put("MSG_TYPE", type);
			receiverMemberValidSP.put("MSG_FUNCTION", purpose);
			receiverMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			if (spin.existsKey("FOP_MSG_CHANNEL") && spin.getAsString("FOP_MSG_CHANNEL").equals(FOP_MSG_CHANNEL_MOM)) {
				try {
					receiverMemberValidSPout = ServiceExecuter.execute(receiverMemberValidSP);
				}
				catch (KSPException e) {
					throw new KSPException(ErrorConstants.OR44_errorCode, "", new String[] { e.getCode(), e.getMessage() });
				}
			}
			else {
				receiverMemberValidSPout = ServiceExecuter.execute(receiverMemberValidSP);
			}
			receiverMemberValidSP.putAll(receiverMemberValidSPout);
			if (!alanHesap.equals("")) {
				SP receiverAccountSP = new SP();
				SP receiverAccountSPout = null;
				receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				receiverAccountSP.put("MEMBER_ID", alanUye);
				receiverAccountSP.put("ACC_NO", alanHesap);
				receiverAccountSP.put("USER_TYPE", userType);
				receiverAccountSP.put("MSG_TYPE", type);
				receiverAccountSP.put("MSG_FUNCTION", purpose);
				receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
				if (spin.existsKey("FOP_MSG_CHANNEL") && spin.getAsString("FOP_MSG_CHANNEL").equals(FOP_MSG_CHANNEL_MOM)) {
					try {
						receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
					}
					catch (KSPException e) {
						throw new KSPException(ErrorConstants.OR46_errorCode, "", new String[] { e.getCode(), e.getMessage() });
					}
				}
				else {
					receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
				}
				receiverMemberValidSP.putAll(receiverAccountSPout);
			}
			spout.put("ALAN_UYE_OID", receiverMemberValidSP.getAsString("MBR_OID"));
			spout.put("ALAN_HESAP_OID", receiverMemberValidSP.getAsString("ACC_OID"));

			/**
			 * ISIN MIC Geçerlilik kontrolü yapılır.
			 */
			SP securitySP = new SP();
			SP securitySPout = null;
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", isin);
			securitySP.put("MIC", mic);
			securitySP.put("USER_TYPE", userType);
			securitySP.put("MSG_TYPE", type);
			securitySP.put("MSG_FUNCTION", purpose);
			securitySPout = ServiceExecuter.execute(securitySP);
			SP secSP = new SP();
			secSP.put("ISIN_MIC_OID", securitySPout.getAsString("ISIN_MIC_OID"));
			secSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
			secSP = ServiceExecuter.execute(secSP);

			/**
			 * Tarih ve zaman kontrolleri yapılır.
			 */
			if (StringUtils.isNotBlank(valorTarihi) && MKKDateTimeUtil.isBeforeDate(new MKKDateTime(valorTarihi), MKKDateTimeUtil.addDays(-minValorDayCount)))
				throw new KSPException(ErrorConstants.KTE01_errorCode, "", new String[] { Integer.toString(minValorDayCount) });

			if (StringUtils.isNotBlank(alisTarihi) && MKKDateTimeUtil.isAfterDate(new MKKDateTime(alisTarihi), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.KT140_errorCode, "Alış Tarihi güncel tarihten büyük olmamalıdır.");

			/**
			 * Üye türü aracı kuruluş olmalıdır.
			 */
			if (!senderMemberValidSP.getAsString("MBR_CLASS_CODE").equals(KSPConstants.ARACI_KURULUS)
					&& (!senderMemberValidSP.getAsString("MBR_ID").equals(KSPConstants.TAKASBANK_CODE)))
				throw new KSPException(ErrorConstants.KTE02_errorCode, "Üye türü yatırım kuruluşu olmalıdır.");

			if (!receiverMemberValidSP.getAsString("MBR_CLASS_CODE").equals(KSPConstants.ARACI_KURULUS)
					&& (!receiverMemberValidSP.getAsString("MBR_ID").equals(KSPConstants.TAKASBANK_CODE)))
				throw new KSPException(ErrorConstants.KTE02_errorCode, "Üye türü yatırım kuruluşu olmalıdır.");

			SP isinSp = new SP();
			isinSp.put("ISIN", isin);
			isinSp.put("MIC", mic);
			isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			String isinMicOid = ServiceExecuter.execute(isinSp).getAsString("ISIN_MIC_OID");
			spout.put("ISIN_MIC_OID", isinMicOid);
			/**
			 * OR50 ABS geçerlilik kontrolü yapılır.
			 */
			if (StringUtils.isEmpty(gonderenHesap)) {
				String senderMemberOid = DVPEUtil.call_ACCOUNT_GET_MEMBER(gonderenUye, "").getAsString("MBR_OID");
				
				String fromCsdAccIdOid = DVPEUtil.call_ACCOUNT_GET_MBRID_ACCNO(gonderenUye, gonderenHesap);
				SP controlSP = new SP();
				controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
				controlSP.put("MSG_TYPE", spin.getAsString("TYPE"));
				controlSP.put("USER_CODE", spin.getAsString("SENDER"));
				controlSP.put("FROM_MBR_ID_OID", senderMemberOid);
				controlSP.put("FROM_CSD_ACC_ID_OID", fromCsdAccIdOid);
				controlSP.put("ISIN_MIC_OID", isinMicOid);
				String rcvCsdAccIdOid = DVPEUtil.call_ACCOUNT_GET_MBRID_ACCNO(alanUye, alanHesap);
				String rcvMbrIdOid = DVPEUtil.call_ACCOUNT_GET_MEMBER(alanUye, "").getAsString("MBR_OID");
				controlSP.put("TO_MBR_ID_OID", rcvMbrIdOid);
				controlSP.put("TO_CSD_ACC_ID_OID", rcvCsdAccIdOid);
				ServiceExecuter.execute(controlSP);
			}
			/**
			 * Gönderen yada Alan hesap AKHATAP (AK Hata Portföy Hesabı) ise ve gönderen kurum ile alan kurum arasında acenta kurum ilişkisi olmalıdır.
			 */
			SP senderAccSP = new SP();

			if (StringUtils.isEmpty(gonderenUye)) {
				SP senderAccSPOut = null;
				senderAccSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				senderAccSP.put("MEMBER_ID", gonderenUye);
				senderAccSP.put("ACC_NO", gonderenHesap);
				senderAccSPOut = ServiceExecuter.execute(senderAccSP);
				senderAccSP.putAll(senderAccSPOut);
			}
			SP receiverAccSP = new SP();
			SP receiverAccSPOut = null;
			receiverAccSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			receiverAccSP.put("MEMBER_ID", alanUye);
			receiverAccSP.put("ACC_NO", alanHesap);
			receiverAccSPOut = ServiceExecuter.execute(receiverAccSP);
			receiverAccSP.putAll(receiverAccSPOut);

			/**
			 * Ektanım geçerlilik kontrolü yapılır.
			 */
			SP addDefCodeSP = new SP();
			SP addDefCodeSPout = null;
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", ekTanim);
			addDefCodeSP.put("USER_TYPE", userType);
			addDefCodeSP.put("MSG_TYPE", type);
			addDefCodeSP.put("MSG_FUNCTION", purpose);
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeSP.put("MBR_ID", gonderenUye);
			if (senderAccSP.existsAndNotBlank("ACC_CLASS"))
				addDefCodeSP.put("ACCOUNT_CLASS", senderAccSP.getAsString("ACC_CLASS"));
			addDefCodeSPout = ServiceExecuter.execute(addDefCodeSP);
			addDefCodeSP.putAll(addDefCodeSPout);
			spout.put("ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));

			String secClassCode = secSP.getAsString("SEC_CLASS_CODE");
			String secClasses = CacheUtil.getGeneralParamByKeyCode("KT131_SEC_CLASS_CODE", "").getKeyValue();
			String secClassCodes[] = secClasses.trim().split(",");
			if ((secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA))
					&& senderAccSP.existsAndNotBlank("ACC_CLASS") && !KSPConstants.YTL_HAVUZ_HESABI.equals(senderAccSP.getAsString("ACC_CLASS"))) {
				if (adet.scale() != 0)
					if ((adet.scale() == 1 && adet.unscaledValue().longValue() % 10 != 0) ||
							(adet.scale() == 2 && adet.unscaledValue().longValue() % 100 != 0) ||
							(adet.scale() == 3 && adet.unscaledValue().longValue() % 1000 != 0) ||
							(adet.scale() > 3))
						throw new KSPException(ErrorConstants.KT131_errorCode, "Virmanlanacak adet küsuratlı olamaz");

				if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valorTarihi), new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.MB002_errorCode, "Valör tarihi güncel tarihe eşit olmalıdır");
			}
			if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))
				throw new KSPException(ErrorConstants.SVE09_errorCode, "");

			if (!KSPConstants.MKK_KULLANICISI.equals(userType) && senderAccSP.existsAndNotBlank("ACC_CLASS") &&
					((!KSPConstants.YTL_HAVUZ_HESABI.equals(senderAccSP.getAsString("ACC_CLASS")) &&
							ArrayUtils.contains(secClassCodes, secClassCode)
							&& !KSPConstants.FON_DEPO_HESABI.equals(senderAccSP.getAsString("ACC_CLASS"))
							&& !KSPConstants.YTL_HAVUZ_HESABI.equals(senderAccSP.getAsString("ACC_CLASS"))))) {
				if (adet.scale() != 0)
					if ((adet.scale() == 1 && adet.unscaledValue().longValue() % 10 != 0)
							|| (adet.scale() == 2 && adet.unscaledValue().longValue() % 100 != 0)
							|| (adet.scale() == 3 && adet.unscaledValue().longValue() % 1000 != 0) || (adet.scale() > 3))
						throw new KSPException(ErrorConstants.KT131_errorCode, "Virmanlanacak adet küsuratlı olamaz");
			}
			if (StringUtils.isNotBlank(vergiNo) && vergiNo.length() != 10 && vergiNo.length() != 11) {
				throw new KSPException(ErrorConstants.KT105_errorCode, "");
			}

			if (alisMaliyeti.compareTo(new BigDecimal(0)) != 0) {
				if (alisMaliyeti.compareTo(new BigDecimal(0)) < 0)
					throw new KSPException(ErrorConstants.KT111_errorCode, "");
			}

			if (vergiOrani.compareTo(new BigDecimal(0)) != 0) {
				if (vergiOrani.compareTo(new BigDecimal(0)) < 0)
					throw new KSPException(ErrorConstants.KT112_errorCode, "");
				if (vergiOrani.compareTo(new BigDecimal(100)) == 1)
					throw new KSPException(ErrorConstants.KT113_errorCode, "");
			}

			// Döviz kodu tanımlı olmalıdır

			Currency curr = new CurrencyModel().findByCurrencyCode(paraBirimi);
			if (curr == null) {
				throw new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil");
			}

			spout.put("CUR_CODE_OID", curr.getObjid());
			if (StringUtils.isNotBlank(oncelik)) {
				if (!(Integer.parseInt(oncelik) <= 99 &&
						Integer.parseInt(oncelik) >= 10)) {
					throw new KSPException(ErrorConstants.KT06_errorCode, "KT06");
				}
			}

		}
		catch (KSPException e1) {
			throw e1;
		}
		catch (Exception e) {
			throw new KSPException(e);
		}
		return spout;
	}
}