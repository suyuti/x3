/*
 * Created on 26.Ağu.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.notification;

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
import tr.com.mkk.ksp.notification.internal.BSUtil;

/**
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Notification)
public class BS42 {
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_BS42_CONTROL_TEST_MESSAGE)
	public SP processOrder(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String sender = spIn.getAsString("SENDER");
			String senderMember = spIn.getAsString("SENDER_MEMBER");
			String msgTypeCode = spIn.getAsString("MSG_TYPE_CODE");
			String msgFuncCode = spIn.getAsString("MSG_FUNCTION_CODE");
			String prepDate = spIn.getAsString("PREP_DATE");
			String msgFuncOid = "";
			String mbrOid = BSUtil.getMemberOidFromId(senderMember);
			spIn.put("SENDER_MEMBER_OID", mbrOid);

			SP message = new SP();
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", sender);
			message.put("MSG_TYPE", KSPConstants.BILDIRIM);
			message.put("MSG_PURPOSE", msgFuncCode);
			message.put("MBR_ID_OID", mbrOid);
			message = ServiceExecuter.executeInNewTx(message);

			if (!message.existsKey("AUTH_ID_OID"))
				throw new KSPException(ErrorConstants.MY19_errorCode,
						"mesajı gönderen kullanıcının belirtilen üyede o mesaj ve işlevi için yetkisi olması lazımdır.");

			if (msgFuncCode != null && !msgFuncCode.equals("") && msgTypeCode != null && !msgTypeCode.equals("")) {
				msgFuncOid = BSUtil.getDefinedMsgFuncOid(msgTypeCode, msgFuncCode);

				if (msgFuncOid == null || msgFuncOid.equals(""))
					throw new KSPException("Mesaj tipi ve işlevi sistemde tanımlı olmalıdır.");
			}
			else
				if (msgTypeCode != null && !msgTypeCode.equals("") && (msgFuncCode == null || msgFuncCode.equals("")))
				throw new KSPException("Mesaj İşlevi Eksik");
			else
					if ((msgTypeCode == null || msgTypeCode.equals("")) && msgFuncCode != null && !msgFuncCode.equals(""))
				throw new KSPException("Mesaj Tipi Eksik");

			MKKDateTime preparationDate = new MKKDateTime(prepDate);
			if (!MKKDateTimeUtil.isEqualsDate(preparationDate, new MKKDateTime(true))) {
				spIn.put("ORDER_INDEX", "1");
				spIn.put("ERROR_CODE", ErrorConstants.T028_errorCode);
				spIn.put("ERROR_DETAILS", "Tarih güncel tarihe eşit olmalıdır.");
				BSUtil.makeNotification(spIn);
			}
			else {
				spIn.put("ORDER_INDEX", "1");
				spIn.put("ERROR_CODE", ErrorConstants._0000_errorCode);
				spIn.put("ERROR_DETAILS", "İşlem başarılı şekilde gerçekleşmiştir.");
				BSUtil.makeNotification(spIn);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}