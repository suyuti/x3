/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.common.report;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.orm.RepCriteriaTitle;
import tr.com.mkk.ksp.common.report.orm.RepCriteriaTitleMapping;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author mdemir
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Common)
public class ReportCriteriaTitle implements KSPConstants, ErrorConstants {

	/**
	 * Rep_Criteria_Titles kaydını günceller
	 * 
	 * @param spIn serviceName: COMMON_UPDATE_REP_CRITERIA_TITLE
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_REP_CRITERIA_TITLE)
	public SP updateRepCriteriaTitle(SP spIn) throws KSPException {

		Session session = null;
		Iterator it = null;

		try {

			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			String sender = spIn.getAsString("SENDER");
			String senderMbr = spIn.getAsString("SENDER_MEMBER");
			String msgType = spIn.getAsString("TYPE");
			String msgPurpose = spIn.getAsString("PURPOSE");

			SP hasPrivilegeSP = ReportUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMbr, msgType, msgPurpose);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID"))
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");

			session = HibernateUtil.getSession();

			// Güncellenmek istenen kayıt Rep_Field_Titles tablosunda
			// varolmalıdır.
			Query<?> query = session.createQuery("select rct from RepCriteriaTitle rct " +
					"where rct.objid = :objid");

			query.setParameter("objid", spIn.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				// Güncellenmek istenen kayıt Rep_Field_Titles tablosunda
				// bulunamadığı taktirde bu hatayı ver.
				throw new KSPException("Güncellenmek istenen kayıt tanımlı olmalıdır.");
			}
			else {

				RepCriteriaTitle rct = (RepCriteriaTitle) it.next();

				String currentCrtName = rct.getCriteriaName();
				String currentCrtDesc = null != rct.getCriteriaDesc() ? rct.getCriteriaDesc() : "";
				String currentIgnore = rct.getIgnore();

				String crtNameToUpdate = spIn.getAsString("CRITERIA_NAME");
				String crtDescToUpdate = spIn.getAsString("CRITERIA_DESC");
				String ignoreToUpdate = "1".equals(spIn.getAsString("IGNORE")) ? "Y" : "N";

				if (!currentCrtName.equals(crtNameToUpdate))
					rct.setCriteriaName(crtNameToUpdate);

				if (!currentCrtDesc.equals(crtDescToUpdate))
					rct.setCriteriaDesc(crtDescToUpdate);

				if (!currentIgnore.equals(ignoreToUpdate))
					rct.setIgnore(ignoreToUpdate);

				session.update(rct);
				session.flush();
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
	 * Rep_Criteria_Titles kaydı ekler
	 * 
	 * @param spIn serviceName: COMMON_ADD_REP_CRITERIA_TITLE
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_ADD_REP_CRITERIA_TITLE)
	public SP addRepCriteriaTitle(SP spIn) throws KSPException {

		Session session = null;
		Iterator it = null;

		try {

			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			String sender = spIn.getAsString("SENDER");
			String senderMbr = spIn.getAsString("SENDER_MEMBER");
			String msgType = spIn.getAsString("TYPE");
			String msgPurpose = spIn.getAsString("PURPOSE");

			SP hasPrivilegeSP = ReportUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMbr, msgType, msgPurpose);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID"))
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");

			session = HibernateUtil.getSession();

			// Eklenmek istenen kriter adı daha önceden rep_criteria_titles
			// tablosunda varolmamalıdır.
			Query<?> query = session.createQuery("select rct from RepCriteriaTitle rct " +
					"where rct.criteriaName = :criteriaName ");

			query.setParameter("criteriaName", spIn.getAsString("CRITERIA_NAME"));

			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException("Eklenmek istenen kayıt önceden tanımlanmamış olmalıdır.");
			}
			else {

				String crtNameToAdd = spIn.getAsString("CRITERIA_NAME");
				String crtDescToAdd = spIn.getAsString("CRITERIA_DESC");
				String ignoreToAdd = "1".equals(spIn.getAsString("IGNORE")) ? "Y" : "N";

				// Yeni rep_criteria_titles kaydı yarat
				RepCriteriaTitle rct = new RepCriteriaTitle();
				rct.setCriteriaName(crtNameToAdd);
				rct.setCriteriaDesc(crtDescToAdd);
				rct.setIgnore(ignoreToAdd);

				session.save(rct);
				session.flush();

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
	 * Rep_Criteria_Titles kaydını siler
	 * 
	 * @param spIn serviceName: COMMON_DELETE_REP_CRITERIA_TITLE
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_DELETE_REP_CRITERIA_TITLE)
	public SP deleteRepCriteriaTitle(SP spIn) throws KSPException {

		Session session = null;
		Iterator it = null;

		try {

			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			String sender = spIn.getAsString("SENDER");
			String senderMbr = spIn.getAsString("SENDER_MEMBER");
			String msgType = spIn.getAsString("TYPE");
			String msgPurpose = spIn.getAsString("PURPOSE");

			SP hasPrivilegeSP = ReportUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMbr, msgType, msgPurpose);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID"))
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");

			session = HibernateUtil.getSession();

			// Silinmek istenen kayıt rep_criteria_titles tablosunda var olan
			// bir kayıt olmalıdır.
			Query<?> query = session.createQuery("select rct from RepCriteriaTitle rct " +
					"where rct.objid = :objid");

			query.setParameter("objid", spIn.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				// Silinmek istenen kayıt rep_criteria_titles tablosunda yoksa
				// bu hatayı ver.
				throw new KSPException("Silinmek istenen kayıt tanımlı olmalıdır.");
			}
			else {

				RepCriteriaTitle rct = (RepCriteriaTitle) it.next();

				Iterator itCrtMapping = rct.getRepCriteriaTitleMapping().iterator();
				RepCriteriaTitleMapping rcm;

				while (itCrtMapping.hasNext()) {
					rcm = (RepCriteriaTitleMapping) itCrtMapping.next();
					rcm.setRecordStatus(STATUS_DELETED);
					session.update(rcm);
				}

				rct.setRecordStatus(STATUS_DELETED);
				session.update(rct);
				session.flush();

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