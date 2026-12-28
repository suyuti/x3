package tr.com.mkk.ksp.retention;

import java.math.BigDecimal;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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

/**
 * Hapis işlemleri kapsamında yer alan "Hapis Onay/İptal" ekranının
 * fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author ocilingir
 * @version v1.0 18.10.2004
 */
@Component(name = MksComponent.Retention)
public class HP12 {

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile
	 * veritabanındaki ilgili veriyi onaylayacak olan hapis giriş bilgilerinin
	 * varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile
	 *            veritabanındaki ilgili veriyi onaylayacak olan hapis giriş
	 *            bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *            paket.
	 * @throws KSPException
	 */
	public static void validator_ACCEPT(SP spin) throws KSPException {
		if (spin.get(RetentionConstants.LBL_RETREFNO) == null
				|| spin.getAsString(RetentionConstants.LBL_RETREFNO).trim().equals(RetentionConstants.BLANK)) {
			throw new KSPException(ErrorConstants.TM397_errorCode, "Hapis referans numarası bilgisi dolu olmalıdır.");
		}
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile hapis giriş
	 * bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın
	 * durumunu onaya çevirme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile
	 *            veritabanındaki ilgili veriyi onaylayacak olan hapis giriş
	 *            bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *            paket.
	 * @return spin Metoda gelen bilgileri içeren
	 *         {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP)
	 *      Parametre olarak gönderilen bilgilere ait olan üyenin istekte
	 *      bulunduğu fonksiyon üzerinde yetkisinin olup olmadığı bilgisini
	 *      kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP)
	 *      Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran
	 *      servisin çağırdığı class'ın metodu(servis ismi : ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP)
	 *      İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi
	 *      : ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP)
	 *      İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan
	 *      bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP)
	 *      Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol
	 *      edip ilgili kıymete ait objid'yi çeken metot(servis ismi :
	 *      SECURITIES_VALIDATE_ISIN_MIC)
	 * @see tr.com.mkk.ksp.instruction.internal.BalanceUtil#getAccountBalances(SP)
	 *      Gönderilen çeşitli hesap bilgilerine göre o hesaba ait bütün bakiye
	 *      bilgileri çeken metot(servis ismi :
	 *      INSTRUCTION_GET_ACCOUNT_BALANCES)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP)
	 *      Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot(servis
	 *      ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromCode(SP)
	 *      Alt hesap numarasına göre objid'sini çeken metot(servis ismi :
	 *      GET_SUBACCOUNT_FROM_CODE)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionCode(SP)
	 *      Gönderilen talimat koduna göre sistemde yer alan ilgili talimat
	 *      bilgisini çeken metot(servis ismi : MKK_INST_FIND_INST_CODE)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP)
	 *      İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek
	 *      olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.HP_ACCEPT, validatorMethod = "validator_ACCEPT")
	public SP processOrder_ACCEPT(SP spin) throws KSPException {
		Session session = null;
		try {
			RetentionEntry retention;
			String relatedMessage = spin.getAsString(RetentionConstants.LBL_MESSAGE_ID);
			String msgOid = spin.getAsString(RetentionConstants.LBL_MESSAGE_OID);
			String orderIndex = spin.getAsString(RetentionConstants.LBL_ORDER_INDEX);
			BigDecimal retRefNo = new BigDecimal(spin.getAsString(RetentionConstants.LBL_RETREFNO));
			String userCode = spin.getAsString(RetentionConstants.LBL_SENDER);
			String userType = spin.getAsString("SENDER_TYPE");
			String senderMember = spin.getAsString(RetentionConstants.LBL_SENDER_MEMBER);
			String messageType = spin.getAsString(RetentionConstants.LBL_TYPE);
			String messagePurpose = spin.getAsString(RetentionConstants.LBL_PURPOSE);
			SP member = RetentionUtil.getMemberById(senderMember);

			RetentionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, senderMember, KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_APPROVE_RETENTION_REQUEST);

			retention = RetentionUtil.getRetentionInformation(retRefNo);
			if (!retention.getOpStat().equals(KSPConstants.HP_ENTER)) {
				throw new KSPException(ErrorConstants.M007_errorCode, " Hapsin durumu “GR:Giriş” değildir ");
			}
			String mbrOid = RetentionUtil.getMemberById(senderMember).getAsString(RetentionConstants.LBL_MBR_OID);
			if (RetentionUtil.getMemberById(senderMember).getAsString(RetentionConstants.LBL_MBR_OP_STAT).equals(KSPConstants.GECICI_ISLEM_YAPAMAZ)) {
				throw new KSPException(ErrorConstants.U026_errorCode, " Üye işlem durumu = “MKK da işlem yapamaz ” olmamalıdır.");
			}
			String mic = RetentionUtil.getSecurityByIsinMicByOid(retention.getIsinMicOid()).getAsString(RetentionConstants.LBL_MIC);
			String isin = RetentionUtil.getSecurityByIsinMicByOid(retention.getIsinMicOid()).getAsString(RetentionConstants.LBL_ISIN);
			RetentionUtil.validateIsin(isin, mic, userType, messageType, messagePurpose);

			SP temper = RetentionUtil.validateAddDefByOid(retention.getAddDefCodeOid(), userType, KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_APPROVE_RETENTION_REQUEST, KSPConstants.SENDER, member.getAsString(RetentionConstants.LBL_MBR_OID));
			temper.clear();

			temper.put(RetentionConstants.LBL_USER_TYPE, userType);
			temper.put(RetentionConstants.LBL_MSG_TYPE, KSPConstants.HAPIS);
			temper.put(RetentionConstants.LBL_MSG_FUNCTION, RetentionConstants.PURPOSE_APPROVE_RETENTION_REQUEST);
			temper.put(RetentionConstants.LBL_SEND_OR_RECEIVE, KSPConstants.SENDER);
			temper.put(RetentionConstants.LBL_ACC_OID, retention.getAccIdOid());
			RetentionUtil.validateAccount(temper);

			SP temperSP = new SP();
			temperSP.put(RetentionConstants.LBL_ACCOUNT_OID, retention.getAccIdOid());
			temperSP.put(RetentionConstants.LBL_SUBACCOUNT_OID, retention.getSubAccCodeOid());
			temperSP.put(RetentionConstants.LBL_ISINMIC_OID, retention.getIsinMicOid());
			temperSP.put(RetentionConstants.LBL_ADD_DEF_CODE_OID, retention.getAddDefCodeOid());
			BigDecimal balance = RetentionUtil.getAccountBalances(temperSP).get(RetentionConstants.LBL_BALANCE, 0, RetentionConstants.LBL_BALANCE)
					.toBigDecimal();
			if (balance.compareTo(retention.getAmount()) < 0) {
				throw new KSPException(ErrorConstants.B032_errorCode,
						"Yatırımcının alt hesabında hapse aktarılmak istenen adet kadar bakiye olmalıdır.");
			}
			String secAddDefOid = retention.getAddDefCodeOid();
			String subAccSERB = RetentionUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(RetentionConstants.LBL_SUB_ACC_OID);
			String subAccHAPS = RetentionUtil.getSubAccountFromCode(KSPConstants.HAPIS_HESABI).getAsString(RetentionConstants.LBL_SUB_ACC_OID);
			String instCodeOid = RetentionUtil.findInstCodeOidByCode(KSPConstants.HAPIS_HESABINA_AKTARILACAK_KIYMET_TALIMATI)
					.getAsString(RetentionConstants.LBL_MKK_INST_CODE_OID);

			session = HibernateUtil.getSession();
			SP createInstructionSP = new SP();
			createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_ID, HibernateUtil.sequenceGenerator(RetentionConstants.VAL_SEQ_INSTRUCTION_ID));
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_SEQ_NO, "1");
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_CODE_OID, instCodeOid);
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_DATE, new MKKDateTime(true).toDateString());
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_ADD_DEF_CODE_OID, secAddDefOid);
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_STATUS, KSPConstants.ANLIK);
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_AMOUNT, retention.getAmount());
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_REMAINDER, retention.getAmount());
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_START_DATE, new MKKDateTime(true).toDateString());
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_START_TIME, KSPConstants.DEFAULT_INST_START_TIME);
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_END_DATE, new MKKDateTime(true).toDateString());
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_PIECED, "N");
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_PRIORITY, new BigDecimal(50));
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_FROM_MEMBER_OID, mbrOid);
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_TO_MEMBER_OID, mbrOid);
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_FROM_ACC_OID, retention.getAccIdOid());
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_TO_ACC_OID, retention.getAccIdOid());
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_ISINMIC_OID, retention.getIsinMicOid());
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_FROM_SUB_OID, subAccSERB);
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_TO_SUB_OID, subAccHAPS);
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_CSD_PRIORITY, new BigDecimal(1));
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_MSG_SEQ_NO, relatedMessage);
			createInstructionSP.put(RetentionConstants.LBL_MKK_INST_MSG_ID_OID, msgOid);
			try {
				ServiceExecuter.execute(createInstructionSP);
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(retention);
				session.refresh(retention);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}
			retention.setAppUserCode(spin.getAsString(RetentionConstants.LBL_SENDER));
			retention.setOpStat(KSPConstants.HP_ACCEPT);
			retention.setRetenDate(new MKKDateTime().getDateTime());
			session.update(retention);
			session.flush();

			RetentionUtil.call_NOTIFICATION(spin, orderIndex, ErrorConstants._0000_errorCode, "İşlem Başarı İle Gerçekleştirilmiştir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile
	 * veritabanındaki ilgili veriyi iptal edecek olan hapis giriş bilgilerinin
	 * varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile
	 *            veritabanındaki ilgili veriyi iptal edecek olan hapis giriş
	 *            bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *            paket.
	 * @throws KSPException
	 */
	public static void validator_CANCEL(SP spin) throws KSPException {
		if (spin.get(RetentionConstants.LBL_RETREFNO) == null
				|| spin.getAsString(RetentionConstants.LBL_RETREFNO).trim().equals(RetentionConstants.BLANK)) {
			throw new KSPException(ErrorConstants.TM397_errorCode, "Hapis referans numarası bilgisi dolu olmalıdır.");
		}
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile hapis giriş
	 * bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın
	 * durumunu iptale çevirme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile
	 *            veritabanındaki ilgili veriyi iptal edecek olan hapis giriş
	 *            bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *            paket.
	 * @return spin Metoda gelen bilgileri içeren
	 *         {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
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
	@MksService(serviceName = MksServiceEnum.HP_CANCEL, validatorMethod = "validator_CANCEL")
	public SP processOrder_CANCEL(SP spin) throws KSPException {
		Session session = null;
		try {
			RetentionEntry retention;
			BigDecimal retRefNo = new BigDecimal(spin.getAsString(RetentionConstants.LBL_RETREFNO));
			String userCode = spin.getAsString(RetentionConstants.LBL_SENDER);
			String senderMember = spin.getAsString(RetentionConstants.LBL_SENDER_MEMBER);
			String orderIndex = spin.getAsString(RetentionConstants.LBL_ORDER_INDEX);

			RetentionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, senderMember, KSPConstants.HAPIS,
					RetentionConstants.PURPOSE_CANCEL_RETENTION_REQUEST);

			retention = RetentionUtil.getRetentionInformation(retRefNo);
			if (!retention.getOpStat().equals(KSPConstants.HP_ENTER)) {
				throw new KSPException(ErrorConstants.TM127_errorCode, " Hapsin durumu “GR:Giriş” değildir ");
			}
			if (RetentionUtil.getMemberById(senderMember).getAsString(RetentionConstants.LBL_MBR_OP_STAT).equals(KSPConstants.GECICI_ISLEM_YAPAMAZ)) {
				throw new KSPException(ErrorConstants.U026_errorCode, " Üye işlem durumu = “MKK da işlem yapamaz ” olmamalıdır.");
			}
			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(retention);
				session.refresh(retention);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}
			retention.setAppUserCode(spin.getAsString(RetentionConstants.LBL_SENDER));
			retention.setOpStat(KSPConstants.HP_CANCEL);
			retention.setRetenDate(new MKKDateTime().getDateTime());
			session.update(retention);
			session.flush();

			RetentionUtil.call_NOTIFICATION(spin, orderIndex, ErrorConstants._0000_errorCode, "İşlem Başarı İle Gerçekleştirilmiştir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spin;
	}
}