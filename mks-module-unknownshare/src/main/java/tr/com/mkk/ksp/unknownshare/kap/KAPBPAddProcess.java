package tr.com.mkk.ksp.unknownshare.kap;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;

@Component(name = MksComponent.UnknownShare)
public class KAPBPAddProcess {

	/**
	 * KAP4_LOT_CONVERSION_ADD_OPERATION
	 * 
	 * @param paramSP
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAP4_LOT_CONVERSION_ADD_OPERATION)
	public SP kapLotConersionAddOperation(SP paramSP) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			AddDefCodeTrans adcTrans = new AddDefCodeTrans();
			adcTrans.setMsgIdOid(paramSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			adcTrans.setMsgSeqNo(paramSP.get(KSPConstants.KAP_GENERAL_FIELD_MSG_SEQ_NO).toBigDecimal());
			adcTrans.setIsinMicOid(paramSP.getAsStringNotFound(UnknownShareConstants.KAP4_BP_PARAM_ISIN_MIC_OID));
			adcTrans.setOldIsinMicOid(paramSP.getAsStringNotFound(UnknownShareConstants.KAP4_BP_PARAM_OLD_ISIN_MIC_OID));
			adcTrans.setTransformDate(paramSP.getAsString(UnknownShareConstants.KAP4_BP_PARAM_TRANSFORM_DATE));
			adcTrans.setRefNo(new BigDecimal(UnknownShareUtil.getRefNo("SEQ_UNKNOWN_REF_NO")));
			adcTrans.setTalimatKodu(UnknownShareConstants.INST_MAKBC_MAKBG);
			adcTrans.setKapEventId(paramSP.getAsString(UnknownShareConstants.KAP4_BP_PARAM_KAP_EVENT_ID));
			adcTrans.setSource(UnknownShareConstants.KAYNAK_BIY);
			adcTrans.setOpStat(KSPConstants.OP_STAT_GIRIS);
			session.save(adcTrans);
			session.flush();

			// Bildirim (ANNOUNCEMENT_ID, EVENT_ID, MBR_ID, MBR_TITLE, TRANSFORM_REF_NO)
			paramSP.put(UnknownShareConstants.KAP4_BP_PARAM_TRANSFORM_REF_NO, adcTrans.getRefNo());
			UnknownShareUtil.makeNotificationInNewTrx(paramSP, ErrorConstants._0000_errorCode, "", UnknownShareConstants.KAP4_PURPOSE_LOT_CONVERSION_NEW);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}