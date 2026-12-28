package tr.com.mkk.ksp.pon;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PromotionDef;

/**
 * Promosyon talep giriş / silme işlemlerinin gerçekleştirildiği sınıftır.
 */
@Component(name = MksComponent.Pon)
public class HA34 {
	/**
	 * <b>Servis adi: </b>PON_HA34_PROMOTION_CONFIRM_OPERATION <br>
	 * <b>Amac: </b>Promosyon talep onay işlemini gerçekleştiren servis.
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_HA34_PROMOTION_CONFIRM_OPERATION)
	public SP promotionConfirmOperation(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		String purpose = "";
		String proRef = "";

		try {

			session = HibernateUtil.getSession();
			proRef = spIn.getAsString("PROMOTION_REFERENCE");

			SP privilage = new SP();
			purpose = spIn.getAsString("PURPOSE");
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", purpose);
			privilage.put("MBR_ID", spIn.getAsString("ISSUER_MBR_ID"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			PromotionDef proDef = session.get(PromotionDef.class, spIn.get("OBJID").toString());

			if (!proDef.getOpStat().equals("IG") && !proDef.getOpStat().equals("GG") && !proDef.getOpStat().equals("SG")) {
				throw new KSPException(ErrorConstants.HA29_errorCode, "Onaylanacak/İptal edilecek kayıt Giriş durumunda olmalıdır.");
			}

			if (purpose.equals(PonConstants.PURPOSE_CONFIRM_PROMOTION_DEF)) {

				if (proDef.getOpStat().equals("IG")) {
					proDef.setOpStat("IO");
				}
				else if (proDef.getOpStat().equals("GG")) {

					PromotionDef proDefOld = PonUtil.getPromotionDef(proRef, "IO");
					proDefOld.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(proDefOld);

					proDef.setOpStat("IO");

				}
				else if (proDef.getOpStat().equals("SG")) {

					PromotionDef proDefOld = PonUtil.getPromotionDef(proRef, "IO");
					proDefOld.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(proDefOld);

					proDef.setOpStat("SO");
				}

				proDef.setConfirmMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				session.update(proDef);

			}
			else if (purpose.equals(PonConstants.PURPOSE_CANCEL_PROMOTION_DEF)) {

				proDef.setOpStat("IP");
				proDef.setConfirmMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				session.update(proDef);
			}

			session.flush();

			PonUtil.call_NOTIFICATION(spIn, PonConstants.ORDER_INDEX, ErrorConstants._0000_errorCode, "", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}