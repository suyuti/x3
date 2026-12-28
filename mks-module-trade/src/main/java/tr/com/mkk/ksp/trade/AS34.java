package tr.com.mkk.ksp.trade;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.MbrSettlementConfirm;

@Component(name = MksComponent.Trade)
public class AS34 {
	private static final String PURPOSE_MKK = "AS34_BATCH_PROCESS_MKK";
	private static final String PURPOSE = "AS34_BATCH_PROCESS";

	@MksService(serviceName = MksServiceEnum.AS34_PROCESS_BATCH)
	public SP processBatch(SP spIn) throws KSPException {
		SP outSP = new SP();
		SP notifSP = new SP();
		SP MKKSP = new SP();
		String islemTarihi = new MKKDateTime(true).toDateString("/");
		int orderSum = 0;
		try {

			String queryMembers = "select distinct isd.iiMbrIdOid, isd.settlementType " +
			        "from InvSettlementDc isd , Member mbr " +
			        "where isd.settlementDate = :today " +
			        "and mbr.memberStatus.mbrStatusCode =:status " +
			        "and isd.settlementType = 'R' " +
			        "and mbr.objid = isd.iiMbrIdOid ";

			String querySettlementDc = ("select msc from MbrSettlementConfirm msc, Xmarket xm " +
			        "where msc.ciMbrIdOid =:ciMbrIdOid " +
			        "and msc.settlementDate = :today " +
			        "and xm.objid = msc.xmarketCodeOid " +
			        "and xm.xmarketCode = 'TB' " +
			        "and msc.opStat = 'O'");

			notifSP.put("XMARKET_CODE", KSPConstants.TAHVIL_BONO_PIYASASI);
			notifSP.put("TYPE", KSPConstants.ALIM_SATIM);
			notifSP.put("PURPOSE", PURPOSE);

			orderSum += makeNotification(queryMembers, querySettlementDc, notifSP, MKKSP);

			if (MKKSP.getSize("TABLE") > 0) {
				MKKSP.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
				MKKSP.put("TYPE", KSPConstants.ALIM_SATIM);
				MKKSP.put("PURPOSE", PURPOSE_MKK);
				MKKSP.put("MBR_ID", KSPConstants.MKK_CODE);
				MKKSP.put("SETTLEMENT_DATE", islemTarihi);
				TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, MKKSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return outSP;
	}

	@SuppressWarnings("unchecked")
	public static int makeNotification(String queryMembers, String querySettlementDc, SP notifSP, SP MKKSP) throws KSPException {
		Date date = new MKKDateTime(true).getTime();
		int orderSum = 0;
		try {

			Session session = HibernateUtil.getSession();

			Query<?> queryMember = session.createQuery(queryMembers);
			queryMember.setParameter("status", KSPConstants.MEMBER_STATUS_ACTIVE);
			queryMember.setParameter("today", date);
			
			List<?> memberList = queryMember.list();
			int index = MKKSP.getSize("TABLE");
			
			Query<MbrSettlementConfirm> parameters = session.createQuery(querySettlementDc);
			
			for (int mbrIndex = 0; mbrIndex < memberList.size(); mbrIndex++) {
				Object[] row    = (Object[]) memberList.get(mbrIndex);
				String mbrIdOid = (String) row[0];
				
				notifSP.put("SETTLEMENT_TYPE", (String) row[1]);
				
				parameters.setParameter("ciMbrIdOid", mbrIdOid);
				parameters.setParameter("today",      date);
				
				List<MbrSettlementConfirm> parameterList = parameters.list();

				String memberId = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER).put("OID", mbrIdOid)).getAsString("MBR_ID");
				
				if (parameterList.isEmpty()) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MEMBER_USERLIST);
					temp.put("MBR_CODE", memberId);
					temp.put("STATUS", KSPConstants.USER_ACTIVE);
					
					temp = ServiceExecuter.execute(temp);
					
					notifSP.put("MBR_ID", memberId);
					
					MKKSP.put("TABLE", index, "MEMBER_ID", memberId);
					
					for (int i = 0; i < temp.getSize("LIST"); i++) {
						orderSum++;
						notifSP.put("MBR_USERCODE", temp.getAsString("LIST", i, "USER_CODE"));
						TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, notifSP);
					}
					
					index++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return orderSum;
	}
}
