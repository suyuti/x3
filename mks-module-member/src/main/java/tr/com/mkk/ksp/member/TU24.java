package tr.com.mkk.ksp.member;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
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
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Member)
public class TU24 {

	/**
	 * <b>Servis adi: </b>CANCEL_MBR_ENTRIES_TU24 TU16 Üye Bilgi Tanımlama Onay/İptal ekranında bekleyen kayıtların iptali yapılır. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=41553341 <br>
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

	@MksService(serviceName = MksServiceEnum.CANCEL_MBR_ENTRIES_TU24)
	public SP cancelMbrEntries(SP spIn) throws KSPException {
		SP spOut = new SP();
		int orderSum = 0;
		try {

			String today = new MKKDateTime(true).toDateString();
			String settlementDate = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(today, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI, KSPConstants.NDAY_BEFORE, 3);

			orderSum += updateTempAddressOpStatIP(settlementDate);
			orderSum += updateMbrAuthContactsOpStatIP(settlementDate);
			orderSum += updateMbrIPAdressesOpStatIP(settlementDate);
			orderSum += updateMemberEntryOpStatIP(settlementDate);

			MemberUtil.makeNotification(ErrorConstants._0000_errorCode, "0", spIn.getAsString(PARAM_KEY_MESSAGE_OID), spIn.getAsString(PARAM_KEY_PURPOSE),
			        spIn.getAsString(PARAM_KEY_SENDER_REFERENCE),
			        spIn.getAsString(PARAM_KEY_SENDER_MEMBER), spOut, false, KSPConstants.BATCH_MSG_TYPE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spOut;
	}

	private static int updateTempAddressOpStatIP(String settlementDate) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryStr = new StringBuilder();
		queryStr.append("update TempAddress ta set ta.opStat = 'IP'");
		queryStr.append(" where ta.mbrEntry.objid");
		queryStr.append("    in (select me.objid from MemberEntry me");
		queryStr.append("                       where me.opStat= 'AG'");
		queryStr.append("                         and trunc(me.entryDate) <= to_date(:settlementDate,'yyyyMMdd'))");
		queryStr.append("   and ta.recordStatus = 'A'");

		Query<?> updateQuery = session.createQuery(queryStr.toString());
		updateQuery.setParameter(QUERY_PARAM_SETTLEMENT_DATE, settlementDate);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateTempAddressStatPI [ %s ] >> %d record(s) update", "", updatedRecordCount));

		return updatedRecordCount;
	}

	private static int updateMbrAuthContactsOpStatIP(String settlementDate) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryStr = new StringBuilder();
		queryStr.append("update MbrAuthContacts mac set mac.opStat = 'IP'");
		queryStr.append(" where mac.mbrIdOid");
		queryStr.append("    in (select mbr.objid from Member mbr, MemberEntry me");
		queryStr.append("                        where mbr.mbrId = me.mbrId");
		queryStr.append("                          and me.opStat= 'AG'");
		queryStr.append("                          and trunc(me.entryDate) <= to_date(:settlementDate,'yyyyMMdd'))");
		queryStr.append("   and mac.opStat in ('GN', 'GR') ");
		queryStr.append("   and mac.recordStatus = 'A'");

		Query<?> updateQuery = session.createQuery(queryStr.toString());
		updateQuery.setParameter(QUERY_PARAM_SETTLEMENT_DATE, settlementDate);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateMbrAuthContactsStatPI [ %s ] >> %d record(s) update", "", updatedRecordCount));

		return updatedRecordCount;
	}

	private static int updateMemberEntryOpStatIP(String settlementDate) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session
		        .createQuery("update MemberEntry me set me.opStat = 'IP' where me.opStat= 'AG' and trunc(me.entryDate) <= to_date(:settlementDate,'yyyyMMdd') and me.recordStatus = 'A'");
		updateQuery.setParameter(QUERY_PARAM_SETTLEMENT_DATE, settlementDate);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateMemberEntryOpStatPI [ %s ] >> %d record(s) update", "", updatedRecordCount));

		return updatedRecordCount;
	}

	private static int updateMbrIPAdressesOpStatIP(String settlementDate) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryStr = new StringBuilder();
		queryStr.append("update MbrIPAdresses mia set mia.opStat = 'IP'");
		queryStr.append(" where mia.mbrIdOid");
		queryStr.append("    in (select mbr.objid from Member mbr, MemberEntry me");
		queryStr.append("                        where mbr.mbrId = me.mbrId");
		queryStr.append("                          and me.opStat= 'AG'");
		queryStr.append("                          and trunc(me.entryDate) <= to_date(:settlementDate,'yyyyMMdd'))");
		queryStr.append("   and mia.opStat in ('GR') ");
		queryStr.append("   and mia.recordStatus = 'A'");

		Query<?> updateQuery = session.createQuery(queryStr.toString());
		updateQuery.setParameter(QUERY_PARAM_SETTLEMENT_DATE, settlementDate);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateMbrIPAdressesOpStatIP [ %s ] >> %d record(s) update", "", updatedRecordCount));

		return updatedRecordCount;
	}
}