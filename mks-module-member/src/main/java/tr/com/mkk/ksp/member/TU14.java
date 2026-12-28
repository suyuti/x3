package tr.com.mkk.ksp.member;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES3;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_FAKS_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_IL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ILCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_SEMT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_TEL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_WEB;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_YABANCI_BOLGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAG_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IP_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IP_NUM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LISTFORADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SURNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CityModel;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MbrAuthContacts;
import tr.com.mkk.ksp.member.orm.MbrIPAdresses;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberEntry;

/**
 * Üye tanımlar, günceller veya siler.
 * 
 * @author fseyhan
 */

@Component(name = MksComponent.Member)
public class TU14 implements KSPConstants, ErrorConstants {
	
	/**
	 * Üyeye ait temel bilgilerin yanısıra iletişim, irtibat ve IP bilgileri için giriş kaydı oluşturur.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_TU14_NEW_ENTRY)
	public SP newEntry(SP spIn) throws KSPException {
		String msgFuncOidEntry = MemberUtil.getMessageFunctionOid(KSPConstants.MSG_PURPOSE_TU14_MEMBER_ENTRY);

		String tradeRegNo   = spIn.getAsString("TRADEREFNUMBER");
		String tradeRegDept = spIn.getAsString("TRADEREGOFFICE");
		String tradeRegDate = spIn.getAsString("TRADEREGDATE");
		String mbrId        = spIn.getAsString("MBR_ID");
		String countyCode   = spIn.getAsString("ADRES_IRTIBAT_ILCE");
		String cityCode     = spIn.getAsString("ADRES_IRTIBAT_IL");
		String sendMember   = spIn.getAsString("SEND_MEMBER");
		String mbrUserEntry = spIn.getAsString("USER");
		String country      = spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ULKE);

		try {
			Session session = HibernateUtil.getSession();

			Member sendMbr = MemberUtil.getMember(sendMember);
			Member mbr = MemberUtil.getMember(mbrId);
			if (null == sendMbr)
				throw new KSPException(U090_errorCode, "Dekont Gönderim Yeri Üye Kodu sistemde tanımlı olmalıdır.");

			if (null != MemberUtil.getMemberEntry("", mbrId, MemberConstants.OP_STAT_ADRES_ENTRY, ""))
				throw new KSPException(U075_errorCode, "Üye giriş tablosunda aynı üye koduna ait durum kodu 'giriş' olan başka bir kayıt olmamalıdır");

			City city = new CityModel().findByCityCode(cityCode);
			if (MemberConstants.TURKIYE.equals(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ULKE))) {
				if (null == city)
					throw new KSPException(TM227_errorCode, "İrtibat adresindeki 'İl' bilgisi sistemde tanımlı olmalıdır.");

				if (!"".equals(countyCode)) {
					County county = CacheUtil.getCountyByCityAndCountyCode(cityCode, countyCode);

					if (county == null)
						throw new KSPException(TM232_errorCode, "Ilçe kodu COUNTIES listesinde tanımlı olmalıdır");

					if (!county.getCity().equals(city))
						throw new KSPException(TM55_errorCode, "İl ve ilçe uyumlu olmalıdır.");
				}
			}

			if ((StringUtils.equals(MemberConstants.TURKIYE, country) && !MKKDateTimeUtil.isBeforeDate(new MKKDateTime(tradeRegDate), new MKKDateTime(true)))
			        || (!StringUtils.equals(MemberConstants.TURKIYE, country) && StringUtils.isNotBlank(tradeRegDate) && !(MKKDateTimeUtil.isBeforeDate(new MKKDateTime(tradeRegDate), new MKKDateTime(true)))))
				throw new KSPException(U078_errorCode, "Ticaret sicil tarihi, güncel tarihten küçük olmalıdır.");

			MbrAuthContacts authContactInf = null;
			Date today = new MKKDateTime().getDateTime();
			
			for (int i = 0; i < spIn.getSize(PARAM_KEY_LIST); ++i) {
				String email = spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_EMAIL);
				validateEmail(email);
				
				authContactInf = new MbrAuthContacts();
				authContactInf.setFirstName(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME));
				authContactInf.setSurName(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_SURNAME));
				authContactInf.setTitle(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TITLE));
				authContactInf.setTel(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TEL));
				authContactInf.setEmail(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_EMAIL));
				authContactInf.setCommunicationType(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_COM_TYPE));
				authContactInf.setMbrIdOid(mbr.getObjid());
				authContactInf.setOpStat(KSPConstants.OP_STAT_GIRIS);
				authContactInf.setProcessDate(today);
				authContactInf.setAuthReference(String.valueOf(SequenceGenerator.getNextValue("SEQ_AUTH_CONTACT_INF_AUF_REF")));
				
				EntityUtil.saveOrUpdateEntity(authContactInf);
			}

			MbrIPAdresses mbrIpAdress = null;
			for (int i = 0; i < spIn.getSize(PARAM_KEY_IP_LIST); ++i) {
				mbrIpAdress = new MbrIPAdresses();
				mbrIpAdress.setMbrIdOid(mbr.getObjid());
				mbrIpAdress.setIpNumber(spIn.getAsString(PARAM_KEY_IP_LIST, i, PARAM_KEY_IP_NUM));
				mbrIpAdress.setConnectionType(spIn.getAsString(PARAM_KEY_IP_LIST, i, PARAM_KEY_BAG_TURU));
				mbrIpAdress.setStartingDate(spIn.getAsString(PARAM_KEY_IP_LIST, i, PARAM_KEY_TARIH));
				mbrIpAdress.setIpReference(String.valueOf(SequenceGenerator.getNextValue("SEQ_MBR_IP_ADDRESSES_REF")));
				mbrIpAdress.setOpStat(KSPConstants.OP_STAT_GIRIS);
				
				EntityUtil.saveOrUpdateEntity(mbrIpAdress);
			}

			MemberEntry mbrEntry = newMemberEntry(mbrId, sendMbr.getObjid(), tradeRegNo, tradeRegDept, tradeRegDate, msgFuncOidEntry, mbrUserEntry, new MKKDateTime().getDateTime(), mbr);
			setTempAddressForEntry(spIn, mbrEntry);
			
			session.flush();

			spIn.put(PARAM_KEY_TYPE, KSPConstants.UYE);
			spIn.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);

			return spIn;
		}
		catch (KSPException e) {
			spIn.put(PARAM_KEY_TYPE, KSPConstants.UYE);
			spIn.put(PARAM_KEY_ERROR_CODE, e.getCode());
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spIn;
	}

	/**
	 * Üyeye ait temel bilgilerin yanısıra iletişim, irtibat, banka ve yetki bilgilerini günceller. 
	 * Üyede açılmış olması gereken havuz hesaplarını kontrol eder, tanımlı olmayanları açar.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_TU14_UPDATE)
	public SP update(SP spIn) throws KSPException {
		String tradeRegNo   = spIn.getAsString("TRADEREFNUMBER");
		String tradeRegDept = spIn.getAsString("TRADEREGOFFICE");
		String tradeRegDate = spIn.getAsString("TRADEREGDATE");
		String mbrId        = spIn.getAsString("MBR_ID");
		String countyCode   = spIn.getAsString("ADRES_IRTIBAT_ILCE");
		String cityCode     = spIn.getAsString("ADRES_IRTIBAT_IL");
		String sendMember   = spIn.getAsString("SEND_MEMBER");
		String mbrUserEntry = spIn.getAsString("USER");
		String country      = spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ULKE);

		String msgFuncOidUpdate = MemberUtil.getMessageFunctionOid(KSPConstants.MSG_PURPOSE_TU14_MEMBER_UPDATE);
		
		try {
			Member sendMbr = MemberUtil.getMember(sendMember);
			Member mbr = MemberUtil.getMember(mbrId);
			if (null == sendMbr)
				throw new KSPException(U090_errorCode, "Dekont Gönderim Yeri Üye Kodu sistemde tanımlı olmalıdır.");

			if (null != MemberUtil.getMemberEntry("", mbrId, MemberConstants.OP_STAT_ADRES_ENTRY, ""))
				throw new KSPException(U075_errorCode, "Üye giriş tablosunda aynı üye koduna ait durum kodu 'giriş' olan başka bir kayıt olmamalıdır");

			SP spAuthContactInf = MemberUtil.getAuthContactInf(sendMbr.getObjid(), KSPConstants.OP_STAT_GIRIS);
			if (!spAuthContactInf.isEmpty())
				throw new KSPException(TU022_errorCode, "Mevcut irtibat yetkilileri giriş tablosunda aynı üye koduna ait durum kodu 'giriş' olan başka bir kayıt olmamalıdır");

			City city = new CityModel().findByCityCode(cityCode);
			if (MemberConstants.TURKIYE.equals(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ULKE))) {
				if (null == city)
					throw new KSPException(TM227_errorCode, "İl kodu CITIES listesinde tanımlı olmalıdır");

				if (!"".equals(countyCode)) {
					County county = CacheUtil.getCountyByCityAndCountyCode(cityCode, countyCode);

					if (county == null)
						throw new KSPException(TM232_errorCode, "Ilçe kodu COUNTIES listesinde tanımlı olmalıdır");

					if (!county.getCity().equals(city))
						throw new KSPException(TM55_errorCode, "İl ve ilçe uyumlu olmalıdır.");
				}
			}

			if ((StringUtils.equals(MemberConstants.TURKIYE, country) && !MKKDateTimeUtil.isBeforeDate(new MKKDateTime(tradeRegDate), new MKKDateTime(true)))
			        || (!StringUtils.equals(MemberConstants.TURKIYE, country) && StringUtils.isNotBlank(tradeRegDate) && !(MKKDateTimeUtil.isBeforeDate(new MKKDateTime(tradeRegDate), new MKKDateTime(true)))))
				throw new KSPException(U078_errorCode, "Ticaret sicil tarihi, güncel tarihten küçük olmalıdır.");

			MbrAuthContacts authContactInf = null;
			for (int i = 0; i < spIn.getSize(PARAM_KEY_LIST); ++i) {
				authContactInf = new MbrAuthContacts();
				
				String email = spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_EMAIL);
				validateEmail(email);
				
				String cepNo = spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TEL);
				if (StringUtils.isBlank(cepNo))
					throw new KSPException(ErrorConstants.YT103_errorCode, "Cep Telefonu alanı zorunludur.");
				else {
					Pattern p = Pattern.compile(KSPConstants.MOBIL_REG_EX);
					Matcher m = p.matcher(cepNo);
					if (!m.matches())
						throw new KSPException(ErrorConstants.TH035_errorCode, "Cep Telefonu en az 10, en fazla 14 nümerik değerden oluşmalıdır. Örnek1: 5357654321 Örnek2: 05357654321 Örnek3: 00905357654321");
				}

				authContactInf.setFirstName(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME));
				authContactInf.setSurName(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_SURNAME));
				authContactInf.setTitle(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TITLE));
				authContactInf.setTel(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TEL));
				authContactInf.setEmail(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_EMAIL));
				authContactInf.setCommunicationType(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_COM_TYPE));
				authContactInf.setMbrIdOid(mbr.getObjid());
				authContactInf.setOpStat(KSPConstants.OP_STAT_GUNCELLEME);
				authContactInf.setProcessDate(new MKKDateTime().getDateTime());
				if (spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_REF).equals(""))
					authContactInf.setAuthReference(String.valueOf(SequenceGenerator.getNextValue("SEQ_AUTH_CONTACT_INF_AUF_REF")));
				else
					authContactInf.setAuthReference(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_REF));
				
				EntityUtil.saveOrUpdateEntity(authContactInf);
			}

			HashMap<String, MbrIPAdresses> ipAdressMap = getMemberIpAddressMap(spIn.getAsString("MBR_ID_OID"));

			MbrIPAdresses tempIPAddress;
			MbrIPAdresses mbrIpAdress = null;
			String objid;
			for (int i = 0; i < spIn.getSize(PARAM_KEY_IP_LIST); ++i) {
				objid = spIn.getAsString(PARAM_KEY_IP_LIST, i, PARAM_KEY_OID);
				tempIPAddress = ipAdressMap.get(objid);

				if ((tempIPAddress == null || !StringUtils.equals(tempIPAddress.getIpNumber(), spIn.getAsString(PARAM_KEY_IP_LIST, i, PARAM_KEY_IP_NUM))
				        || !tempIPAddress.getConnectionType().equals(spIn.getAsString(PARAM_KEY_IP_LIST, i, PARAM_KEY_BAG_TURU))
				        || !MKKDateTimeUtil.parseMKKDateFormattedString(tempIPAddress.getStartingDate()).equals(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_IP_LIST, i, PARAM_KEY_TARIH))))
				        && ((MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toString())).compareTo(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_TARIH).toString())) > 0))
					throw new KSPException("Başlangıç/Geçerlilik Tarihi güncel tarihten küçük girilmemelidir.");
			}
			
			SP mbrIpAddInf = MemberUtil.getMbrIpAdresses(mbr.getObjid(), KSPConstants.ONAY);

			MbrIPAdresses currentIpAdd;
			String currentRefNo;
			boolean isExists;
			for (int i = 0; i < mbrIpAddInf.getSize(PARAM_KEY_LIST); i++) {
				currentRefNo = mbrIpAddInf.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_REF);
				isExists = false;
				for (int j = 0; j < spIn.getSize(PARAM_KEY_IP_LIST); j++)
					if (currentRefNo.equals(spIn.getAsString(PARAM_KEY_IP_LIST, j, PARAM_KEY_REF))) {
						isExists = true;
						break;
					}

				if (!isExists) {
					currentIpAdd = MemberUtil.getMbrIpAddByRef(currentRefNo, KSPConstants.ONAY);
					// Create new SG record
					MbrIPAdresses deletedIpAdd = new MbrIPAdresses();
					deletedIpAdd.setMbrIdOid(currentIpAdd.getMbrIdOid());
					deletedIpAdd.setIpNumber(currentIpAdd.getIpNumber());
					deletedIpAdd.setConnectionType(currentIpAdd.getConnectionType());
					deletedIpAdd.setStartingDate(currentIpAdd.getStartingDate());
					deletedIpAdd.setIpReference(currentIpAdd.getIpReference());
					deletedIpAdd.setOpStat(KSPConstants.OP_STAT_SILME_GIRIS);

					EntityUtil.saveOrUpdateEntity(deletedIpAdd);
				}
			}

			String opType;
			for (int i = 0; i < spIn.getSize(PARAM_KEY_IP_LIST); i++) {
				opType = spIn.getAsString(PARAM_KEY_IP_LIST, i, PARAM_KEY_OP_TYPE);
				if (StringUtils.isBlank(opType))
					continue;

				mbrIpAdress = new MbrIPAdresses();

				// Create new GN record
				if (opType.equals(KSPConstants.OP_TYPE_UPDATE) && spIn.existsAndNotBlank(PARAM_KEY_IP_LIST, i, PARAM_KEY_REF)) {
					currentIpAdd = MemberUtil.getMbrIpAddByRef(spIn.getAsString(PARAM_KEY_IP_LIST, i, PARAM_KEY_REF), KSPConstants.ONAY);
					mbrIpAdress.setOpStat(KSPConstants.OP_STAT_GUNCELLEME);
					mbrIpAdress.setIpReference(currentIpAdd.getIpReference());
				}
				else { // Create new GR record
					mbrIpAdress.setOpStat(KSPConstants.OP_STAT_GIRIS);
					mbrIpAdress.setIpReference(String.valueOf(SequenceGenerator.getNextValue("SEQ_MBR_IP_ADDRESSES_REF")));
				}

				mbrIpAdress.setMbrIdOid(mbr.getObjid());
				mbrIpAdress.setIpNumber(spIn.getAsString(PARAM_KEY_IP_LIST, i, PARAM_KEY_IP_NUM));
				mbrIpAdress.setConnectionType(spIn.getAsString(PARAM_KEY_IP_LIST, i, PARAM_KEY_BAG_TURU));
				mbrIpAdress.setStartingDate(spIn.getAsString(PARAM_KEY_IP_LIST, i, PARAM_KEY_TARIH));

				EntityUtil.saveOrUpdateEntity(mbrIpAdress);
			}

			MemberEntry mbrEntry = newMemberEntry(mbrId, sendMbr.getObjid(), tradeRegNo, tradeRegDept, tradeRegDate, msgFuncOidUpdate, mbrUserEntry, new MKKDateTime().getDateTime(), mbr);
			setTempAddressForUpdateEntry(spIn, mbrEntry);
			
			HibernateUtil.getSession().flush();

			spIn.put(PARAM_KEY_TYPE, KSPConstants.UYE);
			spIn.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);

			return spIn;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}
	
	/**
	 * Member_Entries tablosuna TU14 ekranındamn üye giriş kaydı atar.
	 * 
	 * @param mbrId
	 * @param sendMbrObjId
	 * @param tradeRegNo
	 * @param tradeRegDept
	 * @param tradeRegDate
	 * @param msgFuncOid
	 * @param mbrUserEntry
	 * @param entryDate
	 * @return
	 * @throws KSPException
	 */
	private static MemberEntry newMemberEntry(String mbrId, String sendMbrObjId, String tradeRegNo, String tradeRegDept,
	        String tradeRegDate, String msgFuncOid, String mbrUserEntry, Date entryDate, Member member) throws KSPException {
		MemberEntry mbrEntry = null;
		try {
			Session session = HibernateUtil.getSession();
			
			mbrEntry = new MemberEntry();
			mbrEntry.setMbrId(mbrId);
			mbrEntry.setTrdRegNo(tradeRegNo);
			mbrEntry.setTrdRegOffice(tradeRegDept);
			mbrEntry.setTrdRegDate(tradeRegDate);
			mbrEntry.setOpStat(MemberConstants.OP_STAT_ADRES_ENTRY);
			mbrEntry.setMsgFunctionOid(msgFuncOid);
			mbrEntry.setSendMember(sendMbrObjId);
			mbrEntry.setMbrUserEntry(mbrUserEntry);
			mbrEntry.setEntryDate(entryDate);
            mbrEntry.setTaxNo(member.getTaxNo());   
            mbrEntry.setTaxoffice(member.getTaxoffice());
            mbrEntry.setMersisTitle(member.getMersisTitle());
            mbrEntry.setMersisCode(member.getMersisCode());
            mbrEntry.setGibTitle(member.getGibTitle());
			
			session.save(mbrEntry);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return mbrEntry;
	}
	
	/**
	 * 
	 * @param spIn
	 * @param mbrEntry
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void setTempAddressForUpdateEntry(SP spIn, MemberEntry mbrEntry) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String addrOid = spIn.getAsString("ADRES_OBJID");
			
			Query<Address> query = session.createQuery("select addr from Address addr where addr.objid = :addrOid ");
			query.setParameter("addrOid", addrOid);
			List<Address> list = query.list();
			
			Address address;
			if (!list.isEmpty())
				address = list.get(0);
			else
				throw new KSPException("Güncellenecek adres kaydı ADDRESSES tablosunda var olan bir kayıt olmalıdır.");

			String countryCode = spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ULKE);
			String cityCode    = countryCode.equals(KSPConstants.TURKIYE) ? spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_IL) : spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL);
			String state       = countryCode.equals(KSPConstants.TURKIYE) ? "" : spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_YABANCI_BOLGE);
			
			TempAddress tempAddress = new TempAddress();
			tempAddress.setMbrEntry(mbrEntry);
			tempAddress.setAddressType(KSPConstants.ADRES_IRTIBAT);
			tempAddress.setTel(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_TEL_NO));
			tempAddress.setMobile("");
			tempAddress.setFax(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_FAKS_NO));
			tempAddress.setWebSite(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_WEB));
			tempAddress.setDistrict(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_SEMT));
			tempAddress.setPostalCode(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU));
			tempAddress.setTownship(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ILCE));
			tempAddress.setState(state);
			tempAddress.setAddressClass(ADRES_IRTIBAT);
			tempAddress.setAddress1(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ADRES1));
			tempAddress.setAddress2(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ADRES2));
			tempAddress.setAddress3(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ADRES3));
			tempAddress.setAdnksCheck(ADRESS_ADNKS_NO);
			if (StringUtils.equals(countryCode, KSPConstants.TURKIYE)) {
				City city2 = new CityModel().findByCityCode(cityCode);
				tempAddress.setCityIdOId(city2 != null ? city2.getObjid() : null);
			}
			else {
				tempAddress.setCityName(cityCode);
			}
			
			tempAddress.setOpStat(KSPConstants.OP_STAT_GIRIS);
			tempAddress.setCountryCode(countryCode);
			tempAddress.setUpdatingAddress(address);
			tempAddress.setEntryMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			if (KSPConstants.TURKIYE.equals(countryCode)) {
				tempAddress.setState(null);
				tempAddress.setCityName(null);
			}
			else {
				tempAddress.setCityIdOId(null);
				tempAddress.setTownship(null);
				tempAddress.setDistrict(null);
			}
			
			tempAddress.setEntryDate(Calendar.getInstance().getTime());

			int[] x = new int[3];
			int j = 0;
			for (int i = 0; i < spIn.getSize(PARAM_KEY_LIST); i++) {
				if (spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_COM_TYPE).equals("IY")) {
					x[j] = i;
					++j;
				}
			}

			if (j > 0)
				tempAddress.setEmail1(spIn.getAsString(PARAM_KEY_LIST, x[0], PARAM_KEY_EMAIL));

			if (j > 1)
				tempAddress.setEmail2(spIn.getAsString(PARAM_KEY_LIST, x[1], PARAM_KEY_EMAIL));

			if (j > 2)
				tempAddress.setEmail3(spIn.getAsString(PARAM_KEY_LIST, x[2], PARAM_KEY_EMAIL));
			
			EntityUtil.saveOrUpdateEntity(tempAddress);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param spIn
	 * @param mbrEntry
	 * @throws KSPException
	 */
	private static void setTempAddressForEntry(SP spIn, MemberEntry mbrEntry) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String countryCode = spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ULKE);
			String cityCode    = countryCode.equals(KSPConstants.TURKIYE) ? spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_IL) : spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL);
		
			TempAddress tempAddress;
			tempAddress = new TempAddress();
			tempAddress.setMbrEntry(mbrEntry);
			tempAddress.setAddressType("I");
			tempAddress.setTel(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_TEL_NO));
			tempAddress.setFax(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_FAKS_NO));
			tempAddress.setWebSite(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_WEB));
			tempAddress.setDistrict(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_SEMT));
			tempAddress.setPostalCode(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU));
			tempAddress.setTownship(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ILCE));
			tempAddress.setState(!countryCode.equals(KSPConstants.TURKIYE) ? spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_YABANCI_BOLGE) : "");
			tempAddress.setAddressClass(ADRES_IRTIBAT);
			tempAddress.setAddress1(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ADRES1));
			tempAddress.setAddress2(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ADRES2));
			tempAddress.setAddress3(spIn.getAsString(PARAM_KEY_ADRES_IRTIBAT_ADRES3));
			tempAddress.setOpStat(KSPConstants.OP_STAT_GIRIS);
			tempAddress.setCountryCode(countryCode);
			tempAddress.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			tempAddress.setEntryMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			tempAddress.setEntryDate(Calendar.getInstance().getTime());
			tempAddress.setAdnksCheck(KSPConstants.ADRESS_ADNKS_NO);
			
			if (spIn.existsAndNotEmpty(PARAM_KEY_LISTFORADDRESS, 0, PARAM_KEY_EMAIL))
				tempAddress.setEmail1(spIn.getAsString(PARAM_KEY_LISTFORADDRESS, 0, PARAM_KEY_EMAIL));
			
			if (spIn.existsAndNotEmpty(PARAM_KEY_LISTFORADDRESS, 1, PARAM_KEY_EMAIL))
				tempAddress.setEmail2(spIn.getAsString(PARAM_KEY_LISTFORADDRESS, 1, PARAM_KEY_EMAIL));
			
			if (spIn.existsAndNotEmpty(PARAM_KEY_LISTFORADDRESS, 2, PARAM_KEY_EMAIL))
				tempAddress.setEmail3(spIn.getAsString(PARAM_KEY_LISTFORADDRESS, 2, PARAM_KEY_EMAIL));

			if (countryCode.equals(KSPConstants.TURKIYE)) {
				City city = new CityModel().findByCityCode(cityCode);
				tempAddress.setCityIdOId(city != null ? city.getObjid() : null);
			}
			else {
				tempAddress.setCityName(cityCode);
			}
			
			session.save(tempAddress);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Üye tanımlar. Üyeye ait iletişim, irtibat, banka ve yetki bilgilerini oluşturur. Hesap ekranından açılamayan, üyeye ait havuz hesaplarını açar.
	 * 
	 * @param mbrId
	 * @param sendMbrObjId
	 * @param tradeRegNo
	 * @param tradeRegDept
	 * @param tradeRegDate
	 * @param msgFuncOid
	 * @param mbrUserEntry
	 * @param entryDate
	 * @param msgOid
	 * @param country
	 * @return
	 * @throws KSPException
	 */
	private static void validateEmail(String email) throws KSPException {
		try {
			if (!email.equals("")) {
				Pattern p = Pattern.compile(EMAIL_REG_EX);
				Matcher m = p.matcher(email);
				if (!m.matches())
					throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static HashMap<String, MbrIPAdresses> getMemberIpAddressMap(String mbrIdOid) throws KSPException {
		HashMap<String, MbrIPAdresses> ipAdressMap = new HashMap<>();
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mbrIp from MbrIPAdresses mbrIp     ");
			queryBuilder.append(" where mbrIp.mbrIdOid = :mbrIdOid         ");
			queryBuilder.append("   and mbrIp.recordStatus = :recordStatus ");
			queryBuilder.append("   and mbrIp.opStat = :opStat             ");

			Session session = HibernateUtil.getSession();

			Query<MbrIPAdresses> query = session.createQuery(queryBuilder.toString());
			query.setParameter("mbrIdOid"    , mbrIdOid);
			query.setParameter("recordStatus", KSPConstants.STATUS_ACTIVE);
			query.setParameter("opStat"      , KSPConstants.OP_STAT_ONAY);

			List<MbrIPAdresses> listIp = query.list();
			
			for (MbrIPAdresses mbrIPAdresses : listIp)
				ipAdressMap.put(mbrIPAdresses.getObjid(), mbrIPAdresses);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return ipAdressMap;
	}
}