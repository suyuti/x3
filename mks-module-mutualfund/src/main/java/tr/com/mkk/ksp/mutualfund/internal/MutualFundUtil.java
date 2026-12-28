package tr.com.mkk.ksp.mutualfund.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_RC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_USERNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DETAILS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREPARATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVED_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BS_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RECORD_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VALOR_DATE;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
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
import tr.com.mkk.ksp.mutualfund.orm.MfundBsBatch;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsList;
import tr.com.mkk.ksp.mutualfund.orm.MfundCptIncreases;
import tr.com.mkk.ksp.mutualfund.orm.MfundMbrParamEntry;
import tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams;
import tr.com.mkk.ksp.securities.orm.IsinsMic;


/**
 * Yatırım fonları işlemleri kapsamında kullanılan veritabanı obje bağlantıları, bağımlı diğer servislerin çağrıldığı class.
 */
@Component(name = MksComponent.MutualFund)
public final class MutualFundUtil {
	public static final String BALANCE_INCREASE = "MKK_INST_INCREASE";
	public static final String BALANCE_DECREASE = "MKK_INST_DECREASE";

	/**
	 * Parametre olarak geçen mesaj id ile mesaj tablosundan bu mesaja ait detay bilgilerini ilgili servisi çağırmak sureti ile çeken metot.
	 * 
	 * @param 	msgId Mesaj numarası değişkeni.
	 * @return 	getMessageOutSP Sistemde mevcut ilgili mesaj numarasına ait olan mesaj bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(Servis ismi :
	 *      ACCESS_CONTROL_GET_MESSAGE)
	 */
	public static SP getMessageById(String msgId) throws KSPException {
		SP getMessageSP = new SP();
		getMessageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		getMessageSP.put(MutualFundConstants.LBL_MESSAGE_ID, msgId);
		SP getMessageOutSP = ServiceExecuter.execute(getMessageSP);

		if (getMessageOutSP.isEmpty())
			throw new KSPException(ErrorConstants.M002_errorCode, "");

		return getMessageOutSP;
	}

	/**
	 * 
	 * @param 	msgOid
	 * @return
	 * @throws 	KSPException
	 */
	public static SP getMessageByOId(String msgOid) throws KSPException {
		SP getMessageSP = new SP();
		getMessageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		getMessageSP.put(PARAM_KEY_MESSAGE_OID, msgOid);
		SP getMessageOutSP = ServiceExecuter.execute(getMessageSP);

		if (getMessageOutSP.isEmpty())
			throw new KSPException(ErrorConstants.M002_errorCode, "");

		return getMessageOutSP;
	}

	/**
	 * Talimat oluştururken kullanılacak olan TalimatId'yi üretir
	 * 
	 * @return
	 * @throws	KSPException
	 */
	public static String getInstructionId() throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * Sistemde yer alan üye id'si verilmiş üyeye ait bilgileri döndüren metot.
	 * 
	 * @param 	investorMember Yatırımcı üye kodu.
	 * @return 	memberOutSP Sistemde yer alan ilgili yatırımcının bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 */
	public static SP getMemberById(String investorMember) throws KSPException {
		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSP.put(MutualFundConstants.LBL_MEMBER_ID, investorMember);
		SP memberOutSP = ServiceExecuter.execute(memberSP);

		if (memberOutSP.isEmpty())
			throw new KSPException(ErrorConstants.U001_errorCode, "");
		
		return memberOutSP;
	}
	
	/**
	 * Sistemde yer alan üye id'si verilmiş üyeye ait bilgileri döndüren metot.
	 * 
	 * @param 	mbrId
	 * @return
	 * @throws 	KSPException
	 */
	public static SP getMemberByMbrId(String mbrId) throws KSPException {
		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSP.put(MutualFundConstants.LBL_MEMBER_ID, mbrId);
		return ServiceExecuter.execute(memberSP);
	}

	/**
	 * İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot.
	 * 
	 * @param 	isinMicOid Kıymet objidsi
	 * @return 	securityOutSP Sistemde kayıtlı olan kıymetin bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 */
	public static SP getSecurityByOid(String isinMicOid) throws KSPException {
		SP securitySP = new SP();
		securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		securitySP.put(MutualFundConstants.LBL_ISIN_MIC_OID, isinMicOid);
		SP securityOutSP = null;
		securityOutSP = ServiceExecuter.execute(securitySP);
		
		if (securityOutSP.isEmpty())
			throw new KSPException(ErrorConstants.H001_errorCode, "");
	
		return securityOutSP;
	}

	/**
	 * İlgili ISIN ve MIC'in sistemde tanımlı olan bilgilerini çeken metot.
	 * 
	 * @param 	isin ISIN bilgisi.
	 * @param 	mic MIC bilgisi.
	 * @return 	securityOutSP Sistemde kayıtlı olan ilgili ISIN ve MIC bilgilerine karşılık gelen kıymetin bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili ISIN ve MIC'in sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 */
	public static SP getSecurityByIsinMic(String isin, String mic) throws KSPException {
		SP securitySP = new SP();
		securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		securitySP.put(MutualFundConstants.LBL_ISIN, isin);
		securitySP.put(MutualFundConstants.LBL_MIC, mic);
		SP securityOutSP = ServiceExecuter.execute(securitySP);
		
		if (securityOutSP.isEmpty())
			throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { mic, isin });
		
