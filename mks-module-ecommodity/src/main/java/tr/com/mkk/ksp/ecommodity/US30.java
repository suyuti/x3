package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FALSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_API;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LDH_HESABI;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationReason;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US30 implements KSPConstants, USConstants {

	@MksService(serviceName = MksServiceEnum.ELUS_US30_NEW_CANCEL)
	public SP newCancel(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			String isin = spIn.getAsString("ISIN");
			String ldMbrId = spIn.getAsString("LD_MBR_ID");
			String branchCode = spIn.getAsString("BRANCH_CODE");
			String akMbrId = spIn.getAsString("AK_MBR_ID");
			String accNo = spIn.getAsString("ACC_NO");
			String custodyType = SPUtil.existsInSPAndNotBlank(spIn, "CUSTODY_TYPE") ? spIn.getAsString("CUSTODY_TYPE") : USConstants.MISLEN_ACIK;
			String reason = spIn.getAsString("REASON");
			String from = spIn.getAsString("FROM");
			BigDecimal amount = new BigDecimal(spIn.getAsString("AMOUNT"));
			String userCode = spIn.getAsString("SENDER");
			String addDefCode = spIn.existsAndNotBlank("ADD_DEF_CODE") ? spIn.getAsString("ADD_DEF_CODE") : KSPConstants.EK_TANIM_ACIK;
			String userType = USUtil.getDefinedUser(userCode).getAsString("USER_TYPE");
			String ldhChecked = "0";
			String fromApi=spIn.existsAndNotBlank(PARAM_KEY_FROM_API) ? spIn.getAsString(PARAM_KEY_FROM_API) : PARAM_KEY_FALSE;
			if (StringUtils.equals(FROM_LD, from)) {
				ldhChecked = spIn.getAsString("LDH_HESABI");
			}

			if (custodyType.equals(USConstants.MISLEN_KAPALI))
				addDefCode = KSPConstants.EK_TANIM_KAPALI_HAMILINE;

			SP mbrSp = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "");

			if (mbrSp.getAsString("MBR_CLASS_CODE").equals(KSPConstants.MBR_CLASS_EKK)
					&& !mbrSp.getAsString("MBR_STATUS_CODE").equals(KSPConstants.MEMBER_STATUS_ACTIVE))
				throw new KSPException(ErrorConstants.US50_errorCode, "İşlem yapmak istediğiniz üyenin statüsü 'Aktif' olmalıdır.");

			/**
			 * Yetki Kontrolü yapılır. Hata Kodu : MY004
			 */
			if(!StringUtils.equals(fromApi,PARAM_KEY_TRUE))
			{
			if (StringUtils.equals(FROM_LD, from))
				USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_NEW_CANCEL_FROM_LD, ldMbrId, null);
			else if (StringUtils.equals(FROM_AK, from))
				USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_NEW_CANCEL_FROM_AK, akMbrId, null);
			}
			/**
			 * Kullanıcının şube bazında mesaj fonksiyonunda yetkisi olmalıdır. Hata Kodu : US36
			 */
			if (StringUtils.equals(FROM_LD, from))
				USUtil.hasUserBranchAuth(userCode, branchCode);

			/**
			 * Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır. Hata Kodu : US28
			 */
			session = HibernateUtil.getSession();
			String ldMbrOid = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "").getAsString("MBR_OID");
			String ldMbrStat = USUtil.call_ACCOUNT_GET_MEMBER("", ldMbrOid, "").getAsString("MBR_STATUS_CODE");

			if (StringUtils.equals(MEMBER_STATUS_CLOSED, ldMbrStat))
				throw new KSPException(ErrorConstants.US28_errorCode, "Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır.");

			String ldhHesapOid = null;

			if (StringUtils.equals(ldhChecked, "1")) {
				ldhHesapOid = USUtil.getMbrAccountByClass(ldMbrOid, KSPConstants.LISANSLI_DEPO_HAVUZ_HESABI).getAsString("ACC_OID");
				Account account = session.get(Account.class, ldhHesapOid);
				accNo = account.getAccsInMbrs().getMbrAccNo();
				if (StringUtils.equals(fromApi, PARAM_KEY_TRUE)) {
					spOut.put(PARAM_KEY_ACC_NO, accNo);
					spOut.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
					
				}
			}

			/**
			 * Aracı kurum geçerlilik kontrolü yapılır. (OR44)
			 */
			String akMbrOid = null;
			String accOid = null;
			if (!StringUtils.equals(ldhChecked, "1")) {
				akMbrOid = USUtil.validateMember(userType, akMbrId, ELUS, PURPOSE_ELUS_NEW_CANCEL_FROM_LD, MICS_ELUS, SENDER);

				/**
				 * Hesap geçerlilik kontrolü yapılır. (OR46)
				 */
				accOid = USUtil.validateAccount(userType, ELUS, PURPOSE_ELUS_NEW_CANCEL_FROM_LD, akMbrId, accNo, SENDER);
			}
			/**
			 * ISIN Geçerlilik kontrolü yapılır. (OR40)
			 */
			String isinMicOid = USUtil.validateISIN(isin, MICS_ELUS, userType, ELUS, PURPOSE_ELUS_NEW_CANCEL_FROM_LD);

			/**
			 * Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş olmalıdır. Hata Kodu : US38
			 */
			SP elusIsinSP = USUtil.getElusIsinDetail(isin, MICS_ELUS);
			if (!elusIsinSP.existsKey("ISIN_MIC_OID"))
				throw new KSPException(ErrorConstants.US38_errorCode, "Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş olmalıdır.");

			/**
			 * İptal adeti, üye+hesap+ISIN+aynen/mislen+Serbest alt hesaptaki bakiyeden küçük eşit olmalıdır. Hata Kodu : B065
			 */
			if (!StringUtils.equals(ldhChecked, "1")) {
				BigDecimal balance = USUtil.getBalanceByIsinAndCustodyType(accOid, isinMicOid, custodyType, KSPConstants.SERBEST, branchCode,
						elusIsinSP.getAsString("COMM_TYPE_OID"), addDefCode);
				if (amount.compareTo(balance) > 0)
					throw new KSPException(ErrorConstants.B065_errorCode, "Bakiye Yetersiz!");

				SP invSP = USUtil.getElusInvestorInfo(new SP().put("MERNIS_TAXNO", spIn.getAsString("TCKN_OR_VKN"))
						.put("MEMBER_ID", akMbrId)
						.put("ACC_NO", accNo));

				boolean fromOi = true;
				if (spIn.existsKey("FROM_OI"))
					fromOi = false;

				if ((!(invSP.existsKey("HAS_INVESTOR") && invSP.get("HAS_INVESTOR").toBoolean())) && fromOi)
					throw new KSPException(ErrorConstants.US41_errorCode, "Lütfen Mudi bilgilerinin doğruluğu kontrol edip, tekrar deneyiniz.");
			}

			if (StringUtils.equals(ldhChecked, "1")) {

				BigDecimal balance = USUtil.getBalanceByIsinAndCustodyType(ldhHesapOid, isinMicOid, custodyType, KSPConstants.SERBEST, branchCode,
						elusIsinSP.getAsString("COMM_TYPE_OID"), addDefCode);
				if (amount.compareTo(balance) > 0)
					throw new KSPException(ErrorConstants.B065_errorCode, "Bakiye Yetersiz!");
			}

			/**
			 * İptal miktarı tanımlanmış olan işlem katlarından farklı olmamalıdır. Hata Kodu :US21
			 */
			USUtil.amountCoefficientValid(isin, MICS_ELUS, amount, OP_TYPE_CANCEL);

			/**
			 * ISIN+Şube kodu tutarlı olmalıdır. Hata Kodu : US35 Bu case'de depo yok.
			 */
			if (!(StringUtils.equals(elusIsinSP.getAsString("BRANCH_CODE"), branchCode)
					&& branchCode.length() == elusIsinSP.getAsString("BRANCH_CODE").length()))
				throw new KSPException(ErrorConstants.US35_errorCode, "");

			/**
			 * ELUS iptal için OR50 kontrolü
			 */

			SP controlSP = new SP();
			if (!StringUtils.equals(ldhChecked, "1")) {
				controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
				controlSP.put("MSG_TYPE", KSPConstants.ELUS);
				controlSP.put("USER_CODE", userCode);
				controlSP.put("FROM_MBR_ID_OID", akMbrOid);
				controlSP.put("FROM_CSD_ACC_ID_OID", accOid);
				controlSP.put("ISIN_MIC_OID", isinMicOid);
				ServiceExecuter.execute(controlSP);
			}

			String cancelRefNo;
			do {
				cancelRefNo = USUtil.generateRefNo(OP_TYPE_CANCEL);
			}
			while (USUtil.checkRefNo(cancelRefNo));

			ECOperationEntry ecOpEntry = new ECOperationEntry();
			ecOpEntry.setAmount(amount);
			if (StringUtils.equals(ldhChecked, "1"))
				ecOpEntry.setCsdAccIdOid(ldhHesapOid);
			else
				ecOpEntry.setCsdAccIdOid(accOid);
			ecOpEntry.setCustodyType(custodyType);
			ecOpEntry.setEcBranch(USUtil.findBranchObj(ldMbrId, branchCode));
			ecOpEntry.setDepositMernisTaxNo(spIn.getAsString("TCKN_OR_VKN"));
			if (StringUtils.equals(FROM_LD, from)) {
				ecOpEntry.setOpStartMbrIdOid(ldMbrOid);
				ecOpEntry.setOpStat(USConstants.ILK_GIRIS);
			}
			else if (StringUtils.equals(FROM_AK, from)) {
				ecOpEntry.setOpStartMbrIdOid(akMbrOid);
				ecOpEntry.setOpStat(USConstants.GIRIS);
			}

			if (StringUtils.equals(ecOpEntry.getEcBranch().getBranchOpStat(), USConstants.SUBE_ISLEM_DURUMU_PASIF) 
					|| StringUtils.equals(ecOpEntry.getEcBranch().getBranchOpStat(), USConstants.SUBE_ISLEM_DURUMU_ASKI_IHRAC_IPTAL_YAPAMAZ)
					|| StringUtils.equals(ecOpEntry.getEcBranch().getBranchOpStat(), USConstants.SUBE_ISLEM_DURUMU_IHRAC_IPTAL))
				throw new KSPException(ErrorConstants.US37_errorCode);

			IsinsMic isinMic = session.get(IsinsMic.class, isinMicOid);

			ecOpEntry.setIsinMic(isinMic);
			ecOpEntry.setOpDate(new MKKDateTime().getDateTime());

			ecOpEntry.setOpType(OP_TYPE_CANCEL);
			ecOpEntry.setReference(cancelRefNo);
			ecOpEntry.setReason((ECOperationReason) session.get(ECOperationReason.class, reason));
			session.save(ecOpEntry);
			session.flush();

			USUtil.createEcTransaction(USUtil.getAddDefCodeOid(addDefCode), amount, ecOpEntry, isinMicOid, USConstants.GIRIS);

			if (StringUtils.equals(FROM_LD, from))
				USUtil.createOpStateLog(ecOpEntry, spIn.getAsString("MESSAGE_OID"), USConstants.ILK_GIRIS, USConstants.ILK_GIRIS);
			else if (StringUtils.equals(FROM_AK, from))
				USUtil.createOpStateLog(ecOpEntry, spIn.getAsString("MESSAGE_OID"), USConstants.GIRIS, USConstants.GIRIS);
			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", true);
			spOut.put("CANCEL_REF_NO", cancelRefNo);
			try {
				if (StringUtils.equals(FROM_AK, from)) {
					USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_US36_ACCEPT_AK, akMbrId, null);
					spIn.remove("MSG_FUNCTION_OID");
					spIn.remove("PURPOSE");
					spIn.put("PURPOSE", PURPOSE_ELUS_US36_ACCEPT_AK);
					spIn.put("REF_NO", cancelRefNo);
					spIn.put("OP_STAT", USConstants.GIRIS);
					spIn.setServiceName(MksServiceEnum.ELUS_US36_ACCEPT);
					ServiceExecuter.execute(spIn);
				}
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, "US36 onay sürecinde hata alındı:" + e.getCode());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
	
	/***
	 * ld-export-cancel apisi için özelleştirilmiş servis
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_US30_CANCEL_REQUEST)
	public SP proxyService(SP spIn) throws KSPException {

		SP spOut = new SP();
		try {
			String custodyType = spIn.getAsStringNotFound(PARAM_KEY_CUSTODY_TYPE);
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
			String ldMemberCode = spIn.getAsString(PARAM_KEY_LD_MBR_ID);
			String addDefCode = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE);
			String reason=spIn.getAsString(PARAM_KEY_REASON);
			
			if (!StringUtils.equals(senderMember, ldMemberCode))
				throw new KSPException(ErrorConstants.US290_errorCode,"sender ile ldMemberCode alanında gönderilen üye kodu bilgisi aynı olmalıdır. ");
			
			if (StringUtils.equals(custodyType, "K") && StringUtils.isBlank(addDefCode))
				throw new KSPException(ErrorConstants.US291_errorCode,"Type alanında “Aynen” gönderildiğinde reference gönderimi zorunludur. ");			

			if(StringUtils.equals("C", reason))
				spIn.put(PARAM_KEY_REASON,"CIP");
			else if (StringUtils.equals("M", reason))
				spIn.put(PARAM_KEY_REASON,"CUK");
			
			if (StringUtils.equals(custodyType, "K")) {
               String addDefCodeResult= USUtil.getAddDefCode( spIn.getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE));

				if (StringUtils.equals(addDefCodeResult, ""))
					throw new KSPException(ErrorConstants.US91_errorCode, "İptal edilmek istenen işlem bulunamadı.");
				
				spIn.put(PARAM_KEY_ADD_DEF_CODE,addDefCodeResult);
			}
			
			SP cancelApprovalSpIn = new SP(spIn);
			cancelApprovalSpIn.setServiceName(MksServiceEnum.ELUS_US30_NEW_CANCEL);
			SP cancelApprovalSpOut = ServiceExecuter.execute(cancelApprovalSpIn);

			String cancelRefNo = cancelApprovalSpOut.getAsString(PARAM_KEY_CANCEL_REF_NO);
			String accNo= cancelApprovalSpOut.getAsStringNotFound(PARAM_KEY_ACC_NO);
			
			if (StringUtils.equals(spIn.getAsString(PARAM_KEY_LDH_HESABI), "1") && StringUtils.isEmpty(spIn.getAsString(PARAM_KEY_ADD_DEF_CODE)))
				cancelApprovalSpIn.put(PARAM_KEY_ADD_DEF_CODE, cancelApprovalSpOut.getAsString(ADD_DEF_CODE));

			if (StringUtils.equals(spIn.getAsString("LDH_HESABI"), "1"))
				cancelApprovalSpIn.put(PARAM_KEY_ACC_NO, accNo);
			
			cancelApprovalSpIn.setServiceName(MksServiceEnum.ELUS_US32_APPROVE);
			cancelApprovalSpIn.put(PARAM_KEY_OP_TYPE, "ONAY");
			cancelApprovalSpIn.put(PARAM_KEY_REF_NO, cancelRefNo);
			ServiceExecuter.execute(cancelApprovalSpIn);
			
			spOut.put(PARAM_KEY_CANCEL_REF_NO, cancelRefNo);
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;

	}
}