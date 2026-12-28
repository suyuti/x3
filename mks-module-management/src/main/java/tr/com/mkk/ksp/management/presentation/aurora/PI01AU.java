package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.batch.orm.BatchParam;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;

/**
 * Periyodik işlemler parametre tanımla ekranı
 */

public class PI01AU extends AuroraScreenUI {

	// MKK_COMMON_GET_BATCH_DEF_LIST
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_BATCH_DEF_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_BATCH_DEF_LIST)
	public static CSBag getBatchDefList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			Query<?> query = session.createQuery("select bd.objid, bd.batchName from BatchDefs bd where bd.appVersion = :appVersion " +
					" order by bd.batchName asc ");
			
			query.setParameter("appVersion", KSPConstants.MKS3);
			
			List list = query.list();

			for (int i = 0; i < list.size(); ++i) {
				Object[] obj = (Object[]) list.get(i);
				outBag.put("LIST", i, 0, obj[0].toString());
				outBag.put("LIST", i, 1, obj[1].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	// MKK_COMMON_GET_BATCH_PARAM_LIST
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_BATCH_PARAM_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_BATCH_PARAM_LIST)
	public static CSBag getBatchParamList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			Query<?> query = session.createQuery("select bp.objid, bp.key, bp.value from BatchParam bp " +
					" where bp.batchDef.objid = :batchDefOid order by bp.key asc ");

			query.setParameter("batchDefOid", inBag.get("BATCH_DEF_OID").toString());
			List list = query.list();

			for (int i = 0; i < list.size(); ++i) {
				Object[] obj = (Object[]) list.get(i);
				outBag.put("LIST", i, 0, obj[0].toString());
				String key = obj[1] == null ? "" : obj[1].toString();
				String value = obj[2] == null ? "" : obj[2].toString();
				outBag.put("LIST", i, 1, key + " - " + value);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	// MKK_COMMON_GET_BATCH_PARAM_BY_OID
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_BATCH_PARAM_BY_OID)
	public static CSBag getBatchParamByOid(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			BatchParam batchParam = session.get(BatchParam.class, inBag.get("BATCH_PARAM_OID").toString());
			outBag.put("KEY", batchParam.getKey());
			outBag.put("VALUE", batchParam.getValue());
			outBag.put("OID", batchParam.getObjid());
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	// MKK_COMMON_PROCESS_BATCH_PARAMETER
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_PROCESS_BATCH_PARAMETER)
	public static CSBag processBatchParameter(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opType = inBag.get("OP_TYPE").toString();
			String purpose = "";
			if (StringUtils.equals(opType, KSPConstants.OP_TYPE_NEW))
				purpose = KSPConstants.PI01_ADD_BATCH_PARAM;
			else if (StringUtils.equals(opType, KSPConstants.OP_TYPE_UPDATE))
				purpose = KSPConstants.PI01_UPDATE_BATCH_PARAM;
			else if (StringUtils.equals(opType, KSPConstants.OP_TYPE_DELETE))
				purpose = KSPConstants.PI01_DELETE_BATCH_PARAM;

			SP messageSP = createMessage(inBag, KSPConstants.MANAGE, purpose);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.SERVICE_COMMON_PI01_BATCH_PARAMETER);
			serviceSP.putAll(messageSP);
			SPUtil.copyCSBagIntoSP(inBag, serviceSP);
			ServiceExecuter.execute(serviceSP);

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
