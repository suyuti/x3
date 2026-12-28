package tr.com.mkk.ksp.sdd;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_NO_RECORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_COUNT;

import java.util.List;

import org.hibernate.Session;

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
import tr.com.mkk.ksp.management.orm.QueryDef;
import tr.com.mkk.ksp.sdd.internal.SddUtil;

@Component(name = MksComponent.SDD)
public class TE102 {

	@MksService(serviceName = MksServiceEnum.SDD_TE002_BATCH_PROCESS)
	@SuppressWarnings("unchecked")
	public SP process(SP spIn) throws KSPException {

		SP spOut = new SP();

		try {
			Session session = HibernateUtil.getSession();

			List<QueryDef> teQueryDfList = session.createQuery("select qf from QueryDef qf where opStat = 'ON' and sqlStat = 'A' and sqlRef = 'TE_002'").list();

			if (!teQueryDfList.isEmpty()) {

				QueryDef teQueryDef = teQueryDfList.get(0);
				String teQueryStr = HibernateUtil.clobToString(teQueryDef.getSqlQuery());

				// Execute TE_002 query
				List<Object> recordCountList = session.createNativeQuery(teQueryStr).list();

				SP notificationSP = new SP();
				notificationSP.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.BATCH_MSG_TYPE);
				notificationSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, "NOTIFY_DEFAULT_RECORDS_CONTROL");

				if (recordCountList.isEmpty()) 
					notificationSP.put(PARAM_KEY_IS_NO_RECORD, KSPConstants.EVET);
				else {
					int index = 0;
					for (Object row : recordCountList) {
						String orderCount = String.valueOf(row);

						notificationSP.put(PARAM_KEY_LIST, index, PARAM_KEY_IS_NO_RECORD, KSPConstants.HAYIR);
						notificationSP.put(PARAM_KEY_LIST, index, PARAM_KEY_ORDER_COUNT,  orderCount);

						index++;
					}
				}
				
				SddUtil.callNotification(notificationSP, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", false);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;

	}
}
