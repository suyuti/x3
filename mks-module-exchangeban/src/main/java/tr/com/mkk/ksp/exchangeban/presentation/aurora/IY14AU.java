package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Criteria;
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
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchBanBalanceTransType;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBan;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanCancelType;

/**
 * @author otortop
 */
public class IY14AU extends AuroraScreenUI implements ExchangeBanConstants, KSPConstants {
	/**
	 * Returns ExchangeBan Entries where given criterias from IY14AU screen matches to case.
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @author otortop
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY14AU_GET_EXCH_BAN, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY14AU_GET_EXCH_BAN)
 public static CSBag getExchangeBanRecordsWithGivenCriterias(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP sp = null;
		try {
			session = HibernateUtil.getSession();

			String cmbBanAdjNo = inBag.get(PARAM_KEY_CMB_BAN_ADJ_NO).toString();
			String registryNo = inBag.get(REGISTRY_NO).toString();
			String mernis = inBag.get(MERNIS).toString();
			String firstName = inBag.get(FIRST_NAME).toString();
			String lastName = inBag.get(LAST_NAME).toString();
			String motherName = inBag.get(MOTHER_NAME).toString();
			String fatherName = inBag.get(FATHER_NAME).toString();
			String birthDate = inBag.get(BIRTH_DATE).toString();
			String title = inBag.get(TITLE).toString();

			sp = ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNO(registryNo);
			String regNoOid = (sp.existsKey("INV_OID")) ? sp.getAsString("INV_OID") : "";

			String s = ("select e from ExchangeBan e where e.opStat =:opStat " +
					"and e.banOpStat =:banOpStat ");
			if (StringUtils.isNotEmpty(cmbBanAdjNo))
				s += "and e.cmbBanAdjNo =:cmbBanAdjNo ";
			if (StringUtils.isNotEmpty(regNoOid))
				s += "and e.regNoOid =:regNoOid ";
			if (StringUtils.isNotEmpty(mernis))
				s += "and e.mernis =:mernis ";
			if (StringUtils.isNotEmpty(firstName))
				s += "and e.firstName =:firstName ";
			if (StringUtils.isNotEmpty(lastName))
				s += "and e.lastName =:lastName ";
			if (StringUtils.isNotEmpty(motherName))
				s += "and e.motherName =:motherName ";
			if (StringUtils.isNotEmpty(fatherName))
				s += "and e.fatherName =:fatherName ";
			if (StringUtils.isNotEmpty(birthDate))
				s += "and e.birthDate =to_date(:birthDate, 'yyyymmdd') ";
			if (StringUtils.isNotEmpty(title))
				s += "and e.title = :title ";

			Query<ExchangeBan> q = session.createQuery(s);
			q.setParameter("banOpStat", BAN_EXCHANGE_STATUE_YASAKLI);
			q.setParameter("opStat", OP_STAT_APPROVE);
			if (StringUtils.isNotEmpty(cmbBanAdjNo))
				q.setParameter("cmbBanAdjNo", cmbBanAdjNo);
			if (StringUtils.isNotEmpty(regNoOid))
				q.setParameter("regNoOid", regNoOid);
			if (StringUtils.isNotEmpty(mernis))
				q.setParameter("mernis", mernis);
			if (StringUtils.isNotEmpty(firstName))
				q.setParameter("firstName", firstName);
			if (StringUtils.isNotEmpty(lastName))
				q.setParameter("lastName", lastName);
			if (StringUtils.isNotEmpty(motherName))
				q.setParameter("motherName", motherName);
			if (StringUtils.isNotEmpty(fatherName))
				q.setParameter("fatherName", fatherName);
			if (StringUtils.isNotEmpty(birthDate))
				q.setParameter("birthDate", birthDate);
			if (StringUtils.isNotEmpty(title))
				q.setParameter("title", title);

			List<ExchangeBan> list = q.list();
			int index = 0;
			for (int i = 0; i < list.size(); i++) {
				ExchangeBan exchBan = list.get(i);
				outBag.put("EXCH_BAN_LIST", index, PARAM_KEY_CMB_BAN_ADJ_NO, exchBan.getCmbBanAdjNo());
				String regNo = "";
				if (!"".equals(exchBan.getRegNoOid())) {
					sp = ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(exchBan.getRegNoOid());
					regNo = (sp.existsKey("REG_NO")) ? sp.getAsString("REG_NO") : "";
				}
				outBag.put("EXCH_BAN_LIST", index, REGISTRY_NO, regNo);
				outBag.put("EXCH_BAN_LIST", index, FIRST_NAME, exchBan.getFirstName());
				outBag.put("EXCH_BAN_LIST", index, LAST_NAME, exchBan.getLastName());
				outBag.put("EXCH_BAN_LIST", index, TITLE, exchBan.getTitle());
				outBag.put("EXCH_BAN_LIST", index, MERNIS, exchBan.getMernis());
				String isin;
				String mic;
				if (null != exchBan.getIsinMicOid() && !"".equals(exchBan.getIsinMicOid()))
					sp = ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchBan.getIsinMicOid());
				isin = (sp.existsKey(ISIN) && null != sp.getAsString(ISIN) && !"".equals(sp.getAsString(ISIN))) ? sp.getAsString(ISIN) : "";
				mic = (sp.existsKey(MIC) && null != sp.getAsString(MIC) && !"".equals(sp.getAsString(MIC))) ? sp.getAsString(MIC) : "";
				outBag.put("EXCH_BAN_LIST", index, MIC, mic);
				outBag.put("EXCH_BAN_LIST", index, ISIN, isin);
				outBag.put("EXCH_BAN_LIST", index, PARAM_KEY_BAN_TYPE_CODE, exchBan.getBanType().getBanTypeCode());
				outBag.put("EXCH_BAN_LIST", index, PARAM_KEY_BAN_START_DATE, exchBan.getBanStartDate());
				outBag.put("EXCH_BAN_LIST", index, PARAM_KEY_BAN_END_DATE, exchBan.getBanEndDate());
				outBag.put("EXCH_BAN_LIST", index, MOTHER_NAME, exchBan.getMotherName());
				outBag.put("EXCH_BAN_LIST", index, FATHER_NAME, exchBan.getFatherName());
				outBag.put("EXCH_BAN_LIST", index, BIRTH_DATE, exchBan.getBirthDate());
				outBag.put("EXCH_BAN_LIST", index, OBJID, exchBan.getObjid());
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
	 * Returns All ExchangeBanCancelTypes for filling related combos. This service can be used in another screens like IY15 etc.
	 * 
	 * @param CSBag put nothing to CSBag
	 * @return CSBag use "EXCH_BAN_CANCEL_TYPES" key for comboBoxes
	 * @author otortop
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY14AU_GET_BAN_CANCEL_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY14AU_GET_BAN_CANCEL_TYPES)
 public static CSBag getExchangeBanCancelTypes(CSBag bagIn) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			Criteria criteriaQuery = session.createCriteria(ExchangeBanCancelType.class);
			List list = criteriaQuery.list();
			for (int i = 0; i < list.size(); i++) {
				ExchangeBanCancelType banCancelType = (ExchangeBanCancelType) list.get(i);
				outBag.put("EXCH_BAN_CANCEL_TYPES", i, "0", banCancelType.getBanCancelTypeCode());
				outBag.put("EXCH_BAN_CANCEL_TYPES", i, "1", banCancelType.getBanCancelDesc());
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
	 * Returns All ExchangeBanBalanceTransTypes for filling related combos. This service can be used in another screens like IY15 etc.
	 * 
	 * @param CSBag put nothing to CSBag
	 * @return CSBag use "EXCH_BAN_BALANCE_TRANS_TYPES" key for comboBoxes
	 * @author otortop
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY14AU_GET_BAN_BAL_TRANS_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY14AU_GET_BAN_BAL_TRANS_TYPES)
 public static CSBag getExchangeBanBalanceTransTypes(CSBag bagIn) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			Criteria criteriaQuery = session.createCriteria(ExchBanBalanceTransType.class);
			List list = criteriaQuery.list();
			for (int i = 0; i < list.size(); i++) {
				ExchBanBalanceTransType banBalanceTransType = (ExchBanBalanceTransType) list.get(i);
				outBag.put("EXCH_BAN_BALANCE_TRANS_TYPES", i, "0", banBalanceTransType.getBanBalanceTransTypeCode());
				outBag.put("EXCH_BAN_BALANCE_TRANS_TYPES", i, "1", banBalanceTransType.getBanBalanceTransTypeDesc());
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
	 * Calls service named EXCHANGEBAN_REMOVE_EXCHANGE_BAN_ENTRY ExchageBanUpdate entry for creating an exchBanRemoveEntry
	 * 
	 * @param CSBag put nothing to CSBag
	 * @return CSBag use
	 * @author otortop
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY14AU_CREATE_BAN_CANCEL_ENTRY)
 public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();

		try {
			ExchangeBanUtil.validateExchangeBanRemoveEntry(inBag);
			// Mesaj kayıt işlemleri
			SP spMessage = createMessage(inBag, KSPConstants.YASAK_ISLEMLERI, PURPOSE_IY_REMOVE_BAN_ENTRY);
			spMessage.put("MSG_FUNCTION", spMessage.getAsString("PURPOSE"));
			spin.putAll(spMessage);
			spin.setServiceName(MksServiceEnum.EXCHANGEBAN_REMOVE_EXCHANGE_BAN_ENTRY);

			spin.put(BAN_NO_OID, inBag.get(BAN_NO_OID).toString());
			spin.put(CMB_BAN_ABOL_NO, inBag.get(CMB_BAN_ABOL_NO).toString());
			spin.put(BAN_REMOVE_TYPE_CODE, inBag.get(BAN_REMOVE_TYPE_CODE).toString());
			spin.put(COURT_ADJ_NO, inBag.get(COURT_ADJ_NO).toString());
			spin.put(COURT_NAME, inBag.get(COURT_NAME).toString());
			spin.put(BAN_BAL_TRANS_OP_TYPE_CODE, inBag.get(BAN_BAL_TRANS_OP_TYPE_CODE).toString());
			spin.put(BAN_REMOVE_EXPLANATION, inBag.get(BAN_REMOVE_EXPLANATION).toString());
			spin.put(ORDER_INDEX, 0);

			ServiceExecuter.execute(spin);

			createScreenMessage(outBag, "İşleminiz IY15 Yasak Kaldırma-Onay ekranında onaya düşmüştür.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Calls service named EXCHANGEBAN_REMOVE_EXCHANGE_BAN_ENTRY ExchageBanUpdate entry for creating an exchBanRemoveEntry
	 * 
	 * @param CSBag put nothing to CSBag
	 * @return CSBag use
	 * @author otortop
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY14AU_GET_BANNED_BALANCE_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY14AU_GET_BANNED_BALANCE_DETAIL)
 public static CSBag getBannedBalanceDetailByRegistryNo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String regNo = inBag.get(REGISTRY_NO).toString();
			String regNoOid = ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNO(regNo).getAsString(INV_OID);
			SP spBannableList = ExchangeBanUtil.getDefinedSecClassSP("EXCH_BAN_SUM_OF_BANNABLE_SEC_CLASS_CODES", "3"); // yasaklanabilecek
																														// kıymet
																														// sınıfları
			SP spBal = ExchangeBanUtil.call_INSTRUCTION_GET_BALANCE_BY_REG_NO(regNoOid, spBannableList);
			int index = 0;
			for (int i = 0; i < spBal.getSize("BALANCE"); i++) {
				if (!spBal.getAsString("BALANCE", i, "BALANCE").equals("0")
						&& !REHIN_ALINAN_KIYMETLER.equals(spBal.getAsString("BALANCE", i, "SUB_ACC_CODE"))) {
					outBag.put("BANNED_BALANCE", index, "MBR_ID", spBal.getAsString("BALANCE", i, "MBR_ID"));
					outBag.put("BANNED_BALANCE", index, "ACC_NO", spBal.getAsString("BALANCE", i, "ACC_NO"));
					outBag.put("BANNED_BALANCE", index, "SUB_ACC_CODE", spBal.getAsString("BALANCE", i, "SUB_ACC_CODE"));
					outBag.put("BANNED_BALANCE", index, "MIC", spBal.getAsString("BALANCE", i, "MIC"));
					outBag.put("BANNED_BALANCE", index, "ISIN", spBal.getAsString("BALANCE", i, "ISIN"));
					outBag.put("BANNED_BALANCE", index, "ADD_DEF_CODE", spBal.getAsString("BALANCE", i, "ADD_DEF_CODE"));
					outBag.put("BANNED_BALANCE", index, "BALANCE", spBal.getAsString("BALANCE", i, "BALANCE"));
					index++;
				}
			}
			SP spRtBal = ExchangeBanUtil.call_COLLATERAL_GET_RTBALANCE_BY_REG_NO(regNo);
			for (int i = 0; i < spRtBal.getSize("BALANCE"); i++) {
				if (!spRtBal.getAsString("BALANCE", i, "BALANCE").equals("0")
						&& !REHIN_VERILEN_KIYMETLER.equals(spRtBal.getAsString("BALANCE", i, "SUB_ACC_CODE"))) {
					outBag.put("BANNED_BALANCE", index, "MBR_ID", spRtBal.getAsString("BALANCE", i, "RCV_MBR_ID"));
					outBag.put("BANNED_BALANCE", index, "ACC_NO", spRtBal.getAsString("BALANCE", i, "RCV_ACC_NO"));
					outBag.put("BANNED_BALANCE", index, "SUB_ACC_CODE", spRtBal.getAsString("BALANCE", i, "SUB_ACC_CODE"));
					outBag.put("BANNED_BALANCE", index, "MIC", spRtBal.getAsString("BALANCE", i, "MIC"));
					outBag.put("BANNED_BALANCE", index, "ISIN", spRtBal.getAsString("BALANCE", i, "ISIN"));
					outBag.put("BANNED_BALANCE", index, "ADD_DEF_CODE", spRtBal.getAsString("BALANCE", i, "ADD_DEF_CODE"));
					outBag.put("BANNED_BALANCE", index, "BALANCE", spRtBal.getAsString("BALANCE", i, "BALANCE"));
					index++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}
}
