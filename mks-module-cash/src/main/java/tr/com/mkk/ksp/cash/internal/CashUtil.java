/*
 * Created on Jun 16, 2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.cash.internal;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.cash.orm.CorrBankAccTrans;
import tr.com.mkk.ksp.cash.orm.CorrBankAccTransUpdate;
import tr.com.mkk.ksp.cash.orm.CorrBankAccount;
import tr.com.mkk.ksp.cash.orm.CorrBankBalance;
import tr.com.mkk.ksp.cash.orm.CorrbankCashEntry;
import tr.com.mkk.ksp.cash.orm.UnusedCashOutput;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author osenkal
 * @author hpekgoz
 *
 */
@Component(name = MksComponent.Cash)
public class CashUtil {

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void getDVPCashList_validate(SP spIn) throws KSPException {

	}

	/**
	 * <b>Servis adi: </b>CASH_GET_DVP_CASH_LIST <br>
	 * <b>Amac: </b>CORRBANK_CASH_ENTRIES(MUHABİR BANKA NAKİT HAREKETLERİ) tablosunda Şartlı Virman sözleşmesinin valör tarihindeki (I/O) adetlerini döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>VALOR_DATE,DVP_CONTRACT_OID,OP_STAT <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TABLE(AMOUNT,OID)
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CASH_GET_DVP_CASH_LIST, validatorMethod = "getDVPCashList_validate")
	public SP getDVPCashList(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String valorDate = spIn.getAsString("VALOR_DATE");
			String dvpContractOid = spIn.getAsString("DVP_CONTRACT_OID");
			String opStat = spIn.getAsString("OP_STAT");

			Query<?> query = session.createQuery(
					"select cce from CorrbankCashEntry as cce where cce.valorDate=to_date(:valorDate,'YYYYMMDD') and cce.dvpContractNoOid=:dvpContractNoOid and cce.opType=:opStat");
			query.setParameter("valorDate", valorDate);
			query.setParameter("dvpContractNoOid", dvpContractOid);
			query.setParameter("opStat", opStat);
			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				CorrbankCashEntry cse = (CorrbankCashEntry) list.get(i);
				spOut.put("TABLE", i, "OID", cse.getObjid());
				spOut.put("TABLE", i, "AMOUNT", cse.getAmount().toString());
				HibernateUtil.evict(cse);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void getCorrBankAccBalance_validate(SP spIn) throws KSPException {

	}

	/**
	 * <b>Servis adi: </b>CASH_GET_CORRBANK_ACC_BALANCE <br>
	 * <b>Amac: </b>Üyenin girilen Muhabir Banka Hesabındaki bakiyesini döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>BANK_BRANCH_CODE_OID,ACCOUNT_NO,CURR_CODE_OID,MBR_ID_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>BALANCE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CASH_GET_CORRBANK_ACC_BALANCE, validatorMethod = "getCorrBankAccBalance_validate")
	public SP getCorrBankAccBalance(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();

			String bankBranchCodeOid = spIn.getAsString("BANK_BRANCH_CODE_OID");
			String accountNo = spIn.getAsString("ACCOUNT_NO");
			String currCodeOid = spIn.getAsString("CURR_CODE_OID");
			String mbrIdOid = spIn.existsKey("MBR_ID_OID") ? spIn.get("MBR_ID_OID").toString() : "";

			Query<?> query = session.createQuery("select cbb from CorrBankBalance as cbb "
					+ " where cbb.corrBankAccount.bankBranchCodeOid=:bankBranchCodeOid "
					+ "   and cbb.corrBankAccount.accountNo=:accountNo "
					+ "   and cbb.currCodeOid=:currCodeOid "
					+ "	 and cbb.mbrIdOid like :mbrIdOid"
					+ "   and cbb.balance>0");

			query.setParameter("bankBranchCodeOid", bankBranchCodeOid);
			query.setParameter("accountNo", accountNo);
			query.setParameter("currCodeOid", currCodeOid);
			query.setParameter("mbrIdOid", mbrIdOid + "%");

			List list = query.list();

			if (list.size() > 0) {
				CorrBankBalance cbb = (CorrBankBalance) list.get(0);
				spOut.put("BALANCE", cbb.getBalance());
				HibernateUtil.evict(cbb);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void getCorrBankAccTransDate_validate(SP spIn) throws KSPException {

	}

	/**
	 * <b>Servis adi: </b>CASH_GET_CORRBANK_BRANCH <br>
	 * <b>Amac: </b>Hak kullanımları modülüne Muhabir Banka'nın şubesini döndürür. Birden fazla muhabir banka olmayacağı düşünülerek ilk hesabın şubesi döndürülüyor. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>CORR_BANK_BRANCH_OID
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.CASH_GET_CORRBANK_BRANCH, validatorMethod = "getCorrBankBranch_validate")
	public SP getCorrBankBranch(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBuf = new StringBuilder();
			strBuf.append("select cba from CorrBankAccount as cba where cba.status=:status ");

			if (spIn.existsAndNotBlank("CURR_CODE_OID"))
				strBuf.append("and cba.currCodeOid=:currCodeOid ");

			Query<?> query = session.createQuery(strBuf.toString());

			query.setMaxResults(1);

			query.setParameter("status", KSPConstants.AKTIF);
			if (spIn.existsAndNotBlank("CURR_CODE_OID"))
				query.setParameter("currCodeOid", spIn.getAsString("CURR_CODE_OID"));

			List list = query.list();

			if (list.size() > 0) {
				CorrBankAccount cba = (CorrBankAccount) list.get(0);
				spOut.put("CORR_BANK_BRANCH_OID", cba.getBankBranchCodeOid());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void getCorrBankAccount_validate(SP spIn) throws KSPException {

	}

	/**
	 * <b>Servis adi: </b>CASH_GET_CORRBANK_ACCOUNT <br>
	 * <b>Amac: </b>Hak kullanımları modülüne Muhabir Banka hesabını döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>CORRBANK_ACC_TYPE_CODE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.CASH_GET_CORRBANK_ACCOUNT, validatorMethod = "getCorrBankAccount_validate")
	public SP getCorrBankAccount(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();

			String bankBranchOid = spIn.getAsString("CORRBANK_BRANCH_OID");
			String accTypeCode = spIn.getAsString("CORRBANK_ACC_TYPE_CODE");

			StringBuilder strBuf = new StringBuilder();
			strBuf.append("select cba from CorrBankAccount as cba "
					+ "where cba.status=:status "
					+ "and cba.bankBranchCodeOid=:bankBranchCodeOid "
					+ "and cba.corrBankAccType.corrBankAccTypeCode=:corrBankAccTypeCode ");

			if (spIn.existsAndNotBlank("CURR_CODE_OID"))
				strBuf.append("and cba.currCodeOid=:currCodeOid ");

			Query<?> query = session.createQuery(strBuf.toString());

			query.setParameter("bankBranchCodeOid", bankBranchOid);
			query.setParameter("corrBankAccTypeCode", accTypeCode);
			query.setParameter("status", KSPConstants.AKTIF);
			if (spIn.existsAndNotBlank("CURR_CODE_OID"))
				query.setParameter("currCodeOid", spIn.getAsString("CURR_CODE_OID"));

			List list = query.list();

			if (list.size() > 0) {
				CorrBankAccount cba = (CorrBankAccount) list.get(0);
				spOut.put("CORR_BANK_ACCOUNT_NO", cba.getAccountNo());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void getCorrBankBranch_validate(SP spIn) throws KSPException {

	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void returnCorrBankBalanceListByCurrCodeOid_validate(SP spIn) throws KSPException {

	}

	/**
	 * <b>Servis adi: </b>CASH_RETURN_CBB_BY_CURRCODE <br>
	 * <b>Amac: </b>Döviz kodu oid'sine göre CorrBank hesap listesini döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CURR_CODE <br>
	 * <b>Output:</b>CURR_CODE_OID
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CASH_RETURN_CBB_BY_CURRCODE, validatorMethod = "returnCorrBankBalanceListByCurrCodeOid_validate")
	public SP returnCorrBankBalanceListByCurrCodeOid(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;
		try {

			String sqlStr = "select cab " +
					"from CorrBankBalance as cab, Currency curr " +
					"where cab.currCodeOid=curr.objid " +
					"and curr.currencyCode=:currCode";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("currCode", spIn.getAsString("CURR_CODE"));

			Iterator it = query.iterate();
			int row = 0;
			while (it.hasNext()) {
				CorrBankBalance cab = (CorrBankBalance) it.next();
				spOut.put("CORE_DATA", row, "CURR_CODE_OID", cab.getCurrCodeOid());
				row++;
			}
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void returnCorrBankAccTransListByCurrCodeOid_validate(SP spIn) throws KSPException {

	}

	/**
	 * <b>Servis adi: </b>CASH_RETURN_CBAT_BY_CURRCODE <br>
	 * <b>Amac: </b>Döviz kodu oid'ne göre CorrBankAccountTransaction listesini döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CURR_CODE <br>
	 * <b>Output:</b>CURR_CODE_OID
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CASH_RETURN_CBAT_BY_CURRCODE, validatorMethod = "returnCorrBankAccTransListByCurrCodeOid_validate")
	public SP returnCorrBankAccTransListByCurrCodeOid(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;
		try {

			String sqlStr = "select cat " +
					"from CorrBankAccTrans as cat, Currency curr " +
					"where cat.currCodeOid=curr.objid " +
					"and curr.currencyCode=:currCode";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("currCode", spIn.getAsString("CURR_CODE"));

			Iterator it = query.iterate();
			int row = 0;
			while (it.hasNext()) {
				CorrBankAccTrans cat = (CorrBankAccTrans) it.next();
				spOut.put("CORE_DATA", row, "CURR_CODE_OID", cat.getCurrCodeOid());
				row++;
			}
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void returnCorrbankCashEntryListByCurrCodeOid_validate(SP spIn) throws KSPException {

	}

	/**
	 * <b>Servis adi: </b>CASH_RETURN_CBCE_BY_CURRCODE <br>
	 * <b>Amac: </b>Döviz kodu oid'ne göre CorrBankCashEntry listesini döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CURR_CODE <br>
	 * <b>Output:</b>CURR_CODE_OID
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CASH_RETURN_CBCE_BY_CURRCODE, validatorMethod = "returnCorrbankCashEntryListByCurrCodeOid_validate")
	public SP returnCorrbankCashEntryListByCurrCodeOid(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;
		try {

			String sqlStr = "select cce " +
					"from CorrbankCashEntry as cce, Currency curr " +
					"where cce.currCodeOid=curr.objid " +
					"and curr.currencyCode=:currCode";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("currCode", spIn.getAsString("CURR_CODE"));

			Iterator it = query.iterate();
			int row = 0;
			while (it.hasNext()) {
				CorrbankCashEntry cce = (CorrbankCashEntry) it.next();
				spOut.put("CORE_DATA", row, "CURR_CODE_OID", cce.getCurrCodeOid());
				row++;
			}
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void returnUnusedCashOutputListByCurrCodeOid_validate(SP spIn) throws KSPException {

	}

	/**
	 * <b>Servis adi: </b>CASH_RETURN_UCO_BY_CURRCODE <br>
	 * <b>Amac: </b>Döviz kodu oid'ne göre UnusedCashOutput listesini döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CURR_CODE <br>
	 * <b>Output:</b>CURR_CODE_OID
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CASH_RETURN_UCO_BY_CURRCODE, validatorMethod = "returnUnusedCashOutputListByCurrCodeOid_validate")
	public SP returnUnusedCashOutputListByCurrCodeOid(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;
		try {

			String sqlStr = "select uco " +
					"from UnusedCashOutput as uco, Currency curr " +
					"where uco.currCodeOid=curr.objid " +
					"and curr.currencyCode=:currCode";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("currCode", spIn.getAsString("CURR_CODE"));

			Iterator it = query.iterate();
			int row = 0;
			while (it.hasNext()) {
				UnusedCashOutput uco = (UnusedCashOutput) it.next();
				spOut.put("CORE_DATA", row, "CURR_CODE_OID", uco.getCurrCodeOid());
				row++;
			}
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>CASH_GET_TRANSACTIONS_WITHOUT_PAYMENT_REFNO <br>
	 * <b>Amac: </b>Ödeme referans numarası olmaksızın CorrBankAccTransactions listesini döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>RU_INFO_OID(ops) <br>
	 * <b>Output:</b>CORRBANK_ACC_TRANS_AMOUNT
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CASH_GET_TRANSACTIONS_WITHOUT_PAYMENT_REFNO, validatorMethod = "getCorrbankAccTransactions_validate")
	public SP getCorrbankAccTransactionsWithoutPaymentRefno(SP spIn) throws KSPException {

		String ruInfoOid = null;
		if (spIn.existsKey("RU_INFO_OID")) {
			ruInfoOid = spIn.getAsString("RU_INFO_OID");
		}

		String catQuery = "select sum(cat.amount) from CorrBankAccTrans cat " +
				" where cat.opType= '" + KSPConstants.OUTPUT + "' " +
				" and cat.transType='" + CashConstants.BEDELLI + "' " +
				" and cat.paymentRefNo is null " +
				" and cat.opStat = '" + KSPConstants.ORDER_STATUE_ENTER + "'";

		if (null != ruInfoOid) {
			catQuery += " and cat.ruOid = '" + ruInfoOid + "'";
		}

		SP spOut = new SP();
		spOut.put("CORRBANK_ACC_TRANS_AMOUNT", 0);
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(catQuery);

			List list = query.list();
			if (list.size() > 0) {
				String balance = list.get(0) == null ? "0" : list.get(0).toString();
				spOut.put("CORRBANK_ACC_TRANS_AMOUNT", balance);
			}

			return spOut;
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}

		return spOut;
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void getCorrbankAccTransactions_validate(SP spIn) throws KSPException {

	}

	public static String getIsinOid(String isinCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);// "SECURITIES_GET_ISIN");
		spIn.put("ISIN", isinCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ISIN_OID"))
			return spOut.getAsString("ISIN_OID");
		return null;
	}

	/**
	 * <b>Servis adi: </b>GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE <br>
	 * <b>Amac: </b>İTFA/KUPON ÖDEME GİRİŞ, <br>
	 * <b>Spect: </b>MB10 MUHABİR BANKA NAKİT HAREKETLERİ <br>
	 * <b>Input: </b>ACC_CLASS,EXCHANGE_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>ACCOUNT_NO
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE)
	public SP getCorrbankAccountNoByAccClassAndExchangeCode(SP spIn) throws KSPException {

		if (false == spIn.existsKey("ACC_CLASS")) {
			throw new IllegalArgumentException("ACC_CLASS required");
		}

		if (false == spIn.existsKey("EXCHANGE_CODE")) {
			throw new IllegalArgumentException("EXCHANGE_CODE required");
		}

		SP spOut = new SP();
		spOut.put("ACCOUNT_NO", "");

		String currCodeOid = spIn.getAsString("EXCHANGE_CODE");
		String accClass = spIn.getAsString("ACC_CLASS");

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select cba from CorrBankAccount as cba "
					+ " where "
					+ "  cba.corrBankAccType.corrBankAccTypeCode=:corrBankAccTypeCode"
					+ "  and cba.currCodeOid=:currCodeOid");

			query.setParameter("currCodeOid", currCodeOid);
			query.setParameter("corrBankAccTypeCode", accClass);

			List list = query.list();

			if (list.size() > 0) {
				CorrBankAccount cba = (CorrBankAccount) list.get(0);
				spOut.put("ACCOUNT_NO", cba.getAccountNo());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spOut;

	}

	public static SP getCorrbankAccountTypeByAccountNo(SP spIn) throws KSPException {

		if (false == spIn.existsKey("ACCOUNT_NO")) {
			throw new IllegalArgumentException("ACCOUNT_NO required");
		}

		SP spOut = new SP();
		spOut.put("ACCOUNT_TYPE", "");

		String accountNo = spIn.getAsString("ACCOUNT_NO");
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select cba from CorrBankAccount as cba "
					+ " where "
					+ "  cba.accountNo=:accountNo");

			query.setParameter("accountNo", accountNo);

			List list = query.list();

			if (list.size() > 0) {
				CorrBankAccount cba = (CorrBankAccount) list.get(0);
				spOut.put("ACCOUNT_TYPE", cba.getCorrBankAccType().getCorrBankAccTypeCode());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spOut;

	}

	public static boolean existCorrbankDividendTransEntries(String corrbankAccTransOid, String opStat, String processType, String apFlag)
			throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session
					.createQuery("select cbdte from CorrBankDividendTransEntries cbdte where cbdte.corrbankAccTransOid =:corrbankAccTransOid and "
							+ "cbdte.opStat =:opStat and cbdte.processType =:processType and cbdte.apFlag =:apFlag ");
			query.setParameter("corrbankAccTransOid", corrbankAccTransOid);
			query.setParameter("opStat", opStat);
			query.setParameter("processType", processType);
			query.setParameter("apFlag", apFlag);
			List list = query.list();

			if (list.size() > 0)
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return false;

	}

	/**
	 * İşlev bazında kullanıcı yetki kontrolünü yapar.
	 * 
	 * @param userCode kullanıcı tipi
	 * @param mbrId üye kodu
	 * @param msgType mesaj tipi
	 * @param msgPurpose mesaj işlevi
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(String userCode, String mbrId, String msgType, String msgPurpose) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put("USER_CODE", userCode);
		spIn.put("MBR_ID", mbrId);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_PURPOSE", msgPurpose);
		return ServiceExecuter.execute(spIn);
	}

	public static void validateIban(String iban) throws KSPException {
		SP ibanSP = new SP();
		ibanSP.setServiceName(MksServiceEnum.COMMONS_VALIDATE_IBAN);
		ibanSP.put("IBAN", iban);
		ServiceExecuter.execute(ibanSP);
	}

	/**
	 * ACCESS_CONTROL_PROCESS_MESSAGE servisini çağırır
	 * 
	 * @param spIn
	 * @param purpose
	 * @param senderReference
	 * @param sender
	 * @param senderMember
	 * @param messageType
	 * @return
	 * @throws KSPException
	 */
	public static SP accessControlProcessMessage(SP spIn, String messageType, String purpose, String sender, String senderMember,
			String senderReference) throws KSPException {
		SP message = new SP();
		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
		message.put("RECEIVER", "MKK");
		message.put("SENDER", sender);
		message.put("SENDER_MEMBER", senderMember);

		// check the SmartCard ....
		if (spIn.existsKey("CORE_RC")) {
			// SmartCard present
			message.put("XML", spIn.get("CORE_RC").toString());
			message.put("SIGN", spIn.get("CORE_SIGN").toString());
			spIn.remove("CORE_RC");
			spIn.remove("CORE_SIGN");
		}
		else {
			// No Smartcard
			message.put("XML", "No SmartCard is present");
			message.put("SIGN", "");
		}

		message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
		message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
		message.put("SENDER_REFERENCE", senderReference);
		message.put("PURPOSE", purpose);
		message.put("VERSION", KSPConstants.VERSION);
		message.put("TYPE", messageType);

		SP spout = ServiceExecuter.execute(message);
		message.putAll(spout);
		message.remove("XML");
		message.remove("SIGN");

		return message;
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_DEFINED_MSG_FUNC sercisini çağırır.
	 * 
	 * @param msgFuncCode
	 * @return
	 * @throws KSPException
	 */
	public static String getDefinedMsgFuncOid(String msgTypeCode, String msgFuncCode) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_FUNC_CODE", msgFuncCode);
		if (msgTypeCode != null && !msgTypeCode.equals(""))
			spIn.put("MSG_TYPE_CODE", msgTypeCode);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MSG_FUNC_OID"))
			return spOut.getAsString("MSG_FUNC_OID");
		return null;
	}

