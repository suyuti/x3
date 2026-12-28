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
 * Hapis işlemleri kapsamında yer alan "Opoze Kaldırma Giriş" ekranının
 * fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author ocilingir
 * @version v1.0 18.10.2004
 */
@Component(name = MksComponent.Retention)
public class PB14 {

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile
	 * veritabanına kaydedilecek olan hapis kaldırma giriş bilgilerinin
	 * varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Hapis Kaldırma Giriş bilgilerini karşılayan
	 *            metottan gelen ve hapis kaldırma giriş bilgileri için gerekli
	 *            bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP
	 *            SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validator_NEW(SP spin) throws KSPException {

	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile
	 * veritabanına kaydedilecek olan hapis kaldırma giriş bilgilerinin
	 * doğruluğunu kontrol ederek veritabanına kaydetme işlemini gerçekleştiren
	 * metot. Girişi yapanın yetki seviyesine göre hapis kaldırma giriş onay
	 * aşamasını tetikler.
	 * 
	 * @param spin Ekrandan gelen Hapis Kaldırma Giriş bilgilerini karşılayan
	 *            metottan gelen ve hapis kaldırma giriş bilgileri için gerekli
	 *            bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP
	 *            SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini
	 *         içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *         paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP)
	 *      Parametre olarak gönderilen bilgilere ait olan üyenin istekte
	 *      bulunduğu fonksiyon üzerinde yetkisinin olup olmadığı bilgisini
	 *      kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP)
	 *      Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran
	 *      servisin çağırdığı class'ın metodu(servis ismi : ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP)
	 *      İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek
	 *      olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.OPPOSE_REMOVE_SAVE, validatorMethod = "validator_NEW")
	public SP processOrder_NEW(SP spin) throws KSPException {
		Session session = null;
		try {
			String orderIndex = spin.getAsString(RetentionConstants.LBL_ORDER_INDEX);
			String userCode = spin.getAsString(RetentionConstants.LBL_SENDER);
			String userType = spin.getAsString("SENDER_TYPE");
			String senderMember = spin.getAsString(RetentionConstants.LBL_SENDER_MEMBER);
			String messageType = spin.getAsString(RetentionConstants.LBL_TYPE);
			String messagePurpose = spin.getAsString(RetentionConstants.LBL_PURPOSE);
			String description = spin.getAsString(RetentionConstants.LBL_DESC);
			String msgOid = spin.getAsString(RetentionConstants.LBL_MESSAGE_OID);
			RetentionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, senderMember, KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_NEW_OPPOSE_RELEASE);

			String mbrId = spin.getAsString(RetentionConstants.LBL_MBR_ID);
			SP member = RetentionUtil.getMemberById(mbrId);
			if (member.getAsString(RetentionConstants.LBL_MBR_OP_STAT).equals(KSPConstants.GECICI_ISLEM_YAPAMAZ)) {
				throw new KSPException(ErrorConstants.U026_errorCode, " Üye işlem durumu = “MKK da işlem yapamaz ” olmamalıdır.");
			}
			String mic = spin.getAsString(RetentionConstants.LBL_MIC);
			String isin = spin.getAsString(RetentionConstants.LBL_ISIN);
			SP isinMic = RetentionUtil.validateIsin(isin, mic, userType, messageType, messagePurpose);
			String isinMicOid = isinMic.getAsString("ISIN_MIC_OID");

			SP temper = RetentionUtil.validateAddDef(spin.getAsString(RetentionConstants.LBL_ADD_DEF), userType, KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_NEW_OPPOSE_RELEASE, KSPConstants.SENDER, member.getAsString(RetentionConstants.LBL_MBR_OID));
			String addDefCodeOid = temper.getAsString("ADD_DEF_CODE_OID");
			temper.clear();
			String accNo = spin.getAsString(RetentionConstants.LBL_UYE_HESAP);
			String accNoOid = RetentionUtil.getAccountById(mbrId, accNo).getAsString("ACC_OID");
			temper.put(RetentionConstants.LBL_USER_TYPE, userType);
			temper.put(RetentionConstants.LBL_MSG_TYPE, KSPConstants.HAPIS);
			temper.put(RetentionConstants.LBL_MSG_FUNCTION, RetentionConstants.PURPOSE_NEW_OPPOSE_RELEASE);
			temper.put(RetentionConstants.LBL_SEND_OR_RECEIVE, KSPConstants.SENDER);
			temper.put(RetentionConstants.LBL_ACC_OID, accNoOid);
			RetentionUtil.validateAccount(temper);

			BigDecimal canRetRefNo = new BigDecimal(RetentionUtil.getPaymentBanRefNum());
			String subAccOid = RetentionUtil.getSubAccountFromCode(KSPConstants.OPPOSE_ALT_HESABI).getAsString(RetentionConstants.LBL_SUB_ACC_OID);
			SP balSP = new SP();
			balSP.put("ACCOUNT_OID", accNoOid);
			balSP.put("ISINMIC_OID", isinMicOid);
			balSP.put("SUBACCOUNT_OID", subAccOid);
			balSP.put("ADD_DEF_CODE_OID", addDefCodeOid);
			balSP = RetentionUtil.getAccountBalances(balSP);
			BigDecimal balance = new BigDecimal(0);
			if (balSP.get("BALANCE_COUNT").toInteger() > 0)
				balance = balSP.get("BALANCE", 0, "BALANCE").toBigDecimal();

			BigDecimal removeAmount = new BigDecimal(spin.getAsString(RetentionConstants.LBL_RET_RMV_AMOUNT));

			if (balance.compareTo(removeAmount) < 0) {
				throw new KSPException(ErrorConstants.B044_errorCode, "Kaldırılacak hapis adedi kalan hapis adedinden büyük olamaz.");
			}

			session = HibernateUtil.getSession();
			PaymentBanEntry payBan = new PaymentBanEntry();
			payBan.setAccountIdOid(accNoOid);
			payBan.setAddDefCodeOid(addDefCodeOid);
			payBan.setAmount(removeAmount);
			payBan.setEntUserCode(userCode);
			payBan.setIsinMicOid(isinMicOid);
			payBan.setMbrIdOid(member.getAsString(RetentionConstants.LBL_MBR_OID));
			payBan.setMsgIdOid(msgOid);
			payBan.setOpStat(KSPConstants.HPR_ENTER);
			payBan.setPaymentBansComment(description);
			payBan.setOpType(RetentionConstants.HP_TYPE_REMOVE);
			payBan.setPaymentBansRefNo(canRetRefNo);
			payBan.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			payBan.setSubAccountCodeOid(subAccOid);

			session.save(payBan);
			session.flush();

			spin.put(RetentionConstants.LBL_CANRETREFNO, canRetRefNo);
			RetentionUtil.call_NOTIFICATION(spin, orderIndex, ErrorConstants._0000_errorCode, "İşlem Başarı İle Gerçekleştirilmiştir.");

			boolean hasPrivilege = false;
			try {
				RetentionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, senderMember, KSPConstants.HAPIS,
						RetentionConstants.PURPOSE_APPROVE_OPPOSE_RELEASE);
				hasPrivilege = true;
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}

			if (hasPrivilege) {
				spin.remove("MSG_FUNCTION_OID");
				spin.put("PURPOSE", RetentionConstants.PURPOSE_APPROVE_OPPOSE_RELEASE);
				spin.setServiceName(MksServiceEnum.OPPOSE_REMOVE_ACCEPT);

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