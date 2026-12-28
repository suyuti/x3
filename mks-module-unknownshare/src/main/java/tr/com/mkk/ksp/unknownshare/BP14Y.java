package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADCR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVAL_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EFT_QUERY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FNAME_LNAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_OPEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIX_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOMINAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOM_BEARER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ISIN_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYING_ORGANIZATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_RECEIPT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REALISE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIPT_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_FEE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RTABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RU_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SALE_BLOCK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_NOM_BEARER_STATE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_RU_ACTIVITY_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SWIFT_PROCESS_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TALIMAT_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSFORM_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSFORM_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TSP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VAR_KAP;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.SEQ_UNKNOWN_REF_NO;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.orm.ExemptInvestor;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTransReceipt;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan "Kıymet Dönüşümlerinin Bakımı" ekranının fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author vdogan
 * @ex-author buner
 */
@Component(name = MksComponent.UnknownShare)
public class BP14Y {

	// Common error notifications
	private static final String ERR_NOTIF_KEY_PROC_DATE_BE_UP_TO_DATE = "Dönüşüm tarihi (işlem tarihi), güncel tarihten büyük ya da güncel tarihe eşit olmalı";
	private static final String ERR_NOTIF_KEY_SENDER_BE_MKK_M048 = "i.	Gönderen kullanıcı MKK olmalıdır. Hata kodu = “M048”";
	private static final String ERR_NOTIF_KEY_ADDITIONAL_DEFINITION = "Dönüşüm yapılan ek tanımın halka açık kapalı kısmı 'kapalı', yeni ek tanım kodu açık ve ilgili ISIN için dönüşüm tarihi, hak kullanım işlem tarihinden büyük olmalıdır";
	private static final String ERR_NOTIF_KEY_PROC_REF_NUM_BE_DEFINED = "Dönüşüm referans numarası tanımlı olmalıdır";
	private static final String ERR_NOTIF_KEY_BALANCE_NOT_EMPTY = " Bakiye olmalıdır";
	private static final String ERR_NOTIF_KEY_BALANCE_BE_ENOUGH = " Yeterli bakiye olmalıdır";
	private static final String ERR_NOTIF_KEY_ERROR_FREE = "HATASIZ";
	private static final String ERR_NOTIF_KEY_PROC_REF_NUM_BE_GR = "Dönüşüm referans numarasının durum kodu GR olmalıdır";

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan Kıymet Dönüşümlerinin Bakım giriş bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Kıymet Dönüşümlerinin Bakımı giriş bilgilerini karşılayan metottan gelen ve Kıymet Dönüşümlerinin Bakımı giriş için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validatorNewBP14(SP spin) throws KSPException {
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_MIC)))
			throw new KSPException(ErrorConstants.H002_errorCode, "MIC bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_OLD_ISIN)))
			throw new KSPException(ErrorConstants.H076_errorCode, "Eski ISIN bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_TRANS_DATE)))
			throw new KSPException(ErrorConstants.T010_errorCode, "Dönüşüm tarihi bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ISIN)))
			throw new KSPException(ErrorConstants.H077_errorCode, "Yeni ISIN bilgisi dolu olmalıdır");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan Kıymet Dönüşümlerinin Bakımı giriş bilgilerinin doğruluğunu kontrol ederek veritabanına kaydetme
	 * işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Kıymet Dönüşümlerinin Bakım giriş bilgilerini karşılayan metottan gelen ve Kıymet Dönüşümlerinin Bakım giriş için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP14_NEW, validatorMethod = "validatorNewBP14")
	public SP processOrderNewBP14(SP spin) throws KSPException {
		
		try {
			BigDecimal orderNo = new BigDecimal(spin.getAsString(PARAM_KEY_ORDER_NO));
			String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			AddDefCodeTrans addDefCodeTrans = new AddDefCodeTrans();
			String mic = spin.get(PARAM_KEY_MIC).toString();
			String oldISIN = spin.get(PARAM_KEY_OLD_ISIN).toString();
			String oldAddDefCode = spin.get(PARAM_KEY_OLD_ADD_DEF).toString();
			String mbrCode = spin.get(PARAM_KEY_MBR_ID).toString();
			String invAccNo = spin.get(PARAM_KEY_INV_ACC_NO).toString();
			String invSubAccNo = spin.get(PARAM_KEY_INV_SUB_ACC_NO).toString();
			BigDecimal amount = null;
			if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_AMOUNT))) {
				amount = new BigDecimal(spin.get(PARAM_KEY_AMOUNT).toString());
			}
			String newISIN = spin.get(PARAM_KEY_ISIN).toString();
			String newAddDefCode = spin.getAsString(PARAM_KEY_ADD_DEF);
			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String messageType = spin.getAsString(PARAM_KEY_TYPE);
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);
			String senderMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String userType = spin.getAsString(PARAM_KEY_SENDER_TYPE);// Kullanıcı tipi
			String plListOid = spin.existsKey(PARAM_KEY_PL_LIST_OID) ? spin.getAsString(PARAM_KEY_PL_LIST_OID) : "";

			MKKDateTime transDate = new MKKDateTime(spin.getAsString(PARAM_KEY_TRANS_DATE));
			if (MKKDateTimeUtil.isBeforeDate(transDate, new MKKDateTime(true))) {
				throw new KSPException(ErrorConstants.T065_errorCode, ERR_NOTIF_KEY_PROC_DATE_BE_UP_TO_DATE);
			}
			UnknownShareUtil.hasPrivilege(userCode, senderMember, messageType, messagePurpose);

			if (!senderMember.equals(KSPConstants.MKK_CODE))
				throw new KSPException(ErrorConstants.M048_errorCode, ERR_NOTIF_KEY_SENDER_BE_MKK_M048);

			UnknownShareUtil.validateISIN(oldISIN, mic, userType, messageType, messagePurpose);

			UnknownShareUtil.validateISIN(newISIN, mic, userType, messageType, messagePurpose);

			if (StringUtils.isNotBlank(mbrCode)) {
				UnknownShareUtil.validateMember(mbrCode, mic, userType, messageType, messagePurpose, KSPConstants.RECEIVER);
				if (StringUtils.isNotBlank(oldAddDefCode)) 
					UnknownShareUtil.validateAddDef(oldAddDefCode, userType, messageType, messagePurpose, KSPConstants.SENDER, mbrCode);
				
				if (StringUtils.isNotBlank(newAddDefCode)) 
					UnknownShareUtil.validateAddDef(newAddDefCode, userType, messageType, messagePurpose, KSPConstants.RECEIVER, mbrCode);
				
			}
			if (StringUtils.isNotBlank(invAccNo) && StringUtils.isNotBlank(mbrCode)) 
				UnknownShareUtil.validateAccount(mbrCode, invAccNo, userType, messageType, messagePurpose, KSPConstants.RECEIVER, mic);
			
			if (StringUtils.isNotBlank(invSubAccNo) && UnknownShareUtil.getSubAccountFromCode(invSubAccNo).isEmpty()) 
				throw new KSPException(ErrorConstants.Y007_errorCode, "Alt Hesap tanımlı değildir", new String[] { invSubAccNo });
						
			String oldIsinMicOid = UnknownShareUtil.getSecurityByIsinMic(oldISIN, mic).getAsString(PARAM_KEY_ISIN_MIC_OID);
			String isinMicOid = UnknownShareUtil.getSecurityByIsinMic(newISIN, mic).getAsString(PARAM_KEY_ISIN_MIC_OID);
			String oldAddDefOid = "";
			if (!oldAddDefCode.equals("")) {
				oldAddDefOid = UnknownShareUtil.getSecAddDefById(oldAddDefCode).getAsString(PARAM_KEY_ADD_DEF_OID);
			}
		
			String invSubAccOid = "";
			if (!invSubAccNo.equals("")) 
				invSubAccOid = UnknownShareUtil.getSubAccountFromCode(invSubAccNo).getAsString("subAccOid");
			
			
			String invAccOid = "";
			if (StringUtils.isNotBlank(invAccNo)) {
				if (StringUtils.isNotBlank(mbrCode))
					invAccOid = UnknownShareUtil.getAccountById(mbrCode, invAccNo).getAsString(PARAM_KEY_ACC_OID);
				else
					throw new KSPException(ErrorConstants.TM410_errorCode, " 1.	Üye kodu dolu olmalıdır. ");
			}
			else {
				invAccOid = invAccNo;
			}

			SP secTransSP = UnknownShareUtil.getExemptSecTransByIsinMicOid(UnknownShareUtil.getIsinMicOidFromIsin(newISIN, mic));
			if (secTransSP.existsKey(PARAM_KEY_ISIN_MIC_OID) && secTransSP.existsKey(PARAM_KEY_ERROR_DESC) && secTransSP.existsKey(PARAM_KEY_END_DATE)) {
				String errorDesc = secTransSP.getAsString(PARAM_KEY_ERROR_DESC);
				MKKDateTime endDate = new MKKDateTime(secTransSP.getAsString(PARAM_KEY_END_DATE));
				MKKDateTime dateNow = new MKKDateTime(true);
				if (MKKDateTimeUtil.isAfterDate(endDate, dateNow)) {
					boolean found = false;
					SP invSP = UnknownShareUtil.getInvByAccOid(invAccOid);
					for (int p = 0; p < invSP.getSize(PARAM_KEY_LIST); p++) {
						SP exInvSP = UnknownShareUtil.getExemptInv(UnknownShareUtil.getIsinMicOidFromIsin(newISIN, mic), new MKKDateTime(true).toDateString(),
						        invSP.getAsString(PARAM_KEY_LIST, p, PARAM_KEY_INV_OID));
						if (!exInvSP.isEmpty()) {
							for (int i = 0; i < exInvSP.getSize(PARAM_KEY_LIST); i++) {
								BigDecimal remainder = exInvSP.get(PARAM_KEY_LIST, i, PARAM_KEY_REMAINDER).toBigDecimal();
								if (remainder.compareTo(amount) >= 0) {
									found = true;
									break;
								}
							}
						}
					}
					if (!found && !spin.getAsString(PARAM_KEY_INST_CODE).equals(UnknownShareConstants.INST_MAKBC_MAKBG))
						throw new KSPException(ErrorConstants.TM626_errorCode, errorDesc);
				}
			}

			String mbrOid = "";
			if (StringUtils.isNotBlank(mbrCode)) {
				mbrOid = UnknownShareUtil.getMemberById(mbrCode, KSPConstants.RECEIVER).getAsString(PARAM_KEY_MBR_OID);
			}

			if (amount != null && StringUtils.isNotBlank(oldAddDefOid) && StringUtils.isNotBlank(invAccOid) && StringUtils.isNotBlank(invSubAccOid)
			        && StringUtils.isNotBlank(plListOid)) {
				if (KSPConstants.REHIN_ALINAN_KIYMETLER.equals(invSubAccNo) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(invSubAccNo)) {
					SP plBanlanceSP = new SP()
					        .setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST)
					        .put(PARAM_KEY_ACCOUNT_OID, invAccOid)
					        .put(PARAM_KEY_TYPE, KSPConstants.RECEIVER)
					        .put(PARAM_KEY_ADD_DEF_OID, oldAddDefOid)
					        .put(PARAM_KEY_ISIN_MIC_OID, oldIsinMicOid);
					plBanlanceSP = ServiceExecuter.execute(plBanlanceSP);

					if (!plBanlanceSP.isEmpty()) {
						BigDecimal plBalance = new BigDecimal(0);
						for (int i = 0; i < plBanlanceSP.getSize(PARAM_KEY_TABLE); i++) {
							if (plListOid.equals(plBanlanceSP.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_PL_LIST_OID)))
								plBalance = plBalance.add(new BigDecimal(plBanlanceSP.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_PL_BALANCE)));
						}
						if (amount.subtract(plBalance).signum() > 0) 
							throw new KSPException(ErrorConstants.B020_errorCode, "Rehin teminat bakiyesi yeterli olmalıdır");
						
						if (amount.signum() <= 0) 
							throw new KSPException(ErrorConstants.TM369_errorCode, "Rehin detayına ait girilen adet sıfırdan büyük olmalıdır");
						
					}
				}
				else {
					SP balanceSp = UnknownShareUtil.getBalance(oldAddDefOid, invAccOid, invSubAccOid, oldIsinMicOid, mbrOid);
					if (balanceSp.isEmpty()) {
						throw new KSPException(ErrorConstants.B032_errorCode, ERR_NOTIF_KEY_BALANCE_NOT_EMPTY);
					}
					else if (amount.subtract(new BigDecimal(balanceSp.getAsString(PARAM_KEY_BALANCE))).signum() > 0) {
						throw new KSPException(ErrorConstants.B032_errorCode, ERR_NOTIF_KEY_BALANCE_BE_ENOUGH);
					}
				}
			}

			SP nadDefSP = new SP();
			SP oadDefSP = new SP();
			if (newAddDefCode != null && !newAddDefCode.equals("")) 
				nadDefSP = UnknownShareUtil.getSecAddDef(newAddDefCode);
			
			if (oldAddDefCode != null && !oldAddDefCode.equals("")) 
				oadDefSP = UnknownShareUtil.getSecAddDef(oldAddDefCode);
			
			
			boolean isOadDefSPOpenEqualN = oadDefSP.getAsStringNotFound(PARAM_KEY_IS_OPEN).equals("N");
			boolean isOadDefSPOpenEqualY = oadDefSP.getAsStringNotFound(PARAM_KEY_IS_OPEN).equals("Y");
			
			boolean isNadDefSPOpenEqualY = nadDefSP.getAsStringNotFound(PARAM_KEY_IS_OPEN).equals("Y");
			boolean isNadDefSPOpenEqualN = nadDefSP.getAsStringNotFound(PARAM_KEY_IS_OPEN).equals("N");

			if ((isOadDefSPOpenEqualN && isNadDefSPOpenEqualY) || (isOadDefSPOpenEqualY && isNadDefSPOpenEqualN)) {
				// (RU_EXIST == 1) ise vardır. (RU_EXIST == 0) ise yoktur.
				boolean isRuExist = UnknownShareUtil.isRuExistsAtDateForIsin(oldIsinMicOid, transDate).getAsString(PARAM_KEY_RU_EXIST).equals("1");
				boolean isRightUsingExceptionIsin = !UnknownShareUtil.isRightUsingExceptionIsin(oldIsinMicOid);

				if (isRuExist && isRightUsingExceptionIsin)
					throw new KSPException(ErrorConstants.T073_errorCode, ERR_NOTIF_KEY_ADDITIONAL_DEFINITION);

			}	
			
			String secAddDefOid = "";
			if (!newAddDefCode.equals("")) 
				secAddDefOid = UnknownShareUtil.getSecAddDefById(newAddDefCode).getAsString(PARAM_KEY_ADD_DEF_OID);
			
			UnknownShareUtil.getSecIsinById(newISIN).getAsString(PARAM_KEY_ISIN_OID);
			UnknownShareUtil.getSecurityByIsinMic(newISIN, mic).getAsString(PARAM_KEY_MIC_OID);
			UnknownShareUtil.getSecIsinById(oldISIN).getAsString(PARAM_KEY_ISIN_OID);
			addDefCodeTrans.setAddDefOid(secAddDefOid);
			addDefCodeTrans.setAmount(amount);
			addDefCodeTrans.setInvSubAccIdOid(invSubAccOid);
			addDefCodeTrans.setIsinMicOid(isinMicOid);
			addDefCodeTrans.setMbrIdOid(mbrOid);
			addDefCodeTrans.setOldAddDefOid(oldAddDefOid);
			addDefCodeTrans.setTransformDate(transDate.toString());
			addDefCodeTrans.setInvAccIdOid(invAccOid);
			addDefCodeTrans.setOldIsinMicOid(oldIsinMicOid);
			addDefCodeTrans.setMsgIdOid(msgOid);
			addDefCodeTrans.setMsgSeqNo(orderNo);
			addDefCodeTrans.setRefNo(new BigDecimal(UnknownShareUtil.getRefNo(SEQ_UNKNOWN_REF_NO)));
			addDefCodeTrans.setOpStat(KSPConstants.BP_ENTER);
			addDefCodeTrans.setTalimatKodu(spin.getAsString(PARAM_KEY_INST_CODE));
			if (KSPConstants.REHIN_ALINAN_KIYMETLER.equals(invSubAccNo) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(invSubAccNo))
				addDefCodeTrans.setPlListOid(plListOid);

			if (CacheUtil.getGeneralParamByKeyCode(PARAM_KEY_SEC_RU_ACTIVITY_FLAG, "N").getKeyValue().equals("Y")
			        && StringUtils.equals(spin.getAsString(PARAM_KEY_INST_CODE), UnknownShareConstants.INST_MAKBC_MAKBG)) {
				String swiftProcessRef = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.GET_SWIFT_PROCESS_REF))
				        .getAsString(PARAM_KEY_SWIFT_PROCESS_REF_NO);
				addDefCodeTrans.setSwiftProcessRef(swiftProcessRef);
				addDefCodeTrans.setSource(UnknownShareConstants.KAYNAK_EKRAN);
			}			

			Session session = HibernateUtil.getSession();
			session.saveOrUpdate(addDefCodeTrans);
			session.flush();
			
			processAddDefTransReceipt(spin, session, addDefCodeTrans);

			SP temp = new SP();
			temp.put(PARAM_KEY_ISIN_MIC_OID, oldIsinMicOid);
			temp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			SP tempRet = ServiceExecuter.execute(temp);
			spin.put(PARAM_KEY_OLD_ISIN_GROUP_CODE, tempRet.getAsString(PARAM_KEY_GROUP_CODE));

			temp.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			tempRet = ServiceExecuter.execute(temp);
			spin.put(PARAM_KEY_ISIN_GROUP_CODE, tempRet.getAsString(PARAM_KEY_GROUP_CODE));

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderNo), ErrorConstants._0000_errorCode, ERR_NOTIF_KEY_ERROR_FREE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay statüsü ile kaydedilecek olan Kıymet Dönüşümlerinin Bakım bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Kıymet Dönüşümlerinin Bakımı onay bilgilerini karşılayan metottan gelen ve Kıymet Dönüşümlerinin Bakımı onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validatorApproveBP14(SP spin) throws KSPException {

		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_MSG_NO)))
			throw new KSPException(ErrorConstants.M039_errorCode, "Mesaj numarası bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ORDER_NO)))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_REF_NO)))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay statüsü ile kaydedilecek olan Kıymet Dönüşümlerinin Bakımı onay bilgilerinin doğruluğunu kontrol ederek
	 * veritabanına kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Kıymet Dönüşümlerinin Bakım onay bilgilerini karşılayan metottan gelen ve Kıymet Dönüşümlerinin Bakım onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP14Y_APPROVE, validatorMethod = "validatorApproveBP14")
	public SP processOrderApprove_BP14(SP spin) throws KSPException {		

		try {
			String relatedMessage = spin.getAsString(PARAM_KEY_MSG_NO);
			BigDecimal orderNo = new BigDecimal(spin.getAsString(PARAM_KEY_ORDER_NO));
			String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			String refNo = spin.get(PARAM_KEY_REF_NO).toString();
			String plListOid = spin.existsKey(PARAM_KEY_PL_LIST_OID) ? spin.getAsString(PARAM_KEY_PL_LIST_OID) : "";
			UnknownShareUtil.getMessageById(relatedMessage).getAsString(PARAM_KEY_MESSAGE_OID);
			String senderMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);

			AddDefCodeTrans addDefTrans = UnknownShareUtil.getAddDefTransInformationByRefno(refNo);
			String talimatKodu = spin.existsKey(PARAM_KEY_TALIMAT_KODU) ? spin.getAsString(PARAM_KEY_TALIMAT_KODU) : "";

			if (!senderMember.equals(KSPConstants.MKK_CODE))
				throw new KSPException(ErrorConstants.M048_errorCode, ERR_NOTIF_KEY_SENDER_BE_MKK_M048);

			if (addDefTrans.getRefNo() == null) 
				throw new KSPException(ErrorConstants.TM155_errorCode, ERR_NOTIF_KEY_PROC_REF_NUM_BE_DEFINED);
			
			if (spin.existsKey(PARAM_KEY_VAR_KAP) && KSPConstants.BP_KAP.equals(spin.getAsString(PARAM_KEY_VAR_KAP))) {
				if (!addDefTrans.getOpStat().equals(KSPConstants.BP_KAP)) {
					throw new KSPException(ErrorConstants.TM756_errorCode, "Dönüşüm referans numarasının durum kodu KP-İlk Onay olmalıdır.");
				}
			}			
			else if (!addDefTrans.getOpStat().equals(KSPConstants.BP_ENTER)) {
				throw new KSPException(ErrorConstants.TM156_errorCode, ERR_NOTIF_KEY_PROC_REF_NUM_BE_GR);
			}

			SP secTransSP = UnknownShareUtil.getExemptSecTransByIsinMicOid(addDefTrans.getIsinMicOid());
			if (secTransSP.existsKey(PARAM_KEY_ISIN_MIC_OID) && secTransSP.existsKey(PARAM_KEY_ERROR_DESC) && secTransSP.existsKey(PARAM_KEY_END_DATE)) {
				String errorDesc = secTransSP.getAsString(PARAM_KEY_ERROR_DESC);
				MKKDateTime endDate = new MKKDateTime(secTransSP.getAsString(PARAM_KEY_END_DATE));
				MKKDateTime dateNow = new MKKDateTime(true);
				if (MKKDateTimeUtil.isAfterDate(endDate, dateNow)) {
					boolean found = false;
					SP invSP = UnknownShareUtil.getInvByAccOid(addDefTrans.getInvAccIdOid());
					for (int p = 0; p < invSP.getSize(PARAM_KEY_LIST); p++) {
						SP exInvSP = UnknownShareUtil.getExemptInv(addDefTrans.getIsinMicOid(), new MKKDateTime(true).toDateString(),
						        invSP.getAsString(PARAM_KEY_LIST, p, PARAM_KEY_INV_OID));
						if (!exInvSP.isEmpty()) {
							for (int i = 0; i < exInvSP.getSize(PARAM_KEY_LIST); i++) {
								BigDecimal remainder = exInvSP.get(PARAM_KEY_LIST, i, PARAM_KEY_REMAINDER).toBigDecimal();
								if (remainder.compareTo(addDefTrans.getAmount()) >= 0) {
									found = true;
									break;
								}
							}
						}
					}
					if (!found && !talimatKodu.equals(UnknownShareConstants.INST_MAKBC_MAKBG))
						throw new KSPException(ErrorConstants.TM626_errorCode, errorDesc);
				}
			}
			MKKDateTime transDate = new MKKDateTime(spin.getAsString(PARAM_KEY_TRANS_DATE));
			if (MKKDateTimeUtil.isBeforeDate(transDate, new MKKDateTime(true))) {
				throw new KSPException(ErrorConstants.T065_errorCode, ERR_NOTIF_KEY_PROC_DATE_BE_UP_TO_DATE);
			}

			String subAccIdOid = StringUtils.isNotEmpty(addDefTrans.getInvSubAccIdOid()) ? addDefTrans.getInvSubAccIdOid() : "";

			String subAccCode = "";
			if (StringUtils.isNotEmpty(subAccIdOid)) {
				SP spSubAcc = UnknownShareUtil.getSubAccountFromOid(subAccIdOid);
				subAccCode = spSubAcc.existsKey("subAccCode") ? spSubAcc.getAsString("subAccCode") : "";
			}

			String amountToConvert = null != addDefTrans.getAmount() ? addDefTrans.getAmount().toString() : "";
			String csdAccIdOid = StringUtils.isNotEmpty(addDefTrans.getInvAccIdOid()) ? addDefTrans.getInvAccIdOid() : "";
			String subAccOid = StringUtils.isNotEmpty(addDefTrans.getInvSubAccIdOid()) ? addDefTrans.getInvSubAccIdOid() : "";
			String mbrIdOid = StringUtils.isNotEmpty(addDefTrans.getMbrIdOid()) ? addDefTrans.getMbrIdOid() : "";
			String oldAddDefOid = StringUtils.isNotEmpty(addDefTrans.getOldAddDefOid()) ? addDefTrans.getOldAddDefOid() : "";
			String newAddDefOid = StringUtils.isNotEmpty(addDefTrans.getAddDefOid()) ? addDefTrans.getAddDefOid() : "";

			String oldIsinMicOid = addDefTrans.getOldIsinMicOid();
			SP spOldIsinMic = UnknownShareUtil.getIsinMicSP(oldIsinMicOid);

			String oldIsin = spOldIsinMic.existsKey(PARAM_KEY_ISIN) ? spOldIsinMic.getAsString(PARAM_KEY_ISIN) : "";
			String oldIsinDetClassCode = spOldIsinMic.existsKey(PARAM_KEY_DET_CLASS_CODE) ? spOldIsinMic.getAsString(PARAM_KEY_DET_CLASS_CODE) : "";
			String oldIsinGroupCode = spOldIsinMic.existsKey(PARAM_KEY_GROUP_CODE) ? spOldIsinMic.getAsString(PARAM_KEY_GROUP_CODE) : "";

			String newIsinMicOid = addDefTrans.getIsinMicOid();
			SP spNewIsinMic = UnknownShareUtil.getIsinMicSP(newIsinMicOid);

			String newIsin = spNewIsinMic.existsKey(PARAM_KEY_ISIN) ? spNewIsinMic.getAsString(PARAM_KEY_ISIN) : "";
			String newMic = spNewIsinMic.existsKey(PARAM_KEY_MIC) ? spNewIsinMic.getAsString(PARAM_KEY_MIC) : "";
			String newIsinDetClassCode = spNewIsinMic.existsKey(PARAM_KEY_DET_CLASS_CODE) ? spNewIsinMic.getAsString(PARAM_KEY_DET_CLASS_CODE) : "";
			String newIsinGroupCode = spNewIsinMic.existsKey(PARAM_KEY_GROUP_CODE) ? spNewIsinMic.getAsString(PARAM_KEY_GROUP_CODE) : "";

			String transformDate = addDefTrans.getTransformDate();

			if (StringUtils.isNotEmpty(amountToConvert) && StringUtils.isNotEmpty(csdAccIdOid) && StringUtils.isNotEmpty(subAccOid)
			        && StringUtils.isNotEmpty(mbrIdOid) && StringUtils.isNotEmpty(oldAddDefOid)) {

				if ((KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccCode))
				        && !plListOid.equals("")) {
					SP plBanlanceSP = new SP()
					        .setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST)
					        .put(PARAM_KEY_ACCOUNT_OID, csdAccIdOid)
					        .put(PARAM_KEY_TYPE, KSPConstants.RECEIVER)
					        .put(PARAM_KEY_ADD_DEF_OID, oldAddDefOid)
					        .put(PARAM_KEY_ISIN_MIC_OID, oldIsinMicOid);
					plBanlanceSP = ServiceExecuter.execute(plBanlanceSP);

					BigDecimal plBalance = new BigDecimal(0);
					if (!plBanlanceSP.isEmpty()) {
						for (int i = 0; i < plBanlanceSP.getSize(PARAM_KEY_TABLE); i++) {
							if (plListOid.equals(plBanlanceSP.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_PL_LIST_OID)))
								plBalance = plBalance.add(new BigDecimal(plBanlanceSP.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_PL_BALANCE)));
						}

						if (spin.existsKey(PARAM_KEY_VAR_KAP) && !KSPConstants.BP_KAP.equals(spin.getAsString(PARAM_KEY_VAR_KAP))
						        && (new BigDecimal(amountToConvert).subtract(plBalance).signum() > 0)) {
							throw new KSPException(ErrorConstants.B020_errorCode, "Rehin teminat bakiyesi yeterli olmalıdır");
						}
						if (new BigDecimal(amountToConvert).signum() <= 0) {
							throw new KSPException(ErrorConstants.TM369_errorCode, "Rehin detayına ait girilen adet sıfırdan büyük olmalıdır");
						}
					}
				}
				else if (StringUtils.isNotEmpty(amountToConvert)) {
					SP spBalance = UnknownShareUtil.getBalance(oldAddDefOid, csdAccIdOid, subAccOid, oldIsinMicOid, mbrIdOid);

					if (spin.existsKey(PARAM_KEY_VAR_KAP) && !KSPConstants.BP_KAP.equals(spin.getAsString(PARAM_KEY_VAR_KAP))) {
						if (spBalance.isEmpty()) {
							throw new KSPException(ErrorConstants.B032_errorCode, ERR_NOTIF_KEY_BALANCE_NOT_EMPTY);
						}
						else {
							BigDecimal balance = new BigDecimal(spBalance.getAsString(PARAM_KEY_BALANCE));

							if (new BigDecimal(amountToConvert).subtract(balance).signum() > 0)
								throw new KSPException(ErrorConstants.B032_errorCode, ERR_NOTIF_KEY_BALANCE_BE_ENOUGH);
						}
					}
				}
			}

			SP nadDefSP = new SP();
			SP oadDefSP = new SP();
			String oldAddDefOpenStatus = "";
			String newAddDefOpenStatus = "";
			String oldAddDefCode = "";
			String newAddDefCode = "";

			if (StringUtils.isNotEmpty(newAddDefOid)) {
				nadDefSP = UnknownShareUtil.getSecAddDefByOid(newAddDefOid);
				newAddDefOpenStatus = nadDefSP.getAsStringNotFound(PARAM_KEY_IS_OPEN);
				newAddDefCode = nadDefSP.getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE);
			}

			if (StringUtils.isNotEmpty(oldAddDefOid)) {
				oadDefSP = UnknownShareUtil.getSecAddDefByOid(oldAddDefOid);
				oldAddDefOpenStatus = oadDefSP.getAsStringNotFound(PARAM_KEY_IS_OPEN);
				oldAddDefCode = oadDefSP.getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE);
			}

			boolean isOadDefSPNotEmpty = !oadDefSP.isEmpty();
			boolean isOadOpenStatusEqualN = "N".equals(oldAddDefOpenStatus);
			boolean isOadStatusEqualY = "Y".equals(oldAddDefOpenStatus);

			boolean isNadOpenStatusEqualN = "N".equals(newAddDefOpenStatus);
			boolean isNadefOpenStatusEqualY = "Y".equals(newAddDefOpenStatus);
			boolean isNadDefSPNotEmpty = !nadDefSP.isEmpty();

			boolean isRuExist = UnknownShareUtil.isRuExistsAtDateForIsin(oldIsinMicOid, new MKKDateTime(transformDate)).getAsString(PARAM_KEY_RU_EXIST).equals("1");
			boolean isNotRightUsingExceptionIsin = !UnknownShareUtil.isRightUsingExceptionIsin(oldIsinMicOid);

			// (RU_EXIST == 1) ise vardır. (RU_EXIST == 0) ise yoktur.
			if (isRuExist && isNotRightUsingExceptionIsin &&
			        ((isOadDefSPNotEmpty && isNadDefSPNotEmpty && isOadOpenStatusEqualN && isNadefOpenStatusEqualY) || (isOadStatusEqualY && isNadOpenStatusEqualN))) {
				throw new KSPException(ErrorConstants.T073_errorCode, ERR_NOTIF_KEY_ADDITIONAL_DEFINITION);
			}

			if (addDefTrans.getAddDefOid() != null || addDefTrans.getOldAddDefOid() != null
			        || (addDefTrans.getAmount() != null && addDefTrans.getAmount().signum() > 0)
			        || addDefTrans.getInvAccIdOid() != null || addDefTrans.getInvSubAccIdOid() != null || addDefTrans.getMbrIdOid() != null) {
				spin.put(PARAM_KEY_PURPOSE, UnknownShareConstants.PURPOSE_APPROVE_BP14_DETAIL);
				SP spMsgFunction = UnknownShareUtil.getMessageFunctionSP(UnknownShareConstants.PURPOSE_APPROVE_BP14_DETAIL);
				spin.put(PARAM_KEY_MSG_FUNCTION_OID, spMsgFunction.getAsString(PARAM_KEY_MSG_FUNC_OID));
			}	
			
			EntityUtil.lockObjectWithNoWait(addDefTrans);

			if (addDefTrans.getAmount() == null || addDefTrans.getInvAccIdOid() == null || addDefTrans.getInvSubAccIdOid() == null
			        || addDefTrans.getMbrIdOid() == null || addDefTrans.getOldAddDefOid() == null || addDefTrans.getAddDefOid() == null) {
				addDefTrans.setAmount(addDefTrans.getAmount());
				addDefTrans.setInvAccIdOid(((addDefTrans.getInvAccIdOid() != null) ? addDefTrans.getInvAccIdOid() : ""));
				addDefTrans.setOldAddDefOid(((addDefTrans.getOldAddDefOid() != null) ? addDefTrans.getOldAddDefOid() : ""));
				addDefTrans.setAddDefOid(((addDefTrans.getAddDefOid() != null) ? addDefTrans.getAddDefOid() : ""));
				addDefTrans.setMbrIdOid(((addDefTrans.getMbrIdOid() != null) ? addDefTrans.getMbrIdOid() : ""));
				addDefTrans.setInvSubAccIdOid(((addDefTrans.getInvSubAccIdOid() != null) ? addDefTrans.getInvSubAccIdOid() : ""));
			}
			addDefTrans.setOpStat(KSPConstants.BP_APPROVE);

			if (!addDefTrans.getOpStat().equals(KSPConstants.BP_KAP)) {
				addDefTrans.setKapPubDate(new MKKDateTime().getDateTime()); // kap_giriş durumundaki
				// kaydın onaylandığı tarih
			}

			if (!spin.getAsString(PARAM_KEY_REG_FEE).equals(""))
				addDefTrans.setRegPrice(new BigDecimal(spin.getAsString(PARAM_KEY_REG_FEE)));
			addDefTrans.setTransformDate(transDate.toString());
			addDefTrans.setTalimatKodu(talimatKodu);
			addDefTrans.setDescription(spin.getAsString(PARAM_KEY_DESCRIPTION));
			Session session = HibernateUtil.getSession();
		
			session.saveOrUpdate(addDefTrans);
			session.flush();			
			
			processAddDefTransReceipt(spin, session, addDefTrans);

			SP spInv = UnknownShareUtil.getInvByAccOid(csdAccIdOid);

			/**
			 * İstisna yatırımcı tablosundaki remainder değeri azaltılır.
			 */
			if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_APPROVAL_DATE)) &&
			        (secTransSP.existsKey(PARAM_KEY_ISIN_MIC_OID) && secTransSP.existsKey(PARAM_KEY_ERROR_DESC) && secTransSP.existsKey(PARAM_KEY_END_DATE))) {
				MKKDateTime endDate = new MKKDateTime(secTransSP.getAsString(PARAM_KEY_END_DATE));
				MKKDateTime dateNow = new MKKDateTime(true);
				
				if (MKKDateTimeUtil.isAfterDate(endDate, dateNow)) {
					boolean found = false;
					for (int p = 0; p < spInv.getSize(PARAM_KEY_LIST) && !found; p++) {
						SP exInvSP = UnknownShareUtil.getExemptInv(addDefTrans.getIsinMicOid(), new MKKDateTime(true).toDateString(),
						        spInv.getAsString(PARAM_KEY_LIST, p, PARAM_KEY_INV_OID));
						if (!exInvSP.isEmpty()) {
							for (int i = 0; i < exInvSP.getSize(PARAM_KEY_LIST); i++) {
								BigDecimal remainder = exInvSP.get(PARAM_KEY_LIST, i, PARAM_KEY_REMAINDER).toBigDecimal();
								if (remainder.compareTo(addDefTrans.getAmount()) >= 0) {
									found = true;
									ExemptInvestor exInv = session.get(ExemptInvestor.class,
									        exInvSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_OBJID));
									exInv.setRemainder(exInv.getRemainder().subtract(addDefTrans.getAmount()));
									EntityUtil.saveOrUpdateEntity(exInv);
									break;
								}
							}
						}
					}
				}
			}
			if (oldIsinDetClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_HS)
					&& !(oldIsinGroupCode.equals("I") || oldIsinGroupCode.equals("R"))
					&& StringUtils.isNotEmpty(oldAddDefOpenStatus)
					&& "N".equals(oldAddDefOpenStatus)
					&& (oadDefSP.getAsString(PARAM_KEY_ADD_DEF_CODE).substring(1, 2).equals("N")
							|| oadDefSP.getAsString(PARAM_KEY_ADD_DEF_CODE).substring(1, 2).equals("H"))
			        && StringUtils.isNotEmpty(newAddDefOpenStatus) 
			        && "Y".equals(newAddDefOpenStatus)) {
				SP spNevi = UnknownShareUtil.isSecNomBearer(addDefTrans.getOldIsinMicOid());

				if ((spNevi.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_NOM_BEARER).substring(0, 1).equals("N")
				        && oadDefSP.getAsString(PARAM_KEY_ADD_DEF_CODE).substring(1, 2).equals("H"))
							|| (spNevi.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_NOM_BEARER).substring(0, 1).equals("H")
				                && oadDefSP.getAsString(PARAM_KEY_ADD_DEF_CODE).substring(1, 2).equals("N"))) {
					
					SP newNevi = new SP();
					newNevi.put(PARAM_KEY_ISIN_MIC_OID, oldIsinMicOid);
					newNevi.put(PARAM_KEY_NOM_BEARER, "K");
					newNevi.put(PARAM_KEY_MIX_DATE, transformDate);
					newNevi.put(PARAM_KEY_TRANSFORM_REF_NO, addDefTrans.getRefNo().toString());
					newNevi.put(PARAM_KEY_OP_STAT, "A");
					newNevi.put(PARAM_KEY_SEC_NOM_BEARER_STATE_OID, spNevi.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_OBJID));
					newNevi.setServiceName(MksServiceEnum.SECURITIES_UPDATE_SEC_NOM_BEARER_STATE);
					ServiceExecuter.executeInNewTx(newNevi);
				}
			}

			spin.put(PARAM_KEY_OLD_ISIN_GROUP_CODE, oldIsinGroupCode);
			spin.put(PARAM_KEY_OLD_ISIN, oldIsin);
			spin.put(PARAM_KEY_ISIN_GROUP_CODE, newIsinGroupCode);
			spin.put(PARAM_KEY_ISIN, newIsin);
			spin.put(PARAM_KEY_MIC, newMic);
			spin.put(PARAM_KEY_TRANSFORM_DATE, transformDate);

			spin.putAll(spInv);
			spin.put(PARAM_KEY_ISIN_DESC, spNewIsinMic.getAsStringNotFound(PARAM_KEY_ISIN_DESC));
			spin.put(PARAM_KEY_TSP, addDefTrans.getDebitConstraint());
			spin.put(PARAM_KEY_SALE_BLOCK, StringUtils.equals(addDefTrans.getDebitConstraint(), KSPConstants.EVET) ? "EVET" : "HAYIR");
			spin.put(PARAM_KEY_NOMINAL_AMOUNT, addDefTrans.getAmount());
			spin.put(PARAM_KEY_EXCH_CODE, spNewIsinMic.getAsStringNotFound(PARAM_KEY_EXCH_CODE));

			// Bildirim sistemi.
			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderNo), ErrorConstants._0000_errorCode, ERR_NOTIF_KEY_ERROR_FREE);

			if (spin.getAsString(PARAM_KEY_REALISE).equals("1")) {
				SP service = new SP();
				service.setServiceName(MksServiceEnum.BP16_UPDATE);
				service.put(PARAM_KEY_REF_NO, refNo);
				service.put(PARAM_KEY_TALIMAT_KODU, talimatKodu);
				ServiceExecuter.execute(service);
			}

			// ---------------------------------------------------
			// Eski ve yeni isinın kıymet sınıfı hisse senediyse
			// --------------------------------------------------------------------------
			// Eski isinin grup kodu E,Y,M değilse ve yeni isinın grup kodu
			// E,Y,M ise
			// --------------------------------------------------------------------------
			if (KSPConstants.SECURITY_CLASS_CODE_HS.equals(oldIsinDetClassCode) && KSPConstants.SECURITY_CLASS_CODE_HS.equals(newIsinDetClassCode) &&
			        (!(KSPConstants.TAKAS_GRUP_KODU_ESKI.equals(oldIsinGroupCode) || KSPConstants.TAKAS_GRUP_KODU_YENI.equals(oldIsinGroupCode)
			                || KSPConstants.TAKAS_GRUP_KODU_MAKBUZ.equals(oldIsinGroupCode)) &&
			                (KSPConstants.TAKAS_GRUP_KODU_ESKI.equals(newIsinGroupCode) || KSPConstants.TAKAS_GRUP_KODU_YENI.equals(newIsinGroupCode)
			                        || KSPConstants.TAKAS_GRUP_KODU_MAKBUZ.equals(newIsinGroupCode)))) {

				for (int i = 0; i < spInv.getSize(PARAM_KEY_LIST); i++) {
					String invOid = spInv.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_INV_OID);

					SP spHasInvBan = new SP();
					spHasInvBan.setServiceName(MksServiceEnum.EXCHANGEBAN_IS_INVESTOR_BANNED);
					spHasInvBan.put(PARAM_KEY_REGISTRY_NO_OID, invOid);
					SP spHasInvBanRet = ServiceExecuter.execute(spHasInvBan);
					boolean hasInvBan = spHasInvBanRet.existsKey(PARAM_KEY_EXIST) && spHasInvBanRet.getAsString(PARAM_KEY_EXIST).equals(PARAM_KEY_TRUE);

					if (hasInvBan) {
						SP spNotif = new SP();
						spNotif.put(PARAM_KEY_TRANS_DATE, transformDate);

						SP spMbr = UnknownShareUtil.getMemberByOid(mbrIdOid);
						String mbrId = spMbr.existsKey(PARAM_KEY_MBR_ID) ? spMbr.getAsString(PARAM_KEY_MBR_ID) : "";
						spNotif.put(PARAM_KEY_MBR_ID, mbrId);

						SP spAcc = UnknownShareUtil.getAccountByOid(csdAccIdOid);
						String accNo = spAcc.existsKey(PARAM_KEY_ACC_NO) ? spAcc.getAsString(PARAM_KEY_ACC_NO) : "";

						String regNo = spInv.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_REG_NO);
						String fName = spInv.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME);
						String lName = spInv.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_LAST_NAME);
						String title = spInv.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TITLE);

						spNotif.put(PARAM_KEY_REGISTRY_NO, regNo);
						spNotif.put(PARAM_KEY_FNAME_LNAME_TITLE, UnknownShareUtil.getFNameLNameTitle(fName, lName, title));
						spNotif.put(PARAM_KEY_ACC_NO, accNo);
						spNotif.put(PARAM_KEY_SUB_ACC_CODE, subAccCode);
						spNotif.put(PARAM_KEY_OLD_ISIN, oldIsin);
						spNotif.put(PARAM_KEY_NEW_ISIN, newIsin);
						spNotif.put(PARAM_KEY_OLD_ADD_DEF_CODE, oldAddDefCode);
						spNotif.put(PARAM_KEY_NEW_ADD_DEF_CODE, newAddDefCode);
						spNotif.put(PARAM_KEY_AMOUNT, amountToConvert);

						spNotif.put(PARAM_KEY_MSG_TYPE, KSPConstants.BILINMEYEN_PAYLAR);
						spNotif.put(PARAM_KEY_PURPOSE, UnknownShareConstants.PURPOSE_APPROVE_BP14_BANNED_INV_NOTIF);
						SP spMsgFunction = UnknownShareUtil.getMessageFunctionSP(UnknownShareConstants.PURPOSE_APPROVE_BP14_BANNED_INV_NOTIF);
						spNotif.put(PARAM_KEY_MSG_FUNCTION_OID, spMsgFunction.getAsString(PARAM_KEY_MSG_FUNC_OID));
						spNotif.put(PARAM_KEY_MESSAGE_OID, msgOid);
						spNotif.put(PARAM_KEY_SENDER_MEMBER, senderMember);

						MkkLogger.log(MkkLevel.INFO, "Bildirim yapilacak yasakli sicil: " + regNo);

						UnknownShareUtil.callNotificationInNewTx(spNotif, String.valueOf(orderNo), ErrorConstants._0000_errorCode, ERR_NOTIF_KEY_ERROR_FREE);
					}
				}
			}
			UnknownShareUtil.createSwiftNotif(addDefTrans, spin.getAsString(PARAM_KEY_TRANS_DATE));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}


	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına güncelleme statüsü ile kaydedilecek olan Kıymet Dönüşümlerinin Bakım güncelleme bilgilerinin varlığını/doluluğunu
	 * kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Kıymet Dönüşümlerinin Bakımı güncelleme bilgilerini karşılayan metottan gelen ve Kıymet Dönüşümlerinin Bakımı güncelleme için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validatorUpdateBP14(SP spin) throws KSPException {

		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_OLD_ISIN)))
			throw new KSPException(ErrorConstants.H076_errorCode, "Eski ISIN bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_TRANS_DATE)))
			throw new KSPException(ErrorConstants.T010_errorCode, "Dönüşüm tarihi bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ISIN)))
			throw new KSPException(ErrorConstants.H077_errorCode, "Yeni ISIN bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_MIC)))
			throw new KSPException(ErrorConstants.H002_errorCode, "MIC bilgisi dolu olmalıdır");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına güncelleme statüsü ile kaydedilecek olan Kıymet Dönüşümlerinin Bakımı güncelleme bilgilerinin doğruluğunu kontrol
	 * ederek veritabanına kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Kıymet Dönüşümlerinin Bakım güncelleme bilgilerini karşılayan metottan gelen ve Kıymet Dönüşümlerinin Bakım güncelleme için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP14_UPDATE, validatorMethod = "validatorUpdateBP14")
	public SP processOrderUpdateBP14(SP spin) throws KSPException {		
		try {
			BigDecimal orderNo = new BigDecimal(spin.getAsString(PARAM_KEY_ORDER_NO));
			String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			String msgId = UnknownShareUtil.getMessageByOid(msgOid).getAsString(PARAM_KEY_MESSAGE_ID);
			AddDefCodeTrans addDefCodeTrans = UnknownShareUtil.getAddDefTransInformation(msgId, orderNo);
			String mic = spin.get(PARAM_KEY_MIC).toString();
			String oldISIN = spin.get(PARAM_KEY_OLD_ISIN).toString();
			String oldAddDefCode = spin.get(PARAM_KEY_OLD_ADD_DEF).toString();
			String mbrCode = spin.get(PARAM_KEY_ISR_MBR_ID).toString();
			String invAccNo = spin.get(PARAM_KEY_INV_ACC_NO).toString();
			String invSubAccNo = spin.get(PARAM_KEY_INV_SUB_ACC_NO).toString();
			String senderMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String userType = spin.getAsString(PARAM_KEY_SENDER_TYPE);// Kullanıcı tipi
			BigDecimal amount = null;

			if (!senderMember.equals(KSPConstants.MKK_CODE))
				throw new KSPException(ErrorConstants.M048_errorCode, ERR_NOTIF_KEY_SENDER_BE_MKK_M048);

			if (!spin.getAsString(PARAM_KEY_AMOUNT).trim().equals(""))
				amount = new BigDecimal(spin.get(PARAM_KEY_AMOUNT).toString());
			
			String newISIN = spin.get(PARAM_KEY_ISIN).toString();
			String newAddDefCode = spin.get(PARAM_KEY_ADD_DEF).toString();
			MKKDateTime transDate = new MKKDateTime(spin.getAsString(PARAM_KEY_TRANS_DATE));
			if (MKKDateTimeUtil.isBeforeDate(transDate, new MKKDateTime(true))) {
				throw new KSPException(ErrorConstants.T065_errorCode, ERR_NOTIF_KEY_PROC_DATE_BE_UP_TO_DATE);
			}
			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String messageType = spin.getAsString(PARAM_KEY_TYPE);
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);
			UnknownShareUtil.hasPrivilege(userCode, senderMember, messageType, messagePurpose);
			if (addDefCodeTrans.getRefNo() == null) 
				throw new KSPException(ErrorConstants.M002_errorCode, ERR_NOTIF_KEY_PROC_REF_NUM_BE_DEFINED);
			
			if (!addDefCodeTrans.getOpStat().equals(KSPConstants.BP_ENTER)) 
				throw new KSPException(ErrorConstants.M002_errorCode, ERR_NOTIF_KEY_PROC_REF_NUM_BE_GR);
			
			UnknownShareUtil.validateISIN(oldISIN, mic, userType, messageType, messagePurpose);

			UnknownShareUtil.validateISIN(newISIN, mic, userType, messageType, messagePurpose);

			if (mbrCode != null && !mbrCode.equals("")) {
				UnknownShareUtil.validateMember(mbrCode, mic, userType, messageType, messagePurpose, KSPConstants.RECEIVER);
				if (!oldAddDefCode.equals("")) 
					UnknownShareUtil.validateAddDef(oldAddDefCode, userType, messageType, messagePurpose, KSPConstants.SENDER, mbrCode);
				
				if (!newAddDefCode.equals("")) 
					UnknownShareUtil.validateAddDef(newAddDefCode, userType, messageType, messagePurpose, KSPConstants.RECEIVER, mbrCode);
				
			}
			if (StringUtils.isNotEmpty(invAccNo) && StringUtils.isNotEmpty(mbrCode)) 
				UnknownShareUtil.validateAccount(mbrCode, invAccNo, userType, messageType, messagePurpose, KSPConstants.RECEIVER, mic);
			
			if (!invSubAccNo.equals("") && UnknownShareUtil.getSubAccountFromCode(invSubAccNo).isEmpty() ) 
				throw new KSPException(ErrorConstants.Y007_errorCode, "Alt Hesap tanımlı değildir", new String[] { invSubAccNo });
			
			String oldIsinMicOid = UnknownShareUtil.getSecurityByIsinMic(oldISIN, mic).getAsString(PARAM_KEY_ISIN_MIC_OID);
			String isinMicOid = UnknownShareUtil.getSecurityByIsinMic(newISIN, mic).getAsString(PARAM_KEY_ISIN_MIC_OID);
			String oldAddDefOid = "";
			if (!oldAddDefCode.equals("")) 
				oldAddDefOid = UnknownShareUtil.getSecAddDefById(oldAddDefCode).getAsString(PARAM_KEY_ADD_DEF_OID);
			
			String invSubAccOid = "";
			if (!invSubAccNo.equals("")) 
				invSubAccOid = UnknownShareUtil.getSubAccountFromCode(invSubAccNo).getAsString("subAccOid");
			
			String invAccOid = "";
			if (StringUtils.isNotEmpty(invAccNo) && StringUtils.isNotEmpty(mbrCode)) {
				invAccOid = UnknownShareUtil.getAccountById(mbrCode, invAccNo).getAsString(PARAM_KEY_ACC_OID);
			}
			else {
				invAccOid = invAccNo;
			}

			String mbrOid = "";
			if (!mbrCode.equals("")) 
				mbrOid = UnknownShareUtil.getMemberById(mbrCode, KSPConstants.RECEIVER).getAsString(PARAM_KEY_MBR_OID);
			

			if (amount != null && !amount.toString().equals("")) {
				if (UnknownShareUtil.getBalance(oldAddDefOid, invAccOid, invSubAccOid, oldIsinMicOid, mbrOid).isEmpty()) {
					throw new KSPException(ErrorConstants.B032_errorCode, ERR_NOTIF_KEY_BALANCE_NOT_EMPTY);
				}
				else if (amount
				        .subtract(new BigDecimal(
				                UnknownShareUtil.getBalance(oldAddDefOid, invAccOid, invSubAccOid, oldIsinMicOid, mbrOid).getAsString(PARAM_KEY_BALANCE)))
				        .signum() > 0) {
					throw new KSPException(ErrorConstants.B032_errorCode, ERR_NOTIF_KEY_BALANCE_BE_ENOUGH);
				}
			}
			SP nadDefSP = new SP();
			SP oadDefSP = new SP();
			if (newAddDefCode != null && !newAddDefCode.equals("")) 
				nadDefSP = UnknownShareUtil.getSecAddDef(newAddDefCode);
			
			if (oldAddDefCode != null && !oldAddDefCode.equals("")) 
				oadDefSP = UnknownShareUtil.getSecAddDef(oldAddDefCode);
			

			boolean isOadDefSPNotEmpty = !oadDefSP.isEmpty();
			boolean isOadDefSpExistKeyOpen = oadDefSP.existsKey(PARAM_KEY_IS_OPEN);
			boolean isOadDefSPOpenEqualN = oadDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N");
			boolean isOadDefSPOpenEqualY = oadDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("Y");

			boolean isNadDefSPNotEmpty = !nadDefSP.isEmpty();
			boolean isNadDefSPExistKeyOpen = nadDefSP.existsKey(PARAM_KEY_IS_OPEN);
			boolean isNadDefSPOpenEqualY = nadDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("Y");
			boolean isNadDefSPOpenEqualN = nadDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N");

			boolean isRuExist = UnknownShareUtil.isRuExistsAtDateForIsin(addDefCodeTrans.getOldIsinMicOid(), new MKKDateTime(addDefCodeTrans.getTransformDate())).getAsString(PARAM_KEY_RU_EXIST).equals("1");
			boolean isNotRightUsingExceptionIsin = !UnknownShareUtil.isRightUsingExceptionIsin(addDefCodeTrans.getOldIsinMicOid());

			// (RU_EXIST == 1) ise vardır. (RU_EXIST == 0) ise yoktur.
			if (isOadDefSPNotEmpty && isOadDefSpExistKeyOpen && isNadDefSPNotEmpty && isNadDefSPExistKeyOpen && isRuExist && isNotRightUsingExceptionIsin &&
			        ((isOadDefSPOpenEqualN && isNadDefSPOpenEqualY) || (isOadDefSPOpenEqualY && isNadDefSPOpenEqualN))) {
				throw new KSPException(ErrorConstants.T073_errorCode, ERR_NOTIF_KEY_ADDITIONAL_DEFINITION);
			}

			String secAddDefOid = "";
			if (!newAddDefCode.equals("")) {
				secAddDefOid = UnknownShareUtil.getSecAddDefById(newAddDefCode).getAsString(PARAM_KEY_ADD_DEF_OID);
			}
			UnknownShareUtil.getSecIsinById(newISIN).getAsString(PARAM_KEY_ISIN_OID);
			UnknownShareUtil.getSecurityByIsinMic(newISIN, mic).getAsString(PARAM_KEY_MIC_OID);			
			
			EntityUtil.lockObjectWithNoWait(addDefCodeTrans);
			
			addDefCodeTrans.setAddDefOid(secAddDefOid);
			addDefCodeTrans.setAmount(amount);
			addDefCodeTrans.setInvSubAccIdOid(invSubAccOid);
			addDefCodeTrans.setIsinMicOid(isinMicOid);
			addDefCodeTrans.setMbrIdOid(mbrOid);
			addDefCodeTrans.setInvAccIdOid(invAccOid);
			addDefCodeTrans.setOldAddDefOid(oldAddDefOid);
			addDefCodeTrans.setTransformDate(transDate.toString());
			addDefCodeTrans.setTalimatKodu(spin.getAsString(PARAM_KEY_INST_CODE));
			addDefCodeTrans.setDescription(spin.getAsString(PARAM_KEY_DESCRIPTION));
			
			Session session = HibernateUtil.getSession();
			
			session.saveOrUpdate(addDefCodeTrans);
			session.flush();
			
			processAddDefTransReceipt(spin, session, addDefCodeTrans);

			SP spOldIsinMic = UnknownShareUtil.getIsinMicSP(oldIsinMicOid);
			String oldIsinGroupCode = spOldIsinMic.existsKey(PARAM_KEY_GROUP_CODE) ? spOldIsinMic.getAsString(PARAM_KEY_GROUP_CODE) : "";

			SP spNewIsinMic = UnknownShareUtil.getIsinMicSP(isinMicOid);
			String newIsinGroupCode = spNewIsinMic.existsKey(PARAM_KEY_GROUP_CODE) ? spNewIsinMic.getAsString(PARAM_KEY_GROUP_CODE) : "";

			spin.put(PARAM_KEY_OLD_ISIN_GROUP_CODE, oldIsinGroupCode);
			spin.put(PARAM_KEY_ISIN_GROUP_CODE, newIsinGroupCode);

			// Bildirim sistemi.
			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderNo), ErrorConstants._0000_errorCode, ERR_NOTIF_KEY_ERROR_FREE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına ipta statüsü ile kaydedilecek olan Kıymet Dönüşümlerinin Bakım iptal bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Kıymet Dönüşümlerinin Bakımı iptal bilgilerini karşılayan metottan gelen ve Kıymet Dönüşümlerinin Bakımı iptal için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validatorCancelBP14(SP spin) throws KSPException {

		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_REF_NO)))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_MSG_NO)))
			throw new KSPException(ErrorConstants.M039_errorCode, "Mesaj numarası bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ORDER_NO)))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır");
	}

	@MksService(serviceName = MksServiceEnum.BP14YONAY_UPDATE)
	public SP processOrderUpdateBP14Onay(SP spin) throws KSPException {
		
		try {

			String relatedMessage = spin.getAsString(PARAM_KEY_MSG_NO);
			BigDecimal orderNo = new BigDecimal(spin.getAsString(PARAM_KEY_ORDER_NO));
			AddDefCodeTrans addTrans = UnknownShareUtil.getAddDefTransInformation(relatedMessage, orderNo);
			String talimatKodu = addTrans.getTalimatKodu() == null ? "" : addTrans.getTalimatKodu();

			BigDecimal regFee = null;

			if (!spin.getAsString(PARAM_KEY_REG_FEE).trim().equals("")) 
				regFee = new BigDecimal(spin.get(PARAM_KEY_REG_FEE).toString());
			
			
			EntityUtil.lockObjectWithNoWait(addTrans);

			if (spin.existsKey(PARAM_KEY_VAR_KAP) && KSPConstants.BP_KAP.equals(spin.getAsString(PARAM_KEY_VAR_KAP))) {
				if (!spin.getAsString(PARAM_KEY_SENDER_MEMBER).equals(KSPConstants.MKK_CODE))
					throw new KSPException(ErrorConstants.M048_errorCode, ERR_NOTIF_KEY_SENDER_BE_MKK_M048);

				if (!addTrans.getOpStat().equals(KSPConstants.BP_ENTER))
					throw new KSPException(ErrorConstants.TM156_errorCode, ERR_NOTIF_KEY_PROC_REF_NUM_BE_GR);

				MKKDateTime transDate = new MKKDateTime(spin.getAsString(PARAM_KEY_TRANS_DATE));
				addTrans.setTransformDate(transDate.toString());
				addTrans.setOpStat(KSPConstants.BP_KAP);
				addTrans.setRegPrice(regFee);
			}
			else {

				if (addTrans.getOpStat().equals(KSPConstants.BP_APPROVE)) {

					UnknownShareUtil.createSwiftNotif(addTrans, spin.getAsString(PARAM_KEY_TRANS_DATE));

					MKKDateTime transDate = new MKKDateTime(spin.getAsString(PARAM_KEY_TRANS_DATE));
					if (MKKDateTimeUtil.isBeforeDate(transDate, new MKKDateTime(true))) {
						throw new KSPException(ErrorConstants.T065_errorCode, ERR_NOTIF_KEY_PROC_DATE_BE_UP_TO_DATE);
					}
					addTrans.setTransformDate(transDate.toString());
				}
				addTrans.setRegPrice(regFee);
			}

			SP secTransSP = UnknownShareUtil.getExemptSecTransByIsinMicOid(addTrans.getIsinMicOid());
			if (secTransSP.existsKey(PARAM_KEY_ISIN_MIC_OID) && secTransSP.existsKey(PARAM_KEY_ERROR_DESC) && secTransSP.existsKey(PARAM_KEY_END_DATE)) {
				String errorDesc = secTransSP.getAsString(PARAM_KEY_ERROR_DESC);
				MKKDateTime endDate = new MKKDateTime(secTransSP.getAsString(PARAM_KEY_END_DATE));
				MKKDateTime dateNow = new MKKDateTime(true);
				if (MKKDateTimeUtil.isAfterDate(endDate, dateNow)) {
					boolean found = false;
					SP invSP = UnknownShareUtil.getInvByAccOid(addTrans.getInvAccIdOid());
					for (int p = 0; p < invSP.getSize(PARAM_KEY_LIST); p++) {
						SP exInvSP = UnknownShareUtil.getExemptInv(addTrans.getIsinMicOid(), new MKKDateTime(true).toDateString(),
						        invSP.getAsString(PARAM_KEY_LIST, p, PARAM_KEY_INV_OID));
						if (!exInvSP.isEmpty()) {
							for (int i = 0; i < exInvSP.getSize(PARAM_KEY_LIST); i++) {
								BigDecimal remainder = exInvSP.get(PARAM_KEY_LIST, i, PARAM_KEY_REMAINDER).toBigDecimal();
								if (remainder.compareTo(addTrans.getAmount()) >= 0) {
									found = true;
									break;
								}
							}
						}
					}
					if (!found && !talimatKodu.equals(UnknownShareConstants.INST_MAKBC_MAKBG))
						throw new KSPException(ErrorConstants.TM626_errorCode, errorDesc);
				}
			}

			addTrans.setDescription(spin.getAsString(PARAM_KEY_DESCRIPTION));
			
			Session session = HibernateUtil.getSession();
			
			session.saveOrUpdate(addTrans);
			session.flush();
						
			processAddDefTransReceipt(spin, session, addTrans);

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderNo), ErrorConstants._0000_errorCode, ERR_NOTIF_KEY_ERROR_FREE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına iptal statüsü ile kaydedilecek olan Kıymet Dönüşümlerinin Bakımı iptal bilgilerinin doğruluğunu kontrol ederek
	 * veritabanına kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Kıymet Dönüşümlerinin Bakım iptal bilgilerini karşılayan metottan gelen ve Kıymet Dönüşümlerinin Bakım iptal için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP14Y_CANCEL, validatorMethod = "validatorCancelBP14")
	public SP processOrderCancelBP14(SP spin) throws KSPException {
		
		try {

			String relatedMessage = spin.getAsString(PARAM_KEY_MSG_NO);
			BigDecimal orderNo = new BigDecimal(spin.getAsString(PARAM_KEY_ORDER_NO));
			UnknownShareUtil.getMessageById(relatedMessage).getAsString(PARAM_KEY_MESSAGE_OID);
			AddDefCodeTrans addDefCodeTrans = UnknownShareUtil.getAddDefTransInformation(relatedMessage, orderNo);
			String senderMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);

			if (!senderMember.equals(KSPConstants.MKK_CODE))
				throw new KSPException(ErrorConstants.M048_errorCode, ERR_NOTIF_KEY_SENDER_BE_MKK_M048);

			if (addDefCodeTrans.getRefNo() == null) 
				throw new KSPException(ErrorConstants.TM155_errorCode, ERR_NOTIF_KEY_PROC_REF_NUM_BE_DEFINED);
			
			if (spin.existsKey(PARAM_KEY_VAR_KAP) && KSPConstants.BP_KAP.equals(spin.getAsString(PARAM_KEY_VAR_KAP))) {
				if (!addDefCodeTrans.getOpStat().equals(KSPConstants.BP_KAP)) 
					throw new KSPException(ErrorConstants.TM756_errorCode, "Dönüşüm referans numarasının durum kodu KP-İlk Onay olmalıdır.");
				
			}
			else if (!(addDefCodeTrans.getOpStat().equals(KSPConstants.BP_ENTER) || addDefCodeTrans.getOpStat().equals(KSPConstants.BP_APPROVE))) {
				throw new KSPException(ErrorConstants.TM156_errorCode, ERR_NOTIF_KEY_PROC_REF_NUM_BE_GR);
			}
			
			EntityUtil.lockObjectWithNoWait(addDefCodeTrans);
			
			if (addDefCodeTrans.getAmount() == null || addDefCodeTrans.getInvAccIdOid() == null || addDefCodeTrans.getInvSubAccIdOid() == null || addDefCodeTrans.getMbrIdOid() == null
			        || addDefCodeTrans.getOldAddDefOid() == null || addDefCodeTrans.getAddDefOid() == null) {
				addDefCodeTrans.setAmount(addDefCodeTrans.getAmount());
				addDefCodeTrans.setInvAccIdOid(((addDefCodeTrans.getInvAccIdOid() != null) ? addDefCodeTrans.getInvAccIdOid() : ""));
				addDefCodeTrans.setOldAddDefOid(((addDefCodeTrans.getOldAddDefOid() != null) ? addDefCodeTrans.getOldAddDefOid() : ""));
				addDefCodeTrans.setAddDefOid(((addDefCodeTrans.getAddDefOid() != null) ? addDefCodeTrans.getAddDefOid() : ""));
				addDefCodeTrans.setMbrIdOid(((addDefCodeTrans.getMbrIdOid() != null) ? addDefCodeTrans.getMbrIdOid() : ""));
				addDefCodeTrans.setInvSubAccIdOid(((addDefCodeTrans.getInvSubAccIdOid() != null) ? addDefCodeTrans.getInvSubAccIdOid() : ""));
			}
			
			addDefCodeTrans.setDescription(spin.getAsString(PARAM_KEY_DESCRIPTION));
			
			if (spin.existsKey(PARAM_KEY_VAR_KAP) && KSPConstants.BP_KAP.equals(spin.getAsString(PARAM_KEY_VAR_KAP)))
				addDefCodeTrans.setOpStat(KSPConstants.BP_ENTER);
			else {
				addDefCodeTrans.setOpStat(KSPConstants.BP_CANCEL);
				UnknownShareUtil.createSwiftNotif(addDefCodeTrans, spin.getAsString(PARAM_KEY_TRANS_DATE));
			}
			
			Session session = HibernateUtil.getSession();
			
			session.saveOrUpdate(addDefCodeTrans);
			session.flush();
			// Takas grup kodlarını döner.
			SP temp = new SP();
			temp.put(PARAM_KEY_ISIN_MIC_OID, addDefCodeTrans.getOldIsinMicOid());
			temp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			SP tempRet = ServiceExecuter.execute(temp);
			spin.put(PARAM_KEY_OLD_ISIN_GROUP_CODE, tempRet.getAsString(PARAM_KEY_GROUP_CODE));
			spin.put(PARAM_KEY_OLD_ISIN, tempRet.getAsString(PARAM_KEY_ISIN));

			temp.put(PARAM_KEY_ISIN_MIC_OID, addDefCodeTrans.getIsinMicOid());
			tempRet = ServiceExecuter.execute(temp);
			spin.put(PARAM_KEY_ISIN_GROUP_CODE, tempRet.getAsString(PARAM_KEY_GROUP_CODE));
			spin.put(PARAM_KEY_ISIN, tempRet.getAsString(PARAM_KEY_ISIN));
			spin.put(PARAM_KEY_MIC, tempRet.getAsString(PARAM_KEY_MIC));
			spin.put(PARAM_KEY_TRANSFORM_DATE, addDefCodeTrans.getTransformDate());

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderNo), ErrorConstants._0000_errorCode, ERR_NOTIF_KEY_ERROR_FREE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	private void processAddDefTransReceipt(SP spin, Session session, AddDefCodeTrans addDefTrans) throws KSPException {

		for (int i = 0; i < spin.getSize(PARAM_KEY_RTABLE); i++) {
			AddDefCodeTransReceipt addDefTransReceipt = null;
			if (spin.get(PARAM_KEY_RTABLE, i, "SELECT").toString().equals("1")) {
				// Ödeme Dekont Tarihi güncel tarihten büyük yada güncel tarihe eşit olmalıdır.
				String dateTime = spin.existsAndNotBlank(PARAM_KEY_RTABLE, i, PARAM_KEY_PAYMENT_RECEIPT_DATE) ? spin.getAsString(PARAM_KEY_RTABLE, i, PARAM_KEY_PAYMENT_RECEIPT_DATE) : "";
				MKKDateTime paymentReceiptDate = new MKKDateTime(dateTime);
				if (MKKDateTimeUtil.isAfterDate(paymentReceiptDate, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.T110_errorCode, "Ödeme Dekont Tarihi güncel tarihten küçük yada güncel tarihe eşit olmalıdır.");

				if (spin.existsAndNotBlank(PARAM_KEY_RTABLE, i, PARAM_KEY_ADCR_OID))
					addDefTransReceipt = session.get(AddDefCodeTransReceipt.class, spin.getAsString(PARAM_KEY_RTABLE, i, PARAM_KEY_ADCR_OID));
				else
					addDefTransReceipt = new AddDefCodeTransReceipt();

				addDefTransReceipt.setAddDefCodeOid(addDefTrans.getObjid());
				addDefTransReceipt.setEftQueryNo(spin.existsAndNotBlank(PARAM_KEY_RTABLE, i, PARAM_KEY_EFT_QUERY_NO) ? spin.getAsString(PARAM_KEY_RTABLE, i, PARAM_KEY_EFT_QUERY_NO) : "");
				addDefTransReceipt
				        .setPayingOrganization(spin.existsAndNotBlank(PARAM_KEY_RTABLE, i, PARAM_KEY_PAYING_ORGANIZATION) ? spin.getAsString(PARAM_KEY_RTABLE, i, PARAM_KEY_PAYING_ORGANIZATION) : "");
				addDefTransReceipt.setPaymentReceiptDate(paymentReceiptDate.toString());
				addDefTransReceipt
				        .setReceiptPrice(spin.existsAndNotBlank(PARAM_KEY_RTABLE, i, PARAM_KEY_RECEIPT_PRICE) ? new BigDecimal(spin.getAsString(PARAM_KEY_RTABLE, i, PARAM_KEY_RECEIPT_PRICE)) : null);
				EntityUtil.saveOrUpdateEntity(addDefTransReceipt);
			}
			else if (spin.existsAndNotBlank(PARAM_KEY_RTABLE, i, PARAM_KEY_ADCR_OID)) {
				addDefTransReceipt = session.get(AddDefCodeTransReceipt.class, spin.getAsString(PARAM_KEY_RTABLE, i, PARAM_KEY_ADCR_OID));
				addDefTransReceipt.setRecordStatus(KSPConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(addDefTransReceipt);
			}
		}
		session.flush();
	}

}