package tr.com.mkk.ksp.instruction;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;

@Component(name = MksComponent.Instruction)
public class InstructionAnalysis {

	@MksService(serviceName = MksServiceEnum.INSTRUCTION_ANALYSE_ENGINE)
	public SP calculateWaitCoefficient(SP spin) throws KSPException {

		Session session = null;
		try {

			session = HibernateUtil.getSession();

			Object[] instCodes = CacheHelper.getCacheAllByCacheName(InstructionCode.class);
			
			Query<Instruction> query = session
					.createQuery(
							"select inst from Instruction inst where inst.instStat = :instStat and inst.instCodeOid = :instCodeOid and inst.processWaitTime is not null and inst.analysed is null and inst.opDate between trunc(sysdate-1) and sysdate order by inst.opDate desc ");
			query.setMaxResults(spin.get("MAX_QUERY_COUNT").toInteger());
			query.setParameter("instStat", KSPConstants.GERCEKLESTI);

			for (Object object : instCodes) {

				InstructionCode instCode = (InstructionCode) object;

				query.setParameter("instCodeOid", instCode.getObjid());

				@SuppressWarnings("unchecked")
				List<Instruction> list = query.list();
				spin.put(KSPConstants.JOB_QUERY_SIZE, list.size());

				BigDecimal mean = new BigDecimal(0);
				for (int i = 0; i < list.size(); i++) {
					Instruction inst = (Instruction) list.get(i);
					String processWaitTime = inst.getProcessWaitTime();
					mean = mean.add(new BigDecimal(processWaitTime));
					inst.setAnalysed(Integer.valueOf(1));
					EntityUtil.saveOrUpdateEntity(inst);
				}

				if (!list.isEmpty()) {
					mean = mean.divide(new BigDecimal(list.size()), 3, RoundingMode.UP);
					if (instCode.getMeanWaitTime() != null) {
						BigDecimal oldMean = new BigDecimal(instCode.getMeanWaitTime());
						if (oldMean.compareTo(new BigDecimal(0)) > 0) {
							if (mean.compareTo(oldMean) != 0) {
								mean = (mean.add(oldMean)).divide(new BigDecimal(2));
								instCode.setWaitCoefficient(String.valueOf(mean.divide(oldMean, 3, RoundingMode.UP)));
							}
						}
						instCode.setMeanWaitTime(String.valueOf(mean.setScale(3, RoundingMode.UP)));
						if (oldMean.compareTo(new BigDecimal(1000)) > 0
								&& (mean.divide(new BigDecimal(1000), 3, RoundingMode.UP)).compareTo((oldMean.divide(new BigDecimal(1000), 3, RoundingMode.UP)).pow(2)) > 0) {
							instCode.setWaitAlgorithm(InstructionConstants.ALGORITHM_QUADRATIC);
						}
						else {
							instCode.setWaitAlgorithm(InstructionConstants.ALGORITHM_LINEAR);
						}
					}
					else {
						instCode.setWaitCoefficient(String.valueOf(mean.divide(new BigDecimal(1000), 3, RoundingMode.UP)));
						instCode.setMeanWaitTime(String.valueOf(mean.setScale(3, RoundingMode.UP)));
						instCode.setWaitAlgorithm(InstructionConstants.ALGORITHM_LINEAR);
					}
					EntityUtil.saveOrUpdateEntity(instCode);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;

	}

}
