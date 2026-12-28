/*
 * Created on Jul 28, 2004
 *
 */
package tr.com.mkk.ksp.income.presentation.aurora;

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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.GE16;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeExemptIsinMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Gelirden Bağışık Kıymet Tanımlama Ekranı
 */
public class GE16AU extends AuroraScreenUI {

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_BRING_INCOME_EXEMPT_ISINMIC_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_BRING_INCOME_EXEMPT_ISINMIC_LIST)
	public static CSBag bringIncomeExemptIsinMicList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {

			String sqlStr = "select ieim from IncomeExemptIsinMic as ieim, "
					+ "IncomeDef as indef, IsinsMic as isinmic, Isin as isin, Mic as mic "
					+ "where ieim.incomeDefOid = indef.objid "
					+ "and ieim.isinMicOid = isinmic.objid "
					+ "and isinmic.isin = isin.objid "
					+ "and isinmic.mic = mic.objid ";
			if (inBag.existsBagKey("INCOME_CODE")
					&& !(inBag.get("INCOME_CODE").toString().equals("") || inBag.get("INCOME_CODE").toString().equals("0")))
				sqlStr += "and indef.objid = :incomeObjid ";
			if (inBag.existsBagKey("MIC_CODE") && !inBag.get("MIC_CODE").toString().equals(""))
				sqlStr += "and mic.mic = :micCode ";
			if (inBag.existsBagKey("ISIN_CODE") && !inBag.get("ISIN_CODE").toString().equals(""))
				sqlStr += "and isin.isin = :isinCode ";
			if (inBag.existsBagKey("ADD_CODE") && !inBag.get("ADD_CODE").toString().equals(""))
				sqlStr += "and ieim.openCloseFlag = :addCode ";

			sqlStr += "order by isin.isin ";

			session = HibernateUtil.getSession();
			Query<IncomeExemptIsinMic> query = session.createQuery(sqlStr);
			if (inBag.existsBagKey("INCOME_CODE")
					&& !(inBag.get("INCOME_CODE").toString().equals("") || inBag.get("INCOME_CODE").toString().equals("0")))
				query.setParameter("incomeObjid", inBag.get("INCOME_CODE").toString());
			if (inBag.existsBagKey("MIC_CODE") && !inBag.get("MIC_CODE").toString().equals(""))
				query.setParameter("micCode", inBag.get("MIC_CODE").toString());
			if (inBag.existsBagKey("ISIN_CODE") && !inBag.get("ISIN_CODE").toString().equals(""))
				query.setParameter("isinCode", inBag.get("ISIN_CODE").toString());
			if (inBag.existsBagKey("ADD_CODE") && !inBag.get("ADD_CODE").toString().equals(""))
				query.setParameter("addCode", inBag.get("ADD_CODE").toString());
			
			int index = 0;
			
			for (IncomeExemptIsinMic ieim : query.list()) {
				String incomeDefOid = ieim.getIncomeDefOid();
				String incomeCode = "";
				String incomeDesc = "";
				
				if (incomeDefOid != null) {
					if (incomeDefOid.equals("0")) {
						incomeCode = "H"; // By Bekir Ziya Karaçöl
						incomeDesc = "Hepsi"; // By Bekir Ziya Karaçöl
					}
					else
						try {
							IncomeDef incomeDef = session.get(IncomeDef.class, incomeDefOid);

							incomeCode = incomeDef.getIncomeCode();
							incomeDesc = incomeDef.getIncomeDesc();
						}
						catch (Exception e) {
							MkkLogger.log(MkkLevel.WARN, null, e);
						}
				}

				outBag.put("TABLE", index, "INCOME_EXP", incomeCode + "-" + incomeDesc);
				outBag.put("TABLE", index, "ISIN_MIC", IncomeUtil.getMicFromIsinMicOid(ieim.getIsinMicOid()) + "-" + IncomeUtil.getIsinFromIsinMicOid(ieim.getIsinMicOid()));
				outBag.put("TABLE", index, "OID", ieim.getObjid());
				outBag.put("TABLE", index, "INC_DEF_OID", incomeDefOid);
				outBag.put("TABLE", index, "MIC", IncomeUtil.getMicFromIsinMicOid(ieim.getIsinMicOid()));
				outBag.put("TABLE", index, "ISIN", IncomeUtil.getIsinFromIsinMicOid(ieim.getIsinMicOid()));
				outBag.put("TABLE", index, "OPEN_CLOSE_FLAG", ieim.getOpenCloseFlag());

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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_SAVE_INCOME_EXEMPT_ISINMIC)
 public static CSBag saveIncomeExemptIsinMic(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {
			if (inBag.get("OPEN_CLOSE_FLAG") == null || inBag.get("OPEN_CLOSE_FLAG").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Ek Tanım alanı boş bırakılamaz");
			SP spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, GE16.PURPOSE_NEW);
			spIn.putAll(spOut);
			if (inBag.get("INCOME_DEF_OID").toString().equals("0")) {
				SP incomeSp = IncomeUtil.getAllIncomeDefOid();
				for (int i = 0; i < incomeSp.getSize("LIST"); i++) {
					spIn.put("INCOME_DEF_OID", incomeSp.get("LIST", i, "INCOME_DEF_OID"));
					GE16.saveIncomeExemptIsinMic(spIn);
				}
			}
			else {
				GE16.saveIncomeExemptIsinMic(spIn);
			}

			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_DELETE_INCOME_EXEMPT_ISINMIC)
 public static CSBag deleteIncomeExemptIsinMic(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {
			SP spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, GE16.PURPOSE_DELETE);
			spIn.putAll(spOut);
			GE16.deleteIncomeExemptIsinMic(spIn);
			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
