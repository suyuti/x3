package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_OP_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_NO_RECORD;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US153 {

	public static final String SQL_COMMON_RESULT = "eoe.objid";

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ELUS_US153_PROCESS_BATCH)
	public SP processTransforms(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
            SP notificationSP = new SP();
            notificationSP.put(KSPConstants.MESSAGE_PARAM_TYPE,    KSPConstants.BATCH_MSG_TYPE);
            notificationSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, "NOTIFY_EXC_ISIN_KZ_BTC");

            Session session 	= HibernateUtil.getSession();
			Query<Object> query = session.createQuery(ecOperationEntryQuery(SQL_COMMON_RESULT));
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE, KSPConstants.EK_TANIM_KAPALI_HAMILINE);
			query.setParameter(QUERY_PARAM_SUB_ACC_CODE, KSPConstants.ELUS_BLOKE_ALT_HESABI);
			
			List<Object> ecOpEntryOidList = query.list();
			
			if (ecOpEntryOidList.isEmpty())
			{
				notificationSP.put(PARAM_KEY_IS_NO_RECORD, KSPConstants.EVET);
				
				return spOut;
			}
			
			updateAddDefCodeInECOpTransaction();
			
			updateAddDefCodeInInstruction();

			updateCustodyTypeInECOperationEntry();

			notificationSP.put(PARAM_KEY_IS_NO_RECORD,    KSPConstants.HAYIR);
			notificationSP.put(PARAM_KEY_EC_OP_ENTRY_OID, ecOpEntryOidList.toString());
			
			USUtil.makeNotification(notificationSP, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", Boolean.FALSE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	private static void updateCustodyTypeInECOperationEntry() throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<String> updateQuery = session.createQuery("update ECOperationEntry eoe set eoe.custodyType = 'Z' where eoe.objid in (" + ecOperationEntryQuery(SQL_COMMON_RESULT) + ")");
		updateQuery.setParameter(QUERY_PARAM_ADD_DEF_CODE, KSPConstants.EK_TANIM_KAPALI_HAMILINE);
		updateQuery.setParameter(QUERY_PARAM_SUB_ACC_CODE, KSPConstants.ELUS_BLOKE_ALT_HESABI);
		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateCustodyTypeInECOperationEntry [ %s ] >> %d record(s) update", "", updatedRecordCount));	
	}

	@SuppressWarnings("unchecked")
	private static void updateAddDefCodeInECOpTransaction() throws DaoException, KSPException {
		Session session = HibernateUtil.getSession();

		Query<String> updateQuery = session.createQuery("update ECOpTransaction eot set eot.addDefCodeOid = :addDefCodeOid where eot.ecOperationEntry.objid in (" + ecOperationEntryQuery(SQL_COMMON_RESULT) + ")");
		updateQuery.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, 	USUtil.getAddDefCodeOid(KSPConstants.EK_TANIM_KAPALI_HAMILINE));		
		updateQuery.setParameter(QUERY_PARAM_ADD_DEF_CODE, 		KSPConstants.EK_TANIM_KAPALI_HAMILINE);
		updateQuery.setParameter(QUERY_PARAM_SUB_ACC_CODE, 		KSPConstants.ELUS_BLOKE_ALT_HESABI);
		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateAddDefCodeInECOpTransaction [ %s ] >> %d record(s) update", "", updatedRecordCount));
	}

	@SuppressWarnings("unchecked")
	private static void updateAddDefCodeInInstruction() throws DaoException, KSPException {
		Session session = HibernateUtil.getSession();

		Query<String> updateQuery = session.createQuery("update Instruction i set i.addDefCodeOid = :addDefCodeOid where i.instId in (" + ecOperationEntryQuery("eoe.instId") + ")");
		updateQuery.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, 	USUtil.getAddDefCodeOid(KSPConstants.EK_TANIM_KAPALI_HAMILINE));		
		updateQuery.setParameter(QUERY_PARAM_ADD_DEF_CODE, 		KSPConstants.EK_TANIM_KAPALI_HAMILINE);
		updateQuery.setParameter(QUERY_PARAM_SUB_ACC_CODE, 		KSPConstants.ELUS_BLOKE_ALT_HESABI);
		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateAddDefCodeInInstruction [ %s ] >> %d record(s) update", "", updatedRecordCount));
	}

	private static String ecOperationEntryQuery(String statement) {
		StringBuilder queryBuilder = new StringBuilder();
		
		queryBuilder.append(" select                                                                                     		");
		queryBuilder.append(statement);
		queryBuilder.append("   from ECOperationEntry eoe                                                                		");
		queryBuilder.append("  where eoe.opStat      = 'ON'       				                                         		");
		queryBuilder.append("    and eoe.opType      = 'C'			                                                     		");
		queryBuilder.append("    and eoe.custodyType = 'A'			                                                     		");
		queryBuilder.append("    and (eoe.csdAccIdOid, eoe.isinMic.objid) in ( select b.accountOid, b.isinMicOid         		");
		queryBuilder.append("                                                    from Balance b, ECExpiredIsinTransaction eit,  ");
		queryBuilder.append("                                                    	  SecAdditionalDef sad, SubAccount sa   	");
		queryBuilder.append("                                                   where eit.sdrCsdAccIdOid = b.accountOid         ");
		queryBuilder.append("                                                     and eit.isinMicOid = b.isinMicOid             ");
		queryBuilder.append("                                                     and eit.isSecAddDefTrans = 'Y'  		    	");
		queryBuilder.append("                                                     and eit.opStat = 'ON'  		    			");		
		queryBuilder.append("                                                     and eit.opDate <= trunc(sysdate)  		    ");
		queryBuilder.append("                                                     and b.isLast        = 'E'              		");
		queryBuilder.append("                                                     and b.balance       >  0 	             		");
		queryBuilder.append("                                                     and b.subAccountOid = sa.objid				");
		queryBuilder.append("                                                     and b.addDefCodeOid = sad.objid				");
		queryBuilder.append("                                                     and sad.addDefCode  = :addDefCode     		");
		queryBuilder.append("                                                     and sa.subAccCode   = :subAccCode     ) 		");
		
		return queryBuilder.toString();
	}
}