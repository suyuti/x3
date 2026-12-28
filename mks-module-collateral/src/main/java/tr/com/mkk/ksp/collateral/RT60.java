package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAL_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECORD_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_ADDITIONAL_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_BALANCE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlSalesTransaction;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bakiyelerin İade Edilmesi İçin Yazılmış Bir Sınıftır.
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */

@Component(name = MksComponent.Collateral)
public class RT60 {

	/**
	 * Verilmiş Mesaj İle İlgili Hareket Listesindeki Bakiyeleri Ters Harekete Çevirir.
	 * 
	 * @param msgIdOid
	 * @return None
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public static void giveBackPlSalesTransaction(String msgIdOid) throws KSPException {
		Session session = null;
		List<PlSalesTransaction> list = null;

		try {
			session = HibernateUtil.getSession();
			Query<PlSalesTransaction> query = session.createQuery("select plTrans from PlSalesTransaction plTrans where plTrans.opStat=:opStat and plTrans.msgIdOid=:msgIdOid");
			query.setParameter("opStat", "GR");
			query.setParameter("msgIdOid", msgIdOid);
			list = query.list();

			PlSalesTransaction plSalesTrans;
			SP serviceSp = new SP();
			if (!list.isEmpty()) {
				List<String> objidList = new ArrayList<>();
				String date = new MKKDateTime(true).toDateString();
				for (int i = 0; i < list.size(); i++) {
					plSalesTrans = list.get(i);
					objidList.add(plSalesTrans.getObjid());

					EntityUtil.lockObjectWithNoWaitByServiceCall(plSalesTrans);

					String isinMicOid = plSalesTrans.getIsinMicOid();
					String secAddDefOid = plSalesTrans.getAddDefCodeOid();

					PlBalance plBalance = CollateralUtil.investorAccountListExist(plSalesTrans.getPlListOid(), isinMicOid, secAddDefOid);
					if (plBalance != null) {
						updatePlBalanceForBalance(plBalance.getObjid(), plBalance.getPlBalance().add(plSalesTrans.getAmount()));
					}
					else {
						serviceSp.setServiceName(MksServiceEnum.RT60_SAVE_PL_BALANCE);
						serviceSp.put(PARAM_KEY_PL_BALANCE, plSalesTrans.getAmount());
						serviceSp.put(PARAM_KEY_BAL_DATE, date);
						serviceSp.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
						serviceSp.put(PARAM_KEY_PL_OID, plSalesTrans.getPlListOid());
						serviceSp.put(PARAM_KEY_SEC_ADDITIONAL_DEF_OID, secAddDefOid);
						serviceSp.put(PARAM_KEY_RECORD_STATUS, KSPConstants.STATUS_ACTIVE);
						ServiceExecuter.execute(serviceSp);
					} // end of else
				} // end of for
				if (!objidList.isEmpty()) {
					CollateralUtil.updatePlSalesTransactionOpStat(objidList, KSPConstants.OP_STAT_IPTAL);
				}
			} // end of if
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}// end of method

	@MksService(serviceName = MksServiceEnum.RT60_SAVE_PL_BALANCE)
	public SP savePlBalance(SP spIn) throws KSPException {
		try {

			Session session = HibernateUtil.getSession();

			PlBalance plBalance = new PlBalance();
			plBalance.setPlBalance(spIn.get(PARAM_KEY_PL_BALANCE).toBigDecimal());
			plBalance.setBalDate(spIn.getAsString(PARAM_KEY_BAL_DATE));
			plBalance.setIsinsMicOid(spIn.getAsString(PARAM_KEY_ISIN_MIC_OID));
			plBalance.setPlOid(spIn.getAsString(PARAM_KEY_PL_OID));
			plBalance.setSecAdditionalDefOid(spIn.getAsString(PARAM_KEY_SEC_ADDITIONAL_DEF_OID));
			plBalance.setRecordStatus(spIn.getAsString(PARAM_KEY_RECORD_STATUS));

			session.save(plBalance);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	private static void updatePlBalanceForBalance(String objid, BigDecimal plBalance) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<?> updateQuery = session.createQuery("update PlBalance pb set pb.plBalance = :plBalance where pb.objid=:objid");

			updateQuery.setParameter(QUERY_PARAM_PL_BALANCE, plBalance);
			updateQuery.setParameter(QUERY_PARAM_OBJID, objid);

			int updatedRecordCount = updateQuery.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, String.format("updatePlBalance [ %s ] >> %d record(s) update", objid, updatedRecordCount));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

}// end of class