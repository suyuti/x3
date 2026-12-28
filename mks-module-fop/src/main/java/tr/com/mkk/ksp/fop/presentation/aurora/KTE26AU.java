package tr.com.mkk.ksp.fop.presentation.aurora;

import java.util.List;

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
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopNotifParam;


/**
 * @author scelik
 * 
 */

public class KTE26AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KTE26_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spIn = new SP();
		SP spMessage;

		try {
			spMessage = createMessage(inBag, KSPConstants.KIYMET_TRANSFER_ESLESTIRME, FopConstants.PURPOSE_PARAMETER_UPDATE);
			spIn.putAll(spMessage);

			SP privilage = new SP();
			privilage.put("USER_CODE", spIn.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));
			privilage.put("MBR_ID", inBag.get("MBR_ID").toString());
			FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			spIn.put("OBJID", inBag.get("OBJID").toString());
			spIn.put("MBR_ID", inBag.get("MBR_ID").toString());
			spIn.put("USER_AUTH_FLAG", inBag.get("USER_AUTH_FLAG").toString());
			spIn.put("MT548", inBag.get("MT548").toString());
			spIn.put("MT578", inBag.get("MT578").toString());
			spIn.put("MT564", inBag.get("MT564").toString());
			spIn.put("MT567", inBag.get("MT567").toString());
			spIn.put("MT544_MT546", inBag.get("MT544_MT546").toString());
			spIn.put("MT545_MT547", inBag.get("MT545_MT547").toString());
			spIn.put("MT535", inBag.get("MT535").toString());

			spIn.put("NO_MT548_INSIDER_OP", inBag.get("NO_MT548_INSIDER_OP").toString());
			spIn.put("NO_MT578_INSIDER_OP", inBag.get("NO_MT578_INSIDER_OP").toString());
			spIn.put("NO_MT544_MT546_INSIDER_OP", inBag.get("NO_MT544_MT546_INSIDER_OP").toString());

			spIn.setServiceName(MksServiceEnum.FOP_PARAMETERS_UPDATE);
			ServiceExecuter.execute(spIn);

			outBag.put("CORE_MESSAGE", " Mesajınız " + spMessage.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir.");
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KTE26_GET_FOP_NOTIF_PARAM, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KTE26_GET_FOP_NOTIF_PARAM)
 public static CSBag getFopNotifParam(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fop from FopNotifParam fop, Member mbr " +
					"where mbr.objid=fop.mbrIdOid " +
					"and mbr.mbrId =:mbrId ");
			query.setParameter("mbrId", inBag.get("MBR_ID").toString());
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				FopNotifParam fopNotifParam = (FopNotifParam) list.get(i);
				outBag.put("OBJID", null != fopNotifParam.getObjid() ? fopNotifParam.getObjid() : "");
				outBag.put("USER_AUTH_FLAG", null != fopNotifParam.getUserAuthFlag() ? fopNotifParam.getUserAuthFlag() : "");
				outBag.put("MT548", null != fopNotifParam.getMt548() ? fopNotifParam.getMt548() : "");
				outBag.put("MT578", null != fopNotifParam.getMt578() ? fopNotifParam.getMt578() : "");
				outBag.put("MT544_MT546", null != fopNotifParam.getMt544mt546() ? fopNotifParam.getMt544mt546() : "");
				outBag.put("MT545_MT547", null != fopNotifParam.getMt545mt547() ? fopNotifParam.getMt545mt547() : "");
				outBag.put("MT564", null != fopNotifParam.getMt564() ? fopNotifParam.getMt564() : "");
				outBag.put("MT567", null != fopNotifParam.getMt567() ? fopNotifParam.getMt567() : "");
				outBag.put("MT535", null != fopNotifParam.getMt535() ? fopNotifParam.getMt535() : "");

				outBag.put("NO_MT548_INSIDER_OP", FopUtil.getInsiderOpNotifParam(fopNotifParam.getMt548insideOp()));
				outBag.put("NO_MT578_INSIDER_OP", FopUtil.getInsiderOpNotifParam(fopNotifParam.getMt578insideOp()));
				outBag.put("NO_MT544_MT546_INSIDER_OP", FopUtil.getInsiderOpNotifParam(fopNotifParam.getMt544mt546insideOp()));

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
