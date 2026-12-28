package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BOL_TCKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BOL_VKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLEAN_RECORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURR_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEMATERIALIZATION_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DENOMINATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESTRUCTION_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIVIDENT_COUPON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIVIDENT_COUPON_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZ_KUPUR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_SERI_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAMILINE_NAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_COMMITMENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_MBRS_REL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HATA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ILKSERINO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_OPEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPUR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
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
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOMINEE_BEARER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARABIRIMI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_BAN_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_BAN_STAT_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREEMPTIVE_COUPON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREEMPTIVE_COUPON_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUCHAN_KUPON_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RU_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERIES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERIES_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SONSERINO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SONUC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STAT_ALL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STR_SERI_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAMAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKNVKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMETTU_KUPON_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TERTIP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TERTIP_GRUBU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_T_EKSIK_KUPON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_T_FAZLA_KUPON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_Y_EKSIK_KUPON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_Y_FAZLA_KUPON;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_END_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT3;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ORDER_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ORDER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SHARE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_START_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TO_BEARER_OR_TO_NAME;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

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
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.ksp.securities.orm.DenominationLogs;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.YtmTransferEntrance;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan "Fizikselden Kaydiye Geçiş" ekranının fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author vdogan
 * @ex-author buner
 */
@Component(name = MksComponent.UnknownShare)
public class BP48 {

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan Fizikselden Kaydiye Geçiş bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validatorNewBP48(SP spin) throws KSPException {
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_MBR_ID)))
			throw new KSPException(ErrorConstants.U061_errorCode, "İhraçcı üye kodu bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ISIN)))
			throw new KSPException(ErrorConstants.H073_errorCode, "ISIN bilgisi dolu olmalıdır.");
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
	@MksService(serviceName = MksServiceEnum.BP48_NEW, validatorMethod = "validatorNewBP48")
	public SP processOrderNewBP48(SP spin) throws KSPException {
		
		BigDecimal orderNo = new BigDecimal(spin.getAsString(PARAM_KEY_ORDER_INDEX));
		String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		String divCouponNo = null;
		String priCouponNo = null;
		
		try {
			divCouponNo = spin.get(PARAM_KEY_TEMETTU_KUPON_NO).toString();
			priCouponNo = spin.get(PARAM_KEY_RUCHAN_KUPON_NO).toString();
			new BigDecimal(divCouponNo);
			new BigDecimal(priCouponNo);
		}
		catch(NumberFormatException e) {
			throw new KSPException(ErrorConstants.H104_errorCode, "Temettü Kupon No ve Rüçhan Kupon No bilgileri nümerik olmalıdır.");
		}		
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}		
		
		try {			
			String mbrCode = spin.get(PARAM_KEY_MBR_ID).toString();
			String isin = spin.get(PARAM_KEY_ISIN).toString();
			String mic = UnknownShareUtil.getIsinMicsFromIsin(isin).getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_MIC);
			String order = spin.get(PARAM_KEY_TERTIP).toString();
			String orderGroup = spin.get(PARAM_KEY_TERTIP_GRUBU).toString();
			String share = spin.get(PARAM_KEY_KUPUR).toString();
			String kupurDoviz = spin.get(PARAM_KEY_DOVIZ_KUPUR).toString();
			String couponOrNomin = spin.get(PARAM_KEY_HAMILINE_NAMA).toString();			
			String issuerMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String temettuEksikKupon = spin.existsAndNotBlank(PARAM_KEY_T_EKSIK_KUPON) ? spin.getAsString(PARAM_KEY_T_EKSIK_KUPON) : "";
			String temettuFazlaKupon = spin.existsAndNotBlank(PARAM_KEY_T_FAZLA_KUPON) ? spin.getAsString(PARAM_KEY_T_FAZLA_KUPON) : "";
			String yenipayEksikKupon = spin.existsAndNotBlank(PARAM_KEY_Y_EKSIK_KUPON) ? spin.getAsString(PARAM_KEY_Y_EKSIK_KUPON) : "";
			String yenipayFazlaKupon = spin.existsAndNotBlank(PARAM_KEY_Y_FAZLA_KUPON) ? spin.getAsString(PARAM_KEY_Y_FAZLA_KUPON) : "";
			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String userType = spin.getAsString(PARAM_KEY_SENDER_TYPE);// Kullanıcı tipi
			String messageType = spin.getAsString(PARAM_KEY_TYPE);
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);
			String title = spin.getAsString(PARAM_KEY_TITLE);
			String firstName = spin.getAsString(PARAM_KEY_FIRST_NAME);
			String lastName = spin.getAsString(PARAM_KEY_LAST_NAME);
			BigDecimal vkn = null;
			BigDecimal tckn = null;
			
			if ("1".equals(spin.getAsString(PARAM_KEY_BOL_TCKN))) {
				vkn = null;
				tckn = new BigDecimal(spin.getAsString(PARAM_KEY_TCKNVKN));
			}
			else if ("1".equals(spin.getAsString(PARAM_KEY_BOL_VKN))) {
				vkn = new BigDecimal(spin.getAsString(PARAM_KEY_TCKNVKN));
				tckn = null;
			}

			BigDecimal amount = new BigDecimal((spin.get(PARAM_KEY_AMOUNT).toString().equals("")) ? "0" : spin.get(PARAM_KEY_AMOUNT).toString());

			BigDecimal kupur = new BigDecimal(share);
			BigDecimal strSeriNo = spin.get(PARAM_KEY_STR_SERI_NO).toBigDecimal();
			BigDecimal endSeriNo = spin.get(PARAM_KEY_END_SERI_NO).toBigDecimal();

			if (spin.existsKey(PARAM_KEY_FROM_CSV)) {
				controlCouponNo(isin, divCouponNo, priCouponNo);
			}
			else if (StringUtils.isBlank(temettuEksikKupon) || StringUtils.isBlank(temettuFazlaKupon) ||
						StringUtils.isBlank(yenipayEksikKupon) || StringUtils.isBlank(yenipayFazlaKupon)) {
				compareCouponNo(isin, new BigDecimal(divCouponNo), new BigDecimal(priCouponNo), temettuEksikKupon, temettuFazlaKupon, yenipayEksikKupon, yenipayFazlaKupon);
			}

			

			UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);
			UnknownShareUtil.validateISIN(isin, mic, userType, messageType, messagePurpose);
			UnknownShareUtil.validateMember(mbrCode, mic, userType, messageType, messagePurpose, KSPConstants.RECEIVER);

			/**
			 * ISIN genel parametredeki değerlerden biri olursa izin verilecek
			 */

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
			String isrMbrOid = UnknownShareUtil.getSecIsinById(isin).getAsString(PARAM_KEY_MBR_ID_OID);

			boolean ayniUye = false;
			if (secClassSp.getAsString(PARAM_KEY_SEC_CLASS_CODE).equals(KSPConstants.SECURITY_CLASS_CODE_FON) && !issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.IHRACCI)) {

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

			if (issuerMemberSP.getAsString(PARAM_KEY_MBR_TYPE_CODE).equals(KSPConstants.TAKAS)
					|| issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.ARACI_KURULUS)) {
				/* AK veya TVS nin taahhütnamesi mevcut olmalıdır. */
				SP tempSP = new SP();
				tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSP.put(PARAM_KEY_MEMBER_ID, issuerMember);
				SP retSP = ServiceExecuter.execute(tempSP);

				if (retSP.getAsString(PARAM_KEY_HAS_COMMITMENT).equals("0"))
					throw new KSPException(ErrorConstants.H092_errorCode,
							"Bilgileri ileten AK veya TVS ise; AK veya TVS nin ve kıymetin ihraççısı olan üyenin taahhütnamesi mevcut olmalıdır.");

			}

			String kupurDovizOid = UnknownShareUtil.getCurrenciesOidFromCode(kupurDoviz);
			SP denom = getDenomination(order, orderGroup, share, couponOrNomin, isin,
					kupurDovizOid, strSeriNo, endSeriNo);

			if (!denom.isEmpty() && denom.getSize(PARAM_KEY_LIST) > 0) {
				for (int trn = 0; trn < denom.getSize(PARAM_KEY_LIST); trn++) {
					if (!denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_DESTRUCTION_STAT).equals("N")) {
						throw new KSPException(ErrorConstants.H053_errorCode, "İmha Durumu : Hayır olmalıdır.");
					}
					if (denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_DEMATERIALIZATION_STAT).equals("Y")) {
						throw new KSPException(ErrorConstants.H054_errorCode, "Kaydileşme Durumu: Hayır ya da Bilinmeyen olmalıdır.");
					}
					if (!denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_PAYMENT_BAN_STAT).equals("N")) {
						throw new KSPException(ErrorConstants.H230_errorCode, "Oppose durumu: Normal olmalıdır.");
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
				totalAmountReel = totalAmountReel.divide(new BigDecimal(1000000), 4, RoundingMode.UNNECESSARY);

			UnknownShareUtil.getSecIsinById(isin).getAsString(PARAM_KEY_ISIN_OID);
			String mbrOid = UnknownShareUtil.getMemberById(mbrCode, KSPConstants.RECEIVER).getAsString(PARAM_KEY_MBR_OID);
			String issuerMbrOid = UnknownShareUtil.getMemberById(issuerMember, KSPConstants.SENDER).getAsString(PARAM_KEY_MBR_OID);
			UnknownShareUtil.getSecurityByIsinMic(isin, mic).getAsString(PARAM_KEY_MIC_OID);
			String isinMicOid = UnknownShareUtil.getSecurityByIsinMic(isin, mic).getAsString(PARAM_KEY_ISIN_MIC_OID);

			isPhysicAmountConvenient(order, orderGroup, share, strSeriNo.toString(), endSeriNo.toString(), couponOrNomin, isinMicOid, mbrOid);
			YtmTransferEntrance ytm;
			BigDecimal refNo = new BigDecimal(spin.getAsString(PARAM_KEY_REF_NO));
			String currencyCode = UnknownShareUtil.getCurrenciesOidFromCode(kupurDoviz);
			List<YtmTransferEntrance> transferList = new ArrayList<>();
			for (int trn = 0; trn < denom.getSize(PARAM_KEY_LIST); trn++) {
				ytm = new YtmTransferEntrance();
				ytm.setAmount(totalAmountReel);
				ytm.setDivCouponNo(divCouponNo);
				ytm.setEndSrNo(endSeriNo);
				ytm.setIsinMicOid(isinMicOid);
				ytm.setOpStat(KSPConstants.BP_ENTER);
				ytm.setOrderGroup(orderGroup);
				ytm.setOrderName(order);
				ytm.setPriorCouponNo(priCouponNo);
				ytm.setShareName(kupur);
				ytm.setStartSrNo(strSeriNo);
				ytm.setMsgIdOid(msgOid);
				ytm.setMsgSeqNo(orderNo);
				ytm.setToBearerOrToName(couponOrNomin);
				ytm.setFirstName(firstName);
				ytm.setLastName(lastName);
				ytm.setMernis(tckn);
				ytm.setTitle(title);
				ytm.setVkn(vkn);
				ytm.setAddDefOid(denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_ADD_DEF_CODE_OID));
				ytm.setDivDeficientCouponNo(temettuEksikKupon);
				ytm.setDivExtraCouponNo(temettuFazlaKupon);
				ytm.setPreDeficientCouponNo(yenipayEksikKupon);
				ytm.setPreExtraCouponNo(yenipayFazlaKupon);
				ytm.setRefNo(refNo);
				ytm.setCurrencyOid(currencyCode);
				ytm.setIssuerMbrIdOid(issuerMbrOid);
				ytm.setEntryDate(new MKKDateTime(true).toDateString());

				EntityUtil.saveOrUpdateEntity(ytm);
				if (spin.existsKey(PARAM_KEY_FROM_CSV)) // For csv approvement
					transferList.add(ytm);
			}

			spin.put(UnknownShareConstants.REF_NO, refNo);

			if (spin.existsKey(PARAM_KEY_FROM_CSV)) {
				
				boolean hasPrivilege = hasPrivilege(userCode, issuerMember, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_APPROVE_BP48 );
				if (hasPrivilege) {
					// YtmTransferEntrance list above
					spin.putObject(UnknownShareConstants.TRANSFER_LIST, transferList);

					spin.remove(PARAM_KEY_MSG_FUNCTION_OID);
					spin.put(PARAM_KEY_PURPOSE, UnknownShareConstants.PURPOSE_APPROVE_BP48);
					spin.setServiceName(MksServiceEnum.BP48_APPROVE);

					ServiceExecuter.execute(spin);
				}

				String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo.toString(), csvRow, null);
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
			MkkLogger.log(MkkLevel.ERROR, "processOrderNewBP48 is failed !!", e2);	
		}
		return hasPrivilege;
	}
	
	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay statüsü ile kaydedilecek olan Fizikselden Kaydiye Geçiş bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Fizikselden Kaydiye Geçiş onay bilgilerini karşılayan metottan gelen ve Fizikselden Kaydiye Geçiş onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validatorApproveBP48(SP spin) throws KSPException {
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
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.BP48_APPROVE, validatorMethod = "validatorApproveBP48")
	public SP processOrderApproveBP48(SP spin) throws KSPException {
		
		SP spout = new SP();
		int orderIndex = 0;
		try {

			BigDecimal refNo = new BigDecimal(spin.get(PARAM_KEY_REF_NO).toString());
			BigDecimal totalAmount = new BigDecimal(0);

			List<YtmTransferEntrance> list;
			if (spin.existsKey(PARAM_KEY_FROM_CSV) && spin.existsKey(UnknownShareConstants.TRANSFER_LIST)) {
				list = spin.getAsObject(UnknownShareConstants.TRANSFER_LIST, ArrayList.class);
				spin.remove(UnknownShareConstants.TRANSFER_LIST);
			}
			else
				list = getPhysicInformation(refNo);

			// Toplam tutar kontrolü
			totalAmountControl(list);

			YtmTransferEntrance ytmTransferEntrance = list.get(0);

			String issuerMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);			

			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String messageType = spin.getAsString(PARAM_KEY_TYPE);
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);

			long tevdiatOrderCount = ytmTransferEntrance.getOrderCount();
			if (tevdiatOrderCount != 0)
				proceededQueuControl(tevdiatOrderCount, ytmTransferEntrance.getMsgIdOid(), ytmTransferEntrance.getMsgSeqNo());

			String isin = UnknownShareUtil.getIsinFromIsinMicOid(ytmTransferEntrance.getIsinMicOid());
			String mic = UnknownShareUtil.getMicFromIsinMicOid(ytmTransferEntrance.getIsinMicOid());
			String kupurDovizKodu = UnknownShareUtil.getCurrenciesCodeFromOid(ytmTransferEntrance.getCurrencyOid());
			String addDefCode = "";

			for (int i = 0; i < list.size(); i++) {

				orderIndex++;
				ytmTransferEntrance = list.get(i);

				/* BP12 Yetki Kontrolü */
				UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);
				String isrMbrOid = UnknownShareUtil.getSecIsinById(isin).getAsString(PARAM_KEY_MBR_ID_OID);
				SP issuerMemberSP = UnknownShareUtil.getMemberById(issuerMember, KSPConstants.RECEIVER);

				addDefCode = UnknownShareUtil.getAddDefCodeFromAddDefOid(ytmTransferEntrance.getAddDefOid());
				UnknownShareUtil.getSecAddDef(addDefCode);

				String memberClass = issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE);

				SP secClassSp = new SP();
				secClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				secClassSp.put(PARAM_KEY_ISIN, isin);
				secClassSp = ServiceExecuter.execute(secClassSp);

				boolean ayniUye = false;
				if (secClassSp.getAsString(PARAM_KEY_SEC_CLASS_CODE).equals(KSPConstants.SECURITY_CLASS_CODE_FON) &&
						!memberClass.equals(KSPConstants.IHRACCI)) {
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

				if (issuerMemberSP.getAsString(PARAM_KEY_MBR_TYPE_CODE).equals(KSPConstants.TAKAS) || memberClass.equals(KSPConstants.ARACI_KURULUS)) {
					/* AK veya TVS nin taahhütnamesi mevcut olmalıdır. */
					SP tempSP = new SP();
					tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					tempSP.put(PARAM_KEY_MEMBER_ID, issuerMember);
					SP retSP = ServiceExecuter.execute(tempSP);

					if (retSP.getAsString(PARAM_KEY_HAS_COMMITMENT).equals("0"))
						throw new KSPException(ErrorConstants.H092_errorCode, " Ek tanım kodu halka kapalı olmalıdır. ");

				}

				SP denom = UnknownShareUtil.getDenomination((ytmTransferEntrance.getOrderName() == null ? "" : ytmTransferEntrance.getOrderName()),
						(ytmTransferEntrance.getOrderGroup() == null ? "" : ytmTransferEntrance.getOrderGroup()), ytmTransferEntrance.getShareName().toString(),
						ytmTransferEntrance.getToBearerOrToName(), null, null, isin, addDefCode, ytmTransferEntrance.getCurrencyOid(),
						ytmTransferEntrance.getStartSrNo(), ytmTransferEntrance.getEndSrNo());

				if (!denom.isEmpty() && denom.getSize(PARAM_KEY_LIST) > 0) {
					for (int trn = 0; trn < denom.getSize(PARAM_KEY_LIST); trn++) {
						if (!denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_DESTRUCTION_STAT).equals("N")) {
							throw new KSPException(ErrorConstants.H053_errorCode, "İmha Durumu : Hayır olmalıdır.");
						}
						if (denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_DEMATERIALIZATION_STAT).equals("Y")) {
							throw new KSPException(ErrorConstants.H054_errorCode, "Kaydileşme Durumu: Hayır ya da Bilinmeyen olmalıdır.");
						}
						if (!denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_PAYMENT_BAN_STAT).equals("N")) {
							throw new KSPException(ErrorConstants.H230_errorCode, "Oppose durumu: Normal olmalıdır.");
						}
					}
				}
				else {
					throw new KSPException(ErrorConstants.H051_errorCode, "Başlangıç ve bitiş aralıklarına uygun kayıt bulunamadı.");
				}

				/* RN kontrolü */
				if (ytmTransferEntrance.getRefNo() == null) {
					throw new KSPException(ErrorConstants.M002_errorCode, "Fizikselden kaydiye geçiş referans numarası tanımlı olmalıdır.");
				}

				/* RN gönderen üyenin olmalıdır. */
				String issuerMbrId = UnknownShareUtil.getMemberByOid(ytmTransferEntrance.getIssuerMbrIdOid()).getAsString(PARAM_KEY_MBR_ID);
				if (!issuerMbrId.equals(issuerMember)) {
					throw new KSPException(ErrorConstants.M032_errorCode,
							"Fizikselden kaydiye geçiş referans numarası gönderen üye koduna ait olmalıdır.");
				}

				/* GR statusu */
				if (!ytmTransferEntrance.getOpStat().equals(KSPConstants.BP_ENTER)) {
					throw new KSPException(ErrorConstants.M051_errorCode,
							"FİZİKSELDEN_KAYDIYE_GECIS listesinde kaydın durum kodu GR=Giriş olmalıdır.");
				}

				// Toplam Tutar
				totalAmount = totalAmount.add(ytmTransferEntrance.getAmount());
				totalAmount = UnknownShareUtil.normalize(totalAmount);

				/* Ek Tanım Kontrolü */
				String isinMicOid = ytmTransferEntrance.getIsinMicOid();
				SP adDefSP = UnknownShareUtil.getSecAddDefByOid(ytmTransferEntrance.getAddDefOid());
				if (adDefSP.existsKey(PARAM_KEY_IS_OPEN) && adDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N") &&
						UnknownShareUtil.isRuExistNotCancelled(isinMicOid).getAsString(PARAM_KEY_RU_EXIST).equals("1")) {
						throw new KSPException(ErrorConstants.T081_errorCode,
								"Hak kullanım tarihi <= Güncel Tarih <= Hak kullanım işlem tarihi olmalıdır.");
				}

				EntityUtil.lockObjectWithNoWaitByServiceCall(ytmTransferEntrance, KSPConstants.MKKDS, ErrorConstants.M080_errorCode);
				
				/* GR statusu */
				if (!ytmTransferEntrance.getOpStat().equals(KSPConstants.BP_ENTER)) {
					throw new KSPException(ErrorConstants.M051_errorCode,
							"FİZİKSELDEN_KAYDIYE_GECIS listesinde kaydın durum kodu GR=Giriş olmalıdır.");
				}

				ytmTransferEntrance.setOpStat(KSPConstants.BP_APPROVE);
				ytmTransferEntrance.setApprovalDate(new MKKDateTime(true).toDateString());
				ytmTransferEntrance.setUpdateDate(new MKKDateTime(true).toDateString());
				
				EntityUtil.saveOrUpdateEntity(ytmTransferEntrance);
				
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_ORDER_INDEX, i + 1);
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_TERTIP, ytmTransferEntrance.getOrderName());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_TERTIP_GRUBU, ytmTransferEntrance.getOrderGroup());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_KUPUR, ytmTransferEntrance.getShareName());
                                                                           
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_HAMILINE_NAMA, (ytmTransferEntrance.getToBearerOrToName().equals("H") ? "Y" : "N"));
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_TEMETTU_KUPON_NO, ytmTransferEntrance.getDivCouponNo());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_RUCHAN_KUPON_NO, ytmTransferEntrance.getPriorCouponNo());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_START_SERIAL_NO, ytmTransferEntrance.getStartSrNo());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_END_SERIAL_NO, ytmTransferEntrance.getEndSrNo());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_ACIKLAMA, ytmTransferEntrance.getStatDesc());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_T_EKSIK_KUPON, ytmTransferEntrance.getDivDeficientCouponNo());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_T_FAZLA_KUPON, ytmTransferEntrance.getDivExtraCouponNo());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_Y_EKSIK_KUPON, ytmTransferEntrance.getPreDeficientCouponNo());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_Y_FAZLA_KUPON, ytmTransferEntrance.getPreExtraCouponNo());
				spout.put(PARAM_KEY_DENOMINATION, i, PARAM_KEY_AMOUNT, ytmTransferEntrance.getEndSrNo().subtract(ytmTransferEntrance.getStartSrNo()).add(new BigDecimal(1)));

			}
			spout.putAll(spin);

			spout.put(PARAM_KEY_REF_NO, ytmTransferEntrance.getRefNo());
			spout.put(UnknownShareConstants.MBR_ID, UnknownShareUtil.getMemberByOid(ytmTransferEntrance.getIssuerMbrIdOid()).getAsString(PARAM_KEY_MBR_ID));
			spout.put(UnknownShareConstants.MIC, mic);
			spout.put(UnknownShareConstants.ISIN, isin);
			spout.put(PARAM_KEY_ADD_DEF, addDefCode);
			spout.put(PARAM_KEY_DOVIZ_KUPUR, kupurDovizKodu);
			spout.put(PARAM_KEY_TOTAL_AMOUNT, totalAmount);

			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
			temp.put(PARAM_KEY_MSG_FUNC_CODE, UnknownShareConstants.PURPOSE_APPROVE_BP48);
			temp.put(PARAM_KEY_MSG_TYPE_CODE, KSPConstants.BILINMEYEN_PAYLAR);
			SP returnSP = ServiceExecuter.execute(temp);

			spout.put(PARAM_KEY_MSG_FUNCTION_OID, returnSP.getAsString(PARAM_KEY_MSG_FUNC_OID));
			spout.put(UnknownShareConstants.REF_NO, refNo.toString());

			UnknownShareUtil.callNotificationInNewTx(spout, String.valueOf(orderIndex), ErrorConstants._0000_errorCode,  PARAM_KEY_CLEAN_RECORD);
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
	public static void validatorCancelBP48(SP spin) throws KSPException {
		
		if (StringUtils.isEmpty(spin.getAsString(UnknownShareConstants.ORDER_INDEX)))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_REF_NO)))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır.");		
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
	@MksService(serviceName = MksServiceEnum.BP48_CANCEL, validatorMethod = "validatorCancelBP48")
	public SP processOrderCancelBP48(SP spin) throws KSPException {
		
		int orderIndex = 0;
		try {

			BigDecimal refNo = new BigDecimal(spin.get(PARAM_KEY_REF_NO).toString());
			String issuerMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String messageType = spin.getAsString(PARAM_KEY_TYPE);
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);

			UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);

			List<YtmTransferEntrance> list = getPhysicInformation(refNo);

			YtmTransferEntrance ytmTransferEntrance ; 
				
			
			for (int i = 0; i < list.size(); i++) {
				orderIndex++;
				ytmTransferEntrance = list.get(i);

				String classCode = UnknownShareUtil.getMemberByOid(ytmTransferEntrance.getIssuerMbrIdOid()).getAsString(PARAM_KEY_MBR_CLASS_CODE);
				if (!(classCode.equals(KSPConstants.ARACI_KURULUS) || classCode.equals(KSPConstants.IHRACCI))) {
					throw new KSPException(ErrorConstants.TM181_errorCode, "Bilgileri ileten aracı kuruluş yada ihraçcı olmalıdır");
				}
				if (ytmTransferEntrance.getRefNo() == null) {
					throw new KSPException(ErrorConstants.M002_errorCode, "Fizikselden kaydiye geçiş referans numarası tanımlı olmalıdır");
				}
				String memberId = UnknownShareUtil.getMemberByOid(ytmTransferEntrance.getIssuerMbrIdOid()).getAsString(PARAM_KEY_MBR_ID);
				if (!memberId.equals(issuerMember)) {
					throw new KSPException(ErrorConstants.M032_errorCode,
							"Fizikselden kaydiye geçiş referans numarası gönderen üye koduna ait olmalıdır");
				}

				// Giriş Statüsü kontrolü
				if (!ytmTransferEntrance.getOpStat().equals(KSPConstants.BP_ENTER)) {
					throw new KSPException(ErrorConstants.M051_errorCode, "FİZİKSELDEN_KAYDIYE_GECIS listesinde kaydın durum kodu GR=Giriş olmalıdır");
				}
				
				EntityUtil.lockObjectWithNoWaitByServiceCall(ytmTransferEntrance);

				ytmTransferEntrance.setOpStat(KSPConstants.BP_CANCEL);
				ytmTransferEntrance.setUpdateDate(new MKKDateTime(true).toDateString());
				EntityUtil.saveOrUpdateEntity(ytmTransferEntrance);
			}
	

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderIndex), ErrorConstants._0000_errorCode, PARAM_KEY_CLEAN_RECORD);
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
	public static void validatorAcceptBP48(SP spin) throws KSPException {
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
	@MksService(serviceName = MksServiceEnum.BP48_ACCEPT, validatorMethod = "validatorAcceptBP48", queueName = JMSConstants.WEBLOGIC_JMS_UNKNOWN_SHARE_QUEUE )
	public SP processOrderAcceptBP48(SP spin) throws KSPException {
		int orderIndex = 0;
		try {
			String opStat = spin.getAsString(PARAM_KEY_OP_STAT);
			BigDecimal refNo = new BigDecimal(spin.get(PARAM_KEY_REF_NO).toString());
			List<YtmTransferEntrance> list = getPhysicInformation(refNo);
			
			
			for (int i = 0; i < list.size(); i++) {
				orderIndex++;
				YtmTransferEntrance ytmTransferEntrance = list.get(i);
				String issuerMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
				String userCode = spin.getAsString(PARAM_KEY_SENDER);
				String messageType = spin.getAsString(PARAM_KEY_TYPE);
				String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);

				// Kullanıcı yetki kontrolü
				UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);

				// HR_Kontrol_utility
				String isinYTM = UnknownShareUtil.getIsinFromIsinMicOid(ytmTransferEntrance.getIsinMicOid());
				UnknownShareUtil.getMicFromIsinMicOid(ytmTransferEntrance.getIsinMicOid());
				String addDefCode = UnknownShareUtil.getAddDefCodeFromAddDefOid(ytmTransferEntrance.getAddDefOid());

				/**********
				 * TAHAHÜTNAME ve SERTİFİKA kontrolleri BASLA
				 **********/
				/* Issuer olarak işlemi giren AK ve IHR kurum alınır. */
				SP issuerMemberSP = UnknownShareUtil.getMemberByOid(ytmTransferEntrance.getIssuerMbrIdOid());
				UnknownShareUtil.getSecAddDef(addDefCode);
				/* ISIN ının ihraçcısı bulunur. */
				UnknownShareUtil.getSecIsinById(isinYTM).getAsString(PARAM_KEY_MBR_ID_OID);

				if (issuerMemberSP.getAsString(PARAM_KEY_MBR_TYPE_CODE).equals(KSPConstants.TAKAS)
						|| issuerMemberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.ARACI_KURULUS)) {
					/* AK veya TVS nin taahhütnamesi mevcut olmalıdır. */
					SP tempSP = new SP();
					tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					tempSP.put(PARAM_KEY_MEMBER_ID, issuerMemberSP.getAsString("MBR_ID"));
					SP retSP = ServiceExecuter.execute(tempSP);

					if (retSP.getAsString(PARAM_KEY_HAS_COMMITMENT).equals("0"))
						throw new KSPException(ErrorConstants.H092_errorCode, " Ek tanım kodu halka kapalı olmalıdır. ");

				}

				// Kupur döviz kontrolü
				UnknownShareUtil.getCurrenciesCodeFromOid(ytmTransferEntrance.getCurrencyOid());
				SP denom = UnknownShareUtil.getDenomination((ytmTransferEntrance.getOrderName() == null ? "" : ytmTransferEntrance.getOrderName()),
						(ytmTransferEntrance.getOrderGroup() == null ? "" : ytmTransferEntrance.getOrderGroup()), ytmTransferEntrance.getShareName().toString(),
						ytmTransferEntrance.getToBearerOrToName(), null, null, isinYTM, addDefCode, ytmTransferEntrance.getCurrencyOid(),
						ytmTransferEntrance.getStartSrNo(), ytmTransferEntrance.getEndSrNo());

				if (!denom.isEmpty() && denom.getSize(PARAM_KEY_LIST) > 0) {
					for (int trn = 0; trn < denom.getSize(PARAM_KEY_LIST); trn++) {
						if (!denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_DESTRUCTION_STAT).equals("N")) {
							throw new KSPException(ErrorConstants.H053_errorCode, "İmha Durumu : Hayır olmalıdır");
						}
						if (denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_DEMATERIALIZATION_STAT).equals("Y")) {
							throw new KSPException(ErrorConstants.H054_errorCode, "Kaydileşme Durumu: Hayır ya da Bilinmeyen olmalıdır");
						}
						if (!denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_PAYMENT_BAN_STAT).equals("N")) {
							throw new KSPException(ErrorConstants.H230_errorCode, "Oppose durumu: Normal olmalıdır");
						}
					}
				}
				else {
					throw new KSPException(ErrorConstants.H051_errorCode, "Başlangıç ve bitiş aralıklarına uygun kayıt bulunamadı");
				}

				/* TAKASBANK member_type olarak tanımlanmıştır. */
				if (!ytmTransferEntrance.getOpStat().equals(KSPConstants.BP_APPROVE) && opStat.equals(KSPConstants.BP_APPROVE)) {
					throw new KSPException(ErrorConstants.M073_errorCode, "FİZİKSELDEN_KAYDIYE_GECIS listesinde Kaydın durum kodu=ON olmalıdır");
				}

				if (!ytmTransferEntrance.getOpStat().equals(KSPConstants.BP_FIRST_ACCEPT) && opStat.equals(KSPConstants.BP_FIRST_ACCEPT)) {
					throw new KSPException(ErrorConstants.M089_errorCode, "FİZİKSELDEN_KAYDIYE_GECIS listesinde Kaydın durum kodu=KG olmalıdır");
				}

				String isin = UnknownShareUtil.getSecurityByOid(ytmTransferEntrance.getIsinMicOid()).getAsString(PARAM_KEY_ISIN);

				if (opStat.equals(KSPConstants.BP_FIRST_ACCEPT)) {
					SP tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.SECURITIES_UPDATE_DENOMINATION_US);
					tempSp.putAll(spin);
					tempSp.put(PARAM_KEY_ISIN_CODE, isin);
					tempSp.put(PARAM_KEY_ADD_DEF_CODE, UnknownShareUtil.getSecAddDefByOid(ytmTransferEntrance.getAddDefOid()).getAsString(PARAM_KEY_ADD_DEF_CODE));
					tempSp.put(PARAM_KEY_ADD_DEF_CODE_OID, ytmTransferEntrance.getAddDefOid());
					tempSp.put(PARAM_KEY_ILKSERINO, ytmTransferEntrance.getStartSrNo().toString());
					tempSp.put(PARAM_KEY_SONSERINO, ytmTransferEntrance.getEndSrNo().toString());
					tempSp.put(PARAM_KEY_SERIES, (ytmTransferEntrance.getOrderName() == null ? "" : ytmTransferEntrance.getOrderName()));
					tempSp.put(PARAM_KEY_SERIES_GROUP, (ytmTransferEntrance.getOrderGroup() == null ? "" : ytmTransferEntrance.getOrderGroup()));
					tempSp.put(PARAM_KEY_KUPUR, ytmTransferEntrance.getShareName());
					tempSp.put(PARAM_KEY_NOMINEE_BEARER, ytmTransferEntrance.getToBearerOrToName());
					tempSp.put(PARAM_KEY_PARABIRIMI, UnknownShareUtil.getCurrenciesCodeFromOid(ytmTransferEntrance.getCurrencyOid()));
					tempSp.put(PARAM_KEY_CURR_CODE_OID, ytmTransferEntrance.getCurrencyOid());

					ServiceExecuter.execute(tempSp);
				}

				String ytmTransferEntranceOpStat = "";
				if (opStat.equals(KSPConstants.BP_APPROVE))
					ytmTransferEntranceOpStat = KSPConstants.BP_FIRST_ACCEPT;
				else if (opStat.equals(KSPConstants.BP_FIRST_ACCEPT))
					ytmTransferEntranceOpStat = KSPConstants.BP_YTM_ACCEPT;
				else if (opStat.equals(KSPConstants.BP_YTM_ACCEPT))
					ytmTransferEntranceOpStat = KSPConstants.BP_REFUSE;
				
				EntityUtil.lockObjectWithNoWaitByServiceCall(ytmTransferEntrance, KSPConstants.MKKDS, ErrorConstants.M080_errorCode);

				ytmTransferEntrance.setOpStat(ytmTransferEntranceOpStat);
				ytmTransferEntrance.setUpdateDate(new MKKDateTime(true).toDateString());
				
				EntityUtil.saveOrUpdateEntity(ytmTransferEntrance);

				spin.put(PARAM_KEY_REF_NO, refNo);
			}

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderIndex), ErrorConstants._0000_errorCode,PARAM_KEY_CLEAN_RECORD);

		}
		catch (Exception e) {
			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(1), new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}

		return spin;
	}
	
	@MksService(serviceName = MksServiceEnum.BP48_DESTRUCTION)
	public SP processOrderDestructionBP48(SP spin) throws KSPException {
		
		int orderIndex = 1;
		try {			
			String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			BigDecimal refNo = new BigDecimal(spin.get(PARAM_KEY_REF_NO).toString());
			List<YtmTransferEntrance> list = getPhysicInformation(refNo);
			String isin = "";

			for (int i = 0; i < list.size(); i++) {
				orderIndex++;
				YtmTransferEntrance ytmTransferEntrance = list.get(i);
				String issuerMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
				String userCode = spin.getAsString(PARAM_KEY_SENDER);
				String messageType = spin.getAsString(PARAM_KEY_TYPE);
				String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);

				// Kullanıcı yetki kontrolü
				UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);

				// HR_Kontrol_utility
				isin = UnknownShareUtil.getIsinFromIsinMicOid(ytmTransferEntrance.getIsinMicOid());
				String addDefCode = UnknownShareUtil.getAddDefCodeFromAddDefOid(ytmTransferEntrance.getAddDefOid());

				SP denom = UnknownShareUtil.getDenomination((ytmTransferEntrance.getOrderName() == null ? "" : ytmTransferEntrance.getOrderName()),
						(ytmTransferEntrance.getOrderGroup() == null ? "" : ytmTransferEntrance.getOrderGroup()), ytmTransferEntrance.getShareName().toString(),
						ytmTransferEntrance.getToBearerOrToName(), null, null, isin, addDefCode, ytmTransferEntrance.getCurrencyOid(),
						ytmTransferEntrance.getStartSrNo(), ytmTransferEntrance.getEndSrNo());

				if (denom.isEmpty() || denom.getSize(PARAM_KEY_LIST) == 0) {
					throw new KSPException(ErrorConstants.BP025_errorCode);
				}
				else {
					Session session = HibernateUtil.getSession();
					for (int trn = 0; trn < denom.getSize(PARAM_KEY_LIST); trn++) {
						if (denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_DESTRUCTION_STAT).equals("Y")) 
							throw new KSPException(ErrorConstants.BP026_errorCode);
						
						Denomination denomination = session.get(Denomination.class, denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_OBJID));

						createDenLog(denomination, "P", userCode, spin.getAsString(PARAM_KEY_MSG_FUNCTION_OID), msgOid, KSPConstants.BP_YTM_ACCEPT);

						denomination.setDestructionStat("T");
						
						EntityUtil.saveOrUpdateEntity(denomination);
						
						ytmTransferEntrance.setOpStat(KSPConstants.BP_YTM_DESTRUCTION);
						EntityUtil.saveOrUpdateEntity(ytmTransferEntrance);
						createDenLog(denomination, "A", userCode, spin.getAsString(PARAM_KEY_MSG_FUNCTION_OID), msgOid, KSPConstants.BP_YTM_ACCEPT);
					}
				}
			}

			spin.put(PARAM_KEY_REF_NO, refNo);

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderIndex), ErrorConstants._0000_errorCode, PARAM_KEY_CLEAN_RECORD);

		}
		catch (Exception e) {
			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(1), new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	public static void createDenLog(Denomination den, String status, String mbrUserCode,
	        String msgFuncOid, String messageOid, String purpose) throws KSPException {
		
		try {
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
	public static void validatorRefuseBP48(SP spin) throws KSPException {
		if (StringUtils.isEmpty(spin.getAsString(UnknownShareConstants.ORDER_INDEX)))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_REF_NO)))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır");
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
	@MksService(serviceName = MksServiceEnum.BP48_REFUSE, validatorMethod = "validatorRefuseBP48")
	public SP processOrderRefuseBP48(SP spin) throws KSPException {		
	
		try {

			BigDecimal refNo = new BigDecimal(spin.get(PARAM_KEY_REF_NO).toString());

			List<YtmTransferEntrance> list = getPhysicInformation(refNo);
			int orderIndex = 0;
			for (int i = 0; i < list.size(); i++) {
				orderIndex++;
				YtmTransferEntrance ytmTransferEntrance = list.get(i);

				if (!ytmTransferEntrance.getOpStat().equals(KSPConstants.BP_APPROVE)) {
					throw new KSPException(ErrorConstants.M053_errorCode, "FİZİKSELDEN _KAYDIYE_GECIS listesinde Kaydın durum kodu=ON olmalıdır");
				}
				
				EntityUtil.lockObjectWithNoWaitByServiceCall(ytmTransferEntrance);
				
				ytmTransferEntrance.setOpStat(KSPConstants.BP_CANCEL);
				ytmTransferEntrance.setUpdateDate(new MKKDateTime(true).toDateString());

				EntityUtil.saveOrUpdateEntity(ytmTransferEntrance);
				
			}
			Session session = HibernateUtil.getSession();
			session.flush();
			
			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderIndex), ErrorConstants._0000_errorCode, PARAM_KEY_CLEAN_RECORD);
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
	@MksService(serviceName = MksServiceEnum.BP48_CANCEL_ACCEPT)
	public SP processOrderCancelAcceptBP48(SP spin) throws KSPException {		
		
		try {

			BigDecimal refNo = new BigDecimal(spin.get(PARAM_KEY_REF_NO).toString());

			List<YtmTransferEntrance> list = getPhysicInformation(refNo);
			
			int orderIndex = 0;
			for (int i = 0; i < list.size(); i++) {
				orderIndex++;
				YtmTransferEntrance ytmTransferEntrance = list.get(i);

				if (!ytmTransferEntrance.getOpStat().equals(KSPConstants.BP_CORRECTED)) {

					SP tempSp = new SP();
					tempSp.putAll(spin);

					String isin = UnknownShareUtil.getSecurityByOid(ytmTransferEntrance.getIsinMicOid()).getAsString(PARAM_KEY_ISIN);
					String addDefCode = UnknownShareUtil.getSecAddDefByOid(ytmTransferEntrance.getAddDefOid()).getAsString(PARAM_KEY_ADD_DEF_CODE);

					tempSp.put(PARAM_KEY_ISIN, isin);
					tempSp.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
					tempSp.put(PARAM_KEY_START_SERIAL_NO, ytmTransferEntrance.getStartSrNo().toString());
					tempSp.put(PARAM_KEY_END_SERIAL_NO, ytmTransferEntrance.getEndSrNo().toString());
					tempSp.put(PARAM_KEY_SERIES, (ytmTransferEntrance.getOrderName() == null ? "" : ytmTransferEntrance.getOrderName()));
					tempSp.put(PARAM_KEY_SERIES_GROUP, (ytmTransferEntrance.getOrderGroup() == null ? "" : ytmTransferEntrance.getOrderGroup()));
					tempSp.put(PARAM_KEY_KUPUR, ytmTransferEntrance.getShareName());
					tempSp.put(PARAM_KEY_NOMINEE_BEARER, ytmTransferEntrance.getToBearerOrToName());
					tempSp.put(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE, "1");
					tempSp.put(PARAM_KEY_CURRCODE, UnknownShareUtil.getCurrenciesCodeFromOid(ytmTransferEntrance.getCurrencyOid()));
					tempSp.put(PARAM_KEY_DEMATERIALIZATION_STAT, KSPConstants.HAYIR);

					SP temp = updateDenominationDematerializationStatUS(tempSp);

					if (temp.getAsString(PARAM_KEY_SONUC).equals(PARAM_KEY_HATA)) {
						throw new KSPException(ErrorConstants.H175_errorCode,
								"Kupür Döviz Kodu + Seri numarası + Tertibi + Tertib grubu + küpür + H/N sistemde tanımlı olmalıdır.");
					}

					UnknownShareUtil.getCurrenciesCodeFromOid(ytmTransferEntrance.getCurrencyOid());

					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION_US);
					tempSp.put(PARAM_KEY_ISIN_CODE, isin);
					tempSp.put(PARAM_KEY_SERIES, ytmTransferEntrance.getOrderName() == null ? "" : ytmTransferEntrance.getOrderName());
					tempSp.put(PARAM_KEY_SERIES_GROUP, ytmTransferEntrance.getOrderGroup() == null ? "" : ytmTransferEntrance.getOrderGroup());
					tempSp.put(PARAM_KEY_KUPUR, ytmTransferEntrance.getShareName().toString());
					tempSp.put(PARAM_KEY_NOMINEE_BEARER, ytmTransferEntrance.getToBearerOrToName());
					tempSp.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
					tempSp.put(PARAM_KEY_CURR_CODE_OID, ytmTransferEntrance.getCurrencyOid());
					tempSp.put(PARAM_KEY_ILKSERINO, ytmTransferEntrance.getStartSrNo().toString());
					tempSp.put(PARAM_KEY_SONSERINO, ytmTransferEntrance.getEndSrNo().toString());
					tempSp.put(PARAM_KEY_STAT_ALL, "");

					SP denom = ServiceExecuter.execute(tempSp);

					if (!denom.isEmpty() && denom.getSize(PARAM_KEY_LIST) > 0) {
						for (int trn = 0; trn < denom.getSize(PARAM_KEY_LIST); trn++) {
							if (denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_DESTRUCTION_STAT).equals("T"))
								throw new KSPException(ErrorConstants.BP032_errorCode, "Iptal edilecek kayıt imha edilmemiş olmalıdır.");
							if (!denom.getAsString(PARAM_KEY_LIST, trn, PARAM_KEY_PAYMENT_BAN_STAT).equals("N")) {
								throw new KSPException(ErrorConstants.H230_errorCode, "Oppose durumu: Normal olmalıdır");
							}
						}
					}
					else {
						throw new KSPException(ErrorConstants.H175_errorCode,
								"Kupür Döviz Kodu + Seri numarası + Tertibi + Tertib grubu + küpür + H/N sistemde tanımlı olmalıdır.");
					}
					
					EntityUtil.lockObjectWithNoWaitByServiceCall(ytmTransferEntrance);

					ytmTransferEntrance.setOpStat(KSPConstants.BP_REFUSE);
					ytmTransferEntrance.setUpdateDate(new MKKDateTime(true).toDateString());

					EntityUtil.saveOrUpdateEntity(ytmTransferEntrance);
				}
			}

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderIndex), ErrorConstants._0000_errorCode, PARAM_KEY_CLEAN_RECORD);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	private static void totalAmountControl(List<YtmTransferEntrance> list) throws KSPException {
		BigDecimal totalAmountReel = new BigDecimal(0);
		String kupurDoviz = "";

		for (int i = 0; i < list.size(); i++) {
			YtmTransferEntrance ytmTransferEntrance = list.get(i);
			kupurDoviz = UnknownShareUtil.getCurrenciesCodeFromOid(ytmTransferEntrance.getCurrencyOid());

			BigDecimal strSeriNo = ytmTransferEntrance.getStartSrNo();
			BigDecimal endSeriNo = ytmTransferEntrance.getEndSrNo();
			BigDecimal intStrEndSeriNo = (endSeriNo.subtract(strSeriNo)).add(BigDecimal.ONE);
			BigDecimal kupur = ytmTransferEntrance.getShareName();

			// YTL revision
			BigDecimal temp = intStrEndSeriNo.multiply(kupur);

			if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL) && temp.scale() > 4) {
					throw new KSPException(ErrorConstants.TM427_errorCode, "Adet sıfırdan sonra 4 hane olmalıdır.");
			}

			totalAmountReel = totalAmountReel.add(temp);
		}

		if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL) && totalAmountReel.scale() > 4) {
				throw new KSPException(ErrorConstants.TM427_errorCode, "Adet sıfırdan sonra 4 hane olmalıdır.");
		}
	}

	@SuppressWarnings("unchecked")
	private static void proceededQueuControl(long orderCount, String msgIdOid, BigDecimal msgSeqNo) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			Query<Integer> query = session.createQuery("select count(*) from MessageDetail log where log.msgIdOid = :msgIdOid and log.msgSeqNo = :msgSeqNo");

			query.setParameter(QUERY_PARAM_MSG_ID_OID, msgIdOid);
			query.setParameter(QUERY_PARAM_MSG_SEQ_NO, msgSeqNo);

			List<Integer> list = query.list();

			if (!list.isEmpty()) {
				long count = Long.parseLong(list.get(0).toString());
				if (count != orderCount)
					throw new KSPException(ErrorConstants.MF24_errorCode, "Sistem Hatası");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
	}

	@SuppressWarnings("unchecked")
	public static void isPhysicAmountConvenient(String series, String seriesGroup, String kupur, String strSeriNo, String endSeriNo, String nominOrBearer, String isinMicOid, String memOid)
			throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryString = new StringBuilder();
			queryString.append(" select re from YtmTransferEntrance as re ");
			queryString.append("  where re.opStat in(:opStat1,:opStat2,:opStat3) ");
			queryString.append("    and re.isinMicOid=:isinMicOid ");
			queryString.append("    and re.issuerMbrIdOid=:mbrIdOid ");
			queryString.append("    and re.recordStatus=:recordStatus ");
			queryString.append("    and re.shareName=:shareName ");
			queryString.append("    and re.toBearerOrToName=:toBearerOrToName ");
			queryString.append("    and ((re.startSrNo<=:startSerialno and re.endSrNo>=:startSerialno ) ");
			queryString.append("     or (re.startSrNo>=:startSerialno and re.endSrNo<=:endSerialno) ");
			queryString.append("     or (re.startSrNo<=:endSerialno and re.endSrNo>=:endSerialno) " );
			queryString.append("     or (re.startSrNo<=:startSerialno and re.endSrNo>=:endSerialno)) ");

			if ("".equals(seriesGroup) || null == seriesGroup)
				queryString.append("and re.orderGroup is null ");
			else
				queryString.append("and re.orderGroup=:orderGroup ");

			if ("".equals(series) || null == series)
				queryString.append("and re.orderName is null ");
			else
				queryString.append("and re.orderName=:orderName ");

			Query<YtmTransferEntrance> query = session.createQuery(queryString.toString());
			query.setParameter(QUERY_PARAM_OP_STAT1, KSPConstants.BP_YTM_ACCEPT);
			query.setParameter(QUERY_PARAM_OP_STAT2, KSPConstants.OP_STAT_GIRIS);
			query.setParameter(QUERY_PARAM_OP_STAT3, KSPConstants.OP_STAT_ONAY);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_MBR_ID_OID, memOid);
			
			if (!"".equals(seriesGroup) && null != seriesGroup)
				query.setParameter(QUERY_PARAM_ORDER_GROUP, seriesGroup);
			
			if (!"".equals(series) && null != series)
				query.setParameter(QUERY_PARAM_ORDER_NAME, series);
			
			query.setParameter(QUERY_PARAM_RECORD_STATUS, KSPConstants.STATUS_ACTIVE);
			query.setParameter(QUERY_PARAM_SHARE_NAME, new BigDecimal(kupur));
			query.setParameter(QUERY_PARAM_TO_BEARER_OR_TO_NAME, nominOrBearer);
			query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(strSeriNo));
			query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(endSeriNo));
			List<YtmTransferEntrance> it = query.list();
			if (!it.isEmpty())
				throw new KSPException(ErrorConstants.H073_errorCode, "Başlangıç seri no ile bitiş seri no'yu kontrol edip tekrar giriniz.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static SP getDenomination(String series, String seriesGroup, String kupur, String nominOrBearer,
			String isin, String currOid, BigDecimal startSeriNo, BigDecimal endSeriNo) throws KSPException {

		SP denominationSP = new SP();
		denominationSP.put(PARAM_KEY_ISIN_CODE, isin);
		denominationSP.put(PARAM_KEY_SERIES, series);
		denominationSP.put(PARAM_KEY_SERIES_GROUP, seriesGroup);
		denominationSP.put(PARAM_KEY_KUPUR, kupur);
		denominationSP.put(PARAM_KEY_NOMINEE_BEARER, nominOrBearer);
		denominationSP.put(PARAM_KEY_CURR_CODE_OID, currOid);
		denominationSP.put(PARAM_KEY_ILKSERINO, startSeriNo.toString());
		denominationSP.put(PARAM_KEY_SONSERINO, endSeriNo.toString());
		denominationSP.put(PARAM_KEY_STAT_ALL, "");

		return getDenominationUS(denominationSP);

	}

	@SuppressWarnings("unchecked")
	public static SP getDenominationUS(SP spin) throws KSPException {
				
		SP spout = new SP();

		try {
			
			if (!(spin.existsKey(PARAM_KEY_ISIN_CODE) && spin.existsKey(PARAM_KEY_SERIES) && spin.existsKey(PARAM_KEY_SERIES_GROUP) &&
					spin.existsKey(PARAM_KEY_KUPUR) && spin.existsKey(PARAM_KEY_NOMINEE_BEARER) && spin.existsKey(PARAM_KEY_CURR_CODE_OID))) {
				
				MkkLogger.log(MkkLevel.INFO,"getDenominationUS!! isinCode, series, seriesGroup, kupur, nomineeBearer, currCodeOid parametrelerinde eksiklik olduğu için işlem yapılmamıştır");
				return spout;
			}

			Session session = HibernateUtil.getSession();
			
			
			StringBuilder queryStringBuilder = new StringBuilder();
			queryStringBuilder.append("select dem");
			queryStringBuilder.append("  from Denomination as dem,");
			queryStringBuilder.append("       Isin as isin,");
			queryStringBuilder.append("       SecAdditionalDef as sad ");
			queryStringBuilder.append(" where dem.isin =isin.objid and ");
			queryStringBuilder.append("       isin.isin=:isin and ");
			if (spin.getAsString(PARAM_KEY_SERIES).equals(""))
				queryStringBuilder.append("dem.series is null and ");
			else
				queryStringBuilder.append("dem.series =:series and ");

			if (spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(""))
				queryStringBuilder.append("dem.seriesGroup is null and ");
			else
				queryStringBuilder.append("dem.seriesGroup =:seriesGroup and ");

			queryStringBuilder.append("dem.kupur =:kupur and ");
			queryStringBuilder.append("dem.nomineeBearer=:nomineeBearer and ");

			if (spin.existsKey(PARAM_KEY_DIVIDENT_COUPON))
				queryStringBuilder.append("dem.dividentCouponno=:dividentCouponno and ");
			if (spin.existsKey(PARAM_KEY_PREEMPTIVE_COUPON))
				queryStringBuilder.append("dem.preemptiveCouponno=:preemptiveCouponno and ");

			queryStringBuilder.append("dem.secAdditionalDef=sad.objid and ");
			queryStringBuilder.append("dem.currCode=:currCode ");

			// BP12'den gelen bir parametre
			if (!spin.existsKey(PARAM_KEY_STAT_ALL))
				queryStringBuilder.append(" and ( dem.dematerializationStat=:demStat1 or dem.dematerializationStat=:demStat2)");

			if (spin.existsKey(PARAM_KEY_ILKSERINO) && spin.existsKey(PARAM_KEY_SONSERINO)) {
				if (spin.getAsString(PARAM_KEY_ILKSERINO).trim().length() > 0) {
					if (spin.getAsString(PARAM_KEY_SONSERINO).trim().length() > 0) {
						// ilk seri no ve son seri no girildiyse
						queryStringBuilder.append(" and ((dem.startSerialno <=:startSerialno  and dem.endSerialno >=:startSerialno) ");
						queryStringBuilder.append("  or (dem.startSerialno <=:endSerialno     and dem.endSerialno >=:endSerialno) ");
						queryStringBuilder.append("  or (dem.startSerialno >=:startSerialno   and dem.endSerialno <=:endSerialno) ");
						queryStringBuilder.append("  or (dem.startSerialno <=:startSerialno   and dem.endSerialno >=:endSerialno))");
					}
					else {
						// ilk seri no girildiyse, son seri no boşsa
						queryStringBuilder.append(" and ((dem.startSerialno <=:startSerialno  and dem.endSerialno >=:startSerialno) ");
						queryStringBuilder.append("or (dem.startSerialno >=:startSerialno)) ");
					}
				}
				else if (spin.getAsString("SONSERINO").trim().length() > 0) {
					// ilk seri no boş, son seri no girilmiş
					queryStringBuilder.append(" and ((dem.startSerialno <=:endSerialno  and dem.endSerialno >=:endSerialno) ");
					queryStringBuilder.append("or (dem.endSerialno <=:endSerialno)) ");
				}
			}			
			
			queryStringBuilder.append("order by dem.startSerialno asc ");
			
			Query<Denomination> query = session.createQuery(queryStringBuilder.toString());
			query.setParameter("isin", spin.getAsString(PARAM_KEY_ISIN_CODE));

			if (!spin.getAsString(PARAM_KEY_SERIES).equals(""))
				query.setParameter("series", spin.getAsString(PARAM_KEY_SERIES));

			if (!spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(""))
				query.setParameter("seriesGroup", spin.getAsString(PARAM_KEY_SERIES_GROUP));

			query.setParameter("kupur", new BigDecimal(spin.getAsString(PARAM_KEY_KUPUR)));
			query.setParameter("nomineeBearer", spin.getAsString(PARAM_KEY_NOMINEE_BEARER));

			if (spin.existsKey(PARAM_KEY_DIVIDENT_COUPON))
				query.setParameter("dividentCouponno", new BigDecimal(spin.getAsString(PARAM_KEY_DIVIDENT_COUPON)));

			if (spin.existsKey(PARAM_KEY_PREEMPTIVE_COUPON))
				query.setParameter("preemptiveCouponno", new BigDecimal(spin.getAsString(PARAM_KEY_PREEMPTIVE_COUPON)));

			query.setParameter("currCode", spin.getAsString(PARAM_KEY_CURR_CODE_OID));

			if (!spin.existsKey(PARAM_KEY_STAT_ALL)) {
				query.setParameter("demStat1", "U");
				query.setParameter("demStat2", "N");
			}

			if (spin.existsKey(PARAM_KEY_ILKSERINO) && spin.existsKey(PARAM_KEY_SONSERINO)) {
				if (spin.getAsString(PARAM_KEY_ILKSERINO).trim().length() > 0) {
					if (spin.getAsString(PARAM_KEY_SONSERINO).trim().length() > 0) {
						query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_ILKSERINO)));
						query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_SONSERINO)));
					}
					else {
						query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_ILKSERINO)));
					}
				}
				else if (spin.getAsString(PARAM_KEY_SONSERINO).trim().length() > 0) {
					query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_SONSERINO)));
				}
			}			
			
			List<Denomination> list = query.list();
			
			for (int i = 0; list.size() > 1 && i < list.size() - 1; i++) {
				Denomination den1 = list.get(i);
				Denomination den2 = list.get(i + 1);
				if (den1.getEndSerialno().add(new BigDecimal(1)).compareTo(den2.getStartSerialno()) != 0)
					return spout;
			}

			if (!list.isEmpty()) {
				Denomination denF = list.get(0);
				Denomination denL = list.get(list.size() - 1);
				if (denF.getStartSerialno().compareTo(new BigDecimal(spin.getAsString(PARAM_KEY_ILKSERINO))) > 0 || denL.getEndSerialno().compareTo(new BigDecimal(spin.getAsString(PARAM_KEY_SONSERINO))) < 0)
					return spout;
			}

			for (int i = 0; i < list.size(); ++i) {
				Denomination dem = list.get(i);
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID, dem.getObjid());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_CODE, dem.getIsin());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SERIES, dem.getSeries());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SERIES_GROUP, dem.getSeriesGroup());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_KUPUR, dem.getKupur().toString());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ILKSERINO, dem.getStartSerialno().toString());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SONSERINO, dem.getEndSerialno().toString());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_PARABIRIMI, dem.getCurrCode());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE_OID, dem.getSecAdditionalDef());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DESTRUCTION_STAT, dem.getDestructionStat());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DEMATERIALIZATION_STAT, dem.getDematerializationStat());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_PAYMENT_BAN_STAT, dem.getPaymentBanStat());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_PAYMENT_BAN_STAT_DESC, dem.getPaymentBanStatDesc());
				HibernateUtil.evict(dem);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * 
	 * @param 	refNo
	 * @return
	 * @throws	 KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<YtmTransferEntrance> getPhysicInformation(BigDecimal refNo) throws KSPException {
				
		try {
			Session session = HibernateUtil.getSession();
			
			Query<YtmTransferEntrance> query = session.createQuery("select re from YtmTransferEntrance as re where re.refNo=:refNo ");
			query.setParameter("refNo", refNo);
			List<YtmTransferEntrance> ytmTransferEntranceList = query.list();
			if (ytmTransferEntranceList.isEmpty()) 
				throw new KSPException(ErrorConstants.M002_errorCode, "Mesaj referans numarası sistemde tanımlı olmalıdır.");
			
			return ytmTransferEntranceList;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return  new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	public static void compareCouponNo(String isin, BigDecimal dividentCoupon, BigDecimal preemptiveCoupon, String temettuEksikKupon, String temettuFazlaKupon,
			String yenipayEksikKupon, String yenipayFazlaKupon) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			
			Query<Denomination> query = session.createQuery("select dem from Denomination as dem, Isin as isn where isn.objid=dem.isin and isn.isin=:isin and dem.destructionStat='N'  ");

			query.setParameter("isin", isin);

			List<Denomination> list = query.list();
			if (!list.isEmpty()) {
				Denomination dem = list.get(0);
				if (dem.getDividentCouponno().compareTo(dividentCoupon) != 0 && StringUtils.isBlank(temettuEksikKupon) && StringUtils.isBlank(temettuFazlaKupon))
					throw new KSPException(ErrorConstants.BP035_errorCode, "Temettü kupon verisi sistemden farklıdır; eksik veya fazla kupon tanımı yapınız");

				if (dem.getPreemptiveCouponno().compareTo(preemptiveCoupon) != 0 && StringUtils.isBlank(yenipayEksikKupon) && StringUtils.isBlank(yenipayFazlaKupon))
					throw new KSPException(ErrorConstants.BP036_errorCode, "Rüçhan kupon verisi sistemden farklıdır; eksik veya fazla kupon tanımı yapınız");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	@SuppressWarnings("unchecked")
	private void controlCouponNo(String isin, String divCouponNo, String priCouponNo) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();

			Query<Denomination> query = session.createQuery("select dem from Denomination as dem, Isin as isn where isn.objid=dem.isin and isn.isin=:isin and dem.destructionStat='N'  ");

			query.setParameter("isin", isin);
			query.setMaxResults(1);
			Denomination dem = query.list().get(0);
			
			if(dem != null) {
				if (!dem.getDividentCouponno().toString().equals(divCouponNo)) {
					throw new KSPException(ErrorConstants.BP037_errorCode, "Temettü kupon verisi sistemden farklıdır.");
				}

				if (!dem.getPreemptiveCouponno().toString().equals(priCouponNo)) {
					throw new KSPException(ErrorConstants.BP038_errorCode, "Yeni pay kupon verisi sistemden farklıdır.");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	public SP updateDenominationDematerializationStatUS(SP spin) throws KSPException {
		SP spout = new SP();		

		try {

			String isin              = spin.get(PARAM_KEY_ISIN).toString();
			BigDecimal startSerialNo = spin.get(PARAM_KEY_START_SERIAL_NO).toBigDecimal();
			BigDecimal endSerialNo   = spin.get(PARAM_KEY_END_SERIAL_NO).toBigDecimal();
			String series            = spin.get(PARAM_KEY_SERIES).toString();
			String seriesGroup       = spin.get(PARAM_KEY_SERIES_GROUP).toString();
			BigDecimal kupur         = spin.get(PARAM_KEY_KUPUR).toBigDecimal();
			String nomineeBearer     = spin.get(PARAM_KEY_NOMINEE_BEARER).toString();
			String dividentKuponNo   = "";
			String preemptiveKuponNo = "";
			
			if (!spin.existsKey(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE) && !spin.getAsString(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE).equals("1")) {
				dividentKuponNo = spin.get(PARAM_KEY_DIVIDENT_COUPON_NO).toString();
				preemptiveKuponNo = spin.get(PARAM_KEY_PREEMPTIVE_COUPON_NO).toString();
			}
			
			String paraBirimi = spin.get(PARAM_KEY_CURRCODE).toString();
		
			StringBuilder queryStr = new StringBuilder();
			queryStr.append(" select  dem");
			queryStr.append("   from  Denomination as dem, Currency as cur, Isin as isin, SecAdditionalDef as sad ");
			queryStr.append("  where  dem.isin =isin.objid  ");
			queryStr.append("    and  isin.isin=:isin ");
			queryStr.append("    and  dem.secAdditionalDef=sad.objid ");
			queryStr.append("    and  dem.startSerialno >= :startSerialno ");
			queryStr.append("    and  dem.endSerialno <= :endSerialno ");

			if (!series.equals("") && !seriesGroup.equals("")) {
				queryStr.append("and dem.series=:series ");
				queryStr.append("and dem.seriesGroup=:seriesGroup ");
			}
			else if (!series.equals("") && seriesGroup.equals("")) {
				queryStr.append("and dem.series=:series ");
				queryStr.append("and dem.seriesGroup is null ");
			}
			else if (series.equals("") && !seriesGroup.equals("")) {
				queryStr.append("and dem.seriesis null ");
				queryStr.append("and dem.seriesGroup=:seriesGroup ");
			}
			else if (series.equals("") && seriesGroup.equals("")) {
				queryStr.append("and dem.seriesis null ");
				queryStr.append("and dem.seriesGroup is null ");
			}

			queryStr.append("    and dem.kupur=:kupur ");
			queryStr.append("    and dem.nomineeBearer=:nomineeBearer ");
			if (!spin.existsKey(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE) && !spin.getAsString(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE).equals("1")) {
				queryStr.append("and dem.dividentCouponno=:dividentCouponno ");
				queryStr.append("and dem.preemptiveCouponno=:preemptiveCouponno ");
			}
			queryStr.append("    and cur.currencyCode=:currCode ");
			queryStr.append("    and dem.currCode=cur.objid ");
			queryStr.append("    and dem.dematerializationStat = 'T' ");
			
			Session session = HibernateUtil.getSession();

			Query<Denomination> query = session.createQuery(queryStr.toString());

			query.setParameter("isin", isin);
			query.setParameter(QUERY_PARAM_START_SERIAL_NO, startSerialNo);
			query.setParameter(QUERY_PARAM_END_SERIAL_NO, endSerialNo);
			
			if (!series.equals(""))
				query.setParameter("series", series);
			if (!seriesGroup.equals(""))
				query.setParameter("seriesGroup", seriesGroup);
			
			query.setParameter("kupur", kupur);
			query.setParameter("nomineeBearer", nomineeBearer);
			
			if (!spin.existsKey(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE) && !spin.getAsString(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE).equals("1")) {
				query.setParameter("dividentCouponno", dividentKuponNo);
				query.setParameter("preemptiveCouponno", preemptiveKuponNo);
			}
			query.setParameter("currCode", paraBirimi);

			int recordCount = 0;
			
			List<Denomination> demList = query.list();
			for(Denomination dem: demList){
				EntityUtil.lockObjectWithNoWaitByServiceCall(dem);
				dem.setDematerializationStat(spin.getAsString(PARAM_KEY_DEMATERIALIZATION_STAT));
			
				EntityUtil.saveOrUpdateEntity(dem);
				
				recordCount++;
			}
			session.flush();
			
			if (recordCount == 0)
				spout.put(PARAM_KEY_SONUC, PARAM_KEY_HATA);
			else
				spout.put(PARAM_KEY_SONUC, PARAM_KEY_TAMAM);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}
	
}