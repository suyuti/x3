package tr.com.mkk.ksp.distress.presentation.aurora;

import java.math.BigDecimal;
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
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.ksp.distress.orm.DistressRemoveInformation;

public class HC38AU extends AuroraScreenUI {

	// MKK_HC38_LOAD_INFOS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC38_LOAD_INFOS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC38_LOAD_INFOS)
 public static CSBag loadInfos(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String bildTarihi = inBag.existsBagKey("BILD_TARIHI") ? inBag.get("BILD_TARIHI").toString() : "";
		String dosyaNo = inBag.existsBagKey("DOSYA_NO") ? inBag.get("DOSYA_NO").toString() : "";
		String bildKurum = inBag.existsBagKey("BILD_KURUM") ? inBag.get("BILD_KURUM").toString() : "";
		String sicilNo = inBag.existsBagKey("SICIL_NO") ? inBag.get("SICIL_NO").toString() : "";
		try {
			session = HibernateUtil.getSession();
			String registryNoOid = "";
			if (!sicilNo.equals("")) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
				temp.put("CRI_REG_NO", sicilNo);
				temp.put("INV_STAT", "ALL");
				temp = ServiceExecuter.execute(temp);
				if (temp.existsKey("INV_OID"))
					registryNoOid = temp.getAsString("INV_OID");
				else
					ExceptionHandler.throwCSException("İlgili sicile ait yatırımcı bulunamadı.");
			}

			String sqlStr = "";
			sqlStr += "select di from DistressInformation di " +
					"where di.recordStatus = 'A' ";
			if (!registryNoOid.equals(""))
				sqlStr += "and di.distressInvOid = :registryNoOid ";
			if (!bildTarihi.equals(""))
				sqlStr += "and trunc(di.noticeDate) = to_date(:bildTarihi,'YYYYMMDD') ";
			if (!bildKurum.equals(""))
				sqlStr += "and di.executiveOffice like :bildKurum ";
			if (!dosyaNo.equals(""))
				sqlStr += "and di.fileNo like :dosyaNo ";

			sqlStr += "order by di.noticeDate desc ";

			Query<?> query = session.createQuery(sqlStr);
			if (!registryNoOid.equals(""))
				query.setParameter("registryNoOid", registryNoOid);
			if (!bildTarihi.equals(""))
				query.setParameter("bildTarihi", bildTarihi);
			if (!bildKurum.equals(""))
				query.setParameter("bildKurum", bildKurum + "%");
			if (!dosyaNo.equals(""))
				query.setParameter("dosyaNo", dosyaNo + "%");
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DistressInformation dis = (DistressInformation) list.get(i);

				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
				temp.put("OID", dis.getDistressInvOid());
				temp.put("INV_STAT", "ALL");
				temp = ServiceExecuter.execute(temp);
				if (temp.existsKey("REG_NO")) {
					outBag.put("LIST", i, "REG_NO", temp.getAsString("REG_NO"));
					if (temp.existsAndNotBlank("FIRST_NAME"))
						outBag.put("LIST", i, "YATIRIMCI", temp.getAsString("FIRST_NAME") + " " + temp.getAsString("LAST_NAME"));
					else
						outBag.put("LIST", i, "YATIRIMCI", temp.getAsString("TITLE"));
				}
				outBag.put("LIST", i, "OBJID", dis.getObjid());
				outBag.put("LIST", i, "EXECUTIVE_OFFICE", dis.getExecutiveOffice());
				outBag.put("LIST", i, "FILE_NO", dis.getFileNo());
				outBag.put("LIST", i, "NOTICE_DATE", MKKDateTimeUtil.formatAsDateTimeSlash(dis.getNoticeDate()));
				if (dis.getCreditAmount() != null)
					outBag.put("LIST", i, "ALACAK_TUTARI", dis.getCreditAmount().toString());
				else
					outBag.put("LIST", i, "ALACAK_TUTARI", "0");
				outBag.put("LIST", i, "REASON", dis.getReason());
				outBag.put("LIST", i, "DESCRIPTION", dis.getExplanation());
				outBag.put("LIST", i, "DIST_RMV_FLAG", dis.getDistRemovalFlag());
				outBag.put("LIST", i, "OP_STAT", dis.getOpStat());
			}

			sqlStr = "select dri from DistressRemoveInformation dri " +
					"where dri.recordStatus = 'A' ";
			if (!registryNoOid.equals(""))
				sqlStr += "and dri.invRegNoOid = :registryNoOid ";
			if (!bildTarihi.equals(""))
				sqlStr += "and trunc(dri.noticeDate) = to_date(:bildTarihi,'YYYYMMDD') ";
			if (!bildKurum.equals(""))
				sqlStr += "and dri.executiveOffice like :bildKurum ";
			if (!dosyaNo.equals(""))
				sqlStr += "and dri.fileNo like :dosyaNo ";
			sqlStr += "order by dri.noticeDate desc ";

