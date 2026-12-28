package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERT_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_USER_TYPE_OID;

import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.Department;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserType;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateEntries;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;

/**
 * YT10 Yeni Kullanıcı Tanımlama ve Güncelleme İşlemlerinin yapıldığı sınıf
 * 
 * @author cparlak
 */
@Component(name = MksComponent.AccessControl)
public class YT10 {
	public static String YERLI = "D";
	public static String YABANCI = "R";

	public static String ISLEM_DURUMU_AKTIF = "Y";
	public static String ISLEM_DURUMU_PASIF = "N";

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_NEW_USER <br>
	 * <b>Amac: </b>Yeni Kullanıcı tanımlama servisi.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_NEW_USER)
	public SP newUser(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		SP userSP = new SP();

		try {
			session = HibernateUtil.getSession();
			String member = spin.get("KURUM").toString();

			Query<?> queryMbrUpdUser = session.createQuery("select u.mernis from MbrUserUpdateEntries u " +
			        "where u.mernis =:mernis and u.opStat =:opStat ");
			queryMbrUpdUser.setParameter("mernis", spin.get("TC_KIMLIK_NO").toLong());
			queryMbrUpdUser.setParameter("opStat", AccessControlConstants.STATUS_ENTER);

			if (queryMbrUpdUser.list().size() > 0) {
				throw new KSPException(ErrorConstants.YT50_errorCode, "Aynı mernis e ait giriş durumunda kayıt olmamalıdır.");
			}

			Query<?> queryMbrUser = session.createQuery("select u.mernis from MbrUser u where u.mernis =:mernis "
			        + " and (u.opStat in (:opStat1, :opStat2 ) or ( u.opStat =:opStat3 and u.opStatSubType in (:opStatSubType1, :opStatSubType2))) ");

			queryMbrUser.setParameter("mernis", spin.get("TC_KIMLIK_NO").toLong());
			queryMbrUser.setParameter("opStat1", KSPConstants.AKTIF);
			queryMbrUser.setParameter("opStat2", KSPConstants.PASIF);
			queryMbrUser.setParameter("opStat3", KSPConstants.ISLEM_YAPAMAZ);
			queryMbrUser.setParameter("opStatSubType1", AccessControlConstants.OP_STAT_SUB_TYPE_CERT_TIME_OVER);
			queryMbrUser.setParameter("opStatSubType2", AccessControlConstants.OP_STAT_SUB_TYPE_CERT_SUSPENDED);

			if (queryMbrUser.list().size() > 0) {
				throw new KSPException(ErrorConstants.TM197_errorCode, "");
			}

			SP spMember = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER).put("MEMBER_ID", member));
			String mbrOid = spMember.getAsString("MBR_OID");

			SP spMbr = new SP();
			spMbr.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);// Üye
			                                                         // geçerlilik
			                                                         // kontrolü
			                                                         // yapılır
			spMbr.put("MBR_OID", mbrOid);
			spMbr.put("USER_TYPE", spin.get("SENDER_TYPE"));
			spMbr.put("MSG_TYPE", KSPConstants.YETKI);
			spMbr.put("MSG_FUNCTION", AccessControlConstants.PURPOSE_NEW_USER);
			spMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			ServiceExecuter.execute(spMbr);

			// Kullanıcı tipi geçerli bir kullanıcı tipi olmalıdır.
			String tmpUserType = spin.getAsString("KULLANICI_TIPI");
			if (!(tmpUserType.equals(KSPConstants.MKK_KULLANICISI) || tmpUserType.equals(KSPConstants.TCMB_KULLANICISI)
			        || tmpUserType.equals(KSPConstants.KAMU_KULLANICISI) || tmpUserType.equals(KSPConstants.TAKASBANK)
			        || tmpUserType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI) || tmpUserType.equals(KSPConstants.ARACI_KURULUS_KULLANICISI)
			        || tmpUserType.equals(KSPConstants.IHRACCI_ANA_YETKILISI) || tmpUserType.equals(KSPConstants.IHRACCI_KULLANICISI) || tmpUserType.equals(KSPConstants.EKKLD_KULLANICISI)
			        || tmpUserType.equals(KSPConstants.EKKYS_KULLANICISI) || tmpUserType.equals(KSPConstants.EKK_KULLANICISI_DIGER)
			        || tmpUserType.equals(KSPConstants.EKK_LD_ANA_KULLANICISI) || tmpUserType.equals(KSPConstants.EKK_YS_ANA_KULLANICISI)
			        || tmpUserType.equals(KSPConstants.EKK_DIGER_ANA_KULLANICISI) || tmpUserType.equals(KSPConstants.SISTEM_KULLANICISI)
					|| tmpUserType.equals(KSPConstants.EKK_UP_ANA_KULLANICISI) || tmpUserType.equals(KSPConstants.EKKUP_KULLANICISI))) {
				throw new KSPException(ErrorConstants.MF08_errorCode, "kullanıcı tipi geçerli bir kullanıcı tipi olmalıdır");
			}

			if ((tmpUserType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI) || tmpUserType.equals(KSPConstants.IHRACCI_ANA_YETKILISI))
			        && spin.getAsString("TEMSILCI_TURU").equals(KSPConstants.SUNUCU_SERTIFIKASI)) { // Sertifika
			                                                                                        // tipi
			                                                                                        // sistem
			                                                                                        // ise
			                                                                                        // kullanıcı
			                                                                                        // tipi
			                                                                                        // 5
			                                                                                        // veya
			                                                                                        // 7
			                                                                                        // olmamalıdır.
				throw new KSPException(ErrorConstants.TM199_errorCode, "Sertifika tipi sistem ise kullanıcı tipi ana yetkili  olmamalıdır");
			}

			// Kullanıcı tipi ile üyenin türü ve tipi uyumlu olmalıdır.
			SP memSP = new SP();
			memSP.put("OID", mbrOid);
			memSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memSP = ServiceExecuter.execute(memSP);
			String mbrClass = memSP.getAsString("MBR_CLASS_CODE");
			String mbrType = memSP.getAsString("MBR_TYPE_CODE");

			if (StringUtils.equals(spin.getAsString("PURPOSE"), AccessControlConstants.PURPOSE_NEW_USER_YT11)) {
				if ((tmpUserType.equals(KSPConstants.EKK_LD_ANA_KULLANICISI) || tmpUserType.equals(KSPConstants.EKK_YS_ANA_KULLANICISI) || tmpUserType.equals(KSPConstants.EKK_DIGER_ANA_KULLANICISI)
				        || tmpUserType.equals(KSPConstants.EKKLD_KULLANICISI) || tmpUserType.equals(KSPConstants.EKKYS_KULLANICISI) || tmpUserType.equals(KSPConstants.EKK_KULLANICISI_DIGER))) {
					if (!mbrClass.equals(KSPConstants.MBR_CLASS_EKK))
						throw new KSPException(ErrorConstants.TM337_errorCode, "");
				}
			}

			if ((tmpUserType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI) || tmpUserType.equals(KSPConstants.ARACI_KURULUS_KULLANICISI))) {
				if (!mbrClass.equals(KSPConstants.ARACI_KURULUS))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}
			if ((tmpUserType.equals(KSPConstants.IHRACCI_ANA_YETKILISI) || tmpUserType.equals(KSPConstants.IHRACCI_KULLANICISI))) {
				if (!mbrClass.equals(KSPConstants.IHRACCI))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}
			if (tmpUserType.equals(KSPConstants.MKK_KULLANICISI)) {
				if (!(mbrClass.equals(KSPConstants.DIGER) && mbrType.equals(KSPConstants.MKK)))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}
			if (tmpUserType.equals(KSPConstants.KAMU_KULLANICISI)) {
				if (!(mbrClass.equals(KSPConstants.DIGER) && mbrType.equals(KSPConstants.SPK)))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}

			if (tmpUserType.equals(KSPConstants.TCMB_KULLANICISI)) {
				if (!(mbrClass.equals(KSPConstants.DIGER) && mbrType.equals(KSPConstants.TCMB)))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}

			if (tmpUserType.equals(KSPConstants.TAKASBANK)) {
				if (!(mbrClass.equals(KSPConstants.DIGER) && mbrType.equals(KSPConstants.TAKAS)))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}
			else if (tmpUserType.equals(KSPConstants.TCMB_KULLANICISI)) {
				if (!(mbrClass.equals(KSPConstants.DIGER) && mbrType.equals(KSPConstants.TCMB)))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}

			MbrUserType mbrUserType = getMbrUserTypeByOid(spin.getAsString("KULLANICI_TIPI"));

			// MBR_USER_UPDATE_ENTRIES tablosuna kullanıcı kodu boş olan bir
			// giriş kaydı atılır.
			MbrUserUpdateEntries userUpEntry = new MbrUserUpdateEntries();
			userUpEntry.setOpType(AccessControlConstants.OP_ENTER);
			userUpEntry.setOpStat(AccessControlConstants.STATUS_ENTER);
			userUpEntry.setMbrUserOpStat(KSPConstants.PASIF);
			userUpEntry.setMbrIdOid(mbrOid);
			userUpEntry.setMbrUserType(mbrUserType);
			userUpEntry.setFirstName(spin.getAsString("AD"));
			userUpEntry.setLastName(spin.getAsString("SOYAD"));
			userUpEntry.setTitle(null);
			if (spin.getAsString("TC_KIMLIK_NO").equals("")) {
				userUpEntry.setMernis(null);
			}
			else {
				userUpEntry.setMernis(spin.get("TC_KIMLIK_NO").toLong());
			}
			userUpEntry.setAgentTypeOid(spin.getAsString("TEMSILCI_TURU"));

			String cepNo = spin.get("ADRES_IRTIBAT_CEP_NO").toString();
			String email = spin.get("EMAIL_ADRESI").toString();

			if (StringUtils.isBlank(cepNo))
				throw new KSPException(ErrorConstants.YT103_errorCode, "Cep Telefonu alanı zorunludur.");
			else {
				Pattern p = Pattern.compile(KSPConstants.MOBIL_REG_EX);
				Matcher m = p.matcher(cepNo);
				if (!m.matches())
					throw new KSPException(ErrorConstants.TH035_errorCode,
					        "Cep Telefonu en az 10, en fazla 14 nümerik değerden oluşmalıdır. Örnek1: 5357654321 Örnek2: 05357654321 Örnek3: 00905357654321");
			}

			if (StringUtils.isBlank(email))
				throw new KSPException(ErrorConstants.YT104_errorCode, "Email alanı zorunludur.");
			if (!email.equals("")) {
				Pattern p = Pattern.compile(KSPConstants.EMAIL_REG_EX);
				Matcher m = p.matcher(email);
				if (!m.matches())
					throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");
			}

			userUpEntry.setTel(cepNo);
			userUpEntry.setEmail(email);

			userUpEntry.setCountryCodeOid(new CountryModel().findByCountryCode(KSPConstants.TURKIYE).getObjid());
			userUpEntry.setMbrTitle(null);
			userUpEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			userUpEntry.setEntranceDate(new MKKDateTime(true).toDateString());
			userUpEntry.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
			if (!StringUtils.equals(spin.getAsString("PURPOSE"), AccessControlConstants.PURPOSE_NEW_USER_YT11))
				userUpEntry.setDepartmentInfo((Department) session.get(Department.class, spin.getAsString("DEPARTMAN")));
			userUpEntry.setVerify(spin.getAsString("VERIFY"));
			MbrUser entUser = null;
			userSP.put("USER_CODE", spin.getAsString("SENDER"));
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			if (userSP.existsAndNotEmpty("USER_OID"))
				entUser = session.get(MbrUser.class, userSP.getAsString("USER_OID"));
			userUpEntry.setEntMbrUserCode(entUser);
			session.save(userUpEntry);
			session.flush();

			AccessControlUtil.mbrUserUpdateLogger(userUpEntry, null, "NEWUSER");
			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_UPDATE_US1 <br>
	 * <b>Amac: </b>Kullanıcı sertifikasının güncellenmesini sağlar.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_UPDATE_USER_CERTIFICATE)
	public SP process_updateUserCertificate(SP spin) throws KSPException /// SİLLLLLLLLLLLLLLLL
	{
		Session session = null;

		try {

			String userOid = spin.getAsString("USER_OID");
			session = HibernateUtil.getSession();
			MbrUser user = session.get(MbrUser.class, userOid);

			// Kullanıcı Kodu tanımlı olmalıdır
			if (user == null) {
				throw new KSPException(ErrorConstants.MY09_errorCode, "");
			}

			// Kullanıcı tipi ile üyenin türü ve tipi uyumlu olmalıdır.
			String userType = user.getMbrUserType().getUserMbrType();
			SP memSP = new SP();
			memSP.put("OID", user.getMbrIdOid());
			memSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memSP = ServiceExecuter.execute(memSP);
			String mbrClass = memSP.getAsString("MBR_CLASS_CODE");
			String mbrType = memSP.getAsString("MBR_TYPE_CODE");
			if ((userType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI) || userType.equals(KSPConstants.ARACI_KURULUS_KULLANICISI))) {
				if (!mbrClass.equals(KSPConstants.ARACI_KURULUS))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}
			if ((userType.equals(KSPConstants.IHRACCI_ANA_YETKILISI) || userType.equals(KSPConstants.IHRACCI_KULLANICISI))) {
				if (!mbrClass.equals(KSPConstants.IHRACCI))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}
			if (userType.equals(KSPConstants.MKK_KULLANICISI)) {
				if (!(mbrClass.equals(KSPConstants.DIGER) && mbrType.equals(KSPConstants.MKK)))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}
			if (userType.equals(KSPConstants.KAMU_KULLANICISI)) {
				if (!(mbrClass.equals(KSPConstants.DIGER) && mbrType.equals(KSPConstants.SPK)))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}

			if (userType.equals(KSPConstants.TCMB_KULLANICISI)) {
				if (!(mbrClass.equals(KSPConstants.DIGER) && mbrType.equals(KSPConstants.TCMB)))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}

			if (userType.equals(KSPConstants.TAKASBANK)) {
				if (!(mbrClass.equals(KSPConstants.DIGER) && mbrType.equals(KSPConstants.TAKAS)))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}
			else if (userType.equals(KSPConstants.TCMB_KULLANICISI)) {
				if (!(mbrClass.equals(KSPConstants.DIGER) && mbrType.equals(KSPConstants.TCMB)))
					throw new KSPException(ErrorConstants.TM337_errorCode, "");
			}

			// mesajı gönderen MKK değilse Kullanıcı ana yetkili olmalıdır

			SP userSP = new SP();
			userSP.put("USER_CODE", spin.getAsString("SENDER"));
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			MbrUser senderUser = session.get(MbrUser.class, userSP.getAsString("USER_OID"));

			String senderUserType = senderUser.getMbrUserType().getUserMbrType();
			if (!(senderUserType.equals(KSPConstants.MKK_KULLANICISI) || senderUserType.equals(KSPConstants.SISTEM_KULLANICISI))) {
				if (!(senderUserType.equals(KSPConstants.IHRACCI_ANA_YETKILISI)
				        || senderUserType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI)))
					throw new KSPException(ErrorConstants.MY25_errorCode, "");
				// Değişiklik yapılan kullanıcı ile değişiklik bildiren
				// kullanıcı aynı kurumda olmalıdır.
				if (!senderUser.getMbrIdOid().equals(user.getMbrIdOid())) {
					throw new KSPException(ErrorConstants.MY26_errorCode, "");
				}
			}

			// üye geçerlilik kontrolü yapılır
			SP spMem = new SP();
			spMem.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			spMem.put("MEMBER_ID", spin.get("SENDER_MEMBER"));
			spMem.put("USER_TYPE", spin.get("SENDER_TYPE"));
			spMem.put("MSG_TYPE", KSPConstants.YETKI);
			spMem.put("MSG_FUNCTION", AccessControlConstants.PURPOSE_UPDATE_CERTIFICATE);
			spMem.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			ServiceExecuter.execute(spMem);

			// Kullanıcı için MBR_USER_UPDATE_ENTRIES tablosuna daha önceden
			// girilmiş GR statüsünde güncelleme talebi bulunmamalıdır
			Query usQuery = session
			        .createQuery("select usr from MbrUserUpdateEntries usr where usr.mbrUserCodeOid =:mbrUserCodeOid and usr.opStat=:opStat ");
			usQuery.setParameter("mbrUserCodeOid", user.getObjid());
			usQuery.setParameter("opStat", AccessControlConstants.STATUS_ENTER);
			List<?> list = usQuery.list();
			if (list.size() > 0) {
				throw new KSPException(ErrorConstants.YT015_errorCode, "GR durumumda iptal talep kaydı olmamalıdır.");
			}

			// MBR_USER_UPDATE_ENTRIES tablosuna İşlem tipi Güncelleme olan, GR
			// statüsünde kayıt atılır.
			MbrUserUpdateEntries userUpEntry = new MbrUserUpdateEntries();
			userUpEntry.setMbrUserCodeOid(user.getObjid());
			userUpEntry.setAgentTypeOid(user.getAgentTypeOid());
			userUpEntry.setMbrIdOid(user.getMbrIdOid());
			userUpEntry.setOpStat(AccessControlConstants.STATUS_ENTER);
			userUpEntry.setOpType(AccessControlConstants.OP_UPDATE);
			userUpEntry.setFirstName(user.getFirstName());
			userUpEntry.setLastName(user.getLastName());
			userUpEntry.setTitle(user.getTitle());
			userUpEntry.setMernis(user.getMernis());
			userUpEntry.setTel(user.getTel());
			userUpEntry.setEmail(user.getEmail());
			userUpEntry.setCountryCodeOid(user.getCountryCodeOid());
			userUpEntry.setEntMbrUserCode(senderUser);
			userUpEntry.setEntranceDate(new MKKDateTime(true).toDateString());
			userUpEntry.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
			userUpEntry.setMbrUserType(user.getMbrUserType());
			userUpEntry.setDepartmentInfo(user.getDepartmentInfo());
			userUpEntry.setPortalUser(user.getPortalUser());
			userUpEntry.setEgksUser(user.getEgksUser());

			if (user.getOpStat().equals(AccessControlConstants.ISLEM_YAPAMAZ) && (user.getOpStatSubType().equals(KSPConstants.ISLEM_YAPAMAZ_SS)
			        || user.getOpStatSubType().equals(KSPConstants.SERTIFIKA_ASKIDA))) {
				userUpEntry.setMbrUserOpStat(KSPConstants.AKTIF);
			}
			else {
				userUpEntry.setMbrUserOpStat(user.getOpStat());
				userUpEntry.setMbrUserOpStatSubType(user.getOpStatSubType());
			}

			session.saveOrUpdate(userUpEntry);
			session.flush();

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_UPDATE_USER <br>
	 * <b>Amac: </b>Kullanıcı bilgilerinin güncellenmesini sağlar.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_UPDATE_USER)
	public SP updateUser(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {

			session = HibernateUtil.getSession();

			// Değişiklik işlemini talep eden kullanıcı bulunur
			String senderUser = spin.getAsString("SENDER");
			String note = spin.getAsString("NOT");
			String notTarihi = spin.getAsString("NOT_TARIHI");
			Date noteDate = "".equals(notTarihi) ? new MKKDateTime().getDateTime() : MKKDateTimeUtil.parseMKKDateFormattedString(notTarihi);

			MbrUser sdrUser = null;
			SP userSP = new SP();
			userSP.put("USER_CODE", senderUser);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);

			if (userSP.existsAndNotEmpty("USER_OID"))
				sdrUser = session.get(MbrUser.class, userSP.getAsString("USER_OID"));

			MbrUser user = session.get(MbrUser.class, spin.getAsString("USER_OID"));
			if (user == null) {
				throw new KSPException(ErrorConstants.MY09_errorCode, "kullanıcı kodu daha önce tanımlı olmalıdır");
			}

			// validate member - TM199
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			spIn.put("MEMBER_ID", spin.get("SENDER_MEMBER"));
			spIn.put("USER_TYPE", spin.get("SENDER_TYPE"));
			spIn.put("MSG_TYPE", KSPConstants.YETKI);
			spIn.put("MSG_FUNCTION", AccessControlConstants.PURPOSE_UPDATE_USER);
			spIn.put("SEND_OR_RECEIVE", "SENDER");
			ServiceExecuter.execute(spIn);

			/** MY51 Hata Kontrolü */
			if (spin.getAsString("ISLEM_DURUMU").equals(KSPConstants.ISLEM_YAPAMAZ)
			        && StringUtils.isEmpty(spin.getAsString("ISLEM_YAPAMAMA_NEDENI"))) {
				throw new KSPException(ErrorConstants.MY51_errorCode, "");
			}

			// İŞLEM YAPAMAZ durumundan PASIF durumuna geçiriliyorsa işlemş
			// yapan MKK Kullanıcısı olmalıdır.
			if (user.getOpStat().equals(KSPConstants.ISLEM_YAPAMAZ)) {
				if (spin.getAsString("ISLEM_DURUMU").equals(KSPConstants.PASIF)) {
					if (!spin.get("SENDER_MEMBER").toString().equals("MKK")) {
						throw new KSPException(ErrorConstants.MY35_errorCode, "İşlem Durumu=İşlem Yapamaz ise İşlem Yapamama Nedeni girilmelidir.");
					}
				}
			}

			// kullanıcı işlem durumu aktif olarak güncellendiyse
			if (spin.getAsString("ISLEM_DURUMU").equals(KSPConstants.AKTIF) &&
			        user.getOpStat().equals(KSPConstants.ISLEM_YAPAMAZ) && !user.getOpStatSubType().equals(KSPConstants.ISLEM_YAPAMAZ_SS)
			        && !spin.get("SENDER_MEMBER").toString().equals(KSPConstants.MKK_CODE)) {

				throw new KSPException(ErrorConstants.MY35_errorCode, "");
			}

			// Kullanıcı için MBR_USER_UPDATE_ENTRIES tablosuna daha önceden
			// girilmiş GR statüsünde güncelleme talebi bulunmamalıdır
			Query usQuery = session.createQuery("select usr from MbrUserUpdateEntries usr " +
			        "where usr.mbrUserCodeOid =:mbrUserCodeOid and usr.opStat=:opStat ");
			usQuery.setParameter("mbrUserCodeOid", user.getObjid());
			usQuery.setParameter("opStat", AccessControlConstants.STATUS_ENTER);
			List<?> list = usQuery.list();
			if (list.size() > 0) {
				throw new KSPException(ErrorConstants.YT015_errorCode, "GR durumumda iptal talep kaydı olmamalıdır.");
			}

			MbrUserUpdateEntries userUpEntry = new MbrUserUpdateEntries();
			userUpEntry.setMbrUserCodeOid(user.getObjid());
			userUpEntry.setMbrIdOid(spin.get("KURUM_OID").toString());
			userUpEntry.setOpType(AccessControlConstants.OP_UPDATE);
			userUpEntry.setOpStat(AccessControlConstants.STATUS_ENTER);
			userUpEntry.setMbrUserType(user.getMbrUserType());
			userUpEntry.setMernis(user.getMernis());
			userUpEntry.setMbrUserOpStat(spin.get("ISLEM_DURUMU").toString());

			if (!StringUtils.isEmpty(spin.getAsString("ISLEM_YAPAMAMA_NEDENI"))) {
				userUpEntry.setMbrUserOpStatSubType(spin.getAsString("ISLEM_YAPAMAMA_NEDENI"));
			}
			userUpEntry.setFirstName(spin.get("AD").toString());
			userUpEntry.setLastName(spin.get("SOYAD").toString());
			userUpEntry.setAgentTypeOid(spin.getAsString("TEMSILCI_TURU"));

			String cepNo = spin.get("ADRES_IRTIBAT_CEP_NO").toString();
			String email = spin.get("EMAIL_ADRESI").toString();

			if (StringUtils.isBlank(email))
				throw new KSPException(ErrorConstants.YT104_errorCode, "Email alanı zorunludur.");
			if (!email.equals("")) {
				Pattern p = Pattern.compile(KSPConstants.EMAIL_REG_EX);
				Matcher m = p.matcher(email);
				if (!m.matches())
					throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");
			}

			if (StringUtils.isBlank(cepNo))
				throw new KSPException(ErrorConstants.YT103_errorCode, "Cep Telefonu alanı zorunludur.");
			else {
				Pattern p = Pattern.compile(KSPConstants.MOBIL_REG_EX);
				Matcher m = p.matcher(cepNo);
				if (!m.matches())
					throw new KSPException(ErrorConstants.TH035_errorCode,
					        "Cep Telefonu en az 10, en fazla 14 nümerik değerden oluşmalıdır. Örnek1: 5357654321 Örnek2: 05357654321 Örnek3: 00905357654321");
			}
			userUpEntry.setEmail(email);
			userUpEntry.setTel(cepNo);
			userUpEntry.setEntMbrUserCode(sdrUser);
			userUpEntry.setCountryCodeOid(new CountryModel().findByCountryCode(KSPConstants.TURKIYE).getObjid());
			userUpEntry.setEntranceDate(new MKKDateTime(true).toDateString());
			userUpEntry.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
			userUpEntry.setNote(note);
			userUpEntry.setNoteDate(noteDate);
			if (spin.existsKey("DEPARTMAN") && !spin.getAsString("DEPARTMAN").isEmpty()) {
				userUpEntry.setDepartmentInfo((Department) session.get(Department.class, spin.getAsString("DEPARTMAN")));
			}
			userUpEntry.setPortalUser(spin.get("IS_PORTAL_USER").toBoolean() ? AccessControlConstants.YES_FLAG : AccessControlConstants.NO_FLAG);
			userUpEntry.setVerify(spin.existsKey("VERIFY") ? spin.getAsString("VERIFY") : "0");
			
			if (spin.existsAndNotBlank(PARAM_KEY_CERT_END_DATE))
				userUpEntry.setCertEndDate(spin.getAsString(PARAM_KEY_CERT_END_DATE));
			
			session.saveOrUpdate(userUpEntry);
			session.flush();
			AccessControlUtil.mbrUserUpdateLogger(userUpEntry, user, "UPDATEUSER");

			// make a success notification
			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			spout.put("KULLANICI_KODU", user.getMbrUsercode());
			spout.put("UPDATE_ENTRY_OID", userUpEntry.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_DELETE_USER <br>
	 * <b>Amac: </b>Sistemde herhangi bir işlem yapmamış olan kullanıcının silinmesini sağlar.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_DELETE_USER)
	public SP deleteUser(SP spin) throws KSPException {
		Session session = null;
		SP userSP = new SP();
		try {

			session = HibernateUtil.getSession();
			// Değişiklik işlemini talep eden kullanıcı bulunur
			String senderUser = spin.getAsString("SENDER");

			MbrUser sdrUser = null;
			userSP.put("USER_CODE", senderUser);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			if (userSP.existsAndNotEmpty("USER_OID"))
				sdrUser = session.get(MbrUser.class, userSP.getAsString("USER_OID"));

			/*
			 * Find the user with the given USER_CODE
			 * 
			 * Do not use AccessControlMyUtil.getDefinedUser () as it opens its own HibernateUtil and closes it after retrieval of the user. In this case, setting record status of the user and
			 * updating it causes a HibernateException.
			 */
			String userCode = spin.getAsString("USER_CODE");
			Query<?> queryUser = session.createQuery("select mbrUser from MbrUser mbrUser where mbrUser.mbrUsercode =:mbrUsercode ");
			queryUser.setParameter("mbrUsercode", userCode);
			List<?> list = queryUser.list();
			MbrUser user = null;
			if (1 == list.size()) {
				user = (MbrUser) list.get(0);
			}
			else {
				throw new KSPException(ErrorConstants.MY09_errorCode, "kullanıcı kodu daha önce tanımlı olmalıdır");
			}

			// If the user has a message sent it cannot be cancelled.
			Query<?> query = session.createQuery(
			        "select msg.objid from MbrUser user, Message msg  where user.mbrUsercode =:mbrUsercode and msg.sdrUsercodeOid=user.objid");
			query.setParameter("mbrUsercode", userCode);
			list = query.list();
			if (list.size() > 0) {
				throw new KSPException(ErrorConstants.YT004_errorCode, "kullanıcı işlem yapmamış olmalıdır");
			}

			list = null;
			// Kullanıcı için MBR_USER_UPDATE_ENTRIES tablosuna daha önceden
			// girilmiş iptal talebi bulunmamalıdır
			Query usQuery = session
			        .createQuery("select usr from MbrUserUpdateEntries usr where usr.mbrUserCodeOid =:mbrUserCodeOid and usr.opStat=:opStat ");
			usQuery.setParameter("mbrUserCodeOid", user.getObjid());
			usQuery.setParameter("opStat", AccessControlConstants.STATUS_ENTER);
			list = usQuery.list();
			if (list.size() > 0) {
				throw new KSPException(ErrorConstants.YT015_errorCode, "GR durumumda iptal talep kaydı olmamalıdır.");
			}

			// MBR_USER_UPDATE_ENTRIES tablosuna İPTAL tipinde, durumu GR olan
			// bir kayıt atılır.
			MbrUserUpdateEntries userUpEntry = new MbrUserUpdateEntries();
			userUpEntry.setMbrUserCodeOid(user.getObjid());
			userUpEntry.setMbrIdOid(user.getMbrIdOid());
			userUpEntry.setOpType(AccessControlConstants.OP_CANCEL);
			userUpEntry.setOpStat(AccessControlConstants.STATUS_ENTER);

			userUpEntry.setEntMbrUserCode(sdrUser);
			userUpEntry.setEntranceDate(new MKKDateTime(true).toDateString());
			userUpEntry.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
			userUpEntry.setDepartmentInfo(user.getDepartmentInfo());
			session.saveOrUpdate(userUpEntry);
			session.flush();
			AccessControlUtil.mbrUserUpdateLogger(userUpEntry, user, "DELETEUSER");

			// make a success notification
			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_UPDATE_USER_NOTE <br>
	 * <b>Amac: </b>Yeni Kullanıcı tanımlama servisi.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_UPDATE_USER_NOTE)
	public SP updateNote(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();
			String mbrUserEntriesOid = spin.getAsString("OBJID");
			String note = spin.getAsString("NOTE");
			String notTarihi = spin.getAsString("NOTE_DATE");
			Date noteDate = "".equals(notTarihi) ? new MKKDateTime().getDateTime() : MKKDateTimeUtil.parseMKKDateFormattedString(notTarihi);
			MbrUserUpdateEntries muue = session.get(MbrUserUpdateEntries.class, mbrUserEntriesOid);
			muue.setNote(note);
			muue.setNoteDate(noteDate);
			session.update(muue);
			session.flush();
			// make the notification
			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_GET_USER_NOTES <br>
	 * <b>Amac: </b>Yeni Kullanıcı tanımlama servisi.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_USER_NOTES)
	public SP getNotes(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();

			String type = spin.getAsString("TYPE");
			if ("YT13_NOTE".equals(type)) {
				String mbrUserEntriesOid = spin.getAsString("OBJID");
				MbrUserUpdateEntries muue = session.get(MbrUserUpdateEntries.class, mbrUserEntriesOid);
				if (null != muue) {
					spout.put("NOTE_DATE", null == muue.getNoteDate() ? "" : MKKDateTimeUtil.formatAsMKKDate(muue.getNoteDate()));
					spout.put("NOTE", muue.getNote());
				}
				return spout;
			}
			else {
				String userCode = spin.getAsString("USER_CODE");
				/** Return All Notes */
				StringBuilder sqlStr = new StringBuilder();
				sqlStr.append(
				        "select mue from MbrUserUpdateEntries mue, MbrUser mu where mue.mbrUserCodeOid=mu.objid and mu.mbrUsercode =:userCode ");
				sqlStr.append(" and mue.opStat='ON' and mue.opType='U' ");
				sqlStr.append(" and (mue.note is not null) order by mue.noteDate desc ");
				Query<?> query = session.createQuery(sqlStr.toString());
				query.setParameter("userCode", userCode);
				List<?> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					MbrUserUpdateEntries mue = (MbrUserUpdateEntries) list.get(i);
					if (!StringUtils.isEmpty(mue.getNote())) {
						spout.put("TABLE", i, "NOTE", mue.getNote());
					}
					if (null != mue.getNoteDate()) {
						spout.put("TABLE", i, "NOTE_DATE", MKKDateTimeUtil.formatAsMKKDate(mue.getNoteDate()));
					}
					HibernateUtil.evict(mue);
				}
				return spout;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}
	
	/**
	 * 
	 * @param 	mbrUserTypeOid
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static MbrUserType getMbrUserTypeByOid(String mbrUserTypeOid) throws KSPException {
		MbrUserType mbrUserType = null;
		try {
			Session session = HibernateUtil.getSession();

			Query<MbrUserType> query = session.createQuery("select mbrUserType from MbrUserType mbrUserType where mbrUserType.objid=:mbrUserTypeOid");
			query.setParameter(QUERY_PARAM_MBR_USER_TYPE_OID, mbrUserTypeOid);
			List<MbrUserType> list = query.list();
			if (!list.isEmpty())
				mbrUserType = list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return mbrUserType;
	}

}