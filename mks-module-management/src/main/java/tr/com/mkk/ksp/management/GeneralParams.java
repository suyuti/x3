package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.CryptUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.GeneralParam;
import tr.com.mkk.ksp.common.orm.GeneralParamEntry;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;

@Component(name = MksComponent.Management)
public class GeneralParams implements ErrorConstants {

	@MksService(serviceName = MksServiceEnum.MKK_COMMON_ADD_GENERAL_PARAM)
	public SP processAddGeneralParam(SP spIn) throws KSPException {
		checkUserTypeIsMKK(spIn);

		// Create new entry record
		createEntryRecord(KSPConstants.OP_STAT_GIRIS, null,
		        spIn.getAsString(PARAM_KEY_KEY_CODE),
		        spIn.getAsString(PARAM_KEY_KEY_VALUE),
		        spIn.getAsString(PARAM_KEY_KEY_DESC),
		        spIn.getAsString(PARAM_KEY_PARAM_TYPE),
		        spIn.get(PARAM_KEY_ENCRYPTED).toBoolean(),
		        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
		        spIn.getAsString(PARAM_KEY_UPDATE_REASON));

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.MKK_COMMON_UPDATE_GENERAL_PARAM)
	public SP processUpdateGeneralParam(SP spIn) throws KSPException {
		try {
			checkUserTypeIsMKK(spIn);

			Session session = HibernateUtil.getSession();

			GeneralParam updateGeneralParam = session.get(GeneralParam.class, spIn.getAsString(PARAM_KEY_OBJID));
			if (updateGeneralParam == null)
				throw new KSPException(ErrorConstants.MN16_errorCode, "Genel parametre tanımlı olmalıdır");

			if (checkEntryRecordIsExists(updateGeneralParam.getKeyCode(), new String[] { KSPConstants.OP_STAT_GUNCELLEME, KSPConstants.OP_STAT_SILME }))
				throw new KSPException(ErrorConstants.MN20_errorCode, "Güncelleme veya Silme Giriş durumunda onay bekleyen kayıt bulunmamalıdır");

			// Create new entry record
			createEntryRecord(KSPConstants.OP_STAT_GUNCELLEME,
			        updateGeneralParam.getObjid(),
			        spIn.getAsString(PARAM_KEY_KEY_CODE),
			        spIn.getAsString(PARAM_KEY_KEY_VALUE),
			        spIn.getAsString(PARAM_KEY_KEY_DESC),
			        spIn.getAsString(PARAM_KEY_PARAM_TYPE),
			        spIn.get(PARAM_KEY_ENCRYPTED).toBoolean(),
			        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
			        spIn.getAsString(PARAM_KEY_UPDATE_REASON));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.MKK_COMMON_DELETE_GENERAL_PARAM)
	public SP processDeleteGeneralParam(SP spIn) throws KSPException {
		try {
			checkUserTypeIsMKK(spIn);

			Session session = HibernateUtil.getSession();

			GeneralParam deletedGeneralParam = session.get(GeneralParam.class, spIn.getAsString(PARAM_KEY_OBJID));
			if (deletedGeneralParam == null)
				throw new KSPException(ErrorConstants.MN16_errorCode, "Genel parametre tanımlı olmalıdır");

			if (checkEntryRecordIsExists(deletedGeneralParam.getKeyCode(), new String[] { KSPConstants.OP_STAT_GUNCELLEME }))
				throw new KSPException(ErrorConstants.MN19_errorCode, "Güncelleme Giriş durumunda onay bekleyen kayıt bulunmamalıdır");

			// Create new entry record
			createEntryRecord(KSPConstants.OP_STAT_SILME,
			        deletedGeneralParam.getObjid(),
			        deletedGeneralParam.getKeyCode(),
			        deletedGeneralParam.getKeyValue(),
			        deletedGeneralParam.getKeyDesc(),
			        deletedGeneralParam.getParamType(),
			        deletedGeneralParam.isEncrypted(),
			        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
			        deletedGeneralParam.getUpdateReason());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.MKK_COMMON_APPROVE_GENERAL_PARAM)
	public SP approveGeneralParam(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			checkUserTypeIsMKK(spIn);

			String entryOid = spIn.getAsString(PARAM_KEY_ENTRY_OID);
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			Session session = HibernateUtil.getSession();

			GeneralParamEntry entryRecord = session.get(GeneralParamEntry.class, entryOid);
			if(entryRecord == null)
				throw new KSPException(ErrorConstants.MN18_errorCode, "Kaydın durumu GR, GN veya SG olmalıdır.");
			
			if (entryRecord.getParamType().equals(ManagementConstants.GENERAL_PARAM_PARAM_TYPE_APPLICATION)
					&& entryRecord.getMbrUserCodeOid().equals(spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_OID))) {
				throw new KSPException(YT118_errorCode, "Giriş yapan kullanıcı ile Onay / Red işlemi yapılamaz.");
			}

			String newGeneralParamOid = "";
			String deletedGeneralParamOid = "";
			if (KSPConstants.OP_STAT_GIRIS.equals(entryRecord.getOpStat())) {
				// Check again
				checkKeyCodeIsExists(entryRecord.getKeyCode(), "");

				// Create New General Param
				GeneralParam newGeneralParam = new GeneralParam(entryRecord);
				session.save(newGeneralParam);

				newGeneralParamOid = newGeneralParam.getObjid();
			}
			else if (KSPConstants.OP_STAT_GUNCELLEME.equals(entryRecord.getOpStat())) {
				// Check again
				checkKeyCodeIsExists(entryRecord.getKeyCode(), entryRecord.getGeneralParamOid());

				// Delete current record
				deletedGeneralParamOid = entryRecord.getGeneralParamOid();
				deleteGeneralParam(deletedGeneralParamOid);

				// Create New General Param
				GeneralParam newGeneralParam = new GeneralParam(entryRecord);
				session.save(newGeneralParam);

				newGeneralParamOid = newGeneralParam.getObjid();
			}
			else if (KSPConstants.OP_STAT_SILME.equals(entryRecord.getOpStat())) {
				// Delete current record
				deletedGeneralParamOid = entryRecord.getGeneralParamOid();
				deleteGeneralParam(deletedGeneralParamOid);
			}
			else
				throw new KSPException(ErrorConstants.MN18_errorCode, "Kaydın durumu GR, GN veya SG olmalıdır.");

			entryRecord.setApproveMsgIdOid(messageOid);
			entryRecord.setOpStat(KSPConstants.OP_STAT_ONAY);
			session.update(entryRecord);
			session.flush();

			spOut.put("NEW_OID", newGeneralParamOid);
			spOut.put("DELETED_OID", deletedGeneralParamOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.MKK_COMMON_CANCEL_GENERAL_PARAM)
	public SP cancelGeneralParam(SP spIn) throws KSPException {
		try {
			checkUserTypeIsMKK(spIn);

			String entryOid = spIn.getAsString(PARAM_KEY_ENTRY_OID);
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			Session session = HibernateUtil.getSession();

			GeneralParamEntry entryRecord = session.get(GeneralParamEntry.class, entryOid);
			
			if (entryRecord.getParamType().equals(ManagementConstants.GENERAL_PARAM_PARAM_TYPE_APPLICATION)
					&& entryRecord.getMbrUserCodeOid().equals(spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_OID))) {
				throw new KSPException(YT118_errorCode, "Giriş yapan kullanıcı ile Onay / Red işlemi yapılamaz.");
			}
			
			entryRecord.setApproveMsgIdOid(messageOid);
			entryRecord.setOpStat(KSPConstants.OP_STAT_IPTAL);
			session.update(entryRecord);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private void createEntryRecord(String opStat, String generalParamOid, String keyCode, String keyValue, String keyDesc, String paramType, boolean isEncrpted, String messageOid, String updateReason) throws KSPException {
		try {
			// Check KeyCode
			if (!KSPConstants.OP_STAT_SILME.equals(opStat))
				checkKeyCodeIsExists(keyCode, generalParamOid);

			Session session = HibernateUtil.getSession();

			GeneralParamEntry newEntry = new GeneralParamEntry();
			newEntry.setKeyCode(keyCode);
			newEntry.setKeyDesc(keyDesc);
			newEntry.setOpStat(opStat);
			newEntry.setParamType(paramType);
			newEntry.setEntryMsgIdOid(messageOid);
			newEntry.setMbrUserCodeOid(CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_OID).toString());
			newEntry.setUpdateReason(updateReason);
			
			if (StringUtils.isNotBlank(generalParamOid))
				newEntry.setGeneralParamOid(generalParamOid);

			if (isEncrpted) {
				newEntry.setKeyValue(CryptUtil.encryptData(keyValue));
				newEntry.setEncrypted(KSPConstants.AKTIF);
			}
			else {
				newEntry.setKeyValue(keyValue);
				newEntry.setEncrypted(KSPConstants.PASIF);
			}

			session.save(newEntry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static String deleteGeneralParam(String generalParamOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			GeneralParam deletedGeneralParam = session.get(GeneralParam.class, generalParamOid);
			if (deletedGeneralParam == null)
				throw new KSPException(ErrorConstants.MN16_errorCode, "Genel parametre tanımlı olmalıdır");

			deletedGeneralParam.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(deletedGeneralParam);

			return deletedGeneralParam.getObjid();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	private boolean checkEntryRecordIsExists(String keyCode, String[] opStats) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select 1 from GeneralParamEntry gpe where gpe.keyCode = :keyCode and opStat in (:opStatList)");
			query.setParameter("keyCode", keyCode);
			query.setParameterList("opStatList", opStats);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	private void checkKeyCodeIsExists(String keyCode, String currentObjid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String queryStr = "select 1 from GeneralParam as gp where gp.keyCode=:keyCode";
			if (StringUtils.isNotBlank(currentObjid))
				queryStr += " and objid <> :currentObjid";

			Query<?> query = session.createQuery(queryStr);
			query.setParameter("keyCode", keyCode);
			if (StringUtils.isNotBlank(currentObjid))
				query.setParameter("currentObjid", currentObjid);

			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.MN17_errorCode, "Aynı koda sahip genel parametre tanımlı olmamalıdır");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private void checkUserTypeIsMKK(SP spIn) throws KSPException {
		if (!spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE).equals(KSPConstants.MKK_CODE))
			throw new KSPException(ErrorConstants.M048_errorCode, "Mesajı gönderen kullanıcı MKK kullanıcısı olmalıdır");
	}

}