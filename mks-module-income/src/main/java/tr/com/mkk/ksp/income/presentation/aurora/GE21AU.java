/*
 * Created on Jul 26, 2004
 *
 */
package tr.com.mkk.ksp.income.presentation.aurora;

import java.util.Iterator;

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
import tr.com.mkk.ksp.income.orm.IncomeSegDetailEntry;
import tr.com.mkk.ksp.income.orm.IncomeSegmentEntry;

/**
 * Gelir Dilimleri Bakımı Ekranı
 */
public class GE21AU extends AuroraScreenUI {
	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.GE21AU_GET_SEGMENT_ENTRY_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_GE21AU_GET_SEGMENT_ENTRY_DETAIL)
 public static CSBag getSegmentEntryList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		String opStat = inBag.get("PROCESS").toString();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select incseg from IncomeSegmentEntry as incseg where incseg.opStat =:opStat order by incseg.segmentCode ");
			query.setParameter("opStat", opStat);
			Iterator it = query.iterate();
			int index = 1;
			while (it.hasNext()) {
				IncomeSegmentEntry incomeSegment = (IncomeSegmentEntry) it.next();
				String currCodeOid = incomeSegment.getCurrCodeOid();

				outBag.put("TABLE", index, "OID", incomeSegment.getObjid());
				outBag.put("TABLE", index, "SEGMENT_CODE", incomeSegment.getSegmentCode());
				outBag.put("TABLE", index, "SEGMENT_DESC", incomeSegment.getSegmentDesc());
				outBag.put("TABLE", index, "CURR_CODE", IncomeUtil.getCurrCode(currCodeOid));
				outBag.put("TABLE", index, "CURR_DESC", IncomeUtil.getCurrDesc(currCodeOid));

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
	@AuroraService(serviceName = AuroraServiceEnum.GE21AU_GET_SEGMENT_ENTRY_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_GE21AU_GET_SEGMENT_ENTRY_INFO)
 public static CSBag getSegmentEntryInfo(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		String segmentOid = inBag.get("SEGMENT_OID").toString();

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session
					.createQuery("select isd from IncomeSegDetailEntry as isd where isd.incomeSegOid=:incomeSegOid order by isd.levelIndex ");
			query.setParameter("incomeSegOid", segmentOid);
			Iterator it = query.iterate();

			int index = 0;
			while (it.hasNext()) {
				IncomeSegDetailEntry isd = (IncomeSegDetailEntry) it.next();
				outBag.put("TABLE", index, "START_VALUE", isd.getStartValue().toString());
				outBag.put("TABLE", index, "END_VALUE", isd.getEndValue().toString());
				outBag.put("TABLE", index, "INCOME_RATIO", isd.getIncRatio().toString());
				outBag.put("TABLE", index, "INCOME_VALUE", isd.getIncAmount().toString());
				outBag.put("TABLE", index, "SEG_ADD_VALUE", isd.getSegAddAmount().toString());
				outBag.put("TABLE", index, "SEG_MIN_VALUE", isd.getMinValue().toString());
				outBag.put("TABLE", index, "SEG_MAX_VALUE", isd.getMaxAmount().toString());
				outBag.put("TABLE", index, "LEVEL_INDEX", isd.getLevelIndex().toString());
				outBag.put("TABLE", index, "OID", isd.getObjid());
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
	@AuroraService(serviceName = AuroraServiceEnum.GE21AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String purpose = "";
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {
			String processType = inBag.get("PROCESS_TYPE").toString();
			if (StringUtils.equals(processType, IncomeConstants.PROCESS_APPROVE))
				purpose = IncomeConstants.PURPOSE_APPROVE_SEGMENT;
			else if (StringUtils.equals(processType, IncomeConstants.PROCESS_CANCEL))
				purpose = IncomeConstants.PURPOSE_CANCEL_SEGMENT;
			SP spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, purpose);
			spIn.putAll(spOut);
			spIn.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spIn.put("SENDER_MEMBER", "MKK");
			spIn.put("TYPE", KSPConstants.GELIR_ISLEMLERI);
			spIn.put("PURPOSE", purpose);
			if (StringUtils.equals(processType, IncomeConstants.PROCESS_APPROVE))
				spIn.setServiceName(MksServiceEnum.INCOME_APPROVE_SEGMENT_PROCESS);
			else if (StringUtils.equals(processType, IncomeConstants.PROCESS_CANCEL))
				spIn.setServiceName(MksServiceEnum.INCOME_CANCEL_SEGMENT_PROCESS);
			ServiceExecuter.execute(spIn);
			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
