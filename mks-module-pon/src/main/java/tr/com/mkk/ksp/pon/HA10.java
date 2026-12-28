package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.PonFieldMappingModel;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PonFieldMapping;
import tr.com.mkk.ksp.pon.orm.PublicOfferNotification;
import tr.com.mkk.ksp.pon.orm.PublicOfferNotificationLog;
import tr.com.mkk.ksp.securities.orm.Isin;

/**
 * İhraç Talebi Giriş İşlemlerinin gerçekleştirildiği sınıf.
 * 
 * @author vdogan
 * @author aaytar
 * @author merden
 */
@Component(name = MksComponent.Pon)
public class HA10 {

	@MksService(serviceName = MksServiceEnum.PON_CANCEL)
	public SP processOrder_CANCEL_PON(SP orderSP) throws KSPException {

		Session session = null;
		try {

			PublicOfferNotification relatedPon = PonUtil
					.getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MEMBER_ID", orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE));
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP.put("MIC_CODE", orderSP.getAsString(PonConstants.PON_MIC));
			ServiceExecuter.execute(issuerMemberSP);

			SP control = new SP();
			control.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			control.put("MEMBER_ID", issuerMemberSP.getAsString("MEMBER_ID"));
			SP SPout = ServiceExecuter.execute(control);
			control.putAll(SPout);

			if (!orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE).equals(orderSP.getAsString("SENDER_MEMBER"))) {
				throw new KSPException(ErrorConstants.U018_errorCode, "İhraçcı Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır.");
			}

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			if (KSPConstants.MKK_KULLANICISI.equals(orderSP.getAsString("SENDER_TYPE"))) {
				if (orderSP.getAsString("SENDER_MEMBER").equals(orderSP.getAsString("RECEIVER")))
					privilage.put("MBR_ID", orderSP.getAsString("RECEIVER"));
				else
					privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			}
			else
				privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			// Halka arz kaydının durumu IG(ilk giriş) olmalıdır.
			if (!KSPConstants.ORDER_STATUE_FIRST_ENTER.equals(relatedPon.getStateCode())) {
				throw new KSPException(ErrorConstants.H109_errorCode, "İptal edilmek istenen halka arz kaydının durumu IG olmalıdır");
			}

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);
			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(relatedPon);
			log.setIssuerMbrCodeOid(control.getAsString("MBR_OID"));
			log.setNewValue(KSPConstants.ORDER_STATUE_FIRST_REFUSE);
			log.setOldValue(relatedPon.getStateCode());
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);
			session.save(log);

			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				relatedPon.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));
			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_FIRST_REFUSE);
			session.update(relatedPon);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.PON_CONFIRMATION)
	public SP processOrder_CONFIRM_PON(SP orderSP) throws KSPException {
		Session session = null;

		try {
			BigDecimal currAmount;
			PublicOfferNotification relatedPon = PonUtil
					.getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MEMBER_ID", orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE));
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP.put("MIC_CODE", orderSP.getAsString(PonConstants.PON_MIC));
			ServiceExecuter.execute(issuerMemberSP);

			SP control = new SP();
			control.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			control.put("MEMBER_ID", issuerMemberSP.getAsString("MEMBER_ID"));
			control = ServiceExecuter.execute(control);

			if (!orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE).equals(orderSP.getAsString("SENDER_MEMBER"))) {
				throw new KSPException(ErrorConstants.U018_errorCode, "İhraçcı Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır.");
			}

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));

			if (KSPConstants.MKK_KULLANICISI.equals(orderSP.getAsString("SENDER_TYPE"))) {
				if (orderSP.getAsString("SENDER_MEMBER").equals(orderSP.getAsString("RECEIVER")))
					privilage.put("MBR_ID", orderSP.getAsString("RECEIVER"));
				else
					privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			}
			else
				privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (!(KSPConstants.ORDER_STATUE_FIRST_ENTER.equals(relatedPon.getStateCode()))) {
				throw new KSPException(ErrorConstants.H109_errorCode, "Onaylanmak istenen Halka Arz Kaydının durumu ilk giriş IG olmalıdır.");
			}

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(true), new MKKDateTime(relatedPon.getProcessDate()))) {
				throw new KSPException(ErrorConstants.T065_errorCode, " İlgili emrin işlem tarihi"
						+ new MKKDateTime(relatedPon.getProcessDate()).toFormatedString(MKKDateTimeFormat.Date_Dot) + " güncel tarihten sonraki bir tarihe ait.");
			}

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);
			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(relatedPon);
			log.setIssuerMbrCodeOid(control.getAsString("MBR_OID"));
			log.setNewValue(KSPConstants.ORDER_STATUE_ENTER);
			log.setOldValue(relatedPon.getStateCode());
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);
			session.save(log);

			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				relatedPon.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));
			SP secSp = new SP();
			secSp.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			secSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			secSp = ServiceExecuter.execute(secSp);

			Isin isin = session.get(Isin.class, secSp.getAsString("ISIN_OID"));

			String detClassCode = secSp.getAsString("DET_CLASS_CODE");

			secSp.put("ISIN", secSp.get("ISIN"));
			secSp = secSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			String secClassCode = ServiceExecuter.execute(secSp).getAsString("SEC_CLASS_CODE");

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN", secSp.getAsString("ISIN"));
			isinSP = ServiceExecuter.execute(isinSP);

			BigDecimal balanceISIN = PonUtil.getBalanceByIsinMicOid(relatedPon.getIsinMicOid());

			if (!StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode) && relatedPon.getPublicOfferAmount().compareTo(new BigDecimal(isinSP.getAsString("CAPITAL"))
					.subtract(balanceISIN.add(PonUtil.getPonSupplyAmount(relatedPon.getIsinMicOid())))) > 0)
				throw new KSPException(ErrorConstants.H024_errorCode, " Arz adedi sermaye miktarıyla karşılanamıyor.");

			secSp.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
			secSp.put("SEC_CODE", detClassCode);

			if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode)) {
				SP spBag = PonUtil.controlAndProcessLimitsForVarant(relatedPon.getIssuerMbrCodeOid(), relatedPon.getPublicOfferAmount(),
						relatedPon.getIsinMicOid(), orderSP.getAsString("MESSAGE_OID"), relatedPon.getProcessDate());

				if (spBag.existsAndNotBlank("CURR_AMOUNT")) {
					currAmount = new BigDecimal(spBag.getAsString("CURR_AMOUNT"));
					if (!(isin.getOdemeTuru().equals(KSPConstants.TL_ODEMELI))) {
						relatedPon.setCurrAmount(currAmount);
					}
				}
				relatedPon.setStateCode(KSPConstants.ORDER_STATUE_CONFIRM);
				session.update(relatedPon);
				session.flush();
				if (new MKKDateTime(true).toDateString().equals(relatedPon.getProcessDate().toString())) {
					PonUtil.processOrder_PON_TO_ISSUER_POOL_ACC_TODAY(orderSP);
				}
				else {
					throw new KSPException(ErrorConstants.H207_errorCode);
				}
			}
			else {
				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)
						|| StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, secClassCode))
					PonUtil.controlAndProcessLimitsRel(relatedPon.getIssuerMbrCodeOid(), relatedPon.getPublicOfferAmount(),
							relatedPon.getIsinMicOid(), PonConstants.OP_STAT_NEW, orderSP.getAsString("MESSAGE_OID"), relatedPon.getProcessDate(),
							orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal(), orderSP.getAsString(PonConstants.PON_CURR_DATE), true);

				relatedPon.setStateCode(KSPConstants.ORDER_STATUE_ENTER);
			}

			session.update(relatedPon);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);

			if (!(StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, secClassCode)
					|| StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode))) {
				orderSP.remove("MSG_FUNCTION_OID");
				orderSP.put("PURPOSE", PonConstants.PURPOSE_CONFIRM_PON_NOTIF);
				PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.PON_NEW_ENTRY)
	public SP processOrder_NEW_PON(SP orderSP) throws KSPException {
		Session session = null;
		if (orderSP.get(PonConstants.PON_ADDITIONAL_DEF_CODE) == null) {
			throw new KSPException(ErrorConstants.H074_errorCode, "Validation Error : Ek tanım kodu dolu olmalıdır.");
		}

		else if (orderSP.get(PonConstants.PON_ISIN) == null) {
			throw new KSPException(ErrorConstants.H073_errorCode, "Validation Error : ISIN kodu dolu olmalıdır.");
		}

		else if (orderSP.get(PonConstants.PON_MIC) == null) {
			throw new KSPException(ErrorConstants.H002_errorCode, "Validation Error : MIC kodu dolu olmalıdır.");
		}

		else if (orderSP.get(PonConstants.PON_ORDER_INDEX) == null) {
			throw new KSPException(ErrorConstants.M049_errorCode, "Validation Error : Emir nunarası tanımlı olmalıdır.");
		}

		else if (orderSP.get(PonConstants.PON_ISSUER_MEMBER_CODE) == null) {
			throw new KSPException(ErrorConstants.U061_errorCode, "Validation Error : İhraçcı üye kodu dolu olmalıdır.");
		}

		else if (orderSP.get(PonConstants.PON_OFFER_AMOUNT) == null) {
			throw new KSPException(ErrorConstants.TM06_errorCode, "Validation Error : Miktar dolu olmalıdır.");
		}

		else if (orderSP.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null) {
			throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");
		}

		else if (orderSP.get(PonConstants.PON_PROCESS_DATE) == null) {
			throw new KSPException(ErrorConstants.T041_errorCode, "Validation Error : Tarih dolu olmalıdır.");
		}
		try {
			session = HibernateUtil.getSession();
			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			if (KSPConstants.MKK_KULLANICISI.equals(orderSP.getAsString("SENDER_TYPE"))) {
				if (orderSP.getAsString("SENDER_MEMBER").equals(orderSP.getAsString("RECEIVER")))
					privilage.put("MBR_ID", orderSP.getAsString("RECEIVER"));
				else
					privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			}
			else
				privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			MKKDateTime processDate = new MKKDateTime(orderSP.getAsString(PonConstants.PON_PROCESS_DATE));

			if (MKKDateTimeUtil.isBeforeDate(processDate, new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.T065_errorCode,
						" İşlem tarihi :" + processDate.toString() + " güncel tarihten büyük yada eşit olmalıdır.");

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MEMBER_ID", orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE));
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP.put("MIC_CODE", orderSP.getAsString(PonConstants.PON_MIC));
			issuerMemberSP = ServiceExecuter.execute(issuerMemberSP);
			if (!orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE).equals(orderSP.getAsString("SENDER_MEMBER"))) {
				throw new KSPException(ErrorConstants.U018_errorCode, "İhraçcı Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır.");
			}

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", orderSP.getAsString(PonConstants.PON_ISIN));
			securitySP.put("MIC", orderSP.getAsString(PonConstants.PON_MIC));
			securitySP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			securitySP = ServiceExecuter.execute(securitySP);

			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", orderSP.getAsString(PonConstants.PON_ADDITIONAL_DEF_CODE));
			addDefCodeSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			addDefCodeSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeSP.put("MBR_ID", orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE));
			addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN", orderSP.getAsString(PonConstants.PON_ISIN));
			isinSP = ServiceExecuter.execute(isinSP);
			Isin isin = session.get(Isin.class, isinSP.getAsString("ISIN_OID"));

			String issuerMember = issuerMemberSP.getAsString("MBR_OID");
			if (isinSP.isEmpty())
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");
			else if (!isinSP.getAsString("MBR_ID_OID").equals(issuerMember))
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu :" + orderSP.getAsString(PonConstants.PON_ISIN)
						+ " olan kıymetin ihraçcı üyesi belirtilen üyeden farklı olarak MKK sisteminde tanımlı");

			BigDecimal balanceISIN = PonUtil.getBalanceByIsinMicOid(securitySP.getAsString("ISIN_MIC_OID"));

			BigDecimal supplyAmount = new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT));
			BigDecimal capital = new BigDecimal(isinSP.getAsString("CAPITAL"));
			BigDecimal totalSupplyAmount = PonUtil.getPonSupplyAmount(securitySP.getAsString("ISIN_MIC_OID"));


			SP secSp = new SP();
			secSp.put("ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
			secSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			secSp = ServiceExecuter.execute(secSp);

			secSp.put("ISIN", secSp.get("ISIN"));
			secSp = secSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			String secClassCode = ServiceExecuter.execute(secSp).getAsString("SEC_CLASS_CODE");
			
			if (!StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode) && supplyAmount.compareTo(capital.subtract(balanceISIN.add(totalSupplyAmount))) > 0)
				throw new KSPException(ErrorConstants.H024_errorCode, " Arz adedi sermaye miktarıyla karşılanamıyor.");

			if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, secClassCode)
					|| StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode)
					|| StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)) {
				if (StringUtils.isEmpty(isin.getSalePlace()) || StringUtils.isEmpty(isin.getSatisSekli()))
					throw new KSPException(ErrorConstants.HA32_errorCode, "");
				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode))
					PonUtil.controlAndProcessLimits(issuerMemberSP.getAsString("MBR_OID"),
							new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT)), securitySP.getAsString("ISIN_MIC_OID"),
							PonConstants.OP_STAT_NEW, orderSP.getAsString("MESSAGE_OID"), orderSP.getAsString(PonConstants.PON_PROCESS_DATE),
							orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
				else
					PonUtil.controlAndProcessLimitsRel(issuerMemberSP.getAsString("MBR_OID"),
							new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT)), securitySP.getAsString("ISIN_MIC_OID"),
							PonConstants.OP_STAT_NEW, orderSP.getAsString("MESSAGE_OID"), orderSP.getAsString(PonConstants.PON_PROCESS_DATE),
							orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal(), orderSP.getAsString(PonConstants.PON_CURR_DATE), true);
			}
			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);

			PublicOfferNotification ponOrder = new PublicOfferNotification();
			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				ponOrder.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));
			ponOrder.setAddDefCodeOid(addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
			ponOrder.setIsinMicOid(securitySP.getAsString("ISIN_MIC_OID"));
			ponOrder.setIssuerMbrCodeOid(issuerMemberSP.getAsString("MBR_OID"));
			ponOrder.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			ponOrder.setMsgSeqNo(new BigDecimal(orderSP.getAsString(PonConstants.PON_ORDER_INDEX)));
			ponOrder.setPublicOfferAmount(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT)));
			ponOrder.setPublicOfferReferenceNumber(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER));
			ponOrder.setStateCode(KSPConstants.ORDER_STATUE_FIRST_ENTER);
			ponOrder.setProcessDate(orderSP.getAsString(PonConstants.PON_PROCESS_DATE));
			ponOrder.setOpType(orderSP.getAsString(PonConstants.PON_OP_TYPE));
			ponOrder.setCurrDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(PonConstants.PON_CURR_DATE)));

			if (PonUtil.existInSecTypes(isin.getDetClassCode()) && StringUtils.equals(isin.getSalePlace(), PonConstants.YURT_ICI)) {
				if (orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal().compareTo(new BigDecimal(0)) == 0) {
					throw new KSPException(ErrorConstants.H211_errorCode, "Kıymetin kıymet sınıf OST ise Kurul Ücreti hesaplanmış olmalıdır.");
				}
			}
			ponOrder.setBoardPrice(orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
			session.save(ponOrder);

			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(ponOrder);
			log.setIssuerMbrCodeOid(ponOrder.getIssuerMbrCodeOid());
			log.setNewValue(ponOrder.getStateCode());
			log.setOldValue(null);
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);
			session.save(log);
			session.flush();
			orderSP.put(PonConstants.PON_PROCESS_DATE,
					MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(PonConstants.PON_PROCESS_DATE))));

			if (orderSP.existsKey("FROM_CSV")) {
				MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"),
						orderSP.getAsString(PonConstants.PON_ORDER_INDEX),
						orderSP.getAsString("CSV_ROW"), null);
			}
			else
				PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			if (orderSP.existsKey("FROM_CSV")) {
				MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"),
						orderSP.getAsString(PonConstants.PON_ORDER_INDEX),
						orderSP.getAsString("CSV_ROW"), e);
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.PON_DELETE)
	public SP processOrder_DELETE_PON(SP orderSP) throws KSPException {
		Session session = null;
		try {
			PublicOfferNotification relatedPon = PonUtil
					.getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));
			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MEMBER_ID", orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE));
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP.put("MIC_CODE", orderSP.getAsString(PonConstants.PON_MIC));
			ServiceExecuter.execute(issuerMemberSP);
			SP control = new SP();
			control.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			control.put("MEMBER_ID", issuerMemberSP.getAsString("MEMBER_ID"));
			control = ServiceExecuter.execute(control);

			if (!orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE).equals(orderSP.getAsString("SENDER_MEMBER")))
				throw new KSPException(ErrorConstants.U018_errorCode, "İhraçcı Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır.");

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));

			if (KSPConstants.MKK_KULLANICISI.equals(orderSP.getAsString("SENDER_TYPE"))) {
				if (orderSP.getAsString("SENDER_MEMBER").equals(orderSP.getAsString("RECEIVER")))
					privilage.put("MBR_ID", orderSP.getAsString("RECEIVER"));
				else
					privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			}
			else
				privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (!(KSPConstants.ORDER_STATUE_FIRST_REFUSE.equals(relatedPon.getStateCode())))
				throw new KSPException(ErrorConstants.H114_errorCode, "Silinmek istenen halka arz kaydının durumu red giriş olmalıdır");

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);
			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(relatedPon);
			log.setIssuerMbrCodeOid(control.getAsString("MBR_OID"));
			log.setNewValue(KSPConstants.ORDER_STATUE_CANCEL);
			log.setOldValue(relatedPon.getStateCode());
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);
			session.save(log);
			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				relatedPon.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));
			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_CANCEL);
			session.update(relatedPon);
			session.flush();
			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.PON_UPDATE)
	public SP processOrder_UPDATE_PON(SP orderSP) throws KSPException {
		PublicOfferNotification relatedPon = PonUtil
				.getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			if (orderSP.get(PonConstants.PON_ADDITIONAL_DEF_CODE) == null) {
				throw new KSPException(ErrorConstants.H074_errorCode, "Validation Error : Ek tanım kodu dolu olmalıdır.");
			}

			else if (orderSP.get(PonConstants.PON_ISIN) == null) {
				throw new KSPException(ErrorConstants.H073_errorCode, "Validation Error : ISIN kodu dolu olmalıdır.");
			}

			else if (orderSP.get(PonConstants.PON_MIC) == null) {
				throw new KSPException(ErrorConstants.H002_errorCode, "Validation Error : MIC kodu dolu olmalıdır.");
			}

			else if (orderSP.get(PonConstants.PON_ORDER_INDEX) == null) {
				throw new KSPException(ErrorConstants.M049_errorCode, "Validation Error : Emir nunarası tanımlı olmalıdır.");
			}

			else if (orderSP.get(PonConstants.PON_ISSUER_MEMBER_CODE) == null) {
				throw new KSPException(ErrorConstants.U061_errorCode, "Validation Error : İhraçcı üye kodu dolu olmalıdır.");
			}

			else if (orderSP.get(PonConstants.PON_OFFER_AMOUNT) == null) {
				throw new KSPException(ErrorConstants.TM06_errorCode, "Validation Error : Miktar dolu olmalıdır.");
			}

			else if (orderSP.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null) {
				throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");
			}

			else if (orderSP.get(PonConstants.PON_PROCESS_DATE) == null) {
				throw new KSPException(ErrorConstants.T041_errorCode, "Validation Error : Tarih dolu olmalıdır.");
			}
			if (!(KSPConstants.ORDER_STATUE_FIRST_REFUSE.equals(relatedPon.getStateCode()))) {
				throw new KSPException(ErrorConstants.H114_errorCode, "Güncellenmek istenen halka arz kaydının durumu red giriş olmalıdır");
			}

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));

			if (KSPConstants.MKK_KULLANICISI.equals(orderSP.getAsString("SENDER_TYPE"))) {
				if (orderSP.getAsString("SENDER_MEMBER").equals(orderSP.getAsString("RECEIVER")))
					privilage.put("MBR_ID", orderSP.getAsString("RECEIVER"));
				else
					privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			}
			else
				privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			MKKDateTime processDate = new MKKDateTime(orderSP.getAsString(PonConstants.PON_PROCESS_DATE));

			if (MKKDateTimeUtil.isBeforeDate(processDate, new MKKDateTime(true))) {
				throw new KSPException(ErrorConstants.T065_errorCode,
						" İşlem tarihi :" + processDate.toString() + " güncel tarihten büyük yada eşit olmalıdır.");
			}

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MEMBER_ID", orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE));
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP.put("MIC_CODE", orderSP.getAsString(PonConstants.PON_MIC));

			issuerMemberSP = ServiceExecuter.execute(issuerMemberSP);

			if (!orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE).equals(orderSP.getAsString("SENDER_MEMBER")))
				throw new KSPException(ErrorConstants.U018_errorCode, "İhraçcı Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır.");

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", orderSP.getAsString(PonConstants.PON_ISIN));
			securitySP.put("MIC", orderSP.getAsString(PonConstants.PON_MIC));
			securitySP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			securitySP = ServiceExecuter.execute(securitySP);

			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", orderSP.getAsString(PonConstants.PON_ADDITIONAL_DEF_CODE));
			addDefCodeSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			addDefCodeSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeSP.put("MBR_ID", orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE));
			addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN", orderSP.getAsString(PonConstants.PON_ISIN));
			isinSP = ServiceExecuter.execute(isinSP);
			Isin isin = session.get(Isin.class, isinSP.getAsString("ISIN_OID"));
			if (isinSP.isEmpty())
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");
			else if (!isinSP.getAsString("MBR_ID_OID").equals(issuerMemberSP.getAsString("MBR_OID")))
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu :" + orderSP.getAsString(PonConstants.PON_ISIN)
						+ " olan kıymetin ihraçcı üyesi belirtilen üyeden farklı olarak MKK sisteminde tanımlı");

			SP balanceSP = new SP();
			balanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			balanceSP.put("ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
			balanceSP.put("GET_ALL_BALANCES", "");
			balanceSP = ServiceExecuter.execute(balanceSP);

			BigDecimal balanceISIN = new BigDecimal(0);

			if (balanceSP.get("BALANCE_COUNT").toInteger() != 0) {
				for (int j = 0; j < balanceSP.getSize("BALANCE"); j++) {
					balanceISIN = balanceISIN.add(new BigDecimal(balanceSP.getAsString("BALANCE", j, "BALANCE")));
				}
			}

			BigDecimal supplyAmount = new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT));

			BigDecimal capital = new BigDecimal(isinSP.getAsString("CAPITAL"));

			BigDecimal totalSupplyAmount = PonUtil.getPonSupplyAmount(securitySP.getAsString("ISIN_MIC_OID"));


			SP secSp = new SP();
			secSp.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			secSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			secSp = ServiceExecuter.execute(secSp);

			secSp.put("ISIN", secSp.get("ISIN"));
			secSp = secSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			String secClassCode = ServiceExecuter.execute(secSp).getAsString("SEC_CLASS_CODE");
			
			if (!StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode) && supplyAmount.compareTo(capital.subtract(balanceISIN.add(totalSupplyAmount))) > 0) {
				throw new KSPException(ErrorConstants.H024_errorCode, " Arz adedi sermaye miktarıyla karşılanamıyor.");
			}

			if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, secClassCode)
					|| StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode)
					|| StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)) {
				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode))
					PonUtil.controlAndProcessLimits(relatedPon.getIssuerMbrCodeOid(), relatedPon.getPublicOfferAmount(), relatedPon.getIsinMicOid(),
							PonConstants.OP_STAT_UPDATE, orderSP.getAsString("MESSAGE_OID"), relatedPon.getProcessDate(),
							orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
				else
					PonUtil.controlAndProcessLimitsRel(relatedPon.getIssuerMbrCodeOid(), relatedPon.getPublicOfferAmount(),
							relatedPon.getIsinMicOid(), PonConstants.OP_STAT_UPDATE, orderSP.getAsString("MESSAGE_OID"), relatedPon.getProcessDate(),
							orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal(), orderSP.getAsString(PonConstants.PON_CURR_DATE), true);
			}
			if (!(relatedPon.getAddDefCodeOid().equals(addDefCodeSP.getAsString("ADD_DEF_CODE_OID")))) {

				PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_ADD_DEF_CODE_OID);
				PublicOfferNotificationLog log = new PublicOfferNotificationLog();
				log.setPon(relatedPon);
				log.setIssuerMbrCodeOid(issuerMemberSP.getAsString("MBR_OID"));
				log.setNewValue(addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
				log.setOldValue(relatedPon.getAddDefCodeOid());
				log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				log.setUpdatedField(mapping);
				session.save(log);
			}

			if (!(relatedPon.getIsinMicOid().equals(securitySP.getAsString("ISIN_MIC_OID")))) {

				PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_ISIN_MIC_OID);
				PublicOfferNotificationLog log = new PublicOfferNotificationLog();
				log.setPon(relatedPon);
				log.setIssuerMbrCodeOid(issuerMemberSP.getAsString("MBR_OID"));
				log.setNewValue(orderSP.getAsString(PonConstants.PON_MIC) + "-" + orderSP.getAsString(PonConstants.PON_ISIN));
				SP isinMic = new SP();
				isinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				isinMic.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
				isinMic = ServiceExecuter.execute(isinMic);
				log.setOldValue(isinMic.getAsString("MIC") + "-" + isinMic.getAsString("ISIN_DESC"));
				log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				log.setUpdatedField(mapping);
				session.save(log);
			}
			if (relatedPon.getPublicOfferAmount().compareTo(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT))) != 0) {

				PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_PON_OFFER_AMOUNT);
				PublicOfferNotificationLog log = new PublicOfferNotificationLog();
				log.setPon(relatedPon);
				log.setIssuerMbrCodeOid(issuerMemberSP.getAsString("MBR_OID"));
				log.setNewValue(orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT));
				log.setOldValue(relatedPon.getPublicOfferAmount().toString());
				log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				log.setUpdatedField(mapping);
				session.save(log);
			}
			if (!(relatedPon.getProcessDate().equals(orderSP.getAsString(PonConstants.PON_PROCESS_DATE)))) {

				PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_PON_PROCESS_DATE);
				PublicOfferNotificationLog log = new PublicOfferNotificationLog();
				log.setPon(relatedPon);
				log.setIssuerMbrCodeOid(issuerMemberSP.getAsString("MBR_OID"));
				log.setNewValue(orderSP.getAsString(PonConstants.PON_PROCESS_DATE));
				log.setOldValue(relatedPon.getProcessDate());
				log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				log.setUpdatedField(mapping);
				session.save(log);
			}

			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);
			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(relatedPon);
			log.setIssuerMbrCodeOid(issuerMemberSP.getAsString("MBR_OID"));
			log.setNewValue(KSPConstants.ORDER_STATUE_FIRST_ENTER);
			log.setOldValue(relatedPon.getStateCode());
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);
			session.save(log);

			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				relatedPon.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));
			relatedPon.setAddDefCodeOid(addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
			relatedPon.setIsinMicOid(securitySP.getAsString("ISIN_MIC_OID"));
			relatedPon.setIssuerMbrCodeOid(issuerMemberSP.getAsString("MBR_OID"));
			relatedPon.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			relatedPon.setMsgSeqNo(new BigDecimal(orderSP.getAsString(PonConstants.PON_ORDER_INDEX)));
			relatedPon.setPublicOfferAmount(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT)));
			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_FIRST_ENTER);
			relatedPon.setProcessDate(orderSP.getAsString(PonConstants.PON_PROCESS_DATE));
			relatedPon.setOpType(orderSP.getAsString(PonConstants.PON_OP_TYPE));
			relatedPon.setCurrDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(PonConstants.PON_CURR_DATE)));
			if (PonUtil.existInSecTypes(isin.getDetClassCode()) && StringUtils.equals(isin.getSalePlace(), PonConstants.YURT_ICI)) {
				if (orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal().compareTo(new BigDecimal(0)) == 0) {
					throw new KSPException(ErrorConstants.H211_errorCode, "Kıymetin kıymet sınıf OST ise Kurul Ücreti hesaplanmış olmalıdır.");
				}
			}
			relatedPon.setBoardPrice(orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
			session.update(relatedPon);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}
}