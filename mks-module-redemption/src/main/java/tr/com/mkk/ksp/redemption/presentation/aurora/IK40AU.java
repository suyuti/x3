package tr.com.mkk.ksp.redemption.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.securities.orm.OSTDesc;

public class IK40AU extends AuroraScreenUI {
	/**
	 * MKK_DIBS_ITFA_IK40_GET_OST_DESC_LIST
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK40_GET_OST_DESC_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DIBS_ITFA_IK40_GET_OST_DESC_LIST)
 public static CSBag getOSTDescList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String isin = inBag.get("ISIN").toString();

			session = HibernateUtil.getSession();

			StringBuilder strBufOST = new StringBuilder();
			strBufOST.append(" select od ");
			strBufOST.append(" from Isin isin, SecClasses sc, SecType st, OSTDesc od, DIBSDesc dd ");
			strBufOST.append(" where isin.detClassCode = st.secTypeCode ");
			strBufOST.append(" and dd.ostDescOid = od.objid ");
			strBufOST.append(" and dd.isinOid = isin.objid ");
			strBufOST.append(" and st.secClassCodeOid = sc.objid ");
			strBufOST.append(" and sc.secClassCode = 'OST' ");
			strBufOST.append(" and isin.isin = :isin ");

			Query<?> queryOST = session.createQuery(strBufOST.toString());
			queryOST.setParameter("isin", isin);
			List<?> listOST = queryOST.list();
			OSTDesc ost = (OSTDesc) listOST.get(0);
			if (ost != null) {
				String startDateStr = MKKDateTimeUtil.formatAsMKKDate(ost.getErkenItfaTalepBas());
				outBag.put("OST_TABLE", 0, "START_DATE", startDateStr);
				String endDateStr = MKKDateTimeUtil.formatAsMKKDate(ost.getErkenItfaTalepSon());
				outBag.put("OST_TABLE", 0, "END_DATE", endDateStr);
				String earlyDateStr = MKKDateTimeUtil.formatAsMKKDate(ost.getErkenItfaOdemeTarihi());
				outBag.put("OST_TABLE", 0, "EARLY_DATE", earlyDateStr);
				outBag.put("OST_TABLE", 0, "EARLY_RATE", ost.getErkenItfaOrani().toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * MKK_DIBS_ITFA_IK40_GET_BALANCE_LIST_TG
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK40_GET_BALANCE_LIST_TG, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DIBS_ITFA_IK40_GET_BALANCE_LIST_TG)
 public static CSBag getBalanceListForTG(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String isin = inBag.get("ISIN").toString();
			String member = inBag.get("MEMBER").toString();
			String account = inBag.get("ACCOUNT").toString();

			if (StringUtils.isEmpty(isin)) {
				ExceptionHandler.throwCSException("ISIN bilgisi dolu olmalıdır");
			}
			if (StringUtils.isEmpty(member)) {
				ExceptionHandler.throwCSException("UYE bilgisi dolu olmalıdır");
			}

			session = HibernateUtil.getSession();

			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append("select aim.memberByMbrIdOid.mbrId, aim.mbrAccNo, im.isin.isin, b.balance, sad.addDefCode, b.objid, b.isinMicOid ");
			sqlStr.append(" from Balance b, AccsInMbr aim, IsinsMic im, SubAccount sa, SecAdditionalDef sad ");
			sqlStr.append(" where b.isinMicOid = im.objid ");
			sqlStr.append(" and b.accountOid = aim.account.objid ");
			sqlStr.append(" and b.mbrIdOid = aim.memberByMbrIdOid.objid ");
			sqlStr.append(" and b.subAccountOid = sa.objid ");
			sqlStr.append(" and b.addDefCodeOid = sad.objid ");
			sqlStr.append(" and b.isLast = 'E' ");
			sqlStr.append(" and b.balance > :zero ");
			sqlStr.append(" and sa.subAccCode = 'SERB' ");
			sqlStr.append(" and im.isin.isin = :isin ");
			sqlStr.append(" and aim.memberByMbrIdOid.mbrId = :member ");
			if (!StringUtils.isEmpty(account)) {
				sqlStr.append(" and aim.mbrAccNo = :account ");
			}

			Query<?> query = session.createQuery(sqlStr.toString());
			query.setParameter("isin", isin);
			query.setParameter("member", member);
			query.setParameter("zero", new BigDecimal(0));
			if (!StringUtils.isEmpty(account)) {
				query.setParameter("account", account);
			}
			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] bagList = (Object[]) list.get(i);
				outBag.put("TABLE", i, "MEMBER", bagList[0].toString());
				outBag.put("TABLE", i, "ACCOUNT", bagList[1].toString());
				outBag.put("TABLE", i, "ISIN", bagList[2].toString());
				outBag.put("TABLE", i, "NOMINAL", bagList[3].toString());
				outBag.put("TABLE", i, "ADD_DEF_CODE", bagList[4].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_DIBS_ITFA_IK40_DEMAND_ENTER
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK40_DEMAND_ENTER)
 public static CSBag demandEnter(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		boolean exist = false;
		int i = 0;
		StringBuilder screenMessage = new StringBuilder();
		boolean errorMessage = false;

		try {
			String mbrID = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			String purpose = RedemptionConstants.PURPOSE_IK40_REDEMPTION_DEMAND_ENTER_TG;

			// Create message
			spin.putAll(createMessage(inBag, KSPConstants.ITFA, purpose));

			if (!inBag.existsBagKey("OST_TABLE"))
				ExceptionHandler.throwCSException("Seçilen ISIN için sistemde tanımlı erken itfa bilgisi bulunmamaktadır.");

			spin.put("PURPOSE", purpose);
			spin.put("SENDER_MEMBER", mbrID);
			spin.put("APPROVE_USER", userCode);
			spin.put("START_DATE", inBag.get("OST_TABLE", 0, "START_DATE").toString());
			spin.put("END_DATE", inBag.get("OST_TABLE", 0, "END_DATE").toString());
			spin.put("EARLY_DATE", inBag.get("OST_TABLE", 0, "EARLY_DATE").toString());
			spin.put("EARLY_RATE", inBag.get("OST_TABLE", 0, "EARLY_RATE").toString());

			SP spOut = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spOut);

			for (i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECTED").toString().equals("1")) {
					exist = true;
					try {
						spin.setServiceName(MksServiceEnum.DIBS_ITFA_IK40_DEMAND_ENTER_TG);
						spin.put("MEMBER", inBag.get("TABLE", i, "MEMBER").toString());
						spin.put("ACCOUNT", inBag.get("TABLE", i, "ACCOUNT").toString());
						spin.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						spin.put("NOMINAL", inBag.get("TABLE", i, "NOMINAL").toString());
						spin.put("AMOUNT", inBag.get("TABLE", i, "AMOUNT").toString());
						spin.put("ADD_DEF_CODE", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());

						ServiceExecuter.executeInNewTx(spin);

						screenMessage.append(String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n");
					}
					catch (Exception e) {
						screenMessage.append(String.valueOf(i + 1) + ". satırda hata :" + e.getLocalizedMessage() + "\n");
						errorMessage = true;
					}
				}
			}

			if (exist)
				screenMessage = new StringBuilder("İşleminiz " + spin.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir." + "\n" + screenMessage.toString());
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

			if (!errorMessage)
				createScreenMessage(outBag, screenMessage.toString());
			else
				ExceptionHandler.throwCSException(screenMessage.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_DIBS_ITFA_IK40_GET_EARLY_RED_REQ_LIST_TGO
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK40_GET_EARLY_RED_REQ_LIST_TGO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DIBS_ITFA_IK40_GET_EARLY_RED_REQ_LIST_TGO)
 public static CSBag getEarlyRedReqListForTGO(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String isin = inBag.get("ISIN").toString();
			String mbrID = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			if (StringUtils.isEmpty(isin))
				ExceptionHandler.throwCSException("ISIN bilgisi dolu olmalıdır");

			session = HibernateUtil.getSession();

			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append(" select aim.memberByMbrIdOid.mbrId, aim.mbrAccNo, im.isin.isin, err.amount, err.objid, err.addDefCodeOid,err.refKey ");
			sqlStr.append(" from EarlyRedemptionRequest as err, IsinsMic as im, AccsInMbr as aim ");
			sqlStr.append(" where err.isinMicOid = im.objid ");
			sqlStr.append(" and err.mbrIdOid = aim.memberByMbrIdOid.objid ");
			sqlStr.append(" and err.accIdOid = aim.account.objid ");
			sqlStr.append(" and err.opType = 'TG' ");
			sqlStr.append(" and err.opStat = 'GR' ");
			sqlStr.append(" and err.apFlag = 'A' ");
			sqlStr.append(" and im.isin.isin = :isin ");
			sqlStr.append(" and aim.memberByMbrIdOid.mbrId = :mbrId ");

			Query<?> query = session.createQuery(sqlStr.toString());

			query.setParameter("isin", isin);
			query.setParameter("mbrId", mbrID);
			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] bagList = (Object[]) list.get(i);
				outBag.put("TABLE", i, "MEMBER", bagList[0].toString());
				outBag.put("TABLE", i, "ACCOUNT", bagList[1].toString());
				outBag.put("TABLE", i, "ISIN", bagList[2].toString());
				outBag.put("TABLE", i, "DEMAND_AMOUNT", bagList[3].toString());
				outBag.put("TABLE", i, "ERR_OBJID", bagList[4].toString());
				String addDefCode = RedemptionUtil.getAddDefCode(bagList[5].toString());
				outBag.put("TABLE", i, "ADD_DEF_CODE", addDefCode);
				outBag.put("TABLE", i, "REF_KEY", bagList[6].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * MKK_DIBS_ITFA_IK40_DEMAND_APPROVE
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK40_DEMAND_APPROVE)
 public static CSBag demandApprove(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		boolean exist = false;
		int i = 0;
		StringBuilder screenMessage = new StringBuilder();
		boolean errorMessage = false;

		try {
			String mbrID = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			String purpose = RedemptionConstants.PURPOSE_IK40_REDEMPTION_DEMAND_APPROVE_TGO;

			// Create Message
			spin.putAll(createMessage(inBag, KSPConstants.ITFA, purpose));

			spin.put("PURPOSE", purpose);
			spin.put("SENDER_MEMBER", mbrID);
			spin.put("APPROVE_USER", userCode);

			SP spOut = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spOut);

			for (i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECTED").toString().equals("1")) {
					exist = true;
					try {
						spin.setServiceName(MksServiceEnum.DIBS_ITFA_IK40_DEMAND_APPROVE_TGO);
						spin.put("MEMBER", inBag.get("TABLE", i, "MEMBER").toString());
						spin.put("ACCOUNT", inBag.get("TABLE", i, "ACCOUNT").toString());
						spin.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						spin.put("DEMAND_AMOUNT", inBag.get("TABLE", i, "DEMAND_AMOUNT").toString());
						spin.put("EXPLANATION", inBag.get("TABLE", i, "EXPLANATION").toString());
						spin.put("ERR_OBJID", inBag.get("TABLE", i, "ERR_OBJID").toString());
						spin.put("ADD_DEF_CODE", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
						spin.put("REF_KEY", inBag.get("TABLE", i, "REF_KEY").toString());

						ServiceExecuter.executeInNewTx(spin);
						screenMessage.append(String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n");
					}
					catch (Exception e) {
						screenMessage.append(String.valueOf(i + 1) + ". satırda hata :" + e.getLocalizedMessage() + "\n");
						errorMessage = true;
					}
				}
			}

			if (exist)
				screenMessage = new StringBuilder("İşleminiz " + spin.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir." + "\n" + screenMessage.toString());
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

			if (!errorMessage)
				createScreenMessage(outBag, screenMessage.toString());
			else
				ExceptionHandler.throwCSException(screenMessage.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_DIBS_ITFA_IK40_DEMAND_CANCEL
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK40_DEMAND_CANCEL)
 public static CSBag demandCancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		boolean exist = false;
		int i = 0;
		StringBuilder screenMessage = new StringBuilder();
		boolean errorMessage = false;

		try {
			String mbrID = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			String purpose = RedemptionConstants.PURPOSE_IK40_REDEMPTION_DEMAND_CANCEL_TGO;

			// Create Message
			spin.putAll(createMessage(inBag, KSPConstants.ITFA, purpose));

			spin.put("PURPOSE", purpose);
			spin.put("SENDER_MEMBER", mbrID);
			spin.put("APPROVE_USER", userCode);

			SP spOut = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spOut);

			for (i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECTED").toString().equals("1")) {
					exist = true;
					try {
						spin.setServiceName(MksServiceEnum.DIBS_ITFA_IK40_DEMAND_CANCEL_TGO);
						spin.put("MEMBER", inBag.get("TABLE", i, "MEMBER").toString());
						spin.put("ACCOUNT", inBag.get("TABLE", i, "ACCOUNT").toString());
						spin.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						spin.put("DEMAND_AMOUNT", inBag.get("TABLE", i, "DEMAND_AMOUNT").toString());
						spin.put("ERR_OBJID", inBag.get("TABLE", i, "ERR_OBJID").toString());
						spin.put("ADD_DEF_CODE", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
						spin.put("REF_KEY", inBag.get("TABLE", i, "REF_KEY").toString());

						ServiceExecuter.executeInNewTx(spin);
						screenMessage.append(String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n");
					}
					catch (Exception e) {
						screenMessage.append(String.valueOf(i + 1) + ". satırda hata :" + e.getLocalizedMessage() + "\n");
						errorMessage = true;
					}
				}
			}

			if (exist)
				screenMessage = new StringBuilder("İşleminiz " + spin.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir." + "\n" + screenMessage.toString());
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

			if (!errorMessage)
				createScreenMessage(outBag, screenMessage.toString());
			else
				ExceptionHandler.throwCSException(screenMessage.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
