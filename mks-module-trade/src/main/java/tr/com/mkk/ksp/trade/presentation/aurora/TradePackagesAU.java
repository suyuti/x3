/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.trade.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.TradePackages;

public class TradePackagesAU extends AuroraScreenUI implements KSPConstants {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TRADE_GET_TRADEPACKAGES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TRADE_GET_TRADEPACKAGES)
	public static CSBag getTradePackages(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String sReceivedDate = inBag.get("RECEIVED_DATE").toString();
			String sMsgFunction = inBag.get("MSG_FUNCTION").toString();
			boolean bIsAll = inBag.get("IS_NOT_EXECUTED").toBoolean();
			String sSql = " SELECT tps from Message m, TradePackages tps, MsgFunction mf " +
			        " where m.objid = tps.messageOid " +
			        " and m.msgFunctionOid = mf.objid " +
			        " and m.receivedDate = TO_DATE(:pReceivedDate,'YYYYMMDD') " +
			        " and mf.msgFunction = :pMsgFunction ";
			if (bIsAll)
				sSql += " and tps.isProcessed <> :pProcessed ";

			Session session = HibernateUtil.getSession();

			Query<TradePackages> query = session.createQuery(sSql);
			query.setParameter("pReceivedDate", sReceivedDate);
			query.setParameter("pMsgFunction", sMsgFunction);
			if (bIsAll)
				query.setParameter("pProcessed", KSPConstants.EVET);

			List<TradePackages> lstTradePackages = query.list();

			TradePackages tradePackage;
			String mbrIdOid;
			String sIsincode = "";
			String ciMbrCode = "";
			for (int i = 0; i < lstTradePackages.size(); i++) {
				tradePackage = lstTradePackages.get(i);
				if (tradePackage.getMbrOid() != null) {
					mbrIdOid = tradePackage.getMbrOid();
					SP spTemp = TradeUtil.call_ACCOUNT_GET_MEMBER_ByOid(mbrIdOid);
					if (spTemp.existsKey("MBR_ID"))
						ciMbrCode = spTemp.getAsString("MBR_ID");
				}

				if (tradePackage.getIsinMicOid() != null) {
					String sIsinMicOid = tradePackage.getIsinMicOid();
					SP spTemp = TradeUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByOid(sIsinMicOid);
					if (spTemp.existsKey("ISIN"))
						sIsincode = spTemp.getAsString("ISIN");
				}

				outBag.put("TRADE_PACKAGES_TABLE", i, "OBJID", tradePackage.getObjid());
				outBag.put("TRADE_PACKAGES_TABLE", i, "ISPROCESSED", tradePackage.getIsProcessed() == null ? "" : tradePackage.getIsProcessed());
				outBag.put("TRADE_PACKAGES_TABLE", i, "SETTLEMENT_DATE", tradePackage.getSettlementDate() == null ? "" : tradePackage.getSettlementDate());
				outBag.put("TRADE_PACKAGES_TABLE", i, "MBR_CODE", ciMbrCode);
				outBag.put("TRADE_PACKAGES_TABLE", i, "ISIN", sIsincode);
				outBag.put("TRADE_PACKAGES_TABLE", i, "ORDER_COUNT", tradePackage.getOrderCount() == null ? "" : tradePackage.getOrderCount().toString());
				outBag.put("TRADE_PACKAGES_TABLE", i, "ERROR", tradePackage.getErrorDesc());
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Secili AS Paketlerini Asynchron ServiceQueue"ya gönderir. Gönderirken paket Onceden i?lenmi? mi diye denetler. uyar?r. Gonderirken paket mutlaka locklanir.
	 * 
	 * @param TRADE_PACKAGES_TABLE
	 * @return
	 * @throws CSException SERVICE : MKK_TRADE_EXECUTE_TRADEPACKAGES
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TRADE_EXECUTE_TRADEPACKAGES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TRADE_EXECUTE_TRADEPACKAGES)
	public static CSBag executeTradePackages(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP messageSP = createMessage(inBag, KSPConstants.ALIM_SATIM, TradeConstants.PURPOSE_TRADE_EXECUTE_TRADEPACKAGE);

			SP spTradePackage = new SP();
			spTradePackage.setServiceName(MksServiceEnum.AS_VALIDATE_AND_EXECUTE_TRADEPACKAGE);

			for (int i = 0; i < inBag.getSize("TRADE_PACKAGES_TABLE"); i++) {
				if (inBag.get("TRADE_PACKAGES_TABLE", i, "SELECT").toString().equals("1")) {
					spTradePackage.put("TRADE_PACKAGE_OID", inBag.get("TRADE_PACKAGES_TABLE", i, "OBJID").toString());
					ServiceExecuter.execute(spTradePackage);
				}
			}

			createSuccessScreenMessage(outBag, "", messageSP.getAsString("MESSAGE_ID") + " mesaj numarası ile paketler çalıştırılmak uzere kuyruga gönderilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}
