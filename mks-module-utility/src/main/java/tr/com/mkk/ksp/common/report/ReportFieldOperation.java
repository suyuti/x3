/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.common.report;

import java.util.ArrayList;
import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author mdemir
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Common)
public class ReportFieldOperation {

	private static String KEY_CODE_RF_FIELD_NAME = "RF_FIELD_NAME";
	private static String KEY_CODE_RF_FIELD_TITLE = "RF_FIELD_TITLE";
	private static String KEY_CODE_RF_ORDER_INDEX = "RF_ORDER_INDEX";
	private static String KEY_CODE_RF_ZIP_TITLE = "RF_ZIP_TITLE";
	public final static String KEY_CODE_RF_RECORD_STATUS = "RF_RECORD_STATUS";
	private static String KEY_CODE_RF_NUMERIC_FORMAT = "RF_NUMERIC_FORMAT";
	private static String KEY_CODE_RF_PLAIN_FORMAT = "RF_PLAIN_FORMAT";
	private static String KEY_CODE_RF_SCALE = "RF_SCALE";
	private static String KEY_CODE_RF_CLEAN_UP_CONTENT = "RF_CLEAN_UP_CONTENT";

	/**
	 * Report_Fields tablosundaki rapor alan tanımlama kaydını günceller
	 * 
	 * @param spIn serviceName: COMMON_UPDATE_REPORT_FIELD
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_REPORT_FIELD)
	public SP updateReportField(SP spIn) throws KSPException {

		Session session = null;
		Iterator it = null;
		String oldValue = "";
		String newValue = "";

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			// Mesajın hangi userdan geldiğini bul(mbr_user_code_oid çek)
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spIn.getAsString("SENDER"));
			SP spServOut = ServiceExecuter.execute(spService);
			String mbrUserCodeOid = spServOut.getAsString("USER_OID");

			session = HibernateUtil.getSession();

			// Güncellenmek istenen kayıt Report_Fields tablosunda varolmalıdır.
			Query<?> query = session.createQuery("select rf from ReportField rf " +
					"where rf.objid = :objid");

			query.setParameter("objid", spIn.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				// Güncellenmek istenen kayıt Report_Fields tablosunda
				// bulunamadığı taktirde bu hatayı ver.
				throw new KSPException("Güncellenmek istenen kayıt tanımlı olmalıdır.");
			}
			else {

				// Güncellenmek istenen kaydı çekip ilgili güncellemeyi yap.
				// Güncellenen her alan için Report_def_logs tablosuna log kaydı
				// at.
				ReportField rf = (ReportField) it.next();

				if (spIn.existsKey("FIELD_NAME")) {
					if (!rf.getFieldName().equals(spIn.getAsString("FIELD_NAME"))) {
						oldValue = rf.getFieldName();
						rf.setFieldName(spIn.getAsString("FIELD_NAME"));
						newValue = rf.getFieldName();

						ReportUtil.insertReportDefLog(rf.getReportDefinition(), KEY_CODE_RF_FIELD_NAME, spIn.getAsString("MESSAGE_OID"),
								mbrUserCodeOid, rf, null, oldValue, newValue);
					}
				}
				if (spIn.existsKey("FIELD_TITLE")) {
					if (!rf.getFieldTitle().equals(spIn.getAsString("FIELD_TITLE"))) {
						oldValue = rf.getFieldTitle();
						rf.setFieldTitle(spIn.getAsString("FIELD_TITLE"));
						newValue = rf.getFieldTitle();

						ReportUtil.insertReportDefLog(rf.getReportDefinition(), KEY_CODE_RF_FIELD_TITLE, spIn.getAsString("MESSAGE_OID"),
								mbrUserCodeOid, rf, null, oldValue, newValue);
					}
				}

				String zipTitle = null != rf.getZipTitle() ? rf.getZipTitle() : "";

				if (spIn.existsKey("ZIP_TITLE")) {
					if (!zipTitle.equals(spIn.getAsString("ZIP_TITLE"))) {
						oldValue = zipTitle;
						rf.setZipTitle(spIn.getAsString("ZIP_TITLE"));
						newValue = rf.getZipTitle();

						ReportUtil.insertReportDefLog(rf.getReportDefinition(), KEY_CODE_RF_ZIP_TITLE, spIn.getAsString("MESSAGE_OID"),
								mbrUserCodeOid, rf, null, oldValue, newValue);
					}
				}
				if (spIn.existsKey("FIELD_ORDER_INDEX")) {

					int orderIndex = 0;
					try {
						orderIndex = Integer.parseInt(spIn.getAsString("FIELD_ORDER_INDEX"));
					}
					catch (NumberFormatException e) {
						ExceptionHandler.throwException(e);
					}

					if (!(rf.getOrderIndex() == orderIndex)) {
						oldValue = Integer.toString(rf.getOrderIndex());
						rf.setOrderIndex(orderIndex);
						newValue = Integer.toString(rf.getOrderIndex());

						ReportUtil.insertReportDefLog(rf.getReportDefinition(), KEY_CODE_RF_ORDER_INDEX, spIn.getAsString("MESSAGE_OID"),
								mbrUserCodeOid, rf, null, oldValue, newValue);
					}
				}
				if (spIn.existsKey("NUMERIC_FORMATTED")) {
					newValue = spIn.get("NUMERIC_FORMATTED").toBoolean() ? KSPConstants.REPORT_FIELD_NUMERIC_FORMAT
							: KSPConstants.REPORT_FIELD_NON_NUMERIC_FORMAT;
					if (!rf.getNumericFormatted().equals(newValue)) {
						oldValue = rf.getNumericFormatted();
						rf.setNumericFormatted(newValue);

						ReportUtil.insertReportDefLog(rf.getReportDefinition(), KEY_CODE_RF_NUMERIC_FORMAT, spIn.getAsString("MESSAGE_OID"),
								mbrUserCodeOid, rf, null, oldValue, newValue);
					}
				}

				if (spIn.existsKey("PLAIN_FORMATTED")) {
					newValue = spIn.get("PLAIN_FORMATTED").toBoolean() ? KSPConstants.REPORT_FIELD_PLAIN_FORMAT
							: KSPConstants.REPORT_FIELD_NON_PLAIN_FORMAT;
					if (!rf.getPlainFormatted().equals(newValue)) {
						oldValue = rf.getPlainFormatted();
						rf.setPlainFormatted(newValue);

						ReportUtil.insertReportDefLog(rf.getReportDefinition(), KEY_CODE_RF_PLAIN_FORMAT, spIn.getAsString("MESSAGE_OID"),
								mbrUserCodeOid, rf, null, oldValue, newValue);
					}
				}

				if (spIn.existsKey("SCALE")) {
					newValue = null != spIn.get("SCALE") && !"".equals(spIn.getAsString("SCALE")) ? spIn.getAsString("SCALE") : null;
					if ((null != newValue && !Integer.decode(newValue).equals(rf.getScale()))
							|| (null == newValue && null != rf.getScale())) {
						oldValue = null != rf.getScale() ? rf.getScale().toString() : null;
						rf.setScale(null != newValue ? Integer.decode(newValue) : null);

						ReportUtil.insertReportDefLog(rf.getReportDefinition(), KEY_CODE_RF_SCALE, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid,
								rf, null, oldValue, newValue);
					}
				}

				if (spIn.existsKey("CLEAN_UP_CONTENT")) {
					newValue = spIn.get("CLEAN_UP_CONTENT").toBoolean() ? KSPConstants.EVET : KSPConstants.HAYIR;
					if (!rf.getCleanUpContent().equals(newValue)) {
						oldValue = rf.getCleanUpContent();
						rf.setCleanUpContent(newValue);

						ReportUtil.insertReportDefLog(rf.getReportDefinition(), KEY_CODE_RF_CLEAN_UP_CONTENT, spIn.getAsString("MESSAGE_OID"),
						        mbrUserCodeOid, rf, null, oldValue, newValue);
					}
				}

				if (KSPConstants.REPORT_FIELD_NUMERIC_FORMAT.equals(rf.getNumericFormatted())
						&& null == rf.getScale()) {
					throw (new KSPException("Sayısal Format seçildiğinde, Taksimat bilgisi girilmelidir"));
				}

				session.update(rf);
				session.flush();

				ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);			
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), "", e.toString(), true);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	/**
	 * Report_Fields tablosuna rapor alan tanımlama kaydı atar
	 * 
	 * @param spIn serviceName: COMMON_ADD_REPORT_FIELD
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_ADD_REPORT_FIELD)
	public SP addReportField(SP spIn) throws KSPException {

		Session session = null;
		Iterator it = null;
		String oldValue = "";
		String newValue = "";
		ArrayList keyCodes = new ArrayList();
		ArrayList oldValues = new ArrayList();
		ArrayList newValues = new ArrayList();

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			// Mesajın hangi userdan geldiğini bul(mbr_user_code_oid çek)
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spIn.getAsString("SENDER"));
			SP spServOut = ServiceExecuter.execute(spService);
			String mbrUserCodeOid = spServOut.getAsString("USER_OID");

			session = HibernateUtil.getSession();

			// Eklenmek istenen kayıt daha önceden report_fields tablosunda
			// varolmamalıdır.
			Query<?> query = session.createQuery("select rf from ReportField rf " +
					"where rf.objid = :objid ");

			query.setParameter("objid", spIn.getAsString("OBJID"));

			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException("Eklenmek istenen kayıt önceden tanımlanmamış olmalıdır.");
			}
			else {

				// Yeni report_fields kaydı yarat
				ReportField rf = new ReportField();

				// Eklenmek istenen kaydın report_definitions tablosunda ilgili
				// rapor tanımlama kaydı olmalıdır
				query = session.createQuery("select rd from ReportDefinition rd " +
						"where rd.objid = :objid ");

				query.setParameter("objid", spIn.getAsString("REPORT_DEF_OID"));

				it = query.iterate();

				if (!it.hasNext()) {
					// Eklenmek istenen kaydın ilgili report_definitions
					// tablosunda kaydı yoksa bu hatayı ver
					throw new KSPException("Eklenmek istenen kayda ait rapor tanımlama kaydı olmalıdır.");
				}
				else {

					// İlgili report_definition kaydını çek ve report_fields
					// tablosundaki kayda at.
					ReportDefinition rd = (ReportDefinition) it.next();
					rf.setReportDefinition(rd);
				}

				// Report_fields tablosuna yeni kayıt at. Loglama için
				// report_field objidsi gerektiğinden
				// önce report_fields tablosuna kayıt atıldıktan sonra
				// değişiklikleri toplu olarak report_def_logs tablosuna at.
				if (spIn.existsKey("FIELD_NAME")) {

					oldValue = rf.getFieldName();
					rf.setFieldName(spIn.getAsString("FIELD_NAME"));
					newValue = rf.getFieldName();

					keyCodes.add(KEY_CODE_RF_FIELD_NAME);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}
				if (spIn.existsKey("FIELD_TITLE")) {

					oldValue = rf.getFieldTitle();
					rf.setFieldTitle(spIn.getAsString("FIELD_TITLE"));
					newValue = rf.getFieldTitle();

					keyCodes.add(KEY_CODE_RF_FIELD_TITLE);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}
				if (spIn.existsKey("ZIP_TITLE")) {
					oldValue = rf.getZipTitle();
					rf.setZipTitle(spIn.getAsString("ZIP_TITLE"));
					newValue = rf.getZipTitle();

					keyCodes.add(KEY_CODE_RF_ZIP_TITLE);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}
				if (spIn.existsKey("FIELD_ORDER_INDEX")) {

					int orderIndex = 0;
					try {
						orderIndex = Integer.parseInt(spIn.getAsString("FIELD_ORDER_INDEX"));
					}
					catch (NumberFormatException e) {
						ExceptionHandler.throwException(e);
					}

					oldValue = Integer.toString(rf.getOrderIndex());
					rf.setOrderIndex(orderIndex);
					newValue = Integer.toString(rf.getOrderIndex());

					keyCodes.add(KEY_CODE_RF_ORDER_INDEX);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}
				if (spIn.existsKey("NUMERIC_FORMATTED")) {

					oldValue = rf.getNumericFormatted();
					newValue = spIn.get("NUMERIC_FORMATTED").toBoolean() ? KSPConstants.REPORT_FIELD_NUMERIC_FORMAT
							: KSPConstants.REPORT_FIELD_NON_NUMERIC_FORMAT;
					rf.setNumericFormatted(newValue);

					keyCodes.add(KEY_CODE_RF_NUMERIC_FORMAT);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				if (spIn.existsKey("PLAIN_FORMATTED")) {

					oldValue = rf.getPlainFormatted();
					newValue = spIn.get("PLAIN_FORMATTED").toBoolean() ? KSPConstants.REPORT_FIELD_PLAIN_FORMAT
							: KSPConstants.REPORT_FIELD_NON_PLAIN_FORMAT;
					rf.setPlainFormatted(newValue);

					keyCodes.add(KEY_CODE_RF_PLAIN_FORMAT);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				if (spIn.existsKey("SCALE")) {
					newValue = null != spIn.get("SCALE") && !"".equals(spIn.getAsString("SCALE")) ? spIn.getAsString("SCALE") : null;
					oldValue = null != rf.getScale() ? rf.getScale().toString() : null;
					rf.setScale(null != newValue ? Integer.decode(newValue) : null);

					keyCodes.add(KEY_CODE_RF_SCALE);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				if (spIn.existsKey("CLEAN_UP_CONTENT")) {

					oldValue = rf.getCleanUpContent();
					newValue = spIn.get("CLEAN_UP_CONTENT").toBoolean() ? KSPConstants.EVET : KSPConstants.HAYIR;
					rf.setCleanUpContent(newValue);

					keyCodes.add(KEY_CODE_RF_CLEAN_UP_CONTENT);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				if (KSPConstants.REPORT_FIELD_NUMERIC_FORMAT.equals(rf.getNumericFormatted())
						&& null == rf.getScale()) {
					throw (new KSPException("Sayısal Format seçildiğinde, Taksimat bilgisi girilmelidir"));
				}

				session.save(rf);

				// Loglama işlemini burada yap
				String logKeyCode = "";
				String logOldValue = "";
				String logNewValue = "";

				for (int i = 0; i < keyCodes.size(); i++) {
					logKeyCode = null == keyCodes.get(i) ? "" : keyCodes.get(i).toString();
					logOldValue = null == oldValues.get(i) ? "" : oldValues.get(i).toString();
					logNewValue = null == newValues.get(i) ? "" : newValues.get(i).toString();

					ReportUtil.insertReportDefLog(rf.getReportDefinition(), logKeyCode, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, rf, null,
							logOldValue, logNewValue);
				}

				session.flush();

				ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);				
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), "", e.toString(), true);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	/**
	 * Report_fields tablosundaki rapor alanı tanımlama kaydını siler
	 * 
	 * @param spIn serviceName: COMMON_DELETE_REPORT_FIELD
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_DELETE_REPORT_FIELD)
	public SP deleteReportField(SP spIn) throws KSPException {

		Session session = null;
		Iterator it = null;
		String oldValue = "";
		String newValue = "";

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			// Mesajın hangi userdan geldiğini bul(mbr_user_code_oid çek)
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spIn.getAsString("SENDER"));
			SP spServOut = ServiceExecuter.execute(spService);
			String mbrUserCodeOid = spServOut.getAsString("USER_OID");

			session = HibernateUtil.getSession();

			// Silinmek istenen kayıt report_fields tablosunda var olan bir
			// kayıt olmalıdır.
			Query<?> query = session.createQuery("select rf from ReportField rf " +
					"where rf.objid = :objid");

			query.setParameter("objid", spIn.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				// Silinmek istenen kayıt report_fields tablosunda yoksa bu
				// hatayı ver.
				throw new KSPException("Silinmek istenen kayıt tanımlı olmalıdır.");
			}
			else {

				// Silinmek istenen kaydı çek, kaydı sildikten sonra logunu at.
				ReportField rf = (ReportField) it.next();

				oldValue = rf.getRecordStatus();
				rf.setRecordStatus(KSPConstants.STATUS_DELETED);
				newValue = rf.getRecordStatus();

				ReportUtil.insertReportDefLog(rf.getReportDefinition(), KEY_CODE_RF_RECORD_STATUS, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid,
						rf, null, oldValue, newValue);

				session.update(rf);
				session.flush();
				session.evict(rf);
				ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);			
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), "", e.toString(), true);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}
}