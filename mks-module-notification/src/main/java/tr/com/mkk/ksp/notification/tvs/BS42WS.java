/*
 * Created on 26.Ağu.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.notification.tvs;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument;

public class BS42WS {
	public static SP processMessage(SP spIn) throws KSPException {
		String msgXml = spIn.getAsString("XML");
		tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage msg = ((NotificationDefaultMessageDocument) Tools
				.unmarshal(msgXml)).getNotificationDefaultMessage();

		tr.com.mkk.ksp.notification.message.bs.v0005.NotificationDefaultMessageDocument.NotificationDefaultMessage.MemberTestMessage testBody = null;
		if (msg.isSetMemberTestMessage())
			testBody = msg.getMemberTestMessage();

		String mesDet = null;
		if (testBody != null) {
			if (testBody.getMessage() != null)
				mesDet = testBody.getMessage().toString();
		}

		String prepDate = msg.getRootMsg().getPreperationDate().toString();

		SP spOut = null;
		String version = "";

		if (msg.getRootMsg().getVersion() != null)
			version = msg.getRootMsg().getVersion().toString();

		spIn.put("VERSION", version);
		try {
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_BS42_CONTROL_TEST_MESSAGE);
			spIn.put("ORDER_INDEX", "0");
			spIn.put("SENDER", msg.getRootMsg().getSender().toString());
			spIn.put("SENDER_MEMBER", msg.getRootMsg().getSenderMember().toString());
			spIn.put("RECEIVER", msg.getRootMsg().getReceiver().toString());
			spIn.put("SENDER_REFERENCE", msg.getRootMsg().getSenderReference().toString());

			spIn.put("PREP_DATE", prepDate);

			spIn.put("MSG_TYPE_CODE", msg.getRootMsg().getType().toString());
			spIn.put("MSG_FUNCTION_CODE", msg.getRootMsg().getFunction().toString());

			spIn.put("MESSAGE", mesDet);

			spOut = ServiceExecuter.executeInNewTx(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}
