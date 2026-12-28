package tr.com.mkk.ksp.ecommodity;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;


@Component(name = MksComponent.Ecommodity)
public class US43 {

	@MksService(serviceName = MksServiceEnum.ELUS_US43_PROCESS)
	public SP process(SP spin) throws KSPException {

		SP spOut = new SP();
		try {
			boolean isWorkParallel = spin.existsAndNotBlank("WORK_PARALLEL") ? spin.get("WORK_PARALLEL").toBoolean() : false;
			
			SP serviceSP = new SP();
			serviceSP.putAll(spin);
			serviceSP.setServiceName(MksServiceEnum.ELUS_RUN_STOCK_DAY_COUNT_PROCEDURE);

			if (isWorkParallel) {
				ServiceExecuter.executeBatchInQueue(serviceSP, JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE);
			}
			else {
				ServiceExecuter.execute(serviceSP);
			}

			spin.put(KSPConstants.JOB_QUERY_SIZE, 1);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;

	}
}