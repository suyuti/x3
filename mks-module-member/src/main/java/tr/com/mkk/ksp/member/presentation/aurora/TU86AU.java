package tr.com.mkk.ksp.member.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CityModel;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.model.CountyModel;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.orm.MbrEmgContact;
import tr.com.mkk.ksp.member.orm.MbrEmgContactEntry;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author scelik
 */
public class TU86AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.TU86_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spIn = new SP();
		String type = inBag.get("PROCESS_TYPE").toString();
		String purpose = "";

		try {

			if (type.equals("APPROVE"))
				purpose = MemberConstants.MSG_PURPOSE_TU86_APPROVE_MBR_EMG_CONTACTS;
			else if (type.equals("CANCEL"))
				purpose = MemberConstants.MSG_PURPOSE_TU86_CANCEL_MBR_EMG_CONTACTS;

			int typeCount = inBag.getSize("LIST");
			boolean selected = false;
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get("LIST", i, "CHK").toString().equals("1")) {
					selected = true;
					break;
				}
				else
					continue;
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			SP spMessage = createMessage(inBag, KSPConstants.UYE, purpose);

			for (int i = 0; i < inBag.getSize("LIST"); i++) {
				if (inBag.get("LIST", i, "CHK").toString().equals("1")) {
					spIn.putAll(spMessage);
					spIn.put("OP_TYPE", inBag.get("OP_TYPE").toString());
					spIn.put("TYPE_FLAG", inBag.get("TYPE_FLAG").toString());
					spIn.put("FIRST_NAME", inBag.get("LIST", i, "FIRST_NAME").toString());
					spIn.put("LAST_NAME", inBag.get("LIST", i, "LAST_NAME").toString());
					spIn.put("TITLE", inBag.get("LIST", i, "TITLE").toString());
					spIn.put("COUNTRY", inBag.get("LIST", i, "COUNTRY_CODE").toString());
					spIn.put("ADDRESS1", inBag.get("LIST", i, "ADDRESS1").toString());
					spIn.put("ADDRESS2", inBag.get("LIST", i, "ADDRESS2").toString());
					spIn.put("ADDRESS3", inBag.get("LIST", i, "ADDRESS3").toString());
					spIn.put("CITY", inBag.get("LIST", i, "CITY_CODE").toString());
					spIn.put("COUNTY", inBag.get("LIST", i, "COUNTY_CODE").toString());
					spIn.put("TEL", inBag.get("LIST", i, "PHONE").toString());
					spIn.put("FAX", inBag.get("LIST", i, "FAX").toString());
					spIn.put("EMAIL", inBag.get("LIST", i, "EMAIL").toString());
					spIn.put("WEB_SITE", inBag.get("LIST", i, "WEB_SITE").toString());
					spIn.put("POSTAL_CODE", inBag.get("LIST", i, "POSTAL_CODE").toString());
					spIn.put("OBJID", inBag.get("LIST", i, "OBJID").toString());
					spIn.put("MBR_EMG_CONTACT_OID", inBag.get("LIST", i, "MBR_EMG_CONTACT_OID").toString());
					spIn.put("MBR_ID_OID", inBag.get("LIST", i, "MBR_ID_OID").toString());

					if (!"".equals(purpose)) {
						if (type.equals("APPROVE"))
							spIn.setServiceName(MksServiceEnum.ACCOUNT_APPROVE_MBR_EMG_CONTACTS_TU86);
						else if (type.equals("CANCEL"))
							spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_MBR_EMG_CONTACTS_TU86);
						ServiceExecuter.execute(spIn);
					}
				}
			}

			createSuccessScreenMessage(outBag, spMessage.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.TU86_GET_MBR_EMG_CONTACT_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_TU86_GET_MBR_EMG_CONTACT_ENTRY_LIST)
 public static CSBag getMbrEmgContactEntrytList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBuffer = new StringBuilder();
			strBuffer.append("select mbrEmg, mbr, usr.mbrUsercode from MbrEmgContactEntry mbrEmg, Member mbr, Message msg, MbrUser usr ");
			strBuffer.append("where mbr.objid=mbrEmg.mbrIdOid ");
			strBuffer.append("and mbrEmg.entMsgIdOid=msg.objid ");
			strBuffer.append("and msg.sdrUsercodeOid=usr.objid ");
			strBuffer.append("and mbrEmg.opType =:opType ");
			strBuffer.append("and mbrEmg.opStat =:opStat ");
			strBuffer.append("and mbrEmg.typeFlag =:typeFlag ");
			if (!StringUtils.equals(inBag.get("MBR_ID").toString(), ""))
				strBuffer.append("and mbr.mbrId =:mbrId ");
			Query<?> query = session.createQuery(strBuffer.toString());
			query.setParameter("opType", inBag.get("OP_TYPE").toString());
			query.setParameter("opStat", MemberConstants.OP_STAT_ENTRY);
			if (!StringUtils.equals(inBag.get("MBR_ID").toString(), ""))
				query.setParameter("mbrId", inBag.get("MBR_ID").toString());

			query.setParameter("typeFlag", MemberConstants.TYPE_FLAG_A);

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				MbrEmgContactEntry mbrEmgContactEntry = (MbrEmgContactEntry) row[0];
				Member mbr = (Member) row[1];
				String userCode = (String) row[2];
				String mbrEmgContactOid = "";
				MbrEmgContact mbrEmgContact = null;
				if ("U".equals(inBag.get("OP_TYPE").toString()) || "C".equals(inBag.get("OP_TYPE").toString())) {
					mbrEmgContactOid = mbrEmgContactEntry.getMbrEmgContactOid();
					mbrEmgContact = session.get(MbrEmgContact.class, mbrEmgContactOid);
				}
				String mbrEmgContactEntryOid = mbrEmgContactEntry.getObjid();
				String eFirstName = null != mbrEmgContactEntry.getFirstName() ? mbrEmgContactEntry.getFirstName() : "";
				String eLastName = null != mbrEmgContactEntry.getLastName() ? mbrEmgContactEntry.getLastName() : "";
				String eTitle = null != mbrEmgContactEntry.getTitle() ? mbrEmgContactEntry.getTitle() : "";
				String eTel = null != mbrEmgContactEntry.getTel() ? mbrEmgContactEntry.getTel() : "";
				String eFax = null != mbrEmgContactEntry.getFax() ? mbrEmgContactEntry.getFax() : "";
				String eAddress1 = null != mbrEmgContactEntry.getAddress1() ? mbrEmgContactEntry.getAddress1() : "";
				String eAddress2 = null != mbrEmgContactEntry.getAddress2() ? mbrEmgContactEntry.getAddress2() : "";
				String eAddress3 = null != mbrEmgContactEntry.getAddress3() ? mbrEmgContactEntry.getAddress3() : "";
				String ePostalCode = null != mbrEmgContactEntry.getPostalCode() ? mbrEmgContactEntry.getPostalCode() : "";
				String eMail = null != mbrEmgContactEntry.getEmail() ? mbrEmgContactEntry.getEmail() : "";
				String eWebSite = null != mbrEmgContactEntry.getWebSite() ? mbrEmgContactEntry.getWebSite() : "";
				String eMbrEmgContactOid = null != mbrEmgContactEntry.getMbrEmgContactOid() ? mbrEmgContactEntry.getMbrEmgContactOid() : "";
				String eMbrIdOid = null != mbrEmgContactEntry.getMbrIdOid() ? mbrEmgContactEntry.getMbrIdOid() : "";
				String eMbrClassDesc = null != mbr.getMemberClass().getMbrClassDesc() ? mbr.getMemberClass().getMbrClassDesc() : "";
				String eMemberType = null != mbr.getMemberType().getMbrTypeDesc() ? mbr.getMemberType().getMbrTypeDesc() : "";
				String eMbrId = null != mbr.getMbrId() ? mbr.getMbrId() : "";
				String eEntryDate = null != mbrEmgContactEntry.getEntryDate()
						? MKKDateTimeUtil.formatAsDateSlash(mbrEmgContactEntry.getEntryDate()) : "";
				String eCountryCode = null != mbrEmgContactEntry.getCountryCode() ? mbrEmgContactEntry.getCountryCode() : "";
				String eCityIdOid = null != mbrEmgContactEntry.getCityIdOId() ? mbrEmgContactEntry.getCityIdOId() : "";
				String eCountyCodeOid = null != mbrEmgContactEntry.getCountyCodeOid() ? mbrEmgContactEntry.getCountyCodeOid() : "";
				String eCountry = null, eCity = null, eCounty = "";
				if (mbrEmgContactEntry.getCountryCode() != null) {
					eCountry = new CountryModel().findByCountryCode(mbrEmgContactEntry.getCountryCode()).getCountryDesc();
					if (mbrEmgContactEntry.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE)) {
						if (mbrEmgContactEntry.getCityIdOId() != null)
							eCity = new CityModel().findByCityCode(mbrEmgContactEntry.getCityIdOId()).getCityDesc();
					}
					if (mbrEmgContactEntry.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE)) {
						if (mbrEmgContactEntry.getCountyCodeOid() != null)
							eCounty = new CountyModel().findCountyByCode(mbrEmgContactEntry.getCountyCodeOid()).getCountyDesc();
					}
				}
				if (!"U".equals(inBag.get("OP_TYPE").toString())) {
					outBag.put("LIST", i, "OBJID", mbrEmgContactEntryOid);
					outBag.put("LIST", i, "FIRST_NAME", eFirstName);
					outBag.put("LIST", i, "LAST_NAME", eLastName);
					outBag.put("LIST", i, "TITLE", eTitle);
					outBag.put("LIST", i, "PHONE", eTel);
					outBag.put("LIST", i, "FAX", eFax);
					outBag.put("LIST", i, "ADDRESS1", eAddress1);
					outBag.put("LIST", i, "ADDRESS2", eAddress2);
					outBag.put("LIST", i, "ADDRESS3", eAddress3);
					outBag.put("LIST", i, "POSTAL_CODE", ePostalCode);
					outBag.put("LIST", i, "EMAIL", eMail);
					outBag.put("LIST", i, "WEB_SITE", eWebSite);
					outBag.put("LIST", i, "MBR_EMG_CONTACT_OID", eMbrEmgContactOid);
					outBag.put("LIST", i, "MBR_ID_OID", eMbrIdOid);
					outBag.put("LIST", i, "MBR_CLASS", eMbrClassDesc);
					outBag.put("LIST", i, "MBR_TYPE", eMemberType);
					outBag.put("LIST", i, "MBR_ID", eMbrId);
					outBag.put("LIST", i, "MBR_USERCODE", userCode);
					outBag.put("LIST", i, "ENTRY_DATE", eEntryDate);
					outBag.put("LIST", i, "COUNTRY", eCountry);
					outBag.put("LIST", i, "COUNTRY_CODE", eCountryCode);
					outBag.put("LIST", i, "CITY", eCity);
					outBag.put("LIST", i, "CITY_CODE", eCityIdOid);
					outBag.put("LIST", i, "COUNTY", eCounty);
					outBag.put("LIST", i, "COUNTY_CODE", eCountyCodeOid);
				}
				else {
					String mFirstName = null != mbrEmgContact.getFirstName() ? mbrEmgContact.getFirstName() : "";
					String mLastName = null != mbrEmgContact.getLastName() ? mbrEmgContact.getLastName() : "";
					String mTitle = null != mbrEmgContact.getTitle() ? mbrEmgContact.getTitle() : "";
					String mTel = null != mbrEmgContact.getTel() ? mbrEmgContact.getTel() : "";
					String mFax = null != mbrEmgContact.getFax() ? mbrEmgContact.getFax() : "";
					String mAddress1 = null != mbrEmgContact.getAddress1() ? mbrEmgContact.getAddress1() : "";
					String mAddress2 = null != mbrEmgContact.getAddress2() ? mbrEmgContact.getAddress2() : "";
					String mAddress3 = null != mbrEmgContact.getAddress3() ? mbrEmgContact.getAddress3() : "";
					String mPostalCode = null != mbrEmgContact.getPostalCode() ? mbrEmgContact.getPostalCode() : "";
					String mMail = null != mbrEmgContact.getEmail() ? mbrEmgContact.getEmail() : "";
					String mWebSite = null != mbrEmgContact.getWebSite() ? mbrEmgContact.getWebSite() : "";
					String mMbrIdOid = null != mbrEmgContact.getMbrIdOid() ? mbrEmgContact.getMbrIdOid() : "";
					String mCountryCode = null != mbrEmgContact.getCountryCode() ? mbrEmgContact.getCountryCode() : "";
					String mCityIdOid = null != mbrEmgContact.getCityIdOId() ? mbrEmgContact.getCityIdOId() : "";
					String mCountyCodeOid = null != mbrEmgContact.getCountyCodeOid() ? mbrEmgContact.getCountyCodeOid() : "";
					String mCountry = null, mCity = null, mCounty = "";
					if (mbrEmgContact.getCountryCode() != null) {
						mCountry = new CountryModel().findByCountryCode(mbrEmgContact.getCountryCode()).getCountryDesc();
						if (mbrEmgContact.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE)) {
							if (mbrEmgContact.getCityIdOId() != null)
								mCity = new CityModel().findByCityCode(mbrEmgContact.getCityIdOId()).getCityDesc();
						}
						if (mbrEmgContact.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE)) {
							if (mbrEmgContact.getCountyCodeOid() != null)
								mCounty = new CountyModel().findCountyByCode(mbrEmgContact.getCountyCodeOid()).getCountyDesc();
						}
					}
					outBag.put("LIST", i, "MBR_ID", eMbrId);
					outBag.put("LIST", i, "MBR_ID_OID", eMbrIdOid);
					outBag.put("LIST", i, "MBR_EMG_CONTACT_OID", eMbrEmgContactOid);
					outBag.put("LIST", i, "MBR_CLASS", eMbrClassDesc);
					outBag.put("LIST", i, "MBR_TYPE", eMemberType);
					outBag.put("LIST", i, "MBR_USERCODE", userCode);
					outBag.put("LIST", i, "ENTRY_DATE", eEntryDate);
					outBag.put("LIST", i, "OBJID", mbrEmgContactEntryOid);
					if (isValueChanged(mFirstName, eFirstName))
						outBag.put("LIST", i, "FIRST_NAME", eFirstName);
					if (isValueChanged(mLastName, eLastName))
						outBag.put("LIST", i, "LAST_NAME", eLastName);
					if (isValueChanged(mTitle, eTitle))
						outBag.put("LIST", i, "TITLE", eTitle);
					if (isValueChanged(mTel, eTel))
						outBag.put("LIST", i, "PHONE", eTel);
					if (isValueChanged(mFax, eFax))
						outBag.put("LIST", i, "FAX", eFax);
					if (isValueChanged(mAddress1, eAddress1))
						outBag.put("LIST", i, "ADDRESS1", eAddress1);
					if (isValueChanged(mAddress2, eAddress2))
						outBag.put("LIST", i, "ADDRESS2", eAddress2);
					if (isValueChanged(mAddress3, eAddress3))
						outBag.put("LIST", i, "ADDRESS3", eAddress3);
					if (isValueChanged(mPostalCode, ePostalCode))
						outBag.put("LIST", i, "POSTAL_CODE", ePostalCode);
					if (isValueChanged(mMail, eMail))
						outBag.put("LIST", i, "EMAIL", eMail);
					if (isValueChanged(mWebSite, eWebSite))
						outBag.put("LIST", i, "WEB_SITE", eWebSite);
					if (isValueChanged(mMbrIdOid, eMbrIdOid))
						outBag.put("LIST", i, "MBR_ID_OID", eMbrIdOid);
					if (isValueChanged(mCountry, eCountry))
						outBag.put("LIST", i, "COUNTRY", eCountry);
					if (isValueChanged(mCountryCode, eCountryCode))
						outBag.put("LIST", i, "COUNTRY_CODE", eCountryCode);
					if (isValueChanged(mCity, eCity))
						outBag.put("LIST", i, "CITY", eCity);
					if (isValueChanged(mCityIdOid, eCityIdOid))
						outBag.put("LIST", i, "CITY_CODE", eCityIdOid);
					if (isValueChanged(mCounty, eCounty))
						outBag.put("LIST", i, "COUNTY", eCounty);
					if (isValueChanged(mCountyCodeOid, eCountyCodeOid))
						outBag.put("LIST", i, "COUNTY_CODE", eCountyCodeOid);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.TU86_GET_MBR_EMG_CONTACT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_TU86_GET_MBR_EMG_CONTACT_LIST)
 public static CSBag getMbrEmgContactList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		String country = "";
		String city = "";
		String county = "";
		try {
			session = HibernateUtil.getSession();

			MbrEmgContact mbrEmgContact = session.get(MbrEmgContact.class, inBag.get("MBR_EMG_CONTACT_OID").toString());
			Member mbr = session.get(Member.class, inBag.get("MBR_ID_OID").toString());
			outBag.put("LIST", 0, "OBJID", null != mbrEmgContact.getObjid() ? mbrEmgContact.getObjid() : "");
			outBag.put("LIST", 0, "FIRST_NAME", null != mbrEmgContact.getFirstName() ? mbrEmgContact.getFirstName() : "");
			outBag.put("LIST", 0, "LAST_NAME", null != mbrEmgContact.getLastName() ? mbrEmgContact.getLastName() : "");
			outBag.put("LIST", 0, "TITLE", null != mbrEmgContact.getTitle() ? mbrEmgContact.getTitle() : "");
			outBag.put("LIST", 0, "PHONE", null != mbrEmgContact.getTel() ? mbrEmgContact.getTel() : "");
			outBag.put("LIST", 0, "FAX", null != mbrEmgContact.getFax() ? mbrEmgContact.getFax() : "");
			outBag.put("LIST", 0, "ADDRESS1", null != mbrEmgContact.getAddress1() ? mbrEmgContact.getAddress1() : "");
			outBag.put("LIST", 0, "ADDRESS2", null != mbrEmgContact.getAddress2() ? mbrEmgContact.getAddress2() : "");
			outBag.put("LIST", 0, "ADDRESS3", null != mbrEmgContact.getAddress3() ? mbrEmgContact.getAddress3() : "");
			outBag.put("LIST", 0, "POSTAL_CODE", null != mbrEmgContact.getPostalCode() ? mbrEmgContact.getPostalCode() : "");
			outBag.put("LIST", 0, "EMAIL", null != mbrEmgContact.getEmail() ? mbrEmgContact.getEmail() : "");
			outBag.put("LIST", 0, "WEB_SITE", null != mbrEmgContact.getWebSite() ? mbrEmgContact.getWebSite() : "");
			outBag.put("LIST", 0, "MBR_ID_OID", null != mbrEmgContact.getMbrIdOid() ? mbrEmgContact.getMbrIdOid() : "");
			outBag.put("LIST", 0, "MBR_CLASS", null != mbr.getMemberClass().getMbrClassDesc() ? mbr.getMemberClass().getMbrClassDesc() : "");
			outBag.put("LIST", 0, "MBR_TYPE", null != mbr.getMemberType().getMbrTypeDesc() ? mbr.getMemberType().getMbrTypeDesc() : "");
			outBag.put("LIST", 0, "MBR_ID", null != mbr.getMbrId() ? mbr.getMbrId() : "");

			if (mbrEmgContact.getCountryCode() != null) {
				country = new CountryModel().findByCountryCode(mbrEmgContact.getCountryCode()).getCountryDesc();
				outBag.put("LIST", 0, "COUNTRY", country);
				outBag.put("LIST", 0, "COUNTRY_CODE", mbrEmgContact.getCountryCode());

				if (mbrEmgContact.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE)) {
					if (mbrEmgContact.getCityIdOId() != null) {
						city = new CityModel().findByCityCode(mbrEmgContact.getCityIdOId()).getCityDesc();
						outBag.put("LIST", 0, "CITY", city);
						outBag.put("LIST", 0, "CITY_CODE", mbrEmgContact.getCityIdOId());
					}
				}
				if (mbrEmgContact.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE)) {
					if (mbrEmgContact.getCountyCodeOid() != null) {
						county = new CountyModel().findCountyByCode(mbrEmgContact.getCountyCodeOid()).getCountyDesc();
						outBag.put("LIST", 0, "COUNTY", county);
						outBag.put("LIST", 0, "COUNTY_CODE", mbrEmgContact.getCountyCodeOid());
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * Girilen eski ve yeni bilgilerin birbirleriyle eşit olup olmadığını kontrol eder.
	 * 
	 * @param oldValue mevcut olan değer
	 * @param newValue yeni girilen değer
	 * @return birbirlerinden farklıysa <code>true</code>, birbirleriyle aynıysa <code>false</code> döner.
	 */
	private static boolean isValueChanged(Object oldValue, Object newValue) {
		if ((null != oldValue && !oldValue.equals(newValue)) ||
				(null != newValue && !newValue.equals(oldValue))) {
			return true;
		}
		return false;
	}

}
