package tr.com.mkk.ksp.member;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PHONE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATEMENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TODAY;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateLogs;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MbrCodeMasterUpdate;
import tr.com.mkk.ksp.member.orm.MbrCodeUpdate;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.UpdatedMbrCode;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
/**
 * @author merden
 * @param spin
 * @throws KSPException MEMBER_UPDATE_BATCH
 */
@Component(name = MksComponent.Member)
public class TU94 {

	private static final String ENV_MKS  = "MKS";
	private static final String ENV_VERA = "VERA";
			
	/**
	 * <b>Servis adi: </b>MEMBER_UPDATE_BATCH <br>
	 * <b>Amac: </b>TU94 Üye Kodu Güncelleme Batch <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=37192119 <br>
	 * <b>Input: </b>SP() <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MEMBER_UPDATE_BATCH)
	public SP memberUpdateBatch(SP spin) throws KSPException {
		int orderSum = 0;
		try {
			Session session = HibernateUtil.getSession();
			
			String key = "";
			String oldColumnName = "";
			String setMbrIdStatement = "";
			String whereMbrIdStatement = "";
			HashMap<String, String> tableMap = new HashMap<>();
			HashMap<String, String> tableMapVera = new HashMap<>();
			StringBuilder setSB = new StringBuilder();
			StringBuilder whereSB = new StringBuilder();
			StringBuilder updateSB = new StringBuilder();
			List<SP> errorNotifList = null;
			List<Member> memberList = new ArrayList<>();

			Query<MbrCodeMasterUpdate> query = session.createQuery("select mcmu from MbrCodeMasterUpdate mcmu");
			List<MbrCodeMasterUpdate> tableList = query.list();
			orderSum += tableList.size();
			
			for (MbrCodeMasterUpdate mbrCodeMaster : tableList) {
				key = mbrCodeMaster.getTableName();
				oldColumnName = "";
				if (StringUtils.equals(mbrCodeMaster.getEnvironment(), ENV_VERA)) {
					if (tableMapVera.containsKey(key)) {
						oldColumnName =  tableMapVera.get(key);
						tableMapVera.remove(key);
						tableMapVera.put(key,  (oldColumnName + "~" + mbrCodeMaster.getColumnName()));
					}
					else
						tableMapVera.put(key,  (mbrCodeMaster.getColumnName()));
				}
				else {
					if (tableMap.containsKey(key)) {
						oldColumnName =  tableMap.get(key);
						tableMap.remove(key);
						tableMap.put(key,  (oldColumnName + "~" + mbrCodeMaster.getColumnName()));
					}
					else
						tableMap.put(key,  (mbrCodeMaster.getColumnName()));
				}
			}

			Query<MbrCodeUpdate> mbrCodeUpdateQuery = session.createQuery("select mcu from MbrCodeUpdate mcu where mcu.opStat = 'ON' and trunc(mcu.updateDate) = :today");
			mbrCodeUpdateQuery.setParameter(QUERY_PARAM_TODAY, new MKKDateTime().getTime());
			List<MbrCodeUpdate> mbrCodeUpdateList = mbrCodeUpdateQuery.list();

			StringBuilder lmtIssueSB = new StringBuilder("");
			
			for (MbrCodeUpdate mbrCode : mbrCodeUpdateList) {
				orderSum++;

				UpdatedMbrCode umc = new UpdatedMbrCode();
				umc.setNewMbrId(mbrCode.getNewMbrId());
				umc.setOldMbrId(mbrCode.getOldMbrId());
				umc.setTradeRegDate(mbrCode.getTradeRegDate());
				umc.setUpdatedDate(new MKKDateTime().getDateTime());
				EntityUtil.saveOrUpdateEntity(umc);
				session.flush();

				setSB.append("'" + mbrCode.getOldMbrId() + "'," + "'" + mbrCode.getNewMbrId() + "',");
				whereSB.append("'" + mbrCode.getOldMbrId() + "',");
				HibernateUtil.evict(umc);
				HibernateUtil.evict(mbrCode);

				// Empty builder
				lmtIssueSB.setLength(0);
				
				lmtIssueSB.append("UPDATE LMT_ISSUE_LIMITS ");
				lmtIssueSB.append("   SET ISSUE_LIMIT_NO = REPLACE(ISSUE_LIMIT_NO, '" + mbrCode.getOldMbrId() + "' , '" + mbrCode.getNewMbrId() + "' )");
				lmtIssueSB.append(" WHERE SUBSTR(ISSUE_LIMIT_NO,1,LENGTH('" + mbrCode.getOldMbrId() + "')) = '" + mbrCode.getOldMbrId() + "' ");
				
				callUpdateMemberTable(KSPConstants.MKKDS, "LMT_ISSUE_LIMITS", lmtIssueSB.toString());
				
				// Güncellenen Üyenin kullanıcı bilgilerine, üye değişikliği olduğuna dair log kaydı atılır.
				errorNotifList = updateMbrUserLogs(mbrCode.getOldMbrId(), mbrCode.getNewMbrId(), spin.getAsString("SENDER"), spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));

				// Uye tanımlama acl bildirimi
				Member updateMember = MemberUtil.getMember(mbrCode.getOldMbrId(), "", "", "", "", "", "");
				if (updateMember != null) {
					MemberUtil.notifPortalParamsForAcl(spin, updateMember, MemberConstants.MSG_PURPOSE_UPDATE_MEMBER_APPROVE_PORTAL, mbrCode.getNewMbrId());

					memberList.add(updateMember);
				}
				else
					MkkLogger.log(MkkLevel.WARN, "memberUpdateBatch >> [ " + mbrCode.getOldMbrId() + " ] için tanımlı üye bulunamadı !");
			}
			
			session.flush();

			setMbrIdStatement   = StringUtils.stripEnd(setSB.toString(), ",");
			whereMbrIdStatement = StringUtils.stripEnd(whereSB.toString(), ",");

			String[] columnArray = null;
			String columnNames = null;

			if (!setMbrIdStatement.equals("") && !whereMbrIdStatement.equals("")) {
				columnArray = null;
				columnNames = null;
				for (Map.Entry<String, String> entry : tableMap.entrySet()) {
					columnNames = entry.getValue();
					columnArray = columnNames.split("~");
					for (int j = 0; j < columnArray.length; j++) {
						// Empty builder
						updateSB.setLength(0);
						
						updateSB.append("UPDATE " + entry.getKey()+ " SET ");
						updateSB.append(columnArray[j] + "= DECODE (" + columnArray[j] + "," + setMbrIdStatement + ") ");
						updateSB.append(" WHERE " + columnArray[j] + " IN (" + whereMbrIdStatement + ")");
						
						callUpdateMemberTable(ENV_MKS, entry.getKey(), updateSB.toString());
					}
				}

				columnArray = null;
				columnNames = null;
				for (Map.Entry<String, String> entryVera : tableMapVera.entrySet()) {
					columnNames =  entryVera.getValue();
					columnArray = columnNames.split("~");
					for (int j = 0; j < columnArray.length; j++) {
						// Empty builder
						updateSB.setLength(0);
						
						updateSB.append("UPDATE VERA." + entryVera.getKey() + " SET ");
						updateSB.append(columnArray[j] + "= DECODE (" + columnArray[j] + "," + setMbrIdStatement + ") ");
						updateSB.append(" WHERE " + columnArray[j] + " IN (" + whereMbrIdStatement + ")");
						
						callUpdateMemberTable(ENV_VERA, entryVera.getKey(), updateSB.toString());
					}
				}
			}

			// Vera title update
			setMbrIdStatement = "";
			whereMbrIdStatement = "";

			query = session.createQuery("select mcmu from MbrCodeMasterUpdate mcmu where mcmu.environment = 'VERA'");
			tableList = query.list();
			orderSum += tableList.size();
			
			key = "";
			tableMapVera = new HashMap<>();
			for (MbrCodeMasterUpdate mbrCodeMaster : tableList) {
				key = mbrCodeMaster.getTableName();
				oldColumnName = "";
				if (tableMapVera.containsKey(key)) {
					oldColumnName = tableMapVera.get(key);
					tableMapVera.remove(key);
					tableMapVera.put(key, (oldColumnName + "~" + mbrCodeMaster.getColumnName()));
				}
				else {
					tableMapVera.put(key, (mbrCodeMaster.getColumnName()));
				}
			}

			Query<UpdatedMbrCode> updatedMbrCodeQuery = session.createQuery("select umc from UpdatedMbrCode umc where trunc(umc.updatedDate) = :today");
			updatedMbrCodeQuery.setParameter(QUERY_PARAM_TODAY, new MKKDateTime().getTime());
			List<UpdatedMbrCode> updatedMbrCodeList = updatedMbrCodeQuery.list();

			for (UpdatedMbrCode upc : updatedMbrCodeList) {
				orderSum++;
				if (StringUtils.isNotEmpty(upc.getNewMbrTitle())) {
					setSB.append("'" + upc.getNewMbrId() + "'," + "'" + upc.getNewMbrTitle() + "',");
					whereSB.append("'" + upc.getNewMbrId() + "',");
				}
			}

			setMbrIdStatement = StringUtils.stripEnd(setSB.toString(), ",");
			whereMbrIdStatement = StringUtils.stripEnd(whereSB.toString(), ",");

			if (!setMbrIdStatement.equals("") && !whereMbrIdStatement.equals("")) {
				Iterator<String> tableIterator = tableMapVera.keySet().iterator();
				columnArray = null;
				columnNames = null;
				for (Map.Entry<String, String> entryVera : tableMapVera.entrySet()) {
					columnNames =  entryVera.getValue();
					columnArray = columnNames.split("~");
					for (int j = 0; j < columnArray.length; j++) {
						// Empty builder
						updateSB.setLength(0);
						
						updateSB.append("UPDATE VERA." + entryVera.getKey() + " SET ");
						updateSB.append("MBR_TITLE = DECODE (" + columnArray[j] + ", " + setMbrIdStatement + ") ");
						updateSB.append(" WHERE " + columnArray[j] + " IN (" + whereMbrIdStatement + ")");
						
						callUpdateMemberTable(ENV_VERA, entryVera.getKey(), updateSB.toString());
					}
				}

				while (tableIterator.hasNext()) {
					key = tableIterator.next();
					for (Map.Entry<String, String> map : tableMapVera.entrySet()) {
						columnNames = map.getValue();
						columnArray = columnNames.split("~");
						for (int j = 0; j < columnArray.length; j++) {
							// Empty builder
							updateSB.setLength(0);

							updateSB.append("UPDATE VERA." + key + " SET ");
							updateSB.append("MBR_TITLE = DECODE (" + columnArray[j] + ", " + setMbrIdStatement + ") ");
							updateSB.append(" WHERE " + columnArray[j] + " IN (" + whereMbrIdStatement + ")");
							
							callUpdateMemberTable(ENV_VERA, key, updateSB.toString());
						}
					}
				}
			}

			if (errorNotifList != null && !errorNotifList.isEmpty()) {
				String errorCode;
				for (SP notifSP : errorNotifList) {
					errorCode = notifSP.getAsString("ERROR_CODE");
					MemberUtil.makeNotification(errorCode, "1",
					        spin.getAsString(PARAM_KEY_MESSAGE_OID),
					        (errorCode.equals(ErrorConstants._0000_errorCode) ? MemberConstants.PURPOSE_TU94_USER_PHONE_NUMBER_EMPTY : MemberConstants.PURPOSE_TU94_SEND_SMS_FAILURE),
					        "", KSPConstants.MKK_CODE, notifSP, true, KSPConstants.UYE);
				}
			}
			
			// Bildirim sistemi üye değişikliklerini alsın diye cache reset çağrılır
			CacheUtil.refreshCache(Member.class, spin.getAsString(PARAM_KEY_MESSAGE_OID));

			MemberUtil.makeNotification(ErrorConstants._0000_errorCode, "1", spin.getAsString(PARAM_KEY_MESSAGE_OID),
					spin.getAsString(PARAM_KEY_PURPOSE), spin.getAsString(PARAM_KEY_SENDER_REFERENCE), spin.getAsString(PARAM_KEY_SENDER_MEMBER),
					spin, true, KSPConstants.UYE);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "memberUpdateBatch method failed !!", e);
			
			KSPException kspExc = new KSPException(e);
			MemberUtil.makeNotification(kspExc.getCode(), "1", spin.getAsString(PARAM_KEY_MESSAGE_OID),
						spin.getAsString(PARAM_KEY_PURPOSE), spin.getAsString(PARAM_KEY_SENDER_REFERENCE), spin.getAsString(PARAM_KEY_SENDER_MEMBER),
						spin, true, KSPConstants.UYE);

			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return new SP();
	}

	/**
	 * İletilen güncelleme isteğini native sql ile gerçekleştirir
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MEMBER_UPDATE_TABLE)
	public SP memberUpdateTable(SP spin) throws KSPException {
		Connection conn = null;
		PreparedStatement stmt = null;
		try {
			conn = JdbcUtil.getConnection(StringUtils.equals(spin.getAsString(PARAM_KEY_ENV), ENV_VERA) ? KSPConstants.VERADS : KSPConstants.MKKDS);
			stmt = conn.prepareStatement(spin.getAsString(PARAM_KEY_STATEMENT));
			stmt.executeUpdate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		
		return new SP();
	}

	/**
	 * 
	 * @param oldMbrId
	 * @param newMbrId
	 * @param sender
	 * @param messageOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<SP> updateMbrUserLogs(String oldMbrId, String newMbrId, String sender, String messageOid) throws KSPException {
		List<SP> errorNotifList = new ArrayList<>();
		try {
			Session session = HibernateUtil.getSession();

			MbrUser entUser = new MbrUserModel().findMbrUserByMbrUsercode(sender);

			Query<MbrUser> query = session.createQuery("select mbrUser from MbrUser mbrUser, Member m where m.objid = mbrUser.mbrIdOid and m.mbrId = :oldMbrId ");
			query.setParameter("oldMbrId", oldMbrId);
			List<MbrUser> mbrUserList  = query.list();
			for (MbrUser user : mbrUserList) {
				MbrUserUpdateEntries userUpEntry = new MbrUserUpdateEntries();
				userUpEntry.setMbrUserCodeOid(user.getObjid());
				userUpEntry.setMbrIdOid(user.getMbrIdOid());
				userUpEntry.setOpType(KSPConstants.PROCESS_TYPE_UPDATE);
				userUpEntry.setOpStat(KSPConstants.ONAY);
				userUpEntry.setMbrUserType(user.getMbrUserType());
				userUpEntry.setMernis(user.getMernis());
				userUpEntry.setMbrUserOpStat(KSPConstants.AKTIF);
				userUpEntry.setFirstName(user.getFirstName());
				userUpEntry.setLastName(user.getLastName());
				userUpEntry.setAgentTypeOid(user.getAgentTypeOid());
				userUpEntry.setEmail(user.getEmail());
				userUpEntry.setCountryCodeOid(user.getCountryCodeOid());
				userUpEntry.setEntranceDate(new MKKDateTime(true).toDateString());
				userUpEntry.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
				userUpEntry.setDepartmentInfo(user.getDepartmentInfo());
				userUpEntry.setEntMbrUserCode(entUser);
				userUpEntry.setPortalUser(user.getPortalUser());
				userUpEntry.setVerify(user.getVerify());
				
				EntityUtil.saveOrUpdateEntity(userUpEntry);
				
				user.setMbrUsercode(user.getMbrUsercode().replace(oldMbrId, newMbrId));
				
				EntityUtil.saveOrUpdateEntity(user);
				session.flush();

				mbrUserUpdateLogger(oldMbrId, newMbrId, userUpEntry.getObjid());

				SP notifSP = new SP();
				notifSP.put(PARAM_KEY_NEW_MBR_ID, newMbrId);
				notifSP.put(PARAM_KEY_USER_CODE , user.getMbrUsercode());
				notifSP.put(PARAM_KEY_FIRST_NAME, user.getFirstName());
				notifSP.put(PARAM_KEY_LAST_NAME , user.getLastName());
				notifSP.put(PARAM_KEY_TITLE     , user.getTitle());

				// Send user password
				if (StringUtils.isNotBlank(user.getTel()) && (user.getOpStat().equals(KSPConstants.USER_ACTIVE) || user.getOpStat().equals(KSPConstants.USER_PASSIVE))) {
					try {
						sendUserPassword(user.getMbrUsercode(), user.getMbrIdOid(), user.getTel(), messageOid);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, user.getMbrUsercode() + " icin sifre gonderirken hata alindi.", e);

						notifSP.put(PARAM_KEY_ERROR_CODE, new KSPException(e).getCode());
						errorNotifList.add(notifSP);
					}
				}
				else {
					notifSP.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
					errorNotifList.add(notifSP);
				}
			}
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return errorNotifList;
	}

	/**
	 * 
	 * @param oldMbrId
	 * @param newMbrId
	 * @param objid
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void mbrUserUpdateLogger(String oldMbrId, String newMbrId, String objid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			MbrUserUpdateLogs mbrUserUpdateLogs;
			
			Query<String> query = session.createQuery("select objid from MbrUserFields usrFields where usrFields.keyCode = :mbrId");
			query.setParameter(QUERY_PARAM_MBR_ID, MemberConstants.FIELD_MBR_ID);
			List<String> list = query.list();
			
			String mbrUserFieldOid = null;
			if (!list.isEmpty())
				mbrUserFieldOid = list.get(0);

			if (!newMbrId.equals(oldMbrId)) {
				mbrUserUpdateLogs = new MbrUserUpdateLogs();
				mbrUserUpdateLogs.setMbrUserFieldsOid(mbrUserFieldOid);
				mbrUserUpdateLogs.setMbrUserUpdateEntriesOid(objid);
				mbrUserUpdateLogs.setNewValue(newMbrId);
				mbrUserUpdateLogs.setOldValue(oldMbrId);
				
				EntityUtil.saveOrUpdateEntity(mbrUserUpdateLogs);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param userCode
	 * @param mbrIdOid
	 * @param phoneNumber
	 * @param messageOid
	 * @throws KSPException
	 */
	private static void sendUserPassword(String userCode, String mbrIdOid, String phoneNumber, String messageOid) throws KSPException {
		try {
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_SEND_USER_PASSWORD);
			serviceSP.put(PARAM_KEY_USER_CODE   , userCode);
			serviceSP.put(PARAM_KEY_MEMBER_CODE , CacheHelper.getCacheByOid(mbrIdOid, Member.class).getMbrId());
			serviceSP.put(PARAM_KEY_PHONE_NUMBER, phoneNumber);
			serviceSP.put(PARAM_KEY_MESSAGE_OID , messageOid);

			ServiceExecuter.execute(serviceSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * MEMBER_UPDATE_TABLE servisini çağrır
	 * 
	 * @param env
	 * @param tableName
	 * @param updateStmt
	 * @throws KSPException
	 */
	private static void callUpdateMemberTable(String env, String tableName, String updateStmt) throws KSPException {
		MkkLogger.log(MkkLevel.INFO, String.format("callUpdateMemberTable >> Updating MemberTable : Env [ %s ] TableName [ %s ] SQL [ %s ]", env, tableName, updateStmt));
		
		SP updateSP = new SP();
		updateSP.setServiceName(MksServiceEnum.MEMBER_UPDATE_TABLE);
		updateSP.put(PARAM_KEY_TABLE    , tableName);
		updateSP.put(PARAM_KEY_ENV      , env);
		updateSP.put(PARAM_KEY_STATEMENT, updateStmt);
		
		ServiceExecuter.executeInNewTx(updateSP);
	}
}