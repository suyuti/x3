package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERT_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEMATERIALIZATION_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DENOMINATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESTRUCTION_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZ_KUPUR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_SERI_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAMILINE_NAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_COMMITMENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_MBRS_REL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_OPEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPUR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_RELATION_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOMINEE_BEARER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_BAN_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUCHAN_KUPON_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RU_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERIES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERIES_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STR_SERI_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMETTU_KUPON_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.ksp.securities.orm.DenominationLogs;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.PhysicVirtueEntrance;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan "Fizikselden Kaydiye Geçiş" ekranının fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author vdogan
 * @ex-author buner
 */
@Component(name = MksComponent.UnknownShare)
public class BP12 {

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan Fizikselden Kaydiye Geçiş bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	
	 private static final String ERROR_CODE_H092 = "Bilgileri ileten AK veya TVS ise; AK veya TVS nin ve kıymetin ihraççısı olan üyenin taahhütnamesi mevcut olmalıdır.";
	 private static final String ERROR_CODE_H093 = "Bilgileri ileten ihraççı ise; kıymetin ihraççısı olan üyenin taahhütnamesi mevcut olmalıdır. ";
	 private static final String ERROR_CODE_H091 = "Bilgileri ileten AK veya TVS ise ve ek tanımın halka açık/kapalı kısmı “Kapalı” ise; AK veya TVS, ilgili kıymetin ihraççısı tarafından yetkilendirilmiş olmalıdır.";
	 
