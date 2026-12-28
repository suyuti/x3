package tr.com.mkk.ksp.account;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SubAccountModel;

/**
 * Alt hesap türü tanımlar, günceller veya iptal eder.
 * 
 * @author fseyhan
 */

@Component(name = MksComponent.Account)
public class TH70 implements KSPConstants, ErrorConstants {
	/**
	 * Alt hesap tanımlama geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void openSubAccValidator(SP spin) throws KSPException {
	}

	/**
	 * Alt hesap güncelleme geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void updateSubAccValidator(SP spin) throws KSPException {
	}

	/**
	 * Alt hesap silme geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void deleteSubAccValidator(SP spin) throws KSPException {
	}

	/**
	 * Alt hesap tanımlar.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_OPEN_SUB_ACC, validatorMethod = "openSubAccValidator")
	public SP openSubAcc(SP spIn) throws KSPException {
		Session session = null;
		String msgOid = spIn.getAsString("MESSAGE_OID");
		String purpose = AccountConstants.PURPOSE_NOTIFY_SUB_ACCOUNT_DEFINITION;
		String sendRef = spIn.getAsString("SENDER_REFERENCE");
		String sendMember = spIn.getAsString("SENDER_MEMBER");
		try {
			session = HibernateUtil.getSession();

			String subAccCode = spIn.get("SubAccCode").toString();
			String subAccDesc = spIn.get("SubAccCodeDesc").toString();

			if (subAccCode.equals("") || subAccDesc.equals("")) {
				throw new KSPException(TM43_errorCode, "Alt hesap kodu veya açıklaması boş olmamalıdır!");
			}
			if (new SubAccountModel().findBySubAccCode(subAccCode) != null) {
				throw new KSPException(TM43_errorCode, "Alt hesap kodu tanımlı olmamalıdır!");
			}
			if (null != new SubAccountModel().findBySubAccDesc(subAccDesc)) {
				throw new KSPException(TM45_errorCode, "Alt hesap kodu açıklaması tanımlı olmamalıdır!");
			}

			SubAccount subAcc = new SubAccount();
			subAcc.setSubAccCode(subAccCode);
			subAcc.setSubAccDesc(subAccDesc);
			subAcc.setDistressPriority(Integer.valueOf(0));
			subAcc.setRecordStatus(STATUS_ACTIVE);
			session.save(subAcc);

			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spIn.put("ERROR_CODE", _0000_errorCode);
			spIn.put("PURPOSE", AccountConstants.PURPOSE_INSERT_SUB_ACC);
			spIn.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			spIn.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
			spIn.put("TYPE", KSPConstants.HESAP);
			ServiceExecuter.execute(spIn);

			spIn.put("ALT_HESAP", subAccCode);
			spIn.put("ACIKLAMA", subAccDesc);
			AccountUtil.makeNotification(_0000_errorCode, "1", msgOid, purpose, sendRef, sendMember, spIn, false);
			session.flush();
			session.evict(subAcc);
			CacheUtil.refreshCacheObject(SubAccount.class, subAcc.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	/**
	 * Tanımalanan alt hesap bilgilerini günceller.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_SUB_ACC, validatorMethod = "updateSubAccValidator")
	public SP updateSubAcc(SP spIn) throws KSPException {
		Session session = null;
		SP spSubAcc = new SP();
		String msgOid = spIn.getAsString("MESSAGE_OID");
		String purpose = AccountConstants.PURPOSE_NOTIFY_SUB_ACCOUNT_UPDATE;
		String sendRef = spIn.getAsString("SENDER_REFERENCE");
		String sendMember = spIn.getAsString("SENDER_MEMBER");
		try {
			session = HibernateUtil.getSession();

			String subAccCode = spIn.get("SubAccCode").toString();
			String subAccDesc = spIn.get("SubAccCodeDesc").toString();

			if (subAccCode.equals("") || subAccDesc.equals("")) {
				throw new KSPException(TM43_errorCode, "Alt hesap kodu veya açıklaması boş olmamalıdır!");
			}

			if (new SubAccountModel().findBySubAccCode(subAccCode) == null) {
				throw new KSPException(TM44_errorCode, "Alt hesap kodu tanımlı olmalıdır!");
			}

			if (null != new SubAccountModel().findBySubAccDesc(subAccDesc)) {
				throw new KSPException(TM45_errorCode, "Alt hesap kodu açıklaması tanımlı olmamalıdır!");
			}

			spSubAcc.put("subAccCode", subAccCode);

			spSubAcc.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);

			SubAccount subAcc = new SubAccountModel().findBySubAccCode(subAccCode);
			subAcc.setObjid(ServiceExecuter.execute(spSubAcc).get("subAccOid").toString());
			subAcc.setSubAccCode(subAccCode);
			subAcc.setSubAccDesc(subAccDesc);
			session.update(subAcc);

			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spIn.put("ERROR_CODE", _0000_errorCode);
			spIn.put("PURPOSE", AccountConstants.PURPOSE_UPDATE_SUB_ACC);
			spIn.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			spIn.put("MESSAGE_OID", msgOid);
			spIn.put("TYPE", KSPConstants.HESAP);
			ServiceExecuter.execute(spIn);

			spIn.remove("MSG_FUNCTION_OID");
			spIn.put("ALT_HESAP", subAccCode);
			spIn.put("ACIKLAMA", subAccDesc);
			AccountUtil.makeNotification(_0000_errorCode, "1", msgOid, purpose, sendRef, sendMember, spIn, false);
			session.flush();
			session.evict(subAcc);
			CacheUtil.refreshCacheObject(SubAccount.class, subAcc.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	/**
	 * Tanımalanan alt hesap bilgilerini siler.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_DELETE_SUB_ACC, validatorMethod = "deleteSubAccValidator")
	public SP deleteSubAcc(SP spIn) throws KSPException {
		Session session = null;
		String msgOid = spIn.getAsString("MESSAGE_OID");
		String purpose = AccountConstants.PURPOSE_NOTIFY_SUB_ACCOUNT_CANCELLATION;
		String sendRef = spIn.getAsString("SENDER_REFERENCE");
		String sendMember = spIn.getAsString("SENDER_MEMBER");
		try {
			session = HibernateUtil.getSession();

			String subAccCode = spIn.get("SubAccCode").toString();
			String subAccDesc = spIn.get("SubAccCodeDesc").toString();

			if (subAccCode.equals("") || subAccDesc.equals("")) {
				throw new KSPException(TM43_errorCode, "Alt hesap kodu veya açıklaması boş olmamalıdır!");
			}

			SubAccount subAccount = new SubAccountModel().findBySubAccCode(subAccCode);
			if (subAccount == null) {
				throw new KSPException(TM44_errorCode, "Alt hesap kodu tanımlı olmalıdır!");
			}

			// TM70.4.c.ii
			SP spBalance = new SP();
			spBalance.put("SUBACCOUNT_OID", subAccount.getObjid());
			spBalance.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			spBalance = ServiceExecuter.execute(spBalance);
			if (spBalance.existsKey("BALANCE")) {
				String balance = spBalance.getAsString("BALANCE");
				if (!balance.equals(""))
					throw new KSPException(TM46_errorCode, "Alt hesap koduna ait bakiye olmamalıdır.");

			}
			SP spInst = new SP();
			spInst.put("MKK_INST_SUB_ACC_OID", subAccount.getObjid());
			spInst.setServiceName(MksServiceEnum.MKK_INST_IS_SUB_ACC_ALIVE_IN_INST);
			spInst = ServiceExecuter.execute(spInst);
			if (spInst.get("MKK_INST_EXIST").toBoolean()) {
				throw new KSPException(TM46_errorCode, "Alt hesap koduna ait talimat listesinde talimat olmamalıdır.");
			}

			subAccount.setRecordStatus(STATUS_DELETED);
			session.update(subAccount);

			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spIn.put("ERROR_CODE", _0000_errorCode);
			spIn.put("PURPOSE", AccountConstants.PURPOSE_DELETE_SUB_ACC);
			spIn.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			spIn.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
			spIn.put("TYPE", KSPConstants.HESAP);
			ServiceExecuter.execute(spIn);

			spIn.remove("MSG_FUNCTION_OID");
			spIn.put("ALT_HESAP", subAccCode);
			spIn.put("ACIKLAMA", subAccDesc);
			AccountUtil.makeNotification(_0000_errorCode, "1", msgOid, purpose, sendRef, sendMember, spIn, false);
			session.flush();
			session.evict(subAccount);
			CacheUtil.refreshCacheObject(SubAccount.class, subAccount.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

}// end of class