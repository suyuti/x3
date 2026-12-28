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

import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MevitasReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TALEP_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MRR_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_INFO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TALEP_KONUSU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TALEP_ICERIK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIZIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ONCELIK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DSY_LIST_LISTCONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MRR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KOMISYON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YAZILI_TALEP_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_PATH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ICK_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DSY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_CONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ICK_LIST_LISTCONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_TEXT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTROL;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REQUEST_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TALEP_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;

import static tr.com.mkk.ksp.mevitas.internal.MevitasConstants.YES;
import static tr.com.mkk.ksp.mevitas.internal.MevitasConstants.TEKLI_DOSYA_GONDERIM;
import static tr.com.mkk.ksp.mevitas.internal.MevitasConstants.STATUS_ONAY;
import static tr.com.mkk.ksp.mevitas.internal.MevitasConstants.MV14_PURPOSE;

import static tr.com.mkk.ksp.common.intface.ErrorConstants.MV11_errorCode;


import static tr.com.mkk.ksp.common.intface.KSPConstants.MEVITAS;


public class MV14AU extends AuroraScreenUI {

	// MKK_MEVITAS_MV14_GET_UPLOAD_FILE_LIST
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV14_GET_UPLOAD_FILE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV14_GET_UPLOAD_FILE_LIST)
 public static CSBag getUploadFileList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		String talepId = inBag.get(PARAM_KEY_TALEP_ID).toString();



		try {
			session = HibernateUtil.getSession();
			String sql = "";
			sql += "select mrr from MevitasReportRequest mrr " +
					"where mrr.periodicReport.objid is null " +
					"and mrr.requestStat = :requestStat " +
					"and mrr.requestType <> 'V' ";
			if (!StringUtils.isEmpty(inBag.get(PARAM_KEY_UYE_KODU).toString()))
				sql +=	"and mrr.sdrMbrIdOid = :mbrIdOid ";

			if (!talepId.equals(""))
				sql += "and mrr.requestId = :talepId ";

			Query<MevitasReportRequest> query = session.createQuery(sql);
			query.setParameter(QUERY_PARAM_REQUEST_STAT, STATUS_ONAY);
			if (!StringUtils.isEmpty(inBag.get(PARAM_KEY_UYE_KODU).toString()))
				query.setParameter(QUERY_PARAM_MBR_ID_OID, MevitasUtil.call_ACCOUNT_GET_MEMBER(inBag.get(PARAM_KEY_UYE_KODU).toString(), "").getAsString(PARAM_KEY_MBR_OID));
			if (!talepId.equals(""))
				query.setParameter(QUERY_PARAM_TALEP_ID, talepId);

			List<MevitasReportRequest> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MevitasReportRequest mrr = list.get(i);
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_OID, mrr.getObjid());
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_REQUEST_ID, mrr.getRequestId().toString());
				SP user = MevitasUtil.getDefinedUserByUserOid(mrr.getSdrUsercodeOid());
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_USER_CODE, user.getAsString(PARAM_KEY_USERCODE));
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_USER_INFO, user.getAsString(PARAM_KEY_FIRST_NAME) + " " + user.getAsString(PARAM_KEY_LAST_NAME));
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_TALEP_KONUSU, mrr.getRequestTitle());
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_TALEP_ICERIK, mrr.getRequestContent());
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_DIZIN, mrr.getMemberFolder().getFolderName());
				outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_ONCELIK, mrr.getPriority());
				if (mrr.getCommExmpt() != null && mrr.getCommExmpt().equals(YES))
					outBag.put(PARAM_KEY_MRR_LIST, i, PARAM_KEY_KOMISYON, true);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MEVITAS_MV14_UPLOAD_NEW_FILE
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV14_UPLOAD_NEW_FILE)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			SP message = createMessage(inBag, MEVITAS, MV14_PURPOSE);

			int countSelected = 0;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_MRR_LIST); i++) {
				if (inBag.get(PARAM_KEY_MRR_LIST, i, PARAM_KEY_SELECTION).toString().equals("1")) {
					countSelected++;
				}
			}

			if (countSelected != 1)
				ExceptionHandler.throwCSException(MV11_errorCode + ": " + "Talep Detay Bilgileri listesinde sadece ve mutlaka 1 adet kayıt seçilmiş olmalıdır.");

			SP temp = new SP();
			temp.putAll(message);
			String variables = null;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_MRR_LIST); i++) {
				if (inBag.get(PARAM_KEY_MRR_LIST, i, PARAM_KEY_SELECTION).toString().equals("1")) {
					temp.setServiceName(MksServiceEnum.SERVICE_UPLOAD_NEW_FILE);
					temp.put(PARAM_KEY_MRR_OID, inBag.get(PARAM_KEY_MRR_LIST, i, PARAM_KEY_OID).toString());
					temp.put(PARAM_KEY_REQUEST_ID, inBag.get(PARAM_KEY_MRR_LIST, i, PARAM_KEY_REQUEST_ID).toString());
					temp.put(PARAM_KEY_KOMISYON, inBag.get(PARAM_KEY_MRR_LIST, i, PARAM_KEY_KOMISYON).toString());
					temp.put(PARAM_KEY_UYE_KODU, inBag.get(PARAM_KEY_UYE_KODU).toString());
					temp.put(PARAM_KEY_YAZILI_TALEP_SELECTED, inBag.get(PARAM_KEY_YAZILI_TALEP_SELECTED).toString());
					if (inBag.get(PARAM_KEY_TYPE).toString().equals(TEKLI_DOSYA_GONDERIM)) {
						temp.put(PARAM_KEY_DSY_LIST, 0, "DSY", inBag.get(PARAM_KEY_FILE_PATH).toString());
						temp.put(PARAM_KEY_ICK_LIST, 0, "ICK", inBag.get(PARAM_KEY_FILE_CONTENT).toString());

						MevitasUtil.fileExtensionControl(inBag.get(PARAM_KEY_FILE_PATH).toString(), false, inBag.get(PARAM_KEY_FILE_CONTENT).toString());
					}
					else {
						for (int k = 0; k < inBag.getSize(PARAM_KEY_DSY_LIST_LISTCONTENT); k++) {
							variables = inBag.get(PARAM_KEY_DSY_LIST_LISTCONTENT, k, PARAM_KEY_CORE_VALUE).toString();// .split(fileNameSplitChar);
							String subString = variables.substring(variables.lastIndexOf("\\"), variables.length());

							if (subString.length() > 100) {
								ExceptionHandler.throwCSException("Yüklemeye çalıştığınız" + (k + 1) + ".dosya adı 100 karakterden kısa olmalıdır.");
							}

							temp.put(PARAM_KEY_DSY_LIST, k, "DSY", inBag.get(PARAM_KEY_DSY_LIST_LISTCONTENT, k, PARAM_KEY_CORE_VALUE).toString());
							temp.put(PARAM_KEY_ICK_LIST, k, "ICK", inBag.get(PARAM_KEY_ICK_LIST_LISTCONTENT, k, PARAM_KEY_CORE_VALUE).toString());

							MevitasUtil.fileExtensionControl(inBag.get(PARAM_KEY_DSY_LIST_LISTCONTENT, k, PARAM_KEY_CORE_VALUE).toString(), false, inBag.get(PARAM_KEY_ICK_LIST_LISTCONTENT, k, PARAM_KEY_CORE_VALUE).toString());
						}
					}

					ServiceExecuter.execute(temp);
				}
			}

			createSuccessScreenMessage(outBag, message.getAsString(PARAM_KEY_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV14_CONTROL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV14_CONTROL)
 public static CSBag control(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			SP temp = new SP();
			session = HibernateUtil.getSession();
			String objid = "", fileNameMr = "";
			StringBuilder msgText = new StringBuilder();

			Query<MevitasReport> query = session.createQuery("select mr from MevitasReport mr where mr.reportRequest.objid = :objid ");
			
			for (int i = 0; i < inBag.getSize(PARAM_KEY_MRR_LIST); i++) {
				if (inBag.get(PARAM_KEY_MRR_LIST, i, PARAM_KEY_SELECTION).toString().equals("1")) {

					objid = inBag.get(PARAM_KEY_MRR_LIST, i, PARAM_KEY_OID).toString();
					query.setParameter(QUERY_PARAM_OBJID, objid);
					List<MevitasReport> mrList = query.list();
					for (int l = 0; l < mrList.size(); l++) {
						MevitasReport mr = mrList.get(l);
						fileNameMr = mr.getFileName();
						if (StringUtils.isNotEmpty(fileNameMr)) {
							if (inBag.get(PARAM_KEY_TYPE).toString().equals(TEKLI_DOSYA_GONDERIM)) {
								temp.put(PARAM_KEY_DSY_LIST, 0, "DSY", inBag.get(PARAM_KEY_FILE_NAME).toString());
							}
							else {
								for (int k = 0; k < inBag.getSize(PARAM_KEY_DSY_LIST_LISTCONTENT); k++) {
									String variables = inBag.get(PARAM_KEY_DSY_LIST_LISTCONTENT, k, PARAM_KEY_CORE_VALUE).toString();
									String subString = variables.substring(variables.lastIndexOf("\\"), variables.length());
									if (subString.length() > 100) {
										ExceptionHandler.throwCSException("Yüklemeye çalıştığınız" + (k + 1) + ".dosya adı 100 karakterden kısa olmalıdır.");
									}

									temp.put(PARAM_KEY_DSY_LIST, k, "DSY", inBag.get(PARAM_KEY_DSY_LIST_LISTCONTENT, k, PARAM_KEY_CORE_VALUE).toString());
								}
							}

							String dsy = "", fileName = "", ick = "";
							int sizeInsertedFile = temp.getSize(PARAM_KEY_DSY_LIST);
							if (sizeInsertedFile > 0) {
								for (int c = 0; c < sizeInsertedFile; c++) {
									dsy = temp.getAsString(PARAM_KEY_DSY_LIST, c, "DSY");
									fileName = dsy.substring(dsy.lastIndexOf('\\') + 1);
									fileName = MevitasUtil.characterReplace(fileName);
									
									if (StringUtils.equals(fileName, fileNameMr)) {
										outBag.put(PARAM_KEY_CONTROL, 1);
										msgText.append(fileName);
										break;
									}
								}
							}
						}
					}

				}
			}

			outBag.put(PARAM_KEY_MESSAGE_TEXT, msgText.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
