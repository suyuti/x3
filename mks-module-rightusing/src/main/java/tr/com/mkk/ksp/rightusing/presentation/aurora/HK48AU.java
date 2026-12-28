package tr.com.mkk.ksp.rightusing.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HIDDEN_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPEN_CLOSE_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MKK_DIST_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OPEN_CLOSE_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RU_REF_OID;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.FALSE;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.IPTAL;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.PARAM_KEY_PAY_FLAG;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.PARAM_KEY_RU_AMOUNT;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.PARAM_KEY_RU_TYPE;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.PARAM_KEY_TOTAL_NOT_PAY;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.PARAM_KEY_TOTAL_PAYMENT;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.PROCESS_TYPE_DESC_TEMETTU;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.TRUE;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.rightusing.HK48;
import tr.com.mkk.ksp.rightusing.HK49;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
/**
 * Temettü ödemesi için muhabir bankaya iletilecek olan bilgileri iletir
 * 
 * @author hpekgoz
 */
public class HK48AU extends AuroraScreenUI {

	/**
	 * Muhabir bankya iletilecek temettü ödemesi bilgilerini detaylı olarak ekrana getirir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK48_GET_DIVIDENT_RU_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK48_GET_DIVIDENT_RU_LIST)
	public static CSBag getRUList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			BigDecimal totalBalance = BigDecimal.ZERO;
			BigDecimal totalPayment = BigDecimal.ZERO;
			BigDecimal totalNotPay  = BigDecimal.ZERO;

			if (!inBag.existsBagKey(PARAM_KEY_REF_NO) || StringUtils.isEmpty(inBag.get(PARAM_KEY_REF_NO).toString()))
				return outBag;

			Session session = HibernateUtil.getSession();
			
			String refNo = inBag.get(PARAM_KEY_REF_NO).toString();
			
			Query<RightUsingInfo> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.refNo = :refNo and ruInfo.opStat != :opStat order by to_number(ruInfo.refNo) desc");
			query.setParameter(QUERY_PARAM_REF_NO,   refNo);
			query.setParameter(QUERY_PARAM_OP_STAT,  IPTAL);
			
			List<RightUsingInfo> ruInfoList = query.list();

			if (ruInfoList.isEmpty())
				return outBag;

			int index = 0;
			int mbrIndex = 0;
			
			RightUsingInfo ruInfo = ruInfoList.get(0);
			
			StringBuilder rUsersQueryString = new StringBuilder();
			rUsersQueryString.append(" select rUsers from RightUsers rUsers  ");
			rUsersQueryString.append("  where rUsers.ruRefOid  = :ruRefOid   ");
			rUsersQueryString.append("    and rUsers.mbrIdOid != :mbrIdOid   ");
			rUsersQueryString.append("    and rUsers.opStat    = :opStat     ");
			rUsersQueryString.append("    and rUsers.opType in (:opTypeList) ");

			Query<RightUsers> rUsersQuery = session.createQuery(rUsersQueryString.toString());
			rUsersQuery.setParameter(QUERY_PARAM_RU_REF_OID,       ruInfo.getObjid());
			rUsersQuery.setParameter(QUERY_PARAM_MBR_ID_OID,       ruInfo.getMbrIdOid());
			rUsersQuery.setParameter(QUERY_PARAM_OP_STAT,          RightUsingConstants.GIRIS);
			rUsersQuery.setParameterList(QUERY_PARAM_OP_TYPE_LIST, HK48.QUERY_OP_TYPES);

			List<RightUsers> rightUserList = rUsersQuery.list();

			StringBuilder ruBalanceQueryString = new StringBuilder();
			ruBalanceQueryString.append("    select ru.mbrIdOid, sum(ru.ruBalance) ");
			ruBalanceQueryString.append("      from RightUsers as ru               ");
			ruBalanceQueryString.append("     where ru.ruRefOid  = :ruRefOid       ");
			ruBalanceQueryString.append("       and ru.opStat    = :opStat         ");
			ruBalanceQueryString.append("       and ru.mbrIdOid != :mbrIdOid       ");
			ruBalanceQueryString.append("       and ru.opType in (:opTypeList)     ");
			ruBalanceQueryString.append("  group by ru.mbrIdOid                    ");

			Query<Object[]> ruBalanceQuery = session.createQuery(ruBalanceQueryString.toString());
			ruBalanceQuery.setParameter(QUERY_PARAM_RU_REF_OID,       ruInfo.getObjid());
			ruBalanceQuery.setParameter(QUERY_PARAM_OP_STAT,          RightUsingConstants.GIRIS);
			ruBalanceQuery.setParameter(QUERY_PARAM_MBR_ID_OID,       ruInfo.getMbrIdOid());
			ruBalanceQuery.setParameterList(QUERY_PARAM_OP_TYPE_LIST, HK48.QUERY_OP_TYPES);

			List<Object[]> ruBalanceList = ruBalanceQuery.list();

			for (Object[] ruBalance : ruBalanceList) {
				outBag.put(PARAM_KEY_HIDDEN_TABLE, mbrIndex, PARAM_KEY_MBR_OID, ruBalance[0].toString());
				outBag.put(PARAM_KEY_HIDDEN_TABLE, mbrIndex, PARAM_KEY_AMOUNT,  ruBalance[1].toString());
				outBag.put(PARAM_KEY_HIDDEN_TABLE, mbrIndex, PARAM_KEY_REF_NO,  ruInfo.getRefNo());
				++mbrIndex;
			}

			for (RightUsers rUsers : rightUserList) {
				String subAccCode = CacheHelper.getCacheByOid(rUsers.getSubAccIdOid(), SubAccount.class).getSubAccCode();
				Member mbr        = CacheHelper.getCacheByOid(rUsers.getMbrIdOid(), Member.class);
				
				if (rUsers.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU) || rUsers.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_BRUT) || rUsers.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_NET)) {
					
					if (rUsers.getRuBalance().toString().compareTo("0") <= 0)
						continue;

					if (!rUsers.getMbrIdOid().equals(ruInfo.getMbrIdOid())) {
						String isin = session.get(IsinsMic.class, ruInfo.getIsinMicOid()).getIsin().getIsin();

						outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_ACC_ID,       CacheHelper.getCacheByOid(rUsers.getAccIdOid(), AccsInMbr.class).getMbrAccNo());
						outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_MBR_ID,       mbr.getMbrId());
						outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_SUB_ACC_CODE, subAccCode);
						outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_RU_AMOUNT,    rUsers.getRuBalance().toString());
						outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_OP_STAT,      rUsers.getOpStat());
						outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADD_DEF,      CacheHelper.getCacheByOid(rUsers.getAddDefOid(), SecAdditionalDef.class).getAddDefCode());
						outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_REF_NO,       ruInfo.getRefNo());
						outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_ISIN,         isin);
						outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_RU_TYPE,      PROCESS_TYPE_DESC_TEMETTU);
						outBag.put(PARAM_KEY_ISIN,  isin);
					}
					totalBalance = totalBalance.add(rUsers.getRuBalance());
					
					if (mbr.getMemberClass().getMbrClassCode().equals(KSPConstants.IHRACCI) || subAccCode.equals(KSPConstants.HACZ) || subAccCode.equals(KSPConstants.OPPOSE_ALT_HESABI))
						outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_PAY_FLAG, FALSE);
					else if (!rUsers.getOpStat().equals(RightUsingConstants.GIRIS))
						outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_PAY_FLAG, FALSE);
					else {
						outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_PAY_FLAG, TRUE);
						totalPayment = totalPayment.add(rUsers.getRuBalance());
					}
				}
				index++;
			}
			
			outBag.put(PARAM_KEY_TOTAL_BALANCE, totalBalance.toString());
			outBag.put(PARAM_KEY_TOTAL_PAYMENT, totalPayment.toString());
			outBag.put(PARAM_KEY_TOTAL_NOT_PAY, totalNotPay.toString());

			String currCodeOid = HK49.getCurrencyCodeOid(ruInfo.getObjid());
			
			if (!StringUtils.isEmpty(currCodeOid)) {
				String branchOid        = RightUsingUtil.getCorrBankBranchOid(currCodeOid);
				String corrBankDivAccNo = RightUsingUtil.getCorrBankDivAccNo(branchOid, currCodeOid);
				BigDecimal cashAmount   = null;
				
				if (corrBankDivAccNo != null) 
					cashAmount = RightUsingUtil.getCashAmount(branchOid, corrBankDivAccNo, ruInfo.getMbrIdOid(), currCodeOid);
				
				if (cashAmount != null)
					outBag.put(PARAM_KEY_AMOUNT, cashAmount.toString());
				else
					ExceptionHandler.throwCSException("Döviz kodu için tanımlı muhabir banka hesap numarası bulunamadı!");
			}
			else
				ExceptionHandler.throwCSException("Döviz kodu için tanımlı muhabir banka hesap numarası bulunamadı!");
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Muhabir bankya iletilecek temettü ödemesi bilgilerini özet halinde ekrana getirir.
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK48_GET_RU_LIST_BY_MEMBER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK48_GET_RU_LIST_BY_MEMBER)
	public static CSBag getRUListByMember(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		int mbrIndex         = 0;
		String refNo         = inBag.get(PARAM_KEY_REF_NO).toString();
		String openCloseFlag = HK49.getOpenCloseFlagValue(inBag.get(PARAM_KEY_OPEN_CLOSE_FLAG).toString());
		BigDecimal totalBalance = BigDecimal.ZERO;
		
		try {
			Session session = HibernateUtil.getSession();

			Query<RightUsingInfo> ruInfoQuery = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.refNo = :refNo and ruInfo.opStat != :opStat2 order by to_number(ruInfo.refNo) desc");
			ruInfoQuery.setParameter(QUERY_PARAM_REF_NO,   refNo);
			ruInfoQuery.setParameter(QUERY_PARAM_OP_STAT2, IPTAL);
			List<RightUsingInfo> ruInfoList = ruInfoQuery.list();

			if (ruInfoList.isEmpty())
				return outBag;
	
			RightUsingInfo ruInfo = ruInfoList.get(0);
			
			StringBuilder queryString = new StringBuilder();
			queryString.append("   select rUser.mbrIdOid, sum(rUser.ruBalance)    ");
			queryString.append("     from RightUsers rUser, RightUsingInfo ruInfo ");

			if (StringUtils.isNotEmpty(openCloseFlag))
				queryString.append(" ,    SecAdditionalDef sad                    ");

			queryString.append("    where rUser.ruRefOid    = ruInfo.objid        ");
			queryString.append("      and ruInfo.refNo      = :refNo              ");
			queryString.append("      and rUser.opStat      = :opStat             ");
			queryString.append("      and rUser.opType in (:opTypeList)           ");
			queryString.append("      and rUser.mbrIdOid   != :mbrIdOid           ");
			queryString.append("      and rUser.mkkDistFlag = :mkkDistFlag        ");
			queryString.append("      and rUser.corrBankTransOid is null          ");
                                                                                       
			if (StringUtils.isNotEmpty(openCloseFlag)) {
				queryString.append("  and rUser.addDefOid   = sad.objid           ");
				queryString.append("  and sad.openCloseFlag = :openCloseFlag      ");
			}
			
			queryString.append(" group by rUser.mbrIdOid                          ");

			Query<Object[]> query = session.createQuery(queryString.toString());
			query.setParameter(QUERY_PARAM_REF_NO,           refNo);
			query.setParameter(QUERY_PARAM_OP_STAT,          RightUsingConstants.GIRIS);
			query.setParameter(QUERY_PARAM_MBR_ID_OID,       ruInfo.getMbrIdOid());
			query.setParameter(QUERY_PARAM_MKK_DIST_FLAG,    RightUsingConstants.DIST_FLAG_F);
			query.setParameterList(QUERY_PARAM_OP_TYPE_LIST, HK48.QUERY_OP_TYPES);
			
			if (StringUtils.isNotEmpty(openCloseFlag))
				query.setParameter(QUERY_PARAM_OPEN_CLOSE_FLAG, openCloseFlag);
				
			List<Object[]> ruBalanceList = query.list();

			for (Object[] ruBalance : ruBalanceList) {
				
				if (Double.parseDouble(ruBalance[1].toString()) <= 0)
					continue;

				outBag.put(PARAM_KEY_TABLE, mbrIndex, PARAM_KEY_MBR_ID, CacheHelper.getCacheByOid(ruBalance[0].toString(), Member.class).getMbrId());
				outBag.put(PARAM_KEY_TABLE, mbrIndex, PARAM_KEY_AMOUNT, ruBalance[1].toString());
				outBag.put(PARAM_KEY_TABLE, mbrIndex, PARAM_KEY_REF_NO, ruInfo.getRefNo());
				
				totalBalance = totalBalance.add(new BigDecimal(ruBalance[1].toString()));

				++mbrIndex;
			}
			
			String transferDistDivBalances = CacheUtil.getGeneralParamByKeyCode("HACIZLI_TEMETTU_KARSILIGINI_AKTAR", "").getKeyValue();
			// Hacizli Kıymetler
			if (RightUsingConstants.EVET.equals(transferDistDivBalances)) {
				StringBuilder ruBalanceInfoQueryString = new StringBuilder();
				ruBalanceInfoQueryString.append("  select sum(rUser.ruBalance)                    ");
				ruBalanceInfoQueryString.append("    from RightUsers rUser, RightUsingInfo ruInfo ");

				if (StringUtils.isNotEmpty(openCloseFlag))
					ruBalanceInfoQueryString.append(" ,   SecAdditionalDef sad                    ");

				ruBalanceInfoQueryString.append("   where rUser.ruRefOid    = ruInfo.objid        ");
				ruBalanceInfoQueryString.append("     and ruInfo.refNo      = :refNo              ");
				ruBalanceInfoQueryString.append("     and rUser.opStat      = :opStat             ");
				ruBalanceInfoQueryString.append("     and rUser.mbrIdOid   != :mbrIdOid           ");
				ruBalanceInfoQueryString.append("     and rUser.mkkDistFlag = :mkkDistFlag        ");
				ruBalanceInfoQueryString.append("     and rUser.opType in (:opTypeList)           ");
				ruBalanceInfoQueryString.append("     and rUser.corrBankTransOid is null          ");

				if (StringUtils.isNotEmpty(openCloseFlag)) {
					ruBalanceInfoQueryString.append(" and rUser.addDefOid   = sad.objid           ");
					ruBalanceInfoQueryString.append(" and sad.openCloseFlag = :openCloseFlag      ");
				}
				
				Query<Object> ruBalanceInfoQuery = session.createQuery(ruBalanceInfoQueryString.toString());
				ruBalanceInfoQuery.setParameter(QUERY_PARAM_REF_NO,           refNo);
				ruBalanceInfoQuery.setParameter(QUERY_PARAM_OP_STAT,          RightUsingConstants.GIRIS);
				ruBalanceInfoQuery.setParameter(QUERY_PARAM_MBR_ID_OID,       ruInfo.getMbrIdOid());
				ruBalanceInfoQuery.setParameter(QUERY_PARAM_MKK_DIST_FLAG,    RightUsingConstants.DIST_FLAG_T);
				ruBalanceInfoQuery.setParameterList(QUERY_PARAM_OP_TYPE_LIST, HK48.QUERY_OP_TYPES);

				if (StringUtils.isNotEmpty(openCloseFlag))
					ruBalanceInfoQuery.setParameter(QUERY_PARAM_OPEN_CLOSE_FLAG, openCloseFlag);
				
				List<Object> ruBalanceInfos = ruBalanceInfoQuery.list();
				
				if (!ruBalanceInfos.isEmpty() && null != ruBalanceInfos.get(0)) {
					
					BigDecimal totalDistBal = new BigDecimal(ruBalanceInfos.get(0).toString());
					
					if (totalDistBal.compareTo(BigDecimal.ZERO) > 0) {
						outBag.put(PARAM_KEY_TABLE, mbrIndex, PARAM_KEY_MBR_ID, KSPConstants.MKK_CODE);
						outBag.put(PARAM_KEY_TABLE, mbrIndex, PARAM_KEY_AMOUNT, totalDistBal.toString());
						outBag.put(PARAM_KEY_TABLE, mbrIndex, PARAM_KEY_REF_NO, ruInfo.getRefNo());
						totalBalance = totalBalance.add(totalDistBal);
					}
				}
			}
			outBag.put(PARAM_KEY_TOTAL_BALANCE, totalBalance.toString());
			outBag.put(PARAM_KEY_TOTAL_PAYMENT, totalBalance.toString());
			outBag.put(PARAM_KEY_ISIN,          RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString(PARAM_KEY_ISIN));
			
			String currCodeOid = HK49.getCurrencyCodeOid(ruInfo.getObjid());
			String branchOid   = RightUsingUtil.getCorrBankBranchOid(currCodeOid);
			String accNo       = RightUsingUtil.getCorrBankDivAccNo(branchOid, currCodeOid);
			
			if (null != accNo)
				outBag.put(PARAM_KEY_AMOUNT, RightUsingUtil.getCashAmount(branchOid, accNo, ruInfo.getMbrIdOid(), currCodeOid).toString());
			else
				ExceptionHandler.throwCSException("Döviz kodu için tanımlı muhabir banka hesap numarası bulunamadı!");
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Temettü ödemesi bilgilerini muhabir bankaya iletir.
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK48_CREATE_DIVIDEND_APPROVE)
	public static CSBag createDividendApprove(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		if (StringUtils.isEmpty(inBag.get(PARAM_KEY_REF_NO).toString())) 
			return outBag;
		
		if (StringUtils.isEmpty(inBag.get(PARAM_KEY_ISIN).toString())) 
			return outBag;
		
		try {
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_NEW_DIVIDENT_PAYMENT);

			SPUtil.copyCSBagIntoSP(inBag, spOut);
			spOut.put(PARAM_KEY_ORDER_INDEX, 0);
			spOut.setServiceName(MksServiceEnum.SERVICE_HK_HK48_DIVIDEND_APPROVE_ENTRY);
			
			ServiceExecuter.execute(spOut);
		}
		catch (Exception e) {
			handleException(e);
		}
		
		createScreenMessage(outBag, "İşleminiz başarılı bir şekilde gerçekleştirilmiştir");

		return outBag;
	}

}