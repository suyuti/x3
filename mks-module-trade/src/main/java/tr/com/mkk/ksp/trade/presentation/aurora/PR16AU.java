/*
 * Created on 03.Mar.2004
 * 
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.trade.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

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
import tr.com.mkk.ksp.trade.orm.SettlementCalenderLog;

public class PR16AU extends AuroraScreenUI {

	/**
	 * Service Name: MKK_PR16AU_PROCESS
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR16AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spAccesControl;
		SP spProcess = new SP();
		boolean isChecked = false;
		boolean isEmpty = true;
		boolean isCancellation = false;
		try {

			int spIdx = 0;
			isCancellation = inBag.existsBagKey("CANCEL_FLAG") ? true : false;

			for (int i = 0; i < inBag.getSize("SETT_CALENDER_LIST"); i++) {

				if (inBag.get("SETT_CALENDER_LIST", i, "CHK").toBoolean()) {
					isChecked = true;

					if (!"".equals(inBag.get("SETT_CALENDER_LIST", i, "OID").toString())) {
						isEmpty = false;

						spProcess.put("PROCESS_LIST", spIdx, "OID", inBag.get("SETT_CALENDER_LIST", i, "OID").toString());

						if (!isCancellation) {
							if (TradeConstants.OP_STAT_GIRIS.equals(inBag.get("SETT_CALENDER_LIST", i, "OP_STAT").toString())) {
								spProcess.put("PROCESS_LIST", spIdx, "SERVICE_NAME", MksServiceEnum.PARAMETER_CLEARING_DATE_INSERT_APPROVE.toString());
								spProcess.put("PROCESS_LIST", spIdx, "PURPOSE", TradeConstants.PURPOSE_INSERT_CLEARINGDATE_PARAM_APPROVE);
							}
							else if (TradeConstants.OP_STAT_GUNCELLEME.equals(inBag.get("SETT_CALENDER_LIST", i, "OP_STAT").toString())) {
								spProcess.put("PROCESS_LIST", spIdx, "SERVICE_NAME", MksServiceEnum.PARAMETER_CLEARING_DATE_UPDATE_APPROVE.toString());
								spProcess.put("PROCESS_LIST", spIdx, "PURPOSE", TradeConstants.PURPOSE_UPDATE_CLEARINGDATE_PARAM_APPROVE);
							}
							else if (TradeConstants.OP_STAT_SILME.equals(inBag.get("SETT_CALENDER_LIST", i, "OP_STAT").toString())) {
								spProcess.put("PROCESS_LIST", spIdx, "SERVICE_NAME", MksServiceEnum.PARAMETER_CLEARING_DATE_DELETE_APPROVE.toString());
								spProcess.put("PROCESS_LIST", spIdx, "PURPOSE", TradeConstants.PURPOSE_DELETE_CLEARINGDATE_PARAM_APPROVE);
							}
						}
						else {
							spProcess.put("PROCESS_LIST", spIdx, "SERVICE_NAME", MksServiceEnum.PARAMETER_CLEARING_DATE_CANCEL.toString());
							spProcess.put("PROCESS_LIST", spIdx, "PURPOSE", TradeConstants.PURPOSE_CANCEL_CLEARINGDATE_PARAM);
						}

						spIdx++;
					}
				}
			}

			for (int i = 0; i < spProcess.getSize("PROCESS_LIST"); i++) {

				SP spin = new SP();
				spAccesControl = createMessage(inBag, KSPConstants.ALIM_SATIM, spProcess.getAsString("PROCESS_LIST", i, "PURPOSE"));
				spin.putAll(spAccesControl);
				spin.setServiceName(MksServiceEnum.valueOf(spProcess.getAsString("PROCESS_LIST", i, "SERVICE_NAME")));
				spin.put("OID", spProcess.getAsString("PROCESS_LIST", i, "OID"));
				createScreenMessage(outBag, "işleminiz başarılı bir şekilde gerçekleştirilmiştir.");
				ServiceExecuter.execute(spin);
			}

			if (spProcess.getSize("PROCESS_LIST") > 0) {
				// if we are here, everyything is ok!
				createScreenMessage(outBag, "işleminiz başarılı bir şekilde gerçekleştirilmiştir.");
			}
			else {
				if (!isChecked) {
					createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi. ");
				}
				else if (isEmpty) {
					createScreenMessage(outBag, "Seçilen kayıt(lar) boş olmamalıdır. ");
				}
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Service Name: MKK_PR16AU_GET_SETTLEMENT_CALENDER_LOG
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR16AU_GET_SETTLEMENT_CALENDER_LOG, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PR16AU_GET_SETTLEMENT_CALENDER_LOG)
 public static CSBag getSettlementCalenderLog(CSBag bagIn) throws CSException {
		CSBag bagOut = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String startDate = bagIn.get("START_DATE").toString();
			String endDate = bagIn.get("END_DATE").toString();
			String purpose = bagIn.get("PURPOSE").toString();
			String opStat = "";

			if ("GR".equals(purpose))
				opStat = TradeConstants.OP_STAT_GIRIS;
			else if ("GN".equals(purpose))
				opStat = TradeConstants.OP_STAT_GUNCELLEME;
			else if ("GS".equals(purpose))
				opStat = TradeConstants.OP_STAT_SILME;

			String sql = "select scl from SettlementCalenderLog scl "
					+ " where scl.opStat = :opStat"
					+ "   and scl.recStat = '" + TradeConstants.REC_STAT_ACTIVE + "' ";

			if (!"".equals(startDate))
				sql += "  and scl.exchTranDate >= TO_DATE( :start , 'YYYYMMDD') ";
			if (!"".equals(endDate))
				sql += "  and scl.exchTranDate <= TO_DATE( :end , 'YYYYMMDD') ";

			sql += " order by scl.exchTranDate, scl.settlementDate ";

			Query<?> query = session.createQuery(sql);

			if (!"".equals(startDate))
				query.setParameter("start", startDate);
			if (!"".equals(endDate))
				query.setParameter("end", endDate);

			query.setParameter("opStat", opStat);

			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				SettlementCalenderLog settCalenderLog = (SettlementCalenderLog) list.get(i);

				bagOut.put("SETT_CALENDER_LIST", i, "OID", settCalenderLog.getObjid());
				bagOut.put("SETT_CALENDER_LIST", i, "EXCH_TRAN_DATE", settCalenderLog.getExchTranDate());
				bagOut.put("SETT_CALENDER_LIST", i, "SETTLEMENT_DATE", settCalenderLog.getSettlementDate());
				bagOut.put("SETT_CALENDER_LIST", i, "MIC", TradeUtil.call_SECURITIES_GET_MIC_BY_OID(settCalenderLog.getMicOid()).getAsString("MIC"));
				bagOut.put("SETT_CALENDER_LIST", i, "X_MARKET",
						TradeUtil.call_SECURITIES_GET_DEFINED_XMARKET("", settCalenderLog.getMarketOid()).getAsString("XMARKET_CODE"));
				bagOut.put("SETT_CALENDER_LIST", i, "OP_STAT", settCalenderLog.getOpStat());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return bagOut;
	}

}