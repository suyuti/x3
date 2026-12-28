package tr.com.mkk.ksp.retention;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.retention.internal.RetentionConstants;
import tr.com.mkk.ksp.retention.internal.RetentionUtil;
import tr.com.mkk.ksp.securities.orm.PaymentBanEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Hapis işlemleri kapsamında yer alan "Hapis Giriş" ekranının fonksiyonlarını
 * çalıştıran metotların classı.
 * 
 * @author ocilingir
 * @version v1.0 18.10.2004
 */
@Component(name = MksComponent.Retention)
public class PB10 {

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile
	 * veritabanına kaydedilecek olan hapis giriş bilgilerinin
	 * varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Hapis Giriş bilgilerini karşılayan metottan
	 *            gelen ve hapis giriş bilgileri için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *            paket.
	 * @throws KSPException
	 */
	public static void validator_NEW(SP spin) throws KSPException {
		if (spin.get(RetentionConstants.LBL_INV_ACCNO) == null
				|| spin.getAsString(RetentionConstants.LBL_INV_ACCNO).trim().equals(RetentionConstants.BLANK)) {
			throw new KSPException(ErrorConstants.Y003_errorCode, "Gönderen hesap bilgisi dolu olmalıdır.");
		}
		if (spin.get(RetentionConstants.LBL_INV_SUB_ACCNO) == null
				|| spin.getAsString(RetentionConstants.LBL_INV_SUB_ACCNO).trim().equals(RetentionConstants.BLANK)) {
			throw new KSPException(ErrorConstants.Y009_errorCode, "Gönderen alt hesap bilgisi dolu olmalıdır.");
		}
		if (spin.get(RetentionConstants.LBL_MIC) == null || spin.getAsString(RetentionConstants.LBL_MIC).trim().equals(RetentionConstants.BLANK)) {
			throw new KSPException(ErrorConstants.H002_errorCode, "MIC bilgisi dolu olmalıdır.");
		}
		if (spin.get(RetentionConstants.LBL_ISIN) == null || spin.getAsString(RetentionConstants.LBL_ISIN).trim().equals(RetentionConstants.BLANK)) {
			throw new KSPException(ErrorConstants.HP10_errorCode, "ISIN bilgisi dolu olmalıdır.");
		}
		if (spin.get(RetentionConstants.LBL_ADD_DEF) == null
				|| spin.getAsString(RetentionConstants.LBL_ADD_DEF).trim().equals(RetentionConstants.BLANK)) {
			throw new KSPException(ErrorConstants.H074_errorCode, "Ek tanım bilgisi dolu olmalıdır.");
		}
		if (spin.get(RetentionConstants.LBL_RET_AMOUNT) == null
				|| spin.getAsString(RetentionConstants.LBL_RET_AMOUNT).trim().equals(RetentionConstants.BLANK)
				|| spin.getAsString(RetentionConstants.LBL_RET_AMOUNT).trim().equals("0.000")) {
			throw new KSPException(ErrorConstants.B066_errorCode, "Opozeye Aktarılacak Miktar bilgisi dolu olmalıdır.");
		}
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile
	 * veritabanına kaydedilecek olan hapis giriş bilgilerinin doğruluğunu
	 * kontrol ederek veritabanına kaydetme işlemini gerçekleştiren metot.
	 * Girişi yapanın yetki seviyesine göre hapis giriş onay aşamasını tetikler.
	 * 
	 * @param spin Ekrandan gelen Hapis Giriş bilgilerini karşılayan metottan
	 *            gelen ve hapis giriş bilgileri için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *            paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini
	 *         içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *         paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP)
	 *      Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran
	 *      servisin çağırdığı class'ın metodu(servis ismi : ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP)
	 *      Parametre olarak gönderilen bilgilere ait olan üyenin istekte
	 *      bulunduğu fonksiyon üzerinde yetkisinin olup olmadığı bilgisini
	 *      kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP)
	 *      Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol
	 *      edip ilgili kıymete ait objid'yi çeken metot(servis ismi :
	 *      SECURITIES_VALIDATE_ISIN_MIC)
	 * @see tr.com.mkk.ksp.account.internal.InvestorUtil#getInvestorsByMbrAccNo(SP)
	 *      İlgili hesaba ait yat?r?mc?lar? çeken metot(servis ismi :
	 *      ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO).
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateAddDefCode(SP)
	 *      Gönderilen ek tanım bilgilerine göre o ek tanımın geçerliliğini
	 *      kontrol edip ilgili ek tanıma ait bilgileri çeken metot(servis ismi
	 *      : SECURITIES_VALIDATE_SEC_ADDEF)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#validateAccount(SP)
	 *      Gönderilen çeşitli hesap bilgilerine göre o hesabın geçerliliğini
	 *      kontrol edip ilgili hesaba ait bilgileri çeken metot(servis ismi :
	 *      ACCOUNT_VALIDATE_ACCOUNT)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP)
	 *      Gönderilen ek tanım ile o ek tanıma ait bütün bilgileri sistemden
	 *      çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP)
	 *      Üye id'si ve hesap numarası bilgilerine göre sistemden ilgili hesaba
	 *      ait bilgileri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.instruction.internal.BalanceUtil#getAccountBalances(SP)
	 *      Gönderilen çeşitli hesap bilgilerine göre o hesaba ait bütün bakiye
	 *      bilgileri çeken metot(servis ismi :
	 *      INSTRUCTION_GET_ACCOUNT_BALANCES)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP)
	 *      İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek
	 *      olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.OPPOSE_SAVE, validatorMethod = "validator_NEW")
	public SP processOrder_NEW(SP spin) throws KSPException {
		String ordIndx = RetentionConstants.BLANK;
		String investorAccNo = RetentionConstants.BLANK;
		String investorSubAccNo = RetentionConstants.BLANK;
		String subAccOid = RetentionConstants.BLANK;
		String mic = RetentionConstants.BLANK;
		String isin = RetentionConstants.BLANK;
		String secAddDefCode = RetentionConstants.BLANK;
		String investorMember = RetentionConstants.BLANK;
		String senderMember = RetentionConstants.BLANK;
		String userCode = RetentionConstants.BLANK;
		String mbrOid = RetentionConstants.BLANK;
		String addDefCodeOid = RetentionConstants.BLANK;
		String invAccNoOid = RetentionConstants.BLANK;
		String isinMicOid = RetentionConstants.BLANK;
		String accIdOid = RetentionConstants.BLANK;
		String description = RetentionConstants.BLANK;
		String msgIdOid = RetentionConstants.BLANK;
		BigDecimal amount;
		BigDecimal invBalance;
		BigDecimal retRefNo;
		PaymentBanEntry payBanEnt;
		Session session = null;
		SP member = null;
		SP senderMbr = null;
		SP temper = null;

		try {
			msgIdOid = spin.getAsString("MESSAGE_OID");
			ordIndx = spin.getAsString(RetentionConstants.LBL_ORDER_INDEX);
			investorAccNo = spin.get(RetentionConstants.LBL_INV_ACCNO).toString();
			investorSubAccNo = spin.get(RetentionConstants.LBL_INV_SUB_ACCNO).toString();
			mic = spin.get(RetentionConstants.LBL_MIC).toString();
			isin = spin.get(RetentionConstants.LBL_ISIN).toString();
			secAddDefCode = spin.get(RetentionConstants.LBL_ADD_DEF).toString();
			amount = new BigDecimal(spin.get(RetentionConstants.LBL_RET_AMOUNT).toString());
			description = spin.get(RetentionConstants.LBL_DESC).toString();
			investorMember = spin.getAsString("INV_MBR_ID");
			senderMember = spin.getAsString(RetentionConstants.LBL_SENDER_MEMBER);
			userCode = spin.getAsString(RetentionConstants.LBL_SENDER);
			member = RetentionUtil.getMemberById(investorMember);
			senderMbr = RetentionUtil.getMemberById(senderMember);
			mbrOid = member.getAsString(RetentionConstants.LBL_MBR_OID);

			// Gönderen üye MKK olmalıdır.
			if (!senderMember.equals(KSPConstants.MKK_CODE)) {
				throw new KSPException(ErrorConstants.M048_errorCode, "Mesajı gönderen MKK olmalıdır.");
			}

			RetentionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, senderMember, KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_NEW_OPPOSE_REQUEST);

			temper = RetentionUtil.validateIsinMic(isin, mic, spin.getAsString("SENDER_TYPE"), KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_NEW_OPPOSE_REQUEST);
			isinMicOid = temper.getAsString(RetentionConstants.LBL_ISIN_MIC_OID);
			temper.clear();
			temper = RetentionUtil.getInvestorFromMemAccOid(investorAccNo, investorMember);
			if (temper.isEmpty()) {
				throw new KSPException(ErrorConstants.Y180_errorCode, "Hesap numarası eşleşmemiştir.");
			}
			temper.clear();
			temper = RetentionUtil.validateAddDef(secAddDefCode, spin.getAsString("SENDER_TYPE"), KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_NEW_OPPOSE_REQUEST, KSPConstants.SENDER, senderMbr.getAsString(RetentionConstants.LBL_MBR_OID));
			addDefCodeOid = temper.getAsString(RetentionConstants.LBL_ADD_DEF_CODE_OID);
			temper.clear();
			temper.put(RetentionConstants.LBL_USER_TYPE, spin.getAsString("SENDER_TYPE"));
			temper.put(RetentionConstants.LBL_MSG_TYPE, KSPConstants.HAPIS);
			temper.put(RetentionConstants.LBL_MSG_FUNCTION, RetentionConstants.PURPOSE_NEW_OPPOSE_REQUEST);
			temper.put(RetentionConstants.LBL_SEND_OR_RECEIVE, KSPConstants.SENDER);
			temper.put(RetentionConstants.LBL_MEMBER_ID, investorMember);
			temper.put(RetentionConstants.LBL_ACC_NO, investorAccNo);
			temper = RetentionUtil.validateAccount(temper);
			accIdOid = temper.getAsString(RetentionConstants.LBL_ACC_OID);
			temper.clear();
			subAccOid = RetentionUtil.getSubAccountFromCode(investorSubAccNo).getAsString(RetentionConstants.LBL_SUB_ACC_OID);
			invAccNoOid = RetentionUtil.getAccountById(investorMember, investorAccNo).getAsString(RetentionConstants.LBL_ACC_OID);
			temper.put(RetentionConstants.LBL_ACCOUNT_OID, invAccNoOid);
			temper.put(RetentionConstants.LBL_SUBACCOUNT_OID, subAccOid);
			temper.put(RetentionConstants.LBL_ISINMIC_OID, isinMicOid);
			temper.put(RetentionConstants.LBL_ADD_DEF_CODE_OID, addDefCodeOid);
			try {
				invBalance = new BigDecimal(
						RetentionUtil.getAccountBalances(temper).getAsString(RetentionConstants.LBL_BALANCE, 0, RetentionConstants.LBL_BALANCE));
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.B055_errorCode, "Yatırımcı hesabına ait uygun bakiye bulunamadı.");
			}
			temper.clear();
			if (invBalance.subtract(amount).toBigInteger().signum() >= 0) {
				payBanEnt = new PaymentBanEntry();
				payBanEnt.setMsgIdOid(msgIdOid);
				// payBanEnt.setMsgSeqNo(new BigDecimal(ordIndx));
				payBanEnt.setAccountIdOid(accIdOid);
				payBanEnt.setAddDefCodeOid(addDefCodeOid);
				payBanEnt.setAmount(amount);
				payBanEnt.setIsinMicOid(isinMicOid);
				payBanEnt.setOpStat(KSPConstants.HP_ENTER);
				payBanEnt.setOpType(RetentionConstants.VAL_OPPOSE_ENTER);
				payBanEnt.setRecordStatus(RetentionConstants.VAL_STATUS_AKTIF);
				payBanEnt.setPaymentBansComment(description);
				retRefNo = new BigDecimal(RetentionUtil.getPaymentBanRefNum());
				payBanEnt.setPaymentBansRefNo(retRefNo);
				payBanEnt.setSubAccountCodeOid(subAccOid);
				payBanEnt.setMbrIdOid(mbrOid);
				payBanEnt.setEntUserCode(userCode);

				session = HibernateUtil.getSession();
				session.save(payBanEnt);
				session.flush();

			}
			else {
				throw new KSPException(ErrorConstants.B056_errorCode, "Yatırımcı hesabına ait uygun bakiye bulunamadı.");
			}

			// Bildirim Sistemi
			spin.put(RetentionConstants.LBL_RETREFNO, retRefNo);
			RetentionUtil.call_NOTIFICATION(spin, ordIndx, ErrorConstants._0000_errorCode, "İşlem Başarı İle Gerçekleştirilmiştir.");

			/**
			 * Onay yetkisi olan kullanıcının onay yapması sağlanır.
			 */
			boolean hasPrivilege = false;
			try {
				RetentionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, senderMember, KSPConstants.HAPIS,
						RetentionConstants.PURPOSE_APPROVE_OPPOSE_REQUEST);
				hasPrivilege = true;
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}

			if (hasPrivilege) {
				spin.remove("MSG_FUNCTION_OID");
				spin.put(RetentionConstants.LBL_RETREFNO, retRefNo);
				spin.put(RetentionConstants.LBL_MBR_ID, investorMember);
				spin.put("PURPOSE", RetentionConstants.PURPOSE_APPROVE_OPPOSE_REQUEST);
				spin.setServiceName(MksServiceEnum.OPPOSE_ACCEPT);

				ServiceExecuter.execute(spin);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spin;
	}

}