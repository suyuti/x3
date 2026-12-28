package tr.com.mkk.ksp.cash.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.cash.MB14;
import tr.com.mkk.ksp.cash.internal.CashConstants;
import tr.com.mkk.ksp.cash.internal.CashUtil;
import tr.com.mkk.ksp.cash.orm.CorrBankAccTrans;
import tr.com.mkk.ksp.cash.orm.CorrBankAccTransUpdate;
import tr.com.mkk.ksp.cash.orm.CorrBankAccount;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.util.SPUtil;

/**
 * @author osenkal
 * @author yyilmaz
 */
public class MB14AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MB14_GET_MISTAKEN_TRANS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MB14_GET_MISTAKEN_TRANS)
 public static CSBag getMistakenTransactions(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;

		String userType = CSSession.getSession().getSessionParameter("CORE_USER_TYPE").toString();
		String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

		try {
			String mbrClass = ServiceExecuter.execute(new SP().put("MEMBER_ID", senderMember).setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER))
					.getAsString("MBR_CLASS_CODE");
			outBag.put("MEMBER_CLASS", mbrClass);

			String mbrForQuery = " m.objid = corrBankAccTrans.mbrIdOid ";

			boolean mkkKullinicisiAkdanBagli = KSPConstants.ARACI_KURULUS.equals(mbrClass) && KSPConstants.MKK_KULLANICISI.equals(userType);
			boolean mkkKullinicisiIhdanBagli = KSPConstants.IHRACCI.equals(mbrClass) && KSPConstants.MKK_KULLANICISI.equals(userType);
			boolean araciKurulusKullanicisi = KSPConstants.ARACI_KURULUS.equals(mbrClass)
					&& (KSPConstants.ARACI_KURULUS_ANA_YETKILISI.equals(userType) || KSPConstants.ARACI_KURULUS_KULLANICISI.equals(userType));
			boolean ihracciKullanicisi = KSPConstants.IHRACCI.equals(mbrClass)
					&& (KSPConstants.IHRACCI_ANA_YETKILISI.equals(userType) || KSPConstants.IHRACCI_KULLANICISI.equals(userType)
							|| KSPConstants.ARACI_KURULUS_ANA_YETKILISI.equals(userType) || KSPConstants.ARACI_KURULUS_KULLANICISI.equals(userType));

			if (!mkkKullinicisiAkdanBagli && !mkkKullinicisiIhdanBagli) {
				mbrForQuery = " (m.objid = corrBankAccTrans.mbrIdOid  OR (corrBankAccTrans.mbrIdOid is null AND m.objid = corrBankAccTrans.issuerMbrIdOid)) ";
			}

			if (mkkKullinicisiIhdanBagli || ihracciKullanicisi)
				mbrForQuery = " m.objid = corrBankAccTrans.issuerMbrIdOid ";

			session = HibernateUtil.getSession();

			String queryStr = ("select corrBankAccTrans "
					+ "from CorrBankAccTrans corrBankAccTrans,Member m "
					+ "where corrBankAccTrans.errorCodeOid is not null "
					+ "and corrBankAccTrans.errorCodeOid <> :errorCodeOid "
					+ "and " + mbrForQuery
					+ "and corrBankAccTrans.opType =:exit "
					+ "and corrBankAccTrans.opStat =:entry "
					+ "and not exists "
					+ "(select cbatu "
					+ "from CorrBankAccTransUpdate cbatu "
					+ "where cbatu.opStat=:opStat "
					+ "and cbatu.corrBankAccTrans.objid = corrBankAccTrans.objid) ");

			if (mkkKullinicisiIhdanBagli || mkkKullinicisiAkdanBagli || araciKurulusKullanicisi || ihracciKullanicisi) {
				queryStr += " and m.mbrId=:senderMember";
			}

			if (araciKurulusKullanicisi || ihracciKullanicisi) {
				queryStr += " and corrBankAccTrans.transType='3'";
			}

			if (ihracciKullanicisi || mkkKullinicisiIhdanBagli) {
				queryStr += " and corrBankAccTrans.issuerMbrIdOid is not null";
			}

			Query<?> query = session.createQuery(queryStr);

			query.setParameter("errorCodeOid", new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
			query.setParameter("opStat", KSPConstants.ORDER_STATUE_ENTER);
			query.setParameter("entry", KSPConstants.ORDER_STATUE_ENTER);
			query.setParameter("exit", KSPConstants.OUTPUT);

			if (mkkKullinicisiIhdanBagli || mkkKullinicisiAkdanBagli || araciKurulusKullanicisi || ihracciKullanicisi) {
				query.setParameter("senderMember", senderMember);
			}
			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				CorrBankAccTrans corrBankAccTrans = (CorrBankAccTrans) list.get(i);
				CorrBankAccount corrBankAccount = corrBankAccTrans.getCorrBankAccount();
				SP spCorrBank = CashUtil.getBranchInfo(corrBankAccount.getBankBranchCodeOid());

				outBag.put("TABLE", i, "CORR_BANK", spCorrBank.getAsString("BANK_NAME"));
				outBag.put("TABLE", i, "BANK_CODE", spCorrBank.getAsString("BANK_CODE"));
				outBag.put("TABLE", i, "BANK_NAME", spCorrBank.getAsString("BANK_NAME"));
				outBag.put("TABLE", i, "CORR_BANK_ACC", corrBankAccount.getAccountNo());
				outBag.put("TABLE", i, "VALOR_DATE", corrBankAccTrans.getValorDate());
				outBag.put("TABLE", i, "TRANS_TYPE", corrBankAccTrans.getTransType());

				if (corrBankAccTrans.getIssuerMbrIdOid() != null) {
					String issuerMbrId = null;
					SP issuerMbrIdSP = CashUtil.call_ACCOUNT_GET_MEMBER("", corrBankAccTrans.getIssuerMbrIdOid());
					if (issuerMbrIdSP.existsKey("MBR_ID"))
						issuerMbrId = issuerMbrIdSP.getAsString("MBR_ID");

					outBag.put("TABLE", i, "ISSUER_MBR_ID", issuerMbrId);
				}
				else
					outBag.put("TABLE", i, "ISSUER_MBR_ID", "");

				if (corrBankAccTrans.getMbrIdOid() != null) {
					String mbrId = null;
					SP mbrIdSP = CashUtil.call_ACCOUNT_GET_MEMBER("", corrBankAccTrans.getMbrIdOid());
					if (mbrIdSP.existsKey("MBR_ID"))
						mbrId = mbrIdSP.getAsString("MBR_ID");
					outBag.put("TABLE", i, "MBR_ID", mbrId);
				}
				else
					outBag.put("TABLE", i, "MBR_ID", "");

				if (corrBankAccTrans.getRuOid() != null)
					outBag.put("TABLE", i, "RU_REFNO", corrBankAccTrans.getRuOid());
				else
					outBag.put("TABLE", i, "RU_REFNO", "");

				if (corrBankAccTrans.getIsinOid() != null)
					outBag.put("TABLE", i, "ISIN", CashUtil.getIsinCode(corrBankAccTrans.getIsinOid()));
				else
					outBag.put("TABLE", i, "ISIN", "");

				outBag.put("TABLE", i, "AMOUNT", corrBankAccTrans.getAmount().toString());
				outBag.put("TABLE", i, "MKK_PAYMENT_REFNO", corrBankAccTrans.getPaymentRefNo());
				outBag.put("TABLE", i, "TRANS_DESC", corrBankAccTrans.getTransDesc());
				outBag.put("TABLE", i, "ERROR_DESC", CacheHelper.getCacheByOid(corrBankAccTrans.getErrorCodeOid(), ErrorCode.class).getErrorDesc());
				outBag.put("TABLE", i, "CURRENCY", CashUtil.getCurrCodeFromOid(corrBankAccTrans.getCurrCodeOid()));
				outBag.put("TABLE", i, "TRANS_OID", corrBankAccTrans.getObjid());

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MB14_GET_MISTAKEN_TRANS_UPDATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MB14_GET_MISTAKEN_TRANS_UPDATE)
 public static CSBag getMistakenTransactionsWithUpdates(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		Session session = null;

		String userType = CSSession.getSession().getSessionParameter("CORE_USER_TYPE").toString();
		String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

		try {
			String mbrClass = ServiceExecuter.execute(new SP().put("MEMBER_ID", senderMember).setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER))
					.getAsString("MBR_CLASS_CODE");

			session = HibernateUtil.getSession();

			StringBuilder fromStatement = new StringBuilder("cbatu from CorrBankAccTransUpdate cbatu ");
			StringBuilder whereStatement = new StringBuilder("where cbatu.opStat=:opStat ");

			boolean mkkKullinicisiAkdanBagli = KSPConstants.ARACI_KURULUS.equals(mbrClass) && KSPConstants.MKK_KULLANICISI.equals(userType);
			boolean mkkKullinicisiIhdanBagli = KSPConstants.IHRACCI.equals(mbrClass) && KSPConstants.MKK_KULLANICISI.equals(userType);
			boolean araciKurulusKullanicisi = KSPConstants.ARACI_KURULUS.equals(mbrClass)
					&& (KSPConstants.ARACI_KURULUS_ANA_YETKILISI.equals(userType) || KSPConstants.ARACI_KURULUS_KULLANICISI.equals(userType));
			boolean ihracciKullanicisi = KSPConstants.IHRACCI.equals(mbrClass)
					&& (KSPConstants.IHRACCI_ANA_YETKILISI.equals(userType) || KSPConstants.IHRACCI_KULLANICISI.equals(userType)
							|| KSPConstants.ARACI_KURULUS_ANA_YETKILISI.equals(userType) || KSPConstants.ARACI_KURULUS_KULLANICISI.equals(userType));

			if (mkkKullinicisiAkdanBagli || araciKurulusKullanicisi) {
				fromStatement.append(",Member m ");
				whereStatement.append("and cbatu.corrBankAccTrans.mbrIdOid=m.objid ");
				if (araciKurulusKullanicisi)
					whereStatement.append("and cbatu.corrBankAccTrans.transType='3' ");
				whereStatement.append(" and m.mbrId=:senderMember ");
			}

			if (mkkKullinicisiIhdanBagli || ihracciKullanicisi) {
				fromStatement.append(",Member m ");
				whereStatement.append("and cbatu.corrBankAccTrans.issuerMbrIdOid=m.objid ");
				if (ihracciKullanicisi) {
					whereStatement.append("and cbatu.corrBankAccTrans.transType='3' ");
					whereStatement.append("and cbatu.corrBankAccTrans.issuerMbrIdOid is not null ");
				}
				whereStatement.append(" and m.mbrId=:senderMember ");
			}

			StringBuilder queryStr = new StringBuilder("select ");
			queryStr.append(fromStatement);
			queryStr.append(whereStatement);

			Query<?> query = session.createQuery(queryStr.toString());

			query.setParameter("opStat", KSPConstants.ORDER_STATUE_ENTER);

			if (mkkKullinicisiIhdanBagli || mkkKullinicisiAkdanBagli || araciKurulusKullanicisi || ihracciKullanicisi) {
				query.setParameter("senderMember", senderMember);
			}

			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				CorrBankAccTransUpdate cbatu = (CorrBankAccTransUpdate) list.get(i);
				CorrBankAccTrans corrBankAccTrans = cbatu.getCorrBankAccTrans();
				CorrBankAccount corrBankAccount = corrBankAccTrans.getCorrBankAccount();
				SP spCorrBank = CashUtil.getBranchInfo(corrBankAccount.getBankBranchCodeOid());
				if (spCorrBank.existsKey("BANK_NAME"))
					outBag.put("TABLE", i, "CORR_BANK", spCorrBank.getAsString("BANK_NAME"));
				outBag.put("TABLE", i, "CORR_BANK_ACC", corrBankAccount.getAccountNo());
				outBag.put("TABLE", i, "VALOR_DATE", corrBankAccTrans.getValorDate());
				outBag.put("TABLE", i, "TRANS_TYPE", corrBankAccTrans.getTransType());

				if (corrBankAccTrans.getIssuerMbrIdOid() != null) {
					String issuerMbrId = null;
					SP issuerMbrIdSP = CashUtil.call_ACCOUNT_GET_MEMBER("", corrBankAccTrans.getIssuerMbrIdOid());
					if (issuerMbrIdSP.existsKey("MBR_ID"))
						issuerMbrId = issuerMbrIdSP.getAsString("MBR_ID");

					outBag.put("TABLE", i, "ISSUER_MBR_ID", issuerMbrId);
				}
				else
					outBag.put("TABLE", i, "ISSUER_MBR_ID", "");

				if (corrBankAccTrans.getMbrIdOid() != null) {
					String mbrId = null;
					SP mbrIdSP = CashUtil.call_ACCOUNT_GET_MEMBER("", corrBankAccTrans.getMbrIdOid());
					if (mbrIdSP.existsKey("MBR_ID"))
						mbrId = mbrIdSP.getAsString("MBR_ID");
					outBag.put("TABLE", i, "MBR_ID", mbrId);
				}
				else
					outBag.put("TABLE", i, "MBR_ID", "");

				if (corrBankAccTrans.getRuOid() != null)
					outBag.put("TABLE", i, "RU_REFNO", corrBankAccTrans.getRuOid());
				else
					outBag.put("TABLE", i, "RU_REFNO", "");

				if (corrBankAccTrans.getIsinOid() != null)
					outBag.put("TABLE", i, "ISIN", CashUtil.getIsinCode(corrBankAccTrans.getIsinOid()));
				else
					outBag.put("TABLE", i, "ISIN", "");

				outBag.put("TABLE", i, "AMOUNT", corrBankAccTrans.getAmount().toString());
				outBag.put("TABLE", i, "MKK_PAYMENT_REFNO", corrBankAccTrans.getPaymentRefNo());
				outBag.put("TABLE", i, "TRANS_DESC", cbatu.getDescription());
				outBag.put("TABLE", i, "ERROR_DESC", CacheHelper.getCacheByOid(corrBankAccTrans.getErrorCodeOid(), ErrorCode.class).getErrorDesc());
				outBag.put("TABLE", i, "CURRENCY", CashUtil.getCurrCodeFromOid(corrBankAccTrans.getCurrCodeOid()));
				outBag.put("TABLE", i, "TRANS_OID", corrBankAccTrans.getObjid());

				outBag.put("TABLE", i, "VALOR_DATE_UPDATE", cbatu.getValorDate());

				if (cbatu.getBankBranchOid() != null) {
					spCorrBank.clear();
					spCorrBank = CashUtil.getBranchInfo(cbatu.getBankBranchOid());
					if (spCorrBank.existsKey("BANK_CODE"))
						outBag.put("TABLE", i, "BANK_CODE_UPDATE", spCorrBank.getAsString("BANK_CODE"));
					if (spCorrBank.existsKey("BANK_NAME"))
						outBag.put("TABLE", i, "BANK_NAME_UPDATE", spCorrBank.getAsString("BANK_NAME"));
					if (spCorrBank.existsKey("BANK_BRANCH_CODE"))
						outBag.put("TABLE", i, "BANK_BRANCH_CODE_UPDATE", spCorrBank.getAsString("BANK_BRANCH_CODE"));
					if (spCorrBank.existsKey("BANK_BRANCH_NAME"))
						outBag.put("TABLE", i, "BANK_BRANCH_NAME_UPDATE", spCorrBank.getAsString("BANK_BRANCH_NAME"));

					outBag.put("TABLE", i, "ACCOUNT_NO_UPDATE", cbatu.getAccountNo());
					outBag.put("TABLE", i, "RECEIVER_NAME_UPDATE", cbatu.getReceiverName());
				}

				if (cbatu.getMbrIdOid() != null) {
					String mbrIdUpdate = null;
					SP mbrIdUpdateSP = CashUtil.call_ACCOUNT_GET_MEMBER("", cbatu.getMbrIdOid());
					if (mbrIdUpdateSP.existsKey("MBR_ID"))
						mbrIdUpdate = mbrIdUpdateSP.getAsString("MBR_ID");

					outBag.put("TABLE", i, "MBR_ID_UPDATE", mbrIdUpdate);
				}
				outBag.put("TABLE", i, "TRANS_UPDATE_OID", cbatu.getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MB14_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		String userType = CSSession.getSession().getSessionParameter("CORE_USER_TYPE").toString();
		try {
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			SPUtil.copyCSBagIntoSP(inBag, spIn);

			spIn.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spIn.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spIn.put("USERTYPE", userType);

			String purposeCode = inBag.get("PURPOSE").toString();
			String purpose = "";

			// Basilan butona gore PURPOSE key'i set edilir.
			if (purposeCode.equals("1"))
				purpose = CashConstants.PURPOSE_CORRBANK_TRANS_UPDATE_ENTRY;
			else if (purposeCode.equals("2"))
				purpose = CashConstants.PURPOSE_CORRBANK_TRANS_UPDATE_APPROVE;
			else if (purposeCode.equals("3"))
				purpose = CashConstants.PURPOSE_CORRBANK_TRANS_UPDATE_CANCEL;

			spIn.put("TYPE", KSPConstants.CASH);
			spIn.put("PURPOSE", purpose);
			spIn.put("BANK_CODE", inBag.get("BANK_CODE").toString());
			inBag.remove("PURPOSE");
			inBag.put("TYPE", KSPConstants.CASH);
			inBag.put("PURPOSE", purpose);
			SP spMessOut = null;
			if (senderMember.equals(KSPConstants.MKK_CODE) && userType.equals(KSPConstants.MKK_KULLANICISI)) {
				throw new KSPException(ErrorConstants.MB041_errorCode, "MKK üyesinden işlem yapılamaz.");
			}
			spMessOut = createMessage(inBag, KSPConstants.CASH, purpose);

			spIn.put("MESSAGE_ID", spMessOut.getAsString("MESSAGE_ID"));
			spIn.put("MESSAGE_OID", spMessOut.getAsString("MESSAGE_OID"));
			spIn.put("ORDER_INDEX", "1");

			// MB14 Giris durumunda Türkçe karakter kontrolü
			if (spIn.existsKey("DESC")) {
				String comment = spIn.getAsString("DESC");
				if (comment.indexOf("ç") != -1 || comment.indexOf("Ç") != -1 ||
						comment.indexOf("ğ") != -1 || comment.indexOf("Ğ") != -1 ||
						comment.indexOf("ı") != -1 || comment.indexOf("İ") != -1 ||
						comment.indexOf("ö") != -1 || comment.indexOf("Ö") != -1 ||
						comment.indexOf("ş") != -1 || comment.indexOf("Ş") != -1 ||
						comment.indexOf("ü") != -1 || comment.indexOf("Ü") != -1) {
					ExceptionHandler.throwCSException("'Açıklama' sahasına Türkçe karakter girilemez");
				}
			}

			if (purposeCode.equals("1")) {
				// Giriş işlemleri
				MB14.insertCorrBankTransUpdate(spIn);
			}
			else if (purposeCode.equals("2")) {
				// Onay İşlemleri
				MB14.approveCorrBankTransUpdate(spIn);
			}
			else if (purposeCode.equals("3")) {
				// İptal İşlemleri
				MB14.cancelCorrBankTransUpdate(spIn);
			}

			outBag.put("CORE_MESSAGE", "Mesajınız " + spMessOut.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * MKK_MBAU_IS_VALID_IBAN
	 * 
	 * @param inBag{IBAN}
	 * @return outBag{IS_VALID}
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MBAU_IS_VALID_IBAN, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MBAU_IS_VALID_IBAN)
 public static CSBag isValidIban(CSBag inBag) throws CSException {

		try {
			String iban = inBag.get("IBAN").toString();

			SP ibanSP = new SP();
			ibanSP.setServiceName(MksServiceEnum.COMMONS_IS_IBAN_VALID);
			ibanSP.put("IBAN", iban);
			return SPUtil.copySPIntoCSBag(ServiceExecuter.execute(ibanSP));

		}
		catch (Exception e) {
			handleException(e);
		}
		return null;
	}
}
