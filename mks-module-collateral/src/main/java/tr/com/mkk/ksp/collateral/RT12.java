package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.GIRIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.IPTAL;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY_DUZELTME;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY_IPTAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORRECT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_BATCH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CANCEL_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CANCEL_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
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
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_INSTRUCTION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * RT Giriş Onay İşlemleri İçin Yazılmış Bir Sınıftır.
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
@Component(name = MksComponent.Collateral)
public class RT12 implements ErrorConstants {

	/**
	 * MKK_RT_NEW_PL_APPROVE
	 * 
	 * RT12_APPROVE Order Process (RT girişi yapılmış kayıtların onayı işlemi
	 * için yazılmış bir metod).
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_NEW_PL_APPROVE)
	public SP processOrderNewPlApprove(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			// Her Emir İçinde Yer Alan Bilgiler
			String relatedMsgId    = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String approvedOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String senderMember    = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String sender          = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);

			String userType = CollateralUtil.getUserType(sender);

			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır
			CollateralUtil.checkHasPrivilage(sender, senderMember, CollateralConstants.RT12_PURPOSE_APPROVE);

			// Gönderen Üye Kontrol İşlemleri
			CollateralUtil.validateMember(userType, CollateralConstants.RT12_PURPOSE_APPROVE, KSPConstants.SENDER, senderMember);
			
			// Mesaj REferansını Bulalım
			String refMessageOid = CollateralUtil.getMessageOid(relatedMsgId);
			
			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, approvedOrderNo);
			
			// ELUS icin zorunlu ve tekil olmali!
			CollateralUtil.checkContractNo(plEntry, CollateralConstants.RT_GIRIS);

			// PlEntry i lock layalim
			CollateralUtil.lockObjectWithNoWait(plEntry);

			String msgIdOid        = plEntry.getMsgIdOid();
			BigDecimal msgSequence = new BigDecimal(plEntry.getMsgSeqNo());
			String fromMemberOid   = plEntry.getMemberBySdrMbrIdOid();
			String toMemberOid     = plEntry.getMemberByRcvMbrIdOid();
			String fromAccountOid  = plEntry.getAccountBySdrAccIdOid();
			String toAccountOid    = plEntry.getAccountByRcvAccIdOid();
			String isinMicOid      = plEntry.getIsinsMicOid();

			// Emir Sıra Numarasının Durumu Giriş Olmalıdır.
			if (!(plEntry.getOpStat().equals(GIRIS) || plEntry.getOpStat().equals(ONAY_IPTAL)))
				throw new KSPException(M007_errorCode, "Gönderilen Emirin Durumu Giriş veya Onay İptal Olmalıdır");

			SP tempSp = new SP();
			
			if (plEntry.getOpStat().equals(GIRIS)) {
				
				CollateralUtil.validateMemberByOid(userType, CollateralConstants.RT12_PURPOSE_APPROVE, KSPConstants.RECEIVER, toMemberOid);

				if (StringUtils.isEmpty(CollateralUtil.getMbrCodeFromOid(plEntry.getMemberBySdrMbrIdOid())))
					throw new KSPException(U001_errorCode, "Sistem Hatası. RT Gönderen Üye Sistemde Bulunamadı!.");

				if (StringUtils.isEmpty(CollateralUtil.getMbrCodeFromOid(toMemberOid)))
					throw new KSPException(U052_errorCode, "Sistem Hatası. RT Alan Üye Sistemde Bulunamadı!.");

				if(StringUtils.isEmpty(CollateralUtil.getSubAccCodeFromOid(plEntry.getRcvSubaccNoOid())))
					throw new KSPException(TM45_errorCode, "Alt hesap tür kodu açıklaması, HESAP LİSTESİ-nde tanımlı olmamalıdır.");

				// Valör Tarihi Güncel Tarihten Büyük veya Eşit Olmalıdır
				String valorDate = plEntry.getValorDate();
				if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valorDate), new MKKDateTime(true)))
					throw new KSPException(T094_errorCode, "Valör Tarihi Güncel Tarihe Eşit Olmalıdır");

				// Gönderen Hesap Kontrolü
				CollateralUtil.validateAccount(userType, CollateralConstants.RT12_PURPOSE_APPROVE, KSPConstants.SENDER, plEntry.getAccountBySdrAccIdOid());

				// Saklama Hesap Kontrolü
				CollateralUtil.validateAccount(userType, CollateralConstants.RT12_PURPOSE_APPROVE, KSPConstants.RECEIVER, toAccountOid);

				// MIC+ISIN Kodu Tanımlı Olmalıdır
				CollateralUtil.validateIsinMic(CollateralConstants.RT12_PURPOSE_APPROVE, isinMicOid, userType);

				// Ek Tanım Tanımlı Olmalıdır
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
				tempSp.put(PARAM_KEY_ADD_DEF_OID, plEntry.getSecAdditionalDefOid());
				tempSp.put(PARAM_KEY_USER_TYPE, userType);
				tempSp.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT12_PURPOSE_APPROVE);
				tempSp.put(PARAM_KEY_SENDER_RECEIVER, KSPConstants.SENDER);
				tempSp.put(PARAM_KEY_MBR_ID, senderMember);
				ServiceExecuter.execute(tempSp);

				String instCode = CollateralUtil.findInstCodeOidByCode(KSPConstants.REHIN_TEMINAT_TRANSFER_EDIL_KIYM_HESAB_AKT_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
				String instDate = new MKKDateTime(true).toDateString();
				String addDefCodeOid = plEntry.getSecAdditionalDefOid();
				String instStatus = KSPConstants.ANLIK;
				String instTime = new MKKDateTime(false).toTimeString();
				BigDecimal amount = plEntry.getAmount();
				String startDate = new MKKDateTime(valorDate).toString();
				String startTime = KSPConstants.DEFAULT_INST_START_TIME;
				String endDate = new MKKDateTime(valorDate).toString();
				String endTime = KSPConstants.DEFAULT_INST_END_TIME;
				String pieced = "N";
				BigDecimal priority = new BigDecimal("50");
				BigDecimal csdType = new BigDecimal("0");

				String fromSubOid = plEntry.getSdrSubaccNoOid();

				String toSubOid = CollateralUtil.getSubAccCodeFromOid(KSPConstants.TRANSFER_EDILECEK_KIYMETLER);

				tempSp.clear();
				tempSp.put(PARAM_KEY_MKK_INST_CODE_OID, instCode);
				tempSp.put(PARAM_KEY_MKK_INST_DATE, instDate);
				tempSp.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
				tempSp.put(PARAM_KEY_MKK_INST_STATUS, instStatus);
				tempSp.put(PARAM_KEY_MKK_INST_TIME, instTime);
				tempSp.put(PARAM_KEY_MKK_INST_AMOUNT, amount.toString());
				tempSp.put(PARAM_KEY_MKK_INST_REMAINDER, amount.toString());
				tempSp.put(PARAM_KEY_MKK_INST_START_DATE, startDate);
				tempSp.put(PARAM_KEY_MKK_INST_START_TIME, startTime);
				tempSp.put(PARAM_KEY_MKK_INST_END_DATE, endDate);
				tempSp.put(PARAM_KEY_MKK_INST_END_TIME, endTime);
				tempSp.put(PARAM_KEY_MKK_INST_PIECED, pieced);
				tempSp.put(PARAM_KEY_MKK_INST_PRIORITY, priority.toString());
				tempSp.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, fromMemberOid);
				tempSp.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, fromMemberOid);
				tempSp.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, fromAccountOid);
				tempSp.put(PARAM_KEY_MKK_INST_TO_ACC_OID, fromAccountOid);
				tempSp.put(PARAM_KEY_MKK_INST_ISINMIC_OID, isinMicOid);
				tempSp.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, fromSubOid);
				tempSp.put(PARAM_KEY_MKK_INST_TO_SUB_OID, toSubOid);
				tempSp.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, csdType.toString());
				tempSp.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, msgSequence);
				tempSp.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);

				tempSp.put(PARAM_KEY_PL_ENTRY_OID, plEntry.getObjid());
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
				tempSp.put(PARAM_KEY_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
				tempSp.put(PARAM_KEY_SENDER_MEMBER, inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER));
				tempSp.put(PARAM_KEY_SENDER, inSp.getAsString(PARAM_KEY_MKK_RT_SENDER));
				tempSp.put(PARAM_KEY_MESAJ_NO, inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
				tempSp.put(PARAM_KEY_EMIR_SIRA_NO, inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO));
				tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
				tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
				tempSp.put(PARAM_KEY_USER_TYPE, userType);
				tempSp.put(PARAM_KEY_FROM_BATCH, "0");

				SP rtOperation = new SP();
				rtOperation.setServiceName(MksServiceEnum.RT_APPROVE_NEW_PL_ENTRY);
				rtOperation.put(PARAM_KEY_SERVICE_PARAM, tempSp);
				ServiceExecuter.execute(rtOperation);

			}
			else {
				plEntry.setOpStat(IPTAL);
				session.update(plEntry);
				session.flush();

				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
				tempSp.put(PARAM_KEY_MKK_INST_MSG_OID, refMessageOid);
				tempSp.put(PARAM_KEY_MKK_INST_SEQ_NO, msgSequence.toString());
				tempSp = ServiceExecuter.execute(tempSp);
				
				SP cancelSp = new SP();
				BigDecimal transferAmount = BigDecimal.ZERO;
				for (int i = 0; i < tempSp.getSize(PARAM_KEY_INST_TABLE); i++) {
					cancelSp.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
					cancelSp.put(PARAM_KEY_MKK_INST_CANCEL_OID, tempSp.get(PARAM_KEY_INST_TABLE, i, PARAM_KEY_INST_OID).toString());
					cancelSp.put(PARAM_KEY_MKK_INST_CANCEL_TYPE, KSPConstants.KALAN_IPTAL);
					cancelSp.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);

					ServiceExecuter.execute(cancelSp);

					transferAmount = transferAmount.add(getSubtractResult(tempSp, i));
				}

				String iptalTalimatId = HibernateUtil.sequenceGenerator(PARAM_KEY_SEQ_INSTRUCTION_ID);
				String instSeqNo      = Integer.toString(1);
				String instCode       = CollateralUtil.findInstCodeOidByCode(KSPConstants.REHIN_TEMINAT_BLOKAJ_IPTAL_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
				BigDecimal csdType    = BigDecimal.ZERO;

				String fromSubOid = CollateralUtil.getSubAccCodeFromOid(KSPConstants.TRANSFER_EDILECEK_KIYMETLER);

				tempSp = new SP();
				tempSp.put(PARAM_KEY_MKK_INST_ID, iptalTalimatId);
				tempSp.put(PARAM_KEY_MKK_INST_SEQ_NO, instSeqNo);
				tempSp.put(PARAM_KEY_MKK_INST_CODE_OID, instCode);
				tempSp.put(PARAM_KEY_MKK_INST_DATE, (new MKKDateTime(true)).toString());
				tempSp.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, plEntry.getSecAdditionalDefOid());
				tempSp.put(PARAM_KEY_MKK_INST_STATUS, KSPConstants.ANLIK);
				tempSp.put(PARAM_KEY_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
				tempSp.put(PARAM_KEY_MKK_INST_AMOUNT, transferAmount);
				tempSp.put(PARAM_KEY_MKK_INST_REMAINDER, transferAmount);
				tempSp.put(PARAM_KEY_MKK_INST_START_DATE, new MKKDateTime(plEntry.getValorDate()).toString());
				tempSp.put(PARAM_KEY_MKK_INST_START_TIME, KSPConstants.DEFAULT_INST_START_TIME);
				tempSp.put(PARAM_KEY_MKK_INST_END_DATE, new MKKDateTime(plEntry.getValorDate()).toString());
				tempSp.put(PARAM_KEY_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
				tempSp.put(PARAM_KEY_MKK_INST_PIECED, "N");
				tempSp.put(PARAM_KEY_MKK_INST_PRIORITY, new BigDecimal("50"));
				tempSp.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, plEntry.getMemberBySdrMbrIdOid());
				tempSp.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, plEntry.getMemberBySdrMbrIdOid());
				tempSp.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, plEntry.getAccountBySdrAccIdOid());
				tempSp.put(PARAM_KEY_MKK_INST_TO_ACC_OID, plEntry.getAccountBySdrAccIdOid());
				tempSp.put(PARAM_KEY_MKK_INST_ISINMIC_OID, isinMicOid);
				tempSp.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, fromSubOid);
				tempSp.put(PARAM_KEY_MKK_INST_TO_SUB_OID, plEntry.getSdrSubaccNoOid());
				tempSp.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, csdType.toString());
				tempSp.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, msgSequence);
				tempSp.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);

				tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				ServiceExecuter.execute(tempSp);

				tempSp.clear();
				tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
				tempSp.put(PARAM_KEY_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
				tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
				tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
				tempSp.put(PARAM_KEY_EMIR_SIRA_NO, approvedOrderNo);
				tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
				tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));

				CollateralUtil.makeCollateralNotificationInTx(tempSp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * MKK_RT_NEW_PL_CANCEL
	 * 
	 * RT12_CANCEL Order Process (RT girişi yapılmış kayıtların iptali işlemi
	 * için yazılmış metod).
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_NEW_PL_CANCEL)
	public SP processOrderNewPlCancel(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			// Her Emir İçinde Yer Alan Bilgiler
			String relatedMsgId     = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String cancelledOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String cancelExp        = inSp.getAsString(PARAM_KEY_MKK_RT_EXP);
			String senderMember     = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String sender           = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);

			String userType = CollateralUtil.getUserType(sender);

			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır
			CollateralUtil.checkHasPrivilage(sender, senderMember, CollateralConstants.RT12_PURPOSE_CANCEL);

			// Mesaj REferansını Bulalım
			String refMessageOid = CollateralUtil.getMessageOid(relatedMsgId);
			if (StringUtils.isEmpty(relatedMsgId))
				throw new KSPException(M002_errorCode, "Iptal Mesaj Id Sistemde Tanımlı Olmalıdır.!");

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, cancelledOrderNo);
			if (plEntry == null)
				throw new KSPException(M006_errorCode, "Iptal Mesajı Hata Almamış Bir Mesaj Olmalıdır.!");

			CollateralUtil.lockObjectWithNoWait(plEntry);

			// Emir Sıra Numarasının Durumu Giriş Olmalıdır.
			if (!(plEntry.getOpStat().equals(GIRIS) || plEntry.getOpStat().equals(ONAY_IPTAL)))
				throw new KSPException(M007_errorCode, "Gönderilen Emirin Durumu Giriş veya Onay İptal Olmalıdır");

			// Gönderen Üye Kontrol İşlemleri
			CollateralUtil.validateMember(userType, CollateralConstants.RT12_PURPOSE_CANCEL, KSPConstants.SENDER, senderMember);

			if (StringUtils.isEmpty(CollateralUtil.getMbrCodeFromOid(plEntry.getMemberBySdrMbrIdOid())))
				throw new KSPException(U001_errorCode, "Sistem Hatası. İlgili Mesajdaki Gönderen Üye Sistemede Bulunamadı");

			if (plEntry.getOpStat().equals(GIRIS))
				plEntry.setOpStat(IPTAL);
			else
				plEntry.setOpStat(ONAY);

			plEntry.setPlComment(cancelExp);

			session.update(plEntry);
			session.flush();

			SP tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(PARAM_KEY_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(PARAM_KEY_MESSAGE_ID, inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
			tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, cancelledOrderNo);
			tempSp.put(PARAM_KEY_CANCEL_EXP, cancelExp);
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
	 * MKK_RT_NEW_PL_FIRST_CORRECTION
	 * 
	 * RT12_CORRECTION Order Process. (RT girişi yapılmış kayıtların
	 * düzeltilmesi işlemi için yazılmış bir metod)
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_NEW_PL_FIRST_CORRECTION)
	public SP processOrderNewPlFirstCorrection(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			// Related Order Information
			String relatedMsgId     = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String correctedOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String senderMember     = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String sender           = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String expl             = inSp.getAsString(PARAM_KEY_MKK_RT_EXP);

			String userType = CollateralUtil.getUserType(sender);

			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır
			CollateralUtil.checkHasPrivilage(sender, senderMember, CollateralConstants.RT12_PURPOSE_CORRECTION);

			// Mesaj REferansını Bulalım
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			tempSp.put(PARAM_KEY_MESSAGE_ID, relatedMsgId);
			tempSp = ServiceExecuter.execute(tempSp);
		
			String refMessageOid = tempSp.getAsStringNotFound(PARAM_KEY_MESSAGE_OID);
			String refMessageFunctionOid = tempSp.getAsStringNotFound(PARAM_KEY_MSG_FUNCTION_OID);

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, correctedOrderNo);

			// PlEntry i lock layalim
			CollateralUtil.lockObjectWithNoWait(plEntry);

			// Emir Sıra Numarasının Durumu GirişOlmalıdır.
			if (!plEntry.getOpStat().equals(GIRIS))
				throw new KSPException(M027_errorCode, "Gönderilen Emirin Durumu Giriş veya Onay Iptal Olmalıdır!.");

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
			tempSp.put(PARAM_KEY_MSG_FUNC_OID, refMessageFunctionOid);
			tempSp = ServiceExecuter.execute(tempSp);
			
			String refMessageFunction = tempSp.getAsStringNotFound(PARAM_KEY_MSG_FUNC_CODE);
			if (StringUtils.isEmpty(refMessageFunction))
				throw new KSPException(M061_errorCode, "Sistem Hatası. Mesaj Function Sistemde Tanımlı Değil!.");

			if (!refMessageFunction.equals(CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY) && !refMessageFunction.equals(CollateralConstants.RT10_PURPOSE_PL_ENTRY_OR_EXIT_CSV))
				throw new KSPException(M043_errorCode, "Iptal Mesaj RT10 Mesajı Olmalıdır");

			// Gönderen Üye Kontrol İşlemleri
			CollateralUtil.validateMember(userType, CollateralConstants.RT12_PURPOSE_CORRECTION, KSPConstants.RECEIVER, senderMember);

			// Gönderen Üye ile İlgili Mesajdaki Üye Aynı Olmalıdır
			if (StringUtils.isEmpty(CollateralUtil.getMbrCodeFromOid(plEntry.getMemberBySdrMbrIdOid())))
				throw new KSPException(U001_errorCode, "Sistem Hatası. İlgili Mesajdaki Gönderen Üye Sistemede Bulunamadı");

			plEntry.setOpStat(ONAY_DUZELTME);
			plEntry.setPlComment(expl);

			session.update(plEntry);
			session.flush();

			tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(PARAM_KEY_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(PARAM_KEY_MESSAGE_ID, inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
			tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, correctedOrderNo);
			tempSp.put(PARAM_KEY_CORRECT_EXP, expl);
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
			
			CollateralUtil.makeCollateralNotificationInTx(tempSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return new SP();
	}

	private static BigDecimal getInstAmount(SP spIn, int i) throws KSPException {
		return spIn.get(PARAM_KEY_INST_TABLE, i, PARAM_KEY_INST_AMOUNT).toBigDecimal();
	}

	private static BigDecimal getInstRemainder(SP spIn, int i) throws KSPException {
		return spIn.get(PARAM_KEY_INST_TABLE, i, PARAM_KEY_INST_REMAINDER).toBigDecimal();
	}

	private static BigDecimal getSubtractResult(SP spIn, int i) throws KSPException {
		return getInstAmount(spIn, i).subtract(getInstRemainder(spIn, i));
	}

}// end of class