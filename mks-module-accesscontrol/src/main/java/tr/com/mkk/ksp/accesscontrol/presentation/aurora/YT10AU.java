/*
 * Created on 03.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERT_END_DATE;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.AgentType;
import tr.com.mkk.ksp.accesscontrol.orm.Department;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserType;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * YT10 Kullanıcı/Güncelleme Ekranı
 * 
 * @author bsavurur, msurav, cparlak
 * 
 */
public class YT10AU extends AuroraScreenUI {

	/**
	 * Yeni Kullanıcı Ekleme Service: MKK_YT10_CREATE_USER
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT10_CREATE_USER)
 public static CSBag createUser(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			if (inBag.get("KURUM").toString().equals("")) {
				ExceptionHandler.throwCSException("Kurum seçimi yapılmalıdır.");
			}

			validateNewUser(inBag);

			// Mesaj Alınma İşlemleri
			SP spin = new SP();

			// Gelen işlem için hangi purpose istenmiş
			// Mesaj kayıt işlemi..
			SP messageSP = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_NEW_USER);

			// Use the Message Processing
			spin.putAll(messageSP);

			AccessControlUtil.checkUserBannedControl(inBag.get("KULLANICI_TIPI").toString(), inBag.get("TC_KIMLIK_NO").toString(), false);

			spin.put("RECEIVER", "MKK");
			spin.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spin.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spin.put("KURUM", inBag.get("KURUM").toString());
			spin.put("KULLANICI_TIPI", inBag.get("KULLANICI_TIPI").toString());
			spin.put("TEMSILCI_TURU", inBag.get("TEMSILCI_TURU").toString());
			spin.put("AD", inBag.get("AD").toString());
			spin.put("SOYAD", inBag.get("SOYAD").toString());
			spin.put("TC_KIMLIK_NO", inBag.get("TC_KIMLIK_NO").toString());
			spin.put("DEPARTMAN", inBag.get("DEPARTMAN").toString());
			spin.put("EMAIL_ADRESI", inBag.get("EMAIL_ADRESI").toString());
			spin.put("ADRES_IRTIBAT_CEP_NO", inBag.get("ADRES_IRTIBAT_CEP_NO").toString());
			spin.put("VERIFY", inBag.get("VERIFY").toString());
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, "1");
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_NEW_USER);
			ServiceExecuter.execute(spin);

			// populate the outbag
			String screenMessage = "";
			if (inBag.get("TEMSILCI_TURU").toString().equals(KSPConstants.SUNUCU_SERTIFIKASI))
				screenMessage = inBag.get("KURUM").toString() + " için SİSTEM kullanıcısı tanımlama giriş işlemi başarıyla tamamlanmıştır.";
			else
				screenMessage = spin.getAsString("AD") + " " + spin.getAsString("SOYAD") + " için kullanıcı tanımlama giriş işlemi başarıyla tamamlanmıştır.";

			createScreenMessage(outBag, screenMessage);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	 

	/**
	 * OID0'si verilen kullanıcıya ilişkin bilgileri döner Service: MKK_YT10_GET_USER_INFO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT10_GET_USER_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT10_GET_USER_INFO)
 public static CSBag getUserInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			if (inBag.existsBagKey("CHECK_USER_BANNED_CONTROL")) {
				AccessControlUtil.checkUserBannedControl(inBag.get("KULLANICI_TIPI").toString(), inBag.get("TC_KIMLIK_NO").toString(), false);
				return new CSBag();
			}

			MbrUser user = session.get(MbrUser.class, inBag.get("USER_OID").toString());

			outBag.put("KURUM_OID", user.getMbrIdOid());
			outBag.put("KULLANICI_TIPI", user.getMbrUserType().getUserMbrType());
			String opStatSubType = null != user.getOpStatSubType() ? user.getOpStatSubType() : "";

			outBag.put("ISLEM_DURUMU", user.getOpStat());
			outBag.put("ISLEM_YAPAMAMA_NEDENI", opStatSubType);

			outBag.put("TEMSILCI_TURU", user.getAgentTypeOid());
			outBag.put("AD", user.getFirstName());
			outBag.put("SOYAD", user.getLastName());
			outBag.put("UNVAN", user.getTitle());
			outBag.put("DEPARTMAN", user.getDepartmentInfo() != null ? user.getDepartmentInfo().getObjid() : "");
			outBag.put("IS_PORTAL_USER", user.getPortalUser().equals(AccessControlConstants.YES_FLAG));
			outBag.put("VERIFY", user.getVerify() != null ? user.getVerify() : "0");
			if (user.getMernis() != null) {
				outBag.put("TC_KIMLIK_NO", user.getMernis().toString());
			}
			else {
				outBag.put("TC_KIMLIK_NO", "");
			}
			outBag.put("ADRES_IRTIBAT_CEP_NO", user.getTel());
			outBag.put("EMAIL_ADRESI", user.getEmail());
			outBag.put(PARAM_KEY_CERT_END_DATE, user.getCertEndDate());
			Query<?> query1 = session.createQuery("select approvalDate from MbrUserUpdateEntries me  where me.mbrUserCodeOid = :user and me.opType = 'E' and me.opStat = 'ON' ");
			query1.setParameter("user", user.getObjid());

			List<?> list1 = query1.list();
			if (!list1.isEmpty()) {
				outBag.put("USER_DATE", query1.list().get(0).toString());
			}
			// send user certificate history-sadece aktif durumdaki
			Query<?> query = session.createQuery("select cert.objid from MbrUserCertificate cert where cert.mbrUser.objid = :user order by cert.certificateStatus ,cert.validFrom desc");
			query.setParameter("user", user.getObjid());
			List<?> list = query.list();

			if (!list.isEmpty())
				outBag.put("CERT_TYPE", (String) list.get(0));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_YT10_GET_NOTES
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT10_GET_NOTES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT10_GET_NOTES)
 public static CSBag getNotes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sp = new SP();
		try {
			sp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_USER_NOTES);
			sp.put("OBJID", inBag.existsBagKey("OBJID") ? inBag.get("OBJID").toString() : "");
			sp.put("USER_CODE", inBag.existsBagKey("USER_CODE") ? inBag.get("USER_CODE").toString() : "");
			sp.put("TYPE", inBag.get("TYPE").toString());
			sp = ServiceExecuter.execute(sp);
			outBag = SPUtil.copySPIntoCSBag(sp);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Kullanıcı Bilgileri Güncelleme Service: MKK_YT10_UPDATE_USER
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT10_UPDATE_USER)
 public static CSBag updateUser(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			validateNewUser(inBag);
			// Mesaj Alınma İşlemleri
			SP spin = new SP();

			// Gelen işlem için hangi purpose istenmiş
			// Mesaj kayıt işlemi..
			SP messageSP = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_UPDATE_USER);

			// Use the Message Processing
			spin.putAll(messageSP);

			spin.put("RECEIVER", "MKK");
			spin.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spin.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			spin.put("USER_OID", inBag.get("USER_OID").toString());
			spin.put("KURUM_OID", inBag.get("KURUM_OID").toString());
			spin.put("KULLANICI_TIPI", inBag.get("KULLANICI_TIPI").toString());
			spin.put("ISLEM_DURUMU", inBag.get("ISLEM_DURUMU").toString());
			spin.put("ISLEM_YAPAMAMA_NEDENI", inBag.get("ISLEM_YAPAMAMA_NEDENI").toString());
			spin.put("AD", inBag.get("AD").toString());
			spin.put("NOT_TARIHI", inBag.get("NOT_TARIHI").toString());
			spin.put("NOT", inBag.get("NOT").toString());
			spin.put("SOYAD", inBag.get("SOYAD").toString());
			spin.put("EMAIL_ADRESI", inBag.get("EMAIL_ADRESI").toString());
			spin.put("ADRES_IRTIBAT_CEP_NO", inBag.get("ADRES_IRTIBAT_CEP_NO").toString());
			spin.put("TEMSILCI_TURU", inBag.get("TEMSILCI_TURU").toString());
			spin.put("IS_PORTAL_USER", inBag.get("IS_PORTAL_USER").toString());
			spin.put("VERIFY", inBag.get("VERIFY").toString());
			if (inBag.existsBagKey("DEPARTMAN")) {
				if (StringUtils.isNotBlank(inBag.get("DEPARTMAN").toString()))
					spin.put("DEPARTMAN", inBag.get("DEPARTMAN").toString());
			}
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, "1");
			spin.put(PARAM_KEY_CERT_END_DATE, inBag.get(PARAM_KEY_CERT_END_DATE).toString());
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_USER);
			SP spout = ServiceExecuter.execute(spin);

			// populate the outbag
			outBag.put("KULLANICI_KODU", spout.getAsString("KULLANICI_KODU"));
			createScreenMessage(outBag, spout.getAsString("KULLANICI_KODU") + " kullanıcı bilgileri güncelleme girişi yapılmıştır.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;

	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT10_DELETE_USER)
 public static CSBag deleteUser(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			// Mesaj Alınma İşlemleri
			SP spin = new SP();

			// Gelen işlem için hangi purpose istenmiş
			// Mesaj kayıt işlemi..
			SP messageSP = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_DELETE_USER);

			// Use the Message Processing
			spin.putAll(messageSP);

			spin.put("RECEIVER", "MKK");
			spin.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spin.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			spin.put("USER_CODE", inBag.get("USER_CODE").toString());
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, "1");

			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_DELETE_USER);
			ServiceExecuter.execute(spin);

			// populate the outbag
			createScreenMessage(outBag, inBag.get("USER_CODE").toString() + " kullanıcısı için iptal giriş işlemi başarı ile tamamlanmıştır.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Kullanıcı Sertifikasını günceller. Service: MKK_YT10_UPDATE_USER_CERTIFICATE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT10_UPDATE_USER_CERTIFICATE)
 public static CSBag updateUserCertificate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP messageSP = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_UPDATE_USER);

			SP spin = new SP();
			spin.putAll(messageSP);
			spin.put("CERT_OID", inBag.get("CERT_OID").toString());
			spin.put("USER_OID", inBag.get("USER_OID").toString());
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_USER_CERTIFICATE);
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, "1");
			ServiceExecuter.execute(spin);

			createScreenMessage(outBag, "İşleminiz başarı ile gerçekleştirildi");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Kullanıcı Bilgileri Güncelleme Service: MKK_YT10_UPDATE_USER_NOTE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT10_UPDATE_USER_NOTE)
 public static CSBag updateNote(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			// Mesaj Alınma İşlemleri
			SP spin = new SP();

			// Gelen işlem için hangi purpose istenmiş
			// Mesaj kayıt işlemi..
			SP messageSP = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_UPDATE_USER_NOTE);

			// Use the Message Processing
			spin.putAll(messageSP);

			spin.put("RECEIVER", "MKK");
			spin.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spin.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			spin.put("OBJID", inBag.get("OBJID").toString());
			spin.put("NOTE", inBag.get("NOTE").toString());
			spin.put("NOTE_DATE", inBag.get("NOTE_DATE").toString());
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, "1");

			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_USER_NOTE);
			ServiceExecuter.execute(spin);

			createScreenMessage(outBag, "Not bilgisi başarı ile güncellenmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static void validateNewUser(CSBag inBag) throws CSException {
		if (inBag.get("KULLANICI_TIPI").toString().equals(""))
			ExceptionHandler.throwCSException("Kullanıcı Tipi alanı dolu olmalıdır.");

		if (inBag.get("TEMSILCI_TURU").toString().equals("") && (inBag.get("KULLANICI_TIPI").toString().equals("4") ||
				inBag.get("KULLANICI_TIPI").toString().equals("5") || inBag.get("KULLANICI_TIPI").toString().equals("6")
				|| inBag.get("KULLANICI_TIPI").toString().equals("7") || inBag.get("KULLANICI_TIPI").toString().equals("8"))) {
			ExceptionHandler.throwCSException("Kullanıcı Tipi TVS,AK,AKA,IHR ve IHRA olanlar için Temsilci Türü zorunludur.");
		}

		if (!inBag.get("TEMSILCI_TURU").toString().equals(KSPConstants.SUNUCU_SERTIFIKASI)) {
			if (inBag.get("AD").toString().equals(""))
				ExceptionHandler.throwCSException("'AD' alanı dolu olmalıdır.");
			if (inBag.get("SOYAD").toString().equals(""))
				ExceptionHandler.throwCSException("'SOYAD' alanı dolu olmalıdır.");
		}
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT10_GET_AGENT_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT10_GET_AGENT_TYPES)
 public static CSBag getAgentTypes(CSBag inBag) throws CSException {
		CSBag spOut = new CSBag();
		String userType = (inBag.existsBagKey("USER_TYPE")) ? inBag.get("USER_TYPE").toString() : "ALL";
		try {
			AgentType agentType = null;
			List<?> list = CacheHelper.getCacheAllListByCacheName(AgentType.class);

			/**
			 * PRT-18798 takasbank ise "Şirket yetkilisi","Gözetim Yetkilisi", "Web Uygulama Yetkilisi"
			 */
			if (KSPConstants.TAKASBANK.equals(userType)) {

				/** Şirket yetkilisi */
				agentType = CacheHelper.getCacheByOid("1", AgentType.class);
				spOut.put("AGENT_TYPES", 0, 0, agentType.getObjid());
				spOut.put("AGENT_TYPES", 0, 1, agentType.getAgentType());

				/** yetkilisi */
				agentType = CacheHelper.getCacheByOid("3", AgentType.class);
				spOut.put("AGENT_TYPES", 1, 0, agentType.getObjid());
				spOut.put("AGENT_TYPES", 1, 1, agentType.getAgentType());

				/** Sunucu Sertifikası */
				if (!inBag.existsBagKey("FROM_YT11")) {
					agentType = CacheHelper.getCacheByOid("5", AgentType.class);
					spOut.put("AGENT_TYPES", 4, 0, agentType.getObjid());
					spOut.put("AGENT_TYPES", 4, 1, agentType.getAgentType());
				}
			}
			/** Aracı kuruluş ana yetkilisi veya ihraççı ana yetkilisi ise */
			if (KSPConstants.ARACI_KURULUS_ANA_YETKILISI.equals(userType) || KSPConstants.IHRACCI_ANA_YETKILISI.equals(userType) || KSPConstants.EKK_LD_ANA_KULLANICISI.equals(userType)
					|| KSPConstants.EKK_YS_ANA_KULLANICISI.equals(userType) || KSPConstants.EKK_DIGER_ANA_KULLANICISI.equals(userType)|| KSPConstants.EKKUP_KULLANICISI.equals(userType)) {

				agentType = CacheHelper.getCacheByOid("1", AgentType.class);
				spOut.put("AGENT_TYPES", 0, 0, agentType.getObjid());
				spOut.put("AGENT_TYPES", 0, 1, agentType.getAgentType());
				/** Şirket yetkilisi */

			}
			/** Aracı kuruluş kullanıcısı veya ihraççı kullanıcısı ise */
			if (KSPConstants.ARACI_KURULUS_KULLANICISI.equals(userType) || KSPConstants.IHRACCI_KULLANICISI.equals(userType) || KSPConstants.EKKLD_KULLANICISI.equals(userType)
					|| KSPConstants.EKKYS_KULLANICISI.equals(userType) || KSPConstants.EKK_KULLANICISI_DIGER.equals(userType) || KSPConstants.EKK_UP_ANA_KULLANICISI.equals(userType)) {

				/** gözetim yetkilisi */
				agentType = CacheHelper.getCacheByOid("3", AgentType.class);
				spOut.put("AGENT_TYPES", 2, 0, agentType.getObjid());
				spOut.put("AGENT_TYPES", 2, 1, agentType.getAgentType());

				/** sunucu sertifikası */
				if (!inBag.existsBagKey("FROM_YT11")) {
					agentType = CacheHelper.getCacheByOid("5", AgentType.class);
					spOut.put("AGENT_TYPES", 4, 0, agentType.getObjid());
					spOut.put("AGENT_TYPES", 4, 1, agentType.getAgentType());
				}

			}
			/** Eğer Kullanıcı Sorgulama popup'ında geliyorsa */
			if (AccessControlConstants.FROM_POPUP.equals(userType)) {
				/** Şirket yetkilisi */
				agentType = CacheHelper.getCacheByOid("1", AgentType.class);
				spOut.put("AGENT_TYPES", 0, 0, agentType.getObjid());
				spOut.put("AGENT_TYPES", 0, 1, agentType.getAgentType());

				/** gözetim yetkilisi */
				agentType = CacheHelper.getCacheByOid("3", AgentType.class);
				spOut.put("AGENT_TYPES", 1, 0, agentType.getObjid());
				spOut.put("AGENT_TYPES", 1, 1, agentType.getAgentType());

				/** sunucu sertifikası */
				if (!inBag.existsBagKey("FROM_YT11")) {
					agentType = CacheHelper.getCacheByOid("5", AgentType.class);
					spOut.put("AGENT_TYPES", 4, 0, agentType.getObjid());
					spOut.put("AGENT_TYPES", 4, 1, agentType.getAgentType());
				}
			}

