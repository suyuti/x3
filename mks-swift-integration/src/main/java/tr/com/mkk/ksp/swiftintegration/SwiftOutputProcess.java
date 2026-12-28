package tr.com.mkk.ksp.swiftintegration;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.swiftintegration.constants.SwiftConstants;
import tr.com.mkk.ksp.swiftintegration.orm.SwiftOut;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Swift_Integration)
public class SwiftOutputProcess {

	@MksService(serviceName = MksServiceEnum.SWIFT_PROCESS_MESSAGE_FOR_OUTSERVICE)
	public static SP swiftProcessMessageForOutService(SP spin) throws KSPException {

		try {

			Session session = HibernateUtil.getSession();

			SwiftOut so = new SwiftOut();
			so.setMkkSendDate(new MKKDateTime(true).toDateString());
			so.setMkkSendTime(new MKKDateTime().getDateTime());
			so.setMsgState(SwiftConstants.STATE_READY);
			so.setMsgType(new BigDecimal(spin.getAsString("PURPOSE_MSG_TYPE")));
			so.setNotifListOid(spin.getAsString("NOTIF_LIST_OID"));
			so.setRead(new BigDecimal(SwiftConstants.UNREAD));
			so.setSenderBic(spin.getAsString("MSG_SDR_BIC"));
			so.setSendRef(spin.getAsString("MKK_SEND_REF"));
			so.setSwiftProcessRef(spin.getAsString("SWIFT_PROCESS_REF"));
			so.setReceiverBic(spin.getAsString("MSG_RCV_BIC"));
			so.setMsgBodyMX(HibernateUtil.stringToClob(spin.getAsString("MSG_BODY_MX")));
			session.save(so);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, "SwiftOutputProcess_Log swift processrefno :" + spin.getAsString("SWIFT_PROCESS_REF") + " nolu kayıt işlendi.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;

	}

	@RemoteService
	@MksService(serviceName = MksServiceEnum.SWIFT_SEND_OUT_MESSAGE)
	public static SP sendSwiftMessage(SP spin) throws KSPException {

		String swiftMsgBodyMx = "";

		try {

			MkkLogger.log(MkkLevel.INFO, "SwiftOutputProcess_Log swift processrefno :" + spin.getAsString("SWIFT_PROCESS_REF") + " nolu kayıt işlenecek.");

			swiftMsgBodyMx = spin.fillTemplate(new NotificationTemplateModel().findNotificationTemplateBySwiftMessageType(spin.getAsString("SWIFT_MSG_TYPE_CODE")));

			SP soSp = new SP();
			soSp.put("PURPOSE_MSG_TYPE", spin.getAsString("SWIFT_MSG_TYPE"));
			soSp.put("MKK_SEND_REF", spin.getAsString("SEND_REF"));
			soSp.put("SWIFT_PROCESS_REF", spin.getAsString("SWIFT_PROCESS_REF"));
			soSp.put("MSG_RCV_BIC", spin.getAsString("MSG_RCV_BIC"));
			soSp.put("MSG_SDR_BIC", KSPConstants.MKK_SETTL_PLACE_CODE);
			soSp.put("MSG_BODY_MX", swiftMsgBodyMx);
			soSp.put("NOTIF_LIST_OID", "");

			swiftProcessMessageForOutService(soSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

}