package tr.com.mkk.ksp.common;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.orm.MessageDetail;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Common)
public class MessageDetailUtil {

	/**
	 * Mesaj Detaylarının oluşturulmasını sağlar. MESSAGE_DETAIL tablosuna kayıt atar. CSV dosyalarının işlenmesi esnasında sonuc bilgi tutmayı sağlar
	 * 
	 * @param inSp (MESSAGE_OID, MSG_SEQ_NO, MESSAGE_DETAIL, ERROR_CODE)
	 * @return SP empty SP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.COMMON_CREATE_MESSAGE_DETAIL)
	public SP createMessageDetails(SP inSp) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			validateField(inSp, "MESSAGE_OID");
			validateField(inSp, "MSG_SEQ_NO");
			validateField(inSp, "MESSAGE_DETAIL");
			
			boolean isUpdate = inSp.get("IS_MESSAGE_DETAIL_UPDATE").toBoolean();

			String msgIdOid = inSp.get("MESSAGE_OID").toString();
			long msgSeqNo = Long.parseLong(inSp.get("MSG_SEQ_NO").toString());
			String msgDetail = StringUtils.trim(inSp.get("MESSAGE_DETAIL").toString());
			ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(inSp.get("ERROR_CODE").toString());
			if (errorCode == null)
				errorCode = new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS3_errorCode);

			MessageDetail messageDetail = null;
			
			if(isUpdate) {
				Query<MessageDetail> query = session.createQuery("select md from MessageDetail md where md.msgIdOid = :msgIdOid and md.msgSeqNo = :msgSeqNo ");
				query.setParameter("msgIdOid", msgIdOid);
				query.setParameter("msgSeqNo", msgSeqNo);
				List<MessageDetail> list = query.list();
				if(!list.isEmpty())
					messageDetail = list.get(0);
				else
					messageDetail = new MessageDetail();
			}
			else 
				messageDetail = new MessageDetail();
			
			messageDetail.setMsgIdOid(msgIdOid);
			messageDetail.setMessageDetail(HibernateUtil.stringToClob(msgDetail));
			messageDetail.setMsgSeqNo(msgSeqNo);
			messageDetail.setErrorCodeOid(errorCode.getObjid());
			if (inSp.existsAndNotEmpty("DYNAMIC_ERROR_MESSAGE"))
				messageDetail.setDynamicErrorMessage(inSp.getAsString("DYNAMIC_ERROR_MESSAGE"));

			if (inSp.existsAndNotEmpty("ERROR_STACK_TRACE"))
				messageDetail.setErrorStackTrace(HibernateUtil.stringToClob(inSp.getAsString("ERROR_STACK_TRACE")));

			if (inSp.existsAndNotEmpty("RETURN_MESSAGE"))
				messageDetail.setReturnMessage(HibernateUtil.stringToClob(inSp.getAsString("RETURN_MESSAGE")));

			session.save(messageDetail);
			session.flush();
			HibernateUtil.evict(messageDetail);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Yeni bir transaction veya aynı transaction ile mesaj detayını oluşturur COMMON_CREATE_MESSAGE_DETAIL servisini çağırır.
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param messageDetail
	 * @param errorCode
	 * @param withNewTransaction
	 */
	public static void createMessageDetail(String msgOid, String msgSeqNo, String messageDetail, String errorCode, boolean withNewTransaction)
			throws KSPException {
		createMessageDetail(msgOid, msgSeqNo, messageDetail, errorCode, null, withNewTransaction,false);
	}
	
	/**
	 * Yeni bir transaction veya aynı transaction ile mesaj detayını günceller COMMON_CREATE_MESSAGE_DETAIL servisini çağırır.
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param messageDetail
	 * @param errorCode
	 * @param withNewTransaction
	 */
	public static void updateMessageDetail(String msgOid, String msgSeqNo, String messageDetail, String errorCode, boolean withNewTransaction)
			throws KSPException {
		createMessageDetail(msgOid, msgSeqNo, messageDetail, errorCode, null, withNewTransaction,true);
	}	

	/**
	 * Yeni bir transaction veya aynı transaction ile mesaj detayını oluşturur COMMON_CREATE_MESSAGE_DETAIL servisini çağırır.
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param messageDetail
	 * @param e log atılmasını gerektiren hata. Eğer hata olmayan bir durum için log atılıyorsa <tt>null</tt> gönderilir.
	 * @param withNewTransaction
	 */
	public static void createMessageDetail(String msgOid, String msgSeqNo, String messageDetail, Exception e, boolean withNewTransaction)
			throws KSPException {
		createMessageDetail(msgOid, msgSeqNo, messageDetail, null, e, withNewTransaction,false);
	}

