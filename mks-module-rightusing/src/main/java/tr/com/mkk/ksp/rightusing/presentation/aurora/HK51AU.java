/*
 * Created on 17.Şub.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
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
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.DistressedDivPayments;

/**
 * @author hpekgoz
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class HK51AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK51_APPROVE)
 public static CSBag approve(CSBag inBag) throws CSException {
		try {
			StringBuilder errMsg = new StringBuilder();

			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_DIVIDENT_PAYMENT_NOT_PAID_APPROVE);

			int seqNo = 0;
			boolean islemVar = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECTED").toBoolean()) {
					if (inBag.get("TABLE", i, "MBR_ID") == null || inBag.get("TABLE", i, "MBR_ID").toString().equals("")) {
						ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
					}
					islemVar = true;
					SP spSendParams = new SP();
					spSendParams.putAll(spOut);
					spSendParams.put("MESSAGE_OID", spOut.getAsString("MESSAGE_OID"));
					spSendParams.put("ORDER_INDEX", ++seqNo);
					spSendParams.put("RU_OID", inBag.get("TABLE", i, "RU_OID").toString());
					spSendParams.put("EXPLANATION", inBag.get("TABLE", i, "EXPLANATION").toString());
					spSendParams.put("DIST_DIV_PAY_OID", inBag.get("TABLE", i, "DIST_DIV_PAY_OID").toString());
					spSendParams.setServiceName(MksServiceEnum.HK51_DIV_PAYMENT_APPROVE);
					try {
						ServiceExecuter.executeInNewTx(spSendParams);
					}
					catch (KSPException e) {
						errMsg.append((i + 1) + ". emrin sonucu " + e.getMessage() + "\n");
					}

				}
			}
			if (!islemVar) {
				ExceptionHandler.throwCSException("En az bir mesaj kaydı işaretleyiniz.");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}
			if (islemVar) {
				createSuccessScreenMessage(inBag, spOut.getAsString("MESSAGE_ID"));
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return inBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK51_CANCEL)
 public static CSBag cancel(CSBag inBag) throws CSException {
		try {
			StringBuilder errMsg = new StringBuilder();

			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_DIVIDENT_PAYMENT_NOT_PAID_CANCEL);

			int seqNo = 0;
			boolean islemVar = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECTED").toBoolean()) {
					if (inBag.get("TABLE", i, "MBR_ID") == null || inBag.get("TABLE", i, "MBR_ID").toString().equals("")) {
						ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
					}
					islemVar = true;
					SP spSendParams = new SP();
					spSendParams.putAll(spOut);
					spSendParams.put("MESSAGE_OID", spOut.getAsString("MESSAGE_OID"));
					spSendParams.put("ORDER_INDEX", ++seqNo);
					spSendParams.put("RU_OID", inBag.get("TABLE", i, "RU_OID").toString());
					spSendParams.put("DIST_DIV_PAY_OID", inBag.get("TABLE", i, "DIST_DIV_PAY_OID").toString());
					spSendParams.setServiceName(MksServiceEnum.HK51_DIV_PAYMENT_CANCEL);
					try {
						ServiceExecuter.executeInNewTx(spSendParams);
					}
					catch (KSPException e) {
						errMsg.append((i + 1) + ". emrin sonucu " + e.getMessage() + "\n");
					}

				}
			}
			if (!islemVar) {
				ExceptionHandler.throwCSException("En az bir mesaj kaydı işaretleyiniz.");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}
			if (islemVar) {
				createSuccessScreenMessage(inBag, spOut.getAsString("MESSAGE_ID"));
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return inBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK51_GET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK51_GET_LIST)
 public static CSBag getList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String mbrId = inBag.get("MBR_ID").toString();
		String accNo = inBag.get("ACC_NO").toString();
		String subAccNo = inBag.get("SUB_ACC_NO").toString();
		String ruRefNo = inBag.get("RU_REFNO").toString();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String queryString = " select rUser.objid, ruInfo.refNo, imic.mic.mic, imic.isin.isin, mbr.mbrId, aim.mbrAccNo, sacc.subAccCode, sad.addDefCode, rUser.ruBalance, distDivPay"
					+
					" from RightUsers rUser, RightUsingInfo ruInfo, SubAccount sacc, Member mbr, AccsInMbr aim, IsinsMic imic, SecAdditionalDef sad, Member issuerMbr, DistressedDivPayments distDivPay "
					+
					" where rUser.ruRefOid = ruInfo.objid" +
					" and rUser.objid = distDivPay.secRightUsersOid" +
					" and imic.objid = ruInfo.isinMicOid" +
					" and rUser.mbrIdOid = mbr.objid" +
					" and rUser.subAccIdOid = sacc.objid" +
					" and rUser.accIdOid = aim.account" +
					" and aim.memberByMbrIdOid.objid = mbr.objid" +
					" and ruInfo.mbrIdOid = issuerMbr.objid" +
					"	and rUser.addDefOid = sad.objid" +
					"	and distDivPay.opStat=:distDivOpStat" +
					" and distDivPay.apFlag=:apFlag" +
					" and (rUser.opType=:opType1 or rUser.opType=:opType2 or rUser.opType=:opType3)" +
					" and rUser.opStat=:opStat" +
					"	and rUser.ruBalance>0";

			if (StringUtils.isNotEmpty(ruRefNo))
				queryString += " and ruInfo.refNo=:ruRefNo";
			if (StringUtils.isNotEmpty(mbrId))
				queryString += " and mbr.mbrId =:mbrId";
			if (StringUtils.isNotEmpty(accNo))
				queryString += " and aim.mbrAccNo =:accNo";
			if (StringUtils.isNotEmpty(subAccNo))
				queryString += " and sacc.subAccCode=:subAccCode";
			else
				queryString += " and (sacc.subAccCode=:subAccCode1 or sacc.subAccCode=:subAccCode2 or rUser.mkkDistFlag=:distTrueFlag)";

			queryString += " order by mbr.mbrId, aim.mbrAccNo, sacc.subAccCode, imic.isin.isin, sad.addDefCode,rUser.ruBalance";


			Query<?> query = session.createQuery(queryString);
			query.setParameter("opStat", RightUsingConstants.GIRIS_ONAY);
			query.setParameter("distDivOpStat", RightUsingConstants.GIRIS);
			query.setParameter("apFlag", RightUsingConstants.AKTIF);
			query.setParameter("opType1", KSPConstants.RU_OPCODE_TEMETTU_BRUT);
			query.setParameter("opType2", KSPConstants.RU_OPCODE_TEMETTU_NET);
			query.setParameter("opType3", KSPConstants.RU_OPCODE_TEMETTU_FARK);

			if (StringUtils.isNotEmpty(ruRefNo))
				query.setParameter("ruRefNo", ruRefNo);
			if (StringUtils.isNotEmpty(mbrId))
				query.setParameter("mbrId", mbrId);
			if (StringUtils.isNotEmpty(accNo))
				query.setParameter("accNo", accNo);
			if (StringUtils.isNotEmpty(subAccNo))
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
				outBag.put("TABLE", i, "RU_REFNO", row[1].toString());
				outBag.put("TABLE", i, "MIC", row[2].toString());
				outBag.put("TABLE", i, "ISIN", row[3].toString());
				outBag.put("TABLE", i, "MBR_ID", row[4].toString());
				outBag.put("TABLE", i, "ACC_NO", row[5].toString());
				outBag.put("TABLE", i, "SUB_ACC_NO", row[6].toString());
				outBag.put("TABLE", i, "ADD_DEF_CODE", row[7].toString());
				outBag.put("TABLE", i, "BALANCE", row[8].toString());
				DistressedDivPayments distDivPay = (DistressedDivPayments) row[9];
				outBag.put("TABLE", i, "DIST_DIV_PAY_OID", distDivPay.getObjid());
				if (RightUsingConstants.HAVALE.equals(distDivPay.getPaymentType()))
					outBag.put("TABLE", i, "PAYMENT_TYPE", "HAVALE");
				else if (RightUsingConstants.EFT.equals(distDivPay.getPaymentType()))
					outBag.put("TABLE", i, "PAYMENT_TYPE", "EFT");
				outBag.put("TABLE", i, "VALOR_DATE", new MKKDateTime(true).toDateString());
				if (RightUsingConstants.EFT.equals(distDivPay.getPaymentType())) {
					outBag.put("TABLE", i, "BANK_CODE", RightUsingUtil.call_GET_BANK("", distDivPay.getBankCodeOid()).getAsString("BANK_CODE"));
					outBag.put("TABLE", i, "BRANCH_CODE", RightUsingUtil.getBranch(distDivPay.getBankBranchOid()).getAsString("BANK_BRANCH_NAME"));
					outBag.put("TABLE", i, "BANK_ACC_NO", distDivPay.getBankAccNo());
					outBag.put("TABLE", i, "NAME_SURNAME_TITLE", distDivPay.getNameSurnameTitle());
				}
				else {
					outBag.put("TABLE", i, "BANK_CODE", "");
					outBag.put("TABLE", i, "BRANCH_CODE", "");
					outBag.put("TABLE", i, "BANK_ACC_NO", "");
					outBag.put("TABLE", i, "NAME_SURNAME_TITLE", "");
				}
				if (null != distDivPay.getExplanation())
					outBag.put("TABLE", i, "EXPLANATION", distDivPay.getExplanation());
				else
					outBag.put("TABLE", i, "EXPLANATION", "");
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
