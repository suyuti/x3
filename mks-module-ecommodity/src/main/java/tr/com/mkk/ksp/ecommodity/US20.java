package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPConstants.MBR_CLASS_EKK;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_STATUS_ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ANALIZ_TBL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ELUS_NEW_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HARVERST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_INVESTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS_TAXNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_START_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECAnalysisName;
import tr.com.mkk.ksp.ecommodity.orm.ECAnalysisResult;
import tr.com.mkk.ksp.ecommodity.orm.ECBranch;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchCpcity;
import tr.com.mkk.ksp.ecommodity.orm.ECLdwhDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECOpTransaction;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationReason;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationStateLog;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * ELUS İhraç giriş işleminin gerçekleştirildiği sınıftır.
 * 
 * @author merden
 */
@Component(name = MksComponent.Ecommodity)
public class US20 implements USConstants {
	/**
	 * <b>Servis adi: </b>ELUS_NEW_EXPORT <br>
	 * <b>Amac: </b>Elus İhraç giriş işlemini gerçekleştiren servis. <br>
	 * <b>Spec: </b>US20 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=22481957 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_NEW_EXPORT)
	public SP processOrderElusNewExport(SP orderSP) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {

			USUtil.accessControlAskForPrivilage(orderSP.getAsString(MESSAGE_PARAM_SENDER_USER),
			        orderSP.getAsString(MESSAGE_PARAM_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_PURPOSE),
			        orderSP.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE), "");

			// -----------------------------------------------------------------------
			// US36 Kullanıcının şube bazında mesaj fonksiyonunda yetkisi
			// olmalıdır.
			// -----------------------------------------------------------------------
			USUtil.hasUserBranchAuth(orderSP.getAsString(MESSAGE_PARAM_SENDER_USER),
			        orderSP.getAsString(PARAM_KEY_BRANCH_CODE));

			// -----------------------------------------------------------------------
			// OR44 Üye geçerlilik kontrolleri
			// -----------------------------------------------------------------------
			USUtil.validateMember(orderSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE),
			        orderSP.getAsString(PARAM_KEY_AK_MBR_ID),
			        orderSP.getAsString(MESSAGE_PARAM_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_PURPOSE),
					KSPConstants.MICS_ELUS,
					KSPConstants.SENDER);

			// -----------------------------------------------------------------------
			// OR44 Üye geçerlilik kontrolleri
			// -----------------------------------------------------------------------
			USUtil.validateMember(orderSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE),
			        orderSP.getAsString(PARAM_KEY_OP_START_MBR_ID),
			        orderSP.getAsString(MESSAGE_PARAM_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_PURPOSE),
					KSPConstants.MICS_ELUS,
					KSPConstants.SENDER);

			// -----------------------------------------------------------------------
			// US22 Zorunlu Alan Kontrolu
			// -----------------------------------------------------------------------
			if (!orderSP.existsAndNotBlank(PARAM_KEY_OP_START_MBR_ID)
			        || !orderSP.existsAndNotBlank(PARAM_KEY_BRANCH_CODE)
			        || !orderSP.existsAndNotBlank(PARAM_KEY_AK_MBR_ID)
			        || !orderSP.existsAndNotBlank(PARAM_KEY_ACC_NO)
			        || !orderSP.existsAndNotBlank(PARAM_KEY_MERNIS_TAXNO)
			        || !orderSP.existsAndNotBlank(PARAM_KEY_DEPOSIT_DATE)
			        || !orderSP.existsAndNotBlank(PARAM_KEY_ISIN)
			        || !orderSP.existsAndNotBlank(PARAM_KEY_REASON_OID)
			        || !orderSP.existsAndNotBlank(PARAM_KEY_AMOUNT)) {
				throw new KSPException(ErrorConstants.US22_errorCode, "Zorunlu Alan Kontrolu");
			}

			// -----------------------------------------------------------------------
			// US20 Alıcı üyenin ELÜS saklama yetkisi olmalıdır.
			// -----------------------------------------------------------------------
			USUtil.hasMemberEcommodityCustodyAuth(orderSP.getAsString(PARAM_KEY_AK_MBR_ID),
					KSPConstants.MICS_ELUS);

			// -----------------------------------------------------------------------
			// US37 Şube işlem durumu aktif olmalıdır.
			// -----------------------------------------------------------------------
			USUtil.hasBranchActive(orderSP.getAsString(PARAM_KEY_OP_START_MBR_ID), orderSP.getAsString(PARAM_KEY_BRANCH_CODE));

			// -----------------------------------------------------------------------
			// OR46 Hesap geçerlilik kontrolleri
			// -----------------------------------------------------------------------
			USUtil.validateAccount(orderSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_PURPOSE),
			        orderSP.getAsString(PARAM_KEY_AK_MBR_ID),
			        orderSP.getAsString(PARAM_KEY_ACC_NO),
					KSPConstants.SENDER);
			// -----------------------------------------------------------------------
			// OR40 ISIN geçerlilik kontrolleri
			// -----------------------------------------------------------------------
			USUtil.validateISIN(orderSP.getAsString(PARAM_KEY_ISIN),
					KSPConstants.MICS_ELUS,
			        orderSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_TYPE),
			        orderSP.getAsString(MESSAGE_PARAM_PURPOSE));

			// -------------------------------------------------------------------------
			// US38 Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş
			// olmalıdır.
			// -------------------------------------------------------------------------
			USUtil.hasElusIsinDetail(orderSP.getAsString(PARAM_KEY_ISIN), KSPConstants.MICS_ELUS);

			// -------------------------------------------------------------------------
			// Investor bilgi kontrolü
			// -------------------------------------------------------------------------
			SP invSP = USUtil.getElusInvestorInfo(new SP()
			        .put(PARAM_KEY_MERNIS_TAXNO, orderSP.getAsString(PARAM_KEY_MERNIS_TAXNO))
			        .put(PARAM_KEY_MEMBER_ID, orderSP.getAsString(PARAM_KEY_AK_MBR_ID))
			        .put(PARAM_KEY_ACC_NO, orderSP.getAsString(PARAM_KEY_ACC_NO)));
			if (!(invSP.existsKey(PARAM_KEY_HAS_INVESTOR) && invSP.get(PARAM_KEY_HAS_INVESTOR).toBoolean()))
				throw new KSPException(ErrorConstants.US43_errorCode, "Lütfen Mudi bilgilerinin doğruluğu kontrol edip, tekrar deneyiniz.");

			SP mbrSp = USUtil.call_ACCOUNT_GET_MEMBER(orderSP.getAsString(PARAM_KEY_OP_START_MBR_ID), "", "");

			if (mbrSp.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(MBR_CLASS_EKK)
			        && !mbrSp.getAsString(PARAM_KEY_MBR_STATUS_CODE).equals(MEMBER_STATUS_ACTIVE))
				throw new KSPException(ErrorConstants.US50_errorCode, "İşlem yapmak istediğiniz üyenin statüsü 'Aktif' olmalıdır.");

			// -------------------------------------------------------------------------------------------------------
			// US21 Girilen miktar, tanımlanmış olan minimum değerin altında ve
			// işlem katlarından farklı olmamalıdır.
			// -------------------------------------------------------------------------------------------------------
			USUtil.amountCoefficientValid(orderSP.getAsString(PARAM_KEY_ISIN), KSPConstants.MICS_ELUS, orderSP.get(PARAM_KEY_AMOUNT).toBigDecimal(),
			        OP_TYPE_EXPORT);

			SP isinDetailSP = USUtil.getElusIsinDetail(orderSP.getAsString(PARAM_KEY_ISIN), KSPConstants.MICS_ELUS);
			if (!isinDetailSP.existsAndNotEmpty(PARAM_KEY_ISIN_MIC_OID)) {
				throw new KSPException(ErrorConstants.US001_errorCode, "İşlem yapılmak istenen kıymete ait isin_mics kaydı bulunanmamıştır");
			}

			session = HibernateUtil.getSession();

			ECBranch ecBranch = USUtil.findBranchObj(orderSP.getAsString(PARAM_KEY_OP_START_MBR_ID), orderSP.getAsString(PARAM_KEY_BRANCH_CODE));

			SP spMember;
			spMember = USUtil.call_ACCOUNT_GET_MEMBER(orderSP.getAsString(PARAM_KEY_OP_START_MBR_ID), "", "");
			String mbrOid = spMember.getAsString(PARAM_KEY_MBR_OID);

			ECLdwhDetail ecLdwhDetail = USUtil.getTotalECLdwhDetail(mbrOid);
			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime startDate = new MKKDateTime(ecLdwhDetail.getStartDate());
			MKKDateTime endDate = new MKKDateTime(ecLdwhDetail.getEndDate());
			if (!(MKKDateTimeUtil.isLessThanOrEqualToDate(startDate, today) && (MKKDateTimeUtil.isGreaterThanOrEqualToDate(endDate, today))))
				throw new KSPException(ErrorConstants.US65_errorCode, "Üyenin lisans geçerlilik tarihi geçerli olmalıdır.");

			Boolean branchCpcty = USUtil.getECLdwhDetail(mbrOid, USUtil.getIsinFromIsinMicOid(isinDetailSP.getAsString(PARAM_KEY_ISIN_MIC_OID)).getAsString("DET_CLASS_CODE"));
			if (!Boolean.TRUE.equals(branchCpcty))
				throw new KSPException(ErrorConstants.US66_errorCode, "İhraç edilmek istenen kıymet türü aktif değildir.");

			// Check branch capacity and branch sub capacity (if necessary)
			ECBranchCpcity ecBranchCapacity = USUtil.checkAndGetBranchCapacity(ecBranch.getObjid(), isinDetailSP.getAsString(PARAM_KEY_ISIN_SEC_TYPE_CODE), 
																			   isinDetailSP.getAsString(PARAM_KEY_COMM_TYPE_OID), orderSP.get(PARAM_KEY_AMOUNT).toBigDecimal(), false);

			orderSP.put(PARAM_KEY_SUBE_OID, ecBranchCapacity.getBranchOid());
			
			if (isExistsExpiredIsinTransaction(orderSP.getAsString(PARAM_KEY_ISIN)))
				checkUS215(orderSP.getAsString(PARAM_KEY_AK_MBR_ID), orderSP.getAsString(PARAM_KEY_ACC_NO));

			String refNo = USUtil.generateRefNo(OP_TYPE_EXPORT);
			String addDefCodeOid = USUtil.findAddDefCode(refNo, orderSP.getAsString(PARAM_KEY_CUSTODY_TYPE).equals(AYNEN) ? USUtil.generateRefNo(CCITY_REF) : "",
			        orderSP.getAsString(PARAM_KEY_CUSTODY_TYPE),
			        orderSP.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID), orderSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));

			int lastDepositMonth = new MKKDateTime(isinDetailSP.getAsString(LAST_DEPOSIT_DATE)).getMonth();
			int lastDepositYear = new MKKDateTime(isinDetailSP.getAsString(LAST_DEPOSIT_DATE)).getYear();

			int thisMonth = new MKKDateTime(orderSP.getAsString(PARAM_KEY_DEPOSIT_DATE)).getMonth();
			int thisYear = new MKKDateTime(orderSP.getAsString(PARAM_KEY_DEPOSIT_DATE)).getYear();
			boolean checkDate = true;
			if (thisYear > lastDepositYear || (thisMonth > lastDepositMonth && thisYear == lastDepositYear)) {
				checkDate = false;
			}
			if (!checkDate)
				throw new KSPException(ErrorConstants.US23_errorCode, "Son depolama tarihinden sonra ihraç yapılamaz");
			
			// MKS3-1053
			checkFirstStorageDate(orderSP.getAsString(PARAM_KEY_ISIN), isinDetailSP);

			// -------------------------------------------------------------------------------------------------------
			// US35 ISIN+Şube kodu tutarlı olmalıdır
			// -------------------------------------------------------------------------------------------------------
			USUtil.consistencyControl(orderSP.getAsString(PARAM_KEY_ISIN), orderSP.getAsString(PARAM_KEY_BRANCH_CODE));

			ECOperationEntry opEntry = new ECOperationEntry();

			String mbrIdOid = USUtil.call_ACCOUNT_GET_MEMBER(orderSP.getAsString(PARAM_KEY_OP_START_MBR_ID), "", "").getAsString(PARAM_KEY_MBR_OID);
			String csdAccIdOid = USUtil.getAccountOid(orderSP.getAsString(PARAM_KEY_AK_MBR_ID), orderSP.getAsString(PARAM_KEY_ACC_NO));

			if (USUtil.getIsinNetAmount(isinDetailSP.getAsString(PARAM_KEY_ISIN_MIC_OID)).compareTo(orderSP.get(PARAM_KEY_AMOUNT).toBigDecimal()) < 0)
				throw new KSPException(ErrorConstants.US46_errorCode);

			spOut.put(REFERENCE_NO, refNo);

			opEntry.setEcBranch(ecBranch);
			opEntry.setCsdAccIdOid(csdAccIdOid);
			opEntry.setDepositMernisTaxNo(orderSP.getAsString(PARAM_KEY_MERNIS_TAXNO));

			opEntry.setDepositDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(PARAM_KEY_DEPOSIT_DATE)));
			opEntry.setIsinMic(session.get(IsinsMic.class, isinDetailSP.getAsString(PARAM_KEY_ISIN_MIC_OID)));
			opEntry.setCustodyType(orderSP.getAsString(PARAM_KEY_CUSTODY_TYPE));
			opEntry.setAmount(orderSP.get(PARAM_KEY_AMOUNT).toBigDecimal());
			opEntry.setReference(refNo);
			opEntry.setReason(session.get(ECOperationReason.class, orderSP.getAsString(PARAM_KEY_REASON_OID)));
			opEntry.setOpDate(new MKKDateTime().getDateTime());
			opEntry.setOpStat(GIRIS);
			opEntry.setOpType(OP_TYPE_EXPORT);
			opEntry.setOpStartMbrIdOid(mbrIdOid);
			session.save(opEntry);
			session.flush();


			if (AYNEN.equals(orderSP.getAsString(PARAM_KEY_CUSTODY_TYPE))) {

				String aOid = "";
				String aResult = "";
				SP setEcAnalysisName = new SP();

				for (int i = 0; i < orderSP.getSize(PARAM_KEY_ANALIZ_TBL); i++) {
					aResult = orderSP.getAsStringNotFound(PARAM_KEY_ANALIZ_TBL, i, PURPOSE_A_RESULT).trim();
					if (!StringUtils.isBlank(aResult)) {
						aOid = orderSP.getAsString(PARAM_KEY_ANALIZ_TBL, i, PURPOSE_A_OID);

						setEcAnalysisName.clear();
						setEcAnalysisName.setServiceName(MksServiceEnum.ELUS_SET_EC_ANALYSIS_RESULTS);
						setEcAnalysisName.put("EC_ANALYSIS_NAMES_AOID", aOid);
						setEcAnalysisName.put("ANALYSIS_RESULT", aResult);
						setEcAnalysisName.put("OPERATION_OID", opEntry.getObjid());
						ServiceExecuter.execute(setEcAnalysisName);
					}
				}
			}

			ECOperationStateLog opStateLog = new ECOperationStateLog();
			opStateLog.setEcOperationEntry(opEntry);
			opStateLog.setMessage(session.get(Message.class, orderSP.getAsString(MESSAGE_PARAM_MESSAGE_OID)));
			opStateLog.setNewOpStat(GIRIS);
			opStateLog.setOldOpStat(GIRIS);
			session.save(opStateLog);
			session.flush();

			ECOpTransaction opTransaction = new ECOpTransaction();
			opTransaction.setAddDefCodeOid(addDefCodeOid);
			opTransaction.setAmount(orderSP.get(PARAM_KEY_AMOUNT).toBigDecimal());
			opTransaction.setBranchCapacityOid(ecBranchCapacity.getObjid());
			opTransaction.setEcOperationEntry(opEntry);
			opTransaction.setIsinMicOid(isinDetailSP.getAsString(PARAM_KEY_ISIN_MIC_OID));
			opTransaction.setOpDate(new MKKDateTime().getDateTime());
			opTransaction.setOpStat(GIRIS);
			opTransaction.setOpType(OP_TYPE_EXPORT);
			session.save(opTransaction);
			session.flush();

			spOut.put(PARAM_KEY_ELUS_NEW_OID, opEntry.getObjid());

			String akMbrId = USUtil.call_ACCOUNT_GET_MEMBER("", "", opEntry.getCsdAccIdOid()).getAsString(MBR_ID);

			SP ldMbrSP = USUtil.call_ACCOUNT_GET_MEMBER("", opEntry.getOpStartMbrIdOid(), "");
			SP akMbrSP = USUtil.call_ACCOUNT_GET_MEMBER(akMbrId, "", "");
			String akMbrIdTitle = akMbrSP.getAsString(MBR_TITLE);
			String ldMbrIdTitle = ldMbrSP.getAsString(MBR_TITLE);

			orderSP.put(LD_MBR_ID_TITLE, ldMbrIdTitle);
			orderSP.put(AK_MBR_ID_TITLE, akMbrIdTitle);
			orderSP.put(US_COMM_TYPE, isinDetailSP.getAsString(US_COMM_TYPE));
			orderSP.put(COMM_CLASS, isinDetailSP.getAsString(COMM_CLASS));
			orderSP.put(COMM_GROUP, isinDetailSP.getAsString(COMM_GROUP));
			orderSP.put(COMM_SUBGROUP, isinDetailSP.getAsString(COMM_SUBGROUP));
			orderSP.put(US_REFERENCE, refNo);

			USUtil.makeNotification(orderSP, orderSP.getAsString(US_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			USUtil.makeNotification(orderSP, orderSP.getAsString(US_ORDER_INDEX), new KSPException(e).getCode(), e.getMessage(), true);

			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ELUS_SET_EC_ANALYSIS_RESULTS)
	public static SP setEcAnalysisResults(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String aOid = spIn.getAsString("EC_ANALYSIS_NAMES_AOID");
			String result = spIn.getAsString("ANALYSIS_RESULT");
			String opOid = spIn.getAsString("OPERATION_OID");

			ECAnalysisResult ecAnalysisResult = new ECAnalysisResult();
			ECAnalysisName eCAnalysisName = session.get(ECAnalysisName.class, aOid);
			ECOperationEntry opEntry = session.get(ECOperationEntry.class, opOid);

			ecAnalysisResult.setEcAnalysisName(eCAnalysisName);
			ecAnalysisResult.setAnalysisResult(result);
			ecAnalysisResult.setEcOperationEntry(opEntry);

			session.save(ecAnalysisResult);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private void checkFirstStorageDate(String isinCode, SP isinDetailSP) throws KSPException {
		String logPrefix = "checkFirstStorageDate >> isinCode [ " + isinCode + "] >> ";

		String harvestDate = isinDetailSP.getAsStringNotFound(PARAM_KEY_HARVERST_DATE);
		if (StringUtils.isBlank(harvestDate)) {
			MkkLogger.log(MkkLevel.INFO, logPrefix + "harvestDate is blank.");
			return;
		}

		String secTypeOid     = USUtil.getSecTypeByCode(isinDetailSP.getAsString(PARAM_KEY_ISIN_SEC_TYPE_CODE)).getAsString(PARAM_KEY_SEC_TYPE_OID);
		Date firstStorageDate = USUtil.getFirstStorageDate(secTypeOid, harvestDate);
		if (firstStorageDate == null) {
			MkkLogger.log(MkkLevel.INFO, logPrefix + "firstStorageDate is null.");
			return;
		}

		if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(firstStorageDate), new MKKDateTime(true))) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + "FirstStorageDate [ " + MKKDateTimeUtil.formatAsDateDot(firstStorageDate) + " ] is greater then now !!");
			throw new KSPException(ErrorConstants.US208_errorCode, "Depolama başlangıç tarihi güncel tarihten büyük olduğu için ihraç yapılamaz");
		}
	}

	private static void checkUS215(String mbrId, String mbrAccNo) throws KSPException {
		SP spIn = new SP();
		
		spIn.put(PARAM_KEY_MEMBER_ID, mbrId);
		spIn.put(PARAM_KEY_ACC_NO,    mbrAccNo);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		SP spOut = ServiceExecuter.execute(spIn);

		List<String> elusExcRefList = CacheUtil.getGeneralParamValueAsList(USConstants.GP_ELUS_EXC_REG_INFO);

		for (int i = 0; i < spOut.getSize(PARAM_KEY_LIST); i++) {
			if (!elusExcRefList.contains(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_REG_NO)))
				throw new KSPException(ErrorConstants.US215_errorCode, "İstisna tanımı bulunan ELÜS için ihraç yapılamaz.");
		}
	}
	
	@SuppressWarnings("unchecked")
	private static boolean isExistsExpiredIsinTransaction(String isin) throws DaoException {
		Session session = HibernateUtil.getSession();

		String query = "select ed.isinMic.isin.isin from ECIsinDetail ed where ed.lastDepositDate >= trunc(sysdate) and ed.isLastDepositDateUpdated = 'Y' and ed.isinMic.isin.isin = :isin ";

		Query<Isin> isinList = session.createQuery(query);
		isinList.setParameter(QUERY_PARAM_ISIN, isin);

		return !isinList.list().isEmpty() ? true : false;
	}
}