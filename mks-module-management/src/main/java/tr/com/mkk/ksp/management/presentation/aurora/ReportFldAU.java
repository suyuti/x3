/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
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
public class ReportFldAU extends AuroraScreenUI {

	private static final String MSG_PURPOSE_UPDATE = "REP_UPDATE_REPORT_FIELD";
	private static final String MSG_PURPOSE_ADD = "REP_ADD_REPORT_FIELD";
	private static final String MSG_PURPOSE_DELETE = "REP_DELETE_REPORT_FIELD";

	/**
	 * ReportFields tablosundaki rapor alanı tanımlamalarını döndürür
	 * 
	 * @param inBag input: - serviceName: MKK_COMMON_GET_REPORT_FIELDS
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_REPORT_FIELDS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_REPORT_FIELDS)
	public static CSBag getReportFields(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select rf from ReportField rf " +
					"where rf.reportDefinition.reportName=:reportName " +
					"order by rf.orderIndex ");

			query.setParameter("reportName", inBag.get("REPORT_NAME").toString());
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				ReportField rf = (ReportField) list.get(i);
				outBag.put("REP_FIELD_LIST", i, "OBJID", rf.getObjid());
				outBag.put("REP_FIELD_LIST", i, "REPORT_DEF_OID", rf.getReportDefinition().getObjid());
				outBag.put("REP_FIELD_LIST", i, "FIELD_NAME", rf.getFieldName());
				outBag.put("REP_FIELD_LIST", i, "FIELD_TITLE", rf.getFieldTitle());
				outBag.put("REP_FIELD_LIST", i, "ORDER_INDEX", rf.getOrderIndex());
				outBag.put("REP_FIELD_LIST", i, "ZIP_TITLE", rf.getZipTitle());
				boolean numericFormatted = KSPConstants.REPORT_FIELD_NUMERIC_FORMAT.equals(rf.getNumericFormatted());
				outBag.put("REP_FIELD_LIST", i, "NUMERIC_FORMAT", numericFormatted);
				boolean plainFormatted = KSPConstants.REPORT_FIELD_PLAIN_FORMAT.equals(rf.getPlainFormatted());
				outBag.put("REP_FIELD_LIST", i, "PLAIN_FORMAT", plainFormatted);
				outBag.put("REP_FIELD_LIST", i, "SCALE", null != rf.getScale() ? rf.getScale().toString() : "");
				outBag.put("REP_FIELD_LIST", i, "CLEAN_UP_CONTENT", rf.isCleanUpContent());
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Report_Fields tablosundaki rapor alan tanımlama kaydını günceller
	 * 
	 * @param inBag serviceName: MKK_COMMON_UPDATE_REPORT_FIELD
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_UPDATE_REPORT_FIELD)
	public static CSBag updateReportField(CSBag inBag) throws CSException {

		SP spUpdate = new SP();
		CSBag outBag = new CSBag();

		try {
			spUpdate.impose(inBag.expose());

			// Oncelikle mesaj alinma islemi yapilir
			SP spMessOut = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_UPDATE);
			spMessOut.put("ORDER_INDEX", 0);
			spUpdate.putAll(spMessOut);

			// İlgili alan kontrolleri yapılır
			validateCSBag(inBag);

			spUpdate.setServiceName(MksServiceEnum.COMMON_UPDATE_REPORT_FIELD);
			ServiceExecuter.executeInNewTx(spUpdate);

			CacheUtil.refreshCache(ReportDefinition.class, spMessOut.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			
			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Report_Fields tablosuna rapor alan tanımlama kaydı atar
	 * 
	 * @param inBag serviceName: MKK_COMMON_ADD_REPORT_FIELD
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_ADD_REPORT_FIELD)
	public static CSBag addReportField(CSBag inBag) throws CSException {

		SP spAdd = new SP();
		CSBag outBag = new CSBag();

		try {
			spAdd.impose(inBag.expose());

			// Oncelikle mesaj alinma islemi yapilir
			SP spMessOut = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_ADD);
			spMessOut.put("ORDER_INDEX", 0);
			spAdd.putAll(spMessOut);

			// İlgili alan kontrolleri yapılır
			validateCSBag(inBag);

			spAdd.setServiceName(MksServiceEnum.COMMON_ADD_REPORT_FIELD);
			ServiceExecuter.executeInNewTx(spAdd);
			
			CacheUtil.refreshCache(ReportDefinition.class, spMessOut.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));

			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Report_fields tablosundaki rapor alanı tanımlama kaydını siler
	 * 
	 * @param inBag serviceName: MKK_COMMON_DELETE_REPORT_FIELD
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_DELETE_REPORT_FIELD)
	public static CSBag deleteReportField(CSBag inBag) throws CSException {

		SP spUpdate = new SP();
		CSBag outBag = new CSBag();

		try {
			spUpdate.impose(inBag.expose());

			// Oncelikle mesaj alinma islemi yapilir
			SP spMessOut = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_DELETE);
			spMessOut.put("ORDER_INDEX", 0);
			spUpdate.putAll(spMessOut);

			spUpdate.setServiceName(MksServiceEnum.COMMON_DELETE_REPORT_FIELD);
			ServiceExecuter.executeInNewTx(spUpdate);
			
			CacheUtil.refreshCacheWithClear(ReportDefinition.class, spMessOut.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));

			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static void validateCSBag(CSBag inBag) throws CSException {

		if (inBag.existsBagKey("FIELD_NAME") && (null == inBag.get("FIELD_NAME") || "".equals(inBag.get("FIELD_NAME").toString())))
			ExceptionHandler.throwCSException("Alan İsmi alanı boş girilemez");
		if (inBag.existsBagKey("FIELD_TITLE") && (null == inBag.get("FIELD_TITLE") || "".equals(inBag.get("FIELD_TITLE").toString())))
			ExceptionHandler.throwCSException("Alan Başlığı alanı boş girilemez");
		if (inBag.existsBagKey("FIELD_ORDER_INDEX")
				&& (null == inBag.get("FIELD_ORDER_INDEX") || "".equals(inBag.get("FIELD_ORDER_INDEX").toString())))
			ExceptionHandler.throwCSException("Alan Sıra No alanı boş girilemez");

	}

}
