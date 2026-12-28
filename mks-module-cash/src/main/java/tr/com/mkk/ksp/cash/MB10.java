package tr.com.mkk.ksp.cash;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.cash.internal.CashConstants;
import tr.com.mkk.ksp.cash.internal.CashUtil;
import tr.com.mkk.ksp.cash.orm.CorrBankAccTrans;
import tr.com.mkk.ksp.cash.orm.CorrBankAccount;
import tr.com.mkk.ksp.cash.orm.CorrBankBalance;
import tr.com.mkk.ksp.cash.orm.CorrBankDividendTransEntries;
import tr.com.mkk.ksp.cash.orm.CorrbankCashEntry;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Cash)
public class MB10 {

	/**
	 * Service: local. MB10WS.processMessageDVPCashEntry() tarafından çağırılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CASH_NEW_CORRBANK_CASH_ENTRY)
	public static SP processOrderDVPCashEntry(SP spIn) throws KSPException {
		String messageOid = spIn.getAsString("MESSAGE_OID");

		BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();
		BigDecimal contractNo = spIn.get("CONTRACT_NO").toBigDecimal();
		String currCode = spIn.getAsString("CURR_CODE");
		String processType = spIn.getAsString("PROCESS_TYPE");
		String rcvMbrId = spIn.getAsString("RCV_MBR_ID");
		String reasonCode = spIn.getAsString("REASON_CODE");
		String instMbrRef = spIn.getAsString("INST_REF_NO");
		String transferDate = spIn.getAsString("TRANSFER_DATE");
		String transferTime = spIn.getAsString("TRANSFER_TIME");
		String valorDate = spIn.getAsString("VALOR_DATE");

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String rcvMbrOid = null;
			SP rcvMbrIdSP = CashUtil.call_ACCOUNT_GET_MEMBER(rcvMbrId, "");
			if (rcvMbrIdSP.existsKey("MBR_OID"))
				rcvMbrOid = rcvMbrIdSP.getAsString("MBR_OID");

			if (rcvMbrOid == null)
				throw new KSPException(ErrorConstants.U052_errorCode, "Alan Üye kodu tanımlı olmalıdır.", new String[] { rcvMbrId });

			SP spDvpc = CashUtil.getDVPContractByContractNo(contractNo);

			if (!rcvMbrOid.equals(spDvpc.getAsString("RCV_MBR_OID")))
				throw new KSPException(ErrorConstants.SV22_errorCode, "Şartlı Virman Sözleşme Numarası, kıymeti alan aracı kuruma ait olmalıdır.");

			if (spDvpc.getAsString("DVP_CONTRACT_STAT").equals(KSPConstants.DVP_OPSTAT_KABULONAY))
				throw new KSPException(ErrorConstants.SV46_errorCode, "Şartlı Virman Sözleşme Numarasının durum kodu “KO” olmalıdır.");

			CorrbankCashEntry cashEntry = new CorrbankCashEntry();

			cashEntry.setValorDate(valorDate);
			cashEntry.setDvpContractNoOid(spDvpc.getAsString("DVP_CONTRACT_OID"));
			cashEntry.setSecRcvMbrIdOid(rcvMbrOid);

			String currOid = CashUtil.getCurrOidFromCode(currCode);
			cashEntry.setCurrCodeOid(currOid);
			cashEntry.setAmount(amount);
			cashEntry.setTransDate(transferDate);
			cashEntry.setTransTime(transferTime);
			cashEntry.setMbrRefNo(instMbrRef);
			cashEntry.setOpType(processType);
			cashEntry.setReasonCodeOid(CashUtil.getReasonOidFromCode(reasonCode));
			cashEntry.setMsgIdOid(messageOid);
			cashEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(cashEntry);
			session.flush();
			CashUtil.realizeDVP(spDvpc.getAsString("VALOR_DATE"), contractNo, instMbrRef);

			spIn.put("TYPE", KSPConstants.CASH);
			spIn.put("PURPOSE", CashConstants.PURPOSE_DVP_CASH_ENTRY);

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrderDVPCashEntry_validate(SP spIn) throws KSPException {

	}

	/**
	 * Service: local. MB10WS.processMessageDividendPaymentConfirm() tarafından çağırılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processOrderDividendPaymentConfirm(SP spIn) throws KSPException {
		String paymentRefNo = spIn.getAsString("PAYMENT_REFNO");
		String takasFisNo = spIn.getAsString("TAKAS_FISNO");
		String takasFisTarih = spIn.getAsString("TAKAS_FIS_TARIH");
		String errorCode = spIn.getAsString("ERROR_CODE");

		Session session = null;
		Query<?> query = null;
		try {
			session = HibernateUtil.getSession();

			List<?> list = CashUtil.getCorrBankAccTrans(paymentRefNo);

			if (list.size() == 0)
				throw new KSPException(ErrorConstants.U066_errorCode, "MKK ödeme referans numarası tanımlı olmalıdır");

			SP notifSP = new SP();
			notifSP.putAll(spIn);
			notifSP.remove("MSG_FUNCTION_OID");

			for (int i = 0; i < list.size(); i++) {
				CorrBankAccTrans corrBankAccTrans = (CorrBankAccTrans) list.get(i);

				if (corrBankAccTrans.getCorrBankTransNo() != null || corrBankAccTrans.getCorrBankTransDate() != null) {
					throw new KSPException(ErrorConstants.MB005_errorCode,
							"MUHABİR BANKA BEDELLİ NAKİT HAREKETLERİ Listesinde MKK Ödeme referans numarasına sahip kaydın Takasbank fiş no ve takasbank fiş tarihi sahaları boş olmalıdır");
				}

				if (errorCode.equals(ErrorConstants._0000_errorCode)) {
					new MKKDateTime(takasFisTarih);
					corrBankAccTrans.setCorrBankTransNo(takasFisNo);
					corrBankAccTrans.setCorrBankTransDate(takasFisTarih);
					corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
				}
				else
					corrBankAccTrans.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(errorCode).getObjid());
				corrBankAccTrans.setProcessDate(new MKKDateTime().getDateTime());
				corrBankAccTrans.setProcessTime(new MKKDateTime(false).toTimeString());
				session.update(corrBankAccTrans);
				session.flush();

				query = session.createQuery(
						"select ddp from CorrBankAccTrans cbt, RightUsers ru, DistressedDivPayments ddp where cbt.objid = ru.corrBankTransOid " +
								"and ddp.secRightUsersOid = ru.objid and ddp.opStat = 'ON' and ddp.apFlag = 'A' and cbt.objid = :objid ");
				query.setParameter("objid", corrBankAccTrans.getObjid());

				Member mbr, issuerMbr = null;
				Isin isin = null;
				if (query.list().isEmpty()) {
					mbr = session.get(Member.class, corrBankAccTrans.getMbrIdOid());
					issuerMbr = session.get(Member.class, corrBankAccTrans.getIssuerMbrIdOid());
					isin = session.get(Isin.class, corrBankAccTrans.getIsinOid());
					notifSP.put("MBR_ID", mbr != null ? mbr.getMbrId() : "");
					notifSP.put("ISSUER_MBR_ID", issuerMbr != null ? issuerMbr.getMbrId() : "");
					notifSP.put("ISSUER_MBR_TITLE", issuerMbr != null ? issuerMbr.getTitle() : "");
					notifSP.put("ISIN", isin != null ? isin.getIsin() : "");
					notifSP.put("PURPOSE", CashConstants.PURPOSE_NOTIFY_DIVIDEND_PAYMENT);
					CashUtil.makeNotification(ErrorConstants._0000_errorCode, notifSP);
				}

			}

			session.flush();

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Service: local. MB10WS.processMessageDividendPaymentDeposit() tarafından çağırılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processOrderDividendPaymentDeposit(SP spIn) throws KSPException {
		String corrBankCode = spIn.getAsString("CORRBANK_CODE");
		String corrBankBranchCode = spIn.getAsString("CORRBANK_BRANCH_CODE");
		String mkkAccNo = spIn.getAsString("MKK_ACCOUNT_NO");
		String strValorDate = spIn.getAsString("VALOR_DATE");
		String currencyCode = spIn.getAsString("CURRENCY_CODE");
		BigDecimal amount = new BigDecimal(spIn.getAsString("AMOUNT")).setScale(2);
		String takasFisNo = spIn.getAsString("TAKAS_FISNO");
		String takasFisTarih = spIn.getAsString("TAKAS_FIS_TARIH");
		String eftInquiryNo = spIn.getAsString("EFT_INQUIRY_NO");
		String eftExplanation = spIn.getAsString("EFT_EXPLANATION");
		String messageOid = spIn.getAsString("MESSAGE_OID");
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			new MKKDateTime(takasFisTarih);

			spIn.put("AMOUNT", amount);

			String bankBranchCodeOid = CashUtil.getBranchOid(corrBankCode, corrBankBranchCode);

			if (bankBranchCodeOid == null)
				throw new KSPException(ErrorConstants.MB001_errorCode, "Muhabir banka kodu, şube kodu, hesap no tanımlı olmalıdır.");

			CorrBankAccount corrBankAccount = CashUtil.getCorrBankAcc(bankBranchCodeOid, mkkAccNo);

			if (corrBankAccount == null)
				throw new KSPException(ErrorConstants.MB001_errorCode, "Muhabir banka kodu, şube kodu, hesap no tanımlı olmalıdır.");
			String currCodeOid = CashUtil.getCurrOidFromCode(currencyCode);

			CorrBankAccTrans corrBankAccTrans = new CorrBankAccTrans();

			corrBankAccTrans.setMsgIdOid(messageOid);
			corrBankAccTrans.setCorrBankAccount(corrBankAccount);
			corrBankAccTrans.setValorDate(strValorDate);
			corrBankAccTrans.setAmount(amount);
			corrBankAccTrans.setCurrCodeOid(currCodeOid);
			corrBankAccTrans.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
			corrBankAccTrans.setCorrBankTransNo(takasFisNo);
			corrBankAccTrans.setCorrBankTransDate(takasFisTarih);
			corrBankAccTrans.setProcessDate(new MKKDateTime().getDateTime());
			corrBankAccTrans.setProcessTime(new MKKDateTime(false).toTimeString());
			corrBankAccTrans.setEftInquiryCode(eftInquiryNo);

			String corrBankAccountType = CashUtil.getCorrBankAccountType(corrBankAccount.getObjid());

			if (corrBankAccountType.equals(KSPConstants.TEMETTU_HESABI)) {
				corrBankAccTrans.setTransType(CashConstants.TEMETTU);
			}
			else if (corrBankAccountType.equals(KSPConstants.OST_ITFA_KUPON_HESABI)
					|| corrBankAccountType.equals(KSPConstants.HACIZLI_OST_ITFA_KUPON_HESABI)
					|| corrBankAccountType.equals(KSPConstants.HACIZLI_VARANT_ITFA_KUPON_HESABI)
					|| corrBankAccountType.equals(KSPConstants.VARANT_ITFA_KUPON_HESABI)) {
				corrBankAccTrans.setTransType(CashConstants.ITFALI);
			}

			corrBankAccTrans.setOpType(KSPConstants.INPUT);
			corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
			corrBankAccTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			eftExplanation = CashUtil.convertTurkishToEnglish(eftExplanation);
			if (eftExplanation.length() > 200)
				eftExplanation = eftExplanation.substring(0, 199);
			corrBankAccTrans.setTransDesc(eftExplanation);
			session.save(corrBankAccTrans);
			session.flush();

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

			if (mkkAccNo != null && (mkkAccNo.equals(CashConstants.MKK_ACCOUNT_NO_4084_16_1) || mkkAccNo.equals(CashConstants.MKK_ACCOUNT_NO_4084_12_1))) {
				SP corrSP = new SP();
				corrSP.put("CORR_ACC_TRANS_OID", corrBankAccTrans.getObjid());
				corrSP.put("MESSAGE_OID", messageOid);
				corrSP.put("EFT_EXPLANATION", eftExplanation);
				corrSP.put("TRANS_AMOUNT", amount);
				if (mkkAccNo.equals(CashConstants.MKK_ACCOUNT_NO_4084_16_1))
					corrSP.setServiceName(MksServiceEnum.CASH_NEW_CORRBANK_DIVIDEND_TRANS_ENTRY);
				else if (mkkAccNo.equals(CashConstants.MKK_ACCOUNT_NO_4084_12_1))
					corrSP.setServiceName(MksServiceEnum.CASH_NEW_CORRBANK_DIVIDEND_TRANS_NEW_ENTRY);

				ServiceExecuter.executeInQueue(corrSP, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
			} 
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.CASH_NEW_CORRBANK_DIVIDEND_TRANS_ENTRY)
	public static SP corrDividendTransEntry(SP spIn) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String[] tokens = StringUtils.split(spIn.getAsString("EFT_EXPLANATION"), ":");
			
			MkkLogger.log(MkkLevel.INFO, "MB10 EFT_EXPLANATION: " + spIn.getAsString("EFT_EXPLANATION"));

			Query<?> query = session.createQuery(
					"select oyk.objid, im.isin.objid from OdemeYapilacakKiymet oyk, IsinsMic im where oyk.refNo =:refNo and oyk.isinMicOid = im.objid and im.isin.mbrIdOid = :issuerMbrOid and oyk.vadeTarihi = trunc(sysdate) ");
			String issuerMbrOid = new MemberModel().findByMbrId(tokens[0].trim()).getObjid();
			query.setParameter("refNo", tokens[1].trim());
			query.setParameter("issuerMbrOid", issuerMbrOid);

			if (!query.list().isEmpty()) {
								
				Object[] row = (Object[]) query.list().get(0);
				
				MkkLogger.log(MkkLevel.INFO, "MB10 OYK: " + row[0].toString());
				
				CorrBankDividendTransEntries corrBankDividendTransEntries = new CorrBankDividendTransEntries();
				corrBankDividendTransEntries.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				corrBankDividendTransEntries.setCorrbankAccTransOid(spIn.getAsString("CORR_ACC_TRANS_OID"));
				corrBankDividendTransEntries.setIssuerMbrIdOid(issuerMbrOid);
				corrBankDividendTransEntries.setIsinOid(row[1].toString());
				corrBankDividendTransEntries.setRuOid(null);
				corrBankDividendTransEntries.setDipsPaymentIsinOid(row[0].toString());
				corrBankDividendTransEntries.setAmount(spIn.get("TRANS_AMOUNT").toBigDecimal());
				corrBankDividendTransEntries.setProcessType(CashConstants.PROCESS_TYPE_E);
				corrBankDividendTransEntries.setOpStat(CashConstants.OP_STAT_GR);
				corrBankDividendTransEntries.setApFlag(CashConstants.AP_FLAG_A);
				session.save(corrBankDividendTransEntries);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.CASH_NEW_CORRBANK_DIVIDEND_TRANS_NEW_ENTRY)
	public static SP corrDividendTransNewEntry(SP spIn) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String[] tokens = StringUtils.split(spIn.getAsString("EFT_EXPLANATION"), ":");

			MkkLogger.log(MkkLevel.INFO, "MB10 EFT_EXPLANATION: " + spIn.getAsString("EFT_EXPLANATION"));

			StringBuilder queryStr = new StringBuilder();

			queryStr.append("select rui.objid, im.isin.objid ");
			queryStr.append("  from RightUsingInfo rui, IsinsMic im ");
			queryStr.append(" where rui.refNo = :refNo ");
			queryStr.append("   and rui.isinMicOid = im.objid ");
			queryStr.append("   and im.isin.mbrIdOid = :issuerMbrOid ");
			queryStr.append("   and rui.opStat in ('OL','OK') ");

			Query<Object[]> query = session.createQuery(queryStr.toString());

			String issuerMbrOid = new MemberModel().findByMbrId(tokens[0].trim()).getObjid();
			query.setParameter("refNo", tokens[1].trim());
			query.setParameter("issuerMbrOid", issuerMbrOid);

			if (!query.list().isEmpty()) {

				Object[] row = query.list().get(0);

				MkkLogger.log(MkkLevel.INFO, "MB10 SEC_RU_INFOS OBJID : " + row[0].toString());

				CorrBankDividendTransEntries corrBankDividendTransEntries = new CorrBankDividendTransEntries();
				corrBankDividendTransEntries.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				corrBankDividendTransEntries.setCorrbankAccTransOid(spIn.getAsString("CORR_ACC_TRANS_OID"));
				corrBankDividendTransEntries.setIssuerMbrIdOid(issuerMbrOid);
				corrBankDividendTransEntries.setIsinOid(row[1].toString());
				corrBankDividendTransEntries.setRuOid(row[0].toString());
				corrBankDividendTransEntries.setDipsPaymentIsinOid(null);
				corrBankDividendTransEntries.setAmount(spIn.get("TRANS_AMOUNT").toBigDecimal());
				corrBankDividendTransEntries.setProcessType(CashConstants.PROCESS_TYPE_E);
				corrBankDividendTransEntries.setOpStat(CashConstants.OP_STAT_GR);
				corrBankDividendTransEntries.setApFlag(CashConstants.AP_FLAG_A);
				corrBankDividendTransEntries.setProcessDate(new MKKDateTime().getDateTime());
				corrBankDividendTransEntries.setProcessTime(new MKKDateTime(false).toTimeString());
				session.save(corrBankDividendTransEntries);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}

	public static SP processOrderDividendPaymentDepositReturn(SP spIn) throws KSPException {

		String valorDate = spIn.getAsString("VALOR_DATE");
		String eftInquiryNo = spIn.getAsString("EFT_INQUIRY_NO");
		String errorCode = spIn.getAsString("ERROR_CODE");
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			CorrBankAccTrans corrBankAccTrans = CashUtil.getCorrBankAccTransReturn(eftInquiryNo, valorDate);
			if (corrBankAccTrans == null)
				throw new KSPException(ErrorConstants.TB040_errorCode, "Tam iadesi gerçekleşecek mesajın nakit bilgileri bulunamadı");

			corrBankAccTrans.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(errorCode).getObjid());
			corrBankAccTrans.setOpStat(KSPConstants.OP_STAT_ODEME_IADE);
			session.update(corrBankAccTrans);
			session.flush();

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrderDividendPaymentEntry_validate(SP spIn) throws KSPException {

	}

	/**
	 * <b>Servis adi: </b>MB_DIVIDENT_PAYMENT_ENTRY <br>
	 * <b>Amac: </b>Temmettü ödeme giriş.Hak kullanımları modülü tarafından çağrılır. <br>
	 * <b>Spect: </b>MB10 MUHABİR BANKA?NAKİT HAREKETLERİ <br>
	 * <b>Input: </b> MSG_ID_OID,BANK_BRANCH_CODE_OID,CORRBANK_ACCOUNT_NO,VALOR_DATE,ISIN_OID, RU_OID, ISSUER_MBR_ID_OID,MBR_ID_OID,CURR_CODE_OID,AMOUNT <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TRANS_OID,TRANS_PAYMENT_REFNO
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MB_DIVIDENT_PAYMENT_ENTRY, validatorMethod = "processOrderDividendPaymentEntry_validate")
	public SP processOrderDividendPaymentEntry(SP spIn) throws KSPException {
		String msgIdOid = spIn.getAsString("MSG_ID_OID");
		String bankBranchCodeOid = spIn.getAsString("BANK_BRANCH_CODE_OID");
		String corrBankAccountNo = spIn.getAsString("CORRBANK_ACCOUNT_NO");
		String valorDate = spIn.getAsString("VALOR_DATE");
		String isinOid = spIn.getAsString("ISIN_OID");
		String ruOid = spIn.getAsString("RU_OID");
		String issuerMbrOid = spIn.getAsString("ISSUER_MBR_ID_OID");
		String mbrIdOid = spIn.getAsString("MBR_ID_OID");
		String currCodeOid = spIn.getAsString("CURR_CODE_OID");
		BigDecimal amount = new BigDecimal(spIn.getAsString("AMOUNT")).setScale(2);
		BigDecimal dividendOpenAmount = new BigDecimal(!spIn.getAsString("TEM_A_AMOUNT").equals("") ? spIn.getAsString("TEM_A_AMOUNT") : "0")
				.setScale(2);
		BigDecimal dividenCloseAmount = new BigDecimal(!spIn.getAsString("TEM_K_AMOUNT").equals("") ? spIn.getAsString("TEM_K_AMOUNT") : "0")
				.setScale(2);
		BigDecimal correctionOpenAmount = new BigDecimal(!spIn.getAsString("DUZ_A_AMOUNT").equals("") ? spIn.getAsString("DUZ_A_AMOUNT") : "0")
				.setScale(2);
		BigDecimal correctionCloseAmount = new BigDecimal(!spIn.getAsString("DUZ_K_AMOUNT").equals("") ? spIn.getAsString("DUZ_K_AMOUNT") : "0")
				.setScale(2);
		BigDecimal ortOpenAmount = new BigDecimal(spIn.existsAndNotBlank("ORT_A_AMOUNT") ? spIn.getAsString("ORT_A_AMOUNT") : "0").setScale(2);
		BigDecimal ortCloseAmount = new BigDecimal(spIn.existsAndNotBlank("ORT_K_AMOUNT") ? spIn.getAsString("ORT_K_AMOUNT") : "0").setScale(2);
		boolean ort = spIn.existsKey("ORTAKLIKTAN_CIKARMA") ? spIn.get("ORTAKLIKTAN_CIKARMA").toBoolean() : false;
		Session session = null;
		SP spOut = null;
		try {
			spIn.put("AMOUNT", amount);
			spIn.put("TEM_A_AMOUNT", dividendOpenAmount);
			spIn.put("TEM_K_AMOUNT", dividenCloseAmount);
			spIn.put("DUZ_A_AMOUNT", correctionOpenAmount);
			spIn.put("DUZ_K_AMOUNT", correctionCloseAmount);
			spIn.put("ORT_A_AMOUNT", ortOpenAmount);
			spIn.put("ORT_K_AMOUNT", ortCloseAmount);
			String sysDate = new MKKDateTime(true).toDateString();

			if (!valorDate.equals(sysDate) && !spIn.existsKey("MB002_FREE"))
				throw new KSPException(ErrorConstants.MB002_errorCode, "Valör tarihi güncel tarihe eşit olmalıdır");

			String mbrClassCode = CashUtil.call_ACCOUNT_GET_MEMBER("", mbrIdOid).getAsString("MBR_CLASS_CODE");

			if (mbrClassCode.equals(KSPConstants.IHRACCI))
				throw new KSPException(ErrorConstants.U022_errorCode, "Temettünün gönderileceği üye ihraçcı olmamalıdır");

			String mbrId = null;
			SP mbrIdSP = CashUtil.call_ACCOUNT_GET_MEMBER("", mbrIdOid);
			if (mbrIdSP.existsKey("MBR_ID"))
				mbrId = mbrIdSP.getAsString("MBR_ID");

			if (mbrId == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye tanımsız");

			CorrBankAccount corrBankAccount = CashUtil.getCorrBankAcc(bankBranchCodeOid, corrBankAccountNo);
			CorrBankBalance corrBankBalance = CashUtil.getCorrBankBalance(corrBankAccount.getObjid(), issuerMbrOid, currCodeOid);

			if (amount.compareTo(corrBankBalance.getBalance()) == 1)
				throw new KSPException(ErrorConstants.B042_errorCode, "Bakiye yetersiz");

			if (spIn.existsKey("INST_EFT_CODE"))
				spIn.put("INST_EFT_CODE", spIn.getAsString("INST_EFT_CODE"));
			else
				spIn.put("INST_EFT_CODE", "");

			if (spIn.existsKey("INST_BRANCH_CODE"))
				spIn.put("INST_BRANCH_CODE", spIn.getAsString("INST_BRANCH_CODE"));
			else
				spIn.put("INST_BRANCH_CODE", "");

			if (spIn.existsKey("BANK_ACC_NO"))
				spIn.put("BANK_ACC_NO", spIn.getAsString("BANK_ACC_NO"));
			else
				spIn.put("BANK_ACC_NO", "");

			if (spIn.existsKey("NAME_SURNAME_TITLE"))
				spIn.put("NAME_SURNAME_TITLE", spIn.getAsString("NAME_SURNAME_TITLE"));
			else
				spIn.put("NAME_SURNAME_TITLE", "");

			String transDesc = spIn.getAsString("INST_EFT_CODE") +
					"_" + spIn.getAsString("INST_BRANCH_CODE") +
					"_" + spIn.getAsString("BANK_ACC_NO") +
					"_" + spIn.getAsString("NAME_SURNAME_TITLE");
			if (transDesc.length() > 255) {
				transDesc = transDesc.substring(0, 255);
			}
			session = HibernateUtil.getSession();
			CorrBankAccTrans corrBankAccTrans = new CorrBankAccTrans();

			corrBankAccTrans.setMsgIdOid(msgIdOid);
			corrBankAccTrans.setPaymentRefNo(CashUtil.getNewID(CashConstants.CORRBANK_ACC_TRANS_PAYMENT_REF));
			corrBankAccTrans.setCorrBankAccount(corrBankAccount);
			corrBankAccTrans.setValorDate(valorDate);
			corrBankAccTrans.setIssuerMbrIdOid(issuerMbrOid);
			corrBankAccTrans.setMbrIdOid(mbrIdOid);
			corrBankAccTrans.setIsinOid(isinOid);
			corrBankAccTrans.setAmount(amount);
			corrBankAccTrans.setCurrCodeOid(currCodeOid);
			corrBankAccTrans.setRuOid(ruOid);
			corrBankAccTrans.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
			corrBankAccTrans.setTransType(ort ? KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_NET : CashConstants.TEMETTU);
			corrBankAccTrans.setOpType(KSPConstants.OUTPUT);
			corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_ENTER);
			corrBankAccTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			corrBankAccTrans.setProcessDate(new MKKDateTime().getDateTime());
			corrBankAccTrans.setProcessTime(new MKKDateTime(false).toTimeString());
			corrBankAccTrans.setTransDesc(transDesc);
			session.save(corrBankAccTrans);

			spOut = new SP();
			spOut.put("TRANS_OID", corrBankAccTrans.getObjid());
			spOut.put("TRANS_PAYMENT_REFNO", corrBankAccTrans.getPaymentRefNo());

			if (corrBankBalance.getObjid() != null && !corrBankBalance.getObjid().equals("")) {
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.PESSIMISTIC_WRITE)
							.setTimeOut(CashConstants.LOCK_RETRY_COUNT * CashConstants.LOCK_RETRY_TIMEOUT).lock(corrBankBalance);
					session.refresh(corrBankBalance);
					MkkLogger.log(MkkLevel.INFO, "MB10.CorrBankBalance.locked");
				}
				catch (HibernateException he) {
					MkkLogger.log(MkkLevel.WARN, null, he);
					throw new KSPException(ErrorConstants.X004_errorCode, "Kayıt kilitleme hatası.", true);
				}
			}

			corrBankBalance.setBalance(corrBankBalance.getBalance().subtract(amount));
			session.update(corrBankBalance);

			session.flush();

			spIn.put("EXPLANATION", corrBankAccTrans.getTransDesc());
			spIn.put("MKK_PAYMENT_REFNO", corrBankAccTrans.getPaymentRefNo());
			spIn.put("ACCOUNT_BRANCH_CODE", CashUtil.getBranchInfo(corrBankAccount.getBankBranchCodeOid()).getAsString("BANK_BRANCH_CODE"));
			spIn.put("ACCOUNT_NO", corrBankAccount.getAccountNo());
			spIn.put("INST_CODE", mbrId);
			spIn.put("MSG_FUNCTION_OID", CashUtil.getDefinedMsgFuncOid(KSPConstants.CASH, CashConstants.PURPOSE_DIVIDENT_PAYMENT_ENTRY));
			spIn.put("TYPE", KSPConstants.CASH);
			spIn.put("PURPOSE", CashConstants.PURPOSE_DIVIDENT_PAYMENT_ENTRY);

			HibernateUtil.evict(corrBankAccTrans);
			HibernateUtil.evict(corrBankBalance);
			HibernateUtil.evict(corrBankAccount);
			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * Service: local. MB10WS.processMessageAllotmentRightMbr() tarafından çağırılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processOrderAllotmentRightMbr(SP spIn) throws KSPException {
		String corrBankCode = spIn.getAsString("CORRBANK_CODE");
		String corrBankBranchCode = spIn.getAsString("CORRBANK_BRANCH_CODE");
		String mkkAccNo = spIn.getAsString("MKK_ACCOUNT_NO");
		String strValorDate = spIn.getAsString("VALOR_DATE");
		String mbrId = spIn.getAsString("INST_CODE");
		String currencyCode = spIn.getAsString("CURRENCY_CODE");
		BigDecimal amount = new BigDecimal(spIn.getAsString("AMOUNT")).setScale(2);
		String takasFisNo = spIn.getAsString("TAKAS_FISNO");
		String takasFisTarih = spIn.getAsString("TAKAS_FIS_TARIH");

		String messageOid = spIn.getAsString("MESSAGE_OID");

		Session session = null;

		try {
			spIn.put("AMOUNT", amount);

			MKKDateTime valorDate = new MKKDateTime(strValorDate);

			MKKDateTime today = new MKKDateTime(true);

			if (!MKKDateTimeUtil.isEqualsDate(valorDate, today))
				throw new KSPException(ErrorConstants.MB002_errorCode, "ValorTarihi guncel tarihe esit olmalidir");

			new MKKDateTime(takasFisTarih);

			String bankBranchCodeOid = CashUtil.getBranchOid(corrBankCode, corrBankBranchCode);

			if (bankBranchCodeOid == null)
				throw new KSPException(ErrorConstants.MB001_errorCode, "Muhabir banka kodu, şube kodu, hesap no tanımlı olmalıdır.");

			CorrBankAccount corrBankAccount = CashUtil.getCorrBankAcc(bankBranchCodeOid, mkkAccNo);

			if (corrBankAccount == null)
				throw new KSPException(ErrorConstants.MB001_errorCode, "Muhabir banka kodu, şube kodu, hesap no tanımlı olmalıdır.");

			String mbrIdOid = null;
			SP mbrIdOidSP = CashUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			if (mbrIdOid == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.", new String[] { mbrId });

			String currCodeOid = CashUtil.getCurrOidFromCode(currencyCode);

			if (currCodeOid == null)
				throw new KSPException(ErrorConstants.TM352_errorCode, "Döviz Kodu Tanımlı olmalıdır", new String[] { currencyCode });

			session = HibernateUtil.getSession();

			CorrBankAccTrans corrBankAccTrans = new CorrBankAccTrans();

			corrBankAccTrans.setMsgIdOid(messageOid);
			corrBankAccTrans.setCorrBankAccount(corrBankAccount);
			corrBankAccTrans.setValorDate(strValorDate);
			corrBankAccTrans.setMbrIdOid(mbrIdOid);
			corrBankAccTrans.setAmount(amount);
			corrBankAccTrans.setCurrCodeOid(currCodeOid);
			corrBankAccTrans.setCorrBankTransNo(takasFisNo);
			corrBankAccTrans.setCorrBankTransDate(takasFisTarih);
			corrBankAccTrans.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
			corrBankAccTrans.setTransType(CashConstants.BEDELLI);
			corrBankAccTrans.setOpType(KSPConstants.INPUT);
			corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
			corrBankAccTrans.setTransDesc(mbrId + " BEDELLI KARSILIGI YATAN");
			corrBankAccTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			corrBankAccTrans.setProcessDate(new MKKDateTime().getDateTime());
			corrBankAccTrans.setProcessTime(new MKKDateTime(false).toTimeString());

			session.save(corrBankAccTrans);

			CorrBankBalance corrBankBalance = CashUtil.getCorrBankBalance(corrBankAccount.getObjid(), mbrIdOid, currCodeOid);

			if (corrBankBalance.getObjid() != null && !corrBankBalance.getObjid().equals("")) {

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.PESSIMISTIC_WRITE)
							.setTimeOut(CashConstants.LOCK_RETRY_COUNT * CashConstants.LOCK_RETRY_TIMEOUT).lock(corrBankBalance);
					session.refresh(corrBankBalance);

					MkkLogger.log(MkkLevel.INFO, "MB10.allotmentRightMbrCompleted.locked");
				}
				catch (HibernateException he) {
					MkkLogger.log(MkkLevel.WARN, null, he);
					throw new KSPException(ErrorConstants.X004_errorCode, "Kayıt kilitleme hatası.", true);
				}

			}

			corrBankBalance.setBalance(corrBankBalance.getBalance().add(amount));
			session.saveOrUpdate(corrBankBalance);

			session.flush();

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void allotmentRightMbrCompleted_validate(SP spIn) throws KSPException {

	}

	/**
	 * <b>Servis adi: </b>MB_ALLOTMENT_RIGHT_MBR_COMPLETED <br>
	 * <b>Amac: </b>Bedelli Karşılığı gerçekleşti.Hak kullanımları modülü tarafından çağrılır. <br>
	 * <b>Spect: </b>MB10 MUHABİR BANKA NAKİT HAREKETLERİ <br>
	 * <b>Input: </b> MSG_ID_OID,BANK_BRANCH_CODE_OID,CORRBANK_ACCOUNT_NO,VALOR_DATE,ISIN_OID, RU_OID, ISSUER_MBR_ID_OID,MBR_ID_OID,CURR_CODE_OID,AMOUNT,ISIN <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TRANS_OID
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MB_ALLOTMENT_RIGHT_MBR_COMPLETED, validatorMethod = "allotmentRightMbrCompleted_validate")
	public SP allotmentRightMbrCompleted(SP spIn) throws KSPException {
		String msgIdOid = spIn.getAsString("MSG_ID_OID");
		String bankBranchCodeOid = spIn.getAsString("BANK_BRANCH_CODE_OID");
		String corrBankAccountNo = spIn.getAsString("CORRBANK_ACCOUNT_NO");
		String mbrIdOid = spIn.getAsString("MBR_ID_OID");
		String valorDate = spIn.getAsString("VALOR_DATE");
		String ruOid = spIn.getAsString("RU_OID");
		String currCodeOid = spIn.getAsString("CURR_CODE_OID");
		BigDecimal amount = new BigDecimal(spIn.getAsString("AMOUNT")).setScale(2);
		String issuerMbrOid = spIn.getAsString("ISSUER_MBR_ID_OID");
		String isinOid = spIn.getAsString("ISIN_OID");
		String isin = spIn.getAsString("ISIN");
		String comment = spIn.existsKey("COMMENT") ? " " + spIn.getAsString("COMMENT") : "";

		Session session = null;
		SP spOut = null;
		try {
			spIn.put("AMOUNT", amount);

			CorrBankAccount corrBankAccount = CashUtil.getCorrBankAcc(bankBranchCodeOid, corrBankAccountNo);
			CorrBankBalance corrBankBalance = CashUtil.getCorrBankBalance(corrBankAccount.getObjid(), mbrIdOid, currCodeOid);

			if (amount.compareTo(corrBankBalance.getBalance()) == 1)
				throw new KSPException(ErrorConstants.B030_errorCode, "Bakiye yetersiz");

			SP spMember = CashUtil.call_ACCOUNT_GET_MEMBER("", issuerMbrOid);

			if (!spMember.getAsString("MBR_CLASS_CODE").equals(KSPConstants.IHRACCI))
				throw new KSPException(ErrorConstants.U027_errorCode, "Üye ihraçcı değil");

			String sysDate = new MKKDateTime(true).toDateString();

			if (!valorDate.equals(sysDate))
				throw new KSPException(ErrorConstants.MB002_errorCode, "Valör tarihi güncel tarihe eşit olmalıdır");

			session = HibernateUtil.getSession();
			CorrBankAccTrans corrBankAccTrans = new CorrBankAccTrans();

			corrBankAccTrans.setMsgIdOid(msgIdOid);
			corrBankAccTrans.setCorrBankAccount(corrBankAccount);
			corrBankAccTrans.setValorDate(valorDate);
			corrBankAccTrans.setIssuerMbrIdOid(issuerMbrOid);
			corrBankAccTrans.setMbrIdOid(mbrIdOid);
			corrBankAccTrans.setIsinOid(isinOid);
			corrBankAccTrans.setAmount(amount);
			corrBankAccTrans.setCurrCodeOid(currCodeOid);
			corrBankAccTrans.setRuOid(ruOid);
			corrBankAccTrans.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
			corrBankAccTrans.setTransType(CashConstants.BEDELLI);
			corrBankAccTrans.setOpType(KSPConstants.OUTPUT);
			corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_ENTER);
			corrBankAccTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			corrBankAccTrans.setTransDesc(isin + " BEDELLI HAK KULLANIMI" + comment);
			// MB16'da, saat 15:00'a kadar yapılan işlemler ve bu işlemlerin
			// saat 16:00'a kadar gelen düzeltme işlemleri yapılacak.
			// İşlem tarihi ve saati bilgilerine ihtiyaç var.
			corrBankAccTrans.setProcessDate(new MKKDateTime().getDateTime());
			corrBankAccTrans.setProcessTime(new MKKDateTime(false).toTimeString());
			session.save(corrBankAccTrans);

			spOut = new SP();
			spOut.put("TRANS_OID", corrBankAccTrans.getObjid());

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.PESSIMISTIC_WRITE)
						.setTimeOut(CashConstants.LOCK_RETRY_COUNT * CashConstants.LOCK_RETRY_TIMEOUT).lock(corrBankBalance);
				session.refresh(corrBankBalance);

				MkkLogger.log(MkkLevel.INFO, "MB10.allotmentRightMbrCompleted.locked");
			}
			catch (HibernateException he) {
				MkkLogger.log(MkkLevel.WARN, null, he);
				throw new KSPException(ErrorConstants.X004_errorCode, "Kayıt kilitleme hatası.", true);
			}
			
			corrBankBalance.setBalance(corrBankBalance.getBalance().subtract(amount));
			session.update(corrBankBalance);

			session.flush();

			spIn.put("TYPE", KSPConstants.CASH);
			spIn.put("PURPOSE", CashConstants.PURPOSE_ALLOTMENT_RIGHT_MEMBER_COMPLETED);
			spIn.put("MSG_FUNCTION_OID", CashUtil.getDefinedMsgFuncOid(KSPConstants.CASH, CashConstants.PURPOSE_ALLOTMENT_RIGHT_MEMBER_COMPLETED));

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * Service: local. MB10WS.processMessageAllotmentRightMbr() tarafından çağırılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processOrderConfirmAllotmentRightEntry(SP spIn) throws KSPException {
		String paymentRefNo = spIn.getAsString("PAYMENT_REFNO");
		String errorCode = spIn.getAsString("ERROR_CODE");
		String takasFisNo = spIn.getAsString("TAKAS_FISNO");
		String takasFisTarih = spIn.getAsString("TAKAS_FIS_TARIH");

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			List<?> list = CashUtil.getCorrBankAccTrans(paymentRefNo);

			if (list.size() == 0)
				throw new KSPException(ErrorConstants.U066_errorCode, "MKK ödeme referans numarası tanımlı olmalıdır");

			for (int i = 0; i < list.size(); i++) {
				CorrBankAccTrans corrBankAccTrans = (CorrBankAccTrans) list.get(i);

				if (corrBankAccTrans.getCorrBankTransNo() != null || corrBankAccTrans.getCorrBankTransDate() != null)
					throw new KSPException(ErrorConstants.MB005_errorCode,
							"MUHABİR BANKA BEDELLİ NAKİT HAREKETLERİ Listesinde MKK Ödeme referans numarasına sahip kaydın Takasbank fiş no ve takasbank fiş tarihi sahaları boş olmalıdır");

				if (errorCode.equals(ErrorConstants._0000_errorCode)) {
					new MKKDateTime(takasFisTarih);
					corrBankAccTrans.setCorrBankTransNo(takasFisNo);
					corrBankAccTrans.setCorrBankTransDate(takasFisTarih);
					corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
				}
				else {
					corrBankAccTrans.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(errorCode).getObjid());
				}
				corrBankAccTrans.setProcessDate(new MKKDateTime().getDateTime());
				corrBankAccTrans.setProcessTime(new MKKDateTime(false).toTimeString());

				session.update(corrBankAccTrans);
			}

			session.flush();

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Service: local. MB10WS.processMessageAllotmentRightMbr() tarafından çağırılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processOrderConfirmMemberUnusedCashEntry(SP spIn) throws KSPException {
		String paymentRefNo = spIn.getAsString("PAYMENT_REFNO");
		String errorCode = spIn.getAsString("ERROR_CODE");
		String takasFisNo = spIn.getAsString("TAKAS_FISNO");
		String takasFisTarih = spIn.getAsString("TAKAS_FIS_TARIH");

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			List<?> list = CashUtil.getCorrBankAccTrans(paymentRefNo);

			if (list.size() == 0)
				throw new KSPException(ErrorConstants.U066_errorCode, "MKK ödeme referans numarası tanımlı olmalıdır");

			for (int i = 0; i < list.size(); i++) {
				CorrBankAccTrans corrBankAccTrans = (CorrBankAccTrans) list.get(i);

				if (corrBankAccTrans.getCorrBankTransNo() != null || corrBankAccTrans.getCorrBankTransDate() != null)
					throw new KSPException(ErrorConstants.MB005_errorCode,
							"MUHABİR BANKA BEDELLİ NAKİT HAREKETLERİ Listesinde MKK Ödeme referans numarasına sahip kaydın Takasbank fiş no ve takasbank fiş tarihi sahaları boş olmalıdır");

				if (errorCode.equals(ErrorConstants._0000_errorCode)) {
					new MKKDateTime(takasFisTarih);

					corrBankAccTrans.setCorrBankTransNo(takasFisNo);
					corrBankAccTrans.setCorrBankTransDate(takasFisTarih);
					corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
				}
				else {
					corrBankAccTrans.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(errorCode).getObjid());
				}
				corrBankAccTrans.setProcessDate(new MKKDateTime().getDateTime());
				corrBankAccTrans.setProcessTime(new MKKDateTime(false).toTimeString());
				session.update(corrBankAccTrans);
			}

			session.flush();

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	public static SP unusedCashOutputTrans(SP spIn) throws KSPException {
		String msgIdOid = spIn.getAsString("MESSAGE_OID");
		String corrBankAccOid = spIn.getAsString("CORRBANK_ACC_OID");
		String mbrIdOid = spIn.getAsString("MBR_ID_OID");
		String valorDate = spIn.getAsString("VALOR_DATE");
		String currCodeOid = spIn.getAsString("CURR_CODE_OID");
		BigDecimal amount = new BigDecimal(spIn.getAsString("AMOUNT")).setScale(2);
		String balanceOid = spIn.getAsString("BALANCE_OID");
		String paymentRefno = spIn.getAsString("MKK_PAYMENT_REFNO");

		Session session = null;
		SP spOut = null;
		try {
			session = HibernateUtil.getSession();
			spIn.put("AMOUNT", amount);

			CorrBankAccount corrBankAccount = session.get(CorrBankAccount.class, corrBankAccOid);

			SP spMember = CashUtil.call_ACCOUNT_GET_MEMBER("", mbrIdOid);

			CorrBankAccTrans corrBankAccTrans = new CorrBankAccTrans();

			corrBankAccTrans.setPaymentRefNo(paymentRefno);
			corrBankAccTrans.setMsgIdOid(msgIdOid);
			corrBankAccTrans.setCorrBankAccount(corrBankAccount);
			corrBankAccTrans.setValorDate(valorDate);
			corrBankAccTrans.setProcessDate(new MKKDateTime().getDateTime());
			corrBankAccTrans.setProcessTime(new MKKDateTime(false).toTimeString());
			if (spMember.getAsString("MBR_CLASS_CODE").equals(KSPConstants.IHRACCI))
				corrBankAccTrans.setIssuerMbrIdOid(mbrIdOid);
			else
				corrBankAccTrans.setMbrIdOid(mbrIdOid);

			corrBankAccTrans.setAmount(amount);
			corrBankAccTrans.setCurrCodeOid(currCodeOid);
			corrBankAccTrans.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
			corrBankAccTrans.setTransType(CashConstants.KULLANILMAYAN_NAKIT_CIKISI);
			corrBankAccTrans.setOpType(KSPConstants.OUTPUT);
			corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_ENTER);
			corrBankAccTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			if (spIn.existsKey("EXPLANATION")) {
				corrBankAccTrans.setTransDesc(spIn.getAsString("EXPLANATION"));
			}
			else {
				corrBankAccTrans.setTransDesc(spMember.getAsString("MBR_ID") + " KULLANILMAYAN NAKIT CIKISI");
			}

			session.save(corrBankAccTrans);

			CorrBankBalance corrBankBalance = session.get(CorrBankBalance.class, balanceOid);

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.PESSIMISTIC_WRITE)
						.setTimeOut(CashConstants.LOCK_RETRY_COUNT * CashConstants.LOCK_RETRY_TIMEOUT).lock(corrBankBalance);
				session.refresh(corrBankBalance);

				MkkLogger.log(MkkLevel.INFO, "MB10.allotmentRightMbrCompleted.locked");
			}
			catch (HibernateException he) {
				MkkLogger.log(MkkLevel.WARN, null, he);
				throw new KSPException(ErrorConstants.X004_errorCode, "Kayıt kilitleme hatası.", true);
			}

			corrBankBalance.setBalance(corrBankBalance.getBalance().subtract(amount));
			session.update(corrBankBalance);

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>CASH_MB_NEW_REDEMPTION_COUPON_PAYMENT_ENTRY <br>
	 * <b>Amac: </b>İTFA/KUPON ÖDEME GİRİŞ, <br>
	 * <b>Spect: </b>MB10 MUHABİR BANKA NAKİT HAREKETLERİ <br>
	 * <b>Input: </b> MSG_ID_OID,BANK_BRANCH_CODE_OID,CORRBANK_ACCOUNT_NO,VALOR_DATE,ISIN_OID, ODEME_YAP_KIYMET_OID, ISSUER_MBR_ID_OID,MBR_ID_OID,CURR_CODE_OID,AMOUNT,ISIN <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TRANS_OID
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CASH_MB_NEW_REDEMPTION_COUPON_PAYMENT_ENTRY)
	public SP redemptionPaymentEntry(SP spIn) throws KSPException {

		String msgIdOid = spIn.getAsString("MSG_ID_OID");
		spIn.put("MESSAGE_OID", msgIdOid);
		String bankBranchCodeOid = spIn.getAsString("BANK_BRANCH_CODE_OID");
		String corrBankAccountNo = spIn.getAsString("CORRBANK_ACCOUNT_NO");
		String valorDate = spIn.getAsString("VALOR_DATE");
		String isinOid = spIn.getAsString("ISIN_OID");
		String dipsPaymentIsinOid = spIn.getAsString("ODEME_YAP_KIYMET_OID");
		String issuerMbrOid = spIn.getAsString("ISSUER_MBR_ID_OID");
		String mbrIdOid = spIn.getAsString("MBR_ID_OID");
		String currCodeOid = spIn.getAsString("CURR_CODE_OID");
		boolean isFromIK14 = spIn.existsAndNotEmpty("FROM_IK14");

		String accTypeCode = CashUtil.getCorrbankAccountTypeByAccountNo(new SP().put("ACCOUNT_NO", corrBankAccountNo)).getAsString("ACCOUNT_TYPE");

		if (accTypeCode.equals(CashConstants.hczItfaCorrBankAccTypeCode)) {

			issuerMbrOid = null;
			SP issuerMbrOidSP = CashUtil.call_ACCOUNT_GET_MEMBER(KSPConstants.MKK_CODE, "");
			if (issuerMbrOidSP.existsKey("MBR_OID"))
				issuerMbrOid = issuerMbrOidSP.getAsString("MBR_OID");
		}

		BigDecimal amount = new BigDecimal(spIn.getAsString("AMOUNT")).setScale(2, BigDecimal.ROUND_DOWN);

		Session session = null;
		SP spOut = null;
		try {
			spIn.put("AMOUNT", amount);

			String sysDate = new MKKDateTime(true).toDateString();

			if (!valorDate.equals(sysDate))
				throw new KSPException(ErrorConstants.MB002_errorCode, "Valör tarihi güncel tarihe eşit olmalıdır");

			String mbrId = null;
			SP mbrIdSP = CashUtil.call_ACCOUNT_GET_MEMBER("", mbrIdOid);
			if (mbrIdSP.existsKey("MBR_ID"))
				mbrId = mbrIdSP.getAsString("MBR_ID");

			if (mbrId == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye tanımsız");

			SP spMember = CashUtil.call_ACCOUNT_GET_MEMBER("", mbrIdOid);
			String mbrClassCode = spMember.getAsString("MBR_CLASS_CODE");

			if (mbrClassCode.equals(KSPConstants.IHRACCI))
				throw new KSPException(ErrorConstants.U022_errorCode, "Temettünün gönderileceği üye ihraçcı olmamalıdır");

			CorrBankAccount corrBankAccount = CashUtil.getCorrBankAcc(bankBranchCodeOid, corrBankAccountNo);
			CorrBankBalance corrBankBalance = CashUtil.getCorrBankBalance(corrBankAccount.getObjid(), issuerMbrOid, currCodeOid);

			/* DIBS-345 */
			String corrBankAccountType = CashUtil.getCorrBankAccountType(corrBankAccount.getObjid());

