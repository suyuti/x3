package tr.com.mkk.ksp.trade;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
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
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;

@Component(name = MksComponent.Trade)
public class AS36 {

	@MksService(serviceName = MksServiceEnum.AS36_BATCH_PROCESS)
	public SP process(SP spIn) throws KSPException {
		Session session = null;
		SP outSP = new SP();
		SP notifSP = new SP();
		SP MKKSP = new SP();
		String islemTarihi = new MKKDateTime(true).toDateString("/");
		Connection conn = null;
		PreparedStatement stat = null;
		ResultSet rs = null;
		int index = 0;
		Date yesterday = MKKDateTimeUtil.addDays(-1).getTime();
		int orderSum = 0;
		try {
			outSP.putAll(spIn);
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			session = HibernateUtil.getSession();

			String queryMembers = "SELECT "
					+ CacheUtil.getGeneralParamByKeyCode("AS36_MEMBER_SQL_HINT", "/*+leading(ac) index(ISD, I_INVSETDC_SDATEIICSD) */").getKeyValue()
					+ " " +
					" DISTINCT ISD.II_MBR_ID_OID FROM   INV_SETTLEMENT_DC ISD, SETTLEMENT_CALENDER SC, ERROR_CODES ER," +
					" ACCOUNTS A,ACCOUNT_CLASSES AC WHERE ISD.RECORD_STATUS = 'A' AND SC.RECORD_STATUS = 'A' AND ER.RECORD_STATUS = 'A'" +
					" AND A.RECORD_STATUS = 'A' AND AC.RECORD_STATUS = 'A' AND A.ACC_CLASS_OID = AC.OBJID" +
					" AND A.OBJID= ISD.ii_Csd_Acc_Id_Oid AND AC.ACC_CLASS = ? AND ( (ISD.SETTLEMENT_DATE = SC.SETTLEMENT_DATE)" +
					" AND (SC.EXCH_TRAN_DATE = ?) AND (ER.ERROR_CODE = '0000' AND ISD.ERROR_CODE_OID = ER.OBJID))";

			stat = conn.prepareStatement(queryMembers);
			stat.setString(1, KSPConstants.HALKA_ARZ);
			stat.setDate(2, new java.sql.Date(yesterday.getTime()));

			String querySettlementDc = ("select inv.iiMbrAccNo,im.isin.isin,sad.addDefCode,inv.dcFlag,inv.amount " +
					"from InvSettlementDc inv,Account accs ,IsinsMic im,SecAdditionalDef sad ,SettlementCalender sc " +
					"where inv.iiCsdAccIdOid = accs.objid and inv.settlementDate = sc.settlementDate " +
					"and inv.isinMicOid = im.objid and sc.exchTranDate = :today and sc.marketOid = :marketOid " +
					"and inv.addDefCodeOid = sad.objid and accs.accountClass.accClass =:halkaArz " +
					"and inv.iiMbrIdOid =:mbrIdOid and inv.errorCode.errorCode = :errorCode ");

			rs = stat.executeQuery();
			List<String> mbrIdOidList = new ArrayList<>();
			while (rs.next()) {
				orderSum++;
				mbrIdOidList.add(rs.getString(1));
			}
			
			Query parameters = session.createQuery(querySettlementDc);
			
			for (int i = 0; i < orderSum; i++) {
				String mbrIdOid = mbrIdOidList.get(i);
				parameters.setParameter("today", new MKKDateTime(true).getTime());
				parameters.setParameter("mbrIdOid", mbrIdOid );
				parameters.setParameter("halkaArz", KSPConstants.HALKA_ARZ);
				parameters.setParameter("marketOid", TradeUtil.getXMarketOid(KSPConstants.HISSE_SENEDI_PIYASASI));
				parameters.setParameter("errorCode", ErrorConstants._0000_errorCode);

				List lst = parameters.list();

				String memberId = "";
				String hesap = "";
				String isin = "";
				String ekTanim = "";
				String islemTip = "";
				String adet = "";
				memberId = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER).put("OID", mbrIdOid)).getAsString("MBR_ID");
				for (int k = 0; k < lst.size(); k++) {
					Object[] row = (Object[]) lst.get(k);
					hesap = (String) row[0];
					isin = (String) row[1];
					ekTanim = (String) row[2];
					islemTip = (String) row[3];
					adet = row[4].toString();

					if (StringUtils.equals(KSPConstants.BORC, islemTip))
						islemTip = "BORÇ";
					else if (StringUtils.equals(KSPConstants.ALACAK, islemTip))
						islemTip = "ALACAK";

					notifSP.put("TABLE", k, "HESAP", hesap)
							.put("TABLE", k, "ISIN", isin)
							.put("TABLE", k, "EK_TANIM", ekTanim)
							.put("TABLE", k, "ISLEM_TIPI", islemTip)
							.put("TABLE", k, "ADET", adet)
							.put("TABLE", k, "MBR_ID", memberId)
							.put("MBR_ID", memberId);

					MKKSP.put("TABLE", index, "MBR_ID", memberId)
							.put("TABLE", index, "HESAP", hesap)
							.put("TABLE", index, "ISIN", isin)
							.put("TABLE", index, "EK_TANIM", ekTanim)
							.put("TABLE", index, "ISLEM_TIPI", islemTip)
							.put("TABLE", index, "ADET", adet);
					index++;
				}

				if (notifSP.getSize("TABLE") > 0) {
					notifSP.putAll(outSP);
					notifSP.put("MSG_FUNCTION_OID", TradeUtil.call_ACCESS_CONTROL_GET_MSG_FUNCTION(TradeConstants.PURPOSE_XB_AS_AS36_TRADE_BATCH)
							.getAsString("MSG_FUNC_OID"));
					notifSP.put("ISLEM_TARIHI", islemTarihi);
					TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, notifSP);
					notifSP.removeAll("TABLE");
					notifSP.clear();
				}
			}

			if (index != 0) {
				MKKSP.putAll(outSP);
				MKKSP.put("MSG_FUNCTION_OID", TradeUtil.call_ACCESS_CONTROL_GET_MSG_FUNCTION(TradeConstants.PURPOSE_XB_AS_AS36_TRADE_BATCH_MKK)
						.getAsString("MSG_FUNC_OID"));
				MKKSP.put("MBR_ID", KSPConstants.MKK_CODE);
				MKKSP.put("ISLEM_TARIHI", islemTarihi);
				TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, MKKSP);
			}

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
			JdbcUtil.close(conn);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return outSP;
	}
}