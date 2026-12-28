package tr.com.mkk.ksp.account;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTMENT_FUND_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_PORTFOLIO_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_PORTFOLIO_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRUST_COMPANY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.CHMbrCodeUpdate;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
/**
 * Yatırımcı hesap güncelleme işlemleri yapılır.
 * 
 * @author tyildirim
 */
@Component(name = MksComponent.Account)
public class TH128 implements KSPConstants, ErrorConstants {

	/**
	 * <b>Servis adi: </b>NEW_CH_MBR_CODE_UPDATE <br>
	 * <b>Amac: </b>Üyelere ait takas üye kodunu günceller.. <br>
	 * <b>Spec: </b>TH128 (https://confluence.mkk.com.tr/pages/viewpage.action?pageId=12977911) <br>
	 * <b>Input: </b>MEMBER_ID , ACC_NO ,INVESTMENT_FUND_MEMBER_CODE,TRUST_COMPANY_MEMBER_CODE) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.NEW_CH_MBR_CODE_UPDATES)
	public SP processNew(SP spBag) throws KSPException {
		String seqNo = "";
		String msgOID = "";
		String purpose = "";
		String sendRef = "";
		String sendMember = "";
		SP outSP = new SP();

		try {
			Session session = HibernateUtil.getSession();

			String mbrId                  = spBag.get(PARAM_KEY_MEMBER_ID).toString();
			String accNo                  = spBag.get(PARAM_KEY_ACC_NO).toString();
			Account acc                   = AccountUtil.getAccount(mbrId, accNo, true);
			String invsmntFundMemberCode  = spBag.existsKey(PARAM_KEY_INVESTMENT_FUND_MEMBER_CODE) ? spBag.get(PARAM_KEY_INVESTMENT_FUND_MEMBER_CODE).toString() : "";
			String trustCompanyMemberCode = spBag.existsKey(PARAM_KEY_TRUST_COMPANY_MEMBER_CODE) ? spBag.get(PARAM_KEY_TRUST_COMPANY_MEMBER_CODE).toString() : "";
			String newPortfolioCode       = invsmntFundMemberCode.equals("") ? trustCompanyMemberCode : invsmntFundMemberCode;
			String userCode               = spBag.get(PARAM_KEY_SENDER).toString();
			
			msgOID     = spBag.getAsString(PARAM_KEY_MESSAGE_OID);
			sendRef    = spBag.getAsString(PARAM_KEY_SENDER_REFERENCE);
			sendMember = spBag.getAsString(PARAM_KEY_SENDER_MEMBER);
			purpose    = spBag.getAsString(PARAM_KEY_PURPOSE);
			seqNo      = spBag.existsKey(PARAM_KEY_ORDER_INDEX) ? spBag.get(PARAM_KEY_ORDER_INDEX).toString() : "";

			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, KSPConstants.MKK_CODE, KSPConstants.HESAP, purpose);
			
			if (authBag.isEmpty()) 
				throw new KSPException(MY04_errorCode, "Kullanıcının hesap güncelleme yetkisi olmalıdır.");
			
			String userType = AccountUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(userCode);

			SP valBag = new SP();
			valBag.put(PARAM_KEY_MEMBER_ID,       mbrId);
			valBag.put(PARAM_KEY_ACC_NO,          accNo);
			valBag.put(PARAM_KEY_USER_TYPE,       userType);
			valBag.put(PARAM_KEY_MSG_TYPE,        KSPConstants.HESAP);
			valBag.put(PARAM_KEY_MSG_FUNCTION,    AccountConstants.PURPOSE_NEW_CH_MBR_CODE_UPDATE);
			valBag.put(PARAM_KEY_SEND_OR_RECEIVE, SENDER);
			
			AccountUtil.validateAccount(valBag);

			if (acc == null) 
				throw new KSPException(Y001_errorCode, "Yatırımcı hesap numarası üyeye bağlı hesaplar arasında tanımlı olmalıdır");

			String accClass = acc.getAccountClass().getAccClass();

			if (!invsmntFundMemberCode.equals("")) { // yatırım fonu takas üye kodu

				if (!(accClass.equals(YTRMC_FONU_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)))
					throw new KSPException(Y120_errorCode, "Yatırım fonu takas üye kodu bildirildiyse hesap sınıfı 3 veya 8 olmalıdır.");

				if (accClass.equals(YTRMC_FONU_SKLM_HSB) && AccountUtil.getMbrAccByClassAndCode("", YTRMC_FONU_SKLM_HSB, invsmntFundMemberCode) != null)
					throw new KSPException(Y112_errorCode,  "Hesap sınıfı 3 için sistemde bulunan hesaplar arasında aynı yatırım fonu takas üye koduna sahip YTRMC_FONU_SKLM_HSB(3) hesap olmamalıdır.");
			}

			if (!trustCompanyMemberCode.equals("")) { // yatırım ortaklığı takas üye kodu
				
				if (!(accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accClass.equals(YTRM_ORTK_SKLM_HSB)))
					throw new KSPException(Y121_errorCode, "Yatırım Ortaklığı Takas Üye Kodu bildirildiyse Hesap sınıfı 10 veya 11 olmalıdır.");

				if (accClass.equals(YTRM_ORTK_SKLM_HSB) && AccountUtil.getMbrAccByClassAndCode("", YTRM_ORTK_SKLM_HSB, trustCompanyMemberCode) != null)
					throw new KSPException(Y114_errorCode, "Hesap sınıfı 3 için sistemde bulunan hesaplar arasında aynı yatırım fonu takas üye koduna sahip YTRMC_FONU_SKLM_HSB(3) hesap olmamalıdır.");
			}

			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append(" select mcu                                                             ");
			sqlStr.append("   from CHMbrCodeUpdate mcu, Member mem, AccsInMbr aim, AccountClass ac ");
			sqlStr.append("  where mcu.mbrIdOid    = mem.objid                                     ");
			sqlStr.append("    and mcu.csdAccIdOid = aim.account.objid                             ");
			sqlStr.append("    and mcu.accClassOid = ac.objid                                      ");
			sqlStr.append("    and mem.mbrId 	   = :mbrId                                        ");
			sqlStr.append("    and aim.mbrAccNo    = :accNo                                        ");
			sqlStr.append("    and ac.accClass 	   = :accClass                                     ");
			sqlStr.append("    and mcu.opStat	   = :opStat                                       ");
			
			Query<CHMbrCodeUpdate> query = session.createQuery(sqlStr.toString());
			query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			query.setParameter(QUERY_PARAM_ACC_NO, accNo);
			query.setParameter(QUERY_PARAM_ACC_CLASS, accClass);
			query.setParameter(QUERY_PARAM_OP_STAT, AccountConstants.OP_STAT_GR);

			if (!query.list().isEmpty()) 
				throw new KSPException(Y324_errorCode, "Aynı Üye Kodu ve Hesap Numarasına ait GR-Giriş durumunda kayıt olmamalıdır.");
			
			SP mbrSP = new SP();
			mbrSP.put(PARAM_KEY_MEMBER_ID, mbrId);
			mbrSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSP = ServiceExecuter.execute(mbrSP);

			CHMbrCodeUpdate mcu = new CHMbrCodeUpdate();
			mcu.setMbrIdOid(mbrSP.getAsString(PARAM_KEY_MBR_OID));
			mcu.setCsdAccIdOid(acc.getObjid());
			mcu.setAccClassOid(acc.getAccountClass().getObjid());
			mcu.setNewChMbrCode(newPortfolioCode);
			mcu.setOpStat(AccountConstants.OP_STAT_GR);
			mcu.setEntranceDate(new MKKDateTime().getDateTime());
			mcu.setEntryMsgIdOid(msgOID);
			mcu.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(mcu);
			session.flush();

			// onay yetkisi varsa, otomatik onay gerekli parametreler
			// hazırlanıyor
			String oldPortfolioCode = AccountUtil.getAccsInMbr(mbrId, accNo).getChMbrCode();

			outSP.put(PARAM_KEY_OBJID, mcu.getObjid());
			outSP.put(PARAM_KEY_ACC_CLASS, accClass);
			outSP.put(PARAM_KEY_OLD_PORTFOLIO_CODE, oldPortfolioCode);
			outSP.put(PARAM_KEY_NEW_PORTFOLIO_CODE, newPortfolioCode);
			outSP.put(PARAM_KEY_SENDER, userCode);

		}
		catch (KSPException e) {
			if (spBag.existsKey(PARAM_KEY_FROM_CSV)) {
				String csvRow = spBag.getAsString(PARAM_KEY_CSV_ROW);
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);
				AccountUtil.makeNotification(e.getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spBag, true);
			}

			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}

}// end class