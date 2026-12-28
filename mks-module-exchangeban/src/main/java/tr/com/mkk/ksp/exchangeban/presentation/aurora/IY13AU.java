package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBan;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanUpdate;

public class IY13AU extends AuroraScreenUI implements ExchangeBanConstants {

	/**
	 * Returns all ExchangeBanUpdate Entries where their opStat is <b>GR</b>.
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @author otortop
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY13AU_GET_UPDATE_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY13AU_GET_UPDATE_ENTRIES)
 public static CSBag getExchangeBanUpdateEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP sp = null;
		try {
			session = HibernateUtil.getSession();
			String queryString = "select e from ExchangeBanUpdate e where e.opStat='GR'";
			Query<?> query = session.createQuery(queryString);

			List list = query.list();
			int index = 0;

			for (int i = 0; i < list.size(); i++) {
				ExchangeBanUpdate exchBanUpdate = (ExchangeBanUpdate) list.get(i);

				outBag.put("EXCH_BAN_UPDATES", index, PARAM_KEY_CMB_BAN_ADJ_NO, exchBanUpdate.getCmbBanAdjNo());
				String regNo = "";
				if (null != exchBanUpdate.getRegNoOid() && !"".equals(exchBanUpdate.getRegNoOid())) {
					sp = ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(exchBanUpdate.getRegNoOid());
					regNo = (sp.existsKey("REG_NO")) ? sp.getAsString("REG_NO") : "";
				}

				outBag.put("EXCH_BAN_UPDATES", index, REGISTRY_NO, regNo);
				outBag.put("EXCH_BAN_UPDATES", index, FIRST_NAME, exchBanUpdate.getFirstName());
				outBag.put("EXCH_BAN_UPDATES", index, LAST_NAME, exchBanUpdate.getLastName());
				outBag.put("EXCH_BAN_UPDATES", index, TITLE, exchBanUpdate.getTitle());
				outBag.put("EXCH_BAN_UPDATES", index, MERNIS, exchBanUpdate.getMernis());

				String isin = "";
				String mic = "";

				if (null != exchBanUpdate.getIsinMicOid() && !"".equals(exchBanUpdate.getIsinMicOid())) {
					sp = ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchBanUpdate.getIsinMicOid());
					isin = (null != sp.getAsString(ISIN) && !"".equals(sp.getAsString(ISIN))) ? sp.getAsString(ISIN) : "";
					mic = (null != sp.getAsString(MIC) && !"".equals(sp.getAsString(MIC))) ? sp.getAsString(MIC) : "";
				}

				outBag.put("EXCH_BAN_UPDATES", index, MIC, mic);
				outBag.put("EXCH_BAN_UPDATES", index, ISIN, isin);
				outBag.put("EXCH_BAN_UPDATES", index, PARAM_KEY_BAN_TYPE_CODE, exchBanUpdate.getBanType().getBanTypeCode());
				outBag.put("EXCH_BAN_UPDATES", index, PARAM_KEY_BAN_START_DATE, exchBanUpdate.getBanStartDate());
				outBag.put("EXCH_BAN_UPDATES", index, PARAM_KEY_BAN_END_DATE, exchBanUpdate.getBanEndDate());
				outBag.put("EXCH_BAN_UPDATES", index, MOTHER_NAME, exchBanUpdate.getMotherName());
				outBag.put("EXCH_BAN_UPDATES", index, FATHER_NAME, exchBanUpdate.getFatherName());
				outBag.put("EXCH_BAN_UPDATES", index, BIRTH_DATE, exchBanUpdate.getBirthDate());
				outBag.put("EXCH_BAN_UPDATES", index, BAN_NO_OID, exchBanUpdate.getBanNoOid());
				outBag.put("EXCH_BAN_UPDATES", index, OBJID, exchBanUpdate.getObjid());
				index++;

			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * Returns an ExchangeBan Entry bean with given OBJID.
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @author otortop
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY13AU_GET_SINGLE_EXCHANGE_BAN_RECORD, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY13AU_GET_SINGLE_EXCHANGE_BAN_RECORD)
 public static CSBag getSingleExchangeBanRecord(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP sp = null;
		try {
			session = HibernateUtil.getSession();
			String queryString = "select e from ExchangeBan e where e.objid=:objid";
			Query<?> query = session.createQuery(queryString);
			query.setParameter("objid", inBag.get("BAN_NO_OID").toString());
			ExchangeBan exchangeBan = (ExchangeBan) query.uniqueResult();

			outBag.put(PARAM_KEY_CMB_BAN_ADJ_NO, exchangeBan.getCmbBanAdjNo());
			String regNo = "";
			if (!"".equals(exchangeBan.getRegNoOid()) && null != exchangeBan.getRegNoOid()) {
				sp = ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(exchangeBan.getRegNoOid());
				regNo = (sp.existsKey("REG_NO")) ? sp.getAsString("REG_NO") : "";
			}

			outBag.put(REGISTRY_NO, regNo);
			outBag.put(FIRST_NAME, exchangeBan.getFirstName());
			outBag.put(LAST_NAME, exchangeBan.getLastName());
			outBag.put(TITLE, exchangeBan.getTitle());
			outBag.put(MERNIS, exchangeBan.getMernis());
			String isin = "";
			String mic = "";
			if (!"".equals(exchangeBan.getIsinMicOid()) && null != exchangeBan.getIsinMicOid()) {
				sp = ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchangeBan.getIsinMicOid());
				isin = (null != sp.getAsString(ISIN) && !"".equals(sp.getAsString(ISIN))) ? sp.getAsString(ISIN) : "";
				mic = (null != sp.getAsString(MIC) && !"".equals(sp.getAsString(MIC))) ? sp.getAsString(MIC) : "";
			}

			outBag.put(MIC, mic);
			outBag.put(ISIN, isin);
			outBag.put(PARAM_KEY_BAN_TYPE_CODE, exchangeBan.getBanType().getBanTypeCode());
			outBag.put(PARAM_KEY_BAN_START_DATE, exchangeBan.getBanStartDate());
			outBag.put(PARAM_KEY_BAN_END_DATE, exchangeBan.getBanEndDate());
			outBag.put(MOTHER_NAME, exchangeBan.getMotherName());
			outBag.put(FATHER_NAME, exchangeBan.getFatherName());
			outBag.put(BIRTH_DATE, exchangeBan.getBirthDate());
			outBag.put(OBJID, exchangeBan.getObjid());
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * Calls approveExchangeBanUpdate metod of IY13.java class
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @author otortop
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY13AU_APPROVE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY13AU_APPROVE)
 public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		final String entrySelected = "1";

		try {
			// Mesaj kayıt işlemleri

			int index = 0;
			int selectedCount = 0;
			for (int i = 0; i < inBag.getSize("EXCH_BAN_UPDATES"); i++) {
				String selected = inBag.get("EXCH_BAN_UPDATES", i, "SELECTED").toString();
				if (selected.equals(entrySelected)) {
					selectedCount++;
					index = i;
				}
			}
			if (selectedCount != 1)
				ExceptionHandler.throwCSException("Onay işlemi için sadece 1 kayıt seçilmelidir.");
			if (!inBag.existsBagKey("EXCH_BAN_UPDATES", index, "OBJID"))
				ExceptionHandler.throwCSException("Boş kayıt seçilemez.");
			SP spMessage;
			if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(inBag.get("EXCH_BAN_UPDATES", index, "BAN_TYPE_CODE").toString())
					|| BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(inBag.get("EXCH_BAN_UPDATES", index, "BAN_TYPE_CODE").toString())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(inBag.get("EXCH_BAN_UPDATES", index, "BAN_TYPE_CODE").toString())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(inBag.get("EXCH_BAN_UPDATES", index, "BAN_TYPE_CODE").toString())) {
				spMessage = createMessage(inBag, KSPConstants.YASAK_ISLEMLERI, PURPOSE_SALE_BAN_UPDATE_APPROVE);
				spMessage.put("MSG_FUNCTION", spMessage.getAsString("PURPOSE"));
			}
			else {
				spMessage = createMessage(inBag, KSPConstants.YASAK_ISLEMLERI, PURPOSE_IY_UPDATE_BAN_APPROVE);
				spMessage.put("MSG_FUNCTION", spMessage.getAsString("PURPOSE"));
			}
			spIn.putAll(spMessage);
			spIn.setServiceName(MksServiceEnum.EXCHANGEBAN_UPDATE_EXCHANGE_BAN_APPROVE);

			spIn.put(OBJID, inBag.get("EXCH_BAN_UPDATES", index, "OBJID").toString());
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "işleminiz başarılı bir şekilde gerçekleştirilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Calls cancelExchangeBanUpdate metod of IY13.java class
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @author otortop
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY13AU_CANCEL)
 public static CSBag cancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		final String entrySelected = "1";

		try {
			// Mesaj kayıt işlemleri
			SP spMessage;
			int index = 0;
			int selectedCount = 0;
			for (int i = 0; i < inBag.getSize("EXCH_BAN_UPDATES"); i++) {
				String selected = inBag.get("EXCH_BAN_UPDATES", i, "SELECTED").toString();
				if (selected.equals(entrySelected)) {
					selectedCount++;
					index = i;
				}
			}
			if (selectedCount != 1)
				ExceptionHandler.throwCSException("İptal işlemi için sadece 1 kayıt seçilmelidir.");
			if (!inBag.existsBagKey("EXCH_BAN_UPDATES", index, "OBJID"))
				ExceptionHandler.throwCSException("Boş kayıt seçilemez.");

			if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(inBag.get("EXCH_BAN_UPDATES", index, "BAN_TYPE_CODE").toString())
					|| BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(inBag.get("EXCH_BAN_UPDATES", index, "BAN_TYPE_CODE").toString())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(inBag.get("EXCH_BAN_UPDATES", index, "BAN_TYPE_CODE").toString())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(inBag.get("EXCH_BAN_UPDATES", index, "BAN_TYPE_CODE").toString())) {
				spMessage = createMessage(inBag, KSPConstants.YASAK_ISLEMLERI, PURPOSE_SALE_BAN_UPDATE_CANCEL);
				spMessage.put("MSG_FUNCTION", spMessage.getAsString("PURPOSE"));
			}
			else {
				spMessage = createMessage(inBag, KSPConstants.YASAK_ISLEMLERI, PURPOSE_IY_UPDATE_BAN_CANCEL);
				spMessage.put("MSG_FUNCTION", spMessage.getAsString("PURPOSE"));
			}
			spIn.putAll(spMessage);
			spIn.setServiceName(MksServiceEnum.EXCHANGEBAN_UPDATE_EXCHANGE_BAN_APPROVE);

			spIn.put(OBJID, inBag.get("EXCH_BAN_UPDATES", index, "OBJID").toString());
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "işleminiz başarılı bir şekilde gerçekleştirilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}