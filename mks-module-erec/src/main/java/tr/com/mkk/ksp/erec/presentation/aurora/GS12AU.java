package tr.com.mkk.ksp.erec.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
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
import tr.com.mkk.ksp.erec.orm.GmsFlatDescription;

public class GS12AU extends AuroraScreenUI {

	/**
	 * Service Name : MKK_GS12_LIST_FLAT_INFO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS12_LIST_FLAT_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GS12_LIST_FLAT_INFO)
 public static CSBag listFlatInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String projeKodu = inBag.get("PROJE_KODU").toString();
			String isin = inBag.get("ISIN_CODE").toString();
			String blok = inBag.get("BLOK").toString();
			String katNo = inBag.get("KAT_NO").toString();
			String daireNo = inBag.get("DAIRE_NO").toString();
			String brutMetre = inBag.get("BRUT_METRE").toString();
			String netMetre = inBag.get("NET_METRE").toString();
			String sertifikaAdedi = inBag.get("SERTIFIKA_ADEDI").toString();
			String ihracciUye = inBag.get("IHRACCI_UYE").toString();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select flatInfo, isin.isin");
			queryBuilder.append(" from GmsFlatDescription flatInfo, GmsDesc detail, Isin isin, Member mbr, GmsProjectDescription prj");
			queryBuilder.append(" where flatInfo.projectInfo.objid = prj.objid ");
			queryBuilder.append("   and prj.objid = detail.projeOid ");
			queryBuilder.append("   and detail.isinOid = flatInfo.isinOid ");
			queryBuilder.append("   and isin.objid = detail.isinOid ");
			queryBuilder.append("   and mbr.objid = isin.mbrIdOid ");
			queryBuilder.append("   and detail.opType = 'A' ");

			if (StringUtils.isNotBlank(ihracciUye))
				queryBuilder.append("   and mbr.mbrId = :ihracciUye ");

			if (StringUtils.isNotBlank(projeKodu))
				queryBuilder.append(" and flatInfo.projectInfo.projectId = :projeKodu");

			if (StringUtils.isNotBlank(isin))
				queryBuilder.append(" and isin.isin = :isin");

			if (StringUtils.isNotBlank(blok))
				queryBuilder.append(" and flatInfo.blok = :blok");

			if (StringUtils.isNotBlank(katNo))
				queryBuilder.append(" and flatInfo.katNo = :katNo");

			if (StringUtils.isNotBlank(daireNo))
				queryBuilder.append(" and flatInfo.daireNo = :daireNo");

			if (StringUtils.isNotBlank(brutMetre) && !StringUtils.equals(brutMetre, "0.00"))
				queryBuilder.append(" and flatInfo.brutMetre = :brutMetre");

			if (StringUtils.isNotBlank(netMetre) && !StringUtils.equals(netMetre, "0.00"))
				queryBuilder.append(" and flatInfo.netMetre = :netMetre");

			if (StringUtils.isNotBlank(sertifikaAdedi))
				queryBuilder.append(" and flatInfo.sertifikaAdedi = :sertifikaAdedi");

			queryBuilder.append(" order by flatInfo.projectInfo.projectName, isin.isin, flatInfo.blok, flatInfo.daireNo");

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			if (StringUtils.isNotBlank(projeKodu))
				query.setParameter("projeKodu", projeKodu);

			if (StringUtils.isNotBlank(isin))
				query.setParameter("isin", isin);

			if (StringUtils.isNotBlank(blok))
				query.setParameter("blok", blok);

			if (StringUtils.isNotBlank(katNo))
				query.setParameter("katNo", katNo);

			if (StringUtils.isNotBlank(daireNo))
				query.setParameter("daireNo", daireNo);

			if (StringUtils.isNotBlank(brutMetre) && !StringUtils.equals(brutMetre, "0.00"))
				query.setParameter("brutMetre", brutMetre);

			if (StringUtils.isNotBlank(netMetre) && !StringUtils.equals(netMetre, "0.00"))
				query.setParameter("netMetre", netMetre);

			if (StringUtils.isNotBlank(sertifikaAdedi))
				query.setParameter("sertifikaAdedi", sertifikaAdedi);

			if (StringUtils.isNotBlank(ihracciUye))
				query.setParameter("ihracciUye", ihracciUye);

			String isinName = "";
			GmsFlatDescription flatInfo;

			List<Object[]> flatInfoList = query.list();

			for (int i = 0; i < flatInfoList.size(); i++) {
				flatInfo = (GmsFlatDescription) flatInfoList.get(i)[0];
				isinName = String.valueOf(flatInfoList.get(i)[1]);
				outBag.put("FLAT_INFO_LIST", i, "FLAT_OID", flatInfo.getObjid());
				outBag.put("FLAT_INFO_LIST", i, "PROJECT_NAME", flatInfo.getProjectInfo().getProjectName());
				outBag.put("FLAT_INFO_LIST", i, "PROJECT_ID", flatInfo.getProjectInfo().getProjectId());
				outBag.put("FLAT_INFO_LIST", i, "ISIN_CODE", isinName);
				outBag.put("FLAT_INFO_LIST", i, "BLOCK", flatInfo.getBlok());
				outBag.put("FLAT_INFO_LIST", i, "FLOOR_NO", flatInfo.getKatNo());
				outBag.put("FLAT_INFO_LIST", i, "FLAT_NO", flatInfo.getDaireNo());
				outBag.put("FLAT_INFO_LIST", i, "GROSS_M2", String.valueOf(flatInfo.getBrutMetre()));
				outBag.put("FLAT_INFO_LIST", i, "NET_M2", String.valueOf(flatInfo.getNetMetre()));
				outBag.put("FLAT_INFO_LIST", i, "CERTIFICATE_COUNT", String.valueOf(flatInfo.getSertifikaAdedi()));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_GS12_FLAT_DEFINITION
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS12_FLAT_DEFINITION)
 public static CSBag newFlatReq(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String purpose = ErecConstants.PURPOSE_GS12_NEW_FLAT_REQ;

			SP messageSP = createMessage(inBag, KSPConstants.GS, purpose);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.GS12_FLAT_DEFINITION);
			serviceSP.put("MBR_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			serviceSP.putAll(messageSP);

			serviceSP.put("PROJE_KODU", inBag.existsBagKey("PROJE_KODU") ? inBag.get("PROJE_KODU").toString() : "");
			serviceSP.put("BLOK", inBag.existsBagKey("BLOK") ? inBag.get("BLOK").toString() : "");
			serviceSP.put("KAT_NO", inBag.existsBagKey("KAT_NO") ? inBag.get("KAT_NO").toString() : "");
			serviceSP.put("DAIRE_NO", inBag.existsBagKey("DAIRE_NO") ? inBag.get("DAIRE_NO").toString() : "");
			serviceSP.put("BRUT_METRE", inBag.existsBagKey("BRUT_METRE") ? inBag.get("BRUT_METRE").toString() : "");
			serviceSP.put("NET_METRE", inBag.existsBagKey("NET_METRE") ? inBag.get("NET_METRE").toString() : "");
			serviceSP.put("SERTIFIKA_ADEDI", inBag.existsBagKey("SERTIFIKA_ADEDI") ? inBag.get("SERTIFIKA_ADEDI").toString() : "");
			serviceSP.put("ISIN_CODE", inBag.existsBagKey("ISIN_CODE") ? inBag.get("ISIN_CODE").toString() : "");
			serviceSP.put("MSG_ID_OID", messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			ServiceExecuter.execute(serviceSP);

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_GS12_UPDATE_FLAT
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS12_UPDATE_FLAT)
 public static CSBag updateFlatReq(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout = new SP();
		try {
			String purpose = ErecConstants.PURPOSE_GS12_UPDATE_FLAT_REQ;

			SP messageSP = createMessage(inBag, KSPConstants.GS, purpose);
			SPUtil.copyCSBagIntoSP(inBag, spout);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.GS12_UPDATE_FLAT);
			serviceSP.putAll(messageSP);
			serviceSP.put("MBR_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			boolean checkedRecordExists = false;
			for (int i = 0; i < inBag.getSize("FLAT_INFO_LIST"); i++) {
				if (inBag.get("FLAT_INFO_LIST", i, "CHECK").toString().equals("1")) {
					serviceSP.put("MSG_ID_OID", messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					serviceSP.put("PROJECT_NAME", inBag.get("FLAT_INFO_LIST", i, "PROJECT_NAME").toString());
					serviceSP.put("PROJECT_ID", inBag.get("FLAT_INFO_LIST", i, "PROJECT_ID").toString());
					serviceSP.put("BLOCK", inBag.get("FLAT_INFO_LIST", i, "BLOCK").toString());
					serviceSP.put("FLAT_NO", inBag.get("FLAT_INFO_LIST", i, "FLAT_NO").toString());
					serviceSP.put("FLOOR_NO", inBag.get("FLAT_INFO_LIST", i, "FLOOR_NO").toString());
					serviceSP.put("GROSS_M2", inBag.get("FLAT_INFO_LIST", i, "GROSS_M2").toString());
					serviceSP.put("NET_M2", inBag.get("FLAT_INFO_LIST", i, "NET_M2").toString());
					serviceSP.put("CERTIFICATE_COUNT", inBag.get("FLAT_INFO_LIST", i, "CERTIFICATE_COUNT").toString());
					serviceSP.put("FLAT_OID", inBag.get("FLAT_INFO_LIST", i, "FLAT_OID").toString());
					serviceSP.put("ISIN_CODE", inBag.get("FLAT_INFO_LIST", i, "ISIN_CODE").toString());
					spout = ServiceExecuter.execute(serviceSP);
					checkedRecordExists = true;
				}

			}
			if (!checkedRecordExists)
				ExceptionHandler.throwCSException("İşleme devam edebilmek için lütfen kayıt seçiniz.");
			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_GS12_DELETE_FLAT
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS12_DELETE_FLAT)
 public static CSBag deleteFlatReq(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout = new SP();
		try {
			String purpose = ErecConstants.PURPOSE_GS12_DELETE_FLAT_REQ;

			SP messageSP = createMessage(inBag, KSPConstants.GS, purpose);
			SPUtil.copyCSBagIntoSP(inBag, spout);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.GS12_DELETE_FLAT);
			serviceSP.putAll(messageSP);
			serviceSP.put("MBR_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			boolean checkedRecordExists = false;
			for (int i = 0; i < inBag.getSize("FLAT_INFO_LIST"); i++) {
				if (inBag.get("FLAT_INFO_LIST", i, "CHECK").toString().equals("1")) {
					serviceSP.put("MSG_ID_OID", messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					serviceSP.put("PROJECT_ID", inBag.get("FLAT_INFO_LIST", i, "PROJECT_ID").toString());
					serviceSP.put("BLOCK", inBag.get("FLAT_INFO_LIST", i, "BLOCK").toString());
					serviceSP.put("FLAT_NO", inBag.get("FLAT_INFO_LIST", i, "FLAT_NO").toString());
					serviceSP.put("FLOOR_NO", inBag.get("FLAT_INFO_LIST", i, "FLOOR_NO").toString());
					serviceSP.put("GROSS_M2", inBag.get("FLAT_INFO_LIST", i, "GROSS_M2").toString());
					serviceSP.put("NET_M2", inBag.get("FLAT_INFO_LIST", i, "NET_M2").toString());
					serviceSP.put("CERTIFICATE_COUNT", inBag.get("FLAT_INFO_LIST", i, "CERTIFICATE_COUNT").toString());
					serviceSP.put("FLAT_OID", inBag.get("FLAT_INFO_LIST", i, "FLAT_OID").toString());
					spout = ServiceExecuter.execute(serviceSP);
					checkedRecordExists = true;
				}

			}

			if (!checkedRecordExists)
				ExceptionHandler.throwCSException("İşleme devam edebilmek için lütfen kayıt seçiniz.");

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
