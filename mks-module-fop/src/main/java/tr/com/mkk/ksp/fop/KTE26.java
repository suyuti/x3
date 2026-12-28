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
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopNotifParamEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author scelik
 */
@Component(name = MksComponent.Fop)
public class KTE26 {

	/**
	 * <b>Servis adi: </b>SERVICE_FOP_PARAMETERS_UPDATE <br>
	 * <b>Amac: </b>Kıymet Transfer Eşleştirme Parametre güncellenmesini sağlar. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=30212365 <br>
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
	@MksService(serviceName = MksServiceEnum.FOP_PARAMETERS_UPDATE)
	public SP fopParameterUpdate(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {
			session = HibernateUtil.getSession();

			String mbrId = spIn.getAsString("MBR_ID");

			String mbrIdOid = null;
			SP mbrIdSP = FopUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
			if (mbrIdSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdSP.getAsString("MBR_OID");

			if (true == FopUtil.controlFopNotifParamEntry(mbrIdOid, KSPConstants.FOP_OPSTAT_GIRIS)) {
				throw new KSPException(ErrorConstants.KTE21_errorCode, "Üyeye ait giriş durumunda kayıt olmamalıdır.");
			}

			if ("".equals(FopUtil.getMbrBicCode(mbrIdOid, KSPConstants.BIC_CODE_CENTER))) {
				throw new KSPException(ErrorConstants.KTE68_errorCode,
						"Swift bildirimi almak için ilgili üyeye ait merkez bic kodu tanımlı olmalıdır.");
			}

			if (spIn.getAsString("MT535").equals("1") && FopUtil.call_ACCOUNT_GET_MEMBER(mbrId, "").getAsString("MT535").equals(KSPConstants.HAYIR)) {
				throw new KSPException(ErrorConstants.KTE70_errorCode,
						"MT535 bildirimi almak için, ilgili üyenin MT535 Taahhütnamesi olması gerekmektedir.");
			}

			/**
			 * FOP_NOTIF_PARAM_ENTRIES tablosuna kayıt atılır.
			 */
			FopNotifParamEntry fopNotifParamEntry = new FopNotifParamEntry();
			fopNotifParamEntry.setMbrIdOid(mbrIdOid);
			fopNotifParamEntry.setMt548(spIn.getAsString("MT548"));
			fopNotifParamEntry.setMt578(spIn.getAsString("MT578"));
			fopNotifParamEntry.setMt564(spIn.getAsString("MT564"));
			fopNotifParamEntry.setMt567(spIn.getAsString("MT567"));
			fopNotifParamEntry.setMt544mt546(spIn.getAsString("MT544_MT546"));
			fopNotifParamEntry.setMt545mt547(spIn.getAsString("MT545_MT547"));
			fopNotifParamEntry.setMt535(spIn.getAsString("MT535"));

			fopNotifParamEntry.setMt548insideOp(FopUtil.getInsiderOpNotifParam(spIn.getAsString("NO_MT548_INSIDER_OP")));
			fopNotifParamEntry.setMt578insideOp(FopUtil.getInsiderOpNotifParam(spIn.getAsString("NO_MT578_INSIDER_OP")));
			fopNotifParamEntry.setMt544mt546insideOp(FopUtil.getInsiderOpNotifParam(spIn.getAsString("NO_MT544_MT546_INSIDER_OP")));

			fopNotifParamEntry.setUserAuthFlag(spIn.getAsString("USER_AUTH_FLAG"));
			fopNotifParamEntry.setFopNotifParamOid(spIn.getAsString("OBJID"));
			fopNotifParamEntry.setEntMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			fopNotifParamEntry.setOpStat(KSPConstants.FOP_OPSTAT_GIRIS);
			session.save(fopNotifParamEntry);
			session.flush();
			if (!spIn.get("USER_AUTH_FLAG").toBoolean()) {
				// otomatik onay işlemi
				try {

					SP privilage = new SP();
					privilage.put("USER_CODE", spIn.getAsString("SENDER"));
					privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
					privilage.put("MSG_PURPOSE", FopConstants.PURPOSE_PARAMETER_APPROVE);
					privilage.put("MBR_ID", spIn.getAsString("MBR_ID"));
					FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
					SP SPOnay = new SP();
					SPOnay.putAll(spIn);
					SPOnay.put("FOP_NOTIF_PARAM_ENTRY_OID", fopNotifParamEntry.getObjid());
					SPOnay.put("FOP_NOTIF_PARAM_OID", fopNotifParamEntry.getFopNotifParamOid());
					SPOnay.setServiceName(MksServiceEnum.FOP_PARAMETERS_APPROVE);
					ServiceExecuter.execute(SPOnay);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}
			}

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