	/**
	 * Bildirim sistemine kayıt atan servisi çağırır.
	 * 
	 * @param errorCode
	 * @param spIn
	 * @throws KSPException
	 */
	public static void makeNotificationNewTx(String errorCode, SP spIn) throws KSPException {
		spIn.put("ERROR_CODE", errorCode);
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		ServiceExecuter.executeInNewTx(spIn);
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_DEFINED_MSG_FUNC servisini çağırır.
	 * 
	 * @param msgFuncOid
	 * @return
	 * @throws KSPException
	 */
	private static final String getDefinedMsgFuncCode(String msgFuncOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_FUNC_OID", msgFuncOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsAndNotBlank("MSG_FUNC_CODE"))
			return spOut.getAsString("MSG_FUNC_CODE");
		return null;
	}

	/**
	 * Bildirim sistemine kayıt atan servisi çağırır.
	 * 
	 * @param errorCode
	 * @param spIn
	 * @throws KSPException
	 */
	public static void makeNotification(String errorCode, SP spIn) throws KSPException {

		String notes = "";
		try {
			String purpose = "";
			if (spIn.existsKey("PURPOSE")) {
				purpose = spIn.getAsString("PURPOSE");
			}
			else if (spIn.existsKey("MSG_FUNCTION_OID")) {
				purpose = getDefinedMsgFuncCode(spIn.getAsString("MSG_FUNCTION_OID"));
			}

			notes = KSPConstants.CASH + " " + purpose;
			//

			if (spIn.existsKey("CUSTOM_COMMENT")) {
				notes = spIn.getAsString("CUSTOM_COMMENT");
			}

			if (notes.length() > 50) {
				notes = notes.substring(0, 48) + "..";
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "makeNotification >> error but ignored: " + e.getMessage());
		}

		try {
			String orderIndex = "1";
			if (spIn.existsKey("ORDER_INDEX")) {
				orderIndex = spIn.getAsString("ORDER_INDEX");
			}
			if (orderIndex == null || orderIndex.equals("") || orderIndex.equals("0") || Long.parseLong(orderIndex) <= 0)
				orderIndex = "1";

			spIn.put("ORDER_INDEX", orderIndex);
			spIn.put("NOTES", notes);
			spIn.put("ERROR_CODE", errorCode);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Sequence ismine göre yeni ID üretir
	 * 
	 * @param sequenceName
	 * @return
	 * @throws Exception
	 */
	public static String getNewID(String sequenceName) throws Exception {
		try {
			// Take new ID
			String newID = HibernateUtil.sequenceGenerator(sequenceName);
			return newID;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static SP call_ACCOUNT_GET_MEMBER(String mbrId, String mbrOid) throws KSPException {
		SP outSp = null;

		SP temp = new SP();
		temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		if (StringUtils.isNotEmpty(mbrId))
			temp.put("MEMBER_ID", mbrId);
		if (StringUtils.isNotEmpty(mbrOid))
			temp.put("OID", mbrOid);
		outSp = ServiceExecuter.execute(temp);

		return outSp;
	}




	/**
	 * SV_REALIZE_DVP servisini çağırır
	 * 
	 * @param valorDate
	 * @param dvpContractNo
	 * @param mbrRefNo
	 * @throws KSPException
	 */
	public static void realizeDVP(String valorDate, BigDecimal dvpContractNo, String mbrRefNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SV_REALIZE_DVP);
		spIn.put("VALOR_DATE", valorDate);
		spIn.put("DVP_CONTRACT_NO", dvpContractNo);
		spIn.put("MBR_REF_NO", mbrRefNo);
		ServiceExecuter.execute(spIn);

	}

	/**
	 * SV_GET_DVP_CONTRACT_BY_CONTRACT_NO servisini çağırır
	 * 
	 * @param contractNo
	 * @return
	 * @throws KSPException
	 */
	public static SP getDVPContractByContractNo(BigDecimal contractNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SV_GET_DVP_CONTRACT_BY_CONTRACT_NO);
		spIn.put("DVP_CONTRACT_NO", contractNo);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * COMMON_GET_CURRENCY servisini çağırır
	 * 
	 * @param code
	 * @return
	 * @throws KSPException
	 */
	public static String getCurrOidFromCode(String code) throws KSPException {
		Currency currency = new CurrencyModel().findByCurrencyCode(code);
		if (currency != null)
			return currency.getObjid();

		return null;
	}

	/**
	 * COMMON_GET_CURRENCY servisini çağırır
	 * 
	 * @param code
	 * @return
	 * @throws KSPException
	 */
	public static String getCurrCodeFromOid(String currencyOid) throws KSPException {
		Currency currency = (Currency) CacheHelper.getCacheByOid(currencyOid, Currency.class);
		if (currency != null)
			return currency.getCurrencyCode();
		return null;
	}

	/**
	 * 
	 * SECURITIES_GET_ISIN servisini çağırır.
	 * 
	 * @param isinOid
	 * @return
	 * @throws KSPException
	 */
	public static String getIsinCode(String isinOid) throws KSPException {
		SP tmpSP = new SP();
		String isinCode = "";
		try {
			tmpSP.put("ISIN_OID", isinOid);
			tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);

			SP spOut = ServiceExecuter.execute(tmpSP);

			if (spOut.existsAndNotBlank("ISIN"))
				isinCode = spOut.getAsString("ISIN");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return isinCode;

	}

	/**
	 * SECURITIES_GET_ISIN servisini çağırır
	 * 
	 * @param isin
	 * @return
	 * @throws KSPException
	 */
	public static String getIsin(String isin) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		spIn.put("ISIN", isin);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ISIN_OID"))
			return spOut.getAsString("ISIN_OID");
		return null;
	}

	public static SP getRUInfoWp(String ruOid) throws KSPException {
		SP spIn = new SP();

		spIn.setServiceName(MksServiceEnum.SERVICE_HK_GET_RU_INFO_WP);
		spIn.put("RU_OID", ruOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * COMMON_GET_REASON_CODE servisini çağırır
	 * 
	 * @param reasonCode
	 * @return
	 * @throws KSPException
	 */
	public static String getReasonOidFromCode(String reasonCode) throws Exception {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.COMMON_GET_REASON_CODE);
		spIn.put("REASON_CODE", reasonCode);
		SP spOut = ServiceExecuter.execute(spIn);

		if (spOut.existsAndNotBlank("REASON_OID"))
			return spOut.getAsString("REASON_OID");
		return null;
	}

	/**
	 * Banka kodu (EFT Kodu) ve şube kodu gönderilen Banka Şubesinin Oid'sini döner. ACCOUNT_GET_BANK_BRANCH servisini çağırır.
	 * 
	 * @param branchCode
	 * @param eftCode
	 * @return
	 * @throws KSPException
	 */
	public static String getBranchOid(String eftCode, String branchCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK_BRANCH);
		spIn.put("BRANCH_CODE", branchCode);
		spIn.put("EFT_CODE", eftCode);

		SP spOut = ServiceExecuter.execute(spIn);

		if (spOut.existsKey("BANK_BRANCH_OID"))
			return spOut.getAsString("BANK_BRANCH_OID");
		return null;
	}

	/**
	 * Banka kodu (EFT Kodu) gönderilen Bankanın objid'sini döner. ACCOUNT_GET_BANK servisini çağırır.
	 * 
	 * @param eftCode
	 * @return
	 * @throws KSPException
	 */
	public static String getBankOid(String eftCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK);

		spIn.put("EFT_CODE", eftCode);

		SP spOut = ServiceExecuter.execute(spIn);

		if (spOut.existsKey("BANK_OID"))
			return spOut.getAsString("BANK_OID");
		return null;
	}

	/**
	 * Banka kodu (EFT Kodu) ve şube kodu gönderilen Banka Şubesinin Oid'sini döner. ACCOUNT_GET_BANK_BRANCH servisini çağırır.
	 * 
	 * @param branchCode
	 * @param eftCode
	 * @return
	 * @throws KSPException
	 */
	public static SP getBranchInfo(String branchCodeOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK_BRANCH);
		spIn.put("BANK_BRANCH_OID", branchCodeOid);

		return ServiceExecuter.execute(spIn);
	}

	/**
	 * SERVICE_HK_GET_RU_INFO servisi çağırır.
	 * 
	 * @param ruRefNo
	 * @return
	 * @throws KSPException
	 */
	public static SP getRUInfoOid(String ruRefNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SERVICE_HK_GET_RU_INFO);
		spIn.put("RU_REFNO", ruRefNo);

		return ServiceExecuter.execute(spIn);
	}

