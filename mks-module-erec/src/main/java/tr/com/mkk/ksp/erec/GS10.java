package tr.com.mkk.ksp.erec;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BASLANGIC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BITIS_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACTOR_FIRM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DETAIL_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAP_BILDIRIMI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAP_NOTIFICATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAP_URL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJECT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJECT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJECT_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJE_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAYAC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YUKLENICI_FIRMA;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROJECT_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROJECT_OID;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsCouponDesc;
import tr.com.mkk.ksp.erec.orm.GmsDesc;
import tr.com.mkk.ksp.erec.orm.GmsFlatDescription;
import tr.com.mkk.ksp.erec.orm.GmsProjectDescription;
import tr.com.mkk.ksp.erec.orm.GmsProjectFlatLog;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Erec)
public class GS10 implements ErrorConstants {

	/**
	 * GS10_CREATE_PROJECT
	 * 
	 * Yeni Proje tanımlaması yapılır.
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.GS10_CREATE_PROJECT)
	public SP newProjectEntry(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String msgIdOid = spIn.getAsString(PARAM_KEY_MSG_ID_OID);
			String contractorFirm = spIn.getAsString(PARAM_KEY_YUKLENICI_FIRMA);
			String startDate = spIn.getAsString(PARAM_KEY_BASLANGIC_TARIHI);
			String endDate = spIn.getAsString(PARAM_KEY_BITIS_TARIHI);
			String projectId = spIn.getAsString(PARAM_KEY_PROJE_KODU);
			String projectName = spIn.getAsString(PARAM_KEY_PROJE_ADI);
			String kapUrl = spIn.getAsString(PARAM_KEY_KAP_URL);
			String kapNotification = spIn.getAsString(PARAM_KEY_KAP_BILDIRIMI);
			String isinCode = spIn.getAsString(PARAM_KEY_ISIN_CODE);
			String issuer = spIn.getAsString(PARAM_KEY_IHRACCI_UYE);
			int sayac = Integer.parseInt(spIn.getAsString(PARAM_KEY_SAYAC));
			int listSize = Integer.parseInt(spIn.getAsString(PARAM_KEY_LIST_SIZE));
			String projectOid = null;

			if (kapNotification.length() < 10 || kapNotification.length() > 250)
				throw new KSPException("Kap Bildirimi alanı en az 10 en fazla 250 karakter uzunluğunda olmalıdır");

			validateIsin(isinCode, issuer);
			Query<?> query = session.createQuery("select 1 from GmsDesc as detail, Isin isin where detail.isinOid = isin.objid and isin.isin = :isin");

			query.setParameter(QUERY_PARAM_ISIN, isinCode);

			if (!query.list().isEmpty())
				throw new KSPException(GS52_errorCode, "ISIN, farklı projelere eklenemez.");

			if (!(MKKDateTimeUtil.isBeforeDate(new MKKDateTime(startDate), new MKKDateTime(endDate))))
				throw new KSPException(GS50_errorCode, "Başlangıç Tarihi, Bitiş Tarihinden önce olmalıdır.");

			if (sayac == 1) {
				query = session.createQuery("select 1 from GmsProjectDescription as project where project.projectId = :projectId ");
				query.setParameter(QUERY_PARAM_PROJECT_ID, projectId);

				if (!query.list().isEmpty())
					throw new KSPException(GS53_errorCode, "Proje kodu tanımlıdır.");

				GmsProjectDescription newProject = new GmsProjectDescription();

				newProject.setProjectId(projectId);
				newProject.setProjectName(projectName);
				newProject.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(startDate));
				newProject.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(endDate));
				newProject.setContractorFirm(contractorFirm);
				newProject.setKapUrl(kapUrl);
				newProject.setKapNotification(kapNotification);
				newProject.setRecordStatus(KSPConstants.STATUS_ACTIVE);

				session.save(newProject);
				GmsProjectFlatLog projectLog = new GmsProjectFlatLog();

				projectLog.setProjectId(projectId);
				projectLog.setProjectName(projectName);
				projectLog.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(startDate));
				projectLog.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(endDate));
				projectLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				projectLog.setMsdIdOid(msgIdOid);
				projectLog.setKapUrl(kapUrl);
				projectLog.setKapNotification(kapNotification);
				projectLog.setContractorFirm(contractorFirm);
				projectLog.setFlatProjectOid(newProject.getObjid());
				projectLog.setOpDate(new MKKDateTime().getDateTime());
				projectLog.setOpType(ErecConstants.OP_TYPE_INSERT);

				session.save(projectLog);
				session.flush();

				projectOid = newProject.getObjid();

			}

			if (projectOid == null)
				projectOid = getProjectOid(projectId);

			GmsDesc projectDesc = new GmsDesc();

			projectDesc.setProjeOid(projectOid);
			projectDesc.setIsinOid(getIsinOid(isinCode));

			session.save(projectDesc);

			if (listSize == sayac)
				session.flush();

			ErecUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static String getIsinOid(String isinCode) throws CSException {
		try {
			Session session = HibernateUtil.getSession();
			Query<Isin> query = session.createQuery("select isin from Isin as isin where isin.isin = :isinCode");
			query.setParameter(QUERY_PARAM_ISIN_CODE, isinCode);

			List<Isin> isinList = query.list();

			if (!isinList.isEmpty()) {
				Isin isin = isinList.get(0);
				return isin.getObjid();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return "";
	}

	@SuppressWarnings("unchecked")
	public static String getProjectOid(String projectId) throws CSException {
		try {
			Session session = HibernateUtil.getSession();

			Query<GmsProjectDescription> query = session.createQuery("select project from GmsProjectDescription as project  where project.projectId = :projectId");
			query.setParameter(QUERY_PARAM_PROJECT_ID, projectId);

			List<GmsProjectDescription> projectList = query.list();

			if (!projectList.isEmpty()) {
				GmsProjectDescription project = projectList.get(0);
				return project.getObjid();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return "";
	}

	@SuppressWarnings("unchecked")
	public static String getProjectDetailOid(String projectOid, String isin) throws CSException {
		GmsDesc detail = null;
		try {
			Session session = HibernateUtil.getSession();

			Query<GmsDesc> query = session.createQuery("select detail from GmsDesc as detail, Isin isin where detail.isinOid = isin.objid and isin.isin = :isin and detail.projeOid = :projectOid");

			query.setParameter(QUERY_PARAM_PROJECT_OID, projectOid);
			query.setParameter(QUERY_PARAM_ISIN, isin);

			List<GmsDesc> detailList = query.list();

			if (!detailList.isEmpty()) {
				detail = detailList.get(0);
				return detail.getObjid();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	public static String getCouponOid(String isinOid) throws CSException {
		GmsCouponDesc coupon = null;
		try {
			Session session = HibernateUtil.getSession();

			Query<GmsCouponDesc> query = session.createQuery("select coupon from GmsCouponDesc as coupon where coupon.isinOid = :isinOid");
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);

			List<GmsCouponDesc> couponList = query.list();
			coupon = couponList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return coupon != null ? coupon.getObjid() : "";
	}

	@SuppressWarnings("unchecked")
	public static void validateIsin(String isin, String issuer) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		isinSP.put(PARAM_KEY_ISIN, isin);

		isinSP = ServiceExecuter.execute(isinSP);
		if (isinSP.isEmpty()) {
			throw new KSPException(H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isin });
		}

		try {
			Query<Isin> query = null;
			String detClassCode = "GMS";

			Session session = HibernateUtil.getSession();

			query = session.createQuery("select isin from Isin as isin, Member mbr where isin.mbrIdOid = mbr.objid and isin.detClassCode = :detClassCode and mbr.mbrId = :mbrId");
			query.setParameter(QUERY_PARAM_MBR_ID, issuer);
			query.setParameter(QUERY_PARAM_DET_CLASS_CODE, detClassCode);

			List<Isin> isinList = query.list();
			if (isinList.isEmpty())
				throw new KSPException(H162_errorCode, "ISIN ilgili ihraççıya ait olmalıdır!");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	@MksService(serviceName = MksServiceEnum.GS10_UPDATE_PROJECT)
	public SP updateProject(SP spIn) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();

			String msgIdOid = spIn.getAsString(PARAM_KEY_MSG_ID_OID);
			String contractorFirm = spIn.getAsString(PARAM_KEY_YUKLENICI_FIRMA);
			String startDate = spIn.getAsString(PARAM_KEY_BASLANGIC_TARIHI);
			String endDate = spIn.getAsString(PARAM_KEY_BITIS_TARIHI);
			String projectId = spIn.getAsString(PARAM_KEY_PROJE_KODU);
			String projectName = spIn.getAsString(PARAM_KEY_PROJE_ADI);
			String kapUrl = spIn.getAsString(PARAM_KEY_KAP_URL);
			String kapNotification = spIn.getAsString(PARAM_KEY_KAP_BILDIRIMI);
			String isinCode = spIn.getAsString(PARAM_KEY_ISIN_CODE);
			String issuer = spIn.getAsString(PARAM_KEY_IHRACCI_UYE);
			String projectOid = spIn.getAsString(PARAM_KEY_PROJE_OID);
			String check = spIn.getAsString(PARAM_KEY_CHECK);
			String sayac = spIn.getAsString(PARAM_KEY_SAYAC);

			if (kapNotification.length() < 10 || kapNotification.length() > 250)
				throw new KSPException("Kap Bildirimi alanı en az 10 en fazla 250 karakter uzunluğunda olmalıdır");

			if (!(MKKDateTimeUtil.isBeforeDate(new MKKDateTime(startDate), new MKKDateTime(endDate))))
				throw new KSPException(GS50_errorCode, "Başlangıç Tarihi, Bitiş Tarihinden önce olmalıdır.");

			validateIsin(isinCode, issuer);

			if (sayac.equals("1")) {

				GmsProjectDescription prj = new GmsProjectDescription();

				prj.setObjid(projectOid);
				prj.setProjectId(projectId);
				prj.setProjectName(projectName);
				prj.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(startDate));
				prj.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(endDate));
				prj.setContractorFirm(contractorFirm);
				prj.setKapUrl(kapUrl);
				prj.setKapNotification(kapNotification);
				prj.setRecordStatus(KSPConstants.STATUS_ACTIVE);

				session.update(prj);
				session.flush();

				GmsProjectFlatLog projectLog = new GmsProjectFlatLog();

				projectLog.setProjectId(projectId);
				projectLog.setProjectName(projectName);
				projectLog.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(startDate));
				projectLog.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(endDate));
				projectLog.setKapUrl(kapUrl);
				projectLog.setKapNotification(kapNotification);
				projectLog.setContractorFirm(contractorFirm);
				projectLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				projectLog.setMsdIdOid(msgIdOid);
				projectLog.setFlatProjectOid(projectOid);
				projectLog.setOpDate(new MKKDateTime().getDateTime());
				projectLog.setOpType(ErecConstants.OP_TYPE_UPDATE);

				session.save(projectLog);
				session.flush();
			}
			String detailOid = getProjectDetailOid(projectOid, isinCode);

			if (check.equals("1")) {

				if (detailOid == null) {

					GmsDesc projectDesc = new GmsDesc();

					projectDesc.setProjeOid(projectOid);
					projectDesc.setIsinOid(getIsinOid(isinCode));

					session.save(projectDesc);
					session.flush();
				}
			}
			else {

				if (detailOid != null) {
					GmsDesc projectDetail = session.get(GmsDesc.class, detailOid);
					projectDetail.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(projectDetail);
					session.flush();

					deleteGmsCouponDescAndTaksitliItfaAndTaksitliItfaEntries(getIsinOid(isinCode));

					// GMS_DESC, GMS_COUPON_DESC ve TAKSITLI_ITFA, TAKSITLI_ITFA_ENTRIES
				}

			}

			ErecUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);

			return spIn;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	/**
	 * Proje bilgilerini siler.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GS10_DELETE_PROJECT)
	public SP deleteProject(SP spIn) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();

			String msgIdOid = spIn.getAsString(PARAM_KEY_MSG_ID_OID);
			String projectOid = spIn.getAsString(PARAM_KEY_PROJE_OID);
			String detailOid = spIn.getAsString(PARAM_KEY_DETAIL_OID);

			// GS51
			Query<GmsFlatDescription> query = session.createQuery("select 1 from GmsPrimaryObligationRequest request where request.flatInfo.projectInfo.objid = :projectOid and request.opStat <> 'IP' ");
			query.setParameter(QUERY_PARAM_PROJECT_OID, projectOid);

			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.GS51_errorCode, "Asli Edim talep bilgisi iletilmemiş olmalıdır.");

			deleteGmsFlatDescription(projectOid);

			GmsProjectDescription project = session.get(GmsProjectDescription.class, projectOid);
			project.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(project);
			session.flush();

			GmsDesc projectDetail = session.get(GmsDesc.class, detailOid);
			projectDetail.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(projectDetail);
			session.flush();

			GmsProjectFlatLog projectLog = new GmsProjectFlatLog();
			projectLog.setProjectId(project.getProjectId());
			projectLog.setProjectName(project.getProjectName());
			projectLog.setStartDate(project.getStartDate());
			projectLog.setEndDate(project.getEndDate());
			projectLog.setKapUrl(project.getKapUrl());
			projectLog.setKapNotification(project.getKapNotification());
			projectLog.setContractorFirm(project.getContractorFirm());
			projectLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			projectLog.setMsdIdOid(msgIdOid);
			projectLog.setFlatProjectOid(projectOid);
			projectLog.setOpDate(new MKKDateTime().getDateTime());
			projectLog.setOpType(ErecConstants.OP_TYPE_DELETE);

			session.save(projectLog);
			session.flush();
			ErecUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);

			return spIn;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	/**
	 * Portal tarafindan kullanilmaktadir.
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.GS10_GET_PROJECT_LIST)
	public SP getProjectList(SP spIn) throws KSPException {
		SP result = new SP();

		try {
			String projectCode = spIn.getAsStringNotFound("PROJECT_CODE");

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select projectInfo");
			queryBuilder.append("  from GmsProjectDescription projectInfo ");

			if (StringUtils.isNotEmpty(projectCode))
				queryBuilder.append(" where projectInfo.projectId = :projectCode");

			Session session = HibernateUtil.getSession();
			Query<GmsProjectDescription> query = session.createQuery(queryBuilder.toString());

			if (StringUtils.isNotEmpty(projectCode))
				query.setParameter("projectCode", projectCode);

			GmsProjectDescription projectInfo;
			List<GmsProjectDescription> projectList = query.list();
			for (int i = 0; i < projectList.size(); i++) {
				projectInfo = projectList.get(i);
				result.put(PARAM_KEY_PROJECT_LIST, i, PARAM_KEY_OBJID, projectInfo.getObjid());
				result.put(PARAM_KEY_PROJECT_LIST, i, PARAM_KEY_PROJECT_CODE, projectInfo.getProjectId());
				result.put(PARAM_KEY_PROJECT_LIST, i, PARAM_KEY_PROJECT_NAME, projectInfo.getProjectName());
				result.put(PARAM_KEY_PROJECT_LIST, i, PARAM_KEY_CONTRACTOR_FIRM, projectInfo.getContractorFirm());
				result.put(PARAM_KEY_PROJECT_LIST, i, PARAM_KEY_START_DATE, MKKDateTimeUtil.formatAsDateSlash(projectInfo.getStartDate()));
				result.put(PARAM_KEY_PROJECT_LIST, i, PARAM_KEY_END_DATE, MKKDateTimeUtil.formatAsDateSlash(projectInfo.getEndDate()));
				result.put(PARAM_KEY_PROJECT_LIST, i, PARAM_KEY_KAP_NOTIFICATION, projectInfo.getKapNotification());
			}

			result.put("SUCCESS", "1");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return result;
	}

	private static void deleteGmsFlatDescription(String projectOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session
		        .createQuery("update GmsFlatDescription gfd set gfd.recordStatus = 'D' where gfd.projectInfo.objid = :projectOid");
		updateQuery.setParameter(QUERY_PARAM_PROJECT_OID, projectOid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteGmsFlatDescription [ %s ] >> %d record(s) deleted", projectOid, updatedRecordCount));
	}

	private static void deleteGmsCouponDescAndTaksitliItfaAndTaksitliItfaEntries(String isinOid) throws DaoException {
		deleteGmsCouponDesc(isinOid);
		deleteTaksitliItfa(isinOid);
		deleteTaksitliItfaEntries(isinOid);
	}

	private static void deleteGmsCouponDesc(String isinOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update GmsCouponDesc gcd set gcd.recordStatus = 'D' where gcd.isinOid = :isinOid");
		updateQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteGmsCouponDesc [ %s ] >> %d record(s) deleted", isinOid, updatedRecordCount));
	}

	public static void deleteTaksitliItfa(String isinOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update TaksitliItfa ti set ti.recordStatus = 'D' where ti.isinOid=:isinOid");
		updateQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteTaksitliItfa [ %s ] >> %d record(s) deleted", isinOid, updatedRecordCount));
	}

	public static void deleteTaksitliItfaEntries(String isinOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update TaksitliItfaEntries tie set tie.recordStatus = 'D' where tie.isinOid = :isinOid");
		updateQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteTaksitliItfaEntries [ %s ] >> %d record(s) deleted", isinOid, updatedRecordCount));
	}

}
