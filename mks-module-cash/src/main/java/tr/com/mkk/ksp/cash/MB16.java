/*
 * Created on 07.Mar.2005
 *
 */
package tr.com.mkk.ksp.cash;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.cash.internal.CashConstants;
import tr.com.mkk.ksp.cash.internal.CashUtil;
import tr.com.mkk.ksp.cash.orm.CorrBankAccTrans;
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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
/**
 * @author osenkal, hpekgoz
 *
 */
@Component(name = MksComponent.Cash)
public class MB16 {

	/**
	 * <b>Servis adi: </b>CASH_CALC_ALLOTMENT_RIGHT_SUM <br>
	 * <b>Amac: </b>MB16 Bedelli Paralarını Ödeme <br>
	 * <b>Spect: </b>MB16 (http://confluence.mkk.com.tr/x/QAN0)
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CASH_CALC_ALLOTMENT_RIGHT_SUM)
	public SP calcAllotmentRightSum(SP spIn) throws KSPException {
		if (!isSettlementDate(new MKKDateTime(true).toDateString()))
			throw new KSPException(ErrorConstants.T097_errorCode, "");

		try {
			/** FOR_CURRENT_DATE=false için MB20 olur */
			boolean forCurrentDate = true;
			if (spIn.existsKey("FOR_CURRENT_DATE")) {
				forCurrentDate = spIn.get("FOR_CURRENT_DATE").toBoolean();
			}