		return securityOutSP;
	}

	/**
	 * 
	 * @param 	isin
	 * @return
	 * @throws 	KSPException
	 */
	public static SP getSecurityByIsin(String isin) throws KSPException {
		SP securitySP = new SP();
		securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		securitySP.put(MutualFundConstants.LBL_ISIN, isin);
		SP securityOutSP = ServiceExecuter.execute(securitySP);
		
		if (securityOutSP.isEmpty())
			throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { "", isin });
		
		return securityOutSP;
	}

	/**
	 * Hesap objid'si bilgisine göre sistemden ilgili hesaba ait bilgileri çeken metot.
	 * 
	 * @param 	accountOid Hesap objid'si.
	 * @return 	accountOutSP Sistemde kayıtlı olan ilgili hesaba ait hesap bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 */
	public static SP getAccountByOid(String accountOid) throws KSPException {
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accountSP.put(MutualFundConstants.LBL_OID, accountOid);
		SP accountOutSP = ServiceExecuter.execute(accountSP);
		
		if (accountOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.Y001_errorCode, "");
		
		return accountOutSP;
	}

	/**
	 * Üye id'si ve hesap numarası bilgilerine göre sistemden ilgili hesaba ait bilgileri çeken metot.
	 * 
	 * @param 	mbrId Üye kodu bilgisi.
	 * @param 	accNo Hesap numarası bilgisi.
	 * @return 	accountOutSP Sistemde yer alan ilgili üyeye ve hesap numarasına ait hesap bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) Üye id'si ve hesap numarası bilgilerine göre sistemden ilgili hesaba ait bilgileri çeken metot(servis ismi :
	 *      ACCOUNT_GET_ACCOUNT)
	 */
	public static SP getAccountById(String mbrId, String accNo) throws KSPException {
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accountSP.put(MutualFundConstants.LBL_MEMBER_ID, mbrId);
		accountSP.put(MutualFundConstants.LBL_ACC_NO, accNo);
		SP accountOutSP = ServiceExecuter.execute(accountSP);
		
		if (accountOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.TM79_errorCode, "");
		

		return accountOutSP;
	}

	/**
	 * Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu.
	 * 
	 * @param 	investorMember Yatırımcı üye ait objid.
	 * @return 	memberOutSP Sistemde yer alan ilgili üyeye ait hesapları ve bu hesaplar hakkındaki bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 */
	public static SP getMemberByOid(String investorMember) throws KSPException {
		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSP.put(MutualFundConstants.LBL_OID, investorMember);
		SP memberOutSP = ServiceExecuter.execute(memberSP);
		
		if (memberOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.U056_errorCode, "");
		

		return memberOutSP;
	}

	/**
	 * Gönderilen ek tanım, hesap objid, alt hesap objid, kıymet objid'sine göre sistemdeki bakiyeyi çeken metot.
	 * 
	 * @param 	addDefCodeOid Ke tanım objid'si.
	 * @param 	invAccOid Hesap numarası objid'si.
	 * @param 	subAccOid Alt hesap objid'si.
	 * @param 	isinMicOid Kıymet objid'si.
	 * @return 	getBalanceOutSP İlgili bilgilere uygun olan bakiye bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.instruction.internal.BalanceUtil#getBalance(SP) Gönderilen ek tanım, hesap objid, alt hesap objid, kıymet objid'sine göre sistemdeki bakiyeyi çeken metot(servis ismi
	 *      : INSTRUCTION_GET_BALANCE)
	 */
	public static SP getBalance(String addDefCodeOid, String invAccOid, String subAccOid, String isinMicOid) throws KSPException {
		SP getBalanceSP = new SP();
		getBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		getBalanceSP.put(MutualFundConstants.LBL_ADD_DEF_CODE_OID, addDefCodeOid);
		getBalanceSP.put(MutualFundConstants.LBL_ACCOUNT_OID, invAccOid);
		getBalanceSP.put(MutualFundConstants.LBL_SUBACCOUNT_OID, subAccOid);
		getBalanceSP.put(MutualFundConstants.LBL_ISIN_MIC_OID, isinMicOid);
		SP getBalanceOutSP = ServiceExecuter.execute(getBalanceSP);
		
		if (getBalanceOutSP.get("BALANCE_COUNT").toInteger() == 0)
			getBalanceOutSP.put(MutualFundConstants.LBL_BALANCE, MutualFundConstants.VAL_STR_0);
		

		return getBalanceOutSP;
	}

	/**
	 * Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot.
	 * 
	 * @param 	secAddDefOid Ek tanım objid'si.
	 * @return 	secAddDefOutSP İlgili ek tanıma ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 */
	public static SP getSecAddDefByOid(String secAddDefOid) throws KSPException {
		SP secAddDefSP = new SP();
		secAddDefSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		secAddDefSP.put(MutualFundConstants.LBL_ADD_DEF_OID, secAddDefOid);
		SP secAddDefOutSP = ServiceExecuter.execute(secAddDefSP);
		
		if (secAddDefOutSP.isEmpty())
			throw new KSPException(ErrorConstants.H014_errorCode, "");

		return secAddDefOutSP;
	}

	/**
	 * Ek tanımın kodu verilir Oid si döner.
	 * 
	 * @param 	addDefCode
	 * @return
	 * @throws 	KSPException
	 */
	public static final String getAddDefCodeOid(String addDefCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		spIn.put("ADD_DEF_CODE", addDefCode);
		SP spOut = ServiceExecuter.execute(spIn);
		
		if (spOut.existsKey("ADD_DEF_OID"))
			return spOut.getAsString("ADD_DEF_OID");
		
		return null;
	}

	/**
	 * ISIN bilgisi ile sistemden o ISIN'e ait bilgileri çeken metot.
	 * 
	 * @param 	isin ISIN bilgisi.
	 * @return 	secIsinOutSP İlgili ISIN'e ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getIsin(SP) ISIN bilgisi ile sistemden o ISIN'e ait bilgileri çeken metot(servis ismi : SECURITIES_GET_ISIN)
	 */
	public static SP getSecIsin(String isin) throws KSPException {
		SP secIsinSP = new SP();
		secIsinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		secIsinSP.put(MutualFundConstants.LBL_ISIN, isin);
		SP secIsinOutSP = ServiceExecuter.execute(secIsinSP);
		
		if (secIsinOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isin });
		
		return secIsinOutSP;
	}

	/**
	 * 
	 * @param 	isin
	 * @return
	 * @throws 	KSPException
	 */
	public static SP getIsin(String isin) throws KSPException {
		SP secIsinSP = new SP();
		secIsinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		secIsinSP.put(MutualFundConstants.LBL_ISIN, isin);
		return ServiceExecuter.execute(secIsinSP);
	}
	
	public static SP getIsinSPByIsinMicOid(String isinMicOid) throws KSPException {
		SP secIsinSP = new SP();
		secIsinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		secIsinSP.put(MutualFundConstants.LBL_ISIN_MIC_OID, isinMicOid);
		return ServiceExecuter.execute(secIsinSP);
	}

	/**
	 * Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde yetkisinin olup olmadığı bilgisini kontrol eden metot.
	 * 
	 * @param userCode Kullanıcı kodu bilgisi.
	 * @param mbrId Üye kodu bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgPurpose Mesaj işlevi bilgisi.
	 * @return ServiceExecuter.execute(spIn) İlgili bilgilere göre o menüyü ya da fonksiyonu kullanan kişinin hakkının bulunup bulunmadığının bilgisini içeren
	 *         {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 */
	public static SP call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(String userCode, String mbrId, String msgType, String msgPurpose) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put(MutualFundConstants.LBL_USER_CODE, userCode);
		spIn.put(MutualFundConstants.LBL_MBR_ID, mbrId);
		spIn.put(MutualFundConstants.LBL_MSG_TYPE, msgType);
		spIn.put(MutualFundConstants.LBL_MSG_PURPOSE, msgPurpose);
		return ServiceExecuter.execute(spIn);
	}

	// 
	/**
	 * Member bilgilerini almak için kullanılacak service için kullanılacak..
	 * @param 	spIn
	 * @param 	purpose
	 * @param 	senderReference
	 * @return
	 * @throws 	KSPException
	 * @throws 	CSException
	 */
	public static SP accessControlProcessMessage(SP spIn, String purpose, String senderReference) throws KSPException, CSException {
		SP message = new SP();
		SP spout = null;
			 
		try {
			if(spIn.existsAndNotBlank(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL))
				message.put(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL));
				
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put(PARAM_KEY_RECEIVER, KSPConstants.MKK_CODE);

			if (spIn.existsAndNotEmpty(PARAM_KEY_SENDER))
				message.put(PARAM_KEY_SENDER, spIn.get(PARAM_KEY_SENDER).toString());
			else
				message.put(PARAM_KEY_SENDER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());

			if (spIn.existsAndNotEmpty(PARAM_KEY_SENDER_MEMBER))
				message.put(PARAM_KEY_SENDER_MEMBER, spIn.get(PARAM_KEY_SENDER_MEMBER).toString());
			else
				message.put(PARAM_KEY_SENDER_MEMBER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString());

			if (spIn.existsAndNotEmpty(PARAM_KEY_CORE_RC)) {
				message.put(PARAM_KEY_XML, spIn.get(PARAM_KEY_CORE_RC).toString());
				message.put(PARAM_KEY_SIGN, spIn.get(PARAM_KEY_CORE_SIGN).toString());
			}
			else {
				message.put(PARAM_KEY_XML, "No SmartCard is present");
				message.put(PARAM_KEY_SIGN, "");
			}
			message.put(PARAM_KEY_PREPARATION_DATE, new MKKDateTime(true).toDateString());
			message.put(PARAM_KEY_RECEIVED_DATE, new MKKDateTime(true).toDateString());
			message.put(PARAM_KEY_SENDER_REFERENCE, senderReference);
			message.put(PARAM_KEY_PURPOSE, purpose);
			message.put(PARAM_KEY_VERSION, KSPConstants.VERSION);
			message.put(PARAM_KEY_TYPE, KSPConstants.YATIRIM_FONU);

			spout = ServiceExecuter.executeInNewTx(message);

			message.put(PARAM_KEY_MESSAGE_ID, spout.getAsString(PARAM_KEY_MESSAGE_ID));
			message.put(PARAM_KEY_MESSAGE_OID, spout.getAsString(PARAM_KEY_MESSAGE_OID));
			message.put(PARAM_KEY_SENDER_TYPE, spout.getAsString(PARAM_KEY_SENDER_TYPE));
			message.put(PARAM_KEY_MSG_FUNCTION_OID, spout.getAsString(PARAM_KEY_MSG_FUNCTION_OID));

			if (message.existsKey(PARAM_KEY_XML))
				message.remove(PARAM_KEY_XML);

			if (message.existsKey(PARAM_KEY_SIGN))
				message.remove(PARAM_KEY_SIGN);

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return message;
	}

	/**
	 * Gönderilen ek tanım ile o ek tanıma ait bütün bilgileri sistemden çeken metot.
	 * 
	 * @param 	secAddDefId Ek tanım kodu bilgisi.
	 * @return 	secAddDefOutSP İlgili ek tanıma ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Gönderilen ek tanım ile o ek tanıma ait bütün bilgileri sistemden çeken metot(servis ismi :
	 *      SECURITIES_GET_ADDITIONAL_DEF)
	 */
	public static SP getSecAddDefById(String secAddDefId) throws KSPException {
		SP secAddDefSP = new SP();
		secAddDefSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		secAddDefSP.put(MutualFundConstants.LBL_ADD_DEF_CODE, secAddDefId);
		SP secAddDefOutSP = ServiceExecuter.execute(secAddDefSP);
		
		if (secAddDefOutSP.isEmpty())
			throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { secAddDefId });
		
		return secAddDefOutSP;
	}

	/**
	 * Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot.
	 * 
	 * @param 	instCode Talimat kodu bilgisi.
	 * @return 	findInstructionOutSP İlgili talimat koduna ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionCode(SP) Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot(servis ismi :
	 *      MKK_INST_FIND_INST_CODE)
	 */
	public static SP findInstCodeOidByCode(String instCode) throws KSPException {
		SP findInstructionSP = new SP();
		findInstructionSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		findInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CODE, instCode);
		SP findInstructionOutSP = ServiceExecuter.execute(findInstructionSP);
		
		if (findInstructionOutSP == null || findInstructionOutSP.isEmpty())
			throw new KSPException(ErrorConstants.TM260_errorCode, "");

		return findInstructionOutSP;
	}

	/**
	 * Alt hesap numarasına göre objid'sini çeken metot.
	 * 
	 * @param 	subAccCode Alt hesap kodu bilgisi.
	 * @return 	getSubAccOutSP İlgili alt hesaba ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromCode(SP) Alt hesap numarasına göre objid'sini çeken metot(servis ismi : GET_SUBACCOUNT_FROM_CODE)
	 */
	public static SP getSubAccountFromCode(String subAccCode) throws KSPException {
		SP getSubAccSP = new SP();
		getSubAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		getSubAccSP.put(MutualFundConstants.LBL_SUBACCCODE_LC, subAccCode);
		SP getSubAccOutSP = ServiceExecuter.execute(getSubAccSP);
		
		if (getSubAccOutSP.isEmpty())
			throw new KSPException(ErrorConstants.TM44_errorCode, "");

		return getSubAccOutSP;
	}

	/**
	 * Alt hesap objid'si ile sistemde yer alan bu objid'ye karşılık gelen alt hesabın kodunu çeken metot.
	 * 
	 * @param 	subAccOid Alt hesap objid'si.
	 * @return 	getSubAccOutSP İlgili alt hesaba ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromOid(SP) Alt hesap objid'si ile sistemde yer alan bu objid'ye karşılık gelen alt hesabın kodunu çeken metot(servis
	 *      ismi : GET_SUBACCOUNT_FROM_OID)
	 */
	public static SP getSubAccountFromOid(String subAccOid) throws KSPException {
		SP getSubAccSP = new SP();
		getSubAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		getSubAccSP.put(MutualFundConstants.LBL_SUBACCOID_LC, subAccOid);
		SP getSubAccOutSP = ServiceExecuter.execute(getSubAccSP);
		
		if (getSubAccOutSP.isEmpty())
			throw new KSPException(ErrorConstants.TM44_errorCode, "");

		return getSubAccOutSP;
	}

	/**
	 * Üye ve hesap sınıfı ile ilgili hesabın objid'sini çeken metot.
	 * 
	 * @param 	mbrId Üye kodu bilgisi.
	 * @param 	accClass Hesap sınıfı bilgisi.
	 * @return 	getAccountByClassOutSP İlgili üyeye ve hesap sınıfına ait hesap bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.account.internal.AccountUtil#getMbrAccByClassAndCode(SP) Üye ve hesap sınıfı ile ilgili hesabın objid'sini çeken metot(servis ismi : ACCOUNT_GET_MBRACC_BY_CLASS)
	 */
	public static SP getAccountByClass(String mbrId, String accClass) throws KSPException {
		SP getAccountByClassSP = new SP();
		getAccountByClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
		getAccountByClassSP.put(MutualFundConstants.LBL_MEMBER_ID, mbrId);
		getAccountByClassSP.put(MutualFundConstants.LBL_ACC_CLASS, accClass);
		SP getAccountByClassOutSP = ServiceExecuter.execute(getAccountByClassSP);
		
		if (getAccountByClassOutSP.isEmpty())
			throw new KSPException(ErrorConstants.Y170_errorCode, mbrId + " veya " + accClass + " tanımlı değil.");

		return getAccountByClassOutSP;
	}

	/**
	 * Gönderilen talimat iptal objid, talimat iptal tipi ve mesaj objid'sine göre ilgili talimatı iptal eden metot.
	 * 
	 * @param 	instCancelOid İptal talimatı objid'si bilgisi.
	 * @param 	cancelType İptal tipi bilgisi.
	 * @param 	msgOid Mesaj objid'si bilgisi.
	 * @return 	cancelInstructionOutSP İlgili iptal talimat bilgilerine ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.instruction.OR12#cancelInstruction(SP) Gönderilen talimat iptal objid, talimat iptal tipi ve mesaj objid'sine göre ilgili talimatı iptal eden metot(servis ismi :
	 *      MKK_INST_CANCEL_INSTRUCTION)
	 */
	public static SP cancelInstruction(String instCancelOid, String cancelType, String msgOid) throws KSPException {
		SP cancelInstructionSP = new SP();
		cancelInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
		cancelInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CANCEL_OID, instCancelOid);
		cancelInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CANCEL_TYPE, cancelType);
		cancelInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_ID_OID, msgOid);
		SP cancelInstructionOutSP = ServiceExecuter.execute(cancelInstructionSP);
		
		if (cancelInstructionOutSP.isEmpty())
			throw new KSPException(ErrorConstants.TM260_errorCode, "");

		return cancelInstructionOutSP;
	}

	/**
	 * Gönderilen mesaj objid ve emir sıra numarasına göre sistemde yer alan ilgili talimatı çeken metot.
	 * 
	 * @param 	msgOid Mesaj objid bilgisi.
	 * @param 	msgSeqNo Mesaj sıra numarası bilgisi.
	 * @return 	findInstructionOutSP İlgili bilgilere uygun talimat bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionByMsgOid(SP) Gönderilen mesaj objid ve emir sıra numarasına göre sistemde yer alan ilgili talimatı çeken
	 *      metot(servis ismi : MKK_INST_FIND_INSTRUCTION_BY_MSGOID)
	 */
	public static SP findInstByMsgOid(String msgOid, BigDecimal msgSeqNo) throws KSPException {
		SP findInstructionSP = new SP();
		findInstructionSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
		findInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_OID, msgOid);
		findInstructionSP.put(MutualFundConstants.LBL_MKK_INST_SEQ_NO, msgSeqNo);
		return ServiceExecuter.execute(findInstructionSP);
	}

	/**
	 * Yatırım Fonu giriş bilgilerini parametre olarak gelen bilgilerle veritabanından, ilgili tablo hibernate nesnesi ile çeken metot.
	 * 
	 * @param 	messageId Mesaj objid bilgisi.
	 * @param 	orderNo Mesaj sıra numarası bilgisi.
	 * @return 	transferDetail İlgili mesaj bilgilerine ait olan yatırım fonu giriş bilgilerini içeren {@link tr.com.mkk.ksp.mutualfund.orm.MfundBsList MfundBsList} tipindeki nesne.
	 * @throws 	Exception
	 * @see 	tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Gönderilen mesaj id'si ile sistemdeki mesaj id'sinin kontrolünü sağlayan metot(servis ismi
	 *      :ACCESS_CONTROL_GET_MESSAGE)
	 */
	@SuppressWarnings("unchecked")
	public static MfundBsList getMutualFundInformation(String messageId, BigDecimal orderNo) throws KSPException {
		if (messageId == null) 
			throw new KSPException(ErrorConstants.M002_errorCode, "");
		
		try {
			SP getMessageSP = new SP();
			getMessageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			getMessageSP.put(MutualFundConstants.LBL_MESSAGE_ID, messageId);
			getMessageSP = ServiceExecuter.execute(getMessageSP);

			Session session = HibernateUtil.getSession();
			Query<MfundBsList> query = session.createQuery("select re from MfundBsList as re where re.msgIdOid=:msgno and re.msgSeqNo=:orderno ");
			query.setParameter("msgno", ((getMessageSP.existsKey(MutualFundConstants.LBL_MESSAGE_OID)) ? getMessageSP.getAsString(MutualFundConstants.LBL_MESSAGE_OID) : messageId));
			query.setParameter("orderno", orderNo);
			List<MfundBsList> it = query.list();
			
			if (it.isEmpty())
				throw new KSPException(ErrorConstants.M002_errorCode, "Mesaj Id=" + messageId + " ve Emir No=" + orderNo + " olan emrin sistemde kaydı bulunamadı");

			return it.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken metot.
	 * 
	 * @param 	isin ISIN bilgisi.
	 * @param 	mic MIC bilgisi.
	 * @param 	userType Kullanıcı tipi bilgisi.
	 * @param 	msgType Mesaj tipi bilgisi.
	 * @param 	msgFunc Mesaj fonksiyon bilgisi.
	 * @return 	isinOutSP İlgili ISIN'in uygunluğunu ve sistemde kaydının olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 */
	public static SP validateISIN(String isin, String mic, String userType, String msgType, String msgFunc) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		isinSP.put(MutualFundConstants.LBL_ISIN, 			isin);
		isinSP.put(MutualFundConstants.LBL_MIC, 			mic);
		isinSP.put(MutualFundConstants.LBL_USER_TYPE, 		userType);
		isinSP.put(MutualFundConstants.LBL_MSG_TYPE, 		msgType);
		isinSP.put(MutualFundConstants.LBL_MSG_FUNCTION, 	msgFunc);

		return ServiceExecuter.execute(isinSP);
	}

	/**
	 * Gönderilen kullanıcı bilgilerine göre o üyenin geçerliliğini kontrol eden metot.
	 * 
	 * @param 	spin Kullanıcı bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return 	memberOutSP İlgili üyenin kodunu ve objid'sini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.account.internal.MemberUtil#validateMember(SP) Gönderilen üye bilgilerine göre o üyenin geçerliliğini kontrol edip ilgili üyeye ait objid'yi ve kodu çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_MEMBER)
	 */
	public static SP validateMember(SP spin) throws KSPException {
		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
		memberSP.put(MutualFundConstants.LBL_USER_TYPE, 		spin.getAsString(MutualFundConstants.LBL_USER_TYPE));
		memberSP.put(MutualFundConstants.LBL_MSG_TYPE, 			spin.getAsString(MutualFundConstants.LBL_MSG_TYPE));
		memberSP.put(MutualFundConstants.LBL_MSG_FUNCTION, 		spin.getAsString(MutualFundConstants.LBL_MSG_FUNCTION));
		memberSP.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, 	spin.getAsString(MutualFundConstants.LBL_SEND_OR_RECEIVE));
		memberSP.put(MutualFundConstants.LBL_MIC_CODE, 			spin.existsKey(MutualFundConstants.LBL_MIC_CODE) ? spin.getAsString(MutualFundConstants.LBL_MIC_CODE) : "");

		if (spin.existsKey(MutualFundConstants.LBL_MBR_OID))
			memberSP.put(MutualFundConstants.LBL_MBR_OID, 		spin.getAsString(MutualFundConstants.LBL_MBR_OID));
		else
			memberSP.put(MutualFundConstants.LBL_MEMBER_ID, 	spin.getAsString(MutualFundConstants.LBL_MEMBER_ID));

		return ServiceExecuter.execute(memberSP);
	}

	/**
	 * Gönderilen ek tanım bilgilerine göre o ek tanımın geçerliliğini kontrol edip ilgili ek tanıma ait bilgileri çeken metot.
	 * 
	 * @param 	spin Ek tanım bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return 	addDefOutSP İlgili ek tanımın uygunluğunu ve sistemde kaydının olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateAddDefCode(SP) Gönderilen ek tanım bilgilerine göre o ek tanımın geçerliliğini kontrol edip ilgili ek tanıma ait bilgileri
	 *      çeken metot(servis ismi : SECURITIES_VALIDATE_SEC_ADDEF)
	 */
	public static SP validateAddDefCode(SP spin) throws KSPException {
		SP addDefSP = new SP();
		addDefSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		addDefSP.put(MutualFundConstants.LBL_SENDER_RECEIVER, 	spin.getAsString(MutualFundConstants.LBL_SENDER_RECEIVER));
		addDefSP.put(MutualFundConstants.LBL_MBR_ID, 			spin.getAsString(MutualFundConstants.LBL_MBR_ID));
		addDefSP.put(MutualFundConstants.LBL_ADD_DEF_CODE, 		spin.getAsString(MutualFundConstants.LBL_ADD_DEF_CODE));
		addDefSP.put(MutualFundConstants.LBL_USER_TYPE, 		spin.getAsString(MutualFundConstants.LBL_USER_TYPE));
		addDefSP.put(MutualFundConstants.LBL_MSG_TYPE, 			spin.getAsString(MutualFundConstants.LBL_MSG_TYPE));
		addDefSP.put(MutualFundConstants.LBL_MSG_FUNCTION, 		spin.getAsString(MutualFundConstants.LBL_MSG_FUNCTION));

		return ServiceExecuter.execute(addDefSP);
	}

	/**
	 * Gönderilen hesap bilgilerine göre o hesabın geçerliliğini kontrol edip ilgili hesaba ait bilgileri çeken metot.
	 * 
	 * @param 	spin Hesap bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return 	accountOutSP İlgili hesabın uygunluğunu ve sistemde kaydının olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.account.internal.AccountUtil#validateAccount(SP) Gönderilen hesap bilgilerine göre o hesabın geçerliliğini kontrol edip ilgili hesaba ait bilgileri çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_ACCOUNT)
	 */
	public static SP validateAccount(SP spin) throws KSPException {
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
		accountSP.put(MutualFundConstants.LBL_USER_TYPE,          spin.getAsString(MutualFundConstants.LBL_USER_TYPE));
		accountSP.put(MutualFundConstants.LBL_MSG_TYPE,           spin.getAsString(MutualFundConstants.LBL_MSG_TYPE));
		accountSP.put(MutualFundConstants.LBL_MSG_FUNCTION,       spin.getAsString(MutualFundConstants.LBL_MSG_FUNCTION));
		accountSP.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, 	  spin.getAsString(MutualFundConstants.LBL_SEND_OR_RECEIVE));
		accountSP.put(MutualFundConstants.LBL_ACC_NO, 			((spin.existsKey(MutualFundConstants.LBL_ACC_NO)) ? spin.getAsString(MutualFundConstants.LBL_ACC_NO) : MutualFundConstants.BLANK));
		accountSP.put(MutualFundConstants.LBL_MEMBER_ID, 		((spin.existsKey(MutualFundConstants.LBL_MEMBER_ID)) ? spin.getAsString(MutualFundConstants.LBL_MEMBER_ID) : MutualFundConstants.BLANK));
		accountSP.put(MutualFundConstants.LBL_ACC_OID, 			((spin.existsKey(MutualFundConstants.LBL_ACC_OID)) ? spin.getAsString(MutualFundConstants.LBL_ACC_OID) : MutualFundConstants.BLANK));

		return ServiceExecuter.execute(accountSP);
	}

	/**
	 * İlgili ISIN'in kapital bilgisini güncelleyen metot.
	 * 
	 * @param 	isin ISIN bilgisi.
	 * @param 	capital İlgili ISIN'e ait yeni Kapital bilgisi.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.securities.internal.SecuritiesUtil#updateIsinCapital(SP) İlgili ISIN'in kapital bilgisini güncelleyen metot(servis ismi : SECURITIES_UPDATE_ISIN_CAPITAL)
	 */
	public static void updateIsinCapital(String isin, String capital, String msgIdOid, String msgFunctionOid) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_UPDATE_ISIN_CAPITAL);
		isinSP.put(MutualFundConstants.LBL_ISIN, 	isin);
		isinSP.put(MutualFundConstants.LBL_CAPITAL, capital);
		isinSP.put(PARAM_KEY_MSG_ID_OID, 			msgIdOid);
		isinSP.put(PARAM_KEY_MSG_FUNCTION_OID, 		msgFunctionOid);
		isinSP.put(PARAM_KEY_MSG_PURPOSE, 			"Yatırım Fonu Pay Artırım/Azaltım");
		ServiceExecuter.execute(isinSP);
	}

	/**
	 * Gönderilen isin bilgisinin yatırım fonu olup olmadığının bilgisini çeken metot.
	 * 
	 * @param 	spin ISIN bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return 	isinOut Gönderilen isin bilgisinin yatırım fonu olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws 	KSPException
	 * @see 	tr.com.mkk.ksp.securities.internal.SecuritiesUtil#isIsinFonDefined(SP) Gönderilen isin bilgisinin yatırım fonu olup olmadığının bilgisini çeken metot(servis ismi :
	 *      SECURITIES_IS_ISIN_FON_DEFINED)
	 */
	public static SP isIsinFonDefined(SP spin) throws KSPException {
		SP isin = new SP();
		isin.setServiceName(MksServiceEnum.SECURITIES_IS_ISIN_FON_DEFINED);
		isin.put(MutualFundConstants.LBL_ISIN, spin.getAsString(MutualFundConstants.LBL_ISIN));

		return ServiceExecuter.execute(isin);
	}

	/**
	 * MUTUAL_FUND_GET_ISIN_SELL_TOTAL input : INV_ACC_ID_OID, ISIN_MIC_OID, ADD_DEF_CODE_OID output: SELL_TOTAL
	 * 
	 * @param 	spin ISIN bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return 	Gönderilen isin ve hesap için MFUND_BS_LIST tablosundaki satışlar toplamını içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket. eksik parametre gelmişse <b>null</b>
	 *         	döndürür.
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YF_GET_ISIN_SELL_TOTAL)
	public SP getIsinSellTotal(SP spin) throws KSPException {
		SP spOut = new SP();
		
		try {
			String isinMicOid = spin.existsKey(MutualFundConstants.LBL_ISIN_MIC_OID) ? spin.getAsString(MutualFundConstants.LBL_ISIN_MIC_OID) : "";
			String addDefCodeOid = spin.existsKey(MutualFundConstants.LBL_ADD_DEF_CODE_OID) ? spin.getAsString(MutualFundConstants.LBL_ADD_DEF_CODE_OID) : "";
			String invAccOid = spin.existsKey(MutualFundConstants.LBL_ACC_OID) ? spin.getAsString(MutualFundConstants.LBL_ACC_OID) : "";

			// INV_ACC_ID_OID, ISIN_MIC_OID, ADD_DEF_CODE_OID zorunlu alan,
			// gönderilen SP icinde olmasi lazim.
			if (isinMicOid.equals("") || addDefCodeOid.equals("") || invAccOid.equals(""))
				return null;
			else {
				String[] strOpStatList = {KSPConstants.MF_APPROVE, KSPConstants.MF_FIRST_ACCEPT, KSPConstants.MF_FIRST_REFUSE};
				
				Session session = HibernateUtil.getSession();
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select mbl from MfundBsList mbl                           ");
				queryBuilder.append(" where mbl.invAccNoOid = :accOid                          ");
				queryBuilder.append("   and mbl.addDefCodeOid = :addDefCodeOid                 ");
				queryBuilder.append("   and mbl.isinMicOid = :isinMicOid                       ");
				queryBuilder.append("   and mbl.bsFlag = :bsFlag                               "); 
				queryBuilder.append("   and mbl.opStat in (:opStatList)                        "); 
				queryBuilder.append("   and mbl.valorDate >= to_date(:valorDate, 'YYYYMMDD')   ");

				Query<MfundBsList> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_BS_FLAG, 			MutualFundConstants.S_FLAG);
				query.setParameterList(QUERY_PARAM_OP_STAT_LIST, 	Arrays.asList(strOpStatList));
				query.setParameter(QUERY_PARAM_VALOR_DATE, 			new MKKDateTime(true).toDateString());
				query.setParameter(QUERY_PARAM_ACC_OID, 			invAccOid);
				query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, 	addDefCodeOid);
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, 		isinMicOid);

				List<MfundBsList> list = query.list();
				
				BigDecimal totalSell = new BigDecimal(0);
				
				for (int i = 0; i < list.size(); i++) {
					MfundBsList mbl = list.get(i);
					// (KSP-10415...ile eklendi) ve kaydın yarattıgı blokaj
					// talimatının durumu “OK” olan
					SP spFindInst = new SP();
					spFindInst.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
					spFindInst.put(MutualFundConstants.LBL_MKK_INST_MSG_OID, mbl.getMsgIdOid());
					spFindInst.put(MutualFundConstants.LBL_MKK_INST_SEQ_NO, mbl.getMsgSeqNo().toString());
					spFindInst = ServiceExecuter.execute(spFindInst);
					/*
					 * YFSAB talimatlari icin MKK_INST_CODE_OID INST_AMOUNT - INST_REMAINDER adet olarak alinir ve toplamlari dondurulur
					 */
					SP spInstOid = MutualFundUtil.findInstCodeOidByCode(KSPConstants.YATIRIM_FONU_VIRMAN_BLOKAJ_TALIMATI);
					String yfsab = spInstOid.getAsString("MKK_INST_CODE_OID");
					
					if (spFindInst.existsKey(PARAM_KEY_INST_TABLE, 0, "INST_OID") && spFindInst.getAsString(PARAM_KEY_INST_TABLE, 0, "INST_CODE_OID").equals(yfsab)) {
						BigDecimal bdAmount = spFindInst.get(PARAM_KEY_INST_TABLE, 0, "INST_AMOUNT").toBigDecimal();
						BigDecimal bdRemainder = spFindInst.get(PARAM_KEY_INST_TABLE, 0, "INST_REMAINDER").toBigDecimal();
						totalSell = totalSell.add(bdAmount.subtract(bdRemainder));
					}
					
					HibernateUtil.evict(mbl);
				}
				
				spOut.put(MutualFundConstants.LBL_SELL_TOTAL, totalSell.toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * FON ALIM SATIM LİSTESİ'nde durum kodu "KO-Kabul Onay" veya "IP-İptal" olmayan valör tarihi güncel tarihten küçük eşit olan kayıtlar saptanarak durum kodları "IP-İptal" olarak güncellenir. Sonuc
	 * olarak guncelledigi kayit sayisini dondurur ("UPDATED_ROW_COUNT").
	 * 
	 * @param 	spin
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YF_UPDATE_OUTDATED_BS_LIST)
	public SP updateOutdatedBuySellList(SP spin) throws KSPException {
		SP spOut = new SP();
		SP spRelatedInst = null;

		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" SELECT                                                                                                                           ");
			queryBuilder.append(         CacheUtil.getGeneralParamByKeyCode("KT84_YF_HINT", "/*+INDEX (MFUNDBSLIST I_MFUND_BS_LIST_VALOROPSTAT_) */").getKeyValue() );
			queryBuilder.append("        mfundbslist.objid OBJID                                                                                                   ");
			queryBuilder.append("   FROM mfund_bs_list mfundbslist                                                                                                 ");
			queryBuilder.append("  WHERE mfundbslist.record_status = 'A'                                                                                           ");
			queryBuilder.append("    AND mfundbslist.op_stat NOT IN ('KO', 'IP')                                                                                   ");
			queryBuilder.append("    AND mfundbslist.valor_date = :valorDate                                                                                       ");
			
			Query<String> query = session.createNativeQuery(queryBuilder.toString());
			
			Date yesterday = MKKDateTimeUtil.addDays(-1).getTime();
			query.setParameter(QUERY_PARAM_VALOR_DATE, new java.sql.Date(yesterday.getTime()));
			List<String> mfundBsListObjidList = query.list();

			int count = 0;
			SP spInstOid = MutualFundUtil.findInstCodeOidByCode(KSPConstants.YATIRIM_FONU_VIRMAN_BLOKAJ_TALIMATI);
			String yfsabOid = spInstOid.getAsString(MutualFundConstants.LBL_MKK_INST_CODE_OID);
			
			for(String mfundBsListObjid : mfundBsListObjidList) {
				MfundBsList mbl = session.get(MfundBsList.class, mfundBsListObjid);
				mbl.setOpStat(KSPConstants.MF_CANCEL);
				EntityUtil.saveOrUpdateEntity(mbl);

				spRelatedInst = findInstByMsgOid(mbl.getMsgIdOid(), mbl.getMsgSeqNo());
				
				for (int j = 0; j < spRelatedInst.getSize(MutualFundConstants.LBL_INST_TABLE); j++) {
					if (spRelatedInst.getAsString(MutualFundConstants.LBL_INST_TABLE, j, MutualFundConstants.LBL_INST_CODE_OID).equals(yfsabOid))
						cancelInstruction(spRelatedInst.getAsString(MutualFundConstants.LBL_INST_TABLE, j, MutualFundConstants.LBL_INST_OID), KSPConstants.KALAN_IPTAL, mbl.getMsgIdOid());
				}
				
				count++;
			}
			session.flush();

			spOut.put(MutualFundConstants.LBL_UPDATED_ROW_COUNT, count);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * 
	 * @param 	spin
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YF_UPDATE_OUTDATED_MFUND_BS_FILE)
	public SP updateOutdatedBuySellFile(SP spin) throws KSPException {
		SP spOut = new SP();

		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("update mfund_bs_file mfbf                       ");
			queryBuilder.append("   set mfbf.op_stat = :opStat                   ");
			queryBuilder.append(" where mfbf.record_status = 'A'                 ");
			queryBuilder.append("   and mfbf.op_stat IN ('GR', 'ON', 'IK', 'IR') ");
			queryBuilder.append("   and mfbf.record_date = :recordDate           ");
			
			Query<?> updateQuery = session.createNativeQuery(queryBuilder.toString());
			
			Date yesterday = MKKDateTimeUtil.addDays(-1).getTime();
			updateQuery.setParameter(QUERY_PARAM_RECORD_DATE, 	new java.sql.Date(yesterday.getTime()));
			updateQuery.setParameter(QUERY_PARAM_OP_STAT, 		KSPConstants.MF_CANCEL);
			int updatedRecordCount = updateQuery.executeUpdate();
			
			spOut.put("UPDATED_ROW_COUNT", updatedRecordCount);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * @param 	errCode
	 * @param 	orderIndex
	 * @param 	msgOid
	 * @param 	purpose
	 * @param 	sendRef
	 * @param 	sendMember
	 * @param 	spin SP, gonderilirse SP ile notification yapar.
	 * @param 	bNewTx true  : executeInNewTx
	 * @param 	bNewTx false : execute
	 * @throws 	KSPException
	 */
	public static void makeNotification(String errCode, String orderIndex, String msgOid, String purpose, String sendRef, String sendMember, SP spin, boolean bNewTx) throws KSPException {
		if (spin == null)
			spin = new SP();
		
		spin.put(PARAM_KEY_ERROR_CODE, 			errCode);
		spin.put(PARAM_KEY_TYPE, 				KSPConstants.YATIRIM_FONU);
		spin.put(PARAM_KEY_PURPOSE, 			purpose);
		spin.put(PARAM_KEY_MESSAGE_OID, 		msgOid);
		spin.put(PARAM_KEY_SENDER_MEMBER, 		sendMember);
		spin.put(PARAM_KEY_SENDER_REFERENCE, 	sendRef);
		spin.put(PARAM_KEY_ORDER_INDEX, 		orderIndex);
		spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		
		try {
			if (bNewTx)
				ServiceExecuter.executeInNewTx(spin);
			else
				ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Bakiyeyi gonderilen parametreler sonucunda gunceller.
	 * 
	 * @param 	accOid Hesap objid
	 * @param 	subAccOid Althesap objid
	 * @param 	addDefOid Ek Tanim objid
	 * @param 	isinMicOid kiymet objid
	 * @param 	balance Bakiye
	 * @param 	instDecKey artirma/azaltma (MKK_INST_INCREASE, MKK_INST_DECREASE)
	 * @throws 	KSPException
	 */
	public static void updateBalance(String accOid, String subAccOid, String addDefOid, String isinMicOid, BigDecimal balance, String instDecKey, String instCodeOid) throws KSPException {
		SP updateBalanceSp = new SP();
		updateBalanceSp.put("MKK_INST_ACC_OID", accOid);
		updateBalanceSp.put("MKK_INST_SUB_ACC_OID", subAccOid);
		updateBalanceSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefOid);
		updateBalanceSp.put("MKK_INST_ISINS_MIC_OID", isinMicOid);
		updateBalanceSp.put("MKK_INST_BALANCE", balance);
		
		if (instCodeOid != null)
			updateBalanceSp.put("MKK_INST_CODE_OID", instCodeOid);
		
		String mbrIdOid = MutualFundUtil.getAccountByOid(accOid).getAsString("MEMBER_ID_OID");
		updateBalanceSp.put("MKK_INST_MBR_ID_OID", mbrIdOid);

		if (!instDecKey.equals(""))
			updateBalanceSp.put(instDecKey, true);

		updateBalanceSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);
		SP spOut = ServiceExecuter.execute(updateBalanceSp);

		// Add multiple BalanceLog
		SP multipleBalanceLogSP = new SP();
		multipleBalanceLogSP.setServiceName(MksServiceEnum.INST_ADD_MULTIPLE_BALANCE_LOG);
		multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, 0, KSPConstants.BALANCE_LOG_SP_KEY, spOut.get(KSPConstants.BALANCE_LOG_SP_KEY));
		ServiceExecuter.execute(multipleBalanceLogSP);
	}

	/**
	 * Gelen parametrenin sayisal deger olup olmadigini kontrol eder.
	 * 
	 * @param 	str
	 * @return
	 */
	public static boolean isNumeric(String str) {
		try {
			Long.parseLong(str);
			if (str.length() > KSPConstants.MAX_ORDER_NO_LENGTH)
				return false;
		}
		catch (NumberFormatException err) {
			return false;
		}
		
		return true;
	}

	/**
	 * 
	 * @param 	instOid
	 * @param 	amount
	 * @return
	 * @throws	KSPException
	 */
	public static String createTransaction(String instOid, BigDecimal amount) throws KSPException {
		SP transSp = new SP();
		transSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_TRANSACTION);
		transSp.put("AMOUNT", amount);
		transSp.put("INST_OID", instOid);

		return ServiceExecuter.execute(transSp).getAsString("MKK_TRANS_OID");
	}


	/**
	 * SERVICE_YF_ACCOUNT_HAS_MF_INSTRUCTION
	 *  
	 * @param 	spin
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_YF_ACCOUNT_HAS_MF_INSTRUCTION)
	public SP accountHasMFInstruction(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		boolean exist = false;
		try {
			session = HibernateUtil.getSession();
			Query<MfundBsList> query = session.createQuery("select mbl from MfundBsList mbl where mbl.invAccNoOid = :accountOid and rownum = 1 ");
			query.setParameter("accountOid", spin.getAsString("ACCOUNT_OID"));
			List<MfundBsList> list = query.list();
			
			exist = !list.isEmpty();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		spOut.put(PARAM_KEY_EXIST, exist);
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>MUTUALFUND_HAS_NONCOMPLETED_BATCH_OPERATION <br>
	 * <b>Amac:       </b>parametre ile gelen hesaba ait GR durumunda Batch islemi olup olmadigini doner <br>
	 * <b>Spect:      </b>TH60 <br>
	 * <b>Input:      </b>
	 * <li>MBR_ID
	 * <li>MBR_ACC_NO
	 * <li>OP_STAT<br>
	 * <b>Output:     </b>
	 * <ul>
	 * <li>EXIST (true | false)
	 * </ul>
	 * 
	 * @param 	spBag girdi parametrelerini tutan SP nesnesi
	 * @return 	spBag cikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MUTUALFUND_HAS_NONCOMPLETED_BATCH_OPERATION)
	public SP accountHasBatchOperation(SP spin) throws KSPException {
		SP spOut = new SP();
		
		try {
			String mbrId = spin.getAsString("MBR_ID");
			String mbrAccNo = spin.getAsString("MBR_ACC_NO");
			String statusCode = spin.getAsString("STATUS_CODE");
			
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("select mbb from MfundBsBatch mbb    ");
			queryBuilder.append(" where mbb.mbrId = :mbrId           ");
			queryBuilder.append("   and mbb.invAccNo = :mbrAccNo     ");
			queryBuilder.append("   and mbb.statusCode = :statusCode ");
			queryBuilder.append("   and rownum = 1                   ");
			Query<MfundBsBatch> query = session.createQuery(queryBuilder.toString());
			
			query.setParameter("mbrId", mbrId);
			query.setParameter("mbrAccNo", mbrAccNo);
			query.setParameter("statusCode", statusCode);
			
			spOut.put(PARAM_KEY_EXIST, !query.list().isEmpty());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * 
	 * @param 	isinMicOid
	 * @return
	 * @throws 	KSPException
	 */
	public static SP getDefinedIsinMicByOid(String isinMicOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			temp.put("ISIN_MIC_OID", isinMicOid);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * 
	 * @param 	isinMicOid
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	public static SP isExistMfundCptIncreasesEntryByIsinMicOid(String isinMicOid) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		boolean exist = false;
		try {
			session = HibernateUtil.getSession();
			Query<MfundCptIncreases> query = session.createQuery("select mci from MfundCptIncreases mci where mci.isinMicOid = :isinMicOid and mci.opStat = 'GR' ");
			query.setParameter("isinMicOid", isinMicOid);
			List<MfundCptIncreases> list = query.list();
			
			exist = !list.isEmpty();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		spOut.put(PARAM_KEY_EXIST, exist);
		
		return spOut;
	}

	/**
	 * kullanıcı kodu bilgisini dönen servisi çağırır
	 * 
	 * @param 	userCode Kullanıcı kodu bilgisi.
	 * @return 	SP
	 * @throws 	KSPException
	 */
	public static SP call_ACCESS_CONTROL_GET_DEFINED_USER(String userCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		spIn.put(MutualFundConstants.LBL_USER_CODE, userCode);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * CSV icindeki emir sayısını MESSAGES tablosuna bildiren metot MESSAGE_OID, ORDER_COUNT MESSAGES tablosundaki ORDER_COUNT sahasına kayıt atar
	 * 
	 * @param 	msgIdOid
	 * @param 	Count
	 * @return
	 * @throws 	KSPException
	 */
	public static void call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(String sMsgIdOid, String sOrderCOunt) throws KSPException {
		SP spIn = new SP();
		try {
			spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT);
			spIn.put(PARAM_KEY_MESSAGE_OID, sMsgIdOid);
			spIn.put("ORDER_COUNT", sOrderCOunt);
			ServiceExecuter.execute(spIn);
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
	}



	/**
	 * Bildirim yapılan servisi çağıran metot
	 * 
	 * @param 	spin
	 * @param 	orderIndex
	 * @param 	errorCode
	 * @param 	errorDescription
	 */
	public static void call_NOTIFICATION_MAKE_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDescription)
			throws KSPException {
		SP spNotification = new SP();
		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put(PARAM_KEY_ORDER_INDEX, orderIndex);
		
		if (!spin.existsAndNotBlank(PARAM_KEY_ORDER_NO))
			spNotification.put(PARAM_KEY_ORDER_NO, orderIndex);
		
		spNotification.put(PARAM_KEY_ERROR_CODE, errorCode);
		spNotification.put(PARAM_KEY_ERROR_DETAILS, errorDescription);
		
		ServiceExecuter.executeInNewTx(spNotification);
	}

	/**
	 * Bildirim yapılan servisi aynı tx içinde çağıran metot
	 * 
	 * @param 	spin
	 * @param 	orderIndex
	 * @param 	errorCode
	 * @param 	errorDescription
	 */
	public static void makeNotification(SP spin, String orderIndex, String errorCode, String errorDescription) throws KSPException {
		SP spNotification = new SP();
		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put(PARAM_KEY_ORDER_INDEX, 	orderIndex);
		spNotification.put(PARAM_KEY_ERROR_CODE,    errorCode);
		spNotification.put(PARAM_KEY_ERROR_DETAILS,	errorDescription);
		ServiceExecuter.execute(spNotification);
	}

	/**
	 * @param 	insCode
	 * @return
	 * @throws 	KSPException
	 */
	public static SP call_MKK_INST_FIND_INST_CODE(String insCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		spIn.put(PARAM_KEY_MKK_INST_CODE, insCode);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * @param 	subAccCode
	 * @return
	 * @throws 	KSPException
	 */
	public static SP call_GET_SUBACCOUNT_FROM_CODE(String subAccCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		spIn.put("subAccCode", subAccCode);
		return ServiceExecuter.execute(spIn);
	}


	/**
	 * 
	 * @param 	isin
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	public static IsinsMic getDefinedIsinMicByIsinOnly(String isin) throws KSPException {
		IsinsMic isinMic = null;

		try {
			Session session = HibernateUtil.getSession();
			Query<IsinsMic> query = session.createQuery("select isinmic from IsinsMic as isinmic where isinmic.isin.isin =:isin");
			query.setParameter("isin", isin);
			List<IsinsMic> isinsMicList = query.list();
			
			if (!isinsMicList.isEmpty())
				isinMic = isinsMicList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return isinMic;
	}

	/**
	 * 
	 * @param 	isinMicOid
	 * @param 	daysForNotif
	 * @param 	mbrIdOid
	 * @param 	latestNotTime
	 * @param 	msgOid
	 * @param 	opStat
	 * @param 	mfundParam
	 * @throws 	KSPException
	 */
	public static final void create(String isinMicOid, BigDecimal daysForNotif, String mbrIdOid, String latestNotTime, String msgOid, String opStat, @Valid MfundMbrParams mfundParam) throws KSPException {
		try {
			MfundMbrParamEntry mfundMbrPrmEntry = new MfundMbrParamEntry();
			mfundMbrPrmEntry.setIsinMicOid(isinMicOid);
			mfundMbrPrmEntry.setMbrIdOid(mbrIdOid);
			mfundMbrPrmEntry.setDaysForNotification(daysForNotif);
			mfundMbrPrmEntry.setLatestNotTime(latestNotTime);
			mfundMbrPrmEntry.setOpStat(opStat);
			mfundMbrPrmEntry.setOpType(MutualFundConstants.OP_TYPE_AKTIF);
			mfundMbrPrmEntry.setMsgIdOid(msgOid);
			mfundMbrPrmEntry.setMfundParam(mfundParam);
			EntityUtil.saveOrUpdateEntity(mfundMbrPrmEntry);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param 	spin
	 * @param 	messageOid
	 * @param 	errorCode
	 * @param 	errorDesc
	 * @throws 	KSPException
	 */
	public static void notifTVS(SP spin, String messageOid, String errorCode, String errorDesc) throws KSPException {
		try {
			spin.put(PARAM_KEY_MESSAGE_OID, messageOid);
			MutualFundUtil.makeNotification(spin, "0", errorCode, errorDesc);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param 	spin
	 * @param 	messageOid
	 * @param 	errorCode
	 * @param 	errorDesc
	 * @throws 	KSPException
	 */
	public static void notifTVSYF50(SP spin, String messageOid, String errorCode, String errorDesc) throws KSPException {
		SP spService = new SP();
		try {
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			spService.put(PARAM_KEY_MESSAGE_OID, messageOid);
			ServiceExecuter.execute(spService);
			MutualFundUtil.makeNotification(spin, "0", errorCode, errorDesc);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param 	memberOid
	 * @param 	isinMicOid
	 * @param 	addDefCodeOid
	 * @return
	 * @throws 	KSPException
	 */
	public static BigDecimal getPoolBalance(String memberOid, String isinMicOid, String addDefCodeOid) throws KSPException {

		BigDecimal issuerMemberAccountBalance = new BigDecimal(0);
		try {
			SP issuerMemberAccountSP = new SP();
			issuerMemberAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
			issuerMemberAccountSP.put("MEMBER_OID", memberOid);
			issuerMemberAccountSP.put("ACC_CLASS", KSPConstants.IHRACCI_STLBLR_PYLR_HSB);
			SP issuerMemberAccountSPOut = ServiceExecuter.execute(issuerMemberAccountSP);
			
			if (issuerMemberAccountSPOut.isEmpty())
				throw new KSPException(ErrorConstants.YF83_errorCode, "");
			
			issuerMemberAccountSP.putAll(issuerMemberAccountSPOut);
			SP issuerMemberBalanceSP = new SP();
			issuerMemberBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			issuerMemberBalanceSP.put("ACCOUNT_OID", issuerMemberAccountSP.getAsString("ACC_OID"));
			issuerMemberBalanceSP.put("SUBACCOUNT_OID", getSubAccountFromCode(KSPConstants.SERBEST).getAsString("subAccOid"));
			issuerMemberBalanceSP.put("ADD_DEF_CODE_OID", addDefCodeOid);
			issuerMemberBalanceSP.put("ISIN_MIC_OID", isinMicOid);

			issuerMemberBalanceSP.put("GET_ALL_BALANCES", "");
			SP issuerMemberBalanceSPOut = ServiceExecuter.execute(issuerMemberBalanceSP);
			
			if (issuerMemberBalanceSPOut.get("BALANCE_COUNT").toInteger() == 0)
				throw new KSPException(ErrorConstants.YF84_errorCode, "");
			
			issuerMemberBalanceSP.putAll(issuerMemberBalanceSPOut);
			
			for (int j = 0; j < issuerMemberBalanceSP.getSize(PARAM_KEY_BALANCE); j++) {
				issuerMemberAccountBalance = issuerMemberAccountBalance.add(new BigDecimal(issuerMemberBalanceSP.getAsString(PARAM_KEY_BALANCE, j, PARAM_KEY_BALANCE)));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return issuerMemberAccountBalance;
	}
	
	public static boolean isMfundMbrParamEntryListNotEmpty(String isinMicOid, String mbrIdOid, String opStatValue) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mf ");
			queryBuilder.append("  from MfundMbrParamEntry mf ");
			queryBuilder.append(" where mf.isinMicOid=:isinMicOid ");
			queryBuilder.append("   and mf.mbrIdOid=:mbrIdOid ");
			queryBuilder.append("   and mf.opStat=:opStat ");
			queryBuilder.append("   and mf.opType=:opType ");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter(QUERY_PARAM_OP_STAT, opStatValue);
			query.setParameter(QUERY_PARAM_OP_TYPE, MutualFundConstants.OP_TYPE_AKTIF);
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
	
	public static boolean isMfundMbrParamsListNotEmpty(String isinMicOid, String mbrIdOid, String opStatValue) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mp ");
			queryBuilder.append("  from MfundMbrParams mp ");
			queryBuilder.append(" where mp.isinMicOid=:isinMicOid ");
			queryBuilder.append("   and mp.mbrIdOid=:mbrIdOid ");
			queryBuilder.append("   and mp.opStat=:opStat  ");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter(QUERY_PARAM_OP_STAT, opStatValue);
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

}