package tr.com.mkk.ksp.fop;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;

/**
 * @author scelik
 */
@Component(name = MksComponent.Fop)
public class KTE30 {
	
	private static final String PARAM_BIC_CODES = "BIC_CODES";
	private static final String GENERAL_PARAM_KTE30_BIC_CODE_LIST_1 = "KTE30_BIC_CODE_LIST_1"; 
	private static final String GENERAL_PARAM_KTE30_BIC_CODE_LIST_2 = "KTE30_BIC_CODE_LIST_2";
	private static final String GENERAL_PARAM_KTE30_MT535_BALANCE_NOTIF_MAX_COUNT = "KTE30_MT535_BALANCE_NOTIF_MAX_COUNT";

	@MksService(serviceName = MksServiceEnum.KTE_MT535_BALANCE_NOTIF_FROM_MKK_WITH_GENERAL_PARAM_1)
	public SP mt535BalanceNotifFromMkkWithGeneralParam1(SP spIn) throws KSPException {
		String bicCodeStr = CacheUtil.getGeneralParamValue(GENERAL_PARAM_KTE30_BIC_CODE_LIST_1, "");

		// Check GeneralParam values
		checkGeneralParams(bicCodeStr, GENERAL_PARAM_KTE30_BIC_CODE_LIST_2);

		spIn.put(PARAM_BIC_CODES, bicCodeStr);
		spIn.setServiceName(MksServiceEnum.KTE_MT535_BALANCE_NOTIF_FROM_MKK);
		return ServiceExecuter.execute(spIn);
	}

