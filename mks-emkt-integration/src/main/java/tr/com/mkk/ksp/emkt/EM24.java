package tr.com.mkk.ksp.emkt;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.orm.EMKTBranchEntries;

@Component(name = MksComponent.MksEmktIntegration)
public class EM24 {

	/**
	 * EM24_PROCESS_APPCANC_EMKT_BRANCH_ENTRY
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.EM24_PROCESS_APPCANC_EMKT_BRANCH_ENTRY)
	public SP processAppCancEmktBranchEntry(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {

			String islemTipi = spIn.get("PROCESS_TYPE").toString();

			session = HibernateUtil.getSession();
			EMKTBranchEntries emktBrancEnt = session.get(EMKTBranchEntries.class, spIn.getAsString("OBJID"));

			if (StringUtils.equals(islemTipi, EmktConstants.OP_STAT_APPROVE)) {
				emktBrancEnt.setOpStat(EmktConstants.OP_STAT_APPROVE);

				SP spEmktBr = new SP();
				spEmktBr.put("BRANCH_CODE", emktBrancEnt.getBranchCode());
				spEmktBr.put("BRANCH_DESC", emktBrancEnt.getBranchDesc());
				spEmktBr.put("BRANCH_CITY_CODE", emktBrancEnt.getBranchCityCode());
				spEmktBr.put("FUNC_TYPE", emktBrancEnt.getFuncType());

				spEmktBr.setServiceName(MksServiceEnum.KAS_SEND_EMKT_BRANCH_ENTERY);
				spOut = ServiceExecuter.execute(spEmktBr);

			}
			else if (StringUtils.equals(islemTipi, EmktConstants.OP_STAT_CANCEL)) {
				emktBrancEnt.setOpStat(EmktConstants.OP_STAT_CANCEL);
			}
			emktBrancEnt.setAppCanMsgIdOid(spIn.getAsString("MESSAGE_OID"));

			session.update(emktBrancEnt);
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