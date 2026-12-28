package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACCOUNT_OID;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECExpiredIsinTransaction;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US149 {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US149_ELUS_PROCESS_TRANSFORMS)
	public SP processTransforms(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select eit from ECExpiredIsinTransaction eit  ");
			queryBuilder.append("  where eit.opStat = 'GR'       				");
			queryBuilder.append("    and eit.isSecAddDefTrans = 'Y'			    ");

			Query<ECExpiredIsinTransaction> query = session.createQuery(queryBuilder.toString());
			List<ECExpiredIsinTransaction> isinTransformList = query.list();
			
			if(isinTransformList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, "processTransforms >> Isin transform list is empty!");
				return spIn;
			}
			
			Map<String, List<ECExpiredIsinTransaction>> isinMap = new HashMap<>();
			
			String isinMicOid;
			for (ECExpiredIsinTransaction isinTransaction : isinTransformList) {
				isinMicOid = isinTransaction.getIsinMicOid();
				
				if(!isinMap.containsKey(isinMicOid))
					isinMap.put(isinMicOid, new ArrayList<>());
				
				isinMap.get(isinMicOid).add(isinTransaction);
			}
			
			SP serviceSP = new SP(spIn);
			serviceSP.setServiceName(MksServiceEnum.US149_ELUS_PROCESS_ONE_ISIN_TRANSFORMS);
			
			for (String transactionIsinMicOid : isinMap.keySet()) {
				serviceSP.put(PARAM_KEY_ISIN_MIC_OID, transactionIsinMicOid);
				ServiceExecuter.executeInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE);
			}
			
			spOut.put(KSPParameterConstants.PARAM_KEY_RUN_DESC, isinMap.size() + " kıymet işlenmek üzere kuyruğa yönlendirilmiştir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US149_ELUS_PROCESS_ONE_ISIN_TRANSFORMS)
	public SP processOneIsinTransforms(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			// Incoming parameters
			String isinMicOid = spIn.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String messageOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			
			SP isinSP = USUtil.getIsinFromIsinMicOid(isinMicOid);
			String isinCode = isinSP.getAsString(PARAM_KEY_ISIN);
			String isinDesc = isinSP.getAsString(PARAM_KEY_ISIN_DESC);
			String mbrIdOid = isinSP.getAsString(PARAM_KEY_MBR_ID_OID);
			
			// Default parameters
			SP serviceSP = new SP();
			serviceSP.put(PARAM_KEY_OLD_ADD_DEF_CODE_OID , new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid());
			serviceSP.put(PARAM_KEY_NEW_ADD_DEF_CODE_OID , new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_KAPALI_HAMILINE).getObjid());
			serviceSP.put(PARAM_KEY_MESSAGE_OID	  	  	 , spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			serviceSP.put(PARAM_KEY_MSG_TYPE			 , KSPConstants.ELUS);
			serviceSP.put(PARAM_KEY_ACIKLAMA	 		 , "TMO İstisna Sicil Ek Tanım Dönüşüm İşlemi");
			
			int orderIndex   = 0;
			int successCount = 0;
			int errorCount   = 0;
			HashSet<String> uniqueAkMbrSet = new HashSet<>();
			
			// Notification parameters
			SP notifSP = new SP();
			notifSP.put(PARAM_KEY_MESSAGE_OID , messageOid);
			notifSP.put(PARAM_KEY_IHR_MBR_ID , CacheHelper.getCacheByOid(mbrIdOid, Member.class).getMbrId());
			notifSP.put(PARAM_KEY_ISIN		 , isinCode);
			notifSP.put(PARAM_KEY_ISIN_DESC	 , isinDesc);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select eit from ECExpiredIsinTransaction eit ");
			queryBuilder.append("  where eit.opStat           = 'GR' 	  	   ");
			queryBuilder.append("    and eit.isSecAddDefTrans = 'Y'        	   ");
			queryBuilder.append("    and eit.isinMicOid       = :isinMicOid    ");

			Session session = HibernateUtil.getSession();

			Query<ECExpiredIsinTransaction> query = session.createQuery(queryBuilder.toString());
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			
			List<ECExpiredIsinTransaction> ecExpiredIsinTransactionsList = query.list();
			
			for (ECExpiredIsinTransaction isinTransaction : ecExpiredIsinTransactionsList) {
				orderIndex++;
				
				try {
					SP accountSP = USUtil.getAccount(isinTransaction.getSdrCsdAccIdOid());
					if(!accountSP.existsAndNotBlank(PARAM_KEY_ACC_NO))
						throw new KSPException(ErrorConstants.Y001_errorCode, "Hesap tanımlı olmalıdır.");
					
					serviceSP.put(PARAM_KEY_OBJID			  	, isinTransaction.getObjid());
					serviceSP.put(PARAM_KEY_MBR_OID			  	, isinTransaction.getSdrMbrIdOid());
					serviceSP.put(PARAM_KEY_ACC_OID			  	, isinTransaction.getSdrCsdAccIdOid());
					serviceSP.put(PARAM_KEY_ISIN_MIC_OID	    , isinTransaction.getIsinMicOid());
					serviceSP.put(PARAM_KEY_SUB_ACCOUNT_OID 	, isinTransaction.getSdrSubAccCodeOid());
					serviceSP.put(PARAM_KEY_AMOUNT		  	  	, isinTransaction.getAmount());
					serviceSP.setServiceName(MksServiceEnum.US149_ELUS_PROCESS_EXPIRED_ISIN_TRANSFORM);
					
					ServiceExecuter.executeInNewTx(serviceSP);
					
					uniqueAkMbrSet.add(accountSP.getAsString(PARAM_KEY_MEMBER_ID));
					
					successCount++;
				}
				catch (Exception e) {
					errorCount++;
					
					MkkLogger.log(MkkLevel.WARN, "Error occured while processing record with objid : " + isinTransaction.getObjid(), e);
					USUtil.makeNotification(notifSP, USConstants.PURPOSE_US149_ELUS_EXP_ADD_TRANS, orderIndex, e, true);
				}							
			}
			
			// Notif for AK
			int mbrOrderIndex = 1;
			for (String akMbrID : uniqueAkMbrSet) {
				notifSP.put(PARAM_KEY_AK_MBR_ID, akMbrID);
				USUtil.makeNotification(notifSP, USConstants.PURPOSE_US149_ELUS_EXP_ADD_TRANS, mbrOrderIndex, null, false);
				mbrOrderIndex++;
			}
			
			USUtil.makeNotification(notifSP, USConstants.PURPOSE_US149_ELUS_EXP_ADD_TRANS_LD, mbrOrderIndex, null, false);
			
			spOut.put(KSPParameterConstants.PARAM_KEY_RUN_DETAIL, String.format("%s >> Başarılı: %d, Hatalı: %d", isinCode, successCount, errorCount));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.US149_ELUS_PROCESS_EXPIRED_ISIN_TRANSFORM)
	public SP processExpiredIsinTransform(SP spIn) throws KSPException {
		String expiredIsinOid = spIn.getAsString(PARAM_KEY_OBJID);
		
		try {
			// Calling transformer service
			SP serviceSP = new SP(spIn);
			serviceSP.setServiceName(MksServiceEnum.SECURITIES_MAKE_INSTRUCTION_TM50_INSTANT);
			ServiceExecuter.execute(serviceSP);
			
			// Updating record status
			US86.updateEcExpiredIsinTransaction(expiredIsinOid, KSPConstants.OP_STAT_ONAY, "");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "processExpiredIsinTransform failed for expiredIsinOid : " + expiredIsinOid, e);
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
}