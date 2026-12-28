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

public class MV24AU extends AuroraScreenUI {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV24_GET_PERIODICAL_REPORT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV24_GET_PERIODICAL_REPORT_LIST)
 public static CSBag getPeriodicalReportList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		String reportId, reportName, period, mbrType, mbrClass, mbrCode, mbrTypeDesc, mbrClassDesc = "";
		try {
			session = HibernateUtil.getSession();
			Query<Object[]> query = session.createSQLQuery("SELECT p.REPORT_ID," +
					"         p.REPORT_NAME," +
					"         p.REPORT_PERIOD," +
					"         NVL(mt.MBR_TYPE_CODE, ''), " +
					"         NVL(mc.MBR_CLASS_CODE,'')," +
					"         NVL(m.MBR_ID,'')," +
					"         NVL(mt.MBR_TYPE_DESC,'')," +
					"         NVL(mc.MBR_CLASS_DESC,'')," +
					"         NVL(p.FILE_EXT,'')," +
					"         NVL(p.DYNAMIC,'')" +
					"    FROM PERIODICAL_REPORTS p," +
					"         MEMBER_TYPES mt," +
					"         MEMBER_CLASSES mc," +
					"         MEMBERS m" +
					"   WHERE (p.RECORD_STATUS = 'A')" +
					"     AND (mt.RECORD_STATUS (+) = 'A')" +
					"     AND (mc.RECORD_STATUS (+) = 'A')" +
					"     AND (m.RECORD_STATUS (+) = 'A')" +
					"     AND mt.OBJID(+) = p.MBR_TYPE_OID" +
					"     AND mc.OBJID(+) = p.MBR_CLASS_OID" +
					"     AND m.OBJID(+) = p.MBR_CODE_OID" +
					" ORDER BY p.REPORT_ID");

			List<Object[]> it = query.list();
			Object[] row;
			for (int j = 0; j < it.size(); j++) {
				row = it.get(j);
				reportId = nvl(row[0]);
				reportName = nvl(row[1]);
				period = nvl(row[2]);
				mbrType = nvl(row[3]);
				mbrClass = nvl(row[4]);
				mbrCode = nvl(row[5]);
				mbrTypeDesc = nvl(row[6]);
				mbrClassDesc = nvl(row[7]);
				outBag.put("MBR_LIST", j, "REPORT_ID", reportId);
				outBag.put("MBR_LIST", j, "REPORT_NAME", reportName);
				outBag.put("MBR_LIST", j, "REPORT_PERIOD", period);
				outBag.put("MBR_LIST", j, "MBR_TYPE", mbrType);
				outBag.put("MBR_LIST", j, "MBR_CLASS", mbrClass);
				outBag.put("MBR_LIST", j, "MBR_CODE", mbrCode);
				outBag.put("MBR_LIST", j, "MBR_TYPE_DESC", mbrTypeDesc);
				outBag.put("MBR_LIST", j, "MBR_CLASS_DESC", mbrClassDesc);
				outBag.put("MBR_LIST", j, "FILE_EXT", nvl(row[8]));
				outBag.put("MBR_LIST", j, "DYNAMIC", nvl(row[9]));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV24_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		try {
			String purpose = "";
			if (inBag.get("PURPOSE").toString().equals("ENTER"))
				purpose = MevitasConstants.MV24_EKLE_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("UPDATE"))
				purpose = MevitasConstants.MV24_GUNC_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("DELETE"))
				purpose = MevitasConstants.MV24_SIL_PURPOSE;

			SP message = createMessage(inBag, KSPConstants.MEVITAS, purpose);

			boolean isSelected = false;
			SP temp = new SP();
			temp.putAll(message);

			if (inBag.get("PURPOSE").toString().equals("ENTER")) {
				temp.put("UYE_KODU", inBag.get("MBR_CODE").toString());
				temp.put("RAPOR_ADI", inBag.get("REPORT_NAME").toString());
				temp.put("RAPOR_KODU", inBag.get("REPORT_ID").toString());
				temp.put("RAPOR_PERIYOT", inBag.get("REPORT_PERIOD").toString());
				temp.put("UYE_TIPI", inBag.get("MBR_TYPE").toString());
				temp.put("UYE_TURU", inBag.get("MBR_CLASS").toString());
				temp.put("FILE_EXT", inBag.get("FILE_EXT").toString());
				temp.put("DYNAMIC", inBag.get("DYNAMIC").toString());
				temp.setServiceName(MksServiceEnum.SERVICE_ENTER_PERIODICAL_REPORT_APPLICATION);
				ServiceExecuter.execute(temp);
			}
			else if (!(inBag.get("PURPOSE").toString().equals("ENTER"))) {
				for (int i = 0; i < inBag.getSize("MBR_LIST"); i++) {
					if (inBag.get("MBR_LIST", i, "SELECTION").toString().equals("1")) {
						isSelected = true;

						if (inBag.get("PURPOSE").toString().equals("UPDATE")) {
							temp.put("OLD_REPORT_CODE", inBag.get("OLD_REPORT_CODE").toString());
							temp.put("RAPOR_KODU", inBag.get("MBR_LIST", i, "REPORT_ID").toString());
							temp.put("RAPOR_ADI", inBag.get("MBR_LIST", i, "REPORT_NAME").toString());
							temp.put("RAPOR_PERIYOT", inBag.get("MBR_LIST", i, "REPORT_PERIOD").toString());
							temp.put("UYE_TURU", inBag.get("MBR_LIST", i, "MBR_CLASS").toString());
							temp.put("UYE_TIPI", inBag.get("MBR_LIST", i, "MBR_TYPE").toString());
							temp.put("UYE_KODU", inBag.get("MBR_LIST", i, "MBR_CODE").toString());
							temp.setServiceName(MksServiceEnum.SERVICE_UPDATE_PERIODICAL_REPORT_APPLICATION);
							ServiceExecuter.execute(temp);
						}
						else if (inBag.get("PURPOSE").toString().equals("DELETE")) {

							temp.put("RAPOR_KODU", inBag.get("MBR_LIST", i, "REPORT_ID").toString());
							temp.put("RAPOR_ADI", inBag.get("MBR_LIST", i, "REPORT_NAME").toString());
							temp.setServiceName(MksServiceEnum.SERVICE_DELETE_PERIODICAL_REPORT_APPLICATION);
							ServiceExecuter.execute(temp);
						}
					}
				}

				if (inBag.get("PURPOSE").toString().equals("DELETE") || inBag.get("PURPOSE").toString().equals("UPDATE")) {
					if (!isSelected)
						ExceptionHandler.throwCSException(ErrorConstants.MV01_errorCode + ": " + "En az bir adet kayıt seçilmelidir.");
				}
			}

			createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static String nvl(Object value) {
		if (value == null)
			return "";
		else
			return String.valueOf(value);
	}
}