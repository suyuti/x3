package tr.com.mkk.ksp.rightusing;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REFERENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SALE_PLACE;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.UnusedShareDels;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


/**
 * Kullanılmayan Payların İptali ile ilgili fonksiyonları içerir
 * 
 * @author hpekgoz
 */
@Component(name = MksComponent.RightUsing)
public class HK46 {

	/**
	 * <b>Servis adi: </b>MKK_HK_46_PROCESS_NEW <br>
	 * <b>Amac: </b>Kullanılmayan Pay İptali Giriş İşlemini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK46 Giriş <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_46_PROCESS_NEW)
	public SP processOrderNew(SP spIn) throws KSPException {

		String isin = spIn.getAsString("RU_ISIN");
		String mic = spIn.getAsString("RU_MIC");
		String addDefCode = spIn.getAsString("RU_ADD_DEF");
		String mbrId = spIn.getAsString("RU_MBR_ID");
		BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();
		Boolean limitIncreaseCancelFlag = spIn.get("LIMIT_INCREASE_CANCEL_FLAG").toBoolean();
		String lmtIssueSubLimitSpanRefNo = spIn.getAsString("LMT_ISSUE_SUB_LIMIT_SPAN_REF_NO");

		SP spOut = null;
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			// Hak Kullandirim Kontrolu
			SP spSendParams = new SP();
			spSendParams.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			spSendParams.put("MSG_FUNCTION", spIn.getAsString("PURPOSE"));
			spSendParams.put("MIC_CODE", mic);
			spSendParams.put("MEMBER_ID", mbrId);
			spSendParams.put("USER_TYPE", KSPConstants.MKK);
			spSendParams.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			spSendParams.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);

			spOut = ServiceExecuter.execute(spSendParams);

			String isinMicOid = RightUsingUtil.getIsinMicOid(isin, mic);

			String addDefCodeOid = RightUsingUtil.getAddDefOid(addDefCode);

			String mbrIdOid = null;
			SP mbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			// Ihracci Uyenin 17 numarali havuz hesabinda bakiyesi olmalidir.
			String accOid = RightUsingUtil.getAccountOidByClass(mbrId, KSPConstants.IHRACCI_HAVUZ_HESABI);
			SP spBalances = RightUsingUtil.getAccountBalance(accOid, RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST), addDefCodeOid,
					isinMicOid);
			if (spBalances.isEmpty())
				throw new KSPException(ErrorConstants.B017_errorCode,
						"iii.	İhraçcı üyenin, ISIN + Ek tanım koduna ait 17 numaralı havuz hesabında bakiyesi olmalıdır");

			IsinsMic isinMic = session.get(IsinsMic.class, isinMicOid);
			
			if (!spIn.getAsString("MBR_ID").equals("MKK") && spIn.getAsString("ORG_CLASS").equals(KSPConstants.IHRACCI)) {
				if (!isinMic.getIsin().getDetClassCode().equals(KSPConstants.SECURITY_CLASS_CODE_HS))
					throw new KSPException(ErrorConstants.HK165_errorCode);
				if (addDefCode.equals("X"))
					throw new KSPException(ErrorConstants.HK166_errorCode);
			}

			SP secClassSP = new SP();
			secClassSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
			secClassSP.put("ISIN_MIC_OID", isinMicOid);
			secClassSP = ServiceExecuter.execute(secClassSP);
			String secClassCode = secClassSP.getAsString("SEC_CLASS_CODE");
			
			boolean isVarantAndLimitIncrease = secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT) && !limitIncreaseCancelFlag;
			
			if(isVarantAndLimitIncrease && StringUtils.isBlank(lmtIssueSubLimitSpanRefNo))
				throw new KSPException(ErrorConstants.HK201_errorCode, "Tertip Onay Referans No Dolu Olmalıdır.");

			RightUsingUtil.controlAndProcessLimits(mbrIdOid, amount, isinMicOid, null, RightUsingConstants.GIRIS, spIn.getAsString("MESSAGE_OID"), "");
			
			UnusedShareDels cancelAllotment = new UnusedShareDels();

			if (isVarantAndLimitIncrease && StringUtils.isNotBlank(lmtIssueSubLimitSpanRefNo)) {
				boolean isConfirmApprovalDateReferenceNo = isConfirmApprovalDateReferenceNo(lmtIssueSubLimitSpanRefNo, mbrIdOid, isinMic.getIsin().getSalePlace());

				if (isConfirmApprovalDateReferenceNo)
					cancelAllotment.setSubLimitSpanRefNo(lmtIssueSubLimitSpanRefNo);
				else
					throw new KSPException(ErrorConstants.HK202_errorCode, "Geçerli Tertip Onay Referans No Girilmelidir.");
			}

			String usdRefNo = RightUsingUtil.generateHK46ReferenceNo();
			cancelAllotment.setRefNo(usdRefNo);
			cancelAllotment.setAddDefCodeOid(addDefCodeOid);

			String memberOid = null;
			SP memberOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (memberOidSP.existsKey("MBR_OID"))
				memberOid = memberOidSP.getAsString("MBR_OID");

			cancelAllotment.setMbrIdOid(memberOid);
			cancelAllotment.setIsinMicOid(isinMicOid);
			cancelAllotment.setOpStat(RightUsingConstants.GIRIS);
			if (isinMic != null && isinMic.getIsin() != null
					&& !StringUtils.equals(isinMic.getIsin().getOdemeTuru(), KSPConstants.ODEME_TURU_TL)
					&& StringUtils.equals(RightUsingConstants.YURT_ICI, isinMic.getIsin().getSalePlace())) {
				if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
						|| secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK))
					cancelAllotment.setCurrAmount(amount.multiply(isinMic.getIsin().getIhracDovizKuru()));
			}
			cancelAllotment.setAmount(amount);
			cancelAllotment.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			cancelAllotment.setLimitIncreaseCancelFlag(limitIncreaseCancelFlag);

			session.save(cancelAllotment);
			session.flush();
			spOut.put("REF_NO", usdRefNo);

			SP spNotif = new SP();
			spNotif.put("ISIN", isin);
			spNotif.put("MIC", mic);
			spNotif.put("MEMBER_ID", mbrId);
			spNotif.put("AMOUNT", amount);
			spNotif.put("ADD_DEF_CODE", addDefCode);
			RightUsingUtil.makeNotification(spNotif, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK46GrLogNote", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_46_PROCESS_APPROVE <br>
	 * <b>Amac: </b>Kullanılmayan Pay İptali Onay İşlemini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK46 Onay <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_HK_46_PROCESS_APPROVE)
	public SP processOrderAPPROVE(SP spIn) throws KSPException {
		SP outBag = new SP();
		Session session = null;
		String refNo = spIn.get("REF_NO").toString();
		Iterator<UnusedShareDels> it = null;
		String messageOid = spIn.getAsString("MESSAGE_OID");

		try {
			session = HibernateUtil.getSession();
			Query<UnusedShareDels> query = session.createQuery("select cancelAllotment from UnusedShareDels cancelAllotment where cancelAllotment.refNo=:refNo");
			query.setParameter("refNo", refNo);
			it = query.iterate();
			UnusedShareDels cancelAllotment;
			if (it.hasNext()) {
				cancelAllotment = it.next();

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(cancelAllotment);
					session.refresh(cancelAllotment);
				}
				catch (Exception e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				if (!cancelAllotment.getOpStat().equals(RightUsingConstants.GIRIS))
					throw new KSPException(ErrorConstants.TM139_errorCode, "Kullanılmayan Pay İptal Referans numarasına ait kaydın durum kodu GR olmalıdır");

				// Ihracci Uyenin 17 numarali havuz hesabinda bakiyesi olmalidir.

				String sdrMbrId = null;
				SP sdrMbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", cancelAllotment.getMbrIdOid(), "");
				if (sdrMbrIdSP.existsKey("MBR_ID"))
					sdrMbrId = sdrMbrIdSP.getAsString("MBR_ID");
				String accOid = RightUsingUtil.getAccountOidByClass(sdrMbrId, KSPConstants.IHRACCI_HAVUZ_HESABI);

				String subAccCodeOID = RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST);
				SP spGetParams = RightUsingUtil.getAccountBalance(accOid, subAccCodeOID, cancelAllotment.getAddDefCodeOid(), cancelAllotment.getIsinMicOid());

				// Ihracci uyenin Havuz Hesabinin bakiyesi olmali
				if (!spGetParams.existsKey("BALANCE"))
					throw new KSPException(ErrorConstants.TM184_errorCode, "Havuz hesabı bulunamadı");

				if ((spGetParams.get("BALANCE").toBigDecimal().compareTo(cancelAllotment.getAmount()) < 0)) {
					throw new KSPException(ErrorConstants.B017_errorCode, " İhraçcı üyenin, ISIN +Ek tanım koduna ait 17 numaralı havuz hesabında yeterli bakiyesi olmalıdır");
				}

				// End Of Ihracci Uyenin 17 numarali havuz hesabinda bakiyesi olmalidir.
				IsinsMic isinMicIptal = session.get(IsinsMic.class, cancelAllotment.getIsinMicOid());
				if (!spIn.getAsString("MBR_ID").equals("MKK") && spIn.getAsString("ORG_CLASS").equals(KSPConstants.IHRACCI)) {
					if (!isinMicIptal.getIsin().getDetClassCode().equals(KSPConstants.SECURITY_CLASS_CODE_HS))
						throw new KSPException(ErrorConstants.HK165_errorCode);
					if (spIn.getAsString("RU_ADD_DEF").equals("X"))
						throw new KSPException(ErrorConstants.HK166_errorCode);
				}

				if (!spIn.get("LIMIT_INCREASE_CANCEL_FLAG").toBoolean()) {
					RightUsingUtil.controlAndProcessLimits(cancelAllotment.getMbrIdOid(),
							cancelAllotment.getAmount(),
							cancelAllotment.getIsinMicOid(),
							cancelAllotment,
							RightUsingConstants.ONAY,
							messageOid,
							cancelAllotment.getSubLimitSpanRefNo());
				}

				MkkLogger.log(MkkLevel.INFO, "HK46 >> Decrease Amount : " + cancelAllotment.getAmount() + "  MESSAGE: " + spIn.getAsString("MESSAGE_OID"));

				Isin cancelIsin = isinMicIptal.getIsin();
				BigDecimal oldCapitalValue = cancelIsin.getCapital();

				SP secClassSP = new SP();
				secClassSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
				secClassSP.put("ISIN_MIC_OID", cancelAllotment.getIsinMicOid());
				secClassSP = ServiceExecuter.execute(secClassSP);
				String secClassCode = secClassSP.getAsString("SEC_CLASS_CODE");

				if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)){
					cancelIsin.setCapital(cancelIsin.getCapital().subtract(cancelAllotment.getAmount()));
					session.update(cancelIsin);
				}

				/* ISIN_IMICS_OP_LOGS tablosuna kayıt atılır. */
				SP tempSP = new SP();
				tempSP.put("ISIN_MIC_OID", cancelAllotment.getIsinMicOid());
				tempSP.put("MSG_ID_OID", messageOid);
				tempSP.put("LOG_FIELD_NAME", "CAPITAL");
				tempSP.put("OLD_VALUE", oldCapitalValue);
				tempSP.put("NEW_VALUE", cancelIsin.getCapital());
				tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
				ServiceExecuter.execute(tempSP);

