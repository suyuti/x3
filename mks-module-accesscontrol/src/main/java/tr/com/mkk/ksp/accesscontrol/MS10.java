package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_CHECK_AUTHENTICATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_CODE;

import java.security.SignatureException;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.CertificateRevLists;
import tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.SignUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MessageChannelModel;
import tr.com.mkk.ksp.core.model.MsgTypeModel;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.smartcard.server.model.CertificateInfo;

@Component(name = MksComponent.AccessControl)
public class MS10 {
	/**
	 * Kanalın doğrulama ayarlarına uygun olarak, mesajın doğrulamasını yapar.
	 * 
	 * @param xml
	 * @param sign
	 * @param sender
	 * @param channel
	 * 
	 * @return Doğrulanırsa true, aksi durumda false döndürür.
	 * @throws Exception
	 */
	private static boolean verify(String xml, String sign, String sender, MessageChannel channel, boolean doOcsp) throws KSPException {
		boolean verified = false;
		String certificate = null;
		try {
			MKKCertificate cert = AccessControlUtil.getMkkCertificateByUserCode(sender);
			if (cert == null)
				throw new KSPException(ErrorConstants.TM193_errorCode, "Sertifika sistemde tanımlı olmalıdır");
			else
				certificate = HibernateUtil.clobToString(cert.getCert());
			if (channel != null && channel.getId() == BaseConstants.CHANNEL_SCREEN)
				verified = SignUtil.getInstance().verify(xml, sign, doOcsp).isSucceeded();
			else if (channel != null && channel.getSignatureAlgorithm() != null) {
				verified = SignUtil.getInstance().verifyBySignatureAlgorithm(xml, sign, certificate, channel.getSignatureAlgorithm());
			}
			else {
				MkkLogger.log(MkkLevel.ERROR, "İşlem yapılan kanalın imza algoritma bilgisi tanımlı değil!..");
				throw new KSPException(ErrorConstants.TM065_errorCode, "İşlem yapılan kanalın imza algoritma bilgisi tanımlı değil!..");
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.INFO, "MS10-verify-notverified-SIGN:" + sign);
			MkkLogger.log(MkkLevel.INFO, "MS10-verify-notverified-XML:" + xml);
			MkkLogger.log(MkkLevel.INFO, "MS10-verify-notverified-SENDER:" + sender);
			MkkLogger.log(MkkLevel.INFO, "MS10-verify-notverified-CERTIFICATE:" + certificate);
			if (channel != null)
				MkkLogger.log(MkkLevel.INFO, "MS10-verify-notverified-signAlgorithm:" + channel.getSignatureAlgorithm());
			MkkLogger.log(MkkLevel.INFO, "MS10-verify-notverified-ERROR:" + e.getMessage());
			if (e instanceof SignatureException)
				throw new KSPException(ErrorConstants.YT012_errorCode, "SmartCard takılı olmalıdır.");
			else
				ExceptionHandler.throwException(e);

		}
		return verified;
	}


	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_PROCESS_MESSAGE <br>
	 * <b>Amac: </b>MKK Sistemine giren mesajları birtakım kontroller yaparak işler ve MESSAGES tablosuna kaydeder. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>RECEIVER, SENDER, SENDER_MEMBER, MSG_CHANNEL, PREPARATION_DATE,RECEIVED_DATE, SENDER_REFERENCE, PURPOSE, VERSION, SIGN, TYPE , XML <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>MESSAGE_ID, MESSAGE_OID, SENDER_TYPE, MSG_FUNCTION_OID, SENDER_MEMBER_OID, MSG_CHANNEL, MSG_RECORD_FLAG
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE)
	public SP process(SP spin) throws KSPException {
		SP spout = new SP();
		SP memberSp = new SP();
		SP userSP = new SP();
		String messageType = "";
		String messagePurpose = "";
		
		try {
			Session session = HibernateUtil.getSession();
			
			String sign = spin.existsAndNotBlank("SIGN") ? spin.getAsString("SIGN") : new MKKDateTime(true).toDateString() + new MKKDateTime(false).toTimeString();
			boolean checkAuth = true;
			if(spin.existsAndNotBlank(PARAM_KEY_MSG_CHECK_AUTHENTICATION))
				checkAuth =spin.get(PARAM_KEY_MSG_CHECK_AUTHENTICATION).toBoolean();
			
			String channelType = String.valueOf(BaseConstants.CHANNEL_SCREEN);

			if (spin.existsKey(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL))
				channelType = spin.getAsString(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL);
			else
				spin.put(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL, channelType);

			if (!spin.existsAndNotBlank(KSPConstants.MESSAGE_PARAM_SENDER_USER))
				throw new IllegalArgumentException("Mesaj kaydı yaratırken gönderen bilgisi boş olmamalıdır.");

			if (!spin.existsAndNotBlank(KSPConstants.MESSAGE_PARAM_TYPE))
				throw new IllegalArgumentException("Mesaj kaydı yaratırken gönderen mesaj tipi bilgisi boş olmamalıdır.");
			
			// Parameters
			MessageChannel channel = new MessageChannelModel().findById(channelType);
			String senderUserCode = spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String senderMemberCode = spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
			messageType = spin.getAsString(KSPConstants.MESSAGE_PARAM_TYPE);
			messagePurpose = spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);
			
			MbrUser sender = null;
			userSP.put("USER_CODE", senderUserCode);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
				sender = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));

			if (sender == null)
				throw new KSPException(ErrorConstants.U120_errorCode, "Gönderen kullanıcı sistemde tanımlı olmalıdır.");

			// Kulanıcının durumu İşlem_Yapamaz olmamalıdır
			if (sender.getOpStat().equals(KSPConstants.ISLEM_YAPAMAZ))
				throw new KSPException(ErrorConstants.MY51_errorCode, "Kullanıcı durumu “İşlem Yapamaz” ise MKS sisteminde işlem yapılamaz");

			// Check if Sender in messageHeader is valid.
			if (sender.getOpStat().equals(KSPConstants.PASIF))
				throw new KSPException(ErrorConstants.MY03_errorCode, "Mesajı gönderen kullanıcının “İşlem Durumu”  Yetkili Kullanıcı Listesinde “Aktif” olmalıdır");

			if (!channel.isAllowed())
				throw new KSPException(channel.getName() + " kanalından erişim izni yoktur!");

			if (spin.existsAndNotBlank("SIGN")) {
				CertificateInfo certInfo = SignUtil.getInstance().getCertificateInfoFromSign(spin.getAsString("SIGN"));
				if (certInfo != null && sender.getMernis() != null && !certInfo.getTckn().equals(String.valueOf(sender.getMernis()))) {
					MkkLogger.log(MkkLevel.INFO, "certInfo.getTckn: " + certInfo.getTckn());
					MkkLogger.log(MkkLevel.INFO, "sender.getMbrUsercode: " + sender.getMbrUsercode() + ", sender.getMernis: " + sender.getMernis());
					throw new KSPException(ErrorConstants.YT99_errorCode, "Gönderen kullanıcının imza bilgisi uyuşmamaktadır.");
				}
			}

			boolean allowedUser = StringUtils.equals(sender.getVerify(), "1");

			
			if (channel.isVerificationEnabled() && allowedUser) {
				String xml = spin.getAsString("XML");
				try {
					if (!verify(xml, sign, senderUserCode, channel, false)) {
						MkkLogger.log(MkkLevel.INFO, "MS10 : Not Verified !! MemberCode[ " + senderMemberCode + " ], UserCode[ " + senderUserCode + " ]"
						        + ", signAlgorithm[ " + channel.getSignatureAlgorithm() + " ]\n XML [" + xml + "]\nSIGN [ " + sign + " ]");
						throw new KSPException(ErrorConstants.TB028_errorCode, "Dijital imza doğrulanamadı!");
					}
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.INFO, "MS10-process-notverified-ERRORCODE:" + e.getCode() + "ERRORDESC:" + e.getMessage());
					throw new KSPException(ErrorConstants.TB028_errorCode, "Dijital imza doğrulanamadı!");
				}
			}

			if (spin.existsKey("PASSWORD")) {
				String password = spin.getAsString("PASSWORD");
				AccessControlUtil.loginUser(sender.getMbrUsercode(), password);
			}

			SP rcvSp = new SP();
			rcvSp.put("MEMBER_ID", spin.get("RECEIVER").toString());
			rcvSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			rcvSp = ServiceExecuter.execute(rcvSp);

			memberSp.put("MEMBER_ID", senderMemberCode);
			memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSp = ServiceExecuter.execute(memberSp);

			String xmlMessage = spin.getAsString("XML");
			
			// Check if the message purpose is valid.
			MsgFunction msgFunction = AccessControlUtil.getDefinedMsgFuncType(messageType, messagePurpose);
			
			if (msgFunction == null)
				throw new KSPException(ErrorConstants.MF10_errorCode, "Mesajın işlevi sistemde tanımlı olmalıdır.");

			// Check if SenderMember in messageHeader is valid.
			if (!memberSp.existsKey(PARAM_KEY_MBR_OID))
				throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.");

			// Check if Receiver in messageHeader is valid.
			if (!rcvSp.existsKey(PARAM_KEY_MBR_OID))
				throw new KSPException(ErrorConstants.U052_errorCode, "Alan Üye kodu tanımlı olmalıdır.");

			// Check if PreperationDate in messageHeader is valid. (ie. it
			// cannot be before today etc.)
			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(spin.get("PREPARATION_DATE").toString()), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.T028_errorCode, "mesajın hazırlanma tarihi geçerli olmalıdır.");

			// Check if ReceivedDate in messageHeader is valid.
			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(spin.get("RECEIVED_DATE").toString()), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.T028_errorCode, "mesajın alınma tarihi geçerli olmalıdır.");

			// Check if the sender has authentication for the senderMember for this messageType and messagePurpose.
			if (checkAuth && !AccessControlUtil.isUserHasEnoughPriForAuth(sender.getMbrUsercode(), memberSp.getAsString(PARAM_KEY_MBR_OID), messageType, messagePurpose)) {
				MkkLogger.log(MkkLevel.WARN, "MS10 : MY04 >> SENDER [" + senderUserCode + "], SENDER_MEMBER [" + senderMemberCode + "], TYPE [" + messageType + "], PURPOSE [" + messagePurpose + "]");
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının belirtilen üyede o mesaj ve işlevi için yetkisi olması lazımdır.");
			}

			Message newMessage = new Message();
			newMessage.setMessageId(HibernateUtil.sequenceGenerator("SEQ_MSG_ID"));
			newMessage.setMsgChannel(channel.getObjid());
			newMessage.setVersion(spin.get("VERSION").toString());
			newMessage.setSdrUsercodeOid(sender.getObjid());
			newMessage.setRcvMbrIdOid(rcvSp.getAsString(PARAM_KEY_MBR_OID));
			newMessage.setSdrMbrIdOid(memberSp.getAsString(PARAM_KEY_MBR_OID));
			newMessage.setPreparationDate(spin.get("PREPARATION_DATE").toString());
			newMessage.setReceivedDate(spin.get("RECEIVED_DATE").toString());
			newMessage.setReceivedTime(new MKKDateTime(false).toTimeString(":"));
			newMessage.setMsgLob(HibernateUtil.stringToClob(xmlMessage));
			newMessage.setMessageFlag("F");
			newMessage.setSignature(HibernateUtil.stringToClob(sign));
			newMessage.setMsgFunctionOid(msgFunction.getObjid());
			newMessage.setMsgTypeOid(new MsgTypeModel().findByMsgType(messageType).getObjid());
			newMessage.setApiType(spin.getAsStringNotFound(PARAM_KEY_API_TYPE));
			
			if (spin.existsKey("JMS_MESSAGE_ID"))
				newMessage.setJmsMessageId(spin.getAsString("JMS_MESSAGE_ID"));
			
			if (spin.existsKey("ORDER_COUNT"))
				newMessage.setOrderCount(spin.getAsString("ORDER_COUNT"));
			
			if (StringUtils.isNotEmpty(spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE))) {
				newMessage.setSenderReference(spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE));
			}
			else
				newMessage.setSenderReference("MKK" + newMessage.getMessageId());
			
			Message tempMessage = getByReference(senderMemberCode, newMessage.getSenderReference());
			if (tempMessage != null) {
				MkkLogger.log(MkkLevel.WARN, "MS10 : MF04 >> SENDER [" + senderUserCode + "], SENDER_MEMBER [" + senderMemberCode + "], TYPE [" + messageType + "], PURPOSE [" + messagePurpose
				        + "], TABLO_SENDER_REFENCE [" + tempMessage.getSenderReference() + "], GELEN_SENDER_REFENCE [" + spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE) + "]");
				throw new KSPException(ErrorConstants.MF04_errorCode, "mesajı gönderenin referansı tanımlı olmamalıdır.");
			}

			session.save(newMessage);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, "MS10-process-verification=" + channel.isVerificationEnabled() + " Channel_Type: " + channel.toString() + "Mesaj_Oid :" + newMessage.getObjid());

			// update the message fields
			spout.put(KSPConstants.MESSAGE_PARAM_MESSAGE_ID, newMessage.getMessageId());
			spout.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, newMessage.getObjid());
			spout.put(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE, sender.getMbrUserType().getUserMbrType());
			spout.put(KSPConstants.MESSAGE_PARAM_SENDER_USER_OID, sender.getObjid());
			spout.put(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID, newMessage.getMsgFunctionOid());
			spout.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_OID, newMessage.getSdrMbrIdOid());
			spout.put(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL, newMessage.getMsgChannel());
			spout.put(KSPConstants.MESSAGE_PARAM_MSG_RECORD_FLAG, newMessage.getMessageFlag());
			spout.put(KSPConstants.MESSAGE_PARAM_PREPARATION_DATE, newMessage.getPreparationDate());
			spout.put(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE, newMessage.getSenderReference());
			spout.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMemberCode);
			spout.put(KSPConstants.MESSAGE_PARAM_SENDER_USER, senderUserCode);
			spout.put(KSPConstants.MESSAGE_PARAM_TYPE, messageType);
			spout.put(KSPConstants.MESSAGE_PARAM_PURPOSE, messagePurpose);
			spout.put(KSPConstants.MESSAGE_PARAM_VERSION, newMessage.getVersion());
			spout.put(KSPConstants.MESSAGE_PARAM_RECEIVER, spin.getAsString(KSPConstants.MESSAGE_PARAM_RECEIVER));
		}
		catch (KSPException kspExp) {
			if (kspExp.getCode().equals(ErrorConstants.MF10_errorCode)
			        || kspExp.getCode().equals(ErrorConstants.U052_errorCode)
					|| kspExp.getCode().equals(ErrorConstants.U001_errorCode)
					|| kspExp.getCode().equals(ErrorConstants.T028_errorCode)) {

				MkkLogger.log(MkkLevel.FATAL, "Mesaj kaydı oluşturulurken hata alınmıştır !! "
						+ "\n\nHata Kodu : " + kspExp.getCode()
						+ "\nMesaj Türü : " + messageType + " \nMesaj Fonksiyonu : " + messagePurpose
						+ "\nSP içeriği : \n " + XmlUtil.formatXMLContent(spin.convertSPToXml()));
			}

			ExceptionHandler.throwException(kspExp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adı : </b>ADD_CERTIFICATE_REV_LIST <b>Amaç : </b> Sertifikayı RevList ekler
	 *
	 * @param spin
	 * @return
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ADD_CERTIFICATE_REV_LIST)
	public SP addCertificateRevList(SP spin) throws KSPException {
		SP spout = new SP();
		Session session;

		try {
			if (!spin.existsKey("SIGN"))
				throw (new KSPException("SIGN mandatory"));

			CertificateInfo certificateInfo = SignUtil.getInstance().getCertificateInfoFromSign(spin.getAsString("SIGN"));

			// Add certificate_rev_list table in order to control with quartz
			// job
			session = HibernateUtil.getSession();
			CertificateRevLists revList = new CertificateRevLists();
			revList.setSerialNo(certificateInfo.getSerialNo());
			revList.setCertAuthority(certificateInfo.getIssuerDn());
			revList.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			revList.setRevocationDate(new MKKDateTime().getDateTime());

			session.save(revList);
			session.flush();
			spout.put("CERRTIFICATE_REV_LIST_OID", revList.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * <b>Servis adı : </b>DEACTFIVATE_MBR_USER Kullanıcıyı psif duruma çeker
	 *
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.DEACTIVATE_MBR_USER)
	public SP deactivateMbrUser(SP spin) throws KSPException {

		if (!spin.existsKey(PARAM_KEY_USER_OID))
			throw (new KSPException("SIGN and USER_OID mandatory"));

		try {

			Session session = HibernateUtil.getSession();
			MbrUser user = session.get(MbrUser.class, spin.getAsString(PARAM_KEY_USER_OID));

			MbrUserUpdateEntries userUpEntry = new MbrUserUpdateEntries();
			userUpEntry.setMbrUserCodeOid(user.getObjid());
			userUpEntry.setMbrIdOid(user.getMbrIdOid());
			userUpEntry.setOpType(AccessControlConstants.OP_UPDATE);
			userUpEntry.setOpStat(AccessControlConstants.STATUS_ENTER);
			userUpEntry.setMbrUserType(user.getMbrUserType());
			userUpEntry.setMernis(user.getMernis());
			userUpEntry.setMbrUserOpStat(user.getOpStat());
			userUpEntry.setMbrUserOpStatSubType(KSPConstants.SERTIFIKA_ASKIDA);
			userUpEntry.setFirstName(user.getFirstName());
			userUpEntry.setLastName(user.getLastName());
			userUpEntry.setTitle("");
			userUpEntry.setAgentTypeOid(user.getAgentTypeOid());
			userUpEntry.setTel("");
			userUpEntry.setEmail(user.getEmail());
			userUpEntry.setEntMbrUserCode(user);
			userUpEntry.setEntranceDate(new MKKDateTime(true).toDateString());
			userUpEntry.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
			userUpEntry.setNote("");
			userUpEntry.setNoteDate(null);
			userUpEntry.setDepartmentInfo(user.getDepartmentInfo());
			userUpEntry.setPortalUser(user.getPortalUser());
			userUpEntry.setEgksUser(user.getEgksUser());
			session.save(userUpEntry);

			AccessControlUtil.mbrUserUpdateLogger(userUpEntry, user, "UPDATEUSER");

			user.setOpStat(KSPConstants.ISLEM_YAPAMAZ);
			user.setOpStatSubType(spin.existsAndNotBlank("OP_STAT_SUBTYPE") ? spin.getAsString("OP_STAT_SUBTYPE") : KSPConstants.SERTIFIKA_ASKIDA);
			session.update(user);

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * ACCESS_CONTROL_CERTIFICATE
	 *
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static SP certificateControl(SP spin) throws KSPException {
		SP spout = new SP();

		if (!spin.existsKey("SIGN"))
			throw (new KSPException("SIGN mandatory"));

		Session session;

		try {
			session = HibernateUtil.getSession();

			session.createQuery("select m from MbrUserCertificate m");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	private static boolean isValidSessionID(String userCodeOid, String sessionId) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select 1 from LoginLog log where log.mbrUserCodeOid = :userCodeOid and trunc(log.logDate) = :logDate and log.sessionId like :sessionId");
			query.setParameter("userCodeOid", userCodeOid);
			query.setParameter("sessionId", sessionId + "%");
			query.setParameter("logDate", new MKKDateTime(true).getTime());

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
	
	/**
	 * Gönderen üye ve Referans bilgisi gönderilen mesajla ilgili bilgileridöner
	 * 
	 * @param 	senderMem
	 * @param 	reference
	 * @return 	Message
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static Message getByReference(String senderMem, String reference) throws KSPException {
		Message msg = null;
		try {			
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select message                              ");
			queryBuilder.append("     from Message message, Member mem          ");
			queryBuilder.append("    where message.sdrMbrIdOid = mem.objid      ");
			queryBuilder.append("      and message.senderReference = :reference ");
			queryBuilder.append("      and mem.mbrId =:sender");
			
			Query<Message> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_SENDER, senderMem);
			query.setParameter(QUERY_PARAM_REFERENCE, reference);
			List<Message> messageList = query.list();
			if (!messageList.isEmpty()) {
				msg = messageList.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return msg;
	}
	
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_AUTH_MEMBERS)
	public static SP getAuthMembers(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			List<Member> memberList = getAuthMembers(spIn.getAsString(PARAM_KEY_USER_CODE), null);
			if(memberList.isEmpty())
				throw new KSPException(ErrorConstants.MY68_errorCode, "Herhangi bir kurumda bu kullanıcıya ait yetki bulunmamaktadır!");
			
			int i = 0;
			for (Member member : memberList) {
				spOut.put(PARAM_KEY_MEMBER_LIST, i, PARAM_KEY_MEMBER_ID			, member.getMbrId());
				spOut.put(PARAM_KEY_MEMBER_LIST, i, PARAM_KEY_MEMBER_TITLE		, member.getTitle());
				
				i++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_CHECK_MEMBER_AUTH)
	public static SP checkAuthMember(SP spIn) throws CSException {
		SP spOut = new SP();
		
		try {
			String userCode = spIn.getAsString(PARAM_KEY_USER_CODE);
			String memberId = spIn.getAsString(PARAM_KEY_MEMBER_ID);
			
			List<Member> memberList = getAuthMembers(userCode, memberId);
			
			if(memberList.isEmpty())
				throw new KSPException(ErrorConstants.MY66_errorCode, "Kullanıcının ilgili üyede yetkisi bulunmamaktadır.");
			
			Member member = memberList.get(0);
			
			spOut.put(PARAM_KEY_MEMBER_ID		  , member.getMbrId());
			spOut.put(PARAM_KEY_MEMBER_TITLE	  , member.getTitle());
			spOut.put(PARAM_KEY_MEMBER_CLASS_CODE , member.getMemberClass().getMbrClassCode());
			spOut.put(PARAM_KEY_MEMBER_CLASS_DESC , member.getMemberClass().getMbrClassDesc());
			spOut.put(PARAM_KEY_MEMBER_TYPE_CODE  , member.getMemberType().getMbrTypeCode());
			spOut.put(PARAM_KEY_MEMBER_TYPE_DESC  , member.getMemberType().getMbrTypeDesc());
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	private static List<Member> getAuthMembers(String userCode, String memberId) throws CSException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct mbr		                 ");
			queryBuilder.append("  from MbrUserAuth as auth, Member as mbr   ");
			queryBuilder.append(" where auth.mbrUser.mbrUsercode = :userCode ");
			queryBuilder.append("   and mbr.objid = auth.memberIdOid         ");
			if(StringUtils.isNotBlank(memberId))
				queryBuilder.append(" and mbr.mbrId = :mbrId		         ");
			
			Query<Member> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_USER_CODE , userCode);
			if(StringUtils.isNotBlank(memberId))
				query.setParameter(QUERY_PARAM_MBR_ID, memberId);
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return Collections.emptyList();
	}
}