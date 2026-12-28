package tr.com.mkk.ksp.erec.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.erec.orm.GmsDesc;
import tr.com.mkk.ksp.erec.orm.GmsProjectDescription;

public class GMProjectInfoAU extends AuroraScreenUI {

	/**
	 * serviceName MKK_GMS_GET_PROJECT_INFO
	 * 
	 * @param paramBag
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GMS_GET_PROJECT_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GMS_GET_PROJECT_INFO)
 public static CSBag getProjectInfo(CSBag paramBag) throws CSException {

		CSBag outBag = new CSBag();

		String isinCode = paramBag.get("ISIN_CODE").toString();
		String projectCode = paramBag.get("PROJECT_NAME").toString();

		GmsProjectDescription gpd = null;
		GmsDesc gd = null;

		try {

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select gpd, gd ");
			queryBuilder.append("  from GmsProjectDescription gpd, GmsDesc gd,Isin isin");
			queryBuilder.append(" where gd.projeOid = gpd.objid ");
			queryBuilder.append(" 	and gd.isinOid = isin.objid ");
			queryBuilder.append("   and gd.opType  = 'A' ");
			queryBuilder.append("   and gd.opStat  = 'ON' ");

			if (StringUtils.isNotBlank(isinCode))
				queryBuilder.append(" and isin.isin = :isinCode ");
			if (StringUtils.isNotBlank(projectCode))
				queryBuilder.append(" and gpd.projectId = :projectId ");
			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			if (StringUtils.isNotBlank(isinCode))
				query.setParameter("isinCode", isinCode);
			if (StringUtils.isNotBlank(projectCode))
				query.setParameter("projectId", projectCode);

			List<Object[]> ProjectDetailList = query.list();

			for (int i = 0; i < ProjectDetailList.size(); i++) {

				gpd = (GmsProjectDescription) ProjectDetailList.get(i)[0];
				gd = (GmsDesc) ProjectDetailList.get(i)[1];

				outBag.put("PROJECT_NAME", gpd.getProjectName());
				outBag.put("PROJECT_START_DATE", MKKDateTimeUtil.formatAsDateSlash(gpd.getStartDate()));
				outBag.put("PROJECT_END_DATE", MKKDateTimeUtil.formatAsDateSlash(gpd.getEndDate()));

				outBag.put("APPLICATION_START_DATE", MKKDateTimeUtil.formatAsDateSlash(gd.getAsliEdimBaslangicTarihi()));
				outBag.put("APPLICATION_END_DATE", MKKDateTimeUtil.formatAsDateSlash(gd.getAsliEdimBitisTarihi()));
				outBag.put("SALES_PERIOD", gd.getSatisVaadiSuresi() != null ? gd.getSatisVaadiSuresi().intValue() : 0);
				outBag.put("LAST_CANCELATION_DATE", MKKDateTimeUtil.formatAsDateSlash(gd.getAsliEdimVazgecmeTarihi()));
				outBag.put("IFA_START_DATE", MKKDateTimeUtil.formatAsDateSlash(gd.getAsliEdimIfaBaslangicTarihi()));
				outBag.put("IFA_END_DATE", MKKDateTimeUtil.formatAsDateSlash(gd.getAsliEdimIfaBitisTarihi()));
				outBag.put("TALI_EDIM_START_DATE", MKKDateTimeUtil.formatAsDateSlash(gd.getTaliEdimIfaBaslangicTarihi()));
				outBag.put("TALI_EDIM_END_DATE", MKKDateTimeUtil.formatAsDateSlash(gd.getTaliEdimIfaBitisTarihi()));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
