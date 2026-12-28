package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FORM_XML;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECAnalyseAmountOp;
import tr.com.mkk.ksp.ecommodity.orm.ECAnalysisResult;
import tr.com.mkk.ksp.ecommodity.orm.ECBranch;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchCpcity;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECLdwhDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECOpTransaction;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationForm;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationStateLog;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * ELUS İhraç onay/iptal işleminin gerçekleştirildiği sınıftır.
 * 
 * @author merden
 */
@Component(name = MksComponent.Ecommodity)
public class US22 implements KSPConstants {
	/**
	 * <b>Servis adi: </b>ELUS_CONFIRM_NEW_EXPORT <br>
	 * <b>Amac: </b>Elus İhraç onay işlemini gerçekleştiren servis. <br>
	 * <b>Spec: </b>US22 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=22481963 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ELUS_CONFIRM_NEW_EXPORT)
	public SP processOrder_ELUS_CONFIRM_NEW_EXPORT(SP orderSP) throws KSPException {
		String localDateStr = new MKKDateTime(true).toDateString();
		String localTimeStr = new MKKDateTime(false).toTimeString();
		Session session = null;
		SP spOut = new SP();
		try {
			SP srvOut;

			USUtil.accessControlAskForPrivilage(orderSP.getAsString(MESSAGE_PARAM_SENDER_USER),
			        orderSP.getAsString(MESSAGE_PARAM_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_PURPOSE),
			        orderSP.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE), "");

			// -----------------------------------------------------------------------
			// US36 Kullanıcının şube bazında mesaj fonksiyonunda yetkisi olmalıdır.
			// -----------------------------------------------------------------------
			USUtil.hasUserBranchAuth(orderSP.getAsString(MESSAGE_PARAM_SENDER_USER), orderSP.getAsString(USConstants.BRANCH_CODE));

			session = HibernateUtil.getSession();

			ECOperationEntry opEntry = session.get(ECOperationEntry.class, orderSP.getAsString(USConstants.OID));

			// Mevcut kayıt kilitlenir
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(opEntry);
				session.refresh(opEntry);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, USConstants.USE_ANOTHER_USER_MESSAGE);
			}

			String akMbrId = USUtil.call_ACCOUNT_GET_MEMBER("", "", opEntry.getCsdAccIdOid()).getAsString(USConstants.MBR_ID);
			SP ldMbrSP = USUtil.call_ACCOUNT_GET_MEMBER("", opEntry.getOpStartMbrIdOid(), "");
			SP akMbrSP = USUtil.call_ACCOUNT_GET_MEMBER(akMbrId, "", "");
			String akMbrIdTitle = akMbrSP.getAsString(USConstants.MBR_TITLE);
			String ldMbrId = ldMbrSP.getAsString(USConstants.MBR_ID);
			String ldMbrIdTitle = ldMbrSP.getAsString(USConstants.MBR_TITLE);
			String accNo = USUtil.getAccount(opEntry.getCsdAccIdOid()).getAsString(USConstants.ACC_NO);
			String isin = opEntry.getIsinMic().getIsin().getIsin();

			orderSP.put(USConstants.AK_MBR_ID, akMbrId);
			orderSP.put(USConstants.ISIN, isin);
			orderSP.put(USConstants.ACC_NO, accNo);
			orderSP.put(USConstants.LD_MBR_ID, ldMbrId);

			spOut.put(USConstants.OID, opEntry.getObjid());
			spOut.put(USConstants.LD_MBR_ID_TITLE, ldMbrId + " - " + ldMbrIdTitle);
			spOut.put(USConstants.AK_MBR_ID_TITLE, akMbrId + " - " + akMbrIdTitle);
			spOut.put(USConstants.ACC_NO, accNo);
			spOut.put(USConstants.ISIN_DEF, isin + " - " + opEntry.getIsinMic().getIsin().getIsinDesc());

			orderSP.put(USConstants.LD_MBR_ID_TITLE, ldMbrIdTitle);
			orderSP.put(USConstants.AK_MBR_ID_TITLE, akMbrIdTitle);

			// -----------------------------------------------------------------------
			// OR44 Üye geçerlilik kontrolleri
			// -----------------------------------------------------------------------
			USUtil.validateMember(orderSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE),
					akMbrId,
			        orderSP.getAsString(MESSAGE_PARAM_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_PURPOSE),
			        MICS_ELUS,
			        SENDER);

			// -----------------------------------------------------------------------
			// US20 Alıcı üyenin ELÜS saklama yetkisi olmalıdır.
			// -----------------------------------------------------------------------
			USUtil.hasMemberEcommodityCustodyAuth(akMbrId, MICS_ELUS);

			// -----------------------------------------------------------------------
			// OR44 Üye geçerlilik kontrolleri
			// -----------------------------------------------------------------------
			USUtil.validateMember(orderSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE),
					ldMbrId,
			        orderSP.getAsString(MESSAGE_PARAM_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_PURPOSE),
			        MICS_ELUS,
			        SENDER);

			// -----------------------------------------------------------------------
			// US37 Şube işlem durumu aktif olmalıdır.
			// -----------------------------------------------------------------------
			USUtil.hasBranchActive(ldMbrId, orderSP.getAsString(USConstants.US_BRANCH_CODE));

			// -----------------------------------------------------------------------
			// OR46 Hesap geçerlilik kontrolleri
			// -----------------------------------------------------------------------
			USUtil.validateAccount(orderSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_PURPOSE),
					akMbrId,
					accNo,
			        SENDER);

			// -----------------------------------------------------------------------
			// OR40 ISIN geçerlilik kontrolleri
			// -----------------------------------------------------------------------
			USUtil.validateISIN(isin,
			        MICS_ELUS,
			        orderSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_PURPOSE));

			// -------------------------------------------------------------------------
			// US38 Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş
			// olmalıdır.
			// -------------------------------------------------------------------------
			USUtil.hasElusIsinDetail(isin, MICS_ELUS);

			// -------------------------------------------------------------------------
			// US25 Kaydın durumu GR olmalıdır
			// -------------------------------------------------------------------------
			if (!StringUtils.equals(USConstants.GIRIS, opEntry.getOpStat()))
				throw new KSPException(ErrorConstants.US25_errorCode, "Kaydın durumu GR olmalıdır!");

			// -------------------------------------------------------------------------
			// Investor bilgi kontrolü
			// -------------------------------------------------------------------------
			SP invSP = USUtil.getElusInvestorInfo(new SP()
			        .put(USConstants.MERNIS_TAXNO, orderSP.getAsString(KSPParameterConstants.PARAM_KEY_MERNIS_TAXNO))
			        .put(USConstants.MEMBER_ID, akMbrId)
			        .put(USConstants.ACC_NO, accNo));

			if (!(invSP.existsKey(KSPParameterConstants.PARAM_KEY_HAS_INVESTOR) && invSP.get(KSPParameterConstants.PARAM_KEY_HAS_INVESTOR).toBoolean()))
				throw new KSPException("Lütfen Mudi bilgilerinin doğruluğu kontrol edip, tekrar deneyiniz.");

			spOut.put(USConstants.MERNIS_TAXNO, opEntry.getDepositMernisTaxNo());
			spOut.put(USConstants.NAME_TITLE, invSP.getAsString(USConstants.AD_SOYAD_UNVAN));
			spOut.put(USConstants.ADDRESS, invSP.getAsString(USConstants.ADDRESS));
			spOut.put(USConstants.TEL, invSP.getAsString(USConstants.TEL));
			spOut.put(USConstants.EMAIL, invSP.getAsString(USConstants.EMAIL));

			// -------------------------------------------------------------------------------------------------------
			// US21 Girilen miktar, tanımlanmış olan minimum değerin altında ve
			// işlem katlarından farklı olmamalıdır.
			// -------------------------------------------------------------------------------------------------------
			USUtil.amountCoefficientValid(isin, MICS_ELUS, opEntry.getAmount(), USConstants.OP_TYPE_EXPORT);

			SP isinDetailSP = USUtil.getElusIsinDetail(isin, MICS_ELUS);

			spOut.put(USConstants.COMM_TYPE_GROUP, isinDetailSP.getAsString(USConstants.COMM_TYPE) + " - " + isinDetailSP.getAsString(USConstants.US_COMM_GROUP));
			spOut.put(USConstants.COMM_SUBGROUP_CLASS, isinDetailSP.getAsString(USConstants.COMM_SUBGROUP) + " - " + isinDetailSP.getAsString(USConstants.US_COMM_CLASS));
			spOut.put(KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE, isinDetailSP.getAsString(KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE));
			spOut.put(KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE, orderSP.getAsString(KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE));
			spOut.put(USConstants.COMM_UNIT, isinDetailSP.getAsString(USConstants.COMM_UNIT));

			ECOpTransaction opTransaction = session.get(ECOpTransaction.class,
					USUtil.getOpTransactionOid(opEntry.getObjid(), USConstants.OP_TYPE_EXPORT)
			                .getAsString(USConstants.LIST, 0, USConstants.US_OBJID));

			ECBranch ecBranch = USUtil.findBranchObj(ldMbrId, orderSP.getAsString(USConstants.US_BRANCH_CODE));

			// Check branch capacity and branch sub capacity (if necessary)
			ECBranchCpcity ecBranchCapacity = USUtil.checkAndGetBranchCapacity(ecBranch.getObjid(), opEntry.getIsinMic().getIsin().getDetClassCode(), 
						                                                       isinDetailSP.getAsString(PARAM_KEY_COMM_TYPE_OID), orderSP.get(PARAM_KEY_AMOUNT).toBigDecimal(), true);

			if (StringUtils.isNotEmpty(ecBranch.getAuthMbrIdOid())) {
				Member m = session.get(Member.class, ecBranch.getAuthMbrIdOid());
				spOut.put(KSPParameterConstants.PARAM_KEY_AUTH_MBR_ID, m.getMbrId() + " - " + m.getTitle());
			}
			else
				spOut.put(KSPParameterConstants.PARAM_KEY_AUTH_MBR_ID, "");

			spOut.put(KSPParameterConstants.PARAM_KEY_BRANCH_CODE_NAME, ecBranch.getBranchCode() + " - " + ecBranch.getBranchName());
			spOut.put(KSPParameterConstants.PARAM_KEY_BRANCH_ADDRESS, ecBranch.getBranchAddress());
			spOut.put(KSPParameterConstants.PARAM_KEY_SUBE_NO, ecBranch.getBranchCode());
			spOut.put(KSPParameterConstants.PARAM_KEY_AMOUNT, opEntry.getAmount());
			spOut.put(KSPParameterConstants.PARAM_KEY_DEPOSIT_DATE, MKKDateTimeUtil.formatAsMKKDate(opEntry.getDepositDate()));
			spOut.put(KSPParameterConstants.PARAM_KEY_EXPORT_DATE, new MKKDateTime(true).toDateString());
			spOut.put(KSPParameterConstants.PARAM_KEY_OP_DATE, MKKDateTimeUtil.formatAsMKKDate(opEntry.getOpDate()));

			Query<ECAnalysisResult> query = session.createQuery("select eca from ECAnalysisResult eca where eca.ecOperationEntry.objid=:opOid order by eca.ecAnalysisName.analysisName asc");
			query.setParameter("opOid", opEntry.getObjid());
			List<ECAnalysisResult> listAnalysis = query.list();
			int i = 1;
			ECAnalysisResult eAnalysisResult;
			for (int a = 0; a < listAnalysis.size(); a++) {
				 eAnalysisResult =  listAnalysis.get(a);
				spOut.put("A_" + i + "_NAME", eAnalysisResult.getEcAnalysisName().getAnalysisName());
				spOut.put("A_" + i + "_RESULT", eAnalysisResult.getAnalysisResult());
				i++;
				if (i == 6)
					break;
			}

			int lastDepositMonth = new MKKDateTime(isinDetailSP.getAsString(KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE)).getMonth();
			int lastDepositYear = new MKKDateTime(isinDetailSP.getAsString(KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE)).getYear();

			int thisMonth = new MKKDateTime(orderSP.getAsString(KSPParameterConstants.PARAM_KEY_DEPOSIT_DATE)).getMonth();
			int thisYear = new MKKDateTime(orderSP.getAsString(KSPParameterConstants.PARAM_KEY_DEPOSIT_DATE)).getYear();
			boolean checkDate = true;
			if (thisYear > lastDepositYear || (thisMonth > lastDepositMonth && thisYear == lastDepositYear))
				checkDate = false;

			if (!checkDate)
				throw new KSPException(ErrorConstants.US23_errorCode, "Son depolama tarihinden sonra ihraç yapılamaz");

			// -------------------------------------------------------------------------------------------------------
			// US65 Üyenin lisans geçerlilik tarihi geçerli olmalıdır.
			// -------------------------------------------------------------------------------------------------------

			SP spMember;
			spMember = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "");
			String mbrOid = spMember.getAsString(USConstants.MBR_OID);

			ECLdwhDetail ecLdwhDetail = USUtil.getTotalECLdwhDetail(mbrOid);
			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime ldwhStartDate = new MKKDateTime(ecLdwhDetail.getStartDate());
			MKKDateTime ldwhEndDate = new MKKDateTime(ecLdwhDetail.getEndDate());
			if (!(MKKDateTimeUtil.isLessThanOrEqualToDate(ldwhStartDate, today) && (MKKDateTimeUtil.isGreaterThanOrEqualToDate(ldwhEndDate, today))))
				throw new KSPException(ErrorConstants.US65_errorCode, "Üyenin lisans geçerlilik tarihi geçerli olmalıdır.");

			// -------------------------------------------------------------------------------------------------------
			// US66 İhraç edilmek istenen kıymet türü aktif değildir.
			// -------------------------------------------------------------------------------------------------------

			Boolean branchCpcty = USUtil.getECLdwhDetail(mbrOid, USUtil.getIsinFromIsinMicOid(isinDetailSP.getAsString("ISIN_MIC_OID")).getAsString("DET_CLASS_CODE"));

			if (!Boolean.TRUE.equals(branchCpcty)) {
				throw new KSPException(ErrorConstants.US66_errorCode, "İhraç edilmek istenen kıymet türü aktif değildir.");
			}

			// -------------------------------------------------------------------------------------------------------
			// US35 ISIN+Şube kodu tutarlı olmalıdır
			// -------------------------------------------------------------------------------------------------------
			USUtil.consistencyControl(isin, orderSP.getAsString(USConstants.US_BRANCH_CODE));

			opEntry.setOpStat(USConstants.ONAY);
			session.update(opEntry);
			session.flush();
			
			ECOperationStateLog eLog = new ECOperationStateLog();
			eLog.setEcOperationEntry(opEntry);
			eLog.setMessage(session.get(Message.class, orderSP.getAsString(MESSAGE_PARAM_MESSAGE_OID)));
			eLog.setOldOpStat(USConstants.GIRIS);
			eLog.setNewOpStat(USConstants.ONAY);
			session.save(eLog);
			session.flush();
			
			// ----------------------------------------------------------------------------------------
			Iterator<ECOperationStateLog> itLog = opEntry.getEcOperationStateLog().iterator();
			String entryUser = "";
			String appUser = "";
			ECOperationStateLog eLog2;
			while (itLog.hasNext()) {
				eLog2 = itLog.next();
				if (eLog2.getNewOpStat().equals(USConstants.GIRIS))
					entryUser = USUtil.getElusUserCodeInfo(eLog2.getMessage().getObjid());
				else if (eLog2.getNewOpStat().equals(USConstants.ONAY))
					appUser = USUtil.getElusUserCodeInfo(eLog2.getMessage().getObjid());
				HibernateUtil.evict(eLog2);
			}
			spOut.put(USConstants.ENTRY_USERCODE, StringUtils.isBlank(entryUser) ? appUser : entryUser);
			spOut.put(USConstants.APP_USERCODE, StringUtils.isBlank(appUser) ? entryUser : appUser);
			// -----------------------------------------------------------------------------------------

			opTransaction.setOpStat(USConstants.ONAY);
			session.update(opTransaction);
			session.flush();

			// ------------------------------------------------------------------------------------------------------
			// Şube kapasite güncelleme
			// ------------------------------------------------------------------------------------------------------
			USUtil.updateBranchStock(ecBranchCapacity,
					opEntry.getIsinMic(),
					opTransaction.getAddDefCodeOid(),
					opEntry.getAmount(),
					USConstants.OP_TYPE_EXPORT);

			ECIsinDetail isinDetail = session.get(ECIsinDetail.class, isinDetailSP.getAsString(KSPParameterConstants.PARAM_KEY_ISINDETAILOID));
			if (USUtil.getIsinNetAmount(isinDetail.getIsinMic().getObjid()).compareTo(opEntry.getAmount()) < 0)
				throw new KSPException(ErrorConstants.US46_errorCode);

			// ECIsinDetail kaydı kilitlenir

			int lockTryCount = Integer.parseInt(CacheUtil.getGeneralParamValue("US22_ISIN_DETAIL_LOCK_TRY_COUNT", "10"));
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).setTimeOut(1000 * lockTryCount).lock(isinDetail);
				session.refresh(isinDetail);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "[ " + isinDetail.getObjid() + " ] ECIsinDetail kaydi başka bir kullanıcı tarafından kullanılmakta.");

				throw new KSPException(ErrorConstants.M080_errorCode, USConstants.USE_ANOTHER_USER_MESSAGE);
			}

			// ------------------------------------------------------------------------------------------------------
			// IHRAC_TRASFER_HAVUZ_GIRIS_TALIMATI oluşturma
			// ------------------------------------------------------------------------------------------------------
			srvOut = USUtil.findInstructionCode(IHRAC_TRASFER_HAVUZ_GIRIS_TALIMATI);
			String ldMbrOid = opEntry.getOpStartMbrIdOid();
			String akMbrOid = USUtil.call_ACCOUNT_GET_MEMBER(akMbrId, "", "").getAsString(USConstants.MBR_OID);
			String startDate = new MKKDateTime(true).toDateString();
			String endDate = new MKKDateTime(true).toDateString();
			String startTime = new MKKDateTime(false).toTimeString();
			String endTime = new MKKDateTime(23, 59, 0, 0).toTimeString();
			String isinMic = opEntry.getIsinMic().getObjid();
			String fromMember = "";
			String toMember = ldMbrOid;

			String toAccount = USUtil.getMbrAccountByClass(ldMbrOid, LISANSLI_DEPO_HAVUZ_HESABI).getAsString("ACC_OID");
			String toSubAcc = USUtil.getSubAccountFromCode(SERBEST);
			String fromAccount = "";
			String fromSubAcc = toSubAcc;
			BigDecimal csdPriority = new BigDecimal(1);
			BigDecimal msgSeq = orderSP.get(USConstants.US_ORDER_INDEX).toBigDecimal();
			String msgId = orderSP.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			BigDecimal talimatOncelikBes = new BigDecimal(TALIMAT_ONCELIK_BES);
			USUtil.createInstruction(
					USUtil.getTalimatID(),
					"1",
			        srvOut.getAsString(USConstants.MKK_INST_CODE_OID),
			        localDateStr,
					opTransaction.getAddDefCodeOid(),
			        ANLIK,
			        localTimeStr,
					opEntry.getAmount(),
					opEntry.getAmount(),
					startDate,
					startTime,
					endDate,
					endTime,
			        HAYIR,
			        talimatOncelikBes,
					fromMember,
					toMember,
					fromAccount,
					toAccount,
					isinMic,
					fromSubAcc,
					toSubAcc,
					csdPriority,
					msgSeq,
					msgId);

			// ------------------------------------------------------------------------------------------------------
			// IHRAC_TRASFER_HAVUZ_CIKIS_TALIMATI oluşturma
			// ------------------------------------------------------------------------------------------------------
			srvOut = USUtil.findInstructionCode(IHRAC_TRASFER_HAVUZ_CIKIS_TALIMATI);
			toMember = akMbrOid;
			fromAccount = USUtil.getMbrAccountByClass(ldMbrOid, LISANSLI_DEPO_HAVUZ_HESABI).getAsString("ACC_OID");
			fromSubAcc = USUtil.getSubAccountFromCode(SERBEST);
			toAccount = USUtil.getAccountOid(akMbrId, accNo);
			fromMember = ldMbrOid;
			srvOut = USUtil.createInstruction(
					USUtil.getTalimatID(),
					"1",
			        srvOut.getAsString(USConstants.MKK_INST_CODE_OID),
			        localDateStr,
					opTransaction.getAddDefCodeOid(),
			        ANLIK,
			        localTimeStr,
					opEntry.getAmount(),
					opEntry.getAmount(),
					startDate,
					startTime,
					endDate,
					endTime,
			        HAYIR,
			        talimatOncelikBes,
					fromMember,
					toMember,
					fromAccount,
					toAccount,
					isinMic,
					fromSubAcc,
					toSubAcc,
					csdPriority,
					msgSeq,
					msgId);

			opEntry.setInstId(srvOut.getAsString(USConstants.MKK_INST_ID));
			opEntry.setInstDate(MKKDateTimeUtil.parseMKKDateFormattedString(srvOut.getAsString(USConstants.MKK_INST_DATE)));
			session.update(opEntry);
			session.flush();

			// Create analyse operation
			ECAnalyseAmountOp eao = new ECAnalyseAmountOp();
			eao.setAmount(opEntry.getAmount());
			eao.setApproveMsgIdOid(orderSP.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			eao.setEntryMsgIdOid(orderSP.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			eao.setIsinMic(opEntry.getIsinMic());
			eao.setMbrIdOid(opEntry.getOpStartMbrIdOid());
			eao.setOpDate(new MKKDateTime().getDateTime());
			eao.setOpStat(USConstants.ONAY);
			eao.setOpType(USConstants.OP_TYPE_EXPORT);

			session.save(eao);

			// Update netStockAmount
			isinDetail.setNetStockAmount(isinDetail.getNetStockAmount().subtract(opEntry.getAmount()));
			session.update(isinDetail);
			session.flush();

			if (isinDetail.getNetStockAmount().compareTo(BigDecimal.ZERO) < 0)
				throw new KSPException(ErrorConstants.US80_errorCode, "Kullanılabilir miktar 0 dan küçük olamaz");

			/**
			 * Online Entegrasyon için elüs ektanım açıklama alanı, elüs referansı olarak iletilmektedir.
			 */
			orderSP.put(KSPParameterConstants.PARAM_KEY_ELUS_REFERENCE,
			        orderSP.getAsString(KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE).equals(USConstants.AYNEN)
			                ? ((SecAdditionalDef) USUtil.getAddDefCodeFromOid(opTransaction.getAddDefCodeOid())).getAddDefDesc()
			                : "");
			spOut.put(KSPParameterConstants.PARAM_KEY_ELUS_REFERENCE, orderSP.getAsString(KSPParameterConstants.PARAM_KEY_ELUS_REFERENCE));
			
