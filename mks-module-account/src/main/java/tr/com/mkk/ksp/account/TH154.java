package tr.com.mkk.ksp.account;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.exception.ConstraintViolationException;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.Mernis;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Hesap kimlik eşleştirme işlemi gerçekleşmeden önce kimlik bilgileri yaratılır.
 * 
 * @author fseyhan
 */
public class TH154 implements KSPConstants, ErrorConstants {

	/**
	 * Yatırımcı sicil numarasını üretir.
	 * 
	 * @return üretilen biricik sicil numarası
	 * @throws KSPException
	 */
	private static String getCRIRegNo() throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator("SEQ_REGISTERY_ID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;

	}

	/**
	 * Kimlik bilgilerini yaratır.Geçici kimlik bilgilerinden kalıcı kimlik bilgilerini oluşturur. Kimliğin yaratılabilmesi için mernis ve maliye durumlarının 'kabul' olması gerekir.
	 * 
	 * @param tempInvWithoutAccount geçici kimlik bilgilerini tutan nesne
	 * @throws KSPException
	 */
	public static Investor createInvestor(TempInvWithoutAccount tempInvestor) throws KSPException {

		Session session = null;
		Investor investor = null;
		try {
			session = HibernateUtil.getSession();
			String domReal = tempInvestor.getForeignFlg();
			String real = tempInvestor.getGercekTuzel();
			String mernisNo = tempInvestor.getMernis() != null ? tempInvestor.getMernis().toString() : null;

			if ((domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) || (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK))) {
				Investor invErr = AccountUtil.getInvestorByMernis(tempInvestor.getMernis());
				if (invErr != null) {
					throw new KSPException(Y166_errorCode, "Sistemde aynı mernis numarasına ait kayıt var. Sicil : {0}", new String[] { String.valueOf(invErr.getRegistryNo()) });
				}
			}
			else if (!(domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK))) {
				Investor invErr = AccountUtil.getInvestorByTitle(tempInvestor.getTitle(), "");
				if (invErr != null) {
					throw new KSPException(Y167_errorCode, "Unvan değiştirildiyse INVESTORS listesinde aynı unvan olmamalıdır. Sicil : {0}", new String[] { String.valueOf(invErr.getRegistryNo()) });
				}
			}

			if (tempInvestor.getTaxNo() != null && !tempInvestor.getTaxNo().equals("")) {
				// Vergi no girildi ise
				if (AccountUtil.getInvestorByTaxNo(tempInvestor.getTaxNo(), AKTIF) != null) {
					throw new KSPException(Y085_errorCode, "Vergi Kimlik Numarasi, sistemde tanimli olmamalidir.");
				}
			}

			investor = new Investor();
			// Sicil yaratan mbr_id
			investor.setRegistryCreatorMember(tempInvestor.getMember());
			investor.setRegistryNo(Integer.parseInt(getCRIRegNo()));
			investor.setRegNoDate(new MKKDateTime().getDateTime());
			investor.setForeignFlg(domReal);
			investor.setGercekTuzel(real);
			investor.setTaxpayerType(tempInvestor.getTaxpayerType());
			investor.setQualificationStat(PASIF);
			investor.setInvStat(AKTIF);
			investor.setMkFlag(tempInvestor.getMkFlag());

			investor.setRecordStatus(STATUS_ACTIVE);

