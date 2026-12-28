package tr.com.mkk.ksp.erec.presentation.aurora;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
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
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequest;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author havar
 *
 */

public class GS26AU extends AuroraScreenUI {

	/**
	 * MKK_GS26_GET_ISSUER_PRIMARY_OBL_ENTRIES
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS26_GET_ISSUER_PRIMARY_OBL_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GS26_GET_ISSUER_PRIMARY_OBL_ENTRIES)
 public static CSBag getIssuerEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			boolean opStatKG = inBag.existsBagKey("APPROVAL") ? inBag.get("APPROVAL").toBoolean() : true;
			boolean opStatRG = inBag.existsBagKey("REJECTION") ? inBag.get("REJECTION").toBoolean() : true;
			String projectCode = inBag.existsBagKey("PROJECT_NO") ? inBag.get("PROJECT_NO").toString() : "";
			String block = inBag.existsBagKey("BLOCK") ? inBag.get("BLOCK").toString() : "";
			String flatNo = inBag.existsBagKey("NO") ? inBag.get("NO").toString() : "";
			String isin = inBag.existsBagKey("ISIN") ? inBag.get("ISIN").toString() : "";

			String mbrId = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			Member member = (Member) new MemberModel().findByMbrId(mbrId);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select gpor , aim.mbrAccNo ");
			queryBuilder.append(" from GmsPrimaryObligationRequest gpor, AccsInMbr aim");
			queryBuilder.append(" where aim.account.objid = gpor.accIdOid and gpor.opStat in :opStat ");
			queryBuilder.append(" and gpor.isinMicInfo.isin.mbrIdOid = :mbrOid ");

			if (StringUtils.isNotBlank(projectCode))
				queryBuilder.append(" and gpor.flatInfo.projectInfo.projectId = :projectCode ");

			if (StringUtils.isNotBlank(block))
				queryBuilder.append(" and gpor.flatInfo.blok = :block ");

			if (StringUtils.isNotBlank(flatNo))
				queryBuilder.append(" and gpor.flatInfo.daireNo = :flatNo ");

			if (StringUtils.isNotBlank(isin))
				queryBuilder.append(" and gpor.isinMicInfo.isin.isin = :isin ");

			queryBuilder.append(" order by gpor.flatInfo, gpor.opDate");

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			ArrayList<String> op_stats = new ArrayList<>();
			if (opStatKG)
				op_stats.add(ErecConstants.OP_STAT_KABUL_GIRIS);
			if (opStatRG)
				op_stats.add(ErecConstants.OP_STAT_RED_GIRIS);

			query.setParameterList("opStat", op_stats);

			if (StringUtils.isNotBlank(projectCode))
				query.setParameter("projectCode", projectCode);

			if (StringUtils.isNotBlank(block))
				query.setParameter("block", block);

			if (StringUtils.isNotBlank(flatNo))
				query.setParameter("flatNo", flatNo);

			if (StringUtils.isNotBlank(isin))
				query.setParameter("isin", isin);

			query.setParameter("mbrOid", member.getObjid());

			GmsPrimaryObligationRequest gpor;
			String tempAccNo = "";
			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				gpor = (GmsPrimaryObligationRequest) list.get(i)[0];
				tempAccNo = String.valueOf(list.get(i)[1]);
				outBag.put("REQUEST", i, "OBJID", gpor.getObjid());
				outBag.put("REQUEST", i, "YK_APPLICATION_DATE", MKKDateTimeUtil.formatAsDateTimeDot(gpor.getRequestDate()));
				outBag.put("REQUEST", i, "APPLICATION_DATE", MKKDateTimeUtil.formatAsDateTimeDot(gpor.getOpDate()));
				outBag.put("REQUEST", i, "ISIN", gpor.getIsinMicInfo().getIsin().getIsin());
				outBag.put("REQUEST", i, "BLOCK", gpor.getFlatInfo().getBlok());
				outBag.put("REQUEST", i, "FLOOR", gpor.getFlatInfo().getKatNo());
				outBag.put("REQUEST", i, "NO", gpor.getFlatInfo().getDaireNo());
				outBag.put("REQUEST", i, "SERTIFICATE_COUNT", String.valueOf(gpor.getFlatInfo().getSertifikaAdedi()));
				outBag.put("REQUEST", i, "MEMBER", gpor.getMemberInfo().getMbrId());
				outBag.put("REQUEST", i, "ACCOUNT_NUMBER", tempAccNo);
				outBag.put("REQUEST", i, "FLAT_OBJID", gpor.getFlatInfo().getObjid());
				outBag.put("REQUEST", i, "OP_STAT_DESC", gpor.getOpStat().equals(ErecConstants.OP_STAT_KABUL_GIRIS) ? "KABUL" : "RED");
				outBag.put("REQUEST", i, "OP_STAT", gpor.getOpStat());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_GS26_APPROVE_ISSUER_ENTRY
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS26_APPROVE_ISSUER_ENTRY)
 public static CSBag approveIssuerEntry(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout = null;

		try {
			String opStat = inbag.existsBagKey("OP_STAT") ? inbag.get("OP_STAT").toString() : "";
			String purpose = null;

			if (opStat.equals(ErecConstants.OP_STAT_KABUL_GIRIS))
				purpose = ErecConstants.PURPOSE_GS26_APPROVE_ACCEPTANCE_OF_ISSUER;
			if (opStat.equals(ErecConstants.OP_STAT_RED_GIRIS))
				purpose = ErecConstants.PURPOSE_GS26_APPROVE_REFUSAL_OF_ISSUER;

			spout = createMessage(inbag, KSPConstants.GS, purpose);

			SPUtil.copyCSBagIntoSP(inbag, spout);
			spout.put("MBR_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spout.put("MSG_ID_OID", spout.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			spout.setServiceName(MksServiceEnum.GS26_APPROVE_ISSUER_ENTRY);
			ServiceExecuter.execute(spout);

			createSuccessScreenMessage(outBag, spout.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;

	}

	/**
	 * MKK_GS26_REJECT_ISSUER_ENTRY
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GS26_REJECT_ISSUER_ENTRY)
 public static CSBag rejectIssuerEntry(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout;

		try {

			String opStat = inbag.existsBagKey("OP_STAT") ? inbag.get("OP_STAT").toString() : "";
			String purpose = null;

			if (opStat.equals(ErecConstants.OP_STAT_KABUL_GIRIS))
				purpose = ErecConstants.PURPOSE_GS26_CANCEL_ACCEPTANCE_OF_ISSUER;
			if (opStat.equals(ErecConstants.OP_STAT_RED_GIRIS))
				purpose = ErecConstants.PURPOSE_GS26_CANCEL_REFUSAL_OF_ISSUER;

			spout = createMessage(inbag, KSPConstants.GS, purpose);

			SPUtil.copyCSBagIntoSP(inbag, spout);
			spout.put("MBR_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spout.put("MSG_ID_OID", spout.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			spout.setServiceName(MksServiceEnum.GS26_REJECT_ISSUER_ENTRY);
			ServiceExecuter.execute(spout);

			createSuccessScreenMessage(outBag, spout.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}