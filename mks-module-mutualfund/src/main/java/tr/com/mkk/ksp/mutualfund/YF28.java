package tr.com.mkk.ksp.mutualfund;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundTefaspBlockage;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MutualFund)
public class YF28 {

	@MksService(serviceName = MksServiceEnum.YF_TEFASP_PUT_BLOCKAGE)
	public SP tefaspPutBlockage(SP spin) throws KSPException {
		Session session = null;

		String orderNo = spin.getAsString("ORDER_NO");
		String orderIndex = spin.getAsString("ORDER_INDEX");
		MKKDateTime valueDate = new MKKDateTime(spin.getAsString("VALUE_DATE"));
		String mbrId = spin.getAsString("MBR_ID");
		String mbrAccNo = spin.getAsString("MBR_ACC_NO");
		String subAccCode = spin.getAsString("SUB_ACC_CODE");
		String mic = spin.getAsString("MIC");
		String isin = spin.getAsString("ISIN");
		String addDefCode = spin.getAsString("ADD_DEF_CODE");
		BigDecimal amount = new BigDecimal(spin.getAsString("AMOUNT"));
		String msgIdOid = spin.getAsString("MESSAGE_OID");
		String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
		try {
			session = HibernateUtil.getSession();

			// -----------------------------------------
			// Valör tarihi güncel tarihe eşit olmalı
			// ------------------------------------------
			MKKDateTime sysDate = new MKKDateTime(true);
			if (!MKKDateTimeUtil.isEqualsDate(sysDate, valueDate))
				throw new KSPException(ErrorConstants.MB002_errorCode, "ValorTarihi guncel tarihe esit olmalidir");

			String mbrIdOid = spin.getAsString("MBR_ID_OID");
			String csdAccIdOid = spin.getAsString("CSD_ACC_OID");
			String isinMicOid = spin.getAsString("ISIN_MIC_OID");
			String addDefCodeOid = spin.getAsString("ADD_DEF_OID");
			String subAccCodeOid = spin.getAsString("SUB_ACC_OID");

			// ----------------------------------------------------------------
			// Hatasız kayıtlar için MFUND_TEFASP_BLOCKAGES kaydı oluşturulur
			// ----------------------------------------------------------------
			MfundTefaspBlockage mFundTefaspBlockage = new MfundTefaspBlockage();
			mFundTefaspBlockage.setValueDate(valueDate.toString());
			mFundTefaspBlockage.setCsdAccIdOid(csdAccIdOid);
			mFundTefaspBlockage.setMsgIdOid(msgIdOid);
			session.save(mFundTefaspBlockage);

			String instCodeOid = "";
			// ----------------------------------------------------
			// Aracı kurum için fon blokajı alma talimatı çekilir
			// ----------------------------------------------------
			if (KSPConstants.PURPOSE_TEFASP_PUT_BLOCKAGE.equals(messagePurpose)) {
				SP instCodeSP = MutualFundUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TEFASP_ARACI_KURUM_FON_BLOKAJINA_ALMA_TALIMATI);
				instCodeOid = instCodeSP.getAsString("MKK_INST_CODE_OID");
			}
			else {
				// ------------------------------------------------
				// Kurucu için fon blokajı alma talimatı çekilir
				// ------------------------------------------------
				SP instCodeSP = MutualFundUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TEFASP_KURUCU_FON_BLOKAJINA_ALMA_TALIMATI);
				instCodeOid = instCodeSP.getAsString("MKK_INST_CODE_OID");
			}

			// -------------------------
			// Alan althesap bulunur
			// -------------------------
			SP toSubAccCodeRetSP = MutualFundUtil.call_GET_SUBACCOUNT_FROM_CODE(KSPConstants.TEFASP_ISLEM_BLOKAJ);
			String toSubAccCodeOid = toSubAccCodeRetSP.getAsString("subAccOid");

			MkkLogger.log(MkkLevel.INFO, "Olusturulacak talimat: UYE:\"" + mbrId + "\" - HESAP:\"" + mbrAccNo + "\" - FROM_ALTHESAP:\"" + subAccCode
					+ "\" - TO_ALTHESAP:\"" + KSPConstants.TEFASP_ISLEM_BLOKAJ + "\" - MIC:\"" + mic +
					"\" - ISIN:\"" + isin + "\" - EKTANIM:\"" + addDefCode + "\" - MIKTAR:\"" + amount + "\")");

			// -----------------------
			// Talimat oluşturulur
			// -----------------------
			SP newInstSP = new SP();
			newInstSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			newInstSP.put("MKK_INST_ID", MutualFundUtil.getInstructionId());
			newInstSP.put("MKK_INST_SEQ_NO", orderNo);
			newInstSP.put("MKK_INST_CODE_OID", instCodeOid);

			newInstSP.put("MKK_INST_FROM_MEMBER_OID", mbrIdOid);
			newInstSP.put("MKK_INST_TO_MEMBER_OID", mbrIdOid);
			newInstSP.put("MKK_INST_FROM_ACC_OID", csdAccIdOid);
			newInstSP.put("MKK_INST_TO_ACC_OID", csdAccIdOid);
			newInstSP.put("MKK_INST_FROM_SUB_OID", subAccCodeOid);
			newInstSP.put("MKK_INST_TO_SUB_OID", toSubAccCodeOid);
			newInstSP.put("MKK_INST_ISINMIC_OID", isinMicOid);
			newInstSP.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
			newInstSP.put("MKK_INST_AMOUNT", amount);
			newInstSP.put("MKK_INST_REMAINDER", amount);

			newInstSP.put("MKK_INST_DATE", valueDate.toString());
			newInstSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			newInstSP.put("MKK_INST_START_DATE", valueDate.toString());
			newInstSP.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
			newInstSP.put("MKK_INST_END_DATE", valueDate.toString());
			newInstSP.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);

			newInstSP.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			newInstSP.put("MKK_INST_PIECED", MutualFundConstants.N_FLAG);
			newInstSP.put("MKK_INST_PRIORITY", new BigDecimal(50));
			newInstSP.put("MKK_INST_CSD_PRIORITY", new BigDecimal(1));
			newInstSP.put("MKK_INST_MSG_ID_OID", msgIdOid);
			newInstSP.put("MKK_INST_MSG_SEQ_NO", orderIndex);
			ServiceExecuter.execute(newInstSP);

			session.flush();

			MutualFundUtil.makeNotification(spin, orderIndex, ErrorConstants._0000_errorCode,
					KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			MutualFundUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, orderIndex, new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spin;
	}

}