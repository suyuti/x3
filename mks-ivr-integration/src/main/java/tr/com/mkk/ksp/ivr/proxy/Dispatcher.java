package tr.com.mkk.ksp.ivr.proxy;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.ivr.common.IVRService;
import tr.com.mkk.ksp.ivr.constant.IVRMsgFunctionConstants;
import tr.com.mkk.ksp.ivr.util.ServiceUtil;

/**
 * 
 * Main entry point for all the requests regarding Instruction related tasks
 * from IVR channel. Request is dispatched and directed to actual service by
 * this class
 */
@Component(name = MksComponent.IVRIntegration)
public class Dispatcher implements KSPConstants {
	
	/**
	 * Dispatches and directs given message to the actual servis
	 * 
	 * TH_IVR_DISPATCHER
	 * 
	 * @param spIn Service parameter to be dispatched
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TH_IVR_DISPATCHER)
	public SP thDispatch(SP spIn) throws KSPException {
		String messagePurpose = spIn.getAsString("PURPOSE");

		if (IVRMsgFunctionConstants.ACCOUNT_WS_GET_ACC_IDENTITY_INFO.equals(messagePurpose)) {
			SP spOut = GetAccountIdentityInfoWs.process(spIn);
			return spOut;
		}
		else if (IVRMsgFunctionConstants.ACCOUNT_WS_GET_ADDRESS.equals(messagePurpose)) {
			SP spOut = GetAddressWs.process(spIn);
			return spOut;
		}
		else if (IVRMsgFunctionConstants.ACCOUNT_MEMBER_WS_GET_INFOS.equals(messagePurpose)) {
			SP spOut;

			if (spIn.existsKey("IVR_REFERENCE") || IVRService.hasXmlTag(spIn.getAsString("XML"), "IvrReference")) {
				spOut = IVRService.sendReport(spIn);
			}
			else {
				SP memberInfoSP = new SP();

				spIn.put("ALO_MKK_CODE", IVRService.getXmlValueFromTag(spIn.getAsString("XML"), "AloMKKCode"));

				memberInfoSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS);
				memberInfoSP.putAll(spIn);
				spOut = ServiceExecuter.execute(memberInfoSP);
				spIn.remove("XML");
				spOut.putAll(spIn);
				spOut = IVRService.generateReport(spOut);
			}

			return spOut;
		}
		else if (IVRMsgFunctionConstants.ACCOUNT_WS_UPDATE_INVESTOR_ADDRESS.equals(messagePurpose)) {
			return UpdateInvestorAddressWs.processUpdateInvestorAddressRequest(spIn);
		}
		else if (IVRMsgFunctionConstants.ACCOUNT_WS_CONFIRM_INVESTOR_ADDRESS.equals(messagePurpose)) {
			return ConfirmInvestorAddressWs.processConfirmUpdatedInvestorAddressRequest(spIn);
		}
		else {
			throw new KSPException(ErrorConstants.TM457_errorCode, "Çalistirmak istediginiz mesajin islevi web service olarak tanimlanmamistir");
		}
	}

	/**
	 * Dispatches and directs given message to the actual servis
	 * 
	 * YT_IVR_DISPATCHER
	 * 
	 * @param spIn Service parameter to be dispatched
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YT_IVR_DISPATCHER)
	public SP ytDispatch(SP spIn) throws KSPException {
		String messagePurpose = spIn.getAsString("PURPOSE");

		if (IVRMsgFunctionConstants.ACC_CTRL_WS_AUTH_INV_BY_REGISTRY_NO
				.equals(messagePurpose)) {
			SP spOut = AuthInvByRegistryNoWs.process(spIn);
			return spOut;
		}
		else if (IVRMsgFunctionConstants.ACC_CTRL_WS_AUTH_INV_BY_MEMBER_CODE
				.equals(messagePurpose)) {
			SP spOut = AuthInvByMemberCodeWs.process(spIn);
			return spOut;
		}
		else if (IVRMsgFunctionConstants.ACC_CTRL_WS_CREATE_INV_REG_NO_PASSWD
				.equals(messagePurpose)) {
			SP spOut = CreateInvRegNoPasswdWs.process(spIn);
			return spOut;
		}
		else if (IVRMsgFunctionConstants.ACC_CTRL_WS_CHANGE_INV_REG_NO_PASSWD
				.equals(messagePurpose)) {
			SP spOut = ChangeInvRegNoPasswdWs.process(spIn);
			return spOut;
		}
		else if (IVRMsgFunctionConstants.ACC_CTRL_WS_FORGET_INV_REG_NO_PASSWD
				.equals(messagePurpose)) {
			SP spOut = ForgetInvRegNoPasswdWs.process(spIn);
			return spOut;
		}		
		else {
			throw new KSPException(ErrorConstants.TM457_errorCode, "Çalıştırmak istediğiniz mesajın "
					+ "işlevi web service olarak tanımlanmamıştır");
		}
	}
	
	/**
	 * Dispatches and directs given message to the actual servis
	 * 
	 * YB_IVR_DISPATCHER
	 * 
	 * @param spIn Service parameter to be dispatched
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YB_IVR_DISPATCHER)
	public SP ybDispatch(SP spIn) throws KSPException {
		String messagePurpose = spIn.getAsString("PURPOSE");

		if (IVRMsgFunctionConstants.INV_BLCK_WS_PUT_OR_CANCEL_BLOCKAGE
				.equals(messagePurpose)) {
			SP spOut = PutOrCancelBlockageWs.process(spIn);
			return spOut;
		}
		else if (IVRMsgFunctionConstants.INV_BLCK_WS_PUT_AUTO_BLOCKAGE
				.equals(messagePurpose)) {
			SP spOut = PutAutoBlockageWs.process(spIn);
			return spOut;
		}
		else if (IVRMsgFunctionConstants.INV_BLCK_WS_CANCEL_AUTO_BLOCKAGE
				.equals(messagePurpose)) {
			SP spOut = CancelAutoBlockageWs.process(spIn);
			return spOut;
		}
		else if (IVRMsgFunctionConstants.INV_BLCK_WS_LIST_AUTO_BLOCKAGE_ORDERS
				.equals(messagePurpose)) {
			SP spOut = ListAutoBlockageOrdersWs.process(spIn);
			return spOut;
		}
		else {
			throw new KSPException(ErrorConstants.TM457_errorCode, "Çalıştırmak istediğiniz mesajın "
					+ "işlevi web service olarak tanımlanmamıştır");
		}
	}
	
	/**
	 * Dispatches and directs given message to the actual servis
	 * 
	 * GK_IVR_DISPATCHER
	 * 
	 * @param spIn Service parameter to be dispatched
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.GK_IVR_DISPATCHER)
	public static SP gkDispatch(SP spIn) throws KSPException {
		String messagePurpose = spIn.getAsString("PURPOSE");

		if (IVRMsgFunctionConstants.GEN_ASSM_WS_GET_INFO.equals(messagePurpose)) {
			SP spOut;
			if (spIn.existsKey("IVR_REFERENCE") || IVRService.hasXmlTag(spIn.getAsString("XML"), "IvrReference")) {
				spOut = IVRService.sendReport(spIn);
			}
			else {
				spOut = GetGkInfoWs.process(spIn);
				spIn.remove("XML");
				spOut.putAll(spIn);
				spOut = IVRService.generateReport(spOut);
			}
			return spOut;
		}
		else {
			throw new KSPException(ErrorConstants.TM457_errorCode, "Çalıştırmak istediğiniz mesajın işlevi web service olarak tanımlanmamıştır");
		}
	}
	
	/**
	 * Dispatches and directs given message to the actual servis
	 * 
	 * INS_IVR_DISPATCHER
	 * 
	 * @param spIn Service parameter to be dispatched
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INS_IVR_DISPATCHER)
	public SP insDispatch(SP spIn) throws KSPException {
		String messagePurpose = spIn.getAsString("PURPOSE");
		if (IVRMsgFunctionConstants.INST_WS_GET_INV_BALANCES.equals(messagePurpose)) {
			SP spOut;
			if (spIn.existsKey("IVR_REFERENCE") || IVRService.hasXmlTag(spIn.getAsString("XML"), "IvrReference")) {
				spOut = IVRService.sendReport(spIn);
			}
			else {
				spOut = GetInvBalancesWs.process(spIn);
				spIn.remove("XML");
				spOut.putAll(spIn);
				spOut = IVRService.generateReport(spOut);
			}

			return spOut;
		}
		else if (IVRMsgFunctionConstants.IVR_INST_WS_GET_INV_BALANCES.equals(messagePurpose)) {

			SP spOut = GetIvrInvBalancesWs.process(spIn);

			return spOut;
		}
		else {
			throw new KSPException(ErrorConstants.TM457_errorCode, "Çalıştırmak istediğiniz mesajın işlevi web service olarak tanımlanmamıştır");
		}
	}
	
	/**
	 * Dispatches and directs given message to the actual servis
	 * 
	 * BS_IVR_DISPATCHER
	 * 
	 * @param spIn Service parameter to be dispatched
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BS_IVR_DISPATCHER)
	public SP bsDispatch(SP spIn) throws KSPException {
		String messagePurpose = spIn.getAsString("PURPOSE");
		if (IVRMsgFunctionConstants.REPORT_TEMETTU.equals(messagePurpose) ||
				IVRMsgFunctionConstants.REPORT_SERMAYE.equals(messagePurpose) ||
				IVRMsgFunctionConstants.REPORT_MEMBER_IH.equals(messagePurpose) ||
				IVRMsgFunctionConstants.REPORT_MEMBER_AK.equals(messagePurpose) ||
				IVRMsgFunctionConstants.REPORT_MEMBER_DI.equals(messagePurpose) ||
				IVRMsgFunctionConstants.REPORT_ISIN_STOCK.equals(messagePurpose) ||
				IVRMsgFunctionConstants.REPORT_ISIN_FUND.equals(messagePurpose) ||
				IVRMsgFunctionConstants.REPORT_ISIN_OST.equals(messagePurpose) ||
				IVRMsgFunctionConstants.REPORT_ISIN_DIBS.equals(messagePurpose) ||
				IVRMsgFunctionConstants.REPORT_ISIN_OTHER.equals(messagePurpose) ||
				IVRMsgFunctionConstants.REPORT_GENEL_KURUL.equals(messagePurpose)) {
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.IVR_SEND_NOTIFICATION);
			serviceSP.putAll(spIn);
			SP spOut = ServiceExecuter.execute(serviceSP);
			return spOut;
		}
		else {
			throw new KSPException(ErrorConstants.TM457_errorCode, "Çalıştırmak istediğiniz mesajın "
					+ "işlevi web service olarak tanımlanmamıştır");
		}
	}
	
	/**
	 * Dispatches and directs given message to the actual servis
	 * 
	 * HK_IVR_DISPATCHER
	 * 
	 * @param spIn Service parameter to be dispatched
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HK_IVR_DISPATCHER)
	public SP hkDispatch(SP spIn) throws KSPException {
		String messagePurpose = spIn.getAsString("PURPOSE");

		if (IVRMsgFunctionConstants.RIGHT_USING_WS_GET_RIGHT_USING_INFO
				.equals(messagePurpose)) {
			SP spOut;
			if (spIn.existsKey("IVR_REFERENCE") || IVRService.hasXmlTag(spIn.getAsString("XML"), "IvrReference")) {
				spOut = IVRService.sendReport(spIn);
			}
			else {
				spOut = GetRightUsingInfoWs.process(spIn);
				spIn.remove("XML");
				spOut.putAll(spIn);
				spOut = IVRService.generateReport(spOut);
			}

			return spOut;
		}
		else {
			throw new KSPException(ErrorConstants.TM457_errorCode, "Çalıştırmak istediğiniz mesajın "
					+ "işlevi web service olarak tanımlanmamıştır");
		}
	}

	public static void default_validator(SP inSp) throws KSPException {
	}
	
	/**
	 * <b>Servis adi: </b>TM_IVR_DISPATCHER <br>
	 * <b>Amac: </b>gelen mesajı ilgili servise yönlendiren servistir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>PURPOSE <br>
	 * <b>Output:</b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TM_IVR_DISPATCHER)
	public SP tmDispatch(SP spIn) throws KSPException {
		String messagePurpose = spIn.getAsString("PURPOSE");

		if (IVRMsgFunctionConstants.SEC_WS_GET_INFO
				.equals(messagePurpose)) {
			SP spOut = GetTmInfoWs.process(spIn);
			return spOut;
		}
		else if (IVRMsgFunctionConstants.SEC_WS_GET_INFO_BY_ALOMKKCODE.equals(messagePurpose)) {

			SP spOut;
			if (spIn.existsKey("IVR_REFERENCE") || IVRService.hasXmlTag(spIn.getAsString("XML"), "IvrReference")) {
				spOut = IVRService.sendReport(spIn);
			}
			else {
				spIn.put("ALO_MKK_CODE", IVRService.getXmlValueFromTag(spIn.getAsString("XML"), "AloMKKCode"));

				spOut = ServiceUtil.getIsinInfoByAloMKKCodeForWS(spIn);
				spIn.remove("XML");
				spOut.putAll(spIn);
				spOut = IVRService.generateReport(spOut);
			}
			return spOut;
		}
		else {
			throw new KSPException(ErrorConstants.TM457_errorCode, "Çalıştırmak istediğiniz mesajın "
					+ "işlevi web service olarak tanımlanmamıştır");
		}
	}
}