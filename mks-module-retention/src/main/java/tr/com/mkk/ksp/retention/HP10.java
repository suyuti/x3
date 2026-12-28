package tr.com.mkk.ksp.retention;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.JMSConstants;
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
 * Hapis işlemleri kapsamında yer alan "Hapis Giriş" ekranının fonksiyonlarını
 * çalıştıran metotların classı.
 * 
 * @author ocilingir
 * @author ergul
 * @version v1.0 18.10.2004
 */
@Component(name = MksComponent.Retention)
public class HP10 {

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
	public static void validator_NEW_HP(SP spin) throws KSPException {

		if (spin.get(RetentionConstants.LBL_RET_AMOUNT) == null
				|| spin.getAsString(RetentionConstants.LBL_RET_AMOUNT).trim().equals(RetentionConstants.BLANK)
				|| spin.getAsString(RetentionConstants.LBL_RET_AMOUNT).trim().equals("0.000")) {
			throw new KSPException(ErrorConstants.B006_errorCode, "Hapse Aktarılacak Miktar bilgisi dolu olmalıdır.");
		}
		if (!(KSPConstants.SERBEST.equals(spin.getAsString(RetentionConstants.LBL_INV_SUB_ACCNO)))) {
			throw new KSPException(ErrorConstants.Y156_errorCode, "Yatırımcı alt hesabı SERB olmalıdır.");
		}

		String digit = "";
		SP crossListingIsinSP = new SP();
		SP temp = null;
		temp = RetentionUtil.validateIsinMic(spin.getAsString(RetentionConstants.LBL_ISIN), spin.getAsString(RetentionConstants.LBL_MIC),
				spin.getAsString("SENDER_TYPE"), KSPConstants.HAPIS, RetentionConstants.PURPOSE_NEW_RETENTION_REQUEST);
		String isinMicOid = temp.getAsString(RetentionConstants.LBL_ISIN_MIC_OID);
		BigDecimal transferAmount = new BigDecimal(spin.getAsString(RetentionConstants.LBL_RET_AMOUNT));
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
	@MksService(serviceName = MksServiceEnum.HP_SAVE, validatorMethod = "validator_NEW_HP")
	public SP processOrder_NEW_HP(SP spin) throws KSPException {
		String ordIndx = RetentionConstants.BLANK;
		String investorAccNo = RetentionConstants.BLANK;
		String investorSubAccNo = RetentionConstants.BLANK;
		String subAccOid = RetentionConstants.BLANK;
		String mic = RetentionConstants.BLANK;
		String isin = RetentionConstants.BLANK;
		String secAddDefCode = RetentionConstants.BLANK;
		String investorMember = RetentionConstants.BLANK;
		String userCode = RetentionConstants.BLANK;
		String mbrOid = RetentionConstants.BLANK;
		String addDefCodeOid = RetentionConstants.BLANK;
		String invAccNoOid = RetentionConstants.BLANK;
		String isinMicOid = RetentionConstants.BLANK;
		String accIdOid = RetentionConstants.BLANK;
		String description = RetentionConstants.BLANK;
		String msgIdOid = RetentionConstants.BLANK;
		String sendRef = RetentionConstants.BLANK;
		BigDecimal amount;
		BigDecimal invBalance;
		BigDecimal retRefNo;
		RetentionEntry retentionCl;
		Session session = null;
		SP member = null;
		SP temper = null;

		try {
			sendRef = spin.getAsString("SENDER_REFERENCE");
			msgIdOid = spin.getAsString("MESSAGE_OID");
			ordIndx = spin.getAsString(RetentionConstants.LBL_ORDER_INDEX);
			investorAccNo = spin.get(RetentionConstants.LBL_INV_ACCNO).toString();
			investorSubAccNo = spin.get(RetentionConstants.LBL_INV_SUB_ACCNO).toString();
			mic = spin.get(RetentionConstants.LBL_MIC).toString();
			isin = spin.get(RetentionConstants.LBL_ISIN).toString();
			secAddDefCode = spin.get(RetentionConstants.LBL_ADD_DEF).toString();
			amount = new BigDecimal(spin.get(RetentionConstants.LBL_RET_AMOUNT).toString());
			description = spin.get(RetentionConstants.LBL_DESC).toString();
			investorMember = spin.getAsString(RetentionConstants.LBL_SENDER_MEMBER);
			userCode = spin.getAsString(RetentionConstants.LBL_SENDER);
			member = RetentionUtil.getMemberById(investorMember);
			mbrOid = member.getAsString(RetentionConstants.LBL_MBR_OID);
			if (spin.existsAndNotBlank("MBR_ID"))
				investorMember = spin.getAsString("MBR_ID");
			RetentionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember, KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_NEW_RETENTION_REQUEST);
			temper = RetentionUtil.validateIsinMic(isin, mic, spin.getAsString("SENDER_TYPE"), KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_NEW_RETENTION_REQUEST);
			isinMicOid = temper.getAsString(RetentionConstants.LBL_ISIN_MIC_OID);
			temper.clear();
			temper = RetentionUtil.validateAddDef(secAddDefCode, spin.getAsString("SENDER_TYPE"), KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_NEW_RETENTION_REQUEST, KSPConstants.SENDER, member.getAsString(RetentionConstants.LBL_MBR_OID));
			addDefCodeOid = temper.getAsString(RetentionConstants.LBL_ADD_DEF_CODE_OID);
			temper.clear();
			temper.put(RetentionConstants.LBL_USER_TYPE, spin.getAsString("SENDER_TYPE"));
			temper.put(RetentionConstants.LBL_MSG_TYPE, KSPConstants.HAPIS);
			temper.put(RetentionConstants.LBL_MSG_FUNCTION, RetentionConstants.PURPOSE_NEW_RETENTION_REQUEST);
			temper.put(RetentionConstants.LBL_SEND_OR_RECEIVE, "S");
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
				retentionCl = new RetentionEntry();
				retentionCl.setAccIdOid(accIdOid);
				retentionCl.setSubAccCodeOid(subAccOid);
				retentionCl.setIsinMicOid(isinMicOid);
				retentionCl.setAddDefCodeOid(addDefCodeOid);

				retentionCl.setAmount(amount);
				retentionCl.setRetenComment(description);
				retentionCl.setOpStat(KSPConstants.HP_ENTER);
				retentionCl.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				retentionCl.setEntUserCode(spin.getAsString(RetentionConstants.LBL_SENDER));
				retentionCl.setMsgIdOid(msgIdOid);
				retentionCl.setMbrIdOid(mbrOid);
				retentionCl.setOpType(RetentionConstants.HP_TYPE_SAVE);
				retRefNo = new BigDecimal(RetentionUtil.getRetentionRefNum());
				retentionCl.setRetenRefNo(retRefNo);
				session = HibernateUtil.getSession();
				session.save(retentionCl);
				session.flush();

			}
			else {
				throw new KSPException(ErrorConstants.B032_errorCode,
						"Yatırımcının alt hesabında hapse aktarılmak istenen adet kadar bakiye olmalıdır.");
			}

			spin.put(RetentionConstants.LBL_RETREFNO, retRefNo);
			RetentionUtil.call_NOTIFICATION(spin, ordIndx, ErrorConstants._0000_errorCode, "İşlem Başarı İle Gerçekleştirilmiştir.");

			/**
			 * Onay yetkisi olan kullanıcının onay yapması sağlanır.
			 */
			boolean hasPrivilege = false;
			try {
				RetentionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember, KSPConstants.HAPIS,
						RetentionConstants.PURPOSE_APPROVE_RETENTION_REQUEST);
				hasPrivilege = true;
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
			if (hasPrivilege) {
				spin.remove("MSG_FUNCTION_OID");
				spin.put(RetentionConstants.LBL_RETREFNO, retRefNo);
				spin.put("PURPOSE", RetentionConstants.PURPOSE_APPROVE_RETENTION_REQUEST);
				spin.setServiceName(MksServiceEnum.HP_ACCEPT);
				ServiceExecuter.execute(spin);
			}

			if (temper.existsKey("error")) {
				if (spin.existsKey("FROM_CSV")) {
					String csvRow = spin.getAsString("CSV_ROW");
					MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, ordIndx, csvRow, null);
					RetentionUtil.makeNotification(ErrorConstants.Y152_errorCode, ordIndx, msgIdOid, RetentionConstants.PURPOSE_NEW_RETENTION_REQUEST,
							sendRef, investorMember, spin, true);
				}
			}

			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, ordIndx, csvRow, null);
			}
		}
		catch (KSPException e) {
			/**
			 * Hapis koyma islemi CSV den gelmisse notification yapmali, yoksa
			 * exception throw edilir ve ekrana hata dondurulur.
			 */
			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, ordIndx, csvRow, e);
				RetentionUtil.makeNotification(e.getCode(), ordIndx, msgIdOid, RetentionConstants.PURPOSE_NEW_RETENTION_REQUEST, sendRef,
						investorMember, spin, true);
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

	/**
	 * HP_NEW_RETENTION_CSV CSV yolu ile gelen metot tarafından karşılanıp
	 * servis nesnesi ile veritabanına kaydedilecek olan hapis giriş
	 * bilgilerinin doğruluğunu kontrol ederek veritabanına kaydetme işlemini
	 * gerçekleştiren metoda gönderen metot.
	 * 
	 * @param orderSP CSV yolu ile gelen Hapis giriş bilgilerini karşılayan
	 *            metottan gelen ve hapis giriş için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *            paket.
	 * @return outSP Metoda gelen bilgilerden hatalı olanların bilgilerini
	 *         içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *         paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.retention.HP10.processOrder_NEW_HP(SP) Hapis
	 *      giriş bilgilerini sisteme kaydeden metot(servis ismi : HP_SAVE)
	 */
	@MksService(serviceName = MksServiceEnum.HP_NEW_RETENTION_CSV)
	public SP processMessage_NEW_RETENTION_CSV(SP orderSP) throws KSPException {
		SP outSP = new SP();
		CsvReader csv = null;
		try {

			String csvString = orderSP.getAsString("CSV");
			String messageId = orderSP.getAsString("MESSAGE_ID");
			String msgOID = orderSP.getAsString("MESSAGE_OID");
			String sendRef = orderSP.getAsString("SENDER_REFERENCE");
			String sendMember = orderSP.getAsString("SENDER_MEMBER");
			String purpose = orderSP.getAsString("PURPOSE");
			String sender = orderSP.getAsString("SENDER");
			String senderType = orderSP.getAsString("SENDER_TYPE");

			csv = CsvReader.parse(csvString);

			while (csv.readRecord()) {
				SP order = new SP();

				// Message headers
				order.put("MESSAGE_OID", msgOID);
				order.put("MESSAGE_ID", messageId);
				order.put("SENDER", sender);
				order.put("RECEIVER", KSPConstants.MKK_CODE);
				order.put("PURPOSE", purpose);
				order.put("TYPE", KSPConstants.HAPIS);
				order.put("SENDER_TYPE", senderType);
				order.put("SENDER_REFERENCE", sendRef);
				order.put("FROM_CSV", "true");
				order.put("USER_TYPE", senderType);

				// Order related parameters
				order.put("ORDER_INDEX", csv.get(0));
				order.put("SENDER_MEMBER", csv.get(1));
				order.put("INV_ACCNO", csv.get(2));
				order.put("INV_SUB_ACCNO", csv.get(3));
				order.put("MIC", csv.get(4));
				order.put("ISIN", csv.get(5));
				order.put("ADD_DEF", csv.get(6));
				order.put("DESC", csv.get(8));

				String orderType = csv.get(10);

				if (orderType.equals(RetentionConstants.HP_TYPE_SAVE)) {
					order.put(RetentionConstants.LBL_RET_AMOUNT, csv.get(7));
					order.setServiceName(MksServiceEnum.HP_SAVE);
				}
				else if (orderType.equals(RetentionConstants.HP_TYPE_REMOVE)) {
					order.put(RetentionConstants.LBL_RET_RMV_AMOUNT, csv.get(7));
					order.put(RetentionConstants.LBL_REM_CAUSE, csv.get(9));
					order.setServiceName(MksServiceEnum.HPR_SAVE);
				}
				String csvRow = csv.getRawRecord();
				order.put("CSV_ROW", csvRow);
				try {

					if (orderType.equals(RetentionConstants.HP_TYPE_SAVE)) {
						validator_NEW_HP(order);
					}
					else if (orderType.equals(RetentionConstants.HP_TYPE_REMOVE)) {
						HP14.validator_NEW_HPR(order);
					}

					ServiceExecuter.executeInQueue(order, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
				}
				catch (KSPException e) {
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, csv.get(0), csvRow, e);
					RetentionUtil.makeNotification(e.getCode(), csv.get(0), msgOID, RetentionConstants.PURPOSE_NEW_RETENTION_REQUEST, sendRef,
							sendMember, order, true);
				}
			}
		}

		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return outSP;
	}
}