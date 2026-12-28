package tr.com.mkk.ksp.dibs.oi;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;

@Component(name = MksComponent.Dibs)
public class DB18WS {

	/**
	 * <b>Servis adi: </b>OI_DIBS_OUTGOING_DEPOSITORY <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile dibs giden depo devir işlemi yapılır . <br>
	 * <b>Input: </b> MESSAGE_OID,SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX, MBR_ID, MBR_ACC_NO, INV_ACC_NO, MIC_CODE, ISIN_CODE ADD_DEF_CODE, AS_FLAG, OPER_TYPE, AMOUNT, DESC <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_DIBS_OUTGOING_DEPOSITORY)
	public SP outgoingDepository(SP spIn) throws KSPException {
		try {
			SP privilage = new SP();

			privilage.put("SENDER", spIn.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER));
			privilage.put("TYPE", KSPConstants.DIBS);
			privilage.put("PURPOSE", DIBSConstants.DB_NEW_TRANS_OUTGOING);
			privilage.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER_ID"));
			DIBSUtil.accessControlAskForPrivilageThrowError(privilage);

			spIn.put("PURPOSE", DIBSConstants.DB_NEW_TRANS_OUTGOING);
			spIn.setServiceName(MksServiceEnum.DIBS_DEPODEVIR_PROCESS_DB18);

			SP branchSp = new SP();
			branchSp.put("MEMBER_ID", spIn.getAsString("SENDER_MEMBER_ID"));

			branchSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			branchSp = ServiceExecuter.execute(branchSp);
			if (branchSp.existsAndNotBlank("BANK_BRANCH_CODE_OID"))
				spIn.put("SENDER_BRANCH_CODE", DIBSUtil.call_ACCOUNT_GET_BANK_BRANCH(branchSp.getAsString("BANK_BRANCH_CODE_OID")).getAsString("BANK_BRANCH_CODE"));
			else
				spIn.put("SENDER_BRANCH_CODE", "");

			SP spOut = ServiceExecuter.execute(spIn);

			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}