			if ((domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) ||
					(domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && mernisNo != null)) {
				investor.setFirstName(tempInvestor.getFirstName());
				investor.setLastName(tempInvestor.getLastName());
				investor.setMernis(tempInvestor.getMernis());
				investor.setBirthDate(MKKDateTimeUtil.formatAsMKKDate(tempInvestor.getBirthDate()));
				investor.setTaxNo(tempInvestor.getTaxNo());
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
				investor.setTitle(tempInvestor.getTitle());
				investor.setSector(tempInvestor.getSector());
				investor.setSubSector(tempInvestor.getSubSector());
				investor.setTaxNo(tempInvestor.getTaxNo());
				investor.setTaxDept(tempInvestor.getTaxDept());
				investor.setLei(tempInvestor.getLei());
				investor.setMersis(tempInvestor.getMersis());
				investor.setMersisTitle(tempInvestor.getMersisTitle());
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
				investor.setTitle(tempInvestor.getTitle());
				investor.setSector(tempInvestor.getSector());
				investor.setSubSector(tempInvestor.getSubSector());
				investor.setTaxNo(tempInvestor.getTaxNo());
				investor.setTaxDept(tempInvestor.getTaxDept());
				investor.setLei(tempInvestor.getLei());
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
				investor.setTitle(tempInvestor.getTitle());
				investor.setTaxNo(tempInvestor.getTaxNo());
				investor.setTaxDept(tempInvestor.getTaxDept());
				investor.setLei(tempInvestor.getLei());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && null == mernisNo) {
				investor.setFirstName(tempInvestor.getFirstName());
				investor.setLastName(tempInvestor.getLastName());
				investor.setIdSerialNo(tempInvestor.getIdSerialNo());
				investor.setFatherName(tempInvestor.getFatherName());
				investor.setMotherName(tempInvestor.getMotherName());
				investor.setCountry(tempInvestor.getCountry());
				investor.setBirthPlace(tempInvestor.getBirthPlace());
				investor.setBirthDate(MKKDateTimeUtil.formatAsMKKDate(tempInvestor.getBirthDate()));
				investor.setGender(tempInvestor.getGender());
				investor.setTaxNo(tempInvestor.getTaxNo());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
				investor.setTitle(tempInvestor.getTitle());
				investor.setTaxNo(tempInvestor.getTaxNo());
				investor.setSector(tempInvestor.getSector());
				investor.setSubSector(tempInvestor.getSubSector());
				investor.setTaxDept(tempInvestor.getTaxDept());
				investor.setLei(tempInvestor.getLei());
				investor.setCountry(tempInvestor.getCountry());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
				investor.setTitle(tempInvestor.getTitle());
				investor.setTaxNo(tempInvestor.getTaxNo());
				investor.setLei(tempInvestor.getLei());
				investor.setTaxDept(tempInvestor.getTaxDept());
				investor.setCountry(tempInvestor.getCountry());
			}
			else if (real.equals(KIMLIK_DIGER)) {
				investor.setTitle(tempInvestor.getTitle());
				investor.setTaxNo(tempInvestor.getTaxNo());
				investor.setTaxDept(tempInvestor.getTaxDept());
				investor.setCountry(tempInvestor.getCountry());
				investor.setLei(tempInvestor.getLei());
			}

			/*
			 * Yerli gerçek yatırımcı için Mernis bilgileri alınıyor
			 */
			// isim ve soyad bilgileri küçük harf bulunabileceğinden mernisten
			// alınmamıştır.
			if ((domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) ||
					(domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && mernisNo != null)) {
				Mernis mernis = MernisUtil.getMernis(tempInvestor.getMernis());
				if (mernis != null) {
					investor.setBirthDate(mernis.getBirthDate());
					investor.setBirthPlace(mernis.getBirthPlace());
					investor.setBloodType(mernis.getBloodType());
					investor.setFamilyRowNo(mernis.getFamilyRowNo());
					investor.setFatherName(mernis.getFatherName());
					investor.setGender(mernis.getGender());
					investor.setIdSerial(mernis.getIdSerial());
					investor.setIdSerialNo(mernis.getIdSerialNo());
					investor.setIssuedAt(mernis.getIssuedAt());
					investor.setMaritalStat(mernis.getMaritalStat());
					investor.setMotherName(mernis.getMotherName());
					investor.setNufKayitIl(mernis.getNufKayitIl());
					investor.setNufKayitIlce(mernis.getNufKayitIlce());
					investor.setNufKayitMahKoy(mernis.getNufKayitMahKoy());
					investor.setReasonOfIssue(mernis.getReasonOfIssue());
					investor.setReligion(mernis.getReligion());
					investor.setRowNo(mernis.getRowNo());
					investor.setVerilisTarihi(mernis.getVerilisTarihi());
					investor.setVolumeNo(mernis.getVolumeNo());
					if (mernis.getCountryCodeOid() != null)
						investor.setCountry(CacheHelper.getCacheByOid(mernis.getCountryCodeOid(), Country.class));
				}
			}
			session.save(investor);
			session.flush();

			SP notifForOI = new SP();
			notifForOI.put("MEMBER_ID", tempInvestor.getMember().getMbrId());

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			spService.put("MESSAGE_OID", tempInvestor.getApproveMsgIdOid());
			SP spOut = ServiceExecuter.execute(spService);
			String updatedMbrOid = spOut.getAsString("SENDER_MEMBER_OID");
			Member sdrMember = session.get(Member.class, updatedMbrOid);

