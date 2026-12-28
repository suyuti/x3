package tr.com.mkk.ksp.mutualfund;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRC_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;

import java.math.BigDecimal;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundCptIncreases;
import tr.com.mkk.ksp.securities.orm.SecurityEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


@Component(name = MksComponent.MutualFund)
public class YF23 {
	
	public static final String ISINMIC_MUST_BE_REGISTERED_IN_THE_SYSTEM = "IsinMic sistemde kayıtlı olmalıdır.";
	public static final String MEMBER_CODE_IS_NOT_DEFINED               = "Üye kodu tanımlı değil.";
	public static final String USER_CODE_IS_NOT_DEFINED                 = "Kullanıcı kodu tanımlı değil.";
	public static final String THE_MESSAGE_MUST_USER_AUTHORIZATION		= "Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.";
	public static final String MFUND_CPT_INCREASE_NO_RECORD				= "Kayıt MfundCptIncreases listesinde tanımlı olmalıdır.";


	@MksService(serviceName = MksServiceEnum.YF_INCREASE_SHARE)
	public SP processIncreaseShare(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			MfundCptIncreases mutualFund = session.get(MfundCptIncreases.class, spin.getAsString(MutualFundConstants.MF_CPT_OBJID));
			
			
			if (mutualFund == null)
				throw new KSPException(ErrorConstants.YF88_errorCode, MFUND_CPT_INCREASE_NO_RECORD);
			else {
				if (!mutualFund.getOpStat().equals("GR"))
					throw new KSPException(ErrorConstants.YF35_errorCode, "Seçilen kaydın YATIRIM FONU PAY ARTIRIM listesindeki durum kodu=Giriş olmalıdır.");

				String relatedMessage = spin.getAsString(MutualFundConstants.LBL_MESSAGE_ID);
				String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);

				if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(mutualFund.getIncDate()), new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.T037_errorCode, "Pay Artırımı yapılan Tarih Güncel tarihten büyük eşit olmalıdır.");
				
				String isin = "";

				SP isinSp = MutualFundUtil.getDefinedIsinMicByOid(mutualFund.getIsinMicOid());
				if (isinSp.existsKey(PARAM_KEY_ISIN))
					isin = isinSp.getAsString(PARAM_KEY_ISIN);
				else
					throw new KSPException(ErrorConstants.YF87_errorCode, ISINMIC_MUST_BE_REGISTERED_IN_THE_SYSTEM);

				if (isinSp.getAsString("SEC_STAT").equals(MutualFundConstants.ISIN_SECURITY_PASSIVE) && mutualFund.getBsFlag().equals(MutualFundConstants.BS_FLAG_ARTIRIM))
					throw new KSPException(ErrorConstants.YF69_errorCode, "İşlem türü artırım ise, pay artırım yapılacak kıymetin, kıymet durumu aktif olmalıdır.");

				if (isSecurityEntryRecordExists(isin, MutualFundConstants.OP_STAT_GUNCELLEME))
					throw new KSPException(ErrorConstants.YF77_errorCode, "Onaylanacak ISIN ile ilgili TM11 ekranında onay bekleyen kayıt olmamalıdır.");

				SP isFon = new SP();
				isFon.put(MutualFundConstants.LBL_ISIN, isin);
				if (MutualFundUtil.isIsinFonDefined(isFon).getAsString(MutualFundConstants.LBL_EXIST).equals(MutualFundConstants.VAL_FALSE))
					throw new KSPException(ErrorConstants.H025_errorCode, "ISIN kodu yatırım fonuna ait olmalıdır.");
				
				String isinMicOid = mutualFund.getIsinMicOid();
				String exportMember = MutualFundUtil.getSecIsin(isin).getAsString(MutualFundConstants.LBL_MBR_ID_OID);
				String exportMbrId = MutualFundUtil.getMemberByOid(exportMember).getAsString(MutualFundConstants.LBL_MBR_ID);

				SP userCodeSP = MutualFundUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(userCode);
				String userMbr = "";
				
				if (null != userCodeSP && !userCodeSP.isEmpty()) {
					String userMbrOid = userCodeSP.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
					SP memberSP = MutualFundUtil.getMemberByOid(userMbrOid);

					if (null != memberSP && !memberSP.isEmpty())
						userMbr = memberSP.getAsString(MutualFundConstants.LBL_MBR_ID);
					else
						MkkLogger.log(MkkLevel.INFO, MEMBER_CODE_IS_NOT_DEFINED);
				}
				else
					MkkLogger.log(MkkLevel.INFO, USER_CODE_IS_NOT_DEFINED);

