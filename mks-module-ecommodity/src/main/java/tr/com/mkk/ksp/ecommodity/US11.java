package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPACITY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_CAPACITY_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CAPACITY_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COMM_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OLD_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_OID;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECBranch;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchCpcity;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchLog;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchSubCapacity;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchSuspendedDate;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchUserAuth;
import tr.com.mkk.ksp.ecommodity.orm.ECLdwhDetail;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US11 implements USConstants {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_US11_ELUS_APPROVE_BRANCH)
	public SP approve(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			String selection = spIn.getAsString(SELECTION);
			/**
			 * ADRES ONAY İŞLEMLERİ
			 */

			session = HibernateUtil.getSession();

			if (selection.equals(USConstants.SELECTION_ADDRESS)) {
				String opType = spIn.getAsString(OP_TYPE);
				String branchOpStat = spIn.getAsString(BRANCH_OP_STAT);
				String sender = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
				String senderMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
				USUtil.accessControlAskForPrivilage(sender, KSPConstants.ELUS, USConstants.APPROVE_BRANCH, senderMember, null);

				/**
				 * 'GİRİŞ ONAY BEKLEYENLER'
				 */
				if (USConstants.OP_TYPE_BRANCH_NEW.equals(opType)) {
					/**
					 * Kaydın durumu OP_STAT='GR' olmalıdır. Hata Kodu: US19
					 */
					Query<ECBranchLog> branchQuery = session
					        .createQuery("select branchLog from ECBranchLog as branchLog where branchLog.objid =:objid and branchLog.opStat=:opStat and branchLog.opType = :opType  ");
					branchQuery.setParameter(OBJID_PARAM_QUERY, spIn.getAsString(BRANCHLOG_OID));
					branchQuery.setParameter(OPSTAT_PARAM_QUERY, USConstants.GIRIS);
					branchQuery.setParameter(OPTYPE_PARAM_QUERY, USConstants.OP_TYPE_DEFINITION);
					List<ECBranchLog> it = branchQuery.list();
					if (it.isEmpty()) {
						throw new KSPException(ErrorConstants.US19_errorCode, "Kaydın durumu  OP_TYPE='T' ve OP_STAT='GR' olmalıdır.");
					}
					else {
						ECBranchLog branchLog = it.get(0);
						/**
						 * EC_BRANCHES tablosuna kayıt atılır.
						 */
						ECBranch ecBranch = new ECBranch();
						ecBranch.setMbrIdOid(branchLog.getMbrIdOid());
						ecBranch.setBranchCode(branchLog.getBranchCode());
						ecBranch.setBranchName(branchLog.getBranchName());
						ecBranch.setBranchAddress(branchLog.getBranchAddress());
						ecBranch.setBranchCountyCodeOid(branchLog.getBranchCountyCodeOid());
						ecBranch.setBranchTelNo(branchLog.getBranchTelNo());
						ecBranch.setBranchEmail(branchLog.getBranchEmail());
						ecBranch.setBranchAgent(branchLog.getBranchAgent());
						ecBranch.setAuthMbrIdOid(branchLog.getAuthMbrIdOid());
						ecBranch.setEcStockOid(branchLog.getEcStockOid());
						ecBranch.setBranchOpStat(branchOpStat);
						ecBranch.setBranchCapacity(branchLog.getBranchCapacity());
						ecBranch.setTvsCode(branchLog.getTvsCode());
						session.save(ecBranch);
						session.flush();

						branchLog.setEcBranch(ecBranch);
						branchLog.setOpStat(USConstants.ONAY);
						branchLog.setOpDate(new MKKDateTime().getDateTime());
						branchLog.setAppCancMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
						branchLog.setOpMbrUserOid(USUtil.getDefinedUser(sender).getAsString(USER_OID));
						session.update(branchLog);
						session.flush();
					}

					USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, SUCCESS, true);
				}
				/**
				 * 'GUNCELLEME ONAY BEKLEYENLER'
				 */
				else {

					/**
					 * Kaydın durumu OP_STAT='GR' olmalıdır. Hata Kodu: US19
					 */
					Query<ECBranchLog> branchLogQuery = session
					        .createQuery("select branchLog from ECBranchLog as branchLog where branchLog.objid = :objid and branchLog.opType = :opType and branchLog.opStat = :opStat ");
					branchLogQuery.setParameter(OBJID_PARAM_QUERY, spIn.getAsString(BRANCHLOG_OID));
					branchLogQuery.setParameter(OPSTAT_PARAM_QUERY, USConstants.GIRIS);
					branchLogQuery.setParameter(OPTYPE_PARAM_QUERY, USConstants.OP_TYPE_UPDATE);
					List<?> it = branchLogQuery.list();
					if (!it.isEmpty()) {
						ECBranchLog branchLog = (ECBranchLog) it.get(0);
						branchLog.setOpStat(USConstants.ONAY);
						branchLog.setOpDate(new MKKDateTime().getDateTime());
						branchLog.setAppCancMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
						session.update(branchLog);
						session.flush();

						ECBranch ecBranch = branchLog.getEcBranch();
						/**
						 * EC_BRANCHES tablosuna kayıt güncellenir.
						 */
						ecBranch.setMbrIdOid(branchLog.getMbrIdOid());
						ecBranch.setBranchCode(branchLog.getBranchCode());
						ecBranch.setBranchName(branchLog.getBranchName());
						ecBranch.setBranchAddress(branchLog.getBranchAddress());
						ecBranch.setBranchCountyCodeOid(branchLog.getBranchCountyCodeOid());
						ecBranch.setBranchTelNo(branchLog.getBranchTelNo());
						ecBranch.setBranchEmail(branchLog.getBranchEmail());
						ecBranch.setBranchAgent(branchLog.getBranchAgent());
						ecBranch.setBranchOpStat(branchOpStat);
						ecBranch.setBranchCapacity(branchLog.getBranchCapacity());
						ecBranch.setAuthMbrIdOid(branchLog.getAuthMbrIdOid());
						ecBranch.setEcStockOid(branchLog.getEcStockOid());
						ecBranch.setTvsCode(branchLog.getTvsCode());
						session.update(ecBranch);
						session.flush();

						String queryStr = "update ECBranchUserAuth ecmu set ecmu.recordStatus= :recordStatusUpdate  where ecmu.opStat = :opStat and ecmu.ecBranch.objid = :objid";
						Query<?> query = session.createQuery(queryStr);
						query.setParameter(OPSTAT_PARAM_QUERY, KSPConstants.OP_STAT_ONAY);
						query.setParameter(OBJID_PARAM_QUERY, ecBranch.getObjid());
						query.setParameter(RECORD_STATUS_UPDATE_PARAM_QUERY, KSPConstants.STATUS_DELETED);
						int updateResult = query.executeUpdate();
						MkkLogger.log(MkkLevel.INFO, "1 >> ECBranchUserAuth updated: " + updateResult );

						queryStr = "update ECBranchUserAuth ecmu set ecmu.opStat= :newOpStat  where ecmu.opStat = :opStat and ecmu.ecBranch.objid = :objid";
						Query<?> q = session.createQuery(queryStr);
						q.setParameter(OPSTAT_PARAM_QUERY, KSPConstants.OP_STAT_GUNCELLEME);
						q.setParameter(OBJID_PARAM_QUERY, ecBranch.getObjid());
						q.setParameter("newOpStat", KSPConstants.OP_STAT_ONAY);
						updateResult = q.executeUpdate();
						MkkLogger.log(MkkLevel.INFO, "2 >> ECBranchUserAuth updated: " + updateResult );

						List<ECBranchSuspendedDate> ecBranchSuspendedDateList = USUtil.getEcBranchSuspendedDateList(ecBranch.getObjid(), KSPConstants.OP_STAT_GIRIS, KSPConstants.OP_STAT_SILME_GIRIS, KSPConstants.OP_STAT_GUNCELLEME);
						
						if(!ecBranchSuspendedDateList.isEmpty()) {
							
							SP notificationSP = new SP();
							
							for(ECBranchSuspendedDate ecBranchSuspendedDate : ecBranchSuspendedDateList) {
								
								if(StringUtils.equals(ecBranchSuspendedDate.getOpStat(), KSPConstants.OP_STAT_GIRIS)) {
									ecBranchSuspendedDate.setOpStat(KSPConstants.OP_STAT_ONAY);
								}else if(StringUtils.equals(ecBranchSuspendedDate.getOpStat(), KSPConstants.OP_STAT_SILME_GIRIS)) {
									ecBranchSuspendedDate.setOpStat(KSPConstants.OP_STAT_SILME_ONAY);
									ECBranchSuspendedDate ecBranchSuspendedDateOld = session.get(ECBranchSuspendedDate.class, ecBranchSuspendedDate.getOldSuspendedDateOid());
									ecBranchSuspendedDateOld.setApFlag(KSPConstants.PASSIVE);
									EntityUtil.saveOrUpdateEntity(ecBranchSuspendedDateOld);
								}else if(StringUtils.equals(ecBranchSuspendedDate.getOpStat(), KSPConstants.OP_STAT_GUNCELLEME)) {
									ECBranchSuspendedDate ecBranchSuspendedDateOld = session.get(ECBranchSuspendedDate.class, ecBranchSuspendedDate.getOldSuspendedDateOid());
									ecBranchSuspendedDateOld.setApFlag(KSPConstants.PASSIVE);
									EntityUtil.saveOrUpdateEntity(ecBranchSuspendedDateOld);
									ecBranchSuspendedDate.setOpStat(KSPConstants.OP_STAT_ONAY);
								}
								
								EntityUtil.saveOrUpdateEntity(ecBranchSuspendedDate);
								
								Member member 			= new MemberModel().findByMbrId(spIn.getAsString(PARAM_KEY_MBR_ID));
								String classCode 		= member.getMemberClass().getMbrClassCode();
								String msgFunctionOid 	= new MsgFunctionModel().findByMsgFunction(KSPConstants.PURPOSE_US11_LD_SUSPENDED_DATE_UPDATE).getObjid();

								notificationSP.putAll(spIn);
								notificationSP.put(PARAM_KEY_MEMBER_CLASS_CODE, classCode);
								notificationSP.put(PARAM_KEY_MSG_FUNCTION_OID, 	msgFunctionOid);
								notificationSP.put(PARAM_KEY_START_DATE, 		MKKDateTimeUtil.formatAsMKKDate(ecBranchSuspendedDate.getStarDate()));
								notificationSP.put(PARAM_KEY_END_DATE, 			MKKDateTimeUtil.formatAsMKKDate(ecBranchSuspendedDate.getEndDate()));
								
								USUtil.makeNotification(notificationSP, "1", ErrorConstants._0000_errorCode, SUCCESS, true);

							}
						}
					}
					else {
						throw new KSPException(ErrorConstants.US19_errorCode, "Kaydın durumu OP_TYPE='G' ve OP_STAT='GR' olmalıdır.");
					}

					USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, SUCCESS, true);
				}
				/**
				 * KAPASİTE ONAY İŞLEMLERİ
				 */
			}
			else if (selection.equals(USConstants.SELECTION_CAPACITY)) {
				String opType        = spIn.getAsString(PARAM_KEY_OP_TYPE);
				String capacityOid   = spIn.getAsString(PARAM_KEY_CAPACITY_OID);
				String mbrId         = spIn.getAsString(PARAM_KEY_MBR_ID);
				String messageOid    = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
				String senderUser    = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
				String senderMember  = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
				
				String mbrIdOid = USUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "").getAsString(PARAM_KEY_MBR_OID);

				USUtil.accessControlAskForPrivilage(senderUser, KSPConstants.ELUS, USConstants.CREATE_NEW_BRANCH_ADDRESS, senderMember, null);

				/**
				 * GİRİŞ ONAY BEKLEYENLER
				 */
				if (USConstants.OP_TYPE_BRANCH_NEW.equals(opType)) {

					/**
					 * Kaydın durumu OP_STAT='GR' olmalıdır. Hata Kodu: US18
					 */
					ECBranchCpcity capacity = getBranchCapacity(capacityOid, USConstants.GIRIS);
					
					if (capacity != null) {
						String branchOid  = capacity.getBranchOid();
						String secTypeOid = capacity.getSecTypeOid();

						if (capacity.getCapacity().add(USUtil.getTotalBranchCpacityForUpdatedBranch(mbrIdOid, branchOid, secTypeOid))
						        .add(USUtil.getTotalBranchCpacityForOtherBranch(mbrIdOid, branchOid))
						        .compareTo(USUtil.getTotalCpacity(mbrIdOid)) > 0) {
							throw new KSPException(ErrorConstants.US63_errorCode);
						}

						StringBuilder updateStmtBuilder = new StringBuilder();
						updateStmtBuilder.append("update ECBranchCpcity branchCapacity ");
						updateStmtBuilder.append("   set branchCapacity.recordStatus = :recordStatus ");
						updateStmtBuilder.append(" where branchCapacity.branch.objid = :branchOid    ");
						updateStmtBuilder.append("   and branchCapacity.secTypeOid   = :secTypeOid   ");
						updateStmtBuilder.append("   and branchCapacity.capacity    <= 0");
						
						Query<?> capacityQuery = session.createQuery(updateStmtBuilder.toString());
						capacityQuery.setParameter(QUERY_PARAM_BRANCH_OID    , branchOid);
						capacityQuery.setParameter(QUERY_PARAM_SEC_TYPE_OID  , secTypeOid);
						capacityQuery.setParameter(QUERY_PARAM_RECORD_STATUS , USConstants.DELETED);
						int updatedRowCount = capacityQuery.executeUpdate();
						MkkLogger.log(MkkLevel.INFO, updatedRowCount + " ECBranchCpcity row(s) updated");

						capacity.setOpStat(USConstants.ONAY);
						capacity.setOpDate(new MKKDateTime().getDateTime());
						capacity.setAppCancMsgIdOid(messageOid);
						capacity.setOpMbrUserOid(USUtil.getDefinedUser(senderUser).getAsString(USER_OID));
						session.update(capacity);
						session.flush();
					}
					else
						throw new KSPException(ErrorConstants.US19_errorCode, US19_ERROR_DESC);
					
					USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, SUCCESS, true);
				}
				/**
				 * GÜNCELLEME ONAY BEKLEYENLER
				 */
				else {
					/**
					 * Kaydın durumu OP_STAT='GN' olmalıdır. Hata Kodu: US18
					 */
					ECBranchCpcity capacity = getBranchCapacity(capacityOid, USConstants.GUNCELLEME);
					
					if (capacity != null) {
						String branchOid  = capacity.getBranchOid();
						String secTypeOid = capacity.getSecTypeOid();

						if (capacity.getCapacity().add(USUtil.getTotalBranchCpacityForUpdatedBranch(mbrIdOid, branchOid, secTypeOid))
						        .add(USUtil.getTotalBranchCpacityForOtherBranch(mbrIdOid, branchOid))
						        .compareTo(USUtil.getTotalCpacity(mbrIdOid)) > 0) {
							throw new KSPException(ErrorConstants.US63_errorCode);
						}
						
						ECBranchCpcity oldCapacity = USUtil.getBranchCpacity(mbrIdOid, branchOid, secTypeOid, USConstants.ONAY, false);
						if (oldCapacity != null) {
							if (USUtil.getTotalSubCapacity(oldCapacity.getObjid()).compareTo(capacity.getCapacity()) > 0)
								throw new KSPException(ErrorConstants.US106_errorCode, "Toplam alt kapasite bilgisi, şube kapasite bilgisinden fazla olmamalıdır.");
							
							Query<?> eCBranchStockUpdaterQuery = session.createQuery("update ECBranchStock e set e.ecBranchCapacity.objid = :objid where e.ecBranchCapacity.objid = :oldObjid and e.amount > 0");
							eCBranchStockUpdaterQuery.setParameter(QUERY_PARAM_OLD_OBJID , oldCapacity.getObjid());
							eCBranchStockUpdaterQuery.setParameter(QUERY_PARAM_OBJID     , capacity.getObjid());
							int updatedRowCount = eCBranchStockUpdaterQuery.executeUpdate();
							MkkLogger.log(MkkLevel.INFO, updatedRowCount + " ECBranchStock row(s) updated");
							
							StringBuilder updateBuilder = new StringBuilder();
							updateBuilder.append("update ECBranchSubCapacity e ");
							updateBuilder.append("   set e.branchCapacity.objid = :objid ");
							updateBuilder.append(" where e.branchCapacity.objid = :oldObjid ");
							updateBuilder.append("   and e.recordStatus = 'A' ");
							updateBuilder.append("   and e.opStat = 'ON' ");
							updateBuilder.append("   and e.capacity > 0");
							
							Query<?> eCBranchSubCapacityUpdaterQuery = session.createQuery(updateBuilder.toString());
							eCBranchSubCapacityUpdaterQuery.setParameter(QUERY_PARAM_OLD_OBJID , oldCapacity.getObjid());
							eCBranchSubCapacityUpdaterQuery.setParameter(QUERY_PARAM_OBJID     , capacity.getObjid());
							updatedRowCount = eCBranchSubCapacityUpdaterQuery.executeUpdate();
							MkkLogger.log(MkkLevel.INFO, updatedRowCount + " ECBranchSubCapacity row(s) updated");

							oldCapacity.setRecordStatus(USConstants.DELETED);
							session.update(oldCapacity);
						}

						capacity.setOpStat(USConstants.ONAY);
						capacity.setOpDate(new MKKDateTime().getDateTime());
						capacity.setAppCancMsgIdOid(messageOid);

						session.update(capacity);
						session.flush();
					}
					else
						throw new KSPException(ErrorConstants.US19_errorCode, US19_ERROR_DESC);
					
					USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, SUCCESS, true);
				}
			}
			// LD/YS DETAIL
			else {
				String opType = spIn.getAsString(OP_TYPE);
				String objid = spIn.getAsString(OBJID);
				String sender = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
				String senderMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);

				USUtil.accessControlAskForPrivilage(sender, KSPConstants.ELUS, USConstants.APPROVE_LD_YS_DETAIL, senderMember,
				        null);
				if (USConstants.OP_TYPE_BRANCH_NEW.equals(opType)) {

					/**
					 * GİRİŞ ONAY BEKLEYENLER
					 */
					Query<ECLdwhDetail> q = session.createQuery("select ecd from ECLdwhDetail ecd where ecd.objid=:objid and ecd.opStat=:opStat  ");
					q.setParameter(OBJID_PARAM_QUERY, objid);
					q.setParameter(OPSTAT_PARAM_QUERY, USConstants.GIRIS);
					List<ECLdwhDetail> it = q.list();
					if (!it.isEmpty()) {
						ECLdwhDetail oecd = it.get(0);
						Query<ECLdwhDetail> query = session.createQuery("select ecd from ECLdwhDetail ecd where ecd.mbrIdOid=:mbrIdOid and ecd.opStat=:opStat  ");
						query.setParameter("mbrIdOid", oecd.getMbrIdOid());
						query.setParameter(OPSTAT_PARAM_QUERY, USConstants.ONAY);
						List<ECLdwhDetail> lst = query.list();
						if (!lst.isEmpty()) {
							ECLdwhDetail onecd = it.get(0);
							onecd.setRecordStatus(USConstants.DELETED);
							session.update(onecd);
							session.flush();
						}

						ECLdwhDetail necd = new ECLdwhDetail();

						necd.setOpStat(USConstants.ONAY);
						necd.setOpDate(new MKKDateTime().getDateTime());
						necd.setMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
						necd.setMbrIdOid(oecd.getMbrIdOid());
						necd.setShortName(oecd.getShortName());
						necd.setSecTypeCodes(oecd.getSecTypeCodes());
						necd.setEndDate(oecd.getEndDate());
						necd.setStartDate(oecd.getStartDate());
						necd.setCapacity(oecd.getCapacity());
						necd.setEcDefinition(oecd.getEcDefinition());
						oecd.setRecordStatus(USConstants.DELETED);
						session.update(oecd);
						session.save(necd);
						session.flush();
					}
					else {
						throw new KSPException(ErrorConstants.US19_errorCode, US19_ERROR_DESC);
					}
					USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, SUCCESS, true);
				}
				else {
					/**
					 * GÜNCELLEME ONAY BEKLEYENLER
					 */
					Query<ECLdwhDetail> q = session.createQuery("select ecd from ECLdwhDetail ecd where ecd.objid=:objid and ecd.opStat=:opStat  ");
					q.setParameter(OBJID_PARAM_QUERY, spIn.getAsString(OBJID));
					q.setParameter(OPSTAT_PARAM_QUERY, USConstants.GUNCELLEME);
					List<ECLdwhDetail> it = q.list();
					if (!it.isEmpty()) {
						ECLdwhDetail oecd = it.get(0);
						Query<ECLdwhDetail> query = session.createQuery("select ecd from ECLdwhDetail ecd where ecd.mbrIdOid=:mbrIdOid and ecd.opStat=:opStat  ");
						query.setParameter("mbrIdOid", oecd.getMbrIdOid());
						query.setParameter(OPSTAT_PARAM_QUERY, USConstants.ONAY);
						List<ECLdwhDetail> lst = query.list();
						if (!lst.isEmpty()) {
							ECLdwhDetail onecd = lst.get(0);
							onecd.setRecordStatus(USConstants.DELETED);
							session.update(onecd);
							session.flush();
						}

						ECLdwhDetail necd = new ECLdwhDetail();
						necd.setOpStat(USConstants.ONAY);
						necd.setOpDate(new MKKDateTime().getDateTime());
						necd.setMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
						necd.setMbrIdOid(oecd.getMbrIdOid());
						necd.setShortName(spIn.getAsString(SHORT_NAME));
						necd.setSecTypeCodes(spIn.getAsString(SEC_TYPE_CODES));
						necd.setEndDate(oecd.getEndDate());
						necd.setStartDate(oecd.getStartDate());
						necd.setCapacity(oecd.getCapacity());
						necd.setEcDefinition(oecd.getEcDefinition());
						session.save(necd);
						session.flush();

						oecd.setRecordStatus(USConstants.DELETED);
						session.update(oecd);
						session.flush();

					}
					else {
						throw new KSPException(ErrorConstants.US19_errorCode, US19_ERROR_DESC);
					}
					USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, SUCCESS, true);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_US11_ELUS_REFUSE_BRANCH)
	public SP refuse(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String selection = spIn.getAsString(SELECTION);
			/**
			 * ADRES
			 */
			if (selection.equals(USConstants.SELECTION_ADDRESS)) {
				String opType = spIn.getAsString(OP_TYPE);
				String sender = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
				String senderMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);

				USUtil.accessControlAskForPrivilage(sender, KSPConstants.ELUS, USConstants.APPROVE_BRANCH, senderMember, null);

				if (USConstants.OP_TYPE_BRANCH_NEW.equals(opType)) {
					refuseBranchAddress(spIn.getAsString(BRANCHLOG_OID), USConstants.GIRIS, USConstants.OP_TYPE_DEFINITION,
					        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), sender);
				}
				if (USConstants.OP_TYPE_BRANCH_UPDATE.equals(opType)) {
					refuseBranchAddress(spIn.getAsString(BRANCHLOG_OID), USConstants.GIRIS, USConstants.OP_TYPE_UPDATE,
					        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), sender);
				}
				USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, SUCCESS, true);
			}
			else if (selection.equals(USConstants.SELECTION_CAPACITY)) {
				/**
				 * KAPASİTE
				 */
				String opType       = spIn.getAsString(PARAM_KEY_OP_TYPE);
				String capacityOid  = spIn.getAsString(PARAM_KEY_CAPACITY_OID);
				String messageOid   = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
				String senderUser   = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
				String senderMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);

				USUtil.accessControlAskForPrivilage(senderUser, KSPConstants.ELUS, USConstants.CREATE_NEW_BRANCH_ADDRESS, senderMember, null);

				ECBranchCpcity branchCapacity = getBranchCapacity(capacityOid, USConstants.OP_TYPE_BRANCH_NEW.equals(opType) ? USConstants.GIRIS : USConstants.GUNCELLEME);
				if (branchCapacity != null) {
					branchCapacity.setOpStat(USConstants.IPTAL);
					branchCapacity.setAppCancMsgIdOid(messageOid);
					
					session.update(branchCapacity);
					session.flush();
				}
				else {
					if (USConstants.OP_TYPE_BRANCH_NEW.equals(opType))
						throw new KSPException(ErrorConstants.US19_errorCode, US19_ERROR_DESC);
					
					if (USConstants.OP_TYPE_BRANCH_UPDATE.equals(opType))
						throw new KSPException(ErrorConstants.US18_errorCode, US18_ERROR_DESC);
				}

				USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "İşlem başarılı şekilde gerçekleşmiştir.", true);
			}
			else {
				/**
				 * DETAIL
				 */
				String opType = spIn.getAsString(OP_TYPE);
				String senderCapacity = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
				String senderMemberCapacity = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);

				USUtil.accessControlAskForPrivilage(senderCapacity, KSPConstants.ELUS, USConstants.CREATE_NEW_LD_YS_DETAIL, senderMemberCapacity, null);

				Query<ECLdwhDetail> q = session.createQuery("select ecd from ECLdwhDetail ecd where ecd.objid=:objid  and ecd.opStat=:opStat ");
				q.setParameter(OBJID_PARAM_QUERY, spIn.getAsString(OBJID));
				if (USConstants.OP_TYPE_BRANCH_NEW.equals(opType))
					q.setParameter(OPSTAT_PARAM_QUERY, USConstants.GIRIS);
				if (USConstants.OP_TYPE_BRANCH_UPDATE.equals(opType))
					q.setParameter(OPSTAT_PARAM_QUERY, USConstants.GUNCELLEME);

				List<ECLdwhDetail> it = q.list();
				if (!it.isEmpty()) {
					ECLdwhDetail ecd = it.get(0);
					ecd.setOpStat(USConstants.IPTAL);
					ecd.setMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					session.update(ecd);
					session.flush();
				}
				else {
					if (USConstants.OP_TYPE_BRANCH_NEW.equals(opType))
						throw new KSPException(ErrorConstants.US19_errorCode, US19_ERROR_DESC);
					if (USConstants.OP_TYPE_BRANCH_UPDATE.equals(opType))
						throw new KSPException(ErrorConstants.US18_errorCode, US18_ERROR_DESC);
				}

				USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "İşlem başarılı şekilde gerçekleşmiştir.", true);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	public static void refuseBranchAddress(String objid, String opStat, String opType, String msgOid, String sender) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder("");
			queryBuilder.append("select branchLog from ECBranchLog as branchLog ");
			queryBuilder.append("where branchLog.objid =:objid ");
			queryBuilder.append("and branchLog.opStat=:opStat ");
			queryBuilder.append("and branchLog.opType=:opType");
			@SuppressWarnings("unchecked")
			Query<ECBranchLog> branchQuery = session.createQuery(queryBuilder.toString());
			branchQuery.setParameter(OBJID_PARAM_QUERY, objid);
			branchQuery.setParameter(OPSTAT_PARAM_QUERY, opStat);
			branchQuery.setParameter(OPTYPE_PARAM_QUERY, opType);

			List<?> it = branchQuery.list();
			if (!it.isEmpty()) {
				ECBranchLog branchLog = (ECBranchLog) it.get(0);
				branchLog.setAppCancMsgIdOid(msgOid);
				branchLog.setOpStat(USConstants.IPTAL);
				branchLog.setOpMbrUserOid(USUtil.getDefinedUser(sender).getAsString(USER_OID));
				session.update(branchLog);
				session.flush();
				if ((branchLog.getEcBranch() != null)) {
					@SuppressWarnings("unchecked")
					Query<ECBranchUserAuth> q = session.createQuery("update ECBranchUserAuth ecmu set ecmu.opStat = :newOpStat  where ecmu.opStat = :opStat and ecmu.ecBranch.objid = :objid");
					q.setParameter(OPSTAT_PARAM_QUERY, KSPConstants.OP_STAT_GUNCELLEME);
					q.setParameter(OBJID_PARAM_QUERY, branchLog.getEcBranch().getObjid());
					q.setParameter("newOpStat", KSPConstants.OP_STAT_IPTAL);
					q.executeUpdate();
				}
				
				if (branchLog.getEcBranch() != null) {
					List<ECBranchSuspendedDate> ecBranchSuspendedDateList = USUtil.getEcBranchSuspendedDateList(branchLog.getEcBranch().getObjid(), KSPConstants.OP_STAT_GIRIS,
					        KSPConstants.OP_STAT_SILME_GIRIS, KSPConstants.OP_STAT_GUNCELLEME);

					if (!ecBranchSuspendedDateList.isEmpty()) {

						for (ECBranchSuspendedDate ecBranchSuspendedDate : ecBranchSuspendedDateList) {

							if (StringUtils.equals(ecBranchSuspendedDate.getOpStat(), KSPConstants.OP_STAT_GIRIS)) {
								ecBranchSuspendedDate.setOpStat(KSPConstants.OP_STAT_IPTAL);
							}
							else if (StringUtils.equals(ecBranchSuspendedDate.getOpStat(), KSPConstants.OP_STAT_SILME_GIRIS)) {
								ecBranchSuspendedDate.setOpStat(KSPConstants.OP_STAT_SILME_IPTAL);
							}
							else if (StringUtils.equals(ecBranchSuspendedDate.getOpStat(), KSPConstants.OP_STAT_GUNCELLEME)) {
								ecBranchSuspendedDate.setOpStat(KSPConstants.OP_STAT_GUNCELLEME_IPTAL);
							}

							EntityUtil.saveOrUpdateEntity(ecBranchSuspendedDate);
						}
					}
				}
			}
			else {
				if (opType.equals(USConstants.OP_TYPE_DEFINITION))
					throw new KSPException(ErrorConstants.US19_errorCode, US19_ERROR_DESC);
				if (opType.equals(USConstants.OP_TYPE_UPDATE))
					throw new KSPException(ErrorConstants.US18_errorCode, US18_ERROR_DESC);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_US11_ELUS_APPROVE_BRANCH_SUB_CAPACITY)
	public SP approveSubCapacity(SP spIn) throws KSPException {
		try {
			String subCapacityOid = spIn.getAsString(PARAM_KEY_SUB_CAPACITY_OID);
			String messageOid     = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			Session session = HibernateUtil.getSession();
			
			ECBranchSubCapacity subCapacity = session.get(ECBranchSubCapacity.class, subCapacityOid);
			
			if (subCapacity != null) {
				BigDecimal capacity = subCapacity.getCapacity();
				ECBranchCpcity branchCapacity  = subCapacity.getBranchCapacity();
				
				BigDecimal totalSubCapacity = USUtil.getTotalSubCapacity(branchCapacity.getObjid());
				if(subCapacity.getOpStat().equals(KSPConstants.OP_STAT_GUNCELLEME)) {
					
					BigDecimal currentSubCapacity = USUtil.getTotalSubCapacity(subCapacity.getBranchCapacity().getObjid(), subCapacity.getCommodityType().getObjid());
					
					// Subtract updated sub capacity
					totalSubCapacity = totalSubCapacity.subtract(currentSubCapacity);
				}
				
				if (capacity.add(totalSubCapacity).compareTo(branchCapacity.getCapacity()) > 0)
					throw new KSPException(ErrorConstants.US106_errorCode, "Şube alt kapasite bilgisi, şube kapasite bilgisinden fazla olmamalıdır.");
				
				StringBuilder updateStmtBuilder = new StringBuilder();
				updateStmtBuilder.append("update ECBranchSubCapacity subCapacity ");
				updateStmtBuilder.append("   set subCapacity.recordStatus = :recordStatus ");
				updateStmtBuilder.append(" where subCapacity.branchCapacity.objid = :capacityOid ");
				updateStmtBuilder.append("   and subCapacity.commodityType.objid  = :commTypeOid ");
				updateStmtBuilder.append("   and subCapacity.opStat = :opStat ");

				// Delete current 
				Query<?> subCapacityUpdateStmt = session.createQuery(updateStmtBuilder.toString());
				subCapacityUpdateStmt.setParameter(QUERY_PARAM_CAPACITY_OID  , branchCapacity.getObjid());
				subCapacityUpdateStmt.setParameter(QUERY_PARAM_COMM_TYPE_OID , subCapacity.getCommodityType().getObjid());
				subCapacityUpdateStmt.setParameter(QUERY_PARAM_OP_STAT       , KSPConstants.OP_STAT_ONAY);
				subCapacityUpdateStmt.setParameter(QUERY_PARAM_RECORD_STATUS , KSPConstants.STATUS_DELETED);
				int updatedRowCount = subCapacityUpdateStmt.executeUpdate();
				MkkLogger.log(MkkLevel.INFO, updatedRowCount + " ECBranchSubCapacity row(s) updated");

				subCapacity.setOpStat(KSPConstants.OP_STAT_ONAY);
				subCapacity.setOpDate(new MKKDateTime().getDateTime());
				subCapacity.setApproveMsgOid(messageOid);
				session.update(subCapacity);
				session.flush();
			}
			else
				throw new KSPException(ErrorConstants.US105_errorCode, "Şube alt kapasite bilgisi tanımlı olmalıdır");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_US11_ELUS_REFUSE_BRANCH_SUB_CAPACITY)
	public SP refuseSubCapacity(SP spIn) throws KSPException {
		try {
			String subCapacityOid = spIn.getAsString(PARAM_KEY_SUB_CAPACITY_OID);
			String messageOid     = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			Session session = HibernateUtil.getSession();
			
			ECBranchSubCapacity subCapacity = session.get(ECBranchSubCapacity.class, subCapacityOid);
			
			if (subCapacity != null) {
				subCapacity.setOpStat(USConstants.IPTAL);
				subCapacity.setApproveMsgOid(messageOid);
				
				session.update(subCapacity);
				session.flush();
			}
			else
				throw new KSPException(ErrorConstants.US105_errorCode, "Şube alt kapasite bilgisi tanımlı olmalıdır");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	@SuppressWarnings("unchecked")
	private static ECBranchCpcity getBranchCapacity(String capacityOid, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<ECBranchCpcity> branchCapacityQuery = session.createQuery("select branchCapacity from ECBranchCpcity branchCapacity where branchCapacity.objid=:objid and branchCapacity.opStat=:opStat");
			branchCapacityQuery.setParameter(QUERY_PARAM_OBJID   , capacityOid);
			branchCapacityQuery.setParameter(QUERY_PARAM_OP_STAT , opStat);
			List<ECBranchCpcity> capacityList = branchCapacityQuery.list();
			if(!capacityList.isEmpty())
				return capacityList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
}