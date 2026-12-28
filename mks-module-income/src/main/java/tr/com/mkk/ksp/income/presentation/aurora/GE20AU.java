/*
 * Created on Jul 26, 2004
 *
 */
package tr.com.mkk.ksp.income.presentation.aurora;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.income.GE20;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeSegDetail;
import tr.com.mkk.ksp.income.orm.IncomeSegment;

/**
 * Gelir Dilimleri Bakımı Ekranı
 */
public class GE20AU extends AuroraScreenUI {
	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_BRING_SEGMENT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_BRING_SEGMENT_LIST)
 public static CSBag bringSegmentList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select incseg from IncomeSegment as incseg order by incseg.segmentCode ");
			Iterator it = query.iterate();

			int index = 1;
			while (it.hasNext()) {
				IncomeSegment incomeSegment = (IncomeSegment) it.next();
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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_BRING_SEGMENT_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_BRING_SEGMENT_INFO)
 public static CSBag bringSegmentInfo(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		String segmentOid = inBag.get("SEGMENT_OID").toString();

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select isd from IncomeSegDetail as isd where isd.incomeSegOid=:incomeSegOid order by isd.levelIndex ");
			query.setParameter("incomeSegOid", segmentOid);
			Iterator it = query.iterate();

			int index = 0;
			while (it.hasNext()) {
				IncomeSegDetail isd = (IncomeSegDetail) it.next();
				outBag.put("TABLE", index, "START_VALUE", isd.getStartValue().toString());
				outBag.put("TABLE", index, "END_VALUE", isd.getEndValue().toString());
				outBag.put("TABLE", index, "INCOME_RATIO", isd.getIncomeRatio().toString());
				outBag.put("TABLE", index, "INCOME_VALUE", isd.getIncomeAmount().toString());
				outBag.put("TABLE", index, "SEG_ADD_VALUE", isd.getSegAddAmount().toString());
				outBag.put("TABLE", index, "SEG_MIN_VALUE", isd.getMinAmount().toString());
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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_SAVE_SEGMENT)
 public static CSBag saveSegment(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {

			SP spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.PURPOSE_NEW_SEGMENT);
			spIn.putAll(spOut);
			spIn.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spIn.put("SENDER_MEMBER", "MKK");
			spIn.put("TYPE", KSPConstants.GELIR_ISLEMLERI);
			spIn.put("PURPOSE", IncomeConstants.PURPOSE_NEW_SEGMENT);
			GE20.saveSegment(spIn);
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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_UPDATE_SEGMENT)
 public static CSBag updateSegment(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {

			SP spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.PURPOSE_UPDATE_SEGMENT);
			spIn.putAll(spOut);
			spIn.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spIn.put("SENDER_MEMBER", "MKK");
			spIn.put("TYPE", KSPConstants.GELIR_ISLEMLERI);
			spIn.put("PURPOSE", IncomeConstants.PURPOSE_UPDATE_SEGMENT);
			GE20.updateSegment(spIn);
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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_DELETE_SEGMENT)
 public static CSBag deleteSegment(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {
			SP spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.PURPOSE_DELETE_SEGMENT);
			spIn.putAll(spOut);
			spIn.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spIn.put("SENDER_MEMBER", "MKK");
			spIn.put("TYPE", KSPConstants.GELIR_ISLEMLERI);
			spIn.put("PURPOSE", IncomeConstants.PURPOSE_DELETE_SEGMENT);
			GE20.deleteSegment(spIn);
			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		catch (KSPException e) {
			handleException(e);
		}
		return outBag;
	}
}
