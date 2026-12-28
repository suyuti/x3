/*
 * Created on 26.Ağu.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.notification;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.orm.NotificationList;

/**
 * @author vdogan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Notification)
public class BS40 {

	/**
	 * <b>Servis adi: </b>NOTIFICATION_BS40_CONFIRM_MESSAGE <br>
	 * <b>Amac: </b>TEYİT GÖNDERME MESAJI İŞLEVİNİ SAĞLAR <br>
	 * <b>Spec: </b>BS40 - https://confluence.mkk.com.tr/pages/viewpage.action?pageId=14942864 <br>
	 * <b>Input: </b> SP(SENDER,SENDER_MEMBER,SENDER_REFERENCE,MSG_TYPE_CODE,MSG_FUNCTION_CODE, PREP_DATE,NOTIF_LIST_REF_NO,MESSAGE_ID) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>spOut</li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_BS40_CONFIRM_MESSAGE)
	public SP processOrder(SP spIn) throws KSPException {
		Session session = null;
		Iterator it = null;
		Iterator it_e = null;
		SP spOut = new SP();
		try {
			String sender = spIn.getAsString("SENDER");
			String senderMember = spIn.getAsString("SENDER_MEMBER");
			String senderReference = spIn.getAsString("SENDER_REFERENCE");
			String msgTypeCode = spIn.getAsString("MSG_TYPE_CODE");
			String msgFuncCode = spIn.getAsString("MSG_FUNCTION_CODE");
			String prepDate = spIn.getAsString("PREP_DATE");
			BigDecimal notifListRefNo = spIn.get("NOTIF_LIST_REF_NO").toBigDecimal();
			String msgFuncOid = "";
			String mbrOid = BSUtil.getMemberOidFromId(senderMember);
			spIn.put("SENDER_MEMBER_OID", mbrOid);

			String msgId = spIn.getAsString("MESSAGE_ID");
			spIn.put("SENDER_REFERENCE", senderReference);

			SP message = new SP();
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", sender);
			message.put("MSG_TYPE", KSPConstants.BILDIRIM);
			message.put("MSG_PURPOSE", BSConstants.PURPOSE_CONFIRM_MESSAGE_DELIVERY);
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
			else if (msgTypeCode != null && !msgTypeCode.equals("") && (msgFuncCode == null || msgFuncCode.equals("")))
				throw new KSPException("Mesaj İşlevi Eksik");
			else if ((msgTypeCode == null || msgTypeCode.equals("")) && msgFuncCode != null && !msgFuncCode.equals(""))
				throw new KSPException("Mesaj Tipi Eksik");

			MKKDateTime preparationDate = new MKKDateTime(prepDate);
			if (!MKKDateTimeUtil.isEqualsDate(preparationDate, new MKKDateTime(true))) {
				spIn.put("ORDER_INDEX", "1");
				spIn.put("ERROR_CODE", ErrorConstants.T028_errorCode);
				spIn.put("ERROR_DETAILS", "Tarih güncel tarihe eşit olmalıdır.");
				BSUtil.makeNotification(spIn);
			}
			else {
				session = HibernateUtil.getSession();

				ErrorCode err = new ErrorCodeModel().findByErrorCode(spIn.getAsString("ERROR_CODE"));
				String errCodeOid = err.getObjid();

				Query<?> query = session.createQuery("select nl " +
						"from NotificationList nl " +
						"where nl.notifListRefNo=:notifListRefNo");

				query.setParameter("notifListRefNo", notifListRefNo);
				it = query.iterate();
				if (!it.hasNext()) {
					spIn.put("ORDER_INDEX", "1");
					spIn.put("ERROR_CODE", ErrorConstants.TM448_errorCode);
					spIn.put("ERROR_DETAILS", "MKKSenderRef Bildirim Yapılacaklar Listesinde tanımlı olmalıdır.");
					BSUtil.makeNotification(spIn);

					SP mesSp = new SP();
					mesSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE);
					mesSp.put("MESSAGE_ID", msgId);
					mesSp.put("ERROR_CODE_OID", errCodeOid);
					mesSp = ServiceExecuter.execute(mesSp);
				}
				else {
					SP mesSp = new SP();
					mesSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
					mesSp.put("MESSAGE_ID", msgId);
					mesSp = ServiceExecuter.execute(mesSp);

					NotificationList notList = (NotificationList) it.next();
					notList.setConfirmMsgIdOid(mesSp.getAsString("MESSAGE_OID"));
					notList.setConfirmErrorCodeOid(errCodeOid);
					notList.setConfirmTime(new MKKDateTime().getDateTime());
					session.update(notList);
					session.flush();

					if (!spIn.getAsString("ERROR_CODE").equals(ErrorConstants._0000_errorCode)) {
						spIn.put("ORDER_INDEX", "1");
						spIn.put("ERROR_CODE", spIn.getAsString("ERROR_CODE"));
						spIn.put("ERROR_DETAILS", "");
						BSUtil.makeNotification(spIn);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(it_e);

		}
		return spOut;
	}
}