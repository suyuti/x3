package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_TYPE;

import java.util.HashSet;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.DepartmentsMsgFuncDesc;
import tr.com.mkk.ksp.accesscontrol.orm.DepartmentsMsgFuncDescEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MbrRoleDef;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuth;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuthEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunctionEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunctionLog;
import tr.com.mkk.ksp.accesscontrol.orm.MsgMbrMatrix;
import tr.com.mkk.ksp.accesscontrol.orm.MsgMbrMatrixEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgType;
import tr.com.mkk.ksp.accesscontrol.orm.MsgTypeEntries;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MsgFunctionUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.core.model.MsgTypeModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * YT23 Mesaj işlevi tanımlama-güncelleme-silme onayının yapıldığı sınıf
 * 
 * 
 */
@Component(name = MksComponent.AccessControl)
public class YT23 {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_APPROVE_MSG_PROCESS)
	public SP process_APPROVE(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String selection = spin.get("SELECTION").toString();
			String msgTypeCode = spin.get("MSG_TYPE_CODE").toString();
			String msgFunctionCode = spin.get("MSG_FUNCTION_CODE").toString();
			String messageOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			spin.put("PURPOSE", AccessControlConstants.PURPOSE_APPROVE_MESSAGE);
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, 1);

			/** işlemi yapan kullanıcıyı alıyoruz. */
			MbrUser sdrUser = new MbrUserModel().findMbrUserByMbrUsercode(KSPConstants.MKK_BATCH_USER);

			MsgType msgType = new MsgTypeModel().findByMsgType(msgTypeCode);
			MsgFunction msgFunction = AccessControlUtil.getDefinedMsgFuncType(msgTypeCode, msgFunctionCode);

			HibernateUtil.evict(msgType);
			HibernateUtil.evict(msgFunction);

			if (msgType != null)
				msgType = session.get(MsgType.class, msgType.getObjid());
			if (msgFunction != null)
				msgFunction = session.get(MsgFunction.class, msgFunction.getObjid());

			MsgTypeEntries msgTypeEntries = AccessControlUtil.getDefinedMsgTypeEntries(msgTypeCode, "");
			if (null == msgTypeEntries)
				throw new KSPException(ErrorConstants.MF025_errorCode, "Giriş durumundaki kayıt hatası.");
			
			MsgFunctionEntries msgFunctionEntries = new MsgFunctionUtil().getMsgFunctionEntriesByMsgTypeFuncCode(msgTypeEntries.getObjid(), msgFunctionCode,
					"");
			if (null == msgFunctionEntries)
				throw new KSPException(ErrorConstants.MF025_errorCode, "Giriş durumundaki kayıtta hata");
			
			Message entranceMsg = session.get(Message.class,  msgFunctionEntries.getEntranceMsg());			
			if (KSPConstants.MKK_CODE.equals(spin.getAsString(PARAM_KEY_SENDER_MEMBER)) && entranceMsg.getSdrUsercodeOid().equals(spin.getAsString(PARAM_KEY_SENDER_USER_OID)))
				throw new KSPException(ErrorConstants.U091_errorCode, "İşlem girişi yapan kullanıcı ile ilgili işlemin onayını yapan kullanıcı aynı olmamalıdır.");
			
			if (selection.equals("ENTER")) {

				if (msgType == null) {
					msgType = new MsgType();
					msgType.setMsgType(msgTypeEntries.getMsgType());
					msgType.setMsgTypeDesc(msgTypeEntries.getMsgTypeDesc());
					msgType.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(msgType);

					msgFunction = new MsgFunction();
					msgFunction.setMsgType(msgType);
					msgFunction.setMsgFunction(msgFunctionEntries.getMsgFunction());
					msgFunction.setFunctionDesc(msgFunctionEntries.getFunctionDesc());
					msgFunction.setPriority(msgFunctionEntries.getPriority());
					msgFunction.setProcessType(msgFunctionEntries.getProcessType());
					if (msgFunctionEntries.getProcessType().equals(AccessControlConstants.PROCESS_TYPE_SERIAL))
						msgFunction.setQueueName("");
					else
						msgFunction.setQueueName(msgFunctionEntries.getQueueName());
					msgFunction.setConfirmCheckPeriod(new MKKDateTime().getDateTime());
					msgFunction.setConfirmFlag(KSPConstants.ACK_INFO_FALSE);
					msgFunction.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					msgFunction.setMernisQueryAllowed(msgFunctionEntries.getMernisQueryAllowed());
					msgFunction.setMaliyeQueryAllowed(msgFunctionEntries.getMaliyeQueryAllowed());
					session.save(msgFunction);
				}
				else {
					if (msgFunction == null) {
						msgFunction = new MsgFunction();
						msgFunction.setMsgType(msgType);
						msgFunction.setMsgFunction(msgFunctionEntries.getMsgFunction());
						msgFunction.setPriority(msgFunctionEntries.getPriority());
						msgFunction.setProcessType(msgFunctionEntries.getProcessType());
						if (msgFunctionEntries.getProcessType().equals(AccessControlConstants.PROCESS_TYPE_SERIAL))
							msgFunction.setQueueName("");
						else
							msgFunction.setQueueName(msgFunctionEntries.getQueueName());
						msgFunction.setConfirmCheckPeriod(new MKKDateTime().getDateTime());
						msgFunction.setConfirmFlag(KSPConstants.ACK_INFO_FALSE);
						msgFunction.setFunctionDesc(msgFunctionEntries.getFunctionDesc());
						msgFunction.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						msgFunction.setMernisQueryAllowed(msgFunctionEntries.getMernisQueryAllowed());
						msgFunction.setMaliyeQueryAllowed(msgFunctionEntries.getMaliyeQueryAllowed());
						session.save(msgFunction);
					}
					else {
						throw new KSPException(ErrorConstants.MF025_errorCode, "mesaj işlevi tanımlı olmamalıdır.");
					}
				}
				List<?> list = AccessControlUtil.getMsgMbrMatrixEntries(msgTypeEntries.getObjid(), msgFunctionEntries.getMsgFunction());
				MsgMbrMatrix matrix = null;
				MsgMbrMatrixEntries matrixEntries = null;

				for (int j = 0; j < list.size(); ++j) {
					matrixEntries = (MsgMbrMatrixEntries) list.get(j);
					matrix = new MsgMbrMatrix();
					matrix.setMsgFunction(msgFunction);
					matrix.setUserType(matrixEntries.getUserType());
					matrix.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					EntityUtil.saveOrUpdateEntity(matrix);
					matrixEntries.setOpStat(AccessControlConstants.STATUS_APPROVE);
					matrixEntries.setApprovalDate(new MKKDateTime(true).toDateString());
					matrixEntries.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
					matrixEntries.setApprovalMsg(messageOid);
					EntityUtil.saveOrUpdateEntity(matrixEntries);
				}

			}

			if (selection.equals("UPDATE")) {
				/** msgType set ediliyor */

				if (msgType == null) {
					/** yeni msgType oluşturuluyor */
					msgType = new MsgType();
					msgType.setMsgType(msgTypeEntries.getMsgType());
					msgType.setMsgTypeDesc(msgTypeEntries.getMsgTypeDesc());
					msgType.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(msgType);

					/** yeni msgFunction oluşturuluyor */
					msgFunction = new MsgFunction();
					msgFunction.setMsgType(msgType);
					msgFunction.setMsgFunction(msgFunctionEntries.getMsgFunction());
					msgFunction.setFunctionDesc(msgFunctionEntries.getFunctionDesc());
					msgFunction.setPriority(msgFunctionEntries.getPriority());
					msgFunction.setProcessType(msgFunctionEntries.getProcessType());
					if (msgFunctionEntries.getProcessType().equals(AccessControlConstants.PROCESS_TYPE_SERIAL))
						msgFunction.setQueueName("");
					else
						msgFunction.setQueueName(msgFunctionEntries.getQueueName());
					msgFunction.setConfirmCheckPeriod(new MKKDateTime().getDateTime());
					msgFunction.setConfirmFlag(KSPConstants.ACK_INFO_FALSE);
					msgFunction.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					msgFunction.setMernisQueryAllowed(msgFunctionEntries.getMernisQueryAllowed());
					msgFunction.setMaliyeQueryAllowed(msgFunctionEntries.getMaliyeQueryAllowed());
					session.save(msgFunction);
				}
				else {
					/** msgType set ediliyor */
					msgType.setMsgType(msgTypeEntries.getMsgType());
					msgType.setMsgTypeDesc(msgTypeEntries.getMsgTypeDesc());
					session.saveOrUpdate(msgType);

					String oldMsgFunction = msgFunction.getMsgFunction();
					String oldFuncDesc = msgFunction.getFunctionDesc();
					String oldPriority = msgFunction.getPriority().toString();
					String oldProcessType = msgFunction.getProcessType();
					String oldQueueName = msgFunction.getQueueName();
					String oldMaliyeQuery = msgFunction.getMaliyeQueryAllowed();
					String oldMernisQuery = msgFunction.getMernisQueryAllowed();
					String msgFunctionOid = msgFunction.getObjid();

					if (!StringUtils.equals(oldMsgFunction, msgFunctionEntries.getMsgFunction()))
						callEngineDefLogService(msgFunctionOid, msgFunctionEntries.getMsgFunction(), oldMsgFunction, messageOid, "MSG_FUNCTION");

					if (!StringUtils.equals(oldFuncDesc, msgFunctionEntries.getFunctionDesc()))
						callEngineDefLogService(msgFunctionOid, msgFunctionEntries.getFunctionDesc(), oldFuncDesc, messageOid, "FUNC_DESC");

					if (!StringUtils.equals(oldPriority, msgFunctionEntries.getPriority().toString()))
						callEngineDefLogService(msgFunctionOid, msgFunctionEntries.getPriority().toString(), oldPriority, messageOid, "PRIORITY");

					if (!StringUtils.equals(oldProcessType, msgFunctionEntries.getProcessType()))
						callEngineDefLogService(msgFunctionOid, msgFunctionEntries.getProcessType(), oldProcessType, messageOid, "PROCESS_TYPE");

					if (!StringUtils.equals(oldQueueName, msgFunctionEntries.getQueueName()))
						callEngineDefLogService(msgFunctionOid, msgFunctionEntries.getQueueName(), oldQueueName, messageOid, "QUEUE_NAME");

					if (!StringUtils.equals(oldMaliyeQuery, msgFunctionEntries.getMaliyeQueryAllowed()))
						callEngineDefLogService(msgFunctionOid, msgFunctionEntries.getMaliyeQueryAllowed(), oldMaliyeQuery, messageOid, "MALIYE_QUERY");

					if (!StringUtils.equals(oldMernisQuery, msgFunctionEntries.getMernisQueryAllowed()))
						callEngineDefLogService(msgFunctionOid, msgFunctionEntries.getMernisQueryAllowed(), oldMernisQuery, messageOid, "MERNIS_QUERY");

					/** msgFunction set ediliyor */
					msgFunction.setFunctionDesc(msgFunctionEntries.getFunctionDesc());
					msgFunction.setConfirmCheckPeriod(new MKKDateTime().getDateTime());
					msgFunction.setConfirmFlag(KSPConstants.ACK_INFO_FALSE);
					msgFunction.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					msgFunction.setPriority(msgFunctionEntries.getPriority());
					msgFunction.setProcessType(msgFunctionEntries.getProcessType());
					if (msgFunctionEntries.getProcessType().equals(AccessControlConstants.PROCESS_TYPE_SERIAL))
						msgFunction.setQueueName("");
					else
						msgFunction.setQueueName(msgFunctionEntries.getQueueName());
					msgFunction.setMernisQueryAllowed(msgFunctionEntries.getMernisQueryAllowed());
					msgFunction.setMaliyeQueryAllowed(msgFunctionEntries.getMaliyeQueryAllowed());
					session.saveOrUpdate(msgFunction);

				}

				MsgMbrMatrix matrix = null;
				MbrUserAuthEntries authEntr = null;
				HashSet hs = new HashSet();

				/** msgAuth tablosuna yeni kayıtlar yazdırılıyor */
				List list = AccessControlUtil.getMsgMbrMatrixEntries(msgTypeEntries.getObjid(), msgFunctionEntries.getMsgFunction());
				for (int j = 0; j < list.size(); ++j) {
					hs.add(((MsgMbrMatrixEntries) list.get(j)).getUserType());
				}

				/**
				 * msgAuth tablosundaki eski kayıtlar hashsete alınıyor ardından tümü siliniyor.
				 */
				List listOld = AccessControlUtil.getMsgMbrMatrix(msgType.getMsgType(), msgFunction.getMsgFunction());
				for (int j = 0; j < listOld.size(); ++j) {
					matrix = (MsgMbrMatrix) listOld.get(j);

					if (hs.add(matrix.getUserType())) {// eğer true dönerse
														// ilgili yetki
														// kullanıcılardan
														// silinecek demektir.
						// ilgili usertype bağlı tüm kullanıcılardan yetkiler
						// alınıyor
						authEntr = new MbrUserAuthEntries();
						authEntr.setAppMbrUserCodeOid(sdrUser.getObjid());
						authEntr.setApprovalDate(new MKKDateTime(true).toDateString());
						authEntr.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
						authEntr.setEntMbrUserCode(sdrUser);
						authEntr.setEntranceDate(new MKKDateTime(true).toDateString());
						authEntr.setMsgFunctionOid(msgFunction);
						authEntr.setOpStat(AccessControlConstants.STATUS_APPROVE);
						authEntr.setOpType(AccessControlConstants.OP_CANCEL);
						// ilgili usertype'a göre yetkiler silinir.
						deleteAuthorityByUserTypeForYT23(matrix.getUserType(), msgFunctionCode, msgTypeCode, authEntr);

					}
					matrix.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(matrix);
				}

				MsgMbrMatrixEntries matrixEntries = null;
				for (int j = 0; j < list.size(); ++j) {
					matrix = new MsgMbrMatrix();
					matrixEntries = (MsgMbrMatrixEntries) list.get(j);
					matrix.setMsgFunction(msgFunction);
					matrix.setUserType(matrixEntries.getUserType());
					matrix.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					EntityUtil.saveOrUpdateEntity(matrix);
					
					/** msgAuthEntries tablosundaki kayıtlar onaylanıyor. */
					matrixEntries.setOpStat(AccessControlConstants.STATUS_APPROVE);
					matrixEntries.setApprovalDate(new MKKDateTime(true).toDateString());
					matrixEntries.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
					matrixEntries.setApprovalMsg(messageOid);
					EntityUtil.saveOrUpdateEntity(matrixEntries);
				}

			}
			if (selection.equals("CANCEL")) {

				List<?> list = null;
				/**
				 * msgType ın null olma ihtimali: Bir msgType dğeri için msgFunction tablosunda var olan son kayıt silinir böylece msgType daki kayıt da silinir. Eğer bu msgType için giriş durumunda
				 * bir kayıt varsa Bu giriş durumundaki kayıt için sorun oluşturabilir.
				 */
				if (null != msgType) {
					/** msgAuth tablosundaki kayıtlar siliniyor */
					list = AccessControlUtil.getMsgMbrMatrix(msgType.getMsgType(), msgFunction.getMsgFunction());
					for (int j = 0; j < list.size(); ++j) {
						MsgMbrMatrix matrix = (MsgMbrMatrix) list.get(j);
						matrix.setRecordStatus(KSPConstants.STATUS_DELETED);
						EntityUtil.saveOrUpdateEntity(matrix);
					}
					/** Rolleri geri alma işlemi */
					List<?> roleMsgList = getRoleByMsgTypeAndFunction(msgTypeCode, msgFunctionCode);
					if (roleMsgList != null) {
						for (int i = 0; i < roleMsgList.size(); i++) {
							MbrRoleDef roleDef = (MbrRoleDef) roleMsgList.get(i);
							roleDef.setRecordStatus(KSPConstants.STATUS_DELETED);
							EntityUtil.saveOrUpdateEntity(roleDef);
						}
					}
					/** kullanıcı yetkilerini iptal et */
					List<?> auths = getMbrUserAuthByTypeAndPurpose(msgTypeCode, msgFunctionCode);
					if (auths != null) {
						for (int i = 0; i < auths.size(); ++i) {
							MbrUserAuth auth = (MbrUserAuth) auths.get(i);
							auth.setRecordStatus(KSPConstants.STATUS_DELETED);
							EntityUtil.saveOrUpdateEntity(auth);
							createMbrUserAuthEntriesRecord(auth, sdrUser);
						}
					}

					/**
					 * kullanıcı yetkileri giriş tablosunda GR durumunda kayıt varsa sil
					 */
					List<?> authEntries = getMbrUserAuthEntriesByTypeAndPurposeAndOpStat(msgTypeCode, msgFunctionCode, KSPConstants.OP_STAT_GIRIS);
					if (authEntries != null) {
						for (int i = 0; i < authEntries.size(); ++i) {
							MbrUserAuthEntries authEntry = (MbrUserAuthEntries) authEntries.get(i);
							authEntry.setRecordStatus(KSPConstants.STATUS_DELETED);
							EntityUtil.saveOrUpdateEntity(authEntry);
						}
					}

					/* departman tablosundaki kayıtları sil */
					List<?> deptMsg = getDepartmentMsgFunctionsByTypeAndPurpose(msgTypeCode, msgFunctionCode);
					if (deptMsg != null) {
						for (int i = 0; i < deptMsg.size(); ++i) {
							DepartmentsMsgFuncDesc dept = (DepartmentsMsgFuncDesc) deptMsg.get(i);
							dept.setRecordStatus(KSPConstants.STATUS_DELETED);
							EntityUtil.saveOrUpdateEntity(dept);
						}
					}

					/* departmanEntries tablosundaki kayıtları sil */
					List<?> deptMsgEntries = getDepartmentMsgFunctionsByTypeAndPurposeEntries(msgTypeCode, msgFunctionCode);
					if (deptMsgEntries != null) {
						for (int i = 0; i < deptMsgEntries.size(); ++i) {
							DepartmentsMsgFuncDescEntries deptEntry = (DepartmentsMsgFuncDescEntries) deptMsgEntries.get(i);
							deptEntry.setRecordStatus(KSPConstants.STATUS_DELETED);
							EntityUtil.saveOrUpdateEntity(deptEntry);
						}
					}

					SP msgSP = new SP();
					msgSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC_FROM_DB);
					msgSP.put("MSG_TYPE_OID", msgType.getObjid());
					msgSP = ServiceExecuter.executeInNewTx(msgSP);

					/** msgFunction değerini sil. */
					msgFunction.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(msgFunction);

					/**
					 * Eğer Bir msgType ait hiç mesaj fonksiyonu yoksa bu msgType da siliniyor
					 */
					if ((msgSP.getSize("MSG_FUNC_LIST") == 1)) {
						msgType.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(msgType);
					}

					/**
					 * Bir msgType ait hiç msgFunction kalmamışsa bu msgType silinir.
					 */
				}
				/** msgAuthEntries tablosundakiler onaylanıyor */
				list = AccessControlUtil.getMsgMbrMatrixEntries(msgTypeEntries.getObjid(), msgFunctionEntries.getMsgFunction());
				MsgMbrMatrixEntries matrixCancel = null;
				for (int j = 0; j < list.size(); j++) {
					matrixCancel = (MsgMbrMatrixEntries) list.get(j);
					matrixCancel.setOpStat(AccessControlConstants.STATUS_APPROVE);
					matrixCancel.setApprovalDate(new MKKDateTime(true).toDateString());
					matrixCancel.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
					matrixCancel.setApprovalMsg(messageOid);
					EntityUtil.saveOrUpdateEntity(matrixCancel);
				}
				/*
				 * NOTIF_MBR_MAIL_ADDRESSES tablosunda mesaj functiona ait kayıtlar siliniyor
				 */
				deleteNotifMbrMailAddress(msgFunction.getObjid());
			}

			/** msgFunctionEntries tablosundaki kayıt onaylanıyor */
			msgFunctionEntries.setOpStat(AccessControlConstants.STATUS_APPROVE);
			msgFunctionEntries.setApprovalDate(new MKKDateTime(true).toDateString());
			msgFunctionEntries.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
			msgFunctionEntries.setApprovalMsg(messageOid);
			session.update(msgFunctionEntries);

			/** msgTypeEntries tablosundaki onaylanıyor. */
			msgTypeEntries.setOpStat(AccessControlConstants.STATUS_APPROVE);
			msgTypeEntries.setApprovalDate(new MKKDateTime(true).toDateString());
			msgTypeEntries.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
			msgTypeEntries.setApprovalMsg(messageOid);
			session.update(msgTypeEntries);

			session.flush();

			spin.put("FIRST_NAME", sdrUser.getFirstName());
			spin.put("LAST_NAME", sdrUser.getLastName());
			spin.put("USER_TYPE", sdrUser.getMbrUserType().getDescription());
			spin.put("MSG_FUNCTION_DESC", msgFunction.getFunctionDesc());
			spin.put("MSG_TYPE_DESC", msgType != null ? msgType.getMsgTypeDesc() : "");

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}

	public void callEngineDefLogService(String rowObjId, String newValue, String oldValue, String msgIdOid, String fieldName) throws KSPException {
		try {
			SP serviceSP = new SP();
			serviceSP.put("NEW_VALUE", newValue);
			serviceSP.put("OLD_VALUE", oldValue);
			serviceSP.put("MSG_ID_OID", msgIdOid);
			serviceSP.put("UPDATED_FIELD", fieldName);
			serviceSP.put("UPDATED_ROW_OID", rowObjId);

			serviceSP.setServiceName(MksServiceEnum.ADD_MSG_FUNCTIONS_LOG);
			ServiceExecuter.executeInNewTx(serviceSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	/**
	 * MSG_FUNCTIONS tablosundaki güncellemelerde ADD_MSG_FUNCTIONS_LOG adlı tabloya kayıt atılması
	 * 
	 * @param spIn serviceName: ADD_MSG_FUNCTIONS_LOG
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ADD_MSG_FUNCTIONS_LOG)
	public SP addEngineDefsLog(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			MsgFunctionLog log = new MsgFunctionLog();

			log.setUpdateField(spIn.getAsString("UPDATED_FIELD"));
			log.setOldValue(spIn.getAsString("OLD_VALUE"));
			log.setNewValue(spIn.getAsString("NEW_VALUE"));
			log.setMsgIdOid(spIn.getAsString("MSG_ID_OID"));
			log.setUpdatedRowOid(spIn.getAsString("UPDATED_ROW_OID"));
			log.setLogDate(new MKKDateTime().getDateTime());

			session.save(log);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_REFUSE_MSG_PROCESS)
	public SP process_REFUSE(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String msgTypeCode = spin.get("MSG_TYPE_CODE").toString();
			String msgFunctionCode = spin.get("MSG_FUNCTION_CODE").toString();
			String messageOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			spin.put("PURPOSE", AccessControlConstants.PURPOSE_APPROVE_MESSAGE);
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, 1);

			MsgTypeEntries msgTypeEntries = AccessControlUtil.getDefinedMsgTypeEntries(msgTypeCode, "");
			if (null == msgTypeEntries)
				throw new KSPException(ErrorConstants.MF025_errorCode, "Giriş durumundaki kayıta hata");
			MsgFunctionEntries msgFunctionEntries = new MsgFunctionUtil().getMsgFunctionEntriesByMsgTypeFuncCode(msgTypeEntries.getObjid(), msgFunctionCode,
					"");
			if (null == msgFunctionEntries)
				throw new KSPException(ErrorConstants.MF025_errorCode, "Giriş durumundaki kayıtta hata");
			
			Message entranceMsg = session.get(Message.class,  msgFunctionEntries.getEntranceMsg());			
			if (KSPConstants.MKK_CODE.equals(spin.getAsString(PARAM_KEY_SENDER_MEMBER)) && entranceMsg.getSdrUsercodeOid().equals(spin.getAsString(PARAM_KEY_SENDER_USER_OID)))
				throw new KSPException(ErrorConstants.U091_errorCode, "İşlem girişi yapan kullanıcı ile ilgili işlemin onayını yapan kullanıcı aynı olmamalıdır.");
			

			/** MsgFuncEntries tablosundaki kayıt iptal durumuna çekiliyor */
			msgFunctionEntries.setOpStat(AccessControlConstants.STATUS_CANCEL);
			msgFunctionEntries.setApprovalMsg(messageOid);
			msgFunctionEntries.setApprovalDate(new MKKDateTime(true).toDateString());
			msgFunctionEntries.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
			session.update(msgFunctionEntries);
			/** msgAuthEntries tablosundakiler iptal durumuna alınıyor */
			List<?> list = AccessControlUtil.getMsgMbrMatrixEntries(msgTypeEntries.getObjid(), msgFunctionEntries.getMsgFunction());
			MsgMbrMatrixEntries matrixCancel = null;
			for (int j = 0; j < list.size(); j++) {
				matrixCancel = (MsgMbrMatrixEntries) list.get(j);
				matrixCancel.setOpStat(AccessControlConstants.STATUS_CANCEL);
				matrixCancel.setApprovalDate(new MKKDateTime(true).toDateString());
				matrixCancel.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
				matrixCancel.setApprovalMsg(messageOid);
				EntityUtil.saveOrUpdateEntity(matrixCancel);
			}
			session.flush();
			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_MSG_PURPOSE_MODIFICATION_DISPATCHER <br>
	 * <b>Amac: </b>Mesaj işlevini günceller. Cache'i tetikler. Asil yapilan is ACCESS_CONTROL_UPDATE_MSG_PURPOSE servisinin yeni transaction'da cagrilmasi ve guncellenen tablo uzerinde cache'in
	 * tazelenmesidir. Yeni transaction icinde cagrilmayan ACCESS_CONTROL_UPDATE_MSG_PURPOSE servisi sonrasinda cache tazelendiginde, servisin transaction'i tamamlanmamis oldugundan cache'teki veriler
	 * guncel olmayacaktir.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_MSG_PURPOSE_MODIFICATION_DISPATCHER_2)
	public SP accessControlMsgPurposeModificationDispatcher(SP spin)
			throws KSPException {

		String modificationType = spin.getAsString("MODIFICATION_TYPE");
		if (modificationType.equals("APPROVE"))
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_APPROVE_MSG_PROCESS);
		else if (modificationType.equals("REFUSE"))
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_REFUSE_MSG_PROCESS);

		ServiceExecuter.executeInNewTx(spin);

		try {
			CacheUtil.refreshCache(MsgType.class, spin.getAsStringNotFound(PARAM_KEY_MESSAGE_OID));
			CacheUtil.refreshCache(MsgFunction.class, spin.getAsStringNotFound(PARAM_KEY_MESSAGE_OID));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	/**
	 * @param 	mua
	 * @param 	sdrUser
	 * @throws 	KSPException
	 */
	private static void createMbrUserAuthEntriesRecord(MbrUserAuth mua, MbrUser sdrUser) throws KSPException {
		try {
			MbrUserAuthEntries mbrUserAuthEntry = new MbrUserAuthEntries();
			mbrUserAuthEntry.setAppMbrUserCodeOid(sdrUser.getObjid());
			mbrUserAuthEntry.setApprovalDate(new MKKDateTime(true).toDateString());
			mbrUserAuthEntry.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
			mbrUserAuthEntry.setAuthMbrIdOid(mua.getMemberIdOid());
			mbrUserAuthEntry.setEndUserAuthDate(mua.getEndUserAuthDate());
			mbrUserAuthEntry.setEntMbrUserCode(sdrUser);
			mbrUserAuthEntry.setEntranceDate(new MKKDateTime(true).toDateString());
			mbrUserAuthEntry.setGrantEntryOid(mua.getObjid());
			mbrUserAuthEntry.setMbrUserCodeOid(mua.getMbrUser().getObjid());
			mbrUserAuthEntry.setMsgFunctionOid(mua.getMsgFunction());
			mbrUserAuthEntry.setOpStat(KSPConstants.ONAY);
			mbrUserAuthEntry.setOpType(KSPConstants.ORDER_TYPE_CANCEL);
			EntityUtil.saveOrUpdateEntity(mbrUserAuthEntry);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * 
	 * @param 	msgFuncOid
	 * @throws 	KSPException
	 */
	private static void deleteNotifMbrMailAddress(String msgFuncOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<?> updateQuery = session.createQuery("update NotifMbrMailAddress nma set nma.recordStatus = :recordStatus where nma.recordStatus = 'A' and nma.msgFunctionOid = :msgFunctionOid");
			updateQuery.setParameter(QUERY_PARAM_RECORD_STATUS, 	KSPConstants.STATUS_DELETED);
			updateQuery.setParameter(QUERY_PARAM_MSG_FUNCTION_OID,	msgFuncOid);
			
			int updatedRecordCount = updateQuery.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, String.format("deleteNotifMbrMailAddress [ %s ] >> %d record(s) update", "", updatedRecordCount));			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * 
	 * @param 	msgType
	 * @param 	msgPurpose
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static List<MbrRoleDef> getRoleByMsgTypeAndFunction(String msgType, String msgPurpose) throws KSPException {
		List<MbrRoleDef> mbrRoleDefList = null;
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select mbrRoleDef                                      ");
			queryBuilder.append("   from MbrRoleDef mbrRoleDef                           ");
			queryBuilder.append("  where mbrRoleDef.msgFunction.msgFunction=:msgFunc     ");
			queryBuilder.append("    and mbrRoleDef.msgFunction.msgType.msgType=:msgType ");
			
			Query<MbrRoleDef> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_FUNC, msgPurpose);
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgType);

			mbrRoleDefList = query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return mbrRoleDefList;
	}
	
	/**
	 * Verilen Mesaj Tipi ve MesaJ işlevine göre MBR_USER_AUTH tablosundan ilgili kayıtları getirir.
	 * 
	 * @param 	type
	 * @param 	purpose
	 * @return 	mbrUserAuthList
	 * @throws 	Exception
	 */
	@SuppressWarnings("unchecked")
	private static List<MbrUserAuth> getMbrUserAuthByTypeAndPurpose(String type, String purpose) throws KSPException {

		List<MbrUserAuth> mbrUserAuthList = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<MbrUserAuth> query = session.createQuery("select auth from MbrUserAuth auth where auth.msgFunction.msgType.msgType =:msgType and auth.msgFunction.msgFunction =:msgFunction");

			query.setParameter(QUERY_PARAM_MSG_TYPE, type);
			query.setParameter(QUERY_PARAM_MSG_FUNCTION, purpose);
			mbrUserAuthList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return mbrUserAuthList;
	}

	/**
	 * Verilen Mesaj Tipi ve MesaJ işlevine göre DepartmentsMsgFuncDesc tablosundan ilgili kayıtları getirir.
	 * 
	 * @param 	type
	 * @param 	purpose
	 * @return 	departmentsMsgFuncDescList
	 * @throws 	Exception
	 */
	@SuppressWarnings("unchecked")
	private static List<DepartmentsMsgFuncDesc> getDepartmentMsgFunctionsByTypeAndPurpose(String type, String purpose) throws KSPException {

		List<DepartmentsMsgFuncDesc> departmentsMsgFuncDescList = null;
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select d                                       ");
			queryBuilder.append("   from DepartmentsMsgFuncDesc as d             ");
			queryBuilder.append("  where d.msgFunction.msgType.msgType =:msgType ");
			queryBuilder.append("    and d.msgFunction.msgFunction =:msgCode     ");

			Query<DepartmentsMsgFuncDesc> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_TYPE, type);
			query.setParameter(QUERY_PARAM_MSG_CODE, purpose);

			departmentsMsgFuncDescList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return departmentsMsgFuncDescList;
	}

	/**
	 * Verilen Mesaj Tipi ve MesaJ işlevine göre DepartmentsMsgFuncDesc tablosundan ilgili kayıtları getirir.
	 * 
	 * @param 	type
	 * @param 	purpose
	 * @return 	departmentsMsgFuncDescEntriesList
	 * @throws 	Exception
	 */
	@SuppressWarnings("unchecked")
	private static List<DepartmentsMsgFuncDescEntries> getDepartmentMsgFunctionsByTypeAndPurposeEntries(String type, String purpose) throws KSPException {
		
		List<DepartmentsMsgFuncDescEntries> departmentsMsgFuncDescEntriesList = null;
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select d                                       ");
			queryBuilder.append("   from DepartmentsMsgFuncDescEntries as d      ");
			queryBuilder.append("  where d.msgFunction.msgType.msgType =:msgType ");
			queryBuilder.append("    and d.msgFunction.msgFunction =:msgCode     ");
			queryBuilder.append("    and d.opStat =:opStat                       ");

			Query<DepartmentsMsgFuncDescEntries> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_TYPE, type);
			query.setParameter(QUERY_PARAM_MSG_CODE, purpose);
			query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.OP_STAT_GIRIS);

			departmentsMsgFuncDescEntriesList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return departmentsMsgFuncDescEntriesList;
	}

	/**
	 * Verilen Mesaj Tipi ve MesaJ işlevine göre MBR_USER_AUTH_ENTRIES tablosundan ilgili kayıtları getirir.
	 * 
	 * @param 	type
	 * @param 	purpose
	 * @param 	opStat
	 * @return 	mbrUserAuthEntriesList
	 * @throws 	Exception
	 */
	@SuppressWarnings("unchecked")
	private static List<MbrUserAuthEntries> getMbrUserAuthEntriesByTypeAndPurposeAndOpStat(String type, String purpose, String opStat) throws KSPException {
		List<MbrUserAuthEntries> mbrUserAuthEntriesList = null;
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select auth                                          ");
			queryBuilder.append("    from MbrUserAuthEntries auth                       ");
			queryBuilder.append("   where auth.msgFunctionOid.msgType.msgType =:msgType ");
			queryBuilder.append("     and auth.msgFunctionOid.msgFunction =:msgFunction ");
			
			if (StringUtils.isNotEmpty(opStat)) {
				queryBuilder.append(" and auth.opStat =:opStat                          ");
			}
			
			Query<MbrUserAuthEntries> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_TYPE, type);
			query.setParameter(QUERY_PARAM_MSG_FUNCTION, purpose);
			if (StringUtils.isNotEmpty(opStat)) {
				query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			}

			mbrUserAuthEntriesList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return mbrUserAuthEntriesList;
	}
	
	/**
	 * Kullanıcı tipi, mesaj işlevi ve mesaj tipine göre ilgili kayıtları MSG_USERTYPE_AUTH tablosundan siler. Ayrıca MbrUserAuthEntries tablosuna silinen herbir kayıt için onaylanmış bir güncelleme
	 * giriş kaydı oluşturur
	 * 
	 * @param 	userType
	 * @param 	msgFunction
	 * @param 	msgType
	 * @throws 	Exception
	 */
	@SuppressWarnings("unchecked")
	private static void deleteAuthorityByUserTypeForYT23(String userType, String msgFunctionCode, String msgType, MbrUserAuthEntries recordEntries) throws KSPException {		
		try {
			MbrUserAuth mbrUserAuth = null;
			MbrUserAuthEntries mbrUserAuthEntries = null;
			MbrUser mbrUser = null;
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select mbrAuth, mbrUser                                                        ");
			queryBuilder.append("  from MsgMbrMatrix as matrix, MbrUser as mbrUser, MbrUserAuth mbrAuth          ");
			queryBuilder.append(" where matrix.userType = mbrUser.mbrUserType.userMbrType                        ");
			queryBuilder.append("   and mbrAuth.mbrUser = mbrUser.objid                                          ");
			queryBuilder.append("   and matrix.msgFunction.msgType.msgType = mbrAuth.msgFunction.msgType.msgType ");
			queryBuilder.append("   and matrix.msgFunction = mbrAuth.msgFunction                                 ");
			queryBuilder.append("   and matrix.msgFunction.msgFunction=:msgFunction                              ");
			queryBuilder.append("   and matrix.userType=:userType                                                ");
			queryBuilder.append("   and matrix.msgFunction.msgType.msgType=:msgType                              ");
					
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_FUNCTION, msgFunctionCode);
			query.setParameter(QUERY_PARAM_USER_TYPE, userType);
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgType);

			List<Object[]> list = query.list();
			
			for (Object[] object : list) {
				mbrUserAuthEntries = (MbrUserAuthEntries) recordEntries.clone();
				mbrUserAuth = (MbrUserAuth) object[0];
				mbrUser = (MbrUser) object[1];
				// ilgili kayıt için entries tablosuna kayıt atılır.
				mbrUserAuthEntries.setGrantEntryOid(mbrUserAuth.getObjid());
				mbrUserAuthEntries.setAuthMbrIdOid(mbrUser.getMbrIdOid());
				mbrUserAuthEntries.setMbrUserCodeOid(mbrUser.getObjid());
				mbrUserAuth.setRecordStatus(KSPConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(mbrUserAuth);
				EntityUtil.saveOrUpdateEntity(mbrUserAuthEntries);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
}