package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_APPROVE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_CANCEL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_ENTER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.InvTradeTransform;

@Component(name = MksComponent.UnknownShare)
public class BP72 {

	@MksService(serviceName = MksServiceEnum.BP72_TRADE_TRANSFORM_FIRST_ACCEPT)
	public SP executeFirstAccept(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String transformOid = spIn.getAsString(PARAM_KEY_OBJID);
			String messageOid   = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			InvTradeTransform tradeTransform = session.get(InvTradeTransform.class, transformOid);
			if(tradeTransform == null || !tradeTransform.getOpStat().equals(BP_ENTER))
				throw new KSPException(ErrorConstants.BP102_errorCode, "Onaylanacak veya İptal edilecek kaydın durum kodu GR-Giriş olmalıdır.");
			
			tradeTransform.setOpStat(BP_APPROVE);
			tradeTransform.setAcceptCancelMsgOid(messageOid);
			
			session.update(tradeTransform);
			session.flush();
			
			spIn.put(PARAM_KEY_MBR_ID , tradeTransform.getMember().getMbrId());
			spIn.put(PARAM_KEY_ACC_NO , tradeTransform.getAccount().getAccsInMbrs().getMbrAccNo());
			UnknownShareUtil.callNotificationInNewTx(spIn, "1", ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}
	
	@MksService(serviceName = MksServiceEnum.BP72_TRADE_TRANSFORM_CANCEL)
	public SP executeCancel(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String transformOid = spIn.getAsString(PARAM_KEY_OBJID);
			String messageOid   = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			InvTradeTransform tradeTransform = session.get(InvTradeTransform.class, transformOid);
			if(tradeTransform == null || !tradeTransform.getOpStat().equals(BP_ENTER))
				throw new KSPException(ErrorConstants.BP102_errorCode, "Onaylanacak veya İptal edilecek kaydın durum kodu GR-Giriş olmalıdır.");
			
			tradeTransform.setOpStat(BP_CANCEL);
			tradeTransform.setAcceptCancelMsgOid(messageOid);
			
			session.update(tradeTransform);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}
}