			String oiSenderReference = "";
			Iterator<ECOperationStateLog> ecOperationStateLog = opEntry.getEcOperationStateLog().iterator();
			while (ecOperationStateLog.hasNext()) {
				ECOperationStateLog ecOpStateLogForOi = ecOperationStateLog.next();
				if (ecOpStateLogForOi.getNewOpStat()!=null && ecOpStateLogForOi.getNewOpStat().equals(USConstants.GIRIS) 
						&& ecOpStateLogForOi.getOldOpStat()!=null && ecOpStateLogForOi.getOldOpStat().equals(USConstants.GIRIS)
							&& ecOpStateLogForOi.getMessage()!=null) {
						oiSenderReference = ecOpStateLogForOi.getMessage().getSenderReference();						
				}
			}

			orderSP.put(PARAM_KEY_ENTRY_SENDER_REFERENCE, oiSenderReference);

			USUtil.makeNotification(orderSP, orderSP.getAsString(USConstants.US_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			USUtil.makeNotification(orderSP, orderSP.getAsString(USConstants.US_ORDER_INDEX), new KSPException(e).getCode(), e.getMessage(), true);

			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>ELUS_CANCEL_NEW_EXPORT <br>
	 * <b>Amac: </b>Elus İhraç iptal işlemini gerçekleştiren servis. <br>
	 * <b>Spec: </b>US22 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=22481963 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_CANCEL_NEW_EXPORT)
	public SP processOrder_ELUS_CANCEL_NEW_EXPORT(SP orderSP) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {

			USUtil.accessControlAskForPrivilage(orderSP.getAsString(MESSAGE_PARAM_SENDER_USER),
			        orderSP.getAsString(MESSAGE_PARAM_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_PURPOSE),
			        orderSP.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE), "");

			SP mbrSp = USUtil.call_ACCOUNT_GET_MEMBER(orderSP.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE), "", "");

