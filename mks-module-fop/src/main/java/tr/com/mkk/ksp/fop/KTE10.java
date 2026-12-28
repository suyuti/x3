package tr.com.mkk.ksp.fop;

import java.math.BigDecimal;
import java.util.HashSet;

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
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopOrderEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Fop)
public class KTE10 implements KSPConstants {

	/**
	 * FOP_NEW_TRANS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.FOP_NEW_TRANS)
	public SP processNewFopOrder(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		String msgIdOid = "";
		BigDecimal orderIndex = spin.get("ORDER_INDEX").toBigDecimal();

		try {
			session = HibernateUtil.getSession();
			msgIdOid = spin.getAsString("MESSAGE_OID");
			/**
			 * Yetki Kontrolü yapılır.
			 */
			SP privilage = new SP();

			int minValorDayCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("FOP_MIN_VALOR_DAY_COUNT", "30").getKeyValue());
			privilage.put("USER_CODE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID", spin.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER));

			FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			String islemTipi = spin.getAsString("GONDERIM_ALIM");
			String ekTanim = spin.getAsString("EK_TANIM");
			String isin = spin.getAsString("ISIN");
			BigDecimal adet = spin.get("ADET").toBigDecimal();
			String gonderenUye = spin.getAsString("GONDEREN_UYE");
			String gonderenHesap = spin.getAsString("GONDEREN_HESAP");
			String yatirimciRef = spin.getAsString("YATIRIMCI_REF");
			String alanUye = spin.getAsString("ALAN_UYE");
			String alanHesap = spin.getAsString("ALAN_HESAP");
			String oncelik = spin.getAsString("ONCELIK");
			String islemRef = spin.getAsString("ISLEM_REF");
			String vergiNo = spin.getAsString("VERGI_NO");
			String alisMaliyeti = spin.getAsString("ALIS_MALIYETI");
			String vergiOrani = spin.getAsString("VERGI_ORANI");
			String parcali = spin.getAsString("PARCALI");
			String valorTarihi = spin.getAsString("TAKAS_TARIHI");
			String alisTarihi = spin.getAsString("ALIS_TARIHI");
			String islemTarihi = spin.getAsString("ISLEM_TARIHI");
			String transferNedeni = spin.getAsString("TRANSFER_NEDENI");
			boolean flagExternal = spin.get("INTEXT_FLAG").toString().equals(FOP_EXTERNAL_FLAG);
			String takasYeri = "";
			String fop95P = "";
			String fop97A = "";

			boolean islemTipiSeller = islemTipi.equals(FOP_MSG_TYPE_SELLER);
			boolean islemTipiBuyer = islemTipi.equals(FOP_MSG_TYPE_BUYER);
			String fopExtMbrId = islemTipiSeller ? alanUye : gonderenUye;
			String fopExtSubMbrId = islemTipiSeller ? gonderenUye : alanUye;

			if (flagExternal) {
				String extMbrId = islemTipiSeller ? gonderenUye : alanUye;
				takasYeri = spin.getAsString("TAKAS_YERI");
				fop95P = spin.getAsString("FOP_95P");
				fop97A = spin.getAsString("FOP_97A");

				String mbrBicCode = FopUtil.getMbrBicCode(FopUtil.call_ACCOUNT_GET_MEMBER(extMbrId, "").getAsString("MBR_OID"), FopConstants.CB_FLAG_C);
				if (StringUtils.isNotEmpty(mbrBicCode)) {
					if (mbrBicCode.length() == 8) {
						if (FopUtil.getFopBicCode(mbrBicCode, null) == null) {
							throw new KSPException(ErrorConstants.KTE69_errorCode,
									"Gönderen veya Alan Üyenin MbrBicCode tablosunda tanımlı bicCode değeri, FopBicCode tablosunda tanımlı olmalıdır.");
						}
					}
					else if (mbrBicCode.length() == 11) {
						String bicCode = mbrBicCode.substring(0, 8);
						String branchCode = mbrBicCode.substring(8);
						if (FopUtil.getFopBicCode(bicCode, branchCode) == null) {
							throw new KSPException(ErrorConstants.KTE69_errorCode,
									"Gönderen veya Alan Üyenin MbrBicCode tablosunda tanımlı bicCode değeri, FopBicCode tablosunda tanımlı olmalıdır.");
						}
					}
				}
				if (StringUtils.isNotEmpty(fop95P)) {
					if (fop95P.length() == 11) {
						String bicCode = fop95P.substring(0, 8);
						String branchCode = fop95P.substring(8);
						if (FopUtil.getFopBicCode(bicCode, branchCode) == null) {
							throw new KSPException(ErrorConstants.KTE71_errorCode, "95P alanında girilen değer FopBicCode tablosunda tanımlı olmalıdır.");
						}
					}
					else
						throw new KSPException(ErrorConstants.KTE72_errorCode, "BicCode 11 karakterli olmalıdır.");
				}
			}
			/*
			 * if (flagExternal && StringUtils.isNotEmpty(fop95P) && FopUtil.getFopExtAccForExtMbrBic(fop95P) == null) { throw new KSPException(ErrorConstants.KTE57_errorCode,
			 * "95P alanında girilen değer FopExtAcc tablosunda tanımlı olmalıdır."); }
			 */

			doFopCommonCheck(spin);

			String serbSubAccOid = FopUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			String gonderenUyeOid = null;
			SP gonderenUyeSP = FopUtil.call_ACCOUNT_GET_MEMBER(gonderenUye, "");
			if (gonderenUyeSP.existsKey("MBR_OID"))
				gonderenUyeOid = gonderenUyeSP.getAsString("MBR_OID");

			String sdrMemberOid = (flagExternal && islemTipiBuyer) ? "" : gonderenUyeOid;

			String alanUyeOid = null;
			SP alanUyeSP = FopUtil.call_ACCOUNT_GET_MEMBER(alanUye, "");
			if (alanUyeSP.existsKey("MBR_OID"))
				alanUyeOid = alanUyeSP.getAsString("MBR_OID");

			String rcvMemberOid = (flagExternal && islemTipiSeller) ? "" : alanUyeOid;

			String addDefCodeOid = FopUtil.getAddDefOid(ekTanim);
			String senderAccOid = (flagExternal && islemTipiBuyer) ? "" : FopUtil.call_ACCOUNT_GET_MBRID_ACCNO(gonderenUye, gonderenHesap);
			String receiverAccOid = (flagExternal && islemTipiSeller) ? "" : FopUtil.call_ACCOUNT_GET_MBRID_ACCNO(alanUye, alanHesap);
			String isinMicOid = "";
			if (FopUtil.getIsinMicOid(isin, "").existsKey("ISIN_MIC_OID"))
				isinMicOid = FopUtil.getIsinMicOid(isin, "").getAsString("ISIN_MIC_OID");
			else
				throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { "", isin });

			if (!islemRef.startsWith(spin.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER)))
				throw new KSPException(ErrorConstants.KTE04_errorCode, "İşlem referansı, sisteme bağlanan üye kodu ile başlamalıdır.");

			if (FopUtil.isRefUsed(islemRef))
				throw new KSPException(ErrorConstants.KTE03_errorCode, "İşlem referansı daha önce kullanılmamış olmalıdır.");

			if (FopUtil.isRefUsedInSameDayEntry(islemRef))
				throw new KSPException(ErrorConstants.KTE03_errorCode, "İşlem referansı daha önce kullanılmamış olmalıdır.");

			if (islemTipiSeller) {
				if (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(gonderenHesap) || StringUtils.isEmpty(isin)
						|| StringUtils.isEmpty(ekTanim)
						|| StringUtils.isEmpty(alanUye) || StringUtils.isEmpty(alanHesap) || StringUtils.isEmpty(valorTarihi) ||
						StringUtils.isEmpty(transferNedeni) || StringUtils.isEmpty(oncelik) || StringUtils.isEmpty(islemRef)
						|| adet.compareTo(new BigDecimal(0)) == 0)
					throw new KSPException(ErrorConstants.KTE18_errorCode, "KTE18");

				if (!gonderenUye.equals(spin.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER)))
					throw new KSPException(ErrorConstants.KTE35_errorCode, "");
			}
			else {
				if (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(isin) || StringUtils.isEmpty(ekTanim)
						|| StringUtils.isEmpty(alanUye) || StringUtils.isEmpty(alanHesap) || StringUtils.isEmpty(valorTarihi) ||
						StringUtils.isEmpty(islemRef) || adet.compareTo(new BigDecimal(0)) == 0)
					throw new KSPException(ErrorConstants.KTE19_errorCode, "KTE19");

				if (StringUtils.isNotBlank(yatirimciRef) || StringUtils.isNotBlank(transferNedeni) || StringUtils.isNotBlank(vergiNo)
						|| StringUtils.isNotBlank(vergiOrani) || StringUtils.isNotBlank(oncelik)
						|| StringUtils.isNotBlank(alisMaliyeti) || StringUtils.isNotBlank(alisTarihi))
					throw new KSPException(ErrorConstants.KTE48_errorCode, "KTE48");

				if (!alanUye.equals(spin.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER)))
					throw new KSPException(ErrorConstants.KTE35_errorCode, "");

				if (!adet.toString().matches("([0-9]{1,11})([.][0-9]{1,3})?"))
					throw new KSPException(ErrorConstants.KTE42_errorCode, "KTE42");

			}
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
			MKKDateTime expiryDate = MKKDateTimeUtil.addDays(new MKKDateTime(valorTarihi), minValorDayCount);
			if (!flagExternal)
				foe.setLatestExpiryDate(MKKDateTimeUtil.parseMKKDateFormattedString(expiryDate.toString()));
			else
				foe.setLatestExpiryDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(valorTarihi).toString()));
			foe.setMemberPriority(oncelik);
			foe.setMsgChannel(spin.getAsString("MSG_CHANNEL"));
			foe.setMsgIdOid(msgIdOid);
			foe.setOpStat(FopConstants.OP_STAT_GR);
			foe.setOrderSeqNo(orderIndex.toString());
			foe.setPieceTransfer(parcali);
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
			if (StringUtils.isNotBlank(islemTarihi))
				foe.setTradeDate(MKKDateTimeUtil.parseMKKDateFormattedString(islemTarihi));
			foe.setTransferAmount(adet);
			foe.setTransferReason(transferNedeni);
			foe.setFopMsgRef(islemRef);

			if (flagExternal) {
				if (islemTipiBuyer)
					foe.setAccExtIdOid(FopUtil.getFopExtAccForExtMember(fopExtMbrId, gonderenHesap).getObjid());
				else if (islemTipiSeller)
					foe.setAccExtIdOid(FopUtil.getFopExtAccForExtMember(fopExtMbrId, alanHesap).getObjid());
				foe.setSubAccExtCodeOid(FopUtil.getFopExtSubAccForExtMember(fopExtSubMbrId).getObjid());
				foe.setPlaceOfSettlExt(takasYeri);
				foe.setFop95P(fop95P);
				foe.setFop97A(fop97A);
				foe.setIntExtFlag(FOP_EXTERNAL_FLAG);
			}
			else {
				foe.setIntExtFlag(FOP_INTERNAL_FLAG);
			}

			session.save(foe);
			session.flush();

			FopUtil.call_NOTIFICATION(spin,
					orderIndex.toString(),
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			if (spin.existsKey("FROM_CSV")) {
				if (spin.get("FROM_CSV").toBoolean()) {
					String csvRow = spin.getAsString("CSV_ROW");
					FopUtil.createCSVLog(msgIdOid, orderIndex.toString(), csvRow, ErrorConstants._0000_errorCode, false);
				}
			}

			// KT10 mesaji ekrandan mı geliyor?
			if (spin.existsKey(FopConstants.KT_MSG_CHANNEL)) {
				if (spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(String.valueOf(BaseConstants.CHANNEL_SCREEN))) {
					spin.put(FopConstants.KT_NO_NOTIFICATION, true);
				}
			}

			// Mesajı gönderenin mesajı onaylamaya yetkisi varmı ???
			// Mesajı onaylamaya yetkisi varsa onaylamaya devam edilecek..
			SP privConfirm = new SP();

			privConfirm.put("USER_CODE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER));
			privConfirm.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
			privConfirm.put("MSG_PURPOSE", FopConstants.PURPOSE_APPROVE_FOP_TRANSFER);
			privConfirm.put("MBR_ID", spin.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER));

			try {
				FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privConfirm);
				SP orderSP = new SP();
				orderSP.putAll(spin);
				orderSP.remove("MSG_FUNCTION_OID");
				orderSP.put("PURPOSE", FopConstants.PURPOSE_APPROVE_FOP_TRANSFER);
				orderSP.put("OBJID", foe.getObjid());
				orderSP.put("ISLEM_TIPI", FopConstants.OP_STAT_GR);
				orderSP.put("AUTOM_CONFIRM", true);
				orderSP.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_SCREEN);
				orderSP.setServiceName(MksServiceEnum.FOP_APPROVE_TRANS);
				ServiceExecuter.execute(orderSP);
			}
			catch (KSPException e) {
				if (e.getCode().equals(ErrorConstants.MY04_errorCode) || e.getCode().equals(ErrorConstants.KTE28_errorCode)) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					spOut.put("ERROR_CODE", e.getCode());
					FopUtil.call_NOTIFICATION(spin,
							spin.existsAndNotBlank("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "0",
							e.getCode(),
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
					FopUtil.createCSVLog(msgIdOid, orderIndex.toString(), csvRow, new KSPException(e).getCode(), true);
				}
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spOut;
	}

	public static SP doFopCommonCheck(SP spin) throws KSPException {
		SP message = new SP();
		try {
			int minValorDayCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("FOP_MIN_VALOR_DAY_COUNT", "30").getKeyValue());
			String userType = spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE);
			String ekTanim = spin.getAsString("EK_TANIM");
			String isin = spin.getAsString("ISIN");
			BigDecimal adet = spin.get("ADET").toBigDecimal();
			String gonderenUye = spin.getAsString("GONDEREN_UYE");
			String gonderenHesap = spin.getAsString("GONDEREN_HESAP");
			String alanUye = spin.getAsString("ALAN_UYE");
			String alanHesap = spin.getAsString("ALAN_HESAP");
			String vergiNo = spin.getAsString("VERGI_NO");
			String alisMaliyeti = spin.getAsString("ALIS_MALIYETI");
			String transferNedeni = spin.getAsString("TRANSFER_NEDENI");
			String vergiOrani = spin.getAsString("VERGI_ORANI");
			String valorTarihi = spin.getAsString("TAKAS_TARIHI");
			String alisTarihi = spin.getAsString("ALIS_TARIHI");
			String islemTarihi = spin.getAsString("ISLEM_TARIHI");
			String oncelik = spin.getAsString("ONCELIK");
			String gonderimAlim = spin.getAsString("GONDERIM_ALIM");
			String intExtFlag = spin.get("INTEXT_FLAG").toString();
			String controlMember = "";
			boolean flagExternal = intExtFlag.equals(FOP_EXTERNAL_FLAG);
			boolean islemTipiSeller = gonderimAlim.equals(FOP_MSG_TYPE_SELLER);
			boolean islemTipiBuyer = gonderimAlim.equals(FOP_MSG_TYPE_BUYER);
			boolean flagExternalAndMsg578 = flagExternal && spin.existsKey("HEADER_MSG_TYPE")
					&& spin.getAsString("HEADER_MSG_TYPE").equals(MSG_TYPE_578);

			String mic = "";
			SP isinSP = FopUtil.getIsinMicOid(isin, "");
			if (isinSP.existsKey("MIC"))
				mic = isinSP.getAsString("MIC");
			else
				throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { "", isin });

			if (gonderimAlim.equals(FOP_MSG_TYPE_SELLER)) {
				if (!StringUtils.equals(KSPConstants.TRANSFER_REASON_DEVIR, transferNedeni)
						&& !StringUtils.equals(KSPConstants.TRANSFER_REASON_HIBE, transferNedeni)
						&& !StringUtils.equals(KSPConstants.TRANSFER_REASON_TAV, transferNedeni)
						&& !StringUtils.equals(KSPConstants.TRANSFER_REASON_MIRAS, transferNedeni)
						&& !StringUtils.equals(KSPConstants.TRANSFER_REASON_TEMINAT, transferNedeni)
						&& !StringUtils.equals(KSPConstants.TRANSFER_REASON_TEMINAT_IADE, transferNedeni)
				        && !StringUtils.equals(KSPConstants.TRANSFER_REASON_MEVZUAT, transferNedeni)
				        && !FopUtil.isTransReasonOdunc(transferNedeni))
					throw new KSPException(ErrorConstants.KTE27_errorCode, "KTE27");
			}

			if (StringUtils.isNotBlank(oncelik)) {
				if (!(Integer.parseInt(oncelik) <= 99 &&
						Integer.parseInt(oncelik) >= 10)) {
					throw new KSPException(ErrorConstants.KT06_errorCode, "KT06");
				}
			}

			SP senderMemberValidSP = new SP();

			if (!flagExternal || (flagExternal && islemTipiSeller)) { // Gönderen
																		// Üye
																		// ve
																		// hesap
																		// Geçerlilik
																		// Kontrolü
																		// yapılır.
				controlMember = flagExternalAndMsg578 ? alanUye : gonderenUye;
				SP senderMemberValidSPout = null;
				senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				senderMemberValidSP.put("MEMBER_ID", controlMember);
				senderMemberValidSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
				senderMemberValidSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
				senderMemberValidSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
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

				if (!StringUtils.isEmpty(gonderenHesap)) { // işlem external ve
															// mesaj ile gelince
															// alan ve gönderen
															// hesap boş oluyor.
					SP senderAccountSP = new SP();
					SP senderAccountSPout = null;
					senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
					senderAccountSP.put("MEMBER_ID", controlMember);
					senderAccountSP.put("ACC_NO", gonderenHesap);
					senderAccountSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
					senderAccountSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
					senderAccountSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
					senderAccountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
					try {
						senderAccountSPout = ServiceExecuter.execute(senderAccountSP);
					}
					catch (KSPException e) {
						if (spin.existsKey("FOP_MSG_CHANNEL") && spin.getAsString("FOP_MSG_CHANNEL").equals(FOP_MSG_CHANNEL_MOM)) {
							throw new KSPException(ErrorConstants.OR46_errorCode, "", new String[] { e.getCode(), e.getMessage() });
						}
						if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, gonderenHesap)
								&& (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
							MkkLogger.log(MkkLevel.INFO, null, e);
						}
						else
							throw e;
					}
					senderAccountSP.putAll(senderAccountSPout);
				}
			}

			SP receiverMemberValidSP = new SP();

			if (!flagExternal || (flagExternal && islemTipiBuyer)) { // Alan Üye
																		// ve
																		// hesap
																		// geçerlilik
																		// kontrolü
																		// yapılır.
				controlMember = flagExternalAndMsg578 ? gonderenUye : alanUye;
				SP receiverMemberValidSPout = null;
				receiverMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				receiverMemberValidSP.put("MEMBER_ID", controlMember);
				receiverMemberValidSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
				receiverMemberValidSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
				receiverMemberValidSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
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

				if (!StringUtils.isEmpty(alanHesap)) { // işlem external ve
														// mesaj ile gelince
														// alan ve gönderen
														// hesap boş oluyor.
					SP receiverAccountSP = new SP();
					SP receiverAccountSPout = null;
					receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
					receiverAccountSP.put("MEMBER_ID", controlMember);
					receiverAccountSP.put("ACC_NO", alanHesap);
					receiverAccountSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
					receiverAccountSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
					receiverAccountSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
					receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);

					try {
						receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
					}
					catch (KSPException e) {
						if (spin.existsKey("FOP_MSG_CHANNEL") && spin.getAsString("FOP_MSG_CHANNEL").equals(FOP_MSG_CHANNEL_MOM)) {
							throw new KSPException(ErrorConstants.OR46_errorCode, "", new String[] { e.getCode(), e.getMessage() });
						}
						if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, alanHesap)
								&& (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
							MkkLogger.log(MkkLevel.INFO, null, e);
						}
						else
							throw e;
					}
					receiverAccountSP.putAll(receiverAccountSPout);
				}
			}
			/**
			 * ISIN MIC Geçerlilik kontrolü yapılır.
			 */
			SP securitySP = new SP();
			SP securitySPout = null;
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", isin);
			securitySP.put("MIC", mic);
			securitySP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));

			if (spin.existsKey("FOP_MSG_CHANNEL") && spin.getAsString("FOP_MSG_CHANNEL").equals(FOP_MSG_CHANNEL_MOM)) {
				try {
					securitySPout = ServiceExecuter.execute(securitySP);
				}
				catch (KSPException e) {
					throw new KSPException(ErrorConstants.OR40_errorCode, "", new String[] { e.getCode(), e.getMessage() });
				}
			}
			else {
				securitySPout = ServiceExecuter.execute(securitySP);
			}

			securitySP.putAll(securitySPout);

			SP secSP = new SP();
			secSP.put("ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
			secSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
			secSP = ServiceExecuter.execute(secSP);

			/**
			 * Tarih ve zaman kontrolleri yapılır.
			 */
			if (StringUtils.isNotBlank(valorTarihi) && MKKDateTimeUtil.isBeforeDate(new MKKDateTime(valorTarihi), MKKDateTimeUtil.addDays(-minValorDayCount)))
				throw new KSPException(ErrorConstants.KTE01_errorCode, "", new String[] { Integer.toString(minValorDayCount) });

			if (StringUtils.isNotBlank(alisTarihi) && MKKDateTimeUtil.isAfterDate(new MKKDateTime(alisTarihi), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.KT140_errorCode, "Alış Tarihi güncel tarihten büyük olmamalıdır.");

			if (StringUtils.isNotBlank(islemTarihi) && !MKKDateTimeUtil.isEqualsDate(new MKKDateTime(islemTarihi), new MKKDateTime(islemTarihi)))
				throw new KSPException(ErrorConstants.T084_errorCode, "Tarih bilgisi hatalı");

			/**
			 * Üye türü aracı kuruluş olmalıdır.
			 */
			if (!flagExternal && (!senderMemberValidSP.getAsString("MBR_CLASS_CODE").equals(KSPConstants.ARACI_KURULUS)
					&& (!senderMemberValidSP.getAsString("MBR_ID").equals(KSPConstants.TAKASBANK_CODE))))
				throw new KSPException(ErrorConstants.KTE02_errorCode, "Üye türü aracı kuruluş olmalıdır.");

			if (!flagExternal && (!receiverMemberValidSP.getAsString("MBR_CLASS_CODE").equals(KSPConstants.ARACI_KURULUS)
					&& (!receiverMemberValidSP.getAsString("MBR_ID").equals(KSPConstants.TAKASBANK_CODE))))
				throw new KSPException(ErrorConstants.KTE02_errorCode, "Üye türü aracı kuruluş olmalıdır.");

			SP isinSp = new SP();
			isinSp.put("ISIN", isin);
			isinSp.put("MIC", mic);
			isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			String isinMicOid = ServiceExecuter.execute(isinSp).getAsString("ISIN_MIC_OID");
			SP spSecClass = FopUtil.call_SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID(isinMicOid);
			/**
			 * OR50 ABS geçerlilik kontrolü yapılır.
			 */
			if (!flagExternal) {
				String senderMemberOid = null;
				SP senderMemberSP = FopUtil.call_ACCOUNT_GET_MEMBER(gonderenUye, "");
				if (senderMemberSP.existsKey("MBR_OID"))
					senderMemberOid = senderMemberSP.getAsString("MBR_OID");
				

				String fromCsdAccIdOid = FopUtil.call_ACCOUNT_GET_MBRID_ACCNO(gonderenUye, gonderenHesap);

				SP controlSP = new SP();
				controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
				controlSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
				controlSP.put("USER_CODE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER));
				controlSP.put("FROM_MBR_ID_OID", senderMemberOid);
				controlSP.put("FROM_CSD_ACC_ID_OID", fromCsdAccIdOid);
				controlSP.put("ISIN_MIC_OID", isinMicOid);
				String rcvCsdAccIdOid = FopUtil.call_ACCOUNT_GET_MBRID_ACCNO(alanUye, alanHesap);
				String rcvMbrIdOid = null;
				SP rcvMbrIdSP = FopUtil.call_ACCOUNT_GET_MEMBER(alanUye, "");
				if (rcvMbrIdSP.existsKey("MBR_OID"))
					rcvMbrIdOid = rcvMbrIdSP.getAsString("MBR_OID");

				controlSP.put("TO_MBR_ID_OID", rcvMbrIdOid);
				controlSP.put("TO_CSD_ACC_ID_OID", rcvCsdAccIdOid);
				controlSP.put("TRANSFER_REASON", transferNedeni);
				ServiceExecuter.execute(controlSP);

				if (spSecClass.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_EUS) && !KSPConstants.MKK_KULLANICISI.equals(userType)) { // Bknz: MKS2-6879
					SP spToInv = FopUtil.call_ACCOUNT_GET_INVESTOR_BY_ACC_OID(rcvCsdAccIdOid);
					SP spFromInv = FopUtil.call_ACCOUNT_GET_INVESTOR_BY_ACC_OID(fromCsdAccIdOid);
					if (spFromInv.getSize("LIST") == spToInv.getSize("LIST")) {
						String fromInv;
						String toInv;
						HashSet invSet = new HashSet();
						for (int i = 0; i < spFromInv.getSize("LIST"); i++) {
							fromInv = spFromInv.getAsString("LIST", i, "REG_NO");
							invSet.add(fromInv);
						}
						for (int i = 0; i < spToInv.getSize("LIST"); i++) {
							toInv = spToInv.getAsString("LIST", i, "REG_NO");
							if (invSet.add(toInv)) {
								throw new KSPException(ErrorConstants.KT146_errorCode,
										"Kıymet sınıfı 'EUS' ise gönderen ve alan hesapların yatırımcıları aynı olmalıdır.");
							}
						}
					}
					else
						throw new KSPException(ErrorConstants.KT146_errorCode,
								"Kıymet sınıfı 'EUS' ise gönderen ve alan hesapların yatırımcıları aynı olmalıdır.");
				}
			}
			/**
			 * Gönderen yada Alan hesap AKHATAP (AK Hata Portföy Hesabı) ise ve gönderen kurum ile alan kurum arasında acenta kurum ilişkisi olmalıdır.
			 */
			SP senderAccSP = new SP();
			SP senderAccSPOut = null;
			senderAccSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			senderAccSP.put("MEMBER_ID", gonderenUye);
			senderAccSP.put("ACC_NO", gonderenHesap);

			senderAccSPOut = ServiceExecuter.execute(senderAccSP);
			senderAccSP.putAll(senderAccSPOut);

			SP receiverAccSP = new SP();
			SP receiverAccSPOut = null;
			receiverAccSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			receiverAccSP.put("MEMBER_ID", alanUye);
			receiverAccSP.put("ACC_NO", alanHesap);

			receiverAccSPOut = ServiceExecuter.execute(receiverAccSP);
			receiverAccSP.putAll(receiverAccSPOut);

			if (!flagExternal && ((senderAccSP.existsAndNotBlank("ACC_CLASS")
					&& senderAccSP.getAsString("ACC_CLASS").equals(KSPConstants.AK_HATA_PORTFOY_HESABI)))) {

				SP isPolicy = new SP();

				isPolicy.put("MEMBER_OID", receiverMemberValidSP.getAsString("MBR_OID"));
				isPolicy.put("CUST_MEMBER_OID", senderMemberValidSP.getAsString("MBR_OID"));
				isPolicy.put("OPERATOR_ACC_OID", "");
				isPolicy.setServiceName(MksServiceEnum.ACCOUNT_GET_CUST_SETT_POOL_ACC);
				isPolicy = ServiceExecuter.execute(isPolicy);
				if (isPolicy.isEmpty()) {
					isPolicy = new SP();
					isPolicy.put("MEMBER_OID", senderMemberValidSP.getAsString("MBR_OID"));
					isPolicy.put("CUST_MEMBER_OID", receiverMemberValidSP.getAsString("MBR_OID"));
					isPolicy.put("OPERATOR_ACC_OID", "");
					isPolicy.setServiceName(MksServiceEnum.ACCOUNT_GET_CUST_SETT_POOL_ACC);
					isPolicy = ServiceExecuter.execute(isPolicy);
					if (isPolicy.isEmpty()) {
						throw new KSPException(ErrorConstants.KT62_errorCode, "");
					}
				}
				isPolicy = null;
			}

			/**
			 * Gönderen ya da alan hesap no DBDEPO (Hesap Sınıfı : 29) olmamalıdır.
			 */

			if (!flagExternal
					&& ((senderAccSP.existsAndNotBlank("ACC_CLASS") && senderAccSP.getAsString("ACC_CLASS").equals(KSPConstants.DIBS_DEPO_HESABI))))
				throw new KSPException(ErrorConstants.KT130_errorCode,
						"Gönderen ya da alan hesap no DBDEPO (Hesap Sınıfı : 29) ise gönderen ve alan kurum aynı olmalıdır");

			if ((!flagExternal || (flagExternal && islemTipiSeller))
					&& (senderAccSP.existsAndNotBlank("ACC_CLASS") && KSPConstants.FON_DEPO_HESABI.equals(senderAccSP.getAsString("ACC_CLASS"))
			                && !"F44".equals(isinSp.getAsString("DET_CLASS_CODE")))) {
				throw new KSPException(ErrorConstants.KT142_errorCode, "");
			}

			/**
			 * Ektanım geçerlilik kontrolü yapılır.
			 */
			if (!flagExternal) {
				SP addDefCodeSP = new SP();
				SP addDefCodeSPout = null;
				addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
				addDefCodeSP.put("ADD_DEF_CODE", ekTanim);
				addDefCodeSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
				addDefCodeSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
				addDefCodeSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
				addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
				addDefCodeSP.put("MBR_ID", gonderenUye);
				if (senderAccSP.existsAndNotBlank("ACC_CLASS"))
					addDefCodeSP.put("ACCOUNT_CLASS", senderAccSP.getAsString("ACC_CLASS"));
				addDefCodeSPout = ServiceExecuter.execute(addDefCodeSP);
				addDefCodeSP.putAll(addDefCodeSPout);
			}

			String secClassCode = secSP.getAsString("SEC_CLASS_CODE");
			String secClasses = CacheUtil.getGeneralParamByKeyCode(FopConstants.GENERAL_PARAM_KT131_SEC_CLASS_CODE, "").getKeyValue();
			String secClassCodes[] = secClasses.trim().split(",");

			if ((secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA))
					&& senderAccSP.existsAndNotBlank("ACC_CLASS") && !KSPConstants.YTL_HAVUZ_HESABI.equals(senderAccSP.getAsString("ACC_CLASS"))) {
				if (adet.scale() != 0)
					if ((adet.scale() == 1 && adet.unscaledValue().longValue() % 10 != 0) ||
							(adet.scale() == 2 && adet.unscaledValue().longValue() % 100 != 0) ||
							(adet.scale() == 3 && adet.unscaledValue().longValue() % 1000 != 0) ||
							(adet.scale() > 3))
						throw new KSPException(ErrorConstants.KT131_errorCode, "Virmanlanacak adet küsuratlı olamaz");

				if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) && !MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valorTarihi), new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.MB002_errorCode, "Valör tarihi güncel tarihe eşit olmalıdır");
			}

			if (!KSPConstants.MKK_KULLANICISI.equals(userType) && senderAccSP.existsAndNotBlank("ACC_CLASS") &&
					((!KSPConstants.YTL_HAVUZ_HESABI.equals(senderAccSP.getAsString("ACC_CLASS")) &&
							ArrayUtils.contains(secClassCodes, secClassCode)
							&& !KSPConstants.FON_DEPO_HESABI.equals(senderAccSP.getAsString("ACC_CLASS"))
							&& !KSPConstants.YTL_HAVUZ_HESABI.equals(senderAccSP.getAsString("ACC_CLASS"))))) {
				if (adet.scale() != 0)
					if ((adet.scale() == 1 && adet.unscaledValue().longValue() % 10 != 0) ||
							(adet.scale() == 2 && adet.unscaledValue().longValue() % 100 != 0) ||
							(adet.scale() == 3 && adet.unscaledValue().longValue() % 1000 != 0) ||
							(adet.scale() > 3))
						throw new KSPException(ErrorConstants.KT131_errorCode, "Virmanlanacak adet küsuratlı olamaz");
			}

			String digit = "";
			SP isinMicSP = new SP();
			isinMicSP.put("ISIN", isin);
			isinMicSP.put("MIC", mic);
			isinMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMicOid = ServiceExecuter.execute(isinMicSP).getAsString("ISIN_MIC_OID");
			SP crossListingIsinSP = new SP();
			crossListingIsinSP.setServiceName(MksServiceEnum.GET_CROSS_LIST_ISIN_BY_ISINMICOID);
			crossListingIsinSP.put("ISIN_MIC_OID", isinMicOid);
			crossListingIsinSP = ServiceExecuter.execute(crossListingIsinSP);
			if (!crossListingIsinSP.isEmpty()) {
				digit = crossListingIsinSP.getAsString("DIGIT");
				if (KSPConstants.DIGIT_SIFIR.equals(digit)) {
					if ((adet.scale() == 1 && adet.unscaledValue().longValue() % 10 != 0) ||
							(adet.scale() == 2 && adet.unscaledValue().longValue() % 100 != 0) ||
							(adet.scale() == 3 && adet.unscaledValue().longValue() % 1000 != 0) ||
							(adet.scale() > 3)) {
						throw new KSPException(ErrorConstants.KT143_errorCode,
								"Cross_Listing_Isins tablosunda kıymetin digit alanı '0' ise küsüratlı işlem yapılamaz.");
					}
				}
			}

			if (StringUtils.isNotBlank(vergiNo) && vergiNo.length() != 10 && vergiNo.length() != 11) {
				throw new KSPException(ErrorConstants.KT105_errorCode, "");
			}

			if (StringUtils.isNotBlank(alisMaliyeti)) {
				if (new BigDecimal(alisMaliyeti).compareTo(new BigDecimal(0)) < 0)
					throw new KSPException(ErrorConstants.KT111_errorCode, "");
			}

			if (StringUtils.isBlank(spin.getAsString("ADET"))) {
				throw new KSPException(ErrorConstants.TM06_errorCode, "Transfer miktarı tanımlı olmalıdır.");
			}

			if (StringUtils.isNotBlank(vergiOrani)) {
				if (new BigDecimal(vergiOrani).compareTo(new BigDecimal(0)) < 0)
					throw new KSPException(ErrorConstants.KT112_errorCode, "");
				if (new BigDecimal(vergiOrani).compareTo(new BigDecimal(100)) == 1)
					throw new KSPException(ErrorConstants.KT113_errorCode, "");
			}
			if (adet.compareTo(new BigDecimal(0)) < 0)
				throw new KSPException(ErrorConstants.KT114_errorCode, "");

			if ((!flagExternal || (flagExternal && islemTipiBuyer)) && alanHesap.equals(KSPConstants.HESAP_AKYTLHES))
				throw new KSPException(ErrorConstants.KT116_errorCode, "");
			boolean SecClassCodeByf = spSecClass.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU) ? true : false;
			if (!flagExternal) {
				FopUtil.checkSenderAndReceiverAccountClasses(
						senderAccSP.existsAndNotBlank("ACC_CLASS") ? senderAccSP.getAsString("ACC_CLASS") : "", gonderenUye,
						senderAccSP.existsAndNotBlank("CH_MBR_CODE") ? senderAccSP.getAsString("CH_MBR_CODE") : "",
						receiverAccSP.existsAndNotBlank("ACC_CLASS") ? receiverAccSP.getAsString("ACC_CLASS") : "",
						receiverAccSP.existsAndNotBlank("MEMBER_ID") ? receiverAccSP.getAsString("MEMBER_ID") : "",
						receiverAccSP.existsAndNotBlank("CH_MBR_CODE") ? receiverAccSP.getAsString("CH_MBR_CODE") : "", transferNedeni,
						KSPConstants.SERBEST, KSPConstants.SERBEST, userType, SecClassCodeByf, senderAccSP.getAsString("ACC_NO"),
				        receiverAccSP.getAsString("ACC_NO"), spSecClass.getAsString("SEC_CLASS_CODE"));
				FopUtil.controlOmniBus(spin.getAsString("SENDER"), senderAccSP.getAsStringNotFound("ACC_OID"), receiverAccSP.getAsStringNotFound("ACC_OID"), isin, false);
			}
		}
		catch (Exception e1) {
			ExceptionHandler.throwException(e1);
		}
		return message;
	}
}