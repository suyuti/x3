package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.GIRIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALAN_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_PL_SALES_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_PORT_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_PORT_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CUM_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ORANSAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PORTFOLIO_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PORTFOLIO_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SATIS_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SEND_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALUE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PORTFOY_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PORTFOY_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERANS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMACI_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMA_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMA_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_RCV_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_SUB_ACC_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SDR_MBR_ID_OID;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.collateral.orm.PlSalesEntry;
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
 * 
 * @author memek
 *
 */
@Component(name = MksComponent.Collateral)
public final class RT40 implements ErrorConstants {

	private static final String PURPOSE = CollateralConstants.RT40_PURPOSE_SELL_ENTRY;
	
	/**
	 * Orderlardan Bağımsız Olan Bussiness Kontrollerini Yapmak İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return
	 * @throws Exception
	 */
	public static SP orderFreeCheck(SP inSp) throws KSPException {
		SP outSp = new SP();

		try {
			String csdMbrCode            = inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE);          // Alacakli Üye Kodu, saklamaci uye kodu
			String valueDate             = inSp.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE);           // Valör Tarihi
			String csdPortfolioAccNo     = inSp.getAsString(PARAM_KEY_MKK_RT_PORTFOLIO_ACC_NO);     // Porfolio Account
			String csdPorfolioSubAccNo   = inSp.getAsString(PARAM_KEY_MKK_RT_PORTFOLIO_SUB_ACC_NO); // Portfolio SubAccount
			String toAccNo               = inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT);           // Alacakli Hesap Numarası
			String plCustodySubAccountNo = inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT);        // Saklamacı Alt Hesap
			String senderUserCode        = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);               // Gönderen Kullanıcı
			String senderMember          = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);        // Gönderen Üye
			String msgFuncOid            = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID);

			String userType = CollateralUtil.getUserType(senderUserCode);

			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır
			CollateralUtil.checkHasPrivilage(senderUserCode, senderMember, PURPOSE);

			// Saklamacı Üye Kontrol İşlemleri
			String csdMemberOid = CollateralUtil.validateMember(userType, PURPOSE, KSPConstants.SENDER, csdMbrCode);

			// Valor Tarihi Güncel Tarihten Büyük Yada Eşit Olmalıdır
			if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valueDate), new MKKDateTime(true)))
				throw new KSPException(T094_errorCode, "Valör Tarihi Güncel Tarihten Büyük Yada Eşit Olmalıdır!");

			// Portfoy Hesabı Kontrolleri
			CollateralUtil.validateAccount(userType, PURPOSE, KSPConstants.RECEIVER, csdMbrCode, csdPortfolioAccNo);

			SP accountSP = new SP();
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountSP.put(PARAM_KEY_MEMBER_ID, csdMbrCode);
			accountSP.put(PARAM_KEY_ACC_NO, csdPortfolioAccNo);
			accountSP = ServiceExecuter.execute(accountSP);
			if (!(accountSP.get(PARAM_KEY_ACC_CLASS).toString().equals(KSPConstants.YTRMC_SKLM_HSB)
					|| accountSP.get(PARAM_KEY_ACC_CLASS).toString().equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB)
					|| accountSP.get(PARAM_KEY_ACC_CLASS).toString().equals(KSPConstants.YTRMC_FONU_SKLM_HSB)
					|| accountSP.get(PARAM_KEY_ACC_CLASS).toString().equals(KSPConstants.AK_PORTFOY_HESABI)
					|| accountSP.get(PARAM_KEY_ACC_CLASS).toString().equals(KSPConstants.IHRACCI_ORTAK_HESABI)
					|| accountSP.get(PARAM_KEY_ACC_CLASS).toString().equals(KSPConstants.YTRM_ORTK_SKLM_HSB)
					|| accountSP.get(PARAM_KEY_ACC_CLASS).toString().equals(KSPConstants.YMSK_GLOBAL_HESAP)))
				throw new KSPException(Y106_errorCode, "Portföy Hesabının Sınıfı Portfoy Hesabı Olmalıdır");

			String csdPortfolioAccOid = accountSP.get(PARAM_KEY_ACC_OID).toString();

			// Alacakli Hesabı Kontrol
			String toAccountOid = CollateralUtil.validateAccount(userType, PURPOSE, KSPConstants.SENDER, csdMbrCode, toAccNo);

			String csdSubAccountOid = CollateralUtil.getSubAccountOid(plCustodySubAccountNo);
			if (StringUtils.isEmpty(csdSubAccountOid))
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");

			String csdPortfolioSubAccOid = CollateralUtil.getSubAccountOid(csdPorfolioSubAccNo);
			if (StringUtils.isEmpty(csdPortfolioSubAccOid))
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");

			// Alt Hesap Kontrolü
			CollateralUtil.isSubAccAuthDefined(msgFuncOid, csdSubAccountOid, csdPortfolioSubAccOid, csdMbrCode, csdMbrCode);

			outSp.put(PARAM_KEY_MKK_RT_TO_MEMBER_OID       , csdMemberOid);
			outSp.put(PARAM_KEY_MKK_RT_TO_ACC_OID          , toAccountOid);
			outSp.put(PARAM_KEY_MKK_RT_CSD_SUB_ACC_OID     , csdSubAccountOid);
			outSp.put(PARAM_KEY_MKK_RT_CSD_PORT_ACC_OID    , csdPortfolioAccOid);
			outSp.put(PARAM_KEY_MKK_RT_CSD_PORT_SUB_ACC_OID, csdPortfolioSubAccOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSp;
	}

	/**
	 * Gelen Her Bir Satış Emrini Gerçekleştirmek İçin Yazılmış Bir Servistir
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_SELL_PL_ENTRY)
	public SP processOrderSellPlEntry(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String sendMbrCode        = inSp.getAsString(PARAM_KEY_MKK_RT_SEND_MBR_CODE);        // RT Gönderen Üye Kodu
			String toMbrCode          = inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE);          // Saklamacı Üye, alacakli uye
			String plRef              = inSp.getAsString(PARAM_KEY_MKK_RT_REF);
			String toMemberOid        = inSp.getAsString(PARAM_KEY_MKK_RT_TO_MEMBER_OID);        // Alacakli Üye, saklamaci uye
			String toAccOid           = inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACC_OID);           // Alacakli Hesap oid
			String toSubOid           = inSp.getAsString(PARAM_KEY_MKK_RT_CSD_SUB_ACC_OID);      // Saklamcı Alt Hesap
			String portfolioAccOid    = inSp.getAsString(PARAM_KEY_MKK_RT_CSD_PORT_ACC_OID);     // Portfoy Hesap
			String portfolioSubAccOid = inSp.getAsString(PARAM_KEY_MKK_RT_CSD_PORT_SUB_ACC_OID); // Portfoy alt hesap
			String msgIdOid           = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID);
			String msgId              = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID);
			String mic                = inSp.getAsString(PARAM_KEY_MKK_RT_MIC);
			String isin               = inSp.getAsString(PARAM_KEY_MKK_RT_ISIN);
			String secAddDef          = inSp.getAsString(PARAM_KEY_MKK_RT_EK);
			String msgSeqNo           = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_SEQ_NO);
			String valueDate          = inSp.getAsString(PARAM_KEY_MKK_RT_VALUE_DATE);
			String sender             = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember       = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String cumAmount          = inSp.getAsString(PARAM_KEY_MKK_RT_CUM_AMOUNT);
			String toAccNo            = inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT);           // Alacakli Hesap No
			String csdSubAccNo        = inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT);        // Saklamaci Alt Hesap No
			
			plRef = plRef.trim();
			if (plRef.equals(""))
				plRef = " ";
		
			String plReason = null;
			String sdrAccNo = null;
			String amount   = null;

			if (inSp.existsKey(PARAM_KEY_MKK_RT_NEDEN))
				plReason = inSp.getAsString(PARAM_KEY_MKK_RT_NEDEN);

			if (inSp.existsKey(PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO))
				sdrAccNo = inSp.getAsString(PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO);

			if (inSp.existsKey(PARAM_KEY_MKK_RT_SATIS_ADET))
				amount = inSp.getAsString(PARAM_KEY_MKK_RT_SATIS_ADET);

			String csdAccNo = ""; // saklama hesap
			if (csdSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
				csdAccNo = toAccNo;
			else if (csdSubAccNo.equals(KSPConstants.REHIN_VERILEN_KIYMETLER))
				csdAccNo = sdrAccNo;

			String userType = CollateralUtil.getUserType(sender);
			
			// Isin, Mic Validation
			String isinMicOid = CollateralUtil.validateIsinMic(PURPOSE, mic, isin, userType);
			if (StringUtils.isEmpty(isinMicOid))
				throw new KSPException(H086_errorCode, "Sistem Hatası. Kıymet Sistemde Bulunamadı!.");
			
			if (secAddDef.length() > 1 && 'Z' == secAddDef.charAt(1))
				CollateralUtil.makeExchangeBanControls(sendMbrCode, sdrAccNo, toMbrCode, toAccNo, isinMicOid);

			// KT143 hata kontrolu
			if (CollateralUtil.isAmountHasKurush(amount)) {
				SP crossListingIsinSP = new SP();
				crossListingIsinSP.setServiceName(MksServiceEnum.GET_CROSS_LIST_ISIN_BY_ISINMICOID);
				crossListingIsinSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
				crossListingIsinSP = ServiceExecuter.execute(crossListingIsinSP);
				if (!crossListingIsinSP.isEmpty() && "0".equals(crossListingIsinSP.getAsString("DIGIT"))) 
					throw new KSPException(ErrorConstants.KT143_errorCode);
			}

			// Ek Tanm Kontrolu
			String addDefCodeOid = CollateralUtil.validateAddDefCode(PURPOSE, secAddDef, toMbrCode, userType, KSPConstants.RECEIVER);
			if (StringUtils.isEmpty(addDefCodeOid))
				throw new KSPException(H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { secAddDef });

			if (CollateralUtil.addDefContextExist(KSPConstants.BAGLAM_VAR, secAddDef))
				throw new KSPException(RT62_errorCode);

			boolean isOransal = inSp.get(PARAM_KEY_MKK_RT_ORANSAL).toBoolean();
			String fromMemberOid = CollateralUtil.getMemberOid(sendMbrCode);// RT Gönderen Oid

			PlList plList;
			
			if (isOransal) {
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select plList from PlList plList                       ");
				queryBuilder.append(" where plList.plContractno           = :plContractNo   ");
				queryBuilder.append("   and plList.rcvSubaccNoOid         = :rcvSubAccNoOid ");
				queryBuilder.append("   and plList.memberBySdrMbrIdOid    = :sdrMbrIdOid    ");
				queryBuilder.append("   and plList.memberByRcvMbrIdOid    = :rcvMbrIdOid    ");
				queryBuilder.append("   and plList.accountByPlRcvAccIdOid = :plRcvAccIdOid  ");

				if (csdSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
					queryBuilder.append(" and plList.accountByRcvAccIdOid =:plRcvAccIdOid   ");

				Query<PlList> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_PL_CONTRACT_NO     , plRef);
				query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID , toSubOid);
				query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID     , toMemberOid);
				query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID     , fromMemberOid);
				query.setParameter(QUERY_PARAM_PL_RCV_ACC_ID_OID  , toAccOid);

				List<PlList> list = query.list();

				BigDecimal totalAmount = BigDecimal.ZERO;
				if (!list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						plList = list.get(i);
						PlBalance plBalance = CollateralUtil.investorAccountListExist(plList.getObjid(), isinMicOid, addDefCodeOid);
						if (plBalance != null) {
							CollateralUtil.checkIsPlExitFlagY(plBalance.getObjid());

							if (!plBalance.getPlBalance().equals(BigDecimal.ZERO))
								totalAmount = totalAmount.add(plBalance.getPlBalance());
						}
					}
				}

				if (new BigDecimal(cumAmount).compareTo(totalAmount) > 0)
					throw new KSPException(B020_errorCode, "İlgili Kümüle Adet Yatrımcı İşlem Listesindeki Adet Toplamından Küçük veya Eşit Olmalıdır");
			}

			String plListOid = null;
			
			// Sender Account Related Control
			String csdAccountOid = "";
			if (sdrAccNo != null) {
				String fromAccOid = CollateralUtil.getAccountOid(sendMbrCode, sdrAccNo);
				if(StringUtils.isEmpty(fromAccOid))
					throw new KSPException(RT15_errorCode, "Gönderen Hesap Bulunamadı!.");

				// saklamaci hesap
				csdAccountOid = CollateralUtil.getAccountOid(toMbrCode, csdAccNo);
				if(StringUtils.isEmpty(csdAccountOid))
					throw new KSPException(RT18_errorCode, "Alacaklı Hesap Sistemde Bulunamadı!.");

				plListOid = CollateralUtil.findPlList(plRef, plReason, toSubOid, fromMemberOid, toMemberOid, fromAccOid, csdAccountOid, toAccOid);

				PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, isinMicOid, addDefCodeOid);

				if (plBalance != null) {
					if (plBalance.getPlBalance().compareTo(new BigDecimal(amount)) < 0)
						throw new KSPException(B056_errorCode, "Yatırımcı İşlem Listesindeki Bakiye Satılan Adete Eşit veya Büyük Olmalıdır");

					CollateralUtil.checkIsPlExitFlagY(plBalance.getObjid());

					CollateralUtil.lockObjectWithNoWait(plBalance);
				}
				else
					throw new KSPException(B021_errorCode, "İlgili Yatırımcı İşlem Listesinde Bakiye Olmalıdır");
			}

			// Kümüle adet yada satıs adeti kontrol edilir.
			String controlAmount = null;
			if (amount != null)
				controlAmount = amount;
			else if (cumAmount != null)
				controlAmount = cumAmount;
			
			// Kıymet sınıfı DİBS ise, Rehin Teminat girilecek adet küsuratlı olamaz (KT131)
			CollateralUtil.checkAmountHasKurush(isin, plListOid != null ? amount : controlAmount);

			PlSalesEntry plSalesEntry = new PlSalesEntry();
			plSalesEntry.setMsgIdOid(msgIdOid);
			plSalesEntry.setMsgSeqNo(Long.parseLong(msgSeqNo));
			plSalesEntry.setValorDate(valueDate);
			plSalesEntry.setIsinMicOid(isinMicOid);
			plSalesEntry.setAddDefCodeOid(addDefCodeOid);
			plSalesEntry.setPlSdrMbrIdOid(fromMemberOid);// RT Gönderen Üye
			plSalesEntry.setMember(toMemberOid);// Saklamacı Üye
			plSalesEntry.setAccountByRcvAccIdOid(portfolioAccOid);
			plSalesEntry.setRcvSubaccNoOid(portfolioSubAccOid);
			plSalesEntry.setAccountBySdrAccIdOid(csdAccountOid);
			plSalesEntry.setSdrSubaccNoOid(toSubOid);
			if (plListOid != null) {
				plSalesEntry.setAmount(new BigDecimal(amount));
				plSalesEntry.setPlListOid(plListOid);
			}
			else
				plSalesEntry.setAmount(new BigDecimal(cumAmount));
			
			plSalesEntry.setPlContractno(plRef);
			plSalesEntry.setOpStat(GIRIS);
			plSalesEntry.setRetransferFlag("Y");
			plSalesEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			plSalesEntry.setPlRcvAccIdOid(toAccOid);
			
			// ELUS icin zorunlu ve tekil olmali!
			CollateralUtil.checkContractNo(plSalesEntry, true);

			session.save(plSalesEntry);
			session.flush();

			SP tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(PARAM_KEY_MESSAGE_OID, msgIdOid);
			tempSp.put(PARAM_KEY_MESSAGE_ID, msgId);
			tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
			tempSp.put(PARAM_KEY_GONDEREN_UYE_KODU, sendMbrCode);
			tempSp.put(PARAM_KEY_SAKLAMACI_UYE_KODU, toMbrCode);
			tempSp.put(PARAM_KEY_VALOR_TARIHI, valueDate);
			tempSp.put(PARAM_KEY_PORTFOY_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_PORTFOLIO_ACC_NO));
			tempSp.put(PARAM_KEY_PORTFOY_ALT_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_PORTFOLIO_SUB_ACC_NO));
			tempSp.put(PARAM_KEY_SAKLAMA_HESAP, csdAccNo);
			tempSp.put(PARAM_KEY_ALAN_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
			tempSp.put(PARAM_KEY_SAKLAMA_ALT_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
			tempSp.put(PARAM_KEY_REFERANS, plRef);
			tempSp.put(PARAM_KEY_MIC, mic);
			tempSp.put(PARAM_KEY_ISIN, isin);
			tempSp.put(PARAM_KEY_EK_TANIM, secAddDef);

			if (isOransal)
				amount = cumAmount;

			tempSp.put(PARAM_KEY_ADET, amount);
			tempSp.put(PARAM_KEY_NEDEN, plReason);
			tempSp.put(PARAM_KEY_GONDEREN_HESAP, sdrAccNo);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			tempSp = CollateralUtil.askForPrivilage(sender, senderMember, CollateralConstants.RT42_PURPOSE_APPROVE);
			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.put(PARAM_KEY_ORDER_TABLE, 0, PARAM_KEY_MKK_RT_MKK_MSJ_NO, msgId);
				tempSp.put(PARAM_KEY_ORDER_TABLE, 0, PARAM_KEY_MKK_PL_SALES_ENTRY_OID, plSalesEntry.getObjid());
				
				return tempSp;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
}