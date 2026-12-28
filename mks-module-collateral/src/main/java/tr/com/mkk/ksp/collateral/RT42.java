package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.GIRIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.IPTAL;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY;
import static tr.com.mkk.ksp.common.intface.KSPConstants.DEFAULT_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPConstants.DEFAULT_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DONT_ADD_ELUS_BALANCE_LOG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_PL_SALES_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQUENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.collateral.orm.PlSalesEntry;
import tr.com.mkk.ksp.collateral.orm.PlSalesTransaction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
/**
 * RT Satış Onay/İptal İşlemleri İçin Yazılmış Bir Sınıftır.
 * 
 * @author memek
 * @ex-author vdogan
 * @ex-author gerdogdu
 */
@Component(name = MksComponent.Collateral)
public final class RT42 implements ErrorConstants {
	
	private static final String PURPOSE = CollateralConstants.RT42_PURPOSE_APPROVE;

	/**
	 * Kayıt Edilmiş Satış Emirlerini Onaylamak İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_SELL_PL_APPROVE)
	public SP processOrderSellPlApprove(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String relatedMsgId    = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String sender          = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember    = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String plSalesEntryOid = inSp.getAsStringNotFound(PARAM_KEY_MKK_PL_SALES_ENTRY_OID);

			String userType = CollateralUtil.getUserType(sender);
			
			CollateralUtil.checkHasPrivilage(sender, senderMember, PURPOSE);

			String refMessageOid = CollateralUtil.getMessageOid(relatedMsgId);
			if (StringUtils.isEmpty(refMessageOid))
				throw new KSPException(MF31_errorCode, "Onaylanacak Referans Numarası Sistemde Bulunamadı!.");

			List<PlSalesEntry> plSalesEntryList = null;
			if (StringUtils.isNotBlank(plSalesEntryOid)) {
				plSalesEntryList = new ArrayList<>();
				plSalesEntryList.add(session.get(PlSalesEntry.class, plSalesEntryOid));
			}
			else
				plSalesEntryList =  CollateralUtil.findPlSalesEntryByMsgId(refMessageOid);

			String talimatId = HibernateUtil.sequenceGenerator(KSPConstants.SEQ_INSTRUCTION_ID);
			
			// Get Message Related PlSalesEntry'ies
			int seqNo = 0;
			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.MKK_RT_SELL_PL_RT42_INNER_PROCESS);
			for (PlSalesEntry plSalesEntry : plSalesEntryList) {
				executeSP.put(PARAM_KEY_OBJID      , plSalesEntry.getObjid());
				executeSP.put(PARAM_KEY_INST_ID    , talimatId);
				executeSP.put(PARAM_KEY_USER_TYPE  , userType);
				executeSP.put(PARAM_KEY_SEQUENCE_NO, String.valueOf(seqNo));
				ServiceExecuter.execute(executeSP);
				seqNo++;
			}

			SP tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(PARAM_KEY_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(PARAM_KEY_MESSAGE_ID, inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
			tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));

			CollateralUtil.makeCollateralNotificationInTx(tempSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_SELL_PL_RT42_INNER_PROCESS)
	public SP innerProcess(SP spin) throws KSPException {
		try {
			String userType  = spin.getAsString(PARAM_KEY_USER_TYPE);

			Session session = HibernateUtil.getSession();

			PlSalesEntry plSalesEntry = session.get(PlSalesEntry.class, spin.getAsString(PARAM_KEY_OBJID));
			
			// ELUS icin zorunlu ve tekil olmali!
			String isinCode = CollateralUtil.getIsinFromIsinMicOid(plSalesEntry.getIsinMicOid());
			CollateralUtil.checkContractNo(plSalesEntry, true);

			CollateralUtil.lockObjectWithNoWait(plSalesEntry);

			String custMemberOid    = plSalesEntry.getMember();
			String fromMemberOid    = plSalesEntry.getPlSdrMbrIdOid();
			String isinMicOid       = plSalesEntry.getIsinMicOid();
			String additionalDefOid = plSalesEntry.getAddDefCodeOid();

			// Portfoy Account Information
			String portfoyAccountOid    = plSalesEntry.getAccountByRcvAccIdOid();
			String portfoySubAccountOid = plSalesEntry.getRcvSubaccNoOid();

			// Saklmamacı Hesap Info
			String custAccountOid    = plSalesEntry.getAccountBySdrAccIdOid();
			String custSubAccountOid = plSalesEntry.getSdrSubaccNoOid();

			// Portfoy Hesabı Kontrolleri
			CollateralUtil.validateAccount(userType, PURPOSE, KSPConstants.RECEIVER, portfoyAccountOid);

			// Saklamacı Üye Kontrol İşlemleri
			CollateralUtil.validateMemberByOid(userType, PURPOSE, KSPConstants.SENDER, custMemberOid);

			// Saklama Hesabı Kontrolleri
			CollateralUtil.validateAccount(userType, PURPOSE, KSPConstants.SENDER, custAccountOid);

			// Isin, Mic Validation
			CollateralUtil.validateIsinMic(PURPOSE, isinMicOid, userType);
			
			// Ek Tanm Kontrolu
			CollateralUtil.validateAddDefCodeByOid(PURPOSE, additionalDefOid, custMemberOid, userType, KSPConstants.RECEIVER);

			// Balance Control
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			tempSp.put(PARAM_KEY_ACCOUNT_OID, custAccountOid);
			tempSp.put(PARAM_KEY_SUBACCOUNT_OID, custSubAccountOid);
			tempSp.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			tempSp.put(PARAM_KEY_ADD_DEF_CODE_OID, additionalDefOid);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.get(PARAM_KEY_BALANCE_COUNT).toInteger() != 0) {
				if (new BigDecimal(tempSp.get(PARAM_KEY_BALANCE).toString()).compareTo(plSalesEntry.getAmount()) < 0)
					throw new KSPException(B020_errorCode, "R/T Hesabında Satılan Adetten Büyük Eşit Miktarda Bakiye Olmalıdır");
			}
			else
				throw new KSPException(B020_errorCode, "R/T Hesabında Satılan Adetten Büyük Eşit Miktarda Bakiye Olmalıdır");

			// Gönderilen Emirin Durumu Giriş Olmalıdır
			if (!plSalesEntry.getOpStat().equals("GR"))
				throw new KSPException(M007_errorCode, "Gönderilen Emirin Durumu Giriş Olmalıdır");

			// Valör Tarihi Güncel Tarihten Büyük veya Eşit Olmalıdır
			String valorDate = plSalesEntry.getValorDate();
			if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valorDate), new MKKDateTime(true)))
				throw new KSPException(T094_errorCode, "Valör Tarihi Güncel Tarihten Büyük veya Eşit Olmalıdır");

			if (plSalesEntry.getPlListOid() != null) {
				PlList plList = session.get(PlList.class, plSalesEntry.getPlListOid());

				PlBalance plBalance = CollateralUtil.investorAccountListExist(plSalesEntry.getPlListOid(), isinMicOid, additionalDefOid);
				if (plBalance == null)
					throw new KSPException(B020_errorCode, "Gönderen Hesap Detayına Ait Bakiye Bulunamadı");

				if (plBalance.getPlBalance().compareTo(plSalesEntry.getAmount()) < 0)
					throw new KSPException(B020_errorCode, "Yatırımcı İşlem Lİstesindeki Bakiye Yetersiz!.");

				CollateralUtil.checkIsPlExitFlagY(plBalance.getObjid());

				CollateralUtil.lockObjectWithNoWait(plBalance);

				plBalance.setPlBalance(plBalance.getPlBalance().subtract(plSalesEntry.getAmount()));
				session.update(plBalance);
				session.flush();

				PlSalesTransaction plSalesTransaction = new PlSalesTransaction();
				plSalesTransaction.setMsgIdOid(plSalesEntry.getMsgIdOid());
				plSalesTransaction.setAddDefCodeOid(additionalDefOid);
				plSalesTransaction.setAmount(plSalesEntry.getAmount());
				plSalesTransaction.setIsinMicOid(isinMicOid);
				plSalesTransaction.setMsgSeqNo(Long.toString(plSalesEntry.getMsgSeqNo()));
				plSalesTransaction.setOpStat(GIRIS);
				plSalesTransaction.setPlListOid(plList.getObjid());
				plSalesTransaction.setRecordStatus(KSPConstants.STATUS_ACTIVE);

				session.save(plSalesTransaction);
				session.flush();

				plSalesEntry.setRetransferFlag("Y");
			}
			else
				plSalesEntry.setRetransferFlag("N");

			plSalesEntry.setOpStat(ONAY);

			session.update(plSalesEntry);
			session.flush();

			BigDecimal amount    = plSalesEntry.getAmount();
			String addDefCodeOid = plSalesEntry.getAddDefCodeOid();
			String startDate     = new MKKDateTime(valorDate).toString();
			String endDate       = new MKKDateTime(valorDate).toString();
			String talimatId     = spin.getAsString(PARAM_KEY_INST_ID);
			String seqNo         = spin.getAsString(PARAM_KEY_SEQUENCE_NO);
			String instCode      = CollateralUtil.findInstCodeOidByCode(KSPConstants.REHIN_TEMINAT_SATIS).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			
			SP instructionSP = new SP();
			instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instructionSP.put(PARAM_KEY_MKK_INST_ID              , talimatId);
			instructionSP.put(PARAM_KEY_MKK_INST_SEQ_NO          , seqNo);
			instructionSP.put(PARAM_KEY_MKK_INST_CODE_OID        , instCode);
			instructionSP.put(PARAM_KEY_MKK_INST_DATE            , new MKKDateTime(true).toDateString());
			instructionSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
			instructionSP.put(PARAM_KEY_MKK_INST_STATUS          , KSPConstants.ANLIK);
			instructionSP.put(PARAM_KEY_MKK_INST_TIME            , new MKKDateTime(false).toTimeString());
			instructionSP.put(PARAM_KEY_MKK_INST_AMOUNT          , amount);
			instructionSP.put(PARAM_KEY_MKK_INST_REMAINDER       , amount);
			instructionSP.put(PARAM_KEY_MKK_INST_START_DATE      , startDate);
			instructionSP.put(PARAM_KEY_MKK_INST_START_TIME      , DEFAULT_INST_START_TIME);
			instructionSP.put(PARAM_KEY_MKK_INST_END_DATE        , endDate);
			instructionSP.put(PARAM_KEY_MKK_INST_END_TIME        , DEFAULT_INST_END_TIME);
			instructionSP.put(PARAM_KEY_MKK_INST_PIECED          , KSPConstants.EVET);
			instructionSP.put(PARAM_KEY_MKK_INST_PRIORITY        , new BigDecimal("50"));
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID , custMemberOid);
			instructionSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID   , custMemberOid);
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID    , custAccountOid);
			instructionSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID      , portfoyAccountOid);
			instructionSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID     , isinMicOid);
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID    , custSubAccountOid);
			instructionSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID      , portfoySubAccountOid);
			instructionSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY    , new BigDecimal("0"));
			instructionSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO      , plSalesEntry.getMsgSeqNo());
			instructionSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID      , plSalesEntry.getMsgIdOid());
			instructionSP.put(PARAM_KEY_MKK_INST_DONT_ADD_ELUS_BALANCE_LOG, true);
			
			SP instructionResult = ServiceExecuter.execute(instructionSP);

			// Update elus balance log entry record
			CollateralUtil.updateElusEntryRecord(plSalesEntry, instructionResult.getAsString(PARAM_KEY_MKK_INST_OID), true);
			
			// Manually adding Elus Isin Balance record after setting instOid
			instructionSP.put(PARAM_KEY_MKK_INST_OID, instructionResult.getAsString(PARAM_KEY_MKK_INST_OID));
			instructionSP.setServiceName(MksServiceEnum.INST_ADD_ELUS_ISIN_BALANCE_BY_INSTRUCTION);
			ServiceExecuter.execute(instructionSP);

			if (plSalesEntry.getPlListOid() == null) {
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select plList from PlList plList ");
				queryBuilder.append(" where plList.plContractno           = :plContractNo ");
				queryBuilder.append("   and plList.rcvSubaccNoOid         = :rcvSubAccNoOid  ");
				queryBuilder.append("   and plList.memberBySdrMbrIdOid    = :sdrMbrIdOid  ");
				queryBuilder.append("   and plList.memberByRcvMbrIdOid    = :rcvMbrIdOid  ");
				queryBuilder.append("   and plList.accountByPlRcvAccIdOid = :rcvAccIdOid ");

				@SuppressWarnings("unchecked")
				Query<PlList> query = session.createQuery(queryBuilder.toString());
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_PL_CONTRACT_NO, plSalesEntry.getPlContractno());
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RCV_SUB_ACC_NO_OID, custSubAccountOid);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RCV_MBR_ID_OID, custMemberOid);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_SDR_MBR_ID_OID, fromMemberOid);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RCV_ACC_ID_OID, custAccountOid);

				List<PlList> list = query.list();
				
				BigDecimal totalAmount = BigDecimal.ZERO;
				ArrayList<PlList> arrayList = new ArrayList<>();
				PlBalance plBalance;
				for (PlList plList : list) {
					arrayList.add(plList);
					plBalance = CollateralUtil.investorAccountListExist(plList.getObjid(), isinMicOid, additionalDefOid);
					if (plBalance != null) {
						CollateralUtil.checkIsPlExitFlagY(plBalance.getObjid());
						
						totalAmount = totalAmount.add(plBalance.getPlBalance());
					}
					
					HibernateUtil.evict(plBalance);
					HibernateUtil.evict(plList);
				}

				int size = arrayList.size();
				Iterator<PlList> iterator = arrayList.iterator();
				PlList plList;
				
				SP executeSP = new SP();
				executeSP.setServiceName(MksServiceEnum.MKK_RT_SELL_PL_RT42_INNER_PROCESS_TRANSACTION);
				executeSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
				executeSP.put(PARAM_KEY_ADD_DEF_CODE_OID, additionalDefOid);
				for (int i = 0; i < size - 1; i++) {
					if (iterator.hasNext()) {
						plList = iterator.next();
						executeSP.put(PARAM_KEY_OBJID, spin.getAsString(PARAM_KEY_OBJID));
						executeSP.put(PARAM_KEY_PL_LIST_OID, plList.getObjid());
						executeSP.put(PARAM_KEY_TOTAL_AMOUNT, totalAmount);
						ServiceExecuter.execute(executeSP);
					}
				}

				if (iterator.hasNext()) {
					plList = iterator.next();
					plBalance = CollateralUtil.investorAccountListExist(plList.getObjid(), isinMicOid, additionalDefOid);
					if (plBalance != null) {
						CollateralUtil.checkIsPlExitFlagY(plBalance.getObjid());

						plBalance.setPlBalance(plBalance.getPlBalance().subtract(plSalesEntry.getAmount()));
						session.update(plBalance);
						session.flush();

						PlSalesTransaction plSalesTransaction = new PlSalesTransaction();
						plSalesTransaction.setMsgIdOid(plSalesEntry.getMsgIdOid());
						plSalesTransaction.setAddDefCodeOid(additionalDefOid);
						plSalesTransaction.setAmount(plSalesEntry.getAmount());
						plSalesTransaction.setIsinMicOid(isinMicOid);
						plSalesTransaction.setMsgSeqNo(Long.toString(plSalesEntry.getMsgSeqNo()));
						plSalesTransaction.setOpStat(GIRIS);
						plSalesTransaction.setPlListOid(plList.getObjid());
						plSalesTransaction.setRecordStatus(KSPConstants.STATUS_ACTIVE);

						session.save(plSalesTransaction);
						session.flush();

					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_SELL_PL_RT42_INNER_PROCESS_TRANSACTION)
	public SP innerProcessTransaction(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			PlSalesEntry plSalesEntry = session.get(PlSalesEntry.class, spin.getAsString(PARAM_KEY_OBJID));
			PlList plList             = session.get(PlList.class, spin.getAsString(PARAM_KEY_PL_LIST_OID));
			
			BigDecimal totalAmount  = spin.get(PARAM_KEY_TOTAL_AMOUNT).toBigDecimal();
			String isinMicOid       = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String additionalDefOid = spin.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);
			PlBalance plBalance     = CollateralUtil.investorAccountListExist(plList.getObjid(), isinMicOid, additionalDefOid);
			
			if (plBalance != null) {
				CollateralUtil.checkIsPlExitFlagY(plBalance.getObjid());

				BigDecimal transAmount = plBalance.getPlBalance();
				BigDecimal temp = transAmount.multiply(plSalesEntry.getAmount());
				temp = temp.divide(totalAmount).setScale(3, RoundingMode.FLOOR);
				plBalance.setPlBalance(transAmount.subtract(temp));
				session.update(plBalance);
				session.flush();

				PlSalesTransaction plSalesTransaction = new PlSalesTransaction();
				plSalesTransaction.setMsgIdOid(plSalesEntry.getMsgIdOid());
				plSalesTransaction.setAddDefCodeOid(additionalDefOid);
				plSalesTransaction.setAmount(temp);
				plSalesTransaction.setIsinMicOid(isinMicOid);
				plSalesTransaction.setMsgSeqNo(Long.toString(plSalesEntry.getMsgSeqNo()));
				plSalesTransaction.setOpStat(GIRIS);
				plSalesTransaction.setPlListOid(plList.getObjid());
				plSalesTransaction.setRecordStatus(KSPConstants.STATUS_ACTIVE);

				session.save(plSalesTransaction);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * Kayıt Edilmiş Satış Emirlerinin İptali İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_SELL_PL_CANCEL)
	public SP processOrderSellPlCancel(SP inSp) throws KSPException {
		try {
			String relatedMsgId = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String cancelExp = inSp.getAsString(PARAM_KEY_MKK_RT_EXP);
			String sender = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);

			String userType = CollateralUtil.getUserType(sender);
			
			CollateralUtil.checkHasPrivilage(sender, senderMember, CollateralConstants.RT42_PURPOSE_CANCEL);

			String refMessageOid = CollateralUtil.getMessageOid(relatedMsgId);
			if (StringUtils.isEmpty(refMessageOid))
				throw new KSPException(MF31_errorCode, "İptal Edilecek Referans Numarası Sistemde Bulunamadı!.");
			
			Iterator<PlSalesEntry> iterator = CollateralUtil.findPlSalesEntryByMsgId(refMessageOid).iterator();
			
			PlSalesEntry plSalesEntry;
			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.MKK_RT_SELL_PL_CANCEL_INNER_PROCESS);
			executeSP.put(PARAM_KEY_USER_TYPE, userType);
			while (iterator.hasNext()) {
				plSalesEntry = iterator.next();
				executeSP.put(PARAM_KEY_OBJID, plSalesEntry.getObjid());
				ServiceExecuter.execute(executeSP);
			}

			SP notifSP = new SP();
			notifSP.put(PARAM_KEY_ERROR_CODE      , ErrorConstants._0000_errorCode);
			notifSP.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			notifSP.put(PARAM_KEY_ORDER_INDEX     , inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			notifSP.put(PARAM_KEY_MESSAGE_OID     , inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			notifSP.put(PARAM_KEY_MESSAGE_ID      , inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
			notifSP.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			notifSP.put(PARAM_KEY_SENDER_MEMBER   , senderMember);
			notifSP.put(PARAM_KEY_MESAJ_NO        , relatedMsgId);
			notifSP.put(PARAM_KEY_CANCEL_EXP      , cancelExp);
			notifSP.put(PARAM_KEY_TYPE            , inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			notifSP.put(PARAM_KEY_PURPOSE         , inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
			
			CollateralUtil.makeCollateralNotificationInTx(notifSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * Kayıt Edilmiş Satış Emirlerinin İptali İçin Yazılmış İç Çalışma Servisidir.
	 * 
	 * @param spin
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_SELL_PL_CANCEL_INNER_PROCESS)
	public SP sellPlCancelInnerProcess(SP spin) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			
			PlSalesEntry plSalesEntry = session.get(PlSalesEntry.class, spin.getAsString(PARAM_KEY_OBJID));

			// Saklamacı Üye Kontrol İşlemleri
			CollateralUtil.validateMemberByOid(spin.getAsString(PARAM_KEY_USER_TYPE), CollateralConstants.RT42_PURPOSE_CANCEL, KSPConstants.SENDER, plSalesEntry.getMember());
						
			CollateralUtil.lockObjectWithNoWait(plSalesEntry);

			// Emir Sıra Numarasının Durumu Giriş Olmalıdır.
			if (!plSalesEntry.getOpStat().equals(GIRIS))
				throw new KSPException(M007_errorCode, "Gönderilen Emirin Durumu Giriş Olmalıdır");

			plSalesEntry.setOpStat(IPTAL);

			session.update(plSalesEntry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

}