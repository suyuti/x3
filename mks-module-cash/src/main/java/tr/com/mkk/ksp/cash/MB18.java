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
import tr.com.mkk.ksp.cash.orm.CorrBankAccount;
import tr.com.mkk.ksp.cash.orm.CorrBankBalance;
import tr.com.mkk.ksp.cash.orm.UnusedCashOutput;
import tr.com.mkk.ksp.common.IbanUtil;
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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author osenkal
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.Cash)
public class MB18 {

	public static SP insertUnusedCashOutput(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String mbrId = spIn.getAsString("MBR_ID");
			String corrBankCode = spIn.getAsString("CORRBANK_CODE");
			String corrBankBranchCode = spIn.getAsString("CORRBANK_BRANCH_CODE");
			String corrBankAccountNo = spIn.getAsString("CORRBANK_ACCOUNT_NO");

			MKKDateTime valorDate = new MKKDateTime(spIn.getAsString("VALOR_DATE"));
			MKKDateTime today = new MKKDateTime(true);

			BigDecimal amount = new BigDecimal(spIn.getAsString("AMOUNT")).setScale(2);
			spIn.put("AMOUNT", amount);
			String currCode = spIn.getAsString("CURR_CODE");

			String rcvBankCode = spIn.getAsString("RCV_BANK_CODE");
			String rcvBranchCode = spIn.getAsString("RCV_BRANCH_CODE");
			String rcvAccountNo = spIn.getAsString("RCV_ACCOUNT_NO");

			String description = spIn.getAsString("DESCRIPTION");

			String orgClass = spIn.existsAndNotBlank("ORG_CLASS") ? spIn.getAsString("ORG_CLASS") : "";

			if (!MKKDateTimeUtil.isEqualsDate(valorDate, today))
				throw new KSPException(ErrorConstants.MB002_errorCode, "Valör tarihi güncel tarihe eşit olmalıdır");

			// spec degisikligi - hesap no kontrolu issue number : PRT-657
			// viii. viii. Hesap no alani en az 9 karakter olmalidir.
			// Örnek: AKM icin hesap no alanina 1788-11-1 yazilmalidir. Hata
			// Kodu = ?MB22
			String senderMember = "";
			if (spIn.existsKey("SENDER_MEMBER")) {
				senderMember = spIn.getAsString("SENDER_MEMBER");
			}

			StringBuilder queryString = new StringBuilder();
			queryString.append("Select me.memberClass.mbrClassCode from Member me ");
			queryString.append("Where me.memberStatus.mbrStatusCode=:mbrStatusCode ");
			queryString.append("and me.mbrId=:mbrId");

			Query<?> query = session.createQuery(queryString.toString());

			query.setParameter("mbrStatusCode", KSPConstants.MEMBER_STATUS_ACTIVE);
			query.setParameter("mbrId", senderMember);

			String mbrClass = query.list().get(0).toString();

			if (mbrClass.equals(KSPConstants.ARACI_KURULUS) && rcvAccountNo.length() < 9) {
				throw new KSPException(ErrorConstants.MB22_errorCode, "Hesap no alani en az 9 karakter olmalıdır");
			}

			if (mbrClass.equals(KSPConstants.IHRACCI) && rcvBankCode.equals(KSPConstants.TAKASBANK_EFT_CODE) && !StringUtils.contains(CashConstants.CORRBANK_IHRACCI_HESAP, corrBankAccountNo)) {
				throw new KSPException(ErrorConstants.MB042_errorCode, "Ekrana bağlanılan üye ihraccı ise Takasbank'a EFT yapılamaz.");
			}

			CashUtil.validateIban(rcvAccountNo);

			/** Y317 hata kontrolu IBAN oldugu durum icin */
			if (!((rcvAccountNo == null || rcvAccountNo.length() != 26) || (!rcvAccountNo.startsWith(IbanUtil._TR)))) {
				String newBankCode = StringUtils.leftPad(rcvBankCode.trim(), 5, '0');
				if (!StringUtils.equals(rcvAccountNo.substring(4, 9), newBankCode))
					throw new KSPException(ErrorConstants.Y317_errorCode);
			}

			String mbrIdOid = null;
			SP mbrIdOidSP = CashUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			if (mbrIdOid == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.", new String[] { mbrId });

			String corrBankBranchOid = CashUtil.getBranchOid(corrBankCode, corrBankBranchCode);

			if (corrBankBranchOid == null)
				throw new KSPException(ErrorConstants.MB004_errorCode, "Muhabir Banka Hesap referansı tanımlı olmalıdır.");

			CorrBankAccount corrBankAccount = CashUtil.getCorrBankAcc(corrBankBranchOid, corrBankAccountNo);

			if (corrBankAccount == null)
				throw new KSPException(ErrorConstants.MB004_errorCode, "Muhabir Banka Hesap referansı tanımlı olmalıdır.");

			String currCodeOid = CashUtil.getCurrOidFromCode(currCode);
			CorrBankBalance corrBankBalance = CashUtil.getCorrBankBalance(corrBankAccount.getObjid(), mbrIdOid, currCodeOid);

			if (orgClass.equals(KSPConstants.IHRACCI)) {
				String corrBankAccNo = corrBankAccount.getAccountNo();
				if (StringUtils.contains(CashConstants.CORRBANK_IHRACCI_HESAP, corrBankAccNo)) {
					if (amount.compareTo(CashUtil.getNetBalance(corrBankAccount.getObjid(), mbrIdOid)) == 1)
						throw new KSPException(ErrorConstants.MB038_errorCode, "Tutar, Kullanılabilecek Bakiyeden küçük eşit olmalıdır.");
				}
			}
			if (amount.compareTo(corrBankBalance.getBalance()) == 1)
				throw new KSPException(ErrorConstants.MB013_errorCode, "Muhabir banka hesabında üye için çıkılacak tutardan büyük bakiye olmalıdır");

			if (!rcvBankCode.equals("")) {
				String bankOid = CashUtil.getBankOid(rcvBankCode);

				if (bankOid == null)
					throw new KSPException(ErrorConstants.TM353_errorCode, "Banka Tanımsız", new String[] { rcvBankCode });
			}

			String rcvBranchOid = CashUtil.getBranchOid(rcvBankCode, rcvBranchCode);

			if (rcvBranchOid == null)
				throw new KSPException(ErrorConstants.TM354_errorCode, "Alıcı banka tanımsız");

			UnusedCashOutput unusedCashOutput = new UnusedCashOutput();
			unusedCashOutput.setMbrIdOid(mbrIdOid);
			unusedCashOutput.setValorDate(valorDate.toString());
			unusedCashOutput.setAmount(amount);
			unusedCashOutput.setCurrCodeOid(currCodeOid);
			unusedCashOutput.setCorrBankAccount(corrBankAccount);
			description = CashUtil.convertTurkishToEnglish(description);
			unusedCashOutput.setDescription(description);
			unusedCashOutput.setOpStat(KSPConstants.ORDER_STATUE_ENTER);
			unusedCashOutput.setRcvBankBranchOid(rcvBranchOid);
			unusedCashOutput.setRcvAccountNo(rcvAccountNo);
			unusedCashOutput.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(unusedCashOutput);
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

	public static SP cancelUnusedCashOutput(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			int i = spIn.get("ROWNUM").toInteger();

			String objid = spIn.getAsString("TABLE", i, "OBJID");

			UnusedCashOutput unusedCashOutput = session.get(UnusedCashOutput.class, objid);

			if (unusedCashOutput != null) {
				if (!unusedCashOutput.getOpStat().equals(KSPConstants.ORDER_STATUE_ENTER))
					throw new KSPException(ErrorConstants.MB015_errorCode,
							"Kullanılmayan nakit çıkış referansı na ait kaydın durum kodu GR-Giriş olmalıdır.");

				unusedCashOutput.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);
				session.update(unusedCashOutput);
				session.flush();
			}
			else
				throw new KSPException(ErrorConstants.MB014_errorCode, "Kullanılmayan Nakit Çıkış Referansı tanımlı olmalıdır");

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>CASH_APPROVE_UNUSED_CASH_OUTPUT <br>
	 * <b>Amac: </b>Kullanılmayan Nakit Çıkışı Onay <br>
	 * <b>Spect: </b>MB18 KULLANILMAYAN NAKİT ÇIKIŞ TALEBİ
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CASH_APPROVE_UNUSED_CASH_OUTPUT)
	public SP approveUnusedCashOutput(SP spIn) throws KSPException {
		Session session = null;
		String messageOid = spIn.getAsString("MESSAGE_OID");
		SP tmpSP = new SP();
		try {
			session = HibernateUtil.getSession();

			int i = spIn.get("ROWNUM").toInteger();

			String objid = spIn.getAsString("TABLE", i, "OBJID");

			String orgClass = spIn.existsAndNotBlank("ORG_CLASS") ? spIn.getAsString("ORG_CLASS") : "";

			UnusedCashOutput unusedCashOutput = session.get(UnusedCashOutput.class, objid);
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(unusedCashOutput);
				session.refresh(unusedCashOutput);
			}
			catch (HibernateException e) {
				// continue;
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			if (unusedCashOutput != null) {
				if (!unusedCashOutput.getOpStat().equals(KSPConstants.ORDER_STATUE_ENTER))
					throw new KSPException(ErrorConstants.MB015_errorCode,
							"Kullanılmayan nakit çıkış referansı na ait kaydın durum kodu GR-Giriş olmalıdır.");

				String corrBankAccOid = unusedCashOutput.getCorrBankAccount().getObjid();
				String corrBankBranchOid = unusedCashOutput.getCorrBankAccount().getBankBranchCodeOid();
				String mbrIdOid = unusedCashOutput.getMbrIdOid();
				String currCodeOid = unusedCashOutput.getCurrCodeOid();
				BigDecimal amount = unusedCashOutput.getAmount().setScale(2);

				if (!StringUtils.equals(new MKKDateTime(true).toDateString(), unusedCashOutput.getValorDate())) {
					throw new KSPException(ErrorConstants.MB002_errorCode, "Valör Tarihi Güncel Tarihe Eşit Olmalıdır");
				}

				CorrBankBalance corrBankBalance = CashUtil.getCorrBankBalance(corrBankAccOid, mbrIdOid, currCodeOid);
				String corrBankAccNo = unusedCashOutput.getCorrBankAccount().getAccountNo();

				if (orgClass.equals(KSPConstants.IHRACCI)) {
					if (spIn.getAsString("TABLE", i, "RCV_BANK_CODE").equals(KSPConstants.TAKASBANK_EFT_CODE) && !StringUtils.contains(CashConstants.CORRBANK_IHRACCI_HESAP, corrBankAccNo)) {
						throw new KSPException(ErrorConstants.MB042_errorCode, "Ekrana bağlanılan üye ihraccı ise Takasbank'a EFT yapılamaz.");
					}

					if (StringUtils.contains(CashConstants.CORRBANK_IHRACCI_HESAP, corrBankAccNo)) {
						if (amount.compareTo(CashUtil.getNetBalance(unusedCashOutput.getCorrBankAccount().getObjid(), mbrIdOid)) == 1)
							throw new KSPException(ErrorConstants.MB038_errorCode, "Tutar, Kullanılabilecek Bakiyeden küçük eşit olmalıdır.");
					}
				}

				if (amount.compareTo(corrBankBalance.getBalance()) == 1)
					throw new KSPException(ErrorConstants.MB013_errorCode,
							"Muhabir banka hesabında üye için çıkılacak tutardan büyük bakiye olmalıdır");

				unusedCashOutput.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
				session.update(unusedCashOutput);
				session.flush();

				tmpSP.putAll(spIn);

				String paymentRefNo = CashUtil.getNewID(CashConstants.CORRBANK_ACC_TRANS_PAYMENT_REF);
				tmpSP.put("MESSAGE_OID", messageOid);
				tmpSP.put("CORRBANK_ACC_OID", unusedCashOutput.getCorrBankAccount().getObjid());
				tmpSP.put("MBR_ID_OID", mbrIdOid);
				tmpSP.put("VALOR_DATE", unusedCashOutput.getValorDate());
				tmpSP.put("CURR_CODE_OID", currCodeOid);
				tmpSP.put("AMOUNT", amount);
				tmpSP.put("BALANCE_OID", corrBankBalance.getObjid());
				tmpSP.put("MKK_PAYMENT_REFNO", paymentRefNo);
				tmpSP.put("EXPLANATION", unusedCashOutput.getDescription());
				MB10.unusedCashOutputTrans(tmpSP);

				if (spIn.existsKey("SENDER_REFERENCE"))
					tmpSP.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));

				tmpSP.put("ORDER_INDEX", i);
				tmpSP.put("TYPE", KSPConstants.CASH);
				tmpSP.put("PURPOSE", CashConstants.PURPOSE_UNUSED_CASH_OUTPUT_APPROVE);
				tmpSP.put("ACCOUNT_BRANCH_CODE", CashUtil.getBranchInfo(corrBankBranchOid).getAsString("BANK_BRANCH_CODE"));
				tmpSP.put("ACCOUNT_NO", unusedCashOutput.getCorrBankAccount().getAccountNo());

				SP spMember = CashUtil.call_ACCOUNT_GET_MEMBER("", mbrIdOid);
				tmpSP.put("INST_CODE", spMember.getAsString("MBR_ID"));
				String mbrTitle = CashUtil.convertTurkishToEnglish(spMember.getAsString("MBR_TITLE"));
				if (mbrTitle.length() > 140) {
					mbrTitle = mbrTitle.substring(0, 140);
				}

				tmpSP.put("INST_TITLE", mbrTitle);

				tmpSP.put("CURR_CODE", spIn.getAsString("TABLE", i, "CURRENCY"));

				tmpSP.put("INST_EFT_CODE", spIn.getAsString("TABLE", i, "RCV_BANK_CODE"));
				tmpSP.put("INST_BRANCH_CODE", spIn.getAsString("TABLE", i, "RCV_BANK_BRANCH_CODE"));
				tmpSP.put("BANK_ACC_NO", spIn.getAsString("TABLE", i, "RCV_ACCOUNT"));
				tmpSP.put("EXPLANATION", unusedCashOutput.getDescription());

				CashUtil.makeNotification(ErrorConstants._0000_errorCode, tmpSP);
			}
			else
				throw new KSPException(ErrorConstants.MB014_errorCode, "Kullanılmayan Nakit Çıkış Referansı tanımlı olmalıdır");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}
}