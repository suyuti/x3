package tr.com.mkk.ksp.distress.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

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
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.orm.DistressInjunctionInformation;

/**
 * @author aaytar
 */

public class HC66AU extends AuroraScreenUI implements ErrorConstants {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC66AU_GET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC66AU_GET_LIST)
 public static CSBag getList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String sicilNo = inBag.existsBagKey("REGISTRY_NO") ? inBag.get("REGISTRY_NO").toString() : "";

		try {
			session = HibernateUtil.getSession();

			String registryNoOid = "";
			if (!sicilNo.equals("")) {
				SP tmp = new SP();
				tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
				tmp.put("CRI_REG_NO", sicilNo);
				tmp.put("INV_STAT", "ALL");
				tmp = ServiceExecuter.execute(tmp);
				if (tmp.existsKey("INV_OID"))
					registryNoOid = tmp.getAsString("INV_OID");
				else
					throw new KSPException(ErrorConstants.Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.");
			}
			Query<?> query = session.createQuery("select di from DistressInjunctionInformation di " +
					"where di.opStat = 'A' " +
					"and di.regNoOid =:registryNoOid ");

			query.setParameter("registryNoOid", registryNoOid);

			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DistressInjunctionInformation distInjunction = (DistressInjunctionInformation) list.get(i);

				outBag.put("TABLE", i, "BILDIREN_KURUM", distInjunction.getExecutiveOffice());
				outBag.put("TABLE", i, "DOSYA_NO", distInjunction.getFileNo());
				outBag.put("TABLE", i, "HUKUKI_ISLEM_TURU", distInjunction.getDistReason());
				outBag.put("TABLE", i, "OBJID", distInjunction.getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC66AU_PROCESS)
 public static CSBag process(CSBag inbag) throws CSException {
		CSBag outbag = new CSBag();
		String processType = inbag.get("PROCESS_TYPE").toString();
		String purpose = "";
		if (processType.equals("ENTRY"))
			purpose = DistressConstants.HC66_NEW_ENTRY_PURPOSE;
		else if (processType.equals("CANCEL"))
			purpose = DistressConstants.HC66_CANCEL_PURPOSE;
		try {
			SP temp = createMessage(inbag, KSPConstants.HACIZ_ISLEMLERI, purpose);
			if (temp.existsKey("XML"))
				temp.remove("XML");
			if (temp.existsKey("SIGN"))
				temp.remove("SIGN");
			if (processType.equals("ENTRY")) {
				boolean sel = false;
				for (int i = 0; i < inbag.getSize("TABLE"); i++) {
					if (inbag.get("TABLE", i, "CHECK").toString().equals("1")) {
						sel = true;
						temp.setServiceName(MksServiceEnum.DISTRESS_HC66_NEW_ENTRY);
						if (StringUtils.equals(inbag.get("REGISTRY_NO").toString(), "")
								|| StringUtils.equals(inbag.get("TABLE", i, "BILDIREN_KURUM").toString(), "")
								|| StringUtils.equals(inbag.get("TABLE", i, "DOSYA_NO").toString(), "")
								|| StringUtils.equals(inbag.get("TABLE", i, "HUKUKI_ISLEM_TURU").toString(), ""))
							ExceptionHandler.throwCSException("Sicil No,Bildiren Kurum,Dosya No,Hukuki İşlem Türü zorunlu alanlardır.");
						temp.put("SICIL_NO", inbag.get("REGISTRY_NO").toString());
						temp.put("BILDIREN_KURUM", inbag.get("TABLE", i, "BILDIREN_KURUM").toString());
						temp.put("DOSYA_NO", inbag.get("TABLE", i, "DOSYA_NO").toString());
						temp.put("HUKUKI_ISLEM_TURU", inbag.get("TABLE", i, "HUKUKI_ISLEM_TURU").toString());
						ServiceExecuter.execute(temp);
					}
				}
				if (sel)
					createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"));
				else {
					ExceptionHandler.throwCSException("Herhangi bir kayıt seçiniz.");
				}
			}
			else if (processType.equals("CANCEL")) {
				boolean sel = false;
				for (int i = 0; i < inbag.getSize("TABLE"); i++) {
					if (inbag.get("TABLE", i, "CHECK").toString().equals("1")) {
						sel = true;
						temp.setServiceName(MksServiceEnum.DISTRESS_HC66_CANCEL);
						temp.put("OBJID", inbag.get("TABLE", i, "OBJID").toString());
						ServiceExecuter.execute(temp);
					}
				}
				if (sel) {
					outbag.put("CORE_MESSAGE", "Mesajınız " + temp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
					outbag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
				}
				else {
					ExceptionHandler.throwCSException("Herhangi bir kayıt seçiniz.");
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outbag;
	}
}