/*
 * Created on Jul 28, 2004
 *
 */
package tr.com.mkk.ksp.income.presentation.aurora;

import java.util.List;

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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.GE14;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeExemptAccClass;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Gelirden bağışık hesap sınıfı tanımlama ekranı
 */
public class GE14AU extends AuroraScreenUI {

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_BRING_INCOME_EXEMPT_ACC_CLASS_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_BRING_INCOME_EXEMPT_ACC_CLASS_LIST)
 public static CSBag bringIncomeExemptAccClassList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			String sqlStr = "select ieac from IncomeExemptAccClass as ieac,AccountClass ac, "
					+ "IncomeDef as indef "
					+ "where ieac.incomeDefOid = indef.objid "
					+ "and ieac.accClassOid = ac.objid ";
			if (inBag.existsBagKey("INCOME_CODE")
					&& !(inBag.get("INCOME_CODE").toString().equals("") || inBag.get("INCOME_CODE").toString().equals("0")))
				sqlStr += "and indef.objid = :incomeObjid ";
			if (inBag.existsBagKey("ACC_CLASS") && !inBag.get("ACC_CLASS").toString().equals(""))
				sqlStr += "and ac.accClass = :accClass ";

			sqlStr += "order by ac.accClassDesc ";

			session = HibernateUtil.getSession();
			Query<IncomeExemptAccClass> query = session.createQuery(sqlStr);
			if (inBag.existsBagKey("INCOME_CODE") && !(inBag.get("INCOME_CODE").toString().equals("") || inBag.get("INCOME_CODE").toString().equals("0")))
				query.setParameter("incomeObjid", inBag.get("INCOME_CODE").toString());
			if (inBag.existsBagKey("ACC_CLASS") && !inBag.get("ACC_CLASS").toString().equals(""))
				query.setParameter("accClass", inBag.get("ACC_CLASS").toString());

			
			int index = 0;
			for (IncomeExemptAccClass ieac : query.list()) {
				String incomeDefOid = "";
				String incomeCode = "";
				String incomeDesc = "";
				incomeDefOid = ieac.getIncomeDefOid();
				if (incomeDefOid != null) {
					if (incomeDefOid.equals("0")) {
						incomeCode = "H"; 
						incomeDesc = "Hepsi";
					}
					else
						try {
							Query<IncomeDef> incomeDefQuery = session.createQuery("select id from IncomeDef as id where id.objid=:incomeDefOid");
							incomeDefQuery.setParameter("incomeDefOid", incomeDefOid.toString());
							List<IncomeDef> incomeDefList = incomeDefQuery.list();
							for (IncomeDef incomeDef : incomeDefList) {
								incomeCode = incomeDef.getIncomeCode().toString();
								incomeDesc = incomeDef.getIncomeDesc().toString();
							}
		
						}
						catch (Exception e) {
							MkkLogger.log(MkkLevel.WARN, null, e);
						}
				}

				outBag.put("TABLE", index, "INCOME_EXP", incomeCode + "-" + incomeDesc);
				outBag.put("TABLE", index, "ACC_CLASS", IncomeUtil.getAccClassExp(ieac.getAccClassOid()));
				outBag.put("TABLE", index, "ACC_CLASS_CODE", IncomeUtil.getAccClassCode(ieac.getAccClassOid()));
				outBag.put("TABLE", index, "OID", ieac.getObjid());
				outBag.put("TABLE", index, "INC_DEF_OID", incomeDefOid); 
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_SAVE_INCOME_EXEMPT_ACC_CLASS)
 public static CSBag saveIncomeExemptAccClass(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {
			if (inBag.get("INCOME_DEF_OID") == null || inBag.get("INCOME_DEF_OID").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Gelir Kodu alanı boş bırakılamaz");
			if (inBag.get("ACC_CLASS") == null || inBag.get("ACC_CLASS").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Hesap Sınıfı alanı boş bırakılamaz");

			SP spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, GE14.PURPOSE_NEW);
			spIn.putAll(spOut);
			if (inBag.get("INCOME_DEF_OID").toString().equals("0")) {
				SP incomeSp = IncomeUtil.getAllIncomeDefOid();
				for (int i = 0; i < incomeSp.getSize("LIST"); i++) {
					spIn.put("INCOME_DEF_OID", incomeSp.get("LIST", i, "INCOME_DEF_OID"));
					GE14.saveIncomeExemptAccClass(spIn);
				}
			}
			else {
				GE14.saveIncomeExemptAccClass(spIn);
			}

			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		catch (KSPException e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_DELETE_INCOME_EXEMPT_ACC_CLASS)
 public static CSBag deleteIncomeExemptAccClass(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {
			SP spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, GE14.PURPOSE_DELETE);
			spIn.putAll(spOut);
			GE14.deleteIncomeExemptAccClass(spIn);
			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;
	}
}
