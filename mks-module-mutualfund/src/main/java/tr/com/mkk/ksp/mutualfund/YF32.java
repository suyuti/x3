package tr.com.mkk.ksp.mutualfund;

import java.math.BigDecimal;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MutualFund)
public class YF32 {


	@MksService(serviceName = MksServiceEnum.YF_TEFASP_MAKE_TRADE)
	public SP makeTrade(SP spin) throws KSPException {

		try {
			
			String mfType = spin.getAsString("MF_TYPE");
			
			boolean ifFonAlis = false;
			boolean isFonSatis = false;
			if (StringUtils.equals(mfType, MutualFundConstants.MF_TYPE_BUY))
				ifFonAlis = true;
			else if (StringUtils.equals(mfType, MutualFundConstants.MF_TYPE_SELL))
				isFonSatis = true;

			String instStatus = KSPConstants.BEKLEYEN;

			validateCommonParamsSP(spin);
			
			MKKDateTime valueDate = new MKKDateTime(spin.getAsString("VALUE_DATE"));

			if (isInstructionExists(valueDate.getTime(), spin.getAsString("ORDER_INDEX"), spin.getAsString("INST_CODE_OID"), spin.getAsString("ISIN_MIC_OID"))) {
				MkkLogger.log(MkkLevel.WARN,
				        "MESSAGE_OID : " + spin.getAsString("MESSAGE_OID") + ", ORDER_INDEX : " + spin.getAsString("ORDER_INDEX") + " icin talimat oldugundan tekrar calistirilmayacak.");
				throw new KSPException(ErrorConstants.YF86_errorCode, "YF32 tekrar çalıştırma hatası: {0} ", new String[] { "MESSAGE_OID : " + spin.getAsString("MESSAGE_OID") + ", ORDER_INDEX : " + spin.getAsString("ORDER_INDEX") + " icin talimat oldugundan tekrar calistirilmayacak."}) ;
			}

			validateSP(spin);

			BigDecimal amount = new BigDecimal(spin.getAsString("AMOUNT"));
			BigDecimal priority = new BigDecimal(50);

			if (StringUtils.isBlank(spin.getAsString("PORTFOY_MEMBER_CODE"))) {

				// -----------------------
				// Mesajdaki Portföy Yönetim alanı boş ise talimat
				// oluşturulur.
				// -----------------------
				String instId = MutualFundUtil.getInstructionId();
				SP newInstSP = new SP();
				newInstSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				newInstSP.put("MKK_INST_ID", instId);
				newInstSP.put("MKK_INST_SEQ_NO", "1");
				newInstSP.put("MKK_INST_CODE_OID", spin.getAsString("INST_CODE_OID"));
				newInstSP.put("MKK_INST_FROM_MEMBER_OID", spin.getAsString("SDR_MBR_ID_OID"));
				newInstSP.put("MKK_INST_TO_MEMBER_OID", spin.getAsString("RCV_MBR_ID_OID"));
				newInstSP.put("MKK_INST_FROM_ACC_OID", spin.getAsString("SDR_CSD_ACC_ID_OID"));
				newInstSP.put("MKK_INST_TO_ACC_OID", spin.getAsString("RCV_CSD_ACC_ID_OID"));
				newInstSP.put("MKK_INST_FROM_SUB_OID", spin.getAsString("SDR_SUB_ACC_CODE_OID"));
				newInstSP.put("MKK_INST_TO_SUB_OID", spin.getAsString("RCV_SUB_ACC_CODE_OID"));
				newInstSP.put("MKK_INST_ISINMIC_OID", spin.getAsString("ISIN_MIC_OID"));
				newInstSP.put("MKK_INST_ADD_DEF_CODE_OID", spin.getAsString("ADD_DEF_CODE_OID"));
				newInstSP.put("MKK_INST_AMOUNT", amount);
				newInstSP.put("MKK_INST_REMAINDER", amount);

				newInstSP.put("MKK_INST_DATE", valueDate.toString());
				newInstSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				newInstSP.put("MKK_INST_START_DATE", valueDate.toString());
				newInstSP.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
				newInstSP.put("MKK_INST_END_DATE", valueDate.toString());
				newInstSP.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);

				newInstSP.put("MKK_INST_STATUS", instStatus);
				newInstSP.put("MKK_INST_PIECED", MutualFundConstants.N_FLAG);
				
				
				if(isFonSatis)
					priority = new BigDecimal(30);
				else if(ifFonAlis)
					priority = new BigDecimal(50);
				
				newInstSP.put("MKK_INST_PRIORITY", priority);
				newInstSP.put("MKK_INST_CSD_PRIORITY", new BigDecimal(1));
				newInstSP.put("MKK_INST_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				newInstSP.put("MKK_INST_MSG_SEQ_NO", spin.getAsString("ORDER_INDEX"));

				ServiceExecuter.execute(newInstSP);

			}
			else {
				// Mesajdaki Portföy Yönetim alanı dolu ise talimatlar oluşturulur

				// -----------------------
				// 1. Talimat oluşturulur
				// -----------------------
				
				String firstInstCodeOid = spin.getAsString("INST_CODE_OID");
				
				String secondInstCodeOid = spin.getAsString("INST_CODE_OID");
				
				if(StringUtils.equals(mfType, MutualFundConstants.MF_TYPE_BUY)) {
					firstInstCodeOid = MutualFundUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TEFASP_FON_ALIS_OP).getAsString("MKK_INST_CODE_OID");
				}else if (StringUtils.equals(mfType, MutualFundConstants.MF_TYPE_SELL)) {
					firstInstCodeOid = MutualFundUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TEFASP_FON_SATIS_OP).getAsString("MKK_INST_CODE_OID");
				}
				
			

				SP memberSP = MutualFundUtil.getMemberByMbrId(spin.getAsString("PORTFOY_MEMBER_CODE"));

				if (memberSP.isEmpty())
					throw new KSPException(ErrorConstants.GU05_errorCode, "", new String[] { spin.getAsString("PORTFOY_MEMBER_CODE") });

				String portfoyMemberCodeOid = memberSP.getAsString("MBR_OID");

				String portfoyAccountNoOid = MutualFundUtil
				        .getAccountById(spin.getAsString("PORTFOY_MEMBER_CODE"), spin.getAsString("PORTFOY_ACCOUNT_NO"))
				        .getAsString(MutualFundConstants.LBL_ACC_OID);

				String portfoySubAccountNoOid = MutualFundUtil.call_GET_SUBACCOUNT_FROM_CODE(spin.getAsString("PORTFOY_SUB_ACCOUNT_NO")).getAsString("subAccOid");

				String instId = MutualFundUtil.getInstructionId();
				SP newInstSP = new SP();
				newInstSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				newInstSP.put("MKK_INST_ID", instId);
				newInstSP.put("MKK_INST_SEQ_NO", "1");
				newInstSP.put("MKK_INST_CODE_OID", firstInstCodeOid);

				newInstSP.put("MKK_INST_FROM_MEMBER_OID", spin.getAsString("SDR_MBR_ID_OID"));
				newInstSP.put("MKK_INST_TO_MEMBER_OID", portfoyMemberCodeOid);
				newInstSP.put("MKK_INST_FROM_ACC_OID", spin.getAsString("SDR_CSD_ACC_ID_OID"));
				newInstSP.put("MKK_INST_TO_ACC_OID", portfoyAccountNoOid);
				newInstSP.put("MKK_INST_FROM_SUB_OID", spin.getAsString("SDR_SUB_ACC_CODE_OID"));
				newInstSP.put("MKK_INST_TO_SUB_OID", portfoySubAccountNoOid);
				newInstSP.put("MKK_INST_ISINMIC_OID", spin.getAsString("ISIN_MIC_OID"));
				newInstSP.put("MKK_INST_ADD_DEF_CODE_OID", spin.getAsString("ADD_DEF_CODE_OID"));
				newInstSP.put("MKK_INST_AMOUNT", amount);
				newInstSP.put("MKK_INST_REMAINDER", amount);

				newInstSP.put("MKK_INST_DATE", valueDate.toString());
				newInstSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				newInstSP.put("MKK_INST_START_DATE", valueDate.toString());
				newInstSP.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
				newInstSP.put("MKK_INST_END_DATE", valueDate.toString());
				newInstSP.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);

