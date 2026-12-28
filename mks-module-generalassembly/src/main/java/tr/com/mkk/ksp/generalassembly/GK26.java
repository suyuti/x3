/*
 * Created on 18.Ara.2006
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.generalassembly;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPITAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GK_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBJECT_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_MBR_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_USR_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE_1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE_2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_GK_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.generalassembly.internal.GKConstants;
import tr.com.mkk.ksp.generalassembly.internal.GKUtil;
import tr.com.mkk.ksp.generalassembly.orm.GkControlInfo;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author vdogan
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.GeneralAssembly)
public class GK26 implements KSPConstants {

	/**
	 * GK_GK26_FIND_INCOMPLETE_INFOS
	 *
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GK_GK26_FIND_INCOMPLETE_INFOS)
	public SP processfindIncompleteGkInfos(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		SP notifSP = new SP();
		MKKDateTime sysdate = new MKKDateTime(true);
		
		try {
			session = HibernateUtil.getSession();
			
			// ------------------------------------------------------------------------------------
			// Hafta sonları ve resmi tatil günlerinde kullanıcıya mail
			// bildirimi yapılmayacak
			// ------------------------------------------------------------------------------------
			if (SettlementCalendarUtil.isExchangeDateDefined(sysdate.toString(), MICS_XIST, HISSE_SENEDI_PIYASASI)) {

				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select gci from GkControlInfo gci ");
				queryBuilder.append(" where gci.gkDate >= to_date(:date1,'YYYYMMDD') ");
				queryBuilder.append("   and gci.gkDate <= to_date(:date2,'YYYYMMDD') ");
				queryBuilder.append("   and gci.opStat = 'ON' ");

				Query<GkControlInfo> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_DATE_1, sysdate.toString());
				query.setParameter(QUERY_PARAM_DATE_2, MKKDateTimeUtil.addDays(sysdate, Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("GK26_DAY_PARAM", "3").getKeyValue())).toString());
				List<GkControlInfo> list = query.list();
				spin.put(JOB_QUERY_SIZE, list.size());

				SP tempSP = new SP();
				int cnt = 0;

				StringBuilder queryGkBuilder = new StringBuilder();
				queryGkBuilder.append("select gi from GkInfo gi ");
				queryGkBuilder.append(" where gi.isinOid = :isinOid ");
				queryGkBuilder.append("   and gi.startDate = to_date(:gkDate,'YYYYMMDD') ");
				queryGkBuilder.append("   and gi.status = 'ON' ");
				Query<?> queryGk = session.createQuery(queryGkBuilder.toString());
				
				SP egkInfosExecuteQueryResultSP = new SP();
				for (int i = 0; i < list.size(); i++) {
					GkControlInfo gci = list.get(i);
					
					notifSP.clear();
					tempSP.clear();
					tempSP.put(PARAM_KEY_OID, gci.getMbrIdOid());
					tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					tempSP = ServiceExecuter.execute(tempSP);
					if (StringUtils.isNotEmpty(tempSP.getAsString(PARAM_KEY_MBR_STATUS_CODE)) && tempSP.getAsString(PARAM_KEY_MBR_STATUS_CODE).equals(MEMBER_STATUS_CLOSED)) {
							MkkLogger.log(MkkLevel.INFO, "GK26LOG:MAIL ATILMAK ISTENEN UYE KAPALI...");
							continue;
					}

					tempSP.clear();
					tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_ALL_ISINS_MICS_FOR_MBR);
					tempSP.put(PARAM_KEY_MBR_ID_OID, gci.getMbrIdOid());
					tempSP = ServiceExecuter.execute(tempSP);

					cnt = 0;
					for (int k = 0; k < tempSP.getSize(PARAM_KEY_LIST); k++) {
						if ((tempSP.getAsString(PARAM_KEY_LIST, k, PARAM_KEY_GROUP_CODE).equals(GROUP_CODE_E) || tempSP.getAsString(PARAM_KEY_LIST, k, PARAM_KEY_GROUP_CODE).equals(GROUP_CODE_Y) || tempSP.getAsString(PARAM_KEY_LIST, k, PARAM_KEY_GROUP_CODE).equals(GROUP_CODE_MZ)
						        || tempSP.getAsString(PARAM_KEY_LIST, k, PARAM_KEY_GROUP_CODE).equals(GROUP_CODE_I))
						        && (tempSP.getAsString(PARAM_KEY_LIST, k, PARAM_KEY_SEC_STAT).equals(GROUP_CODE_Y) && (tempSP.get(PARAM_KEY_LIST, k, PARAM_KEY_CAPITAL).toBigDecimal().compareTo(BigDecimal.valueOf(0)) > 0))) {
							queryGk.setParameter(QUERY_PARAM_ISIN_OID, tempSP.getAsString(PARAM_KEY_LIST, k, PARAM_KEY_ISIN_OID));
							queryGk.setParameter(QUERY_PARAM_GK_DATE, MKKDateTimeUtil.formatAsMKKDate(gci.getGkDate()));
							
							egkInfosExecuteQueryResultSP.clear();
							egkInfosExecuteQueryResultSP.setServiceName(MksServiceEnum.COMMON_PROCESS_IS_DATA_EXISTS_IN_EGK_INFOS);
							egkInfosExecuteQueryResultSP.put(PARAM_KEY_MKK_DATE, MKKDateTimeUtil.formatAsMKKDate(gci.getGkDate()));
							egkInfosExecuteQueryResultSP.put(PARAM_KEY_MBR_ID_OID, gci.getMbrIdOid());
							boolean result = ServiceExecuter.execute(egkInfosExecuteQueryResultSP).get(PARAM_KEY_RESULT).toBoolean();
							
							if (queryGk.list().isEmpty() && result) {
								MkkLogger.log(MkkLevel.INFO, "GK26LOG:ISIN :" + tempSP.getAsString(PARAM_KEY_LIST, k, PARAM_KEY_MKK_ISIN_CODE) + " GKINFO bulunamadı...");
								notifSP.put(PARAM_KEY_ISIN_LIST, cnt, PARAM_KEY_MKK_ISIN_CODE, tempSP.getAsString(PARAM_KEY_LIST, k, PARAM_KEY_MKK_ISIN_CODE));
								notifSP.put(PARAM_KEY_ISIN_LIST, cnt, PARAM_KEY_ISIN_DESC, tempSP.getAsString(PARAM_KEY_LIST, k, PARAM_KEY_ISIN_DESC));
								cnt++;
							}
							else {
								MkkLogger.log(MkkLevel.INFO, "GK26LOG:ISIN :" + tempSP.getAsString(PARAM_KEY_LIST, k, PARAM_KEY_MKK_ISIN_CODE) + " GKINFO bulundu...");
							}
						}
					}

					if (notifSP.getSize(PARAM_KEY_ISIN_LIST) > 0) {

						notifSP.put(PARAM_KEY_TYPE, BATCH_MSG_TYPE);
						notifSP.put(PARAM_KEY_MESSAGE_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
						notifSP.put(PARAM_KEY_PURPOSE, GKConstants.PURPOSE_GK26_BATCH);
						notifSP.put(PARAM_KEY_SUBJECT_PARAM, GKConstants.SUBJECT_GK26_NOTIFICATION);

						tempSP = GKUtil.getMember("", gci.getMbrIdOid());
						notifSP.put(PARAM_KEY_GK_MBR_ID, tempSP.getAsString(PARAM_KEY_MBR_ID));
						notifSP.put(PARAM_KEY_GK_DATE, MKKDateTimeUtil.formatAsDateSlash(gci.getGkDate()));
						notifSP.put(PARAM_KEY_TO_MBR_PARAM, tempSP.getAsString(PARAM_KEY_MBR_ID));
						// üye bildirimi
						GKUtil.callNotificationInNewTx(notifSP, String.valueOf(1), ErrorConstants._0000_errorCode, "");

						// mkk bildirimi
						notifSP.remove(PARAM_KEY_TO_USR_PARAM);
						notifSP.put(PARAM_KEY_PURPOSE, GKConstants.PURPOSE_GK26_MKK);
						notifSP.put(PARAM_KEY_TYPE, GENEL_KURUL);
						notifSP.put(PARAM_KEY_TO_MBR_PARAM, MKK_CODE);
						GKUtil.callNotificationInNewTx(notifSP, "1", ErrorConstants._0000_errorCode, "");
					}
				}
			}
			else
				MkkLogger.log(MkkLevel.INFO, "MIC: " + MICS_XIST + " - XMARKET: " + HISSE_SENEDI_PIYASASI + " icin "
				        + sysdate.toDateString("/") + " tarihi resmi isgunu degildir. Islem yapilmayacak. ");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	 @MksService(serviceName = MksServiceEnum.COMMON_PROCESS_IS_DATA_EXISTS_IN_EGK_INFOS)
		public SP commonProcessEntryLog(SP spIn) throws KSPException {
			Connection conn = null;
			PreparedStatement pstmt = null;
			ResultSet resultSet = null;
			SP spOut = new SP();
			try {
				String formatAsMKKDate = spIn.getAsStringNotFound(PARAM_KEY_MKK_DATE);
				String mbrIdOid = spIn.getAsStringNotFound(PARAM_KEY_MBR_ID_OID);

				conn = JdbcUtil.getConnection(MKKDS);

				StringBuilder queryStr = new StringBuilder();
				queryStr.append(" SELECT OBJID ");
				queryStr.append("   FROM EGKOWNER.EGK_INFOS ");
				queryStr.append("  WHERE EGK_TYPE in ('OL','OU') ");
				queryStr.append("    AND EGK_STATE = '2' ");
				queryStr.append("    AND EGK_DATE =  to_date(?,'YYYYMMDD') ");
				queryStr.append("    AND ISSUER_MEMBER_OID = ?  ");

				pstmt = conn.prepareStatement(queryStr.toString());
				pstmt.setString(1, formatAsMKKDate);
				pstmt.setString(2, mbrIdOid);
				resultSet = pstmt.executeQuery();
				spOut.put(PARAM_KEY_RESULT,  !resultSet.next());
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
			finally {
				JdbcUtil.closeAll(conn, pstmt, resultSet);
			}
			return spOut;
		}
}