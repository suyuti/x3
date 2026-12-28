
package tr.com.mkk.ksp.member.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.model.CityModel;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.model.CountyModel;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.orm.MbrEmgContact;

/**
 * @author scelik
 */
public class TU84AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.TU84_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_TU84_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spIn = new SP();
		String type = inBag.get("PROCESS_TYPE").toString();
		String purpose = "";

		try {

			if (type.equals("SAVE")) {
				purpose = MemberConstants.MSG_PURPOSE_TU84_NEW_MBR_EMG_CONTACTS;
			}
			else if (type.equals("UPDATE")) {
				purpose = MemberConstants.MSG_PURPOSE_TU84_UPDATE_MBR_EMG_CONTACTS;
			}
			else if (type.equals("DELETE")) {
				purpose = MemberConstants.MSG_PURPOSE_TU84_DELETE_MBR_EMG_CONTACTS;
			}

			SP spMessage = createMessage(inBag, KSPConstants.UYE, purpose);

			spIn.putAll(spMessage);
			spIn.put("MBR_ID", inBag.get("MBR_ID").toString());
			spIn.put("FIRST_NAME", inBag.get("FIRST_NAME").toString());
			spIn.put("LAST_NAME", inBag.get("LAST_NAME").toString());
			spIn.put("TITLE", inBag.get("TITLE").toString());
			spIn.put("COUNTRY", inBag.get("COUNTRY").toString());
			spIn.put("ADDRESS1", inBag.get("ADDRESS1").toString());
			spIn.put("ADDRESS2", inBag.get("ADDRESS2").toString());
			spIn.put("ADDRESS3", inBag.get("ADDRESS3").toString());
			spIn.put("CITY", inBag.get("CITY").toString());
			spIn.put("COUNTY", inBag.get("COUNTY").toString());
			spIn.put("TEL", inBag.get("TEL").toString());
			spIn.put("FAX", inBag.get("FAX").toString());
			spIn.put("EMAIL", inBag.get("EMAIL").toString());
			spIn.put("WEB_SITE", inBag.get("WEB_SITE").toString());
			spIn.put("POSTAL_CODE", inBag.get("POSTAL_CODE").toString());
			spIn.put("TYPE_FLAG", inBag.get("TYPE_FLAG").toString());
			if (inBag.existsBagKey("MBR_EMG_CONTACT_OID"))
				spIn.put("MBR_EMG_CONTACT_OID", inBag.get("MBR_EMG_CONTACT_OID").toString());

			if (!"".equals(purpose)) {
				if (type.equals("SAVE")) {
					spIn.setServiceName(MksServiceEnum.ACCOUNT_NEW_MBR_EMG_CONTACTS_TU84);
				}
				else if (type.equals("UPDATE")) {
					spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_MBR_EMG_CONTACTS_TU84);
				}
				else if (type.equals("DELETE")) {
					spIn.setServiceName(MksServiceEnum.ACCOUNT_DELETE_MBR_EMG_CONTACTS_TU84);
				}
				ServiceExecuter.execute(spIn);
			}

			createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.TU84_GET_MBR_EMG_CONTACT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_TU84_GET_MBR_EMG_CONTACT_LIST)
 public static CSBag getMbrEmgContactList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		String countryDesc = "";
		String city = "";
		String county = "";
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mbrEmg from MbrEmgContact mbrEmg, Member mbr " +
					"where mbr.objid=mbrEmg.mbrIdOid " +
					"and mbr.mbrId =:mbrId " +
					"and mbrEmg.typeFlag =:typeFlag ");
			query.setParameter("mbrId", inBag.get("MBR_ID").toString());
			query.setParameter("typeFlag", MemberConstants.TYPE_FLAG_A);

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MbrEmgContact mbrEmgContact = (MbrEmgContact) list.get(i);
				outBag.put("LIST", i, "OBJID", null != mbrEmgContact.getObjid() ? mbrEmgContact.getObjid() : "");
				outBag.put("LIST", i, "FIRST_NAME", null != mbrEmgContact.getFirstName() ? mbrEmgContact.getFirstName() : "");
				outBag.put("LIST", i, "LAST_NAME", null != mbrEmgContact.getLastName() ? mbrEmgContact.getLastName() : "");
				outBag.put("LIST", i, "TITLE", null != mbrEmgContact.getTitle() ? mbrEmgContact.getTitle() : "");
				outBag.put("LIST", i, "PHONE", null != mbrEmgContact.getTel() ? mbrEmgContact.getTel() : "");
				outBag.put("LIST", i, "FAX", null != mbrEmgContact.getFax() ? mbrEmgContact.getFax() : "");
				outBag.put("LIST", i, "ADDRESS1", null != mbrEmgContact.getAddress1() ? mbrEmgContact.getAddress1() : "");
				outBag.put("LIST", i, "ADDRESS2", null != mbrEmgContact.getAddress2() ? mbrEmgContact.getAddress2() : "");
				outBag.put("LIST", i, "ADDRESS3", null != mbrEmgContact.getAddress3() ? mbrEmgContact.getAddress3() : "");
				outBag.put("LIST", i, "POSTAL_CODE", null != mbrEmgContact.getPostalCode() ? mbrEmgContact.getPostalCode() : "");
				outBag.put("LIST", i, "EMAIL", null != mbrEmgContact.getEmail() ? mbrEmgContact.getEmail() : "");
				outBag.put("LIST", i, "WEB_SITE", null != mbrEmgContact.getWebSite() ? mbrEmgContact.getWebSite() : "");

				Country countryObj = mbrEmgContact.getCountryCode() != null ? new CountryModel().findByCountryCode(mbrEmgContact.getCountryCode()) : null;

				if (countryObj != null) {
					countryDesc = countryObj.getCountryDesc();
					outBag.put("LIST", i, "COUNTRY", countryDesc);
						if (mbrEmgContact.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE) && mbrEmgContact.getCityIdOId() != null) {
								city = new CityModel().findByCityCode(mbrEmgContact.getCityIdOId()).getCityDesc();
								outBag.put("LIST", i, "CITY", city);
						}
						if (mbrEmgContact.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE) && mbrEmgContact.getCountyCodeOid() != null) {
								county = new CountyModel().findCountyByCode(mbrEmgContact.getCountyCodeOid()).getCountyDesc();
								outBag.put("LIST", i, "COUNTY", county);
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
}
