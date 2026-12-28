/*
 * Created on 12.Eyl.2006
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.management;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.InfoMessage;
import tr.com.mkk.ksp.common.orm.InfoMessageEntry;
import tr.com.mkk.ksp.common.orm.InfoMessageLog;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Common)
public class MessageAlert {

	/**
	 * UTL_COMMON_MARK_ALERT_MESSAGE Objiddeğeri verilen InfoMessage kaydı için InfoMessageLog tablosunda okundu kaydı oluşturur.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.UTL_COMMON_MARK_ALERT_MESSAGE)
	public SP markAlertMessage(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			String imObjid = spin.getAsString("IM_OBJID");
			String mbrUsercodeOid = spin.getAsString("MBR_USERCODE_OID");
			Query<?> query_IM = session.createQuery("select im from InfoMessage im " +
					"where im.objid = :imObjid ");
			query_IM.setParameter("imObjid", imObjid);
			it = query_IM.iterate();
			InfoMessage im = null;
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.MY42_errorCode, "Info mesaj kaydı tanımlı olmalıdır.");
			else
				im = (InfoMessage) it.next();

			Query<?> query = session.createQuery("select iml from InfoMessageLog iml " +
					"where iml.infoMessage.objid = :infoMessageOid " +
					"and iml.mbrUsercodeOid = :mbrUsercodeOid ");
			query.setParameter("infoMessageOid", imObjid);
			query.setParameter("mbrUsercodeOid", mbrUsercodeOid);
			it = query.iterate();

			if (!it.hasNext()) {
				InfoMessageLog iml = new InfoMessageLog();
				iml.setInfoMessage(im);
				iml.setMbrUsercodeOid(mbrUsercodeOid);
				iml.setReadDate(new MKKDateTime().getDateTime());
				iml.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(iml);

			}

			im.setRead(KSPConstants.INFO_MESSAGE_READ);
			session.update(im);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	/**
	 * UTL_COMMON_APPROVE_ALERT_MESSAGE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.UTL_COMMON_APPROVE_ALERT_MESSAGE)
	public SP approveAlertMessage(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();

			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			temp.put("USER_CODE", spin.getAsString("SENDER"));
			temp = ServiceExecuter.execute(temp);
			String senderOid = temp.getAsString("USER_OID");

			Query<?> query = session.createQuery("select ime from InfoMessageEntry ime " +
					"where ime.objid = :objid ");
			query.setParameter("objid", spin.getAsString("INFO_MSG_OID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.MY42_errorCode, "InfoMessage kaydı tanımlanmış olmalıdır.");
			}
			else {
				InfoMessageEntry ime = (InfoMessageEntry) it.next();

				if (!ime.getOpStat().equals("GR"))
					throw new KSPException(ErrorConstants.MY43_errorCode, "InfoMessage kaydının durumu 'GR' olamlıdır.");
				ime.setApproveUsercodeOid(senderOid);
				ime.setApproveDate(new MKKDateTime().getDateTime());
				ime.setOpStat("ON");
				spout.put("ENTRY_DATE", MKKDateTimeUtil.formatAsMKKDateTimeDash(ime.getEntryDate()));
				if (spin.getAsString("GUNCEL_PARAM").equals("Y")) {
					/**
					 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
					 **/
					SP hasPrivilegeSP = new SP();
					hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
					hasPrivilegeSP.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
					hasPrivilegeSP.put("MBR_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
					hasPrivilegeSP.put("MSG_TYPE", KSPConstants.MANAGE);
					hasPrivilegeSP.put("MSG_PURPOSE", "ALERT_MESSAGE_UPDATE");

					hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

					if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
						throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
					}

					ime.setOldMessage(ime.getMessage());
					ime.setOldSubject(ime.getMsgSubject());
					ime.setGuncelStat(spin.getAsString("GUNCEL_PARAM"));
					ime.setMessage(spin.getAsString("INFO_MESSAGE"));
					ime.setMsgSubject(spin.getAsString("INFO_SUBJECT"));
				}
				else
					ime.setGuncelStat("N");
				session.update(ime);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	/**
	 * UTL_COMMON_CANCEL_ALERT_MESSAGE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.UTL_COMMON_CANCEL_ALERT_MESSAGE)
	public SP cancelAlertMessage(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();

			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			temp.put("USER_CODE", spin.getAsString("SENDER"));
			temp = ServiceExecuter.execute(temp);
			String senderOid = temp.getAsString("USER_OID");

			Query<?> query = session.createQuery("select ime from InfoMessageEntry ime " +
					"where ime.objid = :objid ");
			query.setParameter("objid", spin.getAsString("INFO_MSG_OID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.MY42_errorCode, "InfoMessage kaydı tanımlanmış olmalıdır.");
			}
			else {
				InfoMessageEntry ime = (InfoMessageEntry) it.next();

				if (!ime.getOpStat().equals("GR"))
					throw new KSPException(ErrorConstants.MY43_errorCode, "InfoMessageEntry kaydının durumu 'GR' olamlıdır.");
				ime.setApproveUsercodeOid(senderOid);
				ime.setApproveDate(new MKKDateTime().getDateTime());
				ime.setOpStat("IP");
				session.update(ime);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}
}