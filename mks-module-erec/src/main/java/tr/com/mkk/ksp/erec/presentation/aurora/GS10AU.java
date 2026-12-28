package tr.com.mkk.ksp.erec.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BASLANGIC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BITIS_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DETAIL_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAP_BILDIRIMI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAP_URL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJE_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAYAC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YUKLENICI_FIRMA;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROJE_KODU;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.orm.GmsDesc;
import tr.com.mkk.ksp.erec.orm.GmsProjectDescription;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.Isin;



public class GS10AU extends AuroraScreenUI {
	/**
	 * Service Name : MKK_GS10_GET_PROJECT
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	private static final String EXCEPTION_CHECK_ISIN = "İşleme devam edebilmek için lütfen ISIN seçiniz.";

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS10_GET_PROJECT, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GS10_GET_PROJECT)
	public static CSBag getProject(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String projeKodu = inBag.get(PARAM_KEY_PROJE_KODU).toString();
			String detClassCode = "GMS";

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select projectInfo");
			queryBuilder.append(" from GmsProjectDescription projectInfo ");
			queryBuilder.append("where projectInfo.projectId = :projeKodu");

			Session session = HibernateUtil.getSession();
			Query<GmsProjectDescription> query = session.createQuery(queryBuilder.toString());

			if (StringUtils.isNotBlank(projeKodu))
				query.setParameter(QUERY_PARAM_PROJE_KODU, projeKodu);

			List<GmsProjectDescription> projectList = query.list();
			GmsProjectDescription projectInfo = null;
			for (int i = 0; i < projectList.size(); i++) {
				projectInfo = projectList.get(i);
				outBag.put(PARAM_KEY_PROJE_ADI, projectInfo.getProjectName());
				outBag.put(PARAM_KEY_BASLANGIC_TARIHI, MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseOracleDateTimeFormattedString(projectInfo.getStartDate().toString())));
				outBag.put(PARAM_KEY_BITIS_TARIHI, MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseOracleDateTimeFormattedString(projectInfo.getEndDate().toString())));
				outBag.put(PARAM_KEY_YUKLENICI_FIRMA, projectInfo.getContractorFirm());
				outBag.put(PARAM_KEY_KAP_URL, projectInfo.getKapUrl());
				outBag.put(PARAM_KEY_PROJE_OID, projectInfo.getObjid());
				outBag.put(PARAM_KEY_KAP_BILDIRIMI, projectInfo.getKapNotification());

			}

			queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct mbr ");
			queryBuilder.append(" from GmsProjectDescription projectInfo, GmsDesc detail, Isin isin, Member mbr ");
			queryBuilder.append("where projectInfo.objid = detail.projeOid ");
			queryBuilder.append("  and isin.objid = detail.isinOid ");
			queryBuilder.append("  and mbr.objid = isin.mbrIdOid  ");
			queryBuilder.append("  and isin.detClassCode = :detClassCode ");
			queryBuilder.append("  and projectInfo.projectId = :projeKodu");

			Query<Member> queryMember = session.createQuery(queryBuilder.toString());

			queryMember.setParameter(QUERY_PARAM_PROJE_KODU, projeKodu);
			queryMember.setParameter(QUERY_PARAM_DET_CLASS_CODE, detClassCode);

			List<Member> memberList = queryMember.list();
			Member memberInfo = null;
			for (int i = 0; i < memberList.size(); i++) {
				memberInfo = memberList.get(i);
				outBag.put(PARAM_KEY_IHRACCI_UYE, memberInfo.getMbrId());
			}

			queryBuilder = new StringBuilder();
			queryBuilder.append("select projectDetail ");
			queryBuilder.append(" from GmsProjectDescription projectInfo, GmsDesc projectDetail, Isin isin ");
			queryBuilder.append("where projectInfo.objid = projectDetail.projeOid ");
			queryBuilder.append("  and isin.objid = projectDetail.isinOid ");
			queryBuilder.append("  and projectInfo.projectId = :projeKodu");

			Query<GmsDesc> queryGmsDesc = session.createQuery(queryBuilder.toString());

			queryGmsDesc.setParameter(QUERY_PARAM_PROJE_KODU, projeKodu);

			List<GmsDesc> detailList = queryGmsDesc.list();
			GmsDesc detailInfo = null;
			for (int i = 0; i < detailList.size(); i++) {
				detailInfo = detailList.get(i);
				outBag.put(PARAM_KEY_DETAIL_OID, detailInfo.getObjid());
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_GS10_LIST_ISINS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS10_LIST_ISINS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GS10_LIST_ISINS)
	public static CSBag listIsins(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Query<Isin> queryIsin = null;
			String mbrId = inBag.get(PARAM_KEY_IHRACCI_UYE).toString();
			String projeKodu = inBag.get(PARAM_KEY_PROJE_KODU).toString();
			String detClassCode = "GMS";

			Session session = HibernateUtil.getSession();

			queryIsin = session.createQuery("select isin from Isin as isin, Member mbr where isin.mbrIdOid = mbr.objid and isin.detClassCode = :detClassCode and mbr.mbrId = :mbrId");

			queryIsin.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			queryIsin.setParameter(QUERY_PARAM_DET_CLASS_CODE, detClassCode);

			List<Isin> isinList = queryIsin.list();
			
			Query<?> query = session.createQuery("select 1 from GmsDesc detail, GmsProjectDescription project, Isin isin where project.objid = detail.projeOid and detail.isinOid = isin.objid and isin.isin = :isin and project.projectId = :projeKodu");
			int count = 0;
			for (Isin isin : isinList) {
				query.setParameter(QUERY_PARAM_ISIN, isin.getIsin());
				query.setParameter(QUERY_PARAM_PROJE_KODU, projeKodu);

				String check = "0";
				if (!query.list().isEmpty())
					check = "1";

				outBag.put(PARAM_KEY_ISIN_LIST, count, PARAM_KEY_ISIN_CODE, isin.getIsin());
				outBag.put(PARAM_KEY_ISIN_LIST, count, PARAM_KEY_CHECK, check);
				count++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Service Name : MKK_GS10_CREATE_PROJECT
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS10_CREATE_PROJECT)
	public static CSBag createProjectReq(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout = new SP();
		try {
			SP messageSP = createMessage(inBag, KSPConstants.GS, ErecConstants.PURPOSE_GS10_NEW_PROJECT_REQ);
			SPUtil.copyCSBagIntoSP(inBag, spout);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.GS10_CREATE_PROJECT);
			serviceSP.putAll(messageSP);

			int sayac = 0;
			boolean checkedRecordExists = false;
			serviceSP.put(PARAM_KEY_LIST_SIZE, inBag.getSize(PARAM_KEY_ISIN_LIST));
			for (int i = 0; i < inBag.getSize(PARAM_KEY_ISIN_LIST); i++) {
				if (inBag.get(PARAM_KEY_ISIN_LIST, i, PARAM_KEY_CHECK).toString().equals("1")) {
					sayac++;
					String isinCode = inBag.get(PARAM_KEY_ISIN_LIST, i, PARAM_KEY_ISIN_CODE).toString();
					serviceSP.put(PARAM_KEY_ISIN_CODE, isinCode);
					serviceSP.put(PARAM_KEY_MSG_ID_OID, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					serviceSP.put(PARAM_KEY_YUKLENICI_FIRMA, inBag.existsBagKey(PARAM_KEY_YUKLENICI_FIRMA) ? inBag.get(PARAM_KEY_YUKLENICI_FIRMA).toString() : "");
					serviceSP.put(PARAM_KEY_BASLANGIC_TARIHI, inBag.existsBagKey(PARAM_KEY_BASLANGIC_TARIHI) ? inBag.get(PARAM_KEY_BASLANGIC_TARIHI).toString() : "");
					serviceSP.put(PARAM_KEY_BITIS_TARIHI, inBag.existsBagKey(PARAM_KEY_BITIS_TARIHI) ? inBag.get(PARAM_KEY_BITIS_TARIHI).toString() : "");
					serviceSP.put(PARAM_KEY_PROJE_KODU, inBag.existsBagKey(PARAM_KEY_PROJE_KODU) ? inBag.get(PARAM_KEY_PROJE_KODU).toString() : "");
					serviceSP.put(PARAM_KEY_PROJE_ADI, inBag.existsBagKey(PARAM_KEY_PROJE_ADI) ? inBag.get(PARAM_KEY_PROJE_ADI).toString() : "");
					serviceSP.put(PARAM_KEY_KAP_URL, inBag.existsBagKey(PARAM_KEY_KAP_URL) ? inBag.get(PARAM_KEY_KAP_URL).toString() : "");
					serviceSP.put(PARAM_KEY_KAP_BILDIRIMI, inBag.existsBagKey(PARAM_KEY_KAP_BILDIRIMI) ? inBag.get(PARAM_KEY_KAP_BILDIRIMI).toString() : "");
					serviceSP.put(PARAM_KEY_IHRACCI_UYE, inBag.existsBagKey(PARAM_KEY_IHRACCI_UYE) ? inBag.get(PARAM_KEY_IHRACCI_UYE).toString() : "");
					serviceSP.put(PARAM_KEY_SAYAC, sayac);

					ServiceExecuter.execute(serviceSP);

					checkedRecordExists = true;
				}
			}

			if (!checkedRecordExists)
				ExceptionHandler.throwCSException(EXCEPTION_CHECK_ISIN);

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_GS10_UPDATE_PROJECT
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS10_UPDATE_PROJECT)
	public static CSBag updateProjectReq(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String projectCode = inBag.existsBagKey(PARAM_KEY_PROJE_KODU) ? inBag.get(PARAM_KEY_PROJE_KODU).toString() : "";
			String projectName = inBag.existsBagKey(PARAM_KEY_PROJE_ADI) ? inBag.get(PARAM_KEY_PROJE_ADI).toString() : "";
			String startDate = inBag.existsBagKey(PARAM_KEY_BASLANGIC_TARIHI) ? inBag.get(PARAM_KEY_BASLANGIC_TARIHI).toString() : "";
			String endDate = inBag.existsBagKey(PARAM_KEY_BITIS_TARIHI) ? inBag.get(PARAM_KEY_BITIS_TARIHI).toString() : "";
			String contractorFirm = inBag.existsBagKey(PARAM_KEY_YUKLENICI_FIRMA) ? inBag.get(PARAM_KEY_YUKLENICI_FIRMA).toString() : "";
			String kapUrl = inBag.existsBagKey(PARAM_KEY_KAP_URL) ? inBag.get(PARAM_KEY_KAP_URL).toString() : "";
			String kapNotification = inBag.existsBagKey(PARAM_KEY_KAP_BILDIRIMI) ? inBag.get(PARAM_KEY_KAP_BILDIRIMI).toString() : "";
			String issuer = inBag.existsBagKey(PARAM_KEY_IHRACCI_UYE) ? inBag.get(PARAM_KEY_IHRACCI_UYE).toString() : "";
			String projectOid = inBag.existsBagKey(PARAM_KEY_PROJE_OID) ? inBag.get(PARAM_KEY_PROJE_OID).toString() : "";

			SP messageSP = createMessage(inBag, KSPConstants.GS, ErecConstants.PURPOSE_GS10_UPDATE_PROJECT_REQ);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.GS10_UPDATE_PROJECT);
			serviceSP.putAll(messageSP);

			int sayac = 0;
			boolean checkedRecordExists = false;
			serviceSP.put(PARAM_KEY_LIST_SIZE, inBag.getSize(PARAM_KEY_ISIN_LIST));
			for (int i = 0; i < inBag.getSize(PARAM_KEY_ISIN_LIST); i++) {
				sayac++;
				String isinCode = inBag.get(PARAM_KEY_ISIN_LIST, i, PARAM_KEY_ISIN_CODE).toString();
				serviceSP.put(PARAM_KEY_ISIN_CODE, isinCode);
				serviceSP.put(PARAM_KEY_MSG_ID_OID, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
				serviceSP.put(PARAM_KEY_YUKLENICI_FIRMA, contractorFirm);
				serviceSP.put(PARAM_KEY_BASLANGIC_TARIHI, startDate);
				serviceSP.put(PARAM_KEY_BITIS_TARIHI, endDate);
				serviceSP.put(PARAM_KEY_PROJE_KODU, projectCode);
				serviceSP.put(PARAM_KEY_PROJE_ADI, projectName);
				serviceSP.put(PARAM_KEY_KAP_URL, kapUrl);
				serviceSP.put(PARAM_KEY_KAP_BILDIRIMI, kapNotification);
				serviceSP.put(PARAM_KEY_IHRACCI_UYE, issuer);
				serviceSP.put(PARAM_KEY_PROJE_OID, projectOid);
				serviceSP.put(PARAM_KEY_CHECK, inBag.get(PARAM_KEY_ISIN_LIST, i, PARAM_KEY_CHECK).toString());
				serviceSP.put(PARAM_KEY_SAYAC, sayac);
				ServiceExecuter.execute(serviceSP);
				checkedRecordExists = true;
			}

			if (!checkedRecordExists)
				ExceptionHandler.throwCSException(EXCEPTION_CHECK_ISIN);

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_GS10_DELETE_PROJECT
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS10_DELETE_PROJECT, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GS10_DELETE_PROJECT)
	public static CSBag deleteProjectReq(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP messageSP = createMessage(inBag, KSPConstants.GS, ErecConstants.PURPOSE_GS10_DELETE_PROJECT_REQ);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.GS10_DELETE_PROJECT);
			serviceSP.putAll(messageSP);

			boolean checkedRecordExists = false;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_ISIN_LIST); i++) {
				if (inBag.get(PARAM_KEY_ISIN_LIST, i, PARAM_KEY_CHECK).toString().equals("1")) {
					serviceSP.put(PARAM_KEY_MSG_ID_OID, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					serviceSP.put(PARAM_KEY_PROJE_OID, inBag.existsBagKey(PARAM_KEY_PROJE_OID) ? inBag.get(PARAM_KEY_PROJE_OID).toString() : "");
					serviceSP.put(PARAM_KEY_DETAIL_OID, inBag.existsBagKey(PARAM_KEY_DETAIL_OID) ? inBag.get(PARAM_KEY_DETAIL_OID).toString() : "");
					ServiceExecuter.execute(serviceSP);
					checkedRecordExists = true;
				}
			}

			if (!checkedRecordExists)
				ExceptionHandler.throwCSException(EXCEPTION_CHECK_ISIN);

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
