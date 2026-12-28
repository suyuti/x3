/*
 * Created on 14.Şub.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPEN_CLOSE_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MKK_DIST_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OPEN_CLOSE_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REF_NO;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.DividendApprove;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;

@Component(name = MksComponent.RightUsing)
public class HK48 implements ErrorConstants, KSPConstants {
	
	public static String[] QUERY_OP_TYPES = new String[] { KSPConstants.RU_OPCODE_TEMETTU, KSPConstants.RU_OPCODE_TEMETTU_BRUT, KSPConstants.RU_OPCODE_TEMETTU_NET, KSPConstants.RU_OPCODE_TEMETTU_FARK, KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_NET };
	/**
	 * <b>Amac: </b> Temettü dağıtım işlemini yapar. Girilen bir Temettü Dağıtım kaydına ait Hak Kullanım sahipleri listesinde bulunan ve durum kodu GR olan kayıtları bulup nakit ödeme mesajı oluşturur. <br>
	 * <b>Spect: </b>Hak Kullanım HK48 Giriş <br>
	 * <b>Input: </b>- <br>
	 * <b>Output: </b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK48_DIVIDEND_APPROVE_ENTRY)
	public SP dividendApproveEntry(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String ruRefNo   = spIn.getAsString(PARAM_KEY_REF_NO);
			String valorDate = spIn.getAsString(PARAM_KEY_VALOR_DATE);
			String isin      = spIn.getAsString(PARAM_KEY_ISIN);
			
			String openCloseFlag           = HK49.getOpenCloseFlagValue(spIn.getAsString(PARAM_KEY_OPEN_CLOSE_FLAG));
			RightUsingInfo ruInfo          = HK49.getRUInfo(isin, ruRefNo);
			String currCodeOid             = HK49.getCurrencyCodeOid(ruInfo.getObjid());
			String corrBankBranchOid       = RightUsingUtil.getCorrBankBranchOid(currCodeOid);
			String corrBankAccNo           = RightUsingUtil.getCorrBankDivAccNo(corrBankBranchOid, currCodeOid);
			String isinOid                 = RightUsingUtil.getIsinOid(isin);
			String transferDistDivBalances = CacheUtil.getGeneralParamByKeyCode("HACIZLI_TEMETTU_KARSILIGINI_AKTAR", "").getKeyValue();
			
			// Hata kodu 'HK23'
			// Burada Ihracci uye kontrolu yapilmasina gerek yok. Mesajda Ihracci Uye Kodu gelmiyor.
			// Hak Kullanim icin girilen ISIN'in ilgili uyeye ait olup olmadigi kotrolu de HK14'te ilgili yerlerde yapiliyor.
			if (!HK49.getDividendApproveList(openCloseFlag, isinOid, ruInfo.getObjid()).isEmpty())
				throw new KSPException(HK57_errorCode, "Durum kodu GR olan kayit olmamali");

			StringBuilder queryString = new StringBuilder();
			queryString.append("  select 1                                                             ");
			queryString.append("    from RightUsers rUser, RightUsingInfo ruInfo, SecAdditionalDef sad ");
			queryString.append("   where rUser.ruRefOid    = ruInfo.objid                              ");
			queryString.append("     and rUser.addDefOid   = sad.objid                                 ");
			queryString.append("     and rUser.mbrIdOid   != :mbrIdOid                                 ");
			queryString.append("     and ruInfo.refNo      = :refNo                                    ");
			queryString.append("     and rUser.opStat      = :opStat                                   ");
			queryString.append("     and rUser.opType in (:opTypeList)                                 ");
			queryString.append("     and rUser.corrBankTransOid is null                                ");

			if (!RightUsingConstants.EVET.equals(transferDistDivBalances))
				queryString.append(" and rUser.mkkDistFlag = :mkkDistFlag                              ");

			if (StringUtils.isNotEmpty(openCloseFlag))
				queryString.append(" and sad.openCloseFlag = :openCloseFlag                            ");

			Query<Integer> rightUsersQuery = session.createQuery(queryString.toString());
			rightUsersQuery.setParameter(QUERY_PARAM_REF_NO,           ruRefNo);
			rightUsersQuery.setParameter(QUERY_PARAM_OP_STAT,          RightUsingConstants.GIRIS);
			rightUsersQuery.setParameter(QUERY_PARAM_MBR_ID_OID,       ruInfo.getMbrIdOid());
			rightUsersQuery.setParameterList(QUERY_PARAM_OP_TYPE_LIST, QUERY_OP_TYPES);
			
			if (!RightUsingConstants.EVET.equals(transferDistDivBalances))
				rightUsersQuery.setParameter(QUERY_PARAM_MKK_DIST_FLAG, RightUsingConstants.DIST_FLAG_F);

			if (StringUtils.isNotEmpty(openCloseFlag))
				rightUsersQuery.setParameter(QUERY_PARAM_OPEN_CLOSE_FLAG, openCloseFlag);

			if (rightUsersQuery.list().isEmpty())
				throw new KSPException(H066_errorCode, "ISIN + Hak Kullanim RefNo'ya ait HAK KULLANIM SAHİPLERİ listesinde durum kodu 'GR' olan kayıt olmalıdır");

			if (!valorDate.equals(new MKKDateTime(true).toDateString()))
				throw new KSPException(MB002_errorCode, "ValorTarihi guncel tarihe esit olmalidir");

			BigDecimal totalPayment = getTotalPayment(ruInfo, openCloseFlag);
			BigDecimal amount       = RightUsingUtil.getCashAmount(corrBankBranchOid, corrBankAccNo, ruInfo.getMbrIdOid(), currCodeOid);

			if (totalPayment.compareTo(amount) > 0)
				throw new KSPException(ErrorConstants.B042_errorCode, "Muhabir banka hesap bakiye listesinde ihracci uye bazinda odeme icin yeterli bakiye olmalidir.");

			String mbrUserOid = new MbrUserModel().findMbrUserByMbrUsercode(spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER)).getObjid();
			
			if (StringUtils.isNotEmpty(openCloseFlag))
				saveDividendApprove(ruInfo.getObjid(), mbrUserOid, isinOid, getTotalPayment(ruInfo, openCloseFlag), openCloseFlag);
			else {
				BigDecimal totalPaymentForOpen = getTotalPayment(ruInfo, KSPConstants.EVET);

				if (totalPaymentForOpen.compareTo(BigDecimal.ZERO) > 0)
					saveDividendApprove(ruInfo.getObjid(), mbrUserOid, isinOid, totalPaymentForOpen, KSPConstants.EVET);

				BigDecimal totalPaymentForClose = getTotalPayment(ruInfo, KSPConstants.HAYIR);

				if (totalPaymentForClose.compareTo(BigDecimal.ZERO) > 0)
					saveDividendApprove(ruInfo.getObjid(), mbrUserOid, isinOid, totalPaymentForClose, KSPConstants.HAYIR);
			}
			
			RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString(PARAM_KEY_ORDER_INDEX), spIn.getAsString(PARAM_KEY_MESSAGE_OID), spIn.getAsString(PARAM_KEY_SENDER_MEMBER),
			        RightUsingConstants.PURPOSE_NEW_DIVIDENT_PAYMENT, KSPConstants.HAK_KULLANIM, "HK48Create", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static BigDecimal getTotalPayment(RightUsingInfo info, String openCloseFlag) throws DaoException {
		Session session = HibernateUtil.getSession();
		
		BigDecimal totalPayment        = BigDecimal.ZERO;
		String transferDistDivBalances = CacheUtil.getGeneralParamByKeyCode("HACIZLI_TEMETTU_KARSILIGINI_AKTAR", "").getKeyValue();

		StringBuilder queryString = new StringBuilder();
		queryString.append("   select rUser.mbrIdOid, sum(rUser.ruBalance)    ");
		queryString.append("     from RightUsers rUser, RightUsingInfo ruInfo ");
		
		if (StringUtils.isNotEmpty(openCloseFlag))
			queryString.append("  ,   SecAdditionalDef sad                    ");
		
		queryString.append("    where rUser.ruRefOid    = ruInfo.objid        ");
		queryString.append("      and rUser.mbrIdOid   != :mbrIdOid           ");
		queryString.append("      and ruInfo.refNo      = :refNo              ");
		queryString.append("      and rUser.opStat      = :opStat             ");
		queryString.append("      and rUser.corrBankTransOid is null          ");
		queryString.append("      and rUser.opType in (:opTypeList)           ");
		
		if (!RightUsingConstants.EVET.equals(transferDistDivBalances))
			queryString.append("  and rUser.mkkDistFlag = :mkkDistFlag        ");

		if (StringUtils.isNotEmpty(openCloseFlag))
		{
			queryString.append("  and rUser.addDefOid   = sad.objid           ");
			queryString.append("  and sad.openCloseFlag = :openCloseFlag      ");
		}
		queryString.append(" group by rUser.mbrIdOid                          ");

		Query<Object[]> totolRUBalanceQuery = session.createQuery(queryString.toString());
		totolRUBalanceQuery.setParameter(QUERY_PARAM_REF_NO,           info.getRefNo());
		totolRUBalanceQuery.setParameter(QUERY_PARAM_OP_STAT,          RightUsingConstants.GIRIS);
		totolRUBalanceQuery.setParameter(QUERY_PARAM_MBR_ID_OID,       info.getMbrIdOid());
		totolRUBalanceQuery.setParameterList(QUERY_PARAM_OP_TYPE_LIST, QUERY_OP_TYPES);
		
		if (!RightUsingConstants.EVET.equals(transferDistDivBalances))
			totolRUBalanceQuery.setParameter(QUERY_PARAM_MKK_DIST_FLAG, RightUsingConstants.DIST_FLAG_F);

		if (StringUtils.isNotEmpty(openCloseFlag))
			totolRUBalanceQuery.setParameter(QUERY_PARAM_OPEN_CLOSE_FLAG, openCloseFlag);

		List<Object[]> totolRUBalanceList = totolRUBalanceQuery.list();
		
		if (!totolRUBalanceList.isEmpty()) {
			for (Object[] obj : totolRUBalanceList) {
				if (Double.parseDouble(obj[1].toString()) <= 0)
					continue;
				totalPayment = totalPayment.add(new BigDecimal(obj[1].toString()));
			}
		}

		return totalPayment;
	}
	
	private static void saveDividendApprove(String ruInfoOid, String mbrUserOid, String isinOid, BigDecimal totalPayment, String openCloseFlag) throws KSPException {
		DividendApprove dividendApprove = new DividendApprove();
		dividendApprove.setRuRefOid(ruInfoOid);
		dividendApprove.setCreatedMbrUserOid(mbrUserOid);
		dividendApprove.setIsinOid(isinOid);
		dividendApprove.setTotalAmount(totalPayment);
		dividendApprove.setOpStat(RightUsingConstants.GIRIS);
		dividendApprove.setOpenCloseFlag(openCloseFlag);

		EntityUtil.saveOrUpdateEntity(dividendApprove);
	}
}