package tr.com.mkk.ksp.collateral.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author scelik
 */
public class RT78AU extends AuroraScreenUI implements ErrorConstants {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT78_GET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT78_GET_LIST)
 public static CSBag getList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			String mbrId = inBag.get("MBR_ID").toString();
			String plType = inBag.get("PL_TYPE").toString();
			String opStat = inBag.get("OP_STAT").toString();

			String sqlString = (" select pt.altArtFlag, pt.plContractNo, pt.plReason, msg.receivedDate, "
					+ "mem1.mbrId, aim1.mbrAccNo, sa1.subAccCode, mem2.mbrId,  "
					+ "aim2.mbrAccNo, sa2.subAccCode, mem3.mbrId, aim3.mbrAccNo, sa3.subAccCode, "
					+ "im.mic.mic, im.isin.isin, sad.addDefCode, pt.objid, pb.plBalance "
					+ "from " +
					" PlTransaction pt, " +
					" PlBalance pb, " +
					" Member mem1, " +
					" Member mem2, " +
					" Member mem3, " +
					" AccsInMbr aim1, " +
					" AccsInMbr aim2, " +
					" AccsInMbr aim3, " +
					" SubAccount sa1, " +
					" SubAccount sa2, " +
					" SubAccount sa3, " +
					" Message msg, " +
					" IsinsMic im, " +
					" SecAdditionalDef sad  " +
					" where pt.plBalanceOid = pb.objid  " +
					" and pt.msgIdOid = msg.objid " +
					" and pt.plOwnerMbrIdOid = mem1.objid " +
					" and pt.plOwnerAccIdOid = aim1.account.objid " +
					" and pt.plOwnerSubAccNoOid = sa1.objid " +
					" and pt.sdrMbrIdOid = mem2.objid " +
					" and pt.sdrAccIdOid = aim2.account.objid " +
					" and pt.sdrSubAccNoOid = sa2.objid  " +
					" and pt.rcvMbrIdOid = mem3.objid " +
					" and pt.rcvAccIdOid = aim3.account.objid " +
					" and pt.rcvSubAccNoOid = sa3.objid " +
					" and pb.isinsMicOid = im.objid " +
					" and pb.secAdditionalDefOid = sad.objid ") +
					" and ((pt.altArtFlag = 'L' and mem3.mbrId =:mbrId) or (pt.altArtFlag = 'R' and mem2.mbrId =:mbrId)) " +
					" and pb.plBalance != 0 " +
					" and pt.opStat =:opStat  and pt.plType =:plType ";

			query = session.createQuery(sqlString);
			query.setParameter("mbrId", mbrId);
			query.setParameter("plType", plType);
			query.setParameter("opStat", opStat);
			List<?> list = query.list();
			Object[] obj = null;
			int i = 0;

			for (i = 0; i < list.size(); ++i) {
				obj = (Object[]) list.get(i);

				outBag.put("LIST", i, "ALT_ART_FLAG", obj[0] != null ? obj[0].toString() : "");
				outBag.put("LIST", i, "REF_NO", obj[1] != null ? obj[1].toString() : "");
				outBag.put("LIST", i, "PL_REASON", obj[2] != null ? obj[2].toString() : "");
				outBag.put("LIST", i, "MSG_DATE", obj[3] != null ? obj[3].toString() : "");
				outBag.put("LIST", i, "PL_OWNER_MBR_ID", obj[4] != null ? obj[4].toString() : "");
				outBag.put("LIST", i, "PL_OWNER_ACC_NO", obj[5] != null ? obj[5].toString() : "");
				outBag.put("LIST", i, "PL_OWNER_SUB_ACC_NO", obj[6] != null ? obj[6].toString() : "");
				outBag.put("LIST", i, "PL_SDR_MBR_ID", obj[7] != null ? obj[7].toString() : "");
				outBag.put("LIST", i, "PL_SDR_ACC_NO", obj[8] != null ? obj[8].toString() : "");
				outBag.put("LIST", i, "PL_SDR_SUB_ACC_NO", obj[9] != null ? obj[9].toString() : "");
				outBag.put("LIST", i, "PL_RCV_MBR_ID", obj[10] != null ? obj[10].toString() : "");
				outBag.put("LIST", i, "PL_RCV_ACC_NO", obj[11] != null ? obj[11].toString() : "");
				outBag.put("LIST", i, "PL_RCV_SUB_ACC_NO", obj[12] != null ? obj[12].toString() : "");
				outBag.put("LIST", i, "MIC", obj[13] != null ? obj[13].toString() : "");
				outBag.put("LIST", i, "ISIN", obj[14] != null ? obj[14].toString() : "");
				outBag.put("LIST", i, "ADD_DEF_CODE", obj[15] != null ? obj[15].toString() : "");
				outBag.put("LIST", i, "PL_TRANSACTIONS_OID", obj[16] != null ? obj[16].toString() : "");
				outBag.put("LIST", i, "PL_BALANCE", obj[17] != null ? obj[17].toString() : "");
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT78_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spIn = new SP();
		SP spRetMsg;

		try {

			int typeCount = inBag.getSize("LIST");
			boolean selected = false;
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get("LIST", i, "CHECK").toString().equals("1")) {
					selected = true;
					break;
				}
				else
					continue;
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			spRetMsg = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.PURPOSE_RT78_ALT_ART_REHIN_CIKIS);
			spIn.putAll(spRetMsg);

			for (int i = 0; i < inBag.getSize("LIST"); i++) {
				if (inBag.get("LIST", i, "CHECK").toString().equals("1")) {

					CollateralUtil.checkUserAndAddDefCodeIsKF(spRetMsg.getAsString("SENDER_USER_OID"), inBag.get("LIST", i, "ADD_DEF_CODE").toString());

					if (inBag.get("LIST", i, "PL_AMOUNT").toString().equals(""))
						ExceptionHandler.throwCSException("Seçilen kayıt için adet bilgisi girilmelidir.");
					spIn.put("ORDER_NO", Integer.toString(i + 1));
					spIn.put("ALT_ART_FLAG", inBag.get("LIST", i, "ALT_ART_FLAG").toString());
					spIn.put("REF_NO", inBag.get("LIST", i, "REF_NO").toString());
					spIn.put("PL_REASON", inBag.get("LIST", i, "PL_REASON").toString());
					spIn.put("MSG_DATE", inBag.get("LIST", i, "MSG_DATE").toString());
					spIn.put("PL_OWNER_MBR_ID", inBag.get("LIST", i, "PL_OWNER_MBR_ID").toString());
					spIn.put("PL_OWNER_ACC_NO", inBag.get("LIST", i, "PL_OWNER_ACC_NO").toString());
					spIn.put("PL_OWNER_SUB_ACC_NO", inBag.get("LIST", i, "PL_OWNER_SUB_ACC_NO").toString());
					spIn.put("PL_SDR_MBR_ID", inBag.get("LIST", i, "PL_SDR_MBR_ID").toString());
					spIn.put("PL_SDR_ACC_NO", inBag.get("LIST", i, "PL_SDR_ACC_NO").toString());
					spIn.put("PL_SDR_SUB_ACC_NO", inBag.get("LIST", i, "PL_SDR_SUB_ACC_NO").toString());
					spIn.put("PL_RCV_MBR_ID", inBag.get("LIST", i, "PL_RCV_MBR_ID").toString());
					spIn.put("PL_RCV_ACC_NO", inBag.get("LIST", i, "PL_RCV_ACC_NO").toString());
					spIn.put("PL_RCV_SUB_ACC_NO", inBag.get("LIST", i, "PL_RCV_SUB_ACC_NO").toString());
					spIn.put("MIC", inBag.get("LIST", i, "MIC").toString());
					spIn.put("ISIN", inBag.get("LIST", i, "ISIN").toString());
					spIn.put("ADD_DEF_CODE", inBag.get("LIST", i, "ADD_DEF_CODE").toString());
					spIn.put("PL_BALANCE", inBag.get("LIST", i, "PL_BALANCE").toString());
					spIn.put("PL_AMOUNT", inBag.get("LIST", i, "PL_AMOUNT").toString());
					spIn.put("PL_COMMENT", inBag.get("LIST", i, "PL_COMMENT").toString());
					spIn.put("PL_TRANSACTIONS_OID", inBag.get("LIST", i, "PL_TRANSACTIONS_OID").toString());
					CollateralUtil.validate(spIn);
					spIn.setServiceName(MksServiceEnum.RT78_ALT_ART_REHIN_CIKIS);
					ServiceExecuter.execute(spIn);
				}
			}
			createScreenMessage(outBag, " Mesajınız " + spRetMsg.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir.");

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
