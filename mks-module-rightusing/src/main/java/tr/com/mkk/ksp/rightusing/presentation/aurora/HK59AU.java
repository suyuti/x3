package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.DivDistinctionReqInvs;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.securities.orm.Mic;

public class HK59AU extends AuroraScreenUI implements ErrorConstants, KSPConstants {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK59_GET_REQUEST_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK59_GET_REQUEST_ENTRY_LIST)
 public static CSBag getDivDistRequestEntryList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		int index = 0;
		try {
			String refNo, isin, mbrId, accNo, opStat, callerPage = "";

			refNo = inBag.get("REF_NO").toString();
			accNo = inBag.get("ACCOUNT_NO").toString();
			mbrId = inBag.get("MBR_ID").toString();
			isin = inBag.get("ISIN").toString();
			opStat = inBag.get("OP_STAT").toString();
			callerPage = inBag.get("CALLER_PAGE").toString();

			if (callerPage.equals("HK60") && "".equals(opStat))
				ExceptionHandler.throwCSException("Durum kodu bilgisi dolu olmalıdır!");
			if (callerPage.equals("HK59") && ("".equals(refNo) || "".equals(mbrId) || "".equals(opStat)))
				ExceptionHandler.throwCSException("Durum kodu, HK Referans Numarası ve Üye Kodu bilgileri dolu olmalıdır!");
			RightUsingInfo ruInfo = null;
			if (!"".equals(refNo)) {
				ruInfo = RightUsingUtil.getRUInfoByRefNo(refNo);
				if (null == ruInfo) {
					throw new KSPException(ErrorConstants.HK19_errorCode, "Hak Kullandirim Refno tanimli olmali.");
				}
			}

			String sql = " select rUserNet.objid, mbr.mbrId, aim.mbrAccNo, sacc.subAccCode, mic.mic, isn.isin, "
					+ " sad.addDefCode, rUserDist.ruBalance, rUserNet.balSubjectToRu, rUserNet.ruBalance, divDist.objid "
					+ " from RightUsers rUserDist, RightUsers rUserNet,DivDistinctionReqInvs divDist, AccsInMbr aim, Member mbr, Isin isn, IsinsMic mic, SubAccount sacc, SecAdditionalDef sad "
					+ " where"
					+ " rUserDist.objid = divDist.distSecRightUsersOid "
					+ " and rUserNet.objid = divDist.netSecRightUsersOid "
					+ " and rUserNet.subAccIdOid = sacc.objid"
					+ " and mic.isin = isn.objid "
					+ " and rUserNet.isinMicOid = mic.objid "
					+ " and rUserNet.mbrIdOid = mbr.objid "
					+ " and rUserNet.accIdOid = aim.account "
					+ " and rUserNet.addDefOid = sad.objid "
					+ " and aim.memberByMbrIdOid.objid = mbr.objid "
					+ " and divDist.apFlag='A' "
					+ " and sacc.subAccCode !=:subAccRhna ";
			if (!"".equals(mbrId))
				sql += " and mbr.mbrId =:mbrId ";
			if (!"".equals(accNo))
				sql += " and aim.mbrAccNo =:accNo ";
			if (!"".equals(isin))
				sql += " and isn.isin =:isin ";
			if (!"".equals(opStat))
				sql += " and rUserDist.opStat =:opStat ";
			if (!"".equals(refNo))
				sql += " and rUserNet.ruRefOid =:ruInfoObjid ";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sql);

			query.setParameter("subAccRhna", KSPConstants.REHIN_ALINAN_KIYMETLER);
			if (!"".equals(mbrId))
				query.setParameter("mbrId", mbrId);
			if (!"".equals(refNo))
				query.setParameter("ruInfoObjid", ruInfo.getObjid());
			if (!"".equals(accNo))
				query.setParameter("accNo", accNo);
			if (!"".equals(isin))
				query.setParameter("isin", isin);
			if (!"".equals(opStat))
				query.setParameter("opStat", opStat);

			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				outBag.put("TABLE", i, "RUSER_OBJID", row[0].toString());
				outBag.put("TABLE", i, "MBR_ID", row[1].toString());
				outBag.put("TABLE", i, "ACCOUNT", row[2].toString());
				outBag.put("TABLE", i, "SUB_ACC_CODE", row[3].toString());
				outBag.put("TABLE", i, "MIC", ((Mic) row[4]).getMic());
				outBag.put("TABLE", i, "ISIN", row[5].toString());
				outBag.put("TABLE", i, "ADD_DEF_CODE", row[6].toString());
				outBag.put("TABLE", i, "DIV_DIST_AMOUNT", row[7].toString());
				outBag.put("TABLE", i, "BALANCE", row[8].toString());
				outBag.put("TABLE", i, "DIVIDEND", row[9].toString());
				outBag.put("TABLE", i, "DIV_DIST_REQ_OBJID", row[10].toString());
				index++;
			}

			sql = " select rUserNet.objid, mbr.mbrId, aim.mbrAccNo, sacc.subAccCode, mic.mic, isn.isin, "
					+ " sad.addDefCode, rUserDist.ruBalance, rUserNet.balSubjectToRu, rUserNet.ruBalance, divDist.objid "
					+ " from RightUsers rUserDist, RightUsers rUserNet,DivDistinctionReqInvs divDist, AccsInMbr aim, AccsInMbr aim2, Member mbr, Member mbr2, Isin isn, IsinsMic mic, SubAccount sacc, SecAdditionalDef sad, PlList pl "
					+ " where"
					+ " rUserDist.objid = divDist.distSecRightUsersOid "
					+ " and rUserNet.objid = divDist.netSecRightUsersOid "
					+ " and rUserNet.subAccIdOid = sacc.objid"
					+ " and mic.isin = isn.objid "
					+ " and rUserNet.isinMicOid = mic.objid "
					+ " and rUserNet.mbrIdOid = mbr.objid "
					+ " and rUserNet.accIdOid = aim.account "
					+ " and rUserNet.addDefOid = sad.objid "
					+ " and aim.memberByMbrIdOid.objid = mbr.objid "
					+ " and pl.memberBySdrMbrIdOid = mbr2.objid "
					+ " and pl.accountBySdrAccIdOid = aim2.account.objid "
					+ " and pl.memberBySdrMbrIdOid = aim2.memberByMbrIdOid.objid "
					+ " and rUserDist.plListOid = pl.objid "
					+ " and divDist.apFlag='A' "
					+ " and sacc.subAccCode =:subAccCode ";
			if (!"".equals(mbrId))
				sql += " and mbr2.mbrId =:mbrId ";
			if (!"".equals(accNo))
				sql += " and aim2.mbrAccNo =:accNo ";
			if (!"".equals(isin))
				sql += " and isn.isin =:isin ";
			if (!"".equals(opStat))
				sql += " and rUserDist.opStat =:opStat ";
			if (!"".equals(refNo))
				sql += " and rUserNet.ruRefOid =:ruInfoObjid ";

			Query<?> query2 = session.createQuery(sql);

			query2.setParameter("subAccCode", REHIN_ALINAN_KIYMETLER);

			if (!"".equals(mbrId))
				query2.setParameter("mbrId", mbrId);
			if (!"".equals(refNo))
				query2.setParameter("ruInfoObjid", ruInfo.getObjid());
			if (!"".equals(accNo))
				query2.setParameter("accNo", accNo);
			if (!"".equals(isin))
				query2.setParameter("isin", isin);
			if (!"".equals(opStat))
				query2.setParameter("opStat", opStat);

			List list2 = query2.list();

			for (int j = 0; j < list2.size(); j++) {
				Object[] row = (Object[]) list2.get(j);
				outBag.put("TABLE", index + j, "RUSER_OBJID", row[0].toString());
				outBag.put("TABLE", index + j, "MBR_ID", row[1].toString());
				outBag.put("TABLE", index + j, "ACCOUNT", row[2].toString());
				outBag.put("TABLE", index + j, "SUB_ACC_CODE", row[3].toString());
				outBag.put("TABLE", index + j, "MIC", ((Mic) row[4]).getMic());
				outBag.put("TABLE", index + j, "ISIN", row[5].toString());
				outBag.put("TABLE", index + j, "ADD_DEF_CODE", row[6].toString());
				outBag.put("TABLE", index + j, "DIV_DIST_AMOUNT", row[7].toString());
				outBag.put("TABLE", index + j, "BALANCE", row[8].toString());
				outBag.put("TABLE", index + j, "DIVIDEND", row[9].toString());
				outBag.put("TABLE", index + j, "DIV_DIST_REQ_OBJID", row[10].toString());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK59_GET_DIV_DIST_REQ_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK59_GET_DIV_DIST_REQ_DETAIL)
 public static CSBag getDivDistinctionRequestDetail(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String refNo = inBag.get("REF_NO").toString();
			String divDistReqObjid = inBag.get("DIV_DIST_REQ_OBJID").toString();
			if ("".equals(divDistReqObjid))
				ExceptionHandler.throwCSException("Lütfen geçerli tek bir kaydı işaretleyiniz! ");

			String sql = " select rUserNet.objid, mbr.mbrId, aim.mbrAccNo, sacc.subAccCode, mic.mic, isn.isin, "
					+ "sad.addDefCode, rUserDist.ruBalance, rUserNet.balSubjectToRu, rUserNet.ruBalance, divDist, rUserNet.ruRefOid "
					+ " from RightUsers rUserDist, RightUsers rUserNet, DivDistinctionReqInvs divDist, AccsInMbr aim, Member mbr, Isin isn, IsinsMic mic, SubAccount sacc, SecAdditionalDef sad "
					+ " where"
					+ " rUserDist.objid = divDist.distSecRightUsersOid "
					+ " and rUserNet.objid = divDist.netSecRightUsersOid "
					+ " and rUserNet.subAccIdOid = sacc.objid"
					+ " and mic.isin = isn.objid "
					+ " and rUserNet.isinMicOid = mic.objid "
					+ " and rUserNet.mbrIdOid = mbr.objid "
					+ " and rUserNet.accIdOid = aim.account "
					+ " and rUserNet.addDefOid = sad.objid "
					+ " and aim.memberByMbrIdOid.objid = mbr.objid "
					+ " and divDist.objid =:divDistObjid ";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sql);

			query.setParameter("divDistObjid", divDistReqObjid);

			List list = query.list();
			Object[] row = (Object[]) list.get(0);
			outBag.put("TABLE", 0, "RUSER_OBJID", row[0].toString());
			outBag.put("TABLE", 0, "MBR_ID", row[1].toString());
			outBag.put("TABLE", 0, "ACCOUNT", row[2].toString());
			outBag.put("TABLE", 0, "SUB_ACC_CODE", row[3].toString());
			outBag.put("TABLE", 0, "MIC", ((Mic) row[4]).getMic());
			outBag.put("TABLE", 0, "ISIN", row[5].toString());
			outBag.put("TABLE", 0, "ADD_DEF_CODE", row[6].toString());
			outBag.put("TABLE", 0, "DIV_DIST_AMOUNT", row[7].toString());
			outBag.put("TABLE", 0, "BALANCE", row[8].toString());
			outBag.put("TABLE", 0, "DIVIDEND", row[9].toString());
			DivDistinctionReqInvs divDistReq = (DivDistinctionReqInvs) row[10];

			outBag.put("TABLE", 0, "DIV_DIST_REQ_OBJID", divDistReq.getObjid());

			outBag.put("REASON_EXPLANATION", divDistReq.getReasonExplanation());
			outBag.put("MBR_ID", row[1].toString());
			outBag.put("ACCOUNT", row[2].toString());
			outBag.put("ISIN", row[5].toString());
			if ("".equals(refNo)) {
				SP ruSP = new SP();
				ruSP.put("RU_OID", row[11].toString());
				ruSP = RightUsingUtil.getRUInfo(ruSP);
				outBag.put("REF_NO", ruSP.getAsString("RU_REFNO"));
			}
			else
				outBag.put("REF_NO", refNo);
			outBag.put("REQUEST_REASON", divDistReq.getRequestReason());
			if (null != divDistReq.getStopageRatio())
				outBag.put("STOPAGE_RATIO", divDistReq.getStopageRatio().toString());
			else
				outBag.put("STOPAGE_RATIO", "");
			if (null != divDistReq.getTaxNo())
				outBag.put("TAX_NO", divDistReq.getTaxNo().toString());
			else
				outBag.put("TAX_NO", "");
			if (null != divDistReq.getTaxDept())
				outBag.put("TAX_DEPT", divDistReq.getTaxDept().toString());
			else
				outBag.put("TAX_DEPT", "");
			if (null != divDistReq.getPermAgentTitle())
				outBag.put("PERM_AGENT_TITLE", divDistReq.getPermAgentTitle());
			else
				outBag.put("PERM_AGENT_TITLE", "");
			if (null != divDistReq.getAddress())
				outBag.put("ADDRESS", divDistReq.getAddress());
			else
				outBag.put("ADDRESS", "");
			if (null != divDistReq.getTitle())
				outBag.put("TITLE", divDistReq.getTitle());
			else
				outBag.put("TITLE", "");

			if (null != divDistReq.getReasonExplanation())
				outBag.put("REASON_EXPLANATION", divDistReq.getReasonExplanation());
			else
				outBag.put("REASON_EXPLANATION", "");

			outBag.put("REG_NO", divDistReq.getRegistryNo());

			if (null != divDistReq.getCountryCodeOid()) {
				SP countrySP = new SP();
				countrySP.setServiceName(MksServiceEnum.ACCOUNT_GET_COUNTRY_BY_OID);
				countrySP.put("COUNTRY_OID", divDistReq.getCountryCodeOid());
				countrySP = ServiceExecuter.execute(countrySP);
				outBag.put("COUNTRY", countrySP.getAsString("COUNTRY_CODE"));
			}
			else
				outBag.put("COUNTRY", "");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK59_UPDATE)
 public static CSBag updateDivDistinctionRequest(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			StringBuilder errMsg = new StringBuilder();
			SP spin = new SP();
			boolean islemVarmi = false;

			// Mesajı gönderen üye tarafından verilen referans bilgisi
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_UPDATE);

			spin.putAll(spOut);

			String address = inBag.get("ADDRESS").toString();
			String taxDept = inBag.get("TAX_DEPT").toString();
			String taxNo = inBag.get("TAX_NO").toString();
			String country = inBag.get("COUNTRY").toString();
			String permAgentTitle = inBag.get("PERM_AGENT_TITLE").toString();
			String stopageRatio = inBag.get("STOPAGE_RATIO").toString();

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "SELECT").toInteger() == 1) {
					if (inBag.get("TABLE", i, "ACCOUNT") == null || inBag.get("TABLE", i, "ACCOUNT").toString().equals("")) {
						ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
					}
					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.HK59_DIV_DISTINCTION_REQUEST_UPDATE);
					spin.put("DIV_DIST_AMOUNT", inBag.get("TABLE", i, "DIV_DIST_AMOUNT").toString());
					spin.put("DIV_DIST_REQ_OBJID", inBag.get("TABLE", i, "DIV_DIST_REQ_OBJID").toString());
					spin.put("BALANCE", inBag.get("TABLE", i, "BALANCE").toString());

					spin.put("ADDRESS", address);
					spin.put("TAX_DEPT", taxDept);
					spin.put("TAX_NO", taxNo);
					spin.put("COUNTRY", country);
					spin.put("PERM_AGENT_TITLE", permAgentTitle);
					spin.put("STOPAGE_RATIO", stopageRatio);
					spin.put("ORDER_INDEX", 0);
					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append(e.getMessage() + "\n");
					}
				}
			}
			if (!islemVarmi) {
				ExceptionHandler.throwCSException("En az bir mesaj kaydı işaretleyiniz.");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}
			if (islemVarmi) {
				createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK59_APRROVE)
 public static CSBag approveDivDistinctionRequest(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			StringBuilder errMsg = new StringBuilder();
			SP spin = new SP();

			// Mesajı gönderen üye tarafından verilen referans bilgisi
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_APPROVE);

			spin.putAll(spOut);

			boolean islemVarmi = false;

			/*
			 * String requestReason = inBag.get("REQUEST_REASON").toString(); String address = inBag.get("ADDRESS").toString(); String taxDept = inBag.get("TAX_DEPT").toString(); String regNo =
			 * inBag.get("REG_NO").toString(); String taxNo = inBag.get("TAX_NO").toString(); String country = inBag.get("COUNTRY").toString(); String permAgentTitle=
			 * inBag.get("PERM_AGENT_TITLE").toString(); String stopageRatio = inBag.get("STOPAGE_RATIO").toString(); String title = inBag.get("TITLE").toString();
			 */
			String refNo = inBag.get("REF_NO").toString();

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "SELECT").toInteger() == 1) {
					if (inBag.get("TABLE", i, "ACCOUNT") == null || inBag.get("TABLE", i, "ACCOUNT").toString().equals("")) {
						ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
					}

					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.HK59_DIV_DISTINCTION_REQUEST_APPROVE);
					spin.put("SUB_ACCOUNT", inBag.get("TABLE", i, "SUB_ACC_CODE").toString());
					spin.put("ACCOUNT", inBag.get("TABLE", i, "ACCOUNT").toString());
					spin.put("MBR_ID", inBag.get("TABLE", i, "MBR_ID").toString());
					spin.put("DIV_DIST_AMOUNT", inBag.get("TABLE", i, "DIV_DIST_AMOUNT").toString());
					spin.put("BALANCE", inBag.get("TABLE", i, "BALANCE").toString());
					spin.put("RIGHT_USERS_OBJID", inBag.get("TABLE", i, "RUSER_OBJID").toString());
					spin.put("DIV_DIST_REQ_OBJID", inBag.get("TABLE", i, "DIV_DIST_REQ_OBJID").toString());

					/*
					 * spin.put("REQUEST_REASON", requestReason); spin.put("ADDRESS", address); spin.put("TAX_DEPT", taxDept); spin.put("REG_NO", regNo); spin.put("TAX_NO", taxNo); spin.put("COUNTRY",
					 * country); spin.put("PERM_AGENT_TITLE", permAgentTitle); spin.put("STOPAGE_RATIO", stopageRatio); spin.put("TITLE", title);
					 */
					spin.put("REF_NO", refNo);
					spin.put("ORDER_INDEX", 0);
					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append(e.getMessage() + "\n");
					}
				}
			}
			if (!islemVarmi) {
				ExceptionHandler.throwCSException("En az bir mesaj kaydı işaretleyiniz.");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}
			if (islemVarmi) {
				createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK59_CANCEL)
 public static CSBag cancelDivDistinctionRequest(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			StringBuilder errMsg = new StringBuilder();
			SP spin = new SP();

			// Mesajı gönderen üye tarafından verilen referans bilgisi
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_CANCEL);

			spin.putAll(spOut);

			boolean islemVarmi = false;

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "SELECT").toInteger() == 1) {
					if (inBag.get("TABLE", i, "ACCOUNT") == null || inBag.get("TABLE", i, "ACCOUNT").toString().equals("")) {
						ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
					}

					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.HK59_DIV_DISTINCTION_REQUEST_CANCEL);
					spin.put("DIV_DIST_REQ_OBJID", inBag.get("TABLE", i, "DIV_DIST_REQ_OBJID").toString());
					spin.put("ORDER_INDEX", 0);
					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append(e.getMessage() + "\n");
					}
				}
			}
			if (!islemVarmi) {
				ExceptionHandler.throwCSException("En az bir mesaj kaydı işaretleyiniz.");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}
			if (islemVarmi) {
				createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}
}