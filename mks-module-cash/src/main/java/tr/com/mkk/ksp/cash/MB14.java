/*
 * Created on 21.Şub.2005
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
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
import tr.com.mkk.ksp.cash.orm.CorrBankAccTransUpdate;
import tr.com.mkk.ksp.common.IbanUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;

/**
 * @author osenkal, cparlak
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class MB14 {

	public static SP insertCorrBankTransUpdate(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String transOid = spIn.getAsString("TRANS_OID");
			String valorDate = spIn.getAsString("VALOR_DATE");
			String bankCode = spIn.getAsString("BANK_CODE").trim();
			String branchCode = spIn.getAsString("BRANCH_CODE").trim();
			String accountNo = spIn.getAsString("ACCOUNT_NO").trim();
			String receiverName = spIn.getAsString("RECEIVER_NAME").trim();
			String mbrId = spIn.getAsString("SENDER_MEMBER");
			String userType = spIn.getAsString("USERTYPE");
			String desc = spIn.getAsString("DESC");

			if (userType.equals("1")) {
				mbrId = spIn.getAsString("MBR_ID").trim();
			}

			CorrBankAccTrans corrBankAccTrans = session.get(CorrBankAccTrans.class, transOid);

			if (corrBankAccTrans != null) {

				// ya hep ya hic olmasi istendi.. >> PRT-12080
				boolean _eft = bankCode.equals("");
				boolean _branch = branchCode.trim().equals("");
				boolean _bank = accountNo.trim().equals("");
				boolean _nsu = receiverName.trim().equals("");
				boolean isEft = !bankCode.equals("") && !branchCode.equals("")
						&& !accountNo.equals("");

				// giris cikis islemleri icin HK48 yerine MB036 alinmasi :
				// PRT-17658
				if (CashConstants.KULLANILMAYAN_NAKIT_CIKISI.equals(corrBankAccTrans.getTransType())) {
					if (userType.equals("1")
							&& ((_eft & _branch & _bank) ^ (_eft | _branch | _bank)))
						throw new KSPException(ErrorConstants.MB036_errorCode,
								"Banka,şube ve hesap no sahalarından en az biri dolu ise; diğer ikisi de dolu olmalıdır.");
				}
				else if (!(userType.equals("5") || userType.equals("6"))
						&& ((_eft & _branch & _bank & _nsu) ^ (_eft | _branch | _bank | _nsu))) {
					throw new KSPException(ErrorConstants.HK58_errorCode,
							"banka kodu ,  sube kodu, banka hesap no ve alacakliadisoyadünvan sahalarindan en az biri dolu ise; diger üçü de dolu olmali");
				}

				CashUtil.validateIban(accountNo);

				if (corrBankAccTrans.getTransType().equals(CashConstants.TEMETTU)) {
					if (valorDate.equals(""))
						throw new KSPException(ErrorConstants.MB016_errorCode, "Temettü için valör tarihi ve Aracı kurum kodu girilmiş olmalıdır.");

					// hem uye hem eft dolu olamaz.
					if (mbrId.equals("") == false && bankCode.equals("") == false) {
						throw new KSPException(ErrorConstants.MB24_errorCode,
								"Temettü kayitlari için EFT bilgisi veya Araci Kurum Kodu bilgilerinden bir tanesi dolu olmalidir.");
					}

					if (mbrId.equals("")) {
						if (bankCode.equals("")) {
							throw new KSPException(ErrorConstants.MB24_errorCode,
									"Temettü kayitlari için EFT bilgisi veya Araci Kurum Kodu bilgilerinden bir tanesi dolu olmalidir.");
						}
					}

					if (bankCode.equals("")) {
						if (mbrId.equals("")) {
							throw new KSPException(ErrorConstants.MB24_errorCode,
									"Temettü kayitlari için EFT bilgisi veya Araci Kurum Kodu bilgilerinden bir tanesi dolu olmalidir.");
						}
					}

				}

				// PRT-17870 ile tekrar eklenmiştir.
				else if (CashConstants.ITFALI.equals(corrBankAccTrans.getTransType())
						|| KSPConstants.ITFA_KUPON_HESABI.equals(corrBankAccTrans.getTransType())) {
					if ((isEft && !mbrId.equals("")))
						throw new KSPException(ErrorConstants.MB25_errorCode,
								"İtfa ve Kupon Ödeme kayıtları için EFT bilgisi veya Aracı Kurum Kodu bilgilerinden yalnız bir tanesi dolu olmalıdır.");
				}

				/** Y317 hata kontrolu */
				if (!((accountNo == null || accountNo.length() != 26) || (!accountNo.startsWith(IbanUtil._TR)))) {
					String newBankCode = StringUtils.leftPad(bankCode.trim(), 5, '0');
					if (!StringUtils.equals(accountNo.substring(4, 9), newBankCode))
						throw new KSPException(ErrorConstants.Y317_errorCode);
				}

				/** Y319 hata kontrolu */
				if (CashConstants.ITFALI.equals(corrBankAccTrans.getTransType()) || CashConstants.TEMETTU.equals(corrBankAccTrans.getTransType())) {
					if (!StringUtils.equals(KSPConstants.MKK_CODE, spIn.getAsString("SENDER_MEMBER")) && StringUtils.equals(KSPConstants.TAKASBANK_EFT_CODE, bankCode))
						throw new KSPException(ErrorConstants.Y319_errorCode, "Banka Kodu alanına takasbank eft kodu (0132) girilmemelidir.");

				}
				/** Valor tarihi girildiyse, EFT ise ve Aracı Kuruluş değilse */
				/* Aracı Kuruluş Aracı Kurum için istenen özel MB22 Hatası */
				StringBuilder queryString = new StringBuilder();
				queryString.append("Select me from Member me ");
				queryString.append("Where me.memberClass.mbrClassCode=:mbrClassCode ");
				queryString.append("and me.memberStatus.mbrStatusCode=:mbrStatusCode ");
				queryString.append("and me.mbrId=:mbrId");

				Query<?> query = session.createQuery(queryString.toString());

				query.setParameter("mbrStatusCode", KSPConstants.MEMBER_STATUS_ACTIVE);
				query.setParameter("mbrClassCode", KSPConstants.ARACI_KURULUS);
				query.setParameter("mbrId", mbrId);

				List<?> resultList = query.list();
				if (!resultList.isEmpty()) {
					if (!"".equals(valorDate) && isEft &&
							accountNo.length() < 9) {
						throw new KSPException(ErrorConstants.MB22_errorCode, "Hesap no alani en az 9 karakter olmalıdır");
					}
				}

				if (corrBankAccTrans.getErrorCodeOid() != null) {
					String errorCode = CacheHelper.getCacheByOid(corrBankAccTrans.getErrorCodeOid(), ErrorCode.class).getErrorCode();

					if (errorCode != null && errorCode.equals(ErrorConstants._0000_errorCode))
						throw new KSPException(ErrorConstants.MB010_errorCode, "Hata kodu 0000 değil");
				}

				String mbrIdOid = "";
				if (!mbrId.equals("")) {
					mbrIdOid = null;
					SP mbrIdOidSP = CashUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
					if (mbrIdOidSP.existsKey("MBR_OID"))
						mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");
					if (mbrIdOid == null)
						throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.", new String[] { mbrId });
				}

				String bankBranchOid = "";

				if (!bankCode.equals("")) {
					String bankOid = CashUtil.getBankOid(bankCode);

					if (bankOid == null)
						throw new KSPException(ErrorConstants.TM353_errorCode, "Banka Tanımsız", new String[] { bankCode });
				}

				if (!bankCode.equals("") && !branchCode.equals("")) {
					bankBranchOid = CashUtil.getBranchOid(bankCode, branchCode);

					if (bankBranchOid == null)
						throw new KSPException(ErrorConstants.TM354_errorCode, "Şube kodu tanımlı değil");
				}

				CorrBankAccTransUpdate corrBankAccTransUpdate = CashUtil.getCorrBankAccTransUpdateByTransOid(transOid);
				if (corrBankAccTransUpdate != null && corrBankAccTransUpdate.getOpStat().equals(KSPConstants.ORDER_STATUE_ENTER))
					throw new KSPException(ErrorConstants.MB011_errorCode, "Durum kodu GR olan kayıt var");
				String senderMbrClass = ServiceExecuter.execute(new SP().put("MEMBER_ID", spIn.getAsString("SENDER_MEMBER")).setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER))
						.getAsString("MBR_CLASS_CODE");
				if (senderMbrClass.equals(KSPConstants.IHRACCI) && bankCode.equals(KSPConstants.TAKASBANK_EFT_CODE)
						&& StringUtils.contains(CashConstants.CORRBANK_IHRACCI_HESAP, accountNo)) {
					throw new KSPException(ErrorConstants.MB042_errorCode, "Ekrana bağlanılan üye ihraccı ise Takasbank'a EFT yapılamaz.");
				}

				corrBankAccTransUpdate = new CorrBankAccTransUpdate();

				corrBankAccTransUpdate.setCorrBankAccTrans(corrBankAccTrans);
				corrBankAccTransUpdate.setValorDate(valorDate);
				corrBankAccTransUpdate.setBankBranchOid(bankBranchOid);
				corrBankAccTransUpdate.setAccountNo(accountNo);
				receiverName = CashUtil.convertTurkishToEnglish(receiverName);
				corrBankAccTransUpdate.setReceiverName(receiverName);
				corrBankAccTransUpdate.setMbrIdOid(mbrIdOid);
				corrBankAccTransUpdate.setDescription(desc);
				corrBankAccTransUpdate.setOpStat(KSPConstants.ORDER_STATUE_ENTER);
				corrBankAccTransUpdate.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(corrBankAccTransUpdate);
				session.flush();

			}
			else {
				throw new KSPException(ErrorConstants.MB009_errorCode, "Hareket tanımlı değil");
			}

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	public static SP cancelCorrBankTransUpdate(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String updateTransOid = spIn.getAsString("UPDATE_TRANS_OID");

			CorrBankAccTransUpdate corrBankAccTransUpdate = session.get(CorrBankAccTransUpdate.class, updateTransOid);

			if (corrBankAccTransUpdate != null) {
				CorrBankAccTrans corrBankAccTrans = corrBankAccTransUpdate.getCorrBankAccTrans();

				if (corrBankAccTrans == null)
					throw new KSPException(ErrorConstants.MB009_errorCode, "hareket yok");

				if (!corrBankAccTransUpdate.getOpStat().equals(KSPConstants.ORDER_STATUE_ENTER))
					throw new KSPException(ErrorConstants.MB012_errorCode, "kaydın durumu giriş değil");

				corrBankAccTransUpdate.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);

				session.update(corrBankAccTransUpdate);
				session.flush();

				CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	public static SP approveCorrBankTransUpdate(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String updateTransOid = spIn.getAsString("UPDATE_TRANS_OID");
			CorrBankAccTransUpdate corrBankAccTransUpdate = session.get(CorrBankAccTransUpdate.class, updateTransOid);
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(corrBankAccTransUpdate);
				session.refresh(corrBankAccTransUpdate);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			if (corrBankAccTransUpdate != null) {
				CorrBankAccTrans corrBankAccTrans = corrBankAccTransUpdate.getCorrBankAccTrans();

				if (corrBankAccTrans == null)
					throw new KSPException(ErrorConstants.MB009_errorCode, "hareket yok");

				String hatasizKayit = new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid();

				if (corrBankAccTrans.getErrorCodeOid().equals(hatasizKayit))
					throw new KSPException(ErrorConstants.MB010_errorCode, "hata kodu 0000");

				if (!corrBankAccTransUpdate.getOpStat().equals(KSPConstants.ORDER_STATUE_ENTER))
					throw new KSPException(ErrorConstants.MB012_errorCode, "kaydın durumu giriş değil");

				SP spBank = CashUtil.getBranchInfo(corrBankAccTransUpdate.getBankBranchOid());

				if (CashConstants.ITFALI.equals(corrBankAccTrans.getTransType()) || CashConstants.TEMETTU.equals(corrBankAccTrans.getTransType())) {
					if (!StringUtils.equals(KSPConstants.MKK_CODE, spIn.getAsString("SENDER_MEMBER")) && StringUtils.equals(KSPConstants.TAKASBANK_EFT_CODE, spBank.getAsString("BANK_CODE")))
						throw new KSPException(ErrorConstants.Y319_errorCode, "Banka Kodu alanına takasbank eft kodu (0132) girilmemelidir.");
				}

				String senderMbrClass = ServiceExecuter.execute(new SP().put("MEMBER_ID", spIn.getAsString("SENDER_MEMBER")).setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER))
						.getAsString("MBR_CLASS_CODE");
				if (senderMbrClass.equals(KSPConstants.IHRACCI) && spIn.getAsString("BANK_CODE").equals(KSPConstants.TAKASBANK_EFT_CODE)
						&& StringUtils.contains(CashConstants.CORRBANK_IHRACCI_HESAP, corrBankAccTransUpdate.getAccountNo())) {
					throw new KSPException(ErrorConstants.MB042_errorCode, "Ekrana bağlanılan üye ihraccı ise Takasbank'a EFT yapılamaz.");
				}

				if (corrBankAccTransUpdate.getMbrIdOid() != null && !corrBankAccTransUpdate.getMbrIdOid().equals(""))
					corrBankAccTrans.setMbrIdOid(corrBankAccTransUpdate.getMbrIdOid());

				corrBankAccTrans.setErrorCodeOid(hatasizKayit);
				corrBankAccTrans.setProcessDate(new MKKDateTime().getDateTime());
				corrBankAccTrans.setProcessTime(new MKKDateTime(false).toTimeString());
				corrBankAccTrans.setTransDesc(corrBankAccTransUpdate.getDescription());
				corrBankAccTransUpdate.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);

				session.update(corrBankAccTrans);
				session.update(corrBankAccTransUpdate);
				session.flush();

				CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

				String msgType = KSPConstants.CASH;
				spIn.put("TYPE", msgType);

				spIn.put("MKK_PAYMENT_REFNO", corrBankAccTrans.getPaymentRefNo());
				spIn.put("VALOR_DATE", corrBankAccTransUpdate.getValorDate());
				spIn.put("AMOUNT", corrBankAccTrans.getAmount());
				spIn.put("CURR_CODE", CashUtil.getCurrCodeFromOid(corrBankAccTrans.getCurrCodeOid()));
				spIn.put("ACCOUNT_BRANCH_CODE", spBank.getAsString("BANK_BRANCH_CODE"));
				spIn.put("ACCOUNT_NO", corrBankAccTrans.getCorrBankAccount().getAccountNo());

				SP spTransMbr = CashUtil.call_ACCOUNT_GET_MEMBER("",
				        corrBankAccTrans.getMbrIdOid() == null ? corrBankAccTrans.getIssuerMbrIdOid() : corrBankAccTrans.getMbrIdOid());
				spIn.put("INST_CODE", spTransMbr.getAsString("MBR_ID"));
				spIn.put("INST_TITLE", CashUtil.convertTurkishToEnglish(spTransMbr.getAsString("MBR_TITLE")));

				if (corrBankAccTrans.getTransType().equals(CashConstants.TEMETTU)) {
					BigDecimal temA = new BigDecimal(0);
					BigDecimal temK = new BigDecimal(0);
					BigDecimal duzA = new BigDecimal(0);
					BigDecimal duzK = new BigDecimal(0);

					Query<?> query = session.createQuery(
							"select rUser, sad.openCloseFlag "
									+ "from RightUsers rUser, CorrBankAccTrans corr, SecAdditionalDef sad "
									+ "where rUser.corrBankTransOid = corr.objid "
									+ "and rUser.addDefOid = sad.objid "
									+ "and corr.objid =:corrObjid");
					query.setParameter("corrObjid", corrBankAccTrans.getObjid());

					List<?> list = query.list();
					if (list.size() < 1)
						throw new KSPException(ErrorConstants.MB030_errorCode, "MB030");

					for (int i = 0; i < list.size(); i++) {
						Object[] row = (Object[]) list.get(i);
						RightUsers ru = (RightUsers) row[0];
						String openCloseFlag = row[1].toString();
						if ((ru.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_BRUT) || ru.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_NET))
								&& openCloseFlag.equals(KSPConstants.EVET)) {
							temA = temA.add(ru.getRuBalance());
						}

						else if ((ru.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_BRUT)
								|| ru.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_NET))
								&& openCloseFlag.equals(KSPConstants.HAYIR)) {
							temK = temK.add(ru.getRuBalance());
						}

						else if (ru.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_FARK) && openCloseFlag.equals(KSPConstants.EVET)) {
							duzA = duzA.add(ru.getRuBalance());
						}

						else if (ru.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_FARK) && openCloseFlag.equals(KSPConstants.HAYIR)) {
							duzK = duzK.add(ru.getRuBalance());
						}
					}
					spIn.put("TEM_A_AMOUNT", temA.setScale(2));
					spIn.put("TEM_K_AMOUNT", temK.setScale(2));
					spIn.put("DUZ_A_AMOUNT", duzA.setScale(2));
					spIn.put("DUZ_K_AMOUNT", duzK.setScale(2));

					spIn.put("ISIN", CashUtil.getIsinCode(corrBankAccTrans.getIsinOid()));
					if (corrBankAccTransUpdate.getMbrIdOid() != null) {
						
						String instCode = null;
						SP instCodeSP = CashUtil.call_ACCOUNT_GET_MEMBER("", corrBankAccTransUpdate.getMbrIdOid());
						if (instCodeSP.existsKey("MBR_ID"))
							instCode = instCodeSP.getAsString("MBR_ID");
						
						spIn.put("INST_CODE", instCode);
					}

					spIn.put("INST_EFT_CODE", "");
					if (null != corrBankAccTransUpdate.getBankBranchOid()) {
						spBank = CashUtil.getBranchInfo(corrBankAccTransUpdate.getBankBranchOid());
						spIn.put("INST_EFT_CODE", spBank.getAsString("BANK_CODE"));
						spIn.put("INST_BRANCH_CODE", spBank.getAsString("BANK_BRANCH_CODE"));
						spIn.put("BANK_ACC_NO", corrBankAccTransUpdate.getAccountNo());
						spIn.put("NAME_SURNAME_TITLE", corrBankAccTransUpdate.getReceiverName());
					}
					spIn.put("EXPLANATION", corrBankAccTrans.getTransDesc());
					spIn.put("MSG_FUNCTION_OID", CashUtil.getDefinedMsgFuncOid(msgType, CashConstants.PURPOSE_MB14_APPROVE_DIVIDEND));
					spIn.put("PURPOSE", CashConstants.PURPOSE_MB14_APPROVE_DIVIDEND);
				}
				else if (corrBankAccTrans.getTransType().equals(CashConstants.BEDELLI)) {
					spIn.put("INST_TITLE", corrBankAccTransUpdate.getReceiverName());

					spBank = CashUtil.getBranchInfo(corrBankAccTransUpdate.getBankBranchOid());

					spIn.put("INST_EFT_CODE", spBank.getAsString("BANK_CODE"));
					spIn.put("INST_BRANCH_CODE", spBank.getAsString("BANK_BRANCH_CODE"));
					spIn.put("BANK_ACC_NO", corrBankAccTransUpdate.getAccountNo());
					spIn.put("EXPLANATION", corrBankAccTrans.getTransDesc());

					spIn.put("MSG_FUNCTION_OID", CashUtil.getDefinedMsgFuncOid(msgType, CashConstants.PURPOSE_MB14_APPROVE_ALLOTMENT));
					spIn.put("PURPOSE", CashConstants.PURPOSE_MB14_APPROVE_ALLOTMENT);
				}
				else if (corrBankAccTrans.getTransType().equals(CashConstants.KULLANILMAYAN_NAKIT_CIKISI)) {
					if (corrBankAccTransUpdate.getMbrIdOid() != null) {
						SP spMbr = CashUtil.call_ACCOUNT_GET_MEMBER("", corrBankAccTransUpdate.getMbrIdOid());

						spIn.put("INST_CODE", spMbr.getAsString("MBR_ID"));
						spIn.put("INST_TITLE", CashUtil.convertTurkishToEnglish(spMbr.getAsString("MBR_TITLE")));
					}

					spBank = CashUtil.getBranchInfo(corrBankAccTransUpdate.getBankBranchOid());

					spIn.put("INST_EFT_CODE", spBank.getAsString("BANK_CODE"));
					spIn.put("INST_BRANCH_CODE", spBank.getAsString("BANK_BRANCH_CODE"));
					spIn.put("BANK_ACC_NO", corrBankAccTransUpdate.getAccountNo());
					spIn.put("EXPLANATION", corrBankAccTrans.getTransDesc());

					spIn.put("MSG_FUNCTION_OID", CashUtil.getDefinedMsgFuncOid(msgType, CashConstants.PURPOSE_MB14_APPROVE_UNUSED_CASH));
					spIn.put("PURPOSE", CashConstants.PURPOSE_MB14_APPROVE_UNUSED_CASH);
				}
				else if (corrBankAccTrans.getTransType().equals(CashConstants.ITFALI)) {

					if (corrBankAccTransUpdate.getBankBranchOid() == null) {
						spIn.put("INST_BRANCH_CODE", spBank.getAsString("BANK_BRANCH_CODE"));
						spIn.put("BANK_ACC_NO", corrBankAccTrans.getCorrBankAccount().getAccountNo());
						spIn.put("ISIN", CashUtil.getIsinCode(corrBankAccTrans.getIsinOid()));
						String crrBAT = corrBankAccTrans.getTransDesc() == null ? "" : corrBankAccTrans.getTransDesc();
						spIn.put("REDEMPTION_EXPLANATION", crrBAT);
						spIn.put("REDEMPTION_BANK_CODE", "");
						spIn.put("REDEMPTION_BANK_BRANCH_CODE", "");
						spIn.put("REDEMPTION_ACCOUNT_NO", "");
						spIn.put("HESAPSAHIBIADSOYAD", "");

					}
					else if (!(corrBankAccTransUpdate.getBankBranchOid() == null)) {

						spIn.put("INST_BRANCH_CODE", spBank.getAsString("BANK_BRANCH_CODE"));
						spIn.put("BANK_ACC_NO", corrBankAccTrans.getCorrBankAccount().getAccountNo());
						spIn.put("ISIN", CashUtil.getIsinCode(corrBankAccTrans.getIsinOid()));
						spBank = CashUtil.getBranchInfo(corrBankAccTransUpdate.getBankBranchOid());
						String crrBAT = corrBankAccTrans.getTransDesc() == null ? "" : corrBankAccTrans.getTransDesc();
						spIn.put("REDEMPTION_EXPLANATION", crrBAT);
						spIn.put("REDEMPTION_BANK_CODE", spBank.getAsString("BANK_CODE"));
						spIn.put("REDEMPTION_BANK_BRANCH_CODE", spBank.getAsString("BANK_BRANCH_CODE"));
						spIn.put("REDEMPTION_ACCOUNT_NO", corrBankAccTransUpdate.getAccountNo());
						spIn.put("HESAPSAHIBIADSOYAD", corrBankAccTransUpdate.getReceiverName());

					}
					spIn.put("MSG_FUNCTION_OID", CashUtil.getDefinedMsgFuncOid(msgType, CashConstants.PURPOSE_MB14_APPROVE_REDEMPTION_PAYMENT));
					spIn.put("PURPOSE", CashConstants.PURPOSE_MB14_APPROVE_REDEMPTION_PAYMENT);
				}

				CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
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
