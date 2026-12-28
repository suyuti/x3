/*
 * Created on Jul 20, 2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.security.internal;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.security.orm.BalanceComparision;
import tr.com.mkk.ksp.security.orm.InstComparision;

/**
 *
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Security)
public class SecurityUtil {

	/**
	 * service name: MKK_GU_INSERT_BALANCE_COMP BALANCES_COMPARISION tablosuna kayıt atılır
	 * 
	 * @param spIn
	 * @return spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_GU_INSERT_BALANCE_COMP)
	public SP insertBalanceComparisionEntry(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			boolean differenceFlag = spIn.get("DIFFERENCE_FLAG").toBoolean();
			boolean newRecord = true;
			if (differenceFlag) {
				Query<?> query = session.createQuery("select bc from BalanceComparision bc " +
						"where bc.modulName = :modulName " +
						"and bc.balDate = to_date(:balDate,'yyyymmdd') " +
						"and bc.mbrIdOid = :mbrIdOid " +
						"and bc.csdAccIdOid = :csdAccIdOid " +
						"and bc.subAccCodeOid = :subAccCodeOid " +
						"and bc.isinMicOid = :isinMicOid " +
						"and bc.addDefCodeOid = :addDefCodeOid " +
						"and bc.msgIdOid = :msgIdOid ");
				query.setParameter("modulName", spIn.getAsString("MODUL_NAME"));
				query.setParameter("balDate", spIn.getAsString("BAL_DATE"));
				query.setParameter("mbrIdOid", spIn.getAsString("MBR_ID_OID"));
				query.setParameter("csdAccIdOid", spIn.getAsString("CSD_ACC_ID_OID"));
				query.setParameter("subAccCodeOid", spIn.getAsString("SUB_ACC_CODE_OID"));
				query.setParameter("isinMicOid", spIn.getAsString("ISIN_MIC_OID"));
				query.setParameter("addDefCodeOid", spIn.getAsString("ADD_DEF_CODE_OID"));
				query.setParameter("msgIdOid", spIn.getAsString("MSG_ID_OID"));

				it = query.iterate();
				if (it.hasNext()) {
					BalanceComparision bc = (BalanceComparision) it.next();
					if (spIn.existsKey("MODULE_BALANCE"))
						bc.setModuleBalance(new BigDecimal(spIn.getAsString("MODULE_BALANCE")));
					if (spIn.existsKey("BATCH_END_DATE_TIME"))
						bc.setBatchEndDateTime(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("BATCH_END_DATE_TIME")));
					if (spIn.existsKey("DESCRIPTION"))
						bc.setDescription(spIn.getAsString("DESCRIPTION"));
					if (spIn.existsKey("BALANCE_SQL"))
						bc.setBalanceSql(HibernateUtil.stringToClob(spIn.getAsString("BALANCE_SQL")));
					if (spIn.existsKey("MODULE_BALANCE_SQL"))
						bc.setModuleBalanceSql(HibernateUtil.stringToClob(spIn.getAsString("MODULE_BALANCE_SQL")));
					session.update(bc);
					session.flush();
					HibernateUtil.evict(bc);
					newRecord = false;
				}
			}
			if (newRecord) {
				BalanceComparision bc = new BalanceComparision();

				bc.setModulName(spIn.getAsString("MODUL_NAME"));
				bc.setBalDate(spIn.getAsString("BAL_DATE"));
				if (spIn.existsKey("MSG_ID_OID"))
					bc.setMsgIdOid(spIn.getAsString("MSG_ID_OID"));
				if (spIn.existsKey("MBR_ID_OID"))
					bc.setMbrIdOid(spIn.getAsString("MBR_ID_OID"));
				if (spIn.existsKey("CSD_ACC_ID_OID"))
					bc.setCsdAccIdOid(spIn.getAsString("CSD_ACC_ID_OID"));
				if (spIn.existsKey("SUB_ACC_CODE_OID"))
					bc.setSubAccCodeOid(spIn.getAsString("SUB_ACC_CODE_OID"));
				if (spIn.existsKey("ISIN_MIC_OID"))
					bc.setIsinMicOid(spIn.getAsString("ISIN_MIC_OID"));
				if (spIn.existsKey("ADD_DEF_CODE_OID"))
					bc.setAddDefCodeOid(spIn.getAsString("ADD_DEF_CODE_OID"));
				if (spIn.existsKey("MODULE_BALANCE"))
					bc.setModuleBalance(new BigDecimal(spIn.getAsString("MODULE_BALANCE")));
				if (spIn.existsKey("ACCOUNT_BALANCE"))
					bc.setAccountBalance(new BigDecimal(spIn.getAsString("ACCOUNT_BALANCE")));
				if (spIn.existsKey("BATCH_START_DATE_TIME"))
					bc.setBatchStartDateTime(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("BATCH_START_DATE_TIME")));
				if (spIn.existsKey("BATCH_END_DATE_TIME"))
					bc.setBatchEndDateTime(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("BATCH_END_DATE_TIME")));
				if (spIn.existsKey("DESCRIPTION"))
					bc.setDescription(spIn.getAsString("DESCRIPTION"));
				if (spIn.existsKey("BALANCE_SQL"))
					bc.setBalanceSql(HibernateUtil.stringToClob(spIn.getAsString("BALANCE_SQL")));
				if (spIn.existsKey("MODULE_BALANCE_SQL"))
					bc.setModuleBalanceSql(HibernateUtil.stringToClob(spIn.getAsString("MODULE_BALANCE_SQL")));

				session.save(bc);
				session.flush();
				HibernateUtil.evict(bc);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}

		return spOut;
	}

	/**
	 * service name: MKK_GU_INSERT_INST_COMP INST_COMPARISION tablosuna kayıt atılır
	 * 
	 * @param spIn
	 * @return spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_GU_INSERT_INST_COMP)
	public SP insertInstComparisionEntry(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;

		try {

			session = HibernateUtil.getSession();
			InstComparision ic = new InstComparision();

			if (spIn.existsKey("MODULE_NAME"))
				ic.setModulName(spIn.getAsString("MODULE_NAME"));
			if (spIn.existsKey("OP_DETAIL"))
				ic.setOpDetail(spIn.getAsString("OP_DETAIL"));
			if (spIn.existsKey("OP_DATE"))
				ic.setOpDate(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("OP_DATE")));
			if (spIn.existsKey("MSG_ID_OID"))
				ic.setMessageOid(spIn.getAsString("MSG_ID_OID"));
			if (spIn.existsKey("MSG_SEQ_NO"))
				ic.setMsgSeqNo(new BigDecimal(spIn.getAsString("MSG_SEQ_NO")));
			if (spIn.existsKey("SDR_MBR_ID_OID"))
				ic.setSdrMbrIdOid(spIn.getAsString("SDR_MBR_ID_OID"));
			if (spIn.existsKey("SDR_ACC_ID_OID"))
				ic.setSdrAccIdOid(spIn.getAsString("SDR_ACC_ID_OID"));
			if (spIn.existsKey("SDR_SUBACC_CODE_OID"))
				ic.setSdrSubAccCodeOid(spIn.getAsString("SDR_SUBACC_CODE_OID"));
			if (spIn.existsKey("RCV_MBR_ID_OID"))
				ic.setRcvMbrIdOid(spIn.getAsString("RCV_MBR_ID_OID"));
			if (spIn.existsKey("RCV_ACC_ID_OID"))
				ic.setRcvAccIdOid(spIn.getAsString("RCV_ACC_ID_OID"));
			if (spIn.existsKey("RCV_SUBACC_CODE_OID"))
				ic.setRcvSubAccCodeOid(spIn.getAsString("RCV_SUBACC_CODE_OID"));
			if (spIn.existsKey("ISIN_MIC_OID"))
				ic.setIsinMicOid(spIn.getAsString("ISIN_MIC_OID"));
			if (spIn.existsKey("ADD_DEF_CODE_OID"))
				ic.setAddDefCodeOid(spIn.getAsString("ADD_DEF_CODE_OID"));
			if (spIn.existsKey("AMOUNT"))
				ic.setAmount(new BigDecimal(spIn.getAsString("AMOUNT")));
			if (spIn.existsKey("EXPLANATION"))
				ic.setExplanation(spIn.getAsString("EXPLANATION"));
			if (spIn.existsKey("BATCH_MSG_ID_OID"))
				ic.setBatchMessageOid(spIn.getAsString("BATCH_MSG_ID_OID"));

			session.save(ic);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;

	}

	/**
	 * Notification için kullanılır.
	 * 
	 * @param spIn
	 * @param errorCode
	 * @param errorDescription
	 * @param newTx
	 * @return
	 * @throws KSPException
	 */
	public static void call_NOTIFICATION(SP spin, int orderIndex, String errorCode, String errorDescription, boolean newTx) throws KSPException {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		try {
			if (newTx)
				ServiceExecuter.executeInNewTx(spNotification);
			else
				ServiceExecuter.execute(spNotification);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}