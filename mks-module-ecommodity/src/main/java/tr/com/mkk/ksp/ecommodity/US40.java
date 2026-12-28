package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FALSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_API;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECOpTransaction;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationDepositDate;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationStateLog;
import tr.com.mkk.ksp.instruction.orm.Instruction;

@Component(name = MksComponent.Ecommodity)
public class US40 implements KSPConstants, USConstants {

	String localDateStr = new MKKDateTime(true).toDateString();
	String localTimeStr = new MKKDateTime(false).toTimeString();
	String localTimeOfStr1 = new MKKDateTime(0, 0, 0, 0).toTimeString();
	String localTimeOfStr2 = new MKKDateTime(23, 59, 0, 0).toTimeString();

	private static final String MKK_INST_DATE = "MKK_INST_DATE";
	private static final String MKK_INST_AMOUNT = "MKK_INST_AMOUNT";
	private static final String MKK_INST_ADD_DEF_CODE_OID = "MKK_INST_ADD_DEF_CODE_OID";
	private static final String MKK_INST_ISINMIC_OID = "MKK_INST_ISINMIC_OID";
	private static final String MKK_INST_FROM_ACC_OID = "MKK_INST_FROM_ACC_OID";
	private static final String MKK_INST_TO_ACC_OID = "MKK_INST_TO_ACC_OID";

	/**
	 * US36 ekranından onaylanan kayıtların işlemleri yapılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_US40_ACCEPT, isLogging = true)
	public SP accept(SP spIn) throws KSPException {
		SP spOut = new SP();
		String purpose = "";
		String messageOid = "";

		try {
			Session session = HibernateUtil.getSession();

			String ldMbrId = spIn.getAsString(PARAM_KEY_LD_MBR_ID);
			String akMbrId = spIn.getAsString(PARAM_KEY_AK_MBR_ID);
			String accNo = spIn.getAsString(PARAM_KEY_ACC_NO);
			String refNo = spIn.getAsString(PARAM_KEY_REF_NO);
			String isin = spIn.getAsString(PARAM_KEY_ISIN);
			String userCode = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String userType = USUtil.getDefinedUser(userCode).getAsString(PARAM_KEY_USER_TYPE);
			String opStat = spIn.getAsString(PARAM_KEY_OP_STAT);
			String branchCode = spIn.getAsString(PARAM_KEY_BRANCH_CODE);
			messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String fromApi = spIn.existsAndNotBlank(PARAM_KEY_FROM_API) ? spIn.getAsString(PARAM_KEY_FROM_API) : PARAM_KEY_FALSE;

		
			if (StringUtils.equals(USConstants.KABUL_GIRIS, opStat)) {
				purpose = PURPOSE_ELUS_US40_ACCEPT_LD;
				spIn.put(PARAM_KEY_ISLEM_TIPI, "O");
			}
			else if (StringUtils.equals(USConstants.ILK_RED, opStat)) {
				purpose = PURPOSE_ELUS_US40_REFUSE_LD;
				spIn.put(PARAM_KEY_ISLEM_TIPI, "R");
			}

			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(refNo, OP_TYPE_CANCEL);

			EntityUtil.lockObjectWithNoWait(opEntry);
			if (!StringUtils.equals(fromApi, PARAM_KEY_TRUE))
				USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, purpose, ldMbrId, null);
			
			SP mbrSp = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "");

			if (mbrSp.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.MBR_CLASS_EKK)
			        && !mbrSp.getAsString(KSPParameterConstants.PARAM_KEY_MBR_STATUS_CODE).equals(KSPConstants.MEMBER_STATUS_ACTIVE))
				throw new KSPException(ErrorConstants.US50_errorCode, "İşlem yapmak istediğiniz üyenin statüsü 'Aktif' olmalıdır.");

			/**
			 * Kullanıcının şube bazında mesaj fonksiyonunda yetkisi olmalıdır. Hata Kodu : US36
			 */
			USUtil.hasUserBranchAuth(userCode, branchCode);
			BigDecimal talimatOncelikBes = new BigDecimal(TALIMAT_ONCELIK_BES);
			if (StringUtils.equals(USConstants.KABUL_GIRIS, opStat)) {

				/**
				 * Kaydın durumu KG olmalıdır. Hata Kodu : US33
				 */
				if (opEntry != null && !StringUtils.equals(USConstants.KABUL_GIRIS, opEntry.getOpStat()))
					throw new KSPException(ErrorConstants.US33_errorCode, "Kaydın durumu KG olmalıdır.");

				/**
				 * Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır. Hata Kodu: US28
				 */
				String ldMbrOid = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "").getAsString(PARAM_KEY_MBR_OID);
				String ldMbrStat = USUtil.call_ACCOUNT_GET_MEMBER("", ldMbrOid, "").getAsString(PARAM_KEY_MBR_STATUS_CODE);
				if (StringUtils.equals(MEMBER_STATUS_CLOSED, ldMbrStat))
					throw new KSPException(ErrorConstants.US28_errorCode, "Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır.");