			query = session.createQuery(sqlStr);
			if (!registryNoOid.equals(""))
				query.setParameter("registryNoOid", registryNoOid);
			if (!bildTarihi.equals(""))
				query.setParameter("bildTarihi", bildTarihi);
			if (!bildKurum.equals(""))
				query.setParameter("bildKurum", bildKurum + "%");
			if (!dosyaNo.equals(""))
				query.setParameter("dosyaNo", dosyaNo + "%");
			list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DistressRemoveInformation dis = (DistressRemoveInformation) list.get(i);

				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
				temp.put("OID", dis.getInvRegNoOid());
				temp.put("INV_STAT", "ALL");
				temp = ServiceExecuter.execute(temp);
				if (temp.existsKey("REG_NO")) {
					outBag.put("RLIST", i, "REG_NO", temp.getAsString("REG_NO"));
					if (temp.existsAndNotBlank("FIRST_NAME"))
						outBag.put("RLIST", i, "YATIRIMCI", temp.getAsString("FIRST_NAME") + " " + temp.getAsString("LAST_NAME"));
					else
						outBag.put("RLIST", i, "YATIRIMCI", temp.getAsString("TITLE"));
				}
				outBag.put("RLIST", i, "OBJID", dis.getObjid());
				outBag.put("RLIST", i, "EXECUTIVE_OFFICE", dis.getExecutiveOffice());
				outBag.put("RLIST", i, "FILE_NO", dis.getFileNo());
				outBag.put("RLIST", i, "NOTICE_DATE", MKKDateTimeUtil.formatAsDateTimeSlash(dis.getNoticeDate()));
				outBag.put("RLIST", i, "REASON", dis.getReason());
				outBag.put("RLIST", i, "DESCRIPTION", dis.getExplanation());
				outBag.put("RLIST", i, "DIST_RMV_FLAG", dis.getDistRemovalFlag());
				outBag.put("RLIST", i, "OBJID", dis.getObjid());
				outBag.put("RLIST", i, "OP_STAT", dis.getOpStat());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	// MKK_HC38_PROCESS_INFOS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC38_PROCESS_INFOS)
 public static CSBag processInfos(CSBag inbag) throws CSException {
		CSBag outbag = new CSBag();
		String processType = inbag.get("PROCESS_TYPE").toString();

		try {
			SP temp = createMessage(inbag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC38_PURPOSE);
			if (temp.existsKey("XML"))
				temp.remove("XML");
			if (temp.existsKey("SIGN"))
				temp.remove("SIGN");
			if (processType.equals("DI")) {
				if (inbag.get("MKK_HC_KARAR").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Haciz Kararı Girerek Tekrar Deneyiniz");
				if (!(inbag.get("MKK_HC_ALACAK_MIKTARI").toBigDecimal().compareTo(new BigDecimal(0)) != -1
						&& StringUtils.isNotBlank(inbag.get("MKK_HC_ALACAK_MIKTARI").toString())))
					ExceptionHandler.throwCSException("Lütfen Alacak Tutarını Girerek Tekrar Deneyiniz");

				if (inbag.get("MKK_HC_DOSYA_NUMARASI").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Dosya Numarasını Girerek Tekrar Deneyiniz");
				if (inbag.get("MKK_HC_ICRA_DAIRESI").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Bildiren Kurum Girerek Tekrar Deneyiniz");

				temp.setServiceName(MksServiceEnum.DISTRESS_HC38_UPDATE_INFOS);
				temp.put("PROCESS_TYPE", inbag.get("PROCESS_TYPE").toString());
				temp.put("MKK_HC_DOSYA_NUMARASI", inbag.get("MKK_HC_DOSYA_NUMARASI").toString());
				temp.put("MKK_HC_ICRA_DAIRESI", inbag.get("MKK_HC_ICRA_DAIRESI").toString());
				temp.put("MKK_HC_ALACAK_MIKTARI", inbag.get("MKK_HC_ALACAK_MIKTARI").toString());
				temp.put("MKK_HC_KARAR", inbag.get("MKK_HC_KARAR").toString());
				temp.put("MKK_HC_ACIKLAMA", inbag.get("MKK_HC_ACIKLAMA").toString());
				temp.put("DIST_REMOVAL_FLAG", inbag.get("DIST_REMOVAL_FLAG").toString());
				temp.put("RELATED_REF_OID", inbag.get("RELATED_REF_OID").toString());

				ServiceExecuter.execute(temp);
				createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"));
			}
			else if (processType.equals("DRI")) {
				if (inbag.get("MKK_HC_KARAR").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Haciz Kararı Girerek Tekrar Deneyiniz");
				if (inbag.get("MKK_HC_DOSYA_NUMARASI").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Dosya Numarasını Girerek Tekrar Deneyiniz");
				if (inbag.get("MKK_HC_ICRA_DAIRESI").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Bildiren Kurum Girerek Tekrar Deneyiniz");

				temp.setServiceName(MksServiceEnum.DISTRESS_HC38_UPDATE_INFOS);
				temp.put("PROCESS_TYPE", inbag.get("PROCESS_TYPE").toString());
				temp.put("MKK_HC_DOSYA_NUMARASI", inbag.get("MKK_HC_DOSYA_NUMARASI").toString());
				temp.put("MKK_HC_ICRA_DAIRESI", inbag.get("MKK_HC_ICRA_DAIRESI").toString());
				temp.put("MKK_HC_KARAR", inbag.get("MKK_HC_KARAR").toString());
				temp.put("MKK_HC_ACIKLAMA", inbag.get("MKK_HC_ACIKLAMA").toString());
				temp.put("DIST_REMOVAL_FLAG", inbag.get("DIST_REMOVAL_FLAG").toString());
				temp.put("RELATED_REF_OID", inbag.get("RELATED_REF_OID").toString());

				ServiceExecuter.execute(temp);
				createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outbag;
	}
}
