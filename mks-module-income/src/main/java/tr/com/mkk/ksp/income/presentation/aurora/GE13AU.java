package tr.com.mkk.ksp.income.presentation.aurora;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.GE13;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeExemptAccClassEntry;
import tr.com.mkk.ksp.income.orm.IncomeExemptAccEntry;
import tr.com.mkk.ksp.income.orm.IncomeExemptIsinMicEntry;
import tr.com.mkk.ksp.income.orm.IncomeExemptMemberEntry;

public class GE13AU extends AuroraScreenUI {

	/**
	 * MKK_INCOME_GE13_LIST_ENTRIES
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_GE13_LIST_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_GE13_LIST_ENTRIES)
 public static CSBag listEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String exemptType = inBag.get("EXEMPT_TYPE").toString();
			String opType = inBag.get("OP_TYPE").toString();
			String tableName = "";
			if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_MEMBER))
				tableName = "IncomeExemptMemberEntry";
			else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_ACC))
				tableName = "IncomeExemptAccEntry";
			else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_ACC_CLASS))
				tableName = "IncomeExemptAccClassEntry";
			else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_REGISTRY))
				tableName = "IncomeExemptInvEntry";
			else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_SECURITY))
				tableName = "IncomeExemptIsinMicEntry";

			Query<?> query = session.createQuery("select entry from " + tableName + " entry " +
					"where entry.approveMsgIdOid is null and entry.opStat=:opStat");
			query.setParameter("opStat", opType);

			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_MEMBER)) {
					IncomeExemptMemberEntry ieme = (IncomeExemptMemberEntry) list.get(i);
					outBag.put("TABLE", i, "INCOME_TYPE_DEF", ieme.getIncomeDef().getIncomeCode() + "-" + ieme.getIncomeDef().getIncomeDesc());

					String iemMbrIdOid = "";
					SP iemMbrIdOidSP = IncomeUtil.call_ACCOUNT_GET_MEMBER("", ieme.getMbrIdOid());
					if (iemMbrIdOidSP.existsKey("MBR_ID"))
						iemMbrIdOid = iemMbrIdOidSP.getAsString("MBR_ID");

					String iemeTitle = "";
					SP iemeTitleSP = IncomeUtil.call_ACCOUNT_GET_MEMBER("", ieme.getMbrIdOid());
					if (iemeTitleSP.existsKey("MBR_TITLE"))
						iemeTitle = iemeTitleSP.getAsString("MBR_TITLE");

					outBag.put("TABLE", i, "MBR_ID", iemMbrIdOid + "-" + iemeTitle);
					outBag.put("TABLE", i, "OID", ieme.getObjid());
					outBag.put("TABLE", i, "START_DATE",
							null != ieme.getEntryDate() ? MKKDateTimeUtil.formatAsMKKDate(ieme.getEntryDate()) : "");
					outBag.put("TABLE", i, "END_DATE",
							null != ieme.getCancelDate() ? MKKDateTimeUtil.formatAsMKKDate(ieme.getCancelDate()) : "");
				}
				else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_ACC)) {
					IncomeExemptAccEntry iea = (IncomeExemptAccEntry) list.get(i);
					outBag.put("TABLE", i, "INCOME_TYPE_DEF", iea.getIncomeDef().getIncomeCode() + "-" + iea.getIncomeDef().getIncomeDesc());

					String ieambrTitle = "";
					SP ieambrTitleSP = IncomeUtil.call_ACCOUNT_GET_MEMBER(iea.getCsdAccIdOid(), "");
					if (ieambrTitleSP.existsKey("MBR_TITLE"))
						ieambrTitle = ieambrTitleSP.getAsString("MBR_TITLE");

					outBag.put("TABLE", i, "MBR_ID", IncomeUtil.getMbrId(iea.getCsdAccIdOid()) + "-" + ieambrTitle);

					outBag.put("TABLE", i, "ACC_NO", IncomeUtil.getMbrAccNo(iea.getCsdAccIdOid()));
					outBag.put("TABLE", i, "OID", iea.getObjid());
				}
				else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_ACC_CLASS)) {
					IncomeExemptAccClassEntry ieace = (IncomeExemptAccClassEntry) list.get(i);
					outBag.put("TABLE", i, "INCOME_TYPE_DEF", ieace.getIncomeDef().getIncomeCode() + "-" + ieace.getIncomeDef().getIncomeDesc());
					outBag.put("TABLE", i, "ACC_CLASS",
							IncomeUtil.getAccClassCode(ieace.getAccClassOid()) + "-" + IncomeUtil.getAccClassExp(ieace.getAccClassOid()));
					outBag.put("TABLE", i, "OID", ieace.getObjid());
				}
				else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_SECURITY)) {
					IncomeExemptIsinMicEntry ieim = (IncomeExemptIsinMicEntry) list.get(i);
					outBag.put("TABLE", i, "INCOME_TYPE_DEF", ieim.getIncomeDef().getIncomeCode() + "-" + ieim.getIncomeDef().getIncomeDesc());
					outBag.put("TABLE", i, "MIC_ISIN",
							IncomeUtil.getMicFromIsinMicOid(ieim.getIsinMicOid()) + "-" + IncomeUtil.getIsinFromIsinMicOid(ieim.getIsinMicOid()));
					outBag.put("TABLE", i, "OID", ieim.getObjid());
					outBag.put("TABLE", i, "ADD_DEF_CODE", ieim.getOpenCloseFlag());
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

	/**
	 * MKK_INCOME_GE13_PROCESS_APPROVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_GE13_PROCESS_APPROVE)
 public static CSBag processApprove(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		try {
			spIn.impose(inBag.expose());
			String exemptType = inBag.get("EXEMPT_TYPE").toString();
			String purpose = "";
			if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_MEMBER))
				purpose = IncomeConstants.PURPOSE_APPROVE_INCEXP_MBRS;
			else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_ACC))
				purpose = IncomeConstants.PURPOSE_APPROVE_INCEXP_ACC;
			else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_ACC_CLASS))
				purpose = IncomeConstants.PURPOSE_APPROVE_INCEXP_ACCCLASS;
			else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_REGISTRY))
				purpose = IncomeConstants.PURPOSE_APPROVE_INCEXP_ACC_AND_INV;
			else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_SECURITY))
				purpose = IncomeConstants.PURPOSE_APPROVE_INCEXP_ISINMICS;
			SP spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, purpose);
			spIn.putAll(spOut);
			if (!purpose.equals(IncomeConstants.PURPOSE_APPROVE_INCEXP_ACC_AND_INV)) {
				boolean anyRecordSelected = false;
				for (int i = 0; i < spIn.getSize("TABLE"); i++) {
					if (spIn.getAsString("TABLE", i, "CHECK").equals("1") && StringUtils.isNotBlank(spIn.getAsString("TABLE", i, "OID"))) {
						anyRecordSelected = true;
						spIn.put("OID", spIn.getAsString("TABLE", i, "OID"));
						if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_MEMBER))
							GE13.processExemptMemberApprove(spIn);
						else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_ACC))
							GE13.processExemptAccountApprove(spIn);
						else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_ACC_CLASS))
							GE13.processExemptAccClassApprove(spIn);
						else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_SECURITY))
							GE13.processExemptIsinMicApprove(spIn);
					}
				}
				if (!anyRecordSelected)
					ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
			}
			else {
				if (spIn.getSize("TABLE_SICIL") != 0) {
					for (int i = 0; i < spIn.getSize("TABLE_SICIL"); i++) {
						if (StringUtils.isNotBlank(spIn.getAsString("TABLE_SICIL", i, "OID"))) {
							spIn.put("OID", spIn.getAsString("TABLE_SICIL", i, "OID"));
							GE13.processExemptRegistryApprove(spIn);
						}
					}
				}
				else {
					for (int i = 0; i < spIn.getSize("TABLE_HESAP"); i++) {
						if (StringUtils.isNotBlank(spIn.getAsString("TABLE_HESAP", i, "OID"))) {
							spIn.put("OID", spIn.getAsString("TABLE_HESAP", i, "OID"));
							GE13.processExemptAccountApprove(spIn);
						}
					}
				}
			}

			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * MKK_INCOME_GE13_PROCESS_CANCEL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_GE13_PROCESS_CANCEL)
 public static CSBag processCancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		try {
			spIn.impose(inBag.expose());
			String exemptType = inBag.get("EXEMPT_TYPE").toString();
			String purpose = "";
			if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_MEMBER))
				purpose = IncomeConstants.PURPOSE_CANCEL_INCEXP_MBRS;
			else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_ACC))
				purpose = IncomeConstants.PURPOSE_CANCEL_INCEXP_ACC;
			else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_ACC_CLASS))
				purpose = IncomeConstants.PURPOSE_CANCEL_INCEXP_ACCCLASS;
			else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_REGISTRY))
				purpose = IncomeConstants.PURPOSE_CANCEL_INCEXP_ACC_AND_INV;
			else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_SECURITY))
				purpose = IncomeConstants.PURPOSE_CANCEL_INCEXP_ISINMICS;
			SP spOut = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, purpose);
			spIn.putAll(spOut);
			if (!purpose.equals(IncomeConstants.PURPOSE_CANCEL_INCEXP_ACC_AND_INV)) {
				boolean anyRecordSelected = false;
				for (int i = 0; i < spIn.getSize("TABLE"); i++) {
					if (spIn.getAsString("TABLE", i, "CHECK").equals("1") && StringUtils.isNotBlank(spIn.getAsString("TABLE", i, "OID"))) {
						anyRecordSelected = true;
						spIn.put("OID", spIn.getAsString("TABLE", i, "OID"));
						if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_MEMBER))
							GE13.processExemptMemberCancel(spIn);
						else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_ACC))
							GE13.processExemptAccountCancel(spIn);
						else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_ACC_CLASS))
							GE13.processExemptAccClassCancel(spIn);
						else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_REGISTRY))
							GE13.processExemptRegistryCancel(spIn);
						else if (exemptType.equals(IncomeConstants.EXEMPT_TYPE_SECURITY))
							GE13.processExemptIsinMicCancel(spIn);
					}
				}
				if (!anyRecordSelected)
					ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
			}
			else {
				for (int i = 0; i < spIn.getSize("TABLE_SICIL"); i++) {
					if (StringUtils.isNotBlank(spIn.getAsString("TABLE_SICIL", i, "OID"))) {
						spIn.put("OID", spIn.getAsString("TABLE_SICIL", i, "OID"));
						GE13.processExemptRegistryCancel(spIn);
					}
				}
			}

			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * MKK_INCOME_GE13_LIST_SICIL_ENTRIES
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_GE13_LIST_SICIL_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_GE13_LIST_SICIL_ENTRIES)
 public static CSBag listSicilHesap(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sicilNo = inBag.get("SICIL_NO").toString();
			String gelirKodu = inBag.get("GELIR_KODU").toString();
			String opType = inBag.get("OP_TYPE").toString();

			// GELİRDEN BAĞIŞIK HESAPLAR
			StringBuilder strBuf = new StringBuilder();
			strBuf.append(" select entry.incomeDef.incomeDesc, aim.memberByMbrIdOid.mbrId, aim.mbrAccNo, entry.objid " +
					" from AccsInMbr aim, AccountIdentity aid, IncomeExemptAccEntry entry " +
					" where aid.account.objid = aim.account.objid " +
					" and aid.member = aim.memberByMbrIdOid " +
					" and entry.csdAccIdOid = aim.account.objid " +
					" and aid.investor.registryNo = :sicilNo and entry.opStat=:opStat ");
			if (!StringUtils.equals(gelirKodu, "0"))
				strBuf.append("and entry.incomeDef.objid = :gelirKodu ");

			Query<?> query = session.createQuery(strBuf.toString());
			query.setParameter("sicilNo", Integer.parseInt(sicilNo));
			if (!StringUtils.equals(gelirKodu, "0"))
				query.setParameter("gelirKodu", gelirKodu);
			query.setParameter("opStat", opType);

			List resultList = query.list();
			for (int i = 0; i < resultList.size(); i++) {
				Object[] bagList = (Object[]) resultList.get(i);
				outBag.put("GELIR_UYE_HESAP_TABLE", i, "GELIR_KODU", bagList[0].toString());
				outBag.put("GELIR_UYE_HESAP_TABLE", i, "UYE_KODU", bagList[1].toString());
				outBag.put("GELIR_UYE_HESAP_TABLE", i, "HESAP_NO", bagList[2].toString());
				outBag.put("GELIR_UYE_HESAP_TABLE", i, "OID", bagList[3].toString());
			}

			// GELİRDEN BAĞIŞIK SİCİLLER
			StringBuilder strBufSicil = new StringBuilder();
			strBufSicil.append(" select entry.incomeDef.incomeDesc, inv.registryNo, " +
					" entry.entryDate, entry.cancelDate, entry.objid " +
					" from IncomeExemptInvEntry entry, Investor inv " +
					" where inv.objid = entry.registryNoOid " +
					" and inv.registryNo = :sicilNo 	and entry.opStat=:opStat");
			if (!StringUtils.equals(gelirKodu, "0"))
				strBufSicil.append(" and entry.incomeDef.objid = :gelirKodu ");

			Query<?> querySicil = session.createQuery(strBufSicil.toString());
			querySicil.setParameter("sicilNo", Integer.parseInt(sicilNo));
			if (!StringUtils.equals(gelirKodu, "0"))
				querySicil.setParameter("gelirKodu", gelirKodu);
			querySicil.setParameter("opStat", opType);

			List resultListSicil = querySicil.list();
			for (int i = 0; i < resultListSicil.size(); i++) {
				Object[] bagList = (Object[]) resultListSicil.get(i);
				outBag.put("GELIR_SICIL_TABLE", i, "GELIR_KODU", bagList[0].toString());
				outBag.put("GELIR_SICIL_TABLE", i, "SICIL_NO", bagList[1].toString());
				outBag.put("GELIR_SICIL_TABLE", i, "START_DATE", null != bagList[2] ? MKKDateTimeUtil.formatAsMKKDate((Date) bagList[2]) : "");
				outBag.put("GELIR_SICIL_TABLE", i, "END_DATE", null != bagList[3] ? MKKDateTimeUtil.formatAsMKKDate((Date) bagList[3]) : "");
				outBag.put("GELIR_SICIL_TABLE", i, "OID", bagList[4].toString());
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