				// US37 Şube işlem durumu aktif veya ihraç yapamaz olabilir, pasif olamaz !
				USUtil.checkBranchForCancel(ldMbrId, branchCode);

				/**
				 * Aracı kurum geçerlilik kontrolü yapılır. (OR44)
				 */
				USUtil.validateMember(userType, akMbrId, ELUS, PURPOSE_ELUS_US34_FIRST_ACCEPT_AK, MICS_ELUS, SENDER);

				/**
				 * Hesap geçerlilik kontrolü yapılır. (OR46)
				 */
				String accOid = USUtil.validateAccount(userType, ELUS, PURPOSE_ELUS_US34_FIRST_ACCEPT_AK, akMbrId, accNo, SENDER);

				/**
				 * ISIN Geçerlilik kontrolü yapılır. (OR40)
				 */
				String isinMicOid = USUtil.validateISIN(isin, MICS_ELUS, userType, ELUS, PURPOSE_ELUS_US36_ACCEPT_AK);

				SP isinDetailSP = USUtil.getElusIsinDetail(isin, KSPConstants.MICS_ELUS);

				BigDecimal deliveredAmount = opEntry.getDeliveredAmount();
				if (deliveredAmount.compareTo(new BigDecimal(0)) <= 0 || deliveredAmount.compareTo(opEntry.getAmount()) > 0) {
					throw new KSPException(ErrorConstants.US73_errorCode);
				}
				
				if (StringUtils.equals(opEntry.getEcBranch().getBranchOpStat(), USConstants.SUBE_ISLEM_DURUMU_IHRAC_IPTAL))
					throw new KSPException(ErrorConstants.US37_errorCode);

