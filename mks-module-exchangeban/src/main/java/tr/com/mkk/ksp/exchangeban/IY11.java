/*
 * Created on Dec 30, 2003
 *
 */
package tr.com.mkk.ksp.exchangeban;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.RefNoGenerator;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchBanLogFieldMapping;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBan;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author memek
 * @ex-author mdemir
 * 
 */
@Component(name = MksComponent.ExchangeBan)
public class IY11 implements ExchangeBanConstants, KSPConstants, ErrorConstants {

	/**
	 * İşlem yasağı giriş onaylama işlemleri yapılır
	 * 
	 * @param spIn
	 * @throws KSPException
	 **/
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_NEW_EXCHANGE_BAN_APPROVE)
	public SP newExchangeBanApprove(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			SP spMessage = getMessageSP(spIn);
			String msgIdOid = spMessage.getAsString(MESSAGE_PARAM_MESSAGE_OID);

			// Suça konu kıymetler için ek tanım dönüşümü yapılabilir kıymet sınıfları (Tüm bakiyelere işlem yaparken kullanılacak)
			SP spBanSecClassesAllBalance = ExchangeBanUtil.getDefinedSecClassSP("EXCH_BAN_BANNABLE_SEC_CLASS_CODES_ALL_BALANCE", "HS,HK");
			// Suça konu kıymetler için ek tanım dönüşümü yapılabilir kıymet sınıfları.
			SP spBanSecClassesCurrent    = ExchangeBanUtil.getDefinedSecClassSP("EXCH_BAN_SUM_OF_BANNABLE_SEC_CLASS_CODES", "3");
			// Suça konu olmayan kıymetler için ek tanım dönüşümü yapılabilir kıymet sınıfları.
			SP spNonBanSecClasses		 = ExchangeBanUtil.getDefinedSecClassSP("EXCH_BAN_SUM_OF_NON_BAN_RELATED_SEC_CLASS_CODES", "1");

			SP vobControlSP    = new SP();
			SP spInstTransform = new SP();
			
			SP spBanInvBalance = new SP();
			spBanInvBalance.setServiceName(MksServiceEnum.EXCHANGEBAN_BAN_BALANCE_OF_INVESTOR);
			spBanInvBalance.putAll(spMessage);
			
			SP spBanSecClasses;
			SP notificationSP = new SP();
			notificationSP.putAll(spMessage);
			
			for (int i = 0; i < spIn.getSize(PARAM_KEY_EXCH_BAN_LIST); i++) {

				String exchBanOid = spIn.getAsString(PARAM_KEY_EXCH_BAN_LIST, i, PARAM_KEY_OBJID);
				ExchangeBan exchBan = ExchangeBanUtil.getExchBan(exchBanOid);
				if (null == exchBan)
					throw new KSPException(IY011_errorCode, "Onayda bekleyen kayıt geçerli olmalıdır.");

				String regNoOid    = Tools.defaultEmptyIfNull(exchBan.getRegNoOid());
				String regNo       = StringUtils.isNotEmpty(regNoOid) ? ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(regNoOid).getAsString(PARAM_KEY_REG_NO) : "";
				String cmbBanAdjNo = exchBan.getCmbBanAdjNo(); 				// Spk Karar No
				String banTypeCode = exchBan.getBanType().getBanTypeCode(); // Yasak Tipi
				String isin = "";
				String mic  = "";
				
				// Tüm bakiyelere işlem yaparken kıymet sınıfları farklı genel parametreden alınıyor 
				if(BAN_TYPE_CODE_TUM_BAKIYELERE_ISLEM_YAP.equals(banTypeCode))
					spBanSecClasses = spBanSecClassesAllBalance;
				else
					spBanSecClasses = spBanSecClassesCurrent;
				
				SP spBanRelIsins = new SP();

				if (null != exchBan.getIsinMicOid()) {
					SP isinMicSP = ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchBan.getIsinMicOid());
					mic  = isinMicSP.getAsString(PARAM_KEY_MIC);
					isin = isinMicSP.getAsString(PARAM_KEY_ISIN);

					// ---------------------------------------------------------------------------------------------------------------------------------------------
					// Suça konu kıymet ile aynı ihraççı tarafından ihraç edilmiş, aynı borsa ve takas kodlu ve isin grup kodu "Eski", "Yeni", "Makbuz", "Rüçhan" olan kıymetler bulunur. 
					// Bulunan kıymetlerdeki bakiyelere de suça konu kıymet prosedürü uygulanır
					// ---------------------------------------------------------------------------------------------------------------------------------------------
					spBanRelIsins = ExchangeBanUtil.getBanRelatedIsins(spBanSecClasses, "", mic, isin);
				}

				String banStartDateStr 	= Tools.defaultEmptyIfNull(exchBan.getBanStartDate()); 	// Yasak Başlangıç Tarihi
				String banEndDateStr   	= Tools.defaultEmptyIfNull(exchBan.getBanEndDate()); 	// Yasak Bitiş Tarihi
				String firstName       	= Tools.defaultEmptyIfNull(exchBan.getFirstName()); 	// Ad
				String lastName 	   	= Tools.defaultEmptyIfNull(exchBan.getLastName()); 		// Soyad
				String title 			= Tools.defaultEmptyIfNull(exchBan.getTitle()); 		// Ünvan
				String mernis 			= Tools.defaultEmptyIfNull(exchBan.getMernis()); 		// TC Kimlik No

				ExchangeBanUtil.controlExchangeBan(regNo, mernis, title, cmbBanAdjNo, mic, isin, banStartDateStr, banEndDateStr, false);

				exchBan.setOpStat(BAN_OP_STAT_YASAK_ONAY);
				EntityUtil.saveOrUpdateEntity(exchBan);

				// referans no üretilip EXCH_BANNED_SECADDDEFS tablosuna kayıt atılır
				String banRefNo = RefNoGenerator.createRefNo(SequenceGenerator.getNextValue("SEQ_BAN_REF_NO").longValue(), "");
				ExchangeBanUtil.insertExchBannedSecadddef(exchBan, banRefNo, exchBan);
				spOut.put(PARAM_KEY_TRANS_BAN_REF_NO, banRefNo);

				// Loglama işlemleri yapılır
				ExchBanLogFieldMapping updatedField = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + OP_STAT);
				ExchangeBanUtil.insertExchangeBanLog(exchBan, msgIdOid, updatedField, BigDecimal.ZERO, BAN_OP_STAT_YASAK_GIRIS, BAN_OP_STAT_YASAK_ONAY);

				SP spNotif = new SP();
				SP spInstTransformResult = null;
				
				// Sicil varsa bakiyeleri al
				if (StringUtils.isNotEmpty(regNoOid)) {
					spBanInvBalance.put(PARAM_KEY_SP_BAN_SEC_CLASSES	, spBanSecClasses); 	// suça konu ek tanım dönüşümü yapılabilir kıymet sınıfları
					spBanInvBalance.put(PARAM_KEY_SP_NON_BAN_SEC_CLASSES, spNonBanSecClasses); 	// suça konu olmayan ek tanım dönüşümü yapılabilir kıymet sınıfları
					spBanInvBalance.put(PARAM_KEY_BAN_TYPE_CODE			, banTypeCode);
					spBanInvBalance.put(PARAM_KEY_REG_NO_OID			, regNoOid);
					spBanInvBalance.put(PARAM_KEY_EXCH_BAN_LIST, 0, PARAM_KEY_SP_BAN_REL_ISINS, spBanRelIsins); // Suça konu kıymetler
					spBanInvBalance.put(PARAM_KEY_EXCH_BAN_LIST, 0, PARAM_KEY_EXCH_BAN_OID, exchBanOid);
					spBanInvBalance.put(PARAM_KEY_EXCH_BAN_LIST, 0, PARAM_KEY_BAN_REF_NO, banRefNo);
					spBanInvBalance.put(PARAM_KEY_CH_IY11, true);
					spNotif = ServiceExecuter.execute(spBanInvBalance);

					// IY11_2 işlem yasağı onay alım işlemleri yasaklama
					spInstTransform.put(PARAM_KEY_REG_NO_OID			, regNoOid);
					spInstTransform.put(PARAM_KEY_BAN_TYPE_CODE			, banTypeCode);
					spInstTransform.put(PARAM_KEY_BAN_REF_NO			, banRefNo);
					spInstTransform.put(PARAM_KEY_EXCH_BAN_OID			, exchBanOid);
					spInstTransform.put(PARAM_KEY_MSG_ID_OID			, msgIdOid);
					spInstTransform.put(PARAM_KEY_VL_END_DATE			, new MKKDateTime(true).toDateString());
					spInstTransform.put(PARAM_KEY_SP_BAN_REL_ISINS		, spBanRelIsins);
					spInstTransform.put(PARAM_KEY_SP_BAN_SEC_CLASSES	, spBanSecClasses);
					spInstTransform.put(PARAM_KEY_SP_NON_BAN_SEC_CLASSES, spNonBanSecClasses);
					spInstTransformResult = convertInstrAddDefCode(spInstTransform);
				}

				Session session = HibernateUtil.getSession();
				
				session.flush();

				// Bildirim burada yapılıyor
				if (isBanTypeCodeSalesConstraint(banTypeCode)) {
					if (null != exchBan.getIsinMicOid()) {
						IsinsMic isinMic = session.get(IsinsMic.class, exchBan.getIsinMicOid());
						
						List<Member> memberList = getBalanceMemberList(regNo, isinMic.getObjid());
						
						for (Member member : memberList) {
							notificationSP.put(PARAM_KEY_REG_NO			, regNo);
							notificationSP.put(PARAM_KEY_BAN_TYPE_CODE	, exchBan.getBanType().getBanTypeCode());
							notificationSP.put(PARAM_KEY_BAN_REF_NO		, ExchangeBanUtil.getRegNoByExcBan(exchBan.getObjid()));
							notificationSP.put(PARAM_KEY_EXCH_BAN_OID	, exchBan.getObjid());
							notificationSP.put(PARAM_KEY_MESSAGE_OID	, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
							notificationSP.put(PARAM_KEY_VL_END_DATE	, MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(exchBan.getBanEndDate())));
							notificationSP.put(PARAM_KEY_ISIN			, isinMic.getIsin().getIsin());
							notificationSP.put(PARAM_KEY_ISIN_DESC		, isinMic.getIsin().getIsinDesc());
							notificationSP.put(PARAM_KEY_MEMBER_TITLE	, member.getTitle());
							notificationSP.put(PARAM_KEY_SPK_KARAR_NO	, exchBan.getCmbBanAdjNo());
							notificationSP.put(PARAM_KEY_MBR_ID			, member.getMbrId());
							notificationSP.put(PARAM_KEY_BAN_START_DATE	, MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(exchBan.getBanStartDate())));
							notificationSP.put(PARAM_KEY_MSG_FUNCTION_OID, ExchangeBanUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(ExchangeBanConstants.PURPOSE_NEW_SALE_BAN_ENTRY_APPROVE).getAsString("MSG_FUNC_OID"));
							
							ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(notificationSP, "", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);
						}
					}
				}
				else
					notifyBanApproveBySonic(spNotif, spMessage);

				// Yasak konan sicile ait INVESTORS tablosundaki kaydın durum kodu yasaklı hale getirilir
				if (!"".equals(regNo) && !isBanTypeCodeSalesConstraint(banTypeCode)) {
					
					SP invSp = ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNO(regNo);
					if (!invSp.getAsString(PARAM_KEY_INV_STAT).equals(INVESTOR_BANNED)) {
						ExchangeBanUtil.call_ACCOUNT_UPDATE_INVESTOR(regNo, INVESTOR_BANNED);
						
						// Yasak koyma ve kaldırma işlemlerinde sicile ait hesaplardan VOB = Evet olan hesap var ise, sicil değişikliğinin TVS'ye bildirilmesi için
						vobControlSP.setServiceName(MksServiceEnum.SERVICE_EXCHANGEBAN_IS_REGISTER_VOB_YES);
						vobControlSP.put(PARAM_KEY_REG_NO, regNo);
						vobControlSP.putAll(spIn);
						ServiceExecuter.execute(vobControlSP);
					}
				}
				
				// Maille bildirim burada yapılıyor Önce güncellenen talimatların bildirim kaydı oluşturuluyor.
				if (StringUtils.isNotEmpty(regNo) && null != spInstTransformResult) {
					SP spNotifInstrEmail = new SP();
					spNotifInstrEmail.put(PARAM_KEY_REG_NO			, regNo);
					spNotifInstrEmail.put(PARAM_KEY_CMB_BAN_ADJ_NO	, cmbBanAdjNo);
					spNotifInstrEmail.put(PARAM_KEY_MSG_ID_OID		, msgIdOid);
					spNotifInstrEmail.put(PARAM_KEY_SP_NOTIF_INSTR	, spInstTransformResult);
					
					notifyUpdatedInstrByEmail(spNotifInstrEmail, spMessage);
				}

				// Aktif statüde başka yasak kaydı varsa maille bildirim yapılmayacak yoksa yapılacak
				boolean isAnotherBanTypeExists = false;
				String bantype = null;
				boolean activeExchBanStat = ExchangeBanUtil.hasActiveExchBan(exchBanOid, regNoOid, mernis, title, firstName, lastName);
				
				SP spout = ExchangeBanUtil.getActiveExchBan(exchBanOid, regNoOid, mernis, title, firstName, lastName);
				for (int j = 0; j < spout.getSize(PARAM_KEY_BAN_TYPES); j++) {
					bantype = spout.getAsString(PARAM_KEY_BAN_TYPES, j, PARAM_KEY_BAN_TYPE);
					if (bantype.equals(BAN_TYPE_CODE_BAKIYELERE_ISLEM_YAP) || bantype.equals(BAN_TYPE_CODE_YASAGA_KONU_BAKIYEYE_ISLEM_YAP) 
							|| bantype.equals(BAN_TYPE_CODE_BAKIYE_ISLEMI_YAPMA) || bantype.equals(BAN_TYPE_CODE_TUM_BAKIYELERE_ISLEM_YAP))
						isAnotherBanTypeExists = true;
				}
				
				if ((!activeExchBanStat || !isAnotherBanTypeExists) && !isBanTypeCodeSalesConstraint(banTypeCode)) {
					SP spNotifEmail = new SP();
					spNotifEmail.put(PARAM_KEY_EXCH_BAN_OID	, exchBanOid);
					spNotifEmail.put(PARAM_KEY_REG_NO		, regNo);
					spNotifEmail.put(PARAM_KEY_MERNIS		, mernis);
					spNotifEmail.put(PARAM_KEY_TITLE		, title);
					spNotifEmail.put(PARAM_KEY_FIRST_NAME	, firstName);
					spNotifEmail.put(PARAM_KEY_LAST_NAME	, lastName);
					
					notifyToAllMembersByEmail(spNotifEmail, spMessage);
				}
				
				// Yasak Koyulan sicile ait bilgiler, SPK'ya bildirilmek üzere, aşağıdaki parametreler ve EXCH_BAN_NOTIF_FOR_SPK mesaj fonksiyonu ile bildirim sistemine iletilir.
				Investor investor = null;
				if (!regNoOid.equals(""))
					investor = session.get(Investor.class, regNoOid);

				if (!isBanTypeCodeSalesConstraint(banTypeCode)) {

					SP spNotifSPK = new SP();
					spNotifSPK.putAll(spMessage);
					spNotifSPK.remove(PARAM_KEY_MSG_FUNCTION_OID);
					
					spNotifSPK.put(PARAM_KEY_PURPOSE, ExchangeBanConstants.PURPOSE_IY_EXCH_BAN_NOTIF_FOR_SPK);
					
					if (investor != null) {
						spNotifSPK.put(PARAM_KEY_REGISTRY_NO	, investor.getRegistryNo());
						spNotifSPK.put(PARAM_KEY_TCKN			, investor.getMernis());
						spNotifSPK.put(PARAM_KEY_FIRST_NAME		, investor.getFirstName());
						spNotifSPK.put(PARAM_KEY_LAST_NAME		, investor.getLastName());
						spNotifSPK.put(PARAM_KEY_TITLE			, investor.getTitle());
						spNotifSPK.put(PARAM_KEY_MOTHER_NAME	, investor.getMotherName());
						spNotifSPK.put(PARAM_KEY_FATHER_NAME	, investor.getFatherName());
						spNotifSPK.put(PARAM_KEY_BIRTH_DATE		, (null != investor.getBirthDate()) ? investor.getBirthDate() : "");
						spNotifSPK.put(PARAM_KEY_BIRTH_PLACE	, investor.getBirthPlace());
						spNotifSPK.put(PARAM_KEY_TAX_NO			, investor.getTaxNo());
						spNotifSPK.put(PARAM_KEY_CMB_BAN_ADJ_NO	, exchBan.getCmbBanAdjNo());
						spNotifSPK.put(PARAM_KEY_ISIN			, isin);
						spNotifSPK.put(PARAM_KEY_BAN_START_DATE	, banStartDateStr);
						spNotifSPK.put(PARAM_KEY_BAN_END_DATE	, banEndDateStr);
					}
					else {
						spNotifSPK.put(PARAM_KEY_REGISTRY_NO	, regNo);
						spNotifSPK.put(PARAM_KEY_TCKN			, mernis);
						spNotifSPK.put(PARAM_KEY_FIRST_NAME		, firstName);
						spNotifSPK.put(PARAM_KEY_LAST_NAME		, lastName);
						spNotifSPK.put(PARAM_KEY_TITLE			, title);
						spNotifSPK.put(PARAM_KEY_MOTHER_NAME	, exchBan.getMotherName());
						spNotifSPK.put(PARAM_KEY_FATHER_NAME	, exchBan.getFatherName());
						spNotifSPK.put(PARAM_KEY_BIRTH_DATE		, (null != exchBan.getBirthDate()) ? exchBan.getBirthDate() : "");
						spNotifSPK.put(PARAM_KEY_BIRTH_PLACE	, "");
						spNotifSPK.put(PARAM_KEY_TAX_NO			, exchBan.getTaxNo());
						spNotifSPK.put(PARAM_KEY_CMB_BAN_ADJ_NO	, exchBan.getCmbBanAdjNo());
						spNotifSPK.put(PARAM_KEY_ISIN			, isin);
						spNotifSPK.put(PARAM_KEY_BAN_START_DATE	, banStartDateStr);
						spNotifSPK.put(PARAM_KEY_BAN_END_DATE	, banEndDateStr);
					}
					
					ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spNotifSPK, "", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * Sicile ait bakiyenin çekilip ektanım dönüşümünün yapıldığı servistir. IY11 ve IY24 usecaseleri bu servisi kullanmaktadır. 
	 * Ektanımı dönüştürme şekli açısından bu iki usecase birbirinden farklılık göstermektedir.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_BAN_BALANCE_OF_INVESTOR)
	public SP banBalanceOfInvestor(SP spIn) throws KSPException {
		SP spNotif = new SP();

		try {
			Session session = HibernateUtil.getSession();

			boolean chIsIY11 = spIn.existsKey(PARAM_KEY_CH_IY11); // IY11 veya (IY24-IY26) kanalından geldiğini belirten parametre.
			boolean chIsIY24 = spIn.existsKey(PARAM_KEY_CH_IY24); // IY24 kanalından geldiğini belirten parametre.

			String banTypeCode = null;
			if (chIsIY11)
				banTypeCode = spIn.getAsString(PARAM_KEY_BAN_TYPE_CODE);

			SP spBanSecClasses    = spIn.get(PARAM_KEY_SP_BAN_SEC_CLASSES).toSP(); 		// suça konu ek tanım dönüşümü yapılabilir kıymet sınıfları
			SP spNonBanSecClasses = spIn.get(PARAM_KEY_SP_NON_BAN_SEC_CLASSES).toSP(); 	// suça konu olmayan ek tanım dönüşümü yapılabilir kıymet sınıfları

			SP spMessage = getMessageSP(spIn);
			
			int notifIdx = 0;

			String regNoOid = spIn.getAsString(PARAM_KEY_REG_NO_OID);
			String regNo 	= ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(regNoOid).getAsStringNotFound(PARAM_KEY_REG_NO);

			// -----------------------------------------------------------------------------------------------------------------
			// İşlem yasağına tabi kıymet sınıfları EXCH_BAN_SUM_OF_SEC_CLASS_CODES parametresiyle belirlenir. 
			// Bu parametrenin (default değeri HISSE_SENEDI + BORSA_YATIRIM_FONU) değerine göre ilgili bakiyeler çekilir.
			// -----------------------------------------------------------------------------------------------------------------

			String logPrefix;
			
			for (int i = 0; i < spIn.getSize(PARAM_KEY_EXCH_BAN_LIST); i++) {
				SP spBanRelIsins = spIn.get(PARAM_KEY_EXCH_BAN_LIST, i, PARAM_KEY_SP_BAN_REL_ISINS).toSP(); // suça konu kiymetler
				if (spBanRelIsins.isEmpty() && !BAN_TYPE_CODE_TUM_BAKIYELERE_ISLEM_YAP.equals(banTypeCode) )
					chIsIY11 = false;
				
				String banRefNo   = spIn.getAsString(PARAM_KEY_EXCH_BAN_LIST, i, PARAM_KEY_BAN_REF_NO);
				String exchBanOid = spIn.getAsString(PARAM_KEY_EXCH_BAN_LIST, i, PARAM_KEY_EXCH_BAN_OID);
				
				ExchangeBan exchBan = session.get(ExchangeBan.class, exchBanOid);
				
				String balMic;
				String balIsin;
				String balAddDefCode;
				String balSubAccCode;
				String balSubAccCodeOid;
				String balIsinMicOid;
				String balAmount;
				String balMbr;
				String balMbrOid;
				String balAccNo;
				String balAccOid;
				SP spTransform = new SP(); 		// ek tanım dönüşümünü kontrolü için
				SP spTransformResult = null; 	// ek tanım dönüşümünden dönen sonuçları tutar

				SP spBalance = ExchangeBanUtil.call_INSTRUCTION_GET_BALANCE_BY_REG_NO(regNoOid, spBanSecClasses);
				
				logPrefix = String.format("[ exchbanOid: %s, banRefNo: %s ] ", exchBanOid, banRefNo);
				
				TempBalance tempBalance;
				for (int j = 0; j < spBalance.getSize(BALANCE); j++) {
					spTransform.put(PARAM_KEY_MESSAGE_OID, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
					
					balMic 			 = spBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_MIC);
					balIsin 		 = spBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_ISIN);
					balAddDefCode 	 = spBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_ADD_DEF_CODE);
					balSubAccCode 	 = spBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_SUB_ACC_CODE);
					balSubAccCodeOid = spBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_SUB_ACC_CODE_OBJID);
					balMbr 			 = spBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_MBR_ID);
					balMbrOid 		 = spBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_MBR_OBJID);
					balAccNo		 = spBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_ACC_NO);
					balAccOid		 = spBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_ACC_OBJID);
					balIsinMicOid	 = spBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_ISIN_MIC_OBJID);
					balAmount 		 = spBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_BALANCE);

					MkkLogger.log(MkkLevel.INFO, String.format("%s %d. bakiye >> Uye: %s /Hesap: %s /Alt Hesap: %s /Mic: %s /Isin: %s /Ek tanim: %s /Adet: %s",
							logPrefix, (j + 1), balMbr, balAccNo, balSubAccCode, balMic, balIsin, balAddDefCode, balAmount));

					// -----------------------------------------------------------------------------------------------
					// Alt hesap kodu "RHNA","RHNV","HACZ" dışındakiler için
					// -----------------------------------------------------------------------------------------------
					if (!(REHIN_ALINAN_KIYMETLER.equals(balSubAccCode) || REHIN_VERILEN_KIYMETLER.equals(balSubAccCode) || HACZ.equals(balSubAccCode))) {

						spTransform.put(PARAM_KEY_SP_BAN_REL_ISINS		, spBanRelIsins);
						spTransform.put(PARAM_KEY_SP_BAN_SEC_CLASSES	, spBanSecClasses);
						spTransform.put(PARAM_KEY_SP_NON_BAN_SEC_CLASSES, spNonBanSecClasses);
						spTransform.putAll(spMessage);

						if (chIsIY11)
							spTransform.put(PARAM_KEY_BAN_TYPE_CODE, banTypeCode);

						spTransform.put(PARAM_KEY_EXCH_BAN_OID		, exchBanOid);
						spTransform.put(PARAM_KEY_TRANS_BAN_REF_NO	, banRefNo);
						spTransform.put(PARAM_KEY_ISIN				, balIsin);
						spTransform.put(ADD_DEF_CODE				, balAddDefCode);
						spTransform.put(PARAM_KEY_MBR_OBJID			, balMbrOid);
						spTransform.put(PARAM_KEY_ACC_OBJID			, balAccOid);
						spTransform.put(PARAM_KEY_SUB_ACC_CODE		, balSubAccCode);
						spTransform.put(SUB_ACC_CODE_OBJID			, balSubAccCodeOid);
						spTransform.put(PARAM_KEY_ISIN_MIC_OID		, balIsinMicOid);
						spTransform.put(PARAM_KEY_BALANCE			, balAmount);

						spTransformResult = controlBalanceAndPerformTransformation(spTransform, chIsIY11, chIsIY24);

						if (spTransformResult.existsKey(PARAM_KEY_IS_TRANSFORMED)) {
							// For Notification
							tempBalance = new TempBalance(balMbr, balAccNo, balSubAccCode, balIsin, balMic, balAddDefCode, balAmount);
							put2NotifSP(spNotif, notifIdx, tempBalance, spTransformResult.getAsString(NEW_ADD_DEF_CODE), spTransformResult.getAsString(PARAM_KEY_IS_TRANSFORMED), spTransformResult.existsKey(PARAM_KEY_ERROR_T073));
							
							notifIdx++;
						}
						
						spTransform.clear();
						spTransformResult.clear();
					}
				}

				String plBalMic;
				String plBalIsin;
				String plBalAddDefCode;
				String plBalSubAccCode;
				String plBalSubAccCodeOid;
				String plBalIsinMicOid;
				String plBalAmount;
				String plBalMbrId;
				String plBalMbrOid;
				String plBalAccNo;
				String plBalAccOid;
				String plListOid;
				
				SP spPlBalance = ExchangeBanUtil.call_COLLATERAL_GET_RTBALANCE_BY_REG_NO(regNo);

				for (int j = 0; j < spPlBalance.getSize(BALANCE); j++) {
					plBalMic 			= spPlBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_MIC);
					plBalIsin 			= spPlBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_ISIN);
					plBalAddDefCode 	= spPlBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_ADD_DEF_CODE);
					plBalSubAccCode 	= spPlBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_SUB_ACC_CODE); // RCV_SUBACCOUNT
					plBalSubAccCodeOid	= spPlBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_SUB_ACC_CODE_OBJID); // RCV_SUBACCOUNT
					plBalMbrId 			= spPlBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_RCV_MBR_ID);
					plBalMbrOid 		= spPlBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_RCV_MBR_OBJID);
					plBalAccNo 			= spPlBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_RCV_ACC_NO);
					plBalAccOid 		= spPlBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_RCV_ACC_OBJID);
					plBalIsinMicOid 	= spPlBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_ISIN_MIC_OBJID);
					plBalAmount 		= spPlBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_BALANCE);
					plListOid 			= spPlBalance.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_PL_LIST_OID);

					MkkLogger.log(MkkLevel.INFO, String.format("%s %d. rehin bakiye >> Uye: %s /Hesap: %s /Alt Hesap: %s /Mic: %s /Isin: %s /Ek tanim: %s /Adet: %s",
							logPrefix, (j + 1), plBalMbrId, plBalAccNo, plBalSubAccCode, plBalMic, plBalIsin, plBalAddDefCode, plBalAmount));
	
					if (new BigDecimal(plBalAmount).compareTo(new BigDecimal(0)) > 0) {
						spTransform.put(PARAM_KEY_SP_BAN_REL_ISINS, spBanRelIsins);
						spTransform.put(PARAM_KEY_SP_BAN_SEC_CLASSES, spBanSecClasses);
						spTransform.put(PARAM_KEY_SP_NON_BAN_SEC_CLASSES, spNonBanSecClasses);
						spTransform.putAll(spMessage);

						if (chIsIY11)
							spTransform.put(PARAM_KEY_BAN_TYPE_CODE, banTypeCode);

						spTransform.put(PARAM_KEY_EXCH_BAN_OID		, exchBanOid);
						spTransform.put(PARAM_KEY_TRANS_BAN_REF_NO	, banRefNo);
						spTransform.put(PARAM_KEY_ISIN				, plBalIsin);
						spTransform.put(PARAM_KEY_ADD_DEF_CODE		, plBalAddDefCode);
						spTransform.put(PARAM_KEY_MBR_OBJID			, plBalMbrOid);
						spTransform.put(PARAM_KEY_ACC_OBJID			, plBalAccOid);
						spTransform.put(PARAM_KEY_SUB_ACC_CODE		, plBalSubAccCode);
						spTransform.put(PARAM_KEY_SUB_ACC_CODE_OBJID, plBalSubAccCodeOid);
						spTransform.put(PARAM_KEY_ISIN_MIC_OID		, plBalIsinMicOid);
						spTransform.put(PARAM_KEY_BALANCE			, plBalAmount);
						spTransform.put(PARAM_KEY_PL_LIST_OID		, plListOid);

						spTransformResult = controlBalanceAndPerformTransformation(spTransform, chIsIY11, chIsIY24);

						if (spTransformResult.existsKey(PARAM_KEY_IS_TRANSFORMED)) {
							// For Notification
							tempBalance = new TempBalance(plBalMbrId, plBalAccNo, plBalSubAccCode, plBalIsin, plBalMic, plBalAddDefCode, plBalAmount);
							put2NotifSP(spNotif, notifIdx, tempBalance, spTransformResult.getAsString(NEW_ADD_DEF_CODE), spTransformResult.getAsString(PARAM_KEY_IS_TRANSFORMED), spTransformResult.existsKey(PARAM_KEY_ERROR_T073));
							
							SP spPlList = ExchangeBanUtil.call_COLLATERAL_GET_PL_LIST_BY_OID(plListOid);

							SP spNotifPlDet = new SP();
							spNotifPlDet.put(PARAM_KEY_PL_SENDER_MEMBER    , ExchangeBanUtil.call_ACCOUNT_GET_MEMBER_BY_OID(spPlList.getAsString(PARAM_KEY_SENDER_MEMBER)).getAsString(PARAM_KEY_MBR_ID));
							spNotifPlDet.put(PARAM_KEY_PL_SENDER_ACCOUNT   , ExchangeBanUtil.call_ACCOUNT_GET_ACCOUNT_BY_OID(spPlList.getAsString(PARAM_KEY_SENDER_ACCOUNT)).getAsString(PARAM_KEY_ACC_NO));
							spNotifPlDet.put(PARAM_KEY_PL_SENDER_SUBACCOUNT, ExchangeBanUtil.call_ACCOUNT_GET_SUBACCOUNT_BY_OID(spPlList.getAsString("SENDER_SUBACCOUNT")).getAsString("subAccCode"));

							if (REHIN_ALINAN_KIYMETLER.equals(plBalSubAccCode) && (isBanTypeCodeSalesConstraint(banTypeCode))) {

								SP notifSP = ExchangeBanUtil.getPlBalanceByPlOid(plListOid);
								notifSP.putAll(spTransform);
								
								List<Member> list = getBalanceMemberList(regNo, plBalIsinMicOid, notifSP.getAsString("SENDER_MEMBER_RHNA"));
								
								if (list.isEmpty()) {
									notifSP.put(PARAM_KEY_MBR_ID, notifSP.getAsString("SENDER_MEMBER_RHNA"));
									notifSP.put(PARAM_KEY_TYPE, YASAK_ISLEMLERI);
									notifSP.put(PARAM_KEY_PURPOSE, ExchangeBanConstants.PURPOSE_NEW_SALE_BAN_ENTRY_APPROVE);
									notifSP.put(PARAM_KEY_BAN_START_DATE, MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(exchBan.getBanStartDate())));
									notifSP.put(PARAM_KEY_VL_END_DATE, MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(exchBan.getBanEndDate())));
									ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(notifSP, "", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);
								}

								notifSP.put(PARAM_KEY_MBR_ID		, plBalMbrId);
								notifSP.put(PARAM_KEY_TYPE			, YASAK_ISLEMLERI);
								notifSP.put(PARAM_KEY_PURPOSE		, ExchangeBanConstants.PURPOSE_NEW_SALE_BAN_ENTRY_APPROVE);
								notifSP.put(PARAM_KEY_BAN_START_DATE, MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(exchBan.getBanStartDate())));
								notifSP.put(PARAM_KEY_VL_END_DATE	, MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(exchBan.getBanEndDate())));
								
								ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(notifSP, "", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);
							}
							
							spNotifPlDet.put(PARAM_KEY_PL_RECEIVER_MEMBER	  , plBalMbrId);
							spNotifPlDet.put(PARAM_KEY_PL_RECEIVER_ACCOUNT	  , plBalAccNo);
							spNotifPlDet.put(PARAM_KEY_PL_RECEIVER_SUBACCOUNT , plBalSubAccCode);
							spNotifPlDet.put(PARAM_KEY_PL_CONTRACT_NO		  , spPlList.getAsString(PARAM_KEY_CONTRACT_NO));
							spNotifPlDet.put(PARAM_KEY_PL_REASON			  , spPlList.getAsString(PARAM_KEY_REASON));

							spNotif.put(PARAM_KEY_BALANCE, notifIdx, PARAM_KEY_PL_DETAIL, spNotifPlDet);
							notifIdx++;
						}

						spTransform.clear();
						spTransformResult.clear();
					}
				}

				MkkLogger.log(MkkLevel.INFO, "Yatırımcının HACZ althesabındaki bakiyelerini çekme işlemine başlandı...");
				SP spDistBalance = ExchangeBanUtil.call_DISTRESS_GET_DISTBALANCE_BY_REG_NO(regNo);
				MkkLogger.log(MkkLevel.INFO, "Yatırımcının HACZ althesabındaki bakiyelerini çekme işlemi tamamlandı... Toplam: " + spDistBalance.getSize(BALANCE) + " bakiye ");

				String distBalMic;
				String distBalIsin;
				String distBalAddDefCode;
				String distBalSubAccCode;
				String distBalSubAccCodeOid;
				String distBalIsinMicOid;
				String distBalAmount;
				String distBalMbr;
				String distBalMbrOid;
				String distBalAccNo;
				String distBalAccOid;
				String distListOid;

				for (int j = 0; j < spDistBalance.getSize(BALANCE); j++) {
					distBalMic 			 = spDistBalance.get(PARAM_KEY_BALANCE, j, PARAM_KEY_MIC).toString();
					distBalIsin 		 = spDistBalance.get(PARAM_KEY_BALANCE, j, PARAM_KEY_ISIN).toString();
					distBalAddDefCode 	 = spDistBalance.get(PARAM_KEY_BALANCE, j, PARAM_KEY_ADD_DEF_CODE).toString();
					distBalSubAccCode 	 = HACZ;
					distBalSubAccCodeOid = ExchangeBanUtil.call_ACCOUNT_GET_SUBACCOUNT_FROM_CODE(distBalSubAccCode).getAsString("subAccOid");
					distBalMbr 			 = spDistBalance.get(PARAM_KEY_BALANCE, j, PARAM_KEY_MBR_ID).toString();
					distBalMbrOid 		 = spDistBalance.get(PARAM_KEY_BALANCE, j, PARAM_KEY_MBR_OBJID).toString();
					distBalAccNo 		 = spDistBalance.get(PARAM_KEY_BALANCE, j, PARAM_KEY_ACC_NO).toString();
					distBalAccOid 		 = spDistBalance.get(PARAM_KEY_BALANCE, j, PARAM_KEY_ACC_OBJID).toString();
					distBalIsinMicOid	 = spDistBalance.get(PARAM_KEY_BALANCE, j, PARAM_KEY_ISIN_MIC_OBJID).toString();
					distBalAmount		 = spDistBalance.get(PARAM_KEY_BALANCE, j, PARAM_KEY_BALANCE).toString();
					distListOid 		 = spDistBalance.get(PARAM_KEY_BALANCE, j, PARAM_KEY_DIST_LIST_OID).toString();

					MkkLogger.log(MkkLevel.INFO, String.format("%s %d. haciz bakiye >> Uye: %s /Hesap: %s /Alt Hesap: %s /Mic: %s /Isin: %s /Ek tanim: %s /Adet: %s",
							logPrefix, (j + 1), distBalMbr, distBalAccNo, distBalSubAccCode, distBalMic, distBalIsin, distBalAddDefCode, distBalAmount));

					if (new BigDecimal(distBalAmount).compareTo(BigDecimal.ZERO) > 0) {

						spTransform.put(PARAM_KEY_SP_BAN_REL_ISINS, spBanRelIsins);
						spTransform.put(PARAM_KEY_SP_BAN_SEC_CLASSES, spBanSecClasses);
						spTransform.put(PARAM_KEY_SP_NON_BAN_SEC_CLASSES, spNonBanSecClasses);
						spTransform.putAll(spMessage);

						if (chIsIY11)
							spTransform.put(PARAM_KEY_BAN_TYPE_CODE, banTypeCode);

						spTransform.put(PARAM_KEY_EXCH_BAN_OID			, exchBanOid);
						spTransform.put(PARAM_KEY_TRANS_BAN_REF_NO		, banRefNo);
						spTransform.put(PARAM_KEY_ISIN					, distBalIsin);
						spTransform.put(PARAM_KEY_ADD_DEF_CODE			, distBalAddDefCode);
						spTransform.put(PARAM_KEY_MBR_OBJID				, distBalMbrOid);
						spTransform.put(PARAM_KEY_ACC_OBJID				, distBalAccOid);
						spTransform.put(PARAM_KEY_SUB_ACC_CODE			, distBalSubAccCode);
						spTransform.put(PARAM_KEY_SUB_ACC_CODE_OBJID	, distBalSubAccCodeOid);
						spTransform.put(PARAM_KEY_ISIN_MIC_OID			, distBalIsinMicOid);
						spTransform.put(PARAM_KEY_BALANCE				, distBalAmount);
						spTransform.put(PARAM_KEY_DIST_LIST_OID			, distListOid);

						spTransformResult = controlBalanceAndPerformTransformation(spTransform, chIsIY11, chIsIY24);

						if (spTransformResult.existsKey(PARAM_KEY_IS_TRANSFORMED)) {
							// For Notification
							tempBalance = new TempBalance(distBalMbr, distBalAccNo, distBalSubAccCode, distBalIsin, distBalMic, distBalAddDefCode, distBalAmount);
							put2NotifSP(spNotif, notifIdx, tempBalance, spTransformResult.getAsString(NEW_ADD_DEF_CODE), spTransformResult.getAsString(PARAM_KEY_IS_TRANSFORMED), spTransformResult.existsKey(PARAM_KEY_ERROR_T073));
							
							SP spDistList = ExchangeBanUtil.call_DISTRESS_GET_HC_LIST_BY_OID(distListOid);

							SP spNotifHcDet = new SP();
							spNotifHcDet.put(PARAM_KEY_HC_SENDER_MEMBER		, ExchangeBanUtil.call_ACCOUNT_GET_MEMBER_BY_OID(spDistList.getAsString("MKK_HC_FROM_MBR_OID")).getAsString(PARAM_KEY_MBR_ID));
							spNotifHcDet.put(PARAM_KEY_HC_SENDER_ACCOUNT	, ExchangeBanUtil.call_ACCOUNT_GET_ACCOUNT_BY_OID(spDistList.getAsString("MKK_HC_ACC_OID")).getAsString(PARAM_KEY_ACC_NO));
							spNotifHcDet.put(PARAM_KEY_HC_SENDER_SUBACCOUNT	, ExchangeBanUtil.call_ACCOUNT_GET_SUBACCOUNT_BY_OID(spDistList.getAsString("MKK_HC_SUB_ACC_OID")).getAsString("subAccCode"));
							spNotifHcDet.put(PARAM_KEY_HC_INV_REG_NO		, ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(spDistList.getAsString("MKK_HC_INV_REG_NO_OID")).getAsString(PARAM_KEY_REG_NO));

							spNotif.put(PARAM_KEY_BALANCE, notifIdx, PARAM_KEY_HC_DETAIL, spNotifHcDet);
							notifIdx++;
						}

						spTransform.clear();
						spTransformResult.clear();
					}
				}
			}
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spNotif;
	}

	/**
	 * Ek tanım dönüşümlerinden önce gerekli kontrolleri yapar ve ek tanım dönüşüm işlemlerini çağırır
	 * 
	 * @param session
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	private static SP controlBalanceAndPerformTransformation(SP spTransform, boolean chIsIY11, boolean chIsIY24) throws KSPException {
		SP spResult = new SP();
		try {
			SP spBanRelIsins 	  = spTransform.get(PARAM_KEY_SP_BAN_REL_ISINS).toSP(); 		// suça konu kıymetler
			SP spBanSecClasses	  = spTransform.get(PARAM_KEY_SP_BAN_SEC_CLASSES).toSP();	  	// suça konu kıymetler için ek tanım dönüşümü yapılabilir kıymet sınıfları.
			SP spNonBanSecClasses = spTransform.get(PARAM_KEY_SP_NON_BAN_SEC_CLASSES).toSP(); 	// suça konu olmayan kıymetler için ek tanım dönüşümü yapılabilir kıymet sınıfları.

			String banTypeCode = null;
			if (chIsIY11)
				banTypeCode = spTransform.getAsString(PARAM_KEY_BAN_TYPE_CODE);

			String exchBanOid		= spTransform.getAsString(PARAM_KEY_EXCH_BAN_OID);
			String banRefNo			= spTransform.getAsString(PARAM_KEY_TRANS_BAN_REF_NO); 		// ek tanım dönüşümü için üretilen referans no
			String balIsin			= spTransform.getAsString(PARAM_KEY_ISIN); 					// yatırımcının bakiyesine ait kıymet
			String balAddDefCode	= spTransform.getAsString(PARAM_KEY_ADD_DEF_CODE); 			// yatırımcının bakiyesine ait ek tanım
			String balMbrOid		= spTransform.getAsString(PARAM_KEY_MBR_OBJID); 			// yatırımcının bakiyesine ait üye objidsi
			String balAccOid		= spTransform.getAsString(PARAM_KEY_ACC_OBJID);				// yatırımcının bakiyesine ait hesap objidsi
			String balSubAccCode	= spTransform.getAsString(PARAM_KEY_SUB_ACC_CODE); 			// yatırımcının bakiyesine ait alt hesap kodu
			String balSubAccCodeOid	= spTransform.getAsString(PARAM_KEY_SUB_ACC_CODE_OBJID); 	// yatırımcının bakiyesine ait alt hesap objidsi
			String balIsinMicOid 	= spTransform.getAsString(PARAM_KEY_ISIN_MIC_OID);		 	// yatırımcının bakiyesine ait isinmic objidsi
			String balAmount 		= spTransform.getAsString(PARAM_KEY_BALANCE); 				// yatırımcının bakiyesine ait miktar
			String plListOid 		= spTransform.getAsStringNotFound(PARAM_KEY_PL_LIST_OID);
			String distListOid 		= spTransform.getAsStringNotFound(PARAM_KEY_DIST_LIST_OID);
			String msgIdOid		    = spTransform.getAsString(MESSAGE_MESSAGE_OID);
			String sender 		    = spTransform.getAsString(MESSAGE_SENDER_USER);

			ExchangeBan exchBan = ExchangeBanUtil.getExchBan(exchBanOid);

			// Bakiye loglama işleminde eğer ek tanım değişmemişse eski ve yeni ektanım mevcut ek tanım olarak atılacak
			String oldAddDefCodeOid = ExchangeBanUtil.call_SECURITIES_GET_ADDITIONAL_DEF(balAddDefCode, "").getAsString(PARAM_KEY_ADD_DEF_OID);
			String newAddDefCodeOid = oldAddDefCodeOid;

			if (chIsIY11) {
				// ---------------------------------------------------------------------------------------------
				// IY11 kanalından gelen işlemler için yapılan kontroller ve ektanım dönüşümü!!!!
				// ---------------------------------------------------------------------------------------------
				// "Bakiyelere işlem yap" ve "suça konu bakiyelere işlem yap" seçildiğinde yapılan işlemler
				// ---------------------------------------------------------------------------------------------
				if (!BAN_TYPE_CODE_BAKIYE_ISLEMI_YAPMA.equals(banTypeCode)) {
					
					// Ektanımın 4. harfi 'Y' olmayan kıymetler için yasak işlemi yapılır
					if (ExchangeBanUtil.isBannable(balAddDefCode) || isBanTypeCodeSalesConstraint(banTypeCode)) {
						
						// Suça konu ek tanım dönüşüm prosedürü
						if (BAN_TYPE_CODE_TUM_BAKIYELERE_ISLEM_YAP.equals(banTypeCode) || isIsinInBanRelIsins(balIsin, spBanRelIsins)) {
							// -----------------------------------------------------------------------------------------------------------------
							// İlgili kıymetin kıymet sınıfı suça konu kıymetler için ek tanım dönüşümü yapılabilir kıymet sınıfları içindeyse
							// -----------------------------------------------------------------------------------------------------------------
							if (ExchangeBanUtil.isInDefinedSecClasses(balIsin, spBanSecClasses))
								spResult = transformAddDefCodeForIY11(banTypeCode, exchBan, balIsinMicOid, balAddDefCode, banRefNo, true);
							else
								MkkLogger.log(MkkLevel.INFO, balIsin + " kiymeti yasaklanabilecek kiymet siniflari icinde degil. Kiymet yasaklanmayacak. ");
						}
						else {
							// ----------------------------------------------------------------------------
							// ********* Suça konu olmayan ek tanım dönüşüm prosedürü *************
							// Sadece bakiyelere işlem yap seçeneği seçildiğinde uygulanır
							// ----------------------------------------------------------------------------
							if (BAN_TYPE_CODE_BAKIYELERE_ISLEM_YAP.equals(banTypeCode)) {
								// -------------------------------------------------------------------------------------------------------------------------
								// İlgili kıymetin kıymet sınıfı suça konu olmayan kıymetler için ek tanım dönüşümü yapılabilir kıymet sınıfları içindeyse
								// -------------------------------------------------------------------------------------------------------------------------
								if (ExchangeBanUtil.isInDefinedSecClasses(balIsin, spNonBanSecClasses)) {
									if (ADD_DEF_DIGIT_KAPALI != ExchangeBanUtil.getAddDefDigit(balAddDefCode, 1))
										spResult = transformAddDefCodeForIY11(banTypeCode, exchBan, balIsinMicOid, balAddDefCode, banRefNo, false);
									else
										MkkLogger.log(MkkLevel.INFO, balAddDefCode + " ektanımının ilk digiti K. Kiymet yasaklanmayacak.");
								}
								else
									MkkLogger.log(MkkLevel.INFO, balIsin + " kiymeti kapaliya donusturulecek kiymet siniflari icinde degil. Kiymet yasaklanmayacak.");
							}
						}
					}
				}
			}
			else {
				// ---------------------------------------------------------------------------------------------------------------
				// IY24 kanalından gelen işlemler için İmtiyazlı kıymetler hariç (ISINS_MICS.GROUP_CODE<>'I') işlem yapılacaktır!
				// ---------------------------------------------------------------------------------------------------------------
				if (!chIsIY24 || (chIsIY24 && !isPrivilegedSecurity(balIsinMicOid))) {
					// ---------------------------------------------------------------------------------------------
					// IY24 ve IY26 kanalından gelen işlemler için yapılan kontroller ve ektanım dönüşümü!!!!
					// ---------------------------------------------------------------------------------------------
					// Ektanımın 4. harfi 'Y' olmayan kıymetler için yasak işlemi yapılır
					// ------------------------------------------------------------------
					if (ExchangeBanUtil.isBannable(balAddDefCode)) {
						MkkLogger.log(MkkLevel.INFO, balAddDefCode + " yasaklanabilen ektanim");
						
						if (spBanRelIsins.isEmpty()) {
							// -------------------------------------------------------------------------------------------
							// IY26 için bakiyedeki bütün varant kıymetler yasaklanacak.
							// -------------------------------------------------------------------------------------------
							SP control = new SP();
							control.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
							control.put(PARAM_KEY_ISIN_MIC_OID, balIsinMicOid);
							control = ServiceExecuter.execute(control);
							
							if (StringUtils.equals(SECURITY_CLASS_CODE_VARANT, control.getAsString(PARAM_KEY_SEC_CLASS_CODE)))
								spResult = transformAddDefCodeForIY24(exchBan, balAddDefCode, banRefNo, true);
						}
						else {
							// ---------------------------------------------------------------
							// ******* Suça konu ek tanım dönüşüm prosedürü *********
							// ---------------------------------------------------------------
							if (isIsinInBanRelIsins(balIsin, spBanRelIsins)) {
								// -----------------------------------------------------------------------------------------------------------------
								// İlgili kıymetin kıymet sınıfı suça konu kıymetler için ek tanım dönüşümü yapılabilir kıymet sınıfları içindeyse
								// -----------------------------------------------------------------------------------------------------------------
								if (ExchangeBanUtil.isInDefinedSecClasses(balIsin, spBanSecClasses))
									spResult = transformAddDefCodeForIY24(exchBan, balAddDefCode, banRefNo, true);
								else
									MkkLogger.log(MkkLevel.INFO, balIsin + " kiymeti yasaklanabilecek kiymet siniflari icinde degil. Kiymet yasaklanmayacak. ");
							}
							else {
								// -------------------------------------------------------------------------------
								// ********* Suça konu olmayan ek tanım dönüşüm prosedürü *************
								// suça konu kıymet gibi düşünülerek yasaklanacak
								// -------------------------------------------------------------------------------------------------------------------------
								// İlgili kıymetin kıymet sınıfı suça konu olmayan kıymetler için ek tanım dönüşümü yapılabilir kıymet sınıfları içindeyse
								// -------------------------------------------------------------------------------------------------------------------------
								if (ExchangeBanUtil.isInDefinedSecClasses(balIsin, spNonBanSecClasses))
									spResult = transformAddDefCodeForIY24(exchBan, balAddDefCode, banRefNo, true);
								else
									MkkLogger.log(MkkLevel.INFO, balIsin + " kiymeti yasaklanabilecek kiymet siniflari icinde degil. Kiymet yasaklanmayacak.");
							}
						}
					}
				}
				else {
					MkkLogger.log(MkkLevel.INFO, balIsin + " kiymeti IY24 kanalı için yasaklanabilecek kiymet siniflari icinde degil. Kiymet yasaklanmayacak. (İmtiyazlı kıymetler hariç işlem yapılabilir.)");
				}
			}

			// Bakiye dönüşümü yapıldıysa kıymet giriş-çıkış talimatlarını oluşturan servisleri çağır
			if (spResult.existsKey(PARAM_KEY_IS_TRANSFORMED)) {
				
				oldAddDefCodeOid = spResult.getAsString(PARAM_KEY_OLD_ADD_DEF_CODE_OID);
				newAddDefCodeOid = spResult.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE_OID);
				
				SP spInst;
				if (isBanTypeCodeSalesConstraint(banTypeCode))
					spInst = ExchangeBanUtil.call_SECURITIES_MAKE_INSTRUCTION_SATIS_KISITI(oldAddDefCodeOid, newAddDefCodeOid, balAmount, balMbrOid, balAccOid,
							balIsinMicOid, msgIdOid, balSubAccCodeOid, true, banTypeCode);
				else
					spInst = ExchangeBanUtil.call_SECURITIES_MAKE_INSTRUCTION_TM50(oldAddDefCodeOid, newAddDefCodeOid, balAmount, balMbrOid, balAccOid, balIsinMicOid, msgIdOid, balSubAccCodeOid, true);
				
				try {
					SP oldAddDefSP = ExchangeBanUtil.call_SECURITIES_GET_ADDITIONAL_DEF("", oldAddDefCodeOid);
					SP newAdDefSP  = ExchangeBanUtil.call_SECURITIES_GET_ADDITIONAL_DEF("", newAddDefCodeOid);
					
					boolean isOldAddDefCodeOidOpen = oldAddDefSP.getAsStringNotFound(PARAM_KEY_IS_OPEN).equals(KSPConstants.EVET);
					boolean isNewAddDefCodeOidOpen = newAdDefSP.getAsStringNotFound(PARAM_KEY_IS_OPEN).equals(KSPConstants.EVET);
					
					if ((!isOldAddDefCodeOidOpen && isNewAddDefCodeOidOpen) || (isOldAddDefCodeOidOpen && !isNewAddDefCodeOidOpen)) {
						// (RU_EXIST == 1) ise vardır. (RU_EXIST == 0) ise yoktur.
						if (ExchangeBanUtil.isRuExistsAtDateForIsin(balIsinMicOid, new MKKDateTime(true)).getAsString("RU_EXIST").equals("1")) {
							spResult.put(PARAM_KEY_ERROR_T073, true);
							throw new KSPException(ErrorConstants.T073_errorCode,
									"Dönüşüm yapılan ek tanımın halka açık kapalı kısmı 'kapalı', yeni ek tanım kodu açık ve ilgili ISIN için dönüşüm tarihi, hak kullanım işlem tarihinden büyük olmalıdır ");
						}
					}
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, e);
				}

				if ((REHIN_ALINAN_KIYMETLER.equals(balSubAccCode) || REHIN_VERILEN_KIYMETLER.equals(balSubAccCode)) && StringUtils.isNotEmpty(plListOid)) {
					String islemTuru = "";
					if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(banTypeCode))
						islemTuru = LBL_PAY_DEVIRLI_SATIS_KISITI;
					else if (BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(banTypeCode))
						islemTuru = LBL_PAY_DEVIRSIZ_SATIS_KISITI;
					else if (BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(banTypeCode))
						islemTuru = LBL_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI;
					else if (BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(banTypeCode))
						islemTuru = LBL_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI;
					else
						islemTuru = "Yasak";

					ExchangeBanUtil.call_COLLATERAL_INSERT_NEW_EXIT_ENTRIES_WITH_PLOID(plListOid, msgIdOid, sender, balIsinMicOid, oldAddDefCodeOid, balAmount, islemTuru);
					ExchangeBanUtil.call_COLLATERAL_INSERT_NEW_ENTRIES(plListOid, msgIdOid, sender, balIsinMicOid, newAddDefCodeOid, balAmount, islemTuru);
				}
				else if (HACZ.equals(balSubAccCode) && StringUtils.isNotEmpty(distListOid)) {
					String exitInstOid = spInst.getAsString(PARAM_KEY_MKK_EXIT_INST_OID);
					String entryInstOid = spInst.getAsString(PARAM_KEY_MKK_ENTRY_INST_OID);
					
					ExchangeBanUtil.call_DISTRESS_EXIT_HC_TRANSACTION(distListOid, balIsinMicOid, oldAddDefCodeOid, balAmount, exitInstOid);
					ExchangeBanUtil.call_DISTRESS_INSERT_HC_TRANSACTION(distListOid, balIsinMicOid, oldAddDefCodeOid, newAddDefCodeOid, balAmount, entryInstOid);
				}
			}

			// Yatırımcının siciline ait hesaplarının loglanması burada yapılıyor
			ExchangeBanUtil.insertExchBanBalanceLog(exchBan, balAccOid, balIsinMicOid, oldAddDefCodeOid, newAddDefCodeOid, balSubAccCodeOid, new BigDecimal(balAmount), OP_TYPE_ENTRY);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spResult;
	}
	
	private static SP transformAddDefCodeForIY11(String banTypeCode, ExchangeBan exchBan, String isinMicOid, String oldAddDefCode, String newRefNo, boolean isBanRelated) throws KSPException {
		SP spResult;
		if (isBanTypeCodeSalesConstraint(banTypeCode))
			spResult = transformAddDefCodeForIY11ForPay(exchBan, oldAddDefCode, newRefNo, isBanRelated);
		else
			spResult = transformAddDefCodeForIY11(exchBan, isinMicOid, oldAddDefCode, newRefNo, isBanRelated);

		spResult.put(PARAM_KEY_IS_TRANSFORMED, true);
		return spResult;
	}

	/**
	 * IY11 usecase'i için ek tanım dönüşümünün yapıldığı metot.Suça konu kıymetler yasaklanarak suça konu olmayan kıymetler kapalı duruma çevrilir.
	 * 
	 * @param addDefCode dönüştürülecek ek tanım kodu
	 * @param refNo üretilen referans kodu
	 * @param isBanRelated <code>true</code> ise suça konu kıymet dönüşümü yapılacak <code>false</code> ise suça konu olmayan kıymet dönüşümü yapılacak
	 * @return String dönüştürülen ek tanım
	 */
	private static SP transformAddDefCodeForIY11(ExchangeBan exchBan, String isinMicOid, String oldAddDefCode, String newRefNo, boolean isBanRelated) throws KSPException {
		try {
			String newAddDefCode = oldAddDefCode;

			if (isBanRelated) {
				if (ADD_DEF_DIGIT_NULL != ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 3)) {
					// -----------------------------------------------------------------------------
					// intifalı kıymettir. Mevcut ek tanımın 4. digiti 'Y' olarak değiştirilir
					// -----------------------------------------------------------------------------
					newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(oldAddDefCode, 4, ADD_DEF_DIGIT_YASAKLI);

					// ----------------------------------------------------------------------------------
					// intifalı kıymetin ek tanım referansı EXCH_BANNED_SECADDDEFS tablosuna eklenir
					// ----------------------------------------------------------------------------------
					String refNoIntifa = ExchangeBanUtil.getAddDefRefNo(newAddDefCode);
					MkkLogger.log(MkkLevel.INFO, "İntifalı kıymete ait referans no : " + refNoIntifa);

					ExchangeBanUtil.insertExchBannedSecadddef(exchBan, refNoIntifa, ExchangeBanUtil.getExchBanFromSecAddDefByAddDef(refNoIntifa));

				}
				else {
					// --------------------------------------------------------------------------------------
					// intifasız kıymettir. Mevcut ek tanımın 3. ve 4. digitleri 'XY' olarak değiştirilir
					// --------------------------------------------------------------------------------------
					newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(oldAddDefCode, 3, ADD_DEF_DIGIT_KULLANILMAYAN);
					newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 4, ADD_DEF_DIGIT_YASAKLI);
					// ---------------------------------------------------------------
					// üretilen yeni referans numarası ek tanımın sonuna eklenir
					// ---------------------------------------------------------------
					newAddDefCode = ExchangeBanUtil.setAddDefRefNo(newAddDefCode, newRefNo);
				}
			}
			else {
				// ---------------------------------------------------------------
				// Mevcut ek tanımın 1. digiti 'K' olarak değiştirilir
				// ---------------------------------------------------------------
				if (ADD_DEF_DIGIT_ACIK == ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 1))
					newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(oldAddDefCode, 1, ADD_DEF_DIGIT_KAPALI);

				// -----------------------------------------------------------------------------------------------------------------
				// Isin bazında SEC_NOM_BEARER_STATES tablosundan ilgili kayıt bulunur ve 2. digit bulunan değere göre düzenlenir
				// -----------------------------------------------------------------------------------------------------------------
				SP spSecNomBearer = ExchangeBanUtil.call_SECURITIES_GET_SEC_NOM_BEARER_STATE_BY_ISIN_MIC_OID(isinMicOid);

				if (spSecNomBearer.isEmpty()) {
					SP isinSP = new SP();
					isinSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
					isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
					SP isinSPout = ServiceExecuter.execute(isinSP);
					
					throw new KSPException(TM496_errorCode, "Kıymet Nevi bilgileri giriş işlemleri tablosunda kayıt bulunamamıştır", new String[] { isinSPout.getAsStringNotFound(PARAM_KEY_ISIN) });
				}
				else if (ADD_DEF_DIGIT_SATIS_KISITI != ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 2)) {
					char nomBearerDigit = spSecNomBearer.getAsString(PARAM_KEY_LIST, 0, "NOM_BEARER").charAt(0);

					if (ADD_DEF_DIGIT_NAMA == nomBearerDigit)
						newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 2, ADD_DEF_DIGIT_NAMA);
					else if (ADD_DEF_DIGIT_KAPALI == nomBearerDigit || ADD_DEF_DIGIT_HAMILINE == nomBearerDigit)
						newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 2, ADD_DEF_DIGIT_HAMILINE);
				}
			}

			MkkLogger.log(MkkLevel.INFO, String.format("transformAddDefCodeForIY11 >> Mevcut ek tanım: %s - Dönüştürülmüş ek tanım: %s", oldAddDefCode, newAddDefCode));

			return ExchangeBanUtil.call_SECURITIES_CREATE_NEW_ADDITIONAL_DEF(oldAddDefCode, newAddDefCode, newRefNo, isBanRelated);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	private static SP transformAddDefCodeForIY11ForPay(ExchangeBan exchBan, String oldAddDefCode, String newRefNo, boolean isBanRelated) throws KSPException {
		try {
			String newAddDefCode = oldAddDefCode;

			if (isBanRelated) {
				if (ADD_DEF_DIGIT_NULL != ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 3)) {
					// intifalı kıymettir. Mevcut ek tanımın 4. digiti 'Y' olarak değiştirilir
					newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(oldAddDefCode, 2, ADD_DEF_DIGIT_SATIS_KISITI);

					// intifalı kıymetin ek tanım referansı EXCH_BANNED_SECADDDEFS tablosuna eklenir
					String refNoIntifa = ExchangeBanUtil.getAddDefRefNo(newAddDefCode);
					MkkLogger.log(MkkLevel.INFO, "İntifalı kıymete ait referans no: " + refNoIntifa);

					ExchangeBanUtil.insertExchBannedSecadddef(exchBan, refNoIntifa, ExchangeBanUtil.getExchBanFromSecAddDefByAddDef(refNoIntifa));
				}
				else {
					// intifasız kıymettir. Mevcut ek tanımın 3. ve 4. digitleri 'XY' olarak değiştirilir
					newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(oldAddDefCode, 2, ADD_DEF_DIGIT_SATIS_KISITI);
					newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 3, ADD_DEF_DIGIT_KULLANILMAYAN);
					newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 4, ADD_DEF_DIGIT_KULLANILMAYAN);
					// üretilen yeni referans numarası ek tanımın sonuna eklenir
					newAddDefCode = ExchangeBanUtil.setAddDefRefNo(newAddDefCode, newRefNo);
				}
			}

			MkkLogger.log(MkkLevel.INFO, String.format("transformAddDefCodeForIY11ForPay >> Mevcut ek tanım: %s Dönüştürülmüş ek tanım: %s", oldAddDefCode, newAddDefCode));

			return ExchangeBanUtil.call_SECURITIES_CREATE_NEW_ADDITIONAL_DEF(oldAddDefCode, newAddDefCode, newRefNo, isBanRelated);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * IY24 usecase'i için ek tanım dönüşümünün yapıldığı metot.
	 * 
	 * @param addDefCode dönüştürülecek ek tanım kodu
	 * @param refNo üretilen referans kodu
	 * @return String dönüştürülen ek tanım
	 */
	private static SP transformAddDefCodeForIY24(ExchangeBan exchBan, String oldAddDefCode, String newRefNo, boolean isBanRelated) throws KSPException {
		try {
			String newAddDefCode;

			if (ADD_DEF_DIGIT_NULL != ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 3)) {
				// intifalı kıymettir. Mevcut ek tanımın 4. digiti 'Y' olarak değiştirilir
				newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(oldAddDefCode, 4, ADD_DEF_DIGIT_YASAKLI);

				// intifalı kıymetin ek tanım referansı EXCH_BANNED_SECADDDEFS tablosuna eklenir
				String refNoIntifa = ExchangeBanUtil.getAddDefRefNo(newAddDefCode);
				MkkLogger.log(MkkLevel.INFO, "İntifalı kıymete ait referans no: " + refNoIntifa);
				ExchangeBanUtil.insertExchBannedSecadddef(exchBan, refNoIntifa, ExchangeBanUtil.getExchBanFromSecAddDefByAddDef(refNoIntifa));

				// Eski referans silinerek yeni referans numarası ek tanımın sonuna eklenir
				for (int i = 0; i < 3; i++)
					newAddDefCode = ExchangeBanUtil.removeAddDefDigitAt(newAddDefCode, newAddDefCode.length());

				newAddDefCode = ExchangeBanUtil.setAddDefRefNo(newAddDefCode, newRefNo);
			}
			else {
				// intifasız kıymettir. Mevcut ek tanımın 3. ve 4. digitleri 'XY' olarak değiştirilir
				newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(oldAddDefCode, 3, ADD_DEF_DIGIT_KULLANILMAYAN);
				newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 4, ADD_DEF_DIGIT_YASAKLI);
				// Yeni referans numarası ek tanımın sonuna eklenir
				newAddDefCode = ExchangeBanUtil.setAddDefRefNo(newAddDefCode, newRefNo);
			}

			MkkLogger.log(MkkLevel.INFO, String.format("transformAddDefCodeForIY24 >> Mevcut ek tanım: %s Dönüştürülmüş ek tanım: %s", oldAddDefCode, newAddDefCode));

			
			SP spResult = ExchangeBanUtil.call_SECURITIES_CREATE_NEW_ADDITIONAL_DEF(oldAddDefCode, newAddDefCode, newRefNo, isBanRelated);
			spResult.put(PARAM_KEY_IS_TRANSFORMED, true);

			return spResult;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * Maille bildirim yapılır
	 * 
	 * @param session
	 * @param spIn
	 * @throws KSPException
	 */
	private static void notifyToAllMembersByEmail(SP spIn, SP spMessage) throws KSPException {

		try {
			String exchBanOid 	= spIn.getAsString(PARAM_KEY_EXCH_BAN_OID);
			String regNo 		= spIn.getAsString(PARAM_KEY_REG_NO);
			String mernis 		= spIn.getAsString(PARAM_KEY_MERNIS);
			String msgIdOid 	= spMessage.getAsString(MESSAGE_MESSAGE_OID);
			String senderMbr 	= spMessage.getAsString(MESSAGE_SENDER_MEMBER_CODE);
			String userCode 	= spMessage.getAsString(MESSAGE_SENDER_USER);

			ExchangeBan exchBan = ExchangeBanUtil.getExchBan(exchBanOid);

			SP spNotifEmail = new SP();
			SP investorSP = new SP();
			Set<String> members = new HashSet<>();

			MkkLogger.log(MkkLevel.INFO, "Aracı kurumların çekilmesi işlemi başladı... ");
			SP spAraciKurum = ExchangeBanUtil.call_ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS(ARACI_KURULUS);
			MkkLogger.log(MkkLevel.INFO, "Aracı kurumların çekilmesi işlemi tamamlandı... ");

			for (int j = 0; j < spAraciKurum.getSize(PARAM_KEY_LIST); j++)
				members.add(spAraciKurum.getAsString(PARAM_KEY_LIST, j, MBR_ID));

			MkkLogger.log(MkkLevel.INFO, regNo + " siciline ait ihraççı kurumlarda tanımlı hesapların çekilmesi işlemi başladı... ");
			SP spIhracci = ExchangeBanUtil.call_ACCOUNT_GET_ACC_BY_INV_REGNO(regNo, IHRACCI);
			MkkLogger.log(MkkLevel.INFO, regNo + " siciline ait ihraççı kurumlarda tanımlı hesapların çekilmesi işlemi tamamlandı... ");

			if (!"".equals(regNo))
				investorSP = ExchangeBanUtil.call_ACCOUNT_GET_BANNED_INVESTOR_BY_REGNO(regNo);

			for (int i = 0; i < spIhracci.getSize(PARAM_KEY_LIST); i++)
				members.add(spIhracci.getAsString(PARAM_KEY_LIST, i, MBR_ID));

			String mbrId;
			Iterator<String> itMembers = members.iterator();
			while (itMembers.hasNext()) {
				mbrId = itMembers.next();
				spNotifEmail.put(MBR_ID, mbrId);

				if (!"".equals(regNo)) {
					spNotifEmail.put(PARAM_KEY_BAN_START_DATE, exchBan.getBanStartDate());
					spNotifEmail.put(REGISTRY_NO, regNo);
					
					if (investorSP.existsKey(PARAM_KEY_TAX_NO) && null != investorSP.getAsString(PARAM_KEY_TAX_NO))
						spNotifEmail.put(PARAM_KEY_TAX_NO, investorSP.getAsString(PARAM_KEY_TAX_NO));
					
					spNotifEmail.put(PARAM_KEY_MOTHER_NAME, investorSP.existsKey(PARAM_KEY_MOTHER_NAME) ? investorSP.getAsString(PARAM_KEY_MOTHER_NAME) : "");
					spNotifEmail.put(PARAM_KEY_FATHER_NAME, investorSP.existsKey(PARAM_KEY_FATHER_NAME) ? investorSP.getAsString(PARAM_KEY_FATHER_NAME) : "");
					spNotifEmail.put(PARAM_KEY_BIRTH_PLACE, investorSP.existsKey(PARAM_KEY_BIRTH_PLACE) ? investorSP.getAsString(PARAM_KEY_BIRTH_PLACE) : "");
					spNotifEmail.put(PARAM_KEY_BIRTH_DATE , investorSP.existsKey(PARAM_KEY_BIRTH_DATE)  ? investorSP.getAsString(PARAM_KEY_BIRTH_DATE)  : "");
					
					put2NotifEmail(spNotifEmail, investorSP.getAsStringNotFound(FIRST_NAME), investorSP.getAsStringNotFound(LAST_NAME), investorSP.getAsStringNotFound(TITLE));
				}
				else if (!"".equals(mernis)) {
					spNotifEmail.put(PARAM_KEY_BAN_START_DATE, exchBan.getBanStartDate());
					
					if (null != exchBan.getMernis())
						spNotifEmail.put(PARAM_KEY_TAX_NO , exchBan.getMernis());
					
					spNotifEmail.put(PARAM_KEY_MOTHER_NAME, exchBan.getMotherName());
					spNotifEmail.put(PARAM_KEY_FATHER_NAME, exchBan.getFatherName());
					spNotifEmail.put(PARAM_KEY_BIRTH_DATE , exchBan.getBirthDate());
					
					put2NotifEmail(spNotifEmail, exchBan);
				}
				else {
					spNotifEmail.put(PARAM_KEY_BAN_START_DATE, exchBan.getBanStartDate());
				
					put2NotifEmail(spNotifEmail, exchBan);
				}

				// ----------------------------------------
				// Maille bildirim burada yapılıyor.
				// ----------------------------------------
				spNotifEmail.put(PARAM_KEY_ERROR_CODE		, _0000_errorCode);
				spNotifEmail.put(PARAM_KEY_TYPE				, YASAK_ISLEMLERI);
				spNotifEmail.put(PARAM_KEY_PURPOSE			, PURPOSE_IY_NEW_BAN_NOTIF_BY_EMAIL);
				spNotifEmail.put(PARAM_KEY_MESSAGE_OID		, msgIdOid);
				spNotifEmail.put(PARAM_KEY_SENDER_MEMBER	, senderMbr);
				spNotifEmail.put(PARAM_KEY_SENDER_REFERENCE	, userCode);
				spNotifEmail.put(PARAM_KEY_ORDER_INDEX		, "1");
				spNotifEmail.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.execute(spNotifEmail);
				
				MkkLogger.log(MkkLevel.INFO, mbrId + " için bildirim işlemi tamamlandı");
			}
			
			MkkLogger.log(MkkLevel.INFO, "Maille Bildirim işlemi tamamlandı... ");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Maille güncellenen talimatların bildirimi yapılır.
	 * 
	 * @param session
	 * @param spIn
	 * @throws KSPException
	 */
	public static void notifyUpdatedInstrByEmail(SP spIn, SP spMessage) throws KSPException {

		try {
			String regNo 		= spIn.getAsString(PARAM_KEY_REG_NO);
			String cmbBanAdjNo 	= spIn.getAsString(PARAM_KEY_CMB_BAN_ADJ_NO);
			SP spNotifInstr 	= spIn.get(PARAM_KEY_SP_NOTIF_INSTR).toSP();
			String msgIdOid 	= spMessage.getAsString(MESSAGE_MESSAGE_OID);
			String senderMbr 	= spMessage.getAsString(MESSAGE_SENDER_MEMBER_CODE);
			String userCode		= spMessage.getAsString(MESSAGE_SENDER_USER);

			if (spNotifInstr.isEmpty())
				MkkLogger.log(MkkLevel.INFO, "Ektanımı değişen talimat ve bildirilecek sb st statülü talimat yok.");

			if (!"".equals(regNo) && !spNotifInstr.isEmpty()) {
				SP spNotifEmail = new SP();
				spNotifEmail.putAll(spNotifInstr);
				spNotifEmail.put(REGISTRY_NO, regNo);
				spNotifEmail.put(PARAM_KEY_CMB_BAN_ADJ_NO, cmbBanAdjNo);
				
				SP investorSP = ExchangeBanUtil.call_ACCOUNT_GET_BANNED_INVESTOR_BY_REGNO(regNo);

				put2NotifEmail(spNotifEmail, investorSP.getAsStringNotFound(FIRST_NAME), investorSP.getAsStringNotFound(LAST_NAME), investorSP.getAsStringNotFound(TITLE));

				spNotifEmail.put(PARAM_KEY_ERROR_CODE		, _0000_errorCode);
				spNotifEmail.put(PARAM_KEY_TYPE				, YASAK_ISLEMLERI);
				spNotifEmail.put(PARAM_KEY_PURPOSE			, PURPOSE_IY_NEW_BAN_NOTIF_INSTR_BY_EMAIL);
				spNotifEmail.put(PARAM_KEY_MESSAGE_OID		, msgIdOid);
				spNotifEmail.put(PARAM_KEY_SENDER_MEMBER	, senderMbr);
				spNotifEmail.put(PARAM_KEY_SENDER_REFERENCE	, userCode);
				spNotifEmail.put(PARAM_KEY_ORDER_INDEX		, "1");
				spNotifEmail.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.execute(spNotifEmail);
				
				MkkLogger.log(MkkLevel.INFO, "Ektanimi degisen talimatlarin maille bildirimi tamamlandı... ");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Başarılı olan işlem için sonic bildirimi
	 * 
	 * @param session
	 * @param spIn
	 * @throws KSPException
	 */
	public static void notifyBanApproveBySonic(SP spNotif, SP spMessage) throws KSPException {

		try {
			String regNo 	 = spNotif.getAsStringNotFound(PARAM_KEY_REGISTRY_NO);
			String title 	 = spNotif.getAsStringNotFound(PARAM_KEY_TITLE);
			String firstName = spNotif.getAsStringNotFound(PARAM_KEY_FIRST_NAME);
			String lastName  = spNotif.getAsStringNotFound(PARAM_KEY_LAST_NAME);

			SP spNotifDet = new SP();

			if (spNotif.getSize(BALANCE) > 0) {
				for (int j = 0; j < spNotif.getSize(BALANCE); j++) {
					
					spNotifDet.putAll(spMessage);
					spNotifDet.put(PARAM_KEY_MBR_ID				, spNotif.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_MBR_ID));
					spNotifDet.put(PARAM_KEY_ACC_NO				, spNotif.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_ACC_NO));
					spNotifDet.put(PARAM_KEY_SUB_ACC_CODE		, spNotif.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_SUB_ACC_CODE));
					spNotifDet.put(PARAM_KEY_MIC				, spNotif.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_MIC));
					spNotifDet.put(PARAM_KEY_ISIN				, spNotif.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_ISIN));
					spNotifDet.put(PARAM_KEY_ADD_DEF_CODE		, spNotif.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_ADD_DEF_CODE));
					spNotifDet.put(PARAM_KEY_BALANCE			, spNotif.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_BALANCE));
					spNotifDet.put(PARAM_KEY_NEW_ADD_DEF_CODE	, spNotif.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_NEW_ADD_DEF_CODE));

					if (spNotif.existsKey(PARAM_KEY_BALANCE, j, PARAM_KEY_PL_DETAIL)) {
						SP spDet = spNotif.get(PARAM_KEY_BALANCE, j, PARAM_KEY_PL_DETAIL).toSP();
						spNotifDet.put(PARAM_KEY_PL_SENDER_MEMBER		, spDet.getAsString(PARAM_KEY_PL_SENDER_MEMBER));
						spNotifDet.put(PARAM_KEY_PL_SENDER_ACCOUNT		, spDet.getAsString(PARAM_KEY_PL_SENDER_ACCOUNT));
						spNotifDet.put(PARAM_KEY_PL_SENDER_SUBACCOUNT	, spDet.getAsString(PARAM_KEY_PL_SENDER_SUBACCOUNT));
						spNotifDet.put(PARAM_KEY_PL_RECEIVER_MEMBER		, spDet.getAsString(PARAM_KEY_PL_RECEIVER_MEMBER));
						spNotifDet.put(PARAM_KEY_PL_RECEIVER_ACCOUNT	, spDet.getAsString(PARAM_KEY_PL_RECEIVER_ACCOUNT));
						spNotifDet.put(PARAM_KEY_PL_RECEIVER_SUBACCOUNT	, spDet.getAsString(PARAM_KEY_PL_RECEIVER_SUBACCOUNT));
						spNotifDet.put(PARAM_KEY_PL_CONTRACT_NO			, spDet.getAsString(PARAM_KEY_PL_CONTRACT_NO));
						spNotifDet.put(PARAM_KEY_PL_REASON				, spDet.getAsString(PARAM_KEY_PL_REASON));
					}
					else if (spNotif.existsKey(PARAM_KEY_BALANCE, j, PARAM_KEY_HC_DETAIL)) {
						SP spDet = spNotif.get(PARAM_KEY_BALANCE, j, PARAM_KEY_HC_DETAIL).toSP();
						spNotifDet.put(PARAM_KEY_HC_SENDER_MEMBER		, spDet.getAsString(PARAM_KEY_HC_SENDER_MEMBER));
						spNotifDet.put(PARAM_KEY_HC_SENDER_ACCOUNT		, spDet.getAsString(PARAM_KEY_HC_SENDER_ACCOUNT));
						spNotifDet.put(PARAM_KEY_HC_SENDER_SUBACCOUNT	, spDet.getAsString(PARAM_KEY_HC_SENDER_SUBACCOUNT));
						spNotifDet.put(PARAM_KEY_HC_INV_REG_NO			, spDet.getAsString(PARAM_KEY_HC_INV_REG_NO));
					}

					ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spNotifDet, Integer.toString(j + 1), ErrorConstants._0000_errorCode,
							NOTIFY_SUCCESS_MESSAGE);
					int index = 0;
					if (spNotif.existsKey(PARAM_KEY_BALANCE, j, PARAM_KEY_ERROR_T073)) {
						index++;
						spNotifDet.put(PARAM_KEY_ERROR_CODE		 , ErrorConstants.T073_errorCode);
						spNotifDet.put(PARAM_KEY_ERROR_DESC		 , "Dönüşüm yapılan ek tanımın halka açık kapalı kısmı 'kapalı', yeni ek tanım kodu açık ve ilgili ISIN için dönüşüm tarihi, hak kullanım işlem tarihinden büyük olmalıdır");
						spNotifDet.put(PARAM_KEY_MSG_FUNCTION_OID, ExchangeBanUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(ExchangeBanConstants.PURPOSE_ENTRY_IY_ERROR_PURPOSE).getAsString(PARAM_KEY_MSG_FUNC_OID));
						spNotifDet.put(PARAM_KEY_MSG_FUNCTION	 , ExchangeBanConstants.PURPOSE_ENTRY_IY_ERROR_PURPOSE);
						spNotifDet.put(PARAM_KEY_REGISTRY_NO	 , regNo);
						spNotifDet.put(PARAM_KEY_TITLE			 , title);
						spNotifDet.put(PARAM_KEY_FIRST_NAME		 , firstName);
						spNotifDet.put(PARAM_KEY_LAST_NAME	     , lastName);

						String isinMicOid = ExchangeBanUtil._getDefinedIsinMicByIsinAndMic(spNotif.getAsString(PARAM_KEY_BALANCE, j, ISIN), spNotif.getAsString(PARAM_KEY_BALANCE, j, MIC)).getObjid();
						SP rightUsing     = ExchangeBanUtil.isRuExistsAtDateForIsin(isinMicOid, new MKKDateTime(true));
						
						StringBuilder islemTipi = new StringBuilder();

						Map<String, String> islemTipiMap = new HashMap<>();
						
						for (int k = 0; k < rightUsing.getSize(PARAM_KEY_RU_INFO_LIST); k++) {
							String infoOid = rightUsing.getAsString(PARAM_KEY_RU_INFO_LIST, k, "RU_INFOS_OID");
							
							List<String> keyList = ExchangeBanUtil.getRuByInfoOid(infoOid);
							
							if (!keyList.isEmpty()) {
								for (int m = 0; m < keyList.size(); m++) {
									String key = keyList.get(m);
									if (!islemTipiMap.containsKey(key)) {
										if (StringUtils.equals(key, RU_OPCODE_BEDELLI)) {
											islemTipi.append("Bedelli ");
										}
										else if (StringUtils.equals(key, RU_OPCODE_BEDELSIZ)) {
											islemTipi.append("Bedelsiz ");
										}
										else if (StringUtils.equals(key, RU_OPCODE_TEMETTU)
												|| StringUtils.equals(key, RU_OPCODE_TEMETTU_MAHSUP)
												|| StringUtils.equals(key, RU_OPCODE_TEMETTU_BRUT)
												|| StringUtils.equals(key, RU_OPCODE_TEMETTU_NET)
												|| StringUtils.equals(key, RU_OPCODE_TEMETTU_FARK)) {
											islemTipi.append("Temettü ");
										}
										else if (StringUtils.equals(key, RU_OPCODE_AZALTIM)) {
											islemTipi.append("Sermaye Azaltım ");
										}
										
										islemTipiMap.put(key, "");
									}
								}
								
								spNotifDet.put("KAYIT_TARIHI", rightUsing.getAsString(PARAM_KEY_RU_INFO_LIST, k, PARAM_KEY_CAP_INC_DATE));
								spNotifDet.put("ISLEM_TARIHI", rightUsing.getAsString(PARAM_KEY_RU_INFO_LIST, k, PARAM_KEY_TRANS_DATE));
							}
						}
						
						spNotifDet.put(PARAM_KEY_ISLEM_TIPI, islemTipi.toString());
						ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spNotifDet, Integer.toString(index), ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);
					}
					
					spNotifDet.clear();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * exchange ban giriş kayıtlarını iptale çeken servis.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_NEW_EXCHANGE_BAN_CANCEL)
	public SP newExchangeBanCancel(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String userCode 	= spIn.getAsString(MESSAGE_SENDER_USER);
			String msgType 		= spIn.getAsString(MESSAGE_TYPE_CODE);
			String msgPurpose 	= spIn.getAsString(MESSAGE_PURPOSE);
			String senderMbr 	= spIn.getAsString(MESSAGE_SENDER_MEMBER_CODE);
			String msgIdOid 	= spIn.getAsString(MESSAGE_MESSAGE_OID);

			ExchangeBanUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, msgType, msgPurpose, senderMbr);
			
			for (int i = 0; i < spIn.getSize(PARAM_KEY_EXCH_BAN_LIST); i++) {
				String exchBanOid 	= spIn.getAsString(PARAM_KEY_EXCH_BAN_LIST, i, PARAM_KEY_OBJID);
				ExchangeBan exchBan = ExchangeBanUtil.getExchBan(exchBanOid);

				if (null == exchBan)
					throw new KSPException(IY011_errorCode, "Onayda bekleyen kayıt geçerli olmalıdır.");

				String exOpStat = exchBan.getOpStat();
				exchBan.setOpStat(BAN_OP_STAT_YASAK_GIRIS_IPTAL);

				EntityUtil.saveOrUpdateEntity(exchBan);

				ExchBanLogFieldMapping updatedField = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + OP_STAT);
				
				ExchangeBanUtil.insertExchangeBanLog(exchBan, msgIdOid, updatedField, BigDecimal.ZERO, exOpStat, BAN_OP_STAT_YASAK_GIRIS_IPTAL);
			}
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * Gönderilen kıymetin suça konu kıymet listesinde olup olmadığını kontrol eder
	 * 
	 * @param isin gönderilen kıymet
	 * @param spBanRelIsins suça konu kıymetler listesi (SECURITIES_GET_ISINS_IN_SAME_ISIN_GROUP servisiyle alınan kıymetler)
	 * @return boolean </br>
	 *         <code> true </code> kıymet suça konu kıymetler listesinde var </br>
	 *         <code> false </code> kıymet suça konu kıymetler listesinde yok
	 * @throws KSPException
	 */
	private static boolean isIsinInBanRelIsins(String isin, SP spBanRelIsins) throws KSPException {
		try {
			if (!spBanRelIsins.isEmpty()) {
				for (int i = 0; i < spBanRelIsins.getSize(PARAM_KEY_ISIN_LIST); i++) {
					if (isin.equals(spBanRelIsins.getAsString(PARAM_KEY_ISIN_LIST, i, PARAM_KEY_ISIN)))
						return true;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	/**
	 * IY11_2 Alım satım işlemleri yasaklama
	 * 
	 * @param isin gönderilen kıymet
	 * @param spBanRelIsins suça konu kıymetler listesi (SECURITIES_GET_ISINS_IN_SAME_ISIN_GROUP servisiyle alınan kıymetler)
	 * @return boolean </br>
	 *         <code> true </code> kıymet suça konu kıymetler listesinde var </br>
	 *         <code> false </code> kıymet suça konu kıymetler listesinde yok
	 * @throws KSPException
	 */
	public static SP convertInstrAddDefCode(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String regNoOid 	  = spIn.getAsString(PARAM_KEY_REG_NO_OID);
			String banTypeCode	  = spIn.getAsString(PARAM_KEY_BAN_TYPE_CODE);
			String banRefNo 	  = spIn.getAsString(PARAM_KEY_BAN_REF_NO);
			String exchBanOid 	  = spIn.getAsString(PARAM_KEY_EXCH_BAN_OID);
			String msgIdOid 	  = spIn.getAsString(PARAM_KEY_MSG_ID_OID);
			String vlEndDate	  = spIn.getAsString(PARAM_KEY_VL_END_DATE);
			SP spBanRelIsins	  = spIn.get(PARAM_KEY_SP_BAN_REL_ISINS).toSP();
			SP spBanSecClasses	  = spIn.get(PARAM_KEY_SP_BAN_SEC_CLASSES).toSP();
			SP spNonBanSecClasses = spIn.get(PARAM_KEY_SP_NON_BAN_SEC_CLASSES).toSP();

			List<String> tempList = new ArrayList<>();
			StringBuilder logBuff = new StringBuilder();

			for (int i = 0; i < spBanRelIsins.getSize(PARAM_KEY_ISIN_LIST); i++)
				tempList.add(spBanRelIsins.getAsString(PARAM_KEY_ISIN_LIST, i, PARAM_KEY_ISIN));
			
			logBuff.append("BAN_REL_ISINS: " + String.join(",", tempList) + "\n");

			tempList.clear();
			for (int i = 0; i < spBanSecClasses.getSize(PARAM_KEY_SEC_CLASS_LIST); i++)
				tempList.add(spBanSecClasses.getAsString(PARAM_KEY_SEC_CLASS_LIST, i, PARAM_KEY_SEC_CLASS_CODE));
			
			logBuff.append("BAN_SEC_CLASSES: " + String.join(",", tempList) + "\n");

			tempList.clear();
			for (int i = 0; i < spNonBanSecClasses.getSize(PARAM_KEY_SEC_CLASS_LIST); i++)
				tempList.add(spNonBanSecClasses.getAsString(PARAM_KEY_SEC_CLASS_LIST, i, PARAM_KEY_SEC_CLASS_CODE));
			
			logBuff.append("NON_BAN_SEC_CLASSES: " + String.join(",", tempList) + "\n");

			MkkLogger.log(MkkLevel.INFO, String.format("Alım işlemleri için talimat iptali cagrilma genel kriterleri: %nREG_NO_OID: %s %nBAN_TYPE_CODE: %s %nBAN_REF_NO: %s %nEXCH_BAN_OID: %s %nMSG_ID_OID: %s %nVL_END_DATE: %s %n%s",
			        regNoOid, banTypeCode, banRefNo, exchBanOid, msgIdOid, vlEndDate, logBuff.toString()));

			SP accSP = ExchangeBanUtil.call_ACCOUNT_GET_ACC_BY_INV_OID(regNoOid);
			ExchangeBan exchBan = ExchangeBanUtil.getExchBan(exchBanOid);

			SP instTransformSP = new SP();
			SP instNotifSP	   = new SP();

			// YBALC, YTEMA, BTALC
			instTransformSP.put(PARAM_KEY_INST_CODE_LIST, 0, PARAM_KEY_INST_CODE, YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
			instTransformSP.put(PARAM_KEY_INST_CODE_LIST, 1, PARAM_KEY_INST_CODE, BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
			// GO, BK, BB, BH
			instTransformSP.put(PARAM_KEY_INST_STAT_LIST, 0, PARAM_KEY_INST_STAT, ON_GIRIS);
			instTransformSP.put(PARAM_KEY_INST_STAT_LIST, 1, PARAM_KEY_INST_STAT, BEKLEYEN);
			instTransformSP.put(PARAM_KEY_INST_STAT_LIST, 2, PARAM_KEY_INST_STAT, BAKIYE_BEKLEYEN);
			instTransformSP.put(PARAM_KEY_INST_STAT_LIST, 3, PARAM_KEY_INST_STAT, BAKIYE_HAZIR);
			instTransformSP.put(PARAM_KEY_VL_END_DATE, vlEndDate);
			
			// YBALC, YTEMA, BTALC
			instNotifSP.put(PARAM_KEY_INST_CODE_LIST, 0, PARAM_KEY_INST_CODE, YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
			instNotifSP.put(PARAM_KEY_INST_CODE_LIST, 1, PARAM_KEY_INST_CODE, BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
			// SB, ST
			instNotifSP.put(PARAM_KEY_INST_STAT_LIST, 0, PARAM_KEY_INST_STAT, SARTLI_BLOKE);
			instNotifSP.put(PARAM_KEY_INST_STAT_LIST, 1, PARAM_KEY_INST_STAT, SARTLI_TAKAS);
			instNotifSP.put(PARAM_KEY_VL_END_DATE, vlEndDate);
			
			int index = 0;
			String mbrId;
			String mbrAccNo;
			Instruction instrNotif;
			String oldInstStat = "";
			String isinMicOid;
			String isin;
			String addDefCode;
			String addDefCodeOid;
			boolean isTransformed;
			
			for (int i = 0; i < accSP.getSize(PARAM_KEY_LIST); i++) {
				instTransformSP.put(PARAM_KEY_TO_MBR_ID_OID , accSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MBR_OID));
				instTransformSP.put(PARAM_KEY_TO_CSD_ACC_OID, accSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ACC_OID));
				
				instNotifSP.put(PARAM_KEY_TO_MBR_ID_OID , accSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MBR_OID));
				instNotifSP.put(PARAM_KEY_TO_CSD_ACC_OID, accSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ACC_OID));

				mbrId    = accSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID);
				mbrAccNo = accSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ACC_NO);

				MkkLogger.log(MkkLevel.INFO, String.format("Alım işlemleri için talimat iptali cagrilma uye, hesap kriterleri >> %nREG_NO_OID: %s %nTO_MBR_ID_OID: %s %nTO_CSD_ACC_OID: %s %nEXCH_BAN_OID: %s %nMSG_ID_OID: %s %nVL_END_DATE: %s",
				        regNoOid, instTransformSP.getAsString(PARAM_KEY_TO_MBR_ID_OID), instTransformSP.getAsString(PARAM_KEY_TO_CSD_ACC_OID), exchBanOid, msgIdOid, instTransformSP.getAsString(PARAM_KEY_VL_END_DATE)));
				
				List<Instruction> listTransform = getInstruction(instTransformSP);

				if (listTransform.isEmpty())
					MkkLogger.log(MkkLevel.INFO, "Alım işlemleri için talimat bulunamadı ");

				for (Instruction instrTransform : listTransform) {

					isinMicOid	  = instrTransform.getIsinsMicOid();
					addDefCodeOid = instrTransform.getAddDefCodeOid();
					
					isin 		= ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", isinMicOid).getAsString(PARAM_KEY_ISIN);
					addDefCode	= ExchangeBanUtil.call_SECURITIES_GET_ADDITIONAL_DEF("", addDefCodeOid).getAsString(PARAM_KEY_ADD_DEF_CODE);
					
					String newAddDefCodeOid = addDefCodeOid;
					String newAddDefCode 	= addDefCode;
					
					isTransformed = false;

					// ---------------------------------------------------------------------------------------------
					// "Bakiyelere işlem yap" ve "suça konu bakiyelere işlem yap" seçildiğinde yapılan işlemler
					// ---------------------------------------------------------------------------------------------
					if (!BAN_TYPE_CODE_BAKIYE_ISLEMI_YAPMA.equals(banTypeCode)) {
						// ------------------------------------------------------------------
						// Ektanımın 4. harfi 'Y' olmayan kıymetler için yasak işlemi yapılır
						// ------------------------------------------------------------------
						if (ExchangeBanUtil.isBannable(addDefCode)) {
							MkkLogger.log(MkkLevel.INFO, addDefCode + " yasaklanabilen ektanim");
							
							// ---------------------------------------------------------------
							// ******* Suça konu ek tanım dönüşüm prosedürü *********
							// ---------------------------------------------------------------
							if (banTypeCode.equals(BAN_TYPE_CODE_TUM_BAKIYELERE_ISLEM_YAP) || isIsinInBanRelIsins(isin, spBanRelIsins)) {
								// -----------------------------------------------------------------------------------------------------------------
								// İlgili kıymetin kıymet sınıfı suça konu kıymetler için ek tanım dönüşümü yapılabilir kıymet sınıfları içindeyse
								// -----------------------------------------------------------------------------------------------------------------
								if (ExchangeBanUtil.isInDefinedSecClasses(isin, spBanSecClasses)) {
									SP spBanRelAddDefSP = transformAddDefCodeForIY11(banTypeCode, exchBan, isinMicOid, addDefCode, banRefNo, true);
									
									newAddDefCodeOid = spBanRelAddDefSP.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE_OID);
									newAddDefCode = spBanRelAddDefSP.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE);
									isTransformed = true;

									MkkLogger.log(MkkLevel.INFO, String.format("Alım işlemleri için bulunan talimat inst_id: %s - inst_code_oid: %s - msg_id_oid: %s",
									        instrTransform.getInstId(), instrTransform.getInstCodeOid(), instrTransform.getMsgIdOid()));

									oldInstStat = instrTransform.getInstStat();
									instrTransform.setInstStatWithLog(msgIdOid, KALAN_IPTAL);
									EntityUtil.saveOrUpdateEntity(instrTransform);
									
									MkkLogger.log(MkkLevel.INFO, "Alım işlemleri için " + instrTransform.getInstId() + " id'li talimat IK'ya çekildi");
								}
								else
									MkkLogger.log(MkkLevel.INFO, isin + " kiymeti yasaklanabilecek kiymet siniflari icinde degil. Kiymet yasaklanmayacak.");
							}
							else {
								// ----------------------------------------------------------------------------
								// ********* Suça konu olmayan ek tanım dönüşüm prosedürü *************
								// Sadece bakiyelere işlem yap seçeneği seçildiğinde uygulanır
								// ----------------------------------------------------------------------------
								if (BAN_TYPE_CODE_BAKIYELERE_ISLEM_YAP.equals(banTypeCode)) {
									// -------------------------------------------------------------------------------------------------------------------------
									// İlgili kıymetin kıymet sınıfı suça konu olmayan kıymetler için ek tanım dönüşümü yapılabilir kıymet sınıfları içindeyse
									// -------------------------------------------------------------------------------------------------------------------------
									if (ExchangeBanUtil.isInDefinedSecClasses(isin, spNonBanSecClasses)) {
										if (ADD_DEF_DIGIT_KAPALI != ExchangeBanUtil.getAddDefDigit(addDefCode, 1)) {
											SP spBanUnrelAddDefSP = transformAddDefCodeForIY11(banTypeCode, exchBan, isinMicOid, addDefCode, banRefNo, false);
											
											newAddDefCodeOid = spBanUnrelAddDefSP.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE_OID);
											newAddDefCode = spBanUnrelAddDefSP.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE);
											isTransformed = true;

											MkkLogger.log(MkkLevel.INFO, String.format("[ Uye: %s - Hesap: %s ] alim islemleri icin bulunan talimat inst_id: %s - inst_code_oid: %s - msg_id_oid: %s",
											        mbrId, mbrAccNo, instrTransform.getInstId(), instrTransform.getInstCodeOid(), instrTransform.getMsgIdOid()));
											
											oldInstStat = instrTransform.getInstStat();
											instrTransform.setInstStatWithLog(msgIdOid, KALAN_IPTAL);
											EntityUtil.saveOrUpdateEntity(instrTransform);
											
											MkkLogger.log(MkkLevel.INFO, "Alim islemleri icin " + instrTransform.getInstId() + " id'li talimat IK'ya çekildi");
										}
										else
											MkkLogger.log(MkkLevel.INFO, addDefCode + " ektanımının ilk digiti K. Kiymet yasaklanmayacak.");
									}
									else
										MkkLogger.log(MkkLevel.INFO, isin + " kiymeti kapaliya donusturulecek kiymet siniflari icinde degil. Kiymet yasaklanmayacak.");
								}
							}
						}
					}

					if (isTransformed && BigDecimal.ZERO.compareTo(instrTransform.getRemainder()) < 0) {
						SP newInstRetSP = createInstruction(instrTransform, isinMicOid, newAddDefCodeOid, msgIdOid, oldInstStat);

						if (null != newInstRetSP && !newInstRetSP.isEmpty()) {
							MkkLogger.log(MkkLevel.INFO, String.format("Oluşturulan talimat_id: %s - msg_id_oid: %s", newInstRetSP.getAsString("MKK_INST_ID"), msgIdOid));
							
							spOut.put(PARAM_KEY_INST_LIST, index, PARAM_KEY_MBR_ID			, mbrId);
							spOut.put(PARAM_KEY_INST_LIST, index, PARAM_KEY_MBR_ACC_NO		, mbrAccNo);
							spOut.put(PARAM_KEY_INST_LIST, index, PARAM_KEY_ISIN			, isin);
							spOut.put(PARAM_KEY_INST_LIST, index, PARAM_KEY_OLD_ADD_DEF_CODE, addDefCode);
							spOut.put(PARAM_KEY_INST_LIST, index, PARAM_KEY_NEW_ADD_DEF_CODE, newAddDefCode);
							spOut.put(PARAM_KEY_INST_LIST, index, PARAM_KEY_VL_END_DATE		, instrTransform.getVlEndDate());
							spOut.put(PARAM_KEY_INST_LIST, index, PARAM_KEY_INST_CODE		, ExchangeBanUtil.getInstCodeSP("", instrTransform.getInstCodeOid()).getAsString(PARAM_KEY_INST_CODE));
							spOut.put(PARAM_KEY_INST_LIST, index, PARAM_KEY_REMAINDER		, instrTransform.getRemainder());
							spOut.put(PARAM_KEY_INST_LIST, index, PARAM_KEY_INST_STAT		, oldInstStat);
							index++;
						}
					}
				}

				HibernateUtil.getSession().flush();

				List<Instruction> instructionList = getInstruction(instNotifSP);
				int indexNotif = spOut.getSize(PARAM_KEY_INST_LIST);

				if (instructionList.isEmpty())
					MkkLogger.log(MkkLevel.INFO, "Uye: " + mbrId + " Hesap:" + mbrAccNo + " icin bildirilecek 'SB','ST' statülü talimat bulunamadı ");

				for (int j = 0; j < instructionList.size(); j++) {
					instrNotif = instructionList.get(j);
					
					MkkLogger.log(MkkLevel.INFO, "Bildirilecek 'SB','ST' statülü talimat_id:  " + instrNotif.getInstId() + " - msg_id_oid: " + instrNotif.getMsgIdOid());
					
					spOut.put(PARAM_KEY_INST_LIST, indexNotif, PARAM_KEY_MBR_ID			, accSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID));
					spOut.put(PARAM_KEY_INST_LIST, indexNotif, PARAM_KEY_MBR_ACC_NO		, accSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ACC_NO));
					spOut.put(PARAM_KEY_INST_LIST, indexNotif, PARAM_KEY_ISIN			, ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", instrNotif.getIsinsMicOid()).getAsString(PARAM_KEY_ISIN));
					spOut.put(PARAM_KEY_INST_LIST, indexNotif, PARAM_KEY_OLD_ADD_DEF_CODE, ExchangeBanUtil.call_SECURITIES_GET_ADDITIONAL_DEF("", instrNotif.getAddDefCodeOid()).getAsString(PARAM_KEY_ADD_DEF_CODE));
					spOut.put(PARAM_KEY_INST_LIST, indexNotif, PARAM_KEY_NEW_ADD_DEF_CODE, "");
					spOut.put(PARAM_KEY_INST_LIST, indexNotif, PARAM_KEY_VL_END_DATE	, instrNotif.getVlEndDate());
					spOut.put(PARAM_KEY_INST_LIST, indexNotif, PARAM_KEY_INST_CODE		, ExchangeBanUtil.getInstCodeSP("", instrNotif.getInstCodeOid()).getAsString(PARAM_KEY_INST_CODE));
					spOut.put(PARAM_KEY_INST_LIST, indexNotif, PARAM_KEY_REMAINDER		, instrNotif.getRemainder());
					spOut.put(PARAM_KEY_INST_LIST, indexNotif, PARAM_KEY_INST_STAT		, instrNotif.getInstStat());
					indexNotif++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	private static boolean isPrivilegedSecurity(String isinMicOid) throws DaoException {
		IsinsMic isinMic = HibernateUtil.getSession().get(IsinsMic.class, isinMicOid);
		return isinMic != null && StringUtils.equals(isinMic.getGroupCode(), TAKAS_GRUP_KODU_IMTIYAZ);
	}
	
	private static List<Member> getBalanceMemberList(String registryNo, String isinMicOid) throws KSPException {
		return getBalanceMemberList(registryNo, isinMicOid, null);
	}
	
	@SuppressWarnings("unchecked")
	private static List<Member> getBalanceMemberList(String registryNo, String isinMicOid, String mbrId) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct mbr ");
            queryBuilder.append("  from AccountIdentity ai, Balance bal, Member mbr ");
            queryBuilder.append(" where mbr.objid = bal.mbrIdOid 					");
            queryBuilder.append("   and bal.accountOid = ai.account.objid 			");
            queryBuilder.append("   and bal.isLast='E' 								");
            queryBuilder.append("   and bal.balance > 0 							");
            queryBuilder.append("   and bal.isinMicOid=:isinMicOid 					");
            queryBuilder.append("   and ai.investor.registryNo = :registryNo 		");
            if(mbrId != null)
                queryBuilder.append(" and mbr.mbrId = :mbrId						");
            
			Query<Member> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setParameter("registryNo", Integer.parseInt(registryNo));
			query.setParameter("isinMicOid", isinMicOid);
			if(mbrId != null)
				query.setParameter("mbrId", mbrId);
				
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
	}
	
	private static SP getMessageSP(SP spIn) {
		SP messageSP = new SP();
		messageSP.putAll(spIn, new String[] {
				MESSAGE_PARAM_MESSAGE_ID,		
				MESSAGE_PARAM_MESSAGE_OID,		
				MESSAGE_PARAM_SENDER_USER_TYPE,		
				MESSAGE_PARAM_MSG_FUNCTION,	
				MESSAGE_PARAM_MSG_FUNCTION_OID,
				MESSAGE_PARAM_RECEIVER,		
				MESSAGE_PARAM_SENDER_USER,			
				MESSAGE_PARAM_SENDER_MEMBER_CODE,	
				MESSAGE_PARAM_PREPARATION_DATE,
				MESSAGE_PARAM_TYPE,			
				MESSAGE_PARAM_PURPOSE		
		});
		
		return messageSP;
	}
	
	/**
	 * Gönderilen ektanımdan farklı talimatları bulur
	 * 
	 * @param session
	 * @param instSP
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static List<Instruction> getInstruction(SP instSP) throws KSPException {
		try {
			String fromMbrIdOid 	= instSP.getAsStringNotFound(PARAM_KEY_FROM_MBR_ID_OID);
			String fromCsdAccOid 	= instSP.getAsStringNotFound(PARAM_KEY_FROM_CSD_ACC_OID);
			String fromSubAccOid	= instSP.getAsStringNotFound(PARAM_KEY_FROM_SUB_ACC_OID);
			String toMbrIdOid	 	= instSP.getAsStringNotFound(PARAM_KEY_TO_MBR_ID_OID);
			String toCsdAccOid 		= instSP.getAsStringNotFound(PARAM_KEY_TO_CSD_ACC_OID);
			String toSubAccOid 		= instSP.getAsStringNotFound(PARAM_KEY_TO_SUB_ACC_OID);
			String isinMicOid 		= instSP.getAsStringNotFound(PARAM_KEY_ISIN_MIC_OID);
			String vlEndDate 		= instSP.getAsStringNotFound(PARAM_KEY_VL_END_DATE);

			List<String> instCodeOidList = new ArrayList<>();
			SP instCodeSP;
			for (int i = 0; i < instSP.getSize(PARAM_KEY_INST_CODE_LIST); i++) {
				instCodeSP = ExchangeBanUtil.getInstCodeSP(instSP.getAsString(PARAM_KEY_INST_CODE_LIST, i, PARAM_KEY_INST_CODE), "");
				if (null != instCodeSP && !instCodeSP.isEmpty())
					instCodeOidList.add(instCodeSP.getAsString(PARAM_KEY_MKK_INST_CODE_OID));
			}

			List<String> instStatList = new ArrayList<>();
			for (int i = 0; i < instSP.getSize(PARAM_KEY_INST_STAT_LIST); i++)
				instStatList.add(instSP.getAsString(PARAM_KEY_INST_STAT_LIST, i, PARAM_KEY_INST_STAT));

			StringBuilder queryBuilder = new StringBuilder("select i from Instruction i where i.remainder > 0 ");

			if (!instCodeOidList.isEmpty())
				queryBuilder.append("and i.instCodeOid in (:instCodeList) ");

			if (!instStatList.isEmpty())
				queryBuilder.append("and i.instStat in (:instStatList) ");

			if (!"".equals(fromMbrIdOid))
				queryBuilder.append("and i.memberByFromMbrIdOid = :fromMbrIdOid ");

			if (!"".equals(fromCsdAccOid))
				queryBuilder.append("and i.accountByFromCsdAccIdOid = :fromCsdAccOid ");

			if (!"".equals(fromSubAccOid))
				queryBuilder.append("and i.subAccountByFromSubAccCodeOid = :fromSubAccOid ");

			if (!"".equals(toMbrIdOid))
				queryBuilder.append("and i.memberByToMbrIdOid = :toMbrIdOid ");

			if (!"".equals(toCsdAccOid))
				queryBuilder.append("and i.accountByToCsdAccIdOid = :toCsdAccOid ");

			if (!"".equals(toSubAccOid))
				queryBuilder.append("and i.subAccountByToSubAccCodeOid = :toSubAccOid ");

			if (!"".equals(isinMicOid))
				queryBuilder.append("and i.isinsMicOid = :isinMicOid ");

			if (!"".equals(vlEndDate))
				queryBuilder.append("and i.vlEndDate = to_date(:vlEndDate, 'YYYYMMDD') ");

			Query<Instruction> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());

			if (!instCodeOidList.isEmpty())
				query.setParameterList("instCodeList", instCodeOidList);

			if (!instStatList.isEmpty())
				query.setParameterList("instStatList", instStatList);

			if (!"".equals(fromMbrIdOid))
				query.setParameter("fromMbrIdOid", fromMbrIdOid);

			if (!"".equals(fromCsdAccOid))
				query.setParameter("fromCsdAccOid", fromCsdAccOid);

			if (!"".equals(fromSubAccOid))
				query.setParameter("fromSubAccOid", fromSubAccOid);

			if (!"".equals(toMbrIdOid))
				query.setParameter("toMbrIdOid", toMbrIdOid);

			if (!"".equals(toCsdAccOid))
				query.setParameter("toCsdAccOid", toCsdAccOid);

			if (!"".equals(toSubAccOid))
				query.setParameter("toSubAccOid", toSubAccOid);

			if (!"".equals(isinMicOid))
				query.setParameter("isinMicOid", isinMicOid);

			if (!"".equals(vlEndDate))
				query.setParameter("vlEndDate", vlEndDate);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
	}

	private static boolean isBanTypeCodeSalesConstraint(String banTypeCode) {
		return BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(banTypeCode)
		        || BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(banTypeCode)
		        || BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(banTypeCode)
		        || BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(banTypeCode);
	}
	
	private static SP createInstruction(Instruction instrTransform, String isinMicOid, String newAddDefCodeOid, String msgIdOid, String instStatus) throws KSPException {
		try {
			SP instructionSP = new SP();
			instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instructionSP.put(PARAM_KEY_MKK_INST_ID              , SequenceGenerator.getNextStringValue(SEQ_INSTRUCTION_ID));
			instructionSP.put(PARAM_KEY_MKK_INST_SEQ_NO          , instrTransform.getInstSeqNo());
			instructionSP.put(PARAM_KEY_MKK_INST_CODE_OID        , instrTransform.getInstCodeOid());
			instructionSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, newAddDefCodeOid);
			instructionSP.put(PARAM_KEY_MKK_INST_STATUS          , instStatus);
			instructionSP.put(PARAM_KEY_MKK_INST_AMOUNT          , instrTransform.getRemainder());
			instructionSP.put(PARAM_KEY_MKK_INST_REMAINDER       , instrTransform.getRemainder());
			instructionSP.put(PARAM_KEY_MKK_INST_PIECED          , instrTransform.getPieced());
			instructionSP.put(PARAM_KEY_MKK_INST_PRIORITY        , instrTransform.getPriority());
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID , instrTransform.getMemberByFromMbrIdOid());
			instructionSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID   , instrTransform.getMemberByToMbrIdOid());
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID    , instrTransform.getAccountByFromCsdAccIdOid());
			instructionSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID      , instrTransform.getAccountByToCsdAccIdOid());
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID    , instrTransform.getSubAccountByFromSubAccCodeOid());
			instructionSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID      , instrTransform.getSubAccountByToSubAccCodeOid());
			instructionSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY    , instrTransform.getCsdPriority());
			instructionSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID     , isinMicOid);
			instructionSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID      , msgIdOid);
			instructionSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO      , "1");
			instructionSP.put(PARAM_KEY_MKK_INST_DATE            , instrTransform.getInstDate());
			instructionSP.put(PARAM_KEY_MKK_INST_TIME            , new MKKDateTime(false).toTimeString());
			instructionSP.put(PARAM_KEY_MKK_INST_START_DATE      , instrTransform.getVlStartDate());
			instructionSP.put(PARAM_KEY_MKK_INST_START_TIME      , instrTransform.getVlStartTime());
			instructionSP.put(PARAM_KEY_MKK_INST_END_DATE        , instrTransform.getVlEndDate());
			instructionSP.put(PARAM_KEY_MKK_INST_END_TIME        , instrTransform.getVlEndTime());
			instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			
			return ServiceExecuter.execute(instructionSP);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return null;
	}
	
	private static void put2NotifSP(SP spNotif, int notifIdx, TempBalance tempBalance, String newAddDefCode, String isTransformed, boolean isT073Exists) {
		spNotif.put(PARAM_KEY_BALANCE, notifIdx, PARAM_KEY_MBR_ID			, tempBalance.getMbrId());
		spNotif.put(PARAM_KEY_BALANCE, notifIdx, PARAM_KEY_ACC_NO			, tempBalance.getAccNo());
		spNotif.put(PARAM_KEY_BALANCE, notifIdx, PARAM_KEY_SUB_ACC_CODE		, tempBalance.getSubAccCode());
		spNotif.put(PARAM_KEY_BALANCE, notifIdx, PARAM_KEY_ISIN				, tempBalance.getIsin());
		spNotif.put(PARAM_KEY_BALANCE, notifIdx, PARAM_KEY_MIC				, tempBalance.getMic());
		spNotif.put(PARAM_KEY_BALANCE, notifIdx, PARAM_KEY_ADD_DEF_CODE		, tempBalance.getAddDefCode());
		spNotif.put(PARAM_KEY_BALANCE, notifIdx, PARAM_KEY_BALANCE			, tempBalance.getAmount());
		spNotif.put(PARAM_KEY_BALANCE, notifIdx, PARAM_KEY_NEW_ADD_DEF_CODE	, newAddDefCode);
		spNotif.put(PARAM_KEY_BALANCE, notifIdx, PARAM_KEY_TRANS_FLAG		, isTransformed);
		if (isT073Exists)
			spNotif.put(PARAM_KEY_BALANCE, notifIdx, PARAM_KEY_ERROR_T073, "T073");
	}
	
	private static void put2NotifEmail(SP spNotifEmail, ExchangeBan exchBan) {
		put2NotifEmail(spNotifEmail, exchBan.getFirstName(), exchBan.getLastName(), exchBan.getTitle());
	}
	
	private static void put2NotifEmail(SP spNotifEmail, String firstName, String lastName, String title) {
		
		StringBuilder subjectBuilder = new StringBuilder();
		if (StringUtils.isNotEmpty(firstName)) {
			spNotifEmail.put(FIRST_NAME, firstName);
			subjectBuilder.append(firstName).append(" ");
		}

		if (StringUtils.isNotEmpty(lastName)) {
			spNotifEmail.put(LAST_NAME, lastName);
			subjectBuilder.append(lastName).append(" ");
		}

		if (StringUtils.isNotEmpty(title)) {
			spNotifEmail.put(TITLE, title);
			subjectBuilder.append(title);
		}
		
		spNotifEmail.put(PARAM_KEY_SUBJECT_PARAM, "İŞLEM YASAĞI - " + subjectBuilder.toString().trim());
	}
	
	class TempBalance{
		private String mbrId;
		private String accNo;
		private String subAccCode;
		private String isin;
		private String mic;
		private String addDefCode;
		private String amount;
		
		public TempBalance(String mbrId, String accNo, String subAccCode, String isin, String mic, String addDefCode, String amount) {
			this.mbrId 		= mbrId;
			this.accNo 		= accNo;
			this.subAccCode	= subAccCode;
			this.isin 		= isin;
			this.mic 		= mic;
			this.addDefCode	= addDefCode;
			this.amount 	= amount;
		}

		public String getMbrId() {
			return mbrId;
		}

		public String getAccNo() {
			return accNo;
		}

		public String getSubAccCode() {
			return subAccCode;
		}

		public String getIsin() {
			return isin;
		}

		public String getMic() {
			return mic;
		}

		public String getAddDefCode() {
			return addDefCode;
		}

		public String getAmount() {
			return amount;
		}
	}
	
}