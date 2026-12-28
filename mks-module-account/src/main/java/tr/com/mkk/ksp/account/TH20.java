package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.AccIdentityCancelEntry;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;

/**
 * Onaylanmış hesap-kimlik eşleştirme işleminin iptali gerçekleştirilir.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Account)
public class TH20 implements KSPConstants, ErrorConstants {

	/**
	 * <b>Servis adi: </b>ACCOUNT_CANCEL_ACCOUNT_IDENTITY_ENTRY <br>
	 * <b>Amac: </b>Onaylanmış hesap-kimlik eşleştirme bilgilerini iptal eder.
	 * <br>
	 * <b>Spec: </b>TH20
	 * (https://confluence.mkk.com.tr/pages/viewpage.action?pageId=7604460) <br>
	 * <b>Input: </b>MEMBER_ID,ACC_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_ACCOUNT_IDENTITY_ENTRY)
	public SP processOrder_CANCEL_ACCOUNTIDENTITY_ENTRY(SP spBag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String mbrId = spBag.get("MEMBER_ID").toString();
			String accNo = spBag.get("ACC_NO").toString();

			String msgOID = spBag.get("MESSAGE_OID").toString();
			String userCode = spBag.get("SENDER").toString();
			String purpose = spBag.get("PURPOSE").toString();
			String userType = spBag.get("SENDER_TYPE").toString();
			boolean isKontrolleriYapilmasin = spBag.getAsString("CONTROL_FLAG").equals("0") ? false : true;

			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, KSPConstants.MKK_CODE, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının yetkisi olmalıdır.");
			}

			Account account = AccountUtil.getAccount(mbrId, accNo, true);
			if (account == null) {// kayıt yok veya var ama eşleşmiş
				throw new KSPException(ErrorConstants.TM19_errorCode,
						"ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no’ya ait durumu “Eşleşmemiş” olan bir kayıt olmalıdır.");
			}

			Query<?> query = session.createQuery("select aice from AccIdentityCancelEntry aice where aice.csdAccIdOid =:csdAccIdOid "
					+ " and aice.apFlag =:apFlag and aice.opStat =:opStat ");
			query.setParameter("csdAccIdOid", account.getObjid());
			query.setParameter("apFlag", AccountConstants.AP_FLAG_A);
			query.setParameter("opStat", AccountConstants.OP_STAT_GR);
			List list = query.list();
			if (list.size() > 0)
				throw new KSPException(ErrorConstants.TM697_errorCode, "");

			// Üye geçerlilik kontrolü yapılır. (Bk. OR44 Üye Geçerlilik
			// kontrolü)
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", mbrId);
			memberSP.put("USER_TYPE", userType);
			memberSP.put("MSG_TYPE", KSPConstants.HESAP);
			memberSP.put("MSG_FUNCTION", purpose);
			memberSP.put("SEND_OR_RECEIVE", SENDER);
			ServiceExecuter.execute(memberSP);

			// Hesap geçerlilik kontrolü yapılır
			SP accSP = new SP();
			accSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			accSP.put("MEMBER_ID", mbrId);
			accSP.put("ACC_NO", accNo);
			accSP.put("USER_TYPE", userType);
			accSP.put("MSG_TYPE", KSPConstants.HESAP);
			accSP.put("MSG_FUNCTION", purpose);
			accSP.put("SEND_OR_RECEIVE", SENDER);
			ServiceExecuter.execute(accSP);

			session.refresh(account);
			int identitySize = account.getAccountIdentities().size();
			if (identitySize == 0)
				throw new KSPException(ErrorConstants.TM19_errorCode, "");

			if (account.getJointAcc().equals(MUSTEREK_HESAP)) {
				BigDecimal sumPartnerPct = new BigDecimal(0);
				BigDecimal HUNDRED_PERCENT = new BigDecimal(100);

				Iterator iterAccIden = account.getAccountIdentities().iterator();
				while (iterAccIden.hasNext()) {
					AccountIdentity accIdentity = (AccountIdentity) iterAccIden.next();
					sumPartnerPct = sumPartnerPct.add(accIdentity.getPartnerPct());
					Investor inv = accIdentity.getInvestor();
					if (!isKontrolleriYapilmasin)
						if (INVESTOR_BANNED.equals(inv.getInvStat()))
							throw new KSPException(TM575_errorCode, "");
				}

				// Ortaklık payı toplamları 100 olmalıdır.
				if (account.getAccPartnershipType().equals(ORTAKLIK_TIPI_ORANSAL) && (sumPartnerPct.compareTo(HUNDRED_PERCENT) != 0))
					throw new KSPException(TM96_errorCode, "Ortaklık payı toplamları 100 olmalıdır.");
				// Ortaklık payları müşterek müteselsil hesaplar için 100
				// olmalıdır
				if (account.getAccPartnershipType().equals(ORTAKLIK_TIPI_MUTESELSIL)
						&& (sumPartnerPct.compareTo(HUNDRED_PERCENT.multiply(new BigDecimal(identitySize))) != 0))
					throw new KSPException(TM96_errorCode, "Ortaklık payları müşterek müteselsil hesaplar için 100 olmalıdır.");
			}
			if (!isKontrolleriYapilmasin) {
				String errors = controlAccDependency(account.getObjid(), account.getOpeningDate(), mbrId, accNo);
				if (errors.length() > 0) {
					throw new KSPException(TM580_errorCode, "Ekranda hatalar oluşmuştur.", new String[] { errors });
				}

				if (IFLAS.equals(account.getAccBannedStat()))
					throw new KSPException(TM574_errorCode, "");
			}

			AccIdentityCancelEntry accIdentityEntry = new AccIdentityCancelEntry();
			accIdentityEntry.setMsgIdOid(msgOID);
			accIdentityEntry.setApFlag(AccountConstants.AP_FLAG_A);
			accIdentityEntry.setCsdAccIdOid(account.getObjid());
			accIdentityEntry.setOpStat(AccountConstants.OP_STAT_GR);
			session.save(accIdentityEntry);

			spBag.put("ERROR_CODE", _0000_errorCode);
			spBag.put("TYPE", KSPConstants.HESAP);
			spBag.put("PURPOSE", purpose);
			spBag.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spBag);

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	public static String controlAccDependency(String accOid, String openDate, String mbrId, String accNo) throws KSPException {
		StringBuilder errors = new StringBuilder();

		try {
			BigDecimal sumBalance = AccountUtil.call_INSTRUCTION_GET_BALANCE(accOid);

			if (sumBalance.compareTo(new BigDecimal(-1)) != 0) {
				ErrorCode error = new ErrorCodeModel().findByErrorCode(TM498_errorCode);
				errors.append("\n" + error.getErrorCode() + ":" + error.getErrorDesc());
			}

			if (AccountUtil.call_AS_HAS_INV_SETT_DC_RECORD(openDate, mbrId, accNo)) {
				ErrorCode error = new ErrorCodeModel().findByErrorCode(TM509_errorCode);
				errors.append("\n" + error.getErrorCode() + ":" + error.getErrorDesc());
			}

			if (AccountUtil.call_MKK_RT_IS_ACCOUNT_IN_PL_ENTRY_TH20(accOid)) {
				ErrorCode error = new ErrorCodeModel().findByErrorCode(TM573_errorCode);
				errors.append("\n" + error.getErrorCode() + ":" + error.getErrorDesc());
			}

			if (AccountUtil.call_USUFRUCT_GET_USUFRUCT_BY_USUFRCUT_ACC_NO_OID(accOid)) {
				ErrorCode error = new ErrorCodeModel().findByErrorCode(TM572_errorCode);
				errors.append("\n" + error.getErrorCode() + ":" + error.getErrorDesc());
			}

			if (AccountUtil.call_UNKNOWNSHARE_IS_ACCOUNT_AVAILABLE(accOid)) {
				ErrorCode error = new ErrorCodeModel().findByErrorCode(TM577_errorCode);
				errors.append("\n" + error.getErrorCode() + ":" + error.getErrorDesc());
			}

			if (AccountUtil.call_TRANSFER_IS_ACCOUNT_AVAILABLE(accOid)) {
				ErrorCode error = new ErrorCodeModel().findByErrorCode(TM499_errorCode);
				errors.append("\n" + error.getErrorCode() + ":" + error.getErrorDesc());
			}

			if (AccountUtil.call_MUTUALFUND_IS_ACCOUNT_AVAILABLE(accOid)) {
				ErrorCode error = new ErrorCodeModel().findByErrorCode(TM500_errorCode);
				errors.append("\n" + error.getErrorCode() + ":" + error.getErrorDesc());
			}

			if (AccountUtil.call_HK_HAS_GROSS_DIVIDEND_REQUEST(accOid)) {
				ErrorCode error = new ErrorCodeModel().findByErrorCode(TM576_errorCode);
				errors.append("\n" + error.getErrorCode() + ":" + error.getErrorDesc());
			}

			if (AccountUtil.call_SV_IS_ACCOUNT_IN_DVP_CONTRACT(accOid)) {
				ErrorCode error = new ErrorCodeModel().findByErrorCode(TM578_errorCode);
				errors.append("\n" + error.getErrorCode() + ":" + error.getErrorDesc());
			}

			if (AccountUtil.call_MKK_IS_ACCOUNT_IN_OHSP_CONTRACT_MAP(accOid)) {
				ErrorCode error = new ErrorCodeModel().findByErrorCode(TM579_errorCode);
				errors.append("\n" + error.getErrorCode() + ":" + error.getErrorDesc());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return errors.toString();

	}

}