			if (amount.compareTo(corrBankBalance.getBalance()) == 1)
				throw new KSPException(ErrorConstants.B042_errorCode, "Bakiye yetersiz");

			session = HibernateUtil.getSession();
			CorrBankAccTrans corrBankAccTrans = new CorrBankAccTrans();

			corrBankAccTrans.setMsgIdOid(msgIdOid);
			corrBankAccTrans.setPaymentRefNo(CashUtil.getNewID(CashConstants.CORRBANK_ACC_TRANS_PAYMENT_REF));
			corrBankAccTrans.setCorrBankAccount(corrBankAccount);
			corrBankAccTrans.setValorDate(valorDate);
			corrBankAccTrans.setIssuerMbrIdOid(issuerMbrOid);
			corrBankAccTrans.setMbrIdOid(mbrIdOid);
			corrBankAccTrans.setIsinOid(isinOid);
			corrBankAccTrans.setProcessDate(new MKKDateTime().getDateTime());
			corrBankAccTrans.setProcessTime(new MKKDateTime(false).toTimeString());

			corrBankAccTrans.setDipsPaymentIsinOid(dipsPaymentIsinOid);

			corrBankAccTrans.setAmount(amount);
			corrBankAccTrans.setCurrCodeOid(currCodeOid);
			corrBankAccTrans.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
			corrBankAccTrans.setTransType(CashConstants.ITFALI);
			corrBankAccTrans.setOpType(KSPConstants.OUTPUT);
			String currCode = CashUtil.getCurrCodeFromOid(currCodeOid);

