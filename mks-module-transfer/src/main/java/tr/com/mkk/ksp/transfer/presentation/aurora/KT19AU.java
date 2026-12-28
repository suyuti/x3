package tr.com.mkk.ksp.transfer.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.exception.DaoException;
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
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class KT19AU extends AuroraScreenUI {

	private static final int OBJID = 0;
	private static final int MESSAGE_ID = 1;
	private static final int MSG_SEQ_NO = 2;
	private static final int ISIN = 3;
	private static final int SEC_ADD_DEF_CODE = 4;
	private static final int TRANS_AMOUNT = 5;
	private static final int SDR_MBR_ID = 6;
	private static final int SDR_MBR_ACC_NO = 7;
	private static final int RCV_MBR_ID = 8;
	private static final int RCV_MBR_ACC_NO = 9;

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT19_ISSUER_CONFIRM)
 public static CSBag issuerConfirm(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();

		int orderIndex = 0;
		MksServiceEnum serviceName = null;

		try {
			String msgPurpose = null;

			String button = inBag.get(TransferConstants.KT_BUTTON).toString();
			if (button.equals("CONFIRM")) {
				serviceName = MksServiceEnum.KT_ISSUER_CONFIRM;
				msgPurpose = TransferConstants.PURPOSE_ISSUER_CONFIRM_TRANS;
			}
			else if (button.equals("REJECT")) {
				serviceName = MksServiceEnum.KT_ISSUER_REJECT;
				msgPurpose = TransferConstants.PURPOSE_ISSUER_REJECT_TRANS;
			}
			else if (button.equals("CANCEL")) {
				serviceName = MksServiceEnum.KT_ISSUER_REJECT;
				msgPurpose = TransferConstants.PURPOSE_BROKERAGE_CANCEL_TRANS;
			}
			else {
				ExceptionHandler.throwCSException("Yapılacak işlem belirlenemedi!..");
			}

			// Mesaj kayıt işlemi..
			SP spout = createMessage(inBag, KSPConstants.KIYMET_TRANSFER, msgPurpose);

			for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
				if (inBag.get("OTABLE", i, "Choose").toString().equals("1")) {
					if (inBag.get("OTABLE", i, "Message") == null || inBag.get("OTABLE", i, "Message").toString().equals(""))
						ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

					if (inBag.get("OTABLE", i, "Order") == null || inBag.get("OTABLE", i, "Order").toString().equals(""))
						ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

					orderIndex++;
					TransferUtil.call_SERVICE_KT(spout, orderIndex,
							inBag.get("OTABLE", i, "Message").toString(),
							inBag.get("OTABLE", i, "Order").toString(),
							"",
							serviceName,
							orderResult, TransferConstants.CHECK_FLAG_IS_TRUE,
							TransferConstants.KT_IN_NEW_TX);
				}
			}

			StringBuilder sb = new StringBuilder();

			sb.append(" Mesajınız ").append(spout.getAsString("MESSAGE_ID")).append(" mesaj numarası ile sistemimize kaydedilmiştir.").append("\n");
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				sb.append(j).append(". emrin sonucu:   ").append(orderResult.getAsString("LIST", j, "MESSAGE_ID")).append("   ")
						.append(orderResult.getAsString("LIST", j, "ORDER_NO")).append("   ").append(orderResult.getAsString("LIST", j, "ERROR_CODE"))
						.append("   ").append(orderResult.getAsString("LIST", j, "ERROR_DETAILS")).append("\n");
			}
			outBag.put("CORE_MESSAGE", sb.toString());
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT19_GET_TRANS_LIST_FOR_ISS_CONFIRM, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT19_GET_TRANS_LIST_FOR_ISS_CONFIRM)
 public static CSBag getSecTransListForIssuerConfirm(CSBag inBag) throws CSException, DaoException {
		CSBag outBag = new CSBag();
		String issMbrId = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
		Session session;
		int index = 0;

		try {

			session = HibernateUtil.getSession();
			String sqlStr = " select sc.objid, msg.messageId, sc.msgSeqNo, im.isin.isin, sad.addDefCode, sc.transAmount, sdraim.memberByMbrIdOid.mbrId, sdraim.mbrAccNo, rcvMbr.mbrId, rcvaim.mbrAccNo "
					+ "	from SecTransEntry sc, IsinsMic im, Message msg, AccsInMbr sdraim, SubAccount sa, Member rcvMbr, SecAdditionalDef sad, AccsInMbr rcvaim, SubAccount ra, Member issMbr "
					+ "	where sc.isinMicOid=im.objid and sc.canceledSecTransOid is null and sc.msgIdOid = msg.objid and rcvMbr.objid = sc.rcvMbrIdOid and rcvaim.memberByMbrIdOid.objid = rcvMbr.objid and rcvaim.account.objid = sc.rcvInvAccNoOid and sc.rcvInvSubaccNoOid = ra.objid and sc.addDefCodeOid = sad.objid and sdraim.account.objid = sc.sdrInvAccNoOid and sc.sdrInvSubaccNoOid = sa.objid and sc.opStat=:opStat and im.isin.mbrIdOid=issMbr and issMbr.mbrId=:issMbrId ";

			if (!inBag.get("RECEIVER_MEMBER").toString().equals(""))
				sqlStr += "and rcvMbr.mbrId=:rcvMbrId ";
			if (!inBag.get("SENDER_MEMBER").toString().equals(""))
				sqlStr += "and sdraim.memberByMbrIdOid.mbrId=:sdrMbrId ";
			if (!inBag.get("SENDER_ACCNO").toString().equals(""))
				sqlStr += "and sdraim.mbrAccNo=:sdrAccNo ";
			if (!inBag.get("RECEIVER_ACCNO").toString().equals(""))
				sqlStr += "and sc.rcvInvAccNoOid=:rcvAccNoOid ";
			if (!inBag.get("MESSAGE_ID").toString().equals(""))
				sqlStr += "and msg.messageId=:msgId ";
			if (!inBag.get("ISIN").toString().equals(""))
				sqlStr += "and im.isin.isin=:isin ";

			sqlStr += "order by msg.messageId,sc.msgSeqNo ";

			Query<Object[]> query = session.createQuery(sqlStr);

			if (!inBag.get("SENDER_MEMBER").toString().equals(""))
				query.setParameter("sdrMbrId", inBag.get("SENDER_MEMBER").toString());
			if (!inBag.get("RECEIVER_MEMBER").toString().equals(""))
				query.setParameter("rcvMbrId", inBag.get("RECEIVER_MEMBER").toString());
			if (!inBag.get("SENDER_ACCNO").toString().equals(""))
				query.setParameter("sdrAccNo", inBag.get("SENDER_ACCNO").toString());
			if (!inBag.get("RECEIVER_ACCNO").toString().equals(""))
				query.setParameter("rcvAccNoOid",
						TransferUtil.call_ACCOUNT_GET_MBRID_ACCNO(inBag.get("RECEIVER_MEMBER").toString(), inBag.get("RECEIVER_ACCNO").toString()));
			if (!inBag.get("MESSAGE_ID").toString().equals(""))
				query.setParameter("msgId", inBag.get("MESSAGE_ID").toString());
			if (!inBag.get("ISIN").toString().equals(""))
				query.setParameter("isin", inBag.get("ISIN").toString());

			query.setParameter("opStat", KSPConstants.ORDER_STATUE_ISSUER_CONFIRM);
			query.setParameter("issMbrId", issMbrId);

			List<Object[]> list = query.list();

			for (int i = 0; i < list.size(); i++) {

				Object[] secTrans = list.get(i);

				outBag.put("OTABLE", index, "OBJ_ID", secTrans[OBJID].toString());
				outBag.put("OTABLE", index, "Message", secTrans[MESSAGE_ID].toString());
				outBag.put("OTABLE", index, "Order", secTrans[MSG_SEQ_NO].toString());
				outBag.put("OTABLE", index, "ISIN", secTrans[ISIN].toString());
				outBag.put("OTABLE", index, "SecAddDef", secTrans[SEC_ADD_DEF_CODE].toString());
				outBag.put("OTABLE", index, "NumberTransfered", secTrans[TRANS_AMOUNT].toString());
				// Emirdeki alıcı yatırımcı bilgileri ve kontrol bilgileri
				// outBag'e konur
				outBag.put("OTABLE", index, "RECEIVER_INV_INFO",
						getInvestorInfo(secTrans[RCV_MBR_ID].toString(), secTrans[RCV_MBR_ACC_NO].toString()));
				// Emirdeki gönderen yatırımcı bilgileri ve kontrol bilgileri
				// outBag'e konur
				outBag.put("OTABLE", index, "SENDER_INV_INFO", getInvestorInfo(secTrans[SDR_MBR_ID].toString(), secTrans[SDR_MBR_ACC_NO].toString()));

				index++;
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}

		return outBag;
	}

	private static String getInvestorInfo(String mbrId, String mbrAccNo) throws KSPException {
		SP investorSP = new SP();
		investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		investorSP.put("MEMBER_ID", mbrId);
		investorSP.put("ACC_NO", mbrAccNo);
		investorSP = ServiceExecuter.execute(investorSP);
		String investorInfo = "";
		int j = 0;
		for (j = 0; j < investorSP.getSize("LIST") - 1; j++) {
			investorInfo += (investorSP.getAsString("LIST", j, "FIRST_NAME") + " " + investorSP.getAsString("LIST", j, "LAST_NAME") + " "
					+ investorSP.getAsString("LIST", j, "TITLE")).trim() + ", ";
		}
		if (investorSP.getSize("LIST") > 0) {
			investorInfo += (investorSP.getAsString("LIST", j, "FIRST_NAME") + " " + investorSP.getAsString("LIST", j, "LAST_NAME") + " "
					+ investorSP.getAsString("LIST", j, "TITLE")).trim();
		}
		return investorInfo;
	}
}
