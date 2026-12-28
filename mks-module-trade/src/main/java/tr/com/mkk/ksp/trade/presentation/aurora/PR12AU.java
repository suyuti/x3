/*
 * Created on 03.Mar.2004
 * 
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.trade.presentation.aurora;

import java.util.HashMap;
import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.SettlementCalender;

public class PR12AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR12_SAVE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PR12_SAVE)
	public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spProcess = new SP();
		try {
			// check for the duplicates
			checkDuplicates(inBag, "Dates");

			String hiddenOid;
			int spIdx = 0;

			for (int i = 0; i < inBag.getSize("Hidden"); i++) {

				hiddenOid = inBag.get("Hidden", i, "OID").toString();
				boolean exists = false;

				for (int j = 0; j < inBag.getSize("Dates"); j++) {
					if (hiddenOid.equals(inBag.get("Dates", j, "OID").toString())) {
						exists = true;
						break;
					}
				}

				if (!exists) {
					spProcess.put("PROCESS_LIST", spIdx, "SERVICE_NAME", MksServiceEnum.PARAMETER_CLEARING_DATE_DELETE_ENTRY.toString());
					spProcess.put("PROCESS_LIST", spIdx, "PURPOSE", TradeConstants.PURPOSE_DELETE_CLEARINGDATE_PARAM_ENTRY);
					spProcess.put("PROCESS_LIST", spIdx, "MIC", inBag.get("MIC").toString());
					spProcess.put("PROCESS_LIST", spIdx, "MarketGroup", inBag.get("MarketGroup").toString());
					spProcess.put("PROCESS_LIST", spIdx, "StockProcessDate", inBag.get("Hidden", i, "StockProcessDate").toString());
					spProcess.put("PROCESS_LIST", spIdx, "ClearingDate", inBag.get("Hidden", i, "ClearingDate").toString());
					spIdx++;
				}
			}

			String DatesOid;
			int hiddenIdx = 0;

			for (int i = 0; i < inBag.getSize("Dates"); i++) {

				DatesOid = inBag.get("Dates", i, "OID").toString();
				String datesStockProcessDate = inBag.get("Dates", i, "StockProcessDate").toString();
				String datesClearingDate = inBag.get("Dates", i, "ClearingDate").toString();

				boolean exists = false;

				for (int j = 0; j < inBag.getSize("Hidden"); j++) {
					if (DatesOid.equals(inBag.get("Hidden", j, "OID").toString())) {
						exists = true;
						hiddenIdx = j;
						break;
					}
				}

				if (!exists) {
					spProcess.put("PROCESS_LIST", spIdx, "SERVICE_NAME", MksServiceEnum.PARAMETER_CLEARING_DATE_INSERT_ENTRY.toString());
					spProcess.put("PROCESS_LIST", spIdx, "PURPOSE", TradeConstants.PURPOSE_INSERT_CLEARINGDATE_PARAM_ENTRY);
					spProcess.put("PROCESS_LIST", spIdx, "MIC", inBag.get("MIC").toString());
					spProcess.put("PROCESS_LIST", spIdx, "MarketGroup", inBag.get("MarketGroup").toString());
					spProcess.put("PROCESS_LIST", spIdx, "StockProcessDate", datesStockProcessDate);
					spProcess.put("PROCESS_LIST", spIdx, "ClearingDate", datesClearingDate);
					spIdx++;
				}
				else {
					if (!(datesStockProcessDate.equals(inBag.get("Hidden", hiddenIdx, "StockProcessDate").toString()) &&
							datesClearingDate.equals(inBag.get("Hidden", hiddenIdx, "ClearingDate").toString()))) {
						spProcess.put("PROCESS_LIST", spIdx, "SERVICE_NAME", MksServiceEnum.PARAMETER_CLEARING_DATE_UPDATE_ENTRY.toString());
						spProcess.put("PROCESS_LIST", spIdx, "PURPOSE", TradeConstants.PURPOSE_UPDATE_CLEARINGDATE_PARAM_ENTRY);
						spProcess.put("PROCESS_LIST", spIdx, "MIC", inBag.get("MIC").toString());
						spProcess.put("PROCESS_LIST", spIdx, "MarketGroup", inBag.get("MarketGroup").toString());
						spProcess.put("PROCESS_LIST", spIdx, "StockProcessDate", datesStockProcessDate);
						spProcess.put("PROCESS_LIST", spIdx, "ClearingDate", datesClearingDate);
						spIdx++;
					}
				}
			}

			for (int i = 0; i < spProcess.getSize("PROCESS_LIST"); i++) {

				SP spin = new SP();
				SP spAccesControl = createMessage(inBag, KSPConstants.ALIM_SATIM, spProcess.getAsString("PROCESS_LIST", i, "PURPOSE"));
				spin.putAll(spAccesControl);
				spin.setServiceName(MksServiceEnum.valueOf(spProcess.getAsString("PROCESS_LIST", i, "SERVICE_NAME")));
				spin.put("MIC", spProcess.getAsString("PROCESS_LIST", i, "MIC"));
				spin.put("MarketGroup", spProcess.getAsString("PROCESS_LIST", i, "MarketGroup"));
				spin.put("StockProcessDate", spProcess.getAsString("PROCESS_LIST", i, "StockProcessDate"));
				spin.put("ClearingDate", spProcess.getAsString("PROCESS_LIST", i, "ClearingDate"));

				ServiceExecuter.execute(spin);
			}

			if (spProcess.getSize("PROCESS_LIST") > 0) {
				// if we are here, everyything is ok!
				createScreenMessage(outBag, "işleminiz başarılı bir şekilde gerçekleştirilmiştir.");
			}
			else {
				createScreenMessage(outBag, "işleminizde herhangi bir değişiklik bulunamamıştır.İşleminizi tekrar gözden geçirin. ");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	protected static SP createSP(CSBag inBag, String bagKey) throws CSException {
		SP spin = new SP();

		try {
			spin.put("ORDER_INDEX", "0");
			spin.put("MIC", inBag.get("MIC").toString());
			spin.put("MarketGroup", inBag.get("MarketGroup").toString());

			for (int i = 0; i < inBag.getSize(bagKey); i++) {

				spin.put("DateSection", i, "DateDetails", "");
				spin.put("DateSection", i, "StockProcessDate", inBag.get(bagKey, i, "StockProcessDate").toString());
				spin.put("DateSection", i, "ClearingDate", inBag.get(bagKey, i, "ClearingDate").toString());
				spin.put("DateSection", i, "OID", inBag.get(bagKey, i, "OID").toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return spin;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR12_SETHDNTABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PR12_SETHDNTABLE)
 public static CSBag sethdnTable(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		for (int i = 0; i < inBag.getSize("Dates"); i++) {
			outBag.put("Hidden", i, "StockProcessDate", inBag.get("Dates", i, "StockProcessDate").toString());
			outBag.put("Hidden", i, "ClearingDate", inBag.get("Dates", i, "ClearingDate").toString());
			outBag.put("Hidden", i, "OID", inBag.get("Dates", i, "OID").toString());
		}
		return outBag;
	}

	/**
	 * Service Name: MKK_PR12_QUERY
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR12_QUERY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PR12_QUERY)
 public static CSBag query(CSBag bagIn) throws CSException {
		CSBag bagOut = new CSBag();

		Session session = null;
		Iterator iterator = null;
		try {
			session = HibernateUtil.getSession();
			String micCode = bagIn.get("Mic").toString();
			String marketCode = bagIn.get("Market").toString();

			Query<?> query = session.createQuery("select calendar from SettlementCalender calendar "
					+ " where calendar.micOid = :micOid "
					+ "   and calendar.marketOid = :marketOid "
					+ "   and calendar.exchTranDate >= TO_DATE( :start , 'YYYYMMDD') "
					+ "   and calendar.exchTranDate <= TO_DATE( :end , 'YYYYMMDD') "
					+ " order by calendar.exchTranDate, calendar.settlementDate");

			query.setParameter("micOid", TradeUtil.call_SECURITIES_GET_MIC(micCode).getAsString("MIC_OID"));
			query.setParameter("marketOid", TradeUtil.call_SECURITIES_GET_DEFINED_XMARKET(marketCode, "").getAsString("XMARKET_OID"));
			query.setParameter("start", bagIn.get("Start").toString());
			query.setParameter("end", bagIn.get("End").toString());

			iterator = query.iterate();
			int i = 0;
			while (iterator.hasNext()) {
				SettlementCalender calender = (SettlementCalender) iterator.next();

				bagOut.put("Dates", i, "StockProcessDate", calender.getExchTranDate());
				bagOut.put("Dates", i, "ClearingDate", calender.getSettlementDate());
				bagOut.put("Dates", i, "OID", calender.getObjid());

				i++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return bagOut;
	}

	@SuppressWarnings("unchecked")
	private static void checkDuplicates(CSBag inBag, String bagKey) throws KSPException, CSException  {
		HashMap map = new HashMap();

		for (int i = 0; i < inBag.getSize(bagKey); i++) {
			String exchTranDate = inBag.get(bagKey, i, "StockProcessDate").toString();
			String settlementDate = inBag.get(bagKey, i, "ClearingDate").toString();

			if (map.containsValue(exchTranDate)) 
				throw new KSPException(ErrorConstants.PR02_errorCode, "Borsa işlem tarihi aynı MIC ve Piyasa için birden fazla tanımlanamaz");

			map.put(settlementDate, exchTranDate);
		}

	}

}