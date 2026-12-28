/*
 * Created on 16.Ocak.2008
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.etf;

import java.math.BigDecimal;
import java.util.Date;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.etf.internal.ETFConstants;
import tr.com.mkk.ksp.etf.internal.ETFUtil;
import tr.com.mkk.ksp.exchangetradefund.orm.EtfDividentBalance;

/**
 * @author cparlak
 */
@Component(name = MksComponent.ExchangeTradeFund)
public class BF17 implements ErrorConstants, ETFConstants, KSPConstants {

	/**
	 * SERVICE_BF_PROCESS_DIVIDENT_BALANCES_BATCH
	 * 
	 * Her bir üyenin Borsa Yatırım Fonu bakiyelerini tarih,üye,isin,ek
	 * tanım,brüt bakiye, net bakiye bazında hesaplar
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	static final String BRUT = "B";
	static final String NET = "N";

	@MksService(serviceName = MksServiceEnum.BF_PROCESS_ETF_DIVIDENT_BALANCES_BATCH)
	public SP processDividentBalancesBatch(SP spIn) throws KSPException {

		SP outSp = new SP();
		Session session = null;
		EtfDividentBalance divBal = null;
		try {
			Date today = MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString());
			String RHNAoid = ETFUtil.call_ACCOUNT_GET_SUBACCOUNT_FROM_CODE(REHIN_ALINAN_KIYMETLER);
			String previousAccIdOid = "";
			session = HibernateUtil.getSession();

			SP balanceSP = new SP();
			balanceSP.put("MBR_ID", KSPConstants.TAKASBANK_CODE);
			balanceSP.put("SEC_CLASS_CODE", "F22");
			balanceSP.put("GET_ALL_BALANCES", "");
			balanceSP.put("WITH_MBR_ID_SEC_CLASS_CODE", "");
			balanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			balanceSP = ServiceExecuter.execute(balanceSP);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, balanceSP.getSize("BALANCE"));

			for (int p = 0; p < balanceSP.getSize("BALANCE"); p++) {
				String subAccCode = session.get(SubAccount.class, balanceSP.getAsString("BALANCE", p, "SUBACCOUNT_OID"))
						.getSubAccCode();
				String accNo = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
						.put("MEMBER_ID_OID", balanceSP.getAsString("BALANCE", p, "MEMBER_ID_OID"))
						.put("ACC_OID", balanceSP.getAsString("BALANCE", p, "ACCOUNT_OID"))).getAsString("ACC_NO");
				// Althesap RHNA yada GKRL değilse
				if (!subAccCode.equals(KSPConstants.REHIN_ALINAN_KIYMETLER)) {
					if (!previousAccIdOid.equals(balanceSP.get("BALANCE", p, "ACCOUNT_OID").toString())) {
						divBal = new EtfDividentBalance();
						divBal.setMbrId(KSPConstants.TAKASBANK_CODE);
						divBal.setMbrAccNo(accNo);
						divBal.setOpDate(today);
						if (ETFUtil.call_RIGHTUSING_IS_GROSSDIVIDEND_EXISTS(balanceSP.get("BALANCE", p, "ACCOUNT_OID").toString()))
							divBal.setOpType(BRUT);
						else
							divBal.setOpType(NET);

						divBal.setRecordStatus(KSPConstants.AKTIF);
						session.save(divBal);
						previousAccIdOid = balanceSP.get("BALANCE", p, "ACCOUNT_OID").toString();
					}

				}
				else if (subAccCode.equals(KSPConstants.REHIN_ALINAN_KIYMETLER)) {
					SP plDetailSP = new SP();
					plDetailSP.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST);
					plDetailSP.put("ACCOUNT_OID", balanceSP.get("BALANCE", p, "ACCOUNT_OID").toString());
					plDetailSP.put("TYPE", "");
					plDetailSP = ServiceExecuter.execute(plDetailSP);
					for (int k = 0; k < plDetailSP.getSize("TABLE"); k++) {
						if (plDetailSP.getAsString("TABLE", k, "RCV_SUBACCOUNT").equals(RHNAoid)
								&& plDetailSP.getAsString("TABLE", k, "ISIN_MIC").equals(balanceSP.getAsString("BALANCE", p, "ISIN_MIC_OID"))
								&& plDetailSP.get("TABLE", k, "PL_BALANCE").toBigDecimal().compareTo(new BigDecimal(0)) > 0) {
							divBal = new EtfDividentBalance();
							if (ETFUtil.call_RIGHTUSING_IS_GROSSDIVIDEND_EXISTS(plDetailSP.get("TABLE", k, "SENDER_ACCOUNT").toString()))
								divBal.setOpType(BRUT);
							else
								divBal.setOpType(NET);
							divBal.setMbrId(KSPConstants.TAKASBANK_CODE);
							divBal.setMbrAccNo(accNo);
							divBal.setSenderMbrId(ETFUtil.call_ACCOUNT_GET_MEMBER_BY_OID(plDetailSP.get("TABLE", k, "SENDER_MEMBER").toString())
									.getAsString("MBR_ID"));
							divBal.setSenderAccNo(
									ETFUtil.call_ACCOUNT_GET_ACCOUNT(plDetailSP.get("TABLE", k, "SENDER_ACCOUNT").toString()).getAsString("ACC_NO"));
							divBal.setOpDate(today);
							session.save(divBal);
						}
					}

				}
				session.flush();
			}
			ETFUtil.createBF17NotifByFTP(today);
			ETFUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ETFUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spIn, "1", new KSPException(e).getCode(), new KSPException(e).getMessage(), true);
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}
}