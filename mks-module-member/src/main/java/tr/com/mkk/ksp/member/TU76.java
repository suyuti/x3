package tr.com.mkk.ksp.member;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_BANN_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE_OID;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MemberTransferParam;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * YTL Havuz Hesabina Aktarim. 
 * 
 * Her gün sonunda periyodik işlem olarak çalışır.
 * 
 */
@Component(name = MksComponent.Member)
public class TU76 implements KSPConstants, ErrorConstants {
	/**
	 * <b>Servis adi: </b>ACCOUNT_TRANSFER_YTL_POOL_ACC <br>
	 * <b>Amac: </b>YTL Havuz Hesabina Aktarim. <br>
	 * <b>Spect: </b>TU76 <br>
	 * <b>Input: </b> - (Periyodik islem) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TRANSFER_YTL_POOL_ACC)
	public SP transfer(SP spin) throws KSPException {
		SP spOut = null;
		try {
			String messageOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			spOut = processTransfer(messageOid);
			spin.put(KSPConstants.JOB_QUERY_SIZE, spOut.getIntOrZero(KSPConstants.JOB_QUERY_SIZE));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * İşlemi gerçekleştiren method
	 * 
	 * @param messageOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static SP processTransfer(String messageOid) throws KSPException {
		SP spOut = new SP();
		int leakBalanceSize = 0;
		long cntAcc = 0;
		long cntMbr = 0;
		StringBuilder retStr = new StringBuilder();
		int orderSum = 0;
		/**
		 * Virgulden sonraki ucuncu hanesi "> 0" olan, o gune ait bakiyeler ve hesaplari donduren servis cagrilir.
		 */
		try {
			Session session = HibernateUtil.getSession();
			
			Query<MemberTransferParam> query = session.createQuery("select m from MemberTransferParam m ");
			List<MemberTransferParam>  list = query.list();

			for (MemberTransferParam mtp : list) {

				String mbrIdOid = mtp.getMbrIdOid();
				String secClassCodeOid = mtp.getSecClassCodeOid();
				int addDefCodeParam = mtp.getAddDefCodeParam();

				SP mbrSp = new SP();
				mbrSp.put(PARAM_KEY_OID, mbrIdOid);
				mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				mbrSp = ServiceExecuter.execute(mbrSp);

				String mbrId = mbrSp.getAsString(PARAM_KEY_MBR_ID);

				SubAccount subAccount = new SubAccountModel().findBySubAccCode(SERBEST);
				String subAccOid = subAccount.getObjid();
				String csdAccOid = getAccountOid(mbrId, KSPConstants.HESAP_AKYTLHES);
				
				SP spLeakBalances = new SP();
				spLeakBalances.setServiceName(MksServiceEnum.INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE_BY_YTL);
				spLeakBalances.put(PARAM_KEY_SUB_ACC_CODE_OID  , subAccOid);
				spLeakBalances.put(PARAM_KEY_MBR_ID_OID        , mbrIdOid);
				spLeakBalances.put(PARAM_KEY_CSD_ACC_ID_OID    , csdAccOid);
				spLeakBalances.put(PARAM_KEY_SEC_CLASS_CODE_OID, secClassCodeOid == null ? "" : secClassCodeOid);
				spLeakBalances.put(PARAM_KEY_ADD_DEF_CODE_PARAM, addDefCodeParam == 1 ? KSPConstants.AKTIF : "");
				spLeakBalances = ServiceExecuter.execute(spLeakBalances);
				leakBalanceSize = spLeakBalances.getSize(PARAM_KEY_BALANCE);

				if (leakBalanceSize > 0)
					MkkLogger.log(MkkLevel.INFO, mbrId + " uyesinde aktarilacak : " + leakBalanceSize + " kusurat bulundu.");
				else
					MkkLogger.log(MkkLevel.INFO, mbrId + " uyesinde aktarilacak kusurat yok");

				for (int i = 0; i < leakBalanceSize; i++) {
					orderSum++;
					cntAcc++;
					if (!checkAccBannedStat(spLeakBalances.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_CSD_ACC_ID_OID)))
						continue;

					SP spTransferEachAcc = new SP();
					spTransferEachAcc.put(PARAM_KEY_MBR_ID          , mbrId);
					spTransferEachAcc.put(PARAM_KEY_MBR_OID         , spLeakBalances.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_MBR_OID));
					spTransferEachAcc.put(PARAM_KEY_CSD_ACC_ID_OID  , spLeakBalances.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_CSD_ACC_ID_OID));
					spTransferEachAcc.put(PARAM_KEY_ISIN_MIC_OID    , spLeakBalances.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN_MIC_OID));
					spTransferEachAcc.put(PARAM_KEY_ADD_DEF_CODE_OID, spLeakBalances.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE_OID));
					spTransferEachAcc.put(PARAM_KEY_BALANCE         , spLeakBalances.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_BALANCE));
					spTransferEachAcc.put(PARAM_KEY_SUB_ACC_CODE_OID, subAccOid);
					spTransferEachAcc.put(PARAM_KEY_MESSAGE_OID     , messageOid);
					spTransferEachAcc.setServiceName(MksServiceEnum.ACCOUNT_TRANSFER_YTL_POOL_EACH_ACC);
					try {
						ServiceExecuter.executeInNewTx(spTransferEachAcc);
					}
					catch (KSPException e) {
						retStr.append(e.getCode() + ":" + e.getMessage() + "\n");
						MkkLogger.log(MkkLevel.WARN, retStr, e);
					}
				}
				
				if (leakBalanceSize > 0) {
					if (cntMbr > 0)
						retStr.append(", " + mbrId + "(" + cntAcc + ")");
					else
						retStr.append(mbrId + "(" + cntAcc + ")");
					
					cntMbr++;
				}
				
				cntAcc = 0;
			}
			
			if (cntMbr > 0) {
				if (cntMbr == 1)
					retStr.append(" üyesi için gerçekleştirildi.");
				else
					retStr.append(" üyeleri için gerçekleştirildi.");
			}
			else
				retStr.append("Aktarım yapılacak küsürat bakiyesi yoktur.");
			
			MkkLogger.log(MkkLevel.INFO, retStr);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spOut.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		
		spOut.put(PARAM_KEY_RUN_DESC, retStr.toString());
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_TRANSFER_YTL_POOL_EACH_ACC <br>
	 * <b>Amac: </b>YTL Havuz Hesabina Aktarim. (Her bir hesap icin) <br>
	 * <b>Spect: </b>TU76 <br>
	 * <b>Input: </b>MBR_ACC_NO, MBR_ID, MBR_OID, SUB_ACC_NO, MESSAGE_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TRANSFER_YTL_POOL_EACH_ACC)
	public SP transferEachAccountBalance(SP spin) throws KSPException {
		String sdrAccOid     = spin.getAsString(PARAM_KEY_CSD_ACC_ID_OID);
		String mbrCode       = spin.getAsString(PARAM_KEY_MBR_ID);
		String mbrOid        = spin.getAsString(PARAM_KEY_MBR_OID);
		String messageOid    = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		String isinMicOid    = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
		String addDefCodeOid = spin.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);
		String balance       = spin.getAsString(PARAM_KEY_BALANCE);
		String subAccOid     = spin.getAsString(PARAM_KEY_SUB_ACC_CODE_OID);
		SP spOut = new SP();
		try {
			int index = balance.indexOf(".");
			// virgulden sonraki 3. digit
			BigDecimal amount = new BigDecimal("0.00" + balance.substring(index + 3, index + 4));
			if (amount.compareTo(new BigDecimal(0)) > 0) {
				String rcvAccOid = getAccountOid(mbrCode, KSPConstants.HESAP_AKYTLHES);

				MemberUtil.createInstruction(
						new MKKDateTime(true).toDateString(), // valor date
						mbrOid, // gonderen uye
						mbrOid, // alan uye
						sdrAccOid, // gonderen hesap
						rcvAccOid, // alan hesap
						subAccOid, // gonderen althesap
						subAccOid, // alan alt hesap
						isinMicOid, // isin_mic_oid
						addDefCodeOid, // ADD_DEF_CODE_OID
						amount, // AMOUNT
						YTL_HAVUZ_HESABINA_AKTARIM, // Talimat kodu
						messageOid,
						"1");
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return spOut;
	}

	/**
	 * İlgili hesabın yasaklı olup olmadığını döner
	 * 
	 * @param csdAccIdOid
	 * @return
	 * @throws KSPException
	 */
	private static boolean checkAccBannedStat(String csdAccIdOid) throws KSPException {
		SP spTransferEachAcc = new SP();
		spTransferEachAcc.put(PARAM_KEY_OID, csdAccIdOid);
		spTransferEachAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);

		SP account = ServiceExecuter.execute(spTransferEachAcc);

		return (account.getAsString(PARAM_KEY_ACC_OP_STAT).equals(HESAP_ISLEM_DURUM_NORMAL) && account.getAsString(PARAM_KEY_ACC_BANN_STAT).equals(PASIF));
	}
	
	/**
	 * Üye kodu, hesap numarası aracılığıyla hesabı bulur.
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @param accNo hesap numarası
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	private static String getAccountOid(String mbrId, String accNo) throws KSPException {
		try {
			SP accountSP = new SP();
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountSP.put(PARAM_KEY_MEMBER_ID, mbrId);
			accountSP.put(PARAM_KEY_ACC_NO   , accNo);

			return ServiceExecuter.execute(accountSP).getAsStringNotFound(PARAM_KEY_ACC_OID);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
}