			List<Object[]> mbList = CashUtil.getCorrBankAccTrans(forCurrentDate);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, mbList.size());

			spIn.put("VALOR_DATE", new MKKDateTime(true).toDateString());

			Object[] row;
			for (int i = 0; i < mbList.size(); i++) {
				row = mbList.get(i);
				spIn.put("RU_OID", (String) row[0]);
				spIn.put("CURR_CODE_OID", (String) row[1]);
				spIn.put("ORDER_INDEX", i + 1);

				try {
					spIn.setServiceName(MksServiceEnum.CASH_MB16_SEND_EFT);
					ServiceExecuter.executeInNewTx(spIn);
				}
				catch (KSPException ex) {
					MkkLogger.log(MkkLevel.WARN, null, ex);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>CASH_MB16_SEND_EFT <br>
	 * <b>Amac: </b>MB16 ve MB20 batch'ine ait kayıtları işler <br>
	 * <b>Spec: </b>MB16 (http://confluence.mkk.com.tr/x/QAN0) <br>
	 * <b>Input: </b>RU_OID, CURR_CODE_OID,ORDER_INDEX, FOR_CURRENT_DATE(Optional) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>A brand-new blank SP() Object
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.CASH_MB16_SEND_EFT)
	public SP sendEFT(SP spIn) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			boolean forCurrentDate = true;
			if (spIn.existsKey("FOR_CURRENT_DATE")) {
				forCurrentDate = spIn.get("FOR_CURRENT_DATE").toBoolean();
			}

			String newPaymentRefNo = CashUtil.getNewID(CashConstants.CORRBANK_ACC_TRANS_PAYMENT_REF);

			String sqlStr = "";
			if (forCurrentDate) {
				sqlStr = "select cbat from CorrBankAccTrans cbat"
						+ " where cbat.ruOid = :ruOid"
						+ " and cbat.currCodeOid = :currCodeOid"
						+ " and cbat.paymentRefNo is null"
						+ " and cbat.transType=:transType"
						+ " and cbat.opStat=:opStat"
						+ " and (((TRUNC(cbat.processDate) < trunc(:mkkdate) or (trunc(cbat.processDate) = trunc(:mkkdate) and cbat.processTime <= :now)) and cbat.amount > 0)"
						+ " or cbat.amount <0)";
			}
			else {
				sqlStr = "select cbat from CorrBankAccTrans cbat, RuInfoWithPrice ru "
						+ " where cbat.ruOid = :ruOid "
						+ " and ru.ruRefOid = cbat.ruOid "
						+ " and cbat.currCodeOid = :currCodeOid "
						+ " and cbat.paymentRefNo is null "
						+ " and cbat.transType=:transType "
						+ " and cbat.opStat=:opStat "
						+ " and ( trunc(ru.ruLastDate) between trunc( :guncelEksi1) and trunc(:mkkdateEksi1) ) ";
			}

			Query<CorrBankAccTrans> query = session.createQuery(sqlStr);

			if (forCurrentDate)
				query.setParameter("mkkdate", new MKKDateTime(true).getTime());
			else
				query.setParameter("mkkdateEksi1", MKKDateTimeUtil.addDays(-1).getTime());

			query.setParameter("ruOid", spIn.getAsString("RU_OID"));
			query.setParameter("currCodeOid", spIn.getAsString("CURR_CODE_OID"));
			query.setParameter("opStat", KSPConstants.ORDER_STATUE_ENTER);
			query.setParameter("transType", CashConstants.BEDELLI);

			if (forCurrentDate)
				query.setParameter("now", CacheUtil.getGeneralParamByKeyCode("MB16_EFT_LAST_TIME").getKeyValue());
			else
				query.setParameter("guncelEksi1", CashUtil.getIslemTarihiEksi1());

			List<CorrBankAccTrans> transList = query.list();

			BigDecimal totalAmount = new BigDecimal("0");
			String corrBankBrachCode = "";
			String accountNo = "";
			String instTitle = "";
			String ruOid = "";
			String currCodeOid = "";
			String explanation = "";
			for (int l = 0; l < transList.size(); l++) {
				CorrBankAccTrans cbat = transList.get(l);
				if (l == 0) {
					corrBankBrachCode = CashUtil.getBranchInfo(cbat.getCorrBankAccount().getBankBranchCodeOid()).getAsString("BANK_BRANCH_CODE");
					accountNo = cbat.getCorrBankAccount().getAccountNo();
					SP spMember = CashUtil.call_ACCOUNT_GET_MEMBER("", cbat.getIssuerMbrIdOid());
					instTitle = CashUtil.convertTurkishToEnglish(spMember.getAsString("MBR_TITLE"));
					ruOid = cbat.getRuOid();
					currCodeOid = cbat.getCurrCodeOid();
					explanation = cbat.getTransDesc().substring(0, 34);
				}
				cbat.setPaymentRefNo(newPaymentRefNo);
				session.save(cbat);

				totalAmount = totalAmount.add(cbat.getAmount());
			}

			if (totalAmount.compareTo(new BigDecimal("0")) < 0
					|| totalAmount.compareTo(new BigDecimal("0")) == 0)
				throw new KSPException(ErrorConstants.MB019_errorCode, "EFT tutarı 0’dan büyük olmalıdır.");

			spIn.put("MKK_PAYMENT_REFNO", newPaymentRefNo);
			spIn.put("ACCOUNT_BRANCH_CODE", corrBankBrachCode);
			spIn.put("ACCOUNT_NO", accountNo);
			if (instTitle.length() > 140)
				spIn.put("INST_TITLE", instTitle.substring(0, 140));
			else
				spIn.put("INST_TITLE", instTitle);
			spIn.putAll(CashUtil.getRUInfoWp(ruOid));
			spIn.put("CURR_CODE", CashUtil.getCurrCodeFromOid(currCodeOid));
			spIn.put("AMOUNT", totalAmount);
			spIn.put("EXPLANATION", explanation);
			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
			session.flush();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return new SP();
	}

	private static boolean isSettlementDate(String exchangeDate) throws KSPException {
		String settlementDate = SettlementCalendarUtil.getSettlementDate(exchangeDate, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI);
		if (StringUtils.isEmpty(settlementDate))
			return false;

		return settlementDate.equals(exchangeDate);
	}
}