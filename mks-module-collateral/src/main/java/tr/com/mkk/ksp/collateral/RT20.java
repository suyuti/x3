package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.GIRIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY_DUZELTME;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_CIKIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALAN_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DUZELTME_MESAJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DUZELTME_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CEKILECEK_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERANS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMACI_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMA_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMA_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_TARIHI;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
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
/**
 * Rehin/Teminat Çıkış İşlemleri için yazılmış sınıf.
 * 
 * @author memek
 * @ex-author vdogan
 * @ex-author aguner
 * @param inSp
 * @return outSp
 * @throws KSPException
 * @author gerdogdu
 */
@Component(name = MksComponent.Collateral)
public final class RT20 implements ErrorConstants {

	private static final String PURPOSE = CollateralConstants.RT20_PURPOSE_EXIT_ENTRY;
	
	/**
	 * Orderlardan Bağımsız Olan Bussiness Kontrollerini Yapmak İçin Yazılmış
	 * Bir Servistir.
	 * 
	 * @param inSp
	 * @return
	 * @throws Exception
	 */
	public static SP orderFreeCheck(SP inSp) throws KSPException {
		try {
			String mbrCode      = inSp.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE); // Gönderen Üye Kodu
			String valueDate    = inSp.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE);    // Valör Tarihi
			String csdMbrCode   = inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE);   // Saklamacı Üye Kodu
			String sender       = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);        // Gönderen Kullanıcı
			String senderMember = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER); // Gönderen Üye
			String toAccNo      = inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT);    // SAKLAMA Hesap
			
			String userType = CollateralUtil.getUserType(sender);
			
			CollateralUtil.checkHasPrivilage(sender, senderMember, PURPOSE);

			// Gönderen Üye Kontrol İşlemleri
			CollateralUtil.validateMember(userType, PURPOSE, KSPConstants.SENDER, mbrCode);
			
			// Saklamacı Üye Kontrol İşlemleri
			CollateralUtil.validateMember(userType, PURPOSE, KSPConstants.RECEIVER, csdMbrCode);
			
			// Valor Tarihi Güncel Tarihten Büyük Yada Eşit Olmalıdır
			if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valueDate), new MKKDateTime(true)))
				throw new KSPException(T094_errorCode, "Valör Tarihi Güncel Tarihe Eşit Olmalıdır");

			// Saklama Hesabı Kontrol İşlemleri
			CollateralUtil.validateAccount(userType, PURPOSE, KSPConstants.RECEIVER, csdMbrCode, toAccNo);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * MKK_RT_EXIT_PL_ENTRY
	 * 
	 * Giriş Yapılmış Rehin Teminat Kayıtlarının Çıkışını Sağlamak İçin Yazılmış
	 * Bri Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_EXIT_PL_ENTRY)
	public SP processOrderExitPlEntry(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String valorDate      = inSp.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE);
			String fromMemberCode = inSp.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE);
			String toMemberCode   = inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE);
			String toAccNo        = inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT); // alacakli hesap
			String toSubAccNo     = inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT);
			String plRef          = inSp.getAsString(PARAM_KEY_MKK_RT_REF);
			String isinKodu       = inSp.getAsString(PARAM_KEY_MKK_RT_ISIN);// Isın
			String msgIdOid       = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID);
			String msgId          = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID);
			String sender         = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember   = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String msgFuncOid     = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID);
			String orderRowNo     = inSp.getAsString(PARAM_KEY_MKK_RT_ORDER_NO);// Emir Sıra Numarası
			String plReason       = inSp.getAsString(PARAM_KEY_MKK_RT_NEDEN);// R/T Verme Nedeni
			String micKodu        = inSp.getAsString(PARAM_KEY_MKK_RT_MIC);// Mic
			String addDefKodu     = inSp.getAsString(PARAM_KEY_MKK_RT_EK_TANIM);// Ek Tanım
			String plSendAccNo    = inSp.getAsString(PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO);// Gönderen Yatırımcı Hesap No
			String plSendSubAccNo = inSp.getAsString(PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO);// Gönderen Yatırımcı Alt Hesap NO
			String amount         = inSp.getAsString(PARAM_KEY_MKK_RT_CEKILECEK_ADET);// Teminata Gönderilen Kıymet Adeti
			String explanation    = inSp.getAsString(PARAM_KEY_MKK_RT_EXP);// Açıklama
			
			plRef = plRef.trim();
			if (plRef.equals(""))
				plRef = " ";

			// OID RELATED
			String fromMemberOid = "";
			String toMemberOid = "";
			String fromAccOid = "";
			String toAccOid = ""; // saklama hesap oid
			String plRcvAccOid = ""; // alacak hesap oid
			String fromSubOid = "";
			String toSubOid = "";
			String addDefOid = "";
			String isinMicOid = "";
			String plCustodyAccNo = ""; // saklama hesap
			
			//////////////////////////////////////////////////
			if (toSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
				plCustodyAccNo = toAccNo;
			else if (toSubAccNo.equals(KSPConstants.REHIN_VERILEN_KIYMETLER))
				plCustodyAccNo = plSendAccNo;

			String userType = CollateralUtil.getUserType(sender);

			// From Member
			fromMemberOid = CollateralUtil.getMemberOid(fromMemberCode);

			// To Member
			toMemberOid = CollateralUtil.getMemberOid(toMemberCode);

			// From SubAccount
			fromSubOid = CollateralUtil.getSubAccountOid(plSendSubAccNo);
			if (StringUtils.isEmpty(fromSubOid))
				throw new KSPException(TM44_errorCode, "ALT HESAP KODU TANIMLI OLMALIDIR.");
			
			// To SubACcount
			toSubOid = CollateralUtil.getSubAccountOid(toSubAccNo);
			if (StringUtils.isEmpty(toSubOid))
				throw new KSPException(TM44_errorCode, "ALT HESAP KODU TANIMLI OLMALIDIR");

			String correctionMsgId = null;
			String correctionSeqNo = null;
			
			// Correction Related Information
			if (inSp.existsKey("MKK_RT_MSGID"))
				correctionMsgId = inSp.getAsString("MKK_RT_MSGID");// Correction MsgId

			if (inSp.existsKey(PARAM_KEY_MKK_RT_EMIR_SIRA_NO))
				correctionSeqNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);// Correction Seq No

			// FromAccount
			fromAccOid = CollateralUtil.validateAccount(userType, PURPOSE, KSPConstants.RECEIVER, fromMemberCode, plSendAccNo);

			// ToAccount
			toAccOid = CollateralUtil.validateAccount(userType, PURPOSE, KSPConstants.SENDER, toMemberCode, plCustodyAccNo);

			// alacakli hesap
			plRcvAccOid = CollateralUtil.validateAccount(userType, PURPOSE, KSPConstants.RECEIVER, toMemberCode, toAccNo);

			// Alt Hesap Kontrolü
			CollateralUtil.isSubAccAuthDefined(msgFuncOid, toSubOid, fromSubOid, fromMemberCode, toMemberCode);

			// RT Çeken alt hesap SERB veya TAVB olmalıdır
			if (!(plSendSubAccNo.equals(KSPConstants.SERBEST) || plSendSubAccNo.equals(KSPConstants.TAV)))
				throw new KSPException(ErrorConstants.M086_errorCode, "RT çeken alt hesap SERB veya TAVB olmalıdır!");

			// Isin,Mic
			isinMicOid = CollateralUtil.validateIsinMic(PURPOSE, micKodu, isinKodu, userType);
			if (StringUtils.isEmpty(isinMicOid))
				throw new KSPException(H086_errorCode, "Sistem Hatası. Kıymet Sistemde Tanımlı Değil!.");
				
			// KT143 hata kontrolu
			if (CollateralUtil.isAmountHasKurush(amount)) {
				SP crossListingIsinSP = new SP();
				crossListingIsinSP.setServiceName(MksServiceEnum.GET_CROSS_LIST_ISIN_BY_ISINMICOID);
				crossListingIsinSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
				crossListingIsinSP = ServiceExecuter.execute(crossListingIsinSP);
				if (!crossListingIsinSP.isEmpty() && "0".equals(crossListingIsinSP.getAsString("DIGIT"))) {
					throw new KSPException(ErrorConstants.KT143_errorCode);
				}
			}

			// Ek Tanım Tanımlı Olmalıdır
			addDefOid = CollateralUtil.validateAddDefCode(PURPOSE, addDefKodu, fromMemberCode, userType, KSPConstants.RECEIVER);

			String plListOid = CollateralUtil.findPlList(
					plRef,
					plReason,
					toSubOid,
					fromMemberOid,
					toMemberOid,
					fromAccOid,
					toAccOid,
					plRcvAccOid);

			PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, isinMicOid, addDefOid);
			if (plBalance != null) {

				if (CollateralUtil.isPlExitFlagY(plBalance.getObjid()))
					throw new KSPException(RT26_errorCode, "PL_EXIT_FLAG = Y ise rehin teminat çıkış işlemi yapılamaz");

				if (plBalance.getPlBalance().compareTo(new BigDecimal(amount)) < 0)
					throw new KSPException(B056_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır");
			}
			else
				throw new KSPException(B056_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır");

			// Kıymet sınıfı DİBS ise, Rehin Teminat girilecek adet küsuratlı olamaz (KT131)
			CollateralUtil.checkAmountHasKurush(isinKodu, amount);

			if (correctionMsgId != null && correctionSeqNo != null) {

				// Mesaj REferansını Bulalım
				String refMessageOid = CollateralUtil.getMessageOid(correctionMsgId);
				if (StringUtils.isEmpty(refMessageOid))
					throw new KSPException(MF31_errorCode, "Düzeltilecek Referans Numarası Sistemde Bulunamadı!.");

				PlEntry corrPlEntry = CollateralUtil.findOrderStatus(refMessageOid, correctionSeqNo);
				if (corrPlEntry == null)
					throw new KSPException(M036_errorCode, "Düzeltme Mesaj Id ve Emir Sıra Numarası Tanımlı Olmalıdır");

				if (!corrPlEntry.getOpStat().equals(ONAY_DUZELTME))
					throw new KSPException(M036_errorCode, "Emir Sıra No Durum Kodu DÜzeltme Olmalıdır");

				corrPlEntry.setValorDate(valorDate);
				corrPlEntry.setPlType(RT_CIKIS);
				corrPlEntry.setPlContractno(plRef);
				corrPlEntry.setPlReason(plReason);
				corrPlEntry.setMemberByRcvMbrIdOid(toMemberOid);
				corrPlEntry.setMemberBySdrMbrIdOid(fromMemberOid);
				corrPlEntry.setAccountByRcvAccIdOid(toAccOid);
				corrPlEntry.setAccountBySdrAccIdOid(fromAccOid);
				corrPlEntry.setAccountByPlRcvAccIdOid(plRcvAccOid);
				corrPlEntry.setAmount(new BigDecimal(amount));
				corrPlEntry.setIsinsMicOid(isinMicOid);
				corrPlEntry.setSecAdditionalDefOid(addDefOid);
				corrPlEntry.setSdrSubaccNoOid(fromSubOid);
				corrPlEntry.setRcvSubaccNoOid(toSubOid);
				corrPlEntry.setOpStat(GIRIS);
				corrPlEntry.setPlComment(explanation);
				
				// ELUS icin zorunlu ve tekil olmali!
				CollateralUtil.checkContractNo(corrPlEntry, RT_CIKIS, true);
				
				session.update(corrPlEntry);
			}
			else {
				PlEntry plEntry = new PlEntry();
				plEntry.setMsgIdOid(msgIdOid);
				plEntry.setMsgSeqNo(Long.parseLong(orderRowNo));
				plEntry.setValorDate(valorDate);
				plEntry.setPlType(RT_CIKIS);
				plEntry.setPlContractno(plRef);
				plEntry.setPlReason(plReason);
				plEntry.setMemberByRcvMbrIdOid(toMemberOid);
				plEntry.setAccountByRcvAccIdOid(toAccOid);
				plEntry.setAccountByPlRcvAccIdOid(plRcvAccOid);
				plEntry.setRcvSubaccNoOid(toSubOid);
				plEntry.setIsinsMicOid(isinMicOid);
				plEntry.setSecAdditionalDefOid(addDefOid);
				plEntry.setMemberBySdrMbrIdOid(fromMemberOid);
				plEntry.setAccountBySdrAccIdOid(fromAccOid);
				plEntry.setSdrSubaccNoOid(fromSubOid);
				plEntry.setOpStat(GIRIS);
				plEntry.setPlContractno(plRef);
				plEntry.setAmount(new BigDecimal(amount));
				plEntry.setPlComment(explanation);
				plEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				
				// ELUS icin zorunlu ve tekil olmali!
				CollateralUtil.checkContractNo(plEntry, RT_CIKIS, true);
				
				session.save(plEntry);
			}
			
			session.flush();

			SP tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, orderRowNo);
			tempSp.put(PARAM_KEY_MESSAGE_OID, msgIdOid);
			tempSp.put(PARAM_KEY_MESSAGE_ID, msgId);
			tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, msgFuncOid);
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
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
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
			
			if (correctionMsgId != null && correctionSeqNo != null) {
				tempSp.put(PARAM_KEY_DUZELTME_MESAJ_NO, correctionMsgId);
				tempSp.put(PARAM_KEY_DUZELTME_SIRA_NO, correctionSeqNo);
			}

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			tempSp = CollateralUtil.askForPrivilage(sender, senderMember, CollateralConstants.RT22_PURPOSE_APPROVE);
			
			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_APPROVE);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER, sender);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, senderMember);
				tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, msgId);
				tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, orderRowNo);
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX, orderRowNo);
				tempSp.put(PARAM_KEY_MKK_RT_MSG_ID_OID, msgIdOid);
				tempSp.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, CollateralUtil.getMsgFunctionOid(CollateralConstants.RT22_PURPOSE_APPROVE));
				tempSp.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT22_PURPOSE_APPROVE);
				if (correctionMsgId != null && correctionSeqNo != null) {
					tempSp.remove(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
					tempSp.remove(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
					tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, correctionMsgId);
					tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, correctionSeqNo);
				}

				ServiceExecuter.execute(tempSp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
}