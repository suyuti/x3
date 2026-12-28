package tr.com.mkk.ksp.mevitas.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MRR_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KOMISYON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ONCELIK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TALEP_ICERIK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TALEP_KONUSU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_INFO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DSY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOSYA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIZIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOSYA_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPL_USER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPL_USER_INFO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPLOAD_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOCATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MRR_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.COMM_TYPE_N;
import static tr.com.mkk.ksp.common.intface.KSPConstants.COMM_TYPE_HAYIR;
import static tr.com.mkk.ksp.common.intface.KSPConstants.COMM_TYPE_Y;
import static tr.com.mkk.ksp.common.intface.KSPConstants.COMM_TYPE_EVET;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
import tr.com.mkk.ksp.mevitas.orm.MevitasReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;

public class MV15AU extends AuroraScreenUI {

	// MKK_MEVITAS_MV15_GET_UPLOAD_FILE_LIST
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV15_GET_UPLOAD_FILE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV15_GET_UPLOAD_FILE_LIST)
 public static CSBag getUploadFileList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<MevitasReportRequest> query = session.createQuery("select mrr from MevitasReportRequest mrr " +
					"where mrr.requestStat = 'ON' " +
					"and mrr.requestType <>'V' " +
					"and mrr.objid in (select mr.reportRequest.objid from MevitasReport mr " +
					"where mr.opStat = :opStat ) ");

			query.setParameter(QUERY_PARAM_OP_STAT, MevitasConstants.STATUS_GIRIS);

			List<MevitasReportRequest> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MevitasReportRequest mrr = list.get(i);
				
				SP sdrMbrIdOidSP = MevitasUtil.call_ACCOUNT_GET_MEMBER("", mrr.getSdrMbrIdOid());
				SP user = MevitasUtil.getDefinedUserByUserOid(mrr.getSdrUsercodeOid());
				String commType = mrr.getCommExmpt();
				String sdrMbrIdOid = null;
			
				if (sdrMbrIdOidSP.existsKey(PARAM_KEY_MBR_OID))
					sdrMbrIdOid = sdrMbrIdOidSP.getAsString(PARAM_KEY_MBR_ID);

				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_OID, mrr.getObjid());
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_UYE_KODU, sdrMbrIdOid);
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_REQUEST_ID, mrr.getRequestId().toString());

				
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_USER_CODE, user.getAsString(PARAM_KEY_USERCODE));
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_USER_INFO, user.getAsString(PARAM_KEY_FIRST_NAME) + " " + user.getAsString(PARAM_KEY_LAST_NAME));
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_TALEP_KONUSU, mrr.getRequestTitle());
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_TALEP_ICERIK, mrr.getRequestContent());
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_ONCELIK, mrr.getPriority());
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_KOMISYON, mrr.getCommExmpt());
				
				if (commType != null && commType.equals(COMM_TYPE_N))
					outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_KOMISYON, COMM_TYPE_HAYIR);
				
				else if (commType != null && commType.equals(COMM_TYPE_Y))
					outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_KOMISYON, COMM_TYPE_EVET);

				}
				
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MEVITAS_MV15_GET_UPLOAD_FILE_DIZIN_LIST
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV15_GET_UPLOAD_FILE_DIZIN_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV15_GET_UPLOAD_FILE_DIZIN_LIST)
 public static CSBag getUploadFileDizinList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<MevitasReport> query = session.createQuery("select mr from MevitasReport mr " +
					"where mr.reportRequest.objid = :objid " +
					"and mr.reportRequest.requestType <>'V' " +
					"and mr.opStat = :opStat ");

			query.setParameter(QUERY_PARAM_OBJID, inBag.get(PARAM_KEY_MRR_OBJID).toString());
			query.setParameter(QUERY_PARAM_OP_STAT, MevitasConstants.STATUS_GIRIS);

			List<MevitasReport> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MevitasReport mr = list.get(i);
				outBag.put(PARAM_KEY_DSY_LIST, i, PARAM_KEY_OID, mr.getObjid());
				outBag.put(PARAM_KEY_DSY_LIST, i, PARAM_KEY_DOSYA_NO, mr.getFileId());
				outBag.put(PARAM_KEY_DSY_LIST, i, PARAM_KEY_DIZIN, mr.getReportRequest().getMemberFolder().getFolderName());
				outBag.put(PARAM_KEY_DSY_LIST, i, PARAM_KEY_DOSYA_ADI, mr.getFileName());

				SP user = MevitasUtil.getDefinedUserByUserOid(mr.getUplUsercodeOid());
				outBag.put(PARAM_KEY_DSY_LIST, i, PARAM_KEY_UPL_USER, user.getAsString(PARAM_KEY_USERCODE));
				outBag.put(PARAM_KEY_DSY_LIST, i, PARAM_KEY_UPL_USER_INFO, user.getAsString(PARAM_KEY_FIRST_NAME) + " " + user.getAsString(PARAM_KEY_LAST_NAME));
				outBag.put(PARAM_KEY_DSY_LIST, i, PARAM_KEY_UPLOAD_TIME, MKKDateTimeUtil.formatAsDateTimeSlash(mr.getUploadTime()));
				outBag.put(PARAM_KEY_DSY_LIST, i, PARAM_KEY_LOCATION, mr.getFileLocation());
				outBag.put(PARAM_KEY_DSY_LIST, i, PARAM_KEY_REQUEST_CHECK, mr.getRequestCheck());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MEVITAS_MV15_UPLOAD_FILE_ONAY_IPTAL
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV15_UPLOAD_FILE_ONAY_IPTAL)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			String purpose = "";
			if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(PARAM_KEY_APPROVE))
				purpose = MevitasConstants.MV15_ONAY_PURPOSE;
			else if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(PARAM_KEY_CANCEL))
				purpose = MevitasConstants.MV15_IPTAL_PURPOSE;

			SP message = createMessage(inBag, KSPConstants.MEVITAS, purpose);

			SP temp = new SP();
			temp.putAll(message);

			if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(PARAM_KEY_APPROVE))
				temp.setServiceName(MksServiceEnum.SERVICE_APPROVE_UPLOAD_FILE);
			else if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(PARAM_KEY_CANCEL))
				temp.setServiceName(MksServiceEnum.SERVICE_CANCEL_UPLOAD_FILE);
			int countSelected = 0;

			for (int k = 0; k < inBag.getSize(PARAM_KEY_DSY_LIST); k++) {
				if (inBag.get(PARAM_KEY_DSY_LIST, k, PARAM_KEY_SELECTION).toString().equals("1")) {
					countSelected++;
					temp.put(PARAM_KEY_MR_OID, inBag.get(PARAM_KEY_DSY_LIST, k, PARAM_KEY_OID).toString());
					ServiceExecuter.execute(temp);
				}
			}

			if (countSelected < 1)
				ExceptionHandler.throwCSException(ErrorConstants.MV16_errorCode + ": " + "Dosyalar tablosundan en az 1 adet kayıt seçilmiş olmalıdır.");

			createSuccessScreenMessage(outBag, message.getAsString(PARAM_KEY_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}