package tr.com.mkk.ksp.member.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MbrAuthContacts;
import tr.com.mkk.ksp.member.orm.MbrIPAdresses;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberEntry;

/**
 * @author vdogan TU14 Bilgi Giriş/Güncelleme Ekranı için yazılmış bilgi getiren ve validasyonu yapan sınıftır. 13/03/2008 TU10 ekranından üye bilgilerinin girildiği ve onaylanmış olduğu
 *         varsayılmaktadır.
 */
public class TU16AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.TU16_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		try {
			String purpose = "";
			if (inBag.get("PURPOSE").toString().equals("APPROVE"))
				purpose = MemberConstants.TU16_ONAY_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("CANCEL"))
				purpose = MemberConstants.TU16_CANCEL_PURPOSE;

			String memberCode = "";
			int checkCount = 0;
			for (int n = 0; n < inBag.getSize("LIST"); n++) {
				if ("1".equals(inBag.get("LIST", n, "CHECK").toString())) {
					checkCount++;
					memberCode = inBag.get("LIST", n, "UYE").toString();
				}
			}
			if (checkCount != 1)
				ExceptionHandler.throwCSException("Lütfen işlem yapmak için 1 kayıt seçiniz");
			
			SP message = createMessage(inBag, KSPConstants.UYE, purpose, memberCode);
			SP temp = new SP();
			temp.putAll(message);
			
			
			if (inBag.existsBagKey("LIST_AUTH")) {
				int j = 0;
				for (int n = 0; n < inBag.getSize("LIST_AUTH"); n++) {
					if (!inBag.get("LIST_AUTH", n, "AUTH_CONTACT_OID").toString().equals("")) {
						temp.put("LIST_AUTH", j, "AUTH_CONTACT_OID", inBag.get("LIST_AUTH", n, "AUTH_CONTACT_OID").toString());
						temp.put("LIST_AUTH", j, "REF", inBag.get("LIST_AUTH", n, "REF").toString());
						temp.put("LIST_AUTH", j, "COM_TYPE", inBag.get("LIST_AUTH", n, "COM_TYPE").toString());
						temp.put("LIST_AUTH", j, "EMAIL", inBag.get("LIST_AUTH", n, "EMAIL").toString());
						j++;
					}
				}
			}
			if (inBag.existsBagKey("LIST_IP")) {
				int j = 0;
				for (int n = 0; n < inBag.getSize("LIST_IP"); n++) {
					if (!inBag.get("LIST_IP", n, "OID").toString().equals("")) {
						temp.put("LIST_IP", j, "OID", inBag.get("LIST_IP", n, "OID").toString());
						temp.put("LIST_IP", j, "REF", inBag.get("LIST_IP", n, "REF").toString());
						temp.put("LIST_IP", j, "OP_STAT", inBag.get("LIST_IP", n, "OP_STAT").toString());
						j++;
					}
				}
			}
			boolean isProcess = false;
			StringBuilder msg = new StringBuilder();
			for (int i = 0; i < inBag.getSize("LIST"); i++) {
				if ("1".equals(inBag.get("LIST", i, "CHECK").toString())) {
					temp.put("MBR_ID", inBag.get("LIST", i, "UYE").toString());
					temp.put("TEMP_ADRESS_OID", inBag.get("LIST", i, "TEMP_ADRESS_OID").toString());
					temp.put("MSG_ID_OID", message.getAsString("MESSAGE_OID"));
					temp.put("ISLEM", inBag.get("ISLEM").toString());
					temp.put("USER", inBag.get("USER").toString());

					/*
					 * if (message.getAsString("SENDER_MEMBER").equals(KSPConstants.MKK_CODE)) { // 2. Yetki tanımlanan kullanıcının gönderen üyede // herhangi bir işlemi yapmaya yetkisi olmalıdır.
					 * Hata // Kodu = “MY04” SP pv = new SP(); pv.put("USER_CODE", message.getAsString("SENDER")); pv.put("MBR_ID", inBag.get("LIST", i, "UYE").toString()); pv.put("MSG_TYPE",
					 * message.getAsString("TYPE")); pv.put("MSG_FUNCTION", message.getAsString("PURPOSE")); pv.setServiceName(MksService.ACCESS_CONTROL_ASK_PRIVALAGE_AT_MEMBER); pv =
					 * ServiceExecuter.execute(pv);
					 * 
					 * if (!pv.get("HAS_AUTH").toBoolean()) { msg.append(ErrorConstants.MY04_errorCode + " Mesaji gönderen kullanicinin, mesaj bazinda yetkisi olmalidir.(" + inBag.get("LIST", i,
					 * "UYE").toString() + ")"); continue; // throw new // KSPException(ErrorConstants.MY04_errorCode,"Kullanıcının // sistem sabiti giriş yetkisi olmalıdır."); } }
					 */

					if (inBag.get("PURPOSE").toString().equals("APPROVE"))
						temp.setServiceName(MksServiceEnum.SERVICE_TU16_APPROVE);
					else if (inBag.get("PURPOSE").toString().equals("CANCEL"))
						temp.setServiceName(MksServiceEnum.SERVICE_TU16_CANCEL);
					ServiceExecuter.execute(temp);
					isProcess = true;
				}
			}
			if (isProcess)
				createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"));
			else
				createScreenMessage(outBag, msg.toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.TU16_GET_INFO_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_TU16_GET_INFO_LIST)
 public static CSBag getInfo(CSBag inBag) throws CSException {
		String msgFuncOid = "";
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String mbrId = inBag.get("MBR_ID").toString();
			TempAddress temp = null;
			MbrUser mbrUser = null;
			String memberEntryOid = "";

			if ("E".equals(inBag.get("PROCESS_TYPE").toString()))
				msgFuncOid = MemberUtil.getMessageFunctionOid(KSPConstants.MSG_PURPOSE_TU14_MEMBER_ENTRY);
			else if ("U".equals(inBag.get("PROCESS_TYPE").toString()))
				msgFuncOid = MemberUtil.getMessageFunctionOid(KSPConstants.MSG_PURPOSE_TU14_MEMBER_UPDATE);

			String sqlStr = "select mbrEntry from MemberEntry mbrEntry where mbrEntry.msgFunctionOid = :msgFuncOid and mbrEntry.opStat = 'AG' ";
			if (!"".equals(mbrId))
				sqlStr += "and mbrEntry.mbrId = :mbrId ";

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("msgFuncOid", msgFuncOid);

			if (!"".equals(mbrId))
				query.setParameter("mbrId", mbrId);

			@SuppressWarnings("unchecked")
			List<MemberEntry> list = (List<MemberEntry>) query.list();

			String org = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			MbrUser sender = null;
			SP userSP = new SP();
			userSP.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			if (userSP.existsAndNotEmpty("USER_OID"))
				sender = session.get(MbrUser.class, userSP.getAsString("USER_OID"));

			if (sender == null) {
				throw new KSPException(ErrorConstants.U120_errorCode, "Gönderen kullanıcı sistemde tanımlı olmalıdır.");
			}

			int i = 0;
			for (MemberEntry memberEntry : list) {
				@SuppressWarnings("unchecked")
				java.util.Iterator<TempAddress> tempAdressIterator = memberEntry.getTempAdress().iterator();
				while (tempAdressIterator.hasNext()) {

					temp = tempAdressIterator.next();
					mbrUser = (MbrUser) session.get(MbrUser.class, memberEntry.getMbrUserEntry());
					memberEntryOid = (String) memberEntry.getObjid();

					if (!org.equals(KSPConstants.MKK_CODE) && !StringUtils.equals(CacheHelper.getCacheByOid(sender.getMbrIdOid(), Member.class).getMbrId(), KSPConstants.MKK_CODE)) {
						Member member = session.get(Member.class, mbrUser.getMbrIdOid());
						if (!sender.getMbrIdOid().equals(member.getObjid()))
							continue;
					}

					String entryDate = (null != temp.getEntryDate()) ? MKKDateTimeUtil.formatAsDateWithHourMinute(temp.getEntryDate()) : "";
					outBag.put("LIST", i, "ENTRY_DATE", entryDate);
					outBag.put("LIST", i, "TEMP_ADRESS_OID", temp.getObjid());
					outBag.put("LIST", i, "ADRES_TUR", temp.getAddressType());
					outBag.put("LIST", i, "ULKE_KOD", temp.getCountryCode());
					outBag.put("LIST", i, "ULKE", (new CountryModel().findByCountryCode(temp.getCountryCode())).getCountryDesc());
					outBag.put("LIST", i, "ADRES1", temp.getAddress1());
					outBag.put("LIST", i, "ADRES2", temp.getAddress2());
					outBag.put("LIST", i, "ADRES3", temp.getAddress3());
					outBag.put("LIST", i, "BOLGE",
					        temp.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE) ? "" : (temp.getState() != null ? temp.getState() : ""));
					outBag.put("LIST", i, "SEMT", temp.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE) ? temp.getDistrict() : temp.getState());
					outBag.put("LIST", i, "POSTA_KODU", temp.getPostalCode());
					outBag.put("LIST", i, "ILCEKOD", temp.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE) ? temp.getTownship() : "");
					if (null != temp.getCityIdOId() && null != temp.getTownship()) {
						outBag.put("LIST", i, "ILCE",
						        temp.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE) ? (CacheUtil.getCountyByCityAndCountyCode(
						                (CacheHelper.getCacheByOid(temp.getCityIdOId(), City.class)).getCityCode(), temp.getTownship())).getCountyDesc()
						                : "");
					}
					outBag.put("LIST", i, "IL", temp.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE)
					        ? (CacheHelper.getCacheByOid(temp.getCityIdOId(), City.class)).getCityDesc()
					        : temp.getCityName());
					outBag.put("LIST", i, "ILKOD", temp.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE)
					        ? (CacheHelper.getCacheByOid(temp.getCityIdOId(), City.class)).getCityCode()
					        : "");
					outBag.put("LIST", i, "TEL_NO", temp.getTel());
					outBag.put("LIST", i, "FAKS_NO", temp.getFax());
					outBag.put("LIST", i, "EMAIL1", temp.getEmail1());
					outBag.put("LIST", i, "EMAIL2", temp.getEmail2());
					outBag.put("LIST", i, "EMAIL3", temp.getEmail3());
					outBag.put("LIST", i, "TIC_SICIL_MEMURLUGU",
					        null != temp.getMbrEntry().getTrdRegOffice() ? temp.getMbrEntry().getTrdRegOffice() : "");
					outBag.put("LIST", i, "TIC_SICIL_KAYIT_TARIHI", null != temp.getMbrEntry().getTrdRegDate()
					        ? MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(temp.getMbrEntry().getTrdRegDate()))
					        : "");
					outBag.put("LIST", i, "SICIL_NO", null != temp.getMbrEntry().getTrdRegNo() ? temp.getMbrEntry().getTrdRegNo() : "");
					outBag.put("LIST", i, "VERGI_DAIRESI", null != temp.getMbrEntry().getTaxoffice() ? temp.getMbrEntry().getTaxoffice() : "");
					outBag.put("LIST", i, "VERGI_KIMLIK_NO", null != temp.getMbrEntry().getTaxNo() ? temp.getMbrEntry().getTaxNo() : "");
					outBag.put("LIST", i, "MERSIS_TITLE", null != temp.getMbrEntry().getMersisTitle() ? temp.getMbrEntry().getMersisTitle() : "");
					outBag.put("LIST", i, "MERSIS", null != temp.getMbrEntry().getMersisCode() ? temp.getMbrEntry().getMersisCode() : "");
					outBag.put("LIST", i, "GIB_TITILE", null != temp.getMbrEntry().getGibTitle() ? temp.getMbrEntry().getGibTitle() : "");
					outBag.put("LIST", i, "UYE", null != temp.getMbrEntry().getMbrId() ? temp.getMbrEntry().getMbrId() : "");
					outBag.put("LIST", i, "WEB_SITESI", null != temp.getWebSite() ? temp.getWebSite() : "");
					outBag.put("LIST", i, "MEMBER_ENTRY_OID", memberEntryOid);
					if (null != temp.getMbrEntry().getSendMember()) {
						Member sendMember = MemberUtil.getMember("", temp.getMbrEntry().getSendMember(), "", "", "", "", "");
						outBag.put("LIST", i, "DEKONT_GONDERIM_YERI", null != sendMember ? sendMember.getMbrId() : "");
					}
					if (null != mbrUser)
						outBag.put("LIST", i, "GIREN_KULLANICI", mbrUser.getMbrUsercode());

					i++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.TU16_GET_INFO_LIST_AUTH_CONT, messagePurpose = AuroraPurposeEnum.PURPOSE_TU16_GET_INFO_LIST_AUTH_CONT)
 public static CSBag getListAuthCont(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			MbrAuthContacts authContact = null;
			MbrIPAdresses ipAddress = null;
			String mbrId = inBag.get("MBR_ID").toString();
			String mbrIdOid = "";
			String opStat = "";

			if (!mbrId.equals("")) {
				SP mbrSp = new SP();
				mbrSp.put("MEMBER_ID", mbrId);
				mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				SP mbrOutSp = ServiceExecuter.execute(mbrSp);
				mbrIdOid = mbrOutSp.getAsString("MBR_OID");
			}
			if ("E".equals(inBag.get("PROCESS_TYPE").toString()))
				opStat = KSPConstants.OP_STAT_GIRIS;

			else if ("U".equals(inBag.get("PROCESS_TYPE").toString()))
				opStat = KSPConstants.OP_STAT_GUNCELLEME;

			String sqlAuthCont = "select authContact from MbrAuthContacts authContact  where  "
					+ "authContact.mbrIdOid =:mbrIdOid and authContact.opStat = :opStat ";

			Query<MbrAuthContacts> queryAuthCont = session.createQuery(sqlAuthCont);
			queryAuthCont.setParameter("mbrIdOid", mbrIdOid);
			queryAuthCont.setParameter("opStat", opStat);

			List<MbrAuthContacts> listAuthCont = queryAuthCont.list();
			for (int j = 0; j < listAuthCont.size(); j++) {
				authContact = listAuthCont.get(j);
				outBag.put("LIST_AUTH", j, "MBR_ID", authContact.getMbrIdOid());
				outBag.put("LIST_AUTH", j, "FIRST_NAME", authContact.getFirstName());
				outBag.put("LIST_AUTH", j, "SURNAME", authContact.getSurName());
				outBag.put("LIST_AUTH", j, "TITLE", authContact.getTitle());
				outBag.put("LIST_AUTH", j, "TEL", authContact.getTel());
				outBag.put("LIST_AUTH", j, "EMAIL", authContact.getEmail());
				outBag.put("LIST_AUTH", j, "AUTH_CONTACT_OID", authContact.getObjid());
				outBag.put("LIST_AUTH", j, "REF", authContact.getAuthReference());
				outBag.put("LIST_AUTH", j, "COM_TYPE", authContact.getCommunicationType());
			}

			String sqlIPAddress = "select ipAdress from MbrIPAdresses ipAdress  where  "
					+ "ipAdress.mbrIdOid =:mbrIdOid and ipAdress.opStat in ('GR', 'GN', 'SG') ";

			Query<MbrIPAdresses> queryIPAddress = session.createQuery(sqlIPAddress);
			queryIPAddress.setParameter("mbrIdOid", mbrIdOid);

			List<MbrIPAdresses> listIPAddress = queryIPAddress.list();
			for (int j = 0; j < listIPAddress.size(); j++) {
				ipAddress = listIPAddress.get(j);
				outBag.put("LIST_IP", j, "BAG_TURU", ipAddress.getConnectionType());
				outBag.put("LIST_IP", j, "IP_NUM", ipAddress.getIpNumber());
				outBag.put("LIST_IP", j, "TARIH", ipAddress.getStartingDate());
				outBag.put("LIST_IP", j, "OID", ipAddress.getObjid());
				outBag.put("LIST_IP", j, "REF", ipAddress.getIpReference());
				outBag.put("LIST_IP", j, "OP_STAT", ipAddress.getOpStat());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