			/**
			 * Eğer userType bilgisi ekrandan gelmiyorsa(YT12 ekranı tarafından kullanılır)
			 */
			if ("ALL".equals(userType)) {
				for (int i = 0; i < list.size(); i++) {
					if (i != 1) {
						agentType = (AgentType) list.get(i);
						spOut.put("AGENT_TYPES", i, 0, agentType.getObjid());
						spOut.put("AGENT_TYPES", i, 1, agentType.getAgentType());
						HibernateUtil.evict(agentType);
					}
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "TEMSİLCİ TÜRÜ BİLGİLERİNİ ALMADA HATA !", e);
			ExceptionHandler.throwCSException("TEMSİLCİ TÜRÜ BİLGİLERİNİ ALMADA HATA !");
		}

		return spOut;
	}

	/**
	 * Kullanıcı Bilgileri Güncelleme Service: MKK_YT10_GET_DEPARTMENTS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT10_GET_DEPARTMENTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT10_GET_DEPARTMENTS)
 public static CSBag getDepartments(CSBag inBag) throws CSException {
		CSBag spOut = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select objid , departmentCode , departmentDesc from Department as de order by de.departmentCode");
			Iterator it = query.iterate();

			int index = 0;

			while (it.hasNext()) {
				Department department = (Department) it.next();
				spOut.put("DEPARTMENT_COMBO", index, 0, department.getObjid());
				spOut.put("DEPARTMENT_COMBO", index, 1, department.getDepartmentCode() + " - " + department.getDepartmentDesc());

				index++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return spOut;
	}
	
	
	//GET_MKK_MBR_USER_TYPES
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.GET_MKK_MBR_USER_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_GET_MKK_MBR_USER_TYPES)
 public static CSBag getMbrTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Iterator<MbrUserType> iterator;
		Query<MbrUserType> query = null;
		try {
			String mbrId = inBag.get("MBR_ID").toString();
			
			String mbrUserType = CacheUtil.getGeneralParamByKeyCode("MEMBER_USER_TYPE_MAP_FOR_YT11", "2,3,X,1").getKeyValue();
			List<String> mbrUserTypeMapForYT11 = Arrays.asList(mbrUserType.split(","));
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct mut from MbrTypesClass mtc, Member m, MbrUserType mut where m.memberClass.objid = mtc.mbrClassCodeOid and  m.memberType.objid = mtc.mbrTypeCodeOid "
					+ "and m.mbrId = :mbrId and mut.objid = mtc.mbrUserTypeOid ");
			query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setParameter("mbrId", mbrId);
			iterator = query.iterate();
			int i=0;
			while (iterator.hasNext()) {
				MbrUserType mut = iterator.next();

				if (inBag.existsBagKey("FROM_YT11") && mbrUserTypeMapForYT11.contains(mut.getUserMbrType()))
					continue;

				outBag.put("LIST", i, 0, mut.getUserMbrType());
				outBag.put("LIST", i, 1, mut.getDescription());
				i++;

			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}
