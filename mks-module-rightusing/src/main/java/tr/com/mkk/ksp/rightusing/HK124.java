package tr.com.mkk.ksp.rightusing;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT3;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TODAY;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author ggunay
 */
@Component(name = MksComponent.RightUsing)
public class HK124 implements ErrorConstants {

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_124_PROCESS)
	public SP process(SP spIn) throws KSPException {
		SP spOut 		= new SP();
		
		try {
			int totalRecordUpdateCount 		= 0;
			int totalCreateInstructionCount = 0;
			
			// Update SEC_RU_INFOS op stat record ON to OL
			totalRecordUpdateCount  = updateRightUsingInfoOpStat(true, false);

			// Update SEC_RU_INFOS op stat record OL to OK
			totalRecordUpdateCount += updateRightUsingInfoOpStat(false, true);
			
			String messageOid            = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			totalCreateInstructionCount  = processClosedAddDefAndNoBalanceForPaidOrFree(messageOid, true, false);
			totalCreateInstructionCount += processClosedAddDefAndNoBalanceForPaidOrFree(messageOid, false, true);
			
			if (totalRecordUpdateCount > 0 || totalCreateInstructionCount > 0)
				spOut.put(PARAM_KEY_RUN_DESC, "Görev başarılı olarak çalıştırıldı. Toplam " + totalRecordUpdateCount + " adet kayıt update edildi ve Toplam " + totalCreateInstructionCount + " adet instruction kaydı oluşturuldu.");

			spIn.put(KSPConstants.JOB_QUERY_SIZE, (totalRecordUpdateCount + totalCreateInstructionCount));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * @param messageOid
	 * @param isPaid
	 * @param isFree
	 * @throws KSPException
	 */
	private int processClosedAddDefAndNoBalanceForPaidOrFree(String messageOid, boolean isPaid, boolean isFree) throws KSPException {
		int listSize = 0;
		
		try {
			MKKDateTime today							= new MKKDateTime(true);
			String serbOid  							= new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid();
			
			List<Object[]> closedAddDefAndNoBalanceList = getInfoClosedAddDefAndNoBalanceForPaidOrFree(isPaid, isFree);

			for(Object[] row : closedAddDefAndNoBalanceList) {
				
				// accOid'si verilen hesabın bakiyesini arttırır ya da azaltır. Bu işlemi talimatlar ile yapar.
				// today, mbrIdOid, accOid, ruIsinMicOid, addDefOid, incAmount, messageOid  
				RightUsingUtil.incBalance(today.toString(), row[0].toString(), row[1].toString(), serbOid, row[2].toString(), row[3].toString(), (BigDecimal) row[4], messageOid);
				
				String isinOid = RightUsingUtil.getIsinMicFromOid(row[2].toString()).getAsString(PARAM_KEY_ISIN_OID);				
				// Hak kullandirimin ISIN koduna ait sermayesi, bedelli  artis miktari kadar artirilir.
				// isinOid, incAmount(), messageOid
				RightUsingUtil.incCapital(isinOid, (BigDecimal) row[4], messageOid);	
			}

			listSize = closedAddDefAndNoBalanceList.size();
			
		}catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return listSize;
	}
	
	/**
	 * @param isFromONToOL
	 * @param isFromOLToOK
	 * @return
	 * @throws DaoException
	 */
	private static int updateRightUsingInfoOpStat(boolean isFromONToOL, boolean isFromOLToOK) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append(" update RightUsingInfo rui                              ");
		queryBuilder.append("    set rui.opStat = :opStat                            ");
		queryBuilder.append("  where                                                 ");
		
		if(isFromONToOL)
			queryBuilder.append("    rui.capIncDate =                                ");
		else if(isFromOLToOK)
			queryBuilder.append("    rui.transDate =                                 ");
		
		queryBuilder.append("                           to_date(:today, 'yyyymmdd')  ");
		queryBuilder.append("    and rui.opStat = :opStat2                           ");
		queryBuilder.append("    and not exists ( select ruc                         ");
		queryBuilder.append("    		            from RightUserCandidate ruc      ");
		queryBuilder.append("    		           where ruc.ruInfoOid = rui.objid   ");
		queryBuilder.append("    		             and ruc.opStat <> :opStat3 )    ");
		
		Query<?> updateQuery = session.createQuery(queryBuilder.toString());
		
		String opStat  = "";
		String opStat2 = "";
		String process = "";
		
		if(isFromONToOL) {
			process = "updateRightUsingInfoOpStatFromONToOL";
			opStat  = RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI;
			opStat2 = RightUsingConstants.ONAY;
		}
		else if(isFromOLToOK) {
			process = "updateRightUsingInfoOpStatFromOLToOK";
			opStat 	= RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI;
			opStat2 = RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI;
		}
			
		updateQuery.setParameter(QUERY_PARAM_OP_STAT, 	opStat);
		updateQuery.setParameter(QUERY_PARAM_OP_STAT2,	opStat2);
		updateQuery.setParameter(QUERY_PARAM_OP_STAT3,	RightUsingConstants.ONAY);
		updateQuery.setParameter(QUERY_PARAM_TODAY, 	new MKKDateTime(true).toString());

		int updatedRecordCount = updateQuery.executeUpdate();
		
		MkkLogger.log(MkkLevel.INFO, String.format("[ %s ] >> %d record(s) update", process, updatedRecordCount));
		
		return updatedRecordCount;
	}
	
	/**
	 * Ek tanımı kapalı olup, bakiyesi olmayan bedelliler veya bedelsizler
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private List<Object[]> getInfoClosedAddDefAndNoBalanceForPaidOrFree(boolean isPaid, boolean isFree) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("       SELECT rui.mbrIdOid,                                                 ");
			queryBuilder.append("              aim.account.objid,                                            ");
			queryBuilder.append("              riwp.ruIsinMicOid,                                            ");
			queryBuilder.append("              rui.addDefOid,                                                ");
			
			if(isPaid)
				queryBuilder.append("          riwp.incAmount                                                ");
			
			if(isFree)
				queryBuilder.append("          sum(riwp.incAmount)                                           ");
			
			queryBuilder.append("         FROM RightUsingInfo rui,                                           ");
			
			if(isPaid)
				queryBuilder.append("          RuInfoWithPrice riwp,                                         ");
			
			if(isFree)
				queryBuilder.append("          RuInfoWOPrice riwp,                                           ");
			
			queryBuilder.append("              AccsInMbr aim                                                 ");
			queryBuilder.append("        WHERE rui.capIncDate = to_date(:today, 'yyyymmdd')                  ");
			queryBuilder.append("          AND rui.opStat = 'OL'                                             ");
			
			if(isPaid)
				queryBuilder.append("      AND rui.hasInfoWp = 'Y'                                           ");
			
			if(isFree)
				queryBuilder.append("      AND (rui.hasInfoWop = 'Y' or rui.hasInfoWopII = 'Y')              ");
			
			queryBuilder.append("          AND NOT EXISTS (                                                  ");
			queryBuilder.append("                           SELECT 1                                         ");
			queryBuilder.append("                             FROM RightUserCandidate ruc                    ");
			queryBuilder.append("                            WHERE ruc.ruInfoOid = rui.objid                 ");
			queryBuilder.append("                              AND ruc.ruDate = to_date(:today, 'yyyymmdd')  ");
			queryBuilder.append("                         )                                                  ");
			queryBuilder.append("          AND riwp.ruRefOid = rui.objid                                     ");
			queryBuilder.append("          AND aim.memberByMbrIdOid.objid = rui.mbrIdOid                     ");
			queryBuilder.append("          AND aim.mbrAccNo = 'IHRACH'                                       ");
			
			if(isFree) {
				queryBuilder.append(" GROUP BY rui.mbrIdOid,                                                 ");
				queryBuilder.append("          aim.account.objid,                                            ");
				queryBuilder.append("          riwp.ruIsinMicOid,                                            ");
				queryBuilder.append("          rui.addDefOid                                                 ");				
			}

			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_TODAY, 	new MKKDateTime(true).toString());
			
			List<Object[]> list = query.list();
			if(!list.isEmpty())
				return list;
		
		}catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return Collections.emptyList();
	}
	
}