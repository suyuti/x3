package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVAL_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FOREIGN_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSV_YF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GERCEK_TUZEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUER_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUER_MBR_ID_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_OPEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NONNOTIFICATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_BUY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_BUY_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_RATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UNKNOWN_REF_NO;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.SEQ_UNKNOWN_REF_NO;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.UnknownShare;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan "Dönüşüm Bilgilerinin İletilmesi" ekranının fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author vdogan
 * @ex-author buner
 */
@Component(name = MksComponent.UnknownShare)
public class BP10 {
	
	//Common error notifications
	private static final String ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_10_DIGIT = "Vergi numarası iletilmiş ise; Vergi No nümerik olmalı ve alanın uzunluğu 10 olmalıdır. ";
	private static final String ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_11_DIGIT = "Vergi numarası iletilmiş ise; Vergi No nümerik olmalı ve alanın uzunluğu 11 olmalıdır. ";
	private static final String ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_10_DIGIT_OR_11_DIGIT = "Vergi numarası iletilmiş ise; Vergi No nümerik olmalı ve alanın uzunluğu 10 yada 11 olmalıdır. ";
	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan dönüşüm bilgilerinin iletim bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Dönüşüm Bilgilerinin İletim bilgilerini karşılayan metottan gelen ve dönüşüm bilgilerinin iletim bilgileri - giriş için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validatorNewBP10(SP spin) throws KSPException {

		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ISR_MBR_ID)))
			throw new KSPException(ErrorConstants.U061_errorCode, "İhraçcı üye kodu bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_RCV_MBR_ID)))
			throw new KSPException(ErrorConstants.TM09_errorCode, "Alıcı üye Kodu bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ISIN)))
			throw new KSPException(ErrorConstants.H073_errorCode, "ISIN bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_MIC)))
			throw new KSPException(ErrorConstants.H002_errorCode, "MIC bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ADD_DEF)))
			throw new KSPException(ErrorConstants.H074_errorCode, "Ek tanım bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_INV_ACC_NO)))
			throw new KSPException(ErrorConstants.Y003_errorCode, "Yatırımcı hesap numarası bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_AMOUNT)))
			throw new KSPException(ErrorConstants.TM06_errorCode, "Pay Adeti bilgisi dolu olmalıdır.");
	}

	private static void controleTaxFields(SP spin) throws KSPException {

		if (StringUtils.isNotEmpty(spin.getAsString(PARAM_KEY_INV_TAX_NO))) {
			longParse(spin, PARAM_KEY_INV_TAX_NO);

			if (!(spin.getAsString(PARAM_KEY_INV_TAX_NO).trim().length() == 10 || spin.getAsString(PARAM_KEY_INV_TAX_NO).trim().length() == 11))
				throw new KSPException(ErrorConstants.TM547_errorCode,ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_10_DIGIT_OR_11_DIGIT);
		}

		if (StringUtils.isNotEmpty(spin.getAsString(PARAM_KEY_SEC_BUY_PRICE))) {
			BigDecimal secBuyPrice = null;
			try {
				secBuyPrice = new BigDecimal(spin.getAsString(PARAM_KEY_SEC_BUY_PRICE));
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.KT106_errorCode,
						"Alış maliyeti bilgisi iletilmiş ise; Alış maliyeti bilgisi nümerik olmayan karakter içermemelidir.");
			}

			if (secBuyPrice.signum() < 0)
				throw new KSPException(ErrorConstants.KT111_errorCode, "Alış maliyeti bilgisi  iletilmiş ise; Alış maliyeti bilgisi negatif olamaz.");

			if ((secBuyPrice.unscaledValue().toString().length() - secBuyPrice.scale()) < 22 ) {
				if(secBuyPrice.scale() > 2)
					throw new KSPException(ErrorConstants.KT108_errorCode, "Alış maliyeti bilgisi iletilmiş ise; Alış maliyeti küsurat bilgisi en fazla 2 haneli olabilir.");
			}
			else
				throw new KSPException(ErrorConstants.KT107_errorCode,
						"Alış maliyeti bilgisi iletilmiş ise; Alış maliyeti bilgisi en fazla 23 haneli olabilir.");
		}

		if (StringUtils.isNotEmpty(spin.getAsString(PARAM_KEY_TAX_RATE))) {
			BigDecimal taxRate = null;
			try {
				taxRate = new BigDecimal(spin.getAsString(PARAM_KEY_TAX_RATE));
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.KT109_errorCode, "Vergi oranı iletilmiş ise; Vergi oranı bilgisi nümerik olmalıdır.");
			}

			if (taxRate.signum() < 0)
				throw new KSPException(ErrorConstants.KT112_errorCode, "Vergi oranı bilgisi iletilmiş ise; Vergi oranı bilgisi negatif olamaz.");

			if (taxRate.compareTo(new BigDecimal("100.00")) <= 0  ) {
				if(taxRate.scale() > 2)
					throw new KSPException(ErrorConstants.KT110_errorCode,"Vergi oranı iletilmiş ise; Vergi oranı küsurat bilgisi en fazla 2 haneli olabilir.");
			}
			else
				throw new KSPException(ErrorConstants.KT113_errorCode, "Vergi oranı iletilmiş ise; Vergi oranı 100.00’dan büyük olamaz.");
		}

		if (StringUtils.isNotEmpty(spin.getAsString(PARAM_KEY_SEC_BUY_DATE))) {
			try {
				new MKKDateTime(spin.getAsString(PARAM_KEY_SEC_BUY_DATE));
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
				throw new KSPException(ErrorConstants.T084_errorCode, "Alış tarihi ileitilmiş ise; tarih formatı kontrol edilir.");
			}
		}
	}

	public static void longParse(SP spin, String paramKey) throws KSPException {
		try {
			Long.parseLong(spin.getAsString(paramKey));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(ErrorConstants.TM297_errorCode,
					ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_10_DIGIT);
		}
	}
	
	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan dönüşüm bilgileri iletim bilgilerinin doğruluğunu kontrol ederek veritabanına kaydetme işlemini
	 * gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Dönüşüm Bilgileri İletim giriş bilgilerini karşılayan metottan gelen ve dönüşüm bilgileri iletim bilgileri - giriş için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP10_NEW, validatorMethod = "validatorNewBP10")
	public SP processOrderNewBP10(SP spin) throws KSPException {

		BigDecimal orderNo = new BigDecimal(spin.get(PARAM_KEY_ORDER_NO).toString());
		String orderIndex = spin.getAsString(PARAM_KEY_ORDER_INDEX);
		String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		UnknownShare mfList = new UnknownShare();
		String issuerMbrCode = spin.get(PARAM_KEY_ISR_MBR_ID).toString();// ihraçcı
		String rcvMbrCode = spin.get(PARAM_KEY_RCV_MBR_ID).toString();// alıcı üye
		String isin = spin.get(PARAM_KEY_ISIN).toString();
		String mic = spin.get(PARAM_KEY_MIC).toString();
		String addDefCode = spin.get(PARAM_KEY_ADD_DEF).toString();

		String invAccNo = spin.get(PARAM_KEY_INV_ACC_NO).toString();// yatırımcı hesap no
		BigDecimal shareAmount = new BigDecimal(spin.get(PARAM_KEY_AMOUNT).toString());//
		String userCode = spin.getAsString(PARAM_KEY_SENDER);// işlemi yapan kullanıcı
		String userMbrCode = spin.getAsString(PARAM_KEY_SENDER_MEMBER);// işlemi yapan üye
		String userType = spin.getAsString(PARAM_KEY_SENDER_TYPE);// Kullanıcı tipi
		String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);// NEW_SHARE
		String messageType = spin.getAsString(PARAM_KEY_TYPE);// BP

		String invTaxNo = spin.getAsString(PARAM_KEY_INV_TAX_NO);
		String secBuyDate = spin.getAsString(PARAM_KEY_SEC_BUY_DATE);
		String secBuyPrice = spin.getAsString(PARAM_KEY_SEC_BUY_PRICE);
		String taxRate = spin.getAsString(PARAM_KEY_TAX_RATE);
		String invRegNoOid = "";

		try {

			UnknownShareUtil.hasPrivilege(userCode, userMbrCode, messageType, messagePurpose);

			if (!issuerMbrCode.equals(userMbrCode)) 
				throw new KSPException(ErrorConstants.U018_errorCode, "İhraçcı Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır");
			
			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(secBuyDate), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.T109_errorCode, "Kıymet alış tarihi güncel tarihten küçük yada eşit olmalıdır");

			BP10.controleTaxFields(spin);
			UnknownShareUtil.validateMember(issuerMbrCode, mic, userType, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_NEW_BP10,
					KSPConstants.SENDER);
			UnknownShareUtil.validateISIN(isin, mic, userType, messageType, messagePurpose);
			UnknownShareUtil.validateMember(rcvMbrCode, mic, userType, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_NEW_BP10,
					KSPConstants.RECEIVER);
			UnknownShareUtil.validateAddDef(addDefCode, userType, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_NEW_BP10,
					KSPConstants.SENDER, userMbrCode);
			//Uye kiymet iliskisi kontrolü yapılır
			String sdrMbrOid = UnknownShareUtil.getMemberById(issuerMbrCode, KSPConstants.SENDER).getAsString(PARAM_KEY_MBR_OID); 
			SP memberISIN = UnknownShareUtil.getSecIsinById(isin);
			if (!memberISIN.getAsString(PARAM_KEY_MBR_ID_OID).equals(sdrMbrOid))
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu ihraçcı üye koduna ait olmalıdır");
			
			if (UnknownShareUtil.getMemberById(rcvMbrCode, KSPConstants.RECEIVER).getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.IHRACCI)) {
				if (UnknownShareUtil.getSecAddDef(addDefCode).getAsString(PARAM_KEY_IS_OPEN).equals("Y")) 
					throw new KSPException(ErrorConstants.H050_errorCode, "Ek tanım kodu halka kapalı olmalıdır");
				
				if (!userMbrCode.equals(rcvMbrCode)) 
					throw new KSPException(ErrorConstants.U041_errorCode, "Gönderen ihraçcı kurum kodu ile aynı olmalıdır");
				
			}

			String toAccOid = UnknownShareUtil.validateAccount(rcvMbrCode, invAccNo, userType, KSPConstants.BILINMEYEN_PAYLAR,
					UnknownShareConstants.PURPOSE_NEW_BP10, KSPConstants.RECEIVER, mic).getAsString(PARAM_KEY_ACC_OID);
			String accClass = UnknownShareUtil.getAccountByOid(toAccOid).getAsString(PARAM_KEY_ACC_CLASS);
			if (!accClass.equals("1") && !accClass.equals("2") && !accClass.equals("3") && !accClass.equals("4") && !accClass.equals("6") && !accClass.equals("10"))
				throw new KSPException(ErrorConstants.Y211_errorCode, "Yatırımcı hesap sınıfı 1,2,3,4,6 veya 10 olmalıdır");
			
			String rcvMbrOid = UnknownShareUtil.getMemberById(rcvMbrCode, KSPConstants.RECEIVER).getAsString(PARAM_KEY_MBR_OID);

			SP reasonCodeSP = new SP();
			reasonCodeSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT_REASON_CODE);
			reasonCodeSP.put(PARAM_KEY_OID, toAccOid);
			reasonCodeSP = ServiceExecuter.execute(reasonCodeSP);

			SP invSP;
			if (!(reasonCodeSP.get(PARAM_KEY_REASON_CODE).toString().equals(KSPConstants.NDN_KODU_FON_GECIS)
					&& (UnknownShareUtil.getSecIsinById(isin).get(PARAM_KEY_DET_CLASS_CODE).toString().charAt(0) == 'F'))) {
				if (StringUtils.isNotEmpty(spin.getAsString(PARAM_KEY_INV_REG_NO))) {
					invSP = UnknownShareUtil.getInvestorByRegNo(new BigDecimal(spin.get(PARAM_KEY_INV_REG_NO).toString()));
					invRegNoOid = invSP.getAsString(PARAM_KEY_INV_OID);
					UnknownShareUtil.controleInvestor(invRegNoOid, rcvMbrOid, toAccOid);
					//Sicil no ile birlikte vkn de iletilmiş ise 11 hane, yabancı ise 10 hane kontrolü yapılır
					if (StringUtils.isNotEmpty(spin.getAsString(PARAM_KEY_INV_TAX_NO))) { 
						longParse(spin, PARAM_KEY_INV_TAX_NO);															
						
						//yatırımcı yerli ve gerçekse
						if (invSP.getAsString(PARAM_KEY_FOREIGN_FLAG).equals(KSPConstants.UYRUK_YERLI)
								&& invSP.getAsString(PARAM_KEY_GERCEK_TUZEL).equals(KSPConstants.KIMLIK_GERCEK)){
							if(spin.getAsString(PARAM_KEY_INV_TAX_NO).trim().length() != 11)
							throw new KSPException(ErrorConstants.TM546_errorCode,
							        ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_11_DIGIT);
						}
						else {
							if (spin.getAsString(PARAM_KEY_INV_TAX_NO).trim().length() != 10) {
								throw new KSPException(ErrorConstants.TM297_errorCode,
								        ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_10_DIGIT);
							}
						}
					}
				}
				else {
					throw new KSPException(ErrorConstants.Y017_errorCode, "Yatırımcı sicil numarası bilgisi dolu olmalıdır.");
				}
			}
			else {// FG ve FON ise ve Sicil girdiyse
				if (StringUtils.isNotEmpty(spin.getAsString(PARAM_KEY_INV_REG_NO))) {
					invSP = UnknownShareUtil.getInvestorByRegNo(new BigDecimal(spin.get(PARAM_KEY_INV_REG_NO).toString()));
					invRegNoOid = invSP.getAsString(PARAM_KEY_INV_OID);
					UnknownShareUtil.controleInvestor(invRegNoOid, rcvMbrOid, toAccOid);
					// Sicil no ile birlikte vergi kimlik no da iletilmişse,
					// yerli ise 11 hane, yabancı ise 10 hane kontrolü yapılır
					if (StringUtils.isNotEmpty(spin.getAsString(PARAM_KEY_INV_TAX_NO))) {
						longParse(spin, PARAM_KEY_INV_TAX_NO);						
						// yatırımcı yerli ve gerçek ise
						if (invSP.getAsString(PARAM_KEY_FOREIGN_FLAG).equals(KSPConstants.UYRUK_YERLI) &&
								invSP.getAsString(PARAM_KEY_GERCEK_TUZEL).equals(KSPConstants.KIMLIK_GERCEK)) {	
							if(spin.getAsString(PARAM_KEY_INV_TAX_NO).trim().length() != 11)
								throw new KSPException(ErrorConstants.TM546_errorCode,
										ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_11_DIGIT);							
						}
						else if (spin.getAsString(PARAM_KEY_INV_TAX_NO).trim().length() != 10) {
							throw new KSPException(ErrorConstants.TM297_errorCode,
										ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_10_DIGIT);
						}
					}
				}
			}

			if (shareAmount.signum() <= 0) {
				throw new KSPException(ErrorConstants.TM369_errorCode, "Adet sıfırdan büyük olmalıdır");
			}

			String secAddDefOid = UnknownShareUtil.getSecAddDefById(addDefCode).getAsString(PARAM_KEY_ADD_DEF_OID);
			String fromAccOid = UnknownShareUtil.getAccountByClass(issuerMbrCode, KSPConstants.KAYDI_BILINMEYEN_ORTAK_HESABI).getAsString(PARAM_KEY_ACC_OID);
			SP isinmic = UnknownShareUtil.getSecurityByIsinMic(isin, mic);

			String isinMicOid = isinmic.getAsString(PARAM_KEY_ISIN_MIC_OID);

			String subAccSERB = UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString("subAccOid");

			if (!UnknownShareUtil.getBalance(secAddDefOid, fromAccOid, subAccSERB, isinMicOid, sdrMbrOid).isEmpty()) {
				BigDecimal balance = new BigDecimal(
						((UnknownShareUtil.getBalance(secAddDefOid, fromAccOid, subAccSERB, isinMicOid, sdrMbrOid).existsKey(PARAM_KEY_BALANCE))
								? UnknownShareUtil.getBalance(secAddDefOid, fromAccOid, subAccSERB, isinMicOid, sdrMbrOid).getAsString(PARAM_KEY_BALANCE)
								: "0"));
				if (balance.compareTo(shareAmount) < 0)
					throw new KSPException(ErrorConstants.B012_errorCode, "İhraçcı üyenin serbest hesabındaki bakiye, mesajla iletilen pay adetini karşılamalıdır");
				
			}
			if (UnknownShareUtil.controlBpProcessingOfIsins(isinMicOid))
				throw new KSPException(ErrorConstants.BP024_errorCode, "");

			mfList.setOpStat(KSPConstants.BP_ENTER);
			mfList.setAddDefOid(secAddDefOid);
			mfList.setIsrAccIdOid(fromAccOid);
			mfList.setAmount(shareAmount);
			mfList.setIsinMicOid(isinMicOid);
			mfList.setRcvMbrOid(rcvMbrOid);
			BigDecimal refNo = new BigDecimal(UnknownShareUtil.getRefNo(SEQ_UNKNOWN_REF_NO));
			mfList.setRefNo(refNo);
			mfList.setSdrMbrOid(sdrMbrOid);
			mfList.setProcessDate(new MKKDateTime(true).toDateString());
			mfList.setMsgIdOid(msgOid);
			mfList.setMsgSeqNo(orderNo);
			mfList.setInvAccIdOid(toAccOid);
			mfList.setInvRegNoOid(invRegNoOid);
			
			EntityUtil.saveOrUpdateEntity(mfList);

			UnknownShareUtil.setTaxInfos(msgOid, orderNo.toString(), invTaxNo, secBuyDate, secBuyPrice, taxRate);

			spin.put(PARAM_KEY_REF_NO, mfList.getRefNo().toString());

			if (spin.existsKey(PARAM_KEY_FROM_CSV)) {
				String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo.toString(), csvRow, null);
			}

			if (spin.existsKey(PARAM_KEY_FROM_CSV_YF)) {
				String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);
				UnknownShareUtil.createCSVLog(msgOid, orderNo.toString(), csvRow, null, false);
			}

			UnknownShareUtil.callNotification(spin, orderIndex, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir",false);


			spin.remove(PARAM_KEY_MSG_FUNCTION_OID);
			try {
				spin.put(PARAM_KEY_PURPOSE, UnknownShareConstants.PURPOSE_APPROVE_BP10);
				spin.setServiceName(MksServiceEnum.BP10_APPROVE);
				spin.put(PARAM_KEY_NONNOTIFICATION, "TRUE");
				ServiceExecuter.execute(spin);

				spin.put(PARAM_KEY_PURPOSE, UnknownShareConstants.PURPOSE_APPROVE_SHARE_OG);
				spin.setServiceName(MksServiceEnum.BP10_APPROVE);
				spin.put(PARAM_KEY_NONNOTIFICATION, "TRUE");
				spin.put(PARAM_KEY_SENDER_MEMBER, rcvMbrCode);
				ServiceExecuter.execute(spin);

			}
			catch (KSPException e) {
				if(StringUtils.equals(e.getCode(),ErrorConstants.MY04_errorCode))
					MkkLogger.log(MkkLevel.INFO, "rcvMbrCode :" + rcvMbrCode + " MY04 almıştır. " + e);
				else
					ExceptionHandler.throwException(e);
			}
			finally {
				spin.put(PARAM_KEY_APPROVED, true);
			}

		}
		catch (Exception e) {
			if (spin.existsKey(PARAM_KEY_FROM_CSV) || spin.existsKey(PARAM_KEY_FROM_CSV_YF)) {
				String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo.toString(), csvRow, e);
				UnknownShareUtil.callNotificationInNewTx(spin, spin.getAsString(PARAM_KEY_ORDER_INDEX), new KSPException(e).getCode(), e.getMessage());
			}

			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına iptal statüsü ile güncellenecek olan dönüşüm bilgilerinin iletim bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Dönüşüm Bilgilerinin İletim bilgilerini karşılayan metottan gelen ve dönüşüm bilgilerinin iletim bilgileri - iptal için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validatorCancelBP10(SP spin) throws KSPException {
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ISR_MBR_ID)))
			throw new KSPException(ErrorConstants.U061_errorCode, "İhraçcı üye kodu bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_RCV_MBR_ID)))
			throw new KSPException(ErrorConstants.TM09_errorCode, "Alıcı üye Kodu bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_REF_NO)))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(UnknownShareConstants.MESSAGE_ID)))
			throw new KSPException(ErrorConstants.M039_errorCode, "Mesaj numarası bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ORDER_NO)))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına iptal statüsü ile kaydedilecek olan dönüşüm bilgileri iletim bilgilerinin doğruluğunu kontrol ederek veritabanına
	 * kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Dönüşüm Bilgileri İletim iptal bilgilerini karşılayan metottan gelen ve dönüşüm bilgileri iletim bilgileri - iptal için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP10_CANCEL, validatorMethod = "validatorCancelBP10")
	public SP processOrderCancelBP10(SP spin) throws KSPException {

		try {

			String refNo = spin.get(PARAM_KEY_REF_NO).toString();
			String issuerMbrCode = spin.get(PARAM_KEY_ISR_MBR_ID).toString();
			String orderIndex = spin.getAsString(PARAM_KEY_ORDER_INDEX);
			String userCode = spin.getAsString(PARAM_KEY_SENDER);// işlemi yapan kullanıcı
			String userMbrCode = spin.getAsString(PARAM_KEY_SENDER_MEMBER);// işlemi yapan üye 
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);
			String messageType = KSPConstants.BILINMEYEN_PAYLAR;

			UnknownShareUtil.hasPrivilege(userCode, userMbrCode, messageType, messagePurpose);
			UnknownShare mfList = UnknownShareUtil.getUnknownShareInformation(new BigDecimal(refNo));

			if (!UnknownShareUtil.getMemberByOid(mfList.getSdrMbrOid()).getAsString(PARAM_KEY_MBR_ID).equals(issuerMbrCode))
				throw new KSPException(ErrorConstants.M032_errorCode, "Bilinmeyen pay dönüşüm referans numarası ihraçcı üye koduna ait olmalıdır");
			
			if (!mfList.getOpStat().equals("GR") && messagePurpose.equals(UnknownShareConstants.PURPOSE_CANCEL_BP10))
				throw new KSPException(ErrorConstants.TM151_errorCode, "Kaydın durumu ''GR'' olmalıdır");
			else if (!mfList.getOpStat().equals("ON") && messagePurpose.equals(UnknownShareConstants.PURPOSE_CANCEL_SHARE_OG))
				throw new KSPException(ErrorConstants.BP027_errorCode, "Kaydın durumu ''ON'' olmalıdır");
			else if (!mfList.getOpStat().equals("OG") && messagePurpose.equals(UnknownShareConstants.PURPOSE_CANCEL_SHARE_OK))
				throw new KSPException(ErrorConstants.BP028_errorCode, "Kaydın durumu ''OG'' olmalıdır");
			
			EntityUtil.lockObjectWithNoWait(mfList);

			if (messagePurpose.equals(UnknownShareConstants.PURPOSE_CANCEL_BP10))
				mfList.setOpStat("IP");
			else if (messagePurpose.equals(UnknownShareConstants.PURPOSE_CANCEL_SHARE_OG))
				mfList.setOpStat("OG");
			else if (messagePurpose.equals(UnknownShareConstants.PURPOSE_CANCEL_SHARE_OK))
				mfList.setOpStat("KP");

			mfList.setProcessDate(new MKKDateTime(true).toDateString());
			EntityUtil.saveOrUpdateEntity(mfList);

			spin.put(PARAM_KEY_APPROVAL_DATE, mfList.getProcessDate());
			spin.put(PARAM_KEY_UNKNOWN_REF_NO, mfList.getRefNo().toString());
			spin.put(PARAM_KEY_ISSUER_MBR_ID, CacheHelper.getCacheByOid(mfList.getSdrMbrOid(), Member.class).getMbrId());
			spin.put(PARAM_KEY_ISSUER_MBR_ID_TITLE, CacheHelper.getCacheByOid(mfList.getSdrMbrOid(), Member.class).getTitle());
			spin.put(PARAM_KEY_RCV_MBR_ID, CacheHelper.getCacheByOid(mfList.getRcvMbrOid(), Member.class).getMbrId());
			spin.put(PARAM_KEY_RCV_MBR_ID_TITLE, CacheHelper.getCacheByOid(mfList.getRcvMbrOid(), Member.class).getTitle());
			
			UnknownShareUtil.callNotification(spin, orderIndex, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir",false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay statüsü ile güncellenecek olan dönüşüm bilgilerinin iletim bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Dönüşüm Bilgilerinin İletim bilgilerini karşılayan metottan gelen ve dönüşüm bilgilerinin iletim bilgileri - onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validatorApproveBP10(SP spin) throws KSPException {
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ISR_MBR_ID)))
			throw new KSPException(ErrorConstants.U061_errorCode, "İhraçcı üye kodu bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_REF_NO)))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(UnknownShareConstants.MESSAGE_ID)))
			throw new KSPException(ErrorConstants.M039_errorCode, "Mesaj numarası bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ORDER_NO)))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır");
		
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay statüsü ile kaydedilecek olan dönüşüm bilgileri iletim bilgilerinin doğruluğunu kontrol ederek veritabanına
	 * kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Dönüşüm Bilgileri İletim onay bilgilerini karşılayan metottan gelen ve dönüşüm bilgileri iletim bilgileri - onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP10_APPROVE, validatorMethod = "validatorApproveBP10")
	public SP processOrderApproveBP10(SP spin) throws KSPException {
		
		try {
			String orderIndex = spin.getAsString(PARAM_KEY_ORDER_INDEX);
			String issuerMbrCode = spin.get(PARAM_KEY_ISR_MBR_ID).toString();
			String refNo = spin.get(PARAM_KEY_REF_NO).toString();
			String userCode = spin.getAsString(PARAM_KEY_SENDER);// işlemi yapan kullanıcı
			String userMbrCode = spin.getAsString(PARAM_KEY_SENDER_MEMBER);// işlemi yapan üye
			String userType = spin.getAsString(PARAM_KEY_SENDER_TYPE);// Kullanıcı tipi
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);
			String messageType = spin.getAsString(PARAM_KEY_TYPE);
			UnknownShare mfList = UnknownShareUtil.getUnknownShareInformation(new BigDecimal(refNo));
			String secAddDefOid = mfList.getAddDefOid();
			String rcvMbrOid = mfList.getRcvMbrOid();
			String sdrMbrOid = mfList.getSdrMbrOid();
			String isin = UnknownShareUtil.getIsinFromIsinMicOid(mfList.getIsinMicOid());
			String mic = UnknownShareUtil.getMicFromIsinMicOid(mfList.getIsinMicOid());
			String addDefCode = UnknownShareUtil.getAddDefCodeFromAddDefOid(mfList.getAddDefOid());
			String invAccNo = UnknownShareUtil.getAccountByOid(mfList.getInvAccIdOid()).getAsString(PARAM_KEY_ACC_NO);
			String rcvMbrCode = UnknownShareUtil.getMemberByOid(rcvMbrOid).getAsString(PARAM_KEY_MBR_ID);

			UnknownShareUtil.hasPrivilege(userCode, userMbrCode, messageType, messagePurpose);
			UnknownShareUtil.validateMember(issuerMbrCode, mic, userType, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_APPROVE_BP10,
					KSPConstants.SENDER);
			UnknownShareUtil.getAccountByOid(mfList.getInvAccIdOid()).getAsString(PARAM_KEY_ACC_NO);
			UnknownShareUtil.validateMember(rcvMbrCode, mic, userType, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_APPROVE_BP10,
					KSPConstants.RECEIVER);
			UnknownShareUtil.validateAddDef(addDefCode, userType, messageType, messagePurpose, KSPConstants.RECEIVER, rcvMbrCode);
			UnknownShareUtil.validateISIN(isin, mic, userType, messageType, messagePurpose);
			String toAccOid = UnknownShareUtil.validateAccount(rcvMbrCode, invAccNo, userType, KSPConstants.BILINMEYEN_PAYLAR,
					UnknownShareConstants.PURPOSE_APPROVE_BP10, KSPConstants.RECEIVER, mic).getAsString(PARAM_KEY_ACC_OID);

			if (UnknownShareUtil.getMemberByOid(rcvMbrOid).getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.IHRACCI) && 
					UnknownShareUtil.getSecAddDefByOid(secAddDefOid).getAsString(PARAM_KEY_IS_OPEN).equals("Y"))
				throw new KSPException(ErrorConstants.H050_errorCode, " Ek tanım kodu halka kapalı olmalıdır. ");					

			if (!UnknownShareUtil.getMemberByOid(sdrMbrOid).getAsString(PARAM_KEY_MBR_ID).equals(issuerMbrCode))
				throw new KSPException(ErrorConstants.M032_errorCode, "Bilinmeyen pay dönüşüm referans numarası ihraçcı üye koduna ait olmalıdır");
			
			SP reasonCodeSP = new SP();
			reasonCodeSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT_REASON_CODE);
			reasonCodeSP.put(PARAM_KEY_OID, toAccOid);
			reasonCodeSP = ServiceExecuter.execute(reasonCodeSP);

			if ((!(reasonCodeSP.get(PARAM_KEY_REASON_CODE).toString().equals(KSPConstants.NDN_KODU_FON_GECIS)
					&& (UnknownShareUtil.getSecIsinById(isin).get(PARAM_KEY_DET_CLASS_CODE).toString().charAt(0) == 'F')))
					|| !(mfList.getInvRegNoOid() == null || mfList.getInvRegNoOid().trim().equals(""))) {
				UnknownShareUtil.controleInvestor(mfList.getInvRegNoOid(), rcvMbrOid, toAccOid);
			}

			if (!mfList.getOpStat().equals("GR") && messagePurpose.equals(UnknownShareConstants.PURPOSE_APPROVE_BP10))
				throw new KSPException(ErrorConstants.TM151_errorCode, "Kaydın durumu ''GR'' olmalıdır");
			else if (!mfList.getOpStat().equals("ON") && messagePurpose.equals(UnknownShareConstants.PURPOSE_APPROVE_SHARE_OG))
				throw new KSPException(ErrorConstants.BP027_errorCode, "Kaydın durumu ''ON'' olmalıdır");
			else if (!mfList.getOpStat().equals("OG") && messagePurpose.equals(UnknownShareConstants.PURPOSE_APPROVE_SHARE_OK))
				throw new KSPException(ErrorConstants.BP028_errorCode, "Kaydın durumu ''OG'' olmalıdır");

			String sdrMbrCode = UnknownShareUtil.getMemberByOid(sdrMbrOid).getAsString(PARAM_KEY_MBR_ID);
			String instCodeOid = UnknownShareUtil.findInstCodeOidByCode(KSPConstants.DONUSECEK_PAY_ONAY_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			String fromAccOid = UnknownShareUtil.getAccountByClass(sdrMbrCode, KSPConstants.KAYDI_BILINMEYEN_ORTAK_HESABI).getAsString(PARAM_KEY_ACC_OID);
			String isinMicOid = UnknownShareUtil.getSecurityByIsinMic(isin, mic).getAsString(PARAM_KEY_ISIN_MIC_OID);
			String subAccSERB = UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString("subAccOid");

			if (!UnknownShareUtil.getBalance(secAddDefOid, fromAccOid, subAccSERB, isinMicOid, sdrMbrOid).isEmpty()) {
				BigDecimal balance = new BigDecimal(
						((UnknownShareUtil.getBalance(secAddDefOid, fromAccOid, subAccSERB, isinMicOid, sdrMbrOid).existsKey(PARAM_KEY_BALANCE))
								? UnknownShareUtil.getBalance(secAddDefOid, fromAccOid, subAccSERB, isinMicOid, sdrMbrOid).getAsString(PARAM_KEY_BALANCE)
								: "0"));
				if (balance.compareTo(mfList.getAmount()) < 0) {
					throw new KSPException(ErrorConstants.B012_errorCode,
							"İhraçcı üyenin serbest hesabındaki bakiye, mesajla iletilen pay adetini karşılamalıdır");
				}
			}

			if (UnknownShareUtil.controlBpProcessingOfIsins(isinMicOid))
				throw new KSPException(ErrorConstants.BP024_errorCode, "");

			// YF CSV'sinden geliyorsa talimat ANLIK değil OK konumunda
			// yaratılır. Instruction_objid dönülür.
			
			if (messagePurpose.equals(UnknownShareConstants.PURPOSE_APPROVE_SHARE_OK)) {

				SP createInstructionSP = new SP();
				createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				createInstructionSP.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
				createInstructionSP.put("MKK_INST_SEQ_NO", "1");
				createInstructionSP.put("MKK_INST_CODE_OID", instCodeOid);
				createInstructionSP.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				createInstructionSP.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
				createInstructionSP.put("MKK_INST_STATUS", spin.existsKey(PARAM_KEY_FROM_CSV_YF) ? KSPConstants.GERCEKLESTI : KSPConstants.ANLIK);
				createInstructionSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				createInstructionSP.put("MKK_INST_AMOUNT", mfList.getAmount());
				createInstructionSP.put("MKK_INST_REMAINDER", mfList.getAmount());
				createInstructionSP.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				createInstructionSP.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				createInstructionSP.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				createInstructionSP.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
				createInstructionSP.put("MKK_INST_PIECED", "N");
				createInstructionSP.put("MKK_INST_PRIORITY", new BigDecimal(50));
				createInstructionSP.put("MKK_INST_FROM_MEMBER_OID", sdrMbrOid);
				createInstructionSP.put("MKK_INST_TO_MEMBER_OID", rcvMbrOid);
				createInstructionSP.put("MKK_INST_FROM_ACC_OID", fromAccOid);
				createInstructionSP.put("MKK_INST_TO_ACC_OID", toAccOid);
				createInstructionSP.put("MKK_INST_ISINMIC_OID", isinMicOid);
				createInstructionSP.put("MKK_INST_FROM_SUB_OID", subAccSERB);
				createInstructionSP.put("MKK_INST_TO_SUB_OID", subAccSERB);
				createInstructionSP.put("MKK_INST_CSD_PRIORITY", new BigDecimal(1));
				createInstructionSP.put("MKK_INST_MSG_SEQ_NO", mfList.getMsgSeqNo());
				createInstructionSP.put("MKK_INST_MSG_ID_OID", mfList.getMsgIdOid());
				ServiceExecuter.execute(createInstructionSP);
			}
			EntityUtil.lockObjectWithNoWait(mfList);
			if (messagePurpose.equals(UnknownShareConstants.PURPOSE_APPROVE_BP10))
				mfList.setOpStat("ON");
			else if (messagePurpose.equals(UnknownShareConstants.PURPOSE_APPROVE_SHARE_OG))
				mfList.setOpStat("OG");
			else if (messagePurpose.equals(UnknownShareConstants.PURPOSE_APPROVE_SHARE_OK))
				mfList.setOpStat("OK");

			mfList.setProcessDate(new MKKDateTime(true).toDateString());
			mfList.setApprovalDate(new MKKDateTime(true).toDateString());
			EntityUtil.saveOrUpdateEntity(mfList);

			if (!spin.existsKey(PARAM_KEY_NONNOTIFICATION)) {
				SP notifSp = new SP();
				notifSp.putAll(spin);
				notifSp.put(PARAM_KEY_TO_ACC_OID, toAccOid);
				notifSp.put(PARAM_KEY_TO_SUB_ACC_OID, subAccSERB);
				notifSp.put(PARAM_KEY_ADD_DEF_CODE_OID, secAddDefOid);
				notifSp.put(PARAM_KEY_ISINMIC_OID, isinMicOid);
				notifSp.put(PARAM_KEY_FROM_ACC_OID, fromAccOid);
				notifSp.put(PARAM_KEY_APPROVAL_DATE, mfList.getProcessDate());
				notifSp.put(PARAM_KEY_UNKNOWN_REF_NO, mfList.getRefNo());
				notifSp.put(PARAM_KEY_ISSUER_MBR_ID, CacheHelper.getCacheByOid(mfList.getSdrMbrOid(), Member.class).getMbrId());
				notifSp.put(PARAM_KEY_ISSUER_MBR_ID_TITLE, CacheHelper.getCacheByOid(mfList.getSdrMbrOid(), Member.class).getTitle());
				notifSp.put(PARAM_KEY_RCV_MBR_ID, CacheHelper.getCacheByOid(mfList.getRcvMbrOid(), Member.class).getMbrId());
				notifSp.put(PARAM_KEY_RCV_MBR_ID_TITLE, CacheHelper.getCacheByOid(mfList.getRcvMbrOid(), Member.class).getTitle());
				UnknownShareUtil.callNotification(notifSp, orderIndex, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir.",false);

			}

			if (messagePurpose.equals(UnknownShareConstants.PURPOSE_APPROVE_SHARE_OG)) {

				boolean hasPrivilege = hasPrivilege(userCode, userMbrCode, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_APPROVE_SHARE_OK);

				if (hasPrivilege) {
					spin.remove(PARAM_KEY_MSG_FUNCTION_OID);
					spin.put(PARAM_KEY_PURPOSE, UnknownShareConstants.PURPOSE_APPROVE_SHARE_OK);
					spin.put(PARAM_KEY_NONNOTIFICATION, "TRUE");
					spin.setServiceName(MksServiceEnum.BP10_APPROVE);
					ServiceExecuter.execute(spin);
					// Onay sonrasında rapor göstermek için kulanılır. CSV  YF için gerekli bir paramtre.
					spin.put(PARAM_KEY_APPROVED, true); 
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}
	
	public static boolean hasPrivilege(String userCode, String issuerMember, String messageType, String messagePurpose)throws KSPException{
		boolean hasPrivilege = false;
		try {
			UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);
			hasPrivilege = true;
		}
		catch (Exception e2) {
			MkkLogger.log(MkkLevel.ERROR, "processOrderApproveBP10 is failed !!", e2);	
		}
		return hasPrivilege;
	}	
}