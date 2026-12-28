package tr.com.mkk.ksp.redemption;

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
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.DibsPaymentPolicy;
import tr.com.mkk.ksp.securities.orm.SecType;

/**
 * @author merden
 *
 */
@Component(name = MksComponent.Redemption)
public class IK58 {

	/**
	 * <b>Servis adi: </b>DIBS_ITFA_IK58_PROCESS <br>
	 * <b>Amac: </b>İtfa Kupon Ödeme Politikası Süreci <br>
	 * <b>Spec: </b>
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=36569092 <br>
	 * <b>Input: </b>ISSUER_MBR_ID, OBJID, PURPOSE <br>
	 * <b>Output:
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK58_PROCESS)
	public SP process_IK58(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();

			SP notifSP = new SP();
			String purpose = spin.getAsString("PURPOSE");
			String issuerMbrOid = RedemptionUtil.call_ACCOUNT_GET_MEMBER(spin.getAsString("ISSUER_MBR_ID"), "").getAsString("MBR_OID");
			String forMbrOid = null;
			String secTypeCodeOid = null;
			if (purpose.equals(RedemptionConstants.PURPOSE_IK58_NEW) || purpose.equals(RedemptionConstants.PURPOSE_IK58_DELETE)) {
				DibsPaymentPolicy dpp = new DibsPaymentPolicy();
				dpp.setEntryMsgOid(spin.getAsString("MESSAGE_OID"));
				dpp.setIssuerOid(issuerMbrOid);

				if (purpose.equals(RedemptionConstants.PURPOSE_IK58_NEW)) {
					forMbrOid = RedemptionUtil.call_ACCOUNT_GET_MEMBER(spin.getAsString("FOR_MBR_ID"), "").getAsString("MBR_OID");
					if (spin.existsAndNotBlank("SEC_TYPE_CODE")) {
						secTypeCodeOid = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE).put("SEC_CODE", spin.getAsString("SEC_TYPE_CODE")))
								.getAsString("SEC_TYPE_OID");
					}

					if (RedemptionUtil.getPolicy(issuerMbrOid, forMbrOid, secTypeCodeOid, RedemptionConstants.OP_STAT_GIRIS) != null)
						throw new KSPException(ErrorConstants.IK68_errorCode);

					if (RedemptionUtil.getPolicy(issuerMbrOid, forMbrOid, secTypeCodeOid, RedemptionConstants.OP_STAT_KABUL_ONAY) != null)
						throw new KSPException(ErrorConstants.IK69_errorCode);
					dpp.setMbrOid(forMbrOid);
					dpp.setOpStat(RedemptionConstants.OP_STAT_GIRIS);
					SecType secType = null;
					if (secTypeCodeOid != null) {
						secType = session.get(SecType.class, secTypeCodeOid);
						dpp.setSecType(secType);
					}
				}
				else {
					DibsPaymentPolicy existDpp = session.get(DibsPaymentPolicy.class, spin.getAsString("OBJID"));
					forMbrOid = existDpp.getMbrOid();
					secTypeCodeOid = (existDpp.getSecType() == null) ? null : existDpp.getSecType().getObjid();
					if (!(existDpp.getOpStat().equals(RedemptionConstants.OP_STAT_KABUL_ONAY)
							&& existDpp.getRecordStatus().equals(KSPConstants.STATUS_ACTIVE)))
						throw new KSPException(ErrorConstants.IK70_errorCode);
					if (RedemptionUtil.getPolicy(issuerMbrOid, forMbrOid, secTypeCodeOid, RedemptionConstants.OP_STAT_SILME_GIRIS) != null)
						throw new KSPException(ErrorConstants.IK71_errorCode);
					dpp.setIssuerOid(issuerMbrOid);
					dpp.setMbrOid(forMbrOid);
					dpp.setSecType(existDpp.getSecType());
					dpp.setOpStat(RedemptionConstants.OP_STAT_SILME_GIRIS);
				}
				session.save(dpp);
				session.flush();
				spout.put("OBJID", dpp.getObjid());
			}
			else if (purpose.equals(RedemptionConstants.PURPOSE_IK58_CONFIRM)) {
				DibsPaymentPolicy dpp = session.get(DibsPaymentPolicy.class, spin.getAsString("OBJID"));
				forMbrOid = dpp.getMbrOid();
				secTypeCodeOid = (dpp.getSecType() == null) ? null : dpp.getSecType().getObjid();
				dpp.setConfirmMsgOid(spin.getAsString("MESSAGE_OID"));
				if (dpp.getOpStat().equals(RedemptionConstants.OP_STAT_GIRIS)) {
					if (RedemptionUtil.getPolicy(dpp.getIssuerOid(), dpp.getMbrOid(), secTypeCodeOid, RedemptionConstants.OP_STAT_KABUL_ONAY) != null)
						throw new KSPException(ErrorConstants.IK73_errorCode);
					dpp.setOpStat(RedemptionConstants.OP_STAT_KABUL_ONAY);
				}
				else if (dpp.getOpStat().equals(RedemptionConstants.OP_STAT_SILME_GIRIS)) {
					dpp.setOpStat(RedemptionConstants.OP_STAT_SILME_ONAY);
					DibsPaymentPolicy existDpp = RedemptionUtil.getPolicy(dpp.getIssuerOid(), dpp.getMbrOid(), secTypeCodeOid,
							RedemptionConstants.OP_STAT_KABUL_ONAY);
					existDpp.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(existDpp);
					session.flush();
				}
				else {
					throw new KSPException(ErrorConstants.IK72_errorCode);
				}
				Member issuerMember = session.get(Member.class, dpp.getIssuerOid());
				Member member = session.get(Member.class, dpp.getMbrOid());
				notifSP.put("UYGULAYAN_UYE", issuerMember.getMbrId());
				notifSP.put("UYGULAYAN_UYE_UNVANI", issuerMember.getTitle());
				notifSP.put("ODEME_YAPILMAYACAK_UYE", member.getMbrId());
				notifSP.put("ODEME_YAPILMAYACAK_UYE_UNVANI", member.getTitle());
				notifSP.put("KIYMET_TIPI", dpp.getSecType().getSecTypeCode());
				notifSP.put("KIYMET_TIPI_ACIKLAMASI", dpp.getSecType().getSecTypeDesc());
				notifSP.put("ISLEM_TURU", dpp.getOpStat());

				session.update(dpp);
				session.flush();
			}
			else if (purpose.equals(RedemptionConstants.PURPOSE_IK58_CANCEL)) {
				DibsPaymentPolicy dpp = session.get(DibsPaymentPolicy.class, spin.getAsString("OBJID"));
				forMbrOid = dpp.getMbrOid();
				dpp.setConfirmMsgOid(spin.getAsString("MESSAGE_OID"));
				if (dpp.getOpStat().equals(RedemptionConstants.OP_STAT_GIRIS)) {
					dpp.setOpStat(RedemptionConstants.OP_STAT_GIRIS_IPTAL);
				}
				else if (dpp.getOpStat().equals(RedemptionConstants.OP_STAT_SILME_GIRIS)) {
					dpp.setOpStat(RedemptionConstants.OP_STAT_SILME_IPTAL);
				}
				else {
					throw new KSPException(ErrorConstants.IK72_errorCode);
				}
				Member issuerMember = session.get(Member.class, dpp.getIssuerOid());
				Member member = session.get(Member.class, dpp.getMbrOid());
				notifSP.put("UYGULAYAN_UYE", issuerMember.getMbrId());
				notifSP.put("UYGULAYAN_UYE_UNVANI", issuerMember.getTitle());
				notifSP.put("ODEME_YAPILMAYACAK_UYE", member.getMbrId());
				notifSP.put("ODEME_YAPILMAYACAK_UYE_UNVANI", member.getTitle());
				notifSP.put("KIYMET_TIPI", dpp.getSecType().getSecTypeCode());
				notifSP.put("KIYMET_TIPI_ACIKLAMASI", dpp.getSecType().getSecTypeDesc());
				notifSP.put("ISLEM_TURU", dpp.getOpStat());
				session.update(dpp);
				session.flush();
			}

			spin.put("ISSUER_MBR_ID_OID", issuerMbrOid);
			spin.put("FOR_MBR_ID_OID", forMbrOid);
			spin.putAll(notifSP);

			RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

}