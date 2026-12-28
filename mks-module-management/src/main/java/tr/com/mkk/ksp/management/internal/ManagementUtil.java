package tr.com.mkk.ksp.management.internal;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_NOTIFICATION_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER_REF;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.XmlValidate;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.InfoMessageEntry;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.orm.ControlSmsProcessType;
import tr.com.mkk.ksp.management.orm.ControlUserInfo;
import tr.com.mkk.ksp.management.orm.DeadQueueMessage;
import tr.com.mkk.ksp.management.orm.DeferredQueueMessage;
import tr.com.mkk.ksp.management.orm.QueryDef;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class ManagementUtil implements KSPConstants {

	public static ControlUserInfo getUserInfoByOid(String objid) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cui from ControlUserInfo cui " +
			        "where cui.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (it.hasNext()) {
				return (ControlUserInfo) it.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static ControlUserInfo getUserInfoByInfo(String userInfo) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cui from ControlUserInfo cui " +
			        "where cui.userInfo = :userInfo ");
			query.setParameter("userInfo", userInfo);
			it = query.iterate();
			if (it.hasNext()) {
				return (ControlUserInfo) it.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static ControlSmsProcessType getProcTypeByCode(String procTypeCode) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cspt from ControlSmsProcessType cspt " +
			        "where cspt.procTypeCode = :procTypeCode ");
			query.setParameter("procTypeCode", procTypeCode);
			it = query.iterate();
			if (it.hasNext()) {
				return (ControlSmsProcessType) it.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static String getDefinedMsgTypeOid(String msgTypeCode) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_TYPE", msgTypeCode);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MSG_TYPE_OID"))
			return spOut.getAsString("MSG_TYPE_OID");
		return null;
	}

	public static String getDefinedMsgTypeCode(String msgTypeOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_TYPE_OID", msgTypeOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MSG_TYPE"))
			return spOut.getAsString("MSG_TYPE");
		return null;
	}

	public static String getDefinedMsgFuncOid(String msgFuncCode) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_FUNC_CODE", msgFuncCode);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MSG_FUNC_OID"))
			return spOut.getAsString("MSG_FUNC_OID");
		return null;
	}

	public static String getDefinedMsgFuncCode(String msgFuncOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_FUNC_OID", msgFuncOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MSG_FUNC_CODE"))
			return spOut.getAsString("MSG_FUNC_CODE");
		return null;
	}

	public static SP getDefinedUserOid(String userCode) throws KSPException {
		SP spIn = new SP();
		spIn.put("USER_CODE", userCode);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("USER_OID"))
			return spOut;
		return null;
	}

	public static SP getDefinedUser(String userOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("USER_OID", userOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("USER_OID"))
			return spOut;
		return null;
	}

	public static SP getDefinedMessageById(String messageId) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		spIn.put("MESSAGE_ID", messageId);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MESSAGE_OID"))
			return spOut;
		return null;
	}

	public static SP getDefinedMemberByOid(String memberOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("OID", memberOid);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MBR_OID"))
			return spOut;
		return null;
	}

	public static QueryDef getQueryDefByRefNo(String refNo) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select qd from QueryDef qd " +
			        "where qd.sqlRef = :refNo " +
			        "and qd.sqlStat = 'A' ");
			query.setParameter("refNo", refNo);
			it = query.iterate();
			if (it.hasNext()) {
				return (QueryDef) it.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static String getNewSequence(String sequenceName) throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator(sequenceName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static void deleteMessages(String senderReference) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update Message m set m.recordStatus = 'D' where m.senderReference=:senderRef");
		updateQuery.setParameter(QUERY_PARAM_SENDER_REF, senderReference);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteMessages [ %s ] >> %d record(s) deleted", senderReference, updatedRecordCount));
	}

	public static void deleteNotifications(String senderReference) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update Notification n set n.recordStatus = 'D' where n.senderReference=:senderRef");
		updateQuery.setParameter(QUERY_PARAM_SENDER_REF, senderReference);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteNotifications [ %s ] >> %d record(s) deleted", senderReference, updatedRecordCount));
	}
	
	public static void updateNotifOperationStat(String notificationOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update NotifOperation no set no.notifStat = 'G', no.notifReason = null, no.notifErrorDesc = null, no.packageId = null where no.notificationOid=:notificationOid");
		updateQuery.setParameter(QUERY_PARAM_NOTIFICATION_OID, notificationOid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateNotificationsStat [ %s ] >> %d record(s) update", notificationOid, updatedRecordCount));
	}

	public static void deleteNotifOperations(String senderReference) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session
		        .createQuery("update NotifOperation n set n.recordStatus = 'D' where n.notificationOid in (select n.objid from Notification n where n.senderReference=:senderRef)");
		updateQuery.setParameter(QUERY_PARAM_SENDER_REF, senderReference);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteNotifOperations [ %s ] >> %d record(s) deleted", senderReference, updatedRecordCount));
	}

	public static void updateDeadQueueMessageError(DeadQueueMessage deadQueueMessage, KSPException kspException) throws DaoException {
		Session session = HibernateUtil.getSession();
		Query<?> updateQuery = session.createQuery("update DeadQueueMessage dqm set dqm.opStat = 'ER', dqm.errorCode=:errorCode, dqm.errorDesc=:errorDesc where dqm.objid=:objid");
		updateQuery.setParameter(QUERY_PARAM_ERROR_CODE, kspException.getCode());
		updateQuery.setParameter(QUERY_PARAM_ERROR_DESC, kspException.getMessage());
		updateQuery.setParameter(QUERY_PARAM_OBJID, deadQueueMessage.getObjid());

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateDeadQueueMessageError [ %s ] >> %d record(s) update", deadQueueMessage.getObjid(), updatedRecordCount));
	}

	public static void updateDeadQueueMessageApprove(DeadQueueMessage deadQueueMessage) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session
		        .createQuery("update DeadQueueMessage dqm set dqm.opStat = 'ON' where dqm.objid=:objid");
		updateQuery.setParameter(QUERY_PARAM_OBJID, deadQueueMessage.getObjid());

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateDeadQueueMessageApprove [ %s ] >> %d record(s) update", deadQueueMessage.getObjid(), updatedRecordCount));
	}

	public static void updateDeferredQueueMessage(DeferredQueueMessage deferredQueueMessage) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session
		        .createQuery("update DeferredQueueMessage dqm set dqm.opStat = 'OK' where dqm.objid=:objid");
		updateQuery.setParameter(QUERY_PARAM_OBJID, deferredQueueMessage.getObjid());

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateDeferredQueueMessage [ %s ] >> %d record(s) update", deferredQueueMessage.getObjid(), updatedRecordCount));

	}

	public static void deletedeadQueueMessages(String objid) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update DeadQueueMessage dqm set dqm.recordStatus = 'D' where dqm.objid=:objid");
		updateQuery.setParameter(QUERY_PARAM_OBJID, objid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deletedeadQueueMessages [ %s ] >> %d record(s) deleted", objid, updatedRecordCount));
	}

	public static void lockBistechMessage(Object obj) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();
		try {
			session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(obj);
			session.refresh(obj);
		}
		catch (HibernateException e) {
			throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
		}
	}

	@SuppressWarnings("unchecked")
	public static SP getMemberTypeAndClass(String messageOid) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			session = HibernateUtil.getSession();

			String sqlStr = "select ime from InfoMessageEntry as ime where " +
			        "ime.objid = :objid " +
			        "and ime.opStat = :opStat";

			Query<InfoMessageEntry> query = session.createQuery(sqlStr);

			query.setParameter("objid", messageOid);
			query.setParameter("opStat", "ON");

			List<InfoMessageEntry> list = query.list();
			if (!list.isEmpty()) {
				InfoMessageEntry ime = list.get(0);

				oBag.put("MBR_OID", ime.getMbrIdOid());

				SP procSP = new SP();
				if (ime.getMbrTypeOid() != null) {
					procSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);
					procSP.put("OID", ime.getMbrTypeOid());
					procSP = ServiceExecuter.execute(procSP);

					oBag.put("MBR_TYPE", procSP.getAsString("MEMBER_TYPES", 0, "MBR_TYPE_CODE"));

				}
				else {
					oBag.put("MBR_TYPE", "");
				}

				if (ime.getMbrClassOid() != null) {
					procSP.clear();
					procSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);
					procSP.put("OID", ime.getMbrClassOid());
					procSP = ServiceExecuter.execute(procSP);
					oBag.put("MBR_CLASS", procSP.getAsString("MBR_CLASS_CODE"));
				}
				else {
					oBag.put("MBR_CLASS", "");
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwException(e);
		}
		return oBag;
	}

	/**
	 * GET_MEMBERS_BY_TYPE_AND_CLASS
	 * 
	 * @param String mbType, String mbrClass
	 * @return
	 * @throws KSPException
	 */

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static SP getMembersByTypeAndClass2(String mbType, String mbrClass) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			String sqlStr = "select distinct mbr from Member as mbr, MemberStatus as mbrs ";
			String sqlWhereStr = "where ";
			String memberClass = null;
			String memberType = null;

			boolean memberTypeExist = false;
			boolean memberClassExist = false;
			if (!StringUtils.isBlank(mbrClass)) {
				memberClassExist = true;
				sqlWhereStr += "mbr.memberClass.mbrClassCode = :mbrClass ";
				memberClass = mbrClass;
			}
			if (!StringUtils.isBlank(mbType)) {
				if (memberClassExist)
					sqlWhereStr += "and mbr.memberType.mbrTypeCode = :mbrType ";
				else
					sqlWhereStr += "mbr.memberType.mbrTypeCode = :mbrType ";
				memberType = mbType;
				memberTypeExist = true;
			}

			if (memberClassExist || memberTypeExist) {
				sqlStr += sqlWhereStr;
			}

			if (memberClassExist || memberTypeExist) {
				sqlStr += "and ((mbrs.mbrStatusCode in (:mbrStatusCode)  ";
			}
			else
				sqlStr += " where ((mbrs.mbrStatusCode in (:mbrStatusCode)  ";

			sqlStr += "and mbr.memberStatus = mbrs.objid) OR mbr.memberStatus is null ) ";
			sqlStr += "order by mbr.mbrId";

			session = HibernateUtil.getSession();
			Query<Member> query = null;
			query = session.createQuery(sqlStr);

			if (memberClassExist)
				query.setParameter("mbrClass", memberClass);
			if (memberTypeExist)
				query.setParameter("mbrType", memberType);

			String[] s = KSPConstants.INFO_MESSAGE_MEMBER_STATUS_CODES.split(",");
			List<String> intList = new ArrayList();
			Collections.addAll(intList, s);
			query.setParameterList("mbrStatusCode", intList);

			List<Member> list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				Member member = list.get(i);
				oBag.put("LIST", i, "MBR_OID", member.getObjid());
				oBag.put("LIST", i, "MBR_ID", member.getMbrId());
				oBag.put("LIST", i, "MBR_TITLE", member.getTitle());
				oBag.put("LIST", i, "ALO_MKK_KODU", member.getAloMkkKodu());
				oBag.put("LIST", i, "IVR_CODE", member.getIvrCode());
				oBag.put("LIST", i, "MEMBER_CLASS_CODE", member.getMemberClass().getMbrClassCode());
				oBag.put("LIST", i, "MEMBER_TYPE_CODE", member.getMemberType().getMbrTypeCode());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwException(e);
		}
		return oBag;

	}

	public static SP xmlValidate(SP spIn) throws KSPException {
		SP spOut = new SP();

		String xmlMessage = spIn.get("MESSAGE").toString();

		String errorMsg = "";
		try {
			errorMsg = XmlValidate.xmlValidator(xmlMessage);
		}
		catch (Exception e) {
			throw new KSPException(e);
		}

		spOut.put("ERROR_MSG", errorMsg);

		return spOut;
	}
	
	public static String getTextofStatue(String durum) {
		String text = "";

		switch (durum) {
		case KSPConstants.DURUM_ZIP_KUYRUKTA:
			text = KSPConstants.METIN_ZIP_KUYRUKTA;
			break;
		case KSPConstants.DURUM_ZIP_CALISIYOR:
			text = KSPConstants.METIN_ZIP_CALISIYOR;
			break;
		case KSPConstants.DURUM_ZIP_TAMAMLANDI:
			text = KSPConstants.METIN_ZIP_TAMAMLANDI;
			break;
		case KSPConstants.DURUM_ZIP_BOS:
			text = KSPConstants.METIN_ZIP_BOS;
			break;
		case KSPConstants.DURUM_ZIP_HATALI:
			text = KSPConstants.METIN_ZIP_HATALI;
			break;
		case KSPConstants.DURUM_ZIP_SILINDI:
			text = KSPConstants.METIN_ZIP_SILINDI;
			break;
		case KSPConstants.DURUM_ZIP_ILERI:
			text = KSPConstants.METIN_ZIP_ILERI;
			break;
		default:
			break;
		}
		return text;
	}
}