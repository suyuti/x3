package tr.com.mkk.ksp.account;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.account.orm.PrintMergeRegistry;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * TH112
 * 
 * @author osari
 */
@Component(name = MksComponent.Account)
public class TH112 implements KSPConstants, ErrorConstants {

	/**
	 * ACCOUNT_UPDATE_PRINT_MERGE_REGISTRY
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_PRINT_MERGE_REGISTRY)
	public SP updatePrintMergeRegistry(SP spin) throws KSPException {

		SP spout = new SP();

		Session session = null;

		String objid = spin.getAsString("OBJID");
		String printStat = spin.getAsString("PRINT_STAT");
		String arrivalStat = spin.getAsString("ARRIVAL_STAT");

		try {

			session = HibernateUtil.getSession();
			PrintMergeRegistry printMergeRegistry = session.get(PrintMergeRegistry.class, objid);
			printMergeRegistry.setPrintStat(printStat);
			printMergeRegistry.setArrivalStat(arrivalStat);

			session.update(printMergeRegistry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

}// end class