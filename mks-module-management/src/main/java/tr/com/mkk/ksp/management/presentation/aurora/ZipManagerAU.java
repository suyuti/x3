package tr.com.mkk.ksp.management.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.management.internal.ManagementConstants;

public class ZipManagerAU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_ZIP_REPORT_TABLE_LIST)
 public static CSBag zipReportTableList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.ZIP_MANAGER_PURPOSE);

			SP zipTableSp = new SP();
			zipTableSp.setServiceName(MksServiceEnum.SERVICE_COMMON_ZIP_REPORT_LIST);
			zipTableSp.put("REPORT_DATE", inBag.get("REPORT_DATE").toString());
			zipTableSp.put("REPORT_NAME", inBag.get("REPORT_NAME").toString());
			zipTableSp.put("REPORT_STATUS", inBag.get("REPORT_STATUS").toString());
			zipTableSp = ServiceExecuter.execute(zipTableSp);

			if (zipTableSp.getSize("ZIP_TABLE") == 0) {
				outBag.put("MESSAGE", "Aradığınız kriterlere uygun kayıt bulunamamıştır.");
			}
			else {
				for (int i = 0; i < zipTableSp.getSize("ZIP_TABLE"); i++) {
					outBag.put("ZIP_TABLE", i, "OBJID", zipTableSp.getAsString("ZIP_TABLE", i, "OBJID"));
					outBag.put("ZIP_TABLE", i, "REPORT_NAME", zipTableSp.getAsString("ZIP_TABLE", i, "REPORT_NAME"));
					outBag.put("ZIP_TABLE", i, "REPORT_STATUS", getTextofStatue(zipTableSp.getAsString("ZIP_TABLE", i, "REPORT_STATUS")));
					outBag.put("ZIP_TABLE", i, "REPORT_DATE", zipTableSp.getAsString("ZIP_TABLE", i, "REPORT_DATE"));
					outBag.put("ZIP_TABLE", i, "REPORT_END_DATE", zipTableSp.getAsString("ZIP_TABLE", i, "REPORT_END_DATE"));
					outBag.put("ZIP_TABLE", i, "MBR_ID", zipTableSp.getAsString("ZIP_TABLE", i, "MBR_ID"));
					outBag.put("ZIP_TABLE", i, "USER_CODE", zipTableSp.getAsString("ZIP_TABLE", i, "USER_CODE"));
					outBag.put("ZIP_TABLE", i, "ERROR_DESC", zipTableSp.getAsString("ZIP_TABLE", i, "ERROR_DESC"));
					outBag.put("MESSAGE", "");
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static String getTextofStatue(String durum) {
		String text = "";
		if (durum.equals(KSPConstants.DURUM_ZIP_KUYRUKTA))
			text = KSPConstants.METIN_ZIP_KUYRUKTA;
		else if (durum.equals(KSPConstants.DURUM_ZIP_CALISIYOR))
			text = KSPConstants.METIN_ZIP_CALISIYOR;
		else if (durum.equals(KSPConstants.DURUM_ZIP_TAMAMLANDI))
			text = KSPConstants.METIN_ZIP_TAMAMLANDI;
		else if (durum.equals(KSPConstants.DURUM_ZIP_BOS))
			text = KSPConstants.METIN_ZIP_BOS;
		else if (durum.equals(KSPConstants.DURUM_ZIP_HATALI))
			text = KSPConstants.METIN_ZIP_HATALI;
		else if (durum.equals(KSPConstants.DURUM_ZIP_SILINDI))
			text = KSPConstants.METIN_ZIP_SILINDI;

		return text;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_DELETE_ZIP_REPORT_ENTRY)
 public static CSBag deleteZipReportTableEntry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		boolean sel = false;

		try {
			createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.ZIP_MANAGER_PURPOSE);
			SP zipTableSp = new SP();

			for (int i = 0; i < inBag.getSize("ZIP_TABLE"); i++) {
				if (inBag.get("ZIP_TABLE", i, "SELECTION").toString().equals("1")) {
					sel = true;
					zipTableSp.setServiceName(MksServiceEnum.SERVICE_COMMON_DELETE_ZIP_REPORT);
					zipTableSp.put("OBJID", inBag.get("ZIP_TABLE", i, "OBJID").toString());
					zipTableSp = ServiceExecuter.execute(zipTableSp);
				}
			}
			if (sel)
				createScreenMessage(outBag, "İşleminiz başarılı şekilde gerçekleştirilmiştir.");
			else
				createScreenMessage(outBag, "Silme işlevi için en az bir kayıt seçilmelidir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}