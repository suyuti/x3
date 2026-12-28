
package tr.com.mkk.ksp.member;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_NEW_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MemberEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aaytar
 */
@Component(name = MksComponent.Member)
public class TU18 {

	/**
	 * <b>Servis adi: </b>DELETE_MBR_ENTRIES_BATCH_PROCESS <br>
	 * <b>Amac: </b>TU14 Üye Bilgi Tanımlama" ekranından girilen giriş ve güncelleme kayıtlarının "TU16 Üye Bilgi Tanımlama Onay İptal" ekranından 3 iş günü içerisinde onaylanmaması ya da
	 * reddedilmemesi durumunda kaydın ekrandan silinmesini sağlar.Yapılan işlem bildirim sistemine iletilir <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=22482893 <br>
	 * <b>Input:</b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DELETE_MBR_ENTRIES_BATCH_PROCESS)
	public SP approveMbrEmgContact(SP spIn) throws KSPException {
		SP spOut = new SP();
		int orderSum = 0;
		try {
			Session session = HibernateUtil.getSession();
			
			String today = new MKKDateTime(true).toDateString();
			String settlementDate = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(today, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI, KSPConstants.NDAY_BEFORE, 3);

			StringBuilder mainQueryBuilder = new StringBuilder();
			mainQueryBuilder.append("select distinct me.mbrId from MemberEntry  me ");
			mainQueryBuilder.append(" where me.opStat = :opStat ");
			mainQueryBuilder.append("   and trunc(me.entryDate) <=  to_date(:settlementDate, 'yyyyMMdd') ");
			
			Query<String> mainQuery = session.createQuery(mainQueryBuilder.toString());
			mainQuery.setParameter(QUERY_PARAM_OP_STAT        , MemberConstants.OP_STAT_ADRES_ENTRY);
			mainQuery.setParameter(QUERY_PARAM_SETTLEMENT_DATE, settlementDate);
			
			List<String> list = mainQuery.list();
			for (String mbrId : list) {
				orderSum += updateMemberEntryList(mbrId, settlementDate);
			
				spIn.put(PARAM_KEY_MBR_ID, mbrId);
				MemberUtil.makeNotification(ErrorConstants._0000_errorCode, "0", spIn.getAsString(PARAM_KEY_MESSAGE_OID), spIn.getAsString(PARAM_KEY_PURPOSE),
						spIn.getAsString(PARAM_KEY_SENDER_REFERENCE), spIn.getAsString(PARAM_KEY_SENDER_MEMBER), spOut, false, KSPConstants.BATCH_MSG_TYPE);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		
		return spOut;
	}
	
	/**
	 * 
	 * @param mbrId
	 * @param settlementDate
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static int updateMemberEntryList(String mbrId, String settlementDate) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("update MemberEntry                                              ");
			queryBuilder.append("   set opStat = :newOpStat, approvalDate = :date                ");
			queryBuilder.append(" where opStat = :opStat                                         ");
			queryBuilder.append("   and trunc(entryDate) <= to_date(:settlementDate, 'yyyyMMdd') ");
			queryBuilder.append("   and mbrId = :mbrId                                           ");

			Session session = HibernateUtil.getSession();

			Query<MemberEntry> updateStmt = session.createQuery(queryBuilder.toString());
			updateStmt.setParameter(QUERY_PARAM_OP_STAT        , MemberConstants.OP_STAT_ADRES_ENTRY);
			updateStmt.setParameter(QUERY_PARAM_SETTLEMENT_DATE, settlementDate);
			updateStmt.setParameter(QUERY_PARAM_MBR_ID         , mbrId);
			updateStmt.setParameter(QUERY_PARAM_NEW_OP_STAT    , MemberConstants.OP_STAT_CANCEL);
			updateStmt.setParameter(QUERY_PARAM_DATE           , new MKKDateTime().getDateTime());

			int updatedObjCount = updateStmt.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, String.format("updateMemberEntryList >> %d [ %s ] records updated", updatedObjCount, mbrId));
			
			return updatedObjCount;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return 0;
	}
}