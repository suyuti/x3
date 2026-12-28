package tr.com.mkk.ksp.mutualfund;

import java.math.BigDecimal;
import java.util.Date;

import org.hibernate.Session;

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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MutualFund)
public class YF22 {

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan Yatırım Fonu Satılabilir Pay Artırım bilgilerinin doğruluğunu kontrol ederek veritabanına ilgili
	 * kıymet için pay artırma işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan Yatırım Fonu Satılabilir Pay Artırım bilgilerini içeren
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
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionCode(SP) Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot(servis ismi :
	 *      MKK_INST_FIND_INST_CODE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getMbrAccByClassAndCode(SP) Üye ve hesap sınıfı ile ilgili hesabın objid'sini çeken metot(servis ismi : ACCOUNT_GET_MBRACC_BY_CLASS)
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromCode(SP) Alt hesap numarasına göre objid'sini çeken metot(servis ismi : GET_SUBACCOUNT_FROM_CODE)
	 * @see tr.com.mkk.ksp.instruction.OR10#createInstruction(SP) Gönderilen bilgilere ait talimatı oluşturup s,steme kaydeden metot(servis ismi : MKK_INST_CREATE_INSTRUCTION)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      ACCESS_CONTROL_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#updateIsinCapital(SP) İlgili ISIN'in kapital bilgisini güncelleyen metot(servis ismi : SECURITIES_UPDATE_ISIN_CAPITAL)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_SHARE_AMOUNT_CHANGE_ENTRY)
	public SP processOrder_SHARE_AMOUNT_CHANGE_ENTRY(SP spin) throws KSPException {
		Session session = null;
		try {

			MfundCptIncreases mutualFund = new MfundCptIncreases();

			String relatedMessage = spin.getAsString(MutualFundConstants.LBL_MESSAGE_ID);
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			// String messageType = spin.getAsString(YFConstants.LBL_TYPE);
			// String messagePurpose =
			// spin.getAsString(YFConstants.LBL_PURPOSE);

			String isin = spin.getAsString(MutualFundConstants.LBL_ISIN);
			String mic = spin.getAsString(MutualFundConstants.LBL_MIC);
			SP isinBag = MutualFundUtil.getSecurityByIsinMic(isin, mic);
			String isinMicOid = isinBag.getAsString(MutualFundConstants.LBL_ISIN_MIC_OID);
			String addDef = spin.getAsString(MutualFundConstants.LBL_EKTANIM);
			String addDefOid = MutualFundUtil.getSecAddDefById(addDef).getAsString(MutualFundConstants.LBL_ADD_DEF_OID);
			String mbrIdOid = MutualFundUtil.getMemberById(spin.getAsString("MEMBER_ID")).getAsString("MBR_OID");
			if (MutualFundUtil.isExistMfundCptIncreasesEntryByIsinMicOid(isinMicOid).get("EXIST").toBoolean())
				throw new KSPException(ErrorConstants.YF34_errorCode);

			// Değişim yapılan Tarih Güncel tarihten büyük eşit olmalıdır. Hata
			// Kodu: “T037”
			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(spin.getAsString(MutualFundConstants.LBL_TARIH)), new MKKDateTime(true))) {
				throw new KSPException(ErrorConstants.T037_errorCode, "");
			}

			if (isinBag.getAsString("SEC_STAT").equals(MutualFundConstants.ISIN_SECURITY_PASSIVE)
					&& spin.getAsString("ISLEM_TURU").equals("ARTTIRIM"))
				throw new KSPException(ErrorConstants.YF69_errorCode);
			// ISIN kodu yatırım fonuna ait olmalıdır. Hata Kodu =“H025”
			SP isFon = new SP();
			isFon.put(MutualFundConstants.LBL_ISIN, isin);
			if (MutualFundUtil.isIsinFonDefined(isFon).getAsString(MutualFundConstants.LBL_EXIST).equals(MutualFundConstants.VAL_FALSE)) {
				throw new KSPException(ErrorConstants.H025_errorCode, "");
			}

			String exportMember = MutualFundUtil.getSecIsin(isin).getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			String exportMbrId = MutualFundUtil.getMemberByOid(exportMember).getAsString(MutualFundConstants.LBL_MBR_ID);

			// --------------------------------------------------------------------------------------------------
			// MKK kullanıcısı MKK ile bağlandığında mesaj bazında yetkisi varsa
			// tüm kurumlar için işlem yapabilecektir
			// --------------------------------------------------------------------------------------------------
			SP userCodeSP = MutualFundUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(userCode);
			String userMbr = "";
			if (null != userCodeSP && !userCodeSP.isEmpty()) {
				String userMbrOid = userCodeSP.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
				SP memberSP = MutualFundUtil.getMemberByOid(userMbrOid);

				if (null != memberSP && !memberSP.isEmpty())
					userMbr = memberSP.getAsString(MutualFundConstants.LBL_MBR_ID);
				else
					MkkLogger.log(MkkLevel.INFO, "Üye kodu tanımlı değil.");
			}
			else
				MkkLogger.log(MkkLevel.INFO, "Kullanıcı kodu tanımlı değil.");

			// Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			// parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			// edilir. Hata kodu = "MY04”
			SP authBag;
			if (KSPConstants.MKK_CODE.equals(userMbr))
				authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, userMbr, KSPConstants.YATIRIM_FONU,
						MutualFundConstants.PURPOSE_SHARE_AMOUNT_CHANGE_ENTRY);
			else
				authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, exportMbrId, KSPConstants.YATIRIM_FONU,
						MutualFundConstants.PURPOSE_SHARE_AMOUNT_CHANGE_ENTRY);

			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode);
			}
			BigDecimal amount = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ADET));
			if (amount.compareTo(amount.abs()) != 0)
				throw new KSPException(ErrorConstants.TM365_errorCode, "");

			BigDecimal prevAmount = null;
			if (spin.getAsString("ISLEM_TURU").equals("ARTTIRIM")) {
				// Artırılacak pay adedi ile ISIN’ın beher hisse değeri çarpımı
				// sonucu bulunacak sermaye artırım tutarı, ISIN’ın mevcut
				// sermayesi ile Kayıtlı sermaye tavanı arasındaki farktan küçük
				// veya eşit olmalıdır. Hata Kodu=”YF24”
				BigDecimal capital;
				SP capitalControl = MutualFundUtil.getSecIsin(isin);

				BigDecimal regValue = new BigDecimal(capitalControl.getAsString(MutualFundConstants.LBL_REG_VALUE));

				capital = new BigDecimal(capitalControl.getAsString(MutualFundConstants.LBL_CAPITAL));

				prevAmount = capital;
				prevAmount = prevAmount.divide(regValue, BigDecimal.ROUND_UP);
			}
			else if (spin.getAsString("ISLEM_TURU").equals("AZALTIM")) {
				String ihrcMbrOid = MutualFundUtil.getMemberById(spin.getAsString("IHRC_MEMBER")).getAsString("MBR_OID");
				BigDecimal satPay = MutualFundUtil.getPoolBalance(ihrcMbrOid, isinMicOid, addDefOid);
				if (amount.compareTo(satPay) == 1)
					throw new KSPException(ErrorConstants.YF04_errorCode, "");

				// Azaltılacak pay adedi ile beher hisse değerinin çarpımı
				// sonucu bulunacak sermaye azaltım tutarı,ISIN’ın mevcut
				// sermayesinden büyük olmamalıdır. Hata Kodu=”YF25”
				BigDecimal capital;
				BigDecimal shareValue;
				BigDecimal lastValue;
				SP capitalControl = MutualFundUtil.getSecIsin(isin);

				BigDecimal regValue = new BigDecimal(capitalControl.getAsString(MutualFundConstants.LBL_REG_VALUE));

				capital = new BigDecimal(capitalControl.getAsString(MutualFundConstants.LBL_CAPITAL));
				prevAmount = capital;
				prevAmount = prevAmount.divide(regValue, BigDecimal.ROUND_UP);
				shareValue = new BigDecimal(capitalControl.getAsString(MutualFundConstants.LBL_REG_VALUE));
				lastValue = capital.subtract(shareValue.multiply(amount));
				if (lastValue.signum() < 0) {
					throw new KSPException(ErrorConstants.YF25_errorCode);
				}
			}

			session = HibernateUtil.getSession();

			// String today = MKKDateTimeUtil.formatAsDateTimeDot();
			Date today = new MKKDateTime().getDateTime();

			String referencedMessage = MutualFundUtil.getMessageById(relatedMessage).getAsString(MutualFundConstants.LBL_MESSAGE_OID);
			mutualFund.setAddDefCodeOid(addDefOid);
			if (spin.getAsString("ISLEM_TURU").equals("ARTTIRIM"))
				mutualFund.setBsFlag(KSPConstants.MF_SHARE_INCREASE);
			else if (spin.getAsString("ISLEM_TURU").equals("AZALTIM"))
				mutualFund.setBsFlag(KSPConstants.MF_SHARE_DECREASE);
			mutualFund.setIncDate(today);
			mutualFund.setIsinMicOid(isinMicOid);
			mutualFund.setMfIncAmount(amount);
			mutualFund.setMfPrevAmount(prevAmount);
			mutualFund.setMsgIdOid(referencedMessage);
			mutualFund.setMsgSeqNo(new BigDecimal(1));
			mutualFund.setRecordStatus(MutualFundConstants.A_FLAG);
			mutualFund.setOpStat("GR");
			mutualFund.setOpReason(spin.get("ARTAZALNEDENI").toString());
			mutualFund.setExplanation(spin.get("ACIKLAMA").toString());
			mutualFund.setMbrIdOid(mbrIdOid);

			session.saveOrUpdate(mutualFund);
			session.flush();

			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
			spin.put("ORDER_INDEX", mutualFund.getMsgSeqNo());
			ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

}