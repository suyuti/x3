package tr.com.mkk.ksp.fop;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopNotifParam;
import tr.com.mkk.ksp.fop.orm.FopNotifParamEntry;

/**
 * @author scelik
 */
@Component(name = MksComponent.Fop)
public class KTE28 {

	/**
	 * <b>Servis adi: </b>SERVICE_FOP_PARAMETERS_APPROVE <br>
	 * <b>Amac: </b>Kıymet Transfer Eşleştirme Parametresinin onaylanmasını
	 * sağlar. <br>
	 * <b>Spec: </b>
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=30212365 <br>
	 * <b>Input:</b>mbr_id, <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.FOP_PARAMETERS_APPROVE)
	public SP fopParameterApprove(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {
			session = HibernateUtil.getSession();

			String mbrId = spIn.getAsString("MBR_ID");

			String mbrIdOid = null;
			SP mbrIdSP = FopUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
			if (mbrIdSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdSP.getAsString("MBR_OID");


			if (false == FopUtil.controlFopNotifParamEntry(mbrIdOid, KSPConstants.FOP_OPSTAT_GIRIS)) {
				throw new KSPException(ErrorConstants.KTE20_errorCode, "Onaylanacak veya iptal edilecek kayıt giriş durumunda olmalıdır.");
			}

			FopNotifParamEntry fopNotifParamEntry = session.get(FopNotifParamEntry.class,
					spIn.getAsString("FOP_NOTIF_PARAM_ENTRY_OID"));

			if (fopNotifParamEntry.getMt535().equals("1") && FopUtil.call_ACCOUNT_GET_MEMBER(mbrId, "").getAsString("MT535").equals(KSPConstants.HAYIR)) {
				throw new KSPException(ErrorConstants.KTE70_errorCode,
						"MT535 bildirimi almak için, ilgili üyenin MT535 Taahhütnamesi olması gerekmektedir.");
			}

			fopNotifParamEntry.setOpStat(KSPConstants.FOP_OPSTAT_GIRIS_ONAY);
			fopNotifParamEntry.setAppCancMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			session.update(fopNotifParamEntry);

			FopNotifParam fopNotifParam = session.get(FopNotifParam.class, spIn.getAsString("FOP_NOTIF_PARAM_OID"));
			fopNotifParam.setMbrIdOid(mbrIdOid);
			fopNotifParam.setMt548(spIn.getAsString("MT548"));
			fopNotifParam.setMt578(spIn.getAsString("MT578"));
			fopNotifParam.setMt564(spIn.getAsString("MT564"));
			fopNotifParam.setMt567(spIn.getAsString("MT567"));
			fopNotifParam.setMt544mt546(spIn.getAsString("MT544_MT546"));
			fopNotifParam.setMt535(fopNotifParamEntry.getMt535());
			fopNotifParam.setMt545mt547(fopNotifParamEntry.getMt545mt547());
			fopNotifParam.setMt548insideOp(fopNotifParamEntry.getMt548insideOp());
			fopNotifParam.setMt578insideOp(fopNotifParamEntry.getMt578insideOp());
			fopNotifParam.setMt544mt546insideOp(fopNotifParamEntry.getMt544mt546insideOp());
			fopNotifParam.setUserAuthFlag(spIn.getAsString("USER_AUTH_FLAG"));
			session.update(fopNotifParam);
			session.flush();

			/**
			 * Bildirim kaydı atılır.
			 */
			FopUtil.call_NOTIFICATION(spIn, "0", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_FOP_PARAMETERS_CANCEL <br>
	 * <b>Amac: </b>Kıymet Transfer Eşleştirme Parametresinin iptalini sağlar.
	 * <br>
	 * <b>Spec: </b>
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=30212365 <br>
	 * <b>Input:</b>mbr_id, <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.FOP_PARAMETERS_CANCEL)
	public SP fopParameterCancel(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {
			session = HibernateUtil.getSession();

			String mbrId = spIn.getAsString("MBR_ID");

			String mbrIdOid = null;
			SP mbrIdSP = FopUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
			if (mbrIdSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdSP.getAsString("MBR_OID");

			if (false == FopUtil.controlFopNotifParamEntry(mbrIdOid, KSPConstants.FOP_OPSTAT_GIRIS)) {
				throw new KSPException(ErrorConstants.KTE20_errorCode, "Onaylanacak veya iptal edilecek kayıt giriş durumunda olmalıdır.");
			}

			if ("".equals(FopUtil.getMbrBicCode(mbrIdOid, KSPConstants.BIC_CODE_CENTER))) {
				throw new KSPException(ErrorConstants.KTE68_errorCode,
						"Swift bildirimi almak için ilgili üyeye ait merkez bic kodu tanımlı olmalıdır.");
			}

			FopNotifParamEntry fopNotifParamEntry = session.get(FopNotifParamEntry.class,
					spIn.getAsString("FOP_NOTIF_PARAM_ENTRY_OID"));
			fopNotifParamEntry.setOpStat(KSPConstants.FOP_OPSTAT_IPTAL_ONAY);
			fopNotifParamEntry.setAppCancMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			session.update(fopNotifParamEntry);
			session.flush();

			/**
			 * Bildirim kaydı atılır.
			 */
			FopUtil.call_NOTIFICATION(spIn, "0", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

}