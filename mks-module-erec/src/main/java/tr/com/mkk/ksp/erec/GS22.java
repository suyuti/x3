package tr.com.mkk.ksp.erec;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecMapper;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequest;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequestLog;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Erec)
public class GS22 {

	@MksService(serviceName = MksServiceEnum.GS22_APPROVE_PRIMARY_OBLIGATION_REQUEST)
	public SP approvePrimaryObligationRequest(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String requestOid = spIn.getAsString("REQUEST_OID");
			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			GmsPrimaryObligationRequest newRequest = session.get(GmsPrimaryObligationRequest.class, requestOid);

			BigDecimal flatCertCount = newRequest.getFlatInfo().getSertifikaAdedi();

			SP validatorSP = new SP();
			SPUtil.copyValuesIntoSP(spIn, validatorSP, new String[] { "SENDER_TYPE", "TYPE", "PURPOSE" });

			validatorSP.put("REQUEST_OID", newRequest.getObjid());
			validatorSP.put("ACC_NO", "");
			validatorSP.put("ACC_OID", newRequest.getAccIdOid());
			validatorSP.put("FLAT_OID", newRequest.getFlatInfo().getObjid());
			validatorSP.put("FLAT_CERT_COUNT", flatCertCount);
			validatorSP.put("MBR_ID", newRequest.getMemberInfo().getMbrId());
			validatorSP.put("ISIN_CODE", newRequest.getIsinMicInfo().getIsin().getIsin());
			validatorSP.put("PROJECT_CODE", newRequest.getFlatInfo().getProjectInfo().getProjectId());

			validateSPForApprovePrimaryObligationRequest(validatorSP);

			newRequest.setOpStat(ErecConstants.OP_STAT_GIRIS_ONAY);
			newRequest.setOpDate(new MKKDateTime().getDateTime());

			session.save(newRequest);
			session.flush();

			// Create GSBLK Instruction
			SP instSP = ErecUtil.createInstruction(
					newRequest.getMemberInfo().getObjid(), newRequest.getMemberInfo().getObjid(),
					newRequest.getAccIdOid(), newRequest.getAccIdOid(),
					new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid(), new SubAccountModel().findBySubAccCode(ErecConstants.SUB_ACC_GSBL).getObjid(),
					newRequest.getIsinMicInfo().getObjid(), new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid(),
					flatCertCount,
					ErecConstants.INST_CODE_GSBLK,
					msgIdOid,
					"1",
					KSPConstants.ANLIK);

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(newRequest, msgIdOid, instSP.getAsString("MKK_INST_OID"));
			session.save(requestLog);
			session.flush();

			// Make notification
			makeApprovementNotification(newRequest, ErecConstants.PURPOSE_GS22_APPROVE_PRIMARY_OBLIGATION_REQUEST);

			SP notifSP = new SP(spIn);
			notifSP.put("ISIN_CODE", newRequest.getIsinMicInfo().getIsin().getIsin());
			notifSP.put("FLAT_BLOCK", newRequest.getFlatInfo().getBlok());
			notifSP.put("FLAT_NO", newRequest.getFlatInfo().getDaireNo());

			// Make investor notification
			makeNotificationToInvestors(notifSP, newRequest.getAccIdOid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.GS22_CANCEL_PRIMARY_OBLIGATION_REQUEST)
	public SP cancelPrimaryObligationRequest(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String requestOid = spIn.getAsString("REQUEST_OID");
			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			GmsPrimaryObligationRequest newRequest = session.get(GmsPrimaryObligationRequest.class, requestOid);

			// Validation
			if (!ErecUtil.isPrimaryObligationRequestExists(requestOid, ErecConstants.OP_STAT_GIRIS))
				throw new KSPException(ErrorConstants.GS004_errorCode, "Onaylanacak veya İptal edilecek kaydın Durum Kodu GR-Giriş olmalıdır.");

			newRequest.setOpStat(ErecConstants.OP_STAT_GIRIS_IPTAL);

			session.save(newRequest);
			session.flush();

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(newRequest, msgIdOid, null);
			session.save(requestLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.GS22_CANCEL_APPROVED_PRIMARY_OBLIGATION_REQUEST)
	public SP cancelApprovedPrimaryObligationRequest(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String requestOid = spIn.getAsString("REQUEST_OID");
			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			GmsPrimaryObligationRequest newRequest = session.get(GmsPrimaryObligationRequest.class, requestOid);

			// Validation
			if (!ErecUtil.isPrimaryObligationRequestExists(requestOid, ErecConstants.OP_STAT_GIRIS_ONAY))
				throw new KSPException(ErrorConstants.GS005_errorCode, "İptal girişi yapılacak kaydın Durum Kodu ON-Onay olmalıdır.");

			newRequest.setOpStat(ErecConstants.OP_STAT_ONAY_IPTAL_GIRIS);

			session.save(newRequest);
			session.flush();

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(newRequest, msgIdOid, null);
			session.save(requestLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.GS22_APPROVE_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST)
	public SP approveApprovedPrimaryObligationCancelRequest(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String requestOid = spIn.getAsString("REQUEST_OID");
			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			GmsPrimaryObligationRequest newRequest = session.get(GmsPrimaryObligationRequest.class, requestOid);

			// Validation
			if (!ErecUtil.isPrimaryObligationRequestExists(requestOid, ErecConstants.OP_STAT_ONAY_IPTAL_GIRIS))
				throw new KSPException(ErrorConstants.GS006_errorCode, "Onaylanacak veya İptal edilecek kaydın Durum Kodu IG-İptal Giriş olmalıdır.");

			// Create GSBLC Instruction
			SP instSP = ErecUtil.createInstruction(
					newRequest.getMemberInfo().getObjid(), newRequest.getMemberInfo().getObjid(),
					newRequest.getAccIdOid(), newRequest.getAccIdOid(),
					new SubAccountModel().findBySubAccCode(ErecConstants.SUB_ACC_GSBL).getObjid(), new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid(),
					newRequest.getIsinMicInfo().getObjid(), new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid(),
					newRequest.getFlatInfo().getSertifikaAdedi(),
					ErecConstants.INST_CODE_GSBLC,
					msgIdOid,
					"1",
					KSPConstants.ANLIK);

			newRequest.setOpStat(ErecConstants.OP_STAT_ONAY_IPTAL_ONAY);

			session.save(newRequest);
			session.flush();

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(newRequest, msgIdOid, instSP.getAsString("MKK_INST_OID"));
			session.save(requestLog);
			session.flush();

			// Make notification
			makeApprovementNotification(newRequest, ErecConstants.PURPOSE_GS22_APPROVE_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.GS22_CANCEL_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST)
	public SP cancelApprovedPrimaryObligationCancelRequest(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String requestOid = spIn.getAsString("REQUEST_OID");
			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			GmsPrimaryObligationRequest newRequest = session.get(GmsPrimaryObligationRequest.class, requestOid);

			// Validation
			if (!ErecUtil.isPrimaryObligationRequestExists(requestOid, ErecConstants.OP_STAT_ONAY_IPTAL_GIRIS))
				throw new KSPException(ErrorConstants.GS006_errorCode, "Onaylanacak veya İptal edilecek kaydın Durum Kodu IG-İptal Giriş olmalıdır.");

			newRequest.setOpStat(ErecConstants.OP_STAT_GIRIS_ONAY);

			session.save(newRequest);
			session.flush();

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(newRequest, msgIdOid, null);
			session.save(requestLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static SP validateSPForApprovePrimaryObligationRequest(SP spIn) throws KSPException {
		String requestOid = spIn.getAsString("REQUEST_OID");

		if (!ErecUtil.isPrimaryObligationRequestExists(requestOid, ErecConstants.OP_STAT_GIRIS))
			throw new KSPException(ErrorConstants.GS004_errorCode, "Onaylanacak veya İptal edilecek kaydın Durum Kodu GR-Giriş olmalıdır.");

		return GS20.validateSPForNewPrimaryObligationRequest(spIn);
	}

	private static void makeApprovementNotification(GmsPrimaryObligationRequest newRequest, String purpose) throws KSPException {
		try {
			Member ihMember = CacheHelper.getCacheByOid(newRequest.getIsinMicInfo().getIsin().getMbrIdOid(), Member.class);
			Account account = (Account) HibernateUtil.getSession().get(Account.class, newRequest.getAccIdOid());

			// Notification
			SP notifSP = new SP();
			notifSP.put("PURPOSE", purpose);
			notifSP.put("TYPE", KSPConstants.GS);
			notifSP.put("IHR_UYE_KODU", ihMember.getMbrId());
			notifSP.put("IHR_UYE_UNVAN", ihMember.getTitle());
			notifSP.put("YK_UYE_KODU", newRequest.getMemberInfo().getMbrId());
			notifSP.put("YK_UYE_UNVAN", newRequest.getMemberInfo().getTitle());
			notifSP.put("YK_HESAP_NO", account.getAccsInMbrs().getMbrAccNo());
			notifSP.put("PROJE_ADI", newRequest.getFlatInfo().getProjectInfo().getProjectName());
			notifSP.put("ISIN", newRequest.getIsinMicInfo().getIsin().getIsin());
			notifSP.put("BLOK", newRequest.getFlatInfo().getBlok());
			notifSP.put("DAIRE", newRequest.getFlatInfo().getDaireNo());

			ErecUtil.makeNotification(notifSP, "1", ErrorConstants._0000_errorCode, "", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	private static void makeNotificationToInvestors(SP spParam, String csdAccId) throws KSPException {
		try {
			SP spIn = new SP();
			spIn.put("ACC_OID", csdAccId);
			spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
			SP investorsSP = ServiceExecuter.execute(spIn);

			String registryNo = "";
			for (int i = 0; i < investorsSP.getSize("LIST"); i++) {
				try {
					registryNo = investorsSP.get("LIST", i, "REG_NO").toString();
					spParam.put("INV_FULLNAME", investorsSP.get("LIST", i, "FIRST_NAME").toString() + " " + investorsSP.get("LIST", i, "LAST_NAME").toString());
					makeNotificationToInvestor(spParam, registryNo);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, registryNo + " icin bildirim gonderirken hata alindi", e);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void makeNotificationToInvestor(SP spParam, String registryNo) throws KSPException {
		try {
			SP addressSP = new SP();
			addressSP.put("REGISTRY_NO", registryNo);
			addressSP.put("ADDRESS_TYPE", KSPConstants.ADRES_WEB);
			addressSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_ADDRESS);
			addressSP = ServiceExecuter.execute(addressSP);

			SP notifSP = new SP(spParam);
			notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_INV_NOTIFICATION_WITHOUT_INVESTOR);
			notifSP.put("NOTIF_SUBJECT", KSPConstants.NOTIF_SUBJECT_YATIRIMCI_BILDIRIM);
			notifSP.put("TEMPLATE_CODE", ErecConstants.GS22_TEMPLATE_CODE);

			if (addressSP.existsAndNotBlank("MOBILE")) {
				notifSP.put("CHANNEL", "S"); // SMS
				notifSP.put("DESTINATION", addressSP.getAsString("MOBILE"));

				ServiceExecuter.execute(notifSP);
			}

			if (addressSP.existsAndNotBlank("EMAIL1")) {
				notifSP.put("CHANNEL", "E"); // EMAIL
				notifSP.put("DESTINATION", addressSP.getAsString("EMAIL1"));

				ServiceExecuter.execute(notifSP);
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
	}
}