			notifForOI.put("INVESTOR_FIRST_NAME", investor.getFirstName());
			notifForOI.put("INVESTOR_LAST_NAME", investor.getLastName());
			notifForOI.put("INVESTOR_TITLE", investor.getTitle());
			notifForOI.put("REGISTRY_NO", investor.getRegistryNo());
			notifForOI.put("TAX_NO", investor.getTaxNo());
			notifForOI.put("QUALIFICATION_STAT", investor.getQualificationStat());
			notifForOI.put("ORDER_INDEX", tempInvestor.getMsgSeqNo().toString());
			notifForOI.put("ERROR_CODE", _0000_errorCode);
			notifForOI.put("TYPE", KSPConstants.HESAP);
			notifForOI.put("MESSAGE_OID", tempInvestor.getApproveMsgIdOid());
			notifForOI.put("MSG_SEQ_NO", tempInvestor.getMsgSeqNo().toString());
			notifForOI.put("SENDER_MEMBER", MKK_CODE);
			// Sender Member is notif receiver
			notifForOI.put("RECEIVER_MEMBER", sdrMember.getMbrId());
			notifForOI.put("SENDER_REFERENCE", spOut.getAsString("SENDER_REFERENCE"));
			notifForOI.put("MESSAGE_ID", spOut.getAsString("MESSAGE_ID"));
			notifForOI.put("MSG_ID_OID", tempInvestor.getApproveMsgIdOid());

			notifForOI.put("PURPOSE", AccountConstants.PURPOSE_OI_CREATE_INVESTOR);
			notifForOI.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(notifForOI);

			tempInvestor.setOpStat(AccountConstants.OP_STAT_OK);
			tempInvestor.setRegNoOid(investor.getObjid());
			session.update(tempInvestor);
			session.flush();

			if (tempInvestor.getForeignFlg().equals(UYRUK_YERLI))
				AccountUtil.clearTempInvWithoutAccounts(tempInvestor, tempInvestor.getApproveMsgIdOid());
			else
				MkkLogger.log(MkkLevel.INFO, "[ " + tempInvestor.getObjid() + " ] yerli olmadigi icin islem yapilmadi.");

			Iterator iterTempAdd = AddressUtil.getAddresses(tempInvestor).iterator();
			while (iterTempAdd.hasNext()) {// MAX 2
				TempAddress tempAddress = (TempAddress) iterTempAdd.next();
				AddressUtil.createAddress(tempInvestor.getMember().getMbrId(), investor, tempAddress);
			}
			session.flush();
			if (isBannedInvestor(tempInvestor, investor.getObjid())) {
				investor.setInvStat(INVESTOR_BANNED);
				session.update(investor);
				session.flush();
			}

			return investor;
		}
		catch (Exception e) {
			if (e instanceof ConstraintViolationException
					&& DB_UNIQUE_CONSTRAINT_VIOLATION_ERROR_CODE == ((ConstraintViolationException) e).getErrorCode()) {
				throw new KSPException(ErrorConstants.TM703_errorCode,
						"Sistemde ayni vergi kimlik numarasi veya TC kimlik noya ait aktif sicil kaydi yer almaktadir.");
			}
			else
				ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * TH28 Kayit Islemleri 5. adim yasakli yatirimcilar listesindeki sicil numarasi olmayan aktif yasak kayitlari sorgular. ExchangeBan den servis cagirir ve yasakli ise <b>true</b> aksi takdirde
	 * <b>false</b> döndürür.
	 * 
	 * @param tempInvestor
	 * @return
	 * @throws KSPException
	 */
	private static boolean isBannedInvestor(TempInvWithoutAccount tempInvestor, String registryNoOid) throws KSPException {
		try {
			SP spBanned = new SP();
			spBanned.setServiceName(MksServiceEnum.EXCHANGEBAN_IS_INVESTOR_BANNED);
			String domReal = tempInvestor.getForeignFlg();
			String real = tempInvestor.getGercekTuzel();
			spBanned.put("REGISTRY_NO_OID", registryNoOid);
			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				spBanned.put("MERNIS", tempInvestor.getMernis());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)
					&& (tempInvestor.getFirstName() != null && !tempInvestor.getFirstName().equals(""))) {
				if (tempInvestor.getMernis() != null)
					spBanned.put("MERNIS", tempInvestor.getMernis());
				else if (tempInvestor.getTaxNo() != null)
					spBanned.put("VKN", tempInvestor.getTaxNo());
				else {
					spBanned.put("FIRST_NAME", tempInvestor.getFirstName());
					spBanned.put("LAST_NAME", tempInvestor.getLastName());
					spBanned.put("FATHER_NAME", tempInvestor.getFatherName());
					spBanned.put("MOTHER_NAME", tempInvestor.getMotherName());
					spBanned.put("BIRTH_DATE", MKKDateTimeUtil.formatAsMKKDate(tempInvestor.getBirthDate()));
				}
			}
			else {
				spBanned.put("TITLE", tempInvestor.getTitle());
			}
			spBanned = ServiceExecuter.execute(spBanned);
			if (spBanned.existsKey("EXIST") && spBanned.getAsString("EXIST").equals("TRUE"))
				return true;
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

}
