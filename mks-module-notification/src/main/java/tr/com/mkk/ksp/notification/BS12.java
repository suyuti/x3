/*
 * Created on Jan 14, 2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.notification;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationTemplate;

/**
 * 
 * @author osenkal
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.Notification)
public class BS12 {

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrder_DELETE_TEMPLATE_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>NOTIFICATION_DELETE_TEMPLATE <br>
	 * <b>Amac: </b>Bildirim sisteminde yapılmış olan bir şablon tanımını silmek
	 * için kullanılır. <br>
	 * <b>Spec: </b>BS12 -
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=14942825 <br>
	 * <b>Input: </b>SP(TEMPLATE_CODE) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_DELETE_TEMPLATE)
	public SP processOrder_DELETE_TEMPLATE(SP spIn) throws KSPException {
		String templateCode = spIn.getAsString("TEMPLATE_CODE");

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			NotificationSimpleTemplate notSimpleTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(templateCode);

			Query<?> query = session.createQuery("select nRule from NotificationRule as nRule where nRule.templateOid=:templateOid");
			query.setParameter("templateOid", notSimpleTemplate.getObjid());

			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.MY16_errorCode, "Şablon kodu bildirim kulları tarafından kullanılmaktadır.");

			NotificationTemplate notTemplate = session.get(NotificationTemplate.class, notSimpleTemplate.getObjid());
			notTemplate.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(notTemplate);
			session.flush();

			session.evict(notTemplate);

			spIn.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrder_NEW_TEMPLATE_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>NOTIFICATION_ADD_TEMPLATE <br>
	 * <b>Amac: </b>Bildirim sisteminde yeni bir şablon tanımı yapmak için
	 * kullanılır. <br>
	 * <b>Spec: </b>BS12 -
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=14942825 <br>
	 * <b>Input: </b>
	 * SP(TEMPLATE_CODE,MSG_TYPE,MSG_FUNCTION,TEMPLATE,TEMPLATE_DESC) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_ADD_TEMPLATE)
	public SP processOrder_NEW_TEMPLATE(SP spIn) throws KSPException {
		String templateCode = spIn.getAsString("TEMPLATE_CODE");
		String msgTypeCode = spIn.getAsString("MSG_TYPE");
		String msgFuncCode = spIn.getAsString("MSG_FUNCTION");
		String templateStr = spIn.getAsString("TEMPLATE");
		String attachTemplate = spIn.getAsString("ATTACH_TEMPLATE");
		String attachType = spIn.getAsString("ATTACH_TYPE");
		String attachFileName = spIn.getAsString("ATTACH_FILE_NAME");
		String templateDesc = spIn.getAsString("TEMPLATE_DESC");
		String renderer = spIn.getAsString("RENDERER_TYPE");
		String language = spIn.getAsString("LANGUAGE");
		String ecasType = spIn.getAsString("ECAS_TYPE");
		String category = spIn.getAsString("CATEGORY");

		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();

			if (new NotificationTemplateModel().findNotificationTemplateByTemplateCode(templateCode) != null)
				throw new KSPException(ErrorConstants.TM77_errorCode, "Şablon Kodu tanımlı olmamalıdır");

			NotificationTemplate notTemplate = new NotificationTemplate();

			String msgFuncOid = "";
			if (!msgFuncCode.trim().equals("")) {
				msgFuncOid = BSUtil.getDefinedMsgFuncOid(msgTypeCode, msgFuncCode);
				if (msgFuncOid == null)
					throw new KSPException(ErrorConstants.MF10_errorCode, "Tanimlamak istediginiz mesaj islevi tanimli degil");
			}

			if (spIn.existsAndNotBlank("ATTACH_TEMPLATE")) {
				try {
					String maxAttachFileSize = CacheUtil.getGeneralParamByKeyCode("NOTIFICATION_ATTACHMENT_MAX_FILE_SIZE_MB", "5").getKeyValue();
					byte[] buf = Base64Util.getBase64Decoder(attachTemplate);
					if (buf.length > (Integer.parseInt(maxAttachFileSize) * 1024L * 1024)) {
						throw new KSPException(ErrorConstants.BS099_errorCode,
								"Bildirim için ekli dosyaların boyutu en çok " + maxAttachFileSize + " MB olabilir!");
					}
					notTemplate.setAttachTemplate(HibernateUtil.byteToBlob(buf));
				}
				catch (Exception e) {
					ExceptionHandler.throwException(e);
				}
			}

			notTemplate.setMsgFunctionOid(msgFuncOid);
			notTemplate.setTemplate(HibernateUtil.stringToClob(templateStr));
			notTemplate.setTemplateDesc(templateDesc);
			notTemplate.setTemplateCode(templateCode);
			notTemplate.setAttachType(attachType);
			notTemplate.setAttachFileName(attachFileName);
			notTemplate.setRendererType(renderer);
			notTemplate.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			notTemplate.setLanguage(language);
			notTemplate.setEcasType(ecasType);
			notTemplate.setCategory(category);
			session.save(notTemplate);
			session.flush();
			session.evict(notTemplate);

			spIn.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		return new SP();
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrder_UPDATE_TEMPLATE_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>NOTIFICATION_UPDATE_TEMPLATE <br>
	 * <b>Amac: </b>Bildirim sisteminde yapilmis olan bir sablon tanimi
	 * guncellemek icin kullanilir. <br>
	 * <b>Spec: </b>BS12 -
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=14942825 <br>
	 * <b>Input: </b>SP(MSG_TYPE,MSG_FUNCTION,TEMPLATE,TEMPLATE_DESC) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>spIn</li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_UPDATE_TEMPLATE)
	public SP processOrder_UPDATE_TEMPLATE(SP spIn) throws KSPException {
		String msgTypeCode = spIn.getAsString("MSG_TYPE");
		String msgFuncCode = spIn.getAsString("MSG_FUNCTION");
		String templateStr = spIn.getAsString("TEMPLATE");
		String templateCode = spIn.getAsString("TEMPLATE_CODE");
		String templateDesc = spIn.getAsString("TEMPLATE_DESC");
		String attachTemplate = spIn.getAsString("ATTACH_TEMPLATE");
		String attachFileName = spIn.getAsString("ATTACH_FILE_NAME");
		String attachType = spIn.getAsString("ATTACH_TYPE");
		String rendererType = spIn.getAsString("RENDERER_TYPE");
		String language = spIn.getAsString("LANGUAGE");
		String ecasType = spIn.getAsString("ECAS_TYPE");
		String category = spIn.getAsString("CATEGORY");

		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();

			NotificationSimpleTemplate notSimpleTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(templateCode);

			String msgFuncOid = "";

			if (!msgFuncCode.trim().equals("")) {
				msgFuncOid = BSUtil.getDefinedMsgFuncOid(msgTypeCode, msgFuncCode);
				if (msgFuncOid == null)
					throw new KSPException(ErrorConstants.MF10_errorCode, "Tanimlamak istediginiz mesaj islevi tanimli degil");
			}

			NotificationTemplate notTemplate = session.get(NotificationTemplate.class, notSimpleTemplate.getObjid());

			if (spIn.existsAndNotBlank("ATTACH_TEMPLATE")) {
				try {
					String maxAttachFileSize = CacheUtil.getGeneralParamByKeyCode("NOTIFICATION_ATTACHMENT_MAX_FILE_SIZE_MB", "5").getKeyValue();
					byte[] buf = Base64Util.getBase64Decoder(attachTemplate);
					if (buf.length > (Integer.parseInt(maxAttachFileSize) * 1024L * 1024)) {
						throw new KSPException(ErrorConstants.BS099_errorCode,
								"Bildirim için ekli dosyaların boyutu en çok " + maxAttachFileSize + " MB olabilir!");
					}
					notTemplate.setAttachTemplate(HibernateUtil.byteToBlob(buf));
				}
				catch (Exception e) {
					ExceptionHandler.throwException(e);
				}
			}

			notTemplate.setMsgFunctionOid(msgFuncOid);
			notTemplate.setTemplate(HibernateUtil.stringToClob(templateStr));
			notTemplate.setAttachType(attachType);
			notTemplate.setAttachFileName(attachFileName);
			notTemplate.setTemplateDesc(templateDesc);
			notTemplate.setRendererType(rendererType);
			notTemplate.setLanguage(language);
			notTemplate.setEcasType(ecasType);
			notTemplate.setCategory(category);
			session.update(notTemplate);
			session.flush();
			session.evict(notTemplate);

			spIn.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spIn;
	}

	/**
	 * <b>Servis adi: </b>NOTIFICATION_TEMPLATE_MODIFICATION_DISPATCHER <br>
	 * <b>Amac: </b>Bildirim sistemi için şablonları değiştirmeye yarar. <br>
	 * <b>Spec: </b>BS12 -
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=14942825 <br>
	 * <b>Input: </b>SP(MODIFICATION_TYPE) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>null</li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP templateModificationDispatcher(SP spin) throws KSPException {

		String ModificationType = spin.getAsString("MODIFICATION_TYPE");
		if (ModificationType.equals("CREATE")) {
			spin.setServiceName(MksServiceEnum.NOTIFICATION_ADD_TEMPLATE);
		}
		else if (ModificationType.equals("UPDATE")) {
			spin.setServiceName(MksServiceEnum.NOTIFICATION_UPDATE_TEMPLATE);
		}
		else if (ModificationType.equals("DELETE")) {
			spin.setServiceName(MksServiceEnum.NOTIFICATION_DELETE_TEMPLATE);
		}

		ServiceExecuter.executeInNewTx(spin);

		return null;
	}
}