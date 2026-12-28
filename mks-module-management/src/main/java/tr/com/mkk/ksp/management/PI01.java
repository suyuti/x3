package tr.com.mkk.ksp.management;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.batch.orm.BatchDefs;
import tr.com.mkk.ksp.common.batch.orm.BatchParam;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Periyodik işlemler parametre tanımla ekranı
 */

@Component(name = MksComponent.Management)
public class PI01 {

	/**
	 * SERVICE_COMMON_PI01_BATCH_PARAMETER
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_COMMON_PI01_BATCH_PARAMETER)
	public SP processBatchParameter(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			String batchDefOid = spIn.existsAndNotBlank("BATCH_DEF_OID") ? spIn.getAsString("BATCH_DEF_OID") : "";
			String batchParamOid = spIn.existsAndNotBlank("BATCH_PARAM_OID") ? spIn.getAsString("BATCH_PARAM_OID") : "";
			String paramKey = spIn.getAsString("PARAM_KEY");
			String paramValue = spIn.getAsString("PARAM_VALUE");
			String opType = spIn.getAsString("OP_TYPE");

			if (KSPConstants.OP_TYPE_NEW.equals(opType) || KSPConstants.OP_TYPE_UPDATE.equals(opType)) {

				Query<?> query = session.createQuery("select 1 from BatchParam as bp " +
						"where bp.batchDef.objid = :batchDefOid and bp.key = :paramKey");

				query.setParameter("batchDefOid", batchDefOid);
				query.setParameter("paramKey", paramKey);

				if (query.list().size() > 0)
					throw new KSPException(ErrorConstants.PI05_errorCode, "Parametre periyodik işlem için daha önceden tanımlanmıştır.");

				BatchParam batchParam = null;
				if (KSPConstants.OP_TYPE_UPDATE.equals(opType))
					batchParam = session.get(BatchParam.class, batchParamOid);
				else // OP_TYPE_NEW
					batchParam = new BatchParam();

				BatchDefs batchDef = session.get(BatchDefs.class, batchDefOid);
				batchParam.setBatchDef(batchDef);
				batchParam.setKey(paramKey);
				batchParam.setValue(paramValue);
				session.saveOrUpdate(batchParam);
				session.flush();
			}
			else if (KSPConstants.OP_TYPE_DELETE.equals(opType)) {
				BatchParam batchParam = session.get(BatchParam.class, batchParamOid);
				batchParam.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.saveOrUpdate(batchParam);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}