				newInstSP.put("MKK_INST_STATUS", instStatus);
				newInstSP.put("MKK_INST_PIECED", MutualFundConstants.N_FLAG);
				newInstSP.put("MKK_INST_PRIORITY", new BigDecimal(40));
				newInstSP.put("MKK_INST_CSD_PRIORITY", new BigDecimal(1));
				newInstSP.put("MKK_INST_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				newInstSP.put("MKK_INST_MSG_SEQ_NO", spin.getAsString("ORDER_INDEX"));

				ServiceExecuter.execute(newInstSP);

				// -----------------------
				// 2. Talimat oluşturulur
				// -----------------------
				newInstSP = new SP();
				newInstSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instId = MutualFundUtil.getInstructionId();
				newInstSP.put("MKK_INST_ID", instId);
				newInstSP.put("MKK_INST_SEQ_NO", "2");
				newInstSP.put("MKK_INST_CODE_OID", secondInstCodeOid);

				newInstSP.put("MKK_INST_FROM_MEMBER_OID", portfoyMemberCodeOid);
				newInstSP.put("MKK_INST_TO_MEMBER_OID", spin.getAsString("RCV_MBR_ID_OID"));
				newInstSP.put("MKK_INST_FROM_ACC_OID", portfoyAccountNoOid);
				newInstSP.put("MKK_INST_TO_ACC_OID", spin.getAsString("RCV_CSD_ACC_ID_OID"));
				newInstSP.put("MKK_INST_FROM_SUB_OID", portfoySubAccountNoOid);
				newInstSP.put("MKK_INST_TO_SUB_OID", spin.getAsString("RCV_SUB_ACC_CODE_OID"));
				newInstSP.put("MKK_INST_ISINMIC_OID", spin.getAsString("ISIN_MIC_OID"));
				newInstSP.put("MKK_INST_ADD_DEF_CODE_OID", spin.getAsString("ADD_DEF_CODE_OID"));
				newInstSP.put("MKK_INST_AMOUNT", amount);
				newInstSP.put("MKK_INST_REMAINDER", amount);
				newInstSP.put("MKK_INST_DATE", valueDate.toString());
				newInstSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				newInstSP.put("MKK_INST_START_DATE", valueDate.toString());
				newInstSP.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
				newInstSP.put("MKK_INST_END_DATE", valueDate.toString());
				newInstSP.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
				newInstSP.put("MKK_INST_STATUS", instStatus);
				newInstSP.put("MKK_INST_PIECED", MutualFundConstants.N_FLAG);
				
				if(isFonSatis)
					priority = new BigDecimal(30);
				else if(ifFonAlis)
					priority = new BigDecimal(50);
				
				newInstSP.put("MKK_INST_PRIORITY", priority);
				newInstSP.put("MKK_INST_CSD_PRIORITY", new BigDecimal(1));
				newInstSP.put("MKK_INST_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				newInstSP.put("MKK_INST_MSG_SEQ_NO", spin.getAsString("ORDER_INDEX"));

				ServiceExecuter.execute(newInstSP);

			}

			MutualFundUtil.makeNotification(spin, spin.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	private static SP validateCommonParamsSP(SP spin) throws KSPException {
		SP resultSP = new SP();

		try {
			MKKDateTime valueDate = new MKKDateTime(spin.getAsString("VALUE_DATE"));
			String mic = spin.getAsString("MIC");
			String isin = spin.getAsString("ISIN");
			String addDefCode = spin.getAsString("ADD_DEF_CODE");
			String mFType = spin.getAsString("MF_TYPE");

			String senderUserType = spin.getAsString("SENDER_TYPE");
			String messageType = KSPConstants.YATIRIM_FONU;
			String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
			spin.put("MSG_TYPE", messageType);
			spin.put("MSG_PURPOSE", messagePurpose);

			// -----------------------------------------
			// Valör tarihi güncel tarihe eşit olmalı
			// ------------------------------------------
			MKKDateTime sysDate = new MKKDateTime(true);
			if (!MKKDateTimeUtil.isEqualsDate(sysDate, valueDate))
				throw new KSPException(ErrorConstants.MB002_errorCode, "ValorTarihi guncel tarihe esit olmalidir");

			// ---------------------------------
			// OR40 Isin geçerlilik kontrolleri
			// ---------------------------------
			SP isinRetSP = MutualFundUtil.validateISIN(isin, mic, senderUserType, messageType, messagePurpose);
			String isinMicOid = isinRetSP.getAsString("ISIN_MIC_OID");
			spin.put("ISIN_MIC_OID", isinMicOid);

			// ---------------------------------
			// OR42 Ektanım geçerlilik kontrolleri
			// ---------------------------------
			SP validateAddDefSP = new SP();
			validateAddDefSP.put("USER_TYPE", senderUserType);
			validateAddDefSP.put("MSG_TYPE", messageType);
			validateAddDefSP.put("MSG_FUNCTION", messagePurpose);
			validateAddDefSP.put("SENDER_RECEIVER", "S");
			validateAddDefSP.put("MBR_ID", ""); // Kullanilmiyor
			validateAddDefSP.put("ADD_DEF_CODE", addDefCode);
			MutualFundUtil.validateAddDefCode(validateAddDefSP);

			SP addDefRetSP = MutualFundUtil.getSecAddDefById(addDefCode);
			String addDefCodeOid = addDefRetSP.getAsString("ADD_DEF_OID");
			spin.put("ADD_DEF_CODE_OID", addDefCodeOid);

			// ----------------------------------------------------
			// Talimat belirlenir
			// ----------------------------------------------------
			String instCodeOid = "";

			if (MutualFundConstants.MF_TYPE_BUY.equals(mFType)) {
				SP instCodeSP = MutualFundUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TEFASP_FON_ALIS);
				instCodeOid = instCodeSP.getAsString("MKK_INST_CODE_OID");
			}
			else if (MutualFundConstants.MF_TYPE_SELL.equals(mFType)) {
				SP instCodeSP = MutualFundUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TEFASP_FON_SATIS);
				instCodeOid = instCodeSP.getAsString("MKK_INST_CODE_OID");
			}
			else if (MutualFundConstants.MF_TYPE_CANCEL.equals(mFType)) {
				SP instCodeSP = MutualFundUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TEFASP_ARACI_KURUM_FON_BLOKAJINDAN_CIKIS_TALIMATI);
				instCodeOid = instCodeSP.getAsString("MKK_INST_CODE_OID");
			}

			spin.put("INST_CODE_OID", instCodeOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return resultSP;
	}

	private static void validateSP(SP spin) throws KSPException {
		try {

			String mic = spin.getAsString("MIC");
			String mbrId = spin.getAsString("SEND_INST_CODE");
			String mbrAccNo = spin.getAsString("SEND_INVS_ACC_NO");
			String subAccCode = spin.getAsString("SEND_INVS_SUB_ACC_NO");
			String rcvMbrId = spin.getAsString("RCV_INST_CODE");
			String rcvMbrAccNo = spin.getAsString("RCV_INVS_ACC_NO");
			String rcvSubAccCode = spin.getAsString("RCV_INVS_SUB_ACC_NO");

			String senderUserType = spin.getAsString("SENDER_TYPE");
			String messageType = KSPConstants.YATIRIM_FONU;
			String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
			spin.put("MSG_TYPE", messageType);
			spin.put("MSG_PURPOSE", messagePurpose);

			// ---------------------------------
			// OR44 Üye geçerlilik kontrolleri
			// ---------------------------------
			SP validateMbrSP = new SP();
			validateMbrSP.put("USER_TYPE", senderUserType);
			validateMbrSP.put("MSG_TYPE", messageType);
			validateMbrSP.put("MSG_FUNCTION", messagePurpose);
			validateMbrSP.put("SEND_OR_RECEIVE", "S");
			validateMbrSP.put("MIC_CODE", mic);
			validateMbrSP.put("MEMBER_ID", mbrId);
			SP mbrRetSP = MutualFundUtil.validateMember(validateMbrSP);
			String sdrMbrIdOid = mbrRetSP.getAsString("MBR_OID");
			spin.put("SDR_MBR_ID_OID", sdrMbrIdOid);

			validateMbrSP.put("MEMBER_ID", rcvMbrId);
			validateMbrSP.put("SEND_OR_RECEIVE", "R");
			mbrRetSP = MutualFundUtil.validateMember(validateMbrSP);
			String rcvMbrIdOid = mbrRetSP.getAsString("MBR_OID");
			spin.put("RCV_MBR_ID_OID", rcvMbrIdOid);

			// ---------------------------------
			// OR46 Hesap geçerlilik kontrolleri
			// ---------------------------------
			SP validateAccSP = new SP();
			validateAccSP.put("USER_TYPE", senderUserType);
			validateAccSP.put("MSG_TYPE", messageType);
			validateAccSP.put("MSG_FUNCTION", messagePurpose);
			validateAccSP.put("SEND_OR_RECEIVE", "S");
			validateAccSP.put("MEMBER_ID", mbrId);
			validateAccSP.put("ACC_NO", mbrAccNo);
			SP accRetSP = MutualFundUtil.validateAccount(validateAccSP);
			String csdAccIdOid = accRetSP.getAsString("ACC_OID");
			spin.put("SDR_CSD_ACC_ID_OID", csdAccIdOid);

			validateAccSP.put("SEND_OR_RECEIVE", "R");
			validateAccSP.put("MEMBER_ID", rcvMbrId);
			validateAccSP.put("ACC_NO", rcvMbrAccNo);
			accRetSP = MutualFundUtil.validateAccount(validateAccSP);
			String rcvCsdAccIdOid = accRetSP.getAsString("ACC_OID");
			spin.put("RCV_CSD_ACC_ID_OID", rcvCsdAccIdOid);

			// ------------------
			// Althesap alınır
			// ------------------
			SP subAccRetSP = MutualFundUtil.call_GET_SUBACCOUNT_FROM_CODE(subAccCode);
			String sdrSubAccCodeOid = subAccRetSP.getAsString("subAccOid");
			spin.put("SDR_SUB_ACC_CODE_OID", sdrSubAccCodeOid);

			// -------------------------
			// Alan althesap bulunur
			// -------------------------
			subAccRetSP = MutualFundUtil.call_GET_SUBACCOUNT_FROM_CODE(rcvSubAccCode);
			String rcvSubAccCodeOid = subAccRetSP.getAsString("subAccOid");
			spin.put("RCV_SUB_ACC_CODE_OID", rcvSubAccCodeOid);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}


	private static boolean isInstructionExists(Date vlEndDate, String msgSeqNo, String instCodeOid, String isinsMicOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select 1 from Instruction where vlEndDate = :vlEndDate and msgSeqNo = :msgSeqNo and instCodeOid = :instCodeOid and isinsMicOid = :isinsMicOid");
			query.setParameter("msgSeqNo", new BigDecimal(msgSeqNo));
			query.setParameter("instCodeOid", instCodeOid);
			query.setParameter("vlEndDate", vlEndDate);
			query.setParameter("isinsMicOid", isinsMicOid);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
}