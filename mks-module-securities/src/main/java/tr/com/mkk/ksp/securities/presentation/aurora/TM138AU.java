package tr.com.mkk.ksp.securities.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.orm.IsinTransactionFactor;

public class TM138AU extends AuroraScreenUI {
	
	/**
	 * @servicename MKK_TM138AU_LOAD_TABLE
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM138AU_LOAD_TABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM138AU_LOAD_TABLE)
 public static CSBag loadTable(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			
			String isin = inBag.get("ISIN").toString();;

			session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("	select 	im.isin.isin, itf.transactionFactor, itf.priceFactor, itf.objid  ");
			queryBuilder.append("	  from 	IsinTransactionFactor itf, IsinsMic im  ");
			queryBuilder.append(" 	 where	itf.isinMicOid = im.objid ");
			
			if (StringUtils.isNotBlank(isin)) {
				queryBuilder.append("  and  im.isin.isin = :isin ");				
			}

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			
			if (StringUtils.isNotBlank(isin)) {
				query.setParameter("isin", isin);				
			}

			@SuppressWarnings("unchecked")
			List<Object[]> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				outBag.put("TABLE", i, "ISIN", row[0].toString());
				outBag.put("TABLE", i, "TRANSACTION_FACTOR", row[1].toString());
				outBag.put("TABLE", i, "PRICE_FACTOR", ((BigDecimal) row[2]).toString());
				outBag.put("TABLE", i, "OBJID", row[3].toString());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * SERVICE : MKK_TM138_NEW_ISIN_TRANSACTION_FACTOR_SAVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM138_NEW_ISIN_TRANSACTION_FACTOR_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP messageSP = null;

		String isin = inBag.get("ISIN").toString();
		String transactionFactor = inBag.get("TRANSACTION_FACTOR").toString();
		String priceFactor = inBag.get("PRICE_FACTOR").toString();

		try {
			messageSP = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_ENTRY_TM138);

			if (StringUtils.isBlank(isin)) {
				ExceptionHandler.throwCSException("ISIN Alanı Zorunludur.");				
			}
			
			if (StringUtils.isBlank(transactionFactor)) {
				ExceptionHandler.throwCSException("Hareket Katsayısı bilgisi zorunludur.");				
			}

			SP temp = new SP();
			temp.putAll(messageSP);

			temp.put("ISIN", isin);
			temp.put("TRANSACTION_FACTOR", transactionFactor);
			temp.put("PRICE_FACTOR", priceFactor);

			temp.setServiceName(MksServiceEnum.SECURITIES_TM138_ENTRY_ISIN_TRANSACTION_FACTOR);

			ServiceExecuter.executeInNewTx(temp);

			createSuccessScreenMessage(outBag, messageSP.getAsString("MESSAGE_ID"), null);
			
			CacheUtil.refreshCache(IsinTransactionFactor.class, messageSP.getAsString("MESSAGE_OID"));

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * @servicename MKK_SECURITIES_TM138AU_PROCESS
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM138AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		try {
			SP temp = new SP();
			StringBuilder errMsg = new StringBuilder();
			String purpose = "";

			if (inBag.get("PURPOSE").toString().equals("UPDATE")) {
				purpose = SecuritiesConstants.PURPOSE_UPDATE_TM138;
				temp.setServiceName(MksServiceEnum.SECURITIES_TM138_UPDATE_ISIN_TRANSACTION_FACTOR);
			}
			else if (inBag.get("PURPOSE").toString().equals("DELETE")) {
				purpose = SecuritiesConstants.PURPOSE_DELETE_TM138;
				temp.setServiceName(MksServiceEnum.SECURITIES_TM138_DELETE_ISIN_TRANSACTION_FACTOR);
			}

			SP message = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);

			boolean check = false;

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "CHECK").toBoolean()) {
					check = true;
					break;
				}
			}

			if (!check) {
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmedi.");
			}

			temp.putAll(message);

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "CHECK").toBoolean()) {

					temp.put("OBJID", inBag.get("TABLE", i, "OBJID").toString());
					temp.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
					temp.put("TRANSACTION_FACTOR", inBag.get("TABLE", i, "TRANSACTION_FACTOR").toString());
					temp.put("PRICE_FACTOR", inBag.get("TABLE", i, "PRICE_FACTOR").toString());

					try {
						ServiceExecuter.executeInNewTx(temp);
					}
					catch (KSPException e) {
						errMsg.append(i + 1 + ".kayıt " + e.getCode() + ": " + e.getMessage() + " hatasını almıştır.\n");
					}
				}
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(errMsg.toString());
			}
			createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"), null);
			
			if (inBag.get("PURPOSE").toString().equals("UPDATE")) {
				CacheUtil.refreshCache(IsinTransactionFactor.class, message.getAsString("MESSAGE_OID"));
			}
			else if (inBag.get("PURPOSE").toString().equals("DELETE")) {
				CacheUtil.refreshCacheWithClear(IsinTransactionFactor.class, message.getAsString("MESSAGE_OID"));
			}
			

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
