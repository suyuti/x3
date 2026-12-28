/*
 * Created on 17.Şub.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;

/**
 * @author hpekgoz
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class HK50AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK50_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		try {
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_DIVIDENT_PAYMENT_NOT_PAID_ENTRY);

			int seqNo = 0;
			boolean processed = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECTED").toBoolean()) {
					if (inBag.get("TABLE", i, "VALOR_DATE").toString().equals(""))
						ExceptionHandler.throwCSException(String.valueOf(i + 1) + " sıradaki kayıt için 'Valör Tarihi' girilmesi gerekmektedir");
					SP spSendParams = new SP();
					spSendParams.putAll(spOut);
					spSendParams.put("PAYMENT_TYPE", inBag.get("PAYMENT_TYPE").toString());
					spSendParams.put("MESSAGE_OID", spOut.getAsString("MESSAGE_OID"));
					spSendParams.put("ORDER_INDEX", ++seqNo);
					spSendParams.put("SENDER_MEMBER", spOut.getAsString("SENDER_MEMBER"));
					spSendParams.put("RU_OID", inBag.get("TABLE", i, "RU_OID").toString());
					spSendParams.put("VALOR_DATE", inBag.get("TABLE", i, "VALOR_DATE").toString());
					spSendParams.put("BANK_CODE", inBag.get("TABLE", i, "BANK_CODE").toString());
					spSendParams.put("BRANCH_CODE", inBag.get("TABLE", i, "BRANCH_CODE").toString());
					spSendParams.put("BANK_ACC_NO", inBag.get("TABLE", i, "BANK_ACC_NO").toString());
					spSendParams.put("NAME_SURNAME_TITLE", inBag.get("TABLE", i, "NAME_SURNAME_TITLE").toString());
					spSendParams.put("EXPLANATION", inBag.get("TABLE", i, "EXPLANATION").toString());
					spSendParams.put("REF_NO", inBag.get("RU_REFNO").toString());
					spSendParams.put("MIC", inBag.get("TABLE", i, "MIC").toString());
					spSendParams.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
					spSendParams.put("ADD_DEF_CODE", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
					spSendParams.put("MBR_ID", inBag.get("TABLE", i, "MBR_ID").toString());
					spSendParams.put("ACC_NO", inBag.get("TABLE", i, "ACC_NO").toString());
					spSendParams.put("SUB_ACC_NO", inBag.get("TABLE", i, "SUB_ACC_NO").toString());
					spSendParams.setServiceName(MksServiceEnum.MKK_HK_50_PROCESS);
					ServiceExecuter.execute(spSendParams);
					processed = true;
				}
			}
			if (processed) {
				createSuccessScreenMessage(inBag, spOut.getAsString("MESSAGE_ID"));
			}
			else {
				createScreenMessage(inBag, "0");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return inBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK50_GET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK50_GET_LIST)
 public static CSBag getList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String mbrId = inBag.get("MBR_ID").toString();
		String accNo = inBag.get("ACC_NO").toString();
		String subAccNo = inBag.get("SUB_ACC_NO").toString();
		String ruRefNo = inBag.get("RU_REFNO").toString();

		if ("".equals(ruRefNo))
			ExceptionHandler.throwCSException("Lütfen hak Kullanım referans numarasını giriniz!");

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String queryString = " select rUser.objid, imic.mic.mic, imic.isin.isin, mbr.mbrId, aim.mbrAccNo, sacc.subAccCode, sad.addDefCode, rUser.ruBalance"
					+
					" from RightUsers rUser, RightUsingInfo ruInfo, SubAccount sacc, Member mbr, AccsInMbr aim, IsinsMic imic, SecAdditionalDef sad, Member issuerMbr"
					+
					" where rUser.ruRefOid = ruInfo.objid" +
					" and imic.objid = ruInfo.isinMicOid" +
					" and rUser.mbrIdOid = mbr.objid" +
					" and rUser.subAccIdOid = sacc.objid" +
					" and rUser.accIdOid = aim.account" +
					" and aim.memberByMbrIdOid.objid = mbr.objid" +
					" and ruInfo.mbrIdOid = issuerMbr.objid" +
					"	and rUser.addDefOid = sad.objid" +
					" and (rUser.opType=:opType1 or rUser.opType=:opType2 or rUser.opType=:opType3)" +
					" and rUser.opStat=:opStat" +
					"	and rUser.ruBalance>0" +
					" and ruInfo.refNo=:ruRefNo";
			if (!"".equals(mbrId))
				queryString += " and mbr.mbrId =:mbrId";
			if (!"".equals(accNo))
				queryString += " and aim.mbrAccNo =:accNo";
			if (!"".equals(subAccNo))
				queryString += " and sacc.subAccCode=:subAccCode";
			else
				queryString += " and (sacc.subAccCode=:subAccCode1 or sacc.subAccCode=:subAccCode2 or rUser.mkkDistFlag=:distTrueFlag)";

			queryString += " order by mbr.mbrId, aim.mbrAccNo, sacc.subAccCode, imic.isin.isin, sad.addDefCode,rUser.ruBalance";

			Query<?> query = session.createQuery(queryString);
			query.setParameter("opStat", RightUsingConstants.GIRIS);
			query.setParameter("opType1", KSPConstants.RU_OPCODE_TEMETTU_BRUT);
			query.setParameter("opType2", KSPConstants.RU_OPCODE_TEMETTU_NET);
			query.setParameter("opType3", KSPConstants.RU_OPCODE_TEMETTU_FARK);
			query.setParameter("ruRefNo", ruRefNo);

			if (!"".equals(mbrId))
				query.setParameter("mbrId", mbrId);
			if (!"".equals(accNo))
				query.setParameter("accNo", accNo);
			if (!"".equals(subAccNo))
				query.setParameter("subAccCode", subAccNo);
			else {
				query.setParameter("subAccCode1", KSPConstants.HACZ);
				query.setParameter("subAccCode2", KSPConstants.OPPOSE_ALT_HESABI);
				query.setParameter("distTrueFlag", RightUsingConstants.DIST_FLAG_T);
			}

			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				outBag.put("TABLE", i, "RU_OID", row[0].toString());
				outBag.put("TABLE", i, "MIC", row[1].toString());
				outBag.put("TABLE", i, "ISIN", row[2].toString());
				outBag.put("TABLE", i, "MBR_ID", row[3].toString());
				outBag.put("TABLE", i, "ACC_NO", row[4].toString());
				outBag.put("TABLE", i, "SUB_ACC_NO", row[5].toString());
				outBag.put("TABLE", i, "ADD_DEF_CODE", row[6].toString());
				outBag.put("TABLE", i, "BALANCE", row[7].toString());
				outBag.put("TABLE", i, "VALOR_DATE", new MKKDateTime(true).toDateString());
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
