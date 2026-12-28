package tr.com.mkk.ksp.account.oi;

import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_REGISTRY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Account)
public class TH132WS {

	/**
	 * <b>Servis adi: </b>OI_DEFINE_DELETE_QUALIFIED_INVESTOR
	 * 
	 * @param spIn
	 * @return spOut
	 * @throws KSPException
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_DEFINE_DELETE_QUALIFIED_INVESTOR)
	public SP defineOrDeleteQualifiedInvestor(SP spIn) throws KSPException {
		try {
			String purpose = "";
			String statusCode = "";
			if (spIn.getAsString(KSPQueryParameterConstants.QUERY_PARAM_PROCESS_TYPE).equals(AccountConstants.STAT_EVET)
					|| spIn.getAsString(KSPQueryParameterConstants.QUERY_PARAM_PROCESS_TYPE)
							.equals(AccountConstants.STAT_LIMITED)) {
				purpose = AccountConstants.PURPOSE_NEW_QUALIFY_INVS;
				statusCode = KSPConstants.QUALIFY_INVS_GIRIS;
			}
			else {
				purpose = AccountConstants.PURPOSE_NEW_DELETE_QUALIFY_INVS;
				statusCode = KSPConstants.QUALIFY_INVS_SILME_GIRIS;
			}

			spIn.put(PARAM_KEY_PURPOSE, purpose);
			spIn.put("FROM_OI", "true");
			spIn.put(PARAM_KEY_STATUS_CODE, statusCode);
			spIn.put(PARAM_KEY_MBR_ID, spIn.getAsString(SERVICE_KEY_MEMBER_CODE));
			spIn.put(PARAM_KEY_REG_NO, spIn.getAsString(SERVICE_KEY_REGISTRY_NUMBER));
			
			if (spIn.getAsString(KSPQueryParameterConstants.QUERY_PARAM_PROCESS_TYPE)
					.equals(AccountConstants.STAT_EVET)) {
				spIn.put(KSPParameterConstants.PARAM_KEY_QUALIFICATION_STAT, AccountConstants.STAT_YES);
			} else if (spIn.getAsString(KSPQueryParameterConstants.QUERY_PARAM_PROCESS_TYPE)
					.equals(AccountConstants.STAT_SILME)) {
				spIn.put(KSPParameterConstants.PARAM_KEY_QUALIFICATION_STAT, AccountConstants.STAT_NO);
			} else {
				spIn.put(KSPParameterConstants.PARAM_KEY_QUALIFICATION_STAT, AccountConstants.STAT_LIMITED);
			}
			spIn.setServiceName(MksServiceEnum.ACCOUNT_ENTRY_QUALIFY_INVS);

			SP spOut = ServiceExecuter.execute(spIn);

			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}