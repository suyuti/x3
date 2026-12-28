package tr.com.mkk.ksp.unknownshare.kap;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;

@Component(name = MksComponent.UnknownShare)
public class KAPBPUpdateProcess {
	/**
	 * KAP4_LOT_CONVERSION_UPDATE_OPERATION
	 * 
	 * @param paramSP
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAP4_LOT_CONVERSION_UPDATE_OPERATION)
	public SP kapLotConersionUpdateOperation(SP paramSP) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			AddDefCodeTrans adcTrans = session.get(AddDefCodeTrans.class, paramSP.getAsString(UnknownShareConstants.KAP4_BP_PARAM_ADD_DEF_CODE_TRANS_OID));
			adcTrans.setIsinMicOid(paramSP.getAsStringNotFound(UnknownShareConstants.KAP4_BP_PARAM_ISIN_MIC_OID));

			if (paramSP.existsAndNotEmpty(UnknownShareConstants.KAP4_BP_PARAM_TRANSFORM_DATE))
				adcTrans.setTransformDate(paramSP.getAsString(UnknownShareConstants.KAP4_BP_PARAM_TRANSFORM_DATE));

			adcTrans.setOpStat(KSPConstants.OP_STAT_GIRIS);
			session.update(adcTrans);
			session.flush();

			// Bildirim (ANNOUNCEMENT_ID, EVENT_ID, MBR_ID, MBR_TITLE, TRANSFORM_REF_NO)
			paramSP.put(UnknownShareConstants.KAP4_BP_PARAM_TRANSFORM_REF_NO, adcTrans.getRefNo());
			UnknownShareUtil.makeNotificationInNewTrx(paramSP, ErrorConstants._0000_errorCode, "", UnknownShareConstants.KAP4_PURPOSE_LOT_CONVERSION_UPDATE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}