	public static void validator_NEW_BP12(SP spin) throws KSPException {
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_MBR_ID)))
			throw new KSPException(ErrorConstants.U061_errorCode, "İhraçcı üye kodu bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_MIC)))
			throw new KSPException(ErrorConstants.H002_errorCode, "MIC bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ISIN)))
			throw new KSPException(ErrorConstants.H073_errorCode, "ISIN bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ADD_DEF)))
			throw new KSPException(ErrorConstants.H074_errorCode, "Ek tanım bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_INV_ACC_NO)))
			throw new KSPException(ErrorConstants.Y003_errorCode, "Yatırımcı hesap numarası bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_STR_SERI_NO)))
			throw new KSPException(ErrorConstants.F065_errorCode, "Baslangic seri no bilgisi dolu olmalidir.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_END_SERI_NO)))
			throw new KSPException(ErrorConstants.F066_errorCode, "Bitis seri no bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_KUPUR)))
			throw new KSPException(ErrorConstants.F035_errorCode, "Kupur bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_TEMETTU_KUPON_NO)))
			throw new KSPException(ErrorConstants.F031_errorCode, "Temettu kupon no bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_RUCHAN_KUPON_NO)))
			throw new KSPException(ErrorConstants.F032_errorCode, "Ruchan kupon no bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_HAMILINE_NAMA)))
			throw new KSPException(ErrorConstants.F033_errorCode, "Hamiline/nama seceneklerinden biri secilmis olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_DOVIZ_KUPUR)))
			throw new KSPException(ErrorConstants.F054_errorCode, "TL/YTL seceneklerinden biri secilmis olmalıdır.");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan fizikselden kaydiye geçiş bilgilerinin doğruluğunu kontrol ederek veritabanına kaydetme işlemini
	 * gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş giriş bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP12_NEW, validatorMethod = "validator_NEW_BP12")
	public SP processOrder_NEW_BP12(SP spin) throws KSPException {
		Session session = null;
		BigDecimal orderNo = new BigDecimal(spin.getAsString(PARAM_KEY_ORDER_INDEX));
		String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);

		try {
			PhysicVirtueEntrance mfList = new PhysicVirtueEntrance();
			String mbrCode = spin.get(PARAM_KEY_MBR_ID).toString();
			String isin = spin.get(PARAM_KEY_ISIN).toString();
			String mic = spin.get(PARAM_KEY_MIC).toString();
			String addDefCode = spin.get(PARAM_KEY_ADD_DEF).toString();
			String invAccNo = spin.get(PARAM_KEY_INV_ACC_NO).toString();
			String order = spin.get("TERTIP").toString();
			String orderGroup = spin.get("TERTIP_GRUBU").toString();
			String share = spin.get(PARAM_KEY_KUPUR).toString();
			String kupurDoviz = spin.get(PARAM_KEY_DOVIZ_KUPUR).toString();
			String couponOrNomin = spin.get(PARAM_KEY_HAMILINE_NAMA).toString();
			String divCouponNo = spin.get(PARAM_KEY_TEMETTU_KUPON_NO).toString();
			String priCouponNo = spin.get(PARAM_KEY_RUCHAN_KUPON_NO).toString();
			String issuerMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String userType = spin.getAsString("SENDER_TYPE");// Kullanıcı tipi
			String messageType = spin.getAsString("TYPE");
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);

			BigDecimal amount = new BigDecimal((spin.get(PARAM_KEY_AMOUNT).toString().equals("")) ? "0" : spin.get(PARAM_KEY_AMOUNT).toString());

			BigDecimal kupur = new BigDecimal(share);
			BigDecimal strSeriNo = spin.get(PARAM_KEY_STR_SERI_NO).toBigDecimal();
			BigDecimal endSeriNo = spin.get(PARAM_KEY_END_SERI_NO).toBigDecimal();
			try {
				new BigDecimal(divCouponNo);
				new BigDecimal(priCouponNo);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.H104_errorCode, "Temettü Kupon No ve Rüçhan Kupon No bilgileri nümerik olmalıdır.");
			}

			UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);

			UnknownShareUtil.validateISIN(isin, mic, userType, messageType, messagePurpose);
			UnknownShareUtil.validateAddDef(addDefCode, userType, messageType, messagePurpose, KSPConstants.SENDER, issuerMember);
			UnknownShareUtil.validateMember(mbrCode, mic, userType, messageType, messagePurpose, KSPConstants.RECEIVER);

			/**
			 * ISIN genel parametredeki değerlerden biri olursa izin verilecek
			 */
			String gpDestructionSet = CacheUtil.getGeneralParamByKeyCode("SET_DESTRUCTION_STAT", "").getKeyValue();
			String allowedIsins = CacheUtil.getGeneralParamByKeyCode("BP12_ALLOWED_ISINS", "").getKeyValue();
			String [] allowIsins = allowedIsins.trim().split(",");
			if (gpDestructionSet.equals("Y") && !ArrayUtils.contains(allowIsins, isin))
				throw new KSPException(ErrorConstants.BP019_errorCode);

			SP secClassSp = new SP();
			secClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			secClassSp.put(PARAM_KEY_ISIN, isin);
			secClassSp = ServiceExecuter.execute(secClassSp);

			// İhraçcı Üye kodu, mesajı gönderen üye kodu ile aynı
			// olmalıdır.Hata Kodu= ”U018”
			if (!issuerMember.equals(mbrCode)) {
				throw new KSPException(ErrorConstants.U018_errorCode, "İhraçcı Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır.");
			}

			/********** TAHAHÜTNAME ve SERTİFİKA kontrolleri BASLA **********/
			SP issuerMemberSP = UnknownShareUtil.getMemberById(issuerMember, KSPConstants.RECEIVER);
			SP addDefSP = UnknownShareUtil.getSecAddDef(addDefCode);
			String isrMbrOid = UnknownShareUtil.getSecIsinById(isin).getAsString(PARAM_KEY_MBR_ID_OID);

			boolean ayniUye = false;
			if (secClassSp.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_FON)
			        && !issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.IHRACCI)) {
				if (issuerMemberSP.getAsString("MBR_OID").equals(isrMbrOid))
					ayniUye = true;

				SP mbrControl = new SP();
				mbrControl.put(PARAM_KEY_SDR_MBR_ID_OID, isrMbrOid);
				mbrControl.put(PARAM_KEY_RCV_MBR_ID_OID, issuerMemberSP.getAsString(PARAM_KEY_MBR_OID));
				mbrControl.put(PARAM_KEY_MBR_RELATION_TYPE_CODE, KSPConstants.MBR_REL_TYPE_HEPSI);
				mbrControl.setServiceName(MksServiceEnum.ACCOUNT_HAS_MBRS_RELATION);
				mbrControl = ServiceExecuter.execute(mbrControl);

				ayniUye = mbrControl.get(PARAM_KEY_HAS_MBRS_REL).toBoolean();
				if (!ayniUye) {
					mbrControl = new SP();
					mbrControl.put(PARAM_KEY_SDR_MBR_ID_OID, isrMbrOid);
					mbrControl.put(PARAM_KEY_RCV_MBR_ID_OID, issuerMemberSP.getAsString(PARAM_KEY_MBR_OID));
					mbrControl.put(PARAM_KEY_MBR_RELATION_TYPE_CODE, KSPConstants.MBR_REL_TYPE_FIZIKI_TESLIM);
					mbrControl.setServiceName(MksServiceEnum.ACCOUNT_HAS_MBRS_RELATION);
					mbrControl = ServiceExecuter.execute(mbrControl);

					ayniUye = mbrControl.get(PARAM_KEY_HAS_MBRS_REL).toBoolean();
					if (!ayniUye)
						throw new KSPException(ErrorConstants.H106_errorCode, "");
				}
			}

			String memberCode = issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE);

			if (issuerMemberSP.getAsString(PARAM_KEY_MBR_TYPE_CODE).equals(KSPConstants.TAKAS)
					|| issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.ARACI_KURULUS)) {
				/* AK veya TVS nin taahhütnamesi mevcut olmalıdır. */
				SP tempSP = new SP();
				tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSP.put(PARAM_KEY_MEMBER_ID, issuerMember);
				SP retSP = ServiceExecuter.execute(tempSP);

				if (retSP.getAsString(PARAM_KEY_HAS_COMMITMENT).equals("0"))
					throw new KSPException(ErrorConstants.H092_errorCode, ERROR_CODE_H092);

			}
			else if (issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.IHRACCI)) {
				/* İhraçcının taahhütnamesi mevcut olmalıdır. */
				SP tempSP = new SP();
				tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSP.put("OID", isrMbrOid);
				SP retSP = ServiceExecuter.execute(tempSP);

				if (retSP.getAsString(PARAM_KEY_HAS_COMMITMENT).equals("0"))
					throw new KSPException(ErrorConstants.H093_errorCode, ERROR_CODE_H093);
			}

			if ((issuerMemberSP.getAsString(PARAM_KEY_MBR_TYPE_CODE).equals(KSPConstants.TAKAS)
					|| issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.ARACI_KURULUS))
			        && addDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N")) {
				SP tempSP = new SP();
				tempSP.setServiceName(MksServiceEnum.ACCOUNT_IS_CERTIFIED_MEMBER);
				tempSP.put(PARAM_KEY_MBR_OID, isrMbrOid);
				tempSP.put(PARAM_KEY_CERT_MBR_ID, issuerMember);
				SP retSP = ServiceExecuter.execute(tempSP);

				if (retSP.getAsString(PARAM_KEY_EXIST).equals("0"))
					throw new KSPException(ErrorConstants.H091_errorCode,  ERROR_CODE_H091);

				tempSP.clear();

				/* İhraçcı üyenin taahhütnamesi mevcut olmalıdır. */
				tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSP.put("OID", isrMbrOid);
				retSP = ServiceExecuter.execute(tempSP);

				if (retSP.getAsString(PARAM_KEY_HAS_COMMITMENT).equals("0"))
					throw new KSPException(ErrorConstants.H094_errorCode, ERROR_CODE_H092);
			}

			String toAccOid = UnknownShareUtil.validateAccount(mbrCode, invAccNo, userType, messageType, messagePurpose, KSPConstants.RECEIVER, mic).getAsString(PARAM_KEY_ACC_OID);

			/* Yatırımcı Hesap sınıfı kontrolü */
			SP account = UnknownShareUtil.getAccountByOid(toAccOid);
			String accClass = account.getAsString("ACC_CLASS");

			if (!accClass.equals("1") && !accClass.equals("2") && !accClass.equals("3") && !accClass.equals("4") && !accClass.equals("5")
					&& !accClass.equals("6") && !accClass.equals("10") && !accClass.equals("23")) {
				throw new KSPException(ErrorConstants.Y220_errorCode, "Yatırımcı hesap sınıfı 1,2,3,4,5,6,10 veya 23 olmalıdır.");
			}

			SP adDefSP = UnknownShareUtil.getSecAddDefById(addDefCode);
			String secAddDefOid = adDefSP.getAsString("ADD_DEF_OID");

			if (!invAccNo.equalsIgnoreCase("KAYDBOH")) {

				/* Yatırımcı hesabın sicil numarası olmalıdır. */
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
				temp.put(PARAM_KEY_ACC_OID, toAccOid);
				SP returnSP = ServiceExecuter.execute(temp);
				if (returnSP.isEmpty())
					throw new KSPException(ErrorConstants.Y058_errorCode, "Yatırımcı hesabının sicil numarası olmalıdır");

				if (memberCode.equals(KSPConstants.IHRACCI)
				        && !(adDefSP.existsKey(PARAM_KEY_IS_OPEN) && adDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N"))) {
					throw new KSPException(ErrorConstants.H100_errorCode, "Ek Tanim Halka Kapali olmalidir");
				}

			}

			String kupurDovizOid = UnknownShareUtil.getCurrenciesOidFromCode(kupurDoviz);
			SP denom = UnknownShareUtil.getDenomination(order, orderGroup, share, couponOrNomin, divCouponNo, priCouponNo, isin, addDefCode, kupurDovizOid, strSeriNo, endSeriNo);

			if (!denom.isEmpty() && denom.getSize("LIST") > 0) {
				for (int trn = 0; trn < denom.getSize("LIST"); trn++) {
					if (!denom.getAsString("LIST", trn, PARAM_KEY_DESTRUCTION_STAT).equals("N")) {
						throw new KSPException(ErrorConstants.H053_errorCode, "İmha Durumu : Hayır olmalıdır.");
					}
					if (denom.getAsString("LIST", trn, PARAM_KEY_DEMATERIALIZATION_STAT).equals("Y")) {
						throw new KSPException(ErrorConstants.H054_errorCode, "Kaydileşme Durumu: Hayır ya da Bilinmeyen olmalıdır.");
					}
					if (!denom.getAsString("LIST", trn, PARAM_KEY_PAYMENT_BAN_STAT).equals("N")) {
						throw new KSPException(ErrorConstants.H056_errorCode, "Oppose durumu: Normal(İptal/Uyarı olmamalıdır) olmalıdır.");
					}
				}
			}
			else {
				throw new KSPException(ErrorConstants.H051_errorCode, "Başlangıç ve bitiş aralıklarına uygun kayıt bulunamadı.");
			}

			if (amount.signum() <= 0) {
				throw new KSPException(ErrorConstants.TM369_errorCode, "Adet sıfırdan büyük olmalıdır.");
			}

			BigDecimal bigdecimalBir = new BigDecimal(1);
			BigDecimal intStrEndSeriNo = (endSeriNo.subtract(strSeriNo)).add(bigdecimalBir);

			// Adet, son seri no ile ilk seri no arasındaki fark + 1 kadar
			// olmalıdır. Hata kodu = “F063”
			if (amount.compareTo(intStrEndSeriNo) != 0)
				throw new KSPException(ErrorConstants.F063_errorCode, "Adet, son seri no ile ilk seri no arasındaki fark + 1 kadar olmalıdır");

			// YTL revision
			BigDecimal totalAmountReel = intStrEndSeriNo.multiply(kupur);
			if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL))
				totalAmountReel = totalAmountReel.divide(new BigDecimal(1000000), 4, BigDecimal.ROUND_UNNECESSARY);

			String invAccNoOid = UnknownShareUtil.getAccountById(mbrCode, invAccNo).getAsString(PARAM_KEY_ACC_OID);
			UnknownShareUtil.getSecIsinById(isin).getAsString(PARAM_KEY_ISIN_OID);
			String mbrOid = UnknownShareUtil.getMemberById(mbrCode, KSPConstants.RECEIVER).getAsString(PARAM_KEY_MBR_OID);
			String issuerMbrOid = UnknownShareUtil.getMemberById(issuerMember, KSPConstants.SENDER).getAsString(PARAM_KEY_MBR_OID);
			UnknownShareUtil.getSecurityByIsinMic(isin, mic).getAsString(PARAM_KEY_MIC_OID);
			String isinMicOid = UnknownShareUtil.getSecurityByIsinMic(isin, mic).getAsString(PARAM_KEY_ISIN_MIC_OID);
			String subAccOid = UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(QUERY_PARAM_SUB_ACC_OID);

			if (UnknownShareUtil.getMemberById(mbrCode, KSPConstants.RECEIVER).getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.IHRACCI)) {
				SP memberISIN = UnknownShareUtil.getSecIsinById(isin);
				if (!memberISIN.getAsString(PARAM_KEY_MBR_ID_OID).equals(mbrOid)) {
					throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu ihraçcı üye koduna ait olmalıdır");
				}
			}

			if ((adDefSP.existsKey(PARAM_KEY_IS_OPEN) && adDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N"))
			        && (UnknownShareUtil.isRuExistNotCancelled(isinMicOid).getAsString(PARAM_KEY_RU_EXIST).equals("1"))) {
				throw new KSPException(ErrorConstants.T081_errorCode, "Hak kullanım tarihi <= Güncel Tarih <= Hak kullanım işlem tarihi olmalıdır.");
			}

			UnknownShareUtil.isPhysicAmountConvenient(order, orderGroup, share, strSeriNo.toString(), endSeriNo.toString(), couponOrNomin, divCouponNo, priCouponNo, isinMicOid, secAddDefOid, mbrOid);
			mfList.setAddDefOid(secAddDefOid);

			mfList.setAmount(totalAmountReel);
			mfList.setDivCouponNo(divCouponNo);
			mfList.setEndSrNo(endSeriNo);
			mfList.setInvAccNoOid(invAccNoOid);
			mfList.setInvSubAccIdOid(subAccOid);
			mfList.setIsinMicOid(isinMicOid);
			mfList.setMbrIdOid(mbrOid);
			mfList.setOpStat(KSPConstants.BP_ENTER);
			mfList.setOrderGroup(orderGroup);
			mfList.setOrderName(order);
			mfList.setPriorCouponNo(priCouponNo);
			mfList.setShareName(kupur);
			mfList.setStartSrNo(strSeriNo);
			mfList.setMsgIdOid(msgOid);
			mfList.setMsgSeqNo(orderNo);
			mfList.setToBearerOrToName(couponOrNomin);
			BigDecimal refNo = new BigDecimal(spin.getAsString(PARAM_KEY_REF_NO));
			mfList.setRefNo(refNo);
			mfList.setCurrencyOid(UnknownShareUtil.getCurrenciesOidFromCode(kupurDoviz));
			mfList.setIssuerMbrOid(issuerMbrOid);
			mfList.setEntryDate(new MKKDateTime(true).toDateString());
			if (spin.existsKey(PARAM_KEY_FROM_CSV)) {
				String orderCount = spin.getAsString("ORDER_COUNT");
				mfList.setOrderCount(Long.parseLong(orderCount));
			}

			session = HibernateUtil.getSession();
			session.saveOrUpdate(mfList);
			session.flush();

			spin.put(UnknownShareConstants.REF_NO, mfList.getRefNo().toString());

			if (spin.existsKey(PARAM_KEY_FROM_CSV)) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo.toString(), csvRow, null);
			}
		}
		catch (KSPException e) {
			if (spin.existsKey(PARAM_KEY_FROM_CSV)) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo.toString(), csvRow, e);
				UnknownShareUtil.callNotificationInNewTx(spin, spin.getAsString(PARAM_KEY_ORDER_INDEX), e.getCode(), e.getMessage());
			}
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		} 
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay statüsü ile kaydedilecek olan Fizikselden Kaydiye Geçiş bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş onay bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validator_APPROVE_BP12(SP spin) throws KSPException {
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_REF_NO)))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(UnknownShareConstants.ORDER_INDEX)))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır.");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay statüsü ile kaydedilecek olan fizikselden kaydiye geçiş bilgilerinin doğruluğunu kontrol ederek veritabanına
	 * kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş onay bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP12_APPROVE, validatorMethod = "validator_APPROVE_BP12")
	public SP processOrder_APPROVE_BP12(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		int orderIndex = 0;
		try {

			BigDecimal refNo = new BigDecimal(spin.get(PARAM_KEY_REF_NO).toString());
			BigDecimal totalAmount = new BigDecimal(0);

			List<PhysicVirtueEntrance> list = UnknownShareUtil.getPhysicInformation(refNo);

			// Toplam tutar kontrolü
			totalAmountControl(list);

			PhysicVirtueEntrance mfList = (PhysicVirtueEntrance) list.get(0);

			String issuerMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);

			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String userType = spin.getAsString("SENDER_TYPE");// Kullanıcı tipi
			String messageType = spin.getAsString("TYPE");
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);

			long tevdiatOrderCount = mfList.getOrderCount();
			if (tevdiatOrderCount != 0)
				proceededQueuControl(tevdiatOrderCount, mfList.getMsgIdOid(), mfList.getMsgSeqNo());

			String isin = UnknownShareUtil.getIsinFromIsinMicOid(mfList.getIsinMicOid());
			String mic = UnknownShareUtil.getMicFromIsinMicOid(mfList.getIsinMicOid());
			String addDefCode = UnknownShareUtil.getAddDefCodeFromAddDefOid(mfList.getAddDefOid());
			String kupurDovizKodu = UnknownShareUtil.getCurrenciesCodeFromOid(mfList.getCurrencyOid());

			for (int i = 0; i < list.size(); i++) {

				orderIndex++;
				mfList = list.get(i);

				/* BP12 Yetki Kontrolü */
				UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);
				String isrMbrOid = UnknownShareUtil.getSecIsinById(isin).getAsString(PARAM_KEY_MBR_ID_OID);
				SP issuerMemberSP = UnknownShareUtil.getMemberById(issuerMember, KSPConstants.RECEIVER);
				SP addDefSP = UnknownShareUtil.getSecAddDef(addDefCode);

				String memberClass = issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE);

				// ISIN MIC kontrolü
				SP securitySP = new SP();
				securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
				securitySP.put("ISIN_MIC_OID", mfList.getIsinMicOid());
				securitySP.put(PARAM_KEY_USER_TYPE, userType);
				securitySP.put(PARAM_KEY_MSG_TYPE, messageType);
				securitySP.put(PARAM_KEY_MSG_FUNCTION, messagePurpose);
				ServiceExecuter.execute(securitySP);

				SP secClassSp = new SP();
				secClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				secClassSp.put(PARAM_KEY_ISIN, isin);
				secClassSp = ServiceExecuter.execute(secClassSp);

				if (secClassSp.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_FON)
				        && !memberClass.equals(KSPConstants.IHRACCI)) {
					
					SP mbrControl = new SP();
					mbrControl.put(PARAM_KEY_SDR_MBR_ID_OID, isrMbrOid);
					mbrControl.put(PARAM_KEY_RCV_MBR_ID_OID, issuerMemberSP.getAsString(PARAM_KEY_MBR_OID));
					mbrControl.put(PARAM_KEY_MBR_RELATION_TYPE_CODE, KSPConstants.MBR_REL_TYPE_HEPSI);
					mbrControl.setServiceName(MksServiceEnum.ACCOUNT_HAS_MBRS_RELATION);
					mbrControl = ServiceExecuter.execute(mbrControl);
					
					  
					boolean ayniUye = mbrControl.get(PARAM_KEY_HAS_MBRS_REL).toBoolean();
					if (!ayniUye) {
						mbrControl = new SP();
						mbrControl.put(PARAM_KEY_SDR_MBR_ID_OID, isrMbrOid);
						mbrControl.put(PARAM_KEY_RCV_MBR_ID_OID, issuerMemberSP.getAsString(PARAM_KEY_MBR_OID));
						mbrControl.put(PARAM_KEY_MBR_RELATION_TYPE_CODE, KSPConstants.MBR_REL_TYPE_FIZIKI_TESLIM);
						mbrControl.setServiceName(MksServiceEnum.ACCOUNT_HAS_MBRS_RELATION);
						mbrControl = ServiceExecuter.execute(mbrControl);
						ayniUye = mbrControl.get(PARAM_KEY_HAS_MBRS_REL).toBoolean();
						if (!ayniUye)
							throw new KSPException(ErrorConstants.H106_errorCode, "");
					}
				}

				// Ek Tanım kontrolü
				SP addDefCodeValidSP = new SP();
				addDefCodeValidSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
				addDefCodeValidSP.put("ADD_DEF_OID", mfList.getAddDefOid());
				addDefCodeValidSP.put(PARAM_KEY_USER_TYPE, userType);
				addDefCodeValidSP.put(PARAM_KEY_MSG_TYPE, messageType);
				addDefCodeValidSP.put(PARAM_KEY_MSG_FUNCTION, messagePurpose);
				addDefCodeValidSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
				addDefCodeValidSP.put(PARAM_KEY_MBR_ID, issuerMember);
				ServiceExecuter.execute(addDefCodeValidSP);

				// Hesap ve Üye kontrolü
				SP accountSP = new SP();
				accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				accountSP.put(PARAM_KEY_ACC_OID, mfList.getInvAccNoOid());
				accountSP.put(PARAM_KEY_USER_TYPE, userType);
				accountSP.put(PARAM_KEY_MSG_TYPE, messageType);
				accountSP.put(PARAM_KEY_MSG_FUNCTION, messagePurpose);
				accountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
				ServiceExecuter.execute(accountSP);

				if (issuerMemberSP.getAsString(PARAM_KEY_MBR_TYPE_CODE).equals(KSPConstants.TAKAS) || memberClass.equals(KSPConstants.ARACI_KURULUS)) {
					/* AK veya TVS nin taahhütnamesi mevcut olmalıdır. */
					SP tempSP = new SP();
					tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					tempSP.put(PARAM_KEY_MEMBER_ID, issuerMember);
					SP retSP = ServiceExecuter.execute(tempSP);

					if (retSP.getAsString(PARAM_KEY_HAS_COMMITMENT).equals("0"))
						throw new KSPException(ErrorConstants.H092_errorCode, " Ek tanım kodu halka kapalı olmalıdır. ");

				}
				else if (memberClass.equals(KSPConstants.IHRACCI)) {
					/* İhraçcının taahhütnamesi mevcut olmalıdır. */
					SP tempSP = new SP();
					tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					tempSP.put("OID", isrMbrOid);
					SP retSP = ServiceExecuter.execute(tempSP);

					if (retSP.getAsString(PARAM_KEY_HAS_COMMITMENT).equals("0"))
						throw new KSPException(ErrorConstants.H093_errorCode,
								ERROR_CODE_H093);

				}

				if ((issuerMemberSP.getAsString(PARAM_KEY_MBR_TYPE_CODE).equals(KSPConstants.TAKAS)
				        || issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.ARACI_KURULUS))
				        && (addDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N"))) {
					SP tempSP = new SP();
					tempSP.setServiceName(MksServiceEnum.ACCOUNT_IS_CERTIFIED_MEMBER);
					tempSP.put(PARAM_KEY_MBR_OID, isrMbrOid);
					tempSP.put(PARAM_KEY_CERT_MBR_ID, issuerMember);
					SP retSP = ServiceExecuter.execute(tempSP);

					if (retSP.getAsString(PARAM_KEY_EXIST).equals("0"))
						throw new KSPException(ErrorConstants.H091_errorCode,
						        ERROR_CODE_H091);

					tempSP.clear();

					/* İhraçcı üyenin taahhütnamesi mevcut olmalıdır. */
					tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					tempSP.put("OID", isrMbrOid);
					retSP = ServiceExecuter.execute(tempSP);

					if (retSP.getAsString(PARAM_KEY_HAS_COMMITMENT).equals("0"))
						throw new KSPException(ErrorConstants.H094_errorCode,
						        ERROR_CODE_H092);
				}

				String hesapNo = null;

				if (spin.existsKey(PARAM_KEY_INV_ACC_NO))
					hesapNo = spin.getAsString(PARAM_KEY_INV_ACC_NO);
				else {
					SP accSP = UnknownShareUtil.getAccountByOid(mfList.getInvAccNoOid());
					hesapNo = accSP.getAsString("ACC_NO");
				}

				if (!hesapNo.equals("KAYDBOH")) {
					/* Yatırımcı hesabın sicil numarası olmalıdır. */
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
					temp.put(PARAM_KEY_ACC_OID, mfList.getInvAccNoOid());
					SP returnSP = ServiceExecuter.execute(temp);
					if (returnSP.isEmpty())
						throw new KSPException(ErrorConstants.Y058_errorCode, "Yatırımcı hesabının sicil numarası olmalıdır");

					if (memberClass.equals(KSPConstants.IHRACCI) 
					        && (!(addDefSP.existsKey(PARAM_KEY_IS_OPEN) && addDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N")))) {
						throw new KSPException(ErrorConstants.H100_errorCode, "Ek tanim halka kapali olmalidir");
					}
				}

				SP denom = UnknownShareUtil.getDenomination((mfList.getOrderName() == null ? "" : mfList.getOrderName()),
						(mfList.getOrderGroup() == null ? "" : mfList.getOrderGroup()), mfList.getShareName().toString(),
						mfList.getToBearerOrToName(), mfList.getDivCouponNo(), mfList.getPriorCouponNo(), isin, addDefCode, mfList.getCurrencyOid(),
						mfList.getStartSrNo(), mfList.getEndSrNo());

				if (!denom.isEmpty() && denom.getSize("LIST") > 0) {
					for (int trn = 0; trn < denom.getSize("LIST"); trn++) {
						if (!denom.getAsString("LIST", trn, PARAM_KEY_DESTRUCTION_STAT).equals("N")) {
							throw new KSPException(ErrorConstants.H053_errorCode, "İmha Durumu : Hayır olmalıdır.");
						}
						if (denom.getAsString("LIST", trn, PARAM_KEY_DEMATERIALIZATION_STAT).equals("Y")) {
							throw new KSPException(ErrorConstants.H054_errorCode, "Kaydileşme Durumu: Hayır ya da Bilinmeyen olmalıdır.");
						}
						if (!denom.getAsString("LIST", trn, PARAM_KEY_PAYMENT_BAN_STAT).equals("N")) {
							throw new KSPException(ErrorConstants.H056_errorCode, "Oppose durumu: Normal(İptal/Uyarı olmamalıdır) olmalıdır.");
						}
					}
				}
				else {
					throw new KSPException(ErrorConstants.H051_errorCode, "Başlangıç ve bitiş aralıklarına uygun kayıt bulunamadı.");
				}

				/* RN kontrolü */
				if (mfList.getRefNo() == null) {
					throw new KSPException(ErrorConstants.M002_errorCode, "Fizikselden kaydiye geçiş referans numarası tanımlı olmalıdır.");
				}

				/* RN gönderen üyenin olmalıdır. */
				String issuerMbrId = UnknownShareUtil.getMemberByOid(mfList.getIssuerMbrOid()).getAsString(PARAM_KEY_MBR_ID);
				if (!issuerMbrId.equals(issuerMember)) {
					throw new KSPException(ErrorConstants.M032_errorCode,
							"Fizikselden kaydiye geçiş referans numarası gönderen üye koduna ait olmalıdır.");
				}

				/* GR statusu */
				if (!mfList.getOpStat().equals(KSPConstants.BP_ENTER)) {
					throw new KSPException(ErrorConstants.M051_errorCode,
							"FİZİKSELDEN_KAYDIYE_GECIS listesinde kaydın durum kodu GR=Giriş olmalıdır.");
				}

				/* İhraçcı Ek Tanım Kontrolü */
				if (UnknownShareUtil.getMemberByOid(mfList.getMbrIdOid()).getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.IHRACCI)) {

					// Uye Kiymet iliskisi kontrolu yapilir.
					SP memberISIN = UnknownShareUtil.getSecIsinById(isin);
					if (!memberISIN.getAsString(PARAM_KEY_MBR_ID_OID).equals(mfList.getMbrIdOid())) {
						throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu ihraçcı üye koduna ait olmalıdır");
					}

				}

				// Toplam Tutar
				totalAmount = totalAmount.add(mfList.getAmount());
				totalAmount = UnknownShareUtil.normalize(totalAmount);

				String isrMbrId = UnknownShareUtil.getMemberByOid(isrMbrOid).getAsString(PARAM_KEY_MBR_ID);
				String fromAccOid = UnknownShareUtil.getAccountByClass(isrMbrId, KSPConstants.FIZIKI_BILINMEYEN_ORTAK_HESABI).getAsString(PARAM_KEY_ACC_OID);
				if ((totalAmount).subtract(new BigDecimal(
						UnknownShareUtil.getBalance(mfList.getAddDefOid(), fromAccOid, mfList.getInvSubAccIdOid(), mfList.getIsinMicOid(), isrMbrOid)
								.getAsString("BALANCE")))
						.signum() > 0) {
					throw new KSPException(ErrorConstants.B033_errorCode,
							" İhraçcı üye altında bulunan ISIN + Ek tanıma ait Bilinmeyen Ortak hesabındaki bakiye,  iletilen toplam adeti karşılamalıdır.");
				}

				/* Ek Tanım Kontrolü */
				String isinMicOid = mfList.getIsinMicOid();
				SP adDefSP = UnknownShareUtil.getSecAddDefByOid(mfList.getAddDefOid());
				if ((adDefSP.existsKey(PARAM_KEY_IS_OPEN) && adDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N"))
				&& (UnknownShareUtil.isRuExistNotCancelled(isinMicOid).getAsString(PARAM_KEY_RU_EXIST).equals("1"))){
						throw new KSPException(ErrorConstants.T081_errorCode,"Hak kullanım tarihi <= Güncel Tarih <= Hak kullanım işlem tarihi olmalıdır.");
				}

				session = HibernateUtil.getSession();
				// Kayıt Kitleme
				EntityUtil.lockObjectWithNoWaitByServiceCall(mfList, KSPConstants.MKKDS, ErrorConstants.M080_errorCode);
				
				/* GR statusu */
				if (!mfList.getOpStat().equals(KSPConstants.BP_ENTER)) {
					throw new KSPException(ErrorConstants.M051_errorCode, "FİZİKSELDEN_KAYDIYE_GECIS listesinde kaydın durum kodu GR=Giriş olmalıdır.");
				}

				mfList.setOpStat(KSPConstants.BP_APPROVE);

				mfList.setApprovalDate(new MKKDateTime(true).toDateString());
				mfList.setUpdateDate(new MKKDateTime(true).toDateString());
				EntityUtil.saveOrUpdateEntity(mfList);

				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_ORDER_INDEX, i + 1);
				spout.put(PARAM_KEY_DENOMINATION, i, "TERTIP", mfList.getOrderName());
				spout.put(PARAM_KEY_DENOMINATION, i, "TERTIP_GRUBU", mfList.getOrderGroup());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_KUPUR, mfList.getShareName());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_HAMILINE_NAMA, (mfList.getToBearerOrToName().equals("H") ? "Y" : "N"));
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_TEMETTU_KUPON_NO, mfList.getDivCouponNo());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_RUCHAN_KUPON_NO, mfList.getPriorCouponNo());
				spout.put(PARAM_KEY_DENOMINATION, i, "START_SERIAL_NO", mfList.getStartSrNo());
				spout.put(PARAM_KEY_DENOMINATION, i, "END_SERIAL_NO", mfList.getEndSrNo());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_AMOUNT, mfList.getEndSrNo().subtract(mfList.getStartSrNo()).add(new BigDecimal(1)));
			}
			session.flush();
			spout.putAll(spin);

			spout.put(PARAM_KEY_REF_NO, mfList.getRefNo());
			spout.put(UnknownShareConstants.MBR_ID, UnknownShareUtil.getMemberByOid(mfList.getMbrIdOid()).getAsString(PARAM_KEY_MBR_ID));
			spout.put(UnknownShareConstants.INV_ACC_NO, UnknownShareUtil.getAccountByOid(mfList.getInvAccNoOid()).getAsString("ACC_NO"));
			spout.put(UnknownShareConstants.MIC, mic);
			spout.put(UnknownShareConstants.ISIN, isin);
			spout.put(PARAM_KEY_ADD_DEF, addDefCode);
			spout.put(PARAM_KEY_DOVIZ_KUPUR, kupurDovizKodu);
			spout.put("TOTAL_AMOUNT", totalAmount);

			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
			temp.put("MSG_FUNC_CODE", UnknownShareConstants.PURPOSE_APPROVE_BP12);
			temp.put("MSG_TYPE_CODE", "BP");
			SP returnSP = ServiceExecuter.execute(temp);

			spout.put(PARAM_KEY_MSG_FUNCTION_OID, returnSP.getAsString("MSG_FUNC_OID"));
			spout.put(UnknownShareConstants.REF_NO, refNo.toString());

			UnknownShareUtil.callNotificationInNewTx(spout, String.valueOf(orderIndex), ErrorConstants._0000_errorCode, "Hatasız Kayıt.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına iptal statüsü ile kaydedilecek olan Fizikselden Kaydiye Geçiş bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş iptal bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş iptal için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validator_CANCEL_BP12(SP spin) throws KSPException {
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_REF_NO)))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(UnknownShareConstants.ORDER_INDEX)))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır.");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına iptal statüsü ile kaydedilecek olan fizikselden kaydiye geçiş bilgilerinin doğruluğunu kontrol ederek veritabanına
	 * kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş iptal bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş iptal için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP12_CANCEL, validatorMethod = "validator_CANCEL_BP12")
	public SP processOrder_CANCEL_BP12(SP spin) throws KSPException {
		int orderIndex = 0;
		try {

			BigDecimal refNo = new BigDecimal(spin.get(PARAM_KEY_REF_NO).toString());

			String issuerMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String messageType = spin.getAsString(PARAM_KEY_TYPE);
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);

			UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);

			List<PhysicVirtueEntrance> list = UnknownShareUtil.getPhysicInformation(refNo);

			Session session = HibernateUtil.getSession();
		    for (PhysicVirtueEntrance mfList : list) {
			
				orderIndex++;

				String classCode = UnknownShareUtil.getMemberByOid(mfList.getMbrIdOid()).getAsString(PARAM_KEY_MBR_CLASS_CODE);
				if (!(classCode.equals(KSPConstants.ARACI_KURULUS) || classCode.equals(KSPConstants.IHRACCI))) {
					throw new KSPException(ErrorConstants.TM181_errorCode, "Bilgileri ileten aracı kuruluş yada ihraçcı olmalıdır");
				}
				if (mfList.getRefNo() == null) {
					throw new KSPException(ErrorConstants.M002_errorCode, "Fizikselden kaydiye geçiş referans numarası tanımlı olmalıdır");
				}
				String memberId = UnknownShareUtil.getMemberByOid(mfList.getMbrIdOid()).getAsString(PARAM_KEY_MBR_ID);
				if (!memberId.equals(issuerMember)) {
					throw new KSPException(ErrorConstants.M032_errorCode, "Fizikselden kaydiye geçiş referans numarası gönderen üye koduna ait olmalıdır");
				}
				// Giriş Statüsü kontrolü
				if (!mfList.getOpStat().equals(KSPConstants.BP_ENTER)) {
					throw new KSPException(ErrorConstants.M051_errorCode, "FİZİKSELDEN_KAYDIYE_GECIS listesinde kaydın durum kodu GR=Giriş olmalıdır");
				}

				EntityUtil.lockObjectWithNoWaitByServiceCall(mfList, KSPConstants.MKKDS, ErrorConstants.M080_errorCode);
				
				mfList.setOpStat(KSPConstants.BP_CANCEL);
				mfList.setUpdateDate(new MKKDateTime(true).toDateString());
				EntityUtil.saveOrUpdateEntity(mfList);
			}
			
			session.flush();
			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderIndex), ErrorConstants._0000_errorCode, "Hatasız Kayıt");

			return spin;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kabul onay statüsü ile kaydedilecek Fizikselden Kaydiye Geçiş bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş kabul onay bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş kabul onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validator_ACCEPT_BP12(SP spin) throws KSPException {
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_REF_NO)))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString(UnknownShareConstants.ORDER_INDEX)))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kabul onay statüsü ile kaydedilecek olan fizikselden kaydiye geçiş bilgilerinin doğruluğunu kontrol ederek
	 * veritabanına kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş kabul onay bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş kabul onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP12_ACCEPT, validatorMethod = "validator_ACCEPT_BP12", queueName = "UNKNOWN_SHARE_QUEUE")
	public SP processOrder_ACCEPT_BP12(SP spin) throws KSPException {
		Session session = null;
		int orderIndex = 0;
		try {

			session = HibernateUtil.getSession();

			BigDecimal refNo = new BigDecimal(spin.get(PARAM_KEY_REF_NO).toString());
			List<PhysicVirtueEntrance> list = UnknownShareUtil.getPhysicInformation(refNo);
			BigDecimal totalAmount;

			String ISIN = "";
			String isrMbrOid = "";
			String isrMbrId = "";
			String fromAccOid = "";
			String secAddDefOid = "";
			String instCodeOid = "";
			String toAccOid = "";
			String isinMicOid = "";

			BigDecimal instAmount = new BigDecimal("0");

			for (int i = 0; i < list.size(); i++) {
				orderIndex++;
				PhysicVirtueEntrance mfList = list.get(i);
				String issuerMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
				String userCode = spin.getAsString(PARAM_KEY_SENDER);
				String messageType = spin.getAsString("TYPE");
				String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);

				// Kullanıcı yetki kontrolü
				UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);

				// HR_Kontrol_utility
				ISIN = UnknownShareUtil.getIsinFromIsinMicOid(mfList.getIsinMicOid());
				UnknownShareUtil.getMicFromIsinMicOid(mfList.getIsinMicOid());
				String addDefCode = UnknownShareUtil.getAddDefCodeFromAddDefOid(mfList.getAddDefOid());

				/**********
				 * TAHAHÜTNAME ve SERTİFİKA kontrolleri BASLA
				 **********/
				/* Issuer olarak işlemi giren AK ve IHR kurum alınır. */
				SP issuerMemberSP = UnknownShareUtil.getMemberByOid(mfList.getIssuerMbrOid());
				SP addDefSP = UnknownShareUtil.getSecAddDef(addDefCode);
				/* ISIN ının ihraçcısı bulunur. */
				isrMbrOid = UnknownShareUtil.getSecIsinById(ISIN).getAsString(PARAM_KEY_MBR_ID_OID);

				if (issuerMemberSP.getAsString(PARAM_KEY_MBR_TYPE_CODE).equals(KSPConstants.TAKAS)
						|| issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.ARACI_KURULUS)) {
					/* AK veya TVS nin taahhütnamesi mevcut olmalıdır. */
					SP tempSP = new SP();
					tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					tempSP.put(PARAM_KEY_MEMBER_ID, issuerMemberSP.getAsString(PARAM_KEY_MBR_ID));
					SP retSP = ServiceExecuter.execute(tempSP);

					if (retSP.getAsString(PARAM_KEY_HAS_COMMITMENT).equals("0"))
						throw new KSPException(ErrorConstants.H092_errorCode, " Ek tanım kodu halka kapalı olmalıdır. ");

				}
				else if (issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.IHRACCI)) {
					/* İhraçcının taahhütnamesi mevcut olmalıdır. */
					SP tempSP = new SP();
					tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					tempSP.put("OID", isrMbrOid);
					SP retSP = ServiceExecuter.execute(tempSP);

					if (retSP.getAsString(PARAM_KEY_HAS_COMMITMENT).equals("0"))
						throw new KSPException(ErrorConstants.H093_errorCode,
								ERROR_CODE_H093);
				}

				if (issuerMemberSP.getAsString(PARAM_KEY_MBR_TYPE_CODE).equals(KSPConstants.TAKAS)
						|| issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.ARACI_KURULUS)) {
					if (addDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N")) {
						SP tempSP = new SP();
						tempSP.setServiceName(MksServiceEnum.ACCOUNT_IS_CERTIFIED_MEMBER);
						tempSP.put(PARAM_KEY_MBR_OID, isrMbrOid);
						tempSP.put(PARAM_KEY_CERT_MBR_ID, issuerMemberSP.getAsString(PARAM_KEY_MBR_ID));
						SP retSP = ServiceExecuter.execute(tempSP);

						if (retSP.getAsString(PARAM_KEY_EXIST).equals("0"))
							throw new KSPException(ErrorConstants.H091_errorCode,
									ERROR_CODE_H091);

						tempSP.clear();

						/* İhraçcı üyenin taahhütnamesi mevcut olmalıdır. */
						tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						tempSP.put("OID", isrMbrOid);
						retSP = ServiceExecuter.execute(tempSP);

						if (retSP.getAsString(PARAM_KEY_HAS_COMMITMENT).equals("0"))
							throw new KSPException(ErrorConstants.H094_errorCode,
									ERROR_CODE_H092);
					}
				}
				// Kupur döviz kontrolü
				UnknownShareUtil.getCurrenciesCodeFromOid(mfList.getCurrencyOid());
				SP denom = UnknownShareUtil.getDenomination((mfList.getOrderName() == null ? "" : mfList.getOrderName()),
						(mfList.getOrderGroup() == null ? "" : mfList.getOrderGroup()), mfList.getShareName().toString(),
						mfList.getToBearerOrToName(), mfList.getDivCouponNo(), mfList.getPriorCouponNo(), ISIN, addDefCode, mfList.getCurrencyOid(),
						mfList.getStartSrNo(), mfList.getEndSrNo());

				if (!denom.isEmpty() && denom.getSize("LIST") > 0) {
					for (int trn = 0; trn < denom.getSize("LIST"); trn++) {
						if (!denom.getAsString("LIST", trn, PARAM_KEY_DESTRUCTION_STAT).equals("N")) {
							throw new KSPException(ErrorConstants.H053_errorCode, "İmha Durumu : Hayır olmalıdır");
						}
						if (denom.getAsString("LIST", trn, PARAM_KEY_DEMATERIALIZATION_STAT).equals("Y")) {
							throw new KSPException(ErrorConstants.H054_errorCode, "Kaydileşme Durumu: Hayır ya da Bilinmeyen olmalıdır");
						}
						if (!denom.getAsString("LIST", trn, PARAM_KEY_PAYMENT_BAN_STAT).equals("N")) {
							throw new KSPException(ErrorConstants.H056_errorCode, "Oppose durumu: Normal(İptal/Uyarı olmamalıdır) olmalıdır");
						}
					}
				}
				else {
					throw new KSPException(ErrorConstants.H051_errorCode, "Başlangıç ve bitiş aralıklarına uygun kayıt bulunamadı");
				}

				/* TAKASBANK member_type olarak tanımlanmıştır. */
				if (!mfList.getOpStat().equals(KSPConstants.BP_APPROVE)) {
					throw new KSPException(ErrorConstants.M053_errorCode, "FİZİKSELDEN_KAYDIYE_GECIS listesinde Kaydın durum kodu=ON olmalıdır");
				}

				String isin = UnknownShareUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(PARAM_KEY_ISIN);
				isrMbrId = UnknownShareUtil.getMemberByOid(isrMbrOid).getAsString(PARAM_KEY_MBR_ID);
				fromAccOid = UnknownShareUtil.getAccountByClass(isrMbrId, KSPConstants.FIZIKI_BILINMEYEN_ORTAK_HESABI).getAsString(PARAM_KEY_ACC_OID);
				secAddDefOid = mfList.getAddDefOid();
				instCodeOid = UnknownShareUtil.findInstCodeOidByCode(KSPConstants.FIZIKSELDEN_KAYDIYE_GECIS_TALIMATI)
						.getAsString(PARAM_KEY_MKK_INST_CODE_OID);
				toAccOid = mfList.getInvAccNoOid();
				isinMicOid = mfList.getIsinMicOid();

				// Toplam Tutar
				totalAmount = mfList.getAmount();
				totalAmount = UnknownShareUtil.normalize(totalAmount);

				instAmount = instAmount.add(mfList.getAmount());

				/* Bakiye kontrolü */
				if ((totalAmount).subtract(new BigDecimal(
						UnknownShareUtil.getBalance(mfList.getAddDefOid(), fromAccOid, mfList.getInvSubAccIdOid(), mfList.getIsinMicOid(), isrMbrOid)
								.getAsString("BALANCE")))
						.signum() > 0) {
					throw new KSPException(ErrorConstants.B033_errorCode,
							" İhraçcı üye altında bulunan ISIN + Ek tanıma ait Bilinmeyen Ortak hesabındaki bakiye,  iletilen toplam adeti karşılamalıdır");
				}

				// Ek Tanım Halka açıklık kontrolü
				SP adDefSP = UnknownShareUtil.getSecAddDefByOid(secAddDefOid);
				if (adDefSP.existsKey(PARAM_KEY_IS_OPEN) && adDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N")) {
					if (UnknownShareUtil.isRuExistNotCancelled(isinMicOid).getAsString(PARAM_KEY_RU_EXIST).equals("1")) {
						throw new KSPException(ErrorConstants.T081_errorCode,
								"Hak kullanım tarihi <= Güncel Tarih <= Hak kullanım işlem tarihi olmalıdır");
					}
				}

				SP tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_UPDATE_DENOMINATION_US);
				tempSp.putAll(spin);
				tempSp.put("ISIN_CODE", isin);
				tempSp.put(PARAM_KEY_ADD_DEF_CODE, UnknownShareUtil.getSecAddDefByOid(mfList.getAddDefOid()).getAsString(PARAM_KEY_ADD_DEF_CODE));
				tempSp.put("ADD_DEF_CODE_OID", mfList.getAddDefOid());
				tempSp.put("ILKSERINO", mfList.getStartSrNo().toString());
				tempSp.put("SONSERINO", mfList.getEndSrNo().toString());
				tempSp.put(PARAM_KEY_SERIES, (mfList.getOrderName() == null ? "" : mfList.getOrderName()));
				tempSp.put(PARAM_KEY_SERIES_GROUP, (mfList.getOrderGroup() == null ? "" : mfList.getOrderGroup()));
				tempSp.put(PARAM_KEY_KUPUR, mfList.getShareName());
				tempSp.put(PARAM_KEY_NOMINEE_BEARER, mfList.getToBearerOrToName());
				tempSp.put("DIVIDENT_COUPON", mfList.getDivCouponNo());
				tempSp.put("PREEMPTIVE_COUPON", mfList.getPriorCouponNo());
				tempSp.put("PARABIRIMI", UnknownShareUtil.getCurrenciesCodeFromOid(mfList.getCurrencyOid()));
				tempSp.put("CURR_CODE_OID", mfList.getCurrencyOid());

				ServiceExecuter.execute(tempSp);

				EntityUtil.lockObjectWithNoWaitByServiceCall(mfList, KSPConstants.MKKDS, ErrorConstants.M080_errorCode);

				mfList.setOpStat(KSPConstants.BP_ACCEPT);
				mfList.setUpdateDate(new MKKDateTime(true).toDateString());
				EntityUtil.saveOrUpdateEntity(mfList);

				spin.put(PARAM_KEY_REF_NO, refNo);
			}
			
			session.flush();

			if (!list.isEmpty()) {
				PhysicVirtueEntrance mfList = list.get(0);

				String subAccSERB = UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(QUERY_PARAM_SUB_ACC_OID);
				String toMbrOid = mfList.getMbrIdOid();
				String fromMbrOid = UnknownShareUtil.getMemberById(isrMbrId, KSPConstants.SENDER).getAsString(PARAM_KEY_MBR_OID);

				SP createInstructionSP = new SP();
				createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				createInstructionSP.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
				createInstructionSP.put("MKK_INST_SEQ_NO", "1");
				createInstructionSP.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
				createInstructionSP.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				createInstructionSP.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
				createInstructionSP.put("MKK_INST_STATUS", KSPConstants.ANLIK);
				createInstructionSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				createInstructionSP.put("MKK_INST_AMOUNT", instAmount);
				createInstructionSP.put("MKK_INST_REMAINDER", instAmount);
				createInstructionSP.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				createInstructionSP.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				createInstructionSP.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				createInstructionSP.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
				createInstructionSP.put("MKK_INST_PIECED", "N");
				createInstructionSP.put("MKK_INST_PRIORITY", new BigDecimal(50));
				createInstructionSP.put("MKK_INST_FROM_MEMBER_OID", fromMbrOid);
				createInstructionSP.put("MKK_INST_TO_MEMBER_OID", toMbrOid);
				createInstructionSP.put("MKK_INST_FROM_ACC_OID", fromAccOid);
				createInstructionSP.put("MKK_INST_TO_ACC_OID", toAccOid);
				createInstructionSP.put("MKK_INST_ISINMIC_OID", isinMicOid);
				createInstructionSP.put("MKK_INST_FROM_SUB_OID", subAccSERB);
				createInstructionSP.put("MKK_INST_TO_SUB_OID", mfList.getInvSubAccIdOid());
				createInstructionSP.put("MKK_INST_CSD_PRIORITY", new BigDecimal(1));
				createInstructionSP.put("MKK_INST_MSG_SEQ_NO", mfList.getMsgSeqNo());
				createInstructionSP.put("MKK_INST_MSG_ID_OID", mfList.getMsgIdOid());

				ServiceExecuter.execute(createInstructionSP);

			}
			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderIndex), ErrorConstants._0000_errorCode, "Hatasız Kayıt");

		}
		catch (Exception e) {
			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(1), new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		} 
		return spin;
	}

	@MksService(serviceName = MksServiceEnum.BP12_DESTRUCTION)
	public SP processOrder_DESTRUCTION_BP12(SP spin) throws KSPException {
		Session session = null;
		int orderIndex = 1;
		try {

			session = HibernateUtil.getSession();
			String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			BigDecimal refNo = new BigDecimal(spin.get(PARAM_KEY_REF_NO).toString());
			List<PhysicVirtueEntrance> list = UnknownShareUtil.getPhysicInformation(refNo);
			String isin = "";

			for (int i = 0; i < list.size(); i++) {
				orderIndex++;
				PhysicVirtueEntrance mfList = list.get(i);
				String issuerMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
				String userCode = spin.getAsString(PARAM_KEY_SENDER);
				String messageType = spin.getAsString("TYPE");
				String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);

				// Kullanıcı yetki kontrolü
				UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);

				// HR_Kontrol_utility
				isin = UnknownShareUtil.getIsinFromIsinMicOid(mfList.getIsinMicOid());
				String addDefCode = UnknownShareUtil.getAddDefCodeFromAddDefOid(mfList.getAddDefOid());

				SP denom = UnknownShareUtil.getDenomination((mfList.getOrderName() == null ? "" : mfList.getOrderName()),
						(mfList.getOrderGroup() == null ? "" : mfList.getOrderGroup()), mfList.getShareName().toString(),
						mfList.getToBearerOrToName(), mfList.getDivCouponNo(), mfList.getPriorCouponNo(), isin, addDefCode, mfList.getCurrencyOid(),
						mfList.getStartSrNo(), mfList.getEndSrNo());

				if (denom.isEmpty() || denom.getSize("LIST") == 0) {
					throw new KSPException(ErrorConstants.BP025_errorCode);
				}
				else {
					for (int trn = 0; trn < denom.getSize("LIST"); trn++) {
						if (denom.getAsString("LIST", trn, PARAM_KEY_DESTRUCTION_STAT).equals("Y")) {
							throw new KSPException(ErrorConstants.BP026_errorCode);
						}

						Denomination denomination = session.get(Denomination.class, denom.getAsString("LIST", trn, "OBJID"));
						createDenLog(denomination, "P", userCode, spin.getAsString(PARAM_KEY_MSG_FUNCTION_OID), msgOid, "KO");
						denomination.setDestructionStat("Y");
						EntityUtil.saveOrUpdateEntity(denomination);
						session.flush();
						
						createDenLog(denomination, "A", userCode, spin.getAsString(PARAM_KEY_MSG_FUNCTION_OID), msgOid, "KO");
					}
				}
			}
			spin.put(PARAM_KEY_REF_NO, refNo);
			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderIndex), ErrorConstants._0000_errorCode, "Hatasız Kayıt");
		}
		catch (Exception e) {
			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(1), new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		} 
		return spin;
	}

	public static void createDenLog(Denomination den, String status, String mbrUserCode,
			String msgFuncOid, String messageOid, String purpose) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			DenominationLogs denLog = new DenominationLogs();
			denLog.setAddDefCodeOid(den.getSecAdditionalDef());
			denLog.setAmount(den.getAmount());
			denLog.setCancelStat(den.getCancelStat());
			denLog.setCmbRecStat(den.getCmbRecStat());
			denLog.setCurrCodeOid(den.getCurrCode());
			denLog.setDematerializationStat(den.getDematerializationStat());
			denLog.setDestructionStat(den.getDestructionStat());
			denLog.setDividentCouponno(den.getDividentCouponno());
			denLog.setEndSerialno(den.getEndSerialno());
			denLog.setIsinOid(den.getIsin());
			denLog.setKupur(den.getKupur());
			denLog.setLogDate(new MKKDateTime().getDateTime());
			denLog.setMbrUserCode(mbrUserCode);
			denLog.setMsgFunctionOid(msgFuncOid);
			denLog.setMsgIdOid(messageOid);
			denLog.setMsgPurpose(purpose);
			denLog.setNomineeBearer(den.getNomineeBearer());
			denLog.setOpStat("GN");
			denLog.setOpposeIdOid(den.getOpposeIdOid());
			denLog.setPaymentBanStat(den.getPaymentBanStat());
			denLog.setPaymentBanStatDesc(den.getPaymentBanStatDesc());
			denLog.setPreemptiveCouponno(den.getPreemptiveCouponno());
			denLog.setSeries(den.getSeries());
			denLog.setSeriesGroup(den.getSeriesGroup());
			denLog.setStartSerialno(den.getStartSerialno());
			denLog.setStatusCode(status);
			denLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			EntityUtil.saveOrUpdateEntity(denLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay iptal statüsü ile kaydedilecek Fizikselden Kaydiye Geçiş bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş onay iptal bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş onay iptal için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validator_REFUSE_BP12(SP spin) throws KSPException {
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_REF_NO)))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString(UnknownShareConstants.ORDER_INDEX)))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kabul onay statüsü ile kaydedilecek olan fizikselden kaydiye geçiş bilgilerinin doğruluğunu kontrol ederek
	 * veritabanına kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş kabul onay bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş kabul onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP12_REFUSE, validatorMethod = "validator_REFUSE_BP12")
	public SP processOrder_REFUSE_BP12(SP spin) throws KSPException {
 		int orderIndex = 0;
		try {
			BigDecimal refNo = new BigDecimal(spin.get(PARAM_KEY_REF_NO).toString());

			List<PhysicVirtueEntrance> list = UnknownShareUtil.getPhysicInformation(refNo);
			Session session = HibernateUtil.getSession();
			for (int i = 0; i < list.size(); i++) {
				orderIndex++;
				PhysicVirtueEntrance mfList = list.get(i);

				if (!mfList.getOpStat().equals(KSPConstants.BP_APPROVE)) {
					throw new KSPException(ErrorConstants.M053_errorCode, "FİZİKSELDEN _KAYDIYE_GECIS listesinde Kaydın durum kodu=ON olmalıdır");
				}
 				
				EntityUtil.lockObjectWithNoWaitByServiceCall(mfList, KSPConstants.MKKDS, ErrorConstants.M080_errorCode);
				
				mfList.setOpStat(KSPConstants.BP_CANCEL);
				mfList.setUpdateDate(new MKKDateTime(true).toDateString());
				EntityUtil.saveOrUpdateEntity(mfList);
			}
			session.flush();

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderIndex), ErrorConstants._0000_errorCode, "Hatasız Kayıt");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kabul onay statüsü ile kaydedilecek olan fizikselden kaydiye geçiş bilgilerinin doğruluğunu kontrol ederek
	 * veritabanına kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş kabul onay bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş kabul onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP12_CANCEL_ACCEPT)
	public SP processOrder_CANCEL_ACCEPT_BP12(SP spin) throws KSPException {
		Session session = null;
		int orderIndex = 0;
		try {

			session = HibernateUtil.getSession();

			BigDecimal refNo = new BigDecimal(spin.get(PARAM_KEY_REF_NO).toString());
			BigDecimal instAmount = new BigDecimal("0");
			List<PhysicVirtueEntrance> list = UnknownShareUtil.getPhysicInformation(refNo);

			boolean instExist = false;
			int instIndex = 0;

			for (int i = 0; i < list.size(); i++) {
				orderIndex++;
				PhysicVirtueEntrance mfList = list.get(i);

				if (!mfList.getOpStat().equals(KSPConstants.BP_CORRECTED)) {

					if (!mfList.getOpStat().equals(KSPConstants.BP_ACCEPT)) {
						throw new KSPException(ErrorConstants.M073_errorCode, "FİZİKSELDEN _KAYDIYE_GECIS listesinde Kaydın durum kodu=OK olmalıdır");
					}

					instExist = true;
					instIndex = i;
					SP tempSp = new SP();
					tempSp.putAll(spin);

					String isin = UnknownShareUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(PARAM_KEY_ISIN);
					String addDefCode = UnknownShareUtil.getSecAddDefByOid(mfList.getAddDefOid()).getAsString(PARAM_KEY_ADD_DEF_CODE);

					tempSp.put(PARAM_KEY_ISIN, isin);
					tempSp.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
					tempSp.put("START_SERIAL_NO", mfList.getStartSrNo().toString());
					tempSp.put("END_SERIAL_NO", mfList.getEndSrNo().toString());
					tempSp.put(PARAM_KEY_SERIES, (mfList.getOrderName() == null ? "" : mfList.getOrderName()));
					tempSp.put(PARAM_KEY_SERIES_GROUP, (mfList.getOrderGroup() == null ? "" : mfList.getOrderGroup()));
					tempSp.put(PARAM_KEY_KUPUR, mfList.getShareName());
					tempSp.put(PARAM_KEY_NOMINEE_BEARER, mfList.getToBearerOrToName());
					tempSp.put("SKIP_DIVIDENT_PREEMPTIVE", "1");
					tempSp.put("CURRCODE", UnknownShareUtil.getCurrenciesCodeFromOid(mfList.getCurrencyOid()));
					tempSp.put(PARAM_KEY_DEMATERIALIZATION_STAT, KSPConstants.HAYIR);

					tempSp.setServiceName(MksServiceEnum.UPDATE_DENOMINATION_DEMATERIALIZATIONSTAT_US);
					SP temp = ServiceExecuter.execute(tempSp);

					if (temp.getAsString("SONUC").equals("HATA")) {
						throw new KSPException(ErrorConstants.H175_errorCode,
								"Kupür Döviz Kodu + Seri numarası + Tertibi + Tertib grubu + küpür + H/N sistemde tanımlı olmalıdır.");
					}

					UnknownShareUtil.getCurrenciesCodeFromOid(mfList.getCurrencyOid());

					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION_US);
					tempSp.put("ISIN_CODE", isin);
					tempSp.put(PARAM_KEY_SERIES, mfList.getOrderName() == null ? "" : mfList.getOrderName());
					tempSp.put(PARAM_KEY_SERIES_GROUP, mfList.getOrderGroup() == null ? "" : mfList.getOrderGroup());
					tempSp.put(PARAM_KEY_KUPUR, mfList.getShareName().toString());
					tempSp.put(PARAM_KEY_NOMINEE_BEARER, mfList.getToBearerOrToName());
					tempSp.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
					tempSp.put("CURR_CODE_OID", mfList.getCurrencyOid());
					tempSp.put("ILKSERINO", mfList.getStartSrNo().toString());
					tempSp.put("SONSERINO", mfList.getEndSrNo().toString());
					tempSp.put("STAT_ALL", "");

					SP denom = ServiceExecuter.execute(tempSp);

					if (!denom.isEmpty() && denom.getSize("LIST") > 0) {
						for (int trn = 0; trn < denom.getSize("LIST"); trn++) {
							if (!denom.getAsString("LIST", trn, PARAM_KEY_PAYMENT_BAN_STAT).equals("N")) {
								throw new KSPException(ErrorConstants.H056_errorCode, "Oppose durumu: Normal(İptal/Uyarı olmamalıdır) olmalıdır");
							}
						}
					}
					else {
						throw new KSPException(ErrorConstants.H175_errorCode,
								"Kupür Döviz Kodu + Seri numarası + Tertibi + Tertib grubu + küpür + H/N sistemde tanımlı olmalıdır.");
					}
					
					EntityUtil.lockObjectWithNoWaitByServiceCall(mfList, KSPConstants.MKKDS, ErrorConstants.M080_errorCode);
					
					instAmount = instAmount.add(mfList.getAmount());

					mfList.setOpStat(KSPConstants.BP_REFUSE);
					mfList.setUpdateDate(new MKKDateTime(true).toDateString());
					EntityUtil.saveOrUpdateEntity(mfList);
					
				}
			}
			session.flush();
			
			if (instExist) {

				PhysicVirtueEntrance mfList = list.get(instIndex);
				String isin = UnknownShareUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(PARAM_KEY_ISIN);
				String isrMbrOid = UnknownShareUtil.getSecIsinById(isin).getAsString(PARAM_KEY_MBR_ID_OID);
				String isrMbrId = UnknownShareUtil.getMemberByOid(isrMbrOid).getAsString(PARAM_KEY_MBR_ID);
				String secAddDefOid = mfList.getAddDefOid();
				String instCodeOid = UnknownShareUtil.findInstCodeOidByCode(KSPConstants.FIZIKSELDEN_KAYDIYE_GECIS_IPTAL_TALIMATI)
						.getAsString(PARAM_KEY_MKK_INST_CODE_OID);
				String fromAccOid = mfList.getInvAccNoOid();
				String toAccOid = UnknownShareUtil.getAccountByClass(isrMbrId, KSPConstants.FIZIKI_BILINMEYEN_ORTAK_HESABI).getAsString(PARAM_KEY_ACC_OID);
				String isinMicOid = mfList.getIsinMicOid();
				String subAccSERB = UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(QUERY_PARAM_SUB_ACC_OID);
				String toMbrOid = UnknownShareUtil.getMemberById(isrMbrId, KSPConstants.SENDER).getAsString(PARAM_KEY_MBR_OID);
				String fromMbrOid = mfList.getMbrIdOid();

				SP createInstructionSP = new SP();
				createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				createInstructionSP.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
				createInstructionSP.put("MKK_INST_SEQ_NO", "1");
				createInstructionSP.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
				createInstructionSP.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				createInstructionSP.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
				createInstructionSP.put("MKK_INST_STATUS", KSPConstants.ANLIK);
				createInstructionSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				createInstructionSP.put("MKK_INST_AMOUNT", instAmount);
				createInstructionSP.put("MKK_INST_REMAINDER", instAmount);
				createInstructionSP.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				createInstructionSP.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				createInstructionSP.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				createInstructionSP.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
				createInstructionSP.put("MKK_INST_PIECED", "N");
				createInstructionSP.put("MKK_INST_PRIORITY", new BigDecimal(50));
				createInstructionSP.put("MKK_INST_FROM_MEMBER_OID", fromMbrOid);
				createInstructionSP.put("MKK_INST_TO_MEMBER_OID", toMbrOid);
				createInstructionSP.put("MKK_INST_FROM_ACC_OID", fromAccOid);
				createInstructionSP.put("MKK_INST_TO_ACC_OID", toAccOid);
				createInstructionSP.put("MKK_INST_ISINMIC_OID", isinMicOid);
				createInstructionSP.put("MKK_INST_FROM_SUB_OID", mfList.getInvSubAccIdOid());
				createInstructionSP.put("MKK_INST_TO_SUB_OID", subAccSERB);
				createInstructionSP.put("MKK_INST_CSD_PRIORITY", new BigDecimal(1));
				createInstructionSP.put("MKK_INST_MSG_SEQ_NO", mfList.getMsgSeqNo());
				createInstructionSP.put("MKK_INST_MSG_ID_OID", mfList.getMsgIdOid());

				ServiceExecuter.execute(createInstructionSP);
			}

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderIndex), ErrorConstants._0000_errorCode, "Hatasız Kayıt");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return spin;
	}

	private static void totalAmountControl(List<PhysicVirtueEntrance> list) throws KSPException {
		BigDecimal totalAmountReel = new BigDecimal(0);
		String kupurDoviz = "";

		for (int i = 0; i < list.size(); i++) {
			PhysicVirtueEntrance mfList =  list.get(i);
			kupurDoviz = UnknownShareUtil.getCurrenciesCodeFromOid(mfList.getCurrencyOid());

			BigDecimal strSeriNo = mfList.getStartSrNo();
			BigDecimal endSeriNo = mfList.getEndSrNo();
			BigDecimal intStrEndSeriNo = (endSeriNo.subtract(strSeriNo)).add(BigDecimal.ONE);
			BigDecimal kupur = mfList.getShareName();

			// YTL revision
			BigDecimal temp = intStrEndSeriNo.multiply(kupur);

			if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL)) {
				try {
					temp.divide(new BigDecimal(1000000), 4, BigDecimal.ROUND_UNNECESSARY);
				}
				catch (Exception e5) {
					throw new KSPException(ErrorConstants.TM427_errorCode, "Adet sıfırdan sonra 4 hane olmalıdır.");
				}
			}

			totalAmountReel = totalAmountReel.add(temp);
		}

		if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL)) {
			try {
				totalAmountReel.divide(new BigDecimal(1000000), 3, BigDecimal.ROUND_UNNECESSARY);
			}
			catch (Exception e4) {
				throw new KSPException(ErrorConstants.TM425_errorCode, "Toplam adet sıfırdan sonra 3 hane olmalıdır.");
			}
		}
	}

	@SuppressWarnings("unchecked")
	private static void proceededQueuControl(long orderCount, String msgIdOid, BigDecimal msgSeqNo) throws KSPException {

		Long count = null;

		try {
			Session session = HibernateUtil.getSession();
			Query<Integer> query = session.createQuery("select count(*) from MessageDetail log where log.msgIdOid = :msgIdOid and log.msgSeqNo = :msgSeqNo");

			query.setParameter("msgIdOid", msgIdOid);
			query.setParameter("msgSeqNo", msgSeqNo.longValue());

			List list = query.list();

			if (!list.isEmpty())
				count = (Long) list.get(0);

			if (count != null && count.longValue() != orderCount)
				throw new KSPException(ErrorConstants.MF24_errorCode, "Sistem Hatası");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		} 
	}
}