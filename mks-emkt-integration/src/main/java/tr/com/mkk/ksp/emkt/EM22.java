package tr.com.mkk.ksp.emkt;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.orm.EMKTBranchEntries;

@Component(name = MksComponent.MksEmktIntegration)
public class EM22 {

	/**
	 * MKK_EM22_PROCESS_EMKT_BRANCH_ENTRY
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.EM22_PROCESS_EMKT_BRANCH_ENTRY)
	public SP processEmktBranchEntry(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {

			session = HibernateUtil.getSession();

			EMKTBranchEntries emktBrancEnt = new EMKTBranchEntries();
			emktBrancEnt.setBranchCode(spIn.getAsString("BRANCH_CODE"));
			emktBrancEnt.setBranchDesc(spIn.getAsString("BRANCH_DESC"));
			emktBrancEnt.setBranchCityCode(spIn.getAsString("BRANCH_CITY_CODE"));
			emktBrancEnt.setFuncType(spIn.getAsString("FUNC_TYPE"));
			emktBrancEnt.setOpStat(EmktConstants.OP_STAT_NEW_ENTRY);
			emktBrancEnt.setEntMsgIdOid(spIn.getAsString("MESSAGE_OID"));

			session.save(emktBrancEnt);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spOut;
	}

}