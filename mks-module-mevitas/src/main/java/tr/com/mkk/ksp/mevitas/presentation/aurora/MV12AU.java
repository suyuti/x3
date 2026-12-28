package tr.com.mkk.ksp.mevitas.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;

public class MV12AU extends AuroraScreenUI {

	// MKK_MEVITAS_MV12_GET_REPORT_APPLICATION_LIST
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV12_GET_REPORT_APPLICATION_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV12_GET_REPORT_APPLICATION_LIST)
 public static CSBag getReportApplicationList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		String talep = inBag.get("TALEP_DURUMU").toString();
		String mbrId = inBag.get("UYE_KODU").toString();
		try {
			session = HibernateUtil.getSession();
			String sql = "";
			sql = "select mrr from MevitasReportRequest mrr  where mrr.requestStat = :requestStat ";
			if (!StringUtils.isEmpty(mbrId))
				sql += "and mrr.sdrMbrIdOid = :mbrIdOid ";

			Query<MevitasReportRequest> query = session.createQuery(sql);
			query.setParameter("requestStat", talep);
			if (!StringUtils.isEmpty(mbrId))
				query.setParameter("mbrIdOid", MevitasUtil.call_ACCOUNT_GET_MEMBER(mbrId, "").getAsString("MBR_OID"));

			List<MevitasReportRequest> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MevitasReportRequest mrr = list.get(i);
				outBag.put("MRR_LIST", i, "OID", mrr.getObjid());
				outBag.put("MRR_LIST", i, "REQUEST_ID", mrr.getRequestId().toString());

				String sdrMbrIdOid = null;
				SP sdrMbrIdOidSP = MevitasUtil.call_ACCOUNT_GET_MEMBER("", mrr.getSdrMbrIdOid());
				if (sdrMbrIdOidSP.existsKey("MBR_OID"))
					sdrMbrIdOid = sdrMbrIdOidSP.getAsString("MBR_ID");

				outBag.put("MRR_LIST", i, "MBR_CODE", sdrMbrIdOid);
				SP user = MevitasUtil.getDefinedUserByUserOid(mrr.getSdrUsercodeOid());
				outBag.put("MRR_LIST", i, "USER_CODE", user.getAsString("USERCODE"));
				outBag.put("MRR_LIST", i, "USER_INFO", user.getAsString("FIRST_NAME") + " " + user.getAsString("LAST_NAME"));
				outBag.put("MRR_LIST", i, "REQUEST_TITLE", mrr.getRequestTitle());
				outBag.put("MRR_LIST", i, "REQUEST_CONTENT", mrr.getRequestContent());
				outBag.put("MRR_LIST", i, "DIZIN", mrr.getMemberFolder().getFolderName());
				if (mrr.getPeriodicReport() != null)
					outBag.put("MRR_LIST", i, "REPORT_NAME", mrr.getPeriodicReport().getReportName());

				outBag.put("MRR_LIST", i, "REPORT_PERIOD", mrr.getReportPeriod());
				outBag.put("MRR_LIST", i, "REQUEST_TYPE", mrr.getRequestType());
				outBag.put("MRR_LIST", i, "PRIORITY", mrr.getPriority());
				outBag.put("MRR_LIST", i, "ACIKLAMA", mrr.getAciklama());
				outBag.put("MRR_LIST", i, "ATTACHMENT", mrr.getFileName());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MEVITAS_MV12_REPORT_APPLICATION_KABUL_RET
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV12_REPORT_APPLICATION_KABUL_RET)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			String purpose = "";
			if (inBag.get("PURPOSE").toString().equals("ACCEPT"))
				purpose = MevitasConstants.MV12_KABUL_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("REFUSE"))
				purpose = MevitasConstants.MV12_RET_PURPOSE;

			SP message = createMessage(inBag, KSPConstants.MEVITAS, purpose);

			boolean isSelected = false;
			SP temp = new SP();
			temp.putAll(message);
			for (int i = 0; i < inBag.getSize("MRR_LIST"); i++) {
				if (inBag.get("MRR_LIST", i, "SELECTION").toString().equals("1")) {
					isSelected = true;
					temp.put("MRR_OID", inBag.get("MRR_LIST", i, "OID").toString());
					temp.put("UYE_KODU", inBag.get("UYE_KODU").toString());
					temp.put("ACIKLAMA", inBag.get("MRR_LIST", i, "ACIKLAMA").toString());
					if (inBag.get("PURPOSE").toString().equals("ACCEPT"))
						temp.setServiceName(MksServiceEnum.SERVICE_ACCEPT_REPORT_APPLICATON);
					else if (inBag.get("PURPOSE").toString().equals("REFUSE"))
						temp.setServiceName(MksServiceEnum.SERVICE_REFUSE_REPORT_APPLICATON);
					ServiceExecuter.execute(temp);
				}
			}
			if (!isSelected)
				ExceptionHandler.throwCSException(ErrorConstants.MV01_errorCode + ": " + "En az bir adet kayıt seçilmelidir.");

			createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}