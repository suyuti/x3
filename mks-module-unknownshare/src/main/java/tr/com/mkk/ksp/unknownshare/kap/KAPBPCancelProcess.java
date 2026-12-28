package tr.com.mkk.ksp.unknownshare.kap;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class KAPBPCancelProcess {
	
	private static final String NOTIF_KEY_ERROR_EXIST  = "Hata var";
	
	/**
	 * ServiceName : KAP4_LOT_CONVERSION_CANCEL_OPERATION
	 * 
	 * KAP icin pay donusumu surec iptal islemi gerceklestirir
	 * 
	 * Kullanilan parametreler : EVENT_ID, SENDER_REFERENCE, MESSAGE_OID, MESSAGE_ID, SENDER_MEMBER
	 * 
	 * @param paramSP
	 * @return returnSP
	 * @throws KSPException
	 * @throws DaoException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.KAP4_LOT_CONVERSION_CANCEL_OPERATION)
	public SP kapLotConversionCancelOperation(SP paramSP) throws KSPException {
		SP spOut = new SP();
		List<AddDefCodeTrans> addDefCodeTransList;
		String kapEventId = paramSP.getAsString(UnknownShareConstants.KAP4_BP_PARAM_KAP_EVENT_ID);
		String errorCode;
		try {
			Session session = HibernateUtil.getSession();
			Query<AddDefCodeTrans> query = session.createQuery("select a from AddDefCodeTrans a where a.kapEventId = :kapEventId");
			query.setParameter("kapEventId", kapEventId);

			addDefCodeTransList = query.list();

			if (addDefCodeTransList.isEmpty())
				throw new KSPException(ErrorConstants.POR05_errorCode, "Güncellenecek kayıt sistemde bulunamamaktadır.");

			for (AddDefCodeTrans addDefCodeTrans : addDefCodeTransList) {
				if (!(addDefCodeTrans.getOpStat().equals(KSPConstants.OP_STAT_ONAY) || addDefCodeTrans.getOpStat().equals(KSPConstants.OP_STAT_GIRIS)))
					UnknownShareUtil.makeNotificationInNewTrx(paramSP, "", NOTIF_KEY_ERROR_EXIST, UnknownShareConstants.KAP4_PURPOSE_ADD_DEF_CODE_TRANS_INSERT_ERROR);

				if (addDefCodeTrans.getOpStat().equals(KSPConstants.OP_STAT_ONAY)) {
					addDefCodeTrans.setOpStat(KSPConstants.OP_STAT_GIRIS);
					EntityUtil.saveOrUpdateEntity(addDefCodeTrans);
					// Bildirim (ANNOUNCEMENT_ID, EVENT_ID, MBR_ID, MBR_TITLE, TRANSFORM_REF_NO)
					paramSP.put(UnknownShareConstants.KAP4_BP_PARAM_TRANSFORM_REF_NO, addDefCodeTrans.getRefNo());
					UnknownShareUtil.makeNotificationInNewTrx(paramSP, ErrorConstants._0000_errorCode, "", UnknownShareConstants.KAP4_PURPOSE_LOT_CONVERSION_CANCEL);
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, paramSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE).concat(" referansi ile iptal islemi yaparken hata alinmistir."), e);
			errorCode = new KSPException(e).getCode();
			UnknownShareUtil.makeNotificationInNewTrx(paramSP, errorCode, NOTIF_KEY_ERROR_EXIST, UnknownShareConstants.KAP4_PURPOSE_ADD_DEF_CODE_TRANS_INSERT_ERROR);
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}