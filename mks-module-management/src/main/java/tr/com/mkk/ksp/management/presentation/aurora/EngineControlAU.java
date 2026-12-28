package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.engine.EngineConstant;
import tr.com.mkk.ksp.common.engine.orm.EngineDefinition;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;

public class EngineControlAU extends AuroraScreenUI implements KSPConstants, ErrorConstants {
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_ENGINE_DEFINITIONS_FOR_CONTROL)
	public static CSBag getEngineDefinitions(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			String type = inBag.get("ENGINE_TYPE").toString();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ed, es.status from EngineDefinition ed, EngineStatus es");
			queryBuilder.append(" where es.engineDefOid = ed.objid");
			queryBuilder.append(" and ed.appVersion=:appVersion ");
			
			if (StringUtils.equals(type, KSPConstants.ACTIVE) || StringUtils.equals(type, KSPConstants.PASSIVE))
				queryBuilder.append(" and ed.activationStatus = :activationStatus");

			if (inBag.existsBagKey("SELECTED_CRITICAL_STATUS"))
				queryBuilder.append(" and ed.criticalStatus =:criticalStatus ");

			queryBuilder.append(" order by ed.engineName");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("appVersion", KSPConstants.MKS3);
			
			if (StringUtils.equals(type, KSPConstants.ACTIVE) || StringUtils.equals(type, KSPConstants.PASSIVE))
				query.setParameter("activationStatus", type);

			if (inBag.existsBagKey("SELECTED_CRITICAL_STATUS"))
				query.setParameter("criticalStatus", inBag.get("SELECTED_CRITICAL_STATUS").toString());
			
			

			Object[] row;
			EngineDefinition engineDefinition;
			String status;
			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				row = list.get(i);
				engineDefinition = (EngineDefinition) row[0];
				status = (String) row[1];
				if (!StringUtils.equals(type, "ALL") && StringUtils.equals(type, status)
				        || StringUtils.equals(type, KSPConstants.ACTIVE) || StringUtils.equals(type, KSPConstants.PASSIVE)
				        || StringUtils.equals(type, "ALL")) {

					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "OBJID", engineDefinition.getObjid());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "ENGINE_NAME", engineDefinition.getEngineName());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "SERVICE_NAME", engineDefinition.getMksService());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "SERVICE_OID", engineDefinition.getMksService());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "ENGINE_ACTIVATION_STATUS", engineDefinition.getActivationStatus());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "ENGINE_SERVICE_NAME", engineDefinition.getMksService());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "CRITICAL_STATUS", engineDefinition.getCriticalStatus());
					outBag.put(EngineConstant.PARAM_ENGINE_DEF_LIST, i, "ENGINE_STATUS", status);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_START_STOP_ENGINE)
	public static CSBag startStopEngine(CSBag inbag) throws CSException {
		SP spIn = new SP();
		CSBag outBag = new CSBag();
		try {
			SPUtil.copyCSBagIntoSP(inbag, spIn);
			if (spIn.existsKey("START_NOW")) {
				if (StringUtils.equals(spIn.getAsString("ACTIVATION_STATUS"), KSPConstants.ACTIVE)) {
					spIn.put("MAX_QUERY_COUNT", "999999");
					spIn.setServiceName(MksServiceEnum.valueOf(spIn.getAsString("SERVICE_NAME")));
				}
				else
					ExceptionHandler.throwCSException("Calıştırmak istediğiniz motor AKTIF durumda olmalıdır.");
			}
			else if (spIn.existsKey("START"))
				spIn.setServiceName(MksServiceEnum.START_ENGINE_AT_SERVER);
			else
				spIn.setServiceName(MksServiceEnum.STOP_ENGINE_RUNNING_AT_SERVER);

			ServiceExecuter.executeInNewTx(spIn);

			createScreenMessage(outBag, "İşleminiz başarılı şekilde gerçekleştirilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_ACTIVE_PASSIVE_ENGINE)
	public static CSBag activePassiveEngine(CSBag inbag) throws CSException {
		SP spIn = new SP();
		try {
			SP messageSP = createMessage(inbag, KSPConstants.MANAGE, EngineConstant.MSG_PURPOSE_UPDATE);
			
			SPUtil.copyCSBagIntoSP(inbag, spIn);
			spIn.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, messageSP.get(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			spIn.setServiceName(MksServiceEnum.ACTIVE_PASSIVE_ENGINE);
			ServiceExecuter.executeInNewTx(spIn);

			CacheUtil.refreshCache(EngineDefinition.class);
		}
		catch (Exception e) {
			handleException(e);
		}

		return inbag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_LOAD_ENGINE_LOGS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_LOAD_ENGINE_LOGS)
	public static CSBag loadEngineLogs(CSBag inbag) throws CSException {
		SP spIn = new SP();
		try {
			SPUtil.copyCSBagIntoSP(inbag, spIn);
			spIn.setServiceName(MksServiceEnum.LOAD_ENGINE_LOGS);
			SP spOut = ServiceExecuter.execute(spIn);
			inbag = SPUtil.copySPIntoCSBag(spOut);
		}
		catch (Exception e) {
			handleException(e);
		}

		return inbag;
	}
}