				cancelAllotment.setOpStat(RightUsingConstants.ONAY);
				cancelAllotment.setCurrAmount(BigDecimal.ZERO);

				session.update(cancelAllotment);

				MKKDateTime today = new MKKDateTime(true);
				try {
					RightUsingUtil.createInstruction(today.toString(),
							cancelAllotment.getMbrIdOid(),
							"",
							accOid,
							"",
							RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
							RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
							cancelAllotment.getIsinMicOid(),
							cancelAllotment.getAddDefCodeOid(),
							cancelAllotment.getAmount(),
							KSPConstants.KULLANILMAYAN_PAYLARIN_IPTALI,
							messageOid,
							"1",
							RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);
				}
				catch (Exception e2) {
					ExceptionHandler.throwException(e2);
				}
				session.flush();
				// yapilan islem bildirim sistemine iletilir.
				SP isinMicSP = new SP();
				isinMicSP = RightUsingUtil.getIsinMicFromOid(cancelAllotment.getIsinMicOid());

				SP spNotification = new SP();
				spNotification.put("REF_NO", refNo);
				spNotification.put("MBR_ID", spIn.getAsString("RU_MBR_ID"));
				String memberOid = null;
				SP memberOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("RU_MBR_ID"), "", "");
				if (memberOidSP.existsKey("MBR_OID"))
					memberOid = memberOidSP.getAsString("MBR_OID");

				Member member = session.get(Member.class, memberOid);
				spNotification.put("MBR_TITLE", member.getTitle());
				spNotification.put("ISIN", spIn.getAsString("RU_ISIN"));
				spNotification.put("ISIN_DESC", isinMicSP.getAsString("ISIN_DESC"));

				RightUsingUtil.makeNotification(spNotification, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), messageOid,
						spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK46ApproveLogNote", true);

				if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_HS)) {
					RightUsingUtil.makeNotification(spNotification, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), messageOid,
							spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_HK46_STOCK_SHARE_DELS_NOTIF, KSPConstants.HAK_KULLANIM, "HK46ApproveLogNote", true);
				}


				if (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode) ||
						KSPConstants.SECURITY_CLASS_CODE_VARANT.equals(secClassCode) ||
						KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)) {
					String msgPurpose = "";
					String borsaIslemSirasi = "";
					isinMicSP = new SP();
					isinMicSP = RightUsingUtil.getIsinMicFromOid(cancelAllotment.getIsinMicOid());
					SP notifSP = new SP();
					if (KSPConstants.SECURITY_CLASS_CODE_VARANT.equals(secClassCode))
						msgPurpose = RightUsingConstants.PURPOSE_HK46_VR_SHARE_DELS_NOTIF;
					else {
						if (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode))
							borsaIslemSirasi = RightUsingUtil.getDefinedOSTDesc(isinMicSP.getAsString("ISIN_OID"));
						else if (KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode))
							borsaIslemSirasi = RightUsingUtil.getDefinedVDMKDesc(isinMicSP.getAsString("ISIN_OID"));
						if (KSPConstants.OST_BORSA_ISLEM_SIRASI_ACIK.equals(borsaIslemSirasi)
								&& (KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)
										|| KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)))
							msgPurpose = RightUsingConstants.PURPOSE_HK46_OST_A_SHARE_DELS_NOTIF;
						else if (KSPConstants.OST_BORSA_ISLEM_SIRASI_KAPALI.equals(borsaIslemSirasi)
								&& (KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)
										|| KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)))
							msgPurpose = RightUsingConstants.PURPOSE_HK46_OST_K_SHARE_DELS_NOTIF;
					}
					member = session.get(Member.class, cancelAllotment.getMbrIdOid());

					String mbrId = null;
					SP mbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", cancelAllotment.getMbrIdOid(), "");
					if (mbrIdSP.existsKey("MBR_ID"))
						mbrId = mbrIdSP.getAsString("MBR_ID");
					notifSP.put("MEMBER_ID", mbrId);

					notifSP.put("MBR_TITLE", member.getTitle());
					notifSP.put("MIC", isinMicSP.getAsString("MIC"));
					notifSP.put("ISIN", isinMicSP.getAsString("ISIN"));
					notifSP.put("ISIN_DESC", isinMicSP.getAsString("ISIN_DESC"));
					notifSP.put("ADD_DEF_CODE", RightUsingUtil.getAddDefCode(cancelAllotment.getAddDefCodeOid()));
					notifSP.put("AMOUNT", cancelAllotment.getAmount());
					notifSP.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
					RightUsingUtil.makeNotification(notifSP, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), messageOid, spIn.getAsString("SENDER_MEMBER"), msgPurpose,
							KSPConstants.HAK_KULLANIM, "", true);
				}

			}
			else {
				throw new KSPException(ErrorConstants.TM138_errorCode, "Kullanılmayan Pay İptal Referans numarası sistemde tanımlı olmalıdır");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}

		return outBag;
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_46_PROCESS_CANCEL <br>
	 * <b>Amac: </b>Kullanılmayan Pay İptalinin İptali İşlemini yapar. <br>
	 * <b>Spect: </b>Hak Kullanım HK46 İptal <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_46_PROCESS_CANCEL)
	public SP processOrderCANCEL(SP spIn) throws KSPException {
		SP outBag = new SP();
		Session session = null;
		String refNo = spIn.get("REF_NO").toString();
		Iterator it = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cancelAllotment from UnusedShareDels cancelAllotment where cancelAllotment.refNo=:refNo");
			query.setParameter("refNo", refNo);
			it = query.iterate();
			if (it.hasNext()) {
				UnusedShareDels cancelAllotment = (UnusedShareDels) it.next();
				if (!cancelAllotment.getOpStat().equals(RightUsingConstants.GIRIS)) {
					throw new KSPException(ErrorConstants.TM139_errorCode,
							"Kullanılmayan Pay İptal Referans numarasına ait kaydın durum kodu GR olmalıdır");
				}
				cancelAllotment.setOpStat(RightUsingConstants.IPTAL);
				session.update(cancelAllotment);

				session.flush();
			}
			else
				throw new KSPException(ErrorConstants.TM138_errorCode, "Kullanılmayan Pay İptal Referans numarası sistemde tanımlı olmalıdır");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}

		// yapilan islem bildirim sistemine iletilir.
		// NOTIFICATION_MAKE_NOTIFICATION
		SP spNotification = new SP();
		spNotification.put("REF_NO", refNo);
		RightUsingUtil.makeNotification(spNotification, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
				spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("PURPOSE"), KSPConstants.HAK_KULLANIM, "HK46CancelLogNote", true);
		// End of Notification
		return outBag;
	}
	
	/**
	 * 
	 * @param approvalDateReferenceNo
	 * @param mbrIdOid
	 * @param salePlace
	 * @return
	 * @throws KSPException
	 */
	private static boolean isConfirmApprovalDateReferenceNo(String approvalDateReferenceNo, String mbrIdOid, String salePlace) throws KSPException {
		try {
			List<LmtIssueLimit> lmtIssueLimitList = getLmtIssueLimitListBySalePlaceAndMbrIdOid(mbrIdOid, salePlace, approvalDateReferenceNo);

			return !lmtIssueLimitList.isEmpty();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @param salePlace
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static List<LmtIssueLimit> getLmtIssueLimitListBySalePlaceAndMbrIdOid(String mbrIdOid, String salePlace, String referenceNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select issueLimSub.lmtIssueLimit                         ");
			queryBuilder.append("  from LmtIssueSubLimit issueLimSub                      ");
			queryBuilder.append(" where issueLimSub.lmtIssueLimit.opStat =:opStat         ");
			queryBuilder.append("   and issueLimSub.lmtIssueLimit.salePlace =:salePlace   ");
			queryBuilder.append("   and issueLimSub.lmtIssueLimit.issuerMbrOid =:mbrIdOid ");
			queryBuilder.append("   and issueLimSub.spanRef =:referenceNo                 ");
			

			Query<LmtIssueLimit> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_OP_STAT, RightUsingConstants.ONAY);
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter(QUERY_PARAM_SALE_PLACE, salePlace);
			query.setParameter(QUERY_PARAM_REFERENCE_NO, referenceNo);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return Collections.emptyList();
	}
	
}