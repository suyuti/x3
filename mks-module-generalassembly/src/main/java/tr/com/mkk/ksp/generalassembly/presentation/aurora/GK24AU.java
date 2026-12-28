package tr.com.mkk.ksp.generalassembly.presentation.aurora;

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
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.generalassembly.internal.GKConstants;
import tr.com.mkk.ksp.generalassembly.orm.GkControlInfo;

public class GK24AU extends AuroraScreenUI implements ErrorConstants {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GK24_LOAD_CONTROL_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GK24_LOAD_CONTROL_INFO)
 public static CSBag loadControlInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String uyeKodu = inBag.existsBagKey("UYE_KODU") ? inBag.get("UYE_KODU").toString() : "";
		String opStat = inBag.existsBagKey("OP_STAT") ? inBag.get("OP_STAT").toString() : "";
		try {
			session = HibernateUtil.getSession();

			String sqlStr = "";
			sqlStr += "select gci from GkControlInfo gci where gci.recordStatus = 'A' ";
			String mbrIdOid = "";
			if (!uyeKodu.equals("")) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				temp.put("MEMBER_ID", uyeKodu);
				temp = ServiceExecuter.execute(temp);
				if (temp.existsKey("MBR_OID"))
					mbrIdOid = temp.getAsString("MBR_OID");
				else
					throw new KSPException(ErrorConstants.U001_errorCode, "Üye Kodu tanımlı olmalıdır.");
			}
			if (!mbrIdOid.equals(""))
				sqlStr += "and gci.mbrIdOid = :mbrIdOid ";
			if (!opStat.equals(""))
				sqlStr += "and gci.opStat = :opStat ";

			Query<GkControlInfo> query = session.createQuery(sqlStr);
			if (!mbrIdOid.equals(""))
				query.setParameter("mbrIdOid", mbrIdOid);
			if (!opStat.equals(""))
				query.setParameter("opStat", opStat);

			List<GkControlInfo> list = query.list();
			
			SP temp = new SP();
			for (int i = 0; i < list.size(); i++) {
				GkControlInfo gci = list.get(i);
				
				if (gci.getMbrIdOid() != null) {
					temp.clear();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					temp.put("OID", gci.getMbrIdOid());
					temp = ServiceExecuter.execute(temp);
					outBag.put("TABLE", i, "UYE_KODU", temp.getAsString("MBR_ID"));
					outBag.put("TABLE", i, "UYE_UNVAN", temp.getAsString("MBR_TITLE"));
				}
				outBag.put("TABLE", i, "GK_DATE", MKKDateTimeUtil.formatAsMKKDate(gci.getGkDate()));
				outBag.put("TABLE", i, "OBJID", gci.getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_GK24_PROCESS_CONTROL_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GK24_PROCESS_CONTROL_INFO)
 public static CSBag processControlInfo(CSBag inbag) throws CSException {
		CSBag outbag = new CSBag();
		String processType = inbag.get("PROCESS_TYPE").toString();
		String purpose = "";
		if (processType.equals("NEW"))
			purpose = GKConstants.GK24_GR_PURPOSE;
		else if (processType.equals("APPROVE"))
			purpose = GKConstants.GK24_ON_PURPOSE;
		else if (processType.equals("CANCEL"))
			purpose = GKConstants.GK24_IP_PURPOSE;
		try {
			SP temp = new SP();
			SP message = createMessage(inbag, KSPConstants.GENEL_KURUL, purpose);

			temp.putAll(message);

			if (processType.equals("NEW")) {
				temp.setServiceName(MksServiceEnum.GK_CONTROL_INFO_CREATE_GK24);
				if (!SPUtil.existsInCSBagAndNotBlank(inbag, "GK_DATE"))
					ExceptionHandler.throwCSException("Genel Kurul Tarih bilgisi girilmelidir.");

				temp.put("UYE_KODU", inbag.get("UYE_KODU").toString());
				temp.put("GK_DATE", inbag.get("GK_DATE").toString());
				ServiceExecuter.execute(temp);

				createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"));
			}
			else if (processType.equals("APPROVE")) {
				boolean sel = false;
				for (int i = 0; i < inbag.getSize("INPUT_TABLE"); i++) {
					if (inbag.get("INPUT_TABLE", i, "SELECTION").toString().equals("1")) {
						sel = true;
						temp.setServiceName(MksServiceEnum.GK_CONTROL_INFO_APPROVE_GK24);
						temp.put("OBJID", inbag.get("INPUT_TABLE", i, "OBJID").toString());
						ServiceExecuter.execute(temp);
					}
				}
				if (!sel) {
					createScreenMessage(outbag,
							"Mesajınız " + temp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir." + "\n" + "UYARI:" + "\n" + "Onay işlevi için en az bir veri seçilmelidir.");
				}
				else {
					createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"));
				}
			}
			else if (processType.equals("CANCEL")) {
				boolean sel = false;
				for (int i = 0; i < inbag.getSize("INPUT_TABLE"); i++) {
					if (inbag.get("INPUT_TABLE", i, "SELECTION").toString().equals("1")) {
						sel = true;
						temp.setServiceName(MksServiceEnum.GK_CONTROL_INFO_CANCEL_GK24);
						temp.put("OBJID", inbag.get("INPUT_TABLE", i, "OBJID").toString());
						ServiceExecuter.execute(temp);
					}
				}
				if (!sel) {
					createScreenMessage(outbag,
							"Mesajınız " + temp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir." + "\n" + "UYARI:" + "\n" + "Onay işlevi için en az bir veri seçilmelidir.");
				}
				else {
					createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outbag;
	}
}