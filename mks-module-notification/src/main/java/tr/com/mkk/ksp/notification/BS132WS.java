package tr.com.mkk.ksp.notification;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_MOBILE_TOKEN;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_MOBILE_TOKEN_INFO;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RestService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Notification)
public class BS132WS {
	
	@RestService(allowedChannelNames = KSPConstants.MSG_CHANNEL_ULAK)
	@MksService(serviceName = MksServiceEnum.GET_MOBILE_TOKEN)
	public SP getMobileToken(SP spIn) throws KSPException {
		SP spOut = null;
		try {
			String registryNo = spIn.getAsString(SERVICE_KEY_REGISTRY_NO);

			spOut = getMobileToken(registryNo);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	public static SP getMobileToken(String registryNo) throws KSPException {

		SP spOut = new SP();
		
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select adr.mobileToken               ");
			queryBuilder.append("  from Investor inv, Address adr     ");
			queryBuilder.append(" where inv.objid = adr.registryNoOid ");
			queryBuilder.append("   and adr.mobileToken is not null   ");
			queryBuilder.append("   and inv.registryNo =: registryNo  ");
			
			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REGISTRY_NO, Integer.valueOf(registryNo));

			
			List<String> mobileTokenList = query.list();
			
			if(!mobileTokenList.isEmpty())
				spOut.putTableCell(SERVICE_PARAM_MOBILE_TOKEN_INFO, 0, SERVICE_KEY_MOBILE_TOKEN, mobileTokenList.get(0));
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
}