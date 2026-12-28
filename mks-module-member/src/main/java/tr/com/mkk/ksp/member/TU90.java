package tr.com.mkk.ksp.member;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRADE_REG_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_NEW_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OLD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TRADE_REG_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_UPDATE_DATE;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MbrCodeUpdate;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 *
 */
@Component(name = MksComponent.Member)
public class TU90 {

	/**
	 * <b>Servis adi: </b>MEMBER_UPDATE_PROCESS <br>
	 * <b>Amac: </b>Üye Kodu Güncelleme Giriş, Onay, İptal <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=37191915 <br>
	 * <b>Input: </b>OLD_MBR_ID,NEW_MBR_ID, OBJID, PURPOSE <br>
	 * <b>Output:
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MEMBER_UPDATE_PROCESS)
	public SP process(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String newMbrId = "";
			String tradeRegDate = "";
			String updateDate = "";

			String purpose  = spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);
			String msgIdOid = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String oldMbrId = spin.getAsString(PARAM_KEY_OLD_MBR_ID);
			
			MbrCodeUpdate mcu = null;
			
			if (purpose.equals(MemberConstants.PURPOSE_TU90_NEW) || purpose.equals(MemberConstants.PURPOSE_TU90_DELETE)) {

				mcu = new MbrCodeUpdate();
				mcu.setMsgIdOid(msgIdOid);

				if (purpose.equals(MemberConstants.PURPOSE_TU90_NEW)) {
					newMbrId     = spin.getAsString(PARAM_KEY_NEW_MBR_ID);
					tradeRegDate = spin.getAsString(PARAM_KEY_TRADE_REG_DATE);
					updateDate   = spin.getAsString(PARAM_KEY_UPDATE_DATE);

					Member newMember = MemberUtil.getMember(newMbrId, "", "", "", "", "", "");

					if (newMember != null)
						throw new KSPException(ErrorConstants.TU025_errorCode);

					if (getMbrCodeUpdate(oldMbrId, null, null, null, MemberConstants.OP_STAT_GR) != null)
						throw new KSPException(ErrorConstants.TU015_errorCode);

					Member oldMember = MemberUtil.getMember(oldMbrId, "", "", "", "", "", "");
					if(oldMember == null)
						throw new KSPException(ErrorConstants.OR44_errorCode);
					
					if (oldMember.getTrdRegDate() != null && !spin.getAsString(PARAM_KEY_TRADE_REG_DATE).equals(oldMember.getTrdRegDate()))
						throw new KSPException(ErrorConstants.TU026_errorCode);
					if (oldMember.getMemberClass().getObjid().equals("0")) {
						String countryCode = StringUtils.substring(newMbrId, 0, 2);
						if (!oldMember.getCountryCodeOid().equals(countryCode))
							throw new KSPException(ErrorConstants.TU019_errorCode);
					}

					mcu.setNewMbrId(newMbrId);
					mcu.setOldMbrId(oldMbrId);
					mcu.setTradeRegDate(MKKDateTimeUtil.parseMKKDateFormattedString(tradeRegDate));
					mcu.setUpdateDate(MKKDateTimeUtil.parseMKKDateFormattedString(updateDate));
					mcu.setOpStat(MemberConstants.OP_STAT_GR);
				}
				else {
					MbrCodeUpdate existMcu = session.get(MbrCodeUpdate.class, spin.getAsString(PARAM_KEY_OBJID));

					if (!(existMcu.getOpStat().equals(MemberConstants.OP_STAT_ON) && existMcu.getRecordStatus().equals(KSPConstants.STATUS_ACTIVE)))
						throw new KSPException(ErrorConstants.TU016_errorCode);

					if (getMbrCodeUpdate(existMcu.getOldMbrId(), null, null, null, MemberConstants.OP_STAT_SG) != null)
						throw new KSPException(ErrorConstants.TU015_errorCode);

					String existUpdateDate = MKKDateTimeUtil.formatAsMKKDate(existMcu.getUpdateDate());
					if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(existUpdateDate), new MKKDateTime(true)))
						throw new KSPException(ErrorConstants.TU018_errorCode);

					mcu.setNewMbrId(existMcu.getNewMbrId());
					mcu.setOldMbrId(existMcu.getOldMbrId());
					mcu.setTradeRegDate(existMcu.getTradeRegDate());
					mcu.setUpdateDate(existMcu.getUpdateDate());
					mcu.setOpStat(MemberConstants.OP_STAT_SG);
				}
			}
			else if (purpose.equals(MemberConstants.PURPOSE_TU92_CONFIRM)) {
				mcu = session.get(MbrCodeUpdate.class, spin.getAsString(PARAM_KEY_OBJID));
				
				Member oldMember = MemberUtil.getMember(mcu.getOldMbrId(), "", "", "", "", "", "");
				if (oldMember.getMemberClass().getObjid().equals("0")) {
					String countryCode = StringUtils.substring(mcu.getNewMbrId(), 0, 2);
					if (!oldMember.getCountryCodeOid().equals(countryCode))
						throw new KSPException(ErrorConstants.TU019_errorCode);
				}
				
				mcu.setMsgIdOid(msgIdOid);
				
				if (mcu.getOpStat().equals(MemberConstants.OP_STAT_GR)) {
					mcu.setOpStat(MemberConstants.OP_STAT_ON);
					
					updateNewMbrId(mcu.getNewMbrId(), mcu.getOldMbrId(), false);
				}
				else if (mcu.getOpStat().equals(MemberConstants.OP_STAT_SG)) {
					String existUpdateDate = MKKDateTimeUtil.formatAsMKKDate(mcu.getUpdateDate());
					purpose = MemberConstants.PURPOSE_TU92_DELETE_CONFIRM;
					spin.remove("MSG_FUNCTION_OID");
					if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(existUpdateDate), new MKKDateTime(true)))
						throw new KSPException(ErrorConstants.TU018_errorCode);
					
					mcu.setOpStat(MemberConstants.OP_STAT_SO);
					
					MbrCodeUpdate existMcu = getMbrCodeUpdate(mcu.getOldMbrId(), null, null, null, MemberConstants.OP_STAT_ON);
					if(existMcu != null) {
						existMcu.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(existMcu);
						session.flush();	
					}
					
					updateNewMbrId(mcu.getNewMbrId(), mcu.getOldMbrId(), true);
				}
				else
					throw new KSPException(ErrorConstants.TU017_errorCode);
			}
			else if (purpose.equals(MemberConstants.PURPOSE_TU92_CANCEL)) {
				mcu = session.get(MbrCodeUpdate.class, spin.getAsString(PARAM_KEY_OBJID));
				mcu.setMsgIdOid(msgIdOid);
				if (mcu.getOpStat().equals(MemberConstants.OP_STAT_GR))
					mcu.setOpStat(MemberConstants.OP_STAT_IP);
				else if (mcu.getOpStat().equals(MemberConstants.OP_STAT_SG))
					mcu.setOpStat(MemberConstants.OP_STAT_SI);
				else
					throw new KSPException(ErrorConstants.TU017_errorCode);
			}
			
			// Save or Update MbrCodeUpdate
			if(mcu != null) {
				session.saveOrUpdate(mcu);
				session.flush();
				spout.put(PARAM_KEY_OBJID, mcu.getObjid());	
			}
			
			if (!(purpose.equals(MemberConstants.PURPOSE_TU90_NEW) || purpose.equals(MemberConstants.PURPOSE_TU90_DELETE) || purpose.equals(MemberConstants.PURPOSE_TU92_CANCEL))) {
				spin.put("MEMBER_TITLE", new MemberModel().findByMbrId(oldMbrId).getTitle());
				MemberUtil.makeNotification(ErrorConstants._0000_errorCode, "1", spin.getAsString("MESSAGE_OID"), purpose,
						spin.getAsString("SENDER_REFERENCE"), spin.getAsString("SENDER_MEMBER"), spin, false, KSPConstants.UYE);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	@SuppressWarnings("unchecked")
	private static MbrCodeUpdate getMbrCodeUpdate(String oldMbrId, String newMbrId, String tradeRegDate, String updateDate, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder("");
			queryBuilder.append("from MbrCodeUpdate mcu where 1=1 ");
			
			if (oldMbrId != null)
				queryBuilder.append("and mcu.oldMbrId = :oldMbrId ");
			
			if (newMbrId != null)
				queryBuilder.append("and mcu.newMbrId = :newMbrId ");
			
			if (tradeRegDate != null)
				queryBuilder.append("and mcu.tradeRegDate = to_date(:tradeRegDate, 'YYYYMMDD') ");
			
			if (updateDate != null)
				queryBuilder.append("and mcu.updateDate = to_date(:updateDate, 'YYYYMMDD') ");
			
			if (opStat != null)
				queryBuilder.append("and mcu.opStat = :opStat ");
			
			Query<MbrCodeUpdate> query = session.createQuery(queryBuilder.toString());

			if (oldMbrId != null)
				query.setParameter(QUERY_PARAM_OLD_MBR_ID, oldMbrId);
			
			if (newMbrId != null)
				query.setParameter(QUERY_PARAM_NEW_MBR_ID, newMbrId);
			
			if (tradeRegDate != null)
				query.setParameter(QUERY_PARAM_TRADE_REG_DATE, tradeRegDate);
			
			if (updateDate != null)
				query.setParameter(QUERY_PARAM_UPDATE_DATE, updateDate);
			
			if (opStat != null)
				query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			
			if (!query.list().isEmpty())
				return query.list().get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return null;
	}
	
	private static void updateNewMbrId(String mbrId, String newMbrId, boolean isNew) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
		
			StringBuilder updateQueryBuilder = new StringBuilder();
			updateQueryBuilder.append("update UpdatedMbrCode umc             ");
			updateQueryBuilder.append("   set umc.newMbrId = :newMbrId       ");
			updateQueryBuilder.append(" where trunc(umc.updatedDate) = :date ");
			if(isNew)
				updateQueryBuilder.append(" and umc.newMbrId = :mbrId        ");
			else
				updateQueryBuilder.append(" and umc.oldMbrId = :mbrId        ");
			
			Query<?> query = session.createQuery(updateQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_NEW_MBR_ID, newMbrId);
			query.setParameter(QUERY_PARAM_MBR_ID    , mbrId);
			query.setParameter(QUERY_PARAM_DATE      , new MKKDateTime(true).getTime());
			
			int updatedCount = query.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, String.format("updateNewMbrId >> %d [ UpdatedMbrCode ] records updated. isNew [ %s ]", updatedCount, (isNew ? "Y" : "N")));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
	}
}