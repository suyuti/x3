package tr.com.mkk.ksp.retention;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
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
import tr.com.mkk.ksp.retention.orm.RetentionEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Hapis işlemleri kapsamında yer alan "Hapis Kaldırma Giriş" ekranının fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author ocilingir
 * @version v1.0 18.10.2004
 */

@Component(name = MksComponent.Retention)
public class HP14 {

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan hapis kaldırma giriş bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Hapis Kaldırma Giriş bilgilerini karşılayan metottan gelen ve hapis kaldırma giriş bilgileri için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validator_NEW_HPR(SP spin) throws KSPException {
		if (spin.get(RetentionConstants.LBL_SENDER_MEMBER) == null
				|| spin.getAsString(RetentionConstants.LBL_SENDER_MEMBER).trim().equals(RetentionConstants.BLANK))
			throw new KSPException(ErrorConstants.TM410_errorCode, "Üye kodu dolu olmalıdır.");
		if (spin.get(RetentionConstants.LBL_INV_ACCNO) == null
				|| spin.getAsString(RetentionConstants.LBL_INV_ACCNO).trim().equals(RetentionConstants.BLANK))
			throw new KSPException(ErrorConstants.Y003_errorCode, "Gönderen hesap bilgisi dolu olmalıdır.");
		if (spin.get(RetentionConstants.LBL_MIC) == null || spin.getAsString(RetentionConstants.LBL_MIC).trim().equals(RetentionConstants.BLANK))
			throw new KSPException(ErrorConstants.H002_errorCode, "MIC bilgisi dolu olmalıdır.");
		if (spin.get(RetentionConstants.LBL_ISIN) == null || spin.getAsString(RetentionConstants.LBL_ISIN).trim().equals(RetentionConstants.BLANK))
			throw new KSPException(ErrorConstants.HP10_errorCode, "ISIN bilgisi dolu olmalıdır.");
		if (spin.get(RetentionConstants.LBL_ADD_DEF) == null
				|| spin.getAsString(RetentionConstants.LBL_ADD_DEF).trim().equals(RetentionConstants.BLANK))
			throw new KSPException(ErrorConstants.H074_errorCode, "Ek tanım bilgisi dolu olmalıdır.");
		if (spin.get(RetentionConstants.LBL_RET_RMV_AMOUNT) == null
				|| spin.getAsString(RetentionConstants.LBL_RET_RMV_AMOUNT).trim().equals(RetentionConstants.BLANK)
				|| spin.getAsString(RetentionConstants.LBL_RET_RMV_AMOUNT).trim().equals("0.000"))
			throw new KSPException(ErrorConstants.B006_errorCode, "Hapse Aktarılacak Miktar bilgisi dolu olmalıdır.");
		if (!spin.existsKey(RetentionConstants.LBL_REM_CAUSE)
				|| spin.getAsString(RetentionConstants.LBL_REM_CAUSE).trim().equals(RetentionConstants.BLANK))
			throw new KSPException(ErrorConstants.TM395_errorCode, "Hapis kaldırma nedeni girmelisiniz.");
		if (spin.getAsString(RetentionConstants.LBL_REM_CAUSE).equals(RetentionConstants.HP_REASON_CODE_DIGER)
				&& spin.getAsString(RetentionConstants.LBL_DESC).trim().equals(RetentionConstants.BLANK))
			throw new KSPException(ErrorConstants.TM396_errorCode, "Hapis kaldırma nedeni DİĞER için açıklama girmelisiniz.");
		String digit = "";
		SP crossListingIsinSP = new SP();
		SP temp = null;
		temp = RetentionUtil.validateIsinMic(spin.getAsString(RetentionConstants.LBL_ISIN), spin.getAsString(RetentionConstants.LBL_MIC),
				spin.getAsString("SENDER_TYPE"), KSPConstants.HAPIS, RetentionConstants.PURPOSE_NEW_RETENTION_REQUEST);
		String isinMicOid = temp.getAsString(RetentionConstants.LBL_ISIN_MIC_OID);
		BigDecimal transferAmount = new BigDecimal(spin.getAsString(RetentionConstants.LBL_RET_RMV_AMOUNT));
		crossListingIsinSP.setServiceName(MksServiceEnum.GET_CROSS_LIST_ISIN_BY_ISINMICOID);
		crossListingIsinSP.put("ISIN_MIC_OID", isinMicOid);
		crossListingIsinSP = ServiceExecuter.execute(crossListingIsinSP);
		if (!crossListingIsinSP.isEmpty()) {
			digit = crossListingIsinSP.getAsString("DIGIT");
			if (digit == KSPConstants.DIGIT_SIFIR) {
				if ((transferAmount.scale() == 1 && transferAmount.unscaledValue().longValue() % 10 != 0) ||
						(transferAmount.scale() == 2 && transferAmount.unscaledValue().longValue() % 100 != 0) ||
						(transferAmount.scale() == 3 && transferAmount.unscaledValue().longValue() % 1000 != 0) ||
						(transferAmount.scale() > 3)) {
					throw new KSPException(ErrorConstants.KT143_errorCode,
							"Cross_Listing_Isins tablosunda kıymetin digit alanı '0' ise küsüratlı işlem yapılamaz.");
				}
			}
		}
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan hapis kaldırma giriş bilgilerinin doğruluğunu kontrol ederek veritabanına kaydetme işlemini
	 * gerçekleştiren metot. Girişi yapanın yetki seviyesine göre hapis kaldırma giriş onay aşamasını tetikler.
	 * 
	 * @param spin Ekrandan gelen Hapis Kaldırma Giriş bilgilerini karşılayan metottan gelen ve hapis kaldırma giriş bilgileri için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.HPR_SAVE, validatorMethod = "validator_NEW_HPR")
	public SP processOrder_NEW_HPR(SP spin) throws KSPException {
		Session session = null;

		String orderIndex = RetentionConstants.BLANK;
		String sendRef = RetentionConstants.BLANK;
		String msgOid = RetentionConstants.BLANK;
		String senderMember = RetentionConstants.BLANK;
		try {
			sendRef = spin.getAsString("SENDER_REFERENCE");

			// RetentionEntry retention = new RetentionEntry();
			msgOid = spin.getAsString(RetentionConstants.LBL_MESSAGE_OID);
			orderIndex = spin.getAsString(RetentionConstants.LBL_ORDER_INDEX);
			String userCode = spin.getAsString(RetentionConstants.LBL_SENDER);
			String userType = spin.getAsString(RetentionConstants.LBL_SENDER_TYPE);
			senderMember = spin.getAsString(RetentionConstants.LBL_SENDER_MEMBER);
			String messageType = spin.getAsString(RetentionConstants.LBL_TYPE);
			String messagePurpose = spin.getAsString(RetentionConstants.LBL_PURPOSE);

			RetentionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, senderMember, KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_NEW_RETENTION_RELEASE);

			SP memberSP = RetentionUtil.getMemberById(senderMember);
			String mbrOid = memberSP.getAsString(RetentionConstants.LBL_MBR_OID);
			if (memberSP.getAsString(RetentionConstants.LBL_MBR_OP_STAT).equals(KSPConstants.GECICI_ISLEM_YAPAMAZ)) {
				throw new KSPException(ErrorConstants.U026_errorCode, " Üye işlem durumu = “MKK da işlem yapamaz ” olmamalıdır.");
			}
			String mic = spin.getAsString(RetentionConstants.LBL_MIC);
			String isin = spin.getAsString(RetentionConstants.LBL_ISIN);
			SP isinMic = RetentionUtil.validateIsin(isin, mic, userType, messageType, messagePurpose);
			String isinMicOid = isinMic.getAsString("ISIN_MIC_OID");

			SP temper = RetentionUtil.validateAddDef(spin.getAsString(RetentionConstants.LBL_ADD_DEF), userType, KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_NEW_RETENTION_RELEASE, KSPConstants.SENDER, mbrOid);
			String addDefCodeOid = temper.getAsString("ADD_DEF_CODE_OID");
			temper.clear();
			String accNo = spin.getAsString("INV_ACCNO");
			String accNoOid = RetentionUtil.getAccountById(senderMember, accNo).getAsString("ACC_OID");

			temper.put(RetentionConstants.LBL_USER_TYPE, userType);
			temper.put(RetentionConstants.LBL_MSG_TYPE, KSPConstants.HAPIS);
			temper.put(RetentionConstants.LBL_MSG_FUNCTION, RetentionConstants.PURPOSE_NEW_RETENTION_RELEASE);
			temper.put(RetentionConstants.LBL_SEND_OR_RECEIVE, KSPConstants.SENDER);
			temper.put(RetentionConstants.LBL_ACC_OID, accNoOid);
			RetentionUtil.validateAccount(temper);

			BigDecimal canRetRefNo = new BigDecimal(RetentionUtil.getRetentionRefNum());

			SP spMsgType = new SP();
			spMsgType.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE);
			spMsgType.put("MSG_TYPE", KSPConstants.HAPIS);
			spMsgType = ServiceExecuter.execute(spMsgType);
			String HPmsgTypeOid = spMsgType.getAsString("MSG_TYPE_OID");

