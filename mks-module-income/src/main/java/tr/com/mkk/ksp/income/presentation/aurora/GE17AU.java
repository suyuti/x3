package tr.com.mkk.ksp.income.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeExemptSecType;
import tr.com.mkk.ksp.income.orm.IncomeExemptSecTypeEntry;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecType;

public class GE17AU extends AuroraScreenUI {

	/**
	 * *Kıymet tipine göre isinları listeler
	 * 
	 * @servicename MKK_INCOME_LOAD_ISINS
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_LOAD_ISINS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_LOAD_ISINS)
 public static CSBag loadIsıns(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select im " +
					" from IsinsMic im " +
					" where  im.isin.detClassCode  = :secTypeCode");
			query.setParameter("secTypeCode", inBag.get("SEC_TYPE").toString());
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				IsinsMic im = (IsinsMic) list.get(i);
				outBag.put("TABLE", i, "OBJID", im.getObjid());
				outBag.put("TABLE", i, "ISIN", im.getIsin().getIsin());
				outBag.put("TABLE", i, "ISIN_DESC", im.getIsin().getIsinDesc());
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
	 * *Kıymet tipine göre isinları listeler
	 * 
	 * @servicename GE17_LOAD_INCOME_EXEMPT_SEC_TYPES
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.GE17_LOAD_INCOME_EXEMPT_SEC_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_GE17_LOAD_INCOME_EXEMPT_SEC_TYPES)
 public static CSBag loadIncomeExemtSecTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String secType = inBag.get("SEC_TYPE").toString();
		String incCode = inBag.get("INCOME_CODE").toString();
		try {
			session = HibernateUtil.getSession();

			String str = ("select iest from IncomeExemptSecType iest where 1=1 ");

			if (StringUtils.isNotEmpty(secType))
				str += " and iest.secTypeOid = :secTypeOid";

			if (StringUtils.isNotEmpty(incCode) && !StringUtils.equals(incCode, IncomeConstants.HEPSI))
				str += " and iest.incomeDefOid = :incomeDefOid";
			Query<?> query = session.createQuery(str);
			if (StringUtils.isNotEmpty(secType)) {
				SP control = new SP();
				control.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
				control.put("SEC_CODE", inBag.get("SEC_TYPE").toString());
				control = ServiceExecuter.execute(control);
				query.setParameter("secTypeOid", control.getAsString("SEC_TYPE_OID").toString());
			}

			if (StringUtils.isNotEmpty(incCode) && !StringUtils.equals(incCode, IncomeConstants.HEPSI))
				query.setParameter("incomeDefOid", IncomeUtil.getIncomeDefOid(inBag.get("INCOME_CODE").toString()));

			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				IncomeExemptSecType iest = (IncomeExemptSecType) list.get(i);
				outBag.put("DELETED_TABLE", i, "OBJID", iest.getObjid());
				IsinsMic im = session.get(IsinsMic.class, iest.getIsinMicOid());
				outBag.put("DELETED_TABLE", i, "ISIN", im.getIsin().getIsin());
				SecType st = session.get(SecType.class, iest.getSecTypeOid());
				outBag.put("DELETED_TABLE", i, "SEC_TYPE", st.getSecTypeCode());
				IncomeDef id = session.get(IncomeDef.class, iest.getIncomeDefOid());
				outBag.put("DELETED_TABLE", i, "INCOME_CODE", id.getIncomeCode());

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
	 * Gelir - talimat kodu bağlntı ekleme işlevini karşılar.
	 * 
	 * @servicename GE17_PROCESS
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.GE17_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String purpose = "";
		try {
			if (StringUtils.equals(inBag.get("PROCESS_TYPE").toString(), "I"))
				purpose = IncomeConstants.GE17_NEW_INCOME_EXEMPT_SECTYPE;
			else
				purpose = IncomeConstants.GE17_DELETE_INCOME_EXEMPT_SECTYPE;
			SP spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, purpose);
			spOut.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spOut.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spOut.put("TYPE", KSPConstants.GELIR_ISLEMLERI);
			spOut.put("PURPOSE", purpose);
			if (StringUtils.equals(inBag.get("PROCESS_TYPE").toString(), "I")) {
				spOut.put("SEC_TYPE", inBag.get("SEC_TYPE").toString().trim());
				if (inBag.get("INCOME_CODE").toString().equals("0")) {
					SP incomeSp = IncomeUtil.getAllIncomeDefOid();
					for (int k = 0; k < incomeSp.getSize("LIST"); k++) {
						spOut.put("INCOME_CODE", incomeSp.get("LIST", k, "INCOME_DEF_OID"));
						for (int i = 0; i < inBag.getSize("TABLE"); i++) {
							if (inBag.get("TABLE", i, "CHECK").toString().equals("1")) {
								spOut.put("ISIN_MIC_OID", inBag.get("TABLE", i, "OBJID").toString());
								spOut.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
								spOut.setServiceName(MksServiceEnum.SERVICE_ADD_INCOMEDEF_SEC_TYPE);
								ServiceExecuter.executeInNewTx(spOut);
							}
						}
					}
				}
				else {
					spOut.put("INCOME_CODE", inBag.get("INCOME_CODE").toString().trim());
					for (int i = 0; i < inBag.getSize("TABLE"); i++) {
						if (inBag.get("TABLE", i, "CHECK").toString().equals("1")) {
							spOut.put("ISIN_MIC_OID", inBag.get("TABLE", i, "OBJID").toString());
							spOut.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
							spOut.setServiceName(MksServiceEnum.SERVICE_ADD_INCOMEDEF_SEC_TYPE);
							ServiceExecuter.executeInNewTx(spOut);
						}
					}
				}
			}
			else {
				for (int i = 0; i < inBag.getSize("DELETED_TABLE"); i++) {
					if (inBag.get("DELETED_TABLE", i, "SELECTION").toString().equals("1")) {
						spOut.put("OBJID", inBag.get("DELETED_TABLE", i, "OBJID").toString());
						spOut.setServiceName(MksServiceEnum.SERVICE_DELETE_INCOMEDEF_SEC_TYPE);
						ServiceExecuter.executeInNewTx(spOut);
					}
				}
			}
			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * *Kıymet tipine göre isinları listeler
	 * 
	 * @servicename GE17_LOAD_INCOME_EXEMPT_SEC_TYPE_ENTRIES
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.GE17_LOAD_INCOME_EXEMPT_SEC_TYPE_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_GE17_LOAD_INCOME_EXEMPT_SEC_TYPE_ENTRIES)
 public static CSBag loadIncomeExemtSecTypeEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String secType = inBag.get("SEC_TYPE").toString();
			String incCode = inBag.get("INCOME_CODE").toString();
			String isin = inBag.get("ISIN").toString();
			String str = ("select iest from IncomeExemptSecTypeEntry iest where iest.opStat = :opStat ");

			if (StringUtils.isNotBlank(secType))
				str += " and iest.secTypeOid = :secTypeOid";
			if (StringUtils.isNotBlank(isin))
				str += " and iest.isinMicOid = :isinMicOid";
			if (StringUtils.isNotEmpty(incCode) && !StringUtils.equals(incCode, IncomeConstants.HEPSI))
				str += " and iest.incomeDefOid = :incomeDefOid";
			Query<?> query = session.createQuery(str);
			query.setParameter("opStat", inBag.get("PROCESS_TYPE").toString());
			if (StringUtils.isNotBlank(secType)) {
				SP control = new SP();
				control.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
				control.put("SEC_CODE", secType);
				control = ServiceExecuter.execute(control);
				query.setParameter("secTypeOid", control.getAsString("SEC_TYPE_OID").toString());
			}
			if (StringUtils.isNotBlank(isin))
				query.setParameter("isinMicOid", IncomeUtil.getIsinMicOid(isin));
			if (StringUtils.isNotEmpty(incCode) && !StringUtils.equals(incCode, IncomeConstants.HEPSI))
				query.setParameter("incomeDefOid", IncomeUtil.getIncomeDefOid(incCode));

			List list = query.list();
			IncomeExemptSecTypeEntry iest = null;
			for (int i = 0; i < list.size(); i++) {
				iest = (IncomeExemptSecTypeEntry) list.get(i);
				outBag.put("DELETED_TABLE", i, "OBJID", iest.getObjid());
				IsinsMic im = session.get(IsinsMic.class, iest.getIsinMicOid());
				outBag.put("DELETED_TABLE", i, "ISIN", im.getIsin().getIsin());
				if (null != iest.getSecTypeOid()) {
					SecType st = session.get(SecType.class, iest.getSecTypeOid());
					outBag.put("DELETED_TABLE", i, "SEC_TYPE", st.getSecTypeCode());
				}
				else
					outBag.put("DELETED_TABLE", i, "SEC_TYPE", "");
				IncomeDef id = session.get(IncomeDef.class, iest.getIncomeDefOid());
				outBag.put("DELETED_TABLE", i, "INCOME_CODE", id.getIncomeCode());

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
	 * Gelir - talimat kodu bağlntı ekleme işlevini karşılar.
	 * 
	 * @servicename GE17_APPROVE
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.GE17_APPROVE)
 public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String purpose = "";
			if (StringUtils.equals(inBag.get("PROCESS").toString(), KSPConstants.OP_STAT_ONAY))
				purpose = IncomeConstants.GE17_APPROVE_INCOME_EXEMPT_SECTYPE;
			else
				purpose = IncomeConstants.GE17_CANCEL_INCOME_EXEMPT_SECTYPE;
			SP spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, purpose);
			spOut.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spOut.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spOut.put("TYPE", KSPConstants.GELIR_ISLEMLERI);
			spOut.put("PURPOSE", purpose);
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECTION").toString().equals("1")) {
					spOut.put("OBJID", inBag.get("TABLE", i, "OBJID").toString());
					spOut.put("PROCESS_TYPE", inBag.get("PROCESS_TYPE").toString());
					if (StringUtils.equals(inBag.get("PROCESS").toString(), KSPConstants.OP_STAT_ONAY))
						spOut.setServiceName(MksServiceEnum.SERVICE_APPROVE_INCOMEDEF_SEC_TYPE);
					else
						spOut.setServiceName(MksServiceEnum.SERVICE_CANCEL_INCOMEDEF_SEC_TYPE);
					ServiceExecuter.executeInNewTx(spOut);
				}
			}

			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}