				ECOpTransaction opTransaction = session.get(ECOpTransaction.class,
				        USUtil.getOpTransactionOid(opEntry.getObjid(), USConstants.OP_TYPE_CANCEL).getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_OBJID));

				/**
				 * İptal adeti, üye+hesap+ISIN+aynen/mislen+Serbest alt hesaptaki bakiyeden küçük eşit olmalıdır. Hata Kodu : B065
				 */
				BigDecimal balance = USUtil.getBalanceByIsinAndCustodyType(accOid, isinMicOid, opEntry.getCustodyType(),
				        KSPConstants.ELUS_BLOKE_ALT_HESABI, opEntry.getEcBranch().getBranchCode(), isinDetailSP.getAsString(PARAM_KEY_COMM_TYPE_OID),
				        USUtil.getAddDefCodeFromOid(opTransaction.getAddDefCodeOid()).getAddDefCode());

				BigDecimal cancelAmount = opEntry.getAmount();
				if (cancelAmount.compareTo(balance) > 0)
					throw new KSPException(ErrorConstants.B065_errorCode, "Bakiye Yetersiz!");

				String havuzHesabOid = USUtil.getMbrAccountByClass(ldMbrOid, LISANSLI_DEPO_HAVUZ_HESABI).getAsString(PARAM_KEY_ACC_OID);
				String talimatIdForUSIPG = USUtil.getTalimatID();
				String talimatIdForUSIPC = USUtil.getTalimatID();
				String talimatIdForUSBLC = USUtil.getTalimatID();

				SP instListSP = USUtil.findInstructionById(Long.parseLong(opEntry.getInstId()), MKKDateTimeUtil.formatAsMKKDate(opEntry.getInstDate()));

				int msgSeqNo = 0;
				SP instructionSP;
				String usipgInstOid;
				String usipcInstOid = "";
				SP updateBranchStock = new SP();

				for (int i = 0; i < instListSP.getSize(INST_TABLE); i++) {
					Instruction inst = session.get(Instruction.class, instListSP.getAsString(INST_TABLE, i, INST_OID));
					msgSeqNo = i + 1;
					
					instructionSP = createInstructionSPWithDontAddElusBalanceLog(
					        talimatIdForUSIPG,
					        USUtil.findInstructionCode(ELUS_IPTAL_HAVUZ_GIRIS_TALIMATI).getAsString(MKK_INST_CODE_OID),
					        localDateStr,
					        inst.getAddDefCodeOid(),
					        localTimeStr,
					        opEntry.getDeliveredAmount(),
					        opEntry.getDeliveredAmount(),
					        localDateStr,
					        localTimeOfStr1,
					        localDateStr,
					        localTimeOfStr2,
					        KSPConstants.HAYIR,
					        talimatOncelikBes,
					        inst.getMemberByFromMbrIdOid(),
					        ldMbrOid,
					        inst.getAccountByFromCsdAccIdOid(),
					        havuzHesabOid,
					        inst.getIsinsMicOid(),
					        USUtil.getSubAccountFromCode(KSPConstants.ELUS_BLOKE_ALT_HESABI),
					        USUtil.getSubAccountFromCode(KSPConstants.SERBEST),
					        msgSeqNo,
					        messageOid);

					// Execute instrunction for USIPG
					usipgInstOid = executeInstructionWithDGS(instructionSP, null);

					instructionSP = createInstructionSPWithDontAddElusBalanceLog(
					        talimatIdForUSIPC,
					        USUtil.findInstructionCode(KSPConstants.ELUS_IPTAL_HAVUZ_CIKIS_TALIMATI).getAsString(MKK_INST_CODE_OID),
					        localDateStr,
					        inst.getAddDefCodeOid(),
					        localTimeStr,
					        opEntry.getDeliveredAmount(),
					        opEntry.getDeliveredAmount(),
					        localDateStr,
					        localTimeOfStr1,
					        localDateStr,
					        localTimeOfStr2,
					        KSPConstants.HAYIR,
					        talimatOncelikBes,
					        ldMbrOid,
					        "",
					        havuzHesabOid,
					        "",
					        inst.getIsinsMicOid(),
					        USUtil.getSubAccountFromCode(KSPConstants.SERBEST),
					        USUtil.getSubAccountFromCode(KSPConstants.SERBEST),
					        msgSeqNo,
					        messageOid);

					// Execute createInstrunction for USIPC
					usipcInstOid = executeInstructionWithDGS(instructionSP, usipgInstOid);
					
					if (opEntry.getAmount().compareTo(opEntry.getDeliveredAmount()) != 0) {
						BigDecimal amount = opEntry.getAmount().subtract(opEntry.getDeliveredAmount());
						instructionSP = createInstructionSPWithDontAddElusBalanceLog(
						        talimatIdForUSBLC,
						        USUtil.findInstructionCode(KSPConstants.ELUS_BLOKAJ_COZME_TALIMATI).getAsString(MKK_INST_CODE_OID),
						        localDateStr,
						        inst.getAddDefCodeOid(),
						        localTimeStr,
						        amount,
						        amount,
						        localDateStr,
						        localTimeOfStr1,
						        localDateStr,
						        localTimeOfStr2,
						        KSPConstants.HAYIR,
						        talimatOncelikBes,
						        inst.getMemberByToMbrIdOid(),
						        inst.getMemberByFromMbrIdOid(),
						        inst.getAccountByToCsdAccIdOid(),
						        inst.getAccountByFromCsdAccIdOid(),
						        inst.getIsinsMicOid(),
						        USUtil.getSubAccountFromCode(KSPConstants.ELUS_BLOKE_ALT_HESABI),
						        USUtil.getSubAccountFromCode(KSPConstants.SERBEST),
						        msgSeqNo,
						        messageOid);

						// Execute createInstrunction for USBLC
						executeInstructionWithDGS(instructionSP, null);
					}

					// ------------------------------------------------------------------------------------------------------
					// Şube kapasite güncelleme
					// ------------------------------------------------------------------------------------------------------
					updateBranchStock.clear();
					updateBranchStock.setServiceName(MksServiceEnum.ELUS_UPDATE_BRANCH_STOCK);
					updateBranchStock.put(US_BRANCH_CODE, branchCode);
					updateBranchStock.put(LD_MBR_ID, ldMbrId);
					updateBranchStock.put(EC_OPERATION_ENTRIES_OBJID, opEntry.getObjid());
					updateBranchStock.put(ADD_DEF_CODE_OID, inst.getAddDefCodeOid());
					ServiceExecuter.execute(updateBranchStock);
				}

				// Update subStockAmount if necessary
				USUtil.checkSubCapacityAndUpdateForCancel(opEntry, deliveredAmount);
				USUtil.updateEcTransactions(opEntry.getObjid(), USConstants.OP_TYPE_CANCEL, USConstants.ONAY, deliveredAmount, true);
				USUtil.createOpStateLog(opEntry, messageOid, USConstants.KABUL_GIRIS, USConstants.KABUL_ONAY);
				opEntry.setOpStat(USConstants.KABUL_ONAY);
				opEntry.setInstId("");
				opEntry.setInstDate(new MKKDateTime().getDateTime());
				opEntry = (ECOperationEntry) session.merge(opEntry);
				session.update(opEntry);
				session.flush();

				/**
				 * Form için gereki bilgiler hazırlanıyor.
				 */
				SP ldMbrSP = USUtil.call_ACCOUNT_GET_MEMBER("", opEntry.getEcBranch().getMbrIdOid(), "");
				SP akMbrSP = USUtil.call_ACCOUNT_GET_MEMBER(akMbrId, "", "");
				String akMbrIdTitle = akMbrSP.getAsString(MBR_TITLE);
				String ldMbrIdTitle = ldMbrSP.getAsString(MBR_TITLE);

				spIn.put(LD_MBR_ID_TITLE, ldMbrIdTitle);
				spIn.put(AK_MBR_ID_TITLE, akMbrIdTitle);

				SP invSP = USUtil.getElusInvestorInfo(new SP().put(MERNIS_TAXNO, opEntry.getDepositMernisTaxNo())
				        .put(MEMBER_ID, akMbrId)
				        .put(PARAM_KEY_ACC_NO, accNo));

				spOut.put(OID, opEntry.getObjid());
				spOut.put(LD_MBR_ID_TITLE, ldMbrId + " - " + ldMbrIdTitle);
				spOut.put(AK_MBR_ID_TITLE, akMbrId + " - " + akMbrIdTitle);
				spOut.put(PARAM_KEY_ACC_NO, accNo);
				spOut.put(ISIN_DEF, isin + " - " + opEntry.getIsinMic().getIsin().getIsinDesc());
				spOut.put(MERNIS_TAXNO, opEntry.getDepositMernisTaxNo());
				spOut.put(NAME_TITLE, invSP.existsKey(AD_SOYAD_UNVAN) ? invSP.getAsString(AD_SOYAD_UNVAN) : "");
				spOut.put(KSPParameterConstants.PARAM_KEY_ADDRESS, invSP.existsKey(KSPParameterConstants.PARAM_KEY_ADDRESS) ? invSP.getAsString(KSPParameterConstants.PARAM_KEY_ADDRESS) : "");
				spOut.put(TEL, invSP.existsKey(TEL) ? invSP.getAsString(TEL) : "");
				spOut.put(KSPParameterConstants.PARAM_KEY_EMAIL, invSP.existsKey(KSPParameterConstants.PARAM_KEY_EMAIL) ? invSP.getAsString(KSPParameterConstants.PARAM_KEY_EMAIL) : "");
				spOut.put(COMM_TYPE_GROUP, isinDetailSP.getAsString(COMM_TYPE) + " - " + isinDetailSP.getAsString(US_COMM_GROUP));
				spOut.put(COMM_SUBGROUP_CLASS, isinDetailSP.getAsString(COMM_SUBGROUP) + " - " + isinDetailSP.getAsString(COMM_CLASS));
				spOut.put(LAST_DEPOSIT_DATE, new MKKDateTime(isinDetailSP.getAsString(LAST_DEPOSIT_DATE)).toDateString("/").substring(3));
				spOut.put(CUSTODY_TYPE, opEntry.getCustodyType());
				spOut.put(BRANCH_CODE_NAME, opEntry.getEcBranch().getBranchCode() + " - " + opEntry.getEcBranch().getBranchName());
				spOut.put(BRANCH_ADDRESS, opEntry.getEcBranch().getBranchAddress());
				spOut.put(KSPParameterConstants.PARAM_KEY_AMOUNT, opEntry.getAmount());
				spOut.put(KSPParameterConstants.PARAM_KEY_COMM_UNIT, isinDetailSP.getAsString(KSPParameterConstants.PARAM_KEY_COMM_UNIT));

				Iterator<?> itLog = opEntry.getEcOperationStateLog().iterator();
				String entryUser = "";
				String entryDate = "";
				String appUser = USUtil.getElusUserCodeInfo(messageOid);
				String acceptDate = new MKKDateTime().toDateString();
				while (itLog.hasNext()) {
					ECOperationStateLog eLog = (ECOperationStateLog) itLog.next();
					if (eLog.getNewOpStat().equals(USConstants.KABUL_GIRIS)) {
						entryUser = USUtil.getElusUserCodeInfo(eLog.getMessage().getObjid());
						entryDate = eLog.getMessage().getReceivedDate();
					}
					HibernateUtil.evict(eLog);
				}
				
				spOut.put(ENTRY_USERCODE, StringUtils.isBlank(entryUser) ? appUser : entryUser);
				spOut.put(APP_USERCODE, StringUtils.isBlank(appUser) ? entryUser : appUser);
				spOut.put(OP_DATE, entryDate);
				spOut.put(ACCEPT_DATE, acceptDate);
				spIn.put(KSPParameterConstants.PARAM_KEY_AMOUNT, opEntry.getAmount());

				// Get DGS by USIPC InstOid
				SP depoGunSayisi = getDepoGunSayisi(opEntry.getIsinMic().getObjid(), opEntry.getCsdAccIdOid(), refNo, opEntry.getDeliveredAmount(), usipcInstOid);

				StringBuilder miktar = new StringBuilder("");
				StringBuilder gunSayisi = new StringBuilder("");
				SP serviceECOperationDepositDate = new SP();
				for (int i = 0; i < depoGunSayisi.getSize(KSPParameterConstants.PARAM_KEY_TABLE); i++) {
					miktar.append(depoGunSayisi.get(KSPParameterConstants.PARAM_KEY_TABLE, i, KSPParameterConstants.PARAM_KEY_AMOUNT).toString() + "("
					        + isinDetailSP.getAsString(KSPParameterConstants.PARAM_KEY_COMM_UNIT) + ")\n");
					gunSayisi.append(depoGunSayisi.get(KSPParameterConstants.PARAM_KEY_TABLE, i, GUN).toString() + "\n");

					serviceECOperationDepositDate.clear();
					serviceECOperationDepositDate.setServiceName(MksServiceEnum.US40_ELUS_PROCESS_EC_OP_DEPOSIT_DAY);

					serviceECOperationDepositDate.put(USConstants.OBJID, opTransaction.getEcOperationEntry().getObjid());
					serviceECOperationDepositDate.put(USConstants.AMOUNT, depoGunSayisi.get(KSPParameterConstants.PARAM_KEY_TABLE, i, KSPParameterConstants.PARAM_KEY_AMOUNT).toString());
					serviceECOperationDepositDate.put(USConstants.DAY_COUNT, depoGunSayisi.get(KSPParameterConstants.PARAM_KEY_TABLE, i, "GUN").toString());

					ServiceExecuter.execute(serviceECOperationDepositDate);

					spIn.put(STOCK_TABLE, i, MIKTAR, depoGunSayisi.getAsString(KSPParameterConstants.PARAM_KEY_TABLE, i, KSPParameterConstants.PARAM_KEY_AMOUNT));
					spIn.put(STOCK_TABLE, i, DEPO_GUN_SAYISI, depoGunSayisi.getAsString(KSPParameterConstants.PARAM_KEY_TABLE, i, "GUN"));
					spOut.put(STOCK_TABLE, i, MIKTAR, depoGunSayisi.getAsString(KSPParameterConstants.PARAM_KEY_TABLE, i, KSPParameterConstants.PARAM_KEY_AMOUNT));
					spOut.put(STOCK_TABLE, i, DEPO_GUN_SAYISI, depoGunSayisi.getAsString(KSPParameterConstants.PARAM_KEY_TABLE, i, "GUN"));
				}

				session.flush();
				spOut.put(MIKTAR, miktar.toString());
				spOut.put(GUN, gunSayisi.toString());
			}
			else if (StringUtils.equals(USConstants.ILK_RED, opStat)) {
				/**
				 * Kaydın durumu IR olmalıdır. Hata Kodu : US34
				 */
				if (opEntry != null && !StringUtils.equals(USConstants.ILK_RED, opEntry.getOpStat()))
					throw new KSPException(ErrorConstants.US34_errorCode, "Kaydın durumu IR olmalıdır.");
				
				SP instListSP = null;
				if (opEntry != null)
					instListSP = USUtil.findInstructionById(Long.parseLong(opEntry.getInstId()),
							MKKDateTimeUtil.formatAsMKKDate(opEntry.getInstDate()));
				String talimatId = USUtil.getTalimatID();
				if (instListSP != null) {
					for (int i = 0; i < instListSP.getSize(INST_TABLE); i++) {
						Instruction inst = session.get(Instruction.class, instListSP.getAsString(INST_TABLE, i, INST_OID));
						USUtil.createInstruction(
								talimatId,
								Integer.toString(i + 1),
						        USUtil.findInstructionCode(KSPConstants.ELUS_BLOKAJ_COZME_TALIMATI).getAsString(MKK_INST_CODE_OID),
						        localDateStr,
								inst.getAddDefCodeOid(),
								KSPConstants.ANLIK,
						        localTimeStr,
								inst.getAmount(),
								inst.getAmount(),
						        localDateStr,
						        localTimeOfStr1,
						        localDateStr,
						        localTimeOfStr2,
								KSPConstants.HAYIR,
						        talimatOncelikBes,
								inst.getMemberByToMbrIdOid(),
								inst.getMemberByFromMbrIdOid(),
								inst.getAccountByToCsdAccIdOid(),
								inst.getAccountByFromCsdAccIdOid(),
								inst.getIsinsMicOid(),
								USUtil.getSubAccountFromCode(KSPConstants.ELUS_BLOKE_ALT_HESABI),
								USUtil.getSubAccountFromCode(KSPConstants.SERBEST),
						        BigDecimal.ONE,
						        BigDecimal.valueOf(i + 1),
						        messageOid);
					}
				}

				if (opEntry != null) {
					USUtil.updateEcTransactions(opEntry.getObjid(), USConstants.OP_TYPE_CANCEL, USConstants.IPTAL, opEntry.getDeliveredAmount(), false);
					USUtil.createOpStateLog(opEntry, messageOid, USConstants.ILK_RED, USConstants.RED_ONAY_LD);
					opEntry.setOpStat(USConstants.RED_ONAY_LD);
					opEntry = (ECOperationEntry) session.merge(opEntry);
					session.update(opEntry);
					session.flush();

					// For notification
					spIn.put(AK_MBR_TITLE, new MemberModel().findByMbrId(akMbrId).getTitle());
					spIn.put(LD_MBR_TITLE, new MemberModel().findByMbrId(ldMbrId).getTitle());
				}
			}
			spIn.put(REFERANS_NO, refNo);

			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.US40_ELUS_PROCESS_EC_OP_DEPOSIT_DAY)
	public SP createEcExchangeContractsDepository(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String objId = spIn.getAsStringNotFound(USConstants.OBJID);
			String amount = spIn.getAsStringNotFound(USConstants.AMOUNT);
			String dayCount = spIn.getAsStringNotFound(USConstants.DAY_COUNT);

			ECOperationDepositDate edd = new ECOperationDepositDate();

			edd.setEcOpEntryOid(objId);
			edd.setAmount(new BigDecimal(amount));
			edd.setDayCount(new BigDecimal(dayCount));
			session.save(edd);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	
	/**
	 * US36 ekranından iptal edilen kayıtların işlemleri yapılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_US40_CANCEL)
	public SP cancel(SP spIn) throws KSPException {
		
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String ldMbrId = spIn.getAsString(PARAM_KEY_LD_MBR_ID);
			String refNo = spIn.getAsString(PARAM_KEY_REF_NO);
			String userCode = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String opStat = spIn.getAsString(PARAM_KEY_OP_STAT);
			String branchCode = spIn.getAsString(PARAM_KEY_BRANCH_CODE);

			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(refNo, OP_TYPE_CANCEL);

			EntityUtil.lockObjectWithNoWait(opEntry);

			USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_US40_CANCEL_LD, ldMbrId, null);

			SP mbrSp = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "");

			if (mbrSp.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.MBR_CLASS_EKK)
			        && !mbrSp.getAsString(PARAM_KEY_MBR_STATUS_CODE).equals(KSPConstants.MEMBER_STATUS_ACTIVE))
				throw new KSPException(ErrorConstants.US50_errorCode, "İşlem yapmak istediğiniz üyenin statüsü 'Aktif' olmalıdır.");
			
			/**
			 * Kullanıcının şube bazında mesaj fonksiyonunda yetkisi olmalıdır. Hata Kodu : US36
			 */
			USUtil.hasUserBranchAuth(userCode, branchCode);

			if (StringUtils.equals(USConstants.KABUL_GIRIS, opStat)) {
				
				if (opEntry != null && !StringUtils.equals(USConstants.KABUL_GIRIS, opEntry.getOpStat()))
					throw new KSPException(ErrorConstants.US33_errorCode, "Kaydın durumu KG olmalıdır.");
				
				if (opEntry != null) {
					opEntry.setOpStat(USConstants.ONAY);
					opEntry.setDeliveredAmount(null);
				}
				session.update(opEntry);
				USUtil.createOpStateLog(opEntry, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), USConstants.KABUL_GIRIS, USConstants.ONAY);
			}
			else if (StringUtils.equals(USConstants.ILK_RED, opStat)) {
				
				if (opEntry != null && !StringUtils.equals(USConstants.ILK_RED, opEntry.getOpStat()))
					throw new KSPException(ErrorConstants.US34_errorCode, "Kaydın durumu IR olmalıdır.");
				if (opEntry != null)
					opEntry.setOpStat(USConstants.ONAY);
				session.update(opEntry);
				USUtil.createOpStateLog(opEntry, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), USConstants.ILK_RED, USConstants.ONAY);
			}

			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	public static SP getDepoGunSayisi(String isinMicOid, String accOid, String refNo, BigDecimal amount, String instOid) throws CSException {
		SP spOut = new SP();
		try {
			SP transSP = USUtil.getOpTransactionOid(USUtil.getOperationEntryByRefNo(refNo, USConstants.OP_TYPE_CANCEL).getObjid(), USConstants.OP_TYPE_CANCEL);
			if (transSP.isEmpty())
				return spOut;

			Session session = HibernateUtil.getSession();
			ECOpTransaction opTrans = session.get(ECOpTransaction.class, transSP.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_OBJID));

			SP spDepo = USUtil.getDepositDayCountByTransactions(amount, accOid, isinMicOid, opTrans.getAddDefCodeOid(), KSPConstants.ELUS_BLOKE_ALT_HESABI, Arrays.asList(instOid));
			for (int i = 0; i < spDepo.getSize(KSPParameterConstants.PARAM_KEY_TABLE); i++) {
				spOut.put(KSPParameterConstants.PARAM_KEY_TABLE, i, GUN, spDepo.get(KSPParameterConstants.PARAM_KEY_TABLE, i, "GUN").toString());
				spOut.put(KSPParameterConstants.PARAM_KEY_TABLE, i, KSPParameterConstants.PARAM_KEY_AMOUNT,
				        spDepo.get(KSPParameterConstants.PARAM_KEY_TABLE, i, KSPParameterConstants.PARAM_KEY_AMOUNT).toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return spOut;
	}

	private static SP createInstructionSPWithDontAddElusBalanceLog(String instId,
			String instCodeOid,
	        String instDate,
	        String secAddDefOid,
	        String instTime,
	        BigDecimal amount,
	        BigDecimal remainder,
	        String startDate,
	        String startTime,
	        String endDate,
	        String endTime,
	        String pieced,
	        BigDecimal priority,
	        String fromMemberOid,
	        String toMemberOid,
	        String fromAccountOid,
	        String toAccountOid,
	        String isinMicOid,
	        String fromSubAccOid,
	        String toSubAccOid,
	        int msgSeqNo,
	        String msgIdOid) throws KSPException {
		SP instSP = new SP();
		instSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		instSP.put(MKK_INST_ID				, instId);
		instSP.put(MKK_INST_SEQ_NO			, msgSeqNo);
		instSP.put(MKK_INST_DATE			, instDate);
		instSP.put(MKK_INST_TIME			, instTime);
		instSP.put(MKK_INST_STATUS			, KSPConstants.ANLIK);
		instSP.put(MKK_INST_AMOUNT			, amount);
		instSP.put(MKK_INST_REMAINDER		, remainder);
		instSP.put(MKK_INST_PIECED			, pieced);
		instSP.put(MKK_INST_PRIORITY		, priority);
		instSP.put(MKK_INST_CODE_OID		, instCodeOid);
		instSP.put(MKK_INST_START_DATE		, startDate);
		instSP.put(MKK_INST_END_DATE		, endDate);
		instSP.put(MKK_INST_START_TIME		, startTime);
		instSP.put(MKK_INST_END_TIME		, endTime);
		instSP.put(MKK_INST_ADD_DEF_CODE_OID, secAddDefOid);
		instSP.put(MKK_INST_ISINMIC_OID		, isinMicOid);
		instSP.put(MKK_INST_FROM_MEMBER_OID	, fromMemberOid);
		instSP.put(MKK_INST_TO_MEMBER_OID	, toMemberOid);
		instSP.put(MKK_INST_FROM_ACC_OID	, fromAccountOid);
		instSP.put(MKK_INST_TO_ACC_OID		, toAccountOid);
		instSP.put(MKK_INST_FROM_SUB_OID	, fromSubAccOid);
		instSP.put(MKK_INST_TO_SUB_OID		, toSubAccOid);
		instSP.put(MKK_INST_CSD_PRIORITY	, BigDecimal.ONE);
		instSP.put(MKK_INST_MSG_SEQ_NO		, msgSeqNo);
		instSP.put(MKK_INST_MSG_ID_OID		, msgIdOid);
		instSP.put(MKK_INST_DONT_ADD_ELUS_BALANCE_LOG, true);

		return instSP;
	}
	
	private static String executeInstructionWithDGS(SP instructionSP, String relationalInstOid) throws KSPException {
		// Execute instruction
		String instOid = ServiceExecuter.execute(instructionSP).getAsString(MKK_INST_OID);

		// Update elus balance entry record for relation
		if (relationalInstOid != null) {
			SP instUpdateSP = new SP();
			instUpdateSP.setServiceName(MksServiceEnum.INSTRUCTION_UPDATE_ENTRY_WH_NEW_INST_OID);
			instUpdateSP.put(PARAM_KEY_INST_OID    , relationalInstOid);
			instUpdateSP.put(PARAM_KEY_NEW_INST_OID, instOid);
			ServiceExecuter.execute(instUpdateSP);
		}

		// Manually adding Elus Isin Balance record after setting instOid
		instructionSP.put(PARAM_KEY_MKK_INST_OID, instOid);
		instructionSP.setServiceName(MksServiceEnum.INST_ADD_ELUS_ISIN_BALANCE_BY_INSTRUCTION);
		ServiceExecuter.execute(instructionSP);

		return instOid;
	}
	
	@MksService(serviceName = MksServiceEnum.ELUS_UPDATE_BRANCH_STOCK)
	public static SP updateBranchStock(SP spIn) throws KSPException {
		try {

			Session session = HibernateUtil.getSession();

			String branchCode = spIn.getAsString(US_BRANCH_CODE);
			String ldMbrId = spIn.getAsString(LD_MBR_ID);
			String opEntryObjid = spIn.getAsString(EC_OPERATION_ENTRIES_OBJID);
			String addDefCodeOid = spIn.getAsString(ADD_DEF_CODE_OID);

			ECOperationEntry opEntry = session.get(ECOperationEntry.class, opEntryObjid);

			USUtil.updateBranchStock(USUtil.getEcBranchCapacity(
			        USUtil.getBranchOid(branchCode, USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "").getAsString(PARAM_KEY_MBR_OID)).getAsString(BRANCH_OID),
			        opEntry.getIsinMic().getIsin().getDetClassCode()),
			        opEntry.getIsinMic(),
			        addDefCodeOid,
			        opEntry.getDeliveredAmount(),
			        USConstants.OP_TYPE_CANCEL);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

}