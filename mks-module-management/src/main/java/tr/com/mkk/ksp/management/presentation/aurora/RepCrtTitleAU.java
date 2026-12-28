/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.orm.RepCriteriaTitle;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author mdemir
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RepCrtTitleAU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	private static final String MSG_PURPOSE_UPDATE = "REP_UPDATE_REP_CRITERIA_TITLE";
	private static final String MSG_PURPOSE_ADD = "REP_ADD_REP_CRITERIA_TITLE";
	private static final String MSG_PURPOSE_DELETE = "REP_DELETE_REP_CRITERIA_TITLE";

	/**
	 * Rep_Field_Titles tablosundaki rapor alan başlığı tanımlamalarını döndürür
	 * 
	 * @param inBag input: - serviceName: MKK_COMMON_GET_REP_CRITERIA_TITLES
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_REP_CRITERIA_TITLES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_REP_CRITERIA_TITLES)
	public static CSBag getRepCriteriaTitles(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select rct from RepCriteriaTitle rct " +
					"order by rct.criteriaName ");

			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				RepCriteriaTitle rct = (RepCriteriaTitle) list.get(i);
				outBag.put("REP_CRITERIA_TABLE", i, "OBJID", rct.getObjid());
				outBag.put("REP_CRITERIA_TABLE", i, "CRITERIA_NAME", rct.getCriteriaName());
				outBag.put("REP_CRITERIA_TABLE", i, "CRITERIA_DESC", rct.getCriteriaDesc());
				String ignoreVal = "Y".equals(rct.getIgnore()) ? "1" : "0";
				outBag.put("REP_CRITERIA_TABLE", i, "IGNORE", ignoreVal);
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Rep_Criteria_Titles tablosundaki rapor alan başlığı tanımlama kaydını günceller
	 * 
	 * @param inBag serviceName: MKK_COMMON_UPDATE_REP_CRITERIA_TITLE
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_UPDATE_REP_CRITERIA_TITLE)
	public static CSBag updateRepCriteriaTitle(CSBag inBag) throws CSException {

		SP spUpdate;
		CSBag outBag = new CSBag();

		try {
			if (!(inBag.existsBagKey("IS_ONLINE") || inBag.existsBagKey("IS_POST_DATED_REPORT_EXECUTION"))) {
				inBag.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
				inBag.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			}

			spUpdate = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_UPDATE);

			String userType = spUpdate.get("SENDER_TYPE").toString();
			if (!userType.equals(MKK_KULLANICISI)) {
				throw new KSPException(YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır.");
			}

			// İlgili alan kontrolleri yapılır
			validateCSBag(inBag);

			spUpdate.put("OBJID", inBag.get("OBJID").toString());
			spUpdate.put("CRITERIA_NAME", inBag.get("CRITERIA_NAME").toString());
			spUpdate.put("CRITERIA_DESC", inBag.get("CRITERIA_DESC").toString());
			spUpdate.put("IGNORE", inBag.get("IGNORE").toString());
			spUpdate.setServiceName(MksServiceEnum.COMMON_UPDATE_REP_CRITERIA_TITLE);
			ServiceExecuter.execute(spUpdate);

			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Rep_Criteria_Titles tablosuna rapor alan başlığı tanımlama kaydı ekler
	 * 
	 * @param inBag serviceName: MKK_COMMON_ADD_REP_CRITERIA_TITLE
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_ADD_REP_CRITERIA_TITLE)
	public static CSBag addRepCriteriaTitle(CSBag inBag) throws CSException {

		SP spAdd;
		CSBag outBag = new CSBag();

		try {
			if (!(inBag.existsBagKey("IS_ONLINE") || inBag.existsBagKey("IS_POST_DATED_REPORT_EXECUTION"))) {
				inBag.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
				inBag.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			}

			spAdd = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_ADD);

			String userType = spAdd.get("SENDER_TYPE").toString();
			if (!userType.equals(MKK_KULLANICISI)) {
				throw new KSPException(YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır.");
			}

			// İlgili alan kontrolleri yapılır
			validateCSBag(inBag);

			spAdd.put("CRITERIA_NAME", inBag.get("CRITERIA_NAME").toString());
			spAdd.put("CRITERIA_DESC", inBag.get("CRITERIA_DESC").toString());
			spAdd.put("IGNORE", inBag.get("IGNORE").toString());
			spAdd.setServiceName(MksServiceEnum.COMMON_ADD_REP_CRITERIA_TITLE);
			ServiceExecuter.execute(spAdd);

			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Rep_Criteria_Titles tablosundaki rapor alan başlığı tanımlama kaydı siler
	 * 
	 * @param inBag serviceName: MKK_COMMON_DELETE_REP_CRITERIA_TITLE
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_DELETE_REP_CRITERIA_TITLE)
	public static CSBag deleteRepCriteriaTitle(CSBag inBag) throws CSException {

		SP spDelete;
		CSBag outBag = new CSBag();

		try {
			if (!(inBag.existsBagKey("IS_ONLINE") || inBag.existsBagKey("IS_POST_DATED_REPORT_EXECUTION"))) {
				inBag.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
				inBag.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			}

			spDelete = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_DELETE);

			String userType = spDelete.get("SENDER_TYPE").toString();
			if (!userType.equals(MKK_KULLANICISI)) {
				throw new KSPException(YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır.");
			}

			spDelete.put("OBJID", inBag.get("OBJID").toString());
			spDelete.setServiceName(MksServiceEnum.COMMON_DELETE_REP_CRITERIA_TITLE);
			ServiceExecuter.execute(spDelete);

			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static void validateCSBag(CSBag inBag) throws CSException {

		if (inBag.existsBagKey("CRITERIA_NAME") && (null == inBag.get("CRITERIA_NAME") || "".equals(inBag.get("CRITERIA_NAME").toString())))
			ExceptionHandler.throwCSException("Kriter Adı alanı boş girilemez");

	}

}