			// ReasonCode
			SP reasonCodeSP = new SP();
			reasonCodeSP.setServiceName(MksServiceEnum.COMMON_GET_REASON_CODE);
			reasonCodeSP.put("REASON_CODE", spin.getAsString(RetentionConstants.LBL_REM_CAUSE));
			SP reasonCodeOutSP = ServiceExecuter.execute(reasonCodeSP);

			if ((!reasonCodeOutSP.existsAndNotEmpty("REASON_OID")) || (!reasonCodeOutSP.existsAndNotEmpty("MSG_TYPE_OID"))
					|| !StringUtils.equals(reasonCodeOutSP.getAsString("MSG_TYPE_OID"), HPmsgTypeOid)) {

				throw new KSPException(ErrorConstants.TM526_errorCode, "Hapis Kaldırma nedeni hatali girilmistir.");
			}

			String reasonCodeOid = reasonCodeOutSP.getAsString("REASON_OID");

			String subAccOid = RetentionUtil.getSubAccountFromCode(KSPConstants.HAPIS_HESABI).getAsString(RetentionConstants.LBL_SUB_ACC_OID);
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
			RetentionEntry retention = new RetentionEntry();
			retention.setAccIdOid(accNoOid);
			retention.setAddDefCodeOid(addDefCodeOid);
			retention.setAmount(removeAmount);
			retention.setCancelReasonCodeOid(reasonCodeOid);
			retention.setEntUserCode(userCode);
			retention.setIsinMicOid(isinMicOid);
			retention.setMbrIdOid(mbrOid);
			retention.setMsgIdOid(msgOid);
			retention.setOpStat(RetentionConstants.HP_REMOVE_ENTER);
			retention.setOpType(RetentionConstants.HP_TYPE_REMOVE);
			retention.setRetenComment(spin.getAsString(RetentionConstants.LBL_DESC));
			retention.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			retention.setRetenRefNo(canRetRefNo);
			retention.setSubAccCodeOid(subAccOid);
			session.save(retention);
			session.flush();

			spin.put(RetentionConstants.LBL_CANRETREFNO, canRetRefNo);
			RetentionUtil.call_NOTIFICATION(spin, orderIndex, ErrorConstants._0000_errorCode, "İşlem Başarı İle Gerçekleştirilmiştir.");

			// Otomatik onay
			boolean hasPrivilege = false;
			try {
				RetentionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, senderMember, KSPConstants.HAPIS,
						RetentionConstants.PURPOSE_APPROVE_RETENTION_RELEASE);
				hasPrivilege = true;
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
			if (hasPrivilege) {
				spin.remove("MSG_FUNCTION_OID");
				spin.put("PURPOSE", RetentionConstants.PURPOSE_APPROVE_RETENTION_RELEASE);
				spin.setServiceName(MksServiceEnum.HPR_ACCEPT);
				ServiceExecuter.execute(spin);
			}
			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderIndex, csvRow, null);
			}
		}
		catch (KSPException e) {
			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderIndex, csvRow, e);
				RetentionUtil.makeNotification(e.getCode(), orderIndex, msgOid, RetentionConstants.PURPOSE_NEW_RETENTION_REQUEST, sendRef,
						senderMember, spin, true);
			}
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spin;
	}

}