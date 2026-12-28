/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.ReportUtil;
import tr.com.mkk.ksp.common.report.orm.ReportValidator;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author mdemir
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class ReportValAU extends AuroraScreenUI {

	private static final String MSG_PURPOSE_UPDATE = "REP_UPDATE_REPORT_VALIDATOR";
	private static final String MSG_PURPOSE_ADD = "REP_ADD_REPORT_VALIDATOR";
	private static final String MSG_PURPOSE_DELETE = "REP_DELETE_REPORT_VALIDATOR";

	/**
	 * Report_validators tablosundaki rapor kontrolü tanımlamalarını döndürür
	 * 
	 * @param inBag input: - serviceName: MKK_COMMON_GET_REPORT_VALIDATORS
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_REPORT_VALIDATORS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_REPORT_VALIDATORS)
	public static CSBag getReportValidators(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		ArrayList flags = null;
		try {

			Integer totalChkLstNr = inBag.get("CHK_LST_NR").toInteger();

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select rv from ReportValidator rv " +
					"where rv.reportDefinition.reportName=:reportName ");

			query.setParameter("reportName", inBag.get("REPORT_NAME").toString());
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				ReportValidator rv = (ReportValidator) list.get(i);
				outBag.put("REP_VAL_LIST", i, "OBJID", rv.getObjid());
				outBag.put("REP_VAL_LIST", i, "REPORT_DEF_OID", rv.getReportDefinition().getObjid());
				outBag.put("REP_VAL_LIST", i, "CLASS_NAME", rv.getClassName());
				outBag.put("REP_VAL_LIST", i, "DESCRIPTION", rv.getDescription());

				flags = ReportUtil.getControlFlagsAsBoolean(rv.getControlFlag().intValue());

				for (int j = 0; j < flags.size(); j++) {
					Boolean flagVal = (Boolean) flags.get(j);
					outBag.put("REP_VAL_LIST", i, "FLAG_" + j, flagVal.booleanValue());
				}

				for (int j = flags.size(); j < totalChkLstNr.intValue(); j++) {
					outBag.put("REP_VAL_LIST", i, "FLAG_" + j, Boolean.FALSE.booleanValue());
				}
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * Report_validators tablosundaki rapor kontrolü tanımlama kaydını günceller
	 * 
	 * @param inBag serviceName: MKK_COMMON_UPDATE_REPORT_VALIDATOR
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_UPDATE_REPORT_VALIDATOR)
	public static CSBag updateReportValidator(CSBag inBag) throws CSException {

		SP spUpdate = new SP();
		CSBag outBag = new CSBag();

		try {
			spUpdate.impose(inBag.expose());

			// Oncelikle mesaj alinma islemi yapilir
			SP spMessOut = null;
			try {
				spMessOut = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_UPDATE);
				spMessOut.put("ORDER_INDEX", 0);

				spUpdate.putAll(spMessOut);
			}
			catch (KSPException e) {
				ExceptionHandler.throwCSException(e);
			}

			// İlgili alan kontrolleri yapılır
			validateCSBag(inBag);

			spUpdate.setServiceName(MksServiceEnum.COMMON_UPDATE_REPORT_VALIDATOR);
			ServiceExecuter.execute(spUpdate);

			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}

	/**
	 * Report_Validators tablosuna rapor kontrolü tanımlama kaydı atar
	 * 
	 * @param inBag serviceName: MKK_COMMON_ADD_REPORT_VALIDATOR
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_ADD_REPORT_VALIDATOR)
	public static CSBag addReportValidator(CSBag inBag) throws CSException {

		SP spAdd = new SP();
		CSBag outBag = new CSBag();

		try {
			spAdd.impose(inBag.expose());

			// Oncelikle mesaj alinma islemi yapilir
			SP spMessOut = null;
			try {
				spMessOut = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_ADD);
				spMessOut.put("ORDER_INDEX", 0);

				spAdd.putAll(spMessOut);
			}
			catch (KSPException e) {
				ExceptionHandler.throwCSException(e);
			}

			// İlgili alan kontrolleri yapılır
			validateCSBag(inBag);

			spAdd.setServiceName(MksServiceEnum.COMMON_ADD_REPORT_VALIDATOR);
			ServiceExecuter.execute(spAdd);

			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}

	/**
	 * Report_validators tablosundaki rapor kontrolü tanımlama kaydını siler
	 * 
	 * @param inBag serviceName: MKK_COMMON_DELETE_REPORT_VALIDATOR
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_DELETE_REPORT_VALIDATOR)
	public static CSBag deleteReportValidator(CSBag inBag) throws CSException {

		SP spUpdate = new SP();
		CSBag outBag = new CSBag();

		try {
			spUpdate.impose(inBag.expose());

			// Oncelikle mesaj alinma islemi yapilir
			SP spMessOut = null;
			try {
				spMessOut = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_DELETE);
				spMessOut.put("ORDER_INDEX", 0);

				spUpdate.putAll(spMessOut);
			}
			catch (KSPException e) {
				ExceptionHandler.throwCSException(e);
			}

			spUpdate.setServiceName(MksServiceEnum.COMMON_DELETE_REPORT_VALIDATOR);
			ServiceExecuter.execute(spUpdate);

			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}

	private static void validateCSBag(CSBag inBag) throws CSException {

		if (inBag.existsBagKey("CLASS_NAME") && (null == inBag.get("CLASS_NAME") || "".equals(inBag.get("CLASS_NAME").toString())))
			ExceptionHandler.throwCSException("Class Adı alanı boş girilemez");

	}

}
