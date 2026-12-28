/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.notification;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.query.Query;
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
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.orm.NotifMbrMailAddress;

@Component(name = MksComponent.Notification)
public class BS11 {

	/**
	 * <b>Servis adi: </b>NOTIFICATION_MAIL_CREATE_BS11 <br>
	 * <b>Amac: </b>Üye mail adres bildirim (NOTIF_MBR_MAIL_ADDRESSES) tablosuna
	 * kayıt ekleyen servis <br>
	 * <b>Spec: </b>BS11
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=11046136 <br>
	 * <b>Input: </b>
	 * SP(SENDER,SENDER_MEMBER,TYPE,PURPOSE,MSG_TYPE,MSG_FUNCTION,MAIL_ADDRESS)
	 * <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_MAIL_CREATE_BS11)
	public SP createBS11(SP inSP) throws KSPException {

		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			boolean control = BSUtil.isMsgTypeDefinedAndHasMsgFunction(inSP.getAsString("MSG_TYPE"), inSP.getAsString("MSG_FUNCTION"));
			if (!control)
				throw new KSPException(ErrorConstants.BS011_errorCode,
						" Bildirim listesinde yer alan bir mesaj tipi olmalı ve mesaj tipi - mesaj fonksiyonu'na ait olmalıdır.");

			String sqlStr = "", mbrIdOid = "", msgTypeOid = "", msgFuncOid = "";
			sqlStr = "select nma from NotifMbrMailAddress nma " +
					"where nma.recordStatus = 'A' ";

			if (inSP.existsKey("UYE") && !inSP.getAsString("UYE").equals("")) {
				sqlStr += "and nma.mbrIdOid = :mbrIdOid ";
			}
			if (inSP.existsKey("MSG_TYPE") && !inSP.getAsString("MSG_TYPE").equals("")) {
				sqlStr += "and nma.msgTypeOid = :msgTypeOid ";
			}
			if (inSP.existsKey("MSG_FUNCTION") && !inSP.getAsString("MSG_FUNCTION").equals("")) {
				sqlStr += "and nma.msgFunctionOid = :msgFunctionOid ";
			}
			else
				sqlStr += "and nma.msgFunctionOid is null ";

			Query<?> query = session.createQuery(sqlStr);
			if (inSP.existsKey("UYE") && !inSP.getAsString("UYE").equals("")) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				temp.put("MEMBER_ID", inSP.getAsString("UYE"));
				temp = ServiceExecuter.execute(temp);
				mbrIdOid = temp.getAsString("MBR_OID");
				query.setParameter("mbrIdOid", temp.getAsString("MBR_OID"));
			}
			if (inSP.existsKey("MSG_TYPE") && !inSP.getAsString("MSG_TYPE").equals("")) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE);
				temp.put("MSG_TYPE", inSP.getAsString("MSG_TYPE"));
				temp = ServiceExecuter.execute(temp);
				msgTypeOid = temp.getAsString("MSG_TYPE_OID");
				query.setParameter("msgTypeOid", temp.getAsString("MSG_TYPE_OID"));
			}
			if (inSP.existsKey("MSG_FUNCTION") && !inSP.getAsString("MSG_FUNCTION").equals("")) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				temp.put("MSG_FUNC_CODE", inSP.getAsString("MSG_FUNCTION"));
				temp = ServiceExecuter.execute(temp);
				msgFuncOid = temp.getAsString("MSG_FUNC_OID");
				query.setParameter("msgFunctionOid", temp.getAsString("MSG_FUNC_OID"));
			}
			it = query.iterate();
			if (it.hasNext())
				throw new KSPException(ErrorConstants.BS002_errorCode, "Üye - mesaj tipi - mesaj fonksiyonu'na ait tanımlı kayıt olmamalıdır.");
			else {
				NotifMbrMailAddress nma = new NotifMbrMailAddress();
				nma.setMbrIdOid(mbrIdOid);
				nma.setMsgTypeOid(msgTypeOid);
				nma.setMsgFunctionOid(msgFuncOid);
				nma.setMailAddress(inSP.getAsString("MAIL_ADDRESS"));
				session.save(nma);
				session.flush();
			}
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
	 * <b>Servis adi: </b>NOTIFICATION_MAIL_UPDATE_BS11 <br>
	 * <b>Amac: </b>Üye mail adres bildirim (NOTIF_MBR_MAIL_ADDRESSES) tablosu
	 * için kayıt güncelleyen servis. <br>
	 * <b>Spec: </b>BS11
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=11046136 <br>
	 * <b>Input: </b>
	 * SP(SENDER,SENDER_MEMBER,TYPE,PURPOSE,MSG_TYPE,MSG_FUNCTION,MAIL_ADDRESS)
	 * <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_MAIL_UPDATE_BS11)
	public SP updateBS11(SP inSP) throws KSPException {

		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}
			boolean control = BSUtil.isMsgTypeDefinedAndHasMsgFunction(inSP.getAsString("MSG_TYPE"), inSP.getAsString("MSG_FUNCTION"));
			if (!control)
				throw new KSPException(ErrorConstants.BS011_errorCode,
						" Bildirim listesinde yer alan bir mesaj tipi olmalı ve mesaj tipi - mesaj fonksiyonu'na ait olmalıdır.");

			Query<?> query = session.createQuery("select nma from NotifMbrMailAddress nma " +
					"where nma.objid = :objid ");
			query.setParameter("objid", inSP.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.BS003_errorCode, "Üye - mesaj tipi - mesaj fonksiyonu'na ait tanımlı kayıt olmalıdır.");
			else {
				NotifMbrMailAddress nma = (NotifMbrMailAddress) it.next();

				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(nma);
					session.refresh(nma);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				String sqlStr = "", msgTypeOid = "", msgFuncOid = "";
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE);
				temp.put("MSG_TYPE", inSP.getAsString("MSG_TYPE"));
				temp = ServiceExecuter.execute(temp);
				msgTypeOid = temp.getAsString("MSG_TYPE_OID");

				if (!inSP.getAsString("MSG_FUNCTION").equals("")) {
					temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
					temp.put("MSG_FUNC_CODE", inSP.getAsString("MSG_FUNCTION"));
					temp = ServiceExecuter.execute(temp);
					msgFuncOid = temp.getAsString("MSG_FUNC_OID");
				}

				String nmaMsgFunc = nma.getMsgFunctionOid() != null ? nma.getMsgFunctionOid() : "";
				if (!nma.getMsgTypeOid().equals(msgTypeOid) || !nmaMsgFunc.equals(msgFuncOid)) {
					sqlStr = "select nma from NotifMbrMailAddress nma " +
							"where nma.recordStatus = 'A' " +
							"and nma.mbrIdOid = :mbrIdOid ";

					if (inSP.existsKey("MSG_TYPE") && !inSP.getAsString("MSG_TYPE").equals("")) {
						sqlStr += "and nma.msgTypeOid = :msgTypeOid ";
					}
					if (inSP.existsKey("MSG_FUNCTION") && !inSP.getAsString("MSG_FUNCTION").equals("")) {
						sqlStr += "and nma.msgFunctionOid = :msgFunctionOid ";
					}
					else
						sqlStr += "and nma.msgFunctionOid is null ";

					query = session.createQuery(sqlStr);
					query.setParameter("mbrIdOid", nma.getMbrIdOid());
					if (inSP.existsKey("MSG_TYPE") && !inSP.getAsString("MSG_TYPE").equals("")) {
						query.setParameter("msgTypeOid", temp.getAsString("MSG_TYPE_OID"));
					}
					if (inSP.existsKey("MSG_FUNCTION") && !inSP.getAsString("MSG_FUNCTION").equals("")) {
						query.setParameter("msgFunctionOid", temp.getAsString("MSG_FUNC_OID"));
					}
					it = query.iterate();
					if (it.hasNext())
						throw new KSPException(ErrorConstants.BS002_errorCode,
								"Üye - mesaj tipi - mesaj fonksiyonu'na ait tanımlı kayıt olmamalıdır.");
				}
				if (StringUtils.equals(nma.getMailAddress(), inSP.getAsString("MAIL_ADDRESS"))) {
					throw new KSPException(ErrorConstants.Y305_errorCode, "Herhangi bir değişiklik yapılmadı.");
				}

				nma.setMsgTypeOid(msgTypeOid);
				nma.setMsgFunctionOid(msgFuncOid);
				nma.setMailAddress(inSP.getAsString("MAIL_ADDRESS"));
				session.save(nma);
				session.flush();
			}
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
	 * <b>Servis adi: </b>NOTIFICATION_MAIL_DELETE_BS11 <br>
	 * <b>Amac: </b>Üye mail adres bildirim (NOTIF_MBR_MAIL_ADDRESSES)
	 * tablosundan kayıt silen servis. <br>
	 * <b>Spec: </b>BS11
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=11046136 <br>
	 * <b>Input: </b>SP(SENDER,SENDER_MEMBER,TYPE,PURPOSE,OBJID) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_MAIL_DELETE_BS11)
	public SP deleteBS11(SP inSP) throws KSPException {

		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			Query<?> query = session.createQuery("select nma from NotifMbrMailAddress nma " +
					"where nma.objid = :objid ");
			query.setParameter("objid", inSP.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.BS003_errorCode, "Üye - mesaj tipi - mesaj fonksiyonu'na ait tanımlı kayıt olmalıdır.");
			else {
				NotifMbrMailAddress nma = (NotifMbrMailAddress) it.next();

				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(nma);
					session.refresh(nma);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				nma.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(nma);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}
}