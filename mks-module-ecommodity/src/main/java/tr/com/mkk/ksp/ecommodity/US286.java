package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_CODE_LIST;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US286 implements KSPConstants, USConstants {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US286_ELUS_PROCESS_EXPIRED_ISIN_FOR_EXCEPTIONAL_REGISTRY)
	public SP processExpiredIsinForExceptionalRegistries(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			List<String> exceptionalRegSecTypeList = CacheUtil.getGeneralParamValueAsList(USConstants.GP_ELUS_EXC_REG_SEC_TYPE);

			// Get expired isin list
			Query<ECIsinDetail> query = session.createQuery("select eid from ECIsinDetail eid where trunc(eid.lastDepositDate) = :depositDate and eid.isinMic.isin.detClassCode in (:secTypeCodeList)");
			query.setParameter(QUERY_PARAM_DEPOSIT_DATE, MKKDateTimeUtil.addDays(-1).getTime());
			query.setParameterList(QUERY_PARAM_SEC_TYPE_CODE_LIST, exceptionalRegSecTypeList);
			List<ECIsinDetail> isinDetailList = query.list();

			spIn.put(JOB_QUERY_SIZE, isinDetailList.size());

			if (isinDetailList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, "processExpiredIsinForExceptionalRegistries >> Isin list is empty!");
				return spIn;
			}

			SP serviceSP = new SP(spIn);
			serviceSP.setServiceName(MksServiceEnum.US286_ELUS_PROCESS_ONE_EXPIRED_ISIN_FOR_EXCEPTIONAL_REGISTRY);

			for (ECIsinDetail ecIsinDetail : isinDetailList) {
				serviceSP.put(PARAM_KEY_OBJID, ecIsinDetail.getObjid());
				ServiceExecuter.executeInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE);
			}

			spOut.put(RUN_DESC, isinDetailList.size() + " kıymet işlenmek üzere kuyruklara yönlendirilmiştir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.US286_ELUS_PROCESS_ONE_EXPIRED_ISIN_FOR_EXCEPTIONAL_REGISTRY)
	public SP processExpiredOneIsinForExceptionalRegistries(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			// Incoming parameters
			String ecIsinDetailOid   = spIn.getAsString(PARAM_KEY_OBJID);
			String serbSubAccountOid = USUtil.getSubAccountOidFromCode(SERBEST);
			String batchUserCodeOid  = new MbrUserModel().findMbrUserByMbrUsercode(MKK_BATCH_USER).getObjid();
			
			// Isin detail variables
			ECIsinDetail ecIsinDetail = session.get(ECIsinDetail.class, ecIsinDetailOid);
			String isin         	  = ecIsinDetail.getIsinMic().getIsin().getIsin();
			String isinDesc     	  = ecIsinDetail.getIsinMic().getIsin().getIsinDesc();
			String isinMicOid   	  = ecIsinDetail.getIsinMic().getObjid();
			String mbrIdOid     	  = ecIsinDetail.getIsinMic().getIsin().getMbrIdOid();
			String lastDepoDate 	  = MKKDateTimeUtil.formatAsMKKDate(ecIsinDetail.getLastDepositDate());
			String mbrId        	  = CacheHelper.getCacheByOid(mbrIdOid, Member.class).getMbrId();
			
			// Getting only exceptional registries balances
			List<SP> balanceDetailList = US86.getIsinBalanceWithoutIhrMember(isinMicOid, mbrIdOid, US86_QUERY_TYPE_EXCEPTIONAL, serbSubAccountOid);
			
			if(!balanceDetailList.isEmpty()) {
				// Finding target LDH account
				Account ldhAccount = USUtil.getAccount(mbrId, LDH);
				
				// Notification parameters
				SP notifSP = new SP();
				notifSP.put(PARAM_KEY_MESSAGE_OID 		, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
				notifSP.put(PARAM_KEY_IHR_MBR_ID        , mbrId);
				notifSP.put(PARAM_KEY_ISIN_DESC		  	, isinDesc);
				notifSP.put(PARAM_KEY_ISIN			  	, isin);
				notifSP.put(PARAM_KEY_LAST_DEPOSIT_DATE , lastDepoDate);
				notifSP.put(PARAM_KEY_USER_CODE_OID	    , batchUserCodeOid);

				int orderIndex = 0;
				for (SP balanceDetailSP : balanceDetailList) {
					notifSP.put(PARAM_KEY_AK_MBR_ID , balanceDetailSP.getAsString(PARAM_KEY_AK_MBR_ID));
					notifSP.put(PARAM_KEY_MBR_ACC_NO, balanceDetailSP.getAsString(PARAM_KEY_MBR_ACC_NO));
					
					try {
						orderIndex++;
						
						US86.saveEcExpiredIsinTransaction(balanceDetailSP, ldhAccount, serbSubAccountOid, KSPConstants.HAYIR);
						
						USUtil.makeNotification(notifSP, PURPOSE_US286_EXPIRED_ISIN_TRANS_NOTIF, orderIndex, null, false);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, "processExpiredIsinForExceptionalRegistries >> Error occured while processing balanceOid [ " + balanceDetailSP.getAsString(PARAM_KEY_BALANCE_OID) + " ]", e);
						
						USUtil.makeNotification(notifSP, PURPOSE_US286_EXPIRED_ISIN_TRANS_NOTIF, orderIndex, e, true);
					}
				}
				
				MkkLogger.log(MkkLevel.WARN, "processExpiredIsinForExceptionalRegistries >> " + orderIndex + " records successfully inserted for isin : " + isin);
			}
			
			spOut.put(RUN_DETAIL, isin + " >> başarıyla işlenmiştir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
}