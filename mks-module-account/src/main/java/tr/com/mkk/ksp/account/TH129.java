package tr.com.mkk.ksp.account;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_CH_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_CH_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;

import java.util.List;

import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.CHMbrCodeUpdate;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Account)
public class TH129 implements KSPConstants, ErrorConstants {

	/**
	 * <b>Servis adi: </b> APPROVE_CH_MBR_CODE_UPDATES <br>
	 * <b>Amac: </b> <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.APPROVE_CH_MBR_CODE_UPDATES)
	public SP processApprove(SP spBag) throws KSPException {

		SP outSP = new SP();
		String msgOID           = spBag.getAsString(PARAM_KEY_MESSAGE_OID);
		String sendMember       = spBag.getAsString(PARAM_KEY_SENDER_MEMBER);
		String userCode         = spBag.getAsString(PARAM_KEY_SENDER);
		String purpose          = spBag.getAsString(PARAM_KEY_PURPOSE);
		String oldPortfolioCode = spBag.getAsString(PARAM_KEY_OLD_CH_MBR_CODE);
		String newPortfolioCode = spBag.getAsString(PARAM_KEY_NEW_CH_MBR_CODE);
		String accClass         = spBag.getAsString(PARAM_KEY_ACC_CLASS);
		String objid            = spBag.getAsString(PARAM_KEY_OBJID);
		String mbrId            = spBag.getAsString(PARAM_KEY_MEMBER_ID);
		
		try {
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, KSPConstants.MKK_CODE, KSPConstants.HESAP, purpose);
			
			if (authBag.isEmpty()) 
				throw new KSPException(MY04_errorCode, "Kullanıcının hesap güncelleme yetkisi olmalıdır.");

			if (accClass.equals(YTRMC_FONU_SKLM_HSB) && AccountUtil.getMbrAccByClassAndCode("", YTRMC_FONU_SKLM_HSB, newPortfolioCode) != null)
				throw new KSPException(Y112_errorCode, "Hesap sınıfı 3 için sistemde bulunan hesaplar arasında ve hesap sınıfı 8 için üyede bulunan hesaplar arasında, aynı yatırım fonu takas üye koduna sahip hesap olmamalıdır");

			if (accClass.equals(YTRM_ORTK_SKLM_HSB) && AccountUtil.getMbrAccByClassAndCode("", YTRM_ORTK_SKLM_HSB, newPortfolioCode) != null)
				throw new KSPException(Y114_errorCode, "Hesap sınıfı 10 için sistemde bulunan hesaplar arasında ve hesap sınıfı 11 için üyede bulunan hesaplar arasında aynı yatırım ortaklığı takas üye koduna sahip hesap olmamalıdır.");

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put(PARAM_KEY_USER_CODE, userCode);
			SP spOut = ServiceExecuter.execute(spService);

			String mbrUserOid = spOut.getAsString(PARAM_KEY_USER_OID);
			
			List<CHMbrCodeUpdate> chMbrCodeUpdateList = AccountUtil.getChMbrCodeUpdates(objid, AccountConstants.OP_STAT_GR);
			
			if (chMbrCodeUpdateList.isEmpty()) 
				throw new KSPException(Y325_errorCode, "Onaylanacak/İptal edilecek kaydın Durumu GR-Giriş olmalıdır.");

			AccountUtil.updateChMbrCodeTVS(objid, oldPortfolioCode, newPortfolioCode, accClass, sendMember, msgOID, mbrUserOid, mbrId);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSP;
	}

	/**
	 * <b>Servis adi: </b> CANCEL_CH_MBR_CODE_UPDATES <br>
	 * <b>Amac: </b> <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CANCEL_CH_MBR_CODE_UPDATES)
	public SP processCancel(SP spBag) throws KSPException {

		SP outSP = new SP();
		String msgOID   = spBag.getAsString(PARAM_KEY_MESSAGE_OID);
		String userCode = spBag.getAsString(PARAM_KEY_SENDER);
		String purpose  = spBag.getAsString(PARAM_KEY_PURPOSE);
		String objid    = spBag.getAsString(PARAM_KEY_OBJID);
		try {
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, KSPConstants.MKK_CODE, KSPConstants.HESAP, purpose);
			
			if (authBag.isEmpty()) 
				throw new KSPException(MY04_errorCode, "Kullanıcının hesap güncelleme yetkisi olmalıdır.");
			
			List<CHMbrCodeUpdate> chMbrCodeUpdateList = AccountUtil.getChMbrCodeUpdates(objid, AccountConstants.OP_STAT_GR);
			
			if (chMbrCodeUpdateList.isEmpty()) 
				throw new KSPException(Y325_errorCode, "Onaylanacak/İptal edilecek kaydın Durumu GR-Giriş olmalıdır.");
			
			for (CHMbrCodeUpdate mcu: chMbrCodeUpdateList) {
				mcu.setOpStat(AccountConstants.OP_STAT_IP);
				mcu.setApprovalDate(new MKKDateTime().getDateTime());
				mcu.setApproveMsgIdOid(msgOID);
				
				EntityUtil.saveOrUpdateEntity(mcu);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSP;
	}
}