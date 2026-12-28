package tr.com.mkk.ksp.mutualfund;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsList;
import tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Yatırım fonları işlemleri kapsamında yer alan "Yatırım Fonu Giriş" ekranının fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author buner
 * @version v1.0 01.10.2004, v1.1 27.10.2004
 */
@Component(name = MksComponent.MutualFund)
public class YF10 {

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanına kaydetme işlemini
	 * gerçekleştiren metot. Girişi yapanın yetki seviyesine göre yatırım fonu onay aşamalarını tetikler.
	 * 
	 * @param spin Ekrandan gelen Yatırım Fonu Giriş bilgilerini karşılayan metottan gelen ve yatırım fonu giriş bilgileri için gerekli bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP
	 *            SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams Katılma Belgeleri Genel Parametre tipindeki nesne.
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromCode(SP) Alt hesap numarasına göre objid'sini çeken metot(servis ismi : GET_SUBACCOUNT_FROM_CODE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#validateMember(SP) Gönderilen üye bilgilerine göre o üyenin geçerliliğini kontrol edip ilgili üyeye ait objid'yi ve kodu çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Ekranı kullanmakta olan üyenin bilgilerini sistemden çeken metot(servis ismi : ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#validateAccount(SP) Gönderilen hesap bilgilerine göre o hesabın geçerliliğini kontrol edip ilgili hesaba ait bilgileri çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_ACCOUNT)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#isIsinFonDefined(SP) Gönderilen isin bilgisinin yatırım fonu olup olmadığının bilgisini çeken metot(servis ismi :
	 *      SECURITIES_IS_ISIN_FON_DEFINED)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateAddDefCode(SP) Gönderilen ek tanım bilgilerine göre o ek tanımın geçerliliğini kontrol edip ilgili ek tanıma ait bilgileri
	 *      çeken metot(servis ismi : SECURITIES_VALIDATE_SEC_ADDEF)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) Ekrandan girilen kıymet bilgisini sistemden çeken metot(servis ismi : SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getIsin(SP) Ekrandan girilen ISIN bilgisini sistemden çeken metot(servis ismi : SECURITIES_GET_ISIN)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderApprove(SP) Yatırım fonu giriş bilgilerinin onay sürecinin gerçekleştirildiği metot
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_SAVE)
	public SP processOrderNewMf(SP spin) throws KSPException {
		
		String msgOID     = "";
		String sendRef    = "";
		String sendMember = "";
		String purpose    = "";
		String seqNo      = "";
		String userType    = "";
		try {
			msgOID     = spin.getAsString(MutualFundConstants.LBL_MESSAGE_OID);
			sendRef    = spin.getAsString(MutualFundConstants.LBL_SENDER_REFERENCE);
			sendMember = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			purpose    = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
			seqNo      = spin.existsKey(MutualFundConstants.LBL_ORDER_INDEX) ? spin.getAsString(MutualFundConstants.LBL_ORDERNO_LC) : "";
			userType   = spin.existsKey(PARAM_KEY_SENDER_TYPE) ? spin.getAsString(PARAM_KEY_SENDER_TYPE) : "";

			Session session = HibernateUtil.getSession();
			BigDecimal orderNo = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDERNO_LC));
			String msgOid = spin.getAsString(MutualFundConstants.LBL_MESSAGE_OID);
			MfundBsList mfList = new MfundBsList();
			MKKDateTime valorDate = null;
			MKKDateTime mPD = null;
			String mbrProcDate = spin.getAsString("MBR_PROC_DATE");
			try {
				mPD = new MKKDateTime(mbrProcDate);
				if (MKKDateTimeUtil.isAfterDate(mPD, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.T098_errorCode);				
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.T098_errorCode);
			}
			try {
				valorDate = new MKKDateTime(spin.get(MutualFundConstants.LBL_VALORDATE_LC).toString());
				if (MKKDateTimeUtil.isBeforeDate(valorDate, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.T029_errorCode);				
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.T029_errorCode);
			}
			String investorAccNo = spin.get(MutualFundConstants.LBL_INV_ACCNO).toString();
			try {
				MutualFundUtil.getSubAccountFromCode(spin.get(MutualFundConstants.LBL_INV_SUB_ACCNO).toString());
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.Y156_errorCode);
			}
			String investorSubAccNo = KSPConstants.SERBEST; 
			String subAccOid = MutualFundUtil.getSubAccountFromCode(investorSubAccNo).getAsString(MutualFundConstants.LBL_SUBACCOID_LC);
			String mic = spin.get(MutualFundConstants.LBL_MIC).toString();
			String isin = spin.get(MutualFundConstants.LBL_ISIN).toString();
			String secAddDefCode = spin.get(MutualFundConstants.LBL_EK_TANIM).toString();
			String[] mfAddDefCodeList = CacheUtil.getGeneralParamValue(KSPConstants.GP_MF_ADD_DEF_CODE_LIST, "A,A1,A2").trim().split(",");
			
			if (!(ArrayUtils.contains(mfAddDefCodeList, secAddDefCode)))
				throw new KSPException(ErrorConstants.H406_errorCode);

			BigDecimal amount = null;
			try {
				amount = new BigDecimal(spin.get(MutualFundConstants.LBL_AMOUNT_LC).toString());
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.TM365_errorCode, "");
			}
			if (amount.signum() <= 0)
				throw new KSPException(ErrorConstants.YF28_errorCode, "");
			
			String investorMember = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String bsFlag = spin.get(MutualFundConstants.LBL_PUR_TRA).toString();
			if (!bsFlag.equals(MutualFundConstants.B_FLAG) && !bsFlag.equals(MutualFundConstants.S_FLAG))
				throw new KSPException(ErrorConstants.YF27_errorCode, "");
			
			String ctransFlag = MutualFundConstants.N_FLAG;
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String messageType = spin.getAsString(MutualFundConstants.LBL_TYPE);
			String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
			// Üye Geçerlilik kontrolu yapılır.
			SP tmpMbr = new SP();
			tmpMbr.put(MutualFundConstants.LBL_USER_TYPE, userType);
			tmpMbr.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpMbr.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_NEW_MF);
			tmpMbr.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpMbr.put(MutualFundConstants.LBL_MIC_CODE, mic);
			tmpMbr.put(MutualFundConstants.LBL_MEMBER_ID, investorMember);
			SP member = MutualFundUtil.validateMember(tmpMbr);
			String mbrOid = member.getAsString(MutualFundConstants.LBL_MBR_OID);
			MutualFundUtil.getMemberByOid(mbrOid);
			// Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			// parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata kodu = "MY04”
			// Mesaj Kodu : Fon Alım/Satım, Üye Kodu : Alım-Satım Talebi Yapan Üye Kodu, İşlev:Giriş
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_NEW_MF);
			if (authBag.isEmpty()) 
				throw new KSPException(ErrorConstants.MY04_errorCode);
			
			String addDefOid = MutualFundUtil.getSecAddDefById(secAddDefCode).getAsString(MutualFundConstants.LBL_ADD_DEF_OID);
			// Hesap Geçerlilik kontrolu yapılır.
			SP tmpAcc = new SP();
			tmpAcc.put(MutualFundConstants.LBL_USER_TYPE, userType);
			tmpAcc.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAcc.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_NEW_MF);
			tmpAcc.put(MutualFundConstants.LBL_SEND_OR_RECEIVE,	bsFlag.equals(MutualFundConstants.S_FLAG) ? MutualFundConstants.S_FLAG : MutualFundConstants.R_FLAG);
			tmpAcc.put(MutualFundConstants.LBL_ACC_NO, investorAccNo);
			tmpAcc.put(MutualFundConstants.LBL_MEMBER_ID, investorMember);
			MutualFundUtil.validateAccount(tmpAcc);
			SP invAccNoSP = MutualFundUtil.getAccountById(investorMember, investorAccNo);
			String invAccNoOid = invAccNoSP.getAsString(MutualFundConstants.LBL_ACC_OID);
			// ISIN-MIC Geçerlilik kontrolu yapılır.
			MutualFundUtil.validateISIN(isin, mic, MutualFundConstants.BLANK, messageType, messagePurpose);
			// ISIN kodu yatırım fonuna ait olmalıdır. Hata Kodu =“H025”
			SP isFon = new SP();
			isFon.put(MutualFundConstants.LBL_ISIN, isin);
			if (MutualFundUtil.isIsinFonDefined(isFon).getAsString(MutualFundConstants.LBL_EXIST).equals(MutualFundConstants.VAL_FALSE))
				throw new KSPException(ErrorConstants.H025_errorCode, "");			

			// |YF48 |Hesap FONDEPO(Hesap Sınıfı: 31) ise kıymet türü F19-likit
			// fon olmalıdır.|
			SP isinSP = MutualFundUtil.getSecIsin(isin);
			if (StringUtils.equals(invAccNoSP.getAsString("ACC_CLASS"), KSPConstants.FON_DEPO_HESABI)
					&& !(StringUtils.equals(isinSP.getAsString("DET_CLASS_CODE"), MutualFundConstants.LIKIT_FON)
					|| StringUtils.equals(isinSP.getAsString("DET_CLASS_CODE"), MutualFundConstants.PARA_PIYASASI_FONU)))
				throw new KSPException(ErrorConstants.YF48_errorCode);			

			// Ek Tanım Geçerlilik kontrolu yapılır.
			SP tmpAdc = new SP();
			tmpAdc.put(MutualFundConstants.LBL_ADD_DEF_CODE, secAddDefCode);
			tmpAdc.put(MutualFundConstants.LBL_USER_TYPE, userType);
			tmpAdc.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAdc.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_NEW_MF);
			tmpAdc.put(MutualFundConstants.LBL_MBR_ID, investorMember);
			tmpAdc.put(MutualFundConstants.LBL_SENDER_RECEIVER, MutualFundConstants.S_FLAG);
			MutualFundUtil.validateAddDefCode(tmpAdc);
			if (MutualFundUtil.getSecAddDefById(secAddDefCode).getAsString(MutualFundConstants.LBL_ADD_DEF_CODE) == null)
				throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { secAddDefCode });
			
			mfList.setAddDefCodeOid(addDefOid);
			mfList.setAmount(amount);
			mfList.setBsFlag(bsFlag);
			mfList.setCtransFlag(ctransFlag);
			mfList.setIiMbrIdOid(mbrOid);
			mfList.setInvAccNoOid(invAccNoOid);
			mfList.setInvSubAccNoOid(subAccOid);
			String isinmic = MutualFundUtil.getSecurityByIsinMic(isin, mic).getAsString(MutualFundConstants.LBL_ISIN_MIC_OID);
			mfList.setIsinMicOid(isinmic);
			mfList.setMsgIdOid(msgOid);
			mfList.setMsgSeqNo(orderNo);
			mfList.setOpStat(KSPConstants.MF_ENTER);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			mfList.setValorDate(valorDate.toString());
			mfList.setMbrProcDate(MKKDateTimeUtil.parseMKKDateFormattedString(mbrProcDate));
			mfList.setOrderType(KSPConstants.ORDER_TYPE_NEW_ENTER);
			String smbr = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			smbr = MutualFundUtil.getMemberById(smbr).getAsString(MutualFundConstants.LBL_MBR_OID);
			if (ctransFlag.equals(MutualFundConstants.Y_FLAG)) {
				String investorMemberOid = MutualFundUtil.getSecIsin(isin).getAsString(MutualFundConstants.LBL_MBR_ID_OID);
				if (smbr.equals(investorMemberOid))
					throw new KSPException(ErrorConstants.YF23_errorCode);
				
			}

			SP temper = MutualFundUtil.getSecIsin(spin.get(MutualFundConstants.LBL_ISIN).toString());
			boolean ownerOF = false;
			if (temper.getAsString(MutualFundConstants.LBL_MBR_ID_OID).equals(smbr)) 
				ownerOF = true;
			
			// Mesajı gönderen üye MIC+ ISIN ı ihrac eden ihraçcı tarafından
			// yatırım fonu alım satımına yetkilendirilmiş olmalıdır.
			SP outBag2 = new SP();
			SP tmpSP = new SP();

			@SuppressWarnings("unchecked")
			Query<MfundMbrParams> query2 = session.createQuery("select mf from MfundMbrParams as mf where mf.mbrIdOid=:mbrIdOid and mf.isinMicOid=:isinMicOid order by mf.mbrIdOid");
			query2.setParameter("mbrIdOid", smbr);
			query2.setParameter("isinMicOid", isinmic);
			List<MfundMbrParams> list = query2.list();
			for (int t = 0; t < list.size(); ++t) {
				MfundMbrParams mfundMbrParams = list.get(t);
				tmpSP.put(MutualFundConstants.LBL_OID, mfundMbrParams.getMbrIdOid());
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				SP member2 = ServiceExecuter.execute(tmpSP);
				outBag2.put(MutualFundConstants.LBL_TABLE, t, MutualFundConstants.LBL_PERM_MEMBER, member2.get(MutualFundConstants.LBL_MBR_ID).toString());
				outBag2.put(MutualFundConstants.LBL_TABLE, t, MutualFundConstants.LBL_PERM_MEMBER_DESC,	member2.get(MutualFundConstants.LBL_MBR_TITLE).toString());
				outBag2.put(MutualFundConstants.LBL_TABLE, t, MutualFundConstants.LBL_REQ_LASTTIME, mfundMbrParams.getLatestNotTime());
				outBag2.put(MutualFundConstants.LBL_TABLE, t, MutualFundConstants.LBL_OBJID, mfundMbrParams.getObjid());
				outBag2.put(MutualFundConstants.LBL_DAYS_FOR_NOTIF, mfundMbrParams.getDaysForNotification().toString());
			}

			String daysNotf = MutualFundConstants.BLANK;
			String timeNotf = MutualFundConstants.BLANK;
			if (ownerOF) {
				daysNotf = MutualFundConstants.VAL_STR_0;
				timeNotf = KSPConstants.DEFAULT_INST_END_TIME;
			}
			if (!outBag2.isEmpty()) {
				daysNotf = outBag2.getAsString(MutualFundConstants.LBL_DAYS_FOR_NOTIF);
				timeNotf = outBag2.getAsString(MutualFundConstants.LBL_TABLE, 0, MutualFundConstants.LBL_REQ_LASTTIME);
			}
			// Mesajı gönderen üye MIC+ ISIN ı ihrac eden ihraçcı tarafından
			// yatırım fonu alım satımına yetkilendirilmiş olmalıdır.Hata Kodu =”YF03”
			if (daysNotf.equals(MutualFundConstants.BLANK) || timeNotf.equals(MutualFundConstants.BLANK)) 
				throw new KSPException(ErrorConstants.YF03_errorCode);
			
			// (Valör tarihi-İhbar Gün Sayısı) işlem gününe eşit olan kayıtlar
			// için mesaj hazırlanma zamanı A/S Talep Bildirim Son Saatinden
			// küçük olmalıdır.
			MKKDateTime theDate = new MKKDateTime(spin.get(MutualFundConstants.LBL_VALORDATE_LC).toString());
			theDate = MKKDateTimeUtil.addDays(theDate, (-1) * (Integer.parseInt(daysNotf)));
			MKKDateTime theDate2 = new MKKDateTime(true);
			MKKDateTime theTime = new MKKDateTime(timeNotf);
			MKKDateTime theTime2 = new MKKDateTime(false);
			// (Valör tarihi-İhbar Gün Sayısı) işlem gününe eşit olan kayıtlar
			// için mesaj hazırlanma zamanı A/S Talep Bildirim Son Saatinden
			// küçük olmalıdır. Hata Kodu =“T033”
			if (MKKDateTimeUtil.isAfterDate(theDate2, theDate)) {
				throw new KSPException(ErrorConstants.T029_errorCode);
			}
			else if (MKKDateTimeUtil.isEqualsDate(theDate2, theDate) && !MKKDateTimeUtil.isBeforeTime(theTime2, theTime)) {
				throw new KSPException(ErrorConstants.T033_errorCode);
			}
			session.saveOrUpdate(mfList);
			session.flush();

			SP spiner = new SP();
			String userCode2 = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String investorMember2 = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			SP authBag2 = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode2, investorMember2, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_APPROVE);
			if (!authBag2.isEmpty()) {
				spiner.put(MutualFundConstants.LBL_MSG_NO, spin.getAsString(MutualFundConstants.LBL_MESSAGE_ID));
				spiner.put(MutualFundConstants.LBL_ORDER_NO, spin.getAsString(MutualFundConstants.LBL_ORDERNO_LC));
				spiner.put(MutualFundConstants.LBL_STATUE_TYPE, MutualFundConstants.VAL_ONAY_LC);
				if (spin.getAsString(MutualFundConstants.LBL_PURPOSE).equals(MutualFundConstants.PURPOSE_NEW_CSV))
					spiner.put(MutualFundConstants.LBL_CSVMEM, investorMember2);
				
				spiner.putAll(spin);
				spiner.remove(MutualFundConstants.LBL_MSG_FUNCTION_OID);
				YF12.processOrderApprove(spiner);
			}

			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
			spin.put(MutualFundConstants.LBL_PURPOSE, MutualFundConstants.PURPOSE_NEW_MF);
			ServiceExecuter.execute(spin);
			return spin;
		}
		catch (Exception e) {
			if (spin.existsKey(MutualFundConstants.LBL_CSV_ROW)) 
				MutualFundUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spin, true);
			
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilmiş olan veriyi güncelleyecek olan yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanında
	 * ilgili kaydı güncelleme işlemini gerçekleştiren metot. Güncellemeyi yapanın yetki seviyesine göre yatırım fonu onay aşamalarını tetikler.
	 * 
	 * @param spin Ekrandan gelen Yatırım Fonu Giriş güncelleme bilgilerini karşılayan metottan gelen ve yatırım fonu giriş güncelleme bilgileri için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#isIsinFonDefined(SP) Gönderilen isin bilgisinin yatırım fonu olup olmadığının bilgisini çeken metot(servis ismi :
	 *      SECURITIES_IS_ISIN_FON_DEFINED)
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromCode(SP) Alt hesap numarasına göre objid'sini çeken metot(servis ismi : GET_SUBACCOUNT_FROM_CODE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateAddDefCode(SP) Gönderilen ek tanım bilgilerine göre o ek tanımın geçerliliğini kontrol edip ilgili ek tanıma ait bilgileri
	 *      çeken metot(servis ismi : SECURITIES_VALIDATE_SEC_ADDEF)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#validateMember(SP) Gönderilen üye bilgilerine göre o üyenin geçerliliğini kontrol edip ilgili üyeye ait objid'yi ve kodu çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Ekranı kullanmakta olan üyenin bilgilerini sistemden çeken metot(servis ismi : ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#validateAccount(SP) Gönderilen hesap bilgilerine göre o hesabın geçerliliğini kontrol edip ilgili hesaba ait bilgileri çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_ACCOUNT)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) Ekrandan girilen kıymet bilgisini sistemden çeken metot(servis ismi : SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getIsin(SP) Ekrandan girilen ISIN bilgisini sistemden çeken metot(servis ismi : SECURITIES_GET_ISIN)
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams Katılma Belgeleri Genel Parametre tipindeki nesne.
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderApprove(SP) Yatırım fonu giriş bilgilerinin onay sürecinin gerçekleştirildiği metot
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_UPDATE)
	public SP processOrderUpdateMf(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			BigDecimal orderNo    =   new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDERNO_LC));
			String corrMsgId      = spin.getAsString(MutualFundConstants.LBL_CORR_MSG_ID);
			BigDecimal corrSeqNo  =   new BigDecimal(spin.getAsString(MutualFundConstants.LBL_CORR_SEQ_NO));
			String msgOid         = spin.getAsString(MutualFundConstants.LBL_MESSAGE_OID);
			String investorMember = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String userCode       = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String messageType    = spin.getAsString(MutualFundConstants.LBL_TYPE);
			String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);

			String userType = spin.getAsString(PARAM_KEY_SENDER_TYPE);
			MfundBsList mfList = new MfundBsList();
			// Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			// edilir. Hata kodu = "MY04” Mesaj Kodu : Fon Alım/Satım, Üye Kodu : Alım-Satım Talebi Yapan Üye Kodu, İşlev:Giriş
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_UPDATE_MF);
			if (authBag.isEmpty()) 
				throw new KSPException(ErrorConstants.MY04_errorCode);
			
			MfundBsList mfList2 = MutualFundUtil.getMutualFundInformation(corrMsgId, corrSeqNo);
			// FON ALIM SATIM listesinde Düzeltme mesaj ID ve Düzeltme Emir Sıra No tanımlı olmalıdır. Hata Kodu “M036”
			if (mfList2 == null)
				throw new KSPException(ErrorConstants.M036_errorCode);
			
			// FON ALIM SATIM listesinde Düzeltme Emir Sıra No’nun durum kodu “DZ-Düzeltme” olmalıdır.
			if (mfList.getOpStat().equals(KSPConstants.MF_UPDATE))
				throw new KSPException(ErrorConstants.M036_errorCode);
			
			// Valör Tarihi güncel tarihten büyük yada eşit olmalıdır. Hata Kodu=”T029”
			MKKDateTime valorDate = null;
			MKKDateTime mPD = null;
			String mbrProcDate = spin.getAsString("MBR_PROC_DATE");
			try {
				mPD = new MKKDateTime(mbrProcDate);
				if (MKKDateTimeUtil.isAfterDate(mPD, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.T098_errorCode);				
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.T098_errorCode);
			}
			
			try {
				valorDate = new MKKDateTime(spin.get(MutualFundConstants.LBL_VALUEDATE_LC).toString());
				if (MKKDateTimeUtil.isBeforeDate(valorDate, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.T029_errorCode);
				
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.T029_errorCode);
			}
			String invAccNo = spin.get(MutualFundConstants.LBL_INVSACCNO_LC).toString();
			try {
				MutualFundUtil.getSubAccountFromCode(spin.get(MutualFundConstants.LBL_INVSSUBACCNO_LC).toString());
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.Y156_errorCode);
			}
			String investorSubAccNoSerbest = KSPConstants.SERBEST;
			String subAccOid = MutualFundUtil.getSubAccountFromCode(investorSubAccNoSerbest).getAsString(MutualFundConstants.LBL_SUBACCOID_LC);
			String mic = spin.get(MutualFundConstants.LBL_MIC).toString();
			String isin = spin.get(MutualFundConstants.LBL_ISIN).toString();
			// ISIN-MIC Geçerlilik kontrolu yapılır.
			MutualFundUtil.validateISIN(isin, mic, MutualFundConstants.BLANK, messageType, messagePurpose);
			
			SP isFon = new SP();
			isFon.put(MutualFundConstants.LBL_ISIN, isin);
			if (MutualFundUtil.isIsinFonDefined(isFon).getAsString(MutualFundConstants.LBL_EXIST).equals(MutualFundConstants.VAL_FALSE)) 
				throw new KSPException(ErrorConstants.H025_errorCode, "ISIN kodu yatırım fonuna ait olmalıdır. Hata Kodu =“H025”");
			
			String secAddDefCode = spin.get(MutualFundConstants.LBL_SECADDDEFCODE_LC).toString();
			BigDecimal amount = null;
			try {
				amount = new BigDecimal(spin.get(MutualFundConstants.LBL_AMOUNT_LC).toString());
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.TM365_errorCode, "");
			}
			
			if (amount.signum() < 0) 
				throw new KSPException(ErrorConstants.YF28_errorCode, "");
			
			String bsFlag = spin.get(MutualFundConstants.LBL_BUYORSELL_LC).toString();
			if (!bsFlag.equals(MutualFundConstants.B_FLAG) && !bsFlag.equals(MutualFundConstants.S_FLAG))
				throw new KSPException(ErrorConstants.YF27_errorCode, "");
			
			String ctransFlag = MutualFundConstants.N_FLAG;
			// Ek Tanım Geçerlilik kontrolu yapılır.
			SP tmpAdc = new SP();
			tmpAdc.put(MutualFundConstants.LBL_ADD_DEF_CODE, secAddDefCode);
			tmpAdc.put(MutualFundConstants.LBL_USER_TYPE, userType);
			tmpAdc.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAdc.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_NEW_MF);
			tmpAdc.put(MutualFundConstants.LBL_MBR_ID, investorMember);
			tmpAdc.put(MutualFundConstants.LBL_SENDER_RECEIVER, MutualFundConstants.S_FLAG);
			MutualFundUtil.validateAddDefCode(tmpAdc);
			mfList.setAddDefCodeOid(MutualFundUtil.getSecAddDefById(secAddDefCode).getAsString(MutualFundConstants.LBL_ADD_DEF_OID));
			mfList.setAmount(amount);
			mfList.setBsFlag(bsFlag);
			mfList.setCtransFlag(ctransFlag);
			// Üye Geçerlilik kontrolu yapılır.
			SP tmpMbr = new SP();
			tmpMbr.put(MutualFundConstants.LBL_USER_TYPE, userType);
			tmpMbr.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpMbr.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_NEW_MF);
			tmpMbr.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpMbr.put(MutualFundConstants.LBL_MIC_CODE, mic);
			tmpMbr.put(MutualFundConstants.LBL_MEMBER_ID, investorMember);
			SP member = MutualFundUtil.validateMember(tmpMbr);
			mfList.setIiMbrIdOid(member.getAsString(MutualFundConstants.LBL_MBR_OID));
			// Hesap Geçerlilik kontrolu yapılır.
			SP tmpAcc = new SP();
			tmpAcc.put(MutualFundConstants.LBL_USER_TYPE, userType);
			tmpAcc.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAcc.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_NEW_MF);
			tmpAcc.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, bsFlag.equals(MutualFundConstants.S_FLAG) ? MutualFundConstants.S_FLAG : MutualFundConstants.R_FLAG);
			tmpAcc.put(MutualFundConstants.LBL_ACC_NO, invAccNo);
			tmpAcc.put(MutualFundConstants.LBL_MEMBER_ID, investorMember);
			MutualFundUtil.validateAccount(tmpAcc);
			mfList.setInvAccNoOid(MutualFundUtil.getAccountById(spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER), invAccNo).getAsString(MutualFundConstants.LBL_ACC_OID));
			mfList.setInvSubAccNoOid(subAccOid);
			String isinmic = MutualFundUtil.getSecurityByIsinMic(isin, mic).getAsString(MutualFundConstants.LBL_ISIN_MIC_OID);
			mfList.setIsinMicOid(isinmic);
			mfList.setMsgIdOid(msgOid);
			mfList.setMsgSeqNo(orderNo);
			mfList.setOpStat(KSPConstants.MF_ENTER);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			mfList.setValorDate(valorDate.toString());
			mfList.setMbrProcDate(MKKDateTimeUtil.parseMKKDateFormattedString(mbrProcDate));
			mfList.setOrderType(KSPConstants.ORDER_TYPE_NEW_ENTER);
			@SuppressWarnings("unchecked")
			Query<Message> query = session.createQuery("select ms from Message as ms where ms.messageId = :messageId");
			query.setParameter("messageId", corrMsgId);
			List<Message> messageQueryList = query.list();
			
			if (!messageQueryList.isEmpty()) 
				mfList.setCorrMsgIdOid(messageQueryList.get(0).getObjid());
			
			// End of fix prt-16353
			mfList.setCorrMsgSeqNo(corrSeqNo);
			String smbr = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			smbr = MutualFundUtil.getMemberById(smbr).getAsString(MutualFundConstants.LBL_MBR_OID);
			// Şartlı virman “E” ise, alım/satım talep eden üye ile fonun ihraçcısı olan üye aynı olmamalıdır. Hata Kodu :”YF23”
			if (ctransFlag.equals(MutualFundConstants.Y_FLAG)) {
				String investorMemberOid = MutualFundUtil.getSecIsin(isin).getAsString(MutualFundConstants.LBL_MBR_ID_OID);
				if (smbr.equals(investorMemberOid)) 
					throw new KSPException(ErrorConstants.YF23_errorCode);				
			}
			SP temper = MutualFundUtil.getSecIsin(spin.get(MutualFundConstants.LBL_ISIN).toString());
			boolean ownerOF = false;
			if (temper.getAsString(MutualFundConstants.LBL_MBR_ID_OID).equals(smbr))
				ownerOF = true;
			
			// Mesajı gönderen üye MIC+ ISIN ı ihrac eden ihraçcı tarafından yatırım fonu alım satımına yetkilendirilmiş olmalıdır.
			SP outBag2 = new SP();
			SP tmpSP = new SP();
			@SuppressWarnings("unchecked")
			Query<MfundMbrParams> query2 = session.createQuery("select mf from MfundMbrParams as mf where mf.mbrIdOid=:mbrIdOid and mf.isinMicOid=:isinMicOid and mf.recordStatus=:recordStatus order by mf.mbrIdOid");
			query2.setParameter("mbrIdOid", smbr);
			query2.setParameter("isinMicOid", isinmic);
			query2.setParameter("recordStatus", MutualFundConstants.A_FLAG);
			List<MfundMbrParams> mFundMbrParamList = query2.list();
			
			int itemIndex = 0;
			for(MfundMbrParams mfundMbrParamsItem : mFundMbrParamList){				
				tmpSP.put(MutualFundConstants.LBL_OID, mfundMbrParamsItem.getMbrIdOid());
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				SP member2 = ServiceExecuter.execute(tmpSP);
				outBag2.put(MutualFundConstants.LBL_TABLE, itemIndex, MutualFundConstants.LBL_PERM_MEMBER,	member2.get(MutualFundConstants.LBL_MBR_ID).toString());
				outBag2.put(MutualFundConstants.LBL_TABLE, itemIndex, MutualFundConstants.LBL_PERM_MEMBER_DESC,	member2.get(MutualFundConstants.LBL_MBR_TITLE).toString());
				outBag2.put(MutualFundConstants.LBL_TABLE, itemIndex, MutualFundConstants.LBL_REQ_LASTTIME, mfundMbrParamsItem.getLatestNotTime());
				outBag2.put(MutualFundConstants.LBL_TABLE, itemIndex, MutualFundConstants.LBL_OBJID, mfundMbrParamsItem.getObjid());
				outBag2.put(MutualFundConstants.LBL_DAYS_FOR_NOTIF, mfundMbrParamsItem.getDaysForNotification().toString());
				++itemIndex;
			}
			String daysNotf = MutualFundConstants.BLANK;
			String timeNotf = MutualFundConstants.BLANK;
			if (ownerOF) {
				daysNotf = MutualFundConstants.VAL_STR_0;
				timeNotf = KSPConstants.DEFAULT_INST_END_TIME;
			}
			if (!outBag2.isEmpty()) {
				daysNotf = outBag2.getAsString(MutualFundConstants.LBL_DAYS_FOR_NOTIF);
				timeNotf = outBag2.getAsString(MutualFundConstants.LBL_TABLE, 0, MutualFundConstants.LBL_REQ_LASTTIME);
			}
			// Mesajı gönderen üye MIC+ ISIN ı ihrac eden ihraçcı tarafından yatırım fonu alım satımına yetkilendirilmiş olmalıdır.Hata Kodu =”YF03”
			if (daysNotf.equals(MutualFundConstants.BLANK) || timeNotf.equals(MutualFundConstants.BLANK))
				throw new KSPException(ErrorConstants.YF03_errorCode);
			
			// (Valör tarihi-İhbar Gün Sayısı) işlem gününe eşit olan kayıtlar için mesaj hazırlanma zamanı A/S Talep Bildirim Son Saatinden küçük olmalıdır.
			MKKDateTime theDate = new MKKDateTime(spin.get(MutualFundConstants.LBL_VALUEDATE_LC).toString());
			theDate = MKKDateTimeUtil.addDays(theDate, (-1) * (Integer.parseInt(daysNotf)));
			MKKDateTime theDate2 = new MKKDateTime(true);
			MKKDateTime theTime = new MKKDateTime(timeNotf);
			MKKDateTime theTime2 = new MKKDateTime(false);
			// (Valör tarihi-İhbar Gün Sayısı) işlem gününe eşit olan kayıtlariçin mesaj hazırlanma zamanı A/S Talep Bildirim Son Saatinden küçük olmalıdır. Hata Kodu =“T033”
			if (MKKDateTimeUtil.isAfterDate(theDate2, theDate)) {
				throw new KSPException(ErrorConstants.T029_errorCode);
			}
			else if (MKKDateTimeUtil.isEqualsDate(theDate2, theDate) && !MKKDateTimeUtil.isBeforeTime(theTime2, theTime)) {
				throw new KSPException(ErrorConstants.T033_errorCode);
			}
			mfList.setObjid(mfList2.getObjid());
			session.update(mfList);
			session.flush();
			try {
				SP spiner = new SP();
				String investorMember2 = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
				if (!authBag.isEmpty()) {
					spiner.put(MutualFundConstants.LBL_MSG_NO, spin.getAsString(MutualFundConstants.LBL_MESSAGE_ID));
					spiner.put(MutualFundConstants.LBL_ORDER_NO, spin.getAsString(MutualFundConstants.LBL_ORDERNO_LC));
					spiner.put(MutualFundConstants.LBL_STATUE_TYPE, MutualFundConstants.VAL_ONAY_LC);
					if (spin.getAsString(MutualFundConstants.LBL_PURPOSE).equals(MutualFundConstants.PURPOSE_NEW_CSV))
						spiner.put(MutualFundConstants.LBL_CSVMEM, investorMember2);
					
					spiner.putAll(spin);
					YF12.processOrderApprove(spiner);
				}
			}
			catch (KSPException e2) {
				MkkLogger.log(MkkLevel.ERROR, "processOrder_UPDATE_MF is failed !!", e2);	
			}
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
			ServiceExecuter.execute(spin);

		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	/**
	 * SERVICE_NAME: YF_CSV_SAVE
	 * 
	 * @param spin
	 * @return
	 */
	@MksService(serviceName = MksServiceEnum.YF_CSV_SAVE)
	public SP processCsvSave(SP spin) throws KSPException {
		String csvRow = "";
		String msgOid = "";
		String seqNo = "";
		try {
			csvRow = spin.getAsString(MutualFundConstants.LBL_CSV_ROW);
			msgOid = spin.getAsString(MutualFundConstants.LBL_MESSAGE_OID);
			seqNo = spin.getAsString(MutualFundConstants.LBL_ORDER_INDEX);
			spin.setServiceName(MksServiceEnum.YF_SAVE);
			ServiceExecuter.execute(spin);
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, seqNo, csvRow, null);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "CSV SATIR : " + csvRow + " ALINAN HATA : " + Tools.stackTraceToString(e));
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}