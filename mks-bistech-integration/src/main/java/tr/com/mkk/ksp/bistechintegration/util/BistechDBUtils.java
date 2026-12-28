package tr.com.mkk.ksp.bistechintegration.util;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.Calendar;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.bistech.orm.BistechMessages;
import tr.com.mkk.ksp.bistechintegration.constants.BistechConstants;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.BistechIntegration)
public class BistechDBUtils {

	public static String saveMQMessage(String msg, String validationResult) throws KSPException {
		return saveBistechMessage(msg, null, null, validationResult);
	}

	public static String saveFTPMessage(String msg, String fileName, String purpose) throws KSPException {
		return saveBistechMessage(msg, fileName, purpose, null);
	}

	@MksService(serviceName = MksServiceEnum.BISTECH_PROCESS_UPLOAD_FILE)
	public static SP saveFTPMessage(SP spin) throws KSPException {
		try {
			Charset charset = Charset.forName("UTF-8");
			CharsetDecoder decoder = charset.newDecoder();
			ByteBuffer srcBuffer = ByteBuffer.wrap(Base64Util.getBase64Decoder(spin.getAsString("FILE_TEXT")));
			CharBuffer resBuffer = decoder.decode(srcBuffer);
			StringBuilder msg = new StringBuilder(resBuffer);

			saveFTPMessage(msg.toString(), spin.getAsString("FILE_NAME"), CacheHelper.getCacheByOid(spin.getAsString("PURPOSE_OID"), MsgFunction.class).getMsgFunction());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static boolean isFTPFileExist(String fileName) throws KSPException {
		if (StringUtils.isEmpty(fileName))
			return false;

		Session session;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select count(*) from BistechMessages where fileName = :fileName and msgState <> 'E'");
			query.setParameter("fileName", fileName);

			return ((Long) query.iterate().next()) > 0;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	private static String saveBistechMessage(String msg, String fileName, String purpose, String validationResult) throws KSPException {
		Session session;
		String senderRef = "";
		if (!StringUtils.isEmpty(msg))
			msg = msg.trim();

		try {
			session = HibernateUtil.getSession();
			senderRef = getSenderReference();
			BistechMessages newMessage = new BistechMessages();
			newMessage.setSenderReference(senderRef);
			if (!StringUtils.isEmpty(fileName))
				newMessage.setFileName(fileName);

			newMessage.setMsgLob(HibernateUtil.stringToClob(msg));
			newMessage.setMsgRcvTime(Calendar.getInstance().getTime());
			newMessage.setMsgFuncOid(purpose != null && new MsgFunctionModel().findByMsgFunction(purpose) != null ? new MsgFunctionModel().findByMsgFunction(purpose).getObjid() : "");

			if (!StringUtils.isEmpty(validationResult)) {
				newMessage.setValidationResult(HibernateUtil.stringToClob(validationResult));
				newMessage.setMsgState(BistechConstants.BISTECH_MESSAGE_STATE_INVALID);
			}
			else {
				newMessage.setMsgState(BistechConstants.BISTECH_MESSAGE_STATE_READY);
			}

			session.save(newMessage);
			session.flush();

			String logMsg = "";
			if (!StringUtils.isEmpty(fileName))
				logMsg = fileName.concat(" isimli dosya veritabanına kaydedilmiştir.");
			else {
				logMsg = senderRef.concat(" referansli mesaj veritabanına kaydedilmiştir.");
				if (!StringUtils.isEmpty(validationResult))
					logMsg += " Validasyon hatasi bulunmaktadir !! ";
			}

			MkkLogger.log(MkkLevel.INFO, logMsg);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return senderRef;
	}

	private static String getSenderReference() throws Exception {
		return BistechConstants.BISTECH_SENDER_REF_PREFIX.concat(HibernateUtil.sequenceGenerator(BistechConstants.SEQUENCE_BISTECH_SENDER_REFERENCE));
	}
}