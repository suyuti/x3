package tr.com.mkk.ksp.member.presentation.aurora;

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
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MbrEntFeeNotif;
import tr.com.mkk.ksp.member.orm.MbrEntFeeNotifEntry;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author scelik
 */
public class TU22AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.TU22_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spIn = new SP();
		String type = inBag.get("PROCESS_TYPE").toString();
		String processType = inBag.get("OP_TYPE").toString();
		String purpose = "";

		try {

			boolean isCheckedAny = false;
			int index = 0;

			if (type.equals("APPROVE")) {
				if (processType.equals(MemberConstants.OP_TYPE_ENTRY))
					purpose = MemberConstants.MSG_PURPOSE_TU22_ENTRY_APPROVE_MBR_ENT_FEE_NOTIFS;
				else
					purpose = MemberConstants.MSG_PURPOSE_TU22_UPDATE_APPROVE_MBR_ENT_FEE_NOTIFS;
			}
			else if (type.equals("CANCEL")) {
				if (processType.equals(MemberConstants.OP_TYPE_ENTRY))
					purpose = MemberConstants.MSG_PURPOSE_TU22_ENTRY_CANCEL_MBR_ENT_FEE_NOTIFS;
				else
					purpose = MemberConstants.MSG_PURPOSE_TU22_UPDATE_CANCEL_MBR_ENT_FEE_NOTIFS;

			}

			SP spMessage = createMessage(inBag, KSPConstants.UYE, purpose);

			for (int i = 0; i < inBag.getSize("LIST"); i++) {
				if (inBag.get("LIST", i, "CHECK").toBoolean()) {
					if (index > 0)
						ExceptionHandler.throwCSException("Birden fazla kayıt seçilemez.");
					index++;
					isCheckedAny = true;
				}
			}
			if (isCheckedAny) {
				for (int i = 0; i < inBag.getSize("LIST"); i++) {
					if (inBag.get("LIST", i, "CHECK").toString().equals("1")) {
						spIn.putAll(spMessage);
						spIn.put("OP_TYPE", inBag.get("OP_TYPE").toString());
						spIn.put("OBJID", inBag.get("LIST", i, "OBJID").toString());
						spIn.put("MEMBERSHIP_TYPE", inBag.get("LIST", i, "MEMBERSHIP_TYPE").toString());
						spIn.put("PAID_CAPITAL", inBag.get("LIST", i, "PAID_CAPITAL").toString());
						spIn.put("MEMBERSHIP_FEE", inBag.get("LIST", i, "MEMBERSHIP_FEE").toString());
						spIn.put("MBR_ID_OID", inBag.get("LIST", i, "MBR_ID_OID").toString());
						spIn.put("MBR_ENT_FEE_NOTIF_OID", inBag.get("LIST", i, "MBR_ENT_FEE_NOTIF_OID").toString());

						if (!"".equals(purpose)) {
							if (type.equals("APPROVE")) {
								spIn.setServiceName(MksServiceEnum.TU22_APPROVE_ENT_FEE_NOTIFS);
							}
							else if (type.equals("CANCEL")) {
								spIn.setServiceName(MksServiceEnum.TU22_CANCEL_ENT_FEE_NOTIFS);
							}
							ServiceExecuter.execute(spIn);
						}
					}
				}

				createSuccessScreenMessage(outBag, spMessage.getAsString("MESSAGE_ID"));
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.TU22_GET_MBR_ENT_FEE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_TU22_GET_MBR_ENT_FEE_LIST)
 public static CSBag getMbrEntFeeNotifEntrytList(CSBag inBag) throws CSException, KSPException {

		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBufferEntry = new StringBuilder();
			strBufferEntry.append("select mbrEnt from MbrEntFeeNotifEntry mbrEnt, Member mbr ");
			strBufferEntry.append("where mbr.objid=mbrEnt.mbrIdOid ");
			strBufferEntry.append("and mbrEnt.opType =:opType ");
			strBufferEntry.append("and mbrEnt.opStat =:opStat ");
			if (!StringUtils.equals(inBag.get("MBR_ID").toString(), ""))
				strBufferEntry.append("and mbr.mbrId =:mbrId ");
			Query<?> queryEntry = session.createQuery(strBufferEntry.toString());
			queryEntry.setParameter("opType", inBag.get("TYPE").toString());
			queryEntry.setParameter("opStat", MemberConstants.OP_STAT_ENTRY);
			if (!StringUtils.equals(inBag.get("MBR_ID").toString(), ""))
				queryEntry.setParameter("mbrId", inBag.get("MBR_ID").toString());
			List listEntry = queryEntry.list();
			for (int i = 0; i < listEntry.size(); i++) {
				MbrEntFeeNotifEntry mbrEnt = (MbrEntFeeNotifEntry) listEntry.get(i);
				outBag.put("LIST_ENTRY", i, "OBJID", null != mbrEnt.getObjid() ? mbrEnt.getObjid() : "");
				outBag.put("LIST_ENTRY", i, "MEMBERSHIP_TYPE", null != mbrEnt.getMembershipType() ? mbrEnt.getMembershipType() : "");
				outBag.put("LIST_ENTRY", i, "PAID_CAPITAL", null != mbrEnt.getPaidCapital() ? mbrEnt.getPaidCapital().toString() : "");
				outBag.put("LIST_ENTRY", i, "MEMBERSHIP_FEE", null != mbrEnt.getMembershipFee() ? mbrEnt.getMembershipFee().toString() : "");
				outBag.put("LIST_ENTRY", i, "MBR_ID_OID", null != mbrEnt.getMbrIdOid() ? mbrEnt.getMbrIdOid() : "");
				outBag.put("LIST_ENTRY", i, "MBR_ENT_FEE_NOTIF_OID", null != mbrEnt.getMbrEntFeeNotifOid() ? mbrEnt.getMbrEntFeeNotifOid() : "");
				if (mbrEnt.getMbrIdOid() != null) {
					Member member = MemberUtil.getMember("", mbrEnt.getMbrIdOid(), "", "", "", "", "");
					outBag.put("LIST_ENTRY", i, "MBR_ID", member.getMbrId());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.TU22_GET_MBR_ENT_FEE_NOTIF_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_TU22_GET_MBR_ENT_FEE_NOTIF_LIST)
 public static CSBag getMbrEntFeeNotiftList(CSBag inBag) throws CSException, KSPException {

		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBuffer = new StringBuilder();
			strBuffer.append("select mbrEnt from MbrEntFeeNotif mbrEnt, Member mbr ");
			strBuffer.append("where mbr.objid=mbrEnt.mbrIdOid ");
			strBuffer.append("and mbr.mbrId =:mbrId ");
			Query<?> query = session.createQuery(strBuffer.toString());
			query.setParameter("mbrId", inBag.get("MBR_ID").toString());
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MbrEntFeeNotif mbrEnt = (MbrEntFeeNotif) list.get(i);
				outBag.put("LIST", i, "OBJID", null != mbrEnt.getObjid() ? mbrEnt.getObjid() : "");
				outBag.put("LIST", i, "MEMBERSHIP_TYPE", null != mbrEnt.getMembershipType() ? mbrEnt.getMembershipType() : "");
				outBag.put("LIST", i, "PAID_CAPITAL", null != mbrEnt.getPaidCapital() ? mbrEnt.getPaidCapital().toString() : "");
				outBag.put("LIST", i, "MEMBERSHIP_FEE", null != mbrEnt.getMembershipFee() ? mbrEnt.getMembershipFee().toString() : "");
				if (mbrEnt.getMbrIdOid() != null) {
					Member member = MemberUtil.getMember("", mbrEnt.getMbrIdOid(), "", "", "", "", "");
					outBag.put("LIST", i, "MBR_ID", member.getMbrId());
				}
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
