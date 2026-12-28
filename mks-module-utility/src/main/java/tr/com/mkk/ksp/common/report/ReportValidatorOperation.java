/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.common.report;

import java.util.ArrayList;
import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.common.report.orm.ReportValidator;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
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
public class ReportValidatorOperation {

	private static String KEY_CODE_RV_CLASS_NAME = "RV_CLASS_NAME";
	private static String KEY_CODE_RV_DESCRIPTION = "RV_DESCRIPTION";
	private static String KEY_CODE_RV_CONTROL_FLAG = "RV_CONTROL_FLAG";
	public final static String KEY_CODE_RV_RECORD_STATUS = "RV_RECORD_STATUS";

	/**
	 * Report_validators tablosundaki rapor kontrolü tanımlama kaydını günceller
	 * 
	 * @param spIn serviceName: COMMON_UPDATE_REPORT_VALIDATOR
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_REPORT_VALIDATOR)
	public SP updateReportValidator(SP spIn) throws KSPException {

		Session session = null;
		Iterator it = null;
		// toplam checkbox sayısı
		int totalChkLstNr = 0;
		int controlFlag = 0;
		ArrayList checkLst = new ArrayList();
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

			// ekranda tanımlanan toplam checkbox sayısını çek
			// default 4 : SC_SCR, SC_ZIP, DW_SCR, DW_ZIP
			try {
				totalChkLstNr = Integer.parseInt(spIn.getAsString("CHK_LST_NR"));
			}
			catch (NumberFormatException ex) {
				ExceptionHandler.throwException(ex);
			}

			session = HibernateUtil.getSession();

			// Güncellenmek istenen kayıt Report_validators tablosunda
			// varolmalıdır.
			Query<?> query = session.createQuery("select rv from ReportValidator rv " +
					"where rv.objid = :objid");

			query.setParameter("objid", spIn.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				// Güncellenmek istenen kayıt Report_validators tablosunda
				// bulunamadığı taktirde bu hatayı ver.
				throw new KSPException("Güncellenmek istenen kayıt tanımlı olmalıdır.");
			}
			else {

				// Güncellenmek istenen kaydı çekip ilgili güncellemeyi yap.
				// Güncellenen her alan için Report_def_logs tablosuna log kaydı
				// at.
				ReportValidator rv = (ReportValidator) it.next();

				if (spIn.existsKey("CLASS_NAME")) {
					if (!rv.getClassName().equals(spIn.getAsString("CLASS_NAME"))) {
						oldValue = rv.getClassName();
						rv.setClassName(spIn.getAsString("CLASS_NAME"));
						newValue = rv.getClassName();

						ReportUtil.insertReportDefLog(rv.getReportDefinition(), KEY_CODE_RV_CLASS_NAME, spIn.getAsString("MESSAGE_OID"),
								mbrUserCodeOid, null, rv, oldValue, newValue);
					}
				}

				String description = null != rv.getDescription() ? rv.getDescription() : "";

				if (spIn.existsKey("DESCRIPTION")) {
					if (!(description.equals(spIn.getAsString("DESCRIPTION")))) {
						oldValue = description;
						rv.setDescription(spIn.getAsString("DESCRIPTION"));
						newValue = rv.getDescription();

						ReportUtil.insertReportDefLog(rv.getReportDefinition(), KEY_CODE_RV_DESCRIPTION, spIn.getAsString("MESSAGE_OID"),
								mbrUserCodeOid, null, rv, oldValue, newValue);
					}
				}

				for (int i = 0; i < totalChkLstNr; i++) {
					if (spIn.existsKey("FLAG_" + i)) {
						checkLst.add(spIn.getAsString("FLAG_" + i));
					}
				}

				// checkboxların true-false değerlerini integera dönüştürdükten
				// sonra değerini güncelle
				controlFlag = ReportUtil.setControlFlagsAsInteger(checkLst);

				if (rv.getControlFlag().intValue() != controlFlag) {
					oldValue = rv.getControlFlag().toString();
					rv.setControlFlag(Integer.valueOf(controlFlag));
					newValue = rv.getControlFlag().toString();

					ReportUtil.insertReportDefLog(rv.getReportDefinition(), KEY_CODE_RV_CONTROL_FLAG, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid,
							null, rv, oldValue, newValue);
				}

				session.update(rv);
				session.flush();

				ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);

				CacheUtil.refreshCache(ReportDefinition.class);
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
	 * Report_Validators tablosuna rapor kontrolü tanımlama kaydı atar
	 * 
	 * @param spIn input: - serviceName: COMMON_ADD_REPORT_VALIDATOR
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_ADD_REPORT_VALIDATOR)
	public SP addReportValidator(SP spIn) throws KSPException {

		Session session = null;
		Iterator it = null;
		int totalChkLstNr = 0;
		int controlFlag = 0;
		ArrayList checkLst = new ArrayList();

		String oldValue = "";
		String newValue = "";
		ArrayList keyCodes = new ArrayList();
		ArrayList oldValues = new ArrayList();
		ArrayList newValues = new ArrayList();
		String defControlFlag = spIn.getAsString("DEF_CONTROL_FLAG");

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

			// ekranda tanımlanan toplam checkbox sayısını çek
			// default 4 : SC_SCR, SC_ZIP, DW_SCR, DW_ZIP
			try {
				totalChkLstNr = Integer.parseInt(spIn.getAsString("CHK_LST_NR"));
			}
			catch (NumberFormatException ex) {
				ExceptionHandler.throwException(ex);
			}

			session = HibernateUtil.getSession();

			// Yeni report_validators kaydı yarat
			ReportValidator rv = new ReportValidator();

			// Eklenmek istenen kayıt daha önceden report_validators tablosunda
			// varolmamalıdır.
			Query<?> query = session.createQuery("select rv from ReportValidator rv " +
					"where rv.objid = :objid ");

			query.setParameter("objid", spIn.getAsString("OBJID"));

			it = query.iterate();
			if (it.hasNext()) {
				// Eklenmek istenen kayıtla ilgili report_validators tablosunda
				// kaydı yoksa bu hatayı ver
				throw new KSPException("Eklenmek istenen kayıt önceden tanımlanmamış olmalıdır.");
			}
			else {

				// Eklenmek istenen kaydın report_definitions tablosunda ilgili
				// rapor tanımlama kaydı olmalıdır
				query = session.createQuery("select rd from ReportDefinition rd " +
						"where rd.objid = :objid ");

				query.setParameter("objid", spIn.getAsString("REPORT_DEF_OID"));

				it = query.iterate();

				if (!it.hasNext()) {
					// Eklenmek istenen kayıtla ilgili report_definitions
					// tablosunda kaydı yoksa bu hatayı ver
					throw new KSPException("Eklenmek istenen kayda ait rapor tanımlama kaydı olmalıdır.");
				}
				else {
					// İlgili report_definition kaydını çek ve report_validators
					// tablosundaki kayda at.
					ReportDefinition rd = (ReportDefinition) it.next();
					rv.setReportDefinition(rd);
				}

				// Report_validators tablosuna yeni kayıt at. Loglama için
				// report_validator objidsi gerektiğinden
				// önce report_validators tablosuna kayıt atıldıktan sonra
				// değişiklikleri toplu olarak report_def_logs tablosuna at.
				if (spIn.existsKey("CLASS_NAME")) {
					oldValue = rv.getClassName();
					rv.setClassName(spIn.getAsString("CLASS_NAME"));
					newValue = rv.getClassName();

					keyCodes.add(KEY_CODE_RV_CLASS_NAME);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}
				if (spIn.existsKey("DESCRIPTION")) {
					oldValue = rv.getDescription();
					rv.setDescription(spIn.getAsString("DESCRIPTION"));
					newValue = rv.getDescription();

					keyCodes.add(KEY_CODE_RV_DESCRIPTION);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				for (int i = 0; i < totalChkLstNr; i++) {
					if (spIn.existsKey("FLAG_" + i)) {
						checkLst.add(spIn.getAsString("FLAG_" + i));
					}
				}

				// checkboxların true-false değerlerini integera dönüştürdükten
				// sonra değerini güncelle
				controlFlag = ReportUtil.setControlFlagsAsInteger(checkLst);

				oldValue = defControlFlag;
				rv.setControlFlag(Integer.valueOf(controlFlag));
				newValue = rv.getControlFlag().toString();

				if (!(defControlFlag.equals(Integer.toString(controlFlag)))) {
					keyCodes.add(KEY_CODE_RV_CONTROL_FLAG);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				session.save(rv);

				// Loglama işlemini burada yap
				String logKeyCode = "";
				String logOldValue = "";
				String logNewValue = "";

				for (int i = 0; i < keyCodes.size(); i++) {
					logKeyCode = null == keyCodes.get(i) ? "" : keyCodes.get(i).toString();
					logOldValue = null == oldValues.get(i) ? "" : oldValues.get(i).toString();
					logNewValue = null == newValues.get(i) ? "" : newValues.get(i).toString();

					ReportUtil.insertReportDefLog(rv.getReportDefinition(), logKeyCode, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, rv,
							logOldValue, logNewValue);
				}

				session.flush();

				ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);

				CacheUtil.refreshCache(ReportDefinition.class);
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
	 * Report_validators tablosundaki rapor kontrolü tanımlama kaydını siler
	 * 
	 * @param spIn input: - serviceName: COMMON_DELETE_REPORT_VALIDATOR
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_DELETE_REPORT_VALIDATOR)
	public SP deleteReportValidator(SP spIn) throws KSPException {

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

			// Silinmek istenen kayıt report_validators tablosunda var olan bir
			// kayıt olmalıdır.
			Query<?> query = session.createQuery("select rv from ReportValidator rv " +
					"where rv.objid = :objid");

			query.setParameter("objid", spIn.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				// Silinmek istenen kayıt report_validators tablosunda yoksa bu
				// hatayı ver.
				throw new KSPException("Silinmek istenen kayıt tanımlı olmalıdır.");
			}
			else {

				// Silinmek istenen kaydı çek, kaydı sildikten sonra logunu at.
				ReportValidator rv = (ReportValidator) it.next();

				oldValue = rv.getRecordStatus();
				rv.setRecordStatus(KSPConstants.STATUS_DELETED);
				newValue = rv.getRecordStatus();

				ReportUtil.insertReportDefLog(rv.getReportDefinition(), KEY_CODE_RV_RECORD_STATUS, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid,
						null, rv, oldValue, newValue);

				session.update(rv);
				session.flush();
				session.evict(rv);
				ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);
				CacheUtil.refreshCacheObject(ReportDefinition.class, rv.getObjid());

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