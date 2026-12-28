package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALAN_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DUZELTME_MESAJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DUZELTME_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_OPEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MEMBER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSGID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PL_CUSTODY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PL_RCV_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PL_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MEMBER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERANS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMACI_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMA_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMA_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_TARIHI;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.common.EntityUtil;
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
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * Rehin/Teminat İşlemleri İle İlgili İş Gereksinimlerini Kontrol Etmek ve Gerekli Kayıtları Yaratmak İçin Yazılmış Bir Sınıftır.
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
@Component(name = MksComponent.Collateral)
public final class RT10 implements ErrorConstants {

	public static SP orderFreeCheck(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			String mbrCode      = inSp.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE);// Gönderen Üye Kodu
			String valueDate    = inSp.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE);   // Valör Tarihi
			String csdMbrCode   = inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE);  // Saklamacı ÜyeKodu
			String fromAccNo    = inSp.getAsString(PARAM_KEY_MKK_RT_FROM_ACCOUNT); // gonderen hesap
			String toAccNo      = inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT);   // alacakli Hesap
			String plRcvSubAcc  = inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT);// Saklama Alt Hesabı
			String sender       = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);       // Gönderen Kullanıcı
			String senderMember = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);// Gönderen Üye

			String senderMemberType   = "";
			String recieverMemberType = "";
			String plCustodyAccNo     = "";
			if (plRcvSubAcc.equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
				plCustodyAccNo = toAccNo;
			else if (plRcvSubAcc.equals(KSPConstants.REHIN_VERILEN_KIYMETLER))
				plCustodyAccNo = fromAccNo;

			outSp.put(PARAM_KEY_MKK_RT_PL_CUSTODY_ACC_NO, plCustodyAccNo); // saklama hesap, notification icin

			String userType = CollateralUtil.getUserType(sender);
			
			CollateralUtil.checkHasPrivilage(sender, senderMember, CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);

			// Gönderen Üye Kontrol İşlemleri
			CollateralUtil.validateMember(userType, CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY, KSPConstants.SENDER, mbrCode);
			
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSP.put(PARAM_KEY_MEMBER_ID, mbrCode);
			memberSP = ServiceExecuter.execute(memberSP);

			outSp.put(PARAM_KEY_MKK_RT_FROM_MEMBER_OID , memberSP.getAsString(PARAM_KEY_MBR_OID));
			outSp.put(PARAM_KEY_MKK_RT_FROM_MEMBER_TYPE, memberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE));

			// Alan Üye Kontrol İşlemleri
			CollateralUtil.validateMember(userType, CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY, KSPConstants.RECEIVER, csdMbrCode);
			
			memberSP.clear();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSP.put(PARAM_KEY_MEMBER_ID, csdMbrCode);
			memberSP = ServiceExecuter.execute(memberSP);
			
			outSp.put(PARAM_KEY_MKK_RT_TO_MEMBER_OID , memberSP.getAsString(PARAM_KEY_MBR_OID));
			outSp.put(PARAM_KEY_MKK_RT_TO_MEMBER_TYPE, memberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE));

			// Valor Tarihi Güncel Tarihten Büyük Yada Eşit Olmalıdır
			if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valueDate), new MKKDateTime(true)))
				throw new KSPException(T094_errorCode, "Valör Tarihi Güncel Tarihten Büyük Yada Eşit Olmalıdır!.");

			// Gönderen Üye ihraççıysa, saklamcı kendisi yada aracı kuruluş olmalıdır.
			if (senderMemberType.equals(KSPConstants.IHRACCI)
					&& recieverMemberType.equals(KSPConstants.IHRACCI)
					&& !mbrCode.equals(csdMbrCode)) {

				throw new KSPException(RT09_errorCode, "Gönderen Üye ihraççıysa saklamacı üye kendisi yada yatırım kuruluşu olmalıdır.");
			}

			// Saklama Hesabı Kontrol İşlemleri
			String toAccOid = CollateralUtil.validateAccount(userType, CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY, KSPConstants.RECEIVER, csdMbrCode, plCustodyAccNo);
			outSp.put(PARAM_KEY_MKK_RT_TO_ACC_OID, toAccOid);

			// Saklama Hesabının MKK Sicil Numarası Olmalıdır
			if (!isInvestorExistsForAccount(csdMbrCode, plCustodyAccNo))
				throw new KSPException(Y134_errorCode, "Saklama Hesabının MKK Sicil Numarası Olmalıdır.!");

			// Alan Hesabı Kontrol İşlemleri
			String plRcvAccOid = CollateralUtil.validateAccount(userType, CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY, KSPConstants.RECEIVER, csdMbrCode, toAccNo);
			outSp.put(PARAM_KEY_MKK_RT_PL_RCV_ACC_OID, plRcvAccOid);

			// Alan Hesabının MKK Sicil Numarası Olmalıdır
			if (!isInvestorExistsForAccount(csdMbrCode, toAccNo))
				throw new KSPException(RT44_errorCode, "Alan Yatırımcı Hesabının MKK Sicil Numarası Olmalıdır!.");

			// Alan Alt Hesap
			String subAccOid = CollateralUtil.getSubAccountOid(plRcvSubAcc);
			if (StringUtils.isNotEmpty(subAccOid))
				outSp.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT_OID, subAccOid);
			else
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");

			if (csdMbrCode.equals(KSPConstants.TAKASBANK_CODE) && !senderMember.equals(KSPConstants.TAKASBANK_CODE))
				throw new KSPException(RT11_errorCode, "Mesajı gönderen üye TVS olmalıdır.");

			if (senderMember.equals(KSPConstants.TAKASBANK_CODE) && !csdMbrCode.equals(KSPConstants.TAKASBANK_CODE))
				throw new KSPException(RT12_errorCode, "Mesajı gönderen TVS ise, Saklamacı üye TVS olmalıdır.");

			if (!senderMember.equals(KSPConstants.TAKASBANK_CODE) && !senderMember.equals(mbrCode))
				throw new KSPException(MY04_errorCode, "Mesajı gönderen üye TVS değil ise, Mesajı gönderen üye kodu ile RT gönderen üye kodu aynı olmalıdır.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSp;
	}

	/**
	 * MKK_RT_NEW_PL_ENTRY
	 * 
	 * Gelen Her Bir Emir İçin RT giriş işlemlerini Gerçekleştirir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_NEW_PL_ENTRY)
	public SP processOrderNewPlEntry(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String valorDate      = inSp.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE);
			String fromMemberCode = inSp.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE);
			String toMemberCode   = inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE);
			String toAccNo        = inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT); // alacakli hesap
			String plCustodyAccNo = inSp.getAsString(PARAM_KEY_MKK_RT_PL_CUSTODY_ACC_NO); // saklama hesap
			String toSubAccNo     = inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT); // saklama alt hesap
			String micKodu        = inSp.getAsString(PARAM_KEY_MKK_RT_MIC);// Mic
			String isinKodu       = inSp.getAsString(PARAM_KEY_MKK_RT_ISIN);// Isın
			String msgIdOid       = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID);
			String msgId          = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID);
			String msgFuncOid     = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID);
			String sender         = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember   = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			
			String plRef          = inSp.getAsString(PARAM_KEY_MKK_RT_REF);
			plRef = plRef.trim();
			if (plRef.equals(""))
				plRef = " ";
			
			if(Tools.containsTurkishCharacters(plRef))
				throw new KSPException(RT74_errorCode, "Referans numarası, Türkçe karakter içermemelidir.");

			String userType = CollateralUtil.getUserType(sender);

			String orderRowNo = inSp.getAsString(PARAM_KEY_MKK_RT_ORDER_NO);// Emir Sıra Numarası
			String plReason = inSp.getAsString(PARAM_KEY_MKK_RT_PL_REASON);// R/T Verme Nedeni
			String addDefKodu = inSp.getAsString(PARAM_KEY_MKK_RT_EK);// Ek Tanım
			String plSendAccNo = inSp.getAsString(PARAM_KEY_MKK_RT_FROM_ACCOUNT);// Gönderen Yatırımcı Hesap No
			String plSendSubAccNo = inSp.getAsString(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT);// Gönderen Yatırımcı Alt Hesap No
			String amount = inSp.getAsString(PARAM_KEY_MKK_RT_ADET);// Teminata Gönderilen Kıymet Adeti
			String explanation = inSp.getAsString(PARAM_KEY_MKK_RT_EXP);// Açıklama
			String correctionMsgId = null;
			String correctionSeqNo = null;

			if (inSp.existsKey(PARAM_KEY_MKK_RT_MSGID))
				correctionMsgId = inSp.getAsString(PARAM_KEY_MKK_RT_MSGID);// Correction MsgId

			if (inSp.existsKey(PARAM_KEY_MKK_RT_EMIR_SIRA_NO))
				correctionSeqNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);// Correction Seq No

			String fromMemberOid = inSp.getAsString(PARAM_KEY_MKK_RT_FROM_MEMBER_OID);
			String toMemberOid = inSp.getAsString(PARAM_KEY_MKK_RT_TO_MEMBER_OID);
			String fromMemberType = inSp.getAsString(PARAM_KEY_MKK_RT_FROM_MEMBER_TYPE);
			String toMemberType = inSp.getAsString(PARAM_KEY_MKK_RT_TO_MEMBER_TYPE);
			String fromAccOid = "";
			String toAccOid = inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACC_OID); // saklama oid
			String plRcvAccOid = inSp.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACC_OID); // alacakli
			String toSubOid = inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT_OID);

			// From SubAccount
			String fromSubOid = CollateralUtil.getSubAccountOid(plSendSubAccNo);
			if (StringUtils.isEmpty(fromSubOid))
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Gönderen Alt Hesap Sitemde Bulunamadı!.");

			// Alt Hesap Kontrolü
			CollateralUtil.isSubAccAuthDefined(msgFuncOid, fromSubOid, toSubOid, fromMemberCode, toMemberCode);

			// Gönderen Hesap Kontrol
			fromAccOid = CollateralUtil.validateAccount(userType, CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY, KSPConstants.SENDER, fromMemberCode, plSendAccNo);

			// Gönderen Hesabın MKK Sicil Numarası Olmalıdır.
			if (!isInvestorExistsForAccount(fromMemberCode, plSendAccNo))
				throw new KSPException(Y133_errorCode, "Gönderen Hesabın MKK Sicil Numarası Olmalıdır!");

			// MIC+ISIN Kodu Tanımlı Olmalıdır
			String isinMicOid = CollateralUtil.validateIsinMic(CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY, micKodu, isinKodu, userType);

			if (addDefKodu.length() > 1 && 'Z' == addDefKodu.charAt(1))
				CollateralUtil.makeExchangeBanControls(fromMemberCode, plSendAccNo, toMemberCode, toAccNo, isinMicOid);

			// KT143 hata kontrolu
			if (CollateralUtil.isAmountHasKurush(amount)) {
				SP crossListingIsinSP = new SP();
				crossListingIsinSP.setServiceName(MksServiceEnum.GET_CROSS_LIST_ISIN_BY_ISINMICOID);
				crossListingIsinSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
				crossListingIsinSP = ServiceExecuter.execute(crossListingIsinSP);
				if (!crossListingIsinSP.isEmpty() && "0".equals(crossListingIsinSP.getAsString("DIGIT")))
					throw new KSPException(ErrorConstants.KT143_errorCode);
			}

			/**
			 * RT için ABS kontrolü OR50
			 */
			SP controlSP = new SP();
			controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
			controlSP.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			controlSP.put(PARAM_KEY_USER_CODE, sender);
			controlSP.put(PARAM_KEY_FROM_MBR_ID_OID, fromMemberOid);
			controlSP.put(PARAM_KEY_FROM_CSD_ACC_ID_OID, fromAccOid);
			controlSP.put(PARAM_KEY_TO_CSD_ACC_ID_OID, plRcvAccOid);
			controlSP.put(PARAM_KEY_TO_SUB_ACC_OID, toSubOid);
			controlSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			ServiceExecuter.execute(controlSP);

			SP tempSp = new SP();
			
			// 'RT Saklamacı üye türü “İhraçcı” ise; ISIN o ihraçcı üye tarafından ihrac edilmiş olmalıdır' kontrolü.
			if (toMemberType.equals(KSPConstants.IHRACCI)) {
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				tempSp.put(PARAM_KEY_ISIN, isinKodu);
				tempSp = ServiceExecuter.execute(tempSp);

				if (!toMemberOid.equals(tempSp.get(PARAM_KEY_MBR_ID_OID).toString()))
					throw new KSPException(RT07_errorCode, "Saklamacı üye türü İhraçcı ise ISIN o ihraçcı üye tarafından ihrac edilmiş olmalıdır!.");
			}

			// Ek Tanım Tanımlı Olmalıdır
			SP secDefSP = new SP();
			secDefSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			secDefSP.put(PARAM_KEY_ADD_DEF_CODE, addDefKodu);
			secDefSP.put(PARAM_KEY_USER_TYPE, userType);
			secDefSP.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			secDefSP.put(PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
			secDefSP.put(PARAM_KEY_SENDER_RECEIVER, KSPConstants.RECEIVER);
			secDefSP.put(PARAM_KEY_MBR_ID, toMemberCode);
			secDefSP = ServiceExecuter.execute(secDefSP);
			
			String addDefOid = secDefSP.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);
			String isOpen    = secDefSP.getAsString(PARAM_KEY_IS_OPEN);
			
			if ((toMemberType.equals(KSPConstants.IHRACCI) || fromMemberType.equals(KSPConstants.IHRACCI)) && !isOpen.equals("N"))
				throw new KSPException(RT10_errorCode, "Ek Tanim Kapali olmalidir.");

			if (fromMemberCode.equals(toMemberCode) && plSendAccNo.equals(toAccNo))
				throw new KSPException(RT39_errorCode, "Rehin gönderen uye+hesap ile rehin alan uye+hesap aynı olamaz.");

			if (!fromMemberCode.equals(toMemberCode) && !toSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
				throw new KSPException(Y132_errorCode, "Gönderen Kurum ile Saklama Kurum aynı ise Saklama Alt Hesabı RHNV olmalıdır.");

			// Gönderen alt hesap SERB veya TAVB olmalıdır
			if (!(plSendSubAccNo.equals(KSPConstants.SERBEST) || plSendSubAccNo.equals(KSPConstants.TAV)))
				throw new KSPException(ErrorConstants.M085_errorCode, "RT Gönderen alt hesap SERB veya TAVB olmalıdır!");

			// TVS ise Bakiye kontrolü
			if (toMemberCode.equals(KSPConstants.TAKASBANK_CODE)) {

				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
				tempSp.put(PARAM_KEY_ACCOUNT_OID, fromAccOid);
				tempSp.put(PARAM_KEY_SUBACCOUNT_OID, fromSubOid);
				tempSp.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
				tempSp.put(PARAM_KEY_ADD_DEF_CODE_OID, addDefOid);
				tempSp = ServiceExecuter.execute(tempSp);
				if (tempSp.get(PARAM_KEY_BALANCE_COUNT).toInteger() != 0) {
					String balance = tempSp.getAsString(PARAM_KEY_BALANCE);
					if (new BigDecimal(amount).compareTo(new BigDecimal(balance)) > 0)
						throw new KSPException(B056_errorCode, "Gönderen hesapta yeterli bakiye olmalıdır.");
				}
				else
					throw new KSPException(B056_errorCode, "Gönderen hesapta yeterli bakiye olmalıdır.");
			}

			// Check KT131
			CollateralUtil.checkAmountHasKurush(isinKodu, amount);

			if (correctionMsgId != null && correctionSeqNo != null) {
				String refMessageOid = CollateralUtil.getMessageOid(correctionMsgId);
				
				PlEntry corrPlEntry = CollateralUtil.findOrderStatus(refMessageOid, correctionSeqNo);
				if (corrPlEntry == null)
					throw new KSPException(MF19_errorCode, "Düzeltme Mesaj Id ve Emir Sıra Numarası Tanımlı Olmalıdır");

				if (!corrPlEntry.getOpStat().equals("DZ"))
					throw new KSPException(RT13_errorCode, "Emir Sıra No Durum Kodu Düzeltme Olmalıdır");

				EntityUtil.lockObjectWithNoWait(corrPlEntry);

				corrPlEntry.setValorDate(valorDate);
				corrPlEntry.setPlType(CollateralConstants.RT_GIRIS);
				corrPlEntry.setPlContractno(plRef);
				corrPlEntry.setPlReason(plReason);
				corrPlEntry.setMemberByRcvMbrIdOid(toMemberOid);
				corrPlEntry.setAccountByRcvAccIdOid(toAccOid);
				corrPlEntry.setAccountBySdrAccIdOid(fromAccOid);
				corrPlEntry.setAmount(new BigDecimal(amount));
				corrPlEntry.setIsinsMicOid(isinMicOid);
				corrPlEntry.setSecAdditionalDefOid(addDefOid);
				corrPlEntry.setSdrSubaccNoOid(fromSubOid);
				corrPlEntry.setRcvSubaccNoOid(toSubOid);
				corrPlEntry.setOpStat(CollateralConstants.GIRIS);
				corrPlEntry.setPlComment(explanation);
				corrPlEntry.setAccountByPlRcvAccIdOid(plRcvAccOid);

				// ELUS icin zorunlu ve tekil olmali!
				CollateralUtil.checkContractNo(corrPlEntry, CollateralConstants.RT_GIRIS, false);
				
				session.update(corrPlEntry);
				session.flush();
			}
			else {
				PlEntry plEntry = new PlEntry();
				plEntry.setMsgIdOid(msgIdOid);
				plEntry.setMsgSeqNo(Long.parseLong(orderRowNo));
				plEntry.setValorDate(valorDate);
				plEntry.setPlType(CollateralConstants.RT_GIRIS);
				plEntry.setPlContractno(plRef);
				plEntry.setPlReason(plReason);
				plEntry.setMemberBySdrMbrIdOid(fromMemberOid);
				plEntry.setMemberByRcvMbrIdOid(toMemberOid);
				plEntry.setAccountByRcvAccIdOid(toAccOid);
				plEntry.setAccountBySdrAccIdOid(fromAccOid);
				plEntry.setAmount(new BigDecimal(amount));
				plEntry.setIsinsMicOid(isinMicOid);
				plEntry.setSecAdditionalDefOid(addDefOid);
				plEntry.setSdrSubaccNoOid(fromSubOid);
				plEntry.setRcvSubaccNoOid(toSubOid);
				plEntry.setOpStat(CollateralConstants.GIRIS);
				plEntry.setPlComment(explanation);
				plEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				plEntry.setAccountByPlRcvAccIdOid(plRcvAccOid);

				// ELUS icin zorunlu ve tekil olmali!
				CollateralUtil.checkContractNo(plEntry, CollateralConstants.RT_GIRIS, false);
				
				session.save(plEntry);
				session.flush();
			}

			tempSp.clear();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, orderRowNo);
			tempSp.put(PARAM_KEY_MESSAGE_OID, msgIdOid);
			tempSp.put(PARAM_KEY_MESSAGE_ID, msgId);
			tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, msgFuncOid);
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
			tempSp.put(PARAM_KEY_GONDEREN_UYE_KODU, fromMemberCode);
			tempSp.put(PARAM_KEY_SAKLAMACI_UYE_KODU, toMemberCode);
			tempSp.put(PARAM_KEY_VALOR_TARIHI, valorDate);
			tempSp.put(PARAM_KEY_SAKLAMA_HESAP, plCustodyAccNo);
			tempSp.put(PARAM_KEY_SAKLAMA_ALT_HESAP, toSubAccNo);
			tempSp.put(PARAM_KEY_ALAN_HESAP, toAccNo);
			tempSp.put(PARAM_KEY_REFERANS, plRef);
			tempSp.put(PARAM_KEY_NEDEN, plReason);
			tempSp.put(PARAM_KEY_MIC, micKodu);
			tempSp.put(PARAM_KEY_ISIN, isinKodu);
			tempSp.put(PARAM_KEY_EK_TANIM, addDefKodu);
			tempSp.put(PARAM_KEY_GONDEREN_HESAP, plSendAccNo);
			tempSp.put(PARAM_KEY_GONDEREN_ALT_HESAP, plSendSubAccNo);
			tempSp.put(PARAM_KEY_ADET, amount);
			tempSp.put(PARAM_KEY_ACIKLAMA, explanation);
			if (correctionMsgId != null && correctionSeqNo != null) {
				tempSp.put(PARAM_KEY_DUZELTME_MESAJ_NO, correctionMsgId);
				tempSp.put(PARAM_KEY_DUZELTME_SIRA_NO, correctionSeqNo);
			}

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			tempSp = CollateralUtil.askForPrivilage(sender, senderMember, CollateralConstants.RT12_PURPOSE_APPROVE);
			
			if (!tempSp.isEmpty()) {
				msgFuncOid = CollateralUtil.getMsgFunctionOid(CollateralConstants.RT12_PURPOSE_APPROVE);
				
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_APPROVE);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER, sender);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, senderMember);
				tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, msgId);
				tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, orderRowNo);

				if (correctionMsgId != null && correctionSeqNo != null) {
					tempSp.remove(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
					tempSp.remove(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
					tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, correctionMsgId);
					tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, correctionSeqNo);
				}
				
				tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX, orderRowNo);
				tempSp.put(PARAM_KEY_MKK_RT_MSG_ID_OID, msgIdOid);
				tempSp.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, msgFuncOid);
				tempSp.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT12_PURPOSE_APPROVE);

				ServiceExecuter.execute(tempSp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_IS_MBR_UPAK <br>
	  
	 * <b>Input: </b>SENDER_MEMBER,RECEIVER_MEMBER, <br>
	 * <b>Output:</b>
	 * <ul>
	 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_IS_MBR_UPAK)
	public SP isMbrUpakAndMicElus(SP spin) throws KSPException {
		SP spOut = new SP();
		
		try {
			String senderMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String receiverMember = spin.getAsString(PARAM_KEY_RECEIVER_MEMBER);
			String userType = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_TYPE).toString();
			
			boolean isUpakMember = false;
			if (!userType.equals(KSPConstants.MKK_KULLANICISI) && StringUtils.isNotEmpty(senderMember) && StringUtils.isNotEmpty(receiverMember)) {
				Member senderMbr = new MemberModel().findByMbrId(senderMember);
				Member rcvMbr    = new MemberModel().findByMbrId(receiverMember);

				isUpakMember = StringUtils.equals(senderMbr.getMemberType().getMbrTypeCode(), KSPConstants.UPAK) || StringUtils.equals(rcvMbr.getMemberType().getMbrTypeCode(), KSPConstants.UPAK);
			}

			spOut.put(PARAM_KEY_RESULT, isUpakMember);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	private static boolean isInvestorExistsForAccount(String mbrId, String accNo) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		tempSp.put(PARAM_KEY_MEMBER_ID, mbrId);
		tempSp.put(PARAM_KEY_ACC_NO   , accNo);
		
		return !ServiceExecuter.execute(tempSp).isEmpty();
	}
}