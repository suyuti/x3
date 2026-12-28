
package tr.com.mkk.ksp.member;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MbrEntFeeNotif;
import tr.com.mkk.ksp.member.orm.MbrEntFeeNotifEntry;

/**
 * @author scelik
 */
@Component(name = MksComponent.Member)
public class TU22 {

	/**
	 * <b>Servis adi: </b>SERVICE_TU22_APPROVE_ENT_FEE_NOTIFS <br>
	 * <b>Amac: </b>Üyelere ait giriş aidat bilgileri onaylanır. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=35127615 <br>
	 * <b>Input:</b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TU22_APPROVE_ENT_FEE_NOTIFS)
	public SP approveMbrEntFeeNotif(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {
			session = HibernateUtil.getSession();

			String mbrIdOid = spIn.getAsString("MBR_ID_OID");
			String type = spIn.getAsString("OP_TYPE");

			if (type.equals(MemberConstants.OP_TYPE_ENTRY)) {
				if (false == MemberUtil.hasMbrEntFeeNotifEntries(mbrIdOid, MemberConstants.OP_STAT_ENTRY, MemberConstants.OP_TYPE_ENTRY)) {
					throw new KSPException(ErrorConstants.TU008_errorCode, "Üyeye ait Tanımlama Giriş durumunda kayıt olmalıdır.");
				}
			}
			else if (type.equals(MemberConstants.OP_TYPE_UPDATE)) {
				if (false == MemberUtil.hasMbrEntFeeNotifEntries(mbrIdOid, MemberConstants.OP_STAT_ENTRY, MemberConstants.OP_TYPE_UPDATE)) {
					throw new KSPException(ErrorConstants.TU009_errorCode, "Üyeye ait Tanımlama Giriş durumunda kayıt olmalıdır.");
				}
			}

			/**
			 * MBR_ENT_FEE_NOTIFS tablosuna kayıt atılır.
			 */
			MbrEntFeeNotif mbrEnt = null;
			if (type.equals(MemberConstants.OP_TYPE_UPDATE)) {
				mbrEnt = session.get(MbrEntFeeNotif.class, spIn.getAsString("MBR_ENT_FEE_NOTIF_OID"));
			}
			else
				mbrEnt = new MbrEntFeeNotif();

			MbrEntFeeNotifEntry mbrEntFeeEntries = session.get(MbrEntFeeNotifEntry.class, spIn.getAsString("OBJID"));
			mbrEntFeeEntries.setApprovalDate(new MKKDateTime().getDateTime());
			mbrEntFeeEntries.setOpStat(MemberConstants.OP_STAT_APPROVE);
			mbrEntFeeEntries.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			mbrEntFeeEntries.setMbrEntFeeNotifOid(null != mbrEnt ? mbrEnt.getObjid() : "");
			session.update(mbrEntFeeEntries);
			session.flush();
			if (null != mbrEnt) {
				mbrEnt.setMbrIdOid(mbrIdOid);
				mbrEnt.setMembershipType(spIn.getAsString("MEMBERSHIP_TYPE"));
				mbrEnt.setPaidCapital(spIn.get("PAID_CAPITAL").toBigDecimal());
				mbrEnt.setMembershipFee(spIn.get("MEMBERSHIP_FEE").toBigDecimal());
				mbrEnt.setMbrIssueClass(mbrEntFeeEntries.getMbrIssueClass());
				session.saveOrUpdate(mbrEnt);
				session.flush();
			}

			/**
			 * Bildirim kaydı atılır.
			 */
			MemberUtil.makeNotification(ErrorConstants._0000_errorCode, "0", spIn.getAsString("MESSAGE_OID"), spIn.getAsString("PURPOSE"),
					spIn.getAsString("SENDER_REFERENCE"), spIn.getAsString("SENDER_MEMBER"), spOut, false, KSPConstants.UYE);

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
	 * <b>Servis adi: </b>SERVICE_TU22_CANCEL_ENT_FEE_NOTIFS <br>
	 * <b>Amac: </b>Üyelere ait giriş aidat bilgileri iptal edilir. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=35127615 <br>
	 * <b>Input:</b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TU22_CANCEL_ENT_FEE_NOTIFS)
	public SP cancelMbrEntFeeNotif(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {
			session = HibernateUtil.getSession();
			String mbrIdOid = spIn.getAsString("MBR_ID_OID");
			String type = spIn.getAsString("OP_TYPE");

			if (type.equals(MemberConstants.OP_TYPE_ENTRY)) {
				if (false == MemberUtil.hasMbrEntFeeNotifEntries(mbrIdOid, MemberConstants.OP_STAT_ENTRY, MemberConstants.OP_TYPE_ENTRY)) {
					throw new KSPException(ErrorConstants.TU008_errorCode, "Üyeye ait Tanımlama Giriş durumunda kayıt olmalıdır.");
				}
			}
			else if (type.equals(MemberConstants.OP_TYPE_UPDATE)) {
				if (false == MemberUtil.hasMbrEntFeeNotifEntries(mbrIdOid, MemberConstants.OP_STAT_ENTRY, MemberConstants.OP_TYPE_UPDATE)) {
					throw new KSPException(ErrorConstants.TU009_errorCode, "Üyeye ait Tanımlama Giriş durumunda kayıt olmalıdır.");
				}
			}

			MbrEntFeeNotifEntry mbrEntFeeEntries = session.get(MbrEntFeeNotifEntry.class, spIn.getAsString("OBJID"));
			mbrEntFeeEntries.setApprovalDate(new MKKDateTime().getDateTime());
			mbrEntFeeEntries.setOpStat(MemberConstants.OP_STAT_CANCEL);
			session.update(mbrEntFeeEntries);
			session.flush();

			/**
			 * Bildirim kaydı atılır.
			 */
			MemberUtil.makeNotification(ErrorConstants._0000_errorCode, "0", spIn.getAsString("MESSAGE_OID"), spIn.getAsString("PURPOSE"),
					spIn.getAsString("SENDER_REFERENCE"), spIn.getAsString("SENDER_MEMBER"), spOut, false, KSPConstants.UYE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}