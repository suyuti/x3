/*
 * Created on 14.Nis.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.etf;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.etf.internal.ETFConstants;
import tr.com.mkk.ksp.etf.internal.ETFUtil;
import tr.com.mkk.ksp.exchangetradefund.orm.EtfBalance;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author mdemir
 */
@Component(name = MksComponent.ExchangeTradeFund)
public class BF16 implements ErrorConstants, ETFConstants, KSPConstants {

	/**
	 * SERVICE_BF_PROCESS_ETF_BALANCES_BATCH
	 * 
	 * Her bir üyenin Borsa Yatırım Fonu bakiyelerini tarih,üye,isin,ek tanım,brüt bakiye, net bakiye bazında hesaplar
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BF_PROCESS_ETF_BALANCES_BATCH)
	public SP processEtfBalancesBatch(SP spIn) throws KSPException {
		SP outSp = new SP();
		Session session = null;

		HashMap keyMap = new HashMap();
		String key;
		int orderSum = 0;
		try {

			session = HibernateUtil.getSession();
			String subAccCodeOidRHNA = ETFUtil.call_ACCOUNT_GET_SUBACCOUNT_FROM_CODE(REHIN_ALINAN_KIYMETLER);

			Calendar calendar = Calendar.getInstance();
			calendar.add(Calendar.DATE, -1);
			Date balanceDate = MKKDateTimeUtil.parseMKKDateFormattedString(MKKDateTimeUtil.formatAsMKKDate(calendar.getTime()));

			SP spBalance = ETFUtil.call_INSTRUCTION_GET_BALANCE_BY_SUBACCCODE_NOTIHRAC("'" + subAccCodeOidRHNA + "'", balanceDate);

			String csdAccIdOid;
			String mbrIdOid;
			String addDefCodeOid;
			String isinMicOid;
			BigDecimal balance;
			boolean hasGrossDividend;

			for (int i = 0; i < spBalance.getSize("BALANCE"); i++) {

				csdAccIdOid = spBalance.getAsString("BALANCE", i, "CSD_ACC_ID_OID");
				mbrIdOid = spBalance.getAsString("BALANCE", i, "MBR_ID_OID");
				addDefCodeOid = spBalance.getAsString("BALANCE", i, "ADD_DEF_CODE_OID");
				isinMicOid = spBalance.getAsString("BALANCE", i, "ISIN_MIC_OID");
				balance = spBalance.get("BALANCE", i, "BALANCE").toBigDecimal();

				hasGrossDividend = ETFUtil.call_RIGHTUSING_IS_GROSSDIVIDEND_EXISTS(csdAccIdOid);

				key = mbrIdOid + isinMicOid + addDefCodeOid;

				if (!keyMap.containsKey(key)) {

					SP eftBalSP = new SP();
					eftBalSP.put("CSD_ACC_ID_OID", csdAccIdOid);
					eftBalSP.put("MBR_ID_OID", mbrIdOid);
					eftBalSP.put("ISIN_MIC_OID", isinMicOid);
					eftBalSP.put("ADD_DEF_CODE_OID", addDefCodeOid);

					if (hasGrossDividend) {
						eftBalSP.put("GROSS_BALANCE", balance);
						eftBalSP.put("NET_BALANCE", "0");
					}
					else {
						eftBalSP.put("GROSS_BALANCE", "0");
						eftBalSP.put("NET_BALANCE", balance);
					}

					keyMap.put(key, eftBalSP);
				}
				else {
					SP eftBalSP = (SP) keyMap.get(key);

					BigDecimal grossBalance = eftBalSP.get("GROSS_BALANCE").toBigDecimal();
					BigDecimal netBalance = eftBalSP.get("NET_BALANCE").toBigDecimal();

					if (hasGrossDividend)
						eftBalSP.put("GROSS_BALANCE", grossBalance.add(balance));
					else
						eftBalSP.put("NET_BALANCE", netBalance.add(balance));

					keyMap.put(key, eftBalSP);
				}
			}

			SP spOldBalance = ETFUtil.call_INSTRUCTION_GET_OLD_BALANCE_BY_SUBACCCODE_NOTIHRAC(subAccCodeOidRHNA, balanceDate);

			String plListOid = "";
			String sdrAccIdOid;
			String rcvMbrIdOid;

			for (int i = 0; i < spOldBalance.getSize("BALANCE"); i++) {

				csdAccIdOid = spOldBalance.getAsString("BALANCE", i, "CSD_ACC_ID_OID");
				addDefCodeOid = spOldBalance.getAsString("BALANCE", i, "ADD_DEF_CODE_OID");
				isinMicOid = spOldBalance.getAsString("BALANCE", i, "ISIN_MIC_OID");
				balance = spOldBalance.get("BALANCE", i, "BALANCE").toBigDecimal();
				plListOid = spOldBalance.getAsString("BALANCE", i, "PL_LIST_OID");

				rcvMbrIdOid = ETFUtil.call_COLLATERAL_GET_PL_LIST_BY_OID(plListOid).getAsString("RCV_MEMBER");
				sdrAccIdOid = ETFUtil.call_COLLATERAL_GET_PL_LIST_BY_OID(plListOid).getAsString("SENDER_ACCOUNT");

				hasGrossDividend = ETFUtil.call_RIGHTUSING_IS_GROSSDIVIDEND_EXISTS(sdrAccIdOid);

				key = rcvMbrIdOid + isinMicOid + addDefCodeOid;
				if (!keyMap.containsKey(key)) {

					SP eftBalSP = new SP();
					eftBalSP.put("CSD_ACC_ID_OID", sdrAccIdOid);
					eftBalSP.put("MBR_ID_OID", rcvMbrIdOid);
					eftBalSP.put("ISIN_MIC_OID", isinMicOid);
					eftBalSP.put("ADD_DEF_CODE_OID", addDefCodeOid);

					if (hasGrossDividend) {
						eftBalSP.put("GROSS_BALANCE", balance);
						eftBalSP.put("NET_BALANCE", "0");
					}
					else {
						eftBalSP.put("GROSS_BALANCE", "0");
						eftBalSP.put("NET_BALANCE", balance);
					}

					keyMap.put(key, eftBalSP);
				}
				else {
					SP eftBalSP = (SP) keyMap.get(key);

					BigDecimal grossBalance = eftBalSP.get("GROSS_BALANCE").toBigDecimal();
					BigDecimal netBalance = eftBalSP.get("NET_BALANCE").toBigDecimal();

					if (hasGrossDividend)
						eftBalSP.put("GROSS_BALANCE", grossBalance.add(balance));
					else
						eftBalSP.put("NET_BALANCE", netBalance.add(balance));

					keyMap.put(key, eftBalSP);
				}
			}

			Collection list = keyMap.values();
			Iterator it = list.iterator();

			MkkLogger.log(MkkLevel.INFO, "ETF_BALANCES tablosuna yazma işlemi başladı. Toplam: " + list.size() + " kayıt atılacak");

			while (it.hasNext()) {
				orderSum++;
				SP eftBalSP = (SP) it.next();

				EtfBalance etfBalance = new EtfBalance();

				etfBalance.setBalanceDate(balanceDate);
				etfBalance.setMbrIdOid(eftBalSP.getAsString("MBR_ID_OID"));
				etfBalance.setIsinMicOid(eftBalSP.getAsString("ISIN_MIC_OID"));
				etfBalance.setAddDefCodeOid(eftBalSP.getAsString("ADD_DEF_CODE_OID"));
				etfBalance.setGrossBalance(eftBalSP.get("GROSS_BALANCE").toBigDecimal());
				etfBalance.setNetBalance(eftBalSP.get("NET_BALANCE").toBigDecimal());
				etfBalance.setRecordStatus(KSPConstants.STATUS_ACTIVE);

				session.save(etfBalance);
			}
			session.flush();

			ETFUtil.createBF16NotifByFTP(balanceDate);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return outSp;
	}
}