package tr.com.mkk.ksp.ohsp;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ohsp.internal.OhspConstants;
import tr.com.mkk.ksp.ohsp.internal.OhspUtil;
import tr.com.mkk.ksp.ohsp.orm.OhspContractMap;
import tr.com.mkk.ksp.ohsp.orm.OhspTransactionMap;

/**
 * Sözleşme artırım iptali
 * 
 * @author vdogan
 *
 */
@Component(name = MksComponent.OHSP)
public class OD22 {

	@MksService(serviceName = MksServiceEnum.SERVICE_INCREASE_CONTRACT_INFO_CANCEL_OD, validatorMethod = "validator_OD")
	public SP processOrder_CONTRACT_INCREASE_CANCEL_OD(SP orderSP) throws KSPException {

		Session session = null;

		try {

			SP tvsMemberSP = new SP();
			tvsMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tvsMemberSP.put("MBR_TYPE_CODE", KSPConstants.TAKAS);
			tvsMemberSP = ServiceExecuter.execute(tvsMemberSP);

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID", tvsMemberSP.get("MBR_ID"));

			OhspUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", orderSP.getAsString(OhspConstants.OHSP_ISIN));
			securitySP.put("MIC", orderSP.getAsString(OhspConstants.OHSP_MIC));
			securitySP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			securitySP = ServiceExecuter.execute(securitySP);

			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			addDefCodeSP.put("ADD_DEF_CODE", orderSP.getAsString(OhspConstants.OHSP_ADDITIONAL_DEF_CODE));
			addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);

			session = HibernateUtil.getSession();
			OhspContractMap contract = OhspUtil.isOhspContractExist(
					new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_DATE)).toString(),
					new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_NUMBER)));

			if (contract == null)
				throw new KSPException(ErrorConstants.OD01_errorCode, "");

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(contract);
				session.refresh(contract);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			List transactionList = OhspUtil.getOhspTransactionInfoByIsin(
					new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_DATE)).toString(),
					new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_NUMBER)), securitySP.getAsString("ISIN_MIC_OID"),
					addDefCodeSP.getAsString("ADD_DEF_OID"));

			for (int i = 0; i < transactionList.size(); i++) {
				OhspTransactionMap transactionResult = (OhspTransactionMap) transactionList.get(i);

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(transactionResult);
					session.refresh(transactionResult);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				transactionResult.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(transactionResult);
				session.flush();
			}

			OhspUtil.makeNotification(orderSP, orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX), ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();

	}

	/**
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void validator_OD(SP spin) throws KSPException {
		if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_SENDER_USER)))
			throw new KSPException(ErrorConstants.TM416_errorCode, "Validation Error : Mesajı gönderen kullanıcı dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_TYPE_CODE)))
			throw new KSPException(ErrorConstants.TM417_errorCode, "Validation Error : Mesaj tipi dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE)))
			throw new KSPException(ErrorConstants.TM418_errorCode, "Validation Error : Mesajı gönderen kullanıcı tipi dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_PURPOSE)))
			throw new KSPException(ErrorConstants.MF10_errorCode, "Validation Error : Mesaj amacı dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.OHSP_ORDER_INDEX)))
			throw new KSPException(ErrorConstants.TM422_errorCode, "Validation Error : Emir nunarası tanımlı olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_MESSAGE_OID)))
			throw new KSPException(ErrorConstants.TM423_errorCode, "Validation Error : Messaja numarası dolu olmalıdır.");
	}

}