	@MksService(serviceName = MksServiceEnum.KTE_MT535_BALANCE_NOTIF_FROM_MKK_WITH_GENERAL_PARAM_2)
	public SP mt535BalanceNotifFromMkkWithGeneralParam2(SP spIn) throws KSPException {
		String bicCodeStr = CacheUtil.getGeneralParamValue(GENERAL_PARAM_KTE30_BIC_CODE_LIST_2, "");

		// Check GeneralParam values
		checkGeneralParams(bicCodeStr, GENERAL_PARAM_KTE30_BIC_CODE_LIST_1);

		spIn.put(PARAM_BIC_CODES, bicCodeStr);
		spIn.setServiceName(MksServiceEnum.KTE_MT535_BALANCE_NOTIF_FROM_MKK);
		return ServiceExecuter.execute(spIn);
	}
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.KTE_MT535_BALANCE_NOTIF_FROM_MKK)
	public SP mt535BalanceNotifFromMkk(SP spIn) throws KSPException {
		SP spIsin;
		SP secTypeSP;
		SP secClassSP;
		SP notifSP = new SP();
		int indexBal = 0;
		String bicCode = "";
		String csdIdOid = "";
		AccsInMbr accMbr = null;
		String msgId = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID);
		String sdrMbr = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
		String sdrMbrOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_OID);
		
		// GenelParam value (Optional)
		String bicCodes = spIn.getAsStringNotFound(PARAM_BIC_CODES);

		try {
			Session session = HibernateUtil.getSession();

			StringBuilder mainQueryBuilder = new StringBuilder();
			mainQueryBuilder.append("select accMbr, accBc.csdAccIdOid, accBc.bicCode");
			mainQueryBuilder.append("  from FopNotifParam fnp, AccBicCode accBc, AccsInMbr accMbr");
			mainQueryBuilder.append(" where fnp.mbrIdOid = accMbr.memberByMbrIdOid.objid ");
			mainQueryBuilder.append("   and accBc.csdAccIdOid = accMbr.account ");
			mainQueryBuilder.append("   and fnp.mt535 =:mt535");
			mainQueryBuilder.append("   and accBc.isActive = :isActive");
			if(StringUtils.isNotBlank(bicCodes))
					mainQueryBuilder.append(" and accBc.bicCode in (:bicCodeList)");
			
			Query<Object[]> query = session.createQuery(mainQueryBuilder.toString());
			query.setParameter("mt535", "1");
			query.setParameter("isActive", KSPConstants.ACTIVE);
			if(StringUtils.isNotBlank(bicCodes))
				query.setParameterList("bicCodeList", bicCodes.split(KSPConstants.GENERAL_PARAM_DELIMITER));

			List<Object[]> list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			String mkkBicCode = FopUtil.getMbrBicCode(new MemberModel().findByMbrId(KSPConstants.MKK_CODE).getObjid(), KSPConstants.BIC_CODE_CENTER);
			int balanceMaxCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(GENERAL_PARAM_KTE30_MT535_BALANCE_NOTIF_MAX_COUNT, "2000").getKeyValue());

			// Balance Query Definitiob
			StringBuilder balanceQueryBuilder = new StringBuilder();
			balanceQueryBuilder.append("SELECT ISIN_MIC_OID, SUM (B.BALANCE) ");
			balanceQueryBuilder.append("  FROM BALANCES B ");
			balanceQueryBuilder.append(" WHERE IS_LAST = 'E' ");
			balanceQueryBuilder.append("   AND CSD_ACC_ID_OID = :csdIdOid ");
			balanceQueryBuilder.append("GROUP BY ISIN_MIC_OID ");
			
			Query<Object[]> balanceQuery = session.createSQLQuery(balanceQueryBuilder.toString());
			balanceQuery.setMaxResults(balanceMaxCount);
			
			List<Object[]> listBalance;
			for (Object[] row : list) {

				accMbr = (AccsInMbr) row[0];
				csdIdOid = (String) row[1];
				bicCode = (String) row[2];

				// Execute balanceQuery
				balanceQuery.setParameter("csdIdOid", csdIdOid);
				listBalance = balanceQuery.list();
				for (Object[] rows : listBalance) {
					if (((BigDecimal) rows[1]).compareTo(BigDecimal.ZERO) != 0) {
						spIsin = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_ISIN).put("ISIN_MIC_OID", rows[0].toString()));
						secTypeSP = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE).put("SEC_CODE", spIsin.getAsString("DET_CLASS_CODE")));
						secClassSP = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS).put("SEC_CLASS_OID",secTypeSP.getAsString("SEC_CLASS_OID")));
						notifSP.put("BAL_LIST", indexBal, "ISIN", spIsin.getAsString("ISIN"));
						notifSP.put("BAL_LIST", indexBal, "ISIN_DESC", spIsin.getAsString("ISIN_DESC"));
						notifSP.put("BAL_LIST", indexBal, "SEC_CLASS_CODE", secClassSP.getAsString("SEC_CLASS_CODE"));
						notifSP.put("BAL_LIST", indexBal, "SUM_BAL", rows[1].toString());
						indexBal++;
					}
				}

				String ref = FopUtil.getNewRef(KSPConstants.MKK_SWIFT_SEND_REF);

				notifSP.remove("MSG_FUNCTION_OID");
				notifSP.put("MESSAGE_ID", msgId);
				notifSP.put("SENDER_MEMBER", sdrMbr);
				notifSP.put("SENDER_MEMBER_OID", sdrMbrOid);
				notifSP.put("CRD_DATE_TIME", new MKKDateTime(true).toDateStringAs("-") + "T" + new MKKDateTime(false).toTimeString(":"));
				notifSP.put("STMT_DATE", new MKKDateTime(true).toDateStringAs("-"));
				notifSP.put("MBR_ID", accMbr.getMemberByMbrIdOid().getMbrId());
				notifSP.put("MBR_ACC_NO", accMbr.getMbrAccNo());
				notifSP.put("PURPOSE", FopConstants.PURPOSE_MT535_BALANCE_NOTIF_FROM_MKK);
				notifSP.put("TYPE", KSPConstants.INSTRUCTION);
				notifSP.put("MKK_BIC_CODE", mkkBicCode);
				notifSP.put("ACC_BIC_CODE", bicCode);
				notifSP.put("PURPOSE_MSG_TYPE", KSPConstants.MSG_TYPE_535);
				notifSP.put("MKK_SEND_REF", ref);
				notifSP.put("SWIFT_PROCESS_REF", ref);
				notifSP.put("MSG_SDR_BIC", mkkBicCode);
				notifSP.put("MSG_RCV_BIC", bicCode);

				String mbrBicCode = FopUtil.getMbrBicCode(accMbr.getMemberByMbrIdOid().getObjid(), KSPConstants.BIC_CODE_CENTER);
				if (!mbrBicCode.equals(""))
					notifSP.put("MBR_BIC_CODE", mbrBicCode);

				FopUtil.call_NOTIFICATION(notifSP, "0", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				notifSP.clear();
				indexBal = 0;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	private static void checkGeneralParams(String bicCodeStr, String otherGeneralParam) throws KSPException {
		if (StringUtils.isBlank(bicCodeStr))
			throw new KSPException(ErrorConstants.KTE73_errorCode, "İlgili genel parametre bilgisi boş olamaz.");

		String otherBicCodeStr = CacheUtil.getGeneralParamValue(otherGeneralParam, "");
		
		if (StringUtils.isNotBlank(otherBicCodeStr)) {
			String[] otherBicCodes = otherBicCodeStr.split(KSPConstants.GENERAL_PARAM_DELIMITER);
			Set<String> bicCodeSet = new HashSet<>(Arrays.asList(bicCodeStr.split(KSPConstants.GENERAL_PARAM_DELIMITER)));
			for (String otherBicCode : otherBicCodes) {
				if (bicCodeSet.contains(otherBicCode))
					throw new KSPException(ErrorConstants.KTE74_errorCode, "Genel parametler içerisinde mükerrer kayıt olamaz.");
			}
		}
	}
}