	/**
	 * Yeni bir transaction veya aynı transaction ile mesaj detayını oluşturur COMMON_CREATE_MESSAGE_DETAIL servisini çağırır.
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param messageDetail
	 * @param e log atılmasını gerektiren hata. Eğer hata olmayan bir durum için log atılıyorsa <tt>null</tt> gönderilir.
	 * @param withNewTransaction
	 * @param returnMessage
	 */
	public static void createMessageDetail(String msgOid, String msgSeqNo, String messageDetail, Exception e, boolean withNewTransaction, String returnMessage)
	        throws KSPException {
		createMessageDetail(msgOid, msgSeqNo, messageDetail, null, e, withNewTransaction, false, returnMessage);
	}

	/**
	 * Yeni bir transaction ile mesaj detayını oluşturur COMMON_CREATE_MESSAGE_DETAIL servisini çağırır.
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param messageDetail
	 * @param e log atılmasını gerektiren hata. Eğer hata olmayan bir durum için log atılıyorsa <tt>null</tt> gönderilir.
	 */
	public static void createMessageDetailWithNewTrx(String msgOid, String msgSeqNo, String messageDetail, Exception e) throws KSPException {
		createMessageDetail(msgOid, msgSeqNo, messageDetail, e, true);
	}

	public static void createMessageDetailWithTx(String msgOid, String msgSeqNo, String messageDetail, Exception e) throws KSPException {
		createMessageDetail(msgOid, msgSeqNo, messageDetail, e, false);
	}

	/**
	 * Mesaj Detayi olusturan ortak util metot COMMON_CREATE_MESSAGE_DETAIL servisini çağırır.
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param messageDetail
	 * @param errorCode
	 * @param e log atılmasını gerektiren hata. Eğer hata olmayan bir durum için log atılıyorsa <tt>null</tt> gönderilir.
	 * @param withNewTransaction
	 */
	private static void createMessageDetail(String msgOid, String msgSeqNo, String messageDetail, String errorCode, Exception e,
	        boolean withNewTransaction, boolean isUpdate) throws KSPException {
		createMessageDetail(msgOid, msgSeqNo, messageDetail, errorCode, e, withNewTransaction, isUpdate, null);
	}

	/**
	 * Mesaj Detayi olusturan ortak util metot COMMON_CREATE_MESSAGE_DETAIL servisini çağırır.
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param messageDetail
	 * @param errorCode
	 * @param e log atılmasını gerektiren hata. Eğer hata olmayan bir durum için log atılıyorsa <tt>null</tt> gönderilir.
	 * @param withNewTransaction
	 * @param isUpdate
	 * @param returnMessage
	 */
	private static void createMessageDetail(String msgOid, String msgSeqNo, String messageDetail, String errorCode, Exception e,
	        boolean withNewTransaction, boolean isUpdate, String returnMessage) throws KSPException {
		String exceptionDetail = "";
		String dynamicErrorMsg = "";
		if (StringUtils.isEmpty(errorCode)) {
			if (null == e) {
				errorCode = ErrorConstants._0000_errorCode;
			}
			else if (e instanceof KSPException) {
				KSPException kspException;
				if (e.getCause() instanceof KSPException)
					kspException = (KSPException) e.getCause();
				else
					kspException = ((KSPException) e);

				errorCode = kspException.getCode();
				if (kspException.hasDynamicMessage())
					dynamicErrorMsg = kspException.getMessage();

				if (StringUtils.equals(ErrorConstants.SYS0_errorCode, errorCode))
					exceptionDetail = exceptionTraceToString(e);
				else
					exceptionDetail = e.getMessage();
			}
			else {
				errorCode = ErrorConstants.SYS0_errorCode;
				exceptionDetail = exceptionTraceToString(e);
			}
		}

		SP spin = new SP();
		spin.put("MESSAGE_OID", msgOid);
		spin.put("MSG_SEQ_NO", msgSeqNo);
		spin.put("MESSAGE_DETAIL", messageDetail);
		spin.put("ERROR_CODE", errorCode);
		spin.put("DYNAMIC_ERROR_MESSAGE", dynamicErrorMsg);
		spin.put("ERROR_STACK_TRACE", exceptionDetail);
		spin.put("IS_MESSAGE_DETAIL_UPDATE", isUpdate);
		spin.put("RETURN_MESSAGE", returnMessage);

		spin.setServiceName(MksServiceEnum.COMMON_CREATE_MESSAGE_DETAIL);

		try {
			if (withNewTransaction)
				ServiceExecuter.executeInNewTx(spin);
			else
				ServiceExecuter.execute(spin);

		}
		catch (Throwable ex) {
			ExceptionHandler.throwException(ex);
		}
	}

	private static void validateField(SP spin, String key) throws KSPException, CSException {
		if (!spin.existsAndNotEmpty(key))
			ExceptionHandler.throwCSException("[" + key + "] bilgisi dolu olmalıdır.");
	}

	private static String exceptionTraceToString(Throwable e) {
		try (StringWriter sw = new StringWriter()) {
			e.printStackTrace(new PrintWriter(sw));
			return sw.toString();
		}
		catch (Exception e2) {
			MkkLogger.log(MkkLevel.WARN, null, e2);
		}

		return "";
	}
}