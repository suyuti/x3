package tr.com.mkk.ksp.account;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.InsiderEntry;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 */
@Component(name = MksComponent.Account)
public class TH156 {
	/**
	 * <b>Servis adi: </b>NEW_UPDATE_TH156 <br>
	 * <b>Amac: </b>insider giriş/güncelleme işlemi <br>
	 * <b>Spec: </b>TH156 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=24906019 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NEW_UPDATE_TH156)
	public SP processOrder_NEW_UPDATE_INSIDER_REQUEST(SP orderSP) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		try {
			String process = orderSP.get("PROCESS").toString();

			AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(orderSP.getAsString("SENDER"),
					orderSP.getAsString("SENDER_MEMBER"),
					orderSP.getAsString("TYPE"),
					orderSP.getAsString("PURPOSE"));

			String senderUserType = orderSP.getAsString("SENDER_TYPE");
			String messageType = orderSP.getAsString("TYPE");
			String messagePurpose = orderSP.getAsString("PURPOSE");
			String reqMbrId = orderSP.getAsString("SENDER_MEMBER");

			// ---------------------------------
			// OR44 Üye geçerlilik kontrolleri
			// ---------------------------------

			// Üye geçerlilik kontrolü yapılır. (Bk. OR44 Üye Geçerlilik
			// kontrolü)
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", reqMbrId);
			memberSP.put("USER_TYPE", senderUserType);
			memberSP.put("MSG_TYPE", messageType);
			memberSP.put("MSG_FUNCTION", messagePurpose);
			memberSP.put("SEND_OR_RECEIVE", "S");
			ServiceExecuter.execute(memberSP);

			if (StringUtils.isBlank(orderSP.getAsString("INSIDER_AD")) || StringUtils.isBlank(orderSP.getAsString("INSIDER_GUNCEL_TARIH"))
					|| StringUtils.isBlank(orderSP.getAsString("INSIDER_SOYAD")) || StringUtils.isBlank(orderSP.getAsString("INSIDER_BAS_TARIH"))
					|| StringUtils.isBlank(orderSP.getAsString("INSIDER_SICIL_NO")) || StringUtils.isBlank(orderSP.getAsString("INSIDER_UNVAN"))
					|| StringUtils.isBlank(orderSP.getAsString("INSIDER_NEDEN"))) {
				throw new KSPException(ErrorConstants.TM986_errorCode,
						"Giriş ve Güncelleme için Ad+Soyad+Ünvan+Neden+Başlama Tarihi+Güncelleme tarihi bilgileri girilmiş olmalıdır");
			}

			if ((orderSP.existsKey("INSIDER_UNVAN") && !isAlphaNumeric(orderSP.getAsString("INSIDER_UNVAN"))) ||
					(orderSP.existsKey("INSIDER_NEDEN") && !isAlphaNumeric(orderSP.getAsString("INSIDER_NEDEN"))) ||
					(orderSP.existsKey("INSIDER_ACIKLAMA") && !isAlphaNumeric(orderSP.getAsString("INSIDER_ACIKLAMA")))) {
				throw new KSPException(ErrorConstants.TM718_errorCode,
						"Kişi Ünvanı, Neden, Açıklama alanlarına özel karakterler girilemez. ( ?,^,#,!, ^,%,& vb.) ");
			}

			session = HibernateUtil.getSession();

			String invRegNo = orderSP.getAsString("INSIDER_SICIL_NO").trim();

			Member member = AccountUtil.getMember(reqMbrId);
			if (!member.getMemberClass().getMbrClassCode().equals(KSPConstants.IHRACCI))
				throw new KSPException(ErrorConstants.TM510_errorCode, "Bilgi iletilen üyenin türü 'İhraççı' olmalıdır.");

			Investor investor = AccountUtil.getInvestorByRegNo(invRegNo);
			if (investor == null) {
				throw new KSPException(ErrorConstants.YB02_errorCode, "Sicil numarası sistemde tanımlı olmalıdır");
			}

			if (!StringUtils.equals(investor.getFirstName(), orderSP.getAsString("INSIDER_AD").trim()) ||
					!StringUtils.equals(investor.getLastName(), orderSP.getAsString("INSIDER_SOYAD").trim())) {
				throw new KSPException(ErrorConstants.TM983_errorCode, "Sicil bilgisi ile ad soyad bilgisi tutarlı olmalıdır. ");
			}

			if (!StringUtils.equals(investor.getGercekTuzel(), KSPConstants.KIMLIK_GERCEK)) {
				throw new KSPException(ErrorConstants.TM984_errorCode, "Yatırımcının kimlik tipi gerçek olmalıdır. ");
			}

			if ((StringUtils.equals(process, AccountConstants.PROCESS_INSIDER_UPDATE))
					&& StringUtils.isBlank(orderSP.getAsString("INSIDER_ACIKLAMA"))) {
				throw new KSPException(ErrorConstants.TM985_errorCode, "Güncelleme ve silme girişleri için açıklama bilgisi zorunludur. ");
			}

			// T084 tarih hata kontrolü
			if (!"".equals(orderSP.getAsString("INSIDER_BAS_TARIH"))) {
				try {
					new MKKDateTime(orderSP.getAsString("INSIDER_BAS_TARIH"));
				}
				catch (Exception e) {
					throw new KSPException(ErrorConstants.T084_errorCode, "Tarih bilgisi hatalı ");
				}
			}
			if (!"".equals(orderSP.getAsString("INSIDER_BIT_TARIH"))) {
				try {
					new MKKDateTime(orderSP.getAsString("INSIDER_BIT_TARIH"));
				}
				catch (Exception e) {
					throw new KSPException(ErrorConstants.T084_errorCode, "Tarih bilgisi hatalı ");
				}
			}
			if (!"".equals(orderSP.getAsString("INSIDER_GUNCEL_TARIH"))) {
				try {
					new MKKDateTime(orderSP.getAsString("INSIDER_GUNCEL_TARIH"));
				}
				catch (Exception e) {
					throw new KSPException(ErrorConstants.T084_errorCode, "Tarih bilgisi hatalı ");
				}
			}

			InsiderEntry iEntry = null;

			if (StringUtils.equals(process, AccountConstants.PROCESS_INSIDER_NEW)) {
				iEntry = new InsiderEntry();
				Member mbrObj = AccountUtil.getMember(reqMbrId);
				if (StringUtils.isNotBlank(orderSP.getAsString("INSIDER_BIT_TARIH")))
					iEntry.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("INSIDER_BIT_TARIH").trim()));
				iEntry.setIsActive(KSPConstants.ACTIVE);
				iEntry.setMember(mbrObj);
				iEntry.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				iEntry.setName(orderSP.getAsString("INSIDER_AD").trim());
				iEntry.setOpStat(AccountConstants.OP_STAT_GR);
				iEntry.setReason(orderSP.getAsString("INSIDER_NEDEN").trim());
				iEntry.setRegistryNoOid(investor.getObjid());
				iEntry.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("INSIDER_BAS_TARIH").trim()));
				iEntry.setSurname(orderSP.getAsString("INSIDER_SOYAD").trim());
				iEntry.setTitle(orderSP.getAsString("INSIDER_UNVAN").trim());
				iEntry.setDescription(orderSP.getAsString("INSIDER_ACIKLAMA").trim());
				iEntry.setResponsible(orderSP.get("IDARI_SORUMLULUGU_BULUNAN_KISI").toBoolean() ? KSPConstants.EVET : KSPConstants.HAYIR);
				if (StringUtils.isNotBlank(orderSP.getAsString("INSIDER_GUNCEL_TARIH")))
					iEntry.setUpDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("INSIDER_GUNCEL_TARIH").trim()));
				session.save(iEntry);
				session.flush();
			}

			if (StringUtils.equals(process, AccountConstants.PROCESS_INSIDER_UPDATE)) {
				InsiderEntry iOldEntry = session.get(InsiderEntry.class, orderSP.getAsString("INSIDER_UP_REQ_OID"));
				
				iEntry = new InsiderEntry();
				Member mbrObj = AccountUtil.getMember(reqMbrId);
				if (StringUtils.isNotBlank(orderSP.getAsString("INSIDER_BIT_TARIH")))
					iEntry.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("INSIDER_BIT_TARIH").trim()));
				iEntry.setIsActive(KSPConstants.ACTIVE);
				iEntry.setMember(mbrObj);
				iEntry.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				iEntry.setName(orderSP.getAsString("INSIDER_AD").trim());
				iEntry.setOpStat(AccountConstants.OP_STAT_GN);
				iEntry.setReason(orderSP.getAsString("INSIDER_NEDEN").trim());
				iEntry.setRegistryNoOid(investor.getObjid());
				iEntry.setInsider(iOldEntry.getInsider());
				iEntry.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("INSIDER_BAS_TARIH").trim()));
				iEntry.setSurname(orderSP.getAsString("INSIDER_SOYAD").trim());
				iEntry.setTitle(orderSP.getAsString("INSIDER_UNVAN").trim());
				iEntry.setDescription(orderSP.getAsString("INSIDER_ACIKLAMA").trim());
				iEntry.setUpDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("INSIDER_GUNCEL_TARIH").trim()));
				iEntry.setResponsible(orderSP.get("IDARI_SORUMLULUGU_BULUNAN_KISI").toBoolean() ? KSPConstants.EVET : KSPConstants.HAYIR);
				session.save(iEntry);
				session.flush();
			}

			spOut.put("INSIDER_REQ_OID", iEntry.getObjid());

			if (orderSP.existsKey("FROM_CSV")) {
				// Auto confirm
				if ("1".equals(orderSP.getAsString("IS_AUTO_CONFIRM"))) {
					SP confirmSP = new SP().putAll(orderSP);
					try {
						confirmSP.put("PROCESS", AccountConstants.PROCESS_INSIDER_CONFIRM_NEW);
						confirmSP.put("OP_STAT", AccountConstants.OP_STAT_GR);
						confirmSP.put("INSIDER_MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
						confirmSP.put("INSIDER_REQ_OID", iEntry.getObjid());
						confirmSP.setServiceName(MksServiceEnum.CONFIRM_CANCEL_TH158);
						ServiceExecuter.execute(confirmSP);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, "CONFIRM_TH158_REQUEST: Otomatik onay isleminde hata olustu.");
					}
				}
				MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"),
						orderSP.getAsString("ORDER_INDEX"),
						orderSP.getAsString("CSV_ROW"), null);
			}
			else
				AccountUtil.makeNotification(ErrorConstants._0000_errorCode,
						orderSP.getAsString("ORDER_INDEX"),
						orderSP.getAsString("MESSAGE_OID"),
						orderSP.getAsString("PURPOSE"),
						orderSP.getAsString("SENDER_REFERENCE"),
						orderSP.getAsString("SENDER_MEMBER"),
						orderSP, true);
		}
		catch (KSPException e) {
			if (orderSP.existsKey("FROM_CSV")) {
				MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"),
						orderSP.getAsString("ORDER_INDEX"),
						orderSP.getAsString("CSV_ROW"), (KSPException) e);
			}
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			if (orderSP.existsKey("FROM_CSV")) {
				MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"),
						orderSP.getAsString("ORDER_INDEX"),
						orderSP.getAsString("CSV_ROW"), e);
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;

	}

	/**
	 * <b>Servis adi: </b>DELETE_TH156 <br>
	 * <b>Amac: </b>insider silme işlemi <br>
	 * <b>Spec: </b>TH156 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=24906019 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DELETE_TH156)
	public SP processOrder_DELETE_INSIDER_REQUEST(SP orderSP) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(orderSP.getAsString("SENDER"),
					orderSP.getAsString("SENDER_MEMBER"),
					orderSP.getAsString("TYPE"),
					orderSP.getAsString("PURPOSE"));

			String senderUserType = orderSP.getAsString("SENDER_TYPE");
			String messageType = orderSP.getAsString("TYPE");
			String messagePurpose = orderSP.getAsString("PURPOSE");
			String reqMbrId = orderSP.getAsString("SENDER_MEMBER");

			// ---------------------------------
			// OR44 Üye geçerlilik kontrolleri
			// ---------------------------------

			// Üye geçerlilik kontrolü yapılır. (Bk. OR44 Üye Geçerlilik
			// kontrolü)
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", reqMbrId);
			memberSP.put("USER_TYPE", senderUserType);
			memberSP.put("MSG_TYPE", messageType);
			memberSP.put("MSG_FUNCTION", messagePurpose);
			memberSP.put("SEND_OR_RECEIVE", "S");
			ServiceExecuter.execute(memberSP);

			session = HibernateUtil.getSession();
			InsiderEntry iOldEntry = session.get(InsiderEntry.class, orderSP.getAsString("INSIDER_REQ_OID"));

			Investor investor = session.get(Investor.class, iOldEntry.getRegistryNoOid());
			if (investor == null) {
				throw new KSPException(ErrorConstants.YB02_errorCode, "Sicil numarası sistemde tanımlı olmalıdır");
			}

			if (StringUtils.isBlank(orderSP.getAsString("INSIDER_DEL_ACIKLAMA"))) {
				throw new KSPException(ErrorConstants.TM985_errorCode, "Silme girişleri için silme açıklama bilgisi zorunludur. ");
			}

			Member mbrObj = AccountUtil.getMember(reqMbrId);

			InsiderEntry iEntry = new InsiderEntry();
			iEntry.setEndDate(iOldEntry.getEndDate());
			iEntry.setIsActive(KSPConstants.ACTIVE);
			iEntry.setMember(mbrObj);
			iEntry.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			iEntry.setName(iOldEntry.getName());
			iEntry.setOpStat(AccountConstants.OP_STAT_SG);
			iEntry.setReason(iOldEntry.getReason());
			iEntry.setRegistryNoOid(iOldEntry.getRegistryNoOid());
			iEntry.setStartDate(iOldEntry.getStartDate());
			iEntry.setSurname(iOldEntry.getSurname());
			iEntry.setTitle(iOldEntry.getTitle());
			iEntry.setInsider(iOldEntry.getInsider());
			iEntry.setDescription(orderSP.getAsString("INSIDER_DEL_ACIKLAMA"));
			iEntry.setResponsible(iOldEntry.getResponsible());
			if (StringUtils.isNotBlank(orderSP.getAsString("INSIDER_GUNCEL_TARIH")))
				iEntry.setUpDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("INSIDER_GUNCEL_TARIH")));

			session.save(iEntry);

			iOldEntry.setIsActive(KSPConstants.PASSIVE);
			session.update(iOldEntry);
			session.flush();

			spOut.put("INSIDER_REQ_OID", iEntry.getObjid());

			AccountUtil.makeNotification(ErrorConstants._0000_errorCode,
					orderSP.getAsString("ORDER_INDEX"),
					orderSP.getAsString("MESSAGE_OID"),
					orderSP.getAsString("PURPOSE"),
					orderSP.getAsString("SENDER_REFERENCE"),
					orderSP.getAsString("SENDER_MEMBER"),
					orderSP, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	public static boolean isAlphaNumeric(String str) {
		Pattern pattern = Pattern.compile("^[a-zA-Z0-9 _ı_ş_ü_ç_ö_ğ_Ş_Ü_Ç_Ö_Ğ_İ]{0,250}");
		Matcher matcher = pattern.matcher(str);
		if (matcher.matches())
			return true;
		return false;

	}
}