/*
 * Created on 21.Şub.2005
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.cash;

import java.math.BigDecimal;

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
import tr.com.mkk.ksp.cash.orm.CorrBankBalance;
import tr.com.mkk.ksp.cash.orm.CorrBankDividendTransEntries;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author osenkal
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class MB12 {

	public static SP insertDividentDetail(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String transOid = spIn.getAsString("TRANS_OID");
			String issuerMbrId = spIn.getAsString("ISSUER_MBR_ID");
			String ruRefNo = spIn.getAsString("RU_REFNO");
			String isin = spIn.getAsString("ISIN");
			BigDecimal transAmount = new BigDecimal(spIn.getAsString("TRANS_AMOUNT"));
			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			String dipsPaymentIsinOid = spIn.getAsString("DIBS_PAY_REFNO_OID");
			String wrongEntry = spIn.getAsString("ENTRY");
			String isinOid = "";
			String ruInfoOid = "";

			CorrBankAccTrans corrBankAccTrans = session.get(CorrBankAccTrans.class, transOid);

			if (corrBankAccTrans == null)
				throw new KSPException(ErrorConstants.MB009_errorCode, "Muhabir banka nakit hareket referansı tanımlı olmalıdır.");

			if (!CashConstants.OP_STAT_ON.equals(corrBankAccTrans.getOpStat()))
				throw new KSPException(ErrorConstants.MB035_errorCode, "Kaydın durumu ON olmalıdır!");

			String issuerMbrOid = null;
			SP issuerMbrOidSP = CashUtil.call_ACCOUNT_GET_MEMBER(issuerMbrId, "");
			if (issuerMbrOidSP.existsKey("MBR_OID"))
				issuerMbrOid = issuerMbrOidSP.getAsString("MBR_OID");

			if (issuerMbrOid == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.", new String[] { issuerMbrId });

			if (wrongEntry.equals("0")) {
				if (!(spIn.getAsString("RU_REFNO").equals("")) ^ (spIn.getAsString("DIBS_PAY_REFNO_OID").equals("")))
					throw new KSPException(ErrorConstants.MB027_errorCode,
							"Hak KullanımRef no veya Odeme Yapılacak Kıymet Ref No alanlarından sadece bir tanesi dolu olmalıdır");
				if ((corrBankAccTrans.getTransType().equals(CashConstants.TEMETTU) && spIn.getAsString("RU_REFNO").equals("")))
					throw new KSPException(ErrorConstants.MB028_errorCode,
							"Hak KullanımRef no bilgisi girildiyse hareket tipi = Temettü olmalıdır. Hata Kodu");
				else if ((corrBankAccTrans.getTransType().equals(CashConstants.ITFALI)) && spIn.getAsString("DIBS_PAY_REFNO_OID").equals(""))
					throw new KSPException(ErrorConstants.MB029_errorCode,
							"Ödeme Yapılacak Kıymet Ref no bilgisi girildiyse hareket tipi = İtfa ve Kupon Ödeme olmalıdır. Hata Kodu ");

				if (StringUtils.isEmpty(isin))
					throw new KSPException(ErrorConstants.H086_errorCode, "Kıymet sistemde tanımlı olmalıdır");

				isinOid = CashUtil.getIsin(isin);
				if (null == isinOid)
					throw new KSPException(ErrorConstants.H086_errorCode, "Kıymet sistemde tanımlı olmalıdır");
				String isinClass = CashUtil.getSecClassCodeByIsin(isinOid);

				if (wrongEntry.equals("0")) {
					if (!(isinClass.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
							|| isinClass.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)
							|| isinClass.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) || isinClass.equals(KSPConstants.SECURITY_CLASS_CODE_FON))) {
						SP spRuInfo = CashUtil.getRUInfoOid(ruRefNo);
						if (spRuInfo == null || !spRuInfo.existsKey("RU_OID"))
							throw new KSPException(ErrorConstants.TM138_errorCode, "Hak Kullandırım Ref No Tanımlı olmalıdır");

						String ruCount = CashUtil.getRuCount(spRuInfo.getAsString("RU_OID"), isin, KSPConstants.ORDER_STATUE_ENTER);
						if (!(Integer.parseInt(ruCount) > 0))
							throw new KSPException(ErrorConstants.H066_errorCode,
									"ISIN  kodu + Hak Kullandırım ref no’ya ait HAK KULLANIM SAHİPLERİ listesinde durum kodu GR=Giriş olan kayıt olmalıdır");
						if (corrBankAccTrans.getIssuerMbrIdOid() != null)
							throw new KSPException(ErrorConstants.MB026_errorCode, "İhraçcı üye dolu");

						if (corrBankAccTrans.getIsinOid() != null)
							throw new KSPException(ErrorConstants.MB026_errorCode, "Isin üye dolu");

						if (corrBankAccTrans.getDipsPaymentIsinOid() != null)
							throw new KSPException(ErrorConstants.MB026_errorCode, "Odeme Yapılacak Kıymet Ref No bilgileri dolu");

						ruInfoOid = spRuInfo.getAsString("RU_OID");

					}
					else {
						if (corrBankAccTrans.getIssuerMbrIdOid() != null)
							throw new KSPException(ErrorConstants.MB006_errorCode, "İhraçcı üye dolu");

						if (corrBankAccTrans.getIsinOid() != null)
							throw new KSPException(ErrorConstants.MB006_errorCode, "Isin üye dolu");

						if (corrBankAccTrans.getRuOid() != null)
							throw new KSPException(ErrorConstants.MB006_errorCode, "Hak kullanımları üye dolu");
					}

				}
			}

			BigDecimal amount = corrBankAccTrans.getAmount();

			if (transAmount.compareTo(amount) == 1)
				throw new KSPException(ErrorConstants.MB013_errorCode,
						"Tutar Muhabir banka hareket referansına ait kaydın tutarından büyük olmamalıdır.");

			if (CashUtil.existCorrbankDividendTransEntries(transOid, CashConstants.OP_STAT_GR, CashConstants.PROCESS_TYPE_E, CashConstants.AP_FLAG_A))
				throw new KSPException(ErrorConstants.MB031_errorCode, "");

			CorrBankDividendTransEntries corrBankDividendTransEntries = new CorrBankDividendTransEntries();
			corrBankDividendTransEntries.setMsgIdOid(msgIdOid);
			corrBankDividendTransEntries.setCorrbankAccTransOid(transOid);
			corrBankDividendTransEntries.setIssuerMbrIdOid(issuerMbrOid);
			corrBankDividendTransEntries.setIsinOid(isinOid);
			corrBankDividendTransEntries.setRuOid(ruInfoOid);
			corrBankDividendTransEntries.setDipsPaymentIsinOid(dipsPaymentIsinOid);
			corrBankDividendTransEntries.setAmount(transAmount);
			corrBankDividendTransEntries.setProcessType(CashConstants.PROCESS_TYPE_E);
			corrBankDividendTransEntries.setOpStat(CashConstants.OP_STAT_GR);
			corrBankDividendTransEntries.setApFlag(CashConstants.AP_FLAG_A);

			session.save(corrBankDividendTransEntries);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	public static SP cancelDividentDetail(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String transOid = spIn.getAsString("TRANS_OID");
			String isin = spIn.getAsString("ISIN");
			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			String isinOid = CashUtil.getIsin(isin);

			CorrBankAccTrans corrBankAccTrans = session.get(CorrBankAccTrans.class, transOid);

			if (corrBankAccTrans == null)
				throw new KSPException(ErrorConstants.M009_errorCode);

			if (!CashConstants.OP_STAT_ON.equals(corrBankAccTrans.getOpStat()))
				throw new KSPException(ErrorConstants.MB035_errorCode, "Kaydın durumu ON olmalıdır!");

			String querryString = "select corrBankAccTrans "
					+ " from CorrBankAccTrans corrBankAccTrans"
					+ " where corrBankAccTrans.opType = :opType"
					+ " and (corrBankAccTrans.transType = :transType1 "
					+ " or corrBankAccTrans.transType = :transType2) "
					+ "   and corrBankAccTrans.corrBankAccount.objid = :corrBankAccOid"
					+ "   and nvl(corrBankAccTrans.isinOid,' ') = :isinOid";

			if (!(corrBankAccTrans.getRuOid() == null))
				querryString += " and corrBankAccTrans.ruOid =:ruOid ";
			else if (!(corrBankAccTrans.getDipsPaymentIsinOid() == null))
				querryString += " and corrBankAccTrans.dipsPaymentIsinOid =:dibsPaymentIsinOid ";

			Query<?> query = session.createQuery(querryString);
			query.setParameter("transType1", CashConstants.TEMETTU);
			query.setParameter("transType2", CashConstants.ITFALI);
			query.setParameter("opType", KSPConstants.OUTPUT);
			query.setParameter("corrBankAccOid", corrBankAccTrans.getCorrBankAccount().getObjid());
			query.setParameter("isinOid", corrBankAccTrans.getIsinOid());

			if (!(corrBankAccTrans.getRuOid() == null))
				query.setParameter("ruOid", corrBankAccTrans.getRuOid());
			else if (!(corrBankAccTrans.getDipsPaymentIsinOid() == null))
				query.setParameter("dibsPaymentIsinOid", corrBankAccTrans.getDipsPaymentIsinOid());

			if (!(CashUtil.getCorrBankAccountType(corrBankAccTrans.getCorrBankAccount().getObjid())
					.equals(CashConstants.ostHczItfaCorrBankAccTypeCode)
					|| CashUtil.getCorrBankAccountType(corrBankAccTrans.getCorrBankAccount().getObjid())
							.equals(KSPConstants.HACIZLI_VARANT_ITFA_KUPON_HESABI))
					&& query.list().size() > 0)
				throw new KSPException(ErrorConstants.MB008_errorCode,
						"Muhabir Banka Nakit Hareket Listesinde, ilgili kaydın bilgilerine sahip bir ödeme kaydı  bulunmamalıdır.");

			if (CashUtil.existCorrbankDividendTransEntries(transOid, CashConstants.OP_STAT_GR, CashConstants.PROCESS_TYPE_C, CashConstants.AP_FLAG_A))
				throw new KSPException(ErrorConstants.MB032_errorCode, "");

			CorrBankDividendTransEntries corrBankDividendTransEntries = new CorrBankDividendTransEntries();
			corrBankDividendTransEntries.setMsgIdOid(msgIdOid);
			corrBankDividendTransEntries.setCorrbankAccTransOid(transOid);
			corrBankDividendTransEntries.setIsinOid(isinOid);

			String issuerMbrIdOid = null;
			SP issuerMbrIdOidSP = CashUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("ISSUER_MBR_ID"), "");
			if (issuerMbrIdOidSP.existsKey("MBR_OID"))
				issuerMbrIdOid = issuerMbrIdOidSP.getAsString("MBR_OID");
			corrBankDividendTransEntries.setIssuerMbrIdOid(issuerMbrIdOid);

			corrBankDividendTransEntries.setRuOid(corrBankAccTrans.getRuOid());
			corrBankDividendTransEntries.setDipsPaymentIsinOid(corrBankAccTrans.getDipsPaymentIsinOid());
			corrBankDividendTransEntries.setAmount(corrBankAccTrans.getAmount());
			corrBankDividendTransEntries.setProcessType(CashConstants.PROCESS_TYPE_C);
			corrBankDividendTransEntries.setOpStat(CashConstants.OP_STAT_GR);
			corrBankDividendTransEntries.setApFlag(CashConstants.AP_FLAG_A);

			session.save(corrBankDividendTransEntries);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	public static CorrBankAccTrans copyCorrBankAccTrans(CorrBankAccTrans corrBankAccTrans) throws KSPException {
		CorrBankAccTrans newCorrBankAccTrans = new CorrBankAccTrans();

		try {
			newCorrBankAccTrans.setAmount(corrBankAccTrans.getAmount());
			newCorrBankAccTrans.setCorrBankAccount(corrBankAccTrans.getCorrBankAccount());
			newCorrBankAccTrans.setCorrBankTransDate(corrBankAccTrans.getCorrBankTransDate());
			newCorrBankAccTrans.setCorrBankTransNo(corrBankAccTrans.getCorrBankTransNo());
			newCorrBankAccTrans.setCurrCodeOid(corrBankAccTrans.getCurrCodeOid());
			newCorrBankAccTrans.setErrorCodeOid(corrBankAccTrans.getErrorCodeOid());
			newCorrBankAccTrans.setIsinOid(corrBankAccTrans.getIsinOid());
			newCorrBankAccTrans.setIssuerMbrIdOid(corrBankAccTrans.getIssuerMbrIdOid());
			newCorrBankAccTrans.setMbrIdOid(corrBankAccTrans.getMbrIdOid());
			newCorrBankAccTrans.setOpStat(corrBankAccTrans.getOpStat());
			newCorrBankAccTrans.setOpType(corrBankAccTrans.getOpType());
			newCorrBankAccTrans.setPaymentRefNo(corrBankAccTrans.getPaymentRefNo());
			newCorrBankAccTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			newCorrBankAccTrans.setRuOid(corrBankAccTrans.getRuOid());
			newCorrBankAccTrans.setTransDesc(corrBankAccTrans.getTransDesc());
			newCorrBankAccTrans.setTransType(corrBankAccTrans.getTransType());
			newCorrBankAccTrans.setValorDate(corrBankAccTrans.getValorDate());
			newCorrBankAccTrans.setProcessDate(corrBankAccTrans.getProcessDate());
			newCorrBankAccTrans.setProcessTime(corrBankAccTrans.getProcessTime());
			newCorrBankAccTrans.setEftInquiryCode(corrBankAccTrans.getEftInquiryCode());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return newCorrBankAccTrans;

	}

	public static SP approveInsertDividendDetail(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String corrBankDividendTransEntriesOid = spIn.getAsString("TRANS_ENTRIES_OID");

			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			String purpose = spIn.getAsString("PURPOSE");
			String entry = spIn.getAsString("ENTRY");

			CorrBankDividendTransEntries corrBankDividendTransEntries = session.get(CorrBankDividendTransEntries.class,
					corrBankDividendTransEntriesOid);

			CorrBankAccTrans corrBankAccTrans = session.get(CorrBankAccTrans.class,
					corrBankDividendTransEntries.getCorrbankAccTransOid());

			if (corrBankAccTrans == null)
				throw new KSPException(ErrorConstants.MB009_errorCode, "Muhabir banka nakit hareket referansı tanımlı olmalıdır.");

			if (!corrBankDividendTransEntries.getApFlag().equals(CashConstants.AP_FLAG_A)
					|| !corrBankDividendTransEntries.getProcessType().equals(CashConstants.PROCESS_TYPE_E)
					|| !corrBankDividendTransEntries.getOpStat().equals(CashConstants.OP_STAT_GR))
				throw new KSPException(ErrorConstants.MB033_errorCode, "");

			corrBankDividendTransEntries.setApFlag(CashConstants.AP_FLAG_P);
			session.update(corrBankDividendTransEntries);
			session.flush();

			CorrBankDividendTransEntries corrBankDividendTransApprove = new CorrBankDividendTransEntries();
			corrBankDividendTransApprove.setMsgIdOid(msgIdOid);
			corrBankDividendTransApprove.setCorrbankAccTransOid(corrBankDividendTransEntries.getCorrbankAccTransOid());
			corrBankDividendTransApprove.setIssuerMbrIdOid(corrBankDividendTransEntries.getIssuerMbrIdOid());
			corrBankDividendTransApprove.setIsinOid(corrBankDividendTransEntries.getIsinOid());
			corrBankDividendTransApprove.setRuOid(corrBankDividendTransEntries.getRuOid());
			corrBankDividendTransApprove.setDipsPaymentIsinOid(corrBankDividendTransEntries.getDipsPaymentIsinOid());
			corrBankDividendTransApprove.setAmount(corrBankDividendTransEntries.getAmount());
			corrBankDividendTransApprove.setProcessType(CashConstants.PROCESS_TYPE_E);
			corrBankDividendTransApprove.setApFlag(CashConstants.AP_FLAG_A);

			if (purpose.equals(CashConstants.PURPOSE_APPROVE_DIVIDEND_DETAIL_ENTRY_INPUT))
				corrBankDividendTransApprove.setOpStat(CashConstants.OP_STAT_ON);
			else
				corrBankDividendTransApprove.setOpStat(CashConstants.OP_STAT_IP);

			session.save(corrBankDividendTransApprove);
			session.flush();

			if (purpose.equals(CashConstants.PURPOSE_APPROVE_DIVIDEND_DETAIL_ENTRY_INPUT)) {
				String issuerMbrOid = corrBankDividendTransEntries.getIssuerMbrIdOid();
				String isinOid = "";
				String isinClass = "";
				String ruInfoOid = "";
				if (entry.equals("0")) {
					isinOid = corrBankDividendTransEntries.getIsinOid();
					isinClass = CashUtil.getSecClassCodeByIsin(isinOid);
					ruInfoOid = corrBankDividendTransEntries.getRuOid();
				}

				BigDecimal transAmount = corrBankDividendTransEntries.getAmount();

				BigDecimal amount = corrBankAccTrans.getAmount();

				if (amount.compareTo(transAmount) == 1) {
					// İlk düğüm
					CorrBankAccTrans firstNode = copyCorrBankAccTrans(corrBankAccTrans);

					firstNode.setAmount(amount.subtract(transAmount));
					firstNode.setParentTransOid(corrBankAccTrans.getObjid());
					firstNode.setMsgIdOid(msgIdOid);

					// İkinci düğüm
					CorrBankAccTrans secondNode = copyCorrBankAccTrans(corrBankAccTrans);

					secondNode.setIssuerMbrIdOid(issuerMbrOid);

					if (entry.equals("0")) {
						if (isinClass.equals(KSPConstants.HAK_KULLANIM) || isinClass.equals(KSPConstants.HISSE_SENEDI_PIYASASI))
							secondNode.setRuOid(ruInfoOid);

						else if (isinClass.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
								|| isinClass.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)
								|| isinClass.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) || isinClass.equals(KSPConstants.SECURITY_CLASS_CODE_FON))
							secondNode.setDipsPaymentIsinOid(corrBankDividendTransEntries.getDipsPaymentIsinOid());

						secondNode.setIsinOid(isinOid);
					}
					secondNode.setAmount(transAmount);
					secondNode.setParentTransOid(corrBankAccTrans.getObjid());
					secondNode.setMsgIdOid(msgIdOid);

					// Baba kayıt iptal
					corrBankAccTrans.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);

					// İhraçcı Bakiye güncelle
					CorrBankBalance corrBankBalance = CashUtil.getCorrBankBalance(firstNode.getCorrBankAccount().getObjid(), issuerMbrOid,
							firstNode.getCurrCodeOid());
					corrBankBalance.setBalance(corrBankBalance.getBalance().add(transAmount));

					session.update(corrBankAccTrans);
					session.save(firstNode);
					session.save(secondNode);

					session.saveOrUpdate(corrBankBalance);

					session.flush();

				}
				else if (transAmount.compareTo(amount) == 0) {
					corrBankAccTrans.setIssuerMbrIdOid(issuerMbrOid);
					if (entry.equals("0")) {
						if (isinClass.equals(KSPConstants.HAK_KULLANIM) || isinClass.equals(KSPConstants.HISSE_SENEDI_PIYASASI))
							corrBankAccTrans.setRuOid(ruInfoOid);

						else if (isinClass.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
								|| isinClass.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)
								|| isinClass.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) || isinClass.equals(KSPConstants.SECURITY_CLASS_CODE_FON))
							corrBankAccTrans.setDipsPaymentIsinOid(corrBankDividendTransEntries.getDipsPaymentIsinOid());

						corrBankAccTrans.setIsinOid(isinOid);
					}

					// İhraçcı Bakiye güncelle
					CorrBankBalance corrBankBalance = CashUtil.getCorrBankBalance(corrBankAccTrans.getCorrBankAccount().getObjid(), issuerMbrOid,
							corrBankAccTrans.getCurrCodeOid());

					if (corrBankBalance.getObjid() != null && !corrBankBalance.getObjid().equals("")) {
						try {

							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.PESSIMISTIC_WRITE)
									.setTimeOut(CashConstants.LOCK_RETRY_COUNT * CashConstants.LOCK_RETRY_TIMEOUT).lock(corrBankBalance);
							session.refresh(corrBankBalance);

							MkkLogger.log(MkkLevel.INFO, "MB12.allotmentRightMbrCompleted.locked");
						}
						catch (HibernateException he) {
							MkkLogger.log(MkkLevel.WARN, null, he);
							throw new KSPException(ErrorConstants.X004_errorCode, "Kayıt kilitleme hatası.");
						}
					}

					corrBankBalance.setBalance(corrBankBalance.getBalance().add(transAmount));
					session.update(corrBankAccTrans);
					session.saveOrUpdate(corrBankBalance);

					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	public static SP approveCancelDividentDetail(SP spIn) throws KSPException {
		Session session = null;
		SP tmpSP = new SP();
		try {
			session = HibernateUtil.getSession();
			String purpose = spIn.getAsString("PURPOSE");
			String corrBankDividendTransEntriesOid = spIn.getAsString("TRANS_ENTRIES_OID");
			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			CorrBankDividendTransEntries corrBankDividendTransEntries = session.get(CorrBankDividendTransEntries.class,
					corrBankDividendTransEntriesOid);

			CorrBankAccTrans corrBankAccTrans = session.get(CorrBankAccTrans.class,
					corrBankDividendTransEntries.getCorrbankAccTransOid());

			if (corrBankAccTrans == null)
				throw new KSPException(ErrorConstants.M009_errorCode, "Muhabir banka nakit hareket referansı tanımlı olmalıdır.");

			if (!corrBankDividendTransEntries.getApFlag().equals(CashConstants.AP_FLAG_A)
					|| !corrBankDividendTransEntries.getProcessType().equals(CashConstants.PROCESS_TYPE_C)
					|| !corrBankDividendTransEntries.getOpStat().equals(CashConstants.OP_STAT_GR))
				throw new KSPException(ErrorConstants.MB034_errorCode, "");

			corrBankDividendTransEntries.setApFlag(CashConstants.AP_FLAG_P);
			session.update(corrBankDividendTransEntries);
			session.flush();

			CorrBankDividendTransEntries corrBankDividendTransApprove = new CorrBankDividendTransEntries();
			corrBankDividendTransApprove.setMsgIdOid(msgIdOid);
			corrBankDividendTransApprove.setCorrbankAccTransOid(corrBankDividendTransEntries.getCorrbankAccTransOid());
			corrBankDividendTransApprove.setIsinOid(corrBankDividendTransEntries.getIsinOid());
			corrBankDividendTransApprove.setAmount(corrBankDividendTransEntries.getAmount());
			corrBankDividendTransApprove.setIssuerMbrIdOid(corrBankDividendTransEntries.getIssuerMbrIdOid());
			corrBankDividendTransApprove.setRuOid(corrBankDividendTransEntries.getRuOid());
			corrBankDividendTransApprove.setDipsPaymentIsinOid(corrBankDividendTransEntries.getDipsPaymentIsinOid());
			corrBankDividendTransApprove.setProcessType(CashConstants.PROCESS_TYPE_C);
			corrBankDividendTransApprove.setApFlag(CashConstants.AP_FLAG_A);

			if (purpose.equals(CashConstants.PURPOSE_NPAR_REPAYMENT_DETAIL_APPROVE)) {
				corrBankDividendTransApprove.setOpStat(CashConstants.OP_STAT_ON);

				corrBankAccTrans.setOpStat(CashConstants.OP_STAT_IP);
				session.update(corrBankAccTrans);
				session.flush();
			}
			else
				corrBankDividendTransApprove.setOpStat(CashConstants.OP_STAT_IP);

			session.save(corrBankDividendTransApprove);
			session.flush();

			if (purpose.equals(CashConstants.PURPOSE_NPAR_REPAYMENT_DETAIL_APPROVE)) {
				tmpSP.putAll(spIn);
				String paymentRefNo = CashUtil.getNewID(CashConstants.CORRBANK_ACC_TRANS_PAYMENT_REF);
				tmpSP.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
				tmpSP.put("CORRBANK_ACC_OID", corrBankAccTrans.getCorrBankAccount().getObjid());
				tmpSP.put("VALOR_DATE", corrBankAccTrans.getValorDate());
				tmpSP.put("AMOUNT", corrBankAccTrans.getAmount());

				tmpSP.put("MKK_PAYMENT_REFNO", paymentRefNo);

				if (spIn.existsKey("SENDER_REFERENCE"))
					tmpSP.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));

				tmpSP.put("ORDER_INDEX", 0);
				tmpSP.put("TYPE", KSPConstants.CASH);
				tmpSP.put("PURPOSE", CashConstants.PURPOSE_NPAR_REPAYMENT_CASH_ENTRY);
				tmpSP.put("ACCOUNT_BRANCH_CODE", CashUtil.getBranchInfo(corrBankAccTrans.getCorrBankAccount().getBankBranchCodeOid()).getAsString("BANK_BRANCH_CODE"));
				tmpSP.put("ACCOUNT_NO", corrBankAccTrans.getCorrBankAccount().getAccountNo());
				tmpSP.put("EFT_INQUIRY_NO", corrBankAccTrans.getEftInquiryCode());

				CashUtil.makeNotification(ErrorConstants._0000_errorCode, tmpSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}
}
