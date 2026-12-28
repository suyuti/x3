/*
 * Created on Jul 29, 2004
 *
 */
package tr.com.mkk.ksp.income.presentation.aurora;

import java.util.Iterator;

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
import tr.com.mkk.ksp.income.GE18;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeExemptAcc;

/**
 * Gelirden Bağışık Hesap Tanımlama Ekranı
 * 
 * @author ergül
 */
public class GE18AU extends AuroraScreenUI {

	/**
	 * MKK_INCOME_BRING_MBR_INCOME_ACC_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_BRING_MBR_INCOME_ACC_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_BRING_MBR_INCOME_ACC_LIST)
 public static CSBag bringMbrIncomeAccList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {

			String sqlStr = "select iea from IncomeExemptAcc iea, Member as mbr, "
					+ "AccsInMbr as accinmbr, IncomeDef as indef "
					+ "where iea.incCodeOid = indef.objid "
					+ "and iea.csdAccIdOid = accinmbr.account "
					+ "and accinmbr.memberByMbrIdOid = mbr.objid ";
			if (inBag.existsBagKey("INCOME_CODE")
					&& !(inBag.get("INCOME_CODE").toString().equals("") || inBag.get("INCOME_CODE").toString().equals("0")))
				sqlStr += "and indef.objid = :incomeObjid ";
			if (inBag.existsBagKey("MBR_CODE") && !inBag.get("MBR_CODE").toString().equals(""))
				sqlStr += "and mbr.mbrId = :mbrCode ";
			if (inBag.existsBagKey("ACC_NO") && !inBag.get("ACC_NO").toString().equals(""))
				sqlStr += "and accinmbr.mbrAccNo = :accNo ";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sqlStr);
			if (inBag.existsBagKey("INCOME_CODE")
					&& !(inBag.get("INCOME_CODE").toString().equals("") || inBag.get("INCOME_CODE").toString().equals("0")))
				query.setParameter("incomeObjid", inBag.get("INCOME_CODE").toString());
			if (inBag.existsBagKey("MBR_CODE") && !inBag.get("MBR_CODE").toString().equals(""))
				query.setParameter("mbrCode", inBag.get("MBR_CODE").toString());
			if (inBag.existsBagKey("ACC_NO") && !inBag.get("ACC_NO").toString().equals(""))
				query.setParameter("accNo", inBag.get("ACC_NO").toString());

			Iterator it = query.iterate();
			int index = 0;
			while (it.hasNext()) {
				IncomeExemptAcc iea = (IncomeExemptAcc) it.next();
				String mbrOid = IncomeUtil.getMbrOid(iea.getCsdAccIdOid().toString());
				outBag.put("TABLE", index, "OID", iea.getObjid());
				if (iea.getIncCodeOid() != null && !iea.getIncCodeOid().equals("")) {
					outBag.put("TABLE", index, "INCOME_CODE", IncomeUtil.getIncomeDefCode(iea.getIncCodeOid().toString()) +
							"-" + IncomeUtil.getIncomeDefDesc(iea.getIncCodeOid().toString()));
					outBag.put("TABLE", index, "INCOME_CODE_OID", iea.getIncCodeOid());
				}
				else {
					outBag.put("TABLE", index, "INCOME_CODE", "H-Hepsi");
					outBag.put("TABLE", index, "INCOME_CODE_OID", "0");
				}
				outBag.put("TABLE", index, "MBR_ID", IncomeUtil.getMbrId(iea.getCsdAccIdOid().toString()));

				String mbrOidTitle = "";
				SP mbrOidTitleSP = IncomeUtil.call_ACCOUNT_GET_MEMBER("", mbrOid);
				if (mbrOidTitleSP.existsKey("MBR_TITLE"))
					mbrOidTitle = mbrOidTitleSP.getAsString("MBR_TITLE");

				outBag.put("TABLE", index, "MBR_TITLE", mbrOidTitle);
				outBag.put("TABLE", index, "ACC_NO", IncomeUtil.getMbrAccNo(iea.getCsdAccIdOid().toString()));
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
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_SAVE_MBR_INCOME_ACC)
 public static CSBag saveMbrIncomeAcc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {

			SP spMessage = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, GE18.PURPOSE_NEW);
			spIn.putAll(spMessage);
			if (inBag.get("INCOME_CODE").toString().equals("0")) {
				SP incomeSp = IncomeUtil.getAllIncomeDefOid();
				for (int i = 0; i < incomeSp.getSize("LIST"); i++) {
					spIn.put("INCOME_CODE", incomeSp.get("LIST", i, "INCOME_DEF_OID"));
					GE18.saveMbrIncomeAcc(spIn);
				}
			}
			else {
				GE18.saveMbrIncomeAcc(spIn);
			}
			createSuccessScreenMessage(outBag, spMessage.getAsString("MESSAGE_ID"));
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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_DELETE_MBR_INCOME_ACC)
 public static CSBag deleteMbrIncomeAcc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {
			SP spMessage = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, GE18.PURPOSE_DELETE);
			spIn.putAll(spMessage);
			GE18.deleteMbrIncomeAcc(spIn);
			createSuccessScreenMessage(outBag, spMessage.getAsString("MESSAGE_ID"));
		}
		catch (KSPException e) {
			handleException(e);
		}
		return outBag;
	}

}
