package tr.com.mkk.ksp.fop.presentation.aurora;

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
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopNotifParamEntry;


/**
 * @author scelik
 * 
 */

public class KTE28AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KTE28_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spIn = new SP();
		SP spMessage;

		try {
			String islem = inBag.get("ISLEM").toString();
			if (StringUtils.equals(islem, KSPConstants.FOP_PROCESS_TYPE_UPDATE))
				spMessage = createMessage(inBag, KSPConstants.KIYMET_TRANSFER_ESLESTIRME, FopConstants.PURPOSE_PARAMETER_APPROVE);
			else
				spMessage = createMessage(inBag, KSPConstants.KIYMET_TRANSFER_ESLESTIRME, FopConstants.PURPOSE_PARAMETER_CANCEL);

			spIn.putAll(spMessage);

			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));
			privilage.put("MBR_ID", inBag.get("MBR_ID").toString());
			FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			spIn.put("FOP_NOTIF_PARAM_ENTRY_OID", inBag.get("FOP_NOTIF_PARAM_ENTRY_OID").toString());
			spIn.put("FOP_NOTIF_PARAM_OID", inBag.get("FOP_NOTIF_PARAM_OID").toString());
			spIn.put("MBR_ID", inBag.get("MBR_ID").toString());

			int index = 1;
			boolean recordSelected = false;
			for (int i = 0; i < inBag.getSize("LIST"); i++) {
				if (inBag.get("LIST", i, "SECIM").toString().equals("1")) {
					recordSelected = true;
					spIn.put("ORDER_INDEX", index);
					spIn.put("USER_AUTH_FLAG", inBag.get("LIST", i, "USER_AUTH_FLAG").toString());
					spIn.put("MT548", inBag.get("LIST", i, "MT548").toString());
					spIn.put("MT578", inBag.get("LIST", i, "MT578").toString());
					spIn.put("MT544_MT546", inBag.get("LIST", i, "MT544_MT546").toString());
					spIn.put("MT564", inBag.get("LIST", i, "MT564").toString());
					spIn.put("MT567", inBag.get("LIST", i, "MT567").toString());
					spIn.put("MT535", inBag.get("LIST", i, "MT535").toString());
					index++;
					if (StringUtils.equals(islem, KSPConstants.FOP_PROCESS_TYPE_UPDATE)) {
						spIn.setServiceName(MksServiceEnum.FOP_PARAMETERS_APPROVE);
					}
					else if (StringUtils.equals(islem, KSPConstants.FOP_PROCESS_TYPE_CANCEL))
						spIn.setServiceName(MksServiceEnum.FOP_PARAMETERS_CANCEL);
					ServiceExecuter.execute(spIn);
				}
			}
			if (!recordSelected)
				ExceptionHandler.throwCSException("Onay veya iptal işlemi için kayıt seçiniz.");

			outBag.put("CORE_MESSAGE", " Mesajınız " + spMessage.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir.");
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KTE28_GET_FOP_NOTIF_PARAM_ENTRY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KTE28_GET_FOP_NOTIF_PARAM_ENTRY)
 public static CSBag getFopNotifParamEntry(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fop from FopNotifParamEntry fop, Member mbr " +
					"where mbr.objid=fop.mbrIdOid " +
					"and fop.opStat =:opStat " +
					"and mbr.mbrId =:mbrId ");
			query.setParameter("opStat", KSPConstants.FOP_OPSTAT_GIRIS);
			query.setParameter("mbrId", inBag.get("MBR_ID").toString());
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				FopNotifParamEntry fopNotifParamEntry = (FopNotifParamEntry) list.get(i);
				outBag.put("FOP_NOTIF_PARAM_ENTRY_OID", null != fopNotifParamEntry.getObjid() ? fopNotifParamEntry.getObjid() : "");
				outBag.put("FOP_NOTIF_PARAM_OID", null != fopNotifParamEntry.getFopNotifParamOid() ? fopNotifParamEntry.getFopNotifParamOid() : "");
				outBag.put("LIST", i, "USER_AUTH_FLAG", null != fopNotifParamEntry.getUserAuthFlag() ? fopNotifParamEntry.getUserAuthFlag() : "");
				outBag.put("LIST", i, "MT548", null != fopNotifParamEntry.getMt548() ? fopNotifParamEntry.getMt548() : "");
				outBag.put("LIST", i, "MT578", null != fopNotifParamEntry.getMt578() ? fopNotifParamEntry.getMt578() : "");
				outBag.put("LIST", i, "MT544_MT546", null != fopNotifParamEntry.getMt544mt546() ? fopNotifParamEntry.getMt544mt546() : "");
				outBag.put("LIST", i, "MT545_MT547", null != fopNotifParamEntry.getMt545mt547() ? fopNotifParamEntry.getMt545mt547() : "");
				outBag.put("LIST", i, "MT564", null != fopNotifParamEntry.getMt564() ? fopNotifParamEntry.getMt564() : "");
				outBag.put("LIST", i, "MT567", null != fopNotifParamEntry.getMt567() ? fopNotifParamEntry.getMt567() : "");
				outBag.put("LIST", i, "MT548_INSIDE_OP", null != fopNotifParamEntry.getMt548insideOp() ? fopNotifParamEntry.getMt548insideOp() : "");
				outBag.put("LIST", i, "MT578_INSIDE_OP", null != fopNotifParamEntry.getMt578insideOp() ? fopNotifParamEntry.getMt578insideOp() : "");
				outBag.put("LIST", i, "MT544_MT546_INSIDE_OP",
						null != fopNotifParamEntry.getMt544mt546insideOp() ? fopNotifParamEntry.getMt544mt546insideOp() : "");
				outBag.put("LIST", i, "MT535", null != fopNotifParamEntry.getMt535() ? fopNotifParamEntry.getMt535() : "");

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}
}