			if (mbrSp.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(MBR_CLASS_EKK)
			        && !mbrSp.getAsString(PARAM_KEY_MBR_STATUS_CODE).equals(MEMBER_STATUS_ACTIVE))
				throw new KSPException(ErrorConstants.US50_errorCode, "İşlem yapmak istediğiniz üyenin statüsü 'Aktif' olmalıdır.");

			// -----------------------------------------------------------------------
			// US36 Kullanıcının şube bazında mesaj fonksiyonunda yetkisi
			// olmalıdır.
			// -----------------------------------------------------------------------
			USUtil.hasUserBranchAuth(orderSP.getAsString(MESSAGE_PARAM_SENDER_USER),
			        orderSP.getAsString(USConstants.US_BRANCH_CODE));

			session = HibernateUtil.getSession();

			ECOperationEntry opEntry = session.get(ECOperationEntry.class, orderSP.getAsString(USConstants.OID));

			// Mevcut kayıt kilitlenir
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(opEntry);
				session.refresh(opEntry);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, USConstants.USE_ANOTHER_USER_MESSAGE);
			}

			// -------------------------------------------------------------------------
			// US25 Kaydın durumu GR olmalıdır
			// -------------------------------------------------------------------------
			if (!StringUtils.equals(USConstants.GIRIS, opEntry.getOpStat()))
				throw new KSPException(ErrorConstants.US25_errorCode, "Kaydın durumu GR olmalıdır!");

			opEntry.setOpStat(USConstants.IPTAL);

			session.update(opEntry);
			session.flush();

			ECOperationStateLog eLog = new ECOperationStateLog();
			eLog.setEcOperationEntry(opEntry);
			eLog.setMessage(session.get(Message.class, orderSP.getAsString(MESSAGE_PARAM_MESSAGE_OID)));
			eLog.setOldOpStat(USConstants.GIRIS);
			eLog.setNewOpStat(USConstants.IPTAL);
			session.save(eLog);
			session.flush();

			ECOpTransaction opTransaction = session.get(ECOpTransaction.class,
					USUtil.getOpTransactionOid(opEntry.getObjid(), USConstants.OP_TYPE_EXPORT)
			                .getAsString(USConstants.LIST, 0, USConstants.US_OBJID));

			opTransaction.setOpStat(USConstants.IPTAL);
			session.update(opTransaction);
			session.flush();
			
			

			USUtil.makeNotification(orderSP, orderSP.getAsString(USConstants.US_ORDER_INDEX), ErrorConstants._0000_errorCode, "", true);
		}
		catch (Exception e) {
			USUtil.makeNotification(orderSP, orderSP.getAsString(USConstants.US_ORDER_INDEX), new KSPException(e).getCode(), new KSPException(e).getMessage(), true);
			ExceptionHandler.throwException(e);
		}
		return spOut;

	}
	
	@MksService(serviceName = MksServiceEnum.ELUS_CREATE_OPERATION_FORM)
	public SP createOperationForm(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			ECOperationForm operationForm = new ECOperationForm();
			operationForm.setFormParameters(HibernateUtil.stringToClob(spIn.getAsString(PARAM_KEY_FORM_XML)));
			operationForm.setEcOpEntryOid(spIn.getAsString(PARAM_KEY_OID));
			session.save(operationForm);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
}