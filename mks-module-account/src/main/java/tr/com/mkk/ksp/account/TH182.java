package tr.com.mkk.ksp.account;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.InvAdnksAddressOperation;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH182 implements KSPConstants {

	/**
	 * Yatırımcıların adres bilgilerini ADNKS adres bilgisi ile günceller
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH182_ENGINE_PROCESS)
	public SP processInvAddresses(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			int maxQueryCount = Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT"));
			String opStat = spIn.getAsStringNotFound("OP_STAT"); // Bathch Parameter
			String tckn = spIn.getAsStringNotFound("TCKN"); // Batch parameter

			SP messageSp = AccountUtil.call_ACCESS_CONTROL_PROCESS_MESSAGE(AccountConstants.PURPOSE_TH182_ADD_ADNKS_ADDRESS,
			        KSPConstants.MKK_BATCH_USER,
			        KSPConstants.MKK_CODE,
			        KSPConstants.HESAP,
			        String.valueOf(BaseConstants.CHANNEL_SCREEN));

			// Work for specific investor
			if (StringUtils.isNotBlank(tckn)) {
				MkkLogger.log(MkkLevel.INFO, "processInvAddresses [ " + tckn + " ] >> parametre ile belirtilen yatırımcı için çalışıyor");

				// Get memberInfo from db
				SP tempSP = new SP();
				tempSP.put("MERNIS", tckn);
				tempSP.put("INV_STAT", KSPConstants.HEPSI);
				tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MERNIS);
				tempSP = ServiceExecuter.execute(tempSP);

				if (!tempSP.existsAndNotBlank("INV_OID"))
					throw new KSPException(ErrorConstants.TH182_errorCode, "İlgili TCKN için yatırımcı kaydı bulunamadı.");

				SP serviceSP = new SP(spIn);
				serviceSP.putAll(messageSp);
				serviceSP.setServiceName(MksServiceEnum.ACCOUNT_TH182_PROCESS_ADNKS_ADDRESS);
				serviceSP.put("INVESTOR_OID", tempSP.getAsString("INV_OID"));
				ServiceExecuter.executeInNewTx(serviceSP);
			}
			else {
				Query<InvAdnksAddressOperation> query = session.createQuery("select addInfo from InvAdnksAddressOperation addInfo where addInfo.opStat = :opStat order by addInfo.priority desc");
				query.setParameter("opStat", StringUtils.isNotBlank(opStat) ? opStat : KSPConstants.OP_STAT_GIRIS);
				query.setMaxResults(maxQueryCount);
				List<InvAdnksAddressOperation> investorInfoList = query.list();
				spIn.put(KSPConstants.JOB_QUERY_SIZE, investorInfoList.size());

				SP serviceSP = new SP(spIn);
				serviceSP.putAll(messageSp);
				serviceSP.setServiceName(MksServiceEnum.ACCOUNT_TH182_PROCESS_ADNKS_ADDRESS_PROXY);

				for (InvAdnksAddressOperation invADNKSAddress : investorInfoList) {
					serviceSP.put("RECORD_OBJID", invADNKSAddress.getObjid());
					ServiceExecuter.executeInQueue(serviceSP, JMSConstants.WEBLOGIC_JMS_ADDRESS_QUEUENAME);

					MkkLogger.log(MkkLevel.INFO, "processInvAddresses [ " + invADNKSAddress.getRegistryNoOid() + " ] >> işlenmek üzere kuyruğa gönderildi.");

					updateRecordOpStat(invADNKSAddress, KSPConstants.OP_STAT_IN_QUEUE, null);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Proxy servis.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH182_PROCESS_ADNKS_ADDRESS_PROXY)
	public SP processInvAddressByKPSProxy(SP spIn) throws KSPException {
		String recordOid = "";
		InvAdnksAddressOperation adnksInfo = null;
		try {
			Session session = HibernateUtil.getSession();

			recordOid = spIn.getAsString("RECORD_OBJID");

			adnksInfo = session.get(InvAdnksAddressOperation.class, recordOid);
			if (adnksInfo != null) {
				spIn.put("INVESTOR_OID", adnksInfo.getRegistryNoOid());
				spIn.setServiceName(MksServiceEnum.ACCOUNT_TH182_PROCESS_ADNKS_ADDRESS);
				ServiceExecuter.executeInNewTx(spIn);

				// Update record stat to OK
				updateRecordOpStat(adnksInfo, KSPConstants.OP_STAT_TAMAM, null);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "processInvAddressByKPSProxy [ " + recordOid + " ] >> hata oluştu !", e);

			// Update record stat to Error
			if (adnksInfo != null)
				updateRecordOpStat(adnksInfo, KSPConstants.OP_STAT_HATA, e);
		}

		return null;
	}

	/**
	 * Yatırımcı adres bilgilerini ADNKS adres bilgisi ile günceller
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH182_PROCESS_ADNKS_ADDRESS)
	public SP processInvAddressByKPS(SP spIn) throws KSPException {
		try {
			String investorOid = spIn.getAsStringNotFound("INVESTOR_OID");
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String senderMemberOid = new MemberModel().findByMbrId(spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE)).getObjid();

			Session session = HibernateUtil.getSession();

			Investor investor = session.get(Investor.class, investorOid);
			if (investor == null)
				throw new KSPException(ErrorConstants.YB02_errorCode, "Yatırımcı sicil no sistemde tanımlı olmalıdır.");

			if (investor.getMernis() == null)
				throw new KSPException(ErrorConstants.TM674_errorCode, "Mernis numarası 11 hane uzunluğunda nümerik değerler içermelidir.");

			String logPrefix = "processInvAddressByKPS investorOid [ " + investor.getObjid() + " ] TCKN [ " + investor.getMernis() + " ] >> ";

			// Get adnks addresses from kps webservice
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ADNKS_ADDRESS_INFO_LIST);
			serviceSP.putAll(spIn);
			serviceSP.put("BIRTH_DATE", investor.getBirthDate());
			serviceSP.put("TCKN", investor.getMernis());
			SP addressSP = ServiceExecuter.execute(serviceSP);

			Address contactAddress;
			if (addressSP.getSize("ADDRESS_LIST") > 0) {
				// Get contactAddress of investor for using create new address
				contactAddress = AccountUtil.getInvContactAddress(investor);
				
				// Create tempAddress
				TempAddress tempAddress = AddressUtil.createTempAddress(investor, messageOid, new SP().putAll(addressSP.getRow("ADDRESS_LIST", 0)), contactAddress);
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + "tempAddress kaydı oluşturuldu.");

				// Create or update address
				TH26.saveOrUpdateAddress(investor, tempAddress, senderMemberOid);

				MkkLogger.log(MkkLevel.INFO, logPrefix + "yeni adres oluşturuldu.");
			}
			else {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "adres listesi boş!");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}


	private static void updateRecordOpStat(InvAdnksAddressOperation invAdnksAddressOperation, String opStat, Exception exception) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			invAdnksAddressOperation.setOpStat(opStat);
			invAdnksAddressOperation.setOpDate(new MKKDateTime().getDateTime());

			if (opStat.equals(KSPConstants.OP_STAT_TAMAM)) {
				ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode);
				invAdnksAddressOperation.setErrorCodeOid(errorCode.getObjid());
			}
			else if (exception != null) {
				ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(new KSPException(exception).getCode());
				if (errorCode != null)
					invAdnksAddressOperation.setErrorCodeOid(errorCode.getObjid());

				invAdnksAddressOperation.setErrorDetailStr(Tools.stackTraceToString(exception));
			}

			session.update(invAdnksAddressOperation);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}