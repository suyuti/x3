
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
import tr.com.mkk.ksp.member.orm.MbrEntFeeNotifEntry;

/**
 * @author scelik
 */
@Component(name = MksComponent.Member)
public class TU20 {

	/**
	 * <b>Servis adi: </b>TU20_NEW_ENT_FEE_NOTIFS <br>
	 * <b>Amac: </b>Üyelere ait giriş aidat bilgileri için kayıt atılır. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=35127613 <br>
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
	@MksService(serviceName = MksServiceEnum.TU20_NEW_ENT_FEE_NOTIFS)
	public SP createNewMbrEntFeeNotif(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {
			session = HibernateUtil.getSession();

			String mbrIdOid = spIn.getAsString("MBR_ID_OID");

			if (true == MemberUtil.hasMbrEntFeeNotifEntries(mbrIdOid, MemberConstants.OP_STAT_ENTRY, MemberConstants.OP_TYPE_ENTRY)) {
				throw new KSPException(ErrorConstants.TU006_errorCode, "Üyeye ait Tanımlama Giriş durumunda kayıt olmamalıdır.");
			}

			if (true == MemberUtil.hasMbrEntFeeNotifEntries(mbrIdOid, MemberConstants.OP_STAT_APPROVE, MemberConstants.OP_TYPE_ENTRY)) {
				throw new KSPException(ErrorConstants.TU006_errorCode, "Üyeye ait Tanımlama Onay durumunda kayıt olmamalıdır.");
			}

			/**
			 * MBR_ENT_FEE_NOTIF_ENTRIES tablosuna kayıt atılır.
			 */
			MbrEntFeeNotifEntry mbrEntFeeNotifEntry = new MbrEntFeeNotifEntry();
			mbrEntFeeNotifEntry.setMbrIdOid(spIn.getAsString("MBR_ID_OID"));
			mbrEntFeeNotifEntry.setMembershipType(spIn.getAsString("MEMBERSHIP_TYPE"));
			mbrEntFeeNotifEntry.setPaidCapital(spIn.get("PAID_CAPITAL").toBigDecimal());
			mbrEntFeeNotifEntry.setMembershipFee(spIn.get("MEMBERSHIP_FEE").toBigDecimal());
			mbrEntFeeNotifEntry.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			mbrEntFeeNotifEntry.setEntMbrUsercodeOid(spIn.getAsString("USERCODE_OID"));
			mbrEntFeeNotifEntry.setMbrIssueClass(spIn.getAsString("MBR_ISSUE_CLASS"));
			mbrEntFeeNotifEntry.setOpType(MemberConstants.OP_TYPE_ENTRY);
			mbrEntFeeNotifEntry.setOpStat(MemberConstants.OP_STAT_ENTRY);
			mbrEntFeeNotifEntry.setEntranceDate(new MKKDateTime().getDateTime());
			session.save(mbrEntFeeNotifEntry);
			session.flush();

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
	 * <b>Servis adi: </b>TU20_UPDATE_ENT_FEE_NOTIFS <br>
	 * <b>Amac: </b>Üyelere ait giriş aidat bilgileri için güncelleme giriş kaydı oluşturur. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=35127613 <br>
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
	@MksService(serviceName = MksServiceEnum.TU20_UPDATE_ENT_FEE_NOTIFS)
	public SP updateMbrEntFeeNotif(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {
			session = HibernateUtil.getSession();

			if (true == MemberUtil.hasMbrEntFeeNotifEntries(spIn.getAsString("MBR_ID_OID"), MemberConstants.OP_STAT_ENTRY,
					MemberConstants.OP_TYPE_UPDATE)) {
				throw new KSPException(ErrorConstants.TU007_errorCode, "Üyeye ait Güncelleme Giriş durumunda kayıt olmamalıdır.");
			}

			/**
			 * MBR_EMG_CONTACT_ENTRIES tablosuna kayıt atılır.
			 */
			MbrEntFeeNotifEntry mbrEntFeeNotifEntry = new MbrEntFeeNotifEntry();
			mbrEntFeeNotifEntry.setMbrIdOid(spIn.getAsString("MBR_ID_OID"));
			mbrEntFeeNotifEntry.setMembershipType(spIn.getAsString("MEMBERSHIP_TYPE"));
			mbrEntFeeNotifEntry.setPaidCapital(spIn.get("PAID_CAPITAL").toBigDecimal());
			mbrEntFeeNotifEntry.setMembershipFee(spIn.get("MEMBERSHIP_FEE").toBigDecimal());
			mbrEntFeeNotifEntry.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			mbrEntFeeNotifEntry.setMbrEntFeeNotifOid(spIn.getAsString("MBR_ENT_FEE_OID"));
			mbrEntFeeNotifEntry.setEntMbrUsercodeOid(spIn.getAsString("USERCODE_OID"));
			mbrEntFeeNotifEntry.setMbrIssueClass(spIn.getAsString("MBR_ISSUE_CLASS"));
			mbrEntFeeNotifEntry.setOpType(MemberConstants.OP_TYPE_UPDATE);
			mbrEntFeeNotifEntry.setOpStat(MemberConstants.OP_STAT_ENTRY);
			mbrEntFeeNotifEntry.setEntranceDate(new MKKDateTime().getDateTime());
			session.save(mbrEntFeeNotifEntry);
			session.flush();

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
}