	/**
	 * SERVICE_HK_GET_RU_INFO servisi çağırır.
	 * 
	 * @param ruRefNo
	 * @return
	 * @throws KSPException
	 */
	public static SP getRUInfo(String ruRefOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SERVICE_HK_GET_RU_INFO);
		spIn.put("RU_OID", ruRefOid);

		return ServiceExecuter.execute(spIn);
	}

	public static String getDibsRefNo(String objId) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.DIBS_ITFA_GET_ODEME_YAPILCAK_KIYMET_BY_OID);
		spIn.put("OYK_OBJID", objId);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("REF_NO"))
			return spOut.getAsString("REF_NO");
		return "";
	}

	public static CorrBankAccount getCorrBankAcc(String bankBranchCodeOid, String accountNo) throws KSPException {
		CorrBankAccount corrBankAccount = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String strQuery = "from CorrBankAccount cba"
					+ " where cba.status = :status ";

			if (!bankBranchCodeOid.equals(""))
				strQuery += " and cba.bankBranchCodeOid=:bankBranchCodeOid";

			if (!accountNo.equals(""))
				strQuery += " and cba.accountNo=:accountNo";

			Query<?> query = session.createQuery(strQuery);

			query.setParameter("status", "Y");

			if (!bankBranchCodeOid.equals(""))
				query.setParameter("bankBranchCodeOid", bankBranchCodeOid);

			if (!accountNo.equals(""))
				query.setParameter("accountNo", accountNo);

			List list = query.list();

			if (list.size() > 0)
				corrBankAccount = (CorrBankAccount) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return corrBankAccount;
	}

	public static CorrBankBalance getCorrBankBalance(String corrBankAccOid, String mbrIdOid, String currCodeOid) throws KSPException {
		CorrBankBalance corrBankBalance = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String strQuery = "from CorrBankBalance cbb"
					+ " where cbb.corrBankAccount.objid like :corrBankAccOid"
					+ "   and cbb.mbrIdOid=:mbrIdOid";

			if (!currCodeOid.equals(""))
				strQuery += "   and cbb.currCodeOid =:currCodeOid";

			Query<?> query = session.createQuery(strQuery);

			query.setParameter("corrBankAccOid", corrBankAccOid + "%");
			query.setParameter("mbrIdOid", mbrIdOid);
			if (!currCodeOid.equals(""))
				query.setParameter("currCodeOid", currCodeOid);

			List list = query.list();

			if (list.size() > 0)
				corrBankBalance = (CorrBankBalance) list.get(0);
			else {
				CorrBankAccount corrBankAccount = session.get(CorrBankAccount.class, corrBankAccOid);
				corrBankBalance = new CorrBankBalance(mbrIdOid, new BigDecimal(0), KSPConstants.STATUS_ACTIVE, corrBankAccount, currCodeOid);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return corrBankBalance;
	}

	public static List getCorrBankAccTrans(String paymentRefNo) throws KSPException {
		Session session = null;
		List list = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cbat from CorrBankAccTrans cbat"
					+ " where cbat.paymentRefNo=:paymentRefNo");

			query.setParameter("paymentRefNo", paymentRefNo);

			list = query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return list;
	}

	public static CorrBankAccTrans getCorrBankAccTransReturn(String eftInquiryCode, String valorDate) throws KSPException {
		Session session = null;

		CorrBankAccTrans corrBankAccTrans = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cbat from CorrBankAccTrans cbat"
					+ " where cbat.eftInquiryCode=:eftInquiryCode and cbat.valorDate = to_date(:valorDate,'yyyymmdd')");

			query.setParameter("eftInquiryCode", eftInquiryCode);
			query.setParameter("valorDate", valorDate);

			List list = query.list();
			if (list.size() > 0)
				corrBankAccTrans = (CorrBankAccTrans) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return corrBankAccTrans;
	}

	public static CorrBankAccTrans getCorrBankAccTransByParent(String parentOid) throws KSPException {
		CorrBankAccTrans corrBankAccTrans = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cbat from CorrBankAccTrans cbat"
					+ " where cbat.parentTransOid=:parentTransOid");

			query.setParameter("parentTransOid", parentOid);

			List list = query.list();

			if (list.size() > 0)
				corrBankAccTrans = (CorrBankAccTrans) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return corrBankAccTrans;
	}

	public static CorrBankAccTransUpdate getCorrBankAccTransUpdateByTransOid(String transOid) throws KSPException {
		CorrBankAccTransUpdate corrBankAccTransUpdate = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cbatu from CorrBankAccTransUpdate cbatu"
					+ " where cbatu.corrBankAccTrans.objid=:transOid");

			query.setParameter("transOid", transOid);

			List list = query.list();

			if (list.size() > 0)
				corrBankAccTransUpdate = (CorrBankAccTransUpdate) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return corrBankAccTransUpdate;
	}

	public static List getCorrBankAccTransByRuOid(String ruOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cbat from CorrBankAccTrans cbat"
					+ " where cbat.ruOid=:ruOid"
					+ "   and cbat.opStat=:opStat"
					+ "   and cbat.transType=:transType"
					+ "   and cbat.paymentRefNo is null");

			query.setParameter("ruOid", ruOid);
			query.setParameter("opStat", KSPConstants.ORDER_STATUE_ENTER);
			query.setParameter("transType", CashConstants.BEDELLI);

			return query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static String convertTurkishToEnglish(String strTurkish) {

		strTurkish = strTurkish.toUpperCase();

		for (int i = 0; i < CashConstants.turkishLetters.length; i++) {
			strTurkish = strTurkish.replaceAll(CashConstants.turkishLetters[i], CashConstants.englishLetters[i]);
		}

		return strTurkish;
	}

	public static String getCorrBankAccountType(String corrBankAccountOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select cbatype.corrBankAccTypeCode from CorrBankAccount cbacc ,CorrBankAccType cbatype"
					+ " where cbacc.corrBankAccType = cbatype.objid"
					+ " and cbacc.objid = :corrBankAccountOid");

			query.setParameter("corrBankAccountOid", corrBankAccountOid);
			List list = query.list();

			if (list.size() > 0) {
				return (String) list.get(0);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return null;
	}

	@SuppressWarnings("unchecked")
	public static List<Object[]> getCorrBankAccTrans(boolean forCurrentDate) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String sqlStr = "";
			if (forCurrentDate) {
				sqlStr = "select distinct cbat.ruOid, cbat.currCodeOid from CorrBankAccTrans cbat"
						+ " where cbat.opStat=:opStat"
						+ "   and cbat.transType=:transType"
						+ "   and cbat.paymentRefNo is null"
						+ "	  and (trunc(cbat.processDate) < trunc(:mkkdate) or (trunc(cbat.processDate) = trunc(:mkkdate) and cbat.processTime <= :now)) ";
			}
			else {
				sqlStr = "select distinct cbat.ruOid, cbat.currCodeOid from CorrBankAccTrans cbat, RuInfoWithPrice ru "
						+ " where cbat.opStat=:opStat"
						+ "   and cbat.transType=:transType"
						+ "   and cbat.paymentRefNo is null"
						+ "   and ru.ruRefOid = cbat.ruOid "
						+ "   and ( trunc(cbat.processDate) between trunc(:guncelEksi1) and trunc(:mkkdateEksi1) ) "
						+ "   and ( trunc(ru.ruLastDate) between trunc(:guncelEksi1) and trunc(:mkkdateEksi1) ) ";
			}

			Query<Object[]> query = session.createQuery(sqlStr);

			if (forCurrentDate)
				query.setParameter("mkkdate", new MKKDateTime(true).getTime());
			else
				query.setParameter("mkkdateEksi1", MKKDateTimeUtil.addDays(-1).getTime());

			query.setParameter("opStat", KSPConstants.ORDER_STATUE_ENTER);
			query.setParameter("transType", CashConstants.BEDELLI);

			if (forCurrentDate)
				query.setParameter("now", CacheUtil.getGeneralParamByKeyCode("MB16_EFT_LAST_TIME").getKeyValue());
			else
				query.setParameter("guncelEksi1", getIslemTarihiEksi1());

			return query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static String getSecClassCodeByIsin(String isinOid) {
		try {
			SP spOut = new SP();
			spOut.put("ISIN_OID", isinOid);
			spOut.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			return ServiceExecuter.execute(spOut).getAsString("SEC_CLASS_CODE");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		return null;
	}

	public static String getRuCount(String ruOid, String isin, String opStat) throws KSPException {
		SP spOut = new SP();
		spOut.put("RU_OID", ruOid);
		spOut.put("OP_STAT", opStat);
		spOut.put("ISIN", isin);
		spOut.setServiceName(MksServiceEnum.SERVICE_HK_GET_RU_COUNT_BY_RU_INFOS_OID_AND_ISIN);
		return ServiceExecuter.execute(spOut).getAsString("RU_COUNT");
	}

	public static Date getIslemTarihiEksi1() throws KSPException {
		try {
			String today = new MKKDateTime(true).toDateString();
			String exchangeTranDate1DayBefore = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(today, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI, KSPConstants.NDAY_BEFORE, 1);

			return MKKDateTimeUtil.parseMKKDateFormattedString(exchangeTranDate1DayBefore);
		}
		catch (ParseException e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static BigDecimal getNetBalance(String corrBankAccOid, String mbrIdOid) throws KSPException {
		Session session = null;
		String corrBankAccNo = "";
		CorrBankAccount corrBankAccount = null;
		CorrBankBalance corrBankBalance = null;
		BigDecimal corrbalance = null;
		try {
			session = HibernateUtil.getSession();
			corrBankAccount = session.get(CorrBankAccount.class, corrBankAccOid);
			corrBankAccNo = corrBankAccount.getAccountNo();
			String currCodeOid = "";
			if (corrBankAccNo.equals("4084-17-1"))
				currCodeOid = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY).getObjid();
			else if (corrBankAccNo.equals("4084-16-1"))
				currCodeOid = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY).getObjid();
			else if (corrBankAccNo.equals("4084-16YP-10101"))
				currCodeOid = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_USD).getObjid();
			else if (corrBankAccNo.equals("4084-16YP-10120"))
				currCodeOid = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_EUR).getObjid();
			else if (corrBankAccNo.equals("4084-19-1"))
				currCodeOid = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY).getObjid();
			else if (corrBankAccNo.equals("4084-12-1"))
				currCodeOid = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY).getObjid();

			corrBankBalance = getCorrBankBalance(corrBankAccOid, mbrIdOid, currCodeOid);
			SP balanceSP = CashUtil.getBalanceFromSQLforMB18(corrBankAccNo, mbrIdOid);
			corrbalance = corrBankBalance.getBalance()
					.subtract(balanceSP.existsAndNotBlank("BALANCE") ? balanceSP.get("BALANCE").toBigDecimal() : new BigDecimal(0));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return corrbalance;
	}

	private static SP getBalanceFromSQLforMB18(String corrBankAccNo, String mbrIdOid) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		SP spout = new SP();
		StringBuilder sb = new StringBuilder();
		try {
			if (corrBankAccNo.equals("4084-17-1")) {
				sb.append("SELECT mbr, curr, sum(amount) as balance FROM ( ");
				sb.append("SELECT i.mbr_id_oid mbr, i.isin isin1, c.curr_code curr, sum(dob.odeme_tutari) amount  ");
				sb.append("FROM dibs_odeme_bilgileri dob,  isins_mics im , isins i, currencies c, sec_types st, sec_classes sc ");
				sb.append("where dob.RECORD_STATUS='A' ");
				sb.append("and im.RECORD_STATUS='A' ");
				sb.append("and i.RECORD_STATUS='A' ");
				sb.append("and c.RECORD_STATUS='A' ");
				sb.append("and st.RECORD_STATUS='A' ");
				sb.append("and sc.RECORD_STATUS='A' ");
				sb.append("and dob.isin_mic_oid=im.objid ");
				sb.append("and dob.dist_list_oid is not null ");
				sb.append("and dob.odeme_tutari > 0 ");
				sb.append("and im.isin_oid=i.objid ");
				sb.append("and c.objid=im.curr_code_oid ");
				sb.append("and st.sec_type_code=i.det_class_code ");
				sb.append("and st.sec_class_code_oid=sc.objid ");
				sb.append("and sc.sec_class_code in ('VDK','OST') ");
				sb.append("and nvl(i.odeme_turu,'X')<>'DO' ");
				sb.append("and dob.op_stat in ('GR','OB') ");
				sb.append("and i.mbr_id_oid = ? ");
				sb.append("group by i.mbr_id_oid, i.isin, c.curr_code) ");
				sb.append("group by mbr, curr ");
			}
			else if (corrBankAccNo.equals("4084-16-1")) {
				sb.append("SELECT mbr, curr, sum(amount) as balance FROM ( ");
				sb.append("SELECT i.mbr_id_oid mbr, i.isin isin1, c.curr_code curr, sum(dob.odeme_tutari) amount ");
				sb.append("FROM dibs_odeme_bilgileri dob,  isins_mics im , isins i, currencies c, sec_types st, sec_classes sc ");
				sb.append("where dob.RECORD_STATUS='A' ");
				sb.append("and im.RECORD_STATUS='A' ");
				sb.append("and i.RECORD_STATUS='A' ");
				sb.append("and c.RECORD_STATUS='A' ");
				sb.append("and st.RECORD_STATUS='A' ");
				sb.append("and sc.RECORD_STATUS='A' ");
				sb.append("and dob.isin_mic_oid=im.objid ");
				sb.append("and dob.dist_list_oid is  null ");
				sb.append("and dob.odeme_tutari > 0 ");
				sb.append("and im.isin_oid=i.objid ");
				sb.append("and c.objid=im.curr_code_oid ");
				sb.append("and st.sec_type_code=i.det_class_code ");
				sb.append("and st.sec_class_code_oid=sc.objid ");
				sb.append("and sc.sec_class_code in ('VDK','OST','VR') ");
				sb.append("and nvl(i.odeme_turu,'X')<>'DO' ");
				sb.append("and dob.op_stat in ('GR','OB') ");
				sb.append("and i.mbr_id_oid= ? ");
				sb.append("group by i.mbr_id_oid, i.isin, c.curr_code) ");
				sb.append("group by mbr, curr ");
			}
			else if (corrBankAccNo.equals("4084-16YP-10101")) {
				sb.append("SELECT mbr, curr, sum(amount) as balance FROM ( ");
				sb.append("SELECT i.mbr_id_oid mbr, i.isin isin1, c.curr_code curr, sum(dob.odeme_tutari) amount  ");
				sb.append("FROM dibs_odeme_bilgileri dob,  isins_mics im , isins i, currencies c, sec_types st, sec_classes sc ");
				sb.append("where dob.RECORD_STATUS='A' ");
				sb.append("and im.RECORD_STATUS='A' ");
				sb.append("and i.RECORD_STATUS='A' ");
				sb.append("and c.RECORD_STATUS='A' ");
				sb.append("and st.RECORD_STATUS='A' ");
				sb.append("and sc.RECORD_STATUS='A' ");
				sb.append("and dob.isin_mic_oid=im.objid ");
				sb.append("and dob.odeme_tutari > 0 ");
				sb.append("and im.isin_oid=i.objid ");
				sb.append("and c.objid=im.curr_code_oid ");
				sb.append("and st.sec_type_code=i.det_class_code ");
				sb.append("and st.sec_class_code_oid=sc.objid ");
				sb.append("and sc.sec_class_code in ('VDK','OST') ");
				sb.append("and nvl(i.odeme_turu,'X')='DO' ");
				sb.append("and c.curr_code='USD' ");
				sb.append("and dob.op_stat in ('GR','OB') ");
				sb.append("and i.mbr_id_oid=? ");
				sb.append("group by i.mbr_id_oid, i.isin, c.curr_code) ");
				sb.append("group by mbr, curr ");
			}
			else if (corrBankAccNo.equals("4084-16YP-10120")) {
				sb.append("SELECT mbr, curr, sum(amount) as balance FROM ( ");
				sb.append("SELECT i.mbr_id_oid mbr, i.isin isin1, c.curr_code curr, sum(dob.odeme_tutari) amount  ");
				sb.append("FROM dibs_odeme_bilgileri dob,  isins_mics im , isins i, currencies c, sec_types st, sec_classes sc ");
				sb.append("where dob.RECORD_STATUS='A' ");
				sb.append("and im.RECORD_STATUS='A' ");
				sb.append("and i.RECORD_STATUS='A' ");
				sb.append("and c.RECORD_STATUS='A' ");
				sb.append("and st.RECORD_STATUS='A' ");
				sb.append("and sc.RECORD_STATUS='A' ");
				sb.append("and dob.isin_mic_oid=im.objid ");
				sb.append("and im.isin_oid=i.objid ");
				sb.append("and dob.odeme_tutari > 0 ");
				sb.append("and c.objid=im.curr_code_oid ");
				sb.append("and st.sec_type_code=i.det_class_code ");
				sb.append("and st.sec_class_code_oid=sc.objid ");
				sb.append("and sc.sec_class_code in ('VDK','OST') ");
				sb.append("and nvl(i.odeme_turu,'X')='DO' ");
				sb.append("and c.curr_code='EUR' ");
				sb.append("and dob.op_stat='GR' ");
				sb.append("and i.mbr_id_oid=? ");
				sb.append("group by i.mbr_id_oid, i.isin, c.curr_code) ");
				sb.append("group by mbr, curr ");
			}
			else if (corrBankAccNo.equals("4084-19-1")) {
				sb.append("SELECT mbr, curr, sum(amount) as balance FROM ( ");
				sb.append("SELECT i.mbr_id_oid mbr, i.isin isin1, c.curr_code curr, sum(dob.odeme_tutari) amount  ");
				sb.append("FROM dibs_odeme_bilgileri dob,  isins_mics im , isins i, currencies c ");
				sb.append("where dob.RECORD_STATUS='A' ");
				sb.append("and im.RECORD_STATUS='A' ");
				sb.append("and i.RECORD_STATUS='A' ");
				sb.append("and c.RECORD_STATUS='A' ");
				sb.append("and dob.isin_mic_oid=im.objid ");
				sb.append("and dob.odeme_tutari > 0 ");
				sb.append("and im.isin_oid=i.objid ");
				sb.append("and c.objid=im.curr_code_oid ");
				sb.append("and c.curr_code='TRY' ");
				sb.append("and i.det_class_code in ('F25','F26','F28') ");
				sb.append("and nvl(i.odeme_turu,'X')<>'DO' ");
				sb.append("and dob.op_stat in ('GR','OB') ");
				sb.append("and i.mbr_id_oid= ? ");
				sb.append("group by i.mbr_id_oid, i.isin, c.curr_code) ");
				sb.append("group by mbr, curr ");
			}
			else if (corrBankAccNo.equals("4084-12-1")) {
				sb.append("SELECT mbr, curr, sum(bakiye) as balance FROM  ");
				sb.append(
						"(SELECT ru.mbr_id_oid mbr, ru.objid ru_info, c.curr_code curr, sum(sr.amount) bakiye FROM sec_right_users sr, sec_ru_info_divident sd, currencies c, sec_ru_infos ru ");
				sb.append("where sr.RECORD_STATUS='A' ");
				sb.append("and sd.RECORD_STATUS='A' ");
				sb.append("and c.RECORD_STATUS='A' ");
				sb.append("and ru.RECORD_STATUS='A' ");
				sb.append("and sr.ru_infos_oid=ru.objid ");
				sb.append("and sr.ru_infos_oid=sd.ru_infos_oid ");
				sb.append("and sd.curr_code_oid=c.objid ");
				sb.append("and sr.op_stat='GR' ");
				sb.append("and c.curr_code='TRY' ");
				sb.append("and sr.amount>0 ");
				sb.append("and sr.mbr_id_oid <> ru.mbr_id_oid ");
				sb.append("and ru.mbr_id_oid= ? ");
				sb.append("and sr.RU_TYpe in ('15','16','17') ");
				sb.append("group by ru.mbr_id_oid, ru.objid, c.curr_code ) ");
				sb.append("group by mbr, curr ");
			}

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sb.toString());
			pstmt.setString(1, mbrIdOid);
			result = pstmt.executeQuery();
			if (result.next()) {
				spout.put("BALANCE", result.getBigDecimal("balance"));
				spout.put("MEMBER", result.getString("mbr"));
				spout.put("CURRENCY", result.getString("curr"));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return spout;
	}

}