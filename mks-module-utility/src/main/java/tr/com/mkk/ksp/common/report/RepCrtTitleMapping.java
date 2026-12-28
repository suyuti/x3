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
public class RepCrtTitleMapping implements KSPConstants, ErrorConstants {

	/**
	 * Rep_Criteria_Title_Mappings kaydını günceller
	 * 
	 * @param spIn serviceName: COMMON_UPDATE_REP_CRITERIA_TITLE_MAPPING
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_REP_CRITERIA_TITLE_MAPPING)
	public SP updateRepCriteriaTitleMapping(SP spIn) throws KSPException {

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

			// Güncellenmek istenen kayıt Rep_Criteria_Title_Mappings tablosunda
			// varolmalıdır.
			Query<?> query = session.createQuery("select rcm from RepCriteriaTitleMapping rcm " +
					"where rcm.objid = :objid");

			query.setParameter("objid", spIn.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				// Güncellenmek istenen kayıt Rep_Criteria_Title_Mappings
				// tablosunda bulunamadığı taktirde bu hatayı ver.
				throw new KSPException("Güncellenmek istenen kayıt tanımlı olmalıdır.");
			}
			else {

				RepCriteriaTitleMapping rcm = (RepCriteriaTitleMapping) it.next();

				String currentMappingName = rcm.getMappingName();
				String mappingNameToUpdate = spIn.getAsString("MAPPING_NAME");

				if (!currentMappingName.equals(mappingNameToUpdate))
					rcm.setMappingName(mappingNameToUpdate);

				session.update(rcm);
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
	 * Rep_Criteria_Title_Mappings kaydı ekler
	 * 
	 * @param spIn serviceName: COMMON_ADD_REP_CRITERIA_TITLE_MAPPING
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_ADD_REP_CRITERIA_TITLE_MAPPING)
	public SP addRepCriteriaTitleMapping(SP spIn) throws KSPException {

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

			// Eklenmek istenen kriter adı daha önceden
			// rep_criteria_title_mappings tablosunda varolmamalıdır.
			Query<?> query = session.createQuery("select rcm from RepCriteriaTitleMapping rcm " +
					"where rcm.repCriteriaTitle.objid = :repCrtTitleOid " +
					"and rcm.mappingName = :mappingName ");

			query.setParameter("repCrtTitleOid", spIn.getAsString("REP_CRT_TITLE_OID"));
			query.setParameter("mappingName", spIn.getAsString("MAPPING_NAME"));

			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException("Eklenmek istenen kayıt önceden tanımlanmamış olmalıdır.");
			}
			else {

				query = session.createQuery("select rct from RepCriteriaTitle rct " +
						"where rct.objid = :repCrtTitleOid ");

				query.setParameter("repCrtTitleOid", spIn.getAsString("REP_CRT_TITLE_OID"));

				it = query.iterate();

				if (it.hasNext()) {
					RepCriteriaTitle rct = (RepCriteriaTitle) it.next();

					String mappingNameToAdd = spIn.getAsString("MAPPING_NAME");

					// Yeni rep_criteria_titles kaydı yarat
					RepCriteriaTitleMapping rcm = new RepCriteriaTitleMapping();
					rcm.setRepCriteriaTitle(rct);
					rcm.setMappingName(mappingNameToAdd);

					session.save(rcm);
					session.flush();
				}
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
	@MksService(serviceName = MksServiceEnum.COMMON_DELETE_REP_CRITERIA_TITLE_MAPPING)
	public SP deleteRepCriteriaTitleMapping(SP spIn) throws KSPException {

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
			Query<?> query = session.createQuery("select rcm from RepCriteriaTitleMapping rcm " +
					"where rcm.objid = :objid");

			query.setParameter("objid", spIn.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				// Silinmek istenen kayıt rep_criteria_titles tablosunda yoksa
				// bu hatayı ver.
				throw new KSPException("Silinmek istenen kayıt tanımlı olmalıdır.");
			}
			else {

				RepCriteriaTitleMapping rcm = (RepCriteriaTitleMapping) it.next();
				rcm.setRecordStatus(STATUS_DELETED);

				session.update(rcm);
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