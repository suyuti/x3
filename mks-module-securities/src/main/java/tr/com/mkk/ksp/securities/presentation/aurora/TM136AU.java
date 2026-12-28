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
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

public class TM136AU extends AuroraScreenUI {

	/**
	 * @servicename MKK_TM136AU_LOAD_TABLE
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM136AU_LOAD_TABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM136AU_LOAD_TABLE)
 public static CSBag loadTable(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			String isin = inBag.get("ISIN").toString();
			String priceDate = inBag.get("PRICE_DATE").toString();
			BigDecimal price = inBag.get("PRICE").toBigDecimal();

			if (StringUtils.isEmpty(priceDate)) {
				ExceptionHandler.throwCSException("Fiyat Tarih bilgisi zorunludur.");
			}

			session = HibernateUtil.getSession();
			StringBuilder qryStr = new StringBuilder();
			qryStr.append(" select im.isin.isin, dtp.price, to_char(dtp.priceDate,'YYYYMMDD'), dtp.objid ");
			qryStr.append(" from DibsTcmbPrice dtp, IsinsMic im ");
			qryStr.append(" where dtp.isinMicOid = im.objid ");
			if (StringUtils.isNotBlank(isin))
				qryStr.append(" and  im.isin.isin = :isin ");
			if (StringUtils.isNotBlank(priceDate))
				qryStr.append(" and   trunc(dtp.priceDate) >= TO_DATE( :priceDate , 'YYYYMMDD') ");
			if (price.compareTo(BigDecimal.ZERO) > 0)
				qryStr.append(" and dtp.price = :price ");

			Query<Object[]> query = session.createQuery(qryStr.toString());

			if (StringUtils.isNotBlank(isin))
				query.setParameter("isin", isin);
			if (StringUtils.isNotBlank(priceDate))
				query.setParameter("priceDate", priceDate);
			if (price.compareTo(BigDecimal.ZERO) > 0)
				query.setParameter("price", price);

			List<Object[]> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				outBag.put("TABLE", i, "ISIN", row[0].toString());
				outBag.put("TABLE", i, "PRICE", ((BigDecimal) row[1]).toString());
				outBag.put("TABLE", i, "PRICE_DATE", row[2].toString());
				outBag.put("TABLE", i, "OBJID", row[3].toString());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * SERVICE : MKK_TM136_NEW_DIBS_TCMB_PRICES_SAVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM136_NEW_DIBS_TCMB_PRICES_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP messageSP = null;

		String isin = inBag.get("ISIN").toString();
		String price = inBag.get("PRICE").toString();
		String priceDate = inBag.get("PRICE_DATE").toString();

		try {
			messageSP = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_ENTRY_TM136);

			if (StringUtils.isBlank(isin))
				ExceptionHandler.throwCSException("ISIN Alanı Zorunludur.");

			if (StringUtils.isBlank(price))
				ExceptionHandler.throwCSException("Fiyat Alanı Zorunludur.");

			if (StringUtils.isBlank(priceDate))
				ExceptionHandler.throwCSException("Fiyat Tarihi Alanı Zorunludur.");

			SP temp = new SP();
			temp.putAll(messageSP);

			temp.put("ISIN", isin);
			temp.put("PRICE", price);
			temp.put("PRICE_DATE", priceDate);

			temp.setServiceName(MksServiceEnum.SECURITIES_TM136_ENTRY_DIBS_TCMB_PRICES);

			ServiceExecuter.execute(temp);

			createSuccessScreenMessage(outBag, messageSP.getAsString("MESSAGE_ID"), null);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * @servicename MKK_SECURITIES_TM136AU_PROCESS
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM136AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		try {
			SP temp = new SP();
			StringBuilder errMsg = new StringBuilder();
			String purpose = "";

			if (inBag.get("PURPOSE").toString().equals("UPDATE")) {
				purpose = SecuritiesConstants.PURPOSE_UPDATE_TM136;
				temp.setServiceName(MksServiceEnum.SECURITIES_TM136_UPDATE_DIBS_TCMB_PRICES);
			}
			else if (inBag.get("PURPOSE").toString().equals("DELETE")) {
				purpose = SecuritiesConstants.PURPOSE_DELETE_TM136;
				temp.setServiceName(MksServiceEnum.SECURITIES_TM136_DELETE_DIBS_TCMB_PRICES);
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
					temp.put("PRICE_DATE", inBag.get("TABLE", i, "PRICE_DATE").toString());
					temp.put("PRICE", inBag.get("TABLE", i, "PRICE").toString());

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
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
