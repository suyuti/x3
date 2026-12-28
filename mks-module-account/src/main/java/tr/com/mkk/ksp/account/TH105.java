package tr.com.mkk.ksp.account;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.DormantAccount;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Account)
public class TH105 implements KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_DORMANT_ACCOUNT)
	public SP updateDormantAccount(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		String objid  = spIn.getAsString("OBJID");
		String sender = spIn.existsAndNotEmpty("SENDER")  ? spIn.getAsString("SENDER")  : "";
		String fileNo = spIn.existsAndNotEmpty("FILE_NO") ? spIn.getAsString("FILE_NO") : "";
		String opType = spIn.existsAndNotEmpty("OP_TYPE") ? spIn.getAsString("OP_TYPE") : "";

		try {
			Session session = HibernateUtil.getSession();

			DormantAccount dorAcc = session.get(DormantAccount.class, objid);

			if (!sender.isEmpty())
				dorAcc.setSender(sender);

			if (!fileNo.isEmpty())
				dorAcc.setFileNo(fileNo);

			if (!opType.isEmpty())
				dorAcc.setOpType(opType);

			EntityUtil.saveOrUpdateEntity(dorAcc);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}