				SP authBag;
				if (KSPConstants.MKK_CODE.equals(userMbr))
					authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, userMbr, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_INCREASE_SHARE);
				else
					authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, exportMbrId, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_INCREASE_SHARE);

				if (authBag.isEmpty())
					throw new KSPException(ErrorConstants.MY04_errorCode, THE_MESSAGE_MUST_USER_AUTHORIZATION);


				SP capitalControl     = MutualFundUtil.getSecIsin(isin);
				BigDecimal capital    = new BigDecimal(capitalControl.getAsString(MutualFundConstants.LBL_CAPITAL));
				BigDecimal shareValue = new BigDecimal(capitalControl.getAsString(MutualFundConstants.LBL_REG_VALUE));
				BigDecimal amount     = mutualFund.getMfIncAmount();
				BigDecimal lastValue  = capital.add(shareValue.multiply(amount));

				String instCodeYFARTIM = MutualFundUtil.findInstCodeOidByCode(mutualFund.getOpReason()).getAsString(MutualFundConstants.LBL_MKK_INST_CODE_OID);
				String toAccOid        = MutualFundUtil.getAccountByClass(exportMbrId, KSPConstants.IHRACCI_STLBLR_PYLR_HSB).getAsString(MutualFundConstants.LBL_ACC_OID);
				String subAccOid       = MutualFundUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(MutualFundConstants.LBL_SUBACCOID_LC);
				
				SP createInstructionSP = new SP();
				
				createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ID, 				HibernateUtil.sequenceGenerator(MutualFundConstants.VAL_SQNC_INST));
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_SEQ_NO, 			MutualFundConstants.VAL_STR_1);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CODE_OID, 			instCodeYFARTIM);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_DATE, 				new MKKDateTime(true).toDateString());
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ADD_DEF_CODE_OID, 	mutualFund.getAddDefCodeOid());// addDefOid);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_STATUS, 			KSPConstants.ILK_GIRIS);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TIME, 				new MKKDateTime(false).toTimeString());
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_AMOUNT, 			amount);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_REMAINDER, 		amount);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_DATE, 		MKKDateTimeUtil.formatAsMKKDate(mutualFund.getIncDate()));
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_TIME, 		KSPConstants.DEFAULT_INST_START_TIME);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_DATE, 			MKKDateTimeUtil.formatAsMKKDate(mutualFund.getIncDate()));
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_TIME, 			KSPConstants.DEFAULT_INST_END_TIME);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PIECED, 			MutualFundConstants.N_FLAG);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PRIORITY, 			new BigDecimal(50));
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_MEMBER_OID, 	MutualFundConstants.BLANK);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_MEMBER_OID, 	exportMember);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_ACC_OID, 		MutualFundConstants.BLANK);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_ACC_OID, 		toAccOid);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ISINMIC_OID, 		isinMicOid);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_SUB_OID, 		subAccOid);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_SUB_OID, 		subAccOid);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CSD_PRIORITY, 		new BigDecimal(1));
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_SEQ_NO, 		MutualFundConstants.VAL_STR_1);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_ID_OID, 		spin.getAsString(MutualFundConstants.LBL_MESSAGE_OID));

				ServiceExecuter.execute(createInstructionSP);
				MutualFundUtil.updateIsinCapital(isin, lastValue.toString(), spin.getAsString(MutualFundConstants.LBL_MESSAGE_OID),spin.getAsString("MSG_FUNCTION_OID"));
				MutualFundUtil.getMessageById(relatedMessage).getAsString(MutualFundConstants.LBL_MESSAGE_OID);
				
				mutualFund.setOpStat("ON");
				mutualFund.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.update(mutualFund);
				session.flush();
								
				spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				spin.put(MutualFundConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
				spin.put(PARAM_KEY_ORDER_INDEX, mutualFund.getMsgSeqNo());
				spin.put(PARAM_KEY_IHRC_MEMBER, exportMbrId);
				spin.put(PARAM_KEY_ISIN, isin);
				spin.put(PARAM_KEY_AMOUNT, amount);
				spin.put(PARAM_KEY_DATE, new MKKDateTime(mutualFund.getIncDate()).toDateStringAs("."));
				ServiceExecuter.execute(spin);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan Yatırım Fonu Satılabilir Pay Azaltım bilgilerinin doğruluğunu kontrol ederek veritabanına ilgili
	 * kıymet için pay azaltma işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan Yatırım Fonu Satılabilir Pay Azaltım bilgilerini
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundCptIncreases Yatırım Fonu Satılabilir Pay Artırım/Azaltım tipindeki nesne.
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#isIsinFonDefined(SP) Gönderilen isin bilgisinin yatırım fonu olup olmadığının bilgisini çeken metot(servis ismi :
	 *      SECURITIES_IS_ISIN_FON_DEFINED)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getIsin(SP) Ekrandan girilen ISIN bilgisini sistemden çeken metot(servis ismi : SECURITIES_GET_ISIN)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionCode(SP) Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot(servis ismi :
	 *      MKK_INST_FIND_INST_CODE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getMbrAccByClassAndCode(SP) Üye ve hesap sınıfı ile ilgili hesabın objid'sini çeken metot(servis ismi : ACCOUNT_GET_MBRACC_BY_CLASS)
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromCode(SP) Alt hesap numarasına göre objid'sini çeken metot(servis ismi : GET_SUBACCOUNT_FROM_CODE)
	 * @see tr.com.mkk.ksp.instruction.OR10#createInstruction(SP) Gönderilen bilgilere ait talimatı oluşturup s,steme kaydeden metot(servis ismi : MKK_INST_CREATE_INSTRUCTION)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      ACCESS_CONTROL_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#updateIsinCapital(SP) İlgili ISIN'in kapital bilgisini güncelleyen metot(servis ismi : SECURITIES_UPDATE_ISIN_CAPITAL)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_DECREASE_SHARE)
	public SP processDecreaseShare(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			MfundCptIncreases mutualFund = session.get(MfundCptIncreases.class, spin.getAsString(MutualFundConstants.MF_CPT_OBJID));
			
			if (mutualFund==null)
				throw new KSPException(ErrorConstants.YF88_errorCode, MFUND_CPT_INCREASE_NO_RECORD);
			else {
				if (!mutualFund.getOpStat().equals("GR"))
					throw new KSPException(ErrorConstants.YF35_errorCode);

				String relatedMessage = spin.getAsString(MutualFundConstants.LBL_MESSAGE_ID);
				String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
				
				if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(mutualFund.getIncDate()), new MKKDateTime(true))) 
					throw new KSPException(ErrorConstants.T037_errorCode, "Pay Artırımı yapılan Tarih Güncel tarihten büyük eşit olmalıdır.");
				
				String isin = "";
				SP isinSp = MutualFundUtil.getDefinedIsinMicByOid(mutualFund.getIsinMicOid());
				
				if (isinSp.existsKey(PARAM_KEY_ISIN)) 
					isin = isinSp.getAsString(PARAM_KEY_ISIN);
				else
					throw new KSPException(ErrorConstants.YF87_errorCode, ISINMIC_MUST_BE_REGISTERED_IN_THE_SYSTEM);

				SP isFon = new SP();
				isFon.put(MutualFundConstants.LBL_ISIN, isin);
				if (MutualFundUtil.isIsinFonDefined(isFon).getAsString(MutualFundConstants.LBL_EXIST).equals(MutualFundConstants.VAL_FALSE)) 
					throw new KSPException(ErrorConstants.H025_errorCode, "ISIN kodu yatırım fonuna ait olmalıdır.");
				
				String isinMicOid     = mutualFund.getIsinMicOid();
				String exportMember   = MutualFundUtil.getSecIsin(isin).getAsString(MutualFundConstants.LBL_MBR_ID_OID);
				String investorMember = MutualFundUtil.getMemberByOid(exportMember).getAsString(MutualFundConstants.LBL_MBR_ID);
				
				if (exportMember == null) 
					throw new KSPException(ErrorConstants.YF89_errorCode, MutualFundConstants.IHRACCI_UYE_BULUNAMADI);

				if (isSecurityEntryRecordExists(isin, MutualFundConstants.OP_STAT_GUNCELLEME))
					throw new KSPException(ErrorConstants.YF77_errorCode, "Onaylanacak ISIN ile ilgili TM11 ekranında onay bekleyen kayıt olmamalıdır.");
				
				SP userCodeSP = MutualFundUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(userCode);
				String userMbr = "";
				
				if (null != userCodeSP && !userCodeSP.isEmpty()) {
					String userMbrOid = userCodeSP.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
					SP memberSP = MutualFundUtil.getMemberByOid(userMbrOid);

					if (null != memberSP && !memberSP.isEmpty())
						userMbr = memberSP.getAsString(MutualFundConstants.LBL_MBR_ID);
					else
						MkkLogger.log(MkkLevel.INFO, MEMBER_CODE_IS_NOT_DEFINED);
				}
				else
					MkkLogger.log(MkkLevel.INFO, USER_CODE_IS_NOT_DEFINED);

				SP authBag;
				
				if (KSPConstants.MKK_CODE.equals(userMbr)) 
					authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, userMbr, KSPConstants.YATIRIM_FONU,MutualFundConstants.PURPOSE_DECREASE_SHARE);
				else 
					authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember, KSPConstants.YATIRIM_FONU,MutualFundConstants.PURPOSE_DECREASE_SHARE);
				
				if (authBag.isEmpty()) 
					throw new KSPException(ErrorConstants.MY04_errorCode, THE_MESSAGE_MUST_USER_AUTHORIZATION);
				
				BigDecimal satPay = MutualFundUtil.getPoolBalance(exportMember, isinMicOid, mutualFund.getAddDefCodeOid());
				BigDecimal amount = mutualFund.getMfIncAmount();
				
				if (amount.compareTo(satPay) > 0)
					throw new KSPException(ErrorConstants.YF04_errorCode,"Pay azaltım adedi, SERB alt hesapta bulunan satılabilir pay adedinden küçük yada eşit olmalıdır.");

				String instCodeYFAZALTIM = MutualFundUtil.findInstCodeOidByCode(mutualFund.getOpReason()).getAsString(MutualFundConstants.LBL_MKK_INST_CODE_OID);
				String exportMbrId       = MutualFundUtil.getMemberByOid(exportMember).getAsString(MutualFundConstants.LBL_MBR_ID);
				String fromAccOid        = MutualFundUtil.getAccountByClass(exportMbrId, KSPConstants.IHRACCI_STLBLR_PYLR_HSB).getAsString(MutualFundConstants.LBL_ACC_OID);
				String subAccOid         = MutualFundUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(MutualFundConstants.LBL_SUBACCOID_LC);

				boolean checkCapitalCeiling = false;
				SP capitalControl = MutualFundUtil.getSecIsin(isin);

				BigDecimal capital = new BigDecimal(capitalControl.getAsString(MutualFundConstants.LBL_CAPITAL));
				BigDecimal shareValue = new BigDecimal(capitalControl.getAsString(MutualFundConstants.LBL_REG_VALUE));
				BigDecimal lastValue = capital.subtract(shareValue.multiply(amount));
				
				if (lastValue.signum() < 0) 
					throw new KSPException(ErrorConstants.YF25_errorCode, "Azaltılacak pay adedi ile beher hisse değerinin çarpımı sonucu bulunacak sermaye azaltım tutarı,ISIN-ın mevcut sermayesinden büyük olmamalıdır.");
				else 
					checkCapitalCeiling = true;
				
				SP createInstructionSP = new SP();
				createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ID, HibernateUtil.sequenceGenerator(MutualFundConstants.VAL_SQNC_INST));
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_SEQ_NO, MutualFundConstants.VAL_STR_1);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CODE_OID, instCodeYFAZALTIM);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_DATE, new MKKDateTime(true).toDateString());
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ADD_DEF_CODE_OID, mutualFund.getAddDefCodeOid());
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_STATUS, KSPConstants.ILK_GIRIS);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_AMOUNT, amount);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_REMAINDER, amount);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_DATE, MKKDateTimeUtil.formatAsMKKDate(mutualFund.getIncDate()));
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_TIME, KSPConstants.DEFAULT_INST_START_TIME);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_DATE, MKKDateTimeUtil.formatAsMKKDate(mutualFund.getIncDate()));
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PIECED, MutualFundConstants.N_FLAG);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PRIORITY, new BigDecimal(50));
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_MEMBER_OID, exportMember);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_MEMBER_OID, MutualFundConstants.BLANK);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_ACC_OID, fromAccOid);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_ACC_OID, MutualFundConstants.BLANK);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ISINMIC_OID, isinMicOid);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_SUB_OID, subAccOid);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_SUB_OID, subAccOid);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CSD_PRIORITY, new BigDecimal(1));
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_SEQ_NO, MutualFundConstants.VAL_STR_1);
				createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_ID_OID, spin.getAsString(MutualFundConstants.LBL_MESSAGE_OID));

				ServiceExecuter.execute(createInstructionSP);

				if (checkCapitalCeiling) 
					MutualFundUtil.updateIsinCapital(isin, lastValue.toString(), spin.getAsString(MutualFundConstants.LBL_MESSAGE_OID),spin.getAsString("MSG_FUNCTION_OID"));
				
				MutualFundUtil.getMessageById(relatedMessage).getAsString(MutualFundConstants.LBL_MESSAGE_OID);
				mutualFund.setOpStat("ON");
				mutualFund.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.update(mutualFund);
				session.flush();

				spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				spin.put(MutualFundConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
				spin.put(PARAM_KEY_ORDER_INDEX, mutualFund.getMsgSeqNo());
				ServiceExecuter.execute(spin);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spin;
	}

	@MksService(serviceName = MksServiceEnum.YF_CANCEL_SHARE_AMOUNT_CHANGE)
	public SP processCancelShareAmountChange(SP spin) throws KSPException {
		try {
			Session session  = HibernateUtil.getSession();
			MfundCptIncreases mutualFund = session.get(MfundCptIncreases.class, spin.getAsString(MutualFundConstants.MF_CPT_OBJID));
			
			if (mutualFund == null)
				throw new KSPException(ErrorConstants.YF88_errorCode, MFUND_CPT_INCREASE_NO_RECORD);
			else {
				String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
				String isin = "";

				SP isinSp = MutualFundUtil.getDefinedIsinMicByOid(mutualFund.getIsinMicOid());
				
				if (isinSp.existsKey(PARAM_KEY_ISIN)) 
					isin = isinSp.getAsString(PARAM_KEY_ISIN);
				else
					throw new KSPException(ErrorConstants.YF87_errorCode, ISINMIC_MUST_BE_REGISTERED_IN_THE_SYSTEM);
				
				String exportMember = MutualFundUtil.getSecIsin(isin).getAsString(MutualFundConstants.LBL_MBR_ID_OID);
				String investorMember = MutualFundUtil.getMemberByOid(exportMember).getAsString(MutualFundConstants.LBL_MBR_ID);
				
				if (exportMember == null) 
					throw new KSPException(ErrorConstants.YF89_errorCode, MutualFundConstants.IHRACCI_UYE_BULUNAMADI);

				SP userCodeSP = MutualFundUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(userCode);
				String userMbr = "";
				if (null != userCodeSP && !userCodeSP.isEmpty()) {
					String userMbrOid = userCodeSP.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
					SP memberSP = MutualFundUtil.getMemberByOid(userMbrOid);

					if (null != memberSP && !memberSP.isEmpty())
						userMbr = memberSP.getAsString(MutualFundConstants.LBL_MBR_ID);
					else
						MkkLogger.log(MkkLevel.INFO, MEMBER_CODE_IS_NOT_DEFINED);
				}
				else
					MkkLogger.log(MkkLevel.INFO, USER_CODE_IS_NOT_DEFINED);

				SP authBag;
				
				if (KSPConstants.MKK_CODE.equals(userMbr))
					authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, userMbr, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_CANCEL_SHARE_AMOUNT_CHANGE);
				else
					authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_CANCEL_SHARE_AMOUNT_CHANGE);
				
				if (authBag.isEmpty()) 
					throw new KSPException(ErrorConstants.MY04_errorCode, THE_MESSAGE_MUST_USER_AUTHORIZATION);

				if (!mutualFund.getOpStat().equals("GR"))
					throw new KSPException(ErrorConstants.YF35_errorCode, "Seçilen kaydın YATIRIM FONU PAY ARTIRIM listesindeki durum kodu=Giriş  olmalıdır.");

				mutualFund.setOpStat("IP");
				mutualFund.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.update(mutualFund);
				session.flush();

				spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				spin.put(MutualFundConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
				spin.put(PARAM_KEY_ORDER_INDEX, mutualFund.getMsgSeqNo());
				ServiceExecuter.execute(spin);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spin;
	}
	
	@SuppressWarnings("unchecked")
	private boolean isSecurityEntryRecordExists(String isin, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<SecurityEntry> query = session.createQuery("select entry from SecurityEntry entry where entry.isin =:isin and entry.opStat=:opStat ");
			query.setParameter("isin", isin);
			query.setParameter("opStat", opStat);
			
			return !query.list().isEmpty();
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

}