package tr.com.mkk.ksp.edistress;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_BATCH_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SP_PARAM_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.HC164_PURPOSE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_READ_FLAG;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ERROR_CODE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ERROR_DESC;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ERROR_LIST;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ERROR_PAKET_ID;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.edistress.internal.EDistressUtil;
import tr.com.mkk.ksp.edistress.internal.enums.PackageReadFlag;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressException;
import tr.com.mkk.ksp.edistress.orm.ExceptionDescription;

@Component(name = MksComponent.EDistress)
public class HC164 {
	
	// Important Flag !!
	private static final boolean IS_FOR_SGK = true;

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DISTRESS_HC164_PROCESS)
	public SP process(SP spin) throws KSPException {
		try {

			Session session = HibernateUtil.getSession(EDistressDS);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select erp.packageId, ede from ESGKDistressException ede, ESGKDistressResponsePackage erp");
			queryBuilder.append(" where erp.objid    = ede.EDistressResponsePacketOid ");
			queryBuilder.append("   and ede.readFlag = :readFlag");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_READ_FLAG, PackageReadFlag.OKUNMADI.getDbValue());
			query.setMaxResults(Integer.parseInt(spin.getAsString(SP_PARAM_MAX_QUERY_COUNT)));
			
			List<Object[]> list = query.list();
			spin.put(JOB_QUERY_SIZE, list.size());

			if (!list.isEmpty()) {
				SP message = EDistressUtil.processMessage(MKK_BATCH_USER, MKK_CODE, HC164_PURPOSE);

				SP notifSP = new SP(message);

				Object[] row;
				String packageId;
				ESGKDistressException distressException;
				for (int i = 0; i < list.size(); i++) {
					row = list.get(i);
					packageId = (String) row[0];
					distressException = (ESGKDistressException) row[1];

					notifSP.put(SP_PARAM_ERROR_LIST, i, SP_PARAM_ERROR_PAKET_ID, packageId);
					
					// Get from cache
					ExceptionDescription excDesc = CacheHelper.getCacheByOid(String.valueOf(distressException.getState()), ExceptionDescription.class);
					if (excDesc != null) {
						notifSP.put(SP_PARAM_ERROR_LIST, i, SP_PARAM_ERROR_CODE, excDesc.getErrorCode());
						notifSP.put(SP_PARAM_ERROR_LIST, i, SP_PARAM_ERROR_DESC, excDesc.getErrorDesc());
					}
					else {
						notifSP.put(SP_PARAM_ERROR_LIST, i, SP_PARAM_ERROR_CODE, distressException.getState());
						notifSP.put(SP_PARAM_ERROR_LIST, i, SP_PARAM_ERROR_DESC, distressException.getError());
					}
					
					EDistressUtil.updateEDistressExceptionReadFlag(distressException.getObjid(), PackageReadFlag.OKUNDU, IS_FOR_SGK);
				}
				
				EDistressUtil.makeNotification(notifSP, "1", ErrorConstants._0000_errorCode, "", true);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}	
}