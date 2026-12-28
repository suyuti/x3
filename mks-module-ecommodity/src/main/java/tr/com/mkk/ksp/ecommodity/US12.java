package tr.com.mkk.ksp.ecommodity;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.orm.ECBranch;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchUserAuth;

@Component(name = MksComponent.Ecommodity)
public class US12 {
	
	@MksService(serviceName = MksServiceEnum.SERVICE_US12_ADD_BRANCH_USER_AUTH)
	public SP addBranchUserAuth(SP spIn) throws KSPException {
		try {
			String userCode   = spIn.getAsString("USER_CODE");
			String branchCode = spIn.getAsString("BRANCH_CODE");
			
			Session session = HibernateUtil.getSession();
			
			ECBranchUserAuth auth = new ECBranchUserAuth();
			auth.setEcBranch(getBranch(branchCode));
			auth.setMbrUser(new MbrUserModel().findMbrUserByMbrUsercode(userCode));
			auth.setOpStat(USConstants.ONAY);
			auth.setOpMbrUserOid(CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_OID).toString());
			session.save(auth);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_US12_REMOVE_BRANCH_USER_AUTH)
	public SP removeBranchUserAuth(SP spIn) throws KSPException {
		try {
			String authOid = spIn.getAsString("AUTH_OID");

			Session session = HibernateUtil.getSession();

			ECBranchUserAuth branchUserAuth = session.get(ECBranchUserAuth.class, authOid);
			branchUserAuth.setOpStat(KSPConstants.OP_STAT_IPTAL);
			session.update(branchUserAuth);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	@SuppressWarnings("unchecked")
	private static ECBranch getBranch(String branchCode) throws KSPException {
		try {
			Query<ECBranch> branchQuery = HibernateUtil.getSession().createQuery("select branch from ECBranch branch where branch.branchCode = :branchCode");
			branchQuery.setParameter("branchCode", branchCode);
			List<ECBranch> branchList = branchQuery.list();
			if(!branchList.isEmpty())
				return branchList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}