			/*
			 * Muhabir Banka Hesap Tipi = 15 veya 17 ise ve Kıymetin döviz kodu = TRY değil ise ve Genel parametrelerde yer alan MB10_YABANCI_PARA_TVS_BILDIRIM_YAP parametresinin değeri = FALSE ise
			 * ON, bunun dışındaki durumlar için GR
			 */

			String tvsParam = CacheUtil.getGeneralParamByKeyCode("MB10_YABANCI_PARA_TVS_BILDIRIM_YAP", "FALSE").getKeyValue();

			if ((corrBankAccountType.equals(KSPConstants.HACIZLI_ITFA_KUPON_HESABI)
					| corrBankAccountType.equals(KSPConstants.HACIZLI_OST_ITFA_KUPON_HESABI)
					| corrBankAccountType.equals(KSPConstants.HACIZLI_VARANT_ITFA_KUPON_HESABI)) & !currCode.equals(KSPConstants.CURR_CODE_TRY)
					& tvsParam.equals("FALSE")) {
				corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
			}
			else {

				corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_ENTER);
			}

			corrBankAccTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(corrBankAccTrans);

			spOut = new SP();
			spOut.put("TRANS_OID", corrBankAccTrans.getObjid());
			spOut.put("TRANS_PAYMENT_REFNO", corrBankAccTrans.getPaymentRefNo());

			corrBankBalance.setBalance(corrBankBalance.getBalance().subtract(amount));
			session.saveOrUpdate(corrBankBalance);
			session.flush();

			// MKS2-3986 (Tutar > 0 icin TVS ye bildirim gonderilecek)
			if (isFromIK14 && amount.compareTo(BigDecimal.ZERO) == 1) {
				spIn.put("ISIN", CashUtil.getIsinCode(isinOid));
				spIn.put("CURR_CODE", CashUtil.getCurrCodeFromOid(currCodeOid));

				String issuerMemberId = null;
				SP issuerMemberIdSP = CashUtil.call_ACCOUNT_GET_MEMBER("", issuerMbrOid);
				if (issuerMemberIdSP.existsKey("MBR_ID"))
					issuerMemberId = issuerMemberIdSP.getAsString("MBR_ID");

				spIn.put("ISSUER_MEMBER_ID", issuerMemberId);

				if (!spIn.existsKey("REDEMPTION_BANK_CODE")) {
					spIn.put("REDEMPTION_BANK_CODE", "");
				}

				if (!spIn.existsKey("REDEMPTION_BANK_BRANCH_CODE")) {
					spIn.put("REDEMPTION_BANK_BRANCH_CODE", "");
				}

				if (!spIn.existsKey("REDEMPTION_ACCOUNT_NO")) {
					spIn.put("REDEMPTION_ACCOUNT_NO", "");
				}

				SP spBank = CashUtil.getBranchInfo(corrBankAccount.getBankBranchCodeOid());
				spIn.put("EXPLANATION", corrBankAccTrans.getTransDesc());
				spIn.put("INST_EFT_CODE", spBank.getAsString("BANK_CODE"));
				spIn.put("MKK_PAYMENT_REFNO", corrBankAccTrans.getPaymentRefNo());
				spIn.put("INST_BRANCH_CODE", spBank.getAsString("BANK_BRANCH_CODE"));
				spIn.put("BANK_ACC_NO", corrBankAccount.getAccountNo());
				spIn.put("INST_CODE", mbrId);
				spIn.put("INST_TITLE", CashUtil.convertTurkishToEnglish(spMember.getAsString("MBR_TITLE")));

				spIn.put("MSG_FUNCTION_OID", CashUtil.getDefinedMsgFuncOid(KSPConstants.CASH, CashConstants.PURPOSE_NEW_REDEMPTION_PAYMENT_ENTRY));
				spIn.put("TYPE", KSPConstants.CASH);
				spIn.put("PURPOSE", CashConstants.PURPOSE_NEW_REDEMPTION_PAYMENT_ENTRY);

				if (!((corrBankAccountType.equals(KSPConstants.HACIZLI_ITFA_KUPON_HESABI)
						|| corrBankAccountType.equals(KSPConstants.HACIZLI_OST_ITFA_KUPON_HESABI)) && !currCode.equals(KSPConstants.CURR_CODE_TRY)
						&& tvsParam.equals("FALSE"))) {
					CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>CASH_MB_REDEMPTION_COUPON_PAYMENT_CONFIRM <br>
	 * <b>Amac: </b>İTFA/KUPON ÖDEME GİRİŞ, <br>
	 * <b>Spect: </b>MB10 MUHABİR BANKA NAKİT HAREKETLERİ <br>
	 * <b>Input: </b> MSG_ID_OID,BANK_BRANCH_CODE_OID,CORRBANK_ACCOUNT_NO,VALOR_DATE,ISIN_OID, RU_OID, ISSUER_MBR_ID_OID,MBR_ID_OID,CURR_CODE_OID,AMOUNT,ISIN <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TRANS_OID
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP redemptionPaymentEntryConfirm(SP spIn) throws KSPException {
		String paymentRefNo = spIn.getAsString("PAYMENT_REFNO");
		String takasFisNo = spIn.getAsString("TAKAS_FISNO");
		String takasFisTarih = spIn.getAsString("TAKAS_FIS_TARIH");
		String errorCode = spIn.getAsString("ERROR_CODE");

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			List<?> list = CashUtil.getCorrBankAccTrans(paymentRefNo);

			if (list.size() == 0)
				throw new KSPException(ErrorConstants.U066_errorCode, "MKK ödeme referans numarası tanımlı olmalıdır");

			for (int i = 0; i < list.size(); i++) {
				CorrBankAccTrans corrBankAccTrans = (CorrBankAccTrans) list.get(i);

				SP notifSP = new SP();
				notifSP.putAll(spIn);
				notifSP.remove("MSG_FUNCTION_OID");

				if (corrBankAccTrans.getCorrBankTransNo() != null || corrBankAccTrans.getCorrBankTransDate() != null) {
					throw new KSPException(ErrorConstants.MB005_errorCode,
							"MUHABİR BANKA BEDELLİ NAKİT HAREKETLERİ Listesinde MKK Ödeme referans numarasına sahip kaydın Takasbank fiş no ve takasbank fiş tarihi sahaları boş olmalıdır");
				}

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(corrBankAccTrans);
					session.refresh(corrBankAccTrans);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				if (errorCode.equals(ErrorConstants._0000_errorCode)) {
					new MKKDateTime(takasFisTarih);
					corrBankAccTrans.setCorrBankTransNo(takasFisNo);
					corrBankAccTrans.setCorrBankTransDate(takasFisTarih);
					corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
				}
				else
					corrBankAccTrans.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(errorCode).getObjid());

				corrBankAccTrans.setProcessDate(new MKKDateTime().getDateTime());
				corrBankAccTrans.setProcessTime(new MKKDateTime(false).toTimeString());
				session.update(corrBankAccTrans);

				Member mbr, issuerMbr = null;
				Isin isin = null;

				mbr = session.get(Member.class, corrBankAccTrans.getMbrIdOid());
				issuerMbr = session.get(Member.class, corrBankAccTrans.getIssuerMbrIdOid());
				isin = session.get(Isin.class, corrBankAccTrans.getIsinOid());
				notifSP.put("MBR_ID", mbr != null ? mbr.getMbrId() : "");
				notifSP.put("ISSUER_MBR_ID", issuerMbr != null ? issuerMbr.getMbrId() : "");
				notifSP.put("ISSUER_MBR_TITLE", issuerMbr != null ? issuerMbr.getTitle() : "");
				notifSP.put("ISIN", isin != null ? isin.getIsin() : "");
				notifSP.put("PURPOSE", CashConstants.PURPOSE_NOTIFY_REDEMPTION_PAYMENT);
				CashUtil.makeNotification(ErrorConstants._0000_errorCode, notifSP);
			}

			session.flush();

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static SP processRedemptionTrans(SP spIn) throws KSPException {

		String corrBankCode = spIn.getAsString("CORRBANK_CODE");
		String corrBankBranchCode = spIn.getAsString("CORRBANK_BRANCH_CODE");
		String mkkAccNo = spIn.getAsString("MKK_ACCOUNT_NO");
		String strValorDate = spIn.getAsString("VALOR_DATE");
		String mbrId = spIn.getAsString("INST_CODE");
		String currencyCode = spIn.getAsString("CURRENCY_CODE");
		BigDecimal amount = new BigDecimal(spIn.getAsString("AMOUNT")).setScale(2);
		String takasFisNo = spIn.getAsString("TAKAS_FISNO");
		String takasFisTarih = spIn.getAsString("TAKAS_FIS_TARIH");
		String isin = spIn.getAsString("ISIN");
		String messageOid = spIn.getAsString("MESSAGE_OID");

		Session session = null;

		try {
			spIn.put("AMOUNT", amount);

			MKKDateTime valorDate = new MKKDateTime(strValorDate);

			MKKDateTime today = new MKKDateTime(true);

			if (!MKKDateTimeUtil.isEqualsDate(valorDate, today))
				throw new KSPException(ErrorConstants.MB002_errorCode, "ValorTarihi guncel tarihe esit olmalidir");

			new MKKDateTime(takasFisTarih);

			String bankBranchCodeOid = CashUtil.getBranchOid(corrBankCode, corrBankBranchCode);

			if (bankBranchCodeOid == null)
				throw new KSPException(ErrorConstants.MB001_errorCode, "Muhabir banka kodu, şube kodu, hesap no tanımlı olmalıdır.");

			CorrBankAccount corrBankAccount = CashUtil.getCorrBankAcc(bankBranchCodeOid, mkkAccNo);

			if (corrBankAccount == null)
				throw new KSPException(ErrorConstants.MB001_errorCode, "Muhabir banka kodu, şube kodu, hesap no tanımlı olmalıdır.");

			String mbrIdOid = null;
			SP mbrIdOidSP = CashUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			if (mbrIdOid == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.", new String[] { mbrId });

			String currCodeOid = CashUtil.getCurrOidFromCode(currencyCode);

			if (currCodeOid == null)
				throw new KSPException(ErrorConstants.TM352_errorCode, "Döviz Kodu Tanımlı olmalıdır", new String[] { currencyCode });

			session = HibernateUtil.getSession();

			CorrBankAccTrans corrBankAccTrans = new CorrBankAccTrans();

			corrBankAccTrans.setMsgIdOid(messageOid);
			corrBankAccTrans.setCorrBankAccount(corrBankAccount);
			corrBankAccTrans.setValorDate(strValorDate);
			corrBankAccTrans.setMbrIdOid(mbrIdOid);
			corrBankAccTrans.setAmount(amount);
			corrBankAccTrans.setCurrCodeOid(currCodeOid);
			corrBankAccTrans.setCorrBankTransNo(takasFisNo);
			corrBankAccTrans.setCorrBankTransDate(takasFisTarih);
			corrBankAccTrans.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
			corrBankAccTrans.setTransType(CashConstants.ITFALI);
			corrBankAccTrans.setOpType(KSPConstants.INPUT);
			corrBankAccTrans.setProcessDate(new MKKDateTime().getDateTime());
			corrBankAccTrans.setProcessTime(new MKKDateTime(false).toTimeString());
			corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
			corrBankAccTrans.setTransDesc(mbrId + " Itfa - Kupon Ödeme");
			corrBankAccTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			String isinOid = CashUtil.getIsinOid(isin);
			if (null == isinOid) {
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isin });
			}
			corrBankAccTrans.setIsinOid(isinOid);

			session.save(corrBankAccTrans);

			CorrBankBalance corrBankBalance = CashUtil.getCorrBankBalance(corrBankAccount.getObjid(), mbrIdOid, currCodeOid);

			if (corrBankBalance.getObjid() != null && !corrBankBalance.getObjid().equals("")) {
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.PESSIMISTIC_WRITE)
							.setTimeOut(CashConstants.LOCK_RETRY_COUNT * CashConstants.LOCK_RETRY_TIMEOUT).lock(corrBankBalance);
					session.refresh(corrBankBalance);

					MkkLogger.log(MkkLevel.INFO, "MB10.processRedemptionTrans.locked");
				}
				catch (HibernateException he) {
					MkkLogger.log(MkkLevel.WARN, null, he);
					throw new KSPException(ErrorConstants.X004_errorCode, "Kayıt kilitleme hatası.", true);
				}
			}

			corrBankBalance.setBalance(corrBankBalance.getBalance().add(amount));
			session.saveOrUpdate(corrBankBalance);

			session.flush();

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}