package tr.com.mkk.ksp.mevitas.presentation.aurora;

import java.util.List;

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

public class MV16AU extends AuroraScreenUI {

	// MKK_MEVITAS_MV16_GET_TALEP_KAPATMA_LIST
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV16_GET_TALEP_KAPATMA_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV16_GET_TALEP_KAPATMA_LIST)
 public static CSBag getTalepKapatmaList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String talepId = inBag.get("TALEP_ID").toString();
		String mbrId = inBag.get("UYE_KODU").toString();
		try {
			session = HibernateUtil.getSession();
			String sql = "";
			sql += "select mrr from MevitasReportRequest mrr where mrr.requestStat = 'ON' and mrr.requestType in (:reqType1,:reqType2,:reqType3) ";
			if (!mbrId.equals(""))
				sql += "and mrr.sdrMbrIdOid = :mbrIdOid ";

			if (!talepId.equals(""))
				sql += "and mrr.requestId = :talepId ";

			sql += "and mrr.objid not in (select mr.reportRequest.objid from MevitasReport mr where mr.opStat = 'GR' ) ";

			sql += "and mrr.objid in (select mr.reportRequest.objid from MevitasReport mr where mr.opStat = 'ON' ) ";

			Query<MevitasReportRequest> query = session.createQuery(sql);
			if (!mbrId.equals(""))
				query.setParameter("mbrIdOid", MevitasUtil.call_ACCOUNT_GET_MEMBER(mbrId, "").getAsString("MBR_OID"));

			if (!talepId.equals(""))
				query.setParameter("talepId", talepId);

			query.setParameter("reqType1", MevitasConstants.NORMAL_REQUEST);
			query.setParameter("reqType2", MevitasConstants.YSPA_REQUEST);
			query.setParameter("reqType3", MevitasConstants.VERA_REQUEST);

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
				outBag.put("MRR_LIST", i, "TALEP_KONUSU", mrr.getRequestTitle());
				outBag.put("MRR_LIST", i, "TALEP_ICERIK", mrr.getRequestContent());
				outBag.put("MRR_LIST", i, "REQUEST_TYPE", mrr.getRequestType());
				outBag.put("MRR_LIST", i, "DIZIN", mrr.getMemberFolder().getFolderName());
				outBag.put("MRR_LIST", i, "ONCELIK", mrr.getPriority());
				outBag.put("MRR_LIST", i, "ACIKLAMA", mrr.getCloseRequestDefinition());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MEVITAS_MV16_CLOSE_REPORT_REQUEST
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV16_CLOSE_REPORT_REQUEST)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			SP message = createMessage(inBag, KSPConstants.MEVITAS, MevitasConstants.MV16_PURPOSE);

			boolean isSelected = false;
			SP temp = new SP();
			temp.putAll(message);
			for (int i = 0; i < inBag.getSize("MRR_LIST"); i++) {
				if (inBag.get("MRR_LIST", i, "SELECTION").toString().equals("1")) {
					isSelected = true;
					temp.put("MRR_OID", inBag.get("MRR_LIST", i, "OID").toString());
					temp.put("ACIKLAMA", inBag.get("MRR_LIST", i, "ACIKLAMA").toString());
					temp.put("UYE_KODU", inBag.get("UYE_KODU").toString());
					temp.setServiceName(MksServiceEnum.SERVICE_CLOSE_REPORT_REQUEST);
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