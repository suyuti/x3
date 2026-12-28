
package tr.com.mkk.ksp.member;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MbrEmgContact;
import tr.com.mkk.ksp.member.orm.MbrEmgContactEntry;

/**
 * @author scelik
 */
@Component(name = MksComponent.Member)
public class TU86 {

	/**
	 * <b>Servis adi: </b>ACCOUNT_APPROVE_MBR_EMG_CONTACTS_TU86 <br>
	 * <b>Amac: </b>Üyelere ait acil durum irtibat bilgileri onaylanır. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25433150 <br>
	 * <b>Input:</b>mbr_id, first_name, last_name, title, country, address1, address2, address3, city, county, tel, fax, email, web, postal_code <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_APPROVE_MBR_EMG_CONTACTS_TU86)
	public SP approveMbrEmgContact(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			Session session = HibernateUtil.getSession();

			String mbrIdOid = spIn.getAsString("MBR_ID_OID");
			String opType   = spIn.getAsString("OP_TYPE");
			String typeFlag = spIn.getAsString("TYPE_FLAG");

			if (typeFlag.equals(MemberConstants.TYPE_FLAG_A))
				TU84.validateMbrEmgContactEntries(mbrIdOid, opType, true);

			/**
			 * MBR_EMG_CONTACT tablosuna op_type entry ise yeni kayıt atılır op_type update ise kayıt güncellenir.
			 */
			MbrEmgContact mbrEmgContact = null;
			if (opType.equals(MemberConstants.OP_TYPE_UPDATE) || opType.equals(MemberConstants.OP_TYPE_C)) {
				mbrEmgContact = session.get(MbrEmgContact.class, spIn.getAsString("MBR_EMG_CONTACT_OID"));
				if (opType.equals(MemberConstants.OP_TYPE_C))
					mbrEmgContact.setRecordStatus(KSPConstants.STATUS_DELETED);
			}
			else
				mbrEmgContact = new MbrEmgContact();

			MbrEmgContactEntry mbrEmgContactEntries = session.get(MbrEmgContactEntry.class, spIn.getAsString("OBJID"));
			mbrEmgContact.setMbrIdOid(mbrIdOid);
			mbrEmgContact.setTypeFlag(MemberConstants.TYPE_FLAG_A);
			
			if (!spIn.getAsString("FIRST_NAME").equals(""))
				mbrEmgContact.setFirstName(spIn.getAsString("FIRST_NAME"));
			if (!spIn.getAsString("LAST_NAME").equals(""))
				mbrEmgContact.setLastName(spIn.getAsString("LAST_NAME"));
			if (!spIn.getAsString("TITLE").equals(""))
				mbrEmgContact.setTitle(spIn.getAsString("TITLE"));
			if (!spIn.getAsString("COUNTRY").equals(""))
				mbrEmgContact.setCountryCode(spIn.getAsString("COUNTRY"));
			if (!spIn.getAsString("ADDRESS1").equals(""))
				mbrEmgContact.setAddress1(spIn.getAsString("ADDRESS1"));
			if (!spIn.getAsString("ADDRESS2").equals(""))
				mbrEmgContact.setAddress2(spIn.getAsString("ADDRESS2"));
			if (!spIn.getAsString("ADDRESS3").equals(""))
				mbrEmgContact.setAddress3(spIn.getAsString("ADDRESS3"));
			if (!spIn.getAsString("CITY").equals(""))
				mbrEmgContact.setCityIdOId(spIn.getAsString("CITY"));
			if (!spIn.getAsString("COUNTY").equals(""))
				mbrEmgContact.setCountyCodeOid(spIn.getAsString("COUNTY"));
			if (!spIn.getAsString("TEL").equals(""))
				mbrEmgContact.setTel(spIn.getAsString("TEL"));
			if (!spIn.getAsString("FAX").equals(""))
				mbrEmgContact.setFax(spIn.getAsString("FAX"));
			if (!spIn.getAsString("EMAIL").equals(""))
				mbrEmgContact.setEmail(spIn.getAsString("EMAIL"));
			if (!spIn.getAsString("WEB_SITE").equals(""))
				mbrEmgContact.setWebSite(spIn.getAsString("WEB_SITE"));
			if (!spIn.getAsString("POSTAL_CODE").equals(""))
				mbrEmgContact.setPostalCode(spIn.getAsString("POSTAL_CODE"));
			
			session.saveOrUpdate(mbrEmgContact);
			session.flush();

			/**
			 * MBR_EMG_CONTACT_ENTRIES tablosundaki kayıt güncellenir.
			 */
			mbrEmgContactEntries.setApproveDate(new MKKDateTime().getDateTime());
			mbrEmgContactEntries.setOpStat(MemberConstants.OP_STAT_APPROVE);
			mbrEmgContactEntries.setAppMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			mbrEmgContactEntries.setMbrEmgContactOid(mbrEmgContact.getObjid());
			session.update(mbrEmgContactEntries);
			session.flush();

			/**
			 * Bildirim kaydı atılır.
			 */
			MemberUtil.makeNotification(ErrorConstants._0000_errorCode, "0", spIn.getAsString(PARAM_KEY_MESSAGE_OID), spIn.getAsString("PURPOSE"),
					spIn.getAsString("SENDER_REFERENCE"), spIn.getAsString("SENDER_MEMBER"), null, false, "");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_CANCEL_MBR_EMG_CONTACTS_TU86 <br>
	 * <b>Amac: </b>Üyelere ait acil durum irtibat bilgileri iptal edilir. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25433150 <br>
	 * <b>Input:</b>OBJID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_MBR_EMG_CONTACTS_TU86)
	public SP cancelMbrEmgContact(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			Session session = HibernateUtil.getSession();

			/**
			 * MBR_EMG_CONTACT_ENTRIES tablosundaki kayıt güncellenir.
			 */
			MbrEmgContactEntry mbrEmgContactEntries = session.get(MbrEmgContactEntry.class, spIn.getAsString("OBJID"));
			mbrEmgContactEntries.setApproveDate(new MKKDateTime().getDateTime());
			mbrEmgContactEntries.setOpStat(MemberConstants.OP_STAT_CANCEL);
			session.update(mbrEmgContactEntries);
			session.flush();

			/**
			 * Bildirim kaydı atılır.
			 */
			MemberUtil.makeNotification(ErrorConstants._0000_errorCode, "0", spIn.getAsString(PARAM_KEY_MESSAGE_OID), spIn.getAsString("PURPOSE"),
					spIn.getAsString("SENDER_REFERENCE"), spIn.getAsString("SENDER_MEMBER"), null, false, "");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return spOut;
	}
}