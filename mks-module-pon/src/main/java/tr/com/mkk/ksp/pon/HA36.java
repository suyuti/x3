package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PromotionDef;

/**
 * Promosyon talep giriş / silme işlemlerinin gerçekleştirildiği sınıftır.
 */
@Component(name = MksComponent.Pon)
public class HA36 {

	/**
	 * <b>Servis adi: </b>PON_HA36_PROMOTION_ACCEPT_OPERATION <br>
	 * <b>Amac: </b>Promosyon talep onay işlemini gerçekleştiren servis.
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_HA36_PROMOTION_ACCEPT_OPERATION)
	public SP promotionAcceptOperation(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		String purpose = "";
		String proRef = "";
		String comissionType = "";
		String refuseReason = "";

		try {

			session = HibernateUtil.getSession();
			proRef = spIn.getAsString("PROMOTION_REFERENCE");
			comissionType = spIn.getAsString("COMM_TYPE");
			refuseReason = spIn.getAsString("REFUSE_REASON");

			SP privilage = new SP();
			purpose = spIn.getAsString("PURPOSE");
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", purpose);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			PromotionDef proDef = session.get(PromotionDef.class, spIn.get("OBJID").toString());

			if (purpose.equals(PonConstants.PURPOSE_FIRST_ACCEPT_PD)) {

				if (!proDef.getOpStat().equals("IO")) {
					throw new KSPException(ErrorConstants.HA41_errorCode, "Kabul Giriş yapılacak kayıt IO olmalıdır.");
				}

				if (PonUtil.getPromotionDef(proRef, "GG") != null || PonUtil.getPromotionDef(proRef, "SG") != null) {
					throw new KSPException(ErrorConstants.HA42_errorCode, "Kabul Giriş yapılacak kayda ait güncelleme/silme kaydı olmamalıdır.");
				}
				proDef.setOpStat("KG");
				proDef.setComissionType(comissionType);

			}
			else if (purpose.equals(PonConstants.PURPOSE_FIRST_REFUSE_PD)) {

				if (!proDef.getOpStat().equals("IO")) {
					throw new KSPException(ErrorConstants.HA43_errorCode, "Reddedilecek kayıt İhraççı tarafından onaylanmış olmalıdır.");
				}
				if (PonUtil.getPromotionDef(proRef, "GG") != null || PonUtil.getPromotionDef(proRef, "SG") != null) {
					throw new KSPException(ErrorConstants.HA42_errorCode, "Kabul Giriş/Red yapılacak kayda ait güncelleme/silme kaydı olmamalıdır.");
				}
				proDef.setOpStat("KR");
				proDef.setRefuseReason(refuseReason);

			}
			else if (purpose.equals(PonConstants.PURPOSE_ACCEPT_PD)) {

				if (!(proDef.getOpStat().equals("KG") || proDef.getOpStat().equals("MG"))) {
					throw new KSPException(ErrorConstants.HA44_errorCode, "Kabul Onay yapılacak kayıt KG veya MG durumunda olmaldır.");
				}
				if ("KG".equals(proDef.getOpStat())) {

					session = HibernateUtil.getSession();
					Query<?> query = session.createQuery("select mem from Member as mem " +
					        "where mem.memberClass = '1' ");
					List list = query.list();
					SP sp = new SP(spIn);
					sp.put("ISSUER_TITLE", CacheHelper.getCacheByOid(proDef.getIssuerMbrIdOid(), Member.class).getTitle());
					sp.put("PROMOTION_TYPE", proDef.getPromotionType());
					sp.put("MSG_FUNCTION_OID", new MsgFunctionModel().findByMsgFunction("ACCEPT_PD_MAIL_KG").getObjid());
					sp.put("MBR_ID", KSPConstants.MKK_CODE);
					PonUtil.call_NOTIFICATION(sp, PonConstants.ORDER_INDEX, ErrorConstants._0000_errorCode, "", false);
					sp.put("MBR_ID", CacheHelper.getCacheByOid(proDef.getIssuerMbrIdOid(), Member.class).getMbrId());
					PonUtil.call_NOTIFICATION(sp, PonConstants.ORDER_INDEX, ErrorConstants._0000_errorCode, "", false);
					for (int i = 0; i < list.size(); i++) {
						Member member = (Member) list.get(i);
						sp.put("MBR_ID", member.getMbrId());
						PonUtil.call_NOTIFICATION(sp, PonConstants.ORDER_INDEX, ErrorConstants._0000_errorCode, "", false);
					}

				}
				proDef.setOpStat("KO");

			}
			else if (purpose.equals(PonConstants.PURPOSE_REFUSE_FIRST_ACCEPT_PD)) {

				if (!(proDef.getOpStat().equals("KG") || proDef.getOpStat().equals("MG"))) {
					throw new KSPException(ErrorConstants.HA45_errorCode, "Kabul Onay aşamasında reddedilcek kayıt KG veya MG durumunda olmalıdır.");
				}
				proDef.setOpStat("IO");
				proDef.setComissionType(null);

			}
			else if (purpose.equals(PonConstants.PURPOSE_CONFIRM_REFUSED_PD)) {

				if (!proDef.getOpStat().equals("KR")) {
					throw new KSPException(ErrorConstants.HA46_errorCode, "Onaylanacak kayıt KR durumunda olmalıdır.");
				}
				proDef.setOpStat("IO");

			}
			else if (purpose.equals(PonConstants.PURPOSE_REFUSE_REFUSED_PD)) {

				if (!proDef.getOpStat().equals("KR")) {
					throw new KSPException(ErrorConstants.HA47_errorCode, "Reddedilecek kayıt KR durumunda olmalıdır.");
				}
				proDef.setOpStat("IO");
				proDef.setRefuseReason(null);
			}

			session.update(proDef);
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

	/**
	 * <b>Servis adi: </b>PON_HA36_PROMOTION_ACCEPT_OPERATION <br>
	 * <b>Amac: </b>Promosyon talep onay işlemini gerçekleştiren servis.
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_HA36_PROMOTION_UPDATE_OPERATION)
	public SP processUpdate(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		String purpose = "";
		String comissionType = "";
		try {
			session = HibernateUtil.getSession();
			comissionType = spIn.getAsString("COMM_TYPE");
			SP privilage = new SP();
			purpose = spIn.getAsString("PURPOSE");
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", purpose);
			privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
			PromotionDef proDef = session.get(PromotionDef.class, spIn.get("OBJID").toString());
			if (!proDef.getOpStat().equals(PonConstants.OP_STAT_ACCEPT_CONFIRM)) {
				throw new KSPException(ErrorConstants.HA64_errorCode, "Kabul Giriş yapılacak kayıt KO olmalıdır.");
			}
			proDef.setOpStat(PonConstants.OP_STAT_UPDATE_MKK);
			proDef.setComissionType(comissionType);
			proDef.setRequestStartDate(spIn.getAsString("REQUEST_START_DATE"));
			proDef.setRequestEndDate(spIn.getAsString("REQUEST_END_DATE"));
			proDef.setBonusSdrMbrIdOid(spIn.existsAndNotEmpty("BONUS_SDR_MBR_ID")
					? PonUtil.getMemberSP(spIn.getAsString("BONUS_SDR_MBR_ID"), "").getAsString("MBR_OID") : "");
			proDef.setBonusSdrCsdAccIdOid(spIn.existsAndNotEmpty("BONUS_SDR_ACC_NO") && spIn.existsAndNotEmpty("BONUS_SDR_MBR_ID")
					? PonUtil.getAccount(spIn.getAsString("BONUS_SDR_MBR_ID"), spIn.getAsString("BONUS_SDR_ACC_NO")).getAsString("ACC_OID") : "");
			proDef.setBonusDate(spIn.getAsString("BONUS_DATE"));
			proDef.setBonusRatio(StringUtils.isNotEmpty(spIn.getAsString("BONUS_RATIO")) ? new BigDecimal(spIn.getAsString("BONUS_RATIO")) : null);
			session.update(proDef);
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